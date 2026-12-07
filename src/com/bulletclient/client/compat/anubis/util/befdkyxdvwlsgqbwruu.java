package com.bulletclient.client.compat.anubis.util;

import java.util.function.LongSupplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class befdkyxdvwlsgqbwruu {
   private final LongSupplier bvgrnkqxdncxtyotkpz;
   private long bhylsihmtgfdoioflqh;
   private long bhzflxxsveytqbeocfm;

   public befdkyxdvwlsgqbwruu(LongSupplier var1) {
      this.bvgrnkqxdncxtyotkpz = var1;
   }

   public void brjmflnnuwtobramjjj(long var1) {
      this.bhylsihmtgfdoioflqh = Math.max(0L, var1);
      this.bhzflxxsveytqbeocfm = 0L;
   }

   public long bekojfbgwtaepmklxhk(long var1) {
      long var3 = this.bvgrnkqxdncxtyotkpz.getAsLong();
      long var5 = Math.max(0L, this.bhylsihmtgfdoioflqh - this.bhzflxxsveytqbeocfm);
      long var7 = Math.min(Math.max(0L, var1), Math.min(var5, this.bhylsihmtgfdoioflqh / 3L));
      return var3 + var7;
   }

   public void bhlnjkjecynkkuuajfo(long var1) {
      this.bhzflxxsveytqbeocfm = this.bhzflxxsveytqbeocfm + Math.max(0L, this.bvgrnkqxdncxtyotkpz.getAsLong() - var1);
   }

   public long bkqkjfzysxwecattyzd() {
      return this.bhzflxxsveytqbeocfm;
   }
}
