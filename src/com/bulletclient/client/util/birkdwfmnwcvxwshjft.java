package com.bulletclient.client.util;

import net.minecraft.class_1713;
import net.minecraft.class_2813;
import net.minecraft.class_2885;
import net.minecraft.class_310;
import net.minecraft.class_3965;

public final class birkdwfmnwcvxwshjft {
   private birkdwfmnwcvxwshjft() {
   }

   public static void bkctflqpmnptkckehdv(int var0, int var1, int var2, bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv var3) {
      class_310 var4 = class_310.method_1551();

      class_1713 var5 = switch (var3) {
         case THROW -> class_1713.field_7795;
         case SWAP -> class_1713.field_7791;
         default -> class_1713.field_7790;
      };
      var4.field_1761.method_2906(var0, var1, var2, var5, var4.field_1724);
   }

   public static birkdwfmnwcvxwshjft.benumylyzzmtucdkghr bdratrbhkavtflktchi(Object var0) {
      return var0 instanceof class_2813 var1
         ? new birkdwfmnwcvxwshjft.benumylyzzmtucdkghr(var1.comp_3842(), var1.comp_3843(), var1.comp_3844(), var1.comp_3845(), var1.comp_3846().name())
         : null;
   }

   public static birkdwfmnwcvxwshjft.bkctflqpmnptkckehdv bmwotcneisoiblmrzis(Object var0) {
      if (var0 instanceof class_2885 var1) {
         class_3965 var2 = var1.method_12543();
         return new birkdwfmnwcvxwshjft.bkctflqpmnptkckehdv(var2.method_17777().method_10063(), var2.method_17780().ordinal(), var1.method_12546().ordinal());
      } else {
         return null;
      }
   }

   public record benumylyzzmtucdkghr(int container, int state, int slot, int button, String action) {
   }

   public record bkctflqpmnptkckehdv(long position, int face, int hand) {
   }
}
