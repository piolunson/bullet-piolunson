package com.bulletclient.client.util;

import java.util.function.IntPredicate;

public final class bbjludtzcdgsktxphxe {
   private bbjludtzcdgsktxphxe() {
   }

   public static boolean bkctflqpmnptkckehdv(IntPredicate var0, IntPredicate var1) {
      if (var0 != null && var1 != null) {
         for (int var2 = 0; var2 < 9; var2++) {
            if (var0.test(var2) && var1.test(var2)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
