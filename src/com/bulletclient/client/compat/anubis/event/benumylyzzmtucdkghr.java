package com.bulletclient.client.compat.anubis.event;

import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class benumylyzzmtucdkghr<E extends bkctflqpmnptkckehdv> extends bvgzgwrclrwtmyyzdmz<E> {
   public benumylyzzmtucdkghr() {
   }

   public benumylyzzmtucdkghr(String var1) {
      super(var1);
   }

   public void bkctflqpmnptkckehdv(E var1) {
      bkctflqpmnptkckehdv(this.bvkwmhzeisgjkjysjrl, (E)var1);
   }

   public void benumylyzzmtucdkghr(E var1) {
      benumylyzzmtucdkghr(this.bvkwmhzeisgjkjysjrl, (E)var1);
   }

   static <E extends bkctflqpmnptkckehdv> void bkctflqpmnptkckehdv(bdyoawrbljahdmcyqqi<E> var0, E var1) {
      Consumer[] var2 = var0.bzmjafghqhyoewxwcdt();

      for (int var3 = 0; var3 < var2.length; var3++) {
         try {
            var2[var3].accept(var1);
         } catch (Exception var5) {
            btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var0.bkctflqpmnptkckehdv(bjbuqboszjjecjhwvtr.PRE, var2[var3]), var1, var5);
         }

         if (var1.btqrcmqinkfxbqptkfu) {
            break;
         }
      }
   }

   static <E extends bkctflqpmnptkckehdv> void benumylyzzmtucdkghr(bdyoawrbljahdmcyqqi<E> var0, E var1) {
      var1.bzasaihdbjxonxhsoky = true;

      try {
         var0.bkctflqpmnptkckehdv(var1);
      } finally {
         var1.bzasaihdbjxonxhsoky = false;
      }
   }
}
