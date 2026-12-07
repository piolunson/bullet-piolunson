package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bfdyfdhtikbsjqxdjlj {
   private bfdyfdhtikbsjqxdjlj() {
   }

   public static JsonObject bkctflqpmnptkckehdv(String var0, JsonObject var1) {
      return bkctflqpmnptkckehdv(var0, var1, var1);
   }

   public static JsonObject bkctflqpmnptkckehdv(String var0, JsonObject var1, JsonObject var2) {
      boolean var3 = "AutoCrystal".equals(var0);
      boolean var4 = "SafeAnchor".equals(var0);
      if ((var3 || var4 || "AnchorMacro".equals(var0)) && var1 != null) {
         JsonObject var5 = var1.deepCopy();
         boolean var6 = var1.has("action_delay") || var1.has("action_delay_min_ms") || var1.has("action_delay_max_ms");
         double var7 = 0.1;
         double var9 = 0.8;
         if (!var6) {
            JsonObject var11 = var2 == null ? var1 : var2;
            boolean var12 = var3 && !var11.has("look_action_delay_ms") && var11.has("look_action_delay");
            double[] var13 = bzkstwxwvmfnbzwwxya(var11.get(var12 ? "look_action_delay" : (var3 ? "look_action_delay_ms" : "anchor_action_delay")));
            double var14 = var3 ? 25.0 : (var4 ? 1.0 : 0.0);
            boolean var16 = var12 && var13 != null && var13[0] == var13[1] && (var13[0] == 0.0 || var13[0] == 1.0) && bobwzwehhhdsnmvhjhg(var11);
            if (var13 != null && !var16 && (var13[0] != var14 || var13[1] != var14)) {
               double var21 = var3 && !var12 ? 1.0 : 50.0;
               var7 = Math.min(2000.0, var13[0] * var21);
               var9 = Math.min(2000.0, var13[1] * var21);
               if (var12 && (var13[1] != 0.0 || !bfxqezogxjgsojjjzvw(var11, "fast_response", true))) {
                  double var19 = btaomodwytqnozbssan(var11);
                  var7 = Math.min(2000.0, Math.max(var7, var19));
                  var9 = Math.min(2000.0, Math.max(var9, var19));
               }
            } else if (var13 == null && var3) {
               double[] var17 = bzkstwxwvmfnbzwwxya(var1.get("look_action_delay_ms"));
               if (var17 != null && var17[0] != 25.0) {
                  var7 = var9 = Math.min(2000.0, var17[0]);
               }
            }
         }

         if (!var5.has("action_delay")) {
            var5.addProperty("action_delay", var9 == 0.0 ? "Off" : "Randomize");
         }

         if (!var5.has("action_delay_min_ms")) {
            var5.addProperty("action_delay_min_ms", var7);
         }

         if (!var5.has("action_delay_max_ms")) {
            var5.addProperty("action_delay_max_ms", var9);
         }

         var5.remove("anchor_action_delay");
         var5.remove("look_action_delay_ms");
         return var5;
      } else {
         return var1;
      }
   }

   private static double[] bzkstwxwvmfnbzwwxya(JsonElement var0) {
      if (var0 == null) {
         return null;
      } else if (var0.isJsonArray() && var0.getAsJsonArray().size() == 2) {
         Double var3 = bhxqotgssmnhsolyerz(var0.getAsJsonArray().get(0));
         Double var2 = bhxqotgssmnhsolyerz(var0.getAsJsonArray().get(1));
         return var3 != null && var2 != null && !(var2 < var3) ? new double[]{var3, var2} : null;
      } else {
         Double var1 = bhxqotgssmnhsolyerz(var0);
         return var1 == null ? null : new double[]{var1, var1};
      }
   }

   private static Double bhxqotgssmnhsolyerz(JsonElement var0) {
      if (var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber()) {
         double var1 = var0.getAsDouble();
         return Double.isFinite(var1) && var1 >= 0.0 ? var1 : null;
      } else {
         return null;
      }
   }

   private static boolean bobwzwehhhdsnmvhjhg(JsonObject var0) {
      return bfxqezogxjgsojjjzvw(var0, "fast_response", true)
         && benumylyzzmtucdkghr(var0, "pacing", "Gentle").equals("Gentle")
         && benumylyzzmtucdkghr(var0, "place_interval_(ms)", 250.0) == 250.0
         && benumylyzzmtucdkghr(var0, "break_delay_(ms)", 150.0) == 150.0
         && benumylyzzmtucdkghr(var0, "fast_response_revision", 0.0) == 0.0;
   }

   private static double btaomodwytqnozbssan(JsonObject var0) {
      double var1 = Math.max(benumylyzzmtucdkghr(var0, "place_interval_(ms)", 0.0), benumylyzzmtucdkghr(var0, "break_delay_(ms)", 0.0));
      if (var0.has("pacing") && !benumylyzzmtucdkghr(var0, "pacing", "Gentle").equals("Custom")) {
         var1 = Math.max(var1, 250.0);
      }

      return var1;
   }

   private static double benumylyzzmtucdkghr(JsonObject var0, String var1, double var2) {
      Double var4 = bhxqotgssmnhsolyerz(var0.get(var1));
      return var4 == null ? var2 : var4;
   }

   private static String benumylyzzmtucdkghr(JsonObject var0, String var1, String var2) {
      JsonElement var3 = var0.get(var1);
      return var3 != null && var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isString() ? var3.getAsString() : var2;
   }

   private static boolean bfxqezogxjgsojjjzvw(JsonObject var0, String var1, boolean var2) {
      JsonElement var3 = var0.get(var1);
      return var3 != null && var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isBoolean() ? var3.getAsBoolean() : var2;
   }
}
