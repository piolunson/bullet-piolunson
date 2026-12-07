package com.bulletclient.client.compat.anubis.util;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bowcxqfcmiqxuqqpbbc<T> implements AutoCloseable {
   private final String bfmwhekfcihizbcwtzd;
   private ExecutorService buchdgfbnkkchevrcng;
   private Future<T> bnmyxavqidrlscjhubh;

   public bowcxqfcmiqxuqqpbbc(String var1) {
      this.bfmwhekfcihizbcwtzd = var1;
   }

   public boolean busy() {
      return this.bnmyxavqidrlscjhubh != null;
   }

   public void bkctflqpmnptkckehdv(Callable<T> var1) {
      if (this.bnmyxavqidrlscjhubh != null) {
         throw new IllegalStateException("Worker is busy");
      } else {
         if (this.buchdgfbnkkchevrcng == null) {
            this.buchdgfbnkkchevrcng = Executors.newSingleThreadExecutor(var1x -> {
               Thread var2 = new Thread(var1x, this.bfmwhekfcihizbcwtzd);
               var2.setDaemon(true);
               return var2;
            });
         }

         this.bnmyxavqidrlscjhubh = this.buchdgfbnkkchevrcng.submit(var1);
      }
   }

   public void bkctflqpmnptkckehdv(Consumer<T> var1) {
      if (this.bnmyxavqidrlscjhubh != null && this.bnmyxavqidrlscjhubh.isDone()) {
         Future var2 = this.bnmyxavqidrlscjhubh;
         this.bnmyxavqidrlscjhubh = null;

         try {
            var1.accept(var2.get());
         } catch (InterruptedException var6) {
            Thread.currentThread().interrupt();
         } catch (ExecutionException var7) {
            if (var7.getCause() instanceof Error var5) {
               throw var5;
            }

            throw new IllegalStateException("Snapshot worker failed", var7.getCause());
         } catch (CancellationException var8) {
         }
      }
   }

   public void close() {
      if (this.bnmyxavqidrlscjhubh != null) {
         this.bnmyxavqidrlscjhubh.cancel(true);
      }

      this.bnmyxavqidrlscjhubh = null;
      if (this.buchdgfbnkkchevrcng != null) {
         this.buchdgfbnkkchevrcng.shutdownNow();
      }

      this.buchdgfbnkkchevrcng = null;
   }
}
