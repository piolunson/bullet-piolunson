package com.bulletclient.client.util;

import net.minecraft.class_2680;
import net.minecraft.class_3708;

public final class bvfdkggjqddsjbfwtoe {
   private bvfdkggjqddsjbfwtoe() {
   }

   public static boolean bgwhwihbukxgcmfkmlw(class_2680 var0, class_2680 var1) {
      if (var0 == null || var1 == null || var0.method_26204() != var1.method_26204()) {
         return false;
      } else {
         return var0.method_26204() instanceof class_3708 && var0.method_28498(class_3708.field_18006) && var1.method_28498(class_3708.field_18006)
            ? var0.method_11657(class_3708.field_18006, false) == var1.method_11657(class_3708.field_18006, false)
            : var0 == var1;
      }
   }
}
