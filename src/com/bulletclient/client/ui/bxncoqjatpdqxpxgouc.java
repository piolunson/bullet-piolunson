package com.bulletclient.client.ui;

import com.bulletclient.client.util.bajokeoqjahhbsxurqe;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class bxncoqjatpdqxpxgouc {
   private bxncoqjatpdqxpxgouc() {
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, class_327 var1, bxdqzobyltkxlokvcvp var2, int var3, int var4) {
      bkctflqpmnptkckehdv(var0, var1, var2.allOff(), "Turn all modules off", var3, var4, false);
      bkctflqpmnptkckehdv(
         var0,
         var1,
         var2.guiKey(),
         bajokeoqjahhbsxurqe.bqelqxkcvprkwmttokd() ? "GUI Key: ..." : "GUI Key: " + bajokeoqjahhbsxurqe.bvcrqbtnfivqwvjnrtb(),
         var3,
         var4,
         bajokeoqjahhbsxurqe.bqelqxkcvprkwmttokd()
      );
      bkctflqpmnptkckehdv(var0, var1, var2.configs(), "Configs", var3, var4, false);
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0, class_327 var1, bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv var2, String var3, int var4, int var5, boolean var6
   ) {
      boolean var7 = var2.contains(var4, var5);
      int var8 = bxlrbwggitbjmynjyzm.accent();
      int var9 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.bfakpgovapafljhfemt, var8, var6 ? 0.2F : (var7 ? 0.16F : 0.065F));
      bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(
         var0,
         var2.x(),
         var2.y(),
         var2.width(),
         var2.height(),
         5,
         var9,
         bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(352321535, var8, !var7 && !var6 ? 0.25F : 0.65F)
      );
      String var10 = bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var3, Math.max(0, var2.width() - 12));
      bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(
         var0,
         var1,
         var10,
         var2.x(),
         var2.width(),
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var2.y(), var2.height()),
         bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc
      );
   }

   public static boolean bkctflqpmnptkckehdv(class_437 var0, int var1) {
      if (var1 != 1 && var1 != 2) {
         return false;
      } else {
         com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
         com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
         bajokeoqjahhbsxurqe.boewcknyjsrrvspbaed();
         if (var1 == 1) {
            bduerghvnfxovuowvek.bkvzlyxkmsljovkjbgn();
         } else {
            bajokeoqjahhbsxurqe.bupjcdexpmkvgzzrtxp(var0);
            bmwotcneisoiblmrzis.tick();
         }

         return true;
      }
   }

   public static void benumylyzzmtucdkghr(class_332 var0, class_327 var1, int var2, int var3, int var4) {
      if (bajokeoqjahhbsxurqe.bqelqxkcvprkwmttokd()) {
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var0,
            var1,
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, bajokeoqjahhbsxurqe.bvebcjrphvedoxyismv(), Math.max(0, var4)),
            var2,
            var3,
            bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
         );
      }
   }
}
