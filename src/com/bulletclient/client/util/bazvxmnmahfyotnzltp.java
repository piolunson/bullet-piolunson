package com.bulletclient.client.util;

import java.io.IOException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

public final class bazvxmnmahfyotnzltp {
   private final Executor bcraprimlyzxqmcmpff;
   private final long bxgjrwyoshosfcicyzf;
   private final Map<Thread, bazvxmnmahfyotnzltp.bvvjsfohvxmiundfxqx> bthwstkhnmujbvzdccw = new IdentityHashMap();
   private final Map<Thread, Boolean> buwlvrqxrrcygocutod = new WeakHashMap();
   private long bgnbydvzgbkbhybepqu;

   public bazvxmnmahfyotnzltp(Executor var1) {
      this(var1, 2000L);
   }

   public bazvxmnmahfyotnzltp(Executor var1, long var2) {
      this.bcraprimlyzxqmcmpff = (Executor)Objects.requireNonNull(var1);
      if (var2 >= 1L && var2 <= 10000L) {
         this.bxgjrwyoshosfcicyzf = TimeUnit.MILLISECONDS.toNanos(var2);
      } else {
         throw new IllegalArgumentException("Invalid cleanup timeout.");
      }
   }

   public void bkctflqpmnptkckehdv(Thread var1, Supplier<Process> var2) {
      this.bkctflqpmnptkckehdv(var1, var2, null);
   }

   public void bkctflqpmnptkckehdv(Thread var1, Supplier<Process> var2, bybdmbyuaazegriicty var3) {
      if (var1 != null) {
         if (var1 == Thread.currentThread()) {
            throw new IllegalArgumentException("Cannot cancel the calling thread as an owned worker.");
         } else {
            Objects.requireNonNull(var2);
            bazvxmnmahfyotnzltp.bvvjsfohvxmiundfxqx var4;
            synchronized (this) {
               if (this.buwlvrqxrrcygocutod.containsKey(var1)) {
                  return;
               }

               var4 = (bazvxmnmahfyotnzltp.bvvjsfohvxmiundfxqx)this.bthwstkhnmujbvzdccw
                  .computeIfAbsent(var1, var1x -> new bazvxmnmahfyotnzltp.bvvjsfohvxmiundfxqx(var1x, var2));
               var4.bkctflqpmnptkckehdv(var3);
            }

            try {
               var4.bwyvngixkahbuimqnos();
            } catch (RuntimeException var7) {
            }

            var1.interrupt();
            this.bkctflqpmnptkckehdv(var4, this.bdnrnrdwtdkqmlxnxdw());
         }
      }
   }

   public void benumylyzzmtucdkghr(Thread var1, Supplier<Process> var2, bybdmbyuaazegriicty var3) {
      Objects.requireNonNull(var1);
      Objects.requireNonNull(var2);
      bazvxmnmahfyotnzltp.bvvjsfohvxmiundfxqx var4;
      synchronized (this) {
         if (this.buwlvrqxrrcygocutod.containsKey(var1)) {
            return;
         }

         bazvxmnmahfyotnzltp.bvvjsfohvxmiundfxqx var6 = (bazvxmnmahfyotnzltp.bvvjsfohvxmiundfxqx)this.bthwstkhnmujbvzdccw.get(var1);
         if (var6 != null) {
            var6.bkctflqpmnptkckehdv(var3);
            return;
         }

         var4 = new bazvxmnmahfyotnzltp.bvvjsfohvxmiundfxqx(var1, var2);
         var4.bkctflqpmnptkckehdv(var3);
         this.bthwstkhnmujbvzdccw.put(var1, var4);
      }

      this.bkctflqpmnptkckehdv(var4, this.bdnrnrdwtdkqmlxnxdw());
   }

   public synchronized long bcjowjuvrupoexaqfuy() {
      return ++this.bgnbydvzgbkbhybepqu;
   }

   private synchronized long bdnrnrdwtdkqmlxnxdw() {
      return this.bgnbydvzgbkbhybepqu;
   }

