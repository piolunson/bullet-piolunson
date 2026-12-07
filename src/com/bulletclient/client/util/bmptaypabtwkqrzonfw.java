package com.bulletclient.client.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

public final class bmptaypabtwkqrzonfw {
   private bmptaypabtwkqrzonfw() {
   }

   public static boolean bkctflqpmnptkckehdv(bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var0, bmptaypabtwkqrzonfw.bsxubcxqdnuuobulofm var1) {
      return var1.cell(var0) == bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.CLEAR
         && var1.cell(new bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw(var0.x, var0.y + 1, var0.z)) == bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.CLEAR
         && var1.cell(new bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw(var0.x, var0.y - 1, var0.z)) == bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.SUPPORT;
   }

   public static boolean bkctflqpmnptkckehdv(
      bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var0, bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var1, bmptaypabtwkqrzonfw.bsxubcxqdnuuobulofm var2, int var3
   ) {
      long var4 = Math.abs((long)var1.x - var0.x) + Math.abs((long)var1.z - var0.z);
      long var6 = (long)var0.y - var1.y;
      return var4 == 1L
         && var6 >= 0L
         && var6 <= var3
         && var3 <= 1
         && bkctflqpmnptkckehdv(var0, var2)
         && bkctflqpmnptkckehdv(var1, var2)
         && (var6 == 0L || var2.cell(new bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw(var1.x, var1.y + 2, var1.z)) == bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.CLEAR);
   }

   public static bmptaypabtwkqrzonfw.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var0,
      bmptaypabtwkqrzonfw.bkctflqpmnptkckehdv var1,
      Predicate<bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw> var2,
      bmptaypabtwkqrzonfw.bsxubcxqdnuuobulofm var3,
      int var4,
      int var5
   ) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var4 >= 1 && var4 <= 4096 && var5 >= 0 && var5 <= 1) {
         if (var1.contains(var0) && bkctflqpmnptkckehdv(var0, var3)) {
            ArrayDeque var6 = new ArrayDeque();
            HashMap var7 = new HashMap();
            var6.add(var0);
            var7.put(var0, var0);
            int[][] var8 = new int[][]{{0, -1}, {1, 0}, {0, 1}, {-1, 0}};
            boolean var9 = false;

            while (!var6.isEmpty()) {
               bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var10 = (bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw)var6.removeFirst();
               if (var2.test(var10)) {
                  return new bmptaypabtwkqrzonfw.bvvjsfohvxmiundfxqx(bkctflqpmnptkckehdv(var10, var0, var7), false);
               }

               for (int[] var14 : var8) {
                  for (int var15 = 0; var15 <= var5; var15++) {
                     bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var16 = new bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw(
                        var10.x + var14[0], var10.y - var15, var10.z + var14[1]
                     );
                     if (var1.contains(var16) && !var7.containsKey(var16) && bkctflqpmnptkckehdv(var10, var16, var3, var5)) {
                        if (var7.size() < var4) {
                           var7.put(var16, var10);
                           var6.addLast(var16);
                           break;
                        }

                        var9 = true;
                     }
                  }
               }
            }

            return new bmptaypabtwkqrzonfw.bvvjsfohvxmiundfxqx(List.of(), var9);
         } else {
            return new bmptaypabtwkqrzonfw.bvvjsfohvxmiundfxqx(List.of(), false);
         }
      } else {
         throw new IllegalArgumentException("Use a finite route budget and at most one block of descent");
      }
   }

   private static List<bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw> bkctflqpmnptkckehdv(
      bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var0,
      bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var1,
      Map<bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw, bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw> var2
   ) {
      ArrayList var3 = new ArrayList();
      bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var4 = var0;

      while (true) {
         var3.add(var4);
         if (var4.equals(var1)) {
            Collections.reverse(var3);
            return var3;
         }

         var4 = (bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw)var2.get(var4);
      }
   }

   public static enum benumylyzzmtucdkghr {
      UNKNOWN,
      CLEAR,
      SUPPORT,
      HAZARD;
   }

   public record bfxqezogxjgsojjjzvw(int x, int y, int z) {
   }

   public record bkctflqpmnptkckehdv(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
      public bkctflqpmnptkckehdv(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
         if (minX <= maxX && minY <= maxY && minZ <= maxZ) {
            this.minX = minX;
            this.minY = minY;
            this.minZ = minZ;
            this.maxX = maxX;
            this.maxY = maxY;
            this.maxZ = maxZ;
         } else {
            throw new IllegalArgumentException("Ordered navigation bounds are required");
         }
      }

      public boolean contains(bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var1) {
         return var1.x >= this.minX && var1.x <= this.maxX && var1.y >= this.minY && var1.y <= this.maxY && var1.z >= this.minZ && var1.z <= this.maxZ;
      }
   }

   @FunctionalInterface
   public interface bsxubcxqdnuuobulofm {
      bmptaypabtwkqrzonfw.benumylyzzmtucdkghr cell(bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var1);
   }

   public record bvvjsfohvxmiundfxqx(List<bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw> nodes, boolean budgetExhausted) {
      public bvvjsfohvxmiundfxqx(List<bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw> nodes, boolean budgetExhausted) {
         nodes = List.copyOf(nodes);
         this.nodes = nodes;
         this.budgetExhausted = budgetExhausted;
      }

      public boolean reached() {
         return !this.nodes.isEmpty();
      }
   }
}
