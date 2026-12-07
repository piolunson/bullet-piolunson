package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bbhaafvaaqrleyetyrg {
   private bbhaafvaaqrleyetyrg() {
   }

   public static JsonObject bkctflqpmnptkckehdv(String var0, JsonObject var1) {
      if (var1 == null) {
         return null;
      } else if ("BowAimbot".equals(var0)) {
         return bgfnbmapexybopiwsny.bkctflqpmnptkckehdv(var1);
      } else if ("TargetAura".equals(var0)) {
         return bdmvtagzavpyabgrtov(var1);
      } else if ("HandShaders".equals(var0)) {
         return bvdpwmeksstpuskuqac(var1);
      } else if ("Ambience".equals(var0)) {
         return bhvdvppnlbjgaonttre(var1);
      } else if ("Spotify".equals(var0)) {
         return bylqppvrivjcegolaag(var1);
      } else {
         return "MotionBlur".equals(var0) ? bprnrggxkjavxdbroxw(var1) : var1;
      }
   }

   private static JsonObject bprnrggxkjavxdbroxw(JsonObject var0) {
      int var1 = bsxubcxqdnuuobulofm(var0, "motion_blur_revision");
      if (var1 >= 2) {
         return var0;
      } else {
         JsonObject var2 = var0.deepCopy();
         double var3 = benumylyzzmtucdkghr(var0, "strength", "Strength", var1 == 0 ? 0.65 : 0.5);
         double var5 = benumylyzzmtucdkghr(var0, "exposure", "Exposure", var1 == 0 ? 12.0 : 8.0);
         double var7 = benumylyzzmtucdkghr(var0, "max_blur", "Max Blur", var1 == 0 ? 24.0 : 16.0);
         if (var1 == 0 && var3 == 0.65 && var5 == 12.0 && var7 == 24.0 || var3 == 0.5 && var5 == 8.0 && var7 == 16.0) {
            var3 = 1.0;
            var5 = 16.0;
            var7 = 24.0;
         }

         var2.addProperty("strength", var3);
         var2.addProperty("exposure", var5);
         var2.addProperty("max_blur", var7);
         var2.addProperty("motion_blur_revision", 2);
         return var2;
      }
   }

   private static JsonObject bdmvtagzavpyabgrtov(JsonObject var0) {
      if (bsxubcxqdnuuobulofm(var0, "target_style_revision") >= 5) {
         return var0;
      } else {
         JsonObject var1 = var0.deepCopy();
         String var2 = bkctflqpmnptkckehdv(var0, "aura_style", "Aura Style", "Wisps");
         var1.addProperty("aura_style", btxzuiqqmmlveplkuvt.blcsokaikwksabgyjem(var2) ? var2 : "Wisps");
         var1.addProperty("target_style_revision", 5);
         return var1;
      }
   }

   private static JsonObject bvdpwmeksstpuskuqac(JsonObject var0) {
      int var1 = bsxubcxqdnuuobulofm(var0, "hand_effect_revision");
      if (var1 >= 3) {
         return var0;
      } else {
         JsonObject var2 = var0.deepCopy();
         if (var1 < 2) {
            String var3 = bkctflqpmnptkckehdv(var0, "fill_mode", "Fill Mode", "Fluid Plasma");
            var2.addProperty("fill_mode", bkbpqntxdpwqeeamyio.bnqzpnptqapaitarjbr(var3));
            if ("Hand Chams".equals(var3)) {
               var2.addProperty("fill_effect", false);
               var2.addProperty("flames", true);
            } else {
               var2.addProperty("fill_effect", bkctflqpmnptkckehdv(var0, "fill_effect", "Fill Effect", true));
               var2.addProperty("flames", bkctflqpmnptkckehdv(var0, "flames", "Flames", false));
            }
         }

         if (var1 < 1) {
            var2.addProperty("fill_theme", bkctflqpmnptkckehdv(var0, "fill_theme", "Fill Theme", true));
            var2.addProperty("glow_item_color", bkctflqpmnptkckehdv(var0, "glow_item_color", "Glow Item Color", false));
            var2.addProperty("glow_theme", bkctflqpmnptkckehdv(var0, "glow_theme", "Glow Theme", true));
            if (benumylyzzmtucdkghr(var0, "glow_strength", "Glow Strength", 3.0) == 3.0) {
               var2.addProperty("glow_strength", 4);
            }
         }

         if (!var2.has("match_item_overlay_color")
            && bkctflqpmnptkckehdv(var2, "flames", "Flames", false)
            && bkctflqpmnptkckehdv(var2, "fill_effect", "Fill Effect", false)) {
            var2.addProperty("match_item_overlay_color", false);
         }

         var2.addProperty("hand_effect_revision", 3);
         return var2;
      }
   }

   private static JsonElement bvvjsfohvxmiundfxqx(JsonObject var0, String var1, String var2) {
      return var0.has(var1) ? var0.get(var1) : var0.get(var2);
   }

   private static String bkctflqpmnptkckehdv(JsonObject var0, String var1, String var2, String var3) {
      JsonElement var4 = bvvjsfohvxmiundfxqx(var0, var1, var2);
      return var4 != null && var4.isJsonPrimitive() && var4.getAsJsonPrimitive().isString() ? var4.getAsString() : var3;
   }

   private static int bsxubcxqdnuuobulofm(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);

      try {
         return var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isNumber() ? var2.getAsInt() : 0;
      } catch (RuntimeException var4) {
         return 0;
      }
   }

   private static double benumylyzzmtucdkghr(JsonObject var0, String var1, String var2, double var3) {
      JsonElement var5 = bvvjsfohvxmiundfxqx(var0, var1, var2);

      try {
         double var6 = var5 != null && var5.isJsonPrimitive() && var5.getAsJsonPrimitive().isNumber() ? var5.getAsDouble() : var3;
         return Double.isFinite(var6) ? var6 : var3;
      } catch (RuntimeException var8) {
         return var3;
      }
   }

   private static boolean bkctflqpmnptkckehdv(JsonObject var0, String var1, String var2, boolean var3) {
      JsonElement var4 = bvvjsfohvxmiundfxqx(var0, var1, var2);
      return var4 != null && var4.isJsonPrimitive() && var4.getAsJsonPrimitive().isBoolean() ? var4.getAsBoolean() : var3;
   }

   private static JsonObject bhvdvppnlbjgaonttre(JsonObject var0) {
      if (bsxubcxqdnuuobulofm(var0, "ambience_revision") > 3) {
         return var0;
      } else {
         JsonObject var1 = var0.deepCopy();
         String var2 = bkctflqpmnptkckehdv(var0, "skybox_style", "Skybox Style", "Crimson");
         var1.addProperty("skybox_style", com.bulletclient.client.util.sky.bfxqezogxjgsojjjzvw.bnqzpnptqapaitarjbr(var2));
         String var3 = bkctflqpmnptkckehdv(var0, "shader_style", "Shader Preset", "Nebula");

         var1.addProperty("shader_style", switch (var3) {
            case "Caustic", "Galaxy", "Space", "Nebula" -> var3;
            case "Ribbons" -> "Caustic";
            case "Cosmos" -> "Galaxy";
            case "Eclipse" -> "Space";
            default -> "Nebula";
         });
         String var4 = bkctflqpmnptkckehdv(var0, "shader_color", "Shader Color", "Theme");
         if (!var4.equals("Theme") && !var4.equals("Same as Skybox")) {
            var1.addProperty("shader_color", "Same as Skybox");
         }

         if (bsxubcxqdnuuobulofm(var0, "ambience_revision") < 2) {
            var1.addProperty("ambience_revision", 2);
            if (!var1.has("ref_custom_time")) {
               var1.addProperty("ref_custom_time", !bkctflqpmnptkckehdv(var0, "time", "Time", "Custom").equals("Vanilla"));
            }

            if (!var1.has("ref_time_ticks")) {
               String var10 = bkctflqpmnptkckehdv(var0, "time", "Time", "");

               double var6 = switch (var10) {
                  case "Sunrise" -> 23000.0;
                  case "Day" -> 6000.0;
                  case "Sunset" -> 12000.0;
                  case "Midnight" -> 18000.0;
                  case "Custom" -> benumylyzzmtucdkghr(var0, "hour", "Hour", 23.0) * 1000.0 - 6000.0;
                  default -> 17000.0;
               };
               var1.addProperty("ref_time_ticks", Math.floorMod(Math.round(var6), 24000));
            }

            boolean var11 = var2.equals("Bright Clouds")
               || var2.equals("Lake")
               || var2.equals("Cloud Space")
               || var2.equals("Clear Evening")
               || var2.equals("Underwater");
            if (var11 && !bkctflqpmnptkckehdv(var0, "photo_overlays", "Photo Overlays", false)) {
               var1.addProperty("sky_shaders", false);
            }

            if (!var1.has("skybox_color_mode")) {
               var1.addProperty("skybox_color_mode", "Theme");
            }
         }

         if (bsxubcxqdnuuobulofm(var0, "ambience_revision") < 3) {
            var1.addProperty("ambience_revision", 3);
            var1.addProperty("screen_fog", true);
            var1.addProperty("fog_distance", 192);
            var1.addProperty("fog_start", 45);
            var1.addProperty("fog_start_mode", "Percent");
            var1.addProperty("fog_strength", 0.18);
            if (!var1.has("screen_fog_colors")) {
               var1.addProperty("screen_fog_colors", "Theme");
            }
         }

         return var1.equals(var0) ? var0 : var1;
      }
   }

   private static boolean bkctflqpmnptkckehdv(JsonElement var0, float var1, float var2, float var3) {
      if (var0 == null) {
         return true;
      } else if (!var0.isJsonObject()) {
         return false;
      } else {
         JsonObject var4 = var0.getAsJsonObject();
         return Math.abs(benumylyzzmtucdkghr(var4, "r", "r", -9.0) - var1) < 1.0E-4
            && Math.abs(benumylyzzmtucdkghr(var4, "g", "g", -9.0) - var2) < 1.0E-4
            && Math.abs(benumylyzzmtucdkghr(var4, "b", "b", -9.0) - var3) < 1.0E-4;
      }
   }

   private static JsonObject bylqppvrivjcegolaag(JsonObject var0) {
      int var1 = bsxubcxqdnuuobulofm(var0, "music_style_revision");
      if (var1 >= 3) {
         return var0;
      } else {
         JsonObject var2 = var0.deepCopy();
         var2.addProperty("music_style_revision", 3);
         if (var1 < 2
            && bkctflqpmnptkckehdv(var0, "color_mode", "Color Mode", "Gradient").equals("Gradient")
            && bkctflqpmnptkckehdv(bvvjsfohvxmiundfxqx(var0, "primary_color", "Primary Color"), 0.11372549F, 0.7254902F, 0.32941177F)
            && bkctflqpmnptkckehdv(bvvjsfohvxmiundfxqx(var0, "secondary_color", "Secondary Color"), 0.41568628F, 0.93333334F, 0.7529412F)) {
            var2.addProperty("color_mode", "Theme");
         }

         var2.addProperty("scale", Math.max(0.15, Math.min(3.0, benumylyzzmtucdkghr(var0, "scale", "Scale", 1.0) / 3.0)));
         return var2;
      }
   }
}
