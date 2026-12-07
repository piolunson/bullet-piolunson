package com.bulletclient.client.util;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public final class buehxemqrdvcwjveuhr {
   public static final int banvdyownnmlssmmvul = 3;

   private buehxemqrdvcwjveuhr() {
   }

   public static <T, P> buehxemqrdvcwjveuhr.bkctflqpmnptkckehdv<T, P> bkctflqpmnptkckehdv(List<T> var0, Function<T, P> var1, Predicate<P> var2) {
      int var3 = Math.min(3, var0.size());

      for (int var4 = 0; var4 < var3; var4++) {
         Object var5 = var0.get(var4);
         Object var6 = var1.apply(var5);
         if (var6 != null && var2.test(var6)) {
            return new buehxemqrdvcwjveuhr.bkctflqpmnptkckehdv<>((T)var5, (P)var6);
         }
      }

      return null;
   }

   public record bkctflqpmnptkckehdv<T, P>(T target, P plan) {
   }
}
