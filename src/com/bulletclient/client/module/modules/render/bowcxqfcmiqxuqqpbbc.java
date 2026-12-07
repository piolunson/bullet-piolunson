package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.util.bdbvqfgrrnlykvtdejv;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_9779;

public class bowcxqfcmiqxuqqpbbc extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final Comparator<bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv> bvqzymndhxhmafxbdli = Comparator.comparing(
      bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv::name
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bejhobijarksqsaghwt = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Corner", "Bottom Left", "Top Left", "Top Right", "Bottom Left", "Bottom Right")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bapqmaybaxqgwsrbdwa = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", 1.0, 0.5, 2.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjdiydlvsaxjyzbldxm = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Title", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwwdaraagkatssegjde = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Background", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bruecogednxeeygokad = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Active Only", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bshjpebtxdkdtqqsjjd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("HUD X Offset", "hud_offset_x", 0.0, -4096.0, 4096.0, false, 0.25), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blenjsbvukfwjrobtdb = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("HUD Y Offset", "hud_offset_y", 0.0, -2160.0, 2160.0, false, 0.25), () -> false
   );
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp buhujaehjbrtmegyvoe = new com.bulletclient.client.ui.bzujzkwqutjsgvveokp(
      this.bshjpebtxdkdtqqsjjd, this.blenjsbvukfwjrobtdb, this.bapqmaybaxqgwsrbdwa
   );

   @Override
   public com.bulletclient.client.ui.bzujzkwqutjsgvveokp bhlbjwbsffigvldrbic() {
      return this.buhujaehjbrtmegyvoe;
   }

   public bowcxqfcmiqxuqqpbbc() {
      super(
         "Keybinds",
         "Lists every bound module and its key",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      class_327 var3 = com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.font();
      if (var3 == null) {
         this.buhujaehjbrtmegyvoe.brtrqdjaojhkiehriqq(0, 0, 0, 0);
      } else {
         ArrayList var4 = new ArrayList();

         for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var6 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
            .bzcgqmklwfcuxwwhrfq()) {
            if (var6.bfyoefwtzwryvbrwncu() >= 0
               && !var6.bvdixwcecgjwapagaoh()
               && (!this.bruecogednxeeygokad.bmwcsftxhkayxvxszyk() || var6.bevhdrdxcaanqqemhim())) {
               String var7 = bdbvqfgrrnlykvtdejv.baoaaiqfpbwpslyxaui(var6.bfyoefwtzwryvbrwncu());
               var4.add(
                  new bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv(
                     var6.bbmhjtpwzmcvrguvfwy(), var7 == null ? "KEY " + var6.bfyoefwtzwryvbrwncu() : var7, var6.bevhdrdxcaanqqemhim()
                  )
               );
            }
         }

         if (var4.isEmpty() && this.buhujaehjbrtmegyvoe.bemlzyvwkqlkwzispbo) {
            var4.add(new bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv("No module binds", "--", false));
         }

         if (var4.isEmpty()) {
            this.buhujaehjbrtmegyvoe.brtrqdjaojhkiehriqq(0, 0, 0, 0);
         } else {
            var4.sort(bvqzymndhxhmafxbdli);
            byte var27 = 15;
            byte var28 = 2;
            float var29 = (float)this.bapqmaybaxqgwsrbdwa.bhjfvyxsgudcgswdbor();
            int var8 = (int)(var1.method_51421() / var29);
            int var9 = (int)(var1.method_51443() / var29);
            int var10 = 22;
            int var11 = 42;

            for (bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv var13 : var4) {
               var10 = Math.max(var10, var3.method_1727(var13.key()) + 14);
               var11 = Math.max(var11, var3.method_1727(var13.name()) + 14);
            }

            int var32 = Math.max(87, var10 + var28 + var11);
            var32 = Math.min(var32, var8 - 8);
            int var34 = var3.method_1727("..") + 12;
            var10 = Math.min(var10, var32 - var28 - var34);
            var11 = var32 - var10 - var28;
            if (var10 >= 22 && var9 >= var27 + 8) {
               int var14 = this.bjdiydlvsaxjyzbldxm.bmwcsftxhkayxvxszyk() ? 18 + var28 : 0;
               if (var9 - 8 < var14 + var27) {
                  var14 = 0;
               }

               com.bulletclient.client.ui.brdmrfeixepxqautxdi var15 = com.bulletclient.client.ui.brdmrfeixepxqautxdi.fit(
                  var4.size(), var27 + var28, var28, var14, var27, var9 - 8
               );
               if (var15.height() == 0) {
                  this.buhujaehjbrtmegyvoe.brtrqdjaojhkiehriqq(0, 0, 0, 0);
               } else {
                  int var16 = var15.height();
                  String var17 = this.bejhobijarksqsaghwt.bftnhtyrririhlmzfns();
                  int var18 = var17.contains("Left") ? 4 : var8 - var32 - 4;
                  int var19 = var17.contains("Top") ? 4 : var9 - var16 - 4;
                  this.buhujaehjbrtmegyvoe.bduerghvnfxovuowvek(var17.contains("Right") ? 1.0F : 0.0F, var17.contains("Bottom") ? 1.0F : 0.0F);
                  var1.method_51448().pushMatrix();

                  try {
                     var1.method_51448().scale(var29, var29);
                     com.bulletclient.client.ui.bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv(var1, this.buhujaehjbrtmegyvoe, var29, var18, var19, var32, var16);
                     int var20 = var19;
                     if (var14 > 0) {
                        com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
                           var1, var3, "Keybinds", "keybinds", var18, var19, var32, this.bwwdaraagkatssegjde.bmwcsftxhkayxvxszyk()
                        );
                        var20 = var19 + var14;
                     }

                     for (int var21 = 0; var21 < var15.visible(); var21++) {
                        bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv var22 = (bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv)var4.get(var21);
                        com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
                           var1, var18, var20, var10, var27, this.bwwdaraagkatssegjde.bmwcsftxhkayxvxszyk()
                        );
                        com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
                           var1, var18 + var10 + var28, var20, var11, var27, this.bwwdaraagkatssegjde.bmwcsftxhkayxvxszyk(), var22.active()
                        );
                        String var23 = bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var3, var22.key(), Math.max(0, var10 - 10));
                        com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.benumylyzzmtucdkghr(var1, var3, var23, var18, var20, var10, var27, -4936257);
                        com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
                           var1,
                           var3,
                           bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var3, var22.name(), Math.max(0, var11 - 12)),
                           var18 + var10 + var28 + 6,
                           var20,
                           var27,
                           var22.active() ? -724486 : -4936257
                        );
                        var20 += var27 + var28;
                     }

                     if (var15.hidden() > 0) {
                        com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
                           var1, var18, var20, var32, var27, this.bwwdaraagkatssegjde.bmwcsftxhkayxvxszyk()
                        );
                        com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
                           var1,
                           var3,
                           bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var3, "+" + var15.hidden() + " more", var32 - 12),
                           var18 + 6,
                           var20,
                           var27,
                           -4936257
                        );
                     }
                  } finally {
                     var1.method_51448().popMatrix();
                  }
               }
            } else {
               this.buhujaehjbrtmegyvoe.brtrqdjaojhkiehriqq(0, 0, 0, 0);
            }
         }
      }
   }

   private record bkctflqpmnptkckehdv(String name, String key, boolean active) {
   }
}
