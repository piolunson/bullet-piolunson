package com.bulletclient.client.util;

import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.UnaryOperator;
import net.minecraft.class_1799;
import net.minecraft.class_2649;
import net.minecraft.class_2653;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_9835;

public final class bmzoigbiecumonpxmfm {
   private static final bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv<class_1799> bnbaetjyufofjjgbsrg = new bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv<>(
      class_1799::method_7972, class_1799::method_7973
   );

   public static boolean bkctflqpmnptkckehdv(Object var0, Object var1, long var2, int var4, class_1799 var5) {
      class_310 var6 = class_310.method_1551();
      if (var6 == null) {
         return false;
      } else {
         class_634 var7 = var6.method_1562();
         return benumylyzzmtucdkghr(var6, var7)
            && var6.field_1724 == var0
            && var6.field_1687 == var1
            && bnbaetjyufofjjgbsrg.bkctflqpmnptkckehdv(var0, var1, var7, var2, var4, var5);
      }
   }

   private bmzoigbiecumonpxmfm() {
   }

   public static long befdkyxdvwlsgqbwruu(Object var0, Object var1) {
      class_310 var2 = class_310.method_1551();
      class_634 var3 = var2.method_1562();
      return benumylyzzmtucdkghr(var2, var3) && var2.field_1724 == var0 && var2.field_1687 == var1
         ? bnbaetjyufofjjgbsrg.bgqurtxjxahwllrsdlj(var0, var1, var3)
         : -1L;
   }

   public static boolean bkctflqpmnptkckehdv(Object var0, Object var1, long var2, int var4, class_1799 var5, int var6, class_1799 var7) {
      class_310 var8 = class_310.method_1551();
      class_634 var9 = var8.method_1562();
      return benumylyzzmtucdkghr(var8, var9)
         && var8.field_1724 == var0
         && var8.field_1687 == var1
         && bnbaetjyufofjjgbsrg.bkctflqpmnptkckehdv(var0, var1, var9, var2, var4, var5, var6, var7);
   }

   public static void bkctflqpmnptkckehdv(class_634 var0, class_2649 var1) {
      class_310 var2 = class_310.method_1551();
      if (benumylyzzmtucdkghr(var2, var0) && var1 != null) {
         bnbaetjyufofjjgbsrg.bkctflqpmnptkckehdv(
            var2.field_1724, var2.field_1687, var2.method_1562(), var0, var0.method_2890(), var1.comp_3837(), var1.comp_3839()
         );
      }
   }

   public static void bkctflqpmnptkckehdv(class_634 var0, class_2653 var1) {
      class_310 var2 = class_310.method_1551();
      if (benumylyzzmtucdkghr(var2, var0) && var1 != null) {
         bnbaetjyufofjjgbsrg.bkctflqpmnptkckehdv(
            var2.field_1724, var2.field_1687, var2.method_1562(), var0, var0.method_2890(), var1.method_11452(), var1.method_11450(), var1.method_11449()
         );
      }
   }

   public static void bkctflqpmnptkckehdv(class_634 var0, class_9835 var1) {
      class_310 var2 = class_310.method_1551();
      if (benumylyzzmtucdkghr(var2, var0) && var1 != null) {
         bnbaetjyufofjjgbsrg.bkctflqpmnptkckehdv(
            var2.field_1724, var2.field_1687, var2.method_1562(), var0, var0.method_2890(), var1.comp_2891(), var1.comp_2892()
         );
      }
   }

   private static boolean benumylyzzmtucdkghr(class_310 var0, class_634 var1) {
      return var1 != null
         && var0.method_18854()
         && var0.field_1724 != null
         && var0.field_1687 != null
         && var0.field_1724.method_73183() == var0.field_1687
         && var0.method_1562() == var1
         && var1.method_2890() == var0.field_1687;
   }

   static final class bkctflqpmnptkckehdv<T> {
      private static final int bidjcuenubdrwcfsvlh = 46;
      private final UnaryOperator<T> btkaiiwbjzwgxepkskh;
      private final BiPredicate<T, T> bwjkwpdojlbvsicfvno;
      private final Object[] brayfvbnecoeazjggmo = new Object[46];
      private final long[] bagivjquppgdlmezlme = new long[46];
      private WeakReference<Object> bjtgrphmdmpaqhqsatn = new WeakReference(null);
      private WeakReference<Object> biqtdcbtsmqhuyqqlhv = new WeakReference(null);
      private WeakReference<Object> baalaavsmtlpzugkzmm = new WeakReference(null);
      private long revision;
      private long bklrnzljktegqidockd;
      private boolean exhausted;

      boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, long var4, int var6, T var7) {
         return !this.exhausted
            && this.btaomodwytqnozbssan(var1, var2, var3)
            && var4 >= this.bklrnzljktegqidockd
            && var4 <= this.revision
            && boorjxxdnozvezwwcah(var6)
            && var7 != null
            && this.bagivjquppgdlmezlme[var6] > var4
            && this.bwjkwpdojlbvsicfvno.test(this.bytimnvlaavncqdpmdv(var6), var7);
      }

      bkctflqpmnptkckehdv(UnaryOperator<T> var1, BiPredicate<T, T> var2) {
         this.btkaiiwbjzwgxepkskh = var1;
         this.bwjkwpdojlbvsicfvno = var2;
      }

