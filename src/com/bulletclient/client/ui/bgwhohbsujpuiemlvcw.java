package com.bulletclient.client.ui;

import java.awt.Color;

public final class bgwhohbsujpuiemlvcw {
   public static float bhvdvppnlbjgaonttre(int var0, int var1, int var2) {
      return btktsyzjpevueiiqpxe((float)(var0 - var1) / Math.max(1, var2 - 1));
   }

   public static float btktsyzjpevueiiqpxe(float var0) {
      return !Float.isFinite(var0) ? 0.0F : Math.max(0.0F, Math.min(1.0F, var0));
   }

   public static int brtrqdjaojhkiehriqq(float var0, float var1, float var2) {
      var0 = Float.isFinite(var0) ? var0 - (float)Math.floor(var0) : 0.0F;
      return Color.HSBtoRGB(var0, btktsyzjpevueiiqpxe(var1), btktsyzjpevueiiqpxe(var2));
   }

   public static int bqvfnbleutdmpguxhqn(float var0, float var1, float var2) {
      return 0xFF000000
         | Math.round(btktsyzjpevueiiqpxe(var0) * 255.0F) << 16
         | Math.round(btktsyzjpevueiiqpxe(var1) * 255.0F) << 8
         | Math.round(btktsyzjpevueiiqpxe(var2) * 255.0F);
   }

   public static float[] bxespupezflugvkonkt(int var0) {
      return Color.RGBtoHSB(var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, null);
   }

   public static Integer brldcjxawxwtrmxcasb(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String var1 = var0.trim();
         if (var1.startsWith("#")) {
            var1 = var1.substring(1);
         }

         return !var1.matches("[0-9a-fA-F]{6}") ? null : Integer.parseInt(var1, 16);
      }
   }

   private bgwhohbsujpuiemlvcw() {
   }
}
