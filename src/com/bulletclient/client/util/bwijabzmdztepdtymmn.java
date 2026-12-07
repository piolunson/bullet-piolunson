package com.bulletclient.client.util;

public final class bwijabzmdztepdtymmn {
   private Object bssjifcbliuubueddkh;
   private Object bjusblpmrpgggbdmrzy;
   private Object bqvfnbleutdmpguxhqn;
   private int bsdjiqaegzfknmlxxcr = -1;
   private long bfdqwbphsppxxwklvry = Long.MIN_VALUE;

   public void bfxqezogxjgsojjjzvw(Object var1, Object var2, Object var3) {
      if (this.bssjifcbliuubueddkh != var1 || this.bjusblpmrpgggbdmrzy != var2 || this.bqvfnbleutdmpguxhqn != var3) {
         this.bssjifcbliuubueddkh = var1;
         this.bjusblpmrpgggbdmrzy = var2;
         this.bqvfnbleutdmpguxhqn = var3;
         this.bsdjiqaegzfknmlxxcr = -1;
         this.bfdqwbphsppxxwklvry = Long.MIN_VALUE;
      }
   }

   public boolean bmpfzqxlgwzkovccidr(long var1) {
      return this.bfdqwbphsppxxwklvry == Long.MIN_VALUE || var1 < this.bfdqwbphsppxxwklvry || var1 - this.bfdqwbphsppxxwklvry >= 20L;
   }

   public void bkctflqpmnptkckehdv(long var1, int var3, boolean var4) {
      this.bfdqwbphsppxxwklvry = var1;
      if (!var4 && this.bssjifcbliuubueddkh != null && this.bjusblpmrpgggbdmrzy != null && this.bqvfnbleutdmpguxhqn != null && var3 >= 0) {
         this.bsdjiqaegzfknmlxxcr = Math.min(60000, var3);
      }
   }

   public int biuqbhpltgbsdwvxllu() {
      return this.bsdjiqaegzfknmlxxcr;
   }

   public int buawvymwmzzgrbetkrg() {
      return this.bsdjiqaegzfknmlxxcr < 0 ? 10 : Math.max(2, Math.min(20, (this.bsdjiqaegzfknmlxxcr + 49) / 50 + 2));
   }

   public int bcmpkezmwbrdupvordy() {
      return this.bsdjiqaegzfknmlxxcr < 0 ? 60 : Math.max(20, Math.min(80, (this.bsdjiqaegzfknmlxxcr + 49) / 50 * 3 + 6));
   }
}
