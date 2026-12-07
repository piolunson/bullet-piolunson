package com.bulletclient.client.module;

public enum brtrqdjaojhkiehriqq {
   T0_CLIENT("T0", "client-only"),
   T1_INPUT("T1", "input-legal"),
   T2_SIM("T2", "DETECTED — simulation offset"),
   T3_ILLEGAL("T3", "DETECTED — server-side impossible"),
   T4_STAT("T4", "legal packets, statistical exposure"),
   UNAUDITED("??", "not audited");

   private final String badge;
   private final String label;

   private brtrqdjaojhkiehriqq(String var3, String var4) {
      this.badge = var3;
      this.label = var4;
   }

   public String badge() {
      return this.badge;
   }

   public String label() {
      return this.label;
   }

   public boolean btspuertcskwmqdjqkl() {
      return this == T2_SIM || this == T3_ILLEGAL;
   }
}
