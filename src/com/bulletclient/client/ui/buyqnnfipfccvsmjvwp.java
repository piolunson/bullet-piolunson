package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.util.bdbvqfgrrnlykvtdejv;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.joml.Matrix3x2fStack;

public class buyqnnfipfccvsmjvwp extends class_437 {
   private static final int bjeqhrnicizpryodyvr = 168;
   private static final int bytzstjprapuogwzeqc = 320;
   private static final int bzdrecykrupsdnjxxmw = 20;
   private static final int bincmzmjvanpxjjcbgo = 13;
   private static final int bijdjagzotvzqbgqqjh = 18;
   private static final int btcenlkdkumlmlwtrqc = 20;
   private static final int bitclpnpdqyqvwjvblo = 12;
   private static final float bckzgbceumebtdcnazp = 0.22F;
   private static final String boswiakndeytftfizsp = "ESC back  |  right-click resets a setting";
   private static final String boetogxdaqzfnnjqefm = "this module has no settings";
   private static final String btbyscgocdsfzmvtrhf = "Keybind";
   private static final String bbbhnywaxafgounpqjh = "press a key";
   private static final String bifmmqkehtnssfsmvbd = "NONE";
   private final com.bulletclient.client.module.bvvjsfohvxmiundfxqx bvdzafhmflmullmmnzp;
   private final class_437 bgfleinchtwuuvwzyfa;
   private final List<com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz> bkngmdwpukcbcqbmivn = new ArrayList();
   private com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz bmzqvfkpncwwksxpwgm;
   private final com.bulletclient.client.ui.component.bimobfjadcpavqmkrgb bgwvlrkrwgseatpsbzk;
   private int bnkglwqduukbdazriee;
   private int bqknvtbewgywjvqdyrh;
   private int bdsfxnnzjmrnjpbxlvg;
   private int btnhxdugyyxdpeyqywd;
   private float bavulbzacwxhuaqwlmj = 1.0F;
   private int bfzxtdvusmogbmuinlb;
   private int bllysytnyfowxuhyrmk;
   private int bpqaivrnsxtoimsunvs;
   private int bqaixseeayzwdkrasfe;
   private int bnxhonzjjandotkzzpl = 168;
   private int bapseqnexydgzuxzfpi;
   private int bhgvicztkhmnhcjgncv;
   private int bzfuhbxvxcpbedbzapc;
   private int bydswcsbaeglpvikuth;
   private float bmuioepalltbamknjby;
   private float bxhexqmryeyrijvhplc;
   private int bgjiimxvttebqeggkbp;

   public buyqnnfipfccvsmjvwp(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1, class_437 var2) {
      super(class_2561.method_43470(com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(var1.bbmhjtpwzmcvrguvfwy())));
      this.bvdzafhmflmullmmnzp = var1;
      this.bgfleinchtwuuvwzyfa = var2;
      this.boteiweuczsniunuazc();
      this.bgwvlrkrwgseatpsbzk = this.bmzqvfkpncwwksxpwgm instanceof com.bulletclient.client.ui.component.bhxqotgssmnhsolyerz var3
         ? var3.bqyodzgymilkptufdrf()
         : null;
   }

   public static class_437 bkctflqpmnptkckehdv(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0, class_437 var1) {
      return (class_437)(var0 instanceof com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var2
         ? new bsxubcxqdnuuobulofm(var2, var1)
         : new bdratrbhkavtflktchi(var0, var1));
   }

