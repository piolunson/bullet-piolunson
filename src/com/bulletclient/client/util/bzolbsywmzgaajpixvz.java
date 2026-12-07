package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public final class bzolbsywmzgaajpixvz {
   private bzolbsywmzgaajpixvz() {
   }

   public static List<bzolbsywmzgaajpixvz.bfxqezogxjgsojjjzvw> bkctflqpmnptkckehdv(List<bzolbsywmzgaajpixvz.benumylyzzmtucdkghr> var0, double var1, int var3) {
      double var4 = Double.isFinite(var1) ? Math.max(0.0, Math.min(6.0, var1)) : 0.0;
      int var6 = Math.max(1, Math.min(512, var3));
      ArrayList var7 = new ArrayList();
      HashSet var8 = new HashSet();

      for (bzolbsywmzgaajpixvz.benumylyzzmtucdkghr var10 : var0) {
         if (var10 != null
            && var10.key != null
            && var10.count > 0
            && Double.isFinite(var10.x)
            && Double.isFinite(var10.y)
            && Double.isFinite(var10.z)
            && Double.isFinite(var10.distance)
            && var8.add(var10.id)) {
            var7.add(var10);
         }
      }

      var7.sort(
         Comparator.comparingInt(bzolbsywmzgaajpixvz.benumylyzzmtucdkghr::priority)
            .reversed()
            .thenComparingDouble(bzolbsywmzgaajpixvz.benumylyzzmtucdkghr::distance)
            .thenComparingInt(bzolbsywmzgaajpixvz.benumylyzzmtucdkghr::id)
      );
      ArrayList var28 = new ArrayList();
      HashMap var29 = new HashMap();

      for (bzolbsywmzgaajpixvz.benumylyzzmtucdkghr var12 : var7) {
         bzolbsywmzgaajpixvz.bvvjsfohvxmiundfxqx var13 = null;
         bzolbsywmzgaajpixvz.bkctflqpmnptkckehdv var14 = var4 > 0.0 ? bkctflqpmnptkckehdv(var12, var4) : null;
         Map var15 = var4 > 0.0 ? (Map)var29.get(var12.key) : null;
         if (var15 != null) {
            label102:
            for (int var16 = -1; var16 <= 1; var16++) {
               for (int var17 = -1; var17 <= 1; var17++) {
                  for (int var18 = -1; var18 <= 1; var18++) {
                     for (bzolbsywmzgaajpixvz.bvvjsfohvxmiundfxqx var20 : (List)var15.getOrDefault(
                        new bzolbsywmzgaajpixvz.bkctflqpmnptkckehdv(var14.x + var16, var14.y + var17, var14.z + var18), List.of()
                     )) {
                        bzolbsywmzgaajpixvz.benumylyzzmtucdkghr var21 = var20.bstxomphdlxcazjrnsf;
                        double var22 = var12.x - var21.x;
                        double var24 = var12.y - var21.y;
                        double var26 = var12.z - var21.z;
                        if (var22 * var22 + var24 * var24 + var26 * var26 <= var4 * var4) {
                           var13 = var20;
                           break label102;
                        }
                     }
                  }
               }
            }
         }

         if (var13 == null && var28.size() < var6) {
            var13 = new bzolbsywmzgaajpixvz.bvvjsfohvxmiundfxqx(var12);
            var28.add(var13);
            if (var4 > 0.0) {
               ((List)((Map)var29.computeIfAbsent(var12.key, var0x -> new HashMap())).computeIfAbsent(var14, var0x -> new ArrayList())).add(var13);
            }
         }

         if (var13 != null) {
            var13.bkctflqpmnptkckehdv(var12);
         }
      }

      ArrayList var30 = new ArrayList();

      for (bzolbsywmzgaajpixvz.bvvjsfohvxmiundfxqx var32 : var28) {
         var30.add(new bzolbsywmzgaajpixvz.bfxqezogxjgsojjjzvw(var32.bstxomphdlxcazjrnsf, List.copyOf(var32.bgifquitkmduzaasfgb), var32.count));
      }

      return List.copyOf(var30);
   }

   private static bzolbsywmzgaajpixvz.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bzolbsywmzgaajpixvz.benumylyzzmtucdkghr var0, double var1) {
      return new bzolbsywmzgaajpixvz.bkctflqpmnptkckehdv((int)Math.floor(var0.x / var1), (int)Math.floor(var0.y / var1), (int)Math.floor(var0.z / var1));
   }

   public record benumylyzzmtucdkghr(int id, Object key, double x, double y, double z, int count, int priority, double distance) {
   }

   public record bfxqezogxjgsojjjzvw(bzolbsywmzgaajpixvz.benumylyzzmtucdkghr anchor, List<bzolbsywmzgaajpixvz.benumylyzzmtucdkghr> members, long count) {
   }

   private record bkctflqpmnptkckehdv(int x, int y, int z) {
   }

   private static final class bvvjsfohvxmiundfxqx {
      final bzolbsywmzgaajpixvz.benumylyzzmtucdkghr bstxomphdlxcazjrnsf;
      final List<bzolbsywmzgaajpixvz.benumylyzzmtucdkghr> bgifquitkmduzaasfgb = new ArrayList();
      long count;

      bvvjsfohvxmiundfxqx(bzolbsywmzgaajpixvz.benumylyzzmtucdkghr var1) {
         this.bstxomphdlxcazjrnsf = var1;
      }

      void bkctflqpmnptkckehdv(bzolbsywmzgaajpixvz.benumylyzzmtucdkghr var1) {
         this.bgifquitkmduzaasfgb.add(var1);
         this.count = this.count + var1.count;
      }
   }
}
