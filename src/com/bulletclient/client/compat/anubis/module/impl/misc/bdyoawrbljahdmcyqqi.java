package com.bulletclient.client.compat.anubis.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2246;
import net.minecraft.class_2680;
import net.minecraft.class_3481;

@Environment(EnvType.CLIENT)
public final class bdyoawrbljahdmcyqqi extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static volatile bdyoawrbljahdmcyqqi bdjcnpfhswrxpzaoxmo;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bvgdjktdjonuuqeepei = this.bkctflqpmnptkckehdv(
      "break-at", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Break At", 0.7F, 0.3F, 1.0F).bvgzgwrclrwtmyyzdmz(0.01F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bpikhreimleimdmpnwi = this.bkctflqpmnptkckehdv(
      "skip-delay", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Skip Break Delay", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bcrmkabexnjqeqqbhsd = this.bkctflqpmnptkckehdv(
      "keep-instant-delay", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Keep Instant Delay", true)
   );

   public bdyoawrbljahdmcyqqi() {
      super(
         "speed-mine",
         "Donut Speed Mine",
         "Finishes breaking blocks before the full break time.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bmptaypabtwkqrzonfw
      );
      this.bcrmkabexnjqeqqbhsd.bkctflqpmnptkckehdv(this.bpikhreimleimdmpnwi::bmwcsftxhkayxvxszyk);
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      bdjcnpfhswrxpzaoxmo = this;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      bdjcnpfhswrxpzaoxmo = null;
   }

   public static float bkctflqpmnptkckehdv(class_2680 var0, float var1) {
      bdyoawrbljahdmcyqqi var2 = bdjcnpfhswrxpzaoxmo;
      return var2 != null && benumylyzzmtucdkghr(var0) ? var1 / var2.bvgdjktdjonuuqeepei.bxnuxyapljbjsoudumb() : var1;
   }

   public static boolean benumylyzzmtucdkghr(class_2680 var0, float var1) {
      bdyoawrbljahdmcyqqi var2 = bdjcnpfhswrxpzaoxmo;
      return var2 != null && var2.bpikhreimleimdmpnwi.bmwcsftxhkayxvxszyk() && benumylyzzmtucdkghr(var0)
         ? !var2.bcrmkabexnjqeqqbhsd.bmwcsftxhkayxvxszyk() || var1 < 1.0F
         : false;
   }

   private static boolean benumylyzzmtucdkghr(class_2680 var0) {
      if (var0.method_26215() || var0.method_27852(class_2246.field_10260)) {
         return false;
      } else {
         return var0.method_27852(class_2246.field_10255) ? true : !var0.method_26164(class_3481.field_33716) && !var0.method_26164(class_3481.field_33713);
      }
   }
}
