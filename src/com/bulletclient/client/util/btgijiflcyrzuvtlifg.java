package com.bulletclient.client.util;

public final class btgijiflcyrzuvtlifg {
   private static final int bpqtpmmygvoaitkizfx = 5;

   private btgijiflcyrzuvtlifg() {
   }

   public static btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(int var0, double var1, double var3, double var5, double var7, boolean var9) {
      return bkctflqpmnptkckehdv(var0, var1, var3, var5, var7, var9, 0, false);
   }

   public static btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      int var0, double var1, double var3, double var5, double var7, boolean var9, int var10, boolean var11
   ) {
      if (var0 < 0
         || var10 < 0
         || !Double.isFinite(var1)
         || var1 < 0.0
         || !Double.isFinite(var5)
         || var5 < 0.0
         || !Double.isFinite(var3)
         || var3 <= 0.0
         || !Double.isFinite(var7)
         || var7 <= 0.0) {
         return null;
      } else if (!var11 && var0 > Integer.MAX_VALUE - var10) {
         return null;
      } else {
         int var12 = var11 ? 0 : var0 + var10;
         int var13 = var9 ? var12 : 0;
         float var14 = var11 ? 0.0F : bznjkhxptcwqfojfnmk.bkctflqpmnptkckehdv(var12, var3, 0.5F, 0);
         float var15 = var11 ? 0.0F : bznjkhxptcwqfojfnmk.bkctflqpmnptkckehdv(var13, var7, 0.5F, 0);
         float var16 = btktsyzjpevueiiqpxe(var12, var3);
         float var17 = btktsyzjpevueiiqpxe(var13, var7);
         return Float.isFinite(var14) && Float.isFinite(var15) && Float.isFinite(var16) && Float.isFinite(var17)
            ? new btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv(var1, var14, var5, var15, var16, var17)
            : null;
      }
   }

   public static boolean bkctflqpmnptkckehdv(btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv var0, float var1) {
      return var0 != null && Float.isFinite(var1) && (var1 <= 0.0F || var0.liveNativeCharge() >= var1 && var0.settledNativeCharge() >= var1);
   }

   private static float btktsyzjpevueiiqpxe(int var0, double var1) {
      if (var0 > 2147483642) {
         return Float.NaN;
      } else {
         float var3 = (float)(20.0 / var1);
         return Float.isFinite(var3) && !(var3 <= 0.0F) ? (var0 + 5) / var3 : Float.NaN;
      }
   }

   public static boolean benumylyzzmtucdkghr(boolean var0, boolean var1, double var2) {
      return !var0 && !var1 && Double.isFinite(var2) && var2 > 1.5;
   }

   public static float bkctflqpmnptkckehdv(double var0, float var2, boolean var3, double var4, double var6) {
      if (Float.isFinite((float)var0)
         && !(var0 < 0.0)
         && Float.isFinite(var2)
         && !(var2 < 0.0F)
         && !(var2 > 1.0F)
         && Float.isFinite((float)var4)
         && Float.isFinite((float)var6)) {
         float var8 = (float)var0 * (0.2F + var2 * var2 * 0.8F);
         var8 += (float)var6;
         if (var3 && var2 > 0.9F) {
            var8 *= 1.5F;
         }

         float var9 = var8 + var2 * (float)var4;
         return Float.isFinite(var9) && var9 >= 0.0F ? var9 : Float.NaN;
      } else {
         return Float.NaN;
      }
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, Object var1, Object var2, Object var3, boolean var4) {
      if (!var0) {
         return false;
      } else {
         return var1 != null ? var3 != null && var1 == var3 && var2 == null && var4 : var2 == null || var3 != null && var2 == var3 && var4;
      }
   }

   public record bkctflqpmnptkckehdv(
      double liveBase, float liveCharge, double settledBase, float settledCharge, float liveNativeCharge, float settledNativeCharge
   ) {
   }
}
