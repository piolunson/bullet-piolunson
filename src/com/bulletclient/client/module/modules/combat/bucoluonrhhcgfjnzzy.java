package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.LocalPlayerSentStateAccessor;
import com.bulletclient.client.util.bfnwcihedjnezayknum;
import com.bulletclient.client.util.bkdporegnfjkznfmbuu;
import com.bulletclient.client.util.bkhrarxwflnakigjrqi;
import net.minecraft.class_10185;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2561;

public class bucoluonrhhcgfjnzzy extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bucoluonrhhcgfjnzzy bmrpsiisoynbvairjej;
   private static bucoluonrhhcgfjnzzy bbzmoeixsgavfwpuivq;
   private static bucoluonrhhcgfjnzzy bgfdnbnwbmwcjdgugxn;
   private final boolean blcwxquenviubulxmrm;
   private final String bwbxkbgmodmzipxgtap;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btmkomxnxceqzlnwsnb;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqgokwemocwukkjzhki;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bkkddltcraispeuafjt;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brlaxssoddkiynmffhq;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btylmpzhflbajqqwxtq;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjqazjamdngdcttfkkf;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhjczcbmfkejxaruzeb;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdzliuigddmgkhsrzkk;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqdkobmelkipyufvedf;
   private final bkdporegnfjkznfmbuu bivsrpanyhrpfndqxkp = new bkdporegnfjkznfmbuu();
   private bfnwcihedjnezayknum.bkctflqpmnptkckehdv bpeubcmrugtxsvtokqy;
   private Object bykstgfkhsbitohicqd;
   private Object bjoszuypgdpkhvjipuw;
   private Object bfwoxhloryculfxyovt;
   private class_1309 bamdczidyzfzododgdm;
   private class_1309 brumppemovmkuoalecg;
   private Object brctpxuzguvdtjdhxkt;
   private Object bsnhdtuhraeanhpdyce;
   private class_243 bysdzlgpdurqaqfrqmq;
   private class_243 bzxdmfnrpkammxwmpzr;
   private int bqrakgkkriwbicxczxl = Integer.MIN_VALUE;
   private boolean btxlcdmvfaoaqjdystg;
   private double bdtopyepjsqqkxksgxl;
   private boolean bqngyujgwoftnxmimqq;
   private long bhaseogulhauoiflokr;

   public bucoluonrhhcgfjnzzy() {
      this("WTap", "Native forward-release sprint reset with adaptive combo spacing", false);
   }

   protected bucoluonrhhcgfjnzzy(String var1, String var2, boolean var3) {
      super(var1, var2, com.bulletclient.client.module.bkctflqpmnptkckehdv.MOVEMENT, com.bulletclient.client.module.brtrqdjaojhkiehriqq.UNAUDITED);
      this.blcwxquenviubulxmrm = var3;
      this.bwbxkbgmodmzipxgtap = var1;
      this.bxlrbwggitbjmynjyzm(-1);
      if (var3) {
         bbzmoeixsgavfwpuivq = this;
      } else {
         bmrpsiisoynbvairjej = this;
      }

      this.btmkomxnxceqzlnwsnb = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Chance", 100.0, 0.0, 100.0, false, 1.0));
      this.bqgokwemocwukkjzhki = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Sprint Only", true));
      this.bkkddltcraispeuafjt = var3
         ? null
         : this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Tap Style", "W Release", "W + S", "W Release", "Sprint Key"));
      this.brlaxssoddkiynmffhq = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Tap Ticks", 1.0, 1.0, 4.0, true, 1.0));
      this.btylmpzhflbajqqwxtq = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("After Hit Ticks", 0.0, 0.0, 3.0, true, 1.0));
      this.bjqazjamdngdcttfkkf = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Combo Distance", 2.4, 1.0, 3.0, false, 0.1));
      this.bhjczcbmfkejxaruzeb = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Players Only", true));
      this.bdzliuigddmgkhsrzkk = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Adaptive", true));
      this.bqdkobmelkipyufvedf = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Debug", false));
   }

   public static bucoluonrhhcgfjnzzy bjsedkchztnigjpcqxa() {
      bucoluonrhhcgfjnzzy var0 = bbzmoeixsgavfwpuivq != null && bbzmoeixsgavfwpuivq.blnkycjhotsdbmeggss() ? bbzmoeixsgavfwpuivq : bmrpsiisoynbvairjej;
      if (bgfdnbnwbmwcjdgugxn != var0) {
         if (bmrpsiisoynbvairjej != null) {
            bmrpsiisoynbvairjej.bmbzxomxwfwinydvinp();
         }

         if (bbzmoeixsgavfwpuivq != null) {
            bbzmoeixsgavfwpuivq.bmbzxomxwfwinydvinp();
         }

         bgfdnbnwbmwcjdgugxn = var0;
      }

      return var0;
   }

   public boolean bzczwtgioeqvyxrgpkr() {
      return this.blnkycjhotsdbmeggss() && this.bfbzcpjschbfgcnbsib();
   }

   public boolean bfbzcpjschbfgcnbsib() {
      return bjsedkchztnigjpcqxa() == this
         && this.blnkycjhotsdbmeggss()
         && this.bivsrpanyhrpfndqxkp.bawczokvunmkpeviihl()
         && this.bjnydpvoyodvfybyujy()
         && !this.bxanribjlcwhoxhwnfx()
         && this.bxlmatrogqhhngijwkl.field_1724.field_6012 >= this.bhaseogulhauoiflokr;
   }

   public boolean bboqruncqbesklfuniw() {
      return this.bpeubcmrugtxsvtokqy != null && this.bpeubcmrugtxsvtokqy.style() == bfnwcihedjnezayknum.benumylyzzmtucdkghr.SPRINT_KEY;
   }

   public bfnwcihedjnezayknum.benumylyzzmtucdkghr bcquvkrquughdezkrcn() {
      return this.bpeubcmrugtxsvtokqy == null ? bfnwcihedjnezayknum.benumylyzzmtucdkghr.W_RELEASE : this.bpeubcmrugtxsvtokqy.style();
   }

   public boolean bpdbmgvuxtqvsqenfhq() {
      return bjsedkchztnigjpcqxa() == this
         && this.blnkycjhotsdbmeggss()
         && this.bivsrpanyhrpfndqxkp.bzjqlnaqecgmvmfogor()
         && this.bjnydpvoyodvfybyujy()
         && !this.bxanribjlcwhoxhwnfx();
   }

   public void blovjchydkhmrlsekom() {
      if (this.bfbzcpjschbfgcnbsib()) {
         this.bivsrpanyhrpfndqxkp.bnsscseeihlhsaogcxy(this.bxlmatrogqhhngijwkl.field_1724.field_6012);
      }
   }

   public void bgcazlpzxyyppfhevwk() {
      if (this.bpdbmgvuxtqvsqenfhq()) {
         this.bivsrpanyhrpfndqxkp.bfnwcihedjnezayknum(this.bxlmatrogqhhngijwkl.field_1724.field_6012);
      }
   }

   public void bkctflqpmnptkckehdv(class_1297 var1, boolean var2, boolean var3) {
      if (bjsedkchztnigjpcqxa() == this
         && this.blnkycjhotsdbmeggss()
         && !this.bivsrpanyhrpfndqxkp.active()
         && var3
         && this.bsagyncdloijgtvepkf()
         && !this.bxanribjlcwhoxhwnfx()
         && var1 instanceof class_1309 var4
         && var4.method_5805()
         && (!this.bhjczcbmfkejxaruzeb.bmwcsftxhkayxvxszyk() || var4 instanceof class_1657)
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var4.method_5628()) == var4
         && (!this.bqgokwemocwukkjzhki.bmwcsftxhkayxvxszyk() || var2)
         && !(Math.random() * 100.0 >= this.btmkomxnxceqzlnwsnb.bhjfvyxsgudcgswdbor())) {
         this.bprnrggxkjavxdbroxw(var4);
         this.bqngyujgwoftnxmimqq = !this.bxlmatrogqhhngijwkl.field_1724.method_5624();
         this.bpeubcmrugtxsvtokqy = this.benumylyzzmtucdkghr(var4, false);
         this.bykstgfkhsbitohicqd = new Object();
         this.bjoszuypgdpkhvjipuw = this.bxlmatrogqhhngijwkl.field_1724;
         this.bfwoxhloryculfxyovt = this.bxlmatrogqhhngijwkl.field_1687;
         this.bamdczidyzfzododgdm = var4;
         this.bhaseogulhauoiflokr = this.bvqqzvzfzwhutohuria() + (long)this.btylmpzhflbajqqwxtq.bhjfvyxsgudcgswdbor();
         this.bivsrpanyhrpfndqxkp.bkctflqpmnptkckehdv(this.bykstgfkhsbitohicqd, this.bhaseogulhauoiflokr, this.bpeubcmrugtxsvtokqy.holdInputs());
         if (this.bqdkobmelkipyufvedf.bmwcsftxhkayxvxszyk()) {
            this.bjfehufeduurmcsjjrz(
               this.bpeubcmrugtxsvtokqy.reason()
                  + " | "
                  + this.bpeubcmrugtxsvtokqy.style()
                  + " | "
                  + this.bpeubcmrugtxsvtokqy.holdInputs()
                  + " input tick(s), delay "
                  + (int)this.btylmpzhflbajqqwxtq.bhjfvyxsgudcgswdbor()
            );
         }
      }
   }

   private void bjfehufeduurmcsjjrz(String var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bxlmatrogqhhngijwkl.field_1705.method_1743().method_1812(class_2561.method_43470("§7[" + this.bwbxkbgmodmzipxgtap + "] §f" + var1));
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (bjsedkchztnigjpcqxa() != this || !this.blnkycjhotsdbmeggss()) {
         this.bmbzxomxwfwinydvinp();
      } else if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         class_1309 var1 = this.bivsrpanyhrpfndqxkp.active()
            ? this.bamdczidyzfzododgdm
            : (this.bxlmatrogqhhngijwkl.field_1692 instanceof class_1309 var2 ? var2 : null);
         if (var1 != null && var1.method_5805() && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628()) == var1) {
            this.bprnrggxkjavxdbroxw(var1);
         } else {
            this.btigowijeacvuhaixul();
         }

         if (this.bivsrpanyhrpfndqxkp.active()) {
            if (this.bjnydpvoyodvfybyujy() && !this.bxanribjlcwhoxhwnfx()) {
               if (this.bvqqzvzfzwhutohuria() >= this.bhaseogulhauoiflokr) {
                  LocalPlayerSentStateAccessor var6 = (LocalPlayerSentStateAccessor)this.bxlmatrogqhhngijwkl.field_1724;
                  class_10185 var7 = var6.bullet$getLastSentInput();
                  boolean var4 = !var6.bullet$getWasSprinting() && var7 != null && !var7.comp_3165();
                  if (this.bivsrpanyhrpfndqxkp.bawczokvunmkpeviihl()) {
                     this.bqngyujgwoftnxmimqq = !this.bxlmatrogqhhngijwkl.field_1724.method_5624();
                     bfnwcihedjnezayknum.bkctflqpmnptkckehdv var5 = this.benumylyzzmtucdkghr(
                        this.bamdczidyzfzododgdm, this.bvqqzvzfzwhutohuria() > this.bhaseogulhauoiflokr
                     );
                     if (this.bqdkobmelkipyufvedf.bmwcsftxhkayxvxszyk() && !var5.equals(this.bpeubcmrugtxsvtokqy)) {
                        this.bjfehufeduurmcsjjrz(var5.reason() + " | " + var5.style() + " | " + var5.holdInputs() + " input tick(s)");
                     }

                     this.bpeubcmrugtxsvtokqy = var5;
                     this.bivsrpanyhrpfndqxkp.balwrixlgbbrjfkglna(this.bpeubcmrugtxsvtokqy.holdInputs());
                  }

                  bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv var8 = this.bivsrpanyhrpfndqxkp
                     .bkctflqpmnptkckehdv(
                        this.bykstgfkhsbitohicqd,
                        this.bvqqzvzfzwhutohuria(),
                        var4,
                        var6.bullet$getWasSprinting(),
                        this.bjnydpvoyodvfybyujy(),
                        this.bxanribjlcwhoxhwnfx()
                     );
                  if (var8 == bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.COMPLETE || var8 == bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.CANCEL) {
                     if (this.bqdkobmelkipyufvedf.bmwcsftxhkayxvxszyk()) {
                        this.bjfehufeduurmcsjjrz(var8 == bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.COMPLETE ? "Native sprint resumed" : "Reset cancelled");
                     }

                     this.bprimikpdgyukxhclsp();
                  }
               }
            } else {
               this.bprimikpdgyukxhclsp();
            }
         }
      } else {
         this.bmbzxomxwfwinydvinp();
      }
   }

   private long bvqqzvzfzwhutohuria() {
      return this.bxlmatrogqhhngijwkl.field_1724.field_6012 + 1L;
   }

   private boolean bxanribjlcwhoxhwnfx() {
      bfxqezogxjgsojjjzvw var1 = bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
      return var1 != null && var1.blnkycjhotsdbmeggss() && var1.bjriiuymtuhhvicugdj();
   }

   private boolean bsagyncdloijgtvepkf() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5765()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6128()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_31549().field_7479
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5799()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5771()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_74025()
         && this.bxlmatrogqhhngijwkl.field_1690.field_1894.method_1434()
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1881.method_1434()
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1832.method_1434();
   }

   private boolean bjnydpvoyodvfybyujy() {
      return this.bsagyncdloijgtvepkf()
         && this.bxlmatrogqhhngijwkl.field_1724 == this.bjoszuypgdpkhvjipuw
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bfwoxhloryculfxyovt
         && this.bamdczidyzfzododgdm != null
         && this.bamdczidyzfzododgdm.method_5805()
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(this.bamdczidyzfzododgdm.method_5628()) == this.bamdczidyzfzododgdm;
   }

   private int speedLevel() {
      class_1293 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6112(class_1294.field_5904);
      return var1 == null ? 0 : Math.max(0, Math.min(254, var1.method_5578()) + 1);
   }

   private bfnwcihedjnezayknum.bkctflqpmnptkckehdv benumylyzzmtucdkghr(class_1309 var1, boolean var2) {
      class_243 var3 = bkhrarxwflnakigjrqi.boaaprbgylwfknkioeb(var1).method_1020(this.bxlmatrogqhhngijwkl.field_1724.method_73189());
      bfnwcihedjnezayknum.benumylyzzmtucdkghr var4 = this.blcwxquenviubulxmrm
         ? bfnwcihedjnezayknum.benumylyzzmtucdkghr.S_TAP
         : (
            this.bkkddltcraispeuafjt.bzasaihdbjxonxhsoky("W + S")
               ? bfnwcihedjnezayknum.benumylyzzmtucdkghr.W_S
               : (
                  this.bkkddltcraispeuafjt.bzasaihdbjxonxhsoky("Sprint Key")
                     ? bfnwcihedjnezayknum.benumylyzzmtucdkghr.SPRINT_KEY
                     : bfnwcihedjnezayknum.benumylyzzmtucdkghr.W_RELEASE
               )
         );
      bfnwcihedjnezayknum.bkctflqpmnptkckehdv var5 = bfnwcihedjnezayknum.bkctflqpmnptkckehdv(
         new com.bulletclient.client.util.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv(
            this.bqngyujgwoftnxmimqq,
            false,
            var2 && this.btxlcdmvfaoaqjdystg,
            Math.hypot(var3.field_1352, var3.field_1350),
            (this.bxlmatrogqhhngijwkl.field_1724.method_17681() + var1.method_17681()) * 0.5 + 0.15,
            this.bdtopyepjsqqkxksgxl,
            this.speedLevel()
         ),
         var4,
         (int)this.brlaxssoddkiynmffhq.bhjfvyxsgudcgswdbor(),
         this.bjqazjamdngdcttfkkf.bhjfvyxsgudcgswdbor(),
         this.bdzliuigddmgkhsrzkk.bmwcsftxhkayxvxszyk()
      );
      return var4 != bfnwcihedjnezayknum.benumylyzzmtucdkghr.SPRINT_KEY && var5.style() != var4
         ? new bfnwcihedjnezayknum.bkctflqpmnptkckehdv(var4, var5.holdInputs(), var5.reason())
         : var5;
   }

   private void bprnrggxkjavxdbroxw(class_1309 var1) {
      class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_73189();
      class_243 var3 = bkhrarxwflnakigjrqi.boaaprbgylwfknkioeb(var1);
      int var4 = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
      boolean var5 = this.brctpxuzguvdtjdhxkt == this.bxlmatrogqhhngijwkl.field_1724
         && this.bsnhdtuhraeanhpdyce == this.bxlmatrogqhhngijwkl.field_1687
         && this.brumppemovmkuoalecg == var1;
      if (!var5 || var4 != this.bqrakgkkriwbicxczxl) {
         this.btxlcdmvfaoaqjdystg = var5
            && var4 - this.bqrakgkkriwbicxczxl == 1
            && this.bysdzlgpdurqaqfrqmq != null
            && this.bzxdmfnrpkammxwmpzr != null
            && var2.method_1025(this.bysdzlgpdurqaqfrqmq) <= 16.0
            && var3.method_1025(this.bzxdmfnrpkammxwmpzr) <= 16.0;
         if (this.btxlcdmvfaoaqjdystg) {
            double var6 = Math.hypot(
               this.bzxdmfnrpkammxwmpzr.field_1352 - this.bysdzlgpdurqaqfrqmq.field_1352,
               this.bzxdmfnrpkammxwmpzr.field_1350 - this.bysdzlgpdurqaqfrqmq.field_1350
            );
            double var8 = Math.hypot(var3.field_1352 - var2.field_1352, var3.field_1350 - var2.field_1350);
            this.bdtopyepjsqqkxksgxl = var6 - var8;
            this.btxlcdmvfaoaqjdystg = Double.isFinite(this.bdtopyepjsqqkxksgxl);
         } else {
            this.bdtopyepjsqqkxksgxl = 0.0;
         }

         this.brctpxuzguvdtjdhxkt = this.bxlmatrogqhhngijwkl.field_1724;
         this.bsnhdtuhraeanhpdyce = this.bxlmatrogqhhngijwkl.field_1687;
         this.brumppemovmkuoalecg = var1;
         this.bysdzlgpdurqaqfrqmq = var2;
         this.bzxdmfnrpkammxwmpzr = var3;
         this.bqrakgkkriwbicxczxl = var4;
      }
   }

   private void bprimikpdgyukxhclsp() {
      this.bivsrpanyhrpfndqxkp.bobwzwehhhdsnmvhjhg();
      this.bpeubcmrugtxsvtokqy = null;
      this.bykstgfkhsbitohicqd = this.bjoszuypgdpkhvjipuw = this.bfwoxhloryculfxyovt = null;
      this.bamdczidyzfzododgdm = null;
      this.bqngyujgwoftnxmimqq = false;
      this.bhaseogulhauoiflokr = 0L;
   }

   private void btigowijeacvuhaixul() {
      this.brctpxuzguvdtjdhxkt = this.bsnhdtuhraeanhpdyce = null;
      this.brumppemovmkuoalecg = null;
      this.bysdzlgpdurqaqfrqmq = this.bzxdmfnrpkammxwmpzr = null;
      this.bqrakgkkriwbicxczxl = Integer.MIN_VALUE;
      this.btxlcdmvfaoaqjdystg = false;
      this.bdtopyepjsqqkxksgxl = 0.0;
   }

   private void bmbzxomxwfwinydvinp() {
      this.bprimikpdgyukxhclsp();
      this.btigowijeacvuhaixul();
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bmbzxomxwfwinydvinp();
      bjsedkchztnigjpcqxa();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bmbzxomxwfwinydvinp();
      bjsedkchztnigjpcqxa();
   }
}
