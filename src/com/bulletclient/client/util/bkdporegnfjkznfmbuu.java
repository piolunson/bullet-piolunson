package com.bulletclient.client.util;

public final class bkdporegnfjkznfmbuu {
   private static final int bqriaigvfqeucwtqonf = 6;
   private static final int bswldstscxnkflkjmir = 3;
   private static final long bfeilrmifmjovjviwec = Long.MIN_VALUE;
   private Object booqgceubyqzpxoebnt;
   private bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv bstirmnmbewmuwormwh = bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.IDLE;
   private long bybjnlfthajodothape;
   private long baqykxxfkmfaldyemrv;
   private long bdcorrbbsgozsbsugia;
   private long bbabhjwikzpzxwojlzx = Long.MIN_VALUE;
   private long bhqrzzzdmwdtiwribfy = Long.MIN_VALUE;
   private int holdInputs;
   private int bldjyrqhrjtpfehhwkn;

   public boolean bkctflqpmnptkckehdv(Object var1, long var2, int var4) {
      if (!this.active() && var1 != null) {
         this.booqgceubyqzpxoebnt = var1;
         this.bstirmnmbewmuwormwh = bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.STOP;
         this.bybjnlfthajodothape = this.baqykxxfkmfaldyemrv = var2;
         this.holdInputs = Math.max(1, Math.min(4, var4));
         this.bldjyrqhrjtpfehhwkn = 0;
         this.bbabhjwikzpzxwojlzx = this.bhqrzzzdmwdtiwribfy = Long.MIN_VALUE;
         return true;
      } else {
         return false;
      }
   }

   public boolean active() {
      return this.bstirmnmbewmuwormwh != bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.IDLE;
   }

   public boolean bawczokvunmkpeviihl() {
      return this.bstirmnmbewmuwormwh == bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.STOP;
   }

   public boolean bzjqlnaqecgmvmfogor() {
      return this.bstirmnmbewmuwormwh == bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.RESUME;
   }

   public void bhnyobjszccctklbxfm(int var1) {
      if (this.bawczokvunmkpeviihl()) {
         this.holdInputs = Math.max(this.holdInputs, Math.min(2, var1));
      }
   }

   public void balwrixlgbbrjfkglna(int var1) {
      if (this.bawczokvunmkpeviihl()) {
         this.holdInputs = Math.max(1, Math.min(4, var1));
      }
   }

   public void bnsscseeihlhsaogcxy(long var1) {
      if (this.bawczokvunmkpeviihl() && var1 >= this.bybjnlfthajodothape && var1 > this.bbabhjwikzpzxwojlzx) {
         this.bbabhjwikzpzxwojlzx = var1;
         this.bldjyrqhrjtpfehhwkn = Math.min(this.holdInputs, this.bldjyrqhrjtpfehhwkn + 1);
      }
   }

   public void bfnwcihedjnezayknum(long var1) {
      if (this.bzjqlnaqecgmvmfogor() && var1 >= this.bdcorrbbsgozsbsugia && this.bhqrzzzdmwdtiwribfy == Long.MIN_VALUE) {
         this.bhqrzzzdmwdtiwribfy = var1;
      }
   }

   public bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(Object var1, long var2, boolean var4, boolean var5, boolean var6, boolean var7) {
      if (!this.active()) {
         return bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.IDLE;
      } else if (var1 == this.booqgceubyqzpxoebnt && var6 && !var7 && var2 >= this.baqykxxfkmfaldyemrv) {
         this.baqykxxfkmfaldyemrv = var2;
         if (this.bawczokvunmkpeviihl()) {
            if (var2 - this.bybjnlfthajodothape >= 6L) {
               return this.bkctflqpmnptkckehdv(bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.CANCEL);
            } else if (this.bldjyrqhrjtpfehhwkn >= this.holdInputs && var2 > this.bbabhjwikzpzxwojlzx && var4) {
               this.bstirmnmbewmuwormwh = bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.RESUME;
               this.bdcorrbbsgozsbsugia = var2;
               return bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.RESUME;
            } else {
               return bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.STOP;
            }
         } else {
            boolean var8 = this.bhqrzzzdmwdtiwribfy == Long.MIN_VALUE || var2 > this.bhqrzzzdmwdtiwribfy;
            if (var2 > this.bdcorrbbsgozsbsugia && var8 && var5) {
               return this.bkctflqpmnptkckehdv(bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.COMPLETE);
            } else {
               return var2 - this.bdcorrbbsgozsbsugia >= 3L
                  ? this.bkctflqpmnptkckehdv(bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.CANCEL)
                  : bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.RESUME;
            }
         }
      } else {
         return this.bkctflqpmnptkckehdv(bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.CANCEL);
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.booqgceubyqzpxoebnt = null;
      this.bstirmnmbewmuwormwh = bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv.IDLE;
      this.bldjyrqhrjtpfehhwkn = 0;
      this.bbabhjwikzpzxwojlzx = this.bhqrzzzdmwdtiwribfy = Long.MIN_VALUE;
   }

   private bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bkdporegnfjkznfmbuu.bkctflqpmnptkckehdv var1) {
      this.bobwzwehhhdsnmvhjhg();
      return var1;
   }

   public static enum bkctflqpmnptkckehdv {
      IDLE,
      STOP,
      RESUME,
      COMPLETE,
      CANCEL;
   }
}
