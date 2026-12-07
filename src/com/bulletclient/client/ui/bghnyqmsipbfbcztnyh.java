package com.bulletclient.client.ui;

public final class bghnyqmsipbfbcztnyh {
   private static final float bzeijpmmtrunacfuyil = 2.0F;
   private static final float bxdmndpmqnqpkrndrrx = 0.5F;
   private static final float bfejcjlighitklutvvn = 1.5F;

   private bghnyqmsipbfbcztnyh() {
   }

   static float bdweqfedteebsuatzjt(float var0) {
      return Float.isFinite(var0) ? Math.max(0.5F, Math.min(1.5F, var0)) : 1.0F;
   }

   public static float bkctflqpmnptkckehdv(float var0, double var1) {
      if (Double.isFinite(var1) && var1 != 0.0) {
         double var3 = Math.max(-10.0, Math.min(10.0, var1));
         return bdweqfedteebsuatzjt((float)(var0 * Math.pow(1.1, var3)));
      } else {
         return var0;
      }
   }

   public static float bkctflqpmnptkckehdv(double var0, float var2, int var3, int var4, int var5, int var6) {
      float var7 = (var0 <= 2.0 ? 1.0F : (float)(2.0 / var0)) * var2;
      if (var3 > 0 && var4 > 0) {
         float var8 = Math.min((float)var3 / var5, (float)var4 / var6);
         return Math.max(0.001F, Math.min(var7, Math.nextDown(var8)));
      } else {
         return var7;
      }
   }

   public static int brtrqdjaojhkiehriqq(int var0, int var1, int var2, int var3, int var4) {
      int var5 = (var0 - var1) / 2;
      if (var2 == 0) {
         return var5;
      } else {
         int var6 = var0 - var3 - var2 - var4 - var1;
         return Math.max(var3, Math.min(var5, var6));
      }
   }
}
