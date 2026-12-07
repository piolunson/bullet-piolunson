package com.bulletclient.client.util;

import com.google.gson.JsonObject;

public final class bgfnbmapexybopiwsny {
   private bgfnbmapexybopiwsny() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            if (var0.has("bow_aim_revision") && var0.get("bow_aim_revision").getAsInt() >= 1) {
               return var0;
            }
         } catch (RuntimeException var2) {
            return var0;
         }

         JsonObject var1 = var0.deepCopy();
         var1.addProperty("bow_aim_revision", 1);
         var1.addProperty("stillonly", false);
         return var1;
      }
   }
}
