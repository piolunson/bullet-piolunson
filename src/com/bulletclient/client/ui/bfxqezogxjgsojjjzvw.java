package com.bulletclient.client.ui;

import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_332;

enum bfxqezogxjgsojjjzvw {
   CARD(2, 2, 252, 202),
   BADGE(1014, 2, 32, 32),
   FIELD(1014, 134, 218, 26),
   FIELD_FOCUSED(1014, 242, 218, 26),
   ACTION(1014, 350, 218, 27),
   ACTION_HOVER(1014, 462, 218, 27),
   ACTION_BUSY(1014, 574, 218, 27),
   PASTE(1014, 686, 40, 18),
   PASTE_HOVER(1178, 686, 40, 18);

   private static final class_2960 ATLAS = class_2960.method_60655("bullet-client", "textures/gui/activation-surfaces.png");
   private final int u;
   private final int v;
   private final int sourceWidth;
   private final int sourceHeight;

   private bfxqezogxjgsojjjzvw(int var3, int var4, int var5, int var6) {
      this.u = var3;
      this.v = var4;
      this.sourceWidth = var5 * 4;
      this.sourceHeight = var6 * 4;
   }

   void bkctflqpmnptkckehdv(class_332 var1, int var2, int var3, int var4, int var5, float var6) {
      int var7 = Math.round(255.0F * var6);
      if (var7 > 0) {
         var1.method_25293(
            class_10799.field_56883, ATLAS, var2, var3, this.u, this.v, var4, var5, this.sourceWidth, this.sourceHeight, 2048, 1024, var7 << 24 | 16777215
         );
      }
   }
}
