package com.bulletclient.client.util;

import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_638;

public final class bceidagvmxdbokscogo {
   private static final bbztbqkxiecxvuoigeg<Long, class_2680> bihdariuckjejsccnnk = new bbztbqkxiecxvuoigeg<>(64);
   private static class_638 bpajcmtmpxydiatutue;

   private bceidagvmxdbokscogo() {
   }

   private static boolean btktsyzjpevueiiqpxe(class_638 var0) {
      bwleqbtbfuixmpsoacx();
      return var0 != null && var0 == bpajcmtmpxydiatutue;
   }

   public static void bwleqbtbfuixmpsoacx() {
      class_310 var0 = class_310.method_1551();
      class_638 var1 = var0 == null ? null : var0.field_1687;
      if (var1 != bpajcmtmpxydiatutue) {
         bihdariuckjejsccnnk.bupjcdexpmkvgzzrtxp();
         bsshknuyotiunbabrqe.bupjcdexpmkvgzzrtxp();
         bpajcmtmpxydiatutue = var1;
      }
   }

   public static long bsxubcxqdnuuobulofm(class_638 var0, class_2338 var1) {
      return btktsyzjpevueiiqpxe(var0) && var1 != null ? bihdariuckjejsccnnk.bdyoawrbljahdmcyqqi(var0, var1.method_10063()) : -1L;
   }

   public static void bkctflqpmnptkckehdv(class_638 var0, class_2338 var1, class_2680 var2) {
      if (btktsyzjpevueiiqpxe(var0) && var1 != null) {
         bsshknuyotiunbabrqe.bkctflqpmnptkckehdv(var0, var1, var2);
         bihdariuckjejsccnnk.brtrqdjaojhkiehriqq(var0, var1.method_10063(), var2);
      }
   }

   public static class_2680 bkctflqpmnptkckehdv(class_638 var0, class_2338 var1, long var2) {
      return btktsyzjpevueiiqpxe(var0) && var1 != null ? bihdariuckjejsccnnk.bvvjsfohvxmiundfxqx(var0, var1.method_10063(), var2) : null;
   }

   public static boolean bkctflqpmnptkckehdv(class_638 var0, class_2338 var1, class_2680 var2, long var3) {
      return var2 != null && var2.equals(bkctflqpmnptkckehdv(var0, var1, var3));
   }

   public static void benumylyzzmtucdkghr(class_638 var0, class_2338 var1, long var2) {
      if (btktsyzjpevueiiqpxe(var0) && var1 != null) {
         bihdariuckjejsccnnk.bsxubcxqdnuuobulofm(var0, var1.method_10063(), var2);
      }
   }

   public static void bupjcdexpmkvgzzrtxp() {
      bihdariuckjejsccnnk.bupjcdexpmkvgzzrtxp();
      bsshknuyotiunbabrqe.bupjcdexpmkvgzzrtxp();
      bpajcmtmpxydiatutue = null;
   }
}
