package com.bulletclient.client.module.modules.misc;

import com.bulletclient.client.mixin.ConnectionSendAccessor;
import com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bagcucvjsrtjjyvbiaa;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbqzlhkrjgxbleusvui;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bjderaggywsykvvhajg;
import com.bulletclient.client.util.bkhrarxwflnakigjrqi;
import com.bulletclient.client.util.blxcrugrrztbyaqkyqh;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.bvpngsizhknutdzafhd;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import java.nio.channels.ClosedChannelException;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BooleanSupplier;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_2793;
import net.minecraft.class_2824;
import net.minecraft.class_2827;
import net.minecraft.class_2828;
import net.minecraft.class_2846;
import net.minecraft.class_2848;
import net.minecraft.class_2851;
import net.minecraft.class_2868;
import net.minecraft.class_2879;
import net.minecraft.class_2885;
import net.minecraft.class_2886;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3959;
import net.minecraft.class_4597;
import net.minecraft.class_6374;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_8591;
import net.minecraft.class_9334;
import net.minecraft.class_9836;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2846.class_2847;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bsxubcxqdnuuobulofm extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final ThreadLocal<Boolean> bzrtrydyezhvipndsoj = ThreadLocal.withInitial(() -> false);
   private static com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm bveqsbkdbfhfjaupvhc;
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz boqbfhvdttkttuuerzr;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcvnjrbypafeuxdfbvt;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdvnpatcqvftwteybkx;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bobijopdwvaiekhtqxf;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bgptcpyguotefwmgduf;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbhggelhvjjwimyzqka;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bteozuvenvfphajrarn;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bntrjogeovssjjheppz;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bedliffpzlpnwkvckmr;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx buboblygoqegkzqndot;
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bcfacziaenmyexibzbw;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbmisewhblmxlhlylqe;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzavprrayufiuappcci;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhowaladigpcawnuhwv;
   private volatile bvpngsizhknutdzafhd.benumylyzzmtucdkghr bdghxuqbiozfgegkvno;
   private volatile com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr bhnvhphuqmvofpddvle;
   private volatile String brrgifdvggnqczhhiov;
   private volatile long bizgmwayubpgnicpcjs;
   private boolean bqupfcapsidhcsyitwd;
   private final bagcucvjsrtjjyvbiaa<com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw, class_2535> bqqjukcmelcbogninqc = new bagcucvjsrtjjyvbiaa<>(
      new com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm()
   );
   private static final long blnzmqiiyrirkhodpea = 100000000L;
   private final AtomicInteger bpzinvkakwueckvpils = new AtomicInteger();
   private volatile com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bliokfplsiqrsskthlk;
   private volatile class_243 bigrlpzrouzmexmqjee;
   private volatile int bshzodsjjtlfkivusgn;
   private final com.bulletclient.client.util.bvvjsfohvxmiundfxqx bcirazztkoawqbghlhm = new com.bulletclient.client.util.bvvjsfohvxmiundfxqx();
   private final blxcrugrrztbyaqkyqh bhhncdhuztzzvqxlzti = new blxcrugrrztbyaqkyqh();

   @Override
   public String bzmveneirjkmrmmpmil() {
      return this.bntrjogeovssjjheppz.bzasaihdbjxonxhsoky("Auto")
         ? "Auto " + bbqzlhkrjgxbleusvui.bmxhdmsyyewusypwexs(this.bedliffpzlpnwkvckmr.bhjfvyxsgudcgswdbor()) + "ms target"
         : this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns()
            + " "
            + bbqzlhkrjgxbleusvui.bkctflqpmnptkckehdv(
               bvpngsizhknutdzafhd.beoczkrztkeqinsydnn(this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns())
                  ? this.bcfacziaenmyexibzbw.bssqwvmfvyzmqkwuelc()
                  : this.boqbfhvdttkttuuerzr.bssqwvmfvyzmqkwuelc(),
               bvpngsizhknutdzafhd.beoczkrztkeqinsydnn(this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns())
                  ? this.bcfacziaenmyexibzbw.bvxiifkhmtbttqinsio()
                  : this.boqbfhvdttkttuuerzr.bvxiifkhmtbttqinsio(),
               "ms"
            );
   }

   public bsxubcxqdnuuobulofm() {
      super(
         "FakeLag",
         "Buffers complete gameplay ticks to simulate bounded latency",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.UNAUDITED
      );
      bveqsbkdbfhfjaupvhc = this;
      this.bntrjogeovssjjheppz = this.add(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Dynamic", "Auto", "Fakelag", "Lag range", "Dynamic", "Repel")
      );
      this.bedliffpzlpnwkvckmr = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Target Ping", 180.0, 100.0, 300.0, true, 5.0));
      this.boqbfhvdttkttuuerzr = this.add(new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Delay", 50.0, 600.0, 50.0, 800.0, true, 10.0));
      this.bcvnjrbypafeuxdfbvt = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 0.5, 0.5, 6.0, false, 0.1));
      this.bdvnpatcqvftwteybkx = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Weapon Only", true));
      this.bobijopdwvaiekhtqxf = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Server Pos", true));
      this.buboblygoqegkzqndot = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Color", 1.0F, 0.0F, 0.0F));
      this.bgptcpyguotefwmgduf = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Position Style", "Steve", "Steve", "Box", "Both"));
      this.bbhggelhvjjwimyzqka = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Ghost Opacity", 0.42, 0.1, 0.9, false, 0.01));
      this.bteozuvenvfphajrarn = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Theme Glow", true));
      this.bgptcpyguotefwmgduf.benumylyzzmtucdkghr(this.bobijopdwvaiekhtqxf::bmwcsftxhkayxvxszyk);
      this.bbhggelhvjjwimyzqka
         .benumylyzzmtucdkghr(
            () -> this.bobijopdwvaiekhtqxf.bmwcsftxhkayxvxszyk()
               && (this.bgptcpyguotefwmgduf.bzasaihdbjxonxhsoky("Steve") || this.bgptcpyguotefwmgduf.bzasaihdbjxonxhsoky("Both"))
         );
      this.bteozuvenvfphajrarn
         .benumylyzzmtucdkghr(
            () -> this.bobijopdwvaiekhtqxf.bmwcsftxhkayxvxszyk()
               && (this.bgptcpyguotefwmgduf.bzasaihdbjxonxhsoky("Steve") || this.bgptcpyguotefwmgduf.bzasaihdbjxonxhsoky("Both"))
         );
      this.bcfacziaenmyexibzbw = this.add(new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Combat Delay", 120.0, 180.0, 50.0, 300.0, true, 10.0));
      this.bhowaladigpcawnuhwv = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false));
      this.bbmisewhblmxlhlylqe = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Combat Range", 6.0, 2.0, 8.0, false, 0.5));
      this.bzavprrayufiuappcci = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Offset", 0.9, 0.1, 1.5, false, 0.05));
      this.bedliffpzlpnwkvckmr.benumylyzzmtucdkghr(() -> this.bntrjogeovssjjheppz.bzasaihdbjxonxhsoky("Auto"));
      this.boqbfhvdttkttuuerzr
         .benumylyzzmtucdkghr(
            () -> !this.bntrjogeovssjjheppz.bzasaihdbjxonxhsoky("Auto")
               && !bvpngsizhknutdzafhd.beoczkrztkeqinsydnn(this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns())
         );
      this.bcvnjrbypafeuxdfbvt.benumylyzzmtucdkghr(() -> this.bntrjogeovssjjheppz.bzasaihdbjxonxhsoky("Lag range"));
      this.bcfacziaenmyexibzbw.benumylyzzmtucdkghr(() -> bvpngsizhknutdzafhd.beoczkrztkeqinsydnn(this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns()));
      this.bhowaladigpcawnuhwv.benumylyzzmtucdkghr(() -> bvpngsizhknutdzafhd.beoczkrztkeqinsydnn(this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns()));
      this.bbmisewhblmxlhlylqe.benumylyzzmtucdkghr(() -> bvpngsizhknutdzafhd.beoczkrztkeqinsydnn(this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns()));
      this.bzavprrayufiuappcci.benumylyzzmtucdkghr(() -> bvpngsizhknutdzafhd.beoczkrztkeqinsydnn(this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns()));
   }

   public static boolean bqsnigicpxetdqmcice() {
      return (Boolean)bzrtrydyezhvipndsoj.get();
   }

   public static boolean bbuekdlitqsxplvbkrd() {
      com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm var0 = bveqsbkdbfhfjaupvhc;
      return var0 != null && var0.bqqjukcmelcbogninqc.busy();
   }

   public static void bdmedlwbebenfzwonpa() {
      com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm var0 = bveqsbkdbfhfjaupvhc;
      if (var0 != null) {
         class_310 var1 = class_310.method_1551();
         if (var1 != null && var1.method_18854() && !(Boolean)bzrtrydyezhvipndsoj.get()) {
            var0.buchdgfbnkkchevrcng();
            class_2535 var2 = bygcbzhhqfasvdhrspw(var1);
            class_638 var3 = var1.field_1687;
            if (var0.bkctflqpmnptkckehdv(
               true,
               (BooleanSupplier)(() -> var0.bqqjukcmelcbogninqc.bilvveamvajxwtfwdbx() != null
                  && (var2 == null || var2 != var0.bqqjukcmelcbogninqc.bilvveamvajxwtfwdbx() || var3 != var0.bqqjukcmelcbogninqc.bkgstfxepejjjbyoefg()))
            )) {
               var0.bnmyxavqidrlscjhubh();
            } else if (var1.field_1724 != null && var1.field_1724.method_5805() && !var1.field_1724.method_5765()) {
               var0.bqqjukcmelcbogninqc.bbhsonzwijorxyprpko();
            } else {
               var0.bpzotoruksazpirqayu(false);
            }
         }
      }
   }

   public static com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw boltgrtfmhydqwfvunm() {
      class_310 var0 = class_310.method_1551();
      if (var0 != null && var0.method_18854() && !bqsnigicpxetdqmcice()) {
         com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm var1 = bveqsbkdbfhfjaupvhc;
         if (var1 == null) {
            return new com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw(null, true);
         } else {
            var1.bpzinvkakwueckvpils.incrementAndGet();

            try {
               var1.bliokfplsiqrsskthlk = new com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(System.nanoTime());
               var1.bqqjukcmelcbogninqc.bbhsonzwijorxyprpko();
               return new com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw(var1, !var1.bqqjukcmelcbogninqc.busy());
            } catch (Error | RuntimeException var3) {
               var1.bpzinvkakwueckvpils.decrementAndGet();
               throw var3;
            }
         }
      } else {
         return new com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw(null, false);
      }
   }

   public static boolean bdczushvavjjdrchmom() {
      class_310 var0 = class_310.method_1551();
      if (var0 != null && var0.method_18854() && !bqsnigicpxetdqmcice()) {
         com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm var1 = bveqsbkdbfhfjaupvhc;
         if (var1 == null) {
            return true;
         } else {
            var1.bliokfplsiqrsskthlk = new com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(System.nanoTime());
            var1.bqqjukcmelcbogninqc.bbhsonzwijorxyprpko();
            return !var1.bqqjukcmelcbogninqc.busy();
         }
      } else {
         return false;
      }
   }

   private boolean bshvzgwbkbaojwqaaza() {
      if (this.bpzinvkakwueckvpils.get() > 0) {
         return true;
      } else {
         com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var1 = this.bliokfplsiqrsskthlk;
         if (var1 == null) {
            return false;
         } else {
            long var2 = System.nanoTime() - var1.startedAtNanos();
            return var2 >= 0L && var2 < 100000000L;
         }
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_2535 var0, class_2596<?> var1, ChannelFutureListener var2, boolean var3) {
      com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm var4 = bveqsbkdbfhfjaupvhc;
      if (var4 == null) {
         return false;
      } else if ((Boolean)bzrtrydyezhvipndsoj.get()) {
         var4.bxncoqjatpdqxpxgouc(var1);
         return false;
      } else {
         return var4.bkctflqpmnptkckehdv(
            new com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw(var0, var1, var2, var3, System.nanoTime())
         );
      }
   }

   public static void brasoysvqxzxjcknkbc() {
      com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm var0 = bveqsbkdbfhfjaupvhc;
      if (var0 != null) {
         var0.bgnetokkpxbcmlgeyzp();
      }
   }

   public static void bufeyknpsbpyigasfcc() {
      com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm var0 = bveqsbkdbfhfjaupvhc;
      if (var0 != null) {
         var0.buchdgfbnkkchevrcng();
         var0.bhzflxxsveytqbeocfm();
      }
   }

   private boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var1) {
      class_2596 var2 = var1.packet();
      if (var2 instanceof class_2793) {
         this.biewfgwalhwnlbyyzvf();
         return false;
      } else if (var2 instanceof class_8591) {
         this.bpzotoruksazpirqayu(true);
         return false;
      } else {
         this.bqqjukcmelcbogninqc.bebkbgiicfwcoxzhjvh(var1);
         class_310 var3 = class_310.method_1551();
         class_2535 var4 = bygcbzhhqfasvdhrspw(var3);
         class_2535 var5 = var1.connection();
         class_638 var6 = var3.field_1687;
         if (this.bkctflqpmnptkckehdv(
            true,
            (BooleanSupplier)(() -> this.bqqjukcmelcbogninqc.bilvveamvajxwtfwdbx() != null
               && (this.bqqjukcmelcbogninqc.bilvveamvajxwtfwdbx() != var5 || this.bqqjukcmelcbogninqc.bkgstfxepejjjbyoefg() != var6))
         )) {
            this.bnmyxavqidrlscjhubh();
         }

         if (this.bqqjukcmelcbogninqc.bjbuqboszjjecjhwvtr(var1, var6)) {
            return true;
         } else if (var3.field_1724 == null || var3.field_1724.method_5805() && !var3.field_1724.method_5765()) {
            boolean var7 = bzkstwxwvmfnbzwwxya(var2);
            this.bqqjukcmelcbogninqc.bkqwgsrictoqtiazwbn(var1);
            String var8 = this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns();
            bvpngsizhknutdzafhd.benumylyzzmtucdkghr var9 = this.bdghxuqbiozfgegkvno;
            long var10 = this.bizgmwayubpgnicpcjs;
            boolean var12 = this.bkctflqpmnptkckehdv(var3, var4, var5);
            if (this.bqqjukcmelcbogninqc
               .bkctflqpmnptkckehdv(
                  var1,
                  var7,
                  var12,
                  var6,
                  () -> var10 == this.bizgmwayubpgnicpcjs
                     && var8.equals(this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns())
                     && (!bvpngsizhknutdzafhd.beoczkrztkeqinsydnn(var8) || var9 == this.bdghxuqbiozfgegkvno)
               )) {
               return true;
            } else {
               this.bxncoqjatpdqxpxgouc(var2);
               return false;
            }
         } else {
            this.bpzotoruksazpirqayu(false);
            this.bxncoqjatpdqxpxgouc(var2);
            return false;
         }
      }
   }

   private static boolean bzkstwxwvmfnbzwwxya(class_2596<?> var0) {
      return var0 instanceof class_9836
         || var0 instanceof class_2828
         || var0 instanceof class_2851
         || var0 instanceof class_2848
         || var0 instanceof class_2846
         || var0 instanceof class_2824
         || var0 instanceof class_2886
         || var0 instanceof class_2885
         || var0 instanceof class_2879
         || var0 instanceof class_2868
         || var0 instanceof class_2827
         || var0 instanceof class_6374;
   }

   private static boolean bhxqotgssmnhsolyerz(class_2596<?> var0) {
      return var0 instanceof class_2827 || var0 instanceof class_6374;
   }

   private static boolean bjbuqboszjjecjhwvtr(class_2596<?> var0) {
      return var0 instanceof class_2868 || var0 instanceof class_2848 || var0 instanceof class_2846 var1 && var1.method_12363() == class_2847.field_12974;
   }

   private static Object bupjcdexpmkvgzzrtxp(class_2596<?> var0) {
      if (var0 instanceof class_2868) {
         return "carried-item";
      } else if (var0 instanceof class_2848 var3) {
         String var2 = var3.method_12365().name();
         if (var2.contains("SPRINT")) {
            return "sprint";
         } else {
            return var2.contains("RIDING_JUMP") ? "riding-jump" : var2;
         }
      } else if (var0 instanceof class_2846 var1 && var1.method_12363() == class_2847.field_12974) {
         return "use-item";
      } else {
         return var0 instanceof class_2886 ? "use-item" : null;
      }
   }

   private bvpngsizhknutdzafhd.bvvjsfohvxmiundfxqx bfmwhekfcihizbcwtzd() {
      return new bvpngsizhknutdzafhd.bvvjsfohvxmiundfxqx(
         this.bcfacziaenmyexibzbw.bssqwvmfvyzmqkwuelc(),
         this.bcfacziaenmyexibzbw.bvxiifkhmtbttqinsio(),
         this.bbmisewhblmxlhlylqe.bhjfvyxsgudcgswdbor(),
         this.bzavprrayufiuappcci.bhjfvyxsgudcgswdbor()
      );
   }

   private boolean bkctflqpmnptkckehdv(bvpngsizhknutdzafhd.benumylyzzmtucdkghr var1, String var2, class_2535 var3, Object var4) {
      return !bvpngsizhknutdzafhd.beoczkrztkeqinsydnn(var2) || var1 != null && var1.allows(var2, var3, var4, this.bfmwhekfcihizbcwtzd(), System.nanoTime());
   }

   private void buchdgfbnkkchevrcng() {
      synchronized (this.bqqjukcmelcbogninqc.bqehmihljhdyruymwdz()) {
         this.bizgmwayubpgnicpcjs++;
         this.bdghxuqbiozfgegkvno = null;
         this.bhnvhphuqmvofpddvle = null;
         this.brrgifdvggnqczhhiov = null;
         this.bqupfcapsidhcsyitwd = false;
      }
   }

   private void bylqppvrivjcegolaag(class_310 var1) {
      if (var1.method_18854()) {
         String var2 = this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns();
         if (!bvpngsizhknutdzafhd.beoczkrztkeqinsydnn(var2)) {
            boolean var31;
            synchronized (this.bqqjukcmelcbogninqc.bqehmihljhdyruymwdz()) {
               var31 = bvpngsizhknutdzafhd.beoczkrztkeqinsydnn(this.brrgifdvggnqczhhiov);
               if (var31) {
                  this.bizgmwayubpgnicpcjs++;
               }

               this.bdghxuqbiozfgegkvno = null;
               this.bhnvhphuqmvofpddvle = null;
               this.brrgifdvggnqczhhiov = var2;
               this.bqupfcapsidhcsyitwd = false;
            }

            if (var31) {
               this.bqqjukcmelcbogninqc.bbhsonzwijorxyprpko();
            }
         } else {
            class_2535 var3 = bygcbzhhqfasvdhrspw(var1);
            class_746 var4 = var1.field_1724;
            com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var5;
            long var6;
            synchronized (this.bqqjukcmelcbogninqc.bqehmihljhdyruymwdz()) {
               var5 = this.bhnvhphuqmvofpddvle;
               var6 = this.bizgmwayubpgnicpcjs;
            }

            if (var5 != null && (var5.context().route() != var3 || var5.context().level() != var1.field_1687 || var5.context().actor() != var4)) {
               this.bpzotoruksazpirqayu(true);
               this.bnmyxavqidrlscjhubh();
               var5 = null;
               synchronized (this.bqqjukcmelcbogninqc.bqehmihljhdyruymwdz()) {
                  var6 = this.bizgmwayubpgnicpcjs;
               }
            }

            long var8 = System.nanoTime();
            bvpngsizhknutdzafhd.bvvjsfohvxmiundfxqx var10 = this.bfmwhekfcihizbcwtzd();
            com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx var11 = null;
            if (this.blnkycjhotsdbmeggss()
               && var4 != null
               && var1.field_1687 != null
               && var3 != null
               && var3.method_10758()
               && var4.method_5805()
               && !var4.method_5765()
               && var1.field_1755 == null
               && var1.method_1560() == var4
               && (!this.bdvnpatcqvftwteybkx.bmwcsftxhkayxvxszyk() || bzmjafghqhyoewxwcdt(var1))
               && var10.valid()) {
               var11 = this.bkctflqpmnptkckehdv(var1, var5, var10.combatRange());
            }

            bvpngsizhknutdzafhd.bfxqezogxjgsojjjzvw var12 = null;
            com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var13 = null;
            if (var11 != null) {
               bvpngsizhknutdzafhd.bkctflqpmnptkckehdv var14 = new bvpngsizhknutdzafhd.bkctflqpmnptkckehdv(
                  var2, var3, var1.field_1687, var4, var11.entity(), var11.entity().method_5667()
               );
               class_243 var15 = var4.method_73189();
               class_243 var16 = this.bigrlpzrouzmexmqjee == null ? var15 : this.bigrlpzrouzmexmqjee;
               class_243 var17 = var4.method_18798();
               class_243 var18 = class_243.field_1353;
               long var19 = var5 == null ? 0L : var8 - var5.sampledAtNanos();
               if (var5 != null && bvpngsizhknutdzafhd.benumylyzzmtucdkghr(var5.context(), var14) && var19 >= 10000000L && var19 <= 100000000L) {
                  double var21 = 5.0E7 / var19;
                  var17 = var15.method_1020(var5.actorPosition()).method_1021(var21);
                  var18 = var11.position().method_1020(var5.targetPosition()).method_1021(var21);
               }

               boolean var37 = bprnrggxkjavxdbroxw(var17) && bprnrggxkjavxdbroxw(var18) && var17.method_1027() <= 2.25 && var18.method_1027() <= 2.25;
               if (!var37) {
                  var17 = class_243.field_1353;
                  var18 = class_243.field_1353;
               }

               class_238 var22 = var4.method_5829();
               class_238 var23 = var22.method_997(var16.method_1020(var15));
               class_238 var24 = var22.method_997(var17);
               class_243 var25 = var11.eye().method_1019(var18);
               var12 = new bvpngsizhknutdzafhd.bfxqezogxjgsojjjzvw(
                  var14,
                  var10,
                  var8,
                  bkctflqpmnptkckehdv(var11.eye(), var22),
                  bkctflqpmnptkckehdv(var11.eye(), var23),
                  bkctflqpmnptkckehdv(var25, var24),
                  bkctflqpmnptkckehdv(var25, var23),
                  var15.method_1022(var16),
                  var15.method_1019(var17).method_1022(var16),
                  bkctflqpmnptkckehdv(var11.eye(), var22) - bkctflqpmnptkckehdv(var11.eye(), var24),
                  var37 && bprnrggxkjavxdbroxw(var15) && bprnrggxkjavxdbroxw(var16)
               );
               var13 = new com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr(var14, var15, var11.position(), var8);
            }

            boolean var32;
            synchronized (this.bqqjukcmelcbogninqc.bqehmihljhdyruymwdz()) {
               if (var6 != this.bizgmwayubpgnicpcjs || !var2.equals(this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns())) {
                  return;
               }

               bvpngsizhknutdzafhd.bkctflqpmnptkckehdv var33 = this.bhnvhphuqmvofpddvle == null ? null : this.bhnvhphuqmvofpddvle.context();
               boolean var34 = this.brrgifdvggnqczhhiov != null && !var2.equals(this.brrgifdvggnqczhhiov)
                  || var33 != null && var13 != null && !bvpngsizhknutdzafhd.benumylyzzmtucdkghr(var33, var13.context());
               boolean var35 = var12 == null;
               boolean var36 = var34 || var35;
               if (var36) {
                  this.bizgmwayubpgnicpcjs++;
                  this.bdghxuqbiozfgegkvno = null;
                  this.bqupfcapsidhcsyitwd = this.bqqjukcmelcbogninqc.busy();
               }

               var32 = var36 && this.bqupfcapsidhcsyitwd;
               this.brrgifdvggnqczhhiov = var2;
               this.bhnvhphuqmvofpddvle = var13;
               if (this.bqupfcapsidhcsyitwd && !this.bqqjukcmelcbogninqc.busy()) {
                  this.bqupfcapsidhcsyitwd = false;
               }

               if (!this.bqupfcapsidhcsyitwd && !var35) {
                  this.bdghxuqbiozfgegkvno = bvpngsizhknutdzafhd.bkctflqpmnptkckehdv(var12);
               }
            }

            if (var32) {
               this.bqqjukcmelcbogninqc.bbhsonzwijorxyprpko();
            }
         }
      }
   }

   private com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      class_310 var1, com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var2, double var3
   ) {
      if (bdyoawrbljahdmcyqqi.bsyspgwsgarvbfbdbqd() instanceof class_1657 var6) {
         com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx var7 = this.bkctflqpmnptkckehdv(var1, var6, var3);
         if (var7 != null) {
            return var7;
         }
      }

      if (var2 != null && var2.context().target() instanceof class_1657 var10) {
         com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx var13 = this.bkctflqpmnptkckehdv(var1, var10, var3);
         if (var13 != null) {
            return var13;
         }
      }

      com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx var11 = null;

      for (class_1657 var8 : var1.field_1687.method_18456()) {
         com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx var9 = this.bkctflqpmnptkckehdv(var1, var8, var3);
         if (var9 != null && (var11 == null || var9.distance() < var11.distance())) {
            var11 = var9;
         }
      }

      return var11;
   }

   private com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(class_310 var1, class_1657 var2, double var3) {
      class_746 var5 = var1.field_1724;
      if (var5 != null
         && var2 != var5
         && var2.method_73183() == var1.field_1687
         && var2.method_5805()
         && !var2.method_31481()
         && !var2.method_7325()
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var2)) {
         class_243 var6 = bkhrarxwflnakigjrqi.boaaprbgylwfknkioeb(var2);
         class_238 var7 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var2);
         class_243 var8 = var5.method_33571();
         if (bprnrggxkjavxdbroxw(var6) && bprnrggxkjavxdbroxw(var8) && brtrqdjaojhkiehriqq(var7)) {
            double var9 = bkctflqpmnptkckehdv(var8, var7);
            if (Double.isFinite(var9) && !(var9 > var3)) {
               class_243 var11 = new class_243(
                  Math.max(var7.field_1323, Math.min(var7.field_1320, var8.field_1352)),
                  Math.max(var7.field_1322, Math.min(var7.field_1325, var8.field_1351)),
                  Math.max(var7.field_1321, Math.min(var7.field_1324, var8.field_1350))
               );
               if (var8.method_1025(var11) > 1.0E-10
                  && var1.field_1687.method_17742(new class_3959(var8, var11, class_3960.field_17559, class_242.field_1348, var5)).method_17783()
                     != class_240.field_1333) {
                  return null;
               } else {
                  class_243 var12 = var6.method_1031(0.0, var2.method_5751(), 0.0);
                  return bprnrggxkjavxdbroxw(var12)
                     ? new com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx(var2, var6, var7, var12, var9)
                     : null;
               }
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static double bkctflqpmnptkckehdv(class_243 var0, class_238 var1) {
      double var2 = Math.max(var1.field_1323 - var0.field_1352, Math.max(0.0, var0.field_1352 - var1.field_1320));
      double var4 = Math.max(var1.field_1322 - var0.field_1351, Math.max(0.0, var0.field_1351 - var1.field_1325));
      double var6 = Math.max(var1.field_1321 - var0.field_1350, Math.max(0.0, var0.field_1350 - var1.field_1324));
      return Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
   }

   private static boolean bprnrggxkjavxdbroxw(class_243 var0) {
      return var0 != null && Double.isFinite(var0.field_1352) && Double.isFinite(var0.field_1351) && Double.isFinite(var0.field_1350);
   }

   private static boolean brtrqdjaojhkiehriqq(class_238 var0) {
      return var0 != null
         && Double.isFinite(var0.field_1323)
         && Double.isFinite(var0.field_1322)
         && Double.isFinite(var0.field_1321)
         && Double.isFinite(var0.field_1320)
         && Double.isFinite(var0.field_1325)
         && Double.isFinite(var0.field_1324)
         && var0.field_1323 <= var0.field_1320
         && var0.field_1322 <= var0.field_1325
         && var0.field_1321 <= var0.field_1324;
   }

   private boolean bkctflqpmnptkckehdv(class_310 var1, class_2535 var2, class_2535 var3) {
      if (com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.birifopkrwahjqtmbqy()) {
         return false;
      } else if (this.bshvzgwbkbaojwqaaza()) {
         return false;
      } else if (!this.blnkycjhotsdbmeggss() || briqjsvflebwnawlima.bwpafkljuwyhygpojzm()) {
         return false;
      } else if (var1.field_1724 == null || var1.field_1687 == null || var2 == null) {
         return false;
      } else if (var2 != var3 || !var2.method_10758()) {
         return false;
      } else if (var1.field_1724.method_5805() && !var1.field_1724.method_5765()) {
         if (var1.field_1755 != null || var1.method_1560() != var1.field_1724) {
            return false;
         } else {
            return this.bntrjogeovssjjheppz.bzasaihdbjxonxhsoky("Auto")
                  && !blxcrugrrztbyaqkyqh.bzabxccfmtvhlygaguo(this.bshzodsjjtlfkivusgn, this.bcirazztkoawqbghlhm.bbjgobfpasslrdnzxnz(System.nanoTime()))
               ? false
               : (!this.bdvnpatcqvftwteybkx.bmwcsftxhkayxvxszyk() || bzmjafghqhyoewxwcdt(var1))
                  && this.bkctflqpmnptkckehdv(this.bdghxuqbiozfgegkvno, this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns(), var2, var1.field_1687);
         }
      } else {
         return false;
      }
   }

   private static boolean bzmjafghqhyoewxwcdt(class_310 var0) {
      class_1799 var1 = var0.field_1724.method_6047();
      return var1.method_7960()
         ? false
         : var1.method_31573(class_3489.field_42611)
            || var1.method_31573(class_3489.field_42612)
            || var1.method_31573(class_3489.field_63257)
            || var1.method_58694(class_9334.field_55878) != null
            || var1.method_58694(class_9334.field_63631) != null
            || var1.method_58694(class_9334.field_63632) != null;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bnmyxavqidrlscjhubh();
      this.bgwhwihbukxgcmfkmlw(class_310.method_1551(), true);
      this.bpzotoruksazpirqayu(true);
      this.bqqjukcmelcbogninqc.begsekxpwckjemdfwak();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.buchdgfbnkkchevrcng();
      this.bqqjukcmelcbogninqc.close();
      this.bqqjukcmelcbogninqc.bqrbjtmpnwcibkibgol();
   }

   @Override
   public void bwuobihozjoggitclih() {
      class_310 var1 = class_310.method_1551();
      this.bgwhwihbukxgcmfkmlw(var1, false);
      this.bylqppvrivjcegolaag(var1);
      if (this.bqqjukcmelcbogninqc.bkaydfuqjlhfkmmnsup() != 0) {
         class_2535 var2 = bygcbzhhqfasvdhrspw(var1);
         class_638 var3 = var1.field_1687;
         if (this.bkctflqpmnptkckehdv(
            true,
            (BooleanSupplier)(() -> var2 == null
               || var2 != this.bqqjukcmelcbogninqc.bilvveamvajxwtfwdbx()
               || var3 != this.bqqjukcmelcbogninqc.bkgstfxepejjjbyoefg())
         )) {
            this.bnmyxavqidrlscjhubh();
         } else if (var1.field_1724 != null && var1.field_1724.method_5805() && !var1.field_1724.method_5765()) {
            boolean var4 = !this.bkctflqpmnptkckehdv(var1, var2, var2)
               || this.bntrjogeovssjjheppz.bzasaihdbjxonxhsoky("Lag range") && this.bszckwcugsbsuzhekpq(var1);
            this.bqqjukcmelcbogninqc
               .bjbuqboszjjecjhwvtr(var4, this.bntrjogeovssjjheppz.bzasaihdbjxonxhsoky("Auto") || this.bntrjogeovssjjheppz.bzasaihdbjxonxhsoky("Dynamic"));
         } else {
            this.bpzotoruksazpirqayu(false);
         }
      }
   }

   private boolean bszckwcugsbsuzhekpq(class_310 var1) {
      class_243 var2 = this.bigrlpzrouzmexmqjee;
      if (var2 != null && var1.field_1724 != null) {
         double var3 = this.bcvnjrbypafeuxdfbvt.bhjfvyxsgudcgswdbor();
         return var1.field_1724.method_73189().method_1025(var2) >= var3 * var3;
      } else {
         return false;
      }
   }

   private void bgwhwihbukxgcmfkmlw(class_310 var1, boolean var2) {
      class_2535 var3 = bygcbzhhqfasvdhrspw(var1);
      if (var3 != null && var1.field_1724 != null) {
         if (this.bhhncdhuztzzvqxlzti.bfxqezogxjgsojjjzvw(var3, var1.field_1687, this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns())) {
            this.bvgrnkqxdncxtyotkpz();
            var2 = true;
         }

         long var4 = System.nanoTime();
         if (this.bhhncdhuztzzvqxlzti.bfxqezogxjgsojjjzvw(var2, var4)) {
            class_640 var6 = var1.field_1724.field_3944.method_2871(var1.field_1724.method_5667());
            int var7 = var6 == null ? -1 : var6.method_2959();
            synchronized (this.bqqjukcmelcbogninqc.bqehmihljhdyruymwdz()) {
               boolean var9 = this.bqqjukcmelcbogninqc.busy();
               this.bshzodsjjtlfkivusgn = this.bcirazztkoawqbghlhm.bkctflqpmnptkckehdv(var7, this.bedliffpzlpnwkvckmr.bgchnprwtirmjdwzuhn(), var9, var4);
            }
         }
      } else {
         this.bnmyxavqidrlscjhubh();
      }
   }

   private void bnmyxavqidrlscjhubh() {
      synchronized (this.bqqjukcmelcbogninqc.bqehmihljhdyruymwdz()) {
         this.bhhncdhuztzzvqxlzti.btaeezyvjthnyopwyhc(System.nanoTime());
         this.bvgrnkqxdncxtyotkpz();
      }
   }

   private void bvgrnkqxdncxtyotkpz() {
      synchronized (this.bqqjukcmelcbogninqc.bqehmihljhdyruymwdz()) {
         this.bcirazztkoawqbghlhm.bobwzwehhhdsnmvhjhg();
         this.bshzodsjjtlfkivusgn = 0;
      }
   }

   private void bhylsihmtgfdoioflqh() {
      if (this.blnkycjhotsdbmeggss() && this.bntrjogeovssjjheppz.bzasaihdbjxonxhsoky("Auto")) {
         synchronized (this.bqqjukcmelcbogninqc.bqehmihljhdyruymwdz()) {
            this.bcirazztkoawqbghlhm.bcrjzecsrhrdfmjliwi(System.nanoTime());
            this.bshzodsjjtlfkivusgn = 0;
            this.bqqjukcmelcbogninqc.close();
         }
      }
   }

   private void bhzflxxsveytqbeocfm() {
      this.bhylsihmtgfdoioflqh();
      this.bqqjukcmelcbogninqc.bbhsonzwijorxyprpko();
   }

   private static void bkctflqpmnptkckehdv(List<com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw> var0, Channel var1) {
      if (!var0.isEmpty()) {
         for (com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var3 : var0) {
            bbcajhubpjjjivgrnqs.bgwhwihbukxgcmfkmlw(var3.connection(), var3.packet());
         }

         if (var1 != null) {
            ChannelFuture var8 = var1.newFailedFuture(new ClosedChannelException());

            for (com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var4 : var0) {
               ChannelFutureListener var5 = var4.listener();
               if (var5 != null
                  && var5 != ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE
                  && var5 != ChannelFutureListener.CLOSE
                  && var5 != ChannelFutureListener.CLOSE_ON_FAILURE) {
                  try {
                     var5.operationComplete(var8);
                  } catch (Exception var7) {
                  }
               }
            }
         }
      }
   }

   private void bpzotoruksazpirqayu(boolean var1) {
      this.bkctflqpmnptkckehdv(var1, (BooleanSupplier)(() -> true));
   }

   private boolean bkctflqpmnptkckehdv(boolean var1, BooleanSupplier var2) {
      class_310 var3 = class_310.method_1551();
      return this.bqqjukcmelcbogninqc.bkctflqpmnptkckehdv(var2, bygcbzhhqfasvdhrspw(var3), var3.field_1687, () -> {
         this.bliokfplsiqrsskthlk = null;
         if (var1) {
            this.byjelzpbojcrbjcccwc(var3);
         } else {
            this.buchdgfbnkkchevrcng();
         }
      });
   }

   private void biewfgwalhwnlbyyzvf() {
      class_310 var1 = class_310.method_1551();
      this.bqqjukcmelcbogninqc.bkctflqpmnptkckehdv(bygcbzhhqfasvdhrspw(var1), var1.field_1687, () -> this.byjelzpbojcrbjcccwc(var1));
   }

   private void bgnetokkpxbcmlgeyzp() {
      class_310 var1 = class_310.method_1551();
      this.bqqjukcmelcbogninqc.benumylyzzmtucdkghr(bygcbzhhqfasvdhrspw(var1), var1.field_1687, () -> this.byjelzpbojcrbjcccwc(var1));
   }

   private void byjelzpbojcrbjcccwc(class_310 var1) {
      this.buchdgfbnkkchevrcng();
      this.bliokfplsiqrsskthlk = null;
      this.bigrlpzrouzmexmqjee = var1.field_1724 == null ? null : var1.field_1724.method_73189();
   }

   private static Channel bkctflqpmnptkckehdv(class_2535 var0) {
      return var0 == null ? null : ((ConnectionSendAccessor)var0).bullet$getChannel();
   }

   private void bxncoqjatpdqxpxgouc(class_2596<?> var1) {
      if (var1 instanceof class_2828 var2) {
         this.bqqjukcmelcbogninqc.bkpjlqbgfcljkvburvi();
         class_243 var3 = this.bigrlpzrouzmexmqjee;
         class_310 var4 = class_310.method_1551();
         if (var3 == null) {
            if (var4.field_1724 == null) {
               return;
            }

            var3 = var4.field_1724.method_73189();
         }

         if (var2.method_36171()) {
            this.bigrlpzrouzmexmqjee = new class_243(var2.method_12269(var3.field_1352), var2.method_12268(var3.field_1351), var2.method_12274(var3.field_1350));
         }
      }
   }

   private static class_2535 bygcbzhhqfasvdhrspw(class_310 var0) {
      return var0.method_1562() == null ? null : var0.method_1562().method_48296();
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bobijopdwvaiekhtqxf.bmwcsftxhkayxvxszyk()) {
         class_310 var2 = class_310.method_1551();
         if (var2.field_1724 != null && var2.field_1687 != null) {
            class_2535 var3 = bygcbzhhqfasvdhrspw(var2);
            class_243 var4;
            synchronized (this.bqqjukcmelcbogninqc.bqehmihljhdyruymwdz()) {
               if (!this.bqqjukcmelcbogninqc.busy()
                  || var3 == null
                  || !var3.method_10758()
                  || this.bqqjukcmelcbogninqc.bilvveamvajxwtfwdbx() != var3
                  || this.bqqjukcmelcbogninqc.bkgstfxepejjjbyoefg() != var2.field_1687) {
                  return;
               }

               var4 = this.bigrlpzrouzmexmqjee;
            }

            if (var4 != null) {
               class_243 var5 = var4.method_1020(var2.field_1724.method_73189());
               if (!(var5.method_1027() < 1.0E-6)) {
                  class_238 var6 = var2.field_1724.method_5829().method_997(var5);
                  if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var6)) {
                     class_4597 var7 = var1.consumers();
                     int var8 = bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
                        this.buboblygoqegkzqndot.bpvqghyyqcbnbqxnzhb(),
                        this.buboblygoqegkzqndot.bdbvqfgrrnlykvtdejv(),
                        this.buboblygoqegkzqndot.bceshbgawqaxmizvrdy(),
                        0.2F
                     );
                     int var9 = bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
                        this.buboblygoqegkzqndot.bpvqghyyqcbnbqxnzhb(),
                        this.buboblygoqegkzqndot.bdbvqfgrrnlykvtdejv(),
                        this.buboblygoqegkzqndot.bceshbgawqaxmizvrdy(),
                        1.0F
                     );
                     if (this.bgptcpyguotefwmgduf.bzasaihdbjxonxhsoky("Box") || this.bgptcpyguotefwmgduf.bzasaihdbjxonxhsoky("Both")) {
                        bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var1.matrices(), var7, var6, var8);
                        bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1.matrices(), var7, var6, var9, 2.0F);
                     }

                     if (this.bgptcpyguotefwmgduf.bzasaihdbjxonxhsoky("Steve") || this.bgptcpyguotefwmgduf.bzasaihdbjxonxhsoky("Both")) {
                        int var10 = this.bteozuvenvfphajrarn.bmwcsftxhkayxvxszyk() ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : var9;
                        bjderaggywsykvvhajg.bkctflqpmnptkckehdv(
                           var1.matrices(), var7, var2.field_1724, var4, var10, (float)this.bbhggelhvjjwimyzqka.bhjfvyxsgudcgswdbor()
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private record benumylyzzmtucdkghr(bvpngsizhknutdzafhd.bkctflqpmnptkckehdv context, class_243 actorPosition, class_243 targetPosition, long sampledAtNanos) {
   }

   public static final class bfxqezogxjgsojjjzvw implements AutoCloseable {
      private final com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm bblaejvzcdyivlnymde;
      private final boolean btynuawkwyqlwiymewt;
      private final AtomicBoolean bbrxuegziungjjpywuy = new AtomicBoolean();

      private bfxqezogxjgsojjjzvw(com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm var1, boolean var2) {
         this.bblaejvzcdyivlnymde = var1;
         this.btynuawkwyqlwiymewt = var2;
      }

      public boolean ready() {
         return !this.bbrxuegziungjjpywuy.get()
            && this.btynuawkwyqlwiymewt
            && (
               this.bblaejvzcdyivlnymde == null
                  ? com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bveqsbkdbfhfjaupvhc == null
                  : com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bveqsbkdbfhfjaupvhc == this.bblaejvzcdyivlnymde
                     && !this.bblaejvzcdyivlnymde.bqqjukcmelcbogninqc.busy()
            );
      }

      public void close() {
         if (this.bbrxuegziungjjpywuy.compareAndSet(false, true) && this.bblaejvzcdyivlnymde != null) {
            this.bblaejvzcdyivlnymde.bpzinvkakwueckvpils.decrementAndGet();
         }
      }
   }

   private record bgwhwihbukxgcmfkmlw(class_2535 connection, class_2596<?> packet, ChannelFutureListener listener, boolean flush, long enqueuedAtNanos) {
   }

   private record bkctflqpmnptkckehdv(long startedAtNanos) {
   }

   private final class bsxubcxqdnuuobulofm
      implements bagcucvjsrtjjyvbiaa.bkctflqpmnptkckehdv<com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw, class_2535> {
      @Override
      public boolean bjlipwsdhmnfcoifxjz() {
         return !bsxubcxqdnuuobulofm.this.bshvzgwbkbaojwqaaza() && !com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.birifopkrwahjqtmbqy();
      }

      public boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var1, Object var2) {
         if (!this.bjlipwsdhmnfcoifxjz()) {
            return false;
         } else {
            bvpngsizhknutdzafhd.benumylyzzmtucdkghr var3 = bsxubcxqdnuuobulofm.this.bdghxuqbiozfgegkvno;
            return bsxubcxqdnuuobulofm.this.bkctflqpmnptkckehdv(
               var3, bsxubcxqdnuuobulofm.this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns(), var1.connection(), var2
            );
         }
      }

      @Override
      public long nanoTime() {
         return System.nanoTime();
      }

      public class_2535 benumylyzzmtucdkghr(com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var1) {
         return var1.connection();
      }

      public long bfxqezogxjgsojjjzvw(com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var1) {
         return var1.enqueuedAtNanos();
      }

      public boolean bvvjsfohvxmiundfxqx(com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var1) {
         return var1.packet() instanceof class_9836;
      }

      public boolean bsxubcxqdnuuobulofm(com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var1) {
         return var1.packet() instanceof class_2828;
      }

      public boolean bgwhwihbukxgcmfkmlw(com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var1) {
         return com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bhxqotgssmnhsolyerz(var1.packet());
      }

      public boolean brtrqdjaojhkiehriqq(com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var1) {
         return com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bjbuqboszjjecjhwvtr(var1.packet());
      }

      public Object bqvfnbleutdmpguxhqn(com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var1) {
         return com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bupjcdexpmkvgzzrtxp(var1.packet());
      }

      @Override
      public long blfvygruaiwcarugabg() {
         if (bsxubcxqdnuuobulofm.this.bntrjogeovssjjheppz.bzasaihdbjxonxhsoky("Auto")) {
            return bsxubcxqdnuuobulofm.this.bshzodsjjtlfkivusgn;
         } else if (bvpngsizhknutdzafhd.beoczkrztkeqinsydnn(bsxubcxqdnuuobulofm.this.bntrjogeovssjjheppz.bftnhtyrririhlmzfns())) {
            bvpngsizhknutdzafhd.benumylyzzmtucdkghr var3 = bsxubcxqdnuuobulofm.this.bdghxuqbiozfgegkvno;
            return var3 == null ? 0L : var3.delayMillis();
         } else {
            double var1 = (ThreadLocalRandom.current().nextDouble() + ThreadLocalRandom.current().nextDouble()) * 0.5;
            return Math.round(bsxubcxqdnuuobulofm.this.boqbfhvdttkttuuerzr.bowcxqfcmiqxuqqpbbc(var1));
         }
      }

      @Override
      public void bcqnqnxhpztsfdhbwyb() {
         bsxubcxqdnuuobulofm.this.bcirazztkoawqbghlhm.boajqhetppfjbrcioxp();
         class_310 var1 = class_310.method_1551();
         if (bsxubcxqdnuuobulofm.this.bigrlpzrouzmexmqjee == null && var1.field_1724 != null) {
            bsxubcxqdnuuobulofm.this.bigrlpzrouzmexmqjee = var1.field_1724.method_73189();
         }
      }

      public boolean benumylyzzmtucdkghr(class_2535 var1) {
         Channel var2 = com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var1);
         return var2 != null && var2.isOpen();
      }

      public boolean bfxqezogxjgsojjjzvw(class_2535 var1) {
         return var1 != null && var1.method_10758();
      }

      public boolean bvvjsfohvxmiundfxqx(class_2535 var1) {
         Channel var2 = com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var1);
         return var2 != null && var2.eventLoop().inEventLoop();
      }

      public void bkctflqpmnptkckehdv(class_2535 var1, Runnable var2) {
         com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var1).eventLoop().execute(var2);
      }

      public void bkctflqpmnptkckehdv(class_2535 var1, Runnable var2, long var3) {
         com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var1).eventLoop().schedule(var2, var3, TimeUnit.NANOSECONDS);
      }

      public void bkctflqpmnptkckehdv(class_2535 var1, com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var2) {
         ((ConnectionSendAccessor)var1).bullet$sendPacket(var2.packet(), var2.listener(), var2.flush());
      }

      public void bsxubcxqdnuuobulofm(class_2535 var1) {
         var1.method_52915();
      }

      public void bkctflqpmnptkckehdv(class_2535 var1, List<com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw> var2) {
         com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
            var2, com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var1)
         );
      }

      @Override
      public void bucoluonrhhcgfjnzzy(boolean var1) {
         if (var1) {
            com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bzrtrydyezhvipndsoj.set(true);
         } else {
            com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bzrtrydyezhvipndsoj.remove();
         }
      }
   }

   private record bvvjsfohvxmiundfxqx(class_1657 entity, class_243 position, class_238 box, class_243 eye, double distance) {
   }
}
