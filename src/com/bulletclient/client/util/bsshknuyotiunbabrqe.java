package com.bulletclient.client.util;

import java.lang.ref.WeakReference;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_638;

public final class bsshknuyotiunbabrqe {
   private static final bbztbqkxiecxvuoigeg<Long, class_2680> bldympmuwlhsbdihjiz = new bbztbqkxiecxvuoigeg<>(64);
   private static class_638 bjytilkqjagbbvvfnlt;
   private static WeakReference<Object> bamssfgmnccumoanfgd = new WeakReference(null);

   private bsshknuyotiunbabrqe() {
   }

   public static long bkctflqpmnptkckehdv(class_638 var0, Object var1, class_2338 var2) {
      bceidagvmxdbokscogo.bwleqbtbfuixmpsoacx();
      if (var0 != null && var1 != null && var2 != null) {
         if (bjytilkqjagbbvvfnlt != var0 || bamssfgmnccumoanfgd.get() != var1) {
            bupjcdexpmkvgzzrtxp();
            bjytilkqjagbbvvfnlt = var0;
            bamssfgmnccumoanfgd = new WeakReference(var1);
         }

         return bldympmuwlhsbdihjiz.bdyoawrbljahdmcyqqi(var0, var2.method_10063());
      } else {
         return -1L;
      }
   }

   public static void bkctflqpmnptkckehdv(class_638 var0, class_2338 var1, class_2680 var2) {
      if (bamssfgmnccumoanfgd.get() == null) {
         bupjcdexpmkvgzzrtxp();
      } else {
         if (var0 == bjytilkqjagbbvvfnlt && var1 != null) {
            bldympmuwlhsbdihjiz.brtrqdjaojhkiehriqq(var0, var1.method_10063(), var2);
         }
      }
   }

   public static class_2680 bkctflqpmnptkckehdv(class_638 var0, Object var1, class_2338 var2, long var3) {
      return var0 == bjytilkqjagbbvvfnlt && var1 == bamssfgmnccumoanfgd.get() && var2 != null
         ? bldympmuwlhsbdihjiz.bvvjsfohvxmiundfxqx(var0, var2.method_10063(), var3)
         : null;
   }

   public static void benumylyzzmtucdkghr(class_638 var0, Object var1, class_2338 var2, long var3) {
      if (var0 == bjytilkqjagbbvvfnlt && var1 == bamssfgmnccumoanfgd.get() && var2 != null) {
         bldympmuwlhsbdihjiz.bsxubcxqdnuuobulofm(var0, var2.method_10063(), var3);
         if (bldympmuwlhsbdihjiz.size() == 0) {
            bupjcdexpmkvgzzrtxp();
         }
      }
   }

   public static void bupjcdexpmkvgzzrtxp() {
      bldympmuwlhsbdihjiz.bupjcdexpmkvgzzrtxp();
      bjytilkqjagbbvvfnlt = null;
      bamssfgmnccumoanfgd.clear();
   }
}
