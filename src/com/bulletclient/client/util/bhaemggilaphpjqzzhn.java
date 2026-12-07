package com.bulletclient.client.util;

public final class bhaemggilaphpjqzzhn {
   private bhaemggilaphpjqzzhn() {
   }

   public static bhaemggilaphpjqzzhn.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bhaemggilaphpjqzzhn.bkctflqpmnptkckehdv var0,
      int var1,
      int var2,
      int var3,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14
   ) {
      double var16 = Math.clamp((double)var1 / Math.max(1, var2 - 1), 0.0, 1.0);
      double var18 = bowcxqfcmiqxuqqpbbc(var4, 0.1, 8.0, 1.8);
      double var20 = bowcxqfcmiqxuqqpbbc(var6, 0.05, 4.0, 0.6);
      double var22 = bowcxqfcmiqxuqqpbbc(var8, 0.0, 1.0, 1.0);
      double var24 = var20 * 1.5 * (1.2 - var22 * 0.45) * bowcxqfcmiqxuqqpbbc(var12, 0.1, 4.0, 1.0);
      double var26 = bowcxqfcmiqxuqqpbbc(var14, 0.1, 4.0, 1.0);
      bhaemggilaphpjqzzhn.bkctflqpmnptkckehdv var28 = var0 == null ? bhaemggilaphpjqzzhn.bkctflqpmnptkckehdv.HELIX : var0;
      double var29 = var28 == bhaemggilaphpjqzzhn.bkctflqpmnptkckehdv.HELIX ? 64.0 : (var28 == bhaemggilaphpjqzzhn.bkctflqpmnptkckehdv.HALO ? 76.0 : 80.0);
      double var31 = Math.toRadians(bowcxqfcmiqxuqqpbbc(var10, -1.0E12, 1.0E12, 0.0) * 0.75 + Math.floorMod(var3, 3) * 120 - (1.0 - var16) * var29);
      double var33;
      double var35;
      double var37;
      switch (var28) {
         case HELIX:
            var33 = Math.sin(var31) * var24;
            var37 = Math.cos(var31) * var24;
            var35 = var18 * (0.5 + 0.34 * Math.sin(var31 * 2.0 + var3 * 2.094395102));
            break;
         case HALO:
            var33 = Math.sin(var31) * var24 * 1.12;
            var37 = Math.cos(var31) * var24 * 0.86;
            var35 = var18 * (0.63 + 0.12 * Math.sin(var31) + 0.08 * Math.cos(var31 + var3 * 2.094395102));
            break;
         case DRIFT:
            var33 = Math.sin(var31) * var24;
            var37 = Math.sin(var31 * 2.0) * var24 * 0.68;
            var35 = var18 * (0.5 + 0.31 * Math.cos(var31));
            break;
         default:
            throw new AssertionError(var0);
      }

      return new bhaemggilaphpjqzzhn.benumylyzzmtucdkghr(
         var33, var35, var37, (0.23 + 0.24 * var16) * var26, (0.7 + 0.24 * var16) * var26, 0.2 + 0.8 * Math.sqrt(var16)
      );
   }

   private static double bowcxqfcmiqxuqqpbbc(double var0, double var2, double var4, double var6) {
      return Double.isFinite(var0) ? Math.clamp(var0, var2, var4) : var6;
   }

   public record benumylyzzmtucdkghr(double x, double y, double z, double core, double halo, double opacity) {
   }

   public static enum bkctflqpmnptkckehdv {
      HELIX,
      HALO,
      DRIFT;
   }
}
