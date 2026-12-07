package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bvgzgwrclrwtmyyzdmz {
   private bvgzgwrclrwtmyyzdmz() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = var0.deepCopy();
         boolean var2 = !var1.has("horizontal_speed_v3") && !var1.has("vertical_speed_v3");
         bkctflqpmnptkckehdv(var1, "horizontal_speed_v3", "horizontal_speed_v2", 360.0);
         bkctflqpmnptkckehdv(var1, "vertical_speed_v3", "vertical_speed_v2", 240.0);
         bkctflqpmnptkckehdv(var1, "aim_math", "Smooth", "Eased", "Sine", "Expo");
         bkctflqpmnptkckehdv(var1, "aim_vector", "Direct", "Straight");
         bkctflqpmnptkckehdv(var1, "target_priority", "Crosshair", "Armor");
         bkctflqpmnptkckehdv(var1, "horizontal_fov", "fov_horizontal");
         bkctflqpmnptkckehdv(var1, "vertical_fov", "fov_vertical");
         if (!var1.has("aim_point")) {
            String var3 = bvgzgwrclrwtmyyzdmz(var1.get("aim_at"));
            if (var3.equals("Head") || var3.equals("Body")) {
               var1.addProperty("aim_point", var3);
            } else if (var3.equals("Nearest") || var3.equals("Best")) {
               var1.addProperty("aim_point", "Closest");
            }
         }

         if (var2 && !var1.has("on_click_v3")) {
            boolean var4 = "Manual Input".equals(bvgzgwrclrwtmyyzdmz(var1.get("activation"))) && bhchzcpptyvoksmewkr(var1.get("on_click"));
            var1.addProperty("on_click_v3", var4);
         }

         return var1;
      }
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, String var1, String var2) {
      if (!var0.has(var1) && var0.has(var2)) {
         var0.add(var1, var0.get(var2).deepCopy());
      }
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, String var1, String var2, double var3) {
      if (!var0.has(var1)) {
         JsonElement var5 = var0.get(var2);
         if (var5 != null && !var5.isJsonNull()) {
            try {
               double var6;
               if (var5.isJsonArray() && var5.getAsJsonArray().size() == 2) {
                  double var8 = bssjifcbliuubueddkh(var5.getAsJsonArray().get(0));
                  double var10 = bssjifcbliuubueddkh(var5.getAsJsonArray().get(1));
                  if (!Double.isFinite(var8) || !Double.isFinite(var10)) {
                     return;
                  }

                  var6 = var8 * 0.5 + var10 * 0.5;
               } else {
                  var6 = bssjifcbliuubueddkh(var5);
               }

               if (Double.isFinite(var6)) {
                  var0.addProperty(var1, Math.max(0.0, Math.min(var6, var3)));
               }
            } catch (RuntimeException var12) {
            }
         }
      }
   }

   private static double bssjifcbliuubueddkh(JsonElement var0) {
      return var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber() ? var0.getAsDouble() : Double.NaN;
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, String var1, String var2, String... var3) {
      String var4 = bvgzgwrclrwtmyyzdmz(var0.get(var1));

      for (String var8 : var3) {
         if (var8.equals(var4)) {
            var0.addProperty(var1, var2);
            return;
         }
      }
   }

   private static String bvgzgwrclrwtmyyzdmz(JsonElement var0) {
      return var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isString() ? var0.getAsString() : "";
   }

   private static boolean bhchzcpptyvoksmewkr(JsonElement var0) {
      return var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isBoolean() && var0.getAsBoolean();
   }
}
