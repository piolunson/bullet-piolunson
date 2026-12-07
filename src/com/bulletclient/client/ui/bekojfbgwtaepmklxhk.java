package com.bulletclient.client.ui;

public final class bekojfbgwtaepmklxhk {
   private boolean bclpsbwxfcltcnweoly;
   private long bjimnofdxyiqihfyyma;
   private float bvyxmygyocfjgwrbbgk;

   public void bxwubizsxerxvvgyccx(long var1) {
      if (!this.bclpsbwxfcltcnweoly) {
         this.bclpsbwxfcltcnweoly = true;
         this.bjimnofdxyiqihfyyma = var1;
         this.bvyxmygyocfjgwrbbgk = 0.0F;
      } else {
         long var3 = var1 - this.bjimnofdxyiqihfyyma;
         if (var3 < 0L) {
            this.bvyxmygyocfjgwrbbgk = 0.0F;
         } else {
            this.bjimnofdxyiqihfyyma = var1;
            this.bvyxmygyocfjgwrbbgk = Math.min((float)var3 * 1.0E-9F, 0.05F);
         }
      }
   }

   public float bdlmbyjnjlxizoslrmc() {
      return this.bvyxmygyocfjgwrbbgk;
   }
}
