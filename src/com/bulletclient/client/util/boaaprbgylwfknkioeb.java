package com.bulletclient.client.util;

public final class boaaprbgylwfknkioeb {
   private boaaprbgylwfknkioeb() {
   }

   public static boaaprbgylwfknkioeb.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(int var0, int var1, int var2, double var3, int var5, int var6, int[] var7) {
      if (var0 >= 480 && var1 >= 180 && var2 >= 1 && var5 >= 1) {
         short var8 = 248;
         int var9 = var5 + 8;
         int var10 = var5 + 6;
         double var11 = Math.min(1.25 * Math.max(0.6, Math.min(1.4, var3)), Math.min(330.0, var0 * 0.28) / var8);
         int var13 = Math.min(230, (int)(var1 * 0.32));
         int var14 = (int)(var13 / var11);
         int var15 = var9 + var10;
         int var16 = 0;
         int var17 = Math.min(Math.max(1, Math.min(5, var6)), var7.length);

         for (int var18 = 0; var18 < var17 && var15 + var7[var18] <= var14; var18++) {
            if (var7[var18] < 1) {
               throw new IllegalArgumentException("Positive row height required");
            }

            var15 += var7[var18];
            var16++;
         }

         return var15 > var14
            ? null
            : new boaaprbgylwfknkioeb.bkctflqpmnptkckehdv(
               (float)(var11 / var2), (int)Math.ceil(12.0 / var11), (int)Math.ceil(58.0 / var11), var8, var15, var16, var9, var10
            );
      } else {
         return null;
      }
   }

   public record bkctflqpmnptkckehdv(float scale, int x, int y, int width, int height, int rows, int header, int footer) {
   }
}
