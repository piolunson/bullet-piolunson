package com.bulletclient.client.util;

import net.minecraft.class_238;
import net.minecraft.class_243;

public record brvxeocqafgvnnsoels(class_243 head, class_243 movement) {
   private static final double HEIGHT = 2.0;
   private static final double HORIZONTAL_RADIUS = 1.75;
   private static final double HEIGHT_TOLERANCE = 1.0;
   private static final int MAX_LEAD_TICKS = 8;

   public static brvxeocqafgvnnsoels from(class_238 var0, class_243 var1) {
      class_243 var2 = var0.method_1005();
      return new brvxeocqafgvnnsoels(new class_243(var2.field_1352, var0.field_1325, var2.field_1350), var1);
   }

   public class_243 pointAt(int var1, double var2) {
      return this.head.method_1019(this.movement.method_1021(Math.min(8, var1))).method_1031(0.0, 2.0 + var2, 0.0);
   }

   public double score(class_243 var1, int var2) {
      class_243 var3 = var1.method_1020(this.pointAt(var2, 0.0));
      double var4 = var3.method_37268();
      return !(var4 > 3.0625) && !(Math.abs(var3.field_1351) > 1.0) ? -var4 - 0.4 * var3.field_1351 * var3.field_1351 : Double.NEGATIVE_INFINITY;
   }
}
