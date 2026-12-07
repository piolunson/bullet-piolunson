package com.bulletclient.client.compat.anubis.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2338;
import net.minecraft.class_243;

@Environment(EnvType.CLIENT)
public final class brtrqdjaojhkiehriqq {
   private static final int[][] bmdhcnmvlgpxuetdhaz = new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};

   private brtrqdjaojhkiehriqq() {
   }

   public static brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(Collection<class_2338> var0, brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var1) {
      ArrayList var2 = new ArrayList(var0.size() * 4);
      ArrayList var3 = new ArrayList(var0.size() * 3);

      for (class_2338 var5 : var0) {
         int[] var6 = new int[]{var5.method_10263(), var5.method_10264(), var5.method_10260()};
         bkctflqpmnptkckehdv(var6, var1, var3);
         benumylyzzmtucdkghr(var6, var1, var2);
      }

      return new brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw(bupjcdexpmkvgzzrtxp(var2), var3);
   }

   private static List<brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx> bupjcdexpmkvgzzrtxp(List<int[]> var0) {
      HashMap var1 = new HashMap();

      for (int[] var3 : var0) {
         int var4 = var3[0];
         int var5 = (var4 + 1) % 3;
         int var6 = (var4 + 2) % 3;
         ((List)var1.computeIfAbsent(List.of(var4, var3[1 + var5], var3[1 + var6]), var0x -> new ArrayList())).add(var3[1 + var4]);
      }

      ArrayList var14 = new ArrayList(var0.size());

      for (Entry var16 : var1.entrySet()) {
         int var17 = (Integer)((List)var16.getKey()).get(0);
         int var18 = (var17 + 1) % 3;
         int var7 = (var17 + 2) % 3;
         List var8 = (List)var16.getValue();
         var8.sort(null);
         int var9 = (Integer)var8.get(0);
         int var10 = var9 + 1;

         for (int var11 = 1; var11 <= var8.size(); var11++) {
            if (var11 < var8.size() && (Integer)var8.get(var11) == var10) {
               var10++;
            } else {
               int[] var12 = new int[3];
               int[] var13 = new int[3];
               var12[var18] = var13[var18] = (Integer)((List)var16.getKey()).get(1);
               var12[var7] = var13[var7] = (Integer)((List)var16.getKey()).get(2);
               var12[var17] = var9;
               var13[var17] = var10;
               var14.add(new brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx(bkctflqpmnptkckehdv(var12), bkctflqpmnptkckehdv(var13)));
               if (var11 < var8.size()) {
                  var9 = (Integer)var8.get(var11);
                  var10 = var9 + 1;
               }
            }
         }
      }

      return var14;
   }

   public static List<List<class_2338>> bkctflqpmnptkckehdv(Collection<class_2338> var0) {
      HashSet var1 = new HashSet(var0);
      ArrayList var2 = new ArrayList();
      ArrayDeque var3 = new ArrayDeque();

      while (!var1.isEmpty()) {
         class_2338 var4 = (class_2338)var1.iterator().next();
         var1.remove(var4);
         ArrayList var5 = new ArrayList();
         var3.add(var4);

         while (!var3.isEmpty()) {
            class_2338 var6 = (class_2338)var3.poll();
            var5.add(var6);

            for (int[] var10 : bmdhcnmvlgpxuetdhaz) {
               for (byte var11 = -1; var11 <= 1; var11 += 2) {
                  class_2338 var12 = var6.method_10069(var10[0] * var11, var10[1] * var11, var10[2] * var11);
                  if (var1.remove(var12)) {
                     var3.add(var12);
                  }
               }
            }
         }

         var2.add(var5);
      }

      return var2;
   }

   private static void bkctflqpmnptkckehdv(int[] var0, brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var1, List<brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv> var2) {
      for (int var3 = 0; var3 < 3; var3++) {
         int var4 = (var3 + 1) % 3;
         int var5 = (var3 + 2) % 3;

         for (byte var6 = -1; var6 <= 1; var6 += 2) {
            if (!var1.contains(
               var0[0] + bmdhcnmvlgpxuetdhaz[var3][0] * var6, var0[1] + bmdhcnmvlgpxuetdhaz[var3][1] * var6, var0[2] + bmdhcnmvlgpxuetdhaz[var3][2] * var6
            )) {
               int[] var7 = (int[])var0.clone();
               if (var6 > 0) {
                  var7[var3]++;
               }

               var2.add(
                  new brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(
                     bkctflqpmnptkckehdv(var7, var4, 0, var5, 0),
                     bkctflqpmnptkckehdv(var7, var4, 1, var5, 0),
                     bkctflqpmnptkckehdv(var7, var4, 1, var5, 1),
                     bkctflqpmnptkckehdv(var7, var4, 0, var5, 1)
                  )
               );
            }
         }
      }
   }

   private static void benumylyzzmtucdkghr(int[] var0, brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var1, List<int[]> var2) {
      for (int var3 = 0; var3 < 3; var3++) {
         int var4 = (var3 + 1) % 3;
         int var5 = (var3 + 2) % 3;

         for (byte var6 = -1; var6 <= 1; var6 += 2) {
            for (byte var7 = -1; var7 <= 1; var7 += 2) {
               boolean var8 = bkctflqpmnptkckehdv(var1, var0, var4, var6, -1, 0);
               boolean var9 = bkctflqpmnptkckehdv(var1, var0, var5, var7, -1, 0);
               boolean var10 = !var8 && !var9;
               boolean var11 = var8 && var9 && !bkctflqpmnptkckehdv(var1, var0, var4, var6, var5, var7);
               if (var10 || var11) {
                  int[] var12 = (int[])var0.clone();
                  if (var6 > 0) {
                     var12[var4]++;
                  }

                  if (var7 > 0) {
                     var12[var5]++;
                  }

                  var2.add(new int[]{var3, var12[0], var12[1], var12[2]});
               }
            }
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var0, int[] var1, int var2, int var3, int var4, int var5) {
      int var6 = var1[0] + (var2 == 0 ? var3 : 0) + (var4 == 0 ? var5 : 0);
      int var7 = var1[1] + (var2 == 1 ? var3 : 0) + (var4 == 1 ? var5 : 0);
      int var8 = var1[2] + (var2 == 2 ? var3 : 0) + (var4 == 2 ? var5 : 0);
      return var0.contains(var6, var7, var8);
   }

   private static class_243 bkctflqpmnptkckehdv(int[] var0, int var1, int var2, int var3, int var4) {
      int var5 = var0[0] + (var1 == 0 ? var2 : 0) + (var3 == 0 ? var4 : 0);
      int var6 = var0[1] + (var1 == 1 ? var2 : 0) + (var3 == 1 ? var4 : 0);
      int var7 = var0[2] + (var1 == 2 ? var2 : 0) + (var3 == 2 ? var4 : 0);
      return new class_243(var5, var6, var7);
   }

   private static class_243 bkctflqpmnptkckehdv(int[] var0) {
      return new class_243(var0[0], var0[1], var0[2]);
   }

   @FunctionalInterface
   @Environment(EnvType.CLIENT)
   public interface benumylyzzmtucdkghr {
      boolean contains(int var1, int var2, int var3);
   }

   @Environment(EnvType.CLIENT)
   public record bfxqezogxjgsojjjzvw(List<brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx> edges, List<brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv> faces) {
   }

   @Environment(EnvType.CLIENT)
   public record bkctflqpmnptkckehdv(class_243 a, class_243 b, class_243 c, class_243 d) {
   }

   @Environment(EnvType.CLIENT)
   public record bvvjsfohvxmiundfxqx(class_243 a, class_243 b) {
   }
}
