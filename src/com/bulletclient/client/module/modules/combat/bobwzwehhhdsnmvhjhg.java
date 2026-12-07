package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.balanpoilkqqzfqcwkg;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbqzlhkrjgxbleusvui;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bpzszimlumznoslvvnq;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import java.util.function.BooleanSupplier;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2535;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;

public class bobwzwehhhdsnmvhjhg extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bobwzwehhhdsnmvhjhg bsuiwnkgxotvrqaliue;
   private final balanpoilkqqzfqcwkg bvzhpeiolzhtmzacwbc = new balanpoilkqqzfqcwkg();
   private final bpzszimlumznoslvvnq bexdktivhsvouzjagxk = new bpzszimlumznoslvvnq();
   private final bwggljqxrjtwdzgzmrt bpaxhucotbnkhtddyrm = new bwggljqxrjtwdzgzmrt();
   private Object brrtufkqopvfwrapssa;
   private Object bcsayptmquteobpkgqc;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcxkvnskxeouykfwkxs;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjjormfsdravemefsps;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdhtvgxfhdhlsyqlnuu;
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bdyqipwhveigrumqbtf;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bxpqyruqxqzmvytsibv;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdqqsqzdogjsscdvxht;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxzncnjyheqxwnzkheq;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwjisxiirkfsqfhsqjn;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhbkbpwqletbwrkclih;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcwlpylawpxmbbjmlyn;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzqdoynecgbohosdqbm;

   @Override
   public String bzmveneirjkmrmmpmil() {
      return this.bdhtvgxfhdhlsyqlnuu.bmwcsftxhkayxvxszyk()
         ? bbqzlhkrjgxbleusvui.bkctflqpmnptkckehdv(this.bdyqipwhveigrumqbtf.bssqwvmfvyzmqkwuelc(), this.bdyqipwhveigrumqbtf.bvxiifkhmtbttqinsio(), "cps")
         : bbqzlhkrjgxbleusvui.bmxhdmsyyewusypwexs(this.bcxkvnskxeouykfwkxs.bhjfvyxsgudcgswdbor()) + "cps";
   }

   public bobwzwehhhdsnmvhjhg() {
      super(
         "FastPlace",
         "Repeats block placement while held; up to one action per client tick",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MOVEMENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      this.bcxkvnskxeouykfwkxs = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("CPS", 16.0, 1.0, 20.0, false, 0.5));
      this.bzqdoynecgbohosdqbm = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Scaffold Tick Pace", true));
      this.bdhtvgxfhdhlsyqlnuu = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Randomize", true));
      this.bdyqipwhveigrumqbtf = this.add(new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("CPS Range", 12.0, 16.0, 1.0, 20.0, false, 0.5));
      this.bxpqyruqxqzmvytsibv = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Timing Pattern", "Uniform", "Uniform", "Smooth"));
      this.bdqqsqzdogjsscdvxht = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Rhythm Drift", 25.0, 0.0, 100.0, true));
      this.bxzncnjyheqxwnzkheq = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Interval Jitter (ms)", 50.0, 0.0, 250.0, true));
      this.bwjisxiirkfsqfhsqjn = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Pause Chance", 0.0, 0.0, 10.0, false, 0.5));
      this.bhbkbpwqletbwrkclih = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Pause Length", 100.0, 50.0, 500.0, true));
      this.bcwlpylawpxmbbjmlyn = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Activation Delay", 0.0, 0.0, 300.0, true));
      this.bjjormfsdravemefsps = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("BlocksOnly", true));
      this.bcxkvnskxeouykfwkxs.benumylyzzmtucdkghr(() -> !this.bdhtvgxfhdhlsyqlnuu.bmwcsftxhkayxvxszyk());
      this.bdyqipwhveigrumqbtf.benumylyzzmtucdkghr(this.bdhtvgxfhdhlsyqlnuu::bmwcsftxhkayxvxszyk);
      this.bxpqyruqxqzmvytsibv.benumylyzzmtucdkghr(this.bdhtvgxfhdhlsyqlnuu::bmwcsftxhkayxvxszyk);
      this.bdqqsqzdogjsscdvxht
         .benumylyzzmtucdkghr(() -> this.bdhtvgxfhdhlsyqlnuu.bmwcsftxhkayxvxszyk() && this.bxpqyruqxqzmvytsibv.bzasaihdbjxonxhsoky("Smooth"));
      this.bxzncnjyheqxwnzkheq.benumylyzzmtucdkghr(this.bdhtvgxfhdhlsyqlnuu::bmwcsftxhkayxvxszyk);
      this.bwjisxiirkfsqfhsqjn.benumylyzzmtucdkghr(this.bdhtvgxfhdhlsyqlnuu::bmwcsftxhkayxvxszyk);
      this.bhbkbpwqletbwrkclih
         .benumylyzzmtucdkghr(() -> this.bdhtvgxfhdhlsyqlnuu.bmwcsftxhkayxvxszyk() && this.bwjisxiirkfsqfhsqjn.bhjfvyxsgudcgswdbor() > 0.0);
      bsuiwnkgxotvrqaliue = this;
   }

   public static bobwzwehhhdsnmvhjhg byfsgdxrollutceygtc() {
      return bsuiwnkgxotvrqaliue;
   }

   public static boolean benumylyzzmtucdkghr(Object var0, Object var1) {
      bobwzwehhhdsnmvhjhg var2 = bsuiwnkgxotvrqaliue;
      return var2 != null && var2.bpaxhucotbnkhtddyrm.btaomodwytqnozbssan(var0, var1);
   }

   public static void bxncoqjatpdqxpxgouc(Object var0) {
      bobwzwehhhdsnmvhjhg var1 = bsuiwnkgxotvrqaliue;
      if (var1 != null && var0 != null && var0 == var1.bxlmatrogqhhngijwkl.field_1724 && var1.bxlmatrogqhhngijwkl.field_1687 != null) {
         var1.bpaxhucotbnkhtddyrm.bowcxqfcmiqxuqqpbbc(var0, var1.bxlmatrogqhhngijwkl.field_1687);
      }
   }

   public boolean bnqwlbgtswoezrxufrb() {
      if (this.blnkycjhotsdbmeggss() && this.bkisukdeenfdijxpifs()) {
         if (this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3965 var1 && this.bhchzcpptyvoksmewkr(var1)) {
            this.bdnkcvznynblntyagif();
            if (this.bpaxhucotbnkhtddyrm.btaomodwytqnozbssan(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687)) {
               if (!this.bvzhpeiolzhtmzacwbc.bzczwtgioeqvyxrgpkr()) {
                  this.bvzhpeiolzhtmzacwbc.benumylyzzmtucdkghr(System.nanoTime(), this.bviaqbjsfofaonbfwma());
               }

               return true;
            } else if (!this.bvzhpeiolzhtmzacwbc.bzczwtgioeqvyxrgpkr()) {
               this.bvzhpeiolzhtmzacwbc.benumylyzzmtucdkghr(System.nanoTime(), this.bviaqbjsfofaonbfwma());
               this.bpaxhucotbnkhtddyrm.bowcxqfcmiqxuqqpbbc(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687);
               return false;
            } else {
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private class_1268 bbimxwcsblsqybbnfuv() {
      if (this.bxlmatrogqhhngijwkl.field_1724 == null) {
         return null;
      } else if (this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909() instanceof class_1747) {
         return class_1268.field_5808;
      } else {
         return this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_7909() instanceof class_1747 ? class_1268.field_5810 : null;
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (!this.bkisukdeenfdijxpifs()) {
         this.blnjkapbkadgcowcnuq();
      }
   }

   public void bhgyawpfqicykyedihl() {
      if (!this.blnkycjhotsdbmeggss()) {
         this.blnjkapbkadgcowcnuq();
      } else if (this.bkisukdeenfdijxpifs() && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3965 var1 && this.bhchzcpptyvoksmewkr(var1)) {
         this.bdnkcvznynblntyagif();
         if (!this.bpaxhucotbnkhtddyrm.btaomodwytqnozbssan(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687)) {
            if (this.bvzhpeiolzhtmzacwbc.bfxqezogxjgsojjjzvw(System.nanoTime(), this.bviaqbjsfofaonbfwma())) {
               this.bpaxhucotbnkhtddyrm.bowcxqfcmiqxuqqpbbc(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687);
               this.btktsyzjpevueiiqpxe(var1);
            }
         }
      } else {
         this.blnjkapbkadgcowcnuq();
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.blnjkapbkadgcowcnuq();
   }

   public boolean bchdnmirsukhmedafnc() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && !this.bxlmatrogqhhngijwkl.field_1761.method_2923()
         && !bpwzdcruzbvwmflizif();
   }

   public boolean bkctflqpmnptkckehdv(class_3965 var1, BooleanSupplier var2) {
      return this.bkctflqpmnptkckehdv(
         var1, this.bxlmatrogqhhngijwkl.field_1724 == null ? Integer.MIN_VALUE : this.bxlmatrogqhhngijwkl.field_1724.field_6012, var2
      );
   }

   public boolean bkctflqpmnptkckehdv(class_3965 var1, int var2, BooleanSupplier var3) {
      if (this.bchdnmirsukhmedafnc()
         && var1 != null
         && var3.getAsBoolean()
         && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909() instanceof class_1747
         && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_45435(this.bxlmatrogqhhngijwkl.field_1687.method_45162())
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var2)
         && !this.bpaxhucotbnkhtddyrm.btaomodwytqnozbssan(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687)) {
         class_2535 var4 = this.bxlmatrogqhhngijwkl.method_1562().method_48296();
         if ((
               this.bzqdoynecgbohosdqbm.bmwcsftxhkayxvxszyk()
                  || this.bexdktivhsvouzjagxk
                     .bkctflqpmnptkckehdv(
                        this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var4, System.nanoTime(), this.bviaqbjsfofaonbfwma()
                     )
            )
            && var3.getAsBoolean()
            && bbcajhubpjjjivgrnqs.bgrghgjujnnndswdext()) {
            if (this.bzqdoynecgbohosdqbm.bmwcsftxhkayxvxszyk()) {
               this.bexdktivhsvouzjagxk.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var4, System.nanoTime());
            }

            this.bpaxhucotbnkhtddyrm.bowcxqfcmiqxuqqpbbc(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687);
            if (this.bxlmatrogqhhngijwkl.field_1761.method_2896(this.bxlmatrogqhhngijwkl.field_1724, class_1268.field_5808, var1) instanceof class_9860 var6
               && var6.comp_2909() == class_9861.field_52427) {
               this.bxlmatrogqhhngijwkl.field_1724.method_6104(class_1268.field_5808);
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void bbuczoviumwryvomuvj() {
      this.bexdktivhsvouzjagxk.bobwzwehhhdsnmvhjhg();
   }

   public void btcomddewgavktaujnq() {
      class_634 var1 = this.bxlmatrogqhhngijwkl.method_1562();
      this.bexdktivhsvouzjagxk
         .bxdqzobyltkxlokvcvp(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1 == null ? null : var1.method_48296());
   }

   private boolean bkisukdeenfdijxpifs() {
      com.bulletclient.client.module.modules.movement.bvvjsfohvxmiundfxqx var1 = com.bulletclient.client.module.modules.movement.bvvjsfohvxmiundfxqx.bnfzgyepmwkfytncqnv();
      return var1 != null && var1.bnqwlbgtswoezrxufrb()
         ? false
         : this.bxlmatrogqhhngijwkl.field_1724 != null
            && this.bxlmatrogqhhngijwkl.field_1687 != null
            && this.bxlmatrogqhhngijwkl.field_1761 != null
            && this.bxlmatrogqhhngijwkl.field_1755 == null
            && this.bxlmatrogqhhngijwkl.method_1569()
            && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
            && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
            && !bpwzdcruzbvwmflizif()
            && this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
            && !this.bxlmatrogqhhngijwkl.field_1761.method_2923()
            && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
            && (!this.bjjormfsdravemefsps.bmwcsftxhkayxvxszyk() || this.bbimxwcsblsqybbnfuv() != null);
   }

   private void bdnkcvznynblntyagif() {
      if (this.brrtufkqopvfwrapssa != this.bxlmatrogqhhngijwkl.field_1724 || this.bcsayptmquteobpkgqc != this.bxlmatrogqhhngijwkl.field_1687) {
         this.blnjkapbkadgcowcnuq();
         this.brrtufkqopvfwrapssa = this.bxlmatrogqhhngijwkl.field_1724;
         this.bcsayptmquteobpkgqc = this.bxlmatrogqhhngijwkl.field_1687;
      }
   }

   private void blnjkapbkadgcowcnuq() {
      this.bvzhpeiolzhtmzacwbc.bobwzwehhhdsnmvhjhg();
      this.brrtufkqopvfwrapssa = this.bcsayptmquteobpkgqc = null;
   }

   private boolean bhchzcpptyvoksmewkr(class_3965 var1) {
      class_2338 var2 = var1.method_17777();
      class_2680 var3 = this.bxlmatrogqhhngijwkl.field_1687.method_8320(var2);
      return !var3.method_26215() && var3.method_26227().method_15769() ? this.bxlmatrogqhhngijwkl.field_1724.method_56093(var2, -0.5) : false;
   }

   private void btktsyzjpevueiiqpxe(class_3965 var1) {
      for (class_1268 var5 : class_1268.values()) {
         class_1799 var6 = this.bxlmatrogqhhngijwkl.field_1724.method_5998(var5);
         if (var6.method_45435(this.bxlmatrogqhhngijwkl.field_1687.method_45162())) {
            class_1269 var7 = this.bxlmatrogqhhngijwkl.field_1761.method_2896(this.bxlmatrogqhhngijwkl.field_1724, var5, var1);
            if (var7.method_23665()) {
               if (var7 instanceof class_9860 var8 && var8.comp_2909() == class_9861.field_52427) {
                  this.bxlmatrogqhhngijwkl.field_1724.method_6104(var5);
               }

               return;
            }
         }
      }
   }

   private balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv bviaqbjsfofaonbfwma() {
      return new balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv(
         this.bdhtvgxfhdhlsyqlnuu.bmwcsftxhkayxvxszyk() ? this.bdyqipwhveigrumqbtf.bssqwvmfvyzmqkwuelc() : this.bcxkvnskxeouykfwkxs.bhjfvyxsgudcgswdbor(),
         this.bdhtvgxfhdhlsyqlnuu.bmwcsftxhkayxvxszyk() ? this.bdyqipwhveigrumqbtf.bvxiifkhmtbttqinsio() : this.bcxkvnskxeouykfwkxs.bhjfvyxsgudcgswdbor(),
         this.bdhtvgxfhdhlsyqlnuu.bmwcsftxhkayxvxszyk(),
         this.bxpqyruqxqzmvytsibv.bzasaihdbjxonxhsoky("Smooth"),
         this.bdqqsqzdogjsscdvxht.bhjfvyxsgudcgswdbor(),
         this.bwjisxiirkfsqfhsqjn.bhjfvyxsgudcgswdbor(),
         (long)(this.bhbkbpwqletbwrkclih.bhjfvyxsgudcgswdbor() * 1000000.0),
         (long)(this.bcwlpylawpxmbbjmlyn.bhjfvyxsgudcgswdbor() * 1000000.0),
         (long)(this.bxzncnjyheqxwnzkheq.bhjfvyxsgudcgswdbor() * 1000000.0)
      );
   }

   private static boolean bpwzdcruzbvwmflizif() {
      return bcagoqqwlnidbzurbkg("AutoCrystal")
         || bcagoqqwlnidbzurbkg("AnchorMacro")
         || bcagoqqwlnidbzurbkg("SafeAnchor")
         || bcagoqqwlnidbzurbkg("WindChargeJump")
         || bcagoqqwlnidbzurbkg("Freecam");
   }

   private static boolean bcagoqqwlnidbzurbkg(String var0) {
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bxdxhihvtwqgjhczqsu(var0);
      return var1 != null && var1.blnkycjhotsdbmeggss();
   }
}
