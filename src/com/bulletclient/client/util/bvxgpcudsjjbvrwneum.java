package com.bulletclient.client.util;

import java.util.function.Predicate;

public final class bvxgpcudsjjbvrwneum {
   private static final double bbgzbqsnuagscupndbc = 1.0E-12;

   private bvxgpcudsjjbvrwneum() {
   }

   public static boolean bkctflqpmnptkckehdv(double[] var0, double[] var1, double[] var2) {
      for (int var3 = 0; var3 < 3; var3++) {
         if (!(var0[var3] >= var1[var3]) || !(var0[var3] <= var2[var3])) {
            return false;
         }
      }

      return true;
   }

   public static double[] bkctflqpmnptkckehdv(double[] var0, double[] var1, double[] var2, double var3) {
      boolean var5 = bkctflqpmnptkckehdv(var0, var1, var2);
      double[] var6 = new double[3];

      for (int var7 = 0; var7 < 3; var7++) {
         double var8 = (var1[var7] + var2[var7]) * 0.5;
         double var10 = var1[var7] + var3;
         double var12 = var2[var7] - var3;
         var6[var7] = !var5 && !(var10 > var12) ? Math.max(var10, Math.min(var12, var0[var7])) : var8;
      }

      return var6;
   }

   public static double[][] benumylyzzmtucdkghr(double[] var0, double[] var1, double[] var2, double var3) {
      double[][] var5 = new double[28][];
      var5[0] = bkctflqpmnptkckehdv(var0, var1, var2, var3);
      double[][] var6 = new double[3][3];

      for (int var7 = 0; var7 < 3; var7++) {
         double var8 = (var1[var7] + var2[var7]) * 0.5;
         var6[var7] = new double[]{var8, Math.min(var8, var1[var7] + var3), Math.max(var8, var2[var7] - var3)};
      }

      int var23 = 1;

      for (double var11 : var6[0]) {
         for (double var16 : var6[1]) {
            for (double var21 : var6[2]) {
               var5[var23++] = new double[]{var11, var16, var21};
            }
         }
      }

      return var5;
   }

   public static bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      double[] var0, double[] var1, double[] var2, float var3, double var4, double var6, Predicate<bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv> var8
   ) {
      if (Float.isFinite(var3) && Double.isFinite(var4) && Double.isFinite(var6) && !(var6 < 0.0)) {
         double var9 = Math.max(0.0, var4);
         double[] var11 = new double[3];
         double[] var12 = new double[3];

         for (int var13 = 0; var13 < 3; var13++) {
            if (!Double.isFinite(var0[var13]) || !Double.isFinite(var1[var13]) || !Double.isFinite(var2[var13]) || var1[var13] > var2[var13]) {
               return null;
            }

            double var14 = (var1[var13] + var2[var13]) * 0.5;
            var11[var13] = Math.min(var14, var1[var13] + var9);
            var12[var13] = Math.max(var14, var2[var13] - var9);
         }

         double[] var32 = new bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv(var3, 0.0F).direction();
         double var33 = 0.0;
         double var16 = Double.POSITIVE_INFINITY;

         for (int var21 : new int[]{0, 2}) {
            double var22 = var32[var21];
            if (Math.abs(var22) < 1.0E-12) {
               if (var0[var21] < var11[var21] || var0[var21] > var12[var21]) {
                  return null;
               }
            } else {
               double var24 = (var11[var21] - var0[var21]) / var22;
               double var26 = (var12[var21] - var0[var21]) / var22;
               var33 = Math.max(var33, Math.min(var24, var26));
               var16 = Math.min(var16, Math.max(var24, var26));
               if (!(var33 <= var16)) {
                  return null;
               }
            }
         }

         double[] var34 = new double[]{var33, (var33 + var16) * 0.5, var16};
         double[] var35 = new double[]{Math.max(var11[1], Math.min(var12[1], var0[1])), (var11[1] + var12[1]) * 0.5, var11[1], var12[1]};

         for (double var23 : var34) {
            for (double var28 : var35) {
               float var30 = (float)(-Math.toDegrees(Math.atan2(var28 - var0[1], var23)));
               bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv var31 = new bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv(var3, var30);
               if (bkctflqpmnptkckehdv(var0, var31.direction(), var1, var2, var6) && var8.test(var31)) {
                  return var31;
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static boolean bkctflqpmnptkckehdv(double[] var0, double[] var1, double[] var2, double[] var3, double var4) {
      if (bkctflqpmnptkckehdv(var0, var2, var3)) {
         return true;
      } else {
         double var6 = Math.sqrt(var1[0] * var1[0] + var1[1] * var1[1] + var1[2] * var1[2]);
         if (var6 > 1.0E-12 && var4 >= 0.0) {
            double var8 = 0.0;
            double var10 = var4;

            for (int var12 = 0; var12 < 3; var12++) {
               double var13 = var1[var12] / var6;
               if (Math.abs(var13) < 1.0E-12) {
                  if (!(var0[var12] >= var2[var12]) || !(var0[var12] <= var3[var12])) {
                     return false;
                  }
               } else {
                  double var15 = (var2[var12] - var0[var12]) / var13;
                  double var17 = (var3[var12] - var0[var12]) / var13;
                  var8 = Math.max(var8, Math.min(var15, var17));
                  var10 = Math.min(var10, Math.max(var15, var17));
                  if (!(var8 <= var10)) {
                     return false;
                  }
               }
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public record bkctflqpmnptkckehdv(float yaw, float pitch) {
      public double[] direction() {
         double var1 = Math.toRadians(this.yaw);
         double var3 = Math.toRadians(this.pitch);
         double var5 = Math.cos(var3);
         return new double[]{-Math.sin(var1) * var5, -Math.sin(var3), Math.cos(var1) * var5};
      }
   }
}
