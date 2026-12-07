package com.bulletclient.client.util;

import java.util.ArrayDeque;

public final class biqpjuekgrglvqebftg {
   private static final int bcmzcgwuvsetuyixnlu = 128;
   private final ArrayDeque<Long> bpbketpypjvpqbwyzub = new ArrayDeque();

   public void bidiszzbbfpxgtknvea(long var1) {
      this.btewvctgzwuxdhjclwb(var1);
      if (this.bpbketpypjvpqbwyzub.size() == 128) {
         this.bpbketpypjvpqbwyzub.removeFirst();
      }

      this.bpbketpypjvpqbwyzub.addLast(var1);
   }

   public int bsshknuyotiunbabrqe(long var1) {
      this.btewvctgzwuxdhjclwb(var1);
      return this.bpbketpypjvpqbwyzub.size();
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bpbketpypjvpqbwyzub.clear();
   }

   private void btewvctgzwuxdhjclwb(long var1) {
      while (!this.bpbketpypjvpqbwyzub.isEmpty() && var1 - this.bpbketpypjvpqbwyzub.peekFirst() >= 1000L) {
         this.bpbketpypjvpqbwyzub.removeFirst();
      }
   }
}
