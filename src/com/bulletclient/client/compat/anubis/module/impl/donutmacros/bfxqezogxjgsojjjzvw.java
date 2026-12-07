package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class bfxqezogxjgsojjjzvw extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final Logger bshxgnxuijttnwgyqct = LoggerFactory.getLogger("Anubis");
   private static final String bficlnrxisjppaayhil = "Exactly these";
   private static final String bhoxsfmfzgalrtsyaxx = "At least these";
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bkorconfpjkjvhhvzwi = this.bkctflqpmnptkckehdv(
      "item",
      new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Item", barmyywqevseuzkmjfd.bkctflqpmnptkckehdv.SHARD_AXE.value)
         .bjbuqboszjjecjhwvtr(barmyywqevseuzkmjfd.bkctflqpmnptkckehdv.bfsrghqadruropqofdr())
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bbommqicrrgcgiwqodo = this.bkctflqpmnptkckehdv(
      "max-price", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Buy Below (each)", "").byfbkffefszbolnfgdo("e.g. 50m")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bwxijxppfvdbiqososj = this.bkctflqpmnptkckehdv(
      "enchants",
      new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Enchantments", "")
         .byfbkffefszbolnfgdo("e.g. protection 2, unbreaking 3, mending")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn bzxzbctpbvwkebephnx = this.bkctflqpmnptkckehdv(
      "enchant-match",
      new com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn("Enchant Match", "Exactly these", "Exactly these", "At least these")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz birkdwfmnwcvxwshjft = this.bkctflqpmnptkckehdv(
      "min-hours",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Min Time Left (h)", 0.0F, 0.0F, 48.0F).bvgzgwrclrwtmyyzdmz(0.5F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz btzynjtrztptxqdxcdo = this.bkctflqpmnptkckehdv(
      "refresh",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Refresh Every (ms)", 300.0F, 100.0F, 2000.0F).bvgzgwrclrwtmyyzdmz(50.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz brrfswgehnjyvsidgjf = this.bkctflqpmnptkckehdv(
      "settle",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Wait After Page Change (ms)", 200.0F, 50.0F, 1000.0F)
         .bvgzgwrclrwtmyyzdmz(25.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi blqnxlzmljxnpwphjcs = this.bkctflqpmnptkckehdv(
      "budget",
      new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Max Total Spend", "").byfbkffefszbolnfgdo("e.g. 500m, empty = no limit")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx biszmqypuacoyxkfxkb = this.bkctflqpmnptkckehdv(
      "require-confirm", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Only Buy With Confirm", false)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bufurxtobovjmmsizvo = this.bkctflqpmnptkckehdv(
      "max-buys",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Stop After (buys, 0 = never)", 0.0F, 0.0F, 100.0F)
         .bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bacfhdstxyiqhxfsfqv = this.bkctflqpmnptkckehdv(
      "auto-sell", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Auto Sell", false)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bvzgyzjmcuzfmfsvxpr = this.bkctflqpmnptkckehdv(
      "sell-price", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Sell Price (each)", "").byfbkffefszbolnfgdo("e.g. 60m")
   );
   private final btktsyzjpevueiiqpxe bytimnvlaavncqdpmdv = new btktsyzjpevueiiqpxe(this, "RANKMC AH Sniper");
   private volatile bgqurtxjxahwllrsdlj boorjxxdnozvezwwcah;

   public bfxqezogxjgsojjjzvw() {
      super(
         "ah-sniper",
         "AH Sniper",
         "Refreshes the AH and instantly buys your item below your price, with optional auto selling.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bcuesxoifukoikdxaqm
      );
      this.brxpnmzptdkxjeztnus();
      this.bzxzbctpbvwkebephnx.bkctflqpmnptkckehdv(() -> !this.bwxijxppfvdbiqososj.bftnhtyrririhlmzfns().isBlank());
      this.bvzgyzjmcuzfmfsvxpr.bkctflqpmnptkckehdv(this.bacfhdstxyiqhxfsfqv::bmwcsftxhkayxvxszyk);
   }

   @Override
   public boolean bhobugchdsaaunxcako() {
      return false;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null && var2.method_1562() != null && var2.method_1548() != null) {
         long var3 = bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.bbommqicrrgcgiwqodo.bftnhtyrririhlmzfns());
         if (var3 <= 0L) {
            this.benumylyzzmtucdkghr(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Set Buy Below to a price like 50m.")
            );
            this.blyosljivckuietwish();
         } else {
            barmyywqevseuzkmjfd var5 = barmyywqevseuzkmjfd.bkctflqpmnptkckehdv(
               this.bkorconfpjkjvhhvzwi.bftnhtyrririhlmzfns(),
               this.bwxijxppfvdbiqososj.bftnhtyrririhlmzfns(),
               this.bzxzbctpbvwkebephnx.bzasaihdbjxonxhsoky("Exactly these"),
               var3,
               Math.round(this.birkdwfmnwcvxwshjft.bxnuxyapljbjsoudumb() * 60.0F)
            );
            if (var5 == null) {
               this.benumylyzzmtucdkghr(
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Pick an item to snipe first.")
               );
               this.blyosljivckuietwish();
            } else {
               long var6 = 0L;
               if (!this.blqnxlzmljxnpwphjcs.bftnhtyrririhlmzfns().isBlank()
                  && (var6 = bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.blqnxlzmljxnpwphjcs.bftnhtyrririhlmzfns())) <= 0L) {
                  this.benumylyzzmtucdkghr(
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bssjifcbliuubueddkh("Set Max Total Spend to a price like 500m, or leave it empty.")
                  );
                  this.blyosljivckuietwish();
               } else {
                  long var8 = 0L;
                  if (this.bacfhdstxyiqhxfsfqv.bmwcsftxhkayxvxszyk()) {
                     var8 = bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.bvzgyzjmcuzfmfsvxpr.bftnhtyrririhlmzfns());
                     if (var8 <= 0L) {
                        this.benumylyzzmtucdkghr(
                           com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                              .bssjifcbliuubueddkh("Set Sell Price to a price like 60m, or turn Auto Sell off.")
                        );
                        this.blyosljivckuietwish();
                        return;
                     }

                     if (var8 <= var3) {
                        this.benumylyzzmtucdkghr(
                           com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                              .bssjifcbliuubueddkh("Sell Price must be higher than Buy Below")
                              .bgwhwihbukxgcmfkmlw(", or the sniper would buy your own listing back.")
                        );
                        this.blyosljivckuietwish();
                        return;
                     }
                  }

                  bgqurtxjxahwllrsdlj var1;
                  this.boorjxxdnozvezwwcah = var1 = new bgqurtxjxahwllrsdlj(
                     this,
                     this.bytimnvlaavncqdpmdv,
                     var5,
                     this.btzynjtrztptxqdxcdo.bgchnprwtirmjdwzuhn(),
                     this.brrfswgehnjyvsidgjf.bgchnprwtirmjdwzuhn(),
                     var6,
                     this.biszmqypuacoyxkfxkb.bmwcsftxhkayxvxszyk(),
                     this.bufurxtobovjmmsizvo.bgchnprwtirmjdwzuhn(),
                     var8,
                     var2.method_1548().method_1676()
                  );
                  this.bytimnvlaavncqdpmdv
                     .bkctflqpmnptkckehdv(
                        var1::run,
                        var2x -> {
                           bshxgnxuijttnwgyqct.error("[Anubis] AH Sniper stopped", var2x);
                           this.benumylyzzmtucdkghr(
                              com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                                 .bqvfnbleutdmpguxhqn("Stopped")
                                 .bgwhwihbukxgcmfkmlw(": " + var2x)
                           );
                           this.bkctflqpmnptkckehdv(var1);
                        }
                     );
               }
            }
         }
      } else {
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Join a server first.")
         );
         this.blyosljivckuietwish();
      }
   }

   void bkctflqpmnptkckehdv(bgqurtxjxahwllrsdlj var1) {
      class_310.method_1551().execute(() -> {
         if (this.boorjxxdnozvezwwcah == var1 && this.blnkycjhotsdbmeggss()) {
            this.setEnabled(false);
         }
      });
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.boorjxxdnozvezwwcah = null;
      this.bytimnvlaavncqdpmdv.bhuxhnxxrbwerwqeisb();
      bhchzcpptyvoksmewkr.bhchzcpptyvoksmewkr(this);
      if (this.blnkycjhotsdbmeggss()) {
         this.setEnabled(false);
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      bgqurtxjxahwllrsdlj var1 = this.boorjxxdnozvezwwcah;
      this.boorjxxdnozvezwwcah = null;
      this.bytimnvlaavncqdpmdv.bhuxhnxxrbwerwqeisb();
      class_310 var2 = class_310.method_1551();
      class_746 var3 = var2.field_1724;
      if (var1 != null && var3 != null) {
         if (var3.field_7512 != var3.field_7498) {
            bssjifcbliuubueddkh.bsxubcxqdnuuobulofm(this);
         } else {
            bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(this, var2);
         }

         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bgwhwihbukxgcmfkmlw(var1.bzjtgsqmhfsoakmwffy())
         );
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onPacket(com.bulletclient.client.compat.anubis.event.impl.bvgzgwrclrwtmyyzdmz var1) {
      bgqurtxjxahwllrsdlj var4 = this.boorjxxdnozvezwwcah;
      if (var4 != null) {
         class_2596 var3 = var1.bvnzeoacxveukyzsydh;
         class_7439 var2;
         if (var1.bvnzeoacxveukyzsydh instanceof class_7439 && (var2 = (class_7439)var3).comp_763() != null) {
            var4.batqmzqcbmuzfjtbnmu(var2.comp_763().getString());
         }
      }
   }

   private void benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var1) {
      com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, var1);
   }
}
