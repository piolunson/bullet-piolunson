package com.bulletclient.client.util;

public final class bcebykedvxwksxbvczp {
   private bcebykedvxwksxbvczp() {
   }

   public static bcebykedvxwksxbvczp.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(int var0, int var1, int var2, int var3, int var4, double var5) {
      if (var0 >= 480 && var1 >= 180 && var2 >= 1 && var3 >= 1 && var4 >= 0) {
         if (!Double.isFinite(var5)) {
            var5 = 1.0;
         }

         short var7 = 248;
         int var8 = 16 + var3 * (4 + Math.min(24, var4));
         double var9 = Math.min(1.25 * Math.max(0.6, Math.min(1.4, var5)), Math.min(Math.min(320.0, var0 * 0.28) / var7, Math.min(240.0, var1 * 0.28) / var8));
         int var11 = (int)((var0 - var7 * var9 - 12.0) / var9);
         int var12 = (int)(Math.min(var1 * 0.55, var1 - var8 * var9 - 12.0) / var9);
         return new bcebykedvxwksxbvczp.bkctflqpmnptkckehdv((float)(var9 / var2), var11, var12, var7, var8);
      } else {
         return null;
      }
   }

   public record bkctflqpmnptkckehdv(float scale, int x, int y, int width, int height) {
   }
}
