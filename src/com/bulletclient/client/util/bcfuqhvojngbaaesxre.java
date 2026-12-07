package com.bulletclient.client.util;

public final class bcfuqhvojngbaaesxre {
   private bcfuqhvojngbaaesxre() {
   }

   public static double byjelzpbojcrbjcccwc(double var0, double var2, double var4) {
      return Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4)
         ? Math.max(0.0, Math.min(3.0, Math.min(var0, var2)) - Math.max(0.0, var4))
         : 0.0;
   }

   public static double bcudvbdttacvnqiwvuu(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2)
         ? Math.max(0.05, Math.min(0.4, Math.max(0.0, var0) * Math.max(0.0, Math.min(var2, 400.0)) / 50.0))
         : 0.05;
   }

   public static boolean bvophianfmxfommakaa(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2) && var0 >= 0.0 && var0 <= var2;
   }
}
