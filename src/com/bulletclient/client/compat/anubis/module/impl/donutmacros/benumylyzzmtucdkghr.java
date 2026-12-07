package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class benumylyzzmtucdkghr extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final Logger bxipsbvuiciyrsepwcy = LoggerFactory.getLogger("Anubis");
   private static final int blhnfaxcigroisqupvr = 9;
   private static final String bomsyzuxunriwsnfchy = "Fixed";
   private static final String bwsrjvjsfweibunzlcu = "Auto (beat cheapest)";
   private final com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn bizixshlkorxgnejxrv = this.bkctflqpmnptkckehdv(
      "items", new com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn("Items", "1", "1", "2", "3", "4", "5", "6", "7", "8", "9")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn bemrxpztnfflzmwnnsx = this.bkctflqpmnptkckehdv(
      "pricing", new com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn("Pricing", "Fixed", "Fixed", "Auto (beat cheapest)")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[] bpvzbdghigryjwcqbms = new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[9];
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[] beoczkrztkeqinsydnn = new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[9];
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[] bwhwfvluddzfkwwokop = new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[9];
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bztrzobnygajsvwdxbf;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bhlyshbexvcyigjdcjy;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bdgfbgsckizzhdrrhrw;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bqcfaccdiybvokrmmqz;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bvidwzvsauziwhiqtoa;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bnilqlqzshukplkmrwt;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bhapaoucoksdlnuxexu;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bxhvplmueeyximfgwwl;
   private final btktsyzjpevueiiqpxe bqzgxoombcalwexoifg = new btktsyzjpevueiiqpxe(this, "RANKMC AH Sell");
   private volatile bkctflqpmnptkckehdv bvaostvfijgvljikbyh;

   public benumylyzzmtucdkghr() {
      super(
         "ah-sell",
         "AH Sell",
         "Lists up to 9 items from your inventory on the Auction House at your price or the cheapest price.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bcuesxoifukoikdxaqm
      );
      this.brxpnmzptdkxjeztnus();

      for (int var1 = 0; var1 < 9; var1++) {
         int var2 = var1 + 1;
         int var3 = var1;
         this.bpvzbdghigryjwcqbms[var1] = this.bkctflqpmnptkckehdv(
            "item-" + var2,
            new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Item " + var2, "")
               .byfbkffefszbolnfgdo("e.g. diamond_block")
               .buxwgylesshlhtekqng()
         );
         this.beoczkrztkeqinsydnn[var1] = this.bkctflqpmnptkckehdv(
            "enchants-" + var2,
            new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Enchantments " + var2, "")
               .bkctflqpmnptkckehdv(this.bpvzbdghigryjwcqbms[var1])
         );
         this.bwhwfvluddzfkwwokop[var1] = this.bkctflqpmnptkckehdv(
            "price-" + var2,
            new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Price " + var2 + " (each)", "")
               .byfbkffefszbolnfgdo("e.g. 5k (Auto: lowest price)")
         );
         this.bpvzbdghigryjwcqbms[var1].bkctflqpmnptkckehdv(() -> var2 <= this.bxdxhihvtwqgjhczqsu());
         this.beoczkrztkeqinsydnn[var1]
            .bkctflqpmnptkckehdv(
               () -> var2 <= this.bxdxhihvtwqgjhczqsu()
                  && com.bulletclient.client.compat.anubis.util.bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx(
                     bxncoqjatpdqxpxgouc.resolveItem(this.bpvzbdghigryjwcqbms[var3].bftnhtyrririhlmzfns())
                  )
            );
         this.bwhwfvluddzfkwwokop[var1].bkctflqpmnptkckehdv(() -> var2 <= this.bxdxhihvtwqgjhczqsu());
      }

      this.bztrzobnygajsvwdxbf = this.bkctflqpmnptkckehdv(
         "undercut", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Undercut By", "100").byfbkffefszbolnfgdo("e.g. 100")
      );
      this.bhlyshbexvcyigjdcjy = this.bkctflqpmnptkckehdv(
         "price-check",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Price Check (s)", 120.0F, 10.0F, 600.0F).bvgzgwrclrwtmyyzdmz(10.0F)
      );
      this.bdgfbgsckizzhdrrhrw = this.bkctflqpmnptkckehdv(
         "relist-gap",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Relist Higher At (x undercut)", 3.0F, 1.0F, 20.0F)
            .bvgzgwrclrwtmyyzdmz(0.5F)
      );
      this.bqcfaccdiybvokrmmqz = this.bkctflqpmnptkckehdv(
         "ignore-drops",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Ignore Drops Over (x undercut)", 20.0F, 1.0F, 100.0F)
            .bvgzgwrclrwtmyyzdmz(1.0F)
      );
      this.bvidwzvsauziwhiqtoa = this.bkctflqpmnptkckehdv(
         "sales-check",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Sales Check (s)", 20.0F, 5.0F, 300.0F).bvgzgwrclrwtmyyzdmz(5.0F)
      );
      this.bnilqlqzshukplkmrwt = this.bkctflqpmnptkckehdv(
         "per-listing",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Items Per Listing", 1.0F, 1.0F, 64.0F).bvgzgwrclrwtmyyzdmz(1.0F)
      );
      this.bhapaoucoksdlnuxexu = this.bkctflqpmnptkckehdv(
         "max-listings",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Max Listings", 25.0F, 1.0F, 50.0F).bvgzgwrclrwtmyyzdmz(1.0F)
      );
      this.bxhvplmueeyximfgwwl = this.bkctflqpmnptkckehdv(
         "listing-delay",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Listing Delay (s)", 0.0F, 0.0F, 5.0F).bvgzgwrclrwtmyyzdmz(0.25F)
      );
      this.bztrzobnygajsvwdxbf.bkctflqpmnptkckehdv(this::bjjgvjuycdfylyejgkz);
      this.bhlyshbexvcyigjdcjy.bkctflqpmnptkckehdv(this::bjjgvjuycdfylyejgkz);
      this.bdgfbgsckizzhdrrhrw.bkctflqpmnptkckehdv(this::bjjgvjuycdfylyejgkz);
      this.bqcfaccdiybvokrmmqz.bkctflqpmnptkckehdv(this::bjjgvjuycdfylyejgkz);
   }

   private int bxdxhihvtwqgjhczqsu() {
      return Integer.parseInt(this.bizixshlkorxgnejxrv.bftnhtyrririhlmzfns());
   }

   private boolean bjjgvjuycdfylyejgkz() {
      return this.bemrxpztnfflzmwnnsx.bzasaihdbjxonxhsoky("Auto (beat cheapest)");
   }

   @Override
   public boolean bhobugchdsaaunxcako() {
      return false;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null && var2.method_1548() != null) {
         ArrayList var3 = new ArrayList();
         String var4 = this.benumylyzzmtucdkghr(var3);
         if (var4 != null) {
            this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh(var4));
            this.blyosljivckuietwish();
         } else {
            bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var5 = new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(
               Math.max(0L, bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.bztrzobnygajsvwdxbf.bftnhtyrririhlmzfns())),
               (long)(this.bhlyshbexvcyigjdcjy.bxnuxyapljbjsoudumb() * 1000.0F),
               (long)(this.bvidwzvsauziwhiqtoa.bxnuxyapljbjsoudumb() * 1000.0F),
               this.bnilqlqzshukplkmrwt.bgchnprwtirmjdwzuhn(),
               this.bhapaoucoksdlnuxexu.bgchnprwtirmjdwzuhn(),
               (long)(this.bxhvplmueeyximfgwwl.bxnuxyapljbjsoudumb() * 1000.0F),
               this.bdgfbgsckizzhdrrhrw.bxnuxyapljbjsoudumb(),
               this.bqcfaccdiybvokrmmqz.bxnuxyapljbjsoudumb(),
               36,
               15000L
            );
            bkctflqpmnptkckehdv var1;
            this.bvaostvfijgvljikbyh = var1 = new bkctflqpmnptkckehdv(
               this, this.bqzgxoombcalwexoifg, var3, !this.bjjgvjuycdfylyejgkz(), var5, var2.method_1548().method_1676()
            );
            this.bqzgxoombcalwexoifg
               .bkctflqpmnptkckehdv(
                  var1::run,
                  var3x -> {
                     bxipsbvuiciyrsepwcy.error("[Anubis] AH Sell stopped", var3x);
                     this.bkctflqpmnptkckehdv(
                        com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                           .bqvfnbleutdmpguxhqn("Stopped")
                           .bgwhwihbukxgcmfkmlw(": " + var3x)
                     );
                     var2.execute(() -> {
                        if (this.bvaostvfijgvljikbyh == var1) {
                           this.setEnabled(false);
                        }
                     });
                  }
               );
         }
      } else {
         this.bkctflqpmnptkckehdv(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Join a server first.")
         );
         this.blyosljivckuietwish();
      }
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bvaostvfijgvljikbyh = null;
      this.bqzgxoombcalwexoifg.bhuxhnxxrbwerwqeisb();
      bhchzcpptyvoksmewkr.bhchzcpptyvoksmewkr(this);
      if (this.blnkycjhotsdbmeggss()) {
         this.setEnabled(false);
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      bkctflqpmnptkckehdv var1 = this.bvaostvfijgvljikbyh;
      this.bvaostvfijgvljikbyh = null;
      this.bqzgxoombcalwexoifg.bhuxhnxxrbwerwqeisb();
      class_310 var2 = class_310.method_1551();
      class_746 var3 = var2.field_1724;
      if (var1 != null && var3 != null) {
         if (var3.field_7512 != var3.field_7498) {
            bssjifcbliuubueddkh.bsxubcxqdnuuobulofm(this);
         } else {
            bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(this, var2);
         }

         this.bkctflqpmnptkckehdv(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bgwhwihbukxgcmfkmlw(var1.bzjtgsqmhfsoakmwffy())
         );
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onPacket(com.bulletclient.client.compat.anubis.event.impl.bvgzgwrclrwtmyyzdmz var1) {
      bkctflqpmnptkckehdv var4 = this.bvaostvfijgvljikbyh;
      if (var4 != null) {
         class_2596 var3 = var1.bvnzeoacxveukyzsydh;
         class_7439 var2;
         if (var1.bvnzeoacxveukyzsydh instanceof class_7439 && (var2 = (class_7439)var3).comp_763() != null) {
            var4.batqmzqcbmuzfjtbnmu(var2.comp_763().getString());
         }
      }
   }

   private String benumylyzzmtucdkghr(List<bxncoqjatpdqxpxgouc> var1) {
      if (this.bjjgvjuycdfylyejgkz() && bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.bztrzobnygajsvwdxbf.bftnhtyrririhlmzfns()) < 0L) {
         return "Undercut By must be a price like 100.";
      } else {
         HashSet var2 = new HashSet();

         for (int var3 = 0; var3 < this.bxdxhihvtwqgjhczqsu(); var3++) {
            String var4 = this.bpvzbdghigryjwcqbms[var3].bftnhtyrririhlmzfns().trim();
            if (!var4.isEmpty()) {
               class_1792 var5 = bxncoqjatpdqxpxgouc.resolveItem(var4);
               if (var5 == null) {
                  return "Item " + (var3 + 1) + ": unknown item '" + var4 + "'.";
               }

               if (!var2.add(var5)) {
                  return "Item " + (var3 + 1) + ": " + var4 + " is listed twice.";
               }

               long var6 = bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.bwhwfvluddzfkwwokop[var3].bftnhtyrririhlmzfns());
               if (var6 <= 0L) {
                  return "Item " + (var3 + 1) + ": set a price like 5k" + (this.bjjgvjuycdfylyejgkz() ? " (the lowest price Auto may use)." : ".");
               }

               List var8 = com.bulletclient.client.compat.anubis.util.bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx(var5)
                  ? bxncoqjatpdqxpxgouc.parseEnchants(this.beoczkrztkeqinsydnn[var3].bftnhtyrririhlmzfns())
                  : List.of();
               var1.add(
                  new bxncoqjatpdqxpxgouc(
                     var5, var4, bxncoqjatpdqxpxgouc.searchText(var5), new class_1799(var5).method_7964().getString(), var6, var8, false, 1, true, 1L, 1L, 0L
                  )
               );
            }
         }

         return var1.isEmpty() ? "Set at least one item." : null;
      }
   }

   private void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var1) {
      com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, var1);
   }
}
