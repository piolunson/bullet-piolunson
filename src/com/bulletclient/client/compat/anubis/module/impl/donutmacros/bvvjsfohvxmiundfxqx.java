package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_418;
import net.minecraft.class_746;
import net.minecraft.class_7923;

@Environment(EnvType.CLIENT)
final class bvvjsfohvxmiundfxqx {
   private static final int bkdxymtukwmadcugxhg = 36;
   private static final int bzolbsywmzgaajpixvz = 45;
   private static final int bwsrtfwoupxrakocijp = 51;
   private static final int byujcccqxqocacdifvs = 15;
   private static final int bhnyobjszccctklbxfm = 4;
   private static final int balwrixlgbbrjfkglna = 50;
   private static final int brlqdiqbzxptcpxnwgb = 15;
   private static final long bhjfvyxsgudcgswdbor = 10000L;
   private static final long bgchnprwtirmjdwzuhn = 4000L;
   private static final long bmwcsftxhkayxvxszyk = 15000L;
   final com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv bpvqghyyqcbnbqxnzhb;
   final btktsyzjpevueiiqpxe bdbvqfgrrnlykvtdejv;
   final bvgzgwrclrwtmyyzdmz bceshbgawqaxmizvrdy;
   final com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv bftnhtyrririhlmzfns;
   private final String bvgkcivcsphmfabycgo;
   private final String bltbyttwngqgzxowjpf;
   private volatile long bytteyvhngibwugnnoe;
   private volatile long bkrdhceilmpkebderhj;
   private volatile long bvfdkggjqddsjbfwtoe;
   private volatile long bslpuyiphvidqjaiefw;

   bvvjsfohvxmiundfxqx(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var1,
      btktsyzjpevueiiqpxe var2,
      com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var3,
      String var4
   ) {
      this.bpvqghyyqcbnbqxnzhb = var1;
      this.bdbvqfgrrnlykvtdejv = var2;
      this.bceshbgawqaxmizvrdy = new bvgzgwrclrwtmyyzdmz(var2);
      this.bftnhtyrririhlmzfns = var3;
      this.bvgkcivcsphmfabycgo = var4;
      this.bltbyttwngqgzxowjpf = bduerghvnfxovuowvek.bszckwcugsbsuzhekpq(var4);
   }

