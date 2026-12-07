package com.bulletclient.client.util;

public final class bjwiruwclofvglhrycr {
   public static final float bsvjonjmdyfkbqtvvte = 60.0F;
   public static final double blaifvyciwtxepzsgpo = 0.2806 * Math.sin(Math.toRadians(25.0));
   public static final double bucpgxbdkquuazkmdgd = 2.158;
   public static final double bdqznkfyhoprmvgayiy = 0.2;
   public static final float btucbgwerkilbdfmhds = 10.0F;

   private bjwiruwclofvglhrycr() {
   }

   public static double benumylyzzmtucdkghr(double var0, double var2, boolean var4) {
      return var0 * 2.158 * var2 * (var4 ? 0.2 : 1.0);
   }

   public static float bvkwmhzeisgjkjysjrl(double var0) {
      if (!(var0 >= 0.0)) {
         return 10.0F;
      } else if (var0 <= blaifvyciwtxepzsgpo) {
         return 60.0F;
      } else {
         double var2 = Math.max(10.0, Math.min(60.0, Math.toDegrees(Math.asin(blaifvyciwtxepzsgpo / var0))));
         float var4 = (float)var2;
         return var4 > var2 ? Math.nextDown(var4) : var4;
      }
   }
}
