package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_9779;

public class btewvctgzwuxdhjclwb extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwehbgodznwcswwbbgd = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", 1.0, 0.5, 2.0, false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brdraojujisyiiwrtom = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Background", true)
   );

   public btewvctgzwuxdhjclwb() {
      super(
         "FPS",
         "Frames-per-second counter in the top-left corner",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.setEnabled(true);
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      class_327 var3 = bzymntlblsnqldtneim.biwzzcptwarlwsbpttu((float)this.bwehbgodznwcswwbbgd.bhjfvyxsgudcgswdbor());
      if (var3 != null) {
         String var4 = "FPS: " + this.bxlmatrogqhhngijwkl.method_47599();
         int var5 = bxlrbwggitbjmynjyzm.accent();
         int var6 = var3.method_1727(var4);
         float var7 = (float)this.bwehbgodznwcswwbbgd.bhjfvyxsgudcgswdbor();
         var1.method_51448().pushMatrix();
         var1.method_51448().scale(var7, var7);
         byte var8 = 4;
         byte var9 = 4;
         if (this.brdraojujisyiiwrtom.bmwcsftxhkayxvxszyk()) {
            com.bulletclient.client.ui.bvgzgwrclrwtmyyzdmz.bfxqezogxjgsojjjzvw(var1, var8 - 3, var9 - 3, var6 + 6, 9 + 6);
         }

         bzymntlblsnqldtneim.bvvjsfohvxmiundfxqx(var1, var3, var4, var8, var9, var5);
         var1.method_51448().popMatrix();
      }
   }
}
