package com.bulletclient.client.util;

import it.unimi.dsi.fastutil.ints.IntIterator;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_11603;
import net.minecraft.class_11642;
import net.minecraft.class_11719;
import net.minecraft.class_11759;
import net.minecraft.class_11769;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_377;
import net.minecraft.class_379;
import net.minecraft.class_395;
import net.minecraft.class_7191;
import net.minecraft.class_9111;
import net.minecraft.class_327.class_11602;
import net.minecraft.class_390.class_9241;
import net.minecraft.class_9243.class_9244;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.freetype.FT_Face;
import org.lwjgl.util.freetype.FreeType;

public final class bxrvlhdblkyivcucihw {
   private static final float bupuuxezjlbwbsrmttv = 2.0F;
   public static final float bzvtvmvnxxiveoextzn = 7.0F;
   private static final float bihitkuvfapapwuknqs = 0.78F;
   private static final String bigiqgzioldhhyjditl = "/assets/bullet/font/main.ttf";
   private static final String[] bbevtsfplffpyfcbaif = new String[]{
      "C:/Windows/Fonts/segoeui.ttf",
      "C:/Windows/Fonts/arial.ttf",
      "C:/Windows/Fonts/verdana.ttf",
      "/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf",
      "/System/Library/Fonts/Helvetica.ttc"
   };
   private static ByteBuffer bqzheboaurimbqlfzno;
   private static boolean btvrwoatcobuqfvjbvg;
   private static final Map<Integer, class_327> bshqlwzxmghowwbsdjr = new HashMap();
   private static ByteBuffer bdlyncjuviqjjrbxfga;
   private static boolean biplhevehesangwofju;
   private static final Map<Integer, class_327> bleegcvneuejpfzwteg = new HashMap();
   private static final Map<Long, class_327> bxyifnyggvqujbfwvrd = new HashMap();
   private static final Map<Long, class_327> biqrsrabmigcmobtgwq = new HashMap();
   private static final Map<Integer, class_327> brtdjqjjfdcmyukyddz = new HashMap();
   private static final Map<Long, class_327> bxzlwvkgivvqkurzhxi = new HashMap();
   private static final Map<Integer, class_327> bnjkssggkoydhwvwbtw = new HashMap();

   private bxrvlhdblkyivcucihw() {
   }

   public static class_327 bdyoawrbljahdmcyqqi(float var0) {
      int var1 = Math.round(var0 * 4.0F);
      if (bshqlwzxmghowwbsdjr.containsKey(var1)) {
         return (class_327)bshqlwzxmghowwbsdjr.get(var1);
      } else {
         class_327 var2 = bhrwbpjcqocvfnxaczv() ? benumylyzzmtucdkghr(var1 / 4.0F, var1) : null;
         bshqlwzxmghowwbsdjr.put(var1, var2);
         return var2;
      }
   }

   public static class_327 bkctflqpmnptkckehdv(float var0, class_327 var1) {
      class_327 var2 = bdyoawrbljahdmcyqqi(var0);
      return var2 != null ? var2 : var1;
   }

   public static class_327 boywqhgueiwfaisthrc(float var0) {
      int var1 = Math.round(var0 * 4.0F);
      if (bleegcvneuejpfzwteg.containsKey(var1)) {
         return (class_327)bleegcvneuejpfzwteg.get(var1);
      } else {
         class_327 var2 = boahdrivfpaqbotcsjl() ? bkctflqpmnptkckehdv(var1 / 4.0F, var1, bdlyncjuviqjjrbxfga, "font/gui_semibold_") : null;
         bleegcvneuejpfzwteg.put(var1, var2);
         return var2;
      }
   }

   public static class_327 batqmzqcbmuzfjtbnmu(float var0, float var1) {
      if (!Float.isFinite(var1)) {
         var1 = 2.0F;
      }

      int var2 = Math.round(Math.max(1.0F, Math.min(3.0F, var1)) * 4.0F);
      if (var2 == 8) {
         return boywqhgueiwfaisthrc(var0);
      } else {
         int var3 = Math.round(var0 * 4.0F);
         long var4 = (long)var3 << 32 | var2 & 4294967295L;
         if (bxyifnyggvqujbfwvrd.containsKey(var4)) {
            return (class_327)bxyifnyggvqujbfwvrd.get(var4);
         } else {
            class_327 var6 = boahdrivfpaqbotcsjl()
               ? bkctflqpmnptkckehdv(var3 / 4.0F, var3, bdlyncjuviqjjrbxfga, "font/gui_density_" + var2 + "_", var2 / 4.0F)
               : null;
            bxyifnyggvqujbfwvrd.put(var4, var6);
            return var6;
         }
      }
   }

