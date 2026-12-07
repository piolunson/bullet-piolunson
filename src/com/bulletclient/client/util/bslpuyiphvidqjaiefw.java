package com.bulletclient.client.util;

public final class bslpuyiphvidqjaiefw {
   private bslpuyiphvidqjaiefw() {
   }

   public static bslpuyiphvidqjaiefw.bkctflqpmnptkckehdv bvophianfmxfommakaa(int var0, int var1, int var2) {
      if (var0 >= 480 && var1 >= 360 && (var2 == 0 || var2 == 27 || var2 == 54)) {
         int var3 = var2 == 0 ? 65 : 44 + var2 / 9 * 18;
         int var4 = (int)Math.min(270.0, var0 * 0.27);
         int var5 = (int)Math.min(210.0, var1 * 0.38);
         float var6 = (float)Math.min(1.2, Math.min((var4 - 4.0) / 196.0, (var5 - 4.0) / (var3 + 16)));
         int var7 = (int)Math.ceil(8.0F * var6);
         int var8 = (int)Math.ceil(180.0F * var6);
         int var9 = (int)Math.ceil(var3 * var6);
         int var10 = var8 + var7 * 2;
         int var11 = var9 + var7 * 2;
         byujcccqxqocacdifvs.benumylyzzmtucdkghr var12 = new byujcccqxqocacdifvs.benumylyzzmtucdkghr(
            var0 - var10 - 12, Math.max(8, var1 - var11 - 86), var10, var11
         );
         byujcccqxqocacdifvs.benumylyzzmtucdkghr var13 = new byujcccqxqocacdifvs.benumylyzzmtucdkghr(var12.x() + var7, var12.y() + var7, var8, var9);
         return new bslpuyiphvidqjaiefw.bkctflqpmnptkckehdv(var13, var12, var6, var3);
      } else {
         return null;
      }
   }

   public record bkctflqpmnptkckehdv(
      byujcccqxqocacdifvs.benumylyzzmtucdkghr body, byujcccqxqocacdifvs.benumylyzzmtucdkghr envelope, float scale, int logicalHeight
   ) {
   }
}
