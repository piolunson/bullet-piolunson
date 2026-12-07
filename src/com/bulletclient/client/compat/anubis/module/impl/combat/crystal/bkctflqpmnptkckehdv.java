package com.bulletclient.client.compat.anubis.module.impl.combat.crystal;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public final class bkctflqpmnptkckehdv {
   private bkctflqpmnptkckehdv() {
   }

   public static boolean bkctflqpmnptkckehdv(class_310 var0, class_304 var1) {
      if (var0 != null && var1 != null && var0.method_22683() != null) {
         class_306 var2 = ((KeyMappingAccessor)var1).getKey();
         return var2.method_1442() == class_307.field_1672
            ? var2.method_1444() >= 0 && var2.method_1444() <= 7 && GLFW.glfwGetMouseButton(var0.method_22683().method_4490(), var2.method_1444()) == 1
            : var2.method_1442() == class_307.field_1668 && var2.method_1444() >= 0 && class_3675.method_15987(var0.method_22683(), var2.method_1444());
      } else {
         return false;
      }
   }
}
