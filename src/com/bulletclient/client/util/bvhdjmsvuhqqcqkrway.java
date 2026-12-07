package com.bulletclient.client.util;

import java.util.concurrent.CompletableFuture;

public final class bvhdjmsvuhqqcqkrway {
   private static final com.bulletclient.client.util.presence.benumylyzzmtucdkghr bfpthvditbukcjuskfu = new com.bulletclient.client.util.presence.benumylyzzmtucdkghr();
   private static volatile boolean bwqskzrroivjzcdthtm;
   private static volatile boolean bynwkikilfqyimanrpu;

   private bvhdjmsvuhqqcqkrway() {
   }

   public static String becsrhxnjudashmbvbu() {
      if (bwqskzrroivjzcdthtm) {
         return "Stopped · client closing";
      } else if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
         return "Stopped · session reset";
      } else if (!bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()) {
         return "Waiting for license verification";
      } else {
         com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var0 = (com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx)com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
            .bxdxhihvtwqgjhczqsu("ClickGUI");
         if (var0 == null) {
            return "Waiting for client settings";
         } else if (!var0.bzerzwyhgljklyviffa.bmwcsftxhkayxvxszyk()) {
            return "Disabled";
         } else {
            String var1 = bfpthvditbukcjuskfu.status();
            return var1.equals("Disabled") ? "Starting Discord connection" : var1;
         }
      }
   }

   public static void tick() {
      boolean var0 = !bwqskzrroivjzcdthtm
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc();
      if (!var0) {
         if (bynwkikilfqyimanrpu) {
            byssgskkwnigelvnlqa();
         }

         bynwkikilfqyimanrpu = false;
      } else {
         bynwkikilfqyimanrpu = true;
         com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var1 = (com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx)com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
            .bxdxhihvtwqgjhczqsu("ClickGUI");
         if (var1 != null && var1.bzerzwyhgljklyviffa.bmwcsftxhkayxvxszyk()) {
            bfpthvditbukcjuskfu.bvvyqgfjbqncfbsiakk();
         } else {
            bfpthvditbukcjuskfu.bzsoqexgqwqlwadzbyz();
         }

         bcyeaqzclempixplgps.baujssbvnzajnkdgfwt(var1 != null && var1.bzykjdghebxmowtczwh.bmwcsftxhkayxvxszyk());
         bnfiksxhvqhbkefhdec.tick();
      }
   }

   public static CompletableFuture<bazvxmnmahfyotnzltp.bfxqezogxjgsojjjzvw> byssgskkwnigelvnlqa() {
      bcyeaqzclempixplgps.bhuxhnxxrbwerwqeisb();
      bnfiksxhvqhbkefhdec.bhuxhnxxrbwerwqeisb();
      Thread var0 = bfpthvditbukcjuskfu.bzsoqexgqwqlwadzbyz();
      Thread var1 = com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bmohynuqbgulvzoqwdi().bminlslusnmyfwkgmyk();
      return CompletableFuture.supplyAsync(() -> {
         int var2 = 0;
         int var3 = 0;
         long var4 = System.nanoTime() + 4500000000L;

         for (Thread var9 : new Thread[]{var0, var1}) {
            if (var9 != null) {
               try {
                  long var10 = Math.max(1L, (var4 - System.nanoTime()) / 1000000L);
                  if (var9.isAlive()) {
                     var9.join(var10);
                  }
               } catch (InterruptedException var12) {
                  Thread.currentThread().interrupt();
               }

               if (var9.isAlive()) {
                  var3++;
               } else {
                  var2++;
               }
            }
         }

         return new bazvxmnmahfyotnzltp.bfxqezogxjgsojjjzvw(var2, var3);
      });
   }

   public static void shutdown() {
      bwqskzrroivjzcdthtm = true;
      byssgskkwnigelvnlqa();
   }
}
