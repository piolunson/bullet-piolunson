package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Predicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_418;
import net.minecraft.class_465;
import net.minecraft.class_746;
import net.minecraft.class_7923;

@Environment(EnvType.CLIENT)
final class bvgzgwrclrwtmyyzdmz {
   private static final int bsqtgabosjesszyvzql = 200;
   final btktsyzjpevueiiqpxe bsebqkqzpdxnrggjhvu;

   bvgzgwrclrwtmyyzdmz(btktsyzjpevueiiqpxe var1) {
      this.bsebqkqzpdxnrggjhvu = var1;
   }

   static class_310 byrvqokxuminwmkfmqs() {
      return class_310.method_1551();
   }

   static class_746 player() {
      class_746 var0 = byrvqokxuminwmkfmqs().field_1724;
      if (var0 == null) {
         throw new IllegalStateException("Not in a world");
      } else {
         return var0;
      }
   }

   String title() {
      return this.bsebqkqzpdxnrggjhvu
         .bkctflqpmnptkckehdv(
            () -> byrvqokxuminwmkfmqs().field_1755 == null ? "" : bduerghvnfxovuowvek.bfxqezogxjgsojjjzvw(byrvqokxuminwmkfmqs().field_1755.method_25440())
         );
   }

   static boolean bixuykhuwvjsdcaxaeb() {
      class_746 var0 = byrvqokxuminwmkfmqs().field_1724;
      return var0 != null && var0.field_7512 != var0.field_7498 && byrvqokxuminwmkfmqs().field_1755 instanceof class_465;
   }

   static List<class_1799> bmthgmwfgwnulgfkqus() {
      ArrayList var0 = new ArrayList();
      class_746 var1 = byrvqokxuminwmkfmqs().field_1724;
      if (var1 != null && var1.field_7512 != var1.field_7498) {
         for (class_1735 var3 : var1.field_7512.field_7761) {
            if (var3.field_7871 instanceof class_1661) {
               break;
            }

            var0.add(var3.method_7677().method_7972());
         }

         return var0;
      } else {
         return var0;
      }
   }

