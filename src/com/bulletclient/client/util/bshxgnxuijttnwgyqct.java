package com.bulletclient.client.util;

public final class bshxgnxuijttnwgyqct {
   private Object brtrqdjaojhkiehriqq;
   private Object bhlirdpwiycwfdxdtar;
   private int bgzvrxfezketqqsmfir = -1;
   private int selected = -1;

   public void bfxqezogxjgsojjjzvw(Object var1, Object var2, int var3, int var4) {
      this.brtrqdjaojhkiehriqq = var1;
      this.bhlirdpwiycwfdxdtar = var2;
      this.bgzvrxfezketqqsmfir = var3;
      this.selected = var4;
   }

   public boolean btktsyzjpevueiiqpxe(Object var1, Object var2, int var3) {
      return this.brtrqdjaojhkiehriqq != null
         && this.bhlirdpwiycwfdxdtar != null
         && this.brtrqdjaojhkiehriqq == var1
         && this.bhlirdpwiycwfdxdtar == var2
         && this.bgzvrxfezketqqsmfir >= 0
         && this.bgzvrxfezketqqsmfir < 9
         && this.selected >= 0
         && this.selected < 9
         && this.selected == var3;
   }

   public int btewvctgzwuxdhjclwb(Object var1, Object var2, int var3) {
      int var4 = this.btktsyzjpevueiiqpxe(var1, var2, var3) ? this.bgzvrxfezketqqsmfir : -1;
      this.bupjcdexpmkvgzzrtxp();
      return var4;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.brtrqdjaojhkiehriqq = this.bhlirdpwiycwfdxdtar = null;
      this.bgzvrxfezketqqsmfir = this.selected = -1;
   }
}
