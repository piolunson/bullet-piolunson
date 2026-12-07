package com.bulletclient.client.ui.component;

public final class btewvctgzwuxdhjclwb {
   public static final float bhvyhwhirfmdqplijpb = 0.45F;
   public static final float bygfejdchjrqtpjajcu = 0.1F;
   public static final float bsvkihjtfomhykstkuh = -0.62F;
   public static final float bybknmpwzsrddtxpuwv = 0.3F;

   private btewvctgzwuxdhjclwb() {
   }

   public static btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[] benumylyzzmtucdkghr(double var0, double var2, double var4, double var6, double var8) {
      return bkctflqpmnptkckehdv(var0, var2, var4, var6, var8, 0.45F, 0.1F);
   }

   public static btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[] bkctflqpmnptkckehdv(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12
   ) {
      return bkctflqpmnptkckehdv(var0, var2, var4, var6, var8, var6, var10, var12);
   }

   public static btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[] bkctflqpmnptkckehdv(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14
   ) {
      btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[] var16 = new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv[8];

      for (int var17 = 0; var17 < 8; var17++) {
         double var18 = (var17 & 1) == 0 ? -var6 / 2.0 : var6 / 2.0;
         double var20 = (var17 & 2) == 0 ? 0.0 : var8;
         double var22 = (var17 & 4) == 0 ? -var10 / 2.0 : var10 / 2.0;
         var16[var17] = benumylyzzmtucdkghr(var0, var2, var4, var18, var20, var22, var12, var14);
      }

      return var16;
   }

   public static btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv benumylyzzmtucdkghr(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14
   ) {
      double var16 = Math.cos(var12) * var6 + Math.sin(var12) * var10;
      double var18 = -Math.sin(var12) * var6 + Math.cos(var12) * var10;
      return new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var0 - var16 * var4, var2 + (-Math.cos(var14) * var8 + Math.sin(var14) * var18) * var4);
   }

   public static btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var0, btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv var1, double var2
   ) {
      double var4 = Double.isFinite(var2) ? Math.max(0.05, Math.min(0.49, var2)) : 0.25;
      return new btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv(var0.x + (var1.x - var0.x) * var4, var0.y + (var1.y - var0.y) * var4);
   }

   public record bkctflqpmnptkckehdv(double x, double y) {
   }
}
