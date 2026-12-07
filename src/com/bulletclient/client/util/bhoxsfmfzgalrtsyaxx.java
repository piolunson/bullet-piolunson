package com.bulletclient.client.util;

public final class bhoxsfmfzgalrtsyaxx {
   private bhoxsfmfzgalrtsyaxx() {
   }

   public static bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw var0, bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv var1
   ) {
      return new bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr(var0.x + (var1.xSign > 0 ? var0.width : 0.0), var0.y + (var1.ySign > 0 ? var0.height : 0.0));
   }

   public static double bkctflqpmnptkckehdv(
      bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw var0, bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv var1, double var2, double var4
   ) {
      bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var6 = bkctflqpmnptkckehdv(var0, bkctflqpmnptkckehdv(var1));
      double var7 = var0.width * var0.width + var0.height * var0.height;
      return !(var7 <= 1.0E-9) && Double.isFinite(var2 + var4 + var7)
         ? Math.max(0.01, ((var2 - var6.x) * var1.xSign * var0.width + (var4 - var6.y) * var1.ySign * var0.height) / var7)
         : 1.0;
   }

   public static bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw var0, bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv var1, double var2, double var4, double var6, double var8
   ) {
      bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var10 = bkctflqpmnptkckehdv(var0, var1);
      return new bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr(var10.x + var6 - var2, var10.y + var8 - var4);
   }

   public static bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw var0, bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv var1, double var2
   ) {
      bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var4 = bkctflqpmnptkckehdv(var0, bkctflqpmnptkckehdv(var1));
      double var5 = var0.width * var2;
      double var7 = var0.height * var2;
      return new bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw(var4.x - (var1.xSign < 0 ? var5 : 0.0), var4.y - (var1.ySign < 0 ? var7 : 0.0), var5, var7);
   }

   public static double benumylyzzmtucdkghr(
      bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw var0, bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv var1, double var2, double var4
   ) {
      bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var6 = bkctflqpmnptkckehdv(var0, bkctflqpmnptkckehdv(var1));
      double var7 = var1.xSign > 0 ? var2 - var6.x : var6.x;
      double var9 = var1.ySign > 0 ? var4 - var6.y : var6.y;
      return Math.max(0.01, Math.min(var7 / Math.max(1.0E-6, var0.width), var9 / Math.max(1.0E-6, var0.height)));
   }

   public static bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw var0, bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw var1, double var2, double var4
   ) {
      double var6 = var0.x + (var0.width - var1.width) * var2;
      double var8 = var0.y + (var0.height - var1.height) * var4;
      return new bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr(var1.x - var6, var1.y - var8);
   }

   public static bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw var0, double var1, double var3, double var5, double var7, double var9
   ) {
      double var11 = Math.max(0.0, Math.min(var5 - var0.width, var0.x + var1));
      double var13 = Math.max(0.0, Math.min(var7 - var0.height, var0.y + var3));
      if (var9 > 0.0) {
         var11 = bxdqzobyltkxlokvcvp(var11, var0.width, var5, var9);
         var13 = bxdqzobyltkxlokvcvp(var13, var0.height, var7, var9);
      }

      return new bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr(var11, var13);
   }

   public static bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv var0) {
      return bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv.values()[(var0.ordinal() + 2) % 4];
   }

   public static double bqvfnbleutdmpguxhqn(double var0, double var2, double var4, double var6, double var8) {
      if (!Double.isFinite(var0)) {
         var0 = var2;
      }

      double var10 = Math.max(var2, Math.min(var4, var8));
      double var12 = Math.max(var2, Math.min(var0, var10));
      if (var6 > 0.0 && var2 + Math.round((var12 - var2) / var6) * var6 > var10 + 1.0E-8) {
         var12 = var2 + Math.floor((var10 - var2) / var6 + 1.0E-8) * var6;
      }

      return var12;
   }

   private static double bxdqzobyltkxlokvcvp(double var0, double var2, double var4, double var6) {
      double[] var8 = new double[]{0.0, (var4 - var2) / 2.0, var4 - var2};
      double var9 = var6;
      double var11 = var0;

      for (double var16 : var8) {
         if (Math.abs(var0 - var16) <= var9) {
            var9 = Math.abs(var0 - var16);
            var11 = var16;
         }
      }

      return var11;
   }

   public record benumylyzzmtucdkghr(double x, double y) {
   }

   public record bfxqezogxjgsojjjzvw(double x, double y, double width, double height) {
   }

   public static enum bkctflqpmnptkckehdv {
      TOP_LEFT(-1, -1),
      TOP_RIGHT(1, -1),
      BOTTOM_RIGHT(1, 1),
      BOTTOM_LEFT(-1, 1);

      public final int xSign;
      public final int ySign;

      private bkctflqpmnptkckehdv(int var3, int var4) {
         this.xSign = var3;
         this.ySign = var4;
      }
   }
}
