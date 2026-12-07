package com.bulletclient.client.util;

public final class bhobugchdsaaunxcako {
   private bhobugchdsaaunxcako() {
   }

   public static boolean barmyywqevseuzkmjfd(double var0, double var2, double var4) {
      return Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4) && var2 >= 0.0 && var4 >= var2 && var0 >= var2 && var0 <= var4;
   }

   public static boolean benumylyzzmtucdkghr(long var0, long var2, long var4) {
      return var0 >= var2 && var0 - var2 >= Math.max(0L, var4);
   }

   public static boolean bfxqezogxjgsojjjzvw(long var0, long var2, long var4) {
      return var2 >= 0L && var0 >= var2 && (var4 <= 0L || var0 - var2 <= var4);
   }

   public static boolean bszckwcugsbsuzhekpq(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2) && var0 > 0.0 && var2 >= 0.0 && var2 < Math.min(100.0, var0);
   }

   public static boolean benumylyzzmtucdkghr(boolean var0, int var1, int var2) {
      return var0 && var1 > Math.max(0, var2);
   }
}
