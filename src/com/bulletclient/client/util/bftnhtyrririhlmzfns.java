package com.bulletclient.client.util;

public final class bftnhtyrririhlmzfns {
   private static final int bjkswwnlhtxalainuyi = 250;
   private static final int bhngpvblcylnrswdhzr = 112;
   private static final double[][] bausfgyoamhbbcirqmy = new double[][]{
      {0.0, 1.65, 0.225, 0.225, 0.21},
      {0.0, 1.15, 0.23, 0.29, 0.12},
      {-0.31, 1.12, 0.095, 0.29, 0.1},
      {0.31, 1.12, 0.095, 0.29, 0.1},
      {-0.115, 0.38, 0.105, 0.38, 0.11},
      {0.115, 0.38, 0.105, 0.38, 0.11}
   };

   private bftnhtyrririhlmzfns() {
   }

   public static String[] bjmgdewlwmelijbjdhk() {
      return new String[]{
         bftnhtyrririhlmzfns.bkctflqpmnptkckehdv.LIGHTNING.label(),
         bftnhtyrririhlmzfns.bkctflqpmnptkckehdv.PARTICLES.label(),
         bftnhtyrririhlmzfns.bkctflqpmnptkckehdv.DRIFT.label()
      };
   }

   public static bftnhtyrririhlmzfns.bkctflqpmnptkckehdv bqzgxoombcalwexoifg(String var0) {
      for (bftnhtyrririhlmzfns.bkctflqpmnptkckehdv var4 : bftnhtyrririhlmzfns.bkctflqpmnptkckehdv.values()) {
         if (var4.label().equals(var0)) {
            return var4;
         }
      }

      return bftnhtyrririhlmzfns.bkctflqpmnptkckehdv.LIGHTNING;
   }

