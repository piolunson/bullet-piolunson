package com.bulletclient.client.util;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.IntPredicate;

public final class bfrjxfpdxdlqrpnzfum {
   private final boolean bmwpspdeyysickhwgtq;
   private final LinkedHashMap<Integer, bqzgxoombcalwexoifg> bsbubptirlbiiyoivcg = new LinkedHashMap();
   private final Set<Integer> bpsrmvggnrwluiyextc = new LinkedHashSet();
   private boolean persistent;
   private boolean bbyqkpbgykuxfyclqxa;

   public bfrjxfpdxdlqrpnzfum(boolean var1) {
      this.bmwpspdeyysickhwgtq = var1;
   }

   public boolean active() {
      return this.bbyqkpbgykuxfyclqxa;
   }

   public boolean bqcwxljzpogeuoksewz() {
      return !this.bpsrmvggnrwluiyextc.isEmpty();
   }

   public boolean bctakwuypokyraeffrf() {
      return this.persistent;
   }

   public void bqfdzjdbqrgtldncdbv(boolean var1) {
      if (!this.bbyqkpbgykuxfyclqxa) {
         this.persistent = var1;
      }
   }

   public void bcowusaehrwlnnsyvyr(boolean var1) {
      if (!var1) {
         this.bsimfogichjilmzebpj();
      }

      this.persistent = var1;
   }

   public bfrjxfpdxdlqrpnzfum.bkctflqpmnptkckehdv benumylyzzmtucdkghr(Collection<Integer> var1) {
      bfrjxfpdxdlqrpnzfum.bkctflqpmnptkckehdv var2 = this.bsimfogichjilmzebpj();
      this.bsbubptirlbiiyoivcg.clear();

      for (Integer var4 : var1) {
         if (var4 == null) {
            throw new IllegalArgumentException("A binding key cannot be null");
         }

         bqzgxoombcalwexoifg var5 = new bqzgxoombcalwexoifg();
         var5.bsutzrurtcocubptkxt();
         this.bsbubptirlbiiyoivcg.putIfAbsent(var4, var5);
      }

      return var2;
   }

   public boolean bqvfnbleutdmpguxhqn(int var1, boolean var2, boolean var3) {
      bqzgxoombcalwexoifg var4 = (bqzgxoombcalwexoifg)this.bsbubptirlbiiyoivcg.get(var1);
      if (var4 == null) {
         return false;
      } else if (!var2 || !var3) {
         var4.bsutzrurtcocubptkxt();
         if (!var3) {
            var4.bbfqhbjjqbvdzkrkzwb();
         }

         this.bpsrmvggnrwluiyextc.remove(var1);
         return false;
      } else if (!var4.bgwhwihbukxgcmfkmlw(true, true, true)) {
         return false;
      } else {
         this.bpsrmvggnrwluiyextc.add(var1);
         return true;
      }
   }

   public void bduerghvnfxovuowvek(int var1, boolean var2) {
      bqzgxoombcalwexoifg var3 = (bqzgxoombcalwexoifg)this.bsbubptirlbiiyoivcg.get(var1);
      if (var3 != null) {
         this.bpsrmvggnrwluiyextc.remove(var1);
         if (var2) {
            var3.bxbbegmzldthrvgdavm();
         } else {
            var3.bbfqhbjjqbvdzkrkzwb();
            var3.bsutzrurtcocubptkxt();
         }
      }
   }

   public void bbfqhbjjqbvdzkrkzwb() {
      this.bpsrmvggnrwluiyextc.clear();

      for (bqzgxoombcalwexoifg var2 : this.bsbubptirlbiiyoivcg.values()) {
         var2.bbfqhbjjqbvdzkrkzwb();
         var2.bsutzrurtcocubptkxt();
      }
   }

   public bfrjxfpdxdlqrpnzfum.bkctflqpmnptkckehdv bsimfogichjilmzebpj() {
      boolean var1 = this.bbyqkpbgykuxfyclqxa;
      this.bbyqkpbgykuxfyclqxa = false;
      this.bpsrmvggnrwluiyextc.clear();

      for (bqzgxoombcalwexoifg var3 : this.bsbubptirlbiiyoivcg.values()) {
         var3.bsutzrurtcocubptkxt();
      }

      return new bfrjxfpdxdlqrpnzfum.bkctflqpmnptkckehdv(var1, this.persistent);
   }

   public bfrjxfpdxdlqrpnzfum.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(boolean var1, boolean var2, IntPredicate var3) {
      boolean var4 = this.bbyqkpbgykuxfyclqxa;
      this.bbyqkpbgykuxfyclqxa = false;
      if (!var1 || !var2) {
         this.bpsrmvggnrwluiyextc.clear();
      }

      for (Entry var6 : this.bsbubptirlbiiyoivcg.entrySet()) {
         int var7 = (Integer)var6.getKey();
         bqzgxoombcalwexoifg var8 = (bqzgxoombcalwexoifg)var6.getValue();
         boolean var9 = var2 && var3.test(var7);
         if (!var2) {
            var8.bbfqhbjjqbvdzkrkzwb();
            var8.bsutzrurtcocubptkxt();
         } else if (!var1) {
            var8.bsutzrurtcocubptkxt();
         }

         if (!var9) {
            this.bpsrmvggnrwluiyextc.remove(var7);
         }

         boolean var10 = var8.bgwhwihbukxgcmfkmlw(var1, var9, var2);
         if (var10 && (!this.bmwpspdeyysickhwgtq || this.bpsrmvggnrwluiyextc.contains(var7))) {
            this.bbyqkpbgykuxfyclqxa = true;
         }
      }

      return new bfrjxfpdxdlqrpnzfum.bkctflqpmnptkckehdv(var4 != this.bbyqkpbgykuxfyclqxa, this.persistent || this.bbyqkpbgykuxfyclqxa);
   }

   public record bkctflqpmnptkckehdv(boolean changed, boolean enabled) {
   }
}
