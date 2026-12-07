package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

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
public final class bdyoawrbljahdmcyqqi extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final Logger bxclhtqrlyuakkvklur = LoggerFactory.getLogger("Anubis");
   private static final int bznjkhxptcwqfojfnmk = 5;
   private static final String bdhquxqlcfgsqorvjia = "Beat Top Order";
   private static final String bkqmyucqsiqcgbcwhth = "Fixed";
   private final com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn blxeobqeomvmzuzgiva = this.bkctflqpmnptkckehdv(
      "product", new com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn("Product", "1", "1", "2", "3", "4", "5")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[] bhaemggilaphpjqzzhn = new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[5];
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[] bbaokxrkmhukiplygmo = new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[5];
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[] bzdpibmjfwpbmhfeopr = new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[5];
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx[] bsuxkyyvkoqvlntarli = new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx[5];
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[] bbjytrorpnyzhkjrrpx = new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[5];
   private final com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn[] bzbmsbaqeuepsmaowih = new com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn[5];
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[] bjwiruwclofvglhrycr = new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[5];
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[] budrrkngiwpfavpisnk = new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[5];
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[] banellfasrjjeedahaa = new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi[5];
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bzqzafugvbcvjxepiku;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bwduseftohmeqwgoooi;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz btspuertcskwmqdjqkl;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bevjncmjrmqveogokmr;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bjcrziyjvlrbrxhqnou;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bzczwtgioeqvyxrgpkr;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bdbypwtjgwzfcsdlfqe;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bxslcncnohwmqkuabeq;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz brtwzfwzsuffpfcmwal;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz blepuqwyfdsicahylvr;
   private final btktsyzjpevueiiqpxe bokmuatvkkcujorshaq = new btktsyzjpevueiiqpxe(this, "RANKMC Order AH Trader");
   private volatile btewvctgzwuxdhjclwb bhsjrhnqjzlkchufiwx;

   public bdyoawrbljahdmcyqqi() {
      super(
         "order-ah-seller",
         "Order AH Trader",
         "Sells an item on the Auction House, undercuts other sellers and restocks through orders.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bcuesxoifukoikdxaqm
      );
      this.brxpnmzptdkxjeztnus();

      for (int var1 = 0; var1 < 5; var1++) {
         int var3 = var1 + 1;
         String var4 = "product-" + var3 + "-";
         this.bhaemggilaphpjqzzhn[var1] = this.bkctflqpmnptkckehdv(
            var4 + "item",
            new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Item", var3 == 1 ? "barrel" : "")
               .byfbkffefszbolnfgdo("e.g. barrel or diamond_chestplate")
               .buxwgylesshlhtekqng()
         );
         this.bbaokxrkmhukiplygmo[var1] = this.bkctflqpmnptkckehdv(
            var4 + "min-price",
            new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Min Price (each)", var3 == 1 ? "3k" : "1k")
               .byfbkffefszbolnfgdo("e.g. 3k")
         );
         this.bzdpibmjfwpbmhfeopr[var1] = this.bkctflqpmnptkckehdv(
            var4 + "enchants",
            new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Enchantments", "")
               .bkctflqpmnptkckehdv(this.bhaemggilaphpjqzzhn[var1])
         );
         this.bsuxkyyvkoqvlntarli[var1] = this.bkctflqpmnptkckehdv(
            var4 + "restock", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Restock With Orders", false)
         );
         this.bbjytrorpnyzhkjrrpx[var1] = this.bkctflqpmnptkckehdv(
            var4 + "order-amount",
            new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Order Amount", "64").byfbkffefszbolnfgdo("e.g. 64")
         );
         this.bzbmsbaqeuepsmaowih[var1] = this.bkctflqpmnptkckehdv(
            var4 + "order-price",
            new com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn("Order Price", "Beat Top Order", "Beat Top Order", "Fixed")
         );
         this.bjwiruwclofvglhrycr[var1] = this.bkctflqpmnptkckehdv(
            var4 + "fixed-price",
            new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Fixed Order Price (each)", "100").byfbkffefszbolnfgdo("e.g. 150k")
         );
         this.budrrkngiwpfavpisnk[var1] = this.bkctflqpmnptkckehdv(
            var4 + "bid-increment",
            new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Beat By", "1").byfbkffefszbolnfgdo("e.g. 1 or 100")
         );
         this.banellfasrjjeedahaa[var1] = this.bkctflqpmnptkckehdv(
            var4 + "max-price",
            new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Max Order Price (each)", "").byfbkffefszbolnfgdo("Empty = no limit")
         );
         int var5 = var1;

         for (com.bulletclient.client.compat.anubis.module.setting.bssjifcbliuubueddkh var9 : new com.bulletclient.client.compat.anubis.module.setting.bssjifcbliuubueddkh[]{
            this.bhaemggilaphpjqzzhn[var1],
            this.bbaokxrkmhukiplygmo[var1],
            this.bzdpibmjfwpbmhfeopr[var1],
            this.bsuxkyyvkoqvlntarli[var1],
            this.bbjytrorpnyzhkjrrpx[var1],
            this.bzbmsbaqeuepsmaowih[var1],
            this.bjwiruwclofvglhrycr[var1],
            this.budrrkngiwpfavpisnk[var1],
            this.banellfasrjjeedahaa[var1]
         }) {
            var9.bkctflqpmnptkckehdv(() -> this.selected() == var5);
         }

         this.bzdpibmjfwpbmhfeopr[var1]
            .bkctflqpmnptkckehdv(
               () -> this.selected() == var5
                  && com.bulletclient.client.compat.anubis.util.bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx(
                     bxncoqjatpdqxpxgouc.resolveItem(this.bhaemggilaphpjqzzhn[var5].bftnhtyrririhlmzfns())
                  )
            );
         this.bbjytrorpnyzhkjrrpx[var1].bkctflqpmnptkckehdv(() -> this.selected() == var5 && this.bsuxkyyvkoqvlntarli[var5].bmwcsftxhkayxvxszyk());
         this.bzbmsbaqeuepsmaowih[var1].bkctflqpmnptkckehdv(() -> this.selected() == var5 && this.bsuxkyyvkoqvlntarli[var5].bmwcsftxhkayxvxszyk());
         this.bjwiruwclofvglhrycr[var1]
            .bkctflqpmnptkckehdv(
               () -> this.selected() == var5
                  && this.bsuxkyyvkoqvlntarli[var5].bmwcsftxhkayxvxszyk()
                  && this.bzbmsbaqeuepsmaowih[var5].bzasaihdbjxonxhsoky("Fixed")
            );
         this.budrrkngiwpfavpisnk[var1]
            .bkctflqpmnptkckehdv(
               () -> this.selected() == var5
                  && this.bsuxkyyvkoqvlntarli[var5].bmwcsftxhkayxvxszyk()
                  && this.bzbmsbaqeuepsmaowih[var5].bzasaihdbjxonxhsoky("Beat Top Order")
            );
         this.banellfasrjjeedahaa[var1].bkctflqpmnptkckehdv(() -> this.selected() == var5 && this.bsuxkyyvkoqvlntarli[var5].bmwcsftxhkayxvxszyk());
      }

      this.bzqzafugvbcvjxepiku = this.bkctflqpmnptkckehdv(
         "undercut", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Undercut By", "100").byfbkffefszbolnfgdo("e.g. 100")
      );
      this.bwduseftohmeqwgoooi = this.bkctflqpmnptkckehdv(
         "price-check",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Price Check (s)", 120.0F, 10.0F, 600.0F).bvgzgwrclrwtmyyzdmz(10.0F)
      );
      this.btspuertcskwmqdjqkl = this.bkctflqpmnptkckehdv(
         "sales-check",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Sales Check (s)", 20.0F, 5.0F, 300.0F).bvgzgwrclrwtmyyzdmz(5.0F)
      );
      this.bevjncmjrmqveogokmr = this.bkctflqpmnptkckehdv(
         "per-listing",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Items Per Listing", 1.0F, 1.0F, 64.0F).bvgzgwrclrwtmyyzdmz(1.0F)
      );
      this.bjcrziyjvlrbrxhqnou = this.bkctflqpmnptkckehdv(
         "max-listings",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Max Listings", 25.0F, 1.0F, 50.0F).bvgzgwrclrwtmyyzdmz(1.0F)
      );
      this.bzczwtgioeqvyxrgpkr = this.bkctflqpmnptkckehdv(
         "listing-delay",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Listing Delay (s)", 0.0F, 0.0F, 5.0F).bvgzgwrclrwtmyyzdmz(0.25F)
      );
      this.bdbypwtjgwzfcsdlfqe = this.bkctflqpmnptkckehdv(
         "relist-gap",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Relist Higher At (x undercut)", 3.0F, 1.0F, 20.0F)
            .bvgzgwrclrwtmyyzdmz(0.5F)
      );
      this.bxslcncnohwmqkuabeq = this.bkctflqpmnptkckehdv(
         "ignore-drops",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Ignore Drops Over (x undercut)", 20.0F, 1.0F, 100.0F)
            .bvgzgwrclrwtmyyzdmz(1.0F)
      );
      this.brtwzfwzsuffpfcmwal = this.bkctflqpmnptkckehdv(
         "collect-slots",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Collect Up To (slots)", 18.0F, 1.0F, 36.0F).bvgzgwrclrwtmyyzdmz(1.0F)
      );
      this.blepuqwyfdsicahylvr = this.bkctflqpmnptkckehdv(
         "order-check",
         new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Order Check (s)", 15.0F, 5.0F, 300.0F).bvgzgwrclrwtmyyzdmz(5.0F)
      );
      this.brtwzfwzsuffpfcmwal.bkctflqpmnptkckehdv(this::biqpjuekgrglvqebftg);
      this.blepuqwyfdsicahylvr.bkctflqpmnptkckehdv(this::biqpjuekgrglvqebftg);
   }

   private int selected() {
      return Integer.parseInt(this.blxeobqeomvmzuzgiva.bftnhtyrririhlmzfns()) - 1;
   }

   private boolean biqpjuekgrglvqebftg() {
      return this.bsuxkyyvkoqvlntarli[this.selected()].bmwcsftxhkayxvxszyk();
   }

   @Override
   public boolean bhobugchdsaaunxcako() {
      return false;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null && var2.method_1548() != null) {
         String var3 = this.bbyqkpbgykuxfyclqxa();
         if (var3 != null) {
            this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh(var3));
            this.blyosljivckuietwish();
         } else {
            btewvctgzwuxdhjclwb var1;
            this.bhsjrhnqjzlkchufiwx = var1 = new btewvctgzwuxdhjclwb(
               this, this.bokmuatvkkcujorshaq, this.bvhdjmsvuhqqcqkrway(), this.byulykeufmoxkldhaiw(), var2.method_1548().method_1676()
            );
            this.bokmuatvkkcujorshaq
               .bkctflqpmnptkckehdv(
                  var1::run,
                  var3x -> {
                     bxclhtqrlyuakkvklur.error("[Anubis] Order AH Trader stopped", var3x);
                     this.bkctflqpmnptkckehdv(
                        com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                           .bqvfnbleutdmpguxhqn("Stopped")
                           .bgwhwihbukxgcmfkmlw(": " + var3x)
                     );
                     var2.execute(() -> {
                        if (this.bhsjrhnqjzlkchufiwx == var1) {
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
      this.bhsjrhnqjzlkchufiwx = null;
      this.bokmuatvkkcujorshaq.bhuxhnxxrbwerwqeisb();
      bhchzcpptyvoksmewkr.bhchzcpptyvoksmewkr(this);
      if (this.blnkycjhotsdbmeggss()) {
         this.setEnabled(false);
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      btewvctgzwuxdhjclwb var1 = this.bhsjrhnqjzlkchufiwx;
      this.bhsjrhnqjzlkchufiwx = null;
      this.bokmuatvkkcujorshaq.bhuxhnxxrbwerwqeisb();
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
      btewvctgzwuxdhjclwb var4 = this.bhsjrhnqjzlkchufiwx;
      if (var4 != null) {
         class_2596 var3 = var1.bvnzeoacxveukyzsydh;
         class_7439 var2;
         if (var1.bvnzeoacxveukyzsydh instanceof class_7439 && (var2 = (class_7439)var3).comp_763() != null) {
            var4.batqmzqcbmuzfjtbnmu(var2.comp_763().getString());
         }
      }
   }

   private String bbyqkpbgykuxfyclqxa() {
      int var1 = this.selected();
      class_1792 var2 = bxncoqjatpdqxpxgouc.resolveItem(this.bhaemggilaphpjqzzhn[var1].bftnhtyrririhlmzfns());
      if (var2 == null) {
         return "Product " + (var1 + 1) + ": unknown item '" + this.bhaemggilaphpjqzzhn[var1].bftnhtyrririhlmzfns() + "'.";
      } else if (bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.bbaokxrkmhukiplygmo[var1].bftnhtyrririhlmzfns()) <= 0L) {
         return "Product " + (var1 + 1) + ": Min Price must be a price like 3k.";
      } else if (bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.bzqzafugvbcvjxepiku.bftnhtyrririhlmzfns()) < 0L) {
         return "Undercut By must be a price like 100.";
      } else if (!this.bsuxkyyvkoqvlntarli[var1].bmwcsftxhkayxvxszyk()) {
         return null;
      } else if (bucoluonrhhcgfjnzzy(this.bbjytrorpnyzhkjrrpx[var1].bftnhtyrririhlmzfns()) <= 0) {
         return "Product " + (var1 + 1) + ": Order Amount must be a whole number.";
      } else if (this.bzbmsbaqeuepsmaowih[var1].bzasaihdbjxonxhsoky("Fixed")
         && bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.bjwiruwclofvglhrycr[var1].bftnhtyrririhlmzfns()) <= 0L) {
         return "Product " + (var1 + 1) + ": Fixed Order Price must be a price like 150k.";
      } else if (this.bzbmsbaqeuepsmaowih[var1].bzasaihdbjxonxhsoky("Beat Top Order")
         && bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.budrrkngiwpfavpisnk[var1].bftnhtyrririhlmzfns()) <= 0L) {
         return "Product " + (var1 + 1) + ": Beat By must be a price like 1.";
      } else {
         return !this.banellfasrjjeedahaa[var1].bftnhtyrririhlmzfns().isBlank()
               && bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.banellfasrjjeedahaa[var1].bftnhtyrririhlmzfns()) <= 0L
            ? "Product " + (var1 + 1) + ": Max Order Price must be empty or a price like 200k."
            : null;
      }
   }

   private bxncoqjatpdqxpxgouc bvhdjmsvuhqqcqkrway() {
      int var1 = this.selected();
      class_1792 var2 = bxncoqjatpdqxpxgouc.resolveItem(this.bhaemggilaphpjqzzhn[var1].bftnhtyrririhlmzfns());
      long var3 = this.banellfasrjjeedahaa[var1].bftnhtyrririhlmzfns().isBlank()
         ? 0L
         : bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.banellfasrjjeedahaa[var1].bftnhtyrririhlmzfns());
      return new bxncoqjatpdqxpxgouc(
         var2,
         this.bhaemggilaphpjqzzhn[var1].bftnhtyrririhlmzfns().trim(),
         bxncoqjatpdqxpxgouc.searchText(var2),
         new class_1799(var2).method_7964().getString(),
         bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.bbaokxrkmhukiplygmo[var1].bftnhtyrririhlmzfns()),
         com.bulletclient.client.compat.anubis.util.bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx(var2)
            ? bxncoqjatpdqxpxgouc.parseEnchants(this.bzdpibmjfwpbmhfeopr[var1].bftnhtyrririhlmzfns())
            : List.of(),
         this.bsuxkyyvkoqvlntarli[var1].bmwcsftxhkayxvxszyk(),
         bucoluonrhhcgfjnzzy(this.bbjytrorpnyzhkjrrpx[var1].bftnhtyrririhlmzfns()),
         this.bzbmsbaqeuepsmaowih[var1].bzasaihdbjxonxhsoky("Beat Top Order"),
         Math.max(1L, bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.bjwiruwclofvglhrycr[var1].bftnhtyrririhlmzfns())),
         Math.max(1L, bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.budrrkngiwpfavpisnk[var1].bftnhtyrririhlmzfns())),
         Math.max(0L, var3)
      );
   }

   private bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv byulykeufmoxkldhaiw() {
      return new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(
         Math.max(0L, bduerghvnfxovuowvek.bxxahpbipmllcftmlok(this.bzqzafugvbcvjxepiku.bftnhtyrririhlmzfns())),
         (long)(this.bwduseftohmeqwgoooi.bxnuxyapljbjsoudumb() * 1000.0F),
         (long)(this.btspuertcskwmqdjqkl.bxnuxyapljbjsoudumb() * 1000.0F),
         this.bevjncmjrmqveogokmr.bgchnprwtirmjdwzuhn(),
         this.bjcrziyjvlrbrxhqnou.bgchnprwtirmjdwzuhn(),
         (long)(this.bzczwtgioeqvyxrgpkr.bxnuxyapljbjsoudumb() * 1000.0F),
         this.bdbypwtjgwzfcsdlfqe.bxnuxyapljbjsoudumb(),
         this.bxslcncnohwmqkuabeq.bxnuxyapljbjsoudumb(),
         this.brtwzfwzsuffpfcmwal.bgchnprwtirmjdwzuhn(),
         (long)(this.blepuqwyfdsicahylvr.bxnuxyapljbjsoudumb() * 1000.0F)
      );
   }

   private static int bucoluonrhhcgfjnzzy(String var0) {
      try {
         int var1 = Integer.parseInt(var0.trim());
         return var1 > 0 ? var1 : -1;
      } catch (NumberFormatException var2) {
         return -1;
      }
   }

   private void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var1) {
      com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, var1);
   }
}
