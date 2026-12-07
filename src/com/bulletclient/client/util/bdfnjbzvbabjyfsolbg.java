package com.bulletclient.client.util;

public final class bdfnjbzvbabjyfsolbg {
   private bdfnjbzvbabjyfsolbg() {
   }

   public static int bkctflqpmnptkckehdv(int var0, boolean var1, double var2, bdfnjbzvbabjyfsolbg.bkctflqpmnptkckehdv[] var4) {
      if (var0 >= 0 && var0 <= 8) {
         if (var4 != null && var0 < var4.length && var4[var0] != null && Double.isFinite(var2) && !(var2 <= 0.0)) {
            bdfnjbzvbabjyfsolbg.bkctflqpmnptkckehdv var5 = var4[var0];
            if (!bqyxddazzmwxujpdztu(var5.speed())) {
               return var0;
            } else {
               boolean var6 = !var1 || var5.correctForDrops();
               int var7 = var0;
               double var8 = var6 ? bzmjafghqhyoewxwcdt(var2, var5.speed()) : Double.POSITIVE_INFINITY;

               for (int var10 = 0; var10 < Math.min(9, var4.length); var10++) {
                  bdfnjbzvbabjyfsolbg.bkctflqpmnptkckehdv var11 = var4[var10];
                  if (var10 != var0 && var11 != null && var11.selectable() && bqyxddazzmwxujpdztu(var11.speed()) && (!var1 || var11.correctForDrops())) {
                     double var12 = bzmjafghqhyoewxwcdt(var2, var11.speed());
                     if (!var6 || var12 < var8) {
                        var7 = var10;
                        var8 = var12;
                        var6 = true;
                     }
                  }
               }

               return var7;
            }
         } else {
            return var0;
         }
      } else {
         return -1;
      }
   }

   public static double bzkstwxwvmfnbzwwxya(double var0, double var2, double var4, double var6) {
      if (bqyxddazzmwxujpdztu(var0) && Double.isFinite(var2) && !(var2 < 0.0) && bqyxddazzmwxujpdztu(var4) && bqyxddazzmwxujpdztu(var6)) {
         double var8 = (var0 > 1.0 ? var0 + var2 : var0) * var4 * var6;
         return bqyxddazzmwxujpdztu(var8) ? var8 : Double.NaN;
      } else {
         return Double.NaN;
      }
   }

   public static int benumylyzzmtucdkghr(int var0, boolean var1, double var2, bdfnjbzvbabjyfsolbg.bkctflqpmnptkckehdv[] var4) {
      if (var0 >= 0 && var0 <= 8 && var4 != null && Double.isFinite(var2) && !(var2 <= 0.0)) {
         int var5 = -1;
         double var6 = Double.POSITIVE_INFINITY;

         for (int var8 = -1; var8 < Math.min(9, var4.length); var8++) {
            int var9 = var8 < 0 ? var0 : var8;
            if (var9 < var4.length && var8 != var0) {
               bdfnjbzvbabjyfsolbg.bkctflqpmnptkckehdv var10 = var4[var9];
               if (var10 != null && var10.selectable() && bqyxddazzmwxujpdztu(var10.speed()) && (!var1 || var10.correctForDrops())) {
                  double var11 = bzmjafghqhyoewxwcdt(var2, var10.speed());
                  if (var5 < 0 || var11 < var6) {
                     var5 = var9;
                     var6 = var11;
                  }
               }
            }
         }

         return var5;
      } else {
         return -1;
      }
   }

   public static double bylqppvrivjcegolaag(double var0, double var2) {
      if (bqyxddazzmwxujpdztu(var0) && bqyxddazzmwxujpdztu(var2)) {
         double var4 = var0 / var2;
         return bqyxddazzmwxujpdztu(var4) ? var4 : Double.NaN;
      } else {
         return Double.NaN;
      }
   }

   private static double bzmjafghqhyoewxwcdt(double var0, double var2) {
      return Math.max(1.0, Math.ceil(var0 * 30.0 / var2));
   }

   private static boolean bqyxddazzmwxujpdztu(double var0) {
      return Double.isFinite(var0) && var0 > 0.0;
   }

   public record bkctflqpmnptkckehdv(double speed, boolean correctForDrops, boolean selectable) {
   }
}
