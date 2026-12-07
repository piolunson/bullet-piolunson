package com.bulletclient.client.compat.anubis.util.pvp;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

@Environment(EnvType.CLIENT)
public final class benumylyzzmtucdkghr {
   private benumylyzzmtucdkghr() {
   }

   public static bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_243 var0, class_243 var1) {
      double var2 = var1.field_1352 - var0.field_1352;
      double var4 = var1.field_1351 - var0.field_1351;
      double var6 = var1.field_1350 - var0.field_1350;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)(class_3532.method_15349(var6, var2) * 180.0F / (float)Math.PI) - 90.0F;
      float var11 = (float)(-(class_3532.method_15349(var4, var8) * 180.0F / (float)Math.PI));
      return new bkctflqpmnptkckehdv(class_3532.method_15393(var10), class_3532.method_15363(var11, -90.0F, 90.0F));
   }

   public static bkctflqpmnptkckehdv bvgzgwrclrwtmyyzdmz(class_1297 var0) {
      return new bkctflqpmnptkckehdv(var0.method_36454(), var0.method_36455());
   }

   public static float bfxqezogxjgsojjjzvw(float var0, float var1) {
      return class_3532.method_15393(var1 - var0);
   }

   public static float bvvjsfohvxmiundfxqx(float var0, float var1) {
      return var1 - var0;
   }

   public static double bkctflqpmnptkckehdv(bkctflqpmnptkckehdv var0, bkctflqpmnptkckehdv var1) {
      float var2 = bfxqezogxjgsojjjzvw(var0.yaw(), var1.yaw());
      float var3 = bvvjsfohvxmiundfxqx(var0.pitch(), var1.pitch());
      return Math.hypot(var2, var3);
   }

   public static double bgwhwihbukxgcmfkmlw(class_310 var0, class_746 var1) {
      double var2 = (Double)var0.field_1690.method_42495().method_41753() * 0.6F + 0.2F;
      return var2 * var2 * var2 * (var0.field_1690.method_31044().method_31034() && var1.method_31550() ? 1.0 : 8.0);
   }
}
