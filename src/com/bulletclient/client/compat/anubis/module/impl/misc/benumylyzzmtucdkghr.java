package com.bulletclient.client.compat.anubis.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2828;
import net.minecraft.class_9836;

@Environment(EnvType.CLIENT)
public final class benumylyzzmtucdkghr extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   public static volatile benumylyzzmtucdkghr boutjetoseqbzlyuikw;

   public benumylyzzmtucdkghr() {
      super(
         "air-stuck", "Air Stuck", "Freezes you in place, even mid-air.", com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bmptaypabtwkqrzonfw
      );
   }

   @Override
   public boolean bhobugchdsaaunxcako() {
      return false;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      boutjetoseqbzlyuikw = this;
      this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.event.impl.bssjifcbliuubueddkh.TYPE, this::onPacketSend);
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      boutjetoseqbzlyuikw = null;
   }

   private void onPacketSend(com.bulletclient.client.compat.anubis.event.impl.bssjifcbliuubueddkh var1) {
      if (var1.bvnzeoacxveukyzsydh instanceof class_9836 || var1.bvnzeoacxveukyzsydh instanceof class_2828) {
         if (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bvvjsfohvxmiundfxqx(this)) {
            return;
         }

         var1.bvvjsfohvxmiundfxqx(true);
      }
   }
}
