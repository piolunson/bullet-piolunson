package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_7923;

@Environment(EnvType.CLIENT)
final class barmyywqevseuzkmjfd {
   private static final Pattern bhujhadcrvbmsmbyvno = Pattern.compile("(?<!\\d)(\\d{1,5})\\s*([dhms])");
   final class_1792 bczptvqliskuqzvunkf;
   final boolean boigbugbkfvesdvcjug;
   final barmyywqevseuzkmjfd.bkctflqpmnptkckehdv bxzdhkmnzuqnqonkirl;
   final String bumetjxytbbjfwhwhyp;
   final String baupipoyniabamxxfpg;
   final List<bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv> bzkbfuuqnipcomnefnq;
   final boolean byvdgjqflbidytzrtkx;
   final long bbtwqxuolmksrximcpl;
   final int bbtvrttvahvdqcervva;

   private barmyywqevseuzkmjfd(
      class_1792 var1,
      boolean var2,
      barmyywqevseuzkmjfd.bkctflqpmnptkckehdv var3,
      String var4,
      String var5,
      List<bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv> var6,
      boolean var7,
      long var8,
      int var10
   ) {
      this.bczptvqliskuqzvunkf = var1;
      this.boigbugbkfvesdvcjug = var2;
      this.bxzdhkmnzuqnqonkirl = var3;
      this.bumetjxytbbjfwhwhyp = var4;
      this.baupipoyniabamxxfpg = var5;
      this.bzkbfuuqnipcomnefnq = var6;
      this.byvdgjqflbidytzrtkx = var7;
      this.bbtwqxuolmksrximcpl = var8;
      this.bbtvrttvahvdqcervva = var10;
   }

   static barmyywqevseuzkmjfd bkctflqpmnptkckehdv(String var0, String var1, boolean var2, long var3, int var5) {
      List var9 = bxncoqjatpdqxpxgouc.parseEnchants(var1);
      barmyywqevseuzkmjfd.bkctflqpmnptkckehdv var10 = barmyywqevseuzkmjfd.bkctflqpmnptkckehdv.bcifyccxyqvmcodcekh(var0);
      if (var10 != null) {
         return new barmyywqevseuzkmjfd(var10.item, true, var10, var10.label, var10.search, var9, var2, var3, var5);
      } else {
         String var8 = var0 == null ? "" : var0.trim().toLowerCase(Locale.ROOT).replace(' ', '_');
         if (var8.startsWith("minecraft:")) {
            var8 = var8.substring("minecraft:".length());
         }

         boolean var6;
         class_1792 var7;
         if ((var7 = bxncoqjatpdqxpxgouc.resolveItem((var6 = var8.startsWith("shard_")) ? "netherite_" + var8.substring("shard_".length()) : var8)) == null) {
            return null;
         } else {
            String var12 = var6 ? "Shard " + bsyfbbcmziiejvzepzp(var8.substring("shard_".length())) : new class_1799(var7).method_7964().getString();
            return new barmyywqevseuzkmjfd(var7, var6, null, var12, bxncoqjatpdqxpxgouc.searchText(var7), var9, var2, var3, var6 ? var5 : 0);
         }
      }
   }

   private static String bsyfbbcmziiejvzepzp(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (String var5 : var0.split("_")) {
         if (!var5.isEmpty()) {
            if (var1.length() > 0) {
               var1.append(' ');
            }

            var1.append(Character.toUpperCase(var5.charAt(0))).append(var5.substring(1));
         }
      }

      return var1.toString();
   }

   boolean btktsyzjpevueiiqpxe(class_1799 var1) {
      if (!var1.method_7960() && var1.method_31574(this.bczptvqliskuqzvunkf)) {
         String var2 = bduerghvnfxovuowvek.bszckwcugsbsuzhekpq(var1.method_7964().getString());
         if (this.bxzdhkmnzuqnqonkirl != null) {
            if (!var2.contains(this.bxzdhkmnzuqnqonkirl.keyword)) {
               return false;
            }

            if (!this.bxzdhkmnzuqnqonkirl.exclude.isEmpty() && var2.contains(this.bxzdhkmnzuqnqonkirl.exclude)) {
               return false;
            }
         } else if (var2.contains("shard") != this.boigbugbkfvesdvcjug) {
            return false;
         }

         return this.bzkbfuuqnipcomnefnq.isEmpty() || bxncoqjatpdqxpxgouc.enchantsMatch(var1, this.bzkbfuuqnipcomnefnq, this.byvdgjqflbidytzrtkx);
      } else {
         return false;
      }
   }

   boolean bvyqvzzkmkcvmcmkapj() {
      return this.bxzdhkmnzuqnqonkirl != null || this.boigbugbkfvesdvcjug;
   }

   boolean matches(class_1799 var1) {
      if (!this.btktsyzjpevueiiqpxe(var1)) {
         return false;
      } else {
         return this.bxzdhkmnzuqnqonkirl != null
            ? btewvctgzwuxdhjclwb(var1) >= Math.max(0, this.bbtvrttvahvdqcervva)
            : this.bbtvrttvahvdqcervva <= 0 || btewvctgzwuxdhjclwb(var1) >= this.bbtvrttvahvdqcervva;
      }
   }

