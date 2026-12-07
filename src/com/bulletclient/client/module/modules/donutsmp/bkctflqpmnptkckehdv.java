package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.util.bdqicpzorlqgkkhgbee;
import com.bulletclient.client.util.blqnxlzmljxnpwphjcs;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import com.bulletclient.client.util.bzxzbctpbvwkebephnx;
import java.util.HashMap;
import java.util.HashSet;
import net.minecraft.class_1799;

public final class bkctflqpmnptkckehdv extends bzxzbctpbvwkebephnx {
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcwbdqcxkqkhormkxyy = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Prefer Elytra", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbjejlvcshglcoscghx = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Minimum Durability %", 5.0, 0.0, 100.0, true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btndhqfoqjlnjbvodxq = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Avoid Binding Curse", true
   );

   public bkctflqpmnptkckehdv() {
      super("AutoArmor", "Equips armor upgrades with native cursor-safe exchanges; never drops replaced equipment", 75.0, 75.0, false);
      this.bvfztgkyxseialpswnr();
      this.bkctflqpmnptkckehdv(this.bbjejlvcshglcoscghx, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
      this.bkctflqpmnptkckehdv(this.btndhqfoqjlnjbvodxq, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bisvetxjbcvzcdywyxd()) {
         try {
            bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var1 = brrfswgehnjyvsidgjf.busrxtosthsmjhzrmoj();
            HashMap var2 = new HashMap();
            HashMap var3 = new HashMap();
            HashSet var4 = new HashSet();

            for (int var5 = 5; var5 < 45; var5++) {
               class_1799 var6 = this.bxlmatrogqhhngijwkl.field_1724.field_7498.method_7611(var5).method_7677();
               if (!var6.method_7960()) {
                  if (blqnxlzmljxnpwphjcs.bclvscjiupdqljjgubw(var6) && (var5 < 9 || this.btndhqfoqjlnjbvodxq.bmwcsftxhkayxvxszyk())) {
                     var4.add(var5);
                  }

                  if (var5 < 9
                     || !var6.method_7963()
                     || !(100.0 * (var6.method_7936() - var6.method_7919()) / Math.max(1, var6.method_7936()) < this.bbjejlvcshglcoscghx.bhjfvyxsgudcgswdbor())
                     )
                   {
                     int var7 = blqnxlzmljxnpwphjcs.bxdxajmsfkjpujdopoo(var6);
                     if (var7 >= 0) {
                        var3.put(var5, var7);
                        var2.put(var5, blqnxlzmljxnpwphjcs.bfxqezogxjgsojjjzvw(var6, this.bcwbdqcxkqkhormkxyy.bmwcsftxhkayxvxszyk()));
                     }
                  }
               }
            }

            bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw var9 = bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv(var1, var2, var3, var4, 0.01);
            if (var9 == null) {
               brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "No eligible armor upgrade; replaced gear is retained");
            } else {
               this.bkctflqpmnptkckehdv(var9);
            }
         } catch (RuntimeException var8) {
            brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Cannot evaluate this equipment safely");
         }
      }
   }
}
