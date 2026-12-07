package com.bulletclient.client.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Set;

public final class bbomygsuqgolhqlgrhz {
   private static final Set<String> bfhwesyfmrtxnrgfmzt = Set.of("aim_fov", "aim_motion", "horizontal_aim_speed", "vertical_aim_speed", "keep_aim_target");

   private bbomygsuqgolhqlgrhz() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 != null && var0.has("TriggerBot") && var0.get("TriggerBot").isJsonObject()) {
         JsonObject var1 = var0.getAsJsonObject("TriggerBot");
         JsonObject var2 = bvvjsfohvxmiundfxqx(var1, "settings");
         if (bduerghvnfxovuowvek(var2) >= 1) {
            return var0;
         } else {
            JsonElement var3 = var2.has("silent_aim") ? var2.get("silent_aim") : var2.get("Silent Aim");
            if (var3 == null || var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isBoolean()) {
               boolean var4 = var3 == null || var3.getAsBoolean();
               boolean var5 = var0.has("KillAura");
               if (var5 && !var0.get("KillAura").isJsonObject()) {
                  throw new IllegalArgumentException("Invalid KillAura module record");
               } else {
                  JsonObject var6 = var0.deepCopy();
                  JsonObject var7 = var6.getAsJsonObject("TriggerBot");
                  JsonObject var8 = bvvjsfohvxmiundfxqx(var7, "settings").deepCopy();
                  JsonArray var9 = bhlnjkjecynkkuuajfo(var1);
                  var8.remove("silent_aim");
                  var8.remove("Silent Aim");

                  for (String var11 : bfhwesyfmrtxnrgfmzt) {
                     var8.remove(var11);
                  }

                  for (String var13 : new String[]{"Aim FOV", "Aim Motion", "Horizontal Aim Speed", "Vertical Aim Speed", "Keep Aim Target"}) {
                     var8.remove(var13);
                  }

                  if (var8.has("settings_page") && var8.get("settings_page").isJsonPrimitive() && "Aiming".equals(var8.get("settings_page").getAsString())) {
                     var8.addProperty("settings_page", "All");
                  }

                  var8.addProperty("trigger_mode_revision", 1);
                  var7.add("settings", var8);
                  if (var4) {
                     var7.addProperty("enabled", false);
                     var7.addProperty("pinned", false);
                     brjmflnnuwtobramjjj(var7);
                     bkctflqpmnptkckehdv(var7, new JsonArray());
                  } else {
                     bkctflqpmnptkckehdv(var7, bkctflqpmnptkckehdv(var9, false));
                  }

                  if (!var5) {
                     JsonObject var18 = var1.deepCopy();
                     JsonObject var20 = var2.deepCopy();
                     var20.remove("silent_aim");
                     var20.remove("Silent Aim");
                     String[][] var21 = new String[][]{
                        {"Aim FOV", "aim_fov"},
                        {"Aim Motion", "aim_motion"},
                        {"Horizontal Aim Speed", "horizontal_aim_speed"},
                        {"Vertical Aim Speed", "vertical_aim_speed"},
                        {"Keep Aim Target", "keep_aim_target"}
                     };

                     for (String[] var16 : var21) {
                        if (!var20.has(var16[1]) && var20.has(var16[0])) {
                           var20.add(var16[1], var20.get(var16[0]).deepCopy());
                        }
                     }

                     for (String[] var26 : var21) {
                        var20.remove(var26[0]);
                     }

                     var20.addProperty("trigger_mode_revision", 1);
                     var18.add("settings", var20);
                     if (var4) {
                        if (!var18.has("keybind") && !var18.has("bindings") && !var18.has("bindingsVersion")) {
                           bkctflqpmnptkckehdv(var18, 75);
                        }

                        bkctflqpmnptkckehdv(var18, bkctflqpmnptkckehdv(var9, null));
                     } else {
                        var18.addProperty("enabled", false);
                        var18.addProperty("pinned", false);
                        brjmflnnuwtobramjjj(var18);
                        bkctflqpmnptkckehdv(var18, bkctflqpmnptkckehdv(var9, true));
                     }

                     var6.add("KillAura", var18);
                  }

                  return var6;
               }
            } else {
               throw new IllegalArgumentException("Invalid legacy TriggerBot silent mode");
            }
         }
      } else {
         return var0;
      }
   }

   private static JsonObject bvvjsfohvxmiundfxqx(JsonObject var0, String var1) {
      if (!var0.has(var1)) {
         return new JsonObject();
      } else if (!var0.get(var1).isJsonObject()) {
         throw new IllegalArgumentException("Invalid TriggerBot settings record");
      } else {
         return var0.getAsJsonObject(var1);
      }
   }

   private static int bduerghvnfxovuowvek(JsonObject var0) {
      if (!var0.has("trigger_mode_revision")) {
         return 0;
      } else {
         JsonElement var1 = var0.get("trigger_mode_revision");
         if (var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isNumber()) {
            try {
               int var2 = var1.getAsBigDecimal().intValueExact();
               if (var2 < 0) {
                  throw new ArithmeticException();
               } else {
                  return var2;
               }
            } catch (RuntimeException var3) {
               throw new IllegalArgumentException("Invalid trigger split revision", var3);
            }
         } else {
            throw new IllegalArgumentException("Invalid trigger split revision");
         }
      }
   }

   private static JsonArray bhlnjkjecynkkuuajfo(JsonObject var0) {
      if (!var0.has("settingBindings")) {
         return new JsonArray();
      } else if (!var0.get("settingBindings").isJsonArray()) {
         throw new IllegalArgumentException("Invalid legacy setting bindings");
      } else {
         return var0.getAsJsonArray("settingBindings");
      }
   }

   private static JsonArray bkctflqpmnptkckehdv(JsonArray var0, Boolean var1) {
      JsonArray var2 = new JsonArray();

      for (JsonElement var4 : var0) {
         if (!var4.isJsonObject() || !var4.getAsJsonObject().has("setting") || !var4.getAsJsonObject().get("setting").isJsonPrimitive()) {
            throw new IllegalArgumentException("Invalid legacy setting binding");
         }

         String var5 = var4.getAsJsonObject().get("setting").getAsString();
         if (!var5.equals("silent_aim") && !var5.equals("Silent Aim") && (var1 == null || bfhwesyfmrtxnrgfmzt.contains(var5) == var1)) {
            var2.add(var4.deepCopy());
         }
      }

      return var2;
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, JsonArray var1) {
      var0.addProperty("settingBindingsVersion", 1);
      var0.add("settingBindings", var1);
   }

   private static void brjmflnnuwtobramjjj(JsonObject var0) {
      bkctflqpmnptkckehdv(var0, -1);
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, int var1) {
      var0.addProperty("keybind", var1);
      var0.addProperty("bindingsVersion", 1);
      JsonArray var2 = new JsonArray();
      if (var1 != -1) {
         JsonObject var3 = new JsonObject();
         var3.addProperty("key", var1);
         var3.addProperty("mode", "legacy");
         var2.add(var3);
      }

      var0.add("bindings", var2);
   }
}
