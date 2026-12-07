package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class boywqhgueiwfaisthrc {
   private static final String bhqmqvcoyilkluihfjz = "AttributeSwap";
   private static final String[] bjuibfifawcbkgfgntn = new String[]{"mace_smash", "shield_break", "stun_slam", "breach", "lunge"};
   private static final String[] bndofacdjjxtgqlpidf = new String[]{"only_players", "swap_back", "back_delay", "charged_only", "chance", "debug"};

   private boywqhgueiwfaisthrc() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = bvvjsfohvxmiundfxqx(var0, "AttributeSwap");
         JsonObject var2 = bvvjsfohvxmiundfxqx(var1, "settings");
         if (var2 == null || !var2.has("shield_break") && !var2.has("stun_slam") && !var2.has("breach")) {
            if (var2 != null && var2.has("mode")) {
               JsonObject var17 = var0.deepCopy();
               JsonObject var18 = var17.getAsJsonObject("AttributeSwap").getAsJsonObject("settings");
               var18.remove("mode");
               bupjcdexpmkvgzzrtxp(var18);

               for (String var26 : bjuibfifawcbkgfgntn) {
                  var18.addProperty(var26, true);
               }

               return var17;
            } else {
               String var16 = null;
               boolean var4 = false;

               for (String var8 : new String[]{"StunSlam", "BreachSwap", "ShieldBreak"}) {
                  if (bkctflqpmnptkckehdv(bvvjsfohvxmiundfxqx(var0, var8), "enabled", false)) {
                     var4 = true;
                     if (var16 == null) {
                        var16 = var8;
                     }
                  }
               }

               if (var16 == null) {
                  if (var1 == null) {
                     return var0;
                  }

                  var16 = "AttributeSwap";
               }

               JsonObject var19 = bvvjsfohvxmiundfxqx(var0, var16);
               JsonObject var21 = bvvjsfohvxmiundfxqx(var19, "settings");
               JsonObject var23 = var0.deepCopy();
               JsonObject var25 = var1 == null ? new JsonObject() : var1.deepCopy();
               JsonObject var9 = var2 == null ? new JsonObject() : var2.deepCopy();

               for (String var13 : bndofacdjjxtgqlpidf) {
                  bkctflqpmnptkckehdv(var9, var13, var21, var13);
               }

               JsonObject var27 = bvvjsfohvxmiundfxqx(bvvjsfohvxmiundfxqx(var0, "StunSlam"), "settings");

               for (String var14 : new String[]{"axe_hold_delay", "prefer_breach", "breach_min_armor"}) {
                  bkctflqpmnptkckehdv(var9, var14, var27, var14);
               }

               bkctflqpmnptkckehdv(var9, "combo_activation", var27, "mode");
               JsonObject var29 = bvvjsfohvxmiundfxqx(bvvjsfohvxmiundfxqx(var0, "BreachSwap"), "settings");

               for (String var15 : new String[]{"sword_only", "damage_check"}) {
                  bkctflqpmnptkckehdv(var9, var15, var29, var15);
               }

               boolean var32 = bkctflqpmnptkckehdv(var1, "enabled", false);
               boolean var35 = var1 != null && (var32 || !var4);
               var9.addProperty("mace_smash", var35 && bkctflqpmnptkckehdv(var2, "mace_smash", true));
               var9.addProperty("lunge", var35 && bkctflqpmnptkckehdv(var2, "lunge", true));
               var9.addProperty("shield_break", bkctflqpmnptkckehdv(bvvjsfohvxmiundfxqx(var0, "ShieldBreak"), "enabled", false));
               var9.addProperty(
                  "stun_slam",
                  bkctflqpmnptkckehdv(bvvjsfohvxmiundfxqx(var0, "StunSlam"), "enabled", false) || var35 && bkctflqpmnptkckehdv(var2, "auto_shield_break", true)
               );
               var9.addProperty("breach", bkctflqpmnptkckehdv(bvvjsfohvxmiundfxqx(var0, "BreachSwap"), "enabled", false));
               var9.remove("auto_shield_break");
               bupjcdexpmkvgzzrtxp(var9);
               var25.add("settings", var9);
               if (var32 || var4) {
                  var25.addProperty("enabled", true);
               }

               if (!bxncoqjatpdqxpxgouc(var1) && bxncoqjatpdqxpxgouc(var19)) {
                  var25.add("keybind", var19.get("keybind").deepCopy());
               }

               bkctflqpmnptkckehdv(var25, "pinned", var19, "pinned");
               var23.add("AttributeSwap", var25);
               return var23;
            }
         } else if (!bjbuqboszjjecjhwvtr(var2)) {
            return var0;
         } else {
            JsonObject var3 = var0.deepCopy();
            bupjcdexpmkvgzzrtxp(var3.getAsJsonObject("AttributeSwap").getAsJsonObject("settings"));
            return var3;
         }
      }
   }

   private static boolean bjbuqboszjjecjhwvtr(JsonObject var0) {
      return var0.has("reach_swap") || var0.has("only_when_far");
   }

   private static void bupjcdexpmkvgzzrtxp(JsonObject var0) {
      var0.remove("reach_swap");
      var0.remove("only_when_far");
   }

   private static JsonObject bvvjsfohvxmiundfxqx(JsonObject var0, String var1) {
      JsonElement var2 = var0 == null ? null : var0.get(var1);
      return var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null;
   }

   private static boolean bkctflqpmnptkckehdv(JsonObject var0, String var1, boolean var2) {
      JsonElement var3 = var0 == null ? null : var0.get(var1);
      if (var3 != null && !var3.isJsonNull()) {
         try {
            return var3.getAsBoolean();
         } catch (RuntimeException var5) {
            return var2;
         }
      } else {
         return var2;
      }
   }

   private static boolean bxncoqjatpdqxpxgouc(JsonObject var0) {
      JsonElement var1 = var0 == null ? null : var0.get("keybind");
      if (var1 != null && !var1.isJsonNull()) {
         try {
            return var1.getAsInt() != -1;
         } catch (RuntimeException var3) {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, String var1, JsonObject var2, String var3) {
      if (!var0.has(var1) || var0.get(var1).isJsonNull()) {
         JsonElement var4 = var2 == null ? null : var2.get(var3);
         if (var4 != null && !var4.isJsonNull()) {
            var0.add(var1, var4.deepCopy());
         }
      }
   }
}
