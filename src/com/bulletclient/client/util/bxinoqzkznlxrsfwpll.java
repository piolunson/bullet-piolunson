package com.bulletclient.client.util;

public final class bxinoqzkznlxrsfwpll {
   private bxinoqzkznlxrsfwpll.benumylyzzmtucdkghr byzhwctlgmnzsriiijp;
   private boolean bbglrtlipbekfoorinl;

   public bxinoqzkznlxrsfwpll.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      Object var1, Object var2, Object var3, long var4, long var6, Object var8, Object var9, String var10
   ) {
      bxinoqzkznlxrsfwpll.benumylyzzmtucdkghr var11 = null;
      if (this.byzhwctlgmnzsriiijp == null
         && var1 != null
         && var2 != null
         && var3 != null
         && var4 >= 0L
         && var8 != null
         && var9 != null
         && var10 != null
         && !var10.isBlank()) {
         var11 = new bxinoqzkznlxrsfwpll.benumylyzzmtucdkghr(var1, var2, var3, var4, var6, var8, var9, var10);
         this.byzhwctlgmnzsriiijp = var11;
         this.bbglrtlipbekfoorinl = false;
      }

      return new bxinoqzkznlxrsfwpll.bkctflqpmnptkckehdv(var11);
   }

   public boolean benumylyzzmtucdkghr(Object var1, Object var2, Object var3, long var4, long var6, Object var8, Object var9, String var10) {
      bxinoqzkznlxrsfwpll.benumylyzzmtucdkghr var11 = this.byzhwctlgmnzsriiijp;
      if (var11 != null
         && !this.bbglrtlipbekfoorinl
         && var11.actor == var1
         && var11.world == var2
         && var11.connection == var3
         && var11.epoch == var4
         && var11.generation == var6
         && var11.target == var8
         && var11.thread == var9
         && var11.owner.equals(var10)) {
         this.bbglrtlipbekfoorinl = true;
         return true;
      } else {
         return false;
      }
   }

   private record benumylyzzmtucdkghr(Object actor, Object world, Object connection, long epoch, long generation, Object target, Object thread, String owner) {
   }

   public final class bkctflqpmnptkckehdv implements AutoCloseable {
      private final bxinoqzkznlxrsfwpll.benumylyzzmtucdkghr blufcrtogjznkpkpnzr;

      private bkctflqpmnptkckehdv(bxinoqzkznlxrsfwpll.benumylyzzmtucdkghr var2) {
         this.blufcrtogjznkpkpnzr = var2;
      }

      public boolean active() {
         return this.blufcrtogjznkpkpnzr != null
            && bxinoqzkznlxrsfwpll.this.byzhwctlgmnzsriiijp == this.blufcrtogjznkpkpnzr
            && !bxinoqzkznlxrsfwpll.this.bbglrtlipbekfoorinl;
      }

      public void close() {
         if (this.blufcrtogjznkpkpnzr != null && bxinoqzkznlxrsfwpll.this.byzhwctlgmnzsriiijp == this.blufcrtogjznkpkpnzr) {
            bxinoqzkznlxrsfwpll.this.byzhwctlgmnzsriiijp = null;
            bxinoqzkznlxrsfwpll.this.bbglrtlipbekfoorinl = false;
         }
      }
   }
}
