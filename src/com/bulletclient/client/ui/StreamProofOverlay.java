package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bhhxczeugahgdlcesjx;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import com.mojang.logging.LogUtils;
import com.sun.jna.Native;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.win32.StdCallLibrary;
import java.nio.IntBuffer;
import java.util.List;
import java.util.OptionalInt;
import java.util.function.Consumer;
import net.minecraft.class_10366;
import net.minecraft.class_10868;
import net.minecraft.class_11228;
import net.minecraft.class_11233;
import net.minecraft.class_11234;
import net.minecraft.class_11235;
import net.minecraft.class_11236;
import net.minecraft.class_11237;
import net.minecraft.class_11238;
import net.minecraft.class_11246;
import net.minecraft.class_11697;
import net.minecraft.class_12202;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_437;
import net.minecraft.class_4597;
import net.minecraft.class_6367;
import net.minecraft.class_638;
import net.minecraft.class_9799;
import net.minecraft.class_4597.class_4598;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWNativeWin32;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GL30C;
import org.lwjgl.opengl.GL32C;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.opengl.WGL;
import org.lwjgl.opengl.WGLCapabilities;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.windows.GDI32;
import org.lwjgl.system.windows.PIXELFORMATDESCRIPTOR;
import org.lwjgl.system.windows.User32;
import org.lwjgl.system.windows.WinBase;
import org.lwjgl.system.windows.WindowProc;
import org.slf4j.Logger;

