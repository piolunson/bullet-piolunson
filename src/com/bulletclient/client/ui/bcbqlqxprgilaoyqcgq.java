package com.bulletclient.client.ui;

import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public enum bcbqlqxprgilaoyqcgq {
   TILE,
   GEAR,
   ACCOUNT,
   THEMES,
   SLIDERS,
   CONFIGS,
   COMBAT,
   MACE,
   CART,
   CRYSTAL,
   MOVEMENT,
   EYE,
   WORLD,
   TARGET,
   SHIELD,
   KEYBOARD,
   TIMER,
   LIST;

   private static final int ATLAS_SIZE = 1024;
   private static final int[] SIZES = new int[]{128, 96, 80, 64, 48, 40, 32, 24, 20, 16, 12, 8};
   private static final class_2960 ATLAS = class_2960.method_60655("bulletclient", "textures/gui/settings_icons.png");
   private static final bcbqlqxprgilaoyqcgq.bkctflqpmnptkckehdv[][] REGIONS = brnfjuguebynmpjigzo();

   private static bcbqlqxprgilaoyqcgq.bkctflqpmnptkckehdv[][] brnfjuguebynmpjigzo() {
      int var0 = values().length;
      bcbqlqxprgilaoyqcgq.bkctflqpmnptkckehdv[][] var1 = new bcbqlqxprgilaoyqcgq.bkctflqpmnptkckehdv[SIZES.length][var0];
      int var2 = 2;
      int var3 = 2;
      int var4 = 0;

      for (int var5 = 0; var5 < SIZES.length; var5++) {
         int var6 = SIZES[var5];

         for (int var7 = 0; var7 < var0; var7++) {
            if (var2 + var6 + 2 > 1024) {
               var2 = 2;
               var3 += var4 + 4;
               var4 = 0;
            }

            var1[var5][var7] = new bcbqlqxprgilaoyqcgq.bkctflqpmnptkckehdv(var2, var3);
            var2 += var6 + 4;
            var4 = Math.max(var4, var6);
         }
      }

      return var1;
   }

   void bkctflqpmnptkckehdv(class_332 var1, float var2, float var3, float var4, int var5) {
      double var6 = bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv(var1, var4);
      int var8 = 0;

      while (var8 + 1 < SIZES.length && SIZES[var8 + 1] >= var6) {
         var8++;
      }

      int var9 = SIZES[var8];
      bcbqlqxprgilaoyqcgq.bkctflqpmnptkckehdv var10 = REGIONS[var8][this.ordinal()];
      Matrix3x2fStack var11 = var1.method_51448();
      var11.pushMatrix();

      try {
         var11.translate(var2, var3);
         var11.scale(var4 / var9, var4 / var9);
         var1.method_25291(class_10799.field_56883, ATLAS, 0, 0, var10.x(), var10.y(), var9, var9, 1024, 1024, var5);
      } finally {
         var11.popMatrix();
      }
   }

   private record bkctflqpmnptkckehdv(int x, int y) {
   }
}
