package com.bulletclient.client.util;

public final class bqyxddazzmwxujpdztu {
   private double bernalttzjtqcntahin;
   private double bxsqsgdeqsmzltktwhc;
   private double bwdkumbvvikbvsvjpug;
   private double bzryjbdfyvozpdveskd;

   public void bobwzwehhhdsnmvhjhg() {
      this.bernalttzjtqcntahin = this.bxsqsgdeqsmzltktwhc = this.bwdkumbvvikbvsvjpug = this.bzryjbdfyvozpdveskd = 0.0;
   }

   public bqyxddazzmwxujpdztu bjkmpkumihhcmjvyqmd() {
      bqyxddazzmwxujpdztu var1 = new bqyxddazzmwxujpdztu();
      var1.bernalttzjtqcntahin = this.bernalttzjtqcntahin;
      var1.bxsqsgdeqsmzltktwhc = this.bxsqsgdeqsmzltktwhc;
      var1.bwdkumbvvikbvsvjpug = this.bwdkumbvvikbvsvjpug;
      var1.bzryjbdfyvozpdveskd = this.bzryjbdfyvozpdveskd;
      return var1;
   }

   public bqyxddazzmwxujpdztu.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      double var1, double var3, double var5, double var7, double var9, double var11, double var13, String var15
   ) {
      if (bkctflqpmnptkckehdv(var1, var3, var5, var7, var9, var11, var13)
         && !(var9 < 0.0)
         && !(var11 < 0.0)
         && !(var13 <= 0.0)
         && Double.isFinite(180.0 / var13)
         && !(var3 < -90.0)
         && !(var3 > 90.0)) {
         double var16 = bxqaqxbggecehklvviz(var5 - var1);
         double var18 = Math.max(-90.0, Math.min(90.0, var7)) - var3;
         if ("Blatant".equals(var15)) {
            this.bobwzwehhhdsnmvhjhg();
            double var30 = Math.min(180.0, var9 * 18.0);
            double var31 = Math.min(180.0, var11 * 18.0);
            double var32 = bssjifcbliuubueddkh(var16, var16, var30, var13);
            double var33 = bssjifcbliuubueddkh(var18, var18, var31, var13);
            return new bqyxddazzmwxujpdztu.benumylyzzmtucdkghr(var1 + var32, Math.max(-90.0, Math.min(90.0, var3 + var33)));
         } else {
            double var20 = Math.min(30.0, var9 * 3.0);
            double var22 = Math.min(30.0, var11 * 3.0);
            double var24 = "Natural".equals(var15) ? 0.18 : 0.22;
            bqyxddazzmwxujpdztu.bkctflqpmnptkckehdv var26 = bfxqezogxjgsojjjzvw(this.bernalttzjtqcntahin, this.bwdkumbvvikbvsvjpug, var16, var20, var13, var24);
            bqyxddazzmwxujpdztu.bkctflqpmnptkckehdv var27 = bfxqezogxjgsojjjzvw(this.bxsqsgdeqsmzltktwhc, this.bzryjbdfyvozpdveskd, var18, var22, var13, var24);
            double var28 = Math.max(-90.0, Math.min(90.0, var3 + var27.velocity()));
            this.bernalttzjtqcntahin = var26.velocity();
            this.bxsqsgdeqsmzltktwhc = var28 - var3;
            this.bwdkumbvvikbvsvjpug = var26.debt();
            this.bzryjbdfyvozpdveskd = var27.debt();
            return new bqyxddazzmwxujpdztu.benumylyzzmtucdkghr(var1 + this.bernalttzjtqcntahin, var28);
         }
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return new bqyxddazzmwxujpdztu.benumylyzzmtucdkghr(Double.NaN, Double.NaN);
      }
   }

   private static bqyxddazzmwxujpdztu.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (var6 <= 0.0) {
         return new bqyxddazzmwxujpdztu.bkctflqpmnptkckehdv(0.0, 0.0);
      } else if (var6 < var8) {
         if (var2 * var4 < 0.0) {
            var2 = 0.0;
         }

         double var22 = var2 + Math.copySign(var6, var4);
         double var23 = bssjifcbliuubueddkh(var22, var4, var6, var8);
         return new bqyxddazzmwxujpdztu.bkctflqpmnptkckehdv(var23, Math.abs(var4) < var8 ? 0.0 : var22 - var23);
      } else {
         double var12 = Math.floor(var6 / var8 + 1.0E-9) * var8;
         double var14 = Math.max(var8, Math.floor(Math.max(0.15, var6 * var10) / var8 + 1.0E-9) * var8);
         double var16 = Math.copySign(bvgzgwrclrwtmyyzdmz(Math.abs(var4), var12, var14, var8), var4);
         double var18 = Math.max(var0 - var14, Math.min(var0 + var14, var16));
         double var20 = Math.copySign(Math.floor(Math.abs(var18) / var8 + 1.0E-9) * var8, var18);
         return new bqyxddazzmwxujpdztu.bkctflqpmnptkckehdv(var20, 0.0);
      }
   }

   private static double bimobfjadcpavqmkrgb(double var0, double var2) {
      if (var0 <= 0.0) {
         return 0.0;
      } else {
         double var4 = Math.max(1.0, Math.ceil(var0 / var2 - 1.0E-9));
         return var4 * var0 - var2 * var4 * (var4 - 1.0) * 0.5;
      }
   }

   private static double bvgzgwrclrwtmyyzdmz(double var0, double var2, double var4, double var6) {
      double var8 = 0.0;
      double var10 = var2;

      for (int var12 = 0; var12 < 40; var12++) {
         double var13 = (var8 + var10) * 0.5;
         if (bimobfjadcpavqmkrgb(var13, var4) <= var0 + 1.0E-9) {
            var8 = var13;
         } else {
            var10 = var13;
         }
      }

      return Math.floor(var8 / var6 + 1.0E-9) * var6;
   }

   private static double bssjifcbliuubueddkh(double var0, double var2, double var4, double var6) {
      if (!(var0 * var2 <= 0.0) && !(var4 <= 0.0)) {
         double var8 = Math.min(Math.abs(var2), Math.max(var4, var6));
         double var10 = Math.floor(Math.min(Math.abs(var0), var8) / var6 + 1.0E-9) * var6;
         return Math.copySign(var10, var2);
      } else {
         return 0.0;
      }
   }

   public static double bxqaqxbggecehklvviz(double var0) {
      double var2 = var0 % 360.0;
      if (var2 >= 180.0) {
         var2 -= 360.0;
      }

      if (var2 < -180.0) {
         var2 += 360.0;
      }

      return var2;
   }

   public static boolean bhchzcpptyvoksmewkr(double var0, double var2, double var4, double var6) {
      return bkctflqpmnptkckehdv(var0, var2, var4, var6)
         && var4 > 0.0
         && var6 > 0.0
         && Math.abs(bxqaqxbggecehklvviz(var0)) <= Math.min(360.0, var4) * 0.5
         && Math.abs(var2) <= Math.min(180.0, var6) * 0.5;
   }

   private static boolean bkctflqpmnptkckehdv(double... var0) {
      for (double var4 : var0) {
         if (!Double.isFinite(var4)) {
            return false;
         }
      }

      return true;
   }

   public record benumylyzzmtucdkghr(double yaw, double pitch) {
   }

   private record bkctflqpmnptkckehdv(double velocity, double debt) {
   }
}
