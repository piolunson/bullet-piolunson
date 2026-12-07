package com.bulletclient.client.ui;

import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public final class bxqaqxbggecehklvviz {
   private bxqaqxbggecehklvviz() {
   }

   private static float brjmflnnuwtobramjjj(float var0) {
      return Float.isFinite(var0) ? Math.max(0.0F, Math.min(1.0F, var0)) : 0.0F;
   }

   public static int barmyywqevseuzkmjfd(float var0, float var1) {
      return bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(
         bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc, brjmflnnuwtobramjjj(0.75F + 0.25F * brjmflnnuwtobramjjj(var0) + 0.25F * brjmflnnuwtobramjjj(var1))
      );
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, float var3, float var4) {
      float var5 = brjmflnnuwtobramjjj(var3);
      int var6 = var1 + 8;
      int var7 = var2 + 3;
      int var8 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.bjrnfrqvsmpvjlanzfw, bxlrbwggitbjmynjyzm.accent(), var5);
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var0, var6, var7, 13, 8, 3, var8);
      Matrix3x2fStack var9 = var0.method_51448();
      var9.pushMatrix();

      try {
         var9.translate(var6 + 0.5F + 5.0F * var5, var7 + 0.5F);
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
            var0,
            0,
            0,
            7,
            7,
            4,
            bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.buoezzkdawkuvqljuoz, -1, 0.65F + 0.35F * Math.max(var5, brjmflnnuwtobramjjj(var4)))
         );
      } finally {
         var9.popMatrix();
      }
   }

   public static void bvvjsfohvxmiundfxqx(class_332 var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = Math.max(1, var3);
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
         var0, var1, var2 - 1, var6, 2, 1, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bjrnfrqvsmpvjlanzfw, 0.7F)
      );
      int var7 = Math.max(var1, Math.min(var1 + var6, var4));
      int var8 = Math.max(var7, Math.min(var1 + var6, var5));
      if (var8 > var7) {
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var0, var7, var2 - 1, var8 - var7, 2, 1, bxlrbwggitbjmynjyzm.accent());
      }
   }

   public static void benumylyzzmtucdkghr(class_332 var0, int var1, int var2, boolean var3) {
      Matrix3x2fStack var4 = var0.method_51448();
      var4.pushMatrix();

      try {
         var4.translate(var1 - 3.5F, var2 - 3.5F);
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
            var0, 0, 0, 7, 7, 4, var3 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc
         );
      } finally {
         var4.popMatrix();
      }
   }
}
