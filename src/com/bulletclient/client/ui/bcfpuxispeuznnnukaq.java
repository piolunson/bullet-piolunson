package com.bulletclient.client.ui;

public final class bcfpuxispeuznnnukaq {
   public static final int bklfcchprdtfxjuzsqz = 2;
   public static final int bsebxmicwabywpecbym = 64;
   private static final int bfcgukrxbrwguztjysq = 4;
   private static final bcfpuxispeuznnnukaq.bkctflqpmnptkckehdv[] bmfxwbvhmqjlqgoxqjc = new bcfpuxispeuznnnukaq.bkctflqpmnptkckehdv[65];

   private bcfpuxispeuznnnukaq() {
   }

   public static int bvdpwmeksstpuskuqac(int var0, int var1, int var2) {
      return Math.max(0, Math.min(64, Math.min(var2, Math.min(var0, var1) / 2)));
   }

   public static int benumylyzzmtucdkghr(int var0, int var1, int var2, boolean var3) {
      if (var0 >= 1 && var0 <= 64) {
         int var4 = var0 * 2 * 2;
         if (var1 >= 0 && var2 >= 0 && var1 < var4 && var2 < var4) {
            bcfpuxispeuznnnukaq.bkctflqpmnptkckehdv var5 = blzwjbidsahzvdrmsfc(var0);
            return (var3 ? var5.rim : var5.fill)[var2 * var4 + var1];
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }

   private static synchronized bcfpuxispeuznnnukaq.bkctflqpmnptkckehdv blzwjbidsahzvdrmsfc(int var0) {
      if (bmfxwbvhmqjlqgoxqjc[var0] != null) {
         return bmfxwbvhmqjlqgoxqjc[var0];
      } else {
         int var1 = var0 * 2 * 2;
         int[] var2 = new int[var1 * var1];
         int[] var3 = new int[var1 * var1];

         for (int var4 = 0; var4 < var1; var4++) {
            for (int var5 = 0; var5 < var1; var5++) {
               var2[var4 * var1 + var5] = bkctflqpmnptkckehdv(var0, var5, var4, 2, false);
               var3[var4 * var1 + var5] = bkctflqpmnptkckehdv(var0, var5, var4, 2, true);
            }
         }

         return bmfxwbvhmqjlqgoxqjc[var0] = new bcfpuxispeuznnnukaq.bkctflqpmnptkckehdv(var2, var3);
      }
   }

   public static int bvgzgwrclrwtmyyzdmz(int var0, int var1, int var2, int var3) {
      int var4 = Math.max(0, Math.min(255, var2));
      int var5 = Math.max(0, Math.min(var4, var3));
      int var6 = (var0 >>> 24) * (var4 - var5);
      int var7 = (var1 >>> 24) * var5;
      int var8 = var6 + var7;
      if (var8 == 0) {
         return 0;
      } else {
         int var9 = (var8 + 127) / 255 << 24;

         for (byte var10 = 0; var10 <= 16; var10 += 8) {
            int var11 = ((var0 >>> var10 & 0xFF) * var6 + (var1 >>> var10 & 0xFF) * var7 + var8 / 2) / var8;
            var9 |= var11 << var10;
         }

         return var9;
      }
   }

   public static int bkctflqpmnptkckehdv(int var0, int var1, int var2, int var3, boolean var4) {
      if (var0 >= 1 && var0 <= 64 && var3 >= 1 && var3 <= 4) {
         int var5 = var0 * var3;
         if (var1 >= 0 && var2 >= 0 && var1 < var5 * 2 && var2 < var5 * 2) {
            double var6 = (double)var5 * var5;
            double var8 = (var0 - 1) * var3;
            double var10 = var8 * var8;
            int var12 = 0;

            for (int var13 = 0; var13 < 4; var13++) {
               for (int var14 = 0; var14 < 4; var14++) {
                  double var15 = var1 + (var14 + 0.5) / 4.0 - var5;
                  double var17 = var2 + (var13 + 0.5) / 4.0 - var5;
                  double var19 = var15 * var15 + var17 * var17;
                  if (var19 <= var6 && (!var4 || var19 >= var10)) {
                     var12++;
                  }
               }
            }

            return (var12 * 255 + 8) / 16;
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }

   private record bkctflqpmnptkckehdv(int[] fill, int[] rim) {
   }
}
