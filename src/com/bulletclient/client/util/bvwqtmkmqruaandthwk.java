package com.bulletclient.client.util;

import java.util.UUID;

public final class bvwqtmkmqruaandthwk {
   public static final int bwmjagxkhjmsiluzoaf = 20;
   public static final int bhpjrdnihtqjobyjpei = 20;
   private bvwqtmkmqruaandthwk.benumylyzzmtucdkghr bfqhvwanolxmomizrfp;
   private bvwqtmkmqruaandthwk.bkctflqpmnptkckehdv bnddgrwegrmjqchuugf;
   private long budjpnqnpehkouoskdo;
   private int bjhtcohcjizyevulrxm;
   private int bqgzwujwjnearfgqlzz;
   private int blumuqrhxxamnfjbqlq;
   private int bmamcsleslvcrswkpnl;
   private boolean bfvadzjnnrfxclbjvli;
   private boolean bmgpvbottyujjorlbed;
   private boolean ready;

   public long bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, Object var4, UUID var5, int var6, bvwqtmkmqruaandthwk.bkctflqpmnptkckehdv var7) {
      this.bupjcdexpmkvgzzrtxp();
      if (var6 >= 0 && var7 != null && this.budjpnqnpehkouoskdo != Long.MAX_VALUE) {
         this.budjpnqnpehkouoskdo++;
         bvwqtmkmqruaandthwk.benumylyzzmtucdkghr var8 = new bvwqtmkmqruaandthwk.benumylyzzmtucdkghr(var1, var2, var3, var4, var5, this.budjpnqnpehkouoskdo);
         if (!var8.valid()) {
            return 0L;
         } else {
            this.bfqhvwanolxmomizrfp = var8;
            this.bnddgrwegrmjqchuugf = var7;
            this.bjhtcohcjizyevulrxm = this.bqgzwujwjnearfgqlzz = var6;
            return var8.generation;
         }
      } else {
         return 0L;
      }
   }

   public void brtrqdjaojhkiehriqq(long var1, boolean var3) {
      if (this.bfqhvwanolxmomizrfp != null && this.bfqhvwanolxmomizrfp.generation == var1) {
         if (!var3) {
            this.bupjcdexpmkvgzzrtxp();
         } else {
            this.bfvadzjnnrfxclbjvli = true;
         }
      }
   }

   public void bgwhwihbukxgcmfkmlw(long var1, int var3) {
      if (this.bfqhvwanolxmomizrfp != null && this.bfqhvwanolxmomizrfp.generation == var1 && !this.bmgpvbottyujjorlbed) {
         if (var3 >= this.bjhtcohcjizyevulrxm && var3 >= this.bqgzwujwjnearfgqlzz) {
            this.bmgpvbottyujjorlbed = true;
            this.blumuqrhxxamnfjbqlq = var3;
         } else {
            this.bupjcdexpmkvgzzrtxp();
         }
      }
   }

   public void bkctflqpmnptkckehdv(bvwqtmkmqruaandthwk.benumylyzzmtucdkghr var1, int var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      if (!this.bkctflqpmnptkckehdv(var1, var2, var3, var4)) {
         this.bupjcdexpmkvgzzrtxp();
      } else {
         this.bqgzwujwjnearfgqlzz = var2;
         if (!this.bmgpvbottyujjorlbed) {
            if (!var5) {
               this.bupjcdexpmkvgzzrtxp();
            }
         } else if (var5) {
            this.bupjcdexpmkvgzzrtxp();
         } else if (!this.ready) {
            if ((long)var2 - this.blumuqrhxxamnfjbqlq >= 20L) {
               this.bupjcdexpmkvgzzrtxp();
            } else {
               if (this.bfvadzjnnrfxclbjvli && var6 && !var7) {
                  this.ready = true;
                  this.bmamcsleslvcrswkpnl = var2;
               }
            }
         } else {
            if (!var6 || var7 || (long)var2 - this.bmamcsleslvcrswkpnl >= 20L) {
               this.bupjcdexpmkvgzzrtxp();
            }
         }
      }
   }

   public boolean benumylyzzmtucdkghr(
      bvwqtmkmqruaandthwk.benumylyzzmtucdkghr var1, int var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7
   ) {
      if (!this.bfvadzjnnrfxclbjvli || !this.bkctflqpmnptkckehdv(var1, var2, var3, var4)) {
         return false;
      } else if (!this.bmgpvbottyujjorlbed) {
         return var5;
      } else if (var5) {
         return false;
      } else {
         return this.ready ? var6 && !var7 && (long)var2 - this.bmamcsleslvcrswkpnl < 20L : (long)var2 - this.blumuqrhxxamnfjbqlq < 20L;
      }
   }

   private boolean bkctflqpmnptkckehdv(bvwqtmkmqruaandthwk.benumylyzzmtucdkghr var1, int var2, boolean var3, boolean var4) {
      return this.bfqhvwanolxmomizrfp != null
         && this.bfqhvwanolxmomizrfp.matches(var1)
         && var3
         && var4
         && var2 >= this.bjhtcohcjizyevulrxm
         && var2 >= this.bqgzwujwjnearfgqlzz;
   }

   public bvwqtmkmqruaandthwk.benumylyzzmtucdkghr bclsajtmizavmvxqzvr() {
      return this.bfqhvwanolxmomizrfp;
   }

   public bvwqtmkmqruaandthwk.bkctflqpmnptkckehdv btydqshacuepnpgytsw() {
      return this.bnddgrwegrmjqchuugf;
   }

   public long generation() {
      return this.bfqhvwanolxmomizrfp == null ? 0L : this.bfqhvwanolxmomizrfp.generation;
   }

   public boolean btewvctgzwuxdhjclwb(boolean var1, boolean var2) {
      return this.bnddgrwegrmjqchuugf == bvwqtmkmqruaandthwk.bkctflqpmnptkckehdv.DIVE_SWAP && var1
         || this.bnddgrwegrmjqchuugf == bvwqtmkmqruaandthwk.bkctflqpmnptkckehdv.AUTO_MACE && var2;
   }

   public void benumylyzzmtucdkghr(bvwqtmkmqruaandthwk.bkctflqpmnptkckehdv var1) {
      if (this.bnddgrwegrmjqchuugf == var1) {
         this.bupjcdexpmkvgzzrtxp();
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bfqhvwanolxmomizrfp = null;
      this.bnddgrwegrmjqchuugf = null;
      this.bfvadzjnnrfxclbjvli = this.bmgpvbottyujjorlbed = this.ready = false;
      this.bjhtcohcjizyevulrxm = this.bqgzwujwjnearfgqlzz = this.blumuqrhxxamnfjbqlq = this.bmamcsleslvcrswkpnl = 0;
   }

   public record benumylyzzmtucdkghr(Object player, Object world, Object connection, Object target, UUID targetUuid, long generation) {
      private boolean valid() {
         return this.player != null && this.world != null && this.connection != null && this.target != null && this.targetUuid != null && this.generation > 0L;
      }

      private boolean matches(bvwqtmkmqruaandthwk.benumylyzzmtucdkghr var1) {
         return this.valid()
            && var1 != null
            && var1.valid()
            && this.player == var1.player
            && this.world == var1.world
            && this.connection == var1.connection
            && this.target == var1.target
            && this.targetUuid.equals(var1.targetUuid)
            && this.generation == var1.generation;
      }
   }

   public static enum bkctflqpmnptkckehdv {
      DIVE_SWAP,
      AUTO_MACE;
   }
}
