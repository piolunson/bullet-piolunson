package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bsnowosthidiawgedkk {
   public static final int brfckxhosdiweofktkn = 1;
   public static final String bdyfqvmtwebqaxtctdo = "density_profile_revision";
   public static final double btucimuwmswsyqpwyhg = 1.5;
   private static final double bukjoxachhyfuxgunqm = 4.8;

   private bsnowosthidiawgedkk() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = var0.deepCopy();
         JsonElement var2 = var1.get("MaceSwap");
         if (var2 != null && var2.isJsonObject()) {
            JsonObject var3 = var2.getAsJsonObject();
            JsonElement var4 = var3.get("settings");
            if (var4 != null && !var4.isJsonNull() && !var4.isJsonObject()) {
               return var1;
            } else {
               JsonObject var5 = var4 != null && var4.isJsonObject() ? var4.getAsJsonObject() : new JsonObject();
               double var6 = bssjifcbliuubueddkh(var5.get("density_profile_revision"));
               if (Double.isFinite(var6) && var6 >= 1.0) {
                  return var1;
               } else {
                  double var8 = bssjifcbliuubueddkh(var5.get("density_minimum_fall"));
                  if (!Double.isFinite(var8) || var8 < 1.5 || var8 > 20.0 || var8 == 4.8) {
                     var5.addProperty("density_minimum_fall", 1.5);
                  }

                  var5.addProperty("density_profile_revision", 1);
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
         return var0 != null && !var0.isJsonNull() ? var0.getAsDouble() : Double.NaN;
      } catch (RuntimeException var2) {
         return Double.NaN;
      }
   }
}
