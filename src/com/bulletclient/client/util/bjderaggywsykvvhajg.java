package com.bulletclient.client.util;

import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_7833;

public final class bjderaggywsykvvhajg {
   private static final class_2960 bacmgzamismnnqhrfuh = class_2960.method_60656("textures/entity/player/wide/steve.png");
   private static final class_2960 bdijmrjiwdxtvgmohtx = class_2960.method_60655("bullet-client", "textures/white.png");

   private bjderaggywsykvvhajg() {
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_1297 var2, class_243 var3, int var4, float var5) {
      if (var2 != null
         && var3 != null
         && Double.isFinite(var3.field_1352)
         && Double.isFinite(var3.field_1351)
         && Double.isFinite(var3.field_1350)
         && Float.isFinite(var5)
         && !(var5 <= 0.0F)) {
         class_243 var6 = bgcwxjkavapwgrndxbe.bmhjhibygxraoufyqjg();
         if (var6 != null && Double.isFinite(var6.field_1352) && Double.isFinite(var6.field_1351) && Double.isFinite(var6.field_1350)) {
            class_238 var7 = new class_238(
               var3.field_1352 - 0.65, var3.field_1351 - 0.05, var3.field_1350 - 0.65, var3.field_1352 + 0.65, var3.field_1351 + 1.85, var3.field_1350 + 0.65
            );
            if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var7)
               && !bnjcsecaoskfwygvasg.bzujzkwqutjsgvveokp(
                  var6.field_1352 - var3.field_1352, var6.field_1351 - var3.field_1351, var6.field_1350 - var3.field_1350
               )) {
               float var8 = var2.method_36454();
               if (Float.isFinite(var8)) {
                  float var9 = class_310.method_1551().method_61966().method_60637(false);
                  if (!Float.isFinite(var9)) {
                     var9 = 0.0F;
                  }

                  class_243 var10 = var2.method_18798();
                  float var11 = (float)Math.min(0.65, Math.sqrt(var10.field_1352 * var10.field_1352 + var10.field_1350 * var10.field_1350) * 4.0);
                  if (!Float.isFinite(var11)) {
                     var11 = 0.0F;
                  }

                  float var12 = (float)Math.cos((var2.field_6012 + var9) * 0.65) * var11;
                  float var13 = var2 instanceof class_1309 var14 ? buyqnnfipfccvsmjvwp(var14.method_5791() - var8) : 0.0F;
                  float var19 = Float.isFinite(var2.method_36455()) ? Math.max(-70.0F, Math.min(70.0F, var2.method_36455())) : 0.0F;
                  var5 = Math.max(0.0F, Math.min(0.9F, var5));
                  var0.method_22903();

                  try {
                     var0.method_22904(var3.field_1352 - var6.field_1352, var3.field_1351 - var6.field_1351, var3.field_1350 - var6.field_1350);
                     var0.method_22907(class_7833.field_40716.rotationDegrees(180.0F - var8));
                     var0.method_22905(0.05625F, 0.05625F, 0.05625F);
                     bkctflqpmnptkckehdv(var0, var1, bdijmrjiwdxtvgmohtx, var4, var5 * 0.035F, 1.09F, true, var12, var13, var19);
                     bkctflqpmnptkckehdv(var0, var1, bdijmrjiwdxtvgmohtx, var4, var5 * 0.075F, 1.045F, true, var12, var13, var19);
                     bkctflqpmnptkckehdv(var0, var1, bacmgzamismnnqhrfuh, -1, var5, 1.0F, false, var12, var13, var19);
                  } finally {
                     var0.method_22909();
                  }
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_4587 var0, class_4597 var1, class_2960 var2, int var3, float var4, float var5, boolean var6, float var7, float var8, float var9
   ) {
      int var10 = Math.round(var4 * 255.0F) << 24 | var3 & 16777215;

      for (int var11 = 0; var11 < bnjcsecaoskfwygvasg.bspeheozwwvxzwtistw(); var11++) {
         bnjcsecaoskfwygvasg.bkctflqpmnptkckehdv var12 = bnjcsecaoskfwygvasg.bndngovepvzafusnezu(var11);
         var0.method_22903();

         try {
            var0.method_46416(var12.pivotX(), var12.pivotY(), var12.pivotZ());
            if (var11 == 0) {
               var0.method_22907(class_7833.field_40716.rotationDegrees(-Math.max(-70.0F, Math.min(70.0F, var8))));
               var0.method_22907(class_7833.field_40714.rotationDegrees(-var9));
            } else if (var11 != 1) {
               float var13 = var11 != 2 && var11 != 5 ? var7 : -var7;
               var0.method_22907(class_7833.field_40714.rotation(var13));
            }

            if (var5 != 1.0F) {
               var0.method_46416(0.0F, var12.centerY(), 0.0F);
               var0.method_22905(var5, var5, var5);
               var0.method_46416(0.0F, -var12.centerY(), 0.0F);
            }

            bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var0, var1, var2, var12.vertices(), var10, var6);
         } finally {
            var0.method_22909();
         }
      }
   }

   private static float buyqnnfipfccvsmjvwp(float var0) {
      return !Float.isFinite(var0) ? 0.0F : (var0 % 360.0F + 540.0F) % 360.0F - 180.0F;
   }
}
