package com.bulletclient.client.util;

public final class bpvqghyyqcbnbqxnzhb {
   public static final long bpjnnzniexxurvidzti = 4L;
   public static final long buxziilbiympalyorus = 250000000L;
   private static final long bahfbuzrwmkiuhtdonz = Long.MIN_VALUE;
   private static final bpvqghyyqcbnbqxnzhb.benumylyzzmtucdkghr bhmoqdifzfxhcehlayy = new bpvqghyyqcbnbqxnzhb.benumylyzzmtucdkghr(
      bpvqghyyqcbnbqxnzhb.bkctflqpmnptkckehdv.NONE, false
   );
   private bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw bepbsjyjxkmsqotmbmr = bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.IDLE;
   private bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx bvvymhpcapegfnehhly = bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.IDLE;
   private Object booqgceubyqzpxoebnt;
   private long bhchzcpptyvoksmewkr;
   private long boaywxgrjznazevjymc;
   private long bbidaghombfbdtmlzzv;
   private long bvenaeqfhxhgykdonsx;
   private long bxyuidkxzlflezkhphi;
   private long bzxrmjdhbxftbpnfwqe = Long.MIN_VALUE;
   private long bankaavxkdzsrocnbsm = -1L;
   private bpvqghyyqcbnbqxnzhb.bkctflqpmnptkckehdv beeeyceiwhpvccrhvdl = bpvqghyyqcbnbqxnzhb.bkctflqpmnptkckehdv.NONE;
   private long bdebgexpqcfbfqxktmb = Long.MIN_VALUE;
   private long bsjnupasnwedysqzhah = Long.MIN_VALUE;
   private long bvmdrvnpdqvkaeeszta = -1L;
   private long bsepbtnkoitydgdqkyx = Long.MIN_VALUE;
   private long bnefpavelokavajjovl = -1L;

   public void bkctflqpmnptkckehdv(Object var1, long var2, long var4, boolean var6) {
      this.bobwzwehhhdsnmvhjhg();
      if (var1 == null) {
         this.bvvymhpcapegfnehhly = bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.INVALID_CONTEXT;
      } else if (!var6) {
         this.bvvymhpcapegfnehhly = bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.UNPROVEN_STOP;
      } else {
         this.booqgceubyqzpxoebnt = var1;
         this.boaywxgrjznazevjymc = this.bvenaeqfhxhgykdonsx = var2;
         this.bbidaghombfbdtmlzzv = this.bxyuidkxzlflezkhphi = var4;
         this.bepbsjyjxkmsqotmbmr = bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.NEED_STOP_INPUT;
         this.bvvymhpcapegfnehhly = bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.ARMED;
      }
   }

