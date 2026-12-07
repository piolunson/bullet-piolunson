package com.bulletclient.client.util;

import com.google.gson.JsonObject;

public final class boorjxxdnozvezwwcah {
   private boorjxxdnozvezwwcah() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 != null && !var0.has("label_mode") && var0.has("item_icons")) {
         JsonObject var1 = var0.deepCopy();
         if (var1.get("item_icons").isJsonPrimitive() && var1.get("item_icons").getAsJsonPrimitive().isBoolean()) {
            var1.addProperty("label_mode", var1.get("item_icons").getAsBoolean() ? "Icon + Name" : "Name Only");
         }

         return var1;
      } else {
         return var0;
      }
   }
}
