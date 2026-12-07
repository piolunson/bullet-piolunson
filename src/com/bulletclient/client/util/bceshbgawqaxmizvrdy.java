package com.bulletclient.client.util;

public final class bceshbgawqaxmizvrdy {
   public static final int begduknsxouhdavpsze = 3;
   private static final double bsqiwzabhgfzdewfqdl = Math.PI * 2;

   private bceshbgawqaxmizvrdy() {
   }

   public static bceshbgawqaxmizvrdy.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(double var0, double var2, double var4, long var6, int var8, double var9) {
      double var11 = Math.clamp(var0, 0.0, 1.0);
      double var13 = Math.clamp(var9, 0.0, 1.0);
      double var15 = var11 * 4.8 + var8 * (Math.PI * 2) / 3.0 + (var6 & 1023L) * (Math.PI * 2) / 1024.0 - (1.0 - var13) * 1.5;
      double var17 = (0.48 + 0.42 * (1.0 - (1.0 - var11) * (1.0 - var11))) * var2;
      double var19 = Math.sin(var15) * var17;
      double var21 = Math.sin(var15 * 2.0) * var17 * 0.66;
      double var23 = (0.38 + 0.96 * var11 + 0.22 * Math.cos(var15) - 0.16 * (1.0 - var13)) * var2;
      double var25 = var13 * var13;
      return new bceshbgawqaxmizvrdy.bkctflqpmnptkckehdv(
         var19 * Math.cos(var4) - var21 * Math.sin(var4),
         var23,
         var19 * Math.sin(var4) + var21 * Math.cos(var4),
         (0.065 + 0.18 * var25) * var2,
         0.18 + 0.82 * var25
      );
   }

   public record bkctflqpmnptkckehdv(double x, double y, double z, double diameter, double opacity) {
   }
}
