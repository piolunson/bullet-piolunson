package com.bulletclient.client.ui;

import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bxanmmhnpahbrczmxmt {
   private static final int byrliathpxkapjgzpxm = -585491681;
   private static final int bhqwqardpuezzqxfqcc = 4;
   private static final int bwjkaffsppqmmshuprg = 12;
   private static String bijoijushyepsmwtevk;
   private static int bqowfcnmmfoybmypnfp;
   private static int boqjzqkhgaayfaljqwf;

   private bxanmmhnpahbrczmxmt() {
   }

   public static void benumylyzzmtucdkghr(String var0, int var1, int var2) {
      if (var0 != null && !var0.isEmpty()) {
         bijoijushyepsmwtevk = var0;
         bqowfcnmmfoybmypnfp = var1;
         boqjzqkhgaayfaljqwf = var2;
      }
   }

   public static void bsxubcxqdnuuobulofm(class_332 var0, class_327 var1, int var2, int var3) {
      String var4 = bijoijushyepsmwtevk;
      bijoijushyepsmwtevk = null;
      if (var4 != null) {
         int var5 = var1.method_1727(var4) + 8;
         int var6 = bvkwmhzeisgjkjysjrl.btktsyzjpevueiiqpxe(var1) + 8;
         int var7 = bqowfcnmmfoybmypnfp + 12;
         int var8 = boqjzqkhgaayfaljqwf + 12;
         if (var7 + var5 > var2 - 2) {
            var7 = Math.max(2, bqowfcnmmfoybmypnfp - 12 - var5);
         }

         if (var8 + var6 > var3 - 2) {
            var8 = Math.max(2, boqjzqkhgaayfaljqwf - 12 - var6);
         }

         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var7, var8, var5, var6, -585491681);
         bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var0, var7, var8, var5, var6, bxlrbwggitbjmynjyzm.accent());
         bvkwmhzeisgjkjysjrl.brtrqdjaojhkiehriqq(var0, var1, var4, var7 + 4, var8 + 4, bxlrbwggitbjmynjyzm.bxlfjdloqnygmvtycjf);
      }
   }
}
