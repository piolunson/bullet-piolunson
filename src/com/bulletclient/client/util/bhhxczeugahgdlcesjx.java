package com.bulletclient.client.util;

public final class bhhxczeugahgdlcesjx {
   private Object bhlirdpwiycwfdxdtar;
   private int width;
   private int height;
   private int bcclsfanhzwnbtdvoye;
   private long bykusummlnjtndzaxzj;

   public void bkctflqpmnptkckehdv(Object var1, int var2, int var3, long var4) {
      if (var1 != null && var2 > 0 && var3 > 0) {
         this.bhlirdpwiycwfdxdtar = var1;
         this.width = var2;
         this.height = var3;
         this.bykusummlnjtndzaxzj = var4;
         this.bcclsfanhzwnbtdvoye = 0;
      } else {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   public boolean benumylyzzmtucdkghr(Object var1, int var2, int var3, long var4) {
      long var6 = var4 - this.bykusummlnjtndzaxzj;
      if (var1 != null
         && this.bhlirdpwiycwfdxdtar == var1
         && this.width == var2
         && this.height == var3
         && this.bcclsfanhzwnbtdvoye < 2
         && var6 >= 0L
         && var6 <= 100000000L) {
         this.bcclsfanhzwnbtdvoye++;
         return true;
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return false;
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bhlirdpwiycwfdxdtar = null;
      this.width = this.height = this.bcclsfanhzwnbtdvoye = 0;
      this.bykusummlnjtndzaxzj = 0L;
   }
}
