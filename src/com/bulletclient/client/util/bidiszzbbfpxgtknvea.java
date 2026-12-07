package com.bulletclient.client.util;

import java.util.BitSet;
import java.util.Objects;

public final class bidiszzbbfpxgtknvea {
   private final int byqsflfuxtxtcyuohzo;
   private final BitSet bcwvqahadgplawcibqp;
   private final BitSet bpkthwcqtldgtmgkfok;
   private final BitSet bvwofjllkqgtbgykfnn;
   private int bjhtqxisvrmeznbbvmb = -1;
   private long submittedAt;
   private boolean byeukgstjarhbhuphqn;

   public bidiszzbbfpxgtknvea(int var1) {
      if (var1 >= 1 && var1 <= 65536) {
         this.byqsflfuxtxtcyuohzo = var1;
         this.bcwvqahadgplawcibqp = new BitSet(var1);
         this.bpkthwcqtldgtmgkfok = new BitSet(var1);
         this.bvwofjllkqgtbgykfnn = new BitSet(var1);
      } else {
         throw new IllegalArgumentException("Invalid plan size");
      }
   }

   public void benumylyzzmtucdkghr(int var1, boolean var2, boolean var3) {
      this.bpibbbilqwospechzkq(var1);
      if (var1 != this.bjhtqxisvrmeznbbvmb && var2 && var3 && !this.bpkthwcqtldgtmgkfok.get(var1)) {
         this.bcwvqahadgplawcibqp.set(var1);
         this.bvwofjllkqgtbgykfnn.clear(var1);
      } else if (!var2) {
         this.bcwvqahadgplawcibqp.clear(var1);
         this.bvwofjllkqgtbgykfnn.clear(var1);
      }
   }

   public boolean bfxqezogxjgsojjjzvw(int var1, boolean var2, boolean var3) {
      this.bpibbbilqwospechzkq(var1);
      if ((var2 || var3) && !this.byeukgstjarhbhuphqn && this.bjhtqxisvrmeznbbvmb != var1 && !this.bpkthwcqtldgtmgkfok.get(var1)) {
         this.bcwvqahadgplawcibqp.clear(var1);
         this.bvwofjllkqgtbgykfnn.set(var1);
         return true;
      } else {
         return false;
      }
   }

   public void boyfoskzzdxiacfkxpt() {
      this.bvwofjllkqgtbgykfnn.clear();
   }

   public boolean bgwhwihbukxgcmfkmlw(int var1, long var2) {
      this.bpibbbilqwospechzkq(var1);
      if (this.bjhtqxisvrmeznbbvmb < 0 && !this.byeukgstjarhbhuphqn && !this.bcwvqahadgplawcibqp.get(var1) && !this.bvwofjllkqgtbgykfnn.get(var1)) {
         this.bjhtqxisvrmeznbbvmb = var1;
         this.bpkthwcqtldgtmgkfok.set(var1);
         this.submittedAt = var2;
         return true;
      } else {
         return false;
      }
   }

   public bidiszzbbfpxgtknvea.benumylyzzmtucdkghr benumylyzzmtucdkghr(boolean var1, boolean var2, long var3, long var5) {
      if (this.bjhtqxisvrmeznbbvmb < 0) {
         return bidiszzbbfpxgtknvea.benumylyzzmtucdkghr.NONE;
      } else if (var1) {
         int var7 = this.bjhtqxisvrmeznbbvmb;
         this.bjhtqxisvrmeznbbvmb = -1;
         if (var2) {
            this.bcwvqahadgplawcibqp.set(var7);
            this.bvwofjllkqgtbgykfnn.clear(var7);
            this.bpkthwcqtldgtmgkfok.clear(var7);
            return bidiszzbbfpxgtknvea.benumylyzzmtucdkghr.CONFIRMED;
         } else {
            this.byeukgstjarhbhuphqn = true;
            return bidiszzbbfpxgtknvea.benumylyzzmtucdkghr.REJECTED;
         }
      } else if (var3 - this.submittedAt >= 0L && var5 >= 0L && var3 - this.submittedAt < var5) {
         return bidiszzbbfpxgtknvea.benumylyzzmtucdkghr.NONE;
      } else {
         this.bjhtqxisvrmeznbbvmb = -1;
         this.byeukgstjarhbhuphqn = true;
         return bidiszzbbfpxgtknvea.benumylyzzmtucdkghr.TIMED_OUT;
      }
   }

