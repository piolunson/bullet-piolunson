package com.bulletclient.client.compat.anubis.util;

import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1268;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_634;

public final class bduerghvnfxovuowvek {
   private static final Map<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv, Map<class_304, Boolean>> bcydsseiocsvyolilxl = new IdentityHashMap();

   private bduerghvnfxovuowvek() {
   }

   public static void bvvjsfohvxmiundfxqx(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0,
      com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv var1,
      Runnable var2
   ) {
      if (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bjvqnojiszkxaonlyjy() == var0) {
         var2.run();
      } else if (!com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr(var0, var1, var2)) {
         bdyoawrbljahdmcyqqi(var0);
         throw new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr();
      }
   }

   public static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, class_634 var1, String var2) {
      class_310 var3 = class_310.method_1551();
      if (var1 != null && var1 == var3.method_1562()) {
         bvvjsfohvxmiundfxqx(
            var0, com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.COMMAND, () -> var1.method_45730(var2)
         );
      } else {
         throw new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr();
      }
   }

   public static void bfxqezogxjgsojjjzvw(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, int var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null && var1 >= 0 && var1 <= 8) {
         if (var2.field_1724.method_31548().method_67532() != var1) {
            bvvjsfohvxmiundfxqx(
               var0,
               com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.SLOT,
               () -> var2.field_1724.method_31548().method_61496(var1)
            );
         }
      } else {
         throw new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr();
      }
   }

   public static void btewvctgzwuxdhjclwb(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 == null) {
         throw new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr();
      } else {
         bvvjsfohvxmiundfxqx(
            var0, com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.CLOSE, var1.field_1724::method_7346
         );
      }
   }

   public static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, class_1268 var1, class_3965 var2) {
      class_310 var3 = class_310.method_1551();
      bvvjsfohvxmiundfxqx(
         var0,
         com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.USE,
         () -> var3.field_1761.method_2896(var3.field_1724, var1, var2)
      );
   }

   public static void brtrqdjaojhkiehriqq(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, class_2561 var1) {
      class_310 var2 = class_310.method_1551();
      bvvjsfohvxmiundfxqx(
         var0,
         com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.DISCONNECT,
         () -> var2.method_1562().method_48296().method_10747(var1)
      );
   }

   public static void bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0,
      class_304 var1,
      boolean var2,
      com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv var3
   ) {
      if (!var2) {
         bkctflqpmnptkckehdv(var0, var1);
      } else if (!com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bfxqezogxjgsojjjzvw(var0, var3)) {
         bdyoawrbljahdmcyqqi(var0);
         throw new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr();
      } else {
         class_310 var4 = class_310.method_1551();

         for (Entry var6 : bcydsseiocsvyolilxl.entrySet()) {
            if (var6.getKey() != var0 && ((Map)var6.getValue()).containsKey(var1)) {
               throw new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr();
            }
         }

         if (!var1.method_1434()) {
            bvvjsfohvxmiundfxqx(var0, var3, () -> {
               ((Map)bcydsseiocsvyolilxl.computeIfAbsent(var0, var0xx -> new IdentityHashMap())).put(var1, Boolean.TRUE);
               var1.method_23481(true);
            });
         }
      }
   }

   public static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, class_304 var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.method_18854()) {
         Map var3 = (Map)bcydsseiocsvyolilxl.get(var0);
         if (var3 != null && var3.remove(var1) != null) {
            var1.method_23481(com.bulletclient.client.compat.anubis.module.impl.combat.crystal.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var2, var1));
         }

         if (var3 != null && var3.isEmpty()) {
            bcydsseiocsvyolilxl.remove(var0);
         }
      }
   }

   public static void bdyoawrbljahdmcyqqi(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.method_18854()) {
         Map var2 = (Map)bcydsseiocsvyolilxl.remove(var0);
         if (var2 != null) {
            for (class_304 var4 : var2.keySet()) {
               var4.method_23481(com.bulletclient.client.compat.anubis.module.impl.combat.crystal.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var1, var4));
            }
         }
      }
   }

   public static void btewvctgzwuxdhjclwb() {
      class_310 var0 = class_310.method_1551();
      if (var0.method_18854()) {
         for (com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var2 : List.copyOf(bcydsseiocsvyolilxl.keySet())) {
            bdyoawrbljahdmcyqqi(var2);
         }

         bcydsseiocsvyolilxl.clear();
      }
   }

   public static void bltvwyjyoacovhekmeu() {
      class_310 var0 = class_310.method_1551();
      if (var0.method_18854()) {
         boolean var1 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
            || !bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc();

         for (com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var3 : List.copyOf(bcydsseiocsvyolilxl.keySet())) {
            if (var1 || !var3.blnkycjhotsdbmeggss()) {
               bdyoawrbljahdmcyqqi(var3);
            }
         }
      }
   }
}
