package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.util.bajokeoqjahhbsxurqe;
import com.bulletclient.client.util.bcpyxyuobgyvcxqhceh;
import com.bulletclient.client.util.bwssdshpmgxymetfwqn;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.joml.Matrix3x2fStack;

public class bssjifcbliuubueddkh extends class_437 implements bqvfnbleutdmpguxhqn, bvvjsfohvxmiundfxqx {
   private static final int bvopghnvntgrhodpvdt = 112;
   private static final int bmzyzdctyhmgpqpztqj = 44;
   private static final int bpxamobjzcmuatqgibk = 48;
   private static final int bzelqioavhxclqpybck = 8;
   private static final int blhjsnouxxeniacttpl = 14;
   private static final int bfordouxoxuylgcfhlq = 8;
   private static final int bhuxbeicfoeonzywovo = 24;
   private float bavulbzacwxhuaqwlmj = 1.0F;
   private boolean bkikcdizjwztqldggtu;
   private final bqyxddazzmwxujpdztu bglxybuucsyzyzdobqq = new bqyxddazzmwxujpdztu();
   private int bjftbyftuybscqrwbmc = 1;
   private int bfeqsqqipotwdfilzjo = 1;
   private static final int bfpuwrpsxrkxkmeescv = 170;
   private static final String bnlvmzqkvflbkufuazq = "Search modules...";
   private final List<com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg> bvclaglukotoyewhvqc = new ArrayList();
   private final List<com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg> bzdeafbyxntjgnhajnc = new ArrayList();
   private static final int bxruibtziuvsmgbdztg = 148;
   private static final int bccassasbwlcouyjksj = 32;
   private int byzuxsytzqifqzyvjpz;
   private int bnumnghrsgkcspdsyeq = 1;
   private biwzzcptwarlwsbpttu bnsdiewkhcchboqpwfx = biwzzcptwarlwsbpttu.CLASSIC;
   private final bdyoawrbljahdmcyqqi bvjzcfrdfxqynrvwqpv = new bdyoawrbljahdmcyqqi();
   private static String bvndcteukjafoabmecx = "";
   private boolean[] bnrecxgvlcwsjcqplmf;
   private int bsdwtbevwwniimeeuvk;
   private int bgpbvpfdzwnqhrskgwf;
   private int bfvfsugjzehcgpjekwe;
   private int bqvlwfyjbdcovwrjdzf;
   private bxdqzobyltkxlokvcvp bepbvsnxvxrdkleasvq;
   private int bngjpgoxhpqzilwytrb = 48;
   private int bgjiimxvttebqeggkbp = 80;
   private static final float baewdpizobddpokkvxy = 0.24F;
   private static final float bqiefwecyxhgbmlnwwi = 0.041F;
   private static final int bnzbumxsgiwlgtmkmex = 30;
   private int brrkdzeclkifrbbzzic;
   private int bqdfzskngdizggvmmho;
   private boolean bvofpjbpsgyrpkgchqn;

   public bssjifcbliuubueddkh() {
      super(class_2561.method_43470("Bullet Client"));
   }

   protected void method_25426() {
      this.bnsdiewkhcchboqpwfx = bxlrbwggitbjmynjyzm.bgrsrlhvyxgecxxfslv();

      for (com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg var2 : this.bvclaglukotoyewhvqc) {
         var2.bjuvotlyyzjjymyspgr();
      }

      this.bzdeafbyxntjgnhajnc.clear();
      this.bepbvsnxvxrdkleasvq = null;
      this.bnumnghrsgkcspdsyeq = 1;
      this.bglxybuucsyzyzdobqq.baovcowfjpcojvdwkez();
      if (this.bvclaglukotoyewhvqc.isEmpty()) {
         for (com.bulletclient.client.module.bkctflqpmnptkckehdv var4 : com.bulletclient.client.module.bkctflqpmnptkckehdv.bekhfizzszzowbgsven()) {
            this.bvclaglukotoyewhvqc.add(new com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg(var4));
         }
      }

      this.bgjiimxvttebqeggkbp = 80;

      for (com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg var9 : this.bvclaglukotoyewhvqc) {
         this.bgjiimxvttebqeggkbp = Math.max(this.bgjiimxvttebqeggkbp, var9.brtrqdjaojhkiehriqq(this.bfrwupbxuctzgturlbd()));
      }

      if (this.bnrecxgvlcwsjcqplmf == null) {
         JsonObject var7 = ConfigManager.bltzrybhfvlklhmxcqg();
         if (var7 != null) {
            for (com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg var11 : this.bvclaglukotoyewhvqc) {
               JsonObject var12 = var7.getAsJsonObject(var11.btdhuxcmuxpnhrtwtix().name());
               if (var12 != null && var12.has("collapsed")) {
                  var11.bdratrbhkavtflktchi(var12.get("collapsed").getAsBoolean());
               }
            }
         }
      }
   }

