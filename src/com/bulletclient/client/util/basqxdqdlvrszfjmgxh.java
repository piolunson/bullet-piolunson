package com.bulletclient.client.util;

import java.util.Collection;
import java.util.function.Function;

public final class basqxdqdlvrszfjmgxh {
   private basqxdqdlvrszfjmgxh() {
   }

   public static <T> int bkctflqpmnptkckehdv(Collection<T> var0, Object var1, Function<? super T, ?> var2) {
      if (var1 != null && !var0.isEmpty()) {
         int var3 = var0.size();
         var0.removeIf(var2x -> var1.equals(var2.apply(var2x)));
         return var3 - var0.size();
      } else {
         return 0;
      }
   }

   public static <T> void benumylyzzmtucdkghr(Collection<T> var0, T var1, Function<? super T, ?> var2) {
      bkctflqpmnptkckehdv(var0, var2.apply(var1), var2);
      var0.add(var1);
   }
}
