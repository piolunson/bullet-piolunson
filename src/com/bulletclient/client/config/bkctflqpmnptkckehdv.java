package com.bulletclient.client.config;

import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class bkctflqpmnptkckehdv {
   private static final byte[] bhrwbidajggavujasyo = new byte[]{66, 67, 49};
   private static final int bgnozgroakceonuqchl = 12;
   private static final int bshwwpgljfkkiuwxkov = 128;
   private static final SecureRandom bmbzndomzvxzenmnavl = new SecureRandom();
   private static SecretKeySpec bjuhcupsfvtxaurwlqr;

   private bkctflqpmnptkckehdv() {
   }

   public static boolean bfxqezogxjgsojjjzvw(byte[] var0) {
      if (var0 != null && var0.length >= bhrwbidajggavujasyo.length + 12) {
         for (int var1 = 0; var1 < bhrwbidajggavujasyo.length; var1++) {
            if (var0[var1] != bhrwbidajggavujasyo[var1]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static byte[] bvvjsfohvxmiundfxqx(byte[] var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            SecretKeySpec var1 = bwhsbkrnhljcyroyqlx();
            if (var1 == null) {
               return null;
            } else {
               byte[] var2 = new byte[12];
               bmbzndomzvxzenmnavl.nextBytes(var2);
               Cipher var3 = Cipher.getInstance("AES/GCM/NoPadding");
               var3.init(1, var1, new GCMParameterSpec(128, var2));
               byte[] var4 = var3.doFinal(var0);
               byte[] var5 = new byte[bhrwbidajggavujasyo.length + 12 + var4.length];
               System.arraycopy(bhrwbidajggavujasyo, 0, var5, 0, bhrwbidajggavujasyo.length);
               System.arraycopy(var2, 0, var5, bhrwbidajggavujasyo.length, 12);
               System.arraycopy(var4, 0, var5, bhrwbidajggavujasyo.length + 12, var4.length);
               return var5;
            }
         } catch (Throwable var6) {
            return null;
         }
      }
   }

   public static byte[] bsxubcxqdnuuobulofm(byte[] var0) {
      if (!bfxqezogxjgsojjjzvw(var0)) {
         return null;
      } else {
         try {
            SecretKeySpec var1 = bwhsbkrnhljcyroyqlx();
            if (var1 == null) {
               return null;
            } else {
               byte[] var2 = new byte[12];
               System.arraycopy(var0, bhrwbidajggavujasyo.length, var2, 0, 12);
               Cipher var3 = Cipher.getInstance("AES/GCM/NoPadding");
               var3.init(2, var1, new GCMParameterSpec(128, var2));
               int var4 = bhrwbidajggavujasyo.length + 12;
               return var3.doFinal(var0, var4, var0.length - var4);
            }
         } catch (Throwable var5) {
            return null;
         }
      }
   }

   private static synchronized SecretKeySpec bwhsbkrnhljcyroyqlx() {
      if (bjuhcupsfvtxaurwlqr == null) {
         try {
            byte[] var0 = MessageDigest.getInstance("SHA-256")
               .digest(("bulletclient|" + bldjdlxieogqyxwrpra.bvhfpbexaazoswqnvon()).getBytes(StandardCharsets.UTF_8));
            bjuhcupsfvtxaurwlqr = new SecretKeySpec(var0, "AES");
         } catch (Throwable var1) {
            return null;
         }
      }

      return bjuhcupsfvtxaurwlqr;
   }
}
