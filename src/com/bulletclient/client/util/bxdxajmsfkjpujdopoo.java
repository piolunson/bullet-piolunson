package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bxdxajmsfkjpujdopoo {
   public static final int bdxngxefjkzmgqoberp = 1;
   public static final String btiwtkladyuyvnoyrfw = "smash_profile_revision";

   private bxdxajmsfkjpujdopoo() {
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
               JsonElement var6 = var5.get("smash_profile_revision");
               if (bssjifcbliuubueddkh(var6) >= 1.0) {
                  return var1;
               } else {
                  JsonElement var7 = var5.get("fall_distance");
                  if (var7 == null || bssjifcbliuubueddkh(var7) == 3.0) {
                     var5.addProperty("fall_distance", 1.5);
                  }

                  var5.addProperty("smash_profile_revision", 1);
                  var3.add("settings", var5);
                  return var1;
               }
            }
         } else {
            return var1;
         }
      }
   }

   private static double bssjifcbliuubueddkh(JsonElement var0) {
      try {
         if (var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber()) {
            double var1 = var0.getAsDouble();
            return Double.isFinite(var1) ? var1 : Double.NaN;
         } else {
            return Double.NaN;
         }
      } catch (RuntimeException var3) {
         return Double.NaN;
      }
   }
}
