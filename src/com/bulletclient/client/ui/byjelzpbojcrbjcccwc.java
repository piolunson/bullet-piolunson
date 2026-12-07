package com.bulletclient.client.ui;

import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

final class byjelzpbojcrbjcccwc {
   private static final long bxrnyvmwknznoalqkro = 580000000L;
   private static final int bimzepwnazhqntxwmmb = 20;
   private static final int[] bywmkyedmhfflmaywhz = new int[]{-3, 4, 2, -5, 6, -2};
   private boolean bzislwaqxypscecylth;
   private long buczbsqflowmyryonrt = Long.MIN_VALUE;

   void bhrwbidajggavujasyo() {
      this.bhuxhnxxrbwerwqeisb();
      this.bzislwaqxypscecylth = bxlrbwggitbjmynjyzm.bpjeeevzcgritffingy();
   }

   void bhuxhnxxrbwerwqeisb() {
      this.bzislwaqxypscecylth = false;
      this.buczbsqflowmyryonrt = Long.MIN_VALUE;
   }

   void bgwhwihbukxgcmfkmlw(class_332 var1, int var2, int var3, int var4, int var5) {
      if (this.bzislwaqxypscecylth || this.buczbsqflowmyryonrt != Long.MIN_VALUE) {
         if (bxlrbwggitbjmynjyzm.bpjeeevzcgritffingy() && var4 > 0 && var5 > 0) {
            long var6 = System.nanoTime();
            if (this.bzislwaqxypscecylth) {
               this.buczbsqflowmyryonrt = var6;
               this.bzislwaqxypscecylth = false;
            }

            float var8 = (float)(var6 - this.buczbsqflowmyryonrt) / 5.8E8F;
            if (var8 >= 1.0F) {
               this.buczbsqflowmyryonrt = Long.MIN_VALUE;
            } else {
               int var9 = Math.clamp(var4 / 6, 46, 122);
               float var10 = var8 * (0.84F + 0.16F * var8);
               float var11 = -20.0F + (var4 + var9 + 40) * var10;
               float var12 = var5 * 0.12F;
               float var13 = var5 * 0.58F - (float)Math.sin(var10 * Math.PI) * var12;
               float var14 = Math.min(1.0F, (1.0F - var8) / 0.18F);
               int var15 = bxlrbwggitbjmynjyzm.accent();
               int var16 = bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk();
               Matrix3x2fStack var17 = var1.method_51448();
               bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var2, var3, var4, var5);
               var17.pushMatrix();

               try {
                  var17.translate(var2, var3);
                  if (var8 < 0.17F) {
                     float var18 = 1.0F - var8 / 0.17F;
                     int var19 = Math.max(1, (int)(var4 * 0.12F * var18));
                     int var20 = Math.round(var13);
                     bkctflqpmnptkckehdv(
                        var1,
                        0,
                        var20 - 6,
                        var19,
                        12,
                        bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var15, 0.38F * var18),
                        bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var15, 0.0F)
                     );
                     bkctflqpmnptkckehdv(
                        var1,
                        0,
                        var20 - 1,
                        var19,
                        2,
                        bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-2855, 0.9F * var18),
                        bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var15, 0.0F)
                     );
                  }

                  var17.translate(var11, var13);
                  var17.rotate((float)(-Math.PI * var12 / var4 * Math.cos(var10 * Math.PI)));
                  int var26 = -var9 - 20;
                  bkctflqpmnptkckehdv(
                     var1,
                     var26,
                     -4,
                     var9,
                     8,
                     bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var15, 0.0F),
                     bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var15, 0.25F * var14)
                  );
                  bkctflqpmnptkckehdv(
                     var1,
                     var26,
                     -2,
                     var9,
                     4,
                     bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var15, 0.0F),
                     bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var16, 0.67F * var14)
                  );
                  bkctflqpmnptkckehdv(
                     var1,
                     var26 + var9 / 3,
                     -1,
                     var9 - var9 / 3,
                     2,
                     bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var15, 0.0F),
                     bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-3366, 0.94F * var14)
                  );

                  for (int var27 = 0; var27 < bywmkyedmhfflmaywhz.length; var27++) {
                     float var28 = (var27 + 1.0F) / (bywmkyedmhfflmaywhz.length + 1.0F);
                     int var21 = -20 - Math.round(var9 * var28);
                     int var22 = Math.round(bywmkyedmhfflmaywhz[var27] * (1.0F + var28));
                     bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
                        var1, var21, var22, var27 < 2 ? 3 : 2, 1, 1, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-8266, (1.0F - var28) * var14)
                     );
                  }

                  bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, -22, -5, 25, 10, 5, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var16, 0.18F * var14));
                  bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, -20, -3, 18, 7, 3, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-6991327, var14));
                  bdluwaykotlusfilabl.bvvjsfohvxmiundfxqx(
                     var1, -18, -3, 12, 7, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-4927, var14), bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-5676244, var14)
                  );
                  bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, -8, -3, 9, 6, 3, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-603774, var14));
                  bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, -16, -2, 13, 1, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-1820, 0.9F * var14));
               } finally {
                  var17.popMatrix();
                  bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
               }
            }
         } else {
            this.bhuxhnxxrbwerwqeisb();
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      Matrix3x2fStack var7 = var0.method_51448();
      var7.pushMatrix();

      try {
         var7.translate(var1, var2 + var4);
         var7.rotate((float) (-Math.PI / 2));
         bdluwaykotlusfilabl.bvvjsfohvxmiundfxqx(var0, 0, 0, var4, var3, var5, var6);
      } finally {
         var7.popMatrix();
      }
   }
}
