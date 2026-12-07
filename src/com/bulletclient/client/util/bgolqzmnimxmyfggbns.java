package com.bulletclient.client.util;

import java.util.function.DoubleBinaryOperator;

public final class bgolqzmnimxmyfggbns {
   public static final int bycpbnslfdehtxduasa = 8192;
   private final float[] bjiauemotsonpcxgqac = new float[73728];
   private final int[] bmgqwhjnypzokjoznix = new int[24576];
   private int triangles;

   public void bupjcdexpmkvgzzrtxp() {
      this.triangles = 0;
   }

   public int size() {
      return this.triangles;
   }

   public float[] xyz() {
      return this.bjiauemotsonpcxgqac;
   }

   public int[] colors() {
      return this.bmgqwhjnypzokjoznix;
   }

   public void bkctflqpmnptkckehdv(DoubleBinaryOperator var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < this.triangles; var3++) {
         int var4 = var3 * 9;
         double var5 = var1.applyAsDouble(this.bjiauemotsonpcxgqac[var4], this.bjiauemotsonpcxgqac[var4 + 2]);
         double var7 = var1.applyAsDouble(this.bjiauemotsonpcxgqac[var4 + 3], this.bjiauemotsonpcxgqac[var4 + 5]);
         double var9 = var1.applyAsDouble(this.bjiauemotsonpcxgqac[var4 + 6], this.bjiauemotsonpcxgqac[var4 + 8]);
         double var11 = var1.applyAsDouble(
            (this.bjiauemotsonpcxgqac[var4] + this.bjiauemotsonpcxgqac[var4 + 3] + this.bjiauemotsonpcxgqac[var4 + 6]) / 3.0,
            (this.bjiauemotsonpcxgqac[var4 + 2] + this.bjiauemotsonpcxgqac[var4 + 5] + this.bjiauemotsonpcxgqac[var4 + 8]) / 3.0
         );
         if (Double.isFinite(var5 + var7 + var9 + var11)
            && Double.isFinite(
               var1.applyAsDouble(
                  (this.bjiauemotsonpcxgqac[var4] + this.bjiauemotsonpcxgqac[var4 + 3]) * 0.5,
                  (this.bjiauemotsonpcxgqac[var4 + 2] + this.bjiauemotsonpcxgqac[var4 + 5]) * 0.5
               )
            )
            && Double.isFinite(
               var1.applyAsDouble(
                  (this.bjiauemotsonpcxgqac[var4 + 3] + this.bjiauemotsonpcxgqac[var4 + 6]) * 0.5,
                  (this.bjiauemotsonpcxgqac[var4 + 5] + this.bjiauemotsonpcxgqac[var4 + 8]) * 0.5
               )
            )
            && Double.isFinite(
               var1.applyAsDouble(
                  (this.bjiauemotsonpcxgqac[var4 + 6] + this.bjiauemotsonpcxgqac[var4]) * 0.5,
                  (this.bjiauemotsonpcxgqac[var4 + 8] + this.bjiauemotsonpcxgqac[var4 + 2]) * 0.5
               )
            )
            && !(Math.max(var5, Math.max(var7, var9)) - Math.min(var5, Math.min(var7, var9)) > 0.65)) {
            int var13 = var2 * 9;
            if (var13 != var4) {
               System.arraycopy(this.bjiauemotsonpcxgqac, var4, this.bjiauemotsonpcxgqac, var13, 9);
               System.arraycopy(this.bmgqwhjnypzokjoznix, var3 * 3, this.bmgqwhjnypzokjoznix, var2 * 3, 3);
            }

            this.bjiauemotsonpcxgqac[var13 + 1] = (float)var5;
            this.bjiauemotsonpcxgqac[var13 + 4] = (float)var7;
            this.bjiauemotsonpcxgqac[var13 + 7] = (float)var9;
            var2++;
         }
      }

