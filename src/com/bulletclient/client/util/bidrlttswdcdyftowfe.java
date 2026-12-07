package com.bulletclient.client.util;

public record bidrlttswdcdyftowfe(int left, int top, int width, int height, int bodyTop, int bodyBottom, int statusTop, int footerTop, boolean stackedFooter) {
   public static bidrlttswdcdyftowfe fit(int var0, int var1) {
      int var2 = Math.max(1, Math.min(560, var0 - 24));
      int var3 = Math.max(1, Math.min(440, var1 - 24));
      int var4 = Math.max(0, (var0 - var2) / 2);
      int var5 = Math.max(0, (var1 - var3) / 2);
      boolean var6 = var2 < 252;
      int var7 = var5 + var3 - (var6 ? 50 : 24) - 10;
      int var8 = var7 - 32;
      int var9 = var5 + 60;
      return new bidrlttswdcdyftowfe(var4, var5, var2, var3, var9, Math.max(var9, var8 - 6), var8, var7, var6);
   }
}