   private void boteiweuczsniunuazc() {
      List var1 = this.bvdzafhmflmullmmnzp.brunfjlqjtmxsooqzzx();
      if (var1 != null) {
         if (this.bvdzafhmflmullmmnzp instanceof com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr var2) {
            this.bmzqvfkpncwwksxpwgm = new com.bulletclient.client.ui.component.bfxqezogxjgsojjjzvw(var2);
         } else if (this.bvdzafhmflmullmmnzp instanceof com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp var3) {
            this.bmzqvfkpncwwksxpwgm = new com.bulletclient.client.ui.component.bdyoawrbljahdmcyqqi(var3);
         } else if (!(this.bvdzafhmflmullmmnzp instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw)
            && !(this.bvdzafhmflmullmmnzp instanceof com.bulletclient.client.module.modules.render.bqvfnbleutdmpguxhqn)) {
            if (this.bvdzafhmflmullmmnzp instanceof com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek var4) {
               this.bmzqvfkpncwwksxpwgm = new com.bulletclient.client.ui.component.barmyywqevseuzkmjfd(var4);
            } else if (this.bvdzafhmflmullmmnzp instanceof com.bulletclient.client.module.modules.render.bylqppvrivjcegolaag
               || this.bvdzafhmflmullmmnzp instanceof com.bulletclient.client.module.modules.render.bszckwcugsbsuzhekpq) {
               this.bmzqvfkpncwwksxpwgm = new com.bulletclient.client.ui.component.bhxqotgssmnhsolyerz(this.bvdzafhmflmullmmnzp);
            }
         } else {
            this.bmzqvfkpncwwksxpwgm = new com.bulletclient.client.ui.component.btktsyzjpevueiiqpxe(this.bvdzafhmflmullmmnzp);
         }

         for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var13 : var1) {
            if (var13 instanceof com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var14) {
               this.bkngmdwpukcbcqbmivn.add(new com.bulletclient.client.ui.component.bqvfnbleutdmpguxhqn(var14));
            } else if (var13 instanceof com.bulletclient.client.module.setting.benumylyzzmtucdkghr var17) {
               this.bkngmdwpukcbcqbmivn.add(new com.bulletclient.client.ui.component.bxdqzobyltkxlokvcvp(var17));
            } else if (var13 instanceof com.bulletclient.client.module.setting.bkctflqpmnptkckehdv var6) {
               this.bkngmdwpukcbcqbmivn
                  .add(
                     new com.bulletclient.client.ui.component.bgwhwihbukxgcmfkmlw(
                        var13.bbmhjtpwzmcvrguvfwy() + " - " + var6.bkjoszxiendzkvgteks(), var6::byymbvofsdiaiafxucy
                     )
                  );
            } else if (var13 instanceof com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw var7) {
               this.bkngmdwpukcbcqbmivn.add(new com.bulletclient.client.ui.component.bsxubcxqdnuuobulofm(var7));
            } else if (var13 instanceof com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var8) {
               this.bkngmdwpukcbcqbmivn.add(new com.bulletclient.client.ui.component.bssjifcbliuubueddkh(var8));
            } else if (var13 instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var9) {
               this.bkngmdwpukcbcqbmivn.add(new com.bulletclient.client.ui.component.bzujzkwqutjsgvveokp(var9));
            } else if (var13 instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz var10) {
               this.bkngmdwpukcbcqbmivn.add(new com.bulletclient.client.ui.component.bowcxqfcmiqxuqqpbbc(var10));
            } else if (var13 instanceof com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr var11) {
               this.bkngmdwpukcbcqbmivn.add(new com.bulletclient.client.ui.component.brdmrfeixepxqautxdi(var11));
            }
         }

         if (this.bvdzafhmflmullmmnzp.bhlbjwbsffigvldrbic() != null) {
            this.bkngmdwpukcbcqbmivn.add(new com.bulletclient.client.ui.component.bgwhwihbukxgcmfkmlw("Edit Position", () -> {
               bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
               class_310.method_1551().method_1507(new btaomodwytqnozbssan(this.bvdzafhmflmullmmnzp, this));
            }));
         }

         if (!var1.isEmpty()) {
            this.bkngmdwpukcbcqbmivn
               .add(
                  new com.bulletclient.client.ui.component.bgwhwihbukxgcmfkmlw(
                     "Reset Settings",
                     "Click again to confirm",
                     () -> var1.forEach(com.bulletclient.client.module.setting.bssjifcbliuubueddkh::bobwzwehhhdsnmvhjhg)
                  )
               );
         }
      }
   }

   protected void method_25426() {
      super.method_25426();
      if (this.bgwvlrkrwgseatpsbzk != null) {
         this.bgwvlrkrwgseatpsbzk.bfnovcydpakgdbvmmtz();
      }

      com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
      com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
      this.bxhexqmryeyrijvhplc = bxlrbwggitbjmynjyzm.bhivfippnewpzelkqkh();
      int var1 = this.field_22793
            .method_1727(com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(this.bvdzafhmflmullmmnzp.bbmhjtpwzmcvrguvfwy()))
         + 40;

      for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var3 : this.bkngmdwpukcbcqbmivn) {
         var1 = Math.max(var1, var3.brtrqdjaojhkiehriqq(this.field_22793));
      }

      this.bgjiimxvttebqeggkbp = Math.max(var1, this.field_22793.method_1727("ESC back  |  right-click resets a setting") + 10);
      if (this.bmzqvfkpncwwksxpwgm != null) {
         this.bdsfxnnzjmrnjpbxlvg = this.bmzqvfkpncwwksxpwgm.brtrqdjaojhkiehriqq(this.field_22793);
         this.btnhxdugyyxdpeyqywd = this.bmzqvfkpncwwksxpwgm.bcbqlqxprgilaoyqcgq(0, 0);
      }
   }

   private int befdkyxdvwlsgqbwruu(double var1) {
      return (int)(var1 / this.bavulbzacwxhuaqwlmj);
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      super.method_25394(var1, var2, var3, var4);
      bxlrbwggitbjmynjyzm.bciumsovdbasitjkamh();
      class_327 var5 = class_310.method_1551().field_1772;
      int var6 = var1.method_51421();
      int var7 = var1.method_51443();
      this.bnxhonzjjandotkzzpl = Math.max(168, Math.min(320, this.bgjiimxvttebqeggkbp + 10));
      int var8 = this.bnxhonzjjandotkzzpl + 40 + (this.bmzqvfkpncwwksxpwgm == null ? 0 : this.bdsfxnnzjmrnjpbxlvg + 12);
      int var9 = Math.max(91, this.btnhxdugyyxdpeyqywd) + 40;
      this.bavulbzacwxhuaqwlmj = bppcmjrmxvophcgjrur.bkctflqpmnptkckehdv(this.field_22787, var6, var7, var8, var9);
      int var10 = (int)(var6 / this.bavulbzacwxhuaqwlmj);
      int var11 = (int)(var7 / this.bavulbzacwxhuaqwlmj);
      var2 = this.befdkyxdvwlsgqbwruu(var2);
      var3 = this.befdkyxdvwlsgqbwruu(var3);
      int var12 = bxlrbwggitbjmynjyzm.accent();
      float var13 = bxlrbwggitbjmynjyzm.bpjeeevzcgritffingy()
         ? bxlrbwggitbjmynjyzm.bzkstwxwvmfnbzwwxya((bxlrbwggitbjmynjyzm.bhivfippnewpzelkqkh() - this.bxhexqmryeyrijvhplc) / 0.22F)
         : 1.0F;
      var1.method_25294(0, 0, var6, var7, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bojhnlioptmdeivewmd, var13));
      int var14 = bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu;
      int var15 = bxlrbwggitbjmynjyzm.bxeccjobrwyuovffpqd;
      bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu = this.bnxhonzjjandotkzzpl - 10;
      bxlrbwggitbjmynjyzm.bxeccjobrwyuovffpqd = var11;
      Matrix3x2fStack var16 = var1.method_51448();
      var16.pushMatrix();
      var16.scale(this.bavulbzacwxhuaqwlmj, this.bavulbzacwxhuaqwlmj);

      try {
         int var17 = 0;

         for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var19 : this.bkngmdwpukcbcqbmivn) {
            if (var19.byujcccqxqocacdifvs()) {
               var17 += var19.bcbqlqxprgilaoyqcgq(0, var17);
            }
         }

         this.bapseqnexydgzuxzfpi = var17;
         int var31 = var11 - 20 - 18 - 13 - 40;
         this.bqaixseeayzwdkrasfe = Math.max(18, Math.min(this.bapseqnexydgzuxzfpi, Math.max(40, var31)));
         this.bzfuhbxvxcpbedbzapc = Math.max(0, this.bapseqnexydgzuxzfpi - this.bqaixseeayzwdkrasfe);
         if (this.bhgvicztkhmnhcjgncv > this.bzfuhbxvxcpbedbzapc) {
            this.bhgvicztkhmnhcjgncv = this.bzfuhbxvxcpbedbzapc;
         }

         if (this.bhgvicztkhmnhcjgncv < 0) {
            this.bhgvicztkhmnhcjgncv = 0;
         }

         int var32 = 20 + this.bqaixseeayzwdkrasfe + 18 + 13;
         this.bfzxtdvusmogbmuinlb = bghnyqmsipbfbcztnyh.brtrqdjaojhkiehriqq(var10, this.bnxhonzjjandotkzzpl, this.bdsfxnnzjmrnjpbxlvg, 20, 12);
         this.bllysytnyfowxuhyrmk = (var11 - var32) / 2;
         this.bpqaivrnsxtoimsunvs = this.bllysytnyfowxuhyrmk + 20;
         if (this.bmzqvfkpncwwksxpwgm != null) {
            this.bnkglwqduukbdazriee = var10 - 20 - this.bdsfxnnzjmrnjpbxlvg;
            this.bqknvtbewgywjvqdyrh = Math.max(20, Math.min(this.bllysytnyfowxuhyrmk + 20, var11 - 20 - this.btnhxdugyyxdpeyqywd));
            bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu = this.bdsfxnnzjmrnjpbxlvg;
            this.bmzqvfkpncwwksxpwgm.bcbqlqxprgilaoyqcgq(this.bnkglwqduukbdazriee, this.bqknvtbewgywjvqdyrh);
            bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu = this.bnxhonzjjandotkzzpl - 10;
         }

         int var20 = this.bpqaivrnsxtoimsunvs - this.bhgvicztkhmnhcjgncv;

         for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var22 : this.bkngmdwpukcbcqbmivn) {
            if (var22.byujcccqxqocacdifvs()) {
               var20 += var22.bcbqlqxprgilaoyqcgq(this.bfzxtdvusmogbmuinlb + 5, var20);
            }
         }

         bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var1, this.bfzxtdvusmogbmuinlb, this.bllysytnyfowxuhyrmk, this.bnxhonzjjandotkzzpl, var32, 4, -1728053248);
         com.bulletclient.client.ui.component.bqvdvpmbaqjnapcphxm.bkctflqpmnptkckehdv(
            var1,
            this.bfzxtdvusmogbmuinlb,
            this.bllysytnyfowxuhyrmk,
            this.bnxhonzjjandotkzzpl,
            var32,
            9,
            bxlrbwggitbjmynjyzm.bwktssblxjidiusrrdb,
            bxlrbwggitbjmynjyzm.bzkjhjyquffghlsqylo,
            true,
            true
         );
         brtrqdjaojhkiehriqq(var1, this.bfzxtdvusmogbmuinlb, this.bllysytnyfowxuhyrmk, this.bnxhonzjjandotkzzpl, var32);
         com.bulletclient.client.ui.component.bqvdvpmbaqjnapcphxm.bkctflqpmnptkckehdv(
            var1,
            this.bfzxtdvusmogbmuinlb,
            this.bllysytnyfowxuhyrmk,
            this.bnxhonzjjandotkzzpl,
            20,
            9,
            bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.bcmzbqrchftbbvgmkwh, bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), 0.22F),
            bxlrbwggitbjmynjyzm.blspwgfkgznpvjrbziw,
            true,
            false
         );
         com.bulletclient.client.ui.component.bqvdvpmbaqjnapcphxm.bkctflqpmnptkckehdv(
            var1,
            this.bfzxtdvusmogbmuinlb,
            this.bllysytnyfowxuhyrmk + 20 - 1,
            this.bnxhonzjjandotkzzpl,
            bxlrbwggitbjmynjyzm.bhivfippnewpzelkqkh() * 0.16F % 1.0F,
            bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(),
            bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
         );
         int var33 = bdluwaykotlusfilabl.benumylyzzmtucdkghr(var5, this.bllysytnyfowxuhyrmk, 20);
         boolean var34 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var2, var3, this.bfzxtdvusmogbmuinlb, this.bllysytnyfowxuhyrmk, this.bnxhonzjjandotkzzpl, 20);
         bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
            var1, var5, "<", this.bfzxtdvusmogbmuinlb + 5, var33, var34 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
         );
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(
            var1,
            var5,
            com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(this.bvdzafhmflmullmmnzp.bbmhjtpwzmcvrguvfwy()),
            this.bfzxtdvusmogbmuinlb,
            this.bnxhonzjjandotkzzpl,
            var33,
            bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc
         );
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
            var1,
            var5,
            this.bvdzafhmflmullmmnzp.bevhdrdxcaanqqemhim() ? "ON" : "OFF",
            this.bfzxtdvusmogbmuinlb + this.bnxhonzjjandotkzzpl - 5,
            var33,
            this.bvdzafhmflmullmmnzp.bevhdrdxcaanqqemhim() ? var12 : bxlrbwggitbjmynjyzm.buoezzkdawkuvqljuoz
         );
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, this.bfzxtdvusmogbmuinlb, this.bpqaivrnsxtoimsunvs, this.bnxhonzjjandotkzzpl, this.bqaixseeayzwdkrasfe);

         for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var24 : this.bkngmdwpukcbcqbmivn) {
            var24.bqvfnbleutdmpguxhqn(var1, var5, var2, var3);
         }

         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
         if (this.bzfuhbxvxcpbedbzapc > 0) {
            int var35 = Math.max(8, this.bqaixseeayzwdkrasfe * this.bqaixseeayzwdkrasfe / Math.max(this.bapseqnexydgzuxzfpi, 1));
            int var36 = this.bqaixseeayzwdkrasfe - var35;
            int var25 = this.bpqaivrnsxtoimsunvs + (var36 > 0 ? this.bhgvicztkhmnhcjgncv * var36 / this.bzfuhbxvxcpbedbzapc : 0);
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
               var1, this.bfzxtdvusmogbmuinlb + this.bnxhonzjjandotkzzpl - 2 - 2, this.bpqaivrnsxtoimsunvs, 2, this.bqaixseeayzwdkrasfe, 872415231
            );
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, this.bfzxtdvusmogbmuinlb + this.bnxhonzjjandotkzzpl - 2 - 2, var25, 2, var35, 1, var12);
         }

         if (this.bkngmdwpukcbcqbmivn.isEmpty()) {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(
               var1,
               var5,
               "this module has no settings",
               this.bfzxtdvusmogbmuinlb,
               this.bnxhonzjjandotkzzpl,
               bdluwaykotlusfilabl.benumylyzzmtucdkghr(var5, this.bpqaivrnsxtoimsunvs, this.bqaixseeayzwdkrasfe),
               bxlrbwggitbjmynjyzm.buoezzkdawkuvqljuoz
            );
         }

         this.bfxqezogxjgsojjjzvw(var1, var5, var2, var3, var12);
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, this.bfzxtdvusmogbmuinlb + 5, this.bydswcsbaeglpvikuth + 18, this.bnxhonzjjandotkzzpl - 10, 1, 352321535);
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(
            var1,
            var5,
            "ESC back  |  right-click resets a setting",
            this.bfzxtdvusmogbmuinlb,
            this.bnxhonzjjandotkzzpl,
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var5, this.bydswcsbaeglpvikuth + 18, 13),
            bxlrbwggitbjmynjyzm.buoezzkdawkuvqljuoz
         );
         if (this.bmzqvfkpncwwksxpwgm != null) {
            this.bmzqvfkpncwwksxpwgm.bqvfnbleutdmpguxhqn(var1, var5, var2, var3);
         }

         if (var13 < 1.0F) {
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
               var1,
               this.bfzxtdvusmogbmuinlb - 4,
               this.bllysytnyfowxuhyrmk - 4,
               this.bnxhonzjjandotkzzpl + 8,
               var32 + 8,
               bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bojhnlioptmdeivewmd, 1.0F - var13)
            );
            if (this.bmzqvfkpncwwksxpwgm != null) {
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
                  var1,
                  this.bnkglwqduukbdazriee,
                  this.bqknvtbewgywjvqdyrh,
                  this.bdsfxnnzjmrnjpbxlvg,
                  this.btnhxdugyyxdpeyqywd,
                  bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bojhnlioptmdeivewmd, 1.0F - var13)
               );
            }
         }

         bxanmmhnpahbrczmxmt.bsxubcxqdnuuobulofm(var1, var5, var10, var11);
      } finally {
         var16.popMatrix();
         bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu = var14;
         bxlrbwggitbjmynjyzm.bxeccjobrwyuovffpqd = var15;
      }
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      int var3 = this.befdkyxdvwlsgqbwruu(var1.comp_4798());
      int var4 = this.befdkyxdvwlsgqbwruu(var1.comp_4799());
      int var5 = var1.method_74245();
      if (this.bgwvlrkrwgseatpsbzk != null && this.bgwvlrkrwgseatpsbzk.bdibcdiylgblhqvgqrd(var3, var4)) {
         return true;
      } else if (this.bmzqvfkpncwwksxpwgm != null
         && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
            var3, var4, this.bnkglwqduukbdazriee, this.bqknvtbewgywjvqdyrh, this.bdsfxnnzjmrnjpbxlvg, this.btnhxdugyyxdpeyqywd
         )) {
         com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
         this.bmzqvfkpncwwksxpwgm.bdmvtagzavpyabgrtov(var3, var4, var5);
         return true;
      } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.bfzxtdvusmogbmuinlb, this.bllysytnyfowxuhyrmk, this.bnxhonzjjandotkzzpl, 20)) {
         this.bnfsjssiznyobzrreom();
         return true;
      } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.bfzxtdvusmogbmuinlb, this.bydswcsbaeglpvikuth, this.bnxhonzjjandotkzzpl, 18)) {
         com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu
               == this.bvdzafhmflmullmmnzp
            ? null
            : this.bvdzafhmflmullmmnzp;
         bmwotcneisoiblmrzis.tick();
         return true;
      } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var3, var4, this.bfzxtdvusmogbmuinlb, this.bpqaivrnsxtoimsunvs, this.bnxhonzjjandotkzzpl, this.bqaixseeayzwdkrasfe
      )) {
         com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();

         for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var7 : this.bkngmdwpukcbcqbmivn) {
            if (var7.bdmvtagzavpyabgrtov(var3, var4, var5)) {
               return true;
            }
         }

         return true;
      } else {
         com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
         return true;
      }
   }

   public boolean method_25406(class_11909 var1) {
      if (this.bgwvlrkrwgseatpsbzk != null
         && this.bgwvlrkrwgseatpsbzk
            .brjmflnnuwtobramjjj(this.befdkyxdvwlsgqbwruu(var1.comp_4798()), this.befdkyxdvwlsgqbwruu(var1.comp_4799()), var1.method_74245())) {
         return true;
      } else {
         for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var3 : this.bkngmdwpukcbcqbmivn) {
            var3.bjuvotlyyzjjymyspgr();
         }

         if (this.bmzqvfkpncwwksxpwgm != null) {
            this.bmzqvfkpncwwksxpwgm.bjuvotlyyzjjymyspgr();
         }

         return super.method_25406(var1);
      }
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      int var6 = this.befdkyxdvwlsgqbwruu(var1.comp_4798());
      int var7 = this.befdkyxdvwlsgqbwruu(var1.comp_4799());
      if (this.bgwvlrkrwgseatpsbzk != null && this.bgwvlrkrwgseatpsbzk.bjrnybiyapgcamqtjwh()) {
         if (var1.method_74245() == 0) {
            this.bgwvlrkrwgseatpsbzk.bibtpzeosqcslbgzcnv(var6, var7);
         }

         return true;
      } else if (this.bmzqvfkpncwwksxpwgm instanceof com.bulletclient.client.ui.component.bdyoawrbljahdmcyqqi var8 && var8.bevffpasdvocwfswozj()) {
         if (var1.method_74245() == 0) {
            var8.bgwhohbsujpuiemlvcw(var6, var7);
         }

         return true;
      } else {
         for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var11 : this.bkngmdwpukcbcqbmivn) {
            var11.bgwhohbsujpuiemlvcw(var6, var7);
         }

         if (this.bmzqvfkpncwwksxpwgm != null) {
            this.bmzqvfkpncwwksxpwgm.bgwhohbsujpuiemlvcw(var6, var7);
         }

         return super.method_25403(var1, var2, var4);
      }
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      int var9 = this.befdkyxdvwlsgqbwruu(var1);
      int var10 = this.befdkyxdvwlsgqbwruu(var3);
      if (this.bgwvlrkrwgseatpsbzk != null && this.bgwvlrkrwgseatpsbzk.benumylyzzmtucdkghr(var9, var10, var7)) {
         return true;
      } else if (bppcmjrmxvophcgjrur.bmmkgxmjvlxlvmqsszn(var7)) {
         return true;
      } else if (this.bmzqvfkpncwwksxpwgm != null && this.bmzqvfkpncwwksxpwgm.bkctflqpmnptkckehdv(var9, var10, var7)) {
         return true;
      } else if (!bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var9, var10, this.bfzxtdvusmogbmuinlb, this.bpqaivrnsxtoimsunvs, this.bnxhonzjjandotkzzpl, this.bqaixseeayzwdkrasfe
      )) {
         return true;
      } else {
         for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var12 : this.bkngmdwpukcbcqbmivn) {
            if (var12.bkctflqpmnptkckehdv(var9, var10, var7)) {
               return true;
            }
         }

         this.bhgvicztkhmnhcjgncv -= (int)(var7 * 14.0 * 2.0);
         if (this.bhgvicztkhmnhcjgncv < 0) {
            this.bhgvicztkhmnhcjgncv = 0;
         }

         if (this.bhgvicztkhmnhcjgncv > this.bzfuhbxvxcpbedbzapc) {
            this.bhgvicztkhmnhcjgncv = this.bzfuhbxvxcpbedbzapc;
         }

         return true;
      }
   }

   public boolean method_25404(class_11908 var1) {
      if (this.bgwvlrkrwgseatpsbzk != null && var1.comp_4795() == 256 && this.bgwvlrkrwgseatpsbzk.bjdfjoitzqiebvuewol()) {
         return true;
      } else if (com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu == this.bvdzafhmflmullmmnzp) {
         return this.bmsiagvvqmtpsklemjm(var1.comp_4795());
      } else {
         com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var2 = com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bxvijvaqvhefruntrzu();
         if (var2 != null && var2.bcyeaqzclempixplgps(var1.comp_4795())) {
            return true;
         } else if (var1.comp_4795() == 256) {
            this.bnfsjssiznyobzrreom();
            return true;
         } else {
            return super.method_25404(var1);
         }
      }
   }

   public boolean method_25400(class_11905 var1) {
      com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var2 = com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bxvijvaqvhefruntrzu();
      return var2 != null && var2.bemadpbezbjpanvlflj(var1.method_74226()) ? true : super.method_25400(var1);
   }

   private static void brtrqdjaojhkiehriqq(class_332 var0, int var1, int var2, int var3, int var4) {
      int var5 = 352321535;
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var1 + 2, var2, var3 - 4, 1, var5);
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var1 + 2, var2 + var4 - 1, var3 - 4, 1, var5);
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var1, var2 + 2, 1, var4 - 4, var5);
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var1 + var3 - 1, var2 + 2, 1, var4 - 4, var5);
   }

   private boolean bmsiagvvqmtpsklemjm(int var1) {
      if (var1 == 256) {
         com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
         bmwotcneisoiblmrzis.bnfsjssiznyobzrreom();
         return true;
      } else if (var1 == 259 || var1 == 261) {
         this.bvdzafhmflmullmmnzp.bxlrbwggitbjmynjyzm(-1);
         com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
         ConfigManager.save();
         bmwotcneisoiblmrzis.bpskbznkvmhcbkdfnsl(false);
         return true;
      } else if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.bqxsflxqfxassmhtdkz(var1)) {
         return true;
      } else {
         this.bvdzafhmflmullmmnzp.bxlrbwggitbjmynjyzm(var1);
         com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
         ConfigManager.save();
         bmwotcneisoiblmrzis.bpskbznkvmhcbkdfnsl(true);
         return true;
      }
   }

   private void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4, int var5) {
      this.bydswcsbaeglpvikuth = this.bpqaivrnsxtoimsunvs + this.bqaixseeayzwdkrasfe;
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, this.bfzxtdvusmogbmuinlb + 5, this.bydswcsbaeglpvikuth, this.bnxhonzjjandotkzzpl - 10, 1, 352321535);
      boolean var6 = com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu == this.bvdzafhmflmullmmnzp;
      boolean var7 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.bfzxtdvusmogbmuinlb, this.bydswcsbaeglpvikuth, this.bnxhonzjjandotkzzpl, 18);
      this.bmuioepalltbamknjby = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(this.bmuioepalltbamknjby, var6 ? 1.0F : (var7 ? 0.55F : 0.0F), 300.0F);
      if (this.bmuioepalltbamknjby > 0.01F) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
            var1,
            this.bfzxtdvusmogbmuinlb + 1,
            this.bydswcsbaeglpvikuth + 1,
            this.bnxhonzjjandotkzzpl - 2,
            17,
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var5, 0.12F * this.bmuioepalltbamknjby)
         );
      }

      int var8 = bdluwaykotlusfilabl.benumylyzzmtucdkghr(var2, this.bydswcsbaeglpvikuth, 18);
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
         var1,
         var2,
         "Keybind",
         this.bfzxtdvusmogbmuinlb + 5,
         var8,
         this.bmuioepalltbamknjby > 0.01F ? bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
      );
      String var9 = var6
         ? "press a key"
         : (
            this.bvdzafhmflmullmmnzp.bfyoefwtzwryvbrwncu() == -1
               ? "NONE"
               : bdbvqfgrrnlykvtdejv.baoaaiqfpbwpslyxaui(this.bvdzafhmflmullmmnzp.bfyoefwtzwryvbrwncu())
         );
      int var10 = var2.method_1727(var9) + 8;
      int var11 = this.bfzxtdvusmogbmuinlb + this.bnxhonzjjandotkzzpl - 5 - var10;
      int var12 = this.bydswcsbaeglpvikuth + 3;
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var11, var12, var10, 11, 3, 452984831);
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, var11, var12, var10, 11, 3, var6 ? var5 : 587202559);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var2, var9, var11, var10, var12 + 2, var6 ? var5 : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml);
   }

   private void bnfsjssiznyobzrreom() {
      com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
      bmwotcneisoiblmrzis.bnfsjssiznyobzrreom();
      com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
      class_310.method_1551().method_1507(this.bgfleinchtwuuvwzyfa);
   }

   public void method_25432() {
      if (this.bgwvlrkrwgseatpsbzk != null) {
         this.bgwvlrkrwgseatpsbzk.bfnovcydpakgdbvmmtz();
      }

      super.method_25432();
   }

   public boolean method_25421() {
      return false;
   }
}
