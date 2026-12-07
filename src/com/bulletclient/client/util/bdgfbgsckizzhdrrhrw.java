package com.bulletclient.client.util;

public final class bdgfbgsckizzhdrrhrw {
   public static final double bkjjtmtovkdcdrfivpb = 12.0;
   public static final double bqpvfczejhgatfwivcj = 6.0;

   private bdgfbgsckizzhdrrhrw() {
   }

   public static boolean bxncoqjatpdqxpxgouc(double var0, double var2, double var4, double var6) {
      return brtrqdjaojhkiehriqq(var0, var2, var4, var6, 12.0);
   }

   public static boolean brtrqdjaojhkiehriqq(double var0, double var2, double var4, double var6, double var8) {
      return Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Double.isFinite(var6)
         && var2 >= -90.0
         && var2 <= 90.0
         && var6 >= -90.0
         && var6 <= 90.0
         && Double.isFinite(var8)
         && var8 >= 0.0
         && Math.hypot(bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var4 - var0), var6 - var2) <= var8;
   }

   public static boolean bdratrbhkavtflktchi(double var0) {
      return Double.isFinite(var0) && var0 > 0.0 && var0 <= 64.0;
   }
}
