package com.bulletclient.client.util;

public final class bmjkoqbxfhimbhwmopz {
   public static final String bhekglelmmfyuzmypuf = "textures/reference/bloom.png";
   public static final int bwjaygetqtfhpifhilk = 64;
   public static final float bqivajybjzaoxhazren = 0.25F;
   public static final float bmerflmxxdufxjuriox = 1.2F;
   public static final float bqwqrnmovrbykwrycap = 1.4F;
   private static final int[] bkogjfulnfknntrmiuc = new int[]{0, 1, 5, 4, 2, 3, 7, 6, 0, 1, 3, 2, 4, 5, 7, 6, 0, 4, 6, 2, 1, 5, 7, 3};
   private static final int[] bdfefeunxkcbdbpgpxm = new int[]{0, 1, 1, 5, 5, 4, 4, 0, 2, 3, 3, 7, 7, 6, 6, 2, 0, 2, 1, 3, 4, 6, 5, 7};

   private bmjkoqbxfhimbhwmopz() {
   }

   public static int bgujwyeqjzjtjfzbgyp() {
      return bkogjfulnfknntrmiuc.length;
   }

   public static int bnsaugkhivhhxbijpzr() {
      return bdfefeunxkcbdbpgpxm.length;
   }

   public static int bwhwfvluddzfkwwokop(int var0) {
      return bkogjfulnfknntrmiuc[var0];
   }

   public static int bztrzobnygajsvwdxbf(int var0) {
      return bdfefeunxkcbdbpgpxm[var0];
   }

   public static int bbjgobfpasslrdnzxnz(int var0, int var1) {
      return (var0 & 2) == 0 ? var1 : var1 & 16777215;
   }

   public static int bhlyshbexvcyigjdcjy(int var0) {
      return bzkstwxwvmfnbzwwxya(var0, 0.1F);
   }

   public static int bdgfbgsckizzhdrrhrw(int var0) {
      return bzkstwxwvmfnbzwwxya(var0, 0.5F);
   }

   private static int bzkstwxwvmfnbzwwxya(int var0, float var1) {
      return (int)((var0 >>> 24) * var1) << 24 | var0 & 16777215;
   }
}