   void benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var1) {
      com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this.bpvqghyyqcbnbqxnzhb, var1);
   }

   boolean bcejmfqorgdenoemocy() {
      return this.bdbvqfgrrnlykvtdejv
         .<Boolean>bkctflqpmnptkckehdv(
            () -> bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1724 != null && bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().method_1562() != null
         );
   }

   void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var1) {
      if (var1.blxcrugrrztbyaqkyqh) {
         var1.bsbkrnouqymfxuvyujk = var1.bzwvwvvyszofqthnihh.minPrice();
      } else {
         if (var1.bsbkrnouqymfxuvyujk <= 0L || System.currentTimeMillis() - var1.bxlyeezbsydcuukqdck >= this.bftnhtyrririhlmzfns.priceCheckMs()) {
            this.benumylyzzmtucdkghr(var1);
         }
      }
   }

   private void benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var1) {
      bxncoqjatpdqxpxgouc var2 = var1.bzwvwvvyszofqthnihh;
      double[] var3 = this.bfxqezogxjgsojjjzvw(var1);
      var1.bxlyeezbsydcuukqdck = System.currentTimeMillis();
      boolean var4 = var3[0] > 0.0;
      boolean var5 = var3[1] > 0.0;
      double var6 = var3[2];
      long var8 = this.bftnhtyrririhlmzfns.undercut();
      String var10 = var2.displayName();
      if (var6 > 0.0) {
         long var11 = Math.round(var6);
         long var13 = Math.max(var11 - var8, var2.minPrice());
         if (var1.bsbkrnouqymfxuvyujk > 0L && var11 < var1.bsbkrnouqymfxuvyujk) {
            long var17 = var1.bsbkrnouqymfxuvyujk - var11;
            double var15 = var8 > 0L ? var8 * this.bftnhtyrririhlmzfns.ignoreDrops() : var1.bsbkrnouqymfxuvyujk / 2.0;
            if (var17 > var15) {
               this.benumylyzzmtucdkghr(
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                     .brtrqdjaojhkiehriqq(var10)
                     .bgwhwihbukxgcmfkmlw(": ")
                     .bssjifcbliuubueddkh("ignoring a deep undercut")
                     .bgwhwihbukxgcmfkmlw(" to $")
                     .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var11))
                     .bgwhwihbukxgcmfkmlw(" (drop $")
                     .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var17))
                     .bgwhwihbukxgcmfkmlw(").")
               );
            } else if (var13 < var1.bsbkrnouqymfxuvyujk) {
               this.benumylyzzmtucdkghr(
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                     .brtrqdjaojhkiehriqq(var10)
                     .bgwhwihbukxgcmfkmlw(": ")
                     .bssjifcbliuubueddkh("undercut")
                     .bgwhwihbukxgcmfkmlw(" to $")
                     .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var11))
                     .bgwhwihbukxgcmfkmlw(", relisting at $")
                     .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var13))
                     .bgwhwihbukxgcmfkmlw(".")
               );
               this.bkctflqpmnptkckehdv(var1, var13);
            }
         } else if (var1.bsbkrnouqymfxuvyujk > 0L
            && var13 > var1.bsbkrnouqymfxuvyujk + var8 * this.bftnhtyrririhlmzfns.relistGap()
            && var1.bagcqakzyzyuhkdqlkv > 0) {
            this.benumylyzzmtucdkghr(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .brtrqdjaojhkiehriqq(var10)
                  .bgwhwihbukxgcmfkmlw(": price went up to $")
                  .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var11))
                  .bgwhwihbukxgcmfkmlw(", relisting at $")
                  .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var13))
                  .bgwhwihbukxgcmfkmlw(".")
            );
            this.bkctflqpmnptkckehdv(var1, var13);
         } else {
            if (var1.bsbkrnouqymfxuvyujk <= 0L) {
               this.benumylyzzmtucdkghr(
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                     .brtrqdjaojhkiehriqq(var10)
                     .bgwhwihbukxgcmfkmlw(": cheapest is $")
                     .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var11))
                     .bgwhwihbukxgcmfkmlw(", selling at $")
                     .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var13))
                     .bgwhwihbukxgcmfkmlw(" each.")
               );
            }

            var1.bsbkrnouqymfxuvyujk = var13;
         }
      } else if (var1.bsbkrnouqymfxuvyujk <= 0L && var4 && !var5) {
         var1.bsbkrnouqymfxuvyujk = var2.minPrice() * 2L;
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .brtrqdjaojhkiehriqq(var10)
               .bgwhwihbukxgcmfkmlw(": no other listings, selling at $")
               .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var1.bsbkrnouqymfxuvyujk))
               .bgwhwihbukxgcmfkmlw(" each.")
         );
      } else if (var1.bsbkrnouqymfxuvyujk <= 0L) {
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .brtrqdjaojhkiehriqq(var10)
               .bgwhwihbukxgcmfkmlw(": ")
               .bssjifcbliuubueddkh("could not read AH prices")
               .bgwhwihbukxgcmfkmlw(", waiting.")
         );
      }
   }

   private double[] bfxqezogxjgsojjjzvw(com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var1) {
      bxncoqjatpdqxpxgouc var2 = var1.bzwvwvvyszofqthnihh;
      this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
      this.bdbvqfgrrnlykvtdejv.bupjcdexpmkvgzzrtxp(200L);
      this.bceshbgawqaxmizvrdy.brjmflnnuwtobramjjj("ah " + var2.search());
      boolean var3 = this.bdbvqfgrrnlykvtdejv.bkctflqpmnptkckehdv(() -> this.bvndcteukjafoabmecx() && this.bsmeqzoihnuefmyjogr(), 10000L);
      if (!var3) {
         this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
         return new double[]{0.0, 0.0, -1.0};
      } else {
         this.bdbvqfgrrnlykvtdejv.bupjcdexpmkvgzzrtxp(600L);
         if (!this.bdbvqfgrrnlykvtdejv.<Boolean>bkctflqpmnptkckehdv(this::bvndcteukjafoabmecx)) {
            this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
            return new double[]{0.0, 0.0, -1.0};
         } else {
            double[] var4 = this.bdbvqfgrrnlykvtdejv
               .bkctflqpmnptkckehdv(
                  () -> {
                     List var3x = bvgzgwrclrwtmyyzdmz.bmthgmwfgwnulgfkqus();
                     boolean var4x = false;
                     double var5 = -1.0;

                     for (int var7 = 0; var7 < var3x.size() && var7 < 45; var7++) {
                        class_1799 var10 = (class_1799)var3x.get(var7);
                        if (var2.matches(var10)) {
                           var4x = true;
                           double var11 = bduerghvnfxovuowvek.bssjifcbliuubueddkh(var10);
                           double var8;
                           if (!(var11 <= 0.0)
                              && !this.bkctflqpmnptkckehdv(var1, var10, var8 = var11 / Math.max(1, var10.method_7947()))
                              && (var5 < 0.0 || var8 < var5)) {
                              var5 = var8;
                           }
                        }
                     }

                     return new double[]{1.0, var4x ? 1.0 : 0.0, var5};
                  }
               );
            this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
            this.bdbvqfgrrnlykvtdejv.bupjcdexpmkvgzzrtxp(200L);
            return var4;
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var1, class_1799 var2, double var3
   ) {
      for (String var6 : bduerghvnfxovuowvek.bvgzgwrclrwtmyyzdmz(var2)) {
         if (!this.bltbyttwngqgzxowjpf.isEmpty() && bduerghvnfxovuowvek.bszckwcugsbsuzhekpq(var6).contains(this.bltbyttwngqgzxowjpf)) {
            return true;
         }
      }

      return var1.bagcqakzyzyuhkdqlkv > 0 && var1.bsbkrnouqymfxuvyujk > 0L && Math.abs(var3 - var1.bsbkrnouqymfxuvyujk) < 1.0;
   }

   private boolean bsmeqzoihnuefmyjogr() {
      List var1 = bvgzgwrclrwtmyyzdmz.bmthgmwfgwnulgfkqus();
      if (var1.size() > 49 && !((class_1799)var1.get(49)).method_7960()) {
         return true;
      } else {
         for (int var2 = 0; var2 <= 10 && var2 < var1.size(); var2++) {
            if (!((class_1799)var1.get(var2)).method_7960()) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean bvndcteukjafoabmecx() {
      if (!bvgzgwrclrwtmyyzdmz.bixuykhuwvjsdcaxaeb()) {
         return false;
      } else {
         String var1 = bduerghvnfxovuowvek.bfxqezogxjgsojjjzvw(bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1755.method_25440());
         if (var1.contains("order")) {
            return false;
         } else {
            return !var1.contains("auction") && !var1.contains("market") && !var1.equals("ah") && !var1.contains(" ah ")
               ? bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz.barmyywqevseuzkmjfd(51))
               : true;
         }
      }
   }

   private boolean budzcmqzxpmvwvnqgqv() {
      if (!bvgzgwrclrwtmyyzdmz.bixuykhuwvjsdcaxaeb()) {
         return false;
      } else {
         return bduerghvnfxovuowvek.bfxqezogxjgsojjjzvw(bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1755.method_25440()).contains("order")
            ? false
            : bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz.barmyywqevseuzkmjfd(51));
      }
   }

   private static boolean bkctflqpmnptkckehdv(class_1799 var0) {
      if (var0.method_7960()) {
         return false;
      } else {
         String var1 = class_7923.field_41178.method_10221(var0.method_7909()).method_12832();
         return var1.equals("chest") || var1.equals("trapped_chest");
      }
   }

   private boolean buugagngkenshvqmngx() {
      this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
      this.bdbvqfgrrnlykvtdejv.bupjcdexpmkvgzzrtxp(200L);
      this.bceshbgawqaxmizvrdy.brjmflnnuwtobramjjj("ah " + this.bvgkcivcsphmfabycgo);
      if (!this.bdbvqfgrrnlykvtdejv.bkctflqpmnptkckehdv(this::budzcmqzxpmvwvnqgqv, 10000L)) {
         return false;
      } else {
         for (int var1 = 0; var1 < 2; var1++) {
            String var2 = this.bceshbgawqaxmizvrdy.fingerprint();
            this.bceshbgawqaxmizvrdy.bgqurtxjxahwllrsdlj(51);
            if (this.bceshbgawqaxmizvrdy.bvvjsfohvxmiundfxqx(var2, 4000L)) {
               this.bdbvqfgrrnlykvtdejv.bupjcdexpmkvgzzrtxp(200L);
               return this.bdbvqfgrrnlykvtdejv.<Boolean>bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz::bixuykhuwvjsdcaxaeb);
            }
         }

         return false;
      }
   }

   boolean bfxqezogxjgsojjjzvw(List<com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx> var1) {
      if (!this.buugagngkenshvqmngx()) {
         this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
         return false;
      } else {
         int[] var2 = this.bdbvqfgrrnlykvtdejv
            .bkctflqpmnptkckehdv(
               () -> {
                  int[] var1x = new int[var1.size()];

                  for (class_1799 var3x : bvgzgwrclrwtmyyzdmz.bmthgmwfgwnulgfkqus()) {
                     for (int var4x = 0; var4x < var1.size(); var4x++) {
                        if (((com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx)var1.get(var4x))
                           .bzwvwvvyszofqthnihh
                           .matches(var3x)) {
                           var1x[var4x]++;
                           break;
                        }
                     }
                  }

                  return var1x;
               }
            );
         this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
         this.bdbvqfgrrnlykvtdejv.bupjcdexpmkvgzzrtxp(200L);

         for (int var3 = 0; var3 < var1.size(); var3++) {
            com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var4 = (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx)var1.get(
               var3
            );
            int var5 = var4.bagcqakzyzyuhkdqlkv - var2[var3];
            if (var5 > 0 && var4.bldjdlxieogqyxwrpra.getAndSet(0) == 0) {
               var4.bisctjrvekexcwnromw.addAndGet(var5);
               var4.bucehmglgsczgfdltwa.addAndGet(var5 * Math.max(0L, var4.bsbkrnouqymfxuvyujk) * this.bftnhtyrririhlmzfns.perListing());
               this.benumylyzzmtucdkghr(
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                     .bvgzgwrclrwtmyyzdmz("Sold " + var5 + "x")
                     .bgwhwihbukxgcmfkmlw(" ")
                     .brtrqdjaojhkiehriqq(var4.bzwvwvvyszofqthnihh.displayName())
                     .bgwhwihbukxgcmfkmlw(" (total ")
                     .bgwhwihbukxgcmfkmlw(var4.bisctjrvekexcwnromw.get())
                     .bgwhwihbukxgcmfkmlw(").")
               );
            }

            var4.bldjdlxieogqyxwrpra.set(0);
            var4.bagcqakzyzyuhkdqlkv = var2[var3];
         }

         return true;
      }
   }

   private int bvvjsfohvxmiundfxqx(com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var1) {
      if (!this.buugagngkenshvqmngx()) {
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Could not open Your Items.")
         );
         this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
         return 0;
      } else {
         int var2 = this.bkctflqpmnptkckehdv(var1.bzwvwvvyszofqthnihh, 50);
         if (var2 > 0) {
            this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
            this.bdbvqfgrrnlykvtdejv.bupjcdexpmkvgzzrtxp(500L);
            if (this.buugagngkenshvqmngx()) {
               var2 += this.bkctflqpmnptkckehdv(var1.bzwvwvvyszofqthnihh, 15);
            }
         }

         this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
         this.bdbvqfgrrnlykvtdejv.bupjcdexpmkvgzzrtxp(200L);
         if (var2 > 0) {
            this.benumylyzzmtucdkghr(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bgwhwihbukxgcmfkmlw("Took back ")
                  .bgwhwihbukxgcmfkmlw(var2)
                  .bgwhwihbukxgcmfkmlw(var2 == 1 ? " listing of " : " listings of ")
                  .brtrqdjaojhkiehriqq(var1.bzwvwvvyszofqthnihh.displayName())
                  .bgwhwihbukxgcmfkmlw(".")
            );
         }

         return var2;
      }
   }

   private int bkctflqpmnptkckehdv(bxncoqjatpdqxpxgouc var1, int var2) {
      int var4 = 0;
      HashSet var5 = new HashSet();

      int var3;
      while (
         var4 < var2
            && this.bdbvqfgrrnlykvtdejv.<Boolean>bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz::bixuykhuwvjsdcaxaeb)
            && (var3 = this.bdbvqfgrrnlykvtdejv.<Integer>bkctflqpmnptkckehdv(() -> {
               List var2x = bvgzgwrclrwtmyyzdmz.bmthgmwfgwnulgfkqus();

               for (int var3x = 0; var3x < var2x.size(); var3x++) {
                  if (!var5.contains(var3x) && var1.matches((class_1799)var2x.get(var3x))) {
                     return var3x;
                  }
               }

               return -1;
            })) >= 0
      ) {
         long var6 = System.currentTimeMillis();
         this.bceshbgawqaxmizvrdy.bkctflqpmnptkckehdv(var3, 0, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP);
         this.bdbvqfgrrnlykvtdejv.btaomodwytqnozbssan(3);
         if (this.bkrdhceilmpkebderhj >= var6) {
            var5.add(var3);
         } else {
            var4++;
         }
      }

      return var4;
   }

   private void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var1, long var2) {
      this.bfxqezogxjgsojjjzvw(List.of(var1));
      var1.bsbkrnouqymfxuvyujk = var2;
      this.bvvjsfohvxmiundfxqx(var1);
      var1.bagcqakzyzyuhkdqlkv = 0;
   }

   int bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var1, int var2, int[] var3) {
      if (var2 <= 0) {
         return 0;
      } else {
         this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
         this.bceshbgawqaxmizvrdy.busbuyzahblgicbusjp();
         int var4 = this.bdbvqfgrrnlykvtdejv.<Integer>bkctflqpmnptkckehdv(() -> bvgzgwrclrwtmyyzdmz.player().method_31548().method_67532());
         int var5 = 0;
         int var6 = 0;

         try {
            for (int var7 = 0; var7 < var2; var7++) {
               this.bngkmnybykltjerwmep();
               int var8 = this.bkctflqpmnptkckehdv(var1.bzwvwvvyszofqthnihh);
               if (var8 < 0) {
                  this.benumylyzzmtucdkghr(
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bssjifcbliuubueddkh("Could not prepare a hotbar slot")
                        .bgwhwihbukxgcmfkmlw(" (inventory full?).")
                  );
                  break;
               }

               com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr var9 = this.bkctflqpmnptkckehdv(var1, var8);
               if (var9 == com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr.FULL) {
                  var3[0] = Math.max(var3[0], this.bftnhtyrririhlmzfns.maxListings());
                  this.benumylyzzmtucdkghr(
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bssjifcbliuubueddkh("The AH says you have too many listings.")
                  );
                  break;
               }

               if (var9 == com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr.FAILED) {
                  if (++var6 >= 2) {
                     break;
                  }
               } else {
                  var5++;
                  var1.bagcqakzyzyuhkdqlkv++;
                  var3[0]++;
                  var1.bafluthstrmsbqamxgj.incrementAndGet();
                  if (this.bftnhtyrririhlmzfns.listingDelayMs() > 0L && var7 < var2 - 1) {
                     this.bdbvqfgrrnlykvtdejv.bupjcdexpmkvgzzrtxp(this.bftnhtyrririhlmzfns.listingDelayMs());
                  }
               }
            }
         } finally {
            this.bdbvqfgrrnlykvtdejv.bvvjsfohvxmiundfxqx(() -> {
               class_746 var2x = bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1724;
               if (var2x != null) {
                  com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bfxqezogxjgsojjjzvw(this.bdbvqfgrrnlykvtdejv.bjqyaidicnmfcmgbrib(), var4);
               }
            });
         }

         if (var5 > 0) {
            this.benumylyzzmtucdkghr(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bgwhwihbukxgcmfkmlw("Listed ")
                  .bgwhwihbukxgcmfkmlw(var5 + "x")
                  .bgwhwihbukxgcmfkmlw(" ")
                  .brtrqdjaojhkiehriqq(var1.bzwvwvvyszofqthnihh.displayName())
                  .bgwhwihbukxgcmfkmlw(" at $")
                  .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var1.bsbkrnouqymfxuvyujk * this.bftnhtyrririhlmzfns.perListing()))
                  .bgwhwihbukxgcmfkmlw(" (in AH: ")
                  .bgwhwihbukxgcmfkmlw(var3[0])
                  .bgwhwihbukxgcmfkmlw(").")
            );
         }

         return var5;
      }
   }

   private com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var1, int var2
   ) {
      bxncoqjatpdqxpxgouc var3 = var1.bzwvwvvyszofqthnihh;
      this.bdbvqfgrrnlykvtdejv
         .bvvjsfohvxmiundfxqx(
            () -> com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bfxqezogxjgsojjjzvw(this.bdbvqfgrrnlykvtdejv.bjqyaidicnmfcmgbrib(), var2)
         );
      this.bdbvqfgrrnlykvtdejv.btaomodwytqnozbssan(2);
      int var4 = this.bdbvqfgrrnlykvtdejv.<Integer>bkctflqpmnptkckehdv(() -> bvgzgwrclrwtmyyzdmz.player().method_31548().method_5438(var2).method_7947());
      long var5 = System.currentTimeMillis();
      this.bceshbgawqaxmizvrdy
         .brjmflnnuwtobramjjj("ah sell " + bduerghvnfxovuowvek.bobwzwehhhdsnmvhjhg(var1.bsbkrnouqymfxuvyujk * this.bftnhtyrririhlmzfns.perListing()));
      long var7 = var5 + 15000L;
      boolean[] var9 = new boolean[]{false};
      Object[] var10 = new Object[]{null};
      int[] var11 = new int[]{-1};

      while (System.currentTimeMillis() < var7) {
         if (this.bytteyvhngibwugnnoe >= var5) {
            this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
            return com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr.FULL;
         }

         if (this.bvfdkggjqddsjbfwtoe >= var5) {
            this.bdbvqfgrrnlykvtdejv.bupjcdexpmkvgzzrtxp(150L);
            this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
            return com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr.LISTED;
         }

         if (this.bslpuyiphvidqjaiefw >= var5) {
            this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
            return com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr.FAILED;
         }

         long var12 = System.currentTimeMillis() - var5;
         int var14 = this.bdbvqfgrrnlykvtdejv
            .<Integer>bkctflqpmnptkckehdv(
               () -> {
                  bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var9x = bqvfnbleutdmpguxhqn.bssjifcbliuubueddkh(bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs());
                  if (var9x != null) {
                     bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var17;
                     if (var9x.dialog() != var10[0]
                        && (var9x.titled("sure") || var9x.titled("confirm") || var9x.titled("sell"))
                        && !var9x.titled("buy")
                        && !var9x.titled("purchase")
                        && (var17 = var9x.labelled("yes", "confirm")) != null
                        && bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
                           this.bdbvqfgrrnlykvtdejv.bjqyaidicnmfcmgbrib(), bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs(), var9x, var17, Map.of()
                        )) {
                        var10[0] = var9x.dialog();
                        var9[0] = true;
                        return 1;
                     } else {
                        return 0;
                     }
                  } else if (bvgzgwrclrwtmyyzdmz.bixuykhuwvjsdcaxaeb()) {
                     class_746 var18 = bvgzgwrclrwtmyyzdmz.player();
                     int var12x = var18.field_7512.field_7763;
                     class_1799 var13 = bvgzgwrclrwtmyyzdmz.barmyywqevseuzkmjfd(15);
                     String var14x = bduerghvnfxovuowvek.bfxqezogxjgsojjjzvw(bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1755.method_25440());
                     boolean var16 = var14x.contains("buy") || var14x.contains("purchase") || var14x.contains("(page") || var14x.contains("order");
                     if (var12x != var11[0]
                        && !var16
                        && !var13.method_7960()
                        && class_7923.field_41178.method_10221(var13.method_7909()).method_12832().contains("lime")) {
                        com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(
                           this.bdbvqfgrrnlykvtdejv.bjqyaidicnmfcmgbrib(), var12x, 15, 0, var18
                        );
                        var11[0] = var12x;
                        var9[0] = true;
                        return 1;
                     } else {
                        return 0;
                     }
                  } else {
                     class_1799 var10x = bvgzgwrclrwtmyyzdmz.player().method_31548().method_5438(var2);
                     boolean var11x = !var3.matches(var10x) || var10x.method_7947() < var4;
                     return !var11x || !var9[0] && var12 <= 2000L ? 0 : 2;
                  }
               }
            );
         if (var14 == 2) {
            this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
            return com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr.LISTED;
         }

         this.bdbvqfgrrnlykvtdejv.bupjcdexpmkvgzzrtxp(var14 == 1 ? 250L : 50L);
      }

      this.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
      this.benumylyzzmtucdkghr(
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Listing timed out").bgwhwihbukxgcmfkmlw(".")
      );
      return com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr.FAILED;
   }

   private int bkctflqpmnptkckehdv(bxncoqjatpdqxpxgouc var1) {
      int var2 = this.bftnhtyrririhlmzfns.perListing();
      boolean var3 = false;

      try {
         for (int var4 = 0; var4 < 12; var4++) {
            int[] var6 = this.bdbvqfgrrnlykvtdejv.bkctflqpmnptkckehdv(() -> benumylyzzmtucdkghr(var1, var2));
            if (var6[0] == 0) {
               return var6[1];
            }

            if (var6[0] < 0) {
               return -1;
            }

            for (byte var7 = 2; var7 < var6.length; var7 += 2) {
               this.bceshbgawqaxmizvrdy
                  .benumylyzzmtucdkghr(
                     var6[var7] >> 1,
                     var6[var7] & 1,
                     var6[var7 + 1] == 1
                        ? com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.QUICK_MOVE
                        : com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP
                  );
               var3 = true;
               this.bdbvqfgrrnlykvtdejv.btaomodwytqnozbssan(1);
            }
         }

         return -1;
      } finally {
         if (var3) {
            this.bceshbgawqaxmizvrdy.busbuyzahblgicbusjp();
            this.bdbvqfgrrnlykvtdejv.btaomodwytqnozbssan(4);
         }
      }
   }

   private static int[] benumylyzzmtucdkghr(bxncoqjatpdqxpxgouc var0, int var1) {
      class_746 var3 = bvgzgwrclrwtmyyzdmz.player();
      class_1661 var4 = var3.method_31548();
      class_1799 var5 = var3.field_7498.method_34255();
      if (!var5.method_7960()) {
         int var20 = bkctflqpmnptkckehdv(var4);
         int[] var16;
         if (var20 < 0) {
            int[] var22 = new int[1];
            var16 = var22;
            var22[0] = -1;
         } else {
            int[] var23 = new int[]{1, 0, bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya(var20), 0), 0};
            var16 = var23;
            var23[3] = 0;
         }

         return var16;
      } else {
         for (int var6 = 0; var6 < 9; var6++) {
            class_1799 var7 = var4.method_5438(var6);
            if (var0.matches(var7) && var7.method_7947() == var1) {
               return new int[]{0, var6};
            }
         }

         int var15 = -1;

         for (int var2 = 0; var2 < 9; var2++) {
            class_1799 var17 = var4.method_5438(var2);
            if (var0.matches(var17) && var17.method_7947() < var1) {
               var15 = var2;
               break;
            }
         }

         if (var15 < 0) {
            for (int var14 = 0; var14 < 9; var14++) {
               if (var4.method_5438(var14).method_7960()) {
                  var15 = var14;
                  break;
               }
            }
         }

         if (var15 < 0) {
            int var19 = -1;

            for (int var21 = 8; var21 >= 0; var21--) {
               if (!var0.matches(var4.method_5438(var21))) {
                  var19 = var21;
                  break;
               }
            }

            if (var19 < 0) {
               var19 = 8;
            }

            return bkctflqpmnptkckehdv(var4) < 0 ? new int[]{-1} : new int[]{1, 0, bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya(var19), 0), 1};
         } else {
            int var18 = var0.matches(var4.method_5438(var15)) ? var4.method_5438(var15).method_7947() : 0;
            int var8 = -1;
            int var9 = 0;

            for (int var10 = 0; var10 < 36; var10++) {
               class_1799 var11;
               if (var10 != var15 && var0.matches(var11 = var4.method_5438(var10)) && var11.method_7947() > var9) {
                  var9 = var11.method_7947();
                  var8 = var10;
               }
            }

            if (var8 < 0) {
               return new int[]{-1};
            } else {
               int var24 = var1 - var18;
               int[] var25 = new int[2 + 2 * (var24 + 2)];
               int var12 = 2;
               var25[0] = 1;
               var25[var12++] = bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya(var8), 0);
               var25[var12++] = 0;
               if (var9 <= var24) {
                  var25[var12++] = bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya(var15), 0);
                  var25[var12++] = 0;
               } else {
                  for (int var13 = 0; var13 < var24; var13++) {
                     var25[var12++] = bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya(var15), 1);
                     var25[var12++] = 0;
                  }

                  var25[var12++] = bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya(var8), 0);
                  var25[var12++] = 0;
               }

               return Arrays.copyOf(var25, var12);
            }
         }
      }
   }

   private static int bvvjsfohvxmiundfxqx(int var0, int var1) {
      return var0 << 1 | var1;
   }

   private static int bzkstwxwvmfnbzwwxya(int var0) {
      return var0 < 9 ? 36 + var0 : var0;
   }

   private static int bkctflqpmnptkckehdv(class_1661 var0) {
      for (int var1 = 9; var1 < 36; var1++) {
         if (var0.method_5438(var1).method_7960()) {
            return var1;
         }
      }

      return -1;
   }

   int benumylyzzmtucdkghr(bxncoqjatpdqxpxgouc var1) {
      return this.bdbvqfgrrnlykvtdejv.<Integer>bkctflqpmnptkckehdv(() -> {
         class_746 var1x = bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1724;
         if (var1x == null) {
            return 0;
         } else {
            int var2 = 0;

            for (int var3 = 0; var3 < 36; var3++) {
               class_1799 var4 = var1x.method_31548().method_5438(var3);
               if (var1.matches(var4)) {
                  var2 += var4.method_7947();
               }
            }

            return var2;
         }
      });
   }

   boolean bfxqezogxjgsojjjzvw(bxncoqjatpdqxpxgouc var1) {
      return this.bdbvqfgrrnlykvtdejv.<Boolean>bkctflqpmnptkckehdv(() -> {
         class_1661 var2 = bvgzgwrclrwtmyyzdmz.player().method_31548();
         int var3 = 0;
         int var4 = 0;

         for (int var5 = 0; var5 < 36; var5++) {
            class_1799 var6 = var2.method_5438(var5);
            if (var6.method_7960()) {
               var4++;
            } else if (var6.method_31574(var1.item())) {
               var3++;
            }
         }

         return var3 >= this.bftnhtyrririhlmzfns.collectSlots() || var4 <= 0;
      });
   }

   void bngkmnybykltjerwmep() {
      if (this.bdbvqfgrrnlykvtdejv
         .<Boolean>bkctflqpmnptkckehdv(
            () -> bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1724 != null && bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1724.method_29504()
         )) {
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bqvfnbleutdmpguxhqn("You died")
               .bgwhwihbukxgcmfkmlw(", respawning.")
         );
         long var2 = System.currentTimeMillis() + 30000L;

         for (long var4 = System.currentTimeMillis() + 700L;
            System.currentTimeMillis() < var2
               && this.bdbvqfgrrnlykvtdejv
                  .<Boolean>bkctflqpmnptkckehdv(
                     () -> bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1724 != null && bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1724.method_29504()
                  );
            this.bdbvqfgrrnlykvtdejv.bupjcdexpmkvgzzrtxp(100L)
         ) {
            if (System.currentTimeMillis() >= var4) {
               this.bdbvqfgrrnlykvtdejv.bvvjsfohvxmiundfxqx(() -> {
                  class_746 var0 = bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1724;
                  if (var0 != null) {
                     var0.method_7331();
                  }
               });
               var4 = System.currentTimeMillis() + 1500L;
            }
         }

         this.bdbvqfgrrnlykvtdejv.bvvjsfohvxmiundfxqx(() -> {
            if (bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1755 instanceof class_418) {
               bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().method_1507(null);
            }
         });
         throw new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw("Respawned");
      }
   }

   void bblkobqyldmotsdsxjm() {
      long var1 = System.currentTimeMillis() + this.bftnhtyrririhlmzfns.salesCheckMs();

      while (System.currentTimeMillis() < var1) {
         this.bdbvqfgrrnlykvtdejv.bupjcdexpmkvgzzrtxp(Math.min(1000L, var1 - System.currentTimeMillis()));
      }
   }

   String bkctflqpmnptkckehdv(String var1, List<com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx> var2) {
      long var4 = System.currentTimeMillis();
      if (var1.contains("too many listed items")) {
         this.bytteyvhngibwugnnoe = var4;
      }

      if (var1.contains("already bought")) {
         this.bkrdhceilmpkebderhj = var4;
      }

      if (var1.startsWith("you listed")) {
         this.bvfdkggjqddsjbfwtoe = var4;
      }

      if (var1.contains("you cannot do this") || var1.contains("you need to wait another") || var1.contains("don't have enough")) {
         this.bslpuyiphvidqjaiefw = var4;
      }

      int var3;
      if ((var3 = var1.indexOf(" bought your ")) <= 0) {
         return null;
      } else {
         String var6 = var1.substring(var3 + " bought your ".length());
         int var7 = var6.lastIndexOf(" for ");
         String var8 = var7 > 0 ? var6.substring(0, var7) : var6;
         com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var9 = null;

         for (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var11 : var2) {
            if (var11.bzwvwvvyszofqthnihh.nameMatches(var8, false)) {
               var9 = var11;
               break;
            }
         }

         if (var9 == null) {
            for (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var15 : var2) {
               if (var15.bzwvwvvyszofqthnihh.nameMatches(var8, true)) {
                  var9 = var15;
                  break;
               }
            }
         }

         if (var9 == null) {
            return null;
         } else {
            List var14 = var7 > 0 ? bduerghvnfxovuowvek.bcudvbdttacvnqiwvuu(var6.substring(var7)) : List.of();
            long var16 = var14.isEmpty() ? 0L : Math.round((Double)var14.get(0));
            var9.bisctjrvekexcwnromw.incrementAndGet();
            var9.bldjdlxieogqyxwrpra.incrementAndGet();
            var9.bucehmglgsczgfdltwa.addAndGet(var16);
            this.benumylyzzmtucdkghr(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bvgzgwrclrwtmyyzdmz("Sold")
                  .bgwhwihbukxgcmfkmlw(" ")
                  .brtrqdjaojhkiehriqq(var9.bzwvwvvyszofqthnihh.displayName())
                  .bgwhwihbukxgcmfkmlw(var16 > 0L ? " for $" + bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var16) : "")
                  .bgwhwihbukxgcmfkmlw(" (total ")
                  .bgwhwihbukxgcmfkmlw(var9.bisctjrvekexcwnromw.get())
                  .bgwhwihbukxgcmfkmlw(", ~$")
                  .bgwhwihbukxgcmfkmlw(bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var9.bucehmglgsczgfdltwa.get()))
                  .bgwhwihbukxgcmfkmlw(").")
            );
            return var9.bzwvwvvyszofqthnihh.displayName();
         }
      }
   }

   static String bvvjsfohvxmiundfxqx(List<com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx> var0) {
      int var1 = 0;
      int var2 = 0;
      long var3 = 0L;

      for (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var6 : var0) {
         var1 += var6.bafluthstrmsbqamxgj.get();
         var2 += var6.bisctjrvekexcwnromw.get();
         var3 += var6.bucehmglgsczgfdltwa.get();
      }

      return "Listed " + var1 + ", sold " + var2 + ", earned ~$" + bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var3) + ".";
   }

   @Environment(EnvType.CLIENT)
   private static enum benumylyzzmtucdkghr {
      LISTED,
      FULL,
      FAILED;
   }

   @Environment(EnvType.CLIENT)
   static final class bfxqezogxjgsojjjzvw extends RuntimeException {
      bfxqezogxjgsojjjzvw(String var1) {
         super(var1, null, false, false);
      }
   }

   @Environment(EnvType.CLIENT)
   record bkctflqpmnptkckehdv(
      long undercut,
      long priceCheckMs,
      long salesCheckMs,
      int perListing,
      int maxListings,
      long listingDelayMs,
      double relistGap,
      double ignoreDrops,
      int collectSlots,
      long orderCheckMs
   ) {
   }

   @Environment(EnvType.CLIENT)
   static final class bvvjsfohvxmiundfxqx {
      final bxncoqjatpdqxpxgouc bzwvwvvyszofqthnihh;
      final boolean blxcrugrrztbyaqkyqh;
      long bsbkrnouqymfxuvyujk = -1L;
      long bxlyeezbsydcuukqdck;
      int bagcqakzyzyuhkdqlkv;
      final AtomicInteger bafluthstrmsbqamxgj = new AtomicInteger();
      final AtomicInteger bisctjrvekexcwnromw = new AtomicInteger();
      final AtomicInteger bldjdlxieogqyxwrpra = new AtomicInteger();
      final AtomicLong bucehmglgsczgfdltwa = new AtomicLong();

      bvvjsfohvxmiundfxqx(bxncoqjatpdqxpxgouc var1, boolean var2) {
         this.bzwvwvvyszofqthnihh = var1;
         this.blxcrugrrztbyaqkyqh = var2;
         if (var2) {
            this.bsbkrnouqymfxuvyujk = var1.minPrice();
         }
      }
   }
}
