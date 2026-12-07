package com.bulletclient.client.release;

import com.sun.nio.file.ExtendedOpenOption;
import java.io.EOFException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.CodeSource;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HexFormat;

public final class WindowsArchiveVerification {
   static final String bfbkhfnrolojttoipeo = "assets/bulletclient/native/windows-x86_64/bullet-archive-verify.dll";
   private static final int bkrhvgczaizrerigrie = 32;
   private static final int beagpwnxamjrwqwzeki = 34404;
   private static final String blvlztrnnladssgzyxn = "bullet-archive-platform";
   private static final boolean bvahfaqzcndqhowoutq = System.mapLibraryName("bullet-archive-platform").equals("bullet-archive-platform.dll");
   private static Boolean bhvdbukctlanzmcbyth;
   private static boolean bmjlybokiffcoyrpkyy;
   private static WindowsArchiveVerification.bkctflqpmnptkckehdv bkpfjhkvupliimbmxbk;

   private WindowsArchiveVerification() {
   }

   public static synchronized byte[] btewvctgzwuxdhjclwb(Path var0) throws IOException, GeneralSecurityException {
      if (bvahfaqzcndqhowoutq && bmeogjydyputspjhxyu()) {
         Path var1 = var0.toRealPath();
         if (bkpfjhkvupliimbmxbk != null && !bkpfjhkvupliimbmxbk.archive().equals(var1)) {
            throw new GeneralSecurityException("The executing Windows release archive path changed.");
         } else {
            try {
               FileChannel var2 = bdyoawrbljahdmcyqqi(var1);

               byte[] var4;
               try {
                  if (bkpfjhkvupliimbmxbk == null) {
                     if (bmjlybokiffcoyrpkyy) {
                        throw new GeneralSecurityException("The Windows archive verifier failed to initialize.");
                     }

                     bmjlybokiffcoyrpkyy = true;
                     brtrqdjaojhkiehriqq(SignedReleasePreLaunch.bkctflqpmnptkckehdv(var1, var2));
                  }

                  byte[] var3 = readArchiveSha256(var1.toString());
                  if (var3 == null || var3.length != 32) {
                     throw new GeneralSecurityException("The Windows verifier could not measure the executing archive.");
                  }

                  SignedReleasePreLaunch.bkctflqpmnptkckehdv(var1, HexFormat.of().formatHex(var3));
                  if (bkpfjhkvupliimbmxbk == null) {
                     bkpfjhkvupliimbmxbk = new WindowsArchiveVerification.bkctflqpmnptkckehdv(var1, (byte[])var3.clone());
                  } else if (!MessageDigest.isEqual(bkpfjhkvupliimbmxbk.digest(), var3)) {
                     throw new GeneralSecurityException("The executing Windows release archive changed after validation.");
                  }

                  var4 = var3;
               } catch (Throwable var6) {
                  if (var2 != null) {
                     try {
                        var2.close();
                     } catch (Throwable var5) {
                        var6.addSuppressed(var5);
                     }
                  }

                  throw var6;
               }

               if (var2 != null) {
                  var2.close();
               }

               return var4;
            } catch (IllegalCallerException | LinkageError var7) {
               throw new GeneralSecurityException("The signed Windows archive verifier could not be used.", var7);
            }
         }
      } else {
         return null;
      }
   }

   private static boolean bmeogjydyputspjhxyu() throws IOException, GeneralSecurityException {
      if (bhvdbukctlanzmcbyth != null) {
         return bhvdbukctlanzmcbyth;
      } else {
         String var0 = (String)ProcessHandle.current()
            .info()
            .command()
            .orElseThrow(() -> new GeneralSecurityException("The Windows process image could not be determined."));
         FileChannel var1 = FileChannel.open(Path.of(var0), StandardOpenOption.READ);

         boolean var7;
         try {
            ByteBuffer var2 = bkctflqpmnptkckehdv(var1, 0L, 64);
            if (var2.getShort(0) != 23117) {
               throw new GeneralSecurityException("The Windows process has no DOS header.");
            }

            long var3 = Integer.toUnsignedLong(var2.getInt(60));
            if (var3 < 64L || var3 > var1.size() - 6L) {
               throw new GeneralSecurityException("The Windows process has an invalid PE header offset.");
            }

            ByteBuffer var5 = bkctflqpmnptkckehdv(var1, var3, 6);
            if (var5.getInt() != 17744) {
               throw new GeneralSecurityException("The Windows process has an invalid PE signature.");
            }

            int var6 = Short.toUnsignedInt(var5.getShort());

            bhvdbukctlanzmcbyth = switch (var6) {
               case 332, 452, 43620 -> false;
               case 34404 -> true;
               default -> throw new GeneralSecurityException("Unsupported Windows process architecture.");
            };
            var7 = bhvdbukctlanzmcbyth;
         } catch (Throwable var9) {
            if (var1 != null) {
               try {
                  var1.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }
            }

            throw var9;
         }

         if (var1 != null) {
            var1.close();
         }

         return var7;
      }
   }

