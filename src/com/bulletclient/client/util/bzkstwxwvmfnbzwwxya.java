package com.bulletclient.client.util;

import java.util.function.Predicate;
import java.util.function.UnaryOperator;

public final class bzkstwxwvmfnbzwwxya {
   private bzkstwxwvmfnbzwwxya() {
   }

   public static double bhchzcpptyvoksmewkr(double var0, double var2, double var4) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4)) {
         double var6 = Math.max(0.0, Math.min(1.0, var4 / 100.0));
         return var0 + (var2 - var0) * var6;
      } else {
         return var0;
      }
   }

   public static <T> T bkctflqpmnptkckehdv(T var0, T var1, Predicate<T> var2) {
      return bkctflqpmnptkckehdv((T)var0, (T)var1, UnaryOperator.identity(), var2);
   }

   public static <T> T bkctflqpmnptkckehdv(T var0, T var1, UnaryOperator<T> var2, Predicate<T> var3) {
      Object var4 = var0 == null ? null : var2.apply(var0);
      if (var4 != null && var3.test(var4)) {
         return (T)var4;
      } else {
         var4 = var1 == null ? null : var2.apply(var1);
         return (T)(var4 != null && var3.test(var4) ? var4 : null);
      }
   }
}
