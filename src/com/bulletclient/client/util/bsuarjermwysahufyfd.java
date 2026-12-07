package com.bulletclient.client.util;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_11603;
import net.minecraft.class_11642;
import net.minecraft.class_11719;
import net.minecraft.class_11759;
import net.minecraft.class_11768;
import net.minecraft.class_11769;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_377;
import net.minecraft.class_379;
import net.minecraft.class_383;
import net.minecraft.class_395;
import net.minecraft.class_9111;
import net.minecraft.class_11759.class_11760;
import net.minecraft.class_327.class_11602;
import net.minecraft.class_390.class_9241;
import net.minecraft.class_9243.class_9244;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.freetype.FT_Face;
import org.lwjgl.util.freetype.FreeType;

public final class bsuarjermwysahufyfd {
   private static final Map<Integer, class_327> bhmkghqqzhcxftwfclr = new HashMap();
   private static final Map<Integer, class_327> brglyzqkahzgjbtfufg = new HashMap();
   private static final Map<class_327, class_395> bkgmdyfnedscfwubrnz = new IdentityHashMap();
   private static final Map<class_327, Map<Integer, float[]>> brjrqosmmttiafctdab = new IdentityHashMap();
   private static ByteBuffer bbgkhjmlwddcodoindu;
   private static boolean bkdgzsjnwqvkoboeusl;
   private static final float[][] bdbrtheuudavmchjcjx = new float[][]{{-0.45F, 0.0F}, {0.45F, 0.0F}, {0.0F, -0.45F}, {0.0F, 0.45F}};

   private bsuarjermwysahufyfd() {
   }

   public static synchronized class_327 bfxqezogxjgsojjjzvw(float var0, class_327 var1) {
      return bkctflqpmnptkckehdv(Math.round(Math.clamp(var0, 5.0F, 24.0F) * 4.0F), 4, bhmkghqqzhcxftwfclr, var1);
   }

   private static synchronized class_327 bdkvztpzvprgqmrojlt(int var0) {
      return bkctflqpmnptkckehdv(Math.clamp(var0, 4, 128) * 4, 1, brglyzqkahzgjbtfufg, null);
   }

   private static class_327 bkctflqpmnptkckehdv(int var0, int var1, Map<Integer, class_327> var2, class_327 var3) {
      class_327 var4 = (class_327)var2.get(var0);
      if (var4 != null) {
         return var4;
      } else {
         class_310 var5 = class_310.method_1551();
         if (var5 != null && var5.method_18854() && var5.method_1531() != null) {
            try {
               if (!bkdgzsjnwqvkoboeusl) {
                  bkdgzsjnwqvkoboeusl = true;
                  InputStream var6 = bsuarjermwysahufyfd.class.getResourceAsStream("/assets/bulletclient/fonts/module_rounded.ttf");

                  try {
                     if (var6 != null) {
                        byte[] var7 = var6.readAllBytes();
                        bbgkhjmlwddcodoindu = MemoryUtil.memAlloc(var7.length);
                        bbgkhjmlwddcodoindu.put(var7).flip();
                     }
                  } catch (Throwable var16) {
                     if (var6 != null) {
                        try {
                           var6.close();
                        } catch (Throwable var13) {
                           var16.addSuppressed(var13);
                        }
                     }

                     throw var16;
                  }

                  if (var6 != null) {
                     var6.close();
                  }
               }

               if (bbgkhjmlwddcodoindu == null) {
                  return var3;
               } else {
                  FT_Face var18;
                  synchronized (class_9111.field_51483) {
                     label118: {
                        MemoryStack var8 = MemoryStack.stackPush();

                        class_327 var23;
                        label124: {
                           try {
                              PointerBuffer var9 = var8.mallocPointer(1);
                              if (FreeType.FT_New_Memory_Face(class_9111.method_56143(), bbgkhjmlwddcodoindu, 0L, var9) != 0) {
                                 var23 = var3;
                                 break label124;
                              }

                              var18 = FT_Face.create(var9.get(0));
                           } catch (Throwable var14) {
                              if (var8 != null) {
                                 try {
                                    var8.close();
                                 } catch (Throwable var12) {
                                    var14.addSuppressed(var12);
                                 }
                              }

                              throw var14;
                           }

                           if (var8 != null) {
                              var8.close();
                           }
                           break label118;
                        }

                        if (var8 != null) {
                           var8.close();
                        }

                        return var23;
                     }
                  }

                  class_395 var20 = new class_395(bbgkhjmlwddcodoindu, var18, var0 / 4.0F, var1, 0.0F, 0.0F, "");
                  String var21 = var1 == 1 ? "font/menu_pixel_module_rounded_" : "font/reference_density_module_rounded_";
                  class_2960 var22 = class_2960.method_60655("bullet", var21 + var0);
                  final class_377 var10 = new class_377(new class_11642(var5.method_1531(), var22));
                  var10.method_2004(List.of(new class_9241(var20, class_9244.field_49118)), Set.of());
                  class_327 var11 = new class_327(new class_11602() {
                     public class_11603 method_72735(class_11719 var1) {
                        return var10.method_72788(false);
                     }

                     public class_11769 method_73366() {
                        return var10.method_22943();
                     }
                  });
                  bkgmdyfnedscfwubrnz.put(var11, var20);
                  var2.put(var0, var11);
                  if (var1 == 4) {
                     bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv(var11, var0 / 4.0F, var20, bsuarjermwysahufyfd::bdkvztpzvprgqmrojlt);
                  }

                  return var11;
               }
            } catch (Exception var17) {
               return var3;
            }
         } else {
            return var3;
         }
      }
   }

