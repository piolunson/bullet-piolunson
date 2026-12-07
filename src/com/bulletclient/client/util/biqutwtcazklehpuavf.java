package com.bulletclient.client.util;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.ToLongFunction;

public final class biqutwtcazklehpuavf {
   private biqutwtcazklehpuavf() {
   }

   public static <T> void bkctflqpmnptkckehdv(List<T> var0, long var1, ToLongFunction<T> var3, Consumer<T> var4) {
      int var5 = 0;

      while (var5 < var0.size()) {
         Object var6 = var0.get(var5);
         if (var1 > var3.applyAsLong(var6)) {
            var0.remove(var5);
            var4.accept(var6);
         } else {
            var5++;
         }
      }
   }
}
