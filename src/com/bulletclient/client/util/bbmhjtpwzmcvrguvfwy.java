package com.bulletclient.client.util;

public final class bbmhjtpwzmcvrguvfwy {
   private static final double bzupshngpztzxfdicwm = Math.PI * 2;

   private bbmhjtpwzmcvrguvfwy() {
   }

   public static void bkctflqpmnptkckehdv(
      bgolqzmnimxmyfggbns var0,
      bbmhjtpwzmcvrguvfwy.bkctflqpmnptkckehdv var1,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var2,
      double var3,
      double var5,
      double var7,
      double var9,
      int var11,
      int var12
   ) {
      var0.bupjcdexpmkvgzzrtxp();
      if (var1 != null
         && var2 != null
         && Double.isFinite(var3)
         && Double.isFinite(var5)
         && Double.isFinite(var7)
         && Double.isFinite(var9)
         && !(var3 <= 0.0)
         && !(var5 <= 0.0)
         && !(var3 > 4.0)
         && !(var5 > 8.0)
         && var11 >>> 24 != 0) {
         int var13 = var12 <= 0 ? 32 : (var12 >= 2 ? 64 : 48);
         var9 = bgolqzmnimxmyfggbns.bvgzgwrclrwtmyyzdmz(var9, 0.0, 1.5);
         switch (var1) {
            case ASCENSION:
               bkctflqpmnptkckehdv(var0, var2, var3, var5, var7, var9, var11, var13);
               break;
            case ORBIT_RINGS:
               benumylyzzmtucdkghr(var0, var2, var3, var5, var7, var9, var11, var13);
               break;
            case SPIRIT_SPIRAL:
               bfxqezogxjgsojjjzvw(var0, var2, var3, var5, var7, var9, var11, var13);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      bgolqzmnimxmyfggbns var0, bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1, double var2, double var4, double var6, double var8, int var10, int var11
   ) {
      double var12 = 1.0 + 0.025 * Math.sin(var6 * 2.0);
      bkctflqpmnptkckehdv(var0, var2 * var12, 0.035, 0.018, 0.0, 0.0, var6 * 0.3, var8, var10, var11);
      bkctflqpmnptkckehdv(var0, var2 * 1.2 * var12, 0.027, 0.01, 0.0, 0.0, -var6 * 0.2, var8, bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var10, 0.55), var11);
      int var14 = var11 / 3;

      for (int var15 = 0; var15 < var14; var15++) {
         double var16 = bxhalziuoxdqhqptgba(var6 * 0.23 + var15 * 0.61803398875);
         double var18 = (Math.PI * 2) * var15 / var14 + var6 * 0.1;
         double var20 = var2 * (0.88 + 0.1 * Math.sin(var15 * 2.7));
         double var22 = Math.cos(var18) * var20;
         double var24 = Math.sin(var18) * var20;
         double var26 = 0.05 + var16 * var4 * 0.78;
         double var28 = var4 * (0.18 + 0.15 * bxhalziuoxdqhqptgba(var15 * 0.37));
         double var30 = Math.sin(Math.PI * var16);
         int var32 = bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var10, 0.46 * var30 * var30);
         double var33 = var1.rightX();
         double var35 = var1.rightZ();
         double var37 = Math.hypot(var33, var35);
         if (var37 < 0.001) {
            var33 = Math.cos(var18);
            var35 = Math.sin(var18);
            var37 = 1.0;
         }

         var0.bkctflqpmnptkckehdv(
            var22,
            Math.max(0.045, var26 - var28),
            var24,
            var22,
            var26,
            var24,
            var33 / var37,
            0.0,
            var35 / var37,
            0.007 + 0.004 * bxhalziuoxdqhqptgba(var15 * 0.31),
            bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var32, 0.0),
            var32,
            var8
         );
         if ((var15 & 1) == 0) {
            var0.bkctflqpmnptkckehdv(var1, var22, var26, var24, 0.03, bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var10, var30 * 0.72), var8);
         }
      }
   }

   private static void benumylyzzmtucdkghr(
      bgolqzmnimxmyfggbns var0, bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1, double var2, double var4, double var6, double var8, int var10, int var11
   ) {
      for (int var12 = 0; var12 < 3; var12++) {
         double var13 = var12 == 0 ? 0.18 : (var12 == 1 ? 1.05 : -1.05);
         double var15 = var6 * 0.17 + var12 * (Math.PI * 2) / 3.0;
         double var17 = var6 * (var12 % 2 == 0 ? 1.1 : -0.9) + var12 * 2.1;
         double var19 = var2 * (1.1 + var12 * 0.04);
         bkctflqpmnptkckehdv(var0, var19, var4 * 0.51, 0.012, var13, var15, var17, var8, bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var10, 0.72), var11);
         double var21 = Math.cos(var17) * var19;
         double var23 = Math.sin(var17) * var19 * Math.sin(var13);
         double var25 = Math.sin(var17) * var19 * Math.cos(var13);
         var0.bkctflqpmnptkckehdv(
            var1,
            var21 * Math.cos(var15) - var25 * Math.sin(var15),
            var4 * 0.51 + var23,
            var21 * Math.sin(var15) + var25 * Math.cos(var15),
            0.09,
            bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var10, 0.25),
            var8
         );
      }
   }

   private static void bfxqezogxjgsojjjzvw(
      bgolqzmnimxmyfggbns var0, bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1, double var2, double var4, double var6, double var8, int var10, int var11
   ) {
      bkctflqpmnptkckehdv(var0, var2 * 0.93, 0.035, 0.011, 0.0, 0.0, var6 * 0.2, var8, bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var10, 0.4), var11);
      int var12 = var11 / 2;

      for (int var13 = 0; var13 < 2; var13++) {
         double var14 = var6 * 1.65 + var13 * Math.PI;

         for (int var16 = 0; var16 < var12; var16++) {
            double var17 = (double)var16 / (var12 - 1);
            double var19 = var14 - (1.0 - var17) * (Math.PI * 2) * 1.35;
            double var21 = var2 * (0.9 + 0.08 * Math.sin(var19 * 1.4));
            double var23 = var4 * (0.1 + 0.76 * var17) + 0.075 * Math.sin(var6 * 1.1 + var13 * Math.PI);
            double var25 = Math.cos(var19) * var21;
            double var27 = Math.sin(var19) * var21;
            int var29 = bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var10, 0.12 + 0.58 * var17);
            double var30 = var19 + 8.482300164692441 / (var12 - 1);
            double var32 = var2 * (0.9 + 0.08 * Math.sin(var30 * 1.4));
            if (var16 < var12 - 1) {
               var0.bkctflqpmnptkckehdv(
                  var25,
                  var23,
                  var27,
                  Math.cos(var30) * var32,
                  var23 + var4 * 0.76 / (var12 - 1),
                  Math.sin(var30) * var32,
                  var1.rightX(),
                  var1.rightY(),
                  var1.rightZ(),
                  0.021 * (0.4 + 0.6 * var17),
                  var29,
                  bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var10, 0.12 + 0.58 * (var16 + 1.0) / (var12 - 1)),
                  var8
               );
            }

            if (var16 == var12 - 1 || var16 % 4 == 0) {
               var0.bkctflqpmnptkckehdv(
                  var1, var25, var23, var27, var16 == var12 - 1 ? 0.115 : 0.039, bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var10, 0.18 + 0.7 * var17), var8
               );
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      bgolqzmnimxmyfggbns var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, int var15, int var16
   ) {
      double var17 = Math.cos(var9);
      double var19 = Math.sin(var9);
      double var21 = Math.cos(var7);
      double var23 = Math.sin(var7);

      for (int var25 = 0; var25 < var16; var25++) {
         double var26 = (Math.PI * 2) * var25 / var16;
         double var28 = (Math.PI * 2) * (var25 + 1) / var16;
         double var30 = 0.6 + 0.4 * Math.pow(0.5 + 0.5 * Math.cos(var26 - var11), 6.0);

         for (int var32 = 0; var32 < 4; var32++) {
            double var33 = var1 + bqvfnbleutdmpguxhqn(var32, var5, var13);
            double var35 = var1 + bqvfnbleutdmpguxhqn(var32 + 1, var5, var13);
            int var37 = bkctflqpmnptkckehdv(var15, var32, var30, var13);
            int var38 = bkctflqpmnptkckehdv(var15, var32 + 1, var30, var13);
            double var39 = Math.cos(var26) * var17 - Math.sin(var26) * var21 * var19;
            double var41 = Math.sin(var26) * var23;
            double var43 = Math.cos(var26) * var19 + Math.sin(var26) * var21 * var17;
            double var45 = Math.cos(var28) * var17 - Math.sin(var28) * var21 * var19;
            double var47 = Math.sin(var28) * var23;
            double var49 = Math.cos(var28) * var19 + Math.sin(var28) * var21 * var17;
            var0.bkctflqpmnptkckehdv(
               var39 * var33,
               var3 + var41 * var33,
               var43 * var33,
               var37,
               var39 * var35,
               var3 + var41 * var35,
               var43 * var35,
               var38,
               var45 * var35,
               var3 + var47 * var35,
               var49 * var35,
               var38,
               var45 * var33,
               var3 + var47 * var33,
               var49 * var33,
               var37
            );
         }
      }
   }

   private static double bqvfnbleutdmpguxhqn(int var0, double var1, double var3) {
      return switch (var0) {
         case 0 -> -var1 * (2.5 + var3 * 3.0);
         case 1 -> -var1;
         case 2 -> 0.0;
         case 3 -> var1;
         default -> var1 * (2.5 + var3 * 3.0);
      };
   }

   private static int bkctflqpmnptkckehdv(int var0, int var1, double var2, double var4) {
      return var1 == 0 || var1 == 4
         ? bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var0, 0.0)
         : (
            var1 == 2
               ? bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var0, 0.78), var2)
               : bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var0, var2 * (0.32 + 0.18 * var4))
         );
   }

   private static double bxhalziuoxdqhqptgba(double var0) {
      return var0 - Math.floor(var0);
   }

   public static enum bkctflqpmnptkckehdv {
      ASCENSION,
      ORBIT_RINGS,
      SPIRIT_SPIRAL;
   }
}
