package com.bulletclient.client.util;

public final class bmxhdmsyyewusypwexs {
   public static final double bjnkyvhzoqqskbzhptd = 5.0;
   public static final double bkudmyzwbrlokvabuiv = 10.0;
   public static final double bubywcmwavfabwlofjv = 0.5;
   private static final double bdvtbranphncwkedhrl = 1.0E-6;

   private bmxhdmsyyewusypwexs() {
   }

   public static bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(boolean var0, boolean var1, double var2, double var4, double var6, double var8) {
      if (!var0) {
         return bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv.ALLOW;
      } else if (!bsxubcxqdnuuobulofm(var2, var4, var6, var8)) {
         return bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv.UNKNOWN;
      } else if (var1 && var2 > 0.0 && var2 + 0.5 >= var4 + var6) {
         return bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv.SELF_LETHAL;
      } else {
         return var2 > var8 ? bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv.SELF_LIMIT : bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv.ALLOW;
      }
   }

   public static bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(double var0, double var2, double var4, double var6) {
      if (!bsxubcxqdnuuobulofm(var0, var2, var4, var6)) {
         return bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv.UNKNOWN;
      } else if (var0 > 0.0 && var0 + 0.5 >= var2 + var4) {
         return bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv.FRIEND_LETHAL;
      } else {
         return var0 > var6 ? bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv.FRIEND_LIMIT : bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv.ALLOW;
      }
   }

   public static boolean bxncoqjatpdqxpxgouc(double var0, double var2, double var4) {
      return !bcudvbdttacvnqiwvuu(var0) || !bcudvbdttacvnqiwvuu(var2) || !bcudvbdttacvnqiwvuu(var4) || var0 > 1.0E-6 || var2 > 1.0E-6 || var4 * var4 > 1.0E-6;
   }

   public static boolean bvvjsfohvxmiundfxqx(double var0, double var2, double var4, double var6) {
      if (bcudvbdttacvnqiwvuu(var0) && bcudvbdttacvnqiwvuu(var2) && bcudvbdttacvnqiwvuu(var4) && bcudvbdttacvnqiwvuu(var6)) {
         double var8 = Math.sqrt(Math.max(var2, var4));
         double var10 = 10.0 + 2.0 * var8 + var6 + 0.25;
         return var0 <= var10 * var10;
      } else {
         return true;
      }
   }

   public static boolean bcudvbdttacvnqiwvuu(double var0) {
      return Double.isFinite(var0) && var0 >= 0.0;
   }

   private static boolean bsxubcxqdnuuobulofm(double var0, double var2, double var4, double var6) {
      return bcudvbdttacvnqiwvuu(var0)
         && Double.isFinite(var2)
         && var2 > 0.0
         && bcudvbdttacvnqiwvuu(var4)
         && bcudvbdttacvnqiwvuu(var6)
         && Double.isFinite(var2 + var4);
   }

   public static enum bkctflqpmnptkckehdv {
      ALLOW,
      UNKNOWN,
      SELF_LIMIT,
      SELF_LETHAL,
      FRIEND_LIMIT,
      FRIEND_LETHAL;
   }
}
