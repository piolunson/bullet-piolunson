package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bkhrarxwflnakigjrqi;
import java.util.Locale;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3966;
import net.minecraft.class_640;

public class bszckwcugsbsuzhekpq extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   public static final double bvikeqqfbhhcdpzhkss = 3.0;
   public static final double bkngrkaadpparrzpgxq = 4.5;
   public static final double bnneprlrupbkvkfxngf = 6.0;
   public static final double bzcptrubxxmzgfvfzvx = 5.5;
   private static final double blmwbvaypessfybache = 1.0;
   private static final double bbuzvnqilfckulzoppg = 0.85;
   private static bszckwcugsbsuzhekpq bggscnvkkmkqmvvsljj;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhvvkrdngtxslvqnbvc;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvzgekpwvaxcyaavlwx;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blirmxjwcvptcmdntzn;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdaredkyzliukpvcosn;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmpaxewwllpppswxfmd;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzbukxyfhgdtsxoolfj;
   private class_1297 beyiwopjphyvmhofhem;
   private class_238 bvhntmqhihztkjgtxou;
   private long brlmwxclijzexyuzztk;
   private class_243 bkzaaigvhunbaetmviq;
   private double bcaciaxuxqlupiekfmk;
   private double bmhcdmnyrsojsrtmatw;

   public bszckwcugsbsuzhekpq() {
      super(
         "Reach",
         "Extends attack and interaction range",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T3_ILLEGAL
      );
      this.bxlrbwggitbjmynjyzm(72);
      bggscnvkkmkqmvvsljj = this;
      this.bhvvkrdngtxslvqnbvc = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Distance", 1.0, 0.0, 3.0, false, 0.1));
      this.bvzgekpwvaxcyaavlwx = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Blocks", false));
      this.blirmxjwcvptcmdntzn = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("No Ghost", true));
      this.bdaredkyzliukpvcosn = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Auto Limit", true), this.blirmxjwcvptcmdntzn::bmwcsftxhkayxvxszyk
      );
      this.bmpaxewwllpppswxfmd = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Server Limit", 3.0, 3.0, 6.0, false, 0.05),
         () -> this.blirmxjwcvptcmdntzn.bmwcsftxhkayxvxszyk() && !this.bdaredkyzliukpvcosn.bmwcsftxhkayxvxszyk()
      );
      this.bzbukxyfhgdtsxoolfj = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Margin", 0.15, 0.0, 0.5, false, 0.01), this.blirmxjwcvptcmdntzn::bmwcsftxhkayxvxszyk
      );
   }

   public static bszckwcugsbsuzhekpq bsddgkmuahrmzsmagyl() {
      return bggscnvkkmkqmvvsljj;
   }

   public double bgzxykhshyfoawffmvd() {
      return this.bhvvkrdngtxslvqnbvc.bhjfvyxsgudcgswdbor();
   }

   public void bjbuqboszjjecjhwvtr(double var1) {
      this.bhvvkrdngtxslvqnbvc.bvgzgwrclrwtmyyzdmz(var1);
   }

   public boolean bmqwzgozsgzhewnnzmp() {
      return this.bvzgekpwvaxcyaavlwx.bmwcsftxhkayxvxszyk();
   }

   public void bhvdvppnlbjgaonttre(boolean var1) {
      this.bvzgekpwvaxcyaavlwx.bdyoawrbljahdmcyqqi(var1);
   }

   public double blorhtribykspubplcx() {
      return Math.min(3.0 + this.bhvvkrdngtxslvqnbvc.bhjfvyxsgudcgswdbor(), 6.0);
   }

   public double bydefvcurfwwulznhcl() {
      return Math.min(4.5 + this.bhvvkrdngtxslvqnbvc.bhjfvyxsgudcgswdbor(), 5.5);
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      String var1 = this.blirmxjwcvptcmdntzn.bmwcsftxhkayxvxszyk()
         ? String.format(Locale.ROOT, "%.1f>%.2f", this.blorhtribykspubplcx(), this.bornucwaepknmtlcepd())
         : String.format(Locale.ROOT, "%.1f", this.blorhtribykspubplcx());
      return System.currentTimeMillis() - this.brlmwxclijzexyuzztk < 400L ? var1 + " !" : var1;
   }

   public void bpmncwejtnyifgfkynm() {
      this.brlmwxclijzexyuzztk = System.currentTimeMillis();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.beyiwopjphyvmhofhem = null;
      this.bvhntmqhihztkjgtxou = null;
      this.bkzaaigvhunbaetmviq = null;
      this.bcaciaxuxqlupiekfmk = 0.0;
      this.bmhcdmnyrsojsrtmatw = 0.0;
   }

   @Override
   public void bwuobihozjoggitclih() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         this.biocwigdpuyzvqpfthw();
         class_1297 var1 = this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var2 ? var2.method_17782() : null;
         if (var1 != this.beyiwopjphyvmhofhem) {
            this.beyiwopjphyvmhofhem = var1;
            this.bvhntmqhihztkjgtxou = null;
            this.bkzaaigvhunbaetmviq = null;
            this.bcaciaxuxqlupiekfmk = 0.0;
         }

         if (var1 != null) {
            class_238 var6 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var1);
            class_243 var7 = var6.method_1005();
            if (this.bkzaaigvhunbaetmviq != null) {
               double var4 = Math.min(var7.method_1022(this.bkzaaigvhunbaetmviq), 0.6);
               this.bcaciaxuxqlupiekfmk = this.bcaciaxuxqlupiekfmk + (var4 - this.bcaciaxuxqlupiekfmk) * 0.25;
            }

            this.bkzaaigvhunbaetmviq = var7;
            this.bvhntmqhihztkjgtxou = var6;
         }
      } else {
         this.beyiwopjphyvmhofhem = null;
         this.bvhntmqhihztkjgtxou = null;
      }
   }

   private void biocwigdpuyzvqpfthw() {
      class_640 var1 = this.bxlmatrogqhhngijwkl.field_1724.field_3944 == null
         ? null
         : this.bxlmatrogqhhngijwkl.field_1724.field_3944.method_2871(this.bxlmatrogqhhngijwkl.field_1724.method_5667());
      int var2 = var1 == null ? 0 : var1.method_2959();
      if (var2 <= 0) {
         this.bmhcdmnyrsojsrtmatw = 0.0;
      } else {
         this.bmhcdmnyrsojsrtmatw = var2 < this.bmhcdmnyrsojsrtmatw ? var2 : this.bmhcdmnyrsojsrtmatw * 0.85 + var2 * 0.15000000000000002;
      }
   }

   private double bwigfxidxuztwwyqvfb() {
      double var1 = Math.min(this.bmhcdmnyrsojsrtmatw, 400.0) / 50.0;
      return 3.0 + Math.min(this.bcaciaxuxqlupiekfmk * var1, 1.0);
   }

   public static boolean bibtpzeosqcslbgzcnv(class_1297 var0) {
      bszckwcugsbsuzhekpq var1 = bggscnvkkmkqmvvsljj;
      return var1 == null || !var1.blnkycjhotsdbmeggss() || var1.bxhalziuoxdqhqptgba(var0);
   }

   public boolean bxhalziuoxdqhqptgba(class_1297 var1) {
      if (!this.blirmxjwcvptcmdntzn.bmwcsftxhkayxvxszyk()) {
         return true;
      } else {
         return var1 != null && this.bxlmatrogqhhngijwkl.field_1724 != null ? this.blklinadntqrwjehngz(var1) <= this.bornucwaepknmtlcepd() : true;
      }
   }

   private double bornucwaepknmtlcepd() {
      double var1 = this.bdaredkyzliukpvcosn.bmwcsftxhkayxvxszyk() ? this.bwigfxidxuztwwyqvfb() : this.bmpaxewwllpppswxfmd.bhjfvyxsgudcgswdbor();
      return Math.max(0.0, Math.min(this.blorhtribykspubplcx(), var1) - this.bzbukxyfhgdtsxoolfj.bhjfvyxsgudcgswdbor());
   }

   private double blklinadntqrwjehngz(class_1297 var1) {
      double var2 = this.bsxubcxqdnuuobulofm(bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var1));
      if (var1 == this.beyiwopjphyvmhofhem && this.bvhntmqhihztkjgtxou != null) {
         var2 = Math.max(var2, this.bsxubcxqdnuuobulofm(this.bvhntmqhihztkjgtxou));
      }

      return var2;
   }

   private double bsxubcxqdnuuobulofm(class_238 var1) {
      class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
      double var3 = Math.max(var1.field_1323, Math.min(var2.field_1352, var1.field_1320));
      double var5 = Math.max(var1.field_1322, Math.min(var2.field_1351, var1.field_1325));
      double var7 = Math.max(var1.field_1321, Math.min(var2.field_1350, var1.field_1324));
      return var2.method_1022(new class_243(var3, var5, var7));
   }
}
