package com.bulletclient.client.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class bpskbznkvmhcbkdfnsl {
   private bpskbznkvmhcbkdfnsl() {
   }

   public static bpskbznkvmhcbkdfnsl.benumylyzzmtucdkghr bkctflqpmnptkckehdv(int var0, int[] var1, int var2) {
      int var3 = Math.max(1, var0);
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;
      int var7 = Math.max(1, var2);
      ArrayList var8 = new ArrayList();

      for (int var9 = 0; var9 < var1.length; var9++) {
         int var10 = Math.min(var3, Math.max(20, var1[var9]));
         if (var4 > 0 && var4 + var10 > var3) {
            var4 = 0;
            var5 += var7 + 3;
         }

         var8.add(new bpskbznkvmhcbkdfnsl.bkctflqpmnptkckehdv(var9, var4, var5, var10, var7));
         var6 = Math.max(var6, var4 + var10);
         var4 += var10 + 3;
      }

      return new bpskbznkvmhcbkdfnsl.benumylyzzmtucdkghr(var8, var6, var8.isEmpty() ? 0 : var5 + var7);
   }

   public static int brtrqdjaojhkiehriqq(String var0, int var1) {
      String var2 = var0.toLowerCase(Locale.ROOT);

      return switch (var2) {
         case "red" -> -36993;
         case "blue" -> -8869121;
         case "green" -> -8856412;
         case "purple" -> -5006593;
         case "pink" -> -26160;
         case "orange" -> -20116;
         case "yellow" -> -8328;
         case "cyan" -> -8329749;
         case "white" -> -789254;
         default -> var1;
      };
   }

   public record benumylyzzmtucdkghr(List<bpskbznkvmhcbkdfnsl.bkctflqpmnptkckehdv> cells, int width, int height) {
      public benumylyzzmtucdkghr(List<bpskbznkvmhcbkdfnsl.bkctflqpmnptkckehdv> cells, int width, int height) {
         cells = List.copyOf(cells);
         this.cells = cells;
         this.width = width;
         this.height = height;
      }
   }

   public record bkctflqpmnptkckehdv(int option, int x, int y, int width, int height) {
      public boolean contains(int var1, int var2) {
         return var1 >= this.x && var1 < this.x + this.width && var2 >= this.y && var2 < this.y + this.height;
      }
   }
}
