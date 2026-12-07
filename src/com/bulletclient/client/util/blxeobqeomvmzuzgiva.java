package com.bulletclient.client.util;

public final class blxeobqeomvmzuzgiva {
   private blxeobqeomvmzuzgiva() {
   }

   public static blxeobqeomvmzuzgiva.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      int var0, int var1, int var2, double var3, double var5, double var7, double var9, double var11, double var13
   ) {
      double var15 = 48.0 * Math.clamp((double)var0 / Math.max(1, var1 - 1), 0.0, 1.0);
      double var17 = var2 * 150 + var15;
      double var19 = var5 * 1.5 * Math.max(0.5, 1.2 - 0.5 * Math.clamp(var7, 0.0, 1.0)) * var11;
      double var21 = Math.toRadians(var17 + var9);
      return new blxeobqeomvmzuzgiva.bkctflqpmnptkckehdv(
         Math.sin(var21) * var19,
         var3 / 1.5 + var3 / 3.0 * Math.sin(Math.toRadians(var17 / 2.0 + var9 / 5.0)),
         Math.cos(var21) * var19,
         (0.23 + 0.005 * var15) * var13,
         (0.7 + 0.005 * var15) * var13
      );
   }

   public record bkctflqpmnptkckehdv(double x, double y, double z, double core, double halo) {
   }
}
