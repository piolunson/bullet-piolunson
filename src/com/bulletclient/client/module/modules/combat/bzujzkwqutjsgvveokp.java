package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.JumpResetEntityAccessor;
import com.bulletclient.client.mixin.LivingEntityAccessor;
import com.bulletclient.client.util.bmwcsftxhkayxvxszyk;
import java.util.Locale;
import java.util.Random;
import net.minecraft.class_10185;
import net.minecraft.class_1282;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_8111;

public class bzujzkwqutjsgvveokp extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bzujzkwqutjsgvveokp bxqfvzmycmxrbmljegc;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjwsmbgtsvumzxlghis = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Chance", 100.0, 0.0, 100.0, true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw blhslmpueihbeyxeqbf = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Targets", "Players", "Players", "Living")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxmggqplyvxurqxhhye = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Cooldown Ticks", 4.0, 1.0, 10.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvsrsbxwseagvdixsoh = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Min Knockback", 0.08, 0.02, 0.35, false, 0.01)
   );
   private final bmwcsftxhkayxvxszyk boxsdkdrwrgnczklwic = new bmwcsftxhkayxvxszyk();
   private final Random bkbppwnxumcqusamrqn = new Random();
   private class_746 bourprkffrprzjomcos;
   private class_638 bzelbzfyyfqpeyocbcu;
   private Object bmvzrzkeketbzabjbig;
   private Object bprszlvecxczsczcycx;
   private long byymdvjxlullgekcxkp;

   public bzujzkwqutjsgvveokp() {
      super(
         "JumpReset",
         "One native grounded jump after fresh melee knockback",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      bxqfvzmycmxrbmljegc = this;
   }

   public static bzujzkwqutjsgvveokp byhqcxvpxogaveiinnb() {
      return bxqfvzmycmxrbmljegc;
   }

   public boolean bddgyvvhbsumknsavhh() {
      class_634 var1 = this.bxlmatrogqhhngijwkl.method_1562();
      class_2535 var2 = var1 == null ? null : var1.method_48296();
      return this.blnkycjhotsdbmeggss()
            && this.bxlmatrogqhhngijwkl.field_1724 != null
            && this.bxlmatrogqhhngijwkl.field_1687 != null
            && this.bxlmatrogqhhngijwkl.field_1724 == this.bourprkffrprzjomcos
            && this.bxlmatrogqhhngijwkl.field_1687 == this.bzelbzfyyfqpeyocbcu
            && var1 != null
            && var1 == this.bmvzrzkeketbzabjbig
            && var2 != null
            && var2 == this.bprszlvecxczsczcycx
            && this.bxlmatrogqhhngijwkl.field_1755 == null
            && this.bxlmatrogqhhngijwkl.method_1569()
            && !this.bxlmatrogqhhngijwkl.method_1493()
         ? this.boxsdkdrwrgnczklwic.bowcxqfcmiqxuqqpbbc(this.bxlmatrogqhhngijwkl.field_1724.field_6012, System.nanoTime())
            || this.boxsdkdrwrgnczklwic.bkbpqntxdpwqeeamyio(this.bxlmatrogqhhngijwkl.field_1724.field_6012)
         : false;
   }

   public void bxdqzobyltkxlokvcvp(Object var1) {
      if (var1 != null && var1 == this.bxlmatrogqhhngijwkl.method_1562()) {
         class_746 var2 = this.bzfwwvfetwufcnvuxve();
         if (var2 != null) {
            bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv var3 = this.barmyywqevseuzkmjfd(var2);
            if (var3 != null) {
               this.boxsdkdrwrgnczklwic.bkctflqpmnptkckehdv(var3);
            } else if (this.bljnvknsytafxjacgjp()) {
               this.boxsdkdrwrgnczklwic.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.EXTERNAL_OWNER);
            } else {
               class_243 var4 = var2.method_18798();
               this.boxsdkdrwrgnczklwic
                  .bkctflqpmnptkckehdv(var2.field_6012, System.nanoTime(), var4.method_37267(), this.bvsrsbxwseagvdixsoh.bhjfvyxsgudcgswdbor());
            }
         }
      }
   }

   public void bkctflqpmnptkckehdv(Object var1, class_1282 var2) {
      if (var1 != null && var1 == this.bxlmatrogqhhngijwkl.method_1562()) {
         class_746 var3 = this.bzfwwvfetwufcnvuxve();
         if (var3 != null) {
            if (!this.bkctflqpmnptkckehdv(var2, var3)) {
               this.boxsdkdrwrgnczklwic.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.IRRELEVANT_DAMAGE);
            } else {
               bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv var4 = this.barmyywqevseuzkmjfd(var3);
               if (var4 != null) {
                  this.boxsdkdrwrgnczklwic.bkctflqpmnptkckehdv(var4);
               } else if (this.bljnvknsytafxjacgjp()) {
                  this.boxsdkdrwrgnczklwic.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.EXTERNAL_OWNER);
               } else {
                  bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv var5 = this.boxsdkdrwrgnczklwic.btaomodwytqnozbssan(var3.field_6012, System.nanoTime());
                  if ((var5 == bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.WAITING_MOTION || var5 == bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.PENDING)
                     && this.bkbppwnxumcqusamrqn.nextInt(100) >= Math.clamp(this.bjwsmbgtsvumzxlghis.bgchnprwtirmjdwzuhn(), 0, 100)) {
                     this.boxsdkdrwrgnczklwic.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.CHANCE_REJECTED);
                  }
               }
            }
         }
      }
   }

   public class_10185 bkctflqpmnptkckehdv(class_10185 var1) {
      if (var1 == null) {
         return null;
      } else {
         class_746 var2 = this.bzfwwvfetwufcnvuxve();
         if (var2 == null) {
            return var1;
         } else {
            bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv var3 = this.barmyywqevseuzkmjfd(var2);
            boolean var4 = this.bljnvknsytafxjacgjp();
            if (var3 != null) {
               this.boxsdkdrwrgnczklwic.bkctflqpmnptkckehdv(var3);
            }

            if (!this.boxsdkdrwrgnczklwic
               .bkctflqpmnptkckehdv(var2.field_6012, System.nanoTime(), var1.comp_3163(), var3 == null, var4, this.bxmggqplyvxurqxhhye.bgchnprwtirmjdwzuhn())) {
               return var1;
            } else {
               this.byymdvjxlullgekcxkp++;
               return new class_10185(var1.comp_3159(), var1.comp_3160(), var1.comp_3161(), var1.comp_3162(), true, var1.comp_3164(), var1.comp_3165());
            }
         }
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      class_746 var1 = this.bzfwwvfetwufcnvuxve();
      if (var1 != null) {
         bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv var2 = this.barmyywqevseuzkmjfd(var1);
         if (var2 != null) {
            this.boxsdkdrwrgnczklwic.bkctflqpmnptkckehdv(var2);
         } else if (this.bljnvknsytafxjacgjp()) {
            this.boxsdkdrwrgnczklwic.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.EXTERNAL_OWNER);
         } else {
            this.boxsdkdrwrgnczklwic.bowcxqfcmiqxuqqpbbc(var1.field_6012, System.nanoTime());
         }
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.btewvctgzwuxdhjclwb();
      this.byymdvjxlullgekcxkp = 0L;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.btewvctgzwuxdhjclwb();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return "Jump inputs "
         + this.byymdvjxlullgekcxkp
         + " | "
         + this.boxsdkdrwrgnczklwic.blfyxynyhrtklpsjyij().name().replace('_', ' ').toLowerCase(Locale.ROOT);
   }

   private class_746 bzfwwvfetwufcnvuxve() {
      class_634 var1 = this.bxlmatrogqhhngijwkl.method_1562();
      class_2535 var2 = var1 == null ? null : var1.method_48296();
      if (this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && var1 != null
         && var2 != null) {
         if (this.bxlmatrogqhhngijwkl.field_1724 != this.bourprkffrprzjomcos
            || this.bxlmatrogqhhngijwkl.field_1687 != this.bzelbzfyyfqpeyocbcu
            || var1 != this.bmvzrzkeketbzabjbig
            || var2 != this.bprszlvecxczsczcycx) {
            this.boxsdkdrwrgnczklwic.bobwzwehhhdsnmvhjhg();
            this.bourprkffrprzjomcos = this.bxlmatrogqhhngijwkl.field_1724;
            this.bzelbzfyyfqpeyocbcu = this.bxlmatrogqhhngijwkl.field_1687;
            this.bmvzrzkeketbzabjbig = var1;
            this.bprszlvecxczsczcycx = var2;
         }

         if (this.bxlmatrogqhhngijwkl.field_1755 == null && !this.bxlmatrogqhhngijwkl.method_1493() && this.bxlmatrogqhhngijwkl.method_1569()) {
            com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var3 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
            if (var3 != null && var3.blnkycjhotsdbmeggss()) {
               this.boxsdkdrwrgnczklwic.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.EXTERNAL_OWNER);
               return null;
            } else {
               return this.bourprkffrprzjomcos;
            }
         } else {
            this.boxsdkdrwrgnczklwic.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.UNSAFE);
            return null;
         }
      } else {
         this.btewvctgzwuxdhjclwb();
         return null;
      }
   }

   private bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv barmyywqevseuzkmjfd(class_746 var1) {
      if (!var1.method_5805()
         || var1.method_29504()
         || var1.method_7325()
         || var1.method_6113()
         || var1.method_31549().field_7479
         || var1.method_6128()
         || var1.method_6123()
         || var1.method_5765()
         || var1.method_5799()
         || var1.method_5771()
         || var1.method_6101()
         || var1.method_6059(class_1294.field_5902)
         || var1.method_6059(class_1294.field_5906)) {
         return bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.UNSAFE;
      } else if (!var1.method_24828()) {
         return bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.AIRBORNE;
      } else {
         class_243 var2 = var1.method_18798();
         if (Double.isFinite(var2.field_1352) && Double.isFinite(var2.field_1351) && Double.isFinite(var2.field_1350)) {
            JumpResetEntityAccessor var3 = (JumpResetEntityAccessor)var1;
            float var4 = ((LivingEntityAccessor)var1).bullet$getJumpPower();
            int var5 = var3.bullet$getJumpDelay();
            return var5 >= 0
                  && var5 <= 1
                  && !var3.bullet$isImmobile()
                  && Float.isFinite(var4)
                  && !(var4 <= 1.0E-5F)
                  && this.bxlmatrogqhhngijwkl.field_1687.method_8587(var1, var1.method_5829().method_1012(0.0, Math.min(var4, 0.6), 0.0))
               ? null
               : bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.UNSAFE;
         } else {
            return bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.INVALID_MOTION;
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(class_1282 var1, class_746 var2) {
      if (var1 != null && var1.method_60489()) {
         class_1297 var3 = var1.method_5529();
         if (!(var3 instanceof class_1309) || var3 == var2 || !var3.method_5805()) {
            return false;
         } else {
            return "Players".equals(this.blhslmpueihbeyxeqbf.bftnhtyrririhlmzfns()) && !(var3 instanceof class_1657)
               ? false
               : var1.method_49708(class_8111.field_42320)
                  || var1.method_49708(class_8111.field_52431)
                  || var1.method_49708(class_8111.field_63287)
                  || var1.method_49708(class_8111.field_42360)
                  || var1.method_49708(class_8111.field_42319);
         }
      } else {
         return false;
      }
   }

   private boolean bljnvknsytafxjacgjp() {
      bfxqezogxjgsojjjzvw var1 = bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
      if (var1 != null && var1.bddgyvvhbsumknsavhh()) {
         return true;
      } else {
         com.bulletclient.client.module.modules.movement.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.movement.brtrqdjaojhkiehriqq.blhftfkoyvpmlpiwwnd();
         if (var2 != null && var2.blnkycjhotsdbmeggss() && var2.bddgyvvhbsumknsavhh()) {
            return true;
         } else {
            com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv var3 = com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv.bowsysslbojelijzbkj();
            if (var3 != null && var3.bokmuatvkkcujorshaq()) {
               return true;
            } else {
               bsnsgoscledcgljnroo var4 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
               if (var4 == null || !var4.buwzispvqkjblldhina() && !var4.bokmuatvkkcujorshaq()) {
                  bqvfnbleutdmpguxhqn var5 = bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
                  return var5 != null && var5.blnkycjhotsdbmeggss() && var5.bsgjhcgcrotdlheiueq();
               } else {
                  return true;
               }
            }
         }
      }
   }

   private void btewvctgzwuxdhjclwb() {
      this.boxsdkdrwrgnczklwic.bobwzwehhhdsnmvhjhg();
      this.bourprkffrprzjomcos = null;
      this.bzelbzfyyfqpeyocbcu = null;
      this.bmvzrzkeketbzabjbig = null;
      this.bprszlvecxczsczcycx = null;
   }
}
