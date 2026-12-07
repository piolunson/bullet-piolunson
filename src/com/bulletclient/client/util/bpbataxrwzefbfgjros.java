package com.bulletclient.client.util;

import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_4597.class_4598;

public final class bpbataxrwzefbfgjros {
   private bpbataxrwzefbfgjros() {
   }

   public static void bkctflqpmnptkckehdv(WorldRenderContext var0, boolean var1, Runnable var2) {
      if (var0.matrices() != null && (class_4598)var0.consumers() != null) {
         boolean var3 = bgcwxjkavapwgrndxbe.bbhfrprvqiqlkbkfkru();
         boolean var4 = bgcwxjkavapwgrndxbe.bmhcdmnyrsojsrtmatw();

         try {
            bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var1);
            bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(true);
            var2.run();
         } finally {
            bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var3);
            bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(var4);
         }
      }
   }

   public static void bkctflqpmnptkckehdv(WorldRenderContext var0, List<class_243> var1, int var2) {
      if (var1 != null && !var1.stream().anyMatch(var0x -> !bsnsgoscledcgljnroo(var0x))) {
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var0.matrices(), (class_4598)var0.consumers(), var1, var2, 1.5F);
      }
   }

   public static void bkctflqpmnptkckehdv(WorldRenderContext var0, class_243 var1, int var2, String var3) {
      if (bsnsgoscledcgljnroo(var1)) {
         double var4 = 0.22;
         bkctflqpmnptkckehdv(var0, List.of(var1.method_1031(-var4, 0.0, 0.0), var1.method_1031(var4, 0.0, 0.0)), var2);
         bkctflqpmnptkckehdv(var0, List.of(var1.method_1031(0.0, -var4, 0.0), var1.method_1031(0.0, var4, 0.0)), var2);
         bkctflqpmnptkckehdv(var0, List.of(var1.method_1031(0.0, 0.0, -var4), var1.method_1031(0.0, 0.0, var4)), var2);
         if (var3 != null && !var3.isBlank()) {
            bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
               var0.matrices(), (class_4598)var0.consumers(), var1.method_1031(0.0, 0.4, 0.0), var3, var2, 0.6F, bgcwxjkavapwgrndxbe.bbhfrprvqiqlkbkfkru()
            );
         }
      }
   }

   private static boolean bsnsgoscledcgljnroo(class_243 var0) {
      return var0 != null && Double.isFinite(var0.field_1352) && Double.isFinite(var0.field_1351) && Double.isFinite(var0.field_1350);
   }
}
