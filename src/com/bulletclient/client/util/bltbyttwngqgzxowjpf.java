package com.bulletclient.client.util;

import java.util.function.DoublePredicate;
import java.util.function.DoubleUnaryOperator;

public final class bltbyttwngqgzxowjpf {
   private static final int bxqqshcwdbpiwibxlrw = 12;
   private static final int bxrbcvyukntyxarvqjj = 6;
   private static final double bdlyalguksyyhxxcjsq = 1.0;

   private bltbyttwngqgzxowjpf() {
   }

   public static double bkctflqpmnptkckehdv(double var0, double var2, DoubleUnaryOperator var4, DoublePredicate var5) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && !(Math.abs(var2) > 90.0) && var4 != null && var5 != null && var5.test(var0)) {
         if (var2 == 0.0) {
            return var0;
         } else {
            double var6 = Math.signum(var2);
            double var8 = Math.abs(var2);
            double var10 = var8;
            double var12 = 0.0;
            double var14 = var0;

            for (int var16 = 0; var16 < 12; var16++) {
               double var17 = var8 * (12 - var16) / 12.0;
               double var19 = bkctflqpmnptkckehdv(var0, var6 * var17, var8, var6, var4);
               if (Double.isFinite(var19) && var5.test(var19)) {
                  if (var16 == 0) {
                     return var19;
                  }

                  var12 = var17;
                  var14 = var19;
                  break;
               }

               var10 = var17;
            }

            for (int var21 = 0; var21 < 6; var21++) {
               double var23 = (var12 + var10) * 0.5;
               double var24 = bkctflqpmnptkckehdv(var0, var6 * var23, var8, var6, var4);
               if (Double.isFinite(var24) && var5.test(var24)) {
                  var12 = var23;
                  var14 = var24;
               } else {
                  var10 = var23;
               }
            }

            double var22 = bkctflqpmnptkckehdv(var0, var6 * Math.max(0.0, var12 - 1.0), var8, var6, var4);
            return Double.isFinite(var22) && var5.test(var22) ? var22 : var14;
         }
      } else {
         return Double.NaN;
      }
   }

   private static double bkctflqpmnptkckehdv(double var0, double var2, double var4, double var6, DoubleUnaryOperator var8) {
      double var9 = var8.applyAsDouble(var0 + var2);
      double var11 = Math.IEEEremainder(var9 - var0, 360.0) * var6;
      return Double.isFinite(var9) && var11 >= -1.0E-5 && var11 <= var4 + 1.0E-5 ? var9 : Double.NaN;
   }
}
