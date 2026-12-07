package com.bulletclient.client.util;

import com.bulletclient.client.mixin.ServerboundInteractPacketAccessor;
import net.minecraft.class_1268;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_2824.class_5908;

public final class bimjbuciowzntxemaum {
   private bimjbuciowzntxemaum() {
   }

   public static boolean bobwzwehhhdsnmvhjhg(class_2596<?> var0) {
      if (var0 instanceof class_2824 var1) {
         bimjbuciowzntxemaum.bkctflqpmnptkckehdv var2 = new bimjbuciowzntxemaum.bkctflqpmnptkckehdv();
         var1.method_34209(var2);
         return var2.bkqgouhjkyzmpkakjfa;
      } else {
         return false;
      }
   }

   public static Integer btaomodwytqnozbssan(class_2596<?> var0) {
      return bobwzwehhhdsnmvhjhg(var0) ? ((ServerboundInteractPacketAccessor)var0).bullet$getEntityId() : null;
   }

   private static final class bkctflqpmnptkckehdv implements class_5908 {
      private boolean bkqgouhjkyzmpkakjfa;

      public void method_34218() {
         this.bkqgouhjkyzmpkakjfa = true;
      }

      public void method_34219(class_1268 var1) {
      }

      public void method_34220(class_1268 var1, class_243 var2) {
      }
   }
}
