package com.bulletclient.client.util;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_1887;
import net.minecraft.class_243;
import net.minecraft.class_6880;
import net.minecraft.class_9278;
import net.minecraft.class_9304;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import net.minecraft.class_9698;
import net.minecraft.class_9701;
import net.minecraft.class_9711;
import net.minecraft.class_9723;
import net.minecraft.class_9726;
import net.minecraft.class_9733;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class bxchgglfuquhpchhwhf {
   private bxchgglfuquhpchhwhf() {
   }

   public static int bpskbznkvmhcbkdfnsl(class_1799 var0) {
      class_9278 var1 = (class_9278)var0.method_58694(class_9334.field_49649);
      if (var1 != null && !var1.method_57437().isEmpty()) {
         return var1.method_57437().size();
      } else {
         float var2 = bkctflqpmnptkckehdv(var0, class_9701.field_51676, 1.0F);
         return Float.isFinite(var2) ? Math.max(0, (int)var2) : 0;
      }
   }

   public static float bgwhohbsujpuiemlvcw(class_1799 var0) {
      return bkctflqpmnptkckehdv(var0, class_9701.field_51675, 0.0F);
   }

   public static bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1, float var2
   ) {
      if (var0 != null && var1 != null && Float.isFinite(var2)) {
         double var3 = var2 * (float) (Math.PI / 180.0);
         Quaternionf var5 = new Quaternionf().setAngleAxis(var3, var1.x(), var1.y(), var1.z());
         Vector3f var6 = new class_243(var0.x(), var0.y(), var0.z()).method_46409().rotate(var5);
         class_243 var7 = new class_243(var6.x(), var6.y(), var6.z()).method_1029().method_1021(3.15F);
         return Double.isFinite(var7.field_1352) && Double.isFinite(var7.field_1351) && Double.isFinite(var7.field_1350) && var7.method_1027() > 0.0
            ? new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var7.field_1352, var7.field_1351, var7.field_1350)
            : null;
      } else {
         return null;
      }
   }

   private static float bkctflqpmnptkckehdv(class_1799 var0, class_9331<List<class_9698<class_9723>>> var1, float var2) {
      int var3 = 0;
      class_9304 var4 = (class_9304)var0.method_58695(class_9334.field_49633, class_9304.field_49385);

      for (Entry var6 : var4.method_57539()) {
         List var7 = (List)((class_1887)((class_6880)var6.getKey()).comp_349()).comp_2689().method_58694(var1);
         if (var7 != null && !var7.isEmpty()) {
            if (++var3 > 1) {
               return Float.NaN;
            }

            for (class_9698 var9 : var7) {
               if (var9.comp_2681().isPresent()) {
                  return Float.NaN;
               }

               class_9723 var10 = (class_9723)var9.comp_2680();
               if (var10 instanceof class_9711 var12) {
                  var2 += var12.comp_2704().method_60188(var6.getIntValue());
               } else if (var10 instanceof class_9726 var13) {
                  var2 *= var13.comp_2734().method_60188(var6.getIntValue());
               } else {
                  if (!(var10 instanceof class_9733 var11)) {
                     return Float.NaN;
                  }

                  var2 = var11.comp_2750().method_60188(var6.getIntValue());
               }

               if (!Float.isFinite(var2)) {
                  return Float.NaN;
               }
            }
         }
      }

      return var2;
   }
}
