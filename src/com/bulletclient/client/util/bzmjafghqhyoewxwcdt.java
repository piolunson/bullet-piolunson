package com.bulletclient.client.util;

import com.sun.jna.Pointer;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.Locale;

final class bzmjafghqhyoewxwcdt {
   static final byte[] bnktvzyrjccbhpyrebj = "BLT-ANDROID-KS-1:".getBytes(StandardCharsets.US_ASCII);
   private static final String bufhmdxhlnpqaykchjp = "com.bulletclient.license.v1";
   private static volatile Path bsxrjrpunaviibazjac;

   private bzmjafghqhyoewxwcdt() {
   }

   static boolean bqicpcwmyxltdyluuvw() {
      return bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu() == bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.ANDROID;
   }

   static boolean brjqttddbrfiiiwcmpn() {
      boolean var0 = System.getenv("DALVIK_JAVAVM") != null || System.getenv("DALVIK_APPLICATION") != null;
      return !var0 || bszckwcugsbsuzhekpq.bgivfxvmcwohsywhfpz();
   }

   static String deviceId() throws Exception {
      if (brjqttddbrfiiiwcmpn()) {
         return bszckwcugsbsuzhekpq.deviceId();
      } else {
         String var1;
         try (bylqppvrivjcegolaag var0 = bqgagrsymvnhgkhrqkg()) {
            var1 = benumylyzzmtucdkghr(var0);
         }

         return var1;
      }
   }

   static Path bxqknexmvkvssqxduhe() throws Exception {
      if (brjqttddbrfiiiwcmpn()) {
         return bszckwcugsbsuzhekpq.bxqknexmvkvssqxduhe();
      } else {
         Path var0 = bsxrjrpunaviibazjac;
         if (var0 != null) {
            return var0;
         } else {
            Path var4;
            try (bylqppvrivjcegolaag var1 = bqgagrsymvnhgkhrqkg()) {
               Pointer var2 = var1.bkctflqpmnptkckehdv(blytdzwjrdeliyvjrem(), "getNoBackupFilesDir", "()Ljava/io/File;");
               Path var3 = Path.of(var1.bkctflqpmnptkckehdv(var1.bkctflqpmnptkckehdv(var2, "getAbsolutePath", "()Ljava/lang/String;")));
               if (!var3.isAbsolute()) {
                  throw new IOException("Android private storage unavailable");
               }

               bsxrjrpunaviibazjac = var3.resolve("bulletclient").resolve("state.dat");
               var4 = bsxrjrpunaviibazjac;
            }

            return var4;
         }
      }
   }

   static synchronized byte[] bvgzgwrclrwtmyyzdmz(byte[] var0) throws Exception {
      if (brjqttddbrfiiiwcmpn()) {
         try {
            return bszckwcugsbsuzhekpq.bvgzgwrclrwtmyyzdmz(var0);
         } catch (LinkageError | Exception var7) {
            throw new bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(5, var7);
         }
      } else {
         byte var1 = 1;

         try {
            byte[] var5;
            try (bylqppvrivjcegolaag var2 = bqgagrsymvnhgkhrqkg()) {
               var1 = 2;
               String var3 = benumylyzzmtucdkghr(var2);
               var1 = 3;
               Pointer var4 = bkctflqpmnptkckehdv(var2, true);
               var1 = 4;
               var5 = bkctflqpmnptkckehdv(var2, var4, var0, var3);
            }

            return var5;
         } catch (LinkageError | Exception var9) {
            throw new bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(var1, var9);
         }
      }
   }

   static String bkctflqpmnptkckehdv(Exception var0) {
      int var1 = var0 instanceof bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv var2 ? var2.bnigonpkbjfyllqxlbz : 0;

      return switch (var1) {
         case 1 -> "Zalith Android bridge unavailable (A1)";
         case 2 -> "Android device identity unavailable (A2)";
         case 3 -> "Android Keystore unavailable (A3)";
         case 4 -> "Android license encryption unavailable (A4)";
         case 5 -> "Android private storage or DRM identity unavailable (A5)";
         default -> "Android credential protection unavailable (A0)";
      };
   }

   static synchronized byte[] bssjifcbliuubueddkh(byte[] var0) throws Exception {
      if (bmokwetlxfskrvcwkdm.bhchzcpptyvoksmewkr(var0)) {
         return bszckwcugsbsuzhekpq.bssjifcbliuubueddkh(var0);
      } else {
         byte[] var2;
         try (bylqppvrivjcegolaag var1 = bqgagrsymvnhgkhrqkg()) {
            var2 = benumylyzzmtucdkghr(var1, bkctflqpmnptkckehdv(var1, false), var0, benumylyzzmtucdkghr(var1));
         }

         return var2;
      }
   }

   static boolean bhchzcpptyvoksmewkr(byte[] var0) {
      return var0.length >= bnktvzyrjccbhpyrebj.length && Arrays.equals(bnktvzyrjccbhpyrebj, Arrays.copyOf(var0, bnktvzyrjccbhpyrebj.length));
   }

