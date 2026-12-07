package com.bulletclient.client.util.exploration;

public final class bfxqezogxjgsojjjzvw {
   public static final double brhcqplcluvkrpgshqo = 256.0;

   private bfxqezogxjgsojjjzvw() {
   }

   public static boolean boqdqcsleionnxvtguc(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2) && Math.abs(var0) <= 3.0E7 && Math.abs(var2) <= 3.0E7;
   }

   public static boolean benumylyzzmtucdkghr(boolean var0, boolean var1, double var2, double var4, double var6, double var8) {
      if (!var0 && var1 && boqdqcsleionnxvtguc(var2, var4) && boqdqcsleionnxvtguc(var6, var8)) {
         double var10 = var6 - var2;
         double var12 = var8 - var4;
         return var10 * var10 + var12 * var12 > 65536.0;
      } else {
         return false;
      }
   }
}