   public bpvqghyyqcbnbqxnzhb.benumylyzzmtucdkghr bkctflqpmnptkckehdv(Object var1, long var2, long var4, boolean var6, boolean var7, boolean var8) {
      if (!var6) {
         this.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.BLOCKED);
         return bhmoqdifzfxhcehlayy;
      } else if (this.active() || this.bankaavxkdzsrocnbsm == this.bhchzcpptyvoksmewkr && this.bzxrmjdhbxftbpnfwqe == var2) {
         if (!this.bfxqezogxjgsojjjzvw(var1, var2, var4, true)) {
            return bhmoqdifzfxhcehlayy;
         } else if (this.bepbsjyjxkmsqotmbmr != bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.READY || !var7 && !var8) {
            if (this.bankaavxkdzsrocnbsm == this.bhchzcpptyvoksmewkr && this.bzxrmjdhbxftbpnfwqe == var2) {
               return new bpvqghyyqcbnbqxnzhb.benumylyzzmtucdkghr(this.beeeyceiwhpvccrhvdl, false);
            } else if (this.bepbsjyjxkmsqotmbmr == bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.NEED_STOP_INPUT) {
               if (!var8) {
                  this.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.UNPROVEN_STOP);
                  return bhmoqdifzfxhcehlayy;
               } else {
                  this.bdebgexpqcfbfqxktmb = var2;
                  this.bvmdrvnpdqvkaeeszta = this.bhchzcpptyvoksmewkr;
                  this.bepbsjyjxkmsqotmbmr = bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.WAIT_STOP_SYNC;
                  this.bvvymhpcapegfnehhly = bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.STOP_PREPARED;
                  return this.bkctflqpmnptkckehdv(var2, bpvqghyyqcbnbqxnzhb.bkctflqpmnptkckehdv.STOP);
               }
            } else if (this.bepbsjyjxkmsqotmbmr == bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.READY && var2 > this.bdebgexpqcfbfqxktmb) {
               this.bsjnupasnwedysqzhah = var2;
               this.bvmdrvnpdqvkaeeszta = this.bhchzcpptyvoksmewkr;
               this.bepbsjyjxkmsqotmbmr = bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.WAIT_START_SYNC;
               this.bvvymhpcapegfnehhly = bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.START_REQUESTED;
               return this.bkctflqpmnptkckehdv(var2, bpvqghyyqcbnbqxnzhb.bkctflqpmnptkckehdv.START);
            } else {
               if (this.bepbsjyjxkmsqotmbmr == bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.WAIT_STOP_SYNC
                  || this.bepbsjyjxkmsqotmbmr == bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.WAIT_START_SYNC) {
                  this.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.MISSED_BOUNDARY);
               }

               return bhmoqdifzfxhcehlayy;
            }
         } else {
            this.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.NATIVE_RESTARTED);
            return bhmoqdifzfxhcehlayy;
         }
      } else {
         return bhmoqdifzfxhcehlayy;
      }
   }

   public boolean benumylyzzmtucdkghr(Object var1, long var2, long var4, boolean var6, boolean var7, boolean var8) {
      if (!this.active() || !this.bfxqezogxjgsojjjzvw(var1, var2, var4, var6)) {
         return false;
      } else if (this.bnefpavelokavajjovl == this.bhchzcpptyvoksmewkr && this.bsepbtnkoitydgdqkyx == var2) {
         return false;
      } else {
         this.bnefpavelokavajjovl = this.bhchzcpptyvoksmewkr;
         this.bsepbtnkoitydgdqkyx = var2;
         if (this.bepbsjyjxkmsqotmbmr == bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.NEED_STOP_INPUT && !var7 && !var8) {
            this.bdebgexpqcfbfqxktmb = var2;
            this.bvmdrvnpdqvkaeeszta = this.bhchzcpptyvoksmewkr;
            this.bepbsjyjxkmsqotmbmr = bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.READY;
            this.bvvymhpcapegfnehhly = bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.STOP_OBSERVED;
         } else if (this.bepbsjyjxkmsqotmbmr == bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.WAIT_STOP_SYNC
            && this.bvmdrvnpdqvkaeeszta == this.bhchzcpptyvoksmewkr
            && var2 == this.bdebgexpqcfbfqxktmb) {
            if (var7 || var8) {
               this.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.NATIVE_RESTARTED);
               return false;
            }

            this.bepbsjyjxkmsqotmbmr = bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.READY;
            this.bvvymhpcapegfnehhly = bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.STOP_OBSERVED;
         } else {
            if (this.bepbsjyjxkmsqotmbmr == bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.WAIT_START_SYNC
               && this.bvmdrvnpdqvkaeeszta == this.bhchzcpptyvoksmewkr
               && var2 == this.bsjnupasnwedysqzhah) {
               if (var7 && var8) {
                  this.bepbsjyjxkmsqotmbmr = bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.IDLE;
                  this.bvvymhpcapegfnehhly = bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.RESUMED;
                  return true;
               }

               this.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.NATIVE_DECLINED);
               return false;
            }

            if (this.bepbsjyjxkmsqotmbmr != bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.READY || var2 > this.bdebgexpqcfbfqxktmb) {
               this.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.MISSED_BOUNDARY);
            }
         }

         return false;
      }
   }

   public void benumylyzzmtucdkghr(Object var1, long var2, long var4, boolean var6) {
      if (this.active()) {
         this.bfxqezogxjgsojjjzvw(var1, var2, var4, var6);
      }
   }

   private bpvqghyyqcbnbqxnzhb.benumylyzzmtucdkghr bkctflqpmnptkckehdv(long var1, bpvqghyyqcbnbqxnzhb.bkctflqpmnptkckehdv var3) {
      this.bzxrmjdhbxftbpnfwqe = var1;
      this.bankaavxkdzsrocnbsm = this.bhchzcpptyvoksmewkr;
      this.beeeyceiwhpvccrhvdl = var3;
      return new bpvqghyyqcbnbqxnzhb.benumylyzzmtucdkghr(var3, true);
   }

   private boolean bfxqezogxjgsojjjzvw(Object var1, long var2, long var4, boolean var6) {
      if (var1 == null || var1 != this.booqgceubyqzpxoebnt) {
         this.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.INVALID_CONTEXT);
         return false;
      } else if (!var6) {
         this.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.BLOCKED);
         return false;
      } else if (var2 >= this.boaywxgrjznazevjymc && var2 >= this.bvenaeqfhxhgykdonsx && var4 >= this.bbidaghombfbdtmlzzv && var4 >= this.bxyuidkxzlflezkhphi) {
         if (var2 - this.boaywxgrjznazevjymc <= 4L && var4 - this.bbidaghombfbdtmlzzv <= 250000000L) {
            this.bvenaeqfhxhgykdonsx = var2;
            this.bxyuidkxzlflezkhphi = var4;
            return true;
         } else {
            this.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.EXPIRED);
            return false;
         }
      } else {
         this.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.CLOCK_REVERSED);
         return false;
      }
   }

   public void bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx var1) {
      this.bepbsjyjxkmsqotmbmr = bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.IDLE;
      this.bvvymhpcapegfnehhly = var1;
      this.beeeyceiwhpvccrhvdl = bpvqghyyqcbnbqxnzhb.bkctflqpmnptkckehdv.NONE;
      this.bankaavxkdzsrocnbsm = -1L;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.RESET);
      this.booqgceubyqzpxoebnt = null;
      this.bhchzcpptyvoksmewkr++;
      this.bzxrmjdhbxftbpnfwqe = this.bdebgexpqcfbfqxktmb = this.bsjnupasnwedysqzhah = this.bsepbtnkoitydgdqkyx = Long.MIN_VALUE;
      this.bvmdrvnpdqvkaeeszta = this.bnefpavelokavajjovl = -1L;
   }

   public boolean active() {
      return this.bepbsjyjxkmsqotmbmr != bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw.IDLE;
   }

   public bpvqghyyqcbnbqxnzhb.bfxqezogxjgsojjjzvw bmhcbnwjheuwzovigba() {
      return this.bepbsjyjxkmsqotmbmr;
   }

   public bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx btiplpmbfpzkkuvznqs() {
      return this.bvvymhpcapegfnehhly;
   }

   public long generation() {
      return this.bhchzcpptyvoksmewkr;
   }

   public record benumylyzzmtucdkghr(bpvqghyyqcbnbqxnzhb.bkctflqpmnptkckehdv action, boolean first) {
   }

   public static enum bfxqezogxjgsojjjzvw {
      IDLE,
      NEED_STOP_INPUT,
      WAIT_STOP_SYNC,
      READY,
      WAIT_START_SYNC;
   }

   public static enum bkctflqpmnptkckehdv {
      NONE,
      STOP,
      START;
   }

   public static enum bvvjsfohvxmiundfxqx {
      IDLE,
      ARMED,
      STOP_PREPARED,
      STOP_OBSERVED,
      START_REQUESTED,
      RESUMED,
      RESET,
      BLOCKED,
      INVALID_CONTEXT,
      AUTO_SPRINT_CHANGED,
      NATIVE_ATTACK,
      CLOCK_REVERSED,
      EXPIRED,
      UNPROVEN_STOP,
      NATIVE_RESTARTED,
      NATIVE_DECLINED,
      MISSED_BOUNDARY;
   }
}
