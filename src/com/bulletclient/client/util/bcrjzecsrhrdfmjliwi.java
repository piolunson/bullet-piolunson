package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class bcrjzecsrhrdfmjliwi {
   public static final int bvmbdkpaftpmgsoktow = 512;

   private bcrjzecsrhrdfmjliwi() {
   }

   public static Set<Long> bkctflqpmnptkckehdv(List<bcrjzecsrhrdfmjliwi.bkctflqpmnptkckehdv> var0, bcrjzecsrhrdfmjliwi.benumylyzzmtucdkghr var1, int var2) {
      if (var0 != null && var1 != null && var0.size() <= 512) {
         LinkedHashMap var3 = new LinkedHashMap();

         for (bcrjzecsrhrdfmjliwi.bkctflqpmnptkckehdv var5 : var0) {
            if (var5 != null && var5.type != null && var1.accepts(var5.type)) {
               var3.putIfAbsent(var5.id, var5);
            }
         }

         ArrayList var14 = new ArrayList(var3.values());
         var14.sort(Comparator.comparingLong(bcrjzecsrhrdfmjliwi.bkctflqpmnptkckehdv::id));
         if (!var1.mergeNeighbors) {
            if (var1.minimum > 0 && var14.size() < var1.minimum) {
               return Set.of();
            } else {
               LinkedHashSet var16 = new LinkedHashSet();

               for (bcrjzecsrhrdfmjliwi.bkctflqpmnptkckehdv var18 : var14) {
                  var16.add(var18.id);
               }

               return Set.copyOf(var16);
            }
         } else {
            boolean[] var15 = new boolean[var14.size()];
            Object var6 = List.of();
            int var7 = var1.minimum > 0 ? var1.minimum : (var2 <= 2 ? 5 : 3);

            for (int var8 = 0; var8 < var14.size(); var8++) {
               if (!var15[var8]) {
                  ArrayList var9 = new ArrayList();
                  var15[var8] = true;
                  var9.add((bcrjzecsrhrdfmjliwi.bkctflqpmnptkckehdv)var14.get(var8));

                  for (int var10 = 0; var10 < var9.size(); var10++) {
                     bcrjzecsrhrdfmjliwi.bkctflqpmnptkckehdv var11 = (bcrjzecsrhrdfmjliwi.bkctflqpmnptkckehdv)var9.get(var10);

                     for (int var12 = 0; var12 < var14.size(); var12++) {
                        bcrjzecsrhrdfmjliwi.bkctflqpmnptkckehdv var13 = (bcrjzecsrhrdfmjliwi.bkctflqpmnptkckehdv)var14.get(var12);
                        if (!var15[var12]
                           && Math.abs((long)var11.x - var13.x) <= 12L
                           && Math.abs((long)var11.y - var13.y) <= 8L
                           && Math.abs((long)var11.z - var13.z) <= 12L) {
                           var15[var12] = true;
                           var9.add(var13);
                        }
                     }
                  }

                  boolean var21 = var1.minimum == 0 && var9.stream().anyMatch(var0x -> var0x.type == bcrjzecsrhrdfmjliwi.bfxqezogxjgsojjjzvw.SHULKER);
                  if ((var9.size() >= var7 || var21) && var9.size() > var6.size()) {
                     var6 = var9;
                  }
               }
            }

            LinkedHashSet var19 = new LinkedHashSet();

            for (bcrjzecsrhrdfmjliwi.bkctflqpmnptkckehdv var22 : var6) {
               var19.add(var22.id);
            }

            return Set.copyOf(var19);
         }
      } else {
         return Set.of();
      }
   }

   public record benumylyzzmtucdkghr(boolean chests, boolean barrels, boolean shulkers, int minimum, boolean mergeNeighbors) {
      public benumylyzzmtucdkghr(boolean chests, boolean barrels, boolean shulkers, int minimum, boolean mergeNeighbors) {
         if (minimum >= 0 && minimum <= 128) {
            this.chests = chests;
            this.barrels = barrels;
            this.shulkers = shulkers;
            this.minimum = minimum;
            this.mergeNeighbors = mergeNeighbors;
         } else {
            throw new IllegalArgumentException("Storage minimum outside 0..128");
         }
      }

      boolean accepts(bcrjzecsrhrdfmjliwi.bfxqezogxjgsojjjzvw var1) {
         return switch (var1) {
            case CHEST -> this.chests;
            case BARREL -> this.barrels;
            case SHULKER -> this.shulkers;
         };
      }
   }

   public static enum bfxqezogxjgsojjjzvw {
      CHEST,
      BARREL,
      SHULKER;
   }

   public record bkctflqpmnptkckehdv(long id, int x, int y, int z, bcrjzecsrhrdfmjliwi.bfxqezogxjgsojjjzvw type) {
   }
}
