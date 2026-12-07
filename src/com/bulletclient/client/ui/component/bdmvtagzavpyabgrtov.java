package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bkqwgsrictoqtiazwbn;
import com.bulletclient.client.ui.blklinadntqrwjehngz;
import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.bpywisneejwqpwojmfi;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bwhkeubfxxvlrrnioru;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.ui.bxqaqxbggecehklvviz;
import com.bulletclient.client.util.bboeiojkcfzgqgycngt;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.lwjgl.glfw.GLFW;

public final class bdmvtagzavpyabgrtov extends bvgzgwrclrwtmyyzdmz {
   private final com.bulletclient.client.module.setting.bssjifcbliuubueddkh bjdvdusngnysgycotfn;
   private final Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> bahvwidrewyeoihcfef;
   private final Runnable btroleaevianyemrrbu;
   private final UnaryOperator<String> bpkfypdpzrgxzamerrz;
   private final bboeiojkcfzgqgycngt bntdqmpeqmsazvwfccq = new bboeiojkcfzgqgycngt();
   private boolean bdswrhqeryoaxretbyy;
   private boolean bzhkndmmbkjlwxupdht;
   private boolean buldgdkzimdpepwjkzx;
   private float bzvavuemnqzyfteddso = Float.NaN;
   private float btyelyovkyhdrmkqzex;
   private int bdkcyvtfndylczspiqg = -1;
   private int boxunkjfstqwteqdxwb;
   private int blfemcklhmjcsrynwmc;
   private bpywisneejwqpwojmfi biqilgmafoqtoaycccp;
   private int bjdytrrnbquchfxdgbk;
   private int bezahaytfdtqwkwbeox;
   private double boceofhnpkpkdyhjmet;
   private double bbsyzffjvmfwbhpuouu;
   private bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv birhffrdgapnnhokyxb = bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UNRESOLVED;

   public bdmvtagzavpyabgrtov(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1, Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> var2) {
      this(var1, var2, () -> {});
   }

   public bdmvtagzavpyabgrtov(
      com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1, Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> var2, Runnable var3
   ) {
      this(var1, var2, var3, UnaryOperator.identity());
   }

   public bdmvtagzavpyabgrtov(
      com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1,
      Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> var2,
      Runnable var3,
      UnaryOperator<String> var4
   ) {
      this.bjdvdusngnysgycotfn = var1;
      this.bahvwidrewyeoihcfef = var2;
      this.btroleaevianyemrrbu = var3;
      this.bpkfypdpzrgxzamerrz = var4;
   }

   @Override
   protected com.bulletclient.client.module.setting.bssjifcbliuubueddkh baglgqsvrgymlpkjrmm() {
      return this.bjdvdusngnysgycotfn;
   }

   private int row() {
      return bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv((bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw)this.bahvwidrewyeoihcfef.get());
   }

   private boolean bommwdpovazjvazlbxa() {
      return this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq
         || this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      if (this.bdswrhqeryoaxretbyy && bxvijvaqvhefruntrzu() != this) {
         this.bdswrhqeryoaxretbyy = false;
      }

      if (this.biqilgmafoqtoaycccp != null && bxvijvaqvhefruntrzu() != this) {
         this.biqilgmafoqtoaycccp = null;
      }

      return this.bommwdpovazjvazlbxa()
         ? this.row() + 22
         : this.row()
            + (
               this.bdswrhqeryoaxretbyy && this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var1
                  ? 4 + var1.bvgkcivcsphmfabycgo().length * this.row()
                  : 0
            );
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      int var2 = 110;
      if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var3) {
         for (String var7 : var3.bvgkcivcsphmfabycgo()) {
            var2 = Math.max(var2, var1.method_1727((String)this.bpkfypdpzrgxzamerrz.apply(var7)) + 24);
         }
      }

