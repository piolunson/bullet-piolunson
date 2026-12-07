package com.bulletclient.client.util;

public final class bytouiyweukmstghybp {
   public static final String bvmqkcyavurpvorpubp = "Square";
   public static final String bfwdbmvyldckwcshcjj = "Squircle";

   private bytouiyweukmstghybp() {
   }

   public static void bkctflqpmnptkckehdv(bytouiyweukmstghybp.bkctflqpmnptkckehdv var0, String var1, int var2, int var3, int var4, double var5) {
      if (var2 > 0 && var3 > 0 && var4 > 0) {
         int var7 = Math.min(var2, var3);
         int var8 = Math.min(var4, (var7 + 1) / 2);
         boolean var9 = "Squircle".equals(var1);
         double var10 = Math.clamp(var5, 0.0, 1.0);
         int var12 = (int)Math.round(var7 * 0.5 * (var9 ? Math.cbrt(var10) : var10));
         int var13 = Math.min((var3 + 1) / 2, Math.max(var12, var8));
         int var14 = 0;
         int var15 = -1;
         int var16 = -1;

         for (int var17 = 0; var17 < var13; var17++) {
            int var18 = bvvjsfohvxmiundfxqx(var12, var17, var9);
            int var19 = var17 < var8 ? (var2 + 1) / 2 : var8 + bvvjsfohvxmiundfxqx(var12 - var8, var17 - var8, var9);
            if (var17 != 0 && (var18 != var15 || var19 != var16)) {
               bkctflqpmnptkckehdv(var0, var2, var3, var14, var17, var15, var16);
               var14 = var17;
            }

            var15 = var18;
            var16 = var19;
         }

         bkctflqpmnptkckehdv(var0, var2, var3, var14, var13, var15, var16);
         bkctflqpmnptkckehdv(var0, var2, var13, var3 - var13, 0, var8);
      }
   }

   private static int bvvjsfohvxmiundfxqx(int var0, int var1, boolean var2) {
      if (var0 > 0 && var1 < var0) {
         double var3 = 1.0 - (var1 + 0.5) / var0;
         double var5 = var3 * var3;
         double var7 = var2 ? Math.sqrt(Math.sqrt(1.0 - var5 * var5)) : Math.sqrt(1.0 - var5);
         return (int)Math.round(var0 * (1.0 - var7));
      } else {
         return 0;
      }
   }

   private static void bkctflqpmnptkckehdv(bytouiyweukmstghybp.bkctflqpmnptkckehdv var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      bkctflqpmnptkckehdv(var0, var1, var3, var4, var5, var6);
      bkctflqpmnptkckehdv(var0, var1, Math.max(var4, var2 - var4), var2 - var3, var5, var6);
   }

   private static void bkctflqpmnptkckehdv(bytouiyweukmstghybp.bkctflqpmnptkckehdv var0, int var1, int var2, int var3, int var4, int var5) {
      if (var2 < var3 && var4 < var1 - var4) {
         if (var5 >= var1 - var5) {
            var0.fill(var4, var2, var1 - var4, var3);
         } else if (var5 > var4) {
            var0.fill(var4, var2, var5, var3);
            var0.fill(var1 - var5, var2, var1 - var4, var3);
         }
      }
   }

   public static int btewvctgzwuxdhjclwb(int var0, int var1, int var2, int var3) {
      if (var0 == var1 || var3 < 2 || var2 <= 0) {
         return var0;
      } else if (var2 >= var3 - 1) {
         return var1;
      } else {
         float var4 = (float)var2 / (var3 - 1);
         return bvgzgwrclrwtmyyzdmz(var0 >>> 24, var1 >>> 24, var4) << 24
            | bvgzgwrclrwtmyyzdmz(var0 >>> 16 & 0xFF, var1 >>> 16 & 0xFF, var4) << 16
            | bvgzgwrclrwtmyyzdmz(var0 >>> 8 & 0xFF, var1 >>> 8 & 0xFF, var4) << 8
            | bvgzgwrclrwtmyyzdmz(var0 & 0xFF, var1 & 0xFF, var4);
      }
   }

   private static int bvgzgwrclrwtmyyzdmz(int var0, int var1, float var2) {
      return Math.round(var0 + (var1 - var0) * var2);
   }

   @FunctionalInterface
   public interface bkctflqpmnptkckehdv {
      void fill(int var1, int var2, int var3, int var4);
   }
}