   private float bybqzzbkkyavwzlaqkb() {
      return bppcmjrmxvophcgjrur.benumylyzzmtucdkghr(this.field_22787, this.field_22789, this.field_22790, 600, 360);
   }

   private int batqmzqcbmuzfjtbnmu(double var1) {
      return this.bglxybuucsyzyzdobqq.bgwhwihbukxgcmfkmlw(var1, this.bavulbzacwxhuaqwlmj, this.bjftbyftuybscqrwbmc * 0.5);
   }

   private int bzujzkwqutjsgvveokp(double var1) {
      return this.bglxybuucsyzyzdobqq.brtrqdjaojhkiehriqq(var1, this.bavulbzacwxhuaqwlmj, this.bfeqsqqipotwdfilzjo * 0.5);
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
      this.bavulbzacwxhuaqwlmj = this.bybqzzbkkyavwzlaqkb();
      this.bjftbyftuybscqrwbmc = (int)(var1.method_51421() / this.bavulbzacwxhuaqwlmj);
      this.bfeqsqqipotwdfilzjo = (int)(var1.method_51443() / this.bavulbzacwxhuaqwlmj);
      this.bglxybuucsyzyzdobqq.bkqwgsrictoqtiazwbn(false);
      class_327 var5 = this.bfrwupbxuctzgturlbd();
      int var6 = (int)(var1.method_51421() / this.bavulbzacwxhuaqwlmj);
      int var7 = (int)(this.field_22790 / this.bavulbzacwxhuaqwlmj);
      var2 = this.batqmzqcbmuzfjtbnmu(var2);
      var3 = this.bzujzkwqutjsgvveokp(var3);
      bxlrbwggitbjmynjyzm.bxeccjobrwyuovffpqd = var7;
      this.bmbkjlrwunmgtmzvylp();
      this.bzdeafbyxntjgnhajnc.clear();

      for (com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg var9 : this.bvclaglukotoyewhvqc) {
         if (benumylyzzmtucdkghr(var9.btdhuxcmuxpnhrtwtix())) {
            this.bzdeafbyxntjgnhajnc.add(var9);
         } else {
            var9.bcbqlqxprgilaoyqcgq(-9000, -9000);
         }
      }

      int var76 = this.bzdeafbyxntjgnhajnc.size();
      byte var77 = 8;
      int var10 = bhlnjkjecynkkuuajfo.panelColumns(var6 - 16, var76, var77);
      this.bnumnghrsgkcspdsyeq = Math.max(1, (var76 + var10 - 1) / var10);
      this.byzuxsytzqifqzyvjpz = Math.min(this.byzuxsytzqifqzyvjpz, this.bnumnghrsgkcspdsyeq - 1);
      int var11 = this.byzuxsytzqifqzyvjpz * var10;
      int var12 = Math.min(var76, var11 + var10);
      if (var11 > 0) {
         this.bzdeafbyxntjgnhajnc.subList(0, var11).clear();
      }

      this.bzdeafbyxntjgnhajnc.subList(var12 - var11, this.bzdeafbyxntjgnhajnc.size()).clear();
      int var13 = (var6 - 16 - (var10 - 1) * var77) / var10;
      bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu = Math.max(Math.min(80, var13), Math.min(var13, this.bgjiimxvttebqeggkbp));
      this.bngkmnybykltjerwmep(var6);
      int var14 = this.bngjpgoxhpqzilwytrb + 8;
      int var15 = this.bvjzcfrdfxqynrvwqpv.bkctflqpmnptkckehdv(var5, var6, var14);
      if (var15 > 0) {
         var14 += var15 + 8;
      }

      int var16 = this.bnumnghrsgkcspdsyeq > 1 ? bidiszzbbfpxgtknvea(var7) : bylqppvrivjcegolaag.bvzncaqippgtpxglfhg(var7);
      this.brrkdzeclkifrbbzzic = var14;
      this.bqdfzskngdizggvmmho = Math.max(var14 + 1, Math.min(bzasaihdbjxonxhsoky.y(var7), var16) - 8);
      bxlrbwggitbjmynjyzm.bvuthlhqzmkbognqlgg = Math.max(
         this.bnsdiewkhcchboqpwfx.panelHeader + this.bnsdiewkhcchboqpwfx.panelRow, this.bqdfzskngdizggvmmho - var14
      );
      int var17 = Math.max(1, this.bzdeafbyxntjgnhajnc.size());
      int var18 = var17 * bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu + (var17 - 1) * var77;
      int var19 = Math.max(8, (var6 - var18) / 2);

      for (int var20 = 0; var20 < this.bzdeafbyxntjgnhajnc.size(); var20++) {
         ((com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg)this.bzdeafbyxntjgnhajnc.get(var20))
            .bcbqlqxprgilaoyqcgq(var19 + var20 * (bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu + var77), var14);
      }

      this.bvofpjbpsgyrpkgchqn = !this.bzdeafbyxntjgnhajnc.isEmpty() && this.budzcmqzxpmvwvnqgqv(this.bzdeafbyxntjgnhajnc.size() - 1) > 0;
      float var78 = this.bglxybuucsyzyzdobqq.bobwzwehhhdsnmvhjhg(0.0F, 0.24F);
      Matrix3x2fStack var21 = var1.method_51448();
      var21.pushMatrix();
      var21.scale(this.bavulbzacwxhuaqwlmj, this.bavulbzacwxhuaqwlmj);
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, 0, 0, var6, var7, bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv(var78, this.bkikcdizjwztqldggtu));
      this.bglxybuucsyzyzdobqq.bkctflqpmnptkckehdv(var21, this.bjftbyftuybscqrwbmc * 0.5F, this.bfeqsqqipotwdfilzjo * 0.5F);

