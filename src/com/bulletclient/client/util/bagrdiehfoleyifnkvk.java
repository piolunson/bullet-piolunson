package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.DoubleUnaryOperator;
import java.util.function.Function;

public final class bagrdiehfoleyifnkvk {
   public static final double bmlzszbnxzldafrdxmc = 0.65;
   public static final double bsibesrfodbmkbbjsmc = 2.0;
   public static final double bfydbbbmptyrlhfqzpj = 8.0;
   public static final double bcxobstosvshpjeoeig = 6.0;
   public static final double blzrkoemqvkplvoishj = 0.02;
   public static final double bkarlplrqviqcvlktjo = 0.02;
   private static final double bjhyyxkvnmeyhopktei = 1.0E-8;
   private static final bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw bhpyehycdtnhqqfgoxq = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.0, 0.0, 0.0);
   private static final bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw bjztnkvlofuahhmwiyo = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(1.0, 0.0, 0.0);

   private bagrdiehfoleyifnkvk() {
   }

   public static bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe var0, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1
   ) {
      if (var0.ground()) {
         return new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var1.x(), var0.cell().y(), var1.z());
      } else {
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var2 = var0.cell()
            .add(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.5, 0.0625, 0.5))
            .add(var0.first().scale(0.5));
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var3 = var0.cell()
            .add(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.5, 0.0625, 0.5))
            .add(var0.second().scale(0.5));
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var4 = var3.subtract(var2);
         double var5 = var4.x() == 0.0
            ? var1.z() - var0.cell().z()
            : (var4.z() == 0.0 ? var1.x() - var0.cell().x() : ((var1.x() - var2.x()) * var4.x() + (var1.z() - var2.z()) * var4.z()) * 2.0);
         double var7 = var4.y() * 2.0;
         return new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(
            var2.x() + var4.x() * var5, var2.y() + var7 * var5 + (var7 < 0.0 ? 1.0 : (var7 > 0.0 ? 0.5 : 0.0)), var2.z() + var4.z() * var5
         );
      }
   }

   public static bagrdiehfoleyifnkvk.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var2,
      Function<bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw, bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe> var3
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, false);
   }

   public static bagrdiehfoleyifnkvk.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var2,
      Function<bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw, bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe> var3,
      boolean var4
   ) {
      bagrdiehfoleyifnkvk.bssjifcbliuubueddkh var5 = new bagrdiehfoleyifnkvk.bssjifcbliuubueddkh(
         var0,
         new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var1.x(), var1.x()),
         new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var1.z(), var1.z()),
         new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var2.x(), var2.x()),
         new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var2.z(), var2.z()),
         var4
      );
      ArrayList var6 = new ArrayList();
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv[] var7 = new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv[]{null};
      if (bkctflqpmnptkckehdv(var5, var3, var6, var7) && var6.size() == 1) {
         bagrdiehfoleyifnkvk.bssjifcbliuubueddkh var8 = (bagrdiehfoleyifnkvk.bssjifcbliuubueddkh)var6.getFirst();
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var9 = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(
            var8.x().middle(),
            bkctflqpmnptkckehdv(var8.rail(), new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var8.x().middle(), var8.rail().cell().y(), var8.z().middle())).y(),
            var8.z().middle()
         );
         return new bagrdiehfoleyifnkvk.bvgzgwrclrwtmyyzdmz(
            var9, new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var8.vx().middle(), 0.0, var8.vz().middle()), var7[0], var8.onGround()
         );
      } else {
         return null;
      }
   }

   public static bagrdiehfoleyifnkvk.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var0,
      Function<bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw, bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe> var1,
      double var2
   ) {
      if (bkctflqpmnptkckehdv(var0) && var1 != null && Double.isFinite(var2) && !(var2 < 0.0) && !(var2 > 0.02) && var0.sample().velocity().y() == 0.0) {
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var4 = var0.sample().box().center();
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var5 = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var4.x(), var0.sample().box().min().y(), var4.z());
         bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe var6 = (bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe)var1.apply(var5);
         if (var6 == null) {
            return null;
         } else {
            double var7 = var2 == 0.0 ? 0.0 : 0.02;
            bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var9 = var0.sample().velocity();
            ArrayList var10 = new ArrayList();

            for (int var11 = (int)Math.floor(var5.x() - var7); var11 <= Math.floor(var5.x() + var7); var11++) {
               for (int var12 = (int)Math.floor(var5.z() - var7); var12 <= Math.floor(var5.z() + var7); var12++) {
                  bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var13 = new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var5.x() - var7, var5.x() + var7)
                     .clip(var11, Math.nextDown(var11 + 1.0));
                  bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var14 = new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var5.z() - var7, var5.z() + var7)
                     .clip(var12, Math.nextDown(var12 + 1.0));
                  bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe var15 = (bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe)var1.apply(
                     new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var13.middle(), var5.y(), var14.middle())
                  );
                  if (var15 == null) {
                     return null;
                  }

                  var10.add(
                     new bagrdiehfoleyifnkvk.bssjifcbliuubueddkh(
                        var15,
                        var13,
                        var14,
                        new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var9.x() - var2, var9.x() + var2),
                        new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var9.z() - var2, var9.z() + var2),
                        false
                     )
                  );
               }
            }

            ArrayList var39 = new ArrayList(List.of(bhpyehycdtnhqqfgoxq));
            ArrayList var40 = new ArrayList(List.of(Math.max(0.0, Math.sqrt(2.0) * var7 - 0.02)));
            ArrayList var41 = new ArrayList();
            bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var42 = var5;
            bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var43 = var9;
            boolean var16 = false;
            int var17 = (int)Math.ceil(var0.offsetTicks() + var0.maxFlightTicks());

            for (int var18 = 0; var18 < var17; var18++) {
               bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe var19 = (bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe)var1.apply(var42);
               if (var19 == null) {
                  break;
               }

               bagrdiehfoleyifnkvk.bvgzgwrclrwtmyyzdmz var20 = bkctflqpmnptkckehdv(var19, var42, var43, var1, var16);
               if (var20 == null) {
                  break;
               }

               ArrayList var21 = new ArrayList();
               bxxahpbipmllcftmlok.bkctflqpmnptkckehdv[] var22 = new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv[]{null};
               boolean var23 = true;

               for (bagrdiehfoleyifnkvk.bssjifcbliuubueddkh var25 : var10) {
                  if (!bkctflqpmnptkckehdv(var25, var1, var21, var22)) {
                     var23 = false;
                     break;
                  }
               }

               if (!var23 || var21.isEmpty() || var21.size() > 128) {
                  break;
               }

               LinkedHashMap var44 = new LinkedHashMap();

               for (bagrdiehfoleyifnkvk.bssjifcbliuubueddkh var26 : var21) {
                  var44.merge(
                     new bagrdiehfoleyifnkvk.bhchzcpptyvoksmewkr(var26.rail(), var26.onGround()), var26, bagrdiehfoleyifnkvk.bssjifcbliuubueddkh::union
                  );
               }

               var10 = new ArrayList(var44.values());
               var42 = var20.feet();
               var43 = var20.velocity();
               var16 = var20.onGround();
               var39.add(var42.subtract(var5));
               double var46 = 0.0;

               for (bagrdiehfoleyifnkvk.bssjifcbliuubueddkh var28 : var10) {
                  for (double var32 : var28.x().ends()) {
                     for (double var37 : var28.z().ends()) {
                        var46 = Math.max(
                           var46,
                           new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(
                                 var32, bkctflqpmnptkckehdv(var28.rail(), new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var32, 0.0, var37)).y(), var37
                              )
                              .subtract(var42)
                              .length()
                        );
                     }
                  }
               }

               var40.add(Math.max(0.0, var46 - 0.02 - 0.02 * (var18 + 1)));
               double var47 = (var0.sample().box().max().x() - var0.sample().box().min().x()) * 0.5;
               double var48 = (var0.sample().box().max().z() - var0.sample().box().min().z()) * 0.5;
               double var49 = var0.sample().box().max().y() - var0.sample().box().min().y();
               var41.add(
                  new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(
                     var22[0].min().subtract(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var47, 0.0, var48)),
                     var22[0].max().add(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var47, var49, var48))
                  )
               );
            }

            return var39.size() < 2
               ? null
               : new bagrdiehfoleyifnkvk.benumylyzzmtucdkghr(
                  var0.sample(),
                  var0.leadTicks(),
                  var0.ageTicks(),
                  Math.min(var0.maxFlightTicks(), var39.size() - 1 - var0.offsetTicks()),
                  new bagrdiehfoleyifnkvk.bvvjsfohvxmiundfxqx(var39, var40, var2, -1.0, var41)
               );
         }
      } else {
         return null;
      }
   }

   private static bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe var0, bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var1, bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var2
   ) {
      double var3 = Double.POSITIVE_INFINITY;
      double var5 = Double.NEGATIVE_INFINITY;

      for (double var10 : var1.ends()) {
         for (double var15 : var2.ends()) {
            double var17 = bkctflqpmnptkckehdv(var0, new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var10, 0.0, var15)).y();
            var3 = Math.min(var3, var17);
            var5 = Math.max(var5, var17);
         }
      }

      return new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var3, var5);
   }

   private static boolean bkctflqpmnptkckehdv(
      bagrdiehfoleyifnkvk.bssjifcbliuubueddkh var0,
      Function<bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw, bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe> var1,
      List<bagrdiehfoleyifnkvk.bssjifcbliuubueddkh> var2,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv[] var3
   ) {
      if (var0.rail().ground()) {
         return benumylyzzmtucdkghr(var0, var1, var2, var3);
      } else {
         bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe var4 = var0.rail();
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var5 = var4.second().subtract(var4.first());
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var6 = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var5.x(), 0.0, var5.z());
         var6 = var6.scale(1.0 / var6.length());
         double var7 = Math.signum(var5.y()) * -0.0078125;
         bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var9 = var0.vx().add(var6.x() * var7);
         bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var10 = var0.vz().add(var6.z() * var7);
         bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var11 = new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(
            Math.min(2.0, Math.hypot(var9.minAbs(), var10.minAbs())), Math.min(2.0, Math.hypot(var9.maxAbs(), var10.maxAbs()))
         );
         bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var12 = var9.scale(var6.x()).add(var10.scale(var6.z()));
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var13 = bkctflqpmnptkckehdv(
            var4, new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var0.x().low(), 0.0, var0.z().low())
         );
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var14 = bkctflqpmnptkckehdv(
            var4, new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var0.x().high(), 0.0, var0.z().high())
         );
         bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var15 = new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(
            Math.min(var13.x(), var14.x()), Math.max(var13.x(), var14.x())
         );
         bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var16 = new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(
            Math.min(var13.z(), var14.z()), Math.max(var13.z(), var14.z())
         );

         for (double var20 : var0.x().ends()) {
            for (double var25 : var0.z().ends()) {
               bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var27 = bkctflqpmnptkckehdv(var4, new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var20, 0.0, var25));
               var15 = var15.union(new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var27.x(), var27.x()));
               var16 = var16.union(new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var27.z(), var27.z()));
            }
         }

         bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var43 = bkctflqpmnptkckehdv(var4, var0.x(), var0.z());

         for (int var21 : new int[]{-1, 1}) {
            if ((var21 >= 0 || !(var12.low() >= 0.0)) && (var21 <= 0 || !(var12.high() < 0.0))) {
               bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var47 = var11;
               if (var4.braking()) {
                  var47 = new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(
                     var11.low() < 0.03 ? 0.0 : var11.low() * 0.5, var11.high() < 0.03 ? 0.0 : var11.high() * 0.5
                  );
               }

               bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var48 = var6.scale(var21);
               bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var49 = var47.scale(var48.x()).clamp(-0.4, 0.4);
               bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var50 = var47.scale(var48.z()).clamp(-0.4, 0.4);
               bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var26 = var15.add(var49);
               bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var51 = var16.add(var50);
               double var28 = var4.cell().y() + (var4.ascending() ? 1 : 0);
               bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var30 = new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(
                  new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(Math.min(var15.low(), var26.low()), var28, Math.min(var16.low(), var51.low())),
                  new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(Math.max(var15.high(), var26.high()), var28, Math.max(var16.high(), var51.high()))
               );
               var3[0] = var3[0] == null ? var30 : bkctflqpmnptkckehdv(var3[0], var30);
               if (Math.floor(var26.high()) - Math.floor(var26.low()) > 2.0 || Math.floor(var51.high()) - Math.floor(var51.low()) > 2.0) {
                  return false;
               }

               for (int var31 = (int)Math.floor(var26.low()); var31 <= (int)Math.floor(var26.high()); var31++) {
                  for (int var32 = (int)Math.floor(var51.low()); var32 <= (int)Math.floor(var51.high()); var32++) {
                     bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var33 = var26.clip(var31, Math.nextDown(var31 + 1.0));
                     bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var34 = var51.clip(var32, Math.nextDown(var32 + 1.0));
                     if (!(var33.low() > var33.high()) && !(var34.low() > var34.high())) {
                        double var35 = var28;

                        for (bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var38 : List.of(var4.first(), var4.second())) {
                           if (var38.y() != 0.0 && var31 - var4.cell().x() == var38.x() && var32 - var4.cell().z() == var38.z()) {
                              var35 = var28 + var38.y();
                              break;
                           }
                        }

                        bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe var52 = (bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe)var1.apply(
                           new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var33.middle(), var35, var34.middle())
                        );
                        if (var52 == null) {
                           return false;
                        }

                        bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var53 = bkctflqpmnptkckehdv(var52, var33, var34);
                        bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var39 = var52.ground()
                           ? new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(0.0, 0.0)
                           : var43.add(var53.scale(-1.0)).scale(0.05);
                        bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var40 = var47.scale(0.96).add(var39);
                        bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var41 = var48;
                        if (var31 != var4.cell().x() || var32 != var4.cell().z()) {
                           var40 = new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var40.minAbs(), var40.maxAbs());
                           var41 = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var31 - var4.cell().x(), 0.0, var32 - var4.cell().z());
                        }

                        if (var4.powered()) {
                           var40 = bkctflqpmnptkckehdv(var40, var4.kick() * (var6.x() * var41.x() + var6.z() * var41.z()));
                        }

                        var2.add(new bagrdiehfoleyifnkvk.bssjifcbliuubueddkh(var52, var33, var34, var40.scale(var41.x()), var40.scale(var41.z()), false));
                     }
                  }
               }
            }
         }

         return true;
      }
   }

   private static boolean benumylyzzmtucdkghr(
      bagrdiehfoleyifnkvk.bssjifcbliuubueddkh var0,
      Function<bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw, bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe> var1,
      List<bagrdiehfoleyifnkvk.bssjifcbliuubueddkh> var2,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv[] var3
   ) {
      double var4 = var0.onGround() ? 0.5 : 1.0;
      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var6 = var0.vx().clamp(-0.4, 0.4).scale(var4);
      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var7 = var0.vz().clamp(-0.4, 0.4).scale(var4);
      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var8 = var0.x().add(var6);
      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var9 = var0.z().add(var7);
      double var10 = var0.rail().cell().y();
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var12 = new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(
         new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(Math.min(var0.x().low(), var8.low()), var10, Math.min(var0.z().low(), var9.low())),
         new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(Math.max(var0.x().high(), var8.high()), var10, Math.max(var0.z().high(), var9.high()))
      );
      var3[0] = var3[0] == null ? var12 : bkctflqpmnptkckehdv(var3[0], var12);
      if (!(Math.floor(var8.high()) - Math.floor(var8.low()) > 2.0) && !(Math.floor(var9.high()) - Math.floor(var9.low()) > 2.0)) {
         for (int var13 = (int)Math.floor(var8.low()); var13 <= Math.floor(var8.high()); var13++) {
            for (int var14 = (int)Math.floor(var9.low()); var14 <= Math.floor(var9.high()); var14++) {
               bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var15 = var8.clip(var13, Math.nextDown(var13 + 1.0));
               bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var16 = var9.clip(var14, Math.nextDown(var14 + 1.0));
               if (!(var15.low() > var15.high()) && !(var16.low() > var16.high())) {
                  bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe var17 = (bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe)var1.apply(
                     new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var15.middle(), var10, var16.middle())
                  );
                  if (var17 == null || !var17.ground() || var17.cell().y() != var10) {
                     return false;
                  }

                  var2.add(new bagrdiehfoleyifnkvk.bssjifcbliuubueddkh(var17, var15, var16, var6, var7, true));
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var0, double var1) {
      double var3 = Double.POSITIVE_INFINITY;
      double var5 = Double.NEGATIVE_INFINITY;
      ArrayList var7 = new ArrayList(List.of(var0.low(), var0.high()));

      for (double var11 : new double[]{-0.01, 0.01}) {
         for (double var16 : new double[]{Math.nextDown(var11), var11, Math.nextUp(var11)}) {
            if (var16 >= var0.low() && var16 <= var0.high()) {
               var7.add(var16);
            }
         }
      }

      for (double var19 : var7) {
         double var20 = Math.abs(var19) > 0.01 ? var19 + Math.copySign(0.06, var19) : (var1 != 0.0 ? var1 * 0.02 : var19);
         var3 = Math.min(var3, var20);
         var5 = Math.max(var5, var20);
      }

      return new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var3, var5);
   }

   private static bxxahpbipmllcftmlok.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var0, bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var1
   ) {
      return new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(
         new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(
            Math.min(var0.min().x(), var1.min().x()), Math.min(var0.min().y(), var1.min().y()), Math.min(var0.min().z(), var1.min().z())
         ),
         new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(
            Math.max(var0.max().x(), var1.max().x()), Math.max(var0.max().y(), var1.max().y()), Math.max(var0.max().z(), var1.max().z())
         )
      );
   }

   public static bagrdiehfoleyifnkvk.benumylyzzmtucdkghr bkctflqpmnptkckehdv(bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var0, double var1) {
      if (bkctflqpmnptkckehdv(var0) && var0.sample().velocity().y() == 0.0 && Double.isFinite(var1) && !(var1 < 0.0) && !(var1 > 0.02)) {
         ArrayList var3 = new ArrayList(List.of(bhpyehycdtnhqqfgoxq));
         double var4 = var1 == 0.0 ? 0.0 : 0.02;
         ArrayList var6 = new ArrayList(List.of(Math.max(0.0, Math.sqrt(2.0) * var4 - 0.02)));
         ArrayList var7 = new ArrayList();
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var8 = var0.sample().velocity();
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var9 = bhpyehycdtnhqqfgoxq;
         bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var10 = new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var8.x() - var1, var8.x() + var1);
         bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var11 = new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var8.z() - var1, var8.z() + var1);
         bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var12 = new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(-var4, var4);
         bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var13 = new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(-var4, var4);
         int var14 = (int)Math.ceil(var0.offsetTicks() + var0.maxFlightTicks());
         bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var15 = var0.sample().box();

         for (int var16 = 0; var16 < var14; var16++) {
            var8 = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(
               Math.max(-0.4, Math.min(0.4, var8.x())) * 0.5, 0.0, Math.max(-0.4, Math.min(0.4, var8.z())) * 0.5
            );
            var10 = var10.clamp(-0.4, 0.4).scale(0.5);
            var11 = var11.clamp(-0.4, 0.4).scale(0.5);
            bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var17 = var12;
            bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var18 = var13;
            var12 = var12.add(var10);
            var13 = var13.add(var11);
            var9 = var9.add(var8);
            var3.add(var9);
            double var19 = Math.hypot(Math.max(var9.x() - var12.low(), var12.high() - var9.x()), Math.max(var9.z() - var13.low(), var13.high() - var9.z()));
            var6.add(Math.max(0.0, var19 - 0.02 - 0.02 * (var16 + 1)));
            var7.add(
               new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(
                  var15.min().add(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(Math.min(var17.low(), var12.low()), 0.0, Math.min(var18.low(), var13.low()))),
                  var15.max().add(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(Math.max(var17.high(), var12.high()), 0.0, Math.max(var18.high(), var13.high())))
               )
            );
         }

         return new bagrdiehfoleyifnkvk.benumylyzzmtucdkghr(
            var0.sample(),
            var0.leadTicks(),
            var0.ageTicks(),
            var0.maxFlightTicks(),
            new bagrdiehfoleyifnkvk.bvvjsfohvxmiundfxqx(var3, var6, var1, -1.0, var7, true)
         );
      } else {
         return null;
      }
   }

   public static bagrdiehfoleyifnkvk.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      Function<bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw, bagrdiehfoleyifnkvk.bsxubcxqdnuuobulofm> var2
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, 0.02);
   }

   public static bagrdiehfoleyifnkvk.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      Function<bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw, bagrdiehfoleyifnkvk.bsxubcxqdnuuobulofm> var2,
      double var3
   ) {
      if (bkctflqpmnptkckehdv(var0)
         && var1 != null
         && var2 != null
         && Double.isFinite(var3)
         && !(var3 < 0.0)
         && !(var3 > 0.02)
         && (var1.equals(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(1.0, 0.0, 0.0)) || var1.equals(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.0, 0.0, 1.0)))
         )
       {
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var5 = var0.sample().velocity();
         double var6 = var1.x() == 1.0 ? var5.x() : var5.z();
         if (var5.y() == 0.0 && !(Math.abs(var1.x() == 1.0 ? var5.z() : var5.x()) > 1.0E-5)) {
            ArrayList var8 = new ArrayList();
            ArrayList var9 = new ArrayList();
            var8.add(bhpyehycdtnhqqfgoxq);
            var9.add(0.0);
            double var10 = 0.0;
            double var12 = Math.signum(var6);
            double var14 = var3 == 0.0 ? 0.0 : 0.02;
            double var16 = -var14;
            double var18 = var14;
            double var20 = var6 - var3;
            double var22 = var6 + var3;
            int var24 = (int)Math.ceil(var0.offsetTicks() + var0.maxFlightTicks());

            for (int var25 = 0; var25 < var24; var25++) {
               bagrdiehfoleyifnkvk.bsxubcxqdnuuobulofm var26 = (bagrdiehfoleyifnkvk.bsxubcxqdnuuobulofm)var2.apply(var1.scale(var10));
               if (var26 == null || var26.kick() < -1 || var26.kick() > 1 || var26.powered() && var26.braking()) {
                  break;
               }

               ArrayList var27 = new ArrayList();
               var27.add(var26);
               boolean var28 = true;
               double var29 = var16;

               while (true) {
                  bagrdiehfoleyifnkvk.bsxubcxqdnuuobulofm var31 = (bagrdiehfoleyifnkvk.bsxubcxqdnuuobulofm)var2.apply(var1.scale(var29));
                  if (var31 == null || var31.kick() < -1 || var31.kick() > 1 || var31.powered() && var31.braking()) {
                     var28 = false;
                     break;
                  }

                  if (!var27.contains(var31)) {
                     var27.add(var31);
                  }

                  if (var29 >= var18) {
                     break;
                  }

                  var29 = Math.min(var18, var29 + 0.5);
               }

               if (!var28) {
                  break;
               }

               var29 = Double.POSITIVE_INFINITY;
               double var56 = Double.NEGATIVE_INFINITY;
               double var33 = Double.POSITIVE_INFINITY;
               double var35 = Double.NEGATIVE_INFINITY;

               for (bagrdiehfoleyifnkvk.bsxubcxqdnuuobulofm var38 : var27) {
                  double var39 = bkctflqpmnptkckehdv(var20, var38);
                  double var41 = bkctflqpmnptkckehdv(var22, var38);
                  var29 = Math.min(var29, Math.max(-0.4, Math.min(0.4, var39)));
                  var56 = Math.max(var56, Math.max(-0.4, Math.min(0.4, var41)));
                  var39 *= 0.96;
                  var41 *= 0.96;
                  var33 = Math.min(var33, Math.min(benumylyzzmtucdkghr(var39, var38), benumylyzzmtucdkghr(var41, var38)));
                  var35 = Math.max(var35, Math.max(benumylyzzmtucdkghr(var39, var38), benumylyzzmtucdkghr(var41, var38)));

                  for (double var46 : new double[]{-0.01, 0.01}) {
                     for (double var51 : new double[]{Math.nextDown(var46), var46, Math.nextUp(var46)}) {
                        if (var51 >= var39 && var51 <= var41) {
                           var33 = Math.min(var33, benumylyzzmtucdkghr(var51, var38));
                           var35 = Math.max(var35, benumylyzzmtucdkghr(var51, var38));
                        }
                     }
                  }
               }

               var6 = bkctflqpmnptkckehdv(var6, var26);
               var10 += Math.max(-0.4, Math.min(0.4, var6));
               var16 += var29;
               var18 += var56;
               var8.add(var1.scale(var10));
               double var57 = Math.max(var10 - var16, var18 - var10);
               var9.add(Math.max((Double)var9.getLast(), Math.max(0.0, var57 - 0.02 - 0.02 * (var25 + 1))));
               var6 = benumylyzzmtucdkghr(var6 * 0.96, var26);
               var20 = var33;
               var22 = var35;
               if (var12 == 0.0) {
                  var12 = Math.signum(var6);
               } else if (var6 * var12 < 0.0) {
                  break;
               }
            }

            if (var8.size() < 2) {
               return null;
            } else {
               double var54 = Math.min(var0.maxFlightTicks(), var8.size() - 1 - var0.offsetTicks());
               return var54 <= 0.0
                  ? null
                  : new bagrdiehfoleyifnkvk.benumylyzzmtucdkghr(
                     var0.sample(), var0.leadTicks(), var0.ageTicks(), var54, new bagrdiehfoleyifnkvk.bvvjsfohvxmiundfxqx(var8, var9, var3, -1.0)
                  );
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static double bkctflqpmnptkckehdv(double var0, bagrdiehfoleyifnkvk.bsxubcxqdnuuobulofm var2) {
      var0 = Math.max(-2.0, Math.min(2.0, var0));
      return var2.braking() ? (Math.abs(var0) < 0.03 ? 0.0 : var0 * 0.5) : var0;
   }

   private static double benumylyzzmtucdkghr(double var0, bagrdiehfoleyifnkvk.bsxubcxqdnuuobulofm var2) {
      if (!var2.powered()) {
         return var0;
      } else if (Math.abs(var0) > 0.01) {
         return var0 + Math.copySign(0.06, var0);
      } else {
         return var2.kick() != 0 ? var2.kick() * 0.02 : var0;
      }
   }

   public static bagrdiehfoleyifnkvk.benumylyzzmtucdkghr benumylyzzmtucdkghr(bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var0, double var1) {
      if (bkctflqpmnptkckehdv(var0)
         && var0.railPath() != null
         && var0.offsetTicks() == 0.0
         && Double.isFinite(var1)
         && !(var1 < 0.0)
         && var1 == Math.rint(var1)
         && !(var1 > 8.0)) {
         int var3 = (int)Math.floor(var0.maxFlightTicks() - 1.0);
         if (var3 <= var1) {
            return null;
         } else {
            ArrayList var4 = new ArrayList();
            ArrayList var5 = new ArrayList();

            for (int var6 = 0; var6 <= var3; var6++) {
               bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var7 = bgwhwihbukxgcmfkmlw(var0, var6 + 1);
               bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var8 = bgwhwihbukxgcmfkmlw(var0, Math.max(0.0, var6 - var1));
               var4.add(var7.add(var8).scale(0.5));
               var5.add(
                  var7.subtract(var8).length() * 0.5 + Math.max(brtrqdjaojhkiehriqq(var0, var6 + 1), brtrqdjaojhkiehriqq(var0, Math.max(0.0, var6 - var1)))
               );
            }

            return new bagrdiehfoleyifnkvk.benumylyzzmtucdkghr(
               var0.sample(), 0.0, 0.0, var3, new bagrdiehfoleyifnkvk.bvvjsfohvxmiundfxqx(var4, var5, 0.0, var1)
            );
         }
      } else {
         return null;
      }
   }

   public static bagrdiehfoleyifnkvk.benumylyzzmtucdkghr bkctflqpmnptkckehdv(bagrdiehfoleyifnkvk.bgwhwihbukxgcmfkmlw var0, long var1, double var3, double var5) {
      if (bkctflqpmnptkckehdv(var0) && var1 >= 0L && var1 >= var0.localTick()) {
         long var7;
         try {
            var7 = Math.subtractExact(var1, var0.localTick());
         } catch (ArithmeticException var10) {
            return null;
         }

         bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var9 = new bagrdiehfoleyifnkvk.benumylyzzmtucdkghr(var0, var3, var7, var5);
         return bkctflqpmnptkckehdv(var9) ? var9 : null;
      } else {
         return null;
      }
   }

   public static bxxahpbipmllcftmlok.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var0, double var1) {
      if (!bqvfnbleutdmpguxhqn(var0, var1)) {
         return null;
      } else {
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var3 = bgwhwihbukxgcmfkmlw(var0, var0.offsetTicks() + var1);
         bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var4 = var0.sample().box();
         bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var5 = new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(var4.min().add(var3), var4.max().add(var3));
         return bkctflqpmnptkckehdv(var5) ? var5 : null;
      }
   }

   public static double bvvjsfohvxmiundfxqx(bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var0, double var1) {
      return bqvfnbleutdmpguxhqn(var0, var1) ? 0.02 + 0.02 * (var0.offsetTicks() + var1) + brtrqdjaojhkiehriqq(var0, var0.offsetTicks() + var1) : Double.NaN;
   }

   public static boolean bsxubcxqdnuuobulofm(bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var0, double var1) {
      if (!bqvfnbleutdmpguxhqn(var0, var1)) {
         return false;
      } else if (var0.railPath() != null) {
         return true;
      } else {
         double var3 = var0.sample().velocity().length();
         if (Double.isFinite(var3) && !(var3 > 0.4)) {
            double var5 = var0.offsetTicks() + var1;
            int var7 = (int)Math.floor(var5);
            double var8 = Math.pow(0.96, var7);
            double var10 = (1.0 - var8) / 0.040000000000000036 + (var5 - var7) * var8;
            double var12 = var3 * Math.max(0.0, var5 - var10);
            return Double.isFinite(var12) && var12 <= bvvjsfohvxmiundfxqx(var0, var1) + 1.0E-10;
         } else {
            return false;
         }
      }
   }

   public static double bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var2,
      bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn var3,
      bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv var4,
      double var5
   ) {
      return benumylyzzmtucdkghr(var0)
            && benumylyzzmtucdkghr(var1)
            && bkctflqpmnptkckehdv(var2)
            && bkctflqpmnptkckehdv(var3)
            && var4 != null
            && Double.isFinite(var5)
            && !(var5 <= 0.0)
            && !(var5 > 120.0)
         ? bkctflqpmnptkckehdv(
            var0,
            var1,
            var2,
            var0x -> bhpyehycdtnhqqfgoxq,
            0.0,
            var5,
            var2x -> var4 == bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv.NOMINAL
               ? 0.0
               : (var4 == bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv.POSSIBLE ? 1 : -1)
                  * (var3.baseRadius() + var3.velocityRadius() * bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(bhpyehycdtnhqqfgoxq, bjztnkvlofuahhmwiyo, var2x).x())
         )
         : Double.POSITIVE_INFINITY;
   }

   public static double bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var2,
      bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn var3,
      bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv var4
   ) {
      if (benumylyzzmtucdkghr(var0) && benumylyzzmtucdkghr(var1) && bkctflqpmnptkckehdv(var2) && bkctflqpmnptkckehdv(var3) && var4 != null) {
         DoubleUnaryOperator var5 = var3x -> {
            if (var4 == bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv.NOMINAL) {
               return 0.0;
            } else {
               double var5x = bvvjsfohvxmiundfxqx(var2, var3x) + var3.radiusAt(var3x);
               return var4 == bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv.POSSIBLE ? var5x : -var5x;
            }
         };
         return bkctflqpmnptkckehdv(
            var0, var1, var2.sample().box(), var1x -> bgwhwihbukxgcmfkmlw(var2, var2.offsetTicks() + var1x), var2.offsetTicks(), var2.maxFlightTicks(), var5
         );
      } else {
         return Double.POSITIVE_INFINITY;
      }
   }

   public static boolean bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var2,
      bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn var3,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var4,
      double var5
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, 0.0);
   }

   public static boolean bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var2,
      bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn var3,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var4,
      double var5,
      double var7
   ) {
      if (benumylyzzmtucdkghr(var0)
         && benumylyzzmtucdkghr(var1)
         && bkctflqpmnptkckehdv(var3)
         && bkctflqpmnptkckehdv(var4)
         && Double.isFinite(var7)
         && !(var7 < 0.0)
         && !(var7 > 0.5)
         && bqvfnbleutdmpguxhqn(var2, var5)
         && !(var5 <= 0.0)
         && bkctflqpmnptkckehdv(var0, var1, var2, var3, var5)) {
         double var9 = bkctflqpmnptkckehdv(var0, var1, var2, var3, bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv.POSSIBLE);
         if (Double.isFinite(var9) && !(var9 <= 1.0E-8)) {
            bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var11 = new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(
               var4.min().subtract(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.2499, 0.4999, 0.2499)),
               var4.max().add(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.2499, -1.0E-4, 0.2499))
            );
            if (!bkctflqpmnptkckehdv(var11)) {
               return false;
            } else {
               double var12 = bkctflqpmnptkckehdv(var0, var1, var11, var0x -> bhpyehycdtnhqqfgoxq, 0.0, var9, var3x -> -var3.radiusAt(var3x) - var7);
               return Double.isFinite(var12) && var12 + 1.0E-8 < var9;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static double benumylyzzmtucdkghr(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var2,
      bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn var3,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var4,
      double var5
   ) {
      if (!bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5)) {
         return -1.0;
      } else if (bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, 0.25)) {
         return 0.25;
      } else {
         double var7 = 0.0;
         double var9 = 0.25;

         for (int var11 = 0; var11 < 8; var11++) {
            double var12 = (var7 + var9) * 0.5;
            if (bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var12)) {
               var7 = var12;
            } else {
               var9 = var12;
            }
         }

         return var7;
      }
   }

   public static boolean benumylyzzmtucdkghr(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var2,
      bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn var3,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var4,
      double var5,
      double var7
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var7) && bvvjsfohvxmiundfxqx(var0, var1, var2, var3, var4, var5) >= var7;
   }

   public static double bfxqezogxjgsojjjzvw(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var2,
      bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn var3,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var4,
      double var5
   ) {
      double var7 = benumylyzzmtucdkghr(var0, var1, var2, var3, var4, var5);
      if (var7 < 0.0) {
         return -1.0;
      } else {
         double var9 = bvvjsfohvxmiundfxqx(var0, var1, var2, var3, var4, var5);
         return Double.isFinite(var9) && var9 >= 0.0 ? Math.min(var7, var9) : -1.0;
      }
   }

   private static double bvvjsfohvxmiundfxqx(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var2,
      bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn var3,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var4,
      double var5
   ) {
      double var7 = bsxubcxqdnuuobulofm(var0, var1, var2, var3, var4, var5);
      if (!(var7 >= 0.25) && var3.velocityRadius() != 0.0) {
         double var9 = var3.velocityRadius() * 0.5;
         bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn var11 = new bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn(var3.baseRadius(), var9);
         double var12 = Double.POSITIVE_INFINITY;

         for (int var14 = 0; var14 < 8; var14++) {
            bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var15 = var1.add(
               new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw((var14 & 1) == 0 ? -var9 : var9, (var14 & 2) == 0 ? -var9 : var9, (var14 & 4) == 0 ? -var9 : var9)
            );
            var12 = Math.min(var12, bsxubcxqdnuuobulofm(var0, var15, var2, var11, var4, var5));
            if (var12 < 0.0) {
               return var7;
            }
         }

         return Math.max(var7, var12);
      } else {
         return var7;
      }
   }

   private static double bsxubcxqdnuuobulofm(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var2,
      bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn var3,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var4,
      double var5
   ) {
      double var7 = bkctflqpmnptkckehdv(var0, var1, var2, var3, bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv.POSSIBLE);
      double var9 = Math.min(var5, bkctflqpmnptkckehdv(var0, var1, var2, var3, bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv.GUARANTEED));
      if (Double.isFinite(var7) && Double.isFinite(var9) && !(var7 <= 1.0E-8) && !(var7 > var9)) {
         bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var11 = new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(
            var4.min().subtract(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.2499, 0.4999, 0.2499)),
            var4.max().add(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.2499, -1.0E-4, 0.2499))
         );
         double var12 = Double.POSITIVE_INFINITY;
         double var14 = var7;

         while (true) {
            bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var16 = bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(var0, var1, var14);
            double var17 = var3.radiusAt(var14);
            if (!benumylyzzmtucdkghr(var16) || !Double.isFinite(var17)) {
               return -1.0;
            }

            var12 = Math.min(
               var12,
               Math.min(
                  Math.min(var16.x() - var17 - var11.min().x(), var11.max().x() - var16.x() - var17),
                  Math.min(
                     Math.min(var16.y() - var17 - var11.min().y(), var11.max().y() - var16.y() - var17),
                     Math.min(var16.z() - var17 - var11.min().z(), var11.max().z() - var16.z() - var17)
                  )
               )
            );
            if (var14 >= var9) {
               return var12;
            }

            var14 = Math.min(var9, Math.floor(var14) + 1.0);
         }
      } else {
         return -1.0;
      }
   }

   private static boolean bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var2,
      bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn var3,
      double var4
   ) {
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var6 = bfxqezogxjgsojjjzvw(var2, var4);
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var7 = bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(var0, var1, var4);
      double var8 = bvvjsfohvxmiundfxqx(var2, var4) + var3.radiusAt(var4);
      return var6 != null
         && benumylyzzmtucdkghr(var7)
         && Double.isFinite(var8)
         && var7.x() >= var6.min().x() + var8 - 1.0E-8
         && var7.x() <= var6.max().x() - var8 + 1.0E-8
         && var7.y() >= var6.min().y() + var8 - 1.0E-8
         && var7.y() <= var6.max().y() - var8 + 1.0E-8
         && var7.z() >= var6.min().z() + var8 - 1.0E-8
         && var7.z() <= var6.max().z() - var8 + 1.0E-8;
   }

   private static bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw bgwhwihbukxgcmfkmlw(bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var0, double var1) {
      if (var0.railPath() == null) {
         return var0.sample().velocity().scale(var1);
      } else {
         int var3 = Math.min((int)Math.floor(var1), var0.railPath().positions().size() - 2);
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var4 = (bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw)var0.railPath().positions().get(var3);
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var5 = (bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw)var0.railPath().positions().get(var3 + 1);
         return var4.add(var5.subtract(var4).scale(var1 - var3));
      }
   }

   private static double brtrqdjaojhkiehriqq(bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var0, double var1) {
      if (var0.railPath() == null) {
         return 0.0;
      } else {
         int var3 = Math.min((int)Math.floor(var1), var0.railPath().errors().size() - 2);
         double var4 = (Double)var0.railPath().errors().get(var3);
         double var6 = (Double)var0.railPath().errors().get(var3 + 1);
         return var4 + (var6 - var4) * (var1 - var3);
      }
   }

   private static double bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var2,
      Function<Double, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw> var3,
      double var4,
      double var6,
      DoubleUnaryOperator var8
   ) {
      double var9 = 0.0;

      while (var9 < var6) {
         double var11 = Math.floor(var4 + var9 + 1.0E-8) + 1.0 - var4;
         double var13 = Math.min(Math.min(Math.floor(var9 + 1.0E-8) + 1.0, var11), var6);
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var15 = bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(var0, var1, var9)
            .subtract((bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw)var3.apply(var9));
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var16 = bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(var0, var1, var13)
            .subtract((bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw)var3.apply(var13));
         double var17 = var8.applyAsDouble(var9);
         double var19 = var8.applyAsDouble(var13);
         if (!benumylyzzmtucdkghr(var15) || !benumylyzzmtucdkghr(var16) || !Double.isFinite(var17) || !Double.isFinite(var19)) {
            return Double.POSITIVE_INFINITY;
         }

         double[] var21 = new double[]{0.0, 1.0};
         if (bkctflqpmnptkckehdv(var15.x(), var16.x(), var2.min().x(), var2.max().x(), var17, var19, var21)
            && bkctflqpmnptkckehdv(var15.y(), var16.y(), var2.min().y(), var2.max().y(), var17, var19, var21)
            && bkctflqpmnptkckehdv(var15.z(), var16.z(), var2.min().z(), var2.max().z(), var17, var19, var21)) {
            return var9 + (var13 - var9) * var21[0];
         }

         var9 = var13;
      }

      return Double.POSITIVE_INFINITY;
   }

   private static boolean bkctflqpmnptkckehdv(double var0, double var2, double var4, double var6, double var8, double var10, double[] var12) {
      return bkctflqpmnptkckehdv(var0 - var4 + var8, var2 - var4 + var10, var12) && bkctflqpmnptkckehdv(var6 + var8 - var0, var6 + var10 - var2, var12);
   }

   private static boolean bkctflqpmnptkckehdv(double var0, double var2, double[] var4) {
      if (!Double.isFinite(var0) || !Double.isFinite(var2)) {
         return false;
      } else if (var0 >= 0.0 && var2 >= 0.0) {
         return true;
      } else if (var0 < 0.0 && var2 < 0.0) {
         return false;
      } else {
         double var5 = var0 / (var0 - var2);
         if (var0 < 0.0) {
            var4[0] = Math.max(var4[0], var5);
         } else {
            var4[1] = Math.min(var4[1], var5);
         }

         return var4[0] <= var4[1];
      }
   }

   private static boolean bqvfnbleutdmpguxhqn(bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var0, double var1) {
      return bkctflqpmnptkckehdv(var0) && Double.isFinite(var1) && var1 >= 0.0 && var1 <= var0.maxFlightTicks();
   }

   private static boolean bkctflqpmnptkckehdv(bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var0) {
      return var0 != null
         && bkctflqpmnptkckehdv(var0.sample())
         && Double.isFinite(var0.leadTicks())
         && var0.leadTicks() >= 0.0
         && Double.isFinite(var0.ageTicks())
         && var0.ageTicks() >= 0.0
         && var0.ageTicks() <= 2.0
         && Double.isFinite(var0.maxFlightTicks())
         && var0.maxFlightTicks() > 0.0
         && var0.maxFlightTicks() <= 6.0
         && var0.offsetTicks() + var0.maxFlightTicks() <= 8.0
         && (
            var0.railPath() == null
               || var0.railPath().positions().size() >= 2
                  && var0.railPath().positions().size() == var0.railPath().errors().size()
                  && var0.offsetTicks() + var0.maxFlightTicks() <= var0.railPath().positions().size() - 1
         );
   }

   private static boolean bkctflqpmnptkckehdv(bagrdiehfoleyifnkvk.bgwhwihbukxgcmfkmlw var0) {
      return var0 != null
         && var0.localTick() >= 0L
         && bkctflqpmnptkckehdv(var0.box())
         && benumylyzzmtucdkghr(var0.velocity())
         && var0.velocity().length() <= 0.65;
   }

   private static boolean bkctflqpmnptkckehdv(bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn var0) {
      return var0 != null
         && Double.isFinite(var0.baseRadius())
         && var0.baseRadius() >= 0.0
         && Double.isFinite(var0.velocityRadius())
         && var0.velocityRadius() >= 0.0;
   }

   private static boolean bkctflqpmnptkckehdv(bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var0) {
      return var0 != null
         && benumylyzzmtucdkghr(var0.min())
         && benumylyzzmtucdkghr(var0.max())
         && var0.min().x() < var0.max().x()
         && var0.min().y() < var0.max().y()
         && var0.min().z() < var0.max().z();
   }

   private static boolean benumylyzzmtucdkghr(bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0) {
      return var0 != null && Double.isFinite(var0.x()) && Double.isFinite(var0.y()) && Double.isFinite(var0.z());
   }

   public record benumylyzzmtucdkghr(
      bagrdiehfoleyifnkvk.bgwhwihbukxgcmfkmlw sample,
      double leadTicks,
      double ageTicks,
      double maxFlightTicks,
      bagrdiehfoleyifnkvk.bvvjsfohvxmiundfxqx railPath
   ) {
      public benumylyzzmtucdkghr(bagrdiehfoleyifnkvk.bgwhwihbukxgcmfkmlw var1, double var2, double var4, double var6) {
         this(var1, var2, var4, var6, null);
      }

      public double offsetTicks() {
         return this.leadTicks + this.ageTicks;
      }
   }

   private record bfxqezogxjgsojjjzvw(double low, double high) {
      double middle() {
         return (this.low + this.high) * 0.5;
      }

      double[] ends() {
         return new double[]{this.low, this.high};
      }

      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw add(double var1) {
         return new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(this.low + var1, this.high + var1);
      }

      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw add(bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var1) {
         return new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(this.low + var1.low, this.high + var1.high);
      }

      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw scale(double var1) {
         return var1 < 0.0
            ? new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(this.high * var1, this.low * var1)
            : new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(this.low * var1, this.high * var1);
      }

      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw union(bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw var1) {
         return new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(Math.min(this.low, var1.low), Math.max(this.high, var1.high));
      }

      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw clip(double var1, double var3) {
         return new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(Math.max(var1, this.low), Math.min(var3, this.high));
      }

      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw clamp(double var1, double var3) {
         return new bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(Math.max(var1, Math.min(var3, this.low)), Math.max(var1, Math.min(var3, this.high)));
      }

      double minAbs() {
         return this.low <= 0.0 && this.high >= 0.0 ? 0.0 : Math.min(Math.abs(this.low), Math.abs(this.high));
      }

      double maxAbs() {
         return Math.max(Math.abs(this.low), Math.abs(this.high));
      }
   }

   public record bgwhwihbukxgcmfkmlw(bxxahpbipmllcftmlok.bkctflqpmnptkckehdv box, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw velocity, long localTick) {
   }

   private record bhchzcpptyvoksmewkr(bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe rail, boolean onGround) {
   }

   public static enum bkctflqpmnptkckehdv {
      NOMINAL,
      POSSIBLE,
      GUARANTEED;
   }

   public record bqvfnbleutdmpguxhqn(double baseRadius, double velocityRadius) {
      public static final bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn NONE = new bagrdiehfoleyifnkvk.bqvfnbleutdmpguxhqn(0.0, 0.0);

      public double radiusAt(double var1) {
         return bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv(this) && Double.isFinite(var1) && !(var1 < 0.0) && !(var1 > 8.0)
            ? this.baseRadius
               + this.velocityRadius
                  * bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(bagrdiehfoleyifnkvk.bhpyehycdtnhqqfgoxq, bagrdiehfoleyifnkvk.bjztnkvlofuahhmwiyo, var1).x()
            : Double.NaN;
      }
   }

   public static final class brtrqdjaojhkiehriqq {
      private bagrdiehfoleyifnkvk.bgwhwihbukxgcmfkmlw bwxwabqrbsouzaagree;

      public bagrdiehfoleyifnkvk.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(
         long var1, bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var3, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var4
      ) {
         bagrdiehfoleyifnkvk.bgwhwihbukxgcmfkmlw var5 = new bagrdiehfoleyifnkvk.bgwhwihbukxgcmfkmlw(var3, var4, var1);
         if (bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv(var5) && (this.bwxwabqrbsouzaagree == null || var1 >= this.bwxwabqrbsouzaagree.localTick())) {
            this.bwxwabqrbsouzaagree = var5;
            return this.bwxwabqrbsouzaagree;
         } else {
            this.bwxwabqrbsouzaagree = null;
            return null;
         }
      }

      public bagrdiehfoleyifnkvk.bgwhwihbukxgcmfkmlw brezkovgatbmtfoeabb() {
         return this.bwxwabqrbsouzaagree;
      }

      public void bobwzwehhhdsnmvhjhg() {
         this.bwxwabqrbsouzaagree = null;
      }
   }

   private record bssjifcbliuubueddkh(
      bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe rail,
      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw x,
      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw z,
      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw vx,
      bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw vz,
      boolean onGround
   ) {
      bagrdiehfoleyifnkvk.bssjifcbliuubueddkh union(bagrdiehfoleyifnkvk.bssjifcbliuubueddkh var1) {
         return new bagrdiehfoleyifnkvk.bssjifcbliuubueddkh(
            this.rail, this.x.union(var1.x), this.z.union(var1.z), this.vx.union(var1.vx), this.vz.union(var1.vz), this.onGround
         );
      }
   }

   public record bsxubcxqdnuuobulofm(boolean braking, boolean powered, int kick) {
   }

   public record btktsyzjpevueiiqpxe(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw cell,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw first,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw second,
      boolean braking,
      boolean powered,
      int kick,
      boolean ground
   ) {
      public btktsyzjpevueiiqpxe(
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1,
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var2,
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var3,
         boolean var4,
         boolean var5,
         int var6
      ) {
         this(var1, var2, var3, var4, var5, var6, false);
      }

      public boolean ascending() {
         return !this.ground && this.first.y() != this.second.y();
      }
   }

   public record bvgzgwrclrwtmyyzdmz(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw feet,
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw velocity,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv movement,
      boolean onGround
   ) {
      public bvgzgwrclrwtmyyzdmz(
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var2, bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var3
      ) {
         this(var1, var2, var3, false);
      }
   }

   public record bvvjsfohvxmiundfxqx(
      List<bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw> positions,
      List<Double> errors,
      double initialVelocityUncertainty,
      double spawnDelay,
      List<bxxahpbipmllcftmlok.bkctflqpmnptkckehdv> movementBounds,
      boolean grounded
   ) {
      public bvvjsfohvxmiundfxqx(List<bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw> var1, List<Double> var2, double var3, double var5) {
         this(var1, var2, var3, var5, List.of(), false);
      }

      public bvvjsfohvxmiundfxqx(
         List<bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw> var1, List<Double> var2, double var3, double var5, List<bxxahpbipmllcftmlok.bkctflqpmnptkckehdv> var7
      ) {
         this(var1, var2, var3, var5, var7, false);
      }

      public bvvjsfohvxmiundfxqx(
         List<bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw> positions,
         List<Double> errors,
         double initialVelocityUncertainty,
         double spawnDelay,
         List<bxxahpbipmllcftmlok.bkctflqpmnptkckehdv> movementBounds,
         boolean grounded
      ) {
         positions = List.copyOf(positions);
         errors = List.copyOf(errors);
         movementBounds = List.copyOf(movementBounds);
         if (positions.size() >= 2
            && !(positions.size() > 9.0)
            && positions.size() == errors.size()
            && Double.isFinite(initialVelocityUncertainty)
            && !(initialVelocityUncertainty < 0.0)
            && !(initialVelocityUncertainty > 0.02)
            && Double.isFinite(spawnDelay)
            && !(spawnDelay < -1.0)
            && spawnDelay == Math.rint(spawnDelay)) {
            for (int var9 = 0; var9 < positions.size(); var9++) {
               if (!bagrdiehfoleyifnkvk.benumylyzzmtucdkghr((bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw)positions.get(var9))
                  || !Double.isFinite((Double)errors.get(var9))
                  || (Double)errors.get(var9) < 0.0) {
                  throw new IllegalArgumentException("Nonfinite native rail path");
               }
            }

            this.positions = positions;
            this.errors = errors;
            this.initialVelocityUncertainty = initialVelocityUncertainty;
            this.spawnDelay = spawnDelay;
            this.movementBounds = movementBounds;
            this.grounded = grounded;
         } else {
            throw new IllegalArgumentException("Invalid native rail path");
         }
      }
   }
}
