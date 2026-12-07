package com.bulletclient.client.util;

public final class bitjjyqwkvwrmqanhyo {
   private final bshxgnxuijttnwgyqct bjdwwpjcvoykycroalc = new bshxgnxuijttnwgyqct();
   private long biqwssdngjldnqlgvbh = Long.MIN_VALUE;

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, int var3, int var4, long var5) {
      if (var1 != null && var2 != null && var3 >= 0 && var3 < 9 && var4 >= 0 && var4 < 9) {
         int var7 = this.bjdwwpjcvoykycroalc.btewvctgzwuxdhjclwb(var1, var2, var3);
         this.bjdwwpjcvoykycroalc.bfxqezogxjgsojjjzvw(var1, var2, var7 >= 0 ? var7 : var3, var4);
         this.biqwssdngjldnqlgvbh = var5;
         return true;
      } else {
         return false;
      }
   }

   public boolean btktsyzjpevueiiqpxe(Object var1, Object var2, int var3) {
      return this.bjdwwpjcvoykycroalc.btktsyzjpevueiiqpxe(var1, var2, var3);
   }

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, int var3, long var4) {
      return this.btktsyzjpevueiiqpxe(var1, var2, var3) && var4 > this.biqwssdngjldnqlgvbh;
   }

   public int btewvctgzwuxdhjclwb(Object var1, Object var2, int var3) {
      int var4 = this.bjdwwpjcvoykycroalc.btewvctgzwuxdhjclwb(var1, var2, var3);
      this.biqwssdngjldnqlgvbh = Long.MIN_VALUE;
      return var4;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bjdwwpjcvoykycroalc.bupjcdexpmkvgzzrtxp();
      this.biqwssdngjldnqlgvbh = Long.MIN_VALUE;
   }
}
