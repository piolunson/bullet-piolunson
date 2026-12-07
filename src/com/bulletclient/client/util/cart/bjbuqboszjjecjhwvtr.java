package com.bulletclient.client.util.cart;

import java.util.List;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1675;
import net.minecraft.class_1684;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2806;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bjbuqboszjjecjhwvtr {
   private bjbuqboszjjecjhwvtr() {
   }

   public static bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr bkctflqpmnptkckehdv(class_638 var0, class_1684 var1, class_1297 var2) {
      if (var0 != null && var1 != null && var1.method_73183() == var0 && !var1.method_31481()) {
         float var3 = (float)(var1.method_5829().field_1322 - var1.method_23318());
         bhchzcpptyvoksmewkr.bgwhwihbukxgcmfkmlw var4 = new bhchzcpptyvoksmewkr.bgwhwihbukxgcmfkmlw(
            bhchzcpptyvoksmewkr.bvvjsfohvxmiundfxqx.THROWABLE,
            300,
            var0.method_31607(),
            0.03,
            0.99F,
            0.8F,
            var1.method_5740(),
            var1.field_6012,
            var1.method_5799(),
            var1.method_17681(),
            var1.method_17682(),
            var3,
            true
         );
         return bkctflqpmnptkckehdv(var0, var1, var1.method_73189(), var1.method_18798(), var4, var1x -> var1x != var2 && var1x.method_49108());
      } else {
         return boqdqcsleionnxvtguc(var1 == null ? class_243.field_1353 : var1.method_73189());
      }
   }

   static bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr bkctflqpmnptkckehdv(class_638 var0, class_1297 var1, class_243 var2, class_243 var3, int var4) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, -128.0, var1x -> var1x != var1 && var1x.method_49108() && !var1x.field_5960);
   }

   static bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      class_638 var0, class_1297 var1, class_243 var2, class_243 var3, int var4, Predicate<class_1297> var5
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var0 == null ? -128.0 : var0.method_31607(), var5);
   }

   private static bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      class_638 var0, class_1297 var1, class_243 var2, class_243 var3, int var4, double var5, Predicate<class_1297> var7
   ) {
      bhchzcpptyvoksmewkr.bgwhwihbukxgcmfkmlw var8 = new bhchzcpptyvoksmewkr.bgwhwihbukxgcmfkmlw(
         bhchzcpptyvoksmewkr.bvvjsfohvxmiundfxqx.ARROW, var4, var5, 0.05, 0.99F, 0.6F, false, 0, false, 0.5F, 0.5F, 0.0F, true
      );
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var8, var7);
   }

   static bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv benumylyzzmtucdkghr(class_746 var0, float var1, float var2) {
      return bkctflqpmnptkckehdv(var0, var1, var2, 3.15F, true);
   }

   static class_243 bhlnjkjecynkkuuajfo(float var0, float var1) {
      return bfxqezogxjgsojjjzvw(bhchzcpptyvoksmewkr.bekojfbgwtaepmklxhk(var0, var1));
   }

   static bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_746 var0, float var1, float var2, float var3) {
      return bkctflqpmnptkckehdv(var0, var2, var3, var1 * 3.0F, false);
   }

   private static bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_746 var0, float var1, float var2, double var3, boolean var5) {
      class_243 var6 = var0.method_73189();
      class_243 var7 = new class_243(var6.field_1352, var0.method_18381(var0.method_18376()) + var6.field_1351 - 0.1F, var6.field_1350);
      class_243 var8 = var6.method_1023(var0.field_6014, var0.field_6036, var0.field_5969);
      bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var9 = new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(
         var8.field_1352, var0.method_24828() ? 0.0 : var8.field_1351, var8.field_1350
      );
      return new bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var7, bfxqezogxjgsojjjzvw(bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv(var1, var2, var3, var9, var5)));
   }

   private static bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      class_638 var0, class_1297 var1, class_243 var2, class_243 var3, bhchzcpptyvoksmewkr.bgwhwihbukxgcmfkmlw var4, Predicate<class_1297> var5
   ) {
      if (var0 != null && var1 != null && bhxqotgssmnhsolyerz.bsnsgoscledcgljnroo(var2) && bhxqotgssmnhsolyerz.bsnsgoscledcgljnroo(var3)) {
         class_3965[] var6 = new class_3965[]{null};
         class_1297[] var7 = new class_1297[]{null};
         bhchzcpptyvoksmewkr.bsxubcxqdnuuobulofm var8 = bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv(
            bsxpjigvdpogcwoeawd(var2),
            bsxpjigvdpogcwoeawd(var3),
            var4,
            (var5x, var6x, var7x, var8x, var9x) -> {
               class_243 var10 = bfxqezogxjgsojjjzvw(var5x);
               class_243 var11 = bfxqezogxjgsojjjzvw(var6x);
               class_3965 var12 = var0.method_17742(new class_3959(var10, var11, class_3960.field_17558, class_242.field_1348, var1));
               class_3966 var13 = var5 == null
                  ? null
                  : class_1675.method_37226(var0, var1, var10, var11, new class_238(var10, var11).method_1014(1.0), var5, var8x);
               if (var13 == null
                  || var12.method_17783() != class_240.field_1333 && !(var10.method_1025(var12.method_17784()) >= var10.method_1025(var13.method_17784()))) {
                  if (var12.method_17783() != class_240.field_1333) {
                     var6[0] = var12;
                     return new bhchzcpptyvoksmewkr.bqvfnbleutdmpguxhqn(bsxpjigvdpogcwoeawd(var12.method_17784()), false, null);
                  } else {
                     return bhchzcpptyvoksmewkr.bqvfnbleutdmpguxhqn.miss(
                        var9x ? bkctflqpmnptkckehdv(var0, var7x) : bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw.EMPTY
                     );
                  }
               } else {
                  var7[0] = var13.method_17782();
                  return new bhchzcpptyvoksmewkr.bqvfnbleutdmpguxhqn(bsxpjigvdpogcwoeawd(var13.method_17784()), true, null);
               }
            }
         );
         List var9 = var8.path().stream().map(bjbuqboszjjecjhwvtr::bfxqezogxjgsojjjzvw).toList();
         return new bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr(
            var9, bfxqezogxjgsojjjzvw(var8.landing()), var6[0], var7[0], bjbuqboszjjecjhwvtr.bfxqezogxjgsojjjzvw.valueOf(var8.status().name())
         );
      } else {
         return boqdqcsleionnxvtguc(var2);
      }
   }

   private static bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(class_638 var0, bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv var1) {
      class_238 var2 = new class_238(var1.minX(), var1.minY(), var1.minZ(), var1.maxX(), var1.maxY(), var1.maxZ()).method_1011(0.001);
      int var3 = class_3532.method_15357(var2.field_1323);
      int var4 = class_3532.method_15357(var2.field_1322);
      int var5 = class_3532.method_15357(var2.field_1321);
      int var6 = class_3532.method_15384(var2.field_1320) - 1;
      int var7 = class_3532.method_15384(var2.field_1325) - 1;
      int var8 = class_3532.method_15384(var2.field_1324) - 1;

      for (int var9 = var5 - 1 >> 4; var9 <= var8 + 1 >> 4; var9++) {
         for (int var10 = var3 - 1 >> 4; var10 <= var6 + 1 >> 4; var10++) {
            if (var0.method_8402(var10, var9, class_2806.field_12803, false) == null) {
               return bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw.EMPTY;
            }
         }
      }

      double var26 = 0.0;
      double var11 = 0.0;
      double var13 = 0.0;
      double var15 = 0.0;
      int var17 = 0;
      class_2339 var18 = new class_2339();

      for (int var19 = var3; var19 <= var6; var19++) {
         for (int var20 = var4; var20 <= var7; var20++) {
            for (int var21 = var5; var21 <= var8; var21++) {
               var18.method_10103(var19, var20, var21);
               class_3610 var22 = var0.method_8316(var18);
               if (!var22.method_15769() && var22.method_15767(class_3486.field_15517)) {
                  double var23 = var20 + var22.method_15763(var0, var18);
                  if (!(var23 < var2.field_1322)) {
                     var26 = Math.max(var23 - var1.minY(), var26);
                     class_243 var25 = var22.method_15758(var0, var18);
                     if (var26 < 0.4) {
                        var25 = var25.method_1021(var26);
                     }

                     var11 += var25.field_1352;
                     var13 += var25.field_1351;
                     var15 += var25.field_1350;
                     var17++;
                  }
               }
            }
         }
      }

      return new bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(var26, var11, var13, var15, var17);
   }

   private static bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz bsxpjigvdpogcwoeawd(class_243 var0) {
      return new bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private static class_243 bfxqezogxjgsojjjzvw(bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz var0) {
      return var0 == null ? class_243.field_1353 : new class_243(var0.x(), var0.y(), var0.z());
   }

   private static bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr boqdqcsleionnxvtguc(class_243 var0) {
      class_243 var1 = bhxqotgssmnhsolyerz.bsnsgoscledcgljnroo(var0) ? var0 : class_243.field_1353;
      return new bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr(List.of(var1), var1, null, null, bjbuqboszjjecjhwvtr.bfxqezogxjgsojjjzvw.INVALID);
   }

   public record benumylyzzmtucdkghr(
      List<class_243> path, class_243 landing, class_3965 blockHit, class_1297 entityHit, bjbuqboszjjecjhwvtr.bfxqezogxjgsojjjzvw status
   ) {
      public benumylyzzmtucdkghr(
         List<class_243> path, class_243 landing, class_3965 blockHit, class_1297 entityHit, bjbuqboszjjecjhwvtr.bfxqezogxjgsojjjzvw status
      ) {
         path = List.copyOf(path);
         this.path = path;
         this.landing = landing;
         this.blockHit = blockHit;
         this.entityHit = entityHit;
         this.status = status;
      }

      public int flightTicks() {
         return Math.max(0, this.path.size() - 1);
      }

      public int sequenceTicks() {
         return 40 + this.flightTicks();
      }

      public boolean hit() {
         return this.status == bjbuqboszjjecjhwvtr.bfxqezogxjgsojjjzvw.BLOCK || this.status == bjbuqboszjjecjhwvtr.bfxqezogxjgsojjjzvw.ENTITY;
      }
   }

   public static enum bfxqezogxjgsojjjzvw {
      BLOCK,
      ENTITY,
      VOID,
      UNLOADED,
      LIMIT,
      INVALID;
   }

   public record bkctflqpmnptkckehdv(class_243 origin, class_243 velocity) {
   }
}
