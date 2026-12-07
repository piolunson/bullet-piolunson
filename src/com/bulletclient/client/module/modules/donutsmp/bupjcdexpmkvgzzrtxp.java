package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.ui.bzujzkwqutjsgvveokp;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import com.bulletclient.client.util.bbwrtuxlrckdvsnvxoq;
import com.bulletclient.client.util.bndngovepvzafusnezu;
import java.util.List;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3965;
import net.minecraft.class_5218;
import net.minecraft.class_642;
import net.minecraft.class_9779;
import net.minecraft.class_239.class_240;

public final class bupjcdexpmkvgzzrtxp extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final int bxfprxeoejkctwwwnix = 276;
   private static final int bhhpecovgpinkzdshsj = 212;
   private static final int bzfhbemsisksilqhbne = 8;
   private static final int bjxsfkioigtdumolbrc = 8;
   private static final int btknuixyblzgeuenyoy = 14;
   private static final int bujmbgvdbtwfxcydcjv = 126;
   private static final int bitqybcasarfatuqmzf = 142;
   private static final float bhsvjmmntsfqpcrkgdc = 6.5F;
   private static final float bfvfgeptqcevlmxoguc = 6.5F;
   private static final double bgenhcelpiyeezgmdna = 1000.0;
   private static bupjcdexpmkvgzzrtxp bosczckpvghyohqjzaf;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw buvrmrmitsmxqayjyou = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Real Coordinates", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgrmagtwgmmzmobdzjj = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Show Native Position", true), () -> !this.buvrmrmitsmxqayjyou.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bddajggpkelfkmigzkj = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Private Pins", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btgdqmnkdbovpyhyevy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Pin Numbers", true), this.bddajggpkelfkmigzkj::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq buyjlhdjpaidyryrnsc = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", 1.0, 0.5, 3.0, false, 0.01)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blqnnxkcfsbordbvomz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset X", 0.0, -3000.0, 3000.0, false), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq baaqxnsfxslaqcxtmhp = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset Y", 0.0, -3000.0, 3000.0, false), () -> false
   );
   private final bzujzkwqutjsgvveokp bkvqonfbkwbnlmlggmi = new bzujzkwqutjsgvveokp(this.blqnnxkcfsbordbvomz, this.baaqxnsfxslaqcxtmhp, this.buyjlhdjpaidyryrnsc)
      .bduerghvnfxovuowvek(0.0F, 0.0F);
   private bndngovepvzafusnezu brxefblxqcxwobqkwmp;
   private Object bjmnooljdrcygdgymif;
   private bndngovepvzafusnezu.benumylyzzmtucdkghr bszilxcwrklnzbaejio;
   private float bxxsmxuswaqvxystpxm = Float.NaN;
   private int bilxyuvvjfsebygzpod = Integer.MIN_VALUE;
   private int bsomsxjzrsinlgmmfkz;
   private int[] bxfwguxzakcmofylyeo = new int[0];

   public bupjcdexpmkvgzzrtxp() {
      super(
         "RegionMap",
         "Recorded region map. Real Coordinates requires DonutSMP Randomized Coordinates OFF",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bosczckpvghyohqjzaf = this;
   }

   public static bupjcdexpmkvgzzrtxp biprbuewfbvzjpckzao() {
      return bosczckpvghyohqjzaf;
   }

   @Override
   public bzujzkwqutjsgvveokp bhlbjwbsffigvldrbic() {
      return this.bkvqonfbkwbnlmlggmi;
   }

   @Override
   public String bzmveneirjkmrmmpmil() {
      bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm var1 = this.bfmniazisujgavlqpxh();
      return var1.hasLocation() ? (var1.ready() ? "" : "~") + var1.region().id() : "Reference";
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return switch (this.bfmniazisujgavlqpxh().state()) {
         case READY -> "Recorded layout; live server boundaries and hosting are not independently verified";
         case NATIVE_ESTIMATE -> "Position from game XYZ; region is estimated until Randomized Coordinates is confirmed OFF";
         case NOT_DONUTSMP -> "Reference only: current position is unavailable outside DonutSMP";
         case UNVERIFIED_COORDINATES -> "Confirm Randomized Coordinates is OFF, then enable Real Coordinates";
         case UNMAPPED_DIMENSION -> "Reference only: this dimension has no verified mapping";
         case INVALID_COORDINATES -> "Current native coordinates are invalid";
         case OUTSIDE_LAYOUT -> "Current position is outside the recorded layout";
      };
   }

   public boolean begyopykbelteqbkgsa() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null
         ? this.benumylyzzmtucdkghr(this.bxlmatrogqhhngijwkl.field_1724.method_24515(), "Position")
         : this.benumylyzzmtucdkghr(false, "Join a world before saving a pin");
   }

   public boolean biyadfqvckxiwgdtxgb() {
      return this.bxlmatrogqhhngijwkl.field_1687 != null
            && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3965 var1
            && var1.method_17783() == class_240.field_1332
            && this.bxlmatrogqhhngijwkl.field_1687.method_22340(var1.method_17777())
         ? this.benumylyzzmtucdkghr(var1.method_17777(), "Target")
         : this.benumylyzzmtucdkghr(false, "Look at a loaded block before saving a target");
   }

   public boolean bzapuqxvybvksvnahhy() {
      bndngovepvzafusnezu.benumylyzzmtucdkghr var1 = this.scope();
      if (var1 == null) {
         return this.benumylyzzmtucdkghr(false, "Join a world before clearing its pins");
      } else {
         bndngovepvzafusnezu var2 = this.brzksqhufeskidjknmx();
         boolean var3 = var2.bfxqezogxjgsojjjzvw(var1);
         return this.benumylyzzmtucdkghr(var3, var3 ? "Cleared private pins in this server and dimension" : var2.bjszblmzmulbxoczrns());
      }
   }

   private boolean benumylyzzmtucdkghr(class_2338 var1, String var2) {
      if (!this.bwxbpvkxkuxpvdyknuh().ready()) {
         return this.benumylyzzmtucdkghr(false, "Global pins need DonutSMP Overworld with verified real XYZ");
      } else if (var1.method_10263() >= -225000 && var1.method_10260() >= -225000 && var1.method_10263() < 225000 && var1.method_10260() < 225000) {
         bndngovepvzafusnezu.benumylyzzmtucdkghr var3 = this.scope();
         if (var3 == null) {
            return this.benumylyzzmtucdkghr(false, "The current world cannot be identified");
         } else {
            bndngovepvzafusnezu var4 = this.brzksqhufeskidjknmx();
            int var5 = var4.benumylyzzmtucdkghr(var3).size() + 1;

            try {
               boolean var6 = var4.bkctflqpmnptkckehdv(
                  var3,
                  new bndngovepvzafusnezu.bkctflqpmnptkckehdv(
                     var1.method_10263(), var1.method_10264(), var1.method_10260(), var2 + " " + var5, Math.max(0L, System.currentTimeMillis())
                  )
               );
               return this.benumylyzzmtucdkghr(var6, var6 ? "Saved " + var2.toLowerCase(Locale.ROOT) + " pin privately" : var4.bjszblmzmulbxoczrns());
            } catch (IllegalArgumentException var7) {
               return this.benumylyzzmtucdkghr(false, "This position is outside the private map limits");
            }
         }
      } else {
         return this.benumylyzzmtucdkghr(false, "This position is outside the recorded region layout");
      }
   }

   private boolean benumylyzzmtucdkghr(boolean var1, String var2) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bxlmatrogqhhngijwkl.field_1705.method_1743().method_1812(class_2561.method_43470("[RegionMap] " + var2));
      }

      return var1;
   }

   private bndngovepvzafusnezu brzksqhufeskidjknmx() {
      if (this.brxefblxqcxwobqkwmp == null) {
         this.brxefblxqcxwobqkwmp = new bndngovepvzafusnezu(FabricLoader.getInstance().getConfigDir().resolve("bullet").resolve("Donutmaps-pins.json"));
      }

      return this.brxefblxqcxwobqkwmp;
   }

   private bndngovepvzafusnezu.benumylyzzmtucdkghr scope() {
      if (this.bxlmatrogqhhngijwkl.field_1724 == null || this.bxlmatrogqhhngijwkl.field_1687 == null) {
         this.bjmnooljdrcygdgymif = null;
         this.bszilxcwrklnzbaejio = null;
         return null;
      } else if (this.bjmnooljdrcygdgymif == this.bxlmatrogqhhngijwkl.field_1687 && this.bszilxcwrklnzbaejio != null) {
         return this.bszilxcwrklnzbaejio;
      } else {
         this.bjmnooljdrcygdgymif = this.bxlmatrogqhhngijwkl.field_1687;
         this.bszilxcwrklnzbaejio = null;
         class_642 var2 = this.bxlmatrogqhhngijwkl.method_1558();
         String var1;
         if (var2 != null && var2.field_3761 != null && !var2.field_3761.isBlank()) {
            var1 = "server:" + var2.field_3761.trim().toLowerCase(Locale.ROOT);
         } else {
            if (this.bxlmatrogqhhngijwkl.method_1576() == null) {
               return null;
            }

            var1 = "local:" + this.bxlmatrogqhhngijwkl.method_1576().method_27050(class_5218.field_24188).toAbsolutePath().normalize();
         }

         this.bszilxcwrklnzbaejio = new bndngovepvzafusnezu.benumylyzzmtucdkghr(
            bndngovepvzafusnezu.bcrjzecsrhrdfmjliwi(var1), this.bxlmatrogqhhngijwkl.field_1687.method_27983().method_29177().toString()
         );
         return this.bszilxcwrklnzbaejio;
      }
   }

   private bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm bwxbpvkxkuxpvdyknuh() {
      class_642 var1 = this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1558();
      return bbwrtuxlrckdvsnvxoq.bkctflqpmnptkckehdv(
         this.bxlmatrogqhhngijwkl.field_1724 == null ? Double.NaN : this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
         this.bxlmatrogqhhngijwkl.field_1724 == null ? Double.NaN : this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
         var1 == null ? null : var1.field_3761,
         this.bxlmatrogqhhngijwkl.field_1687 == null ? null : this.bxlmatrogqhhngijwkl.field_1687.method_27983().method_29177().toString(),
         this.buvrmrmitsmxqayjyou.bmwcsftxhkayxvxszyk()
      );
   }

   private bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm bfmniazisujgavlqpxh() {
      class_642 var1 = this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1558();
      return bbwrtuxlrckdvsnvxoq.bkctflqpmnptkckehdv(
         this.bxlmatrogqhhngijwkl.field_1724 == null ? Double.NaN : this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
         this.bxlmatrogqhhngijwkl.field_1724 == null ? Double.NaN : this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
         var1 == null ? null : var1.field_3761,
         this.bxlmatrogqhhngijwkl.field_1687 == null ? null : this.bxlmatrogqhhngijwkl.field_1687.method_27983().method_29177().toString(),
         this.buvrmrmitsmxqayjyou.bmwcsftxhkayxvxszyk(),
         this.bgrmagtwgmmzmobdzjj.bmwcsftxhkayxvxszyk()
      );
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      if ((
            this.bkvqonfbkwbnlmlggmi.bemlzyvwkqlkwzispbo
               || this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && !this.bxlmatrogqhhngijwkl.field_1690.field_1842
         )
         && this.bxlmatrogqhhngijwkl.field_1772 != null) {
         float var3 = bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(1.0);
         this.bkvqonfbkwbnlmlggmi.bvdpwmeksstpuskuqac(var3);
         int var4 = this.bxlmatrogqhhngijwkl.method_22683().method_4486();
         int var5 = this.bxlmatrogqhhngijwkl.method_22683().method_4502();
         float var6 = bzymntlblsnqldtneim.benumylyzzmtucdkghr(
            bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(this.buyjlhdjpaidyryrnsc.bhjfvyxsgudcgswdbor()), 276, 212, var4, var5
         );
         float var7 = 8.0F * var3 + (float)this.blqnnxkcfsbordbvomz.bhjfvyxsgudcgswdbor() * var3;
         float var8 = 28.0F * var3 + (float)this.baaqxnsfxslaqcxtmhp.bhjfvyxsgudcgswdbor() * var3;
         float var9 = Math.max(0.0F, Math.min(var7, var4 - 276.0F * var6));
         float var10 = Math.max(0.0F, Math.min(var8, var5 - 212.0F * var6));
         this.bkvqonfbkwbnlmlggmi.bhxqotgssmnhsolyerz(var9 - var7, var10 - var8);
         this.bkvqonfbkwbnlmlggmi.bfxqezogxjgsojjjzvw(var9, var10, 276.0F * var6, 212.0F * var6);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(this.bkvqonfbkwbnlmlggmi, var6, 276, 212);
         bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm var11 = this.bfmniazisujgavlqpxh();
         bndngovepvzafusnezu.benumylyzzmtucdkghr var12 = this.bddajggpkelfkmigzkj.bmwcsftxhkayxvxszyk() && var11.ready() ? this.scope() : null;
         List var13 = var12 == null ? List.of() : this.brzksqhufeskidjknmx().benumylyzzmtucdkghr(var12);
         class_327 var14 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(6.5F, var6);
         class_327 var15 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(6.5F, var6);
         float var16 = var6 * this.bxlmatrogqhhngijwkl.method_22683().method_4495();
         var1.method_51448().pushMatrix();

         try {
            var1.method_51448().translate(var9, var10);
            var1.method_51448().scale(var6, var6);
            bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, 0, 0, 276, 212, 5, -315482576);
            bzymntlblsnqldtneim.bfxqezogxjgsojjjzvw(var1, 0, 0, 276, 212, 5, -572087858);
            this.bkctflqpmnptkckehdv(var1, var14, var11);
            this.benumylyzzmtucdkghr(var1, var15, var11);
            if (var11.hasLocation()) {
               this.bkctflqpmnptkckehdv(var1, var14, var11, var13);
               bbwrtuxlrckdvsnvxoq.bvvjsfohvxmiundfxqx var17 = bbwrtuxlrckdvsnvxoq.bkctflqpmnptkckehdv(var11);
               this.bkctflqpmnptkckehdv(
                  var1, 8.0F + (float)var17.x() * 126.0F, 8.0F + (float)var17.z() * 126.0F, this.bxlmatrogqhhngijwkl.field_1724.method_36454(), var16
               );
            }

            if (var11.hasLocalPosition()) {
               this.bkctflqpmnptkckehdv(var1, 205.0F, 71.0F, this.bxlmatrogqhhngijwkl.field_1724.method_36454(), var16);
            }

            this.bfxqezogxjgsojjjzvw(var1, var15, var11);
            this.benumylyzzmtucdkghr(var1, var14);
         } finally {
            var1.method_51448().popMatrix();
         }
      } else {
         this.bkvqonfbkwbnlmlggmi.brtrqdjaojhkiehriqq(0, 0, 0, 0);
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm var3) {
      for (bbwrtuxlrckdvsnvxoq.bgwhwihbukxgcmfkmlw var5 : bbwrtuxlrckdvsnvxoq.bgaxihfwwjzeobzfasm()) {
         int var6 = 8 + var5.column() * 14;
         int var7 = 8 + var5.row() * 14;
         var1.method_25294(var6, var7, var6 + 14, var7 + 14, var5.host().color & 16777215 | -671088640);
         String var8 = Integer.toString(var5.id());
         int var9 = var6 + (14 - var2.method_1727(var8)) / 2;
         int var10 = Math.max(var6 + 1, var9 - 1);
         int var11 = Math.min(var6 + 14 - 1, var9 + var2.method_1727(var8) + 1);
         bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, var10, var7 + 3, Math.max(1, var11 - var10), 8, 2, -1944644575);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var2, var8, 6.5F, var6, 14, var7 + 3, -658948);
      }

      for (int var12 = 0; var12 <= 9; var12++) {
         bkctflqpmnptkckehdv(var1, 8 + var12 * 14, 8.0F, 8 + var12 * 14, 134.0F, 1883716691);
         bkctflqpmnptkckehdv(var1, 8.0F, 8 + var12 * 14, 134.0F, 8 + var12 * 14, 1883716691);
      }

      if (var3.hasLocation()) {
         bzymntlblsnqldtneim.bfxqezogxjgsojjjzvw(var1, 8 + var3.region().column() * 14, 8 + var3.region().row() * 14, 14, 14, 2, -15893);
      }
   }

   private void benumylyzzmtucdkghr(class_332 var1, class_327 var2, bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm var3) {
      var1.method_25294(142, 8, 268, 134, -14212303);
      if (!var3.hasLocation()) {
         for (int var12 = 1; var12 < 6; var12++) {
            float var14 = 21.0F;
            bkctflqpmnptkckehdv(var1, 142.0F + var12 * var14, 8.0F, 142.0F + var12 * var14, 134.0F, 677206129);
            bkctflqpmnptkckehdv(var1, 142.0F, 8.0F + var12 * var14, 268.0F, 8.0F + var12 * var14, 677206129);
         }

         String var13 = var3.hasLocalPosition() ? "Local XYZ view" : "No mapped position";
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var2, var13, 6.5F, 142, 126, var3.hasLocalPosition() ? 16 : 67, -4740688);
         if (var3.hasLocalPosition()) {
            this.bkctflqpmnptkckehdv(var1, var2);
         }
      } else {
         for (bbwrtuxlrckdvsnvxoq.bqvfnbleutdmpguxhqn var5 : bbwrtuxlrckdvsnvxoq.bkctflqpmnptkckehdv(var3, 1000.0)) {
            int var6 = 142 + (int)Math.floor(var5.x() * 126.0);
            int var7 = 8 + (int)Math.floor(var5.z() * 126.0);
            var1.method_25294(
               var6,
               var7,
               142 + Math.min(126, (int)Math.ceil((var5.x() + var5.width()) * 126.0)),
               8 + Math.min(126, (int)Math.ceil((var5.z() + var5.height()) * 126.0)),
               var5.region().host().color & 16777215 | -536870912
            );
         }

         double var11 = var3.x() - 500.0;
         double var15 = var3.z() - 500.0;

         for (double var8 = Math.ceil(var11 / 128.0) * 128.0; var8 < var11 + 1000.0; var8 += 128.0) {
            float var10 = 142.0F + (float)((var8 - var11) / 1000.0 * 126.0);
            bkctflqpmnptkckehdv(var1, var10, 8.0F, var10, 134.0F, 679321017);
         }

         for (double var16 = Math.ceil(var15 / 128.0) * 128.0; var16 < var15 + 1000.0; var16 += 128.0) {
            float var18 = 8.0F + (float)((var16 - var15) / 1000.0 * 126.0);
            bkctflqpmnptkckehdv(var1, 142.0F, var18, 268.0F, var18, 679321017);
         }

         String var17 = "Region " + var3.region().id() + (var3.ready() ? "" : " ?");
         bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, 145, 11, var2.method_1727(var17) + 6, 11, 3, -401140703);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var2, var17, 6.5F, 148, 13, -658948);
         this.bkctflqpmnptkckehdv(var1, var2);
         bbwrtuxlrckdvsnvxoq.bkctflqpmnptkckehdv var9 = var3.border();
         if (var9.next() != null) {
            String var19 = var9.edge().label + " " + var9.next().id() + " | " + brtrqdjaojhkiehriqq(var9.distance()) + "m";
            bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, 145, 83, Math.min(120, var2.method_1727(var19) + 6), 11, 3, -401140703);
            bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var2, var2.method_27523(var19, 114), 6.5F, 148, 85, -658948);
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2) {
      String var3 = "200 m";
      bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, 145, 120, var2.method_1727(var3) + 6, 11, 3, -401140703);
      bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var2, var3, 6.5F, 148, 122, -658948);
      float var4 = 142 + var2.method_1727(var3) + 13;
      float var5 = 126.0F;
      float var6 = 25.2F;
      bkctflqpmnptkckehdv(var1, var4, var5, var4 + var6, var5, -658948);
      bkctflqpmnptkckehdv(var1, var4, var5 - 2.0F, var4, var5 + 2.0F, -658948);
      bkctflqpmnptkckehdv(var1, var4 + var6, var5 - 2.0F, var4 + var6, var5 + 2.0F, -658948);
   }

   private void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm var3) {
      String var4;
      String var5;
      String var6;
      String var7;
      if (var3.hasLocation()) {
         var4 = String.format(Locale.ROOT, "%s: X %.0f, Z %.0f", var3.ready() ? "Position" : "Game XYZ", Math.floor(var3.x()), Math.floor(var3.z()));
         var5 = (var3.ready() ? "Current Region: " : "Estimated Region: ") + var3.region().id() + " (" + var3.region().host().label + ")";
         bbwrtuxlrckdvsnvxoq.bkctflqpmnptkckehdv var8 = var3.border();
         var6 = (var3.ready() ? "Next: " : "Estimated next: ")
            + (var8.next() == null ? "layout edge" : var8.next().id() + " (" + var8.next().host().label + ")")
            + " | "
            + brtrqdjaojhkiehriqq(var8.distance())
            + "m "
            + var8.edge().label;
         var7 = var3.ready() ? "Confirmed coordinates | Recorded layout" : "Unverified XYZ | Randomized Coords must be OFF";
      } else if (var3.hasLocalPosition()) {
         var4 = String.format(Locale.ROOT, "Game XYZ: X %.0f, Z %.0f", Math.floor(var3.x()), Math.floor(var3.z()));
         var5 = "Region: outside recorded map";
         var6 = "Local position view | No global region match";
         var7 = "Check Randomized Coords before using global pins";
      } else {
         var4 = switch (var3.state()) {
            case NOT_DONUTSMP -> "Position: unavailable (not DonutSMP)";
            case UNVERIFIED_COORDINATES -> "Position: unverified native XYZ";
            case UNMAPPED_DIMENSION -> "Position: dimension not mapped";
            default -> "Position: unavailable";
            case OUTSIDE_LAYOUT -> "Position: outside reference layout";
         };
         var5 = "Current Region: unknown";
         var6 = "Next: unknown | recorded reference";
         var7 = "Show Native Position displays game XYZ without verification";
      }

      String[] var10 = new String[]{var4, var5, var6, var7};

      for (int var9 = 0; var9 < var10.length; var9++) {
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(
            var1, var2, var2.method_27523(var10[var9], 260), 6.5F, 8, 142 + var9 * 10, var9 == 3 && !var3.ready() ? -12662 : -658948
         );
      }
   }

   private static String brtrqdjaojhkiehriqq(double var0) {
      return String.format(Locale.ROOT, "%,.0f", var0);
   }

   private void benumylyzzmtucdkghr(class_332 var1, class_327 var2) {
      bbwrtuxlrckdvsnvxoq.bfxqezogxjgsojjjzvw[] var3 = new bbwrtuxlrckdvsnvxoq.bfxqezogxjgsojjjzvw[]{
         bbwrtuxlrckdvsnvxoq.bfxqezogxjgsojjjzvw.EU_CENTRAL,
         bbwrtuxlrckdvsnvxoq.bfxqezogxjgsojjjzvw.EU_WEST,
         bbwrtuxlrckdvsnvxoq.bfxqezogxjgsojjjzvw.NA_EAST,
         bbwrtuxlrckdvsnvxoq.bfxqezogxjgsojjjzvw.NA_WEST,
         bbwrtuxlrckdvsnvxoq.bfxqezogxjgsojjjzvw.ASIA,
         bbwrtuxlrckdvsnvxoq.bfxqezogxjgsojjjzvw.OCEANIA
      };

      for (int var4 = 0; var4 < var3.length; var4++) {
         int var5 = 8 + var4 % 3 * 86;
         int var6 = 184 + var4 / 3 * 12;
         bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, var5, var6 + 1, 5, 5, 1, var3[var4].color);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var2, var3[var4].label, 6.5F, var5 + 8, var6, -658948);
      }
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1, class_327 var2, bbwrtuxlrckdvsnvxoq.bsxubcxqdnuuobulofm var3, List<bndngovepvzafusnezu.bkctflqpmnptkckehdv> var4
   ) {
      for (int var5 = 0; var5 < var4.size(); var5++) {
         bndngovepvzafusnezu.bkctflqpmnptkckehdv var6 = (bndngovepvzafusnezu.bkctflqpmnptkckehdv)var4.get(var5);
         double var7 = var6.x() + 0.5;
         double var9 = var6.z() + 0.5;
         if (!(var7 < -225000.0) && !(var9 < -225000.0) && !(var7 >= 225000.0) && !(var9 >= 225000.0)) {
            this.bkctflqpmnptkckehdv(var1, var2, 8.0 + (var7 - -225000.0) / 450000.0 * 126.0, 8.0 + (var9 - -225000.0) / 450000.0 * 126.0, 8, var5);
            double var11 = (var7 - var3.x()) / 1000.0 + 0.5;
            double var13 = (var9 - var3.z()) / 1000.0 + 0.5;
            if (var11 >= 0.0 && var11 < 1.0 && var13 >= 0.0 && var13 < 1.0) {
               this.bkctflqpmnptkckehdv(var1, var2, 142.0 + var11 * 126.0, 8.0 + var13 * 126.0, 142, var5);
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, double var3, double var5, int var7, int var8) {
      int var9 = Math.max(var7 + 1, Math.min(var7 + 126 - 2, (int)Math.round(var3)));
      int var10 = Math.max(9, Math.min(132, (int)Math.round(var5)));
      bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, var9 - 1, var10 - 1, 3, 3, 1, -11150142);
      if (this.btgdqmnkdbovpyhyevy.bmwcsftxhkayxvxszyk()) {
         String var11 = Integer.toString(var8 + 1);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(
            var1, var2, var11, 6.5F, Math.min(var7 + 126 - var2.method_1727(var11), var9 + 3), Math.min(125, var10 - 1), -658948
         );
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, float var1, float var2, float var3, float var4, int var5) {
      var0.method_51448().pushMatrix();

      try {
         var0.method_51448().scale(0.25F, 0.25F);
         int var6 = Math.round(Math.min(var1, var3) * 4.0F);
         int var7 = Math.round(Math.min(var2, var4) * 4.0F);
         var0.method_25294(
            var6, var7, Math.max(var6 + 1, Math.round(Math.max(var1, var3) * 4.0F)), Math.max(var7 + 1, Math.round(Math.max(var2, var4) * 4.0F)), var5
         );
      } finally {
         var0.method_51448().popMatrix();
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, float var2, float var3, float var4, float var5) {
      if (Float.isFinite(var4) && Float.isFinite(var5)) {
         float var6 = Math.max(1.0F, Math.min(16.0F, var5));
         int var7 = Math.floorMod(Math.round(var4 * 2.0F), 720);
         if (this.bilxyuvvjfsebygzpod != var7 || Float.compare(this.bxxsmxuswaqvxystpxm, var6) != 0) {
            this.bilxyuvvjfsebygzpod = var7;
            this.bxxsmxuswaqvxystpxm = var6;
            this.bsomsxjzrsinlgmmfkz = (int)Math.ceil(9.0F * var6) + 3 & -2;
            this.bxfwguxzakcmofylyeo = new int[this.bsomsxjzrsinlgmmfkz * this.bsomsxjzrsinlgmmfkz];
            double var8 = Math.toRadians(var7 / 2.0 + 180.0);
            double var10 = Math.cos(var8);
            double var12 = Math.sin(var8);

            for (int var14 = 0; var14 < this.bsomsxjzrsinlgmmfkz; var14++) {
               for (int var15 = 0; var15 < this.bsomsxjzrsinlgmmfkz; var15++) {
                  int var16 = 0;
                  int var17 = 0;

                  for (int var18 = 0; var18 < 4; var18++) {
                     for (int var19 = 0; var19 < 4; var19++) {
                        double var20 = (var15 + (var19 + 0.5) / 4.0 - this.bsomsxjzrsinlgmmfkz / 2.0) / var6;
                        double var22 = (var14 + (var18 + 0.5) / 4.0 - this.bsomsxjzrsinlgmmfkz / 2.0) / var6;
                        double var24 = var20 * var10 + var22 * var12;
                        double var26 = -var20 * var12 + var22 * var10;
                        if (bgwhwihbukxgcmfkmlw(var24, var26)) {
                           var16++;
                        }

                        if (bgwhwihbukxgcmfkmlw(var24 / 0.7, var26 / 0.7)) {
                           var17++;
                        }
                     }
                  }

                  if (var16 != 0) {
                     int var33 = (255 * (var16 - var17) + 233 * var17) / var16;
                     int var34 = (245 * (var16 - var17) + 139 * var17) / var16;
                     int var35 = (255 * (var16 - var17) + 207 * var17) / var16;
                     this.bxfwguxzakcmofylyeo[var14 * this.bsomsxjzrsinlgmmfkz + var15] = (var16 * 255 + 8) / 16 << 24 | var33 << 16 | var34 << 8 | var35;
                  }
               }
            }
         }

         var1.method_51448().pushMatrix();

         try {
            var1.method_51448().translate(var2, var3);
            var1.method_51448().scale(1.0F / var6, 1.0F / var6);

            for (int var31 = 0; var31 < this.bsomsxjzrsinlgmmfkz; var31++) {
               int var9 = 0;

               while (var9 < this.bsomsxjzrsinlgmmfkz) {
                  int var32 = var9;
                  int var11 = this.bxfwguxzakcmofylyeo[var31 * this.bsomsxjzrsinlgmmfkz + var9++];

                  while (var9 < this.bsomsxjzrsinlgmmfkz && this.bxfwguxzakcmofylyeo[var31 * this.bsomsxjzrsinlgmmfkz + var9] == var11) {
                     var9++;
                  }

                  if (var11 != 0) {
                     var1.method_25294(
                        var32 - this.bsomsxjzrsinlgmmfkz / 2,
                        var31 - this.bsomsxjzrsinlgmmfkz / 2,
                        var9 - this.bsomsxjzrsinlgmmfkz / 2,
                        var31 + 1 - this.bsomsxjzrsinlgmmfkz / 2,
                        var11
                     );
                  }
               }
            }
         } finally {
            var1.method_51448().popMatrix();
         }
      }
   }

   private static boolean bgwhwihbukxgcmfkmlw(double var0, double var2) {
      return var2 >= -3.8 && var2 <= 2.6 && Math.abs(var0) <= (var2 + 3.8) * 0.4375 && (var2 <= 1.2 || Math.abs(var0) >= (var2 - 1.2) * 2.0);
   }
}
