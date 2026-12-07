package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bhcptxmfkkfatanvrjg {
   public static final int bjokzbbnyadpeliqspc = 1;
   public static final String btsgqvprbxdwsjcmfze = "blatant_profile_revision";
   public static final String bclwzeuvsdsxtaxsawf = "Blatant";

   private bhcptxmfkkfatanvrjg() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      return benumylyzzmtucdkghr(var0, var0);
   }

   public static JsonObject benumylyzzmtucdkghr(JsonObject var0, JsonObject var1) {
      if (var1 == null) {
         return null;
      } else {
         JsonObject var2 = var1.deepCopy();
         JsonElement var3 = var2.get("AutoMace");
         if (var3 != null && var3.isJsonObject()) {
            JsonObject var4 = var3.getAsJsonObject();
            JsonElement var5 = var4.get("settings");
            if (var5 != null && !var5.isJsonObject()) {
               return var2;
            } else {
               JsonObject var6 = var5 == null ? new JsonObject() : var5.getAsJsonObject();
               JsonObject var7 = bxdqzobyltkxlokvcvp(var0);
               if (var7 != null && bduerghvnfxovuowvek(var7) >= 1) {
                  bkctflqpmnptkckehdv(var7, var6, "aim_math");
                  bkctflqpmnptkckehdv(var7, var6, "blatant_profile_revision");
               } else if (bduerghvnfxovuowvek(var6) < 1) {
                  JsonElement var8 = var6.get("aim_math");
                  if (var8 == null || var8.isJsonPrimitive() && "Natural".equals(var8.getAsString())) {
                     var6.addProperty("aim_math", "Blatant");
                  }

                  var6.addProperty("blatant_profile_revision", 1);
               }

               var4.add("settings", var6);
               return var2;
            }
         } else {
            return var2;
         }
      }
   }

   private static JsonObject bxdqzobyltkxlokvcvp(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonElement var1 = var0.get("AutoMace");
         if (var1 != null && var1.isJsonObject()) {
            JsonElement var2 = var1.getAsJsonObject().get("settings");
            return var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null;
         } else {
            return null;
         }
      }
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, JsonObject var1, String var2) {
      JsonElement var3 = var0.get(var2);
      if (var3 == null) {
         var1.remove(var2);
      } else {
         var1.add(var2, var3.deepCopy());
      }
   }

   private static int bduerghvnfxovuowvek(JsonObject var0) {
      try {
         JsonElement var1 = var0.get("blatant_profile_revision");
         return var1 != null && var1.isJsonPrimitive() ? (int)Math.round(Math.max(0.0, Math.min(2.147483647E9, var1.getAsDouble()))) : 0;
      } catch (RuntimeException var2) {
         return 0;
      }
   }
}
