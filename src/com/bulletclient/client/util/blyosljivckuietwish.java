package com.bulletclient.client.util;

public final class blyosljivckuietwish {
   private blyosljivckuietwish() {
   }

   public static blyosljivckuietwish.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(float var0, float var1, float var2, float var3, double var4, double var6) {
      if (Float.isFinite(var0)
         && Float.isFinite(var1)
         && Float.isFinite(var2)
         && Float.isFinite(var3)
         && Double.isFinite(var4)
         && !(var4 <= 0.0)
         && Double.isFinite(var6)) {
         double var8 = bxqaqxbggecehklvviz(var2 - var0);
         double var10 = Math.max(-90.0, Math.min(90.0, var3)) - var1;
         double var12 = var8;
         double var14 = var10;
         double var16 = Math.hypot(var8, var10);
         if (var16 > var4) {
            var12 = var8 * (var4 / var16);
            var14 = var10 * (var4 / var16);
         }

         double var18 = Math.max(0.0, Math.min(1.0, var6)) * 0.6 + 0.2;
         double var20 = var18 * var18 * var18 * 1.2;
         var12 = bgqurtxjxahwllrsdlj(var12, var8, var20);
         var14 = bgqurtxjxahwllrsdlj(var14, var10, var20);
         var16 = Math.hypot(var12, var14);
         if (var16 > var4) {
            var12 = Math.copySign(Math.floor(Math.abs(var12 * var4 / var16) / var20) * var20, var12);
            var14 = Math.copySign(Math.floor(Math.abs(var14 * var4 / var16) / var20) * var20, var14);
         }

         return new blyosljivckuietwish.bkctflqpmnptkckehdv(var0 + (float)var12, (float)Math.max(-90.0, Math.min(90.0, var1 + var14)));
      } else {
         return new blyosljivckuietwish.bkctflqpmnptkckehdv(var0, var1);
      }
   }

   private static double bgqurtxjxahwllrsdlj(double var0, double var2, double var4) {
      double var6 = Math.round(var0 / var4) * var4;
      return var6 == 0.0 && Math.abs(var2) > var4 * 0.5 ? Math.copySign(var4, var2) : var6;
   }

   public static double bkctflqpmnptkckehdv(float var0, float var1, double var2, double var4, double var6) {
      double var8 = Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
      if (var8 < 1.0E-8) {
         return 0.0;
      } else {
         double var10 = Math.toRadians(var0);
         double var12 = Math.toRadians(var1);
         double var14 = (-Math.sin(var10) * Math.cos(var12) * var2 - Math.sin(var12) * var4 + Math.cos(var10) * Math.cos(var12) * var6) / var8;
         return Math.toDegrees(Math.acos(Math.max(-1.0, Math.min(1.0, var14))));
      }
   }

   public static double bxqaqxbggecehklvviz(double var0) {
      double var2 = var0 % 360.0;
      if (var2 >= 180.0) {
         var2 -= 360.0;
      }

      if (var2 < -180.0) {
         var2 += 360.0;
      }

      return var2;
   }

   public record bkctflqpmnptkckehdv(float yaw, float pitch) {
   }
}
