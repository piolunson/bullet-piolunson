package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;

public final class bxxahpbipmllcftmlok {
   public static final double bbkzhvyhsbmjfoewmkb = 0.99;
   public static final double bksmssbthgyhwedyybc = 0.05;
   public static final int bfejwuugacukfnauoko = 120;

   private bxxahpbipmllcftmlok() {
   }

   public static double bttxujkepyvlfukbpxd(int var0) {
      double var1 = Math.max(0, var0) / 20.0;
      double var3 = Math.min(1.0, (var1 * var1 + 2.0 * var1) / 3.0);
      return var3 < 0.1 ? 0.0 : 3.0 * var3;
   }

   public static bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(float var0, float var1, int var2, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var3) {
      double var4 = Math.toRadians(var0);
      double var6 = Math.toRadians(var1);
      double var8 = bttxujkepyvlfukbpxd(var2);
      return new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(
            -Math.sin(var4) * Math.cos(var6) * var8, -Math.sin(var6) * var8, Math.cos(var4) * Math.cos(var6) * var8
         )
         .add(var3);
   }

   public static bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0) {
      return new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var0.x * 0.99, var0.y * 0.99 - 0.05, var0.z * 0.99);
   }

   public static bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0, double var1) {
      for (int var3 = 0; var3 < (int)Math.floor(var1); var3++) {
         var0 = bkctflqpmnptkckehdv(var0);
      }

      return var0;
   }

   public static double bsxpjigvdpogcwoeawd(double var0) {
      return 4.0 + 1.5 * Math.min(Math.max(0.0, var0), 5.0);
   }

   public static bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1, double var2
   ) {
      int var4 = (int)Math.floor(var2);
      double var5 = var2 - var4;
      double var7 = Math.pow(0.99, var4);
      double var9 = (1.0 - var7) / 0.010000000000000009;
      double var11 = var9 + var5 * var7;
      double var13 = 0.05 * ((var4 - var9) / 0.010000000000000009 + var5 * var9);
      return var0.add(var1.scale(var11)).add(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.0, -var13, 0.0));
   }

   public static List<bxxahpbipmllcftmlok.benumylyzzmtucdkghr> bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var2,
      int var3,
      double var4
   ) {
      ArrayList var6 = new ArrayList(2);
      double var7 = bttxujkepyvlfukbpxd(var3);
      if (!(var7 <= 0.0) && Double.isFinite(var0.length() + var1.length() + var2.center().length())) {
         double var9 = 0.05;
         double var11 = bkctflqpmnptkckehdv(var0, var1, var2.center(), var9).length() - var7;

         for (double var13 = 0.25; var13 <= 120.0; var13 += 0.25) {
            double var15 = bkctflqpmnptkckehdv(var0, var1, var2.center(), var13).length() - var7;
            if (var11 > 0.0 && var15 <= 0.0 || var11 < 0.0 && var15 >= 0.0) {
               double var17 = var9;
               double var19 = var13;
               boolean var21 = var11 > 0.0;

               for (int var22 = 0; var22 < 36; var22++) {
                  double var23 = (var17 + var19) * 0.5;
                  double var25 = bkctflqpmnptkckehdv(var0, var1, var2.center(), var23).length() - var7;
                  if (var25 > 0.0 == var21) {
                     var17 = var23;
                  } else {
                     var19 = var23;
                  }
               }

               bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var27 = bkctflqpmnptkckehdv(var0, var1, var2.center(), (var17 + var19) * 0.5);
               float var28 = (float)Math.toDegrees(Math.atan2(-var27.x, var27.z));
               float var24 = (float)(-Math.toDegrees(Math.atan2(var27.y, Math.hypot(var27.x, var27.z))));
               double var29 = bkctflqpmnptkckehdv(var0, bkctflqpmnptkckehdv(var28, var24, var3, var1), var2, 120);
               if (Double.isFinite(var29) && var29 >= var4) {
                  var6.add(new bxxahpbipmllcftmlok.benumylyzzmtucdkghr(var28, var24, var3, var29));
               }
            }

            var9 = var13;
            var11 = var15;
         }

         return var6;
      } else {
         return var6;
      }
   }

   private static bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var2, double var3
   ) {
      int var5 = (int)Math.floor(var3);
      double var6 = var3 - var5;
      double var8 = Math.pow(0.99, var5);
      double var10 = (1.0 - var8) / 0.010000000000000009;
      double var12 = var10 + var6 * var8;
      double var14 = 0.05 * ((var5 - var10) / 0.010000000000000009 + var6 * var10);
      return var2.subtract(var0).add(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.0, var14, 0.0)).scale(1.0 / var12).subtract(var1);
   }

   public static double bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1, bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var2, int var3
   ) {
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var4 = var0;

      for (int var5 = 0; var5 < var3; var5++) {
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var6 = var4.add(var1);
         double var7 = bkctflqpmnptkckehdv(var4, var6, var2);
         if (Double.isFinite(var7)) {
            return var5 + var7;
         }

         var4 = var6;
         var1 = bkctflqpmnptkckehdv(var1);
      }

      return Double.POSITIVE_INFINITY;
   }

   public static double bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1, bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var2
   ) {
      double[] var3 = new double[]{var0.x, var0.y, var0.z};
      double[] var4 = new double[]{var1.x, var1.y, var1.z};
      double[] var5 = new double[]{var2.min.x, var2.min.y, var2.min.z};
      double[] var6 = new double[]{var2.max.x, var2.max.y, var2.max.z};
      double var7 = 0.0;
      double var9 = 1.0;

      for (int var11 = 0; var11 < 3; var11++) {
         double var12 = var4[var11] - var3[var11];
         if (Math.abs(var12) < 1.0E-10) {
            if (var3[var11] < var5[var11] || var3[var11] > var6[var11]) {
               return Double.POSITIVE_INFINITY;
            }
         } else {
            double var14 = (var5[var11] - var3[var11]) / var12;
            double var16 = (var6[var11] - var3[var11]) / var12;
            var7 = Math.max(var7, Math.min(var14, var16));
            var9 = Math.min(var9, Math.max(var14, var16));
            if (var7 > var9) {
               return Double.POSITIVE_INFINITY;
            }
         }
      }

      return var7;
   }

   public record benumylyzzmtucdkghr(float yaw, float pitch, int chargeTicks, double hitTick) {
   }

   public record bfxqezogxjgsojjjzvw(double x, double y, double z) {
      public bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw add(bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1) {
         return new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(this.x + var1.x, this.y + var1.y, this.z + var1.z);
      }

      public bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw subtract(bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1) {
         return new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(this.x - var1.x, this.y - var1.y, this.z - var1.z);
      }

      public bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw scale(double var1) {
         return new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(this.x * var1, this.y * var1, this.z * var1);
      }

      public double length() {
         return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
      }
   }

   public record bkctflqpmnptkckehdv(bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw min, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw max) {
      public bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw center() {
         return this.min.add(this.max).scale(0.5);
      }
   }
}
