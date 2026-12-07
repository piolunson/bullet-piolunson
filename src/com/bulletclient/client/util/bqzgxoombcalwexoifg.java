package com.bulletclient.client.util;

public final class bqzgxoombcalwexoifg {
   private boolean brpyucjrfjfgguqmydu;
   private boolean bjtfkrbmfmbeaehajdu;

   public void bsutzrurtcocubptkxt() {
      this.brpyucjrfjfgguqmydu = true;
   }

   public void bbfqhbjjqbvdzkrkzwb() {
      this.bjtfkrbmfmbeaehajdu = true;
   }

   public void bxbbegmzldthrvgdavm() {
      this.bjtfkrbmfmbeaehajdu = false;
      this.brpyucjrfjfgguqmydu = false;
   }

   public boolean bxncoqjatpdqxpxgouc(boolean var1, boolean var2) {
      return this.bgwhwihbukxgcmfkmlw(var1, var2, var1);
   }

   public boolean bgwhwihbukxgcmfkmlw(boolean var1, boolean var2, boolean var3) {
      if (!var3) {
         this.bbfqhbjjqbvdzkrkzwb();
         return false;
      } else if (this.brpyucjrfjfgguqmydu) {
         if (!var2 && !this.bjtfkrbmfmbeaehajdu) {
            this.brpyucjrfjfgguqmydu = false;
         }

         return false;
      } else {
         return var1 && var2;
      }
   }
}
