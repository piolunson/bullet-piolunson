package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class bgpmlwqntghglkrgros {
   private static final String bpdegszcjzfbyydriyx = "PearlCatch";
   private static final String bkyyblgcwfcyjmffeay = "KeyPearl";

   private bgpmlwqntghglkrgros() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = bvvjsfohvxmiundfxqx(var0, "PearlCatch");
         JsonObject var2 = bvvjsfohvxmiundfxqx(var1, "settings");
         if (var2 != null && var2.has("action")) {
            return var0;
         } else {
            JsonObject var3 = bvvjsfohvxmiundfxqx(var0, "KeyPearl");
            if (var3 == null) {
               return var0;
            } else {
               boolean var4 = bimobfjadcpavqmkrgb(var1);
               boolean var5 = bimobfjadcpavqmkrgb(var3);
               boolean var6 = !bxncoqjatpdqxpxgouc(var1) && bxncoqjatpdqxpxgouc(var3);
               String var7 = var4 ? "Catch" : (!var5 && var1 != null && !var6 ? "Catch" : "Pearl");
               JsonObject var8 = var0.deepCopy();
               JsonObject var9 = var1 == null ? new JsonObject() : var1.deepCopy();
               JsonObject var10 = var2 == null ? new JsonObject() : var2.deepCopy();
               JsonObject var11 = bvvjsfohvxmiundfxqx(var3, "settings");

               for (String var15 : new String[]{"offhand_first", "restore", "restore_delay"}) {
                  bkctflqpmnptkckehdv(var10, var15, var11, var15);
               }

               var10.addProperty("action", var7);
               var9.add("settings", var10);
               var9.addProperty("enabled", var4 || var5);
               if (var6) {
                  var9.add("keybind", var3.get("keybind").deepCopy());
               }

               bkctflqpmnptkckehdv(var9, "pinned", var3, "pinned");
               var8.add("PearlCatch", var9);
               return var8;
            }
         }
      }
   }

   private static JsonObject bvvjsfohvxmiundfxqx(JsonObject var0, String var1) {
      JsonElement var2 = var0 == null ? null : var0.get(var1);
      return var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null;
   }

   private static boolean bimobfjadcpavqmkrgb(JsonObject var0) {
      JsonElement var1 = var0 == null ? null : var0.get("enabled");
      if (var1 != null && !var1.isJsonNull()) {
         try {
            return var1.getAsBoolean();
         } catch (RuntimeException var3) {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean bxncoqjatpdqxpxgouc(JsonObject var0) {
      JsonElement var1 = var0 == null ? null : var0.get("keybind");
      if (var1 != null && !var1.isJsonNull()) {
         try {
            return var1.getAsInt() != -1;
         } catch (RuntimeException var3) {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, String var1, JsonObject var2, String var3) {
      if (!var0.has(var1) || var0.get(var1).isJsonNull()) {
         JsonElement var4 = var2 == null ? null : var2.get(var3);
         if (var4 != null && !var4.isJsonNull()) {
            var0.add(var1, var4.deepCopy());
         }
      }
   }
}
