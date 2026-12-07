package com.bulletclient.client.util;

public final class bqihhpxgwvpsqfgfjiw {
   private bqihhpxgwvpsqfgfjiw() {
   }

   public static bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(double var0, double var2, double var4, double var6, double var8, boolean var10) {
      if (Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var6)
         && Double.isFinite(var8)
         && !(var6 <= 0.0)
         && !(var8 <= 0.0)
         && (!var10 || Double.isFinite(var4))) {
         double var11 = Math.hypot(var0, var2);
         if (Double.isFinite(var11) && !(var11 > var6)) {
            double var13 = var0;
            double var15 = var2;
            if (var10) {
               double var17 = Math.toRadians(Math.IEEEremainder(var4, 360.0));
               double var19 = Math.cos(var17);
               double var21 = Math.sin(var17);
               var13 = -var19 * var0 - var21 * var2;
               var15 = var21 * var0 - var19 * var2;
            }

            double var23 = Math.max(-1.0, Math.min(1.0, var13 / var6));
            double var24 = Math.max(-1.0, Math.min(1.0, var15 / var6));
            return new bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv(var23 * var8, var24 * var8, var11);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public record bkctflqpmnptkckehdv(double x, double y, double distance) {
   }
}
