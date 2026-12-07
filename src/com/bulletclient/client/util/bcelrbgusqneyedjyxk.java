package com.bulletclient.client.util;

import com.bulletclient.client.mixin.LivingEntityAccessor;
import com.bulletclient.client.mixin.LocalPlayerPickInvoker;
import com.mojang.datafixers.util.Either;
import java.util.Collection;
import java.util.function.Predicate;
import net.minecraft.class_12125;
import net.minecraft.class_12392;
import net.minecraft.class_1297;
import net.minecraft.class_1301;
import net.minecraft.class_1309;
import net.minecraft.class_1675;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_3960;

public final class bcelrbgusqneyedjyxk {
   private bcelrbgusqneyedjyxk() {
   }

   public static boolean bghnyqmsipbfbcztnyh(class_1799 var0) {
      return var0 != null && !var0.method_7960() && var0.method_31573(class_3489.field_63257) && var0.method_58694(class_9334.field_63631) != null;
   }

   public static bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv bgwhwihbukxgcmfkmlw(Predicate<class_1297> var0) {
      class_310 var1 = class_310.method_1551();
      return var1.field_1724 == null
         ? null
         : bkctflqpmnptkckehdv(var1.field_1724, var1.field_1724.method_6047(), var1.field_1724.method_31548().method_67532(), var0);
   }

