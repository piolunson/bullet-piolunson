package com.bulletclient.client.util.cart;

import java.util.Objects;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_746;

public final class bqvfnbleutdmpguxhqn {
   private bqvfnbleutdmpguxhqn() {
   }

   public static bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_746 var0, Predicate<class_1799> var1, IntPredicate var2) {
      Objects.requireNonNull(var1);
      Objects.requireNonNull(var2);
      if (var0 == null) {
         return null;
      } else {
         class_1799 var3 = var0.method_6079();
         if (var1.test(var3)) {
            return new bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(class_1268.field_5810, -1, var3.method_7972());
         } else {
            class_1799 var4 = var0.method_6047();
            int var5 = var0.method_31548().method_67532();
            if (var1.test(var4)) {
               return new bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(class_1268.field_5808, var5, var4.method_7972());
            } else {
               for (int var6 = 0; var6 < 9; var6++) {
                  class_1799 var7 = var0.method_31548().method_5438(var6);
                  if (var1.test(var7)) {
                     class_1799 var8 = var7.method_7972();
                     if (!var2.test(var6)) {
                        return null;
                     }

                     return new bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(class_1268.field_5808, var6, var8);
                  }
               }

               return null;
            }
         }
      }
   }

   public static boolean benumylyzzmtucdkghr(class_746 var0, Predicate<class_1799> var1) {
      if (var0 == null) {
         return false;
      } else if (!var1.test(var0.method_6079()) && !var1.test(var0.method_6047())) {
         for (int var2 = 0; var2 < 9; var2++) {
            if (var1.test(var0.method_31548().method_5438(var2))) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public static int bfxqezogxjgsojjjzvw(class_746 var0, Predicate<class_1799> var1) {
      if (var0 == null) {
         return 0;
      } else {
         int var2 = 0;

         for (int var3 = 0; var3 < 9; var3++) {
            class_1799 var4 = var0.method_31548().method_5438(var3);
            if (var1.test(var4)) {
               var2 += var4.method_7947();
            }
         }

         return var2;
      }
   }

   public record bkctflqpmnptkckehdv(class_1268 hand, int slot, class_1799 expected) {
      public boolean stillHeld(class_746 var1) {
         return var1 != null
            && (this.hand == class_1268.field_5810 || var1.method_31548().method_67532() == this.slot)
            && class_1799.method_7973(this.expected, var1.method_5998(this.hand));
      }
   }
}
