package com.bulletclient.client.util;

public final class bqaczkelxcmkfzsfgvu {
   private static final String bgxqopwhxnwnuxvucek = "net.minecraft.network.protocol.game.";

   private bqaczkelxcmkfzsfgvu() {
   }

   public static String byujcccqxqocacdifvs(String var0) {
      if (var0 != null && var0.startsWith("net.minecraft.network.protocol.game.")) {
         String var1 = var0.substring("net.minecraft.network.protocol.game.".length());
         return var1.length() <= 180 && var1.matches("[A-Za-z0-9_.$]+") ? var1 : null;
      } else {
         return null;
      }
   }
}
