package com.bulletclient.client.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Predicate;

public final class bpibbbilqwospechzkq<E> {
   public static final long bjycmwxvkozvxwircve = 50000000L;
   public static final int bbpxqymgsqgulllpmjn = 60;
   public static final int bbgykgwwsvpgekjpdzl = 256;
   private static final long bqmuenlrbflqxqewlcc = 3000000000L;
   private static final long bcjhdmnyltulybahydx = 100000000L;
   private final Map<Integer, bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw<E>> bjiqtznbmgcujhlocdn = new HashMap();
   private bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx bfcaaehqnwudbzjjirp;
   private long bdmseocqlyacfegfbue;

   public void bkctflqpmnptkckehdv(bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1, bpibbbilqwospechzkq.bkctflqpmnptkckehdv<E> var2) {
      if (this.bfcaaehqnwudbzjjirp == null || !this.bfcaaehqnwudbzjjirp.same(var1)) {
         if (this.bfcaaehqnwudbzjjirp != null && this.bfcaaehqnwudbzjjirp.sameWorldAndConnection(var1)) {
            Iterator var3 = this.bjiqtznbmgcujhlocdn.values().iterator();

            while (var3.hasNext()) {
               bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw var4 = (bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw)var3.next();
               if (!var4.byafmcrwhyhlrtmcnrw || var2.bkctflqpmnptkckehdv(var4.bisbjhrvanlrsozarrk, var4.bpkeozawyikcjkrlotg, var4.bpenduxhjyciumezyur)) {
                  var3.remove();
               }
            }
         } else {
            this.bjiqtznbmgcujhlocdn.clear();
         }

         this.bfcaaehqnwudbzjjirp = var1 != null && var1.world != null && var1.connection != null ? var1 : null;
         this.bdmseocqlyacfegfbue = 0L;
      }
   }

   public void btcdoltxnrjpmsytoay(int var1) {
      if (this.bfcaaehqnwudbzjjirp != null && var1 > 0) {
         this.bdmseocqlyacfegfbue = Math.max(this.bdmseocqlyacfegfbue, Math.min(3000000000L, var1 * 1000000L));
      }
   }

   public boolean bkctflqpmnptkckehdv(
      bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1,
      int var2,
      E var3,
      int var4,
      long var5,
      int var7,
      boolean var8,
      int var9,
      boolean var10,
      bpibbbilqwospechzkq.bkctflqpmnptkckehdv<E> var11
   ) {
      this.bkctflqpmnptkckehdv(var1, var11);
      if (var10 && this.bfcaaehqnwudbzjjirp != null && this.bfcaaehqnwudbzjjirp.active() && var3 != null) {
         bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw var12 = (bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw)this.bjiqtznbmgcujhlocdn.get(var2);
         if (var12 != null && var12.bpenduxhjyciumezyur == var3) {
            return false;
         } else if (var12 == null && this.bjiqtznbmgcujhlocdn.size() >= 256) {
            return false;
         } else {
            int var13 = Math.max(0, Math.min(5, var7));
            bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw var14 = new bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw<>(
               this.bfcaaehqnwudbzjjirp, var2, var3, var4 + var13, var5
            );
            this.bjiqtznbmgcujhlocdn.put(var2, var14);
            if (var13 == 0 && !this.bkctflqpmnptkckehdv(var14, var5, var8, var9, var11)) {
               this.bjiqtznbmgcujhlocdn.remove(var2);
               return false;
            } else {
               return true;
            }
         }
      } else {
         return false;
      }
   }

   public void bkctflqpmnptkckehdv(
      bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1, int var2, long var3, boolean var5, int var6, bpibbbilqwospechzkq.bkctflqpmnptkckehdv<E> var7
   ) {
      this.bkctflqpmnptkckehdv(var1, var7);
      Iterator var8 = this.bjiqtznbmgcujhlocdn.values().iterator();

      while (var8.hasNext()) {
         bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw var9 = (bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw)var8.next();
         if (!var9.byafmcrwhyhlrtmcnrw) {
            if (var2 - var9.bdqehzscjbtiizisgad >= 0 && !this.bkctflqpmnptkckehdv(var9, var3, var5, var6, var7)) {
               var8.remove();
            }
         } else if (var3 - var9.bvsznvgvxejcdwizpzg >= 0L
            && var7.bkctflqpmnptkckehdv(var9.bisbjhrvanlrsozarrk, var9.bpkeozawyikcjkrlotg, var9.bpenduxhjyciumezyur)) {
            var8.remove();
         }
      }
   }

   public boolean bkctflqpmnptkckehdv(bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1, int var2, long var3, bpibbbilqwospechzkq.bkctflqpmnptkckehdv<E> var5) {
      bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw var6 = this.bfcaaehqnwudbzjjirp != null && this.bfcaaehqnwudbzjjirp.sameWorldAndConnection(var1)
         ? (bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw)this.bjiqtznbmgcujhlocdn.remove(var2)
         : null;
      this.bkctflqpmnptkckehdv(var1, var5);
      if (var6 != null && this.bfcaaehqnwudbzjjirp != null && this.bfcaaehqnwudbzjjirp.same(var6.bisbjhrvanlrsozarrk)) {
         long var7 = var3 - var6.boofrykztgjgadcwzdf;
         if (var7 >= 0L) {
            long var9 = Math.min(3000000000L, var7);
            this.bdmseocqlyacfegfbue = Math.max(var9, this.bdmseocqlyacfegfbue - this.bdmseocqlyacfegfbue / 8L);
         }
      }

      return var6 != null;
   }

