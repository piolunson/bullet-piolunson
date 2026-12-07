package com.bulletclient.client.config;

import com.bulletclient.client.util.brqxymwzqqbcxguwrbl;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.IntPredicate;

public final class bvvjsfohvxmiundfxqx {
   private bvvjsfohvxmiundfxqx() {
   }

   public static List<brqxymwzqqbcxguwrbl> benumylyzzmtucdkghr(JsonObject var0, IntPredicate var1) {
      boolean var2 = var0.has("settingBindingsVersion");
      boolean var3 = var0.has("settingBindings");
      if (!var2 && !var3) {
         return List.of();
      } else if (var2 && var3 && bqvfnbleutdmpguxhqn(var0.get("settingBindingsVersion")) == 1 && var0.get("settingBindings").isJsonArray()) {
         JsonArray var4 = var0.getAsJsonArray("settingBindings");
         if (var4.size() > 64) {
            throw bpvipqeywyzezvkpfch();
         } else {
            ArrayList var5 = new ArrayList();

            for (JsonElement var7 : var4) {
               if (!var7.isJsonObject()) {
                  throw bpvipqeywyzezvkpfch();
               }

               JsonObject var8 = var7.getAsJsonObject();
               String var9 = bvgzgwrclrwtmyyzdmz(var8.get("setting"));
               String var10 = bvgzgwrclrwtmyyzdmz(var8.get("action"));
               brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv var11 = brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.bkrdhceilmpkebderhj(var10);
               Set var12 = var11 == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.SELECT
                  ? Set.of("setting", "key", "action", "value")
                  : (var11.bommwdpovazjvazlbxa() ? Set.of("setting", "key", "action", "amount") : Set.of("setting", "key", "action"));
               if (!var8.keySet().equals(var12)) {
                  throw bpvipqeywyzezvkpfch();
               }

               int var13 = bqvfnbleutdmpguxhqn(var8.get("key"));
               if (var13 < 0 || !var1.test(var13)) {
                  throw bpvipqeywyzezvkpfch();
               }

               String var14 = var11 == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.SELECT ? bvgzgwrclrwtmyyzdmz(var8.get("value")) : null;
               double var15 = 0.0;
               if (var11.bommwdpovazjvazlbxa()) {
                  JsonElement var17 = var8.get("amount");
                  if (var17 == null || !var17.isJsonPrimitive() || !var17.getAsJsonPrimitive().isNumber()) {
                     throw bpvipqeywyzezvkpfch();
                  }

                  var15 = var17.getAsDouble();
               }

               var5.add(new brqxymwzqqbcxguwrbl(var9, var13, var11, var14, var15));
            }

            return brqxymwzqqbcxguwrbl.normalize(var5);
         }
      } else {
         throw bpvipqeywyzezvkpfch();
      }
   }

   public static void bkctflqpmnptkckehdv(JsonObject var0, List<brqxymwzqqbcxguwrbl> var1) {
      JsonArray var2 = new JsonArray();

      for (brqxymwzqqbcxguwrbl var4 : brqxymwzqqbcxguwrbl.normalize(var1)) {
         JsonObject var5 = new JsonObject();
         var5.addProperty("setting", var4.setting());
         var5.addProperty("key", var4.key());
         var5.addProperty("action", var4.action().id());
         if (var4.action() == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.SELECT) {
            var5.addProperty("value", var4.value());
         }

         if (var4.action().bommwdpovazjvazlbxa()) {
            var5.addProperty("amount", var4.amount());
         }

         var2.add(var5);
      }

      var0.addProperty("settingBindingsVersion", 1);
      var0.add("settingBindings", var2);
   }

   private static int bqvfnbleutdmpguxhqn(JsonElement var0) {
      if (var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber()) {
         try {
            return var0.getAsBigDecimal().intValueExact();
         } catch (NumberFormatException | ArithmeticException var2) {
            throw bpvipqeywyzezvkpfch();
         }
      } else {
         throw bpvipqeywyzezvkpfch();
      }
   }

   private static String bvgzgwrclrwtmyyzdmz(JsonElement var0) {
      if (var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isString()) {
         return var0.getAsString();
      } else {
         throw bpvipqeywyzezvkpfch();
      }
   }

   private static IllegalArgumentException bpvipqeywyzezvkpfch() {
      return new IllegalArgumentException("Unsupported setting bindings; original configuration preserved");
   }
}
