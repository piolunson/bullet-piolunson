package com.bulletclient.client.util;

import java.util.function.IntPredicate;

public final class bvstnjxpbfdssgkdfnp {
   private bvstnjxpbfdssgkdfnp() {
   }

   public static bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv blujcramrsfcuobipfa(String var0) {
      if ("Inventory".equals(var0)) {
         return bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv.INVENTORY;
      } else if ("Hotbar First".equals(var0)) {
         return bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv.HOTBAR_FIRST;
      } else {
         return "Client".equals(var0) ? bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv.CLIENT : bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv.HOTBAR;
      }
   }

   public static boolean bkctflqpmnptkckehdv(bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv var0) {
      return var0 == bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv.INVENTORY
         || var0 == bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv.HOTBAR_FIRST
         || var0 == bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv.CLIENT;
   }

   public static boolean bkctflqpmnptkckehdv(bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv var0, int var1) {
      return var1 >= 0 && var1 < (bkctflqpmnptkckehdv(var0) ? 36 : 9);
   }

   public static int bkctflqpmnptkckehdv(bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv var0, int var1, IntPredicate var2) {
      if (var0 == bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv.CLIENT) {
         for (int var3 = 9; var3 < 36; var3++) {
            if (var2.test(var3)) {
               return var3;
            }
         }
      }

      if (var1 >= 0 && var1 < 9 && var2.test(var1)) {
         return var1;
      } else {
         for (int var4 = 0; var4 < 9; var4++) {
            if (var4 != var1 && var2.test(var4)) {
               return var4;
            }
         }

         if (bkctflqpmnptkckehdv(var0) && var0 != bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv.CLIENT) {
            for (int var5 = 9; var5 < 36; var5++) {
               if (var2.test(var5)) {
                  return var5;
               }
            }
         }

         return -1;
      }
   }

   public static boolean benumylyzzmtucdkghr(bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv var0, int var1) {
      return bkctflqpmnptkckehdv(var0, var1)
         && (
            var0 == bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv.INVENTORY
               || var0 == bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv.CLIENT
               || var0 == bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv.HOTBAR_FIRST && var1 >= 9
         );
   }

   public static enum bkctflqpmnptkckehdv {
      HOTBAR,
      INVENTORY,
      HOTBAR_FIRST,
      CLIENT;
   }
}
