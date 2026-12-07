package com.bulletclient.client.util;

import java.util.HashSet;
import java.util.Set;
import java.util.function.IntPredicate;

public final class bxwyxoqcyrutjkuwgju {
   private Object bqvfnbleutdmpguxhqn;
   private Object brtrqdjaojhkiehriqq;
   private Object bssjifcbliuubueddkh;
   private final Set<Integer> bribjpwhqpjejcfnxdg = new HashSet();

   public void bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, boolean var4, Set<Integer> var5, IntPredicate var6) {
      if (this.bqvfnbleutdmpguxhqn != var1 || this.brtrqdjaojhkiehriqq != var2 || this.bssjifcbliuubueddkh != var3) {
         this.bribjpwhqpjejcfnxdg.clear();
      }

      this.bqvfnbleutdmpguxhqn = var1;
      this.brtrqdjaojhkiehriqq = var2;
      this.bssjifcbliuubueddkh = var3;
      if (var4 && var1 != null && var2 != null && var3 != null) {
         this.bribjpwhqpjejcfnxdg.retainAll(var5);

         for (int var8 : var5) {
            if (var6.test(var8)) {
               this.bribjpwhqpjejcfnxdg.remove(var8);
            } else {
               this.bribjpwhqpjejcfnxdg.add(var8);
            }
         }
      } else {
         this.bribjpwhqpjejcfnxdg.clear();
      }
   }

   public boolean bkctflqpmnptkckehdv(int var1, Object var2, Object var3, Object var4, boolean var5) {
      if (var5
         && var2 != null
         && var3 != null
         && var4 != null
         && this.bqvfnbleutdmpguxhqn == var2
         && this.brtrqdjaojhkiehriqq == var3
         && this.bssjifcbliuubueddkh == var4) {
         return this.bribjpwhqpjejcfnxdg.remove(var1);
      } else {
         this.bribjpwhqpjejcfnxdg.clear();
         return false;
      }
   }

   public void bduerghvnfxovuowvek(int var1, boolean var2) {
      if (var2) {
         this.bribjpwhqpjejcfnxdg.add(var1);
      } else {
         this.bribjpwhqpjejcfnxdg.clear();
      }
   }
}
