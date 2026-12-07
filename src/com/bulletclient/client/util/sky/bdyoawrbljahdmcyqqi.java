package com.bulletclient.client.util.sky;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.imageio.ImageIO;

public final class bdyoawrbljahdmcyqqi {
   private bdyoawrbljahdmcyqqi() {
   }

   public static int bsuarjermwysahufyfd(String var0) {
      return switch (var0) {
         case "Crimson" -> 1;
         case "Azure" -> 2;
         case "Vesper" -> 3;
         default -> 0;
      };
   }

   public static boolean bceshbgawqaxmizvrdy(String var0) {
      return var0 != null && bsuarjermwysahufyfd(var0) != 0;
   }

   public static bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv bmmkgxmjvlxlvmqsszn(double var0, double var2, double var4) {
      double var6 = Math.abs(var0);
      double var8 = Math.abs(var2);
      double var10 = Math.abs(var4);
      if (var8 >= var6 && var8 >= var10) {
         return var2 > 0.0
            ? new bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv(1, (var0 / var8 + 1.0) * 0.5, (var4 / var8 + 1.0) * 0.5)
            : new bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv(0, (var0 / var8 + 1.0) * 0.5, (1.0 - var4 / var8) * 0.5);
      } else if (var10 >= var6) {
         return var4 < 0.0
            ? new bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv(2, (1.0 - var0 / var10) * 0.5, (1.0 - var2 / var10) * 0.5)
            : new bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv(4, (var0 / var10 + 1.0) * 0.5, (1.0 - var2 / var10) * 0.5);
      } else {
         return var0 < 0.0
            ? new bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv(3, (var4 / var6 + 1.0) * 0.5, (1.0 - var2 / var6) * 0.5)
            : new bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv(5, (1.0 - var4 / var6) * 0.5, (1.0 - var2 / var6) * 0.5);
      }
   }

   public static byte[] bjzqsejjujtkgvjsxha(String var0) throws IOException {
      BufferedImage var1 = btaomodwytqnozbssan(var0, 768);
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      if (!ImageIO.write(var1, "png", var2)) {
         throw new IOException("PNG encoder unavailable");
      } else {
         return var2.toByteArray();
      }
   }

   public static int[] bobwzwehhhdsnmvhjhg(String var0, int var1) {
      try {
         BufferedImage var2 = btaomodwytqnozbssan(var0, var1);
         return var2.getRGB(0, 0, var2.getWidth(), var2.getHeight(), null, 0, var2.getWidth());
      } catch (IOException var3) {
         throw new IllegalStateException("Reference sky preview unavailable", var3);
      }
   }

   private static BufferedImage btaomodwytqnozbssan(String var0, int var1) throws IOException {
      return benumylyzzmtucdkghr.bgqurtxjxahwllrsdlj(var0, var1);
   }

   private static double bkctflqpmnptkckehdv(float[] var0, int var1, double var2, double var4) {
      return var0[var1] * (1.0 - var2) * (1.0 - var4)
         + var0[3 + var1] * (1.0 - var2) * var4
         + var0[6 + var1] * var2 * var4
         + var0[9 + var1] * var2 * (1.0 - var4);
   }

   public record bkctflqpmnptkckehdv(int face, double u, double v) {
   }
}
