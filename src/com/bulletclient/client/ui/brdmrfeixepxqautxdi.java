package com.bulletclient.client.ui;

public record brdmrfeixepxqautxdi(int visible, int hidden, int height) {
   public static brdmrfeixepxqautxdi fit(int var0, int var1, int var2, int var3, int var4, int var5) {
      var0 = Math.max(0, var0);
      var1 = Math.max(1, var1);
      var2 = Math.max(0, Math.min(var1 - 1, var2));
      var3 = Math.max(0, var3);
      var4 = Math.max(1, var4);
      var5 = Math.max(0, var5);
      long var6 = var3 + (long)var0 * var1 - (var0 == 0 ? 0 : var2);
      if (var6 <= var5) {
         return new brdmrfeixepxqautxdi(var0, 0, (int)var6);
      } else if (var5 < (long)var3 + var4) {
         return new brdmrfeixepxqautxdi(0, var0, 0);
      } else {
         int var8 = Math.min(var0, (var5 - var3 - var4) / var1);
         return new brdmrfeixepxqautxdi(var8, var0 - var8, var3 + var8 * var1 + var4);
      }
   }
}