   private CompletableFuture<bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv> bkctflqpmnptkckehdv(bazvxmnmahfyotnzltp.bvvjsfohvxmiundfxqx var1, long var2) {
      CompletableFuture var4;
      synchronized (this) {
         if (var1.bcfbyfqxasnzczagkww != null && (!var1.bcfbyfqxasnzczagkww.isDone() || var1.bnlcdcskdqpvhigndut >= var2)) {
            return var1.bcfbyfqxasnzczagkww;
         }

         var1.bnlcdcskdqpvhigndut = var2;
         var1.bcfbyfqxasnzczagkww = var4 = new CompletableFuture();
      }

      try {
         this.bcraprimlyzxqmcmpff.execute(() -> this.bkctflqpmnptkckehdv(var1, var4));
      } catch (RuntimeException var7) {
         var4.complete(new bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv(bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.FAILED, 0));
      }

      return var4;
   }

   private void bkctflqpmnptkckehdv(bazvxmnmahfyotnzltp.bvvjsfohvxmiundfxqx var1, CompletableFuture<bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv> var2) {
      bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv var3 = new bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv(bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.WAITING, 0);
      long var4 = System.nanoTime();

      try {
         if (var1.bgvqmkzicpbwksnnayr == Thread.currentThread()) {
            var2.complete(new bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv(bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.FAILED, 0));
            return;
         }

         do {
            var1.brmyzufmdtfnlfaoozy();
            if (var1.bgvqmkzicpbwksnnayr != Thread.currentThread()) {
               var1.bgvqmkzicpbwksnnayr.join(20L);
            }

            var3 = var1.blyosljivckuietwish(true);
         } while (var3.progress() == bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.WAITING && System.nanoTime() - var4 < this.bxgjrwyoshosfcicyzf);
      } catch (InterruptedException var9) {
         Thread.currentThread().interrupt();
      } catch (RuntimeException var10) {
         var3 = new bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv(bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.FAILED, 0);
      }

      if (var3.progress() == bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.COMPLETE) {
         synchronized (this) {
            this.bthwstkhnmujbvzdccw.remove(var1.bgvqmkzicpbwksnnayr, var1);
            this.buwlvrqxrrcygocutod.put(var1.bgvqmkzicpbwksnnayr, Boolean.TRUE);
         }
      }

      var2.complete(var3);
   }

   public CompletableFuture<bazvxmnmahfyotnzltp.bfxqezogxjgsojjjzvw> bzcaeklexoaewckmhhb() {
      return this.bjqyaidicnmfcmgbrib(this.bcjowjuvrupoexaqfuy());
   }

   public CompletableFuture<bazvxmnmahfyotnzltp.bfxqezogxjgsojjjzvw> bjqyaidicnmfcmgbrib(long var1) {
      ArrayList var3;
      synchronized (this) {
         if (var1 <= 0L || var1 > this.bgnbydvzgbkbhybepqu) {
            throw new IllegalArgumentException("Unknown cleanup reset epoch.");
         }

         var3 = new ArrayList(this.bthwstkhnmujbvzdccw.values());
      }

      ArrayList var4 = new ArrayList();

      for (bazvxmnmahfyotnzltp.bvvjsfohvxmiundfxqx var6 : var3) {
         var4.add(this.bkctflqpmnptkckehdv(var6, var1));
      }

      CompletableFuture[] var8 = (CompletableFuture[])var4.toArray(CompletableFuture[]::new);
      return CompletableFuture.allOf(var8)
         .handle(
            (var1x, var2) -> {
               int var3x = 0;
               int var4x = 0;
               int var5 = 0;

               for (CompletableFuture var7 : var4) {
                  bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv var8x = (bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv)var7.getNow(
                     new bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv(bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.FAILED, 0)
                  );
                  if (var8x.progress() == bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.COMPLETE) {
                     var3x++;
                  } else if (var8x.progress() == bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.FILES_PENDING) {
                     var3x++;
                     var5 += var8x.pendingFiles();
                  } else {
                     var4x++;
                  }
               }

               return new bazvxmnmahfyotnzltp.bfxqezogxjgsojjjzvw(var3x, var4x, var5);
            }
         );
   }

   public synchronized boolean biloditjmzrqydsiacs() {
      this.bthwstkhnmujbvzdccw.values().removeIf(var1 -> {
         if (var1.bcfbyfqxasnzczagkww != null && var1.bcfbyfqxasnzczagkww.isDone() && !var1.bgvqmkzicpbwksnnayr.isAlive()) {
            try {
               if (var1.blyosljivckuietwish(false).progress() != bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.COMPLETE) {
                  return false;
               } else {
                  this.buwlvrqxrrcygocutod.put(var1.bgvqmkzicpbwksnnayr, Boolean.TRUE);
                  return true;
               }
            } catch (RuntimeException var3) {
               return false;
            }
         } else {
            return false;
         }
      });
      return !this.bthwstkhnmujbvzdccw.isEmpty();
   }

