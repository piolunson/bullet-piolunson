package com.bulletclient.client.util;

public final class bnjcsecaoskfwygvasg {
   public static final int bxmafzooeenxpqwbppz = 8;
   public static final int bogcnarppelsaqistcx = 0;
   public static final int bqgzwvrtmzjzcgqykfi = 1;
   public static final int bopiyvyztbtgtytbuvs = 2;
   public static final int biehcfecyyuztgmploi = 3;
   public static final int blsuovbsworeexxsirk = 4;
   public static final int bqbjmemlltfzccmdxfh = 5;
   public static final float bckfphnxlmokenuezbl = 0.05625F;
   private static final bnjcsecaoskfwygvasg.bkctflqpmnptkckehdv[] bezpuibewuygcbwlref = new bnjcsecaoskfwygvasg.bkctflqpmnptkckehdv[]{
      new bnjcsecaoskfwygvasg.bkctflqpmnptkckehdv(0.0F, 24.0F, 0.0F, 4.0F, benumylyzzmtucdkghr(-4.0F, 0.0F, -4.0F, 8.0F, 8.0F, 8.0F, 0.0F, 0.0F)),
      new bnjcsecaoskfwygvasg.bkctflqpmnptkckehdv(0.0F, 12.0F, 0.0F, 6.0F, benumylyzzmtucdkghr(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, 16.0F, 16.0F)),
      new bnjcsecaoskfwygvasg.bkctflqpmnptkckehdv(-6.0F, 24.0F, 0.0F, -6.0F, benumylyzzmtucdkghr(-2.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, 40.0F, 16.0F)),
      new bnjcsecaoskfwygvasg.bkctflqpmnptkckehdv(6.0F, 24.0F, 0.0F, -6.0F, benumylyzzmtucdkghr(-2.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, 32.0F, 48.0F)),
      new bnjcsecaoskfwygvasg.bkctflqpmnptkckehdv(-2.0F, 12.0F, 0.0F, -6.0F, benumylyzzmtucdkghr(-2.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.0F, 16.0F)),
      new bnjcsecaoskfwygvasg.bkctflqpmnptkckehdv(2.0F, 12.0F, 0.0F, -6.0F, benumylyzzmtucdkghr(-2.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, 16.0F, 48.0F))
   };

   private bnjcsecaoskfwygvasg() {
   }

   public static int bspeheozwwvxzwtistw() {
      return bezpuibewuygcbwlref.length;
   }

   public static bnjcsecaoskfwygvasg.bkctflqpmnptkckehdv bndngovepvzafusnezu(int var0) {
      return bezpuibewuygcbwlref[var0];
   }

   public static boolean bzujzkwqutjsgvveokp(double var0, double var2, double var4) {
      return Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Math.abs(var0) < 0.26
         && Math.abs(var4) < 0.26
         && var2 > 1.3
         && var2 < 1.87;
   }

   private static float[] benumylyzzmtucdkghr(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = var0 + var3;
      float var9 = var1 + var4;
      float var10 = var2 + var5;
      float[] var11 = new float[192];
      int var12 = 0;
      var12 = bkctflqpmnptkckehdv(
         var11,
         var12,
         new float[]{var8, var1, var2, var0, var1, var2, var0, var9, var2, var8, var9, var2},
         var6 + var5,
         var7 + var5,
         var3,
         var4,
         0.0F,
         0.0F,
         -1.0F
      );
      var12 = bkctflqpmnptkckehdv(
         var11,
         var12,
         new float[]{var0, var1, var10, var8, var1, var10, var8, var9, var10, var0, var9, var10},
         var6 + var5 + var3 + var5,
         var7 + var5,
         var3,
         var4,
         0.0F,
         0.0F,
         1.0F
      );
      var12 = bkctflqpmnptkckehdv(
         var11, var12, new float[]{var0, var1, var2, var0, var1, var10, var0, var9, var10, var0, var9, var2}, var6, var7 + var5, var5, var4, -1.0F, 0.0F, 0.0F
      );
      var12 = bkctflqpmnptkckehdv(
         var11,
         var12,
         new float[]{var8, var1, var10, var8, var1, var2, var8, var9, var2, var8, var9, var10},
         var6 + var5 + var3,
         var7 + var5,
         var5,
         var4,
         1.0F,
         0.0F,
         0.0F
      );
      var12 = bkctflqpmnptkckehdv(
         var11, var12, new float[]{var0, var9, var10, var8, var9, var10, var8, var9, var2, var0, var9, var2}, var6 + var5, var7, var3, var5, 0.0F, 1.0F, 0.0F
      );
      bkctflqpmnptkckehdv(
         var11,
         var12,
         new float[]{var0, var1, var2, var8, var1, var2, var8, var1, var10, var0, var1, var10},
         var6 + var5 + var3,
         var7,
         var3,
         var5,
         0.0F,
         -1.0F,
         0.0F
      );
      return var11;
   }

   private static int bkctflqpmnptkckehdv(
      float[] var0, int var1, float[] var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9
   ) {
      float[] var10 = new float[]{
         (var3 + var5) / 64.0F, (var4 + var6) / 64.0F, var3 / 64.0F, (var4 + var6) / 64.0F, var3 / 64.0F, var4 / 64.0F, (var3 + var5) / 64.0F, var4 / 64.0F
      };

      for (int var11 = 0; var11 < 4; var11++) {
         var0[var1++] = var2[var11 * 3];
         var0[var1++] = var2[var11 * 3 + 1];
         var0[var1++] = var2[var11 * 3 + 2];
         var0[var1++] = var10[var11 * 2];
         var0[var1++] = var10[var11 * 2 + 1];
         var0[var1++] = var7;
         var0[var1++] = var8;
         var0[var1++] = var9;
      }

      return var1;
   }

   public record bkctflqpmnptkckehdv(float pivotX, float pivotY, float pivotZ, float centerY, float[] vertices) {
   }
}
