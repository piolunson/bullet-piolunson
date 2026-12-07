package com.bulletclient.client.util.sky;

import com.bulletclient.client.ui.StreamProofOverlay;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bmyfemfxfasanleibfs;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Random;
import net.minecraft.class_10789;
import net.minecraft.class_12206;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;

public final class bzkstwxwvmfnbzwwxya {
   private static final class_310 bgagbooqjbalouggxia = class_310.method_1551();
   private static final class_2960 bnrggxuxiomrjhiekql = class_2960.method_60655("bulletclient", "textures/reference/fog_noise.png");
   private static final BlendFunction bfdtpuwlqoppqqjcdnw = new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA);
   private static final RenderPipeline bllsruhhlkteeaqaxga = bkctflqpmnptkckehdv("wet_world", "WetWorldData", 2, null);
   private static final RenderPipeline bygwjjemwlfkwvlfpek = bkctflqpmnptkckehdv("saturation", "IsolationData", 1, null);
   private static final RenderPipeline bbuoestgyjyqsenjagq = bkctflqpmnptkckehdv("rain_screen", "RainScreenData", 3, null);
   private static final RenderPipeline blkvvuftlbrccxcfeda = bkctflqpmnptkckehdv("volumetric_fog", "LayeredFogData", 2, bfdtpuwlqoppqqjcdnw);
   private static final RenderPipeline bynlyaupcjzujpzyowo = bkctflqpmnptkckehdv("volumetric_fog_tent", "FogTentData", 1, bfdtpuwlqoppqqjcdnw);
   private static final RenderPipeline bwisqlulosgnzcyplik = RenderPipeline.builder(new Snippet[0])
      .withLocation(balanpoilkqqzfqcwkg("rain_particles"))
      .withVertexShader(balanpoilkqqzfqcwkg("core/world_ambient_particles"))
      .withFragmentShader(balanpoilkqqzfqcwkg("core/world_ambient_particles"))
      .withUniform("RainParticleData", class_10789.field_60031)
      .withSampler("Sampler0")
      .withVertexFormat(class_290.field_1575, class_5596.field_27379)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private static final ByteBuffer btagfudrhswrjwcdbfc = ByteBuffer.allocateDirect(224).order(ByteOrder.nativeOrder());
   private static final btktsyzjpevueiiqpxe bbpiehoghxcskvwyqcf = new btktsyzjpevueiiqpxe();
   private static final bobwzwehhhdsnmvhjhg bxqeiioaefrpyonjuwa = new bobwzwehhhdsnmvhjhg();
   private static class_276 bwwvfwgtdjrhckvzhgj;
   private static class_276 bvluqqialybsvjutgjl;
   private static class_276 bxixeyitbdhfjsaepkd;
   private static GpuBuffer blxvbdfcgyipiszdjqv;
   private static GpuBuffer bbbmxganiwazphkgshb;
   private static GpuBuffer bhnvuqpjpgpeebgswpk;
   private static GpuBuffer bophqtkwfpwutqzuyfo;
   private static GpuBuffer buotphhifaahxewhvah;
   private static GpuBuffer bjihbhicnxndtzigbba;
   private static GpuBuffer bqbttgcmrwsbgxmdsfn;
   private static int bafyqevyvvoluhpaivk;
   private static Matrix4f bjlipwsdhmnfcoifxjz;
   private static Matrix4f bdgztkmhrxpovwwfbla;
   private static class_243 bzckptsmsgfcsijtdsv;
   private static Quaternionf blcqmayulstjvaqvlvg;
   private static int bqbnrhexbuexumbwlzt;
   private static int bnwcuwszzinqvklrtoy;
   private static float btaxhzggtrixodmmmja;
   private static boolean bvbljbiexsurmnyszwx;
   private static WeakReference<Object> brmiooxxhzrfqhviakx = new WeakReference(null);
   private static boolean biaviiwtgoijvvgbjdx;
   private static long beayppqrdummielevyn;
   private static long bomuhlfejbxbwcvikan;
   private static float bnpturuksjuqolyffhj;
   private static float bfzrvtieshkzyvzgmwd;
   private static boolean bkatlkukihctxorpxms;

   private bzkstwxwvmfnbzwwxya() {
   }

   private static class_2960 balanpoilkqqzfqcwkg(String var0) {
      return class_2960.method_60655("bulletclient", var0);
   }

   private static RenderPipeline bkctflqpmnptkckehdv(String var0, String var1, int var2, BlendFunction var3) {
      Builder var4 = RenderPipeline.builder(new Snippet[0])
         .withLocation(balanpoilkqqzfqcwkg("world_" + var0))
         .withVertexShader(balanpoilkqqzfqcwkg("core/reference_fullscreen"))
         .withFragmentShader(balanpoilkqqzfqcwkg("core/world_" + var0))
         .withUniform(var1, class_10789.field_60031)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false);

      for (int var5 = 0; var5 < var2; var5++) {
         var4.withSampler("Sampler" + var5);
      }

      if (var3 == null) {
         var4.withoutBlend();
      } else {
         var4.withBlend(var3);
      }

      return var4.build();
   }

   public static void benumylyzzmtucdkghr(class_4184 var0, Matrix4f var1, Matrix4f var2) {
      bdgztkmhrxpovwwfbla = null;
      bjlipwsdhmnfcoifxjz = null;
      if (StreamProofOverlay.bgzxtxglarkaevurudn()) {
         boolean var3 = StreamProofOverlay.burxgnnbjxvqlsgnfix();
         if (var3 != biaviiwtgoijvvgbjdx) {
            biaviiwtgoijvvgbjdx = var3;
            brmiooxxhzrfqhviakx = new WeakReference(null);
         }

         bvgzgwrclrwtmyyzdmz var4 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bgdshvvloldoadaocef();
         if (var4 != null && bgagbooqjbalouggxia.field_1687 != null) {
            bhchzcpptyvoksmewkr.tick();
            bvbljbiexsurmnyszwx = var0.method_19334() == class_5636.field_27888;
            if (var4.bqwfievaivoauwbraac.bmwcsftxhkayxvxszyk()
               || var4.bilykpmnthpbnpnzril.bmwcsftxhkayxvxszyk()
               || bvbljbiexsurmnyszwx && (var4.bcgzaxjetjshbnbbywe.bmwcsftxhkayxvxszyk() || var4.baiksqetqtvrdhiujfx.bmwcsftxhkayxvxszyk())
               || StreamProofOverlay.burxgnnbjxvqlsgnfix() && bssjifcbliuubueddkh.bkhqqweieypocfevtjh() != null) {
               if (brmiooxxhzrfqhviakx.get() != bgagbooqjbalouggxia.field_1687) {
                  Matrix4f var5 = new Matrix4f(var2).mul(var1);
                  if (var5.isFinite() && !(Math.abs(var5.determinant()) < 1.0E-10F)) {
                     bdgztkmhrxpovwwfbla = new Matrix4f(var5).invert();
                     if (!bdgztkmhrxpovwwfbla.isFinite()) {
                        bdgztkmhrxpovwwfbla = null;
                     } else {
                        bjlipwsdhmnfcoifxjz = var5;
                        bzckptsmsgfcsijtdsv = var0.method_71156();
                        blcqmayulstjvaqvlvg = new Quaternionf(var0.method_23767());
                        bqbnrhexbuexumbwlzt = (Integer)var0.method_75756().method_75689(class_12206.field_63746, 1.0F);
                        btaxhzggtrixodmmmja = (Float)var0.method_75756().method_75689(class_12206.field_64340, 1.0F) * (float) Math.PI / 180.0F;
                        bnwcuwszzinqvklrtoy = (Integer)bgagbooqjbalouggxia.field_1687.method_75728().method_75695(class_12206.field_63742, bzckptsmsgfcsijtdsv);
                     }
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

   public static void bpiloaylvflochsztxh() {
      if (StreamProofOverlay.bgzxtxglarkaevurudn()) {
         bvgzgwrclrwtmyyzdmz var0 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bgdshvvloldoadaocef();
         if (var0 != null && bdgztkmhrxpovwwfbla != null && bgagbooqjbalouggxia.field_1687 != null) {
            class_276 var1 = bgagbooqjbalouggxia.method_1522();
            if (var1.field_1482 >= 1 && var1.field_1481 >= 1 && var1.method_30277() != null && var1.method_71640() != null) {
               try {
                  CommandEncoder var2 = RenderSystem.getDevice().createCommandEncoder();
                  boolean var19 = var0.bcgzaxjetjshbnbbywe.bmwcsftxhkayxvxszyk() && bvbljbiexsurmnyszwx;
                  boolean var4 = var0.baiksqetqtvrdhiujfx.bmwcsftxhkayxvxszyk() && bvbljbiexsurmnyszwx;
                  class_276 var5 = var1;
                  boolean var6 = com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bixdjmcqmjqfaeqceiz();
                  boolean var7 = var0.bqwfievaivoauwbraac.bmwcsftxhkayxvxszyk();
                  boolean var8 = var0.bilykpmnthpbnpnzril.bmwcsftxhkayxvxszyk();
                  boolean var9 = var19 && (var0.bhcgvkwyexvofllzykw.bhjfvyxsgudcgswdbor() > 0.0 || var0.bvowruvuiyiphrqzxiz.bhjfvyxsgudcgswdbor() > 0.0);
                  bssjifcbliuubueddkh.bkctflqpmnptkckehdv var10 = StreamProofOverlay.burxgnnbjxvqlsgnfix() ? bssjifcbliuubueddkh.bkhqqweieypocfevtjh() : null;
                  if (var10 != null) {
                     class_276 var11 = bkctflqpmnptkckehdv(var1, var1);
                     bxqeiioaefrpyonjuwa.bkctflqpmnptkckehdv(bgagbooqjbalouggxia, var2, var1, var11, bdgztkmhrxpovwwfbla, bzckptsmsgfcsijtdsv, var10);
                     var5 = var11;
                  } else {
                     bxqeiioaefrpyonjuwa.close();
                  }

                  if (!var7 && !var8 && !var9 && var10 == null) {
                     btudkajmnxdijousorb();
                  }

                  float var20 = (float)(System.currentTimeMillis() % 3600000L) / 1000.0F;
                  if (var7) {
                     class_276 var12 = bkctflqpmnptkckehdv(var1, var5);
                     if (blxvbdfcgyipiszdjqv == null) {
                        blxvbdfcgyipiszdjqv = bowcxqfcmiqxuqqpbbc("Wet surfaces", 224);
                     }

                     bftnhtyrririhlmzfns(224);
                     bjlipwsdhmnfcoifxjz.get(0, btagfudrhswrjwcdbfc);
                     bdgztkmhrxpovwwfbla.get(64, btagfudrhswrjwcdbfc);
                     bkctflqpmnptkckehdv(128, bzckptsmsgfcsijtdsv);
                     bogltrkimytylbnqqve(144, bqbnrhexbuexumbwlzt);
                     float var13 = btaxhzggtrixodmmmja;
                     btagfudrhswrjwcdbfc.putFloat(160, -((float)Math.sin(var13))).putFloat(164, (float)Math.cos(var13));
                     btagfudrhswrjwcdbfc.putFloat(176, (float)var0.btkymljfsnswfiemhwh.bhjfvyxsgudcgswdbor() / 100.0F)
                        .putFloat(180, (float)var0.brkyqbiqsjmkhzgtgaf.bhjfvyxsgudcgswdbor() / 100.0F)
                        .putFloat(184, (float)var0.bjbctdzktzotjjyieou.bhjfvyxsgudcgswdbor() / 100.0F)
                        .putFloat(188, bgagbooqjbalouggxia.field_1687.method_8597().comp_642() ? 0.45F : 0.0F)
                        .putFloat(
                           192,
                           !var6 && !var0.bwhaoueorhcjptdjipw.bzasaihdbjxonxhsoky("Low")
                              ? (var0.bwhaoueorhcjptdjipw.bzasaihdbjxonxhsoky("High") ? 40.0F : 24.0F)
                              : 14.0F
                        )
                        .putFloat(196, 0.98F)
                        .putFloat(200, 24.0F)
                        .putFloat(204, 1.0F)
                        .putFloat(208, var20);
                     bkctflqpmnptkckehdv(var2, blxvbdfcgyipiszdjqv, 224);
                     bkctflqpmnptkckehdv(var2, bllsruhhlkteeaqaxga, "WetWorldData", blxvbdfcgyipiszdjqv, var12, var5.method_71639(), var1.method_71640(), null);
                     var5 = var12;
                  }

                  if (var8) {
                     class_276 var21 = bkctflqpmnptkckehdv(var1, var5);
                     if (bbbmxganiwazphkgshb == null) {
                        bbbmxganiwazphkgshb = bowcxqfcmiqxuqqpbbc("Color isolation", 48);
                     }

                     bftnhtyrririhlmzfns(48);
                     btagfudrhswrjwcdbfc.putFloat(0, 1.0F);
                     bogltrkimytylbnqqve(16, bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr(var0.bhynyewmqnsbzsuffkh));
                     float var24 = var0.bsswktxciakungsieys.bzasaihdbjxonxhsoky("Strict")
                        ? 0.15F
                        : (
                           var0.bsswktxciakungsieys.bzasaihdbjxonxhsoky("Loose")
                              ? 0.85F
                              : (var0.bsswktxciakungsieys.bzasaihdbjxonxhsoky("Custom") ? (float)var0.bdwmxysnpyemiihhiae.bhjfvyxsgudcgswdbor() / 100.0F : 0.5F)
                        );
                     btagfudrhswrjwcdbfc.putFloat(32, (8.0F + 47.0F * var24) / 360.0F)
                        .putFloat(36, 0.55F - 0.43F * var24)
                        .putFloat(40, 0.45F - 0.37F * var24)
                        .putFloat(44, (float)var0.bgtimmkrmhwgebeuswu.bhjfvyxsgudcgswdbor() / 100.0F);
                     bkctflqpmnptkckehdv(var2, bbbmxganiwazphkgshb, 48);
                     bkctflqpmnptkckehdv(var2, bygwjjemwlfkwvlfpek, "IsolationData", bbbmxganiwazphkgshb, var21, var5.method_71639(), null, null);
                     var5 = var21;
                  }

                  if (var19) {
                     bbpiehoghxcskvwyqcf.benumylyzzmtucdkghr(bgagbooqjbalouggxia, bzckptsmsgfcsijtdsv);
                     bkctflqpmnptkckehdv(var2, var5, var1, var0, var20, var6);
                     if (var9) {
                        class_276 var22 = bkctflqpmnptkckehdv(var1, var5);
                        if (bjihbhicnxndtzigbba == null) {
                           bjihbhicnxndtzigbba = bowcxqfcmiqxuqqpbbc("Rain screen", 144);
                        }

                        bftnhtyrririhlmzfns(144);
                        bdgztkmhrxpovwwfbla.get(0, btagfudrhswrjwcdbfc);
                        bkctflqpmnptkckehdv(64, bzckptsmsgfcsijtdsv);
                        bogltrkimytylbnqqve(80, 11715798);
                        btagfudrhswrjwcdbfc.putFloat(96, var20)
                           .putFloat(100, (float)var0.bhcgvkwyexvofllzykw.bhjfvyxsgudcgswdbor() / 100.0F * exposure())
                           .putFloat(104, (float)var0.bvowruvuiyiphrqzxiz.bhjfvyxsgudcgswdbor() / 100.0F)
                           .putFloat(108, (float)var1.field_1482 / var1.field_1481);
                        bbpiehoghxcskvwyqcf.bfxqezogxjgsojjjzvw(btagfudrhswrjwcdbfc, 112);
                        btagfudrhswrjwcdbfc.putFloat(128, 192.0F);
                        bkctflqpmnptkckehdv(var2, bjihbhicnxndtzigbba, 144);
                        bkctflqpmnptkckehdv(
                           var2,
                           bbuoestgyjyqsenjagq,
                           "RainScreenData",
                           bjihbhicnxndtzigbba,
                           var22,
                           var5.method_71639(),
                           var1.method_71640(),
                           bbpiehoghxcskvwyqcf.bylvongaelxygqxdqtu()
                        );
                        var5 = var22;
                     }
                  } else {
                     bbpiehoghxcskvwyqcf.close();
                     bugshoelscitwxdfbpm();
                     bfzrvtieshkzyvzgmwd = 0.0F;
                     bnpturuksjuqolyffhj = 0.0F;
                     bkatlkukihctxorpxms = false;
                  }

                  if (!var4) {
                     if (bxixeyitbdhfjsaepkd != null) {
                        bxixeyitbdhfjsaepkd.method_1238();
                        bxixeyitbdhfjsaepkd = null;
                     }
                  } else {
                     boolean var23 = var6 || var0.berlwqaygtxogjfgmdd.bzasaihdbjxonxhsoky("Low");
                     if (bhnvuqpjpgpeebgswpk == null) {
                        bhnvuqpjpgpeebgswpk = bowcxqfcmiqxuqqpbbc("Layered fog", 144);
                     }

                     bftnhtyrririhlmzfns(144);
                     bdgztkmhrxpovwwfbla.get(0, btagfudrhswrjwcdbfc);
                     bkctflqpmnptkckehdv(
                        64,
                        new class_243(
                           bsyfbbcmziiejvzepzp(bzckptsmsgfcsijtdsv.field_1352, 1152.0),
                           bzckptsmsgfcsijtdsv.field_1351,
                           bsyfbbcmziiejvzepzp(bzckptsmsgfcsijtdsv.field_1350, 1152.0)
                        )
                     );
                     bogltrkimytylbnqqve(80, bkctflqpmnptkckehdv(var0));
                     btagfudrhswrjwcdbfc.putFloat(96, (float)bsyfbbcmziiejvzepzp(var20 * 0.0224, 288.0))
                        .putFloat(100, (float)bsyfbbcmziiejvzepzp(var20 * 0.0152, 288.0))
                        .putFloat(104, (float)bsyfbbcmziiejvzepzp(-var20 * 0.0091, 1152.0))
                        .putFloat(108, (float)bsyfbbcmziiejvzepzp(var20 * 0.0134, 1152.0))
                        .putFloat(112, (float)var0.bagojxszshyetzturgt.bhjfvyxsgudcgswdbor() / 100.0F * 0.07F)
                        .putFloat(116, (float)var0.btauflvevciorsmykhp.bhjfvyxsgudcgswdbor())
                        .putFloat(120, (float)var0.bjqaoyyhotuthocjbva.bhjfvyxsgudcgswdbor())
                        .putFloat(124, Math.min(160, bgagbooqjbalouggxia.field_1690.method_38521() * 16))
                        .putFloat(128, 0.75F - (float)var0.bawlyyjgshqcxufxdva.bhjfvyxsgudcgswdbor() / 100.0F * 0.55F)
                        .putFloat(132, 0.0034722222F)
                        .putFloat(136, var23 ? 5.0F : 3.5F);
                     bkctflqpmnptkckehdv(var2, bhnvuqpjpgpeebgswpk, 144);
                     GpuTextureView var25 = bgagbooqjbalouggxia.method_1531().method_4619(bnrggxuxiomrjhiekql).method_71659();
                     if (var23) {
                        bkctflqpmnptkckehdv(var1);
                        var2.clearColorTexture(bxixeyitbdhfjsaepkd.method_30277(), 0);
                        bkctflqpmnptkckehdv(
                           var2, blkvvuftlbrccxcfeda, "LayeredFogData", bhnvuqpjpgpeebgswpk, bxixeyitbdhfjsaepkd, var1.method_71640(), var25, null
                        );
                        if (bophqtkwfpwutqzuyfo == null) {
                           bophqtkwfpwutqzuyfo = bowcxqfcmiqxuqqpbbc("Fog tent", 16);
                        }

                        bftnhtyrririhlmzfns(16);
                        btagfudrhswrjwcdbfc.putFloat(0, 1.0F / bxixeyitbdhfjsaepkd.field_1482).putFloat(4, 1.0F / bxixeyitbdhfjsaepkd.field_1481);
                        bkctflqpmnptkckehdv(var2, bophqtkwfpwutqzuyfo, 16);
                        bkctflqpmnptkckehdv(var2, bynlyaupcjzujpzyowo, "FogTentData", bophqtkwfpwutqzuyfo, var5, bxixeyitbdhfjsaepkd.method_71639(), null, null);
                     } else {
                        if (bxixeyitbdhfjsaepkd != null) {
                           bxixeyitbdhfjsaepkd.method_1238();
                           bxixeyitbdhfjsaepkd = null;
                        }

                        bkctflqpmnptkckehdv(var2, blkvvuftlbrccxcfeda, "LayeredFogData", bhnvuqpjpgpeebgswpk, var5, var1.method_71640(), var25, null);
                     }
                  }

                  if (var5 != var1) {
                     bkctflqpmnptkckehdv(var2, var5, var1);
                  }
               } catch (RuntimeException var17) {
                  close();
                  brmiooxxhzrfqhviakx = new WeakReference(bgagbooqjbalouggxia.field_1687);
                  long var3 = System.nanoTime();
                  if (beayppqrdummielevyn == 0L || var3 - beayppqrdummielevyn > 30000000000L) {
                     beayppqrdummielevyn = var3;
                     bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] World effects stopped: " + var17.getMessage());
                     if (bgagbooqjbalouggxia.field_1724 != null) {
                        bgagbooqjbalouggxia.field_1724.method_7353(class_2561.method_43470("World effects unavailable"), false);
                     }
                  }
               } finally {
                  bdgztkmhrxpovwwfbla = null;
                  bjlipwsdhmnfcoifxjz = null;
                  bzckptsmsgfcsijtdsv = null;
                  blcqmayulstjvaqvlvg = null;
               }
            }
         }
      }
   }

   private static float exposure() {
      boolean var0 = bgagbooqjbalouggxia.field_1687.method_8311(class_2338.method_49638(bzckptsmsgfcsijtdsv));
      long var1 = System.nanoTime();
      float var3 = bnpturuksjuqolyffhj + (bfzrvtieshkzyvzgmwd - bnpturuksjuqolyffhj) * Math.clamp((float)(var1 - bomuhlfejbxbwcvikan) / 3.5E8F, 0.0F, 1.0F);
      if (var0 != bkatlkukihctxorpxms) {
         bnpturuksjuqolyffhj = var3;
         bfzrvtieshkzyvzgmwd = var0 ? 1.0F : 0.0F;
         bomuhlfejbxbwcvikan = var1;
         bkatlkukihctxorpxms = var0;
      }

      return var3;
   }

   private static void bkctflqpmnptkckehdv(CommandEncoder var0, class_276 var1, class_276 var2, bvgzgwrclrwtmyyzdmz var3, float var4, boolean var5) {
      int var6 = Math.clamp(Math.round(4000.0F * (float)var3.bqaehenimwefgcaqlln.bhjfvyxsgudcgswdbor() / 100.0F), 400, 8000);
      if (var5) {
         var6 = Math.min(var6, 1600);
      }

      if (bqbttgcmrwsbgxmdsfn == null || bafyqevyvvoluhpaivk != var6) {
         bkctflqpmnptkckehdv(var0, var6);
      }

      if (buotphhifaahxewhvah == null) {
         buotphhifaahxewhvah = bowcxqfcmiqxuqqpbbc("Rain particles", 224);
      }

      bftnhtyrririhlmzfns(224);
      bbpiehoghxcskvwyqcf.bfxqezogxjgsojjjzvw(btagfudrhswrjwcdbfc, 0);
      btagfudrhswrjwcdbfc.putFloat(16, 192.0F);
      bjlipwsdhmnfcoifxjz.get(32, btagfudrhswrjwcdbfc);
      bkctflqpmnptkckehdv(96, bzckptsmsgfcsijtdsv);
      Vector3f var7 = new Vector3f(1.0F, 0.0F, 0.0F).rotate(blcqmayulstjvaqvlvg);
      Vector3f var8 = new Vector3f(0.0F, 1.0F, 0.0F).rotate(blcqmayulstjvaqvlvg);
      bkctflqpmnptkckehdv(112, new class_243(var7.x, var7.y, var7.z));
      bkctflqpmnptkckehdv(128, new class_243(var8.x, var8.y, var8.z));
      btagfudrhswrjwcdbfc.putFloat(148, -24.0F).putFloat(160, 42.0F).putFloat(164, 30.0F).putFloat(168, 42.0F);
      bogltrkimytylbnqqve(176, 11715798);
      btagfudrhswrjwcdbfc.putFloat(188, (float)var3.byvpgyoqmxutssxcimw.bhjfvyxsgudcgswdbor() / 100.0F)
         .putFloat(192, var4)
         .putFloat(196, 0.034F)
         .putFloat(200, 0.05F)
         .putFloat(204, 0.0F)
         .putFloat(208, 17.0F);
      bkctflqpmnptkckehdv(var0, buotphhifaahxewhvah, 224);
      RenderPass var9 = var0.createRenderPass(
         () -> "Bullet rain particles", var1.method_71639(), OptionalInt.empty(), var2.method_71640(), OptionalDouble.empty()
      );

      try {
         var9.setPipeline(bwisqlulosgnzcyplik);
         var9.disableScissor();
         var9.setUniform("RainParticleData", buotphhifaahxewhvah);
         var9.bindTexture("Sampler0", bbpiehoghxcskvwyqcf.bylvongaelxygqxdqtu(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
         var9.setVertexBuffer(0, bqbttgcmrwsbgxmdsfn);
         var9.draw(0, var6 * 6);
      } catch (Throwable var13) {
         if (var9 != null) {
            try {
               var9.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }
         }

         throw var13;
      }

      if (var9 != null) {
         var9.close();
      }
   }

   private static void bkctflqpmnptkckehdv(CommandEncoder var0, int var1) {
      bugshoelscitwxdfbpm();
      ByteBuffer var2 = MemoryUtil.memAlloc(var1 * 6 * 24).order(ByteOrder.nativeOrder());

      try {
         Random var3 = new Random(1592635409L);
         int[] var4 = new int[]{0, 1, 2, 0, 2, 3};
         float[] var5 = new float[]{0.0F, 0.0F, 1.0F, 1.0F};
         float[] var6 = new float[]{0.0F, 1.0F, 1.0F, 0.0F};

         for (int var7 = 0; var7 < var1; var7++) {
            float var8 = var3.nextFloat() * 42.0F;
            float var9 = var3.nextFloat() * 30.0F;
            float var10 = var3.nextFloat() * 42.0F;
            byte var11 = (byte)(var3.nextFloat() * 255.0F);
            byte var12 = (byte)(var3.nextFloat() * 255.0F);
            byte var13 = (byte)(var3.nextFloat() * 255.0F);
            byte var14 = (byte)(150.0F + var3.nextFloat() * 105.0F);

            for (int var18 : var4) {
               var2.putFloat(var8).putFloat(var9).putFloat(var10).putFloat(var5[var18]).putFloat(var6[var18]).put(var11).put(var12).put(var13).put(var14);
            }
         }

         var2.flip();
         bqbttgcmrwsbgxmdsfn = RenderSystem.getDevice().createBuffer(() -> "Bullet rain seed mesh", 40, var2.remaining());
         var0.writeToBuffer(bqbttgcmrwsbgxmdsfn.slice(), var2);
         bafyqevyvvoluhpaivk = var1;
      } finally {
         MemoryUtil.memFree(var2);
      }
   }

   private static int bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz var0) {
      if (var0.bbvdcxokswdnmqgufgv.bzasaihdbjxonxhsoky("Theme")) {
         return bxlrbwggitbjmynjyzm.accent();
      } else if (var0.bbvdcxokswdnmqgufgv.bzasaihdbjxonxhsoky("Custom")) {
         return bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr(var0.bjkmhqjxvzawbdzjvkk);
      } else {
         int var1 = bnwcuwszzinqvklrtoy;
         int var2 = var1 >> 16 & 0xFF;
         int var3 = var1 >> 8 & 0xFF;
         int var4 = var1 & 0xFF;
         return Math.round(var2 + (255 - var2) * 0.55F) << 16 | Math.round(var3 + (255 - var3) * 0.55F) << 8 | Math.round(var4 + (255 - var4) * 0.55F);
      }
   }

   private static double bsyfbbcmziiejvzepzp(double var0, double var2) {
      return var0 - Math.floor(var0 / var2) * var2;
   }

   private static void bkctflqpmnptkckehdv(int var0, class_243 var1) {
      btagfudrhswrjwcdbfc.putFloat(var0, (float)var1.field_1352).putFloat(var0 + 4, (float)var1.field_1351).putFloat(var0 + 8, (float)var1.field_1350);
   }

   private static void bogltrkimytylbnqqve(int var0, int var1) {
      btagfudrhswrjwcdbfc.putFloat(var0, (var1 >> 16 & 0xFF) / 255.0F)
         .putFloat(var0 + 4, (var1 >> 8 & 0xFF) / 255.0F)
         .putFloat(var0 + 8, (var1 & 0xFF) / 255.0F);
   }

   private static void bftnhtyrririhlmzfns(int var0) {
      btagfudrhswrjwcdbfc.clear();

      for (byte var1 = 0; var1 < var0; var1 += 4) {
         btagfudrhswrjwcdbfc.putInt(var1, 0);
      }
   }

   private static void bkctflqpmnptkckehdv(CommandEncoder var0, GpuBuffer var1, int var2) {
      btagfudrhswrjwcdbfc.position(0).limit(var2);
      var0.writeToBuffer(var1.slice(), btagfudrhswrjwcdbfc);
      btagfudrhswrjwcdbfc.clear();
   }

   private static GpuBuffer bowcxqfcmiqxuqqpbbc(String var0, int var1) {
      return RenderSystem.getDevice().createBuffer(() -> "Bullet " + var0, 136, var1);
   }

   private static void bkctflqpmnptkckehdv(
      CommandEncoder var0, RenderPipeline var1, String var2, GpuBuffer var3, class_276 var4, GpuTextureView var5, GpuTextureView var6, GpuTextureView var7
   ) {
      RenderPass var8 = var0.createRenderPass(() -> "Bullet world effect", var4.method_71639(), OptionalInt.empty());

      try {
         var8.setPipeline(var1);
         var8.disableScissor();
         var8.setUniform(var2, var3);
         var8.bindTexture("Sampler0", var5, RenderSystem.getSamplerCache().method_75294(var1 == blkvvuftlbrccxcfeda ? FilterMode.NEAREST : FilterMode.LINEAR));
         if (var6 != null) {
            var8.bindTexture(
               "Sampler1",
               var6,
               var1 == blkvvuftlbrccxcfeda
                  ? RenderSystem.getSamplerCache().method_75297(FilterMode.LINEAR)
                  : RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST)
            );
         }

         if (var7 != null) {
            var8.bindTexture("Sampler2", var7, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
         }

         var8.draw(0, 3);
      } catch (Throwable var12) {
         if (var8 != null) {
            try {
               var8.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (var8 != null) {
         var8.close();
      }
   }

   private static class_276 bkctflqpmnptkckehdv(class_276 var0, class_276 var1) {
      if (bwwvfwgtdjrhckvzhgj != null && (bwwvfwgtdjrhckvzhgj.field_1482 != var0.field_1482 || bwwvfwgtdjrhckvzhgj.field_1481 != var0.field_1481)) {
         btudkajmnxdijousorb();
      }

      if (bwwvfwgtdjrhckvzhgj == null) {
         bwwvfwgtdjrhckvzhgj = new class_6367("Bullet world A", var0.field_1482, var0.field_1481, false);
      }

      if (var1 != bwwvfwgtdjrhckvzhgj) {
         return bwwvfwgtdjrhckvzhgj;
      } else {
         if (bvluqqialybsvjutgjl == null) {
            bvluqqialybsvjutgjl = new class_6367("Bullet world B", var0.field_1482, var0.field_1481, false);
         }

         return bvluqqialybsvjutgjl;
      }
   }

   private static void bkctflqpmnptkckehdv(class_276 var0) {
      int var1 = Math.max(1, (var0.field_1482 + 1) / 2);
      int var2 = Math.max(1, (var0.field_1481 + 1) / 2);
      if (bxixeyitbdhfjsaepkd != null && (bxixeyitbdhfjsaepkd.field_1482 != var1 || bxixeyitbdhfjsaepkd.field_1481 != var2)) {
         bxixeyitbdhfjsaepkd.method_1238();
         bxixeyitbdhfjsaepkd = null;
      }

      if (bxixeyitbdhfjsaepkd == null) {
         bxixeyitbdhfjsaepkd = new class_6367("Bullet half fog", var1, var2, false);
      }
   }

   private static void bkctflqpmnptkckehdv(CommandEncoder var0, class_276 var1, class_276 var2) {
      var0.copyTextureToTexture(var1.method_30277(), var2.method_30277(), 0, 0, 0, 0, 0, var1.field_1482, var1.field_1481);
   }

   private static void btudkajmnxdijousorb() {
      if (bwwvfwgtdjrhckvzhgj != null) {
         bwwvfwgtdjrhckvzhgj.method_1238();
      }

      if (bvluqqialybsvjutgjl != null) {
         bvluqqialybsvjutgjl.method_1238();
      }

      bvluqqialybsvjutgjl = null;
      bwwvfwgtdjrhckvzhgj = null;
   }

   private static void bkhagsltmvswkivgema() {
      btudkajmnxdijousorb();
      if (bxixeyitbdhfjsaepkd != null) {
         bxixeyitbdhfjsaepkd.method_1238();
      }

      bxixeyitbdhfjsaepkd = null;
   }

   private static void bugshoelscitwxdfbpm() {
      if (bqbttgcmrwsbgxmdsfn != null) {
         bqbttgcmrwsbgxmdsfn.close();
      }

      bqbttgcmrwsbgxmdsfn = null;
      bafyqevyvvoluhpaivk = 0;
   }

   public static void close() {
      bdgztkmhrxpovwwfbla = null;
      bjlipwsdhmnfcoifxjz = null;
      bzckptsmsgfcsijtdsv = null;
      blcqmayulstjvaqvlvg = null;
      brmiooxxhzrfqhviakx = new WeakReference(null);
      bkhagsltmvswkivgema();
      bugshoelscitwxdfbpm();
      bbpiehoghxcskvwyqcf.close();
      bxqeiioaefrpyonjuwa.close();

      for (GpuBuffer var3 : new GpuBuffer[]{
         blxvbdfcgyipiszdjqv, bbbmxganiwazphkgshb, bhnvuqpjpgpeebgswpk, bophqtkwfpwutqzuyfo, buotphhifaahxewhvah, bjihbhicnxndtzigbba
      }) {
         if (var3 != null) {
            var3.close();
         }
      }

      bjihbhicnxndtzigbba = null;
      buotphhifaahxewhvah = null;
      bophqtkwfpwutqzuyfo = null;
      bhnvuqpjpgpeebgswpk = null;
      bbbmxganiwazphkgshb = null;
      blxvbdfcgyipiszdjqv = null;
      bfzrvtieshkzyvzgmwd = 0.0F;
      bnpturuksjuqolyffhj = 0.0F;
      bomuhlfejbxbwcvikan = 0L;
      bkatlkukihctxorpxms = false;
   }
}
