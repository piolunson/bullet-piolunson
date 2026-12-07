package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class beyzjmqvivnzbhleogc {
   private beyzjmqvivnzbhleogc() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0, Map<String, Set<String>> var1) {
      JsonObject var2 = var0 == null ? new JsonObject() : var0.deepCopy();

      for (Entry var4 : var1.entrySet()) {
         JsonElement var5 = var2.get((String)var4.getKey());
         if (var5 != null && var5.isJsonObject()) {
            JsonElement var6 = var5.getAsJsonObject().get("settings");
            if (var6 != null && var6.isJsonObject()) {
               for (String var8 : (Set)var4.getValue()) {
                  var6.getAsJsonObject().remove(var8);
               }
            }
         }
      }

      return var2;
   }
}
