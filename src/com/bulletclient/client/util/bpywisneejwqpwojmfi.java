package com.bulletclient.client.util;

public final class bpywisneejwqpwojmfi {
   private long bnwdwrurdrwgwffjvoi = -4611686018427387904L;
   private long bzrpdddkrnfixnqxvro = -4611686018427387904L;

   public boolean bazocfconrpuzngevyy(long var1) {
      return var1 > this.bzrpdddkrnfixnqxvro && var1 > this.bnwdwrurdrwgwffjvoi;
   }

   public boolean bvvjsfohvxmiundfxqx(long var1, int var3) {
      return var1 > this.bzrpdddkrnfixnqxvro && var1 - this.bnwdwrurdrwgwffjvoi >= Math.max(0, var3);
   }

   public void bvnzeoacxveukyzsydh(long var1) {
      if (!this.bazocfconrpuzngevyy(var1)) {
         throw new IllegalStateException("Slot change after an action in the same tick");
      } else {
         this.bnwdwrurdrwgwffjvoi = var1;
      }
   }

   public void buuuwxrkhcvqfgqfdsm(long var1) {
      if (!this.bvvjsfohvxmiundfxqx(var1, 0)) {
         throw new IllegalStateException("Multiple actions in the same tick");
      } else {
         this.bzrpdddkrnfixnqxvro = var1;
      }
   }

   public long bopfbociuhqyabgecrm() {
      return this.bzrpdddkrnfixnqxvro;
   }
}
