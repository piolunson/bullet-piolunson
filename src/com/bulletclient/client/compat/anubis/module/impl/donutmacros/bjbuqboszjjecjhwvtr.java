package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_7923;

@Environment(EnvType.CLIENT)
final class bjbuqboszjjecjhwvtr {
   static final int brzweonrymuwbhdriuq = 51;
   static final int boobildiqrronbvhjpf = 45;
   private static final long bkihbvxacpziehoikzb = 10000L;

   private bjbuqboszjjecjhwvtr() {
   }

   static boolean bkctflqpmnptkckehdv(
      btktsyzjpevueiiqpxe var0, bvgzgwrclrwtmyyzdmz var1, Consumer<com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv> var2
   ) {
      var1.bjsgadaoxdgypzjgjtj();
      var0.bupjcdexpmkvgzzrtxp(150L);
      var1.brjmflnnuwtobramjjj("orders");
      if (!var0.bkctflqpmnptkckehdv(bjbuqboszjjecjhwvtr::bqrxejadqphhzhnpirb, 10000L)) {
         var2.accept(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Could not open /orders."));
         var1.bjsgadaoxdgypzjgjtj();
         return false;
      } else {
         String var3 = var1.fingerprint();
         var1.bgqurtxjxahwllrsdlj(51);
         if (var0.bkctflqpmnptkckehdv(bjbuqboszjjecjhwvtr::bfnwcihedjnezayknum, 2500L)) {
            return true;
         } else {
            if (var1.bvvjsfohvxmiundfxqx(var3, 1000L)) {
               var0.bupjcdexpmkvgzzrtxp(150L);
               if (var0.<Boolean>bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz::bixuykhuwvjsdcaxaeb)
                  && !var0.<Boolean>bkctflqpmnptkckehdv(bjbuqboszjjecjhwvtr::bqrxejadqphhzhnpirb)) {
                  return true;
               }
            }

            var2.accept(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Could not open Your Orders."));
            var1.bjsgadaoxdgypzjgjtj();
            return false;
         }
      }
   }

   static boolean bqrxejadqphhzhnpirb() {
      if (!bvgzgwrclrwtmyyzdmz.bixuykhuwvjsdcaxaeb()) {
         return false;
      } else {
         String var0 = bduerghvnfxovuowvek.bfxqezogxjgsojjjzvw(bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1755.method_25440());
         if (var0.startsWith("orders (page") || var0.equals("orders")) {
            return true;
         } else if (var0.contains("your orders") || var0.contains("auction")) {
            return false;
         } else {
            return var0.contains("orders") ? true : bvgzgwrclrwtmyyzdmz.bfxqezogxjgsojjjzvw(bvgzgwrclrwtmyyzdmz.barmyywqevseuzkmjfd(51)).contains("your order");
         }
      }
   }

   static boolean bfnwcihedjnezayknum() {
      if (!bvgzgwrclrwtmyyzdmz.bixuykhuwvjsdcaxaeb()) {
         return false;
      } else {
         String var0 = bduerghvnfxovuowvek.bfxqezogxjgsojjjzvw(bvgzgwrclrwtmyyzdmz.byrvqokxuminwmkfmqs().field_1755.method_25440());
         return var0.contains("your orders") || bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(bjbuqboszjjecjhwvtr::bvvjsfohvxmiundfxqx, 45) >= 0;
      }
   }

   static boolean bvvjsfohvxmiundfxqx(class_1799 var0) {
      return var0.method_31574(class_1802.field_8871) && bvgzgwrclrwtmyyzdmz.bfxqezogxjgsojjjzvw(var0).contains("new order");
   }

   static boolean bgwhwihbukxgcmfkmlw(class_1799 var0) {
      return var0.method_7960() || class_7923.field_41178.method_10221(var0.method_7909()).method_12832().contains("stained_glass_pane");
   }
}
