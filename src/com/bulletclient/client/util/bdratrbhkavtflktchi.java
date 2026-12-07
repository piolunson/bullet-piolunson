package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bdratrbhkavtflktchi {
   public static final int bwmcfnhckcgfnnemftf = 1;
   public static final String bjhutyjyernoaocbrcq = "natural_profile_revision";
   public static final String beeihmemqtvrkslwxmj = "Natural";

   private bdratrbhkavtflktchi() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      return benumylyzzmtucdkghr(var0, var0);
   }

   public static JsonObject benumylyzzmtucdkghr(JsonObject var0, JsonObject var1) {
      if (var1 == null) {
         return null;
      } else {
         JsonObject var2 = var1.deepCopy();
         JsonElement var3 = var0 == null ? null : var0.get("AutoMace");
         if (var3 != null && var3.isJsonObject()) {
            JsonObject var4 = var3.getAsJsonObject().deepCopy();
            var2.add("AutoMace", var4);
            JsonElement var5 = var4.get("settings");
            if (var5 != null && !var5.isJsonObject()) {
               return var2;
            } else {
               JsonObject var6 = var5 == null ? new JsonObject() : var5.getAsJsonObject();
               if (bsxubcxqdnuuobulofm(var6, "natural_profile_revision") >= 1) {
                  return var2;
               } else {
                  JsonElement var7 = var6.get("aim_math");
                  if (bsxubcxqdnuuobulofm(var6, "fast_profile_revision") == 1 && var7 != null && var7.isJsonPrimitive() && "Blatant".equals(var7.getAsString())
                     )
                   {
                     var6.addProperty("aim_math", "Natural");
                  }

                  var6.addProperty("natural_profile_revision", 1);
                  var4.add("settings", var6);
                  return var2;
               }
            }
         } else {
            return var2;
         }
      }
   }

   private static int bsxubcxqdnuuobulofm(JsonObject var0, String var1) {
      try {
         JsonElement var2 = var0.get(var1);
         return var2 != null && var2.isJsonPrimitive() ? (int)Math.round(Math.max(0.0, Math.min(2.147483647E9, var2.getAsDouble()))) : 0;
      } catch (RuntimeException var3) {
         return 0;
      }
   }
}
