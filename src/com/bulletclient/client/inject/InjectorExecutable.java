package com.bulletclient.client.inject;

import com.sun.nio.file.ExtendedOpenOption;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.DosFileAttributes;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Locale;

public final class InjectorExecutable {
   private static Path executable;
   private static String sha256;
   private static FileChannel executablePin;
   private static boolean restorePending;
   private static boolean previousHidden;

   private InjectorExecutable() {
   }

   public static synchronized InjectorExecutable.Origin originForUninstall() {
      return executable != null && sha256 != null ? new InjectorExecutable.Origin(executable, sha256) : null;
   }

   public static synchronized void register(String var0, String var1) throws IOException {
      Path var2 = validatedTarget(var0, var1);
      if (executable != null) {
         if (!executable.equals(var2) || !sha256.equals(var1)) {
            throw new IOException("This session already belongs to a different injector.");
         }
      } else {
         FileChannel var3 = pin(var2);

         try {
            DosFileAttributes var4 = attributes(var2);
            verify(var3, var4, var1);
            Runtime.getRuntime().addShutdownHook(new Thread(InjectorExecutable::shutdown, "Bullet-injector-visibility"));
            executable = var2;
            sha256 = var1;
            executablePin = var3;
         } catch (RuntimeException | IOException var5) {
            var3.close();
            throw var5;
         }
      }
   }

   public static synchronized void rebindAfterPanic(String var0, String var1) throws IOException {
      if (RuntimeGate.isPanicSuspended() && executable != null && executablePin == null && !restorePending) {
         Path var2 = validatedTarget(var0, var1);
         FileChannel var3 = pin(var2);

         try {
            verify(var3, attributes(var2), var1);
            executable = var2;
            sha256 = var1;
            executablePin = var3;
         } catch (RuntimeException | IOException var5) {
            var3.close();
            throw var5;
         }
      } else {
         throw new IOException("The injected session is not ready for a new EXE.");
      }
   }

   public static synchronized void releasePinAfterActivation() throws IOException {
      if (executable != null && executablePin != null) {
         executablePin.close();
         executablePin = null;
      } else {
         throw new IOException("Injector origin was not pinned.");
      }
   }

   public static synchronized boolean hide() {
      return change(true);
   }

   public static synchronized boolean restore() {
      return change(false);
   }

   public static synchronized boolean endSession() {
      boolean var0 = restore();

      try {
         if (executablePin != null) {
            executablePin.close();
         }
      } catch (IOException var5) {
         var0 = false;
      } finally {
         executablePin = null;
      }

      return var0;
   }

   private static boolean change(boolean var0) {
      if (executable != null && (var0 || restorePending)) {
         boolean var1 = false;

         try {
            if (!executable.equals(executable.toRealPath())) {
               throw new IOException("Injector path changed.");
            } else {
               if (executablePin == null) {
                  executablePin = pin(executable);
                  var1 = true;
               }

               DosFileAttributes var2 = attributes(executable);
               verify(executablePin, var2, sha256);
               if (var0 && !restorePending) {
                  previousHidden = var2.isHidden();
                  restorePending = true;
               }

               boolean var3 = var0 || previousHidden;
               DosFileAttributeView var4 = (DosFileAttributeView)Files.getFileAttributeView(executable, DosFileAttributeView.class, LinkOption.NOFOLLOW_LINKS);
               if (var4 == null) {
                  throw new IOException("Windows file attributes are unavailable.");
               } else {
                  if (var2.isHidden() != var3) {
                     var4.setHidden(var3);
                  }

                  if (attributes(executable).isHidden() != var3) {
                     throw new IOException("Injector visibility was not confirmed.");
                  } else {
                     if (!var0) {
                        restorePending = false;
                     }

                     return true;
                  }
               }
            }
         } catch (RuntimeException | IOException var6) {
            if (var1) {
               try {
                  executablePin.close();
               } catch (IOException var5) {
               }

               executablePin = null;
            }

            return false;
         }
      } else {
         return true;
      }
   }

   private static FileChannel pin(Path var0) throws IOException {
      return FileChannel.open(var0, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS, ExtendedOpenOption.NOSHARE_WRITE, ExtendedOpenOption.NOSHARE_DELETE);
   }

   private static Path validatedTarget(String var0, String var1) throws IOException {
      if (var0 != null && var1 != null && var1.matches("[0-9a-f]{64}")) {
         Path var2 = Path.of(var0).normalize();
         if (var2.isAbsolute() && var2.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".exe") && var2.equals(var2.toRealPath())) {
            return var2;
         } else {
            throw new IOException("Injector must be an absolute, non-redirected executable path.");
         }
      } else {
         throw new IOException("Invalid injector identity.");
      }
   }

   private static synchronized void shutdown() {
      endSession();
   }

   private static DosFileAttributes attributes(Path var0) throws IOException {
      return (DosFileAttributes)Files.readAttributes(var0, DosFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
   }

   private static void verify(FileChannel var0, DosFileAttributes var1, String var2) throws IOException {
      if (var1.isRegularFile() && !var1.isSymbolicLink() && var1.size() >= 2L && var1.size() <= 134217728L && var0.isOpen()) {
         try {
            MessageDigest var3 = MessageDigest.getInstance("SHA-256");
            ByteBuffer var4 = ByteBuffer.allocate(65536);
            var0.position(0L);

            while (var0.read(var4) != -1) {
               var4.flip();
               var3.update(var4);
               var4.clear();
            }

            if (!HexFormat.of().formatHex(var3.digest()).equals(var2)) {
               throw new IOException("Injector executable SHA-256 changed.");
            }
         } catch (NoSuchAlgorithmException var5) {
            throw new IOException("SHA-256 is unavailable.", var5);
         }
      } else {
         throw new IOException("Injector file identity changed.");
      }
   }

   public record Origin(Path path, String sha256) {
   }
}
