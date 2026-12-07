package com.bulletclient.client.util;

import java.nio.ByteBuffer;

public final class bjvqnojiszkxaonlyjy {
   public static final int bmmtbsjlbeiqfskchmb = 96;
   public static final int blhunubsdrpylxzqrkq = 1536;
   public static final int bsexnaowuniesicbbqf = 864;
   private static final float[] budgcpuukgvlvmoczxe = bwwbwmiqtscutigfxac();

   private bjvqnojiszkxaonlyjy() {
   }

   public static bjvqnojiszkxaonlyjy.bkctflqpmnptkckehdv bcychykbhkvhpabaqdh(int var0, int var1) {
      double var2 = Math.min(0.5, Math.min(1536.0 / Math.max(1, var0), 864.0 / Math.max(1, var1)));
      return new bjvqnojiszkxaonlyjy.bkctflqpmnptkckehdv(Math.max(1, (int)Math.ceil(var0 * var2)), Math.max(1, (int)Math.ceil(var1 * var2)));
   }

   public static float bnlmrbddosacjjzttoh(int var0) {
      return budgcpuukgvlvmoczxe[var0];
   }

   public static void bkctflqpmnptkckehdv(
      ByteBuffer var0, busbuyzahblgicbusjp.benumylyzzmtucdkghr var1, int var2, int var3, int var4, int var5, float var6, float var7, int var8, boolean var9
   ) {
      busbuyzahblgicbusjp.benumylyzzmtucdkghr var10 = busbuyzahblgicbusjp.bkctflqpmnptkckehdv(var1);
      var0.clear();
      var0.putFloat(var10.lineWidth()).putFloat(var10.outlineAlpha()).putFloat(var10.fillAlpha()).putFloat(var10.glowIntensity());
      var0.putFloat(var10.glowRadius()).putFloat(var10.throughWalls() ? 1.0F : 0.0F).putFloat(var8).putFloat(var9 ? 1.0F : 0.0F);
      var0.putFloat(var2).putFloat(var3).putFloat(var4).putFloat(var5);
      var0.putFloat(var6).putFloat(var7).putFloat(0.0F).putFloat(0.0F);
      var0.putFloat(budgcpuukgvlvmoczxe[0]).putFloat(budgcpuukgvlvmoczxe[1]).putFloat(budgcpuukgvlvmoczxe[2]).putFloat(budgcpuukgvlvmoczxe[3]);
      var0.putFloat(budgcpuukgvlvmoczxe[4]).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
      var0.flip();
   }

   private static float[] bwwbwmiqtscutigfxac() {
      float[] var0 = new float[5];
      double var1 = 0.0;

      for (int var3 = 0; var3 < var0.length; var3++) {
         var0[var3] = (float)Math.exp(-0.5 * Math.pow(var3 * 0.75, 2.0));
         var1 += var0[var3] * (var3 == 0 ? 1 : 2);
      }

      for (int var4 = 0; var4 < var0.length; var4++) {
         var0[var4] /= (float)var1;
      }

      return var0;
   }

   public record bkctflqpmnptkckehdv(int width, int height) {
   }
}
