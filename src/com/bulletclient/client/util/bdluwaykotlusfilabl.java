package com.bulletclient.client.util;

import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public final class bdluwaykotlusfilabl {
   private bdluwaykotlusfilabl() {
   }

   public static boolean btktsyzjpevueiiqpxe(double var0, double var2, double var4, double var6) {
      return Double.isFinite(var0) && var0 > 0.0 && var0 <= 64.0 && Double.isFinite(var2) && var2 > 0.0 && Double.isFinite(var4) && Double.isFinite(var6);
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, double var1, double var3, double var5, double var7, double var9, BiPredicate<Double, Double> var11) {
      if (!var0) {
         return false;
      } else {
         bqyxddazzmwxujpdztu.benumylyzzmtucdkghr var12 = new bqyxddazzmwxujpdztu().bkctflqpmnptkckehdv(var1, var3, var5, var7, 10.0, 10.0, var9, "Blatant");
         float var13 = (float)var12.yaw();
         float var14 = (float)var12.pitch();
         return Float.isFinite(var13) && Float.isFinite(var14) && var11.test((double)var13, (double)var14);
      }
   }

   public static <T> T bkctflqpmnptkckehdv(
      T var0,
      boolean var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      BiFunction<Double, Double, T> var20
   ) {
      if (!var1
         && btktsyzjpevueiiqpxe(var16, var18, var12, var14)
         && Double.isFinite(var2)
         && !(var2 < 0.0)
         && !(var2 > var16 * var16)
         && Double.isFinite(var4)
         && Double.isFinite(var6)
         && Double.isFinite(var8)
         && Double.isFinite(var10)) {
         double var21 = bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var8 - var12) / var18;
         double var23 = (var10 - var14) / var18;
         if (Double.isFinite(var21) && Double.isFinite(var23) && !(Math.abs(var21) > 9.0E15) && !(Math.abs(var23) > 9.0E15)) {
            long var25 = Math.round(var21);
            long var27 = Math.round(var23);
            double var29 = Double.POSITIVE_INFINITY;
            Object var31 = var0;

            for (int var32 = -2; var32 <= 2; var32++) {
               for (int var33 = -2; var33 <= 2; var33++) {
                  double var34 = var12 + (var25 + var32) * var18;
                  double var36 = var14 + (var27 + var33) * var18;
                  if (Double.isFinite(var34) && Double.isFinite(var36) && !(var36 < -90.0) && !(var36 > 90.0)) {
                     Object var38 = var20.apply(var34, var36);
                     if (var38 != null) {
                        double var39 = Math.hypot(bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var34 - var4), var36 - var6);
                        if (var39 < var29) {
                           var29 = var39;
                           var31 = var38;
                        }
                     }
                  }
               }
            }

            return (T)var31;
         } else {
            return (T)var0;
         }
      } else {
         return (T)var0;
      }
   }
}
