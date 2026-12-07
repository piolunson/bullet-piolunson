package com.bulletclient.client.util;

public final class blszfmtbgdcevnfoakn {
   private blszfmtbgdcevnfoakn() {
   }

   public static blszfmtbgdcevnfoakn.benumylyzzmtucdkghr bkctflqpmnptkckehdv(int var0, int var1, int var2, double var3, double var5, double var7, double var9) {
      int var11 = var1 + 8;
      int var12 = var2 + 7;
      int var13 = Math.max(1, (int)((var7 - var3 + 8.0) / var11));
      int var14 = Math.max(0, (int)(var3 / var11));
      int var15 = Math.max(1, (int)((var9 - var5 + 7.0) / var12));
      int var16 = Math.max(0, (int)(var5 / var12));
      int var17 = var13 + var14;
      int var18 = Math.min(Math.max(0, var0), (var15 + var16) * var17);
      blszfmtbgdcevnfoakn.benumylyzzmtucdkghr var19 = new blszfmtbgdcevnfoakn.benumylyzzmtucdkghr(
         var18, Math.max(0, var0 - var18), var15, var16, var13, var17, 0, 0, 0, 0, var11, var12
      );
      int var20 = 0;
      int var21 = 0;
      int var22 = 0;
      int var23 = 0;

      for (int var24 = 0; var24 < var18; var24++) {
         blszfmtbgdcevnfoakn.bkctflqpmnptkckehdv var25 = var19.cell(var24);
         var20 = Math.min(var20, var25.column);
         var21 = Math.max(var21, var25.column);
         var22 = Math.min(var22, var25.row);
         var23 = Math.max(var23, var25.row);
      }

      return new blszfmtbgdcevnfoakn.benumylyzzmtucdkghr(
         var18,
         var19.hidden,
         var15,
         var16,
         var13,
         var17,
         var20,
         var22,
         var18 == 0 ? 0 : (var21 - var20) * var11 + var1,
         var18 == 0 ? 0 : (var23 - var22) * var12 + var2,
         var11,
         var12
      );
   }

   public record benumylyzzmtucdkghr(
      int visible,
      int hidden,
      int rowsBelow,
      int rowsAbove,
      int columnsRight,
      int columns,
      int minColumn,
      int minRow,
      int width,
      int height,
      int pitchX,
      int pitchY
   ) {
      public blszfmtbgdcevnfoakn.bkctflqpmnptkckehdv cell(int var1) {
         int var2 = this.rowsBelow * this.columns;
         int var3 = var1 < var2 ? var1 / this.rowsBelow : (var1 - var2) / Math.max(1, this.rowsAbove);
         int var4 = var1 < var2 ? var1 % this.rowsBelow : -1 - (var1 - var2) % Math.max(1, this.rowsAbove);
         int var5 = var3 < this.columnsRight ? var3 : -1 - (var3 - this.columnsRight);
         return new blszfmtbgdcevnfoakn.bkctflqpmnptkckehdv(var5, var4);
      }
   }

   public record bkctflqpmnptkckehdv(int column, int row) {
   }
}
