package com.bulletclient.client.ui;

import com.bulletclient.client.util.bqkikojboqlzerjlvfe;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class botfyukitwjxupepajb {
   private static final bqkikojboqlzerjlvfe bbsvzwzqxieghbrvhhv = new bqkikojboqlzerjlvfe();
   private static final int brnolvgktwsqkcemrda = -3003590;

   private botfyukitwjxupepajb() {
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, class_437 var1) {
      class_310 var2 = class_310.method_1551();
      int var3 = var1.field_22789;
      int var4 = var1.field_22790;
      if (var2.method_53466() && var2.method_18506() == null && var3 >= 1 && var4 >= 1) {
         if (btqrcmqinkfxbqptkfu.bzkstwxwvmfnbzwwxya(var1)) {
            long var5 = System.nanoTime();
            bbsvzwzqxieghbrvhhv.bogltrkimytylbnqqve(var5);
            bqkikojboqlzerjlvfe.bkctflqpmnptkckehdv var7 = bbsvzwzqxieghbrvhhv.bgjteigzdwujuwlzuto(var5);
            if (!var7.visible()) {
               btqrcmqinkfxbqptkfu.bdyoawrbljahdmcyqqi(var1);
            } else {
               bkctflqpmnptkckehdv(var0, var3, var4, var7, bbsvzwzqxieghbrvhhv.progress());
            }
         }
      }
   }

   static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, bqkikojboqlzerjlvfe.bkctflqpmnptkckehdv var3, float var4) {
      float var5 = var3.brandOpacity();
      int var6 = Math.max(1, Math.min(var1 - 24, Math.round(var1 * 0.31F)));
      int var7 = Math.max(1, Math.min(var2 - 40, Math.round(var2 * 0.25F)));
      int var8 = brtrqdjaojhkiehriqq.bxxahpbipmllcftmlok(var6, var7);
      int var9 = Math.min(var7, Math.max(1, Math.round(var8 * 268.0F / 550.0F)));
      int var10 = (var1 - var8) / 2;
      int var11 = Math.round(var2 * 0.46F - var9 * 0.5F);
      var0.method_71048();
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, 0, 0, var1, var2, bqvfnbleutdmpguxhqn(395277, 0.985F * var3.scrimOpacity()));
      bdluwaykotlusfilabl.bvvjsfohvxmiundfxqx(
         var0, 0, var2 / 3, var1, var2 * 2 / 3, bqvfnbleutdmpguxhqn(395277, 0.0F), bqvfnbleutdmpguxhqn(2099219, 0.42F * var5)
      );
      var0.method_71048();
      if (!bpzotoruksazpirqayu.bkctflqpmnptkckehdv(var0, var1, var2, var5, var4)) {
         bdluwaykotlusfilabl.bvvjsfohvxmiundfxqx(
            var0, 0, var2 / 3, var1, var2 - var2 / 3, bqvfnbleutdmpguxhqn(-3003590, 0.0F), bqvfnbleutdmpguxhqn(-3003590, 0.18F * var5)
         );
      }

      var0.method_71048();
      bdluwaykotlusfilabl.bvvjsfohvxmiundfxqx(var0, 0, 0, var1, Math.max(1, var2 / 3), bqvfnbleutdmpguxhqn(0, 0.65F * var5), bqvfnbleutdmpguxhqn(0, 0.0F));
      var0.method_71048();
      if (!brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(var0, var10, var11, var8, var9, var5)) {
         brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(var0, (var1 - var9) / 2, var11, var9, var5);
      }
   }

   private static int bqvfnbleutdmpguxhqn(int var0, float var1) {
      return Math.round(Math.max(0.0F, Math.min(1.0F, var1)) * 255.0F) << 24 | var0 & 16777215;
   }
}
