package com.bulletclient.client.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

final class bmokwetlxfskrvcwkdm {
   private static final byte[] bmmjbtvorveqqxkbqdb = "BLT-SYSTEM-1:".getBytes(StandardCharsets.US_ASCII);
   static final int btatkakbyaqhhddnwvl = 16384;

   private bmokwetlxfskrvcwkdm() {
   }

   static boolean bhchzcpptyvoksmewkr(byte[] var0) {
      return var0.length >= bmmjbtvorveqqxkbqdb.length && Arrays.equals(bmmjbtvorveqqxkbqdb, Arrays.copyOf(var0, bmmjbtvorveqqxkbqdb.length));
   }

   static byte[] bkctflqpmnptkckehdv(byte[] var0, byte[] var1, String var2, String var3) throws GeneralSecurityException, IOException {
      bkctflqpmnptkckehdv(var1, var2, var3);
      if (var0.length > 16384 - bmmjbtvorveqqxkbqdb.length - 28) {
         throw new IOException("License state is too large");
      } else {
         Cipher var4 = Cipher.getInstance("AES/GCM/NoPadding");
         var4.init(1, new SecretKeySpec(var1, "AES"));
         var4.updateAAD(byjelzpbojcrbjcccwc(var2, var3));
         byte[] var5 = var4.getIV();
         if (var5 != null && var5.length == 12) {
            byte[] var6 = var4.doFinal(var0);
            byte[] var7 = Arrays.copyOf(bmmjbtvorveqqxkbqdb, bmmjbtvorveqqxkbqdb.length + 12 + var6.length);
            System.arraycopy(var5, 0, var7, bmmjbtvorveqqxkbqdb.length, 12);
            System.arraycopy(var6, 0, var7, bmmjbtvorveqqxkbqdb.length + 12, var6.length);
            return var7;
         } else {
            throw new IOException("Invalid license encryption nonce");
         }
      }
   }

   static byte[] benumylyzzmtucdkghr(byte[] var0, byte[] var1, String var2, String var3) throws GeneralSecurityException, IOException {
      bkctflqpmnptkckehdv(var1, var2, var3);
      if (bhchzcpptyvoksmewkr(var0) && var0.length >= bmmjbtvorveqqxkbqdb.length + 28 && var0.length <= 16384) {
         Cipher var4 = Cipher.getInstance("AES/GCM/NoPadding");
         var4.init(2, new SecretKeySpec(var1, "AES"), new GCMParameterSpec(128, var0, bmmjbtvorveqqxkbqdb.length, 12));
         var4.updateAAD(byjelzpbojcrbjcccwc(var2, var3));
         return var4.doFinal(var0, bmmjbtvorveqqxkbqdb.length + 12, var0.length - bmmjbtvorveqqxkbqdb.length - 12);
      } else {
         throw new IOException("Unknown system credential format");
      }
   }

   private static void bkctflqpmnptkckehdv(byte[] var0, String var1, String var2) throws IOException {
      if (var0 == null || var0.length != 32 || var1 == null || !var1.matches("[0-9a-f]{32}") || var2 == null || !var2.matches("[a-z][a-z0-9-]{1,24}")) {
         throw new IOException("Invalid system credential context");
      }
   }

   private static byte[] byjelzpbojcrbjcccwc(String var0, String var1) {
      return ("BulletClient-System-License-v1|" + var1 + "|" + var0).getBytes(StandardCharsets.US_ASCII);
   }
}
