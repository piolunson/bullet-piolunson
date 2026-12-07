package com.bulletclient.client.util;

public final class bvqwdtlzzeraxzqbvov {
   private boolean bmqfxjyfuezwjlklumi;
   private boolean blxowhkgnccwmiaswtb;
   private boolean biwmwclhodckriqzpuw;
   private boolean bbyqkpbgykuxfyclqxa;
   private boolean bxperqmxpuazxoqwocj;
   private boolean bkakisadahjhdshjzfk;
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private Object bdsciqtqgzqcygrvnsw;
   private int beuvdldihigiisxlwzs;
   private int bjcbquftbvvaqavpwol;

   public boolean bobwzwehhhdsnmvhjhg(boolean var1, boolean var2) {
      if (!var1) {
         this.blxowhkgnccwmiaswtb = true;
      }

      if (var1 && !var2) {
         this.blxowhkgnccwmiaswtb = false;
      }

      boolean var3 = var1 && var2 && !this.bmqfxjyfuezwjlklumi && !this.blxowhkgnccwmiaswtb;
      this.bmqfxjyfuezwjlklumi = var2;
      if (!var1 || !var2 || this.blxowhkgnccwmiaswtb) {
         this.biwmwclhodckriqzpuw = false;
         this.bbyqkpbgykuxfyclqxa = false;
      } else if (var3) {
         this.biwmwclhodckriqzpuw = true;
      }

      return var3;
   }

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, int var4, int var5) {
      boolean var6 = this.biwmwclhodckriqzpuw && this.bmqfxjyfuezwjlklumi && var1 != null && var2 != null && var3 != null;
      this.biwmwclhodckriqzpuw = false;
      if (!var6) {
         return false;
      } else {
         this.bkakisadahjhdshjzfk = false;
         return this.bfxqezogxjgsojjjzvw(var1, var2, var3, var4, var5);
      }
   }

   public boolean benumylyzzmtucdkghr(Object var1, Object var2, Object var3, int var4, int var5) {
      if (!this.bbyqkpbgykuxfyclqxa && var1 != null && var2 != null && var3 != null) {
         this.bkakisadahjhdshjzfk = true;
         return this.bfxqezogxjgsojjjzvw(var1, var2, var3, var4, var5);
      } else {
         return false;
      }
   }

   private boolean bfxqezogxjgsojjjzvw(Object var1, Object var2, Object var3, int var4, int var5) {
      this.brtrqdjaojhkiehriqq = var1;
      this.bqvfnbleutdmpguxhqn = var2;
      this.bdsciqtqgzqcygrvnsw = var3;
      this.beuvdldihigiisxlwzs = var4;
      this.bjcbquftbvvaqavpwol = Math.max(1, var5);
      this.bxperqmxpuazxoqwocj = false;
      this.bbyqkpbgykuxfyclqxa = true;
      return true;
   }

   public boolean bfxqezogxjgsojjjzvw(Object var1, Object var2, Object var3, int var4) {
      return this.bbyqkpbgykuxfyclqxa
         && (this.bkakisadahjhdshjzfk || this.bmqfxjyfuezwjlklumi)
         && this.brtrqdjaojhkiehriqq == var1
         && this.bqvfnbleutdmpguxhqn == var2
         && this.bdsciqtqgzqcygrvnsw == var3
         && var4 >= this.beuvdldihigiisxlwzs
         && var4 - this.beuvdldihigiisxlwzs <= this.bjcbquftbvvaqavpwol;
   }

   public boolean bvvjsfohvxmiundfxqx(Object var1, Object var2, Object var3, int var4) {
      if (!this.bxperqmxpuazxoqwocj && this.bfxqezogxjgsojjjzvw(var1, var2, var3, var4)) {
         this.bxperqmxpuazxoqwocj = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean bvjsxhkpluftkkbutiz() {
      return this.bxperqmxpuazxoqwocj;
   }

   public boolean active() {
      return this.bbyqkpbgykuxfyclqxa;
   }

   public void baslxqtbkepyphpwjjd() {
      this.bbyqkpbgykuxfyclqxa = false;
      this.bkakisadahjhdshjzfk = false;
      this.biwmwclhodckriqzpuw = false;
      this.brtrqdjaojhkiehriqq = this.bqvfnbleutdmpguxhqn = this.bdsciqtqgzqcygrvnsw = null;
   }
}
