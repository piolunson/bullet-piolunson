package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;

public final class brjmflnnuwtobramjjj {
   private static final List<brjmflnnuwtobramjjj.bkctflqpmnptkckehdv> bizhznddvcytpnrvyex = List.of(
      new brjmflnnuwtobramjjj.bkctflqpmnptkckehdv("storage-esp", List.of("ChestESP", "StorageESP", "Storage ESP")),
      new brjmflnnuwtobramjjj.bkctflqpmnptkckehdv("prime-chunk-finder", List.of("Chunk Finder", "BaseFinder", "ChunkFinder")),
      new brjmflnnuwtobramjjj.bkctflqpmnptkckehdv("auto-reconnect", List.of("AutoReconnect", "Auto Reconnect"))
   );

   private brjmflnnuwtobramjjj() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return new JsonObject();
      } else {
         JsonObject var1 = var0.deepCopy();

         for (brjmflnnuwtobramjjj.bkctflqpmnptkckehdv var3 : bizhznddvcytpnrvyex) {
            JsonObject var4 = null;
            boolean var5 = false;

            for (String var7 : var3.legacy()) {
               JsonElement var8 = var0.get(var7);
               if (var8 != null && var8.isJsonObject()) {
                  JsonObject var9 = var8.getAsJsonObject();
                  if (var4 == null) {
                     var4 = new JsonObject();

                     for (String var11 : List.of("enabled", "keybind", "bindingsVersion", "bindings", "pinned")) {
                        if (var9.has(var11)) {
                           var4.add(var11, var9.get(var11).deepCopy());
                        }
                     }
                  }

                  JsonElement var12 = var9.get("enabled");
                  var5 |= var12 != null && var12.isJsonPrimitive() && var12.getAsJsonPrimitive().isBoolean() && var12.getAsBoolean();
               }

               var1.remove(var7);
            }

            if (!var0.has(var3.target()) && var4 != null) {
               var4.addProperty("enabled", var5);
               var4.add("settings", new JsonObject());
               var1.add(var3.target(), var4);
            }
         }

         return var1;
      }
   }

   private record bkctflqpmnptkckehdv(String target, List<String> legacy) {
   }
}
