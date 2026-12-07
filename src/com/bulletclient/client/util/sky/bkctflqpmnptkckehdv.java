package com.bulletclient.client.util.sky;

import com.bulletclient.client.util.bmyfemfxfasanleibfs;
import com.bulletclient.client.util.bpbmvyjjasllmwxqosu;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.util.OptionalInt;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_11241;
import net.minecraft.class_11286;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_6367;
import org.joml.Matrix3x2f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class bkctflqpmnptkckehdv implements AutoCloseable {
   private static final long btozaoivjjjyawgpqjc = 33333333L;
   private static final long bkxvcfscweffxmgqsly = 150000000L;
   private static final int btvmtdhkkxawfuhmdne = 128;
   private static final RenderPipeline bymajctcgvgvubnujsn = bsgwktdfqotvrndcwqn();
   private final brtrqdjaojhkiehriqq bdoxckejzdwbwcmjdcm = new brtrqdjaojhkiehriqq();
   private class_6367 bqtjvjhrlxywgmguonb;
   private class_11286 bfcfgyvrkjspvkqwmur;
   private class_11286 bhpmvcfblaozaeeytyp;
   private bjbuqboszjjecjhwvtr bkwlmcaikgtongfkifg;
   private class_1043 bofgbmugvadncypycci;
   private CompletableFuture<com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv> bnnoprvcgqgdanxjvqv;
   private com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw bhazaxgipgpgcbdzgwg;
   private com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw bemkppycqazyxblcksj;
   private com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw bfuvvtdkvwnbkrcutzr;
   private com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw bqssdbhbkipipjlfznx;
   private long bnjlzzjajktxezeskrc;
   private long bxdivclmkzhzkqpdagv;
   private long bpbzxkhwqjmwdnpebnc;
   private int bsnfrzgjpzmjrlgbilh;
   private int blckwnpoeadehvmejpe;
   private float bvwrrznadoopvmaqnut;
   private double bpugbfdbyrbhzohpmnh;
   private double seconds;
   private bduerghvnfxovuowvek bhnsyiddjajxegtijiv;
   private float bgfpxezxmnelxawrnhy;
   private float blpklboilyzcawmuefk;
   private long bgrlhegnqsveuzjbmjd = Long.MIN_VALUE;
   private float bctcetakgcdkgaycttd = -1.0F;
   private int bsywgggmitnwjfygfux;
   private boolean bcfrhaceimsewmwuilb;

   private static RenderPipeline bsgwktdfqotvrndcwqn() {
      RenderPipeline var0 = class_10799.field_56875;
      return RenderPipeline.builder(new Snippet[]{bpbmvyjjasllmwxqosu.benumylyzzmtucdkghr(var0)})
         .withLocation("bulletclient/ambience_preview_base")
         .withBlend(new BlendFunction(SourceFactor.SRC_ALPHA, DestFactor.ONE))
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build();
   }

   public boolean bgdmyyhgabooefufodl() {
      return !this.bfxhjrtpuheenalrgqj()
         && (this.bofgbmugvadncypycci == null || this.bhazaxgipgpgcbdzgwg == null || !this.bhazaxgipgpgcbdzgwg.equals(this.bemkppycqazyxblcksj));
   }

   public boolean bfxhjrtpuheenalrgqj() {
      return this.bhazaxgipgpgcbdzgwg != null && this.bhazaxgipgpgcbdzgwg.equals(this.bqssdbhbkipipjlfznx);
   }

   public void bkctflqpmnptkckehdv(
      class_332 var1,
      bduerghvnfxovuowvek var2,
      long var3,
      float var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      double var11,
      float var13,
      float var14,
      boolean var15
   ) {
      if (!this.bcfrhaceimsewmwuilb && var9 > 0 && var10 > 0) {
         long var16 = System.nanoTime();
         double var18 = this.bxdivclmkzhzkqpdagv == 0L ? 0.0 : Math.clamp((var16 - this.bxdivclmkzhzkqpdagv) * 1.0E-9, 0.0, 0.1);
         this.bxdivclmkzhzkqpdagv = var16;
         if (!var15) {
            this.seconds += var18;
            this.bpugbfdbyrbhzohpmnh = bduerghvnfxovuowvek.advance(this.bpugbfdbyrbhzohpmnh, var18, var2.flow());
         }

         int var20 = Math.clamp((int)Math.ceil(var9 * var11), 128, 960);
         int var21 = Math.clamp((int)Math.ceil(var10 * var11), 96, 540);
         boolean var22 = this.bvnzeoacxveukyzsydh(var20, var21);
         boolean var23 = var2.skybox() && this.bkctflqpmnptkckehdv(var2, var16);
         int var24 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bzzakxdhzyvsnqyldcd();
         int var25 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.byoectrtymiexqdyfrd();
         float var26 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bqzhtvfbshyxhuzudjg();
         boolean var27 = var24 != this.bsnfrzgjpzmjrlgbilh
            || var25 != this.blckwnpoeadehvmejpe
            || var26 != this.bvwrrznadoopvmaqnut
            || var22
            || var23
            || !var2.equals(this.bhnsyiddjajxegtijiv)
            || var13 != this.bgfpxezxmnelxawrnhy
            || var14 != this.blpklboilyzcawmuefk
            || var3 != this.bgrlhegnqsveuzjbmjd
            || var5 != this.bctcetakgcdkgaycttd
            || var6 != this.bsywgggmitnwjfygfux;
         if (var27 || !var15 && var16 - this.bpbzxkhwqjmwdnpebnc >= 33333333L) {
            this.bkctflqpmnptkckehdv(var2, var3, var5, var6, var13, var14);
            this.bpbzxkhwqjmwdnpebnc = var16;
            this.bhnsyiddjajxegtijiv = var2;
            this.bsnfrzgjpzmjrlgbilh = var24;
            this.blckwnpoeadehvmejpe = var25;
            this.bvwrrznadoopvmaqnut = var26;
            this.bgfpxezxmnelxawrnhy = var13;
            this.blpklboilyzcawmuefk = var14;
            this.bgrlhegnqsveuzjbmjd = var3;
            this.bctcetakgcdkgaycttd = var5;
            this.bsywgggmitnwjfygfux = var6;
         }

         var1.field_59826
            .method_70919(
               new class_11241(
                  class_10799.field_56883,
                  class_11231.method_70900(this.bqtjvjhrlxywgmguonb.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR)),
                  new Matrix3x2f(var1.method_51448()),
                  var7,
                  var8,
                  var7 + var9,
                  var8 + var10,
                  0.0F,
                  1.0F,
                  1.0F,
                  0.0F,
                  -1,
                  var1.field_44659.method_70863()
               )
            );
      }
   }

   private boolean bvnzeoacxveukyzsydh(int var1, int var2) {
      if (this.bqtjvjhrlxywgmguonb == null) {
         this.bqtjvjhrlxywgmguonb = new class_6367("bullet ambience preview", var1, var2, false);
         this.bfcfgyvrkjspvkqwmur = new class_11286("bullet ambience preview projection");
         this.bhpmvcfblaozaeeytyp = new class_11286("bullet ambience preview colors");
         this.bkwlmcaikgtongfkifg = new bjbuqboszjjecjhwvtr();
         return true;
      } else if (this.bqtjvjhrlxywgmguonb.field_1482 == var1 && this.bqtjvjhrlxywgmguonb.field_1481 == var2) {
         return false;
      } else {
         this.bqtjvjhrlxywgmguonb.method_1234(var1, var2);
         return true;
      }
   }

   private boolean bkctflqpmnptkckehdv(bduerghvnfxovuowvek var1, long var2) {
      com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw var4 = new com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(
         var1.skyboxStyle(), var1.seed()
      );
      if (!var4.equals(this.bhazaxgipgpgcbdzgwg)) {
         this.bhazaxgipgpgcbdzgwg = var4;
         this.bqssdbhbkipipjlfznx = null;
         this.bnjlzzjajktxezeskrc = var2;
      }

      boolean var5 = false;
      if (this.bnnoprvcgqgdanxjvqv != null && this.bnnoprvcgqgdanxjvqv.isDone()) {
         CompletableFuture var6 = this.bnnoprvcgqgdanxjvqv;
         com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw var7 = this.bfuvvtdkvwnbkrcutzr;
         this.bnnoprvcgqgdanxjvqv = null;
         this.bfuvvtdkvwnbkrcutzr = null;
         com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var8 = null;

         try {
            var8 = (com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv)var6.join();
         } catch (CompletionException var12) {
            this.bqssdbhbkipipjlfznx = var7;
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Sky preview atlas unavailable: " + var12.getCause());
         }

         if (var8 != null && var8.recipe().equals(this.bhazaxgipgpgcbdzgwg)) {
            class_1011 var9 = new class_1011(384, 256, false);

            for (int var10 = 0; var10 < 256; var10++) {
               for (int var11 = 0; var11 < 384; var11++) {
                  var9.method_61941(var11, var10, var8.pixels()[var10 * 128 * 3 + var11]);
               }
            }

            class_1043 var14 = new class_1043(() -> "bullet ambience preview atlas", var9);
            if (this.bofgbmugvadncypycci != null) {
               this.bofgbmugvadncypycci.close();
            }

            this.bofgbmugvadncypycci = var14;
            this.bemkppycqazyxblcksj = var8.recipe();
            var5 = true;
         }
      }

      if (this.bnnoprvcgqgdanxjvqv == null
         && !this.bhazaxgipgpgcbdzgwg.equals(this.bemkppycqazyxblcksj)
         && !this.bhazaxgipgpgcbdzgwg.equals(this.bqssdbhbkipipjlfznx)
         && var2 - this.bnjlzzjajktxezeskrc >= 150000000L) {
         com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw var13 = this.bhazaxgipgpgcbdzgwg;
         this.bfuvvtdkvwnbkrcutzr = var13;
         this.bnnoprvcgqgdanxjvqv = CompletableFuture.supplyAsync(
            () -> new com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               var13,
               bdyoawrbljahdmcyqqi.bceshbgawqaxmizvrdy(var13.style())
                  ? bdyoawrbljahdmcyqqi.bobwzwehhhdsnmvhjhg(var13.style(), 128)
                  : bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv(var13.style(), 128, var13.seed(), 0.0F, 1.0F)
            )
         );
      }

      return var5;
   }

   private static RenderPipeline bwfwtxsjrjhaohvdaki() {
      return com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.bggxojrkmfgatmdyntw;
   }

   private void bkctflqpmnptkckehdv(bduerghvnfxovuowvek var1, long var2, float var4, int var5, float var6, float var7) {
      double var8 = Math.floorMod(var2, 24000L) / 24000.0;
      float var10 = var4 >= 0.0F ? Math.clamp(var4, 0.0F, 1.0F) : bduerghvnfxovuowvek.nightFactor(var2);
      int var11 = var4 >= 0.0F
         ? 0xFF000000 | var5 & 16777215
         : 0xFF000000 | (int)(123.0F - var10 * 115.0F) << 16 | (int)(188.0F - var10 * 169.0F) << 8 | (int)(255.0F - var10 * 217.0F);
      RenderSystem.getDevice().createCommandEncoder().clearColorTexture(this.bqtjvjhrlxywgmguonb.method_30277(), var11);
      float var12 = (float)Math.max(0.0, 1.0 - Math.abs(Math.sin(var8 * Math.PI * 2.0)) / 0.45);
      Matrix4f var13 = new Matrix4f().rotateX((float)Math.toRadians(var7)).rotateY((float)Math.toRadians(var6));
      Matrix4f var14 = new Matrix4f()
         .setPerspective((float)Math.toRadians(72.0), (float)this.bqtjvjhrlxywgmguonb.field_1482 / this.bqtjvjhrlxywgmguonb.field_1481, 0.05F, 256.0F);
      GpuBufferSlice var15 = this.bfcfgyvrkjspvkqwmur.method_71123(var14);
      Vector4f var16 = new Vector4f(1.0F, 1.0F, 1.0F, var1.opacity());
      bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv var17 = null;
      if (var1.reactive()) {
         bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv var18 = var17 = bupjcdexpmkvgzzrtxp.befdkyxdvwlsgqbwruu(this.seconds, var6, var7, 0.0);
         var16.set(var18.red(), var18.green(), var18.blue(), var1.opacity());
      }

      boolean var28 = this.bemkppycqazyxblcksj != null && bdyoawrbljahdmcyqqi.bceshbgawqaxmizvrdy(this.bemkppycqazyxblcksj.style());
      if (var1.skybox() && this.bofgbmugvadncypycci != null && (var28 || var10 > 0.0F) && var1.opacity() > 0.0F) {
         Matrix4f var19 = new Matrix4f(var13);
         if (!var28) {
            var19.rotate((float)(var8 * Math.PI), 0.358F, -0.934F, 0.0F);
         }

         if (var17 != null) {
            var19.rotateY(var17.yaw()).rotateX(var17.pitch());
         }

         Vector4f var20 = new Vector4f(
            var16.x * var1.brightness(), var16.y * var1.brightness(), var16.z * var1.brightness(), (var28 ? 1.0F : var10) * var1.opacity()
         );
         GpuBufferSlice var21 = RenderSystem.getDynamicUniforms()
            .method_71106(
               var19,
               var20,
               new Vector3f(),
               var28
                  ? barmyywqevseuzkmjfd.bjbuqboszjjecjhwvtr(
                     com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bzzakxdhzyvsnqyldcd(),
                     com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bqzhtvfbshyxhuzudjg()
                  )
                  : new Matrix4f()
            );
         class_5590 var22 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         RenderPass var23 = RenderSystem.getDevice()
            .createCommandEncoder()
            .createRenderPass(() -> "bullet ambience preview base", this.bqtjvjhrlxywgmguonb.method_71639(), OptionalInt.empty());

         try {
            var23.setPipeline(var28 ? bwfwtxsjrjhaohvdaki() : bymajctcgvgvubnujsn);
            RenderSystem.bindDefaultUniforms(var23);
            var23.setUniform("Projection", var15);
            var23.setUniform("DynamicTransforms", var21);
            var23.bindTexture(
               "Sampler0",
               this.bofgbmugvadncypycci.method_71659(),
               var28 ? RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR) : this.bofgbmugvadncypycci.method_75484()
            );
            var23.setVertexBuffer(0, this.bkwlmcaikgtongfkifg.bsdndfmxzopiluwhgpq());
            var23.setIndexBuffer(var22.method_68274(this.bkwlmcaikgtongfkifg.bmtwiphtuufidyrbzpw()), var22.method_31924());
            var23.drawIndexed(0, 0, this.bkwlmcaikgtongfkifg.bmtwiphtuufidyrbzpw(), 1);
         } catch (Throwable var27) {
            if (var23 != null) {
               try {
                  var23.close();
               } catch (Throwable var26) {
                  var27.addSuppressed(var26);
               }
            }

            throw var27;
         }

         if (var23 != null) {
            var23.close();
         }
      }

      bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(
         this.bqtjvjhrlxywgmguonb,
         this.bkwlmcaikgtongfkifg.bsdndfmxzopiluwhgpq(),
         this.bkwlmcaikgtongfkifg.bmtwiphtuufidyrbzpw(),
         var13,
         var15,
         this.bhpmvcfblaozaeeytyp,
         var1,
         (float)this.bpugbfdbyrbhzohpmnh,
         var10,
         var12,
         var16
      );
      this.bdoxckejzdwbwcmjdcm.bkctflqpmnptkckehdv(this.bqtjvjhrlxywgmguonb, var1.fog());
   }

   public void close() {
      if (!this.bcfrhaceimsewmwuilb) {
         this.bcfrhaceimsewmwuilb = true;
         this.bnnoprvcgqgdanxjvqv = null;
         this.bdoxckejzdwbwcmjdcm.close();
         if (this.bofgbmugvadncypycci != null) {
            this.bofgbmugvadncypycci.close();
         }

         if (this.bkwlmcaikgtongfkifg != null) {
            this.bkwlmcaikgtongfkifg.close();
         }

         if (this.bhpmvcfblaozaeeytyp != null) {
            this.bhpmvcfblaozaeeytyp.close();
         }

         if (this.bfcfgyvrkjspvkqwmur != null) {
            this.bfcfgyvrkjspvkqwmur.close();
         }

         if (this.bqtjvjhrlxywgmguonb != null) {
            this.bqtjvjhrlxywgmguonb.method_1238();
         }
      }
   }

   private static final class benumylyzzmtucdkghr {
      private static final RenderPipeline bggxojrkmfgatmdyntw = RenderPipeline.builder(
            new Snippet[]{bpbmvyjjasllmwxqosu.benumylyzzmtucdkghr(com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bymajctcgvgvubnujsn)}
         )
         .withLocation("bulletclient/ambience_preview_photo")
         .withVertexShader(class_2960.method_60655("bulletclient", "core/bullet_skybox"))
         .withFragmentShader(class_2960.method_60655("bulletclient", "core/bullet_skybox"))
         .withBlend(BlendFunction.TRANSLUCENT)
         .build();
   }

   private record bfxqezogxjgsojjjzvw(String style, int seed) {
   }

   private record bkctflqpmnptkckehdv(com.bulletclient.client.util.sky.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw recipe, int[] pixels) {
   }
}
