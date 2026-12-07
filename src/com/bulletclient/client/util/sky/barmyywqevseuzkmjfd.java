package com.bulletclient.client.util.sky;

import org.joml.Matrix4f;

public final class barmyywqevseuzkmjfd {
   private barmyywqevseuzkmjfd() {
   }

   public static int bwtmjyoodldjlwlvais(int var0, int var1) {
      return var0 & 0xFF000000
         | (var0 >>> 16 & 0xFF) * (var1 >>> 16 & 0xFF) / 255 << 16
         | (var0 >>> 8 & 0xFF) * (var1 >>> 8 & 0xFF) / 255 << 8
         | (var0 & 0xFF) * (var1 & 0xFF) / 255;
   }

   public static Matrix4f bjbuqboszjjecjhwvtr(int var0, float var1) {
      return new Matrix4f()
         .zero()
         .m00((var0 >>> 16 & 0xFF) / 255.0F)
         .m01((var0 >>> 8 & 0xFF) / 255.0F)
         .m02((var0 & 0xFF) / 255.0F)
         .m03(Float.isFinite(var1) ? Math.max(0.0F, Math.min(1.0F, var1)) : 0.0F);
   }

   public static int bssjifcbliuubueddkh(int var0, int var1, float var2) {
      var2 = Float.isFinite(var2) ? Math.max(0.0F, Math.min(1.0F, var2)) : 0.0F;
      float var3 = (var0 >>> 16 & 0xFF) / 255.0F;
      float var4 = (var0 >>> 8 & 0xFF) / 255.0F;
      float var5 = (var0 & 0xFF) / 255.0F;
      float var6 = Math.max(var3, Math.max(var4, var5));
      float var7 = Math.min(var3, Math.min(var4, var5));
      float var8 = var6 > 1.0E-5 ? (var6 - var7) / var6 : 0.0F;
      float var9 = (var1 >>> 16 & 0xFF) / 255.0F;
      float var10 = (var1 >>> 8 & 0xFF) / 255.0F;
      float var11 = (var1 & 0xFF) / 255.0F;
      float var12 = Math.max(var9, Math.max(var10, var11));
      if (var12 > 1.0E-5) {
         var9 /= var12;
         var10 /= var12;
         var11 /= var12;
      } else {
         var11 = 0.0F;
         var10 = 0.0F;
         var9 = 0.0F;
      }

      var3 = var3 * (1.0F - var2) + (var6 * (1.0F - var8) + var9 * var6 * var8) * var2;
      var4 = var4 * (1.0F - var2) + (var6 * (1.0F - var8) + var10 * var6 * var8) * var2;
      var5 = var5 * (1.0F - var2) + (var6 * (1.0F - var8) + var11 * var6 * var8) * var2;
      return var0 & 0xFF000000
         | Math.round(Math.max(0.0F, Math.min(1.0F, var3)) * 255.0F) << 16
         | Math.round(Math.max(0.0F, Math.min(1.0F, var4)) * 255.0F) << 8
         | Math.round(Math.max(0.0F, Math.min(1.0F, var5)) * 255.0F);
   }
}
