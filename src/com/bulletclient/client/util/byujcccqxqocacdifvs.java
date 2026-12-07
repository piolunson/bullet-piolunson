package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;

public final class byujcccqxqocacdifvs {
   private byujcccqxqocacdifvs() {
   }

   public static byujcccqxqocacdifvs.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(double var0, double var2, double var4, double var6, int var8, int var9) {
      return var8 >= 1
            && var9 >= 1
            && Double.isFinite(var0)
            && Double.isFinite(var2)
            && Double.isFinite(var4)
            && Double.isFinite(var6)
            && !(var6 <= 1.0E-5)
            && !(var0 < -var6)
            && !(var0 > var6)
            && !(var2 < -var6)
            && !(var2 > var6)
            && !(var4 < -var6)
            && !(var4 > var6)
         ? new byujcccqxqocacdifvs.bkctflqpmnptkckehdv((var0 / var6 + 1.0) * var8 * 0.5, (1.0 - var2 / var6) * var9 * 0.5, var4 / var6)
         : null;
   }

   public static byujcccqxqocacdifvs.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      byujcccqxqocacdifvs.bkctflqpmnptkckehdv var0, int var1, int var2, int var3, int var4, List<byujcccqxqocacdifvs.benumylyzzmtucdkghr> var5, boolean var6
   ) {
      if (var0 != null && var1 >= 1 && var2 >= 1 && var1 <= var3 - 16 && var2 <= var4 - 16) {
         int var7 = (int)Math.round(var0.x);
         int var8 = (int)Math.round(var0.y);
         byujcccqxqocacdifvs.benumylyzzmtucdkghr var9 = new byujcccqxqocacdifvs.benumylyzzmtucdkghr(var3 / 2 - 13, var4 / 2 - 13, 26, 26);

         for (int var10 = 0; var10 < 5; var10++) {
            int var11 = switch (var10) {
               case 1 -> var7 + 16;
               case 2 -> var7 - var1 - 16;
               default -> var7 - var1 / 2;
            };

            int var12 = switch (var10) {
               case 0 -> var8 - var2 - 12;
               case 1, 2 -> var8 - var2 / 2;
               case 3 -> var8 + 16;
               default -> var8 - var2 * 2 - 18;
            };
            byujcccqxqocacdifvs.benumylyzzmtucdkghr var13 = new byujcccqxqocacdifvs.benumylyzzmtucdkghr(
               Math.max(8, Math.min(var3 - var1 - 8, var11)), Math.max(8, Math.min(var4 - var2 - 8, var12)), var1, var2
            );
            if (!var13.intersects(var9, 3)) {
               boolean var14 = false;
               if (var6) {
                  for (byujcccqxqocacdifvs.benumylyzzmtucdkghr var16 : var5) {
                     if (var13.intersects(var16, 5)) {
                        var14 = true;
                        break;
                     }
                  }
               }

               if (!var14) {
                  return var13;
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static List<byujcccqxqocacdifvs.benumylyzzmtucdkghr> bkctflqpmnptkckehdv(
      List<byujcccqxqocacdifvs.bkctflqpmnptkckehdv> var0, int var1, int var2, int var3, int var4
   ) {
      ArrayList var5 = new ArrayList();

      for (byujcccqxqocacdifvs.bkctflqpmnptkckehdv var7 : var0) {
         byujcccqxqocacdifvs.benumylyzzmtucdkghr var8 = bkctflqpmnptkckehdv(var7, var1, var2, var3, var4, var5, true);
         if (var8 != null) {
            var5.add(var8);
         }
      }

      return List.copyOf(var5);
   }

   public static byujcccqxqocacdifvs.benumylyzzmtucdkghr bkctflqpmnptkckehdv(double var0, double var2, double var4, double var6, double var8, int var10) {
      if (Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Double.isFinite(var6)
         && Double.isFinite(var8)
         && !(var4 <= 0.0)
         && !(var6 <= 0.0)
         && !(var8 <= 0.0)) {
         double var11 = Math.floor(var0 * var8) - var10;
         double var13 = Math.floor(var2 * var8) - var10;
         double var15 = Math.ceil((var0 + var4) * var8) + var10;
         double var17 = Math.ceil((var2 + var6) * var8) + var10;
         return !(var11 < -2.1474836E9F)
               && !(var13 < -2.1474836E9F)
               && !(var15 > 2.147483647E9)
               && !(var17 > 2.147483647E9)
               && !(var15 - var11 > 2.147483647E9)
               && !(var17 - var13 > 2.147483647E9)
            ? new byujcccqxqocacdifvs.benumylyzzmtucdkghr((int)var11, (int)var13, (int)(var15 - var11), (int)(var17 - var13))
            : null;
      } else {
         return null;
      }
   }

   public static double benumylyzzmtucdkghr(double var0, int var2, int var3) {
      if (!Double.isFinite(var0)) {
         var0 = 1.0;
      }

      return Math.min(1.3 * Math.max(0.65, Math.min(1.75, var0)), Math.min(var2 / 540.0, var3 / 280.0));
   }

   public static float bkctflqpmnptkckehdv(float var0, double var1, boolean var3) {
      if (!var3) {
         return 1.0F;
      } else {
         if (!Float.isFinite(var0)) {
            var0 = 0.0F;
         }

         double var4 = Double.isFinite(var1) ? Math.max(0.0, Math.min(0.1, var1)) : 0.0;
         return (float)(1.0 - (1.0F - Math.max(0.0F, Math.min(1.0F, var0))) * Math.exp(-var4 * 14.0));
      }
   }

   public record benumylyzzmtucdkghr(int x, int y, int width, int height) {
      public boolean intersects(byujcccqxqocacdifvs.benumylyzzmtucdkghr var1, int var2) {
         return this.x < (long)var1.x + var1.width + var2
            && (long)this.x + this.width + var2 > var1.x
            && this.y < (long)var1.y + var1.height + var2
            && (long)this.y + this.height + var2 > var1.y;
      }
   }

   public record bkctflqpmnptkckehdv(double x, double y, double depth) {
   }
}
