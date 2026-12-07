package com.bulletclient.client.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.lwjgl.system.JNI;
import org.lwjgl.system.Library;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.Pointer;
import org.lwjgl.system.SharedLibrary;

final class bszckwcugsbsuzhekpq {
   private static final Pattern bywmsawfiqppfqwwpor = Pattern.compile(
      "^(/data/(?:user/[0-9]+|data)/([A-Za-z_][A-Za-z0-9_]*(?:\\.[A-Za-z_][A-Za-z0-9_]*)+))(?:/.*)?$"
   );
   private static final byte[] bvmztdpurvcxugkhflf = HexFormat.of().parseHex("edef8ba979d64acea3c827dcd51d21ed");
   private static volatile bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv bfgyxwvqabspqkffuer;

   private bszckwcugsbsuzhekpq() {
   }

   static String bndngovepvzafusnezu(String var0) throws IOException {
      if (var0 == null) {
         throw new IOException("Android private storage unavailable");
      } else {
         Matcher var1 = bywmsawfiqppfqwwpor.matcher(var0);
         if (!var1.matches()) {
            throw new IOException("Android private storage unavailable");
         } else {
            return var1.group(1);
         }
      }
   }

   static boolean bgivfxvmcwohsywhfpz() {
      try {
         bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw var0 = bvhrelozojxfvdworsq();
         Path var1 = benumylyzzmtucdkghr(var0, false);
         Path var2 = var1.resolve("seed.bin");
         bkctflqpmnptkckehdv(var1, var0.uid, true);
         bkctflqpmnptkckehdv(var2, var0.uid, false);
         return Files.size(var2) == 32L;
      } catch (LinkageError | Exception var3) {
         return false;
      }
   }

   static String deviceId() throws Exception {
      return bxmzymnaqmzpxveylwg().device;
   }

   static Path bxqknexmvkvssqxduhe() throws Exception {
      bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw var0 = bvhrelozojxfvdworsq();
      Path var1 = bkctflqpmnptkckehdv(var0, true);
      return var1.resolve("bulletclient/state.dat");
   }

   static synchronized byte[] bvgzgwrclrwtmyyzdmz(byte[] var0) throws Exception {
      bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv var1 = bxmzymnaqmzpxveylwg();
      byte[] var2 = bkctflqpmnptkckehdv(var1, true);

      byte[] var3;
      try {
         var3 = bmokwetlxfskrvcwkdm.bkctflqpmnptkckehdv(var0, var2, var1.device, "android-private");
      } finally {
         Arrays.fill(var2, (byte)0);
      }

      return var3;
   }

   static synchronized byte[] bssjifcbliuubueddkh(byte[] var0) throws Exception {
      bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv var1 = bxmzymnaqmzpxveylwg();
      byte[] var2 = bkctflqpmnptkckehdv(var1, false);

      byte[] var3;
      try {
         var3 = bmokwetlxfskrvcwkdm.benumylyzzmtucdkghr(var0, var2, var1.device, "android-private");
      } finally {
         Arrays.fill(var2, (byte)0);
      }

      return var3;
   }

   private static bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv bxmzymnaqmzpxveylwg() throws Exception {
      bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv var0 = bfgyxwvqabspqkffuer;
      if (var0 != null) {
         return var0;
      } else {
         synchronized (bszckwcugsbsuzhekpq.class) {
            if (bfgyxwvqabspqkffuer != null) {
               return bfgyxwvqabspqkffuer;
            } else if (bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu() != bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.ANDROID) {
               throw new IOException("Android runtime required");
            } else {
               bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw var2 = bvhrelozojxfvdworsq();
               byte[] var3 = bfbwxlqpzmtueprgjeg();

               try {
                  bfgyxwvqabspqkffuer = new bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv(var2, bkctflqpmnptkckehdv(var3, var2.application, var2.uid));
               } finally {
                  Arrays.fill(var3, (byte)0);
               }

               return bfgyxwvqabspqkffuer;
            }
         }
      }
   }

   static String bkctflqpmnptkckehdv(byte[] var0, String var1, int var2) throws Exception {
      if (var0 != null
         && var0.length >= 8
         && var0.length <= 1024
         && var2 > 0
         && var1 != null
         && var1.matches("[A-Za-z_][A-Za-z0-9_]*(?:\\.[A-Za-z_][A-Za-z0-9_]*)+")) {
         boolean var3 = true;
         boolean var4 = true;

         for (byte var8 : var0) {
            var3 &= var8 == 0;
            var4 &= var8 == -1;
         }

         if (!var3 && !var4) {
            MessageDigest var9 = MessageDigest.getInstance("SHA-256");
            var9.update(("bullet-device|android-drm-v1|" + var1 + "|" + var2 + "|").getBytes(StandardCharsets.US_ASCII));
            var9.update(var0);
            return HexFormat.of().formatHex(var9.digest(), 0, 16);
         } else {
            throw new IOException("Android DRM identity unavailable");
         }
      } else {
         throw new IOException("Android DRM identity unavailable");
      }
   }

