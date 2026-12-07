package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.util.bdqicpzorlqgkkhgbee;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import com.bulletclient.client.util.bzxzbctpbvwkebephnx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class bxncoqjatpdqxpxgouc extends bzxzbctpbvwkebephnx {
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bocjdxqpahtwuqksvzw = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Threshold", 10.0, 1.0, 63.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqnyhquazxrnyffjnal = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Only No Screen", true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxpxxqixrchcivxyuff = new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
      "Action Batches", 1.0, 1.0, 9.0, true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bupaqzhdfopnbbphmpd = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Refill Emptied Slots", true
   );
   private final List<String> bbjqytaitcdjazmlxdc = new ArrayList(Collections.nCopies(9, ""));
   private long bvlfpkxhtlxjwczzkql;

   public bxncoqjatpdqxpxgouc() {
      super("StackRefill", "Refills low hotbar stacks with matching complete item components; native vanilla actions", 75.0, 75.0, true);
      this.bvfztgkyxseialpswnr();
      this.bkctflqpmnptkckehdv(
         this.bqnyhquazxrnyffjnal, () -> this.bpubhpxnfhtenvtorpk.bmwcsftxhkayxvxszyk() && !this.bsjxqqqyctfyenwvjon.bmwcsftxhkayxvxszyk()
      );
      this.bkctflqpmnptkckehdv(this.bxpxxqixrchcivxyuff, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
      this.bkctflqpmnptkckehdv(this.bupaqzhdfopnbbphmpd, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bisvetxjbcvzcdywyxd()) {
         if (this.bvlfpkxhtlxjwczzkql != brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz()) {
            Collections.fill(this.bbjqytaitcdjazmlxdc, "");
            this.bvlfpkxhtlxjwczzkql = brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz();
         }

         if (!this.bsjxqqqyctfyenwvjon.bmwcsftxhkayxvxszyk() && this.bqnyhquazxrnyffjnal.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1755 != null) {
            brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Close the menu or turn off Only No Screen");
         } else {
            try {
               bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var1 = brrfswgehnjyvsidgjf.busrxtosthsmjhzrmoj();

               for (int var2 = 0; var2 < 9; var2++) {
                  bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var3 = (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var1.slots().get(36 + var2);
                  if (!var3.empty()) {
                     this.bbjqytaitcdjazmlxdc.set(var2, var3.key());
                  } else if (!this.bupaqzhdfopnbbphmpd.bmwcsftxhkayxvxszyk()) {
                     this.bbjqytaitcdjazmlxdc.set(var2, "");
                  }
               }

               bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw var5 = bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv(
                  var1, this.bocjdxqpahtwuqksvzw.bgchnprwtirmjdwzuhn(), this.bbjqytaitcdjazmlxdc, this.bxpxxqixrchcivxyuff.bgchnprwtirmjdwzuhn()
               );
               if (var5 == null) {
                  brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Hotbar supplied; exact component matching");
               } else {
                  this.bkctflqpmnptkckehdv(var5);
               }
            } catch (RuntimeException var4) {
               brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Cannot plan these item components");
            }
         }
      }
   }

   @Override
   protected void bfimlireiifagsinjtg() {
      Collections.fill(this.bbjqytaitcdjazmlxdc, "");
   }
}
