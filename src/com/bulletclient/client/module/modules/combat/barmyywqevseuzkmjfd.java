package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bcvjlemkkbiiycfguep;
import com.bulletclient.client.util.bcxjadupbkajitijkqc;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bebdyrgerobonvvfukt;
import com.bulletclient.client.util.bflrernqyijxuvminmv;
import com.bulletclient.client.util.bftfkmpvfddwgqekpzz;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bhlykzwhukwxffliqda;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bkhrarxwflnakigjrqi;
import com.bulletclient.client.util.bncdxfglsjbmefsblxu;
import com.bulletclient.client.util.bosdmaisuxpyedaqqvy;
import com.bulletclient.client.util.brhuhhrnfmdkbcfahft;
import com.bulletclient.client.util.brnavjyuyalholsdzul;
import com.bulletclient.client.util.bshxgnxuijttnwgyqct;
import com.bulletclient.client.util.bsnlfwozbpxcxqkwyuu;
import com.bulletclient.client.util.bsyjzzrshnzueruampu;
import com.bulletclient.client.util.btcdoltxnrjpmsytoay;
import com.bulletclient.client.util.btdchorvxtjshyevxqm;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.bvqtxjyniwszgmmjxgl;
import com.bulletclient.client.util.bvwqtmkmqruaandthwk;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import com.bulletclient.client.util.bwhuwxwhsasuqeukpdj;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import com.bulletclient.client.util.bxjhsnyjtpyjapqaewa;
import com.bulletclient.client.util.bxmfywrhvajwuvhcljx;
import com.bulletclient.client.util.bxrckdzvfxmnzjlcypm;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.BooleanSupplier;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10192;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_4050;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5134;
import net.minecraft.class_634;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_9362;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class barmyywqevseuzkmjfd extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan, bwyxqucrouvbvtureoc {
   private static barmyywqevseuzkmjfd botqlxfrlbbnzvefcsr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brsvbtckjyswyxljdqk = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Swap", true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhipfanbeqmjdmvzltq = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Double Space Swap", false
   );
   private final btcdoltxnrjpmsytoay bmhamemlnzsgtvxwgsc = new btcdoltxnrjpmsytoay();
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpmttsruzouikjziskp = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Swap Back", "armor_swap_back_v2", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bujkdfwrenkdywsprpe = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Swap Back Delay seconds", 1.0, 0.25, 5.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq beyslfqxvvvkwthazxe = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scan Range", "armor_scan_range_v2", 48.0, 6.0, 48.0, true, 1.0)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxrifyqmlmtsjorjmgs = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Switch Lead Ticks", "armor_switch_lead_v2", 10.0, 3.0, 10.0, true, 1.0)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw baeoghecprgjbneuvyd = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Target Marker", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvhfpbexaazoswqnvon = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Light Silent Aim", false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq biludoigsjffyqemkua = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Aim Cone degrees", 12.0, 2.0, 25.0, false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btepknchpbeytybygdg = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Silent Step degrees", 3.0, 1.0, 6.0, false
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwlnkrwlkguvkysoxue = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Post-Swap Aimbot", false
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxbdvieequmfdykcxnx = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Early Approach Aim", false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxhpiayosbraqqjxldr = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Post-Swap Aim Strength", 2.0, 1.0, 3.0, false, 0.1
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdhthwqupmhulquexpi = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Post-Swap Aim Range", 6.0, 3.0, 12.0, false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq briqbvvfayxgrhhvjon = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Post-Swap FOV", 90.0, 10.0, 180.0, false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmsqfntmurtwjggbedd = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Post-Swap Aim Window ticks", 12.0, 2.0, 20.0, true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bimdclufrsmtfdxznmv = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Post-Swap Acquire deg/s", 900.0, 20.0, 1800.0, false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq buatdszknszvpwcqgei = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Post-Swap Track deg/s", 540.0, 20.0, 1800.0, false
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw brkotujjbvgiycdvver = new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
      "Post-Swap Response", "Exponential", "Exponential", "Linear"
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bphmmalycteetgxrtkn = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Post-Swap Response ms", 75.0, 0.0, 500.0, true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bayjjqcaktckhxonvqg = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Post-Swap Accel deg/s2", 18000.0, 0.0, 36000.0, false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq befahvctqfvunqoiiqy = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Post-Swap Yield Mouse", 1.2, 0.0, 10.0, false
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjnmhyeebbuilcgexup = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Smart Weapons", false
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpdmarwefhmvkszqumr = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Auto Reports", true
   );
   private final bshxgnxuijttnwgyqct behnxwqwkpcbruvlbwe = new bshxgnxuijttnwgyqct();
   private final bwggljqxrjtwdzgzmrt binfiakffktvtehiigb = new bwggljqxrjtwdzgzmrt();
   private final bncdxfglsjbmefsblxu brzcztchispnsmuvoqy = new bncdxfglsjbmefsblxu();
   private final bxjhsnyjtpyjapqaewa bzrgjbuflefhawbhpbo = new bxjhsnyjtpyjapqaewa();
   private boolean bwzecmljqjdfnrcvoqe;
   private boolean brekeriokywmzermwhk;
   private boolean brdqckocfdwwcmyszmu;
   private int bkcmxiwjkadnfvfgldd = Integer.MIN_VALUE;
   private float bbgyjurqqgbxlxvoojr;
   private float bmiqpyobdksluxidbln;
   private final bxmfywrhvajwuvhcljx bkdugaxewkiogvvvbsz = new bxmfywrhvajwuvhcljx();
   private final bebdyrgerobonvvfukt bhoiqozaggwveqftkjy = new bebdyrgerobonvvfukt();
   private final bvwqtmkmqruaandthwk bcqywuzmenyznjjxyiu = new bvwqtmkmqruaandthwk();
   private long beuqaqueupjtqyqplpu;
   private final bcxjadupbkajitijkqc bodictalecfnqokgywy = new bcxjadupbkajitijkqc();
   private class_1799 bqcwxljzpogeuoksewz = class_1799.field_8037;
   private class_1799 bctakwuypokyraeffrf = class_1799.field_8037;
   private barmyywqevseuzkmjfd.bfxqezogxjgsojjjzvw bsimfogichjilmzebpj;
   private int blfcawwgtidgmjwyenk;
   private boolean bkmphrgfrwafqgoxtzp;
   private Map<UUID, barmyywqevseuzkmjfd.bfxqezogxjgsojjjzvw> bcjowjuvrupoexaqfuy = new HashMap();
   private Map<UUID, barmyywqevseuzkmjfd.bfxqezogxjgsojjjzvw> bqfdsmprmqgcgbtqbnr = new HashMap();
   private Object bhlirdpwiycwfdxdtar;
   private class_746 bqiqwgcwfiqfcqiznbm;
   private Object bssjifcbliuubueddkh;
   private boolean bodabpczduvejphnxlz;
   private boolean boionfdodfyjnvjyaid;
   private boolean restorePending;
   private barmyywqevseuzkmjfd.bfxqezogxjgsojjjzvw bxyomvyejkungkrgnks;
   private int bkjmjamacjgudbugjjn = Integer.MIN_VALUE;
   private barmyywqevseuzkmjfd.bfxqezogxjgsojjjzvw blsimtfwasjhorrfvtq;
   private int bczknovkvnazmiycigh;
   private long bxfvsutojykcbbsytkx;
   private boolean bscjxglzhldnogbwkci;
   private float bpbckjnjkmjpfubpxwx;
   private float bqmydyyvhqqepkjvrfx;
   private bflrernqyijxuvminmv.bkctflqpmnptkckehdv bieehyvhfwpdtkebymn;
   private boolean beppmhnazakghhpwses;

   public barmyywqevseuzkmjfd() {
      super(
         "DiveSwap",
         "Swap elytra to a chestplate before predicted contact with a target below",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MACE,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      this.bujkdfwrenkdywsprpe.benumylyzzmtucdkghr(this.bpmttsruzouikjziskp::bmwcsftxhkayxvxszyk);
      botqlxfrlbbnzvefcsr = this;
   }

   public static barmyywqevseuzkmjfd btymdqxjkevqtrjoquf() {
      return botqlxfrlbbnzvefcsr;
   }

   public boolean bajxpencdtmlmbbkhge() {
      return this.bpdmarwefhmvkszqumr.bmwcsftxhkayxvxszyk();
   }

   public String bpqukrznsehyzebyjft() {
      return "enabled="
         + this.blnkycjhotsdbmeggss()
         + " pendingEquip="
         + this.bkdugaxewkiogvvvbsz.active()
         + " admittedUse="
         + this.bkdugaxewkiogvvvbsz.admitted()
         + " boundaryReady="
         + this.bkdugaxewkiogvvvbsz.ready()
         + " manualSwap="
         + this.bmhamemlnzsgtvxwgsc.bzjhmpdrombonyfvtob()
         + " jumpHeld="
         + this.bxlmatrogqhhngijwkl.field_1690.field_1903.method_1434()
         + " chest="
         + (this.bqiqwgcwfiqfcqiznbm == null ? "none" : this.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174).method_7909())
         + " attemptedGlide="
         + this.boionfdodfyjnvjyaid
         + " target="
         + (this.bxyomvyejkungkrgnks == null ? "none" : this.bxyomvyejkungkrgnks.id)
         + " assistTarget="
         + (this.blsimtfwasjhorrfvtq == null ? "none" : this.blsimtfwasjhorrfvtq.id)
         + " postAim="
         + (
            this.brzcztchispnsmuvoqy.bvqtxjyniwszgmmjxgl(this.bqiqwgcwfiqfcqiznbm == null ? -1 : this.bqiqwgcwfiqfcqiznbm.field_6012)
               ? "active"
               : (this.brzcztchispnsmuvoqy.bbwfveiccignqpgaccn() ? "pending" : "idle")
         )
         + " postAimAdmitted="
         + this.brzcztchispnsmuvoqy.bunktqpiyotxtwkcrbj()
         + " postAimRange="
         + this.bdhthwqupmhulquexpi.bhjfvyxsgudcgswdbor();
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bmhamemlnzsgtvxwgsc.bupjcdexpmkvgzzrtxp();
      if (!this.bkdugaxewkiogvvvbsz.active() && !this.restorePending && !this.bixeolodvqgwfcsiywa()) {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bmhamemlnzsgtvxwgsc.bupjcdexpmkvgzzrtxp();
      if (!this.bixeolodvqgwfcsiywa()) {
         this.bfjtlhlnwbwiulitsrk();
      }

      this.bcjowjuvrupoexaqfuy.clear();
      this.bqfdsmprmqgcgbtqbnr.clear();
      this.bxyomvyejkungkrgnks = null;
      this.bxeoqrzhizjkdhdcazt();
      this.bhfkwyxvlaneicwvarz();
      if (!this.bkdugaxewkiogvvvbsz.active() && this.bumetjxytbbjfwhwhyp() && !this.bixeolodvqgwfcsiywa()) {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.bmhamemlnzsgtvxwgsc.bupjcdexpmkvgzzrtxp();
      this.behnxwqwkpcbruvlbwe.bupjcdexpmkvgzzrtxp();
      this.restorePending = false;
      this.bcjowjuvrupoexaqfuy.clear();
      this.bqfdsmprmqgcgbtqbnr.clear();
      this.bhlirdpwiycwfdxdtar = null;
      this.bqiqwgcwfiqfcqiznbm = null;
      this.bssjifcbliuubueddkh = null;
      this.bodabpczduvejphnxlz = false;
      this.boionfdodfyjnvjyaid = false;
      this.bxyomvyejkungkrgnks = null;
      this.bkjmjamacjgudbugjjn = Integer.MIN_VALUE;
      this.bxeoqrzhizjkdhdcazt();
      this.bieehyvhfwpdtkebymn = null;
      this.bkdugaxewkiogvvvbsz.bupjcdexpmkvgzzrtxp();
      this.bhoiqozaggwveqftkjy.bupjcdexpmkvgzzrtxp();
      this.bfjtlhlnwbwiulitsrk();
      this.bkmphrgfrwafqgoxtzp = false;
      this.bhfkwyxvlaneicwvarz();
   }

   private boolean bdtsnufgzuzaqvxivlt() {
      class_2535 var1 = this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
      if (this.bqiqwgcwfiqfcqiznbm != this.bxlmatrogqhhngijwkl.field_1724
         || this.bhlirdpwiycwfdxdtar != this.bxlmatrogqhhngijwkl.field_1687
         || this.bssjifcbliuubueddkh != var1) {
         this.bobwzwehhhdsnmvhjhg();
         this.bqiqwgcwfiqfcqiznbm = this.bxlmatrogqhhngijwkl.field_1724;
         this.bhlirdpwiycwfdxdtar = this.bxlmatrogqhhngijwkl.field_1687;
         this.bssjifcbliuubueddkh = var1;
      }

      return this.bqiqwgcwfiqfcqiznbm != null && this.bhlirdpwiycwfdxdtar != null && this.bssjifcbliuubueddkh != null;
   }

   public static void bzabxccfmtvhlygaguo(int var0) {
      barmyywqevseuzkmjfd var1 = botqlxfrlbbnzvefcsr;
      if (var1 != null) {
         if (var1.blnkycjhotsdbmeggss()
            && var1.bhipfanbeqmjdmvzltq.bmwcsftxhkayxvxszyk()
            && var1.bqiqwgcwfiqfcqiznbm == var1.bxlmatrogqhhngijwkl.field_1724
            && var1.bhlirdpwiycwfdxdtar == var1.bxlmatrogqhhngijwkl.field_1687
            && var1.bhfgilbabsdjgdizhdg()
            && var1.bimwnqffbqxfyzpzxts()) {
            if (var0 == 1) {
               boolean var2 = var1.bmhamemlnzsgtvxwgsc.bsfixfdysipspgxlaye();
               var1.bmhamemlnzsgtvxwgsc.bidiszzbbfpxgtknvea(System.nanoTime());
               if (!var2 && var1.bmhamemlnzsgtvxwgsc.bsfixfdysipspgxlaye()) {
                  bbcajhubpjjjivgrnqs.bzujzkwqutjsgvveokp(
                     "double-space-request",
                     "phase="
                        + var1.bmhamemlnzsgtvxwgsc.bzjhmpdrombonyfvtob()
                        + " tick="
                        + var1.bqiqwgcwfiqfcqiznbm.field_6012
                        + " gliding="
                        + var1.bqiqwgcwfiqfcqiznbm.method_6128()
                        + " chest="
                        + var1.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174).method_7909()
                  );
               }
            } else if (var0 == 0) {
               var1.bmhamemlnzsgtvxwgsc.bekojfbgwtaepmklxhk();
               if (var1.bmhamemlnzsgtvxwgsc.bsfixfdysipspgxlaye()) {
                  bbcajhubpjjjivgrnqs.bzujzkwqutjsgvveokp(
                     "double-space-release", "phase=" + var1.bmhamemlnzsgtvxwgsc.bzjhmpdrombonyfvtob() + " tick=" + var1.bqiqwgcwfiqfcqiznbm.field_6012
                  );
               }
            }
         } else {
            var1.bmhamemlnzsgtvxwgsc.bupjcdexpmkvgzzrtxp();
         }
      }
   }

   private boolean bimwnqffbqxfyzpzxts() {
      return this.bqiqwgcwfiqfcqiznbm != null
         && this.bhlirdpwiycwfdxdtar != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bqiqwgcwfiqfcqiznbm.method_5805()
         && !this.bqiqwgcwfiqfcqiznbm.method_7325()
         && !this.bqiqwgcwfiqfcqiznbm.method_24828()
         && !this.bqiqwgcwfiqfcqiznbm.method_5799()
         && !this.bqiqwgcwfiqfcqiznbm.method_5771()
         && !this.bqiqwgcwfiqfcqiznbm.method_6101()
         && !this.bqiqwgcwfiqfcqiznbm.method_5765();
   }

   private void bbhxyeryfuvmfuffsml() {
      if (this.bmhamemlnzsgtvxwgsc.bdlydnnwswcginrljsp(this.bxlmatrogqhhngijwkl.field_1690.field_1903.method_1434())
         && !this.bkdugaxewkiogvvvbsz.active()
         && !this.restorePending
         && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && this.bqiqwgcwfiqfcqiznbm.field_7512 == this.bqiqwgcwfiqfcqiznbm.field_7498
         && !this.bqiqwgcwfiqfcqiznbm.method_6115()
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
         && !this.bwrflhubujxehvgzcxq()
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(this.bqiqwgcwfiqfcqiznbm, this.bhlirdpwiycwfdxdtar, this.bqiqwgcwfiqfcqiznbm.field_6012)
         && !this.binfiakffktvtehiigb.bzkstwxwvmfnbzwwxya(this.bqiqwgcwfiqfcqiznbm, this.bhlirdpwiycwfdxdtar, this.bqiqwgcwfiqfcqiznbm.field_6012)
         && bbcajhubpjjjivgrnqs.bvfoznfswbaccclwzyt()) {
         class_1799 var1 = this.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174);
         boolean var2 = bdmvtagzavpyabgrtov(var1);
         if ((var1.method_31574(class_1802.field_8833) || var2)
            && (this.bkctflqpmnptkckehdv(this.bqiqwgcwfiqfcqiznbm.method_6079(), var2, true) || this.bsxubcxqdnuuobulofm(var2, true) >= 0)) {
            this.bmhamemlnzsgtvxwgsc.bsayrydysfjdwsgopvj();
            this.bfxqezogxjgsojjjzvw(var2, false, true);
         } else {
            this.bmhamemlnzsgtvxwgsc.bsayrydysfjdwsgopvj();
         }
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bdtsnufgzuzaqvxivlt()) {
         long var1 = System.nanoTime();
         if (this.bkjmjamacjgudbugjjn != this.bqiqwgcwfiqfcqiznbm.field_6012) {
            this.bclvscjiupdqljjgubw(var1);
         }

         boolean var3 = this.bqiqwgcwfiqfcqiznbm.method_6128();
         if (!this.bodabpczduvejphnxlz && var3) {
            this.bxeoqrzhizjkdhdcazt();
         }

         if (!this.bodabpczduvejphnxlz && var3 || this.bqiqwgcwfiqfcqiznbm.method_24828()) {
            this.boionfdodfyjnvjyaid = false;
         }

         this.bodabpczduvejphnxlz = var3;
         if (!this.bhipfanbeqmjdmvzltq.bmwcsftxhkayxvxszyk() || !this.bimwnqffbqxfyzpzxts()) {
            this.bmhamemlnzsgtvxwgsc.bupjcdexpmkvgzzrtxp();
         }

         if (this.bmhamemlnzsgtvxwgsc.bsfixfdysipspgxlaye()) {
            this.bbhxyeryfuvmfuffsml();
         }

         if (!this.bmhamemlnzsgtvxwgsc.bpcvvsejkphmhqtohzz()) {
            if (!this.botfyukitwjxupepajb(var1)) {
               this.bxyomvyejkungkrgnks = this.bziigdqomabhegwdmdh(var1);
               if (this.brsvbtckjyswyxljdqk.bmwcsftxhkayxvxszyk()
                  && var3
                  && !this.boionfdodfyjnvjyaid
                  && !this.bkdugaxewkiogvvvbsz.active()
                  && !this.restorePending
                  && this.bxyomvyejkungkrgnks != null
                  && this.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)
                  && this.bxlmatrogqhhngijwkl.field_1761 != null
                  && this.bxlmatrogqhhngijwkl.field_1755 == null
                  && !this.bxlmatrogqhhngijwkl.method_1493()
                  && this.bxlmatrogqhhngijwkl.method_1569()
                  && this.bqiqwgcwfiqfcqiznbm.method_5805()
                  && !this.bqiqwgcwfiqfcqiznbm.method_7325()
                  && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
                  && this.bqiqwgcwfiqfcqiznbm.field_7512 == this.bqiqwgcwfiqfcqiznbm.field_7498
                  && !this.bqiqwgcwfiqfcqiznbm.method_6115()
                  && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
                  && !this.bwrflhubujxehvgzcxq()
                  && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(this.bqiqwgcwfiqfcqiznbm, this.bhlirdpwiycwfdxdtar, this.bqiqwgcwfiqfcqiznbm.field_6012)
                  && !this.binfiakffktvtehiigb.bzkstwxwvmfnbzwwxya(this.bqiqwgcwfiqfcqiznbm, this.bhlirdpwiycwfdxdtar, this.bqiqwgcwfiqfcqiznbm.field_6012)
                  && bbcajhubpjjjivgrnqs.bvfoznfswbaccclwzyt()) {
                  if (this.bebkbgiicfwcoxzhjvh(this.bxyomvyejkungkrgnks.entity)) {
                     this.bvvjsfohvxmiundfxqx(false, true);
                  }
               }
            }
         }
      }
   }

   private boolean bebkbgiicfwcoxzhjvh(class_1297 var1) {
      if (bvdpwmeksstpuskuqac(this.bqiqwgcwfiqfcqiznbm.method_6047())) {
         return true;
      } else {
         brtrqdjaojhkiehriqq var2 = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         return var2 != null && var2.bdmvtagzavpyabgrtov(var1);
      }
   }

   private void bclvscjiupdqljjgubw(long var1) {
      this.bqfdsmprmqgcgbtqbnr.clear();
      double var3 = this.beyslfqxvvvkwthazxe.bhjfvyxsgudcgswdbor() * this.beyslfqxvvvkwthazxe.bhjfvyxsgudcgswdbor();

      for (class_1657 var6 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
         if (this.btktsyzjpevueiiqpxe(var6)) {
            class_238 var7 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var6);
            if (!(var7.method_1005().method_1025(this.bqiqwgcwfiqfcqiznbm.method_73189()) > var3)) {
               bosdmaisuxpyedaqqvy.bfxqezogxjgsojjjzvw var8 = brnavjyuyalholsdzul.benumylyzzmtucdkghr(var6, var1);
               this.bqfdsmprmqgcgbtqbnr
                  .put(var6.method_5667(), new barmyywqevseuzkmjfd.bfxqezogxjgsojjjzvw(var6.method_5628(), var6.method_5667(), var7, var8, var6));
            }
         }
      }

      Map var9 = this.bcjowjuvrupoexaqfuy;
      this.bcjowjuvrupoexaqfuy = this.bqfdsmprmqgcgbtqbnr;
      this.bqfdsmprmqgcgbtqbnr = var9;
      this.bqfdsmprmqgcgbtqbnr.clear();
      this.bkjmjamacjgudbugjjn = this.bqiqwgcwfiqfcqiznbm.field_6012;
   }

   public boolean bkqwgsrictoqtiazwbn(class_1297 var1) {
      com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var2 = com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
      if (var2 == null || !var2.blnkycjhotsdbmeggss() || !(this.bdtsnufgzuzaqvxivlt() && var1 instanceof class_1657 var3) || !this.btktsyzjpevueiiqpxe(var3)) {
         return false;
      } else if (this.bhipfanbeqmjdmvzltq.bmwcsftxhkayxvxszyk() && this.bmhamemlnzsgtvxwgsc.bpcvvsejkphmhqtohzz() && this.bimwnqffbqxfyzpzxts()) {
         return false;
      } else {
         boolean var4 = this.bqiqwgcwfiqfcqiznbm.method_6128();
         if (!this.bodabpczduvejphnxlz && var4 || this.bqiqwgcwfiqfcqiznbm.method_24828()) {
            this.boionfdodfyjnvjyaid = false;
         }

         this.bodabpczduvejphnxlz = var4;
         if (var4
            && !this.boionfdodfyjnvjyaid
            && !this.bkdugaxewkiogvvvbsz.active()
            && !this.restorePending
            && this.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)
            && this.bxlmatrogqhhngijwkl.field_1761 != null
            && this.bxlmatrogqhhngijwkl.field_1755 == null
            && !this.bxlmatrogqhhngijwkl.method_1493()
            && this.bxlmatrogqhhngijwkl.method_1569()
            && this.bqiqwgcwfiqfcqiznbm.method_5805()
            && !this.bqiqwgcwfiqfcqiznbm.method_7325()
            && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
            && this.bqiqwgcwfiqfcqiznbm.field_7512 == this.bqiqwgcwfiqfcqiznbm.field_7498
            && !this.bqiqwgcwfiqfcqiznbm.method_6115()
            && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
            && !this.bwrflhubujxehvgzcxq()
            && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(this.bqiqwgcwfiqfcqiznbm, this.bhlirdpwiycwfdxdtar, this.bqiqwgcwfiqfcqiznbm.field_6012)
            && !this.binfiakffktvtehiigb.bzkstwxwvmfnbzwwxya(this.bqiqwgcwfiqfcqiznbm, this.bhlirdpwiycwfdxdtar, this.bqiqwgcwfiqfcqiznbm.field_6012)
            && this.blwkjyipgfpjexpsqng()
            && bbcajhubpjjjivgrnqs.bvfoznfswbaccclwzyt()) {
            long var5 = System.nanoTime();
            bosdmaisuxpyedaqqvy.bfxqezogxjgsojjjzvw var7 = brnavjyuyalholsdzul.benumylyzzmtucdkghr(var3, var5);
            this.bxyomvyejkungkrgnks = new barmyywqevseuzkmjfd.bfxqezogxjgsojjjzvw(
               var3.method_5628(), var3.method_5667(), bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var3), var7, var3
            );
            this.bieehyvhfwpdtkebymn = this.bkctflqpmnptkckehdv(this.bxyomvyejkungkrgnks);
            if (this.bieehyvhfwpdtkebymn != null && this.bunsbqrjerpffpbsjyq(this.bieehyvhfwpdtkebymn.hitTicks())) {
               this.bkctflqpmnptkckehdv(bvwqtmkmqruaandthwk.bkctflqpmnptkckehdv.AUTO_MACE);
               return this.binfiakffktvtehiigb.bzkstwxwvmfnbzwwxya(this.bqiqwgcwfiqfcqiznbm, this.bhlirdpwiycwfdxdtar, this.bqiqwgcwfiqfcqiznbm.field_6012);
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   private boolean btktsyzjpevueiiqpxe(class_1657 var1) {
      return var1 != this.bqiqwgcwfiqfcqiznbm
         && var1.method_5805()
         && !var1.method_31481()
         && !var1.method_7325()
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1);
   }

   private boolean bbmbhxzgslsbqggygxj() {
      if (this.banfuoaaupyrxjtadpo() != null) {
         return true;
      } else {
         return this.bsimfogichjilmzebpj != null
               && this.bqiqwgcwfiqfcqiznbm.field_6012 <= this.blfcawwgtidgmjwyenk
               && this.bxlmatrogqhhngijwkl.field_1724 == this.bqiqwgcwfiqfcqiznbm
               && this.bxlmatrogqhhngijwkl.field_1687 == this.bhlirdpwiycwfdxdtar
               && this.bhfgilbabsdjgdizhdg()
            ? this.bxlmatrogqhhngijwkl.field_1687.method_8469(this.bsimfogichjilmzebpj.id) == this.bsimfogichjilmzebpj.entity
               && this.bsimfogichjilmzebpj.entity.method_5667().equals(this.bsimfogichjilmzebpj.uuid)
               && this.btktsyzjpevueiiqpxe(this.bsimfogichjilmzebpj.entity)
               && this.bqiqwgcwfiqfcqiznbm.method_6057(this.bsimfogichjilmzebpj.entity)
               && bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(this.bsimfogichjilmzebpj.entity).method_1005().method_1025(this.bqiqwgcwfiqfcqiznbm.method_73189())
                  <= this.beyslfqxvvvkwthazxe.bhjfvyxsgudcgswdbor() * this.beyslfqxvvvkwthazxe.bhjfvyxsgudcgswdbor()
            : false;
      }
   }

   private barmyywqevseuzkmjfd.bfxqezogxjgsojjjzvw bziigdqomabhegwdmdh(long var1) {
      this.bieehyvhfwpdtkebymn = null;
      if (this.bqiqwgcwfiqfcqiznbm.method_6128()
         && !this.bqiqwgcwfiqfcqiznbm.method_5799()
         && !this.bqiqwgcwfiqfcqiznbm.method_5771()
         && !this.bqiqwgcwfiqfcqiznbm.method_6059(class_1294.field_5906)
         && !this.bqiqwgcwfiqfcqiznbm.method_6059(class_1294.field_5902)) {
         barmyywqevseuzkmjfd.bfxqezogxjgsojjjzvw var3 = null;
         barmyywqevseuzkmjfd.benumylyzzmtucdkghr var4 = null;
         boolean var5 = bdmvtagzavpyabgrtov(this.bqiqwgcwfiqfcqiznbm.method_6079()) || this.bqvdvpmbaqjnapcphxm(false) >= 0;
         if (!var5) {
            return null;
         } else {
            for (barmyywqevseuzkmjfd.bfxqezogxjgsojjjzvw var7 : this.bcjowjuvrupoexaqfuy.values()) {
               if (this.bxlmatrogqhhngijwkl.field_1687.method_8469(var7.id) instanceof class_1657 var8
                  && var8 == var7.entity
                  && var8.method_5667().equals(var7.uuid)
                  && this.btktsyzjpevueiiqpxe(var8)) {
                  class_238 var12 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var8);
                  class_243 var10 = var12.method_1005();
                  if (!(
                     var10.method_1025(this.bqiqwgcwfiqfcqiznbm.method_73189())
                        > this.beyslfqxvvvkwthazxe.bhjfvyxsgudcgswdbor() * this.beyslfqxvvvkwthazxe.bhjfvyxsgudcgswdbor()
                  )) {
                     bflrernqyijxuvminmv.bkctflqpmnptkckehdv var11 = this.bkctflqpmnptkckehdv(var7);
                     if (var11 != null
                        && (
                           this.bieehyvhfwpdtkebymn == null
                              || var11.hitTicks() < this.bieehyvhfwpdtkebymn.hitTicks()
                              || var11.hitTicks() == this.bieehyvhfwpdtkebymn.hitTicks()
                                 && var10.method_1025(this.bqiqwgcwfiqfcqiznbm.method_73189())
                                    < var3.bounds.method_1005().method_1025(this.bqiqwgcwfiqfcqiznbm.method_73189())
                        )) {
                        if (var4 == null) {
                           var4 = new barmyywqevseuzkmjfd.benumylyzzmtucdkghr();
                        }

                        if (var4.bskzrjfcvtzugwlbewp(var11.hitTicks())) {
                           var3 = var7;
                           this.bieehyvhfwpdtkebymn = var11;
                        }
                     }
                  }
               }
            }

            return var3;
         }
      } else {
         return null;
      }
   }

   private bflrernqyijxuvminmv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(barmyywqevseuzkmjfd.bfxqezogxjgsojjjzvw var1) {
      if (this.bqiqwgcwfiqfcqiznbm.method_6128()
         && this.bqiqwgcwfiqfcqiznbm.method_6057(var1.entity)
         && !this.bqiqwgcwfiqfcqiznbm.method_5799()
         && !this.bqiqwgcwfiqfcqiznbm.method_5771()
         && !this.bqiqwgcwfiqfcqiznbm.method_6059(class_1294.field_5906)
         && !this.bqiqwgcwfiqfcqiznbm.method_6059(class_1294.field_5902)) {
         class_238 var2 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var1.entity);
         class_243 var3 = this.bqiqwgcwfiqfcqiznbm.method_73189().method_1031(0.0, this.bqiqwgcwfiqfcqiznbm.method_18381(class_4050.field_18076), 0.0);
         bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr var4 = var1.motionTrusted() ? var1.receipt.velocity() : bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr.ZERO;
         bcvjlemkkbiiycfguep.bkctflqpmnptkckehdv var5 = new bcvjlemkkbiiycfguep.bkctflqpmnptkckehdv(
            bxdqzobyltkxlokvcvp(var3),
            bxdqzobyltkxlokvcvp(this.bqiqwgcwfiqfcqiznbm.method_18798()),
            this.bqiqwgcwfiqfcqiznbm.method_23318(),
            new bcvjlemkkbiiycfguep.benumylyzzmtucdkghr(var2.field_1323, var2.field_1322, var2.field_1321, var2.field_1320, var2.field_1325, var2.field_1324),
            new bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw(var4.x(), var4.y(), var4.z()),
            var1.ageNanos(),
            this.bxrifyqmlmtsjorjmgs.bhjfvyxsgudcgswdbor()
         );
         bvqtxjyniwszgmmjxgl.bkctflqpmnptkckehdv var6 = new bvqtxjyniwszgmmjxgl.bkctflqpmnptkckehdv(() -> {
            brtrqdjaojhkiehriqq var1x = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
            return var1x != null && var1x.bdmvtagzavpyabgrtov(var1.entity);
         });
         return bflrernqyijxuvminmv.bkctflqpmnptkckehdv(
            var5,
            var3x -> this.bkctflqpmnptkckehdv(var1.entity, var3x, var6),
            this.bqiqwgcwfiqfcqiznbm.method_56989(),
            var1.motionTrusted(),
            this.bhoiqozaggwveqftkjy.bnhnzwzvxpbkdluttmr()
         );
      } else {
         return null;
      }
   }

   private double bkctflqpmnptkckehdv(class_1657 var1, double var2) {
      return this.bkctflqpmnptkckehdv(var1, var2, () -> {
         brtrqdjaojhkiehriqq var1x = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         return var1x != null && var1x.bdmvtagzavpyabgrtov(var1);
      });
   }

   private double bkctflqpmnptkckehdv(class_1657 var1, double var2, BooleanSupplier var4) {
      if (Double.isFinite(var2) && !(var2 < 0.0)) {
         class_1799 var5 = this.bqiqwgcwfiqfcqiznbm.method_6047();
         brtrqdjaojhkiehriqq var6 = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var7 = com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
         boolean var8 = var7 != null && var7.blnkycjhotsdbmeggss();
         boolean var9 = var8 && var7.bmuldcubxcgraziidor();
         boolean var10 = var8 && (var5.method_31574(class_1802.field_49814) || var9 && var6 != null && var4.getAsBoolean());
         if (var6 != null && (!var10 || var9)) {
            double var11 = var6.benumylyzzmtucdkghr(var1, var2);
            if (Double.isFinite(var11) && var11 > 0.0) {
               return var11;
            }
         }

         if (var10) {
            if (!var5.method_31574(class_1802.field_49814) || !(var2 > Math.max(1.5, var7.bfxwwnaoabrmcjrawdw()))) {
               return Double.NaN;
            }
         } else if (!bvdpwmeksstpuskuqac(var5)) {
            return Double.NaN;
         }

         double var13 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bqiqwgcwfiqfcqiznbm, var5).method_76739(this.bqiqwgcwfiqfcqiznbm);
         return Double.isFinite(var13) && var13 > 0.0 ? var13 : Double.NaN;
      } else {
         return Double.NaN;
      }
   }

   private double bkctflqpmnptkckehdv(class_1657 var1, bflrernqyijxuvminmv.bkctflqpmnptkckehdv var2) {
      double var3 = Double.NaN;

      for (int var5 = 0; var5 < 9; var5++) {
         class_1799 var6 = this.bqiqwgcwfiqfcqiznbm.method_31548().method_5438(var5);
         if (var6.method_31574(class_1802.field_49814)) {
            double var7 = bwhuwxwhsasuqeukpdj.bkctflqpmnptkckehdv(
               this.bqiqwgcwfiqfcqiznbm, var1, var6, var2.fallDistance(), var2.hitTicks(), !bdmvtagzavpyabgrtov(this.bqiqwgcwfiqfcqiznbm.method_6079())
            );
            if (Double.isFinite(var7) && (!Double.isFinite(var3) || var7 > var3)) {
               var3 = var7;
            }
         }
      }

      return var3;
   }

   private boolean bunsbqrjerpffpbsjyq(int var1) {
      return new barmyywqevseuzkmjfd.benumylyzzmtucdkghr().bskzrjfcvtzugwlbewp(var1);
   }

   private static bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw bxdqzobyltkxlokvcvp(class_243 var0) {
      return new bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private boolean blwkjyipgfpjexpsqng() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (this.bqiqwgcwfiqfcqiznbm.method_31548().method_5438(var1).method_7909() instanceof class_9362) {
            return true;
         }
      }

      return false;
   }

   public static boolean bdmvtagzavpyabgrtov(class_1799 var0) {
      if (!var0.method_7960() && !var0.method_31574(class_1802.field_8833)) {
         class_10192 var1 = (class_10192)var0.method_58694(class_9334.field_54196);
         return var1 != null && var1.comp_3213() && var1.comp_3174() == class_1304.field_6174;
      } else {
         return false;
      }
   }

   private static boolean bsxubcxqdnuuobulofm(class_1799 var0, class_1799 var1) {
      if (!var0.method_7960() && !var1.method_7960()) {
         class_1799 var2 = var1.method_7972();
         if (var2.method_7963()) {
            var2.method_7974(var0.method_7919());
         }

         return class_1799.method_31577(var0, var2);
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(class_1799 var1, boolean var2) {
      return var2
         ? !this.bqcwxljzpogeuoksewz.method_7960()
            && var1.method_31574(class_1802.field_8833)
            && (!var1.method_7963() || var1.method_7919() < var1.method_7936() - 1)
            && bsxubcxqdnuuobulofm(var1, this.bqcwxljzpogeuoksewz)
         : bdmvtagzavpyabgrtov(var1);
   }

   private int bqvdvpmbaqjnapcphxm(boolean var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         if (this.bkctflqpmnptkckehdv(this.bqiqwgcwfiqfcqiznbm.method_31548().method_5438(var2), var1)) {
            return var2;
         }
      }

      return -1;
   }

   private void bkctflqpmnptkckehdv(bvwqtmkmqruaandthwk.bkctflqpmnptkckehdv var1) {
      this.bkctflqpmnptkckehdv(false, true, false, var1);
   }

   private void bhfkwyxvlaneicwvarz() {
      this.bodictalecfnqokgywy.bupjcdexpmkvgzzrtxp();
      this.bqcwxljzpogeuoksewz = class_1799.field_8037;
      this.bctakwuypokyraeffrf = class_1799.field_8037;
      this.bsimfogichjilmzebpj = null;
      this.blfcawwgtidgmjwyenk = 0;
   }

   private boolean botfyukitwjxupepajb(long var1) {
      if (this.bodictalecfnqokgywy.bwlcwqrckdstvszoama() && !this.bkdugaxewkiogvvvbsz.active() && !this.restorePending) {
         class_1799 var3 = this.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174);
         if (this.bodictalecfnqokgywy.admitted() && bsxubcxqdnuuobulofm(var3, this.bctakwuypokyraeffrf)) {
            boolean var4 = !this.bqiqwgcwfiqfcqiznbm.method_24828()
               && !this.bqiqwgcwfiqfcqiznbm.method_5799()
               && !this.bqiqwgcwfiqfcqiznbm.method_5771()
               && !this.bqiqwgcwfiqfcqiznbm.method_6101()
               && !this.bqiqwgcwfiqfcqiznbm.method_5765();
            if (!this.bodictalecfnqokgywy
               .bkctflqpmnptkckehdv(
                  var1,
                  (long)(this.bujkdfwrenkdywsprpe.bhjfvyxsgudcgswdbor() * 1.0E9),
                  this.bpmttsruzouikjziskp.bmwcsftxhkayxvxszyk(),
                  true,
                  var4,
                  this.bbmbhxzgslsbqggygxj()
               )) {
               return false;
            } else if (this.bxlmatrogqhhngijwkl.field_1761 != null
               && this.bxlmatrogqhhngijwkl.field_1755 == null
               && !this.bxlmatrogqhhngijwkl.method_1493()
               && this.bxlmatrogqhhngijwkl.method_1569()
               && this.bqiqwgcwfiqfcqiznbm.method_5805()
               && !this.bqiqwgcwfiqfcqiznbm.method_7325()
               && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
               && this.bqiqwgcwfiqfcqiznbm.field_7512 == this.bqiqwgcwfiqfcqiznbm.field_7498
               && !this.bqiqwgcwfiqfcqiznbm.method_6115()
               && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
               && !this.bwrflhubujxehvgzcxq()
               && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(this.bqiqwgcwfiqfcqiznbm, this.bhlirdpwiycwfdxdtar, this.bqiqwgcwfiqfcqiznbm.field_6012)
               && !this.binfiakffktvtehiigb.bzkstwxwvmfnbzwwxya(this.bqiqwgcwfiqfcqiznbm, this.bhlirdpwiycwfdxdtar, this.bqiqwgcwfiqfcqiznbm.field_6012)
               && bbcajhubpjjjivgrnqs.bvfoznfswbaccclwzyt()) {
               if (!this.bkctflqpmnptkckehdv(this.bqiqwgcwfiqfcqiznbm.method_6079(), true) && this.bqvdvpmbaqjnapcphxm(true) < 0) {
                  this.bhfkwyxvlaneicwvarz();
                  return false;
               } else {
                  this.bmxhdmsyyewusypwexs(true);
                  return true;
               }
            } else {
               return false;
            }
         } else {
            this.bhfkwyxvlaneicwvarz();
            return false;
         }
      } else {
         return false;
      }
   }

   private void bmxhdmsyyewusypwexs(boolean var1) {
      this.bvvjsfohvxmiundfxqx(var1, !var1);
   }

   private void bvvjsfohvxmiundfxqx(boolean var1, boolean var2) {
      this.bfxqezogxjgsojjjzvw(var1, var2, false);
   }

   private boolean bkctflqpmnptkckehdv(class_1799 var1, boolean var2, boolean var3) {
      if (!var3) {
         return this.bkctflqpmnptkckehdv(var1, var2);
      } else if (!var2) {
         return bdmvtagzavpyabgrtov(var1);
      } else {
         class_10192 var4 = (class_10192)var1.method_58694(class_9334.field_54196);
         return var1.method_31574(class_1802.field_8833)
            && var4 != null
            && var4.comp_3213()
            && var4.comp_3174() == class_1304.field_6174
            && (var1.method_7936() <= 0 || var1.method_7919() < var1.method_7936() - 1);
      }
   }

   private int bsxubcxqdnuuobulofm(boolean var1, boolean var2) {
      if (!var2) {
         return this.bqvdvpmbaqjnapcphxm(var1);
      } else {
         for (int var3 = 0; var3 < 9; var3++) {
            if (this.bkctflqpmnptkckehdv(this.bqiqwgcwfiqfcqiznbm.method_31548().method_5438(var3), var1, true)) {
               return var3;
            }
         }

         return -1;
      }
   }

   private void bfxqezogxjgsojjjzvw(boolean var1, boolean var2, boolean var3) {
      this.bkctflqpmnptkckehdv(var1, var2, var3, bvwqtmkmqruaandthwk.bkctflqpmnptkckehdv.DIVE_SWAP);
   }

   private void bvvjsfohvxmiundfxqx(boolean var1, boolean var2, boolean var3) {
      if (var1 || var3 || !var2) {
         this.bhoiqozaggwveqftkjy.bwhbddocqeqzxhcsbal();
      }
   }

   private void bkctflqpmnptkckehdv(boolean var1, boolean var2, boolean var3, bvwqtmkmqruaandthwk.bkctflqpmnptkckehdv var4) {
      class_1268 var5 = this.bkctflqpmnptkckehdv(this.bqiqwgcwfiqfcqiznbm.method_6079(), var1, var3) ? class_1268.field_5810 : class_1268.field_5808;
      int var6 = var5 == class_1268.field_5808 ? this.bsxubcxqdnuuobulofm(var1, var3) : -1;
      if (var5 != class_1268.field_5808 || var6 >= 0) {
         if (this.bxlmatrogqhhngijwkl.method_1562() != null && bbcajhubpjjjivgrnqs.bvfoznfswbaccclwzyt()) {
            this.bvvjsfohvxmiundfxqx(var1, var2, var3);
            if (this.bkdugaxewkiogvvvbsz.bcfpuxispeuznnnukaq(this.bssjifcbliuubueddkh)) {
               this.bkmphrgfrwafqgoxtzp = var1;
               String var7 = "Not reached";
               boolean var8 = false;
               long var9 = 0L;

               try {
                  brtrqdjaojhkiehriqq var11 = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
                  if (var11 != null) {
                     var11.boqnikmeyawofemsnxu();
                  }

                  bxdqzobyltkxlokvcvp var12 = bxdqzobyltkxlokvcvp.bscferwjwnntxpnxsfr();
                  if (var12 != null) {
                     var12.boqnikmeyawofemsnxu();
                  }

                  if (var5 == class_1268.field_5808) {
                     var6 = this.bsxubcxqdnuuobulofm(var1, var3);
                     if (var6 < 0) {
                        return;
                     }

                     int var13 = this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532();
                     if (var13 != var6) {
                        if (this.bqiqwgcwfiqfcqiznbm != this.bxlmatrogqhhngijwkl.field_1724
                           || this.bhlirdpwiycwfdxdtar != this.bxlmatrogqhhngijwkl.field_1687
                           || !this.bhfgilbabsdjgdizhdg()
                           || !bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
                              this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.method_1562().method_48296()
                           )) {
                           return;
                        }

                        this.behnxwqwkpcbruvlbwe.bfxqezogxjgsojjjzvw(this.bqiqwgcwfiqfcqiznbm, this.bhlirdpwiycwfdxdtar, var13, var6);
                        byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(this.bqiqwgcwfiqfcqiznbm, this.bhlirdpwiycwfdxdtar, var6, "DiveSwap equip selection");
                        this.bqiqwgcwfiqfcqiznbm.method_31548().method_61496(var6);
                     }
                  }

                  if (this.bkctflqpmnptkckehdv(this.bqiqwgcwfiqfcqiznbm.method_5998(var5), var1, var3)) {
                     if (var3) {
                        this.bfjtlhlnwbwiulitsrk();
                        this.bxeoqrzhizjkdhdcazt();
                        this.bhfkwyxvlaneicwvarz();
                        this.bmhamemlnzsgtvxwgsc.bbikkbntqomfusybifg();
                     } else if (var1) {
                        this.bfjtlhlnwbwiulitsrk();
                        this.bxeoqrzhizjkdhdcazt();
                        this.bhfkwyxvlaneicwvarz();
                     } else {
                        this.bqcwxljzpogeuoksewz = this.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174).method_7972();
                        this.bctakwuypokyraeffrf = this.bqiqwgcwfiqfcqiznbm.method_5998(var5).method_7972();
                        this.bodictalecfnqokgywy.bogltrkimytylbnqqve(System.nanoTime());
                        if (var2) {
                           this.bhoiqozaggwveqftkjy.bxrckdzvfxmnzjlcypm(this.bqiqwgcwfiqfcqiznbm.field_6012);
                           this.bsimfogichjilmzebpj = this.bxyomvyejkungkrgnks;
                           this.blfcawwgtidgmjwyenk = this.bqiqwgcwfiqfcqiznbm.field_6012
                              + Math.max(8, this.bieehyvhfwpdtkebymn == null ? 8 : this.bieehyvhfwpdtkebymn.hitTicks() + 6);
                           this.blsimtfwasjhorrfvtq = this.bxyomvyejkungkrgnks;
                           bbcajhubpjjjivgrnqs.bzujzkwqutjsgvveokp(
                              "dive-contact-geometry",
                              "receiptAgeNs="
                                 + this.bxyomvyejkungkrgnks.ageNanos()
                                 + " motionTrusted="
                                 + this.bxyomvyejkungkrgnks.motionTrusted()
                                 + " rawNativeGap="
                                 + Math.sqrt(
                                    this.bxyomvyejkungkrgnks.bounds.method_1005().method_1025(this.bxyomvyejkungkrgnks.entity.method_5829().method_1005())
                                 )
                           );
                           this.brzcztchispnsmuvoqy
                              .btktsyzjpevueiiqpxe(
                                 this.bqiqwgcwfiqfcqiznbm.field_6012,
                                 this.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)
                              );
                           this.beppmhnazakghhpwses = false;
                           this.bxfvsutojykcbbsytkx = this.brzcztchispnsmuvoqy.bfavccthrmufurgxrfk();
                           this.bczknovkvnazmiycigh = this.blfcawwgtidgmjwyenk;
                           this.beuqaqueupjtqyqplpu = this.bcqywuzmenyznjjxyiu
                              .bkctflqpmnptkckehdv(
                                 this.bqiqwgcwfiqfcqiznbm,
                                 this.bhlirdpwiycwfdxdtar,
                                 this.bssjifcbliuubueddkh,
                                 this.bxyomvyejkungkrgnks.entity,
                                 this.bxyomvyejkungkrgnks.uuid,
                                 this.bqiqwgcwfiqfcqiznbm.field_6012,
                                 var4
                              );
                           var9 = this.beuqaqueupjtqyqplpu;
                           this.boionfdodfyjnvjyaid = true;
                        } else {
                           this.bfjtlhlnwbwiulitsrk();
                           this.bsimfogichjilmzebpj = null;
                           this.blfcawwgtidgmjwyenk = 0;
                           this.bxeoqrzhizjkdhdcazt();
                        }
                     }

                     this.binfiakffktvtehiigb.bhxqotgssmnhsolyerz(this.bqiqwgcwfiqfcqiznbm, this.bhlirdpwiycwfdxdtar, this.bqiqwgcwfiqfcqiznbm.field_6012);
                     bbcajhubpjjjivgrnqs.bzujzkwqutjsgvveokp(
                        "equip-request",
                        "hand="
                           + var5
                           + " selected="
                           + this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532()
                           + " owner=DiveSwap returning="
                           + var1
                           + " manual="
                           + var3
                     );
                     class_746 var29 = this.bqiqwgcwfiqfcqiznbm;
                     Object var14 = this.bhlirdpwiycwfdxdtar;
                     Object var15 = this.bssjifcbliuubueddkh;
                     long var16 = this.bxfvsutojykcbbsytkx;

                     try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var18 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("DiveSwap")) {
                        var7 = "Exception";
                        class_1269 var19 = this.bxlmatrogqhhngijwkl.field_1761.method_2919(var29, var5);
                        var8 = var19 instanceof class_9860;
                        var7 = var19 == null ? "null" : var19.getClass().getSimpleName();
                        if (!var1
                           && var2
                           && this.bqiqwgcwfiqfcqiznbm == var29
                           && this.bxlmatrogqhhngijwkl.field_1724 == var29
                           && this.bhlirdpwiycwfdxdtar == var14
                           && this.bxlmatrogqhhngijwkl.field_1687 == var14
                           && this.bssjifcbliuubueddkh == var15
                           && this.bhfgilbabsdjgdizhdg()) {
                           this.bcqywuzmenyznjjxyiu.brtrqdjaojhkiehriqq(var9, var19 instanceof class_9860);
                        }

                        if (!var1
                           && var2
                           && this.bqiqwgcwfiqfcqiznbm == var29
                           && this.bxlmatrogqhhngijwkl.field_1724 == var29
                           && this.bhlirdpwiycwfdxdtar == var14
                           && this.bxlmatrogqhhngijwkl.field_1687 == var14
                           && this.bssjifcbliuubueddkh == var15
                           && this.bhfgilbabsdjgdizhdg()
                           && this.bxfvsutojykcbbsytkx == var16
                           && this.brzcztchispnsmuvoqy.bfavccthrmufurgxrfk() == var16) {
                           this.brzcztchispnsmuvoqy.btewvctgzwuxdhjclwb(var29.field_6012, var19 instanceof class_9860);
                        }

                        bbcajhubpjjjivgrnqs.bzujzkwqutjsgvveokp("equip-result", var19 == null ? "null" : var19.getClass().getSimpleName());
                        if (var19 instanceof class_9860 var20 && var20.comp_2909() == class_9861.field_52427) {
                           this.bqiqwgcwfiqfcqiznbm.method_6104(var5);
                        }
                     }
                  }
               } finally {
                  if (!var8) {
                     this.bhoiqozaggwveqftkjy.bwhbddocqeqzxhcsbal();
                  }

                  this.bkdugaxewkiogvvvbsz.bbkiwnstgiamnoblhbe();
                  if (!this.bkdugaxewkiogvvvbsz.active() || "Exception".equals(var7) || "Not reached".equals(var7)) {
                     this.bcqywuzmenyznjjxyiu.brtrqdjaojhkiehriqq(var9, false);
                  }

                  if (!this.bkdugaxewkiogvvvbsz.active()) {
                     this.bhoiqozaggwveqftkjy.bwhbddocqeqzxhcsbal();
                     if (!var1 && var2) {
                        this.boionfdodfyjnvjyaid = false;
                     }

                     this.bumetjxytbbjfwhwhyp();
                  }
               }
            }
         }
      }
   }

   private boolean bwrflhubujxehvgzcxq() {
      bdmvtagzavpyabgrtov var1 = bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
      bvdpwmeksstpuskuqac var2 = bvdpwmeksstpuskuqac.bkghfjhcdskpypfcsdr();
      bylqppvrivjcegolaag var3 = bylqppvrivjcegolaag.buotqjgwwzmqrrvmudm();
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var4 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv var5 = com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv.bowsysslbojelijzbkj();
      bsnsgoscledcgljnroo var6 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
      return var1 != null && var1.bfatqxrsgwaxcpapxre()
         || var2 != null && var2.bfatqxrsgwaxcpapxre()
         || var3 != null && var3.bfatqxrsgwaxcpapxre()
         || var4 != null && var4.bagwytfhleawkxnkliu()
         || var5 != null && var5.blnkycjhotsdbmeggss() && var5.bokmuatvkkcujorshaq()
         || var6 != null && var6.blnkycjhotsdbmeggss() && (var6.buwzispvqkjblldhina() || var6.bokmuatvkkcujorshaq());
   }

   private void bxeoqrzhizjkdhdcazt() {
      this.brzcztchispnsmuvoqy.bupjcdexpmkvgzzrtxp();
      this.boujqyzyrbgjbdrjuvi();
      this.bscjxglzhldnogbwkci = false;
      this.blsimtfwasjhorrfvtq = null;
      this.bczknovkvnazmiycigh = 0;
      this.bxfvsutojykcbbsytkx = 0L;
      this.beppmhnazakghhpwses = false;
   }

   private class_1657 bpojeqoydnkypuvbmdh() {
      return this.blsimtfwasjhorrfvtq != null
            && this.bqiqwgcwfiqfcqiznbm != null
            && this.bxlmatrogqhhngijwkl.field_1687 == this.bhlirdpwiycwfdxdtar
            && this.bxlmatrogqhhngijwkl.field_1724 == this.bqiqwgcwfiqfcqiznbm
            && this.bhfgilbabsdjgdizhdg()
            && this.brzcztchispnsmuvoqy.bfavccthrmufurgxrfk() == this.bxfvsutojykcbbsytkx
            && (
               this.bqiqwgcwfiqfcqiznbm.field_6012 <= this.bczknovkvnazmiycigh
                  || this.bwlnkrwlkguvkysoxue.bmwcsftxhkayxvxszyk()
                     && this.brzcztchispnsmuvoqy.bzkstwxwvmfnbzwwxya(this.bqiqwgcwfiqfcqiznbm.field_6012, this.bxbdvieequmfdykcxnx.bmwcsftxhkayxvxszyk())
            )
            && this.bxlmatrogqhhngijwkl.field_1687.method_8469(this.blsimtfwasjhorrfvtq.id) instanceof class_1657 var1
            && var1 == this.blsimtfwasjhorrfvtq.entity
            && var1.method_5667().equals(this.blsimtfwasjhorrfvtq.uuid)
            && this.btktsyzjpevueiiqpxe(var1)
         ? var1
         : null;
   }

   private boolean bxshgibgrplowrgioze() {
      return this.binplcbrisixjqplwje() && this.behbsjsftovhlaetawm();
   }

   private boolean bprnrggxkjavxdbroxw(boolean var1) {
      return this.binplcbrisixjqplwje() && (this.belhlmizbtjdzqkdiro() || var1 && this.bomvfzzhjihhoxdasen());
   }

   public static void bqhvkcsqpzqpexkxqgg() {
      barmyywqevseuzkmjfd var0 = botqlxfrlbbnzvefcsr;
      if (var0 != null && var0.bcqywuzmenyznjjxyiu.btydqshacuepnpgytsw() == bvwqtmkmqruaandthwk.bkctflqpmnptkckehdv.AUTO_MACE) {
         var0.bcqywuzmenyznjjxyiu.benumylyzzmtucdkghr(bvwqtmkmqruaandthwk.bkctflqpmnptkckehdv.AUTO_MACE);
         var0.beuqaqueupjtqyqplpu = 0L;
      }
   }

   public class_1297 banfuoaaupyrxjtadpo() {
      bvwqtmkmqruaandthwk.benumylyzzmtucdkghr var1 = this.bcqywuzmenyznjjxyiu.bclsajtmizavmvxqzvr();
      if (var1 != null && var1.target() instanceof class_1657 var2 && this.bqiqwgcwfiqfcqiznbm != null) {
         return this.bcqywuzmenyznjjxyiu
               .benumylyzzmtucdkghr(
                  this.btewvctgzwuxdhjclwb(var2),
                  this.bqiqwgcwfiqfcqiznbm.field_6012,
                  this.bjmeuuhjvlerpkmxzzz(),
                  this.bdyoawrbljahdmcyqqi(var2),
                  this.bkdugaxewkiogvvvbsz.active() || this.restorePending,
                  bdmvtagzavpyabgrtov(this.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174)),
                  this.bqiqwgcwfiqfcqiznbm.method_6128()
               )
            ? var2
            : null;
      } else {
         return null;
      }
   }

   public boolean bpskbznkvmhcbkdfnsl(class_1297 var1) {
      return var1 != null
         && (
            this.bwlnkrwlkguvkysoxue.bmwcsftxhkayxvxszyk() && this.bwzecmljqjdfnrcvoqe
               || this.bvhfpbexaazoswqnvon.bmwcsftxhkayxvxszyk() && this.bscjxglzhldnogbwkci
         )
         && var1 == this.bpojeqoydnkypuvbmdh();
   }

   private bvwqtmkmqruaandthwk.benumylyzzmtucdkghr btewvctgzwuxdhjclwb(class_1657 var1) {
      class_2535 var2 = this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
      return new bvwqtmkmqruaandthwk.benumylyzzmtucdkghr(
         this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var2, var1, var1.method_5667(), this.beuqaqueupjtqyqplpu
      );
   }

   private boolean bjmeuuhjvlerpkmxzzz() {
      com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var1 = com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
      return this.bcqywuzmenyznjjxyiu.btewvctgzwuxdhjclwb(this.blnkycjhotsdbmeggss(), var1 != null && var1.blnkycjhotsdbmeggss());
   }

   private boolean bixeolodvqgwfcsiywa() {
      return this.bcqywuzmenyznjjxyiu.btydqshacuepnpgytsw() == bvwqtmkmqruaandthwk.bkctflqpmnptkckehdv.AUTO_MACE && this.bjmeuuhjvlerpkmxzzz();
   }

   private boolean bdyoawrbljahdmcyqqi(class_1657 var1) {
      return this.bqiqwgcwfiqfcqiznbm != null
         && this.bqiqwgcwfiqfcqiznbm == this.bxlmatrogqhhngijwkl.field_1724
         && this.bhlirdpwiycwfdxdtar != null
         && this.bhlirdpwiycwfdxdtar == this.bxlmatrogqhhngijwkl.field_1687
         && this.bhfgilbabsdjgdizhdg()
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628()) == var1
         && this.btktsyzjpevueiiqpxe(var1)
         && this.bqiqwgcwfiqfcqiznbm.method_5805()
         && !this.bqiqwgcwfiqfcqiznbm.method_7325()
         && !this.bqiqwgcwfiqfcqiznbm.method_24828()
         && !this.bqiqwgcwfiqfcqiznbm.method_5799()
         && !this.bqiqwgcwfiqfcqiznbm.method_5771()
         && !this.bqiqwgcwfiqfcqiznbm.method_5765();
   }

   private void bfjtlhlnwbwiulitsrk() {
      this.bcqywuzmenyznjjxyiu.bupjcdexpmkvgzzrtxp();
      this.beuqaqueupjtqyqplpu = 0L;
   }

   private void bkegnveisqueexsdszo() {
      bvwqtmkmqruaandthwk.benumylyzzmtucdkghr var1 = this.bcqywuzmenyznjjxyiu.bclsajtmizavmvxqzvr();
      if (var1 != null && var1.target() instanceof class_1657 var2) {
         this.bcqywuzmenyznjjxyiu
            .bkctflqpmnptkckehdv(
               this.btewvctgzwuxdhjclwb(var2),
               this.bqiqwgcwfiqfcqiznbm.field_6012,
               this.bjmeuuhjvlerpkmxzzz(),
               this.bdyoawrbljahdmcyqqi(var2),
               this.bkdugaxewkiogvvvbsz.active() || this.restorePending,
               bdmvtagzavpyabgrtov(this.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174)),
               this.bqiqwgcwfiqfcqiznbm.method_6128()
            );
         if (this.bcqywuzmenyznjjxyiu.bclsajtmizavmvxqzvr() == null) {
            this.beuqaqueupjtqyqplpu = 0L;
         }
      } else {
         this.bfjtlhlnwbwiulitsrk();
      }
   }

   private boolean binplcbrisixjqplwje() {
      com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var1 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
      com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi var2 = com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi.btscrllywmtuiyionwn();
      return this.blnkycjhotsdbmeggss()
         && (this.bwlnkrwlkguvkysoxue.bmwcsftxhkayxvxszyk() || this.bvhfpbexaazoswqnvon.bmwcsftxhkayxvxszyk())
         && this.bqiqwgcwfiqfcqiznbm != null
         && this.bxlmatrogqhhngijwkl.field_1724 == this.bqiqwgcwfiqfcqiznbm
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bhlirdpwiycwfdxdtar
         && this.bhfgilbabsdjgdizhdg()
         && !this.bqiqwgcwfiqfcqiznbm.method_5681()
         && !this.bqiqwgcwfiqfcqiznbm.method_5765()
         && this.bqiqwgcwfiqfcqiznbm.method_5805()
         && !this.bqiqwgcwfiqfcqiznbm.method_7325()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bqiqwgcwfiqfcqiznbm.method_6115()
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
         && this.bqiqwgcwfiqfcqiznbm.field_7512 == this.bqiqwgcwfiqfcqiznbm.field_7498
         && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && !this.bwrflhubujxehvgzcxq()
         && (var1 == null || !var1.blnkycjhotsdbmeggss())
         && (var2 == null || !var2.bzczwtgioeqvyxrgpkr());
   }

   private boolean behbsjsftovhlaetawm() {
      return !this.bkdugaxewkiogvvvbsz.active()
         && !this.bqiqwgcwfiqfcqiznbm.method_6128()
         && bdmvtagzavpyabgrtov(this.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174))
         && bvdpwmeksstpuskuqac(this.bqiqwgcwfiqfcqiznbm.method_6047());
   }

   private boolean belhlmizbtjdzqkdiro() {
      if (this.behbsjsftovhlaetawm()) {
         return true;
      } else if (this.bwlnkrwlkguvkysoxue.bmwcsftxhkayxvxszyk()
         && !this.bkdugaxewkiogvvvbsz.active()
         && !this.bqiqwgcwfiqfcqiznbm.method_6128()
         && bdmvtagzavpyabgrtov(this.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174))) {
         class_1657 var1 = this.bpojeqoydnkypuvbmdh();
         brtrqdjaojhkiehriqq var2 = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         return var1 != null && var2 != null && var2.bprnrggxkjavxdbroxw(var1);
      } else {
         return false;
      }
   }

   private boolean bomvfzzhjihhoxdasen() {
      class_1799 var1 = this.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174);
      return this.bxbdvieequmfdykcxnx.bmwcsftxhkayxvxszyk()
         && this.bwlnkrwlkguvkysoxue.bmwcsftxhkayxvxszyk()
         && this.blsimtfwasjhorrfvtq != null
         && this.brzcztchispnsmuvoqy.bzkstwxwvmfnbzwwxya(this.bqiqwgcwfiqfcqiznbm.field_6012, true)
         && !this.bqiqwgcwfiqfcqiznbm.method_24828()
         && this.bqiqwgcwfiqfcqiznbm.method_18798().field_1351 < -0.02
         && (this.bqiqwgcwfiqfcqiznbm.method_6128() || this.bkdugaxewkiogvvvbsz.active())
         && (var1.method_31574(class_1802.field_8833) || bdmvtagzavpyabgrtov(var1));
   }

   private static boolean bvdpwmeksstpuskuqac(class_1799 var0) {
      return !var0.method_7960()
         && (var0.method_31574(class_1802.field_49814) || var0.method_31573(class_3489.field_42611) || var0.method_31573(class_3489.field_42612));
   }

   private void bksffydcfsmuoipdkmc() {
      if (this.bwlnkrwlkguvkysoxue.bmwcsftxhkayxvxszyk()) {
         this.bscjxglzhldnogbwkci = false;
         this.byvzcbvtygluesjzkrd();
      } else {
         this.boujqyzyrbgjbdrjuvi();
         this.bkpbwpzzamgjtafhxfe();
      }
   }

   private void boujqyzyrbgjbdrjuvi() {
      this.bzrgjbuflefhawbhpbo.bobwzwehhhdsnmvhjhg();
      this.bwzecmljqjdfnrcvoqe = this.brekeriokywmzermwhk = this.brdqckocfdwwcmyszmu = false;
      this.bkcmxiwjkadnfvfgldd = Integer.MIN_VALUE;
   }

   private boolean bxpsddutmeypakpzbxi() {
      com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw var1 = com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
      return var1 != null && var1.bfnsuzvcsbyccduijpu();
   }

   private barmyywqevseuzkmjfd.bkctflqpmnptkckehdv bqqkkzfnuupfrysduyo() {
      if (this.blnkycjhotsdbmeggss() && this.bwlnkrwlkguvkysoxue.bmwcsftxhkayxvxszyk()) {
         com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var1 = com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
         brtrqdjaojhkiehriqq var2 = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         class_1297 var3 = btdchorvxtjshyevxqm.bkctflqpmnptkckehdv(var2 == null ? null : var2.boljjsjvovrnvdobsdl(), this.banfuoaaupyrxjtadpo(), () -> null);
         if (var1 != null && var1.bcejmfqorgdenoemocy(var3)) {
            return null;
         } else if (this.bwlnkrwlkguvkysoxue.bmwcsftxhkayxvxszyk()
            && this.bprnrggxkjavxdbroxw(this.bxbdvieequmfdykcxnx.bmwcsftxhkayxvxszyk())
            && !this.bxpsddutmeypakpzbxi()
            && this.brzcztchispnsmuvoqy.bzkstwxwvmfnbzwwxya(this.bqiqwgcwfiqfcqiznbm.field_6012, this.bxbdvieequmfdykcxnx.bmwcsftxhkayxvxszyk())) {
            class_1657 var4 = this.bpojeqoydnkypuvbmdh();
            if (var4 != null && this.bxlmatrogqhhngijwkl.field_1687.method_22340(var4.method_24515()) && this.bqiqwgcwfiqfcqiznbm.method_6057(var4)) {
               class_238 var5 = var4.method_5829();
               class_243 var6 = this.bqiqwgcwfiqfcqiznbm.method_33571();
               double var7 = this.bdhthwqupmhulquexpi.bhjfvyxsgudcgswdbor();
               if (!bncdxfglsjbmefsblxu.brjmflnnuwtobramjjj(var5.method_49271(var6), var7)) {
                  return null;
               } else {
                  class_243 var9 = new class_243(
                     class_3532.method_15350(var6.field_1352, var5.field_1323 + 0.08, var5.field_1320 - 0.08),
                     class_3532.method_15350(var6.field_1351, var5.field_1322 + 0.2, var5.field_1325 - 0.15),
                     class_3532.method_15350(var6.field_1350, var5.field_1321 + 0.08, var5.field_1324 - 0.08)
                  );
                  if (bncdxfglsjbmefsblxu.brjmflnnuwtobramjjj(var6.method_1025(var9), var7)
                     && this.bxlmatrogqhhngijwkl.field_1687.method_22340(class_2338.method_49638(var9))
                     && this.bxlmatrogqhhngijwkl
                           .field_1687
                           .method_17742(new class_3959(var6, var9, class_3960.field_17558, class_242.field_1348, this.bqiqwgcwfiqfcqiznbm))
                           .method_17783()
                        == class_240.field_1333) {
                     class_243 var10 = var9.method_1020(var6);
                     double var11 = Math.hypot(var10.field_1352, var10.field_1350);
                     float var13 = var11 <= 1.0E-8
                        ? this.bqiqwgcwfiqfcqiznbm.method_36454()
                        : (float)(Math.toDegrees(Math.atan2(var10.field_1350, var10.field_1352)) - 90.0);
                     float var14 = (float)(-Math.toDegrees(Math.atan2(var10.field_1351, var11)));
                     double var15 = bftfkmpvfddwgqekpzz.bgwhwihbukxgcmfkmlw(
                        this.bqiqwgcwfiqfcqiznbm.method_36454(), this.bqiqwgcwfiqfcqiznbm.method_36455(), var13, var14
                     );
                     return Float.isFinite(var13)
                           && Float.isFinite(var14)
                           && Float.isFinite(this.bqiqwgcwfiqfcqiznbm.method_36454())
                           && Float.isFinite(this.bqiqwgcwfiqfcqiznbm.method_36455())
                           && Double.isFinite(var15)
                           && !(var15 > this.briqbvvfayxgrhhvjon.bhjfvyxsgudcgswdbor() * 0.5)
                        ? new barmyywqevseuzkmjfd.bkctflqpmnptkckehdv(var4, var13, var14)
                        : null;
                  } else {
                     return null;
                  }
               }
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private double bflmtnqexsfbuzopolm() {
      return com.bulletclient.client.util.barmyywqevseuzkmjfd.boywqhgueiwfaisthrc((Double)this.bxlmatrogqhhngijwkl.field_1690.method_42495().method_41753());
   }

   private double bkctflqpmnptkckehdv(barmyywqevseuzkmjfd.bkctflqpmnptkckehdv var1) {
      return this.brdqckocfdwwcmyszmu
         ? bxjhsnyjtpyjapqaewa.bvvjsfohvxmiundfxqx(
            class_3532.method_15393(var1.yaw() - this.bqiqwgcwfiqfcqiznbm.method_36454()),
            var1.pitch() - this.bqiqwgcwfiqfcqiznbm.method_36455(),
            class_3532.method_15393(this.bqiqwgcwfiqfcqiznbm.method_36454() - this.bbgyjurqqgbxlxvoojr),
            this.bqiqwgcwfiqfcqiznbm.method_36455() - this.bmiqpyobdksluxidbln,
            this.befahvctqfvunqoiiqy.bhjfvyxsgudcgswdbor()
         )
         : 1.0;
   }

   private barmyywqevseuzkmjfd.bkctflqpmnptkckehdv bdmvtagzavpyabgrtov(boolean var1) {
      if (this.bwzecmljqjdfnrcvoqe && (!var1 || this.brekeriokywmzermwhk)) {
         barmyywqevseuzkmjfd.bkctflqpmnptkckehdv var2 = this.bqqkkzfnuupfrysduyo();
         if (this.bwzecmljqjdfnrcvoqe
            && (!var1 || this.brekeriokywmzermwhk)
            && var2 != null
            && var2.target().method_5628() == this.bkcmxiwjkadnfvfgldd
            && bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this)
            && !(this.bkctflqpmnptkckehdv(var2) <= 0.0)) {
            return var2;
         } else {
            this.boujqyzyrbgjbdrjuvi();
            return null;
         }
      } else {
         this.boujqyzyrbgjbdrjuvi();
         return null;
      }
   }

   private void byvzcbvtygluesjzkrd() {
      barmyywqevseuzkmjfd.bkctflqpmnptkckehdv var1 = this.bqqkkzfnuupfrysduyo();
      if (var1 == null) {
         this.boujqyzyrbgjbdrjuvi();
      } else {
         if (this.bkcmxiwjkadnfvfgldd != var1.target().method_5628()) {
            this.boujqyzyrbgjbdrjuvi();
         }

         this.bkcmxiwjkadnfvfgldd = var1.target().method_5628();
         this.bwzecmljqjdfnrcvoqe = true;
         if (!bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this)) {
            this.boujqyzyrbgjbdrjuvi();
         } else {
            if (this.bzrgjbuflefhawbhpbo.bdrhgcnqhabkaxhaczf()) {
               var1 = this.bdmvtagzavpyabgrtov(false);
               if (var1 == null) {
                  return;
               }

               if (this.bzrgjbuflefhawbhpbo.bxxahpbipmllcftmlok(this.bflmtnqexsfbuzopolm())) {
                  this.benumylyzzmtucdkghr(var1);
               }

               this.bzrgjbuflefhawbhpbo.bmgbfqezujyzcrhylwe();
            }

            var1 = this.bqqkkzfnuupfrysduyo();
            if (var1 != null && !(this.bkctflqpmnptkckehdv(var1) <= 0.0)) {
               this.bzrgjbuflefhawbhpbo
                  .bkctflqpmnptkckehdv(
                     class_3532.method_15393(var1.yaw() - this.bqiqwgcwfiqfcqiznbm.method_36454()),
                     var1.pitch() - this.bqiqwgcwfiqfcqiznbm.method_36455(),
                     this.bflmtnqexsfbuzopolm(),
                     bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv(
                        new bxjhsnyjtpyjapqaewa.bkctflqpmnptkckehdv(
                           this.bimdclufrsmtfdxznmv.bhjfvyxsgudcgswdbor(),
                           this.buatdszknszvpwcqgei.bhjfvyxsgudcgswdbor(),
                           this.brkotujjbvgiycdvver.bzasaihdbjxonxhsoky("Linear"),
                           this.bphmmalycteetgxrtkn.bhjfvyxsgudcgswdbor(),
                           this.bayjjqcaktckhxonvqg.bhjfvyxsgudcgswdbor()
                        ),
                        this.bxhpiayosbraqqjxldr.bhjfvyxsgudcgswdbor()
                     ),
                     this.bkctflqpmnptkckehdv(var1)
                  );
               this.bbgyjurqqgbxlxvoojr = this.bqiqwgcwfiqfcqiznbm.method_36454();
               this.bmiqpyobdksluxidbln = this.bqiqwgcwfiqfcqiznbm.method_36455();
               this.brdqckocfdwwcmyszmu = true;
               this.brekeriokywmzermwhk = true;
            } else {
               this.boujqyzyrbgjbdrjuvi();
            }
         }
      }
   }

   public void beuxqywbomkfcjwigim() {
      this.brekeriokywmzermwhk = false;
   }

   public void bimcyupcecvifdwopoe() {
      if (this.bdmvtagzavpyabgrtov(true) != null) {
         this.bzrgjbuflefhawbhpbo.bwjwkoffcxofktdzgqf();
      }
   }

   public void bxdqzobyltkxlokvcvp(float var1) {
      barmyywqevseuzkmjfd.bkctflqpmnptkckehdv var2 = this.bdmvtagzavpyabgrtov(true);
      if (var2 != null && this.bzrgjbuflefhawbhpbo.bowcxqfcmiqxuqqpbbc(var1, this.bflmtnqexsfbuzopolm())) {
         this.benumylyzzmtucdkghr(var2);
      }
   }

   private void benumylyzzmtucdkghr(barmyywqevseuzkmjfd.bkctflqpmnptkckehdv var1) {
      com.bulletclient.client.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv var2 = com.bulletclient.client.util.bxdqzobyltkxlokvcvp.bfxqezogxjgsojjjzvw(
         class_3532.method_15393(var1.yaw() - this.bqiqwgcwfiqfcqiznbm.method_36454()),
         var1.pitch() - this.bqiqwgcwfiqfcqiznbm.method_36455(),
         this.bzrgjbuflefhawbhpbo.baduajfdrsvzooabwbm(),
         this.bzrgjbuflefhawbhpbo.bwuudpiqjvylltcherl(),
         this.bflmtnqexsfbuzopolm()
      );
      float var3 = (float)var2.yaw();
      float var4 = this.bqiqwgcwfiqfcqiznbm.method_36455();
      float var5 = class_3532.method_15363(var4 + (float)var2.pitch(), -90.0F, 90.0F);
      this.bqiqwgcwfiqfcqiznbm.method_36456(this.bqiqwgcwfiqfcqiznbm.method_36454() + var3);
      this.bqiqwgcwfiqfcqiznbm.field_5982 += var3;
      this.bqiqwgcwfiqfcqiznbm.method_36457(var5);
      this.bqiqwgcwfiqfcqiznbm.field_6004 += var5 - var4;
      this.bbgyjurqqgbxlxvoojr += var3;
      this.bmiqpyobdksluxidbln += var5 - var4;
   }

   @Override
   public boolean bokmuatvkkcujorshaq() {
      return this.bwzecmljqjdfnrcvoqe && this.bqqkkzfnuupfrysduyo() != null;
   }

   @Override
   public int bhsjrhnqjzlkchufiwx() {
      return 12;
   }

   private void bkpbwpzzamgjtafhxfe() {
      this.bscjxglzhldnogbwkci = false;
      if (this.bxshgibgrplowrgioze()) {
         class_1657 var1 = this.bpojeqoydnkypuvbmdh();
         if (var1 != null && this.bxlmatrogqhhngijwkl.field_1687.method_22340(var1.method_24515()) && this.bqiqwgcwfiqfcqiznbm.method_6057(var1)) {
            class_238 var2 = var1.method_5829();
            class_243 var3 = this.bqiqwgcwfiqfcqiznbm.method_33571();
            double var4 = Math.min(3.0, this.bqiqwgcwfiqfcqiznbm.method_45325(class_5134.field_47759)) - 0.1;
            if (!(var2.method_49271(var3) >= var4 * var4)) {
               class_243 var6 = new class_243(
                  Math.max(var2.field_1323 + 0.08, Math.min(var3.field_1352, var2.field_1320 - 0.08)),
                  Math.max(var2.field_1322 + 0.2, Math.min(var3.field_1351, var2.field_1325 - 0.15)),
                  Math.max(var2.field_1321 + 0.08, Math.min(var3.field_1350, var2.field_1324 - 0.08))
               );
               if (this.bxlmatrogqhhngijwkl.field_1687.method_22340(class_2338.method_49638(var6))
                  && this.bxlmatrogqhhngijwkl
                        .field_1687
                        .method_17742(new class_3959(var3, var6, class_3960.field_17558, class_242.field_1348, this.bqiqwgcwfiqfcqiznbm))
                        .method_17783()
                     == class_240.field_1333) {
                  class_243 var7 = var6.method_1020(var3);
                  double var8 = Math.hypot(var7.field_1352, var7.field_1350);
                  float var10 = var8 <= 1.0E-8
                     ? this.bqiqwgcwfiqfcqiznbm.method_36454()
                     : (float)Math.toDegrees(Math.atan2(var7.field_1350, var7.field_1352)) - 90.0F;
                  float var11 = (float)(-Math.toDegrees(Math.atan2(var7.field_1351, var8)));
                  double var12 = bftfkmpvfddwgqekpzz.bgwhwihbukxgcmfkmlw(
                     this.bqiqwgcwfiqfcqiznbm.method_36454(), this.bqiqwgcwfiqfcqiznbm.method_36455(), var10, var11
                  );
                  if (Double.isFinite(var12) && !(var12 > this.biludoigsjffyqemkua.bhjfvyxsgudcgswdbor())) {
                     bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var14 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
                     float var15 = var14 == null ? this.bqiqwgcwfiqfcqiznbm.method_36454() : var14.yaw();
                     float var16 = var14 == null ? this.bqiqwgcwfiqfcqiznbm.method_36455() : var14.pitch();
                     double var17 = Math.clamp(this.btepknchpbeytybygdg.bhjfvyxsgudcgswdbor(), 1.0, 6.0);
                     brhuhhrnfmdkbcfahft.bkctflqpmnptkckehdv var19 = brhuhhrnfmdkbcfahft.benumylyzzmtucdkghr(
                        var15, var16, var10, var11, var17, bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq()
                     );
                     if (var19 != null) {
                        float var20 = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(var19.yaw());
                        float var21 = bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(var19.pitch());
                        double var22 = bftfkmpvfddwgqekpzz.bgwhwihbukxgcmfkmlw(
                           this.bqiqwgcwfiqfcqiznbm.method_36454(), this.bqiqwgcwfiqfcqiznbm.method_36455(), var20, var21
                        );
                        if (!(brhuhhrnfmdkbcfahft.brtrqdjaojhkiehriqq(var15, var16, var20, var21) > var17 + 1.0E-4)
                           && Double.isFinite(var22)
                           && !(var22 > this.biludoigsjffyqemkua.bhjfvyxsgudcgswdbor() + bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq())) {
                           this.bpbckjnjkmjpfubpxwx = var20;
                           this.bqmydyyvhqqepkjvrfx = var21;
                           this.bscjxglzhldnogbwkci = true;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return !this.bwlnkrwlkguvkysoxue.bmwcsftxhkayxvxszyk() && this.bscjxglzhldnogbwkci && this.bxshgibgrplowrgioze() && this.bpojeqoydnkypuvbmdh() != null;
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
      return 9;
   }

   public class_1297 bstjnesibdytmyqvbvf() {
      class_1657 var1 = this.bpojeqoydnkypuvbmdh();
      return var1 != null && this.bvvjsfohvxmiundfxqx(var1, Math.min(3.0, this.bqiqwgcwfiqfcqiznbm.method_45325(class_5134.field_47759)) - 0.1) ? var1 : null;
   }

   public boolean bgwhohbsujpuiemlvcw(class_1297 var1) {
      if (this.blnkycjhotsdbmeggss()
         && this.bwlnkrwlkguvkysoxue.bmwcsftxhkayxvxszyk()
         && this.bqiqwgcwfiqfcqiznbm != null
         && this.bxlmatrogqhhngijwkl.field_1724 == this.bqiqwgcwfiqfcqiznbm
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bhlirdpwiycwfdxdtar
         && this.bhfgilbabsdjgdizhdg()
         && !this.bkdugaxewkiogvvvbsz.active()
         && !this.bqiqwgcwfiqfcqiznbm.method_6128()
         && bdmvtagzavpyabgrtov(this.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174))) {
         bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv var2 = this.brzcztchispnsmuvoqy.bncdxfglsjbmefsblxu(this.bqiqwgcwfiqfcqiznbm.field_6012);
         return (var2 == bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv.ADMITTED || var2 == bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv.ACTIVE)
            && this.brzcztchispnsmuvoqy.bunktqpiyotxtwkcrbj()
            && var1 != null
            && var1 == this.bpojeqoydnkypuvbmdh();
      } else {
         return false;
      }
   }

   public boolean bvvjsfohvxmiundfxqx(class_1297 var1, double var2) {
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var4 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
      return var1 != null
         && this.bxshgibgrplowrgioze()
         && var1 == this.bpojeqoydnkypuvbmdh()
         && (
            this.brzcztchispnsmuvoqy.bvqtxjyniwszgmmjxgl(this.bqiqwgcwfiqfcqiznbm.field_6012)
                  && this.bokmuatvkkcujorshaq()
                  && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == this
               || this.bfnsuzvcsbyccduijpu() && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null
         )
         && var4 != null
         && this.bqiqwgcwfiqfcqiznbm.method_6057(var1)
         && bhlykzwhukwxffliqda.benumylyzzmtucdkghr(var1, var4.yaw(), var4.pitch(), var2);
   }

   public static boolean bcbqlqxprgilaoyqcgq(class_1297 var0) {
      barmyywqevseuzkmjfd var1 = botqlxfrlbbnzvefcsr;
      return var1 != null
            && var1.blnkycjhotsdbmeggss()
            && var1.bjnmhyeebbuilcgexup.bmwcsftxhkayxvxszyk()
            && var1.bqiqwgcwfiqfcqiznbm != null
            && var1.bxlmatrogqhhngijwkl.field_1724 == var1.bqiqwgcwfiqfcqiznbm
            && var1.bxlmatrogqhhngijwkl.field_1687 == var1.bhlirdpwiycwfdxdtar
            && var1.bhfgilbabsdjgdizhdg()
            && !var1.bkdugaxewkiogvvvbsz.active()
            && var0 instanceof class_1657 var2
            && var1.btktsyzjpevueiiqpxe(var2)
         ? var1.bqiqwgcwfiqfcqiznbm.method_6128() || var0 == var1.bpojeqoydnkypuvbmdh()
         : false;
   }

   public static boolean bwhkeubfxxvlrrnioru(class_1297 var0) {
      barmyywqevseuzkmjfd var1 = botqlxfrlbbnzvefcsr;
      if (var1 != null && (bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == var1 || bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == var1)) {
         double var2 = Math.min(3.0, var1.bqiqwgcwfiqfcqiznbm.method_45325(class_5134.field_47759)) - 0.1;
         return var1.bvvjsfohvxmiundfxqx(var0, var2);
      } else {
         return true;
      }
   }

   public static bsyjzzrshnzueruampu.bfxqezogxjgsojjjzvw bdratrbhkavtflktchi(class_1297 var0) {
      barmyywqevseuzkmjfd var1 = botqlxfrlbbnzvefcsr;
      if (var1 != null && (bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == var1 || bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == var1)) {
         if (var1.bqiqwgcwfiqfcqiznbm == null) {
            return bsyjzzrshnzueruampu.bwnpvewuaszrfbbsrez();
         } else if (bwhkeubfxxvlrrnioru(var0)) {
            return bsyjzzrshnzueruampu.bpszxbimbomibxsrndr();
         } else {
            brtrqdjaojhkiehriqq var2 = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
            double var3 = Math.min(3.0, var1.bqiqwgcwfiqfcqiznbm.method_45325(class_5134.field_47759)) - 0.1;
            return bsyjzzrshnzueruampu.bkctflqpmnptkckehdv(
               var1.bmwotcneisoiblmrzis(var0),
               var1.bxdxajmsfkjpujdopoo(var0),
               var2 != null && var2.bmxhdmsyyewusypwexs(var0),
               var1.bsxubcxqdnuuobulofm(var0, var3)
            );
         }
      } else {
         return bsyjzzrshnzueruampu.bpszxbimbomibxsrndr();
      }
   }

   private bsyjzzrshnzueruampu.bvvjsfohvxmiundfxqx bmwotcneisoiblmrzis(class_1297 var1) {
      return new bsyjzzrshnzueruampu.bvvjsfohvxmiundfxqx(
         this.bxlmatrogqhhngijwkl.field_1724,
         this.bxlmatrogqhhngijwkl.field_1687,
         this.bxlmatrogqhhngijwkl.method_1562(),
         var1,
         this.brzcztchispnsmuvoqy.bfavccthrmufurgxrfk(),
         this.bqiqwgcwfiqfcqiznbm.field_6012
      );
   }

   private boolean bxdxajmsfkjpujdopoo(class_1297 var1) {
      if (this.bgwhohbsujpuiemlvcw(var1)
         && this.brzcztchispnsmuvoqy.bvqtxjyniwszgmmjxgl(this.bqiqwgcwfiqfcqiznbm.field_6012)
         && this.binplcbrisixjqplwje()
         && this.bwzecmljqjdfnrcvoqe
         && bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this)
         && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == this
         && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null) {
         barmyywqevseuzkmjfd.bkctflqpmnptkckehdv var2 = this.bqqkkzfnuupfrysduyo();
         return var2 != null && var2.target() == var1 && this.bkctflqpmnptkckehdv(var2) > 0.0;
      } else {
         return false;
      }
   }

   private boolean bsxubcxqdnuuobulofm(class_1297 var1, double var2) {
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var4 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
      return var1 != null
         && var4 != null
         && this.bqiqwgcwfiqfcqiznbm.method_6057(var1)
         && bhlykzwhukwxffliqda.benumylyzzmtucdkghr(var1, var4.yaw(), var4.pitch(), var2);
   }

   public static boolean bkctflqpmnptkckehdv(bsyjzzrshnzueruampu.bfxqezogxjgsojjjzvw var0, class_1297 var1) {
      if (var0 == null || !var0.allowed()) {
         return false;
      } else if (!var0.bcmpyahchwwcvtpesog()) {
         return true;
      } else {
         barmyywqevseuzkmjfd var2 = botqlxfrlbbnzvefcsr;
         brtrqdjaojhkiehriqq var3 = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         if (var2 != null && var2.bqiqwgcwfiqfcqiznbm != null) {
            double var4 = Math.min(3.0, var2.bqiqwgcwfiqfcqiznbm.method_45325(class_5134.field_47759)) - 0.1;
            boolean var6 = bpzotoruksazpirqayu.bgfnbmapexybopiwsny(var1);
            return bsyjzzrshnzueruampu.bkctflqpmnptkckehdv(
               var0,
               var2.bmwotcneisoiblmrzis(var1),
               var2.bxdxajmsfkjpujdopoo(var1),
               bvdpwmeksstpuskuqac(var2.bqiqwgcwfiqfcqiznbm.method_6047()),
               var3 != null && var3.bylqppvrivjcegolaag(var1),
               var2.bvvjsfohvxmiundfxqx(var1, var4),
               var6,
               !var6 || bpzotoruksazpirqayu.bbcnwnsagshdshpfueg(var1) && botfyukitwjxupepajb(var1)
            );
         } else {
            return false;
         }
      }
   }

   public static boolean bclvscjiupdqljjgubw(class_1297 var0) {
      barmyywqevseuzkmjfd var1 = botqlxfrlbbnzvefcsr;
      return var1 != null
         && var1.blnkycjhotsdbmeggss()
         && var1.bjnmhyeebbuilcgexup.bmwcsftxhkayxvxszyk()
         && !var1.beppmhnazakghhpwses
         && !var1.bkdugaxewkiogvvvbsz.active()
         && var1.bqiqwgcwfiqfcqiznbm != null
         && !var1.bqiqwgcwfiqfcqiznbm.method_6128()
         && !var1.bqiqwgcwfiqfcqiznbm.method_24828()
         && bdmvtagzavpyabgrtov(var1.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174))
         && var0 != null
         && var0 == var1.bpojeqoydnkypuvbmdh();
   }

   public static boolean bziigdqomabhegwdmdh(class_1297 var0) {
      barmyywqevseuzkmjfd var1 = botqlxfrlbbnzvefcsr;
      if (!bclvscjiupdqljjgubw(var0)) {
         return false;
      } else {
         double var2 = Math.min(3.0, var1.bqiqwgcwfiqfcqiznbm.method_45325(class_5134.field_47759)) - 0.1;
         btaomodwytqnozbssan var4 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
         return var4 != var1 && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() != var1
            ? var4 == null
               && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null
               && bhlykzwhukwxffliqda.benumylyzzmtucdkghr(var0, var1.bqiqwgcwfiqfcqiznbm.method_36454(), var1.bqiqwgcwfiqfcqiznbm.method_36455(), var2)
            : var1.bvvjsfohvxmiundfxqx(var0, var2);
      }
   }

   public static boolean botfyukitwjxupepajb(class_1297 var0) {
      return bziigdqomabhegwdmdh(var0)
         && botqlxfrlbbnzvefcsr.bqiqwgcwfiqfcqiznbm.method_6047().method_31574(class_1802.field_49814)
         && class_9362.method_58659(botqlxfrlbbnzvefcsr.bqiqwgcwfiqfcqiznbm);
   }

   public static void bxjhsnyjtpyjapqaewa(class_1297 var0) {
      barmyywqevseuzkmjfd var1 = botqlxfrlbbnzvefcsr;
      if (var1 != null
         && var1.blnkycjhotsdbmeggss()
         && var0 != null
         && var1.bqiqwgcwfiqfcqiznbm == var1.bxlmatrogqhhngijwkl.field_1724
         && var1.bhlirdpwiycwfdxdtar == var1.bxlmatrogqhhngijwkl.field_1687
         && var1.bhfgilbabsdjgdizhdg()) {
         var1.bodictalecfnqokgywy.babahzfpygqcotfqyis(System.nanoTime());
         if (var1.bsimfogichjilmzebpj != null && var0 == var1.bsimfogichjilmzebpj.entity) {
            var1.bsimfogichjilmzebpj = null;
         }
      }

      if (var1 != null && var0 != null && var0 == var1.bpojeqoydnkypuvbmdh()) {
         var1.beppmhnazakghhpwses = true;
      }
   }

   private boolean bhfgilbabsdjgdizhdg() {
      return this.bxlmatrogqhhngijwkl.method_1562() != null && this.bxlmatrogqhhngijwkl.method_1562().method_48296() == this.bssjifcbliuubueddkh;
   }

   private boolean bumetjxytbbjfwhwhyp() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bqiqwgcwfiqfcqiznbm == this.bxlmatrogqhhngijwkl.field_1724
         && this.bhlirdpwiycwfdxdtar == this.bxlmatrogqhhngijwkl.field_1687
         && this.bhfgilbabsdjgdizhdg()) {
         int var1 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
         if (!this.behnxwqwkpcbruvlbwe.btktsyzjpevueiiqpxe(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1)) {
            this.behnxwqwkpcbruvlbwe.bupjcdexpmkvgzzrtxp();
            this.restorePending = false;
            return true;
         } else if (!bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.method_1562().method_48296()
         )) {
            this.restorePending = true;
            return false;
         } else {
            int var2 = this.behnxwqwkpcbruvlbwe.btewvctgzwuxdhjclwb(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1);
            this.restorePending = false;
            if (var2 >= 0 && var2 != var1) {
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var2);
               byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var2, "DiveSwap restore");
               bbcajhubpjjjivgrnqs.bzujzkwqutjsgvveokp("slot-restore-request", "slot=" + var2 + " owner=DiveSwap");
            }

            return true;
         }
      } else {
         this.behnxwqwkpcbruvlbwe.bupjcdexpmkvgzzrtxp();
         this.restorePending = false;
         return true;
      }
   }

   public static void bkqwcwztlxwclxcyymk() {
      barmyywqevseuzkmjfd var0 = botqlxfrlbbnzvefcsr;
      if (var0 != null && var0.bdtsnufgzuzaqvxivlt()) {
         if (!var0.blnkycjhotsdbmeggss() && !var0.bqiqwgcwfiqfcqiznbm.method_6128()) {
            var0.boionfdodfyjnvjyaid = false;
            var0.bodabpczduvejphnxlz = false;
         }

         boolean var1 = var0.bkdugaxewkiogvvvbsz.ready();
         if ((var0.bkdugaxewkiogvvvbsz.ready() || !var0.bkdugaxewkiogvvvbsz.active() && var0.restorePending) && var0.bumetjxytbbjfwhwhyp()) {
            if (var1) {
               var0.bcqywuzmenyznjjxyiu.bgwhwihbukxgcmfkmlw(var0.beuqaqueupjtqyqplpu, var0.bqiqwgcwfiqfcqiznbm.field_6012);
            }

            if (var1) {
               var0.bhoiqozaggwveqftkjy.bwwswgdsihsraidifkz();
            }

            var0.bkdugaxewkiogvvvbsz.bupjcdexpmkvgzzrtxp();
            bbcajhubpjjjivgrnqs.bzujzkwqutjsgvveokp("equip-boundary", "selection released after admitted boundary");
         }

         var0.bkegnveisqueexsdszo();
         var0.bhoiqozaggwveqftkjy
            .bgwhwihbukxgcmfkmlw(
               var0.bqiqwgcwfiqfcqiznbm.field_6012,
               bdmvtagzavpyabgrtov(var0.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174)),
               var0.bqiqwgcwfiqfcqiznbm.method_6128()
            );
         if (var0.blnkycjhotsdbmeggss()) {
            var0.brzcztchispnsmuvoqy
               .bkctflqpmnptkckehdv(
                  var0.bqiqwgcwfiqfcqiznbm.field_6012,
                  bdmvtagzavpyabgrtov(var0.bqiqwgcwfiqfcqiznbm.method_6118(class_1304.field_6174)),
                  var0.bqiqwgcwfiqfcqiznbm.method_6128(),
                  (int)var0.bmsqfntmurtwjggbedd.bhjfvyxsgudcgswdbor()
               );
         }
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1, String var2) {
      if (botqlxfrlbbnzvefcsr != null && byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(var2, "DiveSwap")) {
         botqlxfrlbbnzvefcsr.bkdugaxewkiogvvvbsz.bzkstwxwvmfnbzwwxya(var0, var1);
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1) {
      barmyywqevseuzkmjfd var2 = botqlxfrlbbnzvefcsr;
      if (var2 != null) {
         boolean var3 = var2.bkdugaxewkiogvvvbsz.admitted();
         var2.bkdugaxewkiogvvvbsz.bhxqotgssmnhsolyerz(var0, var1);
         if (!var3
            && var2.bkdugaxewkiogvvvbsz.admitted()
            && !var2.bkmphrgfrwafqgoxtzp
            && var2.blnkycjhotsdbmeggss()
            && var2.bqiqwgcwfiqfcqiznbm != null
            && var2.bxlmatrogqhhngijwkl.field_1724 == var2.bqiqwgcwfiqfcqiznbm
            && var2.bxlmatrogqhhngijwkl.field_1687 == var2.bhlirdpwiycwfdxdtar
            && var2.bhfgilbabsdjgdizhdg()) {
            var2.bodictalecfnqokgywy.bvjrjcqklrhztupvnrf();
         }

         if (!var3
            && var2.bkdugaxewkiogvvvbsz.admitted()
            && !var2.bkmphrgfrwafqgoxtzp
            && var2.blsimtfwasjhorrfvtq != null
            && var2.bqiqwgcwfiqfcqiznbm != null
            && var2.brzcztchispnsmuvoqy.bfavccthrmufurgxrfk() == var2.bxfvsutojykcbbsytkx
            && var2.bxlmatrogqhhngijwkl.field_1724 == var2.bqiqwgcwfiqfcqiznbm
            && var2.bxlmatrogqhhngijwkl.field_1687 != null
            && var2.bxlmatrogqhhngijwkl.field_1687 == var2.bhlirdpwiycwfdxdtar
            && var2.bhfgilbabsdjgdizhdg()) {
            var2.brzcztchispnsmuvoqy.bdyoawrbljahdmcyqqi(var2.bqiqwgcwfiqfcqiznbm.field_6012, true);
         }
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, boolean var1) {
      if (botqlxfrlbbnzvefcsr != null) {
         botqlxfrlbbnzvefcsr.bkdugaxewkiogvvvbsz.bsxubcxqdnuuobulofm(var0, var1);
      }
   }

   public static boolean btsodkwiuaumjqekjgx() {
      barmyywqevseuzkmjfd var0 = botqlxfrlbbnzvefcsr;
      return var0 != null && var0.bdtsnufgzuzaqvxivlt() && var0.bkdugaxewkiogvvvbsz.active();
   }

   public static boolean bjseptxjpxetfonkurj() {
      barmyywqevseuzkmjfd var0 = botqlxfrlbbnzvefcsr;
      if (var0 == null) {
         return false;
      } else {
         class_634 var1 = var0.bxlmatrogqhhngijwkl.method_1562();
         class_2535 var2 = var1 == null ? null : var1.method_48296();
         return bxrckdzvfxmnzjlcypm.bkctflqpmnptkckehdv(
            var0.bqiqwgcwfiqfcqiznbm,
            var0.bhlirdpwiycwfdxdtar,
            var0.bssjifcbliuubueddkh,
            var0.bxlmatrogqhhngijwkl.field_1724,
            var0.bxlmatrogqhhngijwkl.field_1687,
            var2,
            var0.bkdugaxewkiogvvvbsz
         );
      }
   }

   public static boolean bsqmmbcjctbuskzmnlp() {
      barmyywqevseuzkmjfd var0 = botqlxfrlbbnzvefcsr;
      if (var0 != null && var0.bxlmatrogqhhngijwkl.field_1724 != null) {
         class_634 var1 = var0.bxlmatrogqhhngijwkl.method_1562();
         class_2535 var2 = var1 == null ? null : var1.method_48296();
         return bxrckdzvfxmnzjlcypm.bkctflqpmnptkckehdv(
            var0.bqiqwgcwfiqfcqiznbm,
            var0.bhlirdpwiycwfdxdtar,
            var0.bssjifcbliuubueddkh,
            var0.bxlmatrogqhhngijwkl.field_1724,
            var0.bxlmatrogqhhngijwkl.field_1687,
            var2,
            var0.bkdugaxewkiogvvvbsz,
            var0.behnxwqwkpcbruvlbwe,
            var0.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
            var0.restorePending
         );
      } else {
         return false;
      }
   }

   public static boolean bzkstwxwvmfnbzwwxya(class_1657 var0) {
      barmyywqevseuzkmjfd var1 = botqlxfrlbbnzvefcsr;
      if (var1 == null || var0 != var1.bxlmatrogqhhngijwkl.field_1724 || !var1.bdtsnufgzuzaqvxivlt()) {
         return false;
      } else {
         return var1.bkdugaxewkiogvvvbsz.active()
            ? true
            : bcvjlemkkbiiycfguep.bgwhwihbukxgcmfkmlw(
               var1.blnkycjhotsdbmeggss(),
               var0.method_6047().method_7909() instanceof class_9362,
               var0.method_6128(),
               bdmvtagzavpyabgrtov(var0.method_6118(class_1304.field_6174)),
               false
            );
      }
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bdtsnufgzuzaqvxivlt()) {
         long var2 = System.nanoTime();
         class_4587 var4 = var1.matrices();
         class_4597 var5 = var1.consumers();
         if (var4 != null && var5 != null) {
            if (this.baeoghecprgjbneuvyd.bmwcsftxhkayxvxszyk()
               && this.bxyomvyejkungkrgnks != null
               && this.bxlmatrogqhhngijwkl.field_1687 != null
               && this.bxlmatrogqhhngijwkl.field_1687.method_8469(this.bxyomvyejkungkrgnks.id) instanceof class_1657 var6
               && var6 == this.bxyomvyejkungkrgnks.entity
               && var6.method_5667().equals(this.bxyomvyejkungkrgnks.uuid)
               && this.btktsyzjpevueiiqpxe(var6)
               && bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var6.method_5829())) {
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var4, var5, var6.method_5829(), -788535728, 1.5F);
            }
         }
      }
   }

   private final class benumylyzzmtucdkghr {
      private class_243 bfeijmrwwlyndpafaxn;
      private class_243 bynknblxmrrjfvpwtmk;
      private class_238 bpmsogbcdjhleerrnsb;
      private final bvqtxjyniwszgmmjxgl.benumylyzzmtucdkghr bxfvjcwzqazlivkurfm = new bvqtxjyniwszgmmjxgl.benumylyzzmtucdkghr(this::bzhfsndpilievxlatsf);

      boolean bskzrjfcvtzugwlbewp(int var1) {
         return this.bxfvjcwzqazlivkurfm.bskzrjfcvtzugwlbewp(var1);
      }

      private boolean bzhfsndpilievxlatsf() {
         if (this.bfeijmrwwlyndpafaxn == null) {
            this.bfeijmrwwlyndpafaxn = barmyywqevseuzkmjfd.this.bqiqwgcwfiqfcqiznbm.method_73189();
            this.bynknblxmrrjfvpwtmk = barmyywqevseuzkmjfd.this.bqiqwgcwfiqfcqiznbm.method_18798();
            this.bpmsogbcdjhleerrnsb = barmyywqevseuzkmjfd.this.bqiqwgcwfiqfcqiznbm.method_18377(class_4050.field_18076).method_30757(this.bfeijmrwwlyndpafaxn);
         }

         class_243 var1 = this.bfeijmrwwlyndpafaxn.method_1019(this.bynknblxmrrjfvpwtmk);
         if (barmyywqevseuzkmjfd.this.bxlmatrogqhhngijwkl.field_1687.method_22340(class_2338.method_49638(var1))
            && barmyywqevseuzkmjfd.this.bxlmatrogqhhngijwkl
               .field_1687
               .method_8587(barmyywqevseuzkmjfd.this.bqiqwgcwfiqfcqiznbm, this.bpmsogbcdjhleerrnsb.method_18804(this.bynknblxmrrjfvpwtmk))) {
            this.bpmsogbcdjhleerrnsb = this.bpmsogbcdjhleerrnsb.method_997(this.bynknblxmrrjfvpwtmk);
            this.bfeijmrwwlyndpafaxn = var1;
            this.bynknblxmrrjfvpwtmk = new class_243(
               this.bynknblxmrrjfvpwtmk.field_1352 * 0.91,
               (this.bynknblxmrrjfvpwtmk.field_1351 - barmyywqevseuzkmjfd.this.bqiqwgcwfiqfcqiznbm.method_56989()) * 0.98,
               this.bynknblxmrrjfvpwtmk.field_1350 * 0.91
            );
            return true;
         } else {
            return false;
         }
      }
   }

   private record bfxqezogxjgsojjjzvw(int id, UUID uuid, class_238 bounds, bosdmaisuxpyedaqqvy.bfxqezogxjgsojjjzvw receipt, class_1657 entity) {
      boolean motionTrusted() {
         return this.receipt != null && this.receipt.motionTrusted();
      }

      long ageNanos() {
         return this.receipt == null ? -1L : this.receipt.ageNanos();
      }
   }

   private record bkctflqpmnptkckehdv(class_1657 target, float yaw, float pitch) {
   }
}
