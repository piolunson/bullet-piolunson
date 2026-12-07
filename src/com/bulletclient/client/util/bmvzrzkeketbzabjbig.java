package com.bulletclient.client.util;

public final class bmvzrzkeketbzabjbig {
   private bmvzrzkeketbzabjbig() {
   }

   public static boolean bkctflqpmnptkckehdv(
      bmvzrzkeketbzabjbig.bkctflqpmnptkckehdv var0, bmvzrzkeketbzabjbig.benumylyzzmtucdkghr var1, Object var2, Object var3, boolean var4, double var5
   ) {
      return var0 != null
         && var2 != null
         && var0.target() == var2
         && var0.targetBox() != null
         && var0.targetBox().equals(var3)
         && bkctflqpmnptkckehdv(var0.stamp(), var1, var4)
         && var0.nativePointInRange()
         && var5 > 0.0
         && bcfuqhvojngbaaesxre.bvophianfmxfommakaa(var0.pointDistance(), var5);
   }

   public static boolean bkctflqpmnptkckehdv(bmvzrzkeketbzabjbig.benumylyzzmtucdkghr var0, bmvzrzkeketbzabjbig.benumylyzzmtucdkghr var1, boolean var2) {
      return bkctflqpmnptkckehdv(var0)
         && bkctflqpmnptkckehdv(var1)
         && var2
         && var0.player() == var1.player()
         && var0.world() == var1.world()
         && var0.connection() == var1.connection()
         && var0.epoch() == var1.epoch()
         && var0.generatedSequence() == var1.generatedSequence()
         && var0.admittedAttackSerial() == var1.admittedAttackSerial()
         && var0.tick() == var1.tick()
         && var0.slot() == var1.slot()
         && var0.item() == var1.item()
         && var0.x() == var1.x()
         && var0.y() == var1.y()
         && var0.z() == var1.z()
         && var0.eyeHeight() == var1.eyeHeight()
         && var0.bodyYaw() == var1.bodyYaw()
         && var0.pitch() == var1.pitch()
         && var0.headYaw() == var1.headYaw();
   }

   private static boolean bkctflqpmnptkckehdv(bmvzrzkeketbzabjbig.benumylyzzmtucdkghr var0) {
      return var0 != null
         && var0.player() != null
         && var0.world() != null
         && var0.connection() != null
         && var0.item() != null
         && var0.epoch() > 0L
         && var0.generatedSequence() >= 0L
         && var0.admittedAttackSerial() >= 0L
         && var0.tick() >= 0
         && var0.slot() >= 0
         && var0.slot() < 9
         && Double.isFinite(var0.x())
         && Double.isFinite(var0.y())
         && Double.isFinite(var0.z())
         && Double.isFinite(var0.eyeHeight())
         && var0.eyeHeight() >= 0.0
         && Float.isFinite(var0.bodyYaw())
         && Float.isFinite(var0.headYaw())
         && Float.isFinite(var0.pitch())
         && Math.abs(var0.pitch()) <= 90.0F;
   }

   public record benumylyzzmtucdkghr(
      Object player,
      Object world,
      Object connection,
      long epoch,
      long generatedSequence,
      long admittedAttackSerial,
      int tick,
      int slot,
      Object item,
      double x,
      double y,
      double z,
      double eyeHeight,
      float bodyYaw,
      float pitch,
      float headYaw
   ) {
   }

   public record bkctflqpmnptkckehdv(
      bmvzrzkeketbzabjbig.benumylyzzmtucdkghr stamp, Object target, Object targetBox, double pointDistance, boolean nativePointInRange
   ) {
   }
}
