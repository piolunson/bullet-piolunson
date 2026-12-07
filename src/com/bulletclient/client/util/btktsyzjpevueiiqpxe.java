package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.function.Predicate;

public final class btktsyzjpevueiiqpxe {
   private btktsyzjpevueiiqpxe() {
   }

   public static btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var0, btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm var1, Predicate<btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw> var2
   ) {
      if (benumylyzzmtucdkghr(var0, var1) && var2 != null) {
         btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var3 = bkctflqpmnptkckehdv(var0, var1.mode, var1.multipoint, var1.lead);
         btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var4 = bduerghvnfxovuowvek(var1.yaw, var1.pitch);
         btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var5 = bkctflqpmnptkckehdv(var3, var1.eye, var4, var1.range);
         btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var6 = bkctflqpmnptkckehdv(var5, var1, var4);
         if (var6 != null && var2.test(var5)) {
            return var6;
         } else if (var3.minX == var3.maxX && var3.minY == var3.maxY && var3.minZ == var3.maxZ) {
            return null;
         } else {
            btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var7 = null;
            boolean var8 = var6 != null;
            btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var9 = var3.center();
            HashSet var10 = new HashSet();
            var10.add(var5);

            for (int var11 = 0; var11 < 78; var11++) {
               btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var12 = var11 == 0
                  ? var9
                  : (
                     var11 <= 6
                        ? bkctflqpmnptkckehdv(var3, var9, var11 - 1)
                        : (
                           var11 <= 14
                              ? bkctflqpmnptkckehdv(var3, var11 - 7)
                              : (
                                 var11 <= 26
                                    ? bkctflqpmnptkckehdv(var3, var1, var4, var11 - 15, 0)
                                    : (
                                       var11 <= 38
                                          ? bkctflqpmnptkckehdv(var3, var1, var4, var11 - 27, 1)
                                          : (
                                             var11 <= 62
                                                ? bkctflqpmnptkckehdv(var3, var1, var4, (var11 - 39) / 2, 2 + (var11 - 39) % 2)
                                                : (
                                                   var11 <= 68
                                                      ? bkctflqpmnptkckehdv(var3, var1, var4, var11 - 63)
                                                      : bkctflqpmnptkckehdv(var3, var1, var11 - 69)
                                                )
                                          )
                                    )
                              )
                        )
                  );
               if (var12 != null && var10.add(var12)) {
                  btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var13 = bkctflqpmnptkckehdv(var12, var1, var4);
                  if (var13 != null) {
                     var8 = true;
                  }

                  if (var13 != null && (var7 == null || !(var13.angle >= var7.angle - 1.0E-9)) && var2.test(var12)) {
                     var7 = var13;
                  }
               }
            }

            if (var7 == null && var1.splitFov && !var8) {
               for (btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var15 : bkctflqpmnptkckehdv(var3, var1)) {
                  if (var10.add(var15)) {
                     btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var16 = bkctflqpmnptkckehdv(var15, var1, var4);
                     if (var16 != null && var2.test(var15)) {
                        return var16;
                     }
                  }
               }

               return null;
            } else {
               return var7;
            }
         }
      } else {
         return null;
      }
   }

   public static btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw bduerghvnfxovuowvek(double var0, double var2) {
      double var4 = Math.toRadians(var0);
      double var6 = Math.toRadians(var2);
      double var8 = Math.cos(var6);
      return new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(-Math.sin(var4) * var8, -Math.sin(var6), Math.cos(var4) * var8);
   }

   private static btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var0, btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm var1, btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var2
   ) {
      btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var3 = var0.subtract(var1.eye);
      double var4 = Math.sqrt(var3.lengthSquared());
      if (Double.isFinite(var4) && !(var4 < 1.0E-8) && !(var4 > var1.range + 1.0E-9)) {
         double var6 = Math.toDegrees(Math.atan2(-var3.x, var3.z));
         double var8 = -Math.toDegrees(Math.atan2(var3.y, Math.hypot(var3.x, var3.z)));
         double var10 = bdyoawrbljahdmcyqqi.btaykxshdwqketntxcm(var6 - var1.yaw);
         double var12 = var8 - var1.pitch;
         double var14 = Math.toDegrees(Math.acos(bssjifcbliuubueddkh(var2.dot(var3) / var4, -1.0, 1.0)));
         boolean var16 = var1.splitFov
            ? Math.abs(var10) <= var1.horizontalFov * 0.5 + 1.0E-8 && Math.abs(var12) <= var1.verticalFov * 0.5 + 1.0E-8
            : var14 <= var1.horizontalFov * 0.5 + 1.0E-8;
         return var16 ? new btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var0, var10, var12, var14, var4) : null;
      } else {
         return null;
      }
   }

   private static btktsyzjpevueiiqpxe.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var0, btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx var1, double var2, btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var4
   ) {
      double var5 = Math.min(0.015, (var0.maxX - var0.minX) * 0.05);
      double var7 = Math.min(0.015, (var0.maxY - var0.minY) * 0.05);
      double var9 = Math.min(0.015, (var0.maxZ - var0.minZ) * 0.05);
      double var11 = var1 == btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx.HEAD ? 0.8 : (var1 == btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx.BODY ? 0.35 : 0.0);
      double var13 = var1 == btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx.HEAD ? 0.96 : (var1 == btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx.BODY ? 0.75 : 1.0);
      double var15 = var0.maxY - var0.minY;
      btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var17 = new btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(
         var0.minX + var5, var0.minY + var15 * var11 + var7, var0.minZ + var9, var0.maxX - var5, var0.minY + var15 * var13 - var7, var0.maxZ - var9
      );
      btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var18 = var17.clamp(var17.center().add(var4));
      double var19 = bssjifcbliuubueddkh(var2 * 0.01, 0.0, 1.0);
      double var21 = (var17.maxX - var17.minX) * var19 * 0.5;
      double var23 = (var17.maxY - var17.minY) * var19 * 0.5;
      double var25 = (var17.maxZ - var17.minZ) * var19 * 0.5;
      return new btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(
         Math.max(var17.minX, var18.x - var21),
         Math.max(var17.minY, var18.y - var23),
         Math.max(var17.minZ, var18.z - var25),
         Math.min(var17.maxX, var18.x + var21),
         Math.min(var17.maxY, var18.y + var23),
         Math.min(var17.maxZ, var18.z + var25)
      );
   }

   private static btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var0, btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var1, int var2
   ) {
      return switch (var2) {
         case 0 -> new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var0.minX, var1.y, var1.z);
         case 1 -> new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var0.maxX, var1.y, var1.z);
         case 2 -> new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var1.x, var0.minY, var1.z);
         case 3 -> new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var1.x, var0.maxY, var1.z);
         case 4 -> new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var1.x, var1.y, var0.minZ);
         default -> new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var1.x, var1.y, var0.maxZ);
      };
   }

   private static btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var0, int var1) {
      return new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(
         (var1 & 1) == 0 ? var0.minX : var0.maxX, (var1 & 2) == 0 ? var0.minY : var0.maxY, (var1 & 4) == 0 ? var0.minZ : var0.maxZ
      );
   }

   private static btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var0,
      btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm var1,
      btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var2,
      int var3,
      int var4
   ) {
      int var5 = var3 % 3;
      int var6 = var3 / 3;
      int var7 = (var5 + 1) % 3;
      int var8 = (var5 + 2) % 3;
      double[] var9 = new double[]{var0.minX, var0.minY, var0.minZ};
      double[] var10 = new double[]{var0.maxX, var0.maxY, var0.maxZ};
      double[] var11 = new double[]{var1.eye.x, var1.eye.y, var1.eye.z};
      double[] var12 = new double[]{var2.x, var2.y, var2.z};
      double[] var13 = new double[3];
      var13[var7] = ((var6 & 1) == 0 ? var9[var7] : var10[var7]) - var11[var7];
      var13[var8] = ((var6 & 2) == 0 ? var9[var8] : var10[var8]) - var11[var8];
      double var14 = var13[var7] * var13[var7] + var13[var8] * var13[var8];
      double var16 = var13[var7] * var12[var7] + var13[var8] * var12[var8];
      double var18;
      if (var4 == 0) {
         var18 = (var9[var5] + var10[var5]) * 0.5 - var11[var5];
      } else if (var4 == 1) {
         if (var16 <= 1.0E-12) {
            return null;
         }

         var18 = var12[var5] * var14 / var16;
      } else {
         double var20 = var1.range * var1.range - var14;
         if (var20 < 0.0) {
            return null;
         }

         var18 = Math.sqrt(var20) * (var4 == 2 ? -1.0 : 1.0);
      }

      var13[var5] = bssjifcbliuubueddkh(var18, var9[var5] - var11[var5], var10[var5] - var11[var5]);
      return new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var13[0] + var11[0], var13[1] + var11[1], var13[2] + var11[2]);
   }

   private static btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var0, btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm var1, btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var2, int var3
   ) {
      int var4 = var3 / 2;
      int var5 = (var4 + 1) % 3;
      int var6 = (var4 + 2) % 3;
      double[] var7 = new double[]{var0.minX, var0.minY, var0.minZ};
      double[] var8 = new double[]{var0.maxX, var0.maxY, var0.maxZ};
      double[] var9 = new double[]{var1.eye.x, var1.eye.y, var1.eye.z};
      double[] var10 = new double[]{var2.x, var2.y, var2.z};
      double[] var11 = new double[3];
      var11[var4] = (var3 % 2 == 0 ? var7[var4] : var8[var4]) - var9[var4];
      double var12 = var1.range * var1.range - var11[var4] * var11[var4];
      if (var12 < 0.0) {
         return null;
      } else {
         double var14 = Math.hypot(var10[var5], var10[var6]);
         double var16 = var14 == 0.0 ? 0.0 : Math.sqrt(var12) / var14;
         var11[var5] = var10[var5] * var16;
         var11[var6] = var10[var6] * var16;
         return var0.clamp(new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var11[0] + var9[0], var11[1] + var9[1], var11[2] + var9[2]));
      }
   }

   private static btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var0, btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm var1, int var2
   ) {
      if (var1.splitFov && var2 < 9) {
         double var3 = var1.yaw + (var2 % 3 - 1) * var1.horizontalFov * 0.5;
         double var5 = bssjifcbliuubueddkh(var1.pitch + (var2 / 3 - 1) * var1.verticalFov * 0.5, -90.0, 90.0);
         return bkctflqpmnptkckehdv(var0, var1.eye, bduerghvnfxovuowvek(var3, var5), var1.range);
      } else {
         return null;
      }
   }

   private static List<btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw> bkctflqpmnptkckehdv(
      btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var0, btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm var1
   ) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      var3.add(var1.yaw);
      var3.add(var1.yaw - var1.horizontalFov * 0.5);
      var3.add(var1.yaw + var1.horizontalFov * 0.5);
      double var4 = var0.minX - var1.eye.x;
      double var6 = var0.maxX - var1.eye.x;
      double var8 = var0.minZ - var1.eye.z;
      double var10 = var0.maxZ - var1.eye.z;

      for (double var15 : new double[]{var4, var6}) {
         for (double var20 : new double[]{var8, var10}) {
            var3.add(Math.toDegrees(Math.atan2(-var15, var20)));
         }
      }

      var3.add(Math.toDegrees(Math.atan2(-bssjifcbliuubueddkh(0.0, var4, var6), bssjifcbliuubueddkh(0.0, var8, var10))));
      double var45 = var0.minY - var1.eye.y;
      double var46 = var0.maxY - var1.eye.y;
      double var16 = bssjifcbliuubueddkh(0.0, var45, var46);
      double var47 = var1.range * var1.range - var16 * var16;
      if (var47 >= 0.0) {
         for (double var23 : new double[]{var4, var6}) {
            double var25 = var47 - var23 * var23;
            if (var25 >= 0.0) {
               for (double var30 : new double[]{-Math.sqrt(var25), Math.sqrt(var25)}) {
                  if (var30 >= var8 && var30 <= var10) {
                     var3.add(Math.toDegrees(Math.atan2(-var23, var30)));
                  }
               }
            }
         }

         for (double var54 : new double[]{var8, var10}) {
            double var56 = var47 - var54 * var54;
            if (var56 >= 0.0) {
               for (double var62 : new double[]{-Math.sqrt(var56), Math.sqrt(var56)}) {
                  if (var62 >= var4 && var62 <= var6) {
                     var3.add(Math.toDegrees(Math.atan2(-var62, var54)));
                  }
               }
            }
         }
      }

      for (double var52 : var3) {
         if (!(Math.abs(bdyoawrbljahdmcyqqi.btaykxshdwqketntxcm(var52 - var1.yaw)) > var1.horizontalFov * 0.5 + 1.0E-8)) {
            btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var55 = bduerghvnfxovuowvek(var52, 0.0);
            double var24 = 0.0;
            double var26 = var1.range;
            double[] var59 = new double[]{var4, var8};
            double[] var61 = new double[]{var6, var10};
            double[] var63 = new double[]{var55.x, var55.z};
            boolean var31 = true;

            for (int var32 = 0; var32 < 2; var32++) {
               if (Math.abs(var63[var32]) < 1.0E-12) {
                  if (var59[var32] > 0.0 || var61[var32] < 0.0) {
                     var31 = false;
                     break;
                  }
               } else {
                  double var33 = var59[var32] / var63[var32];
                  double var35 = var61[var32] / var63[var32];
                  var24 = Math.max(var24, Math.min(var33, var35));
                  var26 = Math.min(var26, Math.max(var33, var35));
               }
            }

            if (var31 && !(var26 < var24)) {
               btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var64 = new btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var24, var45, 0.0, var26, var46, 0.0);

               for (double var36 : new double[]{
                  var1.pitch,
                  bssjifcbliuubueddkh(var1.pitch - var1.verticalFov * 0.5, -90.0, 90.0),
                  bssjifcbliuubueddkh(var1.pitch + var1.verticalFov * 0.5, -90.0, 90.0)
               }) {
                  double var38 = Math.toRadians(var36);
                  btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var40 = bkctflqpmnptkckehdv(
                     var64,
                     new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(0.0, 0.0, 0.0),
                     new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(Math.cos(var38), -Math.sin(var38), 0.0),
                     var1.range
                  );
                  var2.add(bkctflqpmnptkckehdv(var1.eye, var55, var40.x, var40.y));
               }

               for (double var73 : new double[]{var24, var26}) {
                  for (double var41 : new double[]{var45, var46}) {
                     var2.add(bkctflqpmnptkckehdv(var1.eye, var55, var73, var41));
                  }

                  double var76 = var1.range * var1.range - var73 * var73;
                  if (var76 >= 0.0) {
                     for (double var43 : new double[]{-Math.sqrt(var76), Math.sqrt(var76)}) {
                        if (var43 >= var45 && var43 <= var46) {
                           var2.add(bkctflqpmnptkckehdv(var1.eye, var55, var73, var43));
                        }
                     }
                  }
               }

               for (double var74 : new double[]{var45, var46}) {
                  double var77 = var1.range * var1.range - var74 * var74;
                  if (var77 >= 0.0) {
                     double var80 = Math.sqrt(var77);
                     if (var80 >= var24 && var80 <= var26) {
                        var2.add(bkctflqpmnptkckehdv(var1.eye, var55, var80, var74));
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   private static btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var0, btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var1, double var2, double var4
   ) {
      return new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var0.x + var1.x * var2, var0.y + var4, var0.z + var1.z * var2);
   }

   static btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var0, btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var1, btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var2, double var3
   ) {
      double[] var5 = new double[]{var1.x, var1.y, var1.z};
      double[] var6 = new double[]{var2.x, var2.y, var2.z};
      double[] var7 = new double[]{var0.minX, var0.minY, var0.minZ};
      double[] var8 = new double[]{var0.maxX, var0.maxY, var0.maxZ};
      double[] var9 = new double[8];
      var9[0] = 0.0;
      var9[1] = var3;
      int var10 = 2;

      for (int var11 = 0; var11 < 3; var11++) {
         if (!(Math.abs(var6[var11]) < 1.0E-12)) {
            for (double var15 : new double[]{var7[var11], var8[var11]}) {
               double var17 = (var15 - var5[var11]) / var6[var11];
               if (var17 > 0.0 && var17 < var3) {
                  var9[var10++] = var17;
               }
            }
         }
      }

      Arrays.sort(var9, 0, var10);
      double var31 = 0.0;
      double var32 = Double.POSITIVE_INFINITY;

      for (int var33 = 0; var33 < var10 - 1; var33++) {
         double var16 = var9[var33];
         double var18 = var9[var33 + 1];
         double var20 = (var16 + var18) * 0.5;
         double var22 = 0.0;
         double var24 = 0.0;

         for (int var26 = 0; var26 < 3; var26++) {
            double var27 = var5[var26] + var6[var26] * var20;
            double var29 = var27 < var7[var26] ? var7[var26] : (var27 > var8[var26] ? var8[var26] : var27);
            if (var27 != var29) {
               var22 += var6[var26] * var6[var26];
               var24 += var6[var26] * (var5[var26] - var29);
            }
         }

         double var34 = var22 == 0.0 ? (var16 == 0.0 ? Math.min(var18, 1.0E-5) : var16) : bssjifcbliuubueddkh(-var24 / var22, var16, var18);
         btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var28 = var1.add(var2.scale(var34));
         double var35 = var0.clamp(var28).subtract(var28).lengthSquared();
         if (var35 < var32 - 1.0E-16) {
            var32 = var35;
            var31 = var34;
         }
      }

      return var0.clamp(var1.add(var2.scale(var31)));
   }

   private static boolean benumylyzzmtucdkghr(btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var0, btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm var1) {
      if (var0 != null && var1 != null && var1.eye != null && var1.lead != null && var1.mode != null) {
         double[] var2 = new double[]{
            var0.minX,
            var0.minY,
            var0.minZ,
            var0.maxX,
            var0.maxY,
            var0.maxZ,
            var1.eye.x,
            var1.eye.y,
            var1.eye.z,
            var1.yaw,
            var1.pitch,
            var1.range,
            var1.horizontalFov,
            var1.verticalFov,
            var1.multipoint,
            var1.lead.x,
            var1.lead.y,
            var1.lead.z
         };

         for (double var6 : var2) {
            if (!Double.isFinite(var6)) {
               return false;
            }
         }

         return var0.maxX > var0.minX
            && var0.maxY > var0.minY
            && var0.maxZ > var0.minZ
            && var1.range > 0.0
            && var1.horizontalFov > 0.0
            && var1.horizontalFov <= 360.0
            && var1.verticalFov > 0.0
            && var1.verticalFov <= 180.0
            && Math.abs(var1.pitch) <= 90.0;
      } else {
         return false;
      }
   }

   private static double bssjifcbliuubueddkh(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var0, var4));
   }

   public record benumylyzzmtucdkghr(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
      public btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw center() {
         return new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw((this.minX + this.maxX) * 0.5, (this.minY + this.maxY) * 0.5, (this.minZ + this.maxZ) * 0.5);
      }

      public btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw clamp(btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var1) {
         return new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(
            btktsyzjpevueiiqpxe.bssjifcbliuubueddkh(var1.x, this.minX, this.maxX),
            btktsyzjpevueiiqpxe.bssjifcbliuubueddkh(var1.y, this.minY, this.maxY),
            btktsyzjpevueiiqpxe.bssjifcbliuubueddkh(var1.z, this.minZ, this.maxZ)
         );
      }
   }

   public record bfxqezogxjgsojjjzvw(double x, double y, double z) {
      public btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw add(btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var1) {
         return new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(this.x + var1.x, this.y + var1.y, this.z + var1.z);
      }

      public btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw subtract(btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var1) {
         return new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(this.x - var1.x, this.y - var1.y, this.z - var1.z);
      }

      public btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw scale(double var1) {
         return new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(this.x * var1, this.y * var1, this.z * var1);
      }

      public double dot(btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var1) {
         return this.x * var1.x + this.y * var1.y + this.z * var1.z;
      }

      public double lengthSquared() {
         return this.dot(this);
      }
   }

   public record bkctflqpmnptkckehdv(btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw point, double yawError, double pitchError, double angle, double distance) {
   }

   public record bsxubcxqdnuuobulofm(
      btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw eye,
      double yaw,
      double pitch,
      double range,
      boolean splitFov,
      double horizontalFov,
      double verticalFov,
      btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx mode,
      double multipoint,
      btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw lead
   ) {
   }

   public static enum bvvjsfohvxmiundfxqx {
      BODY,
      HEAD,
      CLOSEST;
   }
}
