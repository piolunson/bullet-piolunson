package com.bulletclient.client.util;

public final class bwsrjvjsfweibunzlcu {
   private bwsrjvjsfweibunzlcu() {
   }

   public static void bkctflqpmnptkckehdv(bgolqzmnimxmyfggbns var0, bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1, double var2, double var4, long var6, int var8) {
      var0.bupjcdexpmkvgzzrtxp();
      if (var1 != null
         && Double.isFinite(var2)
         && !(var2 < 0.0)
         && !(var2 >= 1.0)
         && Double.isFinite(var4)
         && !(var4 <= 0.0)
         && !(var4 > 8.0)
         && var8 >>> 24 != 0) {
         double var9 = 1.0 - Math.pow(1.0 - var2, 3.0);
         double var11 = (1.0 - var2) * (1.0 - var2);
         double var13 = (var6 & 65535L) * 3.7E-4;
         bpgdohrmawfvejvhjpy.bkctflqpmnptkckehdv(
            var0, var1, 0.0, var4 * 0.06, 0.0, var4 * (0.2 + 0.26 * var9), bfxqezogxjgsojjjzvw(var8, 1.0, var11 * var11 * 0.46)
         );
         byte var15 = 10;

         for (int var16 = 0; var16 < var15; var16++) {
            double var17 = var13 + var16 * Math.PI * 2.0 / var15 + 0.32 * var9;
            double var19 = var4 * (0.12 + 0.72 * var9);
            double var21 = Math.cos(var17) * var19;
            double var23 = Math.sin(var17) * var19;
            double var25 = var4 * (0.06 + 0.34 * Math.sin(var16 * 2.4 + var13) * var9);
            double var27 = var4 * (0.055 + 0.055 * Math.sin(var16 * 1.7 + 0.9) * Math.sin(var16 * 1.7 + 0.9)) * (1.0 - 0.6 * var2);
            double var29 = var27 * 0.42;
            double var31 = Math.cos(var17);
            double var33 = Math.sin(var17);
            double var35 = -var33;
            double var37 = var31;
            int var39 = bfxqezogxjgsojjjzvw(var8, 1.0, var11);
            int var40 = bfxqezogxjgsojjjzvw(var8, 0.65, var11);
            int var41 = bfxqezogxjgsojjjzvw(var8, 0.27, var11);

            for (int var42 = 0; var42 < 4; var42++) {
               int var43 = var42 + 1 & 3;
               double var44 = var42 == 0 ? 1.0 : (var42 == 2 ? -1.0 : 0.0);
               double var46 = var42 == 1 ? 1.0 : (var42 == 3 ? -1.0 : 0.0);
               double var48 = var43 == 0 ? 1.0 : (var43 == 2 ? -1.0 : 0.0);
               double var50 = var43 == 1 ? 1.0 : (var43 == 3 ? -1.0 : 0.0);
               double var52 = var21 + var35 * var44 * var29;
               double var54 = var25 + var46 * var29;
               double var56 = var23 + var37 * var44 * var29;
               double var58 = var21 + var35 * var48 * var29;
               double var60 = var25 + var50 * var29;
               double var62 = var23 + var37 * var48 * var29;
               int var64 = (var42 & 1) == 0 ? var39 : var40;
               var0.bkctflqpmnptkckehdv(var21 + var31 * var27, var25, var23 + var33 * var27, var64, var52, var54, var56, var64, var58, var60, var62, var40);
               var0.bkctflqpmnptkckehdv(
                  var21 - var31 * var27 * 0.75, var25, var23 - var33 * var27 * 0.75, var41, var58, var60, var62, var40, var52, var54, var56, var41
               );
            }

            bpgdohrmawfvejvhjpy.bkctflqpmnptkckehdv(var0, var1, var21, var25, var23, var27 * 2.8, bfxqezogxjgsojjjzvw(var8, 0.9, var11 * 0.32));
         }
      }
   }

   private static int bfxqezogxjgsojjjzvw(int var0, double var1, double var3) {
      int var5 = (int)Math.round((var0 >>> 24) * Math.max(0.0, Math.min(1.0, var3)));
      int var6 = (int)Math.round((var0 >>> 16 & 0xFF) * var1);
      int var7 = (int)Math.round((var0 >>> 8 & 0xFF) * var1);
      int var8 = (int)Math.round((var0 & 0xFF) * var1);
      return var5 << 24 | var6 << 16 | var7 << 8 | var8;
   }
}
