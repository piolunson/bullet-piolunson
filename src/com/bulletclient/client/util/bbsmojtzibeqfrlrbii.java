package com.bulletclient.client.util;

public final class bbsmojtzibeqfrlrbii {
   private bbsmojtzibeqfrlrbii() {
   }

   public static boolean bfxqezogxjgsojjjzvw(double var0, boolean var2) {
      return !var2 && Double.isFinite(var0) && var0 > 1.5;
   }

   public static int bclvscjiupdqljjgubw(double var0) {
      return Double.isFinite(var0) ? (int)Math.round(Math.clamp(var0, 0.0, 1.0) * 100.0) : 0;
   }

   public static String bkctflqpmnptkckehdv(boolean var0, boolean var1, boolean var2, double var3, double var5, boolean var7, boolean var8, boolean var9) {
      if (var1) {
         return "USING ITEM";
      } else if (!var0) {
         return "SWAP REQUIRED";
      } else if (var2) {
         return "GLIDING";
      } else if (!bfxqezogxjgsojjjzvw(var3, false)) {
         return "FALL NEEDED";
      } else if (!Double.isFinite(var5) || var5 < 1.0) {
         return "CHARGING";
      } else if (!var7) {
         return "NO TARGET";
      } else if (!var8) {
         return "OBSTRUCTED";
      } else {
         return var9 ? "SMASH WINDOW" : "OUT OF REACH";
      }
   }

   public static boolean bfxqezogxjgsojjjzvw(boolean var0, double var1, double var3, double var5, double var7) {
      return var0
         && Double.isFinite(var1)
         && var1 < -0.05
         && Double.isFinite(var3)
         && var3 >= 0.5
         && Double.isFinite(var5)
         && var5 >= 0.0
         && Double.isFinite(var7)
         && var7 > 0.0
         && var5 <= var7;
   }
}
