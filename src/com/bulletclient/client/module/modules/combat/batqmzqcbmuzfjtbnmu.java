package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.MinecraftAttackInvoker;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bdgfbgsckizzhdrrhrw;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.beysvrqjyqeyqylkdbq;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bhapaoucoksdlnuxexu;
import com.bulletclient.client.util.bhlykzwhukwxffliqda;
import com.bulletclient.client.util.bhlyshbexvcyigjdcjy;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bnilqlqzshukplkmrwt;
import com.bulletclient.client.util.bnmlgijgupuufsboknr;
import com.bulletclient.client.util.bpbataxrwzefbfgjros;
import com.bulletclient.client.util.bqcfaccdiybvokrmmqz;
import com.bulletclient.client.util.bqyxddazzmwxujpdztu;
import com.bulletclient.client.util.bscesnbzsvqjaftmpal;
import com.bulletclient.client.util.bsnlfwozbpxcxqkwyuu;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.btlkvmwzbwvofsdamlm;
import com.bulletclient.client.util.bvidwzvsauziwhiqtoa;
import com.bulletclient.client.util.bxhvplmueeyximfgwwl;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import com.bulletclient.client.util.bztrzobnygajsvwdxbf;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class batqmzqcbmuzfjtbnmu extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan {
   private static batqmzqcbmuzfjtbnmu bqtoadcmjhdkvznmhzl;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgujwyeqjzjtjfzbgyp = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Expansion", 0.1, 0.0, 0.6, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bnsaugkhivhhxbijpzr = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Expansion Shape", "Uniform", "Uniform", "Horizontal", "Custom")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkptqdlmbvloiuzmqwa = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Vertical Expansion", 0.1, 0.0, 0.6, false, 0.05),
      () -> this.bnsaugkhivhhxbijpzr.bzasaihdbjxonxhsoky("Custom")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjzmtvkdifnjazyrxvm = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Silent FOV", 90.0, 1.0, 360.0, true)
   );
   private final com.bulletclient.client.module.modules.render.bzmjafghqhyoewxwcdt bjhpuajpvcsggqevivy = new com.bulletclient.client.module.modules.render.bzmjafghqhyoewxwcdt(
      true
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw brvtqdpmqzltpugyfmh = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Visuals", "Aura", "Aura", "Boxes", "Both", "Off")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bxfwqmilooswnqiabgb = this.bkctflqpmnptkckehdv(
      this.bjhpuajpvcsggqevivy.babuhdgxcvstfjenupv(), this::btmvgclhmscfvbxrlxa
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bpmttenayiymwfiiwol = this.bkctflqpmnptkckehdv(
      this.bjhpuajpvcsggqevivy.bqiwvxspncekrhnmzxe(), this::btmvgclhmscfvbxrlxa
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgvzppxlzwslmwdseuf = this.bkctflqpmnptkckehdv(
      this.bjhpuajpvcsggqevivy.bmpjidsbtaeyknohonl(), this::btmvgclhmscfvbxrlxa
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsbuwnezugzlyuikhzj = this.bkctflqpmnptkckehdv(
      this.bjhpuajpvcsggqevivy.bxunmztkpjmbjhnbnsv(), this::btmvgclhmscfvbxrlxa
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bnxfdvjcerjvnduzuxo = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Box Style", "Outline", "Outline", "Filled", "Both", "Corners"), this::bwuxbapmfhfsjoesmpq
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bjbnodxnelveovkgpwa = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Box Color", 0.8392157F, 0.6784314F, 0.3137255F), this::bwuxbapmfhfsjoesmpq
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bavnoohncodpszazkth = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Highlight Target", true), this::bwuxbapmfhfsjoesmpq
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bvgrltjjtyjlxbleptc = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Target Color", 0.25F, 0.75F, 1.0F),
      () -> this.bwuxbapmfhfsjoesmpq() && this.bavnoohncodpszazkth.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bebhapmekdkcxvxhpoh = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Box Opacity", 1.0, 0.0, 1.0, false, 0.05), this::bwuxbapmfhfsjoesmpq
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxldzqwlgygsxocffbz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fill Opacity", 0.1, 0.0, 0.5, false, 0.05),
      () -> this.bwuxbapmfhfsjoesmpq() && (this.bnxfdvjcerjvnduzuxo.bzasaihdbjxonxhsoky("Filled") || this.bnxfdvjcerjvnduzuxo.bzasaihdbjxonxhsoky("Both"))
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bftljdhwkddovyyhqon = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Line Width", 1.5, 0.5, 4.0, false, 0.25),
      () -> this.bwuxbapmfhfsjoesmpq() && (!this.bnxfdvjcerjvnduzuxo.bzasaihdbjxonxhsoky("Filled") || this.bxyfecmdmizmnnkxycb.bmwcsftxhkayxvxszyk())
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brvunrbcyflpgxbmvtf = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Corner Length", 0.25, 0.1, 0.5, false, 0.05),
      () -> this.bwuxbapmfhfsjoesmpq() && this.bnxfdvjcerjvnduzuxo.bzasaihdbjxonxhsoky("Corners")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw buxwemgsfnmgfuvsulk = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Box Through Walls", false), this::bwuxbapmfhfsjoesmpq
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxyfecmdmizmnnkxycb = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Show Original", false), this::bwuxbapmfhfsjoesmpq
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bilhuhlpvucukmbxdgr = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Original Color", 0.55F, 0.55F, 0.55F),
      () -> this.bwuxbapmfhfsjoesmpq() && this.bxyfecmdmizmnnkxycb.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq buyfhcegrwiqlwlmmmp = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Render Range", 64.0, 8.0, 128.0, true, 8.0), this::bwuxbapmfhfsjoesmpq
   );
   private final bqyxddazzmwxujpdztu bxqndpuxmelbnqbhvap = new bqyxddazzmwxujpdztu();
   private final bvidwzvsauziwhiqtoa bewdaueuxdljglrskec = new bvidwzvsauziwhiqtoa();
   private bztrzobnygajsvwdxbf bqsabigczruudfkyggs;
   private bztrzobnygajsvwdxbf bmztfdbeurnfclgrvxs;
   private class_1799 bmriehnbbztlerikfyq;
   private class_1799 boyvuksbgwhdrviylgs;
   private int bgsqklnbowfskghjmzy;
   private float bpbckjnjkmjpfubpxwx;
   private float bqmydyyvhqqepkjvrfx;
   private int bzatmtgbbgwglpohznt;
   private boolean bwleoywiofjzywbxvum;
   private boolean bjbxqmevnksivfxyfda;
   private boolean bbbxhzsczlvmsgyalqs;
   private double bjgfvduhtzqqfjxgire = 12.0;
   private double bpzpofhfppspqjnhzyy = Double.NaN;
   private double bmwnpivzwziobrkmugp = Double.NaN;

   public batqmzqcbmuzfjtbnmu() {
      super(
         "Hitboxes",
         "Assist manual attacks inside an expanded target area",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.UNAUDITED
      );
      bqtoadcmjhdkvznmhzl = this;
      btaomodwytqnozbssan.bkctflqpmnptkckehdv(this);
   }

   public static batqmzqcbmuzfjtbnmu bcejjiplxbpcduyoewo() {
      return bqtoadcmjhdkvznmhzl;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bupjcdexpmkvgzzrtxp();
      this.bjhpuajpvcsggqevivy.bjxdqckuiesknxsfats();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bupjcdexpmkvgzzrtxp();
      this.bjhpuajpvcsggqevivy.bucesqkqtpivjgfahau();
   }

   private boolean btmvgclhmscfvbxrlxa() {
      return this.brvtqdpmqzltpugyfmh.bzasaihdbjxonxhsoky("Aura") || this.brvtqdpmqzltpugyfmh.bzasaihdbjxonxhsoky("Both");
   }

   private boolean bwuxbapmfhfsjoesmpq() {
      return this.brvtqdpmqzltpugyfmh.bzasaihdbjxonxhsoky("Boxes") || this.brvtqdpmqzltpugyfmh.bzasaihdbjxonxhsoky("Both");
   }

   private double btrjdqrwtbtofpwfgnx() {
      return bnilqlqzshukplkmrwt.bmwotcneisoiblmrzis(this.bgujwyeqjzjtjfzbgyp.bhjfvyxsgudcgswdbor());
   }

   private double bevijdqfjwsnmdrwwna() {
      if (this.bnsaugkhivhhxbijpzr.bzasaihdbjxonxhsoky("Horizontal")) {
         return 0.0;
      } else {
         return this.bnsaugkhivhhxbijpzr.bzasaihdbjxonxhsoky("Custom")
            ? bnilqlqzshukplkmrwt.bmwotcneisoiblmrzis(this.bkptqdlmbvloiuzmqwa.bhjfvyxsgudcgswdbor())
            : this.btrjdqrwtbtofpwfgnx();
      }
   }

   private double bvggsbqybiueyotkuce() {
      return Math.max(this.btrjdqrwtbtofpwfgnx(), this.bevijdqfjwsnmdrwwna());
   }

   private void bxvtbolkofdjbsbsozb() {
      double var1 = this.btrjdqrwtbtofpwfgnx();
      double var3 = this.bevijdqfjwsnmdrwwna();
      if (Double.compare(var1, this.bpzpofhfppspqjnhzyy) != 0 || Double.compare(var3, this.bmwnpivzwziobrkmugp) != 0) {
         this.bupjcdexpmkvgzzrtxp();
         this.bpzpofhfppspqjnhzyy = var1;
         this.bmwnpivzwziobrkmugp = var3;
      }
   }

   private void bxeoqrzhizjkdhdcazt() {
      this.bwleoywiofjzywbxvum = false;
      this.bmztfdbeurnfclgrvxs = null;
      this.boyvuksbgwhdrviylgs = null;
      this.bxqndpuxmelbnqbhvap.bobwzwehhhdsnmvhjhg();
      this.bjgfvduhtzqqfjxgire = 12.0;
   }

   private void brtzbjzpvxzwhddshod() {
      this.bewdaueuxdljglrskec.bupjcdexpmkvgzzrtxp();
      this.bmriehnbbztlerikfyq = null;
   }

   private void bupjcdexpmkvgzzrtxp() {
      this.bqsabigczruudfkyggs = null;
      this.bjbxqmevnksivfxyfda = false;
      this.bxeoqrzhizjkdhdcazt();
      this.brtzbjzpvxzwhddshod();
   }

   private float physicalYaw() {
      return bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() ? bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji() : this.bxlmatrogqhhngijwkl.field_1724.method_36454();
   }

   private float bxlvoogdfotthcfybyp() {
      return bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() ? bdouxrpiozhfqfxdiem.bkbywhjeernwrivvvnq() : this.bxlmatrogqhhngijwkl.field_1724.method_36455();
   }

   private boolean bovtuleduxbceablagd() {
      if (this.bgwurxvfycayhcshpjz() && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()) {
         btaomodwytqnozbssan var1 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
         return var1 == null || var1 == this;
      } else {
         return false;
      }
   }

   private void bmsrminxdzdkhbnbrev() {
      if (this.bewdaueuxdljglrskec.bquzjyagslmdolarjxn() != null
         && (
            this.bmovvowgmupjqcpqmem() == null
               || this.bmriehnbbztlerikfyq == null
               || !class_1799.method_7973(this.bmriehnbbztlerikfyq, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
               || !this.bewdaueuxdljglrskec
                  .benumylyzzmtucdkghr(
                     this.bqsabigczruudfkyggs,
                     this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                     this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
                     bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg()
                  )
         )) {
         this.brtzbjzpvxzwhddshod();
      }
   }

   private boolean bgwurxvfycayhcshpjz() {
      this.bxvtbolkofdjbsbsozb();
      if (this.blnkycjhotsdbmeggss()
         && this.beltflavnudoajtbhym()
         && this.bxlmatrogqhhngijwkl.method_18854()
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.method_1560() == this.bxlmatrogqhhngijwkl.field_1724
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5765()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5681()
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.bxlmatrogqhhngijwkl.field_1724.field_7498
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
         && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && !barmyywqevseuzkmjfd.btsodkwiuaumjqekjgx()
         && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
         && !bdouxrpiozhfqfxdiem.bewdaueuxdljglrskec()) {
         com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var1 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
         brtrqdjaojhkiehriqq var2 = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         return (var1 == null || !var1.blnkycjhotsdbmeggss()) && (var2 == null || var2.boljjsjvovrnvdobsdl() == null);
      } else {
         return false;
      }
   }

   private class_1297 bmovvowgmupjqcpqmem() {
      this.bxvtbolkofdjbsbsozb();
      return this.bgwurxvfycayhcshpjz()
            && this.bqsabigczruudfkyggs != null
            && this.bqsabigczruudfkyggs.target() instanceof class_1297 var1
            && this.bxlrbwggitbjmynjyzm(var1)
            && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628()) == var1
            && this.bqsabigczruudfkyggs
               .matches(
                  this.bxlmatrogqhhngijwkl.method_1562().method_48296(),
                  this.bxlmatrogqhhngijwkl.field_1724,
                  this.bxlmatrogqhhngijwkl.field_1687,
                  this.bxlmatrogqhhngijwkl.method_1560(),
                  var1,
                  var1.method_5628(),
                  this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                  this.bvggsbqybiueyotkuce()
               )
         ? var1
         : null;
   }

   private boolean bduerghvnfxovuowvek(class_1297 var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && var1 != null) {
         beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var2 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
         class_243 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_33571();
         class_243 var4 = var1.method_5829().method_1005();
         return bscesnbzsvqjaftmpal.bkctflqpmnptkckehdv(
            var2.yaw(),
            var2.pitch(),
            var3.field_1352,
            var3.field_1351,
            var3.field_1350,
            var4.field_1352,
            var4.field_1351,
            var4.field_1350,
            this.bjzmtvkdifnjazyrxvm.bhjfvyxsgudcgswdbor()
         );
      } else {
         return false;
      }
   }

   private boolean bvgzgwrclrwtmyyzdmz(float var1, float var2) {
      beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var3 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
      return bscesnbzsvqjaftmpal.bhchzcpptyvoksmewkr(var3.yaw(), var3.pitch(), var1, var2, this.bjzmtvkdifnjazyrxvm.bhjfvyxsgudcgswdbor());
   }

   private class_1297 bubnqjjqzgdnraqsdfc() {
      class_1297 var1 = this.bmovvowgmupjqcpqmem();
      return var1 != null && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var2 && var2.method_17782() == var1 ? var1 : null;
   }

   public class_1297 bsudpblprsedsrqrfym() {
      class_1297 var1 = this.bjbxqmevnksivfxyfda ? this.bubnqjjqzgdnraqsdfc() : null;
      return var1 != null && this.bduerghvnfxovuowvek(var1) ? var1 : null;
   }

   public boolean btqrcmqinkfxbqptkfu(class_1297 var1) {
      return var1 != null && this.bsudpblprsedsrqrfym() == var1;
   }

   public static void bkctflqpmnptkckehdv(class_746 var0, class_1297 var1, class_1297 var2, boolean var3) {
      batqmzqcbmuzfjtbnmu var4 = bqtoadcmjhdkvznmhzl;
      if (var4 != null) {
         var4.bxvtbolkofdjbsbsozb();
         if (var3
            && !(var4.bvggsbqybiueyotkuce() <= 0.0)
            && var0 == var4.bxlmatrogqhhngijwkl.field_1724
            && var1 == var0
            && var4.bgwurxvfycayhcshpjz()
            && var4.bxlrbwggitbjmynjyzm(var2)
            && var4.bxlmatrogqhhngijwkl.field_1687.method_8469(var2.method_5628()) == var2) {
            float var5 = var4.physicalYaw();
            float var6 = var4.bxlvoogdfotthcfybyp();
            bztrzobnygajsvwdxbf var7 = bztrzobnygajsvwdxbf.capture(
               var4.bxlmatrogqhhngijwkl.method_1562().method_48296(),
               var0,
               var4.bxlmatrogqhhngijwkl.field_1687,
               var1,
               var2,
               var2.method_5628(),
               var0.field_6012,
               var4.bvggsbqybiueyotkuce(),
               var5,
               var6
            );
            if (var7 == null) {
               var4.bupjcdexpmkvgzzrtxp();
            } else {
               if (!var7.sameTarget(var4.bqsabigczruudfkyggs)) {
                  var4.bxeoqrzhizjkdhdcazt();
                  var4.brtzbjzpvxzwhddshod();
               }

               var4.bqsabigczruudfkyggs = var7;
               var4.bmsrminxdzdkhbnbrev();
               var4.bjbxqmevnksivfxyfda = !var4.bkctflqpmnptkckehdv(var2, var5, var6);
               if (!var4.bjbxqmevnksivfxyfda) {
                  var4.bxeoqrzhizjkdhdcazt();
               }
            }
         } else {
            var4.bupjcdexpmkvgzzrtxp();
         }
      }
   }

   private void bfrdxxirnyjkuoryghe() {
      if (!this.bgwurxvfycayhcshpjz()) {
         this.bupjcdexpmkvgzzrtxp();
      } else {
         class_746 var1 = this.bxlmatrogqhhngijwkl.field_1724;
         float var2 = var1.method_36454();
         float var3 = var1.method_36455();
         float var4 = var1.method_5791();
         float var5 = this.physicalYaw();
         float var6 = this.bxlvoogdfotthcfybyp();

         try (bhapaoucoksdlnuxexu var7 = bhapaoucoksdlnuxexu.bgrqgbkhmrpwblhebmo()) {
            var1.method_36456(var5);
            var1.method_36457(var6);
            var1.method_5847(var5);
            class_1297 var9 = var1.method_76762(1.0F, var1) instanceof class_3966 var10 ? var10.method_17782() : null;
            bkctflqpmnptkckehdv(var1, var1, var9, var9 != null && var7.bwhkeubfxxvlrrnioru(var9));
         } finally {
            var1.method_36456(var2);
            var1.method_36457(var3);
            var1.method_5847(var4);
         }
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bfrdxxirnyjkuoryghe();
      this.bmsrminxdzdkhbnbrev();
      class_1297 var1 = this.bjbxqmevnksivfxyfda ? this.bmovvowgmupjqcpqmem() : null;
      if (var1 != null && !this.bduerghvnfxovuowvek(var1)) {
         var1 = null;
      }

      if (bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()) {
         this.bxeoqrzhizjkdhdcazt();
         this.brtzbjzpvxzwhddshod();
      } else if (var1 == null) {
         this.bxeoqrzhizjkdhdcazt();
      } else {
         btaomodwytqnozbssan var2 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
         if (var2 != null && var2 != this) {
            this.bxeoqrzhizjkdhdcazt();
            this.brtzbjzpvxzwhddshod();
         } else {
            this.bwleoywiofjzywbxvum = false;
            bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var3 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
            if (var3 != null && Float.isFinite(var3.yaw()) && Float.isFinite(var3.pitch())) {
               double var4 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
                  .method_76739(this.bxlmatrogqhhngijwkl.field_1724);
               class_238 var6 = var1.method_5829();
               bhlyshbexvcyigjdcjy.benumylyzzmtucdkghr var7 = bhlyshbexvcyigjdcjy.bkctflqpmnptkckehdv(
                  var6,
                  bxhvplmueeyximfgwwl.bdyoawrbljahdmcyqqi(var6),
                  this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F),
                  var1.method_23320(),
                  this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                  var1.method_5628(),
                  var4,
                  bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq(),
                  var3.yaw(),
                  var3.pitch(),
                  this.bqsabigczruudfkyggs.sourceYaw(),
                  this.bqsabigczruudfkyggs.sourcePitch(),
                  this.btrjdqrwtbtofpwfgnx(),
                  this.bevijdqfjwsnmdrwwna()
               );
               if (var7 == null || !this.bkctflqpmnptkckehdv(var1, var7.yaw(), var7.pitch())) {
                  var7 = bhlyshbexvcyigjdcjy.bkctflqpmnptkckehdv(
                     var6,
                     var6,
                     this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F),
                     var1.method_23320(),
                     this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                     var1.method_5628(),
                     var4,
                     bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq(),
                     var3.yaw(),
                     var3.pitch(),
                     this.bqsabigczruudfkyggs.sourceYaw(),
                     this.bqsabigczruudfkyggs.sourcePitch(),
                     this.btrjdqrwtbtofpwfgnx(),
                     this.bevijdqfjwsnmdrwwna()
                  );
               }

               if (var7 != null && this.bkctflqpmnptkckehdv(var1, var7.yaw(), var7.pitch())) {
                  int var8 = 0;
                  if (this.bewdaueuxdljglrskec.bquzjyagslmdolarjxn() != null) {
                     long var9 = 3L - ((long)this.bxlmatrogqhhngijwkl.field_1724.field_6012 - this.bewdaueuxdljglrskec.bquzjyagslmdolarjxn().tick());
                     if (var9 <= 0L) {
                        this.brtzbjzpvxzwhddshod();
                     } else {
                        var8 = (int)var9;
                     }
                  }

                  bqyxddazzmwxujpdztu.benumylyzzmtucdkghr var11 = var8 > 0
                     ? bqcfaccdiybvokrmmqz.bkctflqpmnptkckehdv(
                        this.bxqndpuxmelbnqbhvap,
                        var6,
                        this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F),
                        var4,
                        bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq(),
                        var3.yaw(),
                        var3.pitch(),
                        var7.yaw(),
                        var7.pitch(),
                        var8
                     )
                     : this.bxqndpuxmelbnqbhvap
                        .bkctflqpmnptkckehdv(var3.yaw(), var3.pitch(), var7.yaw(), var7.pitch(), 6.0, 6.0, bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq(), "Natural");
                  if (var11 != null
                     && bdgfbgsckizzhdrrhrw.brtrqdjaojhkiehriqq(
                        this.bqsabigczruudfkyggs.sourceYaw(), this.bqsabigczruudfkyggs.sourcePitch(), var11.yaw(), var11.pitch(), var7.correctionLimit()
                     )) {
                     this.bpbckjnjkmjpfubpxwx = (float)var11.yaw();
                     this.bqmydyyvhqqepkjvrfx = (float)var11.pitch();
                     this.bjgfvduhtzqqfjxgire = var7.correctionLimit();
                     this.boyvuksbgwhdrviylgs = this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972();
                     this.bgsqklnbowfskghjmzy = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
                     this.bmztfdbeurnfclgrvxs = this.bqsabigczruudfkyggs;
                     this.bzatmtgbbgwglpohznt = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
                     this.bwleoywiofjzywbxvum = true;
                  } else {
                     this.bxeoqrzhizjkdhdcazt();
                  }
               } else {
                  this.bxeoqrzhizjkdhdcazt();
               }
            } else {
               this.bxeoqrzhizjkdhdcazt();
            }
         }
      }
   }

   public static boolean bjcajsazjcftpjzazsk() {
      batqmzqcbmuzfjtbnmu var0 = bqtoadcmjhdkvznmhzl;
      if (var0 != null
         && !var0.bbbxhzsczlvmsgyalqs
         && "Vanilla / unknown".equals(byulykeufmoxkldhaiw.owner())
         && var0.bsudpblprsedsrqrfym() != null
         && !var0.bxlmatrogqhhngijwkl.field_1761.method_2923()
         && !var0.bxlmatrogqhhngijwkl.field_1724.method_75202(var0.bxlmatrogqhhngijwkl.field_1724.method_6047(), 0)
         && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()) {
         btaomodwytqnozbssan var1 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
         if (var1 != null && var1 != var0) {
            return false;
         } else {
            boolean var2 = var0.bewdaueuxdljglrskec
               .bkctflqpmnptkckehdv(
                  var0.bqsabigczruudfkyggs,
                  var0.bxlmatrogqhhngijwkl.field_1724.field_6012,
                  var0.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
                  bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg()
               );
            if (var2) {
               var0.bmriehnbbztlerikfyq = var0.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972();
            }

            return var2;
         }
      } else {
         return false;
      }
   }

   @Override
   public void bwuobihozjoggitclih() {
      this.bxvtbolkofdjbsbsozb();
      if (this.bewdaueuxdljglrskec.bquzjyagslmdolarjxn() != null) {
         class_1297 var1 = this.bubnqjjqzgdnraqsdfc();
         if (var1 != null && !this.bduerghvnfxovuowvek(var1)) {
            this.brtzbjzpvxzwhddshod();
         } else if (var1 != null
            && !this.bxlmatrogqhhngijwkl.field_1761.method_2923()
            && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()
            && this.bmriehnbbztlerikfyq != null
            && class_1799.method_7973(this.bmriehnbbztlerikfyq, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
            && this.bewdaueuxdljglrskec
               .benumylyzzmtucdkghr(
                  this.bqsabigczruudfkyggs,
                  this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                  this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
                  bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg()
               )) {
            btaomodwytqnozbssan var2 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
            if (var2 != null && var2 != this) {
               this.brtzbjzpvxzwhddshod();
            } else {
               bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var3 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
               double var4 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
                  .method_76739(this.bxlmatrogqhhngijwkl.field_1724);
               if (bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
                     var3,
                     this.bxlmatrogqhhngijwkl.method_1562().method_48296(),
                     this.bxlmatrogqhhngijwkl.field_1724,
                     this.bxlmatrogqhhngijwkl.field_1687,
                     this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
                     this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
                     this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
                     this.bxlmatrogqhhngijwkl.field_1724.method_5751()
                  )
                  && this.bvgzgwrclrwtmyyzdmz(var3.yaw(), var3.pitch())
                  && this.bkctflqpmnptkckehdv(var1, var3.yaw(), var3.pitch())
                  && bhlykzwhukwxffliqda.benumylyzzmtucdkghr(var1, var3.yaw(), var3.pitch(), var4)) {
                  try (btlkvmwzbwvofsdamlm var6 = btlkvmwzbwvofsdamlm.bkjmjamacjgudbugjjn()) {
                     if (var6.bpblymqmeyxppliwbpb()) {
                        return;
                     }

                     this.bewdaueuxdljglrskec.bdmjvdejhdymmjqagsb();
                     this.bmriehnbbztlerikfyq = null;
                     this.bbbxhzsczlvmsgyalqs = true;

                     try {
                        ((MinecraftAttackInvoker)this.bxlmatrogqhhngijwkl).bullet$invokeStartAttack();
                     } finally {
                        this.bbbxhzsczlvmsgyalqs = false;
                     }
                  }
               }
            }
         } else {
            this.brtzbjzpvxzwhddshod();
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(class_1297 var1, float var2, float var3) {
      class_746 var4 = this.bxlmatrogqhhngijwkl.field_1724;
      class_638 var5 = this.bxlmatrogqhhngijwkl.field_1687;
      class_2535 var6 = this.bxlmatrogqhhngijwkl.method_1562().method_48296();
      class_1799 var7 = var4.method_6047().method_7972();
      float var8 = var4.method_36454();
      float var9 = var4.method_36455();
      float var10 = var4.method_5791();

      boolean var22;
      try (bhapaoucoksdlnuxexu var11 = bhapaoucoksdlnuxexu.bqzfakbbmxmobqdhbtk()) {
         var4.method_36456(var2);
         var4.method_36457(var3);
         var4.method_5847(var2);
         class_239 var12 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var4, var7).method_76733(var4, 1.0F, var0 -> !var0.method_7325() && var0.method_5863());
         class_634 var13 = this.bxlmatrogqhhngijwkl.method_1562();
         var22 = var12 instanceof class_3966 var14
            && var14.method_17782() == var1
            && var4 == this.bxlmatrogqhhngijwkl.field_1724
            && var5 == this.bxlmatrogqhhngijwkl.field_1687
            && var13 != null
            && var13.method_48296() == var6
            && var1.method_73183() == var5
            && !var1.method_31481()
            && var5.method_8469(var1.method_5628()) == var1
            && class_1799.method_7973(var7, var4.method_6047());
      } finally {
         var4.method_36456(var8);
         var4.method_36457(var9);
         var4.method_5847(var10);
      }

      return var22;
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      class_1297 var1 = this.bmovvowgmupjqcpqmem();
      return var1 != null && !this.bduerghvnfxovuowvek(var1)
         ? false
         : this.bwleoywiofjzywbxvum
            && this.bmztfdbeurnfclgrvxs != null
            && this.bqsabigczruudfkyggs != null
            && this.bmztfdbeurnfclgrvxs.sameTarget(this.bqsabigczruudfkyggs)
            && this.bjbxqmevnksivfxyfda
            && var1 != null
            && bztrzobnygajsvwdxbf.freshTick(this.bzatmtgbbgwglpohznt, this.bxlmatrogqhhngijwkl.field_1724.field_6012)
            && this.boyvuksbgwhdrviylgs != null
            && class_1799.method_7973(this.boyvuksbgwhdrviylgs, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
            && this.bgsqklnbowfskghjmzy == this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
            && bhlyshbexvcyigjdcjy.bkctflqpmnptkckehdv(
               var1.method_5829(),
               this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F),
               bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
                  .method_76739(this.bxlmatrogqhhngijwkl.field_1724),
               this.btrjdqrwtbtofpwfgnx(),
               this.bevijdqfjwsnmdrwwna(),
               this.physicalYaw(),
               this.bxlvoogdfotthcfybyp()
            )
            && bdgfbgsckizzhdrrhrw.brtrqdjaojhkiehriqq(
               this.physicalYaw(), this.bxlvoogdfotthcfybyp(), this.bpbckjnjkmjpfubpxwx, this.bqmydyyvhqqepkjvrfx, this.bjgfvduhtzqqfjxgire
            );
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bpbckjnjkmjpfubpxwx;
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.bqmydyyvhqqepkjvrfx;
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 0;
   }

   public static boolean bihythbeutiufpabozq() {
      batqmzqcbmuzfjtbnmu var0 = bqtoadcmjhdkvznmhzl;
      return var0 != null && var0.blnkycjhotsdbmeggss() && var0.bvggsbqybiueyotkuce() > 0.0;
   }

   public static boolean bzasaihdbjxonxhsoky(class_1297 var0) {
      batqmzqcbmuzfjtbnmu var1 = bqtoadcmjhdkvznmhzl;
      return var1 != null
         && var1.bovtuleduxbceablagd()
         && var1.bvggsbqybiueyotkuce() > 0.0
         && var1.bxlrbwggitbjmynjyzm(var0)
         && benumylyzzmtucdkghr(var0.method_5829());
   }

   public static class_238 bkctflqpmnptkckehdv(class_1297 var0, class_238 var1) {
      if (var1 != null && bzasaihdbjxonxhsoky(var0)) {
         bnilqlqzshukplkmrwt.bkctflqpmnptkckehdv var2 = bnilqlqzshukplkmrwt.bfxqezogxjgsojjjzvw(
            bqtoadcmjhdkvznmhzl.btrjdqrwtbtofpwfgnx(),
            bqtoadcmjhdkvznmhzl.bevijdqfjwsnmdrwwna(),
            var1.field_1323,
            var1.field_1322,
            var1.field_1321,
            var1.field_1320,
            var1.field_1325,
            var1.field_1324
         );
         return var2 == null ? var1 : new class_238(var2.minX(), var2.minY(), var2.minZ(), var2.maxX(), var2.maxY(), var2.maxZ());
      } else {
         return var1;
      }
   }

   private boolean beltflavnudoajtbhym() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569();
   }

   private boolean bxlrbwggitbjmynjyzm(class_1297 var1) {
      return var1 instanceof class_1657
         && var1 != this.bxlmatrogqhhngijwkl.field_1724
         && var1 != this.bxlmatrogqhhngijwkl.method_1560()
         && var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && var1.method_5805()
         && !var1.method_31481()
         && !var1.method_7325()
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1);
   }

   private static boolean benumylyzzmtucdkghr(class_238 var0) {
      return var0 != null
         && bnilqlqzshukplkmrwt.brtrqdjaojhkiehriqq(var0.field_1323, var0.field_1322, var0.field_1321, var0.field_1320, var0.field_1325, var0.field_1324);
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.blnkycjhotsdbmeggss() && this.beltflavnudoajtbhym()) {
         com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
            .bxdxhihvtwqgjhczqsu("TargetAura");
         if (!this.btmvgclhmscfvbxrlxa() || var2 != null && var2.blnkycjhotsdbmeggss()) {
            this.bjhpuajpvcsggqevivy.bucesqkqtpivjgfahau();
         } else {
            this.bjhpuajpvcsggqevivy.bvvjsfohvxmiundfxqx(var1);
         }

         if (this.bwuxbapmfhfsjoesmpq()) {
            float var3 = this.bxlmatrogqhhngijwkl.method_61966().method_60637(false);
            class_1297 var4 = this.bavnoohncodpszazkth.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var5
               ? var5.method_17782()
               : null;
            double var7 = this.buyfhcegrwiqlwlmmmp.bhjfvyxsgudcgswdbor() * this.buyfhcegrwiqlwlmmmp.bhjfvyxsgudcgswdbor();
            bpbataxrwzefbfgjros.bkctflqpmnptkckehdv(
               var1,
               this.buxwemgsfnmgfuvsulk.bmwcsftxhkayxvxszyk(),
               () -> {
                  bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(false);

                  for (class_1657 var7x : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
                     if (this.bxlrbwggitbjmynjyzm(var7x) && !(this.bxlmatrogqhhngijwkl.field_1724.method_5858(var7x) > var7)) {
                        class_238 var8 = var7x.method_5829();
                        class_238 var9 = bkctflqpmnptkckehdv(var7x, var8);
                        double var10 = class_3532.method_16436(var3, var7x.field_6038, var7x.method_23317());
                        double var12 = class_3532.method_16436(var3, var7x.field_5971, var7x.method_23318());
                        double var14 = class_3532.method_16436(var3, var7x.field_5989, var7x.method_23321());
                        double var16 = var10 - var7x.method_23317();
                        double var18 = var12 - var7x.method_23318();
                        double var20 = var14 - var7x.method_23321();
                        var9 = var9.method_989(var16, var18, var20);
                        if (benumylyzzmtucdkghr(var9) && bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var9)) {
                           com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var22 = var7x == var4
                              ? this.bvgrltjjtyjlxbleptc
                              : this.bjbnodxnelveovkgpwa;
                           float var23 = (float)this.bebhapmekdkcxvxhpoh.bhjfvyxsgudcgswdbor();
                           int var24 = bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
                              var22.bpvqghyyqcbnbqxnzhb(), var22.bdbvqfgrrnlykvtdejv(), var22.bceshbgawqaxmizvrdy(), var23
                           );
                           if (this.bnxfdvjcerjvnduzuxo.bzasaihdbjxonxhsoky("Filled") || this.bnxfdvjcerjvnduzuxo.bzasaihdbjxonxhsoky("Both")) {
                              int var25 = bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
                                 var22.bpvqghyyqcbnbqxnzhb(),
                                 var22.bdbvqfgrrnlykvtdejv(),
                                 var22.bceshbgawqaxmizvrdy(),
                                 var23 * (float)this.bxldzqwlgygsxocffbz.bhjfvyxsgudcgswdbor()
                              );
                              bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var1.matrices(), var1.consumers(), var9, var25);
                           }

                           if (this.bnxfdvjcerjvnduzuxo.bzasaihdbjxonxhsoky("Corners")) {
                              bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(
                                 var1.matrices(),
                                 var1.consumers(),
                                 var9,
                                 var24,
                                 (float)this.bftljdhwkddovyyhqon.bhjfvyxsgudcgswdbor(),
                                 (float)this.brvunrbcyflpgxbmvtf.bhjfvyxsgudcgswdbor()
                              );
                           } else if (!this.bnxfdvjcerjvnduzuxo.bzasaihdbjxonxhsoky("Filled")) {
                              bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                                 var1.matrices(), var1.consumers(), var9, var24, (float)this.bftljdhwkddovyyhqon.bhjfvyxsgudcgswdbor()
                              );
                           }

                           if (this.bxyfecmdmizmnnkxycb.bmwcsftxhkayxvxszyk()) {
                              int var27 = bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
                                 this.bilhuhlpvucukmbxdgr.bpvqghyyqcbnbqxnzhb(),
                                 this.bilhuhlpvucukmbxdgr.bdbvqfgrrnlykvtdejv(),
                                 this.bilhuhlpvucukmbxdgr.bceshbgawqaxmizvrdy(),
                                 var23 * 0.65F
                              );
                              bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                                 var1.matrices(),
                                 var1.consumers(),
                                 var8.method_989(var16, var18, var20),
                                 var27,
                                 (float)this.bftljdhwkddovyyhqon.bhjfvyxsgudcgswdbor()
                              );
                           }
                        }
                     }
                  }
               }
            );
         }
      } else {
         this.bjhpuajpvcsggqevivy.bucesqkqtpivjgfahau();
      }
   }
}
