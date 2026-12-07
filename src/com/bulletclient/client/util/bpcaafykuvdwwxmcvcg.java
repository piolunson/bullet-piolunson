package com.bulletclient.client.util;

public final class bpcaafykuvdwwxmcvcg {
   private int bhyeilxpnaplladsyrp;
   private boolean bcyojienbonplrbsujm;

   public synchronized String bkctflqpmnptkckehdv(bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv var1, boolean var2) {
      String var3 = this.bcxkvnskxeouykfwkxs();
      switch (var1) {
         case USE:
            this.bhyeilxpnaplladsyrp |= 1;
            break;
         case INTERACT:
            this.bhyeilxpnaplladsyrp |= 2;
            break;
         case ATTACK:
            this.bhyeilxpnaplladsyrp |= 4;
            break;
         case INVENTORY:
            this.bhyeilxpnaplladsyrp |= 8;
            break;
         case RELEASE:
            this.bhyeilxpnaplladsyrp |= 16;
            break;
         case COMMAND:
            this.bhyeilxpnaplladsyrp |= 32;
         case SLOT:
         default:
            break;
         case MOVE:
            this.bcyojienbonplrbsujm = true;
            if (var2) {
               this.bhyeilxpnaplladsyrp = 0;
            }
            break;
         case TICK_END:
            if (!this.bcyojienbonplrbsujm) {
               this.bhyeilxpnaplladsyrp = 0;
            }

            this.bcyojienbonplrbsujm = false;
      }

      return var1 == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.SLOT && !var3.isEmpty() ? var3 : "";
   }

   public synchronized boolean bexdktivhsvouzjagxk() {
      return this.bhyeilxpnaplladsyrp == 0;
   }

   public synchronized boolean bpaxhucotbnkhtddyrm() {
      return !this.bcyojienbonplrbsujm;
   }

   public synchronized String bcxkvnskxeouykfwkxs() {
      StringBuilder var1 = new StringBuilder();
      if ((this.bhyeilxpnaplladsyrp & 3) != 0) {
         var1.append("rightClicking ");
      }

      if ((this.bhyeilxpnaplladsyrp & 4) != 0) {
         var1.append("attacking ");
      }

      if ((this.bhyeilxpnaplladsyrp & 8) != 0) {
         var1.append("openingInventory ");
      }

      if ((this.bhyeilxpnaplladsyrp & 16) != 0) {
         var1.append("releasing ");
      }

      if ((this.bhyeilxpnaplladsyrp & 32) != 0) {
         var1.append("playerCommand ");
      }

      return var1.toString().trim();
   }

   public synchronized void bupjcdexpmkvgzzrtxp() {
      this.bhyeilxpnaplladsyrp = 0;
      this.bcyojienbonplrbsujm = false;
   }

   public static enum bkctflqpmnptkckehdv {
      USE,
      INTERACT,
      ATTACK,
      INVENTORY,
      RELEASE,
      COMMAND,
      SLOT,
      MOVE,
      TICK_END,
      OTHER;
   }
}
