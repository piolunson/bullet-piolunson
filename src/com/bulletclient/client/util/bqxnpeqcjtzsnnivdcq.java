package com.bulletclient.client.util;

public enum bqxnpeqcjtzsnnivdcq {
   ALL("All Sources", true, true, true),
   INVENTORY("Inventory", false, false, false),
   SHULKERS("Shulkers", true, false, true),
   CHESTS("Chests", false, true, false);

   private final String label;
   private final boolean carried;
   private final boolean chests;
   private final boolean placedShulkers;

   private bqxnpeqcjtzsnnivdcq(String var3, boolean var4, boolean var5, boolean var6) {
      this.label = var3;
      this.carried = var4;
      this.chests = var5;
      this.placedShulkers = var6;
   }

   public String label() {
      return this.label;
   }

   public boolean bxbghiqqdgmulgswwjg() {
      return this.carried;
   }

   public boolean bpopunmxzqbtvbuzjmx() {
      return this.chests || this.placedShulkers;
   }

   public boolean bghnyqmsipbfbcztnyh(boolean var1) {
      return var1 ? this.placedShulkers : this.chests;
   }

   public static bqxnpeqcjtzsnnivdcq baoaaiqfpbwpslyxaui(String var0) {
      for (bqxnpeqcjtzsnnivdcq var4 : values()) {
         if (var4.label.equals(var0)) {
            return var4;
         }
      }

      return ALL;
   }
}
