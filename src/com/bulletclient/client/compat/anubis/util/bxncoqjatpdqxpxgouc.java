package com.bulletclient.client.compat.anubis.util;

import java.util.function.UnaryOperator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bxncoqjatpdqxpxgouc {
   private static volatile UnaryOperator<String> bjxtoykghknasvxuffp = UnaryOperator.identity();

   private bxncoqjatpdqxpxgouc() {
   }

   public static String bxgooclidzwohpzvqfu(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String var1 = (String)bjxtoykghknasvxuffp.apply(var0);
         return var1 != null ? var1 : var0;
      }
   }

   public static void bkctflqpmnptkckehdv(UnaryOperator<String> var0) {
      bjxtoykghknasvxuffp = var0 != null ? var0 : UnaryOperator.identity();
   }
}
