package com.bulletclient.client.util;

import com.bulletclient.client.mixin.RenderTypeInvoker;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_10444;
import net.minecraft.class_1059;
import net.minecraft.class_10799;
import net.minecraft.class_11659;
import net.minecraft.class_12247;
import net.minecraft.class_12249;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_742;
import net.minecraft.class_777;
import net.minecraft.class_811;
import net.minecraft.class_9848;
import net.minecraft.class_9974;
import net.minecraft.class_12247.class_12248;
import net.minecraft.class_327.class_6415;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class bgcwxjkavapwgrndxbe {
   private static final int betkxknikffygmwqsyr = 15728880;
   private static final int bwjvzwzchpxvpbltgrd = -1271120836;
   private static final class_10444 bagbwbgqxbgyxyjrfnk = new class_10444();
   private static final float bjlmhwdvtgltflxbphh = 0.1F;
   private static final int bmomaticycuiprnwnso = 8;
   private static final class_310 buuqszcwamrgkayluel = class_310.method_1551();
   private static final DepthTestFunction bcbyajkkcqarbasrcwm = DepthTestFunction.NO_DEPTH_TEST;
   private static class_1921 bbmafhnegxvjhanoiyx;
   private static class_1921 bwlgepuyvbletykuvni;
   private static class_1921 bcpmgfcqyhbufolejrk;
   private static class_1921 bxirjlpxnbxiezywdpy;
   private static class_1921 btohxucixipxprxzoni;
   private static class_1921 bnzfebqlhgmdzilppho;
   private static class_1921 bzownjhslmenzyzcacs;
   private static class_1921 bydfbzfjcqjyvvdzlsl;
   private static boolean bchqkhynnhsdmjxmngg;
   private static RenderPipeline boandmrqvtdudfijftv;
   private static RenderPipeline bywgfvucufsjovbbonw;
   private static RenderPipeline bppqnmszqmrwtkflgml;
   private static RenderPipeline bogwkbylxfvwmasumxw;
   private static final Map<Integer, RenderPipeline> bamcaqxcgknakxmyllw = new HashMap();
   private static class_1921 bjkgejnjajzivtkbmmq;
   private static final Map<class_2960, class_1921> blxpxfgmqefsrkahoyt = new HashMap();
   private static final Map<class_2960, class_1921> bslhqltzibayperwvnr = new HashMap();
   private static final Map<class_2960, class_1921> bnferbmxewuruniqyck = new HashMap();
   private static final Map<String, class_1921> bnamlfzrnarqjpprajy = new HashMap();
   private static final Map<Integer, RenderPipeline> bgxaiuiqpgecrhexkxs = new HashMap();
   private static final Map<String, class_1921> bbjvabvafnmzzunlzjp = new HashMap();
   private static final Map<class_2960, class_1921> bikrrwliyuhicxkbruj = new HashMap();
   private static final Map<class_2960, class_1921> bmfqsecdmwmockbprdo = new HashMap();
   private static boolean throughWalls = true;
   private static boolean byojrlsraoupcfmvlxh;
   private static final double bysuktchtcegjagqnlr = 1.2;
   private static class_243 bjtnonakmkrgvufrhdq = class_243.field_1353;
   private static class_243 bhvlaxkbbjdevbfhftv = new class_243(0.0, 0.0, 1.0);
   private static double bcymvywpycacpkxmlff = -1.0;
   private static final class_2960 bpaaqakijbmaltmqohz = class_2960.method_60655("bullet-client", "textures/glow.png");
   private static class_1921 byxghvuyhwsmqmlybdq;
   private static class_1921 brwatfoaveytvfpxork;
   private static class_1921 bcjdhxxtwwzlldwmayr;
   private static class_1921 bbiowiccctwtqkxuzyr;
   private static class_1921 bifixyesfjuewtqoxsw;
   private static class_1921 bzcnsxxgsnzpnbstsyd;
   private static class_1921 bjjmfixllxsvasvsivu;
   private static final float[] bnynwtfkeompjeutmcy = new float[]{0.0F, 0.5F, 1.0F};
   private static final float[] bulsefzejokotmhwcli = new float[]{1.0F, 0.55F, 0.0F};
   private static final double bexjkegmocmiyjhfdul = 0.05;
   private static final int bmqbpkvtbczdbqbldam = 8;
   private static final class_2960 bxefbiuewlrqfcyeoeo = class_2960.method_60656("textures/font/ascii.png");
   private static final float bzjvhyvmmfzaawkxcjt = 0.0625F;
   private static final float bhrbhycdekbrvilxxid = 8.0F;
   private static final float[] buxfzyyufsjccillksz = new float[]{9.0F, 6.0F, 4.0F, 2.6F, 1.7F};
   private static final float[] bwnofrnttchnnksxakx = new float[]{0.05F, 0.09F, 0.15F, 0.26F, 0.45F};

   private bgcwxjkavapwgrndxbe() {
   }

   public static void beheuaxlkpyhciqcmqx(boolean var0) {
      throughWalls = var0;
   }

   public static void bztadlqujknlfqntywz(boolean var0) {
      byojrlsraoupcfmvlxh = var0;
   }

   public static boolean bmhcdmnyrsojsrtmatw() {
      return byojrlsraoupcfmvlxh;
   }

   public static void byfbkffefszbolnfgdo(boolean var0) {
      bchqkhynnhsdmjxmngg = var0;
   }

   public static boolean bfvocbusdehjxkgkbwj() {
      return bchqkhynnhsdmjxmngg;
   }

   public static boolean bbhfrprvqiqlkbkfkru() {
      return throughWalls;
   }

   private static Snippet bkctflqpmnptkckehdv(RenderPipeline var0) {
      return bpbmvyjjasllmwxqosu.benumylyzzmtucdkghr(var0);
   }

   private static class_1921 bkctflqpmnptkckehdv(RenderPipeline var0, String var1) {
      RenderPipeline var2 = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(var0)})
         .withLocation("bulletclient/" + var1)
         .withDepthTestFunction(bcbyajkkcqarbasrcwm)
         .withDepthWrite(false)
         .build();
      return RenderTypeInvoker.bullet$create("bullet_" + var1, class_12247.method_75927(var2).method_75938());
   }

   private static class_1921 bvvjsfohvxmiundfxqx(class_2960 var0) {
      Map var1 = throughWalls ? bikrrwliyuhicxkbruj : bmfqsecdmwmockbprdo;
      class_1921 var2 = (class_1921)var1.get(var0);
      if (var2 != null) {
         return var2;
      } else {
         class_1921 var3;
         try {
            RenderPipeline var4;
            if (throughWalls) {
               if (boandmrqvtdudfijftv == null) {
                  boandmrqvtdudfijftv = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56883)})
                     .withLocation("bulletclient/tex_nodepth")
                     .withDepthTestFunction(bcbyajkkcqarbasrcwm)
                     .withDepthWrite(false)
                     .build();
               }

               var4 = boandmrqvtdudfijftv;
            } else {
               var4 = class_10799.field_56883;
            }

            class_12248 var5 = class_12247.method_75927(var4).method_75934("Sampler0", var0);
            if (var4.getVertexFormat().contains(VertexFormatElement.UV2)) {
               var5.method_75928();
            }

            var3 = RenderTypeInvoker.bullet$create("bullet_tex_" + (throughWalls ? "nd_" : "d_") + var0, var5.method_75938());
         } catch (Throwable var6) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] textured type failed, using vanilla: " + var6);
            var3 = class_12249.method_76028(var0);
         }

         var1.put(var0, var3);
         return var3;
      }
   }

   public static class_1921 bsxubcxqdnuuobulofm(class_2960 var0) {
      class_1921 var1 = (class_1921)blxpxfgmqefsrkahoyt.get(var0);
      if (var1 != null) {
         return var1;
      } else {
         class_1921 var2;
         try {
            if (bywgfvucufsjovbbonw == null) {
               RenderPipeline var3 = class_10799.field_56906;
               bywgfvucufsjovbbonw = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56912)})
                  .withLocation("bulletclient/chams_unlit")
                  .withBlend((BlendFunction)var3.getBlendFunction().orElseThrow())
                  .withDepthTestFunction(var3.getDepthTestFunction())
                  .withDepthWrite(var3.isWriteDepth())
                  .withCull(var3.isCull())
                  .build();
            }

            var2 = RenderTypeInvoker.bullet$create(
               "bullet_chams_" + var0, class_12247.method_75927(bywgfvucufsjovbbonw).method_75934("Sampler0", var0).method_75938()
            );
         } catch (Throwable var4) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] unlit entity type failed, using eyes: " + var4);
            var2 = class_12249.method_76014(var0);
         }

         blxpxfgmqefsrkahoyt.put(var0, var2);
         return var2;
      }
   }

   public static class_1921 bgwhwihbukxgcmfkmlw(class_2960 var0) {
      class_1921 var1 = (class_1921)bslhqltzibayperwvnr.get(var0);
      if (var1 != null) {
         return var1;
      } else {
         class_1921 var2;
         try {
            if (bppqnmszqmrwtkflgml == null) {
               bppqnmszqmrwtkflgml = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56912)})
                  .withLocation("bulletclient/fire_rim")
                  .withCull(true)
                  .build();
            }

            var2 = RenderTypeInvoker.bullet$create(
               "bullet_fire_rim_" + var0, class_12247.method_75927(bppqnmszqmrwtkflgml).method_75934("Sampler0", var0).method_75938()
            );
         } catch (Throwable var4) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] rim entity type failed, using eyes: " + var4);
            var2 = class_12249.method_76014(var0);
         }

         bslhqltzibayperwvnr.put(var0, var2);
         return var2;
      }
   }

   public static class_1921 brtrqdjaojhkiehriqq(class_2960 var0) {
      class_1921 var1 = (class_1921)bnferbmxewuruniqyck.get(var0);
      if (var1 != null) {
         return var1;
      } else {
         class_1921 var2;
         try {
            if (bogwkbylxfvwmasumxw == null) {
               bogwkbylxfvwmasumxw = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56912)})
                  .withLocation("bulletclient/rim_solid")
                  .withBlend((BlendFunction)class_10799.field_56906.getBlendFunction().orElseThrow())
                  .withDepthTestFunction(class_10799.field_56912.getDepthTestFunction())
                  .withDepthWrite(class_10799.field_56912.isWriteDepth())
                  .withCull(true)
                  .build();
            }

            var2 = RenderTypeInvoker.bullet$create(
               "bullet_rim_solid_" + var0, class_12247.method_75927(bogwkbylxfvwmasumxw).method_75934("Sampler0", var0).method_75938()
            );
         } catch (Throwable var4) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] solid rim type failed, using additive rim: " + var4);
            var2 = bgwhwihbukxgcmfkmlw(var0);
         }

         bnferbmxewuruniqyck.put(var0, var2);
         return var2;
      }
   }

   public static class_1921 bkctflqpmnptkckehdv(class_2960 var0, boolean var1, boolean var2) {
      String var3 = var0 + "|" + (var1 ? "s" : "a") + (var2 ? "o" : "v");
      class_1921 var4 = (class_1921)bnamlfzrnarqjpprajy.get(var3);
      if (var4 != null) {
         return var4;
      } else {
         class_1921 var5;
         try {
            var5 = RenderTypeInvoker.bullet$create(
               "bullet_ghost_" + var3, class_12247.method_75927(bzkstwxwvmfnbzwwxya(var1, var2)).method_75934("Sampler0", var0).method_75938()
            );
         } catch (Throwable var7) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] ghost body type failed, using eyes: " + var7);
            var5 = class_12249.method_76014(var0);
         }

         bnamlfzrnarqjpprajy.put(var3, var5);
         return var5;
      }
   }

   private static int bdyoawrbljahdmcyqqi(boolean var0, boolean var1) {
      return (var0 ? 1 : 0) | (var1 ? 2 : 0);
   }

   private static RenderPipeline bzkstwxwvmfnbzwwxya(boolean var0, boolean var1) {
      RenderPipeline var2 = (RenderPipeline)bamcaqxcgknakxmyllw.get(bdyoawrbljahdmcyqqi(var0, var1));
      if (var2 != null) {
         return var2;
      } else {
         Builder var3 = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56912)})
            .withLocation("bulletclient/ghost_" + (var0 ? "solid" : "add") + (var1 ? "_occluded" : ""))
            .withCull(true);
         if (var0) {
            var3.withBlend((BlendFunction)class_10799.field_56906.getBlendFunction().orElseThrow());
         }

         if (var1) {
            var3.withDepthTestFunction(DepthTestFunction.GREATER_DEPTH_TEST).withDepthWrite(false);
         }

         var2 = var3.build();
         bamcaqxcgknakxmyllw.put(bdyoawrbljahdmcyqqi(var0, var1), var2);
         return var2;
      }
   }

   private static class_1921 bisjehmvssfsqiytwdc() {
      if (!throughWalls) {
         return class_12249.method_76015();
      } else {
         if (bbmafhnegxvjhanoiyx == null) {
            bbmafhnegxvjhanoiyx = bkctflqpmnptkckehdv(class_10799.field_56833, "lines_nodepth");
         }

         return bbmafhnegxvjhanoiyx;
      }
   }

   private static class_1921 bticinoboxanyzcngyr() {
      if (byojrlsraoupcfmvlxh) {
         return bgpglwpfuqryfwhmwcz(bchqkhynnhsdmjxmngg);
      } else if (!throughWalls) {
         return class_12249.method_76023();
      } else {
         if (bwlgepuyvbletykuvni == null) {
            bwlgepuyvbletykuvni = bkctflqpmnptkckehdv(class_10799.field_56865, "quads_nodepth");
         }

         return bwlgepuyvbletykuvni;
      }
   }

   private static class_1921 bgpglwpfuqryfwhmwcz(boolean var0) {
      class_1921 var1 = var0 ? bnzfebqlhgmdzilppho : btohxucixipxprxzoni;
      if (var1 != null) {
         return var1;
      } else {
         String var2 = var0 ? "quads_additive_depth" : "quads_additive";
         RenderPipeline var3 = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56865)})
            .withLocation("bulletclient/" + var2)
            .withBlend(BlendFunction.LIGHTNING)
            .withDepthTestFunction(var0 ? DepthTestFunction.LEQUAL_DEPTH_TEST : bcbyajkkcqarbasrcwm)
            .withDepthWrite(false)
            .withCull(false)
            .build();
         class_1921 var4 = RenderTypeInvoker.bullet$create("bullet_" + var2, class_12247.method_75927(var3).method_75938());
         if (var0) {
            bnzfebqlhgmdzilppho = var4;
         } else {
            btohxucixipxprxzoni = var4;
         }

         return var4;
      }
   }

   private static class_1921 balpwbirdtcjsyomfzp(boolean var0) {
      class_1921 var1 = var0 ? bydfbzfjcqjyvvdzlsl : bzownjhslmenzyzcacs;
      if (var1 != null) {
         return var1;
      } else {
         String var2 = var0 ? "player_gradient_lines_through_walls" : "player_gradient_lines";
         RenderPipeline var3 = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56865)})
            .withLocation("bulletclient/" + var2)
            .withVertexFormat(class_290.field_1576, class_5596.field_29344)
            .withBlend(BlendFunction.LIGHTNING)
            .withDepthTestFunction(var0 ? bcbyajkkcqarbasrcwm : DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
         class_1921 var4 = RenderTypeInvoker.bullet$create("bullet_" + var2, class_12247.method_75927(var3).method_75938());
         if (var0) {
            bydfbzfjcqjyvvdzlsl = var4;
         } else {
            bzownjhslmenzyzcacs = var4;
         }

         return var4;
      }
   }

   public static class_243 bmhjhibygxraoufyqjg() {
      return buuqszcwamrgkayluel.field_1773.method_19418().method_71156();
   }

   public static void bciumsovdbasitjkamh() {
      class_4184 var0 = buuqszcwamrgkayluel.field_1773.method_19418();
      bjtnonakmkrgvufrhdq = var0.method_71156();
      bhvlaxkbbjdevbfhftv = class_243.method_1030(var0.method_19329(), var0.method_19330());
      double var1 = Math.tan(Math.toRadians(((Integer)buuqszcwamrgkayluel.field_1690.method_41808().method_41753()).intValue() * 0.5)) * 1.2;
      double var3 = (double)buuqszcwamrgkayluel.method_22683().method_4489() / Math.max(1, buuqszcwamrgkayluel.method_22683().method_4506());
      double var5 = var1 * var3;
      double var7 = Math.min(Math.toRadians(89.0), Math.atan(Math.sqrt(var1 * var1 + var5 * var5)));
      bcymvywpycacpkxmlff = Math.cos(var7);
   }

   public static boolean brtrqdjaojhkiehriqq(class_243 var0, double var1) {
      double var3 = var0.field_1352 - bjtnonakmkrgvufrhdq.field_1352;
      double var5 = var0.field_1351 - bjtnonakmkrgvufrhdq.field_1351;
      double var7 = var0.field_1350 - bjtnonakmkrgvufrhdq.field_1350;
      double var9 = Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
      if (var9 <= var1 + 0.5) {
         return true;
      } else {
         double var11 = (var3 * bhvlaxkbbjdevbfhftv.field_1352 + var5 * bhvlaxkbbjdevbfhftv.field_1351 + var7 * bhvlaxkbbjdevbfhftv.field_1350) / var9;
         return var11 >= bcymvywpycacpkxmlff - Math.min(1.0, var1 / var9);
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_243 var2, double var3, int var5, float var6, int var7) {
      int var8 = Math.max(8, var7);
      ArrayList var9 = new ArrayList(var8 + 1);

      for (int var10 = 0; var10 < var8; var10++) {
         double var11 = (Math.PI * 2) * var10 / var8;
         var9.add(new class_243(var2.field_1352 + var3 * Math.cos(var11), var2.field_1351, var2.field_1350 + var3 * Math.sin(var11)));
      }

      var9.add((class_243)var9.get(0));
      bkctflqpmnptkckehdv(var0, var1, var9, var5, var6);
   }

   public static boolean btewvctgzwuxdhjclwb(class_238 var0) {
      double var1 = var0.method_17939();
      double var3 = var0.method_17940();
      double var5 = var0.method_17941();
      return brtrqdjaojhkiehriqq(var0.method_1005(), Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5) * 0.5);
   }

   public static void bkctflqpmnptkckehdv(class_4598 var0) {
      if (btohxucixipxprxzoni != null) {
         var0.method_22994(btohxucixipxprxzoni);
      }

      if (bwlgepuyvbletykuvni != null) {
         var0.method_22994(bwlgepuyvbletykuvni);
      }

      var0.method_22994(class_12249.method_76023());
   }

   public static void benumylyzzmtucdkghr(class_4598 var0) {
      bfxqezogxjgsojjjzvw(var0);
      if (brwatfoaveytvfpxork != null) {
         var0.method_22994(brwatfoaveytvfpxork);
      }

      if (byxghvuyhwsmqmlybdq != null) {
         var0.method_22994(byxghvuyhwsmqmlybdq);
      }

      if (bjjmfixllxsvasvsivu != null) {
         var0.method_22994(bjjmfixllxsvasvsivu);
      }

      if (bzcnsxxgsnzpnbstsyd != null) {
         var0.method_22994(bzcnsxxgsnzpnbstsyd);
      }

      if (btohxucixipxprxzoni != null) {
         var0.method_22994(btohxucixipxprxzoni);
      }

      if (bwlgepuyvbletykuvni != null) {
         var0.method_22994(bwlgepuyvbletykuvni);
      }

      var0.method_22994(class_12249.method_76023());
      if (bbmafhnegxvjhanoiyx != null) {
         var0.method_22994(bbmafhnegxvjhanoiyx);
      }

      var0.method_22994(class_12249.method_76015());
      var0.method_22993();
      throughWalls = true;
      byojrlsraoupcfmvlxh = false;
   }

   public static int bvgzgwrclrwtmyyzdmz(float var0, float var1, float var2, float var3) {
      return class_9848.method_61318(var3, var0, var1, var2);
   }

   public static int benumylyzzmtucdkghr(double var0, double var2, float var4) {
      float var5 = (float)((System.currentTimeMillis() * var0 * 1.0E-4 + var2) % 1.0);
      if (var5 < 0.0F) {
         var5++;
      }

      int var6 = Color.HSBtoRGB(var5, 1.0F, 1.0F);
      return class_9848.method_61324((int)(var4 * 255.0F) & 0xFF, class_9848.method_61327(var6), class_9848.method_61329(var6), class_9848.method_61331(var6));
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_238 var2, int var3, float var4) {
      class_243 var5 = bmhjhibygxraoufyqjg();
      class_265 var6 = class_259.method_1078(var2);
      class_9974.method_62296(var0, var1.method_73477(bisjehmvssfsqiytwdc()), var6, -var5.field_1352, -var5.field_1351, -var5.field_1350, var3, var4);
   }

   public static void benumylyzzmtucdkghr(class_4587 var0, class_4597 var1, class_238 var2, int var3, float var4) {
      bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, -1.0F);
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_238 var2, int var3, float var4, float var5) {
      class_243 var6 = bmhjhibygxraoufyqjg();
      class_4184 var7 = buuqszcwamrgkayluel.field_1773.method_19418();
      Quaternionf var8 = new Quaternionf(var7.method_23767()).conjugate();
      float var9 = 1.0F;
      float var10 = Float.MAX_VALUE;
      float var11 = Float.MAX_VALUE;
      float var12 = -Float.MAX_VALUE;
      float var13 = -Float.MAX_VALUE;
      boolean var14 = false;
      double[] var15 = new double[]{var2.field_1323, var2.field_1320};
      double[] var16 = new double[]{var2.field_1322, var2.field_1325};
      double[] var17 = new double[]{var2.field_1321, var2.field_1324};

      for (double var21 : var15) {
         for (double var26 : var16) {
            for (double var31 : var17) {
               Vector3f var33 = var8.transform(
                  new Vector3f((float)(var21 - var6.field_1352), (float)(var26 - var6.field_1351), (float)(var31 - var6.field_1350))
               );
               if (!(var33.z >= -0.05F)) {
                  float var34 = 1.0F / -var33.z;
                  float var35 = var33.x * var34;
                  float var36 = var33.y * var34;
                  if (var35 < var10) {
                     var10 = var35;
                  }

                  if (var35 > var12) {
                     var12 = var35;
                  }

                  if (var36 < var11) {
                     var11 = var36;
                  }

                  if (var36 > var13) {
                     var13 = var36;
                  }

                  var14 = true;
               }
            }
         }
      }

      if (var14) {
         Vector3f[] var37 = new Vector3f[]{
            var7.method_23767().transform(new Vector3f(var10, var11, -1.0F)),
            var7.method_23767().transform(new Vector3f(var12, var11, -1.0F)),
            var7.method_23767().transform(new Vector3f(var12, var13, -1.0F)),
            var7.method_23767().transform(new Vector3f(var10, var13, -1.0F))
         };
         class_4665 var38 = var0.method_23760();
         class_4588 var39 = var1.method_73477(bisjehmvssfsqiytwdc());
         int var40 = class_9848.method_61327(var3);
         int var22 = class_9848.method_61329(var3);
         int var41 = class_9848.method_61331(var3);
         int var42 = class_9848.method_61320(var3);

         for (int var43 = 0; var43 < 4; var43++) {
            Vector3f var45 = var37[var43];
            Vector3f var27 = var37[(var43 + 1) % 4];
            bkctflqpmnptkckehdv(var39, var38, var45.x, var45.y, var45.z, var27.x, var27.y, var27.z, var4, var40, var22, var41, var42);
         }

         if (!(var5 < 0.0F)) {
            float var44 = Math.max(0.0F, Math.min(1.0F, var5));
            float var46 = var12 - var10;
            float var47 = var11 - var46 * 0.08F;
            float var48 = Math.max(var4 * 2.0F, 2.5F);
            Vector3f var49 = var7.method_23767().transform(new Vector3f(var10, var47, -1.0F));
            Vector3f var50 = var7.method_23767().transform(new Vector3f(var12, var47, -1.0F));
            Vector3f var51 = var7.method_23767().transform(new Vector3f(var10 + var46 * var44, var47, -1.0F));
            bkctflqpmnptkckehdv(var39, var38, var49.x, var49.y, var49.z, var50.x, var50.y, var50.z, var48, 15, 15, 15, 200);
            bkctflqpmnptkckehdv(
               var39, var38, var49.x, var49.y, var49.z, var51.x, var51.y, var51.z, var48, (int)((1.0F - var44) * 255.0F), (int)(var44 * 255.0F), 40, 255
            );
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_238 var2, int var3) {
      if (class_9848.method_61320(var3) != 0) {
         class_243 var4 = bmhjhibygxraoufyqjg();
         float var5 = (float)(var2.field_1323 - var4.field_1352);
         float var6 = (float)(var2.field_1320 - var4.field_1352);
         float var7 = (float)(var2.field_1322 - var4.field_1351);
         float var8 = (float)(var2.field_1325 - var4.field_1351);
         float var9 = (float)(var2.field_1321 - var4.field_1350);
         float var10 = (float)(var2.field_1324 - var4.field_1350);
         bkctflqpmnptkckehdv(
            var0,
            var1,
            (var5 + var6) * 0.5F,
            var7 + (var8 - var7) * 0.25F,
            (var9 + var10) * 0.5F,
            (float)(var2.method_17939() + var2.method_17940()) * 1.2F * 0.5F,
            bmjkoqbxfhimbhwmopz.bdgfbgsckizzhdrrhrw(var3)
         );
         Matrix4f var11 = var0.method_23760().method_23761();
         class_4588 var12 = var1.method_73477(bgpglwpfuqryfwhmwcz(!throughWalls));
         int var13 = bmjkoqbxfhimbhwmopz.bhlyshbexvcyigjdcjy(var3);

         for (int var14 = 0; var14 < bmjkoqbxfhimbhwmopz.bgujwyeqjzjtjfzbgyp(); var14++) {
            bkctflqpmnptkckehdv(var12, var11, bmjkoqbxfhimbhwmopz.bwhwfvluddzfkwwokop(var14), var5, var7, var9, var6, var8, var10, var13);
         }

         class_4588 var16 = var1.method_73477(balpwbirdtcjsyomfzp(throughWalls));

         for (int var15 = 0; var15 < bmjkoqbxfhimbhwmopz.bnsaugkhivhhxbijpzr(); var15++) {
            bkctflqpmnptkckehdv(var16, var11, bmjkoqbxfhimbhwmopz.bztrzobnygajsvwdxbf(var15), var5, var7, var9, var6, var8, var10, var3);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_4588 var0, Matrix4f var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9
   ) {
      var0.method_22918(var1, (var2 & 1) == 0 ? var3 : var6, (var2 & 2) == 0 ? var4 : var7, (var2 & 4) == 0 ? var5 : var8)
         .method_39415(bmjkoqbxfhimbhwmopz.bbjgobfpasslrdnzxnz(var2, var9));
   }

   private static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, float var2, float var3, float var4, float var5, int var6) {
      class_4588 var7 = var1.method_73477(bepdoysokkaokjgcnpg(throughWalls));
      var0.method_22903();

      try {
         var0.method_46416(var2, var3, var4);
         var0.method_22907(buuqszcwamrgkayluel.field_1773.method_19418().method_23767());
         Matrix4f var8 = var0.method_23760().method_23761();
         var7.method_22918(var8, -var5, -var5, 0.0F).method_22913(0.0F, 1.0F).method_39415(var6);
         var7.method_22918(var8, var5, -var5, 0.0F).method_22913(1.0F, 1.0F).method_39415(var6);
         var7.method_22918(var8, var5, var5, 0.0F).method_22913(1.0F, 0.0F).method_39415(var6);
         var7.method_22918(var8, -var5, var5, 0.0F).method_22913(0.0F, 0.0F).method_39415(var6);
      } finally {
         var0.method_22909();
      }
   }

   public static void benumylyzzmtucdkghr(class_4587 var0, class_4597 var1, class_238 var2, int var3) {
      class_243 var4 = bmhjhibygxraoufyqjg();
      float var5 = (float)(var2.field_1323 - var4.field_1352);
      float var6 = (float)(var2.field_1322 - var4.field_1351);
      float var7 = (float)(var2.field_1321 - var4.field_1350);
      float var8 = (float)(var2.field_1320 - var4.field_1352);
      float var9 = (float)(var2.field_1325 - var4.field_1351);
      float var10 = (float)(var2.field_1324 - var4.field_1350);
      Matrix4f var11 = var0.method_23760().method_23761();
      class_4588 var12 = var1.method_73477(bticinoboxanyzcngyr());
      int var13 = class_9848.method_61327(var3);
      int var14 = class_9848.method_61329(var3);
      int var15 = class_9848.method_61331(var3);
      int var16 = class_9848.method_61320(var3);
      bkctflqpmnptkckehdv(var12, var11, var5, var6, var7, var8, var6, var7, var8, var6, var10, var5, var6, var10, var13, var14, var15, var16);
      bkctflqpmnptkckehdv(var12, var11, var5, var9, var7, var5, var9, var10, var8, var9, var10, var8, var9, var7, var13, var14, var15, var16);
      bkctflqpmnptkckehdv(var12, var11, var5, var6, var7, var5, var9, var7, var8, var9, var7, var8, var6, var7, var13, var14, var15, var16);
      bkctflqpmnptkckehdv(var12, var11, var5, var6, var10, var8, var6, var10, var8, var9, var10, var5, var9, var10, var13, var14, var15, var16);
      bkctflqpmnptkckehdv(var12, var11, var5, var6, var7, var5, var6, var10, var5, var9, var10, var5, var9, var7, var13, var14, var15, var16);
      bkctflqpmnptkckehdv(var12, var11, var8, var6, var7, var8, var9, var7, var8, var9, var10, var8, var6, var10, var13, var14, var15, var16);
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_238 var2, bgvhmxwsciufdwwectb.bvgzgwrclrwtmyyzdmz var3, int var4) {
      class_243 var5 = bmhjhibygxraoufyqjg();
      float var6 = (float)(var2.field_1323 - var5.field_1352);
      float var7 = (float)(var2.field_1322 - var5.field_1351);
      float var8 = (float)(var2.field_1321 - var5.field_1350);
      float var9 = (float)(var2.field_1320 - var5.field_1352);
      float var10 = (float)(var2.field_1325 - var5.field_1351);
      float var11 = (float)(var2.field_1324 - var5.field_1350);
      Matrix4f var12 = var0.method_23760().method_23761();
      class_4588 var13 = var1.method_73477(bticinoboxanyzcngyr());
      int var14 = class_9848.method_61327(var4);
      int var15 = class_9848.method_61329(var4);
      int var16 = class_9848.method_61331(var4);
      int var17 = class_9848.method_61320(var4);
      switch (var3) {
         case DOWN:
            bkctflqpmnptkckehdv(var13, var12, var6, var7, var8, var9, var7, var8, var9, var7, var11, var6, var7, var11, var14, var15, var16, var17);
            break;
         case UP:
            bkctflqpmnptkckehdv(var13, var12, var6, var10, var8, var6, var10, var11, var9, var10, var11, var9, var10, var8, var14, var15, var16, var17);
            break;
         case NORTH:
            bkctflqpmnptkckehdv(var13, var12, var6, var7, var8, var6, var10, var8, var9, var10, var8, var9, var7, var8, var14, var15, var16, var17);
            break;
         case SOUTH:
            bkctflqpmnptkckehdv(var13, var12, var6, var7, var11, var9, var7, var11, var9, var10, var11, var6, var10, var11, var14, var15, var16, var17);
            break;
         case WEST:
            bkctflqpmnptkckehdv(var13, var12, var6, var7, var8, var6, var7, var11, var6, var10, var11, var6, var10, var8, var14, var15, var16, var17);
            break;
         case EAST:
            bkctflqpmnptkckehdv(var13, var12, var9, var7, var8, var9, var10, var8, var9, var10, var11, var9, var7, var11, var14, var15, var16, var17);
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_4588 var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      int var14,
      int var15,
      int var16,
      int var17
   ) {
      var0.method_22918(var1, var2, var3, var4).method_1336(var14, var15, var16, var17);
      var0.method_22918(var1, var5, var6, var7).method_1336(var14, var15, var16, var17);
      var0.method_22918(var1, var8, var9, var10).method_1336(var14, var15, var16, var17);
      var0.method_22918(var1, var11, var12, var13).method_1336(var14, var15, var16, var17);
   }

   private static class_1921 bobwtvbuymocyjixubv() {
      if (bifixyesfjuewtqoxsw == null) {
         RenderPipeline var0 = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56883)})
            .withLocation("bulletclient/waypoint_light")
            .withBlend(BlendFunction.LIGHTNING)
            .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
         class_12248 var1 = class_12247.method_75927(var0)
            .method_75934("Sampler0", class_2960.method_60655("bulletclient", "textures/effects/waypoint_light.png"));
         bifixyesfjuewtqoxsw = RenderTypeInvoker.bullet$create("bullet_waypoint_light", var1.method_75938());
      }

      return bifixyesfjuewtqoxsw;
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_243 var2, float var3, float var4, float var5, int var6) {
      if (class_9848.method_61320(var6) != 0) {
         class_4184 var7 = buuqszcwamrgkayluel.field_1773.method_19418();
         class_243 var8 = var7.method_71156();
         double var9 = var8.field_1352 - var2.field_1352;
         double var11 = var8.field_1350 - var2.field_1350;
         double var13 = Math.hypot(var9, var11);
         float var15 = var13 > 1.0E-5 ? (float)(var11 / var13) * var4 : var4;
         float var16 = var13 > 1.0E-5 ? (float)(-var9 / var13) * var4 : 0.0F;
         float var17 = (float)(var2.field_1352 - var8.field_1352);
         float var18 = (float)(var2.field_1351 - var8.field_1351);
         float var19 = (float)(var2.field_1350 - var8.field_1350);
         Matrix4f var20 = var0.method_23760().method_23761();
         class_4588 var21 = var1.method_73477(bobwtvbuymocyjixubv());
         float var22 = 0.001953125F;
         float var23 = 0.9980469F;
         float var24 = 0.0048828125F;
         float var25 = 0.4951172F;
         if (var5 > 0.0F) {
            float var26 = 0.5048828F;
            float var27 = 0.9951172F;
            float var28 = var18 + 0.012F;
            int var29 = Math.round(class_9848.method_61320(var6) * 0.53F) << 24 | var6 & 16777215;
            var21.method_22918(var20, var17 - var5, var28, var19 - var5).method_22913(0.001953125F, 0.5048828F).method_39415(var29);
            var21.method_22918(var20, var17 + var5, var28, var19 - var5).method_22913(0.9980469F, 0.5048828F).method_39415(var29);
            var21.method_22918(var20, var17 + var5, var28, var19 + var5).method_22913(0.9980469F, 0.9951172F).method_39415(var29);
            var21.method_22918(var20, var17 - var5, var28, var19 + var5).method_22913(0.001953125F, 0.9951172F).method_39415(var29);
         }

         var21.method_22918(var20, var17 - var15, var18, var19 - var16).method_22913(0.001953125F, 0.4951172F).method_39415(var6);
         var21.method_22918(var20, var17 + var15, var18, var19 + var16).method_22913(0.9980469F, 0.4951172F).method_39415(var6);
         var21.method_22918(var20, var17 + var15, var18 + var3, var19 + var16).method_22913(0.9980469F, 0.0048828125F).method_39415(var6);
         var21.method_22918(var20, var17 - var15, var18 + var3, var19 - var16).method_22913(0.001953125F, 0.0048828125F).method_39415(var6);
      }
   }

   private static class_1921 bepdoysokkaokjgcnpg(boolean var0) {
      class_1921 var1 = var0 ? bcjdhxxtwwzlldwmayr : bbiowiccctwtqkxuzyr;
      if (var1 != null) {
         return var1;
      } else {
         String var2 = var0 ? "kill_bloom_through_walls" : "kill_bloom";
         RenderPipeline var3 = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56883)})
            .withLocation("bulletclient/" + var2)
            .withBlend((BlendFunction)class_10799.field_56825.getBlendFunction().orElseThrow())
            .withDepthTestFunction(var0 ? bcbyajkkcqarbasrcwm : class_10799.field_56906.getDepthTestFunction())
            .withDepthWrite(false)
            .withCull(false)
            .build();
         class_12248 var4 = class_12247.method_75927(var3).method_75934("Sampler0", class_2960.method_60655("bulletclient", "textures/reference/bloom.png"));
         class_1921 var5 = RenderTypeInvoker.bullet$create("bullet_" + var2, var4.method_75938());
         if (var0) {
            bcjdhxxtwwzlldwmayr = var5;
         } else {
            bbiowiccctwtqkxuzyr = var5;
         }

         return var5;
      }
   }

   public static void bkctflqpmnptkckehdv(
      class_4587 var0, class_4597 var1, class_243 var2, bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var3, float[] var4, int[] var5, int var6, boolean var7
   ) {
      class_243 var8 = bmhjhibygxraoufyqjg();
      float var9 = (float)(var2.field_1352 - var8.field_1352);
      float var10 = (float)(var2.field_1351 - var8.field_1351);
      float var11 = (float)(var2.field_1350 - var8.field_1350);
      class_4588 var12 = var1.method_73477(bepdoysokkaokjgcnpg(var7));
      Matrix4f var13 = var0.method_23760().method_23761();

      for (int var14 = 0; var14 < var6; var14++) {
         int var15 = var14 * 4;
         float var16 = var9 + var4[var15];
         float var17 = var10 + var4[var15 + 1];
         float var18 = var11 + var4[var15 + 2];
         float var19 = var4[var15 + 3] * 0.5F;
         float var20 = (float)var3.rightX() * var19;
         float var21 = (float)var3.rightY() * var19;
         float var22 = (float)var3.rightZ() * var19;
         float var23 = (float)var3.upX() * var19;
         float var24 = (float)var3.upY() * var19;
         float var25 = (float)var3.upZ() * var19;
         int var26 = var5[var14];
         var12.method_22918(var13, var16 - var20 - var23, var17 - var21 - var24, var18 - var22 - var25).method_22913(0.0F, 1.0F).method_39415(var26);
         var12.method_22918(var13, var16 + var20 - var23, var17 + var21 - var24, var18 + var22 - var25).method_22913(1.0F, 1.0F).method_39415(var26);
         var12.method_22918(var13, var16 + var20 + var23, var17 + var21 + var24, var18 + var22 + var25).method_22913(1.0F, 0.0F).method_39415(var26);
         var12.method_22918(var13, var16 - var20 + var23, var17 - var21 + var24, var18 - var22 + var25).method_22913(0.0F, 0.0F).method_39415(var26);
      }
   }

   public static void bkctflqpmnptkckehdv(class_4597 var0, boolean var1) {
      if (var0 instanceof class_4598 var2) {
         var2.method_22994(bepdoysokkaokjgcnpg(var1));
      }
   }

   private static class_1921 bnicqjzmpvtnyffulru() {
      class_1921 var0 = throughWalls ? byxghvuyhwsmqmlybdq : brwatfoaveytvfpxork;
      if (var0 != null) {
         return var0;
      } else {
         RenderPipeline var1 = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56883)})
            .withLocation("bulletclient/glow_sprite" + (throughWalls ? "_nd" : ""))
            .withBlend((BlendFunction)class_10799.field_56825.getBlendFunction().orElseThrow())
            .withDepthTestFunction(throughWalls ? bcbyajkkcqarbasrcwm : class_10799.field_56906.getDepthTestFunction())
            .withDepthWrite(!throughWalls && class_10799.field_56906.isWriteDepth())
            .withCull(false)
            .build();
         class_12248 var2 = class_12247.method_75927(var1).method_75934("Sampler0", bpaaqakijbmaltmqohz);
         if (var1.getVertexFormat().contains(VertexFormatElement.UV2)) {
            var2.method_75928();
         }

         class_1921 var3 = RenderTypeInvoker.bullet$create("bullet_glow_sprite" + (throughWalls ? "_nd" : ""), var2.method_75938());
         if (throughWalls) {
            byxghvuyhwsmqmlybdq = var3;
         } else {
            brwatfoaveytvfpxork = var3;
         }

         return var3;
      }
   }

   private static class_1921 bdzjiaoxcljatcrnaei() {
      class_1921 var0 = throughWalls ? bzcnsxxgsnzpnbstsyd : bjjmfixllxsvasvsivu;
      if (var0 != null) {
         return var0;
      } else {
         RenderPipeline var1 = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56883)})
            .withLocation("bulletclient/glow_ribbon" + (throughWalls ? "_nd" : ""))
            .withDepthTestFunction(throughWalls ? bcbyajkkcqarbasrcwm : class_10799.field_56906.getDepthTestFunction())
            .withDepthWrite(!throughWalls && class_10799.field_56906.isWriteDepth())
            .withCull(false)
            .build();
         class_12248 var2 = class_12247.method_75927(var1).method_75934("Sampler0", bpaaqakijbmaltmqohz);
         if (var1.getVertexFormat().contains(VertexFormatElement.UV2)) {
            var2.method_75928();
         }

         class_1921 var3 = RenderTypeInvoker.bullet$create("bullet_glow_ribbon" + (throughWalls ? "_nd" : ""), var2.method_75938());
         if (throughWalls) {
            bzcnsxxgsnzpnbstsyd = var3;
         } else {
            bjjmfixllxsvasvsivu = var3;
         }

         return var3;
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, List<class_243> var2, float var3, int var4, boolean var5) {
      if (var2 != null && !var2.isEmpty()) {
         class_4184 var6 = buuqszcwamrgkayluel.field_1773.method_19418();
         class_243 var7 = var6.method_71156();
         float var8 = var3 * 0.5F;
         Vector3f var9 = var6.method_23767().transform(new Vector3f(var8, 0.0F, 0.0F));
         Vector3f var10 = var6.method_23767().transform(new Vector3f(0.0F, var8, 0.0F));
         class_1921 var11 = bnicqjzmpvtnyffulru();
         VertexFormat var12 = var11.method_23031();
         boolean var13 = var12.contains(VertexFormatElement.COLOR);
         boolean var14 = var12.contains(VertexFormatElement.UV0);
         boolean var15 = var12.contains(VertexFormatElement.UV1);
         boolean var16 = var12.contains(VertexFormatElement.UV2);
         boolean var17 = var12.contains(VertexFormatElement.NORMAL);
         class_4588 var18 = var1.method_73477(var11);
         Matrix4f var19 = var0.method_23760().method_23761();
         int var20 = var4 & 16777215;
         int var21 = class_9848.method_61320(var4);
         int var22 = var2.size();

         for (int var23 = 0; var23 < var22; var23++) {
            float var24 = var22 == 1 ? 1.0F : (float)var23 / (var22 - 1);
            float var25 = var5 ? Math.min(1.0F, Math.min(var24, 1.0F - var24) / 0.15F) : 1.0F;
            int var26 = (int)(var21 * var25);
            if (var26 > 0) {
               int var27 = var26 << 24 | var20;
               class_243 var28 = (class_243)var2.get(var23);
               float var29 = (float)(var28.field_1352 - var7.field_1352);
               float var30 = (float)(var28.field_1351 - var7.field_1351);
               float var31 = (float)(var28.field_1350 - var7.field_1350);
               bkctflqpmnptkckehdv(
                  var18,
                  var19,
                  var29 - var9.x - var10.x,
                  var30 - var9.y - var10.y,
                  var31 - var9.z - var10.z,
                  0.0F,
                  0.0F,
                  var27,
                  var13,
                  var14,
                  var15,
                  var16,
                  var17
               );
               bkctflqpmnptkckehdv(
                  var18,
                  var19,
                  var29 - var9.x + var10.x,
                  var30 - var9.y + var10.y,
                  var31 - var9.z + var10.z,
                  0.0F,
                  1.0F,
                  var27,
                  var13,
                  var14,
                  var15,
                  var16,
                  var17
               );
               bkctflqpmnptkckehdv(
                  var18,
                  var19,
                  var29 + var9.x + var10.x,
                  var30 + var9.y + var10.y,
                  var31 + var9.z + var10.z,
                  1.0F,
                  1.0F,
                  var27,
                  var13,
                  var14,
                  var15,
                  var16,
                  var17
               );
               bkctflqpmnptkckehdv(
                  var18,
                  var19,
                  var29 + var9.x - var10.x,
                  var30 + var9.y - var10.y,
                  var31 + var9.z - var10.z,
                  1.0F,
                  0.0F,
                  var27,
                  var13,
                  var14,
                  var15,
                  var16,
                  var17
               );
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_4588 var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12
   ) {
      class_4588 var13 = var0.method_22918(var1, var2, var3, var4);
      if (var8) {
         var13.method_1336(class_9848.method_61327(var7), class_9848.method_61329(var7), class_9848.method_61331(var7), class_9848.method_61320(var7));
      }

      if (var9) {
         var13.method_22913(var5, var6);
      }

      if (var10) {
         var13.method_22922(class_4608.field_21444);
      }

      if (var11) {
         var13.method_60803(15728880);
      }

      if (var12) {
         var13.method_22914(0.0F, 0.0F, 1.0F);
      }
   }

   private static float bqyxddazzmwxujpdztu(float var0) {
      float var1 = Math.min(var0, 1.0F - var0) / 0.08F;
      if (var1 >= 1.0F) {
         return 1.0F;
      } else {
         float var2 = 1.0F - var1;
         return (float)Math.sqrt(Math.max(0.0, 1.0 - var2 * var2));
      }
   }

   private static int bkctflqpmnptkckehdv(int var0, int var1, float[] var2, int var3, float var4) {
      float var5 = bqyxddazzmwxujpdztu(var4) * (var2 == null ? 1.0F : var2[var3]);
      int var6 = (int)(var0 * Math.max(0.0F, Math.min(1.0F, var5)));
      return Math.max(0, Math.min(255, var6)) << 24 | var1;
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, List<class_243> var2, float[] var3, float var4, int var5, boolean var6) {
      int var7 = var2 == null ? 0 : var2.size();
      if (var7 >= 2 && !(var4 <= 0.0F)) {
         class_243 var8 = bmhjhibygxraoufyqjg();
         class_1921 var9 = var6 ? bnicqjzmpvtnyffulru() : bdzjiaoxcljatcrnaei();
         VertexFormat var10 = var9.method_23031();
         boolean var11 = var10.contains(VertexFormatElement.COLOR);
         boolean var12 = var10.contains(VertexFormatElement.UV0);
         boolean var13 = var10.contains(VertexFormatElement.UV1);
         boolean var14 = var10.contains(VertexFormatElement.UV2);
         boolean var15 = var10.contains(VertexFormatElement.NORMAL);
         class_4588 var16 = var1.method_73477(var9);
         Matrix4f var17 = var0.method_23760().method_23761();
         class_243[] var18 = new class_243[var7];
         class_243 var19 = null;

         for (int var20 = 0; var20 < var7; var20++) {
            class_243 var21 = (class_243)var2.get(var20);
            class_243 var22 = ((class_243)var2.get(Math.min(var20 + 1, var7 - 1))).method_1020((class_243)var2.get(Math.max(var20 - 1, 0))).method_1029();
            class_243 var23 = var22.method_1036(var8.method_1020(var21).method_1029());
            double var24 = var23.method_1033();
            class_243 var26 = var24 > 1.0E-4 ? var23.method_1021(1.0 / var24) : null;
            class_243 var27 = null;
            if (var19 != null) {
               class_243 var28 = var19.method_1020(var22.method_1021(var19.method_1026(var22)));
               if (var28.method_1027() > 1.0E-8) {
                  var27 = var28.method_1029();
               }
            }

            class_243 var39;
            if (var26 == null) {
               var39 = var27 != null ? var27 : new class_243(0.0, 1.0, 0.0);
            } else if (var27 == null) {
               var39 = var26;
            } else {
               double var29 = Math.min(1.0, Math.max(0.0, (var24 - 0.15) / 0.3));
               var29 = var29 * var29 * (3.0 - 2.0 * var29);
               class_243 var31 = var27.method_1021(1.0 - var29).method_1019(var26.method_1021(var29));
               var39 = var31.method_1027() > 1.0E-8 ? var31.method_1029() : var26;
            }

            if (var19 != null && var39.method_1026(var19) < 0.0) {
               var39 = var39.method_1021(-1.0);
            }

            var18[var20] = var39;
            var19 = var39;
         }

         int var33 = var5 & 16777215;
         int var34 = class_9848.method_61320(var5);
         double var35 = var4 * 0.5;

         for (int var36 = 0; var36 < var7 - 1; var36++) {
            float var25 = (float)var36 / (var7 - 1);
            float var37 = (float)(var36 + 1) / (var7 - 1);
            int var38 = bkctflqpmnptkckehdv(var34, var33, var3, var36, var25);
            int var40 = bkctflqpmnptkckehdv(var34, var33, var3, var36 + 1, var37);
            if (var38 >>> 24 != 0 || var40 >>> 24 != 0) {
               class_243 var42 = (class_243)var2.get(var36);
               class_243 var30 = (class_243)var2.get(var36 + 1);
               class_243 var43 = var18[var36].method_1021(var35 * bqyxddazzmwxujpdztu(var25));
               class_243 var32 = var18[var36 + 1].method_1021(var35 * bqyxddazzmwxujpdztu(var37));
               bkctflqpmnptkckehdv(
                  var16,
                  var17,
                  (float)(var42.field_1352 - var43.field_1352 - var8.field_1352),
                  (float)(var42.field_1351 - var43.field_1351 - var8.field_1351),
                  (float)(var42.field_1350 - var43.field_1350 - var8.field_1350),
                  0.0F,
                  0.5F,
                  var38,
                  var11,
                  var12,
                  var13,
                  var14,
                  var15
               );
               bkctflqpmnptkckehdv(
                  var16,
                  var17,
                  (float)(var30.field_1352 - var32.field_1352 - var8.field_1352),
                  (float)(var30.field_1351 - var32.field_1351 - var8.field_1351),
                  (float)(var30.field_1350 - var32.field_1350 - var8.field_1350),
                  0.0F,
                  0.5F,
                  var40,
                  var11,
                  var12,
                  var13,
                  var14,
                  var15
               );
               bkctflqpmnptkckehdv(
                  var16,
                  var17,
                  (float)(var30.field_1352 + var32.field_1352 - var8.field_1352),
                  (float)(var30.field_1351 + var32.field_1351 - var8.field_1351),
                  (float)(var30.field_1350 + var32.field_1350 - var8.field_1350),
                  1.0F,
                  0.5F,
                  var40,
                  var11,
                  var12,
                  var13,
                  var14,
                  var15
               );
               bkctflqpmnptkckehdv(
                  var16,
                  var17,
                  (float)(var42.field_1352 + var43.field_1352 - var8.field_1352),
                  (float)(var42.field_1351 + var43.field_1351 - var8.field_1351),
                  (float)(var42.field_1350 + var43.field_1350 - var8.field_1350),
                  1.0F,
                  0.5F,
                  var38,
                  var11,
                  var12,
                  var13,
                  var14,
                  var15
               );
            }
         }
      }
   }

   public static void benumylyzzmtucdkghr(class_4587 var0, class_4597 var1, List<class_243> var2, float var3, int var4, boolean var5) {
      if (var2 != null && var2.size() >= 2) {
         class_243 var6 = bmhjhibygxraoufyqjg();
         Matrix4f var7 = var0.method_23760().method_23761();
         class_4588 var8 = var1.method_73477(bticinoboxanyzcngyr());
         int var9 = class_9848.method_61327(var4);
         int var10 = class_9848.method_61329(var4);
         int var11 = class_9848.method_61331(var4);
         int var12 = class_9848.method_61320(var4);
         int var13 = var2.size();
         class_243[] var14 = new class_243[var13];
         float[] var15 = new float[var13];

         for (int var16 = 0; var16 < var13; var16++) {
            class_243 var17 = (class_243)var2.get(var16);
            class_243 var18 = ((class_243)var2.get(Math.min(var16 + 1, var13 - 1))).method_1020((class_243)var2.get(Math.max(var16 - 1, 0)));
            class_243 var19 = var18.method_1036(var6.method_1020(var17));
            double var20 = var19.method_1033();
            var14[var16] = var20 < 1.0E-6 ? new class_243(0.0, 1.0, 0.0) : var19.method_1021(1.0 / var20);
            float var22 = (float)var16 / (var13 - 1);
            var15[var16] = var5 ? Math.min(1.0F, Math.min(var22, 1.0F - var22) / 0.18F) : 1.0F;
         }

         double var29 = var3 * 0.5;

         for (int var30 = 0; var30 < var13 - 1; var30++) {
            class_243 var31 = (class_243)var2.get(var30);
            class_243 var32 = (class_243)var2.get(var30 + 1);

            for (int var21 = 0; var21 < bnynwtfkeompjeutmcy.length - 1; var21++) {
               float var33 = bulsefzejokotmhwcli[var21];
               float var23 = bulsefzejokotmhwcli[var21 + 1];

               for (byte var24 = -1; var24 <= 1; var24 += 2) {
                  double var25 = bnynwtfkeompjeutmcy[var21] * var29 * var24;
                  double var27 = bnynwtfkeompjeutmcy[var21 + 1] * var29 * var24;
                  bkctflqpmnptkckehdv(
                     var8, var7, var6, var31.method_1019(var14[var30].method_1021(var25)), var9, var10, var11, (int)(var12 * var33 * var15[var30])
                  );
                  bkctflqpmnptkckehdv(
                     var8, var7, var6, var31.method_1019(var14[var30].method_1021(var27)), var9, var10, var11, (int)(var12 * var23 * var15[var30])
                  );
                  bkctflqpmnptkckehdv(
                     var8, var7, var6, var32.method_1019(var14[var30 + 1].method_1021(var27)), var9, var10, var11, (int)(var12 * var23 * var15[var30 + 1])
                  );
                  bkctflqpmnptkckehdv(
                     var8, var7, var6, var32.method_1019(var14[var30 + 1].method_1021(var25)), var9, var10, var11, (int)(var12 * var33 * var15[var30 + 1])
                  );
               }
            }
         }
      }
   }

   public static void bfxqezogxjgsojjjzvw(class_4587 var0, class_4597 var1, List<class_243> var2, float var3, int var4, boolean var5) {
      if (var2 != null && var2.size() >= 2) {
         class_243 var6 = bmhjhibygxraoufyqjg();
         Matrix4f var7 = var0.method_23760().method_23761();
         class_4588 var8 = var1.method_73477(bticinoboxanyzcngyr());
         int var9 = class_9848.method_61327(var4);
         int var10 = class_9848.method_61329(var4);
         int var11 = class_9848.method_61331(var4);
         int var12 = class_9848.method_61320(var4);
         int var13 = var2.size();
         class_243[] var14 = new class_243[var13];
         class_243[] var15 = new class_243[var13];
         int[] var16 = new int[var13];

         for (int var17 = 0; var17 < var13; var17++) {
            class_243 var18 = (class_243)var2.get(var17);
            class_243 var19 = ((class_243)var2.get(Math.min(var17 + 1, var13 - 1))).method_1020((class_243)var2.get(Math.max(var17 - 1, 0)));
            class_243 var20 = var19.method_1036(var6.method_1020(var18));
            double var21 = var20.method_1033();
            var20 = var21 < 1.0E-6 ? new class_243(0.0, 1.0, 0.0) : var20.method_1021(1.0 / var21);
            double var23 = var5 ? (double)var17 / (var13 - 1) : 1.0;
            double var25 = var3 * 0.5 * (0.25 + 0.75 * var23);
            var14[var17] = var18.method_1019(var20.method_1021(var25));
            var15[var17] = var18.method_1020(var20.method_1021(var25));
            var16[var17] = (int)(var12 * (var5 ? var23 * var23 : 1.0));
         }

         for (int var27 = 0; var27 < var13 - 1; var27++) {
            bkctflqpmnptkckehdv(var8, var7, var6, var14[var27], var9, var10, var11, var16[var27]);
            bkctflqpmnptkckehdv(var8, var7, var6, var15[var27], var9, var10, var11, var16[var27]);
            bkctflqpmnptkckehdv(var8, var7, var6, var15[var27 + 1], var9, var10, var11, var16[var27 + 1]);
            bkctflqpmnptkckehdv(var8, var7, var6, var14[var27 + 1], var9, var10, var11, var16[var27 + 1]);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_4588 var0, Matrix4f var1, class_243 var2, class_243 var3, int var4, int var5, int var6, int var7) {
      var0.method_22918(
            var1, (float)(var3.field_1352 - var2.field_1352), (float)(var3.field_1351 - var2.field_1351), (float)(var3.field_1350 - var2.field_1350)
         )
         .method_1336(var4, var5, var6, var7);
   }

   public static bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr bluwfuyzwvodhlyqzre() {
      class_4184 var0 = buuqszcwamrgkayluel.field_1773.method_19418();
      class_243 var1 = var0.method_71156();
      Vector3f var2 = var0.method_23767().transform(new Vector3f(1.0F, 0.0F, 0.0F));
      Vector3f var3 = var0.method_23767().transform(new Vector3f(0.0F, 1.0F, 0.0F));
      return new bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr(var1.field_1352, var1.field_1351, var1.field_1350, var2.x, var2.y, var2.z, var3.x, var3.y, var3.z);
   }

   public static void bkctflqpmnptkckehdv(
      class_4587 var0,
      class_4597 var1,
      List<class_243> var2,
      int[] var3,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var4,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var5,
      bvnzeoacxveukyzsydh.bqvfnbleutdmpguxhqn var6,
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var7
   ) {
      if (var0 != null && var1 != null) {
         bvnzeoacxveukyzsydh.bkctflqpmnptkckehdv(
            new bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2, var3), var4, var5, var6, var7, new bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(var0, var1, var4)
         );
      }
   }

   public static void bkctflqpmnptkckehdv(
      class_4587 var0,
      class_4597 var1,
      List<class_243> var2,
      int[] var3,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var4,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var5,
      bvnzeoacxveukyzsydh.bfxqezogxjgsojjjzvw var6,
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var7
   ) {
      if (var0 != null && var1 != null) {
         bvnzeoacxveukyzsydh.bkctflqpmnptkckehdv(
            new bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2, var3), var4, var5, var6, var7, new bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(var0, var1, var4)
         );
      }
   }

   public static void bkctflqpmnptkckehdv(
      class_4587 var0,
      class_4597 var1,
      List<class_243> var2,
      int[] var3,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var4,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var5,
      bvnzeoacxveukyzsydh.bvvjsfohvxmiundfxqx var6,
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var7
   ) {
      if (var0 != null && var1 != null) {
         bvnzeoacxveukyzsydh.bkctflqpmnptkckehdv(
            new bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2, var3), var4, var5, var6, var7, new bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(var0, var1, var4)
         );
      }
   }

   public static int bkctflqpmnptkckehdv(
      class_4587 var0,
      class_4597 var1,
      List<class_243> var2,
      int[] var3,
      float[] var4,
      double var5,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var7,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var8,
      bvnzeoacxveukyzsydh.bvgzgwrclrwtmyyzdmz var9,
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var10
   ) {
      if (var0 != null && var1 != null) {
         boolean var11 = bmhcdmnyrsojsrtmatw();
         boolean var12 = bfvocbusdehjxkgkbwj();

         int var13;
         try {
            bztadlqujknlfqntywz(true);
            byfbkffefszbolnfgdo(!throughWalls);
            var13 = bvnzeoacxveukyzsydh.bkctflqpmnptkckehdv(
               new bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(new bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2, var3), var4, var5),
               var7,
               var8,
               var9,
               var10,
               new bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(var0, var1, var7)
            );
         } finally {
            byfbkffefszbolnfgdo(var12);
            bztadlqujknlfqntywz(var11);
         }

         return var13;
      } else {
         return 0;
      }
   }

   public static void bkctflqpmnptkckehdv(
      class_4587 var0,
      class_4597 var1,
      List<class_243> var2,
      int[] var3,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var4,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var5,
      bvnzeoacxveukyzsydh.bgwhwihbukxgcmfkmlw var6,
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var7
   ) {
      if (var0 != null && var1 != null) {
         bvnzeoacxveukyzsydh.bkctflqpmnptkckehdv(
            new bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2, var3), var4, var5, var6, var7, new bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(var0, var1, var4)
         );
      }
   }

   public static void bkctflqpmnptkckehdv(
      class_4587 var0,
      class_4597 var1,
      List<class_243> var2,
      int[] var3,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var4,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var5,
      bvnzeoacxveukyzsydh.benumylyzzmtucdkghr var6,
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var7
   ) {
      if (var0 != null && var1 != null) {
         bvnzeoacxveukyzsydh.bkctflqpmnptkckehdv(
            new bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2, var3), var4, var5, var6, var7, new bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(var0, var1, var4)
         );
      }
   }

   public static void bkctflqpmnptkckehdv(
      class_4587 var0,
      class_4597 var1,
      List<class_243> var2,
      int[] var3,
      float var4,
      float var5,
      float var6,
      float var7,
      boolean var8,
      float var9,
      float var10,
      float var11
   ) {
      if (var2 != null
         && var3 != null
         && Float.isFinite(var4)
         && !(var4 <= 0.0F)
         && Float.isFinite(var5)
         && Float.isFinite(var6)
         && Float.isFinite(var7)
         && Float.isFinite(var9)
         && Float.isFinite(var10)
         && Float.isFinite(var11)) {
         int var12 = Math.min(513, Math.min(var2.size(), var3.length));
         if (var12 >= 2) {
            class_243 var13 = bmhjhibygxraoufyqjg();
            if (buyqnnfipfccvsmjvwp(var13)) {
               Matrix4f var14 = var0.method_23760().method_23761();
               class_4588 var15 = var1.method_73477(bticinoboxanyzcngyr());
               var5 = Math.max(0.0F, Math.min(0.45F, var5));
               float var16 = Math.max(0.0F, Math.min(0.18F, var7 * 0.12F));

               for (int var17 = 0; var17 < var12 - 1; var17++) {
                  class_243 var18 = (class_243)var2.get(var17);
                  class_243 var19 = (class_243)var2.get(var17 + 1);
                  if (buyqnnfipfccvsmjvwp(var18) && buyqnnfipfccvsmjvwp(var19)) {
                     double var20 = var19.field_1352 - var18.field_1352;
                     double var22 = var19.field_1351 - var18.field_1351;
                     double var24 = var19.field_1350 - var18.field_1350;
                     double var26 = var20 * var20 + var22 * var22 + var24 * var24;
                     if (Double.isFinite(var26) && !(var26 < 1.0E-10) && !(var26 > 144.0)) {
                        int var28 = var3[var17];
                        int var29 = var3[var17 + 1];
                        if ((var28 | var29) >>> 24 != 0) {
                           float var30 = (float)var17 / (var12 - 1);
                           float var31 = (float)(var17 + 1) / (var12 - 1);
                           float var32 = var4 * (var8 ? 0.18F + 0.82F * var30 : 1.0F);
                           float var33 = var4 * (var8 ? 0.18F + 0.82F * var31 : 1.0F);
                           boolean var34 = var20 * var20 + var24 * var24 < var26 * 0.04;
                           double var35 = 0.0;
                           double var37 = var32;
                           double var39 = 0.0;
                           double var41 = 0.0;
                           double var43 = var33;
                           double var45 = 0.0;
                           double var47 = var9 * Math.sin(var10 + var30 * Math.PI * 2.0 * var11);
                           double var49 = var9 * Math.sin(var10 + var31 * Math.PI * 2.0 * var11);
                           if (var34) {
                              double var51 = var13.field_1352 - (var18.field_1352 + var19.field_1352) * 0.5;
                              double var53 = var13.field_1350 - (var18.field_1350 + var19.field_1350) * 0.5;
                              double var55 = Math.hypot(var51, var53);
                              double var57 = var55 > 1.0E-6 ? -var53 / var55 : 1.0;
                              double var59 = var55 > 1.0E-6 ? var51 / var55 : 0.0;
                              var35 = var57 * var32;
                              var37 = var47 * 0.35;
                              var39 = var59 * var32;
                              var41 = var57 * var33;
                              var43 = var49 * 0.35;
                              var45 = var59 * var33;
                           } else if (var9 > 0.0F) {
                              class_243 var66 = (class_243)var2.get(Math.max(0, var17 - 1));
                              class_243 var52 = (class_243)var2.get(Math.min(var12 - 1, var17 + 2));
                              if (!buyqnnfipfccvsmjvwp(var66)) {
                                 var66 = var18;
                              }

                              if (!buyqnnfipfccvsmjvwp(var52)) {
                                 var52 = var19;
                              }

                              double var71 = var19.field_1352 - var66.field_1352;
                              double var73 = var19.field_1350 - var66.field_1350;
                              double var75 = var52.field_1352 - var18.field_1352;
                              double var76 = var52.field_1350 - var18.field_1350;
                              double var61 = Math.hypot(var71, var73);
                              double var63 = Math.hypot(var75, var76);
                              if (!Double.isFinite(var61) || var61 < 1.0E-6) {
                                 var71 = var20;
                                 var73 = var24;
                                 var61 = Math.hypot(var20, var24);
                              }

                              if (!Double.isFinite(var63) || var63 < 1.0E-6) {
                                 var75 = var20;
                                 var76 = var24;
                                 var63 = Math.hypot(var20, var24);
                              }

                              var35 = -var73 / var61 * var47;
                              var39 = var71 / var61 * var47;
                              var41 = -var76 / var63 * var49;
                              var45 = var75 / var63 * var49;
                           }

                           for (int var67 = 0; var67 < 4; var67++) {
                              float var69 = bvgzgwrclrwtmyyzdmz(var67, var5);
                              float var72 = bvgzgwrclrwtmyyzdmz(var67 + 1, var5);
                              if (!(var72 - var69 < 1.0E-6F)) {
                                 float var54 = var5 > 0.0F && var67 == 0 ? 0.0F : 1.0F;
                                 float var74 = var5 > 0.0F && var67 == 3 ? 0.0F : 1.0F;
                                 bkctflqpmnptkckehdv(
                                    var15,
                                    var14,
                                    var13,
                                    var18,
                                    var19,
                                    var35,
                                    var37,
                                    var39,
                                    var41,
                                    var43,
                                    var45,
                                    var34,
                                    var69,
                                    var72,
                                    var69,
                                    var72,
                                    var28,
                                    var29,
                                    var54,
                                    var74
                                 );
                              }
                           }

                           if (var16 > 0.001F && var6 > 0.0F) {
                              float var68 = Math.min(1.0F, var6 / var32);
                              float var70 = Math.min(1.0F, var6 / var33);
                              bkctflqpmnptkckehdv(
                                 var15,
                                 var14,
                                 var13,
                                 var18,
                                 var19,
                                 var35,
                                 var37,
                                 var39,
                                 var41,
                                 var43,
                                 var45,
                                 var34,
                                 -var68,
                                 var5,
                                 -var70,
                                 var5,
                                 var28,
                                 var29,
                                 0.0F,
                                 var16
                              );
                              bkctflqpmnptkckehdv(
                                 var15,
                                 var14,
                                 var13,
                                 var18,
                                 var19,
                                 var35,
                                 var37,
                                 var39,
                                 var41,
                                 var43,
                                 var45,
                                 var34,
                                 1.0F - var5,
                                 1.0F + var68,
                                 1.0F - var5,
                                 1.0F + var70,
                                 var28,
                                 var29,
                                 var16,
                                 0.0F
                              );
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static float bvgzgwrclrwtmyyzdmz(int var0, float var1) {
      return switch (var0) {
         case 0 -> 0.0F;
         case 1 -> var1;
         case 2 -> 0.5F;
         case 3 -> 1.0F - var1;
         default -> 1.0F;
      };
   }

   private static void bkctflqpmnptkckehdv(
      class_4588 var0,
      Matrix4f var1,
      class_243 var2,
      class_243 var3,
      class_243 var4,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      boolean var17,
      float var18,
      float var19,
      float var20,
      float var21,
      int var22,
      int var23,
      float var24,
      float var25
   ) {
      float var26 = var17 ? -0.5F : 0.0F;
      bkctflqpmnptkckehdv(
         var0,
         var1,
         var2,
         var3.field_1352 + var5 * (var18 + var26),
         var3.field_1351 + var7 * (var18 + var26),
         var3.field_1350 + var9 * (var18 + var26),
         bhchzcpptyvoksmewkr(var22, var24)
      );
      bkctflqpmnptkckehdv(
         var0,
         var1,
         var2,
         var3.field_1352 + var5 * (var19 + var26),
         var3.field_1351 + var7 * (var19 + var26),
         var3.field_1350 + var9 * (var19 + var26),
         bhchzcpptyvoksmewkr(var22, var25)
      );
      bkctflqpmnptkckehdv(
         var0,
         var1,
         var2,
         var4.field_1352 + var11 * (var21 + var26),
         var4.field_1351 + var13 * (var21 + var26),
         var4.field_1350 + var15 * (var21 + var26),
         bhchzcpptyvoksmewkr(var23, var25)
      );
      bkctflqpmnptkckehdv(
         var0,
         var1,
         var2,
         var4.field_1352 + var11 * (var20 + var26),
         var4.field_1351 + var13 * (var20 + var26),
         var4.field_1350 + var15 * (var20 + var26),
         bhchzcpptyvoksmewkr(var23, var24)
      );
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_243 var2, double var3, float var5, float var6, float var7, int var8, int var9) {
      if (buyqnnfipfccvsmjvwp(var2)
         && Double.isFinite(var3)
         && !(var3 <= 0.0)
         && Float.isFinite(var5)
         && Float.isFinite(var6)
         && Float.isFinite(var7)
         && class_9848.method_61320(var8) != 0) {
         var9 = Math.max(24, Math.min(64, var9));
         double var10 = Math.max(0.004, var5 * 0.5);
         double var12 = Math.max(0.0, var6);
         float var14 = Math.max(0.0F, Math.min(0.65F, var7 * 0.65F));
         class_243 var15 = bmhjhibygxraoufyqjg();
         if (buyqnnfipfccvsmjvwp(var15)) {
            Matrix4f var16 = var0.method_23760().method_23761();
            class_4588 var17 = var1.method_73477(bticinoboxanyzcngyr());

            for (int var18 = 0; var18 < 4; var18++) {
               double var19 = Math.max(0.0, var3 + benumylyzzmtucdkghr(var18, var10, var12));
               double var21 = Math.max(0.0, var3 + benumylyzzmtucdkghr(var18 + 1, var10, var12));
               if (!(var21 - var19 < 1.0E-6)) {
                  int var23 = bhchzcpptyvoksmewkr(var8, bssjifcbliuubueddkh(var18, var14));
                  int var24 = bhchzcpptyvoksmewkr(var8, bssjifcbliuubueddkh(var18 + 1, var14));
                  if ((var23 | var24) >>> 24 != 0) {
                     for (int var25 = 0; var25 < var9; var25++) {
                        double var26 = (Math.PI * 2) * var25 / var9;
                        double var28 = (Math.PI * 2) * (var25 + 1) / var9;
                        double var30 = Math.cos(var26);
                        double var32 = Math.sin(var26);
                        double var34 = Math.cos(var28);
                        double var36 = Math.sin(var28);
                        bkctflqpmnptkckehdv(var17, var16, var15, var2.field_1352 + var30 * var19, var2.field_1351, var2.field_1350 + var32 * var19, var23);
                        bkctflqpmnptkckehdv(var17, var16, var15, var2.field_1352 + var30 * var21, var2.field_1351, var2.field_1350 + var32 * var21, var24);
                        bkctflqpmnptkckehdv(var17, var16, var15, var2.field_1352 + var34 * var21, var2.field_1351, var2.field_1350 + var36 * var21, var24);
                        bkctflqpmnptkckehdv(var17, var16, var15, var2.field_1352 + var34 * var19, var2.field_1351, var2.field_1350 + var36 * var19, var23);
                     }
                  }
               }
            }
         }
      }
   }

   private static double benumylyzzmtucdkghr(int var0, double var1, double var3) {
      return switch (var0) {
         case 0 -> -var1 - var3;
         case 1 -> -var1;
         case 2 -> 0.0;
         case 3 -> var1;
         default -> var1 + var3;
      };
   }

   private static float bssjifcbliuubueddkh(int var0, float var1) {
      return var0 == 2 ? 1.0F : (var0 != 1 && var0 != 3 ? 0.0F : var1);
   }

   private static int bhchzcpptyvoksmewkr(int var0, float var1) {
      return (int)(class_9848.method_61320(var0) * Math.max(0.0F, Math.min(1.0F, var1))) << 24 | var0 & 16777215;
   }

   private static boolean buyqnnfipfccvsmjvwp(class_243 var0) {
      return var0 != null && Double.isFinite(var0.field_1352) && Double.isFinite(var0.field_1351) && Double.isFinite(var0.field_1350);
   }

   private static void bkctflqpmnptkckehdv(class_4588 var0, Matrix4f var1, class_243 var2, double var3, double var5, double var7, int var9) {
      var0.method_22918(var1, (float)(var3 - var2.field_1352), (float)(var5 - var2.field_1351), (float)(var7 - var2.field_1350))
         .method_1336(class_9848.method_61327(var9), class_9848.method_61329(var9), class_9848.method_61331(var9), class_9848.method_61320(var9));
   }

   public static void benumylyzzmtucdkghr(class_4587 var0, class_4597 var1, class_243 var2, int var3) {
      bkctflqpmnptkckehdv(var0, var1, var2, var3, var3, 2.0F);
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_243 var2, int var3, int var4, float var5) {
      class_243 var6 = bmhjhibygxraoufyqjg();
      float var7 = (float)(var2.field_1352 - var6.field_1352);
      float var8 = (float)(var2.field_1351 - var6.field_1351);
      float var9 = (float)(var2.field_1350 - var6.field_1350);
      if (!(var7 * var7 + var8 * var8 + var9 * var9 < 1.0E-6F)) {
         Vector3f var10 = buuqszcwamrgkayluel.field_1773.method_19418().method_23767().transform(new Vector3f(0.0F, 0.0F, -0.1F));
         class_4665 var11 = var0.method_23760();
         class_4588 var12 = var1.method_73477(bisjehmvssfsqiytwdc());
         float var13 = Math.max(0.5F, var5);
         if (var3 == var4 || !bkctflqpmnptkckehdv(var12, var11, var10, var7, var8, var9, var13, var3, var4)) {
            bkctflqpmnptkckehdv(var12, var11, var10.x, var10.y, var10.z, var7, var8, var9, var13, var3, var4);
            bkctflqpmnptkckehdv(var12, var11, var7, var8, var9, var7, var8, var9, var13, 0, 0, 0, 0);
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(
      class_4588 var0, class_4665 var1, Vector3f var2, float var3, float var4, float var5, float var6, int var7, int var8
   ) {
      float var9 = (var2.x * var3 + var2.y * var4 + var2.z * var5) / 0.1F;
      if (Float.isFinite(var9) && !(var9 <= 0.0F)) {
         float var10 = var2.x;
         float var11 = var2.y;
         float var12 = var2.z;
         int var13 = var7;

         for (int var14 = 1; var14 <= 8; var14++) {
            float var15 = var14 / 8.0F;
            float var16 = var15 * 0.1F;
            float var17 = var16 / (var16 + (1.0F - var15) * var9);
            float var18 = 1.0F - var17;
            float var19 = var18 * var2.x + var17 * var3;
            float var20 = var18 * var2.y + var17 * var4;
            float var21 = var18 * var2.z + var17 * var5;
            int var22 = class_9848.method_61319(var15, var7, var8);
            bkctflqpmnptkckehdv(var0, var1, var10, var11, var12, var19, var20, var21, var6, var13, var22);
            var10 = var19;
            var11 = var20;
            var12 = var21;
            var13 = var22;
         }

         return true;
      } else {
         return false;
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, List<class_243> var2, int var3, float var4) {
      if (var2 != null && var2.size() >= 2) {
         class_243 var5 = bmhjhibygxraoufyqjg();
         class_4665 var6 = var0.method_23760();
         class_4588 var7 = var1.method_73477(bisjehmvssfsqiytwdc());
         int var8 = class_9848.method_61327(var3);
         int var9 = class_9848.method_61329(var3);
         int var10 = class_9848.method_61331(var3);
         int var11 = class_9848.method_61320(var3);
         class_243 var12 = (class_243)var2.get(0);

         for (int var13 = 1; var13 < var2.size(); var13++) {
            class_243 var14 = (class_243)var2.get(var13);
            bkctflqpmnptkckehdv(
               var7,
               var6,
               (float)(var12.field_1352 - var5.field_1352),
               (float)(var12.field_1351 - var5.field_1351),
               (float)(var12.field_1350 - var5.field_1350),
               (float)(var14.field_1352 - var5.field_1352),
               (float)(var14.field_1351 - var5.field_1351),
               (float)(var14.field_1350 - var5.field_1350),
               var4,
               var8,
               var9,
               var10,
               var11
            );
            var12 = var14;
         }

         if ((var2.size() - 1 & 1) == 1) {
            float var16 = (float)(var12.field_1352 - var5.field_1352);
            float var17 = (float)(var12.field_1351 - var5.field_1351);
            float var15 = (float)(var12.field_1350 - var5.field_1350);
            bkctflqpmnptkckehdv(var7, var6, var16, var17, var15, var16, var17, var15, var4, var8, var9, var10, 0);
         }
      }
   }

   public static void benumylyzzmtucdkghr(class_4587 var0, class_4597 var1, List<class_243> var2, int var3, float var4) {
      if (var2 != null && var2.size() >= 2) {
         class_243 var5 = bmhjhibygxraoufyqjg();
         class_4665 var6 = var0.method_23760();
         class_4588 var7 = var1.method_73477(bisjehmvssfsqiytwdc());
         int var8 = class_9848.method_61327(var3);
         int var9 = class_9848.method_61329(var3);
         int var10 = class_9848.method_61331(var3);
         int var11 = class_9848.method_61320(var3);
         int var12 = var2.size() / 2;

         for (int var13 = 0; var13 < var12; var13++) {
            class_243 var14 = (class_243)var2.get(var13 * 2);
            class_243 var15 = (class_243)var2.get(var13 * 2 + 1);
            bkctflqpmnptkckehdv(
               var7,
               var6,
               (float)(var14.field_1352 - var5.field_1352),
               (float)(var14.field_1351 - var5.field_1351),
               (float)(var14.field_1350 - var5.field_1350),
               (float)(var15.field_1352 - var5.field_1352),
               (float)(var15.field_1351 - var5.field_1351),
               (float)(var15.field_1350 - var5.field_1350),
               var4,
               var8,
               var9,
               var10,
               var11
            );
         }

         if ((var12 & 1) == 1) {
            class_243 var17 = (class_243)var2.get(var12 * 2 - 1);
            float var18 = (float)(var17.field_1352 - var5.field_1352);
            float var19 = (float)(var17.field_1351 - var5.field_1351);
            float var16 = (float)(var17.field_1350 - var5.field_1350);
            bkctflqpmnptkckehdv(var7, var6, var18, var19, var16, var18, var19, var16, var4, var8, var9, var10, 0);
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, List<class_243> var2, int[] var3, float var4) {
      if (var2 != null && var3 != null && var2.size() >= 2 && var3.length >= var2.size()) {
         class_243 var5 = bmhjhibygxraoufyqjg();
         class_4665 var6 = var0.method_23760();
         class_4588 var7 = var1.method_73477(bisjehmvssfsqiytwdc());
         class_243 var8 = (class_243)var2.get(0);

         for (int var9 = 1; var9 < var2.size(); var9++) {
            class_243 var10 = (class_243)var2.get(var9);
            bkctflqpmnptkckehdv(
               var7,
               var6,
               (float)(var8.field_1352 - var5.field_1352),
               (float)(var8.field_1351 - var5.field_1351),
               (float)(var8.field_1350 - var5.field_1350),
               (float)(var10.field_1352 - var5.field_1352),
               (float)(var10.field_1351 - var5.field_1351),
               (float)(var10.field_1350 - var5.field_1350),
               var4,
               var3[var9 - 1],
               var3[var9]
            );
            var8 = var10;
         }

         if ((var2.size() - 1 & 1) == 1) {
            float var13 = (float)(var8.field_1352 - var5.field_1352);
            float var14 = (float)(var8.field_1351 - var5.field_1351);
            float var11 = (float)(var8.field_1350 - var5.field_1350);
            int var12 = var3[var2.size() - 1] & 16777215;
            bkctflqpmnptkckehdv(var7, var6, var13, var14, var11, var13, var14, var11, var4, var12, var12);
         }
      }
   }

   public static void bfxqezogxjgsojjjzvw(class_4587 var0, class_4597 var1, List<class_243> var2, int var3, float var4) {
      if (var2 != null && !var2.isEmpty()) {
         class_243 var5 = bmhjhibygxraoufyqjg();
         class_4665 var6 = var0.method_23760();
         class_4588 var7 = var1.method_73477(bisjehmvssfsqiytwdc());
         int var8 = class_9848.method_61327(var3);
         int var9 = class_9848.method_61329(var3);
         int var10 = class_9848.method_61331(var3);
         int var11 = class_9848.method_61320(var3);
         float var12 = var4 * 0.5F;

         for (class_243 var14 : var2) {
            float var15 = (float)(var14.field_1352 - var5.field_1352);
            float var16 = (float)(var14.field_1351 - var5.field_1351);
            float var17 = (float)(var14.field_1350 - var5.field_1350);
            bkctflqpmnptkckehdv(var7, var6, var15 - var12, var16, var17, var15 + var12, var16, var17, var4, var8, var9, var10, var11);
            bkctflqpmnptkckehdv(var7, var6, var15, var16 - var12, var17, var15, var16 + var12, var17, var4, var8, var9, var10, var11);
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_243 var2, int var3, float var4, float var5) {
      class_243 var6 = bmhjhibygxraoufyqjg();
      class_4665 var7 = var0.method_23760();
      class_4588 var8 = var1.method_73477(bisjehmvssfsqiytwdc());
      int var9 = class_9848.method_61327(var3);
      int var10 = class_9848.method_61329(var3);
      int var11 = class_9848.method_61331(var3);
      int var12 = class_9848.method_61320(var3);
      float var13 = (float)(var2.field_1352 - var6.field_1352);
      float var14 = (float)(var2.field_1351 - var6.field_1351);
      float var15 = (float)(var2.field_1350 - var6.field_1350);
      bkctflqpmnptkckehdv(var8, var7, var13 - var4, var14, var15, var13 + var4, var14, var15, var5, var9, var10, var11, var12);
      bkctflqpmnptkckehdv(var8, var7, var13, var14 - var4, var15, var13, var14 + var4, var15, var5, var9, var10, var11, var12);
   }

   private static class_1921 benumylyzzmtucdkghr(class_2960 var0, boolean var1, boolean var2) {
      String var3 = var0 + "|" + (var1 ? "glow" : "skin") + (var2 ? "_overlay" : "_depth");
      class_1921 var4 = (class_1921)bbjvabvafnmzzunlzjp.get(var3);
      if (var4 != null) {
         return var4;
      } else {
         var4 = RenderTypeInvoker.bullet$create(
            "bullet_player_ghost_" + var3, class_12247.method_75927(bhxqotgssmnhsolyerz(var1, var2)).method_75934("Sampler0", var0).method_75938()
         );
         bbjvabvafnmzzunlzjp.put(var3, var4);
         return var4;
      }
   }

   private static RenderPipeline bhxqotgssmnhsolyerz(boolean var0, boolean var1) {
      int var2 = (var0 ? 1 : 0) | (var1 ? 2 : 0);
      RenderPipeline var3 = (RenderPipeline)bgxaiuiqpgecrhexkxs.get(var2);
      if (var3 != null) {
         return var3;
      } else {
         Builder var4 = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56912)})
            .withLocation("bulletclient/player_ghost_" + (var0 ? "glow" : "skin") + (var1 ? "_overlay" : "_depth"))
            .withCull(true);
         var4.withBlend(var0 ? BlendFunction.ADDITIVE : BlendFunction.TRANSLUCENT);
         var4.withDepthTestFunction(var1 ? bcbyajkkcqarbasrcwm : DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false);
         var3 = var4.build();
         bgxaiuiqpgecrhexkxs.put(var2, var3);
         return var3;
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_2960 var2, float[] var3, int var4, boolean var5) {
      if (var3 != null && var3.length != 0 && var3.length % 32 == 0 && var4 >>> 24 != 0) {
         class_1921 var6 = benumylyzzmtucdkghr(var2, var5, throughWalls);
         VertexFormat var7 = var6.method_23031();
         class_4588 var8 = var1.method_73477(var6);
         boolean var9 = var7.contains(VertexFormatElement.COLOR);
         boolean var10 = var7.contains(VertexFormatElement.UV0);
         boolean var11 = var7.contains(VertexFormatElement.UV1);
         boolean var12 = var7.contains(VertexFormatElement.UV2);
         boolean var13 = var7.contains(VertexFormatElement.NORMAL);

         for (byte var14 = 0; var14 < var3.length; var14 += 8) {
            class_4588 var15 = var8.method_56824(var0.method_23760(), var3[var14], var3[var14 + 1], var3[var14 + 2]);
            if (var9) {
               var15.method_39415(var4);
            }

            if (var10) {
               var15.method_22913(var3[var14 + 3], var3[var14 + 4]);
            }

            if (var11) {
               var15.method_22922(class_4608.field_21444);
            }

            if (var12) {
               var15.method_60803(15728880);
            }

            if (var13) {
               var15.method_60831(var0.method_23760(), var3[var14 + 5], var3[var14 + 6], var3[var14 + 7]);
            }
         }
      }
   }

   private static class_1921 bjudnacogpdbrocromj() {
      class_1921 var0 = throughWalls ? bcpmgfcqyhbufolejrk : bxirjlpxnbxiezywdpy;
      if (var0 != null) {
         return var0;
      } else {
         RenderPipeline var1 = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56912)})
            .withLocation(throughWalls ? "bulletclient/xray_model_nodepth" : "bulletclient/xray_model_depth")
            .withBlend((BlendFunction)class_10799.field_56906.getBlendFunction().orElseThrow())
            .withDepthTestFunction(throughWalls ? bcbyajkkcqarbasrcwm : DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(true)
            .build();
         class_1921 var2 = RenderTypeInvoker.bullet$create(
            throughWalls ? "bullet_xray_model_nodepth" : "bullet_xray_model_depth",
            class_12247.method_75927(var1).method_75934("Sampler0", class_1059.field_5275).method_75938()
         );
         if (throughWalls) {
            bcpmgfcqyhbufolejrk = var2;
         } else {
            bxirjlpxnbxiezywdpy = var2;
         }

         return var2;
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4598 var1, class_2338 var2, class_2680 var3, List<class_777> var4, float var5) {
      if (!var4.isEmpty() && !(var5 <= 0.0F)) {
         class_243 var6 = bmhjhibygxraoufyqjg();
         var0.method_22903();

         try {
            var0.method_22904(var2.method_10263() - var6.field_1352, var2.method_10264() - var6.field_1351, var2.method_10260() - var6.field_1350);
            class_4588 var7 = var1.method_73477(bjudnacogpdbrocromj());
            int var8 = Math.round(Math.min(1.0F, var5) * 255.0F);

            for (class_777 var10 : var4) {
               int var11 = var10.method_3360()
                  ? buuqszcwamrgkayluel.method_1505().method_1697(var3, buuqszcwamrgkayluel.field_1687, var2, var10.comp_3722())
                  : 16777215;
               var7.method_22919(
                  var0.method_23760(),
                  var10,
                  (var11 >>> 16 & 0xFF) / 255.0F,
                  (var11 >>> 8 & 0xFF) / 255.0F,
                  (var11 & 0xFF) / 255.0F,
                  var8 / 255.0F,
                  15728880,
                  class_4608.field_21444
               );
            }
         } finally {
            var0.method_22909();
         }
      }
   }

   public static void bfxqezogxjgsojjjzvw(class_4598 var0) {
      if (bcpmgfcqyhbufolejrk != null) {
         var0.method_22994(bcpmgfcqyhbufolejrk);
      }

      if (bxirjlpxnbxiezywdpy != null) {
         var0.method_22994(bxirjlpxnbxiezywdpy);
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_243 var2, String var3, int var4) {
      class_243 var5 = bmhjhibygxraoufyqjg();
      var0.method_22903();
      var0.method_22904(var2.field_1352 - var5.field_1352, var2.field_1351 - var5.field_1351, var2.field_1350 - var5.field_1350);
      var0.method_22907(buuqszcwamrgkayluel.field_1773.method_19418().method_23767());
      var0.method_22905(-0.02F, -0.02F, 0.02F);
      buuqszcwamrgkayluel.field_1772
         .method_27521(
            var3,
            -buuqszcwamrgkayluel.field_1772.method_1727(var3) / 2.0F,
            0.0F,
            var4,
            true,
            var0.method_23760().method_23761(),
            var1,
            throughWalls ? class_6415.field_33994 : class_6415.field_33993,
            -1342177280,
            15728880
         );
      var0.method_22909();
   }

   public static void bkctflqpmnptkckehdv(class_4597 var0) {
      if (var0 instanceof class_4598 var1) {
         var1.method_22994(bticinoboxanyzcngyr());
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_243 var2, float[] var3, int[] var4, int var5) {
      if (var5 > 0) {
         class_243 var6 = bmhjhibygxraoufyqjg();
         float var7 = (float)(var2.field_1352 - var6.field_1352);
         float var8 = (float)(var2.field_1351 - var6.field_1351);
         float var9 = (float)(var2.field_1350 - var6.field_1350);
         Matrix4f var10 = var0.method_23760().method_23761();
         class_4588 var11 = var1.method_73477(bticinoboxanyzcngyr());

         for (int var12 = 0; var12 < var5; var12++) {
            int var13 = var12 * 9;
            int var14 = var12 * 3;

            for (int var15 = 0; var15 < 4; var15++) {
               int var16 = var15 < 3 ? var15 : 2;
               int var17 = var4[var14 + var16];
               var11.method_22918(var10, var7 + var3[var13 + var16 * 3], var8 + var3[var13 + var16 * 3 + 1], var9 + var3[var13 + var16 * 3 + 2])
                  .method_1336(class_9848.method_61327(var17), class_9848.method_61329(var17), class_9848.method_61331(var17), class_9848.method_61320(var17));
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_4588 var0,
      class_4665 var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      int var11,
      int var12
   ) {
      Vector3f var13 = new Vector3f(var5 - var2, var6 - var3, var7 - var4);
      if (var13.lengthSquared() < 1.0E-9F) {
         var13.set(0.0F, 1.0F, 0.0F);
      } else {
         var13.normalize();
      }

      var0.method_56824(var1, var2, var3, var4).method_1336(var9, var10, var11, var12).method_60831(var1, var13.x, var13.y, var13.z).method_75298(var8);
      var0.method_56824(var1, var5, var6, var7).method_1336(var9, var10, var11, var12).method_60831(var1, var13.x, var13.y, var13.z).method_75298(var8);
   }

   private static void bkctflqpmnptkckehdv(
      class_4588 var0, class_4665 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10
   ) {
      Vector3f var11 = new Vector3f(var5 - var2, var6 - var3, var7 - var4);
      if (var11.lengthSquared() < 1.0E-9F) {
         var11.set(0.0F, 1.0F, 0.0F);
      } else {
         var11.normalize();
      }

      var0.method_56824(var1, var2, var3, var4)
         .method_1336(class_9848.method_61327(var9), class_9848.method_61329(var9), class_9848.method_61331(var9), class_9848.method_61320(var9))
         .method_60831(var1, var11.x, var11.y, var11.z)
         .method_75298(var8);
      var0.method_56824(var1, var5, var6, var7)
         .method_1336(class_9848.method_61327(var10), class_9848.method_61329(var10), class_9848.method_61331(var10), class_9848.method_61320(var10))
         .method_60831(var1, var11.x, var11.y, var11.z)
         .method_75298(var8);
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_243 var2, float var3, int var4, int var5, float var6) {
      class_243 var7 = bmhjhibygxraoufyqjg();
      class_4184 var8 = buuqszcwamrgkayluel.field_1773.method_19418();
      var0.method_22903();
      var0.method_22904(var2.field_1352 - var7.field_1352, var2.field_1351 - var7.field_1351, var2.field_1350 - var7.field_1350);
      var0.method_22907(var8.method_23767());
      var0.method_22905(-0.025F * var6, -0.025F * var6, 0.025F * var6);
      Matrix4f var9 = var0.method_23760().method_23761();
      class_4588 var10 = var1.method_73477(bticinoboxanyzcngyr());
      float var11 = 9.0F;
      float var12 = 1.6F;
      bkctflqpmnptkckehdv(var10, var9, -var11, 0.0F, var11, var12, var5);
      float var13 = -var11 + 2.0F * var11 * Math.max(0.0F, Math.min(1.0F, var3));
      bkctflqpmnptkckehdv(var10, var9, -var11, 0.0F, var13, var12, var4);
      var0.method_22909();
   }

   private static void bkctflqpmnptkckehdv(class_4588 var0, Matrix4f var1, float var2, float var3, float var4, float var5, int var6) {
      int var7 = class_9848.method_61327(var6);
      int var8 = class_9848.method_61329(var6);
      int var9 = class_9848.method_61331(var6);
      int var10 = class_9848.method_61320(var6);
      var0.method_22918(var1, var2, var3, 0.0F).method_1336(var7, var8, var9, var10);
      var0.method_22918(var1, var2, var5, 0.0F).method_1336(var7, var8, var9, var10);
      var0.method_22918(var1, var4, var5, 0.0F).method_1336(var7, var8, var9, var10);
      var0.method_22918(var1, var4, var3, 0.0F).method_1336(var7, var8, var9, var10);
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_243 var2, String var3, int var4, float var5) {
      bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, true);
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_243 var2, String var3, int var4, float var5, boolean var6) {
      class_243 var7 = bmhjhibygxraoufyqjg();
      class_4184 var8 = buuqszcwamrgkayluel.field_1773.method_19418();
      class_327 var9 = buuqszcwamrgkayluel.field_1772;
      var0.method_22903();

      try {
         var0.method_22904(var2.field_1352 - var7.field_1352, var2.field_1351 - var7.field_1351, var2.field_1350 - var7.field_1350);
         var0.method_22907(var8.method_23767());
         var0.method_22905(-0.025F * var5, -0.025F * var5, 0.025F * var5);
         Matrix4f var10 = var0.method_23760().method_23761();
         float var11 = var9.method_1727(var3) / 2.0F;
         class_6415 var12 = var6 ? class_6415.field_33994 : class_6415.field_33993;
         var9.method_27521(var3, -var11, 0.0F, var4, false, var10, var1, var12, 0, 15728880);
      } finally {
         var0.method_22909();
      }
   }

   public static int bkctflqpmnptkckehdv(double var0, double var2, float var4, float var5, float var6) {
      double var7 = (System.currentTimeMillis() * 0.05 * var2 + var0) % 360.0;
      if (var7 < 0.0) {
         var7 += 360.0;
      }

      int var9 = Color.HSBtoRGB((float)(var7 / 360.0), var4, var5);
      return class_9848.method_61324(
         Math.round(var6 * 255.0F) & 0xFF, class_9848.method_61327(var9), class_9848.method_61329(var9), class_9848.method_61331(var9)
      );
   }

   public static int bkctflqpmnptkckehdv(int var0, double var1, double var3, float var5) {
      float[] var6 = Color.RGBtoHSB(class_9848.method_61327(var0), class_9848.method_61329(var0), class_9848.method_61331(var0), null);
      return bkctflqpmnptkckehdv(var1, var3, Math.max(0.35F, var6[1]), Math.max(0.55F, var6[2]), var5);
   }

   public static int btktsyzjpevueiiqpxe(int var0, float var1) {
      return class_9848.method_61324(
         class_9848.method_61320(var0),
         (int)(class_9848.method_61327(var0) * var1),
         (int)(class_9848.method_61329(var0) * var1),
         (int)(class_9848.method_61331(var0) * var1)
      );
   }

   public static int btewvctgzwuxdhjclwb(int var0, float var1) {
      float var2 = bqvfnbleutdmpguxhqn(var1);
      return class_9848.method_61324(
         class_9848.method_61320(var0),
         (int)(class_9848.method_61327(var0) + (255 - class_9848.method_61327(var0)) * var2),
         (int)(class_9848.method_61329(var0) + (255 - class_9848.method_61329(var0)) * var2),
         (int)(class_9848.method_61331(var0) + (255 - class_9848.method_61331(var0)) * var2)
      );
   }

   public static int bkctflqpmnptkckehdv(int var0, float var1) {
      return class_9848.method_61324(
         Math.round(bqvfnbleutdmpguxhqn(var1) * 255.0F) & 0xFF, class_9848.method_61327(var0), class_9848.method_61329(var0), class_9848.method_61331(var0)
      );
   }

   private static float bqvfnbleutdmpguxhqn(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   public static float bkctflqpmnptkckehdv(class_243 var0, double var1, double var3) {
      double var5 = bmhjhibygxraoufyqjg().method_1022(var0);
      if (var3 > 0.0 && var5 > var3) {
         var5 = var3;
      }

      return (float)Math.max(1.0, var5 / Math.max(0.5, var1));
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_243 var1, float var2) {
      class_243 var3 = bmhjhibygxraoufyqjg();
      var0.method_22903();
      var0.method_22904(var1.field_1352 - var3.field_1352, var1.field_1351 - var3.field_1351, var1.field_1350 - var3.field_1350);
      var0.method_22907(buuqszcwamrgkayluel.field_1773.method_19418().method_23767());
      var0.method_22905(-0.025F * var2, -0.025F * var2, 0.025F * var2);
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0) {
      var0.method_22909();
   }

   public static void benumylyzzmtucdkghr(class_4587 var0, class_4597 var1, float var2, float var3, float var4, float var5, int var6) {
      bkctflqpmnptkckehdv(var1.method_73477(bticinoboxanyzcngyr()), var0.method_23760().method_23761(), var2, var3, var4, var5, var6);
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var6, 0.0F, var7);
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      class_4588 var9 = var1.method_73477(bticinoboxanyzcngyr());
      Matrix4f var10 = var0.method_23760().method_23761();
      float var11 = Math.min(var7, Math.min((var4 - var2) * 0.5F, (var5 - var3) * 0.5F));
      if (var11 <= 0.0F) {
         bkctflqpmnptkckehdv(var9, var10, var2 - var6, var3 - var6, var4 + var6, var3, var8);
         bkctflqpmnptkckehdv(var9, var10, var2 - var6, var5, var4 + var6, var5 + var6, var8);
         bkctflqpmnptkckehdv(var9, var10, var2 - var6, var3, var2, var5, var8);
         bkctflqpmnptkckehdv(var9, var10, var4, var3, var4 + var6, var5, var8);
      } else {
         bkctflqpmnptkckehdv(var9, var10, var2 + var11, var3 - var6, var4 - var11, var3, var8);
         bkctflqpmnptkckehdv(var9, var10, var2 + var11, var5, var4 - var11, var5 + var6, var8);
         bkctflqpmnptkckehdv(var9, var10, var2 - var6, var3 + var11, var2, var5 - var11, var8);
         bkctflqpmnptkckehdv(var9, var10, var4, var3 + var11, var4 + var6, var5 - var11, var8);
         bkctflqpmnptkckehdv(var9, var10, var2 + var11, var3 + var11, var11, var11 + var6, (float) Math.PI, var8);
         bkctflqpmnptkckehdv(var9, var10, var4 - var11, var3 + var11, var11, var11 + var6, (float) (Math.PI * 3.0 / 2.0), var8);
         bkctflqpmnptkckehdv(var9, var10, var4 - var11, var5 - var11, var11, var11 + var6, 0.0F, var8);
         bkctflqpmnptkckehdv(var9, var10, var2 + var11, var5 - var11, var11, var11 + var6, (float) (Math.PI / 2), var8);
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, String var2, float var3, float var4, int var5) {
      buuqszcwamrgkayluel.field_1772.method_27521(var2, var3, var4, var5, false, var0.method_23760().method_23761(), var1, class_6415.field_33994, 0, 15728880);
   }

   public static void benumylyzzmtucdkghr(class_4587 var0, class_4597 var1, String var2, float var3, float var4, int var5) {
      buuqszcwamrgkayluel.field_1772
         .method_27521(var2, var3 + 1.0F, var4 + 1.0F, -1271120836, false, var0.method_23760().method_23761(), var1, class_6415.field_33994, 0, 15728880);
      buuqszcwamrgkayluel.field_1772.method_27521(var2, var3, var4, var5, false, var0.method_23760().method_23761(), var1, class_6415.field_33994, 0, 15728880);
   }

   public static void benumylyzzmtucdkghr(class_4587 var0, class_4597 var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      benumylyzzmtucdkghr(var0, var1, var2, var3, var4, var5, var6, var7, var7);
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      class_4588 var8 = var1.method_73477(bticinoboxanyzcngyr());
      Matrix4f var9 = var0.method_23760().method_23761();
      int var10 = class_9848.method_61327(var6);
      int var11 = class_9848.method_61329(var6);
      int var12 = class_9848.method_61331(var6);
      int var13 = class_9848.method_61320(var6);
      int var14 = class_9848.method_61327(var7);
      int var15 = class_9848.method_61329(var7);
      int var16 = class_9848.method_61331(var7);
      int var17 = class_9848.method_61320(var7);
      var8.method_22918(var9, var2, var3, 0.0F).method_1336(var10, var11, var12, var13);
      var8.method_22918(var9, var2, var5, 0.0F).method_1336(var10, var11, var12, var13);
      var8.method_22918(var9, var4, var5, 0.0F).method_1336(var14, var15, var16, var17);
      var8.method_22918(var9, var4, var3, 0.0F).method_1336(var14, var15, var16, var17);
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      benumylyzzmtucdkghr(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static void benumylyzzmtucdkghr(class_4587 var0, class_4597 var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      float var9 = var4 - var2;
      float var10 = var5 - var3;
      if (!(var9 <= 0.0F) && !(var10 <= 0.0F)) {
         class_4588 var11 = var1.method_73477(bticinoboxanyzcngyr());
         Matrix4f var12 = var0.method_23760().method_23761();
         float var13 = Math.min(var6, Math.min(var9 * 0.5F, var10 * 0.5F));
         if (var13 <= 0.0F) {
            bkctflqpmnptkckehdv(var11, var12, var2, var3, var4, var5, var2, var9, var7, var8);
         } else {
            if (var10 - 2.0F * var13 > 0.0F) {
               bkctflqpmnptkckehdv(var11, var12, var2, var3 + var13, var4, var5 - var13, var2, var9, var7, var8);
            }

            bkctflqpmnptkckehdv(var11, var12, var2 + var13, var3, var4 - var13, var3 + var13, var2, var9, var7, var8);
            bkctflqpmnptkckehdv(var11, var12, var2 + var13, var5 - var13, var4 - var13, var5, var2, var9, var7, var8);
            benumylyzzmtucdkghr(var11, var12, var2 + var13, var3 + var13, var13, (float) Math.PI, var2, var9, var7, var8);
            benumylyzzmtucdkghr(var11, var12, var4 - var13, var3 + var13, var13, (float) (Math.PI * 3.0 / 2.0), var2, var9, var7, var8);
            benumylyzzmtucdkghr(var11, var12, var4 - var13, var5 - var13, var13, 0.0F, var2, var9, var7, var8);
            benumylyzzmtucdkghr(var11, var12, var2 + var13, var5 - var13, var13, (float) (Math.PI / 2), var2, var9, var7, var8);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_4588 var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9
   ) {
      int var10 = bgwhwihbukxgcmfkmlw(var8, var9, (var2 - var6) / var7);
      int var11 = bgwhwihbukxgcmfkmlw(var8, var9, (var4 - var6) / var7);
      bkctflqpmnptkckehdv(var0, var1, var2, var3, var10);
      bkctflqpmnptkckehdv(var0, var1, var2, var5, var10);
      bkctflqpmnptkckehdv(var0, var1, var4, var5, var11);
      bkctflqpmnptkckehdv(var0, var1, var4, var3, var11);
   }

   private static void benumylyzzmtucdkghr(
      class_4588 var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9
   ) {
      float var10 = (float) (Math.PI / 16);
      int var11 = bgwhwihbukxgcmfkmlw(var8, var9, (var2 - var6) / var7);
      float var12 = var2 + var4 * (float)Math.cos(var5);
      float var13 = var3 + var4 * (float)Math.sin(var5);

      for (int var14 = 1; var14 <= 8; var14++) {
         float var15 = var5 + var10 * var14;
         float var16 = var2 + var4 * (float)Math.cos(var15);
         float var17 = var3 + var4 * (float)Math.sin(var15);
         bkctflqpmnptkckehdv(var0, var1, var2, var3, var11);
         bkctflqpmnptkckehdv(var0, var1, var12, var13, bgwhwihbukxgcmfkmlw(var8, var9, (var12 - var6) / var7));
         bkctflqpmnptkckehdv(var0, var1, var16, var17, bgwhwihbukxgcmfkmlw(var8, var9, (var16 - var6) / var7));
         bkctflqpmnptkckehdv(var0, var1, var2, var3, var11);
         var12 = var16;
         var13 = var17;
      }
   }

   private static void bkctflqpmnptkckehdv(class_4588 var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = (float) (Math.PI / 16);

      for (int var9 = 0; var9 < 8; var9++) {
         float var10 = var6 + var8 * var9;
         float var11 = var10 + var8;
         float var12 = (float)Math.cos(var10);
         float var13 = (float)Math.sin(var10);
         float var14 = (float)Math.cos(var11);
         float var15 = (float)Math.sin(var11);
         bkctflqpmnptkckehdv(var0, var1, var2 + var4 * var12, var3 + var4 * var13, var7);
         bkctflqpmnptkckehdv(var0, var1, var2 + var5 * var12, var3 + var5 * var13, var7);
         bkctflqpmnptkckehdv(var0, var1, var2 + var5 * var14, var3 + var5 * var15, var7);
         bkctflqpmnptkckehdv(var0, var1, var2 + var4 * var14, var3 + var4 * var15, var7);
      }
   }

   private static void bkctflqpmnptkckehdv(class_4588 var0, Matrix4f var1, float var2, float var3, int var4) {
      var0.method_22918(var1, var2, var3, 0.0F)
         .method_1336(class_9848.method_61327(var4), class_9848.method_61329(var4), class_9848.method_61331(var4), class_9848.method_61320(var4));
   }

   private static int bgwhwihbukxgcmfkmlw(int var0, int var1, float var2) {
      if (var0 == var1) {
         return var0;
      } else {
         var2 = var2 < 0.0F ? 0.0F : (var2 > 1.0F ? 1.0F : var2);
         return class_9848.method_61324(
            (int)(class_9848.method_61320(var0) + (class_9848.method_61320(var1) - class_9848.method_61320(var0)) * var2 + 0.5F),
            (int)(class_9848.method_61327(var0) + (class_9848.method_61327(var1) - class_9848.method_61327(var0)) * var2 + 0.5F),
            (int)(class_9848.method_61329(var0) + (class_9848.method_61329(var1) - class_9848.method_61329(var0)) * var2 + 0.5F),
            (int)(class_9848.method_61331(var0) + (class_9848.method_61331(var1) - class_9848.method_61331(var0)) * var2 + 0.5F)
         );
      }
   }

   public static void bkctflqpmnptkckehdv(
      class_4587 var0,
      class_4597 var1,
      class_2960 var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11
   ) {
      bkctflqpmnptkckehdv(var0, var1, bvvjsfohvxmiundfxqx(var2), var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public static void bkctflqpmnptkckehdv(
      class_4587 var0,
      class_4597 var1,
      class_1921 var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11
   ) {
      class_4588 var12 = var1.method_73477(var2);
      VertexFormat var13 = var2.method_23031();
      boolean var14 = var13.contains(VertexFormatElement.COLOR);
      boolean var15 = var13.contains(VertexFormatElement.UV0);
      boolean var16 = var13.contains(VertexFormatElement.UV1);
      boolean var17 = var13.contains(VertexFormatElement.UV2);
      boolean var18 = var13.contains(VertexFormatElement.NORMAL);
      Matrix4f var19 = var0.method_23760().method_23761();
      bkctflqpmnptkckehdv(var12, var19, var3, var4, var7, var8, var11, var14, var15, var16, var17, var18);
      bkctflqpmnptkckehdv(var12, var19, var3, var6, var7, var10, var11, var14, var15, var16, var17, var18);
      bkctflqpmnptkckehdv(var12, var19, var5, var6, var9, var10, var11, var14, var15, var16, var17, var18);
      bkctflqpmnptkckehdv(var12, var19, var5, var4, var9, var8, var11, var14, var15, var16, var17, var18);
   }

   private static void bkctflqpmnptkckehdv(
      class_4588 var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      int var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11
   ) {
      class_4588 var12 = var0.method_22918(var1, var2, var3, 0.0F);
      if (var7) {
         var12.method_1336(class_9848.method_61327(var6), class_9848.method_61329(var6), class_9848.method_61331(var6), class_9848.method_61320(var6));
      }

      if (var8) {
         var12.method_22913(var4, var5);
      }

      if (var9) {
         var12.method_22922(class_4608.field_21444);
      }

      if (var10) {
         var12.method_60803(15728880);
      }

      if (var11) {
         var12.method_22914(0.0F, 0.0F, 1.0F);
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_742 var2, float var3, float var4, float var5, int var6) {
      class_2960 var7 = var2.method_52814().comp_1626().comp_3627();
      class_1921 var8 = class_12249.method_76000(var7);
      bkctflqpmnptkckehdv(var0, var1, var8, var3, var4, var3 + var5, var4 + var5, 0.125F, 0.125F, 0.25F, 0.25F, var6);
      bkctflqpmnptkckehdv(var0, var1, var8, var3 + var5, var4, var3, var4 + var5, 0.25F, 0.125F, 0.125F, 0.25F, var6);
   }

   public static void benumylyzzmtucdkghr(class_4587 var0, class_4597 var1, class_742 var2, float var3, float var4, float var5, int var6) {
      class_2960 var7 = var2.method_52814().comp_1626().comp_3627();
      class_1921 var8 = class_12249.method_76000(var7);
      benumylyzzmtucdkghr(var0, var1, var8, var3, var4, var3 + var5, var4 + var5, 0.125F, 0.125F, 0.25F, 0.25F, var6);
      benumylyzzmtucdkghr(
         var0, var1, var8, var3 - var5 * 0.03F, var4 - var5 * 0.03F, var3 + var5 * 1.03F, var4 + var5 * 1.03F, 0.625F, 0.125F, 0.75F, 0.25F, var6
      );
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_327 var2, String var3, float var4, float var5, int var6) {
      class_1921 var7 = bkdevjjohmrikwnuanb();
      var0.method_22903();
      var0.method_22905(-1.0F, 1.0F, 1.0F);
      float var8 = -(var4 + var2.method_1727(var3));

      for (int var9 = 0; var9 < var3.length(); var9++) {
         char var10 = var3.charAt(var9);
         float var11 = var2.method_1727(String.valueOf(var10));
         if (var10 <= 255 && var10 != ' ') {
            float var12 = (var10 & 15) * 0.0625F;
            float var13 = (var10 >> 4) * 0.0625F;
            benumylyzzmtucdkghr(var0, var1, var7, var8, var5, var8 + 8.0F, var5 + 8.0F, var12, var13, var12 + 0.0625F, var13 + 0.0625F, var6);
         }

         var8 += var11;
      }

      var0.method_22909();
   }

   private static class_1921 bkdevjjohmrikwnuanb() {
      if (!throughWalls) {
         return class_12249.method_76000(bxefbiuewlrqfcyeoeo);
      } else {
         if (bjkgejnjajzivtkbmmq == null) {
            try {
               RenderPipeline var0 = RenderPipeline.builder(new Snippet[]{bkctflqpmnptkckehdv(class_10799.field_56906)})
                  .withLocation("bulletclient/ascii_nodepth")
                  .withDepthTestFunction(bcbyajkkcqarbasrcwm)
                  .withDepthWrite(false)
                  .build();
               bjkgejnjajzivtkbmmq = RenderTypeInvoker.bullet$create(
                  "bullet_ascii_nd", class_12247.method_75927(var0).method_75934("Sampler0", bxefbiuewlrqfcyeoeo).method_75928().method_75935().method_75938()
               );
            } catch (Throwable var1) {
               bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] ascii type failed, using vanilla: " + var1);
               bjkgejnjajzivtkbmmq = class_12249.method_76000(bxefbiuewlrqfcyeoeo);
            }
         }

         return bjkgejnjajzivtkbmmq;
      }
   }

   private static void benumylyzzmtucdkghr(
      class_4587 var0,
      class_4597 var1,
      class_1921 var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11
   ) {
      bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      bkctflqpmnptkckehdv(var0, var1, var2, var5, var4, var3, var6, var9, var8, var7, var10, var11);
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_11659 var1, class_1799 var2, class_1309 var3, float var4, float var5, float var6) {
      if (var2 != null && !var2.method_7960() && var1 != null) {
         class_10444 var7 = bagbwbgqxbgyxyjrfnk;
         var7.method_65605();
         buuqszcwamrgkayluel.method_65386().method_65597(var7, var2, class_811.field_4317, var3);
         if (!var7.method_65606()) {
            var0.method_22903();
            var0.method_46416(var4 + var6 * 0.5F, var5 + var6 * 0.5F, 0.0F);
            var0.method_22905(var6, -var6, var6);
            var7.method_65604(var0, var1, 15728880, class_4608.field_21444, 0);
            var0.method_22909();
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_327 var2, class_2561 var3, float var4, float var5, int var6) {
      var2.method_27522(var3, var4, var5, var6, true, var0.method_23760().method_23761(), var1, class_6415.field_33994, 0, 15728880);
   }

   public static void benumylyzzmtucdkghr(class_4587 var0, class_4597 var1, class_327 var2, String var3, float var4, float var5, int var6) {
      var2.method_27521(var3, var4, var5, var6, true, var0.method_23760().method_23761(), var1, class_6415.field_33994, 0, 15728880);
   }

   public static float bizixshlkorxgnejxrv(String var0) {
      return buuqszcwamrgkayluel.field_1772.method_1727(var0);
   }

   public static float bkctflqpmnptkckehdv(class_327 var0, class_2561 var1) {
      return var0.method_27525(var1);
   }

   public static float bkctflqpmnptkckehdv(class_327 var0, String var1) {
      return var0.method_1727(var1);
   }

   public static float bxprslhishzqwsnoqqc() {
      return 9.0F;
   }

   public static float bdyoawrbljahdmcyqqi(class_327 var0) {
      return 9.0F;
   }

   public static void bfxqezogxjgsojjjzvw(class_4587 var0, class_4597 var1, class_238 var2, int var3, float var4) {
      bkctflqpmnptkckehdv(var0, var1, var2, btktsyzjpevueiiqpxe(var3, 0.25F), var4 + 1.5F);
      bkctflqpmnptkckehdv(var0, var1, var2, var3, var4);
   }

   public static void bvvjsfohvxmiundfxqx(class_4587 var0, class_4597 var1, class_238 var2, int var3, float var4) {
      float var5 = class_9848.method_61320(var3) / 255.0F;

      for (int var6 = 0; var6 < buxfzyyufsjccillksz.length; var6++) {
         bkctflqpmnptkckehdv(var0, var1, var2, bkctflqpmnptkckehdv(var3, var5 * bwnofrnttchnnksxakx[var6]), var4 * buxfzyyufsjccillksz[var6]);
      }

      bkctflqpmnptkckehdv(var0, var1, var2, var3, var4);
      bkctflqpmnptkckehdv(var0, var1, var2, bkctflqpmnptkckehdv(btewvctgzwuxdhjclwb(var3, 0.6F), var5), var4 * 0.45F);
   }

   public static void benumylyzzmtucdkghr(class_4587 var0, class_4597 var1, class_238 var2, int var3, float var4, float var5) {
      float var6 = class_9848.method_61320(var3) / 255.0F;

      for (int var7 = 0; var7 < buxfzyyufsjccillksz.length; var7++) {
         bfxqezogxjgsojjjzvw(var0, var1, var2, bkctflqpmnptkckehdv(var3, var6 * bwnofrnttchnnksxakx[var7]), var4 * buxfzyyufsjccillksz[var7], var5);
      }

      bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var4, var5);
      bfxqezogxjgsojjjzvw(var0, var1, var2, bkctflqpmnptkckehdv(btewvctgzwuxdhjclwb(var3, 0.6F), var6), var4 * 0.45F, var5);
   }

   public static void bfxqezogxjgsojjjzvw(class_4587 var0, class_4597 var1, class_238 var2, int var3, float var4, float var5) {
      class_243 var6 = bmhjhibygxraoufyqjg();
      class_4665 var7 = var0.method_23760();
      class_4588 var8 = var1.method_73477(bisjehmvssfsqiytwdc());
      int var9 = class_9848.method_61327(var3);
      int var10 = class_9848.method_61329(var3);
      int var11 = class_9848.method_61331(var3);
      int var12 = class_9848.method_61320(var3);
      float var13 = Math.max(0.05F, Math.min(0.49F, var5));
      float var14 = (float)(var2.field_1320 - var2.field_1323) * var13;
      float var15 = (float)(var2.field_1325 - var2.field_1322) * var13;
      float var16 = (float)(var2.field_1324 - var2.field_1321) * var13;

      for (int var17 = 0; var17 < 8; var17++) {
         boolean var18 = (var17 & 1) != 0;
         boolean var19 = (var17 & 2) != 0;
         boolean var20 = (var17 & 4) != 0;
         float var21 = (float)((var18 ? var2.field_1320 : var2.field_1323) - var6.field_1352);
         float var22 = (float)((var19 ? var2.field_1325 : var2.field_1322) - var6.field_1351);
         float var23 = (float)((var20 ? var2.field_1324 : var2.field_1321) - var6.field_1350);
         bkctflqpmnptkckehdv(var8, var7, var21, var22, var23, var21 + (var18 ? -var14 : var14), var22, var23, var4, var9, var10, var11, var12);
         bkctflqpmnptkckehdv(var8, var7, var21, var22, var23, var21, var22 + (var19 ? -var15 : var15), var23, var4, var9, var10, var11, var12);
         bkctflqpmnptkckehdv(var8, var7, var21, var22, var23, var21, var22, var23 + (var20 ? -var16 : var16), var4, var9, var10, var11, var12);
      }
   }

   public static void bvvjsfohvxmiundfxqx(class_4587 var0, class_4597 var1, class_238 var2, int var3, float var4, float var5) {
      bfxqezogxjgsojjjzvw(var0, var1, var2, btktsyzjpevueiiqpxe(var3, 0.25F), var4 + 1.5F, var5);
      bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var4, var5);
   }

   private record benumylyzzmtucdkghr(bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv path, float[] fade, double arcOrigin)
      implements bvnzeoacxveukyzsydh.brtrqdjaojhkiehriqq {
      @Override
      public int size() {
         return this.fade == null ? 0 : Math.min(this.path.size(), this.fade.length);
      }

      @Override
      public double x(int var1) {
         return this.path.x(var1);
      }

      @Override
      public double y(int var1) {
         return this.path.y(var1);
      }

      @Override
      public double z(int var1) {
         return this.path.z(var1);
      }

      @Override
      public int argb(int var1) {
         return this.path.argb(var1);
      }

      @Override
      public double ageFraction(int var1) {
         return 1.0 - this.fade[var1];
      }
   }

   private static final class bfxqezogxjgsojjjzvw implements bvnzeoacxveukyzsydh.bssjifcbliuubueddkh {
      private final class_4587 bjubcgmoiynssuiqvpc;
      private final class_4597 bvjnxxgiiojpqqsblae;
      private final bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr bxgmjihtdibfwpwigzs;
      private class_4588 bfxhedmyudocvhigbrk;
      private Matrix4f bjansivzlgdhsebbuzg;

      private bfxqezogxjgsojjjzvw(class_4587 var1, class_4597 var2, bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var3) {
         this.bjubcgmoiynssuiqvpc = var1;
         this.bvjnxxgiiojpqqsblae = var2;
         this.bxgmjihtdibfwpwigzs = var3;
      }

      @Override
      public void bkctflqpmnptkckehdv(double var1, double var3, double var5, int var7) {
         if (this.bfxhedmyudocvhigbrk == null) {
            this.bjansivzlgdhsebbuzg = this.bjubcgmoiynssuiqvpc.method_23760().method_23761();
            this.bfxhedmyudocvhigbrk = this.bvjnxxgiiojpqqsblae.method_73477(bgcwxjkavapwgrndxbe.bticinoboxanyzcngyr());
         }

         this.bfxhedmyudocvhigbrk
            .method_22918(
               this.bjansivzlgdhsebbuzg,
               (float)(var1 - this.bxgmjihtdibfwpwigzs.x()),
               (float)(var3 - this.bxgmjihtdibfwpwigzs.y()),
               (float)(var5 - this.bxgmjihtdibfwpwigzs.z())
            )
            .method_1336(class_9848.method_61327(var7), class_9848.method_61329(var7), class_9848.method_61331(var7), class_9848.method_61320(var7));
      }
   }

   private record bkctflqpmnptkckehdv(List<class_243> points, int[] colors) implements bvnzeoacxveukyzsydh.brtrqdjaojhkiehriqq {
      @Override
      public int size() {
         return this.points != null && this.colors != null ? Math.min(this.points.size(), this.colors.length) : 0;
      }

      @Override
      public double x(int var1) {
         class_243 var2 = (class_243)this.points.get(var1);
         return var2 == null ? Double.NaN : var2.field_1352;
      }

      @Override
      public double y(int var1) {
         class_243 var2 = (class_243)this.points.get(var1);
         return var2 == null ? Double.NaN : var2.field_1351;
      }

      @Override
      public double z(int var1) {
         class_243 var2 = (class_243)this.points.get(var1);
         return var2 == null ? Double.NaN : var2.field_1350;
      }

      @Override
      public int argb(int var1) {
         return this.colors[var1];
      }
   }
}
