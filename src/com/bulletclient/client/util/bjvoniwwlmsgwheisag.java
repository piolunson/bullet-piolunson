package com.bulletclient.client.util;

public final class bjvoniwwlmsgwheisag {
   public static final int bpwmeunyqjdrivvbmxa = 44;
   private static final double bdlmztdiaclvifjtexa = 0.99F;
   private static final double behqysofjingdcclbpk = 0.03;

   private bjvoniwwlmsgwheisag() {
   }

   public static bjvoniwwlmsgwheisag.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bjvoniwwlmsgwheisag.benumylyzzmtucdkghr var0) {
      if (var0 == null) {
         return new bjvoniwwlmsgwheisag.bkctflqpmnptkckehdv(0.0F, 0.0F, 0.0, 0.0, 0, false);
      } else {
         float var1 = Float.isFinite(var0.viewYaw) ? buyqnnfipfccvsmjvwp(var0.viewYaw) : 0.0F;
         float var2 = Float.isFinite(var0.viewPitch) ? borvalxlozrjhuuxjgq(var0.viewPitch) : 0.0F;
         if (var0.origin != null && var0.origin.finite() && var0.inherited != null && var0.inherited.finite() && benumylyzzmtucdkghr(var0.currentBox)) {
            btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var3 = var0.targetVelocity != null && var0.targetVelocity.finite()
               ? var0.targetVelocity
               : new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, 0.0, 0.0);
            double var4 = Double.isFinite(var0.latencyTicks) ? Math.max(0.0, Math.min(10.0, var0.latencyTicks)) : 2.0;
            bjvoniwwlmsgwheisag.bkctflqpmnptkckehdv var6 = null;
            double var7 = Double.POSITIVE_INFINITY;

            for (int var9 = 0; var9 < 44; var9++) {
               double var10 = var9 < 4 ? new double[]{0.05, 0.25, 0.5, 0.75}[var9] : var9 - 3;
               btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var12 = null;
               if (var0.future != null) {
                  try {
                     var12 = var0.future.bdyoawrbljahdmcyqqi(var10);
                  } catch (RuntimeException var26) {
                  }
               }

               boolean var13 = benumylyzzmtucdkghr(var12);
               if (!var13) {
                  var12 = bkctflqpmnptkckehdv(var0.currentBox, var3.scale(var4 + var10));
               }

               btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var14 = var12.center(0.45);
               double[] var15 = bxanmmhnpahbrczmxmt(var10);
               btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var16 = var14.subtract(var0.origin)
                  .subtract(new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, var15[1], 0.0))
                  .scale(1.0 / var15[0])
                  .subtract(var0.inherited);
               double var17 = var16.length();
               if (var16.finite() && Double.isFinite(var17) && !(var17 < 1.0E-12)) {
                  float var19 = buyqnnfipfccvsmjvwp((float)Math.toDegrees(Math.atan2(-var16.x(), var16.z())));
                  float var20 = borvalxlozrjhuuxjgq((float)(-Math.toDegrees(Math.atan2(var16.y(), Math.hypot(var16.x(), var16.z())))));
                  btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var21 = var0.origin
                     .add(btpkmxecjrciiqegmmu.bdmvtagzavpyabgrtov(var19, var20).add(var0.inherited).scale(var15[0]))
                     .add(new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, var15[1], 0.0));
                  double var22 = var21.subtract(var14).length();
                  double var24 = var22 + var10 * 0.002;
                  if (Double.isFinite(var24) && var24 < var7) {
                     var7 = var24;
                     var6 = new bjvoniwwlmsgwheisag.bkctflqpmnptkckehdv(var19, var20, var10, var22, 44, var13);
                  }
               }
            }

            return var6 == null ? new bjvoniwwlmsgwheisag.bkctflqpmnptkckehdv(var1, var2, 0.0, 0.0, 44, false) : var6;
         } else {
            return new bjvoniwwlmsgwheisag.bkctflqpmnptkckehdv(var1, var2, 0.0, 0.0, 0, false);
         }
      }
   }

   private static double[] bxanmmhnpahbrczmxmt(double var0) {
      int var2 = (int)Math.floor(var0);
      double var3 = var0 - var2;
      double var5 = 0.99F * (1.0 - Math.pow(0.99F, var2)) / 0.00999999F;
      double var7 = -2.970002861025678 * (var2 - var5);
      double var9 = Math.pow(0.99F, var2 + 1);
      return new double[]{var5 + var3 * var9, var7 - var3 * 0.03 * 0.99F * (1.0 - var9) / 0.00999999F};
   }

   private static boolean benumylyzzmtucdkghr(btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var0) {
      return var0 != null
         && Double.isFinite(var0.minX())
         && Double.isFinite(var0.minY())
         && Double.isFinite(var0.minZ())
         && Double.isFinite(var0.maxX())
         && Double.isFinite(var0.maxY())
         && Double.isFinite(var0.maxZ())
         && var0.minX() <= var0.maxX()
         && var0.minY() <= var0.maxY()
         && var0.minZ() <= var0.maxZ();
   }

   private static btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var0, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1
   ) {
      return new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(
         var0.minX() + var1.x(), var0.minY() + var1.y(), var0.minZ() + var1.z(), var0.maxX() + var1.x(), var0.maxY() + var1.y(), var0.maxZ() + var1.z()
      );
   }

   private static float buyqnnfipfccvsmjvwp(float var0) {
      return (float)(var0 - Math.floor((var0 + 180.0) / 360.0) * 360.0);
   }

   private static float borvalxlozrjhuuxjgq(float var0) {
      return Math.max(-90.0F, Math.min(90.0F, var0));
   }

   public record benumylyzzmtucdkghr(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz origin,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz inherited,
      btpkmxecjrciiqegmmu.benumylyzzmtucdkghr currentBox,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz targetVelocity,
      double latencyTicks,
      btpkmxecjrciiqegmmu.bvvjsfohvxmiundfxqx future,
      float viewYaw,
      float viewPitch
   ) {
   }

   public record bkctflqpmnptkckehdv(float yaw, float pitch, double flightTicks, double predictedDistance, int candidates, boolean receivedFuture) {
   }
}
