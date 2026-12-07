package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.util.bmqmfqogakvudmvtccj;
import com.bulletclient.client.util.buphptjzjlldxmodtra;
import com.bulletclient.client.util.bvvvguzjwffplwwtmfd;
import com.bulletclient.client.util.bxwlybysczeylusiyzo;
import net.minecraft.class_1263;
import net.minecraft.class_1747;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_2611;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;

public final class bzkstwxwvmfnbzwwxya extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bzkstwxwvmfnbzwwxya buylivizaxruiomcoal;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnvbgecxbkzfmkggfqg = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Sneak Placement Bypass", true)
   );

   public bzkstwxwvmfnbzwwxya() {
      super(
         "NoInteract",
         "Blocks ordinary right-clicks on received storage; sneak with a block to place",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      buylivizaxruiomcoal = this;
   }

   public static boolean bzdjkoqvvlnsdxswwvb() {
      bzkstwxwvmfnbzwwxya var0 = buylivizaxruiomcoal;
      if (var0 != null
         && var0.blnkycjhotsdbmeggss()
         && var0.bxlmatrogqhhngijwkl.field_1687 != null
         && var0.bxlmatrogqhhngijwkl.field_1724 != null
         && var0.bxlmatrogqhhngijwkl.method_1562() != null
         && var0.bxlmatrogqhhngijwkl.field_1755 == null
         && bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(var0)
         && var0.bxlmatrogqhhngijwkl.field_1765 instanceof class_3965 var1) {
         class_2338 var7 = var1.method_17777();
         if (var1.method_17783() != class_240.field_1332) {
            return false;
         } else if (!bxwlybysczeylusiyzo.botfyukitwjxupepajb(var0.bxlmatrogqhhngijwkl.field_1687)
            .contains(buphptjzjlldxmodtra.bhchzcpptyvoksmewkr(var7.method_10263() >> 4, var7.method_10260() >> 4))) {
            return false;
         } else {
            class_2818 var3 = var0.bxlmatrogqhhngijwkl
               .field_1687
               .method_2935()
               .method_2857(var7.method_10263() >> 4, var7.method_10260() >> 4, class_2806.field_12803, false);
            if (var3 == null) {
               return false;
            } else {
               class_2586 var4 = (class_2586)var3.method_12214().get(var7);
               boolean var5 = var4 instanceof class_1263 || var4 instanceof class_2611;
               boolean var6 = var0.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909() instanceof class_1747
                  || var0.bxlmatrogqhhngijwkl.field_1724.method_6079().method_7909() instanceof class_1747;
               return bvvvguzjwffplwwtmfd.benumylyzzmtucdkghr(
                  true, true, var5, var0.bnvbgecxbkzfmkggfqg.bmwcsftxhkayxvxszyk(), var0.bxlmatrogqhhngijwkl.field_1724.method_5715(), var6
               );
            }
         }
      } else {
         return false;
      }
   }
}
