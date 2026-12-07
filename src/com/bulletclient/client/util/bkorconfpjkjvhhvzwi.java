package com.bulletclient.client.util;

import java.util.function.DoubleBinaryOperator;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;

public final class bkorconfpjkjvhhvzwi implements DoubleBinaryOperator {
   private final double[] bsugvzlxgqqedwqwxtj;
   private final int bwcfsbnykbfhzljmqgr;
   private final double bspvkmuwnjpktwhntmb;
   private final double begocfhdrivdeegqorn;

   private bkorconfpjkjvhhvzwi(int var1, double var2, double[] var4) {
      this.bwcfsbnykbfhzljmqgr = var1;
      this.bspvkmuwnjpktwhntmb = var2;
      this.begocfhdrivdeegqorn = (var1 - 1) * var2 * 0.5;
      this.bsugvzlxgqqedwqwxtj = var4;
   }

   public static bkorconfpjkjvhhvzwi bkctflqpmnptkckehdv(class_638 var0, class_243 var1, double var2) {
      double var4 = Math.max(0.3, var2 / 8.0);
      byte var6 = 19;
      double var7 = (var6 - 1) * var4 * 0.5;
      double[] var9 = new double[var6 * var6];
      class_2339 var10 = new class_2339();

      for (int var11 = 0; var11 < var6; var11++) {
         for (int var12 = 0; var12 < var6; var12++) {
            double var13 = var1.field_1352 + var12 * var4 - var7;
            double var15 = var1.field_1350 + var11 * var4 - var7;
            double var17 = Double.NaN;

            for (int var19 = (int)Math.floor(var1.field_1351 + 0.4); var19 >= Math.floor(var1.field_1351 - 0.9); var19--) {
               var10.method_10103((int)Math.floor(var13), var19, (int)Math.floor(var15));
               if (var0.method_22340(var10)) {
                  class_265 var20 = var0.method_8320(var10).method_26220(var0, var10);
                  if (!var20.method_1110()) {
                     for (class_238 var22 : var20.method_1090()) {
                        double var23 = var13 - var10.method_10263();
                        double var25 = var15 - var10.method_10260();
                        if (!(var23 < var22.field_1323) && !(var23 > var22.field_1320) && !(var25 < var22.field_1321) && !(var25 > var22.field_1324)) {
                           double var27 = var10.method_10264() + var22.method_990(class_2351.field_11052) - var1.field_1351 + 0.026;
                           if (var27 <= 0.42 && var27 >= -0.88 && (Double.isNaN(var17) || var27 > var17)) {
                              var17 = var27;
                           }
                        }
                     }
                  }
               }
            }

            var9[var11 * var6 + var12] = var17;
         }
      }

      return new bkorconfpjkjvhhvzwi(var6, var4, var9);
   }

   public void bkctflqpmnptkckehdv(bgolqzmnimxmyfggbns var1) {
      var1.bkctflqpmnptkckehdv(this);
   }

   public double applyAsDouble(double var1, double var3) {
      double var5 = (var1 + this.begocfhdrivdeegqorn) / this.bspvkmuwnjpktwhntmb;
      double var7 = (var3 + this.begocfhdrivdeegqorn) / this.bspvkmuwnjpktwhntmb;
      int var9 = (int)Math.floor(var5);
      int var10 = (int)Math.floor(var7);
      if (var9 >= 0 && var10 >= 0 && var9 < this.bwcfsbnykbfhzljmqgr - 1 && var10 < this.bwcfsbnykbfhzljmqgr - 1) {
         double var11 = this.bsugvzlxgqqedwqwxtj[var10 * this.bwcfsbnykbfhzljmqgr + var9];
         double var13 = this.bsugvzlxgqqedwqwxtj[var10 * this.bwcfsbnykbfhzljmqgr + var9 + 1];
         double var15 = this.bsugvzlxgqqedwqwxtj[(var10 + 1) * this.bwcfsbnykbfhzljmqgr + var9];
         double var17 = this.bsugvzlxgqqedwqwxtj[(var10 + 1) * this.bwcfsbnykbfhzljmqgr + var9 + 1];
         if (!Double.isFinite(var11 + var13 + var15 + var17)) {
            return Double.NaN;
         } else if (Math.max(Math.max(var11, var13), Math.max(var15, var17)) - Math.min(Math.min(var11, var13), Math.min(var15, var17)) > 0.65) {
            return Double.NaN;
         } else {
            double var19 = var5 - var9;
            double var21 = var7 - var10;
            return (var11 * (1.0 - var19) + var13 * var19) * (1.0 - var21) + (var15 * (1.0 - var19) + var17 * var19) * var21;
         }
      } else {
         return Double.NaN;
      }
   }
}
