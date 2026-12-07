package com.bulletclient.client.util;

import com.sun.jna.platform.win32.Crypt32Util;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public final class bljlricbmdzbpkbielw {
   private static final byte[] bincmzyqsobkvrrpbwi = "BLT-DPAPI-1:".getBytes(StandardCharsets.US_ASCII);
   private static final byte[] behuwhhezlnvddvxfyo = "BulletClient-License-v1".getBytes(StandardCharsets.UTF_8);

   private bljlricbmdzbpkbielw() {
   }

   public static boolean bhchzcpptyvoksmewkr(byte[] var0) {
      return btewvctgzwuxdhjclwb(var0) || bzmjafghqhyoewxwcdt.bhchzcpptyvoksmewkr(var0) || bmokwetlxfskrvcwkdm.bhchzcpptyvoksmewkr(var0);
   }

   public static byte[] bvgzgwrclrwtmyyzdmz(byte[] var0) throws Exception {
      if (bzmjafghqhyoewxwcdt.bqicpcwmyxltdyluuvw()) {
         return bkctflqpmnptkckehdv(var0, true);
      } else if (bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu() != bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.MAC
         && bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu() != bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.LINUX) {
         byte[] var1 = bfxqezogxjgsojjjzvw(var0, true);
         byte[] var2 = Arrays.copyOf(bincmzyqsobkvrrpbwi, bincmzyqsobkvrrpbwi.length + var1.length);
         System.arraycopy(var1, 0, var2, bincmzyqsobkvrrpbwi.length, var1.length);
         return var2;
      } else {
         return benumylyzzmtucdkghr(var0, true);
      }
   }

   public static byte[] bssjifcbliuubueddkh(byte[] var0) throws Exception {
      if (!bhchzcpptyvoksmewkr(var0)) {
         throw new IllegalArgumentException("Unknown credential format");
      } else if (bmokwetlxfskrvcwkdm.bhchzcpptyvoksmewkr(var0)) {
         return bzmjafghqhyoewxwcdt.bqicpcwmyxltdyluuvw() ? bkctflqpmnptkckehdv(var0, false) : benumylyzzmtucdkghr(var0, false);
      } else {
         return bzmjafghqhyoewxwcdt.bhchzcpptyvoksmewkr(var0)
            ? bkctflqpmnptkckehdv(var0, false)
            : bfxqezogxjgsojjjzvw(Arrays.copyOfRange(var0, bincmzyqsobkvrrpbwi.length, var0.length), false);
      }
   }

   public static String benumylyzzmtucdkghr(Exception var0) {
      return switch (bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu()) {
         case ANDROID -> bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(var0);
         case MAC -> "Mac Keychain or device identity unavailable (M1)";
         case LINUX -> "Linux Secret Service or machine identity unavailable (L1)";
         case WINDOWS -> "Windows credential protection unavailable";
         default -> "Secure license storage is unsupported on this system";
      };
   }

   private static boolean btewvctgzwuxdhjclwb(byte[] var0) {
      return var0.length >= bincmzyqsobkvrrpbwi.length && Arrays.equals(bincmzyqsobkvrrpbwi, Arrays.copyOf(var0, bincmzyqsobkvrrpbwi.length));
   }

   private static byte[] bkctflqpmnptkckehdv(byte[] var0, boolean var1) throws Exception {
      try {
         return var1 ? bzmjafghqhyoewxwcdt.bvgzgwrclrwtmyyzdmz(var0) : bzmjafghqhyoewxwcdt.bssjifcbliuubueddkh(var0);
      } catch (LinkageError | RuntimeException var3) {
         throw new IOException("Android credential protection unavailable", var3);
      }
   }

   private static byte[] benumylyzzmtucdkghr(byte[] var0, boolean var1) throws Exception {
      try {
         return var1 ? byisrsvtgxhvdrxvson.bvgzgwrclrwtmyyzdmz(var0) : byisrsvtgxhvdrxvson.bssjifcbliuubueddkh(var0);
      } catch (LinkageError | RuntimeException var3) {
         throw new IOException("System credential vault unavailable", var3);
      }
   }

   private static byte[] bfxqezogxjgsojjjzvw(byte[] var0, boolean var1) throws Exception {
      if (bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu() != bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.WINDOWS) {
         throw new UnsupportedOperationException("Windows secure credential storage is required");
      } else {
         try {
            return var1
               ? Crypt32Util.cryptProtectData(var0, behuwhhezlnvddvxfyo, 1, null, null)
               : Crypt32Util.cryptUnprotectData(var0, behuwhhezlnvddvxfyo, 1, null);
         } catch (LinkageError | RuntimeException var3) {
            throw new IOException("Windows credential protection unavailable", var3);
         }
      }
   }
}
