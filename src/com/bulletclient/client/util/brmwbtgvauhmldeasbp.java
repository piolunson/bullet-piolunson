package com.bulletclient.client.util;

public final class brmwbtgvauhmldeasbp {
   private Object bdsciqtqgzqcygrvnsw;
   private long bifaetlriikvxyryxka;
   private Object bpyfkptligwuugdqusg;
   private long bahxsnsrdafmnmzwtoi;

   public void bkctflqpmnptkckehdv(Object var1, long var2, long var4) {
      this.bkctflqpmnptkckehdv(var1, var2, var4, 0L);
   }

   public void bkctflqpmnptkckehdv(Object var1, long var2, long var4, long var6) {
      if (var1 != this.bdsciqtqgzqcygrvnsw) {
         boolean var8 = var1 != null && var1 == this.bpyfkptligwuugdqusg && var2 - this.bahxsnsrdafmnmzwtoi <= var6;
         this.bdsciqtqgzqcygrvnsw = var1;
         this.bpyfkptligwuugdqusg = null;
         if (!var8) {
            this.bifaetlriikvxyryxka = var2 + Math.max(0L, var4);
         }
      }
   }

   public void bxrkehpoffnnhtwvapd(long var1) {
      if (this.bdsciqtqgzqcygrvnsw != null) {
         this.bpyfkptligwuugdqusg = this.bdsciqtqgzqcygrvnsw;
         this.bahxsnsrdafmnmzwtoi = var1;
         this.bdsciqtqgzqcygrvnsw = null;
      }
   }

   public boolean bpskbznkvmhcbkdfnsl(long var1) {
      return this.bdsciqtqgzqcygrvnsw != null && var1 - this.bifaetlriikvxyryxka >= 0L;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bdsciqtqgzqcygrvnsw = null;
      this.bpyfkptligwuugdqusg = null;
   }
}
