package com.bulletclient.client.util;

public final class bhyeeaavizbasbzhvqg {
   private bhyeeaavizbasbzhvqg() {
   }

   public static bhyeeaavizbasbzhvqg.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bvirssefzjundvfevqr.bkctflqpmnptkckehdv var0, double var1, int var3, boolean var4) {
      return bkctflqpmnptkckehdv(var0, var1, var3, var4, true);
   }

   static bhyeeaavizbasbzhvqg.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var0, double var1, int var3, boolean var4, boolean var5
   ) {
      if (var0 != null
         && var3 > 0
         && Double.isFinite(var1)
         && !(var1 <= 0.0)
         && Double.isFinite(var0.left())
         && Double.isFinite(var0.top())
         && Double.isFinite(var0.right())
         && Double.isFinite(var0.bottom())
         && Double.isFinite(var0.width())
         && Double.isFinite(var0.height())
         && !(var0.width() <= 0.0)
         && !(var0.height() <= 0.0)) {
         double var6 = (var5 ? var3 : var0.height() * 0.15) * var1;
         double var8 = var6 / var3;
         double var10 = var6 / 4.5;
         double var14 = var0.bottom() + var10 + (var4 ? var10 + var10 : 0.0);
         double var16 = var0.left() - var10 * 2.0 - (var4 ? 0.0 : var10);
         double var18 = var4 ? var0.bottom() + var10 + var10 * 0.5 - var6 * 0.5 : (var0.top() + var0.bottom() - var6) * 0.5;
         double var20 = var6 * 12.0;
         return Double.isFinite(var6) && Double.isFinite(var14) && Double.isFinite(var20)
            ? new bhyeeaavizbasbzhvqg.bkctflqpmnptkckehdv(var8, var10, var10, var0.top() - var6 - var10, var14, var16, var18, var20)
            : null;
      } else {
         return null;
      }
   }

   public record bkctflqpmnptkckehdv(
      double scale, double gap, double barThickness, double nameY, double itemY, double healthTextRight, double healthTextY, double maxTextWidth
   ) {
   }
}
