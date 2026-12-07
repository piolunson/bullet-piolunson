package com.bulletclient.client.module.modules.player;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import com.bulletclient.client.mixin.MultiPlayerGameModeAccessor;
import com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya;
import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.util.baoaaiqfpbwpslyxaui;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bceidagvmxdbokscogo;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bgkpnddqulluguzvmfg;
import com.bulletclient.client.util.blmdkfjrigjwuxylszp;
import com.bulletclient.client.util.bmptaypabtwkqrzonfw;
import com.bulletclient.client.util.bmqmfqogakvudmvtccj;
import com.bulletclient.client.util.bpoprtrqzpqessmnhjs;
import com.bulletclient.client.util.brdfxyarnwqpfjhpsor;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.bspfiunjeqnhgfxjgaj;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2346;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_304;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_9779;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import net.minecraft.class_3959.class_3960;
import org.lwjgl.glfw.GLFW;

public final class benumylyzzmtucdkghr extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements bwyxqucrouvbvtureoc {
   private static benumylyzzmtucdkghr bnefwojwoalfjlxaqfp;
   private static final int bkomcdiijasbnknbqhy = 256;
   private static final int bpzoryawctzredhxjav = 384;
   private static final int bslgzlgyrgmmtucscgw = 4096;
   private static final int bkzyydvrayigkxxpmye = 384;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bdajrxduwyyoarfgjoc = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Selection", "Size", "Size", "Corners")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxwtqrzqzmnzmddcbfm = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Width", 20.0, 1.0, 64.0, true),
      () -> this.bdajrxduwyyoarfgjoc.bzasaihdbjxonxhsoky("Size")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bljtwdmqdsoyvhoqbcl = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Length", 20.0, 1.0, 64.0, true),
      () -> this.bdajrxduwyyoarfgjoc.bzasaihdbjxonxhsoky("Size")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcsrmpxxtpyisfksrpx = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Depth", 6.0, 1.0, 64.0, true), () -> this.bdajrxduwyyoarfgjoc.bzasaihdbjxonxhsoky("Size")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvljgezflvutcrpysbb = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Durability Reserve", 10.0, 1.0, 100.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btbytmgikwwmduzbuxz = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Confirmation Timeout", 5.0, 2.0, 15.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blqkswayuneldllilho = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Require Correct Tool", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btkxacyunpptkleuaii = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Progress HUD", true)
   );
   private final baoaaiqfpbwpslyxaui butudinxkuxzqvxbwnf = new baoaaiqfpbwpslyxaui();
   private final bspfiunjeqnhgfxjgaj bzzoeerrdfjekejfcga = new bspfiunjeqnhgfxjgaj();
   private final brdfxyarnwqpfjhpsor buxyhhmmzmfqcodthuk = new brdfxyarnwqpfjhpsor();
   private bpoprtrqzpqessmnhjs bkjjcbtoyqtuzbwkgmj;
   private long bgkhvyhsblzxbappojw = Long.MIN_VALUE;
   private bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv bfxnizxmyelaloolrtf;
   private bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv bigeyguqhbeihsrcmgx;
   private Object bfmcnzdyhzvlaxjusne;
   private Object bvjrtqgejivnbjrpkpu;
   private Object bxdhqoolikesczebamq;
   private class_2350 bofdtrultrmmekejkus;
   private class_2338 bsojrrbniiodqrhujcx;
   private class_2338 blgskgcdxlonzzwjxda;
   private long bokvzfcgtsbcsmpmqvs = -1L;
   private long btwdjjlafqsjdmaxmyt = -1L;
   private class_2680 btplcouibdvppanvgvp;
   private class_243 bagpzunnytrytsxhbjc;
   private List<bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw> bvlkcgwtvzrfxwaxgyg = List.of();
   private int bsaxkofqshczuyzruvm;
   private int bcujlbbulzjajrfjfrg;
   private int behodgqoghcqneolwuu;
   private int bhyjbvmdbusyktsroac = -1;
   private int bqkrlyqsgycdcqrmjej;
   private long bjylzbqsruucfhaacxb;
   private long bygscvvqdvkdrpvisjt = -1L;
   private long bvzwrmmocjqkzvtkamn;
   private long bxwjonqrxuyhnojbivi;
   private int bnibnuunjlmohkmqtos = Integer.MIN_VALUE;
   private boolean bkxkkxhkobjpspoibhm = true;
   private boolean bdxinwybfyfbaleqpqo;
   private boolean bbaoiyldukhklcpefaj;
   private boolean bwvacozfrwchouqtmog;
   private boolean breshadrkavbnylmute;
   private boolean byavwbmhuiiylrdnfzx;
   private float bigdnalreacoiwlscjd;
   private float bmskmittxzsnjnhgczz;
   private double bizitkxccbntutjzeqw = Double.POSITIVE_INFINITY;
   private String bnfiksxhvqhbkefhdec = "Set a finite volume, then Start";
   private String bpxwjngpcajdkxpqbvj = "";

   public benumylyzzmtucdkghr() {
      super(
         "AutoMine",
         "Excavates a finite selected box with native mining and safe local walking",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      bnefwojwoalfjlxaqfp = this;
      bdouxrpiozhfqfxdiem.benumylyzzmtucdkghr(this);
   }

   public static benumylyzzmtucdkghr bujwarymikkdnbxvqdb() {
      return bnefwojwoalfjlxaqfp;
   }

   public boolean bpqqekgcizmwugbjhgx() {
      return this.butudinxkuxzqvxbwnf.bjqlglmjxmipccyptea();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      bgkpnddqulluguzvmfg var1 = this.butudinxkuxzqvxbwnf.volume();
      return var1 == null
         ? this.bnfiksxhvqhbkefhdec
         : this.bnfiksxhvqhbkefhdec
            + " | "
            + this.butudinxkuxzqvxbwnf.clearCount()
            + "/"
            + var1.size()
            + " clear, "
            + this.butudinxkuxzqvxbwnf.bsaqcvdgjtslhfsssva()
            + " confirmed mined";
   }

   @Override
   public String bzmveneirjkmrmmpmil() {
      return this.butudinxkuxzqvxbwnf.bjqlglmjxmipccyptea()
         ? "Running"
         : (this.butudinxkuxzqvxbwnf.bqybozcuszyocnyyfbz() == baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.PAUSED ? "Paused" : "Ready");
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bnfiksxhvqhbkefhdec = "Use Start to begin; enabling alone does not mine";
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bhuxhnxxrbwerwqeisb();
   }

   public void bhctymjylusmavgcksv() {
      this.btaykxshdwqketntxcm(true);
   }

   public void bouerdkdjcnxaeztmjy() {
      this.btaykxshdwqketntxcm(false);
   }

   public void bvqxuoxxvxvoisjcjwt() {
      this.bhuxhnxxrbwerwqeisb();
      this.bfxnizxmyelaloolrtf = this.bigeyguqhbeihsrcmgx = null;
      this.bfmcnzdyhzvlaxjusne = this.bvjrtqgejivnbjrpkpu = this.bxdhqoolikesczebamq = null;
      this.bnfiksxhvqhbkefhdec = "Selection cleared";
   }

   private void btaykxshdwqketntxcm(boolean var1) {
      if (!this.brqsyqwyflxoznryvxc()) {
         this.busbuyzahblgicbusjp("Join a world before selecting a corner");
      } else {
         this.bahraerkqpwqtvjctou();
         this.bhuxhnxxrbwerwqeisb();
         class_2338 var2 = this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3965 var3
               && var3.method_17783() == class_240.field_1332
               && this.bxlmatrogqhhngijwkl.field_1724.method_56093(var3.method_17777(), 0.0)
            ? var3.method_17777()
            : this.bxlmatrogqhhngijwkl.field_1724.method_24515();
         bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv var5 = bzmjafghqhyoewxwcdt(var2);
         if (var1) {
            this.bfxnizxmyelaloolrtf = var5;
            this.bofdtrultrmmekejkus = this.bxlmatrogqhhngijwkl.field_1724.method_5735();
         } else {
            this.bigeyguqhbeihsrcmgx = var5;
         }

         this.bfmcnzdyhzvlaxjusne = this.bxlmatrogqhhngijwkl.field_1687;
         this.bvjrtqgejivnbjrpkpu = this.bxlmatrogqhhngijwkl.field_1724;
         this.bxdhqoolikesczebamq = this.connection();
         this.bnfiksxhvqhbkefhdec = (var1 ? "Corner A" : "Corner B") + ": " + var2.method_10263() + ", " + var2.method_10264() + ", " + var2.method_10260();
         this.busbuyzahblgicbusjp(this.bnfiksxhvqhbkefhdec);
      }
   }

   public void bvvyqgfjbqncfbsiakk() {
      if (!this.brqsyqwyflxoznryvxc()) {
         this.busbuyzahblgicbusjp("Join a world before starting");
      } else {
         this.bahraerkqpwqtvjctou();
         this.bcofwkjiyhmbrmuwtgj();
         if (this.butudinxkuxzqvxbwnf.bjsuaqwzevzqfyxvrsf() != null) {
            this.bnfiksxhvqhbkefhdec = "Waiting for the original block receipt; predicted air cannot start a new job";
            this.busbuyzahblgicbusjp(this.bnfiksxhvqhbkefhdec);
         } else {
            if (!this.blnkycjhotsdbmeggss()) {
               this.setEnabled(true);
            }

            if (this.blnkycjhotsdbmeggss()) {
               if (!bmqmfqogakvudmvtccj.bqyxddazzmwxujpdztu(this)) {
                  this.busbuyzahblgicbusjp("Another DonutSMP job owns the controls");
               } else {
                  try {
                     if (this.butudinxkuxzqvxbwnf.bqybozcuszyocnyyfbz() == baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.PAUSED
                        && this.butudinxkuxzqvxbwnf.matches(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, this.connection())
                        && this.bqkrlyqsgycdcqrmjej == this.brapemlcxwnzdlxzbud()) {
                        this.bamtmvddbdcklrkyyig();
                        this.butudinxkuxzqvxbwnf
                           .bqvfnbleutdmpguxhqn(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, this.connection());
                     } else {
                        this.bamtmvddbdcklrkyyig();
                        if (this.bfxnizxmyelaloolrtf == null) {
                           class_2338 var1 = this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3965 var2
                                 && var2.method_17783() == class_240.field_1332
                                 && this.bxlmatrogqhhngijwkl.field_1724.method_56093(var2.method_17777(), 0.0)
                              ? var2.method_17777()
                              : this.bxlmatrogqhhngijwkl.field_1724.method_24515().method_10093(this.bxlmatrogqhhngijwkl.field_1724.method_5735());
                           this.bfxnizxmyelaloolrtf = bzmjafghqhyoewxwcdt(var1);
                           this.bofdtrultrmmekejkus = this.bxlmatrogqhhngijwkl.field_1724.method_5735();
                           this.bfmcnzdyhzvlaxjusne = this.bxlmatrogqhhngijwkl.field_1687;
                           this.bvjrtqgejivnbjrpkpu = this.bxlmatrogqhhngijwkl.field_1724;
                           this.bxdhqoolikesczebamq = this.connection();
                        }

                        bgkpnddqulluguzvmfg var5 = this.bdajrxduwyyoarfgjoc.bzasaihdbjxonxhsoky("Corners")
                           ? bgkpnddqulluguzvmfg.corners(
                              this.bfxnizxmyelaloolrtf,
                              this.bigeyguqhbeihsrcmgx,
                              this.bxlmatrogqhhngijwkl.field_1687.method_31607(),
                              this.bxlmatrogqhhngijwkl.field_1687.method_31600()
                           )
                           : bgkpnddqulluguzvmfg.size(
                              this.bfxnizxmyelaloolrtf,
                              this.bxwtqrzqzmnzmddcbfm.bgchnprwtirmjdwzuhn(),
                              this.bcsrmpxxtpyisfksrpx.bgchnprwtirmjdwzuhn(),
                              this.bljtwdmqdsoyvhoqbcl.bgchnprwtirmjdwzuhn(),
                              this.bofdtrultrmmekejkus.method_10148(),
                              this.bofdtrultrmmekejkus.method_10165(),
                              this.bxlmatrogqhhngijwkl.field_1687.method_31607(),
                              this.bxlmatrogqhhngijwkl.field_1687.method_31600()
                           );
                        this.butudinxkuxzqvxbwnf
                           .bkctflqpmnptkckehdv(var5, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, this.connection());
                     }

                     this.bqkrlyqsgycdcqrmjej = this.brapemlcxwnzdlxzbud();
                     this.bhyjbvmdbusyktsroac = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
                     this.bkxkkxhkobjpspoibhm = true;
                     this.bcujlbbulzjajrfjfrg = 0;
                     this.bdxinwybfyfbaleqpqo = false;
                     this.bbaoiyldukhklcpefaj = false;
                     this.behodgqoghcqneolwuu = 0;
                     this.bwvacozfrwchouqtmog = false;
                     this.byavwbmhuiiylrdnfzx = false;
                     this.bnibnuunjlmohkmqtos = Integer.MIN_VALUE;
                     this.bnfiksxhvqhbkefhdec = "Close the menu to start";
                  } catch (IllegalArgumentException var4) {
                     this.butudinxkuxzqvxbwnf.bemrxpztnfflzmwnnsx(var4.getMessage());
                     bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
                     this.bnfiksxhvqhbkefhdec = var4.getMessage();
                     this.busbuyzahblgicbusjp(this.bnfiksxhvqhbkefhdec);
                  }
               }
            }
         }
      }
   }

   public void btbtzivbzvkhofwcpyp() {
      this.bagrdiehfoleyifnkvk("Paused by user");
   }

   public void bhuxhnxxrbwerwqeisb() {
      this.butudinxkuxzqvxbwnf.bemrxpztnfflzmwnnsx("Stopped");
      this.bamtmvddbdcklrkyyig();
      bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
      this.bnfiksxhvqhbkefhdec = "Stopped";
      this.byavwbmhuiiylrdnfzx = false;
   }

   private void bagrdiehfoleyifnkvk(String var1) {
      this.butudinxkuxzqvxbwnf.bagrdiehfoleyifnkvk(var1);
      this.bamtmvddbdcklrkyyig();
      bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
      this.bnfiksxhvqhbkefhdec = var1;
      this.byavwbmhuiiylrdnfzx = false;
      this.busbuyzahblgicbusjp(var1);
   }

   public void bahraerkqpwqtvjctou() {
      if (this.bfmcnzdyhzvlaxjusne != null
         && (
            this.bfmcnzdyhzvlaxjusne != this.bxlmatrogqhhngijwkl.field_1687
               || this.bvjrtqgejivnbjrpkpu != this.bxlmatrogqhhngijwkl.field_1724
               || this.bxdhqoolikesczebamq != this.connection()
         )) {
         this.bamtmvddbdcklrkyyig();
         bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
         this.butudinxkuxzqvxbwnf.bpvzbdghigryjwcqbms("World changed; select the volume again");
         this.bkctflqpmnptkckehdv(this.blgskgcdxlonzzwjxda, this.btwdjjlafqsjdmaxmyt);
         this.blgskgcdxlonzzwjxda = null;
         this.btwdjjlafqsjdmaxmyt = -1L;
         this.bfxnizxmyelaloolrtf = this.bigeyguqhbeihsrcmgx = null;
         this.bfmcnzdyhzvlaxjusne = this.bvjrtqgejivnbjrpkpu = this.bxdhqoolikesczebamq = null;
         this.bnfiksxhvqhbkefhdec = this.butudinxkuxzqvxbwnf.reason();
         this.byavwbmhuiiylrdnfzx = false;
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bjylzbqsruucfhaacxb++;
      this.bahraerkqpwqtvjctou();
      this.bcofwkjiyhmbrmuwtgj();
      if (this.butudinxkuxzqvxbwnf.bjqlglmjxmipccyptea() && this.bgwurxvfycayhcshpjz()) {
         if (!this.byavwbmhuiiylrdnfzx
            || !(Math.abs(class_3532.method_15393(this.bxlmatrogqhhngijwkl.field_1724.method_36454() - this.bigdnalreacoiwlscjd)) > 0.001F)
               && !(Math.abs(this.bxlmatrogqhhngijwkl.field_1724.method_36455() - this.bmskmittxzsnjnhgczz) > 0.001F)) {
            if (this.bagpzunnytrytsxhbjc != null) {
               this.bmmkgxmjvlxlvmqsszn(this.bagpzunnytrytsxhbjc);
            }
         } else {
            this.bagrdiehfoleyifnkvk("Manual look took control");
         }
      }
   }

   private boolean bgwurxvfycayhcshpjz() {
      if (!this.blnkycjhotsdbmeggss()
         || !this.brqsyqwyflxoznryvxc()
         || !this.butudinxkuxzqvxbwnf.matches(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, this.connection())
         || !bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this)) {
         this.bagrdiehfoleyifnkvk("Job context or control ownership changed");
         return false;
      } else if (this.bxlmatrogqhhngijwkl.field_1755 != null) {
         if (this.bwvacozfrwchouqtmog) {
            this.bagrdiehfoleyifnkvk("Menu opened; use Start to resume");
         } else {
            this.bnfiksxhvqhbkefhdec = "Close the menu to start";
         }

         return false;
      } else if (!this.bxlmatrogqhhngijwkl.method_1569() || this.bxlmatrogqhhngijwkl.method_1493()) {
         this.bagrdiehfoleyifnkvk("Window focus or game pause changed");
         return false;
      } else if (!this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         || this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         || this.bxlmatrogqhhngijwkl.field_1724.method_68878()
         || !this.bxlmatrogqhhngijwkl.field_1724.method_31549().field_7476) {
         this.bagrdiehfoleyifnkvk("Survival mining is unavailable");
         return false;
      } else if (this.bqkrlyqsgycdcqrmjej != this.brapemlcxwnzdlxzbud()) {
         this.bagrdiehfoleyifnkvk("Selection settings changed; use Start to validate them");
         return false;
      } else if (this.bmjkgpfancnissrgujt()) {
         this.bagrdiehfoleyifnkvk("Manual input took control");
         return false;
      } else if (this.bhyjbvmdbusyktsroac >= 0 && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() != this.bhyjbvmdbusyktsroac) {
         this.bagrdiehfoleyifnkvk("Manual hotbar selection took control");
         return false;
      } else if (!this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && !bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()
         && (bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt() == null || !bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt().blnkycjhotsdbmeggss())) {
         if (this.bxlmatrogqhhngijwkl.field_1724.field_6235 > 0
            || bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
               this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
            )
            || bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
               this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012 - 1
            )
            || briqjsvflebwnawlima.active()
            || briqjsvflebwnawlima.bgemblwshnypeptdttb()
            || com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bluacvgjigfvupdhwhz()) {
            this.bagrdiehfoleyifnkvk("Combat or emergency actions took control");
            return false;
         } else if (!this.bxlmatrogqhhngijwkl.field_1724.method_5799()
            && !this.bxlmatrogqhhngijwkl.field_1724.method_5771()
            && !this.bxlmatrogqhhngijwkl.field_1724.method_5809()
            && !(this.bxlmatrogqhhngijwkl.field_1724.method_6032() <= 6.0F)) {
            if ((bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null || bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == this)
               && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null) {
               this.bwvacozfrwchouqtmog = true;
               return true;
            } else {
               this.bagrdiehfoleyifnkvk("Another rotation owner took control");
               return false;
            }
         } else {
            this.bagrdiehfoleyifnkvk("Unsafe player condition");
            return false;
         }
      } else {
         this.bagrdiehfoleyifnkvk("Another action needs the controls");
         return false;
      }
   }

   public boolean bzszyxyyfxuuqsfgisx() {
      if (this.butudinxkuxzqvxbwnf.bjqlglmjxmipccyptea() && this.bgwurxvfycayhcshpjz()) {
         if (this.bnibnuunjlmohkmqtos == this.bxlmatrogqhhngijwkl.field_1724.field_6012) {
            return true;
         } else {
            this.bnibnuunjlmohkmqtos = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
            if (this.butudinxkuxzqvxbwnf.bnkrafhupaudaanzeyg() != null) {
               this.bqjynjfrqunxljplgge();
               return true;
            } else if (this.bkxkkxhkobjpspoibhm) {
               this.boywqhgueiwfaisthrc(false);
               return true;
            } else if (this.bbaoiyldukhklcpefaj) {
               this.boywqhgueiwfaisthrc(true);
               return true;
            } else if (this.butudinxkuxzqvxbwnf.clearCount() == this.butudinxkuxzqvxbwnf.volume().size()) {
               this.bbaoiyldukhklcpefaj = true;
               this.behodgqoghcqneolwuu = 0;
               this.boywqhgueiwfaisthrc(true);
               return true;
            } else if (!this.bnqxqxmgdtyblkzjkng()) {
               this.bagrdiehfoleyifnkvk("No empty safety slot; free one inventory slot before resuming");
               return true;
            } else if (!this.bvlkcgwtvzrfxwaxgyg.isEmpty()) {
               this.bvoebiorruimjwumccw();
               return true;
            } else {
               List var1 = this.bslgmfjdgvqytkkjeqf();
               if (!this.bzzoeerrdfjekejfcga.complete()) {
                  this.bnfiksxhvqhbkefhdec = "Finding the next block; " + this.bzzoeerrdfjekejfcga.bwfozcxteqjqmwncisc() + " volume cells examined";
                  return true;
               } else if (var1.isEmpty()) {
                  this.bagrdiehfoleyifnkvk("Step aside from the last support block, then resume");
                  return true;
               } else {
                  for (bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv var3 : var1) {
                     class_2338 var4 = bkctflqpmnptkckehdv(var3);
                     class_2680 var5 = this.bhvdvppnlbjgaonttre(var4);
                     if (var5 == null) {
                        this.bagrdiehfoleyifnkvk("A selected chunk is no longer loaded");
                        return true;
                     }

                     if (var5.method_26215()) {
                        this.butudinxkuxzqvxbwnf.bhxqotgssmnhsolyerz(this.butudinxkuxzqvxbwnf.volume().index(var3), true);
                        this.bzzoeerrdfjekejfcga.bupjcdexpmkvgzzrtxp();
                        this.buxyhhmmzmfqcodthuk.bupjcdexpmkvgzzrtxp();
                     } else {
                        class_3965 var6 = this.benumylyzzmtucdkghr(var4, this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F));
                        if (var6 != null && this.bxlmatrogqhhngijwkl.field_1724.method_56093(var4, -0.15)) {
                           this.bkctflqpmnptkckehdv(var4, var5, var6);
                           return true;
                        }
                     }
                  }

                  if (!this.bzzoeerrdfjekejfcga.complete()) {
                     this.bnfiksxhvqhbkefhdec = "Refreshing candidates after observed block removal";
                     return true;
                  } else {
                     this.btaomodwytqnozbssan(var1);
                     return true;
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   private void boywqhgueiwfaisthrc(boolean var1) {
      int var2 = var1 ? this.behodgqoghcqneolwuu : this.bcujlbbulzjajrfjfrg;

      for (int var3 = 256; var2 < this.butudinxkuxzqvxbwnf.volume().size() && var3-- > 0; var2++) {
         class_2338 var4 = bkctflqpmnptkckehdv(this.butudinxkuxzqvxbwnf.volume().cell(var2));
         class_2680 var5 = this.bhvdvppnlbjgaonttre(var4);
         if (var5 == null) {
            this.bdxinwybfyfbaleqpqo = true;
         } else {
            if (!var5.method_26227().method_15769()) {
               this.bagrdiehfoleyifnkvk("Liquid inside the selected volume");
               return;
            }

            if (var5.method_31709()) {
               this.bagrdiehfoleyifnkvk("A protected block entity is inside the volume");
               return;
            }

            this.butudinxkuxzqvxbwnf.bhxqotgssmnhsolyerz(var2, var5.method_26215());
         }
      }

      if (var1) {
         this.behodgqoghcqneolwuu = var2;
      } else {
         this.bcujlbbulzjajrfjfrg = var2;
      }

      this.bnfiksxhvqhbkefhdec = (var1 ? "Rechecking " : "Inspecting ") + var2 + "/" + this.butudinxkuxzqvxbwnf.volume().size();
      if (var2 >= this.butudinxkuxzqvxbwnf.volume().size()) {
         if (this.bdxinwybfyfbaleqpqo) {
            this.bagrdiehfoleyifnkvk("Volume includes unloaded terrain; load it normally and resume");
         } else {
            if (var1 && this.butudinxkuxzqvxbwnf.complete()) {
               this.bamtmvddbdcklrkyyig();
               bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
               this.bnfiksxhvqhbkefhdec = "Volume clear; " + this.butudinxkuxzqvxbwnf.bsaqcvdgjtslhfsssva() + " blocks confirmed mined";
               this.busbuyzahblgicbusjp(this.bnfiksxhvqhbkefhdec);
            }

            this.bkxkkxhkobjpspoibhm = false;
            this.bbaoiyldukhklcpefaj = false;
            this.bnfiksxhvqhbkefhdec = this.butudinxkuxzqvxbwnf.bjqlglmjxmipccyptea() ? "Finding the next accessible block" : this.bnfiksxhvqhbkefhdec;
         }
      }
   }

   private List<bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv> bslgmfjdgvqytkkjeqf() {
      class_243 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
      if (!this.bzzoeerrdfjekejfcga
         .bkctflqpmnptkckehdv(this.butudinxkuxzqvxbwnf.volume(), this.butudinxkuxzqvxbwnf.clearCount(), var1.field_1352, var1.field_1351, var1.field_1350)) {
         this.bzzoeerrdfjekejfcga
            .benumylyzzmtucdkghr(this.butudinxkuxzqvxbwnf.volume(), this.butudinxkuxzqvxbwnf.clearCount(), var1.field_1352, var1.field_1351, var1.field_1350);
         this.buxyhhmmzmfqcodthuk.bupjcdexpmkvgzzrtxp();
      }

      this.bzzoeerrdfjekejfcga.bkctflqpmnptkckehdv(256, var1x -> {
         bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv var2 = this.butudinxkuxzqvxbwnf.volume().cell(var1x);
         return this.butudinxkuxzqvxbwnf.brnavjyuyalholsdzul(var1x) == var1x && !this.batqmzqcbmuzfjtbnmu(var2.x(), var2.y(), var2.z());
      });
      return this.bzzoeerrdfjekejfcga.beibzbwgmekyvtnvbma();
   }

   private void bkctflqpmnptkckehdv(class_2338 var1, class_2680 var2, class_3965 var3) {
      String var4 = this.bsxubcxqdnuuobulofm(var1, var2);
      if (var4 != null) {
         this.bagrdiehfoleyifnkvk(var4);
      } else {
         this.bagpzunnytrytsxhbjc = var3.method_17784();
         if (!bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this)) {
            this.bnfiksxhvqhbkefhdec = "Waiting for visible mining aim";
         } else {
            bpoprtrqzpqessmnhjs var5 = bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr(var1, this);
            if (var5.ready()) {
               this.bhyjbvmdbusyktsroac = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
               class_1799 var6 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
               if (var6.method_7963() && var6.method_7936() - var6.method_7919() <= this.bvljgezflvutcrpysbb.bgchnprwtirmjdwzuhn()) {
                  this.bagrdiehfoleyifnkvk("Tool durability reserve reached");
               } else if (this.blqkswayuneldllilho.bmwcsftxhkayxvxszyk() && var2.method_29291() && !var6.method_7951(var2)) {
                  this.bagrdiehfoleyifnkvk("Select a suitable tool or enable AutoTool");
               } else if (var2.method_26214(this.bxlmatrogqhhngijwkl.field_1687, var1) < 0.0F) {
                  this.bagrdiehfoleyifnkvk("An unbreakable block is inside the volume");
               } else {
                  class_3965 var7 = this.bvdpwmeksstpuskuqac(var1);
                  if (var7 == null) {
                     this.bnfiksxhvqhbkefhdec = "Aiming at the next block";
                  } else {
                     long var8 = bceidagvmxdbokscogo.bsxubcxqdnuuobulofm(this.bxlmatrogqhhngijwkl.field_1687, var1);
                     int var10 = this.butudinxkuxzqvxbwnf.volume().index(bzmjafghqhyoewxwcdt(var1));
                     if (!this.butudinxkuxzqvxbwnf.bkctflqpmnptkckehdv(var10, var8, this.bjylzbqsruucfhaacxb)) {
                        bceidagvmxdbokscogo.benumylyzzmtucdkghr(this.bxlmatrogqhhngijwkl.field_1687, var1, var8);
                        this.bagrdiehfoleyifnkvk("Unable to arm block confirmation");
                     } else {
                        this.bsojrrbniiodqrhujcx = var1.method_10062();
                        this.bokvzfcgtsbcsmpmqvs = var8;
                        this.btplcouibdvppanvgvp = var2;
                        this.bygscvvqdvkdrpvisjt = -1L;
                        double var11 = var2.method_26165(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1);
                        this.bvzwrmmocjqkzvtkamn = this.bjylzbqsruucfhaacxb
                           + (long)Math.min(2400.0, Math.max(200.0, var11 > 0.0 ? Math.ceil(1.0 / var11) + 100.0 : 400.0));
                        this.breshadrkavbnylmute = true;
                        if (!this.bxlmatrogqhhngijwkl.field_1761.method_2910(this.bsojrrbniiodqrhujcx, var7.method_17780())) {
                           this.bagrdiehfoleyifnkvk("Native mining was refused");
                        } else {
                           this.bxlmatrogqhhngijwkl.field_1724.method_6104(class_1268.field_5808);
                           this.bnfiksxhvqhbkefhdec = "Mining " + var1.method_23854();
                        }
                     }
                  }
               }
            } else {
               if (var5.bnasjhgbjcbpsuflnrj()) {
                  this.bagrdiehfoleyifnkvk(var5.reason());
               } else {
                  this.bnfiksxhvqhbkefhdec = var5.reason();
                  if (this.bkjjcbtoyqtuzbwkgmj != var5
                     && (this.bgkhvyhsblzxbappojw == Long.MIN_VALUE || this.bjylzbqsruucfhaacxb - this.bgkhvyhsblzxbappojw >= 40L)) {
                     this.busbuyzahblgicbusjp(this.bnfiksxhvqhbkefhdec);
                     this.bkjjcbtoyqtuzbwkgmj = var5;
                     this.bgkhvyhsblzxbappojw = this.bjylzbqsruucfhaacxb;
                  }
               }
            }
         }
      }
   }

   private void bqjynjfrqunxljplgge() {
      baoaaiqfpbwpslyxaui.bkctflqpmnptkckehdv var1 = this.butudinxkuxzqvxbwnf.bnkrafhupaudaanzeyg();
      if (this.bsojrrbniiodqrhujcx != null && this.butudinxkuxzqvxbwnf.volume().contains(bzmjafghqhyoewxwcdt(this.bsojrrbniiodqrhujcx))) {
         class_2680 var2 = this.bhvdvppnlbjgaonttre(this.bsojrrbniiodqrhujcx);
         if (var2 == null) {
            this.bagrdiehfoleyifnkvk("Mining target chunk unloaded");
         } else {
            class_2680 var3 = bceidagvmxdbokscogo.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, this.bsojrrbniiodqrhujcx, var1.receiptToken());
            if (var3 != null && var3.method_26215() && var2.method_26215()) {
               this.butudinxkuxzqvxbwnf.bkctflqpmnptkckehdv(var1.index(), var1.receiptToken(), true);
               this.bamtmvddbdcklrkyyig();
               this.bnfiksxhvqhbkefhdec = "Block removal confirmed";
            } else if (var2.method_26215()) {
               if (this.bygscvvqdvkdrpvisjt < 0L) {
                  this.bygscvvqdvkdrpvisjt = this.bjylzbqsruucfhaacxb;
               }

               this.bnfiksxhvqhbkefhdec = "Waiting for received block confirmation";
               if (this.bjylzbqsruucfhaacxb - this.bygscvvqdvkdrpvisjt > this.btbytmgikwwmduzbuxz.bgchnprwtirmjdwzuhn() * 20L) {
                  this.bagrdiehfoleyifnkvk("No received removal confirmation; inspect the block before resuming");
               }
            } else if (!var2.equals(this.btplcouibdvppanvgvp)) {
               this.bagrdiehfoleyifnkvk("Target block changed while mining");
            } else if (this.bjylzbqsruucfhaacxb > this.bvzwrmmocjqkzvtkamn) {
               this.bagrdiehfoleyifnkvk("Native mining made no timely progress");
            } else {
               String var4 = this.bsxubcxqdnuuobulofm(this.bsojrrbniiodqrhujcx, var2);
               if (var4 != null) {
                  this.bagrdiehfoleyifnkvk(var4);
               } else if (!this.bnqxqxmgdtyblkzjkng()) {
                  this.bagrdiehfoleyifnkvk("No empty safety slot; free one inventory slot before resuming");
               } else if (!this.bxlmatrogqhhngijwkl.field_1724.method_56093(this.bsojrrbniiodqrhujcx, -0.15)) {
                  this.bagrdiehfoleyifnkvk("Mining target moved out of native reach");
               } else {
                  class_1799 var5 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
                  if (var5.method_7963() && var5.method_7936() - var5.method_7919() <= this.bvljgezflvutcrpysbb.bgchnprwtirmjdwzuhn()) {
                     this.bagrdiehfoleyifnkvk("Tool durability reserve reached");
                  } else {
                     class_3965 var6 = this.bvdpwmeksstpuskuqac(this.bsojrrbniiodqrhujcx);
                     if (var6 == null || !bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this)) {
                        this.bagrdiehfoleyifnkvk("Mining ray or rotation ownership changed");
                     } else if (!this.bxlmatrogqhhngijwkl.field_1761.method_2902(this.bsojrrbniiodqrhujcx, var6.method_17780())) {
                        this.bagrdiehfoleyifnkvk("Native mining continuation was refused");
                     } else {
                        this.bxlmatrogqhhngijwkl.field_1724.method_6104(class_1268.field_5808);
                     }
                  }
               }
            }
         }
      } else {
         this.bagrdiehfoleyifnkvk("Mining target escaped the selected volume");
      }
   }

   private String bsxubcxqdnuuobulofm(class_2338 var1, class_2680 var2) {
      if (!this.butudinxkuxzqvxbwnf.volume().contains(bzmjafghqhyoewxwcdt(var1))) {
         return "Target is outside the selected volume";
      } else if (this.bylqppvrivjcegolaag(var1) || this.bxlmatrogqhhngijwkl.field_1724.method_5829().method_994(new class_238(var1))) {
         return "Move off this support block before mining it";
      } else if (var2.method_31709()) {
         return "Protected block entity encountered";
      } else if (!bgqurtxjxahwllrsdlj(var2) && !(var2.method_26204() instanceof class_2346)) {
         for (class_2350 var6 : class_2350.values()) {
            class_2680 var7 = this.bhvdvppnlbjgaonttre(var1.method_10093(var6));
            if (var7 == null) {
               return "Target borders unreceived terrain";
            }

            if (bgqurtxjxahwllrsdlj(var7)) {
               return "Target borders liquid or another hazard";
            }

            if (var6 == class_2350.field_11036 && var7.method_26204() instanceof class_2346) {
               return "Falling material above the target";
            }
         }

         return null;
      } else {
         return "Liquid, hazardous block or falling material encountered";
      }
   }

   private void btaomodwytqnozbssan(List<bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv> var1) {
      class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
      brdfxyarnwqpfjhpsor.bkctflqpmnptkckehdv var3 = new brdfxyarnwqpfjhpsor.bkctflqpmnptkckehdv(
         this.bxlmatrogqhhngijwkl.field_1687,
         this.bxlmatrogqhhngijwkl.field_1724,
         this.connection(),
         this.butudinxkuxzqvxbwnf.volume(),
         this.butudinxkuxzqvxbwnf.clearCount(),
         var2.field_1352,
         var2.field_1351,
         var2.field_1350
      );
      if (!this.buxyhhmmzmfqcodthuk.bkctflqpmnptkckehdv(var3, var1)) {
         this.buxyhhmmzmfqcodthuk.benumylyzzmtucdkghr(var3, var1);
      }

      class_2338 var4 = bkctflqpmnptkckehdv(this.buxyhhmmzmfqcodthuk.bfsrhvuryitbghjnnkw());
      bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var5 = bimobfjadcpavqmkrgb(this.bxlmatrogqhhngijwkl.field_1724.method_24515());
      byte var6 = 12;
      int var7 = Math.max(this.bxlmatrogqhhngijwkl.field_1687.method_31607() + 1, Math.min(var5.y(), this.butudinxkuxzqvxbwnf.volume().minY()) - 1);
      bmptaypabtwkqrzonfw.bkctflqpmnptkckehdv var8 = new bmptaypabtwkqrzonfw.bkctflqpmnptkckehdv(
         var5.x() - var6, var7, var5.z() - var6, var5.x() + var6, var5.y(), var5.z() + var6
      );
      HashMap var9 = new HashMap();
      int[] var10 = new int[]{4096};
      bmptaypabtwkqrzonfw.bsxubcxqdnuuobulofm var11 = var3x -> (bmptaypabtwkqrzonfw.benumylyzzmtucdkghr)var9.computeIfAbsent(
         var3x, var2xx -> this.bkctflqpmnptkckehdv(var2xx, var10)
      );
      double var12 = Math.max(0.0, this.bxlmatrogqhhngijwkl.field_1724.method_55754() - 0.35);
      int[] var14 = new int[]{384};
      boolean[] var15 = new boolean[]{false};
      bmptaypabtwkqrzonfw.bvvjsfohvxmiundfxqx var16 = bmptaypabtwkqrzonfw.bkctflqpmnptkckehdv(var5, var8, var7x -> {
         if (var7x.equals(var5)) {
            return false;
         } else {
            class_243 var8x = new class_243(var7x.x() + 0.5, var7x.y() + this.bxlmatrogqhhngijwkl.field_1724.method_5751(), var7x.z() + 0.5);
            if (var8x.method_1025(class_243.method_24953(var4)) > var12 * var12) {
               return false;
            } else if (var14[0] <= 0) {
               var15[0] = true;
               return false;
            } else {
               var14[0]--;
               return this.benumylyzzmtucdkghr(var4, var8x) != null;
            }
         }
      }, var11, 384, 1);
      if (var16.reached() && var16.nodes().size() >= 2) {
         this.buxyhhmmzmfqcodthuk.bupjcdexpmkvgzzrtxp();
         this.bvlkcgwtvzrfxwaxgyg = var16.nodes();
         this.bsaxkofqshczuyzruvm = 1;
         this.bxwjonqrxuyhnojbivi = this.bjylzbqsruucfhaacxb;
         this.bizitkxccbntutjzeqw = Double.POSITIVE_INFINITY;
         this.bvoebiorruimjwumccw();
      } else {
         this.buxyhhmmzmfqcodthuk.bcychykbhkvhpabaqdh(var16.budgetExhausted() || var10[0] <= 0 || var15[0]);
         if (this.buxyhhmmzmfqcodthuk.bxwbeinnouzmmqpryqu()) {
            this.bnfiksxhvqhbkefhdec = "Checking retained route " + this.buxyhhmmzmfqcodthuk.bddizxthqzbygbmkjvf() + "/" + this.buxyhhmmzmfqcodthuk.size();
         } else {
            this.bagrdiehfoleyifnkvk(
               this.buxyhhmmzmfqcodthuk.budgetExhausted()
                  ? "Safe route budget reached; move closer and resume"
                  : "No safe loaded-ground walking route to retained targets; move closer and resume"
            );
         }
      }
   }

   private void bvoebiorruimjwumccw() {
      if (this.bsaxkofqshczuyzruvm >= this.bvlkcgwtvzrfxwaxgyg.size()) {
         this.bckgzkohxabsicniewa();
         this.bnfiksxhvqhbkefhdec = "Access reached; selecting a block";
      } else {
         bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var1 = (bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw)this.bvlkcgwtvzrfxwaxgyg.get(this.bsaxkofqshczuyzruvm);
         class_243 var2 = new class_243(var1.x() + 0.5, var1.y(), var1.z() + 0.5);
         double var3 = Math.pow(this.bxlmatrogqhhngijwkl.field_1724.method_23317() - var2.field_1352, 2.0)
            + Math.pow(this.bxlmatrogqhhngijwkl.field_1724.method_23321() - var2.field_1350, 2.0);
         if (var3 < 0.055 && Math.abs(this.bxlmatrogqhhngijwkl.field_1724.method_23318() - var2.field_1351) < 0.25) {
            this.bsaxkofqshczuyzruvm++;
            this.bizitkxccbntutjzeqw = Double.POSITIVE_INFINITY;
            this.bxwjonqrxuyhnojbivi = this.bjylzbqsruucfhaacxb;
            this.bvoebiorruimjwumccw();
         } else {
            if (var3 + 0.005 < this.bizitkxccbntutjzeqw) {
               this.bizitkxccbntutjzeqw = var3;
               this.bxwjonqrxuyhnojbivi = this.bjylzbqsruucfhaacxb;
            }

            if (this.bjylzbqsruucfhaacxb - this.bxwjonqrxuyhnojbivi > 80L) {
               this.bagrdiehfoleyifnkvk("Walking made no progress; inspect the route and resume");
            } else {
               int[] var5 = new int[]{192};
               if (!bmptaypabtwkqrzonfw.bkctflqpmnptkckehdv(
                  (bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw)this.bvlkcgwtvzrfxwaxgyg.get(this.bsaxkofqshczuyzruvm - 1),
                  var1,
                  var2x -> this.bkctflqpmnptkckehdv(var2x, var5),
                  1
               )) {
                  this.bagrdiehfoleyifnkvk("Walking route changed or became unsafe");
               } else {
                  this.bagpzunnytrytsxhbjc = new class_243(var2.field_1352, this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F).field_1351, var2.field_1350);
                  this.bnfiksxhvqhbkefhdec = "Walking on verified loaded ground";
               }
            }
         }
      }
   }

   private bmptaypabtwkqrzonfw.benumylyzzmtucdkghr bkctflqpmnptkckehdv(bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var1, int[] var2) {
      if (var2[0]-- <= 0) {
         return bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.UNKNOWN;
      } else {
         class_2338 var3 = new class_2338(var1.x(), var1.y(), var1.z());
         class_2680 var4 = this.bhvdvppnlbjgaonttre(var3);
         if (var4 == null) {
            return bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.UNKNOWN;
         } else if (!bgqurtxjxahwllrsdlj(var4) && !var4.method_31709() && !(var4.method_26204() instanceof class_2346)) {
            if (var4.method_26220(this.bxlmatrogqhhngijwkl.field_1687, var3).method_1110()) {
               for (class_2350 var6 : class_2353.field_11062) {
                  if (var2[0]-- <= 0) {
                     return bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.UNKNOWN;
                  }

                  class_2680 var7 = this.bhvdvppnlbjgaonttre(var3.method_10093(var6));
                  if (var7 == null) {
                     return bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.UNKNOWN;
                  }

                  if (bgqurtxjxahwllrsdlj(var7)) {
                     return bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.HAZARD;
                  }
               }

               return bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.CLEAR;
            } else {
               return class_2248.method_9614(var4.method_26220(this.bxlmatrogqhhngijwkl.field_1687, var3))
                  ? bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.SUPPORT
                  : bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.HAZARD;
            }
         } else {
            return bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.HAZARD;
         }
      }
   }

   public static class_10185 bkctflqpmnptkckehdv(class_10185 var0) {
      benumylyzzmtucdkghr var1 = bnefwojwoalfjlxaqfp;
      if (var1 == null || !var1.butudinxkuxzqvxbwnf.bjqlglmjxmipccyptea() || var1.bvlkcgwtvzrfxwaxgyg.isEmpty() || !var1.bgwurxvfycayhcshpjz()) {
         return var0;
      } else if (!var0.comp_3159() && !var0.comp_3160() && !var0.comp_3161() && !var0.comp_3162() && !var0.comp_3163()) {
         var1.bvoebiorruimjwumccw();
         if (var1.butudinxkuxzqvxbwnf.bjqlglmjxmipccyptea() && !var1.bvlkcgwtvzrfxwaxgyg.isEmpty() && var1.bagpzunnytrytsxhbjc != null) {
            if (bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(var1)
               && !(
                  Math.abs(class_3532.method_15393(var1.bekojfbgwtaepmklxhk(var1.bagpzunnytrytsxhbjc) - var1.bxlmatrogqhhngijwkl.field_1724.method_36454()))
                     > 6.0F
               )) {
               bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var2 = (bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw)var1.bvlkcgwtvzrfxwaxgyg.get(var1.bsaxkofqshczuyzruvm);
               boolean var3 = var2.y() < var1.bxlmatrogqhhngijwkl.field_1724.method_24515().method_10264();
               return new class_10185(true, false, false, false, false, !var3, false);
            } else {
               return class_10185.field_54098;
            }
         } else {
            return var0;
         }
      } else {
         var1.bagrdiehfoleyifnkvk("Other movement input took control");
         return var0;
      }
   }

   public static boolean bpzaafsnkqgwgfozqzt() {
      benumylyzzmtucdkghr var0 = bnefwojwoalfjlxaqfp;
      return var0 != null && var0.butudinxkuxzqvxbwnf.bjqlglmjxmipccyptea() && var0.breshadrkavbnylmute && var0.bgwurxvfycayhcshpjz();
   }

   public static void bgvhmxwsciufdwwectb(int var0) {
      benumylyzzmtucdkghr var1 = bnefwojwoalfjlxaqfp;
      if (var1 != null && var1.butudinxkuxzqvxbwnf.bjqlglmjxmipccyptea() && bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(var1) && var0 >= 0 && var0 < 9) {
         var1.bhyjbvmdbusyktsroac = var0;
      }
   }

   @Override
   public boolean bokmuatvkkcujorshaq() {
      return this.blnkycjhotsdbmeggss()
         && this.butudinxkuxzqvxbwnf.bjqlglmjxmipccyptea()
         && this.bagpzunnytrytsxhbjc != null
         && this.brqsyqwyflxoznryvxc()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this);
   }

   @Override
   public int bhsjrhnqjzlkchufiwx() {
      return 1;
   }

   private void bmmkgxmjvlxlvmqsszn(class_243 var1) {
      if (bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this)) {
         class_243 var2 = var1.method_1020(this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F));
         float var3 = this.bekojfbgwtaepmklxhk(var1);
         float var4 = (float)(-Math.toDegrees(Math.atan2(var2.field_1351, Math.sqrt(var2.field_1352 * var2.field_1352 + var2.field_1350 * var2.field_1350))));
         this.bxlmatrogqhhngijwkl
            .field_1724
            .method_36456(
               this.bxlmatrogqhhngijwkl.field_1724.method_36454()
                  + class_3532.method_15363(class_3532.method_15393(var3 - this.bxlmatrogqhhngijwkl.field_1724.method_36454()), -12.0F, 12.0F)
            );
         this.bxlmatrogqhhngijwkl
            .field_1724
            .method_36457(
               class_3532.method_15363(
                  this.bxlmatrogqhhngijwkl.field_1724.method_36455()
                     + class_3532.method_15363(var4 - this.bxlmatrogqhhngijwkl.field_1724.method_36455(), -12.0F, 12.0F),
                  -90.0F,
                  90.0F
               )
            );
         this.bigdnalreacoiwlscjd = this.bxlmatrogqhhngijwkl.field_1724.method_36454();
         this.bmskmittxzsnjnhgczz = this.bxlmatrogqhhngijwkl.field_1724.method_36455();
         this.byavwbmhuiiylrdnfzx = true;
      }
   }

   private float bekojfbgwtaepmklxhk(class_243 var1) {
      return (float)Math.toDegrees(
            Math.atan2(
               var1.field_1350 - this.bxlmatrogqhhngijwkl.field_1724.method_23321(), var1.field_1352 - this.bxlmatrogqhhngijwkl.field_1724.method_23317()
            )
         )
         - 90.0F;
   }

   private class_3965 benumylyzzmtucdkghr(class_2338 var1, class_243 var2) {
      class_243 var3 = class_243.method_24953(var1);
      if (var2.method_1025(var3) > Math.pow(this.bxlmatrogqhhngijwkl.field_1724.method_55754() + 0.5, 2.0)) {
         return null;
      } else {
         blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv var4 = blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, 128)
            .bkctflqpmnptkckehdv(var2, var3, class_3960.field_17559, this.bxlmatrogqhhngijwkl.field_1724);
         return var4.status() == blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.BLOCKED && var4.hit().method_17777().equals(var1) ? var4.hit() : null;
      }
   }

   private class_3965 bvdpwmeksstpuskuqac(class_2338 var1) {
      class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
      blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv var3 = blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, 192)
         .bkctflqpmnptkckehdv(
            var2,
            var2.method_1019(this.bxlmatrogqhhngijwkl.field_1724.method_5720().method_1021(this.bxlmatrogqhhngijwkl.field_1724.method_55754() - 0.15)),
            class_3960.field_17559,
            this.bxlmatrogqhhngijwkl.field_1724
         );
      return var3.status() == blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.BLOCKED && var3.hit().method_17777().equals(var1) ? var3.hit() : null;
   }

   private class_2680 bhvdvppnlbjgaonttre(class_2338 var1) {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null
         && var1.method_10264() >= this.bxlmatrogqhhngijwkl.field_1687.method_31607()
         && var1.method_10264() < this.bxlmatrogqhhngijwkl.field_1687.method_31600()) {
         class_2818 var2 = this.bxlmatrogqhhngijwkl
            .field_1687
            .method_2935()
            .method_2857(var1.method_10263() >> 4, var1.method_10260() >> 4, class_2806.field_12803, false);
         return var2 == null ? null : var2.method_8320(var1);
      } else {
         return null;
      }
   }

   private boolean bnqxqxmgdtyblkzjkng() {
      for (int var1 = 0; var1 < 36; var1++) {
         if (this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1).method_7960()) {
            return true;
         }
      }

      return false;
   }

   private boolean bylqppvrivjcegolaag(class_2338 var1) {
      return this.batqmzqcbmuzfjtbnmu(var1.method_10263(), var1.method_10264(), var1.method_10260());
   }

   private boolean batqmzqcbmuzfjtbnmu(int var1, int var2, int var3) {
      class_238 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_5829();
      return var2 == class_3532.method_15357(this.bxlmatrogqhhngijwkl.field_1724.method_23318() - 0.05)
         && var1 + 1 > var4.field_1323
         && var1 < var4.field_1320
         && var3 + 1 > var4.field_1321
         && var3 < var4.field_1324;
   }

   private boolean bmjkgpfancnissrgujt() {
      return this.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1690.field_1886)
         || this.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1690.field_1904)
         || this.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1690.field_1894)
         || this.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1690.field_1881)
         || this.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1690.field_1913)
         || this.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1690.field_1849)
         || this.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1690.field_1903)
         || this.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1690.field_1832)
         || this.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1690.field_1867);
   }

   private boolean bfxqezogxjgsojjjzvw(class_304 var1) {
      class_306 var2 = ((KeyMappingAccessor)var1).getKey();
      return var2.method_1442() == class_307.field_1672
         ? var2.method_1444() >= 0
            && var2.method_1444() <= 7
            && GLFW.glfwGetMouseButton(this.bxlmatrogqhhngijwkl.method_22683().method_4490(), var2.method_1444()) == 1
         : var2.method_1442() == class_307.field_1668
            && var2.method_1444() >= 0
            && class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), var2.method_1444());
   }

   private void bamtmvddbdcklrkyyig() {
      this.bzzoeerrdfjekejfcga.bupjcdexpmkvgzzrtxp();
      this.buxyhhmmzmfqcodthuk.bupjcdexpmkvgzzrtxp();
      if (this.breshadrkavbnylmute
         && this.bsojrrbniiodqrhujcx != null
         && this.brqsyqwyflxoznryvxc()
         && this.butudinxkuxzqvxbwnf.matches(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, this.connection())
         && this.bxlmatrogqhhngijwkl.field_1761.method_2923()
         && this.bsojrrbniiodqrhujcx.equals(((MultiPlayerGameModeAccessor)this.bxlmatrogqhhngijwkl.field_1761).bullet$getDestroyBlockPos())) {
         this.bxlmatrogqhhngijwkl.field_1761.method_2925();
      }

      this.breshadrkavbnylmute = false;
      baoaaiqfpbwpslyxaui.bkctflqpmnptkckehdv var1 = this.butudinxkuxzqvxbwnf.bjsuaqwzevzqfyxvrsf();
      if (var1 != null
         && this.bsojrrbniiodqrhujcx != null
         && this.butudinxkuxzqvxbwnf.volume().index(bzmjafghqhyoewxwcdt(this.bsojrrbniiodqrhujcx)) == var1.index()) {
         class_2680 var2 = this.brqsyqwyflxoznryvxc()
               && this.butudinxkuxzqvxbwnf.matches(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, this.connection())
            ? this.bhvdvppnlbjgaonttre(this.bsojrrbniiodqrhujcx)
            : null;
         if (var2 != null && !var2.method_26215()) {
            this.butudinxkuxzqvxbwnf.bjbuqboszjjecjhwvtr(var1.index(), false);
            this.bkctflqpmnptkckehdv(this.bsojrrbniiodqrhujcx, this.bokvzfcgtsbcsmpmqvs);
         } else {
            this.blgskgcdxlonzzwjxda = this.bsojrrbniiodqrhujcx;
            this.btwdjjlafqsjdmaxmyt = var1.receiptToken();
         }
      } else {
         this.bkctflqpmnptkckehdv(this.bsojrrbniiodqrhujcx, this.bokvzfcgtsbcsmpmqvs);
      }

      this.bsojrrbniiodqrhujcx = null;
      this.bokvzfcgtsbcsmpmqvs = -1L;
      this.btplcouibdvppanvgvp = null;
      this.bygscvvqdvkdrpvisjt = -1L;
      this.bagpzunnytrytsxhbjc = null;
      this.bckgzkohxabsicniewa();
   }

   private void bcofwkjiyhmbrmuwtgj() {
      baoaaiqfpbwpslyxaui.bkctflqpmnptkckehdv var1 = this.butudinxkuxzqvxbwnf.bjsuaqwzevzqfyxvrsf();
      if (var1 != null
         && this.blgskgcdxlonzzwjxda != null
         && this.brqsyqwyflxoznryvxc()
         && this.butudinxkuxzqvxbwnf.matches(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, this.connection())) {
         class_2680 var2 = bceidagvmxdbokscogo.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, this.blgskgcdxlonzzwjxda, var1.receiptToken());
         class_2680 var3 = this.bhvdvppnlbjgaonttre(this.blgskgcdxlonzzwjxda);
         if (var2 != null && var3 != null && var2.method_26215() == var3.method_26215()) {
            if (this.butudinxkuxzqvxbwnf.bqvfnbleutdmpguxhqn(var1.receiptToken(), var2.method_26215())) {
               this.bkctflqpmnptkckehdv(this.blgskgcdxlonzzwjxda, this.btwdjjlafqsjdmaxmyt);
               this.blgskgcdxlonzzwjxda = null;
               this.btwdjjlafqsjdmaxmyt = -1L;
               this.bnfiksxhvqhbkefhdec = "Cancelled block attempt reconciled; use Start to resume";
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_2338 var1, long var2) {
      if (var1 != null && var2 >= 0L && this.bfmcnzdyhzvlaxjusne instanceof class_638 var4) {
         bceidagvmxdbokscogo.benumylyzzmtucdkghr(var4, var1, var2);
      }
   }

   private void bckgzkohxabsicniewa() {
      this.bvlkcgwtvzrfxwaxgyg = List.of();
      this.bsaxkofqshczuyzruvm = 0;
      this.bagpzunnytrytsxhbjc = null;
      this.bizitkxccbntutjzeqw = Double.POSITIVE_INFINITY;
   }

   private boolean brqsyqwyflxoznryvxc() {
      return this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null;
   }

   private Object connection() {
      return this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
   }

   private int brapemlcxwnzdlxzbud() {
      return Objects.hash(
         new Object[]{
            this.bdajrxduwyyoarfgjoc.bftnhtyrririhlmzfns(),
            this.bxwtqrzqzmnzmddcbfm.bgchnprwtirmjdwzuhn(),
            this.bljtwdmqdsoyvhoqbcl.bgchnprwtirmjdwzuhn(),
            this.bcsrmpxxtpyisfksrpx.bgchnprwtirmjdwzuhn(),
            this.bfxnizxmyelaloolrtf,
            this.bigeyguqhbeihsrcmgx,
            this.bofdtrultrmmekejkus
         }
      );
   }

   private static bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv bzmjafghqhyoewxwcdt(class_2338 var0) {
      return new bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv(var0.method_10263(), var0.method_10264(), var0.method_10260());
   }

   private static class_2338 bkctflqpmnptkckehdv(bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv var0) {
      return new class_2338(var0.x(), var0.y(), var0.z());
   }

   private static bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw bimobfjadcpavqmkrgb(class_2338 var0) {
      return new bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw(var0.method_10263(), var0.method_10264(), var0.method_10260());
   }

   private static boolean bgqurtxjxahwllrsdlj(class_2680 var0) {
      return !var0.method_26227().method_15769()
         || var0.method_27852(class_2246.field_10036)
         || var0.method_27852(class_2246.field_22089)
         || var0.method_27852(class_2246.field_10092)
         || var0.method_27852(class_2246.field_10029)
         || var0.method_27852(class_2246.field_16999)
         || var0.method_27852(class_2246.field_10606)
         || var0.method_27852(class_2246.field_27879)
         || var0.method_27852(class_2246.field_17350)
         || var0.method_27852(class_2246.field_23860)
         || var0.method_27852(class_2246.field_10343)
         || var0.method_27852(class_2246.field_10316)
         || var0.method_27852(class_2246.field_10027)
         || var0.method_27852(class_2246.field_10613);
   }

   private void busbuyzahblgicbusjp(String var1) {
      if (var1 != null && !var1.equals(this.bpxwjngpcajdkxpqbvj)) {
         this.bpxwjngpcajdkxpqbvj = var1;
         if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
            this.bxlmatrogqhhngijwkl.field_1705.method_1743().method_1812(class_2561.method_43470("[AutoMine] " + var1));
         }
      }
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      if (this.btkxacyunpptkleuaii.bmwcsftxhkayxvxszyk()
         && this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1842
         && (
            this.butudinxkuxzqvxbwnf.bqybozcuszyocnyyfbz() == baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.RUNNING
               || this.butudinxkuxzqvxbwnf.bqybozcuszyocnyyfbz() == baoaaiqfpbwpslyxaui.benumylyzzmtucdkghr.PAUSED
         )) {
         int var3 = Math.min(236, this.bxlmatrogqhhngijwkl.method_22683().method_4486() - 16);
         int var4 = (this.bxlmatrogqhhngijwkl.method_22683().method_4486() - var3) / 2;
         byte var5 = 48;
         if (var3 >= 100) {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var4, var5, var3, 42, 8, -552070113);
            int var6 = this.butudinxkuxzqvxbwnf.volume() == null ? 0 : this.butudinxkuxzqvxbwnf.volume().size();
            int var7 = var6 == 0 ? 0 : this.butudinxkuxzqvxbwnf.clearCount() * 100 / var6;
            bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
               var1,
               this.bxlmatrogqhhngijwkl.field_1772,
               "AutoMine  " + (this.butudinxkuxzqvxbwnf.bjqlglmjxmipccyptea() ? var7 + "%" : "Paused"),
               var4 + 8,
               var5 + 6,
               -993811
            );
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var4 + 8, var5 + 19, var3 - 16, 2, -12570044);
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var4 + 8, var5 + 19, (var3 - 16) * var7 / 100, 2, -1738049);
            bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
               var1,
               this.bxlmatrogqhhngijwkl.field_1772,
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(this.bxlmatrogqhhngijwkl.field_1772, this.bnfiksxhvqhbkefhdec, var3 - 16),
               var4 + 8,
               var5 + 27,
               -2832943
            );
         }
      }
   }
}
