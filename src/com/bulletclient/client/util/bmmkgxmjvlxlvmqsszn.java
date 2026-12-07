package com.bulletclient.client.util;

public final class bmmkgxmjvlxlvmqsszn {
   private bmmkgxmjvlxlvmqsszn() {
   }

   public static int bvophianfmxfommakaa(double var0) {
      double var2 = Double.isFinite(var0) ? Math.clamp(var0, 30.0, 600.0) : 100.0;
      return (int)Math.clamp(Math.round(600.0 / var2), 1L, 20L);
   }

   public static double bxqegnymqbwnrqvpjqo(double var0) {
      double var2 = Double.isFinite(var0) ? var0 : 6.0;
      long var4 = Math.clamp(Math.round(var2), 1L, 20L);
      return 600.0 / var4;
   }
}
