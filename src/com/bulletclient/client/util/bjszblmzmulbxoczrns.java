package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bjszblmzmulbxoczrns {
   private bjszblmzmulbxoczrns() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 != null && var0.has("PearlIntercept")) {
         JsonObject var1 = var0.deepCopy();
         JsonElement var2 = var1.remove("PearlIntercept");
         if (!var1.has("PearlStrike") && var2 != null && var2.isJsonObject()) {
            JsonObject var3 = var2.getAsJsonObject();
            JsonObject var4 = new JsonObject();
            bkctflqpmnptkckehdv(var3, var4, "keybind");
            bkctflqpmnptkckehdv(var3, var4, "pinned");
            var4.addProperty("enabled", false);
            JsonObject var5 = new JsonObject();
            JsonElement var6 = var3.get("settings");
            if (var6 != null && var6.isJsonObject()) {
               for (String var10 : new String[]{"target_range", "auto_swap", "feedback"}) {
                  bkctflqpmnptkckehdv(var6.getAsJsonObject(), var5, var10);
               }
            }

            var4.add("settings", var5);
            var1.add("PearlStrike", var4);
         }

         return var1;
      } else {
         return var0;
      }
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, JsonObject var1, String var2) {
      JsonElement var3 = var0.get(var2);
      if (var3 != null) {
         var1.add(var2, var3.deepCopy());
      }
   }
}
