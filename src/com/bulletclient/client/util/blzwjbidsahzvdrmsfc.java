package com.bulletclient.client.util;

import net.minecraft.class_310;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public final class blzwjbidsahzvdrmsfc {
   private blzwjbidsahzvdrmsfc() {
   }

   public static Matrix4f bouleepqclkwuvrubig() {
      return new Matrix4f().rotation(new Quaternionf(class_310.method_1551().field_1773.method_19418().method_23767()).conjugate());
   }

   public static Matrix4f projection() {
      Matrix4f var0 = bkdxymtukwmadcugxhg.bdbiszdubeynnwxpfec();
      if (var0 != null) {
         return var0;
      } else {
         class_310 var1 = class_310.method_1551();
         float var2 = com.bulletclient.client.module.modules.render.biwzzcptwarlwsbpttu.bszckwcugsbsuzhekpq(
            ((Integer)var1.field_1690.method_41808().method_41753()).intValue()
         );
         return var1.field_1773.method_22973(var2);
      }
   }

   public static Matrix4f bkxuwhhzqafbbdtxsec() {
      return projection().mul(bouleepqclkwuvrubig());
   }

   public static double bsdxyariogyzyqjflvk() {
      return Math.toDegrees(2.0 * Math.atan(1.0 / Math.abs(projection().m11())));
   }
}
