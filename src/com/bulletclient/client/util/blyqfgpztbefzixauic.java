package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class blyqfgpztbefzixauic {
   public static final int bacxcknokijmawoggsl = 15805718;
   public static final int bwnfrvrfidmjzdxybcz = 10839032;
   public static final int btcleieldqhfvyrkfok = 1;
   private static final String bsmxqyrrfekoeralsrf = "fire_palette_revision";

   private blyqfgpztbefzixauic() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         var0 = biwzzcptwarlwsbpttu(var0);
         JsonElement var1 = var0.get("ClickGUI");
         if (var1 != null && var1.isJsonObject()) {
            JsonElement var2 = var1.getAsJsonObject().get("settings");
            if (var2 != null && var2.isJsonObject()) {
               JsonObject var3 = var2.getAsJsonObject();
               JsonElement var4 = bvvjsfohvxmiundfxqx(var3, "visual_style_revision", "Visual Style Revision");
               int var5 = var4 != null && var4.isJsonPrimitive() && var4.getAsJsonPrimitive().isNumber() ? var4.getAsInt() : 0;
               JsonElement var6 = bvvjsfohvxmiundfxqx(var3, "theme", "Theme");
               JsonElement var7 = bvvjsfohvxmiundfxqx(var3, "accent", "Accent");
               boolean var8 = !var3.has("theme") && var6 != null || !var3.has("accent") && var7 != null;
               if (var5 >= 2 && !var8) {
                  return var0;
               } else {
                  JsonObject var9 = var0.deepCopy();
                  JsonObject var10 = var9.getAsJsonObject("ClickGUI").getAsJsonObject("settings");
                  var10.addProperty("visual_style_revision", 2);
                  JsonElement var11 = bvvjsfohvxmiundfxqx(var3, "theme", "Theme");
                  if (var11 != null
                     && (var5 >= 2 || !var11.isJsonPrimitive() || !var11.getAsJsonPrimitive().isString() || !var11.getAsString().equals("Amethyst"))) {
                     if (var11.isJsonPrimitive() && var11.getAsJsonPrimitive().isString()) {
                        var10.add("theme", var11.deepCopy());
                     }
                  } else {
                     var10.addProperty("theme", "Blood");
                  }

                  if (!var3.has("accent") && var7 != null) {
                     var10.add("accent", var7.deepCopy());
                  }

                  JsonElement var12 = bvvjsfohvxmiundfxqx(var3, "smoke_color_mode", "Smoke Color Mode");
                  if (var12 == null || var12.isJsonPrimitive() && var12.getAsJsonPrimitive().isString() && var12.getAsString().equals("Bullet Red")) {
                     var10.addProperty("smoke_color_mode", "Theme");
                  }

                  JsonElement var13 = bvvjsfohvxmiundfxqx(var3, "smoke_strength", "Smoke Strength");
                  if (var13 != null && var13.isJsonPrimitive() && var13.getAsJsonPrimitive().isNumber() && var13.getAsDouble() == 0.9) {
                     var10.addProperty("smoke_strength", 0.55);
                  }

                  return var9;
               }
            } else {
               return var0;
            }
         } else {
            return var0;
         }
      }
   }

   private static JsonObject biwzzcptwarlwsbpttu(JsonObject var0) {
      JsonElement var1 = var0.get("HandShaders");
      if (var1 != null && var1.isJsonObject()) {
         JsonElement var2 = var1.getAsJsonObject().get("settings");
         if (var2 != null && var2.isJsonObject()) {
            JsonElement var3 = var2.getAsJsonObject().get("fire_palette_revision");
            if (var3 != null && var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isNumber() && var3.getAsInt() >= 1) {
               return var0;
            } else {
               JsonObject var4 = var0.deepCopy();
               JsonObject var5 = var4.getAsJsonObject("HandShaders").getAsJsonObject("settings");
               var5.addProperty("fire_palette_revision", 1);
               var5.addProperty("match_item_overlay_color", false);
               var5.add("fire_color", byujcccqxqocacdifvs(15805718));
               var5.add("edge_color", byujcccqxqocacdifvs(10839032));
               return var4;
            }
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }

   private static JsonObject byujcccqxqocacdifvs(int var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("r", (var0 >>> 16 & 0xFF) / 255.0F);
      var1.addProperty("g", (var0 >>> 8 & 0xFF) / 255.0F);
      var1.addProperty("b", (var0 & 0xFF) / 255.0F);
      return var1;
   }

   private static JsonElement bvvjsfohvxmiundfxqx(JsonObject var0, String var1, String var2) {
      return var0.has(var1) ? var0.get(var1) : var0.get(var2);
   }
}
