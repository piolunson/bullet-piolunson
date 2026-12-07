package com.bulletclient.client.util.sky;

public final class bvvjsfohvxmiundfxqx {
   private bvvjsfohvxmiundfxqx() {
   }

   public static boolean bceshbgawqaxmizvrdy(String var0) {
      return "Twilight".equals(var0) || "Cloudscape".equals(var0) || "Daybreak".equals(var0) || "Deep Space".equals(var0);
   }

   public static int[] bkctflqpmnptkckehdv(String var0, int var1, int var2, float var3) {
      if (var1 >= 1 && var1 <= 2048) {
         float var4 = Float.isFinite(var3) ? Math.clamp(var3, 0.0F, 3.0F) : 1.0F;
         bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var5 = bfrjxfpdxdlqrpnzfum(var0);
         int var6 = var1 * 3;
         int[] var7 = new int[var6 * var1 * 2];

         for (int var8 = 0; var8 < bxncoqjatpdqxpxgouc.buorvgnxbbbvqhnhvju.length; var8++) {
            float[] var9 = bxncoqjatpdqxpxgouc.buorvgnxbbbvqhnhvju[var8];

            for (int var10 = 0; var10 < var1; var10++) {
               float var11 = (var10 + 0.5F) / var1;
               int var12 = (var8 / 3 * var1 + var10) * var6 + var8 % 3 * var1;

               for (int var13 = 0; var13 < var1; var13++) {
                  float var14 = (var13 + 0.5F) / var1;
                  float var15 = bvvjsfohvxmiundfxqx(bvvjsfohvxmiundfxqx(var9[0], var9[9], var14), bvvjsfohvxmiundfxqx(var9[3], var9[6], var14), var11);
                  float var16 = bvvjsfohvxmiundfxqx(bvvjsfohvxmiundfxqx(var9[1], var9[10], var14), bvvjsfohvxmiundfxqx(var9[4], var9[7], var14), var11);
                  float var17 = bvvjsfohvxmiundfxqx(bvvjsfohvxmiundfxqx(var9[2], var9[11], var14), bvvjsfohvxmiundfxqx(var9[5], var9[8], var14), var11);
                  float var18 = 1.0F / (float)Math.sqrt(var15 * var15 + var16 * var16 + var17 * var17);
                  var7[var12 + var13] = bkctflqpmnptkckehdv(var5, var15 * var18, var16 * var18, var17 * var18, var2, var4);
               }
            }
         }

         return var7;
      } else {
         throw new IllegalArgumentException("Unsupported sky tile size");
      }
   }

   public static int bkctflqpmnptkckehdv(String var0, float var1, float var2, float var3, int var4, float var5) {
      float var6 = (float)Math.sqrt(var1 * var1 + var2 * var2 + var3 * var3);
      if (Float.isFinite(var6) && !(var6 <= 0.0F)) {
         float var7 = Float.isFinite(var5) ? Math.clamp(var5, 0.0F, 3.0F) : 1.0F;
         return bkctflqpmnptkckehdv(bfrjxfpdxdlqrpnzfum(var0), var1 / var6, var2 / var6, var3 / var6, var4, var7);
      } else {
         throw new IllegalArgumentException("Invalid sky direction");
      }
   }

   private static int bkctflqpmnptkckehdv(bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var0, float var1, float var2, float var3, int var4, float var5) {
      float var6 = btewvctgzwuxdhjclwb(-0.18F, 0.8F, var2);
      float var7 = (float)Math.exp(-Math.abs(var2 - 0.015F) * 8.0F);
      float var8 = btktsyzjpevueiiqpxe(var1 * 0.6F + var3 * 0.8F);
      float var9 = 0.64F + 0.36F * var8;
      float var10 = bvvjsfohvxmiundfxqx(var1 * 3.2F, var2 * 4.1F, var3 * 3.2F, var4);
      float var11 = bsxubcxqdnuuobulofm(var1 * 15.0F + 29.0F, var2 * 15.0F, var3 * 15.0F, var4 ^ 12347);
      float var12 = btewvctgzwuxdhjclwb(var0.coverage, var0.coverage + 0.24F, var10 + var11 * 0.06F);
      float var13 = btewvctgzwuxdhjclwb(var0.coverage - 0.12F, var0.coverage + 0.06F, var10);
      float var14 = btewvctgzwuxdhjclwb(-0.3F, 0.22F, var2);
      float var15 = (var12 * 0.76F + var13 * 0.24F) * var14;
      float var16 = btktsyzjpevueiiqpxe((var13 - var12) * 2.0F + var11 * 0.11F);
      float var17 = btktsyzjpevueiiqpxe(0.36F + (0.5F + 0.5F * var1 * 0.6F + var3 * 0.4F) * 0.48F + var16 * 0.65F);
      float var18 = bkctflqpmnptkckehdv(var0, 0, var6, var7 * var9, var15, var17, var5);
      float var19 = bkctflqpmnptkckehdv(var0, 1, var6, var7 * var9, var15, var17, var5);
      float var20 = bkctflqpmnptkckehdv(var0, 2, var6, var7 * var9, var15, var17, var5);
      float var21 = (bsxubcxqdnuuobulofm(var1 * 1103.0F, var2 * 1103.0F, var3 * 1103.0F, var4 ^ 6719) - 0.5F) / 255.0F;
      return 0xFF000000 | brjmflnnuwtobramjjj(var18, var21) << 16 | brjmflnnuwtobramjjj(var19, var21) << 8 | brjmflnnuwtobramjjj(var20, var21);
   }

