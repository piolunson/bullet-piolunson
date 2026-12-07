package com.bulletclient.client.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;

public final class bagcucvjsrtjjyvbiaa<E, R> {
   public static final int bzvjxpiimdrcgxsobfu = 16;
   public static final long bfcohnblwxsegklwkfj = 800000000L;
   private static final long bnfunrsiomnqrnhahcy = 50L;
   private static final long bqfhqbitwdeogcexfhf = 800L;
   public static final long bedfucynbpikecabzkf = 100000000L;
   public static final long bdpegyukkgbdzghivft = 25000000L;
   private static final long bsnsutdlwhwbmelvmll = 2000000000L;
   private static final long bospdueqjfkbhlzqius = 3000000000L;
   private final bagcucvjsrtjjyvbiaa.bkctflqpmnptkckehdv<E, R> bvycysigmyvhbjxjkvy;
   private final Object bhmkcjkpmhpyulltdks = new Object();
   private final ArrayDeque<E> beqsxvudvpmjefzcimp = new ArrayDeque();
   private final ArrayDeque<E> bxndbvbfznkfjmbnbyt = new ArrayDeque();
   private final ArrayDeque<E> bzvxmegmdbemnjmbjmm = new ArrayDeque();
   private R blwjjhfkckaonktbset;
   private Object bukmwawvhktlusxovkz;
   private long bhvzdexqmpagexgppmf;
   private long bzqdmvfqsrrdixyitqg;
   private long bszpkquvymshvapvjhw;
   private long bwicdtnuaowmrjuaukq;
   private boolean bvyqlazrwgwlaklooaz;
   private long bkvtujhpspzlqhxplwo;
   private long bkadwqifvqlvlkghtst;
   private boolean bnpeqxneiesntfabwvb;
   private int buxlrgpqhxqpinqwfiw;
   private boolean blkjnewqpwkquadleep;
   private boolean brflhzbagvdgckmfbgp;
   private boolean bslioxotnedukkaomxs = true;
   private boolean btywkppbdnzmymkzdbg;
   private int brqpczpsdrfljfbgxvo;
   private boolean bbfaglwdudqapisncgq;
   private volatile long bbgbkrzucqvbfxgdsdt;
   private boolean bpjskkvkneeovqlotlo;
   private boolean bohzwgikvhwkhzjanpc;
   private boolean bgdcurkdidarigmiipq;
   private boolean brzkmhvqmvqeesffiya;
   private long bidhcgqljsslldhqyuh;

   public bagcucvjsrtjjyvbiaa(bagcucvjsrtjjyvbiaa.bkctflqpmnptkckehdv<E, R> var1) {
      this.bvycysigmyvhbjxjkvy = var1;
   }

   public Object bqehmihljhdyruymwdz() {
      return this.bhmkcjkpmhpyulltdks;
   }

   public R bilvveamvajxwtfwdbx() {
      return this.blwjjhfkckaonktbset;
   }

   public Object bkgstfxepejjjbyoefg() {
      return this.bukmwawvhktlusxovkz;
   }

   public int bkaydfuqjlhfkmmnsup() {
      synchronized (this.bhmkcjkpmhpyulltdks) {
         return this.beqsxvudvpmjefzcimp.size() + this.bxndbvbfznkfjmbnbyt.size();
      }
   }

   public int bbjbyhekikdpcefxmtw() {
      synchronized (this.bhmkcjkpmhpyulltdks) {
         return this.bzvbrqxictkuqohwupw();
      }
   }

   public boolean busy() {
      synchronized (this.bhmkcjkpmhpyulltdks) {
         return this.btywkppbdnzmymkzdbg || this.bzvbrqxictkuqohwupw() > 0;
      }
   }

   public boolean bmzpsiutftyginpgylr() {
      synchronized (this.bhmkcjkpmhpyulltdks) {
         return this.btywkppbdnzmymkzdbg;
      }
   }

   public void begsekxpwckjemdfwak() {
      synchronized (this.bhmkcjkpmhpyulltdks) {
         this.bslioxotnedukkaomxs = true;
      }
   }

   public void close() {
      synchronized (this.bhmkcjkpmhpyulltdks) {
         this.blkjnewqpwkquadleep = true;
      }
   }

   public void bbhsonzwijorxyprpko() {
      synchronized (this.bhmkcjkpmhpyulltdks) {
         if (this.beqsxvudvpmjefzcimp.isEmpty()) {
            return;
         }

         this.blkjnewqpwkquadleep = true;
      }

      this.bqrbjtmpnwcibkibgol();
   }

