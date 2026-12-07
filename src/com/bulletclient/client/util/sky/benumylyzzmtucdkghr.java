package com.bulletclient.client.util.sky;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;

public final class benumylyzzmtucdkghr {
   private static final Map<String, benumylyzzmtucdkghr.bkctflqpmnptkckehdv> bppsqcposkcxefzsrjj = new ConcurrentHashMap();

   private benumylyzzmtucdkghr() {
   }

   private static benumylyzzmtucdkghr.bkctflqpmnptkckehdv bxnuxyapljbjsoudumb(String var0) throws IOException {
      if (!bfxqezogxjgsojjjzvw.bceshbgawqaxmizvrdy(var0)) {
         throw new IOException("Unknown Bullet skybox");
      } else {
         try {
            return (benumylyzzmtucdkghr.bkctflqpmnptkckehdv)bppsqcposkcxefzsrjj.computeIfAbsent(var0, var0x -> {
               try {
                  InputStream var1 = benumylyzzmtucdkghr.class.getResourceAsStream(bfxqezogxjgsojjjzvw.bplqzitsvjxtbyiqjgk(var0x));

                  benumylyzzmtucdkghr.bkctflqpmnptkckehdv var19;
                  try {
                     if (var1 == null) {
                        throw new IOException("Owned sky image is missing");
                     }

                     BufferedImage var2x = ImageIO.read(var1);
                     if (var2x == null || var2x.getWidth() != var2x.getHeight() * 2 || var2x.getWidth() < 1024 || var2x.getWidth() > 8192) {
                        throw new IOException("Expected a bounded2:1 sky panorama");
                     }

                     int var3 = var2x.getWidth();
                     int var4 = var2x.getHeight();
                     int[] var5 = var2x.getRGB(0, 0, var3, var4, null, 0, var3);
                     int[] var6 = new int[var4];

                     for (int var7 = 0; var7 < var4; var7++) {
                        long var8 = 0L;
                        long var10 = 0L;
                        long var12 = 0L;

                        for (int var14 = 0; var14 < var3; var14++) {
                           int var15 = var5[var7 * var3 + var14];
                           var8 += var15 >>> 16 & 0xFF;
                           var10 += var15 >>> 8 & 0xFF;
                           var12 += var15 & 0xFF;
                        }

                        var6[var7] = 0xFF000000 | (int)(var8 / var3) << 16 | (int)(var10 / var3) << 8 | (int)(var12 / var3);
                     }

                     var19 = new benumylyzzmtucdkghr.bkctflqpmnptkckehdv(var3, var4, var5, var6);
                  } catch (Throwable var17) {
                     if (var1 != null) {
                        try {
                           var1.close();
                        } catch (Throwable var16) {
                           var17.addSuppressed(var16);
                        }
                     }

                     throw var17;
                  }

                  if (var1 != null) {
                     var1.close();
                  }

                  return var19;
               } catch (IOException var18) {
                  throw new UncheckedIOException(var18);
               }
            });
         } catch (UncheckedIOException var2) {
            throw var2.getCause();
         }
      }
   }

   private static int bfxqezogxjgsojjjzvw(int var0, int var1, double var2) {
      var2 = Math.max(0.0, Math.min(1.0, var2));
      int var4 = -16777216;
      var4 |= (int)Math.round((var0 >>> 16 & 0xFF) * (1.0 - var2) + (var1 >>> 16 & 0xFF) * var2) << 16;
      var4 |= (int)Math.round((var0 >>> 8 & 0xFF) * (1.0 - var2) + (var1 >>> 8 & 0xFF) * var2) << 8;
      return var4 | (int)Math.round((var0 & 0xFF) * (1.0 - var2) + (var1 & 0xFF) * var2);
   }

   private static double bxdxajmsfkjpujdopoo(double var0) {
      var0 = Math.max(0.0, Math.min(1.0, var0));
      return var0 * var0 * (3.0 - 2.0 * var0);
   }

   private static int bkctflqpmnptkckehdv(benumylyzzmtucdkghr.bkctflqpmnptkckehdv var0, double var1, double var3) {
      double var5 = Math.max(0.0, Math.min(1.0, var1)) * (var0.width - 1);
      double var7 = Math.max(0.0, Math.min(1.0, var3)) * (var0.height - 1);
      int var9 = (int)var5;
      int var10 = (int)var7;
      int var11 = Math.min(var0.width - 1, var9 + 1);
      int var12 = Math.min(var0.height - 1, var10 + 1);
      return bfxqezogxjgsojjjzvw(
         bfxqezogxjgsojjjzvw(var0.pixels[var10 * var0.width + var9], var0.pixels[var10 * var0.width + var11], var5 - var9),
         bfxqezogxjgsojjjzvw(var0.pixels[var12 * var0.width + var9], var0.pixels[var12 * var0.width + var11], var5 - var9),
         var7 - var10
      );
   }

