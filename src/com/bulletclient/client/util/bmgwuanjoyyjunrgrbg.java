package com.bulletclient.client.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public final class bmgwuanjoyyjunrgrbg {
   public static final bmgwuanjoyyjunrgrbg blcudhkgkfvnwanfbrd = new bmgwuanjoyyjunrgrbg();
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private long besudeemaatrifilgof;
   private final Map<Integer, bmgwuanjoyyjunrgrbg.benumylyzzmtucdkghr> bugzeynfjmalzgaxmzq = new LinkedHashMap();
   private final ArrayDeque<bmgwuanjoyyjunrgrbg.bkctflqpmnptkckehdv> bxyqeoalwboqklnfjmp = new ArrayDeque();

   public void bobwzwehhhdsnmvhjhg(Object var1, Object var2) {
      if (this.brtrqdjaojhkiehriqq != var1 || this.bqvfnbleutdmpguxhqn != var2) {
         this.brtrqdjaojhkiehriqq = var1;
         this.bqvfnbleutdmpguxhqn = var2;
         this.bugzeynfjmalzgaxmzq.clear();
         this.bxyqeoalwboqklnfjmp.clear();
      }
   }

   public void bkctflqpmnptkckehdv(Object var1, Object var2, int var3, brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var4, boolean var5, int var6) {
      this.bobwzwehhhdsnmvhjhg(var1, var2);
      if (var4 != null && var4.finite()) {
         this.bugzeynfjmalzgaxmzq.values().removeIf(var1x -> var1x.removed && var6 - var1x.updatedTick > 80);
         bmgwuanjoyyjunrgrbg.benumylyzzmtucdkghr var7 = (bmgwuanjoyyjunrgrbg.benumylyzzmtucdkghr)this.bugzeynfjmalzgaxmzq.get(var3);
         if (var7 != null || this.bugzeynfjmalzgaxmzq.size() < 64) {
            if (var7 == null || !var7.removed || var5) {
               this.bugzeynfjmalzgaxmzq.put(var3, new bmgwuanjoyyjunrgrbg.benumylyzzmtucdkghr(var3, var4, var5, var7 == null ? var6 : var7.addedTick, var6));
            }
         }
      }
   }

   public void bkctflqpmnptkckehdv(Object var1, Object var2, int var3, brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var4) {
      this.bobwzwehhhdsnmvhjhg(var1, var2);
      if (var4 != null && var4.finite()) {
         this.bxyqeoalwboqklnfjmp.addLast(new bmgwuanjoyyjunrgrbg.bkctflqpmnptkckehdv(++this.besudeemaatrifilgof, var3, var4));

         while (this.bxyqeoalwboqklnfjmp.size() > 8) {
            this.bxyqeoalwboqklnfjmp.removeFirst();
         }
      }
   }

   public long sequence() {
      return this.besudeemaatrifilgof;
   }

   public boolean btktsyzjpevueiiqpxe(Object var1, Object var2, int var3) {
      return var1 == this.brtrqdjaojhkiehriqq && var2 == this.bqvfnbleutdmpguxhqn && this.bugzeynfjmalzgaxmzq.containsKey(var3);
   }

   public List<bmgwuanjoyyjunrgrbg.benumylyzzmtucdkghr> bhbkbpwqletbwrkclih() {
      return List.copyOf(this.bugzeynfjmalzgaxmzq.values());
   }

   public List<bmgwuanjoyyjunrgrbg.bkctflqpmnptkckehdv> bcwlpylawpxmbbjmlyn() {
      return new ArrayList(this.bxyqeoalwboqklnfjmp);
   }

   public boolean bzqdoynecgbohosdqbm() {
      return this.bugzeynfjmalzgaxmzq.values().stream().anyMatch(var0 -> !var0.removed);
   }

   public record benumylyzzmtucdkghr(int id, brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq position, boolean removed, int addedTick, int updatedTick) {
   }

   public static final class bfxqezogxjgsojjjzvw {
      private Object brtrqdjaojhkiehriqq;
      private Object bqvfnbleutdmpguxhqn;
      private Set<Integer> bhwpnpzsoiawsfontwu = Set.of();
      private int beuvdldihigiisxlwzs;
      private long bgiqrbctbyihbljvzjm;
      private Integer byhadvbzjvbeczzfydm;
      private boolean bbyqkpbgykuxfyclqxa;

      public void bkctflqpmnptkckehdv(Object var1, Object var2, int var3, bmgwuanjoyyjunrgrbg var4) {
         this.brtrqdjaojhkiehriqq = var1;
         this.bqvfnbleutdmpguxhqn = var2;
         this.beuvdldihigiisxlwzs = var3;
         this.bgiqrbctbyihbljvzjm = var4.besudeemaatrifilgof;
         this.bhwpnpzsoiawsfontwu = (Set<Integer>)var4.bugzeynfjmalzgaxmzq
            .values()
            .stream()
            .map(bmgwuanjoyyjunrgrbg.benumylyzzmtucdkghr::id)
            .collect(Collectors.toUnmodifiableSet());
         this.byhadvbzjvbeczzfydm = null;
         this.bbyqkpbgykuxfyclqxa = true;
      }

      public boolean active() {
         return this.bbyqkpbgykuxfyclqxa;
      }

      public int bfpnkqqyjwpoobfuafa() {
         return this.beuvdldihigiisxlwzs;
      }

      public void bupjcdexpmkvgzzrtxp() {
         this.bbyqkpbgykuxfyclqxa = false;
         this.byhadvbzjvbeczzfydm = null;
         this.bhwpnpzsoiawsfontwu = Set.of();
         this.brtrqdjaojhkiehriqq = null;
         this.bqvfnbleutdmpguxhqn = null;
      }

      public boolean benumylyzzmtucdkghr(Object var1, Object var2, int var3, bmgwuanjoyyjunrgrbg var4) {
         if (!this.bbyqkpbgykuxfyclqxa) {
            return false;
         } else if (var1 != this.brtrqdjaojhkiehriqq || var2 != this.bqvfnbleutdmpguxhqn || var3 < this.beuvdldihigiisxlwzs) {
            this.bupjcdexpmkvgzzrtxp();
            return false;
         } else if (var4.brtrqdjaojhkiehriqq == var1 && var4.bqvfnbleutdmpguxhqn == var2) {
            if (this.byhadvbzjvbeczzfydm == null) {
               for (bmgwuanjoyyjunrgrbg.benumylyzzmtucdkghr var6 : var4.bugzeynfjmalzgaxmzq.values()) {
                  if (!this.bhwpnpzsoiawsfontwu.contains(var6.id) && var6.addedTick >= this.beuvdldihigiisxlwzs && var6.addedTick <= var3) {
                     this.byhadvbzjvbeczzfydm = var6.id;
                     break;
                  }
               }
            }

            bmgwuanjoyyjunrgrbg.benumylyzzmtucdkghr var8 = this.byhadvbzjvbeczzfydm == null
               ? null
               : (bmgwuanjoyyjunrgrbg.benumylyzzmtucdkghr)var4.bugzeynfjmalzgaxmzq.get(this.byhadvbzjvbeczzfydm);
            if (var8 != null && var8.removed && var3 - var8.updatedTick >= 2) {
               for (bmgwuanjoyyjunrgrbg.bkctflqpmnptkckehdv var7 : var4.bxyqeoalwboqklnfjmp) {
                  if (var7.sequence > this.bgiqrbctbyihbljvzjm
                     && var7.tick >= this.beuvdldihigiisxlwzs
                     && var7.tick <= var3
                     && Math.abs(var7.tick - var8.updatedTick) <= 4
                     && var7.position.subtract(var8.position).length() <= 3.0) {
                     this.bupjcdexpmkvgzzrtxp();
                     return true;
                  }
               }

               return false;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   public record bkctflqpmnptkckehdv(long sequence, int tick, brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq position) {
   }
}
