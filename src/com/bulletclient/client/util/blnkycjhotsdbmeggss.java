package com.bulletclient.client.util;

public final class blnkycjhotsdbmeggss {
   private blnkycjhotsdbmeggss.benumylyzzmtucdkghr bqyicobodhrevszdban = blnkycjhotsdbmeggss.benumylyzzmtucdkghr.IDLE;
   private long bzdootienzanymryyoj;
   private long readyTick;
   private long buxwakjqloseijmfwzv = Long.MAX_VALUE;
   private long brjyrazkxvsypmdbhov;
   private long bfpaqwvnnxhxdopvaov;
   private boolean bwntroqxwaimxstaixg;
   private boolean bjoqqccceodfnxdbxzk;

   public blnkycjhotsdbmeggss.benumylyzzmtucdkghr bphininbczocidvalro() {
      return this.bqyicobodhrevszdban;
   }

   public boolean bqpjoingvudfcyuekal() {
      return this.bqyicobodhrevszdban == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.PREPARED
         || this.bqyicobodhrevszdban == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.WAITING;
   }

   public void bvhdjmsvuhqqcqkrway(long var1) {
      if (this.bqyicobodhrevszdban == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.COOLDOWN && var1 >= this.bzdootienzanymryyoj) {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   public void bvdpwmeksstpuskuqac(long var1, long var3) {
      if (this.bqyicobodhrevszdban == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.IDLE) {
         this.bqyicobodhrevszdban = blnkycjhotsdbmeggss.benumylyzzmtucdkghr.REACTION;
         this.bzdootienzanymryyoj = var1 + Math.max(0L, var3);
      }
   }

   public boolean byulykeufmoxkldhaiw(long var1) {
      return this.bqyicobodhrevszdban == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.REACTION && var1 >= this.bzdootienzanymryyoj;
   }

   public void bfdyfdhtikbsjqxdjlj(long var1) {
      this.brtrqdjaojhkiehriqq(Long.MIN_VALUE, var1, 0L);
   }

   public void brtrqdjaojhkiehriqq(long var1, long var3, long var5) {
      if (this.bqyicobodhrevszdban != blnkycjhotsdbmeggss.benumylyzzmtucdkghr.REACTION) {
         throw new IllegalStateException("No pending reaction");
      } else {
         this.bqyicobodhrevszdban = blnkycjhotsdbmeggss.benumylyzzmtucdkghr.PREPARED;
         this.bzdootienzanymryyoj = var1 + Math.max(0L, var5);
         this.readyTick = var3 + 1L;
      }
   }

   public boolean bhvdvppnlbjgaonttre(long var1, long var3) {
      return this.bqyicobodhrevszdban == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.PREPARED && var3 >= this.readyTick && var1 >= this.bzdootienzanymryyoj;
   }

   public void bkctflqpmnptkckehdv(long var1, long var3, long var5, long var7) {
      if (!this.bhvdvppnlbjgaonttre(var1, var3)) {
         throw new IllegalStateException("Selection/screen has not settled");
      } else {
         this.bqyicobodhrevszdban = blnkycjhotsdbmeggss.benumylyzzmtucdkghr.WAITING;
         this.bfpaqwvnnxhxdopvaov = Math.max(0L, var7);
         this.brjyrazkxvsypmdbhov = Math.max(1L, Math.max(var5, this.bfpaqwvnnxhxdopvaov));
         this.bzdootienzanymryyoj = var1 + this.brjyrazkxvsypmdbhov;
         this.buxwakjqloseijmfwzv = Long.MAX_VALUE;
         this.readyTick = var3 + 1L;
         this.bwntroqxwaimxstaixg = false;
         this.bjoqqccceodfnxdbxzk = false;
      }
   }

   public boolean bbavkrqgdspgwpuplyz(long var1) {
      return this.bqyicobodhrevszdban == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.WAITING && var1 >= this.readyTick;
   }

   public void bylqppvrivjcegolaag(long var1, long var3) {
      if (this.bqyicobodhrevszdban != blnkycjhotsdbmeggss.benumylyzzmtucdkghr.WAITING) {
         throw new IllegalStateException("No submitted totem operation");
      } else if (!this.bjoqqccceodfnxdbxzk) {
         this.bjoqqccceodfnxdbxzk = true;
         this.bwntroqxwaimxstaixg = false;
         this.bzdootienzanymryyoj = var1 + this.brjyrazkxvsypmdbhov;
         this.buxwakjqloseijmfwzv = Long.MAX_VALUE;
         this.readyTick = var3 + 1L;
      }
   }

   public boolean btewvctgzwuxdhjclwb(long var1, boolean var3) {
      if (this.bqyicobodhrevszdban != blnkycjhotsdbmeggss.benumylyzzmtucdkghr.WAITING) {
         return false;
      } else {
         if (var3) {
            this.bzdootienzanymryyoj = var1 + this.brjyrazkxvsypmdbhov;
         }

         return var3 || var1 < this.bzdootienzanymryyoj;
      }
   }

   public boolean bdyoawrbljahdmcyqqi(long var1, boolean var3) {
      return this.bqyicobodhrevszdban == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.WAITING && (var3 || var1 < this.bzdootienzanymryyoj);
   }

   public blnkycjhotsdbmeggss.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(long var1, boolean var3, boolean var4) {
      return this.bkctflqpmnptkckehdv(var1, var3, var4, false, false);
   }

   public blnkycjhotsdbmeggss.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(long var1, boolean var3, boolean var4, boolean var5, boolean var6) {
      return this.bkctflqpmnptkckehdv(var1, var3, var4, var5, var6, false);
   }

   public blnkycjhotsdbmeggss.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(long var1, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      if (this.bqyicobodhrevszdban != blnkycjhotsdbmeggss.benumylyzzmtucdkghr.WAITING) {
         return blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.WAIT;
      } else if (var3) {
         this.bzdootienzanymryyoj = var1 + this.brjyrazkxvsypmdbhov;
         this.buxwakjqloseijmfwzv = Long.MAX_VALUE;
         return blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.WAIT;
      } else if (this.bwntroqxwaimxstaixg && var5 && var6) {
         return blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.CONSUMED;
      } else {
         if (var4) {
            if (var7) {
               return blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.SETTLED;
            }

            if (this.buxwakjqloseijmfwzv == Long.MAX_VALUE) {
               this.buxwakjqloseijmfwzv = var1 + this.bfpaqwvnnxhxdopvaov;
            }

            this.bzdootienzanymryyoj = Math.max(this.bzdootienzanymryyoj, this.buxwakjqloseijmfwzv);
            if (var1 >= this.buxwakjqloseijmfwzv) {
               return blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.SETTLED;
            }
         } else {
            this.buxwakjqloseijmfwzv = Long.MAX_VALUE;
         }

         return var1 >= this.bzdootienzanymryyoj ? blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.EXPIRED : blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.WAIT;
      }
   }

   public boolean bwevlxxgswdsnlkwckg() {
      if (this.bqyicobodhrevszdban != blnkycjhotsdbmeggss.benumylyzzmtucdkghr.REACTION
         && this.bqyicobodhrevszdban != blnkycjhotsdbmeggss.benumylyzzmtucdkghr.PREPARED) {
         if (this.bqyicobodhrevszdban == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.WAITING) {
            this.bwntroqxwaimxstaixg = true;
         }

         return false;
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return true;
      }
   }

   public void bzmjafghqhyoewxwcdt(long var1, long var3) {
      this.bqyicobodhrevszdban = blnkycjhotsdbmeggss.benumylyzzmtucdkghr.COOLDOWN;
      this.bzdootienzanymryyoj = var1 + Math.max(0L, var3);
      this.buxwakjqloseijmfwzv = Long.MAX_VALUE;
   }

   public void bkdfmnkzuiqmhvcczww() {
      if (this.bqyicobodhrevszdban != blnkycjhotsdbmeggss.benumylyzzmtucdkghr.WAITING) {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bqyicobodhrevszdban = blnkycjhotsdbmeggss.benumylyzzmtucdkghr.IDLE;
      this.bzdootienzanymryyoj = this.readyTick = this.brjyrazkxvsypmdbhov = this.bfpaqwvnnxhxdopvaov = 0L;
      this.buxwakjqloseijmfwzv = Long.MAX_VALUE;
      this.bwntroqxwaimxstaixg = false;
      this.bjoqqccceodfnxdbxzk = false;
   }

   public static int bzkstwxwvmfnbzwwxya(int var0) {
      if (var0 >= 0 && var0 < 36) {
         return var0 < 9 ? var0 + 36 : var0;
      } else {
         return -1;
      }
   }

   public static enum benumylyzzmtucdkghr {
      IDLE,
      REACTION,
      PREPARED,
      WAITING,
      COOLDOWN;
   }

   public static enum bkctflqpmnptkckehdv {
      WAIT,
      SETTLED,
      CONSUMED,
      EXPIRED;
   }
}
