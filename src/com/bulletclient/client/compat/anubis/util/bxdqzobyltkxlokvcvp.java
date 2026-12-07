package com.bulletclient.client.compat.anubis.util;

import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.class_1657;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_310;

public final class bxdqzobyltkxlokvcvp {
   private bxdqzobyltkxlokvcvp() {
   }

   public static com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0,
      int var1,
      int var2,
      int var3,
      bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv var4,
      class_1657 var5
   ) {
      return bkctflqpmnptkckehdv(
         var0, var1, var2, var3, var4, var5, com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.ITEM
      );
   }

   public static com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, int var1, int var2, int var3, class_1657 var4
   ) {
      return bkctflqpmnptkckehdv(
         var0,
         var1,
         var2,
         var3,
         bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP,
         var4,
         com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.MENU
      );
   }

   public static com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.benumylyzzmtucdkghr benumylyzzmtucdkghr(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, int var1, int var2, int var3, class_1657 var4
   ) {
      return bkctflqpmnptkckehdv(
         var0,
         var1,
         var2,
         var3,
         bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP,
         var4,
         com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.PAGE
      );
   }

   private static com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0,
      int var1,
      int var2,
      int var3,
      bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv var4,
      class_1657 var5,
      com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv var6
   ) {
      class_310 var7 = class_310.method_1551();
      if (var7.method_18854() && var5 == var7.field_1724 && var7.field_1724 != null && var7.field_1761 != null) {
         class_1703 var8 = var7.field_1724.field_7512;
         if (var8.field_7763 != var1) {
            throw new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr();
         } else {
            AtomicReference var9 = new AtomicReference();
            Runnable var10 = () -> {
               barmyywqevseuzkmjfd.bprnrggxkjavxdbroxw(var7);
               com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var10x = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv(
                  var0, var8, var2, var3, var4, var6
               );
               var9.set(var10x);

               try {
                  bkctflqpmnptkckehdv(var7, var1, var2, var3, var4, var5);
               } catch (Error | RuntimeException var12) {
                  com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(var10x);
                  throw var12;
               }
            };
            if (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bjvqnojiszkxaonlyjy() == var0) {
               var10.run();
            } else {
               com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv(
                  var0, com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.CONTAINER, var10
               );
            }

            return (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.benumylyzzmtucdkghr)var9.get();
         }
      } else {
         throw new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr();
      }
   }

   private static void bkctflqpmnptkckehdv(class_310 var0, int var1, int var2, int var3, bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv var4, class_1657 var5) {
      var0.field_1761.method_2906(var1, var2, var3, class_1713.valueOf(var4.name()), var5);
   }

   public static enum bkctflqpmnptkckehdv {
      PICKUP,
      QUICK_MOVE,
      SWAP,
      CLONE,
      THROW,
      QUICK_CRAFT,
      PICKUP_ALL;
   }
}
