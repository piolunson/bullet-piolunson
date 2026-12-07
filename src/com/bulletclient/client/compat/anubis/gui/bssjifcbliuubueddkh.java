package com.bulletclient.client.compat.anubis.gui;

import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bssjifcbliuubueddkh {
   private static final int bvhdjmsvuhqqcqkrway = 16;

   private bssjifcbliuubueddkh() {
   }

   public static class_2338 bkctflqpmnptkckehdv(class_1922 var0, class_243 var1, class_243 var2, int var3, class_3726 var4) {
      double var5 = Math.clamp(var3, 1, 16) * 16.0;
      class_243 var7 = var1.method_1019(var2.method_1029().method_1021(var5));
      class_3965 var8 = var0.method_17742(new class_3959(var1, var7, class_3960.field_17559, class_242.field_1348, var4));
      return var8.method_17783() == class_240.field_1332 && !var8.method_17781() ? var8.method_17777().method_10093(var8.method_17780()) : null;
   }
}
