package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.class_10799;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_7923;
import net.minecraft.class_9779;

public final class bhchzcpptyvoksmewkr extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final float btkiofajjyoklzzikah = 7.5F;
   private static final String[] bhuptcxkmbtawffaakz = new String[]{
      "  ######  ", "    ##    ", "   #  #   ", "   #  #   ", "  #    #  ", " #      # ", "#  ####  #", "# ###### #", " #      # ", "  ######  "
   };
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bewcygdrccpsakebqul = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Show When Empty", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwbgbgdziszofldpwxi = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ambient Effects", true)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bwmjoazgkcwcvuisqij = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Accent Color", 0.64F, 0.22F, 0.97F)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwdbsbvgkrkldihurwe = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", 1.0, 0.5, 3.0, false, 0.01)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzxughsrrfhqkisomia = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset X", 0.0, -3000.0, 3000.0, false), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmpuaixiuxuzajdsvux = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset Y", 0.0, -3000.0, 3000.0, false), () -> false
   );
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp bvkzjbotstsqzjsumni = new com.bulletclient.client.ui.bzujzkwqutjsgvveokp(
         this.bzxughsrrfhqkisomia, this.bmpuaixiuxuzajdsvux, this.bwdbsbvgkrkldihurwe
      )
      .bduerghvnfxovuowvek(1.0F, 0.0F);
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhoyjiigijedanavqnm = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Position Version", 0.0, 0.0, 1.0, true), () -> false
   );

   public bhchzcpptyvoksmewkr() {
      super(
         "Effects",
         "Compact status-effect card with native icons, levels and remaining time",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
   }

   @Override
   public com.bulletclient.client.ui.bzujzkwqutjsgvveokp bhlbjwbsffigvldrbic() {
      return this.bvkzjbotstsqzjsumni;
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      if (this.bxlmatrogqhhngijwkl.field_1772 != null
         && (
            this.bvkzjbotstsqzjsumni.bemlzyvwkqlkwzispbo
               || this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && !this.bxlmatrogqhhngijwkl.field_1690.field_1842
         )) {
         ArrayList var3 = new ArrayList();
         if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
            for (class_1293 var5 : this.bxlmatrogqhhngijwkl.field_1724.method_6026()) {
               if (var5.method_5592() && (this.bwbgbgdziszofldpwxi.bmwcsftxhkayxvxszyk() || !var5.method_5591())) {
                  var3.add(var5);
               }
            }
         }

         if (var3.isEmpty() && this.bvkzjbotstsqzjsumni.bemlzyvwkqlkwzispbo) {
            var3.add(new class_1293(class_1294.field_5898, 2240));
            var3.add(new class_1293(class_1294.field_5904, 600, 1));
            var3.add(new class_1293(class_1294.field_5910, 600, 1));
         }

         if (var3.isEmpty() && !this.bewcygdrccpsakebqul.bmwcsftxhkayxvxszyk()) {
            this.bvkzjbotstsqzjsumni.brtrqdjaojhkiehriqq(0, 0, 0, 0);
         } else {
            var3.sort(Comparator.comparing(bhchzcpptyvoksmewkr::bkctflqpmnptkckehdv).thenComparing(var0 -> var0.method_5579().method_55840()));
            float var26 = bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(this.bwdbsbvgkrkldihurwe.bhjfvyxsgudcgswdbor());
            float var27 = bzymntlblsnqldtneim.bkctflqpmnptkckehdv(this.bvkzjbotstsqzjsumni, this.bhoyjiigijedanavqnm);
            class_327 var6 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(7.5F, var26);
            class_327 var7 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(7.8F, var26);
            int var8 = 94;

            for (class_1293 var10 : var3) {
               var8 = Math.max(var8, 21 + var6.method_1727(bkctflqpmnptkckehdv(var10)) + 9 + var6.method_1727(benumylyzzmtucdkghr(var10)) + 8);
            }

            var8 = Math.min(210, var8);
            int var29 = 22 + var3.size() * 18 + (var3.isEmpty() ? 0 : 4);
            float var30 = bzymntlblsnqldtneim.benumylyzzmtucdkghr(
               var26, var8, var29, this.bxlmatrogqhhngijwkl.method_22683().method_4486(), this.bxlmatrogqhhngijwkl.method_22683().method_4502()
            );
            float var11 = this.bxlmatrogqhhngijwkl.method_22683().method_4486()
               - var8 * var30
               - 12.0F * var27
               + (float)this.bzxughsrrfhqkisomia.bhjfvyxsgudcgswdbor() * var27;
            float var12 = this.bxlmatrogqhhngijwkl.method_22683().method_4502() * 0.22F + (float)this.bmpuaixiuxuzajdsvux.bhjfvyxsgudcgswdbor() * var27;
            float var31 = Math.max(0.0F, Math.min(var11, this.bxlmatrogqhhngijwkl.method_22683().method_4486() - var8 * var30));
            float var32 = Math.max(0.0F, Math.min(var12, this.bxlmatrogqhhngijwkl.method_22683().method_4502() - var29 * var30));
            this.bvkzjbotstsqzjsumni.bhxqotgssmnhsolyerz(var31 - var11, var32 - var12);
            this.bvkzjbotstsqzjsumni.bfxqezogxjgsojjjzvw(var31, var32, var8 * var30, var29 * var30);
            bzymntlblsnqldtneim.bkctflqpmnptkckehdv(this.bvkzjbotstsqzjsumni, var30, var8, var29);
            var1.method_51448().pushMatrix();

            try {
               var1.method_51448().translate(var31, var32);
               var1.method_51448().scale(var30, var30);
               bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, 0, 0, var8, var29);
               bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var7, "Effects", 7.8F, 7, 6, -658948);
               int var15 = bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.bwmjoazgkcwcvuisqij);

               for (int var16 = 0; var16 < bhuptcxkmbtawffaakz.length; var16++) {
                  for (int var17 = 0; var17 < bhuptcxkmbtawffaakz[var16].length(); var17++) {
                     if (bhuptcxkmbtawffaakz[var16].charAt(var17) == '#') {
                        var1.method_25294(var8 - 17 + var17, 6 + var16, var8 - 16 + var17, 7 + var16, var15);
                     }
                  }
               }

               for (int var33 = 0; var33 < var3.size(); var33++) {
                  class_1293 var34 = (class_1293)var3.get(var33);
                  int var18 = 25 + var33 * 18;
                  class_2960 var19 = class_7923.field_41174.method_10221((class_1291)var34.method_5579().comp_349());
                  if (var19 != null) {
                     class_2960 var20 = class_2960.method_60655(var19.method_12836(), "textures/mob_effect/" + var19.method_12832() + ".png");
                     var1.method_25293(class_10799.field_56883, var20, 7, var18 + 1, 0.0F, 0.0F, 9, 9, 18, 18, 18, 18, -1);
                  }

                  String var35 = benumylyzzmtucdkghr(var34);
                  int var21 = var8 - 8 - var6.method_1727(var35);
                  String var22 = var6.method_27523(bkctflqpmnptkckehdv(var34), Math.max(0, var21 - 29));
                  bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var6, var22, 7.5F, 21, var18 + 1, -658948);
                  bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var6, var35, 7.5F, var21, var18 + 1, -658948);
               }
            } finally {
               var1.method_51448().popMatrix();
            }
         }
      } else {
         this.bvkzjbotstsqzjsumni.brtrqdjaojhkiehriqq(0, 0, 0, 0);
      }
   }

   private static String bkctflqpmnptkckehdv(class_1293 var0) {
      String var1 = ((class_1291)var0.method_5579().comp_349()).method_5560().getString();
      return var0.method_5578() == 0 ? var1 : var1 + " " + (var0.method_5578() + 1);
   }

   private static String benumylyzzmtucdkghr(class_1293 var0) {
      return bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(var0.method_5584(), var0.method_48559());
   }
}
