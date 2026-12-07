package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bxespupezflugvkonkt {
   private bxespupezflugvkonkt() {
   }

   public static class_239 bkctflqpmnptkckehdv(class_310 var0, class_746 var1, double var2) {
      if (!(var0.field_1765 instanceof class_3966) && Double.isFinite(var2) && !(var2 <= 0.0)) {
         class_243 var4 = var1.method_33571();
         class_243 var5 = class_243.method_1030(var1.method_36455(), var1.method_36454()).method_1021(var2);
         class_243 var6 = var4.method_1019(var5);
         class_3965 var7 = var0.field_1687.method_17742(new class_3959(var4, var6, class_3960.field_17559, class_242.field_1348, var1));
         double var8 = var7.method_17783() == class_240.field_1332 ? Math.min(var2 * var2, var4.method_1025(var7.method_17784())) : var2 * var2;
         class_3966 var10 = null;

         for (class_1297 var12 : var0.field_1687
            .method_8333(var1, new class_238(var4, var6).method_1014(1.0), var0x -> !var0x.method_7325() && var0x.method_5863())) {
            double var13 = bvvjsfohvxmiundfxqx(var12.method_5829(), var4, var5);
            if (Double.isFinite(var13)) {
               class_243 var15 = var4.method_1019(var5.method_1021(var13));
               double var16 = var4.method_1025(var15);
               if (var16 < var8) {
                  var8 = var16;
                  var10 = new class_3966(var12, var15);
               }
            }
         }

         return (class_239)(var10 != null ? var10 : var0.field_1765);
      } else {
         return var0.field_1765;
      }
   }

   private static double bvvjsfohvxmiundfxqx(class_238 var0, class_243 var1, class_243 var2) {
      double var3 = 0.0;
      double var5 = 1.0;
      double[] var7 = new double[]{var1.field_1352, var1.field_1351, var1.field_1350};
      double[] var8 = new double[]{var2.field_1352, var2.field_1351, var2.field_1350};
      double[] var9 = new double[]{var0.field_1323, var0.field_1322, var0.field_1321};
      double[] var10 = new double[]{var0.field_1320, var0.field_1325, var0.field_1324};

      for (int var11 = 0; var11 < 3; var11++) {
         if (Math.abs(var8[var11]) < 1.0E-12) {
            if (var7[var11] < var9[var11] || var7[var11] > var10[var11]) {
               return Double.NaN;
            }
         } else {
            double var12 = (var9[var11] - var7[var11]) / var8[var11];
            double var14 = (var10[var11] - var7[var11]) / var8[var11];
            var3 = Math.max(var3, Math.min(var12, var14));
            var5 = Math.min(var5, Math.max(var12, var14));
            if (var3 > var5) {
               return Double.NaN;
            }
         }
      }

      return var3;
   }

   public static boolean bkctflqpmnptkckehdv(class_239 var0, class_746 var1) {
      return var0 instanceof class_3966 var3
         && var3.method_17782() instanceof class_1309 var2
         && var2 != var1
         && var2.method_5805()
         && !var2.method_7325()
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var2);
   }

   public static List<class_2338> bkctflqpmnptkckehdv(class_239 var0, class_746 var1, double var2) {
      if (bkctflqpmnptkckehdv(var0, var1) && Double.isFinite(var2) && !(var2 <= 0.0)) {
         class_238 var4 = ((class_3966)var0).method_17782().method_5829();
         int var5 = (int)Math.floor((var4.field_1323 + var4.field_1320) * 0.5);
         int var6 = (int)Math.floor((var4.field_1321 + var4.field_1324) * 0.5);
         int var7 = (int)Math.floor(var4.field_1322 + 0.05);
         ArrayList var8 = new ArrayList();

         for (int var9 = -2; var9 <= 2; var9++) {
            for (int var10 = -2; var10 <= 2; var10++) {
               double var11 = var5 + var9 + 0.5;
               double var13 = var6 + var10 + 0.5;
               double var15 = Math.max(0.0, Math.max(var4.field_1323 - var11, var11 - var4.field_1320));
               double var17 = Math.max(0.0, Math.max(var4.field_1321 - var13, var13 - var4.field_1324));
               if (!(var15 * var15 + var17 * var17 > 6.25)) {
                  for (int var22 : new int[]{0, -1, 1, -2}) {
                     class_2338 var23 = new class_2338(var5 + var9, var7 + var22, var6 + var10);
                     class_238 var24 = new class_238(
                        var23.method_10263() + 0.01,
                        var23.method_10264() + 0.0625,
                        var23.method_10260() + 0.01,
                        var23.method_10263() + 0.99,
                        var23.method_10264() + 0.7625,
                        var23.method_10260() + 0.99
                     );
                     if (!var24.method_1014(0.12).method_994(var4)
                        && !var1.method_5829().method_994(var24)
                        && var1.method_33571().method_1022(class_243.method_24955(var23)) <= var2) {
                        var8.add(var23);
                     }
                  }
               }
            }
         }

         var8.sort(
            Comparator.comparingDouble(var1x -> var1.method_73189().method_1025(class_243.method_24955(var1x)))
               .reversed()
               .thenComparingInt(class_2382::method_10263)
               .thenComparingInt(class_2382::method_10264)
               .thenComparingInt(class_2382::method_10260)
         );
         return List.copyOf(var8);
      } else {
         return List.of();
      }
   }

   public static List<class_2338> bpzotoruksazpirqayu(class_746 var0) {
      class_243 var1 = class_243.method_1030(0.0F, var0.method_36454());
      ArrayList var2 = new ArrayList();

      for (double var3 = 3.5; var3 >= 1.5; var3 -= 0.5) {
         class_243 var5 = var0.method_73189().method_1019(var1.method_1021(var3));

         for (int var6 = 0; var6 >= -2; var6--) {
            class_2338 var7 = class_2338.method_49637(var5.field_1352, var0.method_23318() + var6, var5.field_1350);
            if (!var2.contains(var7)) {
               var2.add(var7);
            }
         }
      }

      return List.copyOf(var2);
   }
}
