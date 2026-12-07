package com.bulletclient.client.util;

public final class bftfkmpvfddwgqekpzz {
   private bftfkmpvfddwgqekpzz() {
   }

   public static double bgwhwihbukxgcmfkmlw(float var0, float var1, float var2, float var3) {
      if (Float.isFinite(var0)
         && Float.isFinite(var1)
         && Float.isFinite(var2)
         && Float.isFinite(var3)
         && !(Math.abs(var1) > 90.0F)
         && !(Math.abs(var3) > 90.0F)) {
         double var4 = Math.toRadians(Math.IEEEremainder((double)var2 - var0, 360.0));
         double var6 = Math.toRadians(var1);
         double var8 = Math.toRadians(var3);
         double var10 = Math.sin(var6) * Math.sin(var8) + Math.cos(var6) * Math.cos(var8) * Math.cos(var4);
         return Math.toDegrees(Math.acos(Math.clamp(var10, -1.0, 1.0)));
      } else {
         return Double.POSITIVE_INFINITY;
      }
   }
}