   public void bjbuqboszjjecjhwvtr(boolean var1, boolean var2) {
      synchronized (this.bhmkcjkpmhpyulltdks) {
         if (var1) {
            this.blkjnewqpwkquadleep = true;
         } else if (var2) {
            this.bhvzdexqmpagexgppmf = this.bvycysigmyvhbjxjkvy.blfvygruaiwcarugabg();
         } else {
            this.bmitbzvluchisqgswtm();
         }
      }

      this.bqrbjtmpnwcibkibgol();
   }

   public void bebkbgiicfwcoxzhjvh(E var1) {
      Object var2 = this.bvycysigmyvhbjxjkvy.bhvdvppnlbjgaonttre((E)var1);
      if (var2 != null) {
         synchronized (this.bhmkcjkpmhpyulltdks) {
            basqxdqdlvrszfjmgxh.bkctflqpmnptkckehdv(this.bzvxmegmdbemnjmbjmm, var2, this.bvycysigmyvhbjxjkvy::bhvdvppnlbjgaonttre);
         }
      }
   }

   public boolean bjbuqboszjjecjhwvtr(E var1, Object var2) {
      Object var3 = this.bvycysigmyvhbjxjkvy.bmmkgxmjvlxlvmqsszn((E)var1);
      synchronized (this.bhmkcjkpmhpyulltdks) {
         if (!this.btywkppbdnzmymkzdbg || this.blwjjhfkckaonktbset != null && (this.blwjjhfkckaonktbset != var3 || this.bukmwawvhktlusxovkz != var2)) {
            return false;
         } else {
            this.bxndbvbfznkfjmbnbyt.addLast(var1);
            this.bgbevycifwvphgfapsi();
            return true;
         }
      }
   }

   public boolean bkctflqpmnptkckehdv(E var1, boolean var2, boolean var3, Object var4) {
      return this.bkctflqpmnptkckehdv((E)var1, var2, var3, var4, () -> true);
   }

   public boolean bkctflqpmnptkckehdv(E var1, boolean var2, boolean var3, Object var4, BooleanSupplier var5) {
      boolean var6 = false;
      boolean var7 = false;
      boolean var8;
      synchronized (this.bhmkcjkpmhpyulltdks) {
         var3 = var3 && this.bvycysigmyvhbjxjkvy.bgwhwihbukxgcmfkmlw((E)var1, var4) && var5.getAsBoolean();
         boolean var10 = this.bvycysigmyvhbjxjkvy.byjelzpbojcrbjcccwc((E)var1);
         if (this.beqsxvudvpmjefzcimp.isEmpty()) {
            if (!var2 || !var3) {
               this.bslioxotnedukkaomxs = true;
            } else if (this.bslioxotnedukkaomxs) {
               if (var10) {
                  this.bslioxotnedukkaomxs = false;
               }
            } else {
               this.bupjcdexpmkvgzzrtxp(this.bvycysigmyvhbjxjkvy.bmmkgxmjvlxlvmqsszn((E)var1), var4);
               this.beqsxvudvpmjefzcimp.addLast(var1);
               this.brflhzbagvdgckmfbgp = !var10;
               if (var10) {
                  this.buxlrgpqhxqpinqwfiw++;
               }

               var6 = true;
            }
         } else {
            this.beqsxvudvpmjefzcimp.addLast(var1);
            if (!var2 || !var3) {
               this.blkjnewqpwkquadleep = true;
            }

            if (var10) {
               this.buxlrgpqhxqpinqwfiw++;
               this.brflhzbagvdgckmfbgp = false;
            } else if (!this.brflhzbagvdgckmfbgp) {
               this.brflhzbagvdgckmfbgp = true;
            }

            var6 = true;
         }

         if (var6) {
            if (this.buxlrgpqhxqpinqwfiw >= 16) {
               this.blkjnewqpwkquadleep = true;
            }

            var7 = this.bgbevycifwvphgfapsi();
         }

         var8 = var6 && var10 && !var7;
      }

      if (!var6) {
         return false;
      } else {
         if (var7) {
            this.bowyriipswxmkiddtqd();
         } else if (var8) {
            this.bqrbjtmpnwcibkibgol();
         }

         return true;
      }
   }

   public void bkpjlqbgfcljkvburvi() {
      synchronized (this.bhmkcjkpmhpyulltdks) {
         this.brghkinlqfrntnelzko();
         this.bkvtujhpspzlqhxplwo += 50L;
      }
   }

   private int bzvbrqxictkuqohwupw() {
      return this.beqsxvudvpmjefzcimp.size() + this.bxndbvbfznkfjmbnbyt.size() + this.brqpczpsdrfljfbgxvo + this.bzvxmegmdbemnjmbjmm.size();
   }

