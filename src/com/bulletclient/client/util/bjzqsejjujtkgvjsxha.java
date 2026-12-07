package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Predicate;

public final class bjzqsejjujtkgvjsxha<T> {
   private final List<T> bcnnevwduvuiehvvmvm = new ArrayList();
   private final LinkedHashMap<Long, AutoCloseable> bmofzhzksfiqyofboow = new LinkedHashMap();
   private long bhchzcpptyvoksmewkr;
   private long botfartlyboypfbizfo;
   private boolean bxdnvlatwcublwtoxbg;
   private final Set<Long> bcatitbpnadojayqtyz = new HashSet();

   public synchronized long generation() {
      return this.bhchzcpptyvoksmewkr;
   }

   public synchronized boolean blfcawwgtidgmjwyenk() {
      return this.bxdnvlatwcublwtoxbg;
   }

   public synchronized boolean bizabzxhlulkifglzyv(long var1) {
      return !this.bxdnvlatwcublwtoxbg && this.bhchzcpptyvoksmewkr == var1;
   }

   public synchronized int bkmphrgfrwafqgoxtzp() {
      return this.bcnnevwduvuiehvvmvm.size();
   }

   public void bkctflqpmnptkckehdv(Collection<T> var1, Predicate<T> var2, BiConsumer<List<T>, Long> var3) {
      long var4;
      synchronized (this) {
         if (this.bxdnvlatwcublwtoxbg) {
            return;
         }

         var4 = this.bhchzcpptyvoksmewkr;
      }

      ArrayList var6 = new ArrayList();

      for (Object var8 : var1) {
         if (var2.test(var8)) {
            var6.add(var8);
         }
      }

      List var23 = Collections.unmodifiableList(var6);
      synchronized (this) {
         if (!this.bizabzxhlulkifglzyv(var4)) {
            return;
         }

         this.bcnnevwduvuiehvvmvm.clear();
         this.bcnnevwduvuiehvvmvm.addAll(var6);
      }

      try {
         var3.accept(var23, var4);
      } finally {
         synchronized (this) {
            if (this.bhchzcpptyvoksmewkr == var4) {
               this.bcnnevwduvuiehvvmvm.clear();
            }
         }
      }
   }

   public Runnable btaomodwytqnozbssan(Runnable var1) {
      Objects.requireNonNull(var1);
      long var2;
      synchronized (this) {
         if (this.bxdnvlatwcublwtoxbg) {
            throw new IllegalStateException("Session reset is in progress.");
         }

         var2 = this.bhchzcpptyvoksmewkr;
      }

      return () -> {
         if (this.bizabzxhlulkifglzyv(var2)) {
            var1.run();
         }
      };
   }

   public AutoCloseable bfxqezogxjgsojjjzvw(AutoCloseable var1) {
      Objects.requireNonNull(var1);
      long var2;
      synchronized (this) {
         var2 = ++this.botfartlyboypfbizfo;
         this.bmofzhzksfiqyofboow.put(var2, var1);
         if (!this.bxdnvlatwcublwtoxbg) {
            return () -> this.bmcblrgjpntwwfbjydt(var2);
         }
      }

      try {
         this.bmcblrgjpntwwfbjydt(var2);
      } catch (Exception var6) {
         throw new IllegalStateException("Late session listener could not detach.", var6);
      }

      throw new IllegalStateException("Session reset is in progress.");
   }

   private boolean bmcblrgjpntwwfbjydt(long var1) throws Exception {
      AutoCloseable var3;
      synchronized (this) {
         var3 = (AutoCloseable)this.bmofzhzksfiqyofboow.get(var1);
         if (var3 == null) {
            return true;
         }

         if (!this.bcatitbpnadojayqtyz.add(var1)) {
            return false;
         }
      }

      boolean var4;
      try {
         var3.close();
         synchronized (this) {
            this.bmofzhzksfiqyofboow.remove(var1, var3);
         }

         var4 = true;
      } finally {
         synchronized (this) {
            this.bcatitbpnadojayqtyz.remove(var1);
         }
      }

      return var4;
   }

   public synchronized long bcjowjuvrupoexaqfuy() {
      if (!this.bxdnvlatwcublwtoxbg) {
         this.bxdnvlatwcublwtoxbg = true;
         this.bhchzcpptyvoksmewkr++;
      }

      this.bcnnevwduvuiehvvmvm.clear();
      return this.bhchzcpptyvoksmewkr;
   }

   public bjzqsejjujtkgvjsxha.bkctflqpmnptkckehdv bqfdsmprmqgcgbtqbnr() {
      ArrayList var1;
      synchronized (this) {
         if (!this.bxdnvlatwcublwtoxbg) {
            throw new IllegalStateException("Close the session gate before detaching listeners.");
         }

         var1 = new ArrayList(this.bmofzhzksfiqyofboow.keySet());
      }

      int var2 = 0;
      int var3 = 0;

      for (int var4 = var1.size() - 1; var4 >= 0; var4--) {
         try {
            if (this.bmcblrgjpntwwfbjydt((Long)var1.get(var4))) {
               var2++;
            } else {
               var3++;
            }
         } catch (Exception var8) {
            var3++;
         }
      }

      synchronized (this) {
         return new bjzqsejjujtkgvjsxha.bkctflqpmnptkckehdv(var2, Math.max(var3, this.bmofzhzksfiqyofboow.size()));
      }
   }

   public synchronized int bobizisocmaoizclpec(long var1) {
      if (this.bxdnvlatwcublwtoxbg && var1 == this.bhchzcpptyvoksmewkr) {
         this.bcnnevwduvuiehvvmvm.clear();
         this.bxdnvlatwcublwtoxbg = false;
         return this.bmofzhzksfiqyofboow.size();
      } else {
         throw new IllegalStateException("Stale session reset completion.");
      }
   }

   public record bkctflqpmnptkckehdv(int closed, int failed) {
   }
}
