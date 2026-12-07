package com.bulletclient.client.util;

public final class bxqegnymqbwnrqvpjqo {
   private bxqegnymqbwnrqvpjqo() {
   }

   public static bxqegnymqbwnrqvpjqo.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv var0, bxqegnymqbwnrqvpjqo.bfxqezogxjgsojjjzvw var1
   ) {
      if (var0 != null
         && var0.valid()
         && var1 != null
         && var0.scene.same(var1.scene)
         && var0.selected == var1.selected
         && var1.originalMatches
         && var1.selectedMatches
         && var1.leaseOwned) {
         return var1.blocked ? bxqegnymqbwnrqvpjqo.benumylyzzmtucdkghr.WAIT : bxqegnymqbwnrqvpjqo.benumylyzzmtucdkghr.RESTORE;
      } else {
         return bxqegnymqbwnrqvpjqo.benumylyzzmtucdkghr.ABANDON;
      }
   }

   public static int bkctflqpmnptkckehdv(bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv var0, bxqegnymqbwnrqvpjqo.bfxqezogxjgsojjjzvw var1, int var2) {
      return var1 != null && var2 == var1.selected && bkctflqpmnptkckehdv(var0, var1) != bxqegnymqbwnrqvpjqo.benumylyzzmtucdkghr.ABANDON ? var0.original : var2;
   }

   public static enum benumylyzzmtucdkghr {
      ABANDON,
      WAIT,
      RESTORE;
   }

   public record bfxqezogxjgsojjjzvw(
      bvophianfmxfommakaa.bfxqezogxjgsojjjzvw scene, int selected, boolean originalMatches, boolean selectedMatches, boolean leaseOwned, boolean blocked
   ) {
   }

   public record bkctflqpmnptkckehdv(bvophianfmxfommakaa.bfxqezogxjgsojjjzvw scene, int original, int selected, Object originalStack, Object selectedStack) {
      public boolean valid() {
         return this.scene != null
            && this.scene.valid()
            && this.original >= 0
            && this.original < 9
            && this.selected >= 0
            && this.selected < 9
            && this.original != this.selected
            && this.originalStack != null
            && this.selectedStack != null;
      }
   }
}
