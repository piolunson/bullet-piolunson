package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.util.bhoxsfmfzgalrtsyaxx;
import com.bulletclient.client.util.bxrvlhdblkyivcucihw;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_437;

public class btaomodwytqnozbssan extends class_437 {
   private static final int biaqtgpxokblwykcjjg = 190;
   private static final int bxhnwqlabboqxgmsabt = 242;
   private static boolean blganejgeiyervhylax = true;
   private final com.bulletclient.client.module.bvvjsfohvxmiundfxqx brrbrjzjaklgpjmboxc;
   private final bzujzkwqutjsgvveokp bdvblcilozgijbfkxed;
   private final class_437 btfofebhdbgotrlgcda;
   private final class_342[] bakawwxtemgrjkguuvv = new class_342[3];
   private final ArrayDeque<btaomodwytqnozbssan.bkctflqpmnptkckehdv> bekexdjpanovnpoxkea = new ArrayDeque();
   private final ArrayDeque<btaomodwytqnozbssan.bkctflqpmnptkckehdv> bpxmgilpzfueyoejjqm = new ArrayDeque();
   private int bdoeyhilbmcojtsieeh = -1;
   private int bcbgeoxvdvrgmgphobc = -1;
   private String blixfxrsmmxtnmlyqdc;
   private String bkrqvqirymnrnbkeauz;
   private float basbxaaossmqeqsmfyy;
   private float bffadeklrozxylcjavl;
   private float bulrkouekuxjyeuhlou;
   private boolean bmeadpotuzdicpoxdpg;
   private boolean bujvyjkrajiulbrlmts;
   private bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv bvvaswibbprvhbgepyd;
   private double bprxqaamumuzqmktwyd;
   private double bifwfecgibmbxvloqpv;
   private double bpyhccqevylhylvxlxt;
   private double bkonmsiedyegvabxdfk;
   private double btardacuehvaszedkuy;
   private bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw bgnrjahidtvzppngvlo;
   private btaomodwytqnozbssan.bkctflqpmnptkckehdv bycqvheyyjwzjwmxsde;

   public btaomodwytqnozbssan(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1, class_437 var2) {
      super(class_2561.method_43470("Edit HUD: " + var1.bbmhjtpwzmcvrguvfwy()));
      this.brrbrjzjaklgpjmboxc = var1;
      this.bdvblcilozgijbfkxed = var1.bhlbjwbsffigvldrbic();
      this.btfofebhdbgotrlgcda = var2;
   }

   protected void method_25426() {
      super.method_25426();
      this.method_37067();
      this.bdvblcilozgijbfkxed.bemlzyvwkqlkwzispbo = true;
      this.bdoeyhilbmcojtsieeh = -1;
      this.bujvyjkrajiulbrlmts = false;
      this.bvvaswibbprvhbgepyd = null;
      this.blixfxrsmmxtnmlyqdc = null;
      this.basbxaaossmqeqsmfyy = Math.max(
         0.05F, Math.min(bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(1.0), Math.min((this.field_22789 - 16.0F) / 214.0F, (this.field_22790 - 44.0F) / 254.0F))
      );
      this.bmeadpotuzdicpoxdpg = this.bdvblcilozgijbfkxed.left() + this.bdvblcilozgijbfkxed.width() / 2.0 > this.field_22789 / 2.0;
      class_327 var1 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(8.0F, this.basbxaaossmqeqsmfyy);
      String[] var2 = new String[]{"X position in screen pixels", "Y position in screen pixels", "Scale percent"};

      for (int var3 = 0; var3 < this.bakawwxtemgrjkguuvv.length; var3++) {
         class_342 var4 = new class_342(var1, 96, 20, class_2561.method_43470(var2[var3]));
         var4.method_46421(82);
         var4.method_46419(50 + var3 * 29);
         var4.method_1880(12);
         var4.method_1858(false);
         var4.method_71503(false);
         var4.method_1868(-658948);
         var4.method_1856(true);
         this.bakawwxtemgrjkguuvv[var3] = (class_342)this.method_25429(var4);
      }

      this.bwxwlgwjcumvfgnvtsp();
   }

   public void method_25432() {
      this.bdvblcilozgijbfkxed.bemlzyvwkqlkwzispbo = false;
      ConfigManager.save();
      super.method_25432();
   }

   protected void method_56131() {
      this.method_25395(null);
      this.bdoeyhilbmcojtsieeh = -1;

      for (class_342 var4 : this.bakawwxtemgrjkguuvv) {
         if (var4 != null) {
            var4.method_25365(false);
         }
      }
   }