   public boolean bkctflqpmnptkckehdv(
      bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1, Object var2, Object var3, int var4, long var5, bpibbbilqwospechzkq.bkctflqpmnptkckehdv<E> var7
   ) {
      if (var1 != null && var2 != null && var3 != null && var2 == var1.world && var3 == var1.connection) {
         return this.bkctflqpmnptkckehdv(var1, var4, var5, var7);
      } else {
         this.bkctflqpmnptkckehdv(var1, var7);
         return false;
      }
   }

   public void benumylyzzmtucdkghr(bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1, bpibbbilqwospechzkq.bkctflqpmnptkckehdv<E> var2) {
      this.bkctflqpmnptkckehdv(var1, var2);
      Iterator var3 = this.bjiqtznbmgcujhlocdn.values().iterator();

      while (var3.hasNext()) {
         bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw var4 = (bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw)var3.next();
         if (!var4.byafmcrwhyhlrtmcnrw || var2.bkctflqpmnptkckehdv(var4.bisbjhrvanlrsozarrk, var4.bpkeozawyikcjkrlotg, var4.bpenduxhjyciumezyur)) {
            var3.remove();
         }
      }

      if (this.bjiqtznbmgcujhlocdn.isEmpty()) {
         this.bfcaaehqnwudbzjjirp = null;
         this.bdmseocqlyacfegfbue = 0L;
      }
   }

   public boolean bkctflqpmnptkckehdv(bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1, Predicate<? super E> var2) {
      if (this.bfcaaehqnwudbzjjirp != null && var1 != null && var1.active() && this.bfcaaehqnwudbzjjirp.same(var1)) {
         for (bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw var4 : this.bjiqtznbmgcujhlocdn.values()) {
            if (var4.byafmcrwhyhlrtmcnrw && var2.test(var4.bpenduxhjyciumezyur)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public int bkaydfuqjlhfkmmnsup() {
      return this.bjiqtznbmgcujhlocdn.size() - this.beejcpxpmzlotswealt();
   }

   public int beejcpxpmzlotswealt() {
      int var1 = 0;

      for (bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw var3 : this.bjiqtznbmgcujhlocdn.values()) {
         if (var3.byafmcrwhyhlrtmcnrw) {
            var1++;
         }
      }

      return var1;
   }

   private boolean bkctflqpmnptkckehdv(
      bpibbbilqwospechzkq.bfxqezogxjgsojjjzvw<E> var1, long var2, boolean var4, int var5, bpibbbilqwospechzkq.bkctflqpmnptkckehdv<E> var6
   ) {
      if (!var6.benumylyzzmtucdkghr(var1.bisbjhrvanlrsozarrk, var1.bpkeozawyikcjkrlotg, var1.bpenduxhjyciumezyur)) {
         return false;
      } else {
         var1.byafmcrwhyhlrtmcnrw = true;
         int var7 = Math.max(5, Math.min(60, var5));
         long var8 = var4 ? Math.min(3000000000L, Math.max(var7 * 50000000L, this.bdmseocqlyacfegfbue + 100000000L)) : 3000000000L;
         var1.bvsznvgvxejcdwizpzg = var2 + var8;
         return true;
      }
   }

   public static final class benumylyzzmtucdkghr {
      private long bscvarrrchylanjuqln;

      public long bcphnwzbmqeuamrxfyg() {
         return ++this.bscvarrrchylanjuqln;
      }

      public boolean bcagoqqwlnidbzurbkg(long var1) {
         return var1 == this.bscvarrrchylanjuqln;
      }
   }

   private static final class bfxqezogxjgsojjjzvw<E> {
      final bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx bisbjhrvanlrsozarrk;
      final int bpkeozawyikcjkrlotg;
      final E bpenduxhjyciumezyur;
      final int bdqehzscjbtiizisgad;
      final long boofrykztgjgadcwzdf;
      boolean byafmcrwhyhlrtmcnrw;
      long bvsznvgvxejcdwizpzg;

      bfxqezogxjgsojjjzvw(bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1, int var2, E var3, int var4, long var5) {
         this.bisbjhrvanlrsozarrk = var1;
         this.bpkeozawyikcjkrlotg = var2;
         this.bpenduxhjyciumezyur = (E)var3;
         this.bdqehzscjbtiizisgad = var4;
         this.boofrykztgjgadcwzdf = var5;
      }
   }

   public interface bkctflqpmnptkckehdv<E> {
      boolean benumylyzzmtucdkghr(bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1, int var2, E var3);

      boolean bkctflqpmnptkckehdv(bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1, int var2, E var3);
   }

   public record bvvjsfohvxmiundfxqx(Object world, Object player, Object connection) {
      public boolean active() {
         return this.world != null && this.player != null && this.connection != null;
      }

      public boolean same(bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1) {
         return var1 != null && this.world == var1.world && this.player == var1.player && this.connection == var1.connection;
      }

      public boolean sameWorldAndConnection(bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1) {
         return var1 != null && this.world != null && this.connection != null && this.world == var1.world && this.connection == var1.connection;
      }
   }
}
