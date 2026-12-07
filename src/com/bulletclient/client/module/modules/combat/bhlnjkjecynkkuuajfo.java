package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bcelrbgusqneyedjyxk;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.beysvrqjyqeyqylkdbq;
import com.bulletclient.client.util.bkykmegfinelitlbczf;
import com.bulletclient.client.util.bohghbawvtoqsfyvaxk;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bhlnjkjecynkkuuajfo extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan {
   private static final int bwhetmtkaqoupbdjpib = 64;
   private static final int bhtywxfzlydulkjqmlp = 128;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw btfgxfkpmamkbrubfkv = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Aim Math", "Regular", "Regular", "Smooth")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bmetikeakxfjrusykrz = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Aim Vector", "Lead", new String[]{"Straight", "Lead"}, "aim_vector_v2")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bmnqkbojfozpbroukbu = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Target Priority", "Nearest", "Nearest", "Crosshair", "Health")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bteppoavkubhuebqgxl = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Random", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bplhaxlryryisajvvjo = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Silent Rotations", true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bxudfgrtjwwcjrxruyq = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Silent Response", "Instant", new String[]{"Instant", "Controlled"}, "silent_response")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdwtlzqmwxjphwegupy = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", false)
   );
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bqyhgplooxrsbdyogka = this.add(
      new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Horizontal", 30.0, 600.0, 30.0, 600.0, true)
   );
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz boyvubntmubxyokhkwz = this.add(
      new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Vertical", 30.0, 600.0, 30.0, 600.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxzxrmecelfyyxlrepw = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", "tracking_range_v2", 64.0, 1.0, 128.0, false, 0.5)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blyqtdriicjngnsqxkw = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("FOV", 360.0, 1.0, 360.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkmzwpoxlibxzoulpel = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Multipoint", 50.0, 0.0, 100.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxaaehrmwvgxrppuusg = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Target Players", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw boeyxzpnhkmtgpnavxc = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Target Mobs", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzfmvazvfevuowrkioo = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Flight Steering", "flight_steering", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgzvlggrxpkzhawkuip = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Flight Prediction", "flight_prediction", true)
   );
   private final bohghbawvtoqsfyvaxk bvfwzjyhvawaunnvmps = new bohghbawvtoqsfyvaxk(true);
   private Object bdbspcpoqbxuejzuqli;
   private Object bymervjplwcdklytlot;
   private Object bjifirxiremwfrlcwjw;
   private Object bgzxtxglarkaevurudn;
   private Object burxgnnbjxvqlsgnfix;
   private class_1799 bvnkpzjkwvzkzsbearp = class_1799.field_8037;
   private int bxqaknrvcswipgrhkof = -1;
   private int bhanlzmyqzxtiwmslan = Integer.MIN_VALUE;
   private boolean bblltyonbzvojulimlr;
   private class_1309 berrngmdgxksiozpbkt;
   private boolean bkpvqheuybvsszrbpxp;
   private double biiphvaqhycmspgbeli = Double.NaN;
   private String bnfiksxhvqhbkefhdec = "Hold a spear to track targets";

   public bhlnjkjecynkkuuajfo() {
      super(
         "SpearAssist",
         "Tracks targets while holding a spear; tracking Range does not extend native hits",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      this.btfgxfkpmamkbrubfkv.benumylyzzmtucdkghr(this::bzwfdorxgcdeyrvgzkx);
      this.bteppoavkubhuebqgxl.benumylyzzmtucdkghr(this::bzwfdorxgcdeyrvgzkx);
      this.bqyhgplooxrsbdyogka.benumylyzzmtucdkghr(this::bzwfdorxgcdeyrvgzkx);
      this.boyvubntmubxyokhkwz.benumylyzzmtucdkghr(this::bzwfdorxgcdeyrvgzkx);
      this.bgzvlggrxpkzhawkuip.benumylyzzmtucdkghr(this.bzfmvazvfevuowrkioo::bmwcsftxhkayxvxszyk);
      btaomodwytqnozbssan.bkctflqpmnptkckehdv(this);
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobwzwehhhdsnmvhjhg();
      this.bnfiksxhvqhbkefhdec = "Disabled";
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.blnkycjhotsdbmeggss()) {
         if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.method_1562() != null) {
            this.bdnkcvznynblntyagif();
            int var1 = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
            if (this.bgzxtxglarkaevurudn != this.bxlmatrogqhhngijwkl.field_1724
               || this.burxgnnbjxvqlsgnfix != this.bxlmatrogqhhngijwkl.field_1687
               || this.bhanlzmyqzxtiwmslan != var1) {
               this.bgzxtxglarkaevurudn = this.bxlmatrogqhhngijwkl.field_1724;
               this.burxgnnbjxvqlsgnfix = this.bxlmatrogqhhngijwkl.field_1687;
               this.bhanlzmyqzxtiwmslan = var1;
               String var2 = this.bdbypwtjgwzfcsdlfqe();
               if (var2 != null) {
                  this.bxeoqrzhizjkdhdcazt();
                  this.bnfiksxhvqhbkefhdec = var2;
               } else {
                  beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var3 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
                  if (var3 != null && Float.isFinite(var3.yaw()) && Float.isFinite(var3.pitch())) {
                     class_243 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_33571();
                     com.bulletclient.client.util.bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv var5 = this.benumylyzzmtucdkghr(var4, var3.yaw(), var3.pitch());
                     if (var5 == null) {
                        this.bxeoqrzhizjkdhdcazt();
                        this.bnfiksxhvqhbkefhdec = "No eligible target inside tracking Range / FOV";
                     } else {
                        if (this.berrngmdgxksiozpbkt != var5.target()) {
                           this.bvfwzjyhvawaunnvmps.bupjcdexpmkvgzzrtxp();
                           this.berrngmdgxksiozpbkt = (class_1309)var5.target();
                           this.bkpvqheuybvsszrbpxp = false;
                        }

                        if (!this.bteppoavkubhuebqgxl.bmwcsftxhkayxvxszyk() || !this.bzwfdorxgcdeyrvgzkx()) {
                           this.bkpvqheuybvsszrbpxp = false;
                           this.biiphvaqhycmspgbeli = Double.NaN;
                        } else if (!this.bkpvqheuybvsszrbpxp) {
                           this.biiphvaqhycmspgbeli = ThreadLocalRandom.current().nextDouble();
                           this.bkpvqheuybvsszrbpxp = true;
                        }

                        com.bulletclient.client.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var6 = var5.aim();
                        com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var7 = this.bqvdvpmbaqjnapcphxm(this.berrngmdgxksiozpbkt);
                        class_243 var8 = new class_243(var6.point().x() + var7.x(), var6.point().y() + var7.y(), var6.point().z() + var7.z());
                        class_243 var9 = this.bxlmatrogqhhngijwkl.field_1724.method_6128() && this.bgzvlggrxpkzhawkuip.bmwcsftxhkayxvxszyk()
                           ? var4.method_1019(batqmzqcbmuzfjtbnmu(this.bxlmatrogqhhngijwkl.field_1724.method_18798()))
                           : var4;
                        class_243 var10 = var8.method_1020(var9);
                        float var11 = this.bplhaxlryryisajvvjo.bmwcsftxhkayxvxszyk()
                           ? this.bvfwzjyhvawaunnvmps.sourceYaw()
                           : this.bxlmatrogqhhngijwkl.field_1724.method_36454();
                        float var12 = this.bplhaxlryryisajvvjo.bmwcsftxhkayxvxszyk()
                           ? this.bvfwzjyhvawaunnvmps.sourcePitch()
                           : this.bxlmatrogqhhngijwkl.field_1724.method_36455();
                        if (!bzujzkwqutjsgvveokp(var10)) {
                           var10 = new class_243(var6.point().x(), var6.point().y(), var6.point().z()).method_1020(var4);
                        }

                        boolean var13 = bzujzkwqutjsgvveokp(var10);
                        double var14 = var13 ? Math.toDegrees(Math.atan2(var10.field_1350, var10.field_1352)) - 90.0 : var11;
                        double var16 = var13 ? -Math.toDegrees(Math.atan2(var10.field_1351, Math.hypot(var10.field_1352, var10.field_1350))) : var12;
                        bkykmegfinelitlbczf.bkctflqpmnptkckehdv var18 = !this.bzwfdorxgcdeyrvgzkx()
                           ? bkykmegfinelitlbczf.btewvctgzwuxdhjclwb(var11, var12, var14, var16, bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq())
                           : bkykmegfinelitlbczf.bkctflqpmnptkckehdv(
                              var11,
                              var12,
                              var14,
                              var16,
                              this.bqyhgplooxrsbdyogka.bssqwvmfvyzmqkwuelc(),
                              this.bqyhgplooxrsbdyogka.bvxiifkhmtbttqinsio(),
                              this.boyvubntmubxyokhkwz.bssqwvmfvyzmqkwuelc(),
                              this.boyvubntmubxyokhkwz.bvxiifkhmtbttqinsio(),
                              this.btfgxfkpmamkbrubfkv.bzasaihdbjxonxhsoky("Smooth"),
                              this.biiphvaqhycmspgbeli,
                              bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq()
                           );
                        if (Float.isFinite(var18.yaw()) && Float.isFinite(var18.pitch())) {
                           if (this.bplhaxlryryisajvvjo.bmwcsftxhkayxvxszyk()) {
                              this.bvfwzjyhvawaunnvmps.benumylyzzmtucdkghr(this.berrngmdgxksiozpbkt, var18.yaw(), var18.pitch());
                           } else {
                              this.bvfwzjyhvawaunnvmps.bupjcdexpmkvgzzrtxp();
                              float var19 = class_3532.method_15393(var18.yaw() - this.bxlmatrogqhhngijwkl.field_1724.method_36454());
                              float var20 = var18.pitch() - this.bxlmatrogqhhngijwkl.field_1724.method_36455();
                              this.bxlmatrogqhhngijwkl.field_1724.method_36456(this.bxlmatrogqhhngijwkl.field_1724.method_36454() + var19);
                              this.bxlmatrogqhhngijwkl.field_1724.method_36457(var18.pitch());
                              this.bxlmatrogqhhngijwkl.field_1724.field_5982 += var19;
                              this.bxlmatrogqhhngijwkl.field_1724.field_6004 = class_3532.method_15363(
                                 this.bxlmatrogqhhngijwkl.field_1724.field_6004 + var20, -90.0F, 90.0F
                              );
                           }

                           this.bnfiksxhvqhbkefhdec = this.bplhaxlryryisajvvjo.bmwcsftxhkayxvxszyk() ? "Silent spear tracking" : "Visible spear tracking";
                        } else {
                           this.bxeoqrzhizjkdhdcazt();
                           this.bnfiksxhvqhbkefhdec = "Invalid tracking angles";
                        }
                     }
                  } else {
                     this.bxeoqrzhizjkdhdcazt();
                     this.bnfiksxhvqhbkefhdec = "Waiting for the physical camera";
                  }
               }
            }
         } else {
            this.bobwzwehhhdsnmvhjhg();
            this.bnfiksxhvqhbkefhdec = "No active world";
         }
      }
   }

   private String bdbypwtjgwzfcsdlfqe() {
      if (this.bxlmatrogqhhngijwkl.field_1761 == null
         || this.bxlmatrogqhhngijwkl.field_1755 != null
         || this.bxlmatrogqhhngijwkl.method_1493()
         || !this.bxlmatrogqhhngijwkl.method_1569()
         || this.bxlmatrogqhhngijwkl.method_1560() != this.bxlmatrogqhhngijwkl.field_1724
         || !this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         || this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         || this.bxlmatrogqhhngijwkl.field_1724.field_7512 != this.bxlmatrogqhhngijwkl.field_1724.field_7498) {
         return "Paused: player, window or screen";
      } else if (!bcelrbgusqneyedjyxk.bghnyqmsipbfbcztnyh(this.bxlmatrogqhhngijwkl.field_1724.method_6047())) {
         return "Hold a spear to track targets";
      } else if (this.bxlmatrogqhhngijwkl.field_1724.method_6128() && !this.bzfmvazvfevuowrkioo.bmwcsftxhkayxvxszyk()) {
         return "Enable Flight Steering to track while gliding";
      } else if (this.bxlmatrogqhhngijwkl.field_1724.method_5765()
         || this.bxlmatrogqhhngijwkl.field_1724.method_5681()
         || this.bxlmatrogqhhngijwkl.field_1724.method_6123()) {
         return "Paused: unsupported movement state";
      } else if (!bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs() && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()) {
         btaomodwytqnozbssan var1 = btaomodwytqnozbssan.bzmsllbjpgwqjcipvyo();
         if (var1 != null && var1 != this) {
            return "Yielding to another rotation provider";
         } else {
            com.bulletclient.client.module.modules.combat.bkctflqpmnptkckehdv var2 = com.bulletclient.client.module.modules.combat.bkctflqpmnptkckehdv.bjcrziyjvlrbrxhqnou();
            return !this.bplhaxlryryisajvvjo.bmwcsftxhkayxvxszyk() && var2 != null && var2.blnkycjhotsdbmeggss() ? "Yielding to visible AimAssist" : null;
         }
      } else {
         return "Yielding to native rotation ownership";
      }
   }

   private void bdnkcvznynblntyagif() {
      class_2535 var1 = this.bxlmatrogqhhngijwkl.method_1562().method_48296();
      int var2 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
      class_1799 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
      if (this.bdbspcpoqbxuejzuqli != this.bxlmatrogqhhngijwkl.field_1724
         || this.bymervjplwcdklytlot != this.bxlmatrogqhhngijwkl.field_1687
         || this.bjifirxiremwfrlcwjw != var1
         || this.bxqaknrvcswipgrhkof != var2
         || this.bblltyonbzvojulimlr != this.bplhaxlryryisajvvjo.bmwcsftxhkayxvxszyk()
         || !class_1799.method_7973(this.bvnkpzjkwvzkzsbearp, var3)) {
         this.bxeoqrzhizjkdhdcazt();
         this.bdbspcpoqbxuejzuqli = this.bxlmatrogqhhngijwkl.field_1724;
         this.bymervjplwcdklytlot = this.bxlmatrogqhhngijwkl.field_1687;
         this.bjifirxiremwfrlcwjw = var1;
         this.bxqaknrvcswipgrhkof = var2;
         this.bvnkpzjkwvzkzsbearp = var3.method_7972();
         this.bblltyonbzvojulimlr = this.bplhaxlryryisajvvjo.bmwcsftxhkayxvxszyk();
      }
   }

   private com.bulletclient.client.util.bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv<class_1309> benumylyzzmtucdkghr(class_243 var1, float var2, float var3) {
      Comparator var4 = Comparator.comparingDouble(bhlnjkjecynkkuuajfo.bkctflqpmnptkckehdv::score).thenComparingInt(var0 -> var0.entity().method_5628());
      PriorityQueue var5 = new PriorityQueue(64, var4.reversed());
      double var6 = this.bxzxrmecelfyyxlrepw.bhjfvyxsgudcgswdbor() * this.bxzxrmecelfyyxlrepw.bhjfvyxsgudcgswdbor();

      for (class_1309 var9 : this.bxlmatrogqhhngijwkl
         .field_1687
         .method_8390(
            class_1309.class,
            this.bxlmatrogqhhngijwkl.field_1724.method_5829().method_1014(this.bxzxrmecelfyyxlrepw.bhjfvyxsgudcgswdbor()),
            this::bkctflqpmnptkckehdv
         )) {
         class_238 var10 = var9.method_5829();
         if (!(var10.method_17939() <= 0.0) && !(var10.method_17940() <= 0.0) && !(var10.method_17941() <= 0.0)) {
            class_243 var11 = new class_243(
               class_3532.method_15350(var1.field_1352, var10.field_1323, var10.field_1320),
               class_3532.method_15350(var1.field_1351, var10.field_1322, var10.field_1325),
               class_3532.method_15350(var1.field_1350, var10.field_1321, var10.field_1324)
            );
            double var12 = var1.method_1025(var11);
            if (Double.isFinite(var12) && !(var12 > var6)) {
               double var14 = var9.method_6032() + var9.method_6067();
               double var16 = this.bmnqkbojfozpbroukbu.bzasaihdbjxonxhsoky("Health")
                  ? var14
                  : (this.bmnqkbojfozpbroukbu.bzasaihdbjxonxhsoky("Crosshair") ? this.bkctflqpmnptkckehdv(var1, var10, var2, var3) : var12);
               if (Double.isFinite(var16)) {
                  bhlnjkjecynkkuuajfo.bkctflqpmnptkckehdv var18 = new bhlnjkjecynkkuuajfo.bkctflqpmnptkckehdv(var9, var10, var16, var14);
                  if (var5.size() < 64) {
                     var5.add(var18);
                  } else if (var4.compare(var18, (bhlnjkjecynkkuuajfo.bkctflqpmnptkckehdv)var5.peek()) < 0) {
                     var5.poll();
                     var5.add(var18);
                  }
               }
            }
         }
      }

      ArrayList var19 = new ArrayList(var5);
      var19.sort(var4);
      ArrayList var20 = new ArrayList(var19.size());

      for (bhlnjkjecynkkuuajfo.bkctflqpmnptkckehdv var23 : var19) {
         class_238 var24 = var23.box();
         com.bulletclient.client.util.btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm var13 = new com.bulletclient.client.util.btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm(
            bqvfnbleutdmpguxhqn(var1),
            var2,
            var3,
            this.bxzxrmecelfyyxlrepw.bhjfvyxsgudcgswdbor(),
            false,
            this.blyqtdriicjngnsqxkw.bhjfvyxsgudcgswdbor(),
            180.0,
            com.bulletclient.client.util.btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx.BODY,
            this.bkmzwpoxlibxzoulpel.bhjfvyxsgudcgswdbor(),
            new com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(0.0, 0.0, 0.0)
         );
         var20.add(
            new com.bulletclient.client.util.bupjcdexpmkvgzzrtxp.benumylyzzmtucdkghr<>(
               var23.entity(),
               var23.entity().method_5628(),
               new com.bulletclient.client.util.btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(
                  var24.field_1323, var24.field_1322, var24.field_1321, var24.field_1320, var24.field_1325, var24.field_1324
               ),
               var13,
               var23.health()
            )
         );
      }

      com.bulletclient.client.util.bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr var22 = this.bmnqkbojfozpbroukbu.bzasaihdbjxonxhsoky("Nearest")
         ? com.bulletclient.client.util.bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr.NEAREST
         : (
            this.bmnqkbojfozpbroukbu.bzasaihdbjxonxhsoky("Health")
               ? com.bulletclient.client.util.bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr.HEALTH
               : com.bulletclient.client.util.bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr.CROSSHAIR
         );
      return com.bulletclient.client.util.bupjcdexpmkvgzzrtxp.<class_1309>bkctflqpmnptkckehdv(
            var20,
            this.berrngmdgxksiozpbkt == null ? Integer.MIN_VALUE : this.berrngmdgxksiozpbkt.method_5628(),
            var22,
            false,
            this.bdwtlzqmwxjphwegupy.bmwcsftxhkayxvxszyk(),
            128,
            (var2x, var3x) -> this.bkctflqpmnptkckehdv(var1, var3x)
         )
         .selected();
   }

   private boolean bkctflqpmnptkckehdv(class_1309 var1) {
      if (var1 != this.bxlmatrogqhhngijwkl.field_1724
         && !var1.method_31481()
         && var1.method_5805()
         && !var1.method_7325()
         && var1.method_5863()
         && !var1.method_5767()
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1)
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5722(var1)) {
         return var1 instanceof class_1657
            ? this.bxaaehrmwvgxrppuusg.bmwcsftxhkayxvxszyk()
            : this.boeyxzpnhkmtgpnavxc.bmwcsftxhkayxvxszyk() && var1 instanceof class_1308;
      } else {
         return false;
      }
   }

   private double bkctflqpmnptkckehdv(class_243 var1, class_238 var2, float var3, float var4) {
      class_243 var5 = var2.method_1005().method_1020(var1);
      double var6 = Math.toDegrees(Math.atan2(var5.field_1350, var5.field_1352)) - 90.0;
      double var8 = -Math.toDegrees(Math.atan2(var5.field_1351, Math.hypot(var5.field_1352, var5.field_1350)));
      return Math.hypot(class_3532.method_15338(var6 - var3), var8 - var4);
   }

   private boolean bkctflqpmnptkckehdv(class_243 var1, com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var2) {
      return this.bdwtlzqmwxjphwegupy.bmwcsftxhkayxvxszyk()
         || this.bxlmatrogqhhngijwkl
               .field_1687
               .method_17742(
                  new class_3959(
                     var1, new class_243(var2.x(), var2.y(), var2.z()), class_3960.field_17558, class_242.field_1348, this.bxlmatrogqhhngijwkl.field_1724
                  )
               )
               .method_17783()
            == class_240.field_1333;
   }

   private com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw bqvdvpmbaqjnapcphxm(class_1309 var1) {
      if (!this.bmetikeakxfjrusykrz.bzasaihdbjxonxhsoky("Lead")) {
         return new com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(0.0, 0.0, 0.0);
      } else {
         class_243 var2 = batqmzqcbmuzfjtbnmu(var1.method_18798());
         return new com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var2.field_1352, var2.field_1351, var2.field_1350);
      }
   }

   private static class_243 batqmzqcbmuzfjtbnmu(class_243 var0) {
      return var0 != null
            && Double.isFinite(var0.field_1352)
            && Double.isFinite(var0.field_1351)
            && Double.isFinite(var0.field_1350)
            && var0.method_1027() <= 1024.0
         ? var0
         : class_243.field_1353;
   }

   private static boolean bzujzkwqutjsgvveokp(class_243 var0) {
      if (var0 != null && Double.isFinite(var0.field_1352) && Double.isFinite(var0.field_1351) && Double.isFinite(var0.field_1350)) {
         double var1 = var0.method_1027();
         return Double.isFinite(var1) && var1 > 1.0E-8;
      } else {
         return false;
      }
   }

   private boolean bzwfdorxgcdeyrvgzkx() {
      return !this.bplhaxlryryisajvvjo.bmwcsftxhkayxvxszyk() || this.bxudfgrtjwwcjrxruyq.bzasaihdbjxonxhsoky("Controlled");
   }

   private static com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw bqvfnbleutdmpguxhqn(class_243 var0) {
      return new com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private void bxeoqrzhizjkdhdcazt() {
      this.bvfwzjyhvawaunnvmps.bupjcdexpmkvgzzrtxp();
      this.berrngmdgxksiozpbkt = null;
      this.bkpvqheuybvsszrbpxp = false;
      this.biiphvaqhycmspgbeli = Double.NaN;
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.bxeoqrzhizjkdhdcazt();
      this.bdbspcpoqbxuejzuqli = this.bymervjplwcdklytlot = this.bjifirxiremwfrlcwjw = null;
      this.bgzxtxglarkaevurudn = this.burxgnnbjxvqlsgnfix = null;
      this.bvnkpzjkwvzkzsbearp = class_1799.field_8037;
      this.bxqaknrvcswipgrhkof = -1;
      this.bhanlzmyqzxtiwmslan = Integer.MIN_VALUE;
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.blnkycjhotsdbmeggss()
         && this.bplhaxlryryisajvvjo.bmwcsftxhkayxvxszyk()
         && this.bvfwzjyhvawaunnvmps.active()
         && (!this.bxlmatrogqhhngijwkl.field_1724.method_6128() || this.bzfmvazvfevuowrkioo.bmwcsftxhkayxvxszyk());
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bvfwzjyhvawaunnvmps.yaw();
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.bvfwzjyhvawaunnvmps.pitch();
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return -1;
   }

   @Override
   public boolean boywyniczxrvimydlrx() {
      return this.bzfmvazvfevuowrkioo.bmwcsftxhkayxvxszyk();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bnfiksxhvqhbkefhdec;
   }

   private record bkctflqpmnptkckehdv(class_1309 entity, class_238 box, double score, double health) {
   }
}
