package com.bulletclient.client.util;

import java.util.Map;
import java.util.Objects;
import net.minecraft.class_2583;
import net.minecraft.class_5223;
import net.minecraft.class_5224;
import net.minecraft.class_5348;
import net.minecraft.class_5481;

public final class bdrblnozuqiwctakpwm {
   private final Map<Integer, bdrblnozuqiwctakpwm.bkctflqpmnptkckehdv> bdvwdwafetdgiknolvy;
   private final bdrblnozuqiwctakpwm.bkctflqpmnptkckehdv bgafoczwpjeyylphivw;

   public bdrblnozuqiwctakpwm(Map<Integer, bdrblnozuqiwctakpwm.bkctflqpmnptkckehdv> var1, bdrblnozuqiwctakpwm.bkctflqpmnptkckehdv var2) {
      this.bdvwdwafetdgiknolvy = Map.copyOf(var1);
      this.bgafoczwpjeyylphivw = (bdrblnozuqiwctakpwm.bkctflqpmnptkckehdv)Objects.requireNonNull(var2);
   }

   public float bgqurtxjxahwllrsdlj(int var1, boolean var2) {
      bdrblnozuqiwctakpwm.bkctflqpmnptkckehdv var3 = (bdrblnozuqiwctakpwm.bkctflqpmnptkckehdv)this.bdvwdwafetdgiknolvy
         .getOrDefault(var1, this.bgafoczwpjeyylphivw);
      return var2 ? var3.bold() : var3.regular();
   }

   public int width(String var1) {
      if (var1 == null) {
         return 0;
      } else {
         float[] var2 = new float[]{0.0F};
         class_5223.method_27479(var1, class_2583.field_24360, this.brtrqdjaojhkiehriqq(var2));
         return (int)Math.ceil(var2[0]);
      }
   }

   public int width(class_5348 var1) {
      float[] var2 = new float[]{0.0F};
      class_5223.method_27476(var1, class_2583.field_24360, this.brtrqdjaojhkiehriqq(var2));
      return (int)Math.ceil(var2[0]);
   }

   public int width(class_5481 var1) {
      float[] var2 = new float[]{0.0F};
      var1.accept(this.brtrqdjaojhkiehriqq(var2));
      return (int)Math.ceil(var2[0]);
   }

   private class_5224 brtrqdjaojhkiehriqq(float[] var1) {
      return (var2, var3, var4) -> {
         var1[0] += this.bgqurtxjxahwllrsdlj(var4, var3.method_10984());
         return true;
      };
   }

   public String bfxqezogxjgsojjjzvw(String var1, int var2, boolean var3) {
      if (var2 < 0) {
         return "";
      } else {
         float[] var4 = new float[]{0.0F};
         int[] var5 = new int[]{var3 ? var1.length() : 0};
         class_5224 var6 = (var5x, var6x, var7) -> {
            float var8 = var4[0] + this.bgqurtxjxahwllrsdlj(var7, var6x.method_10984());
            if (var8 > var2) {
               return false;
            } else {
               var4[0] = var8;
               var5[0] = var3 ? var5x : var5x + Character.charCount(var7);
               return true;
            }
         };
         if (var3) {
            class_5223.method_27478(var1, class_2583.field_24360, var6);
         } else {
            class_5223.method_27474(var1, class_2583.field_24360, var6);
         }

         return var3 ? var1.substring(var5[0]) : var1.substring(0, var5[0]);
      }
   }

   public record bkctflqpmnptkckehdv(float regular, float bold) {
      public bkctflqpmnptkckehdv(float regular, float bold) {
         if (Float.isFinite(regular) && Float.isFinite(bold) && !(regular < 0.0F) && !(bold < 0.0F)) {
            this.regular = regular;
            this.bold = bold;
         } else {
            throw new IllegalArgumentException("Invalid glyph advance");
         }
      }
   }
}
