package com.bulletclient.client.util;

public final class brdgezmvynkdlztcttg {
   private brdgezmvynkdlztcttg() {
   }

   public static brdgezmvynkdlztcttg.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(double var0, double var2, double var4, double var6, boolean var8) {
      double var9 = var8 ? 0.8F : 0.99F;
      return new brdgezmvynkdlztcttg.bkctflqpmnptkckehdv(var0 * var9, (var2 - var6) * var9, var4 * var9);
   }

   public static float bizixshlkorxgnejxrv(int var0) {
      return Math.max(0.0F, Math.min(0.3F, (var0 - 2) / 20.0F));
   }

   public record bkctflqpmnptkckehdv(double x, double y, double z) {
   }
}
