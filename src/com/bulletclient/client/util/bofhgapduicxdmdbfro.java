package com.bulletclient.client.util;

public final class bofhgapduicxdmdbfro {
   private boolean bdvwykqeznyaganmxey;
   private boolean bmqfxjyfuezwjlklumi;
   private boolean blxowhkgnccwmiaswtb;
   private boolean biwmwclhodckriqzpuw;
   private boolean bbyqkpbgykuxfyclqxa;
   private boolean bxperqmxpuazxoqwocj;
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private Object bdsciqtqgzqcygrvnsw;
   private int beuvdldihigiisxlwzs;
   private int bjcbquftbvvaqavpwol;
   private boolean bwexahzfdetyqswnitk;
   private Object bpyomvosloozdevjrgh;
   private Object blgwgssaysmgcgjxokr;
   private int bjdngwrwtbjkuawxwli;

   public boolean bkctflqpmnptkckehdv(boolean var1, Object var2, Object var3, int var4) {
      if (!var1) {
         this.bobwzwehhhdsnmvhjhg(false, true);
         return false;
      } else if (var2 != null && var3 != null && var4 >= 0) {
         this.bmqfxjyfuezwjlklumi = true;
         if (!this.bbyqkpbgykuxfyclqxa && !this.bwexahzfdetyqswnitk) {
            this.bdvwykqeznyaganmxey = true;
            this.blxowhkgnccwmiaswtb = false;
            this.biwmwclhodckriqzpuw = true;
            this.bwexahzfdetyqswnitk = true;
            this.bpyomvosloozdevjrgh = var2;
            this.blgwgssaysmgcgjxokr = var3;
            this.bjdngwrwtbjkuawxwli = var4;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean bobwzwehhhdsnmvhjhg(boolean var1, boolean var2) {
      this.bdvwykqeznyaganmxey = var1;
      if (!var1) {
         this.blxowhkgnccwmiaswtb = true;
         this.baslxqtbkepyphpwjjd();
      } else if (!var2) {
         this.blxowhkgnccwmiaswtb = false;
         if (!this.bwexahzfdetyqswnitk) {
            this.biwmwclhodckriqzpuw = false;
         }
      }

      boolean var3 = var1 && var2 && !this.bmqfxjyfuezwjlklumi && !this.blxowhkgnccwmiaswtb && !this.bbyqkpbgykuxfyclqxa && !this.bwexahzfdetyqswnitk;
      this.bmqfxjyfuezwjlklumi = var2;
      if (var3) {
         this.biwmwclhodckriqzpuw = true;
      }

      return var3;
   }

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, int var4, int var5) {
      boolean var6 = this.bdvwykqeznyaganmxey
         && this.biwmwclhodckriqzpuw
         && !this.bbyqkpbgykuxfyclqxa
         && var1 != null
         && var2 != null
         && var3 != null
         && var4 >= 0
         && var5 > 0
         && (
            !this.bwexahzfdetyqswnitk
               || this.bpyomvosloozdevjrgh == var1
                  && this.blgwgssaysmgcgjxokr == var2
                  && var4 >= this.bjdngwrwtbjkuawxwli
                  && (long)var4 - this.bjdngwrwtbjkuawxwli <= 1L
         );
      this.biwmwclhodckriqzpuw = false;
      this.bsznqkpaitiibfrphjt();
      if (!var6) {
         return false;
      } else {
         this.brtrqdjaojhkiehriqq = var1;
         this.bqvfnbleutdmpguxhqn = var2;
         this.bdsciqtqgzqcygrvnsw = var3;
         this.beuvdldihigiisxlwzs = var4;
         this.bjcbquftbvvaqavpwol = var5;
         this.bxperqmxpuazxoqwocj = false;
         this.bbyqkpbgykuxfyclqxa = true;
         return true;
      }
   }

   public boolean bfxqezogxjgsojjjzvw(Object var1, Object var2, Object var3, int var4) {
      return this.bbyqkpbgykuxfyclqxa
         && this.bdvwykqeznyaganmxey
         && !this.blxowhkgnccwmiaswtb
         && var1 != null
         && var2 != null
         && var3 != null
         && this.brtrqdjaojhkiehriqq == var1
         && this.bqvfnbleutdmpguxhqn == var2
         && this.bdsciqtqgzqcygrvnsw == var3
         && var4 >= this.beuvdldihigiisxlwzs
         && (long)var4 - this.beuvdldihigiisxlwzs <= this.bjcbquftbvvaqavpwol;
   }

   public boolean bvvjsfohvxmiundfxqx(Object var1, Object var2, Object var3, int var4) {
      if (!this.bxperqmxpuazxoqwocj && this.bfxqezogxjgsojjjzvw(var1, var2, var3, var4)) {
         this.bxperqmxpuazxoqwocj = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean active() {
      return this.bbyqkpbgykuxfyclqxa;
   }

   public boolean bvjsxhkpluftkkbutiz() {
      return this.bxperqmxpuazxoqwocj;
   }

   public boolean bgfuvweeblrbtunjsnu() {
      return this.biwmwclhodckriqzpuw;
   }

   public static int bomsyzuxunriwsnfchy(int var0) {
      return var0 >= 0 && var0 < Integer.MAX_VALUE ? var0 + 1 : -1;
   }

   public static boolean bcrjzecsrhrdfmjliwi(int var0, int var1) {
      return var0 >= 0 && var1 == var0;
   }

   private void bsznqkpaitiibfrphjt() {
      this.bwexahzfdetyqswnitk = false;
      this.bpyomvosloozdevjrgh = null;
      this.blgwgssaysmgcgjxokr = null;
   }

   public void baslxqtbkepyphpwjjd() {
      this.bbyqkpbgykuxfyclqxa = false;
      this.biwmwclhodckriqzpuw = false;
      this.bsznqkpaitiibfrphjt();
      this.brtrqdjaojhkiehriqq = null;
      this.bqvfnbleutdmpguxhqn = null;
      this.bdsciqtqgzqcygrvnsw = null;
   }
}
