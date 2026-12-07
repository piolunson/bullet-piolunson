package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bplqzitsvjxtbyiqjgk;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bqvdvpmbaqjnapcphxm {
   private bqvdvpmbaqjnapcphxm() {
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, float var3, int var4) {
      byte var5 = 16;
      byte var6 = 8;
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(
         var0, var1, var2, var5, var6, var6 / 2, bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(654311423, bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), var3)
      );
      if (var3 > 0.02F) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
            var0,
            var1 + 2,
            var2 + 1,
            var5 - 4,
            var6 - 2,
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), var3),
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk(), var3)
         );
      }

      int var7 = var1 + 1 + (int)((var5 - var6) * var3);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(
         var0, var7, var2 + 1, var6 - 2, var6 - 2, (var6 - 2) / 2, bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-5723980, -1, var3)
      );
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, float var4, int var5, int var6) {
      if (var3 > 0) {
         int var7 = Math.min(var3, 32);

         for (int var8 = 0; var8 < var7; var8++) {
            int var9 = var1 + var3 * var8 / var7;
            int var10 = var1 + var3 * (var8 + 1) / var7;
            if (var10 > var9) {
               float var11 = Math.abs((var8 + 0.5F) / var7 - var4);
               if (var11 > 0.5F) {
                  var11 = 1.0F - var11;
               }

               float var12 = Math.max(0.0F, 1.0F - var11 * 5.0F);
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var9, var2, var10 - var9, 1, bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var5, var6, var12 * var12));
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, class_327 var1, int var2, int var3, int var4, int var5, String var6, int var7, int var8, int var9) {
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var0, var2, var3, var4, var5, 5, var8);
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var0, var2 + 1, var3 + 1, var4 - 2, var5 - 2, 4, var7);
      int var10 = var2 + (var4 - var1.method_1727(var6)) / 2;
      int var11 = bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var3, var5);
      if (!bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv(var0, var1, var6, (float)var10, (float)var11, var9, true)) {
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var1, var6, var2, var4, var11, var9);
      }
   }

   public static void benumylyzzmtucdkghr(class_332 var0, int var1, int var2, boolean var3, int var4) {
      for (int var5 = 0; var5 < 3; var5++) {
         if (var3) {
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var1 + var5, var2 + var5, 5 - 2 * var5, 1, var4);
         } else {
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var1 + var5, var2 + var5, 1, 5 - 2 * var5, var4);
         }
      }
   }

   public static void bfxqezogxjgsojjjzvw(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var4, var5, var6);
   }
}
