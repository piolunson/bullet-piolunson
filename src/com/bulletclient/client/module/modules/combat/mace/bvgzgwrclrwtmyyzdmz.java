package com.bulletclient.client.module.modules.combat.mace;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import com.bulletclient.client.mixin.MinecraftAttackInvoker;
import com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd;
import com.bulletclient.client.module.modules.combat.bpzotoruksazpirqayu;
import com.bulletclient.client.module.modules.combat.bsnsgoscledcgljnroo;
import com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan;
import com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bhlykzwhukwxffliqda;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bjqqeimdrhocnvjgysu;
import com.bulletclient.client.util.bkaofnzgxkgroplfqym;
import com.bulletclient.client.util.bqjwpjxbnzfxjxhrate;
import com.bulletclient.client.util.bshxgnxuijttnwgyqct;
import com.bulletclient.client.util.bsnlfwozbpxcxqkwyuu;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.buyqnnfipfccvsmjvwp;
import com.bulletclient.client.util.bwteieiqooxorhjaqkp;
import com.bulletclient.client.util.byqbuwazhmkfvahakzg;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import java.util.Comparator;
import net.minecraft.class_12123;
import net.minecraft.class_12125;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_3966;
import net.minecraft.class_5134;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_8111;
import net.minecraft.class_8143;
import net.minecraft.class_9334;
import net.minecraft.class_12123.class_12124;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import net.minecraft.class_3959.class_3960;
import org.lwjgl.glfw.GLFW;

public final class bvgzgwrclrwtmyyzdmz {
   private static final class_310 bkclvutpcafsyzycrdr = class_310.method_1551();
   private static final bshxgnxuijttnwgyqct bqgtowltcdronplblpo = new bshxgnxuijttnwgyqct();
   private static final bwteieiqooxorhjaqkp berntusksscbjpgflfi = new bwteieiqooxorhjaqkp();
   private static bqvfnbleutdmpguxhqn bfnwsoqibfsijfpklrb;
   private static class_746 bqiqwgcwfiqfcqiznbm;
   private static class_638 bsgjhcgcrotdlheiueq;
   private static Object bssjifcbliuubueddkh;
   private static long bplvcsrhljnbrdcrqen;
   private static String bkgufxuqwhybmuazioj;
   private static class_1309 bsodwdcrpxgduxsysfq;
   private static class_1799 bfrtitookepizlpknen = class_1799.field_8037;
   private static int bzyagshizlzjlfwqpby;
   private static int spearSlot;
   private static boolean bvmrkrrutxgqzjsyyqn;
   private static boolean beafozdegvsgkqwbicr;
   private static boolean bxaqqozwyrhwlejryef;
   private static String booxhfvitmvshtsjbfm;
   private static long btaxzodjsayrvtxclac;
   private static final bqjwpjxbnzfxjxhrate bbkbackdmehqligaftn = new bqjwpjxbnzfxjxhrate();
   private static bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv bschhmpmrqkyuwzcamy;
   private static byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv blebquztdjwwbxckvmn;
   private static bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv bnpkxldemhuwaikumln;
   private static int bhlzqlsgkxysdvrzrpf;
   private static int bqnycfqbsebszetysto = -1;
   private static float bxkxunzmghkqycyyrmx;
   private static float btrvusrljoeapjawacn;
   private static class_1799 byubsgbksbthbuwcdou = class_1799.field_8037;
   private static float bvgtesqtoyniprygsab;
   private static String bnfiksxhvqhbkefhdec;

   private bvgzgwrclrwtmyyzdmz() {
   }

   private static void briqjsvflebwnawlima(String var0) {
      if (bfnwsoqibfsijfpklrb != null && bqiqwgcwfiqfcqiznbm != null && bfnwsoqibfsijfpklrb.bklvjtsvlvrenspwidv()) {
         bjqqeimdrhocnvjgysu.bkctflqpmnptkckehdv(
            bkclvutpcafsyzycrdr.field_1697,
            var0,
            bqiqwgcwfiqfcqiznbm.field_6012,
            "phase="
               + berntusksscbjpgflfi.bzwkmsbctmswmygrkat()
               + " contact="
               + berntusksscbjpgflfi.bupygvyzoqrnereiahd()
               + " received="
               + berntusksscbjpgflfi.bbgjebozcuzgkmsecbg()
               + " target="
               + (bsodwdcrpxgduxsysfq == null ? -1 : bsodwdcrpxgduxsysfq.method_5628())
               + " slot="
               + bqiqwgcwfiqfcqiznbm.method_31548().method_67532()
               + " using="
               + bqiqwgcwfiqfcqiznbm.method_6115()
               + " useAge="
               + bqiqwgcwfiqfcqiznbm.method_6048()
               + " ground="
               + bqiqwgcwfiqfcqiznbm.method_24828()
               + " vy="
               + bqiqwgcwfiqfcqiznbm.method_18798().field_1351
               + " fall="
               + bqiqwgcwfiqfcqiznbm.field_6017
               + " slotReady="
               + bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(bqiqwgcwfiqfcqiznbm, bsgjhcgcrotdlheiueq, bssjifcbliuubueddkh)
               + " attackReady="
               + bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         );
      }
   }

   private static void bkctflqpmnptkckehdv(boolean var0, String var1) {
      briqjsvflebwnawlima("stopped: " + var1);
      booxhfvitmvshtsjbfm = var1;
      btaxzodjsayrvtxclac = System.nanoTime() + 2000000000L;
      bhlnjkjecynkkuuajfo(var0);
   }

   public static boolean bsgjhcgcrotdlheiueq() {
      return bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()
         ? com.bulletclient.client.util.spear.bkctflqpmnptkckehdv.bsgjhcgcrotdlheiueq()
         : bfnwsoqibfsijfpklrb != null && bumhxayvwfsbxocvojr() && berntusksscbjpgflfi.bzwkmsbctmswmygrkat() != bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.IDLE
            || bschhmpmrqkyuwzcamy != null && brmopxyszpjlezihuuo();
   }

   private static boolean bumhxayvwfsbxocvojr() {
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var0 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      return bfnwsoqibfsijfpklrb != null
         && bqiqwgcwfiqfcqiznbm == bkclvutpcafsyzycrdr.field_1724
         && bsgjhcgcrotdlheiueq == bkclvutpcafsyzycrdr.field_1687
         && bkclvutpcafsyzycrdr.method_1562() != null
         && bssjifcbliuubueddkh == bkclvutpcafsyzycrdr.method_1562().method_48296()
         && var0 != null
         && var0.epoch() == bplvcsrhljnbrdcrqen;
   }

   private static boolean bsxubcxqdnuuobulofm(bqvfnbleutdmpguxhqn var0) {
      return bkctflqpmnptkckehdv(var0, false);
   }

   private static boolean bkctflqpmnptkckehdv(bqvfnbleutdmpguxhqn var0, boolean var1) {
      bzkstwxwvmfnbzwwxya var2 = bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var3 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      bsnsgoscledcgljnroo var4 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
      com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn var5 = com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
      return var0 != null
         && var0.blnkycjhotsdbmeggss()
         && bkclvutpcafsyzycrdr.field_1724 != null
         && bkclvutpcafsyzycrdr.field_1687 != null
         && bkclvutpcafsyzycrdr.field_1761 != null
         && bkclvutpcafsyzycrdr.method_1562() != null
         && bkclvutpcafsyzycrdr.method_18854()
         && bkclvutpcafsyzycrdr.method_1569()
         && !bkclvutpcafsyzycrdr.method_1493()
         && bkclvutpcafsyzycrdr.field_1755 == null
         && bkclvutpcafsyzycrdr.field_1724.method_5805()
         && !bkclvutpcafsyzycrdr.field_1724.method_7325()
         && !bkclvutpcafsyzycrdr.field_1724.method_5765()
         && !bkclvutpcafsyzycrdr.field_1724.method_6128()
         && !bkclvutpcafsyzycrdr.field_1724.method_5681()
         && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && (var1 ? !barmyywqevseuzkmjfd.bjseptxjpxetfonkurj() : !barmyywqevseuzkmjfd.btsodkwiuaumjqekjgx())
         && (
            var1
               ? !com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bvyofmnwozeeismxipk()
               : !com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.btfompmldbwcphupwbq()
         )
         && (var2 == null || !var2.blnkycjhotsdbmeggss())
         && (var3 == null || !var3.bykvcgbspnnsftomkng())
         && (var4 == null || !var4.buwzispvqkjblldhina() && !var4.bokmuatvkkcujorshaq())
         && (var5 == null || !var5.bokmuatvkkcujorshaq());
   }

