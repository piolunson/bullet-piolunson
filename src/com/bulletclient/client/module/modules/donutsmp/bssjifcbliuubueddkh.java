package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.mixin.InventoryAutomationScreenAccessor;
import com.bulletclient.client.util.bdqicpzorlqgkkhgbee;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import com.bulletclient.client.util.bzxzbctpbvwkebephnx;
import net.minecraft.class_1735;
import net.minecraft.class_1802;
import net.minecraft.class_465;

public final class bssjifcbliuubueddkh extends bzxzbctpbvwkebephnx {
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhkfievvmswjrfmmtjd = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hotbar Refill", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkorfeokisnduigvvdo = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Refill Slot", 1.0, 1.0, 9.0, true
   );

   public bssjifcbliuubueddkh() {
      super("HoverTotem", "Prioritizes offhand and optionally refills an empty hotbar slot from the hovered received totem", 0.0, 0.0, false);
      this.bkctflqpmnptkckehdv(this.bkorfeokisnduigvvdo, this.bhkfievvmswjrfmmtjd::bmwcsftxhkayxvxszyk);
      this.bxwubizsxerxvvgyccx(false);
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.btzykkftkjmqzckmnsm() && !brrfswgehnjyvsidgjf.bobizisocmaoizclpec() && !brrfswgehnjyvsidgjf.bygcbzhhqfasvdhrspw(this)) {
         if (this.bxlmatrogqhhngijwkl.field_1755 instanceof class_465 var1
            && var1.method_17577() == this.bxlmatrogqhhngijwkl.field_1724.field_7512
            && this.bxlmatrogqhhngijwkl.field_1724.field_7512.method_34255().method_7960()) {
            class_1735 var11 = ((InventoryAutomationScreenAccessor)var1).inventoryAutomation$hoveredSlot();
            if (var11 != null && var11.method_7677().method_31574(class_1802.field_8288)) {
               int var3 = this.bxlmatrogqhhngijwkl.field_1724.field_7512.field_7761.indexOf(var11);
               if (var3 >= 0) {
                  if (!this.bktdhfuudigmlimciec.bzasaihdbjxonxhsoky("Blatant") && !brrfswgehnjyvsidgjf.buzmzbritlakcjijnsv()) {
                     brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Release movement before the offhand swap");
                  } else {
                     try {
                        bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var4 = brrfswgehnjyvsidgjf.busrxtosthsmjhzrmoj();
                        if (!brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(var3, var4)) {
                           brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Waiting for received source/offhand state");
                           return;
                        }

                        boolean var5 = this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_31574(class_1802.field_8288);
                        int var6 = -1;
                        int var7 = this.bkorfeokisnduigvvdo.bgchnprwtirmjdwzuhn() - 1;
                        if (var5) {
                           if (!this.bhkfievvmswjrfmmtjd.bmwcsftxhkayxvxszyk()) {
                              brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Offhand supplied; hotbar refill disabled");
                              return;
                           }

                           if (var3 == var4.offhandSlot()) {
                              brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Offhand protection retained");
                              return;
                           }

                           for (int var8 = 0; var8 < this.bxlmatrogqhhngijwkl.field_1724.field_7512.field_7761.size(); var8++) {
                              class_1735 var9 = this.bxlmatrogqhhngijwkl.field_1724.field_7512.method_7611(var8);
                              if (var9.field_7871 == this.bxlmatrogqhhngijwkl.field_1724.method_31548() && var9.method_34266() == var7) {
                                 var6 = var8;
                                 break;
                              }
                           }

                           if (var6 < 0 || !((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var4.slots().get(var6)).empty()) {
                              brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Selected hotbar slot unavailable or occupied; nothing replaced");
                              return;
                           }

                           if (!brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(var6, var4)) {
                              brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Waiting for the received empty hotbar target");
                              return;
                           }
                        }

                        this.bkctflqpmnptkckehdv(
                           bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv(var4, var3, this.bhkfievvmswjrfmmtjd.bmwcsftxhkayxvxszyk(), var7, var6)
                        );
                     } catch (RuntimeException var10) {
                        brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Cannot validate this hovered inventory slot");
                     }
                  }
               }
            }
         }
      }
   }
}
