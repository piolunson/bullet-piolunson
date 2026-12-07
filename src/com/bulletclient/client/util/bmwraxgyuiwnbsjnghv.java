package com.bulletclient.client.util;

public final class bmwraxgyuiwnbsjnghv {
   public static final int bdlvtkkqstqjyvfyujx = 0;
   public static final int bzuctmtpjftpgxjvxtx = 1;

   public static double bibtpzeosqcslbgzcnv(double var0) {
      return Double.isFinite(var0) && var0 > 0.0 && var0 <= 64.0 ? Math.min(64.0, var0 + 0.5) : 0.0;
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, double var1, int var3, boolean var4, double var5, int var7) {
      if (!Double.isFinite(var5) || var5 < 0.0) {
         return false;
      } else {
         return var4 != var0 ? var4 : var5 < var1 || var5 == var1 && var7 < var3;
      }
   }

   private bmwraxgyuiwnbsjnghv() {
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, boolean var1, boolean var2, int var3, int var4) {
      return !var0 && (!var1 || var2 || var4 > var3);
   }

   public static boolean freshTick(int var0, int var1) {
      long var2 = (long)var1 - var0;
      return var2 >= 0L && var2 <= 1L;
   }

   public static boolean bvgzgwrclrwtmyyzdmz(boolean var0, boolean var1, boolean var2) {
      return bqvfnbleutdmpguxhqn(var0, var1, var2, false);
   }

   public static boolean bqvfnbleutdmpguxhqn(boolean var0, boolean var1, boolean var2, boolean var3) {
      return !var0 && (!var1 || var3) && !var2;
   }

   public static double bgqurtxjxahwllrsdlj(double var0, double var2, double var4, double var6) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4) && Double.isFinite(var6)) {
         double var8 = Math.toRadians(var2);
         double var10 = Math.toRadians(var6);
         double var12 = Math.sin(var8) * Math.sin(var10) + Math.cos(var8) * Math.cos(var10) * Math.cos(Math.toRadians(var4 - var0));
         return Math.toDegrees(Math.acos(Math.max(-1.0, Math.min(1.0, var12))));
      } else {
         return Double.POSITIVE_INFINITY;
      }
   }

   public static boolean btktsyzjpevueiiqpxe(double var0, double var2, double var4, double var6, double var8) {
      return Double.isFinite(var8) && var8 > 0.0 && var8 <= 360.0 && bgqurtxjxahwllrsdlj(var0, var2, var4, var6) <= var8 * 0.5 + 1.0E-7;
   }
}
