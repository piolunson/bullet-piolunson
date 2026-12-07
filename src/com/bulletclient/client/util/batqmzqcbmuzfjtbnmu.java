package com.bulletclient.client.util;

public final class batqmzqcbmuzfjtbnmu {
   private batqmzqcbmuzfjtbnmu() {
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, boolean var1, double var2, boolean var4, boolean var5, double var6) {
      if (!Double.isFinite(var2)) {
         return false;
      } else if (!var4) {
         return true;
      } else {
         return var0 && var1 != var5 ? var1 : var2 < var6;
      }
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, boolean var1, double var2, boolean var4, double var5, double var7) {
      if (!Double.isFinite(var2)) {
         return false;
      } else {
         return var0 && var1 != var4 ? var1 : var5 > var2 - Math.max(0.0, var7);
      }
   }
}
