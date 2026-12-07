package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class bbwrtuxlrckdvsnvxoq {
   public static final int bqflzlphwoxxkdpdjrk = 9;
   public static final int bnphowzrtivawoxwqxx = 50000;
   public static final int bwkrdsxunpbzrttjdoa = -225000;
   public static final int bwjvtrbebincluroqul = 225000;
   private static final int[][] btnumabizgpcegcncog = new int[][]{
      {82, 100, 101, 102, 103, 104, 105, 106, 91},
      {83, 44, 75, 42, 41, 40, 39, 38, 92},
      {84, 45, 14, 13, 12, 11, 10, 37, 93},
      {85, 46, 74, 3, 2, 1, 25, 36, 94},
      {86, 47, 72, 71, 5, 4, 24, 35, 95},
      {87, 51, 17, 9, 8, 7, 23, 34, 96},
      {88, 54, 18, 61, 62, 21, 22, 33, 97},
      {89, 26, 27, 28, 29, 30, 59, 32, 98},
      {90, 107, 108, 109, 110, 111, 112, 113, 99}
   };
   private static final int[][] bfoibvilcsbswfoepzx = new int[][]{
      {5, 3, 3, 3, 2, 2, 2, 2, 2},
      {5, 3, 3, 3, 2, 2, 2, 2, 2},
      {5, 3, 3, 3, 2, 2, 2, 2, 2},
      {5, 5, 5, 3, 2, 2, 2, 2, 2},
      {4, 4, 4, 4, 2, 2, 2, 2, 2},
      {4, 1, 1, 0, 0, 0, 0, 0, 2},
      {4, 1, 1, 0, 0, 0, 0, 0, 0},
      {0, 1, 0, 0, 0, 0, 0, 0, 0},
      {0, 1, 1, 1, 1, 1, 1, 1, 0}
   };
   private static final List<bbwrtuxlrckdvsnvxoq.bgwhwihbukxgcmfkmlw> bujowpkttaojzriqzoz = bgewqufhmxjycxbuiak();

   private bbwrtuxlrckdvsnvxoq() {
   }

   private static List<bbwrtuxlrckdvsnvxoq.bgwhwihbukxgcmfkmlw> bgewqufhmxjycxbuiak() {
      ArrayList var0 = new ArrayList(81);

      for (int var1 = 0; var1 < 9; var1++) {
         for (int var2 = 0; var2 < 9; var2++) {
            int var3 = -225000 + var2 * 50000;
            int var4 = -225000 + var1 * 50000;
            var0.add(
               new bbwrtuxlrckdvsnvxoq.bgwhwihbukxgcmfkmlw(
                  btnumabizgpcegcncog[var1][var2],
                  bbwrtuxlrckdvsnvxoq.bfxqezogxjgsojjjzvw.values()[bfoibvilcsbswfoepzx[var1][var2]],
                  var1,
                  var2,
                  var3,
                  var4,
                  var3 + 50000,
                  var4 + 50000
               )
            );
         }
      }

      return List.copyOf(var0);
   }

   public static List<bbwrtuxlrckdvsnvxoq.bgwhwihbukxgcmfkmlw> bgaxihfwwjzeobzfasm() {
      return bujowpkttaojzriqzoz;
   }

   public static bbwrtuxlrckdvsnvxoq.bgwhwihbukxgcmfkmlw bxgooclidzwohpzvqfu(int var0, int var1) {
      return var0 >= 0 && var0 < 9 && var1 >= 0 && var1 < 9 ? (bbwrtuxlrckdvsnvxoq.bgwhwihbukxgcmfkmlw)bujowpkttaojzriqzoz.get(var0 * 9 + var1) : null;
   }

   public static boolean bomsyzuxunriwsnfchy(String var0) {
      if (var0 != null && var0.length() <= 320) {
         String var1 = var0.trim().toLowerCase(Locale.ROOT);
         int var2 = var1.indexOf(58);
         if (var2 >= 0) {
            String var3 = var1.substring(var2 + 1);
            if (!var3.matches("[0-9]{1,5}")) {
               return false;
            }

            int var4 = Integer.parseInt(var3);
            if (var4 < 1 || var4 > 65535) {
               return false;
            }

            var1 = var1.substring(0, var2);
         }

         if (var1.endsWith(".")) {
            var1 = var1.substring(0, var1.length() - 1);
         }

         if (var1.length() <= 253 && var1.matches("[a-z0-9](?:[a-z0-9-]*[a-z0-9])?(?:\\.[a-z0-9](?:[a-z0-9-]*[a-z0-9])?)*")) {
            for (String var6 : var1.split("\\.")) {
               if (var6.length() > 63) {
                  return false;
               }
            }

            return var1.equals("donutsmp.net") || var1.endsWith(".donutsmp.net");
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(double var0, double var2, String var4, String var5, boolean var6) {
      bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq var7 = !bomsyzuxunriwsnfchy(var4)
         ? bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq.NOT_DONUTSMP
         : (
            !var6
               ? bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq.UNVERIFIED_COORDINATES
               : (
                  !"minecraft:overworld".equals(var5)
                     ? bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq.UNMAPPED_DIMENSION
                     : (
                        Double.isFinite(var0) && Double.isFinite(var2)
                           ? (
                              !(var0 < -225000.0) && !(var2 < -225000.0) && !(var0 >= 225000.0) && !(var2 >= 225000.0)
                                 ? bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq.READY
                                 : bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq.OUTSIDE_LAYOUT
                           )
                           : bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq.INVALID_COORDINATES
                     )
               )
         );
      if (var7 != bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq.READY) {
         return new bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm(var7, var0, var2, null, null);
      } else {
         int var8 = 0;
         int var9 = 0;

         while (var8 < 8 && var0 >= -225000 + (var8 + 1) * 50000) {
            var8++;
         }

         while (var9 < 8 && var2 >= -225000 + (var9 + 1) * 50000) {
            var9++;
         }

         bbwrtuxlrckdvsnvxoq.bgwhwihbukxgcmfkmlw var10 = bxgooclidzwohpzvqfu(var9, var8);
         bbwrtuxlrckdvsnvxoq.benumylyzzmtucdkghr var11 = bbwrtuxlrckdvsnvxoq.benumylyzzmtucdkghr.WEST;
         double var12 = var0 - var10.minX;
         if (var10.maxX - var0 < var12) {
            var12 = var10.maxX - var0;
            var11 = bbwrtuxlrckdvsnvxoq.benumylyzzmtucdkghr.EAST;
         }

         if (var2 - var10.minZ < var12) {
            var12 = var2 - var10.minZ;
            var11 = bbwrtuxlrckdvsnvxoq.benumylyzzmtucdkghr.NORTH;
         }

         if (var10.maxZ - var2 < var12) {
            var12 = var10.maxZ - var2;
            var11 = bbwrtuxlrckdvsnvxoq.benumylyzzmtucdkghr.SOUTH;
         }

         return new bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm(
            bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq.READY,
            var0,
            var2,
            var10,
            new bbwrtuxlrckdvsnvxoq.bkctflqpmnptkckehdv(var11, var12, bxgooclidzwohpzvqfu(var9 + var11.row, var8 + var11.column))
         );
      }
   }

   public static bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(double var0, double var2, String var4, String var5, boolean var6, boolean var7) {
      bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm var8 = bkctflqpmnptkckehdv(var0, var2, var4, var5, var6);
      if (var8.state == bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq.UNVERIFIED_COORDINATES && var7) {
         bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm var9 = bkctflqpmnptkckehdv(var0, var2, var4, var5, true);
         return var9.ready()
            ? new bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm(bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq.NATIVE_ESTIMATE, var0, var2, var9.region, var9.border)
            : var9;
      } else {
         return var8;
      }
   }

   public static bbwrtuxlrckdvsnvxoq.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm var0) {
      if (!benumylyzzmtucdkghr(var0)) {
         return null;
      } else {
         double var1 = 450000.0;
         return new bbwrtuxlrckdvsnvxoq.bvvjsfohvxmiundfxqx(
            Math.min(Math.nextDown(1.0), (var0.x - -225000.0) / var1), Math.min(Math.nextDown(1.0), (var0.z - -225000.0) / var1)
         );
      }
   }

   public static List<bbwrtuxlrckdvsnvxoq.bqvfnbleutdmpguxhqn> bkctflqpmnptkckehdv(bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm var0, double var1) {
      if (benumylyzzmtucdkghr(var0) && Double.isFinite(var1) && !(var1 < 1.0) && !(var1 > 450000.0)) {
         double var3 = var0.x - var1 / 2.0;
         double var5 = var0.z - var1 / 2.0;
         ArrayList var7 = new ArrayList();

         for (bbwrtuxlrckdvsnvxoq.bgwhwihbukxgcmfkmlw var9 : bujowpkttaojzriqzoz) {
            double var10 = Math.max(var3, var9.minX);
            double var12 = Math.max(var5, var9.minZ);
            double var14 = Math.min(var3 + var1, var9.maxX);
            double var16 = Math.min(var5 + var1, var9.maxZ);
            if (var14 > var10 && var16 > var12) {
               var7.add(
                  new bbwrtuxlrckdvsnvxoq.bqvfnbleutdmpguxhqn(
                     var9, (var10 - var3) / var1, (var12 - var5) / var1, (var14 - var10) / var1, (var16 - var12) / var1
                  )
               );
            }
         }

         return List.copyOf(var7);
      } else {
         return List.of();
      }
   }

   private static boolean benumylyzzmtucdkghr(bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm var0) {
      return var0 != null
         && var0.hasLocation()
         && Double.isFinite(var0.x)
         && Double.isFinite(var0.z)
         && var0.x >= -225000.0
         && var0.z >= -225000.0
         && var0.x < 225000.0
         && var0.z < 225000.0
         && var0.region != null
         && bxgooclidzwohpzvqfu(var0.region.row, var0.region.column) == var0.region
         && var0.x >= var0.region.minX
         && var0.x < var0.region.maxX
         && var0.z >= var0.region.minZ
         && var0.z < var0.region.maxZ;
   }

   public static enum benumylyzzmtucdkghr {
      WEST("W", -1, 0),
      EAST("E", 1, 0),
      NORTH("N", 0, -1),
      SOUTH("S", 0, 1);

      public final String label;
      private final int column;
      private final int row;

      private benumylyzzmtucdkghr(String var3, int var4, int var5) {
         this.label = var3;
         this.column = var4;
         this.row = var5;
      }
   }

   public static enum bfxqezogxjgsojjjzvw {
      EU_CENTRAL("EU Central", -6304157),
      EU_WEST("EU West", -16734621),
      NA_EAST("NA East", -11555350),
      NA_WEST("NA West", -13668678),
      ASIA("Asia", -671166),
      OCEANIA("Oceania", -227325);

      public final String label;
      public final int color;

      private bfxqezogxjgsojjjzvw(String var3, int var4) {
         this.label = var3;
         this.color = var4;
      }
   }

   public record bgwhwihbukxgcmfkmlw(int id, bbwrtuxlrckdvsnvxoq.bfxqezogxjgsojjjzvw host, int row, int column, int minX, int minZ, int maxX, int maxZ) {
   }

   public record bkctflqpmnptkckehdv(bbwrtuxlrckdvsnvxoq.benumylyzzmtucdkghr edge, double distance, bbwrtuxlrckdvsnvxoq.bgwhwihbukxgcmfkmlw next) {
   }

   public record bqvfnbleutdmpguxhqn(bbwrtuxlrckdvsnvxoq.bgwhwihbukxgcmfkmlw region, double x, double z, double width, double height) {
   }

   public static enum brtrqdjaojhkiehriqq {
      READY,
      NATIVE_ESTIMATE,
      NOT_DONUTSMP,
      UNVERIFIED_COORDINATES,
      UNMAPPED_DIMENSION,
      INVALID_COORDINATES,
      OUTSIDE_LAYOUT;
   }

   public record bsxubcxqdnuuobulofm(
      bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq state,
      double x,
      double z,
      bbwrtuxlrckdvsnvxoq.bgwhwihbukxgcmfkmlw region,
      bbwrtuxlrckdvsnvxoq.bkctflqpmnptkckehdv border
   ) {
      public boolean ready() {
         return this.state == bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq.READY;
      }

      public boolean hasLocation() {
         return this.ready() || this.state == bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq.NATIVE_ESTIMATE;
      }

      public boolean hasLocalPosition() {
         return (this.hasLocation() || this.state == bbwrtuxlrckdvsnvxoq.brtrqdjaojhkiehriqq.OUTSIDE_LAYOUT)
            && Double.isFinite(this.x)
            && Double.isFinite(this.z);
      }
   }

   public record bvvjsfohvxmiundfxqx(double x, double z) {
   }
}
