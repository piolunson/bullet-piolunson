package com.bulletclient.client.util;

import java.util.IdentityHashMap;
import java.util.Objects;
import java.util.function.DoubleSupplier;
import java.util.function.LongSupplier;

public final class bryrhwnrjyciyljqfqb {
   private final IdentityHashMap<Object, Double> bbgmwsxcgsganlmqutn = new IdentityHashMap();
   private final LongSupplier bticbprdjdjsoghaflq;
   private long bfokhutxdcdabvchfcj;
   private long bxnxhxprxgzdvutwjgp;
   private boolean btysqbeqilpncqyjrsi;

   public bryrhwnrjyciyljqfqb() {
      this(System::nanoTime);
   }

   bryrhwnrjyciyljqfqb(LongSupplier var1) {
      this.bticbprdjdjsoghaflq = (LongSupplier)Objects.requireNonNull(var1, "actionClockNanos");
   }

   public double bkctflqpmnptkckehdv(Object var1, DoubleSupplier var2) {
      Objects.requireNonNull(var1, "rangeIdentity");
      Objects.requireNonNull(var2, "sampler");
      Double var3 = (Double)this.bbgmwsxcgsganlmqutn.get(var1);
      if (var3 != null) {
         return var3;
      } else {
         double var4 = var2.getAsDouble();
         this.bbgmwsxcgsganlmqutn.put(var1, var4);
         return var4;
      }
   }

   public void bnpljpcmjbfqvzuxwpm(long var1) {
      this.bfokhutxdcdabvchfcj = var1;
      this.bxnxhxprxgzdvutwjgp = this.bticbprdjdjsoghaflq.getAsLong();
      this.btysqbeqilpncqyjrsi = true;
      this.bbgmwsxcgsganlmqutn.clear();
   }

   public boolean bkctflqpmnptkckehdv(boolean var1, Runnable var2, LongSupplier var3) {
      if (!var1) {
         return false;
      } else {
         ((Runnable)Objects.requireNonNull(var2, "finishSwing")).run();
         this.bnpljpcmjbfqvzuxwpm(((LongSupplier)Objects.requireNonNull(var3, "wallClockMillis")).getAsLong());
         return true;
      }
   }

   public long bbmcqzmcnkdjquxjuuo(long var1) {
      return var1 - this.bfokhutxdcdabvchfcj;
   }

   public boolean brtrqdjaojhkiehriqq(long var1, int var3) {
      return this.bbmcqzmcnkdjquxjuuo(var1) > var3;
   }

   public boolean bmptaypabtwkqrzonfw(int var1) {
      return this.bbztbqkxiecxvuoigeg(var1) == 0L;
   }

   public int bqvfnbleutdmpguxhqn(int var1, double var2) {
      long var4 = this.bbztbqkxiecxvuoigeg(var1);
      double var6 = Double.isFinite(var2) && var2 > 0.0 ? var2 : 20.0;
      return (int)Math.ceil(var4 * var6 / 1.0E9);
   }

   private long bbztbqkxiecxvuoigeg(int var1) {
      if (this.btysqbeqilpncqyjrsi && var1 > 0) {
         long var2 = this.bticbprdjdjsoghaflq.getAsLong() - this.bxnxhxprxgzdvutwjgp;
         return Math.max(0L, var1 * 1000000L - var2);
      } else {
         return 0L;
      }
   }

   public void bugxbcuoyyqdwvqspud() {
      this.bbgmwsxcgsganlmqutn.clear();
      this.bfokhutxdcdabvchfcj = 0L;
      this.btysqbeqilpncqyjrsi = false;
   }

   public static boolean bmxhdmsyyewusypwexs(float var0, float var1) {
      return var0 == 1.0F || var0 > var1;
   }

   public static boolean bkctflqpmnptkckehdv(int var0, float var1, float var2) {
      if (var1 <= 0.0F) {
         return true;
      } else {
         float var3 = Math.clamp((var0 + 0.5F) / var1, 0.0F, 1.0F);
         return bmxhdmsyyewusypwexs(var3, var2);
      }
   }

   public static int benumylyzzmtucdkghr(int var0, float var1, float var2) {
      if (var1 <= 0.0F) {
         return 0;
      } else if (!Float.isFinite(var1)) {
         return Integer.MAX_VALUE;
      } else {
         float var3 = Float.isNaN(var2) ? 1.0F : var2;
         float var4 = Math.min(var1 * var3, var1) - 0.5F - var0;

         int var5;
         for (var5 = Math.max(0, (int)Math.ceil(var4)); !bkctflqpmnptkckehdv(var0 + var5, var1, var2); var5++) {
            if (var5 == Integer.MAX_VALUE || (long)var0 + var5 >= 2147483647L) {
               return Integer.MAX_VALUE;
            }
         }

         return var5;
      }
   }

   public static int bkctflqpmnptkckehdv(long var0, int var2, double var3) {
      long var5 = var2 - var0;
      return var5 < 0L ? 0 : (int)Math.floor(var5 / (1000.0 / Math.max(1.0, var3))) + 1;
   }

   public static double bdyoawrbljahdmcyqqi(int var0, float var1) {
      if (var0 >= 0 && var0 != Integer.MAX_VALUE && Float.isFinite(var1) && !(var1 <= 0.0F)) {
         return var0 == 0 ? 0.0 : Math.nextDown((double)var0 / var1);
      } else {
         return Double.NaN;
      }
   }
}
