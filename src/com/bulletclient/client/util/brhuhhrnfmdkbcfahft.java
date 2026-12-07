package com.bulletclient.client.util;

public final class brhuhhrnfmdkbcfahft {
   private brhuhhrnfmdkbcfahft() {
   }

   public static double brtrqdjaojhkiehriqq(float var0, float var1, float var2, float var3) {
      return Math.hypot(bxqaqxbggecehklvviz((double)var2 - var0), (double)var3 - var1);
   }

   public static brhuhhrnfmdkbcfahft.bkctflqpmnptkckehdv benumylyzzmtucdkghr(float var0, float var1, float var2, float var3, double var4, double var6) {
      if (Float.isFinite(var0)
         && Float.isFinite(var1)
         && Float.isFinite(var2)
         && Float.isFinite(var3)
         && !(Math.abs(var1) > 90.0F)
         && !(Math.abs(var3) > 90.0F)
         && Double.isFinite(var4)
         && !(var4 <= 0.0)
         && Double.isFinite(var6)
         && !(var6 < 1.0E-6)
         && !(var6 > 360.0)) {
         double var8 = bxqaqxbggecehklvviz((double)var2 - var0);
         double var10 = (double)var3 - var1;
         double var12 = Math.hypot(var8, var10);
         if (var12 < 1.0E-8) {
            return new brhuhhrnfmdkbcfahft.bkctflqpmnptkckehdv(var0, var1);
         } else {
            double var14 = Math.min(1.0, var4 / var12);
            double var16 = var8 * var14;
            double var18 = var10 * var14;
            double var20 = Math.rint(var16 / var6) * var6;
            double var22 = Math.rint(var18 / var6) * var6;
            double var24 = var22 >= 0.0 ? 90.0F - var1 : 90.0F + var1;
            var22 = Math.copySign(Math.min(Math.abs(var22), Math.floor(var24 / var6) * var6), var22);
            if (Math.hypot(var20, var22) > var4) {
               var20 = Math.copySign(Math.floor(Math.abs(var16) / var6) * var6, var20);
               var22 = Math.copySign(Math.min(Math.abs(var22), Math.floor(Math.abs(var18) / var6) * var6), var22);
            }

            if (Math.hypot(var20, var22) > var4) {
               if (Math.abs(var20) >= Math.abs(var22)) {
                  var20 = Math.copySign(Math.max(0.0, Math.floor(Math.abs(var20) / var6) - 1.0) * var6, var20);
               } else {
                  var22 = Math.copySign(Math.max(0.0, Math.floor(Math.abs(var22) / var6) - 1.0) * var6, var22);
               }
            }

            return new brhuhhrnfmdkbcfahft.bkctflqpmnptkckehdv((float)(var0 + var20), (float)Math.clamp(var1 + var22, -90.0, 90.0));
         }
      } else {
         return null;
      }
   }

   private static double bxqaqxbggecehklvviz(double var0) {
      return (var0 % 360.0 + 540.0) % 360.0 - 180.0;
   }

   public record bkctflqpmnptkckehdv(float yaw, float pitch) {
   }
}