   private boolean bgbevycifwvphgfapsi() {
      switch (brfggrxufttcbfhfqev.bupjcdexpmkvgzzrtxp(this.bzvbrqxictkuqohwupw(), this.btywkppbdnzmymkzdbg)) {
         case CLOSE:
            this.blkjnewqpwkquadleep = true;
            break;
         case EMERGENCY_AFTER_WIRE:
            this.blkjnewqpwkquadleep = true;
            this.bbfaglwdudqapisncgq = true;
            break;
         case EMERGENCY_NOW:
            this.blkjnewqpwkquadleep = true;
            return true;
      }

      return false;
   }

   private List<E> bfdotvrtazxxcjeqlmn() {
      ArrayList var1 = new ArrayList();

      for (Object var3 : this.beqsxvudvpmjefzcimp) {
         if (this.bvycysigmyvhbjxjkvy.bzmjafghqhyoewxwcdt((E)var3)) {
            var1.add(var3);
         }
      }

      for (Object var5 : this.bxndbvbfznkfjmbnbyt) {
         if (this.bvycysigmyvhbjxjkvy.bzmjafghqhyoewxwcdt((E)var5)) {
            var1.add(var5);
         }
      }

      return var1;
   }

   private void bkctflqpmnptkckehdv(ArrayDeque<E> var1) {
      for (Object var3 : var1) {
         if (this.bvycysigmyvhbjxjkvy.bylqppvrivjcegolaag((E)var3)) {
            basqxdqdlvrszfjmgxh.benumylyzzmtucdkghr(this.bzvxmegmdbemnjmbjmm, var3, this.bvycysigmyvhbjxjkvy::bhvdvppnlbjgaonttre);
         }
      }
   }

   private List<E> bhobugchdsaaunxcako(boolean var1) {
      ArrayList var2 = new ArrayList();

      for (ArrayDeque var4 : List.of(this.beqsxvudvpmjefzcimp, this.bxndbvbfznkfjmbnbyt)) {
         for (Object var6 : var4) {
            if (!this.bvycysigmyvhbjxjkvy.bzmjafghqhyoewxwcdt((E)var6) && (!var1 || !this.bvycysigmyvhbjxjkvy.bylqppvrivjcegolaag((E)var6))) {
               var2.add(var6);
            }
         }
      }

      return var2;
   }

   private void bszckwcugsbsuzhekpq(List<E> var1) {
      for (Object var3 : var1) {
         this.bvycysigmyvhbjxjkvy.bfxqezogxjgsojjjzvw(this.bvycysigmyvhbjxjkvy.bmmkgxmjvlxlvmqsszn((E)var3), List.of(var3));
      }
   }

   private void bupjcdexpmkvgzzrtxp(R var1, Object var2) {
      this.bvycysigmyvhbjxjkvy.bcqnqnxhpztsfdhbwyb();
      this.blwjjhfkckaonktbset = (R)var1;
      this.bukmwawvhktlusxovkz = var2;
      this.buxlrgpqhxqpinqwfiw = 0;
      this.blkjnewqpwkquadleep = false;
      this.bvadtgpruvqrxlsqmkd(this.bvycysigmyvhbjxjkvy.nanoTime());
   }

   private void bmitbzvluchisqgswtm() {
      long var1 = this.bvycysigmyvhbjxjkvy.nanoTime();
      if (brfggrxufttcbfhfqev.barmyywqevseuzkmjfd(var1, this.bzqdmvfqsrrdixyitqg)) {
         this.bvadtgpruvqrxlsqmkd(var1);
      }
   }

   private void bvadtgpruvqrxlsqmkd(long var1) {
      long var3 = this.bvycysigmyvhbjxjkvy.blfvygruaiwcarugabg();
      this.bhvzdexqmpagexgppmf = Math.max(0L, Math.min(800L, var3));
      this.bszpkquvymshvapvjhw = var1 + 100000000L;
      this.bzqdmvfqsrrdixyitqg = var1 + 2000000000L + ThreadLocalRandom.current().nextLong(3000000000L);
   }

