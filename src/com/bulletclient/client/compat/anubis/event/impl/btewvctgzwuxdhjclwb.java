package com.bulletclient.client.compat.anubis.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_332;

@Environment(EnvType.CLIENT)
public final class btewvctgzwuxdhjclwb extends com.bulletclient.client.compat.anubis.event.bfxqezogxjgsojjjzvw {
   public static final com.bulletclient.client.compat.anubis.event.bvgzgwrclrwtmyyzdmz<btewvctgzwuxdhjclwb> TYPE = new com.bulletclient.client.compat.anubis.event.bvgzgwrclrwtmyyzdmz<>(
      "Render2DEvent"
   );
   public class_332 becwcijvkntprarvpxs;
   public float bnrixwrapfitbahpkvn;
   private static final btewvctgzwuxdhjclwb bgvhmxwsciufdwwectb = new btewvctgzwuxdhjclwb();

   private btewvctgzwuxdhjclwb() {
   }

   public static void bfxqezogxjgsojjjzvw(Object var0, float var1) {
      if (TYPE.bvdpwmeksstpuskuqac()) {
         bgvhmxwsciufdwwectb.becwcijvkntprarvpxs = (class_332)var0;
         bgvhmxwsciufdwwectb.bnrixwrapfitbahpkvn = var1;

         try {
            TYPE.bvvjsfohvxmiundfxqx(bgvhmxwsciufdwwectb);
         } finally {
            bgvhmxwsciufdwwectb.becwcijvkntprarvpxs = null;
         }
      }
   }
}
