package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2561;
import net.minecraft.class_310;

@Environment(EnvType.CLIENT)
public final class btktsyzjpevueiiqpxe {
   private static final long bevhdrdxcaanqqemhim = 50L;
   private static final long bbomygsuqgolhqlgrhz = 10L;
   private final String bjfeadwndaahcirjqwv;
   private final com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv bniiwtlszdssyzwzrjg;
   private static final Set<btktsyzjpevueiiqpxe> bxinoqzkznlxrsfwpll = Collections.newSetFromMap(new WeakHashMap());
   private volatile Thread bvdixwcecgjwapagaoh;
   private volatile long bhchzcpptyvoksmewkr;
   private volatile long bpzyyauqciiiyumfkiv;
   private volatile Object bbwluwvbnlkfmhisxfy;
   private volatile Object brunfjlqjtmxsooqzzx;
   private volatile Object bmvzrzkeketbzabjbig;
   private long bdtapkohozqndhtcbog;

   btktsyzjpevueiiqpxe(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var1, String var2) {
      this.bniiwtlszdssyzwzrjg = (com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv)Objects.requireNonNull(var1);
      this.bjfeadwndaahcirjqwv = var2;
   }

   synchronized void bkctflqpmnptkckehdv(Runnable var1, Consumer<Throwable> var2) {
      class_310 var3 = class_310.method_1551();
      if (!var3.method_18854()) {
         var3.method_5385(() -> {
            this.bkctflqpmnptkckehdv(var3, "Start must run on the client thread", !this.bhzjqmuuyhkwsalolld());
            return Boolean.FALSE;
         });
      } else {
         this.bhuxhnxxrbwerwqeisb();
         synchronized (bxinoqzkznlxrsfwpll) {
            for (btktsyzjpevueiiqpxe var6 : bxinoqzkznlxrsfwpll) {
               if (var6 != this && var6.bvdixwcecgjwapagaoh != null && var6.bniiwtlszdssyzwzrjg.blnkycjhotsdbmeggss()) {
                  this.bkctflqpmnptkckehdv(
                     var3,
                     "Another macro is already running: " + var6.bniiwtlszdssyzwzrjg.bbmhjtpwzmcvrguvfwy(),
                     var6.bniiwtlszdssyzwzrjg != this.bniiwtlszdssyzwzrjg
                  );
                  return;
               }
            }

            if (this.bniiwtlszdssyzwzrjg.blnkycjhotsdbmeggss() && var3.field_1724 != null && var3.field_1687 != null && var3.method_1562() != null) {
               this.bbwluwvbnlkfmhisxfy = var3.field_1724;
               this.brunfjlqjtmxsooqzzx = var3.field_1687;
               this.bmvzrzkeketbzabjbig = var3.method_1562();
               this.bpzyyauqciiiyumfkiv = brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz();
               Thread var9 = new Thread(() -> {
                  try {
                     var1.run();
                  } catch (btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var31) {
                  } catch (Throwable var32) {
                     if (this.bvdixwcecgjwapagaoh == Thread.currentThread()) {
                        var2.accept(var32);
                     }
                  } finally {
                     synchronized (this) {
                        if (this.bvdixwcecgjwapagaoh == Thread.currentThread()) {
                           this.bvdixwcecgjwapagaoh = null;
                           this.bhchzcpptyvoksmewkr++;
                           this.bbwluwvbnlkfmhisxfy = this.brunfjlqjtmxsooqzzx = this.bmvzrzkeketbzabjbig = null;
                           com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bgwhwihbukxgcmfkmlw(this.bniiwtlszdssyzwzrjg);
                           synchronized (bxinoqzkznlxrsfwpll) {
                              bxinoqzkznlxrsfwpll.remove(this);
                           }
                        }
                     }
                  }
               }, this.bjfeadwndaahcirjqwv);
               var9.setDaemon(true);
               this.bvdixwcecgjwapagaoh = var9;
               bxinoqzkznlxrsfwpll.add(this);
               var9.start();
            } else {
               this.bkctflqpmnptkckehdv(var3, "Join a live session before starting this macro", true);
            }
         }
      }
   }

   private boolean bhzjqmuuyhkwsalolld() {
      synchronized (bxinoqzkznlxrsfwpll) {
         for (btktsyzjpevueiiqpxe var3 : bxinoqzkznlxrsfwpll) {
            if (var3.bniiwtlszdssyzwzrjg == this.bniiwtlszdssyzwzrjg && var3.bvdixwcecgjwapagaoh != null && var3.bniiwtlszdssyzwzrjg.blnkycjhotsdbmeggss()) {
               return true;
            }
         }

         return false;
      }
   }

