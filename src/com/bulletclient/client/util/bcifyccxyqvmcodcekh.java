package com.bulletclient.client.util;

import net.minecraft.class_238;
import net.minecraft.class_243;

public final class bcifyccxyqvmcodcekh {
   private bcifyccxyqvmcodcekh() {
   }

   public static class_243 bkctflqpmnptkckehdv(
      class_238 var0,
      class_243 var1,
      double var2,
      String var4,
      double var5,
      boolean var7,
      int var8,
      int var9,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20
   ) {
      class_243 var22 = var0.method_1005();
      double var23 = var22.field_1352;
      double var25 = var22.field_1351;
      double var27 = var22.field_1350;
      if ("Head".equals(var4)) {
         var25 = var2 - 0.08;
      } else if ("Body".equals(var4)) {
         var25 = var0.field_1322 + var0.method_17940() * 0.55;
      } else if ("Closest".equals(var4)) {
         double var29 = Double.POSITIVE_INFINITY;

         for (int var31 = 0; var31 < 9; var31++) {
            double var32 = var22.field_1352 + (var31 % 3 - 1) * var0.method_17939() * 0.35 * var5;
            double var34 = var22.field_1351 + (var31 / 3 - 1) * var0.method_17940() * 0.3 * var5;
            double[] var36 = bqvfnbleutdmpguxhqn(var1, new class_243(var32, var34, var22.field_1350));
            double var37 = Math.hypot(bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var36[0] - var10), var36[1] - var12);
            if (var37 < var29) {
               var29 = var37;
               var23 = var32;
               var25 = var34;
               var27 = var22.field_1350;
            }
         }
      }

      if (var7) {
         double var39 = var8 * 0.13 + var9;
         var23 += Math.sin(var39) * var0.method_17939() * 0.025;
         var25 += Math.cos(var39 * 0.7) * var0.method_17940() * 0.015;
      }

      class_243 var40 = new class_243(
         bvgzgwrclrwtmyyzdmz(var23, var0.field_1323 + 0.02, var0.field_1320 - 0.02),
         bvgzgwrclrwtmyyzdmz(var25, var0.field_1322 + 0.02, var0.field_1325 - 0.02),
         bvgzgwrclrwtmyyzdmz(var27, var0.field_1321 + 0.02, var0.field_1324 - 0.02)
      );
      return bkctflqpmnptkckehdv(var0, var1, var40, var14, var18, var20, var16);
   }

   private static class_243 bkctflqpmnptkckehdv(class_238 var0, class_243 var1, class_243 var2, double var3, double var5, double var7, double var9) {
      if (!bdluwaykotlusfilabl.btktsyzjpevueiiqpxe(var3, var9, var5, var7)) {
         return var2;
      } else {
         double[] var11 = bqvfnbleutdmpguxhqn(var1, var2);
         boolean var12 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
            benumylyzzmtucdkghr(var0, var1, var11[0], var11[1], var3) != null,
            var5,
            var7,
            var11[0],
            var11[1],
            var9,
            (var4, var5x) -> benumylyzzmtucdkghr(var0, var1, var4, var5x.doubleValue(), var3) != null
         );
         class_243 var13 = new class_243(
            bvgzgwrclrwtmyyzdmz(var1.field_1352, var0.field_1323, var0.field_1320),
            bvgzgwrclrwtmyyzdmz(var1.field_1351, var0.field_1322, var0.field_1325),
            bvgzgwrclrwtmyyzdmz(var1.field_1350, var0.field_1321, var0.field_1324)
         );
         double[] var14 = bqvfnbleutdmpguxhqn(var1, var13);
         return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
            var2,
            var12,
            var13.method_1025(var1),
            var11[0],
            var11[1],
            var14[0],
            var14[1],
            var5,
            var7,
            var3,
            var9,
            (var10, var11x) -> {
               double var12x = var10 + bduerghvnfxovuowvek(bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var10 - var5), var10, var9);
               double var14x = var11x + bduerghvnfxovuowvek(var11x - var7, var11x, var9);
               if (!(var14x < -90.0) && !(var14x > 90.0)) {
                  class_243 var16 = benumylyzzmtucdkghr(var0, var1, var12x, var14x, var3);
                  if (var16 == null) {
                     return null;
                  } else {
                     class_243 var17 = var1.method_1019(class_243.method_1030((float)var14x, (float)var12x).method_1021(var3));
                     class_243 var18 = var0.method_1006(var17) ? var17 : (class_243)var0.method_992(var17, var1).orElse(var16);
                     double var19 = (var1.method_1022(var16) + var1.method_1022(var18)) * 0.5;
                     double var21 = Math.toRadians(var12x);
                     double var23 = Math.toRadians(var14x);
                     class_243 var25 = new class_243(-Math.sin(var21) * Math.cos(var23), -Math.sin(var23), Math.cos(var21) * Math.cos(var23));
                     class_243 var26 = var1.method_1019(var25.method_1021(var19));
                     if (!var0.method_1006(var26)) {
                        return null;
                     } else {
                        double[] var27 = bqvfnbleutdmpguxhqn(var1, var26);
                        return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
                              benumylyzzmtucdkghr(var0, var1, var27[0], var27[1], var3) != null,
                              var5,
                              var7,
                              var27[0],
                              var27[1],
                              var9,
                              (var4x, var5x) -> benumylyzzmtucdkghr(var0, var1, var4x, var5x.doubleValue(), var3) != null
                           )
                           ? var26
                           : null;
                     }
                  }
               } else {
                  return null;
               }
            }
         );
      }
   }

   private static class_243 benumylyzzmtucdkghr(class_238 var0, class_243 var1, double var2, double var4, double var6) {
      return var0.method_1006(var1)
         ? var1
         : (class_243)var0.method_992(var1, var1.method_1019(class_243.method_1030((float)var4, (float)var2).method_1021(var6))).orElse(null);
   }

   private static double bduerghvnfxovuowvek(double var0, double var2, double var4) {
      double var6 = Math.min(var4 * 0.01, Math.max(var4 * 0.001, Math.ulp((float)var2) * 16.0F));
      return Math.signum(var0) * Math.min(Math.abs(var0), var6);
   }

   public static double[] bqvfnbleutdmpguxhqn(class_243 var0, class_243 var1) {
      class_243 var2 = var1.method_1020(var0);
      return new double[]{
         Math.toDegrees(Math.atan2(var2.field_1350, var2.field_1352)) - 90.0,
         -Math.toDegrees(Math.atan2(var2.field_1351, Math.hypot(var2.field_1352, var2.field_1350)))
      };
   }

   private static double bvgzgwrclrwtmyyzdmz(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }
}
