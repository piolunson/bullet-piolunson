package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bdsikyimwwdrxflwzsl {
   private bdsikyimwwdrxflwzsl() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = var0.deepCopy();
         boolean var2 = bmxhdmsyyewusypwexs(bvvjsfohvxmiundfxqx(var0, "ShieldBreak"));
         boolean var3 = bqvdvpmbaqjnapcphxm(bvvjsfohvxmiundfxqx(var0, "BreachSwap"));

         for (String var7 : new String[]{"MaceSwap", "AutoMace", "LungeSwap", "SpearReach"}) {
            var1.remove(var7);
         }

         if (var2) {
            var1.remove("ShieldBreak");
         }

         if (var3) {
            var1.remove("BreachSwap");
         }

         JsonObject var16 = boywqhgueiwfaisthrc.bkctflqpmnptkckehdv(var1);
         JsonObject var17 = bvvjsfohvxmiundfxqx(var16, "AttributeSwap");
         JsonObject var18 = bvvjsfohvxmiundfxqx(var17, "settings");
         boolean var19 = bkctflqpmnptkckehdv(var17, "enabled", false);
         if (var17 != null) {
            JsonObject var8 = bxgooclidzwohpzvqfu(
               var19
                  && (
                     bkctflqpmnptkckehdv(var18, "mace_smash", true)
                        || bkctflqpmnptkckehdv(var18, "breach", true)
                        || bkctflqpmnptkckehdv(var18, "stun_slam", true)
                  )
            );
            JsonObject var9 = bvvjsfohvxmiundfxqx(var8, "settings");
            var9.addProperty("smash_hits", bkctflqpmnptkckehdv(var18, "mace_smash", true));
            var9.addProperty("normal_hits", bkctflqpmnptkckehdv(var18, "breach", true));
            var9.addProperty("stun_slam", bkctflqpmnptkckehdv(var18, "stun_slam", true));
            bkctflqpmnptkckehdv(var18, var9, "smash_fall_dist", "smash_fall_distance");

            for (String var13 : new String[]{
               "require_full_charge",
               "smart_mace",
               "sword_only",
               "damage_check",
               "min_gain_percent",
               "min_breach_level",
               "only_players",
               "combo_activation",
               "combo_range",
               "combo_timeout"
            }) {
               bkctflqpmnptkckehdv(var18, var9, var13, var13);
            }

            bkctflqpmnptkckehdv(var18, var9, "axe_hold_delay", "stun_switch_delay");
            bfxqezogxjgsojjjzvw(var18, var9);
            var16.add("MaceSwap", var8);
            JsonObject var22 = bxgooclidzwohpzvqfu(var19 && bkctflqpmnptkckehdv(var18, "shield_break", true));
            JsonObject var24 = bvvjsfohvxmiundfxqx(var22, "settings");

            for (String var15 : new String[]{"mace_follow_up", "only_players", "charged_only", "chance", "combo_timeout"}) {
               bkctflqpmnptkckehdv(var18, var24, var15, var15);
            }

            bkctflqpmnptkckehdv(var18, var24, "combo_range", "follow_up_range");
            bfxqezogxjgsojjjzvw(var18, var24);
            var16.add("ShieldBreak", var22);
            JsonObject var27 = bxgooclidzwohpzvqfu(var19 && bkctflqpmnptkckehdv(var18, "lunge", true));
            JsonObject var29 = bvvjsfohvxmiundfxqx(var27, "settings");
            bkctflqpmnptkckehdv(var18, var29, "lunge_only_air", "only_air");
            bfxqezogxjgsojjjzvw(var18, var29);
            var16.add("LungeSwap", var27);
            var16.add("AutoMace", bxgooclidzwohpzvqfu(false));
            var16.add("SpearReach", bxgooclidzwohpzvqfu(false));
            String var30 = bkctflqpmnptkckehdv(var8, "enabled", false)
               ? "MaceSwap"
               : (bkctflqpmnptkckehdv(var22, "enabled", false) ? "ShieldBreak" : (bkctflqpmnptkckehdv(var27, "enabled", false) ? "LungeSwap" : "MaceSwap"));
            bkctflqpmnptkckehdv(var17, bvvjsfohvxmiundfxqx(var16, var30), "keybind", "keybind");
            bkctflqpmnptkckehdv(var17, bvvjsfohvxmiundfxqx(var16, var30), "pinned", "pinned");
         }

         for (String var25 : new String[]{"MaceSwap", "AutoMace", "LungeSwap", "SpearReach"}) {
            if (var0.has(var25)) {
               var16.add(var25, var0.get(var25).deepCopy());
            }
         }

         if (var2) {
            var16.add("ShieldBreak", var0.get("ShieldBreak").deepCopy());
         }

         if (var3) {
            var16.add("BreachSwap", var0.get("BreachSwap").deepCopy());
         }

         var16.remove("AttributeSwap");
         var16.remove("StunSlam");
         if (!var3) {
            var16.remove("BreachSwap");
         }

         return var16;
      }
   }

   private static boolean bqvdvpmbaqjnapcphxm(JsonObject var0) {
      JsonObject var1 = bvvjsfohvxmiundfxqx(var0, "settings");
      JsonElement var2 = var1 == null ? null : var1.get("breach_swap_revision");
      if (var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isNumber()) {
         double var3 = var2.getAsDouble();
         return Double.isFinite(var3) && var3 >= 1.0 && var3 == Math.rint(var3);
      } else {
         return false;
      }
   }

   private static boolean bmxhdmsyyewusypwexs(JsonObject var0) {
      JsonObject var1 = bvvjsfohvxmiundfxqx(var0, "settings");
      return var1 != null
         && (
            var1.has("delay")
               || var1.has("return_to")
               || var1.has("item_whitelist")
               || var1.has("hotbar_slot_1")
               || var1.has("mace_follow_up")
               || var1.has("follow_up_range")
               || var1.keySet().stream().anyMatch(var0x -> var0x.startsWith("hotbar_slot_"))
         );
   }

   private static JsonObject bxgooclidzwohpzvqfu(boolean var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("enabled", var0);
      var1.add("settings", new JsonObject());
      return var1;
   }

   private static void bfxqezogxjgsojjjzvw(JsonObject var0, JsonObject var1) {
      bkctflqpmnptkckehdv(var0, var1, "back_delay", "delay");
      var1.addProperty("return_to", bkctflqpmnptkckehdv(var0, "swap_back", true) ? "Original" : "None");
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, JsonObject var1, String var2, String var3) {
      if (var0 != null && var1 != null && var0.has(var2)) {
         var1.add(var3, var0.get(var2).deepCopy());
      }
   }

   private static JsonObject bvvjsfohvxmiundfxqx(JsonObject var0, String var1) {
      JsonElement var2 = var0 == null ? null : var0.get(var1);
      return var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null;
   }

   private static boolean bkctflqpmnptkckehdv(JsonObject var0, String var1, boolean var2) {
      JsonElement var3 = var0 == null ? null : var0.get(var1);
      return var3 != null && var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isBoolean() ? var3.getAsBoolean() : var2;
   }
}
