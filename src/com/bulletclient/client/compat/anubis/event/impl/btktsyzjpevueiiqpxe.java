package com.bulletclient.client.compat.anubis.event.impl;

import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_243;

@Environment(EnvType.CLIENT)
public final class btktsyzjpevueiiqpxe extends com.bulletclient.client.compat.anubis.event.bkctflqpmnptkckehdv {
   public static final com.bulletclient.client.compat.anubis.event.bzkstwxwvmfnbzwwxya<btktsyzjpevueiiqpxe> TYPE = new com.bulletclient.client.compat.anubis.event.bzkstwxwvmfnbzwwxya<>(
      "PlayerMoveEvent", btktsyzjpevueiiqpxe::new, 16
   );
   public double bfohbwvyecykoggyrai;
   public double bjxdqckuiesknxsfats;
   public double bucesqkqtpivjgfahau;

   private btktsyzjpevueiiqpxe() {
   }

   public static void bkctflqpmnptkckehdv(class_243 var0, Consumer<class_243> var1) {
      if (!TYPE.bylqppvrivjcegolaag()) {
         var1.accept(var0);
      } else {
         btktsyzjpevueiiqpxe var2 = TYPE.bhobugchdsaaunxcako.bprnrggxkjavxdbroxw();
         var2.bfohbwvyecykoggyrai = var0.field_1352;
         var2.bjxdqckuiesknxsfats = var0.field_1351;
         var2.bucesqkqtpivjgfahau = var0.field_1350;
         var2.bzujzkwqutjsgvveokp();

         try {
            TYPE.bkctflqpmnptkckehdv(var2);
            if (var2.batqmzqcbmuzfjtbnmu()) {
               return;
            }

            if (Double.isFinite(var2.bfohbwvyecykoggyrai) && Double.isFinite(var2.bjxdqckuiesknxsfats) && Double.isFinite(var2.bucesqkqtpivjgfahau)) {
               class_243 var3 = var2.bfohbwvyecykoggyrai == var0.field_1352
                     && var2.bjxdqckuiesknxsfats == var0.field_1351
                     && var2.bucesqkqtpivjgfahau == var0.field_1350
                  ? var0
                  : new class_243(var2.bfohbwvyecykoggyrai, var2.bjxdqckuiesknxsfats, var2.bucesqkqtpivjgfahau);
               var1.accept(var3);
               TYPE.benumylyzzmtucdkghr(var2);
               return;
            }
         } finally {
            TYPE.bhobugchdsaaunxcako.bfxqezogxjgsojjjzvw(var2);
         }
      }
   }
}
