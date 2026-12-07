package com.bulletclient.client.ui.component;

import com.bulletclient.client.util.byjelzpbojcrbjcccwc;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class bvvjsfohvxmiundfxqx {
   private bvvjsfohvxmiundfxqx() {
   }

   public static Quaternionf bmcjfxlgrvejhtoaxzu() {
      return new Quaternionf().rotateZ((float) Math.PI).rotateX(-0.22F).rotateY(0.35F);
   }

   public static bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv var0, double var1) {
      if (var0 == null || !var0.isFinite()) {
         var0 = byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv.IDENTITY;
      }

      float var3 = (float)Math.clamp(var0.scale(), 0.125, 6.0);
      Quaternionf var4 = bmcjfxlgrvejhtoaxzu();
      Quaternionf var5 = new Quaternionf(var4)
         .rotateX((float)Math.toRadians(var0.pitch()))
         .rotateY((float)Math.toRadians(var0.yaw()))
         .rotateZ((float)Math.toRadians(var0.roll()));
      Vector3f var6 = var4.transform(new Vector3f((float)var0.x(), (float)var0.y(), (float)var0.z()).div(var3));
      float var7 = Double.isFinite(var1) ? (float)var1 : 0.0F;
      float var8 = 0.1625F - var7;
      var6.sub(var5.transform(new Vector3f(0.0F, var8, 0.0F)));
      return new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var3, var6, var5);
   }

   public record bkctflqpmnptkckehdv(float scale, Vector3f translation, Quaternionf rotation) {
   }
}
