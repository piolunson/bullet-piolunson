package com.bulletclient.client.util;

public final class bfbtcioyyxfaftizqqf {
   private bfbtcioyyxfaftizqqf() {
   }

   public static float bqvfnbleutdmpguxhqn(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   public static float bkctflqpmnptkckehdv(long var0, float var2) {
      return var0 > 0L && !(var2 <= 0.0F) ? bqvfnbleutdmpguxhqn((float)(System.currentTimeMillis() - var0) / var2) : 1.0F;
   }

   public static float bvophianfmxfommakaa(float var0) {
      return var0 <= 0.0F ? 0.0F : (float)((double)(System.currentTimeMillis() % (long)var0) / var0);
   }

   public static float bxqegnymqbwnrqvpjqo(float var0) {
      return (float)((Math.sin(bvophianfmxfommakaa(var0) * Math.PI * 2.0) + 1.0) * 0.5);
   }

   public static float bsxpjigvdpogcwoeawd(float var0) {
      var0 = bqvfnbleutdmpguxhqn(var0);
      return 1.0F - (1.0F - var0) * (1.0F - var0);
   }

   public static float bsnsgoscledcgljnroo(float var0) {
      var0 = bqvfnbleutdmpguxhqn(var0);
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   public static float boqdqcsleionnxvtguc(float var0) {
      var0 = bqvfnbleutdmpguxhqn(var0);
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1 * var1 * var1;
   }

   public static float bxqaqxbggecehklvviz(float var0) {
      var0 = bqvfnbleutdmpguxhqn(var0);
      return var0 >= 1.0F ? 1.0F : 1.0F - (float)Math.pow(2.0, -10.0 * var0);
   }

   public static float bzymntlblsnqldtneim(float var0) {
      var0 = bqvfnbleutdmpguxhqn(var0);
      return (float)(-(Math.cos(Math.PI * var0) - 1.0) * 0.5);
   }

   public static float bvvjsfohvxmiundfxqx(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * bqvfnbleutdmpguxhqn(var2);
   }

   public static float bqvfnbleutdmpguxhqn(float var0, float var1, float var2, float var3) {
      if (var3 <= 0.0F) {
         return var0;
      } else {
         float var4 = 1.0F - (float)Math.exp(-var2 * var3);
         return var0 + (var1 - var0) * var4;
      }
   }
}
