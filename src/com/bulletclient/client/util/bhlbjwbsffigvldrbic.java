package com.bulletclient.client.util;

public final class bhlbjwbsffigvldrbic {
   private bhlbjwbsffigvldrbic() {
   }

   public static boolean bqhcxaslpblamfqumtx(String var0) {
      return "Any".equals(var0) || "Weapons".equals(var0) || "Spear".equals(var0);
   }

   public static boolean brietsrkfcnhivepayz(String var0) {
      return bqhcxaslpblamfqumtx(var0) || "Sword".equals(var0) || "Mace".equals(var0);
   }

   public static boolean bfxqezogxjgsojjjzvw(String var0, boolean var1, boolean var2) {
      return bqhcxaslpblamfqumtx(var0) || "Sword".equals(var0) && var1 || "Mace".equals(var0) && var2;
   }

   public static boolean bkctflqpmnptkckehdv(double var0, double var2, boolean var4, double var5, double var7) {
      return bynbjgzgcihkvggelze.bvdpwmeksstpuskuqac(var0, var5, var7) && Double.isFinite(var2) && !(var2 < 1.0) && !(var2 > 3.0)
         ? var4 || var0 <= Math.min(var2, var7)
         : false;
   }
}
