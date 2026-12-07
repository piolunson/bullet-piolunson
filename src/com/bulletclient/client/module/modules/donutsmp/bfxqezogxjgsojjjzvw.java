package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.util.bdqicpzorlqgkkhgbee;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import com.bulletclient.client.util.bzxzbctpbvwkebephnx;
import java.util.HashSet;

public final class bfxqezogxjgsojjjzvw extends bzxzbctpbvwkebephnx {
   private final com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm bxxafpufxrjwdfgmrxe = this.add(
      new com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm("Items to Deposit")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmaqqojzslldtvkngfj = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Include Hotbar", false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdxvkohvhylogzrzree = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Keep Per Item", 0.0, 0.0, 2304.0, true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhrycriwdinwvcuhdeg = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Stacks Per Transaction", 1.0, 1.0, 9.0, true
   );

   public bfxqezogxjgsojjjzvw() {
      super("AutoDeposit", "Deposits selected items only into a received open ender chest correlated with a local interaction", 25.0, 50.0, false);
      this.bxwubizsxerxvvgyccx(false);
      this.bkctflqpmnptkckehdv(this.bmaqqojzslldtvkngfj, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
      this.bkctflqpmnptkckehdv(this.bdxvkohvhylogzrzree, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
      this.bkctflqpmnptkckehdv(this.bhrycriwdinwvcuhdeg, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      brrfswgehnjyvsidgjf.tick();
      if (!brrfswgehnjyvsidgjf.byjelzpbojcrbjcccwc(this) && !brrfswgehnjyvsidgjf.bobizisocmaoizclpec() && !brrfswgehnjyvsidgjf.bygcbzhhqfasvdhrspw(this)) {
         if (!brrfswgehnjyvsidgjf.bzhdjvdgoygypogyfil()) {
            brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Open a received nearby ender chest; no auto-place or remote access");
         } else if (this.bxxafpufxrjwdfgmrxe.bfiabldqeypceaupexb().isEmpty()) {
            brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Choose Items to Deposit");
         } else if (!this.bktdhfuudigmlimciec.bzasaihdbjxonxhsoky("Blatant") && !brrfswgehnjyvsidgjf.buzmzbritlakcjijnsv()) {
            brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Release movement to deposit");
         } else {
            try {
               HashSet var1 = new HashSet();

               for (String var3 : this.bxxafpufxrjwdfgmrxe.bfiabldqeypceaupexb()) {
                  var1.add(var3.indexOf(58) < 0 ? "minecraft:" + var3 : var3);
               }

               bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw var5 = bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv(
                  brrfswgehnjyvsidgjf.busrxtosthsmjhzrmoj(),
                  27,
                  var1,
                  this.bmaqqojzslldtvkngfj.bmwcsftxhkayxvxszyk(),
                  this.bdxvkohvhylogzrzree.bgchnprwtirmjdwzuhn(),
                  this.bhrycriwdinwvcuhdeg.bgchnprwtirmjdwzuhn()
               );
               if (var5 == null) {
                  brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Selected items deposited or retained; no items dropped");
               } else {
                  this.bkctflqpmnptkckehdv(var5);
               }
            } catch (RuntimeException var4) {
               brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Cannot plan this deposit safely");
            }
         }
      }
   }
}
