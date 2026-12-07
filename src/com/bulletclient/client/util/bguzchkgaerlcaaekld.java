package com.bulletclient.client.util;

public final class bguzchkgaerlcaaekld {
   private bguzchkgaerlcaaekld() {
   }

   public static bguzchkgaerlcaaekld.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      double var0, double var2, double var4, double var6, float var8, double var9, double var11, double var13, boolean var15
   ) {
      if (!Double.isFinite(var0 + var2 + var4 + var6 + var9 + var11 + var13)) {
         return new bguzchkgaerlcaaekld.bkctflqpmnptkckehdv(0, 0);
      } else {
         if (var4 * var4 + var6 * var6 < 9.0E-6) {
            var4 = 0.0;
            var6 = 0.0;
         }

         double var16 = Math.toRadians(var8);
         double var18 = Math.sin(var16);
         double var20 = Math.cos(var16);
         double var22 = Math.max(0.01, 1.0 - Math.max(0.0, Math.min(0.999, var11)));
         int var24 = 0;
         int var25 = 0;
         double var26 = Double.POSITIVE_INFINITY;

         for (int var28 = -1; var28 <= 1; var28++) {
            for (int var29 = -1; var29 <= 1; var29++) {
               double var30 = Math.hypot(var28, var29);
               double var32 = var30 == 0.0 ? 0.0 : Math.min(1.0, 0.98 * Math.max(0.0, var13) * var30);
               double var34 = var30 == 0.0 ? 0.0 : var28 / var30 * var32;
               double var36 = var30 == 0.0 ? 0.0 : var29 / var30 * var32;
               double var38 = var4 + (var34 * var20 - var36 * var18) * var9;
               double var40 = var6 + (var36 * var20 + var34 * var18) * var9;
               if (!var15 || !(var4 * var4 + var6 * var6 > 0.0) || !(var38 * var4 + var40 * var6 < -1.0E-9)) {
                  double var42 = var15 ? var38 : var0 - var38 / var22;
                  double var44 = var15 ? var40 : var2 - var40 / var22;
                  double var46 = var42 * var42 + var44 * var44 + (var30 == 0.0 ? 0.0 : 1.0E-9);
                  if (var46 < var26) {
                     var26 = var46;
                     var24 = var28;
                     var25 = var29;
                  }
               }
            }
         }

         if (!var15 && var24 == 0 && var25 == 0 && var4 * var4 + var6 * var6 < 9.0E-6 && var0 * var0 + var2 * var2 > 2.5E-5) {
            var26 = Double.POSITIVE_INFINITY;

            for (int var49 = -1; var49 <= 1; var49++) {
               for (int var50 = -1; var50 <= 1; var50++) {
                  if (var49 != 0 || var50 != 0) {
                     double var51 = Math.hypot(var49, var50);
                     double var52 = Math.min(1.0, 0.98 * Math.max(0.0, var13) * var51);
                     double var53 = (var49 * var20 - var50 * var18) / var51 * var52 * var9;
                     double var54 = (var50 * var20 + var49 * var18) / var51 * var52 * var9;
                     if (!(var53 * var0 + var54 * var2 <= 0.0)) {
                        double var55 = (var0 - var53) * (var0 - var53) + (var2 - var54) * (var2 - var54);
                        if (var55 < var26) {
                           var26 = var55;
                           var24 = var49;
                           var25 = var50;
                        }
                     }
                  }
               }
            }
         }

         return new bguzchkgaerlcaaekld.bkctflqpmnptkckehdv(var24, var25);
      }
   }

   public record bkctflqpmnptkckehdv(int strafe, int forward) {
   }
}
