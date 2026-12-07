package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bemrxpztnfflzmwnnsx;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bgolqzmnimxmyfggbns;
import com.bulletclient.client.util.bizixshlkorxgnejxrv;
import com.bulletclient.client.util.bwsrjvjsfweibunzlcu;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.function.BooleanSupplier;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10799;
import net.minecraft.class_1109;
import net.minecraft.class_1144;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_8111;
import net.minecraft.class_8143;
import net.minecraft.class_9779;
import net.minecraft.class_4597.class_4598;

public final class bxncoqjatpdqxpxgouc extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bxncoqjatpdqxpxgouc baixvytugiudyekacin;
   private static final long btmywdevelbxfismwoj = System.nanoTime();
   private static final double bmdxsjzhokjxpxcsadc = 4096.0;
   private final bgolqzmnimxmyfggbns bihzsigviivpmeckzme = new bgolqzmnimxmyfggbns();
   private final bemrxpztnfflzmwnnsx bbbziaijpyoavruwibf = new bemrxpztnfflzmwnnsx();
   private class_1109 bncmomshdgznidnsowd;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqpjfyctzpqruahagpt = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("More Controls", false)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bsllpbagldkqmflgogn = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Trigger", "Confirmed Damage", "Submitted", "Confirmed Damage"),
      this.bqpjfyctzpqruahagpt::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw btxsvouczdlybnxdpaq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Targets", "All", "All", "Living", "Players"),
      this.bqpjfyctzpqruahagpt::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw biebbvdftqyzidydrfs = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hit Marker", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvkpetlwpvfqjhblhrq = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hit Sound", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw biufljdjngoclyxvpfd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("World Burst", false), this.bqpjfyctzpqruahagpt::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgfghtaacoebdcwfnjb = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Particles", false), this.bqpjfyctzpqruahagpt::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhidwssrveoagactsvh = this.bkctflqpmnptkckehdv(
      "Combo Window", 2.0, 0.2, 5.0, 0.1, false, this.bqpjfyctzpqruahagpt::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq broqnbtptyabizxkxiq = this.bkctflqpmnptkckehdv(
      "Effect Interval", 0.0, 0.0, 0.5, 0.01, false, this.bqpjfyctzpqruahagpt::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwfsqatuzkkssrfsflq = this.bkctflqpmnptkckehdv(
      "Max Impacts", 16.0, 1.0, 16.0, 1.0, true, this::bcavbxjsceuvkdveuqu
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdksvqmjdbpbjirxrlo = this.bkctflqpmnptkckehdv(
      "Particle Budget", 128.0, 16.0, 256.0, 16.0, true, this::bsvsyyeetutftdxwhna
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brpnhrwxipchcggfixg = this.bkctflqpmnptkckehdv(
      "Render Distance", 96.0, 8.0, 256.0, 8.0, true, this::bcavbxjsceuvkdveuqu
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bxcrfpxenveundkikjo = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
         "Classic Shape", "Cross", "Cross", "Corners", "Dot", "Ring", "Diamond", "Star", "Plus", "Hexagon", "Chevron"
      ),
      this::bqdiyzhqitnilyfeypb
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw boavzhqttnqokpwfckk = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
         "Style", "Impact", new String[]{"Impact", "Shockwave", "Shards", "Classic"}, "marker_style"
      ) {
         @Override
         public void bxlrbwggitbjmynjyzm(String var1) {
            if ("Cross".equals(var1)) {
               super.bxlrbwggitbjmynjyzm("Impact");
            } else if (Arrays.asList(bxncoqjatpdqxpxgouc.this.bxcrfpxenveundkikjo.bvgkcivcsphmfabycgo()).contains(var1)) {
               bxncoqjatpdqxpxgouc.this.bxcrfpxenveundkikjo.bxlrbwggitbjmynjyzm(var1);
               super.bxlrbwggitbjmynjyzm("Classic");
            } else {
               super.bxlrbwggitbjmynjyzm(var1);
            }
         }
      },
      this.biebbvdftqyzidydrfs::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwaurkwvcujprhxrmqj = this.bkctflqpmnptkckehdv(
      "Intensity", 1.0, 0.0, 1.5, 0.05, false, this.biebbvdftqyzidydrfs::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bztpwjbpkqpdowsrdyu = this.bkctflqpmnptkckehdv(
      "Marker Size", 8.0, 3.0, 24.0, 1.0, true, this::boifjywrkvmcmwpnmhz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmxsjoungajkfnpwzcs = this.bkctflqpmnptkckehdv(
      "Marker Fade", 0.35, 0.1, 2.0, 0.05, false, this::boifjywrkvmcmwpnmhz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmpxtxhpnvudfsraqxf = this.bkctflqpmnptkckehdv(
      "Marker Opacity", 1.0, 0.1, 1.0, 0.05, false, this::boifjywrkvmcmwpnmhz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgvdlecnzreazksnprg = this.bkctflqpmnptkckehdv(
      "Marker Thickness", 2.0, 1.0, 6.0, 1.0, true, this::bqdiyzhqitnilyfeypb
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blonttjaarucpzqdcus = this.bkctflqpmnptkckehdv(
      "Marker Gap", 4.0, 0.0, 20.0, 1.0, true, this::boifjywrkvmcmwpnmhz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhadjmlvuydlidcsiyl = this.bkctflqpmnptkckehdv(
      "Marker Pop", 1.35, 0.5, 2.5, 0.05, false, this::boifjywrkvmcmwpnmhz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brsapwvrbgijytpufza = this.bkctflqpmnptkckehdv(
      "Marker Rotation", 0.0, -360.0, 360.0, 15.0, true, this::boifjywrkvmcmwpnmhz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqzkkpmhsgvffwjmnht = this.bkctflqpmnptkckehdv(
      "Marker Offset X", 0.0, -160.0, 160.0, 1.0, true, this::boifjywrkvmcmwpnmhz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzclpxajrfqwqslpito = this.bkctflqpmnptkckehdv(
      "Marker Offset Y", 0.0, -120.0, 120.0, 1.0, true, this::boifjywrkvmcmwpnmhz
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw buyjizwjardrresmwbj = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
         "Burst Style",
         "Ring",
         "Ring",
         "Double Ring",
         "Sphere",
         "Star",
         "Hexagon",
         "Spiral",
         "Slash",
         "Wings",
         "Diamond",
         "Heart",
         "Flower",
         "Crown",
         "Lightning"
      ),
      this::bntkewjjgmdpjwbdtsz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxvuzqcuyucgtgoevre = this.bkctflqpmnptkckehdv(
      "Burst Radius", 1.0, 0.2, 4.0, 0.1, false, this::bntkewjjgmdpjwbdtsz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpmujtvankucxhyxtiv = this.bkctflqpmnptkckehdv(
      "Burst Time", 0.45, 0.1, 2.0, 0.05, false, this::bntkewjjgmdpjwbdtsz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqqjvtntdnsnnowcxxo = this.bkctflqpmnptkckehdv(
      "Line Width", 2.0, 0.5, 6.0, 0.5, false, this::bntkewjjgmdpjwbdtsz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq beycnapvkokdlclhgpp = this.bkctflqpmnptkckehdv(
      "Burst Opacity", 1.0, 0.1, 1.0, 0.05, false, this::bntkewjjgmdpjwbdtsz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjvvtfjrycfjlpssncx = this.bkctflqpmnptkckehdv(
      "Burst Detail", 32.0, 8.0, 64.0, 8.0, true, this::bntkewjjgmdpjwbdtsz
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bpzxhejsgfsldkkvait = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Impact Anchor", "Feet", "Feet", "Center", "Head"), this::bcavbxjsceuvkdveuqu
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqzsvfsavdqjdiydcac = this.bkctflqpmnptkckehdv(
      "Impact Height", 1.0, -1.0, 2.0, 0.1, false, this::bcavbxjsceuvkdveuqu
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blddmdxniidqngsgbte = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Follow Target", false), this::bcavbxjsceuvkdveuqu
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcqyvmeouniyxobbwaa = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true), this::bcavbxjsceuvkdveuqu
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw brvjbpsmlvtvisooznf = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Burst Orientation", "Horizontal", "Horizontal", "Vertical", "Target", "Camera"),
      this::bntkewjjgmdpjwbdtsz
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bximfsfgrwrqztvvgjf = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Burst Motion", "Expand", "Expand", "Contract", "Pulse", "Static"),
      this::bntkewjjgmdpjwbdtsz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bornnuqsoptdaylaegj = this.bkctflqpmnptkckehdv(
      "Burst Rotation", 0.0, -360.0, 360.0, 15.0, true, this::bntkewjjgmdpjwbdtsz
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bgcmyurblnnndwxqgac = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Particle Style", "Sparks", "Sparks", "Dots", "Confetti", "Stars"),
      this::bsvsyyeetutftdxwhna
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmrrhsirndfpbutuhbe = this.bkctflqpmnptkckehdv(
      "Particle Count", 16.0, 4.0, 48.0, 1.0, true, this::bsvsyyeetutftdxwhna
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bketktygrwjacihmumj = this.bkctflqpmnptkckehdv(
      "Particle Time", 0.7, 0.1, 2.5, 0.05, false, this::bsvsyyeetutftdxwhna
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bguwvdodpqlcndzsvgq = this.bkctflqpmnptkckehdv(
      "Particle Speed", 1.4, 0.1, 6.0, 0.1, false, this::bsvsyyeetutftdxwhna
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjxyflbdosfjbefqiph = this.bkctflqpmnptkckehdv(
      "Particle Spread", 240.0, 15.0, 360.0, 15.0, true, this::bsvsyyeetutftdxwhna
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvkdctcnxquknckwbve = this.bkctflqpmnptkckehdv(
      "Particle Gravity", 1.5, 0.0, 8.0, 0.1, false, this::bsvsyyeetutftdxwhna
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brrcnwxmwxsdaxnofvh = this.bkctflqpmnptkckehdv(
      "Particle Drag", 1.0, 0.0, 10.0, 0.1, false, this::bsvsyyeetutftdxwhna
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvbrxfdlghznneiksnj = this.bkctflqpmnptkckehdv(
      "Particle Size", 0.035, 0.01, 0.2, 0.005, false, this::bsvsyyeetutftdxwhna
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnzvkbisaeuommynaek = this.bkctflqpmnptkckehdv(
      "Particle Opacity", 1.0, 0.1, 1.0, 0.05, false, this::bsvsyyeetutftdxwhna
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkigtbnvdgxdiyjpbgm = this.bkctflqpmnptkckehdv(
      "Spark Stretch", 3.0, 1.0, 8.0, 0.5, false, () -> this.bsvsyyeetutftdxwhna() && this.bgcmyurblnnndwxqgac.bzasaihdbjxonxhsoky("Sparks")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxpovvcezsjntsmfsvk = this.bkctflqpmnptkckehdv(
      "Particle Rotation", 180.0, 0.0, 720.0, 15.0, true, this::bsvsyyeetutftdxwhna
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkbduqvhhpujetauzrx = this.bkctflqpmnptkckehdv(
      "Particle Stroke", 2.0, 0.5, 6.0, 0.5, false, this::bsvsyyeetutftdxwhna
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bmbxciinpsjputpfugp = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Color Mode", "Theme", "Theme", "Custom", "Gradient", "Rainbow", "Health", "Combo"),
      this.bqpjfyctzpqruahagpt::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bffwotlkdovhqycxahk = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Marker Color", 1.0F, 1.0F, 1.0F), this::boifjywrkvmcmwpnmhz
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx blxuvxheaoqocvdomtm = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Burst Color", 1.0F, 0.25F, 0.35F), this::bntkewjjgmdpjwbdtsz
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx babiumpingeucmjqubg = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Particle Color", 1.0F, 0.65F, 0.2F), this::bsvsyyeetutftdxwhna
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx brqyficwyxpgyihubkf = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Secondary Color", 0.2F, 0.7F, 1.0F),
      () -> this.bqpjfyctzpqruahagpt.bmwcsftxhkayxvxszyk() && this.bmbxciinpsjputpfugp.bzasaihdbjxonxhsoky("Gradient")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bofopiphahpbpgqqgrx = this.bkctflqpmnptkckehdv(
      "Color Speed",
      0.5,
      0.05,
      8.0,
      0.05,
      false,
      () -> this.bqpjfyctzpqruahagpt.bmwcsftxhkayxvxszyk()
         && (this.bmbxciinpsjputpfugp.bzasaihdbjxonxhsoky("Rainbow") || this.bmbxciinpsjputpfugp.bzasaihdbjxonxhsoky("Gradient"))
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byqelnpumvqzcsrinup = this.bkctflqpmnptkckehdv(
      "Color Saturation",
      1.0,
      0.0,
      1.0,
      0.05,
      false,
      () -> this.bqpjfyctzpqruahagpt.bmwcsftxhkayxvxszyk()
         && !this.bmbxciinpsjputpfugp.bzasaihdbjxonxhsoky("Custom")
         && !this.bmbxciinpsjputpfugp.bzasaihdbjxonxhsoky("Gradient")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bppdahgncurgxagntkm = this.bkctflqpmnptkckehdv(
      "Combo Hue Step",
      18.0,
      0.0,
      120.0,
      1.0,
      true,
      () -> this.bqpjfyctzpqruahagpt.bmwcsftxhkayxvxszyk() && this.bmbxciinpsjputpfugp.bzasaihdbjxonxhsoky("Combo")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bbraafrucjiolgslslx = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Fade Curve", "Linear", "Linear", "Ease Out", "Smooth", "Late"),
      this.bqpjfyctzpqruahagpt::bmwcsftxhkayxvxszyk
   );
   private static final class_2960 bposklrsffvsdylfxac = class_2960.method_60655("bulletclient", "textures/effect/hit_markers.png");
   private static final int bzxuxndmblvmgxxtdod = 96;
   private static final int baulmtblsazonhhocva = 24;
   private static final int bebkzfyhuzcxvpvjwvw = 8;
   private static final int bqlegmygjserawaiyii = 3;
   private static final int bjlrlrhqyislfzedbuu = 768;
   private static final int blbyrvfbwvnjiqsylcz = 1728;
   private static final class_3414 bmqsnphdiefzsgjdspv = byulykeufmoxkldhaiw("hit_impact");
   private static final class_3414 binixcrqzedinyjmvic = byulykeufmoxkldhaiw("hit_pulse");
   private static final class_3414 bccaykudpudrvggqolm = byulykeufmoxkldhaiw("hit_glass");
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bbdaphuytepthwfldmz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
         "Sound", "Match Style", "Match Style", "Impact", "Pulse", "Glass", "Bass", "Click", "Arrow", "Orb", "Chime"
      ) {
         @Override
         public void bxlrbwggitbjmynjyzm(String var1) {
            super.bxlrbwggitbjmynjyzm("Pling".equals(var1) ? "Impact" : var1);
         }
      },
      this.bvkpetlwpvfqjhblhrq::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byyrnuezxhxldrswaqy = this.bkctflqpmnptkckehdv(
      "Volume", 0.7, 0.0, 1.0, 0.05, false, this.bvkpetlwpvfqjhblhrq::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbaqeeshegjaewyygus = this.bkctflqpmnptkckehdv(
      "Pitch", 1.0, 0.5, 2.0, 0.05, false, this::bthtawwatzunohjcboz
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxwbbkqbnkbqrjhzenb = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Rising Pitch", false), this::bthtawwatzunohjcboz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqhhqgmsuxcmrupxctw = this.bkctflqpmnptkckehdv(
      "Pitch Step", 0.08, 0.0, 0.25, 0.01, false, () -> this.bthtawwatzunohjcboz() && this.bxwbbkqbnkbqrjhzenb.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqcqyfkyyammtxbluzv = this.bkctflqpmnptkckehdv(
      "Pitch Steps", 8.0, 1.0, 16.0, 1.0, true, () -> this.bthtawwatzunohjcboz() && this.bxwbbkqbnkbqrjhzenb.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqoqfvdeflabodiruom = this.bkctflqpmnptkckehdv(
      "Pitch Variation", 0.0, 0.0, 0.3, 0.01, false, this::bthtawwatzunohjcboz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqewjtezuaumjgqcwjj = this.bkctflqpmnptkckehdv(
      "Sound Interval", 0.0, 0.0, 0.5, 0.01, false, this::bthtawwatzunohjcboz
   );
   private static final List<bizixshlkorxgnejxrv.benumylyzzmtucdkghr> bkgtowltkkcxnwirqqp = (List<bizixshlkorxgnejxrv.benumylyzzmtucdkghr>)bizixshlkorxgnejxrv.bhxqotgssmnhsolyerz(
         "Ring", 32
      )
      .get(0);
   private static final List<bizixshlkorxgnejxrv.benumylyzzmtucdkghr> bvdgjjwktlvsuxxkcqk = (List<bizixshlkorxgnejxrv.benumylyzzmtucdkghr>)bizixshlkorxgnejxrv.bhxqotgssmnhsolyerz(
         "Diamond", 8
      )
      .get(0);
   private static final List<bizixshlkorxgnejxrv.benumylyzzmtucdkghr> bnndorbourqyzbpbdyo = (List<bizixshlkorxgnejxrv.benumylyzzmtucdkghr>)bizixshlkorxgnejxrv.bhxqotgssmnhsolyerz(
         "Star", 16
      )
      .get(0);
   private static final List<bizixshlkorxgnejxrv.benumylyzzmtucdkghr> boaagzefvfeutcbmzgd = (List<bizixshlkorxgnejxrv.benumylyzzmtucdkghr>)bizixshlkorxgnejxrv.bhxqotgssmnhsolyerz(
         "Hexagon", 8
      )
      .get(0);
   private final List<bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv> baznudiwbqzigoxmrie = new ArrayList(16);
   private Object bcsayptmquteobpkgqc;
   private class_1297 bhxtecipqnhxwixdhrg;
   private long bhdjzuczxayimzpyufj = -1L;
   private long bwytpxulhhdxtanuopl = -1L;
   private long besudeemaatrifilgof;
   private double bywjzntzlmoefkcoagf = 1.0;
   private double bzetvtzarxoafeumazk;
   private int bvgjfwdtyirtclxhxru;

   private static class_3414 byulykeufmoxkldhaiw(String var0) {
      return class_3414.method_47908(class_2960.method_60655("bulletclient", var0));
   }

   public bxncoqjatpdqxpxgouc() {
      super(
         "HitEffect",
         "Mark hits with a crosshair animation and a matching sound.",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bkctflqpmnptkckehdv(
            "Preview Sound", "Play", () -> this.bkctflqpmnptkckehdv(bemrxpztnfflzmwnnsx.bkctflqpmnptkckehdv.PREVIEW, bbddbjsdejmpxqyokhn(), 0, 0L)
         ),
         this.bvkpetlwpvfqjhblhrq::bmwcsftxhkayxvxszyk
      );
      baixvytugiudyekacin = this;
   }

   private com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      String var1, double var2, double var4, double var6, double var8, boolean var10, BooleanSupplier var11
   ) {
      return this.bkctflqpmnptkckehdv(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var1, var2, var4, var6, var10, var8), var11);
   }

   private boolean boifjywrkvmcmwpnmhz() {
      return this.bqpjfyctzpqruahagpt.bmwcsftxhkayxvxszyk() && this.biebbvdftqyzidydrfs.bmwcsftxhkayxvxszyk();
   }

   private boolean bqdiyzhqitnilyfeypb() {
      return this.biebbvdftqyzidydrfs.bmwcsftxhkayxvxszyk() && this.boavzhqttnqokpwfckk.bzasaihdbjxonxhsoky("Classic");
   }

   private boolean bntkewjjgmdpjwbdtsz() {
      return this.bqpjfyctzpqruahagpt.bmwcsftxhkayxvxszyk() && this.biufljdjngoclyxvpfd.bmwcsftxhkayxvxszyk();
   }

   private boolean bsvsyyeetutftdxwhna() {
      return this.bqpjfyctzpqruahagpt.bmwcsftxhkayxvxszyk() && this.bgfghtaacoebdcwfnjb.bmwcsftxhkayxvxszyk();
   }

   private boolean bthtawwatzunohjcboz() {
      return this.bqpjfyctzpqruahagpt.bmwcsftxhkayxvxszyk() && this.bvkpetlwpvfqjhblhrq.bmwcsftxhkayxvxszyk();
   }

   private boolean bcavbxjsceuvkdveuqu() {
      return this.bqpjfyctzpqruahagpt.bmwcsftxhkayxvxszyk()
         && (this.biufljdjngoclyxvpfd.bmwcsftxhkayxvxszyk() || this.bgfghtaacoebdcwfnjb.bmwcsftxhkayxvxszyk());
   }

   private static double bkctflqpmnptkckehdv(com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var0, double var1) {
      double var3 = var0.bhjfvyxsgudcgswdbor();
      return Double.isFinite(var3) ? var3 : var1;
   }

   private static long bbddbjsdejmpxqyokhn() {
      return (System.nanoTime() - btmywdevelbxfismwoj) / 1000000L;
   }

   private void bupjcdexpmkvgzzrtxp() {
      this.baznudiwbqzigoxmrie.clear();
      this.bcsayptmquteobpkgqc = null;
      this.bhxtecipqnhxwixdhrg = null;
      this.bbbziaijpyoavruwibf.bupjcdexpmkvgzzrtxp();
      if (this.bncmomshdgznidnsowd != null) {
         if (this.bxlmatrogqhhngijwkl.method_1483() != null) {
            this.bxlmatrogqhhngijwkl.method_1483().method_4870(this.bncmomshdgznidnsowd);
         }

         this.bncmomshdgznidnsowd = null;
      }

      this.bhdjzuczxayimzpyufj = this.bwytpxulhhdxtanuopl = -1L;
      this.besudeemaatrifilgof = 0L;
      this.bvgjfwdtyirtclxhxru = 0;
      this.bywjzntzlmoefkcoagf = 1.0;
      this.bzetvtzarxoafeumazk = 0.0;
   }

   private boolean bdtsnufgzuzaqvxivlt() {
      if (this.bcsayptmquteobpkgqc != this.bxlmatrogqhhngijwkl.field_1687 || this.bhxtecipqnhxwixdhrg != this.bxlmatrogqhhngijwkl.field_1724) {
         this.bupjcdexpmkvgzzrtxp();
         this.bcsayptmquteobpkgqc = this.bxlmatrogqhhngijwkl.field_1687;
         this.bhxtecipqnhxwixdhrg = this.bxlmatrogqhhngijwkl.field_1724;
      }

      return this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bupjcdexpmkvgzzrtxp();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bupjcdexpmkvgzzrtxp();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bdtsnufgzuzaqvxivlt()) {
         this.bmmkgxmjvlxlvmqsszn(bbddbjsdejmpxqyokhn());
      }
   }

   public static void briqjsvflebwnawlima(class_1297 var0) {
      bttayomqqdisfawluxa(var0);
   }

   public static void bttayomqqdisfawluxa(class_1297 var0) {
      bxncoqjatpdqxpxgouc var1 = baixvytugiudyekacin;
      if (var1 != null && var1.bdtsnufgzuzaqvxivlt() && var1.blnkycjhotsdbmeggss() && var1.bsllpbagldkqmflgogn.bzasaihdbjxonxhsoky("Submitted")) {
         var1.bxespupezflugvkonkt(var0);
      }
   }

   public static void benumylyzzmtucdkghr(class_8143 var0) {
      bxncoqjatpdqxpxgouc var1 = baixvytugiudyekacin;
      if (var1 != null
         && var1.bdtsnufgzuzaqvxivlt()
         && var1.blnkycjhotsdbmeggss()
         && var0 != null
         && var1.bsllpbagldkqmflgogn.bzasaihdbjxonxhsoky("Confirmed Damage")
         && var0.comp_1269() == var1.bxlmatrogqhhngijwkl.field_1724.method_5628()
         && (var0.comp_1268().method_40225(class_8111.field_42320) || var0.comp_1268().method_40225(class_8111.field_52431))) {
         class_1297 var2 = var1.bxlmatrogqhhngijwkl.field_1687.method_8469(var0.comp_1267());
         if (var2 instanceof class_1309) {
            var1.bxespupezflugvkonkt(var2);
         }
      }
   }

   private void bxespupezflugvkonkt(class_1297 var1) {
      if (var1 != null
         && var1 != this.bxlmatrogqhhngijwkl.field_1724
         && !var1.method_31481()
         && var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628()) == var1
         && (!this.btxsvouczdlybnxdpaq.bzasaihdbjxonxhsoky("Players") || var1 instanceof class_1657)
         && (!this.btxsvouczdlybnxdpaq.bzasaihdbjxonxhsoky("Living") || var1 instanceof class_1309)) {
         long var2 = bbddbjsdejmpxqyokhn();
         if (this.bwytpxulhhdxtanuopl < 0L || !(var2 - this.bwytpxulhhdxtanuopl < bkctflqpmnptkckehdv(this.broqnbtptyabizxkxiq, 0.0) * 1000.0)) {
            if (this.bbbziaijpyoavruwibf.bcowusaehrwlnnsyvyr(this.bxlmatrogqhhngijwkl.field_1724.field_6012, var1.method_5628())) {
               this.bvgjfwdtyirtclxhxru = this.bwytpxulhhdxtanuopl >= 0L
                     && var2 - this.bwytpxulhhdxtanuopl <= bkctflqpmnptkckehdv(this.bhidwssrveoagactsvh, 2.0) * 1000.0
                  ? Math.min(64, this.bvgjfwdtyirtclxhxru + 1)
                  : 0;
               this.bwytpxulhhdxtanuopl = this.bhdjzuczxayimzpyufj = var2;
               this.bzetvtzarxoafeumazk = bkctflqpmnptkckehdv(this.bmxsjoungajkfnpwzcs, 0.35) * 1000.0;
               this.bywjzntzlmoefkcoagf = var1 instanceof class_1309 var4
                  ? bizixshlkorxgnejxrv.bgwhwihbukxgcmfkmlw(var4.method_6032() / Math.max(0.1F, var4.method_6063()), 0.0, 1.0, 1.0)
                  : 1.0;
               this.besudeemaatrifilgof++;
               if (this.bvkpetlwpvfqjhblhrq.bmwcsftxhkayxvxszyk()) {
                  this.bkctflqpmnptkckehdv(bemrxpztnfflzmwnnsx.bkctflqpmnptkckehdv.HIT, var2, this.bvgjfwdtyirtclxhxru, this.besudeemaatrifilgof);
               }

               if (this.biufljdjngoclyxvpfd.bmwcsftxhkayxvxszyk() || this.bgfghtaacoebdcwfnjb.bmwcsftxhkayxvxszyk()) {
                  this.bmmkgxmjvlxlvmqsszn(var2);
                  int var16 = Math.max(1, Math.min(16, (int)bkctflqpmnptkckehdv(this.bwfsqatuzkkssrfsflq, 16.0)));

                  while (this.baznudiwbqzigoxmrie.size() >= var16) {
                     this.baznudiwbqzigoxmrie.remove(0);
                  }

                  double var10000 = bkctflqpmnptkckehdv(this.bqzsvfsavdqjdiydcac, 1.0);
                  String var7 = this.bpzxhejsgfsldkkvait.bftnhtyrririhlmzfns();

                  double var5 = var10000 + switch (var7) {
                     case "Center" -> var1.method_17682() * 0.5;
                     case "Head" -> var1.method_17682();
                     default -> 0.0;
                  };
                  class_243 var17 = var1.method_73189().method_1031(0.0, var5, 0.0);
                  int var18 = 0;

                  for (bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv var10 : this.baznudiwbqzigoxmrie) {
                     if (bizixshlkorxgnejxrv.benumylyzzmtucdkghr(var2, var10.start, var10.particleMillis) < 1.0) {
                        var18 += var10.seeds.size();
                     }
                  }

                  boolean var19 = com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.buqnhhqfbobpqigaewe();
                  int var20 = (int)bkctflqpmnptkckehdv(this.bmrrhsirndfpbutuhbe, 16.0);
                  int var11 = this.bgfghtaacoebdcwfnjb.bmwcsftxhkayxvxszyk()
                     ? bizixshlkorxgnejxrv.bxxahpbipmllcftmlok(
                        var19 ? Math.min(8, var20) : var20, (int)bkctflqpmnptkckehdv(this.bdksvqmjdbpbjirxrlo, 128.0), var18
                     )
                     : 0;
                  List var12 = bizixshlkorxgnejxrv.benumylyzzmtucdkghr(
                     var11, this.besudeemaatrifilgof * -7046029254386353131L + var1.method_5628(), bkctflqpmnptkckehdv(this.bjxyflbdosfjbefqiph, 240.0)
                  );
                  int var13 = (int)bkctflqpmnptkckehdv(this.bjvvtfjrycfjlpssncx, 32.0);
                  List var14 = this.biufljdjngoclyxvpfd.bmwcsftxhkayxvxszyk()
                     ? bkctflqpmnptkckehdv(
                        bizixshlkorxgnejxrv.bhxqotgssmnhsolyerz(this.buyjizwjardrresmwbj.bftnhtyrririhlmzfns(), var19 ? Math.min(16, var13) : var13), var17
                     )
                     : List.of();
                  if (!var14.isEmpty() || !var12.isEmpty()) {
                     List var15 = var12.isEmpty() ? List.of() : benumylyzzmtucdkghr(this.bgcmyurblnnndwxqgac.bftnhtyrririhlmzfns(), var17);
                     this.baznudiwbqzigoxmrie
                        .add(
                           new bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv(
                              var17,
                              var5,
                              var1.method_5628(),
                              var1.method_5667(),
                              var1.method_36454(),
                              var2,
                              this.biufljdjngoclyxvpfd.bmwcsftxhkayxvxszyk() ? bkctflqpmnptkckehdv(this.bpmujtvankucxhyxtiv, 0.45) * 1000.0 : 0.0,
                              this.bgfghtaacoebdcwfnjb.bmwcsftxhkayxvxszyk() ? bkctflqpmnptkckehdv(this.bketktygrwjacihmumj, 0.7) * 1000.0 : 0.0,
                              this.bywjzntzlmoefkcoagf,
                              this.bvgjfwdtyirtclxhxru,
                              var14,
                              var15,
                              this.bgcmyurblnnndwxqgac.bftnhtyrririhlmzfns(),
                              var12
                           )
                        );
                  }
               }
            }
         }
      }
   }

   private void bmmkgxmjvlxlvmqsszn(long var1) {
      if (this.bhdjzuczxayimzpyufj >= 0L && bizixshlkorxgnejxrv.benumylyzzmtucdkghr(var1, this.bhdjzuczxayimzpyufj, this.bzetvtzarxoafeumazk) >= 1.0) {
         this.bhdjzuczxayimzpyufj = -1L;
         this.bzetvtzarxoafeumazk = 0.0;
      }

      Iterator var3 = this.baznudiwbqzigoxmrie.iterator();

      while (var3.hasNext()) {
         bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv var4 = (bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv)var3.next();
         if (bizixshlkorxgnejxrv.benumylyzzmtucdkghr(var1, var4.start, Math.max(var4.burstMillis, var4.particleMillis)) >= 1.0) {
            var3.remove();
         }
      }

      int var5 = Math.max(1, Math.min(16, (int)bkctflqpmnptkckehdv(this.bwfsqatuzkkssrfsflq, 16.0)));

      while (this.baznudiwbqzigoxmrie.size() > var5) {
         this.baznudiwbqzigoxmrie.remove(0);
      }
   }

   private void bkctflqpmnptkckehdv(bemrxpztnfflzmwnnsx.bkctflqpmnptkckehdv var1, long var2, int var4, long var5) {
      double var7 = bkctflqpmnptkckehdv(this.byyrnuezxhxldrswaqy, 0.7);
      if (this.bvkpetlwpvfqjhblhrq.bmwcsftxhkayxvxszyk()
         && !(var7 <= 0.0)
         && this.bxlmatrogqhhngijwkl.method_1483() != null
         && this.bbbziaijpyoavruwibf.bkctflqpmnptkckehdv(var1, var2, bkctflqpmnptkckehdv(this.bqewjtezuaumjgqcwjj, 0.0) * 1000.0)) {
         String var9 = this.bbdaphuytepthwfldmz.bzasaihdbjxonxhsoky("Match Style")
            ? this.boavzhqttnqokpwfckk.bftnhtyrririhlmzfns()
            : this.bbdaphuytepthwfldmz.bftnhtyrririhlmzfns();

         class_3414 var10 = switch (var9) {
            case "Shockwave", "Pulse" -> binixcrqzedinyjmvic;
            case "Shards", "Glass" -> bccaykudpudrvggqolm;
            case "Bass" -> (class_3414)class_3417.field_14624.comp_349();
            case "Click" -> (class_3414)class_3417.field_15015.comp_349();
            case "Arrow" -> class_3417.field_15224;
            case "Orb" -> class_3417.field_14627;
            case "Chime" -> class_3417.field_26980;
            default -> bmqsnphdiefzsgjdspv;
         };
         double var11 = bkctflqpmnptkckehdv(this.bbaqeeshegjaewyygus, 1.0);
         if (this.bxwbbkqbnkbqrjhzenb.bmwcsftxhkayxvxszyk()) {
            var11 += Math.min(var4, (int)bkctflqpmnptkckehdv(this.bqcqyfkyyammtxbluzv, 8.0)) * bkctflqpmnptkckehdv(this.bqhhqgmsuxcmrupxctw, 0.08);
         }

         var11 += Math.sin(var5 * 2.399963229728653) * bkctflqpmnptkckehdv(this.bqoqfvdeflabodiruom, 0.0);
         class_1144 var13 = this.bxlmatrogqhhngijwkl.method_1483();
         if (this.bncmomshdgznidnsowd != null) {
            var13.method_4870(this.bncmomshdgznidnsowd);
         }

         class_1109 var14 = class_1109.method_4757(var10, (float)bizixshlkorxgnejxrv.bgwhwihbukxgcmfkmlw(var11, 0.5, 2.0, 1.0), (float)var7);
         this.bncmomshdgznidnsowd = var1 == bemrxpztnfflzmwnnsx.bkctflqpmnptkckehdv.PREVIEW ? var14 : null;
         var13.method_4873(var14);
      }
   }

   private int bkctflqpmnptkckehdv(
      com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var1, double var2, double var4, int var6, double var7, double var9
   ) {
      if (this.bmbxciinpsjputpfugp.bzasaihdbjxonxhsoky("Theme")) {
         return bizixshlkorxgnejxrv.bvgzgwrclrwtmyyzdmz(bxlrbwggitbjmynjyzm.accent(), var9);
      } else {
         int var11 = bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var1.bpvqghyyqcbnbqxnzhb(), var1.bdbvqfgrrnlykvtdejv(), var1.bceshbgawqaxmizvrdy(), 1.0F);
         int var12 = bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
            this.brqyficwyxpgyihubkf.bpvqghyyqcbnbqxnzhb(),
            this.brqyficwyxpgyihubkf.bdbvqfgrrnlykvtdejv(),
            this.brqyficwyxpgyihubkf.bceshbgawqaxmizvrdy(),
            1.0F
         );
         return bizixshlkorxgnejxrv.bvgzgwrclrwtmyyzdmz(
            bizixshlkorxgnejxrv.bkctflqpmnptkckehdv(
               this.bmbxciinpsjputpfugp.bftnhtyrririhlmzfns(),
               var11,
               var12,
               var2,
               var4,
               var6,
               bkctflqpmnptkckehdv(this.bofopiphahpbpgqqgrx, 0.5),
               bkctflqpmnptkckehdv(this.byqelnpumvqzcsrinup, 1.0),
               bkctflqpmnptkckehdv(this.bppdahgncurgxagntkm, 18.0),
               var7
            ),
            var9
         );
      }
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bdtsnufgzuzaqvxivlt()) {
         if (!this.baznudiwbqzigoxmrie.isEmpty()) {
            if (!this.biufljdjngoclyxvpfd.bmwcsftxhkayxvxszyk() && !this.bgfghtaacoebdcwfnjb.bmwcsftxhkayxvxszyk()) {
               this.baznudiwbqzigoxmrie.clear();
            } else {
               long var2 = bbddbjsdejmpxqyokhn();
               boolean var4 = bgcwxjkavapwgrndxbe.bbhfrprvqiqlkbkfkru();
               bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bcqyvmeouniyxobbwaa.bmwcsftxhkayxvxszyk());

               try {
                  class_4587 var5 = var1.matrices();
                  class_4598 var6 = (class_4598)var1.consumers();
                  class_243 var7 = bgcwxjkavapwgrndxbe.bmhjhibygxraoufyqjg();
                  double var8 = bkctflqpmnptkckehdv(this.brpnhrwxipchcggfixg, 96.0);
                  double var10 = bkctflqpmnptkckehdv(this.bxvuzqcuyucgtgoevre, 1.0);
                  int var12 = Math.max(0, Math.min(256, (int)bkctflqpmnptkckehdv(this.bdksvqmjdbpbjirxrlo, 128.0)));
                  int var13 = 0;

                  for (bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv var15 : this.baznudiwbqzigoxmrie) {
                     if (++var13 > 16) {
                        break;
                     }

                     class_243 var16 = var15.center;
                     if (this.blddmdxniidqngsgbte.bmwcsftxhkayxvxszyk()) {
                        class_1297 var17 = this.bxlmatrogqhhngijwkl.field_1687.method_8469(var15.targetId);
                        if (var17 != null && !var17.method_31481() && var17.method_5667().equals(var15.targetUuid)) {
                           class_243 var18 = var17.method_73189().method_1031(0.0, var15.lift, 0.0);
                           if (var15.center.method_1025(var18) <= 4096.0) {
                              var16 = var18;
                           }
                        }
                     }

                     double var29 = var15.particleMillis / 1000.0;
                     double var19 = var10 * 1.5
                        + 2.0
                        + bkctflqpmnptkckehdv(this.bguwvdodpqlcndzsvgq, 1.4) * var29
                        + 0.5 * bkctflqpmnptkckehdv(this.bvkdctcnxquknckwbve, 1.5) * var29 * var29;
                     if (!(var7.method_1025(var16) > var8 * var8) && bgcwxjkavapwgrndxbe.brtrqdjaojhkiehriqq(var16, var19)) {
                        double var21 = Math.max(0L, var2 - var15.start) / 1000.0;
                        double var23 = bizixshlkorxgnejxrv.benumylyzzmtucdkghr(var2, var15.start, var15.burstMillis);
                        if (this.biufljdjngoclyxvpfd.bmwcsftxhkayxvxszyk() && var23 < 1.0 && !var15.shape.isEmpty()) {
                           this.bkctflqpmnptkckehdv(var5, var6, var7, var16, var15, var23, var21);
                           if (!com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.buqnhhqfbobpqigaewe()) {
                              int var25 = this.bkctflqpmnptkckehdv(
                                 this.blxuvxheaoqocvdomtm, var21, var15.health, var15.combo, 0.0, bkctflqpmnptkckehdv(this.beycnapvkokdlclhgpp, 1.0)
                              );
                              bwsrjvjsfweibunzlcu.bkctflqpmnptkckehdv(
                                 this.bihzsigviivpmeckzme, bgcwxjkavapwgrndxbe.bluwfuyzwvodhlyqzre(), var23, var10, var15.start ^ var15.targetId, var25
                              );
                              bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                                 var5, var6, var16, this.bihzsigviivpmeckzme.xyz(), this.bihzsigviivpmeckzme.colors(), this.bihzsigviivpmeckzme.size()
                              );
                           }
                        }

                        var23 = bizixshlkorxgnejxrv.benumylyzzmtucdkghr(var2, var15.start, var15.particleMillis);
                        if (this.bgfghtaacoebdcwfnjb.bmwcsftxhkayxvxszyk() && var23 < 1.0 && var12 > 0) {
                           int var31 = Math.min(var12, var15.seeds.size());
                           this.bkctflqpmnptkckehdv(var5, var6, var7, var16, var15, var23, var21, var31);
                           var12 -= var31;
                        }
                     }
                  }
               } finally {
                  bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1.consumers());
                  bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var4);
               }
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(
      class_4587 var1, class_4598 var2, class_243 var3, class_243 var4, bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv var5, double var6, double var8
   ) {
      float var10 = (float)(
         bkctflqpmnptkckehdv(this.bxvuzqcuyucgtgoevre, 1.0) * bizixshlkorxgnejxrv.bsxubcxqdnuuobulofm(this.bximfsfgrwrqztvvgjf.bftnhtyrririhlmzfns(), var6)
      );
      int var11 = this.bkctflqpmnptkckehdv(
         this.blxuvxheaoqocvdomtm,
         var8,
         var5.health,
         var5.combo,
         0.0,
         bkctflqpmnptkckehdv(this.beycnapvkokdlclhgpp, 1.0) * bizixshlkorxgnejxrv.bvvjsfohvxmiundfxqx(this.bbraafrucjiolgslslx.bftnhtyrririhlmzfns(), var6)
      );
      var1.method_22903();

      try {
         var1.method_22904(var4.field_1352 - var3.field_1352, var4.field_1351 - var3.field_1351, var4.field_1350 - var3.field_1350);
         String var12 = this.brvjbpsmlvtvisooznf.bftnhtyrririhlmzfns();
         switch (var12) {
            case "Camera":
               var1.method_22907(this.bxlmatrogqhhngijwkl.field_1773.method_19418().method_23767());
               var1.method_22907(class_7833.field_40714.rotationDegrees(90.0F));
               break;
            case "Target":
               var1.method_22907(class_7833.field_40716.rotationDegrees(-var5.yaw));
               var1.method_22907(class_7833.field_40714.rotationDegrees(90.0F));
               break;
            case "Vertical":
               var1.method_22907(class_7833.field_40714.rotationDegrees(90.0F));
         }

         var1.method_22907(class_7833.field_40716.rotationDegrees((float)(bkctflqpmnptkckehdv(this.bornnuqsoptdaylaegj, 0.0) * var8)));
         var1.method_22905(var10, var10, var10);
         var1.method_22904(var3.field_1352 - var5.center.field_1352, var3.field_1351 - var5.center.field_1351, var3.field_1350 - var5.center.field_1350);
         int var19 = 0;

         for (List var14 : var5.shape) {
            if (++var19 > 3) {
               break;
            }

            float var15 = (float)bkctflqpmnptkckehdv(this.bqqjvtntdnsnnowcxxo, 2.0);
            bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(
               var1, var2, var14, var15 * 0.04F, bizixshlkorxgnejxrv.bvgzgwrclrwtmyyzdmz(var11, (var11 >>> 24) / 255.0 * 0.22), false
            );
            bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var1, var2, var14, var15 * 0.009F, var11, false);
         }
      } finally {
         var1.method_22909();
      }
   }

   private void bkctflqpmnptkckehdv(
      class_4587 var1, class_4598 var2, class_243 var3, class_243 var4, bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv var5, double var6, double var8, int var10
   ) {
      double var11 = bizixshlkorxgnejxrv.brdmrfeixepxqautxdi(
         var8, bkctflqpmnptkckehdv(this.bguwvdodpqlcndzsvgq, 1.4), bkctflqpmnptkckehdv(this.brrcnwxmwxsdaxnofvh, 1.0)
      );
      double var13 = 0.5 * bkctflqpmnptkckehdv(this.bvkdctcnxquknckwbve, 1.5) * var8 * var8;
      float var15 = (float)(bkctflqpmnptkckehdv(this.bvbrxfdlghznneiksnj, 0.035) * (1.0 - 0.5 * var6));

      for (int var16 = 0; var16 < var10 && var16 < 48; var16++) {
         bizixshlkorxgnejxrv.bkctflqpmnptkckehdv var17 = (bizixshlkorxgnejxrv.bkctflqpmnptkckehdv)var5.seeds.get(var16);
         bizixshlkorxgnejxrv.benumylyzzmtucdkghr var18 = var17.direction();
         int var19 = this.bkctflqpmnptkckehdv(
            this.babiumpingeucmjqubg,
            var8,
            var5.health,
            var5.combo,
            var17.colorPhase(),
            bkctflqpmnptkckehdv(this.bnzvkbisaeuommynaek, 1.0) * bizixshlkorxgnejxrv.bvvjsfohvxmiundfxqx(this.bbraafrucjiolgslslx.bftnhtyrririhlmzfns(), var6)
         );
         var1.method_22903();

         try {
            var1.method_22904(
               var4.field_1352 - var3.field_1352 + var18.x() * var11,
               var4.field_1351 - var3.field_1351 + var18.y() * var11 - var13,
               var4.field_1350 - var3.field_1350 + var18.z() * var11
            );
            var1.method_22907(this.bxlmatrogqhhngijwkl.field_1773.method_19418().method_23767());
            var1.method_22907(
               class_7833.field_40718
                  .rotationDegrees((float)(var17.colorPhase() * 360.0 + var17.spin() * bkctflqpmnptkckehdv(this.bxpovvcezsjntsmfsvk, 180.0) * var8))
            );
            float var20 = var5.particleStyle.equals("Sparks") ? (float)bkctflqpmnptkckehdv(this.bkigtbnvdgxdiyjpbgm, 3.0) : 1.0F;
            var1.method_22905(var15 * var20, var15, var15);
            var1.method_22904(var3.field_1352 - var5.center.field_1352, var3.field_1351 - var5.center.field_1351, var3.field_1350 - var5.center.field_1350);

            for (List var22 : var5.particleShape) {
               bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var1, var2, var22, (float)bkctflqpmnptkckehdv(this.bkbduqvhhpujetauzrx, 2.0) * 0.18F, var19, false);
            }
         } finally {
            var1.method_22909();
         }
      }
   }

   private static List<List<class_243>> bkctflqpmnptkckehdv(List<List<bizixshlkorxgnejxrv.benumylyzzmtucdkghr>> var0, class_243 var1) {
      ArrayList var2 = new ArrayList(var0.size());

      for (List var4 : var0) {
         ArrayList var5 = new ArrayList(var4.size());

         for (bizixshlkorxgnejxrv.benumylyzzmtucdkghr var7 : var4) {
            var5.add(var1.method_1031(var7.x(), var7.y(), var7.z()));
         }

         var2.add(List.copyOf(var5));
      }

      return List.copyOf(var2);
   }

   private static List<List<class_243>> benumylyzzmtucdkghr(String var0, class_243 var1) {
      List var2 = switch (var0) {
         case "Dots" -> List.of(
            List.of(new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(-1.0, 0.0, 0.0), new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(1.0, 0.0, 0.0)),
            List.of(new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(0.0, -1.0, 0.0), new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(0.0, 1.0, 0.0))
         );
         case "Confetti" -> List.of(
            List.of(
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(-1.0, -0.65, 0.0),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(1.0, -0.65, 0.0),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(1.0, 0.65, 0.0),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(-1.0, 0.65, 0.0),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(-1.0, -0.65, 0.0)
            )
         );
         case "Stars" -> {
            ArrayList var5 = new ArrayList(11);

            for (bizixshlkorxgnejxrv.benumylyzzmtucdkghr var7 : bnndorbourqyzbpbdyo) {
               var5.add(new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(var7.x(), var7.z(), 0.0));
            }

            yield List.of(List.copyOf(var5));
         }
         default -> List.of(List.of(new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(-1.0, 0.0, 0.0), new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(1.0, 0.0, 0.0)));
      };
      return bkctflqpmnptkckehdv(var2, var1);
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      if (this.bdtsnufgzuzaqvxivlt()) {
         double var3 = bkctflqpmnptkckehdv(this.bwaurkwvcujprhxrmqj, 1.0);
         if (this.biebbvdftqyzidydrfs.bmwcsftxhkayxvxszyk() && this.bhdjzuczxayimzpyufj >= 0L && !(var3 <= 0.0)) {
            long var5 = bbddbjsdejmpxqyokhn();
            double var7 = bizixshlkorxgnejxrv.benumylyzzmtucdkghr(var5, this.bhdjzuczxayimzpyufj, this.bzetvtzarxoafeumazk);
            if (!(var7 >= 1.0)) {
               float var9 = (float)(
                  1.0
                     + (bkctflqpmnptkckehdv(this.bhadjmlvuydlidcsiyl, 1.35) - 1.0) * (1.0 - bizixshlkorxgnejxrv.bwhkeubfxxvlrrnioru(Math.min(1.0, var7 * 4.0)))
               );
               double var10 = bizixshlkorxgnejxrv.bvvjsfohvxmiundfxqx(this.bbraafrucjiolgslslx.bftnhtyrririhlmzfns(), var7);
               int var12 = this.bkctflqpmnptkckehdv(
                  this.bffwotlkdovhqycxahk,
                  Math.max(0L, var5 - this.bhdjzuczxayimzpyufj) / 1000.0,
                  this.bywjzntzlmoefkcoagf,
                  this.bvgjfwdtyirtclxhxru,
                  0.0,
                  bkctflqpmnptkckehdv(this.bmpxtxhpnvudfsraqxf, 1.0)
                     * Math.min(1.0, var3)
                     * (this.boavzhqttnqokpwfckk.bzasaihdbjxonxhsoky("Classic") ? var10 : Math.sqrt(var10))
               );
               int var13 = (int)bkctflqpmnptkckehdv(this.bztpwjbpkqpdowsrdyu, 8.0);
               int var14 = Math.max(1, (int)bkctflqpmnptkckehdv(this.bgvdlecnzreazksnprg, 2.0));
               int var15 = (int)bkctflqpmnptkckehdv(this.blonttjaarucpzqdcus, 4.0);
               var1.method_51448().pushMatrix();

               try {
                  var1.method_51448()
                     .translate(
                        var1.method_51421() / 2.0F + (float)bkctflqpmnptkckehdv(this.bqzkkpmhsgvffwjmnht, 0.0),
                        var1.method_51443() / 2.0F + (float)bkctflqpmnptkckehdv(this.bzclpxajrfqwqslpito, 0.0)
                     );
                  var1.method_51448().rotate((float)Math.toRadians(bkctflqpmnptkckehdv(this.brsapwvrbgijytpufza, 0.0) * var7));
                  float var16 = (float)(0.8 + var3 * 0.2) * var9;
                  var1.method_51448().scale(var16, var16);
                  if (!this.boavzhqttnqokpwfckk.bzasaihdbjxonxhsoky("Classic")) {
                     bkctflqpmnptkckehdv(var1, this.boavzhqttnqokpwfckk.bftnhtyrririhlmzfns(), var7, var13, var15, var12);
                     return;
                  }

                  String var17 = this.bxcrfpxenveundkikjo.bftnhtyrririhlmzfns();
                  switch (var17) {
                     case "Dot":
                        bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, -var13 / 2, -var13 / 2, var13, var13, Math.max(1, var13 / 2), var12);
                        break;
                     case "Ring":
                        bkctflqpmnptkckehdv(var1, bkgtowltkkcxnwirqqp, var13 + var15, var14, var12);
                        break;
                     case "Diamond":
                        bkctflqpmnptkckehdv(var1, bvdgjjwktlvsuxxkcqk, var13 + var15, var14, var12);
                        break;
                     case "Star":
                        bkctflqpmnptkckehdv(var1, bnndorbourqyzbpbdyo, var13 + var15, var14, var12);
                        break;
                     case "Hexagon":
                        bkctflqpmnptkckehdv(var1, boaagzefvfeutcbmzgd, var13 + var15, var14, var12);
                        break;
                     case "Chevron":
                        bkctflqpmnptkckehdv(var1, -var13, var15 + var13 / 2.0, 0.0, var15, var14, var12);
                        bkctflqpmnptkckehdv(var1, 0.0, var15, var13, var15 + var13 / 2.0, var14, var12);
                        bkctflqpmnptkckehdv(var1, -var13, -var15 - var13 / 2.0, 0.0, -var15, var14, var12);
                        bkctflqpmnptkckehdv(var1, 0.0, -var15, var13, -var15 - var13 / 2.0, var14, var12);
                        break;
                     case "Corners":
                        for (byte var19 = -1; var19 <= 1; var19 += 2) {
                           for (byte var20 = -1; var20 <= 1; var20 += 2) {
                              int var21 = var19 < 0 ? -var15 - var13 : var15;
                              int var22 = var20 < 0 ? -var15 - var13 : var15;
                              bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var21, var20 < 0 ? var22 : var22 + var13 - var14, var13, var14, var12);
                              bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var19 < 0 ? var21 : var21 + var13 - var14, var22, var14, var13, var12);
                           }
                        }
                        break;
                     default:
                        if (!this.bxcrfpxenveundkikjo.bzasaihdbjxonxhsoky("Plus")) {
                           var1.method_51448().rotate((float) (Math.PI / 4));
                        }

                        bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var15, -var14 / 2, var13, var14, var12);
                        bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, -var15 - var13, -var14 / 2, var13, var14, var12);
                        bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, -var14 / 2, var15, var14, var13, var12);
                        bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, -var14 / 2, -var15 - var13, var14, var13, var12);
                  }
               } finally {
                  var1.method_51448().popMatrix();
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, List<bizixshlkorxgnejxrv.benumylyzzmtucdkghr> var1, double var2, int var4, int var5) {
      for (int var6 = 1; var6 < var1.size(); var6++) {
         bizixshlkorxgnejxrv.benumylyzzmtucdkghr var7 = (bizixshlkorxgnejxrv.benumylyzzmtucdkghr)var1.get(var6 - 1);
         bizixshlkorxgnejxrv.benumylyzzmtucdkghr var8 = (bizixshlkorxgnejxrv.benumylyzzmtucdkghr)var1.get(var6);
         bkctflqpmnptkckehdv(var0, var7.x() * var2, var7.z() * var2, var8.x() * var2, var8.z() * var2, var4, var5);
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, String var1, double var2, int var4, int var5, int var6) {
      byte var7 = switch (var1) {
         case "Shockwave" -> 1;
         case "Shards" -> 2;
         default -> 0;
      };
      int var8 = Math.min(23, (int)(var2 * 24.0));
      int var15 = var8 % 8 * 96;
      int var10 = (var7 * 2 * 3 + var8 / 8) * 96;
      int var11 = Math.max(12, (int)Math.round((var5 + var4) * 3.8));
      int var12 = -var11 / 2;
      int var13 = var6 & 0xFF000000 | 16774631;
      boolean var14 = com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.buqnhhqfbobpqigaewe();
      var0.method_25293(
         class_10799.field_56883,
         bposklrsffvsdylfxac,
         var12,
         var12,
         var15,
         var10,
         var11,
         var11,
         96,
         96,
         768,
         1728,
         var14 ? bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var6, var13, 0.29F) : var6
      );
      if (!var14) {
         var0.method_25293(class_10799.field_56883, bposklrsffvsdylfxac, var12, var12, var15, var10 + 288, var11, var11, 96, 96, 768, 1728, var13);
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, double var1, double var3, double var5, double var7, int var9, int var10) {
      var0.method_51448().pushMatrix();

      try {
         var0.method_51448().translate((float)var1, (float)var3);
         var0.method_51448().rotate((float)Math.atan2(var7 - var3, var5 - var1));
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, 0, -var9 / 2, Math.max(1, (int)Math.ceil(Math.hypot(var5 - var1, var7 - var3))), var9, var10);
      } finally {
         var0.method_51448().popMatrix();
      }
   }

   private record bkctflqpmnptkckehdv(
      class_243 center,
      double lift,
      int targetId,
      UUID targetUuid,
      float yaw,
      long start,
      double burstMillis,
      double particleMillis,
      double health,
      int combo,
      List<List<class_243>> shape,
      List<List<class_243>> particleShape,
      String particleStyle,
      List<bizixshlkorxgnejxrv.bkctflqpmnptkckehdv> seeds
   ) {
   }
}
