package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bdkvztpzvprgqmrojlt;
import com.bulletclient.client.util.bdzzsdelnrxpmwxmmmu;
import com.bulletclient.client.util.bhwfqjppgafybrdswnz;
import com.bulletclient.client.util.biqfthtworrceqtofua;
import com.bulletclient.client.util.bkbpqntxdpwqeeamyio;
import com.bulletclient.client.util.blhnfaxcigroisqupvr;
import com.bulletclient.client.util.blsagclgmzaezhezdfp;
import com.bulletclient.client.util.bnrfgepuetatihovpgs;

public final class bupjcdexpmkvgzzrtxp extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bupjcdexpmkvgzzrtxp bgjrykfgmycvpheiofc;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw brpgeyopyleggfmrvhu = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
         "Hand Pose", bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw.SIDEWAYS.label(), bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw.beirrrybmafmxxtcruw(), "grip_preset"
      )
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvapvqtsqphpztqkful = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Slow Attack", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzavnitjwtwhxwqnyzy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Swing Speed", 0.45, 0.25, 1.0, false, 0.05),
      this.bvapvqtsqphpztqkful::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzeuslrncpvioyfhnbf = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Customize Pose", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkxtfzqnhlifpoezudu = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Grip Pitch", 0.0, -180.0, 180.0, true), this.bzeuslrncpvioyfhnbf::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfoegznaquhfaoxcwew = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Grip Yaw", 0.0, -180.0, 180.0, true), this.bzeuslrncpvioyfhnbf::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsuiubmcqbbygsencov = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Grip Roll", 0.0, -180.0, 180.0, true), this.bzeuslrncpvioyfhnbf::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdvqybkgfhkivyowbgs = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Grip Horizontal", 0.0, -0.35, 0.35, false, 0.01),
      this.bzeuslrncpvioyfhnbf::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bicscgjsgzrvhisacmd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Grip Vertical", 0.0, -0.35, 0.35, false, 0.01),
      this.bzeuslrncpvioyfhnbf::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkfdlqwafxghrjbwnqz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Grip Depth", 0.0, -0.35, 0.35, false, 0.01),
      this.bzeuslrncpvioyfhnbf::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjelphjarxuupjlhrae = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Grip Scale", 1.0, 0.6, 1.45, false, 0.01), this.bzeuslrncpvioyfhnbf::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bkhaxsdbnbbctiojkmx = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Item Overlay", "fill_effect", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdsxovjmyqaojtmesuq = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Fire", "flames", true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bmikuqphkhtlugnkrtz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Fill Mode", "Fluid Plasma", bkbpqntxdpwqeeamyio.bjmgdewlwmelijbjdhk()),
      this.bkhaxsdbnbbctiojkmx::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgymbzicopjysmjcqym = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Match Item Overlay Color", false),
      () -> this.bdsxovjmyqaojtmesuq.bmwcsftxhkayxvxszyk() && this.bkhaxsdbnbbctiojkmx.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx boufybbgmkxnargkeit = this.bkctflqpmnptkckehdv(
      bvvjsfohvxmiundfxqx("Fire Color", 15805718), () -> this.bdsxovjmyqaojtmesuq.bmwcsftxhkayxvxszyk() && !this.bjqslagtifwyjotvuez()
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bgrgmzzioqddyecoimu = this.bkctflqpmnptkckehdv(
      bvvjsfohvxmiundfxqx("Edge Color", 10839032), this.bdsxovjmyqaojtmesuq::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhawgwjjnrpwwwibazx = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fire Palette Revision", 1.0, 0.0, 1.0, true), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bajiyrblssahoylznhd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fire Height", "chams_height", 24.0, 5.0, 38.0, true, 1.0),
      this.bdsxovjmyqaojtmesuq::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brstqtitmbprjpawzbg = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Rise Speed", "chams_rise", 0.7, 0.0, 2.0, false, 0.05),
      this.bdsxovjmyqaojtmesuq::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brqigxrhlsqnmhcffkm = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Wobble", "chams_wobble", 1.6, 0.0, 2.0, false, 0.05),
      this.bdsxovjmyqaojtmesuq::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvpisdddqrczvktwubx = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fade Rate", "chams_fade", 24.0, 10.0, 85.0, true, 1.0),
      this.bdsxovjmyqaojtmesuq::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhvmfwirohuiowlmqfl = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Bloom Intensity", "chams_bloom", 0.5, 0.0, 1.0, false, 0.05),
      this.bdsxovjmyqaojtmesuq::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blutoygrkamwfbpjwmu = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Bloom Size", "chams_bloom_size", 0.05, 0.0, 0.15, false, 0.01),
      this.bdsxovjmyqaojtmesuq::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfucyvclewweyivyuny = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Edge Width", "chams_width", 1.5, 0.0, 4.0, false, 0.25),
      this.bdsxovjmyqaojtmesuq::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bphnnehylklpvydptfs = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Texture Tint", "chams_tint", 30.0, 0.0, 60.0, true, 1.0),
      () -> this.bdsxovjmyqaojtmesuq.bmwcsftxhkayxvxszyk() && !this.bkhaxsdbnbbctiojkmx.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzmqxgtiunaqsrapubl = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Custom Color", true)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bxteqqrhsijmhxuaipm = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Color", 0.3137255F, 0.0F, 1.0F)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwshblcquglfrrclaad = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Gradient", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgdkoossfujzqwzkvwd = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwgmxcvyxgkrhikxoob = this.add(bkctflqpmnptkckehdv("Fill", 0.35, 0.0, 1.0, 0.05));
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btzovgcgrjmbyxkqyze = this.add(bkctflqpmnptkckehdv("Width", 3.0, 1.0, 6.0, 0.5));
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxvnnwepexbftrzxjlj = this.add(bkctflqpmnptkckehdv("Glow", 24.0, 0.0, 24.0, 1.0));
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfixzhmfrbkmbxqovzc = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Effect Speed", 0.12, 0.0, 0.5, false, 0.01)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bnxmftbjxrdnpsbfrrt = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Target", "Hands and Items", "Items", "Hands", "Hands and Items")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bplcijyshcveeqiciyv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Fill Theme", true)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bjpxwsngizflvwclzhc = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Fill Tint", 1.0F, 0.23921569F, 0.23921569F)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bqpqcdnadjessjjbanq = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Base Color", 0.34117648F, 0.40392157F, 1.0F)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx biodbyturfyrpuvelcd = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Highlight Color", 1.0F, 0.9019608F, 0.9019608F)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpikqtmihkwsfvtcfuy = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fill Opacity", 100.0, 0.0, 100.0, false, 1.0)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw byvmoezfilsigfloslw = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Flat Mirror", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bskypmlgdhrjdaksegn = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Mirror Blur", 0.0, 0.0, 10.0, true, 1.0)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bndtsiodautmvnstimp = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Mirror Ambient", 35.0, 0.0, 100.0, false, 1.0)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvfsreegnfpufajyocn = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Glow Effect", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvnmppwsgbzupiosmfa = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Outline Enabled", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brnrknjtwnqutfflkjh = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Glow Strength", 4.0, 1.0, 5.0, true, 1.0)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdmjhhfbiuabwqkgyck = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Glow Item Color", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmpyajjgqkwpznlpuqw = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Glow Theme", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bafvsqnpecsjazxnsll = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Glow Gradient", false)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bhdamrcclimaiwsovhj = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Glow Tint", 0.5647059F, 0.41960785F, 1.0F)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bfjaohsrdccnekidwpq = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Glow Top", 1.0F, 0.3137255F, 0.78431374F)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bzghkfoawigthwpgxvl = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Glow Bottom", 0.3137255F, 0.627451F, 1.0F)
   );

   public bupjcdexpmkvgzzrtxp() {
      super(
         "HandShaders",
         "Fire, animated materials and first-person poses for hands and items",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bgjrykfgmycvpheiofc = this;
      this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Hand Effect Revision", "hand_effect_revision", 3.0, 0.0, 3.0, true, 1.0), () -> false
      );
      this.bzmqxgtiunaqsrapubl.benumylyzzmtucdkghr(() -> false);
      this.bxteqqrhsijmhxuaipm.benumylyzzmtucdkghr(() -> false);
      this.bwshblcquglfrrclaad.benumylyzzmtucdkghr(() -> false);
      this.bgdkoossfujzqwzkvwd.benumylyzzmtucdkghr(() -> false);
      this.bwgmxcvyxgkrhikxoob.benumylyzzmtucdkghr(() -> false);
      this.btzovgcgrjmbyxkqyze.benumylyzzmtucdkghr(this::butxelaniwrroewiopa);
      this.bxvnnwepexbftrzxjlj.benumylyzzmtucdkghr(() -> false);
      this.bfixzhmfrbkmbxqovzc.benumylyzzmtucdkghr(this::bisrcdyydtfecrrakza);
      this.bnxmftbjxrdnpsbfrrt.benumylyzzmtucdkghr(() -> this.bisrcdyydtfecrrakza() || this.btgfreeculmphtltgme());
      this.bplcijyshcveeqiciyv.benumylyzzmtucdkghr(this::bisrcdyydtfecrrakza);
      this.bjpxwsngizflvwclzhc.benumylyzzmtucdkghr(() -> this.bisrcdyydtfecrrakza() && !this.bplcijyshcveeqiciyv.bmwcsftxhkayxvxszyk());
      this.bqpqcdnadjessjjbanq.benumylyzzmtucdkghr(() -> this.bisrcdyydtfecrrakza() && !this.bplcijyshcveeqiciyv.bmwcsftxhkayxvxszyk());
      this.biodbyturfyrpuvelcd.benumylyzzmtucdkghr(() -> this.bisrcdyydtfecrrakza() && !this.bplcijyshcveeqiciyv.bmwcsftxhkayxvxszyk());
      this.bpikqtmihkwsfvtcfuy.benumylyzzmtucdkghr(this::bisrcdyydtfecrrakza);
      this.byvmoezfilsigfloslw.benumylyzzmtucdkghr(() -> false);
      this.bskypmlgdhrjdaksegn.benumylyzzmtucdkghr(() -> false);
      this.bndtsiodautmvnstimp.benumylyzzmtucdkghr(() -> false);
      this.bvfsreegnfpufajyocn.benumylyzzmtucdkghr(this::bvyyjrlokecexgbztyk);
      this.bvnmppwsgbzupiosmfa.benumylyzzmtucdkghr(this::bvyyjrlokecexgbztyk);
      this.brnrknjtwnqutfflkjh.benumylyzzmtucdkghr(this::bgiybkufnkpdgcoywsi);
      this.bdmjhhfbiuabwqkgyck.benumylyzzmtucdkghr(this::bhqkhtqdaaanzxaicbm);
      this.bmpyajjgqkwpznlpuqw.benumylyzzmtucdkghr(() -> this.bhqkhtqdaaanzxaicbm() && !this.bdmjhhfbiuabwqkgyck.bmwcsftxhkayxvxszyk());
      this.bafvsqnpecsjazxnsll
         .benumylyzzmtucdkghr(
            () -> this.bhqkhtqdaaanzxaicbm() && !this.bdmjhhfbiuabwqkgyck.bmwcsftxhkayxvxszyk() && !this.bmpyajjgqkwpznlpuqw.bmwcsftxhkayxvxszyk()
         );
      this.bhdamrcclimaiwsovhj
         .benumylyzzmtucdkghr(
            () -> this.bhqkhtqdaaanzxaicbm()
               && !this.bdmjhhfbiuabwqkgyck.bmwcsftxhkayxvxszyk()
               && !this.bmpyajjgqkwpznlpuqw.bmwcsftxhkayxvxszyk()
               && !this.bafvsqnpecsjazxnsll.bmwcsftxhkayxvxszyk()
         );
      this.bfjaohsrdccnekidwpq
         .benumylyzzmtucdkghr(
            () -> this.bhqkhtqdaaanzxaicbm()
               && !this.bdmjhhfbiuabwqkgyck.bmwcsftxhkayxvxszyk()
               && !this.bmpyajjgqkwpznlpuqw.bmwcsftxhkayxvxszyk()
               && this.bafvsqnpecsjazxnsll.bmwcsftxhkayxvxszyk()
         );
      this.bzghkfoawigthwpgxvl
         .benumylyzzmtucdkghr(
            () -> this.bhqkhtqdaaanzxaicbm()
               && !this.bdmjhhfbiuabwqkgyck.bmwcsftxhkayxvxszyk()
               && !this.bmpyajjgqkwpznlpuqw.bmwcsftxhkayxvxszyk()
               && this.bafvsqnpecsjazxnsll.bmwcsftxhkayxvxszyk()
         );
   }

   private static com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      String var0, double var1, double var3, double var5, double var7
   ) {
      return new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var0, var1, var3, var5, false, var7) {
         @Override
         public String id() {
            return "system_" + super.id();
         }
      };
   }

   public static bupjcdexpmkvgzzrtxp borqdtoevdruvscsqcc() {
      return bgjrykfgmycvpheiofc;
   }

   public bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw bivxhckfviugjioackl() {
      return bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw.bwsrjvjsfweibunzlcu(this.brpgeyopyleggfmrvhu.bftnhtyrririhlmzfns());
   }

   public double bvyqlazrwgwlaklooaz() {
      return this.bvapvqtsqphpztqkful.bmwcsftxhkayxvxszyk() ? this.bzavnitjwtwhxwqnyzy.bhjfvyxsgudcgswdbor() : 1.0;
   }

   public boolean bqqnmzrozxrwzgjqsmi() {
      return this.bzeuslrncpvioyfhnbf.bmwcsftxhkayxvxszyk();
   }

   public bhwfqjppgafybrdswnz.benumylyzzmtucdkghr grip() {
      bhwfqjppgafybrdswnz.bfxqezogxjgsojjjzvw var1 = this.bivxhckfviugjioackl();
      return !this.bzeuslrncpvioyfhnbf.bmwcsftxhkayxvxszyk()
         ? bhwfqjppgafybrdswnz.benumylyzzmtucdkghr.unmodified(var1)
         : new bhwfqjppgafybrdswnz.benumylyzzmtucdkghr(
            var1,
            new bhwfqjppgafybrdswnz.bkctflqpmnptkckehdv(
               (float)this.bdvqybkgfhkivyowbgs.bhjfvyxsgudcgswdbor(),
               (float)this.bicscgjsgzrvhisacmd.bhjfvyxsgudcgswdbor(),
               (float)this.bkfdlqwafxghrjbwnqz.bhjfvyxsgudcgswdbor(),
               (float)this.bkxtfzqnhlifpoezudu.bhjfvyxsgudcgswdbor(),
               (float)this.bfoegznaquhfaoxcwew.bhjfvyxsgudcgswdbor(),
               (float)this.bsuiubmcqbbygsencov.bhjfvyxsgudcgswdbor(),
               (float)this.bjelphjarxuupjlhrae.bhjfvyxsgudcgswdbor()
            )
         );
   }

   public boolean btgfreeculmphtltgme() {
      return this.bdsxovjmyqaojtmesuq.bmwcsftxhkayxvxszyk();
   }

   private boolean bjqslagtifwyjotvuez() {
      return this.bisrcdyydtfecrrakza() && this.bgymbzicopjysmjcqym.bmwcsftxhkayxvxszyk();
   }

   private bdzzsdelnrxpmwxmmmu.bkctflqpmnptkckehdv bttayomqqdisfawluxa(int var1) {
      int var2 = this.bjqslagtifwyjotvuez() ? var1 : benumylyzzmtucdkghr(this.boufybbgmkxnargkeit);
      return new bdzzsdelnrxpmwxmmmu.bkctflqpmnptkckehdv(
         var2,
         benumylyzzmtucdkghr(this.bgrgmzzioqddyecoimu),
         (float)(this.bajiyrblssahoylznhd.bhjfvyxsgudcgswdbor() / 100.0),
         (float)this.brstqtitmbprjpawzbg.bhjfvyxsgudcgswdbor(),
         (float)this.brqigxrhlsqnmhcffkm.bhjfvyxsgudcgswdbor(),
         (float)(this.bvpisdddqrczvktwubx.bhjfvyxsgudcgswdbor() / 100.0),
         (float)this.bhvmfwirohuiowlmqfl.bhjfvyxsgudcgswdbor(),
         (float)this.bfucyvclewweyivyuny.bhjfvyxsgudcgswdbor(),
         (float)this.blutoygrkamwfbpjwmu.bhjfvyxsgudcgswdbor(),
         this.bisrcdyydtfecrrakza() ? 0.0F : (float)(this.bphnnehylklpvydptfs.bhjfvyxsgudcgswdbor() / 100.0)
      );
   }

   public boolean bjxisbcfjrojpkedwag() {
      return !this.bnxmftbjxrdnpsbfrrt.bzasaihdbjxonxhsoky("Items");
   }

   public boolean busjeufeepkgdzadmze() {
      return !this.bnxmftbjxrdnpsbfrrt.bzasaihdbjxonxhsoky("Hands");
   }

   public boolean bisrcdyydtfecrrakza() {
      return this.bkhaxsdbnbbctiojkmx.bmwcsftxhkayxvxszyk();
   }

   private boolean bvyyjrlokecexgbztyk() {
      return this.bkhaxsdbnbbctiojkmx.bmwcsftxhkayxvxszyk() && !this.btgfreeculmphtltgme();
   }

   public boolean bgiybkufnkpdgcoywsi() {
      return this.bvyyjrlokecexgbztyk() && this.bvfsreegnfpufajyocn.bmwcsftxhkayxvxszyk();
   }

   public boolean butxelaniwrroewiopa() {
      return this.bvyyjrlokecexgbztyk() && this.bvnmppwsgbzupiosmfa.bmwcsftxhkayxvxszyk();
   }

   public boolean bicuvnzjrdhnzvjcguk() {
      return this.bdmjhhfbiuabwqkgyck.bmwcsftxhkayxvxszyk();
   }

   private boolean bhqkhtqdaaanzxaicbm() {
      return this.bgiybkufnkpdgcoywsi() || this.butxelaniwrroewiopa();
   }

   private static int benumylyzzmtucdkghr(com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var0) {
      return blsagclgmzaezhezdfp.brtrqdjaojhkiehriqq(var0.bpvqghyyqcbnbqxnzhb(), var0.bdbvqfgrrnlykvtdejv(), var0.bceshbgawqaxmizvrdy());
   }

   private static com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bvvjsfohvxmiundfxqx(String var0, int var1) {
      return new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx(
         var0, (var1 >>> 16 & 0xFF) / 255.0F, (var1 >>> 8 & 0xFF) / 255.0F, (var1 & 0xFF) / 255.0F
      );
   }

   public int bbpalnfdmkuslydtpyw() {
      return this.bmpyajjgqkwpznlpuqw.bmwcsftxhkayxvxszyk() ? bxlrbwggitbjmynjyzm.accent() : benumylyzzmtucdkghr(this.bhdamrcclimaiwsovhj);
   }

   public bnrfgepuetatihovpgs.bkctflqpmnptkckehdv btvfpyvooslsmushfkw() {
      boolean var1 = !this.bdmjhhfbiuabwqkgyck.bmwcsftxhkayxvxszyk()
         && !this.bmpyajjgqkwpznlpuqw.bmwcsftxhkayxvxszyk()
         && this.bafvsqnpecsjazxnsll.bmwcsftxhkayxvxszyk();
      int var2 = var1 ? benumylyzzmtucdkghr(this.bfjaohsrdccnekidwpq) : this.bbpalnfdmkuslydtpyw();
      int var3 = var1 ? benumylyzzmtucdkghr(this.bzghkfoawigthwpgxvl) : var2;
      return new bnrfgepuetatihovpgs.bkctflqpmnptkckehdv(
         this.bhqkhtqdaaanzxaicbm(),
         this.bgiybkufnkpdgcoywsi(),
         (int)this.brnrknjtwnqutfflkjh.bhjfvyxsgudcgswdbor(),
         this.bdmjhhfbiuabwqkgyck.bmwcsftxhkayxvxszyk(),
         var1,
         var2,
         var3,
         this.butxelaniwrroewiopa(),
         (float)this.btzovgcgrjmbyxkqyze.bhjfvyxsgudcgswdbor()
      );
   }

   public biqfthtworrceqtofua.bkctflqpmnptkckehdv bsiexmagmqtrzfnlnvs() {
      blsagclgmzaezhezdfp.bkctflqpmnptkckehdv var1 = this.bmlbdrsvdvdmhdjicob();
      return new biqfthtworrceqtofua.bkctflqpmnptkckehdv(
         var1, this.bmvadpvbgghgpgzdghc().highlight(), this.btvfpyvooslsmushfkw(), this.btgfreeculmphtltgme() ? this.bttayomqqdisfawluxa(var1.primary()) : null
      );
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      blhnfaxcigroisqupvr.bekojfbgwtaepmklxhk();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      blhnfaxcigroisqupvr.bekojfbgwtaepmklxhk();
   }

   public blsagclgmzaezhezdfp.bkctflqpmnptkckehdv bmlbdrsvdvdmhdjicob() {
      int var1 = this.bzmqxgtiunaqsrapubl.bmwcsftxhkayxvxszyk()
         ? blsagclgmzaezhezdfp.brtrqdjaojhkiehriqq(
            this.bxteqqrhsijmhxuaipm.bpvqghyyqcbnbqxnzhb(), this.bxteqqrhsijmhxuaipm.bdbvqfgrrnlykvtdejv(), this.bxteqqrhsijmhxuaipm.bceshbgawqaxmizvrdy()
         )
         : bxlrbwggitbjmynjyzm.accent();
      int var2 = this.bzmqxgtiunaqsrapubl.bmwcsftxhkayxvxszyk() ? var1 : bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc;
      blsagclgmzaezhezdfp.benumylyzzmtucdkghr var3 = bkbpqntxdpwqeeamyio.btdhkioymrihypufata(this.bmikuqphkhtlugnkrtz.bftnhtyrririhlmzfns());
      if (var3.biribzdxclpjzxxhsog()) {
         bdkvztpzvprgqmrojlt var4 = this.bmvadpvbgghgpgzdghc();
         var1 = var4.energy();
         var2 = var3.blmrbbadeesivaszqmh() ? var4.base() : var1;
      }

      float var5 = var3.biribzdxclpjzxxhsog()
         ? (this.bisrcdyydtfecrrakza() ? (float)this.bpikqtmihkwsfvtcfuy.bhjfvyxsgudcgswdbor() / 100.0F : 0.0F)
         : (float)this.bwgmxcvyxgkrhikxoob.bhjfvyxsgudcgswdbor();
      return new blsagclgmzaezhezdfp.bkctflqpmnptkckehdv(
         var3,
         var1,
         var2,
         var5,
         (float)this.bxvnnwepexbftrzxjlj.bhjfvyxsgudcgswdbor(),
         (float)this.btzovgcgrjmbyxkqyze.bhjfvyxsgudcgswdbor(),
         (float)this.bxvnnwepexbftrzxjlj.bhjfvyxsgudcgswdbor(),
         var3.biribzdxclpjzxxhsog() ? (float)this.bfixzhmfrbkmbxqovzc.bhjfvyxsgudcgswdbor() : 1.0F,
         this.bwshblcquglfrrclaad.bmwcsftxhkayxvxszyk() && !this.bzmqxgtiunaqsrapubl.bmwcsftxhkayxvxszyk() && !var3.biribzdxclpjzxxhsog()
      );
   }

   public bdkvztpzvprgqmrojlt bmvadpvbgghgpgzdghc() {
      return this.bplcijyshcveeqiciyv.bmwcsftxhkayxvxszyk()
         ? bdkvztpzvprgqmrojlt.theme(bxlrbwggitbjmynjyzm.accent())
         : new bdkvztpzvprgqmrojlt(
            benumylyzzmtucdkghr(this.bqpqcdnadjessjjbanq), benumylyzzmtucdkghr(this.bjpxwsngizflvwclzhc), benumylyzzmtucdkghr(this.biodbyturfyrpuvelcd)
         );
   }
}
