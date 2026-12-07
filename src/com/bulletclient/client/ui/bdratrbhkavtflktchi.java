package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.util.bcpyxyuobgyvcxqhceh;
import com.bulletclient.client.util.bdbvqfgrrnlykvtdejv;
import com.bulletclient.client.util.bmvcicxvrzrtqyzcpvy;
import com.bulletclient.client.util.bwssdshpmgxymetfwqn;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5348;
import org.joml.Matrix3x2fStack;

public final class bdratrbhkavtflktchi extends class_437 implements bqvfnbleutdmpguxhqn, com.bulletclient.client.ui.bvvjsfohvxmiundfxqx {
   private static final Set<String> bjhqrkouqhnvnmhgont = Set.of(
      "box",
      "box_style",
      "box_gradient",
      "show_name",
      "health_bar",
      "show_held_item",
      "tracer",
      "tracer_gradient",
      "tracer_width",
      "tracker",
      "show_health",
      "health_position",
      "main_hand",
      "offhand",
      "armor",
      "distance",
      "ignore_team",
      "through_walls",
      "max_distance"
   );
   private static final Set<String> bwqekihrtrnjgzorplh = Set.of(
      "color", "gradient_color", "filled", "highlight", "health_text", "info_scale", "distance_colors", "rainbow", "alpha"
   );
   private final com.bulletclient.client.module.bvvjsfohvxmiundfxqx bhjzwnojqpuevahnwhw;
   private final class_437 bcdxrgmaghzveedhmxl;
   private final bdweqfedteebsuatzjt brmoceonylnhgwsciie;
   private final com.bulletclient.client.compat.anubis.module.impl.render.brtrqdjaojhkiehriqq byhtxqlzfnygkwnwuhf;
   private boolean bsedkacspsdglnearhy;
   private String bcvhrncigkobkwvxxev;
   private com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw bkuxnjgyoryvgmtfwvi;
   private String bblgwuszctawqjtcypq;
   private final com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu bmjmduygjaabgorafrh;
   private final bdratrbhkavtflktchi.bkctflqpmnptkckehdv bdqysipxtlvndksolwc = new bdratrbhkavtflktchi.bkctflqpmnptkckehdv();
   private final bdratrbhkavtflktchi.bvvjsfohvxmiundfxqx bynkrqafgyewsorilnq;
   private final bdratrbhkavtflktchi.bvvjsfohvxmiundfxqx bqbyyeehbbyaqwzgwxq;
   private final com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu bwlvhjehbgwqidgetkf;
   private final com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu btytguipfeiglczoitr;
   private final com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu btnyryrzqyetqlhctwa;
   private final com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu biisgkiypacdgkqdibb;
   private final com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu bzhcfkgwmqmrfzykrjr;
   private final com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu bryukejuglvwywnztpm;
   private final com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu bhierqugeakejmohhor;
   private final bebkbgiicfwcoxzhjvh biotjndzcyugcxyirhp = new bebkbgiicfwcoxzhjvh();
   private final List<com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs> bocevcjxtmwogjgrwwh = new ArrayList();
   private final List<com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu> bevyipniazkbxgcmywb = new ArrayList();
   private final com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw bklwabnxlutwyrmkhxx = new com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw(
      () -> this.biubnmwhjxaufwponuv
   );
   private final com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz bhnrcmyywerlrrwfbvr = new bdratrbhkavtflktchi.bgwhwihbukxgcmfkmlw();
   private com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu bxoeddnbzqckknnvuml;
   private final List<com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz> brrzkjroivigoqfmvym = new ArrayList();
   private final bdratrbhkavtflktchi.benumylyzzmtucdkghr[] becxqpkycyggkbeyzgm = new bdratrbhkavtflktchi.benumylyzzmtucdkghr[]{
      new bdratrbhkavtflktchi.benumylyzzmtucdkghr(), new bdratrbhkavtflktchi.benumylyzzmtucdkghr(), new bdratrbhkavtflktchi.benumylyzzmtucdkghr()
   };
   private final com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz bpwngtjiyejmtjcojhh;
   private final com.bulletclient.client.ui.component.bimobfjadcpavqmkrgb bayvwctpvlnqwfnpahc;
   private final bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw biubnmwhjxaufwponuv = bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.CARDS;
   private float bavulbzacwxhuaqwlmj = 1.0F;
   private boolean bkikcdizjwztqldggtu;
   private final bqyxddazzmwxujpdztu bwdpfiiqrnlkymirjgt = new bqyxddazzmwxujpdztu();
   private int bjftbyftuybscqrwbmc = 1;
   private int bfeqsqqipotwdfilzjo = 1;
   private int bwvbkhslngxpehgyiqy = 348;
   private int bhpcredhbbvlqsukkub;
   private int bouohommwjqzvzvrlvq;
   private class_327 blmpnrkifulhsrjetxk;
   private class_327 beaxprkpboqqkiqzdwd;
   private int bogghfnqjgqnupxyyzg = -1;
   private bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv bzqbxhjepnmnwtaxjwm;
   private int behcyakpjhcjirbzmmw;
   private int bqlvkutwslrymeyqkah;

   public bdratrbhkavtflktchi(final com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1, class_437 var2) {
      super(class_2561.method_43470(com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(var1.bbmhjtpwzmcvrguvfwy())));
      this.bhjzwnojqpuevahnwhw = var1;
      this.bcdxrgmaghzveedhmxl = var2;
      this.byhtxqlzfnygkwnwuhf = var1 instanceof com.bulletclient.client.compat.anubis.module.impl.render.brtrqdjaojhkiehriqq var3 ? var3 : null;
      this.brmoceonylnhgwsciie = new bdweqfedteebsuatzjt(
         var1::bdufqhzjbgjxpbgukyb,
         this::bqvdvpmbaqjnapcphxm,
         var1x -> com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bkctflqpmnptkckehdv(var1, var1x),
         var2x -> com.bulletclient.client.module.bsxubcxqdnuuobulofm.bppcmjrmxvophcgjrur(var2x)
            && (this.byhtxqlzfnygkwnwuhf == null || !this.byhtxqlzfnygkwnwuhf.byjelzpbojcrbjcccwc(var2x))
            && !(var1 instanceof com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw var3x && var3x.bckkgzckssokflycpoy(var2x)),
         () -> com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.brtrqdjaojhkiehriqq(var1)
      );
      this.bwlvhjehbgwqidgetkf = this.bkctflqpmnptkckehdv("Main", false, true);
      this.btytguipfeiglczoitr = this.bkctflqpmnptkckehdv("Settings", false, true);
      this.btnyryrzqyetqlhctwa = this.bkctflqpmnptkckehdv("Appearance", false, true);
      this.biisgkiypacdgkqdibb = this.bkctflqpmnptkckehdv("Advanced", true, true);
      this.bzhcfkgwmqmrfzykrjr = this.bkctflqpmnptkckehdv("Module actions", false, true);
      this.bryukejuglvwywnztpm = this.bkctflqpmnptkckehdv("Color", false, true);
      boolean var10 = var1 instanceof com.bulletclient.client.module.modules.misc.bvgzgwrclrwtmyyzdmz;
      this.bhierqugeakejmohhor = this.bkctflqpmnptkckehdv(var10 ? "Visibility" : "Hide from Module List", false, true);
      if (var1 instanceof com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek) {
         this.bhierqugeakejmohhor.bfxqezogxjgsojjjzvw(new com.bulletclient.client.ui.component.bgqurtxjxahwllrsdlj(var1, ConfigManager::save));
      } else {
         com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw var4 = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
            var10 ? "Exclude from Arraylist" : "Hide from Module List", false
         ) {
            @Override
            public boolean bmwcsftxhkayxvxszyk() {
               return !var1.bbwluwvbnlkfmhisxfy();
            }

            @Override
            public void bdyoawrbljahdmcyqqi(boolean var1x) {
               var1.bxdqzobyltkxlokvcvp(!var1x);
            }

            @Override
            public void bcrjzecsrhrdfmjliwi() {
               this.bdyoawrbljahdmcyqqi(!this.bmwcsftxhkayxvxszyk());
            }

            @Override
            public void bobwzwehhhdsnmvhjhg() {
               this.bdyoawrbljahdmcyqqi(false);
            }
         };
         this.bhierqugeakejmohhor
            .benumylyzzmtucdkghr(new com.bulletclient.client.ui.component.bdmvtagzavpyabgrtov(var4, () -> this.biubnmwhjxaufwponuv, ConfigManager::save));
      }

      if (this.byhtxqlzfnygkwnwuhf != null) {
         this.bwlvhjehbgwqidgetkf
            .benumylyzzmtucdkghr(
               new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs(
                  "Manage Waypoints", null, this.byhtxqlzfnygkwnwuhf::blqnxlzmljxnpwphjcs, () -> this.biubnmwhjxaufwponuv
               )
            );
         this.bwlvhjehbgwqidgetkf
            .benumylyzzmtucdkghr(
               new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs(
                  "Add Waypoint Here", null, this.byhtxqlzfnygkwnwuhf::bacfhdstxyiqhxfsfqv, () -> this.biubnmwhjxaufwponuv
               )
            );
      }

      this.bwlvhjehbgwqidgetkf.benumylyzzmtucdkghr(new bdratrbhkavtflktchi.bvvjsfohvxmiundfxqx(bdratrbhkavtflktchi.bsxubcxqdnuuobulofm.STATE));
      this.bynkrqafgyewsorilnq = new bdratrbhkavtflktchi.bvvjsfohvxmiundfxqx(bdratrbhkavtflktchi.bsxubcxqdnuuobulofm.TOGGLE_KEY);
      this.bwlvhjehbgwqidgetkf.benumylyzzmtucdkghr(this.bynkrqafgyewsorilnq);
      this.bqbyyeehbbyaqwzgwxq = this.byhtxqlzfnygkwnwuhf == null
         ? null
         : new bdratrbhkavtflktchi.bvvjsfohvxmiundfxqx(bdratrbhkavtflktchi.bsxubcxqdnuuobulofm.WAYPOINT_ADD_KEY);
      if (this.bqbyyeehbbyaqwzgwxq != null) {
         this.bwlvhjehbgwqidgetkf.benumylyzzmtucdkghr(this.bqbyyeehbbyaqwzgwxq);
      }

      com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs var11 = new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs(
         "Reset Settings", "Are you sure?", () -> {
            var1.brunfjlqjtmxsooqzzx().forEach(com.bulletclient.client.module.setting.bssjifcbliuubueddkh::bobwzwehhhdsnmvhjhg);
            this.bxiiwilzluecuzowieb();
            ConfigManager.save();
         }, () -> this.biubnmwhjxaufwponuv
      );
      this.bocevcjxtmwogjgrwwh.add(var11);
      this.bwlvhjehbgwqidgetkf.benumylyzzmtucdkghr(var11);
      this.bmjmduygjaabgorafrh = this.bkctflqpmnptkckehdv("Bindings", false, true);
      this.bmjmduygjaabgorafrh.bfxqezogxjgsojjjzvw(this.bdqysipxtlvndksolwc);
      if (var1 instanceof com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr var5) {
         this.bpwngtjiyejmtjcojhh = new com.bulletclient.client.ui.component.bfxqezogxjgsojjjzvw(var5);
      } else if (var1 instanceof com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp var6) {
         this.bpwngtjiyejmtjcojhh = new com.bulletclient.client.ui.component.bdyoawrbljahdmcyqqi(var6);
      } else if (var1 instanceof com.bulletclient.client.module.modules.render.brtrqdjaojhkiehriqq var7) {
         this.bpwngtjiyejmtjcojhh = new com.bulletclient.client.ui.component.brtrqdjaojhkiehriqq(var7);
      } else if (var1 instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw) {
         this.bpwngtjiyejmtjcojhh = new com.bulletclient.client.ui.component.btktsyzjpevueiiqpxe(var1, true);
      } else if (var1 instanceof com.bulletclient.client.module.modules.render.bqvfnbleutdmpguxhqn) {
         this.bpwngtjiyejmtjcojhh = new com.bulletclient.client.ui.component.btktsyzjpevueiiqpxe(var1);
      } else if (var1 instanceof com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv var8) {
         this.bpwngtjiyejmtjcojhh = new com.bulletclient.client.ui.component.bkctflqpmnptkckehdv(var8);
      } else if (var1 instanceof com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek var9) {
         this.bpwngtjiyejmtjcojhh = new com.bulletclient.client.ui.component.barmyywqevseuzkmjfd(var9);
      } else if (!(var1 instanceof com.bulletclient.client.module.modules.render.bylqppvrivjcegolaag)
         && !(var1 instanceof com.bulletclient.client.module.modules.render.bszckwcugsbsuzhekpq)) {
         this.bpwngtjiyejmtjcojhh = null;
      } else {
         this.bpwngtjiyejmtjcojhh = new com.bulletclient.client.ui.component.bhxqotgssmnhsolyerz(var1);
      }

