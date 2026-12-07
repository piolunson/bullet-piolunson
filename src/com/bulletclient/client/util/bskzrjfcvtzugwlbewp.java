package com.bulletclient.client.util;

public final class bskzrjfcvtzugwlbewp {
   private static final double bscvtuvkarlebqevyuw = Math.pow(Math.tan(Math.toRadians(1.4)), 2.0);

   private bskzrjfcvtzugwlbewp() {
   }

   public static double bvvjsfohvxmiundfxqx(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = var0 * var0 + var2 * var2 + var4 * var4;
      double var14 = var6 * var6 + var8 * var8 + var10 * var10;
      double var16 = var0 * var6 + var2 * var8 + var4 * var10;
      if (Double.isFinite(var12) && Double.isFinite(var14) && Double.isFinite(var16) && !(var12 < 0.25) && !(var14 < 0.99) && !(var16 <= 0.0)) {
         double var18 = Math.max(0.0, var12 * var14 / (var16 * var16) - 1.0);
         return var18 <= bscvtuvkarlebqevyuw ? var18 : Double.POSITIVE_INFINITY;
      } else {
         return Double.POSITIVE_INFINITY;
      }
   }
}
