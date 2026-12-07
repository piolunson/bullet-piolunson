package com.bulletclient.client.util;

public final class bvkoqxjmaylrctwytgg {
   private bvkoqxjmaylrctwytgg() {
   }

   public static float finite(float var0, float var1, float var2, float var3) {
      return Float.isFinite(var0) ? Math.clamp(var0, var1, var2) : var3;
   }

   public static float benumylyzzmtucdkghr(float var0, boolean var1) {
      float var2 = 0.94F + finite(var0 / 100.0F, 0.0F, 1.0F, 0.5F) * 0.055F;
      return var1 ? var2 : var2 + (1.0F - var2) * 0.5F;
   }

   public static float bfxqezogxjgsojjjzvw(float var0, boolean var1) {
      return Math.round(benumylyzzmtucdkghr(var0, var1) * 255.0F) / 255.0F;
   }

   public static int bdqicpzorlqgkkhgbee(int var0) {
      return Math.max(1, Math.clamp(var0, 1, 5) / 2);
   }

   public static float benumylyzzmtucdkghr(float var0, int var1, float var2) {
      float var3 = Float.isFinite(var0) ? Math.max(0.0F, var0) % 100.0F : 0.0F;
      float var4 = Math.clamp(var1, 0, 23) * 0.45F;
      float var5 = finite(var2, 0.0F, 2.0F, 2.0F);
      return (float)Math.sin(var3 * 4.5F + var4) * var5
         + (float)Math.sin(var3 * 1.7F + var4 * 2.1F) * (var5 * 0.5F)
         + (float)Math.sin(var3 * 7.3F + var4 * 3.7F) * (var5 * 0.32F)
         + (float)Math.sin(var3 * 2.3F + var4 * 1.3F) * (var5 * 0.45F)
         + (float)Math.sin(var3 * 0.61F + var4 * 0.7F) * (var5 * 0.35F);
   }

   public static float bhchzcpptyvoksmewkr(float var0, float var1, float var2) {
      float var3 = Float.isFinite(var1) ? Math.max(1.0F, var1) : 1.0F;
      float var4 = Float.isFinite(var2) ? Math.max(0.0F, var2) % 1000.0F : 0.0F;
      float var5 = var3 * 0.25F;
      float var6 = (var0 + var4 * 80.0F % (var3 * 0.5F)) / var5;
      int var7 = (int)Math.floor(var6);
      float var8 = var6 - var7;
      return Math.floorMod(var7, 2) == 0 ? var8 : 1.0F - var8;
   }

   public static boolean bkctflqpmnptkckehdv(float var0, float var1, boolean var2) {
      if (!var2) {
         return true;
      } else {
         return Float.isFinite(var0) && !(var0 < 0.0F) && !(var0 > 1.0F)
            ? var0 >= 0.9999999F || Float.isFinite(var1) && var1 >= 0.0F && var1 < 0.9999999F && Math.abs(var0 - var1) <= 1.0E-7F
            : false;
      }
   }
}
