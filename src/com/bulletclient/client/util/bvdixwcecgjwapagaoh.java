package com.bulletclient.client.util;

public final class bvdixwcecgjwapagaoh {
   private bvdixwcecgjwapagaoh() {
   }

   public static bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv bybgkqyjmjokooclfrn(String var0) {
      if ("Don't Wait".equals(var0)) {
         return bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv.DONT_WAIT;
      } else {
         return "Smart Wait".equals(var0) ? bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv.SMART_WAIT : bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv.INHERIT;
      }
   }

   public static boolean bkctflqpmnptkckehdv(bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv var0, boolean var1, boolean var2) {
      return var1 && var0 != bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv.DONT_WAIT && (var0 == bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv.INHERIT || var2);
   }

   public static boolean bkctflqpmnptkckehdv(bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv var0, int var1, int var2, int var3) {
      long var4 = (long)var2 - var1;
      return var0 == bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv.SMART_WAIT && (var4 < 0L || var4 >= Math.max(1, var3));
   }

   public static enum bkctflqpmnptkckehdv {
      INHERIT,
      DONT_WAIT,
      SMART_WAIT;
   }
}
