package com.bulletclient.client.util;

public final class bqdnwialmgazjchfykn {
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private int bjhsmpjnxqxkqrqvgaa = Integer.MIN_VALUE;

   public static boolean benumylyzzmtucdkghr(
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var0, Object var1, Object var2, Object var3, double var4, double var6, double var8, double var10
   ) {
      return bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var6, var8, var10)
         && Double.isFinite(var10)
         && Math.abs(var0.eyeHeight() - var10) <= 1.0E-4;
   }

   public static bqdnwialmgazjchfykn.bkctflqpmnptkckehdv bdmvtagzavpyabgrtov(double var0, double var2, double var4) {
      return new bqdnwialmgazjchfykn.bkctflqpmnptkckehdv((int)Math.floor(var0), (int)Math.floor(var2 - 0.5), (int)Math.floor(var4));
   }

   public static bqdnwialmgazjchfykn.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      double var0, double var2, double var4, int var6, int var7, int var8, int var9, int var10, int var11
   ) {
      double var12 = var6 + 0.5 + var9 * 0.5;
      double var14 = var7 + 0.5 + var10 * 0.5;
      double var16 = var8 + 0.5 + var11 * 0.5;
      if (var9 > 0) {
         var0 = Math.max(var0, var12 + 0.18);
      }

      if (var9 < 0) {
         var0 = Math.min(var0, var12 - 0.18);
      }

      if (var10 > 0) {
         var2 = Math.max(var2, var14 + 0.18);
      }

      if (var10 < 0) {
         var2 = Math.min(var2, var14 - 0.18);
      }

      if (var11 > 0) {
         var4 = Math.max(var4, var16 + 0.18);
      }

      if (var11 < 0) {
         var4 = Math.min(var4, var16 - 0.18);
      }

      double var18 = var12 - var0;
      double var20 = var14 - var2;
      double var22 = var16 - var4;
      return new bqdnwialmgazjchfykn.benumylyzzmtucdkghr(
         Math.toDegrees(Math.atan2(var22, var18)) - 90.0, -Math.toDegrees(Math.atan2(var20, Math.hypot(var18, var22)))
      );
   }

   public static boolean bkctflqpmnptkckehdv(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      int var16,
      int var17,
      int var18,
      int var19,
      int var20,
      int var21,
      double var22
   ) {
      if (Double.isFinite(var0 + var2 + var4 + var6 + var8 + var10 + var12 + var14 + var22)
         && !(var22 <= 0.0)
         && Math.abs(var19) + Math.abs(var20) + Math.abs(var21) == 1) {
         double var24 = Math.toRadians(var6);
         double var26 = Math.toRadians(var8);
         double var28 = -Math.sin(var24) * Math.cos(var26);
         double var30 = -Math.sin(var26);
         double var32 = Math.cos(var24) * Math.cos(var26);
         double var34 = var10 - var0;
         double var36 = var12 - var2;
         double var38 = var14 - var4;
         double var40 = var34 * var28 + var36 * var30 + var38 * var32;
         double var42 = var34 - var40 * var28;
         double var44 = var36 - var40 * var30;
         double var46 = var38 - var40 * var32;
         double var48 = (var10 - var16 - 0.5) * var19 + (var12 - var17 - 0.5) * var20 + (var14 - var18 - 0.5) * var21;
         return var40 > 0.0
            && var40 <= var22 + 1.0E-7
            && var28 * var19 + var30 * var20 + var32 * var21 < -1.0E-8
            && var42 * var42 + var44 * var44 + var46 * var46 <= 1.0E-6
            && Math.abs(var48 - 0.5) <= 1.0E-6
            && var10 >= var16 - 1.0E-6
            && var10 <= var16 + 1 + 1.0E-6
            && var12 >= var17 - 1.0E-6
            && var12 <= var17 + 1 + 1.0E-6
            && var14 >= var18 - 1.0E-6
            && var14 <= var18 + 1 + 1.0E-6;
      } else {
         return false;
      }
   }

   public boolean bgwhwihbukxgcmfkmlw(Object var1, Object var2, Object var3, int var4) {
      if (var1 != null && var2 != null && var3 != null) {
         if (this.brtrqdjaojhkiehriqq != var1
            || this.bqvfnbleutdmpguxhqn != var2
            || this.bssjifcbliuubueddkh != var3
            || this.bjhsmpjnxqxkqrqvgaa != Integer.MIN_VALUE && var4 < this.bjhsmpjnxqxkqrqvgaa) {
            this.brtrqdjaojhkiehriqq = var1;
            this.bqvfnbleutdmpguxhqn = var2;
            this.bssjifcbliuubueddkh = var3;
            this.bjhsmpjnxqxkqrqvgaa = Integer.MIN_VALUE;
         }

         return this.bjhsmpjnxqxkqrqvgaa == Integer.MIN_VALUE || (long)var4 - this.bjhsmpjnxqxkqrqvgaa >= 4L;
      } else {
         return false;
      }
   }

   public boolean brtrqdjaojhkiehriqq(Object var1, Object var2, Object var3, int var4) {
      if (!this.bgwhwihbukxgcmfkmlw(var1, var2, var3, var4)) {
         return false;
      } else {
         this.bjhsmpjnxqxkqrqvgaa = var4;
         return true;
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.brtrqdjaojhkiehriqq = this.bqvfnbleutdmpguxhqn = this.bssjifcbliuubueddkh = null;
      this.bjhsmpjnxqxkqrqvgaa = Integer.MIN_VALUE;
   }

   public record benumylyzzmtucdkghr(double yaw, double pitch) {
   }

   public record bkctflqpmnptkckehdv(int x, int y, int z) {
   }
}
