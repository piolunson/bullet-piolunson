package com.bulletclient.client.util;

public final class bebkbgiicfwcoxzhjvh {
   public static final int bwszujzzfdygzmoxktv = 2;
   private bebkbgiicfwcoxzhjvh.bkctflqpmnptkckehdv bnybtjadxqnhhcqpkiy;
   private int bcodzidalrcoajlpsyt;
   private boolean bvyqlazrwgwlaklooaz;

   public boolean bkctflqpmnptkckehdv(bebkbgiicfwcoxzhjvh.bkctflqpmnptkckehdv var1, bebkbgiicfwcoxzhjvh.benumylyzzmtucdkghr var2) {
      if (var1 == null || !var1.valid() || !bkctflqpmnptkckehdv(var2)) {
         return false;
      } else {
         return !this.bkctflqpmnptkckehdv(var1) ? true : !this.bvyqlazrwgwlaklooaz && (long)var1.tick() - this.bnybtjadxqnhhcqpkiy.tick() < 2L;
      }
   }

   public boolean benumylyzzmtucdkghr(bebkbgiicfwcoxzhjvh.bkctflqpmnptkckehdv var1, bebkbgiicfwcoxzhjvh.benumylyzzmtucdkghr var2) {
      if (var1 != null && var1.valid() && var2 != null && var2.lateContact() && var2.nativeEligible()) {
         if (!this.bkctflqpmnptkckehdv(var1)) {
            this.bnybtjadxqnhhcqpkiy = var1;
            this.bvyqlazrwgwlaklooaz = false;
         }

         boolean var3 = !this.bvyqlazrwgwlaklooaz && bkctflqpmnptkckehdv(var2) && (long)var1.tick() - this.bnybtjadxqnhhcqpkiy.tick() < 2L;
         this.bcodzidalrcoajlpsyt = var1.tick();
         if (!var3) {
            this.bvyqlazrwgwlaklooaz = true;
         }

         return var3;
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(bebkbgiicfwcoxzhjvh.bkctflqpmnptkckehdv var1) {
      return this.bnybtjadxqnhhcqpkiy != null
         && var1.actor() == this.bnybtjadxqnhhcqpkiy.actor()
         && var1.world() == this.bnybtjadxqnhhcqpkiy.world()
         && var1.connection() == this.bnybtjadxqnhhcqpkiy.connection()
         && var1.target() == this.bnybtjadxqnhhcqpkiy.target()
         && var1.tick() >= this.bcodzidalrcoajlpsyt
         && (long)var1.tick() - this.bcodzidalrcoajlpsyt <= 1L;
   }

   private static boolean bkctflqpmnptkckehdv(bebkbgiicfwcoxzhjvh.benumylyzzmtucdkghr var0) {
      return var0 != null
         && var0.lateContact()
         && var0.nativeEligible()
         && var0.boundedForecast()
         && var0.stableTarget()
         && var0.forecastContact()
         && Double.isFinite(var0.clearance())
         && Double.isFinite(var0.forecastClearance())
         && Double.isFinite(var0.window())
         && var0.window() >= 0.0
         && var0.clearance() > var0.window()
         && var0.forecastClearance() > var0.window()
         && var0.forecastClearance() < var0.clearance();
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bnybtjadxqnhhcqpkiy = null;
      this.bcodzidalrcoajlpsyt = Integer.MIN_VALUE;
      this.bvyqlazrwgwlaklooaz = false;
   }

   public record benumylyzzmtucdkghr(
      boolean lateContact,
      boolean nativeEligible,
      boolean boundedForecast,
      boolean stableTarget,
      boolean forecastContact,
      double clearance,
      double forecastClearance,
      double window
   ) {
   }

   public record bkctflqpmnptkckehdv(Object actor, Object world, Object connection, Object target, int tick) {
      boolean valid() {
         return this.actor != null && this.world != null && this.connection != null && this.target != null;
      }
   }
}