   public static class_327 bzujzkwqutjsgvveokp(float var0, float var1) {
      if (!Float.isFinite(var1)) {
         var1 = 2.0F;
      }

      int var2 = Math.round(Math.max(1.0F, Math.min(3.0F, var1)) * 4.0F);
      int var3 = Math.round(var0 * 4.0F);
      long var4 = (long)var3 << 32 | var2 & 4294967295L;
      if (biqrsrabmigcmobtgwq.containsKey(var4)) {
         return (class_327)biqrsrabmigcmobtgwq.get(var4);
      } else {
         String var6 = "font/reference_density_menu_" + var2 + "_";
         class_327 var7 = boahdrivfpaqbotcsjl() ? bkctflqpmnptkckehdv(var3 / 4.0F, var3, bdlyncjuviqjjrbxfga, var6, var2 / 4.0F) : null;
         biqrsrabmigcmobtgwq.put(var4, var7);
         return var7;
      }
   }

   private static class_327 bjofgnzdvnlhkoztyzp(int var0) {
      int var1 = Math.clamp(var0, 4, 128);
      if (brtdjqjjfdcmyukyddz.containsKey(var1)) {
         return (class_327)brtdjqjjfdcmyukyddz.get(var1);
      } else {
         class_327 var2 = boahdrivfpaqbotcsjl() ? bkctflqpmnptkckehdv(var1, var1, bdlyncjuviqjjrbxfga, "font/menu_pixel_semibold_", 1.0F) : null;
         brtdjqjjfdcmyukyddz.put(var1, var2);
         return var2;
      }
   }

   public static class_327 bimobfjadcpavqmkrgb(float var0, float var1) {
      int var2 = Math.round(bfffzjbzjdwjdfmymxy.bdibcdiylgblhqvgqrd(var1));
      int var3 = Math.round(var0 * 4.0F);
      long var4 = (long)var3 << 32 | var2;
      if (bxzlwvkgivvqkurzhxi.containsKey(var4)) {
         return (class_327)bxzlwvkgivvqkurzhxi.get(var4);
      } else {
         class_327 var6 = boahdrivfpaqbotcsjl()
            ? bkctflqpmnptkckehdv(var3 / 4.0F, var3, bdlyncjuviqjjrbxfga, "font/reference_density_" + var2 + "_", var2)
            : null;
         bxzlwvkgivvqkurzhxi.put(var4, var6);
         return var6;
      }
   }

   public static synchronized class_327 buildzptucejjuytrjl(float var0) {
      if (!Float.isFinite(var0)) {
         var0 = 18.0F;
      }

      int var1 = Math.round(Math.max(1.0F, Math.min(18.0F, var0)) * 4.0F);
      if (bnjkssggkoydhwvwbtw.containsKey(var1)) {
         return (class_327)bnjkssggkoydhwvwbtw.get(var1);
      } else {
         class_327 var2 = boahdrivfpaqbotcsjl()
            ? bkctflqpmnptkckehdv(var1 / 4.0F, var1, bdlyncjuviqjjrbxfga, "font/reference_density_player_esp_6_", 6.0F, true)
            : null;
         bnjkssggkoydhwvwbtw.put(var1, var2);
         return var2;
      }
   }

   public static float bpywisneejwqpwojmfi(float var0) {
      return var0 * 0.78F;
   }

   public static int bxxahpbipmllcftmlok(float var0) {
      return Math.max(1, Math.round(var0));
   }

   public static int brdmrfeixepxqautxdi(float var0, float var1) {
      return Math.round(var1 + bpywisneejwqpwojmfi(var0) - 7.0F);
   }

   private static synchronized boolean bhrwbpjcqocvfnxaczv() {
      if (btvrwoatcobuqfvjbvg) {
         return bqzheboaurimbqlfzno != null;
      } else {
         btvrwoatcobuqfvjbvg = true;
         byte[] var0 = bniaszbmxwshxmsafcx();
         if (var0 == null) {
            return false;
         } else {
            ByteBuffer var1 = MemoryUtil.memAlloc(var0.length);
            var1.put(var0).flip();
            bqzheboaurimbqlfzno = var1;
            return true;
         }
      }
   }

   private static synchronized boolean boahdrivfpaqbotcsjl() {
      if (biplhevehesangwofju) {
         return bdlyncjuviqjjrbxfga != null;
      } else {
         biplhevehesangwofju = true;

         try {
            Path var0 = Path.of("C:/Windows/Fonts/seguisb.ttf");
            if (!Files.isReadable(var0)) {
               return false;
            } else {
               byte[] var1 = Files.readAllBytes(var0);
               if (var1.length == 0) {
                  return false;
               } else {
                  ByteBuffer var2 = MemoryUtil.memAlloc(var1.length);
                  var2.put(var1).flip();
                  bdlyncjuviqjjrbxfga = var2;
                  return true;
               }
            }
         } catch (Exception var3) {
            return false;
         }
      }
   }

