package com.bulletclient.client.util;

public final class bfffzjbzjdwjdfmymxy {
   private static final float[] bfyaqkcbvcmsocpcfmy = new float[]{1.0F, 2.0F, 3.0F, 4.0F, 6.0F, 8.0F, 12.0F, 16.0F};

   private bfffzjbzjdwjdfmymxy() {
   }

   public static float benumylyzzmtucdkghr(double var0, double var2, int var4, int var5) {
      if (!Double.isFinite(var0) || var0 <= 0.0) {
         var0 = 1.0;
      }

      if (!Double.isFinite(var2) || var2 <= 0.0) {
         var2 = 1.0;
      }

      double var6 = Math.max(0.5, Math.min(Math.max(1, var4) / 1920.0, Math.max(1, var5) / 1080.0));
      return (float)(var0 * 2.0 * var6 / var2);
   }

   public static float bdibcdiylgblhqvgqrd(double var0) {
      if (Double.isFinite(var0) && !(var0 <= 0.0)) {
         for (float var5 : bfyaqkcbvcmsocpcfmy) {
            if (var5 >= var0 - 1.0E-6) {
               return var5;
            }
         }

         return 16.0F;
      } else {
         return 2.0F;
      }
   }

   public static int bfxqezogxjgsojjjzvw(double var0, int var2, int var3) {
      if (!Double.isFinite(var0)) {
         var0 = 2.0;
      }

      int var4 = Math.max(1, (int)Math.ceil(var0 / 2.0));
      return Math.min(var4, Math.max(1, var3 / Math.max(1, var2)));
   }
}
