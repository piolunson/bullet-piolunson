package com.bulletclient.client.util;

public final class bkbpqntxdpwqeeamyio {
   public static final String bihfqtvbmxntzfwvlge = "Fluid Plasma";
   public static final String bclkamiuyqlnxlgzpty = "Hand Chams";

   private bkbpqntxdpwqeeamyio() {
   }

   public static String[] bjmgdewlwmelijbjdhk() {
      return new String[]{"Fluid Plasma", "Dark Energy", "Caustics"};
   }

   public static String bnqzpnptqapaitarjbr(String var0) {
      if (var0 == null) {
         return "Fluid Plasma";
      } else {
         return switch (var0) {
            case "Dark Energy", "Lightning", "Neon" -> "Dark Energy";
            case "Caustics", "Caustic" -> "Caustics";
            default -> "Fluid Plasma";
         };
      }
   }

   public static blsagclgmzaezhezdfp.benumylyzzmtucdkghr btdhkioymrihypufata(String var0) {
      String var1 = bnqzpnptqapaitarjbr(var0);

      return switch (var1) {
         case "Dark Energy" -> blsagclgmzaezhezdfp.benumylyzzmtucdkghr.PLASMA;
         case "Caustics" -> blsagclgmzaezhezdfp.benumylyzzmtucdkghr.CAUSTIC;
         default -> blsagclgmzaezhezdfp.benumylyzzmtucdkghr.LAVA;
      };
   }
}
