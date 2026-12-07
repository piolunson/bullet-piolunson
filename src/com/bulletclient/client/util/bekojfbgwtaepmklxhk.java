package com.bulletclient.client.util;

public final class bekojfbgwtaepmklxhk {
   private bekojfbgwtaepmklxhk() {
   }

   public static String[] blsyaxhxhjbngxphrcb() {
      String[] var0 = byjelzpbojcrbjcccwc.blsyaxhxhjbngxphrcb();
      String[] var1 = new String[var0.length + 1];
      var1[0] = "Style Default";
      System.arraycopy(var0, 0, var1, 1, var0.length);
      return var1;
   }

   public static byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(double var0, bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv var2) {
      return bkctflqpmnptkckehdv(byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv.IDENTITY, var0, var2, 0.0);
   }

   public static byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      String var0, double var1, double var3, bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv var5
   ) {
      bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv var6 = var5 == null ? bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv.DEFAULT : var5;
      double var7 = brtrqdjaojhkiehriqq(var1, 0.0, 1.0, 0.0);
      double var9 = var6.reverse() ? 1.0 - var7 : var7;
      boolean var11 = var6.easing() == null || "Style Default".equals(var6.easing());
      double var12 = var11 ? var9 : byjelzpbojcrbjcccwc.bfxqezogxjgsojjjzvw(var6.easing(), var9);
      byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv var14 = !var11 && !byjelzpbojcrbjcccwc.bmptaypabtwkqrzonfw(var0)
         ? byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv(var0, var7, var3, var6.easing(), 1.0, 1.0, 1.0, 0.0, var6.reverse())
         : bxlyeezbsydcuukqdck.benumylyzzmtucdkghr(var0, var12, var3);
      return bkctflqpmnptkckehdv(var14, var3, var6, Math.sin(Math.PI * var12));
   }

   private static byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv var0, double var1, bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv var3, double var4
   ) {
      bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv var6 = var3 == null ? bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv.DEFAULT : var3;
      double var7 = var1 < 0.0 ? -1.0 : 1.0;
      double var9 = brtrqdjaojhkiehriqq(var6.strength(), 0.0, 2.5, 1.0);
      double var11 = var9 * brtrqdjaojhkiehriqq(var6.travel(), 0.0, 2.5, 1.0);
      double var13 = var9 * brtrqdjaojhkiehriqq(var6.rotation(), 0.0, 2.5, 1.0);
      double var15 = brtrqdjaojhkiehriqq(var6.size(), 0.5, 2.0, 1.0);
      double var17 = brtrqdjaojhkiehriqq(var6.pulse(), -0.5, 0.5, 0.0) * var4 * var9;
      return new byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv(
         var7 * brtrqdjaojhkiehriqq(var6.x(), -1.0, 1.0, 0.0) + var15 * var0.x() * var11,
         brtrqdjaojhkiehriqq(var6.y(), -1.0, 1.0, 0.0) + var15 * var0.y() * var11,
         brtrqdjaojhkiehriqq(var6.z(), -1.0, 1.0, 0.0) + var15 * var0.z() * var11,
         brtrqdjaojhkiehriqq(var6.pitch(), -180.0, 180.0, 0.0) + var0.pitch() * var13,
         var7 * brtrqdjaojhkiehriqq(var6.yaw(), -180.0, 180.0, 0.0) + var0.yaw() * var13,
         var7 * brtrqdjaojhkiehriqq(var6.roll(), -180.0, 180.0, 0.0) + var0.roll() * var13,
         var15 * brtrqdjaojhkiehriqq(var0.scale() + var17, 0.25, 3.0, 1.0)
      );
   }

   private static double brtrqdjaojhkiehriqq(double var0, double var2, double var4, double var6) {
      return Double.isFinite(var0) ? Math.clamp(var0, var2, var4) : var6;
   }

   public record bkctflqpmnptkckehdv(
      double strength,
      double travel,
      double rotation,
      double pulse,
      double x,
      double y,
      double z,
      double size,
      double pitch,
      double yaw,
      double roll,
      String easing,
      boolean reverse
   ) {
      public static final bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv DEFAULT = new bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv(
         1.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, "Style Default", false
      );
   }
}
