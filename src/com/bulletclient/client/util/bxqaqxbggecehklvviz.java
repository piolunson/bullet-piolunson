package com.bulletclient.client.util;

import net.minecraft.class_1922;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_3610;
import net.minecraft.class_638;

public final class bxqaqxbggecehklvviz implements class_1922 {
   private final class_638 blwmmpxzqpwotkoxwnq;
   private final bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr bfqybioojjkjfvyoism;
   private int bydvxlfbxhvzksiqkna = 256;
   private boolean bzizsxxzqsgezxppxpw = true;

   public bxqaqxbggecehklvviz(class_638 var1) {
      this(var1, new bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr(256));
   }

   public bxqaqxbggecehklvviz(class_638 var1, bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr var2) {
      this.blwmmpxzqpwotkoxwnq = var1;
      this.bfqybioojjkjfvyoism = var2;
   }

   public boolean complete() {
      return this.bzizsxxzqsgezxppxpw;
   }

   public class_2680 method_8320(class_2338 var1) {
      if (this.bydvxlfbxhvzksiqkna-- > 0 && this.bfqybioojjkjfvyoism.bjqebmtiszaxvmkawpg()) {
         class_2818 var2 = this.blwmmpxzqpwotkoxwnq
            .method_2935()
            .method_2857(var1.method_10263() >> 4, var1.method_10260() >> 4, class_2806.field_12803, false);
         if (var2 != null && !this.blwmmpxzqpwotkoxwnq.method_31606(var1)) {
            return var2.method_8320(var1);
         } else {
            this.bzizsxxzqsgezxppxpw = false;
            return class_2246.field_10499.method_9564();
         }
      } else {
         this.bzizsxxzqsgezxppxpw = false;
         return class_2246.field_10499.method_9564();
      }
   }

   public class_3610 method_8316(class_2338 var1) {
      return this.method_8320(var1).method_26227();
   }

   public class_2586 method_8321(class_2338 var1) {
      return null;
   }

   public int method_31605() {
      return this.blwmmpxzqpwotkoxwnq.method_31605();
   }

   public int method_31607() {
      return this.blwmmpxzqpwotkoxwnq.method_31607();
   }
}
