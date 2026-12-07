package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bgrgdzfqbrrqtknjzgi {
   public static final String buemnnokwpslwvnwtoy = "look_action_delay_ms";

   private bgrgdzfqbrrqtknjzgi() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 != null && !var0.has("look_action_delay_ms")) {
         boolean var1 = !var0.has("look_action_delay") && (var0.has("pacing") || var0.has("place_interval_(ms)") || var0.has("break_delay_(ms)"));
         Double var2 = var1 ? 0.0 : bupjcdexpmkvgzzrtxp(var0.get("look_action_delay"));
         if (var2 == null) {
            return var0;
         } else {
            boolean var3 = var2 == 0.0 && bkctflqpmnptkckehdv(var0.get("fast_response"), true);
            double var4 = var2 * 50.0;
            if (!var3) {
               var4 = Math.max(var4, bfxqezogxjgsojjjzvw(var0.get("place_interval_(ms)"), 0.0));
               var4 = Math.max(var4, bfxqezogxjgsojjjzvw(var0.get("break_delay_(ms)"), 0.0));
               JsonElement var6 = var0.get("pacing");
               boolean var7 = var6 != null && var6.isJsonPrimitive() && var6.getAsJsonPrimitive().isString() && "Custom".equals(var6.getAsString());
               if (!var7) {
                  var4 = Math.max(var4, 250.0);
               }
            }

            JsonObject var9 = var0.deepCopy();
            var9.addProperty("look_action_delay_ms", Math.max(0L, Math.min(2000L, Math.round(var4))));
            return var9;
         }
      } else {
         return var0;
      }
   }

   private static Double bupjcdexpmkvgzzrtxp(JsonElement var0) {
      if (var0 == null) {
         return null;
      } else if (var0.isJsonArray() && var0.getAsJsonArray().size() == 2) {
         Double var3 = bxncoqjatpdqxpxgouc(var0.getAsJsonArray().get(0));
         Double var2 = bxncoqjatpdqxpxgouc(var0.getAsJsonArray().get(1));
         return var3 != null && var2 != null && !(var3 < 0.0) && !(var2 < var3) ? (var3 + var2) / 2.0 : null;
      } else {
         Double var1 = bxncoqjatpdqxpxgouc(var0);
         return var1 != null && !(var1 < 0.0) ? var1 : null;
      }
   }

   private static Double bxncoqjatpdqxpxgouc(JsonElement var0) {
      if (var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber()) {
         double var1 = var0.getAsDouble();
         return Double.isFinite(var1) ? var1 : null;
      } else {
         return null;
      }
   }

   private static double bfxqezogxjgsojjjzvw(JsonElement var0, double var1) {
      Double var3 = bxncoqjatpdqxpxgouc(var0);
      return var3 != null && !(var3 < 0.0) ? var3 : var1;
   }

   private static boolean bkctflqpmnptkckehdv(JsonElement var0, boolean var1) {
      return var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isBoolean() ? var0.getAsBoolean() : var1;
   }
}
