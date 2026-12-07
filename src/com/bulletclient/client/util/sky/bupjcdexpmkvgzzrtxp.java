package com.bulletclient.client.util.sky;

public final class bupjcdexpmkvgzzrtxp {
   private bupjcdexpmkvgzzrtxp() {
   }

   public static bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv befdkyxdvwlsgqbwruu(double var0, double var2, double var4, double var6) {
      double var8 = balpwbirdtcjsyomfzp(var0);
      double var10 = var8 % 120.0 * 0.05235987755982988;
      double var12 = Math.max(0.0, Math.min(1.0, balpwbirdtcjsyomfzp(var6) * 3.0));
      double var14 = var8 % 360.0 * (Math.PI / 180.0) + Math.sin(Math.toRadians(balpwbirdtcjsyomfzp(var2))) * 0.04;
      double var16 = Math.sin(var10) * 0.025 + Math.sin(Math.toRadians(balpwbirdtcjsyomfzp(var4))) * 0.018;
      double var18 = 0.06 + var12 * 0.04;
      return new bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv(
         (float)var14,
         (float)var16,
         (float)(1.0 - var18 + var18 * Math.sin(var10)),
         (float)(1.0 - var18 + var18 * Math.sin(var10 + (Math.PI * 2.0 / 3.0))),
         (float)(1.0 - var18 + var18 * Math.sin(var10 + (Math.PI * 4.0 / 3.0)))
      );
   }

   private static double balpwbirdtcjsyomfzp(double var0) {
      return Double.isFinite(var0) ? var0 : 0.0;
   }

   public record bkctflqpmnptkckehdv(float yaw, float pitch, float red, float green, float blue) {
   }
}