   private static ByteBuffer bkctflqpmnptkckehdv(FileChannel var0, long var1, int var3) throws IOException {
      ByteBuffer var4 = ByteBuffer.allocate(var3).order(ByteOrder.LITTLE_ENDIAN);
      var0.position(var1);

      while (var4.hasRemaining()) {
         if (var0.read(var4) < 0) {
            throw new EOFException("The Windows process image header is truncated.");
         }
      }

      return var4.flip();
   }

   private static FileChannel bdyoawrbljahdmcyqqi(Path var0) throws IOException {
      return FileChannel.open(var0, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS, ExtendedOpenOption.NOSHARE_WRITE, ExtendedOpenOption.NOSHARE_DELETE);
   }

   static FileChannel bzkstwxwvmfnbzwwxya(Path var0) throws IOException {
      return bvahfaqzcndqhowoutq ? bdyoawrbljahdmcyqqi(var0) : FileChannel.open(var0, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS);
   }

   private static void brtrqdjaojhkiehriqq(byte[] var0) throws IOException, GeneralSecurityException {
      Path var1 = Files.createTempDirectory("bullet-archive-verifier-").toRealPath();
      Path var2 = var1.resolve("bullet-archive-verify.dll");
      var1.toFile().deleteOnExit();
      var2.toFile().deleteOnExit();
      Files.write(var2, var0, new OpenOption[]{StandardOpenOption.WRITE, StandardOpenOption.CREATE_NEW, LinkOption.NOFOLLOW_LINKS});
      FileChannel var3 = bdyoawrbljahdmcyqqi(var2);

      try {
         byte[] var4 = Channels.newInputStream(var3).readNBytes(var0.length + 1);
         if (!Arrays.equals(var0, var4)) {
            throw new GeneralSecurityException("The extracted Windows archive verifier changed before loading.");
         }

         System.load(var2.toString());
      } catch (Throwable var7) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var3 != null) {
         var3.close();
      }
   }

   private static native byte[] readArchiveSha256(String var0);

   private static native boolean verifyEd25519(byte[] var0, byte[] var1, byte[] var2);

   public static synchronized Boolean bkctflqpmnptkckehdv(byte[] var0, byte[] var1, byte[] var2) throws IOException, GeneralSecurityException {
      if (bvahfaqzcndqhowoutq && bmeogjydyputspjhxyu()) {
         if (var0 != null && var1 != null && var2 != null && var0.length <= 16384 && var1.length == 64 && var2.length == 44) {
            CodeSource var3 = WindowsArchiveVerification.class.getProtectionDomain().getCodeSource();
            if (var3 != null && "file".equals(var3.getLocation().getProtocol())) {
               Path var4;
               try {
                  var4 = Path.of(var3.getLocation().toURI()).toRealPath();
               } catch (URISyntaxException var7) {
                  throw new GeneralSecurityException("Invalid verifier archive identity.", var7);
               }

               if (bkpfjhkvupliimbmxbk == null) {
                  btewvctgzwuxdhjclwb(var4);
               } else if (!bkpfjhkvupliimbmxbk.archive().equals(var4)) {
                  throw new GeneralSecurityException("The verifier archive identity changed.");
               }

               try {
                  return verifyEd25519(var0, var1, var2);
               } catch (LinkageError var6) {
                  throw new GeneralSecurityException("The native signature verifier could not be used.", var6);
               }
            } else {
               throw new GeneralSecurityException("The native signature verifier requires an authenticated release archive.");
            }
         } else {
            return false;
         }
      } else {
         return null;
      }
   }

   private record bkctflqpmnptkckehdv(Path archive, byte[] digest) {
   }
}
