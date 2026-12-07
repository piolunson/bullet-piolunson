package com.bulletclient.client.util.cart;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiPredicate;
import net.minecraft.class_1268;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class btktsyzjpevueiiqpxe {
   private btktsyzjpevueiiqpxe() {
   }

   public static btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_638 var0, class_746 var1, class_243 var2, Set<class_2338> var3, boolean var4, BiPredicate<class_2338, class_2680> var5
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, null);
   }

   public static btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_638 var0,
      class_746 var1,
      class_243 var2,
      Set<class_2338> var3,
      boolean var4,
      BiPredicate<class_2338, class_2680> var5,
      BiPredicate<class_2338, class_3965> var6
   ) {
      if (var0 != null && var1 != null && var1.method_73183() == var0 && bhxqotgssmnhsolyerz.bsnsgoscledcgljnroo(var2)) {
         List var7 = bkctflqpmnptkckehdv(var1.method_24515(), var2.method_1020(var1.method_73189()), var4);
         var7.removeIf(var3x -> var3.contains(var3x) || !var0.method_22340(var3x) || new class_238(var3x).method_994(var1.method_5829()));
         class_1799 var8 = benumylyzzmtucdkghr(var0, var1);
         if (!var8.method_7960() && var8.method_7909() instanceof class_1747 var9) {
            class_2248 var22 = var9.method_7711();
            double var11 = 0.0;

            for (class_2338 var14 : var7) {
               class_2680 var15 = var0.method_8320(var14);
               if (!var15.method_45474() && benumylyzzmtucdkghr(var0, var14, var15)) {
                  var11 = Math.max(var11, bkctflqpmnptkckehdv(var0, var1, var2, var14, var15));
               }
            }

            btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var23 = null;

            for (class_2338 var25 : var7) {
               if (var0.method_8320(var25).method_45474() && var5.test(var25, var22.method_9564())) {
                  class_3965 var16 = bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(var0, var1, var25, var22);
                  if (var16 != null && !var3.contains(var16.method_17777()) && (var6 == null || var6.test(var25, var16))) {
                     class_1268 var17 = class_1799.method_31577(var1.method_6079(), var8) ? class_1268.field_5810 : class_1268.field_5808;
                     class_1750 var18 = var9.method_16356(new class_1750(var1, var17, var8, var16));
                     if (var18 != null && var18.method_7716() && var18.method_8037().equals(var25)) {
                        class_2680 var19 = var22.method_9605(var18);
                        if (var19 != null
                           && var19.method_26184(var0, var25)
                           && (var6 == null || var19 == var22.method_9564() || var5.test(var25, var19))
                           && var0.method_8628(var19, var25, class_3726.method_16194())) {
                           double var20 = bkctflqpmnptkckehdv(var0, var1, var2, var25, var19);
                           if (var20 > var11 && (var23 == null || var20 > var23.score())) {
                              var23 = new btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var25, var8.method_7909(), var16, var20);
                           }
                        }
                     }
                  }
               }
            }

            return var23;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_243 var0, class_243 var1, class_243 var2) {
      double var3 = var1.field_1352 - var0.field_1352;
      double var5 = var1.field_1350 - var0.field_1350;
      double var7 = var2.field_1352 - var0.field_1352;
      double var9 = var2.field_1350 - var0.field_1350;
      double var11 = var7 * var3 + var9 * var5;
      double var13 = Math.abs(var7 * var5 - var9 * var3);
      return var11 > 0.0 && var11 < var3 * var3 + var5 * var5 && var13 <= 0.5 * (Math.abs(var3) + Math.abs(var5));
   }

   static List<class_2338> bkctflqpmnptkckehdv(class_2338 var0, class_243 var1, boolean var2) {
      LinkedHashSet var3 = new LinkedHashSet();
      class_2350[] var4 = var1.method_37268() < 1.0E-5
         ? new class_2350[]{class_2350.field_11043, class_2350.field_11035, class_2350.field_11039, class_2350.field_11034}
         : new class_2350[]{
            Math.abs(var1.field_1352) > Math.abs(var1.field_1350)
               ? (var1.field_1352 > 0.0 ? class_2350.field_11034 : class_2350.field_11039)
               : (var1.field_1350 > 0.0 ? class_2350.field_11035 : class_2350.field_11043)
         };

      for (class_2350 var8 : var4) {
         for (int var9 = 1; var9 <= 3; var9++) {
            class_2338 var10 = var0.method_10079(var8, var9);
            var3.add(var10.method_10084());
            var3.add(var10);
         }
      }

      int var11 = (int)Math.signum(var1.field_1352);
      int var12 = (int)Math.signum(var1.field_1350);
      if (var2 && var11 != 0 && var12 != 0) {
         for (int var13 = 1; var13 <= 3; var13++) {
            class_2338 var14 = var0.method_10069(var13 * var11, 0, var13 * var12);
            var3.add(var14.method_10084());
            var3.add(var14);
         }
      }

      return new ArrayList(var3);
   }

   private static class_1799 benumylyzzmtucdkghr(class_638 var0, class_746 var1) {
      class_1799 var2 = class_1799.field_8037;
      float var3 = -1.0F;
      ArrayList var4 = new ArrayList();
      var4.add(var1.method_6079());
      var4.add(var1.method_6047());

      for (int var5 = 0; var5 < 9; var5++) {
         var4.add(var1.method_31548().method_5438(var5));
      }

      for (class_1799 var6 : var4) {
         if (!var6.method_7960()
            && var6.method_7909() instanceof class_1747 var7
            && benumylyzzmtucdkghr(var0, var1.method_24515(), var7.method_7711().method_9564())) {
            float var10 = var7.method_7711().method_9520();
            if (var10 > var3) {
               var2 = var6;
               var3 = var10;
            }
         }
      }

      return var2;
   }

   private static boolean benumylyzzmtucdkghr(class_638 var0, class_2338 var1, class_2680 var2) {
      return !var2.method_27852(class_2246.field_10375) && var2.method_26204().method_9520() > 0.0F && !var2.method_26220(var0, var1).method_1110();
   }

   static double bkctflqpmnptkckehdv(class_638 var0, class_746 var1, class_243 var2, class_2338 var3, class_2680 var4) {
      class_265 var5 = var4.method_26220(var0, var3);
      if (var5.method_1110()) {
         return 0.0;
      } else {
         class_238 var6 = var1.method_5829();
         double var7 = 1.0 / ((var6.field_1320 - var6.field_1323) * 2.0 + 1.0);
         double var9 = 1.0 / ((var6.field_1325 - var6.field_1322) * 2.0 + 1.0);
         double var11 = 1.0 / ((var6.field_1324 - var6.field_1321) * 2.0 + 1.0);
         if (!(var7 <= 0.0) && !(var9 <= 0.0) && !(var11 <= 0.0)) {
            double var13 = (1.0 - Math.floor(1.0 / var7) * var7) / 2.0;
            double var15 = (1.0 - Math.floor(1.0 / var11) * var11) / 2.0;
            int var17 = 0;
            int var18 = 0;

            for (double var19 = 0.0; var19 <= 1.0; var19 += var7) {
               for (double var21 = 0.0; var21 <= 1.0; var21 += var9) {
                  for (double var23 = 0.0; var23 <= 1.0; var23 += var11) {
                     class_243 var25 = new class_243(
                        var6.field_1323 + var19 * (var6.field_1320 - var6.field_1323) + var13,
                        var6.field_1322 + var21 * (var6.field_1325 - var6.field_1322),
                        var6.field_1321 + var23 * (var6.field_1324 - var6.field_1321) + var15
                     );
                     if (var5.method_1092(var25, var2, var3) == null) {
                        var17++;
                     }

                     var18++;
                  }
               }
            }

            return var18 == 0 ? 0.0 : Math.max(0.0, 1.0 - (double)var17 / var18 - class_243.method_24953(var3).method_1025(var1.method_33571()) * 0.001);
         } else {
            return 0.0;
         }
      }
   }

   public record bkctflqpmnptkckehdv(class_2338 cell, class_1792 item, class_3965 hit, double score) {
      public bkctflqpmnptkckehdv(class_2338 cell, class_1792 item, class_3965 hit, double score) {
         cell = cell.method_10062();
         this.cell = cell;
         this.item = item;
         this.hit = hit;
         this.score = score;
      }
   }
}
