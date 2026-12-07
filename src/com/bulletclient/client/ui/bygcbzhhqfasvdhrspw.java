package com.bulletclient.client.ui;

import com.bulletclient.client.mixin.MenuGraphicsAccessor;
import com.bulletclient.client.mixin.MenuStateAccessor;
import com.bulletclient.client.util.bmyfemfxfasanleibfs;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.OptionalInt;
import java.util.Set;
import net.minecraft.class_10789;
import net.minecraft.class_11246;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_437;
import net.minecraft.class_6367;
import org.joml.Matrix4f;

public final class bygcbzhhqfasvdhrspw {
   private static final class_310 bxxpgygympfthgkdtfq = class_310.method_1551();
   private static final Set<Object> bplkxjbgvqtupigiqqz = Collections.newSetFromMap(new IdentityHashMap());
   private static final ThreadLocal<bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv> bbxvkyqhijbwbphzryn = new ThreadLocal();
   private static class_11246 broharbeaaeudepmolr;
   private static WeakReference<class_437> brqrhgldteispjsiwju = new WeakReference(null);
   private static WeakReference<class_437> bothakwfbejwtmewakz = new WeakReference(null);
   private static WeakReference<Object> bsbavjetbewdpgjztpo = new WeakReference(null);
   private static int bzqefzhuxslqngaruje = -1;
   private static long bhchzcpptyvoksmewkr;
   private static long beeowuhodlfrzeliwco;
   private static boolean ready;
   private static boolean bmbmtroiuinzewesaac;
   private static boolean byntcduxkkslpvyebst;
   private static boolean bugxbcuoyyqdwvqspud;
   private static boolean bmseucwdlbaxidxxwnu;
   private static boolean blkjnewqpwkquadleep;
   private static class_6367 bzbuyaytghjrriknpjo;
   private static GpuBuffer bobjvzxadjnshmhwcww;
   private static long bgfthompsynnrglwldt;
   private static long beayppqrdummielevyn;
   private static Matrix4f btpnpffjsmckyoxpuhy;
   private static final ByteBuffer bbfpsizwuduvgxhjthf = ByteBuffer.allocateDirect(144).order(ByteOrder.nativeOrder());
   private static final RenderPipeline bfvopmjwexrcwbpoegf = RenderPipeline.builder(new Snippet[0])
      .withLocation(class_2960.method_60655("bulletclient", "closing_menu"))
      .withVertexShader(class_2960.method_60655("bulletclient", "core/closing_menu"))
      .withFragmentShader(class_2960.method_60655("bulletclient", "core/closing_menu"))
      .withUniform("MenuCloseData", class_10789.field_60031)
      .withSampler("Sampler0")
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();

   private bygcbzhhqfasvdhrspw() {
   }

   public static void brtrqdjaojhkiehriqq(class_437 var0) {
      bhchzcpptyvoksmewkr++;
      bugxbcuoyyqdwvqspud = false;
      bmseucwdlbaxidxxwnu = false;
      blkjnewqpwkquadleep = false;
      bothakwfbejwtmewakz = new WeakReference(null);
      bsbavjetbewdpgjztpo = new WeakReference(null);
      btpnpffjsmckyoxpuhy = null;
   }

   public static void bkctflqpmnptkckehdv(class_437 var0, class_332 var1) {
      bplkxjbgvqtupigiqqz.clear();
      ready = false;
      broharbeaaeudepmolr = ((MenuGraphicsAccessor)var1).bullet$menuState();
      brqrhgldteispjsiwju = new WeakReference(var0);
      var1.method_71048();
      bzqefzhuxslqngaruje = ((MenuStateAccessor)broharbeaaeudepmolr).bullet$menuStrata().size() - 1;
   }

   public static void bqvfnbleutdmpguxhqn(class_332 var0) {
      if (broharbeaaeudepmolr != null && bzqefzhuxslqngaruje >= 0) {
         List var1 = ((MenuStateAccessor)broharbeaaeudepmolr).bullet$menuStrata();

         for (int var2 = bzqefzhuxslqngaruje; var2 < var1.size(); var2++) {
            bplkxjbgvqtupigiqqz.add(var1.get(var2));
         }

         var0.method_71048();
         ready = true;
         bzqefzhuxslqngaruje = -1;
      }
   }