      return this.bommwdpovazjvazlbxa()
         ? Math.max(316, var1.method_1727(blklinadntqrwjehngz.btktsyzjpevueiiqpxe(this.bjdvdusngnysgycotfn)) + this.btewvctgzwuxdhjclwb(var1) + 34)
         : Math.max(316, Math.max(var2 * 2 + 32, var1.method_1727(blklinadntqrwjehngz.btktsyzjpevueiiqpxe(this.bjdvdusngnysgycotfn)) + var2 + 28));
   }

   private int btewvctgzwuxdhjclwb(class_327 var1) {
      int var2 = Math.max(
         var1.method_1727(bvkwmhzeisgjkjysjrl.bmxhdmsyyewusypwexs(this.bniyfvtjfgaytzckire())),
         var1.method_1727(bvkwmhzeisgjkjysjrl.bmxhdmsyyewusypwexs(this.bfmudflxgnjigtmnbdm()))
      );
      int var3 = Math.max(64, Math.min(this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz ? 100 : 132, var2 + 16));
      return this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz ? var3 * 2 + 12 : var3;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      int var5 = this.row();
      int var6 = bvkwmhzeisgjkjysjrl.benumylyzzmtucdkghr((bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw)this.bahvwidrewyeoihcfef.get());
      int var7 = this.y + (var5 - var6) / 2;
      this.blfemcklhmjcsrynwmc = this.bommwdpovazjvazlbxa()
         ? this.btewvctgzwuxdhjclwb(var2)
         : Math.min(this.bwubobsbbfussgcskut / 2, Math.max(106, this.bwubobsbbfussgcskut / 2 - 16));
      this.boxunkjfstqwteqdxwb = this.x + this.bwubobsbbfussgcskut - this.blfemcklhmjcsrynwmc - 2;
      boolean var8 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x, this.y, this.bwubobsbbfussgcskut, var5);
      this.btyelyovkyhdrmkqzex = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(this.btyelyovkyhdrmkqzex, var8 ? 1.0F : 0.0F, 300.0F);
      if (var8) {
         bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, this.x, this.y + 1, this.bwubobsbbfussgcskut, var5 - 2, false, true);
      }

      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
         var1, this.x + 4, this.y + this.bjwiiolnicrdwwyuetv() - 1, Math.max(1, this.bwubobsbbfussgcskut - 8), 1, bvkwmhzeisgjkjysjrl.bxktfcvzatnapwmxtet()
      );
      int var9 = this.x + 4;
      int var10 = this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw
         ? this.x + this.bwubobsbbfussgcskut - 34
         : this.boxunkjfstqwteqdxwb - 6;
      int var11 = bxqaqxbggecehklvviz.barmyywqevseuzkmjfd(
         this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw var12 && var12.bmwcsftxhkayxvxszyk() ? 1.0F : 0.0F,
         this.btyelyovkyhdrmkqzex
      );
      this.bfxqezogxjgsojjjzvw(
         var1, var2, blklinadntqrwjehngz.btktsyzjpevueiiqpxe(this.bjdvdusngnysgycotfn), var9, this.y, Math.max(1, var10 - var9), var5, var11
      );
      if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bkctflqpmnptkckehdv var27) {
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.boxunkjfstqwteqdxwb, var7, this.blfemcklhmjcsrynwmc, var6, false, var8);
         this.bfxqezogxjgsojjjzvw(
            var1,
            var2,
            var27.bkjoszxiendzkvgteks(),
            this.boxunkjfstqwteqdxwb + 8,
            var7,
            this.blfemcklhmjcsrynwmc - 16,
            var6,
            bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
         );
      } else if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw var28) {
         if (Float.isNaN(this.bzvavuemnqzyfteddso)) {
            this.bzvavuemnqzyfteddso = var28.bmwcsftxhkayxvxszyk() ? 1.0F : 0.0F;
         }

         this.bzvavuemnqzyfteddso = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(this.bzvavuemnqzyfteddso, var28.bmwcsftxhkayxvxszyk() ? 1.0F : 0.0F, 160.0F);
         bvkwmhzeisgjkjysjrl.bsxubcxqdnuuobulofm(
            var1, this.x + this.bwubobsbbfussgcskut - 30, this.y + (var5 - 14) / 2, this.bzvavuemnqzyfteddso, this.btyelyovkyhdrmkqzex
         );
      } else if (this.bommwdpovazjvazlbxa()) {
         this.bzkstwxwvmfnbzwwxya(var1, var2, var3, var4);
      } else if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var14) {
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.boxunkjfstqwteqdxwb, var7, this.blfemcklhmjcsrynwmc, var6, this.bdswrhqeryoaxretbyy, var8);
         this.bfxqezogxjgsojjjzvw(
            var1,
            var2,
            (String)this.bpkfypdpzrgxzamerrz.apply(var14.bftnhtyrririhlmzfns()),
            this.boxunkjfstqwteqdxwb + 8,
            var7,
            this.blfemcklhmjcsrynwmc - 26,
            var6,
            bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
         );
         bqvdvpmbaqjnapcphxm.benumylyzzmtucdkghr(
            var1, this.x + this.bwubobsbbfussgcskut - 13, var7 + var6 / 2 - 1, !this.bdswrhqeryoaxretbyy, bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
         if (this.bdswrhqeryoaxretbyy) {
            int var31 = this.y + var5 + 4;
            bkqwgsrictoqtiazwbn.bvgzgwrclrwtmyyzdmz(
               var1, this.boxunkjfstqwteqdxwb, var31, this.blfemcklhmjcsrynwmc, var14.bvgkcivcsphmfabycgo().length * var5, 10
            );

            for (String var21 : var14.bvgkcivcsphmfabycgo()) {
               boolean var22 = var14.bzasaihdbjxonxhsoky(var21);
               boolean var23 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.boxunkjfstqwteqdxwb, var31, this.blfemcklhmjcsrynwmc, var5);
               if (var22 || var23) {
                  bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, this.boxunkjfstqwteqdxwb + 2, var31 + 2, this.blfemcklhmjcsrynwmc - 4, var5 - 4, var22, var23);
               }

               this.bfxqezogxjgsojjjzvw(
                  var1,
                  var2,
                  (String)this.bpkfypdpzrgxzamerrz.apply(var21),
                  this.boxunkjfstqwteqdxwb + 8,
                  var31,
                  this.blfemcklhmjcsrynwmc - 16,
                  var5,
                  var22 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
               );
               var31 += var5;
            }
         }
      } else if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr var15) {
         boolean var33 = bxvijvaqvhefruntrzu() == this;
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.boxunkjfstqwteqdxwb, var7, this.blfemcklhmjcsrynwmc, var6, var33, var8);
         String var35 = var15.bftnhtyrririhlmzfns();
         if (this.bdkcyvtfndylczspiqg < 0 || this.bdkcyvtfndylczspiqg > var35.length()) {
            this.bdkcyvtfndylczspiqg = var35.length();
         }

         int var36 = Math.max(0, var2.method_1727(var35.substring(0, this.bdkcyvtfndylczspiqg)) - this.blfemcklhmjcsrynwmc + 18);
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, this.boxunkjfstqwteqdxwb + 5, var7 + 1, this.blfemcklhmjcsrynwmc - 10, var6 - 2);

         try {
            if (this.buldgdkzimdpepwjkzx && var33) {
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
                  var1,
                  this.boxunkjfstqwteqdxwb + 7 - var36,
                  var7 + 3,
                  var2.method_1727(var35),
                  var6 - 6,
                  bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.accent(), 0.4F)
               );
            }

            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
               var1,
               var2,
               var35,
               this.boxunkjfstqwteqdxwb + 7 - var36,
               bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var7, var6),
               bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
            );
            if (var33 && System.currentTimeMillis() / 500L % 2L == 0L) {
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
                  var1,
                  this.boxunkjfstqwteqdxwb + 7 + var2.method_1727(var35.substring(0, this.bdkcyvtfndylczspiqg)) - var36,
                  var7 + 4,
                  1,
                  var6 - 8,
                  bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
               );
            }
         } finally {
            bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
         }
      } else if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.benumylyzzmtucdkghr var16) {
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.boxunkjfstqwteqdxwb, var7, this.blfemcklhmjcsrynwmc, var6, false, var8);
         this.bfxqezogxjgsojjjzvw(
            var1,
            var2,
            "Edit list  ·  " + var16.bfiabldqeypceaupexb().size(),
            this.boxunkjfstqwteqdxwb + 8,
            var7,
            this.blfemcklhmjcsrynwmc - 16,
            var6,
            bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
         );
      }
   }

   private void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, String var3, int var4, int var5, int var6, int var7, int var8) {
      bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var4, var5, Math.max(1, var6), var7);

      try {
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var2, var3, var4, bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var5, var7), var8);
      } finally {
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      }
   }

   private double bniyfvtjfgaytzckire() {
      return this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var1
         ? var1.bltbyttwngqgzxowjpf()
         : ((com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz)this.bjdvdusngnysgycotfn).bltbyttwngqgzxowjpf();
   }

   private double bfmudflxgnjigtmnbdm() {
      return this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var1
         ? var1.bytteyvhngibwugnnoe()
         : ((com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz)this.bjdvdusngnysgycotfn).bytteyvhngibwugnnoe();
   }

   private double biwzzcptwarlwsbpttu(double var1) {
      return Math.max(0.0, Math.min(1.0, (var1 - this.bniyfvtjfgaytzckire()) / Math.max(1.0E-9, this.bfmudflxgnjigtmnbdm() - this.bniyfvtjfgaytzckire())));
   }

   private int boyyoypomlenmpomgdg() {
      return Math.max(1, this.bwubobsbbfussgcskut - 16);
   }

   private double bdleevxvshvexibubff(int var1) {
      return ((double)var1 - this.x - 8.0) / this.boyyoypomlenmpomgdg();
   }

   private double biqpjuekgrglvqebftg(int var1) {
      return Math.max(0.0, Math.min(1.0, this.bbsyzffjvmfwbhpuouu + (this.bdleevxvshvexibubff(var1) - this.boceofhnpkpkdyhjmet)));
   }

   private void bzkstwxwvmfnbzwwxya(class_332 var1, class_327 var2, int var3, int var4) {
      double var5;
      double var7;
      if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var9) {
         var5 = 0.0;
         var7 = this.biwzzcptwarlwsbpttu(var9.bhjfvyxsgudcgswdbor());
         this.bkctflqpmnptkckehdv(var1, var2, this.boxunkjfstqwteqdxwb, this.blfemcklhmjcsrynwmc, 0, var9.bhjfvyxsgudcgswdbor(), var3, var4);
      } else {
         com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz var14 = (com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz)this.bjdvdusngnysgycotfn;
         var5 = this.biwzzcptwarlwsbpttu(var14.bssqwvmfvyzmqkwuelc());
         var7 = this.biwzzcptwarlwsbpttu(var14.bvxiifkhmtbttqinsio());
         int var11 = (this.blfemcklhmjcsrynwmc - 12) / 2;
         this.bkctflqpmnptkckehdv(var1, var2, this.boxunkjfstqwteqdxwb, var11, 0, var14.bssqwvmfvyzmqkwuelc(), var3, var4);
         this.bkctflqpmnptkckehdv(var1, var2, this.boxunkjfstqwteqdxwb + var11 + 12, var11, 1, var14.bvxiifkhmtbttqinsio(), var3, var4);
         bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(
            var1,
            var2,
            "–",
            this.boxunkjfstqwteqdxwb + var11,
            12,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.y, this.row()),
            bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
      }

      int var13 = this.y + this.row() + 10;
      int var15 = this.boyyoypomlenmpomgdg();
      int var16 = this.x + 8 + (int)Math.round(var5 * var15);
      int var12 = this.x + 8 + (int)Math.round(var7 * var15);
      bkqwgsrictoqtiazwbn.bvvjsfohvxmiundfxqx(var1, this.x + 8, var13, var15, var16, var12);
      if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz) {
         this.bfxqezogxjgsojjjzvw(var1, var16, var13, this.birhffrdgapnnhokyxb == bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.LOWER);
      }

      this.bfxqezogxjgsojjjzvw(var1, var12, var13, this.birhffrdgapnnhokyxb == bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UPPER);
   }

   private void bfxqezogxjgsojjjzvw(class_332 var1, int var2, int var3, boolean var4) {
      bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, var2, var3, this.bzhkndmmbkjlwxupdht && var4);
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, int var3, int var4, int var5, double var6, int var8, int var9) {
      int var10 = bvkwmhzeisgjkjysjrl.benumylyzzmtucdkghr((bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw)this.bahvwidrewyeoihcfef.get());
      int var11 = this.y + (this.row() - var10) / 2;
      boolean var12 = this.biqilgmafoqtoaycccp != null && this.bjdytrrnbquchfxdgbk == var5 && bxvijvaqvhefruntrzu() == this;
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var1, var3, var11, var4, var10, var12, bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var8, var9, var3, var11, var4, var10)
      );
      String var13 = var12 ? this.biqilgmafoqtoaycccp.text() : this.bkctflqpmnptkckehdv(var2, var6, var4 - 14);
      int var14 = var3 + var4 - 7 - var2.method_1727(var13);
      if (var12) {
         var14 = var3 + 7 - Math.max(0, var2.method_1727(var13.substring(0, this.biqilgmafoqtoaycccp.cursor())) - var4 + 16);
      }

      bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var3 + 5, var11 + 1, Math.max(1, var4 - 10), var10 - 2);

      try {
         if (var12 && this.biqilgmafoqtoaycccp.bvzigecywptlidcilsh()) {
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
               var1, var14, var11 + 3, var2.method_1727(var13), var10 - 6, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.accent(), 0.4F)
            );
         }

         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1, var2, var13, var14, bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var11, var10), bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
         );
         if (var12 && System.currentTimeMillis() / 500L % 2L == 0L) {
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
               var1,
               var14 + var2.method_1727(var13.substring(0, this.biqilgmafoqtoaycccp.cursor())),
               var11 + 4,
               1,
               var10 - 8,
               bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
            );
         }
      } finally {
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      }

      if (var12 && this.biqilgmafoqtoaycccp.biuazpecvoazcegdzjt() == null) {
         bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var1, var3, var11, var4, var10, -1542024);
      }
   }

   private String bkctflqpmnptkckehdv(class_327 var1, double var2, int var4) {
      for (int var5 = 7; var5 > 1; var5--) {
         String var6 = bpywisneejwqpwojmfi.bkctflqpmnptkckehdv(var2, var5);
         if (var1.method_1727(var6) <= var4) {
            return var6;
         }
      }

      return bpywisneejwqpwojmfi.bkctflqpmnptkckehdv(var2, 1);
   }

   private void bbyqkpbgykuxfyclqxa(int var1) {
      if (this.biqilgmafoqtoaycccp != null) {
         bkctflqpmnptkckehdv(this);
         if (this.bjdytrrnbquchfxdgbk == var1 || !this.bnfnrdgifoftvunezqx()) {
            return;
         }
      }

      this.bjdytrrnbquchfxdgbk = var1;
      double var2 = this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var4
         ? var4.bhjfvyxsgudcgswdbor()
         : (
            var1 == 0
               ? ((com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz)this.bjdvdusngnysgycotfn).bssqwvmfvyzmqkwuelc()
               : ((com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz)this.bjdvdusngnysgycotfn).bvxiifkhmtbttqinsio()
         );
      this.biqilgmafoqtoaycccp = new bpywisneejwqpwojmfi(var2);
      this.bjuvotlyyzjjymyspgr();
      bkctflqpmnptkckehdv(this);
   }

   private boolean bnfnrdgifoftvunezqx() {
      Double var1 = this.biqilgmafoqtoaycccp.biuazpecvoazcegdzjt();
      if (var1 == null) {
         return false;
      } else {
         if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var2) {
            var2.bvgzgwrclrwtmyyzdmz(var1);
         } else if (this.bjdytrrnbquchfxdgbk == 0) {
            ((com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz)this.bjdvdusngnysgycotfn).bobwzwehhhdsnmvhjhg(var1);
         } else {
            ((com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz)this.bjdvdusngnysgycotfn).btaomodwytqnozbssan(var1);
         }

         this.btroleaevianyemrrbu.run();
         this.biqilgmafoqtoaycccp = null;
         bzsivlwhapknimpxakl();
         return true;
      }
   }

   private void bvhdjmsvuhqqcqkrway(int var1) {
      this.biqilgmafoqtoaycccp = null;
      bzsivlwhapknimpxakl();
      double var2 = this.bdleevxvshvexibubff(var1);
      double var4 = this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz var6
         ? this.biwzzcptwarlwsbpttu(var6.bssqwvmfvyzmqkwuelc())
         : this.biwzzcptwarlwsbpttu(((com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq)this.bjdvdusngnysgycotfn).bhjfvyxsgudcgswdbor());
      double var11 = this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz var8
         ? this.biwzzcptwarlwsbpttu(var8.bvxiifkhmtbttqinsio())
         : var4;
      double var12 = Math.abs(var2 - var11) <= Math.abs(var2 - var4) ? var11 : var4;
      boolean var10 = Math.abs(var2 - var12) * this.boyyoypomlenmpomgdg() <= 8.0;
      this.boceofhnpkpkdyhjmet = var2;
      this.bbsyzffjvmfwbhpuouu = var10 ? var12 : var2;
      this.bezahaytfdtqwkwbeox = var1;
      this.bzhkndmmbkjlwxupdht = true;
      if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz) {
         this.bntdqmpeqmsazvwfccq.bmxhdmsyyewusypwexs(var10 ? var12 : Math.max(0.0, Math.min(1.0, var2)), var4, var11);
         this.birhffrdgapnnhokyxb = var4 == var11
            ? bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UNRESOLVED
            : (var12 == var4 ? bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.LOWER : bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UPPER);
      } else {
         this.birhffrdgapnnhokyxb = bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UPPER;
      }

      if (!var10) {
         this.bfdyfdhtikbsjqxdjlj(var1);
      }
   }

   private boolean byulykeufmoxkldhaiw(int var1) {
      if (this.biqilgmafoqtoaycccp == null) {
         return true;
      } else if (var1 == 256) {
         this.biqilgmafoqtoaycccp = null;
         bzsivlwhapknimpxakl();
         return true;
      } else if (var1 != 257 && var1 != 335) {
         if (bdlrbfksaqgarvwrrrp() && var1 == 65) {
            this.biqilgmafoqtoaycccp.bbuqktkclxagzmeyilg();
         } else if (bdlrbfksaqgarvwrrrp() && var1 == 67) {
            try {
               Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(this.biqilgmafoqtoaycccp.text()), null);
            } catch (Exception var5) {
            }
         } else if (bdlrbfksaqgarvwrrrp() && var1 == 86) {
            try {
               if (Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor) instanceof String var3) {
                  this.biqilgmafoqtoaycccp.bjofgnzdvnlhkoztyzp(var3);
               }
            } catch (Exception var4) {
            }
         } else if (var1 == 259) {
            this.biqilgmafoqtoaycccp.bldegecbxudljpwtbpk();
         } else if (var1 == 261) {
            this.biqilgmafoqtoaycccp.bgsofdcdvofzapskpmt();
         } else if (var1 == 263) {
            this.biqilgmafoqtoaycccp.bqqskccpiuephvreadb();
         } else if (var1 == 262) {
            this.biqilgmafoqtoaycccp.bbucintuejatbvjnwyp();
         } else if (var1 == 268) {
            this.biqilgmafoqtoaycccp.bixovsmsgggwrlpvlrt();
         } else if (var1 == 269) {
            this.biqilgmafoqtoaycccp.bgouqhcggbvykbsyhaa();
         }

         return true;
      } else {
         this.bnfnrdgifoftvunezqx();
         return true;
      }
   }

   @Override
   public boolean bdmvtagzavpyabgrtov(int var1, int var2, int var3) {
      if (var3 == 1 && this.bommwdpovazjvazlbxa() && this.byujcccqxqocacdifvs() && this.bdratrbhkavtflktchi(var1, var2)) {
         this.biqilgmafoqtoaycccp = null;
         bzsivlwhapknimpxakl();
      }

      boolean var4 = super.bdmvtagzavpyabgrtov(var1, var2, var3);
      if (var4) {
         this.btroleaevianyemrrbu.run();
      }

      return var4;
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 != 0) {
         return true;
      } else {
         if (this.bommwdpovazjvazlbxa()) {
            if (var2 < this.y + this.row() - 1) {
               int var9 = bvkwmhzeisgjkjysjrl.benumylyzzmtucdkghr((bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw)this.bahvwidrewyeoihcfef.get());
               int var10 = this.y + (this.row() - var9) / 2;
               if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz) {
                  int var11 = (this.blfemcklhmjcsrynwmc - 12) / 2;
                  if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.boxunkjfstqwteqdxwb, var10, var11, var9)) {
                     this.bbyqkpbgykuxfyclqxa(0);
                  } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.boxunkjfstqwteqdxwb + var11 + 12, var10, var11, var9)) {
                     this.bbyqkpbgykuxfyclqxa(1);
                  }
               } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.boxunkjfstqwteqdxwb, var10, this.blfemcklhmjcsrynwmc, var9)) {
                  this.bbyqkpbgykuxfyclqxa(0);
               }

               return true;
            }

            this.bvhdjmsvuhqqcqkrway(var1);
         } else if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bkctflqpmnptkckehdv var4) {
            bzsivlwhapknimpxakl();
            bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
            var4.byymbvofsdiaiafxucy();
         } else if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw var5) {
            var5.bcrjzecsrhrdfmjliwi();
            bmwotcneisoiblmrzis.tick();
         } else if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var6) {
            if (this.bdswrhqeryoaxretbyy && var2 >= this.y + this.row() + 4 && var1 >= this.boxunkjfstqwteqdxwb) {
               int var15 = (var2 - this.y - this.row() - 4) / this.row();
               if (var15 < var6.bvgkcivcsphmfabycgo().length) {
                  var6.bxlrbwggitbjmynjyzm(var6.bvgkcivcsphmfabycgo()[var15]);
               }

               this.bdswrhqeryoaxretbyy = false;
               bzsivlwhapknimpxakl();
            } else {
               this.bdswrhqeryoaxretbyy = !this.bdswrhqeryoaxretbyy;
               if (this.bdswrhqeryoaxretbyy) {
                  bkctflqpmnptkckehdv(this);
               }
            }

            bmwotcneisoiblmrzis.tick();
         } else if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr var7) {
            bkctflqpmnptkckehdv(this);
            this.buldgdkzimdpepwjkzx = false;
            this.bdkcyvtfndylczspiqg = var7.bftnhtyrririhlmzfns().length();
         } else if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.benumylyzzmtucdkghr var8) {
            this.bjuvotlyyzjjymyspgr();
            class_310.method_1551().method_1507(new com.bulletclient.client.ui.bgwhwihbukxgcmfkmlw(var8));
         }

         return true;
      }
   }

   private void bfdyfdhtikbsjqxdjlj(int var1) {
      if (this.bzhkndmmbkjlwxupdht && this.byujcccqxqocacdifvs()) {
         this.btroleaevianyemrrbu.run();
         double var2 = this.bniyfvtjfgaytzckire() + this.biqpjuekgrglvqebftg(var1) * (this.bfmudflxgnjigtmnbdm() - this.bniyfvtjfgaytzckire());
         if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var4) {
            var4.bvgzgwrclrwtmyyzdmz(var2);
         } else if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz var5) {
            this.birhffrdgapnnhokyxb = this.bntdqmpeqmsazvwfccq.baujssbvnzajnkdgfwt(this.biqpjuekgrglvqebftg(var1));
            switch (this.birhffrdgapnnhokyxb) {
               case LOWER:
                  var5.bobwzwehhhdsnmvhjhg(var2);
                  break;
               case UPPER:
                  var5.btaomodwytqnozbssan(var2);
               case UNRESOLVED:
            }
         }
      }
   }

   @Override
   public void bgwhohbsujpuiemlvcw(int var1, int var2) {
      if (this.bzhkndmmbkjlwxupdht) {
         if (var1 == this.bezahaytfdtqwkwbeox) {
            if (this.byujcccqxqocacdifvs()) {
               this.btroleaevianyemrrbu.run();
            }
         } else {
            this.bezahaytfdtqwkwbeox = var1;
            this.bfdyfdhtikbsjqxdjlj(var1);
         }
      }
   }

   @Override
   public void bjuvotlyyzjjymyspgr() {
      this.bzhkndmmbkjlwxupdht = false;
      this.boceofhnpkpkdyhjmet = this.bbsyzffjvmfwbhpuouu = 0.0;
      this.birhffrdgapnnhokyxb = bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UNRESOLVED;
      this.bntdqmpeqmsazvwfccq.bgouqhcggbvykbsyhaa();
   }

   public static boolean bdlrbfksaqgarvwrrrp() {
      long var0 = class_310.method_1551().method_22683().method_4490();
      return GLFW.glfwGetKey(var0, 341) == 1 || GLFW.glfwGetKey(var0, 345) == 1;
   }

   @Override
   public boolean bcyeaqzclempixplgps(int var1) {
      if (bxvijvaqvhefruntrzu() != this) {
         return false;
      } else if (!this.byujcccqxqocacdifvs()) {
         bzsivlwhapknimpxakl();
         return true;
      } else if (this.bommwdpovazjvazlbxa()) {
         return this.byulykeufmoxkldhaiw(var1);
      } else {
         this.btroleaevianyemrrbu.run();
         if (var1 != 256 && var1 != 257 && var1 != 335) {
            if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var8) {
               if (var1 != 264 && var1 != 262) {
                  if (var1 == 265 || var1 == 263) {
                     String[] var11 = var8.bvgkcivcsphmfabycgo();

                     for (int var12 = 0; var12 < var11.length; var12++) {
                        if (var11[var12].equals(var8.bftnhtyrririhlmzfns())) {
                           var8.bxlrbwggitbjmynjyzm(var11[(var12 + var11.length - 1) % var11.length]);
                           break;
                        }
                     }
                  }
               } else {
                  var8.bttayomqqdisfawluxa();
               }

               return true;
            } else if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr var2) {
               String var10 = var2.bftnhtyrririhlmzfns();
               this.bdkcyvtfndylczspiqg = Math.max(0, Math.min(this.bdkcyvtfndylczspiqg < 0 ? var10.length() : this.bdkcyvtfndylczspiqg, var10.length()));
               if (bdlrbfksaqgarvwrrrp() && var1 == 65) {
                  this.buldgdkzimdpepwjkzx = true;
                  return true;
               } else if (bdlrbfksaqgarvwrrrp() && var1 == 67) {
                  try {
                     Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(var10), null);
                  } catch (Exception var6) {
                  }

                  return true;
               } else if (bdlrbfksaqgarvwrrrp() && var1 == 86) {
                  try {
                     if (Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor) instanceof String var5) {
                        this.bkctflqpmnptkckehdv(var2, var5);
                     }
                  } catch (Exception var7) {
                  }

                  return true;
               } else {
                  if (var1 != 259 && var1 != 261) {
                     if (var1 == 263) {
                        this.bdkcyvtfndylczspiqg = Math.max(0, this.bdkcyvtfndylczspiqg - 1);
                        this.buldgdkzimdpepwjkzx = false;
                     } else if (var1 == 262) {
                        this.bdkcyvtfndylczspiqg = Math.min(var10.length(), this.bdkcyvtfndylczspiqg + 1);
                        this.buldgdkzimdpepwjkzx = false;
                     } else if (var1 == 268) {
                        this.bdkcyvtfndylczspiqg = 0;
                        this.buldgdkzimdpepwjkzx = false;
                     } else if (var1 == 269) {
                        this.bdkcyvtfndylczspiqg = var10.length();
                        this.buldgdkzimdpepwjkzx = false;
                     }
                  } else if (this.buldgdkzimdpepwjkzx) {
                     var2.bxlrbwggitbjmynjyzm("");
                     this.bdkcyvtfndylczspiqg = 0;
                     this.buldgdkzimdpepwjkzx = false;
                  } else if (var1 == 259 && this.bdkcyvtfndylczspiqg > 0) {
                     var2.bxlrbwggitbjmynjyzm(var10.substring(0, this.bdkcyvtfndylczspiqg - 1) + var10.substring(this.bdkcyvtfndylczspiqg));
                     this.bdkcyvtfndylczspiqg--;
                  } else if (var1 == 261 && this.bdkcyvtfndylczspiqg < var10.length()) {
                     var2.bxlrbwggitbjmynjyzm(var10.substring(0, this.bdkcyvtfndylczspiqg) + var10.substring(this.bdkcyvtfndylczspiqg + 1));
                  }

                  return true;
               }
            } else {
               return true;
            }
         } else {
            this.bdswrhqeryoaxretbyy = false;
            bzsivlwhapknimpxakl();
            return true;
         }
      }
   }

   private void bkctflqpmnptkckehdv(com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr var1, String var2) {
      String var3 = ((StringBuilder)var2.codePoints()
            .filter(var0 -> var0 >= 32 && var0 != 127)
            .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append))
         .toString();
      String var4 = this.buldgdkzimdpepwjkzx ? "" : var1.bftnhtyrririhlmzfns();
      int var5 = this.buldgdkzimdpepwjkzx ? 0 : Math.max(0, Math.min(this.bdkcyvtfndylczspiqg < 0 ? var4.length() : this.bdkcyvtfndylczspiqg, var4.length()));
      int var6 = Math.max(0, var1.bfhbngzmpyblyxhetmu() - var4.length());
      if (var3.length() > var6) {
         var3 = var3.substring(0, var6);
      }

      var1.bxlrbwggitbjmynjyzm(var4.substring(0, var5) + var3 + var4.substring(var5));
      this.bdkcyvtfndylczspiqg = var5 + var3.length();
      this.buldgdkzimdpepwjkzx = false;
   }

   @Override
   public boolean bemadpbezbjpanvlflj(String var1) {
      if (bxvijvaqvhefruntrzu() != this) {
         return false;
      } else if (this.bommwdpovazjvazlbxa()) {
         if (this.biqilgmafoqtoaycccp != null && this.byujcccqxqocacdifvs() && !bdlrbfksaqgarvwrrrp()) {
            this.biqilgmafoqtoaycccp.bjofgnzdvnlhkoztyzp(var1);
         }

         return true;
      } else {
         if (this.bjdvdusngnysgycotfn instanceof com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr var2
            && this.byujcccqxqocacdifvs()
            && !bdlrbfksaqgarvwrrrp()) {
            this.bkctflqpmnptkckehdv(var2, var1);
         }

         return true;
      }
   }
}
