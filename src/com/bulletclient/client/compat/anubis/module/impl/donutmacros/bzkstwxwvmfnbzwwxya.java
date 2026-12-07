package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class bzkstwxwvmfnbzwwxya extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final Logger bmlmhdxsnqhlvaycome = LoggerFactory.getLogger("Anubis");
   private static final int bcdiekdqauniittkeyu = 45;
   private static final int beguhfhsbumfoorcwvw = 13;
   private static final int boqgfhridzplzbsjfqj = 52;
   private static final int bndapuobjxdtbzsilbg = 53;
   private static final int brdjbwlxalwzjhxlhzb = 2;
   private static final long bzbodhijrdqtlwwpzkb = 250L;
   private static final long bhmpyfuooydjwfpbpxb = 5000L;
   private static final long bzyjtemdtidxagleccs = 4000L;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bhbjolscmezkcbijqqb = this.bkctflqpmnptkckehdv(
      "order-slot",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Order Slot (0 = first)", 0.0F, 0.0F, 44.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bsnageuikzjzbqhvrxe = this.bkctflqpmnptkckehdv(
      "pages", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Pages To Drop", 1.0F, 1.0F, 100.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bmvnovwskwjaigvyxkh = this.bkctflqpmnptkckehdv(
      "delay", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Drop Delay (s)", 0.5F, 0.25F, 5.0F).bvgzgwrclrwtmyyzdmz(0.25F)
   );
   private final btktsyzjpevueiiqpxe bmvlfcyjcrtiihjzwwk = new btktsyzjpevueiiqpxe(this, "RANKMC Order Dropper");
   private volatile boolean beloaqdwitadtrfxjvw;

   public bzkstwxwvmfnbzwwxya() {
      super(
         "order-dropper",
         "Order Dropper",
         "Opens one of your orders, collects it and drops the chosen number of pages, then turns off.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bcuesxoifukoikdxaqm
      );
      this.brxpnmzptdkxjeztnus();
   }

   @Override
   public boolean bhobugchdsaaunxcako() {
      return false;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null && var1.method_1562() != null) {
         int var2 = this.bhbjolscmezkcbijqqb.bgchnprwtirmjdwzuhn();
         int var3 = this.bsnageuikzjzbqhvrxe.bgchnprwtirmjdwzuhn();
         long var4 = (long)(this.bmvnovwskwjaigvyxkh.bxnuxyapljbjsoudumb() * 1000.0F);
         this.beloaqdwitadtrfxjvw = true;
         this.bmvlfcyjcrtiihjzwwk
            .bkctflqpmnptkckehdv(
               () -> {
                  try {
                     this.bkctflqpmnptkckehdv(new bvgzgwrclrwtmyyzdmz(this.bmvlfcyjcrtiihjzwwk), var2, var3, var4);
                  } catch (bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw var10) {
                     this.benumylyzzmtucdkghr(
                        com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                           .bssjifcbliuubueddkh(var10.getMessage())
                           .bgwhwihbukxgcmfkmlw(".")
                     );
                  } finally {
                     this.btktsyzjpevueiiqpxe(var1);
                  }
               },
               var2x -> {
                  bmlmhdxsnqhlvaycome.error("[Anubis] Order Dropper stopped", var2x);
                  this.benumylyzzmtucdkghr(
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bqvfnbleutdmpguxhqn("Stopped")
                        .bgwhwihbukxgcmfkmlw(": " + var2x)
                  );
                  this.btktsyzjpevueiiqpxe(var1);
               }
            );
      } else {
         this.benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Join a server first.")
         );
         this.blyosljivckuietwish();
      }
   }

   private void btktsyzjpevueiiqpxe(class_310 var1) {
      var1.execute(() -> {
         if (this.beloaqdwitadtrfxjvw && this.blnkycjhotsdbmeggss()) {
            this.setEnabled(false);
         }
      });
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.beloaqdwitadtrfxjvw = false;
      this.bmvlfcyjcrtiihjzwwk.bhuxhnxxrbwerwqeisb();
      bhchzcpptyvoksmewkr.bhchzcpptyvoksmewkr(this);
      if (this.blnkycjhotsdbmeggss()) {
         this.setEnabled(false);
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      boolean var1 = this.beloaqdwitadtrfxjvw;
      this.beloaqdwitadtrfxjvw = false;
      this.bmvlfcyjcrtiihjzwwk.bhuxhnxxrbwerwqeisb();
      class_746 var2 = class_310.method_1551().field_1724;
      if (var1 && var2 != null && var2.field_7512 != var2.field_7498) {
         bssjifcbliuubueddkh.bsxubcxqdnuuobulofm(this);
      }
   }

   private void bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz var1, int var2, int var3, long var4) {
      class_1799[] var6 = new class_1799[]{class_1799.field_8037};
      String var7 = this.bkctflqpmnptkckehdv(var1, var2, var6);
      int var8 = 0;
      int var9 = 0;

      for (int var10 = 0; var10 < var3; var10++) {
         if (!this.bmvlfcyjcrtiihjzwwk.<Boolean>bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz::bixuykhuwvjsdcaxaeb)) {
            var7 = this.bkctflqpmnptkckehdv(var1, var2, var6);
         }

         int[] var11 = this.bmvlfcyjcrtiihjzwwk.bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya::bfdyfdhtikbsjqxdjlj);

         for (int var12 = 0; var11[0] == 0 && var11[2] >= 0 && var12 < 2; var12++) {
            String var13 = var1.fingerprint();
            var1.bkctflqpmnptkckehdv(var11[2], 0, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP);
            var1.bvvjsfohvxmiundfxqx(var13, 4000L);
            this.bmvlfcyjcrtiihjzwwk.bupjcdexpmkvgzzrtxp(250L);
            var11 = this.bmvlfcyjcrtiihjzwwk.bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya::bfdyfdhtikbsjqxdjlj);
         }

         if (var11[0] == 0) {
            this.benumylyzzmtucdkghr(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bgwhwihbukxgcmfkmlw("The order is empty.")
            );
            break;
         }

         if (var11[1] < 0) {
            throw new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw("No Drop button in the collect menu");
         }

         String var14 = var1.fingerprint();
         var1.bkctflqpmnptkckehdv(var11[1], 0, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP);
         var8++;
         var9 += var11[0];
         if (var10 < var3 - 1) {
            var1.bvvjsfohvxmiundfxqx(var14, 4000L);
            this.bmvlfcyjcrtiihjzwwk.bupjcdexpmkvgzzrtxp(var4);
         }
      }

      this.bmvlfcyjcrtiihjzwwk.bupjcdexpmkvgzzrtxp(300L);
      var1.bjsgadaoxdgypzjgjtj();
      this.benumylyzzmtucdkghr(
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
            .bvgzgwrclrwtmyyzdmz("Dropped " + var8 + (var8 == 1 ? " page" : " pages"))
            .bgwhwihbukxgcmfkmlw(" (")
            .bgwhwihbukxgcmfkmlw(var9)
            .bgwhwihbukxgcmfkmlw(" items) from ")
            .brtrqdjaojhkiehriqq(var7)
            .bgwhwihbukxgcmfkmlw(".")
      );
   }

   private String bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz var1, int var2, class_1799[] var3) {
      if (!bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(this.bmvlfcyjcrtiihjzwwk, var1, this::benumylyzzmtucdkghr)) {
         throw new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw("Could not open Your Orders");
      } else {
         class_1799 var4 = this.bmvlfcyjcrtiihjzwwk.bkctflqpmnptkckehdv(() -> bvgzgwrclrwtmyyzdmz.barmyywqevseuzkmjfd(var2));
         if (bjbuqboszjjecjhwvtr.bgwhwihbukxgcmfkmlw(var4)) {
            throw new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw("There is no order in slot " + var2);
         } else {
            String var5 = var4.method_7964().getString();
            if (var3[0].method_7960()) {
               var3[0] = var4.method_7972();
            } else if (!var4.method_31574(var3[0].method_7909()) || !var5.equals(var3[0].method_7964().getString())) {
               var1.bjsgadaoxdgypzjgjtj();
               throw new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw(
                  "Slot " + var2 + " now holds a different order (" + var5 + "), stopped so nothing else is dropped"
               );
            }

            String var6 = var1.fingerprint();
            var1.bkctflqpmnptkckehdv(var2, 0, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP);
            if (!this.bmvlfcyjcrtiihjzwwk
               .bkctflqpmnptkckehdv(
                  () -> bvgzgwrclrwtmyyzdmz.bixuykhuwvjsdcaxaeb()
                     && !bjbuqboszjjecjhwvtr.bfnwcihedjnezayknum()
                     && !bvgzgwrclrwtmyyzdmz.bagrdiehfoleyifnkvk().equals(var6),
                  5000L
               )) {
               throw new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw("The order in slot " + var2 + " did not open");
            } else {
               this.bmvlfcyjcrtiihjzwwk.bupjcdexpmkvgzzrtxp(300L);
               int var7 = this.bmvlfcyjcrtiihjzwwk
                  .<Integer>bkctflqpmnptkckehdv(
                     () -> {
                        List var0 = bvgzgwrclrwtmyyzdmz.bmthgmwfgwnulgfkqus();

                        for (int var1x = 0; var1x < var0.size(); var1x++) {
                           if (!((class_1799)var0.get(var1x)).method_7960()
                              && bvgzgwrclrwtmyyzdmz.bfxqezogxjgsojjjzvw((class_1799)var0.get(var1x)).contains("collect")) {
                              return var1x;
                           }
                        }

                        return var0.size() > 13 && !((class_1799)var0.get(13)).method_7960() ? 13 : -1;
                     }
                  );
               if (var7 < 0) {
                  throw new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw("No Collect button in the order");
               } else {
                  String var8 = var1.fingerprint();
                  var1.bkctflqpmnptkckehdv(var7, 0, com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP);
                  if (!this.bmvlfcyjcrtiihjzwwk
                     .bkctflqpmnptkckehdv(
                        () -> bvgzgwrclrwtmyyzdmz.bixuykhuwvjsdcaxaeb()
                           && !bvgzgwrclrwtmyyzdmz.bagrdiehfoleyifnkvk().equals(var8)
                           && bvgzgwrclrwtmyyzdmz(bvgzgwrclrwtmyyzdmz.bmthgmwfgwnulgfkqus()) >= 0,
                        5000L
                     )) {
                     throw new bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw("The collect menu did not open");
                  } else {
                     this.bmvlfcyjcrtiihjzwwk.bupjcdexpmkvgzzrtxp(300L);
                     return var5;
                  }
               }
            }
         }
      }
   }

   private static int[] bfdyfdhtikbsjqxdjlj() {
      List var0 = bvgzgwrclrwtmyyzdmz.bmthgmwfgwnulgfkqus();
      int var1 = 0;

      for (int var2 = 0; var2 < 45 && var2 < var0.size(); var2++) {
         var1 += ((class_1799)var0.get(var2)).method_7947();
      }

      return new int[]{var1, bvgzgwrclrwtmyyzdmz(var0), bqvfnbleutdmpguxhqn(var0)};
   }

   private static int bqvfnbleutdmpguxhqn(List<class_1799> var0) {
      for (int var1 = 45; var1 < var0.size(); var1++) {
         class_1799 var2 = (class_1799)var0.get(var1);
         if (!var2.method_7960() && bvgzgwrclrwtmyyzdmz.bfxqezogxjgsojjjzvw(var2).contains("next")) {
            return var1;
         }
      }

      return var0.size() > 53 && ((class_1799)var0.get(53)).method_31574(class_1802.field_8107) ? 53 : -1;
   }

   private static int bvgzgwrclrwtmyyzdmz(List<class_1799> var0) {
      for (int var1 = 45; var1 < var0.size(); var1++) {
         class_1799 var2 = (class_1799)var0.get(var1);
         if (!var2.method_7960() && (var2.method_31574(class_1802.field_8878) || bvgzgwrclrwtmyyzdmz.bfxqezogxjgsojjjzvw(var2).equals("drop"))) {
            return var1;
         }
      }

      return var0.size() > 52 && ((class_1799)var0.get(52)).method_31574(class_1802.field_8878) ? 52 : -1;
   }

   private void benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var1) {
      com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, var1);
   }
}
