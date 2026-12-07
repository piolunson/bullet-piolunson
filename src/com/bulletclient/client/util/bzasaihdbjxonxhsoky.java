package com.bulletclient.client.util;

public final class bzasaihdbjxonxhsoky {
   private boolean bbyqkpbgykuxfyclqxa;
   private long time;
   private double yaw;
   private double pitch;

   public void bobwzwehhhdsnmvhjhg() {
      this.bbyqkpbgykuxfyclqxa = false;
   }

   public void btaomodwytqnozbssan(float var1, float var2) {
      if (Float.isFinite(var1) && Float.isFinite(var2)) {
         this.yaw = var1;
         this.pitch = Math.max(-90.0F, Math.min(90.0F, var2));
      }
   }

   public bzasaihdbjxonxhsoky.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(long var1, float var3, float var4, float var5, float var6, double var7) {
      if (Float.isFinite(var3) && Float.isFinite(var4) && Float.isFinite(var5) && Float.isFinite(var6) && Double.isFinite(var7) && !(var7 <= 0.0)) {
         if (!this.bbyqkpbgykuxfyclqxa || var1 < this.time) {
            this.btaomodwytqnozbssan(var3, var4);
            this.time = var1;
            this.bbyqkpbgykuxfyclqxa = true;
         }

         double var9 = Math.min(0.05, Math.max(0.0, (var1 - this.time) / 1.0E9));
         this.time = var1;
         double var11 = var9 * var7;
         this.yaw = this.yaw + bmxhdmsyyewusypwexs(bxqaqxbggecehklvviz(var5 - this.yaw), var11);
         this.pitch = this.pitch + bmxhdmsyyewusypwexs(Math.max(-90.0F, Math.min(90.0F, var6)) - this.pitch, var11);
         return new bzasaihdbjxonxhsoky.bkctflqpmnptkckehdv((float)this.yaw, (float)this.pitch);
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return null;
      }
   }

   public static boolean bqvdvpmbaqjnapcphxm(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2) && var0 > 0.0 && var2 < -0.08 && var0 <= -var2 + 0.2;
   }

   private static double bmxhdmsyyewusypwexs(double var0, double var2) {
      return Math.copySign(Math.min(Math.abs(var0), var2), var0);
   }

   private static double bxqaqxbggecehklvviz(double var0) {
      double var2 = var0 % 360.0;
      return var2 >= 180.0 ? var2 - 360.0 : (var2 < -180.0 ? var2 + 360.0 : var2);
   }

   public record bkctflqpmnptkckehdv(float yaw, float pitch) {
   }
}
