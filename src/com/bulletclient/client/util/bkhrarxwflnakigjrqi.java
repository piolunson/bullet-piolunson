package com.bulletclient.client.util;

import net.minecraft.class_10584;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;

public final class bkhrarxwflnakigjrqi {
   private bkhrarxwflnakigjrqi() {
   }

   public static class_243 boaaprbgylwfknkioeb(class_1297 var0) {
      class_243 var1 = com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi.bpywisneejwqpwojmfi(var0);
      if (var1 != null) {
         return var1;
      } else {
         class_10584 var2 = var0.method_66233();
         return var2 != null && var2.method_66270() ? var2.method_66265() : var0.method_73189();
      }
   }

   public static class_238 bgjteigzdwujuwlzuto(class_1297 var0) {
      class_243 var1 = boaaprbgylwfknkioeb(var0);
      return var0.method_5829().method_997(var1.method_1020(var0.method_73189()));
   }

   public static double bqwldmlztkweodsmmvg(class_1297 var0) {
      return boaaprbgylwfknkioeb(var0).method_1022(var0.method_73189());
   }
}
