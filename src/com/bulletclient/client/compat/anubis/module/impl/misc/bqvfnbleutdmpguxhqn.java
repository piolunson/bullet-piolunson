package com.bulletclient.client.compat.anubis.module.impl.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_746;
import net.minecraft.class_2828.class_2830;

@Environment(EnvType.CLIENT)
public final class bqvfnbleutdmpguxhqn extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final double bfnjbzeudlnnsribgcz = 3.0;
   private static final int bnufzwnnbzlqaaxiojm = 4;
   private boolean bxpynxggjpowgzpmxfl;
   private double bwvmjwnqrjeyxonlbpw;
   private int beokplutpwrgvbmtoco;
   private boolean bbrhlcofjgjsgopdbyo;

   public bqvfnbleutdmpguxhqn() {
      super(
         "donut-nofall",
         "Donut NoFall",
         "Take no fall damage on DonutSMP.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bmptaypabtwkqrzonfw
      );
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bxpynxggjpowgzpmxfl = false;
      this.bwvmjwnqrjeyxonlbpw = 0.0;
      this.beokplutpwrgvbmtoco = 0;
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bxpynxggjpowgzpmxfl = false;
      this.bwvmjwnqrjeyxonlbpw = 0.0;
      this.beokplutpwrgvbmtoco = 0;
      this.bbrhlcofjgjsgopdbyo = false;
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onTick(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya var1) {
      if (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bvvjsfohvxmiundfxqx(this)) {
         this.bxpynxggjpowgzpmxfl = false;
         this.bwvmjwnqrjeyxonlbpw = 0.0;
         this.beokplutpwrgvbmtoco = 0;
      } else {
         class_746 var2 = class_310.method_1551().field_1724;
         if (var2 != null) {
            if (this.bxpynxggjpowgzpmxfl) {
               var2.method_24830(false);
            }

            if (this.bwvmjwnqrjeyxonlbpw > 3.0) {
               this.bxpynxggjpowgzpmxfl = true;
            }

            this.bwvmjwnqrjeyxonlbpw = var2.field_6017;
         }
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onPacketSend(com.bulletclient.client.compat.anubis.event.impl.bssjifcbliuubueddkh var1) {
      if (!this.bbrhlcofjgjsgopdbyo) {
         class_2596 var2 = var1.bvnzeoacxveukyzsydh;
         if (var1.bvnzeoacxveukyzsydh instanceof class_2828) {
            if (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bvvjsfohvxmiundfxqx(this)) {
               return;
            }

            class_2828 var3 = (class_2828)var2;
            class_310 var4 = class_310.method_1551();
            class_746 var5 = var4.field_1724;
            class_634 var6 = var4.method_1562();
            if (var5 != null && var6 != null) {
               var1.bvvjsfohvxmiundfxqx(true);
               if (this.bxpynxggjpowgzpmxfl && var3.method_12273()) {
                  this.beokplutpwrgvbmtoco++;
               }

               if (this.beokplutpwrgvbmtoco % 2 == 1) {
                  var5.method_23327(var5.method_23317(), var5.method_23318() + 1.0E-8, var5.method_23321());
               }

               boolean var7 = !this.bxpynxggjpowgzpmxfl && var5.method_24828();
               this.bbrhlcofjgjsgopdbyo = true;

               try {
                  var6.method_52787(
                     new class_2830(var5.method_23317(), var5.method_23318(), var5.method_23321(), var5.method_36454(), var5.method_36455(), var7, false)
                  );
               } finally {
                  this.bbrhlcofjgjsgopdbyo = false;
               }

               if (this.beokplutpwrgvbmtoco == 4) {
                  this.bxpynxggjpowgzpmxfl = false;
                  this.beokplutpwrgvbmtoco = 0;
               }

               return;
            }

            return;
         }
      }
   }
}
