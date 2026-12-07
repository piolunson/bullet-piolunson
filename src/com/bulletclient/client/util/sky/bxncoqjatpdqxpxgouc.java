package com.bulletclient.client.util.sky;

import java.util.Random;
import java.util.stream.IntStream;

public final class bxncoqjatpdqxpxgouc {
   public static final float[][] buorvgnxbbbvqhnhvju = new float[][]{
      {-1.0F, -1.0F, -1.0F, -1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 1.0F, -1.0F, -1.0F},
      {-1.0F, 1.0F, 1.0F, -1.0F, 1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 1.0F, 1.0F},
      {-1.0F, 1.0F, -1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, -1.0F},
      {1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, 1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F},
      {1.0F, 1.0F, 1.0F, 1.0F, -1.0F, 1.0F, -1.0F, -1.0F, 1.0F, -1.0F, 1.0F, 1.0F},
      {-1.0F, 1.0F, 1.0F, -1.0F, -1.0F, 1.0F, -1.0F, -1.0F, -1.0F, -1.0F, 1.0F, -1.0F}
   };
   public static final String[] bqpdlxsrohzvogtqwfw = com.bulletclient.client.util.sky.bfxqezogxjgsojjjzvw.bmwdyiontyuvwydnbbh();

   private bxncoqjatpdqxpxgouc() {
   }

   private static bxncoqjatpdqxpxgouc.bfxqezogxjgsojjjzvw bxjhfenqzeprzohqnlr(String var0) {
      return switch (var0) {
         case "Bullet" -> new bxncoqjatpdqxpxgouc.bfxqezogxjgsojjjzvw(
            new float[][]{
               {0.0F, 0.0F, 0.0F},
               {0.13F, 0.0015F, 0.003F},
               {0.34F, 0.003F, 0.008F},
               {0.67F, 0.006F, 0.015F},
               {1.0F, 0.012F, 0.028F},
               {1.3F, 0.022F, 0.04F},
               {1.55F, 0.032F, 0.055F},
               {1.85F, 0.05F, 0.072F}
            },
            new float[]{0.02F, 3.5E-4F, 5.5E-4F},
            new float[]{0.018F, 3.0E-4F, 5.0E-4F},
            2.8F,
            0.36F,
            0.62F,
            1.0F
         );
         case "Nebula" -> new bxncoqjatpdqxpxgouc.bfxqezogxjgsojjjzvw(
            new float[][]{
               {0.0F, 0.0F, 0.0F},
               {0.05F, 0.02F, 0.11F},
               {0.17F, 0.05F, 0.28F},
               {0.36F, 0.08F, 0.4F},
               {0.62F, 0.14F, 0.44F},
               {0.88F, 0.32F, 0.5F},
               {1.0F, 0.66F, 0.7F},
               {1.0F, 0.94F, 0.9F}
            },
            new float[]{0.01F, 0.006F, 0.018F},
            new float[]{0.006F, 0.005F, 0.016F},
            2.5F,
            0.42F,
            0.45F,
            1.0F
         );
         case "Ember" -> new bxncoqjatpdqxpxgouc.bfxqezogxjgsojjjzvw(
            new float[][]{
               {0.0F, 0.0F, 0.0F},
               {0.09F, 0.03F, 0.02F},
               {0.24F, 0.07F, 0.04F},
               {0.46F, 0.13F, 0.05F},
               {0.72F, 0.25F, 0.07F},
               {0.94F, 0.45F, 0.14F},
               {1.0F, 0.72F, 0.36F},
               {1.0F, 0.95F, 0.8F}
            },
            new float[]{0.014F, 0.007F, 0.005F},
            new float[]{0.01F, 0.006F, 0.006F},
            2.6F,
            0.3F,
            0.75F,
            0.95F
         );
         case "Void" -> new bxncoqjatpdqxpxgouc.bfxqezogxjgsojjjzvw(
            new float[][]{
               {0.0F, 0.0F, 0.0F},
               {0.02F, 0.03F, 0.09F},
               {0.04F, 0.07F, 0.19F},
               {0.07F, 0.13F, 0.33F},
               {0.12F, 0.22F, 0.5F},
               {0.22F, 0.38F, 0.7F},
               {0.48F, 0.64F, 0.9F},
               {0.86F, 0.93F, 1.0F}
            },
            new float[]{0.004F, 0.005F, 0.013F},
            new float[]{0.005F, 0.007F, 0.018F},
            2.3F,
            0.36F,
            0.3F,
            1.35F
         );
         case "Emerald" -> new bxncoqjatpdqxpxgouc.bfxqezogxjgsojjjzvw(
            new float[][]{
               {0.0F, 0.0F, 0.0F},
               {0.001F, 0.14F, 0.014F},
               {0.003F, 0.34F, 0.035F},
               {0.007F, 0.62F, 0.062F},
               {0.012F, 0.9F, 0.09F},
               {0.021F, 1.1F, 0.12F},
               {0.034F, 1.3F, 0.16F},
               {0.055F, 1.5F, 0.2F}
            },
            new float[]{4.0E-4F, 0.022F, 0.0024F},
            new float[]{3.0E-4F, 0.018F, 0.0017F},
            2.75F,
            0.34F,
            0.4F,
            1.05F
         );
         default -> new bxncoqjatpdqxpxgouc.bfxqezogxjgsojjjzvw(
            new float[][]{
               {0.0F, 0.0F, 0.0F},
               {0.02F, 0.05F, 0.12F},
               {0.03F, 0.14F, 0.29F},
               {0.04F, 0.28F, 0.46F},
               {0.08F, 0.49F, 0.62F},
               {0.18F, 0.74F, 0.76F},
               {0.48F, 0.94F, 0.88F},
               {0.9F, 1.0F, 0.98F}
            },
            new float[]{0.003F, 0.008F, 0.015F},
            new float[]{0.004F, 0.01F, 0.02F},
            2.6F,
            0.38F,
            0.35F,
            1.15F
         );
      };
   }

