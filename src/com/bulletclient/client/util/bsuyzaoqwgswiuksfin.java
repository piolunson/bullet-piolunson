package com.bulletclient.client.util;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class bsuyzaoqwgswiuksfin {
   private static final int bfuusivmgdhqwjsfcub = 64;
   private static final int bendgcjceqverertyot = 20;
   private final Map<Object, bsuyzaoqwgswiuksfin.bkctflqpmnptkckehdv> bvbwairyrfskpwhjoci = new IdentityHashMap();
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private int bwifmgrvlwuvclayism = Integer.MIN_VALUE;

   public void bdyoawrbljahdmcyqqi(Object var1, Object var2, int var3) {
      if (this.brtrqdjaojhkiehriqq != var1 || this.bqvfnbleutdmpguxhqn != var2 || var3 < this.bwifmgrvlwuvclayism) {
         this.bvbwairyrfskpwhjoci.clear();
      }

      this.brtrqdjaojhkiehriqq = var1;
      this.bqvfnbleutdmpguxhqn = var2;
      this.bwifmgrvlwuvclayism = var3;
   }

   public void bkctflqpmnptkckehdv(Object var1, boolean var2, double var3, int var5) {
      if (var1 != null && this.brtrqdjaojhkiehriqq != null && this.bqvfnbleutdmpguxhqn != null && var5 == this.bwifmgrvlwuvclayism) {
         if (var2) {
            this.bvbwairyrfskpwhjoci.remove(var1);
         } else {
            bsuyzaoqwgswiuksfin.bkctflqpmnptkckehdv var6 = (bsuyzaoqwgswiuksfin.bkctflqpmnptkckehdv)this.bvbwairyrfskpwhjoci.get(var1);
            if (var6 == null) {
               if (!Double.isFinite(var3) || var3 <= 0.02) {
                  return;
               }

               if (this.bvbwairyrfskpwhjoci.size() >= 64 && !this.bwsrjvjsfweibunzlcu(var5)) {
                  return;
               }

               var6 = new bsuyzaoqwgswiuksfin.bkctflqpmnptkckehdv();
               this.bvbwairyrfskpwhjoci.put(var1, var6);
            }

            var6.bwifmgrvlwuvclayism = var5;
            if (Double.isFinite(var3)) {
               var6.barfmcuplrgzblqvtgl = var5;
               if (var3 <= -0.03) {
                  var6.blngxaskrwxjwfqqywq = true;
               }

               if (var3 > 0.08 && var6.blngxaskrwxjwfqqywq) {
                  var6.bbpjhuadtnoclrqdqkh = false;
                  var6.blngxaskrwxjwfqqywq = false;
               }

               var6.bxsyvmfjhjsqldjnpmq = var3 > 0.02;
            } else {
               var6.bxsyvmfjhjsqldjnpmq = false;
            }
         }
      }
   }

   public void benumylyzzmtucdkghr(Iterable<?> var1) {
      IdentityHashMap var2 = new IdentityHashMap();

      for (Object var4 : var1) {
         var2.put(var4, Boolean.TRUE);
      }

      this.bvbwairyrfskpwhjoci.keySet().removeIf(var1x -> !var2.containsKey(var1x));
   }

   private boolean bwsrjvjsfweibunzlcu(int var1) {
      Object var2 = null;
      int var3 = Integer.MAX_VALUE;

      for (Entry var5 : this.bvbwairyrfskpwhjoci.entrySet()) {
         int var6 = ((bsuyzaoqwgswiuksfin.bkctflqpmnptkckehdv)var5.getValue()).barfmcuplrgzblqvtgl;
         if ((long)var1 - var6 > 20L && var6 < var3) {
            var2 = var5.getKey();
            var3 = var6;
         }
      }

      if (var2 == null) {
         return false;
      } else {
         this.bvbwairyrfskpwhjoci.remove(var2);
         return true;
      }
   }

   public boolean bhchzcpptyvoksmewkr(Object var1, int var2) {
      bsuyzaoqwgswiuksfin.bkctflqpmnptkckehdv var3 = (bsuyzaoqwgswiuksfin.bkctflqpmnptkckehdv)this.bvbwairyrfskpwhjoci.get(var1);
      return this.brtrqdjaojhkiehriqq != null
         && this.bqvfnbleutdmpguxhqn != null
         && var2 == this.bwifmgrvlwuvclayism
         && var3 != null
         && var3.bwifmgrvlwuvclayism == var2
         && var3.bxsyvmfjhjsqldjnpmq
         && !var3.bbpjhuadtnoclrqdqkh;
   }

   public boolean btktsyzjpevueiiqpxe(Object var1, int var2) {
      if (!this.bhchzcpptyvoksmewkr(var1, var2)) {
         return false;
      } else {
         ((bsuyzaoqwgswiuksfin.bkctflqpmnptkckehdv)this.bvbwairyrfskpwhjoci.get(var1)).bbpjhuadtnoclrqdqkh = true;
         return true;
      }
   }

   private static final class bkctflqpmnptkckehdv {
      private int bwifmgrvlwuvclayism;
      private int barfmcuplrgzblqvtgl;
      private boolean bxsyvmfjhjsqldjnpmq;
      private boolean blngxaskrwxjwfqqywq;
      private boolean bbpjhuadtnoclrqdqkh;
   }
}
