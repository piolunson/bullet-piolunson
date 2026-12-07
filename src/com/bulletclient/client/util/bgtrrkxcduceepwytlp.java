package com.bulletclient.client.util;

public final class bgtrrkxcduceepwytlp {
   public static final int bkixosqnztjsehldyhk = 16;
   public static final int bxttwifmlbqvjlfjbqg = 2;
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private Object bdsciqtqgzqcygrvnsw;
   private int beuvdldihigiisxlwzs;
   private int blzpoyvwtpodaushqln;
   private boolean bbyqkpbgykuxfyclqxa;
   private boolean bxperqmxpuazxoqwocj;

   public boolean bsxubcxqdnuuobulofm(Object var1, Object var2, Object var3, int var4) {
      if (!this.bbyqkpbgykuxfyclqxa && var1 != null && var2 != null && var3 != null) {
         this.brtrqdjaojhkiehriqq = var1;
         this.bqvfnbleutdmpguxhqn = var2;
         this.bssjifcbliuubueddkh = var3;
         this.bdsciqtqgzqcygrvnsw = null;
         this.beuvdldihigiisxlwzs = var4;
         this.blzpoyvwtpodaushqln = 0;
         this.bxperqmxpuazxoqwocj = false;
         this.bbyqkpbgykuxfyclqxa = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean bghnyqmsipbfbcztnyh(Object var1) {
      if (this.bbyqkpbgykuxfyclqxa && this.bdsciqtqgzqcygrvnsw == null && var1 != null) {
         this.bdsciqtqgzqcygrvnsw = var1;
         return true;
      } else {
         return false;
      }
   }

   public boolean benumylyzzmtucdkghr(Object var1, Object var2, Object var3, Object var4, int var5) {
      return this.bbyqkpbgykuxfyclqxa
         && !this.bxperqmxpuazxoqwocj
         && this.brtrqdjaojhkiehriqq == var1
         && this.bqvfnbleutdmpguxhqn == var2
         && this.bssjifcbliuubueddkh == var3
         && this.bdsciqtqgzqcygrvnsw == var4
         && var5 >= this.beuvdldihigiisxlwzs
         && (long)var5 - this.beuvdldihigiisxlwzs <= 16L;
   }

   public boolean bdqkywrfjwjfpcefuki() {
      if (this.bbyqkpbgykuxfyclqxa && !this.bxperqmxpuazxoqwocj && this.blzpoyvwtpodaushqln < 2) {
         this.blzpoyvwtpodaushqln++;
         return true;
      } else {
         return false;
      }
   }

   public boolean bfxqezogxjgsojjjzvw(Object var1, Object var2, Object var3, Object var4, int var5) {
      if (!this.benumylyzzmtucdkghr(var1, var2, var3, var4, var5)) {
         return false;
      } else {
         this.bxperqmxpuazxoqwocj = true;
         return true;
      }
   }

   public boolean active() {
      return this.bbyqkpbgykuxfyclqxa;
   }

   public int bkfdahrdplrmgfkndry() {
      return this.blzpoyvwtpodaushqln;
   }

   public int basoihkwptryxoszlkv() {
      return this.beuvdldihigiisxlwzs;
   }

   public void baslxqtbkepyphpwjjd() {
      this.bbyqkpbgykuxfyclqxa = false;
      this.brtrqdjaojhkiehriqq = this.bqvfnbleutdmpguxhqn = this.bssjifcbliuubueddkh = this.bdsciqtqgzqcygrvnsw = null;
   }

   public static double bkctflqpmnptkckehdv(double var0, double var2, double var4, boolean var6, boolean var7) {
      return Double.isFinite(var0) && !(var0 < 0.0) && Double.isFinite(var2) && Double.isFinite(var4)
         ? Math.sqrt(var0) - (var2 > 0.6 ? 4 : 0) - (var6 ? 6 : 0) - (var7 ? 0.5 : 0.0) + Math.min(180.0, Math.abs(var4)) / 360.0
         : Double.POSITIVE_INFINITY;
   }
}
