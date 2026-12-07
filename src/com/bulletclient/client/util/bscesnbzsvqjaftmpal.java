package com.bulletclient.client.util;

public final class bscesnbzsvqjaftmpal {
   private bscesnbzsvqjaftmpal() {
   }

   public static boolean bhchzcpptyvoksmewkr(double var0, double var2, double var4, double var6, double var8) {
      return bmwraxgyuiwnbsjnghv.btktsyzjpevueiiqpxe(var0, var2, var4, var6, var8);
   }

   public static boolean bkctflqpmnptkckehdv(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16
   ) {
      if (Double.isFinite(var4) && Double.isFinite(var6) && Double.isFinite(var8) && Double.isFinite(var10) && Double.isFinite(var12) && Double.isFinite(var14)
         )
       {
         double var18 = var10 - var4;
         double var20 = var12 - var6;
         double var22 = var14 - var8;
         if (Double.isFinite(var18) && Double.isFinite(var20) && Double.isFinite(var22) && (var18 != 0.0 || var20 != 0.0 || var22 != 0.0)) {
            double var24 = Math.toDegrees(Math.atan2(var22, var18)) - 90.0;
            double var26 = -Math.toDegrees(Math.atan2(var20, Math.hypot(var18, var22)));
            return bhchzcpptyvoksmewkr(var0, var2, var24, var26, var16);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
