package com.bulletclient.client.util;

import com.google.gson.JsonObject;

public final class bvghaodnnuvasfdzzux {
   private bvghaodnnuvasfdzzux() {
   }

   public static boolean bgqurtxjxahwllrsdlj(JsonObject var0) {
      if (var0 != null && var0.has("settings") && var0.get("settings").isJsonObject()) {
         JsonObject var1 = var0.getAsJsonObject("settings");
         boolean var2 = var1.has("flat")
            || var1.has("fill")
            || var1.has("fullbright")
            || var1.has("opacity")
            || var1.has("box")
            || var1.has("hp_bar")
            || var1.has("line_width");
         if (!var2) {
            return false;
         } else {
            busbuyzahblgicbusjp.benumylyzzmtucdkghr var3 = busbuyzahblgicbusjp.bqdyjafioxmoymenwwz();
            boolean var4 = benumylyzzmtucdkghr(var1, "color_1", var3.color1());
            var4 |= benumylyzzmtucdkghr(var1, "color_2", var3.color2());
            var4 |= benumylyzzmtucdkghr(var1, "outline_width_pixels", var3.lineWidth());
            var4 |= benumylyzzmtucdkghr(var1, "outline_alpha", var3.outlineAlpha());
            var4 |= benumylyzzmtucdkghr(var1, "fill_alpha", var3.fillAlpha());
            var4 |= benumylyzzmtucdkghr(var1, "glow_radius_pixels", var3.glowRadius());
            var4 |= benumylyzzmtucdkghr(var1, "glow_intensity", var3.glowIntensity());
            var4 |= benumylyzzmtucdkghr(var1, "gradient_scale", var3.gradientScale());
            var4 |= benumylyzzmtucdkghr(var1, "speed", var3.speed());
            var4 |= benumylyzzmtucdkghr(var1, "team_colors", var3.teamColors());
            var4 |= benumylyzzmtucdkghr(var1, "through_walls", var3.throughWalls());
            var4 |= benumylyzzmtucdkghr(var1, "render_self", false);
            if (!var1.has("targets")) {
               var1.addProperty("targets", "Any");
               var4 = true;
            }

            return var4;
         }
      } else {
         return false;
      }
   }

   private static boolean benumylyzzmtucdkghr(JsonObject var0, String var1, int var2) {
      if (var0.has(var1)) {
         return false;
      } else {
         JsonObject var3 = new JsonObject();
         var3.addProperty("r", (var2 >>> 16 & 0xFF) / 255.0F);
         var3.addProperty("g", (var2 >>> 8 & 0xFF) / 255.0F);
         var3.addProperty("b", (var2 & 0xFF) / 255.0F);
         var0.add(var1, var3);
         return true;
      }
   }

   private static boolean benumylyzzmtucdkghr(JsonObject var0, String var1, float var2) {
      if (var0.has(var1)) {
         return false;
      } else {
         var0.addProperty(var1, var2);
         return true;
      }
   }

   private static boolean benumylyzzmtucdkghr(JsonObject var0, String var1, boolean var2) {
      if (var0.has(var1)) {
         return false;
      } else {
         var0.addProperty(var1, var2);
         return true;
      }
   }
}
