package com.bulletclient.client.ui;

import com.bulletclient.client.util.bavsawxmwbnoaerqmvu;
import com.bulletclient.client.util.bkdxymtukwmadcugxhg;
import com.bulletclient.client.util.bsmtgtulcwfvyfyzmlv;
import com.bulletclient.client.util.bvirssefzjundvfevqr;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_332;

public final class bxqegnymqbwnrqvpjqo {
   private static final class_310 brbaqmpwmzeruvthmnm = class_310.method_1551();
   private static final class_1799 bsnmlemqrkbyhsqerwo = new class_1799(class_1802.field_8288);

   private bxqegnymqbwnrqvpjqo() {
   }

   public static void bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.bzmjafghqhyoewxwcdt var0, class_332 var1) {
      if (var0.bwkuqlxrhasilazeeka() && brbaqmpwmzeruvthmnm.field_1687 != null && brbaqmpwmzeruvthmnm.field_1724 != null) {
         bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv var2 = bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv(brbaqmpwmzeruvthmnm.field_1773.method_72912().field_63082);
         if (var2 != null) {
            int var3 = brbaqmpwmzeruvthmnm.method_22683().method_4486();
            int var4 = brbaqmpwmzeruvthmnm.method_22683().method_4502();
            float var5 = brbaqmpwmzeruvthmnm.method_61966().method_60637(false);
            com.bulletclient.client.module.modules.render.brdmrfeixepxqautxdi var6 = com.bulletclient.client.module.modules.render.brdmrfeixepxqautxdi.bhngdqnrfdocvdcxepc();
            com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var7 = com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw.bvazrrsbjmxoignupan();

            for (bsmtgtulcwfvyfyzmlv.benumylyzzmtucdkghr var9 : var0.entries()) {
               class_1309 var10 = var0.bkctflqpmnptkckehdv(var9.subject());
               if (var10 != null
                  && var0.brdmrfeixepxqautxdi(var10)
                  && var10.field_6213 <= 0
                  && (var10 != brbaqmpwmzeruvthmnm.field_1724 || !brbaqmpwmzeruvthmnm.field_1690.method_31044().method_31034())
                  && !(var10 instanceof class_1657 var11 && var6 != null && var6.bobwzwehhhdsnmvhjhg(var11))) {
                  boolean var29 = var10 instanceof class_1657 var12 && var7 != null && var7.befdkyxdvwlsgqbwruu(var12);
                  double var13 = var29 ? var7.bbnwpmemyqficfxgmer() * bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(0.5) : 1.0;
                  bvirssefzjundvfevqr.bkctflqpmnptkckehdv var15 = var29 ? var7.bdyoawrbljahdmcyqqi(var10.method_5667()) : null;
                  bvirssefzjundvfevqr.bkctflqpmnptkckehdv var30;
                  if (var29) {
                     bvirssefzjundvfevqr.bfxqezogxjgsojjjzvw var16 = var7.bzkstwxwvmfnbzwwxya(var10.method_5667());
                     if (var16 == null) {
                        continue;
                     }

                     var30 = var16.bodyInGui();
                     var13 = var7.bbnwpmemyqficfxgmer() * var16.scaleY();
                  } else {
                     class_243 var31 = var10.method_30950(var5);
                     var30 = bvirssefzjundvfevqr.benumylyzzmtucdkghr(
                        var2.matrix(), var10.method_5829().method_997(var31.method_1020(var10.method_73189())), var2.camera(), var3, var4
                     );
                     if (var30 == null || bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var30, var3, var4) == null) {
                        continue;
                     }
                  }

                  String var32 = "×" + var9.pops();
                  double var17 = 9 + 2 + brbaqmpwmzeruvthmnm.field_1772.method_1727(var32);
                  bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv var19 = var29
                     ? (
                        var15 != null
                           ? bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv(var15, 9, var13)
                           : bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv(
                              var30, 9, var13, brbaqmpwmzeruvthmnm.field_1772.method_1727(var10.method_5477().getString()), var17, true
                           )
                     )
                     : bavsawxmwbnoaerqmvu.bkctflqpmnptkckehdv(
                        var30, 9, var13, brbaqmpwmzeruvthmnm.field_1772.method_1727(var10.method_5477().getString()), var17, false, var3
                     );
                  if (var19 != null) {
                     var1.method_51448().pushMatrix();

                     try {
                        var1.method_51448().translate((float)var19.countX(), (float)var19.countY());
                        var1.method_51448().scale((float)var19.scale(), (float)var19.scale());
                        var1.method_51448().pushMatrix();

                        try {
                           float var20 = 9.0F / 16.0F;
                           var1.method_51448().scale(var20, var20);
                           var1.method_51427(bsnmlemqrkbyhsqerwo, 0, 0);
                        } finally {
                           var1.method_51448().popMatrix();
                        }

                        bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, brbaqmpwmzeruvthmnm.field_1772, var32, 9 + 2, 0, -10390, true);
                     } finally {
                        var1.method_51448().popMatrix();
                     }
                  }
               }
            }
         }
      }
   }
}