   private void bwxwlgwjcumvfgnvtsp() {
      this.bffadeklrozxylcjavl = this.bmeadpotuzdicpoxdpg ? 12.0F * this.basbxaaossmqeqsmfyy : this.field_22789 - 202.0F * this.basbxaaossmqeqsmfyy;
      this.bulrkouekuxjyeuhlou = 12.0F * this.basbxaaossmqeqsmfyy;
      this.bffadeklrozxylcjavl = Math.max(0.0F, this.bffadeklrozxylcjavl);
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      this.bwxwlgwjcumvfgnvtsp();
      if (!this.bujvyjkrajiulbrlmts && this.bvvaswibbprvhbgepyd == null && this.bdoeyhilbmcojtsieeh < 0) {
         this.bdvblcilozgijbfkxed.bevezzlhuekzhmrigpm();
      }

      this.brudwqiwmsvlxibifrn();
      var1.method_25294(0, 0, this.field_22789, this.field_22790, 637534208);
      this.bsxubcxqdnuuobulofm(var1);
      this.bkctflqpmnptkckehdv(var1, var2, var3);
      this.benumylyzzmtucdkghr(var1, (var2 - this.bffadeklrozxylcjavl) / this.basbxaaossmqeqsmfyy, (var3 - this.bulrkouekuxjyeuhlou) / this.basbxaaossmqeqsmfyy);
      class_327 var5 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(6.5F, this.basbxaaossmqeqsmfyy);
      String var6 = "Drag to move  ·  Four corners resize  ·  Arrows nudge  ·  Ctrl+Z undo  ·  Esc saves";
      int var7 = Math.min((int)(this.field_22789 / this.basbxaaossmqeqsmfyy) - 12, var5.method_1727(var6) + 16);
      var1.method_51448().pushMatrix();

      try {
         var1.method_51448().translate(this.field_22789 / 2.0F - var7 * this.basbxaaossmqeqsmfyy / 2.0F, this.field_22790 - 23.0F * this.basbxaaossmqeqsmfyy);
         var1.method_51448().scale(this.basbxaaossmqeqsmfyy, this.basbxaaossmqeqsmfyy);
         bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, 0, 0, var7, 16, 6, -351269607);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var5, var5.method_27523(var6, var7 - 12), 6.5F, 0, var7, 5, -4740688);
      } finally {
         var1.method_51448().popMatrix();
      }
   }

   private void bsxubcxqdnuuobulofm(class_332 var1) {
      if (blganejgeiyervhylax) {
         double var2 = class_310.method_1551().method_22683().method_4495();
         int var4 = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.accent(), 0.28F);
         var1.method_51448().pushMatrix();

         try {
            var1.method_51448().scale((float)(1.0 / var2), (float)(1.0 / var2));
            if (Math.abs(this.bdvblcilozgijbfkxed.left() + this.bdvblcilozgijbfkxed.width() / 2.0 - this.field_22789 / 2.0) * var2 < 6.0) {
               int var5 = (int)Math.round(this.field_22789 * var2 / 2.0);
               var1.method_25294(var5, 0, var5 + 1, (int)Math.round(this.field_22790 * var2), var4);
            }

            if (Math.abs(this.bdvblcilozgijbfkxed.top() + this.bdvblcilozgijbfkxed.height() / 2.0 - this.field_22790 / 2.0) * var2 < 6.0) {
               int var9 = (int)Math.round(this.field_22790 * var2 / 2.0);
               var1.method_25294(0, var9, (int)Math.round(this.field_22789 * var2), var9 + 1, var4);
            }
         } finally {
            var1.method_51448().popMatrix();
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, double var2, double var4) {
      if (!(this.bdvblcilozgijbfkxed.width() <= 0.0) && !(this.bdvblcilozgijbfkxed.height() <= 0.0)) {
         int var6 = bxlrbwggitbjmynjyzm.accent();
         int var7 = Math.round((float)(this.bdvblcilozgijbfkxed.width() / this.basbxaaossmqeqsmfyy));
         int var8 = Math.round((float)(this.bdvblcilozgijbfkxed.height() / this.basbxaaossmqeqsmfyy));
         var1.method_51448().pushMatrix();

         try {
            var1.method_51448().translate((float)this.bdvblcilozgijbfkxed.left(), (float)this.bdvblcilozgijbfkxed.top());
            var1.method_51448().scale(this.basbxaaossmqeqsmfyy, this.basbxaaossmqeqsmfyy);
            bzymntlblsnqldtneim.bfxqezogxjgsojjjzvw(var1, -2, -2, var7 + 4, var8 + 4, 4, var6);
            class_327 var9 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(6.5F, this.basbxaaossmqeqsmfyy);
            double var10 = class_310.method_1551().method_22683().method_4495();
            String var12 = Math.round(this.bdvblcilozgijbfkxed.width() * var10)
               + " × "
               + Math.round(this.bdvblcilozgijbfkxed.height() * var10)
               + " px  ·  "
               + bmxhdmsyyewusypwexs(this.bdvblcilozgijbfkxed.beudaxpyczsocfpnjxf() * 100.0)
               + "%";
            int var13 = this.bdvblcilozgijbfkxed.top() < 16.0F * this.basbxaaossmqeqsmfyy ? var8 + 6 : -14;
            bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, 0, var13, var9.method_1727(var12) + 10, 12, 4, -317715175);
            bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var9, var12, 6.5F, 5, var13 + 3, -658948);
         } finally {
            var1.method_51448().popMatrix();
         }

         bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw var23 = this.bpccskucqgzrdgcrvup();

         for (bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv var26 : bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv.values()) {
            bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var14 = bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(var23, var26);
            boolean var15 = bkctflqpmnptkckehdv(
               var2,
               var4,
               var14.x() - 6.0F * this.basbxaaossmqeqsmfyy,
               var14.y() - 6.0F * this.basbxaaossmqeqsmfyy,
               12.0F * this.basbxaaossmqeqsmfyy,
               12.0F * this.basbxaaossmqeqsmfyy
            );
            var1.method_51448().pushMatrix();

            try {
               var1.method_51448().translate((float)var14.x(), (float)var14.y());
               var1.method_51448().scale(this.basbxaaossmqeqsmfyy, this.basbxaaossmqeqsmfyy);
               bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, -4, -4, 8, 8, 2, !var15 && this.bvvaswibbprvhbgepyd != var26 ? var6 : -1);
               bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, -2, -2, 4, 4, 1, -15265504);
            } finally {
               var1.method_51448().popMatrix();
            }
         }
      }
   }

   private void benumylyzzmtucdkghr(class_332 var1, double var2, double var4) {
      class_327 var6 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(8.0F, this.basbxaaossmqeqsmfyy);
      class_327 var7 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(6.5F, this.basbxaaossmqeqsmfyy);
      var1.method_51448().pushMatrix();

      try {
         var1.method_51448().translate(this.bffadeklrozxylcjavl, this.bulrkouekuxjyeuhlou);
         var1.method_51448().scale(this.basbxaaossmqeqsmfyy, this.basbxaaossmqeqsmfyy);
         bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, 0, 0, 190, 242, 10, -200208869);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var6, "Edit HUD", 8.0F, 12, 11, -658948);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var7, var7.method_27523(this.brrbrjzjaklgpjmboxc.bbmhjtpwzmcvrguvfwy(), 166), 6.5F, 12, 26, -4740688);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var7, "Position in screen pixels", 6.5F, 12, 39, -4740688);
         String[] var8 = new String[]{"X", "Y", "Scale (%)"};

         for (int var9 = 0; var9 < this.bakawwxtemgrjkguuvv.length; var9++) {
            bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var6, var8[var9], 8.0F, 12, 56 + var9 * 29, -658948);
            this.bkctflqpmnptkckehdv(var1, this.bakawwxtemgrjkguuvv[var9], var9, var6, var2, var4);
         }

         bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, 12, 139, 11, 11, 3, blganejgeiyervhylax ? bxlrbwggitbjmynjyzm.accent() : -13621441);
         if (blganejgeiyervhylax) {
            this.bgwhwihbukxgcmfkmlw(var1);
         }

         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var7, "Snap to screen guides", 6.5F, 29, 142, -658948);
         this.bkctflqpmnptkckehdv(var1, var6, "Center", 12, 161, 78, 22, var2, var4, false);
         this.bkctflqpmnptkckehdv(var1, var6, "Reset", 100, 161, 78, 22, var2, var4, false);
         this.bkctflqpmnptkckehdv(var1, var6, "Done", 12, 191, 166, 24, var2, var4, true);
         String var13 = this.blixfxrsmmxtnmlyqdc == null ? "Shift + arrows: larger steps" : this.blixfxrsmmxtnmlyqdc;
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var7, var7.method_27523(var13, 166), 6.5F, 12, 224, this.blixfxrsmmxtnmlyqdc == null ? -4740688 : -33651);
      } finally {
         var1.method_51448().popMatrix();
      }
   }

   private void bgwhwihbukxgcmfkmlw(class_332 var1) {
      for (int var2 = 0; var2 < 2; var2++) {
         var1.method_51448().pushMatrix();

         try {
            var1.method_51448().translate(var2 == 0 ? 15.0F : 17.828F, var2 == 0 ? 143.0F : 145.828F);
            var1.method_51448().rotate((float)(-Math.PI * (var2 == 0 ? 0.25 : 0.75)));
            bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, -1, 0, 2, var2 == 0 ? 4 : 7, 1, -658948);
         } finally {
            var1.method_51448().popMatrix();
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_342 var2, int var3, class_327 var4, double var5, double var7) {
      int var9 = var2.method_46426();
      int var10 = var2.method_46427();
      bzymntlblsnqldtneim.benumylyzzmtucdkghr(
         var1,
         var9,
         var10,
         var2.method_25368(),
         20,
         5,
         var3 == this.bcbgeoxvdvrgmgphobc ? -12115920 : (this.bdoeyhilbmcojtsieeh == var3 ? -13623228 : -14607826)
      );
      int var11 = 6 + (var4 == class_310.method_1551().field_1772 ? 0 : bxrvlhdblkyivcucihw.brdmrfeixepxqautxdi(8.0F, 0.0F));
      var1.method_51448().pushMatrix();

      try {
         var1.method_51448().translate(6.0F, var11);
         var2.method_25394(var1, (int)(var5 - 6.0), (int)(var7 - var11), 0.0F);
      } finally {
         var1.method_51448().popMatrix();
      }
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1, class_327 var2, String var3, int var4, int var5, int var6, int var7, double var8, double var10, boolean var12
   ) {
      int var13 = var12 ? bxlrbwggitbjmynjyzm.accent() : (bkctflqpmnptkckehdv(var8, var10, var4, var5, var6, var7) ? -13096889 : -14081997);
      bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, var4, var5, var6, var7, 5, var13);
      bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var2, var3, 8.0F, var4, var6, var5 + (var7 - 8) / 2, -658948);
   }

   private void brudwqiwmsvlxibifrn() {
      if (this.bakawwxtemgrjkguuvv[0] != null) {
         double var1 = class_310.method_1551().method_22683().method_4495();
         String[] var3 = new String[]{
            bmxhdmsyyewusypwexs(this.bdvblcilozgijbfkxed.left() * var1),
            bmxhdmsyyewusypwexs(this.bdvblcilozgijbfkxed.top() * var1),
            bmxhdmsyyewusypwexs(this.bdvblcilozgijbfkxed.bmdswfdromwxdmjjigo().bhjfvyxsgudcgswdbor() * 100.0)
         };

         for (int var4 = 0; var4 < this.bakawwxtemgrjkguuvv.length; var4++) {
            if (this.bdoeyhilbmcojtsieeh != var4 && !this.bakawwxtemgrjkguuvv[var4].method_1882().equals(var3[var4])) {
               this.bakawwxtemgrjkguuvv[var4].method_1852(var3[var4]);
            }
         }
      }
   }

   private boolean bztgttrrsahnuhswuhb() {
      if (this.bdoeyhilbmcojtsieeh < 0) {
         return true;
      } else if (this.bakawwxtemgrjkguuvv[this.bdoeyhilbmcojtsieeh].method_1882().equals(this.bkrqvqirymnrnbkeauz)) {
         this.blixfxrsmmxtnmlyqdc = null;
         this.bcbgeoxvdvrgmgphobc = -1;
         return true;
      } else {
         double var1;
         try {
            var1 = Double.parseDouble(this.bakawwxtemgrjkguuvv[this.bdoeyhilbmcojtsieeh].method_1882().replace(',', '.'));
            if (!Double.isFinite(var1)) {
               throw new NumberFormatException();
            }
         } catch (NumberFormatException var8) {
            this.blixfxrsmmxtnmlyqdc = "Enter a valid number";
            this.bcbgeoxvdvrgmgphobc = this.bdoeyhilbmcojtsieeh;
            return false;
         }

         this.bdvblcilozgijbfkxed.bevezzlhuekzhmrigpm();
         btaomodwytqnozbssan.bkctflqpmnptkckehdv var3 = this.byrxfguzagtwndbbgvd();
         if (this.bdoeyhilbmcojtsieeh == 2) {
            this.bqvdvpmbaqjnapcphxm(var1 / 100.0);
         } else {
            double var4 = class_310.method_1551().method_22683().method_4495();
            double var6 = var1 / var4;
            if (this.bdoeyhilbmcojtsieeh == 0) {
               var6 = Math.max(0.0, Math.min(this.field_22789 - this.bdvblcilozgijbfkxed.width(), var6));
               this.bdvblcilozgijbfkxed
                  .bsqbgeizkuvoqfzjyux()
                  .bvgzgwrclrwtmyyzdmz(
                     this.bdvblcilozgijbfkxed.bsqbgeizkuvoqfzjyux().bhjfvyxsgudcgswdbor()
                        + (var6 - this.bdvblcilozgijbfkxed.left()) / this.bdvblcilozgijbfkxed.bbjzseetjklyxvgadtu()
                  );
            } else {
               var6 = Math.max(0.0, Math.min(this.field_22790 - this.bdvblcilozgijbfkxed.height(), var6));
               this.bdvblcilozgijbfkxed
                  .bmmtzkufvdnzvngjkau()
                  .bvgzgwrclrwtmyyzdmz(
                     this.bdvblcilozgijbfkxed.bmmtzkufvdnzvngjkau().bhjfvyxsgudcgswdbor()
                        + (var6 - this.bdvblcilozgijbfkxed.top()) / this.bdvblcilozgijbfkxed.bbjzseetjklyxvgadtu()
                  );
            }
         }

         this.benumylyzzmtucdkghr(var3);
         this.blixfxrsmmxtnmlyqdc = null;
         this.bcbgeoxvdvrgmgphobc = -1;
         return true;
      }
   }

   private void bsshknuyotiunbabrqe(int var1) {
      if (var1 != this.bdoeyhilbmcojtsieeh) {
         if (this.bdoeyhilbmcojtsieeh >= 0) {
            this.bakawwxtemgrjkguuvv[this.bdoeyhilbmcojtsieeh].method_25365(false);
         }

         this.bdoeyhilbmcojtsieeh = var1;
         this.bkrqvqirymnrnbkeauz = var1 < 0 ? null : this.bakawwxtemgrjkguuvv[var1].method_1882();
         this.method_25395(var1 < 0 ? null : this.bakawwxtemgrjkguuvv[var1]);
         if (var1 >= 0) {
            this.bakawwxtemgrjkguuvv[var1].method_25365(true);
         }
      }
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      if (var1.method_74245() != 0) {
         return false;
      } else {
         double var3 = (var1.comp_4798() - this.bffadeklrozxylcjavl) / this.basbxaaossmqeqsmfyy;
         double var5 = (var1.comp_4799() - this.bulrkouekuxjyeuhlou) / this.basbxaaossmqeqsmfyy;
         if (bkctflqpmnptkckehdv(var3, var5, 0.0, 0.0, 190.0, 242.0)) {
            for (int var7 = 0; var7 < this.bakawwxtemgrjkguuvv.length; var7++) {
               if (bkctflqpmnptkckehdv(var3, var5, 82.0, 50 + var7 * 29, 96.0, 20.0)) {
                  if (this.bdoeyhilbmcojtsieeh != var7 && !this.bztgttrrsahnuhswuhb()) {
                     return true;
                  }

                  this.bsshknuyotiunbabrqe(var7);
                  this.bakawwxtemgrjkguuvv[var7].method_25348(new class_11909(var3 - 6.0, var5, var1.comp_4800()), var2);
                  return true;
               }
            }

            if (!this.bztgttrrsahnuhswuhb()) {
               return true;
            } else {
               this.bsshknuyotiunbabrqe(-1);
               if (bkctflqpmnptkckehdv(var3, var5, 12.0, 139.0, 166.0, 12.0)) {
                  blganejgeiyervhylax = !blganejgeiyervhylax;
                  bmwotcneisoiblmrzis.tick();
               } else if (bkctflqpmnptkckehdv(var3, var5, 12.0, 161.0, 78.0, 22.0)) {
                  btaomodwytqnozbssan.bkctflqpmnptkckehdv var8 = this.byrxfguzagtwndbbgvd();
                  this.bnznesrisvczeyohhol();
                  this.benumylyzzmtucdkghr(var8);
               } else if (bkctflqpmnptkckehdv(var3, var5, 100.0, 161.0, 78.0, 22.0)) {
                  btaomodwytqnozbssan.bkctflqpmnptkckehdv var9 = this.byrxfguzagtwndbbgvd();
                  this.bdvblcilozgijbfkxed.bsqbgeizkuvoqfzjyux().bobwzwehhhdsnmvhjhg();
                  this.bdvblcilozgijbfkxed.bmmtzkufvdnzvngjkau().bobwzwehhhdsnmvhjhg();
                  this.bdvblcilozgijbfkxed.bmdswfdromwxdmjjigo().bobwzwehhhdsnmvhjhg();
                  this.benumylyzzmtucdkghr(var9);
               } else if (bkctflqpmnptkckehdv(var3, var5, 12.0, 191.0, 166.0, 24.0)) {
                  this.method_25419();
               }

               return true;
            }
         } else if (!this.bztgttrrsahnuhswuhb()) {
            return true;
         } else {
            this.bsshknuyotiunbabrqe(-1);
            this.bdvblcilozgijbfkxed.bevezzlhuekzhmrigpm();
            this.bvvaswibbprvhbgepyd = this.btewvctgzwuxdhjclwb(var1.comp_4798(), var1.comp_4799());
            if (this.bvvaswibbprvhbgepyd == null
               && !bkctflqpmnptkckehdv(
                  var1.comp_4798(),
                  var1.comp_4799(),
                  this.bdvblcilozgijbfkxed.left(),
                  this.bdvblcilozgijbfkxed.top(),
                  this.bdvblcilozgijbfkxed.width(),
                  this.bdvblcilozgijbfkxed.height()
               )) {
               return false;
            } else if (!(this.bdvblcilozgijbfkxed.width() <= 0.0) && !(this.bdvblcilozgijbfkxed.height() <= 0.0)) {
               this.bgnrjahidtvzppngvlo = this.bpccskucqgzrdgcrvup();
               this.bprxqaamumuzqmktwyd = var1.comp_4798();
               this.bifwfecgibmbxvloqpv = var1.comp_4799();
               this.bpyhccqevylhylvxlxt = this.bdvblcilozgijbfkxed.bsqbgeizkuvoqfzjyux().bhjfvyxsgudcgswdbor();
               this.bkonmsiedyegvabxdfk = this.bdvblcilozgijbfkxed.bmmtzkufvdnzvngjkau().bhjfvyxsgudcgswdbor();
               this.btardacuehvaszedkuy = Math.max(0.001, this.bdvblcilozgijbfkxed.beudaxpyczsocfpnjxf());
               this.bycqvheyyjwzjwmxsde = this.byrxfguzagtwndbbgvd();
               this.bujvyjkrajiulbrlmts = this.bvvaswibbprvhbgepyd == null;
               bmwotcneisoiblmrzis.tick();
               return true;
            } else {
               return false;
            }
         }
      }
   }

   private bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv btewvctgzwuxdhjclwb(double var1, double var3) {
      for (bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv var8 : bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv.values()) {
         bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var9 = bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(this.bpccskucqgzrdgcrvup(), var8);
         if (bkctflqpmnptkckehdv(
            var1,
            var3,
            var9.x() - 6.0F * this.basbxaaossmqeqsmfyy,
            var9.y() - 6.0F * this.basbxaaossmqeqsmfyy,
            12.0F * this.basbxaaossmqeqsmfyy,
            12.0F * this.basbxaaossmqeqsmfyy
         )) {
            return var8;
         }
      }

      return null;
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      if (this.bujvyjkrajiulbrlmts) {
         double var13 = blganejgeiyervhylax ? 6 / class_310.method_1551().method_22683().method_4495() : 0.0;
         bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var14 = bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(
            this.bgnrjahidtvzppngvlo,
            var1.comp_4798() - this.bprxqaamumuzqmktwyd,
            var1.comp_4799() - this.bifwfecgibmbxvloqpv,
            this.field_22789,
            this.field_22790,
            var13
         );
         this.bdvblcilozgijbfkxed
            .bsqbgeizkuvoqfzjyux()
            .bvgzgwrclrwtmyyzdmz(this.bpyhccqevylhylvxlxt + (var14.x() - this.bgnrjahidtvzppngvlo.x()) / this.bdvblcilozgijbfkxed.bbjzseetjklyxvgadtu());
         this.bdvblcilozgijbfkxed
            .bmmtzkufvdnzvngjkau()
            .bvgzgwrclrwtmyyzdmz(this.bkonmsiedyegvabxdfk + (var14.y() - this.bgnrjahidtvzppngvlo.y()) / this.bdvblcilozgijbfkxed.bbjzseetjklyxvgadtu());
         return true;
      } else if (this.bvvaswibbprvhbgepyd != null) {
         double var6 = Math.min(
            this.btardacuehvaszedkuy
               * bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr(this.bgnrjahidtvzppngvlo, this.bvvaswibbprvhbgepyd, this.field_22789, this.field_22790),
            this.bkctflqpmnptkckehdv(this.bgnrjahidtvzppngvlo, this.btardacuehvaszedkuy)
         );
         bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var8 = bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(
            this.bgnrjahidtvzppngvlo, this.bvvaswibbprvhbgepyd, this.bprxqaamumuzqmktwyd, this.bifwfecgibmbxvloqpv, var1.comp_4798(), var1.comp_4799()
         );
         double var9 = this.bdyoawrbljahdmcyqqi(
            this.btardacuehvaszedkuy * bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(this.bgnrjahidtvzppngvlo, this.bvvaswibbprvhbgepyd, var8.x(), var8.y()), var6
         );
         bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw var11 = bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(
            this.bgnrjahidtvzppngvlo, this.bvvaswibbprvhbgepyd, var9 / this.btardacuehvaszedkuy
         );
         bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var12 = bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(
            this.bgnrjahidtvzppngvlo, var11, this.bdvblcilozgijbfkxed.blcdnazqijgptysmyjc(), this.bdvblcilozgijbfkxed.bqlhexzqipjmuhrqnno()
         );
         this.bdvblcilozgijbfkxed
            .bsqbgeizkuvoqfzjyux()
            .bvgzgwrclrwtmyyzdmz(this.bpyhccqevylhylvxlxt + var12.x() / this.bdvblcilozgijbfkxed.bbjzseetjklyxvgadtu());
         this.bdvblcilozgijbfkxed
            .bmmtzkufvdnzvngjkau()
            .bvgzgwrclrwtmyyzdmz(this.bkonmsiedyegvabxdfk + var12.y() / this.bdvblcilozgijbfkxed.bbjzseetjklyxvgadtu());
         return true;
      } else {
         return this.bdoeyhilbmcojtsieeh >= 0
            ? this.bakawwxtemgrjkguuvv[this.bdoeyhilbmcojtsieeh]
               .method_25403(this.bkctflqpmnptkckehdv(var1), var2 / this.basbxaaossmqeqsmfyy, var4 / this.basbxaaossmqeqsmfyy)
            : false;
      }
   }

   public boolean method_25406(class_11909 var1) {
      if (!this.bujvyjkrajiulbrlmts && this.bvvaswibbprvhbgepyd == null) {
         return this.bdoeyhilbmcojtsieeh >= 0 && this.bakawwxtemgrjkguuvv[this.bdoeyhilbmcojtsieeh].method_25406(this.bkctflqpmnptkckehdv(var1));
      } else {
         if (this.bycqvheyyjwzjwmxsde != null) {
            this.benumylyzzmtucdkghr(this.bycqvheyyjwzjwmxsde);
         }

         this.bycqvheyyjwzjwmxsde = null;
         this.bujvyjkrajiulbrlmts = false;
         this.bvvaswibbprvhbgepyd = null;
         this.bmeadpotuzdicpoxdpg = this.bdvblcilozgijbfkxed.left() + this.bdvblcilozgijbfkxed.width() / 2.0 > this.field_22789 / 2.0;
         ConfigManager.save();
         return true;
      }
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      if (bkctflqpmnptkckehdv(
         var1, var3, this.bffadeklrozxylcjavl, this.bulrkouekuxjyeuhlou, 190.0F * this.basbxaaossmqeqsmfyy, 242.0F * this.basbxaaossmqeqsmfyy
      )) {
         return true;
      } else if (this.bdoeyhilbmcojtsieeh < 0
         && bkctflqpmnptkckehdv(
            var1, var3, this.bdvblcilozgijbfkxed.left(), this.bdvblcilozgijbfkxed.top(), this.bdvblcilozgijbfkxed.width(), this.bdvblcilozgijbfkxed.height()
         )) {
         this.bdvblcilozgijbfkxed.bevezzlhuekzhmrigpm();
         btaomodwytqnozbssan.bkctflqpmnptkckehdv var9 = this.byrxfguzagtwndbbgvd();
         if (this.brrbrjzjaklgpjmboxc instanceof com.bulletclient.client.module.modules.render.bszckwcugsbsuzhekpq) {
            if (!Double.isFinite(var7)) {
               return false;
            }

            double var10 = var7 == 0.0 ? 0.0 : Math.copySign(Math.max(1.0, Math.abs(var7)), var7);
            this.bqvdvpmbaqjnapcphxm(
               this.bdvblcilozgijbfkxed.beudaxpyczsocfpnjxf() + var10 * this.bdvblcilozgijbfkxed.bmdswfdromwxdmjjigo().bvfdkggjqddsjbfwtoe()
            );
         } else {
            this.bqvdvpmbaqjnapcphxm(this.bdvblcilozgijbfkxed.beudaxpyczsocfpnjxf() * Math.exp(var7 * 0.05));
         }

         this.benumylyzzmtucdkghr(var9);
         return true;
      } else {
         return false;
      }
   }

   private void bqvdvpmbaqjnapcphxm(double var1) {
      bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw var3 = this.bpccskucqgzrdgcrvup();
      double var4 = Math.max(0.001, this.bdvblcilozgijbfkxed.beudaxpyczsocfpnjxf());
      this.bdyoawrbljahdmcyqqi(var1, this.bkctflqpmnptkckehdv(var3, var4));
   }

   private double bdyoawrbljahdmcyqqi(double var1, double var3) {
      com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var5 = this.bdvblcilozgijbfkxed.bmdswfdromwxdmjjigo();
      double var6 = var5.bkrdhceilmpkebderhj() ? 1.0 : var5.bvfdkggjqddsjbfwtoe();
      double var8 = bhoxsfmfzgalrtsyaxx.bqvfnbleutdmpguxhqn(var1, var5.bltbyttwngqgzxowjpf(), var5.bytteyvhngibwugnnoe(), var6, var3);
      var5.bvgzgwrclrwtmyyzdmz(var8);
      return Math.min(var5.bhjfvyxsgudcgswdbor(), var3);
   }

   private double bkctflqpmnptkckehdv(bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw var1, double var2) {
      return Math.min(
         this.bdvblcilozgijbfkxed.bsjqcqrmdmavayhoczn(),
         var2 * Math.min(Math.max(1, this.field_22789 - 8) / Math.max(1.0, var1.width()), Math.max(1, this.field_22790 - 8) / Math.max(1.0, var1.height()))
      );
   }

   private void bnznesrisvczeyohhol() {
      this.bdvblcilozgijbfkxed.bevezzlhuekzhmrigpm();
      this.bdvblcilozgijbfkxed
         .bsqbgeizkuvoqfzjyux()
         .bvgzgwrclrwtmyyzdmz(
            this.bdvblcilozgijbfkxed.bsqbgeizkuvoqfzjyux().bhjfvyxsgudcgswdbor()
               + ((this.field_22789 - this.bdvblcilozgijbfkxed.width()) / 2.0 - this.bdvblcilozgijbfkxed.left())
                  / this.bdvblcilozgijbfkxed.bbjzseetjklyxvgadtu()
         );
      this.bdvblcilozgijbfkxed
         .bmmtzkufvdnzvngjkau()
         .bvgzgwrclrwtmyyzdmz(
            this.bdvblcilozgijbfkxed.bmmtzkufvdnzvngjkau().bhjfvyxsgudcgswdbor()
               + ((this.field_22790 - this.bdvblcilozgijbfkxed.height()) / 2.0 - this.bdvblcilozgijbfkxed.top())
                  / this.bdvblcilozgijbfkxed.bbjzseetjklyxvgadtu()
         );
   }

   public boolean method_25404(class_11908 var1) {
      if (var1.comp_4795() == 256) {
         if (this.bdoeyhilbmcojtsieeh >= 0) {
            this.bsshknuyotiunbabrqe(-1);
            this.blixfxrsmmxtnmlyqdc = null;
            this.bcbgeoxvdvrgmgphobc = -1;
            return true;
         } else {
            this.method_25419();
            return true;
         }
      } else if (var1.comp_4795() == 258) {
         if (!this.bztgttrrsahnuhswuhb()) {
            return true;
         } else {
            this.bsshknuyotiunbabrqe(
               this.bdoeyhilbmcojtsieeh < 0 ? (var1.method_74239() ? 2 : 0) : (this.bdoeyhilbmcojtsieeh + (var1.method_74239() ? 2 : 1)) % 3
            );
            return true;
         }
      } else if (this.bdoeyhilbmcojtsieeh >= 0) {
         if (var1.comp_4795() != 257 && var1.comp_4795() != 335) {
            this.bakawwxtemgrjkguuvv[this.bdoeyhilbmcojtsieeh].method_25404(var1);
            return true;
         } else {
            if (this.bztgttrrsahnuhswuhb()) {
               this.bsshknuyotiunbabrqe(-1);
            }

            return true;
         }
      } else {
         boolean var2 = (var1.comp_4797() & 2) != 0;
         if (!var2 || var1.comp_4795() != 90 && var1.comp_4795() != 89) {
            int var15 = var1.comp_4795() == 263 ? -1 : (var1.comp_4795() == 262 ? 1 : 0);
            int var16 = var1.comp_4795() == 265 ? -1 : (var1.comp_4795() == 264 ? 1 : 0);
            if (var15 == 0 && var16 == 0) {
               return super.method_25404(var1);
            } else {
               this.bdvblcilozgijbfkxed.bevezzlhuekzhmrigpm();
               btaomodwytqnozbssan.bkctflqpmnptkckehdv var5 = this.byrxfguzagtwndbbgvd();
               double var6 = class_310.method_1551().method_22683().method_4495();
               double var8 = this.bdvblcilozgijbfkxed.bsqbgeizkuvoqfzjyux().bkrdhceilmpkebderhj() ? this.bdvblcilozgijbfkxed.bbjzseetjklyxvgadtu() : 1.0 / var6;
               double var10 = this.bdvblcilozgijbfkxed.bmmtzkufvdnzvngjkau().bkrdhceilmpkebderhj()
                  ? this.bdvblcilozgijbfkxed.bbjzseetjklyxvgadtu()
                  : 1.0 / var6;
               double var12 = var1.method_74239() ? 10.0 : 1.0;
               bhoxsfmfzgalrtsyaxx.benumylyzzmtucdkghr var14 = bhoxsfmfzgalrtsyaxx.bkctflqpmnptkckehdv(
                  this.bpccskucqgzrdgcrvup(), var15 * var8 * var12, var16 * var10 * var12, this.field_22789, this.field_22790, 0.0
               );
               this.bdvblcilozgijbfkxed
                  .bsqbgeizkuvoqfzjyux()
                  .bvgzgwrclrwtmyyzdmz(
                     this.bdvblcilozgijbfkxed.bsqbgeizkuvoqfzjyux().bhjfvyxsgudcgswdbor()
                        + (var14.x() - this.bdvblcilozgijbfkxed.left()) / this.bdvblcilozgijbfkxed.bbjzseetjklyxvgadtu()
                  );
               this.bdvblcilozgijbfkxed
                  .bmmtzkufvdnzvngjkau()
                  .bvgzgwrclrwtmyyzdmz(
                     this.bdvblcilozgijbfkxed.bmmtzkufvdnzvngjkau().bhjfvyxsgudcgswdbor()
                        + (var14.y() - this.bdvblcilozgijbfkxed.top()) / this.bdvblcilozgijbfkxed.bbjzseetjklyxvgadtu()
                  );
               this.benumylyzzmtucdkghr(var5);
               return true;
            }
         } else {
            ArrayDeque var3 = var1.comp_4795() == 90 ? this.bekexdjpanovnpoxkea : this.bpxmgilpzfueyoejjqm;
            ArrayDeque var4 = var1.comp_4795() == 90 ? this.bpxmgilpzfueyoejjqm : this.bekexdjpanovnpoxkea;
            if (!var3.isEmpty()) {
               bkctflqpmnptkckehdv(var4, this.byrxfguzagtwndbbgvd());
               this.bkctflqpmnptkckehdv((btaomodwytqnozbssan.bkctflqpmnptkckehdv)var3.removeLast());
            }

            return true;
         }
      }
   }

   public boolean method_25400(class_11905 var1) {
      if (this.bdoeyhilbmcojtsieeh < 0) {
         return false;
      } else {
         String var2 = var1.method_74226();
         if (var2.matches("[0-9+.,-]")) {
            this.bakawwxtemgrjkguuvv[this.bdoeyhilbmcojtsieeh].method_25400(var1);
         }

         return true;
      }
   }

   private btaomodwytqnozbssan.bkctflqpmnptkckehdv byrxfguzagtwndbbgvd() {
      return new btaomodwytqnozbssan.bkctflqpmnptkckehdv(
         this.bdvblcilozgijbfkxed.bsqbgeizkuvoqfzjyux().bhjfvyxsgudcgswdbor(),
         this.bdvblcilozgijbfkxed.bmmtzkufvdnzvngjkau().bhjfvyxsgudcgswdbor(),
         this.bdvblcilozgijbfkxed.bmdswfdromwxdmjjigo().bhjfvyxsgudcgswdbor()
      );
   }

   private void bkctflqpmnptkckehdv(btaomodwytqnozbssan.bkctflqpmnptkckehdv var1) {
      this.bdvblcilozgijbfkxed.bmdswfdromwxdmjjigo().bvgzgwrclrwtmyyzdmz(var1.scale);
      this.bdvblcilozgijbfkxed.bsqbgeizkuvoqfzjyux().bvgzgwrclrwtmyyzdmz(var1.x);
      this.bdvblcilozgijbfkxed.bmmtzkufvdnzvngjkau().bvgzgwrclrwtmyyzdmz(var1.y);
   }

   private void benumylyzzmtucdkghr(btaomodwytqnozbssan.bkctflqpmnptkckehdv var1) {
      if (!var1.equals(this.byrxfguzagtwndbbgvd())) {
         bkctflqpmnptkckehdv(this.bekexdjpanovnpoxkea, var1);
         this.bpxmgilpzfueyoejjqm.clear();
      }
   }

   private static void bkctflqpmnptkckehdv(ArrayDeque<btaomodwytqnozbssan.bkctflqpmnptkckehdv> var0, btaomodwytqnozbssan.bkctflqpmnptkckehdv var1) {
      if (var0.size() >= 32) {
         var0.removeFirst();
      }

      var0.addLast(var1);
   }

   private bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw bpccskucqgzrdgcrvup() {
      return new bhoxsfmfzgalrtsyaxx.bfxqezogxjgsojjjzvw(
         this.bdvblcilozgijbfkxed.left(), this.bdvblcilozgijbfkxed.top(), this.bdvblcilozgijbfkxed.width(), this.bdvblcilozgijbfkxed.height()
      );
   }

   private class_11909 bkctflqpmnptkckehdv(class_11909 var1) {
      return new class_11909(
         (var1.comp_4798() - this.bffadeklrozxylcjavl) / this.basbxaaossmqeqsmfyy - 6.0,
         (var1.comp_4799() - this.bulrkouekuxjyeuhlou) / this.basbxaaossmqeqsmfyy,
         var1.comp_4800()
      );
   }

   private static boolean bkctflqpmnptkckehdv(double var0, double var2, double var4, double var6, double var8, double var10) {
      return var0 >= var4 && var2 >= var6 && var0 <= var4 + var8 && var2 <= var6 + var10;
   }

   private static String bmxhdmsyyewusypwexs(double var0) {
      return BigDecimal.valueOf(var0).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
   }

   public void method_25419() {
      bmwotcneisoiblmrzis.bnfsjssiznyobzrreom();
      class_310.method_1551().method_1507(this.btfofebhdbgotrlgcda);
   }

   public boolean method_25421() {
      return false;
   }

   private record bkctflqpmnptkckehdv(double x, double y, double scale) {
   }
}
