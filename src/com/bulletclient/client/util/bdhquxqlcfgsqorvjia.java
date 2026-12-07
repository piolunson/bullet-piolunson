package com.bulletclient.client.util;

public final class bdhquxqlcfgsqorvjia {
   private static final int bvcuqtmgcfquyagdmnw = 4;

   private bdhquxqlcfgsqorvjia() {
   }

   public static int bsxpjigvdpogcwoeawd(double var0, double var2) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && !(var0 <= 0.0) && !(var2 <= 0.0)) {
         double var4 = var0 / var2;
         return Double.isFinite(var4) && !(var4 <= 0.0) && !(var4 > 4.0) ? Math.max(0, (int)Math.ceil(var4) - 1) : -1;
      } else {
         return -1;
      }
   }
}
