package com.bulletclient.client.util;

public final class bpgdohrmawfvejvhjpy {
   private static final double brftdsizylpxhozfwoj = Math.sqrt(0.5);
   private static final double[] bjsfqpsyljmboddrppq = new double[]{
      1.0, brftdsizylpxhozfwoj, 0.0, -brftdsizylpxhozfwoj, -1.0, -brftdsizylpxhozfwoj, 0.0, brftdsizylpxhozfwoj, 1.0
   };
   private static final double[] bsiukdhjnqgrybemstc = new double[]{
      0.0, brftdsizylpxhozfwoj, 1.0, brftdsizylpxhozfwoj, 0.0, -brftdsizylpxhozfwoj, -1.0, -brftdsizylpxhozfwoj, 0.0
   };
   private static final double[][] bkmunpvraddqlxhtmop = new double[][]{
      {-0.25, 1.38, -0.25, 0.25, 1.88, 0.25},
      {-0.25, 0.69, -0.125, 0.25, 1.38, 0.125},
      {-0.45, 0.67, -0.125, -0.25, 1.36, 0.125},
      {0.25, 0.67, -0.125, 0.45, 1.36, 0.125},
      {-0.23, 0.03, -0.12, -0.015, 0.69, 0.12},
      {0.015, 0.03, -0.12, 0.23, 0.69, 0.12}
   };

   private bpgdohrmawfvejvhjpy() {
   }

   public static void bkctflqpmnptkckehdv(
      bgolqzmnimxmyfggbns var0,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1,
      double var2,
      double var4,
      double var6,
      double var8,
      long var10,
      int var12,
      int var13
   ) {
      var0.bupjcdexpmkvgzzrtxp();
      if (Double.isFinite(var2 + var4 + var6 + var8) && !(var4 <= 0.0) && !(var6 <= 0.0) && !(var2 < 0.0) && !(var2 >= var4)) {
         double var14 = bxdxajmsfkjpujdopoo(Math.min(1.0, var2 / 0.13)) * bxdxajmsfkjpujdopoo(Math.min(1.0, (var4 - var2) / 1.25));
         double var16 = bgolqzmnimxmyfggbns.bvgzgwrclrwtmyyzdmz((var2 - 0.12) / 2.65, 0.0, 1.0);
         double var18 = Math.pow(Math.sin(Math.PI * var16), 1.35);
         double var20 = 0.11 * var2 + 0.035 * Math.sin(var2 * 2.5);
         double var22 = var8 + 0.06 * Math.sin(var2 * 1.6);
         double var24 = var14 * Math.pow(1.0 - var18, 3.0);
         int var26 = bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var12, 0.97), var24 * 0.88);

         for (double[] var30 : bkmunpvraddqlxhtmop) {
            bkctflqpmnptkckehdv(var0, var30, var6, var22, var20, var26);
         }

         int var67 = var13 <= 0 ? 260 : (var13 == 1 ? 620 : 1000);