      long bgqurtxjxahwllrsdlj(Object var1, Object var2, Object var3) {
         return this.bobwzwehhhdsnmvhjhg(var1, var2, var3) ? this.revision : -1L;
      }

      boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, Object var4, Object var5, int var6, int var7, T var8) {
         if (var6 != 0 || !boorjxxdnozvezwwcah(var7) || var8 == null || !bkctflqpmnptkckehdv(var1, var2, var3, var4, var5)) {
            return false;
         } else {
            return !this.bobwzwehhhdsnmvhjhg(var1, var2, var3) ? false : this.bkctflqpmnptkckehdv(var7, (T)var8);
         }
      }

      boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, Object var4, Object var5, int var6, List<T> var7) {
         if (var6 == 0 && var7 != null && bkctflqpmnptkckehdv(var1, var2, var3, var4, var5)) {
            if (!this.bobwzwehhhdsnmvhjhg(var1, var2, var3)) {
               return false;
            } else {
               for (int var8 = 0; var8 < Math.min(46, var7.size()); var8++) {
                  Object var9 = var7.get(var8);
                  if (var9 != null && !this.bkctflqpmnptkckehdv(var8, (T)var9)) {
                     return false;
                  }
               }

               return true;
            }
         } else {
            return false;
         }
      }

      boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, Object var4, Object var5, int var6, T var7) {
         return this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, 0, bvzgyzjmcuzfmfsvxpr(var6), (T)var7);
      }

      boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, long var4, int var6, T var7, int var8, T var9) {
         return !this.exhausted
            && this.btaomodwytqnozbssan(var1, var2, var3)
            && var4 >= this.bklrnzljktegqidockd
            && var4 <= this.revision
            && boorjxxdnozvezwwcah(var6)
            && boorjxxdnozvezwwcah(var8)
            && var6 != var8
            && var7 != null
            && var9 != null
            && this.bagivjquppgdlmezlme[var6] > var4
            && this.bagivjquppgdlmezlme[var8] > var4
            && this.bwjkwpdojlbvsicfvno.test(this.bytimnvlaavncqdpmdv(var6), var7)
            && this.bwjkwpdojlbvsicfvno.test(this.bytimnvlaavncqdpmdv(var8), var9);
      }

      int bybpwosmqmwbuhwlnhk() {
         int var1 = 0;

         for (Object var5 : this.brayfvbnecoeazjggmo) {
            if (var5 != null) {
               var1++;
            }
         }

         return var1;
      }

      static int bvzgyzjmcuzfmfsvxpr(int var0) {
         if (var0 >= 0 && var0 <= 8) {
            return var0 + 36;
         } else if (var0 >= 9 && var0 <= 35) {
            return var0;
         } else {
            return var0 == 40 ? 45 : -1;
         }
      }

      private boolean bobwzwehhhdsnmvhjhg(Object var1, Object var2, Object var3) {
         if (!this.exhausted && var1 != null && var2 != null && var3 != null) {
            if (!this.btaomodwytqnozbssan(var1, var2, var3)) {
               if (!this.bzhfsndpilievxlatsf()) {
                  return false;
               }

               this.bjtgrphmdmpaqhqsatn = new WeakReference(var1);
               this.biqtdcbtsmqhuyqqlhv = new WeakReference(var2);
               this.baalaavsmtlpzugkzmm = new WeakReference(var3);
               this.bklrnzljktegqidockd = this.revision;
               Arrays.fill(this.brayfvbnecoeazjggmo, null);
               Arrays.fill(this.bagivjquppgdlmezlme, 0L);
            }

            return true;
         } else {
            return false;
         }
      }

      private boolean btaomodwytqnozbssan(Object var1, Object var2, Object var3) {
         return var1 != null
            && var2 != null
            && var3 != null
            && this.bjtgrphmdmpaqhqsatn.get() == var1
            && this.biqtdcbtsmqhuyqqlhv.get() == var2
            && this.baalaavsmtlpzugkzmm.get() == var3;
      }

      private static boolean bkctflqpmnptkckehdv(Object var0, Object var1, Object var2, Object var3, Object var4) {
         return var0 != null && var1 != null && var2 != null && var2 == var3 && var1 == var4;
      }

      private boolean bkctflqpmnptkckehdv(int var1, T var2) {
         Object var3 = this.btkaiiwbjzwgxepkskh.apply(var2);
         if (var3 != null && this.bzhfsndpilievxlatsf()) {
            this.brayfvbnecoeazjggmo[var1] = var3;
            this.bagivjquppgdlmezlme[var1] = this.revision;
            return true;
         } else {
            return false;
         }
      }

      private boolean bzhfsndpilievxlatsf() {
         if (this.revision == Long.MAX_VALUE) {
            this.exhausted = true;
            Arrays.fill(this.brayfvbnecoeazjggmo, null);
            Arrays.fill(this.bagivjquppgdlmezlme, 0L);
            return false;
         } else {
            this.revision++;
            return true;
         }
      }

      private T bytimnvlaavncqdpmdv(int var1) {
         return (T)this.brayfvbnecoeazjggmo[var1];
      }

      private static boolean boorjxxdnozvezwwcah(int var0) {
         return var0 >= 0 && var0 < 46;
      }
   }
}
