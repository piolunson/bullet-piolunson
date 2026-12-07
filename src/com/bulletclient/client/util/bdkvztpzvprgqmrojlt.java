package com.bulletclient.client.util;

public record bdkvztpzvprgqmrojlt(int base, int energy, int highlight) {
   public bdkvztpzvprgqmrojlt(int base, int energy, int highlight) {
      base &= 16777215;
      energy &= 16777215;
      highlight &= 16777215;
      this.base = base;
      this.energy = energy;
      this.highlight = highlight;
   }

   public static bdkvztpzvprgqmrojlt theme(int var0) {
      return new bdkvztpzvprgqmrojlt(blend(197898, var0, 0.055), var0, blend(var0, 16777215, 0.76));
   }

   public static int blend(int var0, int var1, double var2) {
      double var4 = Math.max(0.0, Math.min(1.0, var2));
      int var6 = 0;

      for (int var10 : new int[]{16, 8, 0}) {
         int var11 = var0 >>> var10 & 0xFF;
         int var12 = var1 >>> var10 & 0xFF;
         var6 |= (int)Math.round(var11 + (var12 - var11) * var4) << var10;
      }

      return var6;
   }
}
