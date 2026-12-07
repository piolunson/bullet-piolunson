package com.bulletclient.client.util;

public final class brunfjlqjtmxsooqzzx {
   public static boolean benumylyzzmtucdkghr(String var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      if (!"Spear".equals(var0)) {
         return "Weapons".equals(var0) && var4 ? true : benumylyzzmtucdkghr(var0, var1, var2, var3, var5);
      } else {
         return var4 || var5;
      }
   }

   private brunfjlqjtmxsooqzzx() {
   }

   public static boolean bkctflqpmnptkckehdv(String var0, boolean var1, boolean var2, boolean var3) {
      return var1 && var2 && var3 && ("Weapons".equals(var0) || "Mace".equals(var0));
   }

   public static boolean benumylyzzmtucdkghr(String var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      if (var0 == null) {
         return false;
      } else {
         return switch (var0) {
            case "Any" -> true;
            case "Weapons" -> var1 || var2 || var3 || var4;
            case "Sword" -> var1;
            case "Axe" -> var2;
            case "Mace" -> var3 || var4;
            default -> false;
         };
      }
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, int var1, boolean var2, boolean var3) {
      return var0 && (var1 <= 0 || !var2 && !var3);
   }
}
