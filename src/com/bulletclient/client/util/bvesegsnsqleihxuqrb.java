package com.bulletclient.client.util;

import com.google.gson.JsonObject;

public final class bvesegsnsqleihxuqrb {
   private bvesegsnsqleihxuqrb() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = var0.deepCopy();
         bsxubcxqdnuuobulofm(var1, "countself", "count_self");
         bsxubcxqdnuuobulofm(var1, "deathmessage", "death_message");
         return var1;
      }
   }

   private static void bsxubcxqdnuuobulofm(JsonObject var0, String var1, String var2) {
      if (!var0.has(var2) && var0.has(var1)) {
         var0.add(var2, var0.get(var1));
      }
   }
}
