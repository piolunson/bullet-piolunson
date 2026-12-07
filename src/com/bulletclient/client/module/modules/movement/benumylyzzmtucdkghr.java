package com.bulletclient.client.module.modules.movement;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10185;
import net.minecraft.class_1747;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_746;

public class benumylyzzmtucdkghr extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static benumylyzzmtucdkghr bpfqepjjburqhoarzjk;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bkomnzpzalaprcopiqm;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwpjovflnkyjjxsglmx;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxxrmqikgczszzcjxof;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqqheoatetommnqpqrj;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bovidyjuroinfdqowsb;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqwquycdirfjihjrmkj;
   private int besuykzyiqywytkddkh = 0;

   public benumylyzzmtucdkghr() {
      super(
         "Eagle",
         "Sneaks at block edges while bridging (real sneak input)",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MOVEMENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      bpfqepjjburqhoarzjk = this;
      this.bkomnzpzalaprcopiqm = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Blocks Only", true));
      this.bwpjovflnkyjjxsglmx = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Backwards", true));
      this.bxxrmqikgczszzcjxof = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Min Pitch", 60.0, 0.0, 90.0, true));
      this.bqqheoatetommnqpqrj = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Lookahead", 2.0, 1.0, 4.0, false, 0.1));
      this.bovidyjuroinfdqowsb = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Release Min", 1.0, 0.0, 6.0, true));
      this.bqwquycdirfjihjrmkj = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Release Max", 3.0, 0.0, 8.0, true));
   }

   public static benumylyzzmtucdkghr bawueigqflanysignkv() {
      return bpfqepjjburqhoarzjk;
   }

   public boolean bkctflqpmnptkckehdv(class_746 var1, class_10185 var2, class_241 var3) {
      if (!this.bkctflqpmnptkckehdv(var1, var2)) {
         this.besuykzyiqywytkddkh = 0;
         return false;
      } else if (var1.method_24828() && this.bkctflqpmnptkckehdv(var1, var3)) {
         int var4 = this.bovidyjuroinfdqowsb.bgchnprwtirmjdwzuhn();
         int var5 = Math.max(var4, this.bqwquycdirfjihjrmkj.bgchnprwtirmjdwzuhn());
         this.besuykzyiqywytkddkh = ThreadLocalRandom.current().nextInt(var4, var5 + 1);
         return true;
      } else if (this.besuykzyiqywytkddkh > 0) {
         this.besuykzyiqywytkddkh--;
         return true;
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(class_746 var1, class_10185 var2) {
      if (!var1.method_31549().field_7479 && !var1.method_5765() && !var1.method_5799() && !var1.method_6101()) {
         if (var1.method_36455() < this.bxxrmqikgczszzcjxof.bhjfvyxsgudcgswdbor()) {
            return false;
         } else {
            return !this.bwpjovflnkyjjxsglmx.bmwcsftxhkayxvxszyk() || var2.comp_3160() && !var2.comp_3159()
               ? !this.bkomnzpzalaprcopiqm.bmwcsftxhkayxvxszyk()
                  || var1.method_6047().method_7909() instanceof class_1747
                  || var1.method_6079().method_7909() instanceof class_1747
               : false;
         }
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(class_746 var1, class_241 var2) {
      return bkctflqpmnptkckehdv(var1, var2, this.bqqheoatetommnqpqrj.bhjfvyxsgudcgswdbor());
   }

   public static boolean bkctflqpmnptkckehdv(class_746 var0, class_241 var1, double var2) {
      class_243 var4 = var0.method_18798();
      if (benumylyzzmtucdkghr(var0, var4.field_1352 * var2, var4.field_1350 * var2)) {
         return true;
      } else if (var1.method_35587() == 0.0F) {
         return false;
      } else {
         double var5 = Math.toRadians(var0.method_36454());
         double var7 = Math.sin(var5);
         double var9 = Math.cos(var5);
         class_241 var11 = var1.method_35581();
         double var12 = var11.field_1343 * var9 - var11.field_1342 * var7;
         double var14 = var11.field_1342 * var9 + var11.field_1343 * var7;
         double var16 = 0.1 * var2;
         return benumylyzzmtucdkghr(var0, var12 * var16, var14 * var16);
      }
   }

   private static boolean benumylyzzmtucdkghr(class_746 var0, double var1, double var3) {
      class_238 var5 = var0.method_5829();
      double var6 = var0.method_49476();
      return var0.method_73183()
         .method_8587(
            var0,
            new class_238(
               var5.field_1323 + 1.0E-7 + var1,
               var5.field_1322 - var6 - 1.0E-7,
               var5.field_1321 + 1.0E-7 + var3,
               var5.field_1320 - 1.0E-7 + var1,
               var5.field_1322,
               var5.field_1324 - 1.0E-7 + var3
            )
         );
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.besuykzyiqywytkddkh = 0;
   }
}
