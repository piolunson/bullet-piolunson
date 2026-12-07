package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.util.bdqicpzorlqgkkhgbee;
import com.bulletclient.client.util.blqnxlzmljxnpwphjcs;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import com.bulletclient.client.util.bzxzbctpbvwkebephnx;
import java.util.HashMap;
import java.util.HashSet;
import net.minecraft.class_1799;

public final class bhchzcpptyvoksmewkr extends bzxzbctpbvwkebephnx {
   private final com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm bqbapayulrygyrtfxuv = this.add(
      new com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm("Junk Items")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bixjlyqpzpiqwexwaon = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Weak Equipment Duplicates", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bscttrnqjwlpjblwymp = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Include Hotbar", false
   );

   public bhchzcpptyvoksmewkr() {
      super(
         "InventoryCleaner",
         "Drops selected plain junk and strictly weaker identical-component equipment; protects unique variants",
         70.0,
         120.0,
         false,
         "No Move"
      );
      this.bvfztgkyxseialpswnr();
      this.bkctflqpmnptkckehdv(this.bscttrnqjwlpjblwymp, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bisvetxjbcvzcdywyxd()) {
         try {
            bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var1 = brrfswgehnjyvsidgjf.busrxtosthsmjhzrmoj();
            HashSet var2 = new HashSet();

            for (String var4 : this.bqbapayulrygyrtfxuv.bfiabldqeypceaupexb()) {
               var2.add(var4.indexOf(58) < 0 ? "minecraft:" + var4 : var4);
            }

            int var11 = this.bscttrnqjwlpjblwymp.bmwcsftxhkayxvxszyk() ? 45 : 36;

            for (int var12 = 9; var12 < var11; var12++) {
               class_1799 var5 = this.bxlmatrogqhhngijwkl.field_1724.field_7498.method_7611(var12).method_7677();
               if (var2.contains(((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var1.slots().get(var12)).item()) && blqnxlzmljxnpwphjcs.btqrcmqinkfxbqptkfu(var5)) {
                  this.bkctflqpmnptkckehdv(bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv(var1, var12));
                  return;
               }
            }

            if (this.bixjlyqpzpiqwexwaon.bmwcsftxhkayxvxszyk()) {
               HashMap var13 = new HashMap();
               HashMap var14 = new HashMap();
               HashSet var6 = new HashSet();

               for (int var7 = 5; var7 <= 45; var7++) {
                  class_1799 var8 = this.bxlmatrogqhhngijwkl.field_1724.field_7498.method_7611(var7).method_7677();
                  if (blqnxlzmljxnpwphjcs.botfyukitwjxupepajb(var8) && !blqnxlzmljxnpwphjcs.bclvscjiupdqljjgubw(var8)) {
                     String var9 = blqnxlzmljxnpwphjcs.bxjhsnyjtpyjapqaewa(var8);
                     var13.put(var7, var9);
                     var14.put(var7, var8.method_7936() - var8.method_7919());
                     if (var7 >= 9 && var7 < var11) {
                        var6.add(var7);
                     }
                  }
               }

               int var15 = bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv(var13, var14, var6);
               if (var15 >= 0) {
                  this.bkctflqpmnptkckehdv(bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv(var1, var15));
                  return;
               }
            }

            brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "No selected plain junk or strictly weaker matching duplicate");
         } catch (RuntimeException var10) {
            brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Cannot classify these items safely");
         }
      }
   }
}
