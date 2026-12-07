package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1684;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3486;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bmhjqmrllvgcwemakxc {
   private final Map<class_1684, bmhjqmrllvgcwemakxc.benumylyzzmtucdkghr> bmqqeztayxyqcyquvie = new IdentityHashMap();
   private class_638 bsgjhcgcrotdlheiueq;
   private class_746 blqtrapbcyoladyjihj;

   public bmhjqmrllvgcwemakxc.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_1657 var1, final class_638 var2, class_746 var3) {
      if (var2 != this.bsgjhcgcrotdlheiueq || var3 != this.blqtrapbcyoladyjihj) {
         this.bmqqeztayxyqcyquvie.clear();
         this.bsgjhcgcrotdlheiueq = var2;
         this.blqtrapbcyoladyjihj = var3;
      }

      if (var1 != null
         && var2 != null
         && var3 != null
         && !var1.method_6128()
         && !var1.method_5765()
         && !var1.method_5799()
         && !var1.method_5771()
         && !var1.method_31549().field_7479
         && !var1.method_6059(class_1294.field_5902)
         && !var1.method_6059(class_1294.field_5906)) {
         this.bmqqeztayxyqcyquvie.keySet().removeIf(var1x -> var1x.method_31481() || var2.method_8469(var1x.method_5628()) != var1x);
         final class_1684 var4 = null;
         final ArrayList var5 = new ArrayList();

         for (class_1297 var7 : var2.method_18112()) {
            if (var7 instanceof class_1684 var8 && !var8.method_31481() && var8.method_24921() == var1 && (var4 == null || var8.field_6012 < var4.field_6012)) {
               var4 = var8;
            }

            if (!var7.method_31481() && var7.method_49108()) {
               if (var5.size() >= 256) {
                  return null;
               }

               var5.add(var7);
            }
         }

         if (var4 != null && !(var4.method_5858(var3) > 4096.0)) {
            bmhjqmrllvgcwemakxc.benumylyzzmtucdkghr var27 = (bmhjqmrllvgcwemakxc.benumylyzzmtucdkghr)this.bmqqeztayxyqcyquvie.get(var4);
            final int var28 = var3.field_6012;
            if (var27 != null && var27.tick == var28) {
               return var27.forecast;
            } else {
               bygchxdgjprclvmnxil.bkctflqpmnptkckehdv var9 = bygchxdgjprclvmnxil.bkctflqpmnptkckehdv(
                  befdkyxdvwlsgqbwruu(var4.method_73189()),
                  befdkyxdvwlsgqbwruu(var4.method_18798()),
                  var4.field_6012,
                  40,
                  new bygchxdgjprclvmnxil.benumylyzzmtucdkghr() {
                     @Override
                     public boolean benumylyzzmtucdkghr(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1) {
                        class_2338 var2x = class_2338.method_49637(var1.x(), var1.y(), var1.z());
                        return var2.method_22340(var2x) && var2.method_8316(var2x).method_15767(class_3486.field_15517);
                     }

                     @Override
                     public double bkctflqpmnptkckehdv(
                        btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var2x, int var3x, int var4x
                     ) {
                        class_243 var5x = bmhjqmrllvgcwemakxc.bkctflqpmnptkckehdv(var1);
                        class_243 var6 = bmhjqmrllvgcwemakxc.bkctflqpmnptkckehdv(var2x);
                        if (bmhjqmrllvgcwemakxc.bkctflqpmnptkckehdv(var2, var5x, var6)
                           && var2.method_8621().method_61115(var5x)
                           && var2.method_8621().method_61115(var6)) {
                           class_3965 var7 = var2.method_17742(new class_3959(var5x, var6, class_3960.field_17558, class_242.field_1348, var4));
                           double var8 = var5x.method_1022(var6);
                           double var10 = var7.method_17783() == class_240.field_1333
                              ? -1.0
                              : (var8 < 1.0E-8 ? 0.0 : Math.clamp(var7.method_17784().method_1022(var5x) / var8, 0.0, 1.0));

                           for (class_1297 var13 : var5) {
                              if (var13 != var4) {
                                 bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var14 = var13 instanceof class_1657 var15
                                    ? bqvfnbleutdmpguxhqn.bqvdvpmbaqjnapcphxm(var15)
                                    : null;
                                 class_238 var18 = var14 != null && var14.usable()
                                    ? var14.buyqnnfipfccvsmjvwp(var3x + var28 - var14.observedTick())
                                    : var13.method_5829().method_997(var13.method_60478().method_1021(var3x));
                                 if (var18 == null) {
                                    return -2.0;
                                 }

                                 double var16 = btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv(
                                    var1, var2x, bmhjqmrllvgcwemakxc.bvvjsfohvxmiundfxqx(var18).inflate(btpkmxecjrciiqegmmu.bqrxejadqphhzhnpirb(var4x))
                                 );
                                 if (var16 >= 0.0 && (var10 < 0.0 || var16 < var10)) {
                                    var10 = var16;
                                 }
                              }
                           }

                           return var10;
                        } else {
                           return -2.0;
                        }
                     }
                  }
               );
               if (var9 == null) {
                  this.bmqqeztayxyqcyquvie.remove(var4);
                  return null;
               } else {
                  class_243 var10 = bkctflqpmnptkckehdv(var9.teleportPosition());
                  if (var10.method_1025(var1.method_73189()) < 16.0) {
                     return null;
                  } else {
                     class_238 var11 = var1.method_5829().method_997(var10.method_1020(var1.method_73189()));
                     if (bkctflqpmnptkckehdv(
                           var2,
                           new class_243(var11.field_1323, var11.field_1322, var11.field_1321),
                           new class_243(var11.field_1320, var11.field_1325, var11.field_1324)
                        )
                        && var2.method_8621().method_11966(var11)
                        && var2.method_8587(var1, var11.method_1011(0.001))
                        && var2.method_8316(class_2338.method_49638(var10)).method_15769()) {
                        class_243 var12 = var27 == null ? class_243.field_1353 : var10.method_1020(var27.destination);
                        int var13 = var27 != null && var28 > var27.tick && var28 - var27.tick <= 2 && var12.method_1033() <= 0.25
                           ? Math.min(8, var27.stable + 1)
                           : 1;
                        final class_243 var14 = var27 == null
                           ? class_243.field_1353
                           : new class_243(
                              Math.max(Math.abs(var12.field_1352), Math.abs(var27.error.field_1352)),
                              Math.max(Math.abs(var12.field_1351), Math.abs(var27.error.field_1351)),
                              Math.max(Math.abs(var12.field_1350), Math.abs(var27.error.field_1350))
                           );
                        double var15 = Math.max(0.0, Math.min(0.85, 0.35 + var13 * 0.06 - var14.method_1033() * 0.14));
                        class_243 var17 = var1.method_60478();
                        bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr var18 = bqvfnbleutdmpguxhqn.bvdpwmeksstpuskuqac(var1);
                        if (var18 != null && (var18.estimate().usable() || var18.groundUsable())) {
                           brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var19 = var18.estimate().velocity();
                           var17 = new class_243(var19.x(), var19.y(), var19.z());
                        }

                        brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var29 = new brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw(
                           bucoluonrhhcgfjnzzy(var10),
                           bucoluonrhhcgfjnzzy(var17),
                           btktsyzjpevueiiqpxe(var11),
                           false,
                           var28,
                           var13,
                           var14.method_1033(),
                           var15,
                           var13 >= 3
                        );
                        final brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx var20 = brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(
                           var29, var1.method_56989(), 0.91F, 60, (var2x, var3x) -> {
                              class_238 var4x = new class_238(var2x.minX(), var2x.minY(), var2x.minZ(), var2x.maxX(), var2x.maxY(), var2x.maxZ());
                              class_243 var5x = new class_243(var3x.x(), var3x.y(), var3x.z());
                              if (!bkctflqpmnptkckehdv(var2, var4x.method_1005(), var4x.method_1005().method_1019(var5x))) {
                                 return null;
                              } else {
                                 try {
                                    class_243 var6 = class_1297.method_20736(var1, var5x, var4x, var2, List.of());
                                    return bucoluonrhhcgfjnzzy(var6);
                                 } catch (RuntimeException var7x) {
                                    return null;
                                 }
                              }
                           }
                        );
                        final bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var21 = bqvfnbleutdmpguxhqn.bmxhdmsyyewusypwexs(var1);
                        final class_238 var22 = var1.method_5829();
                        final int var23 = var9.ticks();
                        btpkmxecjrciiqegmmu.bvvjsfohvxmiundfxqx var25 = new btpkmxecjrciiqegmmu.bvvjsfohvxmiundfxqx() {
                           @Override
                           public boolean btqrcmqinkfxbqptkfu(double var1) {
                              return var1 >= var23 + 1;
                           }

                           @Override
                           public btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bdyoawrbljahdmcyqqi(double var1) {
                              if (!(var1 < var23)) {
                                 brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var4x = var20.boundsAt(var1 - var23);
                                 return var4x == null
                                    ? null
                                    : new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(
                                       var4x.minX(), var4x.minY(), var4x.minZ(), var4x.maxX(), var4x.maxY(), var4x.maxZ()
                                    );
                              } else {
                                 class_238 var3x = var21 != null && var21.usable() ? var21.buyqnnfipfccvsmjvwp(var1 + var28 - var21.observedTick()) : var22;
                                 return var3x == null ? null : bmhjqmrllvgcwemakxc.bvvjsfohvxmiundfxqx(var3x);
                              }
                           }

                           @Override
                           public btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bzkstwxwvmfnbzwwxya(double var1) {
                              double var3x = 0.04 + Math.max(0.0, var1 - var23) * 0.01;
                              return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(var3x + var14.field_1352, var3x + var14.field_1351, var3x + var14.field_1350);
                           }
                        };
                        bmhjqmrllvgcwemakxc.bkctflqpmnptkckehdv var26 = var13 >= 3 && var20.supported()
                           ? new bmhjqmrllvgcwemakxc.bkctflqpmnptkckehdv(var4.method_5628(), var28, var23, var15, var14.method_1033(), var25)
                           : null;
                        if (this.bmqqeztayxyqcyquvie.size() < 32 || this.bmqqeztayxyqcyquvie.containsKey(var4)) {
                           this.bmqqeztayxyqcyquvie.put(var4, new bmhjqmrllvgcwemakxc.benumylyzzmtucdkghr(var10, var12, var13, var28, var26));
                        }

                        return var26;
                     } else {
                        return null;
                     }
                  }
               }
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean bkctflqpmnptkckehdv(class_638 var0, class_243 var1, class_243 var2) {
      int var3 = Math.max(1, (int)Math.ceil(var1.method_1022(var2) * 2.0));
      if (var3 > 32) {
         return false;
      } else {
         for (int var4 = 0; var4 <= var3; var4++) {
            if (!var0.method_22340(class_2338.method_49638(var1.method_35590(var2, (double)var4 / var3)))) {
               return false;
            }
         }

         return true;
      }
   }

   private static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz befdkyxdvwlsgqbwruu(class_243 var0) {
      return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private static class_243 bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0) {
      return new class_243(var0.x(), var0.y(), var0.z());
   }

   private static btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bvvjsfohvxmiundfxqx(class_238 var0) {
      return new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(var0.field_1323, var0.field_1322, var0.field_1321, var0.field_1320, var0.field_1325, var0.field_1324);
   }

   private static brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq bucoluonrhhcgfjnzzy(class_243 var0) {
      return new brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private static brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv btktsyzjpevueiiqpxe(class_238 var0) {
      return new brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var0.field_1323, var0.field_1322, var0.field_1321, var0.field_1320, var0.field_1325, var0.field_1324);
   }

   private record benumylyzzmtucdkghr(class_243 destination, class_243 error, int stable, int tick, bmhjqmrllvgcwemakxc.bkctflqpmnptkckehdv forecast) {
   }

   public record bkctflqpmnptkckehdv(
      int pearlId, int observedTick, int arrivalTicks, double confidence, double error, btpkmxecjrciiqegmmu.bvvjsfohvxmiundfxqx future
   ) {
   }
}
