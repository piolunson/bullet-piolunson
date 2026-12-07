package com.bulletclient.client.util;

import java.util.Arrays;

public final class bebdyrgerobonvvfukt {
   private final int[] bdgxgjszwpkqublhtxo = new int[4];
   private int bjjgvjuycdfylyejgkz;
   private int bdkcyvtfndylczspiqg;
   private int bjhtcohcjizyevulrxm = Integer.MIN_VALUE;
   private boolean bmgpvbottyujjorlbed;

   public void bxrckdzvfxmnzjlcypm(int var1) {
      this.bjhtcohcjizyevulrxm = var1;
      this.bmgpvbottyujjorlbed = false;
   }

   public void bwhbddocqeqzxhcsbal() {
      this.bjhtcohcjizyevulrxm = Integer.MIN_VALUE;
      this.bmgpvbottyujjorlbed = false;
   }

   public void bwwswgdsihsraidifkz() {
      if (this.bjhtcohcjizyevulrxm != Integer.MIN_VALUE) {
         this.bmgpvbottyujjorlbed = true;
      }
   }

   public void bgwhwihbukxgcmfkmlw(int var1, boolean var2, boolean var3) {
      if (this.bjhtcohcjizyevulrxm != Integer.MIN_VALUE) {
         long var4 = (long)var1 - this.bjhtcohcjizyevulrxm;
         if (var4 < 0L || var4 > 20L) {
            this.bwhbddocqeqzxhcsbal();
         } else if (this.bmgpvbottyujjorlbed && var2 && !var3) {
            if (var4 <= 7L) {
               this.bdgxgjszwpkqublhtxo[this.bdkcyvtfndylczspiqg] = Math.max(1, (int)var4);
               this.bdkcyvtfndylczspiqg = (this.bdkcyvtfndylczspiqg + 1) % this.bdgxgjszwpkqublhtxo.length;
               this.bjjgvjuycdfylyejgkz = Math.min(this.bdgxgjszwpkqublhtxo.length, this.bjjgvjuycdfylyejgkz + 1);
            }

            this.bwhbddocqeqzxhcsbal();
         }
      }
   }

   public int bnhnzwzvxpbkdluttmr() {
      int var1 = 1;

      for (int var2 = 0; var2 < this.bjjgvjuycdfylyejgkz; var2++) {
         var1 = Math.max(var1, this.bdgxgjszwpkqublhtxo[var2]);
      }

      return var1 + 1;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bjjgvjuycdfylyejgkz = this.bdkcyvtfndylczspiqg = 0;
      Arrays.fill(this.bdgxgjszwpkqublhtxo, 0);
      this.bwhbddocqeqzxhcsbal();
   }
}
