package com.bulletclient.client.util.sky;

public final class bfxqezogxjgsojjjzvw {
   public static final String bsisytzeyjeyzwfquea = "Crimson";

   private bfxqezogxjgsojjjzvw() {
   }

   public static String[] bmwdyiontyuvwydnbbh() {
      return new String[]{"Crimson", "Azure", "Vesper"};
   }

   public static boolean bceshbgawqaxmizvrdy(String var0) {
      return "Crimson".equals(var0) || "Azure".equals(var0) || "Vesper".equals(var0);
   }

   public static String bplqzitsvjxtbyiqjgk(String var0) {
      return "/assets/bulletclient/textures/sky/owned/" + switch (var0) {
         case "Crimson" -> "crimson";
         case "Azure" -> "azure";
         case "Vesper" -> "vesper";
         default -> throw new IllegalArgumentException("Unknown Bullet skybox");
      } + ".png";
   }

   public static String bnqzpnptqapaitarjbr(String var0) {
      if (bceshbgawqaxmizvrdy(var0)) {
         return var0;
      } else if (var0 == null) {
         return "Crimson";
      } else {
         return switch (var0) {
            case "Lake", "Cloud Space", "Underwater", "Emerald", "Void", "Deep Space" -> "Azure";
            case "Aurora", "Nebula", "Twilight", "Cloudscape", "Daybreak", "Clear Evening" -> "Vesper";
            default -> "Crimson";
         };
      }
   }

   public static int bmvcicxvrzrtqyzcpvy(String var0) {
      return switch (var0) {
         case "Azure" -> 1;
         case "Vesper" -> 2;
         default -> 0;
      };
   }
}
