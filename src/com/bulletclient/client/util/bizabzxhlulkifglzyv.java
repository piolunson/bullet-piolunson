package com.bulletclient.client.util;

import org.joml.Matrix4fc;

public final class bizabzxhlulkifglzyv {
   private bizabzxhlulkifglzyv() {
   }

   public static bizabzxhlulkifglzyv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(Matrix4fc var0, double var1) {
      if (var0 != null && Double.isFinite(var1) && !(var1 <= 0.0)) {
         double var3 = var0.m31();
         double var5 = var0.m11() * var1;
         return Double.isFinite(var3) && Double.isFinite(var5) && !(Math.abs(var5) < 1.0E-6) ? new bizabzxhlulkifglzyv.bkctflqpmnptkckehdv(var3, var5) : null;
      } else {
         return null;
      }
   }

   public record bkctflqpmnptkckehdv(double feetY, double signedHeight) {
      public double height() {
         return Math.abs(this.signedHeight);
      }

      public double direction() {
         return Math.copySign(1.0, this.signedHeight);
      }
   }
}
