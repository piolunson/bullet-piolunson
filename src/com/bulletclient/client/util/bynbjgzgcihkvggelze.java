package com.bulletclient.client.util;

public final class bynbjgzgcihkvggelze {
   private bynbjgzgcihkvggelze() {
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, boolean var1, int var2) {
      return var0 && var1 && var2 > 0;
   }

   public static boolean bvvjsfohvxmiundfxqx(int var0, float var1, float var2) {
      return var0 >= 0 && Float.isFinite(var1) && var1 > 0.0F && Float.isFinite(var2) && var2 >= 0.0F && (var2 <= 0.0F || var0 / var1 >= var2);
   }

   public static boolean bvdpwmeksstpuskuqac(double var0, double var2, double var4) {
      return Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && var2 >= 0.0
         && var4 >= var2
         && var4 <= 64.0
         && var0 >= var2
         && var0 <= var4;
   }

   public static boolean benumylyzzmtucdkghr(boolean var0, int var1, boolean var2) {
      return !var0 && var1 > 0 && var2;
   }

   public static boolean bkctflqpmnptkckehdv(bynbjgzgcihkvggelze.bkctflqpmnptkckehdv var0, bynbjgzgcihkvggelze.bkctflqpmnptkckehdv var1, boolean var2) {
      return bkctflqpmnptkckehdv(var0)
         && bkctflqpmnptkckehdv(var1)
         && var2
         && var0.player() == var1.player()
         && var0.world() == var1.world()
         && var0.connection() == var1.connection()
         && var0.epoch() == var1.epoch()
         && var0.tick() == var1.tick()
         && var0.slot() == var1.slot()
         && var0.target() == var1.target();
   }

   private static boolean bkctflqpmnptkckehdv(bynbjgzgcihkvggelze.bkctflqpmnptkckehdv var0) {
      return var0 != null
         && var0.player() != null
         && var0.world() != null
         && var0.connection() != null
         && var0.epoch() > 0L
         && var0.tick() >= 0
         && var0.slot() >= 0
         && var0.slot() < 9
         && var0.target() != null;
   }

   public record bkctflqpmnptkckehdv(Object player, Object world, Object connection, long epoch, int tick, int slot, Object target) {
   }
}