   private static enum benumylyzzmtucdkghr {
      WAITING,
      FAILED,
      FILES_PENDING,
      COMPLETE;
   }

   public record bfxqezogxjgsojjjzvw(int stopped, int pending, int pendingFiles) {
      public bfxqezogxjgsojjjzvw(int var1, int var2) {
         this(var1, var2, 0);
      }
   }

   private record bkctflqpmnptkckehdv(bazvxmnmahfyotnzltp.benumylyzzmtucdkghr progress, int pendingFiles) {
   }

   private static final class bvvjsfohvxmiundfxqx {
      final Thread bgvqmkzicpbwksnnayr;
      final Supplier<Process> biznfcimnbnwykbhmfy;
      final Map<Process, Integer> bvgkluxwrzrtlxrqibn = new IdentityHashMap();
      bybdmbyuaazegriicty bjalyfhgqvytgefuhop;
      CompletableFuture<bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv> bcfbyfqxasnzczagkww;
      long bnlcdcskdqpvhigndut = -1L;

      bvvjsfohvxmiundfxqx(Thread var1, Supplier<Process> var2) {
         this.bgvqmkzicpbwksnnayr = var1;
         this.biznfcimnbnwykbhmfy = var2;
      }

      synchronized void bkctflqpmnptkckehdv(bybdmbyuaazegriicty var1) {
         if (var1 != null) {
            if (this.bjalyfhgqvytgefuhop != null && this.bjalyfhgqvytgefuhop != var1) {
               throw new IllegalArgumentException("Worker already owns another artifact scope.");
            } else {
               this.bjalyfhgqvytgefuhop = var1;
            }
         }
      }

      synchronized void bwyvngixkahbuimqnos() {
         Process var1 = (Process)this.biznfcimnbnwykbhmfy.get();
         if (var1 != null) {
            this.bvgkluxwrzrtlxrqibn.putIfAbsent(var1, 0);
         }
      }

      synchronized void brmyzufmdtfnlfaoozy() {
         this.bwyvngixkahbuimqnos();

         for (Process var2 : this.bvgkluxwrzrtlxrqibn.keySet()) {
            if (var2.isAlive()) {
               var2.destroyForcibly();
            }
         }
      }

      synchronized bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv blyosljivckuietwish(boolean var1) {
         this.bwyvngixkahbuimqnos();
         if (this.bgvqmkzicpbwksnnayr.isAlive()) {
            return new bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv(bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.WAITING, 0);
         } else {
            for (Process var3 : this.bvgkluxwrzrtlxrqibn.keySet()) {
               if (var3.isAlive()) {
                  return new bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv(bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.WAITING, 0);
               }
            }

            boolean var10 = true;

            for (Entry var4 : this.bvgkluxwrzrtlxrqibn.entrySet()) {
               Process var5 = (Process)var4.getKey();
               int var6 = (Integer)var4.getValue();

               for (byte var7 = 1; var7 <= 4; var7 <<= 1) {
                  if ((var6 & var7) == 0) {
                     try {
                        Object var8 = switch (var7) {
                           case 1 -> var5.getInputStream();
                           case 2 -> var5.getOutputStream();
                           default -> var5.getErrorStream();
                        };
                        var8.close();
                        var6 |= var7;
                     } catch (RuntimeException | IOException var9) {
                        var10 = false;
                     }
                  }
               }

               var4.setValue(var6);
            }

            if (!var10) {
               return new bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv(bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.FAILED, 0);
            } else {
               if (this.bjalyfhgqvytgefuhop != null) {
                  int var12 = var1 ? this.bjalyfhgqvytgefuhop.bzelbzfyyfqpeyocbcu().pending() : this.bjalyfhgqvytgefuhop.bscjxglzhldnogbwkci();
                  if (var12 > 0) {
                     return new bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv(bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.FILES_PENDING, var12);
                  }
               }

               return new bazvxmnmahfyotnzltp.bkctflqpmnptkckehdv(bazvxmnmahfyotnzltp.benumylyzzmtucdkghr.COMPLETE, 0);
            }
         }
      }
   }
}
