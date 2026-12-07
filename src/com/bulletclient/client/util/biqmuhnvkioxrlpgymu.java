package com.bulletclient.client.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Set;
import java.util.Map.Entry;

public final class biqmuhnvkioxrlpgymu {
   public static final int bitaziujrsirxvplocy = 120000;
   private static final Set<Class<?>> bltssmllmpzzmccimxb = Set.of(
      com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw.class,
      com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq.class,
      com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw.class,
      com.bulletclient.client.module.setting.bqvfnbleutdmpguxhqn.class,
      com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr.class,
      com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz.class,
      com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx.class,
      com.bulletclient.client.module.setting.benumylyzzmtucdkghr.class,
      com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm.class
   );

   private biqmuhnvkioxrlpgymu() {
   }

   public static JsonObject byjelzpbojcrbjcccwc(JsonObject var0) {
      bpsbszsfilaibrjmqxe(var0 != null && (var0.keySet().equals(Set.of("version", "modules")) || var0.keySet().equals(Set.of("version", "modules", "purpose"))));
      if (var0.has("purpose")) {
         bpsbszsfilaibrjmqxe(
            var0.get("purpose").isJsonPrimitive()
               && var0.get("purpose").getAsJsonPrimitive().isString()
               && com.bulletclient.client.config.benumylyzzmtucdkghr.bapaeqawaqkrfczvifo(var0.get("purpose").getAsString())
         );
      }

      bpsbszsfilaibrjmqxe(
         var0.get("version").isJsonPrimitive() && var0.get("version").getAsJsonPrimitive().isNumber() && "1".equals(var0.get("version").getAsString())
      );
      bpsbszsfilaibrjmqxe(var0.get("modules").isJsonObject());
      JsonObject var1 = var0.getAsJsonObject("modules");
      bpsbszsfilaibrjmqxe(!var1.isEmpty() && var1.size() <= 256);

      for (Entry var3 : var1.entrySet()) {
         bpsbszsfilaibrjmqxe(bpvqghyyqcbnbqxnzhb((String)var3.getKey()) && ((JsonElement)var3.getValue()).isJsonObject());
         JsonObject var4 = ((JsonElement)var3.getValue()).getAsJsonObject();
         bpsbszsfilaibrjmqxe(var4.keySet().equals(Set.of("enabled", "settings")));
         bpsbszsfilaibrjmqxe(var4.get("enabled").isJsonPrimitive() && var4.get("enabled").getAsJsonPrimitive().isBoolean());
         bpsbszsfilaibrjmqxe(var4.get("settings").isJsonObject() && var4.getAsJsonObject("settings").size() <= 256);

         for (Entry var6 : var4.getAsJsonObject("settings").entrySet()) {
            bpsbszsfilaibrjmqxe(
               bpvqghyyqcbnbqxnzhb((String)var6.getKey()) && !bdbvqfgrrnlykvtdejv((String)var6.getKey()) && barmyywqevseuzkmjfd((JsonElement)var6.getValue())
            );
         }
      }

      bpsbszsfilaibrjmqxe(var0.toString().getBytes(StandardCharsets.UTF_8).length <= 120000);
      return var0.deepCopy();
   }

