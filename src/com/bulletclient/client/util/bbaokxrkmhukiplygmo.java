package com.bulletclient.client.util;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.OptionalInt;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.class_10789;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

public final class bbaokxrkmhukiplygmo {
   private static final int bvxyiboucfuorwxybwh = 192;
   private static final RenderPipeline buvbkuzelvzbvbvfibs = RenderPipeline.builder(new Snippet[0])
      .withLocation(class_2960.method_60655("bulletclient", "motion_blur"))
      .withVertexShader(class_2960.method_60655("bulletclient", "core/motion_blur"))
      .withFragmentShader(class_2960.method_60655("bulletclient", "core/motion_blur"))
      .withSampler("SceneSampler")
      .withSampler("DepthSampler")
      .withUniform("BlurSweep", class_10789.field_60031)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withoutBlend()
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private final bzdpibmjfwpbmhfeopr bhhtvcvilqrclirtrau = new bzdpibmjfwpbmhfeopr();
   private final AtomicLong bqxdxrxjacxqiizpeso = new AtomicLong();
   private long bkkyxqohtbhhlkfwmnm = -1L;
   private volatile bbaokxrkmhukiplygmo.benumylyzzmtucdkghr bxbddbgfwaltcljyasc;
   private bbaokxrkmhukiplygmo.bkctflqpmnptkckehdv bygtdaldrjvqldbimsp;

   public static RenderPipeline pipeline() {
      return buvbkuzelvzbvbvfibs;
   }

