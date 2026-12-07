package com.bulletclient.client.util;

import java.util.function.Supplier;

public final class btdchorvxtjshyevxqm {
   private btdchorvxtjshyevxqm() {
   }

   public static boolean bkctflqpmnptkckehdv(
      btdchorvxtjshyevxqm.bkctflqpmnptkckehdv var0, Object var1, Object var2, Object var3, Object var4, int var5, boolean var6
   ) {
      if (var6
         && var0 != null
         && var1 != null
         && var2 != null
         && var3 != null
         && var4 != null
         && var0.player() == var1
         && var0.world() == var2
         && var0.connection() == var3
         && var0.target() == var4) {
         long var7 = (long)var5 - var0.tick();
         return var7 >= 0L && var7 <= 1L;
      } else {
         return false;
      }
   }

   public static <T> T bkctflqpmnptkckehdv(T var0, T var1, Supplier<T> var2) {
      return (T)(var0 != null ? var0 : (var1 != null ? var1 : var2.get()));
   }

   public record bkctflqpmnptkckehdv(Object player, Object world, Object connection, Object target, int tick) {
   }
}
