package com.bulletclient.client.util;

import java.util.Objects;

public final class bjqyaidicnmfcmgbrib {
   private static final int[] bfxovqdwulzufwqriam = new int[]{24, 16, 10, 6, 3};
   private static final int[] bfpvpyqbxtrzgdvsemc = new int[]{12, 8, 4, 2, 1};
   private static final int[] bgkgytnudyokmxdikfx = new int[]{12, 8, 4, 2, 1};
   private final int[] bsvhtqjicxfrlzouiws = new int[bjqyaidicnmfcmgbrib.benumylyzzmtucdkghr.values().length];
   private final bjqyaidicnmfcmgbrib.bfxqezogxjgsojjjzvw bbyzzeporgbaskhcymu = new bjqyaidicnmfcmgbrib.bfxqezogxjgsojjjzvw();
   private final bjqyaidicnmfcmgbrib.bfxqezogxjgsojjjzvw bbykresvcpihdjyxpxq = new bjqyaidicnmfcmgbrib.bfxqezogxjgsojjjzvw();

   public void bkctflqpmnptkckehdv(bjqyaidicnmfcmgbrib.benumylyzzmtucdkghr var1, int var2, int var3, int var4) {
      Objects.requireNonNull(var1, "kind");
      if (var2 != Integer.MAX_VALUE && var3 != Integer.MAX_VALUE && var4 != Integer.MAX_VALUE) {
         int var5 = var1.ordinal();
         if (this.bsvhtqjicxfrlzouiws[var5] < Integer.MAX_VALUE) {
            this.bsvhtqjicxfrlzouiws[var5]++;
         }

         switch (var1) {
            case AMETHYST:
            case BUDDING_AMETHYST:
               this.bbyzzeporgbaskhcymu.bdweqfedteebsuatzjt(var2, var3, var4);
            case CALCITE:
            case SMOOTH_BASALT:
            default:
               break;
            case PLAYER_STRONG:
            case PLAYER_WEAK:
               this.bbykresvcpihdjyxpxq.bdweqfedteebsuatzjt(var2, var3, var4);
         }
      } else {
         throw new IllegalArgumentException("Block coordinates must admit an exclusive upper bound");
      }
   }

   public bjqyaidicnmfcmgbrib.bvvjsfohvxmiundfxqx bvvjsfohvxmiundfxqx(int var1, boolean var2, boolean var3) {
      int var4 = Math.max(1, Math.min(5, var1)) - 1;
      long var5 = (long)this.bkctflqpmnptkckehdv(bjqyaidicnmfcmgbrib.benumylyzzmtucdkghr.AMETHYST)
         + this.bkctflqpmnptkckehdv(bjqyaidicnmfcmgbrib.benumylyzzmtucdkghr.BUDDING_AMETHYST);
      int var7 = Math.min(bfxovqdwulzufwqriam[var4] / 4, this.bkctflqpmnptkckehdv(bjqyaidicnmfcmgbrib.benumylyzzmtucdkghr.SMOOTH_BASALT) / 4);
      boolean var8 = var2
         && this.bkctflqpmnptkckehdv(bjqyaidicnmfcmgbrib.benumylyzzmtucdkghr.BUDDING_AMETHYST) > 0
         && var5 >= bfxovqdwulzufwqriam[var4] - var7
         && this.bkctflqpmnptkckehdv(bjqyaidicnmfcmgbrib.benumylyzzmtucdkghr.CALCITE) >= bfpvpyqbxtrzgdvsemc[var4];
      long var9 = this.bkctflqpmnptkckehdv(bjqyaidicnmfcmgbrib.benumylyzzmtucdkghr.PLAYER_STRONG) * 4L
         + this.bkctflqpmnptkckehdv(bjqyaidicnmfcmgbrib.benumylyzzmtucdkghr.PLAYER_WEAK);
      boolean var11 = var3 && this.bkctflqpmnptkckehdv(bjqyaidicnmfcmgbrib.benumylyzzmtucdkghr.PLAYER_STRONG) > 0 && var9 >= bgkgytnudyokmxdikfx[var4];
      return new bjqyaidicnmfcmgbrib.bvvjsfohvxmiundfxqx(
         var8 ? this.bbyzzeporgbaskhcymu.bjuwitbspskhdhasozo() : null, var11 ? this.bbykresvcpihdjyxpxq.bjuwitbspskhdhasozo() : null
      );
   }

   public int bdkcyvtfndylczspiqg() {
      return (int)Math.min(
         80L,
         this.bkctflqpmnptkckehdv(bjqyaidicnmfcmgbrib.benumylyzzmtucdkghr.PLAYER_STRONG) * 4L
            + this.bkctflqpmnptkckehdv(bjqyaidicnmfcmgbrib.benumylyzzmtucdkghr.PLAYER_WEAK)
      );
   }

   public static boolean bvgzgwrclrwtmyyzdmz(int var0, int var1, int var2, int var3, int var4) {
      int var5 = Math.max(1, Math.min(32, var4));
      long var6 = (long)var0 - var2;
      long var8 = (long)var1 - var3;
      return var6 >= -var5 && var6 <= var5 && var8 >= -var5 && var8 <= var5 ? var6 * var6 + var8 * var8 <= (long)var5 * var5 : false;
   }

   private int bkctflqpmnptkckehdv(bjqyaidicnmfcmgbrib.benumylyzzmtucdkghr var1) {
      return this.bsvhtqjicxfrlzouiws[var1.ordinal()];
   }

   public static enum benumylyzzmtucdkghr {
      AMETHYST,
      BUDDING_AMETHYST,
      CALCITE,
      SMOOTH_BASALT,
      PLAYER_STRONG,
      PLAYER_WEAK;
   }

   private static final class bfxqezogxjgsojjjzvw {
      private int minX = Integer.MAX_VALUE;
      private int minY = Integer.MAX_VALUE;
      private int minZ = Integer.MAX_VALUE;
      private int maxX = Integer.MIN_VALUE;
      private int maxY = Integer.MIN_VALUE;
      private int maxZ = Integer.MIN_VALUE;

      private void bdweqfedteebsuatzjt(int var1, int var2, int var3) {
         this.minX = Math.min(this.minX, var1);
         this.minY = Math.min(this.minY, var2);
         this.minZ = Math.min(this.minZ, var3);
         this.maxX = Math.max(this.maxX, var1 + 1);
         this.maxY = Math.max(this.maxY, var2 + 1);
         this.maxZ = Math.max(this.maxZ, var3 + 1);
      }

      private bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv bjuwitbspskhdhasozo() {
         return new bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
      }
   }

   public record bkctflqpmnptkckehdv(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
   }

   public record bvvjsfohvxmiundfxqx(bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv geode, bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv structures) {
   }
}
