package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class bgvhmxwsciufdwwectb {
   public static final int bpbmnqmdcrfcdxgtsrq = 250000;
   private static final int beheykwwjndewrbzfob = 32768;
   private static final int bkldsgajsttoqaeszue = 65536;

   private bgvhmxwsciufdwwectb() {
   }

   public static bgvhmxwsciufdwwectb.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(bngkmnybykltjerwmep var0) {
      int var1 = Integer.MAX_VALUE;
      int var2 = var1;
      int var3 = var1;
      int var4 = Integer.MIN_VALUE;
      int var5 = var4;
      int var6 = var4;

      for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var8 : var0.cells()) {
         var1 = Math.min(var1, var8.x());
         var2 = Math.min(var2, var8.y());
         var3 = Math.min(var3, var8.z());
         var4 = Math.max(var4, var8.x());
         var5 = Math.max(var5, var8.y());
         var6 = Math.max(var6, var8.z());
      }

      int var35 = var4 - var1 + 3;
      int var36 = var5 - var2 + 3;
      int var9 = var6 - var3 + 3;
      long var10 = (long)var35 * var36 * var9;
      if (var10 > 250000L) {
         return bvvjsfohvxmiundfxqx(var1, var2, var3, var4 + 1, var5 + 1, var6 + 1);
      } else {
         int var12 = var1 - 1;
         int var13 = var2 - 1;
         int var14 = var3 - 1;
         boolean[] var15 = new boolean[(int)var10];
         boolean[] var16 = new boolean[(int)var10];

         for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var18 : var0.cells()) {
            var15[bqvfnbleutdmpguxhqn(var18.x() - var12, var18.y() - var13, var18.z() - var14, var35, var9)] = true;
         }

         int[] var37 = new int[(int)var10];
         int var38 = 0;
         int var19 = 1;
         var16[0] = true;

         while (var38 < var19) {
            int var20 = var37[var38++];
            int var21 = var20 % var35;
            int var22 = var20 / var35 % var9;
            int var23 = var20 / (var35 * var9);

            for (bgvhmxwsciufdwwectb.bvgzgwrclrwtmyyzdmz var27 : bgvhmxwsciufdwwectb.bvgzgwrclrwtmyyzdmz.values()) {
               int var28 = var21 + var27.dx;
               int var29 = var23 + var27.dy;
               int var30 = var22 + var27.dz;
               if (var28 >= 0 && var28 < var35 && var29 >= 0 && var29 < var36 && var30 >= 0 && var30 < var9) {
                  int var31 = bqvfnbleutdmpguxhqn(var28, var29, var30, var35, var9);
                  if (!var15[var31] && !var16[var31]) {
                     var16[var31] = true;
                     var37[var19++] = var31;
                  }
               }
            }
         }

         ArrayList var39 = new ArrayList();
         HashMap var40 = new HashMap();

         for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var43 : var0.cells()) {
            for (bgvhmxwsciufdwwectb.bvgzgwrclrwtmyyzdmz var48 : bgvhmxwsciufdwwectb.bvgzgwrclrwtmyyzdmz.values()) {
               int var49 = bqvfnbleutdmpguxhqn(var43.x() - var12 + var48.dx, var43.y() - var13 + var48.dy, var43.z() - var14 + var48.dz, var35, var9);
               if (var16[var49]) {
                  var39.add(new bgvhmxwsciufdwwectb.benumylyzzmtucdkghr(var43, var48));
                  bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq[] var50 = bkctflqpmnptkckehdv(var43, var48);

                  for (int var51 = 0; var51 < 4; var51++) {
                     bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var52 = var50[var51];
                     bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var32 = var50[(var51 + 1) % 4];
                     bgvhmxwsciufdwwectb.bqvfnbleutdmpguxhqn var33 = bkctflqpmnptkckehdv(var52, var32) < 0
                        ? new bgvhmxwsciufdwwectb.bqvfnbleutdmpguxhqn(var52, var32)
                        : new bgvhmxwsciufdwwectb.bqvfnbleutdmpguxhqn(var32, var52);
                     bgvhmxwsciufdwwectb.bfxqezogxjgsojjjzvw var34 = (bgvhmxwsciufdwwectb.bfxqezogxjgsojjjzvw)var40.computeIfAbsent(
                        var33, var0x -> new bgvhmxwsciufdwwectb.bfxqezogxjgsojjjzvw()
                     );
                     var34.bvoktouorrvnxsawjuo = var34.bvoktouorrvnxsawjuo | 1 << var48.ordinal();
                     var34.bjjgvjuycdfylyejgkz++;
                     var34.water = var34.water | bvvjsfohvxmiundfxqx(var43);
                  }

                  if (var39.size() > 32768 || var40.size() > 65536) {
                     return bvvjsfohvxmiundfxqx(var1, var2, var3, var4 + 1, var5 + 1, var6 + 1);
                  }
               }
            }
         }

         HashMap var42 = new HashMap();
         var40.forEach((var1x, var2x) -> {
            if (var2x.bjjgvjuycdfylyejgkz <= 1 || Integer.bitCount(var2x.bvoktouorrvnxsawjuo) != 1) {
               bkctflqpmnptkckehdv(var42, var1x.a(), var1x.b(), var2x.water);
            }
         });
         ArrayList var44 = new ArrayList();
         var42.forEach((var1x, var2x) -> {
            var2x.sort(Comparator.comparingInt(bgvhmxwsciufdwwectb.bvvjsfohvxmiundfxqx::start));
            int var3x = ((bgvhmxwsciufdwwectb.bvvjsfohvxmiundfxqx)var2x.getFirst()).start();
            int var4x = ((bgvhmxwsciufdwwectb.bvvjsfohvxmiundfxqx)var2x.getFirst()).end();

            for (int var5x = 1; var5x < var2x.size(); var5x++) {
               bgvhmxwsciufdwwectb.bvvjsfohvxmiundfxqx var6x = (bgvhmxwsciufdwwectb.bvvjsfohvxmiundfxqx)var2x.get(var5x);
               if (var6x.start() <= var4x) {
                  var4x = Math.max(var4x, var6x.end());
               } else {
                  var44.add(bkctflqpmnptkckehdv(var1x, var3x, var4x));
                  var3x = var6x.start();
                  var4x = var6x.end();
               }
            }

            var44.add(bkctflqpmnptkckehdv(var1x, var3x, var4x));
         });
         var44.sort(
            Comparator.comparingInt(var0x -> var0x.a().x())
               .thenComparingInt(var0x -> var0x.a().y())
               .thenComparingInt(var0x -> var0x.a().z())
               .thenComparingInt(var0x -> var0x.b().x())
               .thenComparingInt(var0x -> var0x.b().y())
               .thenComparingInt(var0x -> var0x.b().z())
         );
         return new bgvhmxwsciufdwwectb.bgwhwihbukxgcmfkmlw(List.copyOf(var39), List.copyOf(var44), false);
      }
   }

   public static boolean bvvjsfohvxmiundfxqx(bngkmnybykltjerwmep.bkctflqpmnptkckehdv var0) {
      return var0.state().startsWith("minecraft:water") || var0.state().startsWith("minecraft:bubble_column");
   }

   public static boolean bkctflqpmnptkckehdv(bgvhmxwsciufdwwectb.bkctflqpmnptkckehdv var0, double var1, double var3, double var5, double var7) {
      double var9 = var0.b().x() - var0.a().x();
      double var11 = var0.b().y() - var0.a().y();
      double var13 = var0.b().z() - var0.a().z();
      double var15 = var9 * var9 + var11 * var11 + var13 * var13;
      double var17 = var15 == 0.0
         ? 0.0
         : Math.max(0.0, Math.min(1.0, ((var1 - var0.a().x()) * var9 + (var3 - var0.a().y()) * var11 + (var5 - var0.a().z()) * var13) / var15));
      double var19 = var1 - var0.a().x() - var17 * var9;
      double var21 = var3 - var0.a().y() - var17 * var11;
      double var23 = var5 - var0.a().z() - var17 * var13;
      return var19 * var19 + var21 * var21 + var23 * var23 <= var7;
   }

   private static int bqvfnbleutdmpguxhqn(int var0, int var1, int var2, int var3, int var4) {
      return (var1 * var4 + var2) * var3 + var0;
   }

   private static int bkctflqpmnptkckehdv(bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var0, bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var1) {
      int var2 = Integer.compare(var0.x(), var1.x());
      if (var2 == 0) {
         var2 = Integer.compare(var0.y(), var1.y());
      }

      return var2 != 0 ? var2 : Integer.compare(var0.z(), var1.z());
   }

   private static void bkctflqpmnptkckehdv(
      Map<bgvhmxwsciufdwwectb.bsxubcxqdnuuobulofm, List<bgvhmxwsciufdwwectb.bvvjsfohvxmiundfxqx>> var0,
      bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var1,
      bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var2,
      boolean var3
   ) {
      int var4 = var1.x() != var2.x() ? 0 : (var1.y() != var2.y() ? 1 : 2);
      int var5 = var4 == 0 ? var1.x() : (var4 == 1 ? var1.y() : var1.z());
      int var6 = var4 == 0 ? var2.x() : (var4 == 1 ? var2.y() : var2.z());
      bgvhmxwsciufdwwectb.bsxubcxqdnuuobulofm var7 = new bgvhmxwsciufdwwectb.bsxubcxqdnuuobulofm(
         var4, var4 == 0 ? var1.y() : var1.x(), var4 == 2 ? var1.y() : var1.z(), var3
      );
      ((List)var0.computeIfAbsent(var7, var0x -> new ArrayList())).add(new bgvhmxwsciufdwwectb.bvvjsfohvxmiundfxqx(Math.min(var5, var6), Math.max(var5, var6)));
   }

   private static bgvhmxwsciufdwwectb.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bgvhmxwsciufdwwectb.bsxubcxqdnuuobulofm var0, int var1, int var2) {
      bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var3 = var0.axis() == 0
         ? new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var1, var0.u(), var0.v())
         : (
            var0.axis() == 1
               ? new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var0.u(), var1, var0.v())
               : new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var0.u(), var0.v(), var1)
         );
      bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var4 = var0.axis() == 0
         ? new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var2, var0.u(), var0.v())
         : (
            var0.axis() == 1
               ? new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var0.u(), var2, var0.v())
               : new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var0.u(), var0.v(), var2)
         );
      return new bgvhmxwsciufdwwectb.bkctflqpmnptkckehdv(var3, var4, var0.water());
   }

   private static bgvhmxwsciufdwwectb.bgwhwihbukxgcmfkmlw bvvjsfohvxmiundfxqx(int var0, int var1, int var2, int var3, int var4, int var5) {
      ArrayList var6 = new ArrayList();

      for (int var10 : new int[]{var1, var4}) {
         for (int var14 : new int[]{var2, var5}) {
            var6.add(
               new bgvhmxwsciufdwwectb.bkctflqpmnptkckehdv(
                  new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var0, var10, var14), new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var3, var10, var14), false
               )
            );
         }
      }

      for (int var21 : new int[]{var0, var3}) {
         for (int var29 : new int[]{var2, var5}) {
            var6.add(
               new bgvhmxwsciufdwwectb.bkctflqpmnptkckehdv(
                  new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var21, var1, var29), new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var21, var4, var29), false
               )
            );
         }
      }

      for (int var22 : new int[]{var0, var3}) {
         for (int var30 : new int[]{var1, var4}) {
            var6.add(
               new bgvhmxwsciufdwwectb.bkctflqpmnptkckehdv(
                  new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var22, var30, var2), new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var22, var30, var5), false
               )
            );
         }
      }

      return new bgvhmxwsciufdwwectb.bgwhwihbukxgcmfkmlw(List.of(), List.copyOf(var6), true);
   }

   private static bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq[] bkctflqpmnptkckehdv(
      bngkmnybykltjerwmep.bkctflqpmnptkckehdv var0, bgvhmxwsciufdwwectb.bvgzgwrclrwtmyyzdmz var1
   ) {
      int var2 = var0.x();
      int var3 = var0.y();
      int var4 = var0.z();
      bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var5 = new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var2, var3, var4);
      bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var6 = new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var2 + 1, var3, var4);
      bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var7 = new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var2, var3, var4 + 1);
      bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var8 = new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var2 + 1, var3, var4 + 1);
      bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var9 = new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var2, var3 + 1, var4);
      bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var10 = new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var2 + 1, var3 + 1, var4);
      bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var11 = new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var2, var3 + 1, var4 + 1);
      bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq var12 = new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq(var2 + 1, var3 + 1, var4 + 1);

      return switch (var1) {
         case DOWN -> new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq[]{var5, var6, var8, var7};
         case UP -> new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq[]{var9, var11, var12, var10};
         case NORTH -> new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq[]{var5, var9, var10, var6};
         case SOUTH -> new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq[]{var7, var8, var12, var11};
         case WEST -> new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq[]{var5, var7, var11, var9};
         case EAST -> new bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq[]{var6, var10, var12, var8};
      };
   }

   public record benumylyzzmtucdkghr(bngkmnybykltjerwmep.bkctflqpmnptkckehdv cell, bgvhmxwsciufdwwectb.bvgzgwrclrwtmyyzdmz side) {
   }

   private static final class bfxqezogxjgsojjjzvw {
      int bvoktouorrvnxsawjuo;
      int bjjgvjuycdfylyejgkz;
      boolean water;
   }

   public record bgwhwihbukxgcmfkmlw(
      List<bgvhmxwsciufdwwectb.benumylyzzmtucdkghr> faces, List<bgvhmxwsciufdwwectb.bkctflqpmnptkckehdv> edges, boolean boundedFallback
   ) {
   }

   public record bkctflqpmnptkckehdv(bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq a, bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq b, boolean water) {
   }

   private record bqvfnbleutdmpguxhqn(bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq a, bgvhmxwsciufdwwectb.brtrqdjaojhkiehriqq b) {
   }

   public record brtrqdjaojhkiehriqq(int x, int y, int z) {
   }

   private record bsxubcxqdnuuobulofm(int axis, int u, int v, boolean water) {
   }

   public static enum bvgzgwrclrwtmyyzdmz {
      DOWN(0, -1, 0),
      UP(0, 1, 0),
      NORTH(0, 0, -1),
      SOUTH(0, 0, 1),
      WEST(-1, 0, 0),
      EAST(1, 0, 0);

      final int dx;
      final int dy;
      final int dz;

      private bvgzgwrclrwtmyyzdmz(int var3, int var4, int var5) {
         this.dx = var3;
         this.dy = var4;
         this.dz = var5;
      }
   }

   private record bvvjsfohvxmiundfxqx(int start, int end) {
   }
}
