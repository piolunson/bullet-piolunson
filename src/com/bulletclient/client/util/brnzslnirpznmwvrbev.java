package com.bulletclient.client.util;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

public final class brnzslnirpznmwvrbev {
   private static final Map<Object, List<brqxymwzqqbcxguwrbl>> bdlbxgkwmfchsvoejrq = new WeakHashMap();

   private brnzslnirpznmwvrbev() {
   }

   public static synchronized List<brqxymwzqqbcxguwrbl> bvkwmhzeisgjkjysjrl(Object var0) {
      return (List<brqxymwzqqbcxguwrbl>)bdlbxgkwmfchsvoejrq.getOrDefault(var0, List.of());
   }

   public static synchronized void bvvjsfohvxmiundfxqx(Object var0, List<brqxymwzqqbcxguwrbl> var1) {
      Objects.requireNonNull(var0);
      List var2 = brqxymwzqqbcxguwrbl.normalize(var1);
      if (var2.isEmpty()) {
         bdlbxgkwmfchsvoejrq.remove(var0);
      } else {
         bdlbxgkwmfchsvoejrq.put(var0, var2);
      }
   }
}