   List<class_1799> bjiyifoxqitfnmmvpoz() {
      return this.bsebqkqzpdxnrggjhvu.bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz::bmthgmwfgwnulgfkqus);
   }

   static String bagrdiehfoleyifnkvk() {
      StringBuilder var0 = new StringBuilder();
      class_746 var1 = byrvqokxuminwmkfmqs().field_1724;
      if (var1 != null) {
         var0.append(var1.field_7512.field_7763).append('#');
      }

      for (class_1799 var3 : bmthgmwfgwnulgfkqus()) {
         var0.append(class_7923.field_41178.method_10221(var3.method_7909()))
            .append(':')
            .append(var3.method_7947())
            .append(':')
            .append(var3.method_7964().getString())
            .append('|');
      }

      return var0.toString();
   }

   String fingerprint() {
      return this.bsebqkqzpdxnrggjhvu.bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz::bagrdiehfoleyifnkvk);
   }

   static class_1799 barmyywqevseuzkmjfd(int var0) {
      List var1 = bmthgmwfgwnulgfkqus();
      return var0 >= 0 && var0 < var1.size() ? (class_1799)var1.get(var0) : class_1799.field_8037;
   }

   static int bkctflqpmnptkckehdv(Predicate<class_1799> var0, int var1) {
      List var2 = bmthgmwfgwnulgfkqus();

      for (int var3 = 0; var3 < var2.size() && var3 < var1; var3++) {
         if (!((class_1799)var2.get(var3)).method_7960() && var0.test((class_1799)var2.get(var3))) {
            return var3;
         }
      }

      return -1;
   }

   static String bfxqezogxjgsojjjzvw(class_1799 var0) {
      return bduerghvnfxovuowvek.bfxqezogxjgsojjjzvw(var0.method_7964());
   }

   void bkctflqpmnptkckehdv(int var1, int var2, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv var3) {
      this.bkctflqpmnptkckehdv(var1, var2, var3, false, false);
   }

   void benumylyzzmtucdkghr(int var1, int var2, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv var3) {
      this.bkctflqpmnptkckehdv(var1, var2, var3, true, false);
   }

   void bgqurtxjxahwllrsdlj(int var1) {
      this.bkctflqpmnptkckehdv(var1, 0, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP, false, true);
   }

   private void bkctflqpmnptkckehdv(
      int var1, int var2, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv var3, boolean var4, boolean var5
   ) {
      AtomicReference var6 = new AtomicReference();

      try {
         this.bsebqkqzpdxnrggjhvu
            .bkctflqpmnptkckehdv(
               bssjifcbliuubueddkh.bkctflqpmnptkckehdv.CONTAINER,
               () -> {
                  class_746 var7 = player();
                  Object var8 = var4 ? var7.field_7498 : var7.field_7512;
                  var6.set(
                     var5
                        ? com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.benumylyzzmtucdkghr(
                           this.bsebqkqzpdxnrggjhvu.bjqyaidicnmfcmgbrib(), ((class_1703)var8).field_7763, var1, var2, var7
                        )
                        : (
                           !var4 && var3 == com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP
                              ? com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(
                                 this.bsebqkqzpdxnrggjhvu.bjqyaidicnmfcmgbrib(), ((class_1703)var8).field_7763, var1, var2, var7
                              )
                              : com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(
                                 this.bsebqkqzpdxnrggjhvu.bjqyaidicnmfcmgbrib(), ((class_1703)var8).field_7763, var1, var2, var3, var7
                              )
                        )
                  );
               }
            );
         if (!this.bsebqkqzpdxnrggjhvu
            .bkctflqpmnptkckehdv(() -> bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv((bhchzcpptyvoksmewkr.benumylyzzmtucdkghr)var6.get()), 5000L)) {
            throw new IllegalStateException("Server did not confirm the inventory action");
         }
      } finally {
         bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw((bhchzcpptyvoksmewkr.benumylyzzmtucdkghr)var6.get());
      }
   }

   void busbuyzahblgicbusjp() {
      this.bsebqkqzpdxnrggjhvu.bkctflqpmnptkckehdv(bssjifcbliuubueddkh.bkctflqpmnptkckehdv.CLOSE, () -> {
         class_746 var0 = player();
         if (var0.field_7512 == var0.field_7498) {
            var0.method_7346();
         }
      });
   }

   void brjmflnnuwtobramjjj(String var1) {
      this.bsebqkqzpdxnrggjhvu.bkctflqpmnptkckehdv(bssjifcbliuubueddkh.bkctflqpmnptkckehdv.COMMAND, () -> player().field_3944.method_45730(var1));
      this.bsebqkqzpdxnrggjhvu.bupjcdexpmkvgzzrtxp(200L);
   }

   void bjsgadaoxdgypzjgjtj() {
      for (int var1 = 0; var1 < 4; var1++) {
         Object[] var2 = this.bsebqkqzpdxnrggjhvu
            .bkctflqpmnptkckehdv(
               () -> {
                  class_746 var0 = byrvqokxuminwmkfmqs().field_1724;
                  if (var0 == null) {
                     return null;
                  } else if (var0.field_7512 != var0.field_7498) {
                     return new Object[]{var0.field_7512, byrvqokxuminwmkfmqs().field_1755};
                  } else {
                     return byrvqokxuminwmkfmqs().field_1755 != null && !(byrvqokxuminwmkfmqs().field_1755 instanceof class_418)
                        ? new Object[]{var0.field_7512, byrvqokxuminwmkfmqs().field_1755}
                        : null;
                  }
               }
            );
         if (var2 == null) {
            return;
         }

         this.bsebqkqzpdxnrggjhvu.bkctflqpmnptkckehdv(bssjifcbliuubueddkh.bkctflqpmnptkckehdv.CLOSE, () -> {
            class_746 var1x = player();
            if (var1x.field_7512 == var2[0] && byrvqokxuminwmkfmqs().field_1755 == var2[1]) {
               if (var1x.field_7512 != var1x.field_7498) {
                  var1x.method_7346();
               } else if (byrvqokxuminwmkfmqs().field_1755 != null) {
                  byrvqokxuminwmkfmqs().field_1755.method_25419();
               }
            } else {
               throw new btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv();
            }
         });
         this.bsebqkqzpdxnrggjhvu.btaomodwytqnozbssan(2);
      }
   }

   boolean bvvjsfohvxmiundfxqx(String var1, long var2) {
      return this.bsebqkqzpdxnrggjhvu.bkctflqpmnptkckehdv(() -> !bagrdiehfoleyifnkvk().equals(var1), var2);
   }
}
