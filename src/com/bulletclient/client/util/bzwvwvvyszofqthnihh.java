package com.bulletclient.client.util;

public final class bzwvwvvyszofqthnihh {
   private static final double benbiygjehzofxuyclm = Math.PI * 2;

   private bzwvwvvyszofqthnihh() {
   }

   public static void bkctflqpmnptkckehdv(
      bgolqzmnimxmyfggbns var0,
      bzwvwvvyszofqthnihh.bkctflqpmnptkckehdv var1,
      double var2,
      double var4,
      double var6,
      double var8,
      int var10,
      long var11,
      int var13
   ) {
      var0.bupjcdexpmkvgzzrtxp();
      if (var1 != null
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Double.isFinite(var6)
         && Double.isFinite(var8)
         && !(var2 <= 0.0)
         && !(var2 >= 1.0)
         && !(var4 <= 0.0)
         && !(var4 > 8.0)
         && !(var6 <= 0.0)
         && !(var6 > 0.5)
         && var10 >>> 24 != 0) {
         double var14 = bxdxajmsfkjpujdopoo(bgolqzmnimxmyfggbns.bvgzgwrclrwtmyyzdmz(var2 / 0.3, 0.0, 1.0));
         double var16 = bxdxajmsfkjpujdopoo(bgolqzmnimxmyfggbns.bvgzgwrclrwtmyyzdmz(var2 / 0.045, 0.0, 1.0)) * Math.pow(1.0 - var2, 1.15);
         int var18 = bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var10, var16);
         var8 = bgolqzmnimxmyfggbns.bvgzgwrclrwtmyyzdmz(var8, 0.0, 1.5);
         var13 = Math.max(24, Math.min(64, var13));
         switch (var1) {
            case ENERGY_FISSURES:
               bkctflqpmnptkckehdv(var0, var4, var6, var8, var18, var11, var14);
               bkctflqpmnptkckehdv(
                  var0,
                  0.05 + var4 * 0.33 * (1.0 - Math.pow(1.0 - var2, 3.0)),
                  var6 * 0.65,
                  var8,
                  bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var18, Math.pow(1.0 - var2, 3.0) * 0.65),
                  var13
               );
               break;
            case SHOCKWAVE:
               double var30 = 1.0 - Math.pow(1.0 - var2, 3.0);
               bkctflqpmnptkckehdv(var0, 0.06 + var4 * var30, var6, var8, var18, var13);
               if (var2 > 0.12) {
                  bkctflqpmnptkckehdv(
                     var0,
                     0.06 + var4 * 0.78 * (1.0 - Math.pow(1.0 - (var2 - 0.12) / 0.88, 3.0)),
                     var6 * 0.6,
                     var8,
                     bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var18, 0.55),
                     var13
                  );
               }
               break;
            case STARBURST:
               double var19 = 0.1 + var4 * (1.0 - Math.pow(1.0 - var2, 3.0));
               double var21 = Math.max(0.035, var19 - var4 * 0.38 * (1.0 - var2));

