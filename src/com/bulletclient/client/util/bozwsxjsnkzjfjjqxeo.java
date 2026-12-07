package com.bulletclient.client.util;

public final class bozwsxjsnkzjfjjqxeo {
   private String text = "";
   private double bqdgpxjeronziujurmy = -1.0;
   private double bylvvpropqxpinwbosq = -1.0;
   private double pixelsPerUnit = -1.0;
   private long bvsgcrkzdiuulsikgqe;
   private boolean bujvyjkrajiulbrlmts;

   public double bkctflqpmnptkckehdv(String var1, double var2, double var4, double var6, long var8, boolean var10) {
      var2 = Math.max(0.0, var2);
      var4 = Math.max(0.0, var4);
      var6 = Double.isFinite(var6) ? Math.max(1.0E-4, var6) : 1.0;
      boolean var11 = var10 && var2 > var4;
      if (!var1.equals(this.text)
         || this.bqdgpxjeronziujurmy != var2
         || this.bylvvpropqxpinwbosq != var4
         || this.pixelsPerUnit != var6
         || this.bujvyjkrajiulbrlmts != var11
         || var8 < this.bvsgcrkzdiuulsikgqe) {
         this.text = var1;
         this.bqdgpxjeronziujurmy = var2;
         this.bylvvpropqxpinwbosq = var4;
         this.pixelsPerUnit = var6;
         this.bujvyjkrajiulbrlmts = var11;
         this.bvsgcrkzdiuulsikgqe = var8;
      }

      double var12 = Math.max(0.0, var2 - var4);
      if (var11 && var12 != 0.0) {
         double var14 = 18.0 / var6;
         double var16 = Math.min(0.24, var12 / var14);
         double var18 = var12 / var14 + var16;
         double var20 = 1.25;
         double var22 = Math.max(0.0, (var8 - this.bvsgcrkzdiuulsikgqe) / 1.0E9);
         double var24 = var22 % (var18 * 2.0 + var20 * 2.0);
         if (var24 < var20) {
            return 0.0;
         } else {
            var24 -= var20;
            if (var24 < var18) {
               return bdyoawrbljahdmcyqqi(var24, var18, var16, var14, var12);
            } else {
               var24 -= var18;
               return var24 < var20 ? var12 : var12 - bdyoawrbljahdmcyqqi(var24 - var20, var18, var16, var14, var12);
            }
         }
      } else {
         return 0.0;
      }
   }

   private static double bdyoawrbljahdmcyqqi(double var0, double var2, double var4, double var6, double var8) {
      if (var0 <= 0.0) {
         return 0.0;
      } else if (var0 >= var2) {
         return var8;
      } else if (var0 < var4) {
         return var6 * var0 * var0 / (2.0 * var4);
      } else if (var0 > var2 - var4) {
         double var10 = var2 - var0;
         return var8 - var6 * var10 * var10 / (2.0 * var4);
      } else {
         return Math.max(0.0, Math.min(var8, var6 * (var0 - var4 * 0.5)));
      }
   }
}
