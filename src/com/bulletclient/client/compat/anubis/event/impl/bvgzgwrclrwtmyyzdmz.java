package com.bulletclient.client.compat.anubis.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2596;

@Environment(EnvType.CLIENT)
public final class bvgzgwrclrwtmyyzdmz extends com.bulletclient.client.compat.anubis.event.bkctflqpmnptkckehdv {
   public static final com.bulletclient.client.compat.anubis.event.bzkstwxwvmfnbzwwxya<bvgzgwrclrwtmyyzdmz> TYPE = new com.bulletclient.client.compat.anubis.event.bzkstwxwvmfnbzwwxya<>(
      "PacketReceiveNettyEvent", bvgzgwrclrwtmyyzdmz::new, 1024
   );
   public class_2596<?> bvnzeoacxveukyzsydh;

   private bvgzgwrclrwtmyyzdmz() {
   }

   public static boolean bqvfnbleutdmpguxhqn(class_2596<?> var0) {
      if (!TYPE.bvdpwmeksstpuskuqac()) {
         return false;
      } else {
         bvgzgwrclrwtmyyzdmz var1 = TYPE.bhobugchdsaaunxcako.bprnrggxkjavxdbroxw();
         var1.bvnzeoacxveukyzsydh = var0;
         var1.bzujzkwqutjsgvveokp();

         boolean var3;
         try {
            TYPE.bvvjsfohvxmiundfxqx(var1);
            boolean var2 = var1.batqmzqcbmuzfjtbnmu();
            var3 = var2;
         } finally {
            var1.bvnzeoacxveukyzsydh = null;
            TYPE.bhobugchdsaaunxcako.bfxqezogxjgsojjjzvw(var1);
         }

         return var3;
      }
   }
}