   private static float bkctflqpmnptkckehdv(bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var0, int var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = bvvjsfohvxmiundfxqx(var0.horizon[var1], var0.zenith[var1], var2) + var0.glow[var1] * var3;
      float var8 = bvvjsfohvxmiundfxqx(var0.shadow[var1], var0.light[var1], var5) * (0.35F + 0.65F * var6);
      return bvvjsfohvxmiundfxqx(var7, var8, var4 * var0.opacity);
   }

   private static int brjmflnnuwtobramjjj(float var0, float var1) {
      float var2 = 1.0F - (float)Math.exp(-Math.max(0.0F, var0) * 1.35F);
      float var3 = var2 <= 0.0031308F ? var2 * 12.92F : 1.055F * (float)Math.pow(var2, 0.4166666666666667) - 0.055F;
      return Math.clamp(Math.round((var3 + var1) * 255.0F), 0, 255);
   }

   private static float bvvjsfohvxmiundfxqx(float var0, float var1, float var2, int var3) {
      float var4 = bsxubcxqdnuuobulofm(var0, var1, var2, var3) * 0.57F;
      var4 += bsxubcxqdnuuobulofm(var0 * 2.03F + 13.0F, var1 * 2.03F - 7.0F, var2 * 2.03F, var3) * 0.29F;
      return var4 + bsxubcxqdnuuobulofm(var0 * 4.11F, var1 * 4.11F + 17.0F, var2 * 4.11F - 23.0F, var3) * 0.14F;
   }

   private static float bsxubcxqdnuuobulofm(float var0, float var1, float var2, int var3) {
      int var4 = (int)Math.floor(var0);
      int var5 = (int)Math.floor(var1);
      int var6 = (int)Math.floor(var2);
      float var7 = bwhkeubfxxvlrrnioru(var0 - var4);
      float var8 = bwhkeubfxxvlrrnioru(var1 - var5);
      float var9 = bwhkeubfxxvlrrnioru(var2 - var6);
      float var10 = bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya(var4, var5, var6, var3), bzkstwxwvmfnbzwwxya(var4 + 1, var5, var6, var3), var7);
      float var11 = bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya(var4, var5 + 1, var6, var3), bzkstwxwvmfnbzwwxya(var4 + 1, var5 + 1, var6, var3), var7);
      float var12 = bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya(var4, var5, var6 + 1, var3), bzkstwxwvmfnbzwwxya(var4 + 1, var5, var6 + 1, var3), var7);
      float var13 = bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya(var4, var5 + 1, var6 + 1, var3), bzkstwxwvmfnbzwwxya(var4 + 1, var5 + 1, var6 + 1, var3), var7);
      return bvvjsfohvxmiundfxqx(bvvjsfohvxmiundfxqx(var10, var11, var8), bvvjsfohvxmiundfxqx(var12, var13, var8), var9);
   }

   private static float bzkstwxwvmfnbzwwxya(int var0, int var1, int var2, int var3) {
      int var4 = var0 * 374761393 + var1 * 668265263 + var2 * 1274126177 + var3 * 1013904223;
      var4 = (var4 ^ var4 >>> 13) * 1274126177;
      return ((var4 ^ var4 >>> 16) & 16777215) / 1.6777215E7F;
   }

   private static float bwhkeubfxxvlrrnioru(float var0) {
      return var0 * var0 * var0 * (var0 * (var0 * 6.0F - 15.0F) + 10.0F);
   }

   private static float bvvjsfohvxmiundfxqx(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static float btktsyzjpevueiiqpxe(float var0) {
      return Math.clamp(var0, 0.0F, 1.0F);
   }

   private static float btewvctgzwuxdhjclwb(float var0, float var1, float var2) {
      float var3 = btktsyzjpevueiiqpxe((var2 - var0) / (var1 - var0));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv bfrjxfpdxdlqrpnzfum(String var0) {
      return switch (var0) {
         case "Cloudscape" -> new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(
            new float[]{0.36F, 0.52F, 0.7F},
            new float[]{0.045F, 0.16F, 0.38F},
            new float[]{0.13F, 0.1F, 0.065F},
            new float[]{0.19F, 0.27F, 0.39F},
            new float[]{0.93F, 0.96F, 1.0F},
            0.45F,
            0.97F
         );
         case "Daybreak" -> new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(
            new float[]{0.32F, 0.13F, 0.22F},
            new float[]{0.025F, 0.055F, 0.15F},
            new float[]{0.46F, 0.17F, 0.065F},
            new float[]{0.11F, 0.075F, 0.16F},
            new float[]{0.77F, 0.38F, 0.28F},
            0.55F,
            0.81F
         );
         case "Deep Space" -> new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(
            new float[]{0.055F, 0.026F, 0.12F},
            new float[]{0.004F, 0.006F, 0.023F},
            new float[]{0.055F, 0.019F, 0.095F},
            new float[]{0.022F, 0.012F, 0.055F},
            new float[]{0.15F, 0.065F, 0.27F},
            0.53F,
            0.9F
         );
         default -> new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(
            new float[]{0.23F, 0.095F, 0.34F},
            new float[]{0.013F, 0.009F, 0.048F},
            new float[]{0.2F, 0.065F, 0.14F},
            new float[]{0.06F, 0.028F, 0.115F},
            new float[]{0.45F, 0.23F, 0.65F},
            0.47F,
            0.91F
         );
      };
   }

   private record bkctflqpmnptkckehdv(float[] horizon, float[] zenith, float[] glow, float[] shadow, float[] light, float coverage, float opacity) {
   }
}
