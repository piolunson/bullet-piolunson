package com.bulletclient.client.util;

public final class bqhcxaslpblamfqumtx {
   private bqhcxaslpblamfqumtx() {
   }

   public static boolean bkctflqpmnptkckehdv(double var0, double var2, boolean var4, double var5, double var7, double var9) {
      if (!Double.isFinite(var0) || var0 < 0.0 || !Double.isFinite(var2)) {
         return false;
      } else if (var0 >= Math.max(0.0, var2)) {
         return true;
      } else if (var4 && Double.isFinite(var5) && !(var5 <= 0.0) && Double.isFinite(var7) && !(var7 < 0.0) && Double.isFinite(var9) && !(var9 < 0.0)) {
         double var11 = var5 + var7 + Math.max(0.5, var9);
         return Double.isFinite(var11) && var0 >= var11;
      } else {
         return false;
      }
   }
}
