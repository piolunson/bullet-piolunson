package com.bulletclient.client.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;

public final class bxlraztmllphwtpnrkh<T> {
   private final Predicate<T> bynvrtiqprjypjttryq;
   private final Predicate<T> bqgwcetcriotcwpjdgz;
   private final Function<T, List<T>> byvqpadjgyrsxhksdiy;
   private final int bfrqozurgqkdtlbanrj;
   private final int bkfukyjlrjzhfszakcl;
   private final ArrayDeque<T> bnyrdzibhzwvomaqjfg = new ArrayDeque();
   private final Map<T, T> bockzwziekbfoatzdoi = new HashMap();
   private final Map<T, Integer> bhaauwbttizrgqtfpye = new HashMap();
   private final Set<T> bqgmjcbtwhuhabuwdxc = new HashSet();
   private bxlraztmllphwtpnrkh.bkctflqpmnptkckehdv bcohmjnuywzyfklymxc = bxlraztmllphwtpnrkh.bkctflqpmnptkckehdv.SEARCHING;
   private List<T> bvlkcgwtvzrfxwaxgyg = List.of();
   private int bfowtxycvcmxowirvga;
   private boolean bweqtywyxyyrnnaxjyi;

   public bxlraztmllphwtpnrkh(List<T> var1, Predicate<T> var2, Predicate<T> var3, Function<T, List<T>> var4, int var5, int var6) {
      if (var5 >= 1 && var5 <= 32 && var6 >= 1 && var6 <= 32768) {
         this.bynvrtiqprjypjttryq = var2;
         this.bqgwcetcriotcwpjdgz = var3;
         this.byvqpadjgyrsxhksdiy = var4;
         this.bfrqozurgqkdtlbanrj = var5;
         this.bkfukyjlrjzhfszakcl = var6;

         for (Object var8 : var1) {
            if (var2.test(var8) && !this.bqgmjcbtwhuhabuwdxc.contains(var8)) {
               if (this.bqgmjcbtwhuhabuwdxc.size() >= var6) {
                  this.bweqtywyxyyrnnaxjyi = true;
               } else {
                  this.bqgmjcbtwhuhabuwdxc.add(var8);
                  this.bhaauwbttizrgqtfpye.put(var8, 1);
                  this.bnyrdzibhzwvomaqjfg.add(var8);
               }
            }
         }
      } else {
         throw new IllegalArgumentException("Invalid support-search bounds");
      }
   }

   public bxlraztmllphwtpnrkh.bkctflqpmnptkckehdv bstanxjapjwmvqeufmk(int var1) {
      if (var1 < 1 || var1 > 1024) {
         throw new IllegalArgumentException("Invalid support-search slice");
      } else if (this.bcohmjnuywzyfklymxc != bxlraztmllphwtpnrkh.bkctflqpmnptkckehdv.SEARCHING) {
         return this.bcohmjnuywzyfklymxc;
      } else {
         for (int var2 = 0; var2 < var1 && !this.bnyrdzibhzwvomaqjfg.isEmpty(); var2++) {
            Object var3 = this.bnyrdzibhzwvomaqjfg.remove();
            this.bfowtxycvcmxowirvga++;
            if (this.bynvrtiqprjypjttryq.test(var3)) {
               if (this.bqgwcetcriotcwpjdgz.test(var3)) {
                  ArrayList var4 = new ArrayList();

                  for (Object var5 = var3; var5 != null; var5 = this.bockzwziekbfoatzdoi.get(var5)) {
                     var4.add(var5);
                  }

                  if (var4.stream().allMatch(this.bynvrtiqprjypjttryq)) {
                     this.bvlkcgwtvzrfxwaxgyg = List.copyOf(var4);
                     return this.bcohmjnuywzyfklymxc = bxlraztmllphwtpnrkh.bkctflqpmnptkckehdv.FOUND;
                  }
               }

               if ((Integer)this.bhaauwbttizrgqtfpye.get(var3) < this.bfrqozurgqkdtlbanrj) {
                  for (Object var7 : (List)this.byvqpadjgyrsxhksdiy.apply(var3)) {
                     if (!this.bqgmjcbtwhuhabuwdxc.contains(var7) && this.bynvrtiqprjypjttryq.test(var7)) {
                        if (this.bqgmjcbtwhuhabuwdxc.size() >= this.bkfukyjlrjzhfszakcl) {
                           this.bweqtywyxyyrnnaxjyi = true;
                        } else {
                           this.bqgmjcbtwhuhabuwdxc.add(var7);
                           this.bhaauwbttizrgqtfpye.put(var7, (Integer)this.bhaauwbttizrgqtfpye.get(var3) + 1);
                           this.bockzwziekbfoatzdoi.put(var7, var3);
                           this.bnyrdzibhzwvomaqjfg.add(var7);
                        }
                     }
                  }
               }
            }
         }

         if (this.bnyrdzibhzwvomaqjfg.isEmpty()) {
            this.bcohmjnuywzyfklymxc = this.bweqtywyxyyrnnaxjyi
               ? bxlraztmllphwtpnrkh.bkctflqpmnptkckehdv.LIMIT
               : bxlraztmllphwtpnrkh.bkctflqpmnptkckehdv.NO_PATH;
         }

         return this.bcohmjnuywzyfklymxc;
      }
   }

   public List<T> path() {
      return this.bvlkcgwtvzrfxwaxgyg;
   }

   public int byjtitamkwqlzdecxtx() {
      return this.bfowtxycvcmxowirvga;
   }

   public static enum bkctflqpmnptkckehdv {
      SEARCHING,
      FOUND,
      NO_PATH,
      LIMIT;
   }
}