   public void bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, Matrix4f var4, Matrix4f var5, double var6, double var8, double var10) {
      if (this.bkkyxqohtbhhlkfwmnm != this.bqxdxrxjacxqiizpeso.get()) {
         this.bhhtvcvilqrclirtrau.bobwzwehhhdsnmvhjhg();
         this.bkkyxqohtbhhlkfwmnm = this.bqxdxrxjacxqiizpeso.get();
      }

      this.bygtdaldrjvqldbimsp = new bbaokxrkmhukiplygmo.bkctflqpmnptkckehdv(
         new WeakReference(var1), new WeakReference(var2), var3, new Matrix4f(var4), new Matrix4f(var5), var6, var8, var10, System.nanoTime()
      );
   }

   public void bfnovcydpakgdbvmmtz() {
      this.bygtdaldrjvqldbimsp = null;
      this.bhhtvcvilqrclirtrau.bobwzwehhhdsnmvhjhg();
   }

   public void bkctflqpmnptkckehdv(class_310 var1, double var2, double var4, double var6, int var8) {
      class_276 var9 = var1.method_1522();
      bbaokxrkmhukiplygmo.bkctflqpmnptkckehdv var10 = this.bygtdaldrjvqldbimsp;
      this.bygtdaldrjvqldbimsp = null;
      if (var10 != null && var9 != null && var9.field_1482 > 0 && var9.field_1481 > 0 && var9.method_30277() != null && var9.method_30278() != null) {
         bzdpibmjfwpbmhfeopr.bkctflqpmnptkckehdv var11 = this.bhhtvcvilqrclirtrau
            .bkctflqpmnptkckehdv(
               var10.world.get(),
               var10.entity.get(),
               var10.perspective,
               var10.projection,
               var10.view,
               var10.x,
               var10.y,
               var10.z,
               var9.field_1482,
               var9.field_1481,
               var10.capturedAt(),
               var2,
               var4,
               var6
            );
         if (var11 != null) {
            long var12 = this.bqxdxrxjacxqiizpeso.get();
            bbaokxrkmhukiplygmo.benumylyzzmtucdkghr var14 = this.bxbddbgfwaltcljyasc;
            if (var14 == null
               || var14.butgjytvjtjrhgrvufo != var12
               || var14.bjhxawveymkjcayvwrw.field_1482 != var9.field_1482
               || var14.bjhxawveymkjcayvwrw.field_1481 != var9.field_1481) {
               if (var14 != null) {
                  var14.close();
               }

               this.bxbddbgfwaltcljyasc = null;
               var14 = new bbaokxrkmhukiplygmo.benumylyzzmtucdkghr(var9.field_1482, var9.field_1481, var12);
               this.bxbddbgfwaltcljyasc = var14;
            }

            ByteBuffer var15 = var14.bmjhgjhwzjmmfnuvauh;
            var15.clear();
            var11.inverse().get(0, var15);
            var11.previous().get(64, var15);
            var15.putFloat(128, var11.dx()).putFloat(132, var11.dy()).putFloat(136, var11.dz()).putFloat(140, 0.0F);
            var15.putFloat(144, var9.field_1482).putFloat(148, var9.field_1481).putFloat(152, 1.0F / var9.field_1482).putFloat(156, 1.0F / var9.field_1481);
            var15.putFloat(160, var11.exposure()).putFloat(164, var11.maximumPixels()).putFloat(168, var11.thresholdPixels()).putFloat(172, 0.0F);
            var15.putFloat(176, var8).putFloat(180, 0.12F).putFloat(184, var11.projectionA()).putFloat(188, var11.projectionB());
            var15.position(0).limit(192);
            CommandEncoder var16 = RenderSystem.getDevice().createCommandEncoder();
            var16.copyTextureToTexture(var9.method_30277(), var14.bjhxawveymkjcayvwrw.method_30277(), 0, 0, 0, 0, 0, var9.field_1482, var9.field_1481);
            var16.writeToBuffer(var14.bsxsnilwnmdavrrawyk.slice(), var15);
            RenderPass var17 = var16.createRenderPass(() -> "Bullet world camera blur", var9.method_71639(), OptionalInt.empty());

            try {
               var17.setPipeline(buvbkuzelvzbvbvfibs);
               var17.disableScissor();
               var17.setUniform("BlurSweep", var14.bsxsnilwnmdavrrawyk);
               var17.bindTexture("SceneSampler", var14.bjhxawveymkjcayvwrw.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
               var17.bindTexture("DepthSampler", var9.method_71640(), RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               var17.draw(0, 3);
            } catch (Throwable var21) {
               if (var17 != null) {
                  try {
                     var17.close();
                  } catch (Throwable var20) {
                     var21.addSuppressed(var20);
                  }
               }

               throw var21;
            }

            if (var17 != null) {
               var17.close();
            }
         }
      } else {
         this.bhhtvcvilqrclirtrau.bobwzwehhhdsnmvhjhg();
      }
   }

   public void bekojfbgwtaepmklxhk() {
      long var1 = this.bqxdxrxjacxqiizpeso.incrementAndGet();
      bbaokxrkmhukiplygmo.benumylyzzmtucdkghr var3 = this.bxbddbgfwaltcljyasc;
      Runnable var4 = () -> {
         if (var3 != null) {
            var3.close();
         }

         if (this.bxbddbgfwaltcljyasc == var3) {
            this.bxbddbgfwaltcljyasc = null;
         }

         if (this.bqxdxrxjacxqiizpeso.get() == var1) {
            this.bygtdaldrjvqldbimsp = null;
            this.bhhtvcvilqrclirtrau.bobwzwehhhdsnmvhjhg();
            this.bkkyxqohtbhhlkfwmnm = var1;
         }
      };
      if (RenderSystem.isOnRenderThread()) {
         var4.run();
      } else {
         class_310.method_1551().execute(var4);
      }
   }

   private static final class benumylyzzmtucdkghr {
      final class_6367 bjhxawveymkjcayvwrw;
      final GpuBuffer bsxsnilwnmdavrrawyk;
      final ByteBuffer bmjhgjhwzjmmfnuvauh;
      final long butgjytvjtjrhgrvufo;
      final AtomicBoolean btsnoutlkyuzssriyey = new AtomicBoolean();

      benumylyzzmtucdkghr(int var1, int var2, long var3) {
         this.butgjytvjtjrhgrvufo = var3;
         class_6367 var5 = null;
         GpuBuffer var6 = null;
         ByteBuffer var7 = null;

         try {
            var5 = new class_6367("Bullet motion blur scene", var1, var2, false);
            var6 = RenderSystem.getDevice().createBuffer(() -> "Bullet camera reprojection", 136, 192L);
            var7 = MemoryUtil.memAlloc(192).order(ByteOrder.nativeOrder());
         } catch (Error | RuntimeException var9) {
            if (var7 != null) {
               MemoryUtil.memFree(var7);
            }

            if (var6 != null) {
               var6.close();
            }

            if (var5 != null) {
               var5.method_1238();
            }

            throw var9;
         }

         this.bjhxawveymkjcayvwrw = var5;
         this.bsxsnilwnmdavrrawyk = var6;
         this.bmjhgjhwzjmmfnuvauh = var7;
      }

      void close() {
         if (this.btsnoutlkyuzssriyey.compareAndSet(false, true)) {
            try {
               this.bjhxawveymkjcayvwrw.method_1238();
            } finally {
               try {
                  this.bsxsnilwnmdavrrawyk.close();
               } finally {
                  MemoryUtil.memFree(this.bmjhgjhwzjmmfnuvauh);
               }
            }
         }
      }
   }

   private record bkctflqpmnptkckehdv(
      WeakReference<Object> world,
      WeakReference<Object> entity,
      Object perspective,
      Matrix4f projection,
      Matrix4f view,
      double x,
      double y,
      double z,
      long capturedAt
   ) {
   }
}
