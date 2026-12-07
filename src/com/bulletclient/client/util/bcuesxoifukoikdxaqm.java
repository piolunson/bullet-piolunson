package com.bulletclient.client.util;

public final class bcuesxoifukoikdxaqm {
   private bcuesxoifukoikdxaqm() {
   }

   public static int bosdmaisuxpyedaqqvy(int var0) {
      if (var0 >= 0 && var0 <= 8) {
         int var1 = com.bulletclient.client.module.modules.combat.bssjifcbliuubueddkh.bztadlqujknlfqntywz(var0);
         int var2 = com.bulletclient.client.module.modules.combat.bupjcdexpmkvgzzrtxp.bztadlqujknlfqntywz(var0);
         if (var1 >= 0 && var1 <= 8 && var1 != var0) {
            return var1;
         } else {
            return var2 >= 0 && var2 <= 8 ? var2 : var0;
         }
      } else {
         return var0;
      }
   }
}
