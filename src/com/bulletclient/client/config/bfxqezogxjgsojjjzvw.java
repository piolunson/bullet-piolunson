package com.bulletclient.client.config;

import com.bulletclient.client.util.bmvcicxvrzrtqyzcpvy;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.function.IntPredicate;

public final class bfxqezogxjgsojjjzvw {
   public static final int btynwvdoqrwnguipxcf = 1;
   private static final Set<String> bltwqciqcovcvzbxyit = Set.of("key", "mode");

   private bfxqezogxjgsojjjzvw() {
   }

   public static Optional<List<bmvcicxvrzrtqyzcpvy>> bkctflqpmnptkckehdv(JsonObject var0, IntPredicate var1) {
      if (!var0.has("bindingsVersion") && !var0.has("bindings")) {
         if (!var0.has("keybind")) {
            return Optional.empty();
         } else {
            try {
               int var13 = bkctflqpmnptkckehdv(var0.get("keybind"), "keybind");
               return var13 != -1 && !var1.test(var13)
                  ? Optional.empty()
                  : Optional.of(List.of(new bmvcicxvrzrtqyzcpvy(var13, bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.LEGACY)));
            } catch (IllegalArgumentException var12) {
               return Optional.empty();
            }
         }
      } else if (var0.has("bindingsVersion") && var0.has("bindings") && bkctflqpmnptkckehdv(var0.get("bindingsVersion"), "bindingsVersion") == 1) {
         JsonElement var2 = var0.get("bindings");
         if (var2.isJsonArray() && var2.getAsJsonArray().size() <= 10) {
            ArrayList var3 = new ArrayList();

            for (JsonElement var5 : var2.getAsJsonArray()) {
               if (var5.isJsonObject() && var5.getAsJsonObject().keySet().equals(bltwqciqcovcvzbxyit)) {
                  JsonObject var6 = var5.getAsJsonObject();
                  int var7 = bkctflqpmnptkckehdv(var6.get("key"), "binding key");
                  if (var7 != -1 && !var1.test(var7)) {
                     throw bgzaducvwdwuxiksyav("Invalid or reserved module binding key");
                  }

                  JsonElement var8 = var6.get("mode");
                  if (var8.isJsonPrimitive() && var8.getAsJsonPrimitive().isString()) {
                     String var10 = var8.getAsString();

                     bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv var9 = switch (var10) {
                        case "legacy" -> bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.LEGACY;
                        case "toggle" -> bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.TOGGLE;
                        case "hold" -> bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.HOLD;
                        default -> throw bgzaducvwdwuxiksyav("Unknown module binding mode");
                     };
                     var3.add(new bmvcicxvrzrtqyzcpvy(var7, var9));
                     continue;
                  }

                  throw bgzaducvwdwuxiksyav("Module binding mode must be a string");
               }

               throw bgzaducvwdwuxiksyav("A module binding must contain exactly key and mode");
            }

            return Optional.of(bmvcicxvrzrtqyzcpvy.normalize(var3));
         } else {
            throw bgzaducvwdwuxiksyav("Module bindings must be an array of at most 10");
         }
      } else {
         throw bgzaducvwdwuxiksyav("Unsupported or incomplete module bindings version");
      }
   }

   public static void bkctflqpmnptkckehdv(JsonObject var0, List<bmvcicxvrzrtqyzcpvy> var1) {
      List var2 = bmvcicxvrzrtqyzcpvy.normalize(var1);
      JsonArray var3 = new JsonArray();

      for (bmvcicxvrzrtqyzcpvy var5 : var2) {
         JsonObject var6 = new JsonObject();
         var6.addProperty("key", var5.key());
         var6.addProperty("mode", var5.mode().name().toLowerCase(Locale.ROOT));
         var3.add(var6);
      }

      var0.addProperty("keybind", ((bmvcicxvrzrtqyzcpvy)var2.getFirst()).key());
      var0.addProperty("bindingsVersion", 1);
      var0.add("bindings", var3);
   }

   private static int bkctflqpmnptkckehdv(JsonElement var0, String var1) {
      if (var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber()) {
         try {
            return var0.getAsBigDecimal().intValueExact();
         } catch (NumberFormatException | ArithmeticException var3) {
            throw bgzaducvwdwuxiksyav(var1 + " must be an integer in the supported range");
         }
      } else {
         throw bgzaducvwdwuxiksyav(var1 + " must be an integer");
      }
   }

   private static IllegalArgumentException bgzaducvwdwuxiksyav(String var0) {
      return new IllegalArgumentException(var0);
   }
}
