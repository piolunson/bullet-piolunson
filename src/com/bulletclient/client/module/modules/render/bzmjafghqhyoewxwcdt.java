package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.boqdqcsleionnxvtguc;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.barhzyuezaudmtvsglg;
import com.bulletclient.client.util.bbawrqlcjharerstnpe;
import com.bulletclient.client.util.bbmhjtpwzmcvrguvfwy;
import com.bulletclient.client.util.bfqspasvqkyjpaivmkp;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bgolqzmnimxmyfggbns;
import com.bulletclient.client.util.bhaemggilaphpjqzzhn;
import com.bulletclient.client.util.bjyedcqanizftwwfnec;
import com.bulletclient.client.util.brlhurpufknvxxtnlng;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.btxzuiqqmmlveplkuvt;
import com.bulletclient.client.util.bvnzeoacxveukyzsydh;
import com.bulletclient.client.util.bzmveneirjkmrmmpmil;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_3966;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_4597.class_4598;

public final class bzmjafghqhyoewxwcdt extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final int baahlelfovffbxunrrz = 48;
   private static final int bsgwdfzagzhllfwsflh = 6;
   private static final long bgwptdlqxvkiytrbguo = 150000000L;
   private static final long bsgzsjuneymimtprgmj = 240000000L;
   private static final float bxobskryjahclpgouwg = 2.5F;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bidzykcthrfhhagcvqu;
   private final boolean bewlzqzwkaeglsbmfsx;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfxvwdkrvnzuisjwjhm;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bamomlpdtigqlivckoz;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bttefhrptuitdrhktti;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brtjlwdubbcsdkcdqab;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpehqseduewwuoomabp;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blkwdhscwhavssfpbri;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bhlzlihvlnbnmeymast;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btpzvgtuyjynlzwrrix;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bquuvpwzdujvtuwcuyk;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnbvzavjqmmilrkjfny;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzpdpejdywhliyzvqzl;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzdroynuqaxvalymjmb;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgiusvixpakwpsudshe;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvfuajffaoxiuocabma;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bivqqcaxdfwdxqarzvb;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjbhpaysusfvppxpsyy;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bizncqcxbxfnpvwkfxs;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsmfukifsjokusujjwr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvvgbmgerhqtpykvitl;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqyzpbsgggaucsqrltg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbajyyoftjavvfianwk;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzcitbrloliydflghyj;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhoyjexqycngkvlcitc;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bmhhyszcghydpucvrik;
   private final float[] bwubdzpspkkwhdmkfgp = new float[2592];
   private final int[] bhjevtnviysitheqfdb = new int[864];
   private int bxgjshlgpvjrmnezgaa;
   private final bgolqzmnimxmyfggbns bfsnpgtielihmardzjq = new bgolqzmnimxmyfggbns();
   private final bgolqzmnimxmyfggbns bxrowrtddllbztfcqwu = new bgolqzmnimxmyfggbns();
   private final bgolqzmnimxmyfggbns blxcpospbazxyxmlesq = new bgolqzmnimxmyfggbns();
   private final bzmveneirjkmrmmpmil bcbwgtkoxahymeklfxj = new bzmveneirjkmrmmpmil();
   private final brlhurpufknvxxtnlng bixvspqkvydheqxgwjf = new brlhurpufknvxxtnlng();
   private final bfqspasvqkyjpaivmkp braeurtdpestrrvkvsp = new bfqspasvqkyjpaivmkp();
   private final boqdqcsleionnxvtguc bgoljrgjpxtcdbkysmk = new boqdqcsleionnxvtguc(0.0F);
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmebrsoiygefcbjtmwg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw biuvvncyacxffiuxisc;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blzcgwmlfcyobipewje;
   private class_638 biigifvlxajxvggqkaw;
   private final bbawrqlcjharerstnpe<class_1657> bokoqumpftmhuowslao = new bbawrqlcjharerstnpe<>();
   private class_1657 bkyvesmleytvlgevdos;
   private long bavzqgxxzcillcseftm;
   private class_1657 bccgrszbeiaaxcdynsx;
   private float bkrfuxovazizfwdeusm;
   private long bmeloikkjylijnazkbh;
   private class_1657 bwmfbuafcssnwfjmlsy;
   private class_243 bzvuinhaqnpjcrxxeai;
   private int btlhzxkuyqmgwlsozjb = Integer.MIN_VALUE;
   private class_1657 burzwlpodsqibrmutdr;
   private int bnriqrnrudlsmtsoqsk;
   private long bjuflsmnelomzycgasd;

   public bzmjafghqhyoewxwcdt() {
      this(false);
   }

   public bzmjafghqhyoewxwcdt(boolean var1) {
      super(
         "TargetAura",
         "Animated light around your current target",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.bewlzqzwkaeglsbmfsx = var1;
      this.bidzykcthrfhhagcvqu = this.add(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
            "Aura Style",
            var1 ? "Scanner" : "Wisps",
            var1
               ? new String[]{"Wisps", "Crystals", "Ascension", "Orbit Rings", "Spirit Spiral", "Scanner", "Ghost", "Soul"}
               : btxzuiqqmmlveplkuvt.bjmgdewlwmelijbjdhk()
         )
      );
      this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Target Style Revision", "target_style_revision", var1 ? 1.0 : 5.0, 0.0, 5.0, true, 1.0),
         () -> false
      );
      this.bmebrsoiygefcbjtmwg = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Crystal Distortion", "crystal_distortion", true),
         () -> this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Crystals")
      );
      this.blzcgwmlfcyobipewje = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Distortion Strength", "crystal_distortion_strength", 0.05, 0.05, 0.15, false, 0.01),
         () -> this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Crystals") && this.bmebrsoiygefcbjtmwg.bmwcsftxhkayxvxszyk()
      );
      this.biuvvncyacxffiuxisc = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("World Lighting", "crystal_lighting", false),
         () -> this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Crystals")
      );
      this.bamomlpdtigqlivckoz = this.add(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Palette", var1 ? "Custom" : "Theme", "Frost", "Rose", "Solar", "Theme", "Custom")
      );
      this.bhlzlihvlnbnmeymast = this.add(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
            "Target Source", var1 ? "Crosshair" : "Combat + Crosshair", "Combat + Crosshair", "Combat", "Crosshair"
         )
      );
      this.btpzvgtuyjynlzwrrix = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Target Hold (s)", "target_hold_time", 3.0, 0.25, 8.0, false, 0.25),
         () -> !this.bhlzlihvlnbnmeymast.bzasaihdbjxonxhsoky("Crosshair")
      );
      this.bfxvwdkrvnzuisjwjhm = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false));
      this.bttefhrptuitdrhktti = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Detail", "Balanced", "Low", "Balanced", "High"),
         () -> this.bijnusujqtkanclprwi() || this.bluscouohkwbrviewdl() || this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Soul") || this.bopqwuyperxywhjnrwr()
      );
      this.brtjlwdubbcsdkcdqab = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Glow Strength", 0.85, 0.0, 1.5, false, 0.05),
         () -> this.bijnusujqtkanclprwi() || this.bluscouohkwbrviewdl() || this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Soul") || this.bopqwuyperxywhjnrwr()
      );
      this.bpehqseduewwuoomabp = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Shape Size", "shape_size", 1.15, 0.5, 1.75, false, 0.05), this::bluscouohkwbrviewdl
      );
      this.blkwdhscwhavssfpbri = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Target FOV", 9.0, 1.0, 45.0, true));
      this.bquuvpwzdujvtuwcuyk = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 32.0, 4.0, 128.0, true));
      this.bnbvzavjqmmilrkjfny = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Radius", 0.52, 0.3, 1.25, false, 0.02));
      this.bzpdpejdywhliyzvqzl = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Speed", 1.0, 0.1, 4.0, false, 0.1));
      this.bzdroynuqaxvalymjmb = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Opacity", var1 ? 0.88 : 1.0, 0.05, 1.0, false, 0.05));
      this.bgiusvixpakwpsudshe = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Line Width", 1.8, 0.5, 5.0, false, 0.1),
         () -> !this.bijnusujqtkanclprwi()
            && !this.bluscouohkwbrviewdl()
            && !this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Crystals")
            && !this.bopqwuyperxywhjnrwr()
      );
      this.bvfuajffaoxiuocabma = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Ring Thickness", 0.075, 0.02, 0.25, false, 0.005),
         () -> this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Scanner")
      );
      this.bivqqcaxdfwdxqarzvb = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Glow Height", 0.36, 0.05, 1.0, false, 0.02),
         () -> this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Scanner")
      );
      this.bjbhpaysusfvppxpsyy = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Trails", 3.0, 1.0, 3.0, true),
         () -> this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Ghost") || this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Soul") || this.bopqwuyperxywhjnrwr()
      );
      this.bizncqcxbxfnpvwkfxs = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Length", 24.0, 10.0, 40.0, true),
         () -> this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Ghost") || this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Soul") || this.bopqwuyperxywhjnrwr()
      );
      this.bsmfukifsjokusujjwr = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Particle Size", 0.16, 0.06, 0.35, false, 0.01),
         () -> this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Ghost") || this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Soul") || this.bopqwuyperxywhjnrwr()
      );
      this.bvvgbmgerhqtpykvitl = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Damage Pulse", true), () -> !this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Crystals")
      );
      this.bqyzpbsgggaucsqrltg = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("See Through Walls", !var1));
      this.bbajyyoftjavvfianwk = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ignore Team", true));
      this.bzcitbrloliydflghyj = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Rainbow", false));
      this.bhoyjexqycngkvlcitc = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Rainbow Speed", 1.0, 0.1, 5.0, false, 0.1),
         this.bzcitbrloliydflghyj::bmwcsftxhkayxvxszyk
      );
      this.bmhhyszcghydpucvrik = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Aura Color", 0.42F, 0.72F, 1.0F),
         () -> !this.bzcitbrloliydflghyj.bmwcsftxhkayxvxszyk() && this.bamomlpdtigqlivckoz.bzasaihdbjxonxhsoky("Custom")
      );

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var3 : List.of(
         this.bttefhrptuitdrhktti,
         this.blkwdhscwhavssfpbri,
         this.bquuvpwzdujvtuwcuyk,
         this.bgiusvixpakwpsudshe,
         this.bvfuajffaoxiuocabma,
         this.bivqqcaxdfwdxqarzvb,
         this.bjbhpaysusfvppxpsyy,
         this.bizncqcxbxfnpvwkfxs,
         this.bsmfukifsjokusujjwr,
         this.bvvgbmgerhqtpykvitl,
         this.bqyzpbsgggaucsqrltg,
         this.bbajyyoftjavvfianwk,
         this.bzcitbrloliydflghyj,
         this.bhoyjexqycngkvlcitc
      )) {
         var3.bfxqezogxjgsojjjzvw(() -> true);
      }
   }

   public boolean bdleevxvshvexibubff(String var1) {
      if (!"Showcase".equals(var1) && !"Competitive".equals(var1) && !"Minimal".equals(var1)) {
         return false;
      } else {
         boolean var2 = "Showcase".equals(var1);
         boolean var3 = "Minimal".equals(var1);
         this.bidzykcthrfhhagcvqu.bxlrbwggitbjmynjyzm(this.bewlzqzwkaeglsbmfsx ? "Crystals" : "Wisps");
         this.bamomlpdtigqlivckoz.bxlrbwggitbjmynjyzm("Theme");
         this.bzcitbrloliydflghyj.bdyoawrbljahdmcyqqi(false);
         this.bnbvzavjqmmilrkjfny.bvgzgwrclrwtmyyzdmz(var2 ? 0.58 : 0.48);
         this.bzpdpejdywhliyzvqzl.bvgzgwrclrwtmyyzdmz(var2 ? 1.0 : 0.8);
         this.bzdroynuqaxvalymjmb.bvgzgwrclrwtmyyzdmz(var3 ? 0.5 : (var2 ? 0.85 : 0.7));
         this.brtjlwdubbcsdkcdqab.bvgzgwrclrwtmyyzdmz(var2 ? 0.9 : 0.55);
         this.bjbhpaysusfvppxpsyy.bvgzgwrclrwtmyyzdmz(var2 ? 3.0 : 2.0);
         this.bizncqcxbxfnpvwkfxs.bvgzgwrclrwtmyyzdmz(var2 ? 28.0 : 20.0);
         this.bsmfukifsjokusujjwr.bvgzgwrclrwtmyyzdmz(var2 ? 0.14 : 0.1);
         this.bttefhrptuitdrhktti.bxlrbwggitbjmynjyzm(var2 ? "High" : "Balanced");
         this.bfxvwdkrvnzuisjwjhm.bdyoawrbljahdmcyqqi(false);
         return true;
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bnqzpnptqapaitarjbr();
   }

   public com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw babuhdgxcvstfjenupv() {
      return this.bidzykcthrfhhagcvqu;
   }

   public com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bqiwvxspncekrhnmzxe() {
      return this.bmhhyszcghydpucvrik;
   }

   public com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmpjidsbtaeyknohonl() {
      return this.bzpdpejdywhliyzvqzl;
   }

   public com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxunmztkpjmbjhnbnsv() {
      return this.bqyzpbsgggaucsqrltg;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bnqzpnptqapaitarjbr();
      this.biigifvlxajxvggqkaw = null;
      this.bokoqumpftmhuowslao.bfxqezogxjgsojjjzvw(null, 0L);
   }

   private void bnqzpnptqapaitarjbr() {
      this.bokoqumpftmhuowslao.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1687, System.currentTimeMillis());
      this.bixvspqkvydheqxgwjf.bobwzwehhhdsnmvhjhg();
      this.braeurtdpestrrvkvsp.bobwzwehhhdsnmvhjhg();
      this.bgoljrgjpxtcdbkysmk.bhlnjkjecynkkuuajfo(0.0F);
      this.bcbwgtkoxahymeklfxj.bobwzwehhhdsnmvhjhg();
      this.bxrowrtddllbztfcqwu.bupjcdexpmkvgzzrtxp();
      this.blxcpospbazxyxmlesq.bupjcdexpmkvgzzrtxp();
      barhzyuezaudmtvsglg.bhxqotgssmnhsolyerz(this);
      bjyedcqanizftwwfnec.bhxqotgssmnhsolyerz(this);
      this.bwmfbuafcssnwfjmlsy = null;
      this.bzvuinhaqnpjcrxxeai = null;
      this.btlhzxkuyqmgwlsozjb = Integer.MIN_VALUE;
      this.biigifvlxajxvggqkaw = this.bxlmatrogqhhngijwkl.field_1687;
      this.bkyvesmleytvlgevdos = null;
      this.bccgrszbeiaaxcdynsx = null;
      this.bkrfuxovazizfwdeusm = 0.0F;
      this.bavzqgxxzcillcseftm = 0L;
      this.bmeloikkjylijnazkbh = 0L;
      this.burzwlpodsqibrmutdr = null;
      this.bnriqrnrudlsmtsoqsk = 0;
      this.bjuflsmnelomzycgasd = 0L;
      this.bxgjshlgpvjrmnezgaa = 0;
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && var1.matrices() != null
         && (class_4598)var1.consumers() != null) {
         if (this.biigifvlxajxvggqkaw != this.bxlmatrogqhhngijwkl.field_1687) {
            this.bnqzpnptqapaitarjbr();
            this.biigifvlxajxvggqkaw = this.bxlmatrogqhhngijwkl.field_1687;
            this.bokoqumpftmhuowslao.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1687, 0L);
         }

         long var2 = System.nanoTime();
         float var4 = this.bxlmatrogqhhngijwkl.method_61966().method_60637(false);
         class_243 var5 = this.bxlmatrogqhhngijwkl.field_1773.method_19418().method_71156();
         class_1657 var6 = this.bkctflqpmnptkckehdv(var4, var5, var2);
         this.bkctflqpmnptkckehdv(var6, var2);
         if (this.bccgrszbeiaaxcdynsx != null && !(this.bkrfuxovazizfwdeusm <= 0.001F)) {
            class_243 var7 = this.bccgrszbeiaaxcdynsx.method_30950(var4);
            class_243 var8 = this.bccgrszbeiaaxcdynsx.method_73189();
            if (this.bwmfbuafcssnwfjmlsy != this.bccgrszbeiaaxcdynsx) {
               this.bwmfbuafcssnwfjmlsy = this.bccgrszbeiaaxcdynsx;
               this.bzvuinhaqnpjcrxxeai = null;
               this.btlhzxkuyqmgwlsozjb = Integer.MIN_VALUE;
            }

            if (this.bzvuinhaqnpjcrxxeai != null && this.bzvuinhaqnpjcrxxeai.method_1025(var8) > 64.0) {
               this.btlhzxkuyqmgwlsozjb = this.bccgrszbeiaaxcdynsx.field_6012;
               this.bjuflsmnelomzycgasd = 0L;
            }

            if (this.btlhzxkuyqmgwlsozjb == this.bccgrszbeiaaxcdynsx.field_6012) {
               var7 = var8;
            }

            this.bzvuinhaqnpjcrxxeai = var8;
            float var9 = Math.max(0.6F, this.bccgrszbeiaaxcdynsx.method_17682());
            double var10 = var5.method_1022(var7.method_1031(0.0, var9 * 0.5, 0.0));
            float var12 = 1.0F - (1.0F - this.bkrfuxovazizfwdeusm) * (1.0F - this.bkrfuxovazizfwdeusm) * (1.0F - this.bkrfuxovazizfwdeusm);
            float var13 = 0.78F + 0.22F * var12;
            float var14 = (float)(this.bzdroynuqaxvalymjmb.bhjfvyxsgudcgswdbor() * this.bkrfuxovazizfwdeusm);
            int var15 = this.bbyylxwukhxvzjmigix();
            if (this.bzcitbrloliydflghyj.bmwcsftxhkayxvxszyk()) {
               var15 = bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                  var15, this.bccgrszbeiaaxcdynsx.method_5628() * 47.0, this.bhoyjexqycngkvlcitc.bhjfvyxsgudcgswdbor(), 1.0F
               );
            }

            this.bztadlqujknlfqntywz(var2);
            class_4587 var16 = var1.matrices();
            class_4598 var17 = (class_4598)var1.consumers();
            boolean var18 = bgcwxjkavapwgrndxbe.bbhfrprvqiqlkbkfkru();
            boolean var19 = bgcwxjkavapwgrndxbe.bmhcdmnyrsojsrtmatw();
            bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bqyzpbsgggaucsqrltg.bmwcsftxhkayxvxszyk());

            try {
               bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(false);
               if (this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Crystals")) {
                  int var27 = this.bamomlpdtigqlivckoz.bzasaihdbjxonxhsoky("Theme") ? bxlrbwggitbjmynjyzm.accent() : var15;
                  this.bixvspqkvydheqxgwjf
                     .bkctflqpmnptkckehdv(
                        this,
                        var16,
                        var17,
                        var7,
                        this.bccgrszbeiaaxcdynsx.method_73189(),
                        this.bccgrszbeiaaxcdynsx.method_33571(),
                        this.bccgrszbeiaaxcdynsx.method_5799(),
                        this.bccgrszbeiaaxcdynsx.method_17681(),
                        var9,
                        this.bkrfuxovazizfwdeusm,
                        var14,
                        var27,
                        this.bnbvzavjqmmilrkjfny.bhjfvyxsgudcgswdbor() / 0.52,
                        this.bzpdpejdywhliyzvqzl.bhjfvyxsgudcgswdbor(),
                        this.bqyzpbsgggaucsqrltg.bmwcsftxhkayxvxszyk(),
                        this.bmebrsoiygefcbjtmwg.bmwcsftxhkayxvxszyk(),
                        (float)this.blzcgwmlfcyobipewje.bhjfvyxsgudcgswdbor(),
                        this.biuvvncyacxffiuxisc.bmwcsftxhkayxvxszyk()
                     );
               } else if (this.bluscouohkwbrviewdl()) {
                  int var26 = this.bamomlpdtigqlivckoz.bzasaihdbjxonxhsoky("Theme") ? bxlrbwggitbjmynjyzm.accent() : var15;
                  this.bkctflqpmnptkckehdv(var16, var17, var7, this.bccgrszbeiaaxcdynsx.method_17681(), var9, var10, var26, var14, var13, var2);
               } else if (this.bijnusujqtkanclprwi()) {
                  bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var20 = bgcwxjkavapwgrndxbe.bluwfuyzwvodhlyqzre();
                  bbmhjtpwzmcvrguvfwy.bkctflqpmnptkckehdv var21 = this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Orbit Rings")
                     ? bbmhjtpwzmcvrguvfwy.bkctflqpmnptkckehdv.ORBIT_RINGS
                     : (
                        this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Spirit Spiral")
                           ? bbmhjtpwzmcvrguvfwy.bkctflqpmnptkckehdv.SPIRIT_SPIRAL
                           : bbmhjtpwzmcvrguvfwy.bkctflqpmnptkckehdv.ASCENSION
                     );
                  int var22 = !(var10 > 32.0) && !this.bttefhrptuitdrhktti.bzasaihdbjxonxhsoky("Low")
                     ? (this.bttefhrptuitdrhktti.bzasaihdbjxonxhsoky("High") ? 2 : 1)
                     : 0;
                  bbmhjtpwzmcvrguvfwy.bkctflqpmnptkckehdv(
                     this.bfsnpgtielihmardzjq,
                     var21,
                     var20,
                     this.bnbvzavjqmmilrkjfny.bhjfvyxsgudcgswdbor() * var13,
                     var9,
                     var2 * 1.0E-9 * this.bzpdpejdywhliyzvqzl.bhjfvyxsgudcgswdbor(),
                     this.brtjlwdubbcsdkcdqab.bhjfvyxsgudcgswdbor(),
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var15, var14),
                     var22
                  );
                  bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                     var16, var17, var7, this.bfsnpgtielihmardzjq.xyz(), this.bfsnpgtielihmardzjq.colors(), this.bfsnpgtielihmardzjq.size()
                  );
               } else if (this.bopqwuyperxywhjnrwr()) {
                  if (this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Wisps")) {
                     this.bkctflqpmnptkckehdv(
                        var16,
                        var17,
                        var7,
                        this.bccgrszbeiaaxcdynsx.method_17681(),
                        var9,
                        var10,
                        var15,
                        var14,
                        this.bkrfuxovazizfwdeusm,
                        this.bxlmatrogqhhngijwkl.field_1724.method_6057(this.bccgrszbeiaaxcdynsx),
                        var2
                     );
                  } else {
                     this.benumylyzzmtucdkghr(
                        var16,
                        var17,
                        var7,
                        this.bccgrszbeiaaxcdynsx.method_17681(),
                        var9,
                        var10,
                        var15,
                        var14,
                        this.bkrfuxovazizfwdeusm,
                        this.bxlmatrogqhhngijwkl.field_1724.method_6057(this.bccgrszbeiaaxcdynsx),
                        var2
                     );
                  }
               } else if (this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Soul")) {
                  this.bkctflqpmnptkckehdv(var16, var17, var7, var9, var10, var15, var14, var13, var2);
               } else if (this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Ghost")) {
                  this.benumylyzzmtucdkghr(var16, var17, var7, var9, var10, var15, var14, var13, var2);
               } else {
                  this.bkctflqpmnptkckehdv(var16, var17, var7, var9, var15, var14, var13, var2);
               }

               if (this.bvvgbmgerhqtpykvitl.bmwcsftxhkayxvxszyk() && !this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Crystals")) {
                  this.bkctflqpmnptkckehdv(var16, var17, var7, var15, var14, var13, var2);
               }
            } finally {
               bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(var19);
               bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var18);
            }
         }
      } else {
         this.bnqzpnptqapaitarjbr();
      }
   }

   private boolean bijnusujqtkanclprwi() {
      return this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Ascension")
         || this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Orbit Rings")
         || this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Spirit Spiral");
   }

   private boolean bluscouohkwbrviewdl() {
      return !this.bewlzqzwkaeglsbmfsx && btxzuiqqmmlveplkuvt.bmyfemfxfasanleibfs(this.bidzykcthrfhhagcvqu.bftnhtyrririhlmzfns()) != null;
   }

   private boolean bopqwuyperxywhjnrwr() {
      return this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Wisps")
         || !this.bewlzqzwkaeglsbmfsx
            && (
               this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Helix")
                  || this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Halo")
                  || this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Drift")
            );
   }

   private int bbyylxwukhxvzjmigix() {
      if (this.bamomlpdtigqlivckoz.bzasaihdbjxonxhsoky("Frost")) {
         return -6430977;
      } else if (this.bamomlpdtigqlivckoz.bzasaihdbjxonxhsoky("Rose")) {
         return -883252;
      } else if (this.bamomlpdtigqlivckoz.bzasaihdbjxonxhsoky("Solar")) {
         return -14472;
      } else {
         return this.bamomlpdtigqlivckoz.bzasaihdbjxonxhsoky("Theme")
            ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
            : bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
               this.bmhhyszcghydpucvrik.bpvqghyyqcbnbqxnzhb(),
               this.bmhhyszcghydpucvrik.bdbvqfgrrnlykvtdejv(),
               this.bmhhyszcghydpucvrik.bceshbgawqaxmizvrdy(),
               1.0F
            );
      }
   }

   private void bkctflqpmnptkckehdv(class_1657 var1, long var2) {
      if (!this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Crystals") && !this.bopqwuyperxywhjnrwr() && !this.bluscouohkwbrviewdl()) {
         barhzyuezaudmtvsglg.bhxqotgssmnhsolyerz(this);
         float var4 = this.bmeloikkjylijnazkbh == 0L ? 0.0F : Math.min(0.05F, (float)(var2 - this.bmeloikkjylijnazkbh) / 1.0E9F);
         bjyedcqanizftwwfnec.bhxqotgssmnhsolyerz(this);
         this.bmeloikkjylijnazkbh = var2;
         if (var1 != null && var1 != this.bccgrszbeiaaxcdynsx) {
            this.bccgrszbeiaaxcdynsx = var1;
            this.bkrfuxovazizfwdeusm = Math.min(this.bkrfuxovazizfwdeusm, 0.12F);
            this.burzwlpodsqibrmutdr = var1;
            this.bnriqrnrudlsmtsoqsk = var1.field_6235;
            this.bjuflsmnelomzycgasd = 0L;
         }

         if (var1 != null) {
            this.bkrfuxovazizfwdeusm = Math.min(1.0F, this.bkrfuxovazizfwdeusm + var4 / 0.14F);
         } else {
            this.bkrfuxovazizfwdeusm = Math.max(0.0F, this.bkrfuxovazizfwdeusm - var4 / 0.18F);
            if (this.bkrfuxovazizfwdeusm <= 0.0F) {
               this.bccgrszbeiaaxcdynsx = null;
               this.burzwlpodsqibrmutdr = null;
            }
         }
      } else {
         if (this.bopqwuyperxywhjnrwr() || this.bluscouohkwbrviewdl()) {
            barhzyuezaudmtvsglg.bhxqotgssmnhsolyerz(this);
            bjyedcqanizftwwfnec.bhxqotgssmnhsolyerz(this);
         }

         if (var1 != null) {
            this.bccgrszbeiaaxcdynsx = var1;
         }

         this.bkrfuxovazizfwdeusm = this.bgoljrgjpxtcdbkysmk.bkctflqpmnptkckehdv(var1 == null ? 0.0F : 1.0F, 300L, true);
         if (this.bkrfuxovazizfwdeusm <= 0.001F && var1 == null) {
            this.bccgrszbeiaaxcdynsx = null;
         }

         this.bmeloikkjylijnazkbh = var2;
      }
   }

   private void bztadlqujknlfqntywz(long var1) {
      if (this.bccgrszbeiaaxcdynsx != this.burzwlpodsqibrmutdr) {
         this.burzwlpodsqibrmutdr = this.bccgrszbeiaaxcdynsx;
         this.bnriqrnrudlsmtsoqsk = this.bccgrszbeiaaxcdynsx.field_6235;
         this.bjuflsmnelomzycgasd = 0L;
      } else {
         if (this.bccgrszbeiaaxcdynsx.field_6235 > this.bnriqrnrudlsmtsoqsk) {
            this.bjuflsmnelomzycgasd = var1;
         }

         this.bnriqrnrudlsmtsoqsk = this.bccgrszbeiaaxcdynsx.field_6235;
      }
   }

   private class_1657 bkctflqpmnptkckehdv(float var1, class_243 var2, long var3) {
      if (!this.bhlzlihvlnbnmeymast.bzasaihdbjxonxhsoky("Crosshair")) {
         double var5 = this.bquuvpwzdujvtuwcuyk.bhjfvyxsgudcgswdbor() * this.bquuvpwzdujvtuwcuyk.bhjfvyxsgudcgswdbor();
         class_1657 var7 = this.bokoqumpftmhuowslao
            .bkctflqpmnptkckehdv(
               this.bxlmatrogqhhngijwkl.field_1687,
               System.currentTimeMillis(),
               var3,
               Math.round(this.btpzvgtuyjynlzwrrix.bhjfvyxsgudcgswdbor() * 1000.0),
               this.bxlmatrogqhhngijwkl.field_1687.method_18456(),
               var0 -> brdmrfeixepxqautxdi.btewvctgzwuxdhjclwb(var0.method_5667()),
               var4 -> this.bzujzkwqutjsgvveokp(var4)
                  && this.batqmzqcbmuzfjtbnmu(var4)
                  && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var4.method_5628()) == var4
                  && var2.method_1025(var4.method_73189().method_1031(0.0, var4.method_17682() * 0.5, 0.0)) <= var5
            );
         if (var7 != null) {
            this.bkyvesmleytvlgevdos = var7;
            return var7;
         }

         if (this.bhlzlihvlnbnmeymast.bzasaihdbjxonxhsoky("Combat")) {
            this.bkyvesmleytvlgevdos = null;
            return null;
         }
      }

      bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv var13 = this.bkctflqpmnptkckehdv(var1, var2);
      if (var13 != null) {
         this.bkyvesmleytvlgevdos = var13.player;
         this.bavzqgxxzcillcseftm = var3 + 150000000L;
         return this.bkyvesmleytvlgevdos;
      } else if (this.bkctflqpmnptkckehdv(this.bkyvesmleytvlgevdos, var1, var2, this.blkwdhscwhavssfpbri.bhjfvyxsgudcgswdbor() + 3.0)
         && var3 < this.bavzqgxxzcillcseftm) {
         return this.bkyvesmleytvlgevdos;
      } else {
         bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv var6 = null;
         class_243 var14 = this.bxlmatrogqhhngijwkl.field_1724.method_5828(var1);
         double var8 = this.bquuvpwzdujvtuwcuyk.bhjfvyxsgudcgswdbor();

         for (class_742 var11 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
            if (this.bzujzkwqutjsgvveokp(var11) && this.batqmzqcbmuzfjtbnmu(var11)) {
               bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv var12 = this.bkctflqpmnptkckehdv(var11, var1, var2, var14, var8);
               if (var12 != null && !(var12.angle > this.blkwdhscwhavssfpbri.bhjfvyxsgudcgswdbor()) && (var6 == null || var12.angle < var6.angle)) {
                  var6 = var12;
               }
            }
         }

         if (this.bkctflqpmnptkckehdv(this.bkyvesmleytvlgevdos, var1, var2, this.blkwdhscwhavssfpbri.bhjfvyxsgudcgswdbor() + 3.0)) {
            double var15 = this.bkctflqpmnptkckehdv(this.bkyvesmleytvlgevdos, var1, var2, var14);
            if (var6 == null || var6.player != this.bkyvesmleytvlgevdos && var6.angle + 2.5 >= var15) {
               var6 = new bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(this.bkyvesmleytvlgevdos, var15);
            }
         }

         class_1657 var16 = var6 == null ? null : var6.player;
         if (var16 != this.bkyvesmleytvlgevdos) {
            this.bkyvesmleytvlgevdos = var16;
            this.bavzqgxxzcillcseftm = var16 == null ? 0L : var3 + 150000000L;
         } else if (var16 != null) {
            this.bavzqgxxzcillcseftm = Math.max(this.bavzqgxxzcillcseftm, var3 + 20000000L);
         }

         return var16;
      }
   }

   private bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(float var1, class_243 var2) {
      if (this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var3) {
         if (!(var3.method_17782() instanceof class_1657 var5 && this.bzujzkwqutjsgvveokp(var5))) {
            return null;
         } else {
            return var2.method_1022(var5.method_30950(var1)) > this.bquuvpwzdujvtuwcuyk.bhjfvyxsgudcgswdbor()
               ? null
               : new bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(var5, 0.0);
         }
      } else {
         return null;
      }
   }

   private bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_1657 var1, float var2, class_243 var3, class_243 var4, double var5) {
      class_243 var7 = var1.method_30950(var2).method_1031(0.0, var1.method_17682() * 0.55, 0.0);
      class_243 var8 = var7.method_1020(var3);
      double var9 = var8.method_1033();
      if (!(var9 < 1.0E-4) && !(var9 > var5)) {
         double var11 = Math.max(-1.0, Math.min(1.0, var4.method_1026(var8.method_1021(1.0 / var9))));
         return new bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(var1, Math.toDegrees(Math.acos(var11)));
      } else {
         return null;
      }
   }

   private double bkctflqpmnptkckehdv(class_1657 var1, float var2, class_243 var3, class_243 var4) {
      bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv var5 = this.bkctflqpmnptkckehdv(var1, var2, var3, var4, this.bquuvpwzdujvtuwcuyk.bhjfvyxsgudcgswdbor());
      return var5 == null ? Double.POSITIVE_INFINITY : var5.angle;
   }

   private boolean bkctflqpmnptkckehdv(class_1657 var1, float var2, class_243 var3, double var4) {
      if (this.bzujzkwqutjsgvveokp(var1) && this.batqmzqcbmuzfjtbnmu(var1) && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628()) == var1) {
         class_243 var6 = this.bxlmatrogqhhngijwkl.field_1724.method_5828(var2);
         return this.bkctflqpmnptkckehdv(var1, var2, var3, var6) <= var4;
      } else {
         return false;
      }
   }

   private boolean batqmzqcbmuzfjtbnmu(class_1657 var1) {
      return this.bqyzpbsgggaucsqrltg.bmwcsftxhkayxvxszyk() || this.bxlmatrogqhhngijwkl.field_1724.method_6057(var1);
   }

   private boolean bzujzkwqutjsgvveokp(class_1657 var1) {
      return var1 != null
            && var1 != this.bxlmatrogqhhngijwkl.field_1724
            && var1.method_5805()
            && !var1.method_7325()
            && !var1.method_5767()
            && var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
            && !var1.method_31481()
            && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1)
         ? !this.bbajyyoftjavvfianwk.bmwcsftxhkayxvxszyk()
            || this.bxlmatrogqhhngijwkl.field_1724 == null
            || !this.bxlmatrogqhhngijwkl.field_1724.method_5722(var1)
         : false;
   }

   private void bkctflqpmnptkckehdv(class_4587 var1, class_4597 var2, class_243 var3, float var4, int var5, float var6, float var7, long var8) {
      double var10 = var8 / 1.0E9;
      double var12 = 0.5 + 0.5 * Math.sin(var10 * this.bzpdpejdywhliyzvqzl.bhjfvyxsgudcgswdbor() * Math.PI * 2.0 / 1.45);
      double var14 = 0.12 + var12 * Math.max(0.05, var4 - 0.24);
      double var16 = this.bnbvzavjqmmilrkjfny.bhjfvyxsgudcgswdbor() * var7;
      double var18 = this.bvfuajffaoxiuocabma.bhjfvyxsgudcgswdbor() * 0.5 * var7;
      double var20 = Math.max(0.05, var16 - var18);
      double var22 = var16 + var18;
      double var24 = this.bivqqcaxdfwdxqarzvb.bhjfvyxsgudcgswdbor() * var7;
      int var26 = bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var5, 0.22F), var6 * 0.42F);
      int var27 = bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var5, var6 * 0.82F);
      int var28 = bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var5, var6 * 0.22F);
      int var29 = bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var5, 0.0F);
      this.bxgjshlgpvjrmnezgaa = 0;

      for (int var30 = 0; var30 < 48; var30++) {
         double var31 = (Math.PI * 2) * var30 / 48.0;
         double var33 = (Math.PI * 2) * (var30 + 1) / 48.0;
         class_243 var35 = bvvjsfohvxmiundfxqx(var20, var14, var31);
         class_243 var36 = bvvjsfohvxmiundfxqx(var20, var14, var33);
         class_243 var37 = bvvjsfohvxmiundfxqx(var22, var14, var31);
         class_243 var38 = bvvjsfohvxmiundfxqx(var22, var14, var33);
         class_243 var39 = bvvjsfohvxmiundfxqx(var22 * 0.97, var14 + var24, var31);
         class_243 var40 = bvvjsfohvxmiundfxqx(var22 * 0.97, var14 + var24, var33);
         class_243 var41 = bvvjsfohvxmiundfxqx(var22 * 0.97, var14 - var24, var31);
         class_243 var42 = bvvjsfohvxmiundfxqx(var22 * 0.97, var14 - var24, var33);
         this.bkctflqpmnptkckehdv(var35, var37, var38, var26, var27, var27);
         this.bkctflqpmnptkckehdv(var35, var38, var36, var26, var27, var26);
         this.bkctflqpmnptkckehdv(var37, var38, var40, var28, var28, var29);
         this.bkctflqpmnptkckehdv(var37, var40, var39, var28, var29, var29);
         this.bkctflqpmnptkckehdv(var37, var42, var38, var28, var29, var28);
         this.bkctflqpmnptkckehdv(var37, var41, var42, var28, var29, var29);
      }

      bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1, var2, var3, this.bwubdzpspkkwhdmkfgp, this.bhjevtnviysitheqfdb, this.bxgjshlgpvjrmnezgaa);
      List var43 = bfxqezogxjgsojjjzvw(var3.method_1031(0.0, var14, 0.0), var22, 48);
      int var44 = bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var5, 0.48F), var6);
      bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1, var2, var43, var44, (float)this.bgiusvixpakwpsudshe.bhjfvyxsgudcgswdbor());
   }

   private void bkctflqpmnptkckehdv(class_4587 var1, class_4597 var2, class_243 var3, float var4, double var5, int var7, float var8, float var9, long var10) {
      this.bfsnpgtielihmardzjq.bupjcdexpmkvgzzrtxp();
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var12 = bgcwxjkavapwgrndxbe.bluwfuyzwvodhlyqzre();
      int var13 = Math.max(1, Math.min(3, (int)this.bjbhpaysusfvppxpsyy.bhjfvyxsgudcgswdbor()));
      int var14 = Math.max(10, Math.min(40, (int)this.bizncqcxbxfnpvwkfxs.bhjfvyxsgudcgswdbor()));
      if (var5 > 28.0 || this.bttefhrptuitdrhktti.bzasaihdbjxonxhsoky("Low")) {
         var13 = Math.min(2, var13);
         var14 = Math.min(14, var14);
      }

      double var15 = var10 * 1.0E-9 * this.bzpdpejdywhliyzvqzl.bhjfvyxsgudcgswdbor() * 1.8;
      double var17 = this.bnbvzavjqmmilrkjfny.bhjfvyxsgudcgswdbor() * var9;
      double var19 = this.bsmfukifsjokusujjwr.bhjfvyxsgudcgswdbor() / 0.16 * var9;
      double var21 = Math.max(0.0, Math.min(1.5, this.brtjlwdubbcsdkcdqab.bhjfvyxsgudcgswdbor()));

      for (int var23 = 0; var23 < var13; var23++) {
         double var24 = (Math.PI * 2) * var23 / var13;

         for (int var26 = 0; var26 < var14; var26++) {
            double var27 = (var26 + 1.0) / var14;
            double var29 = var15 + var24 - (1.0 - var27) * 1.18;
            double var31 = var17 * (0.94 + 0.08 * Math.sin(var29 * 1.3 + var24));
            double var33 = var4 * (0.48 + 0.33 * Math.sin(var29 * 0.85 + var24 * 0.35));
            double var35 = Math.pow(var27, 2.5) * var8 * 0.86;
            int var37 = bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var7, var35);
            double var38 = (0.014 + 0.055 * Math.pow(var27, 3.0)) * var19;
            this.bfsnpgtielihmardzjq.bkctflqpmnptkckehdv(var12, Math.cos(var29) * var31, var33, Math.sin(var29) * var31, var38, var37, var21);
         }
      }

      bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
         var1, var2, var3, this.bfsnpgtielihmardzjq.xyz(), this.bfsnpgtielihmardzjq.colors(), this.bfsnpgtielihmardzjq.size()
      );
   }

   private void bkctflqpmnptkckehdv(
      class_4587 var1, class_4597 var2, class_243 var3, float var4, float var5, double var6, int var8, float var9, float var10, boolean var11, long var12
   ) {
      int var14 = (int)this.bjbhpaysusfvppxpsyy.bhjfvyxsgudcgswdbor();
      int var15 = this.bttefhrptuitdrhktti.bzasaihdbjxonxhsoky("Low") ? 12 : (this.bttefhrptuitdrhktti.bzasaihdbjxonxhsoky("High") ? 40 : 24);
      int var16 = Math.min(var15, (int)this.bizncqcxbxfnpvwkfxs.bhjfvyxsgudcgswdbor());
      if (var6 > 30.0) {
         var14 = Math.min(2, var14);
         var16 = Math.max(8, var16 / 2);
      }

      this.braeurtdpestrrvkvsp
         .bkctflqpmnptkckehdv(
            var1,
            var2,
            var3,
            var4,
            var5,
            var10,
            var9,
            var8,
            this.bzpdpejdywhliyzvqzl.bhjfvyxsgudcgswdbor(),
            this.bnbvzavjqmmilrkjfny.bhjfvyxsgudcgswdbor() / 0.52,
            this.bsmfukifsjokusujjwr.bhjfvyxsgudcgswdbor() / 0.16,
            var14,
            var16,
            this.brtjlwdubbcsdkcdqab.bhjfvyxsgudcgswdbor(),
            this.bqyzpbsgggaucsqrltg.bmwcsftxhkayxvxszyk(),
            var11,
            var12
         );
   }

   private void bkctflqpmnptkckehdv(
      class_4587 var1, class_4597 var2, class_243 var3, float var4, float var5, double var6, int var8, float var9, float var10, long var11
   ) {
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var13 = bgcwxjkavapwgrndxbe.bluwfuyzwvodhlyqzre();
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var14 = new bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr(
         var13.x() - var3.field_1352,
         var13.y() - var3.field_1351,
         var13.z() - var3.field_1350,
         var13.rightX(),
         var13.rightY(),
         var13.rightZ(),
         var13.upX(),
         var13.upY(),
         var13.upZ()
      );
      int var15 = !(var6 > 32.0) && !this.bttefhrptuitdrhktti.bzasaihdbjxonxhsoky("Low") ? (this.bttefhrptuitdrhktti.bzasaihdbjxonxhsoky("High") ? 2 : 1) : 0;
      btxzuiqqmmlveplkuvt.bkctflqpmnptkckehdv(
         this.bxrowrtddllbztfcqwu,
         this.blxcpospbazxyxmlesq,
         btxzuiqqmmlveplkuvt.bmyfemfxfasanleibfs(this.bidzykcthrfhhagcvqu.bftnhtyrririhlmzfns()),
         var14,
         Math.max(0.15, var4 * 1.5) * this.bnbvzavjqmmilrkjfny.bhjfvyxsgudcgswdbor() / 0.52 * var10,
         var5,
         this.bcbwgtkoxahymeklfxj.bvvjsfohvxmiundfxqx(var11, this.bzpdpejdywhliyzvqzl.bhjfvyxsgudcgswdbor()),
         this.bpehqseduewwuoomabp.bhjfvyxsgudcgswdbor(),
         this.brtjlwdubbcsdkcdqab.bhjfvyxsgudcgswdbor(),
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var8, var9),
         var15
      );
      boolean var16 = bgcwxjkavapwgrndxbe.bmhcdmnyrsojsrtmatw();
      boolean var17 = bgcwxjkavapwgrndxbe.bfvocbusdehjxkgkbwj();
      boolean var18 = bgcwxjkavapwgrndxbe.bbhfrprvqiqlkbkfkru();

      try {
         bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bqyzpbsgggaucsqrltg.bmwcsftxhkayxvxszyk());
         bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(false);
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
            var1, var2, var3, this.bxrowrtddllbztfcqwu.xyz(), this.bxrowrtddllbztfcqwu.colors(), this.bxrowrtddllbztfcqwu.size()
         );
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2);
         bgcwxjkavapwgrndxbe.byfbkffefszbolnfgdo(!this.bqyzpbsgggaucsqrltg.bmwcsftxhkayxvxszyk());
         bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(true);
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
            var1, var2, var3, this.blxcpospbazxyxmlesq.xyz(), this.blxcpospbazxyxmlesq.colors(), this.blxcpospbazxyxmlesq.size()
         );
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2);
      } finally {
         bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(var16);
         bgcwxjkavapwgrndxbe.byfbkffefszbolnfgdo(var17);
         bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var18);
      }
   }

   private void benumylyzzmtucdkghr(
      class_4587 var1, class_4597 var2, class_243 var3, float var4, float var5, double var6, int var8, float var9, float var10, boolean var11, long var12
   ) {
      int var14 = (int)this.bjbhpaysusfvppxpsyy.bhjfvyxsgudcgswdbor();
      int var15 = this.bttefhrptuitdrhktti.bzasaihdbjxonxhsoky("Low") ? 12 : (this.bttefhrptuitdrhktti.bzasaihdbjxonxhsoky("High") ? 40 : 24);
      int var16 = Math.min(var15, (int)this.bizncqcxbxfnpvwkfxs.bhjfvyxsgudcgswdbor());
      if (var6 > 30.0) {
         var14 = Math.min(2, var14);
         var16 = Math.max(8, var16 / 2);
      }

      bhaemggilaphpjqzzhn.bkctflqpmnptkckehdv var17 = this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Halo")
         ? bhaemggilaphpjqzzhn.bkctflqpmnptkckehdv.HALO
         : (
            this.bidzykcthrfhhagcvqu.bzasaihdbjxonxhsoky("Drift")
               ? bhaemggilaphpjqzzhn.bkctflqpmnptkckehdv.DRIFT
               : bhaemggilaphpjqzzhn.bkctflqpmnptkckehdv.HELIX
         );
      this.braeurtdpestrrvkvsp
         .bkctflqpmnptkckehdv(
            var17,
            var1,
            var2,
            var3,
            var4,
            var5,
            var10,
            var9,
            var8,
            this.bzpdpejdywhliyzvqzl.bhjfvyxsgudcgswdbor(),
            this.bnbvzavjqmmilrkjfny.bhjfvyxsgudcgswdbor() / 0.52,
            this.bsmfukifsjokusujjwr.bhjfvyxsgudcgswdbor() / 0.16,
            var14,
            var16,
            this.brtjlwdubbcsdkcdqab.bhjfvyxsgudcgswdbor(),
            this.bqyzpbsgggaucsqrltg.bmwcsftxhkayxvxszyk(),
            var11,
            var12
         );
   }

   private void benumylyzzmtucdkghr(class_4587 var1, class_4597 var2, class_243 var3, float var4, double var5, int var7, float var8, float var9, long var10) {
      int var12 = (int)this.bjbhpaysusfvppxpsyy.bhjfvyxsgudcgswdbor();
      int var13 = (int)this.bizncqcxbxfnpvwkfxs.bhjfvyxsgudcgswdbor();
      if (var5 > 30.0) {
         var12 = Math.min(2, var12);
         var13 = Math.max(12, var13 / 2);
      }

      double var14 = var10 / 1.0E9 * this.bzpdpejdywhliyzvqzl.bhjfvyxsgudcgswdbor() * 1.65;
      double var16 = this.bnbvzavjqmmilrkjfny.bhjfvyxsgudcgswdbor() * var9;
      float var18 = (float)(this.bsmfukifsjokusujjwr.bhjfvyxsgudcgswdbor() * var9);

      for (int var19 = 0; var19 < var12; var19++) {
         double var20 = (Math.PI * 2) * var19 / var12;
         ArrayList var22 = new ArrayList(var13);

         for (int var23 = 0; var23 < var13; var23++) {
            double var24 = var13 == 1 ? 1.0 : (double)var23 / (var13 - 1);
            double var26 = var14 + var20 - (1.0 - var24) * 2.15;
            double var28 = var16 * (0.88 + 0.12 * Math.sin(var26 * 1.7 + var19));
            double var30 = var4 * (0.14 + 0.72 * var24) + Math.sin(var26 * 0.9 + var19 * 0.7) * 0.06;
            var22.add(var3.method_1031(Math.cos(var26) * var28, var30, Math.sin(var26) * var28));
         }

         int var32 = bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var7, var8 * (0.72F + 0.1F * var19));
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1, var2, var22, var18, var32, true);
      }
   }

   private void bkctflqpmnptkckehdv(class_4587 var1, class_4597 var2, class_243 var3, int var4, float var5, float var6, long var7) {
      if (this.bjuflsmnelomzycgasd != 0L) {
         double var9 = (var7 - this.bjuflsmnelomzycgasd) / 2.4E8;
         if (!(var9 < 0.0) && !(var9 >= 1.0)) {
            double var11 = this.bnbvzavjqmmilrkjfny.bhjfvyxsgudcgswdbor() * var6 * (1.0 + var9 * 1.15);
            float var13 = (float)((1.0 - var9) * (1.0 - var9));
            int var14 = bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var4, 0.58F), var5 * var13);
            List var15 = bfxqezogxjgsojjjzvw(var3.method_1031(0.0, 0.035 + var9 * 0.16, 0.0), var11, 40);
            bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
               var1, var2, var15, var14, Math.max(0.8F, (float)this.bgiusvixpakwpsudshe.bhjfvyxsgudcgswdbor() * (1.0F - (float)var9 * 0.45F))
            );
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_243 var1, class_243 var2, class_243 var3, int var4, int var5, int var6) {
      int var7 = this.bxgjshlgpvjrmnezgaa * 9;
      int var8 = this.bxgjshlgpvjrmnezgaa * 3;
      this.bwubdzpspkkwhdmkfgp[var7] = (float)var1.field_1352;
      this.bwubdzpspkkwhdmkfgp[var7 + 1] = (float)var1.field_1351;
      this.bwubdzpspkkwhdmkfgp[var7 + 2] = (float)var1.field_1350;
      this.bwubdzpspkkwhdmkfgp[var7 + 3] = (float)var2.field_1352;
      this.bwubdzpspkkwhdmkfgp[var7 + 4] = (float)var2.field_1351;
      this.bwubdzpspkkwhdmkfgp[var7 + 5] = (float)var2.field_1350;
      this.bwubdzpspkkwhdmkfgp[var7 + 6] = (float)var3.field_1352;
      this.bwubdzpspkkwhdmkfgp[var7 + 7] = (float)var3.field_1351;
      this.bwubdzpspkkwhdmkfgp[var7 + 8] = (float)var3.field_1350;
      this.bhjevtnviysitheqfdb[var8] = var4;
      this.bhjevtnviysitheqfdb[var8 + 1] = var5;
      this.bhjevtnviysitheqfdb[var8 + 2] = var6;
      this.bxgjshlgpvjrmnezgaa++;
   }

   private static class_243 bvvjsfohvxmiundfxqx(double var0, double var2, double var4) {
      return new class_243(Math.cos(var4) * var0, var2, Math.sin(var4) * var0);
   }

   private static List<class_243> bfxqezogxjgsojjjzvw(class_243 var0, double var1, int var3) {
      ArrayList var4 = new ArrayList(var3 + 1);

      for (int var5 = 0; var5 <= var3; var5++) {
         double var6 = (Math.PI * 2) * var5 / var3;
         var4.add(var0.method_1031(Math.cos(var6) * var1, 0.0, Math.sin(var6) * var1));
      }

      return var4;
   }

   private record bkctflqpmnptkckehdv(class_1657 player, double angle) {
   }
}
