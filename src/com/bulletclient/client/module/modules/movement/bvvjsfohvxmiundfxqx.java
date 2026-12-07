package com.bulletclient.client.module.modules.movement;

import com.bulletclient.client.module.modules.combat.batqmzqcbmuzfjtbnmu;
import com.bulletclient.client.module.modules.combat.bobwzwehhhdsnmvhjhg;
import com.bulletclient.client.module.modules.combat.bpzotoruksazpirqayu;
import com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bdfzwhievrfwaznlkmt;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.beysvrqjyqeyqylkdbq;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bkaofnzgxkgroplfqym;
import com.bulletclient.client.util.bnugayxdmraxexqdpoh;
import com.bulletclient.client.util.bqdnwialmgazjchfykn;
import com.bulletclient.client.util.bqwdeoxubxaiktiqyrn;
import com.bulletclient.client.util.bscesnbzsvqjaftmpal;
import com.bulletclient.client.util.btbapyohvwquerlxebq;
import com.bulletclient.client.util.bxkkmvajnhrtruecana;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.BooleanSupplier;
import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2346;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4050;
import net.minecraft.class_5134;
import net.minecraft.class_746;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bvvjsfohvxmiundfxqx extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan {
   private static bvvjsfohvxmiundfxqx bjvzofurmavoyzdhhzk;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bqexzrgwlweqhrdllqk = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Silent Aim", "Normal", "Silent Aim", "Speed", "Ninja", "Eagle", "Godbridge")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxafjkpgftdwomjocim = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Silent FOV", 90.0, 1.0, 360.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxsmbfsuplptiumltze = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Safe Walk", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bakkzxthvgunqdszolc = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Godbridge Jumps", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxddarpkrajbalsvlxl = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Edge Jumps", true)
   );
   private final btbapyohvwquerlxebq bssftacceyarisstook = new btbapyohvwquerlxebq();
   private class_746 bzovqxpfdeampmnceco;
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private class_1799 bdxymfzeuvasxegqxby = class_1799.field_8037;
   private int bbmhjtpwzmcvrguvfwy = -1;
   private int bwsyyydpowttegatrpo;
   private bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr bjbpzjwnxkrmnalnxvn;
   private boolean bxcravakrbaxohggcja;
   private boolean bthmeqdlqalnwqbrdlm;
   private float bpbckjnjkmjpfubpxwx;
   private float bqmydyyvhqqepkjvrfx;
   private float bjowlqkgxhwmrmwkkuv = Float.NaN;
   private float bqicpcwmyxltdyluuvw = Float.NaN;
   private float bjjfydzgqrfcmmcksen;
   private float bxmrecsjrjntnccpdyj;
   private int bmxbnxaybffouiotzgc = -1;
   private int bbmryqpphjuqxotjhjy = Integer.MIN_VALUE;
   private int bbksmzqxlcupjuarqyj;
   private boolean bailssvfuycropobomx;
   private boolean bigcauzrdjxqnootqak;
   private boolean bkxchtraauylcuevzqm;
   private class_243 bwomknymjnkuacxyfhw;
   private class_243 blyxhlvdagetwyiyete;
   private class_243 bxxwkkcwmjdqwtopmsv;
   private bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv blktvukdhhqwzapkzwc;
   private String bxzshxmhngwxxrqfdxj = "idle";
   private String booxhfvitmvshtsjbfm = "none";
   private int bzvtmkjbrxoakpjszrb = -1;
   private int blgttpounrksigaythr = -1;

   public bvvjsfohvxmiundfxqx() {
      super(
         "Scaffold",
         "Bridges with FastPlace timing. Speed and Godbridge use native sprint and edge jumps; Ninja and Eagle time edge sneaking.",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MOVEMENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      bjvzofurmavoyzdhhzk = this;
      btaomodwytqnozbssan.bkctflqpmnptkckehdv(this);
   }

   public static bvvjsfohvxmiundfxqx bnfzgyepmwkfytncqnv() {
      return bjvzofurmavoyzdhhzk;
   }

   @Override
   public String bzmveneirjkmrmmpmil() {
      return this.bqexzrgwlweqhrdllqk.bzasaihdbjxonxhsoky("Godbridge") ? "Godbridge Silent Aim" : this.bqexzrgwlweqhrdllqk.bftnhtyrririhlmzfns();
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 2;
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
   public boolean bfnsuzvcsbyccduijpu() {
      return !this.bhjizpbtgdzhfwbudto() ? false : this.bxcravakrbaxohggcja && this.bjjdgcicxqsunpbwtrq() && this.contextCurrent();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return "mode="
         + this.bqexzrgwlweqhrdllqk.bftnhtyrririhlmzfns()
         + " state="
         + this.bxzshxmhngwxxrqfdxj
         + " request="
         + this.bxcravakrbaxohggcja
         + " look="
         + this.bpbckjnjkmjpfubpxwx
         + ","
         + this.bqmydyyvhqqepkjvrfx
         + " goal="
         + this.bjjfydzgqrfcmmcksen
         + ","
         + this.bxmrecsjrjntnccpdyj
         + " offset="
         + this.bmxbnxaybffouiotzgc
         + " target="
         + (this.bjbpzjwnxkrmnalnxvn == null ? "none" : this.bjbpzjwnxkrmnalnxvn.target().method_23854())
         + " support="
         + (this.bjbpzjwnxkrmnalnxvn == null ? "none" : this.bjbpzjwnxkrmnalnxvn.support().method_23854())
         + " face="
         + (this.bjbpzjwnxkrmnalnxvn == null ? "none" : this.bjbpzjwnxkrmnalnxvn.face())
         + " slot="
         + this.bbmhjtpwzmcvrguvfwy
         + " count="
         + this.bdxymfzeuvasxegqxby.method_7947()
         + "/"
         + (this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7947())
         + " fastPlaceTiming=true base="
         + this.bbmryqpphjuqxotjhjy
         + " placed="
         + this.bbksmzqxlcupjuarqyj
         + " edgeSneak="
         + this.bailssvfuycropobomx
         + " jump="
         + this.bigcauzrdjxqnootqak
         + " lastStop="
         + this.bzvtmkjbrxoakpjszrb
         + ":"
         + this.booxhfvitmvshtsjbfm;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.booxhfvitmvshtsjbfm = "none";
      this.bzvtmkjbrxoakpjszrb = this.blgttpounrksigaythr = -1;
      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobwzwehhhdsnmvhjhg();
      bobwzwehhhdsnmvhjhg var1 = bobwzwehhhdsnmvhjhg.byfsgdxrollutceygtc();
      if (var1 != null) {
         var1.bbuczoviumwryvomuvj();
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bxcravakrbaxohggcja = false;
      this.bjbpzjwnxkrmnalnxvn = null;
      this.bailssvfuycropobomx = this.bigcauzrdjxqnootqak = this.bkxchtraauylcuevzqm = false;
      boolean var1 = this.bciidizgdnlafjikpmg();
      if (var1 && this.bjbfxqfpqdkyiqjrarv() && this.bfvanjsvonseusmlhkc()) {
         class_2535 var2 = this.bxlmatrogqhhngijwkl.method_1562().method_48296();
         if (this.bzovqxpfdeampmnceco != this.bxlmatrogqhhngijwkl.field_1724
            || this.bqvfnbleutdmpguxhqn != this.bxlmatrogqhhngijwkl.field_1687
            || this.bssjifcbliuubueddkh != var2
            || this.bbmhjtpwzmcvrguvfwy != this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
            || !bqwdeoxubxaiktiqyrn.brtrqdjaojhkiehriqq(this.bdxymfzeuvasxegqxby, this.bxlmatrogqhhngijwkl.field_1724.method_6047())) {
            this.bhzjqmuuyhkwsalolld("session, selected slot or block identity changed");
            int var3 = this.bzovqxpfdeampmnceco == this.bxlmatrogqhhngijwkl.field_1724
                  && this.bqvfnbleutdmpguxhqn == this.bxlmatrogqhhngijwkl.field_1687
                  && this.bssjifcbliuubueddkh == var2
               ? this.bbmryqpphjuqxotjhjy
               : Integer.MIN_VALUE;
            this.bobwzwehhhdsnmvhjhg();
            this.bzovqxpfdeampmnceco = this.bxlmatrogqhhngijwkl.field_1724;
            this.bqvfnbleutdmpguxhqn = this.bxlmatrogqhhngijwkl.field_1687;
            this.bssjifcbliuubueddkh = var2;
            this.bbmhjtpwzmcvrguvfwy = this.bzovqxpfdeampmnceco.method_31548().method_67532();
            this.bdxymfzeuvasxegqxby = this.bzovqxpfdeampmnceco.method_6047().method_7972();
            this.bbmryqpphjuqxotjhjy = !this.bzovqxpfdeampmnceco.method_24828() && var3 != Integer.MIN_VALUE
               ? var3
               : (int)Math.floor(this.bzovqxpfdeampmnceco.method_5829().field_1322) - 1;
         }

         this.bwsyyydpowttegatrpo = this.bzovqxpfdeampmnceco.field_6012;
         this.blktvukdhhqwzapkzwc = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
         if (this.blktvukdhhqwzapkzwc == null) {
            this.bssftacceyarisstook.bobwzwehhhdsnmvhjhg();
         }

         btaomodwytqnozbssan var19 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
         if (bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null
            && (var19 == null || var19 == this || var19 == bpzotoruksazpirqayu.bnxrmoqujmckcqrgirl() || var19 == batqmzqcbmuzfjtbnmu.bcejjiplxbpcduyoewo())
            && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()) {
            if (this.bzovqxpfdeampmnceco.method_24828()) {
               this.bbmryqpphjuqxotjhjy = (int)Math.floor(this.bzovqxpfdeampmnceco.method_5829().field_1322) - 1;
            }

            if (this.bmxbnxaybffouiotzgc < 0) {
               this.bmxbnxaybffouiotzgc = this.bqexzrgwlweqhrdllqk.bzasaihdbjxonxhsoky("Godbridge") ? 3 : 4;
            }

            class_10185 var4 = this.bqvfnbleutdmpguxhqn(false, false);
            this.bigcauzrdjxqnootqak = this.bqexzrgwlweqhrdllqk.bzasaihdbjxonxhsoky("Godbridge")
               && this.bakkzxthvgunqdszolc.bmwcsftxhkayxvxszyk()
               && this.bbksmzqxlcupjuarqyj >= 8
               && this.bzovqxpfdeampmnceco.method_24828()
               && !var4.comp_3164();
            if (bxkkmvajnhrtruecana.bkctflqpmnptkckehdv(
               this.bqexzrgwlweqhrdllqk.bftnhtyrririhlmzfns(),
               this.bzovqxpfdeampmnceco.method_24828(),
               this.bigcauzrdjxqnootqak || var4.comp_3163(),
               var4.comp_3159(),
               var4.comp_3160(),
               var4.comp_3164()
            )) {
               this.bmxbnxaybffouiotzgc = 0;
            }

            class_243 var5 = this.bfxqezogxjgsojjjzvw(var4, false);
            class_2338 var6 = new class_2338(
               (int)Math.floor(this.bzovqxpfdeampmnceco.method_23317() + var5.field_1352),
               this.bbmryqpphjuqxotjhjy,
               (int)Math.floor(this.bzovqxpfdeampmnceco.method_23321() + var5.field_1350)
            );
            this.bailssvfuycropobomx = bnugayxdmraxexqdpoh.bkctflqpmnptkckehdv(
               this.bqexzrgwlweqhrdllqk.bftnhtyrririhlmzfns(),
               this.bxsmbfsuplptiumltze.bmwcsftxhkayxvxszyk(),
               this.bdmvtagzavpyabgrtov(var6),
               this.bbksmzqxlcupjuarqyj
            );
            this.bigcauzrdjxqnootqak = this.bigcauzrdjxqnootqak | (this.bjjdgcicxqsunpbwtrq() && this.bzovqxpfdeampmnceco.method_24828() && var4.comp_3163());
            this.bigcauzrdjxqnootqak = this.bigcauzrdjxqnootqak
               | (
                  this.bjjdgcicxqsunpbwtrq()
                     && bnugayxdmraxexqdpoh.brtrqdjaojhkiehriqq(
                        this.bxddarpkrajbalsvlxl.bmwcsftxhkayxvxszyk(),
                        this.bzovqxpfdeampmnceco.method_24828(),
                        this.bdmvtagzavpyabgrtov(var6),
                        var4.comp_3164() || this.bailssvfuycropobomx
                     )
               );
            this.bkxchtraauylcuevzqm = bxkkmvajnhrtruecana.bkctflqpmnptkckehdv(
               this.bqexzrgwlweqhrdllqk.bftnhtyrririhlmzfns(),
               this.bzovqxpfdeampmnceco.method_24828(),
               this.bigcauzrdjxqnootqak,
               var4.comp_3159(),
               var4.comp_3160(),
               var4.comp_3164() || this.bailssvfuycropobomx
            );
            if (this.bkxchtraauylcuevzqm) {
               this.bmxbnxaybffouiotzgc = 0;
            }

            class_243 var7 = this.bfxqezogxjgsojjjzvw(this.bqvfnbleutdmpguxhqn(this.bailssvfuycropobomx, this.bigcauzrdjxqnootqak), this.bigcauzrdjxqnootqak);
            class_4050 var8 = !this.bxlmatrogqhhngijwkl.field_1690.field_1832.method_1434() && !this.bailssvfuycropobomx
               ? class_4050.field_18076
               : class_4050.field_18081;
            double var9 = this.bzovqxpfdeampmnceco.method_18377(var8).comp_2187();
            this.bwomknymjnkuacxyfhw = new class_243(
               this.bzovqxpfdeampmnceco.method_23317() + var7.field_1352,
               this.bzovqxpfdeampmnceco.method_23318() + var7.field_1351 + var9,
               this.bzovqxpfdeampmnceco.method_23321() + var7.field_1350
            );
            this.blyxhlvdagetwyiyete = this.bzovqxpfdeampmnceco.method_73189();
            this.bxxwkkcwmjdqwtopmsv = bnugayxdmraxexqdpoh.bkctflqpmnptkckehdv(var4, (float)this.bzsbbtiuiimckiioovl());
            class_2338[] var11 = this.bedkwqzcntwyiqcqsjl();
            bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw var12 = this.bqexzrgwlweqhrdllqk.bzasaihdbjxonxhsoky("Normal") ? null : this.benumylyzzmtucdkghr(var11);
            this.bjbpzjwnxkrmnalnxvn = this.bqexzrgwlweqhrdllqk.bzasaihdbjxonxhsoky("Normal")
               ? this.bkctflqpmnptkckehdv(var11)
               : (var12 == null ? null : var12.plan());
            if (!this.bjjdgcicxqsunpbwtrq()) {
               this.bthmeqdlqalnwqbrdlm = false;
               this.bssftacceyarisstook.bobwzwehhhdsnmvhjhg();
               this.bxzshxmhngwxxrqfdxj = "crosshair";
            } else {
               bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv var13 = var12 == null ? null : var12.goal();
               bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv var14 = var12 == null ? null : var12.intent();
               if (var13 == null && !this.bthmeqdlqalnwqbrdlm && !this.bigcauzrdjxqnootqak && !this.bkxchtraauylcuevzqm) {
                  this.bxzshxmhngwxxrqfdxj = "no-face";
               } else {
                  bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var15 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
                  float var16 = var15 == null ? this.bzovqxpfdeampmnceco.method_36454() : var15.yaw();
                  float var17 = var15 == null ? this.bzovqxpfdeampmnceco.method_36455() : var15.pitch();
                  if (var13 != null) {
                     this.bmxbnxaybffouiotzgc = var13.offset();
                     this.bjjfydzgqrfcmmcksen = (float)var13.yaw();
                     this.bxmrecsjrjntnccpdyj = (float)var13.pitch();
                  } else {
                     this.bjjfydzgqrfcmmcksen = (float)(
                        var16 + bdfzwhievrfwaznlkmt.bxqaqxbggecehklvviz(this.bzsbbtiuiimckiioovl() + this.bmxbnxaybffouiotzgc * 45 - var16)
                     );
                     this.bxmrecsjrjntnccpdyj = var17;
                  }

                  if (var14 != null) {
                     this.bjowlqkgxhwmrmwkkuv = (float)var14.yaw();
                     this.bqicpcwmyxltdyluuvw = (float)var14.pitch();
                  } else if (!this.bthmeqdlqalnwqbrdlm) {
                     beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var18 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
                     this.bjowlqkgxhwmrmwkkuv = var18 == null ? Float.NaN : var18.yaw();
                     this.bqicpcwmyxltdyluuvw = var18 == null ? Float.NaN : var18.pitch();
                  }

                  btbapyohvwquerlxebq.bkctflqpmnptkckehdv var20 = this.bssftacceyarisstook
                     .bkctflqpmnptkckehdv(
                        (float)this.bzsbbtiuiimckiioovl(),
                        this.bmxbnxaybffouiotzgc,
                        var16,
                        var17,
                        this.bxmrecsjrjntnccpdyj,
                        bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq(),
                        var13 != null
                     );
                  this.bpbckjnjkmjpfubpxwx = this.bkxchtraauylcuevzqm
                     ? (float)this.bzsbbtiuiimckiioovl()
                     : (var13 == null ? var20.yaw() : this.bjjfydzgqrfcmmcksen);
                  this.bqmydyyvhqqepkjvrfx = var20.pitch();
                  this.bxcravakrbaxohggcja = this.bthmeqdlqalnwqbrdlm = true;
                  this.bxzshxmhngwxxrqfdxj = "preparing";
               }
            }
         } else {
            this.bhzjqmuuyhkwsalolld("another rotation owner or native use phase");
            this.bthmeqdlqalnwqbrdlm = false;
            this.bssftacceyarisstook.bobwzwehhhdsnmvhjhg();
            this.bxzshxmhngwxxrqfdxj = "other-owner";
         }
      } else {
         if (this.bthmeqdlqalnwqbrdlm || this.bxcravakrbaxohggcja) {
            this.bhzjqmuuyhkwsalolld(!var1 ? this.bxarqzmxnynlrdcstnm() : (!this.bjbfxqfpqdkyiqjrarv() ? "held block unavailable" : "movement stopped"));
         }

         this.bobwzwehhhdsnmvhjhg();
      }
   }

   public boolean bkctflqpmnptkckehdv(class_746 var1, class_10185 var2, class_241 var3) {
      if (this.blnkycjhotsdbmeggss()
         && this.bxsmbfsuplptiumltze.bmwcsftxhkayxvxszyk()
         && var1 == this.bxlmatrogqhhngijwkl.field_1724
         && this.bciidizgdnlafjikpmg()
         && this.bjbfxqfpqdkyiqjrarv()) {
         return this.bqexzrgwlweqhrdllqk.bzasaihdbjxonxhsoky("Normal")
            ? com.bulletclient.client.module.modules.movement.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(var1, var3, 1.0)
            : this.bailssvfuycropobomx && this.contextCurrent();
      } else {
         return false;
      }
   }

   public boolean bnqwlbgtswoezrxufrb() {
      if (this.bjjdgcicxqsunpbwtrq() && this.bfnsuzvcsbyccduijpu()) {
         return true;
      } else {
         return !this.contextCurrent()
            ? false
            : this.bjbpzjwnxkrmnalnxvn != null
               && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null
               && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null
               && this.bvgzgwrclrwtmyyzdmz(bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs()) != null;
      }
   }

   public class_10185 benumylyzzmtucdkghr(class_10185 var1) {
      if (this.bfnsuzvcsbyccduijpu() && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this && bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy()) {
         class_10185 var2 = bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv(
            var1, bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji(), bdouxrpiozhfqfxdiem.bmwnpivzwziobrkmugp(), bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq()
         );
         boolean var3 = this.bigcauzrdjxqnootqak && this.bzovqxpfdeampmnceco.method_24828();
         if (var3) {
            this.bigcauzrdjxqnootqak = false;
            if (this.bqexzrgwlweqhrdllqk.bzasaihdbjxonxhsoky("Godbridge") && this.bbksmzqxlcupjuarqyj >= 8) {
               this.bbksmzqxlcupjuarqyj = 0;
            }
         }

         return new class_10185(
            var2.comp_3159(),
            var2.comp_3160(),
            var2.comp_3161(),
            var2.comp_3162(),
            var1.comp_3163() || var3,
            var1.comp_3164(),
            var1.comp_3165()
               || bxkkmvajnhrtruecana.bkctflqpmnptkckehdv(
                  this.bqexzrgwlweqhrdllqk.bftnhtyrririhlmzfns(), this.bzovqxpfdeampmnceco.method_24828(), var2.comp_3159(), var2.comp_3160(), var1.comp_3164()
               )
         );
      } else {
         return null;
      }
   }

   public boolean bzszyxyyfxuuqsfgisx() {
      return this.biqbueerjiljymorpot();
   }

   public boolean bhlnjkjecynkkuuajfo(class_746 var1) {
      if (this.bjjdgcicxqsunpbwtrq() && var1 == this.bzovqxpfdeampmnceco && var1 == this.bxlmatrogqhhngijwkl.field_1724) {
         boolean var2 = bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy();
         boolean var3 = var2 && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this;
         int var4 = (var2 ? 1 : 0) | (var3 ? 2 : 0);
         if (this.blgttpounrksigaythr != var4) {
            this.blgttpounrksigaythr = var4;
            bbcajhubpjjjivgrnqs.bzujzkwqutjsgvveokp(
               "scaffold-native-basis",
               "basis="
                  + var2
                  + " owned="
                  + var3
                  + " nativeUse="
                  + bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
                  + " context="
                  + this.contextCurrent()
                  + " health="
                  + this.bxarqzmxnynlrdcstnm()
                  + " physical="
                  + this.bqvfnbleutdmpguxhqn(false, false)
                  + " mode="
                  + this.bqexzrgwlweqhrdllqk.bftnhtyrririhlmzfns()
                  + " request="
                  + this.bxcravakrbaxohggcja
                  + " offset="
                  + this.bmxbnxaybffouiotzgc
                  + " tick="
                  + var1.field_6012
                  + "/"
                  + this.bwsyyydpowttegatrpo
                  + " eyeHeight="
                  + var1.method_5751()
                  + " count="
                  + this.bdxymfzeuvasxegqxby.method_7947()
                  + "/"
                  + var1.method_6047().method_7947()
                  + " look="
                  + this.bpbckjnjkmjpfubpxwx
                  + ","
                  + this.bqmydyyvhqqepkjvrfx
            );
         }

         if (bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this) {
            this.bssftacceyarisstook
               .bfxqezogxjgsojjjzvw(bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji(), this.bmxbnxaybffouiotzgc, bdouxrpiozhfqfxdiem.bmwnpivzwziobrkmugp());
         }

         if (bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this && this.blyxhlvdagetwyiyete != null) {
            if (this.bzovqxpfdeampmnceco.field_6235 > 0) {
               this.bssftacceyarisstook.bobwzwehhhdsnmvhjhg();
            } else {
               this.bssftacceyarisstook
                  .btewvctgzwuxdhjclwb(this.bzovqxpfdeampmnceco.method_73189().method_1020(this.blyxhlvdagetwyiyete), this.bxxwkkcwmjdqwtopmsv);
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean biqbueerjiljymorpot() {
      if (!bbcajhubpjjjivgrnqs.bgrghgjujnnndswdext()) {
         this.bxzshxmhngwxxrqfdxj = "waiting-keybind-phase";
         return false;
      } else if (this.contextCurrent()
         && (this.bjjdgcicxqsunpbwtrq() || this.bjbpzjwnxkrmnalnxvn != null)
         && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(this.bzovqxpfdeampmnceco, this.bqvfnbleutdmpguxhqn, this.bwsyyydpowttegatrpo)
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(this.bzovqxpfdeampmnceco, this.bqvfnbleutdmpguxhqn, this.bzovqxpfdeampmnceco.field_6012)) {
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
         if (this.bjjdgcicxqsunpbwtrq()) {
            if (!this.bhjizpbtgdzhfwbudto() || var1 == null || !this.bhchzcpptyvoksmewkr(var1.yaw(), var1.pitch())) {
               this.bxzshxmhngwxxrqfdxj = "outside-silent-fov";
               return false;
            } else if (bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != this) {
               return false;
            } else {
               double var10 = bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq();
               if (var1 != null && bdfzwhievrfwaznlkmt.bprnrggxkjavxdbroxw(this.bzsbbtiuiimckiioovl(), var1.yaw(), var10)) {
                  bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr var4 = this.bssjifcbliuubueddkh(var1);
                  if (var4 == null) {
                     this.bxzshxmhngwxxrqfdxj = "waiting-ray";
                     return false;
                  } else {
                     this.bjbpzjwnxkrmnalnxvn = var4;

                     boolean var7;
                     try (bkaofnzgxkgroplfqym var5 = bkaofnzgxkgroplfqym.benumylyzzmtucdkghr(this, class_1268.field_5808)) {
                        class_3965 var6 = this.bvgzgwrclrwtmyyzdmz(var1);
                        if (var5.ready() && var6 != null && this.bzkstwxwvmfnbzwwxya(var6) && var5.ready()) {
                           return this.benumylyzzmtucdkghr(
                              var6, () -> var5.ready() && this.contextCurrent() && this.bvgzgwrclrwtmyyzdmz(var1) != null && this.bzkstwxwvmfnbzwwxya(var6)
                           );
                        }

                        this.bxzshxmhngwxxrqfdxj = "waiting-ray";
                        var7 = false;
                     }

                     return var7;
                  }
               } else {
                  this.bxzshxmhngwxxrqfdxj = "waiting-look";
                  return false;
               }
            }
         } else if (bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null) {
            class_3965 var2 = this.bvgzgwrclrwtmyyzdmz(var1);
            return var2 != null
               && this.bzkstwxwvmfnbzwwxya(var2)
               && this.benumylyzzmtucdkghr(var2, () -> this.contextCurrent() && this.bvgzgwrclrwtmyyzdmz(var1) != null && this.bzkstwxwvmfnbzwwxya(var2));
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean benumylyzzmtucdkghr(class_3965 var1, BooleanSupplier var2) {
      bobwzwehhhdsnmvhjhg var3 = bobwzwehhhdsnmvhjhg.byfsgdxrollutceygtc();
      if (var3 == null) {
         this.bxzshxmhngwxxrqfdxj = "no-fastplace";
         return false;
      } else {
         bbcajhubpjjjivgrnqs.bzujzkwqutjsgvveokp("scaffold-candidate", this.bmvzrzkeketbzabjbig());
         boolean var4 = var3.bkctflqpmnptkckehdv(var1, this.bwsyyydpowttegatrpo, var2);
         if (var4) {
            if (!this.bxlmatrogqhhngijwkl.field_1687.method_8320(this.bjbpzjwnxkrmnalnxvn.target()).method_45474()) {
               this.bbksmzqxlcupjuarqyj++;
            }

            this.bdxymfzeuvasxegqxby = this.bzovqxpfdeampmnceco.method_6047().method_7972();
            this.bxzshxmhngwxxrqfdxj = "attempted";
         } else {
            this.bxzshxmhngwxxrqfdxj = "waiting-fastplace";
         }

         return var4;
      }
   }

   private class_3965 bvgzgwrclrwtmyyzdmz(bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1) {
      if (this.bjbpzjwnxkrmnalnxvn == null
         || !this.contextCurrent()
         || !bqdnwialmgazjchfykn.benumylyzzmtucdkghr(
            var1,
            this.bssjifcbliuubueddkh,
            this.bzovqxpfdeampmnceco,
            this.bqvfnbleutdmpguxhqn,
            this.bzovqxpfdeampmnceco.method_23317(),
            this.bzovqxpfdeampmnceco.method_23318(),
            this.bzovqxpfdeampmnceco.method_23321(),
            this.bzovqxpfdeampmnceco.method_5751()
         )) {
         return null;
      } else if (!this.bqexzrgwlweqhrdllqk.bzasaihdbjxonxhsoky("Normal")
         || !(Math.abs(class_3532.method_15393(this.bzovqxpfdeampmnceco.method_36454() - var1.yaw())) > 0.01)
            && !(Math.abs(this.bzovqxpfdeampmnceco.method_36455() - var1.pitch()) > 0.01)) {
         class_243 var2 = new class_243(var1.x(), var1.y() + var1.eyeHeight(), var1.z());
         double var3 = this.bkligjpjfgtkmmgqslp();
         class_243 var5 = var2.method_1019(class_243.method_1030(var1.pitch(), var1.yaw()).method_1021(var3));
         class_3965 var6 = this.bxlmatrogqhhngijwkl
            .field_1687
            .method_17742(new class_3959(var2, var5, class_3960.field_17558, class_242.field_1348, this.bzovqxpfdeampmnceco));
         if (var6.method_17783() == class_240.field_1332
            && !var6.method_17781()
            && var6.method_17777().equals(this.bjbpzjwnxkrmnalnxvn.support())
            && var6.method_17780() == this.bjbpzjwnxkrmnalnxvn.face()
            && var6.method_17777().method_10093(var6.method_17780()).equals(this.bjbpzjwnxkrmnalnxvn.target())) {
            class_243 var7 = var6.method_17784();
            class_2338 var8 = var6.method_17777();
            class_2350 var9 = var6.method_17780();
            return bqdnwialmgazjchfykn.bkctflqpmnptkckehdv(
                  var2.field_1352,
                  var2.field_1351,
                  var2.field_1350,
                  var1.yaw(),
                  var1.pitch(),
                  var7.field_1352,
                  var7.field_1351,
                  var7.field_1350,
                  var8.method_10263(),
                  var8.method_10264(),
                  var8.method_10260(),
                  var9.method_10148(),
                  var9.method_10164(),
                  var9.method_10165(),
                  var3
               )
               ? var6
               : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr bssjifcbliuubueddkh(bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1) {
      if (this.contextCurrent()
         && bqdnwialmgazjchfykn.benumylyzzmtucdkghr(
            var1,
            this.bssjifcbliuubueddkh,
            this.bzovqxpfdeampmnceco,
            this.bqvfnbleutdmpguxhqn,
            this.bzovqxpfdeampmnceco.method_23317(),
            this.bzovqxpfdeampmnceco.method_23318(),
            this.bzovqxpfdeampmnceco.method_23321(),
            this.bzovqxpfdeampmnceco.method_5751()
         )) {
         class_243 var2 = new class_243(var1.x(), var1.y() + var1.eyeHeight(), var1.z());
         class_3965 var3 = this.bxlmatrogqhhngijwkl
            .field_1687
            .method_17742(
               new class_3959(
                  var2,
                  var2.method_1019(class_243.method_1030(var1.pitch(), var1.yaw()).method_1021(this.bkligjpjfgtkmmgqslp())),
                  class_3960.field_17558,
                  class_242.field_1348,
                  this.bzovqxpfdeampmnceco
               )
            );
         if (var3.method_17783() == class_240.field_1332 && !var3.method_17781() && this.bqvdvpmbaqjnapcphxm(var3.method_17777())) {
            class_2338 var4 = var3.method_17777().method_10093(var3.method_17780());

            for (class_2338 var8 : this.bedkwqzcntwyiqcqsjl()) {
               if (var8.equals(var4) && this.bdmvtagzavpyabgrtov(var4)) {
                  return new bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr(var4.method_10062(), var3.method_17777().method_10062(), var3.method_17780());
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private boolean bzkstwxwvmfnbzwwxya(class_3965 var1) {
      if (this.bqvdvpmbaqjnapcphxm(this.bjbpzjwnxkrmnalnxvn.support())
         && this.bxlmatrogqhhngijwkl.field_1687.method_8320(this.bjbpzjwnxkrmnalnxvn.target()).method_45474()
         && this.bxlmatrogqhhngijwkl.field_1687.method_8316(this.bjbpzjwnxkrmnalnxvn.target()).method_15769()
         && this.bxlmatrogqhhngijwkl.field_1687.method_8621().method_11952(this.bjbpzjwnxkrmnalnxvn.target())) {
         if (this.bzovqxpfdeampmnceco.method_6047().method_7909() instanceof class_1747 var2 && var2.getClass() == class_1747.class) {
            class_1750 var5 = var2.method_16356(new class_1750(this.bzovqxpfdeampmnceco, class_1268.field_5808, this.bzovqxpfdeampmnceco.method_6047(), var1));
            if (var5 != null && var5.method_7716() && var5.method_8037().equals(this.bjbpzjwnxkrmnalnxvn.target())) {
               class_2680 var4 = var2.method_7711().method_9605(var5);
               return var4 != null
                  && var4.method_26227().method_15769()
                  && var4.method_26234(this.bxlmatrogqhhngijwkl.field_1687, this.bjbpzjwnxkrmnalnxvn.target())
                  && var4.method_26184(this.bxlmatrogqhhngijwkl.field_1687, this.bjbpzjwnxkrmnalnxvn.target())
                  && this.bxlmatrogqhhngijwkl.field_1687.method_8628(var4, this.bjbpzjwnxkrmnalnxvn.target(), class_3726.method_16194());
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr bkctflqpmnptkckehdv(class_2338[] var1) {
      class_243 var2 = this.bzovqxpfdeampmnceco.method_33571();
      class_3965 var3 = this.bxlmatrogqhhngijwkl
         .field_1687
         .method_17742(
            new class_3959(
               var2,
               var2.method_1019(this.bzovqxpfdeampmnceco.method_5828(1.0F).method_1021(this.bkligjpjfgtkmmgqslp())),
               class_3960.field_17558,
               class_242.field_1348,
               this.bzovqxpfdeampmnceco
            )
         );
      if (var3.method_17783() == class_240.field_1332 && !var3.method_17781() && this.bqvdvpmbaqjnapcphxm(var3.method_17777())) {
         class_2338 var4 = var3.method_17777().method_10093(var3.method_17780());

         for (class_2338 var8 : var1) {
            if (var8.equals(var4) && this.bdmvtagzavpyabgrtov(var8)) {
               return new bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr(var8, var3.method_17777().method_10062(), var3.method_17780());
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(class_2338[] var1) {
      for (class_2338 var5 : var1) {
         if (this.bdmvtagzavpyabgrtov(var5)) {
            for (class_2350 var9 : class_2350.values()) {
               if (var9 != class_2350.field_11036) {
                  class_2338 var10 = var5.method_10093(var9);
                  if (this.bqvdvpmbaqjnapcphxm(var10)) {
                     bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr var11 = new bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr(var5, var10, var9.method_10153());
                     bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var12 = this.bkctflqpmnptkckehdv(var11, var1);
                     if (var12 != null) {
                        return new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw(var11, var12.rotation(), var12.intent());
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private class_2338[] bedkwqzcntwyiqcqsjl() {
      bqdnwialmgazjchfykn.bkctflqpmnptkckehdv var1 = bqdnwialmgazjchfykn.bdmvtagzavpyabgrtov(
         this.bzovqxpfdeampmnceco.method_23317(), this.bzovqxpfdeampmnceco.method_5829().field_1322, this.bzovqxpfdeampmnceco.method_23321()
      );
      class_243 var2 = bnugayxdmraxexqdpoh.bkctflqpmnptkckehdv(this.bqvfnbleutdmpguxhqn(false, false), (float)this.bzsbbtiuiimckiioovl()).method_1021(0.35);
      int var3 = (int)Math.floor(this.bwomknymjnkuacxyfhw.field_1352);
      int var4 = (int)Math.floor(this.bwomknymjnkuacxyfhw.field_1350);
      int var5 = (int)Math.floor(this.bwomknymjnkuacxyfhw.field_1352 + var2.field_1352);
      int var6 = (int)Math.floor(this.bwomknymjnkuacxyfhw.field_1350 + var2.field_1350);
      int var7 = this.bjjdgcicxqsunpbwtrq() ? this.bbmryqpphjuqxotjhjy : var1.y();
      LinkedHashSet var8 = new LinkedHashSet();
      var8.add(new class_2338(var1.x(), var7, var1.z()));
      var8.add(new class_2338(var3, var7, var4));
      var8.add(new class_2338(var5, var7, var6));
      var8.add(new class_2338(var3, var7, var1.z()));
      var8.add(new class_2338(var1.x(), var7, var4));

      for (class_2350 var10 : class_2353.field_11062) {
         var8.add(new class_2338(var3, var7, var4).method_10093(var10));
         var8.add(new class_2338(var1.x(), var7, var1.z()).method_10093(var10));
      }

      class_238 var14 = this.bzovqxpfdeampmnceco.method_5829();
      bkctflqpmnptkckehdv(var8, var7, var14.field_1323, var14.field_1320, var14.field_1321, var14.field_1324);
      double var15 = this.bwomknymjnkuacxyfhw.field_1352 - this.bzovqxpfdeampmnceco.method_23317();
      double var12 = this.bwomknymjnkuacxyfhw.field_1350 - this.bzovqxpfdeampmnceco.method_23321();
      bkctflqpmnptkckehdv(var8, var7, var14.field_1323 + var15, var14.field_1320 + var15, var14.field_1321 + var12, var14.field_1324 + var12);
      return (class_2338[])var8.toArray(class_2338[]::new);
   }

   private static void bkctflqpmnptkckehdv(Set<class_2338> var0, int var1, double var2, double var4, double var6, double var8) {
      int var10 = (int)Math.floor(var2 + 1.0E-7);
      int var11 = (int)Math.floor(var4 - 1.0E-7);
      int var12 = (int)Math.floor(var6 + 1.0E-7);
      int var13 = (int)Math.floor(var8 - 1.0E-7);

      for (int var14 = var10; var14 <= var11 && var14 <= var10 + 2; var14++) {
         for (int var15 = var12; var15 <= var13 && var15 <= var12 + 2; var15++) {
            var0.add(new class_2338(var14, var1, var15));
         }
      }
   }

   private boolean bdmvtagzavpyabgrtov(class_2338 var1) {
      return !this.bxlmatrogqhhngijwkl.field_1687.method_31606(var1)
         && this.bxlmatrogqhhngijwkl.field_1687.method_22340(var1)
         && this.bxlmatrogqhhngijwkl.field_1687.method_8621().method_11952(var1)
         && this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1).method_45474()
         && this.bxlmatrogqhhngijwkl.field_1687.method_8316(var1).method_15769();
   }

   private boolean bqvdvpmbaqjnapcphxm(class_2338 var1) {
      if (!this.bxlmatrogqhhngijwkl.field_1687.method_22340(var1)) {
         return false;
      } else {
         class_2680 var2 = this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1);
         return var2.method_26227().method_15769()
            && !var2.method_45474()
            && var2.method_26234(this.bxlmatrogqhhngijwkl.field_1687, var1)
            && var2.method_26196(this.bxlmatrogqhhngijwkl.field_1687, var1) == null
            && !var2.method_26164(class_3481.field_15495)
            && !var2.method_26164(class_3481.field_15487)
            && !var2.method_26164(class_3481.field_25147)
            && !var2.method_26164(class_3481.field_15493)
            && !var2.method_26164(class_3481.field_16443)
            && !var2.method_26164(class_3481.field_26984)
            && !var2.method_26164(class_3481.field_26985)
            && !var2.method_27852(class_2246.field_10363)
            && !var2.method_27852(class_2246.field_10450)
            && !var2.method_27852(class_2246.field_10377)
            && !var2.method_27852(class_2246.field_10179)
            && !var2.method_27852(class_2246.field_10429)
            && !var2.method_27852(class_2246.field_17563)
            && !var2.method_27852(class_2246.field_23152)
            && !var2.method_27852(class_2246.field_10183)
            && !var2.method_27852(class_2246.field_16332)
            && !var2.method_27852(class_2246.field_10223);
      }
   }

   private boolean bjbfxqfpqdkyiqjrarv() {
      class_1799 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
      return !var1.method_7960()
         && var1.method_7909() instanceof class_1747 var2
         && var2.getClass() == class_1747.class
         && !(var2.method_7711() instanceof class_2346)
         && var2.method_7711().method_9564().method_26234(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.method_24515());
   }

   private boolean bciidizgdnlafjikpmg() {
      return this.blnkycjhotsdbmeggss()
         && bobwzwehhhdsnmvhjhg.byfsgdxrollutceygtc() != null
         && bobwzwehhhdsnmvhjhg.byfsgdxrollutceygtc().bchdnmirsukhmedafnc()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && this.byxqmqlwpubeyormldj()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_31549().field_7479
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5765()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5799()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5681()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6128()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6101()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && !this.bxlmatrogqhhngijwkl.field_1761.method_2923()
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434();
   }

   private boolean contextCurrent() {
      return this.bciidizgdnlafjikpmg()
         && this.bzovqxpfdeampmnceco == this.bxlmatrogqhhngijwkl.field_1724
         && this.bqvfnbleutdmpguxhqn == this.bxlmatrogqhhngijwkl.field_1687
         && this.bssjifcbliuubueddkh == this.bxlmatrogqhhngijwkl.method_1562().method_48296()
         && this.bzovqxpfdeampmnceco.field_6012 >= this.bwsyyydpowttegatrpo
         && this.bzovqxpfdeampmnceco.field_6012 - this.bwsyyydpowttegatrpo <= 1
         && this.bbmhjtpwzmcvrguvfwy == this.bzovqxpfdeampmnceco.method_31548().method_67532()
         && bqwdeoxubxaiktiqyrn.brtrqdjaojhkiehriqq(this.bdxymfzeuvasxegqxby, this.bzovqxpfdeampmnceco.method_6047())
         && this.bjbfxqfpqdkyiqjrarv();
   }

   private boolean bfvanjsvonseusmlhkc() {
      return this.bxlmatrogqhhngijwkl.field_1724.method_18798().method_37268() > 1.0E-5
         || this.bxlmatrogqhhngijwkl.field_1690.field_1894.method_1434()
         || this.bxlmatrogqhhngijwkl.field_1690.field_1881.method_1434()
         || this.bxlmatrogqhhngijwkl.field_1690.field_1913.method_1434()
         || this.bxlmatrogqhhngijwkl.field_1690.field_1849.method_1434();
   }

   private double bkligjpjfgtkmmgqslp() {
      return Math.max(0.0, Math.min(4.0, this.bzovqxpfdeampmnceco.method_55754() - 0.5));
   }

   private boolean bjjdgcicxqsunpbwtrq() {
      return !this.bqexzrgwlweqhrdllqk.bzasaihdbjxonxhsoky("Normal");
   }

   private boolean bhchzcpptyvoksmewkr(float var1, float var2) {
      beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var3 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
      return var3 != null && bscesnbzsvqjaftmpal.bhchzcpptyvoksmewkr(var3.yaw(), var3.pitch(), var1, var2, this.bxafjkpgftdwomjocim.bhjfvyxsgudcgswdbor());
   }

   private boolean bhjizpbtgdzhfwbudto() {
      return this.bhchzcpptyvoksmewkr(this.bjowlqkgxhwmrmwkkuv, this.bqicpcwmyxltdyluuvw);
   }

   private boolean byxqmqlwpubeyormldj() {
      return this.bxlmatrogqhhngijwkl.field_1724.method_24828()
         || this.bjjdgcicxqsunpbwtrq()
            && this.bthmeqdlqalnwqbrdlm
            && this.bzovqxpfdeampmnceco == this.bxlmatrogqhhngijwkl.field_1724
            && this.bqvfnbleutdmpguxhqn == this.bxlmatrogqhhngijwkl.field_1687
            && this.bbmryqpphjuqxotjhjy != Integer.MIN_VALUE
            && this.bxlmatrogqhhngijwkl.field_1724.method_23318() >= this.bbmryqpphjuqxotjhjy + 1 - 1.0E-4
            && this.bxlmatrogqhhngijwkl.field_1724.method_23318() <= this.bbmryqpphjuqxotjhjy + 2.6
            && this.bxlmatrogqhhngijwkl.field_1724.method_18798().field_1351 > -0.6;
   }

   private class_10185 bqvfnbleutdmpguxhqn(boolean var1, boolean var2) {
      return new class_10185(
         this.bxlmatrogqhhngijwkl.field_1690.field_1894.method_1434(),
         this.bxlmatrogqhhngijwkl.field_1690.field_1881.method_1434(),
         this.bxlmatrogqhhngijwkl.field_1690.field_1913.method_1434(),
         this.bxlmatrogqhhngijwkl.field_1690.field_1849.method_1434(),
         this.bxlmatrogqhhngijwkl.field_1690.field_1903.method_1434() || var2,
         this.bxlmatrogqhhngijwkl.field_1690.field_1832.method_1434() || var1,
         this.bxlmatrogqhhngijwkl.field_1690.field_1867.method_1434()
      );
   }

   private class_243 bfxqezogxjgsojjjzvw(class_10185 var1, boolean var2) {
      return this.bkctflqpmnptkckehdv(var1, var2, (float)this.bzsbbtiuiimckiioovl() + this.bmxbnxaybffouiotzgc * 45.0F);
   }

   private class_243 bkctflqpmnptkckehdv(class_10185 var1, boolean var2, float var3) {
      float var4 = this.bxlmatrogqhhngijwkl.field_1687.method_8320(this.bzovqxpfdeampmnceco.method_23314()).method_26204().method_9499();
      class_10185 var5 = bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv(var1, this.bzsbbtiuiimckiioovl(), var3, bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq());
      boolean var6 = this.bvqecyxrvcfxwbtekpt()
         && (
            this.bzovqxpfdeampmnceco.method_5624()
               || bxkkmvajnhrtruecana.bkctflqpmnptkckehdv(
                  this.bqexzrgwlweqhrdllqk.bftnhtyrririhlmzfns(), this.bzovqxpfdeampmnceco.method_24828(), var5.comp_3159(), var5.comp_3160(), var1.comp_3164()
               )
         )
         && var5.comp_3159()
         && !var1.comp_3164();
      double var7 = this.bzovqxpfdeampmnceco.method_45325(class_5134.field_23719);
      var7 = bxkkmvajnhrtruecana.bkctflqpmnptkckehdv(var7, this.bzovqxpfdeampmnceco.method_5624(), var6);
      float var9 = this.bzovqxpfdeampmnceco.method_24828() ? (float)var7 * 0.21600002F / (var4 * var4 * var4) : (var6 ? 0.025999999F : 0.02F);
      float var10 = (float)this.bzovqxpfdeampmnceco.method_45325(class_5134.field_51584);
      return bnugayxdmraxexqdpoh.bkctflqpmnptkckehdv(
         this.bzovqxpfdeampmnceco.method_18798(), var5, var3, var9, this.bzovqxpfdeampmnceco.method_24828(), var2 || var1.comp_3163(), var10, var6
      );
   }

   private boolean bvqecyxrvcfxwbtekpt() {
      return !this.bzovqxpfdeampmnceco.method_5765()
         && !this.bzovqxpfdeampmnceco.method_74025()
         && (this.bzovqxpfdeampmnceco.method_7344().method_75882() || this.bzovqxpfdeampmnceco.method_31549().field_7478)
         && !this.bzovqxpfdeampmnceco.method_31549().field_7479
         && !this.bzovqxpfdeampmnceco.method_5799()
         && !this.bzovqxpfdeampmnceco.method_5771()
         && !this.bzovqxpfdeampmnceco.method_6115()
         && !this.bzovqxpfdeampmnceco.method_6128()
         && !this.bzovqxpfdeampmnceco.method_20303()
         && (!this.bzovqxpfdeampmnceco.field_5976 || this.bzovqxpfdeampmnceco.field_34927);
   }

   private double bzsbbtiuiimckiioovl() {
      float var1 = bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() ? bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji() : this.bzovqxpfdeampmnceco.method_36454();
      return Float.isFinite(var1) ? var1 : this.bzovqxpfdeampmnceco.method_36454();
   }

   private bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr var1, class_2338[] var2) {
      class_2338 var3 = var1.support();
      class_2350 var4 = var1.face();
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var5 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
      float var6 = var5 == null ? this.bzovqxpfdeampmnceco.method_36454() : var5.yaw();
      float var7 = var5 == null ? this.bzovqxpfdeampmnceco.method_36455() : var5.pitch();

      for (int var8 = -1; var8 < 8; var8++) {
         int var9 = var8 < 0 ? this.bmxbnxaybffouiotzgc : var8;
         if ((var8 < 0 || var9 != this.bmxbnxaybffouiotzgc) && (!this.bkxchtraauylcuevzqm || var9 == 0)) {
            bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv var10 = bdfzwhievrfwaznlkmt.benumylyzzmtucdkghr(
               this.bwomknymjnkuacxyfhw.field_1352,
               this.bwomknymjnkuacxyfhw.field_1351,
               this.bwomknymjnkuacxyfhw.field_1350,
               var3.method_10263(),
               var3.method_10264(),
               var3.method_10260(),
               var4.method_10148(),
               var4.method_10164(),
               var4.method_10165(),
               this.bzsbbtiuiimckiioovl(),
               var6,
               var9,
               this.bqexzrgwlweqhrdllqk.bzasaihdbjxonxhsoky("Godbridge")
            );
            if (var10 != null && var10.offset() == var9 && this.bhchzcpptyvoksmewkr((float)var10.yaw(), (float)var10.pitch())) {
               btbapyohvwquerlxebq.bkctflqpmnptkckehdv var11 = this.bssftacceyarisstook
                  .benumylyzzmtucdkghr(
                     (float)this.bzsbbtiuiimckiioovl(), var10.offset(), var6, var7, (float)var10.pitch(), bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq()
                  );
               float var12 = bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq();

               for (float var16 : new float[]{
                  var11.yaw(), bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(var11.yaw() - var12), bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(var11.yaw() + var12)
               }) {
                  if (bdfzwhievrfwaznlkmt.bprnrggxkjavxdbroxw(this.bzsbbtiuiimckiioovl(), var16, var12)) {
                     class_243 var17 = this.bkctflqpmnptkckehdv(
                        this.bqvfnbleutdmpguxhqn(this.bailssvfuycropobomx, this.bigcauzrdjxqnootqak), this.bigcauzrdjxqnootqak, var16
                     );
                     class_4050 var18 = !this.bxlmatrogqhhngijwkl.field_1690.field_1832.method_1434() && !this.bailssvfuycropobomx
                        ? class_4050.field_18076
                        : class_4050.field_18081;
                     class_243 var19 = new class_243(
                        this.bzovqxpfdeampmnceco.method_23317() + var17.field_1352,
                        this.bzovqxpfdeampmnceco.method_23318() + var17.field_1351 + this.bzovqxpfdeampmnceco.method_18377(var18).comp_2187(),
                        this.bzovqxpfdeampmnceco.method_23321() + var17.field_1350
                     );
                     class_3965 var20 = this.bxlmatrogqhhngijwkl
                        .field_1687
                        .method_17742(
                           new class_3959(
                              var19,
                              var19.method_1019(class_243.method_1030(var11.pitch(), var16).method_1021(this.bkligjpjfgtkmmgqslp())),
                              class_3960.field_17558,
                              class_242.field_1348,
                              this.bzovqxpfdeampmnceco
                           )
                        );
                     if (var20.method_17783() == class_240.field_1332 && !var20.method_17781() && this.bqvdvpmbaqjnapcphxm(var20.method_17777())) {
                        class_2338 var21 = var20.method_17777().method_10093(var20.method_17780());

                        for (class_2338 var25 : var2) {
                           if (var25.equals(var21) && this.bdmvtagzavpyabgrtov(var21)) {
                              return new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(
                                 new bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv(var16, var10.pitch(), var10.offset()), var10
                              );
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private void bhzjqmuuyhkwsalolld(String var1) {
      if (this.bthmeqdlqalnwqbrdlm || this.bxcravakrbaxohggcja) {
         this.booxhfvitmvshtsjbfm = var1;
         this.bzvtmkjbrxoakpjszrb = this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.field_6012;
         bbcajhubpjjjivgrnqs.bzujzkwqutjsgvveokp("scaffold-claim-stop", "tick=" + this.bzvtmkjbrxoakpjszrb + " " + var1);
      }
   }

   private String bxarqzmxnynlrdcstnm() {
      if (this.bxlmatrogqhhngijwkl.field_1724 == null
         || this.bxlmatrogqhhngijwkl.field_1687 == null
         || this.bxlmatrogqhhngijwkl.field_1761 == null
         || this.bxlmatrogqhhngijwkl.method_1562() == null) {
         return "missing session";
      } else if (this.bxlmatrogqhhngijwkl.field_1755 != null || !this.bxlmatrogqhhngijwkl.method_1569() || this.bxlmatrogqhhngijwkl.method_1493()) {
         return "screen, focus or pause";
      } else if (!this.bxlmatrogqhhngijwkl.field_1724.method_5805() || this.bxlmatrogqhhngijwkl.field_1724.method_7325()) {
         return "dead or spectator";
      } else if (!this.byxqmqlwpubeyormldj()) {
         return "outside grounded bridge state";
      } else if (this.bxlmatrogqhhngijwkl.field_1724.method_31549().field_7479
         || this.bxlmatrogqhhngijwkl.field_1724.method_5765()
         || this.bxlmatrogqhhngijwkl.field_1724.method_5799()
         || this.bxlmatrogqhhngijwkl.field_1724.method_5681()
         || this.bxlmatrogqhhngijwkl.field_1724.method_6128()
         || this.bxlmatrogqhhngijwkl.field_1724.method_6101()) {
         return "unsupported movement state";
      } else {
         return !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
               && !this.bxlmatrogqhhngijwkl.field_1761.method_2923()
               && !this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434()
            ? "base guards clear; FastPlace interaction eligibility also required"
            : "native use, mining or attack";
      }
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.bxcravakrbaxohggcja = this.bthmeqdlqalnwqbrdlm = false;
      this.bjbpzjwnxkrmnalnxvn = null;
      this.bzovqxpfdeampmnceco = null;
      this.bqvfnbleutdmpguxhqn = this.bssjifcbliuubueddkh = null;
      this.bdxymfzeuvasxegqxby = class_1799.field_8037;
      this.bbmhjtpwzmcvrguvfwy = -1;
      this.bmxbnxaybffouiotzgc = -1;
      this.bxzshxmhngwxxrqfdxj = "idle";
      this.bssftacceyarisstook.bobwzwehhhdsnmvhjhg();
      this.bbmryqpphjuqxotjhjy = Integer.MIN_VALUE;
      this.bbksmzqxlcupjuarqyj = 0;
      this.bailssvfuycropobomx = this.bigcauzrdjxqnootqak = this.bkxchtraauylcuevzqm = false;
      this.bwomknymjnkuacxyfhw = this.blyxhlvdagetwyiyete = this.bxxwkkcwmjdqwtopmsv = null;
      this.blktvukdhhqwzapkzwc = null;
      bobwzwehhhdsnmvhjhg var1 = bobwzwehhhdsnmvhjhg.byfsgdxrollutceygtc();
      if (var1 != null) {
         var1.btcomddewgavktaujnq();
      }
   }

   private record benumylyzzmtucdkghr(class_2338 target, class_2338 support, class_2350 face) {
   }

   private record bfxqezogxjgsojjjzvw(
      bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr plan, bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv goal, bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv intent
   ) {
   }

   private record bkctflqpmnptkckehdv(bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv rotation, bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv intent) {
   }
}
