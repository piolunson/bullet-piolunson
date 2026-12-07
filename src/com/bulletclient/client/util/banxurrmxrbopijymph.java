package com.bulletclient.client.util;

import java.util.function.Supplier;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_239;
import net.minecraft.class_2535;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class banxurrmxrbopijymph {
   private banxurrmxrbopijymph() {
   }

   public static boolean bsxubcxqdnuuobulofm(class_1657 var0, class_1297 var1) {
      class_310 var2 = class_310.method_1551();
      class_746 var3 = var2.field_1724;
      if (var0 != var3) {
         return true;
      } else if (!bnmlgijgupuufsboknr.barmyywqevseuzkmjfd(bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != null, bdouxrpiozhfqfxdiem.bmriehnbbztlerikfyq())) {
         return com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi.bvvjsfohvxmiundfxqx(var3, var1)
            || !com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi.bxhqsxemavlrbqskfnb()
            || bgwhwihbukxgcmfkmlw(var3, var1);
      } else {
         class_638 var4 = var2.field_1687;
         class_634 var5 = var2.method_1562();
         if (var2.method_18854() && var3 != null && var4 != null && var5 != null && var1 != null && !var1.method_31481() && var1.method_73183() == var4) {
            class_2535 var6 = var5.method_48296();
            bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var7 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
            byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var8 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
            if (var8 != null
               && var8.connection() == var6
               && var8.epoch() > 0L
               && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
                  var7, var6, var3, var4, var3.method_23317(), var3.method_23318(), var3.method_23321(), var3.method_5751()
               )) {
               class_1799 var9 = var3.method_6047().method_7972();
               float var10 = var3.method_36454();
               float var11 = var3.method_36455();
               float var12 = var3.method_5791();
               class_1297 var13 = null;

               try {
                  var3.method_36456(var7.yaw());
                  var3.method_36457(var7.pitch());
                  var3.method_5847(var7.yaw());
                  Supplier var14 = () -> bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var3, var9)
                     .method_76733(var3, 1.0F, var0xx -> !var0xx.method_7325() && var0xx.method_5863());
                  com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var15 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
                  class_239 var16 = com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi.bvvjsfohvxmiundfxqx(
                     (Supplier<class_239>)(() -> var15 != null && !com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bamlyporgcrlsldxtee()
                        ? var15.bkctflqpmnptkckehdv(var1, var14)
                        : (class_239)var14.get())
                  );
                  if (var16 instanceof class_3966 var17
                     && com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv(
                        var17.method_17782(), var3.method_5836(1.0F), var16.method_17784()
                     )) {
                     var13 = var17.method_17782();
                  }
               } finally {
                  var3.method_36456(var10);
                  var3.method_36457(var11);
                  var3.method_5847(var12);
               }

               class_634 var21 = var2.method_1562();
               byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var22 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
               return var2.field_1724 == var3
                  && var2.field_1687 == var4
                  && var21 != null
                  && var21.method_48296() == var6
                  && !var1.method_31481()
                  && var1.method_73183() == var4
                  && var22 != null
                  && var22.connection() == var6
                  && var22.epoch() == var8.epoch()
                  && var22.admittedAttackSerial() == var8.admittedAttackSerial()
                  && class_1799.method_7973(var9, var3.method_6047())
                  && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
                     var7, var6, var3, var4, var3.method_23317(), var3.method_23318(), var3.method_23321(), var3.method_5751()
                  )
                  && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(var7, bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs(), var1, var13);
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   private static boolean bgwhwihbukxgcmfkmlw(class_746 var0, class_1297 var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.method_18854() && var0 != null && var2.field_1687 != null && var1 != null && !var1.method_31481() && var1.method_73183() == var2.field_1687) {
         class_1799 var3 = var0.method_6047().method_7972();
         return com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi.<Boolean>bvvjsfohvxmiundfxqx(
            (Supplier<Boolean>)(() -> {
               Supplier var3x = () -> bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var0, var3)
                  .method_76733(var0, 1.0F, var0xxx -> !var0xxx.method_7325() && var0xxx.method_5863());
               com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var4 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
               class_239 var5 = var4 != null && !com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bamlyporgcrlsldxtee()
                  ? var4.bkctflqpmnptkckehdv(var1, var3x)
                  : (class_239)var3x.get();
               return var5 instanceof class_3966 var6
                  && var6.method_17782() == var1
                  && com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv(var1, var0.method_5836(1.0F), var5.method_17784());
            })
         );
      } else {
         return false;
      }
   }
}
