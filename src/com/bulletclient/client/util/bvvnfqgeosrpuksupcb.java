package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.math.BigDecimal;

public final class bvvnfqgeosrpuksupcb {
   private bvvnfqgeosrpuksupcb() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      JsonObject var1 = bvvjsfohvxmiundfxqx(var0, "MaceHolo");
      if (var1 == null) {
         return var0;
      } else {
         JsonObject var2 = var0.deepCopy();
         bkctflqpmnptkckehdv(var2, var1, "HitHolo", false, "last_hit_holo", "last_hit_mode");
         bkctflqpmnptkckehdv(var2, var1, "DiveSwap", true, "auto_switch", "scan_range", "switch_lead_ticks", "target_marker");
         var2.remove("MaceHolo");
         return var2;
      }
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, JsonObject var1, String var2, boolean var3, String... var4) {
      JsonObject var5 = bvvjsfohvxmiundfxqx(var0, var2);
      if (var5 == null) {
         if (var0.has(var2) && !var0.get(var2).isJsonNull()) {
            return;
         }

         var5 = new JsonObject();
         var0.add(var2, var5);
      }

      bkctflqpmnptkckehdv(var5, var1, "enabled", false);
      bkctflqpmnptkckehdv(var5, var1, "pinned", false);
      if (var3) {
         bkctflqpmnptkckehdv(var5, var1, "keybind", true);
      }

      JsonObject var6 = bvvjsfohvxmiundfxqx(var1, "settings");
      if (var6 != null) {
         JsonObject var7 = bvvjsfohvxmiundfxqx(var5, "settings");
         if (var7 == null) {
            if (var5.has("settings") && !var5.get("settings").isJsonNull()) {
               return;
            }

            var7 = new JsonObject();
            var5.add("settings", var7);
         }

         for (String var11 : var4) {
            benumylyzzmtucdkghr(var7, var6, var11);
         }
      }
   }

   private static void benumylyzzmtucdkghr(JsonObject var0, JsonObject var1, String var2) {
      if (!var0.has(var2) || var0.get(var2).isJsonNull()) {
         JsonElement var3 = var1.get(var2);
         if (var3 != null && !var3.isJsonNull()) {
            var0.add(var2, var3.deepCopy());
         }
      }
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, JsonObject var1, String var2, boolean var3) {
      JsonElement var4 = var1.get(var2);
      if (var4 != null && var4.isJsonPrimitive()) {
         JsonPrimitive var5 = var4.getAsJsonPrimitive();
         if (!var3) {
            if (var5.isBoolean()) {
               benumylyzzmtucdkghr(var0, var1, var2);
            }
         } else if (var5.isNumber()) {
            try {
               BigDecimal var6 = var5.getAsBigDecimal().stripTrailingZeros();
               if (var6.scale() <= 0 && var6.compareTo(BigDecimal.valueOf(-2147483648L)) >= 0 && var6.compareTo(BigDecimal.valueOf(2147483647L)) <= 0) {
                  benumylyzzmtucdkghr(var0, var1, var2);
               }
            } catch (NumberFormatException var7) {
            }
         }
      }
   }

   private static JsonObject bvvjsfohvxmiundfxqx(JsonObject var0, String var1) {
      JsonElement var2 = var0 == null ? null : var0.get(var1);
      return var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null;
   }
}
