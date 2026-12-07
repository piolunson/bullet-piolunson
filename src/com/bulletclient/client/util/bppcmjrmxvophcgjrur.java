package com.bulletclient.client.util;

public final class bppcmjrmxvophcgjrur {
   private bppcmjrmxvophcgjrur() {
   }

   public static boolean bkctflqpmnptkckehdv(double var0, double var2, double var4, double var6, boolean var8, double var9, int var11) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && !(var2 <= 0.0) && !(var0 <= 0.0) && !(var0 >= var2)) {
         double var12 = baujssbvnzajnkdgfwt.bhvdvppnlbjgaonttre(var2, var4);
         if (var0 <= var12) {
            return true;
         } else {
            return var8 && !(var0 >= baujssbvnzajnkdgfwt.bhvdvppnlbjgaonttre(var2, var6)) && Double.isFinite(var9) && !(var9 <= 0.0) && var11 > 0
               ? var0 - var9 * var11 < var12
               : false;
         }
      } else {
         return false;
      }
   }
}