   private static float[] bkctflqpmnptkckehdv(class_327 var0, int var1) {
      class_395 var2 = (class_395)bkgmdyfnedscfwubrnz.get(var0);
      if (var2 == null) {
         return null;
      } else {
         Map var3 = (Map)brjrqosmmttiafctdab.computeIfAbsent(var0, var0x -> new HashMap());
         if (var3.containsKey(var1)) {
            return (float[])var3.get(var1);
         } else {
            final float[] var4 = new float[]{Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY};

            try {
               class_11759 var5 = var2.method_2040(var1);
               if (var5 != null) {
                  var5.method_73332(new class_11760() {
                     public class_11768 method_73334(class_379 var1, class_383 var2x) {
                        if (var2x.method_2031() > 0 && var2x.method_2032() > 0) {
                           var4[0] = var2x.method_2028();
                           var4[1] = var2x.method_2029();
                        }

                        return null;
                     }

                     public class_11768 method_73333() {
                        return null;
                     }
                  });
               }
            } catch (Exception var6) {
               var4[0] = Float.POSITIVE_INFINITY;
               var4[1] = Float.NEGATIVE_INFINITY;
            }

            float[] var7 = Float.isFinite(var4[0]) && Float.isFinite(var4[1]) ? var4 : null;
            var3.put(var1, var7);
            return var7;
         }
      }
   }

   public static float bkctflqpmnptkckehdv(class_327 var0, String var1, float var2, float var3) {
      float var4 = Float.POSITIVE_INFINITY;
      float var5 = Float.NEGATIVE_INFINITY;
      if (var1 != null) {
         int var6 = 0;

         while (var6 < var1.length()) {
            int var7 = var1.codePointAt(var6);
            var6 += Character.charCount(var7);
            float[] var8 = bkctflqpmnptkckehdv(var0, var7);
            if (var8 != null) {
               var4 = Math.min(var4, var8[0]);
               var5 = Math.max(var5, var8[1]);
            }
         }
      }

      return !Float.isFinite(var4) ? var2 + (var3 - 9.0F) / 2.0F : var2 + (var3 - (var5 - var4)) / 2.0F - var4;
   }

   public static void bqvfnbleutdmpguxhqn(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5, int var6) {
      if (var2 != null && !var2.isEmpty()) {
         var0.method_51448().pushMatrix();

         try {
            var0.method_51448().translate(var3, bkctflqpmnptkckehdv(var1, var2, var4, var5));
            var0.method_51433(var1, var2, 0, 0, var6, false);
         } finally {
            var0.method_51448().popMatrix();
         }
      }
   }

   public static void bvgzgwrclrwtmyyzdmz(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5, int var6) {
      if (var2 != null && !var2.isEmpty()) {
         if (!bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv(var0, var1, var2, (float)var3, bkctflqpmnptkckehdv(var1, var2, var4, var5), var6, false)) {
            bqvfnbleutdmpguxhqn(var0, var1, var2, var3, var4, var5, var6);
         }
      }
   }

   public static void bhchzcpptyvoksmewkr(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5) {
      if (var2 != null && !var2.isEmpty()) {
         if (!bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv(var0, var1, var2, (float)var3, (float)var4, var5, false)) {
            int var6 = (int)((var5 >>> 24) * 0.7F) << 24;
            var0.method_51448().pushMatrix();

            try {
               com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl.bjbuqboszjjecjhwvtr(var0, var3, var4);
               if (com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl.bdyoawrbljahdmcyqqi(var0) >= 1.5F) {
                  for (float[] var10 : bdbrtheuudavmchjcjx) {
                     var0.method_51448().pushMatrix();

                     try {
                        var0.method_51448().translate(var3 + var10[0], var4 + var10[1]);
                        var0.method_51433(var1, var2, 0, 0, var6, false);
                     } finally {
                        var0.method_51448().popMatrix();
                     }
                  }
               }

               var0.method_51433(var1, var2, var3, var4, var5, false);
            } finally {
               var0.method_51448().popMatrix();
            }
         }
      }
   }
}
