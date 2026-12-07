package com.bulletclient.client.util;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix3x2fStack;

public final class bpcylktsnloejmpukwm {
   private static bpcylktsnloejmpukwm.bkctflqpmnptkckehdv bkyazbfxsfyvqqhaipd;

   private bpcylktsnloejmpukwm() {
   }

   public static void bkrwmxkezndscuxkzui() {
      bkyazbfxsfyvqqhaipd = null;
   }

   public static void brtrqdjaojhkiehriqq(WorldRenderContext var0) {
      class_310 var1 = class_310.method_1551();
      com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var2 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
      bkyazbfxsfyvqqhaipd = null;
      if (var2 != null && var2.bpwqfydrhmhnudjwfqc() && var1.field_1687 != null && var1.field_1724 != null && var1.field_1755 == null) {
         class_4184 var3 = var1.field_1773.method_19418();
         class_243 var4 = class_243.method_1030(var3.method_19329(), var3.method_19330());
         blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv var5 = blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(var1.field_1687, 512)
            .bkctflqpmnptkckehdv(
               var3.method_71156(), var3.method_71156().method_1019(var4.method_1021(var2.bklnzpbmquwoprekcrs())), class_3960.field_17559, var1.field_1724
            );
         if (var5.status() == blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.BLOCKED) {
            bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var6 = bytteyvhngibwugnnoe.boqdqcsleionnxvtguc(var5.hit().method_17777());
            if (var6 != null) {
               bkyazbfxsfyvqqhaipd = new bpcylktsnloejmpukwm.bkctflqpmnptkckehdv(
                  var6,
                  bytteyvhngibwugnnoe.bkctflqpmnptkckehdv(var6.position(), var2.bvdujjggabhqfpgivik()),
                  System.nanoTime(),
                  var1.field_1687,
                  var1.method_1562(),
                  var1.field_1724
               );
            }
         }
      }
   }

   public static boolean bxwbeinnouzmmqpryqu() {
      return bcmljxkytnaffjbvgdd() != null;
   }

   private static bpcylktsnloejmpukwm.bkctflqpmnptkckehdv bcmljxkytnaffjbvgdd() {
      class_310 var0 = class_310.method_1551();
      com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var1 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
      bpcylktsnloejmpukwm.bkctflqpmnptkckehdv var2 = bkyazbfxsfyvqqhaipd;
      long var3 = var2 == null ? Long.MAX_VALUE : System.nanoTime() - var2.capturedAt;
      return var1 != null
            && var1.bpwqfydrhmhnudjwfqc()
            && var0.field_1755 == null
            && var2 != null
            && var2.level == var0.field_1687
            && var2.connection == var0.method_1562()
            && var2.player == var0.field_1724
            && var3 >= 0L
            && var3 <= 500000000L
         ? var2
         : null;
   }

   public static byujcccqxqocacdifvs.benumylyzzmtucdkghr rectangle() {
      class_310 var0 = class_310.method_1551();
      bpcylktsnloejmpukwm.bkctflqpmnptkckehdv var1 = bcmljxkytnaffjbvgdd();
      if (var1 != null && var0.field_1772 != null) {
         bslpuyiphvidqjaiefw.bkctflqpmnptkckehdv var2 = bslpuyiphvidqjaiefw.bvophianfmxfommakaa(
            var0.method_22683().method_4489(), var0.method_22683().method_4506(), var1.entry == null ? 0 : var1.entry.items().size()
         );
         return var2 == null ? null : var2.envelope();
      } else {
         return null;
      }
   }

   public static void bjbuqboszjjecjhwvtr(class_332 var0) {
      class_310 var1 = class_310.method_1551();
      bpcylktsnloejmpukwm.bkctflqpmnptkckehdv var2 = bcmljxkytnaffjbvgdd();
      if (var2 != null) {
         bkrdhceilmpkebderhj.benumylyzzmtucdkghr var3 = var2.entry;
         bslpuyiphvidqjaiefw.bkctflqpmnptkckehdv var4 = bslpuyiphvidqjaiefw.bvophianfmxfommakaa(
            var1.method_22683().method_4489(), var1.method_22683().method_4506(), var3 == null ? 0 : var3.items().size()
         );
         if (var4 != null) {
            byujcccqxqocacdifvs.benumylyzzmtucdkghr var5 = var4.body();
            int var6 = var4.logicalHeight();
            float var7 = var4.scale();
            Matrix3x2fStack var8 = var0.method_51448();
            var8.pushMatrix();
            var8.scale(1.0F / var1.method_22683().method_4495(), 1.0F / var1.method_22683().method_4495());
            var8.translate(var5.x(), var5.y());
            var8.scale(var7, var7);

            try {
               int var9 = var3 == null ? -1719690 : -7484995;
               com.bulletclient.client.ui.bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, 0, 0, 180, var6, 5, 1207959552, 5);
               com.bulletclient.client.ui.bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, 0, 0, 180, var6, 5, -265999563, -334358753, 1885631623);
               com.bulletclient.client.ui.bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, 7, 8, 2, 11, var9);
               com.bulletclient.client.ui.bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
                  var0,
                  var1.field_1772,
                  com.bulletclient.client.ui.bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1.field_1772, var2.source.kind().name() + " SNAPSHOT", 156),
                  14,
                  7,
                  var9
               );
               String var10 = var3 == null ? "not received" : "last seen " + Math.max(0L, (System.nanoTime() - var3.receivedAt()) / 1000000000L) + "s ago";
               com.bulletclient.client.ui.bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
                  var0, var1.field_1772, com.bulletclient.client.ui.bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1.field_1772, var10, 156), 14, 20, -4931374
               );
               if (var3 != null) {
                  for (int var11 = 0; var11 < var3.items().size(); var11++) {
                     int var12 = 8 + var11 % 9 * 18;
                     int var13 = 34 + var11 / 9 * 18;
                     com.bulletclient.client.ui.bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var12, var13, 16, 16, 2, -14340549);
                     class_1799 var14 = (class_1799)var3.items().get(var11);
                     if (!var14.method_7960()) {
                        var0.method_51427(var14, var12, var13);
                        var0.method_51431(var1.field_1772, var14, var12, var13);
                     }
                  }

                  boolean var18 = var3.items().stream().allMatch(class_1799::method_7960);
                  com.bulletclient.client.ui.bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
                     var0,
                     var1.field_1772,
                     com.bulletclient.client.ui.bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
                        var1.field_1772, var18 ? "Last received: empty" : "Historical view / may have changed", 164
                     ),
                     8,
                     var6 - 10,
                     -6312253
                  );
                  return;
               }

               com.bulletclient.client.ui.bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
                  var0,
                  var1.field_1772,
                  com.bulletclient.client.ui.bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1.field_1772, "Contents are unknown", 164),
                  8,
                  36,
                  -1643790
               );
               com.bulletclient.client.ui.bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
                  var0,
                  var1.field_1772,
                  com.bulletclient.client.ui.bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1.field_1772, "Open normally within reach", 164),
                  8,
                  49,
                  -6312253
               );
            } finally {
               var8.popMatrix();
            }
         }
      }
   }

   private record bkctflqpmnptkckehdv(
      bytteyvhngibwugnnoe.bkctflqpmnptkckehdv source,
      bkrdhceilmpkebderhj.benumylyzzmtucdkghr<class_1799> entry,
      long capturedAt,
      Object level,
      Object connection,
      Object player
   ) {
   }
}
