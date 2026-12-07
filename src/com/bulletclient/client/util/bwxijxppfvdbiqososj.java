package com.bulletclient.client.util;

public final class bwxijxppfvdbiqososj {
   private bwxijxppfvdbiqososj() {
   }

   public static int bzrspmuxkuhgbdloskz(int var0) {
      return var0 >= 0 && var0 < 9 ? 36 + var0 : -1;
   }

   public static boolean bnqzpnptqapaitarjbr(int var0) {
      return var0 >= 9 && var0 <= 35;
   }

   public static long btdhkioymrihypufata(int var0) {
      return Math.max(1000L, Math.min(4000L, 600L + 3L * Math.max(0, var0)));
   }

   public static bwxijxppfvdbiqososj.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      boolean var0, long var1, long var3, boolean var5, boolean var6, long var7, long var9
   ) {
      if (!var0 || var1 != var3 || !var5) {
         return bwxijxppfvdbiqososj.bkctflqpmnptkckehdv.ABORTED;
      } else if (var6) {
         return bwxijxppfvdbiqososj.bkctflqpmnptkckehdv.CONFIRMED;
      } else {
         return var7 >= var9 ? bwxijxppfvdbiqososj.bkctflqpmnptkckehdv.TIMED_OUT : bwxijxppfvdbiqososj.bkctflqpmnptkckehdv.WAITING;
      }
   }

   public static enum bkctflqpmnptkckehdv {
      WAITING,
      CONFIRMED,
      ABORTED,
      TIMED_OUT;
   }
}
