package com.bulletclient.client.util;

public final class bfnwcihedjnezayknum {
   private bfnwcihedjnezayknum() {
   }

   public static bfnwcihedjnezayknum.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var0, bfnwcihedjnezayknum.benumylyzzmtucdkghr var1, int var2, double var3, boolean var5
   ) {
      int var6 = Math.max(1, Math.min(4, var2));
      double var7 = Double.isFinite(var3) ? Math.max(1.0, Math.min(3.0, var3)) : 2.4;
      boolean var9 = Double.isFinite(var0.separation()) && var0.separation() >= 0.0;
      boolean var10 = var9 && var0.motionKnown() && Double.isFinite(var0.closingSpeed()) && Math.abs(var0.closingSpeed()) <= 1.5;
      double var11 = var9 ? var0.separation() - (var10 ? var0.closingSpeed() * 2.0 : 0.0) : 0.0;
      boolean var13 = var9 && var0.separation() > var7 - 0.15 && (var11 > var7 + 0.25 || var10 && var0.closingSpeed() < -0.03);
      if (var5 && var13) {
         return new bfnwcihedjnezayknum.bkctflqpmnptkckehdv(
            var0.sprintConsumed() ? bfnwcihedjnezayknum.benumylyzzmtucdkghr.SPRINT_KEY : bfnwcihedjnezayknum.benumylyzzmtucdkghr.W_RELEASE, 1, "Chase"
         );
      } else {
         bfnwcihedjnezayknum.benumylyzzmtucdkghr var14 = var1 == null ? bfnwcihedjnezayknum.benumylyzzmtucdkghr.W_RELEASE : var1;
         if (var14 == bfnwcihedjnezayknum.benumylyzzmtucdkghr.SPRINT_KEY && !var0.sprintConsumed()) {
            var14 = bfnwcihedjnezayknum.benumylyzzmtucdkghr.W_RELEASE;
         }

         if (var14 == bfnwcihedjnezayknum.benumylyzzmtucdkghr.SPRINT_KEY) {
            return new bfnwcihedjnezayknum.bkctflqpmnptkckehdv(var14, 1, "Native reset");
         } else if (var5 && var10 && Double.isFinite(var0.contactGap()) && var0.contactGap() >= 0.0 && var11 <= var0.contactGap() + 0.1) {
            var6 = Math.min(4, var6 + 1);
            return new bfnwcihedjnezayknum.bkctflqpmnptkckehdv(var14, var6, "Contact pressure");
         } else {
            return new bfnwcihedjnezayknum.bkctflqpmnptkckehdv(var14, var6, var5 ? "Combo spacing" : "Fixed tap");
         }
      }
   }

   public static enum benumylyzzmtucdkghr {
      W_RELEASE,
      W_S,
      SPRINT_KEY,
      S_TAP;
   }

   public record bkctflqpmnptkckehdv(bfnwcihedjnezayknum.benumylyzzmtucdkghr style, int holdInputs, String reason) {
   }
}