   public static int[] bvvjsfohvxmiundfxqx(String var0, int var1, int var2) {
      return bkctflqpmnptkckehdv(var0, var1, var2, 0.0F, 1.0F);
   }

   public static int[] bkctflqpmnptkckehdv(String var0, int var1, int var2, float var3, float var4) {
      if (bvvjsfohvxmiundfxqx.bceshbgawqaxmizvrdy(var0)) {
         return bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var0, var1, var2, var4);
      } else {
         bxncoqjatpdqxpxgouc.bfxqezogxjgsojjjzvw var5 = bxjhfenqzeprzohqnlr(var0);
         bxncoqjatpdqxpxgouc.bfxqezogxjgsojjjzvw var6 = new bxncoqjatpdqxpxgouc.bfxqezogxjgsojjjzvw(
            var5.ramp(), var5.dust(), var5.haze(), var5.gain() * var4, var5.bandTilt(), var5.starWarmth(), 0.0F
         );
         bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv var7 = new bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv(var2);
         float[][] var8 = bkctflqpmnptkckehdv(var6, var2);
         int var9 = var1 * 3;
         int[] var10 = new int[var9 * var1 * 2];

         for (int var11 = 0; var11 < 6; var11++) {
            float[] var12 = bkctflqpmnptkckehdv(var11, var1, var6, var7, var8);
            bkctflqpmnptkckehdv(var10, var12, var11, var1, var9, var2);
         }

         return var10;
      }
   }

   private static float[][] bkctflqpmnptkckehdv(bxncoqjatpdqxpxgouc.bfxqezogxjgsojjjzvw var0, int var1) {
      Random var2 = new Random(var1 * 6364136223846793005L + 2654435769L);
      float var3 = var0.bandTilt() * (float) Math.PI;
      float var4 = var2.nextFloat() * (float) Math.PI * 2.0F;
      float[] var5 = new float[]{(float)(Math.sin(var3) * Math.cos(var4)), (float)Math.cos(var3), (float)(Math.sin(var3) * Math.sin(var4))};
      float[][] var6 = new float[9][];
      var6[0] = var5;

      for (int var7 = 1; var7 < 9; var7++) {
         var6[var7] = new float[]{var2.nextFloat() * 40.0F - 20.0F, var2.nextFloat() * 40.0F - 20.0F, var2.nextFloat() * 40.0F - 20.0F};
      }

      return var6;
   }

   private static float[] bkctflqpmnptkckehdv(
      int var0, int var1, bxncoqjatpdqxpxgouc.bfxqezogxjgsojjjzvw var2, bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv var3, float[][] var4
   ) {
      float[] var5 = new float[var1 * var1 * 3];
      float[] var6 = buorvgnxbbbvqhnhvju[var0];
      float[] var7 = var4[0];
      IntStream.range(0, var1)
         .parallel()
         .forEach(
            var7x -> {
               float var8 = (var7x + 0.5F) / var1;

               for (int var9 = 0; var9 < var1; var9++) {
                  float var10 = (var9 + 0.5F) / var1;
                  float var11 = bdyoawrbljahdmcyqqi(var6[0], var6[9], var10);
                  float var12 = bdyoawrbljahdmcyqqi(var6[3], var6[6], var10);
                  float var13 = bdyoawrbljahdmcyqqi(var6[1], var6[10], var10);
                  float var14 = bdyoawrbljahdmcyqqi(var6[4], var6[7], var10);
                  float var15 = bdyoawrbljahdmcyqqi(var6[2], var6[11], var10);
                  float var16 = bdyoawrbljahdmcyqqi(var6[5], var6[8], var10);
                  float var17 = bdyoawrbljahdmcyqqi(var11, var12, var8);
                  float var18 = bdyoawrbljahdmcyqqi(var13, var14, var8);
                  float var19 = bdyoawrbljahdmcyqqi(var15, var16, var8);
                  float var20 = 1.0F / (float)Math.sqrt(var17 * var17 + var18 * var18 + var19 * var19);
                  var17 *= var20;
                  var18 *= var20;
                  var19 *= var20;
                  float var21 = var17 * var7[0] + var18 * var7[1] + var19 * var7[2];
                  float var22 = var3.bgwhwihbukxgcmfkmlw(var17 * 1.3F + var4[1][0], var18 * 1.3F + var4[1][1], var19 * 1.3F + var4[1][2], 4);
                  float var23 = 0.15F
                     + 0.14F * (0.5F + 0.5F * var3.bgwhwihbukxgcmfkmlw(var17 * 0.8F + var4[2][0], var18 * 0.8F + var4[2][1], var19 * 0.8F + var4[2][2], 3));
                  float var24 = (var21 - 0.11F * var22) / var23;
                  float var25 = (float)Math.exp(-var24 * var24);
                  float var26 = var17 * 2.4F;
                  float var27 = var18 * 2.4F;
                  float var28 = var19 * 2.4F;
                  float var29 = var3.bgwhwihbukxgcmfkmlw(var26 + var4[3][0], var27 + var4[3][1], var28 + var4[3][2], 4);
                  float var30 = var3.bgwhwihbukxgcmfkmlw(var26 + var4[4][0], var27 + var4[4][1], var28 + var4[4][2], 4);
                  float var31 = var3.bgwhwihbukxgcmfkmlw(var26 + var4[5][0], var27 + var4[5][1], var28 + var4[5][2], 4);
                  float var32 = var26 + 0.95F * var29;
                  float var33 = var27 + 0.95F * var30;
                  float var34 = var28 + 0.95F * var31;
                  float var35 = bqvfnbleutdmpguxhqn(0.52F + 0.62F * var3.bgwhwihbukxgcmfkmlw(var32, var33, var34, 6));
                  var35 *= var35;
                  float var36 = var3.brtrqdjaojhkiehriqq(var32 * 2.05F + var4[6][0], var33 * 2.05F + var4[6][1], var34 * 2.05F + var4[6][2], 5);
                  float var37 = var25 * var35 * (0.3F + 1.05F * var36);
                  float var38 = bqvfnbleutdmpguxhqn(
                     0.5F + 0.5F * var3.bgwhwihbukxgcmfkmlw(var17 * 3.0F + var4[7][0], var18 * 3.0F + var4[7][1], var19 * 3.0F + var4[7][2], 3)
                  );
                  var37 *= 0.22F + 2.0F * var38 * var38;
                  float var39 = var3.brtrqdjaojhkiehriqq(var17 * 3.3F + var4[8][0], var18 * 3.3F + var4[8][1], var19 * 3.3F + var4[8][2], 4);
                  float var40 = bzkstwxwvmfnbzwwxya(0.42F, 0.92F, var39) * var25;
                  var37 *= 1.0F - 0.82F * var40;
                  float var41 = bqvfnbleutdmpguxhqn(var37 * var2.gain());
                  float[][] var42 = var2.ramp();
                  float var43 = var41 * (var42.length - 1);
                  int var44 = Math.min((int)var43, var42.length - 2);
                  float var45 = var43 - var44;
                  float var46 = bdyoawrbljahdmcyqqi(var42[var44][0], var42[var44 + 1][0], var45);
                  float var47 = bdyoawrbljahdmcyqqi(var42[var44][1], var42[var44 + 1][1], var45);
                  float var48 = bdyoawrbljahdmcyqqi(var42[var44][2], var42[var44 + 1][2], var45);
                  float var49 = 1.0F - 0.55F * var40;
                  float var50 = 0.35F + 0.65F * var25;
                  int var51 = (var7x * var1 + var9) * 3;
                  var5[var51] = var46 * var49 + var2.haze()[0] * var50 + var2.dust()[0] * var40;
                  var5[var51 + 1] = var47 * var49 + var2.haze()[1] * var50 + var2.dust()[1] * var40;
                  var5[var51 + 2] = var48 * var49 + var2.haze()[2] * var50 + var2.dust()[2] * var40;
               }
            }
         );
      return var5;
   }

   private static bxncoqjatpdqxpxgouc.benumylyzzmtucdkghr[] bkctflqpmnptkckehdv(bxncoqjatpdqxpxgouc.bfxqezogxjgsojjjzvw var0, int var1, int var2, float[] var3) {
      Random var4 = new Random(var1 * 25214903917L + 17L);
      int var5 = (int)(8800.0F * var0.starDensity() * (var2 / 512.0F) * (var2 / 512.0F));
      bxncoqjatpdqxpxgouc.benumylyzzmtucdkghr[] var6 = new bxncoqjatpdqxpxgouc.benumylyzzmtucdkghr[var5];
      float var7 = var2 / 512.0F;

      for (int var8 = 0; var8 < var5; var8++) {
         while (true) {
            float var9 = (float)var4.nextGaussian();
            float var10 = (float)var4.nextGaussian();
            float var11 = (float)var4.nextGaussian();
            float var12 = (float)Math.sqrt(var9 * var9 + var10 * var10 + var11 * var11);
            if (!(var12 < 1.0E-4F)) {
               var9 /= var12;
               var10 /= var12;
               var11 /= var12;
               float var13 = (var9 * var3[0] + var10 * var3[1] + var11 * var3[2]) / 0.45F;
               if (var4.nextFloat() < 0.34F + 0.66F * (float)Math.exp(-var13 * var13)) {
                  var12 = (float)Math.pow(var4.nextFloat(), 6.0);
                  var13 = var4.nextFloat();
                  float[] var14 = bsnsgoscledcgljnroo(var13, var0.starWarmth());
                  float var15 = 0.085F + 2.15F * var12;
                  var6[var8] = new bxncoqjatpdqxpxgouc.benumylyzzmtucdkghr(
                     var9, var10, var11, (0.4F + 0.9F * var12) * var7, var14[0] * var15, var14[1] * var15, var14[2] * var15, var12 > 0.988F
                  );
                  break;
               }
            }
         }
      }

      return var6;
   }

   private static float[] bsnsgoscledcgljnroo(float var0, float var1) {
      float var2 = bqvfnbleutdmpguxhqn((var0 - 0.5F) * 1.7F + 0.5F + (var1 - 0.5F) * 0.5F);
      if (var2 < 0.5F) {
         float var4 = var2 * 2.0F;
         return new float[]{bdyoawrbljahdmcyqqi(1.0F, 1.0F, var4), bdyoawrbljahdmcyqqi(0.68F, 0.93F, var4), bdyoawrbljahdmcyqqi(0.42F, 0.86F, var4)};
      } else {
         float var3 = (var2 - 0.5F) * 2.0F;
         return new float[]{bdyoawrbljahdmcyqqi(1.0F, 0.72F, var3), bdyoawrbljahdmcyqqi(0.93F, 0.83F, var3), bdyoawrbljahdmcyqqi(0.86F, 1.0F, var3)};
      }
   }

   private static void bkctflqpmnptkckehdv(float[] var0, int var1, int var2, bxncoqjatpdqxpxgouc.benumylyzzmtucdkghr[] var3) {
      float[] var4 = buorvgnxbbbvqhnhvju[var1];
      float var5 = var4[0];
      float var6 = var4[1];
      float var7 = var4[2];
      float var8 = var4[9] - var5;
      float var9 = var4[10] - var6;
      float var10 = var4[11] - var7;
      float var11 = var4[3] - var5;
      float var12 = var4[4] - var6;
      float var13 = var4[5] - var7;
      float var14 = var9 * var13 - var10 * var12;
      float var15 = var10 * var11 - var8 * var13;
      float var16 = var8 * var12 - var9 * var11;
      float var17 = var5 * var14 + var6 * var15 + var7 * var16;

      for (bxncoqjatpdqxpxgouc.benumylyzzmtucdkghr var21 : var3) {
         float var22 = var21.x() * var14 + var21.y() * var15 + var21.z() * var16;
         if (!(var22 <= 1.0E-4F)) {
            float var23 = var17 / var22;
            if (!(var23 <= 0.0F)) {
               float var24 = var21.x() * var23 - var5;
               float var25 = var21.y() * var23 - var6;
               float var26 = var21.z() * var23 - var7;
               float var27 = (var24 * var8 + var25 * var9 + var26 * var10) / (var8 * var8 + var9 * var9 + var10 * var10);
               float var28 = (var24 * var11 + var25 * var12 + var26 * var13) / (var11 * var11 + var12 * var12 + var13 * var13);
               float var29 = var27 * var2 - 0.5F;
               float var30 = var28 * var2 - 0.5F;
               float var31 = var21.radius() * (var21.spikes() ? 6.0F : 2.8F) + 1.5F;
               if (!(var29 < -var31) && !(var30 < -var31) && !(var29 > var2 + var31) && !(var30 > var2 + var31)) {
                  bkctflqpmnptkckehdv(var0, var2, var21, var29, var30, var31);
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(float[] var0, int var1, bxncoqjatpdqxpxgouc.benumylyzzmtucdkghr var2, float var3, float var4, float var5) {
      int var6 = Math.max(0, (int)Math.floor(var3 - var5));
      int var7 = Math.min(var1 - 1, (int)Math.ceil(var3 + var5));
      int var8 = Math.max(0, (int)Math.floor(var4 - var5));
      int var9 = Math.min(var1 - 1, (int)Math.ceil(var4 + var5));
      float var10 = var2.radius();
      float var11 = var10 * 2.6F;

      for (int var12 = var8; var12 <= var9; var12++) {
         float var13 = var12 - var4;

         for (int var14 = var6; var14 <= var7; var14++) {
            float var15 = var14 - var3;
            float var16 = var15 * var15 + var13 * var13;
            float var17 = (float)Math.exp(-var16 / (var10 * var10) * 2.3F);
            var17 += 0.05F * (float)Math.exp(-var16 / (var11 * var11) * 1.3F);
            if (var2.spikes()) {
               float var18 = var10 * 5.0F;
               float var19 = var10 * 0.3F;
               var17 += 0.2F * (float)Math.exp(-(var15 * var15) / (var19 * var19) - var13 * var13 / (var18 * var18));
               var17 += 0.2F * (float)Math.exp(-(var13 * var13) / (var19 * var19) - var15 * var15 / (var18 * var18));
            }

            if (!(var17 < 0.004F)) {
               int var22 = (var12 * var1 + var14) * 3;
               var0[var22] += var2.r() * var17;
               var0[var22 + 1] = var0[var22 + 1] + var2.g() * var17;
               var0[var22 + 2] = var0[var22 + 2] + var2.b() * var17;
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(int[] var0, float[] var1, int var2, int var3, int var4, int var5) {
      int var6 = var2 % 3 * var3;
      int var7 = var2 / 3 * var3;

      for (int var8 = 0; var8 < var3; var8++) {
         int var9 = (var7 + var8) * var4 + var6;

         for (int var10 = 0; var10 < var3; var10++) {
            int var11 = (var8 * var3 + var10) * 3;
            int var12 = (var10 * 374761393 + var8 * 668265263 + var2 * Integer.MAX_VALUE + var5) * 1274126177;
            var12 ^= var12 >>> 15;
            float var13 = ((var12 & 65535) / 65535.0F - 0.5F) / 255.0F;
            int var14 = bpzotoruksazpirqayu(var1[var11], var13);
            int var15 = bpzotoruksazpirqayu(var1[var11 + 1], var13);
            int var16 = bpzotoruksazpirqayu(var1[var11 + 2], var13);
            var0[var9 + var10] = 0xFF000000 | var14 << 16 | var15 << 8 | var16;
         }
      }
   }

   private static int bpzotoruksazpirqayu(float var0, float var1) {
      float var2 = 1.0F - (float)Math.exp(-Math.max(var0, 0.0F) * 1.35F);
      float var3 = var2 <= 0.0031308F ? var2 * 12.92F : 1.055F * (float)Math.pow(var2, 0.4166666666666667) - 0.055F;
      return Math.min(255, Math.max(0, Math.round((var3 + var1) * 255.0F)));
   }

   private static float bdyoawrbljahdmcyqqi(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static float bqvfnbleutdmpguxhqn(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   private static float bzkstwxwvmfnbzwwxya(float var0, float var1, float var2) {
      float var3 = bqvfnbleutdmpguxhqn((var2 - var0) / (var1 - var0));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private record benumylyzzmtucdkghr(float x, float y, float z, float radius, float r, float g, float b, boolean spikes) {
   }

   private record bfxqezogxjgsojjjzvw(float[][] ramp, float[] dust, float[] haze, float gain, float bandTilt, float starWarmth, float starDensity) {
   }

   private static final class bkctflqpmnptkckehdv {
      private final int[] bczjeuamgjtywbxitvm = new int[512];

      bkctflqpmnptkckehdv(int var1) {
         int[] var2 = new int[256];
         int var3 = 0;

         while (var3 < 256) {
            var2[var3] = var3++;
         }

         Random var7 = new Random(var1 * 341873128712L + 132897987541L);

         for (int var4 = 255; var4 > 0; var4--) {
            int var5 = var7.nextInt(var4 + 1);
            int var6 = var2[var4];
            var2[var4] = var2[var5];
            var2[var5] = var6;
         }

         for (int var8 = 0; var8 < 512; var8++) {
            this.bczjeuamgjtywbxitvm[var8] = var2[var8 & 0xFF];
         }
      }

      float bhxqotgssmnhsolyerz(float var1, float var2, float var3) {
         return this.bjbuqboszjjecjhwvtr(var1, var2, var3);
      }

      float bgwhwihbukxgcmfkmlw(float var1, float var2, float var3, int var4) {
         float var5 = 0.0F;
         float var6 = 0.5F;
         float var7 = 0.0F;

         for (int var8 = 0; var8 < var4; var8++) {
            var5 += var6 * this.bjbuqboszjjecjhwvtr(var1, var2, var3);
            var7 += var6;
            var6 *= 0.5F;
            var1 *= 2.02F;
            var2 *= 2.02F;
            var3 *= 2.02F;
         }

         return var5 / var7;
      }

      float brtrqdjaojhkiehriqq(float var1, float var2, float var3, int var4) {
         float var5 = 0.0F;
         float var6 = 0.5F;
         float var7 = 0.0F;

         for (int var8 = 0; var8 < var4; var8++) {
            float var9 = 1.0F - Math.abs(this.bjbuqboszjjecjhwvtr(var1, var2, var3));
            var5 += var6 * var9 * var9;
            var7 += var6;
            var6 *= 0.52F;
            var1 *= 2.11F;
            var2 *= 2.11F;
            var3 *= 2.11F;
         }

         return var5 / var7;
      }

      private float bjbuqboszjjecjhwvtr(float var1, float var2, float var3) {
         int var4 = (int)Math.floor(var1) & 0xFF;
         int var5 = (int)Math.floor(var2) & 0xFF;
         int var6 = (int)Math.floor(var3) & 0xFF;
         float var7 = var1 - (float)Math.floor(var1);
         float var8 = var2 - (float)Math.floor(var2);
         float var9 = var3 - (float)Math.floor(var3);
         float var10 = bwhkeubfxxvlrrnioru(var7);
         float var11 = bwhkeubfxxvlrrnioru(var8);
         float var12 = bwhkeubfxxvlrrnioru(var9);
         int var13 = this.bczjeuamgjtywbxitvm[var4] + var5;
         int var14 = this.bczjeuamgjtywbxitvm[var13 & 0xFF] + var6;
         int var15 = this.bczjeuamgjtywbxitvm[var13 + 1 & 0xFF] + var6;
         int var16 = this.bczjeuamgjtywbxitvm[var4 + 1 & 0xFF] + var5;
         int var17 = this.bczjeuamgjtywbxitvm[var16 & 0xFF] + var6;
         int var18 = this.bczjeuamgjtywbxitvm[var16 + 1 & 0xFF] + var6;
         float var19 = bvvjsfohvxmiundfxqx(
            bkctflqpmnptkckehdv(this.bczjeuamgjtywbxitvm[var14 & 0xFF], var7, var8, var9),
            bkctflqpmnptkckehdv(this.bczjeuamgjtywbxitvm[var17 & 0xFF], var7 - 1.0F, var8, var9),
            var10
         );
         float var20 = bvvjsfohvxmiundfxqx(
            bkctflqpmnptkckehdv(this.bczjeuamgjtywbxitvm[var15 & 0xFF], var7, var8 - 1.0F, var9),
            bkctflqpmnptkckehdv(this.bczjeuamgjtywbxitvm[var18 & 0xFF], var7 - 1.0F, var8 - 1.0F, var9),
            var10
         );
         float var21 = bvvjsfohvxmiundfxqx(var19, var20, var11);
         var19 = bvvjsfohvxmiundfxqx(
            bkctflqpmnptkckehdv(this.bczjeuamgjtywbxitvm[var14 + 1 & 0xFF], var7, var8, var9 - 1.0F),
            bkctflqpmnptkckehdv(this.bczjeuamgjtywbxitvm[var17 + 1 & 0xFF], var7 - 1.0F, var8, var9 - 1.0F),
            var10
         );
         var20 = bvvjsfohvxmiundfxqx(
            bkctflqpmnptkckehdv(this.bczjeuamgjtywbxitvm[var15 + 1 & 0xFF], var7, var8 - 1.0F, var9 - 1.0F),
            bkctflqpmnptkckehdv(this.bczjeuamgjtywbxitvm[var18 + 1 & 0xFF], var7 - 1.0F, var8 - 1.0F, var9 - 1.0F),
            var10
         );
         return bvvjsfohvxmiundfxqx(var21, bvvjsfohvxmiundfxqx(var19, var20, var11), var12);
      }

      private static float bwhkeubfxxvlrrnioru(float var0) {
         return var0 * var0 * var0 * (var0 * (var0 * 6.0F - 15.0F) + 10.0F);
      }

      private static float bvvjsfohvxmiundfxqx(float var0, float var1, float var2) {
         return var0 + var2 * (var1 - var0);
      }

      private static float bkctflqpmnptkckehdv(int var0, float var1, float var2, float var3) {
         int var4 = var0 & 15;
         float var5 = var4 < 8 ? var1 : var2;
         float var6 = var4 < 4 ? var2 : (var4 != 12 && var4 != 14 ? var3 : var1);
         return ((var4 & 1) == 0 ? var5 : -var5) + ((var4 & 2) == 0 ? var6 : -var6);
      }
   }
}
