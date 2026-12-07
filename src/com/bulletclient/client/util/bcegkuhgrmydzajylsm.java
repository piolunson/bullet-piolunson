package com.bulletclient.client.util;

public final class bcegkuhgrmydzajylsm {
   private bcegkuhgrmydzajylsm() {
   }

   public static boolean bkctflqpmnptkckehdv(
      bcegkuhgrmydzajylsm.bkctflqpmnptkckehdv var0, int var1, int var2, int var3, int var4, boolean var5, int var6, int var7, int var8
   ) {
      if (var0 != null && var1 >= 0 && var2 >= 0 && var3 >= 0 && var4 >= 0 && var8 >= 0) {
         if (!var5 || var6 > 0 && var7 >= 0 && var7 < var6 && (long)var6 - var7 > var8) {
            return switch (var0) {
               case PRESERVE -> var1 > 0 ? var3 >= var1 : var3 == 0 && var4 >= var2;
               case FASTEST -> true;
               case SILK_TOUCH -> var3 > 0;
               case FORTUNE -> var3 == 0 && var4 > 0;
            };
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static enum bkctflqpmnptkckehdv {
      PRESERVE,
      FASTEST,
      SILK_TOUCH,
      FORTUNE;
   }
}