      this.bayvwctpvlnqwfnpahc = this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.bhxqotgssmnhsolyerz var12
         ? var12.bqyodzgymilkptufdrf()
         : null;
      this.bsbuihdmcxbpgiaplce();
      if (!this.bklwabnxlutwyrmkhxx.bwsrjvjsfweibunzlcu()) {
         this.bryukejuglvwywnztpm.bfxqezogxjgsojjjzvw(this.bklwabnxlutwyrmkhxx);
      }

      if (!this.btytguipfeiglczoitr.bwsrjvjsfweibunzlcu()) {
         this.bevyipniazkbxgcmywb.add(this.btytguipfeiglczoitr);
      }

      if (!this.btnyryrzqyetqlhctwa.bwsrjvjsfweibunzlcu()) {
         this.bevyipniazkbxgcmywb.add(this.btnyryrzqyetqlhctwa);
      }

      if (!this.biisgkiypacdgkqdibb.bwsrjvjsfweibunzlcu()) {
         this.bevyipniazkbxgcmywb.add(this.biisgkiypacdgkqdibb);
      }

      this.brrzkjroivigoqfmvym.add(this.bwlvhjehbgwqidgetkf);
      if (var1 instanceof com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek) {
         this.brrzkjroivigoqfmvym.add(this.bhierqugeakejmohhor);
      }

      this.brrzkjroivigoqfmvym.addAll(this.bevyipniazkbxgcmywb);
      this.brrzkjroivigoqfmvym.add(this.bzhcfkgwmqmrfzykrjr);
      if (!this.bryukejuglvwywnztpm.bwsrjvjsfweibunzlcu()) {
         this.brrzkjroivigoqfmvym.add(this.bryukejuglvwywnztpm);
      }

      if (this.bpwngtjiyejmtjcojhh != null) {
         this.brrzkjroivigoqfmvym.add(this.bpwngtjiyejmtjcojhh);
      }

      if (!(var1 instanceof com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek)) {
         this.brrzkjroivigoqfmvym.add(this.bhierqugeakejmohhor);
      }

