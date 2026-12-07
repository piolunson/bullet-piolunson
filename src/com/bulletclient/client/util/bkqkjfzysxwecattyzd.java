package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bkqkjfzysxwecattyzd {
   public static final int bbcqxgznxuwuddfoqhi = 2;
   private static final String blqecjeqqkxmzozyqbs = "player_info_revision";

   private bkqkjfzysxwecattyzd() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      JsonElement var1 = var0 == null ? null : var0.get("player_info_revision");
      double var2 = var1 != null && var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isNumber() ? var1.getAsDouble() : 0.0;
      if (var2 >= 2.0) {
         return var0;
      } else {
         JsonObject var4 = var0 == null ? new JsonObject() : var0.deepCopy();
         if (!(var2 >= 1.0)) {
            var4.addProperty("show_name", true);
            var4.addProperty("health_bar", "Left");
            var4.addProperty("show_held_item", true);
            var4.addProperty("health_text", false);
            var4.addProperty("info_scale", 1.0);
         }

         var4.addProperty("name_hide_original", true);
         var4.addProperty("friend_name_hide_original", true);
         var4.addProperty("player_info_revision", 2);
         return var4;
      }
   }
}
