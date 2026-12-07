package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class btxhdppbeafwgddtjvc {
   public static final int bkmrcnpyefquhwvrrak = 1;
   public static final String bnacdarlqpnccgqtdqo = "pipeline_profile_revision";

   private btxhdppbeafwgddtjvc() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = var0.deepCopy();
         JsonObject var2 = bvgzgwrclrwtmyyzdmz(var1, "ShieldBreak");
         if (var2 != null) {
            var2.addProperty("mace_follow-up", true);
            var2.addProperty("charged_only", false);
            var2.addProperty("follow-up_full_charge", false);
            var2.addProperty("pipeline_profile_revision", 1);
         }

         JsonObject var3 = bvgzgwrclrwtmyyzdmz(var1, "MaceSwap");
         if (var3 != null) {
            var3.addProperty("require_full_charge", false);
            var3.addProperty("pipeline_profile_revision", 1);
         }

         return var1;
      }
   }

   private static JsonObject bvgzgwrclrwtmyyzdmz(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      if (var2 != null && var2.isJsonObject()) {
         JsonObject var3 = var2.getAsJsonObject();
         JsonElement var4 = var3.get("settings");
         JsonObject var5 = var4 != null && var4.isJsonObject() ? var4.getAsJsonObject() : new JsonObject();
         double var6 = 0.0;

         try {
            JsonElement var8 = var5.get("pipeline_profile_revision");
            if (var8 != null && !var8.isJsonNull()) {
               var6 = var8.getAsDouble();
            }
         } catch (RuntimeException var9) {
         }

         if (Double.isFinite(var6) && var6 >= 1.0) {
            return null;
         } else {
            var3.add("settings", var5);
            return var5;
         }
      } else {
         return null;
      }
   }
}
