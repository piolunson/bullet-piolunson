package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.util.bhoxsfmfzgalrtsyaxx;
import java.util.List;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class bdmvtagzavpyabgrtov extends class_437 {
   private final class_437 byomgodbyblvjndeufq;
   private List<bqvdvpmbaqjnapcphxm> blfmldyzmplxcyopwrx = List.of();
   private bqvdvpmbaqjnapcphxm bcqecrghqjvkroopfjh;
   private bqvdvpmbaqjnapcphxm bexslptmbrvddzdwmva;
   private bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv bvvaswibbprvhbgepyd;
   private bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw bgnrjahidtvzppngvlo;
   private double btardacuehvaszedkuy;
   private double bprxqaamumuzqmktwyd;
   private double bifwfecgibmbxvloqpv;
   private double bpyhccqevylhylvxlxt;
   private double bkonmsiedyegvabxdfk;
   private double boucdovrqpaeyhjiwgz;
   private double byseexuzxqrllspbsss;
   private double btrauwlwwwvxlqjvtwe;
   private double bkfeypfbtszvpwfhxwr;
   private boolean bwxywsmbkjzzktysuez;
   private float bzzdqwtfonsqmczijzm = 1.0F;
   private int bzypcuqtbbapoxlhwfr;
   private int bkafpvkrzlkklaizaoh;
   private static final int bohxkepgavspvmssthm = 286;
   private static final int buvygtbjbphsyuzqnrq = 28;

   public bdmvtagzavpyabgrtov(class_437 var1) {
      super(class_2561.method_43470("Edit Bullet HUD"));
      this.byomgodbyblvjndeufq = var1;
   }

   protected void method_25426() {
      super.method_25426();
      this.bgdlflmtythvwfcvofs();
      this.bexslptmbrvddzdwmva = this.bcqecrghqjvkroopfjh = null;
      this.bvvaswibbprvhbgepyd = null;
      this.blfmldyzmplxcyopwrx = bmxhdmsyyewusypwexs.entries().stream().filter(bqvdvpmbaqjnapcphxm::enabled).toList();
      if (bmxhdmsyyewusypwexs.allowed()) {
         for (bqvdvpmbaqjnapcphxm var2 : this.blfmldyzmplxcyopwrx) {
            var2.placement().bemlzyvwkqlkwzispbo = true;
         }
      }
   }

   public void method_25393() {
      super.method_25393();
      if (!bmxhdmsyyewusypwexs.allowed() || this.field_22787.field_1724 == null) {
         this.field_22787.method_1507(null);
      }
   }

   private void bgdlflmtythvwfcvofs() {
      for (bqvdvpmbaqjnapcphxm var2 : this.blfmldyzmplxcyopwrx) {
         var2.placement().bemlzyvwkqlkwzispbo = false;
      }
   }

   private void bfrxmrfcpkfmktnbcer() {
      if (this.bwxywsmbkjzzktysuez && bmxhdmsyyewusypwexs.allowed()) {
         ConfigManager.save();
         this.bwxywsmbkjzzktysuez = false;
      }
   }

   public void method_25432() {
      this.bgdlflmtythvwfcvofs();
      this.bexslptmbrvddzdwmva = null;
      this.bcqecrghqjvkroopfjh = null;
      this.bvvaswibbprvhbgepyd = null;
      this.bfrxmrfcpkfmktnbcer();
      super.method_25432();
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      bxlrbwggitbjmynjyzm.bciumsovdbasitjkamh();
      this.bzzdqwtfonsqmczijzm = Math.min(bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(1.0), Math.max(0.2F, (var1.method_51421() - 16.0F) / 286.0F));
      this.bzypcuqtbbapoxlhwfr = (int)((var1.method_51421() / this.bzzdqwtfonsqmczijzm - 286.0F) / 2.0F);
      int var5 = Math.max(8, (int)(var1.method_51443() / this.bzzdqwtfonsqmczijzm) - 28 - 32);
      this.bkafpvkrzlkklaizaoh = this.bidrlttswdcdyftowfe(var5) <= this.bidrlttswdcdyftowfe(8) ? var5 : 8;

      for (bqvdvpmbaqjnapcphxm var7 : this.blfmldyzmplxcyopwrx) {
         bzujzkwqutjsgvveokp var8 = var7.placement();
         if (!(var8.width() <= 0.0) && !(var8.height() <= 0.0)) {
            int var9 = var7 == this.bcqecrghqjvkroopfjh
               ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
               : bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.accent(), 0.35F);
            bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
               var1,
               (int)Math.floor(var8.left() - 2.0),
               (int)Math.floor(var8.top() - 2.0),
               (int)Math.ceil(var8.width() + 4.0),
               (int)Math.ceil(var8.height() + 4.0),
               4,
               var9
            );
            if (var7 == this.bcqecrghqjvkroopfjh) {
               this.bkctflqpmnptkckehdv(var1, var8, var9);
            }
         }
      }

      if (this.bexslptmbrvddzdwmva != null) {
         bzujzkwqutjsgvveokp var13 = this.bexslptmbrvddzdwmva.placement();
         if (Math.abs(var13.left() + var13.width() / 2.0 - var1.method_51421() / 2.0) < 4.0) {
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
               var1, var1.method_51421() / 2, 0, 1, var1.method_51443(), bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.accent(), 0.6F)
            );
         }

         if (Math.abs(var13.top() + var13.height() / 2.0 - var1.method_51443() / 2.0) < 4.0) {
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
               var1, 0, var1.method_51443() / 2, var1.method_51421(), 1, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.accent(), 0.6F)
            );
         }
      }

      class_327 var14 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(8.0F, this.bzzdqwtfonsqmczijzm);
      var1.method_51448().pushMatrix();

      try {
         var1.method_51448().scale(this.bzzdqwtfonsqmczijzm, this.bzzdqwtfonsqmczijzm);
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, this.bzypcuqtbbapoxlhwfr, this.bkafpvkrzlkklaizaoh, 286, 28, 10, 1694498816, 4);
         bkqwgsrictoqtiazwbn.bvgzgwrclrwtmyyzdmz(var1, this.bzypcuqtbbapoxlhwfr, this.bkafpvkrzlkklaizaoh, 286, 28, 12);
         brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(var1, this.bzypcuqtbbapoxlhwfr + 9, this.bkafpvkrzlkklaizaoh + 6, 15, 1.0F);
         String var15 = this.bcqecrghqjvkroopfjh == null
            ? (this.blfmldyzmplxcyopwrx.isEmpty() ? "Enable an element in HUD first" : "Drag elements · Scroll to scale")
            : this.bcqecrghqjvkroopfjh.title() + " · Drag corners to resize";
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(
            var1,
            var14,
            var14.method_27523(var15, 205),
            8.0F,
            this.bzypcuqtbbapoxlhwfr + 31,
            this.bkafpvkrzlkklaizaoh + 10,
            bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc
         );
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(
            var1,
            this.bzypcuqtbbapoxlhwfr + 239,
            this.bkafpvkrzlkklaizaoh + 5,
            40,
            18,
            6,
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.accent(), 0.3F)
         );
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(
            var1, var14, "Done", 8.0F, this.bzypcuqtbbapoxlhwfr + 249, this.bkafpvkrzlkklaizaoh + 10, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc
         );
      } finally {
         var1.method_51448().popMatrix();
      }
   }

   private boolean bjbuqboszjjecjhwvtr(double var1, double var3) {
      return var1 / this.bzzdqwtfonsqmczijzm >= this.bzypcuqtbbapoxlhwfr
         && var1 / this.bzzdqwtfonsqmczijzm < this.bzypcuqtbbapoxlhwfr + 286
         && var3 / this.bzzdqwtfonsqmczijzm >= this.bkafpvkrzlkklaizaoh
         && var3 / this.bzzdqwtfonsqmczijzm < this.bkafpvkrzlkklaizaoh + 28;
   }

   private double bidrlttswdcdyftowfe(int var1) {
      double var2 = 0.0;
      double var4 = this.bzypcuqtbbapoxlhwfr * this.bzzdqwtfonsqmczijzm;
      double var6 = (this.bzypcuqtbbapoxlhwfr + 286) * this.bzzdqwtfonsqmczijzm;
      double var8 = (var1 + 28) * this.bzzdqwtfonsqmczijzm;

      for (bqvdvpmbaqjnapcphxm var11 : this.blfmldyzmplxcyopwrx) {
         bzujzkwqutjsgvveokp var12 = var11.placement();
         var2 += Math.max(0.0, Math.min(var6, var12.left() + var12.width()) - Math.max(var4, var12.left()))
            * Math.max(0.0, Math.min(var8, var12.top() + var12.height()) - Math.max(var1 * this.bzzdqwtfonsqmczijzm, var12.top()));
      }

      return var2;
   }

   private bqvdvpmbaqjnapcphxm bupjcdexpmkvgzzrtxp(double var1, double var3) {
      for (int var5 = this.blfmldyzmplxcyopwrx.size() - 1; var5 >= 0; var5--) {
         bqvdvpmbaqjnapcphxm var6 = (bqvdvpmbaqjnapcphxm)this.blfmldyzmplxcyopwrx.get(var5);
         bzujzkwqutjsgvveokp var7 = var6.placement();
         if (var7.width() > 0.0
            && var7.height() > 0.0
            && var1 >= var7.left()
            && var3 >= var7.top()
            && var1 < var7.left() + var7.width()
            && var3 < var7.top() + var7.height()) {
            return var6;
         }
      }

      return null;
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      if (!bmxhdmsyyewusypwexs.allowed()) {
         return true;
      } else {
         if (this.bjbuqboszjjecjhwvtr(var1.comp_4798(), var1.comp_4799())) {
            if (var1.method_74245() == 0 && var1.comp_4798() / this.bzzdqwtfonsqmczijzm >= this.bzypcuqtbbapoxlhwfr + 239) {
               this.method_25419();
               return true;
            }

            if (this.bupjcdexpmkvgzzrtxp(var1.comp_4798(), var1.comp_4799()) == null && this.bxncoqjatpdqxpxgouc(var1.comp_4798(), var1.comp_4799()) == null) {
               return true;
            }
         }

         if (var1.method_74245() != 0) {
            return super.method_25402(var1, var2);
         } else {
            bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv var3 = this.bxncoqjatpdqxpxgouc(var1.comp_4798(), var1.comp_4799());
            this.bcqecrghqjvkroopfjh = var3 == null ? this.bupjcdexpmkvgzzrtxp(var1.comp_4798(), var1.comp_4799()) : this.bcqecrghqjvkroopfjh;
            this.bexslptmbrvddzdwmva = this.bcqecrghqjvkroopfjh;
            this.bvvaswibbprvhbgepyd = var3;
            if (this.bexslptmbrvddzdwmva != null) {
               bzujzkwqutjsgvveokp var4 = this.bexslptmbrvddzdwmva.placement();
               double var5 = var4.bsqbgeizkuvoqfzjyux().bhjfvyxsgudcgswdbor();
               double var7 = var4.bmmtzkufvdnzvngjkau().bhjfvyxsgudcgswdbor();
               var4.bevezzlhuekzhmrigpm();
               this.bwxywsmbkjzzktysuez = this.bwxywsmbkjzzktysuez
                  | (var5 != var4.bsqbgeizkuvoqfzjyux().bhjfvyxsgudcgswdbor() || var7 != var4.bmmtzkufvdnzvngjkau().bhjfvyxsgudcgswdbor());
               this.bprxqaamumuzqmktwyd = var1.comp_4798();
               this.bifwfecgibmbxvloqpv = var1.comp_4799();
               this.bpyhccqevylhylvxlxt = var4.bsqbgeizkuvoqfzjyux().bhjfvyxsgudcgswdbor();
               this.bkonmsiedyegvabxdfk = var4.bmmtzkufvdnzvngjkau().bhjfvyxsgudcgswdbor();
               this.boucdovrqpaeyhjiwgz = var4.left();
               this.byseexuzxqrllspbsss = var4.top();
               this.btrauwlwwwvxlqjvtwe = var4.width();
               this.bkfeypfbtszvpwfhxwr = var4.height();
               this.bgnrjahidtvzppngvlo = bkctflqpmnptkckehdv(var4);
               this.btardacuehvaszedkuy = Math.max(0.001, var4.beudaxpyczsocfpnjxf());
            }

            return true;
         }
      }
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      if (this.bexslptmbrvddzdwmva != null && var1.method_74245() == 0 && bmxhdmsyyewusypwexs.allowed()) {
         bzujzkwqutjsgvveokp var6 = this.bexslptmbrvddzdwmva.placement();
         if (this.bvvaswibbprvhbgepyd != null) {
            double var19 = Math.min(
               var6.bsjqcqrmdmavayhoczn(),
               this.btardacuehvaszedkuy
                  * bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr(this.bgnrjahidtvzppngvlo, this.bvvaswibbprvhbgepyd, this.field_22789, this.field_22790)
            );
            bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var20 = bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(
               this.bgnrjahidtvzppngvlo, this.bvvaswibbprvhbgepyd, this.bprxqaamumuzqmktwyd, this.bifwfecgibmbxvloqpv, var1.comp_4798(), var1.comp_4799()
            );
            double var10 = this.btardacuehvaszedkuy
               * bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(this.bgnrjahidtvzppngvlo, this.bvvaswibbprvhbgepyd, var20.x(), var20.y());
            com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var12 = var6.bmdswfdromwxdmjjigo();
            double var21 = var12.bkrdhceilmpkebderhj() ? 1.0 : var12.bvfdkggjqddsjbfwtoe();
            var12.bvgzgwrclrwtmyyzdmz(bhoxsfmfzgalrtsyaxx.bqvfnbleutdmpguxhqn(var10, var12.bltbyttwngqgzxowjpf(), var12.bytteyvhngibwugnnoe(), var21, var19));
            double var15 = Math.min(var12.bhjfvyxsgudcgswdbor(), var19);
            bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw var17 = bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(
               this.bgnrjahidtvzppngvlo, this.bvvaswibbprvhbgepyd, var15 / this.btardacuehvaszedkuy
            );
            bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var18 = bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(
               this.bgnrjahidtvzppngvlo, var17, var6.blcdnazqijgptysmyjc(), var6.bqlhexzqipjmuhrqnno()
            );
            var6.bsqbgeizkuvoqfzjyux().bvgzgwrclrwtmyyzdmz(this.bpyhccqevylhylvxlxt + var18.x() / var6.bbjzseetjklyxvgadtu());
            var6.bmmtzkufvdnzvngjkau().bvgzgwrclrwtmyyzdmz(this.bkonmsiedyegvabxdfk + var18.y() / var6.bbjzseetjklyxvgadtu());
            this.bwxywsmbkjzzktysuez = true;
            return true;
         } else {
            double var7 = Math.clamp(
               this.boucdovrqpaeyhjiwgz + var1.comp_4798() - this.bprxqaamumuzqmktwyd, 0.0, Math.max(0.0, this.field_22789 - this.btrauwlwwwvxlqjvtwe)
            );
            double var9 = Math.clamp(
               this.byseexuzxqrllspbsss + var1.comp_4799() - this.bifwfecgibmbxvloqpv, 0.0, Math.max(0.0, this.field_22790 - this.bkfeypfbtszvpwfhxwr)
            );
            double var11 = Math.max(0.0, this.field_22789 / 2.0 - this.btrauwlwwwvxlqjvtwe / 2.0);
            double var13 = Math.max(0.0, this.field_22790 / 2.0 - this.bkfeypfbtszvpwfhxwr / 2.0);
            if (Math.abs(var7 - var11) < 4.0) {
               var7 = var11;
            }

            if (Math.abs(var9 - var13) < 4.0) {
               var9 = var13;
            }

            var6.bsqbgeizkuvoqfzjyux().bvgzgwrclrwtmyyzdmz(this.bpyhccqevylhylvxlxt + (var7 - this.boucdovrqpaeyhjiwgz) / var6.bbjzseetjklyxvgadtu());
            var6.bmmtzkufvdnzvngjkau().bvgzgwrclrwtmyyzdmz(this.bkonmsiedyegvabxdfk + (var9 - this.byseexuzxqrllspbsss) / var6.bbjzseetjklyxvgadtu());
            this.bwxywsmbkjzzktysuez = true;
            return true;
         }
      } else {
         return false;
      }
   }

   public boolean method_25406(class_11909 var1) {
      if (!bmxhdmsyyewusypwexs.allowed()) {
         this.bexslptmbrvddzdwmva = null;
         this.bvvaswibbprvhbgepyd = null;
         return true;
      } else if (this.bexslptmbrvddzdwmva != null) {
         this.bexslptmbrvddzdwmva = null;
         this.bvvaswibbprvhbgepyd = null;
         this.bfrxmrfcpkfmktnbcer();
         return true;
      } else {
         return super.method_25406(var1);
      }
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      if (!bmxhdmsyyewusypwexs.allowed()) {
         return true;
      } else {
         this.bexslptmbrvddzdwmva = null;
         this.bvvaswibbprvhbgepyd = null;
         bqvdvpmbaqjnapcphxm var9 = this.bupjcdexpmkvgzzrtxp(var1, var3);
         if (var9 == null) {
            var9 = this.bcqecrghqjvkroopfjh;
         }

         if (var9 != null && var7 != 0.0) {
            this.bcqecrghqjvkroopfjh = var9;
            com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var10 = var9.placement().bmdswfdromwxdmjjigo();
            double var11 = Math.max(var10.bltbyttwngqgzxowjpf(), Math.min(var10.bytteyvhngibwugnnoe(), var9.placement().bsjqcqrmdmavayhoczn()));
            double var13 = Math.min(0.05, Math.max(0.001, var10.bvfdkggjqddsjbfwtoe()));
            var10.bvgzgwrclrwtmyyzdmz(Math.clamp(var10.bhjfvyxsgudcgswdbor() + (var7 > 0.0 ? var13 : -var13), var10.bltbyttwngqgzxowjpf(), var11));
            this.bwxywsmbkjzzktysuez = true;
            return true;
         } else {
            return true;
         }
      }
   }

   public boolean method_25404(class_11908 var1) {
      if (!bmxhdmsyyewusypwexs.allowed()) {
         return true;
      } else if (var1.comp_4795() == 256) {
         this.method_25419();
         return true;
      } else if (var1.comp_4795() == 258 && !this.blfmldyzmplxcyopwrx.isEmpty()) {
         int var12 = this.blfmldyzmplxcyopwrx.indexOf(this.bcqecrghqjvkroopfjh);
         this.bcqecrghqjvkroopfjh = (bqvdvpmbaqjnapcphxm)this.blfmldyzmplxcyopwrx
            .get(Math.floorMod(var12 + (var1.method_74239() ? -1 : 1), this.blfmldyzmplxcyopwrx.size()));
         this.bexslptmbrvddzdwmva = null;
         this.bvvaswibbprvhbgepyd = null;
         return true;
      } else {
         if (this.bcqecrghqjvkroopfjh != null) {
            int var2 = var1.comp_4795();
            int var3 = var2 == 263 ? -1 : (var2 == 262 ? 1 : 0);
            int var4 = var2 == 265 ? -1 : (var2 == 264 ? 1 : 0);
            if (var3 != 0 || var4 != 0) {
               bzujzkwqutjsgvveokp var5 = this.bcqecrghqjvkroopfjh.placement();
               var5.bevezzlhuekzhmrigpm();
               double var6 = var1.method_74239() ? 10.0 : 1.0;
               double var8 = Math.clamp(var5.left() + var3 * var6, 0.0, Math.max(0.0, this.field_22789 - var5.width()));
               double var10 = Math.clamp(var5.top() + var4 * var6, 0.0, Math.max(0.0, this.field_22790 - var5.height()));
               var5.bsqbgeizkuvoqfzjyux()
                  .bvgzgwrclrwtmyyzdmz(var5.bsqbgeizkuvoqfzjyux().bhjfvyxsgudcgswdbor() + (var8 - var5.left()) / var5.bbjzseetjklyxvgadtu());
               var5.bmmtzkufvdnzvngjkau()
                  .bvgzgwrclrwtmyyzdmz(var5.bmmtzkufvdnzvngjkau().bhjfvyxsgudcgswdbor() + (var10 - var5.top()) / var5.bbjzseetjklyxvgadtu());
               this.bwxywsmbkjzzktysuez = true;
               return true;
            }
         }

         return super.method_25404(var1);
      }
   }

   private static bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp var0) {
      return new bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw(var0.left(), var0.top(), var0.width(), var0.height());
   }

   private double bcwboswizxbqciapzrz() {
      return 7.0 / Math.max(0.5, this.field_22787.method_22683().method_4495());
   }

   private bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv bxncoqjatpdqxpxgouc(double var1, double var3) {
      if (this.bcqecrghqjvkroopfjh == null) {
         return null;
      } else {
         bzujzkwqutjsgvveokp var5 = this.bcqecrghqjvkroopfjh.placement();
         if (!(var5.width() <= 0.0) && !(var5.height() <= 0.0)) {
            double var6 = this.bcwboswizxbqciapzrz();

            for (bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv var11 : bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv.values()) {
               bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var12 = bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(bkctflqpmnptkckehdv(var5), var11);
               if (Math.abs(var1 - var12.x()) <= var6 && Math.abs(var3 - var12.y()) <= var6) {
                  return var11;
               }
            }

            return null;
         } else {
            return null;
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, bzujzkwqutjsgvveokp var2, int var3) {
      float var4 = (float)(1.0 / Math.max(0.5, this.field_22787.method_22683().method_4495()));

      for (bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv var8 : bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv.values()) {
         bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var9 = bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(bkctflqpmnptkckehdv(var2), var8);
         var1.method_51448().pushMatrix();

         try {
            var1.method_51448().translate((float)var9.x(), (float)var9.y());
            var1.method_51448().scale(var4, var4);
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, -4, -4, 8, 8, 2, -284094186);
            bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, -4, -4, 8, 8, 2, var3);
         } finally {
            var1.method_51448().popMatrix();
         }
      }
   }

   public void method_25419() {
      if (!bmxhdmsyyewusypwexs.allowed()) {
         this.field_22787.method_1507(null);
      } else {
         this.bfrxmrfcpkfmktnbcer();
         bmwotcneisoiblmrzis.bnfsjssiznyobzrreom();
         this.field_22787.method_1507(this.byomgodbyblvjndeufq);
      }
   }

   public boolean method_25421() {
      return false;
   }
}