   private void bkctflqpmnptkckehdv(class_310 var1, String var2, boolean var3) {
      if (var3 && this.bniiwtlszdssyzwzrjg.blnkycjhotsdbmeggss()) {
         this.bniiwtlszdssyzwzrjg.setEnabled(false);
      }

      long var4 = System.nanoTime();
      if (var1.field_1724 != null && (this.bdtapkohozqndhtcbog == 0L || var4 - this.bdtapkohozqndhtcbog >= TimeUnit.SECONDS.toNanos(5L))) {
         this.bdtapkohozqndhtcbog = var4;
         com.bulletclient.client.compat.anubis.util.benumylyzzmtucdkghr.bssjifcbliuubueddkh(
            class_2561.method_43470("[Donut] " + this.bniiwtlszdssyzwzrjg.bbmhjtpwzmcvrguvfwy() + ": " + var2 + ".")
         );
      }
   }

   synchronized void bhuxhnxxrbwerwqeisb() {
      Thread var1 = this.bvdixwcecgjwapagaoh;
      this.bvdixwcecgjwapagaoh = null;
      this.bhchzcpptyvoksmewkr++;
      this.bbwluwvbnlkfmhisxfy = this.brunfjlqjtmxsooqzzx = this.bmvzrzkeketbzabjbig = null;
      com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bgwhwihbukxgcmfkmlw(this.bniiwtlszdssyzwzrjg);
      synchronized (bxinoqzkznlxrsfwpll) {
         bxinoqzkznlxrsfwpll.remove(this);
      }

      if (var1 != null && var1 != Thread.currentThread()) {
         var1.interrupt();
      }
   }

   boolean bjqlglmjxmipccyptea() {
      return this.bvdixwcecgjwapagaoh != null;
   }

   void bxrkehpoffnnhtwvapd() {
      if (this.bvdixwcecgjwapagaoh != Thread.currentThread() || Thread.currentThread().isInterrupted() || !this.bniiwtlszdssyzwzrjg.blnkycjhotsdbmeggss()) {
         throw new btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv();
      }
   }

   void bupjcdexpmkvgzzrtxp(long var1) {
      this.bxrkehpoffnnhtwvapd();

      try {
         Thread.sleep(Math.max(0L, var1));
      } catch (InterruptedException var4) {
         Thread.currentThread().interrupt();
         throw new btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv();
      }

      this.bxrkehpoffnnhtwvapd();
   }

   void btaomodwytqnozbssan(int var1) {
      this.bupjcdexpmkvgzzrtxp(var1 * 50L);
   }

   <T> T bkctflqpmnptkckehdv(Supplier<T> var1) {
      long var2 = System.nanoTime() + TimeUnit.SECONDS.toNanos(10L);

      while (true) {
         try {
            Object var4 = this.benumylyzzmtucdkghr(var1);
            bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var5 = this.benumylyzzmtucdkghr(
               () -> com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bqvfnbleutdmpguxhqn(this.bniiwtlszdssyzwzrjg)
            );
            if (var5 != null) {
               try {
                  while (
                     !this.<Boolean>benumylyzzmtucdkghr(
                        () -> com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv(var5)
                     )
                  ) {
                     if (System.nanoTime() >= var2) {
                        throw new IllegalStateException("Server did not confirm the inventory action");
                     }

                     this.bupjcdexpmkvgzzrtxp(50L);
                  }
               } finally {
                  this.benumylyzzmtucdkghr(() -> {
                     com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(var5);
                     return Boolean.TRUE;
                  });
               }
            }

            return (T)var4;
         } catch (bssjifcbliuubueddkh.benumylyzzmtucdkghr var10) {
            if (System.nanoTime() >= var2) {
               throw new IllegalStateException(var10.getMessage());
            }

            this.bupjcdexpmkvgzzrtxp(50L);
         }
      }
   }