      this.bxgvgcxphnyvcqyejkb();
   }

   private com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu bkctflqpmnptkckehdv(String var1, boolean var2, boolean var3) {
      return new com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu(var1, false, true, () -> this.biubnmwhjxaufwponuv);
   }

   private void bkctflqpmnptkckehdv(com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs var1) {
      this.bocevcjxtmwogjgrwwh.add(var1);
      this.bzhcfkgwmqmrfzykrjr.benumylyzzmtucdkghr(var1);
   }

   private void bxiiwilzluecuzowieb() {
      this.biotjndzcyugcxyirhp.close();
      this.bocevcjxtmwogjgrwwh.forEach(com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs::bvwgbqjqjjnhvuuszyc);
      this.bzhcfkgwmqmrfzykrjr.bjuvotlyyzjjymyspgr();
   }

   private void bsbuihdmcxbpgiaplce() {
      List var1 = this.bhjzwnojqpuevahnwhw.brunfjlqjtmxsooqzzx();
      List var2 = bzujzkwqutjsgvveokp(var1);
      LinkedHashMap var3 = new LinkedHashMap();
      if (var1 != null) {
         for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var5 : var1) {
            if (!blklinadntqrwjehngz.bkctflqpmnptkckehdv(this.bhjzwnojqpuevahnwhw.bbmhjtpwzmcvrguvfwy(), var5)
               && (!(this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw) || !var5.id().equals("appearance"))
               && this.byhtxqlzfnygkwnwuhf == null
               && !(this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv)
               && !(this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr)
               && !(this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp)) {
               if (var5 instanceof com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var6) {
                  if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw
                     && var5.id().equals("gradient_color")) {
                     com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw var7 = new com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw(
                        () -> this.biubnmwhjxaufwponuv
                     );
                     var7.brtrqdjaojhkiehriqq(var6);
                     this.btytguipfeiglczoitr.benumylyzzmtucdkghr(var7);
                  } else {
                     this.bklwabnxlutwyrmkhxx.brtrqdjaojhkiehriqq(var6);
                  }
               } else if (!(this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw)
                  || bjhqrkouqhnvnmhgont.contains(var5.id())
                  || bwqekihrtrnjgzorplh.contains(var5.id())) {
                  Object var24;
                  if (var2.contains(var5)) {
                     if (var5 != var2.getFirst()) {
                        continue;
                     }

                     var24 = com.bulletclient.client.ui.component.bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(var2, () -> this.biubnmwhjxaufwponuv);
                  } else {
                     var24 = this.bssjifcbliuubueddkh(var5);
                  }

                  if (var24 != null) {
                     if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw
                        && bwqekihrtrnjgzorplh.contains(var5.id())) {
                        this.btnyryrzqyetqlhctwa.benumylyzzmtucdkghr((com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz)var24);
                     } else if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw) {
                        this.btytguipfeiglczoitr.benumylyzzmtucdkghr((com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz)var24);
                     } else {
                        com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu var25 = (com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu)var3.computeIfAbsent(
                           blklinadntqrwjehngz.btewvctgzwuxdhjclwb(var5),
                           var1x -> "Rotations".equals(var1x)
                              ? new com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu(var1x, true, false, () -> this.biubnmwhjxaufwponuv)
                              : this.bkctflqpmnptkckehdv(var1x, false, true)
                        );
                        var25.benumylyzzmtucdkghr((com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz)var24);
                        if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw var8
                           && var5.id().equals("activation")) {
                           var25.benumylyzzmtucdkghr(new bdratrbhkavtflktchi.bfxqezogxjgsojjjzvw(var8));
                        }
                     }
                  }
               }
            }
         }
      }

      this.bevyipniazkbxgcmywb.addAll(var3.values());
      if (this.byhtxqlzfnygkwnwuhf != null && var1 != null) {
         this.bimobfjadcpavqmkrgb(var1);
      }

      if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv var10 && var1 != null) {
         this.bkctflqpmnptkckehdv(var10, var1);
      }

      if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr var11 && var1 != null) {
         this.bkctflqpmnptkckehdv(var11, var1);
      }

      if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp && var1 != null) {
         this.brdmrfeixepxqautxdi(var1);
      }

      if (this.bhjzwnojqpuevahnwhw.bhlbjwbsffigvldrbic() != null) {
         this.bkctflqpmnptkckehdv(new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs("Edit Position", null, () -> {
            bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
            this.field_22787.method_1507(new btaomodwytqnozbssan(this.bhjzwnojqpuevahnwhw, this));
         }, () -> this.biubnmwhjxaufwponuv));
      }

      if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.combat.bzmjafghqhyoewxwcdt var12) {
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs(
               "Reset Pop Counters", "Click again to reset", var12::bbezwcukhraakepzoqs, () -> this.biubnmwhjxaufwponuv
            )
         );
      }

      if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var13) {
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs("Load Schematic", null, var13::bhajhbzmofsbqgyuiwa, () -> this.biubnmwhjxaufwponuv)
         );
         this.bkctflqpmnptkckehdv(new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs("Start / Resume Build", null, () -> {
            if (!this.bhjzwnojqpuevahnwhw.blnkycjhotsdbmeggss()) {
               this.bhjzwnojqpuevahnwhw.setEnabled(true);
            }

            var13.bmurecbhdfnchnhouej();
         }, () -> this.biubnmwhjxaufwponuv));
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs("Pause Build", null, var13::bbcjzsqvhmuwyulqhpe, () -> this.biubnmwhjxaufwponuv)
         );
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs(
               "Stop / Reset Build", "Click again to discard this job", var13::behrvpkqizzhuviibro, () -> this.biubnmwhjxaufwponuv
            )
         );
      }

      if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.player.benumylyzzmtucdkghr var14) {
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs("Set Corner A", null, var14::bhctymjylusmavgcksv, () -> this.biubnmwhjxaufwponuv)
         );
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs("Set Corner B", null, var14::bouerdkdjcnxaeztmjy, () -> this.biubnmwhjxaufwponuv)
         );
         this.bkctflqpmnptkckehdv(new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs("Start / Resume Mine", null, () -> {
            if (!this.bhjzwnojqpuevahnwhw.blnkycjhotsdbmeggss()) {
               this.bhjzwnojqpuevahnwhw.setEnabled(true);
            }

            var14.bvvyqgfjbqncfbsiakk();
         }, () -> this.biubnmwhjxaufwponuv));
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs("Pause Mine", null, var14::btbtzivbzvkhofwcpyp, () -> this.biubnmwhjxaufwponuv)
         );
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs("Stop Mine", null, var14::bhuxhnxxrbwerwqeisb, () -> this.biubnmwhjxaufwponuv)
         );
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs(
               "Reset Selection", "Click again to clear the selection", var14::bvqxuoxxvxvoisjcjwt, () -> this.biubnmwhjxaufwponuv
            )
         );
      }

      if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.donutsmp.bvgzgwrclrwtmyyzdmz var15) {
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs(
               "Open Map", null, () -> var15.bvvjsfohvxmiundfxqx(this), () -> this.biubnmwhjxaufwponuv
            )
         );
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs(
               "Confirm Real Coordinates",
               "Only if server coordinate randomization is OFF. Click again to confirm this session",
               var15::bhlwkrzpjewtpletlwv,
               () -> this.biubnmwhjxaufwponuv
            )
         );
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs(
               "Use Session Coordinates", null, var15::bgslahrjvocvtyctelt, () -> this.biubnmwhjxaufwponuv
            )
         );
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs(
               "Clear Current Map", "Click again to delete this map's terrain and findings", var15::bsryopygqrugauhguwi, () -> this.biubnmwhjxaufwponuv
            )
         );
      }

      if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.donutsmp.bupjcdexpmkvgzzrtxp var16) {
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs(
               "Open Explored Map",
               null,
               () -> {
                  if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("ExploredMap") instanceof com.bulletclient.client.module.modules.donutsmp.bvgzgwrclrwtmyyzdmz var1x
                     )
                   {
                     var1x.bvvjsfohvxmiundfxqx(this);
                  }
               },
               () -> this.biubnmwhjxaufwponuv
            )
         );
         this.bkctflqpmnptkckehdv(new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs("Save Position", null, () -> {
            if (!this.bhjzwnojqpuevahnwhw.blnkycjhotsdbmeggss()) {
               this.bhjzwnojqpuevahnwhw.setEnabled(true);
            }

            var16.begyopykbelteqbkgsa();
         }, () -> this.biubnmwhjxaufwponuv));
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs("Save Target", null, var16::biyadfqvckxiwgdtxgb, () -> this.biubnmwhjxaufwponuv)
         );
         this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.ui.component.bmxhdmsyyewusypwexs(
               "Clear This World", "Click again to delete this world's pins", var16::bzapuqxvybvksvnahhy, () -> this.biubnmwhjxaufwponuv
            )
         );
      }
   }

   private static List<com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw> bzujzkwqutjsgvveokp(
      List<com.bulletclient.client.module.setting.bssjifcbliuubueddkh> var0
   ) {
      if (var0 == null) {
         return List.of();
      } else {
         List var1 = var0.stream()
            .filter(var0x -> var0x instanceof com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw && var0x.id().matches("hotbar_slot_[1-9]"))
            .map(com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw.class::cast)
            .sorted(Comparator.comparing(com.bulletclient.client.module.setting.bssjifcbliuubueddkh::id))
            .toList();
         if (var1.size() != 9) {
            return List.of();
         } else {
            for (int var2 = 0; var2 < var1.size(); var2++) {
               if (!((com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw)var1.get(var2)).id().equals("hotbar_slot_" + (var2 + 1))) {
                  return List.of();
               }
            }

            return var1;
         }
      }
   }

   private com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz bssjifcbliuubueddkh(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1) {
      if (var1 instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var2 && var1.id().equals("hotbar_slots")) {
         return new com.bulletclient.client.ui.component.bzkstwxwvmfnbzwwxya(
            var2::bgchnprwtirmjdwzuhn, var2::bvgzgwrclrwtmyyzdmz, () -> this.biubnmwhjxaufwponuv
         );
      } else {
         return !(var1 instanceof com.bulletclient.client.module.setting.benumylyzzmtucdkghr)
               && !(var1 instanceof com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw)
               && !(var1 instanceof com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw)
               && !(var1 instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq)
               && !(var1 instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz)
               && !(var1 instanceof com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr)
            ? null
            : this.bkctflqpmnptkckehdv(var1, () -> {});
      }
   }

   private void bimobfjadcpavqmkrgb(List<com.bulletclient.client.module.setting.bssjifcbliuubueddkh> var1) {
      com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu var2 = this.bkctflqpmnptkckehdv("Markers", true, true);
      com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu var3 = this.bkctflqpmnptkckehdv("Visibility", true, true);
      com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu var4 = this.bkctflqpmnptkckehdv("Saving", true, false);
      com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw var5 = new com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw(
         () -> this.biubnmwhjxaufwponuv
      );

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var7 : var1) {
         if (var7 instanceof com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var8) {
            var5.brtrqdjaojhkiehriqq(var8);
         } else {
            String var14 = var7.id().replace('-', '_');

            com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu var9 = switch (var14) {
               case "private_book", "add_here", "add_key", "soft_beacon_palette" -> null;
               case "marker_colors", "show_distance", "show_coordinates", "world_beacon", "scale" -> var2;
               case "max_distance", "hide_within", "other_dimension", "show_friend_waypoints" -> var3;
               case "coordinate_storage", "deaths", "death_memory" -> var4;
               default -> this.btytguipfeiglczoitr;
            };
            if (var9 != null) {
               com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var10 = this.bssjifcbliuubueddkh(var7);
               if (var10 != null) {
                  var9.benumylyzzmtucdkghr(var10);
               }
            }
         }
      }

      if (!var5.bwsrjvjsfweibunzlcu()) {
         var2.bfxqezogxjgsojjjzvw(var5);
      }

      for (com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu var13 : List.of(var2, var3, var4)) {
         if (!var13.bwsrjvjsfweibunzlcu()) {
            this.bevyipniazkbxgcmywb.add(var13);
         }
      }
   }

   private com.bulletclient.client.ui.component.bdmvtagzavpyabgrtov bkctflqpmnptkckehdv(
      com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1, Runnable var2
   ) {
      return this.bhjzwnojqpuevahnwhw.bwtxdlnjqpwawhegmmd() && var1.id().equals("activation")
         ? new com.bulletclient.client.ui.component.bdmvtagzavpyabgrtov(
            var1, () -> this.biubnmwhjxaufwponuv, var2, var0 -> var0.equals("Hold") ? "Hold Button" : var0
         )
         : new com.bulletclient.client.ui.component.bdmvtagzavpyabgrtov(var1, () -> this.biubnmwhjxaufwponuv, var2);
   }

   private void brdmrfeixepxqautxdi(List<com.bulletclient.client.module.setting.bssjifcbliuubueddkh> var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      LinkedHashMap var3 = new LinkedHashMap();

      for (String var5 : List.of("Hand Pose", "Effects", "Material", "Colors", "Light", "Fire")) {
         var2.put(var5, this.bkctflqpmnptkckehdv(var5, false, true));
      }

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var11 : var1) {
         String var6 = bftfkmpvfddwgqekpzz(var11.id());
         com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu var7 = (com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu)var2.get(var6);
         if (var11 instanceof com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var8) {
            ((com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw)var3.computeIfAbsent(
                  var6, var1x -> new com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw(() -> this.biubnmwhjxaufwponuv)
               ))
               .brtrqdjaojhkiehriqq(var8);
         } else {
            com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var9 = this.bssjifcbliuubueddkh(var11);
            if (var9 != null) {
               var7.benumylyzzmtucdkghr(var9);
            }
         }
      }

      var2.forEach((var2x, var3x) -> {
         com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw var4 = (com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw)var3.get(var2x);
         if (var4 != null) {
            var3x.bfxqezogxjgsojjjzvw(var4);
         }

         if (!var3x.bwsrjvjsfweibunzlcu()) {
            this.bevyipniazkbxgcmywb.add(var3x);
         }
      });
   }

   private static String bftfkmpvfddwgqekpzz(String var0) {
      return switch (var0) {
         case "fill_effect", "flames", "fill_mode", "target" -> "Effects";
         case "match_item_overlay_color", "fire_color", "edge_color", "chams_height", "chams_rise", "chams_wobble", "chams_fade", "chams_bloom", "chams_bloom_size", "chams_width", "chams_tint" -> "Fire";
         case "grip_preset", "slow_attack", "swing_speed", "customize_pose", "grip_pitch", "grip_yaw", "grip_roll", "grip_horizontal", "grip_vertical", "grip_depth", "grip_scale" -> "Hand Pose";
         case "fill_opacity", "flat_mirror", "mirror_blur", "mirror_ambient", "effect_speed", "system_fill" -> "Material";
         case "fill_theme", "fill_tint", "base_color", "highlight_color" -> "Colors";
         case "glow_effect", "outline_enabled", "system_width", "system_glow", "glow_strength", "glow_item_color", "glow_theme", "glow_gradient", "glow_tint", "glow_top", "glow_bottom" -> "Light";
         default -> "Effects";
      };
   }

   private void bkctflqpmnptkckehdv(
      com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr var1, List<com.bulletclient.client.module.setting.bssjifcbliuubueddkh> var2
   ) {
      for (String var4 : List.of("Attack", "Mine", "Use")) {
         com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu var5 = this.bkctflqpmnptkckehdv(var4, false, true);

         for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var7 : var2) {
            if (var4.equals(var1.brtrqdjaojhkiehriqq(var7))) {
               var5.benumylyzzmtucdkghr(this.bkctflqpmnptkckehdv(var7, () -> var1.bqvfnbleutdmpguxhqn(var7)));
            }
         }

         if (!var5.bwsrjvjsfweibunzlcu()) {
            this.bevyipniazkbxgcmywb.add(var5);
         }
      }
   }

   private void bkctflqpmnptkckehdv(
      com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv var1, List<com.bulletclient.client.module.setting.bssjifcbliuubueddkh> var2
   ) {
      LinkedHashMap var3 = new LinkedHashMap();
      LinkedHashMap var4 = new LinkedHashMap();

      for (String var6 : List.of("World", "Color", "Fog", "Weather")) {
         var3.put(var6, new com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu(var6, true, var6.equals("World"), () -> this.biubnmwhjxaufwponuv));
      }

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var12 : var2) {
         String var7 = var1.bvvjsfohvxmiundfxqx(var12);
         if (!blklinadntqrwjehngz.bkctflqpmnptkckehdv(this.bhjzwnojqpuevahnwhw.bbmhjtpwzmcvrguvfwy(), var12)) {
            com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu var8 = (com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu)var3.computeIfAbsent(
               var7, var1x -> new com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu(var1x, true, false, () -> this.biubnmwhjxaufwponuv)
            );
            if (var12 instanceof com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var9) {
               ((com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw)var4.computeIfAbsent(
                     var7, var1x -> new com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw(() -> this.biubnmwhjxaufwponuv)
                  ))
                  .brtrqdjaojhkiehriqq(var9);
            } else {
               com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var10 = this.bssjifcbliuubueddkh(var12);
               if (var10 != null) {
                  var8.benumylyzzmtucdkghr(var10);
               }
            }
         }
      }

      var3.forEach((var2x, var3x) -> {
         com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw var4x = (com.bulletclient.client.ui.component.bprnrggxkjavxdbroxw)var4.get(var2x);
         if (var4x != null) {
            var3x.bfxqezogxjgsojjjzvw(var4x);
         }

         if (!var3x.bwsrjvjsfweibunzlcu()) {
            this.bevyipniazkbxgcmywb.add(var3x);
         }
      });
   }

   private void bpzotoruksazpirqayu(float var1) {
      if (!Float.isFinite(var1)) {
         var1 = 2.0F;
      }

      int var2 = Math.round(Math.max(1.0F, Math.min(3.0F, var1)) * 4.0F);
      if (var2 != this.bogghfnqjgqnupxyyzg || this.blmpnrkifulhsrjetxk == null || this.beaxprkpboqqkiqzdwd == null) {
         float var3 = var2 / 4.0F;
         this.blmpnrkifulhsrjetxk = this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw
            ? bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(10.5F, var3, this.field_22787.field_1772)
            : bcpyxyuobgyvcxqhceh.bfxqezogxjgsojjjzvw(10.5F, this.field_22787.field_1772);
         this.beaxprkpboqqkiqzdwd = this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw
            ? bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(12.0F, var3, this.field_22787.field_1772)
            : bcpyxyuobgyvcxqhceh.bfxqezogxjgsojjjzvw(12.0F, this.field_22787.field_1772);
         this.bogghfnqjgqnupxyyzg = var2;
      }
   }

   protected void method_25426() {
      super.method_25426();
      if (this.bayvwctpvlnqwfnpahc != null) {
         this.bayvwctpvlnqwfnpahc.bfnovcydpakgdbvmmtz();
      }

      this.bwdpfiiqrnlkymirjgt.baovcowfjpcojvdwkez();
      this.bxiiwilzluecuzowieb();
      if (this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.brtrqdjaojhkiehriqq
         || this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.bdyoawrbljahdmcyqqi) {
         this.bpwngtjiyejmtjcojhh.bjuvotlyyzjjymyspgr();
      }

      this.bpzotoruksazpirqayu(2.0F);
      class_327 var1 = this.blmpnrkifulhsrjetxk;
      com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
      com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;

      for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var3 : this.bevyipniazkbxgcmywb) {
         this.bwvbkhslngxpehgyiqy = Math.max(this.bwvbkhslngxpehgyiqy, var3.brtrqdjaojhkiehriqq(var1));
      }

      this.bwvbkhslngxpehgyiqy = Math.max(this.bwvbkhslngxpehgyiqy, this.bwlvhjehbgwqidgetkf.brtrqdjaojhkiehriqq(var1));
      this.bhpcredhbbvlqsukkub = this.bryukejuglvwywnztpm.bwsrjvjsfweibunzlcu() ? 0 : this.bryukejuglvwywnztpm.brtrqdjaojhkiehriqq(var1);
      this.bouohommwjqzvzvrlvq = this.bpwngtjiyejmtjcojhh == null ? 0 : this.bpwngtjiyejmtjcojhh.brtrqdjaojhkiehriqq(var1);
   }

   private void bxgvgcxphnyvcqyejkb() {
      this.bzqbxhjepnmnwtaxjwm = null;
      this.bkctflqpmnptkckehdv(
         this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr
            ? bwhkeubfxxvlrrnioru.borvalxlozrjhuuxjgq(this.bwvbkhslngxpehgyiqy, this.bouohommwjqzvzvrlvq)
            : bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv(this.biubnmwhjxaufwponuv, this.bwvbkhslngxpehgyiqy, this.bouohommwjqzvzvrlvq, this.bhpcredhbbvlqsukkub)
      );
   }

   private void bkctflqpmnptkckehdv(bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv var1) {
      if (!var1.equals(this.bzqbxhjepnmnwtaxjwm)) {
         if (this.bayvwctpvlnqwfnpahc != null) {
            this.bayvwctpvlnqwfnpahc.bfnovcydpakgdbvmmtz();
         }

         if (this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.brtrqdjaojhkiehriqq
            || this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.bdyoawrbljahdmcyqqi) {
            this.bpwngtjiyejmtjcojhh.bjuvotlyyzjjymyspgr();
         }

         this.bzqbxhjepnmnwtaxjwm = var1;

         for (bdratrbhkavtflktchi.benumylyzzmtucdkghr var5 : this.becxqpkycyggkbeyzgm) {
            var5.bxjohmuwkcldtowvizd.clear();
            var5.bhgvicztkhmnhcjgncv = 0;
            var5.bwukngdxhqtcdiyyjzt = 0.0F;
            var5.bgrylhgmedfpluzzcyo = false;
         }

         this.becxqpkycyggkbeyzgm[0].bxjohmuwkcldtowvizd.add(this.bwlvhjehbgwqidgetkf);
         if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek) {
            this.becxqpkycyggkbeyzgm[0].bxjohmuwkcldtowvizd.add(this.bhierqugeakejmohhor);
         }

         this.becxqpkycyggkbeyzgm[0].bxjohmuwkcldtowvizd.addAll(this.bevyipniazkbxgcmywb);
         if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr) {
            if (this.bpwngtjiyejmtjcojhh != null) {
               this.becxqpkycyggkbeyzgm[1].bxjohmuwkcldtowvizd.add(this.bpwngtjiyejmtjcojhh);
            }
         } else {
            int var6 = var1.second() > 0 ? 1 : 0;
            if (this.bpwngtjiyejmtjcojhh != null) {
               this.becxqpkycyggkbeyzgm[var6].bxjohmuwkcldtowvizd.add(this.bpwngtjiyejmtjcojhh);
            }

            int var7 = this.biubnmwhjxaufwponuv == bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.COMPACT ? 0 : (var1.third() > 0 ? 2 : var6);
            if (!this.bryukejuglvwywnztpm.bwsrjvjsfweibunzlcu()) {
               this.becxqpkycyggkbeyzgm[var7].bxjohmuwkcldtowvizd.add(this.bryukejuglvwywnztpm);
            }
         }

         if (!(this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek)) {
            this.becxqpkycyggkbeyzgm[0].bxjohmuwkcldtowvizd.add(this.bhierqugeakejmohhor);
         }
      }
   }

   private int batqmzqcbmuzfjtbnmu(double var1) {
      return this.bwdpfiiqrnlkymirjgt.bgwhwihbukxgcmfkmlw(var1, this.bavulbzacwxhuaqwlmj, this.bjftbyftuybscqrwbmc * 0.5);
   }

   private int bzujzkwqutjsgvveokp(double var1) {
      return this.bwdpfiiqrnlkymirjgt.brtrqdjaojhkiehriqq(var1, this.bavulbzacwxhuaqwlmj, this.bfeqsqqipotwdfilzjo * 0.5);
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
      if (this.field_22787.field_1687 == null) {
         this.bkikcdizjwztqldggtu = false;
         super.method_25420(var1, var2, var3, var4);
      } else {
         this.bkikcdizjwztqldggtu = bszckwcugsbsuzhekpq.brtrqdjaojhkiehriqq(var1);
         this.field_22787.field_1705.method_72738();
      }
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      super.method_25394(var1, var2, var3, var4);
      bxlrbwggitbjmynjyzm.bciumsovdbasitjkamh();
      if (this.biubnmwhjxaufwponuv == bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.STUDIO
         && this.bxoeddnbzqckknnvuml != null
         && !this.bxoeddnbzqckknnvuml.byujcccqxqocacdifvs()) {
         this.bxgvgcxphnyvcqyejkb();
      }

      int var5 = this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr
         ? bwhkeubfxxvlrrnioru.borvalxlozrjhuuxjgq(this.bwvbkhslngxpehgyiqy, this.bouohommwjqzvzvrlvq).width()
         : Math.max(420, this.bwvbkhslngxpehgyiqy);
      int var6 = 420;
      if (this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw || this.bayvwctpvlnqwfnpahc != null) {
         int var7 = var6 - bwhkeubfxxvlrrnioru.byrvqokxuminwmkfmqs(var6) + 18;
         int var8 = this.bixuykhuwvjsdcaxaeb(this.bwvbkhslngxpehgyiqy).size() * bvkwmhzeisgjkjysjrl.btktsyzjpevueiiqpxe(this.blmpnrkifulhsrjetxk);
         int var9 = this.bayvwctpvlnqwfnpahc != null ? 336 : 360;
         var6 = Math.max(var6, var9 + var7 + var8);
      }

      this.bavulbzacwxhuaqwlmj = bppcmjrmxvophcgjrur.bkctflqpmnptkckehdv(this.field_22787, var1.method_51421(), var1.method_51443(), var5 + 36, var6);
      this.bpzotoruksazpirqayu(this.bavulbzacwxhuaqwlmj * this.field_22787.method_22683().method_4495());
      int var31 = (int)(var1.method_51421() / this.bavulbzacwxhuaqwlmj);
      int var32 = (int)(var1.method_51443() / this.bavulbzacwxhuaqwlmj);
      this.bjftbyftuybscqrwbmc = var31;
      this.bfeqsqqipotwdfilzjo = var32;
      this.bwdpfiiqrnlkymirjgt.bkqwgsrictoqtiazwbn(false);
      bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv var33 = this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr
         ? bwhkeubfxxvlrrnioru.borvalxlozrjhuuxjgq(this.bwvbkhslngxpehgyiqy, this.bouohommwjqzvzvrlvq)
         : bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv(
            this.biubnmwhjxaufwponuv,
            this.bwvbkhslngxpehgyiqy,
            this.bouohommwjqzvzvrlvq,
            this.bryukejuglvwywnztpm.byujcccqxqocacdifvs() ? this.bhpcredhbbvlqsukkub : 0,
            var31 - 36
         );
      if (this.biubnmwhjxaufwponuv == bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.STUDIO
         && this.bevyipniazkbxgcmywb.stream().noneMatch(com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz::byujcccqxqocacdifvs)
         && this.bpwngtjiyejmtjcojhh == null
         && !this.bryukejuglvwywnztpm.byujcccqxqocacdifvs()) {
         var33 = new bwhkeubfxxvlrrnioru.bkctflqpmnptkckehdv(this.bwvbkhslngxpehgyiqy, 0, 0);
      }

      this.bkctflqpmnptkckehdv(var33);
      this.bqlvkutwslrymeyqkah = var33.width();
      int var10 = this.batqmzqcbmuzfjtbnmu(var2);
      int var11 = this.bzujzkwqutjsgvveokp(var3);
      this.behcyakpjhcjirbzmmw = (var31 - this.bqlvkutwslrymeyqkah) / 2;
      List var12 = this.bixuykhuwvjsdcaxaeb(this.bqlvkutwslrymeyqkah);
      int var13 = bvkwmhzeisgjkjysjrl.btktsyzjpevueiiqpxe(this.blmpnrkifulhsrjetxk);
      int var14 = 30 + var12.size() * var13;
      var1.method_25294(
         0,
         0,
         var1.method_51421(),
         var1.method_51443(),
         bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv(this.bwdpfiiqrnlkymirjgt.bobwzwehhhdsnmvhjhg(0.0F, 0.24F), this.bkikcdizjwztqldggtu)
      );
      int var15 = bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu;
      int var16 = bxlrbwggitbjmynjyzm.bxeccjobrwyuovffpqd;
      Matrix3x2fStack var17 = var1.method_51448();
      var17.pushMatrix();
      var17.scale(this.bavulbzacwxhuaqwlmj, this.bavulbzacwxhuaqwlmj);
      this.bwdpfiiqrnlkymirjgt.bkctflqpmnptkckehdv(var17, var31 * 0.5F, var32 * 0.5F);

      try {
         bxlrbwggitbjmynjyzm.bxeccjobrwyuovffpqd = var32;
         int var18 = 18 + var14 + 12;
         int var19 = Math.max(1, bwhkeubfxxvlrrnioru.byrvqokxuminwmkfmqs(var32) - (var14 - 30));
         int[] var20 = new int[]{var33.first(), var33.second(), var33.third()};

         for (int var21 = 0; var21 < this.becxqpkycyggkbeyzgm.length; var21++) {
            bdratrbhkavtflktchi.benumylyzzmtucdkghr var22 = this.becxqpkycyggkbeyzgm[var21];
            var22.x = this.behcyakpjhcjirbzmmw + var33.offset(var21);
            var22.y = var18;
            var22.bwubobsbbfussgcskut = var20[var21];
            var22.bhfuvhyftwmtzjuykhj = var19;
            if (var22.bwubobsbbfussgcskut > 0) {
               var22.bgecomatityarjmggmq();
            }
         }

         int var34 = 18 + var14;

         for (bdratrbhkavtflktchi.benumylyzzmtucdkghr var25 : this.becxqpkycyggkbeyzgm) {
            if (var25.bwubobsbbfussgcskut > 0 && var25.beqzvmriqqatgyrjjib > 0) {
               var34 = Math.max(var34, var25.bxffjbtltaaefkybepv());
            }
         }

         int var36 = Math.min(var32 - 18 - 10, var34 + 6);
         int var37 = Math.min(var32 - 18, var36 + Math.max(10, bvkwmhzeisgjkjysjrl.btktsyzjpevueiiqpxe(this.blmpnrkifulhsrjetxk)) + 6);
         bpzotoruksazpirqayu.bkctflqpmnptkckehdv(
            var1,
            var31,
            var32,
            new bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv(this.behcyakpjhcjirbzmmw, 18, this.bqlvkutwslrymeyqkah, Math.max(1, var37 - 18)),
            1.0F
         );
         bpzotoruksazpirqayu.bfxqezogxjgsojjjzvw(var1, var31, var32, 1.0F);
         bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu = var15;
         this.bkctflqpmnptkckehdv(var1, var10, var11, var12, var14, var13);

         for (bdratrbhkavtflktchi.benumylyzzmtucdkghr var27 : this.becxqpkycyggkbeyzgm) {
            if (var27.bwubobsbbfussgcskut > 0) {
               var27.bzkstwxwvmfnbzwwxya(
                  var1, this.biotjndzcyugcxyirhp.bxudidcmgdqoyjtrsqi() ? -10000 : var10, this.biotjndzcyugcxyirhp.bxudidcmgdqoyjtrsqi() ? -10000 : var11
               );
            }
         }

         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1,
            this.blmpnrkifulhsrjetxk,
            "Click a value to type  ·  Enter saves  ·  Esc cancels",
            this.behcyakpjhcjirbzmmw + 4,
            var36,
            bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
         if (this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.btktsyzjpevueiiqpxe var39) {
            var39.bgwhwihbukxgcmfkmlw(var1, this.blmpnrkifulhsrjetxk, var10, var11, var31, var32);
         }

         this.bssjifcbliuubueddkh(var1, var10, var11, var31, var32, var14);
         bxanmmhnpahbrczmxmt.bsxubcxqdnuuobulofm(var1, this.blmpnrkifulhsrjetxk, var31, var32);
      } finally {
         var17.popMatrix();
         bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu = var15;
         bxlrbwggitbjmynjyzm.bxeccjobrwyuovffpqd = var16;
      }
   }

   private List<class_5348> bixuykhuwvjsdcaxaeb(int var1) {
      return this.blmpnrkifulhsrjetxk
         .method_27527()
         .method_27498(com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bupjcdexpmkvgzzrtxp(this.bhjzwnojqpuevahnwhw), var1 - 22, class_2583.field_24360);
   }

   private void bkctflqpmnptkckehdv(class_332 var1, int var2, int var3, List<class_5348> var4, int var5, int var6) {
      class_327 var7 = this.blmpnrkifulhsrjetxk;
      byte var8 = 18;
      bkqwgsrictoqtiazwbn.bvgzgwrclrwtmyyzdmz(var1, this.behcyakpjhcjirbzmmw, var8, this.bqlvkutwslrymeyqkah, var5, 13);

      bcbqlqxprgilaoyqcgq var9 = switch (this.bhjzwnojqpuevahnwhw.btdhuxcmuxpnhrtwtix()) {
         case CRYSTAL -> bcbqlqxprgilaoyqcgq.CRYSTAL;
         case MACE -> bcbqlqxprgilaoyqcgq.MACE;
         case COMBAT -> bcbqlqxprgilaoyqcgq.COMBAT;
         case CART -> bcbqlqxprgilaoyqcgq.CART;
         case MOVEMENT -> bcbqlqxprgilaoyqcgq.MOVEMENT;
         case VISUALS, ESP -> bcbqlqxprgilaoyqcgq.EYE;
         case DONUTSMP -> bcbqlqxprgilaoyqcgq.WORLD;
         case CLIENT -> bcbqlqxprgilaoyqcgq.GEAR;
      };
      bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv(var1, this.behcyakpjhcjirbzmmw + 10, var8 + 5, 18, var9);
      String var10 = com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(this.bhjzwnojqpuevahnwhw.bbmhjtpwzmcvrguvfwy());
      var10 = bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(this.beaxprkpboqqkiqzdwd, var10, Math.max(0, this.bqlvkutwslrymeyqkah - 121));
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var1,
         this.beaxprkpboqqkiqzdwd,
         var10,
         this.behcyakpjhcjirbzmmw + 35,
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(this.beaxprkpboqqkiqzdwd, var8 + 3, 22),
         bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
      );
      int var11 = var8 + 30 - 5;

      for (class_5348 var13 : var4) {
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var7, var13.getString(), this.behcyakpjhcjirbzmmw + 11, var11, bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo());
         var11 += var6;
      }

      if (!this.bzhcfkgwmqmrfzykrjr.bwsrjvjsfweibunzlcu()) {
         boolean var15 = this.bcfpuxispeuznnnukaq(var2, var3);
         bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(
            var1,
            var7,
            this.behcyakpjhcjirbzmmw + this.bqlvkutwslrymeyqkah - 81,
            var8 + 4,
            26,
            19,
            "...",
            this.biotjndzcyugcxyirhp.bxudidcmgdqoyjtrsqi(),
            var15
         );
         if (var15 && !this.biotjndzcyugcxyirhp.bxudidcmgdqoyjtrsqi()) {
            bxanmmhnpahbrczmxmt.benumylyzzmtucdkghr("Module actions", var2, var3);
         }
      }

      boolean var16 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var2, var3, this.behcyakpjhcjirbzmmw + this.bqlvkutwslrymeyqkah - 47, var8 + 4, 40, 19);
      bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(var1, var7, this.behcyakpjhcjirbzmmw + this.bqlvkutwslrymeyqkah - 47, var8 + 4, 40, 19, "Back", false, var16);
   }

   private boolean bcfpuxispeuznnnukaq(int var1, int var2) {
      return !this.bzhcfkgwmqmrfzykrjr.bwsrjvjsfweibunzlcu()
         && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.behcyakpjhcjirbzmmw + this.bqlvkutwslrymeyqkah - 81, 22, 26, 19);
   }

   private void bssjifcbliuubueddkh(class_332 var1, int var2, int var3, int var4, int var5, int var6) {
      if (this.biotjndzcyugcxyirhp.bxudidcmgdqoyjtrsqi()) {
         int var7 = bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu;

         try {
            bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu = bebkbgiicfwcoxzhjvh.bdluwaykotlusfilabl(
               this.bzhcfkgwmqmrfzykrjr.brtrqdjaojhkiehriqq(this.blmpnrkifulhsrjetxk), var4
            );
            int var8 = this.bzhcfkgwmqmrfzykrjr.bcbqlqxprgilaoyqcgq(0, 0);
            this.biotjndzcyugcxyirhp
               .benumylyzzmtucdkghr(
                  this.behcyakpjhcjirbzmmw + this.bqlvkutwslrymeyqkah, 18 + var6 + 6, bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu, var8, var4, var5
               );
            bebkbgiicfwcoxzhjvh.bkctflqpmnptkckehdv var9 = this.biotjndzcyugcxyirhp.bgroprpjjowvmltakwc();
            this.bzhcfkgwmqmrfzykrjr.bcbqlqxprgilaoyqcgq(var9.x(), var9.y() - this.biotjndzcyugcxyirhp.scroll());
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, var9.x() - 2, var9.y() - 2, var9.width() + 4, var9.height() + 4, 10, -182970596);
            bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var9.x(), var9.y(), var9.width(), var9.height());

            try {
               this.bzhcfkgwmqmrfzykrjr.bqvfnbleutdmpguxhqn(var1, this.blmpnrkifulhsrjetxk, var2, var3);
            } finally {
               bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
            }

            if (var9.maxScroll() > 0) {
               int var10 = Math.min(var9.height(), Math.max(22, var9.height() * var9.height() / var8));
               int var11 = var9.y() + this.biotjndzcyugcxyirhp.scroll() * (var9.height() - var10) / var9.maxScroll();
               bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, var9.x() + var9.width() - 5, var11, 3, var10, 1, bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk());
            }
         } finally {
            bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu = var7;
         }
      }
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      if (this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.brtrqdjaojhkiehriqq
         || this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.bdyoawrbljahdmcyqqi) {
         this.bpwngtjiyejmtjcojhh.bjuvotlyyzjjymyspgr();
      }

      int var3 = this.batqmzqcbmuzfjtbnmu(var1.comp_4798());
      int var4 = this.bzujzkwqutjsgvveokp(var1.comp_4799());
      int var5 = var1.method_74245();
      if (this.bayvwctpvlnqwfnpahc != null && this.bayvwctpvlnqwfnpahc.bdibcdiylgblhqvgqrd(var3, var4)) {
         return true;
      } else if (this.bkuxnjgyoryvgmtfwvi != null && this.bmrnedzqxyqkpollxku()) {
         this.bsmeqzoihnuefmyjogr(bdbvqfgrrnlykvtdejv.bnjcsecaoskfwygvasg(var5));
         return true;
      } else if (this.biotjndzcyugcxyirhp.bxudidcmgdqoyjtrsqi()) {
         if (this.biotjndzcyugcxyirhp.contains(var3, var4) && !this.bcfpuxispeuznnnukaq(var3, var4)) {
            this.bzhcfkgwmqmrfzykrjr.bdmvtagzavpyabgrtov(var3, var4, var5);
         } else {
            this.bxiiwilzluecuzowieb();
         }

         return true;
      } else if (var5 == 0 && this.bcfpuxispeuznnnukaq(var3, var4)) {
         for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var17 : this.brrzkjroivigoqfmvym) {
            var17.bjuvotlyyzjjymyspgr();
         }

         this.bkrjvjafjvtrtoggfxt();
         com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
         if (this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.btktsyzjpevueiiqpxe var15) {
            var15.bbbxhzsczlvmsgyalqs();
         }

         this.biotjndzcyugcxyirhp.bbjjsjnzyqnsdeiobti();
         bmwotcneisoiblmrzis.tick();
         return true;
      } else if (this.bmrnedzqxyqkpollxku() && var5 > 1 && !bdbvqfgrrnlykvtdejv.bcbazzibbyehjggodax(var5)) {
         this.bsmeqzoihnuefmyjogr(bdbvqfgrrnlykvtdejv.bnjcsecaoskfwygvasg(var5));
         return true;
      } else {
         if (!this.bynkrqafgyewsorilnq.bdratrbhkavtflktchi(var3, var4)
            && (this.bqbyyeehbbyaqwzgwxq == null || !this.bqbyyeehbbyaqwzgwxq.bdratrbhkavtflktchi(var3, var4))) {
            this.bkrjvjafjvtrtoggfxt();
         }

         if (this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.btktsyzjpevueiiqpxe var6 && var6.bmmkgxmjvlxlvmqsszn(var3, var4, var5)) {
            return true;
         } else {
            byte var13 = 18;
            if (var5 == 0 && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.behcyakpjhcjirbzmmw + this.bqlvkutwslrymeyqkah - 47, var13 + 4, 40, 19)) {
               this.method_25419();
               return true;
            } else {
               com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();

               for (bdratrbhkavtflktchi.benumylyzzmtucdkghr var10 : this.becxqpkycyggkbeyzgm) {
                  if (var10.contains(var3, var4)) {
                     if (var10.bzmjafghqhyoewxwcdt(var3, var4, var5)) {
                        return true;
                     }

                     if (var10.bhcptxmfkkfatanvrjg(var3, var4)) {
                        for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var12 : var10.bxjohmuwkcldtowvizd) {
                           if (var12.bdmvtagzavpyabgrtov(var3, var4, var5)) {
                              if (var12 == this.bpwngtjiyejmtjcojhh && this.bayvwctpvlnqwfnpahc != null && this.bayvwctpvlnqwfnpahc.bjrnybiyapgcamqtjwh()) {
                                 var10.bhgvicztkhmnhcjgncv = Math.round(var10.bwukngdxhqtcdiyyjzt);
                              }

                              if (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bxvijvaqvhefruntrzu() != null) {
                                 this.bkrjvjafjvtrtoggfxt();
                              }

                              return true;
                           }
                        }

                        return true;
                     }
                  }
               }

               return true;
            }
         }
      }
   }

   public boolean method_25406(class_11909 var1) {
      if (this.bayvwctpvlnqwfnpahc != null
         && this.bayvwctpvlnqwfnpahc
            .brjmflnnuwtobramjjj(this.batqmzqcbmuzfjtbnmu(var1.comp_4798()), this.bzujzkwqutjsgvveokp(var1.comp_4799()), var1.method_74245())) {
         return true;
      } else {
         for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var3 : this.brrzkjroivigoqfmvym) {
            var3.bjuvotlyyzjjymyspgr();
         }

         for (bdratrbhkavtflktchi.benumylyzzmtucdkghr var5 : this.becxqpkycyggkbeyzgm) {
            var5.bgrylhgmedfpluzzcyo = false;
         }

         return true;
      }
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      if (this.biotjndzcyugcxyirhp.bxudidcmgdqoyjtrsqi()) {
         return true;
      } else {
         int var6 = this.batqmzqcbmuzfjtbnmu(var1.comp_4798());
         int var7 = this.bzujzkwqutjsgvveokp(var1.comp_4799());
         if (this.bayvwctpvlnqwfnpahc != null && this.bayvwctpvlnqwfnpahc.bjrnybiyapgcamqtjwh()) {
            if (var1.method_74245() == 0) {
               this.bayvwctpvlnqwfnpahc.bibtpzeosqcslbgzcnv(var6, var7);
            }

            return true;
         } else if (this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.brtrqdjaojhkiehriqq var8 && var8.bevffpasdvocwfswozj()) {
            if (var1.method_74245() == 0) {
               var8.bgwhohbsujpuiemlvcw(var6, var7);
            }

            return true;
         } else if (this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.bdyoawrbljahdmcyqqi var12 && var12.bevffpasdvocwfswozj()) {
            if (var1.method_74245() == 0) {
               var12.bgwhohbsujpuiemlvcw(var6, var7);
            }

            return true;
         } else {
            for (bdratrbhkavtflktchi.benumylyzzmtucdkghr var11 : this.becxqpkycyggkbeyzgm) {
               if (var11.bgrylhgmedfpluzzcyo) {
                  var11.bvghaodnnuvasfdzzux(var7);
                  return true;
               }
            }

            for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var17 : this.brrzkjroivigoqfmvym) {
               var17.bgwhohbsujpuiemlvcw(var6, var7);
            }

            return true;
         }
      }
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      if (this.biotjndzcyugcxyirhp.bxudidcmgdqoyjtrsqi()) {
         if (this.biotjndzcyugcxyirhp.contains(this.batqmzqcbmuzfjtbnmu(var1), this.bzujzkwqutjsgvveokp(var3))) {
            this.biotjndzcyugcxyirhp.bygcbzhhqfasvdhrspw(var7);
         }

         return true;
      } else if (this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.brtrqdjaojhkiehriqq var9 && var9.bevffpasdvocwfswozj()) {
         return true;
      } else if (this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.bdyoawrbljahdmcyqqi var17 && var17.bevffpasdvocwfswozj()) {
         return true;
      } else {
         int var18 = this.batqmzqcbmuzfjtbnmu(var1);
         int var20 = this.bzujzkwqutjsgvveokp(var3);
         if (this.bayvwctpvlnqwfnpahc != null && this.bayvwctpvlnqwfnpahc.benumylyzzmtucdkghr(var18, var20, var7)) {
            return true;
         } else if (bppcmjrmxvophcgjrur.bmmkgxmjvlxlvmqsszn(var7)) {
            return true;
         } else if (this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.btktsyzjpevueiiqpxe var11
            && var11.bclvscjiupdqljjgubw(var18, var20)) {
            return true;
         } else {
            for (bdratrbhkavtflktchi.benumylyzzmtucdkghr var14 : this.becxqpkycyggkbeyzgm) {
               if (var14.contains(var18, var20)) {
                  if (var14.bhcptxmfkkfatanvrjg(var18, var20)) {
                     for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var16 : var14.bxjohmuwkcldtowvizd) {
                        if (var16.bkctflqpmnptkckehdv(var18, var20, var7)) {
                           return true;
                        }
                     }
                  }

                  var14.bhgvicztkhmnhcjgncv = Math.max(0, Math.min(var14.bzfuhbxvxcpbedbzapc, var14.bhgvicztkhmnhcjgncv - (int)(var7 * 14.0 * 2.0)));
                  break;
               }
            }

            return true;
         }
      }
   }

   public boolean method_25404(class_11908 var1) {
      if (this.bayvwctpvlnqwfnpahc != null && var1.comp_4795() == 256 && this.bayvwctpvlnqwfnpahc.bjdfjoitzqiebvuewol()) {
         return true;
      } else if (this.biotjndzcyugcxyirhp.bxudidcmgdqoyjtrsqi()) {
         if (var1.comp_4795() == 256) {
            this.bxiiwilzluecuzowieb();
         }

         return true;
      } else if (this.bmrnedzqxyqkpollxku()) {
         this.bsmeqzoihnuefmyjogr(var1.comp_4795());
         return true;
      } else {
         com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var2 = com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bxvijvaqvhefruntrzu();
         if (var2 != null) {
            this.bkrjvjafjvtrtoggfxt();
            if (var2.bcyeaqzclempixplgps(var1.comp_4795())) {
               return true;
            }
         }

         if (var1.comp_4795() == 256) {
            if (this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.btktsyzjpevueiiqpxe var3 && var3.bbbxhzsczlvmsgyalqs()) {
               return true;
            } else {
               this.method_25419();
               return true;
            }
         } else {
            return super.method_25404(var1);
         }
      }
   }

   private void bqvdvpmbaqjnapcphxm(List<bmvcicxvrzrtqyzcpvy> var1) {
      this.bhjzwnojqpuevahnwhw.bgqurtxjxahwllrsdlj(var1);
      ConfigManager.save();
   }

   private void bmthgmwfgwnulgfkqus(int var1) {
      if (this.bsedkacspsdglnearhy) {
         this.bkrjvjafjvtrtoggfxt();
      }

      com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
      this.bdqysipxtlvndksolwc.bblawvtimdceocujasa = -1;
      if (this.bmrnedzqxyqkpollxku() && this.brmoceonylnhgwsciie.bjjgnowjuyttrthmdwp() == var1) {
         this.bkrjvjafjvtrtoggfxt();
      } else if (this.brmoceonylnhgwsciie.bxlraztmllphwtpnrkh(var1)) {
         com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = this.bhjzwnojqpuevahnwhw;
      }
   }

   private void bhsxhdvwnofogullngf() {
      if (this.bsedkacspsdglnearhy) {
         this.bkrjvjafjvtrtoggfxt();
      }

      com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
      this.bdqysipxtlvndksolwc.bblawvtimdceocujasa = -1;
      com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = this.brmoceonylnhgwsciie.bftbrnhjeaxegqvgypa()
         ? this.bhjzwnojqpuevahnwhw
         : null;
   }

   private void bkrjvjafjvtrtoggfxt() {
      this.brmoceonylnhgwsciie.bqkygwxqiuclgvfqitn();
      this.bkuxnjgyoryvgmtfwvi = null;
      this.bsedkacspsdglnearhy = false;
      this.bdqysipxtlvndksolwc.bblawvtimdceocujasa = -1;
      if (com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu == this.bhjzwnojqpuevahnwhw) {
         com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
      }
   }

   @Override
   public boolean bmrnedzqxyqkpollxku() {
      if (com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu != this.bhjzwnojqpuevahnwhw) {
         this.brmoceonylnhgwsciie.bqkygwxqiuclgvfqitn();
         this.bkuxnjgyoryvgmtfwvi = null;
         this.bsedkacspsdglnearhy = false;
         return false;
      } else if (this.bkuxnjgyoryvgmtfwvi == null && !this.bsedkacspsdglnearhy && !this.brmoceonylnhgwsciie.bqelqxkcvprkwmttokd()) {
         com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void bsmeqzoihnuefmyjogr(int var1) {
      if (this.bmrnedzqxyqkpollxku()) {
         if (this.bsedkacspsdglnearhy) {
            this.bjiyifoxqitfnmmvpoz(var1);
         } else if (this.bkuxnjgyoryvgmtfwvi != null) {
            this.bagrdiehfoleyifnkvk(var1);
         } else {
            bdweqfedteebsuatzjt.bkctflqpmnptkckehdv var2 = this.brmoceonylnhgwsciie.bnpljpcmjbfqvzuxwpm(var1);
            if (!this.brmoceonylnhgwsciie.bqelqxkcvprkwmttokd()) {
               com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
            }

            if (var2 == bdweqfedteebsuatzjt.bkctflqpmnptkckehdv.CANCELLED) {
               bmwotcneisoiblmrzis.bnfsjssiznyobzrreom();
            } else if (var2 == bdweqfedteebsuatzjt.bkctflqpmnptkckehdv.ACCEPTED) {
               bmwotcneisoiblmrzis.tick();
            }
         }
      }
   }

   private void bjiyifoxqitfnmmvpoz(int var1) {
      if (var1 == 256) {
         this.bkrjvjafjvtrtoggfxt();
         bmwotcneisoiblmrzis.bnfsjssiznyobzrreom();
      } else {
         if (var1 == 261 || var1 == 259) {
            var1 = -1;
         }

         if (var1 == -1 || com.bulletclient.client.module.bsxubcxqdnuuobulofm.bppcmjrmxvophcgjrur(var1) && !this.bhjzwnojqpuevahnwhw.bzasaihdbjxonxhsoky(var1)) {
            this.byhtxqlzfnygkwnwuhf.bszckwcugsbsuzhekpq(var1);
            this.bkrjvjafjvtrtoggfxt();
            ConfigManager.save();
            bmwotcneisoiblmrzis.tick();
         } else {
            this.bcvhrncigkobkwvxxev = "Choose a different key";
         }
      }
   }

   private void bagrdiehfoleyifnkvk(int var1) {
      if (var1 == 256) {
         this.bkrjvjafjvtrtoggfxt();
         bmwotcneisoiblmrzis.bnfsjssiznyobzrreom();
      } else {
         int var2 = bdbvqfgrrnlykvtdejv.bnjcsecaoskfwygvasg(0);
         if (var1 == 261 || var1 == 259) {
            var1 = var2;
         }

         if (var1 != var2 && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.bppcmjrmxvophcgjrur(var1)) {
            this.bblgwuszctawqjtcypq = "Choose another key";
         } else {
            this.bkuxnjgyoryvgmtfwvi.bnajuncdednwkyrwmey(var1);
            List var3 = this.brmoceonylnhgwsciie.rows();

            for (int var4 = 0; var4 < var3.size(); var4++) {
               if (((bmvcicxvrzrtqyzcpvy)var3.get(var4)).key() == var1) {
                  this.brmoceonylnhgwsciie.bbmcqzmcnkdjquxjuuo(var4);
                  break;
               }
            }

            this.bkrjvjafjvtrtoggfxt();
            bmwotcneisoiblmrzis.tick();
         }
      }
   }

   public boolean method_25400(class_11905 var1) {
      if (this.biotjndzcyugcxyirhp.bxudidcmgdqoyjtrsqi()) {
         return true;
      } else {
         com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var2 = com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bxvijvaqvhefruntrzu();
         return var2 != null && var2.bemadpbezbjpanvlflj(var1.method_74226()) ? true : super.method_25400(var1);
      }
   }

   public void method_25419() {
      this.bgwhwihbukxgcmfkmlw(this.bcdxrgmaghzveedhmxl);
   }

   @Override
   public void bgwhwihbukxgcmfkmlw(class_437 var1) {
      this.bxiiwilzluecuzowieb();
      this.bkrjvjafjvtrtoggfxt();
      if (var1 == null && this.bcdxrgmaghzveedhmxl instanceof bssjifcbliuubueddkh var2) {
         var2.bdearpaqwfmajxbhrwq();
      }

      ConfigManager.save();
      bmwotcneisoiblmrzis.bnfsjssiznyobzrreom();
      bygcbzhhqfasvdhrspw.close();
      this.field_22787.method_1507(var1);
   }

   public void method_25432() {
      if (this.bayvwctpvlnqwfnpahc != null) {
         this.bayvwctpvlnqwfnpahc.bfnovcydpakgdbvmmtz();
      }

      this.bxiiwilzluecuzowieb();
      this.bkrjvjafjvtrtoggfxt();
      if (this.bpwngtjiyejmtjcojhh instanceof com.bulletclient.client.ui.component.bkctflqpmnptkckehdv var1) {
         var1.close();
      }

      for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var4 : this.brrzkjroivigoqfmvym) {
         var4.bjuvotlyyzjjymyspgr();
      }

      if (com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu == this.bhjzwnojqpuevahnwhw) {
         com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
      }

      com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
      ConfigManager.save();
      super.method_25432();
   }

   public boolean method_25421() {
      return false;
   }

   private final class benumylyzzmtucdkghr {
      final List<com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz> bxjohmuwkcldtowvizd = new ArrayList();
      int x;
      int y;
      int bwubobsbbfussgcskut;
      int bhfuvhyftwmtzjuykhj;
      int bhgvicztkhmnhcjgncv;
      int bzfuhbxvxcpbedbzapc;
      int bzjcmjvdfmvdnaqbwyn;
      int bdydzdrpwxzccdodlid;
      int beqzvmriqqatgyrjjib;
      float bwukngdxhqtcdiyyjzt;
      int bctrrmaasvnzupowkqv;
      int byfojkepsgovadeinnz;
      int bxffmtvcfpbwuyrcdae;
      boolean bgrylhgmedfpluzzcyo;

      boolean contains(int var1, int var2) {
         return this.bwubobsbbfussgcskut > 0
            && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj);
      }

      boolean bhcptxmfkkfatanvrjg(int var1, int var2) {
         return this.bwubobsbbfussgcskut > 0
            && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, this.bzjcmjvdfmvdnaqbwyn, this.bwubobsbbfussgcskut, this.bdydzdrpwxzccdodlid);
      }

      void bgecomatityarjmggmq() {
         bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu = Math.max(1, this.bwubobsbbfussgcskut - 8);
         int var1 = Math.min(9, Math.max(0, (this.bhfuvhyftwmtzjuykhj - 1) / 2));
         this.bzjcmjvdfmvdnaqbwyn = this.y + var1;
         this.bdydzdrpwxzccdodlid = Math.max(1, this.bhfuvhyftwmtzjuykhj - var1 * 2);
         this.beqzvmriqqatgyrjjib = 0;

         for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var3 : this.bxjohmuwkcldtowvizd) {
            if (var3.byujcccqxqocacdifvs()) {
               this.beqzvmriqqatgyrjjib = this.beqzvmriqqatgyrjjib + var3.bcbqlqxprgilaoyqcgq(0, this.beqzvmriqqatgyrjjib);
            }
         }

         this.bzfuhbxvxcpbedbzapc = Math.max(0, this.beqzvmriqqatgyrjjib - this.bdydzdrpwxzccdodlid);
         this.bhgvicztkhmnhcjgncv = Math.min(this.bhgvicztkhmnhcjgncv, this.bzfuhbxvxcpbedbzapc);
         this.bwukngdxhqtcdiyyjzt = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(
            Math.min(this.bwukngdxhqtcdiyyjzt, this.bzfuhbxvxcpbedbzapc), this.bhgvicztkhmnhcjgncv, 150.0F
         );
         int var5 = this.bzjcmjvdfmvdnaqbwyn - Math.round(this.bwukngdxhqtcdiyyjzt);

         for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var4 : this.bxjohmuwkcldtowvizd) {
            if (var4.byujcccqxqocacdifvs()) {
               var5 += var4.bcbqlqxprgilaoyqcgq(this.x, var5);
            }
         }
      }

      int bxffjbtltaaefkybepv() {
         return this.bzjcmjvdfmvdnaqbwyn + Math.min(this.beqzvmriqqatgyrjjib, this.bdydzdrpwxzccdodlid);
      }

      void bzkstwxwvmfnbzwwxya(class_332 var1, int var2, int var3) {
         bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu = Math.max(1, this.bwubobsbbfussgcskut - 8);
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, this.x, this.bzjcmjvdfmvdnaqbwyn, Math.max(0, this.bwubobsbbfussgcskut), this.bdydzdrpwxzccdodlid);

         try {
            for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var5 : this.bxjohmuwkcldtowvizd) {
               class_327 var6 = var5 == bdratrbhkavtflktchi.this.bpwngtjiyejmtjcojhh
                     && !(bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw)
                  ? bdratrbhkavtflktchi.this.field_22787.field_1772
                  : bdratrbhkavtflktchi.this.blmpnrkifulhsrjetxk;
               if (var5 == bdratrbhkavtflktchi.this.bpwngtjiyejmtjcojhh && bdratrbhkavtflktchi.this.bayvwctpvlnqwfnpahc != null) {
                  bdratrbhkavtflktchi.this.bayvwctpvlnqwfnpahc.bppcmjrmxvophcgjrur(this.bzjcmjvdfmvdnaqbwyn, this.bdydzdrpwxzccdodlid);
               }

               var5.bqvfnbleutdmpguxhqn(var1, var6, var2, var3);
            }
         } finally {
            bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
         }

         if (this.bzfuhbxvxcpbedbzapc > 0) {
            this.bctrrmaasvnzupowkqv = Math.min(
               this.bdydzdrpwxzccdodlid, Math.max(26, this.bdydzdrpwxzccdodlid * this.bdydzdrpwxzccdodlid / this.beqzvmriqqatgyrjjib)
            );
            this.byfojkepsgovadeinnz = this.bzjcmjvdfmvdnaqbwyn
               + Math.round(this.bwukngdxhqtcdiyyjzt) * (this.bdydzdrpwxzccdodlid - this.bctrrmaasvnzupowkqv) / this.bzfuhbxvxcpbedbzapc;
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
               var1, this.x + this.bwubobsbbfussgcskut - 5, this.bzjcmjvdfmvdnaqbwyn, 4, this.bdydzdrpwxzccdodlid, 2, bxlrbwggitbjmynjyzm.bjrnfrqvsmpvjlanzfw
            );
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
               var1,
               this.x + this.bwubobsbbfussgcskut - 5,
               this.byfojkepsgovadeinnz,
               4,
               this.bctrrmaasvnzupowkqv,
               2,
               !this.bgrylhgmedfpluzzcyo
                     && !bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
                        var2, var3, this.x + this.bwubobsbbfussgcskut - 8, this.byfojkepsgovadeinnz, 8, this.bctrrmaasvnzupowkqv
                     )
                  ? bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd()
                  : bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
            );
         }
      }

      boolean bzmjafghqhyoewxwcdt(int var1, int var2, int var3) {
         if (var3 == 0
            && this.bzfuhbxvxcpbedbzapc != 0
            && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + this.bwubobsbbfussgcskut - 8, this.bzjcmjvdfmvdnaqbwyn, 8, this.bdydzdrpwxzccdodlid)
            )
          {
            this.bgrylhgmedfpluzzcyo = true;
            this.bxffmtvcfpbwuyrcdae = var2 >= this.byfojkepsgovadeinnz && var2 < this.byfojkepsgovadeinnz + this.bctrrmaasvnzupowkqv
               ? var2 - this.byfojkepsgovadeinnz
               : this.bctrrmaasvnzupowkqv / 2;
            this.bvghaodnnuvasfdzzux(var2);
            return true;
         } else {
            return false;
         }
      }

      void bvghaodnnuvasfdzzux(int var1) {
         double var2 = (double)(var1 - this.bzjcmjvdfmvdnaqbwyn - this.bxffmtvcfpbwuyrcdae) / Math.max(1, this.bdydzdrpwxzccdodlid - this.bctrrmaasvnzupowkqv);
         this.bhgvicztkhmnhcjgncv = (int)Math.round(Math.max(0.0, Math.min(1.0, var2)) * this.bzfuhbxvxcpbedbzapc);
         this.bwukngdxhqtcdiyyjzt = this.bhgvicztkhmnhcjgncv;
      }
   }

   private final class bfxqezogxjgsojjjzvw extends com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz {
      private final com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw bejaijxbmofwrilqtmu;

      bfxqezogxjgsojjjzvw(com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw var2) {
         this.bejaijxbmofwrilqtmu = var2;
      }

      @Override
      protected int bjwiiolnicrdwwyuetv() {
         return bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(bdratrbhkavtflktchi.this.biubnmwhjxaufwponuv);
      }

      @Override
      public int brtrqdjaojhkiehriqq(class_327 var1) {
         return 170;
      }

      @Override
      public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
         boolean var5 = bdratrbhkavtflktchi.this.bkuxnjgyoryvgmtfwvi == this.bejaijxbmofwrilqtmu;
         boolean var6 = this.bdratrbhkavtflktchi(var3, var4);
         String var7 = var5
            ? (bdratrbhkavtflktchi.this.bblgwuszctawqjtcypq == null ? "Press a key" : bdratrbhkavtflktchi.this.bblgwuszctawqjtcypq)
            : this.bejaijxbmofwrilqtmu.budssjecsqamqsqczhh();
         int var8 = bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.y, this.bhfuvhyftwmtzjuykhj);
         int var9 = bvkwmhzeisgjkjysjrl.benumylyzzmtucdkghr(bdratrbhkavtflktchi.this.biubnmwhjxaufwponuv);
         int var10 = Math.min(this.bwubobsbbfussgcskut - 72, Math.max(72, var2.method_1727(var7) + 16));
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var2, "Action Key", this.x + 2, var8, bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao());
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1, this.x + this.bwubobsbbfussgcskut - var10 - 2, this.y + (this.bhfuvhyftwmtzjuykhj - var9) / 2, var10, var9, var5, var6
         );
         bvkwmhzeisgjkjysjrl.bqvfnbleutdmpguxhqn(
            var1,
            var2,
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var2, var7, var10 - 12),
            this.x + this.bwubobsbbfussgcskut - 10,
            var8,
            var5 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
         if (var6 && var5) {
            bxanmmhnpahbrczmxmt.benumylyzzmtucdkghr("Delete restores the default. Esc cancels.", var3, var4);
         }
      }

      @Override
      public boolean bdmvtagzavpyabgrtov(int var1, int var2, int var3) {
         if (var3 == 0 && this.bdratrbhkavtflktchi(var1, var2)) {
            bdratrbhkavtflktchi.this.bkrjvjafjvtrtoggfxt();
            bdratrbhkavtflktchi.this.bkuxnjgyoryvgmtfwvi = this.bejaijxbmofwrilqtmu;
            bdratrbhkavtflktchi.this.bblgwuszctawqjtcypq = null;
            com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw;
            bmwotcneisoiblmrzis.tick();
            return true;
         } else {
            return false;
         }
      }
   }

   private final class bgwhwihbukxgcmfkmlw extends com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz {
      private final Map<com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu, boqdqcsleionnxvtguc> bkbshooqmfoowowcyuo = new LinkedHashMap();

      @Override
      public boolean byujcccqxqocacdifvs() {
         return !bdratrbhkavtflktchi.this.bevyipniazkbxgcmywb.isEmpty();
      }

      @Override
      protected int bjwiiolnicrdwwyuetv() {
         return 54
            + (int)bdratrbhkavtflktchi.this.bevyipniazkbxgcmywb
                  .stream()
                  .filter(com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz::byujcccqxqocacdifvs)
                  .count()
               * 32;
      }

      @Override
      public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
         bvkwmhzeisgjkjysjrl.bssjifcbliuubueddkh(
            var1,
            this.x,
            this.y,
            this.bwubobsbbfussgcskut,
            this.bhfuvhyftwmtzjuykhj - 14,
            bxlrbwggitbjmynjyzm.bwktssblxjidiusrrdb,
            bxlrbwggitbjmynjyzm.bzkjhjyquffghlsqylo
         );
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var2, "SECTIONS", this.x + 13, this.y + 8, bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo());
         int var5 = this.y + 32;

         for (com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu var7 : bdratrbhkavtflktchi.this.bevyipniazkbxgcmywb) {
            if (var7.byujcccqxqocacdifvs()) {
               boolean var8 = var7 == bdratrbhkavtflktchi.this.bxoeddnbzqckknnvuml;
               boolean var9 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + 4, var5, this.bwubobsbbfussgcskut - 8, 28);
               float var10 = ((boqdqcsleionnxvtguc)this.bkbshooqmfoowowcyuo.computeIfAbsent(var7, var0 -> new boqdqcsleionnxvtguc(0.0F)))
                  .bkctflqpmnptkckehdv(var8 ? 1.0F : (var9 ? 0.55F : 0.0F), 145L, false);
               float var11 = Math.max(0.0F, (var10 - 0.55F) / 0.45F);
               if (var10 > 0.005F) {
                  int var12 = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(
                     bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.bfzaqaqibaldjmbrcfk, bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), var11 * 0.4F),
                     var10
                  );
                  bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
                     var1,
                     this.x + 4,
                     var5,
                     this.bwubobsbbfussgcskut - 8,
                     28,
                     5,
                     var12,
                     var12,
                     bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc(), var10)
                  );
                  if (var11 > 0.01F) {
                     bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
                        var1, this.x + 5, var5 + 7, 3, 14, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk(), var11)
                     );
                  }
               }

               int var13 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo(), bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao(), var10);
               bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
                  var1, var2, var7.bryqcfyaglcagncobyf(), this.x + 16, bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var5, 28), var13
               );
               var5 += 32;
            }
         }
      }

      @Override
      protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
         if (var3 == 0 && var2 >= this.y + 32) {
            int var4 = (var2 - this.y - 32) / 32;
            List var5 = bdratrbhkavtflktchi.this.bevyipniazkbxgcmywb
               .stream()
               .filter(com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz::byujcccqxqocacdifvs)
               .toList();
            if (var4 < var5.size()) {
               bdratrbhkavtflktchi.this.bkrjvjafjvtrtoggfxt();

               for (com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var7 : bdratrbhkavtflktchi.this.brrzkjroivigoqfmvym) {
                  var7.bjuvotlyyzjjymyspgr();
               }

               com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
               bdratrbhkavtflktchi.this.bxoeddnbzqckknnvuml = (com.bulletclient.client.ui.component.batqmzqcbmuzfjtbnmu)var5.get(var4);
               bdratrbhkavtflktchi.this.bxoeddnbzqckknnvuml.bxdxajmsfkjpujdopoo(true);
               bdratrbhkavtflktchi.this.bzqbxhjepnmnwtaxjwm = null;
               bmwotcneisoiblmrzis.tick();
            }

            return true;
         } else {
            return true;
         }
      }
   }

   private final class bkctflqpmnptkckehdv extends com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz {
      private int bblawvtimdceocujasa = -1;
      private List<bmvcicxvrzrtqyzcpvy> bspvihbqohahmhefzff = List.of();

      private boolean bmxhdmsyyewusypwexs(List<bmvcicxvrzrtqyzcpvy> var1) {
         if (this.bblawvtimdceocujasa >= 0 && !this.bspvihbqohahmhefzff.equals(var1)) {
            this.bblawvtimdceocujasa = -1;
            return false;
         } else {
            return true;
         }
      }

      private int rowHeight() {
         return bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(bdratrbhkavtflktchi.this.biubnmwhjxaufwponuv);
      }

      private int bmhfhlytwpgcauqysgh() {
         return Math.max(40, Math.min(76, this.bwubobsbbfussgcskut / 3));
      }

      private int blpbsrrknvcgmfybytu() {
         return this.x + this.bwubobsbbfussgcskut - 20;
      }

      private int bktvmhjwefzrfcburfa() {
         return this.blpbsrrknvcgmfybytu() - this.bmhfhlytwpgcauqysgh() - 6;
      }

      private int bryawayojkuxznpibuf() {
         return this.x + 36;
      }

      private int bvtudsbdkyjctllxcpz() {
         return Math.max(24, this.bktvmhjwefzrfcburfa() - this.bryawayojkuxznpibuf() - 6);
      }

      private int busbuyzahblgicbusjp(int var1) {
         return var1 + (this.rowHeight() - bvkwmhzeisgjkjysjrl.benumylyzzmtucdkghr(bdratrbhkavtflktchi.this.biubnmwhjxaufwponuv)) / 2;
      }

      private int bjsgadaoxdgypzjgjtj(int var1) {
         return this.bblawvtimdceocujasa == var1 ? bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bfagnvyzusedcvvwpho(var1).size() * this.rowHeight() : 0;
      }

      @Override
      protected int bjwiiolnicrdwwyuetv() {
         List var1 = bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.rows();
         this.bmxhdmsyyewusypwexs(var1);
         if (this.bblawvtimdceocujasa >= var1.size()) {
            this.bblawvtimdceocujasa = -1;
         }

         return (var1.size() + 1) * this.rowHeight() + this.bjsgadaoxdgypzjgjtj(this.bblawvtimdceocujasa) + 18;
      }

      @Override
      public int brtrqdjaojhkiehriqq(class_327 var1) {
         return 170;
      }

      @Override
      public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
         List var5 = bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.rows();
         this.bmxhdmsyyewusypwexs(var5);
         boolean var6 = bdratrbhkavtflktchi.this.bmrnedzqxyqkpollxku();
         int var7 = this.y;
         boolean var8 = false;
         boolean var9 = false;
         boolean var10 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
            .brtrqdjaojhkiehriqq(bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw);

         for (int var11 = 0; var11 < var5.size(); var11++) {
            bmvcicxvrzrtqyzcpvy var12 = (bmvcicxvrzrtqyzcpvy)var5.get(var11);
            boolean var13 = var6 && bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bjjgnowjuyttrthmdwp() == var11;
            int var14 = this.busbuyzahblgicbusjp(var7);
            int var15 = bvkwmhzeisgjkjysjrl.benumylyzzmtucdkghr(bdratrbhkavtflktchi.this.biubnmwhjxaufwponuv);
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
               var1,
               var2,
               var11 == 0 ? "Main" : "Bind " + (var11 + 1),
               this.x + 2,
               bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var7, this.rowHeight()),
               bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
            );
            boolean var16 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.bryawayojkuxznpibuf(), var14, this.bvtudsbdkyjctllxcpz(), var15);
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.bryawayojkuxznpibuf(), var14, this.bvtudsbdkyjctllxcpz(), var15, var13, var16);
            String var17 = var13 ? "Press a key" : (var12.key() < 0 ? "NONE" : bdbvqfgrrnlykvtdejv.baoaaiqfpbwpslyxaui(var12.key()));
            bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(
               var1,
               var2,
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var2, var17, this.bvtudsbdkyjctllxcpz() - 8),
               this.bryawayojkuxznpibuf(),
               this.bvtudsbdkyjctllxcpz(),
               bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var7, this.rowHeight()),
               var13 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
            );
            boolean var18 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.bktvmhjwefzrfcburfa(), var14, this.bmhfhlytwpgcauqysgh(), var15);
            boolean var19 = var10
               || com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
                  .bkctflqpmnptkckehdv(bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw, var12.mode());
            var9 |= !var19;
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
               var1, this.bktvmhjwefzrfcburfa(), var14, this.bmhfhlytwpgcauqysgh(), var15, this.bblawvtimdceocujasa == var11, var18
            );
            String var20 = bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.util.cart.benumylyzzmtucdkghr
               ? "Press"
               : (var10 ? "Native Hold" : bdweqfedteebsuatzjt.bkctflqpmnptkckehdv(var12.mode()) + (var19 ? "" : " (off)"));
            bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(
               var1,
               var2,
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var2, var20, this.bmhfhlytwpgcauqysgh() - 4),
               this.bktvmhjwefzrfcburfa(),
               this.bmhfhlytwpgcauqysgh(),
               bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var7, this.rowHeight()),
               var19 ? bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao() : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
            );
            var8 |= var18 && var12.mode() == bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.LEGACY;
            if (var11 > 0 || var12.key() >= 0) {
               boolean var21 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.blpbsrrknvcgmfybytu(), var14, 20, var15);
               bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.blpbsrrknvcgmfybytu(), var14, 20, var15, false, var21);
               bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(
                  var1,
                  var2,
                  "×",
                  this.blpbsrrknvcgmfybytu(),
                  20,
                  bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var7, this.rowHeight()),
                  bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
               );
            }

            var7 += this.rowHeight();
            if (this.bblawvtimdceocujasa == var11) {
               for (bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv var22 : bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bfagnvyzusedcvvwpho(var11)) {
                  boolean var23 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x, var7, this.bwubobsbbfussgcskut, this.rowHeight());
                  bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.x, var7 + 2, this.bwubobsbbfussgcskut, this.rowHeight() - 4, var12.mode() == var22, var23);
                  bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
                     var1,
                     var2,
                     bdweqfedteebsuatzjt.bkctflqpmnptkckehdv(var22),
                     this.x + 8,
                     bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var7, this.rowHeight()),
                     bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
                  );
                  var7 += this.rowHeight();
               }
            }
         }

         boolean var25 = !bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bbwfveiccignqpgaccn() && var5.size() < 10;
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1,
            this.x,
            this.busbuyzahblgicbusjp(var7),
            this.bwubobsbbfussgcskut,
            bvkwmhzeisgjkjysjrl.benumylyzzmtucdkghr(bdratrbhkavtflktchi.this.biubnmwhjxaufwponuv),
            false,
            var25 && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x, var7, this.bwubobsbbfussgcskut, this.rowHeight())
         );
         bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(
            var1,
            var2,
            "+ Add binding",
            this.x,
            this.bwubobsbbfussgcskut,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var7, this.rowHeight()),
            var25 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
         var7 += this.rowHeight();
         String var26 = bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.message();
         if (var26.isEmpty() && var6) {
            var26 = "Backspace / Delete clears";
         }

         if (var26.isEmpty() && var9) {
            var26 = "Mode unavailable; choose Default.";
         }

         if (var26.isEmpty() && var8) {
            var26 = "Default: module behavior";
         }

         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1,
            var2,
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var2, var26, Math.max(0, this.bwubobsbbfussgcskut - 44)),
            this.x + 2,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var7, 18),
            bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
         bvkwmhzeisgjkjysjrl.bqvfnbleutdmpguxhqn(
            var1,
            var2,
            var5.size() + " / 10",
            this.x + this.bwubobsbbfussgcskut - 2,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var7, 18),
            bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
      }

      @Override
      protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
         if (var3 != 0) {
            return true;
         } else {
            List var4 = bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.rows();
            if (!this.bmxhdmsyyewusypwexs(var4)) {
               return true;
            } else {
               int var5 = this.y;

               for (int var6 = 0; var6 < var4.size(); var6++) {
                  int var7 = this.busbuyzahblgicbusjp(var5);
                  int var8 = bvkwmhzeisgjkjysjrl.benumylyzzmtucdkghr(bdratrbhkavtflktchi.this.biubnmwhjxaufwponuv);
                  if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.bryawayojkuxznpibuf(), var7, this.bvtudsbdkyjctllxcpz(), var8)) {
                     bdratrbhkavtflktchi.this.bmthgmwfgwnulgfkqus(var6);
                     bmwotcneisoiblmrzis.tick();
                     return true;
                  }

                  if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.bktvmhjwefzrfcburfa(), var7, this.bmhfhlytwpgcauqysgh(), var8)) {
                     if (bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bfagnvyzusedcvvwpho(var6).size() == 1
                        && com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
                           .bkctflqpmnptkckehdv(bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw, ((bmvcicxvrzrtqyzcpvy)var4.get(var6)).mode())) {
                        return true;
                     }

                     int var11 = this.bblawvtimdceocujasa == var6 ? -1 : var6;
                     if (!bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bbwfveiccignqpgaccn()
                        || bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bjjgnowjuyttrthmdwp() != var6) {
                        bdratrbhkavtflktchi.this.bkrjvjafjvtrtoggfxt();
                     }

                     com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
                     this.bblawvtimdceocujasa = var11;
                     this.bspvihbqohahmhefzff = var11 < 0 ? List.of() : bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.rows();
                     bmwotcneisoiblmrzis.tick();
                     return true;
                  }

                  if ((var6 > 0 || ((bmvcicxvrzrtqyzcpvy)var4.get(var6)).key() >= 0)
                     && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.blpbsrrknvcgmfybytu(), var7, 20, var8)) {
                     bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bbmcqzmcnkdjquxjuuo(var6);
                     if (!bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bqelqxkcvprkwmttokd()) {
                        com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
                     }

                     this.bblawvtimdceocujasa = -1;
                     bmwotcneisoiblmrzis.tick();
                     return true;
                  }

                  var5 += this.rowHeight();
                  if (this.bblawvtimdceocujasa == var6) {
                     for (bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv var10 : bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bfagnvyzusedcvvwpho(var6)) {
                        if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, var5, this.bwubobsbbfussgcskut, this.rowHeight())) {
                           bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bkctflqpmnptkckehdv(var6, var10);
                           if (!bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bqelqxkcvprkwmttokd()) {
                              com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
                           }

                           this.bblawvtimdceocujasa = -1;
                           bmwotcneisoiblmrzis.tick();
                           return true;
                        }

                        var5 += this.rowHeight();
                     }
                  }
               }

               if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, var5, this.bwubobsbbfussgcskut, this.rowHeight())
                  && !bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bbwfveiccignqpgaccn()
                  && var4.size() < 10) {
                  bdratrbhkavtflktchi.this.bhsxhdvwnofogullngf();
                  bmwotcneisoiblmrzis.tick();
               }

               return true;
            }
         }
      }
   }

   private static enum bsxubcxqdnuuobulofm {
      STATE,
      TOGGLE_KEY,
      WAYPOINT_ADD_KEY;
   }

   private final class bvvjsfohvxmiundfxqx extends com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz {
      private final bdratrbhkavtflktchi.bsxubcxqdnuuobulofm bvmbrpqykwaulskcdqt;
      private float blaansrxnqjcdoeaqlf = bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw.bevhdrdxcaanqqemhim() ? 1.0F : 0.0F;

      bvvjsfohvxmiundfxqx(bdratrbhkavtflktchi.bsxubcxqdnuuobulofm var2) {
         this.bvmbrpqykwaulskcdqt = var2;
      }

      @Override
      protected int bjwiiolnicrdwwyuetv() {
         return bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(bdratrbhkavtflktchi.this.biubnmwhjxaufwponuv);
      }

      @Override
      public int brtrqdjaojhkiehriqq(class_327 var1) {
         return 170;
      }

      @Override
      public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
         boolean var5 = this.bvmbrpqykwaulskcdqt != bdratrbhkavtflktchi.bsxubcxqdnuuobulofm.STATE;
         boolean var6 = this.bvmbrpqykwaulskcdqt == bdratrbhkavtflktchi.bsxubcxqdnuuobulofm.WAYPOINT_ADD_KEY;
         boolean var7 = bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw.bwtxdlnjqpwawhegmmd()
            || bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.util.cart.benumylyzzmtucdkghr;
         String var8 = var6
            ? "Add Waypoint Key"
            : (
               bdratrbhkavtflktchi.this.byhtxqlzfnygkwnwuhf != null
                  ? "Toggle Waypoints Key"
                  : (
                     bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw instanceof com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw
                        ? "Toggle Key"
                        : (var7 ? "Action Key" : "Keybind")
                  )
            );
         String var9 = bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw.bwtxdlnjqpwawhegmmd() ? "Armed" : "Enabled";
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1,
            var2,
            var5 ? var8 : var9,
            this.x + 2,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.y, this.bhfuvhyftwmtzjuykhj),
            bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
         );
         if (var5) {
            boolean var10 = bdratrbhkavtflktchi.this.bmrnedzqxyqkpollxku()
               && (var6 ? bdratrbhkavtflktchi.this.bsedkacspsdglnearhy : bdratrbhkavtflktchi.this.brmoceonylnhgwsciie.bjjgnowjuyttrthmdwp() == 0);
            int var11 = var6
               ? bdratrbhkavtflktchi.this.byhtxqlzfnygkwnwuhf.bvzgyzjmcuzfmfsvxpr()
               : bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw.bfyoefwtzwryvbrwncu();
            String var12 = var10
               ? (var6 && bdratrbhkavtflktchi.this.bcvhrncigkobkwvxxev != null ? bdratrbhkavtflktchi.this.bcvhrncigkobkwvxxev : "Press a key (Del clears)")
               : (
                  var11 < 0
                     ? "NONE"
                     : (
                        var6 && bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw.bzasaihdbjxonxhsoky(var11)
                           ? "Same as Toggle"
                           : bdbvqfgrrnlykvtdejv.baoaaiqfpbwpslyxaui(var11)
                     )
               );
            int var13 = bdratrbhkavtflktchi.this.byhtxqlzfnygkwnwuhf == null ? 72 : var2.method_1727(var8) + 10;
            int var14 = Math.min(this.bwubobsbbfussgcskut - var13, Math.max(54, var2.method_1727(var12) + 16));
            int var15 = bvkwmhzeisgjkjysjrl.benumylyzzmtucdkghr(bdratrbhkavtflktchi.this.biubnmwhjxaufwponuv);
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
               var1,
               this.x + this.bwubobsbbfussgcskut - var14 - 2,
               this.y + (this.bhfuvhyftwmtzjuykhj - var15) / 2,
               var14,
               var15,
               var10,
               this.bdratrbhkavtflktchi(var3, var4)
            );
            bvkwmhzeisgjkjysjrl.bqvfnbleutdmpguxhqn(
               var1,
               var2,
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var2, var12, var14 - 12),
               this.x + this.bwubobsbbfussgcskut - 10,
               bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.y, this.bhfuvhyftwmtzjuykhj),
               var10 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
            );
         } else {
            this.blaansrxnqjcdoeaqlf = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(
               this.blaansrxnqjcdoeaqlf, bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw.bevhdrdxcaanqqemhim() ? 1.0F : 0.0F, 160.0F
            );
            bvkwmhzeisgjkjysjrl.bsxubcxqdnuuobulofm(
               var1,
               this.x + this.bwubobsbbfussgcskut - 30,
               this.y + (this.bhfuvhyftwmtzjuykhj - 14) / 2,
               this.blaansrxnqjcdoeaqlf,
               this.bwhkeubfxxvlrrnioru(this.bdratrbhkavtflktchi(var3, var4))
            );
         }
      }

      @Override
      protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
         if (var3 == 0) {
            if (this.bvmbrpqykwaulskcdqt == bdratrbhkavtflktchi.bsxubcxqdnuuobulofm.WAYPOINT_ADD_KEY) {
               boolean var4 = bdratrbhkavtflktchi.this.bsedkacspsdglnearhy;
               bdratrbhkavtflktchi.this.bkrjvjafjvtrtoggfxt();
               com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
               if (!var4) {
                  bdratrbhkavtflktchi.this.bsedkacspsdglnearhy = true;
                  bdratrbhkavtflktchi.this.bcvhrncigkobkwvxxev = null;
                  com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw;
               }

               bmwotcneisoiblmrzis.tick();
            } else if (this.bvmbrpqykwaulskcdqt == bdratrbhkavtflktchi.bsxubcxqdnuuobulofm.TOGGLE_KEY) {
               bdratrbhkavtflktchi.this.bmthgmwfgwnulgfkqus(0);
               bmwotcneisoiblmrzis.tick();
            } else {
               bdratrbhkavtflktchi.this.bkrjvjafjvtrtoggfxt();
               bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw.bcrjzecsrhrdfmjliwi();
               bmwotcneisoiblmrzis.bpskbznkvmhcbkdfnsl(bdratrbhkavtflktchi.this.bhjzwnojqpuevahnwhw.bevhdrdxcaanqqemhim());
            }
         }

         return true;
      }
   }
}
