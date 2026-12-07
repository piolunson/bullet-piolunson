package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class bttayomqqdisfawluxa {
   private bttayomqqdisfawluxa() {
   }

   public static bttayomqqdisfawluxa.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      Map<String, Integer> var0, Map<String, Integer> var1, Map<String, Integer> var2, boolean var3
   ) {
      ArrayList var4 = new ArrayList();

      for (Entry var6 : var0.entrySet()) {
         if (var6.getValue() != null && (Integer)var6.getValue() > 0) {
            var4.add(
               new bttayomqqdisfawluxa.bkctflqpmnptkckehdv(
                  (String)var6.getKey(),
                  (Integer)var6.getValue(),
                  bkctflqpmnptkckehdv(var1, (String)var6.getKey()),
                  bkctflqpmnptkckehdv(var2, (String)var6.getKey())
               )
            );
         }
      }

      Comparator var7 = Comparator.comparing(bttayomqqdisfawluxa.bkctflqpmnptkckehdv::item);
      if (var3) {
         var7 = Comparator.comparing(bttayomqqdisfawluxa.bkctflqpmnptkckehdv::ready).thenComparing(var7);
      }

      var4.sort(var7);
      return new bttayomqqdisfawluxa.benumylyzzmtucdkghr(var4, (int)var4.stream().filter(bttayomqqdisfawluxa.bkctflqpmnptkckehdv::ready).count());
   }

   public static void bkctflqpmnptkckehdv(Map<String, Integer> var0, String var1, int var2) {
      if (var1 != null && var2 > 0) {
         var0.merge(var1, var2, bttayomqqdisfawluxa::brxpnmzptdkxjeztnus);
      }
   }

   private static int bkctflqpmnptkckehdv(Map<String, Integer> var0, String var1) {
      Integer var2 = (Integer)var0.get(var1);
      return var2 == null ? 0 : Math.max(0, var2);
   }

   private static int brxpnmzptdkxjeztnus(int var0, int var1) {
      return (int)Math.min(2147483647L, (long)var0 + var1);
   }

   public record benumylyzzmtucdkghr(List<bttayomqqdisfawluxa.bkctflqpmnptkckehdv> rows, int complete) {
      public benumylyzzmtucdkghr(List<bttayomqqdisfawluxa.bkctflqpmnptkckehdv> rows, int complete) {
         rows = List.copyOf(rows);
         this.rows = rows;
         this.complete = complete;
      }

      public boolean ready() {
         return !this.rows.isEmpty() && this.complete == this.rows.size();
      }
   }

   public record bkctflqpmnptkckehdv(String item, int needed, int inventory, int packed) {
      public int available() {
         return bttayomqqdisfawluxa.brxpnmzptdkxjeztnus(this.inventory, this.packed);
      }

      public int missing() {
         return Math.max(0, this.needed - this.available());
      }

      public boolean ready() {
         return this.available() >= this.needed;
      }
   }
}
