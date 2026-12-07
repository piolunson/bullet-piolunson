package com.bulletclient.client.util;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public final class bsuxkyyvkoqvlntarli {
   private bsuxkyyvkoqvlntarli() {
   }

   public static bsuxkyyvkoqvlntarli.bkctflqpmnptkckehdv bhchzcpptyvoksmewkr(boolean var0, boolean var1, boolean var2) {
      if (var0) {
         return bsuxkyyvkoqvlntarli.bkctflqpmnptkckehdv.FEATURES;
      } else if (var1) {
         return bsuxkyyvkoqvlntarli.bkctflqpmnptkckehdv.TERRAIN_REVEAL;
      } else {
         return var2 ? bsuxkyyvkoqvlntarli.bkctflqpmnptkckehdv.OVERLAYS : bsuxkyyvkoqvlntarli.bkctflqpmnptkckehdv.FEATURES;
      }
   }

   public static <T> void bkctflqpmnptkckehdv(
      bsuxkyyvkoqvlntarli.bkctflqpmnptkckehdv var0,
      Iterable<T> var1,
      Predicate<T> var2,
      Function<T, bsuxkyyvkoqvlntarli.bkctflqpmnptkckehdv> var3,
      Consumer<T> var4
   ) {
      for (Object var6 : var1) {
         if (var2.test(var6) && var3.apply(var6) == var0) {
            var4.accept(var6);
         }
      }
   }

   public static enum bkctflqpmnptkckehdv {
      FEATURES,
      TERRAIN_REVEAL,
      OVERLAYS;
   }
}
