package com.bulletclient.client.util;

public final class bdlydnnwswcginrljsp {
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private boolean bmbmtroiuinzewesaac;
   private boolean bbpjhuadtnoclrqdqkh;

   public void benumylyzzmtucdkghr(Object var1, Object var2, Object var3) {
      if (var1 != null && var2 != null && var3 != null) {
         this.brtrqdjaojhkiehriqq = var1;
         this.bqvfnbleutdmpguxhqn = var2;
         this.bssjifcbliuubueddkh = var3;
         this.bmbmtroiuinzewesaac = true;
         this.bbpjhuadtnoclrqdqkh = false;
      } else {
         this.bupjcdexpmkvgzzrtxp();
      }
   }

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, bdlydnnwswcginrljsp.bkctflqpmnptkckehdv var4) {
      return this.bmbmtroiuinzewesaac
         && !this.bbpjhuadtnoclrqdqkh
         && this.brtrqdjaojhkiehriqq == var1
         && this.bqvfnbleutdmpguxhqn == var2
         && this.bssjifcbliuubueddkh == var3
         && var4 != null
         && var4.allowed();
   }

   public boolean benumylyzzmtucdkghr(Object var1, Object var2, Object var3, bdlydnnwswcginrljsp.bkctflqpmnptkckehdv var4) {
      if (!this.bkctflqpmnptkckehdv(var1, var2, var3, var4)) {
         return false;
      } else {
         this.bbpjhuadtnoclrqdqkh = true;
         return true;
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.brtrqdjaojhkiehriqq = this.bqvfnbleutdmpguxhqn = this.bssjifcbliuubueddkh = null;
      this.bmbmtroiuinzewesaac = this.bbpjhuadtnoclrqdqkh = false;
   }

   public record bkctflqpmnptkckehdv(
      boolean nativeMining,
      boolean enabled,
      boolean controlsReady,
      boolean usingItem,
      boolean guiOpen,
      boolean restrictedMode,
      boolean foreignSlotClaim,
      boolean slotFenceOpen,
      boolean carriedSlotMatches
   ) {
      public boolean allowed() {
         return this.nativeMining
            && this.enabled
            && this.controlsReady
            && !this.usingItem
            && !this.guiOpen
            && !this.restrictedMode
            && !this.foreignSlotClaim
            && this.slotFenceOpen
            && this.carriedSlotMatches;
      }
   }
}
