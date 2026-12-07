package com.bulletclient.client.util.spear;

import java.util.Objects;

public final class bvvjsfohvxmiundfxqx {
   private bvvjsfohvxmiundfxqx() {
   }

   public static boolean batqmzqcbmuzfjtbnmu(boolean var0, boolean var1) {
      return var0 || var1;
   }

   public static <S, T> com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv<S> bkctflqpmnptkckehdv(
      com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx<S, T> var0
   ) {
      com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var1 = null;
      int var2 = -1;

      for (int var3 = 0; var3 < 9; var3++) {
         Object var4 = var0.bltbyttwngqgzxowjpf(var3);
         if (var4 != null && var0.balpwbirdtcjsyomfzp(var4)) {
            int var5 = var0.bgpglwpfuqryfwhmwcz(var4) ? 0 : 1;
            if (var5 > var2) {
               var1 = new com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv<>(var3, var4);
               var2 = var5;
            }
         }
      }

      return var1;
   }

   public static <S, T> com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv<S> bkctflqpmnptkckehdv(
      com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx<S, T> var0, T var1
   ) {
      Objects.requireNonNull(var0, "port");
      Object var2 = var0.bzfmvazvfevuowrkioo();
      if (var2 != null && var0.bztadlqujknlfqntywz(var2)) {
         com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var3 = bkctflqpmnptkckehdv(var0);
         if (var3 == null) {
            return null;
         } else {
            com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bgwhwihbukxgcmfkmlw var4 = var0.bepdoysokkaokjgcnpg(var0.byfbkffefszbolnfgdo(var3.stack()));
            if (var4 == null) {
               return null;
            } else if (var1 != null && !var0.bdmvtagzavpyabgrtov(var4.entity(), var1)) {
               return null;
            } else {
               com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bgwhwihbukxgcmfkmlw var5 = var0.bepdoysokkaokjgcnpg(var0.byfbkffefszbolnfgdo(var2));
               if (var5 == null) {
                  return var3;
               } else {
                  return var1 != null && !var0.bdmvtagzavpyabgrtov(var5.entity(), var1) ? var3 : null;
               }
            }
         }
      } else {
         return null;
      }
   }

   public static <S, T> boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx<S, T> var0,
      com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw<S> var1
   ) {
      Objects.requireNonNull(var1, "selection");
      com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var2 = bkctflqpmnptkckehdv(var0, null);
      return var2 != null && var1.bkctflqpmnptkckehdv(var2, false);
   }

   public static <S, T> boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx<S, T> var0,
      T var1,
      com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm<S, T> var2
   ) {
      Objects.requireNonNull(var2, "selection");
      if (var1 == null) {
         return false;
      } else {
         com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var3 = bkctflqpmnptkckehdv(var0, var1);
         if (var3 == null) {
            return false;
         } else {
            var2.benumylyzzmtucdkghr(var1, var3);
            return true;
         }
      }
   }

   public static <S, T> boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx<S, T> var0,
      T var1,
      com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr<S, T> var2
   ) {
      Objects.requireNonNull(var2, "selection");
      com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var3 = bkctflqpmnptkckehdv(var0, var1);
      if (var3 == null) {
         return false;
      } else {
         var2.bkctflqpmnptkckehdv(var1, var3);
         return true;
      }
   }

   @FunctionalInterface
   public interface benumylyzzmtucdkghr<S, T> {
      void bkctflqpmnptkckehdv(T var1, com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv<S> var2);
   }

   @FunctionalInterface
   public interface bfxqezogxjgsojjjzvw<S> {
      boolean bkctflqpmnptkckehdv(com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv<S> var1, boolean var2);
   }

   public record bgwhwihbukxgcmfkmlw<T>(T entity) {
   }

   public record bkctflqpmnptkckehdv<S>(int slot, S stack) {
      public bkctflqpmnptkckehdv(int slot, S stack) {
         if (slot >= 0 && slot <= 8) {
            Objects.requireNonNull(stack, "stack");
            this.slot = slot;
            this.stack = (S)stack;
         } else {
            throw new IllegalArgumentException("Not a hotbar slot");
         }
      }
   }

   @FunctionalInterface
   public interface bsxubcxqdnuuobulofm<S, T> {
      void benumylyzzmtucdkghr(T var1, com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv<S> var2);
   }

   public interface bvvjsfohvxmiundfxqx<S, T> {
      S bzfmvazvfevuowrkioo();

      S bltbyttwngqgzxowjpf(int var1);

      boolean bcychykbhkvhpabaqdh(S var1);

      boolean bepdoysokkaokjgcnpg(S var1);

      boolean balpwbirdtcjsyomfzp(S var1);

      boolean bgpglwpfuqryfwhmwcz(S var1);

      double byfbkffefszbolnfgdo(S var1);

      com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.bgwhwihbukxgcmfkmlw<T> bepdoysokkaokjgcnpg(double var1);

      boolean bdmvtagzavpyabgrtov(T var1, T var2);

      default boolean bztadlqujknlfqntywz(S var1) {
         return com.bulletclient.client.util.spear.bvvjsfohvxmiundfxqx.batqmzqcbmuzfjtbnmu(this.bcychykbhkvhpabaqdh((S)var1), this.bepdoysokkaokjgcnpg((S)var1));
      }
   }
}
