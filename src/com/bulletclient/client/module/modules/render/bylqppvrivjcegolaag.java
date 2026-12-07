package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bclvscjiupdqljjgubw;
import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.borvalxlozrjhuuxjgq;
import com.bulletclient.client.ui.bxdxajmsfkjpujdopoo;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import com.bulletclient.client.util.bjtgxqqwupvvrhtjwci;
import com.bulletclient.client.util.bxjhfenqzeprzohqnlr;
import com.bulletclient.client.util.bzjuateqznocofsxwpv;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.util.Base64;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.stream.MemoryCacheImageInputStream;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_9779;
import net.minecraft.class_1011.class_1012;
import org.joml.Matrix3x2fStack;

public final class bylqppvrivjcegolaag extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final class_2960 bgvuogtvfdcvtusolwt = class_2960.method_60655("bullet", "textures/spotify_cover");
   private static final class_2960 brkyjuibjjlzouuwdcg = class_2960.method_60655("bullet", "textures/spotify_record");
   private static final int blmkfmxwgzwufmmpcwz = 300;
   private static final int bandokpnyjjdhhvstoe = 88;
   private static final int bdsmsjjpasoqilduqcs = 300;
   private static final int bkkekrbhcdjnrgxiqfj = 512;
   private static final int bqoelzzbswkipvfwjlw = 46;
   private static final double buxshomdilhjakxdgpb = Math.PI * 2;
   private static final int bzlmmnblnrkugdetcmu = 1048576;
   private static final int bpdvpzzxvbartpltneh = 2048;
   private static final int bqtrocixzfnwptobbjn = 512;
   private final bzjuateqznocofsxwpv bshnabkupoallplhjrb = bzjuateqznocofsxwpv.bzejhfijuphazplitgu();
   private final bjtgxqqwupvvrhtjwci bobmqnkeuqzsnwxdnzn = bjtgxqqwupvvrhtjwci.bhovaistjwuymwxyqmc();
   private final bxjhfenqzeprzohqnlr bjhwfrqciyekwmhnwan = new bxjhfenqzeprzohqnlr();
   private final bclvscjiupdqljjgubw buwgynhiwtbyaavsefr = new bclvscjiupdqljjgubw();
   private final bclvscjiupdqljjgubw blpbvqqjvvqibufzvla = new bclvscjiupdqljjgubw();
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdfzixparkcjiazopvm;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvbswqgmubitaecjwva;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bydiwzbnwnywoiomcfa;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bwnuaxseuvicmyyyahi;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw boevohugmxhujkcmsbx;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bcflqowdrnwgdhtilhn;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bdrqbcxnzqqoftwrjlk;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bqyxqsgbvkwbcwsuozk;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzasedwqddpdqskjaia;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw boqtfqlrighdpoolvtl;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnllhxoqplezagwqigs;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbljzsxufdgkgdyoxeo;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bwbzkduijwuawstcxzb;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw besqonaducrwomzopbm;
   private final com.bulletclient.client.ui.bhchzcpptyvoksmewkr bugvqnttorjibhvmbhs;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsajxwspeozcaibckms;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjnnodveusdnnzpdkxk;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bffmcoqoozeupwmcgfu;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhxfyujvczlnfxoysew;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmlgtwfzbxitnoeydgh;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blzxechzhomtvlelswb;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcatejwvwqdfwksuckk;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bisfvfynfmgjqqhkjzo;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvabamowakuwjwjcdee;
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp bkmaggdkztgjkcbievt;
   private String boecvpmbdajixnaqvip = "";
   private long bncjklylkvrzdjhujci;
   private boolean bawkvffzrjkkxprlscx;
   private boolean bqafkejsnwkyedkqwtg;
   private int bkfzetitsozoqfspelq;
   private int bqpepscgohgclavbpue;
   private long bdxjjmpwknaxqfoopvs;
   private double bgbrbefofxvgwwxhsud;
   private double brjoovpesiffnudsvjq;
   private static final Pattern bwmnolrenpzcersbmeh = Pattern.compile("[\\p{Cntrl}\\u00a7]");

   public bylqppvrivjcegolaag() {
      super(
         "Spotify",
         "Shows the track playing in the desktop Spotify app",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.besqonaducrwomzopbm = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Appearance", "Compact", "Compact", "Vinyl"));
      this.besqonaducrwomzopbm.bsyfbbcmziiejvzepzp(true);
      this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Music Style Revision", "music_style_revision", 3.0, 0.0, 3.0, true, 1.0), () -> false
      );
      this.bugvqnttorjibhvmbhs = new com.bulletclient.client.ui.bhchzcpptyvoksmewkr(
         300, 102, 8, (var1, var2) -> this.bkctflqpmnptkckehdv(var1, var2), () -> false
      );
      this.bwbzkduijwuawstcxzb = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Settings Page", "Layout", "Layout", "Colors", "Playback"), () -> true
      );
      this.bdfzixparkcjiazopvm = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Show When Idle", true), this::bwdptldtyczmbilgwuo
      );
      this.bvbswqgmubitaecjwva = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Album Art", true), this::bwdptldtyczmbilgwuo
      );
      this.bydiwzbnwnywoiomcfa = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Progress", true), () -> this.bwdptldtyczmbilgwuo() && this.bfvkyfjjdnjioxrxszp()
      );
      this.bjnnodveusdnnzpdkxk = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Audio Spectrum", "decorative_wave", true), this::bwdptldtyczmbilgwuo
      );
      this.bffmcoqoozeupwmcgfu = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Spectrum Sensitivity", 1.0, 0.5, 8.0, false, 0.1),
         () -> this.bwbzkduijwuawstcxzb.bzasaihdbjxonxhsoky("Layout") && this.bjnnodveusdnnzpdkxk.bmwcsftxhkayxvxszyk()
      );
      this.bmlgtwfzbxitnoeydgh = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Panel Opacity", 0.9, 0.2, 1.0, false, 0.05), this::bwdptldtyczmbilgwuo
      );
      this.boevohugmxhujkcmsbx = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
            "Card Background", "Theme", new String[]{"Theme", "Custom"}, "music_card_background_mode"
         ),
         () -> this.bfnwcihedjnezayknum("Colors")
      );
      this.bcflqowdrnwgdhtilhn = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Background Color", "music_card_background", 0.078431375F, 0.07450981F, 0.09019608F),
         () -> this.bfnwcihedjnezayknum("Colors") && this.boevohugmxhujkcmsbx.bzasaihdbjxonxhsoky("Custom")
      );
      this.bwnuaxseuvicmyyyahi = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Color Mode", "Theme", "Theme", "Solid", "Gradient", "Rainbow"),
         () -> this.bfnwcihedjnezayknum("Colors")
      );
      this.bdrqbcxnzqqoftwrjlk = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Primary Color", 0.8235294F, 0.16862746F, 0.22745098F),
         () -> this.bfnwcihedjnezayknum("Colors")
            && !this.bwnuaxseuvicmyyyahi.bzasaihdbjxonxhsoky("Rainbow")
            && !this.bwnuaxseuvicmyyyahi.bzasaihdbjxonxhsoky("Theme")
      );
      this.bqyxqsgbvkwbcwsuozk = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Secondary Color", 0.96862745F, 0.49803922F, 0.54901963F),
         () -> this.bfnwcihedjnezayknum("Colors") && this.bwnuaxseuvicmyyyahi.bzasaihdbjxonxhsoky("Gradient")
      );
      this.bzasedwqddpdqskjaia = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Glow", true), () -> this.bfnwcihedjnezayknum("Colors")
      );
      this.boqtfqlrighdpoolvtl = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Animations", true), () -> this.bfnwcihedjnezayknum("Playback")
      );
      this.bsajxwspeozcaibckms = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Spin Record", true),
         () -> this.bfnwcihedjnezayknum("Playback") && this.besqonaducrwomzopbm.bzasaihdbjxonxhsoky("Vinyl") && this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk()
      );
      this.bhxfyujvczlnfxoysew = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Record RPM", 8.0, 2.0, 30.0, false, 0.5),
         () -> this.bfnwcihedjnezayknum("Playback")
            && this.besqonaducrwomzopbm.bzasaihdbjxonxhsoky("Vinyl")
            && this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk()
            && this.bsajxwspeozcaibckms.bmwcsftxhkayxvxszyk()
      );
      this.bnllhxoqplezagwqigs = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Animate Text", true),
         () -> this.bfnwcihedjnezayknum("Playback") && this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk()
      );
      this.bbljzsxufdgkgdyoxeo = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Animate Bar", true),
         () -> this.bfnwcihedjnezayknum("Playback") && this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk()
      );
      this.blzxechzhomtvlelswb = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Animation Speed", 1.0, 0.25, 2.0, false, 0.05),
         () -> this.bfnwcihedjnezayknum("Playback") && this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk()
      );
      this.bcatejwvwqdfwksuckk = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", 0.26, 0.15, 3.0, false, 0.01), this::bwdptldtyczmbilgwuo
      );
      this.bisfvfynfmgjqqhkjzo = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset X", 0.0, -2000.0, 2000.0, false), () -> false
      );
      this.bvabamowakuwjwjcdee = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset Y", 0.0, -2000.0, 2000.0, false), () -> false
      );
      this.bkmaggdkztgjkcbievt = new com.bulletclient.client.ui.bzujzkwqutjsgvveokp(
         this.bisfvfynfmgjqqhkjzo, this.bvabamowakuwjwjcdee, this.bcatejwvwqdfwksuckk
      );
   }

   @Override
   public com.bulletclient.client.ui.bzujzkwqutjsgvveokp bhlbjwbsffigvldrbic() {
      return this.bkmaggdkztgjkcbievt;
   }

   private boolean bfvkyfjjdnjioxrxszp() {
      return !this.besqonaducrwomzopbm.bzasaihdbjxonxhsoky("Vinyl") || !this.bjnnodveusdnnzpdkxk.bmwcsftxhkayxvxszyk();
   }

   private boolean bwdptldtyczmbilgwuo() {
      return this.bwbzkduijwuawstcxzb.bzasaihdbjxonxhsoky("Layout");
   }

   private boolean bfnwcihedjnezayknum(String var1) {
      return this.bwbzkduijwuawstcxzb.bzasaihdbjxonxhsoky(var1);
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bcgqldqizlbcpnxcuvv();
      this.bdxjjmpwknaxqfoopvs = 0L;
      this.bgbrbefofxvgwwxhsud = 0.0;
      this.brjoovpesiffnudsvjq = 0.0;
      this.bshnabkupoallplhjrb.bvvyqgfjbqncfbsiakk();
      this.bjhwfrqciyekwmhnwan.bupjcdexpmkvgzzrtxp();
      if (this.bbcwzvyjxutelopzkys()) {
         this.bobmqnkeuqzsnwxdnzn.bvvyqgfjbqncfbsiakk();
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobmqnkeuqzsnwxdnzn.bhuxhnxxrbwerwqeisb();
      this.bjhwfrqciyekwmhnwan.bupjcdexpmkvgzzrtxp();
      this.bshnabkupoallplhjrb.bhuxhnxxrbwerwqeisb();
      this.bcgqldqizlbcpnxcuvv();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bshnabkupoallplhjrb.blcuianxrokctuxrgfl();
      if (this.bbcwzvyjxutelopzkys()) {
         this.bobmqnkeuqzsnwxdnzn.bvvyqgfjbqncfbsiakk();
      } else {
         this.bobmqnkeuqzsnwxdnzn.bhuxhnxxrbwerwqeisb();
         this.bjhwfrqciyekwmhnwan.bupjcdexpmkvgzzrtxp();
      }

      this.bkctflqpmnptkckehdv(this.bshnabkupoallplhjrb.bmazwgvaeunimdqtjsq());
   }

   private boolean bbcwzvyjxutelopzkys() {
      return this.bjnnodveusdnnzpdkxk.bmwcsftxhkayxvxszyk();
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      if (this.bxlmatrogqhhngijwkl.field_1772 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         bzjuateqznocofsxwpv.bfxqezogxjgsojjjzvw var3 = this.bshnabkupoallplhjrb.bmazwgvaeunimdqtjsq();
         boolean var4 = this.blnkycjhotsdbmeggss() && var3.status() == bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.READY;
         boolean var5 = this.bkmaggdkztgjkcbievt.bemlzyvwkqlkwzispbo && !var4;
         if (!var4 && !this.bdfzixparkcjiazopvm.bmwcsftxhkayxvxszyk() && !var5) {
            this.bkmaggdkztgjkcbievt.brtrqdjaojhkiehriqq(0, 0, 0, 0);
         } else {
            boolean var6 = this.besqonaducrwomzopbm.bzasaihdbjxonxhsoky("Vinyl");
            bxdxajmsfkjpujdopoo.bkctflqpmnptkckehdv var7 = bxdxajmsfkjpujdopoo.bkctflqpmnptkckehdv(
               var6,
               var1.method_51421(),
               var1.method_51443(),
               this.bisfvfynfmgjqqhkjzo.bhjfvyxsgudcgswdbor(),
               this.bvabamowakuwjwjcdee.bhjfvyxsgudcgswdbor(),
               this.bcatejwvwqdfwksuckk.bhjfvyxsgudcgswdbor()
            );
            this.bkmaggdkztgjkcbievt.bvdpwmeksstpuskuqac(1.0);
            this.bkmaggdkztgjkcbievt.bduerghvnfxovuowvek(0.5F, 0.5F);
            this.bkmaggdkztgjkcbievt.bzkstwxwvmfnbzwwxya(var7.scale(), var7.maxScale());
            float var8 = var7.x()
               + var7.width() * 0.5F
               - var7.width() * var7.scale() * 0.5F
               + (float)(this.bisfvfynfmgjqqhkjzo.bhjfvyxsgudcgswdbor() - (int)this.bisfvfynfmgjqqhkjzo.bhjfvyxsgudcgswdbor());
            float var9 = var7.y()
               + var7.height() * 0.5F
               - var7.height() * var7.scale() * 0.5F
               + (float)(this.bvabamowakuwjwjcdee.bhjfvyxsgudcgswdbor() - (int)this.bvabamowakuwjwjcdee.bhjfvyxsgudcgswdbor());
            this.bkmaggdkztgjkcbievt.bhxqotgssmnhsolyerz(var7.left() - var8, var7.top() - var9);
            this.bkmaggdkztgjkcbievt.bfxqezogxjgsojjjzvw(var7.left(), var7.top(), var7.width() * var7.scale(), var7.height() * var7.scale());
            String var10 = var4 ? bduerghvnfxovuowvek(var3.title(), "Unknown track") : "Not playing";
            String var11 = var4 ? bduerghvnfxovuowvek(var3.artist(), "Unknown artist") : "";
            long var12 = var4 ? var3.durationMillis() : 0L;
            long var14 = var4 ? var3.positionMillis() : 0L;
            double var16 = this.bsxpjigvdpogcwoeawd(var4 && var3.playing());
            Matrix3x2fStack var18 = var1.method_51448();
            var18.pushMatrix();

            try {
               var18.translate(var7.shiftX(), var7.shiftY());
               var18.translate(var7.x() + var7.width() * 0.5F, var7.y() + var7.height() * 0.5F);
               var18.scale(var7.scale(), var7.scale());
               var18.translate(-var7.x() - var7.width() * 0.5F, -var7.y() - var7.height() * 0.5F);
               if (var6) {
                  this.bkctflqpmnptkckehdv(
                     var1,
                     var3,
                     var4,
                     var10,
                     var11,
                     var14,
                     var12,
                     var7.x(),
                     var7.y(),
                     var16,
                     this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk() && this.bnllhxoqplezagwqigs.bmwcsftxhkayxvxszyk(),
                     this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk() && this.bbljzsxufdgkgdyoxeo.bmwcsftxhkayxvxszyk(),
                     this.buwgynhiwtbyaavsefr
                  );
               } else {
                  this.bkctflqpmnptkckehdv(var1, var3, var4, var10, var11, var14, var12, var7.x(), var7.y(), this.buwgynhiwtbyaavsefr);
               }
            } finally {
               var18.popMatrix();
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1,
      bzjuateqznocofsxwpv.bfxqezogxjgsojjjzvw var2,
      boolean var3,
      String var4,
      String var5,
      long var6,
      long var8,
      int var10,
      int var11,
      bclvscjiupdqljjgubw var12
   ) {
      int var13 = this.bkctflqpmnptkckehdv(
         0.3, this.bgbrbefofxvgwwxhsud, this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk() && this.bbljzsxufdgkgdyoxeo.bmwcsftxhkayxvxszyk()
      );
      short var14 = 300;
      int var15 = this.bljwaugilrrbshnzmoe();
      int var16 = this.bmwkkjymcxbshmfcyhb();
      int var17 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var16, var15, 0.18F);
      bzymntlblsnqldtneim.bkctflqpmnptkckehdv(
         var1,
         var10,
         var11,
         var14,
         88,
         15,
         (float)this.bmlgtwfzbxitnoeydgh.bhjfvyxsgudcgswdbor(),
         this.bzasedwqddpdqskjaia.bmwcsftxhkayxvxszyk() && !com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.buqnhhqfbobpqigaewe(),
         var15,
         var13
      );
      int var18 = var10 + 14;
      if (this.bvbswqgmubitaecjwva.bmwcsftxhkayxvxszyk()) {
         this.bkctflqpmnptkckehdv(var1, var2, var3, var10 + 13, var11 + 12, 46);
         var18 = var10 + 73;
      }

      int var19 = var10 + var14 - 30 - var18;
      var12.bkctflqpmnptkckehdv(
         var1,
         var4,
         14.0F,
         var18,
         var11 + 7,
         var19,
         30,
         var16,
         this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk() && this.bnllhxoqplezagwqigs.bmwcsftxhkayxvxszyk()
      );
      if (!var5.isEmpty()) {
         var12.benumylyzzmtucdkghr(
            var1,
            var5,
            10.5F,
            var18,
            var11 + 33,
            var19,
            30,
            var17,
            this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk() && this.bnllhxoqplezagwqigs.bmwcsftxhkayxvxszyk()
         );
      }

      if (this.bjnnodveusdnnzpdkxk.bmwcsftxhkayxvxszyk()) {
         this.bkctflqpmnptkckehdv(var1, var10 + var14 - 24, var11 + 23, var3 && var2.playing());
      }

      if (this.bydiwzbnwnywoiomcfa.bmwcsftxhkayxvxszyk()) {
         String var20 = beheuaxlkpyhciqcmqx(var6);
         String var21 = "-" + beheuaxlkpyhciqcmqx(Math.max(0L, var8 - var6));
         String var22 = beheuaxlkpyhciqcmqx(Math.max(var6, var8));
         int var23 = var12.bkctflqpmnptkckehdv(var1, var20, var22, 8.5F, var10 + 14, var11 + 62, var17, false);
         int var24 = var12.bkctflqpmnptkckehdv(var1, var21, "-" + var22, 8.5F, var10 + var14 - 14, var11 + 62, var17, true);
         int var25 = var10 + 14 + var23 + 10;
         int var26 = Math.max(0, var10 + var14 - 14 - var24 - 10 - var25);
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var25, var11 + 71, var26, 5, 2, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var16, 0.18F));
         int var27 = (int)Math.round(var26 * (var8 > 0L ? Math.max(0.0, Math.min(1.0, (double)var6 / var8)) : 0.0));
         if (var27 > 0) {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var25, var11 + 71, var27, 5, 2, var13);
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, bzjuateqznocofsxwpv.bfxqezogxjgsojjjzvw var2, boolean var3, int var4, int var5, int var6) {
      if (var3 && this.bawkvffzrjkkxprlscx && this.boecvpmbdajixnaqvip.equals(var2.artworkKey())) {
         int var7 = Math.min(this.bkfzetitsozoqfspelq, this.bqpepscgohgclavbpue);
         int var8 = (this.bkfzetitsozoqfspelq - var7) / 2;
         int var9 = (this.bqpepscgohgclavbpue - var7) / 2;
         var1.method_25293(
            class_10799.field_56883,
            bgvuogtvfdcvtusolwt,
            var4,
            var5,
            var8,
            var9,
            var6,
            var6,
            var7,
            var7,
            this.bkfzetitsozoqfspelq,
            this.bqpepscgohgclavbpue,
            -1
         );
      } else {
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var4, var5, var6, var6, 8, -15790829);
      }
   }

   public void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, int var3, int var4, int var5, int var6) {
      boolean var7 = this.besqonaducrwomzopbm.bzasaihdbjxonxhsoky("Vinyl");
      int var8 = var7 ? 300 : 300;
      int var9 = var7 ? 110 : 88;
      float var10 = bzymntlblsnqldtneim.benumylyzzmtucdkghr((float)this.bcatejwvwqdfwksuckk.bhjfvyxsgudcgswdbor(), var8, var9, var5, var6);
      bzjuateqznocofsxwpv.bfxqezogxjgsojjjzvw var11 = this.bshnabkupoallplhjrb.bmazwgvaeunimdqtjsq();
      boolean var12 = this.blnkycjhotsdbmeggss() && var11.status() == bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.READY;
      String var13 = var12 ? bduerghvnfxovuowvek(var11.title(), "Unknown track") : "Not playing";
      String var14 = var12 ? bduerghvnfxovuowvek(var11.artist(), "Unknown artist") : "";
      long var15 = var12 ? var11.positionMillis() : 0L;
      long var17 = var12 ? var11.durationMillis() : 0L;
      Matrix3x2fStack var19 = var1.method_51448();
      var19.pushMatrix();

      try {
         var19.translate(var3 + var5 * 0.5F, var4 + var6 * 0.5F);
         var19.scale(var10, var10);
         if (var7) {
            this.bkctflqpmnptkckehdv(var1, var11, var12, var13, var14, var15, var17, -var8 / 2, -var9 / 2, 0.0, false, false, this.blpbvqqjvvqibufzvla);
         } else {
            this.bkctflqpmnptkckehdv(var1, var11, var12, var13, var14, var15, var17, -var8 / 2, -var9 / 2, this.blpbvqqjvvqibufzvla);
         }
      } finally {
         var19.popMatrix();
      }
   }

   private int bljwaugilrrbshnzmoe() {
      return this.boevohugmxhujkcmsbx.bzasaihdbjxonxhsoky("Custom")
         ? bfxqezogxjgsojjjzvw(this.bcflqowdrnwgdhtilhn)
         : bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-15461611, bxlrbwggitbjmynjyzm.accent(), 0.045F);
   }

   private int bmwkkjymcxbshmfcyhb() {
      int var1 = this.bljwaugilrrbshnzmoe();
      double var2 = ((var1 >>> 16 & 0xFF) * 0.2126 + (var1 >>> 8 & 0xFF) * 0.7152 + (var1 & 0xFF) * 0.0722) / 255.0;
      return var2 > 0.62 ? -15264741 : -593161;
   }

   private int bxabbzlzsxaskzketbv() {
      return bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(this.bljwaugilrrbshnzmoe(), (float)this.bmlgtwfzbxitnoeydgh.bhjfvyxsgudcgswdbor());
   }

   private void bkctflqpmnptkckehdv(class_332 var1, int var2, int var3, boolean var4) {
      this.bjhwfrqciyekwmhnwan
         .bkctflqpmnptkckehdv(this.bobmqnkeuqzsnwxdnzn.beicjxixzdhgixagorv(), var4, System.nanoTime(), this.bffmcoqoozeupwmcgfu.bhjfvyxsgudcgswdbor());

      for (int var5 = 0; var5 < 5; var5++) {
         double var6 = var5 / 4.0;
         int var8 = 2 + (int)Math.round(this.bjhwfrqciyekwmhnwan.bxjhsnyjtpyjapqaewa(var6) * 10.0);
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(
            var1,
            var2 + var5 * 3,
            var3 - var8 / 2,
            2,
            var8,
            1,
            this.bkctflqpmnptkckehdv(
               var6, this.bgbrbefofxvgwwxhsud, var4 && this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk() && this.bbljzsxufdgkgdyoxeo.bmwcsftxhkayxvxszyk()
            )
         );
      }
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1,
      bzjuateqznocofsxwpv.bfxqezogxjgsojjjzvw var2,
      boolean var3,
      String var4,
      String var5,
      long var6,
      long var8,
      int var10,
      int var11,
      double var12,
      boolean var14,
      boolean var15,
      bclvscjiupdqljjgubw var16
   ) {
      int var17 = var10 + 66;
      short var18 = 234;
      int var19 = var10 + 111;
      short var20 = 176;
      int var21 = this.bxabbzlzsxaskzketbv();
      int var22 = this.bmwkkjymcxbshmfcyhb();
      if (!com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.buqnhhqfbobpqigaewe()) {
         bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var1, var17, var11 + 5, var18, 61, 5, 889192448);
      }

      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var17, var11 + 5, var18, 61, 5, var21);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var17, var11 + 74, var18, 31, 5, var21);
      var16.bkctflqpmnptkckehdv(var1, var4, 15.0F, var19, var11 + 5, var20, 33, var22, var14);
      if (!var5.isEmpty()) {
         var16.benumylyzzmtucdkghr(
            var1, var5, 11.0F, var19, var11 + 34, var20, 29, bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var22, this.bljwaugilrrbshnzmoe(), 0.18F), var14
         );
      }

      String var23 = bpoprtrqzpqessmnhjs(var6);
      int var24 = var16.bkctflqpmnptkckehdv(var1, var23, bpoprtrqzpqessmnhjs(Math.max(var6, var8)), 10.0F, var19, var11 + 79, var22, false);
      int var25 = var19 + var24 + 12;
      int var26 = Math.max(1, var10 + 300 - 12 - var25);
      if (this.bjnnodveusdnnzpdkxk.bmwcsftxhkayxvxszyk()) {
         this.bkctflqpmnptkckehdv(var1, var25, var11 + 80, var26, 17, var12, var3 && var2.playing(), var15, false);
      } else if (this.bydiwzbnwnywoiomcfa.bmwcsftxhkayxvxszyk()) {
         this.bkctflqpmnptkckehdv(var1, var25, var11 + 88, var26, var8 > 0L ? Math.max(0.0, Math.min(1.0, (double)var6 / var8)) : 0.0, var12, var15);
      }

      Matrix3x2fStack var27 = var1.method_51448();
      var27.pushMatrix();

      try {
         var27.translate(var10 + 51, var11 + 55);
         var27.rotate(
            (float)(var3 && this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk() && this.bsajxwspeozcaibckms.bmwcsftxhkayxvxszyk() ? this.brjoovpesiffnudsvjq : 0.0)
         );
         class_2960 var28 = this.bvbswqgmubitaecjwva.bmwcsftxhkayxvxszyk()
               && var3
               && this.bqafkejsnwkyedkqwtg
               && this.boecvpmbdajixnaqvip.equals(var2.artworkKey())
            ? brkyjuibjjlzouuwdcg
            : class_2960.method_60655("bulletclient", "textures/ui/music_record_black.png");
         var1.method_25293(class_10799.field_56883, var28, -50, -50, 0.0F, 0.0F, 100, 100, 512, 512, 512, 512, -1);
      } finally {
         var27.popMatrix();
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, int var4) {
      for (int var5 = -var3; var5 <= var3; var5++) {
         int var6 = (int)Math.sqrt(var3 * var3 - var5 * var5);
         var0.method_25294(var1 - var6, var2 + var5, var1 + var6 + 1, var2 + var5 + 1, var4);
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, int var2, int var3, int var4, int var5, double var6, boolean var8, boolean var9, boolean var10) {
      int var11 = Math.max(1, var4 / 5);
      boolean var12 = this.bzasedwqddpdqskjaia.bmwcsftxhkayxvxszyk()
         && !com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.buqnhhqfbobpqigaewe();
      if (!var10) {
         this.bjhwfrqciyekwmhnwan
            .bkctflqpmnptkckehdv(this.bobmqnkeuqzsnwxdnzn.beicjxixzdhgixagorv(), var8, System.nanoTime(), this.bffmcoqoozeupwmcgfu.bhjfvyxsgudcgswdbor());
      }

      for (int var13 = 0; var13 < var11; var13++) {
         double var14 = (double)var13 / Math.max(1, var11 - 1);
         double var16 = var10
            ? Math.min(1.0, (0.35 + 0.22 * Math.sin(var13 * 0.8)) * Math.sqrt(this.bffmcoqoozeupwmcgfu.bhjfvyxsgudcgswdbor()))
            : this.bjhwfrqciyekwmhnwan.bxjhsnyjtpyjapqaewa(var14);
         int var18 = 3 + (int)(var16 * (var5 - 3));
         int var19 = this.bkctflqpmnptkckehdv(var14, var6, var8 && var9);
         int var20 = var2 + var13 * 5;
         float var21 = var3 + bxjhfenqzeprzohqnlr.bunsbqrjerpffpbsjyq(var5, var18);
         int var22 = (int)Math.floor(var21);
         boolean var23 = var21 != var22;
         if (var23) {
            var1.method_51448().pushMatrix();
            var1.method_51448().translate(0.0F, var21 - var22);
         }

         try {
            if (!borvalxlozrjhuuxjgq.benumylyzzmtucdkghr(var1, var20, var22, var18, var19, var12)) {
               if (var12) {
                  bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var20 - 1, var22 - 1, 5, var18 + 2, 2, var19 & 16777215 | 536870912);
               }

               bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var20, var22, 3, var18, 1, var19);
            }
         } finally {
            if (var23) {
               var1.method_51448().popMatrix();
            }
         }
      }
   }

   private static class_1011 bkctflqpmnptkckehdv(class_1011 var0) {
      class_1011 var1 = new class_1011(class_1012.field_4997, 512, 512, false);

      try {
         int var2 = Math.min(var0.method_4307(), var0.method_4323());
         int var3 = (var0.method_4307() - var2) / 2;
         int var4 = (var0.method_4323() - var2) / 2;
         double var5 = 255.5;

         for (int var7 = 0; var7 < 512; var7++) {
            for (int var8 = 0; var8 < 512; var8++) {
               double var9 = (var8 - var5) / var5;
               double var11 = (var7 - var5) / var5;
               double var13 = Math.hypot(var9, var11);
               if (!(var13 >= 1.0) && !(var13 < 0.032)) {
                  int var15 = var0.method_61940(var3 + Math.min(var2 - 1, var8 * var2 / 512), var4 + Math.min(var2 - 1, var7 * var2 / 512));
                  double var16 = Math.max(0.0, Math.min(1.0, (var13 - 0.7) / 0.27));
                  double var18 = 0.025 * Math.sin(var13 * 290.0);
                  double var20 = 0.12 * Math.pow(Math.max(0.0, Math.cos(Math.atan2(var11, var9) + 0.6)), 20.0);
                  double var22 = 0.83 * (1.0 - var16);
                  double var24 = 11.0 + var18 * 255.0 + var20 * 255.0;
                  int var26 = (int)((var15 >>> 16 & 0xFF) * var22 + var24 * var16);
                  int var27 = (int)((var15 >>> 8 & 0xFF) * var22 + var24 * var16);
                  int var28 = (int)((var15 & 0xFF) * var22 + var24 * var16);
                  int var29 = (int)(Math.max(0.0, Math.min(1.0, (1.0 - var13) * var5 / 2.0)) * 255.0);
                  var1.method_61941(
                     var8,
                     var7,
                     var29 << 24 | Math.max(0, Math.min(255, var26)) << 16 | Math.max(0, Math.min(255, var27)) << 8 | Math.max(0, Math.min(255, var28))
                  );
               } else {
                  var1.method_61941(var8, var7, 0);
               }
            }
         }

         return var1;
      } catch (RuntimeException var30) {
         var1.close();
         throw var30;
      }
   }

   private static void benumylyzzmtucdkghr(class_1011 var0) {
      int var1 = Math.min(var0.method_4307(), var0.method_4323());
      int var2 = (var0.method_4307() - var1) / 2;
      int var3 = (var0.method_4323() - var1) / 2;
      double var4 = var1 * 0.16;

      for (int var6 = 0; var6 < var1; var6++) {
         for (int var7 = 0; var7 < var1; var7++) {
            double var8 = Math.max(0.0, Math.abs(var7 - (var1 - 1) * 0.5) - (var1 * 0.5 - var4));
            double var10 = Math.max(0.0, Math.abs(var6 - (var1 - 1) * 0.5) - (var1 * 0.5 - var4));
            double var12 = Math.max(0.0, Math.min(1.0, (var4 - Math.hypot(var8, var10)) / 1.5));
            int var14 = var0.method_61940(var2 + var7, var3 + var6);
            var0.method_61941(var2 + var7, var3 + var6, (int)((var14 >>> 24) * var12) << 24 | var14 & 16777215);
         }
      }
   }

   private double bsxpjigvdpogcwoeawd(boolean var1) {
      long var2 = System.nanoTime();
      double var4 = this.bdxjjmpwknaxqfoopvs == 0L ? 0.0 : Math.max(0.0, Math.min(0.1, (var2 - this.bdxjjmpwknaxqfoopvs) / 1.0E9));
      this.bdxjjmpwknaxqfoopvs = var2;
      if (this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk() && var1) {
         this.bgbrbefofxvgwwxhsud = (this.bgbrbefofxvgwwxhsud + var4 * this.blzxechzhomtvlelswb.bhjfvyxsgudcgswdbor() * 0.7) % (Math.PI * 2);
         if (this.bsajxwspeozcaibckms.bmwcsftxhkayxvxszyk()) {
            this.brjoovpesiffnudsvjq = (this.brjoovpesiffnudsvjq + var4 * this.bhxfyujvczlnfxoysew.bhjfvyxsgudcgswdbor() * Math.PI / 30.0) % (Math.PI * 2);
         }
      }

      return this.boqtfqlrighdpoolvtl.bmwcsftxhkayxvxszyk() ? this.bgbrbefofxvgwwxhsud : 0.0;
   }

   private int bkctflqpmnptkckehdv(double var1, double var3, boolean var5) {
      double var6 = Math.max(0.0, Math.min(1.0, var1));
      int var8;
      if (this.bwnuaxseuvicmyyyahi.bzasaihdbjxonxhsoky("Theme")) {
         var8 = bxlrbwggitbjmynjyzm.accent();
      } else if (this.bwnuaxseuvicmyyyahi.bzasaihdbjxonxhsoky("Rainbow")) {
         float var9 = (float)((var6 * 0.75 + (var5 ? var3 / (Math.PI * 2) : 0.0)) % 1.0);
         var8 = Color.HSBtoRGB(var9, 0.58F, 0.95F);
      } else {
         var8 = bfxqezogxjgsojjjzvw(this.bdrqbcxnzqqoftwrjlk);
         if (this.bwnuaxseuvicmyyyahi.bzasaihdbjxonxhsoky("Gradient")) {
            var8 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var8, bfxqezogxjgsojjjzvw(this.bqyxqsgbvkwbcwsuozk), (float)var6);
         }
      }

      if (var5) {
         double var13 = -0.3 + 1.6 * var3 / (Math.PI * 2);
         double var11 = Math.max(0.0, 1.0 - Math.abs(var6 - var13) / 0.24);
         var8 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var8, -1, (float)(var11 * var11 * 0.2));
      }

      return var8;
   }

   private static int bfxqezogxjgsojjjzvw(com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var0) {
      return 0xFF000000
         | Math.round(var0.bpvqghyyqcbnbqxnzhb() * 255.0F) << 16
         | Math.round(var0.bdbvqfgrrnlykvtdejv() * 255.0F) << 8
         | Math.round(var0.bceshbgawqaxmizvrdy() * 255.0F);
   }

   private void bkctflqpmnptkckehdv(class_332 var1, int var2, int var3, int var4, double var5, double var7, boolean var9) {
      int var10 = (int)Math.round(var4 * var5);
      if (this.bzasedwqddpdqskjaia.bmwcsftxhkayxvxszyk()
         && !com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.buqnhhqfbobpqigaewe()
         && var10 > 0) {
         int var11 = this.bkctflqpmnptkckehdv(var5 * 0.5, var7, var9);
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var2 - 1, var3 - 1, var10 + 2, 6, 2, var11 & 16777215 | 536870912);
      }

      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var2, var3, var4, 4, 1, 620756991);
      if (var10 > 0) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var2, var3 + 1, 1, 2, this.bkctflqpmnptkckehdv(0.0, var7, var9));
         if (var10 != 1) {
            int var17 = var10 - 2;
            int var12 = Math.min(32, var17);

            for (int var13 = 0; var13 < var12; var13++) {
               int var14 = 1 + var17 * var13 / var12;
               int var15 = 1 + var17 * (var13 + 1) / var12;
               int var16 = this.bkctflqpmnptkckehdv((var14 + var15) * 0.5 / var4, var7, var9);
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var2 + var14, var3, var15 - var14, 4, var16);
            }

            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var2 + var10 - 1, var3 + 1, 1, 2, this.bkctflqpmnptkckehdv((var10 - 1.0) / var4, var7, var9));
         }
      }
   }

   private void bkctflqpmnptkckehdv(bzjuateqznocofsxwpv.bfxqezogxjgsojjjzvw var1) {
      if (!this.bvbswqgmubitaecjwva.bmwcsftxhkayxvxszyk()
         || var1.status() != bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.READY
         || var1.artworkKey().isEmpty()
         || var1.artworkBase64().isEmpty()) {
         this.bcgqldqizlbcpnxcuvv();
      } else if (!this.boecvpmbdajixnaqvip.equals(var1.artworkKey()) && this.bxlmatrogqhhngijwkl.method_1531() != null) {
         this.bcgqldqizlbcpnxcuvv();
         this.boecvpmbdajixnaqvip = var1.artworkKey();
         long var2 = ++this.bncjklylkvrzdjhujci;
         String var4 = var1.artworkBase64();
         CompletableFuture.runAsync(() -> {
            class_1011 var4x = btbcbyfsotqsqmllqba(var4);
            if (var4x != null) {
               class_1011 var5 = null;

               try {
                  var5 = bkctflqpmnptkckehdv(var4x);
                  benumylyzzmtucdkghr(var4x);
                  this.bxlmatrogqhhngijwkl.execute(() -> this.bkctflqpmnptkckehdv(var2, var4x, var5));
               } catch (RuntimeException var7) {
                  var4x.close();
                  if (var5 != null) {
                     var5.close();
                  }
               }
            }
         });
      }
   }

   private void bkctflqpmnptkckehdv(long var1, class_1011 var3, class_1011 var4) {
      if (this.blnkycjhotsdbmeggss() && var1 == this.bncjklylkvrzdjhujci && this.bxlmatrogqhhngijwkl.method_1531() != null) {
         bylqppvrivjcegolaag.bkctflqpmnptkckehdv var5 = null;
         bylqppvrivjcegolaag.bkctflqpmnptkckehdv var6 = null;
         boolean var7 = false;

         try {
            int var8 = var3.method_4307();
            int var9 = var3.method_4323();
            var6 = new bylqppvrivjcegolaag.bkctflqpmnptkckehdv(() -> "bullet music vinyl", var4);
            var5 = new bylqppvrivjcegolaag.bkctflqpmnptkckehdv(() -> "bullet music artwork", var3);
            var6.bwnlnkfzvtbghbfkgfd();
            var5.bwnlnkfzvtbghbfkgfd();
            this.bxlmatrogqhhngijwkl.method_1531().method_4616(bgvuogtvfdcvtusolwt, var5);
            var7 = true;
            this.bxlmatrogqhhngijwkl.method_1531().method_4616(brkyjuibjjlzouuwdcg, var6);
            this.bqafkejsnwkyedkqwtg = true;
            this.bkfzetitsozoqfspelq = var8;
            this.bqpepscgohgclavbpue = var9;
            this.bawkvffzrjkkxprlscx = true;
         } catch (RuntimeException var10) {
            if (this.bqafkejsnwkyedkqwtg) {
               this.bxlmatrogqhhngijwkl.method_1531().method_4615(brkyjuibjjlzouuwdcg);
            } else if (var6 != null) {
               var6.close();
            } else {
               var4.close();
            }

            this.bqafkejsnwkyedkqwtg = false;
            if (var7) {
               this.bxlmatrogqhhngijwkl.method_1531().method_4615(bgvuogtvfdcvtusolwt);
            } else if (var5 != null) {
               var5.close();
            } else {
               var3.close();
            }
         }
      } else {
         var3.close();
         var4.close();
      }
   }

   private void bcgqldqizlbcpnxcuvv() {
      if (!this.boecvpmbdajixnaqvip.isEmpty() || this.bawkvffzrjkkxprlscx || this.bqafkejsnwkyedkqwtg) {
         this.bncjklylkvrzdjhujci++;
         this.boecvpmbdajixnaqvip = "";
         if (this.bawkvffzrjkkxprlscx && this.bxlmatrogqhhngijwkl.method_1531() != null) {
            this.bxlmatrogqhhngijwkl.method_1531().method_4615(bgvuogtvfdcvtusolwt);
         }

         if (this.bqafkejsnwkyedkqwtg && this.bxlmatrogqhhngijwkl.method_1531() != null) {
            this.bxlmatrogqhhngijwkl.method_1531().method_4615(brkyjuibjjlzouuwdcg);
         }

         this.bawkvffzrjkkxprlscx = false;
         this.bqafkejsnwkyedkqwtg = false;
         this.bkfzetitsozoqfspelq = this.bqpepscgohgclavbpue = 0;
      }
   }

   private static class_1011 btbcbyfsotqsqmllqba(String var0) {
      class_1011 var1 = null;

      try {
         if (var0.length() > 1400000) {
            return null;
         } else {
            byte[] var2 = Base64.getDecoder().decode(var0);
            if (var2.length != 0 && var2.length <= 1048576) {
               MemoryCacheImageInputStream var3 = new MemoryCacheImageInputStream(new ByteArrayInputStream(var2));

               Object var23;
               label178: {
                  Object var8;
                  label177: {
                     Object var11;
                     label176: {
                        class_1011 var28;
                        try {
                           Iterator var4 = ImageIO.getImageReaders(var3);
                           if (!var4.hasNext()) {
                              var23 = null;
                              break label178;
                           }

                           ImageReader var5 = (ImageReader)var4.next();

                           try {
                              label172: {
                                 var5.setInput(var3, true, true);
                                 int var6 = var5.getWidth(0);
                                 int var7 = var5.getHeight(0);
                                 if (var6 >= 1 && var7 >= 1 && var6 <= 2048 && var7 <= 2048) {
                                    ImageReadParam var26 = var5.getDefaultReadParam();
                                    int var9 = Math.max(1, (Math.max(var6, var7) + 512 - 1) / 512);
                                    var26.setSourceSubsampling(var9, var9, 0, 0);
                                    BufferedImage var10 = var5.read(0, var26);
                                    var6 = var10.getWidth();
                                    var7 = var10.getHeight();
                                    if (var6 >= 1 && var7 >= 1 && var6 <= 512 && var7 <= 512) {
                                       int[] var27 = var10.getRGB(0, 0, var6, var7, null, 0, var6);
                                       var10.flush();
                                       var1 = new class_1011(class_1012.field_4997, var6, var7, false);

                                       for (int var12 = 0; var12 < var7; var12++) {
                                          for (int var13 = 0; var13 < var6; var13++) {
                                             var1.method_61941(var13, var12, var27[var12 * var6 + var13]);
                                          }
                                       }

                                       var28 = var1;
                                       break label172;
                                    }

                                    var11 = null;
                                    break label176;
                                 }

                                 var8 = null;
                                 break label177;
                              }
                           } finally {
                              var5.dispose();
                           }
                        } catch (Throwable var21) {
                           try {
                              var3.close();
                           } catch (Throwable var19) {
                              var21.addSuppressed(var19);
                           }

                           throw var21;
                        }

                        var3.close();
                        return var28;
                     }

                     var3.close();
                     return (class_1011)var11;
                  }

                  var3.close();
                  return (class_1011)var8;
               }

               var3.close();
               return (class_1011)var23;
            } else {
               return null;
            }
         }
      } catch (Exception var22) {
         if (var1 != null) {
            var1.close();
         }

         return null;
      }
   }

   private static String bduerghvnfxovuowvek(String var0, String var1) {
      if (var0 == null) {
         return var1;
      } else {
         String var2 = bwmnolrenpzcersbmeh.matcher(var0).replaceAll(" ").strip();
         if (var2.isEmpty()) {
            return var1;
         } else {
            return var2.length() > 256 ? var2.substring(0, var2.offsetByCodePoints(0, Math.min(256, var2.codePointCount(0, var2.length())))) : var2;
         }
      }
   }

   private static String bpoprtrqzpqessmnhjs(long var0) {
      long var2 = Math.max(0L, var0 / 1000L);
      long var4 = var2 / 3600L;
      if (var4 > 99L) {
         return "99h+";
      } else {
         String var6 = bdfnjbzvbabjyfsolbg(var2 / 60L % 60L) + ":" + bdfnjbzvbabjyfsolbg(var2 % 60L);
         return var4 == 0L ? var6 : var4 + ":" + var6;
      }
   }

   private static String bdfnjbzvbabjyfsolbg(long var0) {
      return var0 < 10L ? "0" + var0 : Long.toString(var0);
   }

   private static String beheuaxlkpyhciqcmqx(long var0) {
      String var2 = bpoprtrqzpqessmnhjs(var0);
      return var2.length() == 5 && var2.charAt(0) == '0' ? var2.substring(1) : var2;
   }

   private static String bkctflqpmnptkckehdv(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx var0) {
      return switch (var0) {
         case CONNECTING -> "Connecting to Spotify";
         case UNSUPPORTED -> "Spotify sync unavailable";
         case ERROR -> "Spotify connection interrupted";
         default -> "No Spotify session";
      };
   }

   private static String benumylyzzmtucdkghr(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx var0) {
      return switch (var0) {
         case UNSUPPORTED -> "Requires Windows desktop Spotify";
         case ERROR -> "Check the desktop app";
         default -> "Open Spotify and start a song";
      };
   }

   private static final class bkctflqpmnptkckehdv extends class_1043 {
      bkctflqpmnptkckehdv(Supplier<String> var1, class_1011 var2) {
         super(var1, var2);
      }

      void bwnlnkfzvtbghbfkgfd() {
         this.field_63613 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
      }
   }
}
