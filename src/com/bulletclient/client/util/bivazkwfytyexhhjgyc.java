package com.bulletclient.client.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bivazkwfytyexhhjgyc {
   public static final int bkfulmhglaotdpenuhp = 1;
   public static final String bglalbhzrhvfqfqxfpf = "fast_response_revision";

   private bivazkwfytyexhhjgyc() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = befdkyxdvwlsgqbwruu(var0);
         if (var1.has("look_action_delay") && bowcxqfcmiqxuqqpbbc(var1)) {
            if (var1 == var0) {
               var1 = var0.deepCopy();
            }

            if (bjbuqboszjjecjhwvtr(var1.get("look_action_delay"))
               && bvvjsfohvxmiundfxqx(var1, "fast_response", true)
               && bfxqezogxjgsojjjzvw(var1, "pacing", "Gentle")
               && bfxqezogxjgsojjjzvw(var1, "place_interval_(ms)", 250.0)
               && bfxqezogxjgsojjjzvw(var1, "break_delay_(ms)", 150.0)) {
               JsonArray var2 = new JsonArray();
               var2.add(0);
               var2.add(0);
               var1.add("look_action_delay", var2);
            }

            var1.addProperty("fast_response_revision", 1);
            return var1;
         } else {
            return var1;
         }
      }
   }

   private static boolean bowcxqfcmiqxuqqpbbc(JsonObject var0) {
      JsonElement var1 = var0.get("fast_response_revision");
      return var1 == null || benumylyzzmtucdkghr(var1, 0.0);
   }

   private static boolean bjbuqboszjjecjhwvtr(JsonElement var0) {
      if (benumylyzzmtucdkghr(var0, 1.0)) {
         return true;
      } else {
         return var0 != null && var0.isJsonArray() && var0.getAsJsonArray().size() == 2
            ? benumylyzzmtucdkghr(var0.getAsJsonArray().get(0), 1.0) && benumylyzzmtucdkghr(var0.getAsJsonArray().get(1), 1.0)
            : false;
      }
   }

   private static boolean bvvjsfohvxmiundfxqx(JsonObject var0, String var1, boolean var2) {
      JsonElement var3 = var0.get(var1);
      return var3 == null || var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isBoolean() && var3.getAsBoolean() == var2;
   }

   private static boolean bfxqezogxjgsojjjzvw(JsonObject var0, String var1, String var2) {
      JsonElement var3 = var0.get(var1);
      return var3 == null || var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isString() && var2.equals(var3.getAsString());
   }

   private static boolean bfxqezogxjgsojjjzvw(JsonObject var0, String var1, double var2) {
      JsonElement var4 = var0.get(var1);
      return var4 == null || benumylyzzmtucdkghr(var4, var2);
   }

   private static boolean benumylyzzmtucdkghr(JsonElement var0, double var1) {
      return var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber() && var0.getAsDouble() == var1;
   }

   private static JsonObject befdkyxdvwlsgqbwruu(JsonObject var0) {
      if (var0.has("silent")) {
         return var0;
      } else {
         JsonElement var1 = var0.get("head_bob");
         if (var1 != null && var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isString()) {
            String var2 = var1.getAsString();
            if (!"Silent".equals(var2) && !"Manual".equals(var2)) {
               return var0;
            } else {
               JsonObject var3 = var0.deepCopy();
               var3.addProperty("silent", "Silent".equals(var2));
               return var3;
            }
         } else {
            return var0;
         }
      }
   }
}