   public static bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_746 var0, class_1799 var1, int var2, Predicate<class_1297> var3) {
      class_310 var4 = class_310.method_1551();
      if (var0 != null
         && var0 == var4.field_1724
         && var4.field_1687 != null
         && var4.field_1761 != null
         && var4.method_1562() != null
         && var0.method_5805()
         && !var0.method_7325()
         && var3 != null
         && var2 >= 0
         && var2 <= 8
         && bghnyqmsipbfbcztnyh(var1)) {
         class_2535 var5 = var4.method_1562().method_48296();
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var6 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         if (var6 != null
            && var6.connection() == var5
            && var6.epoch() > 0L
            && buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv(
               bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs(),
               var0.method_5791(),
               var0.method_36455(),
               var0.method_23317(),
               var0.method_23318(),
               var0.method_23321(),
               var0.method_5751()
            )) {
            class_12392 var7 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var0, var1);
            double var8 = var7.method_76732(var0);
            double var10 = var7.method_76739(var0);
            if (!bynbjgzgcihkvggelze.bvdpwmeksstpuskuqac(var8, var8, var10)) {
               return null;
            } else {
               Either var12 = class_1675.method_75209(var0, var7, var1x -> class_12125.method_75244(var0, var1x), class_3960.field_17558);
               Collection var13 = (Collection)var12.right().orElse(null);
               if (var13 != null && !var13.isEmpty()) {
                  class_3966 var14 = null;
                  double var15 = Double.POSITIVE_INFINITY;
                  boolean var17 = true;
                  class_243 var18 = var0.method_33571();

                  for (class_3966 var20 : var13) {
                     class_1297 var21 = var20.method_17782();
                     if (!(
                        var21 instanceof class_1309 var22
                           && var22.method_5805()
                           && var21.method_73183() == var4.field_1687
                           && var4.field_1687.method_8469(var21.method_5628()) == var21
                           && var3.test(var21)
                     )) {
                        var17 = false;
                        break;
                     }

                     double var23 = var18.method_1022(var20.method_17784());
                     if (var7.method_76736(var0, var20.method_17784()) && bynbjgzgcihkvggelze.bvdpwmeksstpuskuqac(var23, var8, var10) && var23 < var15) {
                        var15 = var23;
                        var14 = var20;
                     }
                  }

                  if (bynbjgzgcihkvggelze.benumylyzzmtucdkghr(var12.left().isPresent(), var13.size(), var17) && var14 != null) {
                     class_1309 var25 = (class_1309)var14.method_17782();
                     return new bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv(
                        new bynbjgzgcihkvggelze.bkctflqpmnptkckehdv(var0, var4.field_1687, var5, var6.epoch(), var0.field_6012, var2, var25),
                        var1,
                        var25,
                        var3,
                        var8,
                        var10,
                        var15
                     );
                  } else {
                     return null;
                  }
               } else {
                  return null;
               }
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean bkctflqpmnptkckehdv(bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var0, bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var1) {
      return var0 != null
         && var1 != null
         && bynbjgzgcihkvggelze.bkctflqpmnptkckehdv(
            var0.bnmawasvrxqeguiatsa, var1.bnmawasvrxqeguiatsa, class_1799.method_7973(var0.bifdskgcoascxrtsvdp, var1.bifdskgcoascxrtsvdp)
         );
   }

   public static bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv benumylyzzmtucdkghr(class_746 var0, class_1799 var1, int var2, Predicate<class_1297> var3) {
      boolean var4 = bnmlgijgupuufsboknr.barmyywqevseuzkmjfd(bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != null, bdouxrpiozhfqfxdiem.bmriehnbbztlerikfyq());
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4);
   }

   public static bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(class_746 var0, class_1799 var1, int var2, Predicate<class_1297> var3) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, false);
   }

   private static bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_746 var0, class_1799 var1, int var2, Predicate<class_1297> var3, boolean var4
   ) {
      class_310 var5 = class_310.method_1551();
      if (var0 != null
         && var0 == var5.field_1724
         && var5.field_1687 != null
         && var5.field_1761 != null
         && var5.method_1562() != null
         && var0.method_5805()
         && !var0.method_7325()
         && var3 != null
         && var2 >= 0
         && var2 <= 8
         && bghnyqmsipbfbcztnyh(var1)) {
         class_2535 var6 = var5.method_1562().method_48296();
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var7 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var8 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
         if (var7 != null
            && var7.connection() == var6
            && var7.epoch() > 0L
            && (
               !var4
                  || bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
                     var8, var6, var0, var5.field_1687, var0.method_23317(), var0.method_23318(), var0.method_23321(), var0.method_5751()
                  )
            )) {
            if (bqvfnbleutdmpguxhqn(var0, var1) instanceof class_3966 var10 && var10.method_17782() instanceof class_1309 var11 && var3.test(var11)) {
               double var17 = var0.method_33571().method_1022(var10.method_17784());
               class_12392 var14 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var0, var1);
               double var15 = Math.max(var14.method_76739(var0), var0.method_55755());
               if (!bynbjgzgcihkvggelze.bvdpwmeksstpuskuqac(var17, 0.0, var15)) {
                  return null;
               } else {
                  return !var4 || bkctflqpmnptkckehdv(var0, var1, var11, var15) && bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs() == var8
                     ? new bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv(
                        new bynbjgzgcihkvggelze.bkctflqpmnptkckehdv(var0, var5.field_1687, var6, var7.epoch(), var0.field_6012, var2, var11),
                        var1,
                        var11,
                        var3,
                        0.0,
                        var15,
                        var17
                     )
                     : null;
               }
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_746 var0, class_1799 var1, class_1297 var2, double var3) {
      class_310 var5 = class_310.method_1551();
      if (!bfxqezogxjgsojjjzvw(var0, var1, var2, var3)) {
         return false;
      } else {
         class_638 var6 = var5.field_1687;
         class_2535 var7 = var5.method_1562().method_48296();
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var8 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var9 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         if (var9 != null
            && var9.connection() == var7
            && var9.epoch() > 0L
            && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
               var8, var7, var0, var6, var0.method_23317(), var0.method_23318(), var0.method_23321(), var0.method_5751()
            )) {
            class_1799 var10 = var1.method_7972();
            class_1799 var11 = var0.method_6047().method_7972();
            int var12 = var0.method_31548().method_67532();
            float var13 = var0.method_36454();
            float var14 = var0.method_36455();
            float var15 = var0.method_5791();

            class_239 var16;
            try {
               var0.method_36456(var8.yaw());
               var0.method_36457(var8.pitch());
               var0.method_5847(var8.yaw());
               var16 = bqvfnbleutdmpguxhqn(var0, var10);
            } finally {
               var0.method_36456(var13);
               var0.method_36457(var14);
               var0.method_5847(var15);
            }

            boolean var17 = bkctflqpmnptkckehdv(var0, var16, var2, var3);
            byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var18 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
            return var17
               && var5.field_1724 == var0
               && var5.field_1687 == var6
               && var5.method_1562() != null
               && var5.method_1562().method_48296() == var7
               && var18 != null
               && var18.connection() == var7
               && var18.epoch() == var9.epoch()
               && var18.admittedAttackSerial() == var9.admittedAttackSerial()
               && var0.method_31548().method_67532() == var12
               && class_1799.method_7973(var10, var1)
               && class_1799.method_7973(var11, var0.method_6047())
               && bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs() == var8
               && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
                  var8, var7, var0, var6, var0.method_23317(), var0.method_23318(), var0.method_23321(), var0.method_5751()
               );
         } else {
            return false;
         }
      }
   }

   public static boolean benumylyzzmtucdkghr(class_746 var0, class_1799 var1, class_1297 var2, double var3) {
      if (bfxqezogxjgsojjjzvw(var0, var1, var2, var3)
         && !bnmlgijgupuufsboknr.barmyywqevseuzkmjfd(bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != null, bdouxrpiozhfqfxdiem.bmriehnbbztlerikfyq())) {
         class_310 var5 = class_310.method_1551();
         class_638 var6 = var5.field_1687;
         class_2535 var7 = var5.method_1562().method_48296();
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var8 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         if (var8 != null && var8.connection() == var7 && var8.epoch() > 0L) {
            class_1799 var9 = var1.method_7972();
            class_1799 var10 = var0.method_6047().method_7972();
            int var11 = var0.method_31548().method_67532();
            class_239 var12 = bqvfnbleutdmpguxhqn(var0, var9);
            boolean var13 = bkctflqpmnptkckehdv(var0, var12, var2, var3);
            byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var14 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
            return var13
               && var5.field_1724 == var0
               && var5.field_1687 == var6
               && var5.method_1562() != null
               && var5.method_1562().method_48296() == var7
               && var14 != null
               && var14.connection() == var7
               && var14.epoch() == var8.epoch()
               && var14.admittedAttackSerial() == var8.admittedAttackSerial()
               && var0.method_31548().method_67532() == var11
               && class_1799.method_7973(var9, var1)
               && class_1799.method_7973(var10, var0.method_6047())
               && !bnmlgijgupuufsboknr.barmyywqevseuzkmjfd(bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != null, bdouxrpiozhfqfxdiem.bmriehnbbztlerikfyq());
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean bfxqezogxjgsojjjzvw(class_746 var0, class_1799 var1, class_1297 var2, double var3) {
      class_310 var5 = class_310.method_1551();
      return var0 != null
         && var0 == var5.field_1724
         && var5.method_18854()
         && var5.field_1687 != null
         && var5.method_1562() != null
         && bghnyqmsipbfbcztnyh(var1)
         && var2 != null
         && var2 != var0
         && !var2.method_31481()
         && var2.method_73183() == var5.field_1687
         && var5.field_1687.method_8469(var2.method_5628()) == var2
         && Double.isFinite(var3)
         && var3 > 0.0
         && var3 <= 64.0;
   }

   private static boolean bkctflqpmnptkckehdv(class_746 var0, class_239 var1, class_1297 var2, double var3) {
      class_310 var5 = class_310.method_1551();
      class_638 var6 = var5.field_1687;
      if (var6 != null
         && var5.field_1724 == var0
         && var1 instanceof class_3966 var7
         && var7.method_17782() == var2
         && !var2.method_31481()
         && var2.method_73183() == var6
         && var6.method_8469(var2.method_5628()) == var2) {
         class_243 var8 = var0.method_5836(1.0F);
         class_243 var9 = var1.method_17784();
         double var10 = var8.method_1022(var9);
         if (!bynbjgzgcihkvggelze.bvdpwmeksstpuskuqac(var10, 0.0, var3)) {
            return false;
         } else {
            int var12 = Math.max(1, (int)Math.ceil(var10 * 2.0));

            for (int var13 = 0; var13 <= var12; var13++) {
               if (!var6.method_22340(class_2338.method_49638(var8.method_1019(var9.method_1020(var8).method_1021((double)var13 / var12))))) {
                  return false;
               }
            }

            class_238 var19 = var2.method_5829();
            if (var9.field_1352 < var19.field_1323
               || var9.field_1352 > var19.field_1320
               || var9.field_1351 < var19.field_1322
               || var9.field_1351 > var19.field_1325
               || var9.field_1350 < var19.field_1321
               || var9.field_1350 > var19.field_1324) {
               class_243 var14 = var2.method_5829().method_1005();
               double var15 = var9.method_1022(var14);
               if (!Double.isFinite(var15) || var15 > 64.0) {
                  return false;
               }

               int var17 = Math.max(1, (int)Math.ceil(var15 * 2.0));

               for (int var18 = 0; var18 <= var17; var18++) {
                  if (!var6.method_22340(class_2338.method_49638(var9.method_1019(var14.method_1020(var9).method_1021((double)var18 / var17))))) {
                     return false;
                  }
               }
            }

            return var5.field_1724 == var0
               && var5.field_1687 == var6
               && !var2.method_31481()
               && var2.method_73183() == var6
               && var6.method_8469(var2.method_5628()) == var2;
         }
      } else {
         return false;
      }
   }

   public static class_239 bqvfnbleutdmpguxhqn(class_746 var0, class_1799 var1) {
      if (var0 != null && bghnyqmsipbfbcztnyh(var1)) {
         class_12392 var2 = (class_12392)var1.method_58694(class_9334.field_64680);
         class_239 var3 = var2 == null ? null : var2.method_76733(var0, 1.0F, class_1301.field_52443);
         if (var3 instanceof class_3965) {
            var3 = LocalPlayerPickInvoker.bullet$filterHitResult(var3, var0.method_5836(1.0F), var0.method_55754());
         }

         return var3 != null && var3.method_17783() != class_240.field_1333
            ? var3
            : LocalPlayerPickInvoker.bullet$pick(var0, var0.method_55754(), var0.method_55755(), 1.0F);
      } else {
         return null;
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_746 var0, Predicate<class_1297> var1) {
      class_310 var2 = class_310.method_1551();
      if (var0 != null
         && var0 == var2.field_1724
         && var2.field_1687 != null
         && var1 != null
         && var0.method_5805()
         && !var0.method_7325()
         && bucoluonrhhcgfjnzzy(var0)) {
         class_1799 var3 = var0.method_6047();
         Either var4 = class_1675.method_75209(
            var0, bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var0, var3), var1x -> class_12125.method_75244(var0, var1x), class_3960.field_17558
         );
         Collection var5 = (Collection)var4.right().orElse(null);
         if (var5 == null) {
            return true;
         } else {
            for (class_3966 var7 : var5) {
               class_1297 var8 = var7.method_17782();
               if (!(var8 instanceof class_1309 var9)
                  || !var9.method_5805()
                  || var8.method_73183() != var2.field_1687
                  || var2.field_1687.method_8469(var8.method_5628()) != var8
                  || !var1.test(var8)) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean bkctflqpmnptkckehdv(bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var0) {
      bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var1 = var0 == null ? null : bgwhwihbukxgcmfkmlw(var0.bghjboguywnbokgtdgs);
      return bkctflqpmnptkckehdv(var0, var1) && bucoluonrhhcgfjnzzy(class_310.method_1551().field_1724);
   }

   public static boolean bucoluonrhhcgfjnzzy(class_746 var0) {
      if (var0 != null && bghnyqmsipbfbcztnyh(var0.method_6047())) {
         class_1799 var1 = var0.method_6047();
         float var2 = (Float)var1.method_58695(class_9334.field_63635, 0.0F);
         int var3 = ((LivingEntityAccessor)var0).bullet$getAttackStrengthTicker();
         return bynbjgzgcihkvggelze.bvvjsfohvxmiundfxqx(var3, var0.method_7279(), var2) && !var0.method_75202(var1, 0);
      } else {
         return false;
      }
   }

   public static final class bkctflqpmnptkckehdv {
      private final bynbjgzgcihkvggelze.bkctflqpmnptkckehdv bnmawasvrxqeguiatsa;
      private final class_1799 bifdskgcoascxrtsvdp;
      private final class_1309 bkbppihmvghokhcbyro;
      private final Predicate<class_1297> bghjboguywnbokgtdgs;
      private final double bryxcfxtujghvtlefnt;
      private final double bmkqbzmjbuxcbnmfoti;
      private final double bjptnogadofvatdlvge;

      private bkctflqpmnptkckehdv(
         bynbjgzgcihkvggelze.bkctflqpmnptkckehdv var1, class_1799 var2, class_1309 var3, Predicate<class_1297> var4, double var5, double var7, double var9
      ) {
         this.bnmawasvrxqeguiatsa = var1;
         this.bifdskgcoascxrtsvdp = var2.method_7972();
         this.bkbppihmvghokhcbyro = var3;
         this.bghjboguywnbokgtdgs = var4;
         this.bryxcfxtujghvtlefnt = var5;
         this.bmkqbzmjbuxcbnmfoti = var7;
         this.bjptnogadofvatdlvge = var9;
      }

      public class_1309 target() {
         return this.bkbppihmvghokhcbyro;
      }

      public int slot() {
         return this.bnmawasvrxqeguiatsa.slot();
      }

      public double bmkjojrxqfjodecysbm() {
         return this.bryxcfxtujghvtlefnt;
      }

      public double bpeyalvsrmqboupfsby() {
         return this.bmkqbzmjbuxcbnmfoti;
      }

      public double distance() {
         return this.bjptnogadofvatdlvge;
      }
   }
}
