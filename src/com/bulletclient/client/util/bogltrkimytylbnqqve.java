package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.function.Predicate;

public final class bogltrkimytylbnqqve {
   private bogltrkimytylbnqqve() {
   }

   public static bogltrkimytylbnqqve.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      bogltrkimytylbnqqve.bgwhwihbukxgcmfkmlw var0,
      bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1,
      bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var2,
      Predicate<bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw> var3,
      boolean var4,
      int var5
   ) {
      if (var5 < 1 || var5 > 4096) {
         throw new IllegalArgumentException("Invalid access-search budget");
      } else if (!var0.bkctflqpmnptkckehdv(var1)) {
         return new bogltrkimytylbnqqve.bvvjsfohvxmiundfxqx(List.of(), false, 0, false);
      } else {
         PriorityQueue var6 = new PriorityQueue(
            Comparator.comparingInt(bogltrkimytylbnqqve.bkctflqpmnptkckehdv::estimate).thenComparingInt(bogltrkimytylbnqqve.bkctflqpmnptkckehdv::cost)
         );
         HashMap var7 = new HashMap();
         HashMap var8 = new HashMap();
         HashSet var9 = new HashSet();
         var7.put(var1, 0);
         var6.add(new bogltrkimytylbnqqve.bkctflqpmnptkckehdv(var1, 0, bkctflqpmnptkckehdv(var1, var2)));

         while (!var6.isEmpty() && var9.size() < var5) {
            bogltrkimytylbnqqve.bkctflqpmnptkckehdv var10 = (bogltrkimytylbnqqve.bkctflqpmnptkckehdv)var6.remove();
            bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var11 = var10.node();
            if (var10.cost() == (Integer)var7.getOrDefault(var11, Integer.MAX_VALUE) && var9.add(var11)) {
               if (var3.test(var11)) {
                  ArrayList var17 = new ArrayList();
                  bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var18 = var11;

                  while (!var18.equals(var1)) {
                     bogltrkimytylbnqqve.bsxubcxqdnuuobulofm var19 = (bogltrkimytylbnqqve.bsxubcxqdnuuobulofm)var8.get(var18);
                     if (var19 == null) {
                        throw new IllegalStateException("Broken access path");
                     }

                     var17.add(var19);
                     var18 = var19.from();
                  }

                  Collections.reverse(var17);
                  return new bogltrkimytylbnqqve.bvvjsfohvxmiundfxqx(var17, true, var9.size(), false);
               }

               for (bogltrkimytylbnqqve.bsxubcxqdnuuobulofm var13 : bkctflqpmnptkckehdv(var0, var11, var4)) {
                  bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var14 = var13.to();

                  int var15 = switch (var13.kind()) {
                     case WALK -> 10;
                     case JUMP_UP -> 16;
                     case STEP_DOWN -> 10 + 2 * (var13.from().y() - var13.to().y());
                     case BRIDGE -> 55;
                     case PILLAR -> 65;
                  };
                  int var16 = var10.cost() + var15;
                  if (var16 < (Integer)var7.getOrDefault(var14, Integer.MAX_VALUE)) {
                     var7.put(var14, var16);
                     var8.put(var14, var13);
                     var6.add(new bogltrkimytylbnqqve.bkctflqpmnptkckehdv(var14, var16, var16 + bkctflqpmnptkckehdv(var14, var2)));
                  }
               }
            }
         }

         return new bogltrkimytylbnqqve.bvvjsfohvxmiundfxqx(List.of(), false, var9.size(), !var6.isEmpty());
      }
   }

   private static List<bogltrkimytylbnqqve.bsxubcxqdnuuobulofm> bkctflqpmnptkckehdv(
      bogltrkimytylbnqqve.bgwhwihbukxgcmfkmlw var0, bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1, boolean var2
   ) {
      ArrayList var3 = new ArrayList(13);

      for (int[] var7 : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
         bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var8 = var1.offset(var7[0], 0, var7[1]);
         if (bkctflqpmnptkckehdv(var0, var8)) {
            if (var0.bfxqezogxjgsojjjzvw(var8)) {
               var3.add(new bogltrkimytylbnqqve.bsxubcxqdnuuobulofm(var1, var8, bogltrkimytylbnqqve.benumylyzzmtucdkghr.WALK, null));
            } else {
               for (int var9 = 1; var9 <= 2; var9++) {
                  bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var10 = var8.offset(0, -var9, 0);
                  if (!bkctflqpmnptkckehdv(var0, var10)) {
                     break;
                  }

                  if (var0.bfxqezogxjgsojjjzvw(var10)) {
                     var3.add(new bogltrkimytylbnqqve.bsxubcxqdnuuobulofm(var1, var10, bogltrkimytylbnqqve.benumylyzzmtucdkghr.STEP_DOWN, null));
                     break;
                  }
               }

               bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var12 = var8.offset(0, -1, 0);
               if (var2 && var0.bvvjsfohvxmiundfxqx(var12) && var0.benumylyzzmtucdkghr(var12, var1.offset(0, -1, 0))) {
                  var3.add(new bogltrkimytylbnqqve.bsxubcxqdnuuobulofm(var1, var8, bogltrkimytylbnqqve.benumylyzzmtucdkghr.BRIDGE, var12));
               }
            }
         }

         bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var13 = var8.offset(0, 1, 0);
         if (bkctflqpmnptkckehdv(var0, var1.offset(0, 1, 0)) && bkctflqpmnptkckehdv(var0, var13) && var0.bfxqezogxjgsojjjzvw(var13)) {
            var3.add(new bogltrkimytylbnqqve.bsxubcxqdnuuobulofm(var1, var13, bogltrkimytylbnqqve.benumylyzzmtucdkghr.JUMP_UP, null));
         }
      }

      bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var11 = var1.offset(0, 1, 0);
      if (var2 && bkctflqpmnptkckehdv(var0, var11) && var0.bvvjsfohvxmiundfxqx(var1) && var0.benumylyzzmtucdkghr(var1, var1.offset(0, -1, 0))) {
         var3.add(new bogltrkimytylbnqqve.bsxubcxqdnuuobulofm(var1, var11, bogltrkimytylbnqqve.benumylyzzmtucdkghr.PILLAR, var1));
      }

      return var3;
   }

   private static boolean bkctflqpmnptkckehdv(bogltrkimytylbnqqve.bgwhwihbukxgcmfkmlw var0, bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1) {
      return var0.bkctflqpmnptkckehdv(var1) && var0.benumylyzzmtucdkghr(var1);
   }

   private static int bkctflqpmnptkckehdv(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var0, bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1) {
      return 8 * (Math.abs(var0.x() - var1.x()) + Math.abs(var0.y() - var1.y()) + Math.abs(var0.z() - var1.z()));
   }

   public static enum benumylyzzmtucdkghr {
      WALK,
      JUMP_UP,
      STEP_DOWN,
      BRIDGE,
      PILLAR;
   }

   public record bfxqezogxjgsojjjzvw(int x, int y, int z) {
      public bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw offset(int var1, int var2, int var3) {
         return new bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw(this.x + var1, this.y + var2, this.z + var3);
      }
   }

   public interface bgwhwihbukxgcmfkmlw {
      boolean bkctflqpmnptkckehdv(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1);

      boolean benumylyzzmtucdkghr(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1);

      boolean bfxqezogxjgsojjjzvw(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1);

      boolean bvvjsfohvxmiundfxqx(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1);

      boolean benumylyzzmtucdkghr(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1, bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var2);
   }

   private record bkctflqpmnptkckehdv(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw node, int cost, int estimate) {
   }

   public record bsxubcxqdnuuobulofm(
      bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw from,
      bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw to,
      bogltrkimytylbnqqve.benumylyzzmtucdkghr kind,
      bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw support
   ) {
   }

   public record bvvjsfohvxmiundfxqx(List<bogltrkimytylbnqqve.bsxubcxqdnuuobulofm> steps, boolean found, int visited, boolean exhausted) {
      public bvvjsfohvxmiundfxqx(List<bogltrkimytylbnqqve.bsxubcxqdnuuobulofm> steps, boolean found, int visited, boolean exhausted) {
         steps = List.copyOf(steps);
         this.steps = steps;
         this.found = found;
         this.visited = visited;
         this.exhausted = exhausted;
      }

      public bogltrkimytylbnqqve.bsxubcxqdnuuobulofm first() {
         return this.steps.isEmpty() ? null : (bogltrkimytylbnqqve.bsxubcxqdnuuobulofm)this.steps.getFirst();
      }
   }
}
