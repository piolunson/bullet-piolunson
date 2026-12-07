package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1890;
import net.minecraft.class_2960;
import net.minecraft.class_6880;
import net.minecraft.class_7923;
import net.minecraft.class_9304;

@Environment(EnvType.CLIENT)
record bxncoqjatpdqxpxgouc(
   class_1792 item,
   String id,
   String search,
   String displayName,
   long minPrice,
   List<bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv> enchants,
   boolean restock,
   int orderAmount,
   boolean beatTopOrder,
   long fixedPrice,
   long bidIncrement,
   long maxPrice,
   Predicate<class_1799> filter
) {
   bxncoqjatpdqxpxgouc(
      class_1792 var1,
      String var2,
      String var3,
      String var4,
      long var5,
      List<bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv> var7,
      boolean var8,
      int var9,
      boolean var10,
      long var11,
      long var13,
      long var15
   ) {
      this(var1, var2, var3, var4, var5, var7, var8, var9, var10, var11, var13, var15, null);
   }

   static class_1792 resolveItem(String var0) {
      String var2 = var0 == null ? "" : var0.trim().toLowerCase(Locale.ROOT).replace(' ', '_');
      if (var2.isEmpty()) {
         return null;
      } else {
         if (!var2.contains(":")) {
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

   static String searchText(class_1792 var0) {
      return class_7923.field_41178.method_10221(var0).method_12832().replace('_', ' ');
   }

   static List<bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv> parseEnchants(String var0) {
      ArrayList var1 = new ArrayList();
      if (var0 == null) {
         return var1;
      } else {
         for (String var5 : var0.split("[,;]")) {
            String var9 = var5.trim();
            if (!var9.isEmpty()) {
               int var10 = 1;
               int var11 = var9.lastIndexOf(32);
               int var8;
               if (var11 > 0 && (var8 = parseLevel(var9.substring(var11 + 1).trim())) > 0) {
                  var10 = var8;
                  var9 = var9.substring(0, var11).trim();
               }

               String var6;
               if (!(var6 = bduerghvnfxovuowvek.bszckwcugsbsuzhekpq(var9)).isEmpty()) {
                  var1.add(new bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv(var6, var9, var10));
               }
            }
         }

         return var1;
      }
   }

   private static int parseLevel(String var0) {
      try {
         int var1 = Integer.parseInt(var0);
         return var1 >= 1 && var1 <= 10 ? var1 : 0;
      } catch (NumberFormatException var2) {
         return bduerghvnfxovuowvek.boqdqcsleionnxvtguc(var0);
      }
   }

   boolean matches(class_1799 var1) {
      if (!var1.method_7960() && var1.method_31574(this.item)) {
         if (this.filter != null) {
            return this.filter.test(var1);
         } else if (this.enchants.isEmpty()) {
            return true;
         } else {
            class_9304 var2 = class_1890.method_57532(var1);

            for (bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv var4 : this.enchants) {
               if (levelOf(var2, var4.key()) < var4.level()) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   static boolean enchantsMatch(class_1799 var0, List<bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv> var1, boolean var2) {
      class_9304 var3 = class_1890.method_57532(var0);
      if (var2 && var3.method_57541() != var1.size()) {
         return false;
      } else {
         for (bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv var5 : var1) {
            int var6 = levelOf(var3, var5.key());
            if (var2 ? var6 != var5.level() : var6 < var5.level()) {
               return false;
            }
         }

         return true;
      }
   }

   private static int levelOf(class_9304 var0, String var1) {
      for (Entry var3 : var0.method_57539()) {
         String var4 = (String)((class_6880)var3.getKey()).method_40230().map(var0x -> var0x.method_29177().method_12832()).orElse("");
         if (bduerghvnfxovuowvek.bszckwcugsbsuzhekpq(var4).equals(var1)) {
            return var3.getIntValue();
         }
      }

      return 0;
   }

   boolean nameMatches(String var1, boolean var2) {
      String var3 = bduerghvnfxovuowvek.bszckwcugsbsuzhekpq(var1);
      String var4 = bduerghvnfxovuowvek.bszckwcugsbsuzhekpq(class_7923.field_41178.method_10221(this.item).method_12832());
      String var5 = bduerghvnfxovuowvek.bszckwcugsbsuzhekpq(this.displayName);
      return !var3.equals(var4) && !var3.equals(var5) ? var2 && (var3.endsWith(var4) || !var5.isEmpty() && var3.endsWith(var5)) : true;
   }

   String describe() {
      StringBuilder var1 = new StringBuilder(this.displayName);
      if (!this.enchants.isEmpty()) {
         ArrayList var2 = new ArrayList();

         for (bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv var4 : this.enchants) {
            var2.add(var4.label());
         }

         var1.append(" (").append(String.join(", ", var2)).append(')');
      }

      return var1.toString();
   }

   @Environment(EnvType.CLIENT)
   record bkctflqpmnptkckehdv(String key, String name, int level) {
      String label() {
         return this.name + (this.level > 1 ? " " + this.level : "");
      }
   }
}
