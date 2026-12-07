package com.bulletclient.client.ui;

public record bxdqzobyltkxlokvcvp(
   bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv allOff, bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv guiKey, bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv configs
) {
   public static final int WIDTH = 378;
   private static final int GAP = 6;

   public static bxdqzobyltkxlokvcvp at(int var0, int var1, int var2, int var3) {
      int var4 = Math.max(1, var2);
      bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv[] var5 = new bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv[3];
      int[] var6 = new int[]{150, 124, 92};
      int var7 = var0;
      int var8 = var1;

      for (int var9 = 0; var9 < var5.length; var9++) {
         int var10 = Math.min(var4, var6[var9]);
         if (var7 != var0 && var7 + var10 > var0 + var4) {
            var7 = var0;
            var8 += var3 + 6;
         }

         var5[var9] = new bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(var7, var8, var10, var3);
         var7 += var10 + 6;
      }

      return new bxdqzobyltkxlokvcvp(var5[0], var5[1], var5[2]);
   }

   public int left() {
      return this.allOff.x();
   }

   public int bottom() {
      return this.configs.y() + this.configs.height();
   }

   public int actionAt(int var1, int var2) {
      return this.allOff.contains(var1, var2) ? 1 : (this.guiKey.contains(var1, var2) ? 2 : (this.configs.contains(var1, var2) ? 3 : 0));
   }

   public record bkctflqpmnptkckehdv(int x, int y, int width, int height) {
      public boolean contains(int var1, int var2) {
         return this.width > 0 && this.height > 0 && var1 >= this.x && var2 >= this.y && var1 < this.x + this.width && var2 < this.y + this.height;
      }
   }
}
