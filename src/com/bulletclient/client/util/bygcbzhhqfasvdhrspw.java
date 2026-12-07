package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bygcbzhhqfasvdhrspw {
   private bygcbzhhqfasvdhrspw() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = var0.deepCopy();
         if (var1.has("speed")) {
            var1.addProperty("speed", bkctflqpmnptkckehdv(var1.get("speed"), 100.0));
         } else if (var1.has("swing_ticks")) {
            double var2 = bkctflqpmnptkckehdv(var1.get("swing_ticks"), 6.0);
            var1.addProperty("speed", bmmkgxmjvlxlvmqsszn.bxqegnymqbwnrqvpjqo(var2));
         }

         if (!var1.has("position") && var1.has("custom_position")) {
            JsonElement var18 = var1.get("custom_position");
            boolean var3 = var18.isJsonPrimitive() && var18.getAsJsonPrimitive().isBoolean() && var18.getAsBoolean();
            var1.addProperty("position", var3 ? "Custom" : "Default");
         }

         double var19 = bkctflqpmnptkckehdv(var1.get("speed"), 100.0);
         bkctflqpmnptkckehdv(var1, "mine_speed", var19);
         bkctflqpmnptkckehdv(var1, "use_speed", var19);
         if (var1.has("position")) {
            JsonElement var4 = var1.get("position");
            String var5 = var4.isJsonPrimitive() ? var4.getAsString() : "Default";
            double var6 = 0.0;
            double var8 = 0.0;
            double var10 = 0.0;
            double var12 = 1.0;
            switch (var5) {
               case "Low":
                  var8 = -0.12;
                  break;
               case "Centered":
                  var6 = -0.35;
                  var8 = -0.05;
                  break;
               case "Custom":
                  var6 = Math.clamp(bkctflqpmnptkckehdv(var1.get("x"), 0.0), -1.0, 1.0);
                  var8 = Math.clamp(bkctflqpmnptkckehdv(var1.get("y"), 0.0), -1.0, 1.0);
                  var10 = Math.clamp(bkctflqpmnptkckehdv(var1.get("z"), 0.0), -1.0, 1.0);
                  var12 = Math.clamp(bkctflqpmnptkckehdv(var1.get("size"), 1.0), 0.5, 2.0);
            }

            for (String var17 : new String[]{"swing", "mine", "use"}) {
               bkctflqpmnptkckehdv(var1, var17 + "_x", var6);
               bkctflqpmnptkckehdv(var1, var17 + "_y", var8);
               bkctflqpmnptkckehdv(var1, var17 + "_z", var10);
               bkctflqpmnptkckehdv(var1, var17 + "_size", var12);
            }
         }

         return var1;
      }
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, String var1, double var2) {
      if (!var0.has(var1)) {
         var0.addProperty(var1, var2);
      }
   }

   private static double bkctflqpmnptkckehdv(JsonElement var0, double var1) {
      if (var0 != null && var0.isJsonPrimitive()) {
         try {
            double var3 = var0.getAsDouble();
            return Double.isFinite(var3) ? var3 : var1;
         } catch (RuntimeException var5) {
            return var1;
         }
      } else {
         return var1;
      }
   }
}
