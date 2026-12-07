package com.bulletclient.client.util;

import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Map;

public final class bpblymqmeyxppliwbpb {
   private final Map<Object, bpblymqmeyxppliwbpb.bkctflqpmnptkckehdv> bauipuhzzqevwfkicrr = new IdentityHashMap();
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private int bsutzrurtcocubptkxt = Integer.MIN_VALUE;

   public void bdyoawrbljahdmcyqqi(Object var1, Object var2, int var3) {
      if (this.brtrqdjaojhkiehriqq != var1 || this.bqvfnbleutdmpguxhqn != var2 || var3 < this.bsutzrurtcocubptkxt) {
         this.bauipuhzzqevwfkicrr.clear();
         this.brtrqdjaojhkiehriqq = var1;
         this.bqvfnbleutdmpguxhqn = var2;
      }

      this.bsutzrurtcocubptkxt = var3;
   }

   public void bfxqezogxjgsojjjzvw(Collection<?> var1) {
      IdentityHashMap var2 = new IdentityHashMap();

      for (Object var4 : var1) {
         var2.put(var4, Boolean.TRUE);
      }

      this.bauipuhzzqevwfkicrr.keySet().removeIf(var1x -> !var2.containsKey(var1x));
   }

   public void brtrqdjaojhkiehriqq(Object var1, int var2, int var3) {
      bpblymqmeyxppliwbpb.bkctflqpmnptkckehdv var4 = (bpblymqmeyxppliwbpb.bkctflqpmnptkckehdv)this.bauipuhzzqevwfkicrr.get(var1);
      if (var4 != null && var2 > var4.lastSample && var2 <= var3 && var3 - var2 <= 4) {
         this.bauipuhzzqevwfkicrr.put(var1, new bpblymqmeyxppliwbpb.bkctflqpmnptkckehdv(var4.usedSample, var2, Math.min(3, var4.freshSamples + 1)));
      }
   }

   public boolean bppcmjrmxvophcgjrur(Object var1) {
      bpblymqmeyxppliwbpb.bkctflqpmnptkckehdv var2 = (bpblymqmeyxppliwbpb.bkctflqpmnptkckehdv)this.bauipuhzzqevwfkicrr.get(var1);
      return var2 == null || var2.freshSamples >= 3;
   }

   public boolean btktsyzjpevueiiqpxe(Object var1, int var2) {
      if (var1 != null && this.bppcmjrmxvophcgjrur(var1) && (this.bauipuhzzqevwfkicrr.containsKey(var1) || this.bauipuhzzqevwfkicrr.size() < 64)) {
         this.bauipuhzzqevwfkicrr.put(var1, new bpblymqmeyxppliwbpb.bkctflqpmnptkckehdv(var2, var2, 0));
         return true;
      } else {
         return false;
      }
   }

   private record bkctflqpmnptkckehdv(int usedSample, int lastSample, int freshSamples) {
   }
}
