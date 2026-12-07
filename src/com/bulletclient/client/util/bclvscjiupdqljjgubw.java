package com.bulletclient.client.util;

public record bclvscjiupdqljjgubw(int slot, bclvscjiupdqljjgubw.bkctflqpmnptkckehdv kind) {
   public bclvscjiupdqljjgubw(int slot, bclvscjiupdqljjgubw.bkctflqpmnptkckehdv kind) {
      if (slot >= 0 && slot <= 8 && kind != null) {
         this.slot = slot;
         this.kind = kind;
      } else {
         throw new IllegalArgumentException("Invalid start preview");
      }
   }

   public static bclvscjiupdqljjgubw mace(int var0) {
      return var0 >= 0 && var0 <= 8 ? new bclvscjiupdqljjgubw(var0, bclvscjiupdqljjgubw.bkctflqpmnptkckehdv.MACE) : null;
   }

   public static bclvscjiupdqljjgubw shieldAxe(int var0) {
      return var0 >= 0 && var0 <= 8 ? new bclvscjiupdqljjgubw(var0, bclvscjiupdqljjgubw.bkctflqpmnptkckehdv.SHIELD_AXE) : null;
   }

   public static bclvscjiupdqljjgubw stunAxe(int var0) {
      return var0 >= 0 && var0 <= 8 ? new bclvscjiupdqljjgubw(var0, bclvscjiupdqljjgubw.bkctflqpmnptkckehdv.STUN_AXE) : null;
   }

   public boolean isShieldAxe() {
      return this.kind == bclvscjiupdqljjgubw.bkctflqpmnptkckehdv.SHIELD_AXE;
   }

   public boolean isAxe() {
      return this.kind == bclvscjiupdqljjgubw.bkctflqpmnptkckehdv.SHIELD_AXE || this.kind == bclvscjiupdqljjgubw.bkctflqpmnptkckehdv.STUN_AXE;
   }

   public static boolean allowsFall(boolean var0, boolean var1, double var2, double var4, boolean var6) {
      return !var0 && !var1 && Double.isFinite(var2) && var2 >= 0.0 && Double.isFinite(var4) && var4 >= 1.5 && (var6 || var2 > var4);
   }

   public static boolean allowsActual(boolean var0, boolean var1, double var2, double var4, boolean var6, boolean var7, boolean var8) {
      return (var6 || var7) && allowsFall(var0, var1, var2, var4, !var6 && var7 && var8);
   }

   public static enum bkctflqpmnptkckehdv {
      MACE,
      SHIELD_AXE,
      STUN_AXE;
   }
}