public final class StreamProofOverlay {
   private static final Logger boxwccnhcdybzltyocs = LogUtils.getLogger();
   private static final int bmmxqkqwbdxhyeskfhb = 17;
   private static final int bjgtkukpqepmtvpkpzs = -20;
   private static final int bxknvnsmpowqovnvjqt = -8;
   private static final int boxzoyublohyxsjqjkz = 4;
   private static final int btwsqsvwkefheylimrz = 128;
   private static final int bqslghqhwqdmxjmipwr = 262144;
   private static final int brrqfaiagaamnbshcyc = 134217728;
   private static long bckkgzckssokflycpoy;
   private static long bjqyrhzapemzeshzmua;
   private static long bfmmyrfndlootdmlgum;
   private static long bsjvwweqosdnpyetthn;
   private static WindowProc bshmzwrfbqnpsixrvmr;
   private static long bpxyahdbznezmlpjjka;
   private static GLCapabilities brzubwjssbuwnkdkgjx;
   private static int bxlgpalvibksoteuzsp;
   private static StreamProofOverlay.bkctflqpmnptkckehdv bloiyckgdgawtsmxgal;
   private static class_11246 state;
   private static class_11228 bauctyykxvaznqgmswd;
   private static class_6367 bqtjvjhrlxywgmguonb;
   private static class_9799 biihdavcvijqzcngucf;
   private static class_4598 bielrnkdpfitbvcvlga;
   private static boolean bwexahzfdetyqswnitk;
   private static boolean bihzjtuhwvxswjeohhf;
   private static boolean bixdjmcqmjqfaeqceiz;
   private static boolean bcwlhcgxfmypsjamthi;
   private static boolean bdsywyjtvpbrkbjwblu;
   private static boolean bkspdhbelepplphsspt;
   private static boolean blagkjdgiwqenmvqyxg;
   private static boolean bxlijrifaemgrvvxaxs;
   private static Throwable bhdcjmviitydniilxbr;
   private static class_638 bhmlsodyicjqvccbhxi;
   private static final class_12202 bwgnsgolnregialypua = new class_12202();
   private static class_638 bktaebshqlvuqgogvhg;
   private static long bdaysqprdzfvwrampid = Long.MIN_VALUE;
   private static boolean bbopjlsvukwnvyftofr;
   private static final RenderPipeline bvemfkqwunixvhcknan = RenderPipeline.builder(new Snippet[0])
      .withLocation(class_2960.method_60655("bulletclient", "stream_proof_scene_alpha"))
      .withVertexShader(class_2960.method_60655("bulletclient", "core/reference_fullscreen"))
      .withFragmentShader(class_2960.method_60655("bulletclient", "core/stream_proof_scene_alpha"))
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withColorWrite(false, true)
      .withDepthWrite(false)
      .withCull(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withoutBlend()
      .build();
   private static boolean byeukgstjarhbhuphqn;
   private static boolean bgqcbxyvcpekwhhoavo;
   private static boolean bcwixjljournjqkpvaa;
   private static final bhhxczeugahgdlcesjx bimxvfatpqvxjhvqtvy = new bhhxczeugahgdlcesjx();
   private static int buvhmrwzfvrvibolefx;
   private static int bbifebzxqzhcgsrvkeq;
   private static int bfdrnzkzrgftitwqkkm;
   private static Object bgylfaoyogwaeiycrms;
   private static Object bgzxsnestutttalmxfp;
   private static boolean bqlmygmprlvevpmuyre;
   private static boolean bxxtjntdggevuwuzoxb;
   private static boolean bwmhaepzwvtkwqkgcgi;
   private static long bxpnacfqtdowzzsfhid;

   private StreamProofOverlay() {
   }

   private static boolean configured() {
      return Platform.isWindows()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("ClickGUI") instanceof com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var0
         && var0.boxvueizyserfxmzrkn.bmwcsftxhkayxvxszyk();
   }

   public static boolean bqxfukxegieqlilrrzm() {
      return configured();
   }

   public static boolean biamoxwlmgdpsuevgpy() {
      return !configured() || bkspdhbelepplphsspt && RenderSystem.isOnRenderThread();
   }

   private static boolean biqetystbiwoqvzwqzi() {
      com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp var0 = com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp.borqdtoevdruvscsqcc();
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bxdxhihvtwqgjhczqsu("Animations");
      return var0 != null && var0.blnkycjhotsdbmeggss() || var1 != null && var1.blnkycjhotsdbmeggss();
   }

   public static boolean bgzxtxglarkaevurudn() {
      return bkspdhbelepplphsspt && RenderSystem.isOnRenderThread() || !configured();
   }

   public static boolean burxgnnbjxvqlsgnfix() {
      return bkspdhbelepplphsspt;
   }

   public static boolean bavhimnlfcrmflefsyc() {
      return bdsywyjtvpbrkbjwblu && !bkspdhbelepplphsspt;
   }

   public static void bpzotoruksazpirqayu(class_310 var0) {
      bmrzstfvfgvekvovpzv();
      boolean var1 = configured();
      if (bcwixjljournjqkpvaa && !var1) {
         boxwccnhcdybzltyocs.info("Stream Proof disabled");
      }

      bcwixjljournjqkpvaa = var1;
      if (bwexahzfdetyqswnitk && state != null) {
         state.method_70926();
      }

      bihzjtuhwvxswjeohhf = false;
      bwexahzfdetyqswnitk = false;
      bdsywyjtvpbrkbjwblu = false;
      blagkjdgiwqenmvqyxg = false;
      bcwlhcgxfmypsjamthi = false;
      bhmlsodyicjqvccbhxi = null;
      bdweqfedteebsuatzjt(var0);
      if (!configured()) {
         bjgfyeodakgtunxmqri();
      }
   }

   public static boolean bucoluonrhhcgfjnzzy(class_310 var0) {
      boolean var1 = configured();
      com.bulletclient.client.util.sky.bhchzcpptyvoksmewkr.beixkrtpxtetdtwojqv();
      if (var1 != bbopjlsvukwnvyftofr && var0.field_1687 != null) {
         class_4184 var2 = var0.field_1773.method_19418();
         var2.method_75756().method_75686();
         var2.method_75756().method_75690(var0.field_1687, var2.method_71156());
      }

      bbopjlsvukwnvyftofr = var1;
      boolean var3 = var1
         && var0.field_1687 != null
         && (com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bgdshvvloldoadaocef() != null || biqetystbiwoqvzwqzi());
      bcwlhcgxfmypsjamthi = var3 && var0.method_1569() && btaykxshdwqketntxcm(var0);
      bdsywyjtvpbrkbjwblu = var3;
      bhmlsodyicjqvccbhxi = bcwlhcgxfmypsjamthi ? var0.field_1687 : null;
      return bcwlhcgxfmypsjamthi;
   }

   public static class_276 bocejapzrmlzkmfqyzn() {
      return (bkspdhbelepplphsspt || bxlijrifaemgrvvxaxs) && RenderSystem.isOnRenderThread() ? bqtjvjhrlxywgmguonb : null;
   }

   public static class_12202 bguobeyygejiogttmui() {
      return bkspdhbelepplphsspt && RenderSystem.isOnRenderThread() ? bwgnsgolnregialypua : null;
   }

   public static void bkctflqpmnptkckehdv(class_310 var0, Runnable var1) {
      if (bcwlhcgxfmypsjamthi) {
         try {
            if (configured() && var0.field_1687 != null && var0.field_1687 == bhmlsodyicjqvccbhxi && var0.method_1569() && btaykxshdwqketntxcm(var0)) {
               class_276 var2 = var0.method_1522();
               bebkbgiicfwcoxzhjvh(var2.field_1482, var2.field_1481);
               RenderSystem.getDevice()
                  .createCommandEncoder()
                  .clearColorAndDepthTextures(bqtjvjhrlxywgmguonb.method_30277(), -16777216, bqtjvjhrlxywgmguonb.method_30278(), 1.0);
               bkspdhbelepplphsspt = true;
               if (bktaebshqlvuqgogvhg != var0.field_1687) {
                  bwgnsgolnregialypua.method_75686();
                  bktaebshqlvuqgogvhg = var0.field_1687;
                  bdaysqprdzfvwrampid = Long.MIN_VALUE;
               }

               long var3 = var0.field_1687.method_75260();
               if (bdaysqprdzfvwrampid != var3) {
                  bwgnsgolnregialypua.method_75690(var0.field_1687, var0.field_1773.method_19418().method_71156());
                  bdaysqprdzfvwrampid = var3;
               }

               var1.run();
               if (bhdcjmviitydniilxbr == null) {
                  bihzjtuhwvxswjeohhf = true;
                  blagkjdgiwqenmvqyxg = true;
               }

               return;
            }
         } catch (LinkageError | RuntimeException var8) {
            bhdcjmviitydniilxbr = var8;
            return;
         } finally {
            bcwlhcgxfmypsjamthi = false;
            bkspdhbelepplphsspt = false;
            bhmlsodyicjqvccbhxi = null;
            blgeagmhxhyodpyqcta();
         }
      }
   }

   public static void bxncoqjatpdqxpxgouc(Runnable var0) {
      if (blagkjdgiwqenmvqyxg && !bixdjmcqmjqfaeqceiz && !bxlijrifaemgrvvxaxs) {
         try {
            bxlijrifaemgrvvxaxs = true;
            RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(bqtjvjhrlxywgmguonb.method_30278(), 1.0);
            var0.run();
         } catch (LinkageError | RuntimeException var5) {
            bhdcjmviitydniilxbr = var5;
         } finally {
            bxlijrifaemgrvvxaxs = false;
            blgeagmhxhyodpyqcta();
         }
      }
   }

   private static void blgeagmhxhyodpyqcta() {
      Throwable var0 = bhdcjmviitydniilxbr;
      bhdcjmviitydniilxbr = null;
      if (var0 != null) {
         bkctflqpmnptkckehdv(var0);
      }
   }

   public static String status() {
      if (!Platform.isWindows()) {
         return "Windows only";
      } else if (byeukgstjarhbhuphqn) {
         return "Unavailable";
      } else if (bxxtjntdggevuwuzoxb) {
         return "Windowed mode only";
      } else if (bwmhaepzwvtkwqkgcgi) {
         return "Starting";
      } else if (!configured()) {
         return "";
      } else {
         return bckkgzckssokflycpoy != 0L && GLFW.glfwGetWindowAttrib(bckkgzckssokflycpoy, 131076) == 1 ? "Active" : "Waiting for window";
      }
   }

   static boolean btktsyzjpevueiiqpxe(class_332 var0) {
      return state != null && var0.field_59826 == state;
   }

   public static void bcrjzecsrhrdfmjliwi() {
      if (Platform.isWindows()) {
         if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("ClickGUI") instanceof com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var0
            )
          {
            if (!var0.boxvueizyserfxmzrkn.bmwcsftxhkayxvxszyk() && !bwmhaepzwvtkwqkgcgi) {
               byeukgstjarhbhuphqn = false;
               bgqcbxyvcpekwhhoavo = false;
               bxxtjntdggevuwuzoxb = false;
               bwmhaepzwvtkwqkgcgi = true;
            } else {
               boeuauohhjeacolfyus();
               ConfigManager.save();
            }
         }
      }
   }

