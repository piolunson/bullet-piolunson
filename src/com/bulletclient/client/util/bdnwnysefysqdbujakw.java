package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.class_9922;
import net.minecraft.class_9924;

public final class bdnwnysefysqdbujakw implements class_9922, AutoCloseable {
   private final class_9922 bkteervwxwismqrmsad;
   private final Map<Object, Runnable> bhaorhbbwmkjznqvfkz = new IdentityHashMap();

   public bdnwnysefysqdbujakw(class_9922 var1) {
      this.bkteervwxwismqrmsad = var1;
   }

   public <T> T method_61948(class_9924<T> var1) {
      Object var2 = this.bkteervwxwismqrmsad.method_61948(var1);
      this.bhaorhbbwmkjznqvfkz.put(var2, (Runnable)() -> this.bkteervwxwismqrmsad.method_61949(var1, var2));
      return (T)var2;
   }

   public <T> void method_61949(class_9924<T> var1, T var2) {
      this.bhaorhbbwmkjznqvfkz.remove(var2);
      this.bkteervwxwismqrmsad.method_61949(var1, var2);
   }

   public void close() {
      ArrayList var1 = new ArrayList(this.bhaorhbbwmkjznqvfkz.values());
      this.bhaorhbbwmkjznqvfkz.clear();
      RuntimeException var2 = null;

      for (Runnable var4 : var1) {
         try {
            var4.run();
         } catch (RuntimeException var6) {
            if (var2 == null) {
               var2 = var6;
            } else {
               var2.addSuppressed(var6);
            }
         }
      }

      if (var2 != null) {
         throw var2;
      }
   }
}
