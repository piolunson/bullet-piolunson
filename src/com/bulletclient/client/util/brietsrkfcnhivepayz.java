package com.bulletclient.client.util;

public final class brietsrkfcnhivepayz {
   public static final int bzzqbtsvogramgpyiex = 40;
   private brietsrkfcnhivepayz.bkctflqpmnptkckehdv bstpyrzdqllglvzgtcg;
   private Object bdsciqtqgzqcygrvnsw;
   private int original = -1;
   private int berueypieyqqhnxvebw = -1;
   private brietsrkfcnhivepayz.benumylyzzmtucdkghr bvitbrzdeyrtjowencw = brietsrkfcnhivepayz.benumylyzzmtucdkghr.IDLE;

   public boolean bkctflqpmnptkckehdv(brietsrkfcnhivepayz.bkctflqpmnptkckehdv var1, Object var2, int var3, int var4) {
      if (this.bvitbrzdeyrtjowencw == brietsrkfcnhivepayz.benumylyzzmtucdkghr.IDLE
         && var1 != null
         && var1.player() != null
         && var1.world() != null
         && var1.connection() != null
         && var1.owner() != null
         && var1.settings() != null
         && var1.tick() >= 0
         && var2 != null
         && var3 >= 0
         && var3 <= 8
         && var4 >= 0
         && var4 <= 8) {
         this.bstpyrzdqllglvzgtcg = var1;
         this.bdsciqtqgzqcygrvnsw = var2;
         this.original = var3;
         this.berueypieyqqhnxvebw = var4;
         this.bvitbrzdeyrtjowencw = brietsrkfcnhivepayz.benumylyzzmtucdkghr.PREPARING;
         return true;
      } else {
         return false;
      }
   }

   public brietsrkfcnhivepayz.benumylyzzmtucdkghr bmiqpyobdksluxidbln() {
      return this.bvitbrzdeyrtjowencw;
   }

   public boolean active() {
      return this.bvitbrzdeyrtjowencw != brietsrkfcnhivepayz.benumylyzzmtucdkghr.IDLE;
   }

   public Object target() {
      return this.bdsciqtqgzqcygrvnsw;
   }

   public int originalSlot() {
      return this.original;
   }

   public int spearSlot() {
      return this.berueypieyqqhnxvebw;
   }

   public boolean bkctflqpmnptkckehdv(brietsrkfcnhivepayz.bkctflqpmnptkckehdv var1) {
      return this.bstpyrzdqllglvzgtcg != null
         && var1 != null
         && this.bstpyrzdqllglvzgtcg.player() == var1.player()
         && this.bstpyrzdqllglvzgtcg.world() == var1.world()
         && this.bstpyrzdqllglvzgtcg.connection() == var1.connection()
         && this.bstpyrzdqllglvzgtcg.owner() == var1.owner();
   }

   public boolean benumylyzzmtucdkghr(brietsrkfcnhivepayz.bkctflqpmnptkckehdv var1) {
      long var2 = var1 != null && this.bstpyrzdqllglvzgtcg != null ? (long)var1.tick() - this.bstpyrzdqllglvzgtcg.tick() : -1L;
      return this.active()
         && this.bvitbrzdeyrtjowencw != brietsrkfcnhivepayz.benumylyzzmtucdkghr.CANCELLED
         && this.bkctflqpmnptkckehdv(var1)
         && this.bstpyrzdqllglvzgtcg.settings().equals(var1.settings())
         && var2 >= 0L
         && var2 <= 40L;
   }

   public boolean bkctflqpmnptkckehdv(brietsrkfcnhivepayz.bkctflqpmnptkckehdv var1, int var2) {
      return this.active() && this.bkctflqpmnptkckehdv(var1) && var2 == this.berueypieyqqhnxvebw;
   }

   public boolean benumylyzzmtucdkghr(brietsrkfcnhivepayz.bkctflqpmnptkckehdv var1, int var2) {
      if (this.bvitbrzdeyrtjowencw == brietsrkfcnhivepayz.benumylyzzmtucdkghr.PREPARING
         && this.benumylyzzmtucdkghr(var1)
         && this.bkctflqpmnptkckehdv(var1, var2)
         && var1.tick() > this.bstpyrzdqllglvzgtcg.tick()) {
         this.bvitbrzdeyrtjowencw = brietsrkfcnhivepayz.benumylyzzmtucdkghr.DISPATCHING;
         return true;
      } else {
         return false;
      }
   }

   public boolean bfxqezogxjgsojjjzvw(brietsrkfcnhivepayz.bkctflqpmnptkckehdv var1) {
      if (this.bvitbrzdeyrtjowencw == brietsrkfcnhivepayz.benumylyzzmtucdkghr.DISPATCHING && this.benumylyzzmtucdkghr(var1)) {
         this.bvitbrzdeyrtjowencw = brietsrkfcnhivepayz.benumylyzzmtucdkghr.WAITING;
         return true;
      } else {
         return false;
      }
   }

   public boolean bkctflqpmnptkckehdv(brietsrkfcnhivepayz.bkctflqpmnptkckehdv var1, boolean var2) {
      if (this.bvitbrzdeyrtjowencw == brietsrkfcnhivepayz.benumylyzzmtucdkghr.WAITING && var2 && this.benumylyzzmtucdkghr(var1)) {
         this.bvitbrzdeyrtjowencw = brietsrkfcnhivepayz.benumylyzzmtucdkghr.FOLLOWUP;
         return true;
      } else {
         return false;
      }
   }

   public void bqkygwxqiuclgvfqitn() {
      if (this.active()) {
         this.bvitbrzdeyrtjowencw = brietsrkfcnhivepayz.benumylyzzmtucdkghr.CANCELLED;
      }
   }

   public int bfxqezogxjgsojjjzvw(brietsrkfcnhivepayz.bkctflqpmnptkckehdv var1, int var2) {
      int var3 = this.bkctflqpmnptkckehdv(var1, var2) ? this.original : -1;
      this.bupjcdexpmkvgzzrtxp();
      return var3;
   }

   public void bkdugaxewkiogvvvbsz() {
      this.bupjcdexpmkvgzzrtxp();
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bstpyrzdqllglvzgtcg = null;
      this.bdsciqtqgzqcygrvnsw = null;
      this.original = this.berueypieyqqhnxvebw = -1;
      this.bvitbrzdeyrtjowencw = brietsrkfcnhivepayz.benumylyzzmtucdkghr.IDLE;
   }

   public static enum benumylyzzmtucdkghr {
      IDLE,
      PREPARING,
      DISPATCHING,
      WAITING,
      FOLLOWUP,
      CANCELLED;
   }

   public record bkctflqpmnptkckehdv(Object player, Object world, Object connection, Object owner, String settings, int tick) {
   }
}
