package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.byeoiltwvdecfekynhv;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bhvdvppnlbjgaonttre extends brdmrfeixepxqautxdi {
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btttpkbdnryhprgnjan = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range (blocks)", 48.0, 3.0, 48.0, true)
   );
   private float bjhgsuaedmiqbmbapee;
   private float bhssbjxkqivbmkafcoo;
   private float bxsfcdkysarnhkncijh;
   private float bsuhowgxgjhofvhjeyu;

   public bhvdvppnlbjgaonttre() {
      super("Pearl Chaser", "Aims and throws an ender pearl toward a reachable player", com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT);
   }

   @Override
   public String bdfnjbzvbabjyfsolbg() {
      return "PearlGrapple";
   }

   @Override
   protected boolean bkctflqpmnptkckehdv(class_746 var1, class_638 var2) {
      class_243 var3 = var1.method_33571().method_1031(0.0, -0.1, 0.0);
      class_243 var4 = var1.method_60478();
      class_243 var5 = var1.method_24828() ? new class_243(var4.field_1352, 0.0, var4.field_1350) : var4;
      double var6 = this.btttpkbdnryhprgnjan.bhjfvyxsgudcgswdbor() * this.btttpkbdnryhprgnjan.bhjfvyxsgudcgswdbor();
      double var8 = Double.POSITIVE_INFINITY;
      byeoiltwvdecfekynhv.bkctflqpmnptkckehdv var10 = null;

      for (class_1657 var12 : var2.method_18456()) {
         if (var12 != var1
            && var12.method_5805()
            && !var12.method_7325()
            && !var12.method_5756(var1)
            && !com.bulletclient.client.module.modules.misc.bgwhwihbukxgcmfkmlw.bguzchkgaerlcaaekld(var12)) {
            class_238 var13 = var12.method_5829();
            double var14 = var3.method_1025(var13.method_1005());
            if (!(var14 > var6) && (var10 == null || var10.samplesHit() != 5 || !(var14 >= var8))) {
               class_243 var16 = var12.method_60478();
               if (var12.method_24828()) {
                  var16 = new class_243(var16.field_1352, 0.0, var16.field_1350);
               }

               byeoiltwvdecfekynhv.bkctflqpmnptkckehdv var17 = byeoiltwvdecfekynhv.bkctflqpmnptkckehdv(
                  var3, var5, var13, var16, (var3x, var4x) -> bkctflqpmnptkckehdv(var2, var1, var12, var3x, var4x)
               );
               if (var17 != null && (var10 == null || var17.samplesHit() > var10.samplesHit() || var17.samplesHit() == var10.samplesHit() && var14 < var8)) {
                  var10 = var17;
                  var8 = var14;
               }
            }
         }
      }

      if (var10 == null) {
         return false;
      } else {
         class_243 var18 = var10.direction();
         this.bjhgsuaedmiqbmbapee = var1.method_36454();
         this.bhssbjxkqivbmkafcoo = var1.method_36455();
         float var19 = (float)Math.toDegrees(Math.atan2(-var18.field_1352, var18.field_1350));
         this.bxsfcdkysarnhkncijh = this.bjhgsuaedmiqbmbapee + class_3532.method_15381(this.bjhgsuaedmiqbmbapee, var19);
         this.bsuhowgxgjhofvhjeyu = (float)Math.toDegrees(Math.atan2(-var18.field_1351, var18.method_37267()));
         var1.method_36456(this.bxsfcdkysarnhkncijh);
         var1.method_36457(this.bsuhowgxgjhofvhjeyu);
         return true;
      }
   }

   @Override
   protected void btaomodwytqnozbssan(class_746 var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 == var1 && var1.method_36454() == this.bxsfcdkysarnhkncijh && var1.method_36455() == this.bsuhowgxgjhofvhjeyu) {
         var1.method_36456(this.bjhgsuaedmiqbmbapee);
         var1.method_36457(this.bhssbjxkqivbmkafcoo);
      }
   }

   private static boolean bkctflqpmnptkckehdv(class_638 var0, class_746 var1, class_1657 var2, class_243 var3, class_243 var4) {
      return var0.method_61717(new class_3959(var3, var4, class_3960.field_17558, class_242.field_1347, var1)).method_17783() != class_240.field_1333
         ? true
         : class_1675.method_37226(
               var0,
               var1,
               var3,
               var4,
               new class_238(var3, var4).method_1014(1.0),
               var1x -> var1x != var2 && var1x.method_5805() && var1x.method_5863() && !var1x.method_7325(),
               0.1F
            )
            != null;
   }
}
