package com.bulletclient.client.util;

public final class bjkmskpllaomkbxbxin {
   private bjkmskpllaomkbxbxin() {
   }

   public static bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv var0, float var1, float var2, double var3, double var5, double var7, double var9
   ) {
      if (bdejksrmwayuyclfdun.bfxqezogxjgsojjjzvw(var0)
         && Float.isFinite(var1)
         && Float.isFinite(var2)
         && Double.isFinite(var3)
         && Double.isFinite(var5)
         && Double.isFinite(var7)
         && Double.isFinite(var9)) {
         double var11 = Math.toRadians(var1);
         double var13 = Math.toRadians(var2);
         double var15 = -Math.sin(var11) * Math.cos(var13) * var3 - Math.cos(var11) * var5;
         double var17 = Math.cos(var11) * Math.cos(var13) * var3 - Math.sin(var11) * var5;
         double var19 = -Math.sin(var13) * var3 + var7;
         double var21 = Math.sqrt(var15 * var15 + var19 * var19 + var17 * var17);
         double var23 = Math.max(0.0, var9) / Math.max(1.0, var21);
         return new bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv(var0.x + var15 * var23, var0.y + var19 * var23, var0.z + var17 * var23);
      } else {
         return var0;
      }
   }

   public static bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv var0, bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv var1, double var2
   ) {
      double var4 = Double.isFinite(var2) ? Math.max(0.0, Math.min(1.0, var2)) : 0.0;
      return new bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv(
         var0.x + (var1.x - var0.x) * var4, var0.y + (var1.y - var0.y) * var4, var0.z + (var1.z - var0.z) * var4
      );
   }

   public static float benumylyzzmtucdkghr(float var0, double var1) {
      return !Double.isFinite(var1) ? var0 : (float)Math.IEEEremainder(var0 + var1 * 0.15, 360.0);
   }

   public static float bfxqezogxjgsojjjzvw(float var0, double var1) {
      return !Double.isFinite(var1) ? var0 : (float)Math.max(-90.0, Math.min(90.0, var0 + var1 * 0.15));
   }

   public record bkctflqpmnptkckehdv(double x, double y, double z) {
   }
}
