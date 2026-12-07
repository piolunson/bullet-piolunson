package com.bulletclient.client.util;

import java.util.HashSet;
import java.util.Set;

public final class buphptjzjlldxmodtra {
   private Object bqvfnbleutdmpguxhqn;
   private final Set<Long> buvmhkzqxhbglhzvvas = new HashSet();
   private long revision;

   public synchronized void btqrcmqinkfxbqptkfu(Object var1) {
      if (var1 != this.bqvfnbleutdmpguxhqn) {
         this.buvmhkzqxhbglhzvvas.clear();
         this.bqvfnbleutdmpguxhqn = var1;
         this.revision++;
      }
   }

   public synchronized void bsxubcxqdnuuobulofm(Object var1, int var2, int var3) {
      if (var1 != null && var1 == this.bqvfnbleutdmpguxhqn) {
         if (this.buvmhkzqxhbglhzvvas.add(bhchzcpptyvoksmewkr(var2, var3))) {
            this.revision++;
         }
      }
   }

   public synchronized void bgwhwihbukxgcmfkmlw(Object var1, int var2, int var3) {
      if (var1 != null && var1 == this.bqvfnbleutdmpguxhqn && this.buvmhkzqxhbglhzvvas.remove(bhchzcpptyvoksmewkr(var2, var3))) {
         this.revision++;
      }
   }

   public synchronized Set<Long> botfyukitwjxupepajb(Object var1) {
      return var1 != null && var1 == this.bqvfnbleutdmpguxhqn ? Set.copyOf(this.buvmhkzqxhbglhzvvas) : Set.of();
   }

   public synchronized void bupjcdexpmkvgzzrtxp() {
      this.btqrcmqinkfxbqptkfu(null);
   }

   public synchronized long bxjhsnyjtpyjapqaewa(Object var1) {
      return var1 != null && var1 == this.bqvfnbleutdmpguxhqn ? this.revision : -1L;
   }

   public static long bhchzcpptyvoksmewkr(int var0, int var1) {
      return (long)var1 << 32 | var0 & 4294967295L;
   }

   public static int buugagngkenshvqmngx(long var0) {
      return (int)var0;
   }

   public static int bngkmnybykltjerwmep(long var0) {
      return (int)(var0 >> 32);
   }
}
