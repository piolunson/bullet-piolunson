package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import java.util.Random;
import net.minecraft.class_12123;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_3675;
import net.minecraft.class_9334;
import net.minecraft.class_12123.class_12124;
import net.minecraft.class_3675.class_306;

public class brjmflnnuwtobramjjj extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static brjmflnnuwtobramjjj baseynrcjykxrzlsalo;
   private final Random bqlnihpwedwbrdrqqgw = new Random();
   private boolean bnzlwijxnceveuxkfxc;
   private int bzbjoxsksylgbyyyhqr;
   private int biulefwsvtfghfoiikt;
   private int bkdughdddoavqyueddr = -1;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmtuabzqsnpovjiyunp = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 5.0, 2.0, 10.0, false, 0.25)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byauzsavxylnpdmxbpm = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Angle", 35.0, 5.0, 90.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvfygnxzznplrnpyoif = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Target Players", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw biyvgxdtzxnajoigfle = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Target Mobs", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpoxcshlygnygtzayjo = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Require Sprint", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgxkjlgivhfiigswedc = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Speed Margin", 0.8, 0.1, 1.5, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bckgujetiylksqewlki = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Extra Hold", 2.0, 0.0, 10.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkzyouxjxciljojzlkp = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Re-arm Delay", 4.0, 0.0, 40.0, true)
   );

   public brjmflnnuwtobramjjj() {
      super(
         "SpearLunge",
         "Starts a spear lunge by holding the vanilla use key",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      baseynrcjykxrzlsalo = this;
   }

   public static brjmflnnuwtobramjjj badwqfassvbyyzxhwmw() {
      return baseynrcjykxrzlsalo;
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      if (this.bxlmatrogqhhngijwkl.field_1724 == null) {
         return null;
      } else if (bylqppvrivjcegolaag(this.bxlmatrogqhhngijwkl.field_1724.method_6047()) == null) {
         return "no kinetic weapon in hand";
      } else if (this.bnzlwijxnceveuxkfxc) {
         return "lunging";
      } else {
         return this.biulefwsvtfghfoiikt > 0 ? "re-arming" : "ready";
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bekojfbgwtaepmklxhk();
      this.biulefwsvtfghfoiikt = 0;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1755 == null) {
         class_1799 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
         class_12123 var2 = bylqppvrivjcegolaag(var1);
         if (var2 == null) {
            this.bekojfbgwtaepmklxhk();
         } else if (this.bnzlwijxnceveuxkfxc) {
            this.bzbjoxsksylgbyyyhqr--;
            boolean var4 = this.bkdughdddoavqyueddr >= 0 && this.bxlmatrogqhhngijwkl.field_1687.method_8469(this.bkdughdddoavqyueddr) == null;
            if (this.bzbjoxsksylgbyyyhqr <= 0 || var4 || !this.bxlmatrogqhhngijwkl.field_1724.method_6115()) {
               this.bekojfbgwtaepmklxhk();
               this.biulefwsvtfghfoiikt = (int)this.bkzyouxjxciljojzlkp.bhjfvyxsgudcgswdbor() + this.bqlnihpwedwbrdrqqgw.nextInt(3);
            }
         } else if (this.biulefwsvtfghfoiikt > 0) {
            this.biulefwsvtfghfoiikt--;
         } else if (!this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434() && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()) {
            if (!this.bpoxcshlygnygtzayjo.bmwcsftxhkayxvxszyk() || this.bxlmatrogqhhngijwkl.field_1724.method_5624()) {
               if (this.bkctflqpmnptkckehdv(var2)) {
                  class_1297 var3 = this.blabnxjforiljoteofi();
                  if (var3 != null) {
                     this.bkctflqpmnptkckehdv(var2, var3);
                  }
               }
            }
         }
      } else {
         this.bekojfbgwtaepmklxhk();
      }
   }

   private static class_12123 bylqppvrivjcegolaag(class_1799 var0) {
      return var0 != null && !var0.method_7960() ? (class_12123)var0.method_58694(class_9334.field_63632) : null;
   }

   private boolean bkctflqpmnptkckehdv(class_12123 var1) {
      float var2 = (Float)var1.comp_4960().map(class_12124::comp_4966).orElse(0.0F);
      if (var2 <= 0.0F) {
         return true;
      } else {
         double var3 = class_12123.method_75229(this.bxlmatrogqhhngijwkl.field_1724).method_1033();
         return var3 >= var2 * this.bgxkjlgivhfiigswedc.bhjfvyxsgudcgswdbor();
      }
   }

   private class_1297 blabnxjforiljoteofi() {
      class_243 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
      class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_5720();
      double var3 = this.bmtuabzqsnpovjiyunp.bhjfvyxsgudcgswdbor();
      double var5 = Math.cos(Math.toRadians(this.byauzsavxylnpdmxbpm.bhjfvyxsgudcgswdbor()));
      class_1309 var7 = null;
      double var8 = Double.MAX_VALUE;

      for (class_1297 var11 : this.bxlmatrogqhhngijwkl.field_1687.method_18112()) {
         if (var11 instanceof class_1309 var12
            && var12 != this.bxlmatrogqhhngijwkl.field_1724
            && var12.method_5805()
            && !var12.method_7325()
            && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var12)
            && (var12 instanceof class_1657 ? this.bvfygnxzznplrnpyoif.bmwcsftxhkayxvxszyk() : this.biyvgxdtzxnajoigfle.bmwcsftxhkayxvxszyk())) {
            class_243 var13 = var12.method_5829().method_1005().method_1020(var1);
            double var14 = var13.method_1033();
            if (!(var14 > var3) && !(var14 < 1.0E-4) && !(var13.method_1021(1.0 / var14).method_1026(var2) < var5) && var14 < var8) {
               var8 = var14;
               var7 = var12;
            }
         }
      }

      return var7;
   }

   private void bkctflqpmnptkckehdv(class_12123 var1, class_1297 var2) {
      class_306 var3 = this.bgfqmtxiaubztzmriek();
      if (var3 != null) {
         class_304.method_1420(var3);
         class_304.method_1416(var3, true);
         this.bnzlwijxnceveuxkfxc = true;
         this.bkdughdddoavqyueddr = var2.method_5628();
         this.bzbjoxsksylgbyyyhqr = Math.max(
            1, var1.method_75228() + (int)this.bckgujetiylksqewlki.bhjfvyxsgudcgswdbor() + (this.bqlnihpwedwbrdrqqgw.nextInt(3) - 1)
         );
      }
   }

   private void bekojfbgwtaepmklxhk() {
      if (this.bnzlwijxnceveuxkfxc) {
         this.bnzlwijxnceveuxkfxc = false;
         this.bzbjoxsksylgbyyyhqr = 0;
         this.bkdughdddoavqyueddr = -1;
         class_306 var1 = this.bgfqmtxiaubztzmriek();
         if (var1 != null) {
            class_304.method_1416(var1, false);
         }
      }
   }

   private class_306 bgfqmtxiaubztzmriek() {
      if (this.bxlmatrogqhhngijwkl.field_1690 != null && this.bxlmatrogqhhngijwkl.field_1690.field_1904 != null) {
         class_306 var1 = ((KeyMappingAccessor)this.bxlmatrogqhhngijwkl.field_1690.field_1904).getKey();
         return var1 != null && !var1.equals(class_3675.field_16237) ? var1 : null;
      } else {
         return null;
      }
   }
}
