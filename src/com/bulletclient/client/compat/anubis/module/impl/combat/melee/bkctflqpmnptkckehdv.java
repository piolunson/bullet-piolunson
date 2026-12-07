package com.bulletclient.client.compat.anubis.module.impl.combat.melee;

import com.bulletclient.client.compat.anubis.module.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh;
import com.bulletclient.client.module.modules.misc.bgwhwihbukxgcmfkmlw;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bkctflqpmnptkckehdv {
   private bkctflqpmnptkckehdv() {
   }

   public static boolean bkctflqpmnptkckehdv(class_746 var0, class_1297 var1) {
      if (var0 == null
         || !(var1 != var0 && var1 instanceof class_1309 var2)
         || !var2.method_5805()
         || var1.method_31481()
         || bgwhwihbukxgcmfkmlw.bguzchkgaerlcaaekld(var1)) {
         return false;
      } else {
         return !(var1 instanceof class_1657 var3)
            ? true
            : !var3.method_68878() && !var3.method_7325() && var0.method_7256(var3) && var0.field_3944.method_2871(var3.method_5667()) != null;
      }
   }

   public static float bkctflqpmnptkckehdv(class_1657 var0) {
      return var0.method_7261(0.5F);
   }

   public static int benumylyzzmtucdkghr(class_1657 var0) {
      return Math.max(0, class_3532.method_15386((1.0F - bkctflqpmnptkckehdv(var0)) * var0.method_7279()));
   }

   public static boolean bkctflqpmnptkckehdv(class_746 var0, class_243 var1, class_243 var2) {
      class_3965 var3 = var0.method_73183().method_17742(new class_3959(var1, var2, class_3960.field_17558, class_242.field_1348, var0));
      return var3.method_17783() == class_240.field_1333 || var3.method_17784().method_1025(var1) >= var1.method_1025(var2) - 0.001;
   }

   public static boolean bkctflqpmnptkckehdv(class_310 var0, class_3966 var1) {
      com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw var2 = bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(
         com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.class
      );
      if (var0.field_1724 != null
         && var0.field_1687 != null
         && var0.field_1761 != null
         && var2 != null
         && var1 != null
         && bkctflqpmnptkckehdv(var0.field_1724, var1.method_17782())
         && !(bkctflqpmnptkckehdv(var0.field_1724) < 1.0F)
         && !var0.field_1724.method_7325()
         && !var0.field_1724.method_6115()) {
         double var3 = var0.field_1724.method_55755();
         return !(var0.field_1724.method_33571().method_1025(var1.method_17784()) > var3 * var3)
               && bkctflqpmnptkckehdv(var0.field_1724, var0.field_1724.method_33571(), var1.method_17784())
            ? bssjifcbliuubueddkh.benumylyzzmtucdkghr(var2, bssjifcbliuubueddkh.bkctflqpmnptkckehdv.ATTACK, () -> {
               var0.field_1761.method_2918(var0.field_1724, var1.method_17782());
               var0.field_1724.method_6104(class_1268.field_5808);
               bbyqkpbgykuxfyclqxa.bvgzgwrclrwtmyyzdmz(var0.field_1724, var0.field_1687, var0.field_1724.field_6012);
            })
            : false;
      } else {
         return false;
      }
   }

   public static void bqvfnbleutdmpguxhqn(class_310 var0) {
      if (var0.field_1724 != null && var0.field_1687 != null) {
         bbyqkpbgykuxfyclqxa.bvgzgwrclrwtmyyzdmz(var0.field_1724, var0.field_1687, var0.field_1724.field_6012);
      }
   }
}
