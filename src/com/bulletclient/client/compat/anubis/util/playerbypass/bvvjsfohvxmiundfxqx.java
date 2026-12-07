package com.bulletclient.client.compat.anubis.util.playerbypass;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_638;
import net.minecraft.class_4970.class_4971;

@Environment(EnvType.CLIENT)
final class bvvjsfohvxmiundfxqx {
   private static final int[][] byeyrcdgoiebgsjfhil = new int[][]{{0, 1, 0}, {0, -1, 0}, {0, 0, -1}, {0, 0, 1}, {1, 0, 0}, {-1, 0, 0}};

   private bvvjsfohvxmiundfxqx() {
   }

   static boolean bvgzgwrclrwtmyyzdmz(class_638 var0, int var1, int var2, int var3) {
      if (!bssjifcbliuubueddkh(var0, var1, var2, var3)) {
         return false;
      } else {
         for (int[] var7 : byeyrcdgoiebgsjfhil) {
            if (!bssjifcbliuubueddkh(var0, var1 + var7[0], var2 + var7[1], var3 + var7[2])) {
               return false;
            }
         }

         return true;
      }
   }

   private static boolean bssjifcbliuubueddkh(class_638 var0, int var1, int var2, int var3) {
      if (var2 >= var0.method_32891() && var2 <= var0.method_31597()) {
         class_2818 var4 = var0.method_2935().method_2857(var1, var3, class_2806.field_12803, false);
         if (var4 == null) {
            return false;
         } else {
            class_2826 var5 = var4.method_38259(var4.method_31603(var2));
            if (var5.method_38292()) {
               return false;
            } else if (!var5.method_12265().method_19526(class_4971::method_26215)) {
               return true;
            } else {
               for (int var6 = 0; var6 < 16; var6++) {
                  for (int var7 = 0; var7 < 16; var7++) {
                     for (int var8 = 0; var8 < 16; var8++) {
                        if (var5.method_12254(var8, var6, var7).method_26215()) {
                           return false;
                        }
                     }
                  }
               }

               return true;
            }
         }
      } else {
         return true;
      }
   }
}