   private static byte[] bniaszbmxwshxmsafcx() {
      try {
         InputStream var0 = bxrvlhdblkyivcucihw.class.getResourceAsStream("/assets/bullet/font/main.ttf");

         label64: {
            byte[] var1;
            try {
               if (var0 == null) {
                  break label64;
               }

               var1 = var0.readAllBytes();
            } catch (Throwable var7) {
               if (var0 != null) {
                  try {
                     var0.close();
                  } catch (Throwable var6) {
                     var7.addSuppressed(var6);
                  }
               }

               throw var7;
            }

            if (var0 != null) {
               var0.close();
            }

            return var1;
         }

         if (var0 != null) {
            var0.close();
         }
      } catch (Exception var8) {
      }

      for (String var3 : bbevtsfplffpyfcbaif) {
         try {
            Path var4 = Path.of(var3);
            if (Files.isReadable(var4)) {
               return Files.readAllBytes(var4);
            }
         } catch (Exception var5) {
         }
      }

      return null;
   }

   private static class_327 benumylyzzmtucdkghr(float var0, int var1) {
      return bkctflqpmnptkckehdv(var0, var1, bqzheboaurimbqlfzno, "font/ttf_");
   }

   private static class_327 bkctflqpmnptkckehdv(float var0, int var1, ByteBuffer var2, String var3) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, 2.0F);
   }

   private static class_327 bkctflqpmnptkckehdv(float var0, int var1, ByteBuffer var2, String var3, float var4) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, false);
   }

   private static class_327 bkctflqpmnptkckehdv(float var0, int var1, ByteBuffer var2, String var3, float var4, boolean var5) {
      class_310 var6 = class_310.method_1551();
      if (var6 != null && var6.method_1531() != null) {
         try {
            FT_Face var7;
            synchronized (class_9111.field_51483) {
               label90: {
                  MemoryStack var9 = MemoryStack.stackPush();

                  Object var24;
                  label93: {
                     try {
                        PointerBuffer var10 = var9.mallocPointer(1);
                        if (FreeType.FT_New_Memory_Face(class_9111.method_56143(), var2, 0L, var10) != 0) {
                           var24 = null;
                           break label93;
                        }

                        var7 = FT_Face.create(var10.get(0));
                     } catch (Throwable var18) {
                        if (var9 != null) {
                           try {
                              var9.close();
                           } catch (Throwable var17) {
                              var18.addSuppressed(var17);
                           }
                        }

                        throw var18;
                     }

                     if (var9 != null) {
                        var9.close();
                     }
                     break label90;
                  }

                  if (var9 != null) {
                     var9.close();
                  }

                  return (class_327)var24;
               }
            }

            class_395 var21 = new class_395(var2, var7, var0, var4, 0.0F, 0.0F, "");
            class_2960 var22 = class_2960.method_60655("bullet", var3 + var1);
            final class_377 var23 = new class_377(new class_11642(var6.method_1531(), var22));
            var23.method_2004(List.of(new class_9241(var21, class_9244.field_49118)), Set.of());
            class_11602 var11 = new class_11602() {
               public class_11603 method_72735(class_11719 var1) {
                  return var23.method_72788(false);
               }

               public class_11769 method_73366() {
                  return var23.method_22943();
               }
            };
            if (!var5) {
               class_327 var25 = new class_327(var11);
               if (var2 == bdlyncjuviqjjrbxfga && var3.startsWith("font/reference_density_")) {
                  bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv(var25, var0, var21, bxrvlhdblkyivcucihw::bjofgnzdvnlhkoztyzp);
               }

               return var25;
            } else {
               HashMap var12 = new HashMap();
               IntIterator var13 = var21.method_27442().iterator();

               while (var13.hasNext()) {
                  int var14 = (Integer)var13.next();
                  class_11759 var15 = var21.method_2040(var14);
                  if (var15 != null) {
                     class_379 var16 = var15.method_73331();
                     var12.put(var14, new bdrblnozuqiwctakpwm.bkctflqpmnptkckehdv(var16.method_16798(false), var16.method_16798(true)));
                  }
               }

               class_7191 var26 = class_7191.field_37899;
               return new bhoqwapqimbfmsydqhi(
                  var11, new bdrblnozuqiwctakpwm(var12, new bdrblnozuqiwctakpwm.bkctflqpmnptkckehdv(var26.method_16798(false), var26.method_16798(true)))
               );
            }
         } catch (Throwable var20) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] custom font unavailable: " + var20);
            return null;
         }
      } else {
         return null;
      }
   }
}