   public static void bkctflqpmnptkckehdv(
      bftnhtyrririhlmzfns.benumylyzzmtucdkghr var0,
      bftnhtyrririhlmzfns.bkctflqpmnptkckehdv var1,
      boolean var2,
      double var3,
      double var5,
      double var7,
      double var9,
      long var11,
      int var13,
      int var14
   ) {
      var0.bupjcdexpmkvgzzrtxp();
      if (var1 != null && Double.isFinite(var3 + var5 + var7 + var9) && !(var3 < 0.0) && !(var5 <= 0.0) && !(var3 >= var5) && !(var7 <= 0.0) && !(var7 > 8.0)) {
         double var15 = bxdxajmsfkjpujdopoo(var3 / 0.055) * bxdxajmsfkjpujdopoo((var5 - var3) / Math.min(0.65, var5 * 0.4));
         int var17 = bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var13, var15);
         if (var17 >>> 24 != 0) {
            switch (var1) {
               case LIGHTNING:
                  benumylyzzmtucdkghr(var0, var3, var5, var7, var11, var17, var14);
                  break;
               case PARTICLES:
                  bkctflqpmnptkckehdv(var0, var2, var3, var5, var7, var9, var11, var17, var14);
                  break;
               case DRIFT:
                  bkctflqpmnptkckehdv(var0, var3 / var5, var7, var9, var11, var17, var14);
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(bftnhtyrririhlmzfns.benumylyzzmtucdkghr var0, double var1, double var3, double var5, long var7, int var9, int var10) {
      int var11 = var10 <= 0 ? 9 : (var10 == 1 ? 13 : 17);

      for (int var12 = 0; var12 < 3; var12++) {
         for (int var13 = 0; var13 < var11; var13++) {
            double var14 = (double)var13 / (var11 - 1);
            bceshbgawqaxmizvrdy.bkctflqpmnptkckehdv var16 = bceshbgawqaxmizvrdy.bkctflqpmnptkckehdv(var1, var3, var5, var7, var12, var14);
            int var17 = bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var9, var14 * 0.58), var16.opacity() * 0.61);
            var0.bkctflqpmnptkckehdv(var16.x(), var16.y(), var16.z(), var16.diameter(), var17);
            if (var13 == var11 - 1) {
               var0.bkctflqpmnptkckehdv(
                  var16.x(),
                  var16.y(),
                  var16.z(),
                  var16.diameter() * 0.45,
                  bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var9, 0.78), 0.93)
               );
            }
         }
      }
   }

   private static void benumylyzzmtucdkghr(bftnhtyrririhlmzfns.benumylyzzmtucdkghr var0, double var1, double var3, double var5, long var7, int var9, int var10) {
      int var11 = var10 <= 0 ? 48 : (var10 == 1 ? 76 : 112);
      double var12 = Math.exp(-var1 / var3 * 4.5);
      int var14 = bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var9, 0.16), 0.43 * var12);
      if (var14 >>> 24 != 0) {
         double var15 = 0.38 * Math.sqrt(1.7857142857142858);
         double var17 = 0.0;
         double var19 = 0.0;
         int var21 = 0;

         for (int var22 = 0; var22 < 112; var22++) {
            long var23 = var7 + var22 * -7046029254386353131L;
            var17 += bnfiksxhvqhbkefhdec(var23) * var15;
            var19 += bnfiksxhvqhbkefhdec(var23 + 37L) * var15;
            int var25 = var22 + 1;
            if (var25 * var11 / 112 != var21) {
               var21++;
               double var26 = var25 / 112.0;
               double var28 = 0.26 * var26 * Math.sin(var1 * 9.0 + var26 * 13.0);
               var0.bkctflqpmnptkckehdv((var17 + var28) * var5, 50.0 * var26 * var5, var19 * var5, (2.0 + 5.0 * var26) * var5, var14);
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      bftnhtyrririhlmzfns.benumylyzzmtucdkghr var0, boolean var1, double var2, double var4, double var6, double var8, long var10, int var12, int var13
   ) {
      int var14 = var13 <= 0 ? 88 : (var13 == 1 ? 152 : 250);
      double var15 = Math.sin(var8);
      double var17 = Math.cos(var8);
      double var19 = -Math.expm1(-var2 * 2.3);
      int var21 = bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var12, 0.48);

      for (int var22 = 0; var22 < var14; var22++) {
         int var23 = var22 * 250 / var14;
         double var24 = (var23 + 0.5) / 250.0;
         int var26 = var24 < 0.1 ? 0 : (var24 < 0.35 ? 1 : Math.min(5, 2 + (int)((var24 - 0.35) * 6.153846153846153)));
         double[] var27 = bausfgyoamhbbcirqmy[var26];
         long var28 = var10 + var23 * -7046029254386353131L;
         double var30 = var27[0] + var27[2] * bnfiksxhvqhbkefhdec(var28);
         double var32 = var27[1] + var27[3] * bnfiksxhvqhbkefhdec(var28 + 7L);
         double var34 = var27[4] * bnfiksxhvqhbkefhdec(var28 + 17L);
         var30 += (var30 * 0.56 + bnfiksxhvqhbkefhdec(var28 + 19L) * 0.88) * var19;
         var34 += bnfiksxhvqhbkefhdec(var28 + 31L) * var19 * 0.96;
         if (var1) {
            var32 += bfagnvyzusedcvvwpho(var28 + 41L) * 0.68 * var2 - 1.15 * var2 * var2;
         } else {
            var32 += (0.24 + bnfiksxhvqhbkefhdec(var28 + 41L) * 0.66) * var19;
         }

         double var36 = (var30 * var17 - var34 * var15) * var6;
         double var38 = (var30 * var15 + var34 * var17) * var6;
         double var40 = Math.max(0.025, var32) * var6;
         double var42 = var4 * (0.56 + 0.44 * bfagnvyzusedcvvwpho(var28 + 67L));
         double var44 = (0.66 + 0.34 * bfagnvyzusedcvvwpho(var28 + 53L)) * bxdxajmsfkjpujdopoo((var42 - var2) / Math.min(0.6, var42 * 0.45));
         var0.bkctflqpmnptkckehdv(var36, var40, var38, 0.5 * var6, bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var12, 0.17 * var44));
         var0.bkctflqpmnptkckehdv(var36, var40, var38, (0.078 + 0.045 * var44) * var6, bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var21, 0.93 * var44));
      }
   }

   private static double bnfiksxhvqhbkefhdec(long var0) {
      return bfagnvyzusedcvvwpho(var0) * 2.0 - 1.0;
   }

   private static double bfagnvyzusedcvvwpho(long var0) {
      var0 = (var0 ^ var0 >>> 30) * -4658895280553007687L;
      var0 = (var0 ^ var0 >>> 27) * -7723592293110705685L;
      return ((var0 ^ var0 >>> 31) >>> 11) * 1.110223E-16F;
   }

   private static double bxdxajmsfkjpujdopoo(double var0) {
      double var2 = Math.clamp(var0, 0.0, 1.0);
      return var2 * var2 * (3.0 - 2.0 * var2);
   }

   public static final class benumylyzzmtucdkghr {
      private final float[] bnaedqpnjsgxkqtzeqm = new float[2000];
      private final int[] bgrhlalzjyfuoctnrcb = new int[500];
      private int bjjgvjuycdfylyejgkz;

      public float[] bpiyjlqzrzyppghhxxb() {
         return this.bnaedqpnjsgxkqtzeqm;
      }

      public int[] colors() {
         return this.bgrhlalzjyfuoctnrcb;
      }

      public int count() {
         return this.bjjgvjuycdfylyejgkz;
      }

      public void bupjcdexpmkvgzzrtxp() {
         this.bjjgvjuycdfylyejgkz = 0;
      }

      private void bkctflqpmnptkckehdv(double var1, double var3, double var5, double var7, int var9) {
         if (var9 >>> 24 != 0) {
            int var10 = this.bjjgvjuycdfylyejgkz * 4;
            this.bnaedqpnjsgxkqtzeqm[var10] = (float)var1;
            this.bnaedqpnjsgxkqtzeqm[var10 + 1] = (float)var3;
            this.bnaedqpnjsgxkqtzeqm[var10 + 2] = (float)var5;
            this.bnaedqpnjsgxkqtzeqm[var10 + 3] = (float)var7;
            this.bgrhlalzjyfuoctnrcb[this.bjjgvjuycdfylyejgkz++] = var9;
         }
      }
   }

   public static enum bkctflqpmnptkckehdv {
      LIGHTNING("Lightning"),
      PARTICLES("Particles"),
      DRIFT("Drift");

      private final String label;

      private bkctflqpmnptkckehdv(String var3) {
         this.label = var3;
      }

      public String label() {
         return this.label;
      }
   }
}
