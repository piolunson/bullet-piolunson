package com.bulletclient.client.util;

public final class bqjwpjxbnzfxjxhrate {
   private boolean bbyqkpbgykuxfyclqxa;
   private boolean bdcpckufqwczrmyelgc;
   private int beuvdldihigiisxlwzs;
   private int bvfnvnjisxxnvektagv;

   public void blyosljivckuietwish(int var1, int var2) {
      this.bbyqkpbgykuxfyclqxa = true;
      this.bdcpckufqwczrmyelgc = false;
      this.beuvdldihigiisxlwzs = var1;
      this.bvfnvnjisxxnvektagv = var1 + Math.max(0, var2);
   }

   public void bbcnwnsagshdshpfueg(boolean var1) {
      if (this.bbyqkpbgykuxfyclqxa) {
         this.bdcpckufqwczrmyelgc = var1;
      }
   }

   public void bckkgzckssokflycpoy(boolean var1) {
      if (!var1) {
         this.bdcpckufqwczrmyelgc = false;
      }
   }

   public void byebjhxwxuuhhohvhji() {
      this.bdcpckufqwczrmyelgc = false;
   }

   public boolean active() {
      return this.bbyqkpbgykuxfyclqxa;
   }

   public boolean bbommqicrrgcgiwqodo(int var1) {
      return this.bbyqkpbgykuxfyclqxa && (var1 < this.beuvdldihigiisxlwzs || var1 - this.beuvdldihigiisxlwzs > 60);
   }

   public boolean benumylyzzmtucdkghr(int var1, boolean var2, boolean var3, boolean var4) {
      return this.bbyqkpbgykuxfyclqxa
         && this.bdcpckufqwczrmyelgc
         && var4
         && var2
         && !var3
         && var1 >= this.bvfnvnjisxxnvektagv
         && !this.bbommqicrrgcgiwqodo(var1);
   }

   public boolean bvgzgwrclrwtmyyzdmz(int var1, boolean var2, boolean var3) {
      return this.bbyqkpbgykuxfyclqxa && !this.bbommqicrrgcgiwqodo(var1) && (var3 || var2 && this.bdcpckufqwczrmyelgc && var1 < this.bvfnvnjisxxnvektagv);
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bbyqkpbgykuxfyclqxa = this.bdcpckufqwczrmyelgc = false;
      this.beuvdldihigiisxlwzs = this.bvfnvnjisxxnvektagv = 0;
   }
}
