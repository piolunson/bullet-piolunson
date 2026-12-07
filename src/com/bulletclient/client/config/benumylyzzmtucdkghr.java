package com.bulletclient.client.config;

public enum benumylyzzmtucdkghr {
   OVERALL("overall", "Overall"),
   MACE_PVP("mace-pvp", "Mace PvP"),
   CRYSTAL_PVP("crystal-pvp", "Crystal PvP"),
   COMBAT("combat", "Combat"),
   MOVEMENT("movement", "Movement"),
   VISUALS("visuals", "Visuals");

   private final String id;
   private final String label;

   private benumylyzzmtucdkghr(String var3, String var4) {
      this.id = var3;
      this.label = var4;
   }

   public String id() {
      return this.id;
   }

   public String label() {
      return this.label;
   }

   public static boolean bapaeqawaqkrfczvifo(String var0) {
      for (benumylyzzmtucdkghr var4 : values()) {
         if (var4.id.equals(var0)) {
            return true;
         }
      }

      return false;
   }

   public static benumylyzzmtucdkghr bttayomqqdisfawluxa(String var0) {
      for (benumylyzzmtucdkghr var4 : values()) {
         if (var4.id.equals(var0)) {
            return var4;
         }
      }

      return OVERALL;
   }
}
