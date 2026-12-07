package com.bulletclient.client.util;

import java.util.Objects;
import java.util.function.BooleanSupplier;

public final class bixdjmcqmjqfaeqceiz {
   private static volatile BooleanSupplier btfqpcvkljbtwphtkgv = () -> false;

   private bixdjmcqmjqfaeqceiz() {
   }

   public static void bsxubcxqdnuuobulofm(BooleanSupplier var0) {
      btfqpcvkljbtwphtkgv = (BooleanSupplier)Objects.requireNonNull(var0);
   }

   public static boolean owned() {
      return btfqpcvkljbtwphtkgv.getAsBoolean();
   }
}
