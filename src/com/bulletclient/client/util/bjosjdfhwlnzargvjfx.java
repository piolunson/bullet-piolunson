package com.bulletclient.client.util;

public final class bjosjdfhwlnzargvjfx {
   private volatile bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv bjwpbaqzcvyflxomaja;

   public synchronized void bupjcdexpmkvgzzrtxp() {
      this.bjwpbaqzcvyflxomaja = null;
   }

   public synchronized void bkctflqpmnptkckehdv(
      Object var1, Object var2, Object var3, boolean var4, double var5, double var7, double var9, boolean var11, float var12, float var13, double var14
   ) {
      if (var1 != null && var2 != null && var3 != null) {
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var16 = this.bjwpbaqzcvyflxomaja;
         if (var16 == null || !var16.matches(var1, var2, var3)) {
            var16 = new bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv(var1, var2, var3, Double.NaN, Double.NaN, Double.NaN, Float.NaN, Float.NaN, var14);
         }

         this.bjwpbaqzcvyflxomaja = new bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv(
            var1,
            var2,
            var3,
            var4 ? var5 : var16.x(),
            var4 ? var7 : var16.y(),
            var4 ? var9 : var16.z(),
            var11 ? var12 : var16.yaw(),
            var11 ? var13 : var16.pitch(),
            var14
         );
      }
   }

   public synchronized void benumylyzzmtucdkghr(Object var1, Object var2, Object var3, float var4, float var5) {
      if (var1 != null && var2 != null && var3 != null) {
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var6 = this.bjwpbaqzcvyflxomaja;
         if (var6 != null && !var6.matches(var1, var2, var3)) {
            var6 = null;
         }

         this.bjwpbaqzcvyflxomaja = new bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv(
            var1,
            var2,
            var3,
            var6 == null ? Double.NaN : var6.x(),
            var6 == null ? Double.NaN : var6.y(),
            var6 == null ? Double.NaN : var6.z(),
            bebkbgiicfwcoxzhjvh(var4),
            Math.max(-90.0F, Math.min(90.0F, bebkbgiicfwcoxzhjvh(var5))),
            var6 == null ? Double.NaN : var6.eyeHeight()
         );
      }
   }

   public boolean bfxqezogxjgsojjjzvw(Object var1, Object var2, Object var3, float var4, float var5) {
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var6 = this.bjwpbaqzcvyflxomaja;
      return var6 != null
         && var6.matches(var1, var2, var3)
         && Float.isFinite(var6.yaw())
         && Float.isFinite(var6.pitch())
         && Float.isFinite(var4)
         && Float.isFinite(var5)
         && bebkbgiicfwcoxzhjvh(var6.yaw()) == bebkbgiicfwcoxzhjvh(var4)
         && bebkbgiicfwcoxzhjvh(var6.pitch()) == bebkbgiicfwcoxzhjvh(var5);
   }

   public boolean benumylyzzmtucdkghr(Object var1, Object var2, Object var3, boolean var4, float var5, float var6) {
      return !var4 && Float.isFinite(var5) && Float.isFinite(var6) && !this.bfxqezogxjgsojjjzvw(var1, var2, var3, var5, var6);
   }

   private static float bebkbgiicfwcoxzhjvh(float var0) {
      float var1 = var0 % 360.0F;
      if (var1 >= 180.0F) {
         var1 -= 360.0F;
      }

      if (var1 < -180.0F) {
         var1 += 360.0F;
      }

      return var1;
   }

   public bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv bduerghvnfxovuowvek(Object var1, Object var2, Object var3) {
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var4 = this.bjwpbaqzcvyflxomaja;
      return var4 != null && var4.matches(var1, var2, var3) && var4.complete() ? var4 : null;
   }

   public record bkctflqpmnptkckehdv(Object connection, Object player, Object level, double x, double y, double z, float yaw, float pitch, double eyeHeight) {
      private boolean matches(Object var1, Object var2, Object var3) {
         return this.connection == var1 && this.player == var2 && this.level == var3;
      }

      private boolean complete() {
         return Double.isFinite(this.x)
            && Double.isFinite(this.y)
            && Double.isFinite(this.z)
            && Float.isFinite(this.yaw)
            && Float.isFinite(this.pitch)
            && Double.isFinite(this.eyeHeight);
      }
   }
}
