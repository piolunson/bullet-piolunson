package com.bulletclient.client.util;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public final class bvhjllzgioxfpsmuskk {
   private static final String bjdvmokedrvebttwqpw = "bullet:font/reference_density_";
   private static final ReferenceQueue<Object> bpnmidvuxknwzizdjgw = new ReferenceQueue();
   private static final Map<Integer, ArrayList<bvhjllzgioxfpsmuskk.bkctflqpmnptkckehdv>> baxnyddlnissybqlxrl = new HashMap();
   private static final AtomicBoolean baoxvzktmvvnwpyvvhp = new AtomicBoolean();

   private bvhjllzgioxfpsmuskk() {
   }

   public static synchronized void bkctflqpmnptkckehdv(String var0, Object var1) {
      if (var0 != null && var0.startsWith("bullet:font/reference_density_") && var1 != null) {
         bgvzppxlzwslmwdseuf();
         int var2 = System.identityHashCode(var1);
         ArrayList var3 = (ArrayList)baxnyddlnissybqlxrl.computeIfAbsent(var2, var0x -> new ArrayList(1));

         for (bvhjllzgioxfpsmuskk.bkctflqpmnptkckehdv var5 : var3) {
            if (var5.get() == var1) {
               return;
            }
         }

         var3.add(new bvhjllzgioxfpsmuskk.bkctflqpmnptkckehdv(var1, var2, var0));
      }
   }

   public static synchronized boolean baujssbvnzajnkdgfwt(Object var0) {
      if (var0 == null) {
         return false;
      } else {
         bgvzppxlzwslmwdseuf();
         ArrayList var1 = (ArrayList)baxnyddlnissybqlxrl.get(System.identityHashCode(var0));
         if (var1 == null) {
            return false;
         } else {
            for (bvhjllzgioxfpsmuskk.bkctflqpmnptkckehdv var3 : var1) {
               if (var3.get() == var0) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   public static boolean bpmttenayiymwfiiwol() {
      return baoxvzktmvvnwpyvvhp.compareAndSet(false, true);
   }

   public static synchronized String bdibcdiylgblhqvgqrd(Object var0) {
      if (var0 == null) {
         return null;
      } else {
         ArrayList var1 = (ArrayList)baxnyddlnissybqlxrl.get(System.identityHashCode(var0));
         if (var1 != null) {
            for (bvhjllzgioxfpsmuskk.bkctflqpmnptkckehdv var3 : var1) {
               if (var3.get() == var0) {
                  return var3.bftqawgxxbgyylbroig;
               }
            }
         }

         return null;
      }
   }

   private static void bgvzppxlzwslmwdseuf() {
      bvhjllzgioxfpsmuskk.bkctflqpmnptkckehdv var0;
      while ((var0 = (bvhjllzgioxfpsmuskk.bkctflqpmnptkckehdv)bpnmidvuxknwzizdjgw.poll()) != null) {
         ArrayList var1 = (ArrayList)baxnyddlnissybqlxrl.get(var0.boedvjjvdrwpbzfdrnt);
         if (var1 != null) {
            var1.remove(var0);
            if (var1.isEmpty()) {
               baxnyddlnissybqlxrl.remove(var0.boedvjjvdrwpbzfdrnt);
            }
         }
      }
   }

   private static final class bkctflqpmnptkckehdv extends WeakReference<Object> {
      private final int boedvjjvdrwpbzfdrnt;
      private final String bftqawgxxbgyylbroig;

      private bkctflqpmnptkckehdv(Object var1, int var2, String var3) {
         super(var1, bvhjllzgioxfpsmuskk.bpnmidvuxknwzizdjgw);
         this.boedvjjvdrwpbzfdrnt = var2;
         this.bftqawgxxbgyylbroig = var3;
      }
   }
}
