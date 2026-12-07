package com.bulletclient.client.util;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.function.Consumer;

public final class bxwubizsxerxvvgyccx<T> {
   public static final long bvexnvtbyoqjkpbriso = 2500L;
   private final int bfpkmrszjxvlyessthw;
   private final ArrayDeque<bxwubizsxerxvvgyccx.bkctflqpmnptkckehdv<T>> btzxpcawnqmwdlsygpw = new ArrayDeque();
   private long buczbsqflowmyryonrt;
   private long bstxakkcuhgjajwyuyy;
   private long bpvapaulbvnzohchwtt;
   private boolean bbyqkpbgykuxfyclqxa;

   public bxwubizsxerxvvgyccx(int var1) {
      if (var1 < 1) {
         throw new IllegalArgumentException("Positive capacity required");
      } else {
         this.bfpkmrszjxvlyessthw = var1;
      }
   }

   public boolean btewvctgzwuxdhjclwb(long var1, long var3) {
      if (!this.bbyqkpbgykuxfyclqxa && this.btzxpcawnqmwdlsygpw.isEmpty() && var3 > 0L) {
         this.bpvapaulbvnzohchwtt = Math.min(var3, 2500L);
         this.buczbsqflowmyryonrt = var1;
         this.bstxakkcuhgjajwyuyy = var1 > Long.MAX_VALUE - this.bpvapaulbvnzohchwtt ? Long.MAX_VALUE : var1 + this.bpvapaulbvnzohchwtt;
         this.bbyqkpbgykuxfyclqxa = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean bpywisneejwqpwojmfi(T var1) {
      return this.benumylyzzmtucdkghr((T)var1, this.buczbsqflowmyryonrt);
   }

   public boolean benumylyzzmtucdkghr(T var1, long var2) {
      Objects.requireNonNull(var1, "packet");
      if (this.bbyqkpbgykuxfyclqxa && this.btzxpcawnqmwdlsygpw.size() < this.bfpkmrszjxvlyessthw) {
         bxwubizsxerxvvgyccx.bkctflqpmnptkckehdv var4 = (bxwubizsxerxvvgyccx.bkctflqpmnptkckehdv)this.btzxpcawnqmwdlsygpw.peekLast();
         long var5 = Math.max(this.buczbsqflowmyryonrt, var4 == null ? var2 : Math.max(var4.receivedAt(), var2));
         this.btzxpcawnqmwdlsygpw.addLast(new bxwubizsxerxvvgyccx.bkctflqpmnptkckehdv<>(var1, var5));
         return true;
      } else {
         return false;
      }
   }

   public boolean bbcnwnsagshdshpfueg(long var1) {
      bxwubizsxerxvvgyccx.bkctflqpmnptkckehdv var3 = (bxwubizsxerxvvgyccx.bkctflqpmnptkckehdv)this.btzxpcawnqmwdlsygpw.peekFirst();
      long var4 = var3 == null ? this.bstxakkcuhgjajwyuyy : this.bapaeqawaqkrfczvifo(var3.receivedAt());
      long var6 = var3 == null ? this.buczbsqflowmyryonrt : var3.receivedAt();
      return this.bbyqkpbgykuxfyclqxa && (var1 >= var4 || var1 < var6);
   }

   private long bapaeqawaqkrfczvifo(long var1) {
      return var1 > Long.MAX_VALUE - this.bpvapaulbvnzohchwtt ? Long.MAX_VALUE : var1 + this.bpvapaulbvnzohchwtt;
   }

   public int bkctflqpmnptkckehdv(long var1, Consumer<T> var3) {
      Objects.requireNonNull(var3, "apply");
      int var4 = 0;

      try {
         while (!this.btzxpcawnqmwdlsygpw.isEmpty() && this.bbcnwnsagshdshpfueg(var1)) {
            bxwubizsxerxvvgyccx.bkctflqpmnptkckehdv var5 = (bxwubizsxerxvvgyccx.bkctflqpmnptkckehdv)this.btzxpcawnqmwdlsygpw.removeFirst();
            var3.accept(var5.packet());
            var4++;
         }

         if (this.btzxpcawnqmwdlsygpw.isEmpty()) {
            this.bupjcdexpmkvgzzrtxp();
         }

         return var4;
      } catch (Error | RuntimeException var6) {
         this.bupjcdexpmkvgzzrtxp();
         throw var6;
      }
   }

   public int benumylyzzmtucdkghr(Consumer<T> var1) {
      Objects.requireNonNull(var1, "apply");
      int var2 = 0;

      int var4;
      try {
         bxwubizsxerxvvgyccx.bkctflqpmnptkckehdv var3;
         while ((var3 = (bxwubizsxerxvvgyccx.bkctflqpmnptkckehdv)this.btzxpcawnqmwdlsygpw.pollFirst()) != null) {
            var1.accept(var3.packet());
            var2++;
         }

         var4 = var2;
      } finally {
         this.bupjcdexpmkvgzzrtxp();
      }

      return var4;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.btzxpcawnqmwdlsygpw.clear();
      this.bbyqkpbgykuxfyclqxa = false;
      this.buczbsqflowmyryonrt = this.bstxakkcuhgjajwyuyy = this.bpvapaulbvnzohchwtt = 0L;
   }

   public boolean active() {
      return this.bbyqkpbgykuxfyclqxa;
   }

   public boolean bwsrjvjsfweibunzlcu() {
      return this.btzxpcawnqmwdlsygpw.isEmpty();
   }

   public int size() {
      return this.btzxpcawnqmwdlsygpw.size();
   }

   public long bfqhaqpruozbilxpfho() {
      return this.bpvapaulbvnzohchwtt;
   }

   public long bjxdqckuiesknxsfats(long var1) {
      bxwubizsxerxvvgyccx.bkctflqpmnptkckehdv var3 = (bxwubizsxerxvvgyccx.bkctflqpmnptkckehdv)this.btzxpcawnqmwdlsygpw.peekFirst();
      long var4 = var3 == null ? this.buczbsqflowmyryonrt : var3.receivedAt();
      return this.bbyqkpbgykuxfyclqxa ? Math.max(0L, Math.min(this.bpvapaulbvnzohchwtt, var1 - var4)) : 0L;
   }

   private record bkctflqpmnptkckehdv<T>(T packet, long receivedAt) {
   }
}
