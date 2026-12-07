package com.bulletclient.client.util;

public final class byckjcnhyxpvfixgjdo {
   private static final double bxwvdwbsirwtmiukmnr = 3.6;

   private byckjcnhyxpvfixgjdo() {
   }

   public static double bkctflqpmnptkckehdv(double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13) {
      if (var12 > 0
         && var13 > 0
         && Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Double.isFinite(var6)
         && Double.isFinite(var8)
         && Double.isFinite(var10)
         && !(var4 <= 1.0E-5)
         && !(var10 <= 1.0E-5)) {
         double var14 = Math.hypot((var6 / var10 - var0 / var4) * var12 * 0.5, (var8 / var10 - var2 / var4) * var13 * 0.5);
         return Double.isFinite(var14) && var14 > 0.0 ? var14 : Double.NaN;
      } else {
         return Double.NaN;
      }
   }

   public static float bkctflqpmnptkckehdv(float var0, double var1, int var3) {
      if (Float.isFinite(var0) && !(var0 <= 0.0F) && Double.isFinite(var1) && !(var1 <= 0.0)) {
         float var4 = bfffzjbzjdwjdfmymxy.bdibcdiylgblhqvgqrd(Float.MAX_VALUE);
         int var5 = bfffzjbzjdwjdfmymxy.bfxqezogxjgsojjjzvw(var4, var3, 64);
         float var6 = Math.min(var4, var5 * 2);
         float var7 = (float)(var6 / var1);
         if (var7 * var1 > var6) {
            var7 = Math.nextDown(var7);
         }

         return Math.min(var0, var7);
      } else {
         return 0.0F;
      }
   }

   public static float bkctflqpmnptkckehdv(boolean var0, float var1, double var2, int var4, double var5) {
      if (!Float.isFinite(var1) || var1 <= 0.0F) {
         return 0.0F;
      } else if (!var0) {
         return var1;
      } else if (Double.isFinite(var5) && !(var5 <= 0.0) && Double.isFinite(var2) && !(var2 <= 0.0) && var4 > 0) {
         double var7 = var5 * 3.6 * var2 / var4;
         return (float)Math.max(var1 * 0.35, Math.min(var1 * 2.0F, var7));
      } else {
         return var1;
      }
   }
}
