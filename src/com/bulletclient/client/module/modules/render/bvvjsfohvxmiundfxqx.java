package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.buildzptucejjuytrjl;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import java.util.Arrays;
import net.minecraft.class_10192;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_3966;
import net.minecraft.class_9334;

public final class bvvjsfohvxmiundfxqx extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final class_1304[] bcgqhqazobdcvzjqofk = new class_1304[]{
      class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166
   };
   private static final String[] bbtzoxxysuvdaobiods = new String[]{"helmet", "chest", "leggings", "boots"};
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btzgljvbrariekllekj;
   private final com.bulletclient.client.util.biwzzcptwarlwsbpttu bkvhktikxkyzwialcpq = new com.bulletclient.client.util.biwzzcptwarlwsbpttu();
   private final bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv bxhhrhmgslzbthocysi = new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv();
   private final bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv bzqhpltucejtavbjmcu = new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv();
   private final Object bnvmbdqwzlzmrhhgjpz = new Object();
   private final Object bnlrlfolvnhqpqleaer = new Object();
   private class_1657 beqjxajzocwitvocjye;

   public bvvjsfohvxmiundfxqx() {
      super(
         "ArmorAlert",
         "Local low-durability warnings for your armor and crosshair target.",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.ESP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.btzgljvbrariekllekj = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Threshold", 20.0, 1.0, 95.0, true));
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bnqzpnptqapaitarjbr();
      this.bahraerkqpwqtvjctou();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bnqzpnptqapaitarjbr();
   }

   public void bahraerkqpwqtvjctou() {
      boolean var1 = this.blnkycjhotsdbmeggss();
      if (this.bkvhktikxkyzwialcpq
         .bkctflqpmnptkckehdv(
            var1 ? this.bxlmatrogqhhngijwkl.field_1687 : null,
            var1 ? this.bxlmatrogqhhngijwkl.method_1562() : null,
            var1 ? this.bxlmatrogqhhngijwkl.field_1724 : null
         )) {
         this.bxuxvaetofitkvimkve();
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bahraerkqpwqtvjctou();
      if (this.bkvhktikxkyzwialcpq.bsmtpduhnxcfocumwen()) {
         long var1 = System.nanoTime();
         if (this.bxlmatrogqhhngijwkl.field_1724.method_5805() && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()) {
            class_1657 var3 = this.bipmfgdatvqyvvyfhjy();
            if (var3 != this.beqjxajzocwitvocjye) {
               this.beqjxajzocwitvocjye = var3;
               this.bzqhpltucejtavbjmcu.bupjcdexpmkvgzzrtxp();
               buildzptucejjuytrjl.bsnsgoscledcgljnroo(this.bnlrlfolvnhqpqleaer);
            }

            com.bulletclient.client.util.biwzzcptwarlwsbpttu.benumylyzzmtucdkghr var4 = this.bkvhktikxkyzwialcpq
               .bkctflqpmnptkckehdv(
                  this.bxhhrhmgslzbthocysi.bgqurtxjxahwllrsdlj(this.bxlmatrogqhhngijwkl.field_1724),
                  var3,
                  var3 == null ? null : this.bzqhpltucejtavbjmcu.bgqurtxjxahwllrsdlj(var3),
                  this.btzgljvbrariekllekj.bhjfvyxsgudcgswdbor(),
                  var1
               );
            this.bkctflqpmnptkckehdv(this.bnvmbdqwzlzmrhhgjpz, "Your armor", var4.own(), 15309682);
            if (var3 != null) {
               this.bkctflqpmnptkckehdv(this.bnlrlfolvnhqpqleaer, var3.method_5477().getString() + "'s armor", var4.target(), 7519190);
            }
         } else {
            this.bxuxvaetofitkvimkve();
            this.bkvhktikxkyzwialcpq.bkctflqpmnptkckehdv(null, null, null, this.btzgljvbrariekllekj.bhjfvyxsgudcgswdbor(), var1);
         }
      }
   }

   private class_1657 bipmfgdatvqyvvyfhjy() {
      if (!(this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var1 && var1.method_17782() instanceof class_1657 var2)) {
         return null;
      } else {
         return var2 != this.bxlmatrogqhhngijwkl.field_1724
               && var2.method_5805()
               && !var2.method_31481()
               && !var2.method_7325()
               && !var2.method_5767()
               && var2.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
               && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var2)
               && this.bxlmatrogqhhngijwkl.field_1724.method_6057(var2)
            ? var2
            : null;
      }
   }

   private void bkctflqpmnptkckehdv(Object var1, String var2, com.bulletclient.client.util.biwzzcptwarlwsbpttu.bkctflqpmnptkckehdv var3, int var4) {
      if (var3.present()) {
         StringBuilder var5 = new StringBuilder();

         for (int var6 = 0; var6 < bbtzoxxysuvdaobiods.length; var6++) {
            if ((var3.slotMask() & 1 << var6) != 0) {
               if (!var5.isEmpty()) {
                  var5.append(", ");
               }

               var5.append(bbtzoxxysuvdaobiods[var6]);
            }
         }

         String var7 = var2 + " low: " + var5 + " (lowest " + var3.minimumPercent() + "%).";
         this.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470("[ArmorAlert] " + var7), false);
         buildzptucejjuytrjl.bkctflqpmnptkckehdv(var1, "ArmorAlert", var7, var4);
      }
   }

   private void bnqzpnptqapaitarjbr() {
      this.bkvhktikxkyzwialcpq.bobwzwehhhdsnmvhjhg();
      this.bxuxvaetofitkvimkve();
   }

   private void bxuxvaetofitkvimkve() {
      this.bxhhrhmgslzbthocysi.bupjcdexpmkvgzzrtxp();
      this.bzqhpltucejtavbjmcu.bupjcdexpmkvgzzrtxp();
      this.beqjxajzocwitvocjye = null;
      buildzptucejjuytrjl.bsnsgoscledcgljnroo(this.bnvmbdqwzlzmrhhgjpz);
      buildzptucejjuytrjl.bsnsgoscledcgljnroo(this.bnlrlfolvnhqpqleaer);
   }

   private static final class bkctflqpmnptkckehdv {
      private final class_1799[] bdsmaoqtspsglqlgwrd = new class_1799[4];
      private final Object[] bvtgipbdsctjcixvwxp = new Object[4];

      void bupjcdexpmkvgzzrtxp() {
         Arrays.fill(this.bdsmaoqtspsglqlgwrd, null);
         Arrays.fill(this.bvtgipbdsctjcixvwxp, null);
      }

      com.bulletclient.client.util.biwzzcptwarlwsbpttu.bfxqezogxjgsojjjzvw[] bgqurtxjxahwllrsdlj(class_1657 var1) {
         com.bulletclient.client.util.biwzzcptwarlwsbpttu.bfxqezogxjgsojjjzvw[] var2 = new com.bulletclient.client.util.biwzzcptwarlwsbpttu.bfxqezogxjgsojjjzvw[bvvjsfohvxmiundfxqx.bcgqhqazobdcvzjqofk.length];

         for (int var3 = 0; var3 < bvvjsfohvxmiundfxqx.bcgqhqazobdcvzjqofk.length; var3++) {
            class_1799 var4 = var1.method_6118(bvvjsfohvxmiundfxqx.bcgqhqazobdcvzjqofk[var3]);
            class_10192 var5 = (class_10192)var4.method_58694(class_9334.field_54196);
            if (!var4.method_7960()
               && var4.method_7963()
               && var4.method_7936() > 0
               && var5 != null
               && var5.comp_3174() == bvvjsfohvxmiundfxqx.bcgqhqazobdcvzjqofk[var3]) {
               class_1799 var6 = this.bdsmaoqtspsglqlgwrd[var3];
               if (var6 != null) {
                  var6.method_7974(var4.method_7919());
               }

               if (var6 == null || !class_1799.method_31577(var6, var4)) {
                  this.bdsmaoqtspsglqlgwrd[var3] = var4.method_7972();
                  this.bvtgipbdsctjcixvwxp[var3] = new Object();
               }

               var2[var3] = new com.bulletclient.client.util.biwzzcptwarlwsbpttu.bfxqezogxjgsojjjzvw(
                  this.bvtgipbdsctjcixvwxp[var3], true, var4.method_7936(), var4.method_7919()
               );
            } else {
               this.bdsmaoqtspsglqlgwrd[var3] = null;
               this.bvtgipbdsctjcixvwxp[var3] = null;
            }
         }

         return var2;
      }
   }
}
