package com.bulletclient.client.util;

import net.minecraft.class_2246;
import net.minecraft.class_2302;
import net.minecraft.class_2350;
import net.minecraft.class_2393;
import net.minecraft.class_2680;
import net.minecraft.class_2758;
import net.minecraft.class_2769;
import net.minecraft.class_5689;
import net.minecraft.class_5691;
import net.minecraft.class_7923;

public final class bunsbqrjerpffpbsjyq {
   private bunsbqrjerpffpbsjyq() {
   }

   public static boolean bimobfjadcpavqmkrgb(class_2680 var0) {
      return var0.method_27852(class_2246.field_9993)
         || var0.method_27852(class_2246.field_10463)
         || var0.method_27852(class_2246.field_10566)
         || var0.method_27852(class_2246.field_10219)
         || var0.method_27852(class_2246.field_28048)
         || var0.method_26204() instanceof class_2302
         || var0.method_27852(class_2246.field_9974)
         || var0.method_27852(class_2246.field_10302)
         || var0.method_27852(class_2246.field_16999)
         || var0.method_27852(class_2246.field_43228);
   }

   public static bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(class_2680 var0, int var1, int var2, int var3) {
      if (!bimobfjadcpavqmkrgb(var0)) {
         return null;
      } else {
         bzabxccfmtvhlygaguo.bvvjsfohvxmiundfxqx var4 = new bzabxccfmtvhlygaguo.bvvjsfohvxmiundfxqx(var1, var2, var3);
         if (var0.method_27852(class_2246.field_9993)) {
            return new bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw(
               var4, bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.KELP, 0, (Integer)var0.method_11654(class_2393.field_22509)
            );
         } else if (var0.method_27852(class_2246.field_10463)) {
            return new bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw(var4, bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.KELP, 0, 26);
         } else if (var0.method_27852(class_2246.field_10566) || var0.method_27852(class_2246.field_10219)) {
            return new bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw(
               var4, bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.GRASS, 0, var0.method_27852(class_2246.field_10566) ? 0 : 1
            );
         } else if (var0.method_27852(class_2246.field_28048)) {
            class_5691 var8 = (class_5691)var0.method_11654(class_5689.field_28051);
            return var8 != class_5691.field_28065 && var8 != class_5691.field_28066
               ? null
               : new bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw(
                  var4,
                  bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.DRIPSTONE,
                  var0.method_11654(class_5689.field_28050) == class_2350.field_11036 ? 1 : 2,
                  var8 == class_5691.field_28065 ? 0 : 1
               );
         } else {
            if (var0.method_26204() instanceof class_2302
               || var0.method_27852(class_2246.field_9974)
               || var0.method_27852(class_2246.field_10302)
               || var0.method_27852(class_2246.field_16999)
               || var0.method_27852(class_2246.field_43228)) {
               for (class_2769 var6 : var0.method_28501()) {
                  if (var6 instanceof class_2758 var7 && "age".equals(var6.method_11899())) {
                     return new bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw(
                        var4,
                        bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.CROP,
                        class_7923.field_41175.method_10206(var0.method_26204()),
                        (Integer)var0.method_11654(var7)
                     );
                  }
               }
            }

            return null;
         }
      }
   }
}
