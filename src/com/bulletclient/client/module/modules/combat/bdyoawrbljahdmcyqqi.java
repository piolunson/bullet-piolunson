package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.EntityAccessor;
import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bcelhfldkdfsqcoxrsm;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.biqutwtcazklehpuavf;
import com.bulletclient.client.util.bjderaggywsykvvhajg;
import com.bulletclient.client.util.bkhrarxwflnakigjrqi;
import com.bulletclient.client.util.bsnlfwozbpxcxqkwyuu;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.bxgooclidzwohpzvqfu;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_156;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2684;
import net.minecraft.class_332;
import net.minecraft.class_3966;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_9779;

public class bdyoawrbljahdmcyqqi extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bdyoawrbljahdmcyqqi buihhxpflmmlmfupdyk;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgddtomwrcttmcjrsmo;
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bmlpbbgkuotchdxfofx;
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bxkalhecykcvgbzmbyk;
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bjhqfwzgxyrxvmmtuwb;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmsmrigduwqrtkllplr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwyafmkqrjomtitjrwa;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhqlegnsmdmcsitwauk;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bduprucwfvpcjeshyfe;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkbhhoenfinjdyfxazy;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bulnmtemuaoxgotytea;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bhxmlxuulisaowrfxac;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzfjpwjdktpbkrnrshf;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btnlnmeuhwfnkmrnyxd;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhvmrbkmujwamwtyjsj;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bcfhnazvjqsxryfqrvj;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bqsbrgpqilxfbilicss;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bgfegcytqjbduqoajbf;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhpkbfokwfzwjrsvnnw;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bgggydadoqpgupoxktp;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bqtymotypmyxfomfuzr;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxtfxtnohsallpzifud;
   private final bxgooclidzwohpzvqfu bclsajtmizavmvxqzvr = new bxgooclidzwohpzvqfu(this);
   private final bcelhfldkdfsqcoxrsm btydqshacuepnpgytsw = new bcelhfldkdfsqcoxrsm(this, this.bclsajtmizavmvxqzvr);
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjfxxyqcinnatumorkp;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwnpvewuaszrfbbsrez;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpszxbimbomibxsrndr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgpwdcxpvqonweezjpc;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blzygdyaiwprjygnfuz;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcmpyahchwwcvtpesog;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bwhbddocqeqzxhcsbal;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwwswgdsihsraidifkz;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnhnzwzvxpbkdluttmr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsfixfdysipspgxlaye;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzjhmpdrombonyfvtob;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsayrydysfjdwsgopvj;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbikkbntqomfusybifg;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bpcvvsejkphmhqtohzz;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfavccthrmufurgxrfk;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bunktqpiyotxtwkcrbj;
   private final Map<Integer, ArrayList<bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr>> bybsppsnfolbdvewetu = new HashMap();
   private static final int bvjrjcqklrhztupvnrf = 20;
   private static final double bwlcwqrckdstvszoama = 50.0;
   private double btmcgploydhfchbxyav = 50.0;
   private static final double bpqnmozdjfrrtfublqg = 40.0;
   private static final double bweoybuiwvofcjbfcyd = 120.0;
   private static final double bwmlakgtkqfmidtawwj = 0.98;
   private static final double brovkffujguuqoxdwor = 20.0;
   private static final double bvnqyxdbnuclbpnergh = 3.0;
   private final Map<Integer, class_243> bnefrfcpjhlhtcszefs = new HashMap();
   private final Map<Integer, class_238> bfmwopwbmlfbwoxmdjm = new HashMap();
   private final Map<Integer, UUID> bnljkuttoqweauhtnxb = new HashMap();
   private final Map<Integer, ArrayList<class_238>> bhzlqvsaxrukziwdjdt = new HashMap();
   private final Map<Integer, Double> bgewqufhmxjycxbuiak = new HashMap();
   private final Map<Integer, Double> bgaxihfwwjzeobzfasm = new HashMap();
   private static final double bxqnluydkgmwnqakbml = 0.12;
   private static final double belstakbssirpwnwqmi = 0.25;
   private final Map<Integer, bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv> bicnimzoocbdhjixzcy = new HashMap();
   private int bfyjzsnjxvpmiwyfich;
   private float beirrrybmafmxxtcruw = 1.0F;
   private int bswseyelofgqvgihuxj;
   private class_1937 bbkiwnstgiamnoblhbe;
   private double bmhcdmnyrsojsrtmatw = 0.0;
   private static final double bfvocbusdehjxkgkbwj = 0.85;
   private static final double bbhfrprvqiqlkbkfkru = 6.0;
   private static final int bisjehmvssfsqiytwdc = 4;
   private static final double bticinoboxanyzcngyr = 3.0;
   private static final double bmhjhibygxraoufyqjg = 1.8;
   private static final double bobwtvbuymocyjixubv = 0.15;
   private static final double bnicqjzmpvtnyffulru = 4.0;
   private static final double bdzjiaoxcljatcrnaei = 1.0;
   private static final double bluwfuyzwvodhlyqzre = 3.0;
   private static final double bjudnacogpdbrocromj = 0.18;
   private static final double bkdevjjohmrikwnuanb = 0.1;
   private final ArrayList<bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw> bxprslhishzqwsnoqqc = new ArrayList();
   private static final int beibzbwgmekyvtnvbma = 8;
   private static final int bwfozcxteqjqmwncisc = 2;
   private final bdyoawrbljahdmcyqqi.bvvjsfohvxmiundfxqx[] bgomkbcfbcsknxbdera = new bdyoawrbljahdmcyqqi.bvvjsfohvxmiundfxqx[5];
   private static final double bqybozcuszyocnyyfbz = 0.99;
   private static final double bnkrafhupaudaanzeyg = 30.0;
   private static final double bjsuaqwzevzqfyxvrsf = 0.2;
   private static final long bsaqcvdgjtslhfsssva = 500L;

   private static class_238 bkctflqpmnptkckehdv(class_243 var0, float var1, float var2) {
      double var3 = var1 / 2.0;
      return new class_238(
         var0.field_1352 - var3, var0.field_1351, var0.field_1350 - var3, var0.field_1352 + var3, var0.field_1351 + var2, var0.field_1350 + var3
      );
   }

   private bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr bkctflqpmnptkckehdv(ArrayList<bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr> var1, double var2, long var4) {
      double var6 = var4 - var2 * this.btmcgploydhfchbxyav;

      for (int var8 = var1.size() - 1; var8 > 0; var8--) {
         if (((bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(var8)).time() <= var6) {
            return (bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(var8);
         }
      }

      return (bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(0);
   }

   private void bhchzcpptyvoksmewkr(double var1) {
      if (!(var1 < 40.0) && !(var1 > 120.0)) {
         this.btmcgploydhfchbxyav = this.btmcgploydhfchbxyav * 0.98 + var1 * 0.020000000000000018;
      }
   }

   private double bkctflqpmnptkckehdv(bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var1, long var2) {
      return (var2 - var1.time()) / this.btmcgploydhfchbxyav;
   }

   private double bkctflqpmnptkckehdv(ArrayList<bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr> var1, long var2) {
      return var1.isEmpty() ? 0.0 : this.bkctflqpmnptkckehdv((bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(0), var2);
   }

   public static void bgqurtxjxahwllrsdlj(float var0) {
      bdyoawrbljahdmcyqqi var1 = buihhxpflmmlmfupdyk;
      if (var1 != null) {
         var1.beirrrybmafmxxtcruw = var0;
      }
   }

   public bdyoawrbljahdmcyqqi() {
      super(
         "BackTrack",
         "Delays a selected target's movement updates; attacks still require fresh native contact",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );

      for (int var1 = 0; var1 < this.bgomkbcfbcsknxbdera.length; var1++) {
         this.bgomkbcfbcsknxbdera[var1] = new bdyoawrbljahdmcyqqi.bvvjsfohvxmiundfxqx();
      }

      this.bxlrbwggitbjmynjyzm(-1);
      buihhxpflmmlmfupdyk = this;
      this.bgddtomwrcttmcjrsmo = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Exclude From Arraylist", false));
      this.bmlpbbgkuotchdxfofx = this.add(new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Range", 0.0, 4.5, 0.0, 10.0, false, 0.1));
      this.bxkalhecykcvgbzmbyk = this.add(new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Latency", 200.0, 200.0, 0.0, 2500.0, true));
      this.bjhqfwzgxyrxvmmtuwb = this.add(new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Track Delay", 0.0, 0.0, 0.0, 2500.0, true));
      this.bmsmrigduwqrtkllplr = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Chance", 100.0, 0.0, 100.0, true));
      this.bwyafmkqrjomtitjrwa = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Pause On Hurt Time", false));
      this.bhqlegnsmdmcsitwauk = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Hurt Time", 3.0, 0.0, 10.0, true));
      this.bhqlegnsmdmcsitwauk.benumylyzzmtucdkghr(this.bwyafmkqrjomtitjrwa::bmwcsftxhkayxvxszyk);
      this.bduprucwfvpcjeshyfe = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Last Attack Time", 1500.0, 0.0, 5000.0, true));
      this.bkbhhoenfinjdyfxazy = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Target Delay", 0.0, 0.0, 2500.0, true));
      this.bulnmtemuaoxgotytea = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Target Mode", "Hit", "Hit", "Crosshair"));
      this.bduprucwfvpcjeshyfe.benumylyzzmtucdkghr(() -> this.bulnmtemuaoxgotytea.bzasaihdbjxonxhsoky("Hit"));
      this.bcmpyahchwwcvtpesog = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Render Position", "render", true));
      this.bwhbddocqeqzxhcsbal = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Render Style", "Steve", "Steve", "Box", "Both"));
      this.bwwswgdsihsraidifkz = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Ghost Opacity", 0.42, 0.1, 0.9, false, 0.01));
      this.bnhnzwzvxpbkdluttmr = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Theme Glow", true));
      this.bwhbddocqeqzxhcsbal.benumylyzzmtucdkghr(this.bcmpyahchwwcvtpesog::bmwcsftxhkayxvxszyk);
      this.bwwswgdsihsraidifkz
         .benumylyzzmtucdkghr(
            () -> this.bcmpyahchwwcvtpesog.bmwcsftxhkayxvxszyk()
               && (this.bwhbddocqeqzxhcsbal.bzasaihdbjxonxhsoky("Steve") || this.bwhbddocqeqzxhcsbal.bzasaihdbjxonxhsoky("Both"))
         );
      this.bnhnzwzvxpbkdluttmr
         .benumylyzzmtucdkghr(
            () -> this.bcmpyahchwwcvtpesog.bmwcsftxhkayxvxszyk()
               && (this.bwhbddocqeqzxhcsbal.bzasaihdbjxonxhsoky("Steve") || this.bwhbddocqeqzxhcsbal.bzasaihdbjxonxhsoky("Both"))
         );
      this.bpcvvsejkphmhqtohzz = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Outline Color", "color", 0.5F, 1.0F, 0.35F));
      this.bzfjpwjdktpbkrnrshf = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Outline Rainbow", false));
      this.bhxmlxuulisaowrfxac = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Fill Color", 0.5F, 1.0F, 0.35F));
      this.btnlnmeuhwfnkmrnyxd = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Fill Rainbow", false));
      this.bzjhmpdrombonyfvtob = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Filled", true));
      this.bhvmrbkmujwamwtyjsj = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Render Indicator", true));
      this.bcfhnazvjqsxryfqrvj = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Indicator Outline Color", 0.18F, 0.18F, 0.25F));
      this.bqsbrgpqilxfbilicss = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Indicator Background Color", 0.07F, 0.08F, 0.13F));
      this.bgfegcytqjbduqoajbf = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Indicator Accent Color", 0.21F, 0.51F, 1.0F));
      this.bpcvvsejkphmhqtohzz.benumylyzzmtucdkghr(this.bcmpyahchwwcvtpesog::bmwcsftxhkayxvxszyk);
      this.bzfjpwjdktpbkrnrshf.benumylyzzmtucdkghr(this.bcmpyahchwwcvtpesog::bmwcsftxhkayxvxszyk);
      this.bzjhmpdrombonyfvtob.benumylyzzmtucdkghr(this.bcmpyahchwwcvtpesog::bmwcsftxhkayxvxszyk);
      this.bhxmlxuulisaowrfxac.benumylyzzmtucdkghr(() -> this.bcmpyahchwwcvtpesog.bmwcsftxhkayxvxszyk() && this.bzjhmpdrombonyfvtob.bmwcsftxhkayxvxszyk());
      this.btnlnmeuhwfnkmrnyxd.benumylyzzmtucdkghr(() -> this.bcmpyahchwwcvtpesog.bmwcsftxhkayxvxszyk() && this.bzjhmpdrombonyfvtob.bmwcsftxhkayxvxszyk());
      this.bcfhnazvjqsxryfqrvj.benumylyzzmtucdkghr(this.bhvmrbkmujwamwtyjsj::bmwcsftxhkayxvxszyk);
      this.bqsbrgpqilxfbilicss.benumylyzzmtucdkghr(this.bhvmrbkmujwamwtyjsj::bmwcsftxhkayxvxszyk);
      this.bgfegcytqjbduqoajbf.benumylyzzmtucdkghr(this.bhvmrbkmujwamwtyjsj::bmwcsftxhkayxvxszyk);
      this.bhpkbfokwfzwjrsvnnw = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false));
      this.bgggydadoqpgupoxktp = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mechanism", "Packets", "Packets", "History"));
      this.bgggydadoqpgupoxktp.benumylyzzmtucdkghr(() -> true);
      this.bqtymotypmyxfomfuzr = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Contact", "Historical", "Historical", "Current"));
      this.bqtymotypmyxfomfuzr.benumylyzzmtucdkghr(() -> this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("Packets"));
      this.bxtfxtnohsallpzifud = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Contact Window", 300.0, 50.0, 500.0, true));
      this.bxtfxtnohsallpzifud
         .benumylyzzmtucdkghr(() -> this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("Packets") && this.bqtymotypmyxfomfuzr.bzasaihdbjxonxhsoky("Historical"));
      this.bjfxxyqcinnatumorkp = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Delay", 3.0, 0.0, 8.0, true));
      this.bwnpvewuaszrfbbsrez = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ping Sync", true));
      this.bpszxbimbomibxsrndr = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hit Timing", true));
      this.bgpwdcxpvqonweezjpc = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Adaptive", true));
      this.blzygdyaiwprjygnfuz = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Notify", false));
      this.bsfixfdysipspgxlaye = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Force Render", false));
      this.bsayrydysfjdwsgopvj = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Candidates", false));
      this.bbikkbntqomfusybifg = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Mobs", false));
      this.bfavccthrmufurgxrfk = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Line Width", 1.5, 0.5, 5.0, false));
      this.bunktqpiyotxtwkcrbj = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fill Opacity", 0.15, 0.0, 1.0, false));
      this.bjfxxyqcinnatumorkp.benumylyzzmtucdkghr(() -> this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("History"));
      this.bwnpvewuaszrfbbsrez.benumylyzzmtucdkghr(() -> this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("History"));
      this.bpszxbimbomibxsrndr.benumylyzzmtucdkghr(() -> this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("History"));
      this.bgpwdcxpvqonweezjpc.benumylyzzmtucdkghr(() -> this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("History"));
      this.bsfixfdysipspgxlaye
         .benumylyzzmtucdkghr(() -> this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("History") && this.bcmpyahchwwcvtpesog.bmwcsftxhkayxvxszyk());
      this.bsayrydysfjdwsgopvj
         .benumylyzzmtucdkghr(() -> this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("History") && this.bcmpyahchwwcvtpesog.bmwcsftxhkayxvxszyk());
      this.blzygdyaiwprjygnfuz.benumylyzzmtucdkghr(() -> this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("History"));
      this.bbikkbntqomfusybifg.benumylyzzmtucdkghr(() -> true);
      this.bfavccthrmufurgxrfk.benumylyzzmtucdkghr(() -> this.bcmpyahchwwcvtpesog.bmwcsftxhkayxvxszyk());
      this.bunktqpiyotxtwkcrbj.benumylyzzmtucdkghr(() -> this.bcmpyahchwwcvtpesog.bmwcsftxhkayxvxszyk() && this.bzjhmpdrombonyfvtob.bmwcsftxhkayxvxszyk());

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var2 : List.of(
         this.bmlpbbgkuotchdxfofx,
         this.bxkalhecykcvgbzmbyk,
         this.bjhqfwzgxyrxvmmtuwb,
         this.bmsmrigduwqrtkllplr,
         this.bwyafmkqrjomtitjrwa,
         this.bhqlegnsmdmcsitwauk,
         this.bduprucwfvpcjeshyfe,
         this.bkbhhoenfinjdyfxazy,
         this.bulnmtemuaoxgotytea,
         this.bhvmrbkmujwamwtyjsj
      )) {
         var2.bfxqezogxjgsojjjzvw(() -> this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("Packets"));
      }

      this.bcfhnazvjqsxryfqrvj.bfxqezogxjgsojjjzvw(() -> this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("Packets"));
      this.bqsbrgpqilxfbilicss.bfxqezogxjgsojjjzvw(() -> this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("Packets"));
      this.bgfegcytqjbduqoajbf.bfxqezogxjgsojjjzvw(() -> this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("Packets"));
   }

   public static bdyoawrbljahdmcyqqi blvadojgfekqcyalidg() {
      return buihhxpflmmlmfupdyk;
   }

   @Override
   public boolean bvdixwcecgjwapagaoh() {
      return super.bvdixwcecgjwapagaoh() || this.bgddtomwrcttmcjrsmo.bmwcsftxhkayxvxszyk();
   }

   public boolean bvjrgiquxecitvorsbi() {
      return this.blnkycjhotsdbmeggss()
         && this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("Packets")
         && !com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.birifopkrwahjqtmbqy();
   }

   public boolean bbvkvgojxikfsqxwoww() {
      return this.bvjrgiquxecitvorsbi() && this.bqtymotypmyxfomfuzr.bzasaihdbjxonxhsoky("Historical");
   }

   public int bvfvigrumitusftyuuf() {
      return this.bxtfxtnohsallpzifud.bgchnprwtirmjdwzuhn();
   }

   public boolean buildzptucejjuytrjl(class_1297 var1) {
      return this.bqyxddazzmwxujpdztu(var1) && !var1.method_31481() && !var1.method_7325() && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1);
   }

   public bxgooclidzwohpzvqfu.bkctflqpmnptkckehdv bfbavmqrlueudkakzve() {
      return new bxgooclidzwohpzvqfu.bkctflqpmnptkckehdv(
         this.bulnmtemuaoxgotytea.bftnhtyrririhlmzfns(),
         this.bmlpbbgkuotchdxfofx.bssqwvmfvyzmqkwuelc(),
         this.bmlpbbgkuotchdxfofx.bvxiifkhmtbttqinsio(),
         this.bxkalhecykcvgbzmbyk.bssqwvmfvyzmqkwuelc(),
         this.bxkalhecykcvgbzmbyk.bvxiifkhmtbttqinsio(),
         this.bjhqfwzgxyrxvmmtuwb.bssqwvmfvyzmqkwuelc(),
         this.bjhqfwzgxyrxvmmtuwb.bvxiifkhmtbttqinsio(),
         this.bmsmrigduwqrtkllplr.bhjfvyxsgudcgswdbor(),
         this.bwyafmkqrjomtitjrwa.bmwcsftxhkayxvxszyk(),
         this.bhqlegnsmdmcsitwauk.bgchnprwtirmjdwzuhn(),
         this.bduprucwfvpcjeshyfe.bgchnprwtirmjdwzuhn(),
         this.bkbhhoenfinjdyfxazy.bgchnprwtirmjdwzuhn()
      );
   }

   public static void bhckqojyhxidraerpml() {
      bdyoawrbljahdmcyqqi var0 = buihhxpflmmlmfupdyk;
      if (var0 != null) {
         var0.bclsajtmizavmvxqzvr.bhckqojyhxidraerpml();
         var0.btydqshacuepnpgytsw.bhckqojyhxidraerpml();
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_634 var0, class_2684 var1) {
      bdyoawrbljahdmcyqqi var2 = buihhxpflmmlmfupdyk;
      return var2 != null && var2.bclsajtmizavmvxqzvr.benumylyzzmtucdkghr(var0, var1);
   }

   public static boolean bimkrbccojjxpbowgbm() {
      return buihhxpflmmlmfupdyk != null && buihhxpflmmlmfupdyk.bclsajtmizavmvxqzvr.bzjupyapamtwdjoxqmt();
   }

   public static void byfbkffefszbolnfgdo(int var0) {
      if (buihhxpflmmlmfupdyk != null) {
         buihhxpflmmlmfupdyk.bclsajtmizavmvxqzvr.bwijabzmdztepdtymmn(var0);
      }
   }

   public static void bgpglwpfuqryfwhmwcz(int var0) {
      if (buihhxpflmmlmfupdyk != null) {
         buihhxpflmmlmfupdyk.bclsajtmizavmvxqzvr.bgrgdzfqbrrqtknjzgi(var0);
      }
   }

   public static class_1297 bsyspgwsgarvbfbdbqd() {
      bdyoawrbljahdmcyqqi var0 = buihhxpflmmlmfupdyk;
      return var0 != null && var0.bvjrgiquxecitvorsbi() && var0.bclsajtmizavmvxqzvr.bsuyzaoqwgswiuksfin() ? var0.bclsajtmizavmvxqzvr.target() : null;
   }

   public static class_243 bpywisneejwqpwojmfi(class_1297 var0) {
      return buihhxpflmmlmfupdyk == null ? null : buihhxpflmmlmfupdyk.bclsajtmizavmvxqzvr.bpywisneejwqpwojmfi(var0);
   }

   public static boolean bxhqsxemavlrbqskfnb() {
      return buihhxpflmmlmfupdyk != null && buihhxpflmmlmfupdyk.bclsajtmizavmvxqzvr.bjwailypctxfslnlmwe();
   }

   public static class_239 bfxqezogxjgsojjjzvw(Supplier<class_239> var0) {
      bdyoawrbljahdmcyqqi var1 = buihhxpflmmlmfupdyk;
      return var1 != null && var1.bvjrgiquxecitvorsbi() ? var1.btydqshacuepnpgytsw.bkctflqpmnptkckehdv(var0, (var0x, var1x) -> {
         class_1297 var2 = var0x instanceof class_3966 var3 ? var3.method_17782() : null;
         class_1297 var5 = var1x instanceof class_3966 var4 ? var4.method_17782() : null;
         return var2 == var5;
      }) : (class_239)var0.get();
   }

   public static <T> T bvvjsfohvxmiundfxqx(Supplier<T> var0) {
      return (T)(buihhxpflmmlmfupdyk == null ? var0.get() : buihhxpflmmlmfupdyk.bclsajtmizavmvxqzvr.bsxubcxqdnuuobulofm(var0));
   }

   public static bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_1657 var0, class_1297 var1) {
      bdyoawrbljahdmcyqqi var2 = buihhxpflmmlmfupdyk;
      return var2 == null ? bcelhfldkdfsqcoxrsm.brtaentmmgeiouquoqe() : var2.btydqshacuepnpgytsw.bfxqezogxjgsojjjzvw(var0, var1);
   }

   public static boolean bvvjsfohvxmiundfxqx(class_746 var0, class_1297 var1) {
      bdyoawrbljahdmcyqqi var2 = buihhxpflmmlmfupdyk;
      return var2 != null
         && var2.btydqshacuepnpgytsw
            .bkctflqpmnptkckehdv(var0, var1, (var1x, var2x) -> bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var0, var1x).method_76735(var0, var2x, 0.0));
   }

   public static boolean bkctflqpmnptkckehdv(class_1297 var0, class_243 var1, class_243 var2) {
      return buihhxpflmmlmfupdyk == null || buihhxpflmmlmfupdyk.bclsajtmizavmvxqzvr.bfxqezogxjgsojjjzvw(var0, var1, var2);
   }

   public boolean bwuuuffolmmifkcnsil() {
      return this.blzygdyaiwprjygnfuz.bmwcsftxhkayxvxszyk();
   }

   private void bkzoszwhxpiwblehzsa() {
      if (--this.bswseyelofgqvgihuxj <= 0) {
         this.bswseyelofgqvgihuxj = 20;
         class_1297 var1 = null;
         double var2 = Double.MAX_VALUE;

         for (class_1297 var5 : bfmplbqjielppdyllvd()) {
            double var6 = var5.method_5858(this.bxlmatrogqhhngijwkl.field_1724);
            if (var6 < var2) {
               var2 = var6;
               var1 = var5;
            }
         }

         String var8 = "nothing tracked in range";
         if (var1 != null) {
            class_243 var9 = this.bsxpjigvdpogcwoeawd(var1);
            Double var10 = (Double)this.bgewqufhmxjycxbuiak.get(var1.method_5628());
            var8 = String.format(
               Locale.ROOT,
               "nearest=%s moving=%b pick=%+.2ft corr=%.2f lag=%.2f blocks",
               var1.method_5477().getString(),
               this.bsyfbbcmziiejvzepzp(var1),
               var10 == null ? 0.0 : var10,
               var9.method_1033(),
               bkhrarxwflnakigjrqi.bqwldmlztkweodsmmvg(var1)
            );
         }

         this.bxlmatrogqhhngijwkl
            .field_1705
            .method_1743()
            .method_1812(
               class_2561.method_43470(
                  String.format(
                     Locale.ROOT,
                     "§7[BT] §ftracked=%d ping=%.2ft tick=%.0fms %s",
                     this.bybsppsnfolbdvewetu.size(),
                     this.bhdgpootnqpufsbkrny(),
                     this.btmcgploydhfchbxyav,
                     var8
                  )
               )
            );
      }
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      if (this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("Packets")) {
         class_1297 var8 = this.bclsajtmizavmvxqzvr.target();
         return var8 == null
            ? "Waiting for " + (this.bulnmtemuaoxgotytea.bzasaihdbjxonxhsoky("Hit") ? "a hit" : "a crosshair target")
            : String.format(
               Locale.ROOT,
               "%s | %d ms / %d ms | %d queued",
               var8.method_5477().getString(),
               this.bclsajtmizavmvxqzvr.bhpqzyswpydtdayuslt(),
               this.bclsajtmizavmvxqzvr.baytvqdxrtcfgbqamry(),
               this.bclsajtmizavmvxqzvr.bscjxglzhldnogbwkci()
            );
      } else if (this.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         class_1297 var1 = null;
         double var2 = Double.MAX_VALUE;

         for (class_1297 var5 : bfmplbqjielppdyllvd()) {
            double var6 = var5.method_5858(this.bxlmatrogqhhngijwkl.field_1724);
            if (var6 < var2) {
               var2 = var6;
               var1 = var5;
            }
         }

         if (var1 == null) {
            return String.format(
               Locale.ROOT, "ping %.2ft, window +-%.0ft, no players", this.bhdgpootnqpufsbkrny(), this.bjfxxyqcinnatumorkp.bhjfvyxsgudcgswdbor()
            );
         } else {
            class_243 var9 = this.bsxpjigvdpogcwoeawd(var1);
            Double var10 = (Double)this.bgewqufhmxjycxbuiak.get(var1.method_5628());
            return String.format(
               Locale.ROOT,
               "ping %.2ft, window +-%.0ft, pick %+.2ft, corr %.2fb, lag %.2fb%s",
               this.bhdgpootnqpufsbkrny(),
               this.bjfxxyqcinnatumorkp.bhjfvyxsgudcgswdbor(),
               var10 == null ? 0.0 : var10,
               var9.method_1033(),
               bkhrarxwflnakigjrqi.bqwldmlztkweodsmmvg(var1),
               this.bsyfbbcmziiejvzepzp(var1) ? "" : " (target still)"
            );
         }
      } else {
         return "off";
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bclsajtmizavmvxqzvr.bxlrbwggitbjmynjyzm(true);
      this.bspfiunjeqnhgfxjgaj();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bclsajtmizavmvxqzvr.bxlrbwggitbjmynjyzm(true);
      this.bspfiunjeqnhgfxjgaj();
   }

   private void bspfiunjeqnhgfxjgaj() {
      this.bybsppsnfolbdvewetu.clear();
      this.bnefrfcpjhlhtcszefs.clear();
      this.bhzlqvsaxrukziwdjdt.clear();
      this.bfmwopwbmlfbwoxmdjm.clear();
      this.bnljkuttoqweauhtnxb.clear();
      this.bgewqufhmxjycxbuiak.clear();
      this.bgaxihfwwjzeobzfasm.clear();
      this.bicnimzoocbdhjixzcy.clear();
      this.btmcgploydhfchbxyav = 50.0;
      this.bmhcdmnyrsojsrtmatw = 0.0;
      this.bxprslhishzqwsnoqqc.clear();

      for (bdyoawrbljahdmcyqqi.bvvjsfohvxmiundfxqx var4 : this.bgomkbcfbcsknxbdera) {
         var4.bupjcdexpmkvgzzrtxp();
      }
   }

   public static void balpwbirdtcjsyomfzp(int var0) {
      bdyoawrbljahdmcyqqi var1 = buihhxpflmmlmfupdyk;
      if (var1 != null) {
         var1.bepdoysokkaokjgcnpg(var0);
      }
   }

   private void bepdoysokkaokjgcnpg(int var1) {
      ArrayList var2 = (ArrayList)this.bybsppsnfolbdvewetu.get(var1);
      if (var2 != null) {
         var2.clear();
      }

      this.bnefrfcpjhlhtcszefs.remove(var1);
      this.bfmwopwbmlfbwoxmdjm.remove(var1);
      this.bhzlqvsaxrukziwdjdt.remove(var1);
      this.bgewqufhmxjycxbuiak.remove(var1);
      this.bgaxihfwwjzeobzfasm.remove(var1);
      this.bicnimzoocbdhjixzcy.remove(var1);
   }

   public static void bxxahpbipmllcftmlok(class_1297 var0) {
      bdyoawrbljahdmcyqqi var1 = buihhxpflmmlmfupdyk;
      if (var1 != null && var0 != null) {
         var1.bcudvbdttacvnqiwvuu(var0);
      }
   }

   private void bcudvbdttacvnqiwvuu(class_1297 var1) {
      if (this.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         if (this.bqyxddazzmwxujpdztu(var1)) {
            int var2 = var1.method_5628();
            UUID var3 = var1.method_5667();
            if (!var3.equals(this.bnljkuttoqweauhtnxb.put(var2, var3))) {
               this.bepdoysokkaokjgcnpg(var2);
            }

            long var4 = class_156.method_658();
            class_243 var6 = bkhrarxwflnakigjrqi.boaaprbgylwfknkioeb(var1);
            ArrayList var7 = (ArrayList)this.bybsppsnfolbdvewetu.computeIfAbsent(var2, var0 -> new ArrayList());
            if (!var7.isEmpty()) {
               this.bhchzcpptyvoksmewkr(var4 - ((bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var7.get(var7.size() - 1)).time());
            }

            if (this.bkctflqpmnptkckehdv(var7, var6, var4)) {
               this.bepdoysokkaokjgcnpg(var2);
            }

            var7.add(new bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr(var6, var4, var1.method_17681(), var1.method_17682()));

            while (var7.size() > 20) {
               var7.remove(0);
            }

            this.bicnimzoocbdhjixzcy.remove(var2);
         }
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bclsajtmizavmvxqzvr.bhckqojyhxidraerpml();
      this.bfyjzsnjxvpmiwyfich++;
      if (this.bxlmatrogqhhngijwkl.field_1687 == null) {
         this.bspfiunjeqnhgfxjgaj();
         this.bbkiwnstgiamnoblhbe = null;
      } else {
         if (this.bxlmatrogqhhngijwkl.field_1687 != this.bbkiwnstgiamnoblhbe) {
            this.bspfiunjeqnhgfxjgaj();
            this.bbkiwnstgiamnoblhbe = this.bxlmatrogqhhngijwkl.field_1687;
         }

         HashSet var1 = new HashSet();

         for (Integer var3 : this.bybsppsnfolbdvewetu.keySet()) {
            class_1297 var4 = this.bxlmatrogqhhngijwkl.field_1687.method_8469(var3);
            if (this.bqyxddazzmwxujpdztu(var4) && var4.method_5667().equals(this.bnljkuttoqweauhtnxb.get(var3))) {
               var1.add(var3);
            }
         }

         this.bybsppsnfolbdvewetu.keySet().removeIf(var1x -> !var1.contains(var1x));
         this.bnefrfcpjhlhtcszefs.keySet().removeIf(var1x -> !var1.contains(var1x));
         this.bhzlqvsaxrukziwdjdt.keySet().removeIf(var1x -> !var1.contains(var1x));
         this.bfmwopwbmlfbwoxmdjm.keySet().removeIf(var1x -> !var1.contains(var1x));
         this.bgewqufhmxjycxbuiak.keySet().removeIf(var1x -> !var1.contains(var1x));
         this.bgaxihfwwjzeobzfasm.keySet().removeIf(var1x -> !var1.contains(var1x));
         this.bicnimzoocbdhjixzcy.keySet().removeIf(var1x -> !var1.contains(var1x));
         this.bnljkuttoqweauhtnxb.keySet().removeIf(var1x -> !var1.contains(var1x));
         long var7 = class_156.method_658();
         this.biocwigdpuyzvqpfthw();
         this.bxdxajmsfkjpujdopoo(var7);

         for (Entry var5 : this.bybsppsnfolbdvewetu.entrySet()) {
            ArrayList var6 = (ArrayList)var5.getValue();

            while (!var6.isEmpty() && this.bkctflqpmnptkckehdv((bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var6.get(0), var7) > 20.0) {
               var6.remove(0);
            }

            if (var6.size() < 2) {
               this.bepdoysokkaokjgcnpg((Integer)var5.getKey());
            }
         }

         if (this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("History")
            && this.blzygdyaiwprjygnfuz.bmwcsftxhkayxvxszyk()
            && this.bxlmatrogqhhngijwkl.field_1724 != null) {
            this.bkzoszwhxpiwblehzsa();
         }
      }
   }

   private void biocwigdpuyzvqpfthw() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1724.field_3944 != null) {
         class_640 var1 = this.bxlmatrogqhhngijwkl.field_1724.field_3944.method_2871(this.bxlmatrogqhhngijwkl.field_1724.method_5667());
         int var2 = var1 == null ? 0 : var1.method_2959();
         if (var2 <= 0) {
            this.bmhcdmnyrsojsrtmatw = 0.0;
         } else {
            this.bmhcdmnyrsojsrtmatw = var2 < this.bmhcdmnyrsojsrtmatw ? var2 : this.bmhcdmnyrsojsrtmatw * 0.85 + var2 * 0.15000000000000002;
         }
      } else {
         this.bmhcdmnyrsojsrtmatw = 0.0;
      }
   }

   private double bhdgpootnqpufsbkrny() {
      return this.bmhcdmnyrsojsrtmatw <= 0.0 ? 0.0 : Math.min(6.0, this.bmhcdmnyrsojsrtmatw / this.btmcgploydhfchbxyav);
   }

   private class_243 bkctflqpmnptkckehdv(ArrayList<bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr> var1, class_243 var2, double var3, long var5) {
      if (!(var3 <= 0.0) && !var1.isEmpty()) {
         double var7 = var5 - var3 * this.btmcgploydhfchbxyav;
         if (var7 >= ((bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(var1.size() - 1)).time()) {
            return var2;
         } else if (var7 <= ((bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(0)).time()) {
            return ((bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(0)).pos();
         } else {
            for (int var9 = var1.size() - 1; var9 > 0; var9--) {
               bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var10 = (bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(var9);
               bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var11 = (bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(var9 - 1);
               if (var7 >= var11.time()) {
                  double var12 = var10.time() - var11.time();
                  double var14 = var12 <= 0.0 ? 1.0 : (var7 - var11.time()) / var12;
                  return var11.pos().method_1019(var10.pos().method_1020(var11.pos()).method_1021(var14));
               }
            }

            return ((bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(0)).pos();
         }
      } else {
         return var2;
      }
   }

   public static class_243 bvophianfmxfommakaa(class_1297 var0) {
      bdyoawrbljahdmcyqqi var1 = buihhxpflmmlmfupdyk;
      if (var1 != null && var1.blnkycjhotsdbmeggss() && !var1.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("Packets")) {
         class_243 var2 = var1.boqdqcsleionnxvtguc(var0);
         if (var2.equals(var0.method_73189())) {
            var1.bnefrfcpjhlhtcszefs.remove(var0.method_5628());
         } else {
            var1.bnefrfcpjhlhtcszefs.put(var0.method_5628(), var2);
         }

         return var2;
      } else {
         return var0.method_73189();
      }
   }

   public static class_238 bxqegnymqbwnrqvpjqo(class_1297 var0) {
      bdyoawrbljahdmcyqqi var1 = buihhxpflmmlmfupdyk;
      if (var1 != null && var1.blnkycjhotsdbmeggss() && !var1.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("Packets")) {
         class_238 var2 = (class_238)var1.bfmwopwbmlfbwoxmdjm.get(var0.method_5628());
         return var2 == null ? var0.method_5829() : var2;
      } else {
         return var0.method_5829();
      }
   }

   private double bkctflqpmnptkckehdv(ArrayList<bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr> var1) {
      int var2 = var1.size();
      double var3 = 0.0;
      int var5 = 0;

      for (int var6 = 1; var6 <= 3 && var2 - var6 - 1 >= 0; var6++) {
         bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var7 = (bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(var2 - var6);
         bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var8 = (bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(var2 - var6 - 1);
         double var9 = (var7.time() - var8.time()) / this.btmcgploydhfchbxyav;
         if (!(var9 <= 0.0)) {
            var3 += var7.pos().method_1022(var8.pos()) / var9;
            var5++;
         }
      }

      return var5 == 0 ? 0.0 : var3 / var5;
   }

   private boolean bkctflqpmnptkckehdv(ArrayList<bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr> var1, class_243 var2, long var3) {
      if (var1.isEmpty()) {
         return false;
      } else {
         bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var5 = (bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(var1.size() - 1);
         double var6 = (var3 - var5.time()) / this.btmcgploydhfchbxyav;
         if (var6 <= 0.0) {
            return false;
         } else if (var6 > 20.0) {
            return true;
         } else {
            double var8 = var2.method_1022(var5.pos()) / var6;
            return var8 > Math.max(1.0, 4.0 * this.bkctflqpmnptkckehdv(var1));
         }
      }
   }

   private class_243 benumylyzzmtucdkghr(ArrayList<bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr> var1) {
      int var2 = var1.size();
      class_243 var3 = class_243.field_1353;
      double var4 = 0.0;

      for (int var6 = 1; var6 <= 3 && var2 - var6 - 1 >= 0; var6++) {
         bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var7 = (bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(var2 - var6);
         bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var8 = (bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var1.get(var2 - var6 - 1);
         double var9 = (var7.time() - var8.time()) / this.btmcgploydhfchbxyav;
         if (!(var9 <= 0.0)) {
            double var11 = 4 - var6;
            var3 = var3.method_1019(var7.pos().method_1020(var8.pos()).method_1021(var11 / var9));
            var4 += var11;
         }
      }

      if (var4 == 0.0) {
         return class_243.field_1353;
      } else {
         class_243 var13 = var3.method_1021(1.0 / var4);
         return var13.method_1027() > 1.0 ? class_243.field_1353 : var13;
      }
   }

   private static double benumylyzzmtucdkghr(class_243 var0, class_238 var1) {
      double var2 = Math.max(var1.field_1323, Math.min(var0.field_1352, var1.field_1320));
      double var4 = Math.max(var1.field_1322, Math.min(var0.field_1351, var1.field_1325));
      double var6 = Math.max(var1.field_1321, Math.min(var0.field_1350, var1.field_1324));
      return var0.method_1022(new class_243(var2, var4, var6));
   }

   private class_243 bsxpjigvdpogcwoeawd(class_1297 var1) {
      int var2 = var1.method_5628();
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && var1 != this.bxlmatrogqhhngijwkl.field_1724 && var1.method_5805()) {
         class_243 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(this.beirrrybmafmxxtcruw);
         class_243 var4 = var3.method_1019(
            this.bxlmatrogqhhngijwkl.field_1724.method_5828(this.beirrrybmafmxxtcruw).method_1021(this.bxlmatrogqhhngijwkl.field_1724.method_55755())
         );
         class_243 var5 = var1.method_73189();
         bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv var6 = (bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv)this.bicnimzoocbdhjixzcy.get(var2);
         if (var6 != null && var6.bkctflqpmnptkckehdv(this.bfyjzsnjxvpmiwyfich, var3, var4, var5)) {
            if (var6.blbinuqvaytvolzbxpa == null) {
               this.bgewqufhmxjycxbuiak.remove(var2);
            } else {
               this.bgewqufhmxjycxbuiak.put(var2, var6.blbinuqvaytvolzbxpa);
            }

            return var6.bddizxthqzbygbmkjvf;
         } else {
            this.bhzlqvsaxrukziwdjdt.remove(var2);
            class_243 var7 = this.benumylyzzmtucdkghr(var1, var3, var4);
            this.bicnimzoocbdhjixzcy
               .put(
                  var2,
                  new bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv(this.bfyjzsnjxvpmiwyfich, var3, var4, var5, var7, (Double)this.bgewqufhmxjycxbuiak.get(var2))
               );
            return var7;
         }
      } else {
         this.bfmwopwbmlfbwoxmdjm.remove(var2);
         this.bgewqufhmxjycxbuiak.remove(var2);
         return class_243.field_1353;
      }
   }

   private class_243 bcychykbhkvhpabaqdh(int var1) {
      this.bfmwopwbmlfbwoxmdjm.remove(var1);
      this.bgewqufhmxjycxbuiak.remove(var1);
      this.bgaxihfwwjzeobzfasm.remove(var1);
      return class_243.field_1353;
   }

   private class_243 benumylyzzmtucdkghr(class_1297 var1, class_243 var2, class_243 var3) {
      int var4 = var1.method_5628();
      this.bgewqufhmxjycxbuiak.remove(var4);
      double var5 = this.bjfxxyqcinnatumorkp.bhjfvyxsgudcgswdbor();
      if (var5 <= 0.0) {
         return this.bcychykbhkvhpabaqdh(var4);
      } else {
         ArrayList var7 = (ArrayList)this.bybsppsnfolbdvewetu.get(var4);
         if (var7 != null && var7.size() >= 2) {
            if (!this.bsyfbbcmziiejvzepzp(var1)) {
               return this.bcychykbhkvhpabaqdh(var4);
            } else {
               long var8 = class_156.method_658();
               double var10 = this.bhdgpootnqpufsbkrny();
               double var12 = Math.min(var5, this.bkctflqpmnptkckehdv(var7, var8));
               double var14 = Math.min(var5, 3.0);
               if (this.bwnpvewuaszrfbbsrez.bmwcsftxhkayxvxszyk()) {
                  var12 = Math.min(var12, var10);
               }

               if (this.bgpwdcxpvqonweezjpc.bmwcsftxhkayxvxszyk()) {
                  var12 = Math.min(var12, this.bhobugchdsaaunxcako(1));
                  var14 = Math.min(var14, this.bhobugchdsaaunxcako(3));
               }

               class_243 var16 = bkhrarxwflnakigjrqi.boaaprbgylwfknkioeb(var1);
               class_238 var17 = var1.method_5829();
               double var18 = this.bkctflqpmnptkckehdv(var7);
               Double var20 = (Double)this.bgaxihfwwjzeobzfasm.get(var4);
               class_243 var21 = class_243.field_1353;
               double var22 = 0.0;
               boolean var24 = var17.method_992(var2, var3).isPresent();
               double var25 = benumylyzzmtucdkghr(var2, var17) - (var20 == null ? 0.12 : 0.0);
               class_243 var27 = var1.method_73189();
               bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var28 = (bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var7.get(var7.size() - 1);
               boolean var29 = this.bxlmatrogqhhngijwkl.field_1687.method_8587(var1, var17);
               class_243 var30 = var28.pos().method_1020(var27);
               double var31 = var18 > 0.0 ? var30.method_1033() / var18 : 0.0;
               ArrayList var33 = new ArrayList();
               ArrayList var34 = new ArrayList();
               ArrayList var35 = new ArrayList();

               for (int var36 = 1; var36 <= 4; var36++) {
                  double var37 = var36 / 4.0;
                  if (var12 > 0.0) {
                     double var39 = var12 * var37;
                     class_243 var41 = this.bkctflqpmnptkckehdv(var7, var16, var39, var8).method_1020(var16);
                     bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var42 = this.bkctflqpmnptkckehdv(var7, var39, var8);
                     var33.add(var41);
                     var34.add(bkctflqpmnptkckehdv(var27.method_1019(var41), var42.width(), var42.height()));
                     var35.add(-var39);
                  }

                  if (var14 > 0.0 && var31 > 0.0) {
                     double var52 = Math.min(var14, var31) * var37;
                     class_243 var54 = var30.method_1021(var52 / var31);
                     class_238 var56 = bkctflqpmnptkckehdv(var27.method_1019(var54), var28.width(), var28.height());
                     if (!var29 || this.bxlmatrogqhhngijwkl.field_1687.method_8587(var1, var56)) {
                        var33.add(var54);
                        var34.add(var56);
                        var35.add(var52);
                     }
                  }
               }

               this.bhzlqvsaxrukziwdjdt.put(var4, var34);
               class_238 var50 = var17;

               for (int var51 = 0; var51 < var33.size(); var51++) {
                  class_243 var38 = (class_243)var33.get(var51);
                  double var53 = (Double)var35.get(var51);
                  double var55 = Math.min(3.0, 1.8 * Math.abs(var53) * var18 + 0.15);
                  if (!(var38.method_1027() > var55 * var55)) {
                     class_238 var43 = (class_238)var34.get(var51);
                     boolean var44 = var43.method_992(var2, var3).isPresent();
                     double var45 = benumylyzzmtucdkghr(var2, var43);
                     boolean var47 = var20 != null && Math.abs(var20 - var53) <= 0.25;
                     double var48 = var45 - (var47 ? 0.12 : 0.0);
                     if (var44 == var24 ? !(var48 >= var25 - 1.0E-4) : var44) {
                        var21 = var38;
                        var22 = var53;
                        var24 = var44;
                        var25 = var48;
                        var50 = var43;
                     }
                  }
               }

               if (var21.method_1027() == 0.0) {
                  return this.bcychykbhkvhpabaqdh(var4);
               } else {
                  this.bfmwopwbmlfbwoxmdjm.put(var4, var50);
                  this.bgewqufhmxjycxbuiak.put(var4, var22);
                  this.bgaxihfwwjzeobzfasm.put(var4, var22);
                  return var21;
               }
            }
         } else {
            return this.bcychykbhkvhpabaqdh(var4);
         }
      }
   }

   private class_243 boqdqcsleionnxvtguc(class_1297 var1) {
      return var1.method_73189().method_1019(this.bsxpjigvdpogcwoeawd(var1));
   }

   public static boolean bkctflqpmnptkckehdv(class_1297 var0, double var1, double var3) {
      bdyoawrbljahdmcyqqi var5 = buihhxpflmmlmfupdyk;
      return var5 != null && var5.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("History") && var5.benumylyzzmtucdkghr(var0, var1, var3);
   }

   private boolean benumylyzzmtucdkghr(class_1297 var1, double var2, double var4) {
      if (this.blnkycjhotsdbmeggss() && this.bpszxbimbomibxsrndr.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         double var6 = var4 - var2;
         if (!(var6 < 0.0) && !(var6 >= 0.18)) {
            ArrayList var8 = (ArrayList)this.bybsppsnfolbdvewetu.get(var1.method_5628());
            if (var8 != null && var8.size() >= 2 && this.bsyfbbcmziiejvzepzp(var1)) {
               class_243 var9 = this.benumylyzzmtucdkghr(var8);
               if (var9.method_1027() == 0.0) {
                  return false;
               } else {
                  class_243 var10 = this.bxlmatrogqhhngijwkl.field_1724.method_33571().method_1019(this.bxlmatrogqhhngijwkl.field_1724.method_18798());
                  double var11 = benumylyzzmtucdkghr(var10, bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var1).method_997(var9));
                  return var4 - var11 > var6 + 0.1;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static int btktsyzjpevueiiqpxe(double var0) {
      if (var0 == 0.0) {
         return 0;
      } else {
         int var2 = Math.min(2, (int)Math.ceil(Math.abs(var0)));
         return var0 < 0.0 ? var2 : 2 + var2;
      }
   }

   public static void bxqaqxbggecehklvviz(class_1297 var0) {
      bdyoawrbljahdmcyqqi var1 = buihhxpflmmlmfupdyk;
      if (var1 != null && var0 != null) {
         var1.bclsajtmizavmvxqzvr.bagrdiehfoleyifnkvk(var0);
         if (var1.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("History")) {
            var1.bzymntlblsnqldtneim(var0);
         }
      }
   }

   private void bzymntlblsnqldtneim(class_1297 var1) {
      if (this.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         if (this.bgpwdcxpvqonweezjpc.bmwcsftxhkayxvxszyk()) {
            if (var1.method_5805()) {
               if (var1 instanceof class_1309 var2) {
                  if (var2.field_6235 > 0) {
                     return;
                  }

                  if (var2.method_6039()) {
                     return;
                  }
               }

               Double var5 = (Double)this.bgewqufhmxjycxbuiak.get(var1.method_5628());
               long var3 = class_156.method_658();
               this.bxprslhishzqwsnoqqc
                  .add(
                     new bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw(
                        var1.method_5628(), var1.method_5667(), var5 == null ? 0.0 : var5, var3, var3 + (long)this.bmhcdmnyrsojsrtmatw + 500L
                     )
                  );

               while (this.bxprslhishzqwsnoqqc.size() > 8) {
                  this.bxprslhishzqwsnoqqc.remove(0);
               }
            }
         }
      }
   }

   public static void bvdpwmeksstpuskuqac(int var0, int var1) {
      bdyoawrbljahdmcyqqi var2 = buihhxpflmmlmfupdyk;
      if (var2 != null) {
         var2.bhvdvppnlbjgaonttre(var0, var1);
      }
   }

   private void bhvdvppnlbjgaonttre(int var1, int var2) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && var2 == this.bxlmatrogqhhngijwkl.field_1724.method_5628()) {
         class_1297 var3 = this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1);
         if (var3 != null) {
            for (int var4 = 0; var4 < this.bxprslhishzqwsnoqqc.size(); var4++) {
               bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw var5 = (bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw)this.bxprslhishzqwsnoqqc.get(var4);
               if (var5.id() == var1 && var5.owner().equals(var3.method_5667())) {
                  this.bkctflqpmnptkckehdv(var5, class_156.method_658() <= var5.deadline());
                  this.bxprslhishzqwsnoqqc.remove(var4);
                  return;
               }
            }
         }
      }
   }

   private void bxdxajmsfkjpujdopoo(long var1) {
      biqutwtcazklehpuavf.bkctflqpmnptkckehdv(
         this.bxprslhishzqwsnoqqc, var1, bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw::deadline, var1x -> this.bkctflqpmnptkckehdv(var1x, false)
      );
   }

   private void bkctflqpmnptkckehdv(bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw var1, boolean var2) {
      for (bdyoawrbljahdmcyqqi.bvvjsfohvxmiundfxqx var6 : this.bgomkbcfbcsknxbdera) {
         var6.bqehmihljhdyruymwdz *= 0.99;
         var6.bilvveamvajxwtfwdbx *= 0.99;
      }

      bdyoawrbljahdmcyqqi.bvvjsfohvxmiundfxqx var7 = this.bgomkbcfbcsknxbdera[btktsyzjpevueiiqpxe(var1.lead())];
      var7.bqehmihljhdyruymwdz++;
      if (var2) {
         var7.bilvveamvajxwtfwdbx++;
      }
   }

   private double bhobugchdsaaunxcako(int var1) {
      bdyoawrbljahdmcyqqi.bvvjsfohvxmiundfxqx var2 = this.bgomkbcfbcsknxbdera[0];
      if (var2.bqehmihljhdyruymwdz < 30.0) {
         return Double.MAX_VALUE;
      } else {
         double var3 = var2.rate() - 0.2;

         for (int var5 = 1; var5 <= 2; var5++) {
            bdyoawrbljahdmcyqqi.bvvjsfohvxmiundfxqx var6 = this.bgomkbcfbcsknxbdera[var1 + var5 - 1];
            if (var6.bqehmihljhdyruymwdz < 30.0) {
               break;
            }

            if (var6.rate() < var3) {
               return var5 - 1.0;
            }
         }

         return Double.MAX_VALUE;
      }
   }

   private boolean bsyfbbcmziiejvzepzp(class_1297 var1) {
      ArrayList var2 = (ArrayList)this.bybsppsnfolbdvewetu.get(var1.method_5628());
      if (var2 != null && var2.size() >= 2) {
         bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var3 = (bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var2.get(var2.size() - 1);
         bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var4 = (bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr)var2.get(var2.size() - 2);
         if (this.bkctflqpmnptkckehdv(var3, class_156.method_658()) > 3.0) {
            return false;
         } else {
            double var5 = (var3.time() - var4.time()) / this.btmcgploydhfchbxyav;
            if (var5 <= 0.0) {
               return false;
            } else {
               double var7 = (var3.pos().field_1352 - var4.pos().field_1352) / var5;
               double var9 = (var3.pos().field_1350 - var4.pos().field_1350) / var5;
               return var7 * var7 + var9 * var9 > 4.0E-4;
            }
         }
      } else {
         return false;
      }
   }

   private boolean bqyxddazzmwxujpdztu(class_1297 var1) {
      if (var1 == null || var1 == this.bxlmatrogqhhngijwkl.field_1724 || !var1.method_5805()) {
         return false;
      } else {
         return var1 instanceof class_1657 ? true : this.bbikkbntqomfusybifg.bmwcsftxhkayxvxszyk() && var1 instanceof class_1309;
      }
   }

   public static List<class_1297> bfmplbqjielppdyllvd() {
      bdyoawrbljahdmcyqqi var0 = buihhxpflmmlmfupdyk;
      ArrayList var1 = new ArrayList();
      if (var0 != null && var0.blnkycjhotsdbmeggss() && var0.bxlmatrogqhhngijwkl.field_1687 != null) {
         for (Integer var3 : var0.bybsppsnfolbdvewetu.keySet()) {
            class_1297 var4 = var0.bxlmatrogqhhngijwkl.field_1687.method_8469(var3);
            if (var0.bqyxddazzmwxujpdztu(var4)) {
               var1.add(var4);
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   private class_243 bcifyccxyqvmcodcekh(class_1297 var1) {
      ArrayList var2 = (ArrayList)this.bybsppsnfolbdvewetu.get(var1.method_5628());
      if (var2 != null && var2.size() >= 2) {
         long var3 = class_156.method_658();
         double var5 = Math.min(this.bjfxxyqcinnatumorkp.bhjfvyxsgudcgswdbor(), this.bkctflqpmnptkckehdv(var2, var3));
         return var5 <= 0.0 ? null : this.bkctflqpmnptkckehdv(var2, var1.method_73189(), var5, var3);
      } else {
         return null;
      }
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bcmpyahchwwcvtpesog.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         if (!this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("History")
            || !this.bnefrfcpjhlhtcszefs.isEmpty()
            || this.bsayrydysfjdwsgopvj.bmwcsftxhkayxvxszyk()
            || this.bsfixfdysipspgxlaye.bmwcsftxhkayxvxszyk()) {
            class_4587 var2 = var1.matrices();
            class_4597 var3 = var1.consumers();
            float var4 = this.bpcvvsejkphmhqtohzz.bpvqghyyqcbnbqxnzhb();
            float var5 = this.bpcvvsejkphmhqtohzz.bdbvqfgrrnlykvtdejv();
            float var6 = this.bpcvvsejkphmhqtohzz.bceshbgawqaxmizvrdy();
            int var7 = this.bzfjpwjdktpbkrnrshf.bmwcsftxhkayxvxszyk()
               ? bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(0.15, 0.0, 1.0F)
               : bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var4, var5, var6, 1.0F);
            int var8 = this.btnlnmeuhwfnkmrnyxd.bmwcsftxhkayxvxszyk()
               ? bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(0.15, 0.0, (float)this.bunktqpiyotxtwkcrbj.bhjfvyxsgudcgswdbor())
               : bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
                  this.bhxmlxuulisaowrfxac.bpvqghyyqcbnbqxnzhb(),
                  this.bhxmlxuulisaowrfxac.bdbvqfgrrnlykvtdejv(),
                  this.bhxmlxuulisaowrfxac.bceshbgawqaxmizvrdy(),
                  (float)this.bunktqpiyotxtwkcrbj.bhjfvyxsgudcgswdbor()
               );
            float var9 = (float)this.bfavccthrmufurgxrfk.bhjfvyxsgudcgswdbor();
            if (this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("Packets")) {
               class_1297 var17 = this.bclsajtmizavmvxqzvr.target();
               if (var17 != null && this.bclsajtmizavmvxqzvr.bsuyzaoqwgswiuksfin()) {
                  class_243 var18 = bkhrarxwflnakigjrqi.boaaprbgylwfknkioeb(var17);
                  class_238 var19 = var17.method_5829().method_997(var18.method_1020(var17.method_73189()));
                  if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var19)) {
                     if (this.bwhbddocqeqzxhcsbal.bzasaihdbjxonxhsoky("Box") || this.bwhbddocqeqzxhcsbal.bzasaihdbjxonxhsoky("Both")) {
                        if (this.bzjhmpdrombonyfvtob.bmwcsftxhkayxvxszyk() && this.bunktqpiyotxtwkcrbj.bhjfvyxsgudcgswdbor() > 0.0) {
                           bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var2, var3, var19, var8);
                        }

                        bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2, var3, var19, var7, var9);
                     }

                     if (this.bwhbddocqeqzxhcsbal.bzasaihdbjxonxhsoky("Steve") || this.bwhbddocqeqzxhcsbal.bzasaihdbjxonxhsoky("Both")) {
                        int var21 = this.bnhnzwzvxpbkdluttmr.bmwcsftxhkayxvxszyk() ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : var7;
                        bjderaggywsykvvhajg.bkctflqpmnptkckehdv(var2, var3, var17, var18, var21, (float)this.bwwswgdsihsraidifkz.bhjfvyxsgudcgswdbor());
                     }
                  }
               }
            } else {
               int var10 = bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var4, var5, var6, 0.28F);

               for (class_1297 var12 : bfmplbqjielppdyllvd()) {
                  if (this.bsayrydysfjdwsgopvj.bmwcsftxhkayxvxszyk()) {
                     ArrayList var13 = (ArrayList)this.bhzlqvsaxrukziwdjdt.get(var12.method_5628());
                     if (var13 != null) {
                        for (class_238 var15 : var13) {
                           if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var15)) {
                              bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2, var3, var15, var10, var9 * 0.5F);
                           }
                        }
                     }
                  }

                  class_243 var20 = this.bsfixfdysipspgxlaye.bmwcsftxhkayxvxszyk()
                     ? this.bcifyccxyqvmcodcekh(var12)
                     : (class_243)this.bnefrfcpjhlhtcszefs.get(var12.method_5628());
                  if (var20 != null && !var20.equals(var12.method_73189())) {
                     class_238 var22 = this.bsfixfdysipspgxlaye.bmwcsftxhkayxvxszyk()
                        ? ((EntityAccessor)var12).bullet$getBoundingBox().method_997(var20.method_1020(var12.method_73189()))
                        : bxqegnymqbwnrqvpjqo(var12);
                     if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var22)) {
                        if (this.bwhbddocqeqzxhcsbal.bzasaihdbjxonxhsoky("Box") || this.bwhbddocqeqzxhcsbal.bzasaihdbjxonxhsoky("Both")) {
                           if (this.bzjhmpdrombonyfvtob.bmwcsftxhkayxvxszyk() && this.bunktqpiyotxtwkcrbj.bhjfvyxsgudcgswdbor() > 0.0) {
                              bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var2, var3, var22, var8);
                           }

                           bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2, var3, var22, var7, var9);
                        }

                        if (this.bwhbddocqeqzxhcsbal.bzasaihdbjxonxhsoky("Steve") || this.bwhbddocqeqzxhcsbal.bzasaihdbjxonxhsoky("Both")) {
                           class_243 var23 = new class_243(
                              (var22.field_1323 + var22.field_1320) * 0.5, var22.field_1322, (var22.field_1321 + var22.field_1324) * 0.5
                           );
                           int var16 = this.bnhnzwzvxpbkdluttmr.bmwcsftxhkayxvxszyk() ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : var7;
                           bjderaggywsykvvhajg.bkctflqpmnptkckehdv(var2, var3, var12, var23, var16, (float)this.bwwswgdsihsraidifkz.bhjfvyxsgudcgswdbor());
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      if (this.bhvmrbkmujwamwtyjsj.bmwcsftxhkayxvxszyk()
         && this.bgggydadoqpgupoxktp.bzasaihdbjxonxhsoky("Packets")
         && this.bclsajtmizavmvxqzvr.bsuyzaoqwgswiuksfin()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1772 != null) {
         class_1297 var3 = this.bclsajtmizavmvxqzvr.target();
         if (var3 != null) {
            String var4 = "BackTrack  " + this.bclsajtmizavmvxqzvr.bhpqzyswpydtdayuslt() + " / " + this.bclsajtmizavmvxqzvr.baytvqdxrtcfgbqamry() + " ms";
            int var5 = this.bxlmatrogqhhngijwkl.field_1772.method_1727(var4) + 12;
            int var6 = 9 + 12;
            int var7 = (this.bxlmatrogqhhngijwkl.method_22683().method_4486() - var5) / 2;
            int var8 = this.bxlmatrogqhhngijwkl.method_22683().method_4502() / 2 + 24;
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var7 - 1, var8 - 1, var5 + 2, var6 + 2, bkctflqpmnptkckehdv(this.bcfhnazvjqsxryfqrvj, 0.9F));
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var7, var8, var5, var6, bkctflqpmnptkckehdv(this.bqsbrgpqilxfbilicss, 0.9F));
            bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, this.bxlmatrogqhhngijwkl.field_1772, var4, var7 + 6, var8 + 4, -1775377);
            long var9 = this.bclsajtmizavmvxqzvr.baytvqdxrtcfgbqamry();
            int var11 = var9 <= 0L ? 0 : (int)Math.min(var5 - 8, (var5 - 8) * this.bclsajtmizavmvxqzvr.bhpqzyswpydtdayuslt() / var9);
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var7 + 4, var8 + var6 - 4, var11, 2, bkctflqpmnptkckehdv(this.bgfegcytqjbduqoajbf, 1.0F));
         }
      }
   }

   private static int bkctflqpmnptkckehdv(com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var0, float var1) {
      return bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var0.bpvqghyyqcbnbqxnzhb(), var0.bdbvqfgrrnlykvtdejv(), var0.bceshbgawqaxmizvrdy(), var1);
   }

   private record benumylyzzmtucdkghr(class_243 pos, long time, float width, float height) {
   }

   private record bfxqezogxjgsojjjzvw(int id, UUID owner, double lead, long sentAt, long deadline) {
   }

   private static final class bkctflqpmnptkckehdv {
      final int bcpvzprmpyhucmvhcys;
      final class_243 beaunzlkascjrsoghwl;
      final class_243 bxwbeinnouzmmqpryqu;
      final class_243 bfsrhvuryitbghjnnkw;
      final class_243 bddizxthqzbygbmkjvf;
      final Double blbinuqvaytvolzbxpa;

      bkctflqpmnptkckehdv(int var1, class_243 var2, class_243 var3, class_243 var4, class_243 var5, Double var6) {
         this.bcpvzprmpyhucmvhcys = var1;
         this.beaunzlkascjrsoghwl = var2;
         this.bxwbeinnouzmmqpryqu = var3;
         this.bfsrhvuryitbghjnnkw = var4;
         this.bddizxthqzbygbmkjvf = var5;
         this.blbinuqvaytvolzbxpa = var6;
      }

      boolean bkctflqpmnptkckehdv(int var1, class_243 var2, class_243 var3, class_243 var4) {
         return this.bcpvzprmpyhucmvhcys == var1
            && this.beaunzlkascjrsoghwl.equals(var2)
            && this.bxwbeinnouzmmqpryqu.equals(var3)
            && this.bfsrhvuryitbghjnnkw.equals(var4);
      }
   }

   private static final class bvvjsfohvxmiundfxqx {
      double bqehmihljhdyruymwdz;
      double bilvveamvajxwtfwdbx;

      double rate() {
         return this.bqehmihljhdyruymwdz <= 0.0 ? 0.0 : this.bilvveamvajxwtfwdbx / this.bqehmihljhdyruymwdz;
      }

      void bupjcdexpmkvgzzrtxp() {
         this.bqehmihljhdyruymwdz = 0.0;
         this.bilvveamvajxwtfwdbx = 0.0;
      }
   }
}
