package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bfbtcioyyxfaftizqqf;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bgolqzmnimxmyfggbns;
import com.bulletclient.client.util.bkorconfpjkjvhhvzwi;
import com.bulletclient.client.util.bvnzeoacxveukyzsydh;
import com.bulletclient.client.util.bzwvwvvyszofqthnihh;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_4597.class_4598;

public final class bgwhwihbukxgcmfkmlw extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final double blimrmwmxmaplbyzwmk = 0.06;
   private static final double bsvkegavbkqoxuudchv = 16.0;
   private static final double binxqhkuvbkhxbnxkwy = 144.0;
   private static final int bdgibkidgbvlflggegr = 512;
   private static final int bwakiqcmyhbkxhxhwvb = 64;
   private static final int bvwmwhjdgqfqlduqhen = 32;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw brezmohdbjvozhzcgwg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmbpkozzdvxashsohta;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bizlwrsweclfxdmufrk;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwcudizijsszgkvndmp;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfnyhndvgiobhgmzghb;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfhjfdrvtkrbwfiwykk;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwdwatufnkjqsudopyz;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgaaefddvsrdtcffjhn;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bynjrzwurfzftpoukbg;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdqvxelykdzqiuvwedz;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq beleankgibcybzwtfse;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkiityoxpfprttxwfty;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhgssfwdwiewqfdsifj;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzlxfolbxoagvjbxctn;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq boesvxfhwqzhewkcyen;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw btipiiwrxvrbkqsujsm;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbjudadsctyqmoacqkx;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcdssqgtdmraeqxcmgk;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnursmmcruurjrwiebu;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw byfgbhgvbmrkfavvvpj;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvwiarqmeipnwwrpvmo;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq beihwotntrlbbegzgvb;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbmzikkvfgmlodnkuzf;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq biwmujzcfvujixwqrze;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxvxcaaazuenwzazwir;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvgfgtlbjtesuwxmmgi;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbmfgoikkhebumtioil;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnsmltzpiievssgmevb;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvlpjtjwfbaugixqeeb;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byxvcaxntjjybvgfmva;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bggmdasiibigbsnnkxl;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzymzghtttbanjiikzi;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmlgprznjydvtrlabsk;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwoaandhslyatgzugfe;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bszqeukwfmwnhsjcyin;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvjqmdwhxhgmtzyeyiy;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq briiurrcuodabvvxpoc;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjkbcskiphgvpaohnzm;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxlilcwhuxwtodvagyy;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbemjduuddrbqynbzjg;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbfcgbuxvlzsftmfvpx;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgrmyidiwlpasopebcz;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btdimsczzcffqdqxayb;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjlpkpypntfysgdzhbx;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bubwnytrmnwbwgjisrl;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bonruerrlbclgkaoxbw;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfjmyibriydiliymgml;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmjbtndmrmxhoevubii;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxzhumvgkcjharnwkzt;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brynjcxmbvgykieteif;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bpeaqfjayenxivisfuf;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bkunbehzqtbiwjiojmq;
   private final Map<UUID, bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr> bmkgxerepbweuubcjrc = new HashMap();
   private final ArrayDeque<bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv> btdhouwwhnkmmavgptb = new ArrayDeque();
   private final ArrayList<class_243> bfhtkevkfacbtnowndi = new ArrayList();
   private final bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe bctgxfherdzpgcgcmqg = new bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe();
   private final bgolqzmnimxmyfggbns bcbnchudmrseiewised = new bgolqzmnimxmyfggbns();
   private int bdyvshpkqrspoggvrfu;
   private class_638 biigifvlxajxvggqkaw;
   private long[] bdystrcefaxkggwrzzj = new long[0];
   private float[] bkfvombojdxbyleieyz = new float[0];
   private int[] buyiszciduimnugisjb = new int[0];
   private double bulmcbfwfiykrmasdmw;
   private int btycgvmahrsjgaiuxty;

   public bgwhwihbukxgcmfkmlw() {
      super(
         "Breadcrumbs",
         "Draws a fading 3D trail through jumps, falls and flight",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.brezmohdbjvozhzcgwg = this.add(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Style", "Comet", "Rings", "Comet", "Ribbon", "Energy", "Glow", "Line") {
            @Override
            public void bxlrbwggitbjmynjyzm(String var1) {
               super.bxlrbwggitbjmynjyzm("Aurora".equals(var1) ? "Ribbon" : var1);
            }
         }
      );
      this.bizlwrsweclfxdmufrk = this.add(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Palette", "Theme", "Frost", "Rose", "Solar", "Nebula", "Theme", "Custom")
      );
      this.bmbpkozzdvxashsohta = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false));
      this.byfgbhgvbmrkfavvvpj = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Targets", "Self", "Self", "Players", "All"));
      this.bdqvxelykdzqiuvwedz = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Trail Gap", 0.45, 0.2, 1.2, false, 0.05));
      this.beleankgibcybzwtfse = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Head Feather", 0.3, 0.0, 0.8, false, 0.05));
      this.bwcudizijsszgkvndmp = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Ribbon Height", 1.4, 0.25, 3.0, false, 0.05), this::bexxhulxeynhrqocmcp
      );
      this.bfnyhndvgiobhgmzghb = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Ribbon Opacity", 0.35, 0.05, 0.85, false, 0.01), this::bexxhulxeynhrqocmcp
      );
      this.bfhjfdrvtkrbwfiwykk = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Soft Edges", 0.2, 0.0, 0.45, false, 0.01), this::bexxhulxeynhrqocmcp
      );
      this.bwdwatufnkjqsudopyz = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Wave Amplitude", "aurora_amplitude", 0.18, 0.01, 0.75, false, 0.01),
         this::bexxhulxeynhrqocmcp
      );
      this.bgaaefddvsrdtcffjhn = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Wave Speed", "aurora_speed", 1.2, 0.1, 4.0, false, 0.1), this::bexxhulxeynhrqocmcp
      );
      this.bynjrzwurfzftpoukbg = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Wave Count", "aurora_waves", 2.0, 0.5, 6.0, false, 0.25), this::bexxhulxeynhrqocmcp
      );
      this.bkiityoxpfprttxwfty = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Energy Radius", 0.18, 0.04, 0.5, false, 0.01),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Energy")
      );
      this.bhgssfwdwiewqfdsifj = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Strand Width", 0.035, 0.008, 0.08, false, 0.001),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Energy")
      );
      this.bzlxfolbxoagvjbxctn = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Energy Speed", 4.5, 0.5, 10.0, false, 0.1),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Energy")
      );
      this.boesvxfhwqzhewkcyen = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Twist Spacing", 0.45, 0.25, 2.0, false, 0.05),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Energy")
      );
      this.bbjudadsctyqmoacqkx = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Particle Size", 0.035, 0.015, 0.1, false, 0.005),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Glow")
      );
      this.bcdssqgtdmraeqxcmgk = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Particle Spacing", 0.2, 0.08, 0.6, false, 0.01),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Glow")
      );
      this.bnursmmcruurjrwiebu = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Particle Opacity", 0.45, 0.05, 0.85, false, 0.01),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Glow")
      );
      this.bvwiarqmeipnwwrpvmo = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Lifetime", 1.25, 0.25, 10.0, false, 0.25));
      this.beihwotntrlbbegzgvb = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Spacing", 0.05, 0.025, 0.5, false, 0.025));
      this.bbmzikkvfgmlodnkuzf = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Point Limit", 96.0, 16.0, 512.0, true));
      this.biwmujzcfvujixwqrze = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Distance", 64.0, 8.0, 160.0, true));
      this.btipiiwrxvrbkqsujsm = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Energy Colors", "Palette", "Single", "Palette"),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Energy")
      );
      this.bxvxcaaazuenwzazwir = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Line Width", 2.8, 0.5, 5.0, false, 0.1),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Line")
      );
      this.bbmfgoikkhebumtioil = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Comet Width", 0.065, 0.025, 0.25, false, 0.005),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Comet")
      );
      this.bnsmltzpiievssgmevb = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Ring Radius", 0.14, 0.06, 0.4, false, 0.01),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Rings")
      );
      this.bvlpjtjwfbaugixqeeb = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Ring Width", 0.018, 0.004, 0.04, false, 0.002),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Rings")
      );
      this.byxvcaxntjjybvgfmva = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Ring Spacing", 0.45, 0.2, 1.2, false, 0.05),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Rings")
      );
      this.bvgfgtlbjtesuwxmmgi = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Glow Size", 0.22, 0.04, 0.45, false, 0.01),
         () -> this.bexxhulxeynhrqocmcp()
            || this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Energy")
            || this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Comet")
            || this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Rings")
      );
      this.bggmdasiibigbsnnkxl = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Glow Strength", 0.8, 0.0, 1.5, false, 0.05),
         () -> !this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Line")
      );
      this.bzymzghtttbanjiikzi = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Taper", true));
      this.bmlgprznjydvtrlabsk = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Jump Impacts", "jump_rings", true));
      this.bszqeukwfmwnhsjcyin = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
            "Impact Style", "Double", new String[]{"Energy Fissures", "Shockwave", "Starburst", "Double", "Single", "Ripple"}, "ring_style"
         ),
         this.bmlgprznjydvtrlabsk::bmwcsftxhkayxvxszyk
      );
      this.bwoaandhslyatgzugfe = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Takeoff Impact", "takeoff_rings", false),
         this.bmlgprznjydvtrlabsk::bmwcsftxhkayxvxszyk
      );
      this.bvjqmdwhxhgmtzyeyiy = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Wave Opacity", 0.65, 0.05, 1.0, false, 0.01),
         this.bmlgprznjydvtrlabsk::bmwcsftxhkayxvxszyk
      );
      this.briiurrcuodabvvxpoc = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Wave Spacing", 0.14, 0.05, 0.4, false, 0.01),
         () -> this.bmlgprznjydvtrlabsk.bmwcsftxhkayxvxszyk() && !this.bipxlkvuxrwspudktuj() && !this.bszqeukwfmwnhsjcyin.bzasaihdbjxonxhsoky("Single")
      );
      this.bjkbcskiphgvpaohnzm = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Wave Radius", 1.05, 0.5, 4.0, false, 0.05),
         this.bmlgprznjydvtrlabsk::bmwcsftxhkayxvxszyk
      );
      this.bxlilcwhuxwtodvagyy = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Wave Duration", 0.8, 0.2, 1.5, false, 0.02),
         this.bmlgprznjydvtrlabsk::bmwcsftxhkayxvxszyk
      );
      this.bbemjduuddrbqynbzjg = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Wave Width", 1.4, 0.5, 6.0, false, 0.1), this.bmlgprznjydvtrlabsk::bmwcsftxhkayxvxszyk
      );
      this.bbfcgbuxvlzsftmfvpx = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Wave Glow", 0.15, 0.04, 0.35, false, 0.01),
         () -> this.bmlgprznjydvtrlabsk.bmwcsftxhkayxvxszyk() && !this.bipxlkvuxrwspudktuj()
      );
      this.bgrmyidiwlpasopebcz = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Wave Glow Strength", 0.55, 0.0, 1.0, false, 0.05),
         this.bmlgprznjydvtrlabsk::bmwcsftxhkayxvxszyk
      );
      this.btdimsczzcffqdqxayb = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Impact Threshold", "min_landing_drop", 0.45, 0.0, 3.0, false, 0.05),
         this.bmlgprznjydvtrlabsk::bmwcsftxhkayxvxszyk
      );
      this.bjlpkpypntfysgdzhbx = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Impact Boost", 0.12, 0.0, 0.35, false, 0.01),
         this.bmlgprznjydvtrlabsk::bmwcsftxhkayxvxszyk
      );
      this.bubwnytrmnwbwgjisrl = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Alpha", 0.9, 0.05, 1.0, false, 0.05),
         () -> this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Energy")
            || this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Line")
            || this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Rings")
      );
      this.bonruerrlbclgkaoxbw = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Fade", true));
      this.bfjmyibriydiliymgml = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", false));
      this.bmjbtndmrmxhoevubii = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Rainbow", false));
      this.bxzhumvgkcjharnwkzt = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Rainbow Speed", 1.0, 0.1, 5.0, false, 0.1),
         this.bmjbtndmrmxhoevubii::bmwcsftxhkayxvxszyk
      );
      this.brynjcxmbvgykieteif = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Gradient", true), this::bvtoxwedbcnnpdhbire
      );
      this.bpeaqfjayenxivisfuf = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Color", 0.95F, 0.52F, 0.8F),
         () -> this.bizlwrsweclfxdmufrk.bzasaihdbjxonxhsoky("Custom") && !this.bmjbtndmrmxhoevubii.bmwcsftxhkayxvxszyk()
      );
      this.bkunbehzqtbiwjiojmq = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Tail Color", 0.62F, 0.42F, 0.94F),
         () -> this.bizlwrsweclfxdmufrk.bzasaihdbjxonxhsoky("Custom") && this.brynjcxmbvgykieteif.bmwcsftxhkayxvxszyk() && this.bvtoxwedbcnnpdhbire()
      );

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var2 : List.of(
         this.byfgbhgvbmrkfavvvpj,
         this.bdqvxelykdzqiuvwedz,
         this.beleankgibcybzwtfse,
         this.bfnyhndvgiobhgmzghb,
         this.bfhjfdrvtkrbwfiwykk,
         this.bwdwatufnkjqsudopyz,
         this.bgaaefddvsrdtcffjhn,
         this.bynjrzwurfzftpoukbg,
         this.bhgssfwdwiewqfdsifj,
         this.bzlxfolbxoagvjbxctn,
         this.boesvxfhwqzhewkcyen,
         this.btipiiwrxvrbkqsujsm,
         this.bcdssqgtdmraeqxcmgk,
         this.bnursmmcruurjrwiebu,
         this.beihwotntrlbbegzgvb,
         this.bbmzikkvfgmlodnkuzf,
         this.biwmujzcfvujixwqrze,
         this.bvlpjtjwfbaugixqeeb,
         this.byxvcaxntjjybvgfmva,
         this.bvgfgtlbjtesuwxmmgi,
         this.bzymzghtttbanjiikzi,
         this.bszqeukwfmwnhsjcyin,
         this.bvjqmdwhxhgmtzyeyiy,
         this.briiurrcuodabvvxpoc,
         this.bxlilcwhuxwtodvagyy,
         this.bbemjduuddrbqynbzjg,
         this.bbfcgbuxvlzsftmfvpx,
         this.bgrmyidiwlpasopebcz,
         this.btdimsczzcffqdqxayb,
         this.bjlpkpypntfysgdzhbx,
         this.bonruerrlbclgkaoxbw,
         this.bfjmyibriydiliymgml,
         this.bmjbtndmrmxhoevubii,
         this.bxzhumvgkcjharnwkzt,
         this.brynjcxmbvgykieteif,
         this.bkunbehzqtbiwjiojmq
      )) {
         var2.bfxqezogxjgsojjjzvw(() -> true);
      }
   }

   public boolean bdleevxvshvexibubff(String var1) {
      if (!"Showcase".equals(var1) && !"Competitive".equals(var1) && !"Minimal".equals(var1)) {
         return false;
      } else {
         boolean var2 = "Showcase".equals(var1);
         boolean var3 = "Minimal".equals(var1);
         this.brezmohdbjvozhzcgwg.bxlrbwggitbjmynjyzm("Comet");
         this.bizlwrsweclfxdmufrk.bxlrbwggitbjmynjyzm("Theme");
         this.bmjbtndmrmxhoevubii.bdyoawrbljahdmcyqqi(false);
         this.brynjcxmbvgykieteif.bdyoawrbljahdmcyqqi(true);
         this.bvwiarqmeipnwwrpvmo.bvgzgwrclrwtmyyzdmz(var3 ? 0.5 : (var2 ? 1.25 : 0.75));
         this.bbmfgoikkhebumtioil.bvgzgwrclrwtmyyzdmz(var2 ? 0.065 : 0.045);
         this.bvgfgtlbjtesuwxmmgi.bvgzgwrclrwtmyyzdmz(var2 ? 0.2 : 0.13);
         this.bggmdasiibigbsnnkxl.bvgzgwrclrwtmyyzdmz(var2 ? 0.8 : 0.55);
         this.bubwnytrmnwbwgjisrl.bvgzgwrclrwtmyyzdmz(var2 ? 0.8 : 0.65);
         this.bmlgprznjydvtrlabsk.bdyoawrbljahdmcyqqi(!var3);
         this.bwoaandhslyatgzugfe.bdyoawrbljahdmcyqqi(var2);
         this.bszqeukwfmwnhsjcyin.bxlrbwggitbjmynjyzm("Double");
         this.bjkbcskiphgvpaohnzm.bvgzgwrclrwtmyyzdmz(var2 ? 1.1 : 0.85);
         this.bxlilcwhuxwtodvagyy.bvgzgwrclrwtmyyzdmz(var2 ? 0.82 : 0.62);
         this.briiurrcuodabvvxpoc.bvgzgwrclrwtmyyzdmz(0.12);
         this.bbemjduuddrbqynbzjg.bvgzgwrclrwtmyyzdmz(1.4);
         this.bbfcgbuxvlzsftmfvpx.bvgzgwrclrwtmyyzdmz(0.15);
         this.bgrmyidiwlpasopebcz.bvgzgwrclrwtmyyzdmz(var2 ? 0.7 : 0.5);
         this.bvjqmdwhxhgmtzyeyiy.bvgzgwrclrwtmyyzdmz(var2 ? 0.68 : 0.48);
         this.bmbpkozzdvxashsohta.bdyoawrbljahdmcyqqi(false);
         return true;
      }
   }

   @Override
   public String bzmveneirjkmrmmpmil() {
      return this.brezmohdbjvozhzcgwg.bftnhtyrririhlmzfns();
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bnqzpnptqapaitarjbr();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bnqzpnptqapaitarjbr();
   }

   private void bnqzpnptqapaitarjbr() {
      this.bmkgxerepbweuubcjrc.clear();
      this.btdhouwwhnkmmavgptb.clear();
      this.bfhtkevkfacbtnowndi.clear();
      this.biigifvlxajxvggqkaw = null;
      this.bdystrcefaxkggwrzzj = new long[0];
      this.bkfvombojdxbyleieyz = new float[0];
      this.buyiszciduimnugisjb = new int[0];
   }

   @Override
   public void bwuobihozjoggitclih() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         if (this.biigifvlxajxvggqkaw != this.bxlmatrogqhhngijwkl.field_1687) {
            this.bmkgxerepbweuubcjrc.clear();
            this.btdhouwwhnkmmavgptb.clear();
            this.bfhtkevkfacbtnowndi.clear();
            this.biigifvlxajxvggqkaw = this.bxlmatrogqhhngijwkl.field_1687;
         }

         long var1 = System.nanoTime();
         long var3 = this.bvtwpkdyzlsmykxocvh();

         for (bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var6 : this.bmkgxerepbweuubcjrc.values()) {
            bkctflqpmnptkckehdv(var6, var1, var3);
         }

         this.blklinadntqrwjehngz(var1);
         ArrayList var13 = new ArrayList();

         for (class_742 var7 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
            if (this.benumylyzzmtucdkghr(var7) && this.bfxqezogxjgsojjjzvw(var7)) {
               var13.add(var7);
            }
         }

         var13.sort((var1x, var2) -> Double.compare(this.bvvjsfohvxmiundfxqx(var1x), this.bvvjsfohvxmiundfxqx(var2)));
         long var15 = this.bxlmatrogqhhngijwkl.field_1687.method_75260();
         this.bdyvshpkqrspoggvrfu = 0;

         for (class_742 var9 : var13) {
            bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var10 = (bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr)this.bmkgxerepbweuubcjrc
               .computeIfAbsent(var9.method_5667(), var0 -> new bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr());
            this.bkctflqpmnptkckehdv(var9, var10, var1);
            this.bkctflqpmnptkckehdv(var9, var10, var1, var15);
         }

         int var16 = Math.min((int)this.bbmzikkvfgmlodnkuzf.bhjfvyxsgudcgswdbor(), Math.max(2, 512 / Math.max(1, var13.size())));
         int var17 = 64;

         for (class_742 var11 : var13) {
            if (var17 <= 0) {
               break;
            }

            bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var12 = (bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr)this.bmkgxerepbweuubcjrc.get(var11.method_5667());
            if (this.bkctflqpmnptkckehdv(var11, var12, var1, var16)) {
               var17--;
            }
         }

         this.bimvtuyprddbhxufgeb();
         this.bmkgxerepbweuubcjrc
            .entrySet()
            .removeIf(
               var4 -> ((bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr)var4.getValue()).bgwwhnfwijkwwrlccnd.isEmpty()
                  && var1 - ((bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr)var4.getValue()).binqecnjdjsinjecfcd > var3
            );
      } else {
         this.bnqzpnptqapaitarjbr();
      }
   }

   private boolean benumylyzzmtucdkghr(class_742 var1) {
      if (var1.method_5805() && !var1.method_7325()) {
         boolean var2 = var1 == this.bxlmatrogqhhngijwkl.field_1724;
         return this.byfgbhgvbmrkfavvvpj.bzasaihdbjxonxhsoky("All")
            || this.byfgbhgvbmrkfavvvpj.bzasaihdbjxonxhsoky("Self") && var2
            || this.byfgbhgvbmrkfavvvpj.bzasaihdbjxonxhsoky("Players") && !var2;
      } else {
         return false;
      }
   }

   private boolean bfxqezogxjgsojjjzvw(class_742 var1) {
      return var1 == this.bxlmatrogqhhngijwkl.field_1724
         || this.bvvjsfohvxmiundfxqx(var1) <= this.biwmujzcfvujixwqrze.bhjfvyxsgudcgswdbor() * this.biwmujzcfvujixwqrze.bhjfvyxsgudcgswdbor();
   }

   private double bvvjsfohvxmiundfxqx(class_742 var1) {
      double var2 = var1.method_23317() - this.bxlmatrogqhhngijwkl.field_1724.method_23317();
      double var4 = var1.method_23318() - this.bxlmatrogqhhngijwkl.field_1724.method_23318();
      double var6 = var1.method_23321() - this.bxlmatrogqhhngijwkl.field_1724.method_23321();
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   private void bkctflqpmnptkckehdv(class_742 var1, bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var2, long var3) {
      if (var2.entityId != var1.method_5628()) {
         var2.bgwwhnfwijkwwrlccnd.clear();
         var2.brenkpaydhmhugsfbno = null;
         var2.bgpiyfmewjrivaigflj = false;
         var2.baxetykvvsqxxqbsgel = null;
         var2.bssdeskrlctuczirquj = Long.MIN_VALUE;
         var2.boqrjhqdvhtdhhvbgkb = Long.MIN_VALUE;
         var2.bqmasxzyiqlrifrvcwd = 0;
         var2.entityId = var1.method_5628();
      }

      var2.player = var1;
      var2.binqecnjdjsinjecfcd = var3;
   }

   private void bkctflqpmnptkckehdv(class_742 var1, bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var2, long var3, long var5) {
      class_243 var7 = bsxubcxqdnuuobulofm(var1);
      boolean var8 = !var2.bgpiyfmewjrivaigflj || var5 - var2.bssdeskrlctuczirquj != 1L;
      boolean var9 = var2.baxetykvvsqxxqbsgel != null && var2.baxetykvvsqxxqbsgel.method_1025(var7) > bgwhwihbukxgcmfkmlw(var1);
      boolean var10 = var1.method_5799()
         || var1.method_5771()
         || var1.method_6101()
         || var1.method_5765()
         || var1.method_31549().field_7479
         || var1.method_6128();
      var2.baxetykvvsqxxqbsgel = var7;
      var2.bssdeskrlctuczirquj = var5;
      if (!var8 && !var9 && !var10) {
         boolean var11 = var1.method_24828();
         if (!var11) {
            if (var2.bkmyfxzmkzxiyhpnzsj) {
               var2.bqmasxzyiqlrifrvcwd = 1;
               var2.btgkhhkyqzufhtstrth = var1.method_23318();
               if (this.bmlgprznjydvtrlabsk.bmwcsftxhkayxvxszyk()
                  && this.bwoaandhslyatgzugfe.bmwcsftxhkayxvxszyk()
                  && var1.method_23318() - var1.field_5971 > 0.08) {
                  while (this.btdhouwwhnkmmavgptb.size() >= 32) {
                     this.btdhouwwhnkmmavgptb.removeFirst();
                  }

                  class_243 var12 = new class_243(var1.field_6038, var1.field_5971 + 0.035, var1.field_5989);
                  this.bkctflqpmnptkckehdv(var12, var3, 0.85F, var1.method_5628());
               }
            } else {
               var2.bqmasxzyiqlrifrvcwd++;
               var2.btgkhhkyqzufhtstrth = Math.max(var2.btgkhhkyqzufhtstrth, var1.method_23318());
            }
         } else {
            if (!var2.bkmyfxzmkzxiyhpnzsj) {
               double var14 = Math.max(0.0, var2.btgkhhkyqzufhtstrth - var1.method_23318());
               if (this.bmlgprznjydvtrlabsk.bmwcsftxhkayxvxszyk() && var2.bqmasxzyiqlrifrvcwd > 0 && var2.boqrjhqdvhtdhhvbgkb != var5) {
                  this.bkctflqpmnptkckehdv(var1, var3, var14);
                  var2.boqrjhqdvhtdhhvbgkb = var5;
               }
            }

            var2.bqmasxzyiqlrifrvcwd = 0;
            var2.btgkhhkyqzufhtstrth = var1.method_23318();
         }

         var2.bkmyfxzmkzxiyhpnzsj = var11;
      } else {
         bkctflqpmnptkckehdv(var2, var1);
      }
   }

   private static void bkctflqpmnptkckehdv(bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var0, class_742 var1) {
      var0.bgpiyfmewjrivaigflj = true;
      var0.bkmyfxzmkzxiyhpnzsj = var1.method_24828();
      var0.bqmasxzyiqlrifrvcwd = 0;
      var0.btgkhhkyqzufhtstrth = var1.method_23318();
   }

   private void bkctflqpmnptkckehdv(class_742 var1, long var2, double var4) {
      while (this.btdhouwwhnkmmavgptb.size() >= 32) {
         this.btdhouwwhnkmmavgptb.removeFirst();
      }

      float var6 = (float)Math.min(
         1.57, 1.0 + Math.max(0.0, var4 - this.btdimsczzcffqdqxayb.bhjfvyxsgudcgswdbor()) * this.bjlpkpypntfysgdzhbx.bhjfvyxsgudcgswdbor()
      );
      class_243 var7 = new class_243(var1.method_23317(), var1.method_5829().field_1322 + 0.02, var1.method_23321());
      this.bkctflqpmnptkckehdv(var7, var2, var6, var1.method_5628());
   }

   private void bkctflqpmnptkckehdv(class_243 var1, long var2, float var4, int var5) {
      bkorconfpjkjvhhvzwi var6 = null;
      if (this.bipxlkvuxrwspudktuj()) {
         if (this.bdyvshpkqrspoggvrfu++ >= 4) {
            return;
         }

         var6 = bkorconfpjkjvhhvzwi.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, var1, this.bjkbcskiphgvpaohnzm.bhjfvyxsgudcgswdbor() * var4 + 0.3);
      }

      this.btdhouwwhnkmmavgptb.addLast(new bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv(var1, var2, var4, var5, var6));
   }

   private void blklinadntqrwjehngz(long var1) {
      long var3 = Math.max(
         1L,
         (long)((this.bxlilcwhuxwtodvagyy.bhjfvyxsgudcgswdbor() + this.briiurrcuodabvvxpoc.bhjfvyxsgudcgswdbor() * (this.byegzrfyyjlzkreadjv() - 1)) * 1.0E9)
      );

      while (!this.btdhouwwhnkmmavgptb.isEmpty() && var1 - ((bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)this.btdhouwwhnkmmavgptb.peekFirst()).bornNanos >= var3) {
         this.btdhouwwhnkmmavgptb.removeFirst();
      }
   }

   private boolean bkctflqpmnptkckehdv(class_742 var1, bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var2, long var3, int var5) {
      this.bkctflqpmnptkckehdv(var1, var2, var3);
      var2.bdsqiqlgqtbjeakygan = this.bxlmatrogqhhngijwkl.field_1687.method_75260();
      class_243 var6 = bsxubcxqdnuuobulofm(var1);
      boolean var7 = var2.brenkpaydhmhugsfbno == null || var2.brenkpaydhmhugsfbno.method_1025(var6) > bgwhwihbukxgcmfkmlw(var1);
      var2.brenkpaydhmhugsfbno = var6;
      bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw var8 = (bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw)var2.bgwwhnfwijkwwrlccnd.peekLast();
      double var9 = this.beihwotntrlbbegzgvb.bhjfvyxsgudcgswdbor() * this.beihwotntrlbbegzgvb.bhjfvyxsgudcgswdbor();
      if (!var7 && var8 != null && var8.position.method_1025(var6) < var9) {
         return false;
      } else {
         double var11 = var8 != null && !var7 ? var8.arcDistance + var8.position.method_1022(var6) : 0.0;
         var2.bgwwhnfwijkwwrlccnd
            .addLast(new bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw(var6, var3, this.bxlmatrogqhhngijwkl.field_1687.method_75260(), var7, var11));

         while (var2.bgwwhnfwijkwwrlccnd.size() > var5) {
            var2.bgwwhnfwijkwwrlccnd.removeFirst();
         }

         return true;
      }
   }

   private static class_243 bsxubcxqdnuuobulofm(class_742 var0) {
      return new class_243(var0.method_23317(), var0.method_23318() + 0.06, var0.method_23321());
   }

   private long bvtwpkdyzlsmykxocvh() {
      return Math.max(1L, (long)(this.bvwiarqmeipnwwrpvmo.bhjfvyxsgudcgswdbor() * 1.0E9));
   }

   private static void bkctflqpmnptkckehdv(bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var0, long var1, long var3) {
      while (!var0.bgwwhnfwijkwwrlccnd.isEmpty() && var1 - ((bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw)var0.bgwwhnfwijkwwrlccnd.peekFirst()).bornNanos > var3) {
         var0.bgwwhnfwijkwwrlccnd.removeFirst();
      }
   }

   private void bimvtuyprddbhxufgeb() {
      int var1 = 0;

      for (bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var3 : this.bmkgxerepbweuubcjrc.values()) {
         var1 += var3.bgwwhnfwijkwwrlccnd.size();
      }

      while (var1 > 512) {
         bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var8 = null;
         long var9 = Long.MAX_VALUE;

         for (bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var6 : this.bmkgxerepbweuubcjrc.values()) {
            bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw var7 = (bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw)var6.bgwwhnfwijkwwrlccnd.peekFirst();
            if (var7 != null && var7.bornNanos < var9) {
               var9 = var7.bornNanos;
               var8 = var6;
            }
         }

         if (var8 == null) {
            return;
         }

         var8.bgwwhnfwijkwwrlccnd.removeFirst();
         var1--;
      }
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.biigifvlxajxvggqkaw == this.bxlmatrogqhhngijwkl.field_1687
         && (!this.bmkgxerepbweuubcjrc.isEmpty() || !this.btdhouwwhnkmmavgptb.isEmpty())) {
         long var2 = System.nanoTime();
         long var4 = this.bvtwpkdyzlsmykxocvh();
         long var6 = this.bxlmatrogqhhngijwkl.field_1687.method_75260();
         float var8 = this.bxlmatrogqhhngijwkl.method_61966().method_60637(false);
         int var9 = this.bbyylxwukhxvzjmigix();
         class_4587 var10 = var1.matrices();
         class_4598 var11 = (class_4598)var1.consumers();
         bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var12 = bgcwxjkavapwgrndxbe.bluwfuyzwvodhlyqzre();
         this.btycgvmahrsjgaiuxty = 64;
         boolean var13 = bgcwxjkavapwgrndxbe.bbhfrprvqiqlkbkfkru();
         boolean var14 = bgcwxjkavapwgrndxbe.bmhcdmnyrsojsrtmatw();
         bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bfjmyibriydiliymgml.bmwcsftxhkayxvxszyk());

         try {
            bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(false);

            for (bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var16 : this.bmkgxerepbweuubcjrc.values()) {
               if (var16.player != null && this.benumylyzzmtucdkghr(var16.player)) {
                  int var17 = this.bmjbtndmrmxhoevubii.bmwcsftxhkayxvxszyk()
                     ? bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var9, var16.entityId * 37.0, this.bxzhumvgkcjharnwkzt.bhjfvyxsgudcgswdbor(), 1.0F)
                     : var9;
                  this.bkctflqpmnptkckehdv(var16, var10, var11, var2, var4, var6, var8, var17, var12);
               }
            }

            this.bkctflqpmnptkckehdv(var10, var11, var2, var9);
         } finally {
            bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(var14);
            bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var13);
         }
      }
   }

   private void bkctflqpmnptkckehdv(
      bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var1,
      class_4587 var2,
      class_4597 var3,
      long var4,
      long var6,
      long var8,
      float var10,
      int var11,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var12
   ) {
      if (!var1.bgwwhnfwijkwwrlccnd.isEmpty()) {
         bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw var13 = (bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw)var1.bgwwhnfwijkwwrlccnd.peekLast();
         class_243 var14 = this.bkctflqpmnptkckehdv(var1, var10);
         bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var15 = this.bkctflqpmnptkckehdv(var1, var14);
         this.bgzuybapmtnvyoriaaq(var1.bgwwhnfwijkwwrlccnd.size() + 1);
         this.bfhtkevkfacbtnowndi.clear();
         int var16 = 0;

         for (bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw var18 : var1.bgwwhnfwijkwwrlccnd) {
            if (var18.breakBefore && !this.bfhtkevkfacbtnowndi.isEmpty()) {
               this.bkctflqpmnptkckehdv(var2, var3, var16, var4, var6, var11, var12, var15);
               this.bfhtkevkfacbtnowndi.clear();
               var16 = 0;
            }

            class_243 var19 = var18 == var13 && var18.worldTick == var8 && var14 != null ? var14 : var18.position;
            this.bgzuybapmtnvyoriaaq(var16 + 1);
            if (var16 == 0) {
               this.bulmcbfwfiykrmasdmw = var18.arcDistance;
            }

            this.bfhtkevkfacbtnowndi.add(var19);
            this.bdystrcefaxkggwrzzj[var16++] = var18.bornNanos;
         }

         if (var14 != null && var13.worldTick != var8) {
            class_243 var20 = var13.position;
            if (var20.method_1025(var14) > bgwhwihbukxgcmfkmlw(var1.player)) {
               this.bkctflqpmnptkckehdv(var2, var3, var16, var4, var6, var11, var12, var15);
               this.bfhtkevkfacbtnowndi.clear();
               var16 = 0;
            }

            if (var20.method_1025(var14) > 1.0E-7) {
               this.bgzuybapmtnvyoriaaq(var16 + 1);
               this.bfhtkevkfacbtnowndi.add(var14);
               this.bdystrcefaxkggwrzzj[var16++] = var4;
            }
         }

         this.bkctflqpmnptkckehdv(var2, var3, var16, var4, var6, var11, var12, var15);
         this.bfhtkevkfacbtnowndi.clear();
      }
   }

   private bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var1, class_243 var2) {
      class_742 var3 = var1.player;
      if (var3 == null) {
         return null;
      } else {
         class_243 var4 = var2 != null ? var2 : bsxubcxqdnuuobulofm(var3);
         class_238 var5 = var3.method_5829();
         double var6 = var4.field_1352 - var3.method_23317();
         double var8 = var4.field_1351 - 0.06 - var3.method_23318();
         double var10 = var4.field_1350 - var3.method_23321();
         bvnzeoacxveukyzsydh.bkctflqpmnptkckehdv var12 = new bvnzeoacxveukyzsydh.bkctflqpmnptkckehdv(
            var5.field_1323 + var6, var5.field_1322 + var8, var5.field_1321 + var10, var5.field_1320 + var6, var5.field_1325 + var8, var5.field_1324 + var10
         );
         return new bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm(
            var4.field_1352,
            var4.field_1351,
            var4.field_1350,
            var12,
            this.bdqvxelykdzqiuvwedz.bhjfvyxsgudcgswdbor(),
            this.beleankgibcybzwtfse.bhjfvyxsgudcgswdbor()
         );
      }
   }

   private class_243 bkctflqpmnptkckehdv(bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var1, float var2) {
      class_742 var3 = var1.player;
      return var3 != null
            && this.benumylyzzmtucdkghr(var3)
            && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.entityId) == var3
            && this.bfxqezogxjgsojjjzvw(var3)
            && var1.bdsqiqlgqtbjeakygan == this.bxlmatrogqhhngijwkl.field_1687.method_75260()
         ? var3.method_30950(var2).method_1031(0.0, 0.06, 0.0)
         : null;
   }

   private void bkctflqpmnptkckehdv(
      class_4587 var1,
      class_4597 var2,
      int var3,
      long var4,
      long var6,
      int var8,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var9,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var10
   ) {
      if (var3 >= 2) {
         int var11 = var3;
         this.bgzuybapmtnvyoriaaq(var3);
         boolean var12 = this.bexxhulxeynhrqocmcp();
         boolean var13 = this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Energy") && this.btipiiwrxvrbkqsujsm.bzasaihdbjxonxhsoky("Single");
         int var14 = var13 ? this.bbyylxwukhxvzjmigix() : var8;
         boolean var15 = this.brynjcxmbvgykieteif.bmwcsftxhkayxvxszyk() && this.bvtoxwedbcnnpdhbire();
         int var16 = var15 ? this.bvrhgtyrthagmzyhdpo() : var14;
         boolean var17 = this.bzymzghtttbanjiikzi.bmwcsftxhkayxvxszyk();
         float var18 = this.bzsfneunhsmqmyrdust();
         float var19 = Math.max(1, var3 - 1);

         for (int var20 = 0; var20 < var11; var20++) {
            float var21 = var20 / var19;
            double var22 = Math.max(0.0, (double)(var4 - this.bdystrcefaxkggwrzzj[var20]) / var6);
            float var24 = (float)Math.max(0.0, 1.0 - var22);
            float var25 = this.bonruerrlbclgkaoxbw.bmwcsftxhkayxvxszyk() ? var24 * (0.65F + 0.35F * var24) : 1.0F;
            this.bkfvombojdxbyleieyz[var20] = var25;
            this.buyiszciduimnugisjb[var20] = bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var15 ? bkctflqpmnptkckehdv(var16, var14, var21) : var14, var18 * var25);
         }

         if (this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Rings")) {
            if (this.btycgvmahrsjgaiuxty <= 0) {
               return;
            }

            double var26 = Math.min(this.bvgfgtlbjtesuwxmmgi.bhjfvyxsgudcgswdbor() * 0.25, this.bnsmltzpiievssgmevb.bhjfvyxsgudcgswdbor() * 0.5);
            this.btycgvmahrsjgaiuxty = this.btycgvmahrsjgaiuxty
               - bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                  var1,
                  var2,
                  this.bfhtkevkfacbtnowndi,
                  this.buyiszciduimnugisjb,
                  this.bkfvombojdxbyleieyz,
                  this.bulmcbfwfiykrmasdmw,
                  var9,
                  var10,
                  new bvnzeoacxveukyzsydh.bvgzgwrclrwtmyyzdmz(
                     this.bnsmltzpiievssgmevb.bhjfvyxsgudcgswdbor(),
                     this.bvlpjtjwfbaugixqeeb.bhjfvyxsgudcgswdbor(),
                     this.byxvcaxntjjybvgfmva.bhjfvyxsgudcgswdbor(),
                     var26,
                     this.bggmdasiibigbsnnkxl.bhjfvyxsgudcgswdbor(),
                     var17,
                     this.btycgvmahrsjgaiuxty
                  ),
                  this.bctgxfherdzpgcgcmqg
               );
         } else if (this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Comet")) {
            bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
               var1,
               var2,
               this.bfhtkevkfacbtnowndi,
               this.buyiszciduimnugisjb,
               var9,
               var10,
               new bvnzeoacxveukyzsydh.benumylyzzmtucdkghr(
                  this.bbmfgoikkhebumtioil.bhjfvyxsgudcgswdbor(),
                  this.bvgfgtlbjtesuwxmmgi.bhjfvyxsgudcgswdbor(),
                  this.bggmdasiibigbsnnkxl.bhjfvyxsgudcgswdbor(),
                  var17
               ),
               this.bctgxfherdzpgcgcmqg
            );
         } else if (var12) {
            double var27 = var4 * 1.0E-9 * this.bgaaefddvsrdtcffjhn.bhjfvyxsgudcgswdbor() % (Math.PI * 2);
            bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
               var1,
               var2,
               this.bfhtkevkfacbtnowndi,
               this.buyiszciduimnugisjb,
               var9,
               var10,
               new bvnzeoacxveukyzsydh.bqvfnbleutdmpguxhqn(
                  this.bwcudizijsszgkvndmp.bhjfvyxsgudcgswdbor(),
                  this.bfhjfdrvtkrbwfiwykk.bhjfvyxsgudcgswdbor(),
                  this.bvgfgtlbjtesuwxmmgi.bhjfvyxsgudcgswdbor(),
                  this.bggmdasiibigbsnnkxl.bhjfvyxsgudcgswdbor(),
                  var17,
                  this.bwdwatufnkjqsudopyz.bhjfvyxsgudcgswdbor(),
                  var27,
                  this.bynjrzwurfzftpoukbg.bhjfvyxsgudcgswdbor()
               ),
               this.bctgxfherdzpgcgcmqg
            );
         } else if (this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Energy")) {
            double var28 = var4 * 1.0E-9 * this.bzlxfolbxoagvjbxctn.bhjfvyxsgudcgswdbor() % (Math.PI * 2);
            bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
               var1,
               var2,
               this.bfhtkevkfacbtnowndi,
               this.buyiszciduimnugisjb,
               var9,
               var10,
               new bvnzeoacxveukyzsydh.bfxqezogxjgsojjjzvw(
                  this.bkiityoxpfprttxwfty.bhjfvyxsgudcgswdbor(),
                  this.bhgssfwdwiewqfdsifj.bhjfvyxsgudcgswdbor(),
                  var28,
                  this.boesvxfhwqzhewkcyen.bhjfvyxsgudcgswdbor(),
                  this.bvgfgtlbjtesuwxmmgi.bhjfvyxsgudcgswdbor(),
                  this.bggmdasiibigbsnnkxl.bhjfvyxsgudcgswdbor(),
                  var17,
                  var13 ? var14 : this.bvrhgtyrthagmzyhdpo()
               ),
               this.bctgxfherdzpgcgcmqg
            );
         } else if (this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Glow")) {
            bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
               var1,
               var2,
               this.bfhtkevkfacbtnowndi,
               this.buyiszciduimnugisjb,
               var9,
               var10,
               new bvnzeoacxveukyzsydh.bvvjsfohvxmiundfxqx(
                  this.bbjudadsctyqmoacqkx.bhjfvyxsgudcgswdbor(),
                  this.bcdssqgtdmraeqxcmgk.bhjfvyxsgudcgswdbor(),
                  this.bggmdasiibigbsnnkxl.bhjfvyxsgudcgswdbor(),
                  var17
               ),
               this.bctgxfherdzpgcgcmqg
            );
         } else {
            bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
               var1,
               var2,
               this.bfhtkevkfacbtnowndi,
               this.buyiszciduimnugisjb,
               var9,
               var10,
               new bvnzeoacxveukyzsydh.bgwhwihbukxgcmfkmlw(this.bxvxcaaazuenwzazwir.bhjfvyxsgudcgswdbor() * 0.004, var17),
               this.bctgxfherdzpgcgcmqg
            );
         }
      }
   }

   private static int bkctflqpmnptkckehdv(int var0, int var1, float var2) {
      float var3 = var2 < 0.0F ? 0.0F : (var2 > 1.0F ? 1.0F : var2);
      int var4 = var0 >> 16 & 0xFF;
      int var5 = var0 >> 8 & 0xFF;
      int var6 = var0 & 0xFF;
      int var7 = (int)(var4 + ((var1 >> 16 & 0xFF) - var4) * var3);
      int var8 = (int)(var5 + ((var1 >> 8 & 0xFF) - var5) * var3);
      int var9 = (int)(var6 + ((var1 & 0xFF) - var6) * var3);
      return 0xFF000000 | var7 << 16 | var8 << 8 | var9;
   }

   private boolean btlbqduvnncjyapzawj() {
      return !this.bmjbtndmrmxhoevubii.bmwcsftxhkayxvxszyk();
   }

   private boolean bvtoxwedbcnnpdhbire() {
      return this.btlbqduvnncjyapzawj() && (!this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Energy") || !this.btipiiwrxvrbkqsujsm.bzasaihdbjxonxhsoky("Single"));
   }

   private boolean bexxhulxeynhrqocmcp() {
      return this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Ribbon");
   }

   private float bzsfneunhsmqmyrdust() {
      return (float)(
         this.bexxhulxeynhrqocmcp()
            ? this.bfnyhndvgiobhgmzghb.bhjfvyxsgudcgswdbor()
            : (
               this.brezmohdbjvozhzcgwg.bzasaihdbjxonxhsoky("Glow")
                  ? this.bnursmmcruurjrwiebu.bhjfvyxsgudcgswdbor()
                  : this.bubwnytrmnwbwgjisrl.bhjfvyxsgudcgswdbor()
            )
      );
   }

   private int bbyylxwukhxvzjmigix() {
      if (this.bizlwrsweclfxdmufrk.bzasaihdbjxonxhsoky("Frost")) {
         return -4790017;
      } else if (this.bizlwrsweclfxdmufrk.bzasaihdbjxonxhsoky("Rose")) {
         return -883252;
      } else if (this.bizlwrsweclfxdmufrk.bzasaihdbjxonxhsoky("Solar")) {
         return -13700;
      } else if (this.bizlwrsweclfxdmufrk.bzasaihdbjxonxhsoky("Nebula")) {
         return -3033601;
      } else {
         return this.bizlwrsweclfxdmufrk.bzasaihdbjxonxhsoky("Theme")
            ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
            : bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
               this.bpeaqfjayenxivisfuf.bpvqghyyqcbnbqxnzhb(),
               this.bpeaqfjayenxivisfuf.bdbvqfgrrnlykvtdejv(),
               this.bpeaqfjayenxivisfuf.bceshbgawqaxmizvrdy(),
               1.0F
            );
      }
   }

   private int bvrhgtyrthagmzyhdpo() {
      if (this.bizlwrsweclfxdmufrk.bzasaihdbjxonxhsoky("Frost")) {
         return -12284161;
      } else if (this.bizlwrsweclfxdmufrk.bzasaihdbjxonxhsoky("Rose")) {
         return -6329361;
      } else if (this.bizlwrsweclfxdmufrk.bzasaihdbjxonxhsoky("Solar")) {
         return -36009;
      } else if (this.bizlwrsweclfxdmufrk.bzasaihdbjxonxhsoky("Nebula")) {
         return -9147137;
      } else {
         return this.bizlwrsweclfxdmufrk.bzasaihdbjxonxhsoky("Theme")
            ? bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd()
            : bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
               this.bkunbehzqtbiwjiojmq.bpvqghyyqcbnbqxnzhb(),
               this.bkunbehzqtbiwjiojmq.bdbvqfgrrnlykvtdejv(),
               this.bkunbehzqtbiwjiojmq.bceshbgawqaxmizvrdy(),
               1.0F
            );
      }
   }

   private int byegzrfyyjlzkreadjv() {
      if (this.bipxlkvuxrwspudktuj()) {
         return 1;
      } else {
         return this.bszqeukwfmwnhsjcyin.bzasaihdbjxonxhsoky("Single") ? 1 : (this.bszqeukwfmwnhsjcyin.bzasaihdbjxonxhsoky("Ripple") ? 3 : 2);
      }
   }

   private boolean bipxlkvuxrwspudktuj() {
      return this.bszqeukwfmwnhsjcyin.bzasaihdbjxonxhsoky("Energy Fissures")
         || this.bszqeukwfmwnhsjcyin.bzasaihdbjxonxhsoky("Shockwave")
         || this.bszqeukwfmwnhsjcyin.bzasaihdbjxonxhsoky("Starburst");
   }

   private void bkctflqpmnptkckehdv(class_4587 var1, class_4597 var2, long var3, int var5) {
      if (!this.bmlgprznjydvtrlabsk.bmwcsftxhkayxvxszyk()) {
         this.btdhouwwhnkmmavgptb.clear();
      } else {
         this.blklinadntqrwjehngz(var3);
         if (!this.btdhouwwhnkmmavgptb.isEmpty()) {
            double var6 = Math.max(1.0, this.bxlilcwhuxwtodvagyy.bhjfvyxsgudcgswdbor() * 1.0E9);
            double var8 = this.bjkbcskiphgvpaohnzm.bhjfvyxsgudcgswdbor();
            float var10 = (float)this.bbemjduuddrbqynbzjg.bhjfvyxsgudcgswdbor() * 0.024F;
            float var11 = (float)this.bbfcgbuxvlzsftmfvpx.bhjfvyxsgudcgswdbor();
            float var12 = (float)this.bvjqmdwhxhgmtzyeyiy.bhjfvyxsgudcgswdbor();
            float var13 = (float)this.bgrmyidiwlpasopebcz.bhjfvyxsgudcgswdbor();
            int var14 = this.byegzrfyyjlzkreadjv();
            double var15 = this.briiurrcuodabvvxpoc.bhjfvyxsgudcgswdbor() * 1.0E9;
            int var17 = this.brynjcxmbvgykieteif.bmwcsftxhkayxvxszyk() && this.btlbqduvnncjyapzawj() ? this.bvrhgtyrthagmzyhdpo() : var5;
            class_243 var18 = this.bxlmatrogqhhngijwkl.field_1773.method_19418().method_71156();
            int var19 = 12000;
            Iterator var20 = this.btdhouwwhnkmmavgptb.descendingIterator();

            while (var20.hasNext()) {
               bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var21 = (bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)var20.next();
               double var22 = var8 * var21.impactScale;
               if (bgcwxjkavapwgrndxbe.brtrqdjaojhkiehriqq(var21.center, var22 + var11 + 0.25)) {
                  int var24 = var21.center.method_1025(var18) > 576.0 ? 32 : 48;
                  if (!this.bipxlkvuxrwspudktuj()) {
                     for (int var25 = 0; var25 < var14; var25++) {
                        double var26 = var3 - var21.bornNanos - var15 * var25;
                        if (!(var26 < 0.0) && !(var26 >= var6)) {
                           float var28 = (float)(var26 / var6);
                           float var29 = 1.0F - var28;
                           double var30 = var22 * (1.0 - var25 * 0.12);
                           double var32 = 0.12 + Math.max(0.0, var30 - 0.12) * bfbtcioyyxfaftizqqf.bxqaqxbggecehklvviz(var28);
                           int var34 = this.bmjbtndmrmxhoevubii.bmwcsftxhkayxvxszyk()
                              ? bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                                 var5, var21.colorSeed * 37.0 + var25 * 35.0, this.bxzhumvgkcjharnwkzt.bhjfvyxsgudcgswdbor(), 1.0F
                              )
                              : bkctflqpmnptkckehdv(var5, var17, var14 == 1 ? 0.0F : (float)var25 / (var14 - 1));
                           bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                              var1,
                              var2,
                              var21.center,
                              var32,
                              var10,
                              var11,
                              var13,
                              bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var34, var12 * var29 * var29),
                              var24
                           );
                        }
                     }
                  } else if (var21.surface != null) {
                     double var35 = (var3 - var21.bornNanos) / var6;
                     bzwvwvvyszofqthnihh.bkctflqpmnptkckehdv var27 = this.bszqeukwfmwnhsjcyin.bzasaihdbjxonxhsoky("Shockwave")
                        ? bzwvwvvyszofqthnihh.bkctflqpmnptkckehdv.SHOCKWAVE
                        : (
                           this.bszqeukwfmwnhsjcyin.bzasaihdbjxonxhsoky("Starburst")
                              ? bzwvwvvyszofqthnihh.bkctflqpmnptkckehdv.STARBURST
                              : bzwvwvvyszofqthnihh.bkctflqpmnptkckehdv.ENERGY_FISSURES
                        );
                     int var36 = this.bmjbtndmrmxhoevubii.bmwcsftxhkayxvxszyk()
                        ? bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var5, var21.colorSeed * 37.0, this.bxzhumvgkcjharnwkzt.bhjfvyxsgudcgswdbor(), 1.0F)
                        : var5;
                     bzwvwvvyszofqthnihh.bkctflqpmnptkckehdv(
                        this.bcbnchudmrseiewised,
                        var27,
                        var35,
                        var22,
                        var10 * 0.55,
                        var13,
                        bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var36, var12),
                        var21.bornNanos ^ var21.colorSeed,
                        var24
                     );
                     var21.surface.bkctflqpmnptkckehdv(this.bcbnchudmrseiewised);
                     if (this.bcbnchudmrseiewised.size() <= var19) {
                        var19 -= this.bcbnchudmrseiewised.size();
                        bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                           var1, var2, var21.center, this.bcbnchudmrseiewised.xyz(), this.bcbnchudmrseiewised.colors(), this.bcbnchudmrseiewised.size()
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private void bgzuybapmtnvyoriaaq(int var1) {
      if (this.bdystrcefaxkggwrzzj.length < var1) {
         this.bdystrcefaxkggwrzzj = new long[var1];
      }

      if (this.bkfvombojdxbyleieyz.length < var1) {
         this.bkfvombojdxbyleieyz = new float[var1];
      }

      if (this.buyiszciduimnugisjb.length < var1) {
         this.buyiszciduimnugisjb = new int[var1];
      }
   }

   private static double bgwhwihbukxgcmfkmlw(class_742 var0) {
      return var0.method_6128() ? 144.0 : 16.0;
   }

   private static final class benumylyzzmtucdkghr {
      private final ArrayDeque<bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw> bgwwhnfwijkwwrlccnd = new ArrayDeque();
      private class_742 player;
      private class_243 brenkpaydhmhugsfbno;
      private int entityId = Integer.MIN_VALUE;
      private long binqecnjdjsinjecfcd;
      private long bdsqiqlgqtbjeakygan = Long.MIN_VALUE;
      private boolean bgpiyfmewjrivaigflj;
      private boolean bkmyfxzmkzxiyhpnzsj;
      private int bqmasxzyiqlrifrvcwd;
      private double btgkhhkyqzufhtstrth;
      private class_243 baxetykvvsqxxqbsgel;
      private long bssdeskrlctuczirquj = Long.MIN_VALUE;
      private long boqrjhqdvhtdhhvbgkb = Long.MIN_VALUE;
   }

   private record bfxqezogxjgsojjjzvw(class_243 position, long bornNanos, long worldTick, boolean breakBefore, double arcDistance) {
   }

   private record bkctflqpmnptkckehdv(class_243 center, long bornNanos, float impactScale, int colorSeed, bkorconfpjkjvhhvzwi surface) {
   }
}