   private static int bkctflqpmnptkckehdv(benumylyzzmtucdkghr.bkctflqpmnptkckehdv var0, double var1, double var3, double var5) {
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      if (Double.isFinite(var7) && !(var7 < 1.0E-10)) {
         double var9 = Math.max(-1.0, Math.min(1.0, var3 / var7));
         double var11 = Math.atan2(var5, var1) / (Math.PI * 2) + 0.5;
         double var13 = 0.5 - Math.asin(var9) / Math.PI;
         double var15 = 0.045;
         int var17;
         if (!(var11 < var15 * 0.5) && !(var11 > 1.0 - var15 * 0.5)) {
            var17 = bkctflqpmnptkckehdv(var0, var15 + (var11 - var15 * 0.5) * (1.0 - 2.0 * var15) / (1.0 - var15), var13);
         } else {
            double var18 = var11 < 0.5 ? var11 + 1.0 : var11;
            double var20 = (var18 - (1.0 - var15 * 0.5)) / var15;
            var17 = bfxqezogxjgsojjjzvw(
               bkctflqpmnptkckehdv(var0, var18 - var15 * 0.5, var13), bkctflqpmnptkckehdv(var0, var18 - 1.0 + var15 * 0.5, var13), bxdxajmsfkjpujdopoo(var20)
            );
         }

         double var24 = bxdxajmsfkjpujdopoo((Math.abs(var9) - 0.96) / 0.04);
         if (var24 > 0.0) {
            double var25 = var13 * (var0.height - 1);
            int var22 = (int)var25;
            int var23 = bfxqezogxjgsojjjzvw(var0.rowMean[var22], var0.rowMean[Math.min(var0.height - 1, var22 + 1)], var25 - var22);
            var17 = bfxqezogxjgsojjjzvw(var17, var23, var24);
         }

         return var17;
      } else {
         return var0.rowMean[0];
      }
   }

   public static int benumylyzzmtucdkghr(String var0, double var1, double var3, double var5) throws IOException {
      return bkctflqpmnptkckehdv(bxnuxyapljbjsoudumb(var0), var1, var3, var5);
   }

   public static BufferedImage bgqurtxjxahwllrsdlj(String var0, int var1) throws IOException {
      if (var1 >= 8 && var1 <= 1024) {
         benumylyzzmtucdkghr.bkctflqpmnptkckehdv var2 = bxnuxyapljbjsoudumb(var0);
         BufferedImage var3 = new BufferedImage(var1 * 3, var1 * 2, 2);

         for (int var4 = 0; var4 < 6; var4++) {
            float[] var5 = bxncoqjatpdqxpxgouc.buorvgnxbbbvqhnhvju[var4];

            for (int var6 = 0; var6 < var1; var6++) {
               for (int var7 = 0; var7 < var1; var7++) {
                  double var8 = (var7 + 0.5) / var1;
                  double var10 = (var6 + 0.5) / var1;
                  double var12 = bkctflqpmnptkckehdv(var5, 0, var8, var10);
                  double var14 = bkctflqpmnptkckehdv(var5, 1, var8, var10);
                  double var16 = bkctflqpmnptkckehdv(var5, 2, var8, var10);
                  var3.setRGB(var4 % 3 * var1 + var7, var4 / 3 * var1 + var6, bkctflqpmnptkckehdv(var2, var12, var14, var16));
               }
            }
         }

         return var3;
      } else {
         throw new IOException("Sky face resolution is outside its bounds");
      }
   }

   public static double bkctflqpmnptkckehdv(float[] var0, int var1, double var2, double var4) {
      return var0[var1] * (1.0 - var2) * (1.0 - var4)
         + var0[3 + var1] * (1.0 - var2) * var4
         + var0[6 + var1] * var2 * var4
         + var0[9 + var1] * var2 * (1.0 - var4);
   }

   private record bkctflqpmnptkckehdv(int width, int height, int[] pixels, int[] rowMean) {
   }
}
