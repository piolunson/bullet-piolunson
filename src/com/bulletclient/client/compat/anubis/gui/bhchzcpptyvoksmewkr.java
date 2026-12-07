package com.bulletclient.client.compat.anubis.gui;

public final class bhchzcpptyvoksmewkr {
   private bhchzcpptyvoksmewkr() {
   }

   public static bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(double var0) {
      double var2 = Double.isFinite(var0) ? Math.max(0.0, Math.min(1.0, (var0 - 25.0) / 135.0)) : 0.0;
      double var4 = var2 * var2 * (3.0 - 2.0 * var2);
      return new bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv((float)(2.45 + 4.55 * var4), (float)(1.38 + 0.42 * var4), (float)(1.62 + 0.5 * var4));
   }

   public record bkctflqpmnptkckehdv(float height, float halfWidth, float groundRadius) {
   }
}
