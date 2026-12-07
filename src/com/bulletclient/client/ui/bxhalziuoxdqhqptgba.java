package com.bulletclient.client.ui;

public record bxhalziuoxdqhqptgba(int left, int top, int width, int viewportHeight, int count, int tileHeight, int gap, int scroll) {
   public bxhalziuoxdqhqptgba(int left, int top, int width, int viewportHeight, int count, int tileHeight, int gap, int scroll) {
      width = Math.max(0, width);
      viewportHeight = Math.max(0, viewportHeight);
      count = Math.max(0, count);
      tileHeight = Math.max(1, tileHeight);
      gap = Math.max(0, gap);
      scroll = Math.max(0, scroll);
      this.left = left;
      this.top = top;
      this.width = width;
      this.viewportHeight = viewportHeight;
      this.count = count;
      this.tileHeight = tileHeight;
      this.gap = gap;
      this.scroll = scroll;
   }

   public int columns() {
      return 1;
   }

   public int tileWidth() {
      return Math.max(0, (this.width - (this.columns() - 1) * this.gap) / this.columns());
   }

   public int rows() {
      return (this.count + this.columns() - 1) / this.columns();
   }

   public int contentHeight() {
      return this.rows() == 0 ? 0 : this.rows() * (this.tileHeight + this.gap) - this.gap;
   }

   public int maxScroll() {
      return Math.max(0, this.contentHeight() - this.viewportHeight);
   }

   public int x(int var1) {
      return this.left + var1 % this.columns() * (this.tileWidth() + this.gap);
   }

   public int y(int var1) {
      return this.top + var1 / this.columns() * (this.tileHeight + this.gap) - Math.min(this.scroll, this.maxScroll());
   }

   public int indexAt(int var1, int var2) {
      if (var1 >= this.left && var1 < this.left + this.width && var2 >= this.top && var2 < this.top + this.viewportHeight) {
         int var3 = var1 - this.left;
         int var4 = var2 - this.top + Math.min(this.scroll, this.maxScroll());
         int var5 = var3 / Math.max(1, this.tileWidth() + this.gap);
         int var6 = var4 / (this.tileHeight + this.gap);
         if (var5 < this.columns()
            && var3 % Math.max(1, this.tileWidth() + this.gap) < this.tileWidth()
            && var4 % (this.tileHeight + this.gap) < this.tileHeight) {
            int var7 = var6 * this.columns() + var5;
            return var7 < this.count ? var7 : -1;
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }
}