   public void bqrbjtmpnwcibkibgol() {
      List var1;
      long var2;
      Object var4;
      synchronized (this.bhmkcjkpmhpyulltdks) {
         if (this.btywkppbdnzmymkzdbg || this.beqsxvudvpmjefzcimp.isEmpty()) {
            return;
         }

         long var6 = this.bvycysigmyvhbjxjkvy.nanoTime();
         long var8 = this.bvycysigmyvhbjxjkvy.bygcbzhhqfasvdhrspw((E)this.beqsxvudvpmjefzcimp.peekFirst());
         boolean var10 = brfggrxufttcbfhfqev.bxdqzobyltkxlokvcvp(var8, var6);
         long var11 = this.bbcycpjijygbzniwvnu();
         boolean var13 = false;
         if (var11 < 0L) {
            if (!var10) {
               this.bxlraztmllphwtpnrkh(brfggrxufttcbfhfqev.bduerghvnfxovuowvek(var8, var6));
               return;
            }

            var11 = this.boffkovmtvifdxtfqei();
            var13 = true;
         } else {
            int var14 = !this.blkjnewqpwkquadleep && !var10 ? this.bfdrasixerahihrpeeo() : 0;
            if (this.buxlrgpqhxqpinqwfiw <= var14) {
               if (this.buxlrgpqhxqpinqwfiw <= 1) {
                  this.bxlraztmllphwtpnrkh(brfggrxufttcbfhfqev.bduerghvnfxovuowvek(var8, var6));
                  return;
               }

               if (!brfggrxufttcbfhfqev.barmyywqevseuzkmjfd(var6, this.bszpkquvymshvapvjhw)) {
                  this.bxlraztmllphwtpnrkh(this.bszpkquvymshvapvjhw - var6);
                  return;
               }

               this.bszpkquvymshvapvjhw = var6 + 100000000L;
            }
         }

         long var18 = brfggrxufttcbfhfqev.bkctflqpmnptkckehdv(this.bvyqlazrwgwlaklooaz, this.bwicdtnuaowmrjuaukq, var6, 25000000L);
         if (var18 > 0L) {
            this.bxlraztmllphwtpnrkh(var18);
            return;
         }

         this.brghkinlqfrntnelzko();
         if (!brfggrxufttcbfhfqev.bupjcdexpmkvgzzrtxp(this.bkvtujhpspzlqhxplwo, var11)) {
            this.bxlraztmllphwtpnrkh(brfggrxufttcbfhfqev.bxncoqjatpdqxpxgouc(this.bkvtujhpspzlqhxplwo, var11) * 1000000L);
            return;
         }

         this.bwicdtnuaowmrjuaukq = var6;
         this.bvyqlazrwgwlaklooaz = true;
         var1 = var13 ? benumylyzzmtucdkghr(this.beqsxvudvpmjefzcimp) : this.bpypfuhccvbkmobpwqo();
         this.bczohwjdlvyyqossojj();
         var2 = this.bbgbkrzucqvbfxgdsdt;
         var4 = this.blwjjhfkckaonktbset;
         this.btywkppbdnzmymkzdbg = true;
         this.brqpczpsdrfljfbgxvo = var1.size();
      }

      this.bkctflqpmnptkckehdv(var1, var2, (R)var4, () -> this.bvvjsfohvxmiundfxqx(var2, (R)var4));
   }

   private void bvvjsfohvxmiundfxqx(long var1, R var3) {
      List var4 = List.of();
      boolean var5 = false;
      synchronized (this.bhmkcjkpmhpyulltdks) {
         if (var1 != this.bbgbkrzucqvbfxgdsdt) {
            return;
         }

         this.brqpczpsdrfljfbgxvo = 0;
         if (this.bbfaglwdudqapisncgq) {
            this.bbfaglwdudqapisncgq = false;
            this.balgbuysceczjjxopha();
            var4 = benumylyzzmtucdkghr(this.beqsxvudvpmjefzcimp);
            this.bahasvojnfoeyrmephg();
            var5 = true;
         } else if (this.beqsxvudvpmjefzcimp.isEmpty()) {
            var4 = benumylyzzmtucdkghr(this.bxndbvbfznkfjmbnbyt);
         }

         if (var4.isEmpty()) {
            this.btywkppbdnzmymkzdbg = false;
            this.balgbuysceczjjxopha();
            if (this.beqsxvudvpmjefzcimp.isEmpty()) {
               this.bahasvojnfoeyrmephg();
               this.bslioxotnedukkaomxs = true;
            }
         } else {
            this.brqpczpsdrfljfbgxvo = var4.size();
         }
      }

      if (!var4.isEmpty()) {
         Runnable var9 = var5 ? () -> this.bsxubcxqdnuuobulofm(var1, (R)var3) : () -> this.bvvjsfohvxmiundfxqx(var1, (R)var3);
         this.bkctflqpmnptkckehdv(var4, var1, (R)var3, var9);
      } else {
         this.bqrbjtmpnwcibkibgol();
      }
   }

   private int bfdrasixerahihrpeeo() {
      int var1 = (int)(this.bhvzdexqmpagexgppmf / 50L);
      byte var2 = 16;
      return Math.max(0, Math.min(Math.min(14, var2), var1));
   }

   private long bbcycpjijygbzniwvnu() {
      int var1 = 0;

      for (Object var3 : this.beqsxvudvpmjefzcimp) {
         if (this.bvycysigmyvhbjxjkvy.bszckwcugsbsuzhekpq((E)var3)) {
            var1++;
         }

         if (this.bvycysigmyvhbjxjkvy.byjelzpbojcrbjcccwc((E)var3)) {
            return brfggrxufttcbfhfqev.bceidagvmxdbokscogo(var1);
         }
      }

      return -1L;
   }

