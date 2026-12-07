package com.bulletclient.client.util;

public final class bxrkehpoffnnhtwvapd {
   private static final bxrkehpoffnnhtwvapd.bkctflqpmnptkckehdv bvagtmcliaiwmeojqmz = new bxrkehpoffnnhtwvapd.bkctflqpmnptkckehdv(new float[0], 0);

   private bxrkehpoffnnhtwvapd() {
   }

   public static bxrkehpoffnnhtwvapd.bkctflqpmnptkckehdv bvvjsfohvxmiundfxqx(double var0, double var2, int var4) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && !(var0 <= 0.0) && !(var0 > 2.0) && !(var2 <= 0.0) && !(var2 > 1.0)) {
         var4 = Math.max(24, Math.min(96, var4));
         float[] var5 = new float[var4 * 9];

         for (int var6 = 0; var6 < var4; var6++) {
            double var7 = (Math.PI * 2) * var6 / var4;
            double var9 = (Math.PI * 2) * (var6 + 1) / var4;
            int var11 = var6 * 9;
            var5[var11] = 0.0F;
            var5[var11 + 1] = (float)var2;
            var5[var11 + 2] = 0.0F;
            var5[var11 + 3] = (float)(Math.cos(var9) * var0);
            var5[var11 + 4] = 0.0F;
            var5[var11 + 5] = (float)(Math.sin(var9) * var0);
            var5[var11 + 6] = (float)(Math.cos(var7) * var0);
            var5[var11 + 7] = 0.0F;
            var5[var11 + 8] = (float)(Math.sin(var7) * var0);
         }

         return new bxrkehpoffnnhtwvapd.bkctflqpmnptkckehdv(var5, var4);
      } else {
         return bvagtmcliaiwmeojqmz;
      }
   }

   public record bkctflqpmnptkckehdv(float[] xyz, int triangles) {
   }
}
