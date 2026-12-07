package com.bulletclient.client.util;

public final class bgouqhcggbvykbsyhaa {
   private static final double bpwhsjihybvhurlcell = 0.03;
   private static final double beeeqofwzwogvazsfiz = 0.99F;
   private static final double bexnosowqmipluhijsm = 0.8F;
   private static final double blkphzkbpievtjjarde = 0.15625;
   private static final double bhvgtjszvclllvcupkh = 0.3125;
   private static final double bjbmbubcbhvjegakrio = 0.15F;
   private static final double besevmvkaagwirdpyua = 1.0E-7;

   private bgouqhcggbvykbsyhaa() {
   }

   public static double bmonvhrxhwpwkequbap() {
      return 0.006249994F;
   }

   public static bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var0, boolean var1) {
      if (!bkctflqpmnptkckehdv(var0)) {
         return null;
      } else {
         double var2 = var1 ? 0.8F : 0.99F;
         bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var4 = new bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv(var0.x * var2, (var0.y - 0.03) * var2, var0.z * var2);
         return bkctflqpmnptkckehdv(var4) ? var4 : null;
      }
   }

   public static double blhnfaxcigroisqupvr(int var0) {
      return var0 <= 2 ? 0.0 : Math.min(0.3F, (var0 - 2) / 20.0F);
   }

   public static boolean bkctflqpmnptkckehdv(
      bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var0, bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var1, bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var2, int var3
   ) {
      if (var3 >= 0 && bkctflqpmnptkckehdv(var0) && bkctflqpmnptkckehdv(var1) && bkctflqpmnptkckehdv(var2)) {
         double var4 = blhnfaxcigroisqupvr(var3);
         double var6 = var2.x - 0.15625 - var4;
         double var8 = var2.y - 0.15F - var4;
         double var10 = var2.z - 0.15625 - var4;
         double var12 = var2.x + 0.15625 + var4;
         double var14 = var2.y - 0.15F + 0.3125 + var4;
         double var16 = var2.z + 0.15625 + var4;
         bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var18 = new bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv(var1.x - var0.x, var1.y - var0.y, var1.z - var0.z);
         return bkctflqpmnptkckehdv(var18)
               && bkctflqpmnptkckehdv(new bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv(var6, var8, var10))
               && bkctflqpmnptkckehdv(new bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv(var12, var14, var16))
            ? bkctflqpmnptkckehdv(var18.x, var18.y, var18.z, var0.x, var0.y, var0.z, var6, var12, var8, var14, var10, var16)
               || bkctflqpmnptkckehdv(var18.y, var18.z, var18.x, var0.y, var0.z, var0.x, var8, var14, var10, var16, var6, var12)
               || bkctflqpmnptkckehdv(var18.z, var18.x, var18.y, var0.z, var0.x, var0.y, var10, var16, var6, var12, var8, var14)
            : false;
      } else {
         return false;
      }
   }

   public static boolean bkctflqpmnptkckehdv(
      bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var0,
      bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var1,
      bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var2,
      bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var3,
      int var4
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var4) && bkctflqpmnptkckehdv(var0, var1, var3, var4);
   }

   private static boolean bkctflqpmnptkckehdv(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22
   ) {
      if (Math.abs(var0) <= 1.0E-7) {
         return false;
      } else {
         double var24 = var0 > 0.0 ? var12 : var14;
         double var26 = (var24 - var6) / var0;
         if (var26 > 0.0 && var26 < 1.0) {
            double var28 = var8 + var26 * var2;
            double var30 = var10 + var26 * var4;
            return var16 - 1.0E-7 < var28 && var28 < var18 + 1.0E-7 && var20 - 1.0E-7 < var30 && var30 < var22 + 1.0E-7;
         } else {
            return false;
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var0) {
      return var0 != null && Double.isFinite(var0.x) && Double.isFinite(var0.y) && Double.isFinite(var0.z);
   }

   public record bkctflqpmnptkckehdv(double x, double y, double z) {
   }
}