   public static bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_11246 var0, Object var1) {
      bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv var2 = (bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv)bbxvkyqhijbwbphzryn.get();
      bbxvkyqhijbwbphzryn.set(new bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv(var0, var0 == broharbeaaeudepmolr && bplkxjbgvqtupigiqqz.contains(var1)));
      return var2;
   }

   public static void bkctflqpmnptkckehdv(bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv var0) {
      if (var0 == null) {
         bbxvkyqhijbwbphzryn.remove();
      } else {
         bbxvkyqhijbwbphzryn.set(var0);
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_11246 var0) {
      return ready && !bmseucwdlbaxidxxwnu && broharbeaaeudepmolr == var0 && bxlrbwggitbjmynjyzm.bpjeeevzcgritffingy();
   }

   public static boolean benumylyzzmtucdkghr(class_11246 var0) {
      bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv var1 = (bygcbzhhqfasvdhrspw.bkctflqpmnptkckehdv)bbxvkyqhijbwbphzryn.get();
      return bkctflqpmnptkckehdv(var0) && var1 != null && var1.state == var0 && var1.menu;
   }

   public static void bfxqezogxjgsojjjzvw(class_11246 var0) {
      if (bkctflqpmnptkckehdv(var0)) {
         byntcduxkkslpvyebst = false;
         bmbmtroiuinzewesaac = false;
      }
   }

   public static void bgnozgroakceonuqchl() {
      if (bzbuyaytghjrriknpjo != null
         && !blkjnewqpwkquadleep
         && !(bxxpgygympfthgkdtfq.field_1755 instanceof bcifyccxyqvmcodcekh)
         && !(bxxpgygympfthgkdtfq.field_1755 instanceof bssjifcbliuubueddkh)
         && !(bxxpgygympfthgkdtfq.field_1755 instanceof bdratrbhkavtflktchi)) {
         close();
      }
   }

   public static class_276 bkctflqpmnptkckehdv(class_11246 var0, class_276 var1) {
      if (bkctflqpmnptkckehdv(var0) && bxlrbwggitbjmynjyzm.bpjeeevzcgritffingy()) {
         if (bzbuyaytghjrriknpjo != null && (bzbuyaytghjrriknpjo.field_1482 != var1.field_1482 || bzbuyaytghjrriknpjo.field_1481 != var1.field_1481)) {
            bjuhcupsfvtxaurwlqr();
         }

         if (bzbuyaytghjrriknpjo == null) {
            bzbuyaytghjrriknpjo = new class_6367("Bullet menu-only alpha layer", var1.field_1482, var1.field_1481, false);
         }

         if (!bmbmtroiuinzewesaac) {
            RenderSystem.getDevice().createCommandEncoder().clearColorTexture(bzbuyaytghjrriknpjo.method_30277(), 0);
            bmbmtroiuinzewesaac = true;
         }

         return bzbuyaytghjrriknpjo;
      } else {
         return null;
      }
   }

   public static void bshwwpgljfkkiuwxkov() {
      byntcduxkkslpvyebst = true;
   }

   public static void bkctflqpmnptkckehdv(class_11246 var0, boolean var1) {
      if (broharbeaaeudepmolr == var0) {
         if (!var1) {
            close();
         } else {
            if (var1 && byntcduxkkslpvyebst && !bmseucwdlbaxidxxwnu) {
               bugxbcuoyyqdwvqspud = true;
               beeowuhodlfrzeliwco = bhchzcpptyvoksmewkr;
               bothakwfbejwtmewakz = brqrhgldteispjsiwju;
            } else {
               bugxbcuoyyqdwvqspud = false;
            }

            bplkxjbgvqtupigiqqz.clear();
            broharbeaaeudepmolr = null;
            brqrhgldteispjsiwju = new WeakReference(null);
            ready = false;
            bzqefzhuxslqngaruje = -1;
            bbxvkyqhijbwbphzryn.remove();
         }
      }
   }

   public static void benumylyzzmtucdkghr(RuntimeException var0) {
      bugxbcuoyyqdwvqspud = false;
      bmseucwdlbaxidxxwnu = true;
      blkjnewqpwkquadleep = false;
      bjuhcupsfvtxaurwlqr();
      long var1 = System.nanoTime();
      if (beayppqrdummielevyn == 0L || var1 - beayppqrdummielevyn > 30000000000L) {
         beayppqrdummielevyn = var1;
         bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Detached menu animation unavailable: " + var0.getMessage());
      }
   }

   public static void bqvfnbleutdmpguxhqn(class_437 var0) {
      if (bxlrbwggitbjmynjyzm.bpjeeevzcgritffingy()
         && bugxbcuoyyqdwvqspud
         && bzbuyaytghjrriknpjo != null
         && beeowuhodlfrzeliwco == bhchzcpptyvoksmewkr
         && bothakwfbejwtmewakz.get() == var0
         && bxxpgygympfthgkdtfq.field_1687 != null) {
         bsbavjetbewdpgjztpo = new WeakReference(bxxpgygympfthgkdtfq.field_1687);
         bgfthompsynnrglwldt = System.nanoTime();
         blkjnewqpwkquadleep = true;
      } else {
         bjuhcupsfvtxaurwlqr();
      }
   }

   public static void benumylyzzmtucdkghr(class_4184 var0, Matrix4f var1, Matrix4f var2) {
      btpnpffjsmckyoxpuhy = null;
      if (blkjnewqpwkquadleep) {
         if (bsbavjetbewdpgjztpo.get() != bxxpgygympfthgkdtfq.field_1687) {
            close();
         } else {
            btpnpffjsmckyoxpuhy = new Matrix4f();
         }
      }
   }

   public static void bmbzndomzvxzenmnavl() {
      if (blkjnewqpwkquadleep && bzbuyaytghjrriknpjo != null && btpnpffjsmckyoxpuhy != null) {
         if (!bxlrbwggitbjmynjyzm.bpjeeevzcgritffingy()) {
            close();
         } else {
            double var0 = Math.clamp((System.nanoTime() - bgfthompsynnrglwldt) / 1.6E8, 0.0, 1.0);
            if (!(var0 >= 1.0) && bxxpgygympfthgkdtfq.field_1687 == bsbavjetbewdpgjztpo.get()) {
               class_276 var2 = bxxpgygympfthgkdtfq.method_1522();
               if (var2.field_1482 == bzbuyaytghjrriknpjo.field_1482 && var2.field_1481 == bzbuyaytghjrriknpjo.field_1481) {
                  float var3 = bqyxddazzmwxujpdztu.bylqppvrivjcegolaag(var0);
                  if (!(var3 <= 0.001F)) {
                     float var4 = bqyxddazzmwxujpdztu.bzmjafghqhyoewxwcdt(var0);

                     try {
                        bbfpsizwuduvgxhjthf.clear();
                        btpnpffjsmckyoxpuhy.get(0, bbfpsizwuduvgxhjthf);
                        bbfpsizwuduvgxhjthf.position(64);
                        bbfpsizwuduvgxhjthf.putFloat(-var4).putFloat(var4).putFloat(0.0F).putFloat(1.0F);
                        bbfpsizwuduvgxhjthf.putFloat(-var4).putFloat(-var4).putFloat(0.0F).putFloat(1.0F);
                        bbfpsizwuduvgxhjthf.putFloat(var4).putFloat(-var4).putFloat(0.0F).putFloat(1.0F);
                        bbfpsizwuduvgxhjthf.putFloat(var4).putFloat(var4).putFloat(0.0F).putFloat(1.0F);
                        bbfpsizwuduvgxhjthf.putFloat(var3).putFloat(var3).putFloat(var3).putFloat(var3).flip();
                        if (bobjvzxadjnshmhwcww == null) {
                           bobjvzxadjnshmhwcww = RenderSystem.getDevice().createBuffer(() -> "Bullet menu fade", 136, 144L);
                        }

                        CommandEncoder var5 = RenderSystem.getDevice().createCommandEncoder();
                        var5.writeToBuffer(bobjvzxadjnshmhwcww.slice(), bbfpsizwuduvgxhjthf);
                        RenderPass var6 = var5.createRenderPass(() -> "Bullet screen menu fade", var2.method_71639(), OptionalInt.empty());

                        try {
                           var6.setPipeline(bfvopmjwexrcwbpoegf);
                           var6.disableScissor();
                           var6.setUniform("MenuCloseData", bobjvzxadjnshmhwcww);
                           var6.bindTexture("Sampler0", bzbuyaytghjrriknpjo.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
                           var6.draw(0, 6);
                        } catch (Throwable var15) {
                           if (var6 != null) {
                              try {
                                 var6.close();
                              } catch (Throwable var14) {
                                 var15.addSuppressed(var14);
                              }
                           }

                           throw var15;
                        }

                        if (var6 != null) {
                           var6.close();
                        }
                     } catch (RuntimeException var16) {
                        benumylyzzmtucdkghr(var16);
                     } finally {
                        btpnpffjsmckyoxpuhy = null;
                     }
                  }
               } else {
                  close();
               }
            } else {
               close();
            }
         }
      }
   }

   private static void bjuhcupsfvtxaurwlqr() {
      if (bzbuyaytghjrriknpjo != null) {
         bzbuyaytghjrriknpjo.method_1238();
      }

      bzbuyaytghjrriknpjo = null;
      bugxbcuoyyqdwvqspud = false;
      if (bobjvzxadjnshmhwcww != null) {
         bobjvzxadjnshmhwcww.close();
      }

      bobjvzxadjnshmhwcww = null;
   }

   public static void close() {
      bmbmtroiuinzewesaac = false;
      byntcduxkkslpvyebst = false;
      ready = false;
      blkjnewqpwkquadleep = false;
      bugxbcuoyyqdwvqspud = false;
      bplkxjbgvqtupigiqqz.clear();
      broharbeaaeudepmolr = null;
      brqrhgldteispjsiwju = bothakwfbejwtmewakz = new WeakReference(null);
      bsbavjetbewdpgjztpo = new WeakReference(null);
      btpnpffjsmckyoxpuhy = null;
      bbxvkyqhijbwbphzryn.remove();
      bjuhcupsfvtxaurwlqr();
   }

   public record bkctflqpmnptkckehdv(class_11246 state, boolean menu) {
   }
}