               for (int var23 = 0; var23 < 12; var23++) {
                  double var24 = (Math.PI * 2) * var23 / 12.0 + bvgzgwrclrwtmyyzdmz(var11, 0) * (Math.PI * 2);
                  double var26 = 0.76 + 0.24 * bvgzgwrclrwtmyyzdmz(var11, var23 + 1);
                  bkctflqpmnptkckehdv(
                     var0,
                     Math.cos(var24) * var21,
                     Math.sin(var24) * var21,
                     Math.cos(var24) * var19 * var26,
                     Math.sin(var24) * var19 * var26,
                     var6 * 0.65,
                     bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var18, 0.12),
                     var18,
                     var8
                  );
               }

               bkctflqpmnptkckehdv(var0, var19 * 0.8, var6 * 0.55, var8, bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var18, 0.6), var13);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(bgolqzmnimxmyfggbns var0, double var1, double var3, double var5, int var7, long var8, double var10) {
      byte var12 = 7;

      for (int var13 = 0; var13 < var12; var13++) {
         double var14 = (Math.PI * 2) * (var13 + bvgzgwrclrwtmyyzdmz(var8, var13 * 31) * 0.4) / var12;
         double var16 = var1 * (0.76 + 0.24 * bvgzgwrclrwtmyyzdmz(var8, var13 * 31 + 1));
         double var18 = Math.cos(var14) * 0.045;
         double var20 = Math.sin(var14) * 0.045;

         for (int var22 = 1; var22 <= 9; var22++) {
            double var23 = (var22 - 1.0) / 9.0;
            double var25 = var22 / 9.0;
            if (var10 <= var23) {
               break;
            }

            double var27 = var14 + (bvgzgwrclrwtmyyzdmz(var8, var13 * 31 + var22 + 2) - 0.5) * 0.32;
            double var29 = Math.cos(var27) * var16 * var25;
            double var31 = Math.sin(var27) * var16 * var25;
            double var33 = bgolqzmnimxmyfggbns.bvgzgwrclrwtmyyzdmz((var10 - var23) / (var25 - var23), 0.0, 1.0);
            double var35 = var18 + (var29 - var18) * var33;
            double var37 = var20 + (var31 - var20) * var33;
            double var39 = 1.0 - var25 * 0.7;
            bkctflqpmnptkckehdv(
               var0,
               var18,
               var20,
               var35,
               var37,
               var3 * var39,
               bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var7, 1.0 - var23 * 0.5),
               bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var7, 1.0 - var25 * 0.5),
               var5
            );
            if ((var22 == 4 || var22 == 6) && var33 >= 1.0) {
               double var41 = bvgzgwrclrwtmyyzdmz(var8, var13 * 31 + var22 + 15) < 0.5 ? -1.0 : 1.0;
               double var43 = var14 + var41 * (0.5 + bvgzgwrclrwtmyyzdmz(var8, var13 + var22) * 0.3);
               double var45 = var16 * 0.24 * bgolqzmnimxmyfggbns.bvgzgwrclrwtmyyzdmz((var10 - var25) * 4.0, 0.0, 1.0);
               double var47 = var29 + Math.cos(var43) * var45 * 0.55;
               double var49 = var31 + Math.sin(var43) * var45 * 0.55;
               bkctflqpmnptkckehdv(
                  var0,
                  var29,
                  var31,
                  var47,
                  var49,
                  var3 * var39 * 0.55,
                  bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var7, 0.65),
                  bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var7, 0.45),
                  var5
               );
               bkctflqpmnptkckehdv(
                  var0,
                  var47,
                  var49,
                  var29 + Math.cos(var43 + var41 * 0.25) * var45,
                  var31 + Math.sin(var43 + var41 * 0.25) * var45,
                  var3 * var39 * 0.35,
                  bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var7, 0.45),
                  bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var7, 0.08),
                  var5
               );
            }

            var18 = var29;
            var20 = var31;
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      bgolqzmnimxmyfggbns var0, double var1, double var3, double var5, double var7, double var9, int var11, int var12, double var13
   ) {
      double var15 = Math.hypot(var5 - var1, var7 - var3);
      if (!(var15 < 1.0E-4)) {
         var0.bkctflqpmnptkckehdv(var1, 0.0, var3, var5, 0.0, var7, -(var7 - var3) / var15, 0.0, (var5 - var1) / var15, var9, var11, var12, var13);
      }
   }

   private static void bkctflqpmnptkckehdv(bgolqzmnimxmyfggbns var0, double var1, double var3, double var5, int var7, int var8) {
      for (int var9 = 0; var9 < var8; var9++) {
         double var10 = (Math.PI * 2) * var9 / var8;
         double var12 = (Math.PI * 2) * (var9 + 1) / var8;
         double var14 = (var10 + var12) * 0.5;
         var0.bkctflqpmnptkckehdv(
            Math.cos(var10) * var1,
            0.0,
            Math.sin(var10) * var1,
            Math.cos(var12) * var1,
            0.0,
            Math.sin(var12) * var1,
            Math.cos(var14),
            0.0,
            Math.sin(var14),
            var3,
            var7,
            var7,
            var5
         );
      }
   }

   private static double bvgzgwrclrwtmyyzdmz(long var0, int var2) {
      long var3 = var0 + -7046029254386353131L * (var2 + 1L);
      var3 = (var3 ^ var3 >>> 30) * -4658895280553007687L;
      var3 = (var3 ^ var3 >>> 27) * -7723592293110705685L;
      return ((var3 ^ var3 >>> 31) >>> 11) * 1.110223E-16F;
   }

   private static double bxdxajmsfkjpujdopoo(double var0) {
      return var0 * var0 * (3.0 - 2.0 * var0);
   }

   public static enum bkctflqpmnptkckehdv {
      ENERGY_FISSURES,
      SHOCKWAVE,
      STARBURST;
   }
}