   private static boolean bkctflqpmnptkckehdv(bqvfnbleutdmpguxhqn var0, class_1297 var1) {
      return var1 instanceof class_1309 var2
         && var2 != bkclvutpcafsyzycrdr.field_1724
         && var2.method_5805()
         && !var2.method_7325()
         && var2.method_5863()
         && !var2.method_6039()
         && bkclvutpcafsyzycrdr.field_1687.method_8469(var2.method_5628()) == var2
         && !bkclvutpcafsyzycrdr.field_1724.method_5722(var2)
         && (!var0.bmxytgchcxksfotxlzq() || var2 instanceof class_1657)
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var2);
   }

   private static boolean bidiszzbbfpxgtknvea(class_1297 var0) {
      Object var1 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
      if (var1 == null) {
         var1 = bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb();
      }

      if (var1 == null) {
         return true;
      } else if (!(var1 instanceof com.bulletclient.client.module.modules.combat.benumylyzzmtucdkghr var2)) {
         if (var1 instanceof bpzotoruksazpirqayu var5) {
            return var5.beloaqdwitadtrfxjvw() == var0;
         } else {
            return var1 instanceof com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var4 ? var4.bdjcnpfhswrxpzaoxmo() == var0 : false;
         }
      } else {
         class_1297 var3 = var2.beloaqdwitadtrfxjvw();
         return var3 == var0 || var3 == null && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == var2;
      }
   }

   public static boolean bsshknuyotiunbabrqe(class_1297 var0) {
      if (bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()) {
         return com.bulletclient.client.util.spear.bkctflqpmnptkckehdv.bsshknuyotiunbabrqe(var0);
      } else if (bfnwsoqibfsijfpklrb != null
         && bumhxayvwfsbxocvojr()
         && bkctflqpmnptkckehdv(bfnwsoqibfsijfpklrb, true)
         && bkgufxuqwhybmuazioj.equals(bfnwsoqibfsijfpklrb.bbixakrnafnymyfwsat())
         && !berntusksscbjpgflfi.bbommqicrrgcgiwqodo(bqiqwgcwfiqfcqiznbm.field_6012)
         && !bqiqwgcwfiqfcqiznbm.method_24828()
         && !(bqiqwgcwfiqfcqiznbm.method_18798().field_1351 >= 0.0)
         && !benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1886)
         && (benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1904) || berntusksscbjpgflfi.bupygvyzoqrnereiahd())
         && (bsodwdcrpxgduxsysfq == null || bsodwdcrpxgduxsysfq == var0)
         && (var0 == null || bkctflqpmnptkckehdv(bfnwsoqibfsijfpklrb, var0))) {
         return beafozdegvsgkqwbicr
            ? bsodwdcrpxgduxsysfq == var0
            : berntusksscbjpgflfi.bzwkmsbctmswmygrkat() == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING
               && bqiqwgcwfiqfcqiznbm.method_6115()
               && bqiqwgcwfiqfcqiznbm.method_6058() == class_1268.field_5808
               && brjmflnnuwtobramjjj(bqiqwgcwfiqfcqiznbm.method_6047())
               && brjmflnnuwtobramjjj(bqiqwgcwfiqfcqiznbm.method_6030());
      } else {
         return false;
      }
   }

   private static class_1297 brdmrfeixepxqautxdi(Object var0) {
      if (var0 instanceof com.bulletclient.client.module.modules.combat.benumylyzzmtucdkghr var3) {
         return var3.beloaqdwitadtrfxjvw();
      } else if (var0 instanceof bpzotoruksazpirqayu var2) {
         return var2.beloaqdwitadtrfxjvw();
      } else {
         return var0 instanceof com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var1 ? var1.bdjcnpfhswrxpzaoxmo() : null;
      }
   }

   private static class_1309 bgwhwihbukxgcmfkmlw(bqvfnbleutdmpguxhqn var0) {
      class_243 var1 = bkclvutpcafsyzycrdr.field_1724.method_33571();
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var2 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
      float var3 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != null && var2 != null ? var2.yaw() : bkclvutpcafsyzycrdr.field_1724.method_36454();
      float var4 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != null && var2 != null ? var2.pitch() : bkclvutpcafsyzycrdr.field_1724.method_36455();
      double var5 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(bkclvutpcafsyzycrdr.field_1724, bkclvutpcafsyzycrdr.field_1724.method_6047())
         .method_76739(bkclvutpcafsyzycrdr.field_1724);
      class_243 var7 = class_243.method_1030(var4, var3).method_1021(var5);
      class_3966 var8 = class_1675.method_18075(
         bkclvutpcafsyzycrdr.field_1724,
         var1,
         var1.method_1019(var7),
         bkclvutpcafsyzycrdr.field_1724.method_5829().method_18804(var7).method_1014(1.0),
         var1x -> bkctflqpmnptkckehdv(var0, var1x) && bidiszzbbfpxgtknvea(var1x),
         var7.method_1027()
      );
      return var8 != null && var8.method_17782() instanceof class_1309 var9 && bkclvutpcafsyzycrdr.field_1724.method_6057(var9) ? var9 : null;
   }

   private static boolean brtrqdjaojhkiehriqq(bqvfnbleutdmpguxhqn var0) {
      return bqvfnbleutdmpguxhqn(var0) >= 0;
   }

   private static int bqvfnbleutdmpguxhqn(bqvfnbleutdmpguxhqn var0) {
      if (var0 != null && bkclvutpcafsyzycrdr.field_1724 != null) {
         int var1 = bkclvutpcafsyzycrdr.field_1724.method_31548().method_67532();
         if (var0.bogltrkimytylbnqqve(var1) && bkclvutpcafsyzycrdr.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_49814)) {
            return var1;
         } else {
            for (int var2 = 0; var2 < 9; var2++) {
               if (var0.bogltrkimytylbnqqve(var2) && bkclvutpcafsyzycrdr.field_1724.method_31548().method_5438(var2).method_31574(class_1802.field_49814)) {
                  return var2;
               }
            }

            return -1;
         }
      } else {
         return -1;
      }
   }

   private static boolean benumylyzzmtucdkghr(class_304 var0) {
      if (var0 != null && bkclvutpcafsyzycrdr.method_22683() != null) {
         class_306 var1 = ((KeyMappingAccessor)var0).getKey();
         if (var1 == null) {
            return false;
         } else {
            return var1.method_1442() == class_307.field_1672
               ? var1.method_1444() >= 0
                  && var1.method_1444() <= 7
                  && GLFW.glfwGetMouseButton(bkclvutpcafsyzycrdr.method_22683().method_4490(), var1.method_1444()) == 1
               : var1.method_1442() == class_307.field_1668
                  && var1.method_1444() >= 0
                  && class_3675.method_15987(bkclvutpcafsyzycrdr.method_22683(), var1.method_1444());
         }
      } else {
         return false;
      }
   }

   public static void bhckqojyhxidraerpml() {
      if (bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()) {
         com.bulletclient.client.util.spear.bkctflqpmnptkckehdv.bhckqojyhxidraerpml();
      } else if (!beafozdegvsgkqwbicr && !bxaqqozwyrhwlejryef) {
         boeaecxdvywmptqbbun();
         if (bfnwsoqibfsijfpklrb != null) {
            if (!bumhxayvwfsbxocvojr()) {
               briqjsvflebwnawlima("session changed");
               bktwfujppoqgyvfriue();
            } else {
               boolean var0 = benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1886)
                  || !bqgtowltcdronplblpo.btktsyzjpevueiiqpxe(bqiqwgcwfiqfcqiznbm, bsgjhcgcrotdlheiueq, bqiqwgcwfiqfcqiznbm.method_31548().method_67532());
               boolean var1 = berntusksscbjpgflfi.bzwkmsbctmswmygrkat() == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING
                  && !berntusksscbjpgflfi.bupygvyzoqrnereiahd()
                  && !benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1904);
               String var2 = var0
                  ? "Manual attack or slot change"
                  : (
                     bqiqwgcwfiqfcqiznbm.method_24828()
                        ? "Landed before the mace handoff"
                        : (
                           bqiqwgcwfiqfcqiznbm.method_18798().field_1351 >= 0.0
                              ? "Fall ended before the mace handoff"
                              : (
                                 !bsxubcxqdnuuobulofm(bfnwsoqibfsijfpklrb)
                                    ? "Another action or input context owns the handoff"
                                    : (
                                       var1
                                          ? "Use released before spear contact"
                                          : (
                                             !bkgufxuqwhybmuazioj.equals(bfnwsoqibfsijfpklrb.bbixakrnafnymyfwsat())
                                                ? "Module settings changed"
                                                : (
                                                   !brjmflnnuwtobramjjj(bqiqwgcwfiqfcqiznbm.method_6047())
                                                      ? "Source spear changed"
                                                      : (
                                                         bsodwdcrpxgduxsysfq == null
                                                               || bkctflqpmnptkckehdv(bfnwsoqibfsijfpklrb, bsodwdcrpxgduxsysfq)
                                                                  && bidiszzbbfpxgtknvea(bsodwdcrpxgduxsysfq)
                                                            ? (
                                                               bsodwdcrpxgduxsysfq != null
                                                                     && !berntusksscbjpgflfi.bupygvyzoqrnereiahd()
                                                                     && bvvjsfohvxmiundfxqx(bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs())
                                                                     && !bgilktnbqxbldbtfukt()
                                                                  ? "Spear aim lost before contact"
                                                                  : (
                                                                     berntusksscbjpgflfi.bbommqicrrgcgiwqodo(bqiqwgcwfiqfcqiznbm.field_6012)
                                                                        ? "Charge session timed out"
                                                                        : null
                                                                  )
                                                            )
                                                            : "Locked target is no longer allowed"
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  );
               if (var2 != null) {
                  bkctflqpmnptkckehdv(var0 || var1, var2);
               }
            }
         }
      }
   }

   public static boolean bzszyxyyfxuuqsfgisx() {
      if (bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()) {
         com.bulletclient.client.util.spear.bkctflqpmnptkckehdv.bhckqojyhxidraerpml();
         return false;
      } else {
         bhckqojyhxidraerpml();
         if (bfnwsoqibfsijfpklrb != null && berntusksscbjpgflfi.bzwkmsbctmswmygrkat() == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CANCELLED) {
            bhlnjkjecynkkuuajfo(false);
            return true;
         } else if (bfnwsoqibfsijfpklrb == null && bschhmpmrqkyuwzcamy != null) {
            return bnfiujeoduvffqatfrn();
         } else if (bfnwsoqibfsijfpklrb == null) {
            return bbjiivrudxkkxwwmzoh();
         } else if (!bumhxayvwfsbxocvojr()) {
            bktwfujppoqgyvfriue();
            return false;
         } else if (berntusksscbjpgflfi.bzwkmsbctmswmygrkat() != bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING) {
            return true;
         } else if ((
               !bqiqwgcwfiqfcqiznbm.method_6115()
                  || bqiqwgcwfiqfcqiznbm.method_6058() == class_1268.field_5808 && brjmflnnuwtobramjjj(bqiqwgcwfiqfcqiznbm.method_6030())
            )
            && (bqiqwgcwfiqfcqiznbm.method_6115() || berntusksscbjpgflfi.bupygvyzoqrnereiahd())) {
            if (!berntusksscbjpgflfi.bkctflqpmnptkckehdv(bqiqwgcwfiqfcqiznbm.field_6012, bfnwsoqibfsijfpklrb.bhqwpopdzaynuxqynzm(), 0)) {
               if (berntusksscbjpgflfi.bwghwelqtsccihxuthz() >= 0 && bfnwsoqibfsijfpklrb.bhqwpopdzaynuxqynzm()) {
                  bnfiksxhvqhbkefhdec = "Waiting for received own spear damage; client prediction is not confirmation";
               }

               return true;
            } else {
               return bpfkwcedarhflfxgbbh();
            }
         } else {
            bhlnjkjecynkkuuajfo(false);
            return true;
         }
      }
   }

   public static void bjfwypwpklrsxhrzgxu() {
      if (bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()) {
         com.bulletclient.client.util.spear.bkctflqpmnptkckehdv.bjfwypwpklrsxhrzgxu();
      } else {
         bhckqojyhxidraerpml();
         if (bfnwsoqibfsijfpklrb != null && bumhxayvwfsbxocvojr()) {
            btaomodwytqnozbssan var0 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
            if (var0 == null) {
               beyxiaghlbiardbzvub();
            } else {
               class_1297 var1 = brdmrfeixepxqautxdi(var0);
               bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var2 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
               if (var1 != null
                  && bkctflqpmnptkckehdv(bfnwsoqibfsijfpklrb, var1)
                  && (bsodwdcrpxgduxsysfq == null || bsodwdcrpxgduxsysfq == var1)
                  && var2 != null
                  && var2.connection() == bssjifcbliuubueddkh
                  && var2.player() == bqiqwgcwfiqfcqiznbm
                  && var2.level() == bsgjhcgcrotdlheiueq
                  && buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv(
                     var2,
                     var2.yaw(),
                     var2.pitch(),
                     bqiqwgcwfiqfcqiznbm.method_23317(),
                     bqiqwgcwfiqfcqiznbm.method_23318(),
                     bqiqwgcwfiqfcqiznbm.method_23321(),
                     bqiqwgcwfiqfcqiznbm.method_5751()
                  )) {
                  class_746 var3 = bqiqwgcwfiqfcqiznbm;
                  float var4 = var3.method_36454();
                  float var5 = var3.method_36455();
                  float var6 = var3.method_5791();

                  try {
                     var3.method_36456(var2.yaw());
                     var3.method_36457(var2.pitch());
                     var3.method_5847(var2.yaw());
                     beyxiaghlbiardbzvub();
                  } finally {
                     var3.method_36456(var4);
                     var3.method_36457(var5);
                     var3.method_5847(var6);
                  }
               } else {
                  bnfiksxhvqhbkefhdec = "Waiting for the same target's dispatched aim";
               }
            }
         }
      }
   }

   private static void beyxiaghlbiardbzvub() {
      if (berntusksscbjpgflfi.bzwkmsbctmswmygrkat() == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING) {
         bdjeelbvkcmzzabkecz();
      }
   }

   private static boolean bpfkwcedarhflfxgbbh() {
      btaomodwytqnozbssan var0 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
      if (var0 == null) {
         return bpskagqoudlwhfnmvmm();
      } else {
         class_1297 var1 = brdmrfeixepxqautxdi(var0);
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var2 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
         if (var1 == bsodwdcrpxgduxsysfq && bsxubcxqdnuuobulofm(var2)) {
            class_746 var3 = bqiqwgcwfiqfcqiznbm;
            float var4 = var3.method_36454();
            float var5 = var3.method_5791();
            float var6 = var3.method_36455();

            boolean var7;
            try {
               var3.method_36456(var2.yaw());
               var3.method_5847(var2.yaw());
               var3.method_36457(var2.pitch());
               var7 = bpskagqoudlwhfnmvmm();
            } finally {
               var3.method_36456(var4);
               var3.method_5847(var5);
               var3.method_36457(var6);
            }

            return var7;
         } else {
            bnfiksxhvqhbkefhdec = "Waiting for the same target's dispatched aim";
            return true;
         }
      }
   }

   private static boolean bbjiivrudxkkxwwmzoh() {
      bqvfnbleutdmpguxhqn var0 = bqvfnbleutdmpguxhqn.bhywlswxhlajfsdmnut();
      if (bschhmpmrqkyuwzcamy == null
         && bsxubcxqdnuuobulofm(var0)
         && !bkclvutpcafsyzycrdr.field_1724.method_24828()
         && !(bkclvutpcafsyzycrdr.field_1724.method_18798().field_1351 >= -0.01)
         && bkclvutpcafsyzycrdr.field_1724.method_6115()
         && bkclvutpcafsyzycrdr.field_1724.method_6058() == class_1268.field_5808
         && benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1904)
         && !benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1886)
         && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
         && bkclvutpcafsyzycrdr.field_1724.field_7512 == bkclvutpcafsyzycrdr.field_1724.field_7498
         && bkclvutpcafsyzycrdr.field_1724.field_7512.method_34255().method_7960()) {
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var1 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         int var2 = bkclvutpcafsyzycrdr.field_1724.method_31548().method_67532();
         class_1799 var3 = bkclvutpcafsyzycrdr.field_1724.method_6047();
         if (var1 != null
            && var3.method_58694(class_9334.field_63632) != null
            && brtrqdjaojhkiehriqq(var0)
            && var0.bogltrkimytylbnqqve(var2)
            && var0.bdweqfedteebsuatzjt(var3)
            && class_1799.method_31577(var3, bkclvutpcafsyzycrdr.field_1724.method_6030())) {
            bfnwsoqibfsijfpklrb = var0;
            bqiqwgcwfiqfcqiznbm = bkclvutpcafsyzycrdr.field_1724;
            bsgjhcgcrotdlheiueq = bkclvutpcafsyzycrdr.field_1687;
            bssjifcbliuubueddkh = var1.connection();
            bplvcsrhljnbrdcrqen = var1.epoch();
            bkgufxuqwhybmuazioj = var0.bbixakrnafnymyfwsat();
            bsodwdcrpxgduxsysfq = null;
            bzyagshizlzjlfwqpby = var2;
            spearSlot = var2;
            bfrtitookepizlpknen = var3.method_7972();
            bvgtesqtoyniprygsab = 0.0F;
            bvmrkrrutxgqzjsyyqn = false;
            berntusksscbjpgflfi.bhapaoucoksdlnuxexu(bqiqwgcwfiqfcqiznbm.field_6012);
            bqgtowltcdronplblpo.bfxqezogxjgsojjjzvw(bqiqwgcwfiqfcqiznbm, bsgjhcgcrotdlheiueq, bzyagshizlzjlfwqpby, var2);
            bnfiksxhvqhbkefhdec = "Observing your physical Use charge";
            booxhfvitmvshtsjbfm = null;
            briqjsvflebwnawlima("adopt physical charge");
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean brmopxyszpjlezihuuo() {
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var0 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      return bschhmpmrqkyuwzcamy != null
         && bkclvutpcafsyzycrdr.field_1724 == bschhmpmrqkyuwzcamy.player()
         && bkclvutpcafsyzycrdr.field_1687 == bschhmpmrqkyuwzcamy.level()
         && bkclvutpcafsyzycrdr.method_1562() != null
         && bkclvutpcafsyzycrdr.method_1562().method_48296() == bschhmpmrqkyuwzcamy.connection()
         && var0 != null
         && var0.epoch() == bschhmpmrqkyuwzcamy.epoch()
         && bkclvutpcafsyzycrdr.method_18854()
         && bkclvutpcafsyzycrdr.method_1569()
         && !bkclvutpcafsyzycrdr.method_1493()
         && bkclvutpcafsyzycrdr.field_1755 == null
         && bkclvutpcafsyzycrdr.field_1724.method_5805();
   }

   private static boolean bobiqjdjuqycwdptzly() {
      if (brmopxyszpjlezihuuo() && bkclvutpcafsyzycrdr.field_1724.method_31548().method_67532() == bschhmpmrqkyuwzcamy.sourceSlot()) {
         class_1799 var0 = bkclvutpcafsyzycrdr.field_1724.method_6047().method_7972();
         var0.method_7974(bschhmpmrqkyuwzcamy.spear().method_7919());
         return class_1799.method_31577(var0, bschhmpmrqkyuwzcamy.spear());
      } else {
         return false;
      }
   }

   private static boolean boagkhfpiylddyfzqkm() {
      return bschhmpmrqkyuwzcamy != null && !bobiqjdjuqycwdptzly();
   }

   private static boolean bsezmkkzdomyqlpmnan() {
      return bobiqjdjuqycwdptzly()
         && !boagkhfpiylddyfzqkm()
         && !com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bvyofmnwozeeismxipk()
         && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(bkclvutpcafsyzycrdr.field_1724, bkclvutpcafsyzycrdr.field_1687, bschhmpmrqkyuwzcamy.connection())
         && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur();
   }

   private static void bspuyrpqytxlkgdltjp() {
      if (bkclvutpcafsyzycrdr.field_1690 != null
         && bkclvutpcafsyzycrdr.field_1724 != null
         && bkclvutpcafsyzycrdr.method_1569()
         && bkclvutpcafsyzycrdr.field_1755 == null) {
         bkclvutpcafsyzycrdr.field_1690.field_1904.method_23481(benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1904));
      }
   }

   private static void bekojfbgwtaepmklxhk(boolean var0) {
      bschhmpmrqkyuwzcamy = null;
      bbkbackdmehqligaftn.bupjcdexpmkvgzzrtxp();
      if (var0) {
         bspuyrpqytxlkgdltjp();
      }
   }

   private static void boeaecxdvywmptqbbun() {
      if (bschhmpmrqkyuwzcamy != null) {
         if (!brmopxyszpjlezihuuo()) {
            bekojfbgwtaepmklxhk(false);
         } else {
            bbkbackdmehqligaftn.bckkgzckssokflycpoy(benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1904));
            if (!bschhmpmrqkyuwzcamy.owner().blnkycjhotsdbmeggss()
               || !bschhmpmrqkyuwzcamy.settings().equals(bschhmpmrqkyuwzcamy.owner().bbixakrnafnymyfwsat())
               || benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1886)) {
               bbkbackdmehqligaftn.byebjhxwxuuhhohvhji();
            }

            int var0 = bkclvutpcafsyzycrdr.field_1724.method_31548().method_67532();
            if (bbkbackdmehqligaftn.bbommqicrrgcgiwqodo(bkclvutpcafsyzycrdr.field_1724.field_6012)) {
               bbkbackdmehqligaftn.byebjhxwxuuhhohvhji();
            }

            if ((var0 == bschhmpmrqkyuwzcamy.sourceSlot() || var0 == bschhmpmrqkyuwzcamy.damageSlot())
               && (var0 != bschhmpmrqkyuwzcamy.sourceSlot() || bobiqjdjuqycwdptzly())) {
               if (var0 == bschhmpmrqkyuwzcamy.damageSlot()) {
                  class_1799 var1 = bkclvutpcafsyzycrdr.field_1724.method_6047().method_7972();
                  var1.method_7974(bschhmpmrqkyuwzcamy.mace().method_7919());
                  if (!class_1799.method_31577(var1, bschhmpmrqkyuwzcamy.mace())) {
                     bekojfbgwtaepmklxhk(true);
                     return;
                  }

                  if (!com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bvyofmnwozeeismxipk()
                     && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
                        bkclvutpcafsyzycrdr.field_1724, bkclvutpcafsyzycrdr.field_1687, bschhmpmrqkyuwzcamy.connection()
                     )
                     && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()) {
                     class_1799 var2 = bkclvutpcafsyzycrdr.field_1724.method_31548().method_5438(bschhmpmrqkyuwzcamy.sourceSlot()).method_7972();
                     var2.method_7974(bschhmpmrqkyuwzcamy.spear().method_7919());
                     if (!class_1799.method_31577(var2, bschhmpmrqkyuwzcamy.spear())) {
                        bekojfbgwtaepmklxhk(true);
                        return;
                     }

                     byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(
                        bkclvutpcafsyzycrdr.field_1724, bkclvutpcafsyzycrdr.field_1687, bschhmpmrqkyuwzcamy.sourceSlot(), "SpearDTap source restoration"
                     );
                     bkclvutpcafsyzycrdr.field_1724.method_31548().method_61496(bschhmpmrqkyuwzcamy.sourceSlot());
                     bxespupezflugvkonkt("source restored");
                  }
               }
            } else {
               bekojfbgwtaepmklxhk(true);
            }
         }
      }
   }

   private static void bxespupezflugvkonkt(String var0) {
      if (bschhmpmrqkyuwzcamy != null && bschhmpmrqkyuwzcamy.owner().bklvjtsvlvrenspwidv() && bkclvutpcafsyzycrdr.field_1724 == bschhmpmrqkyuwzcamy.player()) {
         bjqqeimdrhocnvjgysu.bkctflqpmnptkckehdv(
            bkclvutpcafsyzycrdr.field_1697,
            var0,
            bkclvutpcafsyzycrdr.field_1724.field_6012,
            "phase=RESTORING slot="
               + bkclvutpcafsyzycrdr.field_1724.method_31548().method_67532()
               + " source="
               + bschhmpmrqkyuwzcamy.sourceSlot()
               + " damage="
               + bschhmpmrqkyuwzcamy.damageSlot()
         );
      }
   }

   public static boolean bcbpcrdkufjlpgyyclp() {
      if (bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()) {
         return false;
      } else {
         bhckqojyhxidraerpml();
         if (bfnwsoqibfsijfpklrb == null
            || !bumhxayvwfsbxocvojr()
            || !bvmrkrrutxgqzjsyyqn && (!berntusksscbjpgflfi.bupygvyzoqrnereiahd() || bqiqwgcwfiqfcqiznbm.method_6115())) {
            if (bschhmpmrqkyuwzcamy == null || !brmopxyszpjlezihuuo()) {
               return false;
            } else {
               return !bsezmkkzdomyqlpmnan() ? true : bbkbackdmehqligaftn.bvgzgwrclrwtmyyzdmz(bkclvutpcafsyzycrdr.field_1724.field_6012, true, false);
            }
         } else {
            return true;
         }
      }
   }

   private static boolean bnfiujeoduvffqatfrn() {
      if (bschhmpmrqkyuwzcamy == null) {
         return false;
      } else if (!bsezmkkzdomyqlpmnan()) {
         return true;
      } else {
         boolean var0 = benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1904);
         if (!bbkbackdmehqligaftn.benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1724.field_6012, true, false, var0)) {
            if (bbkbackdmehqligaftn.bvgzgwrclrwtmyyzdmz(bkclvutpcafsyzycrdr.field_1724.field_6012, true, false)) {
               return true;
            } else {
               bekojfbgwtaepmklxhk(true);
               return false;
            }
         } else {
            bqvfnbleutdmpguxhqn var1 = bschhmpmrqkyuwzcamy.owner();
            if (bsxubcxqdnuuobulofm(var1)
               && !bkclvutpcafsyzycrdr.field_1724.method_24828()
               && !(bkclvutpcafsyzycrdr.field_1724.method_18798().field_1351 >= -0.01)
               && !bkclvutpcafsyzycrdr.field_1724.method_6115()
               && !benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1886)
               && brtrqdjaojhkiehriqq(var1)
               && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()) {
               bekojfbgwtaepmklxhk(false);
               bkclvutpcafsyzycrdr.field_1690.field_1904.method_23481(true);
               btaomodwytqnozbssan var2 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();

               try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var3 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("SpearDTapHeldUseRepeat")) {
                  if (var2 instanceof btaomodwytqnozbssan) {
                     try (bkaofnzgxkgroplfqym var5 = bkaofnzgxkgroplfqym.benumylyzzmtucdkghr(var2, class_1268.field_5808)) {
                        if (!var5.ready()) {
                           return false;
                        }

                        bkclvutpcafsyzycrdr.field_1761.method_2919(bkclvutpcafsyzycrdr.field_1724, class_1268.field_5808);
                     }
                  } else {
                     bkclvutpcafsyzycrdr.field_1761.method_2919(bkclvutpcafsyzycrdr.field_1724, class_1268.field_5808);
                  }
               }

               return bbjiivrudxkkxwwmzoh();
            } else {
               bekojfbgwtaepmklxhk(true);
               return false;
            }
         }
      }
   }

   private static boolean brjmflnnuwtobramjjj(class_1799 var0) {
      if (var0 != null && var0.method_58694(class_9334.field_63632) != null) {
         class_1799 var1 = var0.method_7972();
         var1.method_7974(bfrtitookepizlpknen.method_7919());
         return class_1799.method_31577(var1, bfrtitookepizlpknen);
      } else {
         return false;
      }
   }

   private static boolean bgilktnbqxbldbtfukt() {
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var0 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
      if (bsodwdcrpxgduxsysfq != null && var0 != null) {
         double var1 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(bqiqwgcwfiqfcqiznbm, bfrtitookepizlpknen).method_76739(bqiqwgcwfiqfcqiznbm);
         return bqiqwgcwfiqfcqiznbm.method_6057(bsodwdcrpxgduxsysfq)
            && bhlykzwhukwxffliqda.benumylyzzmtucdkghr(bsodwdcrpxgduxsysfq, var0.yaw(), var0.pitch(), var1);
      } else {
         return false;
      }
   }

   private static void bdjeelbvkcmzzabkecz() {
      if (bfnwsoqibfsijfpklrb != null
         && bumhxayvwfsbxocvojr()
         && bsxubcxqdnuuobulofm(bfnwsoqibfsijfpklrb)
         && berntusksscbjpgflfi.bzwkmsbctmswmygrkat() == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING
         && !berntusksscbjpgflfi.bupygvyzoqrnereiahd()
         && bqiqwgcwfiqfcqiznbm.method_6115()
         && bqiqwgcwfiqfcqiznbm.method_6058() == class_1268.field_5808
         && brjmflnnuwtobramjjj(bqiqwgcwfiqfcqiznbm.method_6030())
         && benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1904)
         && !benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1886)
         && !bqiqwgcwfiqfcqiznbm.method_24828()
         && !(bqiqwgcwfiqfcqiznbm.field_6017 <= Math.max(1.5, bfnwsoqibfsijfpklrb.fallDistance()))) {
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var0 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
         if (!bvvjsfohvxmiundfxqx(var0)) {
            bnfiksxhvqhbkefhdec = "Waiting for the current spear aim to be sent";
         } else if (!brtrqdjaojhkiehriqq(bfnwsoqibfsijfpklrb)) {
            bnfiksxhvqhbkefhdec = "Put a mace in an allowed hotbar slot";
         } else {
            class_12123 var1 = (class_12123)bqiqwgcwfiqfcqiznbm.method_6030().method_58694(class_9334.field_63632);
            if (var1 != null && !var1.comp_4960().isEmpty()) {
               int var2 = bqiqwgcwfiqfcqiznbm.method_6048() - var1.comp_4957();
               if (var2 < 0) {
                  bnfiksxhvqhbkefhdec = "Spear charge: " + bqiqwgcwfiqfcqiznbm.method_6048() + "/" + var1.comp_4957() + " ticks before native damage";
               } else {
                  class_746 var3 = bqiqwgcwfiqfcqiznbm;
                  float var4 = var3.method_36454();
                  float var5 = var3.method_36455();
                  float var6 = var3.method_5791();

                  try {
                     var3.method_36456(var0.yaw());
                     var3.method_36457(var0.pitch());
                     var3.method_5847(var0.yaw());
                     bkctflqpmnptkckehdv(var1, var2, var0);
                  } finally {
                     var3.method_36456(var4);
                     var3.method_36457(var5);
                     var3.method_5847(var6);
                  }
               }
            }
         }
      }
   }

   private static class_1309 bykwaaidribnuacprev() {
      class_243 var0 = bqiqwgcwfiqfcqiznbm.method_33571();
      return (class_1309)class_1675.method_75209(
            bqiqwgcwfiqfcqiznbm,
            bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(bqiqwgcwfiqfcqiznbm, bfrtitookepizlpknen),
            var0x -> class_12125.method_75244(bqiqwgcwfiqfcqiznbm, var0x),
            class_3960.field_17558
         )
         .map(
            var0x -> (class_1309)null,
            var1 -> (class_1309)var1.stream()
               .filter(
                  var0xx -> bkctflqpmnptkckehdv(bfnwsoqibfsijfpklrb, var0xx.method_17782())
                     && bidiszzbbfpxgtknvea(var0xx.method_17782())
                     && (bsodwdcrpxgduxsysfq == null || bsodwdcrpxgduxsysfq == var0xx.method_17782())
               )
               .min(Comparator.comparingDouble(var1x -> var1x.method_17784().method_1025(var0)).thenComparingInt(var0xx -> var0xx.method_17782().method_5628()))
               .map(var0xx -> (class_1309)var0xx.method_17782())
               .orElse(null)
         );
   }

   private static void bkctflqpmnptkckehdv(class_12123 var0, int var1, bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var2) {
      class_1309 var3 = bykwaaidribnuacprev();
      if (var3 == null) {
         bnfiksxhvqhbkefhdec = "No native spear contact yet; aim at the same target while falling";
      } else {
         class_243 var4 = class_243.method_1030(var2.pitch(), var2.yaw());
         double var5 = var4.method_1026(class_12123.method_75229(bqiqwgcwfiqfcqiznbm));
         double var7 = Math.max(0.0, var5 - var4.method_1026(class_12123.method_75229(var3)));
         if (Double.isFinite(var5) && Double.isFinite(var7) && ((class_12124)var0.comp_4960().get()).method_75237(var1, var5, var7, 1.0)) {
            bsodwdcrpxgduxsysfq = var3;
            bvgtesqtoyniprygsab = (float)Math.max(0.0, bqiqwgcwfiqfcqiznbm.method_45326(class_5134.field_23721) + Math.floor(var7 * var0.comp_4962()));
            berntusksscbjpgflfi.bqzgxoombcalwexoifg(bqiqwgcwfiqfcqiznbm.field_6012);
            bnfiksxhvqhbkefhdec = "Native spear contact predicted; releasing at the next input phase";
            briqjsvflebwnawlima("spear contact latched: native prediction");
         } else {
            bnfiksxhvqhbkefhdec = var1 > ((class_12124)var0.comp_4960().get()).comp_4965()
               ? "Spear charge expired at " + bqiqwgcwfiqfcqiznbm.method_6048() + " ticks; release and charge again"
               : "Spear speed: forward " + Math.round(var5 * 10.0) / 10.0 + ", relative " + Math.round(var7 * 10.0) / 10.0;
         }
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, class_1297 var1, class_1304 var2, float var3, boolean var4, boolean var5) {
      if (!bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()) {
         if (var5 && var4 && var2 == class_1304.field_6173 && var0 == bkclvutpcafsyzycrdr.field_1724) {
            if (bfnwsoqibfsijfpklrb != null || bbjiivrudxkkxwwmzoh()) {
               if (bumhxayvwfsbxocvojr()
                  && var0 == bqiqwgcwfiqfcqiznbm
                  && bqiqwgcwfiqfcqiznbm.method_6115()
                  && bqiqwgcwfiqfcqiznbm.method_6058() == class_1268.field_5808
                  && brjmflnnuwtobramjjj(bqiqwgcwfiqfcqiznbm.method_6030())
                  && benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1904)
                  && !benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1886)
                  && berntusksscbjpgflfi.bzwkmsbctmswmygrkat() == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING
                  && bsxubcxqdnuuobulofm(bfnwsoqibfsijfpklrb)
                  && bkctflqpmnptkckehdv(bfnwsoqibfsijfpklrb, var1)
                  && bidiszzbbfpxgtknvea(var1)
                  && brtrqdjaojhkiehriqq(bfnwsoqibfsijfpklrb)
                  && (bsodwdcrpxgduxsysfq == null || var1 == bsodwdcrpxgduxsysfq)
                  && !bqiqwgcwfiqfcqiznbm.method_24828()
                  && !(bqiqwgcwfiqfcqiznbm.field_6017 <= Math.max(1.5, bfnwsoqibfsijfpklrb.fallDistance()))) {
                  bsodwdcrpxgduxsysfq = (class_1309)var1;
                  berntusksscbjpgflfi.bqzgxoombcalwexoifg(bqiqwgcwfiqfcqiznbm.field_6012);
                  bvgtesqtoyniprygsab = Float.isFinite(var3) ? Math.max(0.0F, var3) : 0.0F;
                  bnfiksxhvqhbkefhdec = "Native kinetic contact predicted";
               }
            }
         }
      }
   }

   public static void bfxqezogxjgsojjjzvw(class_8143 var0) {
      if (bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()) {
         com.bulletclient.client.util.spear.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(var0);
      } else if (bfnwsoqibfsijfpklrb != null
         && bumhxayvwfsbxocvojr()
         && bsxubcxqdnuuobulofm(bfnwsoqibfsijfpklrb)
         && berntusksscbjpgflfi.bzwkmsbctmswmygrkat() == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING
         && !berntusksscbjpgflfi.bbommqicrrgcgiwqodo(bqiqwgcwfiqfcqiznbm.field_6012)
         && bkgufxuqwhybmuazioj.equals(bfnwsoqibfsijfpklrb.bbixakrnafnymyfwsat())
         && var0.comp_1269() == bqiqwgcwfiqfcqiznbm.method_5628()
         && var0.comp_1268().method_40225(class_8111.field_63287)
         && bqgtowltcdronplblpo.btktsyzjpevueiiqpxe(bqiqwgcwfiqfcqiznbm, bsgjhcgcrotdlheiueq, bqiqwgcwfiqfcqiznbm.method_31548().method_67532())
         && brjmflnnuwtobramjjj(bqiqwgcwfiqfcqiznbm.method_6047())
         && bqiqwgcwfiqfcqiznbm.method_6115()
         && bqiqwgcwfiqfcqiznbm.method_6058() == class_1268.field_5808
         && brjmflnnuwtobramjjj(bqiqwgcwfiqfcqiznbm.method_6030())
         && benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1904)
         && !benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1886)) {
         class_12123 var1 = (class_12123)bqiqwgcwfiqfcqiznbm.method_6030().method_58694(class_9334.field_63632);
         if (var1 != null && bqiqwgcwfiqfcqiznbm.method_6048() >= var1.comp_4957()) {
            if (bsgjhcgcrotdlheiueq.method_8469(var0.comp_1267()) instanceof class_1309 var3
               && bkctflqpmnptkckehdv(bfnwsoqibfsijfpklrb, var3)
               && bidiszzbbfpxgtknvea(var3)
               && (bsodwdcrpxgduxsysfq == null || bsodwdcrpxgduxsysfq == var3)) {
               bsodwdcrpxgduxsysfq = var3;
               berntusksscbjpgflfi.bshxgnxuijttnwgyqct(bqiqwgcwfiqfcqiznbm.field_6012);
               bnfiksxhvqhbkefhdec = "Received own spear hit; ready for the mace handoff";
               briqjsvflebwnawlima("spear contact latched: received own damage");
            }
         }
      }
   }

   public static void bidrlttswdcdyftowfe(class_1297 var0) {
      if (!bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()) {
         if (bfnwsoqibfsijfpklrb != null && bsodwdcrpxgduxsysfq != null && bumhxayvwfsbxocvojr() && var0 == bsodwdcrpxgduxsysfq) {
            berntusksscbjpgflfi.bficlnrxisjppaayhil(bqiqwgcwfiqfcqiznbm.field_6012);
         }
      }
   }

   private static boolean bvvjsfohvxmiundfxqx(bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var0) {
      return var0 != null
         && var0.connection() == bssjifcbliuubueddkh
         && var0.player() == bqiqwgcwfiqfcqiznbm
         && var0.level() == bsgjhcgcrotdlheiueq
         && buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv(
            var0,
            bqiqwgcwfiqfcqiznbm.method_36454(),
            bqiqwgcwfiqfcqiznbm.method_36455(),
            bqiqwgcwfiqfcqiznbm.method_23317(),
            bqiqwgcwfiqfcqiznbm.method_23318(),
            bqiqwgcwfiqfcqiznbm.method_23321(),
            bqiqwgcwfiqfcqiznbm.method_5751()
         );
   }

   private static boolean biwzzcptwarlwsbpttu(class_1799 var0) {
      return bsnsgoscledcgljnroo(var0) != null;
   }

   private static class_3966 bsnsgoscledcgljnroo(class_1799 var0) {
      if (var0.method_31574(class_1802.field_49814)
         && bsodwdcrpxgduxsysfq != null
         && bqiqwgcwfiqfcqiznbm.method_6057(bsodwdcrpxgduxsysfq)
         && bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(bqiqwgcwfiqfcqiznbm, var0).method_76735(bqiqwgcwfiqfcqiznbm, bsodwdcrpxgduxsysfq.method_5829(), 0.0)) {
         return bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(bqiqwgcwfiqfcqiznbm, var0)
                  .method_76733(bqiqwgcwfiqfcqiznbm, 0.0F, var0x -> !var0x.method_7325() && var0x.method_5863()) instanceof class_3966 var2
               && var2.method_17782() == bsodwdcrpxgduxsysfq
            ? var2
            : null;
      } else {
         return null;
      }
   }

   private static boolean bsxubcxqdnuuobulofm(bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var0) {
      return var0 != null
         && var0.connection() == bssjifcbliuubueddkh
         && var0.player() == bqiqwgcwfiqfcqiznbm
         && var0.level() == bsgjhcgcrotdlheiueq
         && buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv(
            var0,
            var0.yaw(),
            var0.pitch(),
            bqiqwgcwfiqfcqiznbm.method_23317(),
            bqiqwgcwfiqfcqiznbm.method_23318(),
            bqiqwgcwfiqfcqiznbm.method_23321(),
            bqiqwgcwfiqfcqiznbm.method_5751()
         );
   }

   private static void bmltgtyahuzmwdhcvsh(int var0) {
      bschhmpmrqkyuwzcamy = new bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(
         bfnwsoqibfsijfpklrb,
         bqiqwgcwfiqfcqiznbm,
         bsgjhcgcrotdlheiueq,
         bssjifcbliuubueddkh,
         bplvcsrhljnbrdcrqen,
         bkgufxuqwhybmuazioj,
         bzyagshizlzjlfwqpby,
         var0,
         bfrtitookepizlpknen.method_7972(),
         bqiqwgcwfiqfcqiznbm.method_31548().method_5438(var0).method_7972()
      );
      bbkbackdmehqligaftn.blyosljivckuietwish(bqiqwgcwfiqfcqiznbm.field_6012, bfnwsoqibfsijfpklrb.bampzytkdsuyeavbdpd());
      bqgtowltcdronplblpo.bupjcdexpmkvgzzrtxp();
   }

   private static boolean bpskagqoudlwhfnmvmm() {
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var0 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      if (!bsxubcxqdnuuobulofm(bfnwsoqibfsijfpklrb)
         || !bumhxayvwfsbxocvojr()
         || !bkctflqpmnptkckehdv(bfnwsoqibfsijfpklrb, bsodwdcrpxgduxsysfq)
         || bqiqwgcwfiqfcqiznbm.method_24828()
         || bqiqwgcwfiqfcqiznbm.field_6017 <= Math.max(1.5, bfnwsoqibfsijfpklrb.fallDistance())) {
         bkctflqpmnptkckehdv(false, "Mace fall or target window ended");
         return true;
      } else if (var0 != null
         && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(bqiqwgcwfiqfcqiznbm, bsgjhcgcrotdlheiueq, bssjifcbliuubueddkh)
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(bqiqwgcwfiqfcqiznbm, bsgjhcgcrotdlheiueq, bqiqwgcwfiqfcqiznbm.field_6012)) {
         int var1 = bqvfnbleutdmpguxhqn(bfnwsoqibfsijfpklrb);
         if (var1 < 0) {
            bkctflqpmnptkckehdv(false, "Put a mace in an allowed hotbar slot");
            return true;
         } else {
            class_1799 var2 = bqiqwgcwfiqfcqiznbm.method_31548().method_5438(var1);
            if (!bsxubcxqdnuuobulofm(bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs())) {
               bnfiksxhvqhbkefhdec = "Waiting for the current native movement context";
               briqjsvflebwnawlima("waiting for native movement context");
               return true;
            } else {
               class_3966 var3 = bsnsgoscledcgljnroo(var2);
               if (var3 == null) {
                  bnfiksxhvqhbkefhdec = "Spear hit latched; keep charging until mace contact";
                  briqjsvflebwnawlima("waiting for mace contact");
                  return true;
               } else if ((!bfnwsoqibfsijfpklrb.bvcrrcdhiynpxihgloc() || !(bqiqwgcwfiqfcqiznbm.method_7261(0.0F) < 1.0F))
                  && !bqiqwgcwfiqfcqiznbm.method_75202(var2, 0)) {
                  class_239 var4 = bkclvutpcafsyzycrdr.field_1765;
                  class_1297 var5 = bkclvutpcafsyzycrdr.field_1692;
                  class_746 var6 = bqiqwgcwfiqfcqiznbm;
                  class_638 var7 = bsgjhcgcrotdlheiueq;
                  beafozdegvsgkqwbicr = true;
                  blebquztdjwwbxckvmn = var0;
                  bnpkxldemhuwaikumln = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
                  bhlzqlsgkxysdvrzrpf = bqiqwgcwfiqfcqiznbm.field_6012;
                  byubsgbksbthbuwcdou = var2.method_7972();
                  bqnycfqbsebszetysto = var1;
                  bxkxunzmghkqycyyrmx = bqiqwgcwfiqfcqiznbm.method_36454();
                  btrvusrljoeapjawacn = bqiqwgcwfiqfcqiznbm.method_36455();

                  boolean var9;
                  try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var8 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("SpearDTapFinish")) {
                     byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(bqiqwgcwfiqfcqiznbm, bsgjhcgcrotdlheiueq, var1, "SpearDTap native mace handoff");
                     bqiqwgcwfiqfcqiznbm.method_31548().method_61496(var1);
                     if (bqiqwgcwfiqfcqiznbm.method_31548().method_67532() == var1
                        && class_1799.method_31577(byubsgbksbthbuwcdou, bqiqwgcwfiqfcqiznbm.method_6047())) {
                        bmltgtyahuzmwdhcvsh(var1);
                        briqjsvflebwnawlima("mace selected");
                        bkclvutpcafsyzycrdr.field_1690.field_1904.method_23481(false);
                        bvmrkrrutxgqzjsyyqn = true;
                        bkclvutpcafsyzycrdr.field_1761.method_2897(bqiqwgcwfiqfcqiznbm);
                        if (bqiqwgcwfiqfcqiznbm.method_6115()) {
                           bkctflqpmnptkckehdv(false, "Native Use did not release");
                           return true;
                        }

                        berntusksscbjpgflfi.bhoxsfmfzgalrtsyaxx(bqiqwgcwfiqfcqiznbm.field_6012);
                        berntusksscbjpgflfi.bkdugaxewkiogvvvbsz();
                        briqjsvflebwnawlima("Use released");
                        var3 = bsnsgoscledcgljnroo(bqiqwgcwfiqfcqiznbm.method_6047());
                        if (var3 != null && boayzxcusktlahhgnck(bsodwdcrpxgduxsysfq)) {
                           bkclvutpcafsyzycrdr.field_1765 = var3;
                           bkclvutpcafsyzycrdr.field_1692 = bsodwdcrpxgduxsysfq;
                           bxaqqozwyrhwlejryef = true;

                           try {
                              ((MinecraftAttackInvoker)bkclvutpcafsyzycrdr).bullet$invokeStartAttack();
                           } finally {
                              bxaqqozwyrhwlejryef = false;
                           }

                           if (!bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr(var0)) {
                              briqjsvflebwnawlima("mace attack rejected: native admission");
                           } else {
                              briqjsvflebwnawlima("mace attack admitted");
                              bbkbackdmehqligaftn.bbcnwnsagshdshpfueg(benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1904));
                           }

                           return true;
                        }

                        briqjsvflebwnawlima("mace attack rejected: final native proof");
                        return true;
                     }

                     bkctflqpmnptkckehdv(true, "Mace selection changed before handoff");
                     var9 = true;
                  } finally {
                     beafozdegvsgkqwbicr = false;
                     bxaqqozwyrhwlejryef = false;
                     blebquztdjwwbxckvmn = null;
                     bnpkxldemhuwaikumln = null;
                     byubsgbksbthbuwcdou = class_1799.field_8037;
                     bqnycfqbsebszetysto = -1;
                     if (bkclvutpcafsyzycrdr.field_1724 == var6 && bkclvutpcafsyzycrdr.field_1687 == var7) {
                        bkclvutpcafsyzycrdr.field_1765 = var4;
                        bkclvutpcafsyzycrdr.field_1692 = var5;
                     }

                     if (bschhmpmrqkyuwzcamy != null) {
                        bktwfujppoqgyvfriue();
                     }
                  }

                  return var9;
               } else {
                  bnfiksxhvqhbkefhdec = "Waiting for the mace's native charge";
                  briqjsvflebwnawlima("waiting for native mace readiness");
                  return true;
               }
            }
         }
      } else {
         briqjsvflebwnawlima("waiting for native action admission");
         return true;
      }
   }

   private static boolean bjjgvjuycdfylyejgkz(class_1297 var0) {
      return bxaqqozwyrhwlejryef && boayzxcusktlahhgnck(var0);
   }

   private static boolean boayzxcusktlahhgnck(class_1297 var0) {
      return bfnwsoqibfsijfpklrb != null
         && blebquztdjwwbxckvmn != null
         && bumhxayvwfsbxocvojr()
         && bsxubcxqdnuuobulofm(bfnwsoqibfsijfpklrb)
         && bkgufxuqwhybmuazioj.equals(bfnwsoqibfsijfpklrb.bbixakrnafnymyfwsat())
         && var0 == bsodwdcrpxgduxsysfq
         && bkctflqpmnptkckehdv(bfnwsoqibfsijfpklrb, bsodwdcrpxgduxsysfq)
         && bidiszzbbfpxgtknvea(bsodwdcrpxgduxsysfq)
         && bqiqwgcwfiqfcqiznbm.field_6012 == bhlzqlsgkxysdvrzrpf
         && bvmrkrrutxgqzjsyyqn
         && !bqiqwgcwfiqfcqiznbm.method_6115()
         && !bkclvutpcafsyzycrdr.field_1690.field_1904.method_1434()
         && !benumylyzzmtucdkghr(bkclvutpcafsyzycrdr.field_1690.field_1886)
         && !bqiqwgcwfiqfcqiznbm.method_24828()
         && bqiqwgcwfiqfcqiznbm.field_6017 > Math.max(1.5, bfnwsoqibfsijfpklrb.fallDistance())
         && (!bfnwsoqibfsijfpklrb.bvcrrcdhiynpxihgloc() || bqiqwgcwfiqfcqiznbm.method_7261(0.0F) >= 1.0F)
         && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         && !bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr(blebquztdjwwbxckvmn)
         && bsxubcxqdnuuobulofm(bnpkxldemhuwaikumln)
         && bqiqwgcwfiqfcqiznbm.method_36454() == bxkxunzmghkqycyyrmx
         && bqiqwgcwfiqfcqiznbm.method_36455() == btrvusrljoeapjawacn
         && bqiqwgcwfiqfcqiznbm.method_31548().method_67532() == bqnycfqbsebszetysto
         && biwzzcptwarlwsbpttu(bqiqwgcwfiqfcqiznbm.method_6047())
         && !byubsgbksbthbuwcdou.method_7960()
         && class_1799.method_31577(byubsgbksbthbuwcdou, bqiqwgcwfiqfcqiznbm.method_6047())
         && brjmflnnuwtobramjjj(bqiqwgcwfiqfcqiznbm.method_31548().method_5438(spearSlot))
         && !bqiqwgcwfiqfcqiznbm.method_75202(bqiqwgcwfiqfcqiznbm.method_6047(), 0);
   }

   public static boolean bzabxccfmtvhlygaguo(class_1297 var0) {
      return bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()
         ? com.bulletclient.client.util.spear.bkctflqpmnptkckehdv.bzabxccfmtvhlygaguo(var0)
         : !bxaqqozwyrhwlejryef || bjjgvjuycdfylyejgkz(var0);
   }

   public static boolean bvzncaqippgtpxglfhg(class_1297 var0) {
      return bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()
         ? com.bulletclient.client.util.spear.bkctflqpmnptkckehdv.bvzncaqippgtpxglfhg(var0)
         : bxaqqozwyrhwlejryef && bjjgvjuycdfylyejgkz(var0);
   }

   public static boolean bamlyporgcrlsldxtee() {
      return bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc() ? com.bulletclient.client.util.spear.bkctflqpmnptkckehdv.bamlyporgcrlsldxtee() : bxaqqozwyrhwlejryef;
   }

   public static int bazocfconrpuzngevyy(int var0) {
      if (bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()) {
         return com.bulletclient.client.util.spear.bkctflqpmnptkckehdv.bazocfconrpuzngevyy(var0);
      } else {
         return beafozdegvsgkqwbicr
               && bumhxayvwfsbxocvojr()
               && bqgtowltcdronplblpo.btktsyzjpevueiiqpxe(bqiqwgcwfiqfcqiznbm, bsgjhcgcrotdlheiueq, var0)
               && var0 == spearSlot
            ? bzyagshizlzjlfwqpby
            : var0;
      }
   }

   public static void bhlnjkjecynkkuuajfo(boolean var0) {
      if (bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()) {
         com.bulletclient.client.util.spear.bkctflqpmnptkckehdv.bhlnjkjecynkkuuajfo(var0);
      } else if (bfnwsoqibfsijfpklrb == null) {
         bbkbackdmehqligaftn.byebjhxwxuuhhohvhji();
         boeaecxdvywmptqbbun();
         if (bschhmpmrqkyuwzcamy != null && bsezmkkzdomyqlpmnan()) {
            bekojfbgwtaepmklxhk(true);
         }
      } else {
         boolean var1 = bumhxayvwfsbxocvojr();
         boolean var2 = bvmrkrrutxgqzjsyyqn && var1;
         if (!var0
            && var1
            && bqgtowltcdronplblpo.btktsyzjpevueiiqpxe(bqiqwgcwfiqfcqiznbm, bsgjhcgcrotdlheiueq, bqiqwgcwfiqfcqiznbm.method_31548().method_67532())) {
            if (!bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(bqiqwgcwfiqfcqiznbm, bsgjhcgcrotdlheiueq, bssjifcbliuubueddkh)) {
               berntusksscbjpgflfi.bqkygwxqiuclgvfqitn();
               return;
            }

            int var3 = bqgtowltcdronplblpo.btewvctgzwuxdhjclwb(bqiqwgcwfiqfcqiznbm, bsgjhcgcrotdlheiueq, bqiqwgcwfiqfcqiznbm.method_31548().method_67532());
            if (var3 >= 0 && var3 != bqiqwgcwfiqfcqiznbm.method_31548().method_67532()) {
               byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(bqiqwgcwfiqfcqiznbm, bsgjhcgcrotdlheiueq, var3, "SpearDTap charged cancellation");
               bqiqwgcwfiqfcqiznbm.method_31548().method_61496(var3);
            }
         }

         bktwfujppoqgyvfriue();
         if (var2 && bschhmpmrqkyuwzcamy == null) {
            bspuyrpqytxlkgdltjp();
         }
      }
   }

   private static void bktwfujppoqgyvfriue() {
      bvmrkrrutxgqzjsyyqn = false;
      bfnwsoqibfsijfpklrb = null;
      bqiqwgcwfiqfcqiznbm = null;
      bsgjhcgcrotdlheiueq = null;
      bssjifcbliuubueddkh = null;
      bsodwdcrpxgduxsysfq = null;
      bkgufxuqwhybmuazioj = null;
      bfrtitookepizlpknen = class_1799.field_8037;
      bqgtowltcdronplblpo.bupjcdexpmkvgzzrtxp();
      berntusksscbjpgflfi.bupjcdexpmkvgzzrtxp();
      byubsgbksbthbuwcdou = class_1799.field_8037;
   }

   public static String bvgzgwrclrwtmyyzdmz(bqvfnbleutdmpguxhqn var0) {
      if (bqvfnbleutdmpguxhqn.btsykialzlhnjgbcjmc()) {
         return com.bulletclient.client.util.spear.bkctflqpmnptkckehdv.bvgzgwrclrwtmyyzdmz(var0);
      } else if (booxhfvitmvshtsjbfm != null && System.nanoTime() < btaxzodjsayrvtxclac) {
         return "Stopped: " + booxhfvitmvshtsjbfm;
      } else if (bfnwsoqibfsijfpklrb == var0) {
         return bnfiksxhvqhbkefhdec;
      } else if (bkclvutpcafsyzycrdr.field_1724 == null || bkclvutpcafsyzycrdr.field_1687 == null) {
         return null;
      } else if (!bkclvutpcafsyzycrdr.field_1724.method_24828() && !(bkclvutpcafsyzycrdr.field_1724.method_18798().field_1351 >= -0.01)) {
         if (!bkclvutpcafsyzycrdr.field_1724.method_6115() || bkclvutpcafsyzycrdr.field_1724.method_6047().method_58694(class_9334.field_63632) == null) {
            return "Select your spear and hold Use to charge it";
         } else if (!brtrqdjaojhkiehriqq(var0)) {
            return "Put a mace in an allowed hotbar slot";
         } else {
            return !bsxubcxqdnuuobulofm(var0)
               ? "Waiting for item use, equipment, or packet ownership to finish"
               : "Keep Use held and aim at the target while falling";
         }
      } else {
         return "Gain height manually, then fall toward the aimed target";
      }
   }

   private record bkctflqpmnptkckehdv(
      bqvfnbleutdmpguxhqn owner,
      class_746 player,
      class_638 level,
      Object connection,
      long epoch,
      String settings,
      int sourceSlot,
      int damageSlot,
      class_1799 spear,
      class_1799 mace
   ) {
   }
}
