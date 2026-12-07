package com.bulletclient.client.compat.anubis.module.impl.misc;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;

@Environment(EnvType.CLIENT)
public final class bfxqezogxjgsojjjzvw extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final int byhvlcqodmxdyseynel = 20;
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bkuzetgloyqnyldiljs = this.bkctflqpmnptkckehdv(
      "remove-existing", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Remove Existing", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bdgvtigfgiazuracmya = this.bkctflqpmnptkckehdv(
      "prevent-spawn", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Prevent Spawn", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bkvseunbazagkyitxet = this.bkctflqpmnptkckehdv(
      "armor-stands", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Armor Stands", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx busugkvussucgmynkpp = this.bkctflqpmnptkckehdv(
      "chest-minecarts", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Chest Minecarts", true)
   );
   private final List<class_1297> bqghrenjwlsjecvluoa = new ArrayList();

   public bfxqezogxjgsojjjzvw() {
      super(
         "anti-trap",
         "Anti Trap",
         "Allows you to escape from armor stands and chest minecarts.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bmptaypabtwkqrzonfw
      );
      this.brxpnmzptdkxjeztnus();
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bqghrenjwlsjecvluoa.clear();
      this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.event.impl.bhxqotgssmnhsolyerz.TYPE, this::bkctflqpmnptkckehdv);
      this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya.TYPE, this::onTick);
      if (this.bkuzetgloyqnyldiljs.bmwcsftxhkayxvxszyk()) {
         this.bsyjzzrshnzueruampu();
      }
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bqghrenjwlsjecvluoa.clear();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bqghrenjwlsjecvluoa.clear();
   }

   private void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.event.impl.bhxqotgssmnhsolyerz var1) {
      if (this.bdgvtigfgiazuracmya.bmwcsftxhkayxvxszyk()) {
         class_1297 var2 = var1.bttayomqqdisfawluxa;
         if (this.bvvjsfohvxmiundfxqx(var2)) {
            this.bqghrenjwlsjecvluoa.add(var2);
         }
      }
   }

   private void onTick(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya var1) {
      class_310 var2 = class_310.method_1551();
      class_638 var3 = var2.field_1687;
      class_746 var4 = var2.field_1724;
      if (var3 != null && var4 != null) {
         if (!this.bqghrenjwlsjecvluoa.isEmpty()) {
            for (class_1297 var6 : this.bqghrenjwlsjecvluoa) {
               class_1297 var7;
               if (!var6.method_31481()
                  && var6.method_73183() == var3
                  && ((var7 = var3.method_8469(var6.method_5628())) == null || var7 == var6)
                  && this.bvvjsfohvxmiundfxqx(var6)
                  && bkctflqpmnptkckehdv(var2, var4, var6)) {
                  var6.method_31472();
               }
            }

            this.bqghrenjwlsjecvluoa.clear();
         }

         if (var4.field_6012 % 20 == 0) {
            for (class_1297 var9 : this.bkctflqpmnptkckehdv(var2, var3, var4)) {
               var9.method_31472();
            }
         }
      } else {
         this.bqghrenjwlsjecvluoa.clear();
      }
   }

   private void bsyjzzrshnzueruampu() {
      class_310 var1 = class_310.method_1551();
      class_638 var2 = var1.field_1687;
      if (var2 != null) {
         List var3 = this.bkctflqpmnptkckehdv(var1, var2, var1.field_1724);

         for (class_1297 var5 : var3) {
            var5.method_31472();
         }

         if (!var3.isEmpty()) {
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               this,
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bvgzgwrclrwtmyyzdmz("Removed")
                  .bgwhwihbukxgcmfkmlw(" ")
                  .bgwhwihbukxgcmfkmlw(var3.size())
                  .bgwhwihbukxgcmfkmlw(var3.size() == 1 ? " trap entity" : " trap entities")
            );
         }
      }
   }

   private List<class_1297> bkctflqpmnptkckehdv(class_310 var1, class_638 var2, class_746 var3) {
      ArrayList var4 = new ArrayList();

      for (class_1297 var6 : var2.method_18112()) {
         if (this.bvvjsfohvxmiundfxqx(var6) && bkctflqpmnptkckehdv(var1, var3, var6)) {
            var4.add(var6);
         }
      }

      return var4;
   }

   private boolean bvvjsfohvxmiundfxqx(class_1297 var1) {
      if (var1 == null) {
         return false;
      } else {
         class_1299 var2 = var1.method_5864();
         return this.bkvseunbazagkyitxet.bmwcsftxhkayxvxszyk() && var2 == class_1299.field_6131
            ? true
            : this.busugkvussucgmynkpp.bmwcsftxhkayxvxszyk() && var2 == class_1299.field_6126;
      }
   }

   private static boolean bkctflqpmnptkckehdv(class_310 var0, class_746 var1, class_1297 var2) {
      if (var2 == var0.method_1560()) {
         return false;
      } else {
         return var1 == null ? true : var2 != var1 && !var2.method_5821(var1);
      }
   }
}