   private long boffkovmtvifdxtfqei() {
      int var1 = 0;

      for (Object var3 : this.beqsxvudvpmjefzcimp) {
         if (this.bvycysigmyvhbjxjkvy.bszckwcugsbsuzhekpq((E)var3)) {
            var1++;
         }
      }

      return brfggrxufttcbfhfqev.bceidagvmxdbokscogo(var1);
   }

   private void bxlraztmllphwtpnrkh(long var1) {
      long var3 = Math.max(1000000L, var1);
      long var5 = this.bvycysigmyvhbjxjkvy.nanoTime();
      long var7 = var5 + var3;
      if (!this.brzkmhvqmvqeesffiya || this.bidhcgqljsslldhqyuh - var5 <= 0L || var7 - this.bidhcgqljsslldhqyuh < 0L) {
         Object var9 = this.blwjjhfkckaonktbset;
         if (this.bvycysigmyvhbjxjkvy.bvdpwmeksstpuskuqac((R)var9)) {
            try {
               this.bvycysigmyvhbjxjkvy.bkctflqpmnptkckehdv((R)var9, this::bfhxvrrifuulwdccdzb, var3);
               this.brzkmhvqmvqeesffiya = true;
               this.bidhcgqljsslldhqyuh = var7;
            } catch (RuntimeException var11) {
            }
         }
      }
   }

   private void bfhxvrrifuulwdccdzb() {
      synchronized (this.bhmkcjkpmhpyulltdks) {
         if (this.brzkmhvqmvqeesffiya && this.bvycysigmyvhbjxjkvy.nanoTime() - this.bidhcgqljsslldhqyuh >= 0L) {
            this.brzkmhvqmvqeesffiya = false;
         }
      }

      this.bqrbjtmpnwcibkibgol();
   }

   private List<E> bpypfuhccvbkmobpwqo() {
      ArrayList var1 = new ArrayList();

      while (!this.beqsxvudvpmjefzcimp.isEmpty()) {
         Object var2 = this.beqsxvudvpmjefzcimp.pollFirst();
         var1.add(var2);
         if (this.bvycysigmyvhbjxjkvy.byjelzpbojcrbjcccwc((E)var2)) {
            break;
         }
      }

      return var1;
   }

   private void balgbuysceczjjxopha() {
      if (!this.bxndbvbfznkfjmbnbyt.isEmpty()) {
         this.beqsxvudvpmjefzcimp.addAll(this.bxndbvbfznkfjmbnbyt);
         this.bxndbvbfznkfjmbnbyt.clear();
         this.bczohwjdlvyyqossojj();
      }
   }

   private void bczohwjdlvyyqossojj() {
      int var1 = 0;
      boolean var2 = false;

      for (Object var4 : this.beqsxvudvpmjefzcimp) {
         if (this.bvycysigmyvhbjxjkvy.byjelzpbojcrbjcccwc((E)var4)) {
            var1++;
            var2 = false;
         } else {
            var2 = true;
         }
      }

      this.buxlrgpqhxqpinqwfiw = var1;
      this.brflhzbagvdgckmfbgp = var2;
   }

   private void brghkinlqfrntnelzko() {
      long var1 = this.bvycysigmyvhbjxjkvy.nanoTime();
      if (!this.bnpeqxneiesntfabwvb) {
         this.bkadwqifvqlvlkghtst = var1;
         this.bnpeqxneiesntfabwvb = true;
      } else {
         long var3 = brfggrxufttcbfhfqev.bgqurtxjxahwllrsdlj(this.bkadwqifvqlvlkghtst, var1);
         if (var3 > 0L) {
            this.bkadwqifvqlvlkghtst += var3 * 1000000L;
            this.bkvtujhpspzlqhxplwo = Math.max(-800L, this.bkvtujhpspzlqhxplwo - var3);
         }
      }
   }

   private void bowyriipswxmkiddtqd() {
      List var1;
      long var2;
      Object var4;
      synchronized (this.bhmkcjkpmhpyulltdks) {
         if (this.btywkppbdnzmymkzdbg || this.beqsxvudvpmjefzcimp.isEmpty()) {
            return;
         }

         this.btywkppbdnzmymkzdbg = true;
         var2 = this.bbgbkrzucqvbfxgdsdt;
         var4 = this.blwjjhfkckaonktbset;
         var1 = benumylyzzmtucdkghr(this.beqsxvudvpmjefzcimp);
         this.bahasvojnfoeyrmephg();
         this.brqpczpsdrfljfbgxvo = var1.size();
         this.bbfaglwdudqapisncgq = false;
      }

      this.bkctflqpmnptkckehdv(var1, var2, (R)var4, () -> this.bsxubcxqdnuuobulofm(var2, (R)var4));
   }

