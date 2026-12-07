package com.bulletclient.client.util;

public final class bpgdndbyyponrgxylnc {
   private static final double byijcxsiygjtvsdocmf = 4.0;
   private static final double bjgemeilizemvdrcyul = 1.25;
   private bpgdndbyyponrgxylnc.bkctflqpmnptkckehdv bprjgrbbokpqabasvnv;
   private bpgdndbyyponrgxylnc.bkctflqpmnptkckehdv bhlgakjrysyoewhhojh;

   public void bkctflqpmnptkckehdv(bpgdndbyyponrgxylnc.bkctflqpmnptkckehdv var1) {
      if (!benumylyzzmtucdkghr(var1)) {
         this.bobwzwehhhdsnmvhjhg();
      } else if (this.bhlgakjrysyoewhhojh != null
         && bkctflqpmnptkckehdv(this.bhlgakjrysyoewhhojh, var1)
         && var1.tick >= this.bhlgakjrysyoewhhojh.tick
         && var1.tick - this.bhlgakjrysyoewhhojh.tick <= 1L
         && !benumylyzzmtucdkghr(this.bhlgakjrysyoewhhojh, var1)) {
         if (var1.tick != this.bhlgakjrysyoewhhojh.tick) {
            this.bprjgrbbokpqabasvnv = this.bhlgakjrysyoewhhojh;
         }

         this.bhlgakjrysyoewhhojh = var1;
         if (this.bprjgrbbokpqabasvnv != null && benumylyzzmtucdkghr(this.bprjgrbbokpqabasvnv, this.bhlgakjrysyoewhhojh)) {
            this.bprjgrbbokpqabasvnv = null;
         }
      } else {
         this.bprjgrbbokpqabasvnv = null;
         this.bhlgakjrysyoewhhojh = var1;
      }
   }

   public int bcqywuzmenyznjjxyiu() {
      if (this.bprjgrbbokpqabasvnv == null || this.bhlgakjrysyoewhhojh.onGround) {
         return Integer.MAX_VALUE;
      } else if (this.bhlgakjrysyoewhhojh.verticalVelocity <= 0.0) {
         return 1;
      } else {
         double var1 = this.bprjgrbbokpqabasvnv.verticalVelocity - this.bhlgakjrysyoewhhojh.verticalVelocity;
         if (!(var1 > 0.0)) {
            return Integer.MAX_VALUE;
         } else {
            double var3 = Math.ceil(this.bhlgakjrysyoewhhojh.verticalVelocity / var1) + 1.0;
            return Double.isFinite(var3) && var3 < 2.147483647E9 ? (int)var3 : Integer.MAX_VALUE;
         }
      }
   }

   public boolean bkctflqpmnptkckehdv(int var1, double var2, boolean var4) {
      if (this.bprjgrbbokpqabasvnv == null || var1 < 0 || !Double.isFinite(var2) || var2 < 0.0) {
         return false;
      } else {
         return this.bgwhwihbukxgcmfkmlw(0, var2, 0.0) && this.bgwhwihbukxgcmfkmlw(var1, var2, 0.0)
            ? !var4 || this.bgwhwihbukxgcmfkmlw(var1, var2, 1.25)
            : false;
      }
   }

