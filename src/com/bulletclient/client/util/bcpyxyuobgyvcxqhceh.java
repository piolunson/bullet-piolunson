package com.bulletclient.client.util;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_11603;
import net.minecraft.class_11642;
import net.minecraft.class_11719;
import net.minecraft.class_11769;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_377;
import net.minecraft.class_395;
import net.minecraft.class_9111;
import net.minecraft.class_327.class_11602;
import net.minecraft.class_390.class_9241;
import net.minecraft.class_9243.class_9244;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.freetype.FT_Face;
import org.lwjgl.util.freetype.FreeType;

public final class bcpyxyuobgyvcxqhceh {
   private static final Map<Integer, class_327> bwagqalojbkacgdeyqe = new HashMap();
   private static final int bdqtrhyaqgekkbaiufz = 2;
   private static final Map<Integer, class_327> byiwbkakkatpostcszl = new HashMap();
   private static final Map<Integer, class_327> buwhpqqrfgzjcmeviyz = new HashMap();
   private static ByteBuffer bbgkhjmlwddcodoindu;
   private static boolean bkdgzsjnwqvkoboeusl;

   private bcpyxyuobgyvcxqhceh() {
   }

   public static synchronized class_327 bfxqezogxjgsojjjzvw(float var0, class_327 var1) {
      return bkctflqpmnptkckehdv(Math.round(Math.clamp(var0, 5.0F, 24.0F) * 4.0F), 4, bwagqalojbkacgdeyqe, var1);
   }

   public static synchronized class_327 bkctflqpmnptkckehdv(int var0, class_327 var1) {
      return bkctflqpmnptkckehdv(Math.clamp(var0, 5, 48) * 4, 2, byiwbkakkatpostcszl, var1);
   }

   private static synchronized class_327 bdkvztpzvprgqmrojlt(int var0) {
      return bkctflqpmnptkckehdv(Math.clamp(var0, 4, 128) * 4, 1, buwhpqqrfgzjcmeviyz, null);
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
                  InputStream var6 = bcpyxyuobgyvcxqhceh.class.getResourceAsStream("/assets/bulletclient/fonts/reference_medium.otf");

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
                     label121: {
                        MemoryStack var8 = MemoryStack.stackPush();

                        class_327 var23;
                        label127: {
                           try {
                              PointerBuffer var9 = var8.mallocPointer(1);
                              if (FreeType.FT_New_Memory_Face(class_9111.method_56143(), bbgkhjmlwddcodoindu, 0L, var9) != 0) {
                                 var23 = var3;
                                 break label127;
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
                           break label121;
                        }

                        if (var8 != null) {
                           var8.close();
                        }

                        return var23;
                     }
                  }

                  class_395 var20 = new class_395(bbgkhjmlwddcodoindu, var18, var0 / 4.0F, var1, 0.0F, 0.0F, "");
                  String var21 = var1 == 1
                     ? "font/menu_pixel_medium_"
                     : (var1 == 2 ? "font/reference_density_medium_pixel_2_" : "font/reference_density_medium_");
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
                  var2.put(var0, var11);
                  if (var1 == 4) {
                     bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv(var11, var0 / 4.0F, var20, bcpyxyuobgyvcxqhceh::bdkvztpzvprgqmrojlt);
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
}