   private <T> T benumylyzzmtucdkghr(Supplier<T> var1) {
      this.bxrkehpoffnnhtwvapd();
      Thread var2 = Thread.currentThread();
      long var3 = this.bhchzcpptyvoksmewkr;
      CompletableFuture var5 = class_310.method_1551()
         .method_5385(
            () -> {
               class_310 var5x = class_310.method_1551();
               if (this.bvdixwcecgjwapagaoh == var2
                  && this.bhchzcpptyvoksmewkr == var3
                  && this.bniiwtlszdssyzwzrjg.blnkycjhotsdbmeggss()
                  && this.bbwluwvbnlkfmhisxfy != null
                  && this.brunfjlqjtmxsooqzzx != null
                  && this.bmvzrzkeketbzabjbig != null
                  && this.bbwluwvbnlkfmhisxfy == var5x.field_1724
                  && this.brunfjlqjtmxsooqzzx == var5x.field_1687
                  && this.bmvzrzkeketbzabjbig == var5x.method_1562()
                  && this.bpzyyauqciiiyumfkiv == brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz()) {
                  Object var6 = var1.get();
                  this.bpzyyauqciiiyumfkiv = brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz();
                  return var6;
               } else {
                  throw new btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv();
               }
            }
         );

      try {
         return (T)var5.get(10L, TimeUnit.SECONDS);
      } catch (InterruptedException var9) {
         var5.cancel(false);
         Thread.currentThread().interrupt();
         throw new btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv();
      } catch (ExecutionException var10) {
         Throwable var7 = var10.getCause();
         if (var7 instanceof RuntimeException var12) {
            throw var12;
         } else if (var7 instanceof Error var8) {
            throw var8;
         } else {
            throw new IllegalStateException(var7);
         }
      } catch (TimeoutException var11) {
         var5.cancel(false);
         throw new IllegalStateException("The game did not respond");
      }
   }

   void bvvjsfohvxmiundfxqx(Runnable var1) {
      this.bkctflqpmnptkckehdv(() -> {
         var1.run();
         return Boolean.TRUE;
      });
   }

   com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv bjqyaidicnmfcmgbrib() {
      return this.bniiwtlszdssyzwzrjg;
   }

   void bkctflqpmnptkckehdv(bssjifcbliuubueddkh.bkctflqpmnptkckehdv var1, Runnable var2) {
      long var3 = System.nanoTime() + TimeUnit.SECONDS.toNanos(10L);

      while (!this.<Boolean>bkctflqpmnptkckehdv(() -> bssjifcbliuubueddkh.benumylyzzmtucdkghr(this.bniiwtlszdssyzwzrjg, var1, () -> {
         var2.run();
         this.bpzyyauqciiiyumfkiv = brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz();
      }))) {
         if (System.nanoTime() >= var3) {
            throw new IllegalStateException(bssjifcbliuubueddkh.reason());
         }

         this.bupjcdexpmkvgzzrtxp(50L);
      }
   }

   public static void boaaprbgylwfknkioeb() {
      List var0;
      synchronized (bxinoqzkznlxrsfwpll) {
         var0 = List.copyOf(bxinoqzkznlxrsfwpll);
      }

      for (btktsyzjpevueiiqpxe var2 : var0) {
         var2.bhuxhnxxrbwerwqeisb();
      }

      com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.btewvctgzwuxdhjclwb();
      bssjifcbliuubueddkh.btewvctgzwuxdhjclwb();
      bqvfnbleutdmpguxhqn.btewvctgzwuxdhjclwb();
      com.bulletclient.client.compat.anubis.util.pvp.bfxqezogxjgsojjjzvw.btewvctgzwuxdhjclwb();
   }

   public static boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      synchronized (bxinoqzkznlxrsfwpll) {
         for (btktsyzjpevueiiqpxe var3 : bxinoqzkznlxrsfwpll) {
            if (var3.bniiwtlszdssyzwzrjg != var0 && var3.bvdixwcecgjwapagaoh != null && var3.bniiwtlszdssyzwzrjg.blnkycjhotsdbmeggss()) {
               return true;
            }
         }

         return false;
      }
   }

   boolean bkctflqpmnptkckehdv(BooleanSupplier var1, long var2) {
      long var4 = System.currentTimeMillis() + var2;

      while (!this.<Boolean>bkctflqpmnptkckehdv(var1::getAsBoolean)) {
         if (System.currentTimeMillis() >= var4) {
            return false;
         }

         this.bupjcdexpmkvgzzrtxp(50L);
      }

      return true;
   }

   @Environment(EnvType.CLIENT)
   static final class bkctflqpmnptkckehdv extends RuntimeException {
      bkctflqpmnptkckehdv() {
         super(null, null, false, false);
      }
   }
}