         for (int var68 = 0; var68 < var67; var68++) {
            long var69 = var10 + var68 * -7046029254386353131L;
            double var31 = bfagnvyzusedcvvwpho(var69);
            double var33 = bfagnvyzusedcvvwpho(var69 + 11L);
            double var35 = bfagnvyzusedcvvwpho(var69 + 29L);
            double[] var37 = bkmunpvraddqlxhtmop[var68 % bkmunpvraddqlxhtmop.length];
            double var38 = var37[0] + (var37[3] - var37[0]) * var31;
            double var40 = var37[1] + (var37[4] - var37[1]) * var33;
            double var42 = var37[2] + (var37[5] - var37[2]) * var35;
            switch (var68 / bkmunpvraddqlxhtmop.length % 6) {
               case 0:
                  var38 = var37[0];
                  break;
               case 1:
                  var38 = var37[3];
                  break;
               case 2:
                  var40 = var37[1];
                  break;
               case 3:
                  var40 = var37[4];
                  break;
               case 4:
                  var42 = var37[2];
                  break;
               default:
                  var42 = var37[5];
            }

            double var44 = bfagnvyzusedcvvwpho(var69 + 53L) * Math.PI * 2.0 + var2 * (0.12 + var31 * 0.16);
            double var46 = bfagnvyzusedcvvwpho(var69 + 71L) * 2.0 - 1.0;
            double var48 = Math.sqrt(Math.max(0.0, 1.0 - var46 * var46));
            double var50 = var18 * (0.25 + Math.pow(bfagnvyzusedcvvwpho(var69 + 97L), 0.4) * 1.25);
            double var52 = var38 + Math.cos(var44) * var48 * var50;
            double var54 = var40 + var46 * var50 + var18 * 0.22;
            double var56 = var42 + Math.sin(var44) * var48 * var50;
            double var58 = 0.68 + 0.32 * Math.sin(var2 * (8.0 + var31 * 11.0) + var33 * 25.0);
            double var60 = (0.0035 + Math.pow(var35, 2.8) * 0.021) * var6 * (1.0 + var18 * 0.35);
            double var62 = (var52 * Math.cos(var22) - var56 * Math.sin(var22)) * var6;
            double var64 = (var52 * Math.sin(var22) + var56 * Math.cos(var22)) * var6;
            int var66 = bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var12, 0.35 + var31 * 0.4), var14 * var58);
            bkctflqpmnptkckehdv(var0, var1, var62, var54 * var6 + var20, var64, var60, var66);
         }
      }
   }

   public static void bkctflqpmnptkckehdv(
      bgolqzmnimxmyfggbns var0, bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1, double var2, double var4, double var6, double var8, int var10
   ) {
      double var11 = var8 * 3.8;
      int var13 = bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var10, 0.0);
      int var14 = bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var10, 0.96), 0.88);

      for (int var15 = 0; var15 < 8; var15++) {
         double var16 = (var1.rightX() * bjsfqpsyljmboddrppq[var15] + var1.upX() * bsiukdhjnqgrybemstc[var15]) * var11;
         double var18 = (var1.rightY() * bjsfqpsyljmboddrppq[var15] + var1.upY() * bsiukdhjnqgrybemstc[var15]) * var11;
         double var20 = (var1.rightZ() * bjsfqpsyljmboddrppq[var15] + var1.upZ() * bsiukdhjnqgrybemstc[var15]) * var11;
         double var22 = (var1.rightX() * bjsfqpsyljmboddrppq[var15 + 1] + var1.upX() * bsiukdhjnqgrybemstc[var15 + 1]) * var11;
         double var24 = (var1.rightY() * bjsfqpsyljmboddrppq[var15 + 1] + var1.upY() * bsiukdhjnqgrybemstc[var15 + 1]) * var11;
         double var26 = (var1.rightZ() * bjsfqpsyljmboddrppq[var15 + 1] + var1.upZ() * bsiukdhjnqgrybemstc[var15 + 1]) * var11;
         var0.bkctflqpmnptkckehdv(var2, var4, var6, var14, var2 + var16, var4 + var18, var6 + var20, var13, var2 + var22, var4 + var24, var6 + var26, var13);
      }
   }

   private static void bkctflqpmnptkckehdv(bgolqzmnimxmyfggbns var0, double[] var1, double var2, double var4, double var6, int var8) {
      double[][] var9 = new double[8][3];
      double var10 = Math.cos(var4);
      double var12 = Math.sin(var4);

      for (int var14 = 0; var14 < 8; var14++) {
         double var15 = var1[(var14 & 1) == 0 ? 0 : 3] * var2;
         double var17 = var1[(var14 & 4) == 0 ? 2 : 5] * var2;
         var9[var14][0] = var15 * var10 - var17 * var12;
         var9[var14][1] = var1[(var14 & 2) == 0 ? 1 : 4] * var2 + var6;
         var9[var14][2] = var15 * var12 + var17 * var10;
      }

      bkctflqpmnptkckehdv(var0, var9, 0, 1, 3, 2, var8);
      bkctflqpmnptkckehdv(var0, var9, 5, 4, 6, 7, var8);
      bkctflqpmnptkckehdv(var0, var9, 4, 0, 2, 6, var8);
      bkctflqpmnptkckehdv(var0, var9, 1, 5, 7, 3, var8);
      bkctflqpmnptkckehdv(var0, var9, 2, 3, 7, 6, var8);
      bkctflqpmnptkckehdv(var0, var9, 4, 5, 1, 0, var8);
   }

   private static void bkctflqpmnptkckehdv(bgolqzmnimxmyfggbns var0, double[][] var1, int var2, int var3, int var4, int var5, int var6) {
      var0.bkctflqpmnptkckehdv(
         var1[var2][0],
         var1[var2][1],
         var1[var2][2],
         var6,
         var1[var3][0],
         var1[var3][1],
         var1[var3][2],
         var6,
         var1[var4][0],
         var1[var4][1],
         var1[var4][2],
         var6,
         var1[var5][0],
         var1[var5][1],
         var1[var5][2],
         var6
      );
   }

   private static double bfagnvyzusedcvvwpho(long var0) {
      var0 = (var0 ^ var0 >>> 30) * -4658895280553007687L;
      var0 = (var0 ^ var0 >>> 27) * -7723592293110705685L;
      return ((var0 ^ var0 >>> 31) >>> 11) * 1.110223E-16F;
   }

   private static double bxdxajmsfkjpujdopoo(double var0) {
      return var0 * var0 * (3.0 - 2.0 * var0);
   }
}
