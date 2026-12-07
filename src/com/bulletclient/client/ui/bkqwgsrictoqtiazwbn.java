package com.bulletclient.client.ui;

import net.minecraft.class_332;

public final class bkqwgsrictoqtiazwbn {
   private bkqwgsrictoqtiazwbn() {
   }

   public static int accent() {
      return bxlrbwggitbjmynjyzm.accent();
   }

   public static void bvgzgwrclrwtmyyzdmz(class_332 var0, int var1, int var2, int var3, int var4, int var5) {
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, -685497556, -468643817, 1291845631);
   }

   public static void benumylyzzmtucdkghr(class_332 var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      if (var3 > 0 && var4 > 0) {
         int var7 = var6 ? -265081287 : -299556309;
         int var8 = var6 ? -265738961 : -300148448;
         if (var5) {
            var7 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var7, accent(), 0.24F);
            var8 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var8, accent(), 0.12F);
         }

         int var9 = var5 ? bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(accent(), 0.72F) : 620756991;
         bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, Math.min(10, var4 / 2), var7, var8, var9);
      }
   }

   public static void benumylyzzmtucdkghr(class_332 var0, int var1, int var2, int var3, int var4, int var5, float var6) {
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var0,
         var1,
         var2,
         var3,
         var3,
         var4,
         bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var5, -1, 0.1F + var6 * 0.06F),
         bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var5, -16777216, 0.07F),
         1509949439
      );
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, bcbqlqxprgilaoyqcgq var4) {
      bcbqlqxprgilaoyqcgq.TILE.bkctflqpmnptkckehdv(var0, var1, var2, var3, bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(accent(), -1, 0.1F));
      float var5 = var3 * 0.14F;
      var4.bkctflqpmnptkckehdv(var0, var1 + var5, var2 + var5, var3 - var5 * 2.0F, -1284);
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, float var3, float var4) {
      float var5 = Math.clamp(var3, 0.0F, 1.0F);
      int var6 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-12041393, accent(), var5);
      if (var4 > 0.0F) {
         var6 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var6, -1, 0.1F * var4);
      }

      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var0, var1 + 2, var2 + 1, 24, 12, 6, var6);
      bsxubcxqdnuuobulofm(var0, var1 + 3 + Math.round(var5 * 12.0F), var2 + 2, -395530);
   }

   public static void bvvjsfohvxmiundfxqx(class_332 var0, int var1, int var2, int var3, int var4, int var5) {
      if (var3 > 0) {
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var0, var1, var2 - 2, var3, 4, 2, -12041393);
         int var6 = Math.clamp(var4, var1, var1 + var3);
         int var7 = Math.clamp(var5, var6, var1 + var3);
         if (var7 > var6) {
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var0, var6, var2 - 2, var7 - var6, 4, 2, accent());
         }
      }
   }

   public static void benumylyzzmtucdkghr(class_332 var0, int var1, int var2, boolean var3) {
      int var4 = var3 ? bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-395530, accent(), 0.18F) : -395530;
      bsxubcxqdnuuobulofm(var0, var1 - 5, var2 - 5, var4);
   }

   private static void bsxubcxqdnuuobulofm(class_332 var0, int var1, int var2, int var3) {
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var1, var2, 10, 10, 5, var3, var3, 1342177280);
   }
}
