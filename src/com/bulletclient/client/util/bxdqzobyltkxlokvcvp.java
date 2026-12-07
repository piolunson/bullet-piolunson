package com.bulletclient.client.util;

public final class bxdqzobyltkxlokvcvp {
   private bxdqzobyltkxlokvcvp() {
   }

   public static bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(double var0, double var2, double var4, double var6, double var8) {
      return new bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(btktsyzjpevueiiqpxe(var0, var4, var8), btktsyzjpevueiiqpxe(var2, var6, var8));
   }

   private static double btktsyzjpevueiiqpxe(double var0, double var2, double var4) {
      if (Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && !(var4 <= 0.0)
         && var0 != 0.0
         && var2 != 0.0
         && Math.signum(var0) == Math.signum(var2)) {
         double var6 = Math.abs(var2) / var4;
         double var8 = Math.rint(var6);
         if (Double.isFinite(var6) && !(Math.abs(var6 - var8) > 1.0E-7)) {
            double var10 = Math.floor(Math.abs(var0) / var4);
            double var12 = Math.min(var8, var10) * var4;
            return Double.isFinite(var12) && !(var12 > Math.abs(var0)) ? Math.copySign(var12, var2) : 0.0;
         } else {
            return 0.0;
         }
      } else {
         return 0.0;
      }
   }

   public record bkctflqpmnptkckehdv(double yaw, double pitch) {
   }
}
