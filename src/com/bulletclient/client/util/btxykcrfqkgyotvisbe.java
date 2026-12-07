package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Set;

public final class btxykcrfqkgyotvisbe {
   private static final Set<String> blhldmvkpiualmnytbg = Set.of(
      "AutoBuilder",
      "AutoMine",
      "AutoTool",
      "RegionMap",
      "ExploredMap",
      "InventoryPresets",
      "HoverTotem",
      "AutoArmor",
      "StackRefill",
      "AutoDeposit",
      "InventoryCleaner",
      "ElytraSwap",
      "NoInteract",
      "Opsec",
      "anti-vanish",
      "player-detection",
      "auto-relog",
      "anti-trap",
      "air-stuck",
      "spawner-protect",
      "staff-list",
      "netherite-finder",
      "trident-util",
      "donut-nofall",
      "speed-mine",
      "spawner-notifier",
      "auto-sell",
      "panic-pay",
      "ah-sniper"
   );

   private btxykcrfqkgyotvisbe() {
   }

   public static boolean bxchgglfuquhpchhwhf(String var0) {
      return var0 != null && blhldmvkpiualmnytbg.contains(var0);
   }

   public static JsonObject bmmkgxmjvlxlvmqsszn(JsonObject var0) {
      JsonObject var1 = new JsonObject();
      if (var0 != null) {
         var0.entrySet().forEach(var1x -> {
            if (bxchgglfuquhpchhwhf((String)var1x.getKey())) {
               var1.add((String)var1x.getKey(), ((JsonElement)var1x.getValue()).deepCopy());
            }
         });
      }

      return var1;
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0, JsonObject... var1) {
      JsonObject var2 = new JsonObject();

      for (JsonObject var6 : var1) {
         bmmkgxmjvlxlvmqsszn(var6).entrySet().forEach(var1x -> var2.add((String)var1x.getKey(), (JsonElement)var1x.getValue()));
      }

      if (var0 != null) {
         var0.entrySet().forEach(var1x -> var2.add((String)var1x.getKey(), ((JsonElement)var1x.getValue()).deepCopy()));
      }

      return var2;
   }

   public static JsonObject bekojfbgwtaepmklxhk(JsonObject var0) {
      JsonObject var1 = new JsonObject();
      if (var0 != null) {
         var0.entrySet().forEach(var1x -> {
            if (!bxchgglfuquhpchhwhf((String)var1x.getKey())) {
               var1.add((String)var1x.getKey(), ((JsonElement)var1x.getValue()).deepCopy());
            }
         });
      }

      return var1;
   }
}
