package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bgwhohbsujpuiemlvcw {
   public static final int bdhlsnpgthpqzflsiey = 1;
   public static final String bjwibqsflkavxqahiyj = "fast_profile_revision";

   private bgwhohbsujpuiemlvcw() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = var0.deepCopy();
         JsonElement var2 = var1.get("AutoMace");
         if (var2 != null && var2.isJsonObject()) {
            JsonObject var3 = var2.getAsJsonObject();
            JsonElement var4 = var3.get("settings");
            JsonObject var5 = var4 != null && var4.isJsonObject() ? var4.getAsJsonObject() : new JsonObject();
            if (bduerghvnfxovuowvek(var5) >= 1) {
               return var1;
            } else {
               var5.addProperty("aim_math", "Blatant");
               var5.addProperty("range", 12);
               var5.addProperty("horizontal_speed", 10);
               var5.addProperty("vertical_speed", 10);
               var5.addProperty("fast_profile_revision", 1);
               var3.add("settings", var5);
               return var1;
            }
         } else {
            return var1;
         }
      }
   }

   private static int bduerghvnfxovuowvek(JsonObject var0) {
      try {
         JsonElement var1 = var0.get("fast_profile_revision");
         return var1 != null && !var1.isJsonNull() ? var1.getAsInt() : 0;
      } catch (RuntimeException var2) {
         return 0;
      }
   }
}
