package com.bulletclient.client.util;

public final class bwjlffzemnhnupsisbb {
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private double bfohbwvyecykoggyrai;
   private double bjxdqckuiesknxsfats;
   private double bucesqkqtpivjgfahau;

   public static boolean benumylyzzmtucdkghr(boolean var0, double var1, double var3, double var5) {
      return var0
         && Double.isFinite(var1)
         && Double.isFinite(var3)
         && Double.isFinite(var5)
         && Math.hypot(var1, var5) <= 1.0E-4
         && var3 >= -0.0801
         && var3 <= 1.0E-4;
   }

   public void bkctflqpmnptkckehdv(Object var1, Object var2, double var3, double var5, double var7) {
      this.brtrqdjaojhkiehriqq = var1;
      this.bqvfnbleutdmpguxhqn = var2;
      this.bfohbwvyecykoggyrai = var3;
      this.bjxdqckuiesknxsfats = var5;
      this.bucesqkqtpivjgfahau = var7;
   }

   public boolean benumylyzzmtucdkghr(Object var1, Object var2, double var3, double var5, double var7) {
      if (var1 != null && var2 != null && var1 == this.brtrqdjaojhkiehriqq && var2 == this.bqvfnbleutdmpguxhqn) {
         double var9 = var3 - this.bfohbwvyecykoggyrai;
         double var11 = var5 - this.bjxdqckuiesknxsfats;
         double var13 = var7 - this.bucesqkqtpivjgfahau;
         return Double.isFinite(var9) && Double.isFinite(var11) && Double.isFinite(var13) && var9 * var9 + var11 * var11 + var13 * var13 <= 1.0E-8;
      } else {
         return false;
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.brtrqdjaojhkiehriqq = null;
      this.bqvfnbleutdmpguxhqn = null;
   }
}