      try {
         if (this.bvofpjbpsgyrpkgchqn) {
            bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, 0, this.brrkdzeclkifrbbzzic, var6, this.bqdfzskngdizggvmmho - this.brrkdzeclkifrbbzzic);
         }

         try {
            for (int var22 = 0; var22 < this.bzdeafbyxntjgnhajnc.size(); var22++) {
               float var23 = this.bvndcteukjafoabmecx(var22);
               com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg var24 = (com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg)this.bzdeafbyxntjgnhajnc
                  .get(var22);
               int var25 = var24.bunynvlmtnfbynacpcf();
               if (!(var23 <= 0.0F) && bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu > 0 && var25 > 0) {
                  var21.pushMatrix();

                  try {
                     var21.translate(0.0F, this.budzcmqzxpmvwvnqgqv(var22));
                     bpzotoruksazpirqayu.bkctflqpmnptkckehdv(
                        var1,
                        var6,
                        var7,
                        new bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv(
                           var24.bpsjhrnpskioxoihela(), var24.bydprjhlgupahcdbgqu(), bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu, var25
                        ),
                        var78 * var23
                     );
                  } finally {
                     var21.popMatrix();
                  }
               }
            }
         } finally {
            if (this.bvofpjbpsgyrpkgchqn) {
               bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
            }
         }

         if (var15 > 0) {
            bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv var79 = this.bvjzcfrdfxqynrvwqpv.bfugmedycevortpxcvp();
            if (var79 != null) {
               bpzotoruksazpirqayu.bkctflqpmnptkckehdv(var1, var6, var7, var79, var78);
            }
         }

