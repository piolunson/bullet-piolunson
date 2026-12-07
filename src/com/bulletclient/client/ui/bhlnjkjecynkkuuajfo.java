package com.bulletclient.client.ui;

record bhlnjkjecynkkuuajfo(int x, int y, int width, int height, int columns, int rowHeight, int gapX, int gapY) {
   static bhlnjkjecynkkuuajfo window(biwzzcptwarlwsbpttu var0, int var1, int var2, int var3, int var4, int var5) {
      return new bhlnjkjecynkkuuajfo(var1, var2, var3, var4, var5, 36, var5 == 2 ? 8 : 0, Math.max(6, var0.windowGapY));
   }

   int stride() {
      return this.rowHeight + this.gapY;
   }

   int cellX(int var1) {
      int var2 = var1 % this.columns;
      return this.x + var2 * (this.width - (this.columns - 1) * this.gapX) / this.columns + var2 * this.gapX;
   }

   int cellWidth(int var1) {
      int var2 = var1 % this.columns;
      int var3 = this.width - (this.columns - 1) * this.gapX;
      return (var2 + 1) * var3 / this.columns - var2 * var3 / this.columns;
   }

   int cellY(int var1, int var2) {
      return this.y + var1 / this.columns * this.stride() - var2;
   }

   int maxScroll(int var1) {
      int var2 = (var1 + this.columns - 1) / this.columns;
      return Math.max(0, var2 * this.stride() - this.gapY - this.height);
   }

   boolean contains(int var1, int var2) {
      return var1 >= this.x && var1 < this.x + this.width && var2 >= this.y && var2 < this.y + this.height;
   }

   int hit(int var1, int var2, int var3, int var4) {
      int var5 = var2 - this.y + var3;
      if (this.contains(var1, var2) && var5 >= 0 && var5 % this.stride() < this.rowHeight) {
         int var6 = var5 / this.stride() * this.columns;

         for (int var7 = var6; var7 < Math.min(var6 + this.columns, var4); var7++) {
            int var8 = this.cellX(var7);
            if (var1 >= var8 && var1 < var8 + this.cellWidth(var7)) {
               return var7;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   static int panelColumns(int var0, int var1, int var2) {
      return Math.max(1, Math.min(var1, (var0 + var2) / (80 + var2)));
   }
}
