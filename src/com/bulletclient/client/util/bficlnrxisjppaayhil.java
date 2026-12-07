package com.bulletclient.client.util;

import java.util.function.IntPredicate;

public final class bficlnrxisjppaayhil {
   public static final String bhginhblqkwaahevkjj = "hotbar_slots";
   public static final int bsuwgilsnkwesmumdxe = 9;
   public static final int bhhmdtqhgwhpqiqqorj = 511;

   private bficlnrxisjppaayhil() {
   }

   public static int bvkoqxjmaylrctwytgg(int var0) {
      return var0 >= 0 && var0 < 9 ? 1 << var0 : 0;
   }

   public static boolean bcebykedvxwksxbvczp(int var0, int var1) {
      return (var0 & bvkoqxjmaylrctwytgg(var1)) != 0;
   }

   public static int benumylyzzmtucdkghr(int var0, IntPredicate var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         if (bcebykedvxwksxbvczp(var0, var2) && var1.test(var2)) {
            return var2;
         }
      }

      return -1;
   }
}
