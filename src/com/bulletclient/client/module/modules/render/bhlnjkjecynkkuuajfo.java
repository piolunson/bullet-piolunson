package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import com.bulletclient.client.util.buuuwxrkhcvqfgqfdsm;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_9779;

public class bhlnjkjecynkkuuajfo extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final String bycyefdxueiwdrbaxgg = "BULLET";
   private static final String barrecojokogmqjuyyr = "v" + buuuwxrkhcvqfgqfdsm.bjihiaqmruypcxsgtcj();
   private static final float bmoincsfklbssccyqkj = 1600.0F;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bvsnaqgkmdzaygjsiqy = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Simple", "Simple", "Detailed")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bakzuezpboeemyymdyh = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", 1.0, 0.5, 2.0, false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bynzemlwhnoacibqqtc = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Background", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmtyyaxbxvayvveccqx = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Status Dot", true)
   );

   public bhlnjkjecynkkuuajfo() {
      super(
         "Watermark",
         "Client watermark in the bottom-right corner",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.setEnabled(true);
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      class_327 var3 = bzymntlblsnqldtneim.biwzzcptwarlwsbpttu((float)this.bakzuezpboeemyymdyh.bhjfvyxsgudcgswdbor());
      if (var3 != null) {
         String var4 = "";
         if (this.bvsnaqgkmdzaygjsiqy.bzasaihdbjxonxhsoky("Detailed") && this.bxlmatrogqhhngijwkl.field_1724 != null) {
            var4 = " | " + this.bxlmatrogqhhngijwkl.field_1724.method_5477().getString();
         }

         int var5 = bxlrbwggitbjmynjyzm.accent();
         int var6 = var3.method_1727("BULLET");
         int var7 = var3.method_1727(" " + barrecojokogmqjuyyr + var4);
         boolean var8 = this.bmtyyaxbxvayvveccqx.bmwcsftxhkayxvxszyk();
         int var9 = var8 ? 7 : 0;
         int var10 = var9 + var6 + var7;
         float var11 = (float)this.bakzuezpboeemyymdyh.bhjfvyxsgudcgswdbor();
         var1.method_51448().pushMatrix();
         var1.method_51448().scale(var11, var11);
         int var12 = (int)(var1.method_51421() / var11) - 8;
         int var13 = (int)(var1.method_51443() / var11) - 8;
         int var14 = var12 - var10;
         int var15 = var13 - 9;
         if (this.bynzemlwhnoacibqqtc.bmwcsftxhkayxvxszyk()) {
            com.bulletclient.client.ui.bvgzgwrclrwtmyyzdmz.bfxqezogxjgsojjjzvw(var1, var14 - 5, var15 - 4, var10 + 10, 9 + 7);
         }

         if (var8) {
            float var16 = (float)(System.currentTimeMillis() % 1600L) / 1600.0F;
            float var17 = 0.45F + 0.55F * (float)((Math.sin(var16 * Math.PI * 2.0) + 1.0) * 0.5);
            int var18 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bzymntlblsnqldtneim.bzodsyvifjxssdhzold(), var5, var17);
            bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, var14, var15 + 9 / 2 - 1, 3, 3, 1, var18);
         }

         if (this.bynzemlwhnoacibqqtc.bmwcsftxhkayxvxszyk()) {
            com.bulletclient.client.ui.bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(var1, var14 + var9 - 2, var15 - 2, var6 + 4, 9 + 3, var5, 1.0F);
         }

         bzymntlblsnqldtneim.bvvjsfohvxmiundfxqx(var1, var3, "BULLET", var14 + var9, var15, var5);
         bzymntlblsnqldtneim.bvvjsfohvxmiundfxqx(var1, var3, " " + barrecojokogmqjuyyr + var4, var14 + var9 + var6, var15, -1073741825);
         var1.method_51448().popMatrix();
      }
   }
}
