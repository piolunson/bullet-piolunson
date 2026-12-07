package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiPredicate;

public final class bupjcdexpmkvgzzrtxp {
   private bupjcdexpmkvgzzrtxp() {
   }

   public static <T> bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw<T> bkctflqpmnptkckehdv(
      List<bupjcdexpmkvgzzrtxp.benumylyzzmtucdkghr<T>> var0,
      int var1,
      bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr var2,
      boolean var3,
      boolean var4,
      int var5,
      BiPredicate<T, btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw> var6
   ) {
      if (var0 != null && var2 != null && var6 != null) {
         ArrayList var7 = new ArrayList();

         for (bupjcdexpmkvgzzrtxp.benumylyzzmtucdkghr var9 : var0) {
            if (var9 != null && var9.target != null && Double.isFinite(var9.health) && !(var9.health < 0.0)) {
               btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var10 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var9.box, var9.query, var0x -> true);
               if (var10 != null) {
                  var7.add(
                     new bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv(var9, new bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv<>(var9.target, var9.id, var10, var9.health))
                  );
               }
            }
         }

         Comparator var17 = bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var2);
         var7.sort((var1x, var2x) -> var17.compare(var1x.candidate, var2x.candidate));
         ArrayList var18 = new ArrayList();
         if (var4) {
            for (bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv var21 : var7) {
               var18.add(var21.candidate);
            }

            return new bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw<>(bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var18, var1, var2, var3), 0, false);
         } else {
            ArrayList var19 = new ArrayList();
            int var11 = Math.max(0, var5);
            int[] var12 = new int[]{0};
            boolean[] var13 = new boolean[]{false};

            for (bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv var15 : var7) {
               if (var12[0] >= var11) {
                  var13[0] = true;
                  break;
               }

               var12[0]++;
               if (var6.test(var15.request.target, var15.candidate.aim().point())) {
                  var18.add(var15.candidate);
               } else {
                  var19.add(var15);
               }
            }

            for (bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv var23 : var19) {
               if (var12[0] >= var11) {
                  var13[0] = true;
                  break;
               }

               btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var16 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var23.request.box, var23.request.query, var5x -> {
                  if (var5x.equals(var23.candidate.aim().point())) {
                     return false;
                  } else if (var12[0] >= var11) {
                     var13[0] = true;
                     return false;
                  } else {
                     var12[0]++;
                     return var6.test(var23.request.target, var5x);
                  }
               });
               if (var16 != null) {
                  var18.add(new bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var23.request.target, var23.request.id, var16, var23.request.health));
               }
            }

            return new bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw<>(bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var18, var1, var2, var3), var12[0], var13[0]);
         }
      } else {
         return new bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw<>(null, 0, false);
      }
   }

   public record benumylyzzmtucdkghr<T>(
      T target, int id, btktsyzjpevueiiqpxe.benumylyzzmtucdkghr box, btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm query, double health
   ) {
   }

   public record bfxqezogxjgsojjjzvw<T>(bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv<T> selected, int casts, boolean limited) {
   }

   private record bkctflqpmnptkckehdv<T>(bupjcdexpmkvgzzrtxp.benumylyzzmtucdkghr<T> request, bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv<T> candidate) {
   }
}
