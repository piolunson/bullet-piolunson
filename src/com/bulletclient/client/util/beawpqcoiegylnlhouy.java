package com.bulletclient.client.util;

public final class beawpqcoiegylnlhouy {
   private final Object bzdipdhlwlnpqvxkxcp;
   private final Object bdyciauypjniriwcyfp;
   private final Object bdnmbzwtkgmsclhnxbr;
   private final Object bhbbpmsaetvqkchsykg;
   private final long bfpffkiefktwybkqfza;
   private final long bfwuicsrlfudfmklggr;
   private final int bfmglqpttptbodssoyc;
   private long bdozzhzsrdahfajemei = -1L;
   private int bmtdwhpssjvtdjkcuzz;

   private beawpqcoiegylnlhouy(Object var1, Object var2, Object var3, Object var4, long var5, long var7, int var9) {
      this.bzdipdhlwlnpqvxkxcp = var1;
      this.bdyciauypjniriwcyfp = var2;
      this.bdnmbzwtkgmsclhnxbr = var3;
      this.bhbbpmsaetvqkchsykg = var4;
      this.bfpffkiefktwybkqfza = var5;
      this.bfwuicsrlfudfmklggr = var7;
      this.bfmglqpttptbodssoyc = var9;
   }

   public static beawpqcoiegylnlhouy benumylyzzmtucdkghr(Object var0, Object var1, Object var2, Object var3, long var4, long var6, int var8) {
      return var0 != null && var1 != null && var2 != null && var3 != null && var4 >= 0L && var6 > 0L && var8 >= 0
         ? new beawpqcoiegylnlhouy(var0, var1, var2, var3, var4, var6, var8)
         : null;
   }

   public boolean bgqurtxjxahwllrsdlj(Object var1, Object var2) {
      return var1 == this.bdnmbzwtkgmsclhnxbr && var2 == this.bhbbpmsaetvqkchsykg;
   }

   public boolean bvvjsfohvxmiundfxqx(Object var1, Object var2, long var3, long var5) {
      return this.bgqurtxjxahwllrsdlj(var1, var2) && var3 == this.bfpffkiefktwybkqfza && var5 == this.bfwuicsrlfudfmklggr;
   }

   public boolean bfxqezogxjgsojjjzvw(Object var1, Object var2, Object var3, Object var4, long var5, long var7, long var9, int var11) {
      long var12 = (long)var11 - this.bfmglqpttptbodssoyc;
      if (this.bzdipdhlwlnpqvxkxcp == var1
         && this.bdyciauypjniriwcyfp == var2
         && this.bvvjsfohvxmiundfxqx(var3, var4, var5, var7)
         && var9 > 0L
         && this.bdozzhzsrdahfajemei < 0L
         && var12 >= 0L
         && var12 <= 3L) {
         this.bdozzhzsrdahfajemei = var9;
         this.bmtdwhpssjvtdjkcuzz = var11;
         return true;
      } else {
         return false;
      }
   }

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, long var4, long var6, int var8) {
      long var9 = (long)var8 - this.bfmglqpttptbodssoyc;
      return this.bzdipdhlwlnpqvxkxcp == var1
         && this.bdyciauypjniriwcyfp == var2
         && var3 == this.bdnmbzwtkgmsclhnxbr
         && this.bfpffkiefktwybkqfza == var4
         && var9 >= 0L
         && var9 <= 3L
         && (this.bdozzhzsrdahfajemei < 0L || this.bdozzhzsrdahfajemei == var6);
   }

   public boolean benumylyzzmtucdkghr(Object var1, Object var2, Object var3, long var4, long var6, int var8) {
      return this.bdozzhzsrdahfajemei >= 0L
         && this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var6, var8)
         && var8 > this.bfmglqpttptbodssoyc
         && var8 > this.bmtdwhpssjvtdjkcuzz;
   }
}
