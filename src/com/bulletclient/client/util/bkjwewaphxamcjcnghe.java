package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;

public final class bkjwewaphxamcjcnghe {
   private static final int btzwaffzhbxsbqzxxuy = 40;
   private static final int byzefxftodsvwpilhxe = 10;
   private static final int bstnvbpwyzafjfcyeym = 100;
   private static final int bjtwcwkbfxpggzjvqva = 10;
   private static final int brfxeqkkbfcqwxbplpr = 10;
   private static final int bamfzrxvqgvljixwlus = 3;
   private final Map<UUID, String> btongioahrmhgywziqu = new HashMap();
   private final Map<UUID, Integer> bdsxokxtfmqddqofmzi = new HashMap();
   private final Map<UUID, bkjwewaphxamcjcnghe.benumylyzzmtucdkghr> bwptejlffyvyfwllxvt = new HashMap();
   private Object bhlirdpwiycwfdxdtar;
   private Object bssjifcbliuubueddkh;
   private Object bmihpyxavszgxheazpw;
   private int bydgvibbnnywdsdgjqn;
   private int bepfzrujyuztsxvtxzt;
   private int bvhzickpokoogvpgmol;
   private boolean bbyqkpbgykuxfyclqxa;

   public boolean bvgzgwrclrwtmyyzdmz(Object var1, Object var2, Object var3) {
      return var1 != null
         && var2 != null
         && var3 != null
         && this.bhlirdpwiycwfdxdtar == var1
         && this.bssjifcbliuubueddkh == var2
         && this.bmihpyxavszgxheazpw == var3;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.btongioahrmhgywziqu.clear();
      this.bdsxokxtfmqddqofmzi.clear();
      this.bwptejlffyvyfwllxvt.clear();
      this.bhlirdpwiycwfdxdtar = this.bssjifcbliuubueddkh = this.bmihpyxavszgxheazpw = null;
      this.bydgvibbnnywdsdgjqn = this.bepfzrujyuztsxvtxzt = this.bvhzickpokoogvpgmol = 0;
      this.bbyqkpbgykuxfyclqxa = false;
   }

   public List<bkjwewaphxamcjcnghe.bkctflqpmnptkckehdv> bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, UUID var4, Map<UUID, String> var5) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var5 != null) {
         if (!this.bvgzgwrclrwtmyyzdmz(var1, var2, var3)) {
            this.bobwzwehhhdsnmvhjhg();
            this.bhlirdpwiycwfdxdtar = var1;
            this.bssjifcbliuubueddkh = var2;
            this.bmihpyxavszgxheazpw = var3;
         }

         HashMap var6 = new HashMap();

         for (Entry var8 : var5.entrySet()) {
            UUID var9 = (UUID)var8.getKey();
            if (var9 != null && !var9.equals(var4)) {
               String var10 = (String)var8.getValue();
               var6.put(var9, var10 != null && !var10.isBlank() ? var10 : "Player");
            }
         }

         if (!this.bbyqkpbgykuxfyclqxa) {
            this.bepfzrujyuztsxvtxzt = this.btongioahrmhgywziqu.keySet().equals(var6.keySet()) ? this.bepfzrujyuztsxvtxzt + 1 : 0;
            this.bydgvibbnnywdsdgjqn++;
            this.btongioahrmhgywziqu.clear();
            this.btongioahrmhgywziqu.putAll(var6);
            this.bbyqkpbgykuxfyclqxa = this.bydgvibbnnywdsdgjqn >= 40 && this.bepfzrujyuztsxvtxzt >= 10 || this.bydgvibbnnywdsdgjqn >= 100;
            return List.of();
         } else {
            for (Entry var14 : var6.entrySet()) {
               UUID var16 = (UUID)var14.getKey();
               String var18 = (String)var14.getValue();
               this.bdsxokxtfmqddqofmzi.remove(var16);
               if (!this.btongioahrmhgywziqu.containsKey(var16)) {
                  this.bkctflqpmnptkckehdv(var16, true, var18);
               } else if (this.bwptejlffyvyfwllxvt.containsKey(var16)) {
                  this.bwptejlffyvyfwllxvt
                     .put(
                        var16,
                        new bkjwewaphxamcjcnghe.benumylyzzmtucdkghr(
                           ((bkjwewaphxamcjcnghe.benumylyzzmtucdkghr)this.bwptejlffyvyfwllxvt.get(var16)).entered(), var18
                        )
                     );
               }

               this.btongioahrmhgywziqu.put(var16, var18);
            }

            Iterator var12 = this.btongioahrmhgywziqu.entrySet().iterator();

            while (var12.hasNext()) {
               Entry var15 = (Entry)var12.next();
               UUID var17 = (UUID)var15.getKey();
               if (!var6.containsKey(var17)) {
                  int var19 = (Integer)this.bdsxokxtfmqddqofmzi.getOrDefault(var17, 0) + 1;
                  if (var19 < 10) {
                     this.bdsxokxtfmqddqofmzi.put(var17, var19);
                  } else {
                     this.bkctflqpmnptkckehdv(var17, false, (String)var15.getValue());
                     this.bdsxokxtfmqddqofmzi.remove(var17);
                     var12.remove();
                  }
               }
            }

            if (++this.bvhzickpokoogvpgmol < 10) {
               return List.of();
            } else {
               this.bvhzickpokoogvpgmol = 0;
               ArrayList var13 = new ArrayList(2);
               this.bkctflqpmnptkckehdv(var13, true);
               this.bkctflqpmnptkckehdv(var13, false);
               this.bwptejlffyvyfwllxvt.clear();
               return List.copyOf(var13);
            }
         }
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return List.of();
      }
   }

   private void bkctflqpmnptkckehdv(UUID var1, boolean var2, String var3) {
      bkjwewaphxamcjcnghe.benumylyzzmtucdkghr var4 = (bkjwewaphxamcjcnghe.benumylyzzmtucdkghr)this.bwptejlffyvyfwllxvt.get(var1);
      if (var4 != null && var4.entered() != var2) {
         this.bwptejlffyvyfwllxvt.remove(var1);
      } else {
         this.bwptejlffyvyfwllxvt.put(var1, new bkjwewaphxamcjcnghe.benumylyzzmtucdkghr(var2, var3));
      }
   }

   private void bkctflqpmnptkckehdv(List<bkjwewaphxamcjcnghe.bkctflqpmnptkckehdv> var1, boolean var2) {
      ArrayList var3 = new ArrayList();

      for (bkjwewaphxamcjcnghe.benumylyzzmtucdkghr var5 : this.bwptejlffyvyfwllxvt.values()) {
         if (var5.entered() == var2) {
            var3.add(var5.name());
         }
      }

      if (!var3.isEmpty()) {
         var3.sort(String::compareTo);
         var1.add(new bkjwewaphxamcjcnghe.bkctflqpmnptkckehdv(var2, var3.subList(0, Math.min(3, var3.size())), var3.size()));
      }
   }

   private record benumylyzzmtucdkghr(boolean entered, String name) {
   }

   public record bkctflqpmnptkckehdv(boolean entered, List<String> names, int total) {
      public bkctflqpmnptkckehdv(boolean entered, List<String> names, int total) {
         names = List.copyOf(names);
         this.entered = entered;
         this.names = names;
         this.total = total;
      }
   }
}
