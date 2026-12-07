package com.bulletclient.client.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;

public final class bacfhdstxyiqhxfsfqv {
   private bacfhdstxyiqhxfsfqv() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         boolean var1 = !var0.has("trash_items_v2") && var0.has("trash_items") && var0.get("trash_items").isJsonArray();
         JsonArray var2 = var1
            ? var0.getAsJsonArray("trash_items")
            : (var0.has("trash_items_v2") && var0.get("trash_items_v2").isJsonArray() ? var0.getAsJsonArray("trash_items_v2") : null);
         if (var2 == null) {
            return var0;
         } else {
            boolean var3 = benumylyzzmtucdkghr(var2);
            if (!var1 && !var3) {
               return var0;
            } else {
               JsonObject var4 = var0.deepCopy();
               JsonArray var5 = var2.deepCopy();
               if (var3) {
                  var5.add("stone");
               }

               var4.add("trash_items_v2", var5);
               return var4;
            }
         }
      }
   }

   private static boolean benumylyzzmtucdkghr(JsonArray var0) {
      List var1 = bytimnvlaavncqdpmdv.bhscxcnhuckuqvrxczf();
      if (var0.size() != var1.size()) {
         return false;
      } else {
         for (int var2 = 0; var2 < var1.size(); var2++) {
            JsonElement var3 = var0.get(var2);
            if (!var3.isJsonPrimitive() || !var3.getAsJsonPrimitive().isString() || !((String)var1.get(var2)).equals(var3.getAsString())) {
               return false;
            }
         }

         return true;
      }
   }
}
