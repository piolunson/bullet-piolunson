package com.bulletclient.client.util;

import java.util.List;

public final class baujssbvnzajnkdgfwt {
   private baujssbvnzajnkdgfwt() {
   }

   public static double bhvdvppnlbjgaonttre(double var0, double var2) {
      return Math.max(0.0, var0) * Math.max(0.0, Math.min(20.0, var2)) / 20.0;
   }

   public static int bfxqezogxjgsojjjzvw(int var0, double var1) {
      if (var0 >= 0 && Double.isFinite(var1)) {
         double var3 = Math.scalb(4.0, Math.min(var0, 20));
         return (int)Math.min(2.147483647E9, Math.max(0.0, var1) * var3 + 0.5);
      } else {
         return 0;
      }
   }

   public static boolean bkctflqpmnptkckehdv(baujssbvnzajnkdgfwt.bkctflqpmnptkckehdv var0, baujssbvnzajnkdgfwt.benumylyzzmtucdkghr var1, double var2) {
      if (var1.regenerationEnabled() && var0.regenerates()) {
         int var4 = bkctflqpmnptkckehdv(var0, var2);
         if (var4 <= 20) {
            return false;
         } else if (var1.currentRegenTicks() <= 0) {
            return true;
         } else if (var1.currentRegenAmplifier() > var0.regenAmplifier()) {
            return false;
         } else {
            return var1.currentRegenAmplifier() < var0.regenAmplifier()
               ? true
               : var1.currentRegenTicks() <= var1.refreshTicks() && var4 >= var1.currentRegenTicks() + 40;
         }
      } else {
         return false;
      }
   }

   public static int bkctflqpmnptkckehdv(baujssbvnzajnkdgfwt.bkctflqpmnptkckehdv var0, double var1) {
      double var3 = Double.isFinite(var0.durationScale()) ? Math.max(0.0, var0.durationScale()) : 0.0;
      return (int)(Math.max(0.0, var1) * var0.regenTicks() * var3 + 0.5);
   }

   public static baujssbvnzajnkdgfwt.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      List<baujssbvnzajnkdgfwt.bkctflqpmnptkckehdv> var0, baujssbvnzajnkdgfwt.benumylyzzmtucdkghr var1, double var2
   ) {
      if (Double.isFinite(var2) && !(var2 <= 0.0) && !(var1.health() <= 0.0) && !(var1.missingHealth() <= 0.0)) {
         baujssbvnzajnkdgfwt.bkctflqpmnptkckehdv var4 = null;
         double var5 = Double.NEGATIVE_INFINITY;

         for (baujssbvnzajnkdgfwt.bkctflqpmnptkckehdv var8 : var0) {
            if (!var8.unsupportedEffect()) {
               int var9 = bfxqezogxjgsojjjzvw(var8.healAmplifier(), var2);
               boolean var10 = bkctflqpmnptkckehdv(var8, var1, var2);
               if (var9 > 0 || var10) {
                  double var11 = Math.min(var1.missingHealth(), var9);
                  double var13 = Math.max(0.0, var9 - var11);
                  double var15 = var9 > 0 ? 1000.0 + var11 * 10.0 - var13 : 0.0;
                  if (var10) {
                     var15 += Math.min(50.0, 10.0 + var8.regenAmplifier() * 5.0 + Math.min(var1.missingHealth(), bkctflqpmnptkckehdv(var8, var2) / 100.0));
                  }

                  if (var8.source() == -1) {
                     var15 += 0.01;
                  }

                  if (var15 > var5) {
                     var4 = var8;
                     var5 = var15;
                  }
               }
            }
         }

         return var4;
      } else {
         return null;
      }
   }

   public record benumylyzzmtucdkghr(
      double health,
      double maxHealth,
      double absorption,
      double trigger20,
      double critical20,
      int currentRegenAmplifier,
      int currentRegenTicks,
      int refreshTicks,
      boolean regenerationEnabled
   ) {
      public double missingHealth() {
         return Math.max(0.0, this.maxHealth - this.health);
      }

      public boolean urgent() {
         return this.health <= baujssbvnzajnkdgfwt.bhvdvppnlbjgaonttre(this.maxHealth, this.critical20);
      }
   }

   public record bkctflqpmnptkckehdv(int source, int healAmplifier, int regenAmplifier, int regenTicks, boolean unsupportedEffect, double durationScale) {
      public bkctflqpmnptkckehdv(int var1, int var2, int var3, int var4, boolean var5) {
         this(var1, var2, var3, var4, var5, 1.0);
      }

      public boolean heals() {
         return this.healAmplifier >= 0;
      }

      public boolean regenerates() {
         return this.regenAmplifier >= 0 && this.regenTicks > 0;
      }
   }
}
