package com.bulletclient.client.util;

public final class bavsawxmwbnoaerqmvu {
   private bavsawxmwbnoaerqmvu() {
   }

   public static bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var0, int var1, double var2, double var4, double var6, boolean var8
   ) {
      bhyeeaavizbasbzhvqg.bkctflqpmnptkckehdv var9 = bhyeeaavizbasbzhvqg.bkctflqpmnptkckehdv(var0, var2, var1, false, var8);
      return bkctflqpmnptkckehdv(var0, var1, var4, var6, var8, var9);
   }

   private static bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var0, int var1, double var2, double var4, boolean var6, bhyeeaavizbasbzhvqg.bkctflqpmnptkckehdv var7
   ) {
      if (var7 != null && Double.isFinite(var2) && Double.isFinite(var4) && !(var2 < 0.0) && !(var4 <= 0.0)) {
         double var8 = var1 * var7.scale();
         double var10 = var6
            ? var0.centerX() + Math.min(var2 * var7.scale(), var7.maxTextWidth()) * 0.5 + var7.gap()
            : var0.centerX() - var4 * var7.scale() * 0.5;
         double var12 = var6 ? var7.nameY() : var7.nameY() - var8 - var7.gap();
         return new bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv(var10, var12, var7.scale());
      } else {
         return null;
      }
   }

   public static bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var0, int var1, double var2, double var4, double var6, boolean var8, int var9
   ) {
      if (var9 < 1) {
         return null;
      } else {
         bhyeeaavizbasbzhvqg.bkctflqpmnptkckehdv var10 = bhyeeaavizbasbzhvqg.bkctflqpmnptkckehdv(var0, var2, var1, false, var8);
         bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv var11 = bkctflqpmnptkckehdv(var0, var1, var4, var6, var8, var10);
         if (var11 == null) {
            return null;
         } else {
            double var12 = Math.min(var11.scale(), var9 / var6);
            boolean var14 = var8;
            if (var8 && (var11.countX() < 0.0 || var11.countX() + var6 * var12 > var9)) {
               var14 = false;
               var11 = bkctflqpmnptkckehdv(var0, var1, var4, var6, false, var10);
            }

            double var15 = var14 ? var11.countX() : var0.centerX() - var6 * var12 * 0.5;
            return new bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq(var15, var6 * var12, var9), var11.countY(), var12);
         }
      }
   }

   public static bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bvirssefzjundvfevqr.bkctflqpmnptkckehdv var0, int var1, double var2) {
      return var0 != null && var1 > 0 && Double.isFinite(var2) && !(var2 <= 0.0)
         ? new bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv(var0.right() + 2.0 * var2, var0.centerY() - var1 * var2 * 0.5, var2)
         : null;
   }

   public static bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var0, int var1, double var2, double var4, int var6
   ) {
      if (var1 > 0 && Double.isFinite(var2) && !(var2 <= 0.0) && Double.isFinite(var4) && !(var4 <= 0.0) && var6 >= 1) {
         double var7 = Math.min(var2, var6 / var4);
         double var9 = var4 * var7;
         double var11 = var1 * var7;
         double var13 = 2.0 * var7;
         double var15 = var0.right() + var13;
         return var15 >= 0.0 && var15 + var9 <= var6
            ? new bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv(var15, var0.centerY() - var11 * 0.5, var7)
            : new bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq(var0.centerX() - var9 * 0.5, var9, var6), var0.top() - var11 - var13, var7);
      } else {
         return null;
      }
   }

   private static double brtrqdjaojhkiehriqq(double var0, double var2, int var4) {
      return Math.max(0.0, Math.min(var0, Math.max(0.0, var4 - var2)));
   }

   public record bkctflqpmnptkckehdv(double countX, double countY, double scale) {
   }
}
