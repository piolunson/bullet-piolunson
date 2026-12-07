package com.bulletclient.client.util;

import net.minecraft.class_3532;

public final class bxlyeezbsydcuukqdck {
   private bxlyeezbsydcuukqdck() {
   }

   public static String[] burjkqbbxldtwgcjfcg() {
      return byjelzpbojcrbjcccwc.burjkqbbxldtwgcjfcg();
   }

   public static String[] bnlyifamaeelcocrmxk() {
      String[] var0 = burjkqbbxldtwgcjfcg();
      String[] var1 = new String[var0.length + 1];
      var1[0] = "Inherit";
      System.arraycopy(var0, 0, var1, 1, var0.length);
      return var1;
   }

   public static byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv benumylyzzmtucdkghr(String var0, double var1, double var3) {
      if (!byjelzpbojcrbjcccwc.bmptaypabtwkqrzonfw(var0)) {
         return byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv(var0, var1, var3, "Smooth", 1.0, 1.0, 1.0, 0.0, false);
      } else {
         float var5 = Double.isFinite(var1) ? (float)Math.clamp(var1, 0.0, 1.0) : 0.0F;
         float var6 = var3 < 0.0 ? -1.0F : 1.0F;
         float var7 = class_3532.method_15374(var5 * (float) Math.PI);
         float var8 = class_3532.method_15374(class_3532.method_15355(var5) * (float) Math.PI);

         return switch (var0) {
            case "Smooth" -> benumylyzzmtucdkghr(var6 * -var8 * 0.05F, var8 * 0.06F, var8 * 0.05F, -var8 * 25.0F, 0.0F, var6 * -var8 * 12.0F);
            case "Slide" -> benumylyzzmtucdkghr(var6 * -var7 * 0.18F, -var7 * 0.08F, var7 * 0.12F, 0.0F, var6 * var7 * 20.0F, var6 * var7 * 30.0F);
            case "Push" -> benumylyzzmtucdkghr(0.0F, -var8 * 0.05F, -var8 * 0.28F, var8 * 22.0F, 0.0F, 0.0F);
            case "Spin" -> benumylyzzmtucdkghr(0.0F, var8 * 0.04F, 0.0F, 0.0F, 0.0F, var6 * var5 * 360.0F);
            case "Stab" -> benumylyzzmtucdkghr(var6 * var8 * 0.06F, -var8 * 0.04F, -var8 * 0.38F, var8 * 8.0F, var6 * var8 * 10.0F, 0.0F);
            case "Exhibition" -> benumylyzzmtucdkghr(var6 * var8 * 0.08F, var8 * 0.1F, -var8 * 0.15F, -var8 * 15.0F, var6 * var8 * 28.0F, var6 * var8 * 18.0F);
            default -> byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv.IDENTITY;
         };
      }
   }

   private static byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv benumylyzzmtucdkghr(float var0, float var1, float var2, float var3, float var4, float var5) {
      return new byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, 1.0);
   }
}
