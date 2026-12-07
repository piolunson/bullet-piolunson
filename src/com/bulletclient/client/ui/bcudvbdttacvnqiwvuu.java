package com.bulletclient.client.ui;

import com.bulletclient.client.util.bhyeeaavizbasbzhvqg;
import com.bulletclient.client.util.bvirssefzjundvfevqr;
import com.bulletclient.client.util.bxmdowyeecwedtuyzil;
import com.bulletclient.client.util.bxrvlhdblkyivcucihw;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_1041;
import net.minecraft.class_10799;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public final class bcudvbdttacvnqiwvuu {
   public static final float bgovuoahkfupjwbcnij = 14.0F;
   public static final float binzzqqardpjajkfuvr = 18.0F;
   private static final int beandmzgxkyrszoiker = 256;

   private bcudvbdttacvnqiwvuu() {
   }

   public static void bkctflqpmnptkckehdv(
      class_332 var0,
      class_327 var1,
      com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var2,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var3,
      String var4,
      String var5,
      double var6,
      double var8,
      float var10,
      int var11,
      int var12
   ) {
      bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var6, var8, var10, var11, var12, true);
   }

   public static void bkctflqpmnptkckehdv(
      class_332 var0,
      class_327 var1,
      com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var2,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var3,
      String var4,
      String var5,
      double var6,
      double var8,
      float var10,
      int var11,
      int var12,
      boolean var13
   ) {
      bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var6, var8, var10, var11, var12, var13, false);
   }

   public static void bkctflqpmnptkckehdv(
      class_332 var0,
      class_327 var1,
      com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var2,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var3,
      String var4,
      String var5,
      double var6,
      double var8,
      float var10,
      int var11,
      int var12,
      boolean var13,
      boolean var14
   ) {
      if (var3 != null) {
         bvirssefzjundvfevqr.bkctflqpmnptkckehdv var15 = var13
            ? bvirssefzjundvfevqr.bkctflqpmnptkckehdv(
               var3, class_310.method_1551().method_22683().method_4486(), class_310.method_1551().method_22683().method_4502()
            )
            : var3;
         if (var15 != null) {
            int var16 = (int)Math.floor(var15.left());
            int var17 = (int)Math.floor(var15.top());
            int var18 = (int)Math.ceil(var15.right());
            int var19 = (int)Math.ceil(var15.bottom());
            int var20 = var18 - var16;
            int var21 = var19 - var17;
            if (var20 > 0 && var21 > 0) {
               if (var2.bkkwfcquxgundvotqpx() && var2.bwyhhlsrdzkmlsrmhws()) {
                  if (!var14) {
                     Matrix3x2fStack var22 = var0.method_51448();
                     var22.pushMatrix();

                     try {
                        var22.translate((float)var15.left(), (float)var15.top());
                        var22.scale((float)(var15.width() / var20), (float)(var15.height() / var21));
                        bkctflqpmnptkckehdv(var0, var2, 0, 0, var20, var21, var11, var12, false);
                     } finally {
                        var22.popMatrix();
                     }
                  } else {
                     bkctflqpmnptkckehdv(var0, var2, var16, var17, var20, var21, var11, var12, true);
                  }
               }

               if (!(var10 <= 0.0F)) {
                  double var43 = bvirssefzjundvfevqr.btaykxshdwqketntxcm(var6, var8);
                  double var24 = var13 ? bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(0.5) : 1.0;
                  bhyeeaavizbasbzhvqg.bkctflqpmnptkckehdv var26 = bhyeeaavizbasbzhvqg.bkctflqpmnptkckehdv(
                     var3, var2.bbnwpmemyqficfxgmer() * var24, 9, var2.buqzxenrpjauuayggxs().equals("Bottom")
                  );
                  if (var26 != null) {
                     double var27 = var26.scale();
                     double var29 = var26.gap();
                     double var31 = var26.barThickness();
                     int var33 = (int)(255.0F * var10) << 24 | 16777215;
                     int var34 = (int)(200.0F * var10) << 24 | 1052692;
                     int var35 = (int)(255.0F * var10) << 24
                        | (
                           var43 < 0.0
                              ? 9606813
                              : (int)(255.0 * Math.min(1.0, (1.0 - var43) * 2.0)) << 16 | (int)(255.0 * Math.min(1.0, var43 * 2.0)) << 8 | 54
                        );
                     if (!var2.buqzxenrpjauuayggxs().equals("Off")) {
                        boolean var36 = !var2.buqzxenrpjauuayggxs().equals("Left");
                        double var37 = var36 ? var3.width() : var3.height();
                        bvirssefzjundvfevqr.bkctflqpmnptkckehdv var39 = var36
                           ? new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(
                              var3.centerX() - var37 * 0.5, var3.bottom() + var29, var3.centerX() + var37 * 0.5, var3.bottom() + var29 + var31
                           )
                           : new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var3.left() - var31 - var29, var3.top(), var3.left() - var29, var3.top() + var37);
                        bkctflqpmnptkckehdv(var0, var39, var43, var36, var34, var35, var14);
                        if (var2.bxupjwhopfmoljflmka() || var43 < 0.0) {
                           String var40 = var43 < 0.0 ? "?" : String.format(Locale.ROOT, "%.0f HP", var6);
                           bkctflqpmnptkckehdv(
                              var0,
                              var1,
                              var40,
                              var39.left() - var29 * (var36 ? 2 : 1) - var1.method_1727(var40) * var27 * 0.5,
                              var39.centerY() - 9.0 * var27 * 0.5,
                              var27,
                              var35,
                              var26.maxTextWidth(),
                              var13,
                              var14
                           );
                        }
                     }

                     if (var2.bzsjisbkxakgrrfnqwh() && !var4.isEmpty()) {
                        bkctflqpmnptkckehdv(var0, var1, var4, var3.centerX(), var26.nameY(), var27, var33, var26.maxTextWidth(), var13, var14);
                     }

                     if (var2.bsufvdfcyjejpqksfne() && !var5.isEmpty()) {
                        bkctflqpmnptkckehdv(var0, var1, var5, var3.centerX(), var26.itemY(), var27, var33, var26.maxTextWidth(), var13, var14);
                     }
                  }
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0,
      com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      boolean var8
   ) {
      if (var7 >>> 24 != 0) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var2, var3, var4, var5, var7);
      }

      int var9 = var1.bkvffscfwyrozdqbsko() ? var1.bylqppvrivjcegolaag((var6 >>> 24) / 255.0F) : var6;
      bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm var10 = var1.bdaglgwmuxvjbbxzfsk().bsxubcxqdnuuobulofm(bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.ENEMIES);
      bkctflqpmnptkckehdv(
         var0, var1.btejupasbixlvxxuvxs(), var2, var3, var4, var5, var10.radius(), Math.max(1, (int)Math.round(var1.bbqhavhgzxkiexfmrsu())), var6, var9, var8
      );
   }

   public static void bkctflqpmnptkckehdv(
      class_332 var0,
      class_327 var1,
      com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var2,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var3,
      bxmdowyeecwedtuyzil.benumylyzzmtucdkghr var4,
      float var5,
      Map<bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx, bvirssefzjundvfevqr.bkctflqpmnptkckehdv> var6,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var7
   ) {
      bkctflqpmnptkckehdv(
         var0, new bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv(var1, 14.0F, true), var2, var3, var4, var5, var5 * var2.brtixwuugpeqffqgnkg(), var6, var7
      );
   }

   public static bvirssefzjundvfevqr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_332 var0,
      class_327 var1,
      com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var2,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var3,
      bxmdowyeecwedtuyzil.benumylyzzmtucdkghr var4,
      float var5,
      float var6,
      Map<bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx, bvirssefzjundvfevqr.bkctflqpmnptkckehdv> var7,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var8
   ) {
      return bkctflqpmnptkckehdv(var0, new bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv(var1, 18.0F, false, true), var2, var3, var4, var5, var6, var7, var8);
   }

   public static bvirssefzjundvfevqr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var0,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var1,
      bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw var2
   ) {
      if (var0.bsnderprpvqjrgdatwc()) {
         return var0.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.FRAME, var2)
            ? var0.bdaglgwmuxvjbbxzfsk().bsxubcxqdnuuobulofm(var2).benumylyzzmtucdkghr(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.FRAME).place(var1)
            : null;
      } else {
         return var0.bkkwfcquxgundvotqpx() && var0.bwyhhlsrdzkmlsrmhws() ? var1 : null;
      }
   }

   private static bvirssefzjundvfevqr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_332 var0,
      bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv var1,
      com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var2,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var3,
      bxmdowyeecwedtuyzil.benumylyzzmtucdkghr var4,
      float var5,
      float var6,
      Map<bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx, bvirssefzjundvfevqr.bkctflqpmnptkckehdv> var7,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var8
   ) {
      if (var3 != null && !(var3.width() <= 0.0) && !(var3.height() <= 0.0)) {
         bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw var9 = var4.group();
         bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm var10 = var2.bdaglgwmuxvjbbxzfsk().bsxubcxqdnuuobulofm(var9);
         bvirssefzjundvfevqr.bkctflqpmnptkckehdv var11 = bkctflqpmnptkckehdv(var2, var3, var9);
         if (var11 != null) {
            bxmdowyeecwedtuyzil.bgwhwihbukxgcmfkmlw var12 = var10.benumylyzzmtucdkghr(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.FRAME);
            if (var7 != null) {
               var11 = bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var11, var8);
            }

            if (var6 > 0.0F && var11.intersects(var8)) {
               int var13 = (int)Math.floor(var11.left());
               int var14 = (int)Math.floor(var11.top());
               int var15 = (int)Math.ceil(var11.right()) - var13;
               int var16 = (int)Math.ceil(var11.bottom()) - var14;
               int var17 = var12.color(var2.bkctflqpmnptkckehdv(var4.distance(), 1.0F, "Box"), var6);
               int var18 = var2.bkvffscfwyrozdqbsko() ? var2.bylqppvrivjcegolaag((var17 >>> 24) / 255.0F) : var17;
               if (var1.scaled()) {
                  Matrix3x2fStack var19 = var0.method_51448();
                  var19.pushMatrix();

                  try {
                     var19.translate((float)var11.left(), (float)var11.top());
                     var19.scale((float)(var11.width() / var15), (float)(var11.height() / var16));
                     bkctflqpmnptkckehdv(
                        var0, var2.btejupasbixlvxxuvxs(), 0, 0, var15, var16, var10.radius(), var10.bewcandxznpbobtmfqm() + 1, var17, var18, false
                     );
                  } finally {
                     var19.popMatrix();
                  }
               } else {
                  bkctflqpmnptkckehdv(
                     var0,
                     var2.btejupasbixlvxxuvxs(),
                     var13,
                     var14,
                     var15,
                     var16,
                     var10.radius(),
                     var10.bewcandxznpbobtmfqm() + 1,
                     var17,
                     var18,
                     var1.pixelOutput()
                  );
               }

               if (var7 != null) {
                  var7.put(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.FRAME, var11);
               }
            }
         }

         if (var5 <= 0.0F) {
            return null;
         } else {
            double var26 = var2.bbnwpmemyqficfxgmer();
            double var27 = var1.height() * var26 + 3.0;
            boolean var28 = var2.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.HEALTH, var9);
            if (var28) {
               bkctflqpmnptkckehdv(var0, var1, var2, var10, var3, var4, var5, var26, var7);
            }

            bvirssefzjundvfevqr.bkctflqpmnptkckehdv var29 = var2.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.NAME, var9)
                  && !var4.name().isEmpty()
               ? bkctflqpmnptkckehdv(var0, var1, var10, var3, var4, var5, var26, var7)
               : null;
            double var30 = var3.top() - (var29 != null && var10.brbxjsycimscrplzccr() ? 6.0 * var26 : 0.0);
            if (var2.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.MAIN_HAND, var9)) {
               bkctflqpmnptkckehdv(
                  var0,
                  var1,
                  var10,
                  bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.MAIN_HAND,
                  var3,
                  var4.mainHand(),
                  var4.mainStack(),
                  var30 - var27 * 2.0,
                  var26,
                  var5,
                  var7
               );
            }

            if (var2.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.SHIFTING, var9) && !var4.posture().isEmpty()) {
               bkctflqpmnptkckehdv(
                  var0,
                  var1,
                  var10,
                  bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.SHIFTING,
                  var3,
                  var4.posture(),
                  class_1799.field_8037,
                  var30 - var27 * 3.0,
                  var26,
                  var5,
                  var7
               );
            }

            double var20 = var3.bottom() + 5.0;
            if (var28 && var2.bkctflqpmnptkckehdv(var9).equals("Bottom")) {
               double var22 = var10.benumylyzzmtucdkghr(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.HEALTH).size().bhjfvyxsgudcgswdbor();
               var20 += 4.0 + 3.0 * var22 + (var10.bfnutuajeiqmrkjlxpo() ? 2.0 + var1.height() * var26 * var22 : 0.0);
            }

            if (var2.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.OFFHAND, var9) && !var4.offhand().isEmpty()) {
               bkctflqpmnptkckehdv(
                  var0, var1, var10, bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.OFFHAND, var3, var4.offhand(), var4.offStack(), var20, var26, var5, var7
               );
            }

            if (var2.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.DISTANCE, var9)) {
               bkctflqpmnptkckehdv(
                  var0,
                  var1,
                  var10,
                  bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.DISTANCE,
                  var3,
                  Math.round(var4.distance()) + " m",
                  class_1799.field_8037,
                  var20 + var27 * 4.0,
                  var26,
                  var5,
                  var7
               );
            }

            if (var2.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.PING, var9) && !var4.ping().isEmpty()) {
               bkctflqpmnptkckehdv(
                  var0, var1, var10, bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.PING, var3, var4.ping(), class_1799.field_8037, var20 + var27, var26, var5, var7
               );
            }

            if (var2.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.POP_COUNTER, var9)) {
               bkctflqpmnptkckehdv(
                  var0,
                  var1,
                  var10,
                  bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.POP_COUNTER,
                  var3,
                  var4.pops() + " pops",
                  class_1799.field_8037,
                  var20 + var27 * 2.0,
                  var26,
                  var5,
                  var7
               );
            }

            if (var2.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.COOLDOWNS, var9)) {
               String var31 = var4.cooldowns().isEmpty() ? "Cooldowns —" : String.join(" · ", var4.cooldowns());
               bkctflqpmnptkckehdv(
                  var0,
                  var1,
                  var10,
                  bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.COOLDOWNS,
                  var3,
                  var31,
                  class_1799.field_8037,
                  var20 + var27 * 3.0,
                  var26,
                  var5,
                  var7
               );
            }

            if (var2.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.ARMOR, var9) && !var4.armor().isEmpty()) {
               bkctflqpmnptkckehdv(var0, var1, var10, var3, var4.armor(), var5, var26, var7);
            }

            return var29;
         }
      } else {
         return null;
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0,
      bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv var1,
      com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var2,
      bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm var3,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var4,
      bxmdowyeecwedtuyzil.benumylyzzmtucdkghr var5,
      float var6,
      double var7,
      Map<bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx, bvirssefzjundvfevqr.bkctflqpmnptkckehdv> var9
   ) {
      boolean var10 = var2.bkctflqpmnptkckehdv(var5.group()).equals("Bottom");
      double var11 = var10 ? var4.width() : var4.height();
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var13 = var10
         ? new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var4.centerX() - var11 * 0.5, var4.bottom() + 3.0, var4.centerX() + var11 * 0.5, var4.bottom() + 6.0)
         : new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var4.left() - 7.0, var4.top(), var4.left() - 4.0, var4.top() + var11);
      bxmdowyeecwedtuyzil.bgwhwihbukxgcmfkmlw var14 = var3.benumylyzzmtucdkghr(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.HEALTH);
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var15 = var14.place(var13);
      if (!var10) {
         var15 = var15.translated(0.0, (var15.height() - var13.height()) * 0.5);
      }

      int var16 = var14.color(bxlrbwggitbjmynjyzm.accent(), var6);
      int var17 = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-921037280, var6 * (float)var14.opacity().bhjfvyxsgudcgswdbor());
      double var18 = var5.health() >= 0.0 && var5.maximum() > 0.0 ? Math.max(0.0, Math.min(1.0, var5.health() / var5.maximum())) : 0.0;
      bkctflqpmnptkckehdv(var0, var15, var18, var10, var17, var16, var1.pixelOutput());
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var20 = var15;
      if (var3.bfnutuajeiqmrkjlxpo()) {
         long var21 = Math.round(var5.health() * 10.0);
         String var23 = var5.health() < 0.0 ? "?" : var21 / 10L + "." + var21 % 10L;
         double var24 = var7 * var14.size().bhjfvyxsgudcgswdbor();
         double var26 = var1.font().method_1727(var23) * var24;
         double var28 = var1.height() * var24;
         double var30 = var10 ? var15.centerX() - var26 / 2.0 : var15.left() - var26 - 3.0;
         double var32 = var10 ? var15.bottom() + 2.0 : var15.top();
         bkctflqpmnptkckehdv(
            var0, var1, var23, var30, var32, var24, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-1, var6 * (float)var14.opacity().bhjfvyxsgudcgswdbor())
         );
         var20 = new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(
            Math.min(var30, var15.left()), Math.min(var32, var15.top()), Math.max(var30 + var26, var15.right()), Math.max(var32 + var28, var15.bottom())
         );
      }

      if (var9 != null) {
         var9.put(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.HEALTH, var20);
      }
   }

   private static bvirssefzjundvfevqr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_332 var0,
      bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv var1,
      bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm var2,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var3,
      bxmdowyeecwedtuyzil.benumylyzzmtucdkghr var4,
      float var5,
      double var6,
      Map<bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx, bvirssefzjundvfevqr.bkctflqpmnptkckehdv> var8
   ) {
      bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv var9 = var2.bfejtfwtmldhhbnbouj().equals("Semi Bold")
         ? var1
         : new bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv(class_310.method_1551().field_1772, var1.size(), var1.preview(), var1.scaled());
      class_327 var10 = var9.font();
      String var12 = var2.bfymdghnhfybkvxctqm();

      String var11 = switch (var12) {
         case "Bold" -> "§l";
         case "Italic" -> "§o";
         case "Underline" -> "§n";
         default -> "";
      };
      var12 = bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(var10, var11 + var4.name(), 130);
      boolean var29 = var2.biitcyrefznlujeymqq() && var4.skin() != null;
      int var14 = var2.brbxjsycimscrplzccr() ? 3 : 0;
      int var15 = var14 + (var29 ? 12 : 0);
      int var16 = var15 + var10.method_1727(var12) + var14;
      int var17 = Math.max(var29 ? 9 : 0, var9.height()) + var14 * 2;
      double var18 = var3.top() - var17 * var6 - 3.0;
      bxmdowyeecwedtuyzil.bgwhwihbukxgcmfkmlw var20 = var2.benumylyzzmtucdkghr(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.NAME);
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var21 = var20.place(
         new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var3.centerX() - var16 * var6 / 2.0, var18, var3.centerX() + var16 * var6 / 2.0, var18 + var17 * var6)
      );
      Matrix3x2fStack var22 = var0.method_51448();
      var22.pushMatrix();

      try {
         float var23 = (float)(var6 * var20.size().bhjfvyxsgudcgswdbor());
         var22.translate((float)var21.left(), (float)var21.top());
         var22.scale(var23, var23);
         if (var2.brbxjsycimscrplzccr()) {
            int var24 = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(
               bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(var2.boydvgwesphvxfzbnzq()),
               var5 * (float)(var2.bgunqpefsatwjsyaxyg().bhjfvyxsgudcgswdbor() * var20.opacity().bhjfvyxsgudcgswdbor())
            );
            bkctflqpmnptkckehdv(var0, 0, 0, var16, var17, 3, var24, var9.pixelOutput());
         }

         if (var29) {
            int var30 = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-1, var5 * (float)var20.opacity().bhjfvyxsgudcgswdbor());
            bkctflqpmnptkckehdv(var0, var4, var14, var30, var9.pixelOutput());
         }

         var9.draw(var0, var12, var15, var14, var20.color(-1, var5), var2.brbxjsycimscrplzccr());
      } finally {
         var22.popMatrix();
      }

      if (var8 != null) {
         var8.put(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.NAME, var21);
      }

      return var21;
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0,
      bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv var1,
      bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm var2,
      bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx var3,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var4,
      String var5,
      class_1799 var6,
      double var7,
      double var9,
      float var11,
      Map<bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx, bvirssefzjundvfevqr.bkctflqpmnptkckehdv> var12
   ) {
      if (!var5.isEmpty()) {
         class_327 var13 = var1.font();
         String var14 = bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(var13, var5, 130);
         int var15 = var6.method_7960() ? 0 : 12;
         double var16 = (var13.method_1727(var14) + var15) * var9;
         bvirssefzjundvfevqr.bkctflqpmnptkckehdv var18 = new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(
            var4.centerX() - var16 / 2.0, var7, var4.centerX() + var16 / 2.0, var7 + var1.height() * var9
         );
         bxmdowyeecwedtuyzil.bgwhwihbukxgcmfkmlw var19 = var2.benumylyzzmtucdkghr(var3);
         bvirssefzjundvfevqr.bkctflqpmnptkckehdv var20 = var19.place(var18);
         double var21 = var9 * var19.size().bhjfvyxsgudcgswdbor();
         float var23 = var11 * (float)var19.opacity().bhjfvyxsgudcgswdbor();
         if (var15 > 0 && var23 > 0.0F) {
            bkctflqpmnptkckehdv(var0, var6, var20.left(), var20.top() - 1.0, var21 * 0.625, var23, var1.pixelOutput());
         }

         bkctflqpmnptkckehdv(var0, var1, var14, var20.left() + var15 * var21, var20.top(), var21, var19.color(-1, var11));
         if (var12 != null) {
            var12.put(var3, var20);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0,
      bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv var1,
      bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm var2,
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var3,
      List<bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv> var4,
      float var5,
      double var6,
      Map<bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx, bvirssefzjundvfevqr.bkctflqpmnptkckehdv> var8
   ) {
      class_327 var9 = var1.font();
      int var10 = var1.preview() ? var4.stream().mapToInt(var1x -> var9.method_1727(var1x.durability())).max().orElse(0) : var9.method_1727("100%");
      int var11 = Math.max(56, var10 + 29);
      byte var12 = 28;
      double var13 = var3.right() + 4.0;
      bxmdowyeecwedtuyzil.bgwhwihbukxgcmfkmlw var15 = var2.benumylyzzmtucdkghr(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.ARMOR);
      bvirssefzjundvfevqr.bkctflqpmnptkckehdv var16 = var15.place(
         new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var13, var3.bottom() - var4.size() * var12 * var6, var13 + var11 * var6, var3.bottom())
      );
      Matrix3x2fStack var17 = var0.method_51448();
      var17.pushMatrix();

      try {
         float var18 = (float)(var6 * var15.size().bhjfvyxsgudcgswdbor());
         var17.translate((float)var16.left(), (float)var16.top());
         var17.scale(var18, var18);
         int var19 = var15.color(-1, var5);
         float var20 = var5 * (float)var15.opacity().bhjfvyxsgudcgswdbor();
         int var21 = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-334491626, var20);
         int var22 = (var12 - 4 - var1.height()) / 2;

         for (int var23 = 0; var23 < var4.size(); var23++) {
            bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv var24 = (bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv)var4.get(var23);
            int var25 = var23 * var12;
            bkctflqpmnptkckehdv(var0, 0, var25, var11, var12 - 4, 5, var21, var1.pixelOutput());
            if (var1.preview()) {
               bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv(var20, () -> var0.method_51427(var24.stack(), 4, var25 + 4));
            } else if (var20 > 0.0F) {
               bkctflqpmnptkckehdv(var0, var24.stack(), 4.0, var25 + 4, 1.0, var20, var1.pixelOutput());
            }

            String var26 = var24.durability();
            var1.draw(var0, var26, var11 - 6 - var9.method_1727(var26), var25 + var22, var19, true);
         }
      } finally {
         var17.popMatrix();
      }

      if (var8 != null) {
         var8.put(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.ARMOR, var16);
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0, bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv var1, String var2, double var3, double var5, double var7, int var9
   ) {
      Matrix3x2fStack var10 = var0.method_51448();
      var10.pushMatrix();

      try {
         var10.translate((float)var3, (float)var5);
         var10.scale((float)var7, (float)var7);
         var1.draw(var0, var2, 0, 0, var9, false);
      } finally {
         var10.popMatrix();
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0, String var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, boolean var10
   ) {
      bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr var11 = var10 ? bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr.capture(var0) : null;
      if (var11 != null) {
         var11.pushAt(var0, var2, var3);
         var3 = 0;
         var2 = 0;
         var4 = Math.max(1, var11.width(var4));
         var5 = Math.max(1, var11.height(var5));
         var7 = Math.max(1, var11.height(var7));
      }

      try {
         bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var7, var6 / 30.0, var8, var9);
      } finally {
         if (var11 != null) {
            var0.method_51448().popMatrix();
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr var8 = var7 ? bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr.capture(var0) : null;
      if (var8 == null) {
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var1, var2, var3, var4, var5, var6);
      } else {
         var8.pushAt(var0, var1, var2);

         try {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, 0, 0, Math.max(1, var8.width(var3)), Math.max(1, var8.height(var4)), var8.height(var5), var6);
         } finally {
            var0.method_51448().popMatrix();
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, bxmdowyeecwedtuyzil.benumylyzzmtucdkghr var1, int var2, int var3, boolean var4) {
      bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr var5 = var4 ? bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr.capture(var0) : null;
      int var6 = 9;
      if (var5 != null) {
         var5.pushAt(var0, var2, var2);
         var2 = 0;
         var6 = Math.max(1, var5.height(var6));
      }

      try {
         var0.method_25293(class_10799.field_56883, var1.skin(), var2, var2, 8.0F, 8.0F, var6, var6, 8, 8, 64, 64, var3);
         var0.method_25293(class_10799.field_56883, var1.skin(), var2, var2, 40.0F, 8.0F, var6, var6, 8, 8, 64, 64, var3);
      } finally {
         if (var5 != null) {
            var0.method_51448().popMatrix();
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, class_1799 var1, double var2, double var4, double var6, float var8, boolean var9) {
      Matrix3x2fStack var10 = var0.method_51448();
      bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr var11 = var9 ? bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr.capture(var0) : null;
      if (var11 != null) {
         var11.pushAt(var0, var2, var4);
         var6 = Math.max(1, var11.height(16.0 * var6)) / 16.0;
      } else {
         var10.pushMatrix();
         var10.translate((float)var2, (float)var4);
      }

      try {
         var10.scale((float)var6, (float)var6);
         bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv(var8, () -> var0.method_51427(var1, 0, 0));
      } finally {
         var10.popMatrix();
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0, class_327 var1, String var2, double var3, double var5, double var7, int var9, double var10, boolean var12, boolean var13
   ) {
      if (Double.isFinite(var7) && !(var7 <= 0.0) && Double.isFinite(var10) && !(var10 <= 0.0)) {
         int var14 = (int)Math.floor(var10 / var7);
         if (var12) {
            int var15 = class_310.method_1551().method_22683().method_4486();
            var14 = Math.min(var14, (int)Math.floor(var15 / var7));
         }

         if (var14 >= var1.method_1727("…")) {
            String var19 = var1.method_1727(var2) <= var14 ? var2 : var1.method_27523(var2, Math.max(0, var14 - var1.method_1727("…"))) + "…";
            var0.method_51448().pushMatrix();

            try {
               var0.method_51448().translate((float)(var3 - var1.method_1727(var19) * var7 * 0.5), (float)var5);
               var0.method_51448().scale((float)var7, (float)var7);
               if (var13) {
                  new bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv(var1, 9.0F, false).draw(var0, var19, 0, 0, var9, false);
               } else {
                  bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var1, var19, 0, 0, var9, true);
               }
            } finally {
               var0.method_51448().popMatrix();
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0, bvirssefzjundvfevqr.bkctflqpmnptkckehdv var1, double var2, boolean var4, int var5, int var6, boolean var7
   ) {
      double var8 = var1.left();
      double var10 = var1.top();
      double var12 = var1.width();
      double var14 = var1.height();
      if (Double.isFinite(var8) && Double.isFinite(var10) && Double.isFinite(var12) && Double.isFinite(var14) && !(var12 <= 0.0) && !(var14 <= 0.0)) {
         bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr var16 = var7 ? bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr.capture(var0) : null;
         if (var16 == null) {
            benumylyzzmtucdkghr(var0, var8, var10, var12, var14, var5);
            if (var2 > 0.0 && var4) {
               benumylyzzmtucdkghr(var0, var8, var10, var12 * var2, var14, var6);
            } else if (var2 > 0.0) {
               double var23 = var14 * var2;
               benumylyzzmtucdkghr(var0, var8, var1.bottom() - var23, var12, var23, var6);
            }
         } else {
            int var17 = Math.max(1, var16.width(var12));
            int var18 = Math.max(1, var16.height(var14));
            var16.pushAt(var0, var8, var10);

            try {
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, 0, 0, var17, var18, var5);
               if (var2 > 0.0 && var4) {
                  int var24 = Math.max(1, (int)Math.round(var17 * var2));
                  bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, 0, 0, var24, var18, var6);
               } else if (var2 > 0.0) {
                  int var19 = Math.max(1, (int)Math.round(var18 * var2));
                  bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, 0, var18 - var19, var17, var19, var6);
               }
            } finally {
               var0.method_51448().popMatrix();
            }
         }
      }
   }

   private static void benumylyzzmtucdkghr(class_332 var0, double var1, double var3, double var5, double var7, int var9) {
      if (Double.isFinite(var1) && Double.isFinite(var3) && Double.isFinite(var5) && Double.isFinite(var7) && !(var5 <= 0.0) && !(var7 <= 0.0)) {
         Matrix3x2fStack var10 = var0.method_51448();
         var10.pushMatrix();

         try {
            var10.translate((float)var1, (float)var3);
            var10.scale((float)var5, (float)var7);
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, 0, 0, 1, 1, var9);
         } finally {
            var10.popMatrix();
         }
      }
   }

   private record benumylyzzmtucdkghr(double originX, double originY, double scaleX, double scaleY) {
      static bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr capture(class_332 var0) {
         class_1041 var1 = class_310.method_1551().method_22683();
         Matrix3x2fStack var2 = var0.method_51448();
         double var3 = (double)var1.method_4489() / var1.method_4486();
         double var5 = (double)var1.method_4506() / var1.method_4502();
         double var7 = var2.m00() * var3;
         double var9 = var2.m11() * var5;
         return Double.isFinite(var7) && Double.isFinite(var9) && !(var7 <= 0.0) && !(var9 <= 0.0)
            ? new bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr(var2.m20() * var3, var2.m21() * var5, var7, var9)
            : null;
      }

      int width(double var1) {
         return (int)Math.round(var1 * this.scaleX);
      }

      int height(double var1) {
         return (int)Math.round(var1 * this.scaleY);
      }

      void pushAt(class_332 var1, double var2, double var4) {
         Matrix3x2fStack var6 = var1.method_51448();
         double var7 = Math.round(this.originX + var2 * this.scaleX);
         double var9 = Math.round(this.originY + var4 * this.scaleY);
         var6.pushMatrix();
         var6.translate((float)((var7 - this.originX) / this.scaleX), (float)((var9 - this.originY) / this.scaleY));
         var6.scale((float)(1.0 / this.scaleX), (float)(1.0 / this.scaleY));
      }
   }

   private record bkctflqpmnptkckehdv(class_327 font, float size, boolean preview, boolean scaled) {
      bkctflqpmnptkckehdv(class_327 var1, float var2, boolean var3) {
         this(var1, var2, var3, false);
      }

      boolean pixelOutput() {
         return !this.preview && !this.scaled;
      }

      int height() {
         return this.font == class_310.method_1551().field_1772 ? 9 : bxrvlhdblkyivcucihw.bxxahpbipmllcftmlok(this.size);
      }

      void draw(class_332 var1, String var2, int var3, int var4, int var5, boolean var6) {
         if (var5 >>> 24 != 0) {
            int var7 = this.font == class_310.method_1551().field_1772 ? var4 : bxrvlhdblkyivcucihw.brdmrfeixepxqautxdi(this.size, var4);
            if (this.scaled && !this.preview) {
               face(var1, this.font, var2, var3, var7, var5, var6);
            } else if (!this.preview) {
               this.drawWorldPixels(var1, var2, var3, var4, var7, var5, var6);
            } else {
               int var8 = var5 & 0xFF000000;
               bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, this.font, var2, var3 - 1, var7, var8, false);
               bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, this.font, var2, var3 + 1, var7, var8, false);
               bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, this.font, var2, var3, var7 - 1, var8, false);
               bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, this.font, var2, var3, var7 + 1, var8, false);
               bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, this.font, var2, var3, var7, var5, false);
            }
         }
      }

      private void drawWorldPixels(class_332 var1, String var2, int var3, int var4, int var5, int var6, boolean var7) {
         bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr var8 = bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr.capture(var1);
         if (var8 != null) {
            if (this.size * var8.scaleY() > 256.0) {
               face(var1, this.font, var2, var3, var5, var6, var7);
            } else {
               boolean var9 = this.font == class_310.method_1551().field_1772;
               int var10 = Math.max(1, var8.height(this.size));
               int var11 = var9 ? Math.max(1, var8.height(1.0)) : 1;
               if (!var9 || !(Math.abs(var8.scaleX() - var11) > 0.001) && !(Math.abs(var8.scaleY() - var11) > 0.001)) {
                  class_327 var12 = var9 ? this.font : bxrvlhdblkyivcucihw.batqmzqcbmuzfjtbnmu(var10, 1.0F);
                  if (var12 == null) {
                     face(var1, this.font, var2, var3, var5, var6, var7);
                  } else {
                     double var13 = var3 + (this.font.method_1727(var2) - var12.method_1727(var2) * var11 / var8.scaleX()) * 0.5;
                     var8.pushAt(var1, var13, var4);

                     try {
                        if (var11 > 1) {
                           var1.method_51448().scale(var11, var11);
                        }

                        face(var1, var12, var2, 0, var9 ? 0 : bxrvlhdblkyivcucihw.brdmrfeixepxqautxdi(var10, 0.0F), var6, var7);
                     } finally {
                        var1.method_51448().popMatrix();
                     }
                  }
               } else {
                  face(var1, this.font, var2, var3, var5, var6, var7);
               }
            }
         }
      }

      private static void face(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5, boolean var6) {
         if (!var6) {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var1, var2, var3 + 1, var4 + 1, var5 & 0xFF000000, false);
         }

         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var1, var2, var3, var4, var5, false);
      }
   }
}
