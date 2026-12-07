package com.bulletclient.client.compat.anubis.bridge;

import com.bulletclient.client.compat.anubis.util.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe;
import com.bulletclient.client.util.bndngovepvzafusnezu;
import java.util.Locale;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2591;
import net.minecraft.class_2596;
import net.minecraft.class_2622;
import net.minecraft.class_2666;
import net.minecraft.class_2672;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5218;
import net.minecraft.class_638;
import net.minecraft.class_642;
import net.minecraft.class_7923;
import net.minecraft.class_6603.class_6605;

public final class benumylyzzmtucdkghr {
   private benumylyzzmtucdkghr() {
   }

   public static void bqvfnbleutdmpguxhqn(class_2596<?> var0, Object var1) {
      class_310 var2 = class_310.method_1551();
      if (var0 != null && var2.field_1687 != null && var1 != null && var1 == var2.method_1562()) {
         class_638 var3 = var2.field_1687;
         if (var0 instanceof class_2666 var8) {
            bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
               var3, btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var8.comp_1726()), btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var8.comp_1726())
            );
         } else if (var0 instanceof class_2622 || var0 instanceof class_2672) {
            String var4 = var2.field_1687.method_27983().method_29177().toString();
            String var5 = bkctflqpmnptkckehdv(var2, var1);
            if (var0 instanceof class_2622 var6) {
               bkctflqpmnptkckehdv(var3, var5, var4, var6.method_11293(), var6.method_11291(), var6.method_11290());
            } else if (var0 instanceof class_2672 var7) {
               var7.method_38598()
                  .method_38587(var7.method_11523(), var7.method_11524())
                  .accept((class_6605)(var3x, var4x, var5x) -> bkctflqpmnptkckehdv(var3, var5, var4, var3x, var4x, var5x));
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(Object var0, String var1, String var2, class_2338 var3, class_2591<?> var4, class_2487 var5) {
      if (var3 != null && var4 != null) {
         class_2960 var6 = class_7923.field_41181.method_10221(var4);
         String var7 = var5 == null ? "{}" : var5.method_10553().toString();
         bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
            var0, var1, var2, var3.method_10263(), var3.method_10264(), var3.method_10260(), var6 == null ? "minecraft:unknown" : var6.toString(), var7
         );
      }
   }

   private static String bkctflqpmnptkckehdv(class_310 var0, Object var1) {
      class_642 var2 = var0.method_1558();
      if (var2 != null && var2.field_3761 != null && !var2.field_3761.isBlank()) {
         return bndngovepvzafusnezu.bcrjzecsrhrdfmjliwi("server:" + var2.field_3761.trim().toLowerCase(Locale.ROOT));
      } else {
         return var0.method_1576() != null
            ? bndngovepvzafusnezu.bcrjzecsrhrdfmjliwi("local:" + var0.method_1576().method_27050(class_5218.field_24188).toAbsolutePath().normalize())
            : bndngovepvzafusnezu.bcrjzecsrhrdfmjliwi("session:" + System.identityHashCode(var1));
      }
   }
}
