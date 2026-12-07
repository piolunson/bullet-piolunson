package com.bulletclient.client.util;

public record bgzaducvwdwuxiksyav(int columns, int rows, int columnWidth, int rowHeight, int gap) {
   public static bgzaducvwdwuxiksyav fit(int var0, int var1) {
      int var2 = var0 >= 440 ? 2 : 1;
      int var3 = var2 == 2 ? 12 : 0;
      return new bgzaducvwdwuxiksyav(var2, (Math.max(0, var1) + var2 - 1) / var2, Math.max(1, (var0 - var3) / var2), 25, var3);
   }

   public int column(int var1) {
      return this.rows == 0 ? 0 : var1 / this.rows;
   }

   public int row(int var1) {
      return this.rows == 0 ? 0 : var1 % this.rows;
   }

   public int contentHeight() {
      return this.rows * this.rowHeight;
   }

   public int columnX(int var1) {
      return this.column(var1) * (this.columnWidth + this.gap);
   }
}
