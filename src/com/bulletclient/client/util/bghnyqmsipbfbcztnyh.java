package com.bulletclient.client.util;

public final class bghnyqmsipbfbcztnyh {
   private static final double bkusgybqzusvtfvpcyx = 0.3;
   private static final double bxocoyfcdrxwlgrucws = 0.03;
   private static final double bgmtokphxoqkopgplik = 0.9;
   private static final double btkqbveydbgbvyjasjc = 0.45;

   private bghnyqmsipbfbcztnyh() {
   }

   public static float[] btaykxshdwqketntxcm(float var0) {
      return new float[]{var0, 75.0F, 79.0F, 83.0F, 87.0F};
   }

   public static double bkctflqpmnptkckehdv(
      bdibcdiylgblhqvgqrd.bfxqezogxjgsojjjzvw var0, bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var1, bdibcdiylgblhqvgqrd.bvvjsfohvxmiundfxqx var2, float var3
   ) {
      double var4 = Math.toRadians(var3);
      double var6 = Math.sin(var4);
      double var8 = Math.cos(var4);
      double var10 = var0.position().x() - (var1.x() + var2.x() * var0.ticks());
      double var12 = var0.position().z() - (var1.z() + var2.z() * var0.ticks());
      double var14 = var10 * var6 - var12 * var8;
      double var16 = var10 * var8 + var12 * var6;
      return var14 >= 0.03 && var14 <= 0.9 && Math.abs(var16) <= 0.45 ? Math.hypot(var14 - 0.3, var16) : Double.POSITIVE_INFINITY;
   }
}