   static int btewvctgzwuxdhjclwb(class_1799 var0) {
      ArrayList var1 = new ArrayList();

      for (String var3 : bduerghvnfxovuowvek.bvgzgwrclrwtmyyzdmz(var0)) {
         var1.add(bduerghvnfxovuowvek.normalize(var3));
      }

      ArrayList var13 = new ArrayList();

      for (int var14 = 0; var14 < var1.size(); var14++) {
         if (((String)var1.get(var14)).contains("$") || ((String)var1.get(var14)).contains("seller")) {
            var13.add(var14);
         }
      }

      int var15 = -1;
      int var4 = -1;
      int var5 = 0;

      for (int var6 = 0; var6 < var1.size(); var6++) {
         String var8 = (String)var1.get(var6);
         boolean var9 = var8.contains("destruct");
         int var7;
         if ((var9 || var8.contains("expire")) && (var7 = bqyxddazzmwxujpdztu(var8)) >= 0) {
            if (var9) {
               return var7;
            }

            var5++;
            int var10 = Integer.MAX_VALUE;

            for (int var12 : var13) {
               var10 = Math.min(var10, Math.abs(var12 - var6));
            }

            if (var10 > var4) {
               var4 = var10;
               var15 = var7;
            }
         }
      }

      if (var15 < 0) {
         return -1;
      } else {
         return !var13.isEmpty() && var5 < 2 && var4 < 2 ? -1 : var15;
      }
   }

   private static int bqyxddazzmwxujpdztu(String var0) {
      Matcher var1 = bhujhadcrvbmsmbyvno.matcher(var0);
      int var2 = 0;
      boolean var3 = false;

      while (var1.find()) {
         var3 = true;
         int var4 = Integer.parseInt(var1.group(1));
         String var5 = var1.group(2);
         switch (var5) {
            case "d":
               var2 += var4 * 1440;
               break;
            case "h":
               var2 += var4 * 60;
               break;
            case "m":
               var2 += var4;
         }
      }

      return var3 ? var2 : -1;
   }

   bxncoqjatpdqxpxgouc btaomodwytqnozbssan(long var1) {
      return new bxncoqjatpdqxpxgouc(
         this.bczptvqliskuqzvunkf,
         class_7923.field_41178.method_10221(this.bczptvqliskuqzvunkf).method_12832(),
         this.baupipoyniabamxxfpg,
         this.bumetjxytbbjfwhwhyp,
         var1,
         this.bzkbfuuqnipcomnefnq,
         false,
         1,
         false,
         1L,
         1L,
         0L,
         this::btktsyzjpevueiiqpxe
      );
   }

   String describe() {
      StringBuilder var1 = new StringBuilder(this.bumetjxytbbjfwhwhyp);
      if (!this.bzkbfuuqnipcomnefnq.isEmpty()) {
         StringBuilder var2 = new StringBuilder();

         for (bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv var4 : this.bzkbfuuqnipcomnefnq) {
            if (var2.length() > 0) {
               var2.append(", ");
            }

            var2.append(var4.label());
         }

         var1.append(" (").append(this.byvdgjqflbidytzrtkx ? "exactly " : "at least ").append(var2).append(')');
      }

      return var1.toString();
   }

   @Environment(EnvType.CLIENT)
   static enum bkctflqpmnptkckehdv {
      SELL_AXE("sell_axe", "Sell Axe", class_1802.field_22025, "sell axe", "sell", ""),
      DRILL("drill", "Drill", class_1802.field_22024, "drill", "drill", ""),
      SHARD_AXE("shard_axe", "Shard Axe", class_1802.field_22025, "shard axe", "shard", "sell");

      final String value;
      final String label;
      final class_1792 item;
      final String search;
      final String keyword;
      final String exclude;

      private bkctflqpmnptkckehdv(String var3, String var4, class_1792 var5, String var6, String var7, String var8) {
         this.value = var3;
         this.label = var4;
         this.item = var5;
         this.search = var6;
         this.keyword = var7;
         this.exclude = var8;
      }

      static barmyywqevseuzkmjfd.bkctflqpmnptkckehdv bcifyccxyqvmcodcekh(String var0) {
         String var1 = var0 == null ? "" : var0.trim().toLowerCase(Locale.ROOT).replace(' ', '_');

         for (barmyywqevseuzkmjfd.bkctflqpmnptkckehdv var5 : values()) {
            if (var5.value.equals(var1)) {
               return var5;
            }
         }

         return null;
      }

      static List<com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv> bfsrghqadruropqofdr() {
         ArrayList var0 = new ArrayList();

         for (barmyywqevseuzkmjfd.bkctflqpmnptkckehdv var4 : values()) {
            var0.add(
               new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv(
                  var4.value, var4.label, class_7923.field_41178.method_10221(var4.item).method_12832(), true
               )
            );
         }

         return var0;
      }
   }
}
