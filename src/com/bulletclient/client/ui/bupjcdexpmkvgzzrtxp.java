package com.bulletclient.client.ui;

import com.bulletclient.client.util.bnfiksxhvqhbkefhdec;
import java.util.ArrayList;
import java.util.Locale;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;

final class bupjcdexpmkvgzzrtxp {
   private final ArrayList<bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv> bnjwgqolxizkzctxgha = new ArrayList();
   private final class_437 bxomoaozvuyoqobfecp;
   private bmmkgxmjvlxlvmqsszn bkoofinqdkbjpoxcbpk;
   private class_327 bhbzljpldfvofefqrkm;
   private bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv bncccpzkjbihfmcxvrr;
   private long bdqcwuwajskervfgfwn;

   bupjcdexpmkvgzzrtxp(class_437 var1) {
      this.bxomoaozvuyoqobfecp = var1;
   }

   int bkctflqpmnptkckehdv(class_332 var1, class_327 var2, int var3, int var4, int var5, int var6, int var7) {
      this.bnjwgqolxizkzctxgha.clear();
      this.bncccpzkjbihfmcxvrr = null;
      int var8 = var4;
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var9 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bxdxhihvtwqgjhczqsu("Friends");
      if (var9 != null) {
         bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, var3, var4, var5, 34, false, false);
         this.bfxqezogxjgsojjjzvw(var1, var2, "In-game friends", var3 + 10, var4 + 11);
         this.bkctflqpmnptkckehdv(
            var1,
            var2,
            "Manage",
            var3 + var5 - 69,
            var4 + 5,
            60,
            24,
            var6,
            var7,
            true,
            () -> class_310.method_1551().method_1507(buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv(var9, this.bxomoaozvuyoqobfecp))
         );
         var4 += 42;
      }