   static byte[] bkctflqpmnptkckehdv(bylqppvrivjcegolaag var0, Pointer var1, byte[] var2, String var3) throws Exception {
      if (var2.length > 16384 - bnktvzyrjccbhpyrebj.length - 28) {
         throw new IOException("Android credential is too large");
      } else {
         Pointer var4 = bkctflqpmnptkckehdv(var0);
         var0.benumylyzzmtucdkghr(var4, "init", "(ILjava/security/Key;)V", 1, var1);
         var0.benumylyzzmtucdkghr(var4, "updateAAD", "([B)V", var0.bqvfnbleutdmpguxhqn(bfeqxhnzoekzwzpzbhj(var3)));
         byte[] var5 = var0.benumylyzzmtucdkghr(var0.bkctflqpmnptkckehdv(var4, "doFinal", "([B)[B", var0.bqvfnbleutdmpguxhqn(var2)));
         byte[] var6 = var0.benumylyzzmtucdkghr(var0.bkctflqpmnptkckehdv(var4, "getIV", "()[B"));
         if (var6.length == 12 && var5.length >= 16) {
            byte[] var7 = Arrays.copyOf(bnktvzyrjccbhpyrebj, bnktvzyrjccbhpyrebj.length + 12 + var5.length);
            System.arraycopy(var6, 0, var7, bnktvzyrjccbhpyrebj.length, 12);
            System.arraycopy(var5, 0, var7, bnktvzyrjccbhpyrebj.length + 12, var5.length);
            return var7;
         } else {
            throw new IOException("Invalid Android GCM result");
         }
      }
   }

   static byte[] benumylyzzmtucdkghr(bylqppvrivjcegolaag var0, Pointer var1, byte[] var2, String var3) throws Exception {
      if (bhchzcpptyvoksmewkr(var2) && var2.length >= bnktvzyrjccbhpyrebj.length + 28 && var2.length <= 16384) {
         Pointer var4 = var0.bqvfnbleutdmpguxhqn(Arrays.copyOfRange(var2, bnktvzyrjccbhpyrebj.length, bnktvzyrjccbhpyrebj.length + 12));
         Pointer var5 = var0.bkctflqpmnptkckehdv("javax/crypto/spec/GCMParameterSpec", "(I[B)V", 128, var4);
         Pointer var6 = bkctflqpmnptkckehdv(var0);
         var0.benumylyzzmtucdkghr(var6, "init", "(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V", 2, var1, var5);
         var0.benumylyzzmtucdkghr(var6, "updateAAD", "([B)V", var0.bqvfnbleutdmpguxhqn(bfeqxhnzoekzwzpzbhj(var3)));
         return var0.benumylyzzmtucdkghr(
            var0.bkctflqpmnptkckehdv(
               var6, "doFinal", "([B)[B", var0.bqvfnbleutdmpguxhqn(Arrays.copyOfRange(var2, bnktvzyrjccbhpyrebj.length + 12, var2.length))
            )
         );
      } else {
         throw new IOException("Unknown Android credential format");
      }
   }

   private static Pointer bkctflqpmnptkckehdv(bylqppvrivjcegolaag var0) throws Exception {
      return var0.bkctflqpmnptkckehdv(
         "javax/crypto/Cipher", "getInstance", "(Ljava/lang/String;)Ljavax/crypto/Cipher;", var0.bceidagvmxdbokscogo("AES/GCM/NoPadding")
      );
   }

   private static byte[] bfeqxhnzoekzwzpzbhj(String var0) {
      return ("BulletClient-License-Android-v1|" + var0).getBytes(StandardCharsets.US_ASCII);
   }

