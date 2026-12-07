package com.bulletclient.client.util;

public record bdraggquazcrhanxrbg(int minX, int minZ, int maxX, int maxZ) {
   public static bdraggquazcrhanxrbg around(double var0, double var2, double var4) {
      if (!Double.isFinite(var0) || !Double.isFinite(var2) || !Double.isFinite(var4)) {
         return new bdraggquazcrhanxrbg(1, 1, 0, 0);
      } else {
         return var4 <= 0.0
            ? new bdraggquazcrhanxrbg(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE)
            : new bdraggquazcrhanxrbg(
               bdejksrmwayuyclfdun.bgwhohbsujpuiemlvcw(var0 - var4),
               bdejksrmwayuyclfdun.bgwhohbsujpuiemlvcw(var2 - var4),
               bdejksrmwayuyclfdun.bgwhohbsujpuiemlvcw(var0 + var4),
               bdejksrmwayuyclfdun.bgwhohbsujpuiemlvcw(var2 + var4)
            );
      }
   }

   public boolean contains(int var1, int var2) {
      return var1 >= this.minX && var1 <= this.maxX && var2 >= this.minZ && var2 <= this.maxZ;
   }
}
