package com.bulletclient.client.util;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.function.BooleanSupplier;

public final class bfagnvyzusedcvvwpho {
   private static final Set<bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv> blzpwireanvopuqvxim = Collections.newSetFromMap(new IdentityHashMap());
   private static final ThreadLocal<bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv> bscvtrmmevneoyhfyzn = new ThreadLocal();

   private bfagnvyzusedcvvwpho() {
   }

   public static synchronized bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(Object var0, Object var1, long var2, int var4) {
      if (var0 != null && var1 != null && bscvtrmmevneoyhfyzn.get() == null) {
         blzpwireanvopuqvxim.removeIf(var2x -> var2x.bgypgguszoglmaxfciz != var0 || var2x.bdlvnavonuxxjjyvste != var1);
         if (blzpwireanvopuqvxim.size() >= 16) {
            return null;
         } else {
            bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var5 = new bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv(var0, var1, var2, var4);
            blzpwireanvopuqvxim.add(var5);
            bscvtrmmevneoyhfyzn.set(var5);
            return var5;
         }
      } else {
         return null;
      }
   }

   public static synchronized bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      Object var0, Object var1, int var2, boolean var3, BooleanSupplier var4, BooleanSupplier var5
   ) {
      if (var2 >= 0 && var4 != null && var5 != null) {
         bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var6 = bfxqezogxjgsojjjzvw(var0, var1, 0L, -1);
         if (var6 != null) {
            var6.hand = var2;
            var6.brvrxfyzerywszurubt = var3;
            var6.bahxsxwvpsptwyafbni = var4;
            var6.bfblngpvatzjdhyjvnq = var5;
         }

         return var6;
      } else {
         return null;
      }
   }

   public static synchronized void bvvjsfohvxmiundfxqx(Object var0, int var1, int var2) {
      bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var3 = (bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv)bscvtrmmevneoyhfyzn.get();
      if (var3 != null && blzpwireanvopuqvxim.contains(var3) && var3.bdlvnavonuxxjjyvste == var0 && var3.hand == var1 && var1 >= 0 && var2 >= 0) {
         var3.bkpufrpxwwpzccclupv = Math.max(var3.bkpufrpxwwpzccclupv, var2);
      }
   }

   public static boolean bkctflqpmnptkckehdv(bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var0) {
      return var0 != null && var0.hand >= 0;
   }

   public static boolean benumylyzzmtucdkghr(bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var0) {
      return bkctflqpmnptkckehdv(var0) && var0.brvrxfyzerywszurubt;
   }

   public static boolean bfxqezogxjgsojjjzvw(bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var0) {
      return bgwhwihbukxgcmfkmlw(var0) && var0.bahxsxwvpsptwyafbni != null && var0.bahxsxwvpsptwyafbni.getAsBoolean();
   }

   public static boolean bvvjsfohvxmiundfxqx(bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var0) {
      return bgwhwihbukxgcmfkmlw(var0) && var0.bfblngpvatzjdhyjvnq != null && var0.bfblngpvatzjdhyjvnq.getAsBoolean();
   }

   public static void bsxubcxqdnuuobulofm(bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var0) {
      if (bscvtrmmevneoyhfyzn.get() == var0) {
         bscvtrmmevneoyhfyzn.remove();
      }
   }

   public static synchronized void bkctflqpmnptkckehdv(Object var0, long var1, int var3, int var4) {
      bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var5 = (bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv)bscvtrmmevneoyhfyzn.get();
      if (var5 != null
         && var5.hand < 0
         && blzpwireanvopuqvxim.contains(var5)
         && var5.bdlvnavonuxxjjyvste == var0
         && var5.bykaatwgswsbeqtnszj == var1
         && var5.bgkkwxtfavtgmwwtsla == var3
         && var4 >= 0) {
         var5.bkpufrpxwwpzccclupv = Math.max(var5.bkpufrpxwwpzccclupv, var4);
      }
   }

   public static synchronized void brtrqdjaojhkiehriqq(Object var0, Object var1, int var2) {
      for (bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var4 : blzpwireanvopuqvxim) {
         if (var4.bgypgguszoglmaxfciz == var0 && var4.bdlvnavonuxxjjyvste == var1 && var4.bkpufrpxwwpzccclupv >= 0 && var2 >= var4.bkpufrpxwwpzccclupv) {
            var4.bzfjegpmnnhptakevqa = true;
         }
      }
   }

   public static synchronized boolean bgwhwihbukxgcmfkmlw(bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var0) {
      return var0 != null && blzpwireanvopuqvxim.contains(var0) && var0.bkpufrpxwwpzccclupv >= 0;
   }

   public static synchronized boolean brtrqdjaojhkiehriqq(bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var0) {
      return bgwhwihbukxgcmfkmlw(var0) && var0.bzfjegpmnnhptakevqa;
   }

   public static synchronized void bqvfnbleutdmpguxhqn(bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv var0) {
      blzpwireanvopuqvxim.remove(var0);
      bsxubcxqdnuuobulofm(var0);
   }

   public static final class bkctflqpmnptkckehdv {
      private final Object bgypgguszoglmaxfciz;
      private final Object bdlvnavonuxxjjyvste;
      private final long bykaatwgswsbeqtnszj;
      private final int bgkkwxtfavtgmwwtsla;
      private int hand = -1;
      private boolean brvrxfyzerywszurubt;
      private BooleanSupplier bahxsxwvpsptwyafbni;
      private BooleanSupplier bfblngpvatzjdhyjvnq;
      private int bkpufrpxwwpzccclupv = -1;
      private boolean bzfjegpmnnhptakevqa;

      private bkctflqpmnptkckehdv(Object var1, Object var2, long var3, int var5) {
         this.bgypgguszoglmaxfciz = var1;
         this.bdlvnavonuxxjjyvste = var2;
         this.bykaatwgswsbeqtnszj = var3;
         this.bgkkwxtfavtgmwwtsla = var5;
      }
   }
}
