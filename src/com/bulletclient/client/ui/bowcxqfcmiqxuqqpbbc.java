package com.bulletclient.client.ui;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

public final class bowcxqfcmiqxuqqpbbc {
   private static final ThreadLocal<Float> byiwoinowafeuslrkxp = ThreadLocal.withInitial(() -> 1.0F);
   private static final Map<Object, Float> bcgraphgmnsnwhkaxob = Collections.synchronizedMap(new WeakHashMap());

   private bowcxqfcmiqxuqqpbbc() {
   }

   public static void bkctflqpmnptkckehdv(float var0, Runnable var1) {
      float var2 = (Float)byiwoinowafeuslrkxp.get();
      float var3 = var2 * befdkyxdvwlsgqbwruu.bqvfnbleutdmpguxhqn(var0);
      if (!(var3 <= 0.0F)) {
         byiwoinowafeuslrkxp.set(var3);

         try {
            var1.run();
         } finally {
            if (var2 == 1.0F) {
               byiwoinowafeuslrkxp.remove();
            } else {
               byiwoinowafeuslrkxp.set(var2);
            }
         }
      }
   }

   public static void biwzzcptwarlwsbpttu(Object var0) {
      float var1 = (Float)byiwoinowafeuslrkxp.get();
      if (var0 != null && var1 < 1.0F) {
         bcgraphgmnsnwhkaxob.put(var0, var1);
      }
   }

   public static int bgwhwihbukxgcmfkmlw(Object var0, int var1) {
      Float var2 = (Float)bcgraphgmnsnwhkaxob.remove(var0);
      if (var2 == null) {
         return var1;
      } else {
         int var3 = Math.round((var1 >>> 24) * var2);
         int var4 = Math.round((var1 >>> 16 & 0xFF) * var2);
         int var5 = Math.round((var1 >>> 8 & 0xFF) * var2);
         int var6 = Math.round((var1 & 0xFF) * var2);
         return var3 << 24 | var4 << 16 | var5 << 8 | var6;
      }
   }

   public static void bbiwmykazfvjobvykke() {
      bcgraphgmnsnwhkaxob.clear();
   }
}
