package com.bulletclient.client.compat.anubis.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1887;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5455;
import net.minecraft.class_6880;
import net.minecraft.class_7923;
import net.minecraft.class_7924;
import net.minecraft.class_9334;

@Environment(EnvType.CLIENT)
public final class bhxqotgssmnhsolyerz {
   private static final String[] biprbuewfbvzjpckzao = new String[]{"i", "ii", "iii", "iv", "v", "vi", "vii", "viii", "ix", "x"};
   private static class_5455 begyopykbelteqbkgsa;
   private static List<class_6880<class_1887>> biyadfqvckxiwgdtxgb = List.of();

   private bhxqotgssmnhsolyerz() {
   }

   public static class_1792 bhobugchdsaaunxcako(String var0) {
      String var2 = var0 == null ? "" : var0.trim().toLowerCase(Locale.ROOT).replace(' ', '_');
      if (var2.isEmpty()) {
         return null;
      } else {
         if (var2.indexOf(58) < 0) {
            var2 = "minecraft:" + var2;
         }

         class_2960 var1;
         if ((var1 = class_2960.method_12829(var2)) != null && class_7923.field_41178.method_10250(var1)) {
            class_1792 var4 = (class_1792)class_7923.field_41178.method_63535(var1);
            return var4 == class_1802.field_8162 ? null : var4;
         } else {
            return null;
         }
      }
   }

   public static String bfxqezogxjgsojjjzvw(class_1792 var0) {
      class_2960 var1 = class_7923.field_41178.method_10221(var0);
      return "minecraft".equals(var1.method_12836()) ? var1.method_12832() : var1.toString();
   }

   public static boolean bvvjsfohvxmiundfxqx(class_1792 var0) {
      if (var0 == null) {
         return false;
      } else if (var0 == class_1802.field_8598) {
         return true;
      } else {
         List var1 = bvnzeoacxveukyzsydh();
         class_1799 var2 = var0.method_7854();
         if (var1.isEmpty()) {
            return var2.method_57826(class_9334.field_53695);
         } else {
            for (class_6880 var4 : var1) {
               if (((class_1887)var4.comp_349()).method_60046(var2)) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   public static List<class_6880<class_1887>> bsxubcxqdnuuobulofm(class_1792 var0) {
      ArrayList var1 = new ArrayList();
      if (var0 == null) {
         return var1;
      } else {
         class_1799 var2 = var0.method_7854();
         boolean var3 = var0 == class_1802.field_8598;

         for (class_6880 var5 : bvnzeoacxveukyzsydh()) {
            if (var3 || ((class_1887)var5.comp_349()).method_60046(var2)) {
               var1.add(var5);
            }
         }

         var1.sort(Comparator.comparing(var0x -> ((class_1887)var0x.comp_349()).comp_2686().getString(), String.CASE_INSENSITIVE_ORDER));
         return var1;
      }
   }

   public static List<class_6880<class_1887>> bvnzeoacxveukyzsydh() {
      class_310 var0 = class_310.method_1551();
      if (var0.field_1687 == null) {
         return List.of();
      } else {
         class_5455 var1 = var0.field_1687.method_30349();
         if (var1 != begyopykbelteqbkgsa) {
            ArrayList var2 = new ArrayList();
            var1.method_30530(class_7924.field_41265).method_42017().forEach(var2::add);
            biyadfqvckxiwgdtxgb = List.copyOf(var2);
            begyopykbelteqbkgsa = var1;
         }

         return biyadfqvckxiwgdtxgb;
      }
   }

   public static String bkctflqpmnptkckehdv(class_6880<class_1887> var0) {
      return (String)var0.method_40230().map(var0x -> var0x.method_29177().method_12832()).orElse("");
   }

   public static String bszckwcugsbsuzhekpq(String var0) {
      String var1 = var0 == null ? "" : var0.toLowerCase(Locale.ROOT);
      StringBuilder var2 = new StringBuilder(var1.length());

      for (int var3 = 0; var3 < var1.length(); var3++) {
         char var4 = var1.charAt(var3);
         if (var4 >= 'a' && var4 <= 'z' || var4 >= '0' && var4 <= '9') {
            var2.append(var4);
         }
      }

      return var2.toString();
   }

   public static Map<String, Integer> bxwubizsxerxvvgyccx(String var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      if (var0 == null) {
         return var1;
      } else {
         for (String var5 : var0.split("[,;]")) {
            String var8 = var5.trim();
            if (!var8.isEmpty()) {
               int var9 = 1;
               int var10 = var8.lastIndexOf(32);
               int var7;
               if (var10 > 0 && (var7 = bcelhfldkdfsqcoxrsm(var8.substring(var10 + 1).trim())) > 0) {
                  var9 = var7;
                  var8 = var8.substring(0, var10).trim();
               }

               String var6;
               if (!(var6 = bszckwcugsbsuzhekpq(var8)).isEmpty()) {
                  var1.put(var6, var9);
               }
            }
         }

         return var1;
      }
   }

   private static int bcelhfldkdfsqcoxrsm(String var0) {
      try {
         int var1 = Integer.parseInt(var0);
         return var1 >= 1 && var1 <= 10 ? var1 : 0;
      } catch (NumberFormatException var4) {
         String var2 = var0.toLowerCase(Locale.ROOT);

         for (int var3 = 0; var3 < biprbuewfbvzjpckzao.length; var3++) {
            if (biprbuewfbvzjpckzao[var3].equals(var2)) {
               return var3 + 1;
            }
         }

         return 0;
      }
   }

   public static String bxqegnymqbwnrqvpjqo(int var0) {
      return var0 >= 1 && var0 <= biprbuewfbvzjpckzao.length ? biprbuewfbvzjpckzao[var0 - 1].toUpperCase(Locale.ROOT) : Integer.toString(var0);
   }
}
