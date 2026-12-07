package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvophianfmxfommakaa;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import com.bulletclient.client.util.bdufqhzjbgjxpbgukyb;
import com.bulletclient.client.util.bfyoefwtzwryvbrwncu;
import com.bulletclient.client.util.bqlttxhqjtwnftkyqsx;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_10799;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_266;
import net.minecraft.class_269;
import net.minecraft.class_274;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_742;
import net.minecraft.class_8646;
import net.minecraft.class_9013;
import net.minecraft.class_9015;
import net.minecraft.class_9025;
import net.minecraft.class_9779;
import net.minecraft.class_274.class_275;
import org.joml.Matrix3x2fStack;

public class bszckwcugsbsuzhekpq extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final int bwinpfbygimogfiqvts = 118;
   private static final int bdyflhxrbtrlmefjmen = 37;
   private static final int bgpxeewcbbxmcaomkhq = 18;
   private static final int bobkyxjtyqbuzbbyrac = 8;
   private static final int bbjubsoeswnctdfgzci = 7;
   private static final int brwypngizhcjvxcqmzn = 8;
   private static final int bcgyxuhmmfnxokicgjn = 3;
   private static final int betufvdzopevyvfxvcn = 9;
   private static final int begnbxfoivqhrhwrjlu = 16;
   private static final int bjapljcnktiafblmdav = 2;
   private static final int bzoopaajnksffnpbpsn = 5;
   private static final int booerrfifoqgsdxfmbs = 12;
   private static final int bbxkqtpeuebfstauvds = 10;
   private static final float bzdggazliwsjcqiizhl = 1.55F;
   private static final bdufqhzjbgjxpbgukyb bfzyikhjaruqxfdxpxa = bdufqhzjbgjxpbgukyb.of(16.5F, 20.0F, 2.0F);
   private static final bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr[] bzipdgeivrmprhjfvwx = bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.values();
   private static final int bjbvxffgyrzegxytkqh = -653390316;
   private static final int bjngjtjicztidwoqzjd = 1040187391;
   private static final int bojrqcahbkgkjzrmzzq = -1088742619;
   private static final int bfjrlzdfjvwwuqiqaix = -6607617;
   private static final int bzblmfkervtfuxabllm = -1545217;
   private static final int bsqhoyrqxjjapgpwkqa = -2697505;
   private static final int bbjdskzdiouiseakwfk = -43674;
   private static final int btdlwkjdqdikcdtoxgq = -45715;
   private static final int bnkjnamceottwmvmwvq = -13478;
   private static final int bihjihgzaqokovwkgea = 1494224920;
   private static final class_1304[] beagqyrcrqwtfmissnu = new class_1304[]{
      class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166, class_1304.field_6173, class_1304.field_6171
   };
   private static final int bxaqfavvpgjgvrioyvt = beagqyrcrqwtfmissnu.length * 16 + (beagqyrcrqwtfmissnu.length - 1) * 2;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bwquoljsaiyrmgsftst;
   private final bqlttxhqjtwnftkyqsx beenfsmkvruokdxqjzb = new bqlttxhqjtwnftkyqsx();
   private final com.bulletclient.client.ui.bhchzcpptyvoksmewkr brgkqkvzkkdwikarfuv;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdfpcesskqpuxbtlfka;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brgclevauhfmikmuxcx;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmzhruqweqzibpbggdu;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw boncoheaqjrepyissxv;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw byqmrapjgnuiigxvirr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzjfatmziseyjkcrcgu;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqakmvqbbqczxglkphy;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq beglczvjsimfdtvfgmv;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsijolqnktuogegoklc;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjspjqgjvelbqejnodo;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbaqsvkdofvdqdbubyp;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmefyqdggufjhlerhrm;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxllzivtnyzmzrumaem;
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp bbpdomqntfjlcpcytkb;
   private class_742 byymagbywfpvehgpftd;
   private UUID btmnsmvzqacyhshmtvq;
   private long bpwzdcruzbvwmflizif;
   private class_1937 baqcewcgnfiugmeumof;
   private class_742 bezbubcdvuxqiifptme;
   private final com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv bhgwuddlqjuesqjrzhd = new com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv();
   private float bniborildncrtomyrvn;
   private float bjiruyghcrakwthcpty = -1.0F;
   private float byoxpbupdhdvropssja;
   private float bjzhjyjloehpgkhtvki;
   private float bfopclqmewevmngpjtl;
   private static final Map<class_742, bszckwcugsbsuzhekpq.bsxubcxqdnuuobulofm> biwmyjsmnwifyvselnb = new WeakHashMap();
   private static final Pattern bnrzhflkiolhxismalc = Pattern.compile("[\\p{Z}\\s]*([0-9]{1,4}(?:[.,][0-9]{1,2})?)[\\p{Z}\\s]*[♥❤]\\uFE0F?[\\p{Z}\\s]*");
   private static final bdufqhzjbgjxpbgukyb.benumylyzzmtucdkghr bzsugyqkslsogoddtsi = new bdufqhzjbgjxpbgukyb.benumylyzzmtucdkghr();
   private static WeakReference<class_1937> bohlvxvdmbgexaacthf = new WeakReference(null);

   public bszckwcugsbsuzhekpq() {
      super(
         "TargetHUD",
         "Target card under the crosshair instead of a tag above the player",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.bwquoljsaiyrmgsftst = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Appearance", "Compact", "Compact", "Detailed"));
      this.bwquoljsaiyrmgsftst.bsyfbbcmziiejvzepzp(true);
      this.brgkqkvzkkdwikarfuv = new com.bulletclient.client.ui.bhchzcpptyvoksmewkr(
         118, 90, 7, (var1, var2) -> this.bkctflqpmnptkckehdv(var1, var2), () -> this.bwquoljsaiyrmgsftst.bzasaihdbjxonxhsoky("Compact")
      );
      this.bdfpcesskqpuxbtlfka = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Panel Opacity", 1.0, 0.2, 1.0, false, 0.05),
         () -> this.bwquoljsaiyrmgsftst.bzasaihdbjxonxhsoky("Compact")
      );
      this.bdfpcesskqpuxbtlfka.bsyfbbcmziiejvzepzp(true);
      this.add(
         this.beenfsmkvruokdxqjzb
            .bkctflqpmnptkckehdv("Skin Head", bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.HEAD, () -> this.bwquoljsaiyrmgsftst.bzasaihdbjxonxhsoky("Compact"))
      );
      this.bkctflqpmnptkckehdv(
         this.beenfsmkvruokdxqjzb
            .bkctflqpmnptkckehdv("Armor", bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.ARMOR, () -> this.bwquoljsaiyrmgsftst.bzasaihdbjxonxhsoky("Compact")),
         () -> this.bwquoljsaiyrmgsftst.bzasaihdbjxonxhsoky("Detailed")
      );
      this.bkctflqpmnptkckehdv(
         this.beenfsmkvruokdxqjzb
            .bkctflqpmnptkckehdv("Distance", bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.DISTANCE, () -> this.bwquoljsaiyrmgsftst.bzasaihdbjxonxhsoky("Compact")),
         () -> this.bwquoljsaiyrmgsftst.bzasaihdbjxonxhsoky("Detailed")
      );
      this.add(
         this.beenfsmkvruokdxqjzb
            .bkctflqpmnptkckehdv(
               "Health Text", bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.HEALTH_TEXT, () -> this.bwquoljsaiyrmgsftst.bzasaihdbjxonxhsoky("Compact")
            )
      );
      this.bkctflqpmnptkckehdv(this.beenfsmkvruokdxqjzb, () -> false);
      this.brgclevauhfmikmuxcx = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Follow Target", true));
      this.bmzhruqweqzibpbggdu = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Outline", true));
      this.boncoheaqjrepyissxv = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Scoreboard HP", true));
      this.byqmrapjgnuiigxvirr = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Animations", true));
      this.bzjfatmziseyjkcrcgu = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced Motion", false), this.byqmrapjgnuiigxvirr::bmwcsftxhkayxvxszyk
      );
      this.bqakmvqbbqczxglkphy = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Motion Time", 160.0, 80.0, 400.0, true),
         () -> this.byqmrapjgnuiigxvirr.bmwcsftxhkayxvxszyk()
      );
      this.beglczvjsimfdtvfgmv = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Slide Distance", 6.0, 0.0, 16.0, true),
         () -> this.byqmrapjgnuiigxvirr.bmwcsftxhkayxvxszyk()
      );
      this.bsijolqnktuogegoklc = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Hold Time", 5.0, 1.0, 30.0, false, 0.5));
      this.bjspjqgjvelbqejnodo = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", 1.0, 0.25, 3.0, false, 0.05),
         () -> this.bwquoljsaiyrmgsftst.bzasaihdbjxonxhsoky("Compact")
      );
      this.bbaqsvkdofvdqdbubyp = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset X", 0.0, -400.0, 400.0, false), () -> false
      );
      this.bmefyqdggufjhlerhrm = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset Y", 16.0, -300.0, 300.0, false), () -> false
      );
      this.bxllzivtnyzmzrumaem = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Width", 84.0, 60.0, 240.0, true),
         () -> this.bwquoljsaiyrmgsftst.bzasaihdbjxonxhsoky("Detailed")
      );
      this.bbpdomqntfjlcpcytkb = new com.bulletclient.client.ui.bzujzkwqutjsgvveokp(
         this.bbaqsvkdofvdqdbubyp, this.bmefyqdggufjhlerhrm, this.bjspjqgjvelbqejnodo
      );
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bfbixaoeyopsmsvahih();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bfbixaoeyopsmsvahih();
   }

   private void bfbixaoeyopsmsvahih() {
      this.byymagbywfpvehgpftd = null;
      this.btmnsmvzqacyhshmtvq = null;
      this.baqcewcgnfiugmeumof = null;
      this.bezbubcdvuxqiifptme = null;
      this.bpwzdcruzbvwmflizif = 0L;
      this.bniborildncrtomyrvn = 0.0F;
      this.bjiruyghcrakwthcpty = -1.0F;
      this.byoxpbupdhdvropssja = this.bjzhjyjloehpgkhtvki = this.bfopclqmewevmngpjtl = 0.0F;
      this.bhgwuddlqjuesqjrzhd.bmmkgxmjvlxlvmqsszn(0.0F);
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      class_327 var3 = bzymntlblsnqldtneim.biwzzcptwarlwsbpttu((float)this.bjspjqgjvelbqejnodo.bhjfvyxsgudcgswdbor());
      if (var3 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         if (this.baqcewcgnfiugmeumof != this.bxlmatrogqhhngijwkl.field_1687 || this.bezbubcdvuxqiifptme != this.bxlmatrogqhhngijwkl.field_1724) {
            this.bfbixaoeyopsmsvahih();
            this.baqcewcgnfiugmeumof = this.bxlmatrogqhhngijwkl.field_1687;
            this.bezbubcdvuxqiifptme = this.bxlmatrogqhhngijwkl.field_1724;
         }

         Object var4 = this.bvamwilhsgnnfimiyfa();
         if (var4 == null && this.bbpdomqntfjlcpcytkb.bemlzyvwkqlkwzispbo) {
            var4 = this.bxlmatrogqhhngijwkl.field_1724;
         }

         boolean var5 = this.byqmrapjgnuiigxvirr.bmwcsftxhkayxvxszyk();
         long var6 = com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bqbzgavkvbetmivgtsf();
         float var8 = com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bhchzcpptyvoksmewkr(this.bpwzdcruzbvwmflizif, var6);
         this.bpwzdcruzbvwmflizif = var6;
         if (var4 != null) {
            this.byymagbywfpvehgpftd = (class_742)var4;
         }

         if (var5) {
            this.bniborildncrtomyrvn = this.bhgwuddlqjuesqjrzhd
               .bkctflqpmnptkckehdv(
                  var4 != null, var6, com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bprnrggxkjavxdbroxw(this.bqakmvqbbqczxglkphy.bhjfvyxsgudcgswdbor())
               );
         } else {
            this.bniborildncrtomyrvn = var4 != null ? 1.0F : 0.0F;
            this.bhgwuddlqjuesqjrzhd.bmmkgxmjvlxlvmqsszn(this.bniborildncrtomyrvn);
         }

         if (this.byymagbywfpvehgpftd != null && (var4 != null || !(this.bniborildncrtomyrvn <= 0.0F))) {
            class_742 var9 = this.byymagbywfpvehgpftd;
            bdufqhzjbgjxpbgukyb var10 = this.bvgzgwrclrwtmyyzdmz(var9);
            float var11 = var10.total();
            float var12 = var10.fraction();
            boolean var13 = !var9.method_5667().equals(this.btmnsmvzqacyhshmtvq);
            this.btmnsmvzqacyhshmtvq = var9.method_5667();
            if (var13 || this.bjiruyghcrakwthcpty < 0.0F || !var5) {
               this.bjiruyghcrakwthcpty = var11;
               this.byoxpbupdhdvropssja = var12;
               this.bjzhjyjloehpgkhtvki = var12;
            }

            if (var11 >= 0.0F && var11 < this.bjiruyghcrakwthcpty - 0.05F) {
               this.bfopclqmewevmngpjtl = 1.0F;
            }

            this.bjiruyghcrakwthcpty = benumylyzzmtucdkghr(this.bjiruyghcrakwthcpty, var11, var5 ? 0.11F : 0.0F, var8);
            this.byoxpbupdhdvropssja = benumylyzzmtucdkghr(this.byoxpbupdhdvropssja, var12, var5 ? 0.09F : 0.0F, var8);
            this.bjzhjyjloehpgkhtvki = this.bjzhjyjloehpgkhtvki <= this.byoxpbupdhdvropssja
               ? this.byoxpbupdhdvropssja
               : benumylyzzmtucdkghr(this.bjzhjyjloehpgkhtvki, this.byoxpbupdhdvropssja, var5 ? 0.4F : 0.0F, var8);
            this.bfopclqmewevmngpjtl = benumylyzzmtucdkghr(this.bfopclqmewevmngpjtl, 0.0F, var5 ? 0.2F : 0.0F, var8);
            float var14 = var11 < 0.0F ? -1.0F : Math.max(0.0F, this.bjiruyghcrakwthcpty);
            bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv var15 = this.bkctflqpmnptkckehdv(
               var9, var10, var14, this.byoxpbupdhdvropssja, this.bjzhjyjloehpgkhtvki, this.bfopclqmewevmngpjtl
            );
            bszckwcugsbsuzhekpq.benumylyzzmtucdkghr var16 = this.bkctflqpmnptkckehdv(var3, var15, false, null);
            int var17 = var16.width();
            int var18 = var16.height();
            int var19 = this.bxlmatrogqhhngijwkl.method_22683().method_4486() / 2 - var17 / 2 + (int)this.bbaqsvkdofvdqdbubyp.bhjfvyxsgudcgswdbor();
            int var20 = this.bxlmatrogqhhngijwkl.method_22683().method_4502() / 2 + (int)this.bmefyqdggufjhlerhrm.bhjfvyxsgudcgswdbor();
            float var21 = var5 ? this.bniborildncrtomyrvn : 1.0F;
            float var22 = this.bkctflqpmnptkckehdv(var16);
            float var23 = var22 * (1.0F + 0.02F * this.bfopclqmewevmngpjtl);
            float var24 = var19 + var17 / 2.0F;
            float var25 = var20 + var18 / 2.0F;
            float var26 = (float)(this.bbaqsvkdofvdqdbubyp.bhjfvyxsgudcgswdbor() - (int)this.bbaqsvkdofvdqdbubyp.bhjfvyxsgudcgswdbor());
            float var27 = (float)(this.bmefyqdggufjhlerhrm.bhjfvyxsgudcgswdbor() - (int)this.bmefyqdggufjhlerhrm.bhjfvyxsgudcgswdbor());
            if (this.brgclevauhfmikmuxcx.bmwcsftxhkayxvxszyk() && var9 != this.bxlmatrogqhhngijwkl.field_1724) {
               float var28 = this.bxlmatrogqhhngijwkl.method_61966().method_60637(false);
               class_243 var29 = var9.method_30950(var28).method_1031(0.0, var9.method_17682() * 0.5, 0.0);
               int var30 = this.bxlmatrogqhhngijwkl.method_22683().method_4486();
               int var31 = this.bxlmatrogqhhngijwkl.method_22683().method_4502();
               float[] var32 = com.bulletclient.client.compat.anubis.gui.bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl, var29, var30, var31);
               if (var32 != null) {
                  var26 = bdufqhzjbgjxpbgukyb.cardCenter(var32[0] + (float)this.bbaqsvkdofvdqdbubyp.bhjfvyxsgudcgswdbor(), var17 * var23 * 0.5F, var30) - var24;
                  var27 = bdufqhzjbgjxpbgukyb.cardCenter(var32[1] + (float)this.bmefyqdggufjhlerhrm.bhjfvyxsgudcgswdbor(), var18 * var23 * 0.5F, var31) - var25;
               }
            }

            this.bbpdomqntfjlcpcytkb
               .bfxqezogxjgsojjjzvw(var24 - var17 * var22 / 2.0F + var26, var25 - var18 * var22 / 2.0F + var27, var17 * var22, var18 * var22);
            this.bbpdomqntfjlcpcytkb.bdmvtagzavpyabgrtov(this.bjspjqgjvelbqejnodo.bhjfvyxsgudcgswdbor());
            Matrix3x2fStack var36 = var1.method_51448();
            var36.pushMatrix();
            var36.translate(var26, var27);
            var36.translate(var24, var25);
            var36.scale(var23, var23);
            var36.translate(-var24, -var25 + (1.0F - var21) * (float)this.beglczvjsimfdtvfgmv.bhjfvyxsgudcgswdbor());

            try {
               this.bkctflqpmnptkckehdv(var1, var3, var15, var16, var19, var20, var21);
            } finally {
               var36.popMatrix();
            }
         } else {
            this.byymagbywfpvehgpftd = null;
            this.bniborildncrtomyrvn = 0.0F;
            this.bhgwuddlqjuesqjrzhd.bmmkgxmjvlxlvmqsszn(0.0F);
         }
      } else {
         this.bfbixaoeyopsmsvahih();
      }
   }

   private class_742 bvamwilhsgnnfimiyfa() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         long var1 = System.currentTimeMillis();
         long var3 = (long)(this.bsijolqnktuogegoklc.bhjfvyxsgudcgswdbor() * 1000.0);
         long var5 = 0L;
         class_742 var7 = null;

         for (class_742 var9 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
            if (var9 != this.bxlmatrogqhhngijwkl.field_1724 && var9.method_5805() && !var9.method_7325()) {
               long var10 = brdmrfeixepxqautxdi.btewvctgzwuxdhjclwb(var9.method_5667());
               if (var10 > var5 && var1 - var10 <= var3) {
                  var5 = var10;
                  var7 = var9;
               }
            }
         }

         return var7;
      } else {
         return null;
      }
   }

   private bdufqhzjbgjxpbgukyb bvgzgwrclrwtmyyzdmz(class_742 var1) {
      return bdufqhzjbgjxpbgukyb.of(bkctflqpmnptkckehdv(var1, this.boncoheaqjrepyissxv.bmwcsftxhkayxvxszyk()), var1.method_6063(), var1.method_6067());
   }

   private bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_742 var1, bdufqhzjbgjxpbgukyb var2, float var3, float var4, float var5, float var6) {
      float var7 = var1 == this.bxlmatrogqhhngijwkl.field_1724
         ? var2.total()
         : bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.boncoheaqjrepyissxv.bmwcsftxhkayxvxszyk());
      String var8 = var1 == this.bxlmatrogqhhngijwkl.field_1724 ? "" : Math.round(this.bxlmatrogqhhngijwkl.field_1724.method_5739(var1)) + "m";
      return new bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv(
         var1,
         var1.method_5477().getString(),
         bzmjafghqhyoewxwcdt(var3),
         var8,
         var2.compareLocal(var7),
         "×" + bfyoefwtzwryvbrwncu.bhlnjkjecynkkuuajfo(var1),
         var4,
         var2.absorptionShare(),
         var5,
         var6
      );
   }

   private static String bzmjafghqhyoewxwcdt(float var0) {
      if (var0 < 0.0F) {
         return "?";
      } else {
         return Math.abs(var0 - Math.round(var0)) < 0.05F ? String.valueOf(Math.round(var0)) : String.format(Locale.ROOT, "%.1f", var0);
      }
   }

   public bqlttxhqjtwnftkyqsx bcrummrdciejgqtwyzp() {
      return this.beenfsmkvruokdxqjzb;
   }

   public boolean barmyywqevseuzkmjfd(double var1) {
      if (Double.isFinite(var1) && var1 != 0.0) {
         double var3 = this.bjspjqgjvelbqejnodo.bhjfvyxsgudcgswdbor();
         double var5 = Math.copySign(Math.max(1.0, Math.abs(var1)), var1);
         this.bjspjqgjvelbqejnodo.bvgzgwrclrwtmyyzdmz(var3 + var5 * this.bjspjqgjvelbqejnodo.bvfdkggjqddsjbfwtoe());
         return Double.compare(var3, this.bjspjqgjvelbqejnodo.bhjfvyxsgudcgswdbor()) != 0;
      } else {
         return false;
      }
   }

   public boolean bkctflqpmnptkckehdv(boolean var1, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var2) {
      return this.beenfsmkvruokdxqjzb.bfxqezogxjgsojjjzvw(var1, var2);
   }

   public void bkctflqpmnptkckehdv(boolean var1, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var2, boolean var3) {
      this.beenfsmkvruokdxqjzb.bfxqezogxjgsojjjzvw(var1, var2, var3);
   }

   private bszckwcugsbsuzhekpq.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      class_327 var1, bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv var2, boolean var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var4
   ) {
      boolean var5 = this.bwquoljsaiyrmgsftst.bzasaihdbjxonxhsoky("Compact");
      int var6 = 0;

      for (bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var10 : bzipdgeivrmprhjfvwx) {
         if (var10 == var4 || this.bkctflqpmnptkckehdv(var5, var10)) {
            var6 |= 1 << var10.ordinal();
         }
      }

      String var11 = var3 && var2.standing() == bdufqhzjbgjxpbgukyb.bkctflqpmnptkckehdv.UNKNOWN ? "Standing" : var2.standing().label;
      String var12 = var3 && var2.distance().isEmpty() ? "Distance" : var2.distance();
      return var5 ? this.bkctflqpmnptkckehdv(var1, var2, var6, var11, var12) : this.benumylyzzmtucdkghr(var1, var2, var6, var11, var12);
   }

   private static boolean bkctflqpmnptkckehdv(int var0, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var1) {
      return (var0 & 1 << var1.ordinal()) != 0;
   }

   private void bkctflqpmnptkckehdv(
      bszckwcugsbsuzhekpq.benumylyzzmtucdkghr var1, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var2, int var3, int var4, int var5, int var6
   ) {
      int var7 = Math.clamp(var5, 1, var1.width());
      int var8 = Math.clamp(var6, 1, var1.height());
      var1.boxes()[var2.ordinal()] = new bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw(
         this.beenfsmkvruokdxqjzb.bkctflqpmnptkckehdv(var1.compact(), var2, var3, var7, var1.width()),
         this.beenfsmkvruokdxqjzb.benumylyzzmtucdkghr(var1.compact(), var2, var4, var8, var1.height()),
         var7,
         var8
      );
   }

   private bszckwcugsbsuzhekpq.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      class_327 var1, bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv var2, int var3, String var4, String var5
   ) {
      boolean var6 = bkctflqpmnptkckehdv(var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.ARMOR);
      boolean var7 = bkctflqpmnptkckehdv(var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.DISTANCE) && !var5.isEmpty();
      int var8 = Math.max(this.brgkqkvzkkdwikarfuv.width(), var6 ? bxaqfavvpgjgvrioyvt + 14 : 0);
      int var9 = 7 + (bkctflqpmnptkckehdv(var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.HEAD) ? 22 : 0);
      int var10 = var8 - 7;
      int var11 = var1.method_1727(var2.hpText());
      int var12 = 12 + var1.method_1727(var2.pops());
      int var13 = var1.method_1727(var4);
      boolean var14 = bkctflqpmnptkckehdv(var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.POPS)
         && bkctflqpmnptkckehdv(var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.STANDING)
         && var13 > 0
         && var13 + 4 + var12 > var10 - var9;
      int var15 = (var14 ? 12 : 0) + (var7 ? 12 : 0);
      int var16 = 37 + var15 + (var6 ? 19 : 0);
      int var17 = var10 - var9 - (bkctflqpmnptkckehdv(var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.HEALTH_TEXT) ? var11 + 6 : 0);
      String var18 = com.bulletclient.client.ui.bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(var1, var2.name(), var17);
      bszckwcugsbsuzhekpq.benumylyzzmtucdkghr var19 = new bszckwcugsbsuzhekpq.benumylyzzmtucdkghr(
         true, var8, var16, var3, var18, var4, var5, new bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw[bzipdgeivrmprhjfvwx.length]
      );
      this.bkctflqpmnptkckehdv(var19, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.HEAD, 4, 8, 20, 20);
      this.bkctflqpmnptkckehdv(var19, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.NAME, var9, 6, var1.method_1727(var18), 9);
      this.bkctflqpmnptkckehdv(var19, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.HEALTH_TEXT, var10 - var11, 6, var11, 9);
      this.bkctflqpmnptkckehdv(var19, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.HEALTH_BAR, var9, 19, var10 - var9, 3);
      this.bkctflqpmnptkckehdv(var19, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.STANDING, var9, 25, var13, 9);
      this.bkctflqpmnptkckehdv(var19, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.POPS, var10 - var12, 25 + (var14 ? 12 : 0), var12, 10);
      this.bkctflqpmnptkckehdv(var19, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.DISTANCE, var9, 37 + (var14 ? 12 : 0), var1.method_1727(var5), 9);
      this.bkctflqpmnptkckehdv(var19, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.ARMOR, 7, 37 + var15, bxaqfavvpgjgvrioyvt, 16);
      return var19;
   }

   private bszckwcugsbsuzhekpq.benumylyzzmtucdkghr benumylyzzmtucdkghr(
      class_327 var1, bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv var2, int var3, String var4, String var5
   ) {
      boolean var6 = bkctflqpmnptkckehdv(var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.ARMOR);
      boolean var7 = bkctflqpmnptkckehdv(var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.HEALTH_TEXT);
      int var8 = 12 + (var6 ? 19 : 0) + 5;
      int var9 = 8 + (bkctflqpmnptkckehdv(var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.HEAD) ? var8 + 8 : 0);
      int var10 = (int)Math.ceil(var1.method_1727(var2.hpText()) * 1.55F);
      int var11 = bkctflqpmnptkckehdv(var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.DISTANCE) ? var1.method_1727("Distance") : 0;
      var5 = com.bulletclient.client.ui.bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(var1, var5, var11);
      int var12 = var1.method_1727(var5);
      int var13 = bkctflqpmnptkckehdv(var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.NAME) ? var1.method_1727(var2.name()) : 0;
      if (!var7 && var11 > 0) {
         var13 += 8 + var11;
      }

      int var14 = Math.max((int)this.bxllzivtnyzmzrumaem.bhjfvyxsgudcgswdbor(), Math.max(var13, var6 ? bxaqfavvpgjgvrioyvt : 0));
      int var15 = var7 ? 8 + Math.max(var10, var11) : 0;
      int var16 = 12 + var1.method_1727(var2.pops());
      int var17 = (bkctflqpmnptkckehdv(var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.STANDING) ? var1.method_1727(var4) : 0)
         + (bkctflqpmnptkckehdv(var3, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.POPS) ? 8 + var16 : 0);
      int var18 = var9 + Math.max(var14 + var15, var17) + 8;
      int var19 = 14 + var8 + 12;
      int var20 = var19 - 7 - 12 - 5;
      int var21 = var20 + 5 + 3;
      int var22 = (int)Math.ceil(9.0F * 1.55F);
      int var23 = var12 > 0 ? 19 : (var19 - 12 - var22) / 2;
      bszckwcugsbsuzhekpq.benumylyzzmtucdkghr var24 = new bszckwcugsbsuzhekpq.benumylyzzmtucdkghr(
         false, var18, var19, var3, var2.name(), var4, var5, new bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw[bzipdgeivrmprhjfvwx.length]
      );
      this.bkctflqpmnptkckehdv(var24, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.HEAD, 5, 4, var8 + 6, var8 + 6);
      this.bkctflqpmnptkckehdv(var24, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.NAME, var9, 7, var1.method_1727(var2.name()), 9);
      this.bkctflqpmnptkckehdv(var24, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.HEALTH_TEXT, var9 + var14 + 8, var23, var10, var22);
      this.bkctflqpmnptkckehdv(var24, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.HEALTH_BAR, var9, var20, var14, 5);
      this.bkctflqpmnptkckehdv(var24, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.STANDING, var9, var21, var1.method_1727(var4), 9);
      this.bkctflqpmnptkckehdv(var24, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.DISTANCE, var18 - 8 - var12, 7, var12, 9);
      this.bkctflqpmnptkckehdv(var24, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.ARMOR, var9, 19, bxaqfavvpgjgvrioyvt, 16);
      this.bkctflqpmnptkckehdv(var24, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.POPS, var18 - 8 - var16, var21, var16, 10);
      return var24;
   }

   private float bkctflqpmnptkckehdv(bszckwcugsbsuzhekpq.benumylyzzmtucdkghr var1) {
      float var2 = (float)this.bjspjqgjvelbqejnodo.bhjfvyxsgudcgswdbor();
      if (var1.compact()) {
         return var2;
      } else {
         float var3 = (float)this.brgkqkvzkkdwikarfuv.width() / var1.width();
         float var4 = 37.0F / var1.height();
         return var2 * Math.min(1.0F, Math.min(var3, var4));
      }
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1,
      class_327 var2,
      bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv var3,
      bszckwcugsbsuzhekpq.benumylyzzmtucdkghr var4,
      int var5,
      int var6,
      float var7
   ) {
      boolean var8 = var4.compact();
      int var9 = var8 ? this.brgkqkvzkkdwikarfuv.accent() : bxlrbwggitbjmynjyzm.accent();
      if (var8) {
         com.bulletclient.client.ui.bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(
            var1,
            var5,
            var6,
            var4.width(),
            var4.height(),
            this.brgkqkvzkkdwikarfuv.bayzqpghstpsjwmrtll(),
            var7 * (float)this.bdfpcesskqpuxbtlfka.bhjfvyxsgudcgswdbor(),
            this.bmzhruqweqzibpbggdu.bmwcsftxhkayxvxszyk(),
            this.brgkqkvzkkdwikarfuv.bknjbpboxcholnpbbcu(),
            var9
         );
      } else {
         this.bkctflqpmnptkckehdv(var1, var4, var5, var6, var7, var3.flash(), var9);
      }

      for (bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var13 : bzipdgeivrmprhjfvwx) {
         if (var4.visible(var13)) {
            bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw var14 = var4.box(var13);
            int var15 = var5 + var14.x();
            int var16 = var6 + var14.y();
            switch (var13) {
               case HEAD:
                  int var19 = var8 ? 1 : 3;
                  int var20 = var8
                     ? bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var9, 0.22F * var7)
                     : bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(1494224920, var9, 0.25F), var7);
                  bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var15, var16, var14.width(), var14.height(), var8 ? 3 : 8, var20);
                  bkctflqpmnptkckehdv(var1, var3.player(), var15 + var19, var16 + var19, var14.width() - 2 * var19, var7);
                  break;
               case NAME:
                  bzymntlblsnqldtneim.bvvjsfohvxmiundfxqx(
                     var1,
                     var2,
                     var4.name(),
                     var15,
                     var16,
                     bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var8 ? this.brgkqkvzkkdwikarfuv.bvkdzhtftisdlzsuqyg() : -1, var7)
                  );
                  break;
               case HEALTH_TEXT:
                  bkctflqpmnptkckehdv(var1, var2, var3, var8, var15, var16, var7, var9);
                  break;
               case HEALTH_BAR:
                  bkctflqpmnptkckehdv(var1, var3, var8, var15, var16, var14.width(), var7, var9);
                  break;
               case STANDING:
                  if (!var4.standing().isEmpty()) {
                     bzymntlblsnqldtneim.bvvjsfohvxmiundfxqx(
                        var1, var2, var4.standing(), var15, var16, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var3.standing().color, var7)
                     );
                  }
                  break;
               case DISTANCE:
                  if (!var4.distance().isEmpty()) {
                     bzymntlblsnqldtneim.bvvjsfohvxmiundfxqx(var1, var2, var4.distance(), var15, var16, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-2697505, var7));
                  }
                  break;
               case ARMOR:
                  for (int var17 = 0; var17 < beagqyrcrqwtfmissnu.length; var17++) {
                     class_1799 var18 = var3.player() == null ? null : var3.player().method_6118(beagqyrcrqwtfmissnu[var17]);
                     byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv(var1, var17, var18, var15 + var17 * 18, var16, 16, var7);
                  }
                  break;
               case POPS:
                  byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv(var1, var15, var16, 10, var7);
                  bzymntlblsnqldtneim.bvvjsfohvxmiundfxqx(
                     var1, var2, var3.pops(), var15 + 10 + 2, var16 + Math.max(0, (10 - 9) / 2), bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-2697505, var7)
                  );
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, bszckwcugsbsuzhekpq.benumylyzzmtucdkghr var2, int var3, int var4, float var5, float var6, int var7) {
      int var8 = var2.width();
      int var9 = var2.height();
      com.bulletclient.client.ui.bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(var1, var3, var4, var8, var9, 10, var5, false);
      if (var6 > 0.01F) {
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var3, var4, var8, var9, 10, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-45715, 0.2F * var6 * var5));
      }

      if (this.bmzhruqweqzibpbggdu.bmwcsftxhkayxvxszyk()) {
         bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
            var1,
            var3,
            var4,
            var8,
            var9,
            10,
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(
               bvvjsfohvxmiundfxqx(bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-12041905, var7, 0.32F), -45715, var6), var5 * 0.6F
            )
         );
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0, bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv var1, boolean var2, int var3, int var4, int var5, float var6, int var7
   ) {
      if (var2) {
         int var13 = Math.clamp(Math.round(var5 * var1.fill()), 0, var5);
         int var14 = Math.clamp(Math.round(var13 * var1.absorptionShare()), 0, var13);
         int var15 = var13 - var14;
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var3, var4, var5, 3, 1, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(956301311, var6));
         if (var15 > 0) {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var3, var4, var15, 3, 1, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var7, var6));
         }

         if (var14 > 0) {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var3 + var15, var4, var14, 3, 1, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-11151, var6));
         }
      } else {
         float var8 = var1.flash();
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var3, var4, var5, 5, 2, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-1088742619, var6));
         int var9 = Math.round(var5 * var1.fill());
         int var10 = Math.round(var5 * var1.ghost());
         if (var10 > var9) {
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
               var0, var3 + var9, var4, var10 - var9, 5, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-43674, var6 * (0.55F + 0.45F * var8))
            );
         }

         if (var9 > 0) {
            int var11 = Math.round(var9 * var1.absorptionShare());
            int var12 = var9 - var11;
            if (var12 > 0) {
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
                  var0,
                  var3,
                  var4,
                  var12,
                  5,
                  bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var7, var6),
                  bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(
                     bvvjsfohvxmiundfxqx(var7, bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var7, -1, 0.35F), var1.fill()), var6
                  )
               );
            }

            if (var11 > 0) {
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var3 + var12, var4, var11, 5, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-13478, var6));
            }

            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var3 + var9 - 1, var4, 1, 5, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-1, var6 * 0.55F));
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0, class_327 var1, bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv var2, boolean var3, int var4, int var5, float var6, int var7
   ) {
      if (var3) {
         bzymntlblsnqldtneim.bvvjsfohvxmiundfxqx(
            var0, var1, var2.hpText(), var4, var5, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var7, -1, 0.3F), var6)
         );
      } else {
         Matrix3x2fStack var8 = var0.method_51448();
         var8.pushMatrix();

         try {
            var8.translate(var4, var5);
            var8.scale(1.55F, 1.55F);
            bzymntlblsnqldtneim.bvvjsfohvxmiundfxqx(
               var0, var1, var2.hpText(), 0, 0, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bvvjsfohvxmiundfxqx(-1, -45715, var2.flash()), var6)
            );
         } finally {
            var8.popMatrix();
         }
      }
   }

   public boolean benumylyzzmtucdkghr(class_332 var1, class_327 var2, int var3, int var4, int var5, int var6) {
      bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx var7 = this.bkctflqpmnptkckehdv(var2, var3, var4, var5, var6, false, null);
      if (var7 == null) {
         return false;
      } else {
         this.bkctflqpmnptkckehdv(var1, var7, var3, var4, var5, var6);
         return true;
      }
   }

   public bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(class_327 var1, int var2, int var3, int var4, int var5) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, null);
   }

   public bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      class_327 var1, int var2, int var3, int var4, int var5, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var6
   ) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, true, var6);
   }

   private bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      class_327 var1, int var2, int var3, int var4, int var5, boolean var6, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var7
   ) {
      if (var4 > 0 && var5 > 0) {
         class_327 var8 = bzymntlblsnqldtneim.biwzzcptwarlwsbpttu((float)this.bjspjqgjvelbqejnodo.bhjfvyxsgudcgswdbor());
         if (var8 == null) {
            var8 = var1;
         }

         if (var8 == null) {
            return null;
         } else {
            class_742 var9 = this.bvamwilhsgnnfimiyfa();
            bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv var10;
            if (var9 != null) {
               bdufqhzjbgjxpbgukyb var11 = this.bvgzgwrclrwtmyyzdmz(var9);
               var10 = this.bkctflqpmnptkckehdv(var9, var11, var11.total(), var11.fraction(), var11.fraction(), 0.0F);
            } else {
               var10 = new bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv(
                  this.bxlmatrogqhhngijwkl.field_1724,
                  "Practice target",
                  bzmjafghqhyoewxwcdt(bfzyikhjaruqxfdxpxa.total()),
                  "3m",
                  bfzyikhjaruqxfdxpxa.compareLocal(20.0F),
                  "×2",
                  bfzyikhjaruqxfdxpxa.fraction(),
                  bfzyikhjaruqxfdxpxa.absorptionShare(),
                  bfzyikhjaruqxfdxpxa.fraction(),
                  0.0F
               );
            }

            bszckwcugsbsuzhekpq.benumylyzzmtucdkghr var14 = this.bkctflqpmnptkckehdv(var8, var10, var6, var7);
            float var12 = this.bkctflqpmnptkckehdv(var14) * (var6 ? 1.7F : 1.0F);
            float var13 = bzymntlblsnqldtneim.benumylyzzmtucdkghr(var12, var14.width(), var14.height(), var4, Math.max(1, var5 / 3));
            return new bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx(
               var8, var10, var14, var2 + (var4 - var14.width() * var13) / 2.0F, var3 + var5 - 12.0F - var14.height() * var13, var13
            );
         }
      } else {
         return null;
      }
   }

   public bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4, int var5, int var6) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var6, null, 0.0, 0.0, 0.0, 0.0);
   }

   public bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      class_332 var1,
      class_327 var2,
      int var3,
      int var4,
      int var5,
      int var6,
      bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var7,
      double var8,
      double var10,
      double var12,
      double var14
   ) {
      bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx var16 = this.bkctflqpmnptkckehdv(var2, var3, var4, var5, var6, var7);
      if (var16 == null) {
         return null;
      } else {
         if (var7 != null
            && var8 >= var16.left()
            && var8 < var16.left() + var16.width() * var16.zoom()
            && var10 >= var16.top()
            && var10 < var16.top() + var16.height() * var16.zoom()) {
            bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw var17 = var16.box(var7);
            int var18 = (int)Math.round((var8 - var16.left()) / var16.zoom() - var17.width() * var12);
            int var19 = (int)Math.round((var10 - var16.top()) / var16.zoom() - var17.height() * var14);
            var16.byyzikgzahijskuumbo.boxes()[var7.ordinal()] = new bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw(
               Math.clamp(var18, 0, var16.width() - var17.width()), Math.clamp(var19, 0, var16.height() - var17.height()), var17.width(), var17.height()
            );
         }

         this.bkctflqpmnptkckehdv(var1, var16, var3, var4, var5, var6);
         return var16;
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx var2, int var3, int var4, int var5, int var6) {
      float var7 = Math.max(0.0F, var2.top() - var4 - 16.0F);
      float var8 = Math.min(var7, Math.min(var6 * 0.62F, var5 * 0.8F));
      float var9 = var4 + 5.0F + (var7 + var8) * 0.5F;
      bvophianfmxfommakaa.bkctflqpmnptkckehdv(var1, var2.bvtdxfgndkfzbsesvie.player(), var3 + 2, var3 + var5 - 2, var9, var8 / 1.875F);
      var1.method_71048();
      Matrix3x2fStack var10 = var1.method_51448();
      var10.pushMatrix();

      try {
         var10.translate(var2.left(), var2.top());
         var10.scale(var2.zoom(), var2.zoom());
         this.bkctflqpmnptkckehdv(var1, var2.bmvcvqzseydjkxkexxa, var2.bvtdxfgndkfzbsesvie, var2.byyzikgzahijskuumbo, 0, 0, 1.0F);
      } finally {
         var10.popMatrix();
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, class_742 var1, int var2, int var3, int var4, float var5) {
      class_2960 var6 = bvophianfmxfommakaa.btktsyzjpevueiiqpxe(var1);
      int var7 = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-1, var5);
      var0.method_25293(class_10799.field_56883, var6, var2, var3, 8.0F, 8.0F, var4, var4, 8, 8, 64, 64, var7);
      var0.method_25293(class_10799.field_56883, var6, var2, var3, 40.0F, 8.0F, var4, var4, 8, 8, 64, 64, var7);
   }

   @Override
   public com.bulletclient.client.ui.bzujzkwqutjsgvveokp bhlbjwbsffigvldrbic() {
      return this.bbpdomqntfjlcpcytkb;
   }

   private static float benumylyzzmtucdkghr(float var0, float var1, float var2, float var3) {
      return !(var2 <= 0.0F) && !(var3 <= 0.0F) ? var0 + (var1 - var0) * (float)(1.0 - Math.exp(-var3 / var2)) : var1;
   }

   public static float bkctflqpmnptkckehdv(class_742 var0, boolean var1) {
      bhchzcpptyvoksmewkr(var0);
      boolean var2 = var0 == class_310.method_1551().field_1724;
      if (var1 && !var2) {
         float var3 = bssjifcbliuubueddkh(var0);
         if (var3 >= 0.0F) {
            return var3;
         }
      }

      return bzsugyqkslsogoddtsi.bkctflqpmnptkckehdv(var0.method_5667(), var2, var0.field_6012, var0.method_6032(), var0.method_6067());
   }

   private static float bssjifcbliuubueddkh(class_742 var0) {
      bszckwcugsbsuzhekpq.bsxubcxqdnuuobulofm var1 = (bszckwcugsbsuzhekpq.bsxubcxqdnuuobulofm)biwmyjsmnwifyvselnb.get(var0);
      if (var1 != null && var1.tick() == var0.field_6012) {
         return var1.value();
      } else {
         class_269 var2 = var0.method_73183().method_8428();
         float var3 = bkctflqpmnptkckehdv(var2, (class_9015)var0);
         if (var3 < 0.0F) {
            class_9013 var4 = bkctflqpmnptkckehdv(var2, class_8646.field_45158, var0);
            if (var4 == null) {
               var4 = bkctflqpmnptkckehdv(var2, class_8646.field_45156, var0);
            }

            if (var4 == null) {
               var4 = bkctflqpmnptkckehdv(var2, var0);
            }

            if (var4 != null) {
               var3 = var4.method_55397();
            }
         }

         biwmyjsmnwifyvselnb.put(var0, new bszckwcugsbsuzhekpq.bsxubcxqdnuuobulofm(var0.field_6012, var3));
         return var3;
      }
   }

   public static float bkctflqpmnptkckehdv(class_269 var0, class_9015 var1) {
      class_266 var2 = var0.method_1189(class_8646.field_45158);
      if (var2 == null) {
         return -1.0F;
      } else {
         class_9013 var3 = var0.method_55430(var1, var2);
         if (var3 == null) {
            return -1.0F;
         } else {
            String var4 = var3.method_55399(var2.method_55380(class_9025.field_47566)).getString();
            Matcher var5 = bnrzhflkiolhxismalc.matcher(var4 + " " + var2.method_1114().getString());
            if (var5.matches()) {
               return Float.parseFloat(var5.group(1).replace(',', '.'));
            } else {
               int var6 = var3.method_55397();
               return bkctflqpmnptkckehdv(var2) && var6 >= 0 && var6 < 10000 ? var6 : -1.0F;
            }
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(class_266 var0) {
      return var0.method_1116() == class_274.field_1453 || var0.method_1118() == class_275.field_1471;
   }

   private static void bhchzcpptyvoksmewkr(class_742 var0) {
      class_1937 var1 = var0.method_73183();
      if (var1 != bohlvxvdmbgexaacthf.get()) {
         bohlvxvdmbgexaacthf = new WeakReference(var1);
         bzsugyqkslsogoddtsi.bupjcdexpmkvgzzrtxp();
         biwmyjsmnwifyvselnb.clear();
      }
   }

   private static class_9013 bkctflqpmnptkckehdv(class_269 var0, class_8646 var1, class_742 var2) {
      class_266 var3 = var0.method_1189(var1);
      return var3 != null && bkctflqpmnptkckehdv(var3) ? var0.method_55430(var2, var3) : null;
   }

   private static class_9013 bkctflqpmnptkckehdv(class_269 var0, class_742 var1) {
      for (class_266 var3 : var0.method_1151()) {
         if (bkctflqpmnptkckehdv(var3)) {
            class_9013 var4 = var0.method_55430(var1, var3);
            if (var4 != null) {
               return var4;
            }
         }
      }

      return null;
   }

   private static int bvvjsfohvxmiundfxqx(int var0, int var1, float var2) {
      int var3 = (int)((var0 >>> 24 & 0xFF) + ((var1 >>> 24 & 0xFF) - (var0 >>> 24 & 0xFF)) * var2);
      int var4 = (int)((var0 >>> 16 & 0xFF) + ((var1 >>> 16 & 0xFF) - (var0 >>> 16 & 0xFF)) * var2);
      int var5 = (int)((var0 >>> 8 & 0xFF) + ((var1 >>> 8 & 0xFF) - (var0 >>> 8 & 0xFF)) * var2);
      int var6 = (int)((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return var3 << 24 | var4 << 16 | var5 << 8 | var6;
   }

   private record benumylyzzmtucdkghr(
      boolean compact, int width, int height, int shown, String name, String standing, String distance, bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw[] boxes
   ) {
      boolean visible(bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var1) {
         return (this.shown & 1 << var1.ordinal()) != 0;
      }

      bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw box(bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var1) {
         return this.boxes[var1.ordinal()];
      }
   }

   public record bfxqezogxjgsojjjzvw(int x, int y, int width, int height) {
      private boolean contains(double var1, double var3) {
         return var1 >= this.x && var3 >= this.y && var1 < this.x + this.width && var3 < this.y + this.height;
      }
   }

   private record bkctflqpmnptkckehdv(
      class_742 player,
      String name,
      String hpText,
      String distance,
      bdufqhzjbgjxpbgukyb.bkctflqpmnptkckehdv standing,
      String pops,
      float fill,
      float absorptionShare,
      float ghost,
      float flash
   ) {
   }

   private record bsxubcxqdnuuobulofm(int tick, float value) {
   }

   public static final class bvvjsfohvxmiundfxqx {
      private final class_327 bmvcvqzseydjkxkexxa;
      private final bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv bvtdxfgndkfzbsesvie;
      private final bszckwcugsbsuzhekpq.benumylyzzmtucdkghr byyzikgzahijskuumbo;
      private final float bmgcffnyzfvedmismux;
      private final float bnivgmntbjorcwmsdnn;
      private final float baopfkpjprvmnwuvjcq;

      private bvvjsfohvxmiundfxqx(
         class_327 var1, bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv var2, bszckwcugsbsuzhekpq.benumylyzzmtucdkghr var3, float var4, float var5, float var6
      ) {
         this.bmvcvqzseydjkxkexxa = var1;
         this.bvtdxfgndkfzbsesvie = var2;
         this.byyzikgzahijskuumbo = var3;
         this.bmgcffnyzfvedmismux = var4;
         this.bnivgmntbjorcwmsdnn = var5;
         this.baopfkpjprvmnwuvjcq = var6;
      }

      public boolean compact() {
         return this.byyzikgzahijskuumbo.compact();
      }

      public int width() {
         return this.byyzikgzahijskuumbo.width();
      }

      public int height() {
         return this.byyzikgzahijskuumbo.height();
      }

      public float left() {
         return this.bmgcffnyzfvedmismux;
      }

      public float top() {
         return this.bnivgmntbjorcwmsdnn;
      }

      public float zoom() {
         return this.baopfkpjprvmnwuvjcq;
      }

      public bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw box(bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var1) {
         return this.byyzikgzahijskuumbo.box(var1);
      }

      public bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr bssjifcbliuubueddkh(double var1, double var3) {
         double var5 = (var1 - this.bmgcffnyzfvedmismux) / this.baopfkpjprvmnwuvjcq;
         double var7 = (var3 - this.bnivgmntbjorcwmsdnn) / this.baopfkpjprvmnwuvjcq;

         for (int var9 = bszckwcugsbsuzhekpq.bzipdgeivrmprhjfvwx.length - 1; var9 >= 0; var9--) {
            bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var10 = bszckwcugsbsuzhekpq.bzipdgeivrmprhjfvwx[var9];
            if (this.byyzikgzahijskuumbo.visible(var10) && this.box(var10).contains(var5, var7)) {
               return var10;
            }
         }

         return null;
      }
   }
}
