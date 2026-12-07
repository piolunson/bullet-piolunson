package com.bulletclient.client.compat.anubis.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bsxubcxqdnuuobulofm extends com.bulletclient.client.compat.anubis.event.bfxqezogxjgsojjjzvw {
   public static final com.bulletclient.client.compat.anubis.event.bvgzgwrclrwtmyyzdmz<bsxubcxqdnuuobulofm> TYPE = new com.bulletclient.client.compat.anubis.event.bvgzgwrclrwtmyyzdmz<>(
      "ModuleToggleEvent"
   );
   private static int bgfnbmapexybopiwsny;
   public final com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv blyosljivckuietwish;
   public final boolean bbcnwnsagshdshpfueg;

   private bsxubcxqdnuuobulofm(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var1, boolean var2) {
      this.blyosljivckuietwish = var1;
      this.bbcnwnsagshdshpfueg = var2;
   }

   public static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0) {
      if (bgfnbmapexybopiwsny <= 0 && TYPE.bvdpwmeksstpuskuqac()) {
         TYPE.bvvjsfohvxmiundfxqx(new bsxubcxqdnuuobulofm(var0, var0.blnkycjhotsdbmeggss()));
      }
   }

   public static void bfxqezogxjgsojjjzvw(Runnable var0) {
      bgfnbmapexybopiwsny++;

      try {
         var0.run();
      } finally {
         bgfnbmapexybopiwsny--;
      }
   }
}