      this.triangles = var2;
   }

   public void bkctflqpmnptkckehdv(
      double var1, double var3, double var5, int var7, double var8, double var10, double var12, int var14, double var15, double var17, double var19, int var21
   ) {
      if (this.triangles < 8192
         && (var7 | var14 | var21) >>> 24 != 0
         && bdyoawrbljahdmcyqqi(var1, var3, var5)
         && bdyoawrbljahdmcyqqi(var8, var10, var12)
         && bdyoawrbljahdmcyqqi(var15, var17, var19)) {
         int var22 = this.triangles * 9;
         int var23 = this.triangles * 3;
         this.bjiauemotsonpcxgqac[var22] = (float)var1;
         this.bjiauemotsonpcxgqac[var22 + 1] = (float)var3;
         this.bjiauemotsonpcxgqac[var22 + 2] = (float)var5;
         this.bjiauemotsonpcxgqac[var22 + 3] = (float)var8;
         this.bjiauemotsonpcxgqac[var22 + 4] = (float)var10;
         this.bjiauemotsonpcxgqac[var22 + 5] = (float)var12;
         this.bjiauemotsonpcxgqac[var22 + 6] = (float)var15;
         this.bjiauemotsonpcxgqac[var22 + 7] = (float)var17;
         this.bjiauemotsonpcxgqac[var22 + 8] = (float)var19;
         this.bmgqwhjnypzokjoznix[var23] = var7;
         this.bmgqwhjnypzokjoznix[var23 + 1] = var14;
         this.bmgqwhjnypzokjoznix[var23 + 2] = var21;
         this.triangles++;
      }
   }

   public void bkctflqpmnptkckehdv(
      double var1,
      double var3,
      double var5,
      int var7,
      double var8,
      double var10,
      double var12,
      int var14,
      double var15,
      double var17,
      double var19,
      int var21,
      double var22,
      double var24,
      double var26,
      int var28
   ) {
      this.bkctflqpmnptkckehdv(var1, var3, var5, var7, var8, var10, var12, var14, var15, var17, var19, var21);
      this.bkctflqpmnptkckehdv(var1, var3, var5, var7, var15, var17, var19, var21, var22, var24, var26, var28);
   }

   public void bkctflqpmnptkckehdv(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      int var21,
      int var22,
      double var23
   ) {
      double var25 = var19 * 0.5;
      double var27 = var25 * (2.2 + var23 * 2.4);
      this.bkctflqpmnptkckehdv(
         var1,
         var3,
         var5,
         var7,
         var9,
         var11,
         var13,
         var15,
         var17,
         -var27,
         -var25,
         bgwhwihbukxgcmfkmlw(var21, 0.0),
         bgwhwihbukxgcmfkmlw(var21, 0.3 * var23),
         bgwhwihbukxgcmfkmlw(var22, 0.0),
         bgwhwihbukxgcmfkmlw(var22, 0.3 * var23)
      );
      this.bkctflqpmnptkckehdv(
         var1,
         var3,
         var5,
         var7,
         var9,
         var11,
         var13,
         var15,
         var17,
         -var25,
         0.0,
         bgwhwihbukxgcmfkmlw(var21, 0.6),
         btewvctgzwuxdhjclwb(var21, 0.72),
         bgwhwihbukxgcmfkmlw(var22, 0.6),
         btewvctgzwuxdhjclwb(var22, 0.72)
      );
      this.bkctflqpmnptkckehdv(
         var1,
         var3,
         var5,
         var7,
         var9,
         var11,
         var13,
         var15,
         var17,
         0.0,
         var25,
         btewvctgzwuxdhjclwb(var21, 0.72),
         bgwhwihbukxgcmfkmlw(var21, 0.6),
         btewvctgzwuxdhjclwb(var22, 0.72),
         bgwhwihbukxgcmfkmlw(var22, 0.6)
      );
      this.bkctflqpmnptkckehdv(
         var1,
         var3,
         var5,
         var7,
         var9,
         var11,
         var13,
         var15,
         var17,
         var25,
         var27,
         bgwhwihbukxgcmfkmlw(var21, 0.3 * var23),
         bgwhwihbukxgcmfkmlw(var21, 0.0),
         bgwhwihbukxgcmfkmlw(var22, 0.3 * var23),
         bgwhwihbukxgcmfkmlw(var22, 0.0)
      );
   }

   private void bkctflqpmnptkckehdv(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      int var23,
      int var24,
      int var25,
      int var26
   ) {
      this.bkctflqpmnptkckehdv(
         var1 + var13 * var19,
         var3 + var15 * var19,
         var5 + var17 * var19,
         var23,
         var1 + var13 * var21,
         var3 + var15 * var21,
         var5 + var17 * var21,
         var24,
         var7 + var13 * var21,
         var9 + var15 * var21,
         var11 + var17 * var21,
         var26,
         var7 + var13 * var19,
         var9 + var15 * var19,
         var11 + var17 * var19,
         var25
      );
   }

   public void bkctflqpmnptkckehdv(bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1, double var2, double var4, double var6, double var8, int var10, double var11) {
      for (int var13 = 0; var13 < 3; var13++) {
         double var14 = var13 == 0 ? 0.0 : (var13 == 1 ? 0.24 : 0.52);
         double var16 = var13 == 0 ? 0.24 : (var13 == 1 ? 0.52 : 1.0);
         int var18 = var13 == 0 ? btewvctgzwuxdhjclwb(var10, 0.9) : (var13 == 1 ? var10 : bgwhwihbukxgcmfkmlw(var10, 0.2 * var11));
         int var19 = var13 == 0 ? var10 : (var13 == 1 ? bgwhwihbukxgcmfkmlw(var10, 0.2 * var11) : bgwhwihbukxgcmfkmlw(var10, 0.0));

         for (int var20 = 0; var20 < 8; var20++) {
            double var21 = (Math.PI / 4) * var20;
            double var23 = (Math.PI / 4) * (var20 + 1);
            double var25 = var1.rightX() * Math.cos(var21) + var1.upX() * Math.sin(var21);
            double var27 = var1.rightY() * Math.cos(var21) + var1.upY() * Math.sin(var21);
            double var29 = var1.rightZ() * Math.cos(var21) + var1.upZ() * Math.sin(var21);
            double var31 = var1.rightX() * Math.cos(var23) + var1.upX() * Math.sin(var23);
            double var33 = var1.rightY() * Math.cos(var23) + var1.upY() * Math.sin(var23);
            double var35 = var1.rightZ() * Math.cos(var23) + var1.upZ() * Math.sin(var23);
            this.bkctflqpmnptkckehdv(
               var2 + var25 * var8 * var14,
               var4 + var27 * var8 * var14,
               var6 + var29 * var8 * var14,
               var18,
               var2 + var25 * var8 * var16,
               var4 + var27 * var8 * var16,
               var6 + var29 * var8 * var16,
               var19,
               var2 + var31 * var8 * var16,
               var4 + var33 * var8 * var16,
               var6 + var35 * var8 * var16,
               var19,
               var2 + var31 * var8 * var14,
               var4 + var33 * var8 * var14,
               var6 + var35 * var8 * var14,
               var18
            );
         }
      }
   }

   public static int bgwhwihbukxgcmfkmlw(int var0, double var1) {
      return var0 & 16777215 | (int)Math.round((var0 >>> 24) * bvgzgwrclrwtmyyzdmz(var1, 0.0, 1.0)) << 24;
   }

   public static int btewvctgzwuxdhjclwb(int var0, double var1) {
      double var3 = bvgzgwrclrwtmyyzdmz(var1, 0.0, 1.0);
      int var5 = (int)Math.round((var0 >> 16 & 0xFF) * (1.0 - var3) + 255.0 * var3);
      int var6 = (int)Math.round((var0 >> 8 & 0xFF) * (1.0 - var3) + 255.0 * var3);
      int var7 = (int)Math.round((var0 & 0xFF) * (1.0 - var3) + 255.0 * var3);
      return var0 & 0xFF000000 | var5 << 16 | var6 << 8 | var7;
   }

   public static double bvgzgwrclrwtmyyzdmz(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   private static boolean bdyoawrbljahdmcyqqi(double var0, double var2, double var4) {
      return Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4) && Math.abs(var0) < 64.0 && Math.abs(var2) < 64.0 && Math.abs(var4) < 64.0;
   }
}
