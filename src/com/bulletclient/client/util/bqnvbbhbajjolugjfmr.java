package com.bulletclient.client.util;

import net.minecraft.class_310;

public final class bqnvbbhbajjolugjfmr {
   private bqnvbbhbajjolugjfmr() {
   }

   public static int bkctflqpmnptkckehdv(bqnvbbhbajjolugjfmr.bkctflqpmnptkckehdv var0) {
      class_310 var1 = class_310.method_1551();
      if (var1 == null) {
         return 0;
      } else if (!var1.method_18854()) {
         var1.execute(() -> bkctflqpmnptkckehdv(var0));
         return 1;
      } else {
         int var2 = 0;

         try {
            com.bulletclient.client.compat.anubis.bridge.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var0 != bqnvbbhbajjolugjfmr.bkctflqpmnptkckehdv.DISCONNECT);
         } catch (RuntimeException var13) {
            var2++;
         }

         try {
            if (var0 == bqnvbbhbajjolugjfmr.bkctflqpmnptkckehdv.PANIC) {
               brrfswgehnjyvsidgjf.boaaprbgylwfknkioeb();
            } else {
               brrfswgehnjyvsidgjf.btewvctgzwuxdhjclwb();
            }
         } catch (RuntimeException var12) {
            var2++;
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Inventory utility session cleanup did not complete.");
         }

         try {
            com.bulletclient.client.module.modules.donutsmp.bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var0 == bqnvbbhbajjolugjfmr.bkctflqpmnptkckehdv.DISCONNECT);
         } catch (RuntimeException var11) {
            var2++;
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Packet metadata session cleanup did not complete.");
         }

         try {
            com.bulletclient.client.module.modules.donutsmp.bxdqzobyltkxlokvcvp.btewvctgzwuxdhjclwb();
         } catch (RuntimeException var10) {
            var2++;
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Stash history session cleanup did not complete.");
         }

         try {
            com.bulletclient.client.module.modules.donutsmp.bhxqotgssmnhsolyerz.btewvctgzwuxdhjclwb();
         } catch (RuntimeException var9) {
            var2++;
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Privacy display session cleanup did not complete.");
         }

         try {
            com.bulletclient.client.module.modules.donutsmp.bvvjsfohvxmiundfxqx.btewvctgzwuxdhjclwb();
         } catch (RuntimeException var8) {
            var2++;
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Liquid utility session cleanup did not complete.");
         }

         try {
            com.bulletclient.client.module.modules.player.bfxqezogxjgsojjjzvw.btewvctgzwuxdhjclwb();
         } catch (RuntimeException var7) {
            var2++;
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Tool selection session cleanup did not complete.");
         }

         try {
            com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv.btewvctgzwuxdhjclwb();
         } catch (RuntimeException var6) {
            var2++;
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("AutoMLG session cleanup did not complete.");
         }

         try {
            com.bulletclient.client.module.modules.player.bsxubcxqdnuuobulofm.bozuhtoaawhbjzpuyax();
         } catch (RuntimeException var5) {
            var2++;
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Container opener session cleanup did not complete.");
         }

         if (var0 != bqnvbbhbajjolugjfmr.bkctflqpmnptkckehdv.DISCONNECT) {
            try {
               bxhalziuoxdqhqptgba.bobwzwehhhdsnmvhjhg();
            } catch (RuntimeException var4) {
               var2++;
               bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Reconnect session cancellation did not complete.");
            }
         }

         return var2;
      }
   }

   public static enum bkctflqpmnptkckehdv {
      DISCONNECT,
      PANIC,
      SHUTDOWN;
   }
}
