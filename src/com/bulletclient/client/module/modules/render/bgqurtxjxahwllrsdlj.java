package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.borvalxlozrjhuuxjgq;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import com.bulletclient.client.util.bufurxtobovjmmsizvo;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_9779;

public final class bgqurtxjxahwllrsdlj extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpttavbksddfpouefyc = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Background", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxfoeybnmyaycdcbfnz = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", 1.0, 0.5, 3.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgwfmytcbrrlpzidydo = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw byziqfgdlgyavmuoabl = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hotbar", false), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brawfjvlqxgmybxfqch = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hotbar First", false), () -> this.byziqfgdlgyavmuoabl.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bihfpceszilsasuvfxp = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Empty Slots", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqhvdiolvhnnfwhrdwu = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Item Counts", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bakmuzkpvqwkchsvlub = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Durability", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw byfgkhvjqsqyncidjxc = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Title", true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byagerrnzouwubgadzq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Columns", 9.0, 3.0, 9.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqlnwjuwxlzoftrkxrr = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Slot Spacing", 18.0, 16.0, 24.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bisesrwnbcbqffcumag = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset X", 0.0, -4000.0, 4000.0, false), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bglfkkgybgxivybklfc = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset Y", 0.0, -4000.0, 4000.0, false), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq baealbhetwpfaoiqrhp = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Position Version", 0.0, 0.0, 1.0, true), () -> false
   );
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp bvnbljwhjjhrtipsltv = new com.bulletclient.client.ui.bzujzkwqutjsgvveokp(
         this.bisesrwnbcbqffcumag, this.bglfkkgybgxivybklfc, this.bxfoeybnmyaycdcbfnz
      )
      .bduerghvnfxovuowvek(0.0F, 0.0F);

   public bgqurtxjxahwllrsdlj() {
      super(
         "Inventory",
         "Compact local inventory grid with native items, counts and durability",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
   }

   @Override
   public com.bulletclient.client.ui.bzujzkwqutjsgvveokp bhlbjwbsffigvldrbic() {
      return this.bvnbljwhjjhrtipsltv;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bvnbljwhjjhrtipsltv.brtrqdjaojhkiehriqq(0, 0, 0, 0);
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      if (this.bxlmatrogqhhngijwkl.field_1772 != null
         && (
            this.bvnbljwhjjhrtipsltv.bemlzyvwkqlkwzispbo
               || this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && !this.bxlmatrogqhhngijwkl.field_1690.field_1842
         )) {
         boolean var3 = this.bxlmatrogqhhngijwkl.field_1724 == null || this.bxlmatrogqhhngijwkl.field_1687 == null;
         int var4 = Math.max(3, Math.min(9, this.byagerrnzouwubgadzq.bgchnprwtirmjdwzuhn()));
         int var5 = Math.max(16, Math.min(24, this.bqlnwjuwxlzoftrkxrr.bgchnprwtirmjdwzuhn()));
         int var6 = bufurxtobovjmmsizvo.bfxqezogxjgsojjjzvw(this.byziqfgdlgyavmuoabl.bmwcsftxhkayxvxszyk(), var4);
         int var7 = this.byfgkhvjqsqyncidjxc.bmwcsftxhkayxvxszyk() ? 20 : 6;
         int var8 = var4 * var5 + 12;
         int var9 = var6 * var5 + var7 + 6;
         float var10 = bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(this.bxfoeybnmyaycdcbfnz.bhjfvyxsgudcgswdbor());
         float var11 = bzymntlblsnqldtneim.bkctflqpmnptkckehdv(this.bvnbljwhjjhrtipsltv, this.baealbhetwpfaoiqrhp);
         float var12 = bzymntlblsnqldtneim.benumylyzzmtucdkghr(
            var10, var8, var9, this.bxlmatrogqhhngijwkl.method_22683().method_4486(), this.bxlmatrogqhhngijwkl.method_22683().method_4502()
         );
         float var13 = (18.0F + (float)this.bisesrwnbcbqffcumag.bhjfvyxsgudcgswdbor()) * var11;
         float var14 = (240.0F + (float)this.bglfkkgybgxivybklfc.bhjfvyxsgudcgswdbor()) * var11;
         float var15 = Math.max(0.0F, Math.min(var13, this.bxlmatrogqhhngijwkl.method_22683().method_4486() - var8 * var12));
         float var16 = Math.max(0.0F, Math.min(var14, this.bxlmatrogqhhngijwkl.method_22683().method_4502() - var9 * var12));
         this.bvnbljwhjjhrtipsltv.bhxqotgssmnhsolyerz(var15 - var13, var16 - var14);
         this.bvnbljwhjjhrtipsltv.bfxqezogxjgsojjjzvw(var15, var16, var8 * var12, var9 * var12);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(this.bvnbljwhjjhrtipsltv, var12, var8, var9);
         class_327 var17 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(7.5F, var10);
         class_327 var18 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(6.5F, var10);
         var1.method_51448().pushMatrix();

         try {
            var1.method_51448().translate(var15, var16);
            var1.method_51448().scale(var12, var12);
            boolean var19 = Math.hypot(var1.method_51448().m00(), var1.method_51448().m01()) * this.bxlmatrogqhhngijwkl.method_22683().method_4495() <= 2.0;
            if (this.bpttavbksddfpouefyc.bmwcsftxhkayxvxszyk()) {
               bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, 0, 0, var8, var9);
            }

            if (this.byfgkhvjqsqyncidjxc.bmwcsftxhkayxvxszyk()) {
               bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var17, "Inventory", 7.5F, 7, 5, -658948);
            }

            for (int var20 = 0; var20 < bufurxtobovjmmsizvo.bcelhfldkdfsqcoxrsm(this.byziqfgdlgyavmuoabl.bmwcsftxhkayxvxszyk()); var20++) {
               int var21 = bufurxtobovjmmsizvo.brtrqdjaojhkiehriqq(
                  var20, this.byziqfgdlgyavmuoabl.bmwcsftxhkayxvxszyk(), this.brawfjvlqxgmybxfqch.bmwcsftxhkayxvxszyk()
               );
               class_1799 var22;
               if (var3) {
                  var22 = bgzaducvwdwuxiksyav(var21);
               } else {
                  class_1661 var23 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
                  var22 = var21 < var23.method_5439() ? var23.method_5438(var21) : class_1799.field_8037;
               }

               int var34 = 6 + var20 % var4 * var5;
               int var24 = var7 + var20 / var4 * var5;
               if (this.bpttavbksddfpouefyc.bmwcsftxhkayxvxszyk() && (this.bihfpceszilsasuvfxp.bmwcsftxhkayxvxszyk() || !var22.method_7960())) {
                  int var25 = bzymntlblsnqldtneim.bzodsyvifjxssdhzold() & 16777215 | 2013265920;
                  if (!var19 || !borvalxlozrjhuuxjgq.bssjifcbliuubueddkh(var1, var34, var24, var5 - 1, var25)) {
                     bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, var34, var24, var5 - 1, var5 - 1, 3, var25);
                  }
               }

               if (!var22.method_7960()) {
                  int var35 = var34 + (var5 - 16) / 2;
                  int var26 = var24 + (var5 - 16) / 2;
                  var1.method_51427(var22, var35, var26);
                  if (this.bakmuzkpvqwkchsvlub.bmwcsftxhkayxvxszyk() && var22.method_7936() > 0 && var22.method_7919() > 0) {
                     int var27 = bufurxtobovjmmsizvo.bcudvbdttacvnqiwvuu(var22.method_7936(), var22.method_7919(), 14);
                     float var28 = Math.max(0.0F, Math.min(1.0F, 1.0F - (float)var22.method_7919() / var22.method_7936()));
                     int var29 = Math.round(Math.min(1.0F, 2.0F - 2.0F * var28) * 255.0F);
                     int var30 = Math.round(Math.min(1.0F, 2.0F * var28) * 255.0F);
                     bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var35 + 1, var26 + 13, 14, 2, -15264743);
                     if (var27 > 0) {
                        bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var35 + 1, var26 + 13, var27, 1, 0xFF000000 | var29 << 16 | var30 << 8);
                     }
                  }

                  if (this.bqhvdiolvhnnfwhrdwu.bmwcsftxhkayxvxszyk() && var22.method_7947() > 1) {
                     String var36 = Integer.toString(var22.method_7947());
                     bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var18, var36, 6.5F, var35 + 16 - var18.method_1727(var36), var26 + 10, -658948);
                  }
               }
            }
         } finally {
            var1.method_51448().popMatrix();
         }
      } else {
         this.bvnbljwhjjhrtipsltv.brtrqdjaojhkiehriqq(0, 0, 0, 0);
      }
   }

   private static class_1799 bgzaducvwdwuxiksyav(int var0) {
      return switch (var0) {
         case 0 -> new class_1799(class_1802.field_8802);
         case 9 -> new class_1799(class_1802.field_8634, 16);
         case 10 -> new class_1799(class_1802.field_8281, 64);
         case 11 -> new class_1799(class_1802.field_8463, 32);
         case 13 -> new class_1799(class_1802.field_8288);
         case 18 -> {
            class_1799 var1 = new class_1799(class_1802.field_8377);
            var1.method_7974(250);
            yield var1;
         }
         case 27 -> new class_1799(class_1802.field_8545);
         default -> class_1799.field_8037;
      };
   }
}