   private void bsxubcxqdnuuobulofm(long var1, R var3) {
      List var4;
      synchronized (this.bhmkcjkpmhpyulltdks) {
         if (var1 != this.bbgbkrzucqvbfxgdsdt) {
            return;
         }

         var4 = benumylyzzmtucdkghr(this.bxndbvbfznkfjmbnbyt);
         this.brqpczpsdrfljfbgxvo = var4.size();
         if (var4.isEmpty()) {
            this.btywkppbdnzmymkzdbg = false;
            this.bslioxotnedukkaomxs = true;
            return;
         }
      }

      this.bkctflqpmnptkckehdv(var4, var1, (R)var3, () -> this.bsxubcxqdnuuobulofm(var1, (R)var3));
   }

   private void bkctflqpmnptkckehdv(List<E> var1, long var2, R var4, Runnable var5) {
      if (var1.isEmpty()) {
         if (var5 != null) {
            var5.run();
         }
      } else {
         byqfkdlgslelonqrlay var6 = new byqfkdlgslelonqrlay(var1, this.bvycysigmyvhbjxjkvy::bzmjafghqhyoewxwcdt);
         if (this.bvycysigmyvhbjxjkvy.bdmvtagzavpyabgrtov((R)var4) && this.bvycysigmyvhbjxjkvy.bvdpwmeksstpuskuqac((R)var4)) {
            Runnable var7 = () -> {
               this.bvycysigmyvhbjxjkvy.bucoluonrhhcgfjnzzy(true);
               ArrayList var6x = new ArrayList();
               Object var7x = null;
               byqfkdlgslelonqrlay var8 = null;

               try {
                  while (var6.hasNext()) {
                     synchronized (this.bhmkcjkpmhpyulltdks) {
                        if (var2 != this.bbgbkrzucqvbfxgdsdt) {
                           break;
                        }

                        Object var10 = var6.next();
                        var7x = var10;
                        if (this.bvycysigmyvhbjxjkvy.bmmkgxmjvlxlvmqsszn((E)var10) == var4 && this.bvycysigmyvhbjxjkvy.bdmvtagzavpyabgrtov((R)var4)) {
                           this.bvycysigmyvhbjxjkvy.bsxubcxqdnuuobulofm((R)var4, (E)var10);
                           var7x = null;
                        } else {
                           var6x.add(var10);
                           var7x = null;
                        }
                     }
                  }

                  if (var6.hasNext()) {
                     byqfkdlgslelonqrlay.bkctflqpmnptkckehdv var32 = var6.brvunrbcyflpgxbmvtf();
                     var6x.addAll(var32.discard());

                     for (var8 = new byqfkdlgslelonqrlay(var32.rescue(), this.bvycysigmyvhbjxjkvy::bzmjafghqhyoewxwcdt); var8.hasNext(); var7x = null) {
                        Object var33 = var8.next();
                        var7x = var33;
                        if (this.bvycysigmyvhbjxjkvy.bmmkgxmjvlxlvmqsszn((E)var33) == var4 && this.bvycysigmyvhbjxjkvy.bdmvtagzavpyabgrtov((R)var4)) {
                           this.bvycysigmyvhbjxjkvy.bsxubcxqdnuuobulofm((R)var4, (E)var33);
                        } else {
                           var6x.add(var33);
                        }
                     }
                  }

                  if (this.bvycysigmyvhbjxjkvy.bdmvtagzavpyabgrtov((R)var4)) {
                     this.bvycysigmyvhbjxjkvy.bmxhdmsyyewusypwexs((R)var4);
                  }
               } finally {
                  if (var7x != null) {
                     var6x.add(var7x);
                  }

                  byqfkdlgslelonqrlay.bkctflqpmnptkckehdv var14 = var6.brvunrbcyflpgxbmvtf();
                  var6x.addAll(var14.rescue());
                  var6x.addAll(var14.discard());
                  if (var8 != null) {
                     byqfkdlgslelonqrlay.bkctflqpmnptkckehdv var15 = var8.brvunrbcyflpgxbmvtf();
                     var6x.addAll(var15.rescue());
                     var6x.addAll(var15.discard());
                  }

                  this.bvycysigmyvhbjxjkvy.bucoluonrhhcgfjnzzy(false);

                  try {
                     if (!var6x.isEmpty()) {
                        this.bvycysigmyvhbjxjkvy.bfxqezogxjgsojjjzvw((R)var4, var6x);
                     }
                  } finally {
                     if (var5 != null) {
                        var5.run();
                     }
                  }
               }
            };
            if (this.bvycysigmyvhbjxjkvy.bprnrggxkjavxdbroxw((R)var4)) {
               var7.run();
            } else {
               try {
                  this.bvycysigmyvhbjxjkvy.bkctflqpmnptkckehdv((R)var4, var7);
               } catch (RuntimeException var9) {
                  this.bkctflqpmnptkckehdv(var6, (R)var4, var5);
               }
            }
         } else {
            this.bkctflqpmnptkckehdv(var6, (R)var4, var5);
         }
      }
   }

