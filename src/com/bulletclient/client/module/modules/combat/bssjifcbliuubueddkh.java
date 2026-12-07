package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.MultiPlayerGameModeAccessor;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bceidagvmxdbokscogo;
import com.bulletclient.client.util.bcudvbdttacvnqiwvuu;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bkmmzepuxmyrrxkhvvj;
import com.bulletclient.client.util.blmdkfjrigjwuxylszp;
import com.bulletclient.client.util.bmqmfqogakvudmvtccj;
import com.bulletclient.client.util.bpoprtrqzpqessmnhjs;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import com.bulletclient.client.util.brxpnmzptdkxjeztnus;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.bvophianfmxfommakaa;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import com.bulletclient.client.util.bxqegnymqbwnrqvpjqo;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_3959.class_3960;

public final class bssjifcbliuubueddkh
   extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv
   implements btaomodwytqnozbssan,
   bwyxqucrouvbvtureoc {
   private static volatile bssjifcbliuubueddkh bqzgpfdlszriqixrmiv;
   private final com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn bgjkpeqspygtxevmiaf = this.bkctflqpmnptkckehdv(
      "mode", new com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn("Mode", "Surround", "Surround", "Burrow", "Both")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bwwbwmiqtscutigfxac = this.bkctflqpmnptkckehdv(
      "target-range",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Target Range", 10.0F, 1.0F, 10.0F).bvgzgwrclrwtmyyzdmz(0.5F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bxfxmijpzebfcaxcbxk = this.bkctflqpmnptkckehdv(
      "target-limit", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Target Limit", 3.0F, 1.0F, 8.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bvkyoehgqraswnewpst = this.bkctflqpmnptkckehdv(
      "require-hole", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Require Hole", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bayljxleibyexqfnpaq = this.bkctflqpmnptkckehdv(
      "ignore-team", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Ignore Teammates", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bhommysxcvojdfgjjrk = this.bkctflqpmnptkckehdv(
      "reach", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Mining Reach", 4.5F, 1.0F, 6.0F).bvgzgwrclrwtmyyzdmz(0.1F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bnuotqljzltiipuvdyk = this.bkctflqpmnptkckehdv(
      "min-damage",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Min Target Damage", 0.0F, 0.0F, 36.0F).bvgzgwrclrwtmyyzdmz(0.5F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bbxtdgjrbydtgrfqljs = this.bkctflqpmnptkckehdv(
      "max-self", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Max Self Damage", 36.0F, 0.0F, 36.0F).bvgzgwrclrwtmyyzdmz(0.5F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bjnmdgmjcriaufhkofr = this.bkctflqpmnptkckehdv(
      "self-weight",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Self Damage Weight", 0.5F, 0.0F, 2.0F).bvgzgwrclrwtmyyzdmz(0.1F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bhrunfppuieauvrtdxr = this.bkctflqpmnptkckehdv(
      "safety-margin",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Health Safety Margin", 2.0F, 0.0F, 10.0F).bvgzgwrclrwtmyyzdmz(0.5F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bvdcctpxqlpotymoziv = this.bkctflqpmnptkckehdv(
      "silent", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Silent Aim", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz blkabfqqmetcfuhyrhg = this.bkctflqpmnptkckehdv(
      "turn-speed",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Visible Turn Speed", 20.0F, 1.0F, 90.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bbbodwupmbycuqanaig = this.bkctflqpmnptkckehdv(
      "select-tool", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Auto Select Tool", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bgopgvxulrseefmxbgz = this.bkctflqpmnptkckehdv(
      "durability-reserve",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Durability Reserve", 8.0F, 0.0F, 128.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bfqqfazykhfftlhucbf = this.bkctflqpmnptkckehdv(
      "restore-tool", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Restore Tool", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bnucqfuplspugrmxczx = this.bkctflqpmnptkckehdv(
      "timeout", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Timeout Seconds", 10.0F, 1.0F, 30.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bcrhrsqsidjtwqbllnr = this.bkctflqpmnptkckehdv(
      "confirmation",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Confirmation Seconds", 2.0F, 0.5F, 5.0F).bvgzgwrclrwtmyyzdmz(0.5F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bgqijxvthchrwbhdqms = this.bkctflqpmnptkckehdv(
      "scan-budget",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Candidates Per Tick", 4.0F, 1.0F, 12.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final bcudvbdttacvnqiwvuu bxpsyzoqlinzwiapanv = new bcudvbdttacvnqiwvuu();
   private final bssjifcbliuubueddkh.bkctflqpmnptkckehdv bjxjihwkundfhfvdkck = new bssjifcbliuubueddkh.bkctflqpmnptkckehdv();
   private final List<bssjifcbliuubueddkh.benumylyzzmtucdkghr> bomwdkdmudkwvrzpafy = new ArrayList();
   private bvophianfmxfommakaa.benumylyzzmtucdkghr bwbeotzlybxysooevie;
   private int bdkcyvtfndylczspiqg;
   private int bhyjbvmdbusyktsroac = -1;
   private int bzyagshizlzjlfwqpby = -1;
   private int bqonzdutbxjacowroxo = -1;
   private int bjuwitbspskhdhasozo;
   private boolean bgbvawwsdhgslakewet;
   private boolean blsrtwvipixayzfsdxk;
   private boolean bxdnvlatwcublwtoxbg;
   private class_1799 bqvekaesnfmhqvqoavb = class_1799.field_8037;
   private class_1799 bsmtpduhnxcfocumwen = class_1799.field_8037;
   private class_243 bagpzunnytrytsxhbjc;
   private class_3965 bollnxerptbkendvpqf;
   private float bpbckjnjkmjpfubpxwx = Float.NaN;
   private float bqmydyyvhqqepkjvrfx = Float.NaN;
   private long becsrhxnjudashmbvbu = -1L;
   private UUID byssgskkwnigelvnlqa;
   private volatile bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv betqbtmzvvdkgfeyvpn;

   public bssjifcbliuubueddkh() {
      super(
         "auto-city",
         "AutoCity",
         "Opens one enemy surround block with owned native mining, then stops",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bfeqxhnzoekzwzpzbhj
      );
      this.brxpnmzptdkxjeztnus();
      bqzgpfdlszriqixrmiv = this;
      this.blkabfqqmetcfuhyrhg.bkctflqpmnptkckehdv(() -> !this.bvdcctpxqlpotymoziv.bmwcsftxhkayxvxszyk());
      bdouxrpiozhfqfxdiem.benumylyzzmtucdkghr(this);
      btaomodwytqnozbssan.bkctflqpmnptkckehdv((btaomodwytqnozbssan)this);
   }

   @Override
   public com.bulletclient.client.module.bkctflqpmnptkckehdv btdhuxcmuxpnhrtwtix() {
      return com.bulletclient.client.module.bkctflqpmnptkckehdv.CRYSTAL;
   }

   @Override
   public boolean bhobugchdsaaunxcako() {
      return false;
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bxpsyzoqlinzwiapanv.status();
   }

   @Override
   public String bzmveneirjkmrmmpmil() {
      return this.bxpsyzoqlinzwiapanv.active() ? this.bxpsyzoqlinzwiapanv.bpjqkacucsxruntovfh().name() : "Ready";
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      bbmkgkuhbglusjiietw();
      if (this.betqbtmzvvdkgfeyvpn != null) {
         this.blyosljivckuietwish();
      } else {
         this.bhkwdhnyxmfqwtgjiux();
         this.bjuwitbspskhdhasozo = this.bsuvhcuvmvtpecccews();
         this.bxpsyzoqlinzwiapanv
            .bkctflqpmnptkckehdv(
               this.bjxjihwkundfhfvdkck,
               this.bnucqfuplspugrmxczx.bgchnprwtirmjdwzuhn() * 20,
               Math.round(this.bcrhrsqsidjtwqbllnr.bxnuxyapljbjsoudumb() * 20.0F)
            );
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bxlmatrogqhhngijwkl.method_18854()) {
         this.bxpsyzoqlinzwiapanv.bkctflqpmnptkckehdv(this.bjxjihwkundfhfvdkck);
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bxpsyzoqlinzwiapanv.bkctflqpmnptkckehdv(this.bjxjihwkundfhfvdkck, "Stopped", true);
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bxdnvlatwcublwtoxbg = true;

      try {
         this.bxpsyzoqlinzwiapanv.bkctflqpmnptkckehdv(this.bjxjihwkundfhfvdkck, "Session reset", false);
      } finally {
         this.bxdnvlatwcublwtoxbg = false;
         this.betqbtmzvvdkgfeyvpn = null;
         com.bulletclient.client.util.bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
         this.byssgskkwnigelvnlqa = null;
         this.bhkwdhnyxmfqwtgjiux();
      }
   }

   public static void bbmkgkuhbglusjiietw() {
      bssjifcbliuubueddkh var0 = bqzgpfdlszriqixrmiv;
      if (var0 != null && var0.bxlmatrogqhhngijwkl.method_18854() && var0.betqbtmzvvdkgfeyvpn != null) {
         bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv var1 = var0.betqbtmzvvdkgfeyvpn;
         bxqegnymqbwnrqvpjqo.bfxqezogxjgsojjjzvw var2 = var0.bkctflqpmnptkckehdv(var1, true);
         bxqegnymqbwnrqvpjqo.benumylyzzmtucdkghr var3 = bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv(var1, var2);
         if (var3 != bxqegnymqbwnrqvpjqo.benumylyzzmtucdkghr.WAIT) {
            var0.betqbtmzvvdkgfeyvpn = null;

            try {
               if (var3 == bxqegnymqbwnrqvpjqo.benumylyzzmtucdkghr.RESTORE) {
                  byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(
                     var0.bxlmatrogqhhngijwkl.field_1724, var0.bxlmatrogqhhngijwkl.field_1687, var1.original(), "AutoCity restore"
                  );
                  var0.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var1.original());
               }
            } finally {
               com.bulletclient.client.util.bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(var0);
            }
         }
      }
   }

   public static boolean bbtvrttvahvdqcervva() {
      bssjifcbliuubueddkh var0 = bqzgpfdlszriqixrmiv;
      if (var0 == null) {
         return false;
      } else {
         bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv var1 = var0.bcffimdclzvrchnruxh();
         if (var1 == null) {
            return false;
         } else {
            return !var0.bxlmatrogqhhngijwkl.method_18854()
               ? true
               : bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv(var1, var0.bkctflqpmnptkckehdv(var1, false)) != bxqegnymqbwnrqvpjqo.benumylyzzmtucdkghr.ABANDON;
         }
      }
   }

   public static int bztadlqujknlfqntywz(int var0) {
      bssjifcbliuubueddkh var1 = bqzgpfdlszriqixrmiv;
      if (var1 != null && var1.bxlmatrogqhhngijwkl.method_18854()) {
         bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv var2 = var1.bcffimdclzvrchnruxh();
         if (var2 == null) {
            return var0;
         } else {
            int var3 = bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv(var2, var1.bkctflqpmnptkckehdv(var2, false), var0);
            if (var3 == var0) {
               return var0;
            } else {
               var1.betqbtmzvvdkgfeyvpn = null;
               var1.bxpsyzoqlinzwiapanv.bkctflqpmnptkckehdv(var1.bjxjihwkundfhfvdkck, "Emergency action took the tool origin", false);
               com.bulletclient.client.util.bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(var1);
               var1.bhkwdhnyxmfqwtgjiux();
               return var3;
            }
         }
      } else {
         return var0;
      }
   }

   private bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv bcffimdclzvrchnruxh() {
      bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv var1 = this.betqbtmzvvdkgfeyvpn;
      if (var1 != null) {
         return var1;
      } else {
         return this.bxpsyzoqlinzwiapanv.active()
               && this.bzyagshizlzjlfwqpby >= 0
               && this.bqonzdutbxjacowroxo >= 0
               && this.bzyagshizlzjlfwqpby != this.bqonzdutbxjacowroxo
            ? new bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv(
               this.bxpsyzoqlinzwiapanv.bgjnpngkwgalulnjtgr(),
               this.bzyagshizlzjlfwqpby,
               this.bqonzdutbxjacowroxo,
               this.bqvekaesnfmhqvqoavb,
               this.bsmtpduhnxcfocumwen
            )
            : null;
      }
   }

   private bxqegnymqbwnrqvpjqo.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv var1, boolean var2) {
      bvophianfmxfommakaa.bfxqezogxjgsojjjzvw var3 = this.bjxjihwkundfhfvdkck.scene();
      if (this.brqsyqwyflxoznryvxc() && var1 != null && var1.valid() && var1.scene().same(var3)) {
         boolean var4 = var2
            && (
               this.bofhgapduicxdmdbfro()
                  || brrfswgehnjyvsidgjf.bszckwcugsbsuzhekpq(this) != null
                  || brxpnmzptdkxjeztnus.bprnrggxkjavxdbroxw(this)
                  || this.bxlmatrogqhhngijwkl.field_1755 != null
                  || !this.bxlmatrogqhhngijwkl.method_1569()
                  || this.bxlmatrogqhhngijwkl.method_1493()
                  || this.bxlmatrogqhhngijwkl.field_1724.method_6115()
                  || this.bxlmatrogqhhngijwkl.field_1724.method_3144()
                  || com.bulletclient.client.compat.anubis.module.impl.combat.crystal.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     this.bxlmatrogqhhngijwkl, this.bxlmatrogqhhngijwkl.field_1690.field_1886
                  )
                  || com.bulletclient.client.compat.anubis.module.impl.combat.crystal.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     this.bxlmatrogqhhngijwkl, this.bxlmatrogqhhngijwkl.field_1690.field_1904
                  )
            );
         return new bxqegnymqbwnrqvpjqo.bfxqezogxjgsojjjzvw(
            var3,
            this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
            class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1.original()), (class_1799)var1.originalStack()),
            bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), (class_1799)var1.selectedStack()),
            com.bulletclient.client.util.bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this),
            var4
         );
      } else {
         return new bxqegnymqbwnrqvpjqo.bfxqezogxjgsojjjzvw(var3, -1, false, false, false, true);
      }
   }

   private static boolean bvvjsfohvxmiundfxqx(class_1799 var0, class_1799 var1) {
      if (class_1799.method_7973(var0, var1)) {
         return true;
      } else if (var0.method_7963() && var1.method_7963()) {
         class_1799 var2 = var0.method_7972();
         var2.method_7974(var1.method_7919());
         return class_1799.method_7973(var2, var1);
      } else {
         return false;
      }
   }

   @Override
   public int bhsjrhnqjzlkchufiwx() {
      return 21;
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return this.bhsjrhnqjzlkchufiwx();
   }

   @Override
   public boolean bokmuatvkkcujorshaq() {
      return this.blnkycjhotsdbmeggss()
         && this.bxpsyzoqlinzwiapanv.active()
         && this.bagpzunnytrytsxhbjc != null
         && this.brqsyqwyflxoznryvxc()
         && this.bxpsyzoqlinzwiapanv.bgjnpngkwgalulnjtgr() != null
         && this.bxpsyzoqlinzwiapanv.bgjnpngkwgalulnjtgr().same(this.bjxjihwkundfhfvdkck.scene())
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && com.bulletclient.client.util.bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(this)
         && !this.bofhgapduicxdmdbfro()
         && !brxpnmzptdkxjeztnus.buildzptucejjuytrjl(this);
   }

   @Override
   public btaomodwytqnozbssan bhzfnyqukgwuzvpwkpy() {
      return this.bvdcctpxqlpotymoziv.bmwcsftxhkayxvxszyk() ? this : null;
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.bvdcctpxqlpotymoziv.bmwcsftxhkayxvxszyk()
         && this.bokmuatvkkcujorshaq()
         && Float.isFinite(this.bpbckjnjkmjpfubpxwx)
         && Float.isFinite(this.bqmydyyvhqqepkjvrfx);
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bpbckjnjkmjpfubpxwx;
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.bqmydyyvhqqepkjvrfx;
   }

   private boolean brqsyqwyflxoznryvxc() {
      return this.bxlmatrogqhhngijwkl.method_18854()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null;
   }

   private boolean bofhgapduicxdmdbfro() {
      com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv var1 = com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv.bowsysslbojelijzbkj();
      return var1 != null && var1.bxvrbfbzqidksgmjvzy();
   }

   private int bsuvhcuvmvtpecccews() {
      int var1 = this.bgjkpeqspygtxevmiaf.bftnhtyrririhlmzfns().hashCode();

      for (com.bulletclient.client.compat.anubis.module.setting.bssjifcbliuubueddkh var3 : this.byfbkffefszbolnfgdo()) {
         var1 = 31 * var1 + var3.bzolbsywmzgaajpixvz().hashCode();
      }

      return var1;
   }

   private static bvophianfmxfommakaa.bkctflqpmnptkckehdv barmyywqevseuzkmjfd(class_2338 var0) {
      return new bvophianfmxfommakaa.bkctflqpmnptkckehdv(var0.method_10263(), var0.method_10264(), var0.method_10260());
   }

   private static class_2338 bkctflqpmnptkckehdv(bvophianfmxfommakaa.bkctflqpmnptkckehdv var0) {
      return new class_2338(var0.x(), var0.y(), var0.z());
   }

   private double blmzburgbvzpgkqunuy() {
      return Math.min(this.bhommysxcvojdfgjjrk.bxnuxyapljbjsoudumb(), this.bxlmatrogqhhngijwkl.field_1724.method_55754());
   }

   private class_2680 bgqurtxjxahwllrsdlj(class_2338 var1) {
      if (this.brqsyqwyflxoznryvxc()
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

   private boolean bvgzgwrclrwtmyyzdmz(class_1657 var1) {
      return this.brqsyqwyflxoznryvxc()
         && var1 != null
         && var1 != this.bxlmatrogqhhngijwkl.field_1724
         && var1.method_5805()
         && !var1.method_7325()
         && !var1.method_68878()
         && var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628()) == var1
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1)
         && (!this.bayljxleibyexqfnpaq.bmwcsftxhkayxvxszyk() || !this.bxlmatrogqhhngijwkl.field_1724.method_5722(var1))
         && this.bxlmatrogqhhngijwkl.field_1724.method_5858(var1)
            < this.bwwbwmiqtscutigfxac.bxnuxyapljbjsoudumb() * this.bwwbwmiqtscutigfxac.bxnuxyapljbjsoudumb();
   }

   private boolean bssjifcbliuubueddkh(class_1657 var1) {
      for (class_2350 var3 : class_2353.field_11062) {
         class_2680 var4 = this.bgqurtxjxahwllrsdlj(var1.method_24515().method_10093(var3));
         if (var4 == null || var4.method_26204().method_9520() < 600.0F) {
            return false;
         }
      }

      return true;
   }

   private boolean bkctflqpmnptkckehdv(class_1799 var1, class_2680 var2) {
      return !var1.method_7960()
         && var1.method_7951(var2)
         && var1.method_7924(var2) > 0.0F
         && (!var1.method_7963() || var1.method_7936() - var1.method_7919() > this.bgopgvxulrseefmxbgz.bgchnprwtirmjdwzuhn());
   }

   private int bupjcdexpmkvgzzrtxp(class_2680 var1) {
      int var2 = -1;
      float var3 = 0.0F;

      for (int var4 = 0; var4 < 9; var4++) {
         class_1799 var5 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var4);
         if (this.bkctflqpmnptkckehdv(var5, var1) && var5.method_7924(var1) > var3) {
            var2 = var4;
            var3 = var5.method_7924(var1);
         }
      }

      return var2;
   }

   private class_3965 bkctflqpmnptkckehdv(class_2338 var1, class_243 var2, double var3) {
      class_3965 var5 = null;
      double var6 = var3 * var3;

      for (class_2350 var11 : class_2350.values()) {
         class_243 var12 = class_243.method_24953(var1).method_43206(var11, 0.5);
         double var13 = var2.method_1025(var12);
         if (!(var13 > var6)) {
            blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv var15 = blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, 128)
               .bkctflqpmnptkckehdv(var2, var12.method_43206(var11, -0.05), class_3960.field_17559, this.bxlmatrogqhhngijwkl.field_1724);
            if (var15.status() == blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.BLOCKED
               && var15.hit().method_17777().equals(var1)
               && var15.hit().method_17780() == var11) {
               var6 = var13;
               var5 = var15.hit();
            }
         }
      }

      return var5;
   }

   private boolean bkctflqpmnptkckehdv(class_1657 var1, class_243 var2) {
      class_238 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_5829();
      class_238 var4 = var1.method_5829();
      int var5 = class_3532.method_15357(Math.min(var2.field_1352, Math.min(var3.field_1323, var4.field_1323)) - 1.0) >> 4;
      int var6 = class_3532.method_15357(Math.max(var2.field_1352, Math.max(var3.field_1320, var4.field_1320)) + 1.0) >> 4;
      int var7 = class_3532.method_15357(Math.min(var2.field_1350, Math.min(var3.field_1321, var4.field_1321)) - 1.0) >> 4;
      int var8 = class_3532.method_15357(Math.max(var2.field_1350, Math.max(var3.field_1324, var4.field_1324)) + 1.0) >> 4;
      if ((long)(var6 - var5 + 1) * (var8 - var7 + 1) > 25L) {
         return false;
      } else {
         for (int var9 = var5; var9 <= var6; var9++) {
            for (int var10 = var7; var10 <= var8; var10++) {
               if (this.bxlmatrogqhhngijwkl.field_1687.method_2935().method_2857(var9, var10, class_2806.field_12803, false) == null) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   private bvophianfmxfommakaa.benumylyzzmtucdkghr bkctflqpmnptkckehdv(bssjifcbliuubueddkh.benumylyzzmtucdkghr var1) {
      if (this.bvgzgwrclrwtmyyzdmz(var1.target)
         && bvophianfmxfommakaa.bkctflqpmnptkckehdv(barmyywqevseuzkmjfd(var1.feet), barmyywqevseuzkmjfd(var1.target.method_24515()))) {
         class_2338 var2 = var1.block;
         class_2680 var3 = this.bgqurtxjxahwllrsdlj(var2);
         class_2680 var4 = this.bgqurtxjxahwllrsdlj(var2.method_10074());
         if (var3 != null
            && var4 != null
            && !var3.method_45474()
            && var3.method_26227().method_15769()
            && !(var3.method_26214(this.bxlmatrogqhhngijwkl.field_1687, var2) < 0.0F)
            && (var4.method_27852(class_2246.field_10540) || var4.method_27852(class_2246.field_9987))
            && this.bxlmatrogqhhngijwkl.field_1724.method_56093(var2, 0.0)
            && this.bupjcdexpmkvgzzrtxp(var3) >= 0
            && !var2.equals(this.bxlmatrogqhhngijwkl.field_1724.method_24515().method_10074())
            && !this.bxlmatrogqhhngijwkl.field_1724.method_5829().method_994(new class_238(var2))
            && this.bkctflqpmnptkckehdv(var2, this.bxlmatrogqhhngijwkl.field_1724.method_33571(), this.blmzburgbvzpgkqunuy()) != null) {
            class_243 var5 = new class_243(var2.method_10263() + 0.5, var2.method_10264(), var2.method_10260() + 0.5);
            if (!this.bkctflqpmnptkckehdv(var1.target, var5)) {
               return null;
            } else {
               double var6 = bkmmzepuxmyrrxkhvvj.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, var5, 6.0, var2);
               double var8 = bkmmzepuxmyrrxkhvvj.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, var1.target, var5, 6.0, var2);
               double var10 = bvophianfmxfommakaa.bfxqezogxjgsojjjzvw(
                  var8,
                  var6,
                  this.bxlmatrogqhhngijwkl.field_1724.method_6032() + this.bxlmatrogqhhngijwkl.field_1724.method_6067(),
                  this.bnuotqljzltiipuvdyk.bxnuxyapljbjsoudumb(),
                  this.bbxtdgjrbydtgrfqljs.bxnuxyapljbjsoudumb(),
                  this.bjnmdgmjcriaufhkofr.bxnuxyapljbjsoudumb(),
                  this.bhrunfppuieauvrtdxr.bxnuxyapljbjsoudumb()
               );
               return Double.isFinite(var10)
                  ? new bvophianfmxfommakaa.benumylyzzmtucdkghr(var1.target, barmyywqevseuzkmjfd(var1.feet), barmyywqevseuzkmjfd(var2), var3, var8, var6, var10)
                  : null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private boolean bkctflqpmnptkckehdv(bvophianfmxfommakaa.benumylyzzmtucdkghr var1) {
      return var1 != null
         && var1.target() instanceof class_1657 var2
         && this.bvgzgwrclrwtmyyzdmz(var2)
         && bvophianfmxfommakaa.bkctflqpmnptkckehdv(var1.feet(), barmyywqevseuzkmjfd(var2.method_24515()))
         && this.bxlmatrogqhhngijwkl.field_1724.method_56093(bkctflqpmnptkckehdv(var1.block()), 0.0)
         && Double.isFinite(
            bvophianfmxfommakaa.bfxqezogxjgsojjjzvw(
               var1.enemyDamage(),
               var1.selfDamage(),
               this.bxlmatrogqhhngijwkl.field_1724.method_6032() + this.bxlmatrogqhhngijwkl.field_1724.method_6067(),
               this.bnuotqljzltiipuvdyk.bxnuxyapljbjsoudumb(),
               this.bbxtdgjrbydtgrfqljs.bxnuxyapljbjsoudumb(),
               this.bjnmdgmjcriaufhkofr.bxnuxyapljbjsoudumb(),
               this.bhrunfppuieauvrtdxr.bxnuxyapljbjsoudumb()
            )
         );
   }

   private boolean benumylyzzmtucdkghr(bvophianfmxfommakaa.benumylyzzmtucdkghr var1) {
      return this.brqsyqwyflxoznryvxc()
         && this.bxpsyzoqlinzwiapanv.bgjnpngkwgalulnjtgr() != null
         && this.bxpsyzoqlinzwiapanv.bgjnpngkwgalulnjtgr().same(this.bjxjihwkundfhfvdkck.scene())
         && this.bkctflqpmnptkckehdv(var1)
         && this.bjxjihwkundfhfvdkck.bqyiorbjvhwpgkckwia() == null
         && bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this)
         && com.bulletclient.client.util.bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this);
   }

   private void bhkwdhnyxmfqwtgjiux() {
      this.bomwdkdmudkwvrzpafy.clear();
      this.bdkcyvtfndylczspiqg = 0;
      this.bgbvawwsdhgslakewet = false;
      this.bwbeotzlybxysooevie = null;
      this.bagpzunnytrytsxhbjc = null;
      this.bollnxerptbkendvpqf = null;
      this.bpbckjnjkmjpfubpxwx = this.bqmydyyvhqqepkjvrfx = Float.NaN;
      this.becsrhxnjudashmbvbu = -1L;
      this.blsrtwvipixayzfsdxk = false;
      this.bhyjbvmdbusyktsroac = this.bzyagshizlzjlfwqpby = this.bqonzdutbxjacowroxo = -1;
      this.bqvekaesnfmhqvqoavb = this.bsmtpduhnxcfocumwen = class_1799.field_8037;
   }

   private record benumylyzzmtucdkghr(class_1657 target, class_2338 feet, class_2338 block) {
   }

   private final class bkctflqpmnptkckehdv implements bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv {
      @Override
      public bvophianfmxfommakaa.bfxqezogxjgsojjjzvw scene() {
         class_634 var1 = bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.method_1562();
         return new bvophianfmxfommakaa.bfxqezogxjgsojjjzvw(
            bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724,
            bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1687,
            var1,
            var1 == null ? null : var1.method_48296(),
            bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1761,
            bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1687 == null ? null : bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1687.method_27983()
         );
      }

      @Override
      public int tick() {
         return bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724 == null ? 0 : bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.field_6012;
      }

      @Override
      public boolean bvrcznpiujwslxwchru() {
         return bssjifcbliuubueddkh.this.brqsyqwyflxoznryvxc()
            && com.bulletclient.client.util.bmqmfqogakvudmvtccj.bqyxddazzmwxujpdztu(bssjifcbliuubueddkh.this);
      }

      @Override
      public String bqyiorbjvhwpgkckwia() {
         if (!bssjifcbliuubueddkh.this.brqsyqwyflxoznryvxc()) {
            return "Join a world before starting";
         } else if (bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1755 != null
            && bssjifcbliuubueddkh.this.bxpsyzoqlinzwiapanv.bpjqkacucsxruntovfh() != bcudvbdttacvnqiwvuu.bgwhwihbukxgcmfkmlw.PLANNING) {
            return "Menu opened; toggle to retry";
         } else if (!bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.method_1569() || bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.method_1493()) {
            return "Window focus or pause changed";
         } else if (!bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_5805()
            || bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_7325()
            || bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_68878()
            || !bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_31549().field_7476) {
            return "Survival mining is unavailable";
         } else if (!bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_6128()
            && !bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_5681()
            && !bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_5765()) {
            if (bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1755 != null
               || !com.bulletclient.client.compat.anubis.module.impl.combat.crystal.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl, bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1690.field_1886
                  )
                  && !com.bulletclient.client.compat.anubis.module.impl.combat.crystal.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl, bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1690.field_1904
                  )) {
               if (bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_6115()
                  || bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_3144()
                  || bssjifcbliuubueddkh.this.bofhgapduicxdmdbfro()) {
                  return "Hand use or AutoMLG took priority";
               } else if (bssjifcbliuubueddkh.this.bsuvhcuvmvtpecccews() != bssjifcbliuubueddkh.this.bjuwitbspskhdhasozo) {
                  return "Settings changed; toggle to validate a new job";
               } else if (bssjifcbliuubueddkh.this.bhyjbvmdbusyktsroac >= 0
                  && bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() != bssjifcbliuubueddkh.this.bhyjbvmdbusyktsroac) {
                  return "Hotbar selection changed";
               } else if (bssjifcbliuubueddkh.this.bqonzdutbxjacowroxo >= 0
                  && !bssjifcbliuubueddkh.bvvjsfohvxmiundfxqx(
                     bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_6047(), bssjifcbliuubueddkh.this.bsmtpduhnxcfocumwen
                  )) {
                  return "Prepared tool changed";
               } else if (!com.bulletclient.client.util.bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(bssjifcbliuubueddkh.this)
                  || brxpnmzptdkxjeztnus.buildzptucejjuytrjl(bssjifcbliuubueddkh.this)) {
                  return "Another native action owns the controls";
               } else if (com.bulletclient.client.compat.anubis.module.impl.donutmacros.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(bssjifcbliuubueddkh.this)) {
                  return "Another inventory macro owns the controls";
               } else {
                  String var1 = brrfswgehnjyvsidgjf.bylqppvrivjcegolaag(bssjifcbliuubueddkh.this);
                  if (var1 != null) {
                     return "Waiting: " + var1;
                  } else if (bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.field_7512
                     != bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.field_7498) {
                     return "A container owns inventory input";
                  } else if (bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
                     bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724,
                     bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1687,
                     bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.field_6012
                  )) {
                     return "An attack took this native tick";
                  } else {
                     bwyxqucrouvbvtureoc var2 = bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb();
                     if (var2 != null && var2 != bssjifcbliuubueddkh.this && var2.bhsjrhnqjzlkchufiwx() >= bssjifcbliuubueddkh.this.bhsjrhnqjzlkchufiwx()) {
                        return "Another aim action took priority";
                     } else {
                        btaomodwytqnozbssan var3 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
                        return var3 != null && var3 != bssjifcbliuubueddkh.this && var3.bpgdohrmawfvejvhjpy() >= bssjifcbliuubueddkh.this.bpgdohrmawfvejvhjpy()
                           ? "Another silent aim action took priority"
                           : null;
                     }
                  }
               }
            } else {
               return "Manual attack or use took control";
            }
         } else {
            return "Cannot aim while flying, swimming or riding";
         }
      }

      @Override
      public bcudvbdttacvnqiwvuu.bfxqezogxjgsojjjzvw bdqehyteanpcfyankqz() {
         if (bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1755 != null) {
            return new bcudvbdttacvnqiwvuu.bfxqezogxjgsojjjzvw(false, null, "Close the menu to begin");
         } else {
            if (!bssjifcbliuubueddkh.this.bgbvawwsdhgslakewet) {
               ArrayList var1 = new ArrayList();

               for (class_1657 var3 : bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
                  if (bssjifcbliuubueddkh.this.bvgzgwrclrwtmyyzdmz(var3)) {
                     var1.add(var3);
                  }
               }

               var1.sort(
                  Comparator.comparingDouble(
                     var1x -> bvophianfmxfommakaa.bkctflqpmnptkckehdv(
                        bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_5739(var1x),
                        var1x.method_5667().equals(bssjifcbliuubueddkh.this.byssgskkwnigelvnlqa),
                        var1x.method_6032() + var1x.method_6067()
                     )
                  )
               );
               if (!var1.isEmpty()) {
                  bssjifcbliuubueddkh.this.byssgskkwnigelvnlqa = ((class_1657)var1.getFirst()).method_5667();
               }

               for (class_1657 var9 : var1.subList(0, Math.min(bssjifcbliuubueddkh.this.bxfxmijpzebfcaxcbxk.bgchnprwtirmjdwzuhn(), var1.size()))) {
                  if (!bssjifcbliuubueddkh.this.bvkyoehgqraswnewpst.bmwcsftxhkayxvxszyk() || bssjifcbliuubueddkh.this.bssjifcbliuubueddkh(var9)) {
                     class_2338 var4 = var9.method_24515().method_10062();
                     if (!bssjifcbliuubueddkh.this.bgjkpeqspygtxevmiaf.bzasaihdbjxonxhsoky("Burrow")) {
                        for (class_2350 var6 : class_2353.field_11062) {
                           bssjifcbliuubueddkh.this.bomwdkdmudkwvrzpafy.add(new bssjifcbliuubueddkh.benumylyzzmtucdkghr(var9, var4, var4.method_10093(var6)));
                        }
                     }

                     if (!bssjifcbliuubueddkh.this.bgjkpeqspygtxevmiaf.bzasaihdbjxonxhsoky("Surround")) {
                        bssjifcbliuubueddkh.this.bomwdkdmudkwvrzpafy.add(new bssjifcbliuubueddkh.benumylyzzmtucdkghr(var9, var4, var4));
                     }
                  }
               }

               bssjifcbliuubueddkh.this.bgbvawwsdhgslakewet = true;
            }

            int var7 = Math.min(
               bssjifcbliuubueddkh.this.bomwdkdmudkwvrzpafy.size(),
               bssjifcbliuubueddkh.this.bdkcyvtfndylczspiqg + bssjifcbliuubueddkh.this.bgqijxvthchrwbhdqms.bgchnprwtirmjdwzuhn()
            );

            while (bssjifcbliuubueddkh.this.bdkcyvtfndylczspiqg < var7) {
               bssjifcbliuubueddkh.this.bwbeotzlybxysooevie = bvophianfmxfommakaa.bkctflqpmnptkckehdv(
                  bssjifcbliuubueddkh.this.bwbeotzlybxysooevie,
                  bssjifcbliuubueddkh.this.bkctflqpmnptkckehdv(
                     (bssjifcbliuubueddkh.benumylyzzmtucdkghr)bssjifcbliuubueddkh.this.bomwdkdmudkwvrzpafy.get(bssjifcbliuubueddkh.this.bdkcyvtfndylczspiqg++)
                  )
               );
            }

            return new bcudvbdttacvnqiwvuu.bfxqezogxjgsojjjzvw(
               bssjifcbliuubueddkh.this.bdkcyvtfndylczspiqg >= bssjifcbliuubueddkh.this.bomwdkdmudkwvrzpafy.size(),
               bssjifcbliuubueddkh.this.bwbeotzlybxysooevie,
               bssjifcbliuubueddkh.this.bdkcyvtfndylczspiqg < bssjifcbliuubueddkh.this.bomwdkdmudkwvrzpafy.size()
                  ? "Checking candidate " + bssjifcbliuubueddkh.this.bdkcyvtfndylczspiqg + "/" + bssjifcbliuubueddkh.this.bomwdkdmudkwvrzpafy.size()
                  : "No safe enemy surround within visible native reach"
            );
         }
      }

      @Override
      public long bfxqezogxjgsojjjzvw(bvophianfmxfommakaa.benumylyzzmtucdkghr var1) {
         bdouxrpiozhfqfxdiem.bkctflqpmnptkckehdv var2 = bdouxrpiozhfqfxdiem.bgsqklnbowfskghjmzy();
         bssjifcbliuubueddkh.this.becsrhxnjudashmbvbu = var2 == null ? -1L : var2.sequence();
         return bceidagvmxdbokscogo.bsxubcxqdnuuobulofm(
            bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1687, bssjifcbliuubueddkh.bkctflqpmnptkckehdv(var1.block())
         );
      }

      @Override
      public bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr bkctflqpmnptkckehdv(bvophianfmxfommakaa.benumylyzzmtucdkghr var1, long var2) {
         class_2680 var4 = bssjifcbliuubueddkh.this.bgqurtxjxahwllrsdlj(bssjifcbliuubueddkh.bkctflqpmnptkckehdv(var1.block()));
         class_2680 var5 = bssjifcbliuubueddkh.this.brqsyqwyflxoznryvxc()
            ? bceidagvmxdbokscogo.bkctflqpmnptkckehdv(
               bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1687, bssjifcbliuubueddkh.bkctflqpmnptkckehdv(var1.block()), var2
            )
            : null;
         return new bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr(
            bssjifcbliuubueddkh.this.bkctflqpmnptkckehdv(var1),
            var4 != null,
            var4 != null && var4.method_45474(),
            var5 != null && var5.method_45474(),
            var5 != null,
            var4 != null && var4.equals(var1.state())
         );
      }

      @Override
      public bcudvbdttacvnqiwvuu.bvvjsfohvxmiundfxqx bvvjsfohvxmiundfxqx(bvophianfmxfommakaa.benumylyzzmtucdkghr var1) {
         class_2338 var2 = bssjifcbliuubueddkh.bkctflqpmnptkckehdv(var1.block());
         class_3965 var3 = bssjifcbliuubueddkh.this.bkctflqpmnptkckehdv(
            var2, bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_33571(), bssjifcbliuubueddkh.this.blmzburgbvzpgkqunuy()
         );
         if (var3 == null) {
            return this.bkctflqpmnptkckehdv(bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm.INVALID, "Lost a visible block face");
         } else {
            bssjifcbliuubueddkh.this.bagpzunnytrytsxhbjc = var3.method_17784();
            class_243 var4 = bssjifcbliuubueddkh.this.bagpzunnytrytsxhbjc.method_1020(bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_33571());
            float var5 = (float)Math.toDegrees(Math.atan2(var4.field_1350, var4.field_1352)) - 90.0F;
            float var6 = (float)(-Math.toDegrees(Math.atan2(var4.field_1351, Math.hypot(var4.field_1352, var4.field_1350))));
            bssjifcbliuubueddkh.this.bpbckjnjkmjpfubpxwx = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(var5);
            bssjifcbliuubueddkh.this.bqmydyyvhqqepkjvrfx = bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(var6);
            if (!bssjifcbliuubueddkh.this.benumylyzzmtucdkghr(var1)) {
               return this.bkctflqpmnptkckehdv(bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm.WAITING, "Waiting for mining ownership");
            } else {
               if (!bssjifcbliuubueddkh.this.bvdcctpxqlpotymoziv.bmwcsftxhkayxvxszyk()) {
                  bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl
                     .field_1724
                     .method_36456(
                        bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_36454()
                           + class_3532.method_15363(
                              class_3532.method_15393(var5 - bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_36454()),
                              -bssjifcbliuubueddkh.this.blkabfqqmetcfuhyrhg.bxnuxyapljbjsoudumb(),
                              bssjifcbliuubueddkh.this.blkabfqqmetcfuhyrhg.bxnuxyapljbjsoudumb()
                           )
                     );
                  bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl
                     .field_1724
                     .method_36457(
                        class_3532.method_15363(
                           bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_36455()
                              + class_3532.method_15363(
                                 var6 - bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_36455(),
                                 -bssjifcbliuubueddkh.this.blkabfqqmetcfuhyrhg.bxnuxyapljbjsoudumb(),
                                 bssjifcbliuubueddkh.this.blkabfqqmetcfuhyrhg.bxnuxyapljbjsoudumb()
                              ),
                           -90.0F,
                           90.0F
                        )
                     );
               }

               if (bssjifcbliuubueddkh.this.bbbodwupmbycuqanaig.bmwcsftxhkayxvxszyk()) {
                  com.bulletclient.client.module.bvvjsfohvxmiundfxqx var7 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
                     .bxdxhihvtwqgjhczqsu("AutoTool");
                  if (var7 != null && var7.blnkycjhotsdbmeggss()) {
                     if (bssjifcbliuubueddkh.this.bzyagshizlzjlfwqpby < 0) {
                        bssjifcbliuubueddkh.this.bzyagshizlzjlfwqpby = bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
                        bssjifcbliuubueddkh.this.bqvekaesnfmhqvqoavb = bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972();
                     }

                     bpoprtrqzpqessmnhjs var8 = com.bulletclient.client.module.modules.player.bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr(
                        var2, bssjifcbliuubueddkh.this
                     );
                     bssjifcbliuubueddkh.this.bhyjbvmdbusyktsroac = bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
                     if (bssjifcbliuubueddkh.this.bhyjbvmdbusyktsroac != bssjifcbliuubueddkh.this.bzyagshizlzjlfwqpby) {
                        bssjifcbliuubueddkh.this.bqonzdutbxjacowroxo = bssjifcbliuubueddkh.this.bhyjbvmdbusyktsroac;
                        bssjifcbliuubueddkh.this.bsmtpduhnxcfocumwen = bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972();
                     }

                     if (!var8.ready()) {
                        return this.bkctflqpmnptkckehdv(
                           var8.bnasjhgbjcbpsuflnrj() ? bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm.INVALID : bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm.WAITING,
                           var8.reason()
                        );
                     }
                  } else if (!this.bsxubcxqdnuuobulofm(var1)) {
                     return this.bkctflqpmnptkckehdv(bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm.WAITING, "Preparing the owned hotbar tool");
                  }
               }

               if (bssjifcbliuubueddkh.this.benumylyzzmtucdkghr(var1)
                  && bssjifcbliuubueddkh.this.bkctflqpmnptkckehdv(
                     bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_6047(), (class_2680)var1.state()
                  )) {
                  bssjifcbliuubueddkh.this.bhyjbvmdbusyktsroac = bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
                  if (((MultiPlayerGameModeAccessor)bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1761).bullet$getCarriedIndex()
                     != bssjifcbliuubueddkh.this.bhyjbvmdbusyktsroac) {
                     return this.bkctflqpmnptkckehdv(bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm.WAITING, "Waiting for native carried-slot readiness");
                  } else {
                     bdouxrpiozhfqfxdiem.bkctflqpmnptkckehdv var12 = bdouxrpiozhfqfxdiem.bgsqklnbowfskghjmzy();
                     if (var12 != null && var12.sequence() > bssjifcbliuubueddkh.this.becsrhxnjudashmbvbu && var12.pose() != null) {
                        bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var13 = var12.pose();
                        if (Double.isFinite(var13.x())
                           && Double.isFinite(var13.y())
                           && Double.isFinite(var13.z())
                           && Double.isFinite(var13.eyeHeight())
                           && Float.isFinite(var13.yaw())
                           && Float.isFinite(var13.pitch())) {
                           class_243 var9 = new class_243(var13.x(), var13.y() + var13.eyeHeight(), var13.z());
                           class_243 var10 = var9.method_1019(
                              class_243.method_1030(var13.pitch(), var13.yaw()).method_1021(bssjifcbliuubueddkh.this.blmzburgbvzpgkqunuy())
                           );
                           blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv var11 = blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(
                                 bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1687, 128
                              )
                              .bkctflqpmnptkckehdv(var9, var10, class_3960.field_17559, bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724);
                           bssjifcbliuubueddkh.this.bollnxerptbkendvpqf = var11.status() == blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.BLOCKED
                                 && var11.hit().method_17777().equals(var2)
                              ? var11.hit()
                              : null;
                           return this.bkctflqpmnptkckehdv(
                              bssjifcbliuubueddkh.this.bollnxerptbkendvpqf != null
                                 ? bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm.READY
                                 : bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm.WAITING,
                              "Waiting for the admitted block ray"
                           );
                        } else {
                           return this.bkctflqpmnptkckehdv(bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm.WAITING, "Movement look is unavailable");
                        }
                     } else {
                        return this.bkctflqpmnptkckehdv(bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm.WAITING, "Waiting for admitted movement look");
                     }
                  }
               } else {
                  return this.bkctflqpmnptkckehdv(bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm.INVALID, "A suitable hotbar tool is required");
               }
            }
         }
      }

      private boolean bsxubcxqdnuuobulofm(bvophianfmxfommakaa.benumylyzzmtucdkghr var1) {
         int var2 = bssjifcbliuubueddkh.this.bupjcdexpmkvgzzrtxp((class_2680)var1.state());
         if (var2 < 0) {
            return false;
         } else {
            int var3 = bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
            if (var2 == var3) {
               bssjifcbliuubueddkh.this.bhyjbvmdbusyktsroac = var2;
               return true;
            } else if (bssjifcbliuubueddkh.this.benumylyzzmtucdkghr(var1)
               && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
                  bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724,
                  bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1687,
                  bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.method_1562().method_48296()
               )) {
               if (bssjifcbliuubueddkh.this.bzyagshizlzjlfwqpby < 0) {
                  bssjifcbliuubueddkh.this.bzyagshizlzjlfwqpby = var3;
                  bssjifcbliuubueddkh.this.bqvekaesnfmhqvqoavb = bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972();
               }

               bssjifcbliuubueddkh.this.bqonzdutbxjacowroxo = var2;
               bssjifcbliuubueddkh.this.bsmtpduhnxcfocumwen = bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl
                  .field_1724
                  .method_31548()
                  .method_5438(var2)
                  .method_7972();
               byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(
                  bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724, bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1687, var2, "AutoCity"
               );
               bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var2);
               bssjifcbliuubueddkh.this.bhyjbvmdbusyktsroac = var2;
               return false;
            } else {
               return false;
            }
         }
      }

      @Override
      public boolean bkctflqpmnptkckehdv(bvophianfmxfommakaa.benumylyzzmtucdkghr var1, boolean var2) {
         if (bssjifcbliuubueddkh.this.benumylyzzmtucdkghr(var1)
            && bssjifcbliuubueddkh.this.bollnxerptbkendvpqf != null
            && bssjifcbliuubueddkh.this.bollnxerptbkendvpqf.method_17777().equals(bssjifcbliuubueddkh.bkctflqpmnptkckehdv(var1.block()))) {
            MultiPlayerGameModeAccessor var3 = (MultiPlayerGameModeAccessor)bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1761;
            if (!bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1761.method_2923()
               || bssjifcbliuubueddkh.this.blsrtwvipixayzfsdxk
                  && bssjifcbliuubueddkh.bkctflqpmnptkckehdv(var1.block()).equals(var3.bullet$getDestroyBlockPos())) {
               bssjifcbliuubueddkh.this.blsrtwvipixayzfsdxk = true;
               boolean var4 = var2
                  ? bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl
                     .field_1761
                     .method_2910(bssjifcbliuubueddkh.bkctflqpmnptkckehdv(var1.block()), bssjifcbliuubueddkh.this.bollnxerptbkendvpqf.method_17780())
                  : bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl
                     .field_1761
                     .method_2902(bssjifcbliuubueddkh.bkctflqpmnptkckehdv(var1.block()), bssjifcbliuubueddkh.this.bollnxerptbkendvpqf.method_17780());
               if (var4 && bssjifcbliuubueddkh.this.benumylyzzmtucdkghr(var1)) {
                  bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1724.method_6104(class_1268.field_5808);
               }

               return var4;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }

      @Override
      public void bkctflqpmnptkckehdv(bvophianfmxfommakaa.bfxqezogxjgsojjjzvw var1, bvophianfmxfommakaa.benumylyzzmtucdkghr var2, long var3, boolean var5) {
         try {
            boolean var6 = bssjifcbliuubueddkh.this.brqsyqwyflxoznryvxc() && var1 != null && var1.same(this.scene());
            if (!bssjifcbliuubueddkh.this.bxdnvlatwcublwtoxbg && var6 && bssjifcbliuubueddkh.this.blsrtwvipixayzfsdxk && var2 != null) {
               class_2338 var7 = ((MultiPlayerGameModeAccessor)bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1761).bullet$getDestroyBlockPos();
               if (bvophianfmxfommakaa.bkctflqpmnptkckehdv(
                  var1,
                  this.scene(),
                  var2.block(),
                  var7 == null ? null : bssjifcbliuubueddkh.barmyywqevseuzkmjfd(var7),
                  bssjifcbliuubueddkh.this.blsrtwvipixayzfsdxk,
                  com.bulletclient.client.util.bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(bssjifcbliuubueddkh.this),
                  bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1761.method_2923()
               )) {
                  bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1761.method_2925();
               }
            }

            if (var6 && var2 != null && var3 >= 0L) {
               bceidagvmxdbokscogo.benumylyzzmtucdkghr(
                  bssjifcbliuubueddkh.this.bxlmatrogqhhngijwkl.field_1687, bssjifcbliuubueddkh.bkctflqpmnptkckehdv(var2.block()), var3
               );
            }

            if (var5
               && bssjifcbliuubueddkh.this.bfqqfazykhfftlhucbf.bmwcsftxhkayxvxszyk()
               && var6
               && bssjifcbliuubueddkh.this.bqonzdutbxjacowroxo >= 0
               && bssjifcbliuubueddkh.this.bzyagshizlzjlfwqpby >= 0
               && bssjifcbliuubueddkh.this.bzyagshizlzjlfwqpby != bssjifcbliuubueddkh.this.bqonzdutbxjacowroxo) {
               bssjifcbliuubueddkh.this.betqbtmzvvdkgfeyvpn = new bxqegnymqbwnrqvpjqo.bkctflqpmnptkckehdv(
                  var1,
                  bssjifcbliuubueddkh.this.bzyagshizlzjlfwqpby,
                  bssjifcbliuubueddkh.this.bqonzdutbxjacowroxo,
                  bssjifcbliuubueddkh.this.bqvekaesnfmhqvqoavb,
                  bssjifcbliuubueddkh.this.bsmtpduhnxcfocumwen
               );
            }
         } finally {
            bssjifcbliuubueddkh.this.bhkwdhnyxmfqwtgjiux();
            if (bssjifcbliuubueddkh.this.betqbtmzvvdkgfeyvpn == null) {
               com.bulletclient.client.util.bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(bssjifcbliuubueddkh.this);
            } else {
               bssjifcbliuubueddkh.bbmkgkuhbglusjiietw();
            }
         }
      }

      @Override
      public void benumylyzzmtucdkghr(String var1, boolean var2) {
         if (!bssjifcbliuubueddkh.this.bxdnvlatwcublwtoxbg && bssjifcbliuubueddkh.this.bcegkuhgrmydzajylsm() && bssjifcbliuubueddkh.this.brqsyqwyflxoznryvxc()) {
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(bssjifcbliuubueddkh.this, var1);
         }

         if (bssjifcbliuubueddkh.this.bxinoqzkznlxrsfwpll()) {
            bssjifcbliuubueddkh.this.blyosljivckuietwish();
         }
      }

      private bcudvbdttacvnqiwvuu.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm var1, String var2) {
         return new bcudvbdttacvnqiwvuu.bvvjsfohvxmiundfxqx(var1, var2);
      }
   }
}