         bpzotoruksazpirqayu.bfxqezogxjgsojjjzvw(var1, var6, var7, var78);
         this.bkctflqpmnptkckehdv(var1, var5, var6, var2, var3);
         this.bvjzcfrdfxqynrvwqpv.bfxqezogxjgsojjjzvw(var1, var5, var2, var3);
         if (this.bvofpjbpsgyrpkgchqn) {
            bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, 0, this.brrkdzeclkifrbbzzic, var6, this.bqdfzskngdizggvmmho - this.brrkdzeclkifrbbzzic);
         }

         try {
            for (int var80 = 0; var80 < this.bzdeafbyxntjgnhajnc.size(); var80++) {
               if (!(this.bvndcteukjafoabmecx(var80) <= 0.0F)) {
                  int var82 = this.budzcmqzxpmvwvnqgqv(var80);
                  int var83 = var82 == 0 && this.buugagngkenshvqmngx(var3) ? var3 : -10000;
                  var21.pushMatrix();

                  try {
                     var21.translate(0.0F, var82);
                     ((com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg)this.bzdeafbyxntjgnhajnc.get(var80))
                        .bqvfnbleutdmpguxhqn(var1, var5, var2, var83);
                  } finally {
                     var21.popMatrix();
                  }
               }
            }

            for (int var81 = 0; var81 < this.bzdeafbyxntjgnhajnc.size(); var81++) {
               if (!(this.bvndcteukjafoabmecx(var81) <= 0.0F)) {
                  var21.pushMatrix();

                  try {
                     var21.translate(0.0F, this.budzcmqzxpmvwvnqgqv(var81));
                     ((com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg)this.bzdeafbyxntjgnhajnc.get(var81)).bzkstwxwvmfnbzwwxya(var1);
                  } finally {
                     var21.popMatrix();
                  }
               }
            }
         } finally {
            if (this.bvofpjbpsgyrpkgchqn) {
               bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
            }
         }

         if (this.bzdeafbyxntjgnhajnc.isEmpty()) {
            bvkwmhzeisgjkjysjrl.bsxubcxqdnuuobulofm(
               var1, var5, "No module matches \"" + bvndcteukjafoabmecx + "\"", 0, var6, var7 / 2, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
            );
         }

         bzasaihdbjxonxhsoky.bsxubcxqdnuuobulofm(var1, var5, var7, var2, var3);
         this.bvvjsfohvxmiundfxqx(var1, var5, var6, var7, var2, var3);
         if (this.bmrnedzqxyqkpollxku()) {
            bxanmmhnpahbrczmxmt.benumylyzzmtucdkghr("Press a key or Delete to clear", var2, var3);
         }

         bylqppvrivjcegolaag.bsxubcxqdnuuobulofm(var1, var5, var6, var7, var2, var3);
         bmwotcneisoiblmrzis.bpzotoruksazpirqayu(this.bkctflqpmnptkckehdv(var2, var3, var6, var7, var5));
         bxanmmhnpahbrczmxmt.bsxubcxqdnuuobulofm(var1, var5, var6, var7);
      } finally {
         var21.popMatrix();
      }
   }

   private float bvndcteukjafoabmecx(int var1) {
      return this.bglxybuucsyzyzdobqq.bobwzwehhhdsnmvhjhg(Math.min(var1, 6) * 0.041F, 0.24F);
   }

   private int budzcmqzxpmvwvnqgqv(int var1) {
      return Math.round((1.0F - this.bvndcteukjafoabmecx(var1)) * 30.0F);
   }

   private boolean buugagngkenshvqmngx(int var1) {
      return !this.bvofpjbpsgyrpkgchqn || var1 >= this.brrkdzeclkifrbbzzic && var1 < this.bqdfzskngdizggvmmho;
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      if (this.bepbvsnxvxrdkleasvq == null) {
         return false;
      } else {
         int var3 = this.batqmzqcbmuzfjtbnmu(var1.comp_4798());
         int var4 = this.bzujzkwqutjsgvveokp(var1.comp_4799());
         int var5 = var1.method_74245();
         if (var5 == 0 && this.bnumnghrsgkcspdsyeq > 1) {
            int var6 = bsxubcxqdnuuobulofm(var3, var4, (int)(this.field_22789 / this.bavulbzacwxhuaqwlmj), bxlrbwggitbjmynjyzm.bxeccjobrwyuovffpqd);
            if (var6 != 0) {
               int var11 = Math.clamp(this.byzuxsytzqifqzyvjpz + var6, 0, this.bnumnghrsgkcspdsyeq - 1);
               if (var11 != this.byzuxsytzqifqzyvjpz) {
                  for (com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg var13 : this.bzdeafbyxntjgnhajnc) {
                     var13.bjuvotlyyzjjymyspgr();
                  }

                  this.byzuxsytzqifqzyvjpz = var11;
                  this.bzdeafbyxntjgnhajnc.clear();
                  com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
                  com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
                  bmwotcneisoiblmrzis.tick();
               }

               return true;
            }
         }

         int var10 = this.bepbvsnxvxrdkleasvq == null ? 0 : this.bepbvsnxvxrdkleasvq.actionAt(var3, var4);
         if (var5 == 0 && bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv(this, var10)) {
            return true;
         } else {
            bajokeoqjahhbsxurqe.boewcknyjsrrvspbaed();
            if (var5 == 0
               && bylqppvrivjcegolaag.bqvfnbleutdmpguxhqn(
                  var3, var4, (int)(this.field_22789 / this.bavulbzacwxhuaqwlmj), bxlrbwggitbjmynjyzm.bxeccjobrwyuovffpqd
               )) {
               com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
               com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
               ConfigManager.save();
               bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
               this.field_22787.method_1507(new bsnsgoscledcgljnroo(this));
               return true;
            } else if (var5 == 0 && bzasaihdbjxonxhsoky.bkctflqpmnptkckehdv(var3, var4, bxlrbwggitbjmynjyzm.bxeccjobrwyuovffpqd, this.bfrwupbxuctzgturlbd())) {
               if (bmxhdmsyyewusypwexs.allowed()) {
                  bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
                  this.field_22787.method_1507(new bvdpwmeksstpuskuqac(this));
               }

               return true;
            } else if (var5 == 0 && bzasaihdbjxonxhsoky.benumylyzzmtucdkghr(var3, var4, bxlrbwggitbjmynjyzm.bxeccjobrwyuovffpqd, this.bfrwupbxuctzgturlbd())) {
               bzasaihdbjxonxhsoky.bedesezgmlntnrpnxzb();
               return true;
            } else if (var5 == 0 && var10 == 3) {
               com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
               com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
               ConfigManager.save();
               bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
               this.field_22787.method_1507(bsnsgoscledcgljnroo.bvgzgwrclrwtmyyzdmz(this));
               return true;
            } else if (this.bfvfsugjzehcgpjekwe >= 40
               && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.bsdwtbevwwniimeeuvk, this.bgpbvpfdzwnqhrskgwf, this.bfvfsugjzehcgpjekwe, 14)) {
               this.bfsrghqadruropqofdr("");
               return true;
            } else if (this.bvjzcfrdfxqynrvwqpv.bdmvtagzavpyabgrtov(var3, var4, var5)) {
               return true;
            } else {
               for (int var7 = 0; var7 < this.bzdeafbyxntjgnhajnc.size(); var7++) {
                  if (this.buugagngkenshvqmngx(var4) && !(this.bvndcteukjafoabmecx(var7) <= 0.0F)) {
                     com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg var8 = (com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg)this.bzdeafbyxntjgnhajnc
                        .get(var7);
                     int var9 = this.bcudvbdttacvnqiwvuu(var4, var7);
                     if (var8.bxjhsnyjtpyjapqaewa(var3, var9)) {
                        if (var5 == 0 || var5 == 1) {
                           var8.btknkkglospukutjhdk();
                           bmwotcneisoiblmrzis.tick();
                        }

                        return true;
                     }

                     if (var8.bdmvtagzavpyabgrtov(var3, var9, var5)) {
                        return true;
                     }
                  }
               }

               com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
               com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
               return super.method_25402(var1, var2);
            }
         }
      }
   }

   public boolean method_25406(class_11909 var1) {
      boolean var2 = false;

      for (com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg var4 : this.bvclaglukotoyewhvqc) {
         var2 |= var4.bugptsrfgstbxbcnduf();
         var4.bjuvotlyyzjjymyspgr();
      }

      return var2 || super.method_25406(var1);
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      int var6 = this.batqmzqcbmuzfjtbnmu(var1.comp_4798());
      int var7 = this.bzujzkwqutjsgvveokp(var1.comp_4799());

      for (int var8 = 0; var8 < this.bzdeafbyxntjgnhajnc.size(); var8++) {
         if (!(this.bvndcteukjafoabmecx(var8) <= 0.0F)) {
            com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg var9 = (com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg)this.bzdeafbyxntjgnhajnc
               .get(var8);
            if (var9.bugptsrfgstbxbcnduf()) {
               var9.bjqyaidicnmfcmgbrib(this.bcudvbdttacvnqiwvuu(var7, var8));
               return true;
            }
         }
      }

      for (int var10 = 0; var10 < this.bzdeafbyxntjgnhajnc.size(); var10++) {
         if (!(this.bvndcteukjafoabmecx(var10) <= 0.0F)) {
            ((com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg)this.bzdeafbyxntjgnhajnc.get(var10))
               .bgwhohbsujpuiemlvcw(var6, this.bcudvbdttacvnqiwvuu(var7, var10));
         }
      }

      return super.method_25403(var1, var2, var4);
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      if (bppcmjrmxvophcgjrur.bmmkgxmjvlxlvmqsszn(var7)) {
         return true;
      } else {
         int var9 = this.batqmzqcbmuzfjtbnmu(var1);
         int var10 = this.bzujzkwqutjsgvveokp(var3);

         for (int var11 = 0; var11 < this.bzdeafbyxntjgnhajnc.size(); var11++) {
            if (this.buugagngkenshvqmngx(var10)
               && !(this.bvndcteukjafoabmecx(var11) <= 0.0F)
               && ((com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg)this.bzdeafbyxntjgnhajnc.get(var11))
                  .bkctflqpmnptkckehdv(var9, this.bcudvbdttacvnqiwvuu(var10, var11), var7)) {
               return true;
            }
         }

         return super.method_25401(var1, var3, var5, var7);
      }
   }

   public boolean method_25404(class_11908 var1) {
      int var2 = var1.comp_4795();
      if (bajokeoqjahhbsxurqe.bfbtcioyyxfaftizqqf(var2)) {
         return true;
      } else {
         com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var3 = com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bxvijvaqvhefruntrzu();
         if (var3 != null && var3.bcyeaqzclempixplgps(var2)) {
            return true;
         } else if (var2 == 256) {
            if (!bvndcteukjafoabmecx.isEmpty()) {
               this.bfsrghqadruropqofdr("");
               return true;
            } else {
               this.method_25419();
               return true;
            }
         } else if (var2 == 259 && !bvndcteukjafoabmecx.isEmpty() && !this.bmrnedzqxyqkpollxku()) {
            this.bfsrghqadruropqofdr(bvndcteukjafoabmecx.substring(0, bvndcteukjafoabmecx.offsetByCodePoints(bvndcteukjafoabmecx.length(), -1)));
            return true;
         } else {
            return super.method_25404(var1);
         }
      }
   }

   public boolean method_25400(class_11905 var1) {
      com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var2 = com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bxvijvaqvhefruntrzu();
      if (var2 != null && var2.bemadpbezbjpanvlflj(var1.method_74226())) {
         return true;
      } else {
         String var3 = var1.method_74226();
         if (!this.bmrnedzqxyqkpollxku() && !var3.isEmpty() && var3.charAt(0) >= ' ' && bvndcteukjafoabmecx.length() < 24) {
            this.bfsrghqadruropqofdr(bvndcteukjafoabmecx + var3.toLowerCase(Locale.ROOT));
            return true;
         } else {
            return super.method_25400(var1);
         }
      }
   }

   @Override
   public boolean bmrnedzqxyqkpollxku() {
      return com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu != null || bajokeoqjahhbsxurqe.bqelqxkcvprkwmttokd();
   }

   @Override
   public void bsmeqzoihnuefmyjogr(int var1) {
      if (!bajokeoqjahhbsxurqe.bfbtcioyyxfaftizqqf(var1)) {
         com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 = com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu;
         if (var2 != null) {
            if (var1 != 256) {
               if (var1 != 259 && var1 != 261) {
                  if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.bqxsflxqfxassmhtdkz(var1)) {
                     return;
                  }

                  var2.bxlrbwggitbjmynjyzm(var1);
               } else {
                  var2.bxlrbwggitbjmynjyzm(-1);
               }
            }

            com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
         }
      }
   }

   public void method_25419() {
      this.bgwhwihbukxgcmfkmlw(null);
   }

   public void method_25432() {
      for (com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg var2 : this.bvclaglukotoyewhvqc) {
         var2.bjuvotlyyzjjymyspgr();
      }

      super.method_25432();
   }

   @Override
   public void bgwhwihbukxgcmfkmlw(class_437 var1) {
      bajokeoqjahhbsxurqe.boewcknyjsrrvspbaed();
      bmwotcneisoiblmrzis.bnfsjssiznyobzrreom();
      com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
      com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
      if (var1 == null) {
         this.bdearpaqwfmajxbhrwq();
      }

      this.bftmodnjldtmqxxznca();
      bygcbzhhqfasvdhrspw.close();
      this.field_22787.method_1507(var1);
   }

   private void bftmodnjldtmqxxznca() {
      JsonObject var1 = new JsonObject();

      for (int var2 = 0; var2 < this.bvclaglukotoyewhvqc.size(); var2++) {
         com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg var3 = (com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg)this.bvclaglukotoyewhvqc
            .get(var2);
         JsonObject var4 = new JsonObject();
         var4.addProperty("collapsed", this.bnrecxgvlcwsjcqplmf == null ? var3.bwbhiooggjmylvjnqjc() : this.bnrecxgvlcwsjcqplmf[var2]);
         var1.add(var3.btdhuxcmuxpnhrtwtix().name(), var4);
      }

      ConfigManager.bgwhwihbukxgcmfkmlw(var1);
      ConfigManager.save();
   }

   public boolean method_25421() {
      return false;
   }

   private class_327 bfrwupbxuctzgturlbd() {
      return bcpyxyuobgyvcxqhceh.bfxqezogxjgsojjjzvw(9.0F, this.field_22793);
   }

   private void bngkmnybykltjerwmep(int var1) {
      int var2 = Math.min(378, Math.max(1, var1 - 16));
      this.bepbvsnxvxrdkleasvq = bxdqzobyltkxlokvcvp.at(var1 - 8 - var2, 12, var2, 24);
      boolean var3 = var1 >= 820;
      this.bgpbvpfdzwnqhrskgwf = var3 ? 17 : this.bepbvsnxvxrdkleasvq.bottom() + 8;
      if (bajokeoqjahhbsxurqe.bqelqxkcvprkwmttokd()) {
         this.bgpbvpfdzwnqhrskgwf = Math.max(this.bgpbvpfdzwnqhrskgwf, this.bepbvsnxvxrdkleasvq.bottom() + 24);
      }

      this.bngjpgoxhpqzilwytrb = Math.max(48, this.bgpbvpfdzwnqhrskgwf + 14 + 10);
      int var4 = var3 ? this.bepbvsnxvxrdkleasvq.left() - 10 : var1 - 8;
      int var5 = Math.max(0, var4 - 8 - 8 - 40);
      this.bqvlwfyjbdcovwrjdzf = brtrqdjaojhkiehriqq.bxxahpbipmllcftmlok(Math.min(112, var5), 44);
      if (this.bqvlwfyjbdcovwrjdzf < 40) {
         this.bqvlwfyjbdcovwrjdzf = 0;
      }

      this.bsdwtbevwwniimeeuvk = 8 + (this.bqvlwfyjbdcovwrjdzf > 0 ? this.bqvlwfyjbdcovwrjdzf + 8 : 0);
      this.bfvfsugjzehcgpjekwe = Math.max(0, Math.min(170, var4 - this.bsdwtbevwwniimeeuvk));
   }

   public static boolean bvyqvzzkmkcvmcmkapj(String var0) {
      return bvndcteukjafoabmecx.isEmpty() || var0.toLowerCase(Locale.ROOT).contains(bvndcteukjafoabmecx);
   }

   private static boolean benumylyzzmtucdkghr(com.bulletclient.client.module.bkctflqpmnptkckehdv var0) {
      if (bvndcteukjafoabmecx.isEmpty()) {
         return true;
      } else {
         for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
            .bkctflqpmnptkckehdv(var0)) {
            if (bvyqvzzkmkcvmcmkapj(var2.bbmhjtpwzmcvrguvfwy())
               || bvyqvzzkmkcvmcmkapj(com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(var2.bbmhjtpwzmcvrguvfwy()))) {
               return true;
            }
         }

         return false;
      }
   }

   void bdearpaqwfmajxbhrwq() {
      this.bfsrghqadruropqofdr("");
      this.bmbkjlrwunmgtmzvylp();
   }

   private void bfsrghqadruropqofdr(String var1) {
      if (!bvndcteukjafoabmecx.equals(var1)) {
         bvndcteukjafoabmecx = var1;
         this.byzuxsytzqifqzyvjpz = 0;

         for (com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg var3 : this.bvclaglukotoyewhvqc) {
            var3.byzxukxffcelginougi();
         }
      }
   }

   private void bmbkjlrwunmgtmzvylp() {
      boolean var1 = !bvndcteukjafoabmecx.isEmpty();
      if (var1 && this.bnrecxgvlcwsjcqplmf == null) {
         this.bnrecxgvlcwsjcqplmf = new boolean[this.bvclaglukotoyewhvqc.size()];

         for (int var3 = 0; var3 < this.bvclaglukotoyewhvqc.size(); var3++) {
            this.bnrecxgvlcwsjcqplmf[var3] = ((com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg)this.bvclaglukotoyewhvqc.get(var3))
               .bwbhiooggjmylvjnqjc();
            ((com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg)this.bvclaglukotoyewhvqc.get(var3)).bdratrbhkavtflktchi(false);
         }
      } else if (!var1 && this.bnrecxgvlcwsjcqplmf != null) {
         for (int var2 = 0; var2 < this.bvclaglukotoyewhvqc.size() && var2 < this.bnrecxgvlcwsjcqplmf.length; var2++) {
            ((com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg)this.bvclaglukotoyewhvqc.get(var2)).bdratrbhkavtflktchi(this.bnrecxgvlcwsjcqplmf[var2]);
         }

         this.bnrecxgvlcwsjcqplmf = null;
      }
   }

   private int bcudvbdttacvnqiwvuu(int var1, int var2) {
      return var1 - this.budzcmqzxpmvwvnqgqv(var2);
   }

   private void bvvjsfohvxmiundfxqx(class_332 var1, class_327 var2, int var3, int var4, int var5, int var6) {
      if (this.bnumnghrsgkcspdsyeq > 1) {
         int var7 = bblkobqyldmotsdsxjm(var3);
         int var8 = bidiszzbbfpxgtknvea(var4);
         int var9 = bsxubcxqdnuuobulofm(var5, var6, var3, var4);
         bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(var1, var7, var8, 148, 24, 10, -266594017, 650492358);
         bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(
            var1,
            var2,
            "Categories " + (this.byzuxsytzqifqzyvjpz + 1) + " / " + this.bnumnghrsgkcspdsyeq,
            var7,
            148,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var8, 24),
            -5397073
         );
         bkctflqpmnptkckehdv(var1, var7 + 16, var8 + 12, -1, this.byzuxsytzqifqzyvjpz > 0, var9 < 0);
         bkctflqpmnptkckehdv(var1, var7 + 148 - 16, var8 + 12, 1, this.byzuxsytzqifqzyvjpz + 1 < this.bnumnghrsgkcspdsyeq, var9 > 0);
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, boolean var4, boolean var5) {
      int var6 = !var4 ? -9936532 : (var5 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : -856335);
      bdibcdiylgblhqvgqrd.bfxqezogxjgsojjjzvw(var0, var1 - var3 * 2, var2 - 4, var1 + var3 * 2, var2, var6);
      bdibcdiylgblhqvgqrd.bfxqezogxjgsojjjzvw(var0, var1 + var3 * 2, var2, var1 - var3 * 2, var2 + 4, var6);
   }

   private static int bsxubcxqdnuuobulofm(int var0, int var1, int var2, int var3) {
      int var4 = bblkobqyldmotsdsxjm(var2);
      int var5 = bidiszzbbfpxgtknvea(var3);
      if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var1, var4, var5, 32, 24)) {
         return -1;
      } else {
         return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var1, var4 + 148 - 32, var5, 32, 24) ? 1 : 0;
      }
   }

   private static int bblkobqyldmotsdsxjm(int var0) {
      return (var0 - 148) / 2;
   }

   private static int bidiszzbbfpxgtknvea(int var0) {
      return bylqppvrivjcegolaag.bvzncaqippgtpxglfhg(var0) - 27;
   }

   private void benumylyzzmtucdkghr(class_332 var1, class_327 var2, int var3, int var4) {
      if (this.bfvfsugjzehcgpjekwe >= 40) {
         boolean var5 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.bsdwtbevwwniimeeuvk, this.bgpbvpfdzwnqhrskgwf, this.bfvfsugjzehcgpjekwe, 14);
         boolean var6 = !bvndcteukjafoabmecx.isEmpty();
         int var7 = bxlrbwggitbjmynjyzm.accent();
         int var8 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc() | 0xFF000000, var7, var5 ? 0.24F : 0.1F);
         bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(
            var1,
            this.bsdwtbevwwniimeeuvk,
            this.bgpbvpfdzwnqhrskgwf,
            this.bfvfsugjzehcgpjekwe,
            14,
            7,
            bvkwmhzeisgjkjysjrl.botxgrqcogytllcvcrl(),
            var6 ? bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var7, 0.6F) : var8
         );
         int var9 = this.bsdwtbevwwniimeeuvk + 8;
         int var10 = this.bfvfsugjzehcgpjekwe - 16;
         int var11 = bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.bgpbvpfdzwnqhrskgwf, 14);
         String var12 = var6
            ? var2.method_27524(bvndcteukjafoabmecx, var10 - 2, true)
            : bylqppvrivjcegolaag.bvvjsfohvxmiundfxqx(var2, "Search modules...", var10);
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var9 - 2, this.bgpbvpfdzwnqhrskgwf + 1, var10 + 2, 12);

         try {
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
               var1, var2, var12, var9, var11, var6 ? bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao() : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
            );
            if ((int)(bxlrbwggitbjmynjyzm.bhivfippnewpzelkqkh() * 2.0F) % 2 == 0) {
               int var13 = var6 ? var9 + var2.method_1727(var12) + 1 : var9 - 2;
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
                  var1,
                  var13,
                  this.bgpbvpfdzwnqhrskgwf + 3,
                  1,
                  8,
                  bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk(), var6 ? 1.0F : 0.4F)
               );
            }
         } finally {
            bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, int var3, int var4, int var5) {
      bdluwaykotlusfilabl.bvvjsfohvxmiundfxqx(
         var1, 0, 0, var3, this.bngjpgoxhpqzilwytrb, bxlrbwggitbjmynjyzm.bkhrkyikawxooijgzcp, bxlrbwggitbjmynjyzm.bgrgvbkxahpkkcwztxf
      );
      com.bulletclient.client.ui.component.bqvdvpmbaqjnapcphxm.bkctflqpmnptkckehdv(
         var1,
         0,
         this.bngjpgoxhpqzilwytrb - 1,
         var3,
         bxlrbwggitbjmynjyzm.bhivfippnewpzelkqkh() * 0.11F % 1.0F,
         352321535,
         bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
      );
      if (this.bqvlwfyjbdcovwrjdzf > 0) {
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, 8, 0, this.bqvlwfyjbdcovwrjdzf, this.bngjpgoxhpqzilwytrb - 1);
         brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(var1, 8, this.bgpbvpfdzwnqhrskgwf + -15, this.bqvlwfyjbdcovwrjdzf, 44, 1.0F);
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      }

      this.benumylyzzmtucdkghr(var1, var2, var4, var5);
      bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv(var1, var2, this.bepbvsnxvxrdkleasvq, var4, var5);
      bxncoqjatpdqxpxgouc.benumylyzzmtucdkghr(var1, var2, 8, this.bgpbvpfdzwnqhrskgwf - 14, var3 - 16);
   }

   private Object bkctflqpmnptkckehdv(int var1, int var2, int var3, int var4, class_327 var5) {
      if (bylqppvrivjcegolaag.bqvfnbleutdmpguxhqn(var1, var2, var3, var4)) {
         return "panels:account";
      } else if (bzasaihdbjxonxhsoky.bkctflqpmnptkckehdv(var1, var2, var4, var5)) {
         return "panels:hud";
      } else if (bzasaihdbjxonxhsoky.benumylyzzmtucdkghr(var1, var2, var4, var5)) {
         return "panels:style";
      } else {
         int var6 = this.bepbvsnxvxrdkleasvq == null ? 0 : this.bepbvsnxvxrdkleasvq.actionAt(var1, var2);
         if (var6 != 0) {
            return "panels:header:" + var6;
         } else if (this.bfvfsugjzehcgpjekwe >= 40
            && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.bsdwtbevwwniimeeuvk, this.bgpbvpfdzwnqhrskgwf, this.bfvfsugjzehcgpjekwe, 14)) {
            return "panels:search";
         } else {
            com.bulletclient.client.module.bvvjsfohvxmiundfxqx var7 = this.bvjzcfrdfxqynrvwqpv.bvophianfmxfommakaa(var1, var2);
            if (var7 != null) {
               return var7;
            } else if (!this.buugagngkenshvqmngx(var2)) {
               return null;
            } else {
               for (int var8 = 0; var8 < this.bzdeafbyxntjgnhajnc.size(); var8++) {
                  if (this.budzcmqzxpmvwvnqgqv(var8) == 0) {
                     com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz var9 = ((com.bulletclient.client.ui.component.bobwzwehhhdsnmvhjhg)this.bzdeafbyxntjgnhajnc
                           .get(var8))
                        .bwhkeubfxxvlrrnioru(var1, var2);
                     if (var9 != null) {
                        return var9;
                     }
                  }
               }

               return null;
            }
         }
      }
   }
}