   private static bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw bvhrelozojxfvdworsq() throws IOException {
      if (bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu() != bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.ANDROID) {
         throw new IOException("Android runtime required");
      } else {
         int var0 = ((Number)Files.getAttribute(Path.of("/proc/self"), "unix:uid")).intValue();
         String[] var1 = new String[]{
            System.getenv("TMPDIR"), System.getProperty("java.io.tmpdir"), System.getProperty("java.home"), System.getenv("JAVA_HOME")
         };

         for (String var5 : var1) {
            try {
               Path var6 = Path.of(bndngovepvzafusnezu(var5)).toRealPath();
               Matcher var7 = bywmsawfiqppfqwwpor.matcher(var6.toString());
               if (var7.matches()
                  && var6.toString().equals(var7.group(1))
                  && ((Number)Files.getAttribute(var6, "unix:uid")).intValue() == var0
                  && var0 > 0
                  && (((Number)Files.getAttribute(var6, "unix:mode")).intValue() & 2) == 0) {
                  return new bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw(var6, var7.group(2), var0);
               }
            } catch (IllegalArgumentException | IOException var8) {
            }
         }

         throw new IOException("Android private application directory unavailable");
      }
   }

   private static byte[] bkctflqpmnptkckehdv(bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv var0, boolean var1) throws Exception {
      bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw var2 = var0.storage;
      Path var3 = benumylyzzmtucdkghr(var2, var1);
      Path var4 = var3.resolve("vault.lock");
      if (Files.exists(var4, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
         bkctflqpmnptkckehdv(var4, var2.uid, false);
      }

      FileChannel var5 = FileChannel.open(
         var4,
         Set.of(StandardOpenOption.CREATE, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS),
         PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------"))
      );

      byte[] var61;
      try {
         FileLock var6 = var5.lock();

         try {
            bkctflqpmnptkckehdv(var4, var2.uid, false);
            Path var7 = var3.resolve("seed.bin");
            if (!Files.exists(var7, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
               if (!var1) {
                  throw new IOException("Android private credential key unavailable");
               }

               byte[] var8 = new byte[32];
               new SecureRandom().nextBytes(var8);

               try {
                  FileChannel var9 = FileChannel.open(
                     var7,
                     Set.of(StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS),
                     PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------"))
                  );

                  try {
                     ByteBuffer var10 = ByteBuffer.wrap(var8);

                     while (var10.hasRemaining()) {
                        var9.write(var10);
                     }

                     var9.force(true);
                  } catch (Throwable var55) {
                     if (var9 != null) {
                        try {
                           var9.close();
                        } catch (Throwable var51) {
                           var55.addSuppressed(var51);
                        }
                     }

                     throw var55;
                  }

                  if (var9 != null) {
                     var9.close();
                  }
               } finally {
                  Arrays.fill(var8, (byte)0);
               }
            }

            bkctflqpmnptkckehdv(var7, var2.uid, false);
            if (Files.size(var7) != 32L) {
               throw new IOException("Invalid Android private credential key");
            }

            FileChannel var60 = FileChannel.open(var7, Set.of(StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS));

            byte[] var59;
            try {
               ByteBuffer var62 = ByteBuffer.allocate(33);

               try {
                  while (true) {
                     if (!var62.hasRemaining() || var60.read(var62) < 0) {
                        if (var62.position() != 32) {
                           throw new IOException("Invalid Android private credential key");
                        }

                        var59 = Arrays.copyOf(var62.array(), 32);
                        break;
                     }
                  }
               } finally {
                  Arrays.fill(var62.array(), (byte)0);
               }
            } catch (Throwable var54) {
               if (var60 != null) {
                  try {
                     var60.close();
                  } catch (Throwable var50) {
                     var54.addSuppressed(var50);
                  }
               }

               throw var54;
            }

            if (var60 != null) {
               var60.close();
            }

            try {
               var61 = bkctflqpmnptkckehdv(var59, var0.device);
            } finally {
               Arrays.fill(var59, (byte)0);
            }
         } catch (Throwable var57) {
            if (var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var49) {
                  var57.addSuppressed(var49);
               }
            }

            throw var57;
         }

         if (var6 != null) {
            var6.close();
         }
      } catch (Throwable var58) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var48) {
               var58.addSuppressed(var48);
            }
         }

