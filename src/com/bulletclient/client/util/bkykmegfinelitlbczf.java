package com.bulletclient.client.util;

public final class bkykmegfinelitlbczf {
   private static final double brbtvhoitwumnhsuihq = 0.05;
   private static final double bfnibqndsebwwhulpmz = 3600.0;

   private bkykmegfinelitlbczf() {
   }

   public static bkykmegfinelitlbczf.bkctflqpmnptkckehdv btewvctgzwuxdhjclwb(double var0, double var2, double var4, double var6, double var8) {
      return bkctflqpmnptkckehdv(var0, var2, var4, var6, 3600.0, 3600.0, 3600.0, 3600.0, false, Double.NaN, var8);
   }

   public static bkykmegfinelitlbczf.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, boolean var16, double var17, double var19
   ) {
      float var21 = Float.isFinite((float)var0) ? (float)var0 : 0.0F;
      float var22 = Double.isFinite(var2) ? (float)bvgzgwrclrwtmyyzdmz(var2, -90.0, 90.0) : 0.0F;
      if (Double.isFinite(var0)
         && Double.isFinite(var2)
         && Float.isFinite((float)var0)
         && Double.isFinite(var4)
         && Double.isFinite(var6)
         && boywqhgueiwfaisthrc(var8, var10)
         && boywqhgueiwfaisthrc(var12, var14)
         && Double.isFinite(var19)
         && !(var19 < 0.0)
         && (Double.isNaN(var17) || Double.isFinite(var17) && !(var17 < 0.0) && !(var17 > 1.0))) {
         double var23 = bxqaqxbggecehklvviz(bxqaqxbggecehklvviz(var4) - bxqaqxbggecehklvviz(var21));
         double var25 = bvgzgwrclrwtmyyzdmz(var6, -90.0, 90.0) - var22;
         double var27 = bkctflqpmnptkckehdv(var23, var8, var10, var16, var17);
         double var29 = bkctflqpmnptkckehdv(var25, var12, var14, var16, var17);
         double var31 = bobwzwehhhdsnmvhjhg(var23, var27 * 0.05, var19, Double.POSITIVE_INFINITY);
         double var33 = var25 < 0.0 ? var22 + 90.0 : 90.0 - var22;
         double var35 = bobwzwehhhdsnmvhjhg(var25, var29 * 0.05, var19, var33);
         return new bkykmegfinelitlbczf.bkctflqpmnptkckehdv(bsxubcxqdnuuobulofm(var21, var31), bsxubcxqdnuuobulofm(var22, var35));
      } else {
         return new bkykmegfinelitlbczf.bkctflqpmnptkckehdv(var21, var22);
      }
   }

   private static float bsxubcxqdnuuobulofm(float var0, double var1) {
      float var3 = (float)(var0 + var1);
      if (Math.abs((double)var3 - var0) > Math.abs(var1)) {
         var3 = var1 > 0.0 ? Math.nextDown(var3) : Math.nextUp(var3);
      }

      return var3;
   }

   private static double bkctflqpmnptkckehdv(double var0, double var2, double var4, boolean var6, double var7) {
      double var9 = Double.isNaN(var7) ? Math.min(1.0, Math.abs(var0) / 45.0) : var7;
      if (var6) {
         var9 = var9 * var9 * (3.0 - 2.0 * var9);
      }

      return var2 + (var4 - var2) * var9;
   }

   private static double bobwzwehhhdsnmvhjhg(double var0, double var2, double var4, double var6) {
      if (var0 != 0.0 && !(var2 <= 0.0) && !(var6 <= 0.0)) {
         double var8 = Math.abs(var0);
         double var10 = Math.min(var2, var6);
         if (var4 > 0.0) {
            var8 = Math.round(var8 / var4) * var4;
            var10 = Math.floor(var10 / var4 + 1.0E-9) * var4;
         }

         return Math.copySign(Math.min(var8, var10), var0);
      } else {
         return 0.0;
      }
   }

   private static boolean boywqhgueiwfaisthrc(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2) && var0 >= 0.0 && var0 <= var2 && var2 <= 3600.0;
   }

   private static double bxqaqxbggecehklvviz(double var0) {
      double var2 = var0 % 360.0;
      if (var2 >= 180.0) {
         var2 -= 360.0;
      }

      if (var2 < -180.0) {
         var2 += 360.0;
      }

      return var2;
   }

   private static double bvgzgwrclrwtmyyzdmz(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   public record bkctflqpmnptkckehdv(float yaw, float pitch) {
   }
}
