package com.bulletclient.client.util;

import java.util.ArrayList;

public final class bxnuxyapljbjsoudumb {
   public static final int bjzyjpmabewsexiytsp = 196;
   public static final int blryuockyuclzlfjssd = 99;
   public static final int boytlipwnicvfbejtuy = 3840;
   public static final int bedvljdzsbuxdcurfdz = 3300;
   public static final double bgnjqzkgogbfocojxbs = 1.635E10;
   public static final int bjqhoholnucflbvbpnh = 44;
   private static final bxnuxyapljbjsoudumb.bkctflqpmnptkckehdv[] bipzdmgpwyffpvdkhhk = new bxnuxyapljbjsoudumb.bkctflqpmnptkckehdv[0];

   private bxnuxyapljbjsoudumb() {
   }

   public static bxnuxyapljbjsoudumb.bkctflqpmnptkckehdv[] bkctflqpmnptkckehdv(bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv var0) {
      if (var0 != null && var0.width() > 0 && var0.height() > 0) {
         double var1 = var0.width();
         double var3 = var0.height();
         double var5 = Math.min(var1, var3);
         double var7 = Math.min(6.0, var5 * 0.5);
         double var9 = 44.0;
         int var11 = 0;

         while (Math.max(var1, var3) > 1023 << var11 && var11 < 3) {
            var11++;
         }

         int var12 = 1 << var11;
         int var13 = Math.max(1, Math.min(1023, (int)Math.ceil(var1 / var12))) * var12;
         int var14 = Math.max(1, Math.min(1023, (int)Math.ceil(var3 / var12))) * var12;
         int var15 = (int)Math.round(var7 * 2.0);
         int var16 = 255 - Math.abs(Math.floorMod(var0.x(), 510) - 255);
         double[] var17 = new double[]{var0.x() - var9, var0.x() + var7, var0.x() + var1 - var7, var0.x() + var1 + var9};
         double[] var18 = new double[]{var0.y() - var9, var0.y() + var7, var0.y() + var3 - var7, var0.y() + var3 + var9};
         ArrayList var19 = new ArrayList(8);
         int var20 = 0;

         for (int var21 = 0; var21 < 3; var21++) {
            for (int var22 = 0; var22 < 3; var22++) {
               if (var21 != 1 || var22 != 1) {
                  double var23 = var17[var22 + 1] - var17[var22];
                  double var25 = var18[var21 + 1] - var18[var21];
                  if (var23 > 0.0 && var25 > 0.0) {
                     var19.add(new bxnuxyapljbjsoudumb.bkctflqpmnptkckehdv(var20, var17[var22], var18[var21], var23, var25, var13, var14, var15, var16, var11));
                  }

                  var20++;
               }
            }
         }

         return (bxnuxyapljbjsoudumb.bkctflqpmnptkckehdv[])var19.toArray(bxnuxyapljbjsoudumb.bkctflqpmnptkckehdv[]::new);
      } else {
         return bipzdmgpwyffpvdkhhk;
      }
   }

   public static bxnuxyapljbjsoudumb.benumylyzzmtucdkghr bkctflqpmnptkckehdv(bxnuxyapljbjsoudumb.bkctflqpmnptkckehdv var0, double var1) {
      double var3 = bziigdqomabhegwdmdh(var1) * 196.0;
      int var5 = Math.min(195, (int)var3);
      int var6 = Math.min(31, (int)((var3 - var5) * 32.0));
      int var7 = ((var5 * 32 + var6) * 1024 + (var0.surfaceWidth() >> var0.scaleExponent())) * 2;
      int var8 = (((var0.sourceAnchor() * 4 + var0.scaleExponent()) * 1024 + (var0.surfaceHeight() >> var0.scaleExponent())) * 8 + var0.piece()) * 2;
      return new bxnuxyapljbjsoudumb.benumylyzzmtucdkghr(var7, var7 + 1, var8, var8 + 1);
   }

   public static double bkctflqpmnptkckehdv(double var0, long var2, boolean var4, double var5) {
      var0 = bziigdqomabhegwdmdh(var0);
      return var4 && var2 > 0L && Double.isFinite(var5) && !(var5 <= 0.0)
         ? bziigdqomabhegwdmdh(var0 + Math.min(var2, 250000000L) * Math.min(var5, 4.0) / 1.635E10)
         : var0;
   }

   public static double bziigdqomabhegwdmdh(double var0) {
      return Double.isFinite(var0) ? var0 - Math.floor(var0) : 0.0;
   }

   public static float botfyukitwjxupepajb(double var0) {
      return Double.isFinite(var0) ? (float)Math.max(0.0, Math.min(1.0, var0 / 1.25)) : 0.0F;
   }

   public record benumylyzzmtucdkghr(float u0, float u1, float v0, float v1) {
   }

   public record bkctflqpmnptkckehdv(
      int piece, double x, double y, double width, double height, int surfaceWidth, int surfaceHeight, int cutHalf, int sourceAnchor, int scaleExponent
   ) {
   }
}
