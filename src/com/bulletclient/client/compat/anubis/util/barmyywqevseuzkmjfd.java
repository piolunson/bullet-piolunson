package com.bulletclient.client.compat.anubis.util;

import net.minecraft.class_310;
import net.minecraft.class_465;
import net.minecraft.class_490;

public final class barmyywqevseuzkmjfd {
   private barmyywqevseuzkmjfd() {
   }

   public static boolean bmxhdmsyyewusypwexs(class_310 var0) {
      if (var0 != null && var0.field_1724 != null) {
         com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw var1 = com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw.bygtulsjgbsqftvtjzq();
         if (var1 == null || !var1.blnkycjhotsdbmeggss()) {
            return false;
         } else if (!var1.bqsnigicpxetdqmcice() && !var1.busdwrbbhssrwpltfkl()) {
            boolean var2 = var1.beeqnmbxmvobylximjp() ? var0.field_1755 instanceof class_490 : var0.field_1755 instanceof class_465;
            return var2 && !com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw.bmmkgxmjvlxlvmqsszn(var0.field_1724);
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   public static void bprnrggxkjavxdbroxw(class_310 var0) {
      if (bmxhdmsyyewusypwexs(var0)) {
         throw new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr(
            "Waiting for the existing InvMove inventory barrier"
         );
      }
   }
}
