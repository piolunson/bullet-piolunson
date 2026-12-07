package com.bulletclient.client.util.sky;

public final class bhxqotgssmnhsolyerz {
   private bhxqotgssmnhsolyerz() {
   }

   public static float distance(double var0) {
      return 200.0F - 152.0F * bgpglwpfuqryfwhmwcz(var0);
   }

   public static float byfbkffefszbolnfgdo(double var0) {
      return 48.0F - 42.0F * bgpglwpfuqryfwhmwcz(var0);
   }

   public static float botfyukitwjxupepajb(double var0) {
      return 0.22F + 0.48F * bgpglwpfuqryfwhmwcz(var0);
   }

   private static float bgpglwpfuqryfwhmwcz(double var0) {
      return (float)Math.clamp(Double.isFinite(var0) ? var0 : 70.0, 20.0, 100.0) * 0.01F;
   }
}
