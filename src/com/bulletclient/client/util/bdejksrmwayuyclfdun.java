package com.bulletclient.client.util;

public final class bdejksrmwayuyclfdun {
   private bdejksrmwayuyclfdun() {
   }

   public static int bgwhohbsujpuiemlvcw(double var0) {
      return (int)Math.floor(var0 / 16.0);
   }

   public static boolean bfxqezogxjgsojjjzvw(bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv var0) {
      return var0 != null && Double.isFinite(var0.x()) && Double.isFinite(var0.y()) && Double.isFinite(var0.z());
   }

   public static bdejksrmwayuyclfdun.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv var0, bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv var1, bdejksrmwayuyclfdun.bkctflqpmnptkckehdv var2
   ) {
      if (bfxqezogxjgsojjjzvw(var0) && bfxqezogxjgsojjjzvw(var1) && var2 != null) {
         int var3 = bgwhohbsujpuiemlvcw(var0.x());
         int var4 = bgwhohbsujpuiemlvcw(var0.z());
         if (!var2.contains(var3, var4)) {
            return new bdejksrmwayuyclfdun.benumylyzzmtucdkghr(var0, true);
         } else {
            double var5 = var1.x() - var0.x();
            double var7 = var1.z() - var0.z();
            if (Double.isFinite(var5) && Double.isFinite(var7)) {
               int var9 = var5 > 0.0 ? 1 : (var5 < 0.0 ? -1 : 0);
               int var10 = var7 > 0.0 ? 1 : (var7 < 0.0 ? -1 : 0);
               double var11 = var9 == 0 ? Double.POSITIVE_INFINITY : 16.0 / Math.abs(var5);
               double var13 = var10 == 0 ? Double.POSITIVE_INFINITY : 16.0 / Math.abs(var7);
               double var15 = var9 == 0 ? Double.POSITIVE_INFINITY : ((var3 + (var9 > 0 ? 1.0 : 0.0)) * 16.0 - var0.x()) / var5;
               double var17 = var10 == 0 ? Double.POSITIVE_INFINITY : ((var4 + (var10 > 0 ? 1.0 : 0.0)) * 16.0 - var0.z()) / var7;

               for (int var19 = 0; var19 < 128; var19++) {
                  double var20 = Math.min(var15, var17);
                  if (var20 > 1.0) {
                     return new bdejksrmwayuyclfdun.benumylyzzmtucdkghr(var1, false);
                  }

                  boolean var22 = var15 <= var17;
                  boolean var23 = var17 <= var15;
                  if (var22) {
                     var3 += var9;
                     var15 += var11;
                  }

                  if (var23) {
                     var4 += var10;
                     var17 += var13;
                  }

                  if (!var2.contains(var3, var4)) {
                     double var24 = 1.0E-5 / Math.max(1.0, Math.max(Math.abs(var5), Math.abs(var7)));
                     return new bdejksrmwayuyclfdun.benumylyzzmtucdkghr(bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv(var0, var1, Math.max(0.0, var20 - var24)), true);
                  }
               }

               return new bdejksrmwayuyclfdun.benumylyzzmtucdkghr(var0, true);
            } else {
               return new bdejksrmwayuyclfdun.benumylyzzmtucdkghr(var0, true);
            }
         }
      } else {
         return new bdejksrmwayuyclfdun.benumylyzzmtucdkghr(var0, true);
      }
   }

   public record benumylyzzmtucdkghr(bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv position, boolean clipped) {
   }

   @FunctionalInterface
   public interface bkctflqpmnptkckehdv {
      boolean contains(int var1, int var2);
   }
}
