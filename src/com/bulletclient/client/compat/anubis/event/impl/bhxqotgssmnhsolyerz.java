package com.bulletclient.client.compat.anubis.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;

@Environment(EnvType.CLIENT)
public final class bhxqotgssmnhsolyerz extends com.bulletclient.client.compat.anubis.event.bfxqezogxjgsojjjzvw {
   public static final com.bulletclient.client.compat.anubis.event.bvgzgwrclrwtmyyzdmz<bhxqotgssmnhsolyerz> TYPE = new com.bulletclient.client.compat.anubis.event.bvgzgwrclrwtmyyzdmz<>(
      "WorldEntityAddEvent"
   );
   public class_1297 bttayomqqdisfawluxa;
   private static final bhxqotgssmnhsolyerz bgzaducvwdwuxiksyav = new bhxqotgssmnhsolyerz();

   private bhxqotgssmnhsolyerz() {
   }

   public static void bfxqezogxjgsojjjzvw(class_1297 var0) {
      if (TYPE.bvdpwmeksstpuskuqac()) {
         bgzaducvwdwuxiksyav.bttayomqqdisfawluxa = var0;

         try {
            TYPE.bvvjsfohvxmiundfxqx(bgzaducvwdwuxiksyav);
         } finally {
            bgzaducvwdwuxiksyav.bttayomqqdisfawluxa = null;
         }
      }
   }
}
