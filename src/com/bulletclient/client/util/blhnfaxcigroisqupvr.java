package com.bulletclient.client.util;

import com.bulletclient.client.ui.StreamProofOverlay;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_6367;
import net.minecraft.class_811;
import org.joml.Matrix4f;

public final class blhnfaxcigroisqupvr {
   private static final class_310 bbunwbwezobygvrrasd = class_310.method_1551();
   private static final biqfthtworrceqtofua bsupxkgtvurmolgkqbe = new biqfthtworrceqtofua();
   private static final ByteBuffer bfoskfmqodinmpasoxb = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());
   private static class_6367 bqasbwqhxbspfkniufe;
   private static class_6367 bnbeozqsiialcjfsvzg;
   private static GpuBuffer bwsrbkspmhrhcoqchve;
   private static GpuTexture bkhfhgoeerdahjzdbse;
   private static GpuTexture byqctmipmomgcpoeemh;
   private static GpuTexture bihwcsiybusuippjevx;
   private static GpuTextureView bhdonaramkacnvdwyjl;
   private static GpuTextureView bwumhdjtiqqecacsefa;
   private static GpuTextureView bwjdwwokqdspqbolrlg;
   private static final bspmfqgmspmbgjdultg bwmmzwejuevuhbjedth = new bspmfqgmspmbgjdultg();
   private static final bxipsbvuiciyrsepwcy blnihhmbiuubpjzrbwp = new bxipsbvuiciyrsepwcy();
   private static final RenderPipeline bpmarpxmhaxuqvghnte = bqcfaccdiybvokrmmqz("hand_item_mask").withSampler("ColorSampler").build();
   private static final RenderPipeline bapghlodynlakptbtve = bqcfaccdiybvokrmmqz("hand_fire_mask").withShaderDefine("DEPTH_ONLY").withColorWrite(false).build();
   private static biqfthtworrceqtofua.bkctflqpmnptkckehdv bsxjdgznmnhzxqtiisy;
   private static boolean blqmvimkhbkpjztzxcb;
   private static boolean bnfnvdieenujjxugsat;
   private static boolean bwokxfydrtzvqmmejbu;
   private static boolean bnnbxlptexsfsflbycn;
   private static boolean bkjkoxfnyarnvpvnfvz;
   private static Object bqvfnbleutdmpguxhqn;
   private static Object bssjifcbliuubueddkh;
   private static Object owner;
   private static boolean bqofpuzhdpdntjxjstt;
   private static long btrilzmivmrjvvpcojo;

   private static Builder bqcfaccdiybvokrmmqz(String var0) {
      return bhvdvppnlbjgaonttre(var0, "hand_item_mask")
         .withSampler("DepthSampler")
         .withSampler("BeforeDepthSampler")
         .withUniform("MaskColor", class_10789.field_60031)
         .withoutBlend()
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(true);
   }

   private blhnfaxcigroisqupvr() {
   }

   public static void btkcgykkrdvacqewbvj() {
      baxjewxvdqenxvdizle.bciumsovdbasitjkamh();
      Matrix4f var0 = blnihhmbiuubpjzrbwp.bpvasqasunmfrxjnwuq();
      bqofpuzhdpdntjxjstt = false;
      bsxjdgznmnhzxqtiisy = null;
      bkjkoxfnyarnvpvnfvz = false;
      bnnbxlptexsfsflbycn = false;
      bwokxfydrtzvqmmejbu = false;
      bnfnvdieenujjxugsat = false;
      blqmvimkhbkpjztzxcb = false;
      bwmmzwejuevuhbjedth.bsnsgoscledcgljnroo(false);
      com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp var1 = com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp.borqdtoevdruvscsqcc();
      if (bqvfnbleutdmpguxhqn != bbunwbwezobygvrrasd.field_1687 || bssjifcbliuubueddkh != bbunwbwezobygvrrasd.method_1562() || owner != var1) {
         bekojfbgwtaepmklxhk();
      }

      bqvfnbleutdmpguxhqn = bbunwbwezobygvrrasd.field_1687;
      bssjifcbliuubueddkh = bbunwbwezobygvrrasd.method_1562();
      owner = var1;
      if (!active()) {
         bekojfbgwtaepmklxhk();
      } else {
         blnihhmbiuubpjzrbwp.bkctflqpmnptkckehdv(var0);
      }
   }

   public static void bfolkmlmaswzhopkuyo() {
      blnihhmbiuubpjzrbwp.bnosgvqqevubrhntidd();
   }

   public static void bqvfnbleutdmpguxhqn(int var0, int var1, float var2) {
      if (active()) {
         blnihhmbiuubpjzrbwp.brtrqdjaojhkiehriqq(var0, var1, var2);
      }
   }

   public static void bdhdpgrbgfntwequghh() {
      blnihhmbiuubpjzrbwp.bmypbhmhlryqeygrdgx();
   }

   private static boolean active() {
      com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp var0 = com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp.borqdtoevdruvscsqcc();
      return var0 != null
         && var0.blnkycjhotsdbmeggss()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bvdixwcecgjwapagaoh()
         && bbunwbwezobygvrrasd.field_1687 != null
         && bbunwbwezobygvrrasd.field_1724 != null
         && bbunwbwezobygvrrasd.field_1690.method_31044().method_31034()
         && !bbunwbwezobygvrrasd.field_1690.field_1842
         && !bbunwbwezobygvrrasd.field_1724.method_7325()
         && !bbunwbwezobygvrrasd.field_1724.method_6113();
   }

   public static void bbupygbcxfsdtbvfgdn() {
      if (!StreamProofOverlay.bavhimnlfcrmflefsyc()) {
         if (active()) {
            com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp var0 = com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp.borqdtoevdruvscsqcc();
            biqfthtworrceqtofua.bkctflqpmnptkckehdv var1 = var0.bsiexmagmqtrzfnlnvs();
            if (!var1.active()) {
               boqrucioiddyuiqfozi();
            } else {
               blqmvimkhbkpjztzxcb = var1.overlayActive();
               bnfnvdieenujjxugsat = var0.bjxisbcfjrojpkedwag();
               bwokxfydrtzvqmmejbu = var0.busjeufeepkgdzadmze();
               boolean var2 = var1.fire() != null;
               class_276 var3 = bbunwbwezobygvrrasd.method_1522();
               if (blsagclgmzaezhezdfp.bgpglwpfuqryfwhmwcz(var3.field_1482, var3.field_1481) && var3.method_30277() != null && var3.method_30278() != null) {
                  try {
                     class_6367 var4 = bqasbwqhxbspfkniufe != null ? bqasbwqhxbspfkniufe : bnbeozqsiialcjfsvzg;
                     if (var4 != null && (var4.field_1482 != var3.field_1482 || var4.field_1481 != var3.field_1481)) {
                        boqrucioiddyuiqfozi();
                     }

                     if (bqasbwqhxbspfkniufe == null && blqmvimkhbkpjztzxcb) {
                        bqasbwqhxbspfkniufe = new class_6367("Bullet hand silhouette", var3.field_1482, var3.field_1481, false);
                     }

                     GpuDevice var5 = RenderSystem.getDevice();
                     CommandEncoder var6 = var5.createCommandEncoder();
                     if (byqctmipmomgcpoeemh == null && blqmvimkhbkpjztzxcb) {
                        byqctmipmomgcpoeemh = var5.createTexture(
                           "Bullet held-item depth", 12, var3.method_30278().getFormat(), var3.field_1482, var3.field_1481, 1, 1
                        );
                        bwumhdjtiqqecacsefa = var5.createTextureView(byqctmipmomgcpoeemh);
                     }

                     if (blqmvimkhbkpjztzxcb) {
                        var6.clearColorTexture(bqasbwqhxbspfkniufe.method_30277(), 0);
                        var6.clearDepthTexture(byqctmipmomgcpoeemh, 1.0);
                     } else {
                        bngbbpcwkggdtzjisaf();
                     }

                     if (var2 && bihwcsiybusuippjevx == null) {
                        bnbeozqsiialcjfsvzg = new class_6367("Bullet fire silhouette", var3.field_1482, var3.field_1481, false);
                        bihwcsiybusuippjevx = var5.createTexture(
                           "Bullet fire item depth", 12, var3.method_30278().getFormat(), var3.field_1482, var3.field_1481, 1, 1
                        );
                        bwjdwwokqdspqbolrlg = var5.createTextureView(bihwcsiybusuippjevx);
                     }

                     if (var2) {
                        var6.clearDepthTexture(bihwcsiybusuippjevx, 1.0);
                     } else {
                        bcjwfvcbcrxzwmrdyad();
                     }

                     bsxjdgznmnhzxqtiisy = var1;
                     bwmmzwejuevuhbjedth.bsnsgoscledcgljnroo(true);
                     blsagclgmzaezhezdfp.bkctflqpmnptkckehdv var7 = var1.material();
                     baxjewxvdqenxvdizle.bkctflqpmnptkckehdv(var3, var7.style() == blsagclgmzaezhezdfp.benumylyzzmtucdkghr.CAUSTIC && var7.fill() > 0.001F);
                     bqofpuzhdpdntjxjstt = true;
                  } catch (RuntimeException var8) {
                     benumylyzzmtucdkghr(var8);
                  }
               }
            }
         }
      }
   }

   public static boolean bekucnyettjfcaftlsb() {
      return bqofpuzhdpdntjxjstt && active();
   }

   public static void bkctflqpmnptkckehdv(class_1309 var0, class_1799 var1, class_811 var2, class_4587 var3) {
      if (bekucnyettjfcaftlsb() && bsxjdgznmnhzxqtiisy != null) {
         if (bwmmzwejuevuhbjedth.bvvjsfohvxmiundfxqx(
            var0 == bbunwbwezobygvrrasd.field_1724, !var1.method_7960(), bkctflqpmnptkckehdv(var2), bnnbxlptexsfsflbycn
         )) {
            if (bwokxfydrtzvqmmejbu) {
               if (blqmvimkhbkpjztzxcb
                  && var2 == (bbunwbwezobygvrrasd.field_1724.method_6068() == class_1306.field_6183 ? class_811.field_4322 : class_811.field_4321)) {
                  blnihhmbiuubpjzrbwp.benumylyzzmtucdkghr(RenderSystem.getModelViewStack(), var3 == null ? null : var3.method_23760().method_23761());
               }

               if (blqmvimkhbkpjztzxcb || bsxjdgznmnhzxqtiisy.fire() != null) {
                  bzqzuliprrpmgezajzh();
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_1309 var0, class_1799 var1, class_811 var2) {
      if (bekucnyettjfcaftlsb() && bsxjdgznmnhzxqtiisy != null) {
         if (bwmmzwejuevuhbjedth.bsxubcxqdnuuobulofm(
            var0 == bbunwbwezobygvrrasd.field_1724, !var1.method_7960(), bkctflqpmnptkckehdv(var2), bnnbxlptexsfsflbycn
         )) {
            if (bwokxfydrtzvqmmejbu) {
               bupjcdexpmkvgzzrtxp(blqmvimkhbkpjztzxcb, bsxjdgznmnhzxqtiisy.fire() != null);
            }
         }
      }
   }

   public static boolean bkirhobnllvmhzdjejn() {
      return bekucnyettjfcaftlsb() && bsxjdgznmnhzxqtiisy != null && bnfnvdieenujjxugsat && !bnnbxlptexsfsflbycn ? bzqzuliprrpmgezajzh() : false;
   }

   public static void bsvyacvxyckcihquccn() {
      if (bekucnyettjfcaftlsb() && bsxjdgznmnhzxqtiisy != null && !bnnbxlptexsfsflbycn) {
         bupjcdexpmkvgzzrtxp(blqmvimkhbkpjztzxcb, bsxjdgznmnhzxqtiisy.fire() != null);
      }
   }

   public static boolean beybycpfvondznhayja() {
      return bekucnyettjfcaftlsb()
         && bwokxfydrtzvqmmejbu
         && (blqmvimkhbkpjztzxcb || bsxjdgznmnhzxqtiisy.fire() != null)
         && !bnnbxlptexsfsflbycn
         && bzqzuliprrpmgezajzh();
   }

   public static void bjcbpyfwlykhumdxbqq() {
      if (bekucnyettjfcaftlsb()) {
         bupjcdexpmkvgzzrtxp(blqmvimkhbkpjztzxcb, bsxjdgznmnhzxqtiisy.fire() != null);
      }
   }

   private static boolean bzqzuliprrpmgezajzh() {
      bnnbxlptexsfsflbycn = true;

      boolean var1;
      try {
         bbyiqwbfdpqqhocmfbq();
         class_276 var0 = bbunwbwezobygvrrasd.method_1522();
         if (bkhfhgoeerdahjzdbse == null) {
            bkhfhgoeerdahjzdbse = RenderSystem.getDevice()
               .createTexture("Bullet pre-hand draw depth", 5, var0.method_30278().getFormat(), var0.field_1482, var0.field_1481, 1, 1);
            bhdonaramkacnvdwyjl = RenderSystem.getDevice().createTextureView(bkhfhgoeerdahjzdbse);
         }

         RenderSystem.getDevice()
            .createCommandEncoder()
            .copyTextureToTexture(var0.method_30278(), bkhfhgoeerdahjzdbse, 0, 0, 0, 0, 0, var0.field_1482, var0.field_1481);
         return true;
      } catch (RuntimeException var5) {
         benumylyzzmtucdkghr(var5);
         var1 = false;
      } finally {
         bnnbxlptexsfsflbycn = false;
      }

      return var1;
   }

   private static void bupjcdexpmkvgzzrtxp(boolean var0, boolean var1) {
      if (var0 || var1) {
         bnnbxlptexsfsflbycn = true;

         try {
            bbyiqwbfdpqqhocmfbq();
            if (bhdonaramkacnvdwyjl != null && bsxjdgznmnhzxqtiisy != null) {
               CommandEncoder var2 = RenderSystem.getDevice().createCommandEncoder();
               bkctflqpmnptkckehdv(var2);
               class_276 var3 = bbunwbwezobygvrrasd.method_1522();
               if (var0) {
                  bkctflqpmnptkckehdv(var2, var3, bhdonaramkacnvdwyjl, bqasbwqhxbspfkniufe, bwumhdjtiqqecacsefa, bpmarpxmhaxuqvghnte);
               }

               if (var1) {
                  bkctflqpmnptkckehdv(var2, var3, bhdonaramkacnvdwyjl, bnbeozqsiialcjfsvzg, bwjdwwokqdspqbolrlg, bapghlodynlakptbtve);
                  bkjkoxfnyarnvpvnfvz = true;
               }

               return;
            }
         } catch (RuntimeException var7) {
            benumylyzzmtucdkghr(var7);
            return;
         } finally {
            bnnbxlptexsfsflbycn = false;
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(class_811 var0) {
      return var0 == class_811.field_4321 || var0 == class_811.field_4322;
   }

   private static void bkctflqpmnptkckehdv(CommandEncoder var0, class_276 var1, GpuTextureView var2, class_276 var3, GpuTextureView var4, RenderPipeline var5) {
      class_12137 var6 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      RenderPass var7 = var0.createRenderPass(
         () -> "Bullet original-RGB item mask union", var3.method_71639(), OptionalInt.empty(), var4, OptionalDouble.empty()
      );

      try {
         var7.setPipeline(var5);
         var7.disableScissor();
         var7.setUniform("MaskColor", bwsrbkspmhrhcoqchve);
         var7.bindTexture("DepthSampler", var1.method_71640(), var6);
         var7.bindTexture("BeforeDepthSampler", var2, var6);
         if (var5 == bpmarpxmhaxuqvghnte) {
            var7.bindTexture("ColorSampler", var1.method_71639(), var6);
         }

         var7.draw(0, 3);
      } catch (Throwable var11) {
         if (var7 != null) {
            try {
               var7.close();
            } catch (Throwable var10) {
               var11.addSuppressed(var10);
            }
         }

         throw var11;
      }

      if (var7 != null) {
         var7.close();
      }
   }

   private static void bbyiqwbfdpqqhocmfbq() {
      bbunwbwezobygvrrasd.field_1773.method_72911().method_73002();
      bbunwbwezobygvrrasd.method_22940().method_23000().method_22993();
   }

   private static void bkctflqpmnptkckehdv(CommandEncoder var0) {
      if (bwsrbkspmhrhcoqchve == null) {
         bwsrbkspmhrhcoqchve = RenderSystem.getDevice().createBuffer(() -> "Bullet hand mask color", 136, 16L);
      }

      bfoskfmqodinmpasoxb.clear();
      bfoskfmqodinmpasoxb.putFloat(0.0F).putFloat(0.0F).putFloat(0.0F).putFloat(1.0F).flip();
      var0.writeToBuffer(bwsrbkspmhrhcoqchve.slice(), bfoskfmqodinmpasoxb);
   }

   public static void bxwtabnilkrvlnaayia() {
      if (!bekucnyettjfcaftlsb()) {
         bqofpuzhdpdntjxjstt = false;
      } else {
         bqofpuzhdpdntjxjstt = false;
         class_276 var0 = bbunwbwezobygvrrasd.method_1522();

         try {
            if (!bkjkoxfnyarnvpvnfvz && !blqmvimkhbkpjztzxcb) {
               return;
            }

            class_276 var1 = StreamProofOverlay.buyqnnfipfccvsmjvwp(bbunwbwezobygvrrasd);
            if (var1 == null) {
               return;
            }

            GpuTextureView var2 = var0.method_71640();
            GpuTextureView var3 = baxjewxvdqenxvdizle.bgfnbmapexybopiwsny(var0.field_1482, var0.field_1481);
            bsupxkgtvurmolgkqbe.bkctflqpmnptkckehdv(
               var1.method_71639(),
               bqasbwqhxbspfkniufe,
               bwumhdjtiqqecacsefa,
               var2,
               bkjkoxfnyarnvpvnfvz ? bwjdwwokqdspqbolrlg : null,
               var3,
               bsxjdgznmnhzxqtiisy,
               blnihhmbiuubpjzrbwp.bilhlffldbesjtpcsue(),
               blnihhmbiuubpjzrbwp.centerY(),
               1.0F
            );
         } catch (RuntimeException var4) {
            benumylyzzmtucdkghr(var4);
         }
      }
   }

   public static void bekojfbgwtaepmklxhk() {
      bqofpuzhdpdntjxjstt = false;
      owner = null;
      bssjifcbliuubueddkh = null;
      bqvfnbleutdmpguxhqn = null;
      bsxjdgznmnhzxqtiisy = null;
      bkjkoxfnyarnvpvnfvz = false;
      bnnbxlptexsfsflbycn = false;
      bwokxfydrtzvqmmejbu = false;
      bnfnvdieenujjxugsat = false;
      blqmvimkhbkpjztzxcb = false;
      bwmmzwejuevuhbjedth.bsnsgoscledcgljnroo(false);
      blnihhmbiuubpjzrbwp.bobwzwehhhdsnmvhjhg();
      boqrucioiddyuiqfozi();
   }

   private static void boqrucioiddyuiqfozi() {
      if (bwsrbkspmhrhcoqchve != null) {
         bwsrbkspmhrhcoqchve.close();
      }

      bwsrbkspmhrhcoqchve = null;
      bngbbpcwkggdtzjisaf();
      bqkejvyjmkxyzszfwlm();
      bcjwfvcbcrxzwmrdyad();
      bsupxkgtvurmolgkqbe.close();
      baxjewxvdqenxvdizle.bekojfbgwtaepmklxhk();
   }

   private static void bngbbpcwkggdtzjisaf() {
      if (bqasbwqhxbspfkniufe != null) {
         bqasbwqhxbspfkniufe.method_1238();
      }

      if (bwumhdjtiqqecacsefa != null) {
         bwumhdjtiqqecacsefa.close();
      }

      if (byqctmipmomgcpoeemh != null) {
         byqctmipmomgcpoeemh.close();
      }

      bqasbwqhxbspfkniufe = null;
      bwumhdjtiqqecacsefa = null;
      byqctmipmomgcpoeemh = null;
   }

   private static void bcjwfvcbcrxzwmrdyad() {
      if (bnbeozqsiialcjfsvzg != null) {
         bnbeozqsiialcjfsvzg.method_1238();
      }

      if (bwjdwwokqdspqbolrlg != null) {
         bwjdwwokqdspqbolrlg.close();
      }

      if (bihwcsiybusuippjevx != null) {
         bihwcsiybusuippjevx.close();
      }

      bnbeozqsiialcjfsvzg = null;
      bwjdwwokqdspqbolrlg = null;
      bihwcsiybusuippjevx = null;
   }

   private static void bqkejvyjmkxyzszfwlm() {
      if (bhdonaramkacnvdwyjl != null) {
         bhdonaramkacnvdwyjl.close();
      }

      if (bkhfhgoeerdahjzdbse != null) {
         bkhfhgoeerdahjzdbse.close();
      }

      bhdonaramkacnvdwyjl = null;
      bkhfhgoeerdahjzdbse = null;
   }

   private static Builder bhvdvppnlbjgaonttre(String var0, String var1) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(class_2960.method_60655("bulletclient", var0))
         .withVertexShader(class_2960.method_60655("bulletclient", "core/hand_shaders"))
         .withFragmentShader(class_2960.method_60655("bulletclient", "core/" + var1))
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withoutBlend()
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false);
   }

   private static void benumylyzzmtucdkghr(RuntimeException var0) {
      bekojfbgwtaepmklxhk();
      com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp var1 = com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp.borqdtoevdruvscsqcc();
      if (var1 != null && var1.blnkycjhotsdbmeggss()) {
         var1.setEnabled(false);
      }

      long var2 = System.nanoTime();
      if (btrilzmivmrjvvpcojo == 0L || var2 - btrilzmivmrjvvpcojo >= 30000000000L) {
         btrilzmivmrjvvpcojo = var2;
         bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] HandShaders stopped: " + var0.getMessage());
         if (bbunwbwezobygvrrasd.field_1724 != null) {
            bbunwbwezobygvrrasd.field_1724.method_7353(class_2561.method_43470("HandShaders: rendering unavailable; effect disabled."), false);
         }
      }
   }
}
