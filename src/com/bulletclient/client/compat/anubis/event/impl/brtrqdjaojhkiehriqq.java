package com.bulletclient.client.compat.anubis.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2596;

@Environment(EnvType.CLIENT)
public final class brtrqdjaojhkiehriqq extends com.bulletclient.client.compat.anubis.event.bfxqezogxjgsojjjzvw {
   public static final com.bulletclient.client.compat.anubis.event.bvgzgwrclrwtmyyzdmz<brtrqdjaojhkiehriqq> TYPE = new com.bulletclient.client.compat.anubis.event.bvgzgwrclrwtmyyzdmz<>(
      "PacketAppliedEvent"
   );
   public class_2596<?> bvnzeoacxveukyzsydh;
   private static final brtrqdjaojhkiehriqq buuuwxrkhcvqfgqfdsm = new brtrqdjaojhkiehriqq();

   private brtrqdjaojhkiehriqq() {
   }

   public static void bgwhwihbukxgcmfkmlw(class_2596<?> var0) {
      if (TYPE.bvdpwmeksstpuskuqac()) {
         buuuwxrkhcvqfgqfdsm.bvnzeoacxveukyzsydh = var0;

         try {
            TYPE.bvvjsfohvxmiundfxqx(buuuwxrkhcvqfgqfdsm);
         } finally {
            buuuwxrkhcvqfgqfdsm.bvnzeoacxveukyzsydh = null;
         }
      }
   }
}
