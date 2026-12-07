package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bmyfemfxfasanleibfs;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import java.util.List;
import net.minecraft.class_1799;

public final class bduerghvnfxovuowvek {
   private bduerghvnfxovuowvek() {
   }

   public static int bkvzlyxkmsljovkjbgn() {
      List var0 = List.copyOf(com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bzcgqmklwfcuxwwhrfq());
      int var1 = 0;
      int var2 = 0;
      boolean var3 = buildzptucejjuytrjl.btbpqcgjetqqevrfjud();
      buildzptucejjuytrjl.bhcptxmfkkfatanvrjg(true);

      try {
         for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var5 : var0) {
            try {
               if (var5.bhlbjwbsffigvldrbic() == null) {
                  if (var5.bskzrjfcvtzugwlbewp()) {
                     var5.bsmtgtulcwfvyfyzmlv();
                  }

                  boolean var6 = var5.bwtxdlnjqpwawhegmmd();
                  if (var5.bxinoqzkznlxrsfwpll() || var6 && var5.bevhdrdxcaanqqemhim()) {
                     var1++;
                     if (var6) {
                        var5.bupjcdexpmkvgzzrtxp(false);
                     } else {
                        var5.setEnabled(false);
                     }
                  }
               }
            } catch (RuntimeException var10) {
               var2++;
               bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("All-off cleanup failed: " + var5.bbmhjtpwzmcvrguvfwy());
            }
         }
      } finally {
         com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.bupjcdexpmkvgzzrtxp();
         byulykeufmoxkldhaiw.betqbtmzvvdkgfeyvpn();
         bdouxrpiozhfqfxdiem.bjgfvduhtzqqfjxgire();
         buildzptucejjuytrjl.bhcptxmfkkfatanvrjg(var3);
         ConfigManager.save();
      }

      buildzptucejjuytrjl.benumylyzzmtucdkghr(
         null,
         "Modules",
         var2 > 0 ? "Module cleanup had " + var2 + " cleanup error(s)." : (var1 == 0 ? "No other modules were on." : "Modules turned off. HUD kept."),
         bxlrbwggitbjmynjyzm.accent() & 16777215,
         class_1799.field_8037
      );
      if (var1 > 0) {
         bmwotcneisoiblmrzis.bpskbznkvmhcbkdfnsl(false);
      }

      return var1;
   }
}
