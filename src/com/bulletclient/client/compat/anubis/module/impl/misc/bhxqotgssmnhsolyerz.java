package com.bulletclient.client.compat.anubis.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bhxqotgssmnhsolyerz extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz blorhtribykspubplcx = this.bkctflqpmnptkckehdv(
      "scale", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Charge Scale", 0.0F, 0.0F, 1.0F).bvgzgwrclrwtmyyzdmz(0.1F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bydefvcurfwwulznhcl = this.bkctflqpmnptkckehdv(
      "no-water", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("No Water", true)
   );

   public bhxqotgssmnhsolyerz() {
      super(
         "trident-util",
         "Trident Util",
         "Use tridents out of water and charge them faster.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bmptaypabtwkqrzonfw
      );
   }

   private static bhxqotgssmnhsolyerz bemrxpztnfflzmwnnsx() {
      bhxqotgssmnhsolyerz var0 = com.bulletclient.client.compat.anubis.module.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(bhxqotgssmnhsolyerz.class);
      return var0 != null && var0.blnkycjhotsdbmeggss() ? var0 : null;
   }

   public static boolean bpvzbdghigryjwcqbms() {
      bhxqotgssmnhsolyerz var0 = bemrxpztnfflzmwnnsx();
      return var0 != null && var0.bydefvcurfwwulznhcl.bmwcsftxhkayxvxszyk();
   }

   public static int bhvdvppnlbjgaonttre(int var0) {
      bhxqotgssmnhsolyerz var1 = bemrxpztnfflzmwnnsx();
      return var1 == null ? var0 : Math.max(1, Math.round(var0 * var1.blorhtribykspubplcx.bxnuxyapljbjsoudumb()));
   }
}