   private static void bdweqfedteebsuatzjt(class_310 var0) {
      if (bwmhaepzwvtkwqkgcgi && var0.method_1569()) {
         bwmhaepzwvtkwqkgcgi = false;
         if (!com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
            && com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("ClickGUI") instanceof com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var1
            )
          {
            if (Platform.isWindows()) {
               bxxtjntdggevuwuzoxb = var0.method_22683().method_4490() != 0L && GLFW.glfwGetWindowMonitor(var0.method_22683().method_4490()) != 0L;
               if (!bxxtjntdggevuwuzoxb) {
                  if (!btaykxshdwqketntxcm(var0)) {
                     byeukgstjarhbhuphqn = true;
                  } else {
                     var1.boxvueizyserfxmzrkn.bdyoawrbljahdmcyqqi(true);
                     ConfigManager.save();
                  }
               }
            }
         }
      }
   }

   public static class_332 bkctflqpmnptkckehdv(class_310 var0, class_332 var1) {
      if (!configured()) {
         return var1;
      } else {
         return btaykxshdwqketntxcm(var0) ? bkctflqpmnptkckehdv(var0, 0, 0) : null;
      }
   }

   public static void bkctflqpmnptkckehdv(class_310 var0, class_4598 var1, Consumer<class_4598> var2) {
      if (configured() && !bkspdhbelepplphsspt) {
         class_276 var3 = buyqnnfipfccvsmjvwp(var0);
         if (var3 != null) {
            GpuTextureView var4 = RenderSystem.outputColorTextureOverride;
            GpuTextureView var5 = RenderSystem.outputDepthTextureOverride;

            try {
               class_276 var6 = var0.method_1522();
               var3.method_29329(var6);
               if (bielrnkdpfitbvcvlga == null) {
                  biihdavcvijqzcngucf = new class_9799(262144);
                  bielrnkdpfitbvcvlga = class_4597.method_22991(biihdavcvijqzcngucf);
               }

               RenderSystem.outputColorTextureOverride = var3.method_71639();
               RenderSystem.outputDepthTextureOverride = var3.method_71640();

               try {
                  var2.accept(bielrnkdpfitbvcvlga);
                  bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(bielrnkdpfitbvcvlga);
               } finally {
                  RenderSystem.outputColorTextureOverride = var4;
                  RenderSystem.outputDepthTextureOverride = var5;
               }
            } catch (LinkageError | RuntimeException var11) {
               bkctflqpmnptkckehdv(var11);
            }
         }
      } else {
         var2.accept(var1);
      }
   }

   public static class_276 buyqnnfipfccvsmjvwp(class_310 var0) {
      class_276 var1 = var0.method_1522();
      if (!configured() || bkspdhbelepplphsspt) {
         return var1;
      } else if (bavhimnlfcrmflefsyc()) {
         return null;
      } else if (btaykxshdwqketntxcm(var0) && var0.method_1569()) {
         try {
            boolean var2 = !bihzjtuhwvxswjeohhf
               || bqtjvjhrlxywgmguonb == null
               || bqtjvjhrlxywgmguonb.field_1482 != var1.field_1482
               || bqtjvjhrlxywgmguonb.field_1481 != var1.field_1481;
            bebkbgiicfwcoxzhjvh(var1.field_1482, var1.field_1481);
            if (var2) {
               RenderSystem.getDevice().createCommandEncoder().clearColorTexture(bqtjvjhrlxywgmguonb.method_30277(), 0);
            }

            bihzjtuhwvxswjeohhf = true;
            return bqtjvjhrlxywgmguonb;
         } catch (LinkageError | RuntimeException var3) {
            bkctflqpmnptkckehdv(var3);
            return null;
         }
      } else {
         return null;
      }
   }

   public static class_332 bkctflqpmnptkckehdv(class_310 var0, class_437 var1, class_332 var2, int var3, int var4) {
      if ((
            var1 instanceof bqvfnbleutdmpguxhqn
               || var1 instanceof bsnsgoscledcgljnroo
               || var1 instanceof bsxpjigvdpogcwoeawd
               || var1 instanceof btaomodwytqnozbssan
               || var1 instanceof buyqnnfipfccvsmjvwp
               || var1 instanceof bgwhwihbukxgcmfkmlw
               || var1 instanceof bvdpwmeksstpuskuqac
               || var1 instanceof bdmvtagzavpyabgrtov
               || var1 instanceof bsxubcxqdnuuobulofm
               || var1 instanceof bqxsflxqfxassmhtdkz
         )
         && configured()) {
         if (!btaykxshdwqketntxcm(var0)) {
            return null;
         } else {
            class_332 var5 = bkctflqpmnptkckehdv(var0, var3, var4);
            var5.method_71048();
            return var5;
         }
      } else {
         return var2;
      }
   }

