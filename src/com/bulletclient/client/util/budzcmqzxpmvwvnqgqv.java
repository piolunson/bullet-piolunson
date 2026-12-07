package com.bulletclient.client.util;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675.class_306;
import org.lwjgl.glfw.GLFW;

public final class budzcmqzxpmvwvnqgqv {
   private static final bnrixwrapfitbahpkvn beexvbcylzvixeulpoo = new bnrixwrapfitbahpkvn();

   private budzcmqzxpmvwvnqgqv() {
   }

   public static void bsxubcxqdnuuobulofm(long var0, int var2, int var3) {
      class_310 var4 = class_310.method_1551();
      if (var4 != null && var4.method_22683() != null && var4.method_22683().method_4490() == var0) {
         beexvbcylzvixeulpoo.bvvjsfohvxmiundfxqx(var0, var4.method_1569());
         beexvbcylzvixeulpoo.bvvjsfohvxmiundfxqx(var0, var2, var3);
      }
   }

   public static void bsxubcxqdnuuobulofm(long var0, boolean var2) {
      class_310 var3 = class_310.method_1551();
      if (var3 != null && var3.method_22683() != null && var3.method_22683().method_4490() == var0) {
         beexvbcylzvixeulpoo.bvvjsfohvxmiundfxqx(var0, var2);
      }
   }

   public static boolean bssjifcbliuubueddkh(class_304 var0) {
      class_310 var1 = class_310.method_1551();
      if (var1 != null && var1.method_22683() != null && var0 != null) {
         long var2 = var1.method_22683().method_4490();
         beexvbcylzvixeulpoo.bvvjsfohvxmiundfxqx(var2, var1.method_1569());
         if (var1.method_1569() && var2 != 0L) {
            class_306 var4 = ((KeyMappingAccessor)var0).getKey();
            if (var4 != null && var4.method_1444() >= 0) {
               int var5 = var4.method_1444();

               return switch (var4.method_1442()) {
                  case field_1668 -> var5 >= 32 && var5 <= 348 && GLFW.glfwGetKey(var2, var5) == 1;
                  case field_1672 -> var5 <= 7 && GLFW.glfwGetMouseButton(var2, var5) == 1;
                  case field_1671 -> beexvbcylzvixeulpoo.bsxubcxqdnuuobulofm(var2, var5);
                  default -> throw new MatchException(null, null);
               };
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean bjbptqiykpwbauuykcl() {
      class_310 var0 = class_310.method_1551();
      return var0 != null
         && var0.field_1690 != null
         && (
            bssjifcbliuubueddkh(var0.field_1690.field_1894)
               || bssjifcbliuubueddkh(var0.field_1690.field_1881)
               || bssjifcbliuubueddkh(var0.field_1690.field_1913)
               || bssjifcbliuubueddkh(var0.field_1690.field_1849)
               || bssjifcbliuubueddkh(var0.field_1690.field_1903)
               || bssjifcbliuubueddkh(var0.field_1690.field_1832)
               || bssjifcbliuubueddkh(var0.field_1690.field_1867)
         );
   }

   public static long baumerloqnyeukzqsva() {
      class_310 var0 = class_310.method_1551();
      if (var0 != null && var0.method_22683() != null) {
         beexvbcylzvixeulpoo.bvvjsfohvxmiundfxqx(var0.method_22683().method_4490(), var0.method_1569());
      }

      return beexvbcylzvixeulpoo.baumerloqnyeukzqsva();
   }

   public static boolean bfpqhgsnlhzdmbeofmw() {
      class_310 var0 = class_310.method_1551();
      return var0 != null
         && var0.field_1690 != null
         && (bjbptqiykpwbauuykcl() || bssjifcbliuubueddkh(var0.field_1690.field_1886) || bssjifcbliuubueddkh(var0.field_1690.field_1904));
   }
}