   public int pending() {
      return this.bjhtqxisvrmeznbbvmb;
   }

   public int completed() {
      return this.bcwvqahadgplawcibqp.cardinality();
   }

   public int bixsehvcdddeevkxyqw() {
      return this.bvwofjllkqgtbgykfnn.cardinality();
   }

   public boolean bfsrghqadruropqofdr(int var1) {
      this.bpibbbilqwospechzkq(var1);
      return this.bcwvqahadgplawcibqp.get(var1);
   }

   public boolean bshxncvklhptpygrtvb() {
      return this.completed() + this.bixsehvcdddeevkxyqw() == this.byqsflfuxtxtcyuohzo;
   }

   public int size() {
      return this.byqsflfuxtxtcyuohzo;
   }

   public boolean bxawwhejgcxwudkgcbm() {
      return this.byeukgstjarhbhuphqn;
   }

   private void bpibbbilqwospechzkq(int var1) {
      if (var1 < 0 || var1 >= this.byqsflfuxtxtcyuohzo) {
         throw new IllegalArgumentException("Invalid plan index");
      }
   }

   public static enum benumylyzzmtucdkghr {
      NONE,
      CONFIRMED,
      REJECTED,
      TIMED_OUT;
   }

   public static final class bkctflqpmnptkckehdv<K, V> {
      private bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.benumylyzzmtucdkghr<K, V> bqvyxnkqzruprkgyvxr;

      public bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.benumylyzzmtucdkghr<K, V> brvjtilqtjxmybizngz() {
         return this.bqvyxnkqzruprkgyvxr;
      }

      public void bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, K var4, V var5, long var6) {
         if (var1 != null && var2 != null && var3 != null && var4 != null && var5 != null && var6 >= 0L) {
            bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var8 = new bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.benumylyzzmtucdkghr<>(
               var1, var2, var3, var4, var5, var6
            );
            if (this.bqvyxnkqzruprkgyvxr != null && !this.bqvyxnkqzruprkgyvxr.equals(var8)) {
               throw new IllegalStateException("Unresolved placement provenance cannot be overwritten");
            } else {
               this.bqvyxnkqzruprkgyvxr = var8;
            }
         } else {
            throw new IllegalArgumentException("A submitted placement needs its exact live context and receipt watermark");
         }
      }

      public bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
         Object var1, Object var2, Object var3, boolean var4, V var5, V var6
      ) {
         if (this.bqvyxnkqzruprkgyvxr == null) {
            return bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.NO_PREDICTED_STATE;
         } else if (this.bqvyxnkqzruprkgyvxr.world() != var1 || this.bqvyxnkqzruprkgyvxr.player() != var2 || this.bqvyxnkqzruprkgyvxr.connection() != var3) {
            return bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.OTHER_SESSION;
         } else if (!var4) {
            return bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.WAITING;
         } else if (var6 != null && Objects.equals(var6, var5)) {
            return bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.RECEIVED;
         } else {
            return Objects.equals(this.bqvyxnkqzruprkgyvxr.expected(), var5)
               ? bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.WAITING
               : bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.NO_PREDICTED_STATE;
         }
      }

      public void bupjcdexpmkvgzzrtxp() {
         this.bqvyxnkqzruprkgyvxr = null;
      }

      public record benumylyzzmtucdkghr<K, V>(Object world, Object player, Object connection, K key, V expected, long watermark) {
      }

      public static enum bkctflqpmnptkckehdv {
         WAITING,
         RECEIVED,
         NO_PREDICTED_STATE,
         OTHER_SESSION;
      }
   }
}
