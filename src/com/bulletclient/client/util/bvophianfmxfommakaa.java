package com.bulletclient.client.util;

public final class bvophianfmxfommakaa {
   private bvophianfmxfommakaa() {
   }

   public static double bfxqezogxjgsojjjzvw(double var0, double var2, double var4, double var6, double var8, double var10, double var12) {
      if (Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Double.isFinite(var6)
         && Double.isFinite(var8)
         && Double.isFinite(var10)
         && Double.isFinite(var12)
         && !(var0 < 0.0)
         && !(var2 < 0.0)
         && !(var4 <= 0.0)
         && !(var6 < 0.0)
         && !(var8 < 0.0)
         && !(var10 < 0.0)
         && !(var12 < 0.0)
         && !(var0 < var6)
         && !(var2 > var8)
         && !(var2 * 1.15 + var12 >= var4)) {
         double var14 = var0 - var10 * var2;
         return Double.isFinite(var14) && var14 > 0.0 ? var14 : Double.NaN;
      } else {
         return Double.NaN;
      }
   }

   public static bvophianfmxfommakaa.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bvophianfmxfommakaa.benumylyzzmtucdkghr var0, bvophianfmxfommakaa.benumylyzzmtucdkghr var1
   ) {
      if (var1 != null && var1.valid()) {
         return var0 != null && var0.valid() && !(var1.score > var0.score) ? var0 : var1;
      } else {
         return var0;
      }
   }

   public static boolean bkctflqpmnptkckehdv(bvophianfmxfommakaa.bkctflqpmnptkckehdv var0, bvophianfmxfommakaa.bkctflqpmnptkckehdv var1) {
      return var0 != null && var1 != null && var0.x == var1.x && var0.z == var1.z && Math.abs((long)var0.y - var1.y) <= 1L;
   }

   public static double bkctflqpmnptkckehdv(double var0, boolean var2, double var3) {
      return Double.isFinite(var0) && !(var0 < 0.0) && Double.isFinite(var3) && !(var3 <= 0.0)
         ? var0 - (var2 ? 2 : 0) - (var3 <= 10.0 ? 2 : 0)
         : Double.POSITIVE_INFINITY;
   }

   public static boolean bkctflqpmnptkckehdv(
      bvophianfmxfommakaa.bfxqezogxjgsojjjzvw var0,
      bvophianfmxfommakaa.bfxqezogxjgsojjjzvw var1,
      bvophianfmxfommakaa.bkctflqpmnptkckehdv var2,
      bvophianfmxfommakaa.bkctflqpmnptkckehdv var3,
      boolean var4,
      boolean var5,
      boolean var6
   ) {
      return var0 != null && var0.same(var1) && var2 != null && var2.equals(var3) && var4 && var5 && var6;
   }

   public record benumylyzzmtucdkghr(
      Object target,
      bvophianfmxfommakaa.bkctflqpmnptkckehdv feet,
      bvophianfmxfommakaa.bkctflqpmnptkckehdv block,
      Object state,
      double enemyDamage,
      double selfDamage,
      double score
   ) {
      public boolean valid() {
         return this.target != null
            && this.feet != null
            && this.block != null
            && this.state != null
            && Double.isFinite(this.enemyDamage)
            && this.enemyDamage >= 0.0
            && Double.isFinite(this.selfDamage)
            && this.selfDamage >= 0.0
            && Double.isFinite(this.score)
            && this.score > 0.0;
      }
   }

   public record bfxqezogxjgsojjjzvw(Object player, Object level, Object listener, Object connection, Object gameMode, Object dimension) {
      public boolean valid() {
         return this.player != null
            && this.level != null
            && this.listener != null
            && this.connection != null
            && this.gameMode != null
            && this.dimension != null;
      }

      public boolean same(bvophianfmxfommakaa.bfxqezogxjgsojjjzvw var1) {
         return this.valid()
            && var1 != null
            && var1.valid()
            && this.player == var1.player
            && this.level == var1.level
            && this.listener == var1.listener
            && this.connection == var1.connection
            && this.gameMode == var1.gameMode
            && this.dimension == var1.dimension;
      }
   }

   public record bkctflqpmnptkckehdv(int x, int y, int z) {
   }
}
