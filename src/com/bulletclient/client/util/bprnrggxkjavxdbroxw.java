package com.bulletclient.client.util;

public final class bprnrggxkjavxdbroxw {
   public static final double bohjbgsggoedncjcawa = 10.0;

   private bprnrggxkjavxdbroxw() {
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, boolean var1, boolean var2, boolean var3, double var4) {
      return var0 && var1 && var2 && !var3 ? !Double.isFinite(var4) || var4 < 0.0 || var4 <= 100.0 : false;
   }

   public static bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      if (var0) {
         return bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv.FINISH_PREPARE;
      } else if (!var2) {
         return bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv.REJECT_DIMENSION;
      } else if (var3) {
         return bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv.REJECT_OFFHAND;
      } else if (var4) {
         return bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv.REJECT_FRIEND;
      } else {
         return var1 ? bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv.ALLOW : bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv.WAIT_CHARGE;
      }
   }

   public static enum bkctflqpmnptkckehdv {
      ALLOW,
      FINISH_PREPARE,
      WAIT_CHARGE,
      REJECT_DIMENSION,
      REJECT_OFFHAND,
      REJECT_FRIEND;
   }
}
