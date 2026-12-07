package com.bulletclient.client.util;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

public final class bbjytrorpnyzhkjrrpx {
   private bbjytrorpnyzhkjrrpx() {
   }

   public static bbjytrorpnyzhkjrrpx.bkctflqpmnptkckehdv bqvdvpmbaqjnapcphxm(Object var0, Object var1) {
      if (var1 == null) {
         return bbjytrorpnyzhkjrrpx.bkctflqpmnptkckehdv.UNLOADED;
      } else {
         return var0 == var1 ? bbjytrorpnyzhkjrrpx.bkctflqpmnptkckehdv.CURRENT : bbjytrorpnyzhkjrrpx.bkctflqpmnptkckehdv.CHANGED;
      }
   }

   public static <T> int bkctflqpmnptkckehdv(
      List<T> var0, Function<T, bbjytrorpnyzhkjrrpx.bkctflqpmnptkckehdv> var1, BiConsumer<T, bbjytrorpnyzhkjrrpx.bkctflqpmnptkckehdv> var2
   ) {
      int var3 = var0.size();
      int var4 = 0;

      for (int var5 = 0; var5 < var3; var5++) {
         Object var6 = var0.get(var5);
         bbjytrorpnyzhkjrrpx.bkctflqpmnptkckehdv var7 = (bbjytrorpnyzhkjrrpx.bkctflqpmnptkckehdv)var1.apply(var6);
         if (var7 == bbjytrorpnyzhkjrrpx.bkctflqpmnptkckehdv.CURRENT) {
            if (var4 != var5) {
               var0.set(var4, var6);
            }

            var4++;
         } else {
            var2.accept(var6, var7);
         }
      }

      for (int var8 = var3 - 1; var8 >= var4; var8--) {
         var0.remove(var8);
      }

      return var3 - var4;
   }

   public static enum bkctflqpmnptkckehdv {
      CURRENT,
      CHANGED,
      UNLOADED;
   }
}
