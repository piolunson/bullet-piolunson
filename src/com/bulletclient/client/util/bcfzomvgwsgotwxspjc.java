package com.bulletclient.client.util;

public final class bcfzomvgwsgotwxspjc {
   private bcfzomvgwsgotwxspjc() {
   }

   public static long bkctflqpmnptkckehdv(boolean var0, boolean var1, int var2, int var3, double var4) {
      return bkctflqpmnptkckehdv(
         var0 ? bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv.ADAPTIVE : bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv.CLASSIC, var1, var2, var3, var4
      );
   }

   public static long bkctflqpmnptkckehdv(bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv var0, boolean var1, int var2, int var3, double var4) {
      long var6 = Math.round(Math.max(175.0, 220.0 + var2 * 40.0 + var4 * 60.0));
      return var6 + (var1 && var0 == bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv.CLASSIC ? Math.max(0, var3) : 0L);
   }

   public static int benumylyzzmtucdkghr(boolean var0, boolean var1, int var2, int var3) {
      if (!var1) {
         return 0;
      } else {
         int var4 = Math.max(0, var3);
         return var0 ? Math.max(Math.max(0, var2), var4) : var4;
      }
   }

   public static boolean bkctflqpmnptkckehdv(bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv var0, boolean var1) {
      return var1 && var0 == bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv.RESPONSIVE;
   }

   public static long bkctflqpmnptkckehdv(bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv var0, boolean var1, int var2, int var3, long var4, long var6) {
      if (!var1) {
         return 0L;
      } else {
         long var8 = Math.max(0, var3);
         if (var0 == bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv.CLASSIC) {
            return var8;
         } else {
            long var10 = Math.max(0L, var6);
            long var12 = bdmvtagzavpyabgrtov(Math.max(0, var2), var10);
            long var14 = var0 == bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv.RESPONSIVE ? bdmvtagzavpyabgrtov(Math.max(0L, var4), var10) : 0L;
            return Math.max(var8, Math.max(var12, var14));
         }
      }
   }

   private static long bdmvtagzavpyabgrtov(long var0, long var2) {
      return var0 > var2 ? var0 - var2 : 0L;
   }

   public static enum bkctflqpmnptkckehdv {
      CLASSIC,
      ADAPTIVE,
      RESPONSIVE;
   }
}
