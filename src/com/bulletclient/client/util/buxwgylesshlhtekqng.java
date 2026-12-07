package com.bulletclient.client.util;

public final class buxwgylesshlhtekqng {
   private buxwgylesshlhtekqng() {
   }

   public static buxwgylesshlhtekqng.bkctflqpmnptkckehdv bdluwaykotlusfilabl(float var0) {
      return new buxwgylesshlhtekqng.bkctflqpmnptkckehdv(var0, var0, 0.0);
   }

   public static buxwgylesshlhtekqng.bkctflqpmnptkckehdv bprnrggxkjavxdbroxw(float var0, float var1) {
      if (Float.isFinite(var0) && Float.isFinite(var1)) {
         double var2 = Math.rint(((double)var1 - var0) / 360.0);
         if (var2 == 0.0) {
            return bdluwaykotlusfilabl(var0);
         } else {
            double var4 = var2 * 360.0;
            float var6 = (float)(var0 + var4);
            return Float.isFinite(var6)
                  && !(Math.abs((double)var6 - var1) > 180.001)
                  && !(Math.abs(var6 - var4 - var0) > 0.001)
                  && !(Math.abs(bxqaqxbggecehklvviz(bxqaqxbggecehklvviz(var6) - bxqaqxbggecehklvviz(var0))) > 0.001)
               ? new buxwgylesshlhtekqng.bkctflqpmnptkckehdv(var0, var6, var4)
               : bdluwaykotlusfilabl(var0);
         }
      } else {
         return bdluwaykotlusfilabl(var0);
      }
   }

   private static double bxqaqxbggecehklvviz(double var0) {
      double var2 = var0 % 360.0;
      if (var2 >= 180.0) {
         var2 -= 360.0;
      }

      if (var2 < -180.0) {
         var2 += 360.0;
      }

      return var2;
   }

   public record bkctflqpmnptkckehdv(float physicalYaw, float nativeYaw, double turnOffset) {
      public float restoreCopied(float var1) {
         return var1 == this.nativeYaw ? this.physicalYaw : var1;
      }

      public float restore(float var1) {
         if (var1 != this.nativeYaw && Float.isFinite(var1)) {
            float var2 = (float)(var1 - this.turnOffset);
            return Float.isFinite(var2) ? var2 : this.physicalYaw;
         } else {
            return this.physicalYaw;
         }
      }
   }
}
