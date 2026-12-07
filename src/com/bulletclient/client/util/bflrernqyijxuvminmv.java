package com.bulletclient.client.util;

import java.util.function.DoubleUnaryOperator;

public final class bflrernqyijxuvminmv {
   public static final double bjyhwajhzgmiofaleqa = 2.0;

   private bflrernqyijxuvminmv() {
   }

   public static bflrernqyijxuvminmv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bcvjlemkkbiiycfguep.bkctflqpmnptkckehdv var0, double var1, double var3, double var5, boolean var7
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var3, var5, var7, 2, 1.5);
   }

   public static bflrernqyijxuvminmv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bcvjlemkkbiiycfguep.bkctflqpmnptkckehdv var0, double var1, double var3, double var5, boolean var7, int var8, double var9
   ) {
      return Double.isFinite(var9) && !(var9 < 1.5) ? bkctflqpmnptkckehdv(var0, var1, var3, var5, var7, var8, var9, false) : null;
   }

   public static bflrernqyijxuvminmv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bcvjlemkkbiiycfguep.bkctflqpmnptkckehdv var0, double var1, double var3, boolean var5
   ) {
      return var0 != null && var0.target() != null && !(var0.feetY() <= var0.target().minY() + 0.05)
         ? bkctflqpmnptkckehdv(var0, var1, 0.0, var3, var5, 2, 0.0, true)
         : null;
   }

   public static bflrernqyijxuvminmv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bcvjlemkkbiiycfguep.bkctflqpmnptkckehdv var0, DoubleUnaryOperator var1, double var2, boolean var4
   ) {
      return var1 != null && var0 != null && var0.target() != null && !(var0.feetY() <= var0.target().minY() + 0.05)
         ? bkctflqpmnptkckehdv(var0, Double.NaN, 0.0, var2, var4, 2, 0.0, true, var1)
         : null;
   }

   public static bflrernqyijxuvminmv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bcvjlemkkbiiycfguep.bkctflqpmnptkckehdv var0, DoubleUnaryOperator var1, double var2, boolean var4, int var5
   ) {
      if (var0 != null
         && var0.eye() != null
         && var0.motion() != null
         && var0.target() != null
         && var0.targetMotion() != null
         && var0.eye().finite()
         && var0.motion().finite()
         && var0.targetMotion().finite()
         && var0.target().valid()
         && Double.isFinite(var0.feetY())
         && Double.isFinite(var0.leadTicks())
         && !(var0.leadTicks() < 3.0)
         && !(var0.leadTicks() > 10.0)
         && (!var4 || bcvjlemkkbiiycfguep.bjvqnojiszkxaonlyjy(var0.sampleAgeNanos()))
         && Double.isFinite(var2)
         && !(var2 <= 0.0)
         && !(var2 > 1.0)
         && !(var0.motion().y() >= -0.02)
         && !(var0.feetY() <= var0.target().minY() + 0.05)
         && var1 != null
         && var5 >= 2
         && var5 <= 8) {
         int var6 = bkctflqpmnptkckehdv(var0, var2, var4, var5);
         return bkctflqpmnptkckehdv(var0, Double.NaN, 0.0, var2, var4, var5, 0.0, true, var1, var6);
      } else {
         return null;
      }
   }

   private static int bkctflqpmnptkckehdv(bcvjlemkkbiiycfguep.bkctflqpmnptkckehdv var0, double var1, boolean var3, int var4) {
      double var5 = Math.max(0.0, var0.eye().y() - var0.target().maxY());
      double var7 = Math.max(0.0, (var3 ? var0.targetMotion().y() : 0.0) - var0.motion().y());
      double var9 = var1 * 0.5;
      double var11 = (Math.sqrt(var7 * var7 + 2.0 * var9 * var5) - var7) / var9;
      int var13 = Double.isFinite(var11) ? (int)Math.clamp(Math.ceil(var11) + var4, 3.0, 24.0) : 24;
      return Math.max((int)var0.leadTicks(), var13);
   }

   private static bflrernqyijxuvminmv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bcvjlemkkbiiycfguep.bkctflqpmnptkckehdv var0, double var1, double var3, double var5, boolean var7, int var8, double var9, boolean var11
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var3, var5, var7, var8, var9, var11, null);
   }

   private static bflrernqyijxuvminmv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bcvjlemkkbiiycfguep.bkctflqpmnptkckehdv var0,
      double var1,
      double var3,
      double var5,
      boolean var7,
      int var8,
      double var9,
      boolean var11,
      DoubleUnaryOperator var12
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var3, var5, var7, var8, var9, var11, var12, var0 == null ? 0 : (int)var0.leadTicks());
   }

   private static bflrernqyijxuvminmv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bcvjlemkkbiiycfguep.bkctflqpmnptkckehdv var0,
      double var1,
      double var3,
      double var5,
      boolean var7,
      int var8,
      double var9,
      boolean var11,
      DoubleUnaryOperator var12,
      int var13
   ) {
      if (var0 != null
         && var0.eye() != null
         && var0.motion() != null
         && var0.target() != null
         && var0.targetMotion() != null
         && var0.eye().finite()
         && var0.motion().finite()
         && var0.targetMotion().finite()
         && var0.target().valid()
         && Double.isFinite(var0.feetY())
         && Double.isFinite(var0.leadTicks())
         && !(var0.leadTicks() < 3.0)
         && !(var0.leadTicks() > 10.0)
         && (!var7 || bcvjlemkkbiiycfguep.bjvqnojiszkxaonlyjy(var0.sampleAgeNanos()))
         && (var12 != null || Double.isFinite(var1) && !(var1 <= 0.0))
         && Double.isFinite(var3)
         && !(var3 < 0.0)
         && Double.isFinite(var5)
         && !(var5 <= 0.0)
         && !(var5 > 1.0)
         && !(var0.motion().y() >= -0.02)
         && var8 >= 2
         && Double.isFinite(var9)
         && !(var9 < 0.0)
         && var13 >= 3
         && var13 <= 24) {
         if (!var7 && var12 == null) {
            var1 -= 0.4;
         }

         if ((var12 != null || !(var1 <= 0.0)) && var8 <= var13) {
            double var14 = var7 ? var0.sampleAgeNanos() / 5.0E7 : 0.0;
            double var16 = var7 ? Math.hypot(Math.hypot(var0.targetMotion().x(), var0.targetMotion().y()), var0.targetMotion().z()) : 0.0;
            if (!Double.isFinite(var16)) {
               return null;
            } else {
               double var18 = var0.eye().x();
               double var20 = var0.eye().y();
               double var22 = var0.eye().z();
               double var24 = var0.motion().x();
               double var26 = var0.motion().y();
               double var28 = var0.motion().z();

               for (int var30 = 1; var30 <= var13; var30++) {
                  var3 = bkctflqpmnptkckehdv(var3, var26, var26, false);
                  var18 += var24;
                  var20 += var26;
                  var22 += var28;
                  var24 *= 0.91;
                  var28 *= 0.91;
                  var26 = (var26 - var5) * 0.98;
                  bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw var31 = new bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw(var18, var20, var22);
                  if (!var31.finite() || !Double.isFinite(var3)) {
                     return null;
                  }

                  bcvjlemkkbiiycfguep.benumylyzzmtucdkghr var32 = var0.target();
                  double var33 = var7 ? Math.min(2.0, var30 + var14) : 0.0;
                  double var35 = var0.targetMotion().x() * var33;
                  double var37 = var0.targetMotion().y() * var33;
                  double var39 = var0.targetMotion().z() * var33;
                  double var41 = var18 - Math.clamp(var18, var32.minX() + var35, var32.maxX() + var35);
                  double var43 = var20 - Math.clamp(var20, var32.minY() + var37, var32.maxY() + var37);
                  double var45 = var22 - Math.clamp(var22, var32.minZ() + var39, var32.maxZ() + var39);
                  double var47 = var7 ? var30 + var14 : 0.0;
                  double var49 = var0.targetMotion().x() * var47;
                  double var51 = var0.targetMotion().y() * var47;
                  double var53 = var0.targetMotion().z() * var47;
                  double var55 = var18 - Math.clamp(var18, var32.minX() + var49, var32.maxX() + var49);
                  double var57 = var20 - Math.clamp(var20, var32.minY() + var51, var32.maxY() + var51);
                  double var59 = var22 - Math.clamp(var22, var32.minZ() + var53, var32.maxZ() + var53);
                  double var61 = var1;
                  if (var12 != null) {
                     var61 = var12.applyAsDouble(var3);
                     if (!Double.isFinite(var61) || var61 <= 0.0) {
                        continue;
                     }

                     if (!var7) {
                        var61 -= 0.4;
                     }
                  }

                  if (var30 >= var8
                     && var3 > var9
                     && (!var11 || var20 - (var0.eye().y() - var0.feetY()) > var32.minY() + Math.max(var37, var51) + 0.05)
                     && var61 > 0.0
                     && var41 * var41 + var43 * var43 + var45 * var45 < var61 * var61
                     && var55 * var55 + var57 * var57 + var59 * var59 < var61 * var61) {
                     return new bflrernqyijxuvminmv.bkctflqpmnptkckehdv(var30, var3, var31);
                  }
               }

               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static double bkctflqpmnptkckehdv(double var0, double var2, double var4, boolean var6) {
      if (Double.isFinite(var0) && !(var0 < 0.0) && Double.isFinite(var2) && Double.isFinite(var4)) {
         double var7 = var2 > -0.5 && var0 > 1.0 ? 1.0 : var0;
         if (var6) {
            return 0.0;
         } else {
            if (var4 < 0.0) {
               var7 -= (float)var4;
            }

            return Double.isFinite(var7) ? var7 : Double.NaN;
         }
      } else {
         return Double.NaN;
      }
   }

   public static bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw var0, bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw var1, int var2
   ) {
      if (var0 != null && var1 != null && var0.finite() && var1.finite() && var2 >= 1 && var2 <= 6) {
         double var3 = var1.x() - var0.x();
         double var5 = var1.y() - var0.y();
         double var7 = var1.z() - var0.z();
         if (var3 * var3 + var5 * var5 + var7 * var7 > 16.0) {
            return null;
         } else {
            bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw var9 = new bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw(var3 / var2, var5 / var2, var7 / var2);
            return var9.x() * var9.x() + var9.y() * var9.y() + var9.z() * var9.z() <= 9.0 ? var9 : null;
         }
      } else {
         return null;
      }
   }

   public record bkctflqpmnptkckehdv(int hitTicks, double fallDistance, bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw eye) {
   }
}
