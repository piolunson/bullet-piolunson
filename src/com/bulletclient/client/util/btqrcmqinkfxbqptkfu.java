package com.bulletclient.client.util;

public final class btqrcmqinkfxbqptkfu {
   private static final double bucznlowdvrfcfobzoa = 0.35;
   private static final double bgihldtrltuchmbrhsg = 0.65;
   private boolean bbhhflnthbdhdugashw;
   private float bykczzyzibuaxmielqi;

   public float bkctflqpmnptkckehdv(double var1, double var3, float var5) {
      if (Double.isFinite(var1) && Double.isFinite(var3) && Float.isFinite(var5)) {
         double var6 = Math.hypot(var1, var3);
         if (this.bbhhflnthbdhdugashw && var6 < 0.65) {
            return this.bykczzyzibuaxmielqi;
         } else if (var6 <= 0.35) {
            this.bbhhflnthbdhdugashw = true;
            this.bykczzyzibuaxmielqi = var5;
            return this.bykczzyzibuaxmielqi;
         } else {
            this.bbhhflnthbdhdugashw = false;
            return (float)(Math.toDegrees(Math.atan2(var3, var1)) - 90.0);
         }
      } else {
         return var5;
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bbhhflnthbdhdugashw = false;
   }

   public static double bkctflqpmnptkckehdv(double var0, boolean var2) {
      return var2 ? bxlrbwggitbjmynjyzm.bprnrggxkjavxdbroxw(var0, 70.0) : bxlrbwggitbjmynjyzm.bdmvtagzavpyabgrtov(var0, 20.0);
   }

   public static int btqrcmqinkfxbqptkfu(boolean var0) {
      return var0 ? 4 : 10;
   }
}
