package com.bulletclient.client.util;

public final class brfggrxufttcbfhfqev {
   public static final long bvqmqbizwppovzfvriu = 50L;
   public static final long bbtcuddescsrgboglmj = 800L;
   public static final long bxlwojrluuioilrvcoe = 1000000000L;
   public static final int bnuvqyddyukxwespbli = 512;
   public static final int bnpahdzzcbmbabgdqno = 2048;

   private brfggrxufttcbfhfqev() {
   }

   public static brfggrxufttcbfhfqev.bkctflqpmnptkckehdv bupjcdexpmkvgzzrtxp(int var0, boolean var1) {
      if (var0 >= 2048) {
         return var1 ? brfggrxufttcbfhfqev.bkctflqpmnptkckehdv.EMERGENCY_AFTER_WIRE : brfggrxufttcbfhfqev.bkctflqpmnptkckehdv.EMERGENCY_NOW;
      } else {
         return var0 >= 512 ? brfggrxufttcbfhfqev.bkctflqpmnptkckehdv.CLOSE : brfggrxufttcbfhfqev.bkctflqpmnptkckehdv.NONE;
      }
   }

   public static long bceidagvmxdbokscogo(int var0) {
      return 50L * Math.max(0, var0);
   }

   public static boolean bupjcdexpmkvgzzrtxp(long var0, long var2) {
      return var0 + var2 <= 50L || var0 <= -800L;
   }

   public static long bxncoqjatpdqxpxgouc(long var0, long var2) {
      if (bupjcdexpmkvgzzrtxp(var0, var2)) {
         return 0L;
      } else {
         long var4 = var0 + var2 - 50L;
         long var6 = var0 + 800L;
         return Math.max(1L, Math.min(var4, var6));
      }
   }

   public static boolean bxdqzobyltkxlokvcvp(long var0, long var2) {
      return var2 - var0 >= 1000000000L;
   }

   public static long bduerghvnfxovuowvek(long var0, long var2) {
      return Math.max(0L, 1000000000L - (var2 - var0));
   }

   public static boolean barmyywqevseuzkmjfd(long var0, long var2) {
      return var0 - var2 >= 0L;
   }

   public static long bkctflqpmnptkckehdv(boolean var0, long var1, long var3, long var5) {
      if (!var0) {
         return 0L;
      } else {
         long var7 = var3 - var1;
         return var7 < 0L ? var5 : Math.max(0L, var5 - var7);
      }
   }

   public static long bgqurtxjxahwllrsdlj(long var0, long var2) {
      return Math.max(0L, (var2 - var0) / 1000000L);
   }

   public static enum bkctflqpmnptkckehdv {
      NONE,
      CLOSE,
      EMERGENCY_NOW,
      EMERGENCY_AFTER_WIRE;
   }
}
