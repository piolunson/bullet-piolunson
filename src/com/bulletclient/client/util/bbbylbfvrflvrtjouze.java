package com.bulletclient.client.util;

public final class bbbylbfvrflvrtjouze {
   private static final double[] bpzaucveoxbfovnttcs = new double[]{
      -1.0, -0.82, -0.66, -0.52, -0.4, -0.3, -0.22, -0.16, -0.12, -0.08, 0.0, 0.08, 0.12, 0.16, 0.22, 0.3, 0.4, 0.52, 0.66, 0.82, 1.0
   };
   private static final double[] bkwxmznofbfljtrjobc = bsqmubiszkclxkyjfzy();
   private static final double[] bkguhemjdcbypepymez = bedokliuacxdvmiafjv();

   private bbbylbfvrflvrtjouze() {
   }

   public static void bkctflqpmnptkckehdv(
      bgolqzmnimxmyfggbns var0, bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1, double var2, double var4, long var6, int var8, boolean var9
   ) {
      var0.bupjcdexpmkvgzzrtxp();
      if (Double.isFinite(var2 + var4) && !(var4 <= 0.0)) {
         double var10 = (var6 & 65535L) * 0.001;
         int[] var12 = new int[bpzaucveoxbfovnttcs.length];
         int[] var13 = new int[bpzaucveoxbfovnttcs.length];
         int[] var14 = new int[bpzaucveoxbfovnttcs.length];

         for (int var15 = 0; var15 < var12.length; var15++) {
            var12[var15] = bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var8, bkguhemjdcbypepymez[var15]) & 16777215;
         }

         bbbylbfvrflvrtjouze.bkctflqpmnptkckehdv var24 = barmyywqevseuzkmjfd(0.0, var4, var2, var10);
         bkctflqpmnptkckehdv(var13, var12, var8 >>> 24, var24.fade);

         for (int var16 = 1; var16 <= 96; var16++) {
            bbbylbfvrflvrtjouze.bkctflqpmnptkckehdv var17 = barmyywqevseuzkmjfd(var4 * var16 / 96.0, var4, var2, var10);
            bkctflqpmnptkckehdv(var14, var12, var8 >>> 24, var17.fade);

            for (int var18 = 0; var18 < bpzaucveoxbfovnttcs.length - 1; var18++) {
               double var19 = bpzaucveoxbfovnttcs[var18];
               double var21 = bpzaucveoxbfovnttcs[var18 + 1];
               var0.bkctflqpmnptkckehdv(
                  var24.x + var1.rightX() * var24.width * var19,
                  var24.y + var1.rightY() * var24.width * var19,
                  var24.z + var1.rightZ() * var24.width * var19,
                  var13[var18],
                  var24.x + var1.rightX() * var24.width * var21,
                  var24.y + var1.rightY() * var24.width * var21,
                  var24.z + var1.rightZ() * var24.width * var21,
                  var13[var18 + 1],
                  var17.x + var1.rightX() * var17.width * var21,
                  var17.y + var1.rightY() * var17.width * var21,
                  var17.z + var1.rightZ() * var17.width * var21,
                  var14[var18 + 1],
                  var17.x + var1.rightX() * var17.width * var19,
                  var17.y + var1.rightY() * var17.width * var19,
                  var17.z + var1.rightZ() * var17.width * var19,
                  var14[var18]
               );
            }

            var24 = var17;
            int[] var29 = var13;
            var13 = var14;
            var14 = var29;
         }

         bpgdohrmawfvejvhjpy.bkctflqpmnptkckehdv(var0, var1, 0.0, 0.035, 0.0, 0.065, var8);

         for (int var25 = 0; var25 < 6; var25++) {
            double var27 = var2 * 0.7 + var25 * Math.PI / 3.0 + var10;
            bkctflqpmnptkckehdv(var0, Math.cos(var27) * 0.23, 0.09 + 0.025 * Math.sin(var2 * 2.0 + var25), Math.sin(var27) * 0.23, 0.045, 0.085, var27, var8);
         }

         if (var9) {
            for (int var26 = 0; var26 < 36; var26++) {
               double var28 = bxlrbwggitbjmynjyzm(var26 * 0.61803398875 + var2 * 0.17);
               double var30 = var26 * 2.3999632297 + var2 * 0.75 + var10;
               double var31 = 0.1 + 0.22 * bxlrbwggitbjmynjyzm(var26 * 0.754877666);
               int var23 = bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var8, Math.sin(var28 * Math.PI) * 0.72);
               bpgdohrmawfvejvhjpy.bkctflqpmnptkckehdv(
                  var0,
                  var1,
                  Math.cos(var30) * var31,
                  var28 * Math.min(var4, 7.0),
                  Math.sin(var30) * var31,
                  0.007 + 0.007 * bxlrbwggitbjmynjyzm(var26 * 0.37),
                  var23
               );
               if (var26 % 3 == 0) {
                  bkctflqpmnptkckehdv(var0, Math.cos(var30) * var31, var28 * Math.min(var4, 7.0), Math.sin(var30) * var31, 0.014, 0.031, var30, var23);
               }
            }
         }
      }
   }

   private static bbbylbfvrflvrtjouze.bkctflqpmnptkckehdv barmyywqevseuzkmjfd(double var0, double var2, double var4, double var6) {
      double var8 = var0 / var2;
      double var10 = 0.48 + 0.52 * bxdxajmsfkjpujdopoo(Math.min(1.0, var8 * 8.0));
      double var12 = 0.45 * var10 * (1.0 + 0.08 * Math.sin(var0 * 0.8 - var4 * 1.1 + var6));
      double var14 = bxdxajmsfkjpujdopoo(Math.min(1.0, var0 * 3.0));
      double var16 = (0.024 * Math.sin(var0 * 2.1 + var4 * 2.0 + var6) + 0.009 * Math.sin(var0 * 7.3 - var4 * 3.0)) * var14;
      double var18 = 0.018 * Math.cos(var0 * 1.7 - var4 * 1.4 + var6) * var14;
      double var20 = bxdxajmsfkjpujdopoo(Math.min(1.0, var0 / 0.12)) * bxdxajmsfkjpujdopoo(Math.min(1.0, (var2 - var0) / Math.min(1.0, var2 * 0.12)));
      return new bbbylbfvrflvrtjouze.bkctflqpmnptkckehdv(var16, var0, var18, var12, var20);
   }

   private static void bkctflqpmnptkckehdv(bgolqzmnimxmyfggbns var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      for (int var14 = 0; var14 < 4; var14++) {
         double var15 = var11 + var14 * Math.PI * 0.5;
         double var17 = var15 + (Math.PI / 2);
         double var19 = var1 + Math.cos(var15) * var7;
         double var21 = var5 + Math.sin(var15) * var7;
         double var23 = var1 + Math.cos(var17) * var7;
         double var25 = var5 + Math.sin(var17) * var7;
         int var27 = bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var13, var14 == 0 ? 0.82 : (var14 == 1 ? 0.48 : 0.12));
         var0.bkctflqpmnptkckehdv(
            var1, var3 + var9, var5, bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var13, 0.95), var19, var3, var21, var27, var23, var3, var25, var27
         );
         var0.bkctflqpmnptkckehdv(var1, var3 - var9, var5, var13, var23, var3, var25, var27, var19, var3, var21, var27);
      }
   }

   private static double[] bsqmubiszkclxkyjfzy() {
      double[] var0 = new double[bpzaucveoxbfovnttcs.length];

      for (int var1 = 0; var1 < var0.length; var1++) {
         double var2 = Math.abs(bpzaucveoxbfovnttcs[var1]);
         if (!(var2 >= 1.0)) {
            double var4 = 0.52 * (Math.exp(-4.0 * var2 * var2) - Math.exp(-4.0)) / (1.0 - Math.exp(-4.0));
            var0[var1] = Math.min(1.0, Math.exp(-Math.pow(var2 / 0.2, 4.0)) + var4);
         }
      }

      return var0;
   }

   private static double[] bedokliuacxdvmiafjv() {
      double[] var0 = new double[bpzaucveoxbfovnttcs.length];

      for (int var1 = 0; var1 < var0.length; var1++) {
         double var2 = Math.abs(bpzaucveoxbfovnttcs[var1]);
         var0[var1] = var2 <= 0.12 ? 1.0 : Math.exp(-Math.pow((var2 - 0.12) / 0.18, 2.0));
      }

      return var0;
   }

   private static void bkctflqpmnptkckehdv(int[] var0, int[] var1, int var2, double var3) {
      for (int var5 = 0; var5 < var0.length; var5++) {
         var0[var5] = var1[var5] | (int)Math.round(var2 * (bkwxmznofbfljtrjobc[var5] * var3)) << 24;
      }
   }

   private static double bxdxajmsfkjpujdopoo(double var0) {
      return var0 * var0 * (3.0 - 2.0 * var0);
   }

   public static double buyqnnfipfccvsmjvwp(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2) ? Math.max(0.0, var0 - bgolqzmnimxmyfggbns.bvgzgwrclrwtmyyzdmz(var2, 0.0, 1.0)) / 20.0 : 0.0;
   }

   private static double bxlrbwggitbjmynjyzm(double var0) {
      return var0 - Math.floor(var0);
   }

   private record bkctflqpmnptkckehdv(double x, double y, double z, double width, double fade) {
   }
}
