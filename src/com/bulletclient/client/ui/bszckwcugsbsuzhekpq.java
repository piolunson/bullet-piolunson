package com.bulletclient.client.ui;

import net.minecraft.class_310;
import net.minecraft.class_332;

public final class bszckwcugsbsuzhekpq {
   private bszckwcugsbsuzhekpq() {
   }

   static int bkctflqpmnptkckehdv(float var0, boolean var1) {
      return bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bojhnlioptmdeivewmd, var0 * (var1 ? 0.65F : 1.0F));
   }

   static boolean brtrqdjaojhkiehriqq(class_332 var0) {
      return bkctflqpmnptkckehdv(
         var0,
         com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("ClickGUI") instanceof com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var2
            && var2.bazpjawosuvngxkyibo.bmwcsftxhkayxvxszyk()
      );
   }

   public static boolean bkctflqpmnptkckehdv(class_332 var0, boolean var1) {
      if (var1 && !StreamProofOverlay.btktsyzjpevueiiqpxe(var0) && class_310.method_1551().field_1690.method_57703() >= 1) {
         try {
            var0.method_71278();
         } catch (IllegalStateException var3) {
            if (!"Can only blur once per frame".equals(var3.getMessage())) {
               throw var3;
            }
         }

         return true;
      } else {
         return false;
      }
   }
}