   private void bkctflqpmnptkckehdv(byqfkdlgslelonqrlay<E> var1, R var2, Runnable var3) {
      byqfkdlgslelonqrlay.bkctflqpmnptkckehdv var4 = var1.brvunrbcyflpgxbmvtf();
      if (!var4.rescue().isEmpty()) {
         this.bvycysigmyvhbjxjkvy.bfxqezogxjgsojjjzvw((R)var2, var4.rescue());
      }

      if (!var4.discard().isEmpty()) {
         this.bvycysigmyvhbjxjkvy.bfxqezogxjgsojjjzvw((R)var2, var4.discard());
      }

      if (var3 != null) {
         var3.run();
      }
   }

   private static <T> List<T> benumylyzzmtucdkghr(ArrayDeque<T> var0) {
      if (var0.isEmpty()) {
         return List.of();
      } else {
         ArrayList var1 = new ArrayList(var0);
         var0.clear();
         return var1;
      }
   }

   public void bxncoqjatpdqxpxgouc(R var1, Object var2) {
      this.bkctflqpmnptkckehdv(() -> true, (R)var1, var2, null);
   }

   public boolean bkctflqpmnptkckehdv(BooleanSupplier var1, R var2, Object var3, Runnable var4) {
      List var5;
      List var6;
      long var7;
      Object var9;
      synchronized (this.bhmkcjkpmhpyulltdks) {
         if (!var1.getAsBoolean()) {
            return false;
         }

         this.bbgbkrzucqvbfxgdsdt++;
         var7 = this.bbgbkrzucqvbfxgdsdt;
         this.btywkppbdnzmymkzdbg = false;
         this.brqpczpsdrfljfbgxvo = 0;
         this.bbfaglwdudqapisncgq = false;
         var5 = this.bfdotvrtazxxcjeqlmn();
         var6 = this.bhobugchdsaaunxcako(false);
         this.beqsxvudvpmjefzcimp.clear();
         this.bxndbvbfznkfjmbnbyt.clear();
         this.bzvxmegmdbemnjmbjmm.clear();
         this.bpjskkvkneeovqlotlo = false;
         this.bohzwgikvhwkhzjanpc = false;
         this.bgdcurkdidarigmiipq = false;
         this.bahasvojnfoeyrmephg();
         this.brflhzbagvdgckmfbgp = false;
         this.bslioxotnedukkaomxs = true;
         this.blwjjhfkckaonktbset = (R)var2;
         this.bukmwawvhktlusxovkz = var3;
         if (var4 != null) {
            var4.run();
         }

         var9 = this.blwjjhfkckaonktbset;
      }

      this.bszckwcugsbsuzhekpq(var6);
      this.bkctflqpmnptkckehdv(var5, var7, (R)var9, null);
      return true;
   }

   public void bkctflqpmnptkckehdv(R var1, Object var2, Runnable var3) {
      List var4;
      List var5;
      long var6;
      Object var8;
      synchronized (this.bhmkcjkpmhpyulltdks) {
         this.bbgbkrzucqvbfxgdsdt++;
         var6 = this.bbgbkrzucqvbfxgdsdt;
         this.btywkppbdnzmymkzdbg = false;
         this.brqpczpsdrfljfbgxvo = 0;
         this.bbfaglwdudqapisncgq = false;
         var4 = this.bfdotvrtazxxcjeqlmn();
         var5 = this.bhobugchdsaaunxcako(true);
         this.bzvxmegmdbemnjmbjmm.clear();
         this.bkctflqpmnptkckehdv(this.beqsxvudvpmjefzcimp);
         this.bkctflqpmnptkckehdv(this.bxndbvbfznkfjmbnbyt);
         this.beqsxvudvpmjefzcimp.clear();
         this.bxndbvbfznkfjmbnbyt.clear();
         this.bahasvojnfoeyrmephg();
         this.brflhzbagvdgckmfbgp = false;
         this.bslioxotnedukkaomxs = true;
         this.blwjjhfkckaonktbset = (R)var1;
         this.bukmwawvhktlusxovkz = var2;
         if (var3 != null) {
            var3.run();
         }

         var8 = this.blwjjhfkckaonktbset;
         this.bpjskkvkneeovqlotlo = true;
         this.bohzwgikvhwkhzjanpc = false;
         this.bgdcurkdidarigmiipq = false;
      }

      this.bszckwcugsbsuzhekpq(var5);
      this.bkctflqpmnptkckehdv(var4, var6, (R)var8, null);
   }

