package com.bulletclient.client.util;

public final class bdtapkohozqndhtcbog {
   private bdtapkohozqndhtcbog() {
   }

   public static String bkctflqpmnptkckehdv(boolean var0, String var1, bdtapkohozqndhtcbog.bkctflqpmnptkckehdv var2, String var3, String var4, String var5) {
      if (!var0) {
         return var1;
      } else {
         String var6 = switch (var2) {
            case SWORD -> var3;
            case AXE -> var4;
            case MACE -> var5;
            case OTHER -> "Global";
         };
         return "Global".equals(var6) ? var1 : var6;
      }
   }

   public static boolean benumylyzzmtucdkghr(String var0, boolean var1, boolean var2) {
      if (var0 == null) {
         return false;
      } else {
         return switch (var0) {
            case "Automatic" -> true;
            case "Hold Attack" -> var1;
            case "Hold Use" -> var2;
            case "Either Button" -> var1 || var2;
            default -> false;
         };
      }
   }

   public static boolean bfxqezogxjgsojjjzvw(String var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      return (!var3 || !var4) && benumylyzzmtucdkghr(var0, var1, var2);
   }

   public static String btdchorvxtjshyevxqm(String var0) {
      if ("Hold Attack".equals(var0)) {
         return "Waiting for attack button";
      } else if ("Hold Use".equals(var0)) {
         return "Waiting for use button";
      } else {
         return "Either Button".equals(var0) ? "Waiting for attack or use button" : "Blocked: unknown activation profile";
      }
   }

   public static double btaomodwytqnozbssan(double var0, double var2, double var4, double var6) {
      double var8 = Math.hypot(var0, var2);
      double var10 = Math.hypot(var4, var6);
      if (Double.isFinite(var8) && Double.isFinite(var10) && !(var8 <= 0.0) && !(var10 <= 0.0)) {
         double var12 = var0 / var8 * (var4 / var10) + var2 / var8 * (var6 / var10);
         return Math.acos(Math.max(-1.0, Math.min(1.0, var12)));
      } else {
         return Math.PI;
      }
   }

   public static boolean bkctflqpmnptkckehdv(String var0, boolean var1, boolean var2, boolean var3, float var4) {
      return "Wait".equals(var0) && var1 && var2 && !var3 && Float.isFinite(var4) && var4 > 0.0F;
   }

   public static enum bkctflqpmnptkckehdv {
      SWORD,
      AXE,
      MACE,
      OTHER;
   }
}
