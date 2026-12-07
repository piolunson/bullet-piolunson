package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;

public final class bfxgrfjpqthfzwfmwxj {
   private static final int bswflrnjoqvcoyzhazh = 24;
   private static final int[] bdualdetcsnrzwodxqa = new int[]{24, 20, 16, 12, 8};
   private static final int[] bjkugvqkowgapuwzyfr = new int[]{6, 5, 3, 2, 2};
   private final ArrayList<bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw> bvxctqimkcrarjkrohe = new ArrayList();
   private final ArrayList<bfxgrfjpqthfzwfmwxj.brtrqdjaojhkiehriqq> bbqfvzrjxmavtftjbqv = new ArrayList();
   private final ArrayList<bfxgrfjpqthfzwfmwxj.bsxubcxqdnuuobulofm> biafonnhfzqwzgegwfw = new ArrayList();
   private boolean biddjejabmxgifbawfj = true;

   public static bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bfxgrfjpqthfzwfmwxj.bqvfnbleutdmpguxhqn var0, int var1, int var2, int var3, int var4, int var5
   ) {
      if (var4 != 0 && var4 != 2) {
         throw new IllegalArgumentException("Horizontal axis required");
      } else {
         for (int var6 = 1; var6 <= 2; var6++) {
            if (benumylyzzmtucdkghr(var0, var1, var2, var3, var4, var6)) {
               int var7 = 0;
               int var8 = 0;

               while (var7 + 1 < 12 && benumylyzzmtucdkghr(var0, var1 - (var4 == 0 ? var7 + 1 : 0), var2, var3 - (var4 == 2 ? var7 + 1 : 0), var4, var6)) {
                  var7++;
               }

               while (var7 + var8 + 1 < 24 && benumylyzzmtucdkghr(var0, var1 + (var4 == 0 ? var8 + 1 : 0), var2, var3 + (var4 == 2 ? var8 + 1 : 0), var4, var6)) {
                  var8++;
               }

               int var9 = var7 + var8 + 1;
               if (var9 >= bdualdetcsnrzwodxqa[bwsrtfwoupxrakocijp(var5)]) {
                  bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv var10 = var4 == 0
                     ? new bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv(var1 - var7, var2, var3, var1 + var8 + 1, var2 + 2, var3 + var6)
                     : new bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv(var1, var2, var3 - var7, var1 + var6, var2 + 2, var3 + var8 + 1);
                  return new bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw(bfxgrfjpqthfzwfmwxj.bvvjsfohvxmiundfxqx.TUNNEL, var10, var4, var9, 0, 0, 0, 18 + var9 / 2);
               }
            }
         }

         return null;
      }
   }

   private static boolean benumylyzzmtucdkghr(bfxgrfjpqthfzwfmwxj.bqvfnbleutdmpguxhqn var0, int var1, int var2, int var3, int var4, int var5) {
      for (int var6 = 0; var6 < var5; var6++) {
         int var13 = var1 + (var4 == 2 ? var6 : 0);
         int var14 = var3 + (var4 == 0 ? var6 : 0);
         if (var0.bqvdvpmbaqjnapcphxm(var13, var2, var14) != bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.AIR
            || var0.bqvdvpmbaqjnapcphxm(var13, var2 + 1, var14) != bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.AIR
            || var0.bqvdvpmbaqjnapcphxm(var13, var2 - 1, var14) != bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.NATURAL
            || var0.bqvdvpmbaqjnapcphxm(var13, var2 + 2, var14) != bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.NATURAL) {
            return false;
         }
      }

      for (int var9 : new int[]{-1, var5}) {
         int var10 = var1 + (var4 == 2 ? var9 : 0);
         int var11 = var3 + (var4 == 0 ? var9 : 0);
         if (var0.bqvdvpmbaqjnapcphxm(var10, var2, var11) != bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.NATURAL
            || var0.bqvdvpmbaqjnapcphxm(var10, var2 + 1, var11) != bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.NATURAL) {
            return false;
         }
      }

      return true;
   }

   public static bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bfxgrfjpqthfzwfmwxj.bqvfnbleutdmpguxhqn var0, int var1, int var2, int var3, int var4
   ) {
      for (int var5 = 1; var5 <= 2; var5++) {
         if (benumylyzzmtucdkghr(var0, var1, var2, var3, var5)) {
            int var6 = 0;
            int var7 = 0;

            while (var6 + 1 < 12 && benumylyzzmtucdkghr(var0, var1, var2 - var6 - 1, var3, var5)) {
               var6++;
            }

            while (var6 + var7 + 1 < 24 && benumylyzzmtucdkghr(var0, var1, var2 + var7 + 1, var3, var5)) {
               var7++;
            }

            int var8 = var6 + var7 + 1;
            if (var8 >= bdualdetcsnrzwodxqa[bwsrtfwoupxrakocijp(var4)]) {
               return new bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw(
                  bfxgrfjpqthfzwfmwxj.bvvjsfohvxmiundfxqx.SHAFT,
                  new bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv(var1, var2 - var6, var3, var1 + var5, var2 + var7 + 1, var3 + var5),
                  1,
                  var8,
                  0,
                  0,
                  0,
                  18 + var8 / 2
               );
            }
         }
      }

      return null;
   }

   private static boolean benumylyzzmtucdkghr(bfxgrfjpqthfzwfmwxj.bqvfnbleutdmpguxhqn var0, int var1, int var2, int var3, int var4) {
      for (int var5 = 0; var5 < var4; var5++) {
         for (int var6 = 0; var6 < var4; var6++) {
            if (var0.bqvdvpmbaqjnapcphxm(var1 + var5, var2, var3 + var6) != bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.AIR) {
               return false;
            }
         }
      }

      for (int var7 = 0; var7 < var4; var7++) {
         if (var0.bqvdvpmbaqjnapcphxm(var1 - 1, var2, var3 + var7) != bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.NATURAL
            || var0.bqvdvpmbaqjnapcphxm(var1 + var4, var2, var3 + var7) != bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.NATURAL
            || var0.bqvdvpmbaqjnapcphxm(var1 + var7, var2, var3 - 1) != bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.NATURAL
            || var0.bqvdvpmbaqjnapcphxm(var1 + var7, var2, var3 + var4) != bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.NATURAL) {
            return false;
         }
      }

      return true;
   }

   public void bkctflqpmnptkckehdv(bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw var1) {
      if (var1 != null) {
         for (int var2 = 0; var2 < this.bvxctqimkcrarjkrohe.size(); var2++) {
            bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw var3 = (bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw)this.bvxctqimkcrarjkrohe.get(var2);
            if (var3.kind == var1.kind && var3.axis == var1.axis && bkctflqpmnptkckehdv(var3.bounds, var1.bounds, var3.axis)) {
               bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv var4 = bkctflqpmnptkckehdv(var3.bounds, var1.bounds);
               int var5 = var3.axis == 0 ? var4.maxX() - var4.minX() : (var3.axis == 1 ? var4.maxY() - var4.minY() : var4.maxZ() - var4.minZ());
               this.bvxctqimkcrarjkrohe
                  .set(var2, new bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw(var3.kind, var4, var3.axis, var5, 0, 0, 0, 18 + Math.min(12, var5 / 2)));
               return;
            }
         }

         if (this.bvxctqimkcrarjkrohe.size() < 8) {
            this.bvxctqimkcrarjkrohe.add(var1);
         }
      }
   }

   public void bkctflqpmnptkckehdv(int var1, int var2, int var3, bfxgrfjpqthfzwfmwxj.benumylyzzmtucdkghr var4) {
      bfxgrfjpqthfzwfmwxj.brtrqdjaojhkiehriqq var5 = new bfxgrfjpqthfzwfmwxj.brtrqdjaojhkiehriqq(var1, var2, var3, var4);
      if (this.bbqfvzrjxmavtftjbqv.size() < 128 && !this.bbqfvzrjxmavtftjbqv.contains(var5)) {
         this.bbqfvzrjxmavtftjbqv.add(var5);
      }
   }

   public void boqdqcsleionnxvtguc(int var1, int var2, int var3) {
      bfxgrfjpqthfzwfmwxj.bsxubcxqdnuuobulofm var4 = new bfxgrfjpqthfzwfmwxj.bsxubcxqdnuuobulofm(var1, var2, var3);
      if (!this.biafonnhfzqwzgegwfw.contains(var4)) {
         if (this.biafonnhfzqwzgegwfw.size() < 64) {
            this.biafonnhfzqwzgegwfw.add(var4);
         } else {
            this.biddjejabmxgifbawfj = false;
         }
      }
   }

   public bfxgrfjpqthfzwfmwxj.bgwhwihbukxgcmfkmlw btaomodwytqnozbssan(int var1, boolean var2) {
      ArrayList var3 = new ArrayList(this.bvxctqimkcrarjkrohe);
      if (var2 && this.biddjejabmxgifbawfj) {
         boolean[] var4 = new boolean[this.bbqfvzrjxmavtftjbqv.size()];

         for (int var5 = 0; var5 < this.bbqfvzrjxmavtftjbqv.size() && var3.size() < 12; var5++) {
            if (!var4[var5]) {
               ArrayList var6 = new ArrayList();
               var4[var5] = true;
               var6.add(var5);

               for (int var7 = 0; var7 < var6.size(); var7++) {
                  bfxgrfjpqthfzwfmwxj.brtrqdjaojhkiehriqq var8 = (bfxgrfjpqthfzwfmwxj.brtrqdjaojhkiehriqq)this.bbqfvzrjxmavtftjbqv.get((Integer)var6.get(var7));

                  for (int var9 = 0; var9 < this.bbqfvzrjxmavtftjbqv.size(); var9++) {
                     if (!var4[var9] && bkctflqpmnptkckehdv(var8, (bfxgrfjpqthfzwfmwxj.brtrqdjaojhkiehriqq)this.bbqfvzrjxmavtftjbqv.get(var9))) {
                        var4[var9] = true;
                        var6.add(var9);
                     }
                  }
               }

               int var21 = 0;
               int var23 = 0;
               int var25 = 0;
               bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv var10 = null;
               boolean var11 = false;

               for (int var13 : var6) {
                  bfxgrfjpqthfzwfmwxj.brtrqdjaojhkiehriqq var14 = (bfxgrfjpqthfzwfmwxj.brtrqdjaojhkiehriqq)this.bbqfvzrjxmavtftjbqv.get(var13);
                  switch (var14.kind) {
                     case CHEST:
                        var21++;
                        break;
                     case BARREL:
                        var23++;
                        break;
                     case SHULKER:
                        var25++;
                  }

                  bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv var15 = new bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv(
                     var14.x, var14.y, var14.z, var14.x + 1, var14.y + 1, var14.z + 1
                  );
                  var10 = var10 == null ? var15 : bkctflqpmnptkckehdv(var10, var15);

                  for (bfxgrfjpqthfzwfmwxj.bsxubcxqdnuuobulofm var17 : this.biafonnhfzqwzgegwfw) {
                     if (Math.abs((long)var17.x - var14.x) <= 12L && Math.abs((long)var17.y - var14.y) <= 10L && Math.abs((long)var17.z - var14.z) <= 12L) {
                        var11 = true;
                     }
                  }
               }

               if (!var11 && (var25 > 0 || var6.size() >= bjkugvqkowgapuwzyfr[bwsrtfwoupxrakocijp(var1)])) {
                  var3.add(
                     new bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw(
                        bfxgrfjpqthfzwfmwxj.bvvjsfohvxmiundfxqx.STASH, var10, -1, 0, var21, var23, var25, 24 + Math.min(24, var6.size() * 3 + var25 * 6)
                     )
                  );
               }
            }
         }
      }

      int var18 = 0;
      int var19 = 0;
      int var20 = 0;

      for (bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw var24 : var3) {
         switch (var24.kind) {
            case SHAFT:
               var18 = Math.max(var18, var24.points);
               break;
            case TUNNEL:
               var19 = Math.max(var19, var24.points);
               break;
            case STASH:
               var20 = Math.max(var20, var24.points);
         }
      }

      return new bfxgrfjpqthfzwfmwxj.bgwhwihbukxgcmfkmlw(List.copyOf(var3), Math.min(80, var18 + var19 + var20));
   }

   private static int bwsrtfwoupxrakocijp(int var0) {
      return Math.max(1, Math.min(5, var0)) - 1;
   }

   private static boolean bkctflqpmnptkckehdv(bfxgrfjpqthfzwfmwxj.brtrqdjaojhkiehriqq var0, bfxgrfjpqthfzwfmwxj.brtrqdjaojhkiehriqq var1) {
      long var2 = (long)var0.x - var1.x;
      long var4 = (long)var0.z - var1.z;
      return Math.abs(var2) <= 6L && Math.abs(var4) <= 6L && Math.abs((long)var0.y - var1.y) <= 3L && var2 * var2 + var4 * var4 <= 36L;
   }

   private static boolean bkctflqpmnptkckehdv(bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv var0, bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv var1, int var2) {
      if (var2 == 0) {
         return var0.minY() == var1.minY()
            && var0.maxY() == var1.maxY()
            && var0.minZ() == var1.minZ()
            && var0.maxZ() == var1.maxZ()
            && var0.minX() <= var1.maxX()
            && var1.minX() <= var0.maxX();
      } else {
         return var2 == 1
            ? var0.minX() == var1.minX()
               && var0.maxX() == var1.maxX()
               && var0.minZ() == var1.minZ()
               && var0.maxZ() == var1.maxZ()
               && var0.minY() <= var1.maxY()
               && var1.minY() <= var0.maxY()
            : var0.minX() == var1.minX()
               && var0.maxX() == var1.maxX()
               && var0.minY() == var1.minY()
               && var0.maxY() == var1.maxY()
               && var0.minZ() <= var1.maxZ()
               && var1.minZ() <= var0.maxZ();
      }
   }

   public static bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv var0, bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv var1
   ) {
      return new bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv(
         Math.min(var0.minX(), var1.minX()),
         Math.min(var0.minY(), var1.minY()),
         Math.min(var0.minZ(), var1.minZ()),
         Math.max(var0.maxX(), var1.maxX()),
         Math.max(var0.maxY(), var1.maxY()),
         Math.max(var0.maxZ(), var1.maxZ())
      );
   }

   public static enum benumylyzzmtucdkghr {
      CHEST,
      BARREL,
      SHULKER;
   }

   public record bfxqezogxjgsojjjzvw(
      bfxgrfjpqthfzwfmwxj.bvvjsfohvxmiundfxqx kind,
      bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv bounds,
      int axis,
      int length,
      int chests,
      int barrels,
      int shulkers,
      int points
   ) {
   }

   public record bgwhwihbukxgcmfkmlw(List<bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw> features, int points) {
   }

   public static enum bkctflqpmnptkckehdv {
      AIR,
      NATURAL,
      OTHER,
      UNKNOWN;
   }

   public interface bqvfnbleutdmpguxhqn {
      bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv bqvdvpmbaqjnapcphxm(int var1, int var2, int var3);
   }

   private record brtrqdjaojhkiehriqq(int x, int y, int z, bfxgrfjpqthfzwfmwxj.benumylyzzmtucdkghr kind) {
   }

   private record bsxubcxqdnuuobulofm(int x, int y, int z) {
   }

   public static enum bvvjsfohvxmiundfxqx {
      SHAFT,
      TUNNEL,
      STASH;
   }
}
