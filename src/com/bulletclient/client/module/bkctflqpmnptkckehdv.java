package com.bulletclient.client.module;

public enum bkctflqpmnptkckehdv {
   CRYSTAL("Crystal PvP", 11562239),
   MACE("Mace PvP", 5621703),
   COMBAT("Combat", 16733525),
   MOVEMENT("Movement", 5624831),
   VISUALS("Visuals", 16752451),
   ESP("Finders & ESP", 6742122),
   CLIENT("Client", 13214247),
   DONUTSMP("DonutSMP", 15565754),
   CART("Cart PvP", 15951471);

   private static final bkctflqpmnptkckehdv[] VISIBLE = new bkctflqpmnptkckehdv[]{CRYSTAL, MACE, COMBAT, CART, MOVEMENT, VISUALS, ESP, CLIENT};
   public final String displayName;
   public final int rgb;

   public static bkctflqpmnptkckehdv[] bekhfizzszzowbgsven() {
      return (bkctflqpmnptkckehdv[])VISIBLE.clone();
   }

   private bkctflqpmnptkckehdv(String var3, int var4) {
      this.displayName = var3;
      this.rgb = var4;
   }
}
