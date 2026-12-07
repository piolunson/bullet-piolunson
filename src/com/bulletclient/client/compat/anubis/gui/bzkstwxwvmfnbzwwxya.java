package com.bulletclient.client.compat.anubis.gui;

import com.bulletclient.client.compat.anubis.util.batqmzqcbmuzfjtbnmu;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;

public final class bzkstwxwvmfnbzwwxya {
   private bzkstwxwvmfnbzwwxya() {
   }

   public static float[] bkctflqpmnptkckehdv(class_310 var0, class_243 var1, float var2, float var3) {
      if (var0 != null && var0.field_1773 != null) {
         class_4184 var4 = var0.field_1773.method_19418();
         if (var4 != null && var4.method_19332() && batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(var4, var1)) {
            class_243 var5 = var0.field_1773.method_70778(var1);
            if (Double.isFinite(var5.field_1352) && Double.isFinite(var5.field_1351)) {
               float var6 = (float)(var5.field_1352 + 1.0) * 0.5F * var2;
               float var7 = (float)(1.0 - var5.field_1351) * 0.5F * var3;
               return !(var6 < -200.0F) && !(var6 > var2 + 200.0F) && !(var7 < -100.0F) && !(var7 > var3 + 100.0F) ? new float[]{var6, var7} : null;
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.support.benumylyzzmtucdkghr var0, float var1, float var2, String var3, String var4, float var5
   ) {
      float var6 = 13.0F;
      float var7 = 6.0F;
      float var8 = com.bulletclient.client.compat.anubis.support.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var3, var6);
      float var9 = var4 == null ? 0.0F : com.bulletclient.client.compat.anubis.support.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var4, var6);
      float var10 = Math.round(var1 - (var8 + (var4 == null ? 0.0F : var7 + var9)) * 0.5F);
      float var11 = Math.round(var2 - 5.0F - var6);
      var0.bkctflqpmnptkckehdv(var10, var11, bfxqezogxjgsojjjzvw(-1, var5), var3);
      if (var4 != null) {
         var0.bkctflqpmnptkckehdv(Math.round(var10 + var8 + var7), var11, bfxqezogxjgsojjjzvw(-1315861, var5), var4);
      }
   }

   static int bfxqezogxjgsojjjzvw(int var0, float var1) {
      return Math.round((var0 >>> 24) * Math.max(0.0F, Math.min(1.0F, var1))) << 24 | var0 & 16777215;
   }
}
