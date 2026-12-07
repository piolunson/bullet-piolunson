package com.bulletclient.client.util;

import net.minecraft.class_238;

public final class bxhvplmueeyximfgwwl {
   private static final double blqihvodcmkdugjatue = 0.2;
   private static final double bjqofgkxgfxljzabwmu = 0.35;

   private bxhvplmueeyximfgwwl() {
   }

   public static class_238 bdyoawrbljahdmcyqqi(class_238 var0) {
      if (var0 == null) {
         return null;
      } else {
         double var1 = var0.field_1320 - var0.field_1323;
         double var3 = var0.field_1325 - var0.field_1322;
         double var5 = var0.field_1324 - var0.field_1321;
         if (Double.isFinite(var1) && Double.isFinite(var3) && Double.isFinite(var5) && !(var1 <= 0.0) && !(var3 <= 0.0) && !(var5 <= 0.0)) {
            double var7 = Math.min(0.2, var1 * 0.35);
            double var9 = Math.min(0.2, var3 * 0.35);
            double var11 = Math.min(0.2, var5 * 0.35);
            return new class_238(
               var0.field_1323 + var7, var0.field_1322 + var9, var0.field_1321 + var11, var0.field_1320 - var7, var0.field_1325 - var9, var0.field_1324 - var11
            );
         } else {
            return var0;
         }
      }
   }
}
