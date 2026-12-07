package com.bulletclient.client.util;

import java.io.IOException;
import java.nio.file.Path;

record bqobixepechtghxyufu(long id, String secret, String raw, String nonce, long serverTime) {
   static bqobixepechtghxyufu recover(Path var0, bqobixepechtghxyufu.bkctflqpmnptkckehdv var1, bqobixepechtghxyufu.benumylyzzmtucdkghr var2, String var3) throws Exception {
      Exception var4 = null;

      try {
         bqobixepechtghxyufu var5 = parseNullable(var2.read(var0), var3);
         if (var5 != null) {
            return var5;
         }
      } catch (Exception var8) {
         var4 = var8;
      }

      try {
         Path var9 = var1.get();
         if (var9 == null) {
            throw new IOException("License mirror discovery failed");
         }

         bqobixepechtghxyufu var6 = parseNullable(var2.read(var9), var3);
         if (var6 != null) {
            return var6;
         }
      } catch (Exception var7) {
         var4 = var7;
      }

      if (var4 != null) {
         throw var4;
      } else {
         return null;
      }
   }

   static bqobixepechtghxyufu parseNullable(String var0, String var1) throws IOException {
      if (var0 == null) {
         return null;
      } else {
         String[] var2 = var0.split("\n");
         if (var2.length >= 6 && var1.equals(var2[0].trim())) {
            try {
               long var3 = Long.parseLong(var2[1].trim());
               long var5 = Long.parseLong(var2[5].trim());
               String var7 = empty(var2[2]);
               if (var3 >= 0L && var5 >= 0L && (var3 <= 0L || var7 != null) && (var7 == null || var7.matches("[0-9a-fA-F]{64}"))) {
                  return new bqobixepechtghxyufu(var3, var7, empty(var2[3]), empty(var2[4]), var5);
               } else {
                  throw new IOException("Invalid saved activation proof");
               }
            } catch (NumberFormatException var8) {
               throw new IOException("Invalid saved activation proof", var8);
            }
         } else {
            throw new IOException("Unknown license state");
         }
      }
   }

   private static String empty(String var0) {
      String var1 = var0.trim();
      return var1.isEmpty() ? null : var1;
   }

   public String toString() {
      return "StoredLicenseState[redacted]";
   }

   interface benumylyzzmtucdkghr {
      String read(Path var1) throws Exception;
   }

   interface bkctflqpmnptkckehdv {
      Path get() throws Exception;
   }
}
