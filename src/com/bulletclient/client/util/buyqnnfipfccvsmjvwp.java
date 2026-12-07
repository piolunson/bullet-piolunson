package com.bulletclient.client.util;

public final class buyqnnfipfccvsmjvwp {
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private Object bdsciqtqgzqcygrvnsw;
   private int bbmhjtpwzmcvrguvfwy = -1;
   private long bfpqhgsnlhzdmbeofmw;
   private boolean bzislwaqxypscecylth;

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, int var4, long var5) {
      this.bupjcdexpmkvgzzrtxp();
      if (var1 != null && var2 != null && var3 != null && var4 >= 0 && var4 <= 8 && var5 >= 0L) {
         this.brtrqdjaojhkiehriqq = var1;
         this.bqvfnbleutdmpguxhqn = var2;
         this.bdsciqtqgzqcygrvnsw = var3;
         this.bbmhjtpwzmcvrguvfwy = var4;
         this.bfpqhgsnlhzdmbeofmw = var5;
         this.bzislwaqxypscecylth = true;
         return true;
      } else {
         return false;
      }
   }

   public buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      Object var1, Object var2, Object var3, int var4, long var5, boolean var7, boolean var8, boolean var9
   ) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var7, true, var8, var9);
   }

   public buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      Object var1, Object var2, Object var3, int var4, long var5, boolean var7, boolean var8, boolean var9, boolean var10
   ) {
      if (!this.bzislwaqxypscecylth) {
         return buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv.IDLE;
      } else if (this.brtrqdjaojhkiehriqq != var1
         || this.bqvfnbleutdmpguxhqn != var2
         || this.bdsciqtqgzqcygrvnsw != var3
         || this.bbmhjtpwzmcvrguvfwy != var4
         || var5 < this.bfpqhgsnlhzdmbeofmw
         || !var7) {
         this.bupjcdexpmkvgzzrtxp();
         return buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv.CANCEL;
      } else if (var8 && var9 && var10) {
         this.bupjcdexpmkvgzzrtxp();
         return buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv.SUBMIT;
      } else {
         return buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv.WAIT;
      }
   }

   public boolean bbwfveiccignqpgaccn() {
      return this.bzislwaqxypscecylth;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.brtrqdjaojhkiehriqq = this.bqvfnbleutdmpguxhqn = this.bdsciqtqgzqcygrvnsw = null;
      this.bbmhjtpwzmcvrguvfwy = -1;
      this.bfpqhgsnlhzdmbeofmw = 0L;
      this.bzislwaqxypscecylth = false;
   }

   public static boolean bkctflqpmnptkckehdv(
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var0, float var1, float var2, double var3, double var5, double var7, double var9
   ) {
      if (var0 != null
         && Float.isFinite(var1)
         && Float.isFinite(var2)
         && Double.isFinite(var3)
         && Double.isFinite(var5)
         && Double.isFinite(var7)
         && Float.isFinite(var0.yaw())
         && Float.isFinite(var0.pitch())
         && Double.isFinite(var0.x())
         && Double.isFinite(var0.y())
         && Double.isFinite(var0.z())
         && Double.isFinite(bkctflqpmnptkckehdv(var0, var9))
         && !(Math.abs(var2) > 90.0F)
         && !(Math.abs(var0.pitch()) > 90.0F)) {
         double var11 = (((double)var0.yaw() - var1) % 360.0 + 540.0) % 360.0 - 180.0;
         double var13 = var0.x() - var3;
         double var15 = var0.y() - var5;
         double var17 = var0.z() - var7;
         return Math.abs(var11) <= 0.001 && Math.abs((double)var0.pitch() - var2) <= 0.001 && var13 * var13 + var15 * var15 + var17 * var17 <= 1.0E-6;
      } else {
         return false;
      }
   }

   public static double bkctflqpmnptkckehdv(bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var0, double var1) {
      if (var0 != null && Double.isFinite(var0.y()) && Double.isFinite(var1) && !(var1 < 0.0)) {
         double var3 = var0.y() + var1;
         return Double.isFinite(var3) ? var3 : Double.NaN;
      } else {
         return Double.NaN;
      }
   }

   public static enum bkctflqpmnptkckehdv {
      IDLE,
      WAIT,
      CANCEL,
      SUBMIT;
   }
}