   public static void benumylyzzmtucdkghr(class_310 var0, class_332 var1) {
      int var2 = var0.method_22683().method_4486() / 2;
      int var3 = var0.method_22683().method_4502() / 2;
      String var4 = "Stream Proof unavailable";
      String var5 = "Close the menu and type !streamproof off to restore it.";
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var0.field_1772, var4, var2 - var0.field_1772.method_1727(var4) / 2, var3 - 12, -1, true);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var0.field_1772, var5, var2 - var0.field_1772.method_1727(var5) / 2, var3 + 3, -2237727, true);
   }

   public static void boeuauohhjeacolfyus() {
      if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("ClickGUI") instanceof com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var0
         )
       {
         var0.boxvueizyserfxmzrkn.bdyoawrbljahdmcyqqi(false);
      }

      byeukgstjarhbhuphqn = false;
      bgqcbxyvcpekwhhoavo = false;
      bxxtjntdggevuwuzoxb = false;
      bwmhaepzwvtkwqkgcgi = false;
   }

   private static class_332 bkctflqpmnptkckehdv(class_310 var0, int var1, int var2) {
      if (!bwexahzfdetyqswnitk) {
         state.method_70926();
      }

      bwexahzfdetyqswnitk = true;
      return new class_332(var0, state, var1, var2);
   }

   private static boolean btaykxshdwqketntxcm(class_310 var0) {
      if (!byeukgstjarhbhuphqn && Platform.isWindows()) {
         long var1 = var0.method_22683().method_4490();
         if (var1 != 0L && GLFW.glfwGetCurrentContext() == var1 && GLFW.glfwGetWindowMonitor(var1) == 0L && GLFW.glfwGetWindowAttrib(var1, 131074) != 1) {
            try {
               if (bckkgzckssokflycpoy != 0L && bjqyrhzapemzeshzmua != var1) {
                  close();
               }

               if (bckkgzckssokflycpoy == 0L) {
                  if (!var0.method_1569()) {
                     return false;
                  }

                  bzabxccfmtvhlygaguo(var1);
               }

               if (bauctyykxvaznqgmswd == null) {
                  boywqhgueiwfaisthrc(var0);
               }

               return true;
            } catch (LinkageError | RuntimeException var4) {
               bkctflqpmnptkckehdv(var4);
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void bzabxccfmtvhlygaguo(long var0) {
      StreamProofOverlay.bkctflqpmnptkckehdv var2 = bunsbqrjerpffpbsjyq(var0);
      if (var2.width() > 0 && var2.height() > 0) {
         bjqyrhzapemzeshzmua = var0;
         bckkgzckssokflycpoy = bkctflqpmnptkckehdv(var2, var0);
         if (bckkgzckssokflycpoy == 0L && GLFW.glfwGetWindowAttrib(var0, 139275) == 221185) {
            int var3 = GLFW.glfwGetError(null);
            boxwccnhcdybzltyocs.info("Stream Proof shared context unavailable (GLFW {}), trying the existing WGL context", var3);
            bckkgzckssokflycpoy = bkctflqpmnptkckehdv(var2, 0L);
         }

         if (bckkgzckssokflycpoy == 0L) {
            throw new IllegalStateException("Could not create the Stream Proof window");
         } else if (GLFW.glfwGetWindowAttrib(bckkgzckssokflycpoy, 131082) != 1) {
            throw new IllegalStateException("Windows framebuffer transparency unavailable");
         } else {
            bfmmyrfndlootdmlgum = GLFWNativeWin32.glfwGetWin32Window(bckkgzckssokflycpoy);
            boolean var13 = GLFW.glfwGetWindowAttrib(bckkgzckssokflycpoy, 139265) == 0;
            if (var13) {
               bbaoevrbnvyanxqpzkb();
            }

            StreamProofOverlay.CaptureAffinity var4 = (StreamProofOverlay.CaptureAffinity)Native.load("user32", StreamProofOverlay.CaptureAffinity.class);
            Pointer var5 = new Pointer(bfmmyrfndlootdmlgum);
            Pointer var6 = new Pointer(GLFWNativeWin32.glfwGetWin32Window(var0));
            if (!var4.SetWindowDisplayAffinity(var5, 17)) {
               throw new IllegalStateException("Window capture exclusion failed (Win32 " + Native.getLastError() + ")");
            } else {
               var4.SetWindowLongPtrW(var5, -8, var6);
               if (!var6.equals(var4.GetWindow(var5, 4))) {
                  throw new IllegalStateException("Stream Proof window ownership failed");
               } else {
                  int var7 = var4.GetWindowLongW(var5, -20);
                  var4.SetWindowLongW(var5, -20, (var7 | 128 | 134217728) & -262145);
                  baxpclnoqapslfrpqhj();
                  IntByReference var8 = new IntByReference();
                  if (var4.GetWindowDisplayAffinity(var5, var8) && var8.getValue() != 17) {
                     throw new IllegalStateException("Windows did not apply capture exclusion");
                  } else {
                     bkctflqpmnptkckehdv(var2);
                     if (!var13) {
                        StreamProofOverlay.benumylyzzmtucdkghr var9 = StreamProofOverlay.benumylyzzmtucdkghr.capture(var0);

                        try {
                           GLFW.glfwMakeContextCurrent(bckkgzckssokflycpoy);
                           if (GLFW.glfwGetCurrentContext() != bckkgzckssokflycpoy) {
                              throw new IllegalStateException("Could not bind the shared overlay context");
                           }

                           brzubwjssbuwnkdkgjx = GL.createCapabilities();
                           bqqbewtpzpgoirjisax();
                           GLFW.glfwSwapInterval(0);
                           bxlgpalvibksoteuzsp = GL30C.glGenFramebuffers();
                        } finally {
                           var9.restore();
                        }
                     }
                  }
               }
            }
         }
      } else {
         throw new IllegalStateException("Main window has no drawable area");
      }
   }

   private static void baxpclnoqapslfrpqhj() {
      long var0 = User32.GetWindowLongPtr(bfmmyrfndlootdmlgum, -4);
      if (var0 == 0L) {
         throw btcdoltxnrjpmsytoay("GetWindowLongPtr");
      } else {
         WindowProc var2 = WindowProc.create((var2x, var4, var5, var7) -> var4 == 132 ? -1L : User32.nCallWindowProc(var0, var2x, var4, var5, var7));
         if (User32.SetWindowLongPtr(bfmmyrfndlootdmlgum, -4, var2.address()) == 0L) {
            var2.free();
            throw btcdoltxnrjpmsytoay("SetWindowLongPtr");
         } else {
            bshmzwrfbqnpsixrvmr = var2;
            bpxyahdbznezmlpjjka = var0;
         }
      }
   }

   private static long bkctflqpmnptkckehdv(StreamProofOverlay.bkctflqpmnptkckehdv var0, long var1) {
      GLFW.glfwDefaultWindowHints();

      long var21;
      try {
         if (var1 == 0L) {
            GLFW.glfwWindowHint(139265, 0);
         } else {
            bkctflqpmnptkckehdv(var1, 139265);
            bkctflqpmnptkckehdv(var1, 139275);
            bkctflqpmnptkckehdv(var1, 139266);
            bkctflqpmnptkckehdv(var1, 139267);
            bkctflqpmnptkckehdv(var1, 139270);
            bkctflqpmnptkckehdv(var1, 139271);
            bkctflqpmnptkckehdv(var1, 139272);
            int var3 = GL11C.glGetInteger(33310);
            GLFW.glfwWindowHint(139274, (var3 & 8) != 0 ? 1 : 0);
         }

         GLFW.glfwWindowHint(131076, 0);
         GLFW.glfwWindowHint(131077, 0);
         GLFW.glfwWindowHint(131073, 0);
         GLFW.glfwWindowHint(131084, 0);
         GLFW.glfwWindowHint(131075, 0);
         GLFW.glfwWindowHint(131082, 1);
         if (var1 != 0L) {
            StreamProofOverlay.benumylyzzmtucdkghr var22 = StreamProofOverlay.benumylyzzmtucdkghr.capture(var1);
            long var4 = 0L;

            try {
               GLFW.glfwMakeContextCurrent(0L);
               var4 = GLFW.glfwCreateWindow(var0.width(), var0.height(), "Bullet Overlay", 0L, var1);
            } finally {
               try {
                  var22.restore();
               } catch (LinkageError | RuntimeException var18) {
                  if (var4 != 0L) {
                     GLFW.glfwDestroyWindow(var4);
                  }

                  throw var18;
               }
            }

            return var4;
         }

         var21 = GLFW.glfwCreateWindow(var0.width(), var0.height(), "Bullet Overlay", 0L, 0L);
      } finally {
         GLFW.glfwDefaultWindowHints();
      }

      return var21;
   }

   private static void bkctflqpmnptkckehdv(long var0, int var2) {
      GLFW.glfwWindowHint(var2, GLFW.glfwGetWindowAttrib(var0, var2));
   }

   private static void bbaoevrbnvyanxqpzkb() {
      long var0 = WGL.wglGetCurrentDC();
      long var2 = WGL.wglGetCurrentContext();
      if (var0 != 0L && var2 != 0L) {
         bsjvwweqosdnpyetthn = User32.GetDC(bfmmyrfndlootdmlgum);
         if (bsjvwweqosdnpyetthn == 0L) {
            throw btcdoltxnrjpmsytoay("GetDC");
         } else {
            MemoryStack var4 = MemoryStack.stackPush();

            try {
               int var5 = GDI32.GetPixelFormat(var0);
               PIXELFORMATDESCRIPTOR var6 = PIXELFORMATDESCRIPTOR.calloc(var4);
               byte var7 = 37;
               if (var5 == 0 || GDI32.DescribePixelFormat(bsjvwweqosdnpyetthn, var5, var6) == 0 || var6.cAlphaBits() == 0 || (var6.dwFlags() & var7) != var7) {
                  throw new IllegalStateException("Compatible transparent WGL pixel format unavailable");
               }

               if (!GDI32.SetPixelFormat(bsjvwweqosdnpyetthn, var5, var6)) {
                  throw btcdoltxnrjpmsytoay("SetPixelFormat");
               }
            } catch (Throwable var14) {
               if (var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var12) {
                     var14.addSuppressed(var12);
                  }
               }

               throw var14;
            }

            if (var4 != null) {
               var4.close();
            }

            try {
               if (!WGL.wglMakeCurrent(bsjvwweqosdnpyetthn, var2)) {
                  throw btcdoltxnrjpmsytoay("wglMakeCurrent (overlay)");
               }

               bqqbewtpzpgoirjisax();
               WGLCapabilities var15 = GL.createCapabilitiesWGL();
               if (var15.WGL_EXT_swap_control) {
                  JNI.callI(0, var15.wglSwapIntervalEXT);
               }
            } finally {
               btktsyzjpevueiiqpxe(var0, var2);
            }

            bxlgpalvibksoteuzsp = GL30C.glGenFramebuffers();
         }
      } else {
         throw new IllegalStateException("Game WGL context unavailable");
      }
   }

   private static void bqqbewtpzpgoirjisax() {
      int var0 = GL11C.glGetInteger(36006);
      GL30C.glBindFramebuffer(36009, 0);

      try {
         if (GL30C.glCheckFramebufferStatus(36009) != 36053 || GL30C.glGetFramebufferAttachmentParameteri(36009, 1026, 33301) == 0) {
            throw new IllegalStateException("Stream Proof window has no transparent back buffer");
         }
      } finally {
         GL30C.glBindFramebuffer(36009, var0);
      }
   }

   private static void btktsyzjpevueiiqpxe(long var0, long var2) {
      if (!WGL.wglMakeCurrent(var0, var2)) {
         IllegalStateException var4 = btcdoltxnrjpmsytoay("wglMakeCurrent (game)");
         GLFW.glfwMakeContextCurrent(bjqyrhzapemzeshzmua);
         if (WGL.wglGetCurrentDC() != var0 || WGL.wglGetCurrentContext() != var2) {
            throw var4;
         }
      }
   }

   private static IllegalStateException btcdoltxnrjpmsytoay(String var0) {
      return new IllegalStateException(var0 + " failed (Win32 " + WinBase.GetLastError() + ")");
   }

   private static void boywqhgueiwfaisthrc(class_310 var0) {
      state = new class_11246();
      class_4598 var1 = var0.method_22940().method_23000();
      class_11697 var2 = var0.method_72703();
      bauctyykxvaznqgmswd = new class_11228(
         state,
         var1,
         var0.field_1773.method_72910(),
         var0.field_1773.method_72911(),
         List.of(
            new class_11235(var1, var0.method_1561()),
            new class_11238(var1),
            new class_11234(var1),
            new class_11233(var1, var2),
            new class_11237(var1, var2),
            new class_11236(var1)
         )
      );
   }

   public static class_276 btmbhaajxbltcdrejal() {
      return bixdjmcqmjqfaeqceiz ? bqtjvjhrlxywgmguonb : null;
   }

   private static void bebkbgiicfwcoxzhjvh(int var0, int var1) {
      baybhtiurdyyuxsprqe();
      if (bqtjvjhrlxywgmguonb == null) {
         bqtjvjhrlxywgmguonb = new class_6367("Bullet overlay", var0, var1, true);
      } else if (bqtjvjhrlxywgmguonb.field_1482 != var0 || bqtjvjhrlxywgmguonb.field_1481 != var1) {
         bqtjvjhrlxywgmguonb.method_1234(var0, var1);
      }
   }

   public static void bkctflqpmnptkckehdv(class_310 var0, GpuBufferSlice var1) {
      if (!configured()) {
         if (!com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
            bgqcbxyvcpekwhhoavo = false;
         }

         bjgfyeodakgtunxmqri();
      } else if (!var0.method_1569()
         || var0.method_22683().method_4490() != bjqyrhzapemzeshzmua
         || bckkgzckssokflycpoy == 0L
         || GLFW.glfwGetWindowMonitor(bjqyrhzapemzeshzmua) != 0L) {
         bihzjtuhwvxswjeohhf = false;
         bwexahzfdetyqswnitk = false;
         if (state != null) {
            state.method_70926();
         }

         bjgfyeodakgtunxmqri();
      } else if (!bwexahzfdetyqswnitk && !bihzjtuhwvxswjeohhf) {
         if (state != null) {
            state.method_70926();
         }
      } else {
         boolean var2 = bwexahzfdetyqswnitk;
         int var3 = var0.method_22683().method_4489();
         int var4 = var0.method_22683().method_4506();
         boolean var5 = bihzjtuhwvxswjeohhf && bqtjvjhrlxywgmguonb != null && bqtjvjhrlxywgmguonb.field_1482 == var3 && bqtjvjhrlxywgmguonb.field_1481 == var4;
         bihzjtuhwvxswjeohhf = false;
         bwexahzfdetyqswnitk = false;
         GpuBufferSlice var6 = RenderSystem.getProjectionMatrixBuffer();
         class_10366 var7 = RenderSystem.getProjectionType();

         try {
            bebkbgiicfwcoxzhjvh(var3, var4);
            CommandEncoder var8 = RenderSystem.getDevice().createCommandEncoder();
            if (!var5) {
               var8.clearColorAndDepthTextures(bqtjvjhrlxywgmguonb.method_30277(), 0, bqtjvjhrlxywgmguonb.method_30278(), 1.0);
            } else if (var2) {
               var8.clearDepthTexture(bqtjvjhrlxywgmguonb.method_30278(), 1.0);
            }

            if (var2) {
               bixdjmcqmjqfaeqceiz = true;
               bauctyykxvaznqgmswd.method_70890(var1);
               bauctyykxvaznqgmswd.method_70879();
               bixdjmcqmjqfaeqceiz = false;
            }

            if (var5 && blagkjdgiwqenmvqyxg) {
               RenderPass var9 = var8.createRenderPass(() -> "Bullet private scene alpha", bqtjvjhrlxywgmguonb.method_71639(), OptionalInt.empty());

               try {
                  var9.setPipeline(bvemfkqwunixvhcknan);
                  var9.disableScissor();
                  var9.draw(0, 3);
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
            }

            if (!(bqtjvjhrlxywgmguonb.method_30277() instanceof class_10868 var21)) {
               throw new IllegalStateException("OpenGL texture unavailable");
            }

            buvhmrwzfvrvibolefx = var21.method_68427();
            bgzxsnestutttalmxfp = var21;
            bbifebzxqzhcgsrvkeq = var3;
            bfdrnzkzrgftitwqkkm = var4;
            bgylfaoyogwaeiycrms = var0.field_1687;
            bqlmygmprlvevpmuyre = var5 && blagkjdgiwqenmvqyxg;
         } catch (LinkageError | RuntimeException var19) {
            bkctflqpmnptkckehdv(var19);
         } finally {
            bixdjmcqmjqfaeqceiz = false;
            if (var6 != null) {
               RenderSystem.setProjectionMatrix(var6, var7);
            }
         }
      }
   }

   public static void buildzptucejjuytrjl(class_310 var0) {
      if (configured()
         && var0.method_1569()
         && bckkgzckssokflycpoy != 0L
         && var0.method_22683().method_4490() == bjqyrhzapemzeshzmua
         && GLFW.glfwGetCurrentContext() == bjqyrhzapemzeshzmua
         && GLFW.glfwGetWindowMonitor(bjqyrhzapemzeshzmua) == 0L) {
         int var1 = var0.method_22683().method_4489();
         int var2 = var0.method_22683().method_4506();
         if (buvhmrwzfvrvibolefx != 0) {
            if (bbifebzxqzhcgsrvkeq == var1
               && bfdrnzkzrgftitwqkkm == var2
               && bgylfaoyogwaeiycrms == var0.field_1687
               && bqtjvjhrlxywgmguonb != null
               && bqtjvjhrlxywgmguonb.method_30277() == bgzxsnestutttalmxfp) {
               try {
                  if (bszckwcugsbsuzhekpq(buvhmrwzfvrvibolefx, var1, var2)) {
                     if (bqlmygmprlvevpmuyre) {
                        bimxvfatpqvxjhvqtvy.bkctflqpmnptkckehdv(var0.field_1687, var1, var2, System.nanoTime());
                     } else {
                        bimxvfatpqvxjhvqtvy.bobwzwehhhdsnmvhjhg();
                     }

                     if (!bgqcbxyvcpekwhhoavo) {
                        bgqcbxyvcpekwhhoavo = true;
                        boxwccnhcdybzltyocs.info("Stream Proof active ({})", bsjvwweqosdnpyetthn != 0L ? "existing WGL context" : "shared context");
                     }
                  }
               } catch (LinkageError | RuntimeException var7) {
                  bkctflqpmnptkckehdv(var7);
               } finally {
                  bmrzstfvfgvekvovpzv();
               }
            } else {
               bjgfyeodakgtunxmqri();
            }
         } else {
            if (!bdsywyjtvpbrkbjwblu || !bimxvfatpqvxjhvqtvy.benumylyzzmtucdkghr(var0.field_1687, var1, var2, System.nanoTime())) {
               bjgfyeodakgtunxmqri();
            }
         }
      } else {
         bjgfyeodakgtunxmqri();
      }
   }

   private static void bmrzstfvfgvekvovpzv() {
      bfdrnzkzrgftitwqkkm = 0;
      bbifebzxqzhcgsrvkeq = 0;
      buvhmrwzfvrvibolefx = 0;
      bgylfaoyogwaeiycrms = null;
      bgzxsnestutttalmxfp = null;
      bqlmygmprlvevpmuyre = false;
   }

   private static void bjgfyeodakgtunxmqri() {
      bmrzstfvfgvekvovpzv();
      bimxvfatpqvxjhvqtvy.bobwzwehhhdsnmvhjhg();
      if (bckkgzckssokflycpoy != 0L && GLFW.glfwGetWindowAttrib(bckkgzckssokflycpoy, 131076) == 1) {
         GLFW.glfwHideWindow(bckkgzckssokflycpoy);
      }
   }

   private static boolean bszckwcugsbsuzhekpq(int var0, int var1, int var2) {
      bkctflqpmnptkckehdv(bunsbqrjerpffpbsjyq(bjqyrhzapemzeshzmua));
      MemoryStack var3 = MemoryStack.stackPush();

      try {
         IntBuffer var4 = var3.mallocInt(1);
         IntBuffer var5 = var3.mallocInt(1);
         GLFW.glfwGetFramebufferSize(bckkgzckssokflycpoy, var4, var5);
         if (var4.get(0) <= 0 || var5.get(0) <= 0) {
            throw new IllegalStateException("Stream Proof window has no drawable area");
         }

         if (bsjvwweqosdnpyetthn != 0L) {
            bsxubcxqdnuuobulofm(var0, var1, var2, var4.get(0), var5.get(0));
         } else {
            bvvjsfohvxmiundfxqx(var0, var1, var2, var4.get(0), var5.get(0));
         }
      } catch (Throwable var7) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var3 != null) {
         var3.close();
      }

      if (GLFW.glfwGetWindowAttrib(bckkgzckssokflycpoy, 131076) == 0) {
         GLFW.glfwShowWindow(bckkgzckssokflycpoy);
      }

      return GLFW.glfwGetWindowAttrib(bckkgzckssokflycpoy, 131076) == 1;
   }

   private static void bvvjsfohvxmiundfxqx(int var0, int var1, int var2, int var3, int var4) {
      StreamProofOverlay.benumylyzzmtucdkghr var5 = StreamProofOverlay.benumylyzzmtucdkghr.capture(bjqyrhzapemzeshzmua);
      long var6 = GL32C.glFenceSync(37143, 0);
      GL11C.glFlush();

      try {
         GLFW.glfwMakeContextCurrent(bckkgzckssokflycpoy);
         if (GLFW.glfwGetCurrentContext() != bckkgzckssokflycpoy) {
            throw new IllegalStateException("Could not bind the shared overlay context");
         }

         GL.setCapabilities(brzubwjssbuwnkdkgjx);
         GL32C.glWaitSync(var6, 0, -1L);
         bgwhwihbukxgcmfkmlw(var0, var1, var2, var3, var4);
         bxpnacfqtdowzzsfhid = GL32C.glFenceSync(37143, 0);
         GL11C.glFlush();
         GLFW.glfwSwapBuffers(bckkgzckssokflycpoy);
      } finally {
         var5.restore();
         GL32C.glDeleteSync(var6);
      }
   }

   private static void bsxubcxqdnuuobulofm(int var0, int var1, int var2, int var3, int var4) {
      long var5 = WGL.wglGetCurrentDC();
      long var7 = WGL.wglGetCurrentContext();
      if (var5 != 0L && var7 != 0L && var5 != bsjvwweqosdnpyetthn) {
         try {
            if (!WGL.wglMakeCurrent(bsjvwweqosdnpyetthn, var7)) {
               throw btcdoltxnrjpmsytoay("wglMakeCurrent (overlay)");
            }

            bgwhwihbukxgcmfkmlw(var0, var1, var2, var3, var4);
            if (!GDI32.SwapBuffers(bsjvwweqosdnpyetthn)) {
               throw btcdoltxnrjpmsytoay("SwapBuffers");
            }
         } finally {
            btktsyzjpevueiiqpxe(var5, var7);
         }
      } else {
         throw new IllegalStateException("Game WGL drawable unavailable");
      }
   }

   private static void bgwhwihbukxgcmfkmlw(int var0, int var1, int var2, int var3, int var4) {
      int var5 = GL11C.glGetInteger(36010);
      int var6 = GL11C.glGetInteger(36006);
      boolean var7 = GL11C.glIsEnabled(3089);
      boolean var8 = GL11C.glIsEnabled(36281);
      GL30C.glBindFramebuffer(36009, 0);
      int var9 = GL11C.glGetInteger(3073);
      GL30C.glBindFramebuffer(36008, bxlgpalvibksoteuzsp);

      try {
         GL11C.glDrawBuffer(1029);
         if (var7) {
            GL11C.glDisable(3089);
         }

         if (var8) {
            GL11C.glDisable(36281);
         }

         GL30C.glFramebufferTexture2D(36008, 36064, 3553, var0, 0);
         if (GL30C.glCheckFramebufferStatus(36008) != 36053) {
            throw new IllegalStateException("Overlay framebuffer incomplete");
         }

         GL30C.glBlitFramebuffer(0, 0, var1, var2, 0, 0, var3, var4, 16384, 9728);
      } finally {
         GL30C.glFramebufferTexture2D(36008, 36064, 3553, 0, 0);
         GL11C.glDrawBuffer(var9);
         GL30C.glBindFramebuffer(36008, var5);
         GL30C.glBindFramebuffer(36009, var6);
         if (var7) {
            GL11C.glEnable(3089);
         }

         if (var8) {
            GL11C.glEnable(36281);
         }
      }
   }

   private static void baybhtiurdyyuxsprqe() {
      if (bxpnacfqtdowzzsfhid != 0L) {
         GL32C.glWaitSync(bxpnacfqtdowzzsfhid, 0, -1L);
         GL32C.glDeleteSync(bxpnacfqtdowzzsfhid);
         bxpnacfqtdowzzsfhid = 0L;
      }
   }

   private static StreamProofOverlay.bkctflqpmnptkckehdv bunsbqrjerpffpbsjyq(long var0) {
      MemoryStack var2 = MemoryStack.stackPush();

      StreamProofOverlay.bkctflqpmnptkckehdv var7;
      try {
         IntBuffer var3 = var2.mallocInt(1);
         IntBuffer var4 = var2.mallocInt(1);
         IntBuffer var5 = var2.mallocInt(1);
         IntBuffer var6 = var2.mallocInt(1);
         GLFW.glfwGetWindowPos(var0, var3, var4);
         GLFW.glfwGetWindowSize(var0, var5, var6);
         var7 = new StreamProofOverlay.bkctflqpmnptkckehdv(var3.get(0), var4.get(0), var5.get(0), var6.get(0));
      } catch (Throwable var9) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var8) {
               var9.addSuppressed(var8);
            }
         }

         throw var9;
      }

      if (var2 != null) {
         var2.close();
      }

      return var7;
   }

   private static void bkctflqpmnptkckehdv(StreamProofOverlay.bkctflqpmnptkckehdv var0) {
      if (!var0.equals(bloiyckgdgawtsmxgal) && var0.width() > 0 && var0.height() > 0) {
         if (bloiyckgdgawtsmxgal == null || var0.width() != bloiyckgdgawtsmxgal.width() || var0.height() != bloiyckgdgawtsmxgal.height()) {
            GLFW.glfwSetWindowSize(bckkgzckssokflycpoy, var0.width(), var0.height());
         }

         if (bloiyckgdgawtsmxgal == null || var0.x() != bloiyckgdgawtsmxgal.x() || var0.y() != bloiyckgdgawtsmxgal.y()) {
            GLFW.glfwSetWindowPos(bckkgzckssokflycpoy, var0.x(), var0.y());
         }

         bloiyckgdgawtsmxgal = var0;
      }
   }

   public static void close() {
      bmrzstfvfgvekvovpzv();
      bimxvfatpqvxjhvqtvy.bobwzwehhhdsnmvhjhg();
      bixdjmcqmjqfaeqceiz = false;
      bihzjtuhwvxswjeohhf = false;
      bwexahzfdetyqswnitk = false;
      bdsywyjtvpbrkbjwblu = false;
      bxlijrifaemgrvvxaxs = false;
      blagkjdgiwqenmvqyxg = false;
      bkspdhbelepplphsspt = false;
      bcwlhcgxfmypsjamthi = false;
      bhmlsodyicjqvccbhxi = null;
      bhdcjmviitydniilxbr = null;
      bktaebshqlvuqgogvhg = null;
      bdaysqprdzfvwrampid = Long.MIN_VALUE;
      bwgnsgolnregialypua.method_75686();
      class_11228 var0 = bauctyykxvaznqgmswd;
      class_6367 var1 = bqtjvjhrlxywgmguonb;
      class_9799 var2 = biihdavcvijqzcngucf;
      bauctyykxvaznqgmswd = null;
      bqtjvjhrlxywgmguonb = null;
      state = null;
      biihdavcvijqzcngucf = null;
      bielrnkdpfitbvcvlga = null;

      try {
         if (bjqyrhzapemzeshzmua != 0L && GLFW.glfwGetCurrentContext() == bjqyrhzapemzeshzmua) {
            baybhtiurdyyuxsprqe();
            if (bsjvwweqosdnpyetthn != 0L && bxlgpalvibksoteuzsp != 0) {
               GL30C.glDeleteFramebuffers(bxlgpalvibksoteuzsp);
            }
         }
      } finally {
         bxpnacfqtdowzzsfhid = 0L;

         try {
            if (bfmmyrfndlootdmlgum != 0L && bpxyahdbznezmlpjjka != 0L) {
               User32.SetWindowLongPtr(bfmmyrfndlootdmlgum, -4, bpxyahdbznezmlpjjka);
            }

            if (bsjvwweqosdnpyetthn != 0L) {
               User32.ReleaseDC(bfmmyrfndlootdmlgum, bsjvwweqosdnpyetthn);
            }

            if (bckkgzckssokflycpoy != 0L) {
               GLFW.glfwDestroyWindow(bckkgzckssokflycpoy);
            }

            if (bshmzwrfbqnpsixrvmr != null) {
               bshmzwrfbqnpsixrvmr.free();
            }
         } finally {
            bsjvwweqosdnpyetthn = 0L;
            bfmmyrfndlootdmlgum = 0L;
            bjqyrhzapemzeshzmua = 0L;
            bckkgzckssokflycpoy = 0L;
            bpxyahdbznezmlpjjka = 0L;
            bshmzwrfbqnpsixrvmr = null;
            bloiyckgdgawtsmxgal = null;
            bxlgpalvibksoteuzsp = 0;
            brzubwjssbuwnkdkgjx = null;

            try {
               if (var0 != null) {
                  var0.close();
               }
            } finally {
               try {
                  if (var1 != null) {
                     var1.method_1238();
                  }
               } finally {
                  if (var2 != null) {
                     var2.close();
                  }
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(Throwable var0) {
      if (!bkspdhbelepplphsspt && !bxlijrifaemgrvvxaxs) {
         byeukgstjarhbhuphqn = true;
         boxwccnhcdybzltyocs.warn("Stream Proof overlay failed", var0);

         try {
            close();
         } catch (LinkageError | RuntimeException var2) {
            boxwccnhcdybzltyocs.debug("Stream Proof overlay cleanup failed", var2);
         }
      } else {
         bhdcjmviitydniilxbr = var0;
      }
   }

   public interface CaptureAffinity extends StdCallLibrary {
      Pointer SetWindowLongPtrW(Pointer var1, int var2, Pointer var3);

      int GetWindowLongW(Pointer var1, int var2);

      int SetWindowLongW(Pointer var1, int var2, int var3);

      Pointer GetWindow(Pointer var1, int var2);

      boolean SetWindowDisplayAffinity(Pointer var1, int var2);

      boolean GetWindowDisplayAffinity(Pointer var1, IntByReference var2);
   }

   private record benumylyzzmtucdkghr(long window, long dc, long context, GLCapabilities capabilities) {
      static StreamProofOverlay.benumylyzzmtucdkghr capture(long var0) {
         boolean var2 = GLFW.glfwGetWindowAttrib(var0, 139275) == 221185;
         long var3 = var2 ? WGL.wglGetCurrentDC() : 0L;
         long var5 = var2 ? WGL.wglGetCurrentContext() : 0L;
         if (!var2 || var3 != 0L && var5 != 0L) {
            return new StreamProofOverlay.benumylyzzmtucdkghr(var0, var3, var5, GL.getCapabilities());
         } else {
            throw new IllegalStateException("Game WGL context unavailable");
         }
      }

      void restore() {
         GLFW.glfwMakeContextCurrent(this.window);
         if (this.context != 0L && (WGL.wglGetCurrentDC() != this.dc || WGL.wglGetCurrentContext() != this.context)) {
            StreamProofOverlay.btktsyzjpevueiiqpxe(this.dc, this.context);
         }

         if (GLFW.glfwGetCurrentContext() != this.window) {
            GLFW.glfwMakeContextCurrent(this.window);
         }

         if (GLFW.glfwGetCurrentContext() != this.window) {
            throw new IllegalStateException("Could not restore the game GLFW context");
         } else {
            GL.setCapabilities(this.capabilities);
         }
      }
   }

   private record bkctflqpmnptkckehdv(int x, int y, int width, int height) {
   }
}
