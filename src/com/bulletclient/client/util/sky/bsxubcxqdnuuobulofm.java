package com.bulletclient.client.util.sky;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.function.Function;

public final class bsxubcxqdnuuobulofm {
   private static final long bgazmznqklsomrvyudr = 300000000L;
   private static final Executor bluqicyujxpyelmqpnj = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Bullet sky painter");
      var1.setDaemon(true);
      return var1;
   });
   private final Function<bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv, byte[]> bincyjollejjdnhrcpz;
   private final Executor bcgrceldrpnvwumsxih;
   private bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv blqubmuwibawwzxqycb;
   private bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv booazvrebbnpeaaoxfn;
   private CompletableFuture<byte[]> bapnozmslonizvmymls;
   private long banjquemrdstwsedtgx;
   private boolean bzislwaqxypscecylth;

   public bsxubcxqdnuuobulofm(Function<bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv, byte[]> var1) {
      this(var1, bluqicyujxpyelmqpnj);
   }

   public bsxubcxqdnuuobulofm(Function<bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv, byte[]> var1, Executor var2) {
      this.bincyjollejjdnhrcpz = (Function<bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv, byte[]>)Objects.requireNonNull(var1);
      this.bcgrceldrpnvwumsxih = (Executor)Objects.requireNonNull(var2);
   }

   public void bkctflqpmnptkckehdv(bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var1, long var2) {
      this.blqubmuwibawwzxqycb = (bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv)Objects.requireNonNull(var1);
      this.banjquemrdstwsedtgx = var2 + 300000000L;
      this.bzislwaqxypscecylth = true;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.blqubmuwibawwzxqycb = null;
      this.bzislwaqxypscecylth = false;
   }

   public byte[] bvxgpcudsjjbvrwneum(long var1) {
      byte[] var3 = null;
      if (this.bapnozmslonizvmymls != null && this.bapnozmslonizvmymls.isDone()) {
         bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var4 = this.booazvrebbnpeaaoxfn;

         try {
            byte[] var5 = (byte[])this.bapnozmslonizvmymls.getNow(null);
            if (Objects.equals(var4, this.blqubmuwibawwzxqycb) && var5 != null && var5.length > 0) {
               var3 = var5;
               this.bzislwaqxypscecylth = false;
            }
         } catch (CompletionException var6) {
         }

         this.bapnozmslonizvmymls = null;
         this.booazvrebbnpeaaoxfn = null;
      }

      if (this.bapnozmslonizvmymls == null && this.bzislwaqxypscecylth && var1 - this.banjquemrdstwsedtgx >= 0L) {
         bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var7 = this.blqubmuwibawwzxqycb;
         this.bzislwaqxypscecylth = false;
         this.booazvrebbnpeaaoxfn = var7;
         this.bapnozmslonizvmymls = CompletableFuture.supplyAsync(() -> (byte[])this.bincyjollejjdnhrcpz.apply(var7), this.bcgrceldrpnvwumsxih);
      }

      return var3;
   }

   public record bkctflqpmnptkckehdv(String style, int seed, float stars, float glow) {
   }
}
