package com.bulletclient.client.util;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class bjsgadaoxdgypzjgjtj {
   private bjsgadaoxdgypzjgjtj() {
   }

   public static <T> void bkctflqpmnptkckehdv(Supplier<T> var0, Supplier<T> var1, Consumer<T> var2, Consumer<T> var3, Runnable var4) {
      Object var5 = var0.get();
      Object var6 = var1.get();

      try {
         var4.run();
      } finally {
         try {
            var2.accept(var5);
         } finally {
            var3.accept(var6);
         }
      }
   }

   public static <T> boolean bkctflqpmnptkckehdv(Supplier<T> var0, Supplier<T> var1, Consumer<T> var2, Consumer<T> var3, T var4, T var5, Runnable var6) {
      if (var4 != null && var5 != null) {
         Objects.requireNonNull(var0);
         Objects.requireNonNull(var1);
         Objects.requireNonNull(var2);
         Objects.requireNonNull(var3);
         Objects.requireNonNull(var6);
         Object var7 = var0.get();
         Object var8 = var1.get();

         boolean var9;
         try {
            var2.accept(var4);
            var3.accept(var5);
            var6.run();
            var9 = true;
         } finally {
            try {
               var2.accept(var7);
            } finally {
               var3.accept(var8);
            }
         }

         return var9;
      } else {
         return false;
      }
   }
}