   private static Pointer bkctflqpmnptkckehdv(bylqppvrivjcegolaag var0, boolean var1) throws Exception {
      Path var2 = bxqknexmvkvssqxduhe().getParent();
      Files.createDirectories(var2);
      FileChannel var3 = FileChannel.open(var2.resolve("keystore.lock"), StandardOpenOption.CREATE, StandardOpenOption.WRITE);

      Pointer var5;
      try {
         FileLock var4 = var3.lock();

         try {
            var5 = benumylyzzmtucdkghr(var0, var1);
         } catch (Throwable var9) {
            if (var4 != null) {
               try {
                  var4.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }
            }

            throw var9;
         }

         if (var4 != null) {
            var4.close();
         }
      } catch (Throwable var10) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var7) {
               var10.addSuppressed(var7);
            }
         }

         throw var10;
      }

      if (var3 != null) {
         var3.close();
      }

      return var5;
   }

   private static Pointer benumylyzzmtucdkghr(bylqppvrivjcegolaag var0, boolean var1) throws Exception {
      Pointer var2 = var0.bkctflqpmnptkckehdv(
         "java/security/KeyStore", "getInstance", "(Ljava/lang/String;)Ljava/security/KeyStore;", var0.bceidagvmxdbokscogo("AndroidKeyStore")
      );
      var0.benumylyzzmtucdkghr(var2, "load", "(Ljava/io/InputStream;[C)V", null, null);
      Pointer var3 = var0.bceidagvmxdbokscogo("com.bulletclient.license.v1");
      Pointer var4 = var0.bkctflqpmnptkckehdv(var2, "getKey", "(Ljava/lang/String;[C)Ljava/security/Key;", var3, null);
      if (var4 != null) {
         return var4;
      } else if (!var1) {
         throw new IOException("Android credential key is unavailable");
      } else {
         Pointer var5 = var0.bkctflqpmnptkckehdv(
            "javax/crypto/KeyGenerator",
            "getInstance",
            "(Ljava/lang/String;Ljava/lang/String;)Ljavax/crypto/KeyGenerator;",
            var0.bceidagvmxdbokscogo("AES"),
            var0.bceidagvmxdbokscogo("AndroidKeyStore")
         );
         Pointer var6 = var0.bkctflqpmnptkckehdv("android/security/keystore/KeyGenParameterSpec$Builder", "(Ljava/lang/String;I)V", var3, 3);
         String var7 = "Landroid/security/keystore/KeyGenParameterSpec$Builder;";
         var0.bkctflqpmnptkckehdv(var6, "setBlockModes", "([Ljava/lang/String;)" + var7, var0.bdqicpzorlqgkkhgbee("GCM"));
         var0.bkctflqpmnptkckehdv(var6, "setEncryptionPaddings", "([Ljava/lang/String;)" + var7, var0.bdqicpzorlqgkkhgbee("NoPadding"));
         var0.bkctflqpmnptkckehdv(var6, "setKeySize", "(I)" + var7, 256);
         var0.bkctflqpmnptkckehdv(var6, "setRandomizedEncryptionRequired", "(Z)" + var7, true);
         Pointer var8 = var0.bkctflqpmnptkckehdv(var6, "build", "()Landroid/security/keystore/KeyGenParameterSpec;");
         var0.benumylyzzmtucdkghr(var5, "init", "(Ljava/security/spec/AlgorithmParameterSpec;)V", var8);
         return bylqppvrivjcegolaag.bfxqezogxjgsojjjzvw(var0.bkctflqpmnptkckehdv(var5, "generateKey", "()Ljavax/crypto/SecretKey;"));
      }
   }

   private static String benumylyzzmtucdkghr(bylqppvrivjcegolaag var0) throws Exception {
      Pointer var1 = blytdzwjrdeliyvjrem();
      Pointer var2 = var0.bkctflqpmnptkckehdv(var1, "getContentResolver", "()Landroid/content/ContentResolver;");
      String var3 = var0.bkctflqpmnptkckehdv(
         var0.bkctflqpmnptkckehdv(
            "android/provider/Settings$Secure",
            "getString",
            "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;",
            var2,
            var0.bceidagvmxdbokscogo("android_id")
         )
      );
      if (var3.matches("[0-9a-fA-F]{16}") && !var3.equals("0000000000000000") && !var3.equalsIgnoreCase("9774d56d682e549c")) {
         String var4 = var0.bkctflqpmnptkckehdv(var0.bkctflqpmnptkckehdv(var1, "getPackageName", "()Ljava/lang/String;"));
         byte[] var5 = MessageDigest.getInstance("SHA-256")
            .digest(("bullet-device|android-v1|" + var4 + "|" + var3.toLowerCase(Locale.ROOT)).getBytes(StandardCharsets.UTF_8));
         return HexFormat.of().formatHex(var5, 0, 16);
      } else {
         throw new IOException("Android device identity unavailable");
      }
   }

   private static bylqppvrivjcegolaag bqgagrsymvnhgkhrqkg() throws Exception {
      if (!bqicpcwmyxltdyluuvw()) {
         throw new IOException("Android runtime required");
      } else {
         return new bylqppvrivjcegolaag(bgwhwihbukxgcmfkmlw(System.getenv("DALVIK_JAVAVM"), false));
      }
   }

   private static Pointer blytdzwjrdeliyvjrem() throws Exception {
      return bgwhwihbukxgcmfkmlw(System.getenv("DALVIK_APPLICATION"), true);
   }

   static Pointer bgwhwihbukxgcmfkmlw(String var0, boolean var1) throws IOException {
      try {
         if (var0 != null && !var0.isBlank()) {
            boolean var2 = var0.startsWith("0x") || var0.startsWith("0X");
            long var3 = !var1 && !var2 ? Long.parseLong(var0) : Long.parseUnsignedLong(var2 ? var0.substring(2) : var0, 16);
            if (var3 == 0L) {
               throw new NumberFormatException();
            } else {
               return new Pointer(var3);
            }
         } else {
            throw new NumberFormatException();
         }
      } catch (NumberFormatException var5) {
         throw new IOException("Zalith Android bridge unavailable");
      }
   }

   private static final class bkctflqpmnptkckehdv extends IOException {
      final int bnigonpkbjfyllqxlbz;

      bkctflqpmnptkckehdv(int var1, Throwable var2) {
         super("Android secure storage unavailable", var2);
         this.bnigonpkbjfyllqxlbz = var1;
      }
   }
}
