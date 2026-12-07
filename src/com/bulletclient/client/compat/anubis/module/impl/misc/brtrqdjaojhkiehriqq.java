package com.bulletclient.client.compat.anubis.module.impl.misc;

import com.bulletclient.client.compat.anubis.util.bjbuqboszjjecjhwvtr;
import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_310;
import net.minecraft.class_3928;
import net.minecraft.class_412;
import net.minecraft.class_437;
import net.minecraft.class_500;
import net.minecraft.class_638;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_746;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class brtrqdjaojhkiehriqq extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final Logger bpwkpivezyyzwpyoxfq = LoggerFactory.getLogger("Anubis");
   private static final int brfbfuvabklfvlzwdct = 4;
   private static final int bdrrsdojwrmuwdkbfyn = 40;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bkrzsxcayzhjejoyebv = this.bkctflqpmnptkckehdv(
      "y-level", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Y Level", 0.0F, -60.0F, 16.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bscferwjwnntxpnxsfr = this.bkctflqpmnptkckehdv(
      "delay", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Delay", 3.0F, 1.0F, 30.0F).bvgzgwrclrwtmyyzdmz(0.5F)
   );
   private class_638 blsnnyntrptmmqnjjnx;
   private class_746 bugzwebfowtzwllzapk;
   private int bxiqitpcilnglleccqc;
   private class_642 binppfnnjhilyirkaqr;
   private boolean bhaayzezheoeevuukuy;
   private int bzitpgrvboibwjmujdx;

   public brtrqdjaojhkiehriqq() {
      super(
         "auto-relog",
         "Auto Relog",
         "Relogs once when you go down to deepslate level.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bmptaypabtwkqrzonfw
      );
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bspfiunjeqnhgfxjgaj();
      this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya.TYPE, var1 -> this.baoaaiqfpbwpslyxaui());
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bspfiunjeqnhgfxjgaj();
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.blsnnyntrptmmqnjjnx = null;
      this.bugzwebfowtzwllzapk = null;
      this.bxiqitpcilnglleccqc = 0;
      if (!this.blnkycjhotsdbmeggss()
         || com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         || !this.bhaayzezheoeevuukuy
         || class_310.method_1551().field_1687 != null) {
         this.bspfiunjeqnhgfxjgaj();
      }
   }

   private void bspfiunjeqnhgfxjgaj() {
      this.blsnnyntrptmmqnjjnx = null;
      this.bugzwebfowtzwllzapk = null;
      this.bxiqitpcilnglleccqc = 0;
      this.binppfnnjhilyirkaqr = null;
      this.bhaayzezheoeevuukuy = false;
   }

   private void baoaaiqfpbwpslyxaui() {
      class_310 var2 = class_310.method_1551();
      if (this.binppfnnjhilyirkaqr != null) {
         this.bxdqzobyltkxlokvcvp(var2);
      } else {
         class_746 var3 = var2.field_1724;
         class_638 var4 = var2.field_1687;
         if (var3 != null && var4 != null && !(var2.field_1755 instanceof class_3928)) {
            if (var4 != this.blsnnyntrptmmqnjjnx || var3 != this.bugzwebfowtzwllzapk) {
               this.blsnnyntrptmmqnjjnx = var4;
               this.bugzwebfowtzwllzapk = var3;
               this.bxiqitpcilnglleccqc = 0;
            }

            if (!bjbuqboszjjecjhwvtr.bgwhwihbukxgcmfkmlw(var4)) {
               this.bxiqitpcilnglleccqc = 0;
            } else {
               double var5 = var3.method_23318();
               float var1;
               if (var5 >= (var1 = this.bkrzsxcayzhjejoyebv.bxnuxyapljbjsoudumb()) + 4.0F) {
                  if (this.bxiqitpcilnglleccqc < 40) {
                     this.bxiqitpcilnglleccqc++;
                  }
               } else if (var5 < var1) {
                  boolean var7 = this.bxiqitpcilnglleccqc >= 40;
                  this.bxiqitpcilnglleccqc = 0;
                  if (var7) {
                     this.bkctflqpmnptkckehdv(var2, var5);
                  }
               }
            }
         } else {
            this.bxiqitpcilnglleccqc = 0;
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_310 var1, double var2) {
      class_642 var4 = var1.method_1542() ? null : var1.method_1558();
      if (var4 != null && !var4.method_52811()) {
         bpwkpivezyyzwpyoxfq.info("[Anubis] Auto Relog: reached Y {}, relogging", (int)Math.floor(var2));
         this.binppfnnjhilyirkaqr = var4;
         this.bhaayzezheoeevuukuy = false;
         this.bzitpgrvboibwjmujdx = Math.round(this.bscferwjwnntxpnxsfr.bxnuxyapljbjsoudumb() * 20.0F);
      }
   }

   private void bxdqzobyltkxlokvcvp(class_310 var1) {
      if (!this.bhaayzezheoeevuukuy) {
         if (var1.field_1687 == this.blsnnyntrptmmqnjjnx && var1.field_1724 == this.bugzwebfowtzwllzapk && var1.field_1687 != null) {
            com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr(
               this, com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.DISCONNECT, () -> {
                  var1.method_73360(class_638.field_61021);
                  this.bhaayzezheoeevuukuy = true;
               }
            );
         } else {
            this.bspfiunjeqnhgfxjgaj();
         }
      } else if (var1.field_1687 == null && var1.field_1755 instanceof class_500) {
         if (--this.bzitpgrvboibwjmujdx <= 0) {
            class_642 var2 = this.binppfnnjhilyirkaqr;
            class_437 var3 = var1.field_1755;
            this.binppfnnjhilyirkaqr = null;
            var1.method_63588(
               () -> {
                  if (this.blnkycjhotsdbmeggss()
                     && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
                     && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
                     && var1.field_1755 == var3
                     && var1.field_1687 == null) {
                     class_412.method_36877(var3, var1, class_639.method_2950(var2.field_3761), var2, false, null);
                  }
               }
            );
         }
      } else {
         this.binppfnnjhilyirkaqr = null;
      }
   }
}
