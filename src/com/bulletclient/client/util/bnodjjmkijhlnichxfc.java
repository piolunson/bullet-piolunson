package com.bulletclient.client.util;

import java.util.ArrayDeque;
import java.util.List;

public final class bnodjjmkijhlnichxfc {
   private final ArrayDeque<bnodjjmkijhlnichxfc.benumylyzzmtucdkghr> bwdhyzgodohggtmampz = new ArrayDeque();
   private long bhchzcpptyvoksmewkr;
   private long bvsgcrkzdiuulsikgqe;
   private long besudeemaatrifilgof;
   private long byviynuxhgitlucdasm;
   private int bmazrlrdiqozxtaepey = 2048;
   private boolean beloaqdwitadtrfxjvw;

   public synchronized void bkctflqpmnptkckehdv(long var1, long var3, int var5) {
      this.bupjcdexpmkvgzzrtxp();
      this.bhchzcpptyvoksmewkr = var1;
      this.bvsgcrkzdiuulsikgqe = var3;
      this.bmazrlrdiqozxtaepey = Math.max(256, Math.min(8192, var5));
      this.beloaqdwitadtrfxjvw = true;
   }

   public synchronized void bupjcdexpmkvgzzrtxp() {
      this.bwdhyzgodohggtmampz.clear();
      this.bhchzcpptyvoksmewkr = this.bvsgcrkzdiuulsikgqe = this.besudeemaatrifilgof = this.byviynuxhgitlucdasm = 0L;
      this.beloaqdwitadtrfxjvw = false;
   }

   public synchronized boolean bkctflqpmnptkckehdv(long var1, long var3, long var5, bnodjjmkijhlnichxfc.bkctflqpmnptkckehdv var7, String var8) {
      if (this.beloaqdwitadtrfxjvw
         && this.bhchzcpptyvoksmewkr == var1
         && var7 != null
         && var8 != null
         && var8.length() <= 180
         && var8.matches("[A-Za-z0-9_.$]+")) {
         long var9 = var3 - this.bvsgcrkzdiuulsikgqe;
         if (var9 < 0L) {
            var9 = 0L;
         }

         if (this.bwdhyzgodohggtmampz.size() == this.bmazrlrdiqozxtaepey) {
            this.bwdhyzgodohggtmampz.removeFirst();
            this.byviynuxhgitlucdasm++;
         }

         this.bwdhyzgodohggtmampz
            .addLast(new bnodjjmkijhlnichxfc.benumylyzzmtucdkghr(++this.besudeemaatrifilgof, var9 / 1000000L, Math.max(0L, var5), var7, var8));
         return true;
      } else {
         return false;
      }
   }

   public synchronized bnodjjmkijhlnichxfc.bfxqezogxjgsojjjzvw bdhtvgxfhdhlsyqlnuu() {
      return new bnodjjmkijhlnichxfc.bfxqezogxjgsojjjzvw(this.bhchzcpptyvoksmewkr, this.byviynuxhgitlucdasm, List.copyOf(this.bwdhyzgodohggtmampz));
   }

   public synchronized int size() {
      return this.bwdhyzgodohggtmampz.size();
   }

   public synchronized void bxipsbvuiciyrsepwcy(int var1) {
      for (this.bmazrlrdiqozxtaepey = Math.max(256, Math.min(8192, var1));
         this.bwdhyzgodohggtmampz.size() > this.bmazrlrdiqozxtaepey;
         this.byviynuxhgitlucdasm++
      ) {
         this.bwdhyzgodohggtmampz.removeFirst();
      }
   }

   public record benumylyzzmtucdkghr(long sequence, long milliseconds, long clientTick, bnodjjmkijhlnichxfc.bkctflqpmnptkckehdv direction, String packetClass) {
   }

   public record bfxqezogxjgsojjjzvw(long generation, long dropped, List<bnodjjmkijhlnichxfc.benumylyzzmtucdkghr> entries) {
   }

   public static enum bkctflqpmnptkckehdv {
      INBOUND_RECEIVED,
      OUTBOUND_ATTEMPT;
   }
}