   public static JsonObject bygcbzhhqfasvdhrspw(JsonObject var0) {
      bpsbszsfilaibrjmqxe(var0 != null);
      JsonObject var1 = new JsonObject();

      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var3 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bzcgqmklwfcuxwwhrfq()) {
         JsonElement var4 = var0.get(var3.bdfnjbzvbabjyfsolbg());
         if (var4 != null && var4.isJsonObject()) {
            JsonObject var5 = var4.getAsJsonObject();
            JsonElement var6 = var5.get("enabled");
            bpsbszsfilaibrjmqxe(var6 != null && var6.isJsonPrimitive() && var6.getAsJsonPrimitive().isBoolean());
            JsonObject var7 = new JsonObject();
            JsonElement var8 = var5.get("settings");
            bpsbszsfilaibrjmqxe(var8 != null && var8.isJsonObject());

            for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var10 : var3.brunfjlqjtmxsooqzzx()) {
               if (bltssmllmpzzmccimxb.contains(var10.getClass()) && !bdbvqfgrrnlykvtdejv(var10.id())) {
                  JsonElement var11 = var8.getAsJsonObject().get(var10.id());
                  if (var11 != null) {
                     bpsbszsfilaibrjmqxe(bkctflqpmnptkckehdv(var10, var11));
                     var7.add(var10.id(), var11.deepCopy());
                  }
               }
            }

            JsonObject var13 = new JsonObject();
            var13.add("enabled", var6.deepCopy());
            var13.add("settings", var7);
            var1.add(var3.bdfnjbzvbabjyfsolbg(), var13);
         }
      }

      JsonObject var12 = new JsonObject();
      var12.addProperty("version", 1);
      var12.add("modules", var1);
      return byjelzpbojcrbjcccwc(var12);
   }

   private static boolean bpvqghyyqcbnbqxnzhb(String var0) {
      return var0 != null
         && !var0.isBlank()
         && var0.codePointCount(0, var0.length()) <= 96
         && var0.codePoints().noneMatch(Character::isISOControl)
         && !Set.of("__proto__", "prototype", "constructor").contains(var0);
   }

   private static boolean bdbvqfgrrnlykvtdejv(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");
      return var1.contains("keybind")
         || var1.contains("hotkey")
         || var1.contains("keycode")
         || var1.startsWith("bind")
         || var1.endsWith("bind")
         || var1.endsWith("binding")
         || var1.endsWith("key")
         || var1.equals("holdbind");
   }

   private static boolean barmyywqevseuzkmjfd(JsonElement var0) {
      if (var0 == null || var0.isJsonNull()) {
         return false;
      } else if (var0.isJsonPrimitive()) {
         JsonPrimitive var5 = var0.getAsJsonPrimitive();
         return var5.isBoolean()
            || var5.isNumber() && Double.isFinite(var5.getAsDouble())
            || var5.isString() && var5.getAsString().codePointCount(0, var5.getAsString().length()) <= 2048;
      } else if (var0.isJsonObject()) {
         JsonObject var4 = var0.getAsJsonObject();
         return var4.keySet().equals(Set.of("r", "g", "b"))
            && bobwzwehhhdsnmvhjhg(var4.get("r"))
            && bobwzwehhhdsnmvhjhg(var4.get("g"))
            && bobwzwehhhdsnmvhjhg(var4.get("b"));
      } else {
         JsonArray var1 = var0.getAsJsonArray();
         if (var1.size() == 2 && bgqurtxjxahwllrsdlj(var1.get(0)) && bgqurtxjxahwllrsdlj(var1.get(1))) {
            return true;
         } else if (var1.size() > 1024) {
            return false;
         } else {
            for (JsonElement var3 : var1) {
               if (!var3.isJsonPrimitive() || !var3.getAsJsonPrimitive().isString() || var3.getAsString().length() > 128) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   private static boolean bgqurtxjxahwllrsdlj(JsonElement var0) {
      return var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber() && Double.isFinite(var0.getAsDouble());
   }

   private static boolean bobwzwehhhdsnmvhjhg(JsonElement var0) {
      return bgqurtxjxahwllrsdlj(var0) && var0.getAsDouble() >= 0.0 && var0.getAsDouble() <= 1.0;
   }

   private static boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var0, JsonElement var1) {
      if (!barmyywqevseuzkmjfd(var1)) {
         return false;
      } else {
         Class var2 = var0.getClass();
         if (var2 == com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw.class) {
            return var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isBoolean();
         } else if (var2 == com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq.class) {
            return bgqurtxjxahwllrsdlj(var1);
         } else if (var2 != com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw.class
            && var2 != com.bulletclient.client.module.setting.bqvfnbleutdmpguxhqn.class
            && var2 != com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr.class) {
            if (var2 == com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx.class) {
               return var1.isJsonObject();
            } else if (var2 == com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz.class) {
               return var1.isJsonArray()
                  && var1.getAsJsonArray().size() == 2
                  && bgqurtxjxahwllrsdlj(var1.getAsJsonArray().get(0))
                  && bgqurtxjxahwllrsdlj(var1.getAsJsonArray().get(1));
            } else if (!var1.isJsonArray()) {
               return false;
            } else {
               for (JsonElement var4 : var1.getAsJsonArray()) {
                  if (!var4.isJsonPrimitive() || !var4.getAsJsonPrimitive().isString()) {
                     return false;
                  }
               }

               return var2 == com.bulletclient.client.module.setting.benumylyzzmtucdkghr.class
                  || var2 == com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm.class;
            }
         } else {
            return var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isString();
         }
      }
   }

   private static void bpsbszsfilaibrjmqxe(boolean var0) {
      if (!var0) {
         throw new IllegalArgumentException("The public profile contains unsupported or oversized settings.");
      }
   }
}
