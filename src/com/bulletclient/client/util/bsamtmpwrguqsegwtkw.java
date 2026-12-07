package com.bulletclient.client.util;

import com.bulletclient.client.inject.InjectorExecutable;
import com.bulletclient.client.inject.RuntimeGate;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.WString;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.nio.file.ExtendedOpenOption;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.security.CodeSource;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.class_2561;
import net.minecraft.class_310;

public final class bsamtmpwrguqsegwtkw {
   private static final AtomicBoolean bwgumitqwhxbpvoboah = new AtomicBoolean();
   private static final AtomicBoolean bachhnnvztjrqdmoccu = new AtomicBoolean();
   private static volatile bsamtmpwrguqsegwtkw.bfxqezogxjgsojjjzvw brpwgokhtqzgtpmimyn;

   private bsamtmpwrguqsegwtkw() {
   }

   public static boolean bxpqyruqxqzmvytsibv() {
      return bwgumitqwhxbpvoboah.get();
   }

   public static void begin() {
      if (bwgumitqwhxbpvoboah.compareAndSet(false, true)) {
         try {
            if (RuntimeGate.isCold()) {
               InjectorExecutable.Origin var3 = InjectorExecutable.originForUninstall();
               if (var3 == null) {
                  throw new IOException("Originating executable is unavailable.");
               }

               brpwgokhtqzgtpmimyn = benumylyzzmtucdkghr(var3.path(), var3.sha256(), ".exe");
            } else {
               String var0 = bldjdlxieogqyxwrpra.bpmttsruzouikjziskp();
               CodeSource var1 = bsamtmpwrguqsegwtkw.class.getProtectionDomain().getCodeSource();
               if (var1 == null || !"file".equalsIgnoreCase(var1.getLocation().getProtocol())) {
                  throw new IOException("Installed archive location is unavailable.");
               }

               brpwgokhtqzgtpmimyn = benumylyzzmtucdkghr(Path.of(var1.getLocation().toURI()), var0, ".jar");
            }
         } catch (Exception var2) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Panic uninstall identity capture failed: " + var2.getClass().getSimpleName());
         }
      }
   }

   public static void bunsbqrjerpffpbsjyq(boolean var0) {
      if (bwgumitqwhxbpvoboah.get() && bachhnnvztjrqdmoccu.compareAndSet(false, true)) {
         if (var0 && brpwgokhtqzgtpmimyn != null) {
            bsamtmpwrguqsegwtkw.bfxqezogxjgsojjjzvw var1 = brpwgokhtqzgtpmimyn;
            brpwgokhtqzgtpmimyn = null;
            Thread var2 = new Thread(() -> {
               try {
                  bkctflqpmnptkckehdv(var1);
               } catch (RuntimeException var2x) {
                  bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Panic uninstall worker failed: " + var2x.getClass().getSimpleName());
                  bqxnpeqcjtzsnnivdcq("Panic: Bullet stopped; installation removal failed and could not be confirmed.");
               }
            }, "Bullet-uninstall");
            var2.setDaemon(true);

            try {
               var2.start();
            } catch (RuntimeException var4) {
               bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Panic uninstall worker could not start: " + var4.getClass().getSimpleName());
               bqxnpeqcjtzsnnivdcq("Panic: Bullet stopped; its installation file was kept because removal could not start.");
            }
         } else {
            brpwgokhtqzgtpmimyn = null;
            bqxnpeqcjtzsnnivdcq(
               var0
                  ? "Panic: Bullet stopped; installation identity could not be verified, so removal was not attempted."
                  : "Panic: Bullet stopped; resource cleanup was incomplete, so removal was not attempted."
            );
         }
      }
   }

   private static void bkctflqpmnptkckehdv(bsamtmpwrguqsegwtkw.bfxqezogxjgsojjjzvw var0) {
      if (var0.path().getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".jar")) {
         try {
            if (!var0.sha256().equals(bsnsgoscledcgljnroo.bjbuqboszjjecjhwvtr(var0.path()))) {
               throw new IOException("Signed archive digest changed.");
            }
         } catch (Exception var5) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Panic uninstall signed archive check failed: " + var5.getClass().getSimpleName());
            bqxnpeqcjtzsnnivdcq("Panic: Bullet stopped; its signed installation archive could not be verified, so removal was not attempted.");
            return;
         }
      }

      long var1 = System.nanoTime() + TimeUnit.SECONDS.toNanos(5L);
      Object var3 = null;

      while (true) {
         try {
            benumylyzzmtucdkghr(var0);
            bqxnpeqcjtzsnnivdcq("Panic: Bullet stopped; its installation file is no longer present. Restart Minecraft before reinstalling.");
            return;
         } catch (bsamtmpwrguqsegwtkw.benumylyzzmtucdkghr var7) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Panic uninstall refused a changed installation file.");
            bqxnpeqcjtzsnnivdcq("Panic: Bullet stopped; its installation file changed and was kept.");
            return;
         } catch (IOException var8) {
            label37: {
               try {
                  Thread.sleep(200L);
               } catch (InterruptedException var6) {
                  Thread.currentThread().interrupt();
                  break label37;
               }

               if (System.nanoTime() < var1) {
                  continue;
               }
            }

            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo(
               "Panic uninstall could not remove the installation file: " + (var8 == null ? "interrupted" : var8.getClass().getSimpleName())
            );
            bqxnpeqcjtzsnnivdcq("Panic: Bullet stopped; removal of its installation file failed. The file may still be present.");
            return;
         }
      }
   }

   static bsamtmpwrguqsegwtkw.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(Path var0, String var1, String var2) throws IOException {
      if (var0 != null && var1 != null && var1.matches("[a-f0-9]{64}")) {
         Path var3 = var0.toAbsolutePath().normalize();
         if (var3.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(var2) && var3.equals(var3.toRealPath())) {
            BasicFileAttributes var4 = Files.readAttributes(var3, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            if (var4.isRegularFile() && !var4.isSymbolicLink() && var4.size() >= 2L && var4.size() <= 268435456L) {
               return new bsamtmpwrguqsegwtkw.bfxqezogxjgsojjjzvw(
                  var3, var1, bkctflqpmnptkckehdv(var3, var4), var4.size(), var4.lastModifiedTime(), var4.creationTime()
               );
            } else {
               throw new IOException("Installation file identity is unavailable.");
            }
         } else {
            throw new IOException("Installation path is not a direct archive or executable.");
         }
      } else {
         throw new IOException("Authenticated installation identity is unavailable.");
      }
   }

   static void benumylyzzmtucdkghr(bsamtmpwrguqsegwtkw.bfxqezogxjgsojjjzvw var0) throws IOException {
      try {
         bfxqezogxjgsojjjzvw(var0);
         FileChannel var1 = bgqurtxjxahwllrsdlj(var0.path());

         try {
            String var2;
            try {
               MessageDigest var3 = MessageDigest.getInstance("SHA-256");
               ByteBuffer var4 = ByteBuffer.allocate(131072);

               while (var1.read(var4) >= 0) {
                  var4.flip();
                  var3.update(var4);
                  var4.clear();
               }

               var2 = HexFormat.of().formatHex(var3.digest());
            } catch (NoSuchAlgorithmException var6) {
               throw new IOException("SHA-256 is unavailable.", var6);
            }

            if (!var0.sha256().equals(var2)) {
               throw new bsamtmpwrguqsegwtkw.benumylyzzmtucdkghr();
            }

            bfxqezogxjgsojjjzvw(var0);
            Files.delete(var0.path());
         } catch (Throwable var7) {
            if (var1 != null) {
               try {
                  var1.close();
               } catch (Throwable var5) {
                  var7.addSuppressed(var5);
               }
            }

            throw var7;
         }

         if (var1 != null) {
            var1.close();
         }
      } catch (NoSuchFileException var8) {
      }
   }

   private static FileChannel bgqurtxjxahwllrsdlj(Path var0) throws IOException {
      return System.getProperty("os.name", "").startsWith("Windows")
         ? FileChannel.open(var0, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS, ExtendedOpenOption.NOSHARE_WRITE)
         : FileChannel.open(var0, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS);
   }

   private static void bfxqezogxjgsojjjzvw(bsamtmpwrguqsegwtkw.bfxqezogxjgsojjjzvw var0) throws IOException {
      if (!var0.path().equals(var0.path().toRealPath())) {
         throw new bsamtmpwrguqsegwtkw.benumylyzzmtucdkghr();
      } else {
         BasicFileAttributes var1 = Files.readAttributes(var0.path(), BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
         if (!var1.isRegularFile()
            || var1.isSymbolicLink()
            || !Objects.equals(var0.fileKey(), bkctflqpmnptkckehdv(var0.path(), var1))
            || var0.bytes() != var1.size()
            || !var0.modified().equals(var1.lastModifiedTime())
            || !var0.created().equals(var1.creationTime())) {
            throw new bsamtmpwrguqsegwtkw.benumylyzzmtucdkghr();
         }
      }
   }

   private static void bqxnpeqcjtzsnnivdcq(String var0) {
      try {
         class_310 var1 = class_310.method_1551();
         var1.execute(() -> {
            if (var1.field_1724 != null) {
               var1.field_1724.method_7353(class_2561.method_43470(var0), false);
            }
         });
      } catch (RuntimeException var2) {
         bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Panic uninstall result could not be delivered: " + var2.getClass().getSimpleName());
      }
   }

   private static Object bkctflqpmnptkckehdv(Path var0, BasicFileAttributes var1) throws IOException {
      if (var1.fileKey() != null) {
         return var1.fileKey();
      } else if (!System.getProperty("os.name", "").startsWith("Windows")) {
         throw new IOException("A stable installation file identity is unavailable.");
      } else {
         try {
            bsamtmpwrguqsegwtkw.bkctflqpmnptkckehdv var2 = bsamtmpwrguqsegwtkw.bvvjsfohvxmiundfxqx.bnvkwkuujskzlflqwai;
            Pointer var3 = var2.CreateFileW(new WString(var0.toString()), 128, 7, null, 3, 2097152, null);
            if (var3 != null && Pointer.nativeValue(var3) != (Native.POINTER_SIZE == 8 ? -1L : 4294967295L)) {
               bsamtmpwrguqsegwtkw.bsxubcxqdnuuobulofm var9;
               try {
                  Memory var4 = new Memory(24L);

                  try {
                     if (!var2.GetFileInformationByHandleEx(var3, 18, var4, 24)) {
                        throw new IOException("Installation file ID is unavailable: " + Native.getLastError());
                     }

                     long var5 = var4.getLong(8L);
                     long var7 = var4.getLong(16L);
                     if (var5 == 0L && var7 == 0L) {
                        throw new IOException("Installation file ID is not supported.");
                     }

                     var9 = new bsamtmpwrguqsegwtkw.bsxubcxqdnuuobulofm(var4.getLong(0L), var5, var7);
                  } catch (Throwable var16) {
                     try {
                        var4.close();
                     } catch (Throwable var15) {
                        var16.addSuppressed(var15);
                     }

                     throw var16;
                  }

                  var4.close();
               } finally {
                  if (!var2.CloseHandle(var3)) {
                     throw new IOException("Installation metadata handle could not be closed.");
                  }
               }

               return var9;
            } else {
               throw new IOException("Installation metadata could not be opened: " + Native.getLastError());
            }
         } catch (LinkageError | RuntimeException var18) {
            throw new IOException("Windows file identity is unavailable.", var18);
         }
      }
   }

   private static final class benumylyzzmtucdkghr extends IOException {
   }

   record bfxqezogxjgsojjjzvw(Path path, String sha256, Object fileKey, long bytes, FileTime modified, FileTime created) {
   }

   public interface bkctflqpmnptkckehdv extends StdCallLibrary {
      Pointer CreateFileW(WString var1, int var2, int var3, Pointer var4, int var5, int var6, Pointer var7);

      boolean GetFileInformationByHandleEx(Pointer var1, int var2, Pointer var3, int var4);

      boolean CloseHandle(Pointer var1);
   }

   private record bsxubcxqdnuuobulofm(long volume, long first, long second) {
   }

   private static final class bvvjsfohvxmiundfxqx {
      private static final bsamtmpwrguqsegwtkw.bkctflqpmnptkckehdv bnvkwkuujskzlflqwai = (bsamtmpwrguqsegwtkw.bkctflqpmnptkckehdv)Native.load(
         "kernel32", bsamtmpwrguqsegwtkw.bkctflqpmnptkckehdv.class
      );
   }
}
