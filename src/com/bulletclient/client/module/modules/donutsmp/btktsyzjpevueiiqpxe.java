package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.util.bdqicpzorlqgkkhgbee;
import com.bulletclient.client.util.bfeqxhnzoekzwzpzbhj;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import com.bulletclient.client.util.bzxzbctpbvwkebephnx;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_437;
import net.minecraft.class_490;

public final class btktsyzjpevueiiqpxe extends bzxzbctpbvwkebephnx {
   private final com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr bewatdkqytxrjxxctng = this.add(
      new com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr("Template", "Default", 32)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw baccvnwmwnhwxobrdeh = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Action", "Load", "Load", "Capture")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfjrfrbomzqmmihqzyg = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Open Inventory", true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbhduweyfmkgaogkwqv = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Close Inventory", true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnsjbuevjvuostljmbu = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Protect Offhand Totem", true
   );
   private boolean bzyxxmdhdcaamzvolqn;
   private class_437 buojpbxunutekarujmx;

   public btktsyzjpevueiiqpxe() {
      super("InventoryPresets", "Captures and restores local inventory, hotbar and offhand layouts with exact components", 75.0, 125.0, true);
      this.bvfztgkyxseialpswnr();
      this.bkctflqpmnptkckehdv(this.bfjrfrbomzqmmihqzyg, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
      this.bkctflqpmnptkckehdv(this.bbhduweyfmkgaogkwqv, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
      this.bkctflqpmnptkckehdv(this.bnsjbuevjvuostljmbu, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      super.bjxdqckuiesknxsfats();
      this.bzyxxmdhdcaamzvolqn = true;
      this.buojpbxunutekarujmx = null;
      if (this.bfjrfrbomzqmmihqzyg.bmwcsftxhkayxvxszyk()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.bxlmatrogqhhngijwkl.field_1724.field_7498) {
         this.buojpbxunutekarujmx = new class_490(this.bxlmatrogqhhngijwkl.field_1724);
         this.bxlmatrogqhhngijwkl.method_1507(this.buojpbxunutekarujmx);
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.btzykkftkjmqzckmnsm()) {
         if (!this.bzyxxmdhdcaamzvolqn) {
            if (this.buojpbxunutekarujmx != null
               && this.bbhduweyfmkgaogkwqv.bmwcsftxhkayxvxszyk()
               && this.bxlmatrogqhhngijwkl.field_1755 == this.buojpbxunutekarujmx
               && !brrfswgehnjyvsidgjf.byjelzpbojcrbjcccwc(this)
               && brrfswgehnjyvsidgjf.bmmkgxmjvlxlvmqsszn(this).startsWith("Submitted")
               && this.bxlmatrogqhhngijwkl.field_1724 != null
               && this.bxlmatrogqhhngijwkl.field_1724.field_7512.method_34255().method_7960()) {
               com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw var9 = com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw.bygtulsjgbsqftvtjzq();
               if (var9 == null || !var9.busdwrbbhssrwpltfkl()) {
                  this.buojpbxunutekarujmx.method_25419();
                  this.buojpbxunutekarujmx = null;
               }
            }
         } else if (this.bisvetxjbcvzcdywyxd()) {
            try {
               bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var1 = brrfswgehnjyvsidgjf.busrxtosthsmjhzrmoj();
               if (this.baccvnwmwnhwxobrdeh.bzasaihdbjxonxhsoky("Capture")) {
                  bfeqxhnzoekzwzpzbhj.bkctflqpmnptkckehdv(this.bewatdkqytxrjxxctng.bftnhtyrririhlmzfns(), var1);
                  this.bzyxxmdhdcaamzvolqn = false;
                  brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(
                     this, "Captured " + this.bewatdkqytxrjxxctng.bftnhtyrririhlmzfns() + "; includes full item components"
                  );
                  return;
               }

               Map var2 = bfeqxhnzoekzwzpzbhj.bspmfqgmspmbgjdultg(this.bewatdkqytxrjxxctng.bftnhtyrririhlmzfns());
               Set var3 = this.bnsjbuevjvuostljmbu.bmwcsftxhkayxvxszyk()
                     && ((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var1.slots().get(45)).item().equals("minecraft:totem_of_undying")
                  ? Set.of(45)
                  : Set.of();
               bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw var4 = bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv(var1, var2, false, var3);
               if (var4 == null) {
                  int var5 = 0;

                  for (Entry var7 : var2.entrySet()) {
                     if (!((String)var7.getValue()).isEmpty()
                        && !var3.contains(var7.getKey())
                        && !((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var1.slots().get((Integer)var7.getKey())).key().equals(var7.getValue())) {
                        var5++;
                     }
                  }

                  brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(
                     this, var5 == 0 ? "Layout matches; stack counts preserved" : "Missing " + var5 + " exact template item(s)"
                  );
                  this.bzyxxmdhdcaamzvolqn = false;
               } else if (this.bkctflqpmnptkckehdv(var4)) {
                  this.bzyxxmdhdcaamzvolqn = false;
               }
            } catch (Exception var8) {
               brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Template: " + var8.getMessage());
               this.bzyxxmdhdcaamzvolqn = false;
            }
         }
      }
   }

   @Override
   protected void bfimlireiifagsinjtg() {
      this.bzyxxmdhdcaamzvolqn = false;
      this.buojpbxunutekarujmx = null;
   }
}
