package com.bulletclient.client.ui;

import net.minecraft.class_332;

public final class bimobfjadcpavqmkrgb {
   private bimobfjadcpavqmkrgb() {
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, bzujzkwqutjsgvveokp var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var3 + (float)var1.bsqbgeizkuvoqfzjyux().bhjfvyxsgudcgswdbor();
      float var8 = var4 + (float)var1.bmmtzkufvdnzvngjkau().bhjfvyxsgudcgswdbor();
      float var9 = Math.clamp(var7, 0.0F, Math.max(0.0F, var0.method_51421() / var2 - var5));
      float var10 = Math.clamp(var8, 0.0F, Math.max(0.0F, var0.method_51443() / var2 - var6));
      var1.bvdpwmeksstpuskuqac(var2);
      var1.bzkstwxwvmfnbzwwxya(var2, Math.min(var0.method_51421() / Math.max(1.0F, var5), var0.method_51443() / Math.max(1.0F, var6)));
      var1.bhxqotgssmnhsolyerz((var9 - var7) * var2, (var10 - var8) * var2);
      var1.bfxqezogxjgsojjjzvw(var9 * var2, var10 * var2, var5 * var2, var6 * var2);
      var0.method_51448().translate(var9 - var3, var10 - var4);
   }
}