         throw var58;
      }

      if (var5 != null) {
         var5.close();
      }

      return var61;
   }

   private static Path bkctflqpmnptkckehdv(bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw var0, boolean var1) throws IOException {
      Path var2 = var0.root.resolve("no_backup");
      if (var1) {
         Files.createDirectories(var2, PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------")));
      }

      if (!Files.isSymbolicLink(var2)
         && Files.isDirectory(var2, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})
         && ((Number)Files.getAttribute(var2, "unix:uid", LinkOption.NOFOLLOW_LINKS)).intValue() == var0.uid
         && (((Number)Files.getAttribute(var2, "unix:mode", LinkOption.NOFOLLOW_LINKS)).intValue() & 2) == 0
         && var2.toRealPath().equals(var2)) {
         return var2;
      } else {
         throw new IOException("Android no-backup directory unavailable");
      }
   }

   private static Path benumylyzzmtucdkghr(bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw var0, boolean var1) throws IOException {
      Path var2 = bkctflqpmnptkckehdv(var0, var1);
      Path var3 = var2.resolve(".bullet-vault-v1");
      if (var1) {
         Files.createDirectories(var3, PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------")));
      }

      bkctflqpmnptkckehdv(var3, var0.uid, true);
      if (!var3.toRealPath().getParent().equals(var2)) {
         throw new IOException("Android keyring is outside no-backup storage");
      } else {
         return var3;
      }
   }

   static byte[] bkctflqpmnptkckehdv(byte[] var0, String var1) throws Exception {
      if (var0.length == 32 && var1 != null && var1.matches("[0-9a-f]{32}")) {
         Mac var2 = Mac.getInstance("HmacSHA256");
         var2.init(new SecretKeySpec(var0, "HmacSHA256"));
         return var2.doFinal(("BulletClient-Android-private-key-v1|" + var1).getBytes(StandardCharsets.US_ASCII));
      } else {
         throw new IOException("Invalid Android key context");
      }
   }

   private static void bkctflqpmnptkckehdv(Path var0, int var1, boolean var2) throws IOException {
      if (Files.isSymbolicLink(var0)
         || (
            var2
               ? !Files.isDirectory(var0, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})
               : !Files.isRegularFile(var0, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})
         )
         || ((Number)Files.getAttribute(var0, "unix:uid", LinkOption.NOFOLLOW_LINKS)).intValue() != var1
         || (((Number)Files.getAttribute(var0, "unix:mode", LinkOption.NOFOLLOW_LINKS)).intValue() & 63) != 0) {
         throw new IOException("Android credential path is not private");
      }
   }

   private static byte[] bfbwxlqpzmtueprgjeg() throws IOException {
      SharedLibrary var0 = bszckwcugsbsuzhekpq.benumylyzzmtucdkghr.boolrgvgdhsdohgpefd;
      long var1 = bkctflqpmnptkckehdv(var0, "AMediaDrm_createByUUID");
      long var3 = bkctflqpmnptkckehdv(var0, "AMediaDrm_getPropertyByteArray");
      long var5 = bkctflqpmnptkckehdv(var0, "AMediaDrm_release");
      MemoryStack var7 = MemoryStack.stackPush();

      byte[] var18;
      try {
         ByteBuffer var8 = var7.malloc(bvmztdpurvcxugkhflf.length).put(bvmztdpurvcxugkhflf).flip();
         long var9 = JNI.invokePP(MemoryUtil.memAddress(var8), var1);
         if (var9 == 0L) {
            throw new IOException("Android DRM identity service unavailable");
         }

         try {
            ByteBuffer var11 = var7.calloc(2 * Pointer.POINTER_SIZE);
            int var12 = JNI.invokePPPI(var9, MemoryUtil.memAddress(var7.UTF8("deviceUniqueId")), MemoryUtil.memAddress(var11), var3);
            long var13 = MemoryUtil.memGetAddress(MemoryUtil.memAddress(var11));
            long var15 = MemoryUtil.memGetAddress(MemoryUtil.memAddress(var11) + Pointer.POINTER_SIZE);
            if (var12 != 0 || var13 == 0L || var15 < 8L || var15 > 1024L) {
               throw new IOException("Android DRM identity is unavailable or not provisioned");
            }

            byte[] var17 = new byte[(int)var15];
            MemoryUtil.memByteBuffer(var13, (int)var15).get(var17);
            var18 = var17;
         } finally {
            JNI.invokePV(var9, var5);
         }
      } catch (Throwable var25) {
         if (var7 != null) {
            try {
               var7.close();
            } catch (Throwable var23) {
               var25.addSuppressed(var23);
            }
         }

         throw var25;
      }

      if (var7 != null) {
         var7.close();
      }

      return var18;
   }

   private static long bkctflqpmnptkckehdv(SharedLibrary var0, String var1) throws IOException {
      long var2 = var0.getFunctionAddress(var1);
      if (var2 == 0L) {
         throw new IOException("Android public DRM API unavailable");
      } else {
         return var2;
      }
   }

   private static final class benumylyzzmtucdkghr {
      static final SharedLibrary boolrgvgdhsdohgpefd = Library.loadNative(bszckwcugsbsuzhekpq.class, "org.lwjgl", "mediandk");
   }

   private record bfxqezogxjgsojjjzvw(Path root, String application, int uid) {
   }

   private record bkctflqpmnptkckehdv(bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw storage, String device) {
   }
}
