package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.text.Normalizer;
import java.text.Normalizer.Form;

final class bkctflqpmnptkckehdv {
   private bkctflqpmnptkckehdv() {
   }

   static String bkctflqpmnptkckehdv(JsonObject var0, brldcjxawxwtrmxcasb var1) {
      String var2 = bfxqezogxjgsojjjzvw(var0, "account_name");
      if (var2 == null) {
         var2 = bfxqezogxjgsojjjzvw(var0, "discord_name");
      }

      return var2 == null && var1 != null ? bflrernqyijxuvminmv(var1.displayName()) : var2;
   }

   private static String bfxqezogxjgsojjjzvw(JsonObject var0, String var1) {
      try {
         JsonElement var2 = var0 == null ? null : var0.get(var1);
         return var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isString() ? bflrernqyijxuvminmv(var2.getAsString()) : null;
      } catch (RuntimeException var3) {
         return null;
      }
   }

   static String brnavjyuyalholsdzul(String var0) {
      return var0 != null && var0.indexOf(60) < 0 && var0.indexOf(62) < 0 ? bflrernqyijxuvminmv(var0) : null;
   }

   private static String bflrernqyijxuvminmv(String var0) {
      if (var0 == null) {
         return null;
      } else {
         for (int var1 = 0; var1 < var0.length(); var1++) {
            char var2 = var0.charAt(var1);
            if (Character.isHighSurrogate(var2)) {
               var1++;
               if (var1 >= var0.length() || !Character.isLowSurrogate(var0.charAt(var1))) {
                  return null;
               }
            } else if (Character.isLowSurrogate(var2)
               || Character.isISOControl(var2)
               || var2 == 167
               || var2 == 8232
               || var2 == 8233
               || var2 == 1564
               || var2 == 8206
               || var2 == 8207
               || var2 >= 8234 && var2 <= 8238
               || var2 >= 8294 && var2 <= 8297) {
               return null;
            }
         }

         var0 = Normalizer.normalize(var0, Form.NFC);
         int var6 = 0;
         int var7 = var0.length();

         while (var6 < var7 && byqzdheuyjzuyzckwpi(var0.codePointAt(var6))) {
            var6 += Character.charCount(var0.codePointAt(var6));
         }

         while (var7 > var6 && byqzdheuyjzuyzckwpi(var0.codePointBefore(var7))) {
            var7 -= Character.charCount(var0.codePointBefore(var7));
         }

         String var3 = var0.substring(var6, var7);
         int var4 = var3.codePointCount(0, var3.length());
         return var4 >= 1 && var4 <= 64 ? var3 : null;
      }
   }

   private static boolean byqzdheuyjzuyzckwpi(int var0) {
      return Character.isWhitespace(var0) || Character.isSpaceChar(var0) || var0 == 65279;
   }
}
