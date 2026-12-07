package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.function.IntPredicate;

public final class bvgkcivcsphmfabycgo {
   private bvgkcivcsphmfabycgo() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      JsonObject var1 = batqmzqcbmuzfjtbnmu(var0);
      JsonObject var2 = bvvjsfohvxmiundfxqx(bvvjsfohvxmiundfxqx(var1, "KillEffects"), "settings");
      if (bvvjsfohvxmiundfxqx(var1, "KillEffects") == null) {
         return var1;
      } else {
         boolean var3 = bkctflqpmnptkckehdv(var2, "style", bftnhtyrririhlmzfns.bjmgdewlwmelijbjdhk());
         boolean var4 = bkctflqpmnptkckehdv(var2, "particle_physics", "Scatter", "Gravity");
         if (var3 && var4) {
            return var1;
         } else {
            if (var1 == var0) {
               var1 = var0.deepCopy();
            }

            JsonObject var5 = bvvjsfohvxmiundfxqx(var1, "KillEffects");
            var2 = bvvjsfohvxmiundfxqx(var5, "settings");
            if (var2 == null) {
               var2 = new JsonObject();
               var5.add("settings", var2);
            }

            if (!var3) {
               var2.addProperty("style", "Lightning");
            }

            if (!var4) {
               var2.addProperty("particle_physics", "Scatter");
            }

            return var1;
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(JsonObject var0, String var1, String... var2) {
      JsonElement var3 = var0 == null ? null : var0.get(var1);
      if (var3 != null && var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isString()) {
         String var4 = var3.getAsString();

         for (String var8 : var2) {
            if (var8.equals(var4)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static JsonObject batqmzqcbmuzfjtbnmu(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = bvvjsfohvxmiundfxqx(var0, "KillEffects");
         JsonObject var2 = bvvjsfohvxmiundfxqx(var0, "SoulEffect");
         JsonObject var3 = bvvjsfohvxmiundfxqx(var1, "settings");
         if (var2 != null || var1 != null && bduerghvnfxovuowvek(var3) < 1) {
            JsonObject var4 = var0.deepCopy();
            var4.remove("SoulEffect");
            if (bduerghvnfxovuowvek(var3) >= 1) {
               return var4;
            } else {
               JsonObject var5 = var2 == null ? new JsonObject() : var2.deepCopy();
               JsonObject var6 = var2 != null && bvvjsfohvxmiundfxqx(var2, "settings") != null
                  ? bvvjsfohvxmiundfxqx(var2, "settings").deepCopy()
                  : new JsonObject();
               var6.remove("advanced");
               var6.addProperty("kill_effect_revision", 1);
               var5.add("settings", var6);
               var5.addProperty("enabled", bimobfjadcpavqmkrgb(var1) || bimobfjadcpavqmkrgb(var2));
               List var7 = bzujzkwqutjsgvveokp(var1);
               List var8 = bzujzkwqutjsgvveokp(var2);
               List var9 = byjelzpbojcrbjcccwc(var7) ? var7 : var8;
               if (var9 != null) {
                  com.bulletclient.client.config.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var5, var9);
               } else {
                  var5.remove("bindings");
                  var5.remove("bindingsVersion");
                  var5.remove("keybind");
               }

               if (var1 != null && var1.has("pinned")) {
                  var5.add("pinned", var1.get("pinned").deepCopy());
               }

               var4.add("KillEffects", var5);
               return var4;
            }
         } else {
            return var0;
         }
      }
   }

   private static boolean byjelzpbojcrbjcccwc(List<bmvcicxvrzrtqyzcpvy> var0) {
      return var0 != null && var0.stream().anyMatch(var0x -> var0x.key() != -1);
   }

   private static List<bmvcicxvrzrtqyzcpvy> bzujzkwqutjsgvveokp(JsonObject var0) {
      return var0 == null
         ? null
         : (List)com.bulletclient.client.config.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var0, (IntPredicate)(var0x -> true)).orElse(null);
   }

   private static JsonObject bvvjsfohvxmiundfxqx(JsonObject var0, String var1) {
      return var0 != null && var0.has(var1) && var0.get(var1).isJsonObject() ? var0.getAsJsonObject(var1) : null;
   }

   private static int bduerghvnfxovuowvek(JsonObject var0) {
      try {
         return var0 != null && var0.has("kill_effect_revision") ? var0.get("kill_effect_revision").getAsInt() : 0;
      } catch (RuntimeException var2) {
         return 0;
      }
   }

   private static boolean bimobfjadcpavqmkrgb(JsonObject var0) {
      try {
         return var0 != null && var0.has("enabled") && var0.get("enabled").getAsBoolean();
      } catch (RuntimeException var2) {
         return false;
      }
   }
}
