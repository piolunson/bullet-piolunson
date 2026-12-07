package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.util.bdqicpzorlqgkkhgbee;
import com.bulletclient.client.util.blqnxlzmljxnpwphjcs;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import com.bulletclient.client.util.bzxzbctpbvwkebephnx;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public final class bqvfnbleutdmpguxhqn extends bzxzbctpbvwkebephnx {
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brwglcsperqcieubpqi = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Hotbar Source Only", true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvtljyjrguznnbvzyhv = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Allow While Gliding", false
   );
   private boolean bzyxxmdhdcaamzvolqn;

   public bqvfnbleutdmpguxhqn() {
      super("ElytraSwap", "One chestplate/elytra exchange per enable using ordinary native inventory actions", 0.0, 0.0, false);
      this.bvfztgkyxseialpswnr();
      this.bkctflqpmnptkckehdv(this.brwglcsperqcieubpqi, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
      this.bkctflqpmnptkckehdv(this.bvtljyjrguznnbvzyhv, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      super.bjxdqckuiesknxsfats();
      this.bzyxxmdhdcaamzvolqn = true;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.btzykkftkjmqzckmnsm() && this.bzyxxmdhdcaamzvolqn && this.bisvetxjbcvzcdywyxd()) {
         if (this.bxlmatrogqhhngijwkl.field_1724.method_6128() && !this.bvtljyjrguznnbvzyhv.bmwcsftxhkayxvxszyk()) {
            brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Land before swapping, or enable Allow While Gliding");
         } else {
            try {
               class_1799 var1 = this.bxlmatrogqhhngijwkl.field_1724.field_7498.method_7611(6).method_7677();
               if (blqnxlzmljxnpwphjcs.bclvscjiupdqljjgubw(var1)) {
                  brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Binding curse prevents this exchange");
                  this.bzyxxmdhdcaamzvolqn = false;
                  return;
               }

               int var2 = -1;
               double var3 = -Double.MAX_VALUE;

               for (int var5 = this.brwglcsperqcieubpqi.bmwcsftxhkayxvxszyk() ? 36 : 9; var5 < 45; var5++) {
                  class_1799 var6 = this.bxlmatrogqhhngijwkl.field_1724.field_7498.method_7611(var5).method_7677();
                  if (!var6.method_7960() && !blqnxlzmljxnpwphjcs.bclvscjiupdqljjgubw(var6) && blqnxlzmljxnpwphjcs.bxdxajmsfkjpujdopoo(var6) == 6) {
                     boolean var7 = var6.method_31574(class_1802.field_8833);
                     if (var1.method_31574(class_1802.field_8833) != var7 && (!var7 || !var6.method_7963() || var6.method_7936() - var6.method_7919() > 1)) {
                        double var8 = var7 ? 10000 - var6.method_7919() : blqnxlzmljxnpwphjcs.bfxqezogxjgsojjjzvw(var6, false);
                        if (var8 > var3) {
                           var3 = var8;
                           var2 = var5;
                        }
                     }
                  }
               }

               if (var2 < 0) {
                  brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(
                     this, "No eligible opposite chest item in " + (this.brwglcsperqcieubpqi.bmwcsftxhkayxvxszyk() ? "the hotbar" : "inventory")
                  );
                  return;
               }

               if (this.bkctflqpmnptkckehdv(bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv(brrfswgehnjyvsidgjf.busrxtosthsmjhzrmoj(), var2, 6, "Swap chest equipment"))
                  )
                {
                  this.bzyxxmdhdcaamzvolqn = false;
               }
            } catch (RuntimeException var10) {
               brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Cannot swap this equipment safely");
            }
         }
      }
   }

   @Override
   protected void bfimlireiifagsinjtg() {
      this.bzyxxmdhdcaamzvolqn = false;
   }
}
