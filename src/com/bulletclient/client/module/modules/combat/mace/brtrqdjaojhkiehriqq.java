package com.bulletclient.client.module.modules.combat.mace;

import com.bulletclient.client.mixin.MinecraftAttackInvoker;
import com.bulletclient.client.module.modules.combat.bpzotoruksazpirqayu;
import com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bdqzlcmwkbbevfmrztw;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bnmlgijgupuufsboknr;
import com.bulletclient.client.util.bscbsoeskdkygfawxam;
import com.bulletclient.client.util.bsnlfwozbpxcxqkwyuu;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.byqbuwazhmkfvahakzg;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_746;

final class brtrqdjaojhkiehriqq
   implements bdqzlcmwkbbevfmrztw.bgwhwihbukxgcmfkmlw<com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn> {
   private final bgwhwihbukxgcmfkmlw biojjqrzcdkntrzkjil;
   private final class_310 bjrsgamxdmurkwdjahn = class_310.method_1551();
   private final bdqzlcmwkbbevfmrztw<com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn> bbmbkyqzpydsiaoecfb = new bdqzlcmwkbbevfmrztw<>(
      this
   );
   private Object btcpvlfmvikcxjxnlmf;
   private Object brctpxuzguvdtjdhxkt;
   private int bqrakgkkriwbicxczxl = Integer.MIN_VALUE;

   brtrqdjaojhkiehriqq(bgwhwihbukxgcmfkmlw var1) {
      this.biojjqrzcdkntrzkjil = var1;
   }

   void bqpvaovsqrawospqdup() {
      this.bswimxhexgayksklepk();
      this.bbmbkyqzpydsiaoecfb.bqpvaovsqrawospqdup();
      this.bbjyjuzkwiszoxiugdk();
   }

   private void bbjyjuzkwiszoxiugdk() {
      if (this.bgwurxvfycayhcshpjz()
         && this.bjrsgamxdmurkwdjahn.field_1765 instanceof class_3966 var1
         && var1.method_17782() instanceof class_1309 var2
         && this.bkctflqpmnptkckehdv(var2)
         && !(this.bdmvtagzavpyabgrtov(var2) > this.biojjqrzcdkntrzkjil.bwjxhtlgaikmdypbegd())) {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var5 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         if (var5 != null
            && com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.btaomodwytqnozbssan(var2).intent()
            && var5.bvvjsfohvxmiundfxqx(var2) == null) {
            this.biojjqrzcdkntrzkjil.blzwjbidsahzvdrmsfc("No usable axe preview: check hotbar filters, cooldown and shield-facing contact");
         }
      }
   }

   void bswimxhexgayksklepk() {
      if (!this.biojjqrzcdkntrzkjil.blnkycjhotsdbmeggss() || this.bjrsgamxdmurkwdjahn.field_1724 == null || this.bjrsgamxdmurkwdjahn.field_1687 == null) {
         this.bqpyzkhridrlumeqdca();
      } else if (this.btcpvlfmvikcxjxnlmf != this.bjrsgamxdmurkwdjahn.field_1687
         || this.brctpxuzguvdtjdhxkt != this.bjrsgamxdmurkwdjahn.field_1724
         || this.bqrakgkkriwbicxczxl != this.bjrsgamxdmurkwdjahn.field_1724.field_6012) {
         this.btcpvlfmvikcxjxnlmf = this.bjrsgamxdmurkwdjahn.field_1687;
         this.brctpxuzguvdtjdhxkt = this.bjrsgamxdmurkwdjahn.field_1724;
         this.bqrakgkkriwbicxczxl = this.bjrsgamxdmurkwdjahn.field_1724.field_6012;

         for (class_1309 var2 : this.bjrsgamxdmurkwdjahn
            .field_1687
            .method_8390(class_1309.class, this.bjrsgamxdmurkwdjahn.field_1724.method_5829().method_1014(48.0), this::bkctflqpmnptkckehdv)) {
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.btaomodwytqnozbssan(var2);
         }
      }
   }

   boolean bywvjucvltpkdozszhc() {
      return this.bgwurxvfycayhcshpjz();
   }

   boolean bzszyxyyfxuuqsfgisx() {
      return this.bbmbkyqzpydsiaoecfb.bwnbjzbnbnzzzsxcfrj().handled();
   }

   void bobwzwehhhdsnmvhjhg() {
      this.bbmbkyqzpydsiaoecfb.bobwzwehhhdsnmvhjhg();
   }

   void bqpyzkhridrlumeqdca() {
      this.btcpvlfmvikcxjxnlmf = this.brctpxuzguvdtjdhxkt = null;
      this.bqrakgkkriwbicxczxl = Integer.MIN_VALUE;
   }

   private boolean bgwurxvfycayhcshpjz() {
      return this.bszckwcugsbsuzhekpq(false);
   }

   boolean barmyywqevseuzkmjfd(class_1657 var1) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      return this.bszckwcugsbsuzhekpq(true) && this.bkctflqpmnptkckehdv(var1) && var2 != null && var2.bkctflqpmnptkckehdv(this.biojjqrzcdkntrzkjil, var1);
   }

   private boolean bszckwcugsbsuzhekpq(boolean var1) {
      bzkstwxwvmfnbzwwxya var2 = bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
      return this.biojjqrzcdkntrzkjil.blnkycjhotsdbmeggss()
         && this.bjrsgamxdmurkwdjahn.field_1724 != null
         && this.bjrsgamxdmurkwdjahn.field_1687 != null
         && this.bjrsgamxdmurkwdjahn.field_1761 != null
         && this.bjrsgamxdmurkwdjahn.method_1562() != null
         && this.bjrsgamxdmurkwdjahn.method_1562().method_48296() != null
         && this.bjrsgamxdmurkwdjahn.field_1755 == null
         && !this.bjrsgamxdmurkwdjahn.method_1493()
         && this.bjrsgamxdmurkwdjahn.method_1569()
         && this.bjrsgamxdmurkwdjahn.method_1560() == this.bjrsgamxdmurkwdjahn.field_1724
         && this.bjrsgamxdmurkwdjahn.field_1724.method_5805()
         && !this.bjrsgamxdmurkwdjahn.field_1724.method_7325()
         && !this.bjrsgamxdmurkwdjahn.field_1724.method_5765()
         && !this.bjrsgamxdmurkwdjahn.field_1724.method_5681()
         && (var1 || !this.bjrsgamxdmurkwdjahn.field_1724.method_6115())
         && this.bjrsgamxdmurkwdjahn.field_1724.field_7512 == this.bjrsgamxdmurkwdjahn.field_1724.field_7498
         && (var2 == null || !var2.blnkycjhotsdbmeggss());
   }

   @Override
   public bdqzlcmwkbbevfmrztw.bfxqezogxjgsojjjzvw context() {
      return !this.bgwurxvfycayhcshpjz()
         ? null
         : new bdqzlcmwkbbevfmrztw.bfxqezogxjgsojjjzvw(
            this.bjrsgamxdmurkwdjahn.field_1724,
            this.bjrsgamxdmurkwdjahn.field_1687,
            this.bjrsgamxdmurkwdjahn.method_1562().method_48296(),
            this.bjrsgamxdmurkwdjahn.field_1724.field_6012,
            this.bjrsgamxdmurkwdjahn.field_1724.method_31548().method_67532(),
            this.biojjqrzcdkntrzkjil.bbixakrnafnymyfwsat()
         );
   }

   @Override
   public boolean busy() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      return var1 == null || var1.btjsmlzrohbeodfjfxb();
   }

   @Override
   public boolean bhzdkiqbdfipmovvqhd() {
      return !bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         || bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bjrsgamxdmurkwdjahn.field_1724, this.bjrsgamxdmurkwdjahn.field_1687, this.bjrsgamxdmurkwdjahn.field_1724.field_6012
         );
   }

   @Override
   public Iterable<bdqzlcmwkbbevfmrztw.benumylyzzmtucdkghr<com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn>> bwkycvbafsjsfltnjea() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      if (var1 != null && this.bgwurxvfycayhcshpjz()) {
         ArrayList var2 = new ArrayList();
         bpzotoruksazpirqayu var3 = bpzotoruksazpirqayu.bnxrmoqujmckcqrgirl();
         class_1297 var4 = var3 == null ? null : var3.beqrbmiqlnonhochjrt();
         if (var4 != null) {
            if (var4 instanceof class_1309 var9
               && (
                  this.biojjqrzcdkntrzkjil.bkwmerqirijgrmxzqen()
                     || this.bjrsgamxdmurkwdjahn.field_1765 instanceof class_3966 var11 && var11.method_17782() == var9
               )) {
               this.bkctflqpmnptkckehdv(var1, var9, var2);
            }

            return var2;
         } else {
            if (!this.biojjqrzcdkntrzkjil.bkwmerqirijgrmxzqen()) {
               if (this.bjrsgamxdmurkwdjahn.field_1765 instanceof class_3966 var5 && var5.method_17782() instanceof class_1309 var6) {
                  this.bkctflqpmnptkckehdv(var1, var6, var2);
               }
            } else {
               for (class_1309 var10 : this.bjrsgamxdmurkwdjahn
                  .field_1687
                  .method_8390(
                     class_1309.class,
                     this.bjrsgamxdmurkwdjahn.field_1724.method_5829().method_1014(this.biojjqrzcdkntrzkjil.bwjxhtlgaikmdypbegd() + 1.0),
                     this::bkctflqpmnptkckehdv
                  )) {
                  this.bkctflqpmnptkckehdv(var1, var10, var2);
               }
            }

            return var2;
         }
      } else {
         return List.of();
      }
   }

   private void bkctflqpmnptkckehdv(
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1,
      class_1309 var2,
      List<bdqzlcmwkbbevfmrztw.benumylyzzmtucdkghr<com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn>> var3
   ) {
      if (this.bkctflqpmnptkckehdv(var2)) {
         double var4 = this.bdmvtagzavpyabgrtov(var2);
         if (!(var4 > this.biojjqrzcdkntrzkjil.bwjxhtlgaikmdypbegd())) {
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var6 = var1.bvvjsfohvxmiundfxqx(var2);
            if (var6 != null) {
               var3.add(
                  new bdqzlcmwkbbevfmrztw.benumylyzzmtucdkghr<>(
                     var6, var2, com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.btaomodwytqnozbssan(var2).useTicks(), var4
                  )
               );
            }
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(class_1309 var1) {
      return var1 != this.bjrsgamxdmurkwdjahn.field_1724
         && var1.method_5805()
         && !var1.method_31481()
         && !var1.method_7325()
         && var1.method_5863()
         && (!this.biojjqrzcdkntrzkjil.bmxytgchcxksfotxlzq() || var1 instanceof class_1657)
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1);
   }

   double bdmvtagzavpyabgrtov(class_1309 var1) {
      class_243 var2 = this.bjrsgamxdmurkwdjahn.field_1724.method_33571();
      class_238 var3 = var1.method_5829();
      double var4 = Math.max(0.0, Math.max(var3.field_1323 - var2.field_1352, var2.field_1352 - var3.field_1320));
      double var6 = Math.max(0.0, Math.max(var3.field_1322 - var2.field_1351, var2.field_1351 - var3.field_1325));
      double var8 = Math.max(0.0, Math.max(var3.field_1321 - var2.field_1350, var2.field_1350 - var3.field_1324));
      return Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
   }

   @Override
   public boolean bkctflqpmnptkckehdv(
      bdqzlcmwkbbevfmrztw.benumylyzzmtucdkghr<com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn> var1
   ) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      return var2 != null
         && var1.target() instanceof class_1309 var4
         && this.bkctflqpmnptkckehdv(var4)
         && (this.biojjqrzcdkntrzkjil.bkwmerqirijgrmxzqen() || this.bjrsgamxdmurkwdjahn.field_1765 instanceof class_3966 var3 && var3.method_17782() == var4)
         && this.bdmvtagzavpyabgrtov(var4) <= this.biojjqrzcdkntrzkjil.bwjxhtlgaikmdypbegd()
         && var2.bkctflqpmnptkckehdv((com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn)var1.plan())
         && var2.bvvjsfohvxmiundfxqx(var4) != null;
   }

   @Override
   public boolean btaomodwytqnozbssan(Object var1) {
      return var1 instanceof class_1309 var2
         && !var2.method_31481()
         && var2.method_5805()
         && com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.btaomodwytqnozbssan(var2).intent();
   }

   @Override
   public int bowcxqfcmiqxuqqpbbc(Object var1) {
      return var1 instanceof class_1309 var2 ? com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.btaomodwytqnozbssan(var2).useTicks() : -1;
   }

   public boolean brtrqdjaojhkiehriqq(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      return var2 != null && var2.bkctflqpmnptkckehdv(var1, this.biojjqrzcdkntrzkjil.bkwmerqirijgrmxzqen());
   }

   public boolean bqvfnbleutdmpguxhqn(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      boolean var3 = var2 != null && var2.benumylyzzmtucdkghr(var1, this.biojjqrzcdkntrzkjil.bkwmerqirijgrmxzqen());
      if (!var3 && var2 != null) {
         if (this.biojjqrzcdkntrzkjil.bkwmerqirijgrmxzqen() && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != this.biojjqrzcdkntrzkjil) {
            this.biojjqrzcdkntrzkjil.blzwjbidsahzvdrmsfc("Waiting for ShieldBreak aim ownership");
         } else if (this.biojjqrzcdkntrzkjil.bkwmerqirijgrmxzqen()
            && !bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
               bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs(),
               this.bjrsgamxdmurkwdjahn.method_1562().method_48296(),
               this.bjrsgamxdmurkwdjahn.field_1724,
               this.bjrsgamxdmurkwdjahn.field_1687,
               this.bjrsgamxdmurkwdjahn.field_1724.method_23317(),
               this.bjrsgamxdmurkwdjahn.field_1724.method_23318(),
               this.bjrsgamxdmurkwdjahn.field_1724.method_23321(),
               this.bjrsgamxdmurkwdjahn.field_1724.method_5751()
            )) {
            this.biojjqrzcdkntrzkjil.blzwjbidsahzvdrmsfc("Waiting for the native movement pose before the axe hit");
         } else {
            this.biojjqrzcdkntrzkjil.blzwjbidsahzvdrmsfc("Waiting for native axe contact, weapon charge or shield readiness");
         }
      }

      return var3;
   }

   public int bvgzgwrclrwtmyyzdmz(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      return var2 != null ? var2.benumylyzzmtucdkghr(var1) : this.biojjqrzcdkntrzkjil.brejshsjzbwxgakxwpo();
   }

   @Override
   public void bibsxvlzlgtktscjvou() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      if (var1 != null) {
         var1.bklevxlrjkclxvbiyso();
      }
   }

   @Override
   public int bohdomgrrhbewwdxxci() {
      return this.biojjqrzcdkntrzkjil.brejshsjzbwxgakxwpo();
   }

   public bscbsoeskdkygfawxam.bkctflqpmnptkckehdv bssjifcbliuubueddkh(
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1
   ) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      if (var2 != null && this.bgwurxvfycayhcshpjz()) {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bgwhwihbukxgcmfkmlw var3 = var2.bvvjsfohvxmiundfxqx(
            var1, this.biojjqrzcdkntrzkjil.bkwmerqirijgrmxzqen()
         );
         if (var3.outcome() != bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.PREPARED) {
            return var3.outcome();
         } else {
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var4 = (com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq)Objects.requireNonNull(
               var3.dispatch()
            );
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var5 = var4;

            label357: {
               bscbsoeskdkygfawxam.bkctflqpmnptkckehdv var19;
               label358: {
                  bscbsoeskdkygfawxam.bkctflqpmnptkckehdv var17;
                  label359: {
                     bscbsoeskdkygfawxam.bkctflqpmnptkckehdv var6;
                     try {
                        if (this.bgwurxvfycayhcshpjz()
                           && this.bjrsgamxdmurkwdjahn.field_1724 == var1.player()
                           && this.bjrsgamxdmurkwdjahn.field_1687 == var1.level()) {
                           class_746 var31 = var1.player();
                           class_638 var7 = var1.level();
                           class_2535 var8 = this.bjrsgamxdmurkwdjahn.method_1562().method_48296();
                           class_239 var9 = this.bjrsgamxdmurkwdjahn.field_1765;
                           class_1297 var10 = this.bjrsgamxdmurkwdjahn.field_1692;
                           float var11 = var31.method_36454();
                           float var12 = var31.method_36455();
                           float var13 = var31.method_5791();
                           class_239 var14 = null;
                           boolean var15 = false;

                           try {
                              bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var16 = var4.pose();
                              if (this.bgwurxvfycayhcshpjz()
                                 && this.bjrsgamxdmurkwdjahn.field_1724 == var31
                                 && this.bjrsgamxdmurkwdjahn.field_1687 == var7
                                 && var4.biifrrjunnyqhwwxhrp()
                                 && (!var4.bjpfiygqpbibfgnfubw() || var16 != null)
                                 && !this.bhzdkiqbdfipmovvqhd()
                                 && var31.method_31548().method_67532() == var1.bujdxdzcbjmbjqnopdv()
                                 && class_1799.method_31577(var31.method_6047(), var1.bborzzlpddnfyziubvo())) {
                                 if (var4.bjpfiygqpbibfgnfubw()) {
                                    var15 = true;
                                    var31.method_36456(var16.yaw());
                                    var31.method_36457(var16.pitch());
                                    var31.method_5847(var16.yaw());
                                 }

                                 class_239 var32 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var31, var31.method_6047())
                                    .method_76733(var31, 1.0F, var0 -> !var0.method_7325() && var0.method_5863());
                                 if (var32 instanceof class_3966 var18 && var18.method_17782() == var1.target()) {
                                    var14 = var32;
                                    this.bjrsgamxdmurkwdjahn.field_1765 = var32;
                                    this.bjrsgamxdmurkwdjahn.field_1692 = var1.target();
                                    ((MinecraftAttackInvoker)this.bjrsgamxdmurkwdjahn).bullet$invokeStartAttack();
                                    break label357;
                                 }

                                 var19 = bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.ABORTED;
                                 break label358;
                              }

                              var17 = bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.ABORTED;
                              break label359;
                           } finally {
                              byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var23 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
                              boolean var24 = this.bjrsgamxdmurkwdjahn.field_1724 == var31
                                 && this.bjrsgamxdmurkwdjahn.field_1687 == var7
                                 && this.bjrsgamxdmurkwdjahn.method_1562() != null
                                 && this.bjrsgamxdmurkwdjahn.method_1562().method_48296() == var8
                                 && var23 != null
                                 && var4.bzyxxmdhdcaamzvolqn() != null
                                 && var23.epoch() == var4.bzyxxmdhdcaamzvolqn().epoch();
                              if (var24) {
                                 this.bjrsgamxdmurkwdjahn.field_1765 = var9;
                                 this.bjrsgamxdmurkwdjahn.field_1692 = var10;
                              } else {
                                 if (var14 != null && this.bjrsgamxdmurkwdjahn.field_1765 == var14) {
                                    this.bjrsgamxdmurkwdjahn.field_1765 = null;
                                 }

                                 if (this.bjrsgamxdmurkwdjahn.field_1692 == var1.target()) {
                                    this.bjrsgamxdmurkwdjahn.field_1692 = null;
                                 }
                              }

                              if (var15) {
                                 var31.method_36456(var11);
                                 var31.method_36457(var12);
                                 var31.method_5847(var13);
                              }
                           }
                        }

                        var6 = bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.ABORTED;
                     } catch (Throwable var30) {
                        if (var4 != null) {
                           try {
                              var5.close();
                           } catch (Throwable var28) {
                              var30.addSuppressed(var28);
                           }
                        }

                        throw var30;
                     }

                     if (var4 != null) {
                        var4.close();
                     }

                     return var6;
                  }

                  if (var4 != null) {
                     var4.close();
                  }

                  return var17;
               }

               if (var4 != null) {
                  var4.close();
               }

               return var19;
            }

            if (var4 != null) {
               var4.close();
            }

            return var4.outcome();
         }
      } else {
         return bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.ABORTED;
      }
   }
}
