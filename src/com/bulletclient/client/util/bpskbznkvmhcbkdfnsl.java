package com.bulletclient.client.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bpskbznkvmhcbkdfnsl {
   public static final int bkbeufdvzzrwasucyzg = 2;
   public static final String bmqtvhbaorasadjqwpv = "cps_profile_revision";
   public static final double bdsdpmgyglnzprsqyca = 20.0;
   public static final double bwpjkoisxfsqxnzvrwf = 20.0;
   public static final double bhjskdxcpxndilytorx = 20.0;

   private bpskbznkvmhcbkdfnsl() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = var0.deepCopy();
         JsonElement var2 = var1.get("AutoMace");
         if (var2 != null && var2.isJsonObject()) {
            JsonObject var3 = var2.getAsJsonObject();
            JsonElement var4 = var3.get("settings");
            if (var4 != null && !var4.isJsonObject()) {
               return var1;
            } else {
               JsonObject var5 = var4 == null ? new JsonObject() : var4.getAsJsonObject();
               int var6 = bduerghvnfxovuowvek(var5);
               if (var6 >= 2) {
                  return var1;
               } else {
                  JsonElement var7 = var5.get("cps");
                  if (var7 == null || var7.isJsonNull() || btktsyzjpevueiiqpxe(var7) || var6 == 1 && bdyoawrbljahdmcyqqi(var7)) {
                     JsonArray var8 = new JsonArray();
                     var8.add(20.0);
                     var8.add(20.0);
                     var5.add("cps", var8);
                  }

                  JsonElement var9 = var5.get("range");
                  if (var9 == null || var9.isJsonNull() || var9.isJsonPrimitive() && var9.getAsJsonPrimitive().isNumber() && var9.getAsDouble() == 12.0) {
                     var5.addProperty("range", 20.0);
                  }

                  var5.addProperty("cps_profile_revision", 2);
                  var3.add("settings", var5);
                  return var1;
               }
            }
         } else {
            return var1;
         }
      }
   }

   private static boolean btktsyzjpevueiiqpxe(JsonElement var0) {
      return var0.isJsonPrimitive()
         ? btewvctgzwuxdhjclwb(var0)
         : var0.isJsonArray()
            && var0.getAsJsonArray().size() == 2
            && btewvctgzwuxdhjclwb(var0.getAsJsonArray().get(0))
            && btewvctgzwuxdhjclwb(var0.getAsJsonArray().get(1));
   }

   private static boolean btewvctgzwuxdhjclwb(JsonElement var0) {
      return var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber() && var0.getAsDouble() == 20.0;
   }

   private static boolean bdyoawrbljahdmcyqqi(JsonElement var0) {
      if (var0.isJsonArray() && var0.getAsJsonArray().size() == 2) {
         JsonElement var1 = var0.getAsJsonArray().get(0);
         JsonElement var2 = var0.getAsJsonArray().get(1);
         return var1.isJsonPrimitive()
            && var1.getAsJsonPrimitive().isNumber()
            && var1.getAsDouble() == 4.0
            && var2.isJsonPrimitive()
            && var2.getAsJsonPrimitive().isNumber()
            && var2.getAsDouble() == 6.0;
      } else {
         return false;
      }
   }

   private static int bduerghvnfxovuowvek(JsonObject var0) {
      try {
         JsonElement var1 = var0.get("cps_profile_revision");
         return var1 != null && !var1.isJsonNull() ? var1.getAsInt() : 0;
      } catch (RuntimeException var2) {
         return 0;
      }
   }
}
