package com.bulletclient.client.ui;

import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public final class bdibcdiylgblhqvgqrd {
   private bdibcdiylgblhqvgqrd() {
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, com.bulletclient.client.module.bkctflqpmnptkckehdv var1, int var2, int var3, int var4) {
      if (var1 != null) {
         switch (var1) {
            case CART:
               bfxqezogxjgsojjjzvw(var0, var2 + 1, var3 + 3, var2 + 11, var3 + 3, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 1, var3 + 3, var2 + 3, var3 + 8, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 11, var3 + 3, var2 + 9, var3 + 8, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 3, var3 + 8, var2 + 9, var3 + 8, var4);
               bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var0, var2 + 3, var3 + 9, 2, 2, 1, var4);
               bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var0, var2 + 7, var3 + 9, 2, 2, 1, var4);
               break;
            case DONUTSMP:
               for (int var5 = 0; var5 < 20; var5++) {
                  double var6 = var5 * Math.PI / 10.0;
                  double var8 = (var5 + 1) * Math.PI / 10.0;

                  for (int var10 = 0; var10 < 2; var10++) {
                     float var11 = var10 == 0 ? 5.0F : 2.0F;
                     bfxqezogxjgsojjjzvw(
                        var0,
                        var2 + 6 + (float)Math.cos(var6) * var11,
                        var3 + 6 + (float)Math.sin(var6) * var11,
                        var2 + 6 + (float)Math.cos(var8) * var11,
                        var3 + 6 + (float)Math.sin(var8) * var11,
                        var4
                     );
                  }
               }
               break;
            case CLIENT:
               bhchzcpptyvoksmewkr(var0, var2 + 1, var3 + 1, 10, 7, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 6, var3 + 8, var2 + 6, var3 + 10, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 3.5F, var3 + 10.5F, var2 + 8.5F, var3 + 10.5F, var4);
               break;
            case CRYSTAL:
               bfxqezogxjgsojjjzvw(var0, var2 + 6, var3 + 1, var2 + 10, var3 + 5, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 10, var3 + 5, var2 + 6, var3 + 11, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 6, var3 + 11, var2 + 2, var3 + 5, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 2, var3 + 5, var2 + 6, var3 + 1, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 2, var3 + 5, var2 + 10, var3 + 5, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 6, var3 + 5, var2 + 6, var3 + 10, var4);
               break;
            case MACE:
               bhchzcpptyvoksmewkr(var0, var2 + 5, var3 + 1, 5, 5, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 6, var3 + 6, var2 + 2, var3 + 10, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 7.5F, var3 + 6, var2 + 3.5F, var3 + 10, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 2, var3 + 10, var2 + 3.5F, var3 + 10, var4);
               break;
            case COMBAT:
               bfxqezogxjgsojjjzvw(var0, var2 + 9.5F, var3 + 1.5F, var2 + 4.5F, var3 + 6.5F, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 3.2F, var3 + 6.2F, var2 + 5.8F, var3 + 8.8F, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 3.8F, var3 + 7.2F, var2 + 1.8F, var3 + 9.2F, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 2.5F, var3 + 1.5F, var2 + 7.5F, var3 + 6.5F, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 6.2F, var3 + 8.8F, var2 + 8.8F, var3 + 6.2F, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 8.2F, var3 + 7.2F, var2 + 10.2F, var3 + 9.2F, var4);
               break;
            case MOVEMENT:
               bfxqezogxjgsojjjzvw(var0, var2 + 2, var3 + 6, var2 + 6, var3 + 2, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 6, var3 + 2, var2 + 10, var3 + 6, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 2, var3 + 10, var2 + 6, var3 + 6, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 6, var3 + 6, var2 + 10, var3 + 10, var4);
               break;
            case ESP:
               bfxqezogxjgsojjjzvw(var0, var2 + 1, var3 + 6, var2 + 3.5F, var3 + 3.5F, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 3.5F, var3 + 3.5F, var2 + 8.5F, var3 + 3.5F, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 8.5F, var3 + 3.5F, var2 + 11, var3 + 6, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 11, var3 + 6, var2 + 8.5F, var3 + 8.5F, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 8.5F, var3 + 8.5F, var2 + 3.5F, var3 + 8.5F, var4);
               bfxqezogxjgsojjjzvw(var0, var2 + 3.5F, var3 + 8.5F, var2 + 1, var3 + 6, var4);
               bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var2 + 5, var3 + 5, 2, 2, 1, var4);
               break;
            case VISUALS:
               bgwhwihbukxgcmfkmlw(var0, var2, var3, var4);
         }
      }
   }

   public static void bgwhwihbukxgcmfkmlw(class_332 var0, int var1, int var2, int var3) {
      bfxqezogxjgsojjjzvw(var0, var1 + 2, var2 + 1, var1 + 2, var2 + 11, var3);
      bfxqezogxjgsojjjzvw(var0, var1 + 6, var2 + 1, var1 + 6, var2 + 11, var3);
      bfxqezogxjgsojjjzvw(var0, var1 + 10, var2 + 1, var1 + 10, var2 + 11, var3);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var1 + 1, var2 + 3, 3, 2, 1, var3);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var1 + 5, var2 + 7, 3, 2, 1, var3);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var1 + 9, var2 + 2, 3, 2, 1, var3);
   }

   public static void bhchzcpptyvoksmewkr(class_332 var0, int var1, int var2, int var3, int var4) {
      if (var3 >= 4) {
         int var5 = var2 + var3 / 4;
         int var6 = Math.max(3, var3 / 2);
         bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var0, var1, var5 + 2, var3, Math.max(4, var3 - var3 / 3), 2, var4);
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var1 + 1, var5, var6, 1, var4);
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var1, var5 + 1, 1, 2, var4);
      }
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, boolean var4) {
      if (var4) {
         bhchzcpptyvoksmewkr(var0, var1 + 1, var2 + 1, 10, 10, var3);
         bfxqezogxjgsojjjzvw(var0, var1 + 2, var2 + 4, var1 + 10, var2 + 4, var3);
         bfxqezogxjgsojjjzvw(var0, var1 + 4, var2 + 5, var1 + 4, var2 + 10, var3);
      } else {
         bhchzcpptyvoksmewkr(var0, var1 + 1, var2 + 2, 3, 8, var3);
         bhchzcpptyvoksmewkr(var0, var1 + 5, var2 + 2, 3, 6, var3);
         bhchzcpptyvoksmewkr(var0, var1 + 9, var2 + 2, 2, 9, var3);
      }
   }

   private static void bhchzcpptyvoksmewkr(class_332 var0, int var1, int var2, int var3, int var4, int var5) {
      bfxqezogxjgsojjjzvw(var0, var1, var2, var1 + var3, var2, var5);
      bfxqezogxjgsojjjzvw(var0, var1 + var3, var2, var1 + var3, var2 + var4, var5);
      bfxqezogxjgsojjjzvw(var0, var1 + var3, var2 + var4, var1, var2 + var4, var5);
      bfxqezogxjgsojjjzvw(var0, var1, var2 + var4, var1, var2, var5);
   }

   static void bfxqezogxjgsojjjzvw(class_332 var0, float var1, float var2, float var3, float var4, int var5) {
      float var6 = var3 - var1;
      float var7 = var4 - var2;
      float var8 = (float)Math.sqrt(var6 * var6 + var7 * var7);
      if (!(var8 <= 0.0F)) {
         Matrix3x2fStack var9 = var0.method_51448();
         var9.pushMatrix();

         try {
            var9.translate(var1, var2);
            var9.rotate((float)Math.atan2(var7, var6));
            var9.translate(0.0F, -0.5F);
            var9.scale(var8, 1.0F);
            var0.method_25294(0, 0, 1, 1, var5);
         } finally {
            var9.popMatrix();
         }
      }
   }
}