      bnfiksxhvqhbkefhdec.bgwhwihbukxgcmfkmlw var10 = bnfiksxhvqhbkefhdec.blvtzcqqrnstujqjnnf();
      String var11 = bnfiksxhvqhbkefhdec.bkakisadahjhdshjzfk();
      if (var10 == null) {
         this.brcicgxswueygzgbgbp();
         this.bfxqezogxjgsojjjzvw(var1, var2, "Friends", var3, var4 + 4);
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1, var2, var11.isEmpty() ? "Connecting to Bullet Friends…" : var11, var3, var4 + 25, bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
         return var4 - var8 + 50;
      } else {
         this.bsxubcxqdnuuobulofm(var2);
         boolean var12 = !bnfiksxhvqhbkefhdec.busy();
         bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, var3, var4, var5, 42, false, false);
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var2, "Your friend code", var3 + 10, var4 + 7, bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo());
         String var13 = var10.code().toUpperCase(Locale.ROOT);
         this.bfxqezogxjgsojjjzvw(var1, var2, var13, var3 + 10, var4 + 24);
         this.bkctflqpmnptkckehdv(
            var1,
            var2,
            this.bdqcwuwajskervfgfwn != 0L && System.nanoTime() - this.bdqcwuwajskervfgfwn < 0L ? "Copied" : "Copy",
            var3 + var5 - 61,
            var4 + 9,
            52,
            24,
            var6,
            var7,
            true,
            () -> {
               class_310.method_1551().field_1774.method_1455(var13);
               this.bdqcwuwajskervfgfwn = System.nanoTime() + 2000000000L;
            }
         );
         int var14 = var4 + 50;
         int var15 = var5 - 91;
         bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, var3, var14, var15, 30, this.bkoofinqdkbjpoxcbpk.method_25370(), false);
         this.bkoofinqdkbjpoxcbpk.method_46421(var3 + 9);
         this.bkoofinqdkbjpoxcbpk.method_46419(bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var14, 30));
         this.bkoofinqdkbjpoxcbpk.method_25358(var15 - 18);
         this.bkoofinqdkbjpoxcbpk.method_53533(9);
         this.bkoofinqdkbjpoxcbpk.method_1888(var12);
         this.bkoofinqdkbjpoxcbpk.field_22763 = var12;
         this.bkoofinqdkbjpoxcbpk.method_1868(bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao());
         this.bkoofinqdkbjpoxcbpk.method_25394(var1, var6, var7, 0.0F);
         this.bncccpzkjbihfmcxvrr = new bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv(var3, var14, var15, 30, () -> {});
         this.bkctflqpmnptkckehdv(var1, var2, "Send invite", var3 + var5 - 83, var14, 83, 30, var6, var7, var12, this::bunbpqcqfzriywouqwk);
         int var16 = var14 + 37;
         if (!var11.isEmpty() || !var12) {
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
               var1,
               var2,
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var2, var12 ? var11 : "Saving…", var5),
               var3,
               var16,
               bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
            );
            var16 += 18;
         }

         this.bkctflqpmnptkckehdv(
            var1,
            var2,
            "Share activity with friends",
            var3,
            var16,
            var5,
            var6,
            var7,
            var10.shareActivity(),
            var12,
            () -> bnfiksxhvqhbkefhdec.btktsyzjpevueiiqpxe(!var10.shareActivity(), false)
         );
         var16 += 34;
         this.bkctflqpmnptkckehdv(
            var1,
            var2,
            "Share server address",
            var3,
            var16,
            var5,
            var6,
            var7,
            var10.shareServer(),
            var12 && var10.shareActivity(),
            () -> bnfiksxhvqhbkefhdec.btktsyzjpevueiiqpxe(true, !var10.shareServer())
         );
         var16 += 34;
         this.bkctflqpmnptkckehdv(
            var1,
            var2,
            "Display Logo",
            var3,
            var16,
            var5,
            var6,
            var7,
            var10.displayLogo(),
            var12,
            () -> bnfiksxhvqhbkefhdec.bdibcdiylgblhqvgqrd(!var10.displayLogo())
         );
         var16 += 34;
         var16 += 6;
         if (var10.friends().stream().anyMatch(var0 -> var0.relation() != bnfiksxhvqhbkefhdec.bsxubcxqdnuuobulofm.FRIEND)) {
            this.bfxqezogxjgsojjjzvw(var1, var2, "Invitations", var3, var16);
            var16 += 20;

            for (bnfiksxhvqhbkefhdec.bvvjsfohvxmiundfxqx var18 : var10.friends()) {
               if (var18.relation() != bnfiksxhvqhbkefhdec.bsxubcxqdnuuobulofm.FRIEND) {
                  this.bkctflqpmnptkckehdv(var1, var2, var18, var3, var16, var5, var6, var7, var12);
                  var16 += 44;
               }
            }

            var16 += 7;
         }

         this.bfxqezogxjgsojjjzvw(var1, var2, "Friends", var3, var16);
         var16 += 20;
         boolean var26 = false;

         for (bnfiksxhvqhbkefhdec.bvvjsfohvxmiundfxqx var19 : var10.friends()) {
            if (var19.relation() == bnfiksxhvqhbkefhdec.bsxubcxqdnuuobulofm.FRIEND) {
               var26 = true;
               this.bkctflqpmnptkckehdv(var1, var2, var19, var3, var16, var5, var6, var7, var12);
               var16 += 44;
            }
         }

         if (!var26) {
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var2, "Accepted invitations appear here.", var3, var16, bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo());
            var16 += 20;
         }

         return var16 - var8;
      }
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1, class_327 var2, bnfiksxhvqhbkefhdec.bvvjsfohvxmiundfxqx var3, int var4, int var5, int var6, int var7, int var8, boolean var9
   ) {
      bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, var4, var5, var6, 39, false, false);
      boolean var10 = var3.relation() == bnfiksxhvqhbkefhdec.bsxubcxqdnuuobulofm.INCOMING;
      int var11 = var6 - (var10 ? 151 : 86);
      this.bfxqezogxjgsojjjzvw(var1, var2, bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var2, var3.name(), var11), var4 + 10, var5 + 6);
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var1, var2, bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var2, var3.status(), var11), var4 + 10, var5 + 22, bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
      );
      if (var10) {
         this.bkctflqpmnptkckehdv(
            var1, var2, "Accept", var4 + var6 - 131, var5 + 7, 59, 25, var7, var8, var9, () -> bnfiksxhvqhbkefhdec.bpcylktsnloejmpukwm(var3.code())
         );
      }
      String var12 = switch (var3.relation()) {
         case FRIEND -> "Remove";
         case INCOMING -> "Decline";
         case OUTGOING -> "Cancel";
      };
      this.bkctflqpmnptkckehdv(
         var1, var2, var12, var4 + var6 - 66, var5 + 7, 58, 25, var7, var8, var9, () -> bnfiksxhvqhbkefhdec.bjkmskpllaomkbxbxin(var3.code())
      );
   }

   private void bsxubcxqdnuuobulofm(class_327 var1) {
      if (this.bkoofinqdkbjpoxcbpk == null || this.bhbzljpldfvofefqrkm != var1) {
         String var2 = this.bkoofinqdkbjpoxcbpk == null ? "" : this.bkoofinqdkbjpoxcbpk.method_1882();
         boolean var3 = this.bkoofinqdkbjpoxcbpk != null && this.bkoofinqdkbjpoxcbpk.method_25370();
         this.bhbzljpldfvofefqrkm = var1;
         this.bkoofinqdkbjpoxcbpk = new bmmkgxmjvlxlvmqsszn(var1, 1, 9, class_2561.method_43470("Friend code"));
         this.bkoofinqdkbjpoxcbpk.method_47404(class_2561.method_43470("Friend's Bullet code"));
         this.bkoofinqdkbjpoxcbpk.method_1858(false);
         this.bkoofinqdkbjpoxcbpk.method_71503(false);
         this.bkoofinqdkbjpoxcbpk.method_1856(true);
         this.bkoofinqdkbjpoxcbpk.method_1880(24);
         this.bkoofinqdkbjpoxcbpk.method_1852(var2);
         this.bkoofinqdkbjpoxcbpk.method_25365(var3);
      }
   }

   private void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, String var3, int var4, int var5) {
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var2, var3, var4, var5, bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao());
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1, class_327 var2, String var3, int var4, int var5, int var6, int var7, int var8, boolean var9, boolean var10, Runnable var11
   ) {
      bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv var12 = new bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv(var4, var5, var6, 29, var11);
      boolean var13 = var10 && var12.contains(var7, var8);
      bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, var4, var5, var6, 29, false, var13);
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var1,
         var2,
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var2, var3, var6 - 52),
         var4 + 10,
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var5, 29),
         var10 ? bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao() : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
      );
      bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(var1, var4 + var6 - 34, var5 + 8, var9 ? 1.0F : 0.0F, var13 ? 1.0F : 0.0F);
      if (var10) {
         this.bnjwgqolxizkzctxgha.add(var12);
      }
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1, class_327 var2, String var3, int var4, int var5, int var6, int var7, int var8, int var9, boolean var10, Runnable var11
   ) {
      bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv var12 = new bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv(var4, var5, var6, var7, var11);
      bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, var4, var5, var6, var7, false, var10 && var12.contains(var8, var9));
      bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(
         var1,
         var2,
         var3,
         var4,
         var6,
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var5, var7),
         var10 ? bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao() : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
      );
      if (var10) {
         this.bnjwgqolxizkzctxgha.add(var12);
      }
   }

   boolean bkctflqpmnptkckehdv(class_11909 var1, boolean var2) {
      if (var1.method_74245() != 0) {
         return false;
      } else {
         int var3 = (int)var1.comp_4798();
         int var4 = (int)var1.comp_4799();
         if (this.bkoofinqdkbjpoxcbpk != null
            && this.bkoofinqdkbjpoxcbpk.field_22763
            && this.bncccpzkjbihfmcxvrr != null
            && this.bncccpzkjbihfmcxvrr.contains(var3, var4)) {
            this.bkoofinqdkbjpoxcbpk.method_25365(true);
            this.bkoofinqdkbjpoxcbpk.method_25348(var1, var2);
            return true;
         } else {
            this.brcicgxswueygzgbgbp();

            for (bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv var6 : this.bnjwgqolxizkzctxgha) {
               if (var6.contains(var3, var4)) {
                  var6.action().run();
                  return true;
               }
            }

            return false;
         }
      }
   }

   private void bunbpqcqfzriywouqwk() {
      if (this.bkoofinqdkbjpoxcbpk != null && bnfiksxhvqhbkefhdec.bdejksrmwayuyclfdun(this.bkoofinqdkbjpoxcbpk.method_1882())) {
         this.brcicgxswueygzgbgbp();
      }
   }

   boolean keyPressed(class_11908 var1) {
      if (this.bkoofinqdkbjpoxcbpk != null && this.bkoofinqdkbjpoxcbpk.method_25370()) {
         if (var1.comp_4795() == 256 || var1.comp_4795() == 258) {
            this.brcicgxswueygzgbgbp();
            return true;
         } else if (var1.comp_4795() != 257 && var1.comp_4795() != 335) {
            return this.bkoofinqdkbjpoxcbpk.method_25404(var1);
         } else {
            this.bunbpqcqfzriywouqwk();
            return true;
         }
      } else {
         return false;
      }
   }

   boolean charTyped(class_11905 var1) {
      return this.bkoofinqdkbjpoxcbpk != null && this.bkoofinqdkbjpoxcbpk.method_25370() && this.bkoofinqdkbjpoxcbpk.method_25400(var1);
   }

   void brcicgxswueygzgbgbp() {
      if (this.bkoofinqdkbjpoxcbpk != null) {
         this.bkoofinqdkbjpoxcbpk.method_25365(false);
      }
   }

   private record bkctflqpmnptkckehdv(int x, int y, int w, int h, Runnable action) {
      boolean contains(int var1, int var2) {
         return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, this.y, this.w, this.h);
      }
   }
}
