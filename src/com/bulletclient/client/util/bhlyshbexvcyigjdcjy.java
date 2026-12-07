package com.bulletclient.client.util;

import java.util.Arrays;
import net.minecraft.class_238;
import net.minecraft.class_243;

public final class bhlyshbexvcyigjdcjy {
   private bhlyshbexvcyigjdcjy() {
   }

   public static bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      class_238 var0, class_243 var1, double var2, int var4, int var5, double var6, double var8, double var10, double var12, double var14, double var16
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var4, var5, var6, var8, var10, var12, var14, var16, false);
   }

   public static bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(
      class_238 var0, class_243 var1, double var2, int var4, int var5, double var6, double var8, double var10, double var12, double var14, double var16
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var4, var5, var6, var8, var10, var12, var14, var16, true);
   }

   public static bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(class_238 var0, class_243 var1, double var2, double var4, double var6, double var8) {
      if (var0 != null
         && var1 != null
         && bdgfbgsckizzhdrrhrw.bdratrbhkavtflktchi(var2)
         && Double.isFinite(var1.field_1352)
         && Double.isFinite(var1.field_1351)
         && Double.isFinite(var1.field_1350)
         && bnilqlqzshukplkmrwt.brtrqdjaojhkiehriqq(var0.field_1323, var0.field_1322, var0.field_1321, var0.field_1320, var0.field_1325, var0.field_1324)
         && bdluwaykotlusfilabl.btktsyzjpevueiiqpxe(var2, var4, var6, var8)
         && benumylyzzmtucdkghr(true, var6, var8, var6, var8)) {
         class_243 var10 = new class_243(
            bvgzgwrclrwtmyyzdmz(var1.field_1352, var0.field_1323, var0.field_1320),
            bvgzgwrclrwtmyyzdmz(var1.field_1351, var0.field_1322, var0.field_1325),
            bvgzgwrclrwtmyyzdmz(var1.field_1350, var0.field_1321, var0.field_1324)
         );
         double[] var11 = var0.method_1006(var1) ? new double[]{var6, var8} : bcifyccxyqvmcodcekh.bqvfnbleutdmpguxhqn(var1, var10);
         return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
            null,
            false,
            var10.method_1025(var1),
            var11[0],
            var11[1],
            var11[0],
            var11[1],
            var6,
            var8,
            var2,
            var4,
            (var10x, var11x) -> bkctflqpmnptkckehdv(var0, var1, var2, var4, var6, var8, var6, var8, var10x, var11x, true, true)
         );
      } else {
         return null;
      }
   }

   public static class_243 btktsyzjpevueiiqpxe(class_243 var0, class_243 var1) {
      if (var0 != null
         && var1 != null
         && Double.isFinite(var0.field_1352)
         && Double.isFinite(var0.field_1351)
         && Double.isFinite(var0.field_1350)
         && Double.isFinite(var1.field_1352)
         && Double.isFinite(var1.field_1351)
         && Double.isFinite(var1.field_1350)
         && !(var1.field_1351 >= 0.0)) {
         double var2 = var1.method_1027();
         if (Double.isFinite(var2) && !(var2 <= 1.0E-8) && !(var2 > 64.0)) {
            class_243 var4 = var0.method_1019(var1);
            return Double.isFinite(var4.field_1352) && Double.isFinite(var4.field_1351) && Double.isFinite(var4.field_1350) ? var4 : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      class_238 var0, class_243 var1, double var2, double var4, double var6, double var8, double var10, double var12, double var14
   ) {
      bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw var16 = bkctflqpmnptkckehdv(bxhvplmueeyximfgwwl.bdyoawrbljahdmcyqqi(var0), var1, var2, var4, var6, var8);
      if (var16 != null && bmwraxgyuiwnbsjnghv.btktsyzjpevueiiqpxe(var10, var12, var16.yaw(), var16.pitch(), var14)) {
         return var16;
      } else {
         var16 = bkctflqpmnptkckehdv(var0, var1, var2, var4, var6, var8);
         return var16 != null && bmwraxgyuiwnbsjnghv.btktsyzjpevueiiqpxe(var10, var12, var16.yaw(), var16.pitch(), var14) ? var16 : null;
      }
   }

   public static bhlyshbexvcyigjdcjy.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      class_238 var0,
      class_238 var1,
      class_243 var2,
      double var3,
      int var5,
      int var6,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21
   ) {
      if (bkctflqpmnptkckehdv(var0, var2, var7, var19, var21, var15, var17)
         && var1 != null
         && !(var1.field_1323 < var0.field_1323)
         && !(var1.field_1322 < var0.field_1322)
         && !(var1.field_1321 < var0.field_1321)
         && !(var1.field_1320 > var0.field_1320)
         && !(var1.field_1325 > var0.field_1325)
         && !(var1.field_1324 > var0.field_1324)) {
         bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw var23 = bkctflqpmnptkckehdv(var1, var2, var3, var5, var6, var7, var9, var11, var13, var15, var17, true);
         if (var23 == null) {
            return null;
         } else {
            double var24 = bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var11 - var15);
            double var26 = var24 + bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var23.yaw() - var11);
            double var28 = Math.max(Math.abs(var24), Math.abs(bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var26)));
            if (Math.min(var24, var26) <= -180.0 || Math.max(var24, var26) >= 180.0) {
               var28 = 180.0;
            }

            double var30 = Math.max(Math.abs(var13 - var17), Math.abs(var23.pitch() - var17));
            double var32 = 2.0F * Math.max(Math.max(Math.ulp((float)var11), Math.ulp((float)var13)), Math.max(Math.ulp(var23.yaw()), Math.ulp(var23.pitch())));
            double var34 = Math.max(12.0, Math.hypot(var28, var30)) + var32;
            return Double.isFinite(var34) ? new bhlyshbexvcyigjdcjy.benumylyzzmtucdkghr(var23.yaw(), var23.pitch(), var34) : null;
         }
      } else {
         return null;
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_238 var0, class_243 var1, double var2, double var4, double var6, double var8, double var10) {
      if (var0 != null
         && var1 != null
         && bdgfbgsckizzhdrrhrw.bdratrbhkavtflktchi(var2)
         && Double.isFinite(var1.field_1352)
         && Double.isFinite(var1.field_1351)
         && Double.isFinite(var1.field_1350)
         && Float.isFinite((float)var8)
         && Float.isFinite((float)var10)
         && !(var10 < -90.0)
         && !(var10 > 90.0)) {
         bnilqlqzshukplkmrwt.bkctflqpmnptkckehdv var12 = bnilqlqzshukplkmrwt.bfxqezogxjgsojjjzvw(
            var4, var6, var0.field_1323, var0.field_1322, var0.field_1321, var0.field_1320, var0.field_1325, var0.field_1324
         );
         return var12 != null
            && bfxqezogxjgsojjjzvw(new class_238(var12.minX(), var12.minY(), var12.minZ(), var12.maxX(), var12.maxY(), var12.maxZ()), var1, var2, var8, var10);
      } else {
         return false;
      }
   }

   private static bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      class_238 var0,
      class_243 var1,
      double var2,
      int var4,
      int var5,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      boolean var18
   ) {
      if (var0 != null
         && var1 != null
         && bdgfbgsckizzhdrrhrw.bdratrbhkavtflktchi(var6)
         && Double.isFinite(var1.field_1352)
         && Double.isFinite(var1.field_1351)
         && Double.isFinite(var1.field_1350)
         && Double.isFinite(var2)
         && bnilqlqzshukplkmrwt.brtrqdjaojhkiehriqq(var0.field_1323, var0.field_1322, var0.field_1321, var0.field_1320, var0.field_1325, var0.field_1324)
         && bdluwaykotlusfilabl.btktsyzjpevueiiqpxe(var6, var8, var10, var12)
         && benumylyzzmtucdkghr(var18, var14, var16, var10, var12)) {
         class_243 var19 = var1.method_1019(class_243.method_1030((float)var16, (float)var14).method_1021(Math.min(var6, var1.method_1022(var0.method_1005()))));
         class_243 var20 = new class_243(
            bqvdvpmbaqjnapcphxm(var19.field_1352, var0.field_1323, var0.field_1320),
            bqvdvpmbaqjnapcphxm(var19.field_1351, var0.field_1322, var0.field_1325),
            bqvdvpmbaqjnapcphxm(var19.field_1350, var0.field_1321, var0.field_1324)
         );
         double[] var21 = bcifyccxyqvmcodcekh.bqvfnbleutdmpguxhqn(var1, var20);
         bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw var22 = bkctflqpmnptkckehdv(
            var0, var1, var6, var8, var10, var12, var14, var16, var21[0], var21[1], false, var18
         );
         class_243 var23 = new class_243(
            bvgzgwrclrwtmyyzdmz(var1.field_1352, var0.field_1323, var0.field_1320),
            bvgzgwrclrwtmyyzdmz(var1.field_1351, var0.field_1322, var0.field_1325),
            bvgzgwrclrwtmyyzdmz(var1.field_1350, var0.field_1321, var0.field_1324)
         );
         double[] var24 = bcifyccxyqvmcodcekh.bqvfnbleutdmpguxhqn(var1, var23);
         boolean var25 = var22 == null && bfxqezogxjgsojjjzvw(var0, var1, var6, var21[0], var21[1]);
         bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw var26 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
            var22,
            var22 != null,
            var23.method_1025(var1),
            var21[0],
            var21[1],
            var25 ? var21[0] : var24[0],
            var25 ? var21[1] : var24[1],
            var10,
            var12,
            var6,
            var8,
            (var15, var16x) -> bkctflqpmnptkckehdv(var0, var1, var6, var8, var10, var12, var14, var16, var15, var16x, true, var18)
         );
         return var26 != null ? var26 : bkctflqpmnptkckehdv(var0, var1, var6, var8, var10, var12, var14, var16, var23.method_1025(var1), var18);
      } else {
         return null;
      }
   }

   private static bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      class_238 var0, class_243 var1, double var2, double var4, double var6, double var8, double var10, double var12, double var14, boolean var16
   ) {
      if (Double.isFinite(var14) && !(var14 > var2 * var2)) {
         double[] var17 = new double[]{var0.field_1323 - var1.field_1352, var0.field_1322 - var1.field_1351, var0.field_1321 - var1.field_1350};
         double[] var18 = new double[]{var0.field_1320 - var1.field_1352, var0.field_1325 - var1.field_1351, var0.field_1324 - var1.field_1350};
         class_243 var19 = class_243.method_1030((float)var12, (float)var10);
         double[] var20 = new double[]{var19.field_1352, var19.field_1351, var19.field_1350};
         bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw var21 = null;

         for (int var22 = 0; var22 < 3; var22++) {
            int var23 = (var22 + 1) % 3;
            int var24 = (var22 + 2) % 3;

            for (int var25 = 0; var25 < 4; var25++) {
               double[] var26 = new double[3];
               var26[var22] = var17[var22];
               var26[var23] = (var25 & 1) == 0 ? var17[var23] : var18[var23];
               var26[var24] = (var25 & 2) == 0 ? var17[var24] : var18[var24];
               double var27 = var18[var22] - var17[var22];
               double var29 = var27 * var27;
               if (var29 > 0.0) {
                  double var31 = var26[0] * var26[0] + var26[1] * var26[1] + var26[2] * var26[2];
                  double var33 = var26[var22] * var27;
                  double var35 = var33 * var33 - var29 * (var31 - var2 * var2);
                  if (!(var35 < 0.0)) {
                     double var37 = Math.sqrt(var35);
                     double var39 = Math.max(0.0, (-var33 - var37) / var29);
                     double var41 = Math.min(1.0, (-var33 + var37) / var29);
                     if (!(var39 > var41)) {
                        double var43 = var20[0] * var26[0] + var20[1] * var26[1] + var20[2] * var26[2];
                        double var45 = var20[var22] * var27;
                        double var47 = var45 * var33 - var43 * var29;
                        double var49 = var47 == 0.0 ? var39 : (var43 * var33 - var45 * var31) / var47;
                        double[] var51 = new double[]{var39, var41, Double.isFinite(var49) ? bvgzgwrclrwtmyyzdmz(var49, var39, var41) : var39};

                        for (double var55 : var51) {
                           class_243 var57 = new class_243(var26[0], var26[1], var26[2]);
                           var57 = var57.method_1031(var22 == 0 ? var55 * var27 : 0.0, var22 == 1 ? var55 * var27 : 0.0, var22 == 2 ? var55 * var27 : 0.0);
                           var21 = bkctflqpmnptkckehdv(
                              bkctflqpmnptkckehdv(var0, var1, var57, var2, var4, var6, var8, var10, var12, var14, var16), var21, var10, var12
                           );
                        }

                        class_243 var70 = new class_243(var26[0], var26[1], var26[2]);
                        class_243 var71 = new class_243(var22 == 0 ? var27 : 0.0, var22 == 1 ? var27 : 0.0, var22 == 2 ? var27 : 0.0);
                        class_243 var72 = bkctflqpmnptkckehdv(var2x -> var70.method_1019(var71.method_1021(var2x)), var39, var41, var1, var10, var12);
                        var21 = bkctflqpmnptkckehdv(
                           bkctflqpmnptkckehdv(var0, var1, var72, var2, var4, var6, var8, var10, var12, var14, var16), var21, var10, var12
                        );
                     }
                  }
               }
            }

            double var58 = Math.hypot(var20[var23], var20[var24]);

            for (int var59 = 0; var59 < 2; var59++) {
               if (var58 > 0.0) {
                  double var28 = var59 == 0 ? var17[var22] : var18[var22];
                  double var30 = var2 * var2 - var28 * var28;
                  if (!(var30 < 0.0)) {
                     double var32 = Math.sqrt(var30);
                     double[] var34 = new double[3];
                     var34[var22] = var28;
                     var34[var23] = var32 * var20[var23] / var58;
                     var34[var24] = var32 * var20[var24] / var58;
                     if (!(var34[var23] < var17[var23]) && !(var34[var23] > var18[var23]) && !(var34[var24] < var17[var24]) && !(var34[var24] > var18[var24])) {
                        var21 = bkctflqpmnptkckehdv(
                           bkctflqpmnptkckehdv(var0, var1, new class_243(var34[0], var34[1], var34[2]), var2, var4, var6, var8, var10, var12, var14, var16),
                           var21,
                           var10,
                           var12
                        );
                     }
                  }
               }
            }

            for (int var60 = 0; var60 < 2; var60++) {
               double var61 = var60 == 0 ? var17[var22] : var18[var22];
               double var62 = var2 * var2 - var61 * var61;
               if (var62 > 0.0) {
                  double var63 = Math.sqrt(var62);
                  double[] var64 = new double[10];
                  var64[0] = 0.0;
                  var64[1] = Math.PI * 2;
                  int var65 = bkctflqpmnptkckehdv(var64, 2, var17[var23] / var63, true);
                  var65 = bkctflqpmnptkckehdv(var64, var65, var18[var23] / var63, true);
                  var65 = bkctflqpmnptkckehdv(var64, var65, var17[var24] / var63, false);
                  var65 = bkctflqpmnptkckehdv(var64, var65, var18[var24] / var63, false);
                  Arrays.sort(var64, 0, var65);
                  int var36 = var22;

                  for (int var69 = 1; var69 < var65; var69++) {
                     double var38 = var64[var69 - 1];
                     double var40 = var64[var69];
                     if (var40 > var38) {
                        double var42 = (var38 + var40) * 0.5;
                        double var44 = var63 * Math.cos(var42);
                        double var46 = var63 * Math.sin(var42);
                        if (!(var44 < var17[var23]) && !(var44 > var18[var23]) && !(var46 < var17[var24]) && !(var46 > var18[var24])) {
                           class_243 var48 = bkctflqpmnptkckehdv(var5 -> bvvjsfohvxmiundfxqx(var36, var61, var63, var5), var38, var40, var1, var10, var12);
                           var21 = bkctflqpmnptkckehdv(
                              bkctflqpmnptkckehdv(var0, var1, var48, var2, var4, var6, var8, var10, var12, var14, var16), var21, var10, var12
                           );
                        }
                     }
                  }
               }
            }
         }

         return var21;
      } else {
         return null;
      }
   }

   private static class_243 bkctflqpmnptkckehdv(
      bhlyshbexvcyigjdcjy.bkctflqpmnptkckehdv var0, double var1, double var3, class_243 var5, double var6, double var8
   ) {
      int var10 = 0;
      double var11 = Double.POSITIVE_INFINITY;
      double var13 = var1;

      for (int var15 = 0; var15 <= 8; var15++) {
         double var16 = var1 + (var3 - var1) * var15 / 8.0;
         double var18 = bkctflqpmnptkckehdv(var0.at(var16), var5, var6, var8);
         if (var18 < var11) {
            var11 = var18;
            var13 = var16;
            var10 = var15;
         }
      }

      double var24 = var1 + (var3 - var1) * Math.max(0, var10 - 1) / 8.0;
      double var17 = var1 + (var3 - var1) * Math.min(8, var10 + 1) / 8.0;

      for (int var19 = 0; var19 < 16; var19++) {
         double var20 = var24 + (var17 - var24) / 3.0;
         double var22 = var17 - (var17 - var24) / 3.0;
         if (bkctflqpmnptkckehdv(var0.at(var20), var5, var6, var8) <= bkctflqpmnptkckehdv(var0.at(var22), var5, var6, var8)) {
            var17 = var22;
         } else {
            var24 = var20;
         }
      }

      double var25 = (var24 + var17) * 0.5;
      return var0.at(bkctflqpmnptkckehdv(var0.at(var25), var5, var6, var8) < var11 ? var25 : var13);
   }

   private static double bkctflqpmnptkckehdv(class_243 var0, class_243 var1, double var2, double var4) {
      double[] var6 = bcifyccxyqvmcodcekh.bqvfnbleutdmpguxhqn(var1, var1.method_1019(var0));
      double var7 = var0.field_1352 == 0.0 && var0.field_1350 == 0.0 ? var2 : var6[0];
      return Math.hypot(bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var7 - var2), var6[1] - var4);
   }

   private static int bkctflqpmnptkckehdv(double[] var0, int var1, double var2, boolean var4) {
      if (Double.isFinite(var2) && !(var2 < -1.0) && !(var2 > 1.0)) {
         double var5 = var4 ? Math.acos(var2) : Math.asin(var2);
         double var7 = Math.PI * 2;
         var0[var1++] = var5 < 0.0 ? var5 + var7 : var5;
         double var9 = var4 ? var7 - var5 : Math.PI - var5;
         var0[var1++] = var9 < 0.0 ? var9 + var7 : var9;
         return var1;
      } else {
         return var1;
      }
   }

   private static class_243 bvvjsfohvxmiundfxqx(int var0, double var1, double var3, double var5) {
      double var7 = var3 * Math.cos(var5);
      double var9 = var3 * Math.sin(var5);
      return var0 == 0 ? new class_243(var1, var7, var9) : (var0 == 1 ? new class_243(var9, var1, var7) : new class_243(var7, var9, var1));
   }

   private static bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      class_238 var0,
      class_243 var1,
      class_243 var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      boolean var17
   ) {
      double[] var18 = bcifyccxyqvmcodcekh.bqvfnbleutdmpguxhqn(var1, var1.method_1019(var2));
      if (var2.field_1352 == 0.0 && var2.field_1350 == 0.0) {
         var18[0] = var11;
      }

      return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         null,
         false,
         var15,
         var11,
         var13,
         var18[0],
         var18[1],
         var7,
         var9,
         var3,
         var5,
         (var15x, var16) -> bkctflqpmnptkckehdv(var0, var1, var3, var5, var7, var9, var11, var13, var15x, var16, true, var17)
      );
   }

   private static bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw var0, bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw var1, double var2, double var4
   ) {
      if (var0 == null) {
         return var1;
      } else if (var1 == null) {
         return var0;
      } else {
         double var6 = Math.hypot(bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var0.yaw() - var2), var0.pitch() - var4);
         double var8 = Math.hypot(bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var1.yaw() - var2), var1.pitch() - var4);
         return var6 < var8 ? var0 : var1;
      }
   }

   private static bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      class_238 var0,
      class_243 var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      boolean var18,
      boolean var19
   ) {
      float var20 = (float)(var6 + bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var14 - var6));
      float var21 = (float)var16;
      if (var18) {
         float var22 = bvvjsfohvxmiundfxqx(var20, bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var14 - var6));
         float var23 = Math.max(-90.0F, Math.min(90.0F, bvvjsfohvxmiundfxqx(var21, var16 - var8)));
         if (benumylyzzmtucdkghr(var19, var10, var12, var22, var23)) {
            var20 = var22;
            var21 = var23;
         }
      }

      return benumylyzzmtucdkghr(var19, var10, var12, var20, var21)
            && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
               bfxqezogxjgsojjjzvw(var0, var1, var2, var20, var21),
               var6,
               var8,
               var20,
               var21,
               var4,
               (var4x, var5) -> bfxqezogxjgsojjjzvw(var0, var1, var2, var4x.doubleValue(), var5.doubleValue())
            )
         ? new bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw(var20, var21)
         : null;
   }

   private static boolean benumylyzzmtucdkghr(boolean var0, double var1, double var3, double var5, double var7) {
      return var0
         ? Double.isFinite(var5) && Double.isFinite(var7) && var7 >= -90.0 && var7 <= 90.0
         : bdgfbgsckizzhdrrhrw.bxncoqjatpdqxpxgouc(var1, var3, var5, var7);
   }

   private static boolean bfxqezogxjgsojjjzvw(class_238 var0, class_243 var1, double var2, double var4, double var6) {
      return var0.method_1006(var1) || var0.method_992(var1, var1.method_1019(class_243.method_1030((float)var6, (float)var4).method_1021(var2))).isPresent();
   }

   private static float bvvjsfohvxmiundfxqx(float var0, double var1) {
      return var1 > 0.0 ? Math.nextUp(var0) : (var1 < 0.0 ? Math.nextDown(var0) : var0);
   }

   private static double bqvdvpmbaqjnapcphxm(double var0, double var2, double var4) {
      double var6 = Math.min(0.02, (var4 - var2) * 0.1);
      return bvgzgwrclrwtmyyzdmz(var0, var2 + var6, var4 - var6);
   }

   private static double bvgzgwrclrwtmyyzdmz(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   public record benumylyzzmtucdkghr(float yaw, float pitch, double correctionLimit) {
   }

   public record bfxqezogxjgsojjjzvw(float yaw, float pitch) {
   }

   private interface bkctflqpmnptkckehdv {
      class_243 at(double var1);
   }
}
