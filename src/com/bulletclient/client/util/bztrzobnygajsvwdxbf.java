package com.bulletclient.client.util;

public record bztrzobnygajsvwdxbf(
   Object connection,
   Object actor,
   Object world,
   Object camera,
   Object target,
   int targetId,
   int tick,
   double margin,
   float sourceYaw,
   float sourcePitch,
   Thread owner
) {
   public static bztrzobnygajsvwdxbf capture(
      Object var0, Object var1, Object var2, Object var3, Object var4, int var5, int var6, double var7, float var9, float var10
   ) {
      return var0 != null
            && var1 != null
            && var2 != null
            && var3 != null
            && var4 != null
            && Double.isFinite(var7)
            && !(var7 <= 0.0)
            && Float.isFinite(var9)
            && Float.isFinite(var10)
            && !(var10 < -90.0F)
            && !(var10 > 90.0F)
         ? new bztrzobnygajsvwdxbf(var0, var1, var2, var3, var4, var5, var6, var7, var9, var10, Thread.currentThread())
         : null;
   }

   public boolean matches(Object var1, Object var2, Object var3, Object var4, Object var5, int var6, int var7, double var8) {
      return this.owner == Thread.currentThread()
         && this.connection == var1
         && this.actor == var2
         && this.world == var3
         && this.camera == var4
         && this.target == var5
         && this.targetId == var6
         && Double.compare(this.margin, var8) == 0
         && freshTick(this.tick, var7);
   }

   public boolean sameTarget(bztrzobnygajsvwdxbf var1) {
      return var1 != null
         && this.connection == var1.connection
         && this.actor == var1.actor
         && this.world == var1.world
         && this.camera == var1.camera
         && this.target == var1.target
         && this.targetId == var1.targetId
         && this.owner == var1.owner
         && Double.compare(this.margin, var1.margin) == 0;
   }

   public boolean sameRequest(bztrzobnygajsvwdxbf var1) {
      return this.sameTarget(var1)
         && Math.abs(bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(this.sourceYaw - var1.sourceYaw)) <= 0.001
         && Math.abs(this.sourcePitch - var1.sourcePitch) <= 0.001;
   }

   public static boolean freshTick(int var0, int var1) {
      long var2 = (long)var1 - var0;
      return var2 >= 0L && var2 <= 1L;
   }
}
