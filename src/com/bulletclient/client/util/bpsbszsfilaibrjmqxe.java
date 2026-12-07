package com.bulletclient.client.util;

import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.function.Predicate;

public final class bpsbszsfilaibrjmqxe {
   public static final int bhdhcbbwqhimnptcime = 1024;
   public static final long bkxrcyvieethksmaxrp = 5000L;
   private final LinkedHashSet<bpsbszsfilaibrjmqxe.bkctflqpmnptkckehdv> bdqklnqqowbyjxgynxf = new LinkedHashSet();
   private final LinkedHashSet<bpsbszsfilaibrjmqxe.bkctflqpmnptkckehdv> blhqtoknyzwjfbjdsbk = new LinkedHashSet();
   private long bvqziwfgbabgwuczhuw;

   public void bkctflqpmnptkckehdv(bpsbszsfilaibrjmqxe.benumylyzzmtucdkghr var1, long var2, boolean var4, long var5) {
      if (var1 != null) {
         bpsbszsfilaibrjmqxe.bkctflqpmnptkckehdv var7 = new bpsbszsfilaibrjmqxe.bkctflqpmnptkckehdv(var1, var2);
         if (!this.bdqklnqqowbyjxgynxf.contains(var7) && this.bdqklnqqowbyjxgynxf.size() < 1024) {
            this.bdqklnqqowbyjxgynxf.add(var7);
            if (var4) {
               if (this.blhqtoknyzwjfbjdsbk.isEmpty()) {
                  this.bvqziwfgbabgwuczhuw = var5;
               }

               this.blhqtoknyzwjfbjdsbk.add(var7);
            }
         }
      }
   }

   public bpsbszsfilaibrjmqxe.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(boolean var1, long var2, Predicate<bpsbszsfilaibrjmqxe.bkctflqpmnptkckehdv> var4) {
      if (!var1) {
         this.budptlfctyjckemwucn();
         return null;
      } else if (this.blhqtoknyzwjfbjdsbk.isEmpty()) {
         return null;
      } else if (var2 < this.bvqziwfgbabgwuczhuw) {
         this.bvqziwfgbabgwuczhuw = var2;
         return null;
      } else if (var2 - this.bvqziwfgbabgwuczhuw < 5000L) {
         return null;
      } else {
         EnumMap var5 = new EnumMap(bpsbszsfilaibrjmqxe.benumylyzzmtucdkghr.class);

         for (bpsbszsfilaibrjmqxe.bkctflqpmnptkckehdv var7 : this.blhqtoknyzwjfbjdsbk) {
            if (var4 != null && var4.test(var7)) {
               var5.merge(var7.kind, 1, Integer::sum);
            }
         }

         this.budptlfctyjckemwucn();
         return var5.isEmpty() ? null : new bpsbszsfilaibrjmqxe.bfxqezogxjgsojjjzvw(var5);
      }
   }

   public void budptlfctyjckemwucn() {
      this.blhqtoknyzwjfbjdsbk.clear();
      this.bvqziwfgbabgwuczhuw = 0L;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bdqklnqqowbyjxgynxf.clear();
      this.budptlfctyjckemwucn();
   }

   public int bauzavxipnyofeelicg() {
      return this.bdqklnqqowbyjxgynxf.size();
   }

   public int bscjxglzhldnogbwkci() {
      return this.blhqtoknyzwjfbjdsbk.size();
   }

   public static enum benumylyzzmtucdkghr {
      BASE,
      STASH,
      AMETHYST;
   }

   public record bfxqezogxjgsojjjzvw(Map<bpsbszsfilaibrjmqxe.benumylyzzmtucdkghr, Integer> counts) {
      public bfxqezogxjgsojjjzvw(Map<bpsbszsfilaibrjmqxe.benumylyzzmtucdkghr, Integer> counts) {
         counts = Map.copyOf(counts);
         this.counts = counts;
      }

      public int total() {
         return this.counts.values().stream().mapToInt(Integer::intValue).sum();
      }
   }

   public record bkctflqpmnptkckehdv(bpsbszsfilaibrjmqxe.benumylyzzmtucdkghr kind, long sourceChunk) {
   }
}
