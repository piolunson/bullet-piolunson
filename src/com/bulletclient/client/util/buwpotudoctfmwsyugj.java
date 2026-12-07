package com.bulletclient.client.util;

public final class buwpotudoctfmwsyugj {
   private buwpotudoctfmwsyugj() {
   }

   public static buwpotudoctfmwsyugj.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(boolean var0, int var1, int var2) {
      if (var0) {
         return buwpotudoctfmwsyugj.bkctflqpmnptkckehdv.RECEIVED;
      } else {
         return var1 < 3 + Math.max(0, Math.min(12, var2)) ? buwpotudoctfmwsyugj.bkctflqpmnptkckehdv.WAITING : buwpotudoctfmwsyugj.bkctflqpmnptkckehdv.EXPIRED;
      }
   }

   public static int bdaqgxhimwticjgcrii(int var0) {
      return var0 <= 0 ? 5 : (int)Math.min(12L, (var0 + 49L) / 50L);
   }

   public static boolean bhxqotgssmnhsolyerz(double var0, double var2, double var4, double var6) {
      return Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4) && Double.isFinite(var6)
         ? var0 > Math.max(0.0, var4) || var0 > 0.0 && var0 >= var2 - Math.max(0.0, var6)
         : true;
   }

   public static boolean bfxqezogxjgsojjjzvw(boolean var0, double var1) {
      return var0 && (!Double.isFinite(var1) || var1 <= 0.0);
   }

   public static enum bkctflqpmnptkckehdv {
      WAITING,
      RECEIVED,
      EXPIRED;
   }
}
