package com.bulletclient.client.util;

public final class bnqzpnptqapaitarjbr {
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private Object bbqysqjoybxjqvanheo;
   private Object bnstzoszkdtwezdobzj;
   private boolean bbyqkpbgykuxfyclqxa;
   private boolean bufulvlhuihzhyjoqzo;
   private float yaw;
   private float pitch;

   public void bkctflqpmnptkckehdv(Object var1, Object var2, float var3, float var4, Object var5, Object var6) {
      this.bupjcdexpmkvgzzrtxp();
      if (var1 != null && var2 != null && Float.isFinite(var3) && Float.isFinite(var4)) {
         this.brtrqdjaojhkiehriqq = var1;
         this.bqvfnbleutdmpguxhqn = var2;
         this.yaw = bpskbznkvmhcbkdfnsl(var3);
         this.pitch = Math.max(-90.0F, Math.min(90.0F, var4));
         this.bbqysqjoybxjqvanheo = var5;
         this.bnstzoszkdtwezdobzj = var6;
         this.bufulvlhuihzhyjoqzo = var5 != null && var6 != null && var5 != var6;
         this.bbyqkpbgykuxfyclqxa = true;
      }
   }

   public boolean bxdqzobyltkxlokvcvp(Object var1, Object var2) {
      return this.bbyqkpbgykuxfyclqxa && var1 != null && var2 != null && this.brtrqdjaojhkiehriqq == var1 && this.bqvfnbleutdmpguxhqn == var2;
   }

   public void batqmzqcbmuzfjtbnmu(double var1, double var3, double var5) {
      if (this.bbyqkpbgykuxfyclqxa && Double.isFinite(var1) && Double.isFinite(var3) && Double.isFinite(var5)) {
         double var7 = 0.15 * Math.max(0.25, Math.min(2.0, var5));
         double var9 = this.yaw + var1 * var7;
         double var11 = this.pitch + var3 * var7;
         if (Double.isFinite(var9) && Double.isFinite(var11)) {
            this.yaw = bpskbznkvmhcbkdfnsl(var9);
            this.pitch = (float)Math.max(-90.0, Math.min(90.0, var11));
         }
      }
   }

   public void bpskbznkvmhcbkdfnsl(Object var1) {
      if (this.bbyqkpbgykuxfyclqxa && var1 != this.bnstzoszkdtwezdobzj) {
         this.bufulvlhuihzhyjoqzo = false;
      }
   }

   public boolean bgwhohbsujpuiemlvcw(Object var1) {
      return this.bbyqkpbgykuxfyclqxa && this.bufulvlhuihzhyjoqzo && var1 == this.bnstzoszkdtwezdobzj;
   }

   public Object bnkmqjmoegjganrosow() {
      return this.bbqysqjoybxjqvanheo;
   }

   public float yaw() {
      return this.yaw;
   }

   public float pitch() {
      return this.pitch;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.brtrqdjaojhkiehriqq = this.bqvfnbleutdmpguxhqn = this.bbqysqjoybxjqvanheo = this.bnstzoszkdtwezdobzj = null;
      this.bbyqkpbgykuxfyclqxa = this.bufulvlhuihzhyjoqzo = false;
      this.yaw = this.pitch = 0.0F;
   }

   private static float bpskbznkvmhcbkdfnsl(double var0) {
      double var2 = var0 % 360.0;
      if (var2 >= 180.0) {
         var2 -= 360.0;
      }

      if (var2 < -180.0) {
         var2 += 360.0;
      }

      return (float)var2;
   }
}
