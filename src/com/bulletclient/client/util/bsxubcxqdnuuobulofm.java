package com.bulletclient.client.util;

public final class bsxubcxqdnuuobulofm {
   public static final int bowrzjbjcgppcszqkwt = 2;
   private boolean bzphfsjccxlefytpiso;
   private boolean bdiqjhbanzpsxangxuk;
   private long bkgrcfgmmmaqjwilgxh;

   public bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var1) {
      if (var1 == null) {
         return bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.WAIT_READY;
      } else {
         if (var1.damaged()) {
            this.bzphfsjccxlefytpiso = true;
         }

         if (this.bdiqjhbanzpsxangxuk && var1.tick() - this.bkgrcfgmmmaqjwilgxh >= 0L) {
            this.bzphfsjccxlefytpiso = true;
         }

         if (var1.ready() && var1.critical()) {
            return bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.CRIT_NOW;
         } else if (var1.ready()) {
            if (this.bzphfsjccxlefytpiso) {
               return bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.NORMAL_NOW;
            } else if (!var1.onGround() && var1.forecastSafe() && var1.ticksToCrit() >= 1 && var1.ticksToCrit() <= 2) {
               if (!this.bdiqjhbanzpsxangxuk) {
                  this.bdiqjhbanzpsxangxuk = true;
                  this.bkgrcfgmmmaqjwilgxh = var1.tick() + 2L;
               }

               return bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.WAIT_FOR_CRIT;
            } else {
               this.bzphfsjccxlefytpiso = true;
               return bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.NORMAL_NOW;
            }
         } else {
            return var1.onGround() && var1.canJump() && var1.prepareReady() && var1.forecastSafe() && !this.bzphfsjccxlefytpiso && !this.bdiqjhbanzpsxangxuk
               ? bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.PREPARE_JUMP
               : bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.WAIT_READY;
         }
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bzphfsjccxlefytpiso = false;
      this.bdiqjhbanzpsxangxuk = false;
      this.bkgrcfgmmmaqjwilgxh = 0L;
   }

   public record benumylyzzmtucdkghr(
      long tick,
      boolean ready,
      boolean critical,
      boolean onGround,
      boolean canJump,
      boolean prepareReady,
      boolean damaged,
      int ticksToCrit,
      boolean forecastSafe
   ) {
   }

   public static enum bkctflqpmnptkckehdv {
      CRIT_NOW,
      NORMAL_NOW,
      WAIT_FOR_CRIT,
      PREPARE_JUMP,
      WAIT_READY;
   }
}