   public boolean bsxubcxqdnuuobulofm(int var1, double var2, double var4) {
      if (this.bprjgrbbokpqabasvnv != null && var1 >= 0 && var1 <= 40 && Double.isFinite(var2) && !(var2 < 0.0) && Double.isFinite(var4)) {
         double var6 = var4 - (this.bhlgakjrysyoewhhojh.playerY - this.bprjgrbbokpqabasvnv.playerY) * var1;
         return this.bgwhwihbukxgcmfkmlw(0, var2, 0.0) && this.bgwhwihbukxgcmfkmlw(var1, var2, var6);
      } else {
         return false;
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bprjgrbbokpqabasvnv = null;
      this.bhlgakjrysyoewhhojh = null;
   }

   private boolean bgwhwihbukxgcmfkmlw(int var1, double var2, double var4) {
      double var6 = this.bhlgakjrysyoewhhojh.targetX - this.bprjgrbbokpqabasvnv.targetX - (this.bhlgakjrysyoewhhojh.playerX - this.bprjgrbbokpqabasvnv.playerX);
      double var8 = this.bhlgakjrysyoewhhojh.targetY - this.bprjgrbbokpqabasvnv.targetY - (this.bhlgakjrysyoewhhojh.playerY - this.bprjgrbbokpqabasvnv.playerY);
      double var10 = this.bhlgakjrysyoewhhojh.targetZ
         - this.bprjgrbbokpqabasvnv.targetZ
         - (this.bhlgakjrysyoewhhojh.playerZ - this.bprjgrbbokpqabasvnv.playerZ);
      double var12 = this.bhlgakjrysyoewhhojh.targetX - this.bhlgakjrysyoewhhojh.playerX + var6 * var1;
      double var14 = this.bhlgakjrysyoewhhojh.targetZ - this.bhlgakjrysyoewhhojh.playerZ + var10 * var1;
      double var16 = this.bhlgakjrysyoewhhojh.targetMinY - this.bhlgakjrysyoewhhojh.playerY - this.bhlgakjrysyoewhhojh.eyeHeight + var8 * var1 - var4;
      double var18 = this.bhlgakjrysyoewhhojh.targetMaxY - this.bhlgakjrysyoewhhojh.playerY - this.bhlgakjrysyoewhhojh.eyeHeight + var8 * var1 - var4;
      if (!bkctflqpmnptkckehdv(var12, var14, var16, var18)) {
         return false;
      } else {
         double var20 = Math.max(0.0, Math.abs(var12) - this.bhlgakjrysyoewhhojh.halfWidthX);
         double var22 = Math.max(0.0, Math.abs(var14) - this.bhlgakjrysyoewhhojh.halfWidthZ);
         double var24 = Math.max(0.0, Math.max(var16, -var18));
         return Math.hypot(Math.hypot(var20, var22), var24) <= var2;
      }
   }

   private static boolean bkctflqpmnptkckehdv(bpgdndbyyponrgxylnc.bkctflqpmnptkckehdv var0, bpgdndbyyponrgxylnc.bkctflqpmnptkckehdv var1) {
      return var0.player == var1.player && var0.world == var1.world && var0.target == var1.target;
   }

   private static boolean benumylyzzmtucdkghr(bpgdndbyyponrgxylnc.bkctflqpmnptkckehdv var0, bpgdndbyyponrgxylnc.bkctflqpmnptkckehdv var1) {
      return bobwzwehhhdsnmvhjhg(var0.playerX - var1.playerX, var0.playerY - var1.playerY, var0.playerZ - var1.playerZ) > 4.0
         || bobwzwehhhdsnmvhjhg(var0.targetX - var1.targetX, var0.targetY - var1.targetY, var0.targetZ - var1.targetZ) > 4.0;
   }

   private static double bobwzwehhhdsnmvhjhg(double var0, double var2, double var4) {
      return Math.hypot(Math.hypot(var0, var4), var2);
   }

   private static boolean benumylyzzmtucdkghr(bpgdndbyyponrgxylnc.bkctflqpmnptkckehdv var0) {
      return var0 != null
         && var0.player != null
         && var0.world != null
         && var0.target != null
         && var0.tick >= 0L
         && bkctflqpmnptkckehdv(
            var0.playerX,
            var0.playerY,
            var0.playerZ,
            var0.targetX,
            var0.targetY,
            var0.targetZ,
            var0.targetMinY,
            var0.targetMaxY,
            var0.halfWidthX,
            var0.halfWidthZ,
            var0.eyeHeight,
            var0.verticalVelocity
         )
         && var0.targetMinY < var0.targetMaxY
         && var0.halfWidthX > 0.0
         && var0.halfWidthZ > 0.0
         && var0.eyeHeight >= 0.0;
   }

   private static boolean bkctflqpmnptkckehdv(double... var0) {
      for (double var4 : var0) {
         if (!Double.isFinite(var4)) {
            return false;
         }
      }

      return true;
   }

   public record bkctflqpmnptkckehdv(
      Object player,
      Object world,
      Object target,
      long tick,
      double playerX,
      double playerY,
      double playerZ,
      double targetX,
      double targetY,
      double targetZ,
      double targetMinY,
      double targetMaxY,
      double halfWidthX,
      double halfWidthZ,
      double eyeHeight,
      double verticalVelocity,
      boolean onGround
   ) {
   }
}
