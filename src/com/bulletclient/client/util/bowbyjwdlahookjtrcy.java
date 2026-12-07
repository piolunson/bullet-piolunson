package com.bulletclient.client.util;

import java.util.LinkedHashMap;
import java.util.Map;

public final class bowbyjwdlahookjtrcy {
   private static final int bvkywlvmfgmtgnvhpvq = 256;
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private long bhchzcpptyvoksmewkr;
   private long besudeemaatrifilgof;
   private final Map<Integer, Long> bontitbyjgkzvwxmyny = new LinkedHashMap();

   public void bupjcdexpmkvgzzrtxp() {
      this.bqvfnbleutdmpguxhqn = this.bssjifcbliuubueddkh = null;
      this.bhchzcpptyvoksmewkr++;
      this.bontitbyjgkzvwxmyny.clear();
   }

   public bowbyjwdlahookjtrcy.bkctflqpmnptkckehdv bhchzcpptyvoksmewkr(Object var1, Object var2, int var3) {
      if (var1 != null && var2 != null) {
         this.btewvctgzwuxdhjclwb(var1, var2);
         return new bowbyjwdlahookjtrcy.bkctflqpmnptkckehdv(
            this.bqvfnbleutdmpguxhqn, this.bssjifcbliuubueddkh, this.bhchzcpptyvoksmewkr, var3, this.besudeemaatrifilgof
         );
      } else {
         return null;
      }
   }

   public void bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, Object var4, int var5) {
      if (var1 != null && var2 != null && var3 == var1 && var4 == var2) {
         this.btewvctgzwuxdhjclwb(var1, var2);
         this.bontitbyjgkzvwxmyny.remove(var5);
         this.bontitbyjgkzvwxmyny.put(var5, ++this.besudeemaatrifilgof);
         if (this.bontitbyjgkzvwxmyny.size() > 256) {
            this.bontitbyjgkzvwxmyny.remove(this.bontitbyjgkzvwxmyny.keySet().iterator().next());
         }
      }
   }

   public boolean bkctflqpmnptkckehdv(bowbyjwdlahookjtrcy.bkctflqpmnptkckehdv var1, Object var2, Object var3) {
      if (var1 != null && var2 != null && var3 != null) {
         this.btewvctgzwuxdhjclwb(var2, var3);
         return var1.world == this.bqvfnbleutdmpguxhqn
            && var1.connection == this.bssjifcbliuubueddkh
            && var1.generation == this.bhchzcpptyvoksmewkr
            && (Long)this.bontitbyjgkzvwxmyny.getOrDefault(var1.entityId, 0L) > var1.sequence;
      } else {
         return false;
      }
   }

   private void btewvctgzwuxdhjclwb(Object var1, Object var2) {
      if (this.bqvfnbleutdmpguxhqn != var1 || this.bssjifcbliuubueddkh != var2) {
         this.bqvfnbleutdmpguxhqn = var1;
         this.bssjifcbliuubueddkh = var2;
         this.bhchzcpptyvoksmewkr++;
         this.bontitbyjgkzvwxmyny.clear();
      }
   }

   public record bkctflqpmnptkckehdv(Object world, Object connection, long generation, int entityId, long sequence) {
   }
}
