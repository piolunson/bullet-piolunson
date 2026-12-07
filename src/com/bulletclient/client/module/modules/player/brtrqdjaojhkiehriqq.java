package com.bulletclient.client.module.modules.player;

import com.bulletclient.client.module.modules.combat.bhchzcpptyvoksmewkr;
import com.bulletclient.client.util.bficlnrxisjppaayhil;
import com.bulletclient.client.util.bmzoigbiecumonpxmfm;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.bwxijxppfvdbiqososj;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_490;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;

public final class brtrqdjaojhkiehriqq extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static brtrqdjaojhkiehriqq brbefbbbjkjazhloumu;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqyesvbxcgamsurxpwj = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Hotbar", "hotbar_slots", 511.0, 0.0, 511.0, true, 1.0)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw blgszddeyljwfqsbqdh = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Refill", "One Random", "One Random", "All Empty"),
      () -> this.bqyesvbxcgamsurxpwj.bgchnprwtirmjdwzuhn() == 511
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsodxzfwssfbeimsiay = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Refill Delay (ms)", 200.0, 50.0, 1000.0, true, 50.0)
   );
   private final List<brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv> btmyufqwycplerlaagu = new ArrayList(9);
   private WeakReference<class_490> bkyszutqdskxurlqldj = new WeakReference(null);
   private long brlyneuvgannqjodkof;
   private brtrqdjaojhkiehriqq.benumylyzzmtucdkghr boesqjvmlwlvtbclmzz;
   private class_490 bganlwabakwuqsyimsm;
   private Object bdjceuibasseqtoklfr;
   private long bziuckgjhnkwlnuamrn;
   private long bfzbxiidtxleusojgur;
   private long bmalgipczwqqhurferh;
   private long bydpuviyjqbpggcrkqp;
   private long buyqyebxkuzdelyigcy;
   private int bnrobkroshavjyhqvwj;
   private long bqemobromqmdsxtgssv = -1L;
   private long bvenaeqfhxhgykdonsx = Long.MIN_VALUE;
   private int bcnvrcngmtgkbwouewg = -1;
   private class_1799 bxhodoagsjjsuwagqqr = class_1799.field_8037;
   private class_1799 bokjnqwypanntnzwitm = class_1799.field_8037;
   private boolean bzislwaqxypscecylth;
   private boolean bwcmhuhycvaubigvhwp;
   private String bnfiksxhvqhbkefhdec = "Open your inventory";

   public brtrqdjaojhkiehriqq() {
      super(
         "CartRefill",
         "Refill selected empty hotbar slots with TNT minecarts from the open inventory",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CART,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T1_INPUT
      );
      this.bqyesvbxcgamsurxpwj.bsyfbbcmziiejvzepzp(true);
      this.blgszddeyljwfqsbqdh.bsyfbbcmziiejvzepzp(true);
      brbefbbbjkjazhloumu = this;
   }

   @Override
   public String bdfnjbzvbabjyfsolbg() {
      return "InvCart";
   }

   public static boolean bfjaiivbrgrehccgryb() {
      return brbefbbbjkjazhloumu != null
         && brbefbbbjkjazhloumu.blnkycjhotsdbmeggss()
         && brbefbbbjkjazhloumu.bzislwaqxypscecylth
         && brbefbbbjkjazhloumu.bkctflqpmnptkckehdv(brbefbbbjkjazhloumu.boesqjvmlwlvtbclmzz);
   }

   public static void btfmionoxclyfeaudfd() {
      brtrqdjaojhkiehriqq var0 = brbefbbbjkjazhloumu;
      if (var0 != null && var0.blnkycjhotsdbmeggss() && !var0.bwcmhuhycvaubigvhwp && var0.bxlmatrogqhhngijwkl.field_1755 instanceof class_490 var1) {
         var0.bziuckgjhnkwlnuamrn++;
         var0.bydpuviyjqbpggcrkqp = System.nanoTime() / 1000000L + var0.bsodxzfwssfbeimsiay.bgchnprwtirmjdwzuhn();
         if (var0.bzislwaqxypscecylth) {
            var0.bganlwabakwuqsyimsm = var1;
            var0.bzislwaqxypscecylth = false;
            var0.bnfiksxhvqhbkefhdec = "Paused after inventory activity; reopen your inventory";
         }
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      if (this.bzislwaqxypscecylth && this.boesqjvmlwlvtbclmzz != null) {
         this.bganlwabakwuqsyimsm = this.boesqjvmlwlvtbclmzz.screen();
      } else {
         this.bganlwabakwuqsyimsm = null;
      }

      this.bzislwaqxypscecylth = false;
      this.boesqjvmlwlvtbclmzz = null;
      this.bdjceuibasseqtoklfr = null;
      this.btmyufqwycplerlaagu.clear();
      this.bkyszutqdskxurlqldj.clear();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bnfiksxhvqhbkefhdec;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      long var1 = System.nanoTime() / 1000000L;
      if (this.bdjceuibasseqtoklfr != this.bxlmatrogqhhngijwkl.field_1755) {
         this.bdjceuibasseqtoklfr = this.bxlmatrogqhhngijwkl.field_1755;
         this.bmalgipczwqqhurferh = var1;
         if (this.bganlwabakwuqsyimsm != this.bxlmatrogqhhngijwkl.field_1755) {
            this.bganlwabakwuqsyimsm = null;
         }

         this.bzislwaqxypscecylth = false;
         this.boesqjvmlwlvtbclmzz = null;
         this.bvenaeqfhxhgykdonsx = Long.MIN_VALUE;
      }

      if (!(this.bxlmatrogqhhngijwkl.field_1755 instanceof class_490 var3 && this.benumylyzzmtucdkghr(var3))) {
         this.bzislwaqxypscecylth = false;
         this.boesqjvmlwlvtbclmzz = null;
         this.bnfiksxhvqhbkefhdec = "Open your inventory with an empty cursor";
      } else if (this.bkctflqpmnptkckehdv(var3)) {
         if (this.bzislwaqxypscecylth) {
            this.bzasaihdbjxonxhsoky(var1);
         } else if (this.bganlwabakwuqsyimsm != var3) {
            if (this.bvenaeqfhxhgykdonsx != this.bxlmatrogqhhngijwkl.field_1724.field_6012) {
               this.bvenaeqfhxhgykdonsx = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
               if (this.bkivhawoezanwfpzwdf()) {
                  this.bnfiksxhvqhbkefhdec = "Waiting for the current item or inventory action";
               } else if (var1 - this.bmalgipczwqqhurferh >= this.bsodxzfwssfbeimsiay.bgchnprwtirmjdwzuhn() && var1 >= this.bydpuviyjqbpggcrkqp) {
                  int var7 = this.bympzvcuspzocvlzgqy();
                  if (var7 >= 0) {
                     int var5 = -1;

                     for (int var6 = 9; var6 <= 35; var6++) {
                        if (this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var6).method_31574(class_1802.field_8069)) {
                           var5 = var6;
                           break;
                        }
                     }

                     if (var5 < 0) {
                        this.bnfiksxhvqhbkefhdec = "No TNT minecart in your main inventory";
                     } else {
                        this.bkctflqpmnptkckehdv(var3, var5, var7, var1);
                     }
                  }
               } else {
                  this.bnfiksxhvqhbkefhdec = "Waiting for refill delay";
               }
            }
         }
      }
   }

   private int bympzvcuspzocvlzgqy() {
      class_1661 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
      int var2 = this.bqyesvbxcgamsurxpwj.bgchnprwtirmjdwzuhn();
      if (var2 == 511 && !this.blgszddeyljwfqsbqdh.bzasaihdbjxonxhsoky("All Empty")) {
         int[] var7 = new int[9];
         int var4 = 0;

         for (int var5 = 0; var5 < 9; var5++) {
            class_1799 var6 = var1.method_5438(var5);
            if (var6.method_31574(class_1802.field_8069)) {
               this.bnfiksxhvqhbkefhdec = "A TNT minecart is already on your hotbar";
               return -1;
            }

            if (var6.method_7960()) {
               var7[var4++] = var5;
            }
         }

         if (var4 > 0) {
            return var7[this.bxlmatrogqhhngijwkl.field_1724.method_59922().method_43048(var4)];
         } else {
            this.bnfiksxhvqhbkefhdec = "Your hotbar is full";
            return -1;
         }
      } else {
         int var3 = bficlnrxisjppaayhil.benumylyzzmtucdkghr(var2, var1x -> var1.method_5438(var1x).method_7960());
         if (var3 < 0) {
            this.bnfiksxhvqhbkefhdec = var2 == 0 ? "Choose a hotbar slot" : "Waiting for an empty selected hotbar slot";
         }

         return var3;
      }
   }

   private void bkctflqpmnptkckehdv(class_490 var1, int var2, int var3, long var4) {
      if (this.bkctflqpmnptkckehdv(var1)) {
         this.boesqjvmlwlvtbclmzz = new brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(
            this.bxlmatrogqhhngijwkl.field_1724,
            this.bxlmatrogqhhngijwkl.field_1687,
            this.bxlmatrogqhhngijwkl.field_1761,
            this.bxlmatrogqhhngijwkl.method_1562(),
            var1,
            this.bxlmatrogqhhngijwkl.field_1724.field_7498,
            var3,
            this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
         );
         this.bcnvrcngmtgkbwouewg = var2;
         this.bxhodoagsjjsuwagqqr = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2).method_7972();
         this.bokjnqwypanntnzwitm = this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_7972();
         this.bfzbxiidtxleusojgur = this.bziuckgjhnkwlnuamrn;
         this.bqemobromqmdsxtgssv = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687);
         if (this.bqemobromqmdsxtgssv >= 0L && this.bkctflqpmnptkckehdv(this.boesqjvmlwlvtbclmzz) && this.bmmkgxmjvlxlvmqsszn(var2, var3)) {
            this.bzislwaqxypscecylth = true;
            this.bnrobkroshavjyhqvwj = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
            this.buyqyebxkuzdelyigcy = var4 + Math.clamp(50L + this.bwgihyxitvepcmmembh(), 100L, 500L);
            this.bydpuviyjqbpggcrkqp = var4 + this.bsodxzfwssfbeimsiay.bgchnprwtirmjdwzuhn();
            this.bwcmhuhycvaubigvhwp = true;

            label51: {
               try {
                  this.bxlmatrogqhhngijwkl
                     .field_1761
                     .method_2906(this.boesqjvmlwlvtbclmzz.menu().field_7763, var2, var3, class_1713.field_7791, this.bxlmatrogqhhngijwkl.field_1724);
                  break label51;
               } catch (RuntimeException var10) {
                  this.bagrdiehfoleyifnkvk("Native refill could not be completed");
               } finally {
                  this.bwcmhuhycvaubigvhwp = false;
               }

               return;
            }

            if (!this.bauozixsmtcrxafjixr()) {
               this.bagrdiehfoleyifnkvk("Native refill was refused or inventory changed");
            } else {
               this.bnfiksxhvqhbkefhdec = "Checking the refill";
            }
         } else {
            this.bagrdiehfoleyifnkvk("Inventory context changed");
         }
      }
   }

   private void bzasaihdbjxonxhsoky(long var1) {
      if (!this.bkctflqpmnptkckehdv(this.boesqjvmlwlvtbclmzz)
         || this.bkivhawoezanwfpzwdf()
         || this.bziuckgjhnkwlnuamrn != this.bfzbxiidtxleusojgur
         || !this.bauozixsmtcrxafjixr()) {
         this.bagrdiehfoleyifnkvk("Inventory changed during refill; reopen your inventory");
      } else if (this.bkctflqpmnptkckehdv(this.boesqjvmlwlvtbclmzz.screen())) {
         brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var3 = new brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(
            this.bcnvrcngmtgkbwouewg, this.boesqjvmlwlvtbclmzz.targetSlot(), this.bxhodoagsjjsuwagqqr, this.bqemobromqmdsxtgssv
         );
         if (this.bkctflqpmnptkckehdv(var3)) {
            this.bagrdiehfoleyifnkvk("Server corrected the refill; reopen your inventory");
         } else {
            boolean var4 = bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bqemobromqmdsxtgssv,
               this.bcnvrcngmtgkbwouewg,
               class_1799.field_8037,
               bwxijxppfvdbiqososj.bzrspmuxkuhgbdloskz(var3.target()),
               this.bxhodoagsjjsuwagqqr
            );
            if (var4 || var1 >= this.buyqyebxkuzdelyigcy && this.bxlmatrogqhhngijwkl.field_1724.field_6012 != this.bnrobkroshavjyhqvwj) {
               this.btmyufqwycplerlaagu.add(var3);
               this.bzislwaqxypscecylth = false;
               this.bnfiksxhvqhbkefhdec = var4 ? "TNT minecart refill confirmed by server" : "TNT minecart moved";
            }
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(class_490 var1) {
      if (this.bkyszutqdskxurlqldj.get() != var1) {
         this.bkyszutqdskxurlqldj = new WeakReference(var1);
         this.btmyufqwycplerlaagu.clear();
         this.brlyneuvgannqjodkof = this.bziuckgjhnkwlnuamrn;
      }

      if (this.bganlwabakwuqsyimsm == var1) {
         return true;
      } else {
         boolean var2 = this.bziuckgjhnkwlnuamrn != this.brlyneuvgannqjodkof;
         this.brlyneuvgannqjodkof = this.bziuckgjhnkwlnuamrn;
         class_1661 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
         Iterator var4 = this.btmyufqwycplerlaagu.iterator();

         while (var4.hasNext()) {
            brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var5 = (brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv)var4.next();
            boolean var6 = var3.method_5438(var5.source()).method_7960() && class_1799.method_7973(var3.method_5438(var5.target()), var5.cart());
            if (this.bkctflqpmnptkckehdv(var5) || !var6 && !var2) {
               this.bagrdiehfoleyifnkvk("Inventory corrected after refill; reopen your inventory");
               return false;
            }

            if (!var6) {
               var4.remove();
            }
         }

         return true;
      }
   }

   private boolean bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var1) {
      return bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1.receiptMark(), var1.source(), var1.cart()
         )
         || bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(
            this.bxlmatrogqhhngijwkl.field_1724,
            this.bxlmatrogqhhngijwkl.field_1687,
            var1.receiptMark(),
            bwxijxppfvdbiqososj.bzrspmuxkuhgbdloskz(var1.target()),
            class_1799.field_8037
         );
   }

   private boolean bmmkgxmjvlxlvmqsszn(int var1, int var2) {
      int var3 = bwxijxppfvdbiqososj.bzrspmuxkuhgbdloskz(var2);
      if (bwxijxppfvdbiqososj.bnqzpnptqapaitarjbr(var1) && var3 >= 0 && this.boesqjvmlwlvtbclmzz.menu().field_7761.size() > var3) {
         class_1735 var4 = (class_1735)this.boesqjvmlwlvtbclmzz.menu().field_7761.get(var1);
         class_1735 var5 = (class_1735)this.boesqjvmlwlvtbclmzz.menu().field_7761.get(var3);
         return var4.field_7871 == this.bxlmatrogqhhngijwkl.field_1724.method_31548()
            && var4.method_34266() == var1
            && var5.field_7871 == this.bxlmatrogqhhngijwkl.field_1724.method_31548()
            && var5.method_34266() == var2
            && class_1799.method_7973(var4.method_7677(), this.bxhodoagsjjsuwagqqr)
            && var5.method_7677().method_7960();
      } else {
         return false;
      }
   }

   private boolean bauozixsmtcrxafjixr() {
      return this.bkctflqpmnptkckehdv(this.boesqjvmlwlvtbclmzz)
         && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(this.bcnvrcngmtgkbwouewg).method_7960()
         && class_1799.method_7973(
            this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(this.boesqjvmlwlvtbclmzz.targetSlot()), this.bxhodoagsjjsuwagqqr
         )
         && class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_6079(), this.bokjnqwypanntnzwitm);
   }

   private boolean benumylyzzmtucdkghr(class_490 var1) {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && var1.method_17577() == this.bxlmatrogqhhngijwkl.field_1724.field_7498
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.bxlmatrogqhhngijwkl.field_1724.field_7498
         && this.bxlmatrogqhhngijwkl.field_1724.field_7498.method_34255().method_7960()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5765();
   }

   private boolean bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var1) {
      return var1 != null
         && this.bxlmatrogqhhngijwkl.field_1724 == var1.player()
         && this.bxlmatrogqhhngijwkl.field_1687 == var1.level()
         && this.bxlmatrogqhhngijwkl.field_1761 == var1.gameMode()
         && this.bxlmatrogqhhngijwkl.method_1562() == var1.connection()
         && this.bxlmatrogqhhngijwkl.field_1755 == var1.screen()
         && this.benumylyzzmtucdkghr(var1.screen())
         && this.bxlmatrogqhhngijwkl.field_1724.field_7498 == var1.menu()
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == var1.menu()
         && bficlnrxisjppaayhil.bcebykedvxwksxbvczp(this.bqyesvbxcgamsurxpwj.bgchnprwtirmjdwzuhn(), var1.targetSlot())
         && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == var1.selectedSlot();
   }

   private boolean bkivhawoezanwfpzwdf() {
      bvvjsfohvxmiundfxqx var1 = bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb() || var1 != null && var1.bykvcgbspnnsftomkng() || bhchzcpptyvoksmewkr.bfjaiivbrgrehccgryb()) {
         return true;
      } else if (!briqjsvflebwnawlima.bwpafkljuwyhygpojzm() && !bqvfnbleutdmpguxhqn.bgafwcsukwxkllegmpn()) {
         com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw var2 = com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw.bygtulsjgbsqftvtjzq();
         return var2 != null
            && (
               var2.busdwrbbhssrwpltfkl()
                  || var2.blnkycjhotsdbmeggss()
                     && (
                        !com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw.bmmkgxmjvlxlvmqsszn(this.bxlmatrogqhhngijwkl.field_1724)
                           || this.bxlmatrogqhhngijwkl.field_1724.method_60478().method_1027() > 4.0E-4
                           || this.bxlmatrogqhhngijwkl.field_1724.method_5624()
                     )
            );
      } else {
         return true;
      }
   }

   private int bwgihyxitvepcmmembh() {
      class_640 var1 = this.bxlmatrogqhhngijwkl.method_1562() != null && this.bxlmatrogqhhngijwkl.field_1724 != null
         ? this.bxlmatrogqhhngijwkl.method_1562().method_2871(this.bxlmatrogqhhngijwkl.field_1724.method_5667())
         : null;
      return var1 == null ? 0 : Math.max(0, var1.method_2959());
   }

   private void bagrdiehfoleyifnkvk(String var1) {
      this.bzislwaqxypscecylth = false;
      if (this.boesqjvmlwlvtbclmzz != null) {
         this.bganlwabakwuqsyimsm = this.boesqjvmlwlvtbclmzz.screen();
      } else if (this.bxlmatrogqhhngijwkl.field_1755 instanceof class_490 var2) {
         this.bganlwabakwuqsyimsm = var2;
      }

      this.bnfiksxhvqhbkefhdec = var1;
   }

   private record benumylyzzmtucdkghr(
      class_746 player, class_638 level, class_636 gameMode, class_634 connection, class_490 screen, class_1723 menu, int targetSlot, int selectedSlot
   ) {
   }

   private record bkctflqpmnptkckehdv(int source, int target, class_1799 cart, long receiptMark) {
   }
}
