package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import net.minecraft.class_1792;
import net.minecraft.class_1796;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_7923;
import net.minecraft.class_9779;

public class bygcbzhhqfasvdhrspw extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final List<class_1799> bjfjxldjagypasrnkwo = new ArrayList();
   private int bbtavrcemrxacoykkwe = Integer.MIN_VALUE;
   private final com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm bpddhjovcgvtyfzehiv;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bfcxrdfcqszplzfilcw = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Corner", "Bottom Right", "Top Left", "Top Right", "Bottom Left", "Bottom Right")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byqbjjfqfsworvjbhwp = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", 1.0, 0.5, 2.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbtoxymkbupkepfttul = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Attack Strength", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btfepodzfuletqaaxbb = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Percent", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnimumvdripxuwdflva = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Background", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjzmwxzgepukbpxjcak = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Title", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bytkwlprgusgorjykhi = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Bar Width", 60.0, 30.0, 140.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvnadpsrgtfficobklu = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("HUD X Offset", "hud_offset_x", 0.0, -4096.0, 4096.0, false, 0.25), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brbypncnmklxkzvbecl = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("HUD Y Offset", "hud_offset_y", 0.0, -2160.0, 2160.0, false, 0.25), () -> false
   );
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp bltuajpleofoatocxyi = new com.bulletclient.client.ui.bzujzkwqutjsgvveokp(
      this.bvnadpsrgtfficobklu, this.brbypncnmklxkzvbecl, this.byqbjjfqfsworvjbhwp
   );

   @Override
   public com.bulletclient.client.ui.bzujzkwqutjsgvveokp bhlbjwbsffigvldrbic() {
      return this.bltuajpleofoatocxyi;
   }

   public bygcbzhhqfasvdhrspw() {
      super(
         "TimerCooldown",
         "Cooldown bars for the items that decide a fight",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.bpddhjovcgvtyfzehiv = this.add(
         new com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm("Items", "ender_pearl", "mace", "wind_charge", "chorus_fruit", "shield")
      );
      this.bpddhjovcgvtyfzehiv.bdyoawrbljahdmcyqqi(() -> this.bbtavrcemrxacoykkwe = Integer.MIN_VALUE);
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      class_327 var3 = com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.font();
      if (var3 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         float var4 = var2.method_60637(false);
         class_1796 var5 = this.bxlmatrogqhhngijwkl.field_1724.method_7357();
         this.bnszghbmiubopoewffo();
         ArrayList var6 = new ArrayList();

         for (class_1799 var8 : this.bjfjxldjagypasrnkwo) {
            if (var5.method_7904(var8)) {
               var6.add(new bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv(var8.method_7964().getString(), var5.method_7905(var8, var4)));
            }
         }

         if (this.bbtoxymkbupkepfttul.bmwcsftxhkayxvxszyk()) {
            float var31 = this.bxlmatrogqhhngijwkl.field_1724.method_7261(var4);
            if (var31 < 1.0F) {
               var6.add(new bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv("Attack", 1.0F - var31));
            }
         }

         if (var6.isEmpty() && this.bltuajpleofoatocxyi.bemlzyvwkqlkwzispbo) {
            var6.add(new bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv("Ender Pearl", 0.65F));
         }

         if (var6.isEmpty()) {
            this.bltuajpleofoatocxyi.brtrqdjaojhkiehriqq(0, 0, 0, 0);
         } else {
            byte var32 = 15;
            byte var33 = 2;
            float var9 = (float)this.byqbjjfqfsworvjbhwp.bhjfvyxsgudcgswdbor();
            int var10 = (int)(var1.method_51421() / var9);
            int var11 = (int)(var1.method_51443() / var9);
            int var12 = this.btfepodzfuletqaaxbb.bmwcsftxhkayxvxszyk() ? var3.method_1727("100%") + 12 : 18;
            int var13 = Math.max(
               (int)this.bytkwlprgusgorjykhi.bhjfvyxsgudcgswdbor() + 12, var6.stream().mapToInt(var1x -> var3.method_1727(var1x.label()) + 14).max().orElse(40)
            );
            int var14 = Math.min(Math.max(94, var12 + var33 + var13), var10 - 8);
            var13 = var14 - var12 - var33;
            if (var13 >= var3.method_1727("..") + 12 && var11 >= var32 + 8) {
               int var15 = this.bjzmwxzgepukbpxjcak.bmwcsftxhkayxvxszyk() ? 18 + var33 : 0;
               if (var11 - 8 < var15 + var32) {
                  var15 = 0;
               }

               com.bulletclient.client.ui.brdmrfeixepxqautxdi var16 = com.bulletclient.client.ui.brdmrfeixepxqautxdi.fit(
                  var6.size(), var32 + var33, var33, var15, var32, var11 - 8
               );
               if (var16.height() == 0) {
                  this.bltuajpleofoatocxyi.brtrqdjaojhkiehriqq(0, 0, 0, 0);
               } else {
                  int var17 = var16.height();
                  String var18 = this.bfcxrdfcqszplzfilcw.bftnhtyrririhlmzfns();
                  int var19 = var18.contains("Left") ? 4 : var10 - var14 - 4;
                  int var20 = var18.contains("Top") ? 4 : var11 - var17 - 4;
                  this.bltuajpleofoatocxyi.bduerghvnfxovuowvek(var18.contains("Right") ? 1.0F : 0.0F, var18.contains("Bottom") ? 1.0F : 0.0F);
                  var1.method_51448().pushMatrix();

                  try {
                     var1.method_51448().scale(var9, var9);
                     com.bulletclient.client.ui.bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv(var1, this.bltuajpleofoatocxyi, var9, var19, var20, var14, var17);
                     int var21 = var20;
                     if (var15 > 0) {
                        com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
                           var1, var3, "Cooldowns", "cooldowns", var19, var20, var14, this.bnimumvdripxuwdflva.bmwcsftxhkayxvxszyk()
                        );
                        var21 = var20 + var15;
                     }

                     for (int var22 = 0; var22 < var16.visible(); var22++) {
                        bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv var23 = (bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv)var6.get(var22);
                        float var24 = Math.clamp(var23.remaining(), 0.0F, 1.0F);
                        int var25 = var19 + var12 + var33;
                        com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
                           var1, var19, var21, var12, var32, this.bnimumvdripxuwdflva.bmwcsftxhkayxvxszyk()
                        );
                        com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
                           var1, var25, var21, var13, var32, this.bnimumvdripxuwdflva.bmwcsftxhkayxvxszyk()
                        );
                        if (this.btfepodzfuletqaaxbb.bmwcsftxhkayxvxszyk()) {
                           com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.benumylyzzmtucdkghr(
                              var1, var3, Math.round(var24 * 100.0F) + "%", var19, var21, var12, var32, -4936257
                           );
                        } else {
                           com.bulletclient.client.ui.bprnrggxkjavxdbroxw.benumylyzzmtucdkghr(
                              var1, "cooldowns", var19 + 4, var21 + 3, 10, bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
                           );
                        }

                        com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
                           var1, var3, bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var3, var23.label(), var13 - 12), var25 + 6, var21 - 1, var32, -724486
                        );
                        int var26 = Math.min((int)this.bytkwlprgusgorjykhi.bhjfvyxsgudcgswdbor(), var13 - 12);
                        bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, var25 + 6, var21 + var32 - 3, var26, 1, 1, 1144664395);
                        int var27 = Math.round(var26 * var24);
                        if (var27 > 0) {
                           bzymntlblsnqldtneim.benumylyzzmtucdkghr(
                              var1,
                              var25 + 6,
                              var21 + var32 - 3,
                              var27,
                              1,
                              1,
                              bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk(), 0.8F)
                           );
                        }

                        var21 += var32 + var33;
                     }

                     if (var16.hidden() > 0) {
                        com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
                           var1, var19, var21, var14, var32, this.bnimumvdripxuwdflva.bmwcsftxhkayxvxszyk()
                        );
                        com.bulletclient.client.ui.batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
                           var1,
                           var3,
                           bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var3, "+" + var16.hidden() + " more", var14 - 12),
                           var19 + 6,
                           var21,
                           var32,
                           -4936257
                        );
                     }
                  } finally {
                     var1.method_51448().popMatrix();
                  }
               }
            } else {
               this.bltuajpleofoatocxyi.brtrqdjaojhkiehriqq(0, 0, 0, 0);
            }
         }
      } else {
         this.bltuajpleofoatocxyi.brtrqdjaojhkiehriqq(0, 0, 0, 0);
      }
   }

   private void bnszghbmiubopoewffo() {
      int var1 = this.bpddhjovcgvtyfzehiv.bfiabldqeypceaupexb().hashCode();
      if (var1 != this.bbtavrcemrxacoykkwe) {
         this.bbtavrcemrxacoykkwe = var1;
         this.bjfjxldjagypasrnkwo.clear();
         HashSet var2 = new HashSet(this.bpddhjovcgvtyfzehiv.bfiabldqeypceaupexb());
         if (!var2.isEmpty()) {
            for (class_1792 var4 : class_7923.field_41178) {
               class_2960 var5 = class_7923.field_41178.method_10221(var4);
               if (var5 != null && var2.contains(var5.method_12832())) {
                  this.bjfjxldjagypasrnkwo.add(new class_1799(var4));
               }
            }
         }
      }
   }

   private record bkctflqpmnptkckehdv(String label, float remaining) {
   }
}
