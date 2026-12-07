package com.bulletclient.client.util;

public final class bvyqvzzkmkcvmcmkapj {
   private bvyqvzzkmkcvmcmkapj() {
   }

   public static boolean bkqwgsrictoqtiazwbn(double var0) {
      return Double.isFinite(var0) && var0 > 0.0;
   }

   public static <H, E> boolean bkctflqpmnptkckehdv(
      bvyqvzzkmkcvmcmkapj.benumylyzzmtucdkghr var0, E var1, boolean var2, boolean var3, bvyqvzzkmkcvmcmkapj.bkctflqpmnptkckehdv<H, E> var4
   ) {
      try {
         return benumylyzzmtucdkghr(var0, var1, var2, var3, var4);
      } catch (RuntimeException var6) {
         return false;
      }
   }

   private static <H, E> boolean benumylyzzmtucdkghr(
      bvyqvzzkmkcvmcmkapj.benumylyzzmtucdkghr var0, E var1, boolean var2, boolean var3, bvyqvzzkmkcvmcmkapj.bkctflqpmnptkckehdv<H, E> var4
   ) {
      if (var0 != null && var1 != null && var4 != null && var0.matches(var4.bokjnqwypanntnzwitm()) && var4.bzymntlblsnqldtneim(var1)) {
         Object var5 = var4.hit();
         Object var6 = var4.entity();
         boolean var7 = var2 && var4.bsyfbbcmziiejvzepzp(var5) == var1;
         boolean var8 = var3 && var6 == var1;
         if (!var7 && !var8) {
            return false;
         } else {
            Object var9 = var7 ? var4.bglbxirvwnjdpdsjqes() : var5;
            if (var0.matches(var4.bokjnqwypanntnzwitm()) && var4.hit() == var5 && var4.entity() == var6 && var4.bzymntlblsnqldtneim(var1)) {
               if (var7) {
                  var4.bxqaqxbggecehklvviz(var9);
               }

               if (var8) {
                  var4.boqdqcsleionnxvtguc(null);
               }

               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public record benumylyzzmtucdkghr(Object actor, Object world, Object connection, long frame) {
      public boolean matches(bvyqvzzkmkcvmcmkapj.benumylyzzmtucdkghr var1) {
         return this.actor != null
            && this.world != null
            && this.connection != null
            && this.frame > 0L
            && var1 != null
            && this.actor == var1.actor
            && this.world == var1.world
            && this.connection == var1.connection
            && this.frame == var1.frame;
      }
   }

   public interface bkctflqpmnptkckehdv<H, E> {
      bvyqvzzkmkcvmcmkapj.benumylyzzmtucdkghr bokjnqwypanntnzwitm();

      H hit();

      E entity();

      E bsyfbbcmziiejvzepzp(H var1);

      boolean bzymntlblsnqldtneim(E var1);

      H bglbxirvwnjdpdsjqes();

      void bxqaqxbggecehklvviz(H var1);

      void boqdqcsleionnxvtguc(E var1);
   }
}
