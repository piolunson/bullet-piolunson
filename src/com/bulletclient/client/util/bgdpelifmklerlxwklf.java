package com.bulletclient.client.util;

import java.util.HashSet;
import java.util.Set;

public final class bgdpelifmklerlxwklf {
   private final Set<Long> bberzdoangrqtxfxckm = new HashSet();
   private boolean bbyqkpbgykuxfyclqxa;
   private boolean boidmzoojvxyxywlgva;
   private long bzdootienzanymryyoj;

   public void brdmrfeixepxqautxdi(long var1, long var3) {
      this.bbyqkpbgykuxfyclqxa = true;
      this.boidmzoojvxyxywlgva = false;
      this.bzdootienzanymryyoj = var1 + Math.max(1L, var3);
   }

   public boolean active() {
      return this.bbyqkpbgykuxfyclqxa;
   }

   public boolean bckkgzckssokflycpoy(long var1) {
      return this.bbyqkpbgykuxfyclqxa && var1 >= this.bzdootienzanymryyoj;
   }

   public boolean bqgurlqkznjluolajzy() {
      return this.bbyqkpbgykuxfyclqxa && this.boidmzoojvxyxywlgva;
   }

   public void bmmeebuarsqfdvjgklv() {
      if (this.bbyqkpbgykuxfyclqxa) {
         this.boidmzoojvxyxywlgva = true;
      }
   }

   public boolean bwtmjyoodldjlwlvais(boolean var1) {
      boolean var2 = this.bbyqkpbgykuxfyclqxa && this.boidmzoojvxyxywlgva && var1;
      this.boidmzoojvxyxywlgva = false;
      return var2;
   }

   public void biqpjuekgrglvqebftg(long var1) {
      this.bberzdoangrqtxfxckm.add(var1);
   }

   public boolean bbyqkpbgykuxfyclqxa(long var1) {
      return this.bberzdoangrqtxfxckm.contains(var1);
   }

   public boolean bkctflqpmnptkckehdv(long var1, boolean var3, boolean var4) {
      if (var3) {
         this.bberzdoangrqtxfxckm.remove(var1);
         return false;
      } else {
         if (this.bbyqkpbgykuxfyclqxa && var4) {
            this.bberzdoangrqtxfxckm.add(var1);
         }

         return this.bberzdoangrqtxfxckm.contains(var1);
      }
   }

   public void baslxqtbkepyphpwjjd() {
      this.bbyqkpbgykuxfyclqxa = this.boidmzoojvxyxywlgva = false;
   }

   public void bfmtwyfyiykalzmsxfp() {
      this.baslxqtbkepyphpwjjd();
      this.bberzdoangrqtxfxckm.clear();
   }

   public static long bckkgzckssokflycpoy(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }
}
