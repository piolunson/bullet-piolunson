package com.bulletclient.client.ui;

public final class bxdxajmsfkjpujdopoo {
   public static final int bntztwvdiaelufnsaed = 300;
   public static final int beezodulewosjatfuhi = 88;
   public static final int bqilqjqzwwxilolihin = 300;
   public static final int blvtiewnixatlcwhrlq = 110;

   private bxdxajmsfkjpujdopoo() {
   }

   public static bxdxajmsfkjpujdopoo.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(boolean var0, int var1, int var2, double var3, double var5, double var7) {
      int var9 = var0 ? 300 : 300;
      int var10 = var0 ? 110 : 88;
      var1 = Math.max(1, var1);
      var2 = Math.max(1, var2);
      double var11 = Double.isFinite(var3) ? var3 : 0.0;
      double var13 = Double.isFinite(var5) ? var5 : 0.0;
      int var15 = 16 + (int)var11;
      int var16 = var2 - var10 - 36 + (int)var13;
      float var17 = Math.max(1.0E-4F, Math.min(3.0F, Math.min((float)var1 / var9, (float)var2 / var10)));
      float var18 = (float)Math.max(1.0E-4, Math.min(var17, Double.isFinite(var7) ? Math.max(1.0E-4, var7) : 1.0));
      float var19 = var15 + var9 * 0.5F - var9 * var18 * 0.5F;
      float var20 = var16 + var10 * 0.5F - var10 * var18 * 0.5F;
      float var21 = var19 + (float)(var11 - (int)var11);
      float var22 = var20 + (float)(var13 - (int)var13);
      float var23 = Math.max(0.0F, Math.min(Math.max(0.0F, var1 - var9 * var18), var21));
      float var24 = Math.max(0.0F, Math.min(Math.max(0.0F, var2 - var10 * var18), var22));
      return new bxdxajmsfkjpujdopoo.bkctflqpmnptkckehdv(var15, var16, var9, var10, var18, var17, var23, var24, var23 - var19, var24 - var20);
   }

   public record bkctflqpmnptkckehdv(int x, int y, int width, int height, float scale, float maxScale, float left, float top, float shiftX, float shiftY) {
   }
}