   public void benumylyzzmtucdkghr(R var1, Object var2, Runnable var3) {
      List var4;
      List var5;
      long var6;
      Object var8;
      synchronized (this.bhmkcjkpmhpyulltdks) {
         this.bbgbkrzucqvbfxgdsdt++;
         var6 = this.bbgbkrzucqvbfxgdsdt;
         this.btywkppbdnzmymkzdbg = false;
         this.brqpczpsdrfljfbgxvo = 0;
         this.bbfaglwdudqapisncgq = false;
         var4 = this.bfdotvrtazxxcjeqlmn();
         var5 = this.bhobugchdsaaunxcako(true);
         this.bkctflqpmnptkckehdv(this.beqsxvudvpmjefzcimp);
         this.bkctflqpmnptkckehdv(this.bxndbvbfznkfjmbnbyt);
         this.beqsxvudvpmjefzcimp.clear();
         this.bxndbvbfznkfjmbnbyt.clear();
         this.bahasvojnfoeyrmephg();
         this.brflhzbagvdgckmfbgp = false;
         this.bslioxotnedukkaomxs = true;
         this.blwjjhfkckaonktbset = (R)var1;
         this.bukmwawvhktlusxovkz = var2;
         if (var3 != null) {
            var3.run();
         }

         var8 = this.blwjjhfkckaonktbset;
         this.bpjskkvkneeovqlotlo = false;
         this.bohzwgikvhwkhzjanpc = !this.bzvxmegmdbemnjmbjmm.isEmpty();
         this.bgdcurkdidarigmiipq = false;
      }

      this.bszckwcugsbsuzhekpq(var5);
      this.bkctflqpmnptkckehdv(var4, var6, (R)var8, null);
   }

   public void bkqwgsrictoqtiazwbn(E var1) {
      List var2 = List.of();
      long var3 = 0L;
      Object var5 = null;
      synchronized (this.bhmkcjkpmhpyulltdks) {
         if (this.bpjskkvkneeovqlotlo || this.bzvxmegmdbemnjmbjmm.isEmpty()) {
            return;
         }

         if (this.bohzwgikvhwkhzjanpc) {
            if (this.bvycysigmyvhbjxjkvy.byjelzpbojcrbjcccwc((E)var1)) {
               this.bohzwgikvhwkhzjanpc = false;
               this.bgdcurkdidarigmiipq = true;
            }

            return;
         }

         if (this.bgdcurkdidarigmiipq) {
            this.bgdcurkdidarigmiipq = false;
            this.bslioxotnedukkaomxs = true;
            var2 = benumylyzzmtucdkghr(this.bzvxmegmdbemnjmbjmm);
            var3 = this.bbgbkrzucqvbfxgdsdt;
            var5 = this.blwjjhfkckaonktbset;
         }
      }

      if (!var2.isEmpty()) {
         this.bkctflqpmnptkckehdv(var2, var3, (R)var5, null);
      }
   }

   private void bahasvojnfoeyrmephg() {
      this.bhvzdexqmpagexgppmf = 0L;
      this.buxlrgpqhxqpinqwfiw = 0;
      this.blkjnewqpwkquadleep = false;
      this.brflhzbagvdgckmfbgp = false;
   }

   public interface bkctflqpmnptkckehdv<E, R> {
      long nanoTime();

      R bmmkgxmjvlxlvmqsszn(E var1);

      long bygcbzhhqfasvdhrspw(E var1);

      boolean byjelzpbojcrbjcccwc(E var1);

      boolean bszckwcugsbsuzhekpq(E var1);

      boolean bzmjafghqhyoewxwcdt(E var1);

      boolean bylqppvrivjcegolaag(E var1);

      Object bhvdvppnlbjgaonttre(E var1);

      long blfvygruaiwcarugabg();

      void bcqnqnxhpztsfdhbwyb();

      default boolean bjlipwsdhmnfcoifxjz() {
         return true;
      }

      default boolean bgwhwihbukxgcmfkmlw(E var1, Object var2) {
         return this.bjlipwsdhmnfcoifxjz();
      }

      boolean bvdpwmeksstpuskuqac(R var1);

      boolean bdmvtagzavpyabgrtov(R var1);

      boolean bprnrggxkjavxdbroxw(R var1);

      void bkctflqpmnptkckehdv(R var1, Runnable var2);

      void bkctflqpmnptkckehdv(R var1, Runnable var2, long var3);

      void bsxubcxqdnuuobulofm(R var1, E var2);

      void bmxhdmsyyewusypwexs(R var1);

      void bfxqezogxjgsojjjzvw(R var1, List<E> var2);

      void bucoluonrhhcgfjnzzy(boolean var1);
   }
}
