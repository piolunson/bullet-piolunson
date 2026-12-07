package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bgqtryiycsrotboqiyi {
   private bgqtryiycsrotboqiyi() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      JsonObject var1 = var0 == null ? new JsonObject() : var0.deepCopy();
      JsonElement var2 = var1.get("esp_unified_layout");
      if (var2 == null || !var2.isJsonPrimitive() || !var2.getAsJsonPrimitive().isBoolean() || !var2.getAsBoolean()) {
         JsonElement var3 = var1.get("appearance");
         boolean var4 = var3 != null && var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isString() && "Custom".equals(var3.getAsString());
         if (!var4 || !var1.has("box_style")) {
            var1.addProperty("box_style", "Gradient");
         }

         var1.addProperty("esp_unified_layout", true);
      }

      String var5 = string(var1, "box_style");
      if (!var1.has("box_gradient")) {
         var1.addProperty("box_gradient", true);
      }

      if (!var5.equals("Square") && !var5.equals("Squircle")) {
         boolean var6 = var5.equals("2D Rounded") || string(var1, "frame_rounding_style").equals("Round");
         var1.addProperty("box_style", var6 ? "Squircle" : "Square");
      }

      var1.addProperty("appearance", "Minimal");
      return var1;
   }

   private static String string(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isString() ? var2.getAsString() : "";
   }
}
