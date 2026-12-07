package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bcuesxoifukoikdxaqm;
import com.bulletclient.client.util.bkmmzepuxmyrrxkhvvj;
import com.bulletclient.client.util.bmzoigbiecumonpxmfm;
import com.bulletclient.client.util.boqdqcsleionnxvtguc;
import com.bulletclient.client.util.bshxgnxuijttnwgyqct;
import java.util.Random;
import net.minecraft.class_12206;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2846;
import net.minecraft.class_4969;
import net.minecraft.class_640;
import net.minecraft.class_2846.class_2847;

public class bhchzcpptyvoksmewkr extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bhchzcpptyvoksmewkr bsyhlvelqenpiagtptt;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw blnkvolfmxdzzhsqkee;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvfoznfswbaccclwzyt;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvylopsoacxxgevsmur;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgrghgjujnnndswdext;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bizoxthmgsbrftvbqjg;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bexxcvalmimaonibfwg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnnsuicjspczfbvvgfu;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgiqrddudlmsxhtjoxx;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdnavkswbrnwaximhdg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bebvbgmuxhztwibmxke;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbwuwqtbyllaynalkzi;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byhxajrnqieltrhpigt;
   private final Random bbwfdvtdhkgpmmxehfm = new Random();
   private final boqdqcsleionnxvtguc.benumylyzzmtucdkghr bingoawajalzltdsqjq = new boqdqcsleionnxvtguc.benumylyzzmtucdkghr();
   private final bshxgnxuijttnwgyqct bjssccljqtfwbjrlwau = new bshxgnxuijttnwgyqct();
   private int bwifmgrvlwuvclayism = 0;
   private long bhgxdlwsjsohrvygakp;
   private boqdqcsleionnxvtguc.bfxqezogxjgsojjjzvw brbwjtrensqgmflphps;
   private boolean biuqbhpltgbsdwvxllu = true;
   private boolean buawvymwmzzgrbetkrg;
   private int bcmpkezmwbrdupvordy = -1;
   private class_1799 bxeaucklijivnkmkqvo = class_1799.field_8037;
   private int busaaraxcpjpckcvrrw = 0;
   private int bzngcrahznpptztuume = 0;
   private int bdwohpozbvdzllvbroq = -1;
   private int buospjkqkoawhylleax = -1;
   private class_1799 bwcbrvfhmvzyjpyvrqy = class_1799.field_8037;
   private class_1799 baoowhteskuatyxixkp = class_1799.field_8037;
   private class_1799 bokjnqwypanntnzwitm = class_1799.field_8037;
   private long bqemobromqmdsxtgssv = -1L;
   private long bglbxirvwnjdpdsjqes;
   private boolean bkykiksmnrfufkyvpmp;
   private boolean bjqntthhuvnpimonwso;
   private boolean bgwteglioizsdekyqxx;
   private boolean bsegfohovxqtbjyyvrl;
   private int bkaydfuqjlhfkmmnsup = 0;
   private int beejcpxpmzlotswealt = -1;
   private class_1799 bcphnwzbmqeuamrxfyg = class_1799.field_8037;

   public bhchzcpptyvoksmewkr() {
      super(
         "AutoDoubleHand",
         "Holds a totem before health, crystal or charged-anchor threats",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CRYSTAL,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      bsyhlvelqenpiagtptt = this;
      this.bxlrbwggitbjmynjyzm(-1);
      this.blnkvolfmxdzzhsqkee = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Main Hand", "Main Hand", "Offhand"));
      this.bvfoznfswbaccclwzyt = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false));
      this.bvylopsoacxxgevsmur = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Low Health", true));
      this.bgrghgjujnnndswdext = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Health", 12.0, 1.0, 20.0, false, 0.5),
         () -> this.bvylopsoacxxgevsmur.bmwcsftxhkayxvxszyk()
      );
      this.bizoxthmgsbrftvbqjg = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Crystal Near", true));
      this.bnnsuicjspczfbvvgfu = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Incoming Damage", true));
      this.bdnavkswbrnwaximhdg = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Anchor Threat", true));
      this.bexxcvalmimaonibfwg = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Crystal Range", 6.0, 1.0, 12.0, false, 0.5),
         () -> this.bizoxthmgsbrftvbqjg.bmwcsftxhkayxvxszyk() || this.bnnsuicjspczfbvvgfu.bmwcsftxhkayxvxszyk()
      );
      this.bgiqrddudlmsxhtjoxx = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Damage", 6.0, 1.0, 36.0, false, 0.5),
         () -> this.bnnsuicjspczfbvvgfu.bmwcsftxhkayxvxszyk() || this.bdnavkswbrnwaximhdg.bmwcsftxhkayxvxszyk()
      );
      this.bebvbgmuxhztwibmxke = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Give Back", true));
      this.bbwuwqtbyllaynalkzi = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Hold", 40.0, 5.0, 200.0, true), () -> this.bebvbgmuxhztwibmxke.bmwcsftxhkayxvxszyk()
      );
      this.byhxajrnqieltrhpigt = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Reaction", 3.0, 0.0, 10.0, true), () -> true
      );
   }

   public static bhchzcpptyvoksmewkr buijprlnnrlvqzbakhh() {
      return bsyhlvelqenpiagtptt;
   }

   public static boolean bwcqxjncswrimaovebv() {
      bhchzcpptyvoksmewkr var0 = bsyhlvelqenpiagtptt;
      return var0 != null
         && var0.blnkycjhotsdbmeggss()
         && var0.blnkvolfmxdzzhsqkee.bzasaihdbjxonxhsoky("Main Hand")
         && var0.bingoawajalzltdsqjq.bkctflqpmnptkckehdv(var0.bnfjilgftvjoudfbtyo(), var0.selectedSlot(), var0.bjwasjmpeujldpwofii());
   }

   public static boolean bfjaiivbrgrehccgryb() {
      bhchzcpptyvoksmewkr var0 = bsyhlvelqenpiagtptt;
      return bwcqxjncswrimaovebv()
         || var0 != null
            && var0.bumhxayvwfsbxocvojr()
            && var0.busaaraxcpjpckcvrrw != 0
            && var0.bjssccljqtfwbjrlwau.btktsyzjpevueiiqpxe(var0.bxlmatrogqhhngijwkl.field_1724, var0.bxlmatrogqhhngijwkl.field_1687, var0.selectedSlot());
   }

   public static void bkqwcwztlxwclxcyymk() {
      bhchzcpptyvoksmewkr var0 = bsyhlvelqenpiagtptt;
      if (var0 != null && var0.busaaraxcpjpckcvrrw != 0) {
         if (!var0.bumhxayvwfsbxocvojr()) {
            var0.bhbypsxwyvefuljefez();
         } else {
            var0.bwifmgrvlwuvclayism = var0.bxlmatrogqhhngijwkl.field_1724.field_6012;
            if (!var0.blnkycjhotsdbmeggss() || !var0.blnkvolfmxdzzhsqkee.bzasaihdbjxonxhsoky("Offhand")) {
               var0.buawvymwmzzgrbetkrg = var0.buawvymwmzzgrbetkrg || var0.bjfqfqasasqksftmsrg();
               var0.bfxqezogxjgsojjjzvw(var0.buawvymwmzzgrbetkrg, false);
            }
         }
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bhgxdlwsjsohrvygakp = 0L;
      this.bsegfohovxqtbjyyvrl = false;
      this.biuqbhpltgbsdwvxllu = this.blnkvolfmxdzzhsqkee.bzasaihdbjxonxhsoky("Main Hand");
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bhgxdlwsjsohrvygakp = 0L;
      this.bkaydfuqjlhfkmmnsup = 0;
      boolean var1 = this.bumhxayvwfsbxocvojr() && (this.buawvymwmzzgrbetkrg || this.bjfqfqasasqksftmsrg());
      this.bimobfjadcpavqmkrgb(var1);
      if (this.busaaraxcpjpckcvrrw == 1) {
         this.bzujzkwqutjsgvveokp(var1);
      }

      this.bgwteglioizsdekyqxx = false;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      boqdqcsleionnxvtguc.bfxqezogxjgsojjjzvw var1 = this.bnfjilgftvjoudfbtyo();
      if (this.brbwjtrensqgmflphps == null || !this.brbwjtrensqgmflphps.matches(var1)) {
         this.bhbypsxwyvefuljefez();
         this.brbwjtrensqgmflphps = var1;
      }

      if (var1 != null) {
         this.bwifmgrvlwuvclayism = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
         boolean var2 = this.bjfqfqasasqksftmsrg();
         this.buawvymwmzzgrbetkrg = var2;
         boqdqcsleionnxvtguc.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var3 = this.bingoawajalzltdsqjq
            .bkctflqpmnptkckehdv(var1, this.selectedSlot(), this.bjwasjmpeujldpwofii(), var2, this.bwifmgrvlwuvclayism);
         if (var3 == boqdqcsleionnxvtguc.benumylyzzmtucdkghr.bkctflqpmnptkckehdv.MANUAL
            || var3 == boqdqcsleionnxvtguc.benumylyzzmtucdkghr.bkctflqpmnptkckehdv.SESSION
            || !this.bingoawajalzltdsqjq.bkctflqpmnptkckehdv(var1)) {
            this.bcmpkezmwbrdupvordy = -1;
            this.bxeaucklijivnkmkqvo = class_1799.field_8037;
         }

         if (this.biuqbhpltgbsdwvxllu != this.blnkvolfmxdzzhsqkee.bzasaihdbjxonxhsoky("Main Hand")) {
            this.bimobfjadcpavqmkrgb(var2);
            if (this.busaaraxcpjpckcvrrw == 1) {
               this.bzujzkwqutjsgvveokp(var2);
            }

            this.bhgxdlwsjsohrvygakp = 0L;
            this.bgwteglioizsdekyqxx = false;
            this.biuqbhpltgbsdwvxllu = this.blnkvolfmxdzzhsqkee.bzasaihdbjxonxhsoky("Main Hand");
         }

         if (!var2) {
            this.bsegfohovxqtbjyyvrl = false;
         }

         if (this.busaaraxcpjpckcvrrw != 0) {
            this.bfxqezogxjgsojjjzvw(var2, true);
         } else if (this.bbzlffhxmzfrhgehxls()) {
            this.bhgxdlwsjsohrvygakp = 0L;
            this.bingoawajalzltdsqjq.bzenjegggrsvkorpunm();
            this.bcmpkezmwbrdupvordy = -1;
            this.bxeaucklijivnkmkqvo = class_1799.field_8037;
            this.bgwteglioizsdekyqxx = false;
         } else if (!this.blbytjuqrcgwvsudruo()) {
            this.bhgxdlwsjsohrvygakp = 0L;
         } else {
            if (this.blnkvolfmxdzzhsqkee.bzasaihdbjxonxhsoky("Main Hand")) {
               this.bkctflqpmnptkckehdv(var1, var2);
            } else {
               this.batqmzqcbmuzfjtbnmu(var2);
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(boqdqcsleionnxvtguc.bfxqezogxjgsojjjzvw var1, boolean var2) {
      if (this.bingoawajalzltdsqjq.bkctflqpmnptkckehdv(var1, this.selectedSlot(), this.bjwasjmpeujldpwofii())) {
         this.bhgxdlwsjsohrvygakp = 0L;
         int var5 = this.bingoawajalzltdsqjq
            .bkctflqpmnptkckehdv(
               var1,
               this.selectedSlot(),
               true,
               var2,
               this.bebvbgmuxhztwibmxke.bmwcsftxhkayxvxszyk(),
               true,
               this.bwifmgrvlwuvclayism,
               this.bbwuwqtbyllaynalkzi.bgchnprwtirmjdwzuhn()
            );
         if (var5 >= 0 && !com.bulletclient.client.module.modules.player.brtrqdjaojhkiehriqq.bfjaiivbrgrehccgryb() && this.bjcqbuylqgjniaycaye()) {
            if (this.bozgynzlwfbybiwxinm()) {
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var5);
            }

            this.bingoawajalzltdsqjq.bzenjegggrsvkorpunm();
            this.bcmpkezmwbrdupvordy = -1;
            this.bxeaucklijivnkmkqvo = class_1799.field_8037;
         }
      } else if (var2 && !this.bingoawajalzltdsqjq.bzxgxjoeebaqffqwket() && !this.bjwasjmpeujldpwofii() && !this.bywdfiwfmropxxxrhbz()) {
         int var3 = this.bniowllwiulysigxnyu();
         if (var3 < 0) {
            this.bhgxdlwsjsohrvygakp = 0L;
         } else if (this.brxxpwhzyobmahabvln()) {
            int var4 = this.selectedSlot();
            if (!this.bingoawajalzltdsqjq.bkctflqpmnptkckehdv(var1)) {
               this.bcmpkezmwbrdupvordy = var4;
               this.bxeaucklijivnkmkqvo = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var4).method_7972();
            }

            if (this.bingoawajalzltdsqjq.bkctflqpmnptkckehdv(var1, var4, var3)) {
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var3);
            }

            this.bhgxdlwsjsohrvygakp = 0L;
         }
      } else {
         this.bhgxdlwsjsohrvygakp = 0L;
      }
   }

   private void batqmzqcbmuzfjtbnmu(boolean var1) {
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var2 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      if (var2 != null && var2.blnkycjhotsdbmeggss()) {
         this.bgwteglioizsdekyqxx = false;
         this.bhgxdlwsjsohrvygakp = 0L;
      } else if (var1) {
         this.bkaydfuqjlhfkmmnsup = 0;
         if (!this.bfpkdgyatqupsetnqkq() && !this.bsegfohovxqtbjyyvrl && !this.bywdfiwfmropxxxrhbz()) {
            int var3 = this.bniowllwiulysigxnyu();
            if (var3 < 0) {
               this.bhgxdlwsjsohrvygakp = 0L;
            } else {
               if (this.brxxpwhzyobmahabvln()) {
                  this.bfxqezogxjgsojjjzvw(var3, false);
               }
            }
         } else {
            this.bhgxdlwsjsohrvygakp = 0L;
         }
      } else {
         this.bhgxdlwsjsohrvygakp = 0L;
         if (this.bgwteglioizsdekyqxx && this.bfpkdgyatqupsetnqkq() && this.bebvbgmuxhztwibmxke.bmwcsftxhkayxvxszyk()) {
            if (this.beejcpxpmzlotswealt < 0
               || !class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(this.beejcpxpmzlotswealt), this.bcphnwzbmqeuamrxfyg)) {
               this.bgwteglioizsdekyqxx = false;
            } else if (this.bkaydfuqjlhfkmmnsup == 0) {
               this.bkaydfuqjlhfkmmnsup = this.bwifmgrvlwuvclayism;
            } else {
               if (this.bwifmgrvlwuvclayism - this.bkaydfuqjlhfkmmnsup >= this.bbwuwqtbyllaynalkzi.bgchnprwtirmjdwzuhn() && !this.bywdfiwfmropxxxrhbz()) {
                  this.bfxqezogxjgsojjjzvw(this.beejcpxpmzlotswealt, true);
               }
            }
         } else {
            this.bkaydfuqjlhfkmmnsup = 0;
         }
      }
   }

   private boolean bjfqfqasasqksftmsrg() {
      float var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6032() + this.bxlmatrogqhhngijwkl.field_1724.method_6067();
      if (this.bvylopsoacxxgevsmur.bmwcsftxhkayxvxszyk() && var1 <= this.bgrghgjujnnndswdext.bhjfvyxsgudcgswdbor()) {
         return true;
      } else {
         if (this.bizoxthmgsbrftvbqjg.bmwcsftxhkayxvxszyk() || this.bnnsuicjspczfbvvgfu.bmwcsftxhkayxvxszyk()) {
            double var2 = this.bexxcvalmimaonibfwg.bhjfvyxsgudcgswdbor() * this.bexxcvalmimaonibfwg.bhjfvyxsgudcgswdbor();

            for (class_1297 var5 : this.bxlmatrogqhhngijwkl.field_1687.method_18112()) {
               if (var5 instanceof class_1511 var6
                  && var6.method_5805()
                  && !(var6.method_5858(this.bxlmatrogqhhngijwkl.field_1724) > var2)
                  && (
                     this.bizoxthmgsbrftvbqjg.bmwcsftxhkayxvxszyk()
                        || boqdqcsleionnxvtguc.bxdqzobyltkxlokvcvp(
                           bkmmzepuxmyrrxkhvvj.bkctflqpmnptkckehdv(
                              this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, var6.method_73189()
                           ),
                           var1,
                           this.bgiqrddudlmsxhtjoxx.bhjfvyxsgudcgswdbor()
                        )
                  )) {
                  return true;
               }
            }
         }

         if (!this.bdnavkswbrnwaximhdg.bmwcsftxhkayxvxszyk()) {
            return false;
         } else {
            byte var10 = 10;
            class_2338 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_24515();

            for (class_2338 var12 : class_2338.method_10097(var3.method_10069(-var10, -var10, -var10), var3.method_10069(var10, var10, var10))) {
               if (!(this.bxlmatrogqhhngijwkl.field_1724.method_5707(class_243.method_24953(var12)) > 100.0)
                  && this.bxlmatrogqhhngijwkl.field_1687.method_22340(var12)) {
                  class_2680 var13 = this.bxlmatrogqhhngijwkl.field_1687.method_8320(var12);
                  if (var13.method_26204() instanceof class_4969 && (Integer)var13.method_11654(class_4969.field_23153) > 0) {
                     boolean var7 = Boolean.TRUE.equals(this.bxlmatrogqhhngijwkl.field_1687.method_75728().method_75697(class_12206.field_63757, var12));
                     if (boqdqcsleionnxvtguc.bkctflqpmnptkckehdv(
                        (Integer)var13.method_11654(class_4969.field_23153),
                        var7,
                        this.bxlmatrogqhhngijwkl.field_1724.method_5707(class_243.method_24953(var12))
                     )) {
                        double var8 = bkmmzepuxmyrrxkhvvj.bkctflqpmnptkckehdv(
                           this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, class_243.method_24953(var12), 5.0, var12
                        );
                        if (boqdqcsleionnxvtguc.bxdqzobyltkxlokvcvp(var8, var1, this.bgiqrddudlmsxhtjoxx.bhjfvyxsgudcgswdbor())) {
                           return true;
                        }
                     }
                  }
               }
            }

            return false;
         }
      }
   }

   private boolean brxxpwhzyobmahabvln() {
      long var1 = bqbzgavkvbetmivgtsf();
      if (this.bhgxdlwsjsohrvygakp == 0L) {
         double var3 = 220.0 + this.byhxajrnqieltrhpigt.bhjfvyxsgudcgswdbor() * 40.0;
         double var5 = var3 + this.bbwfdvtdhkgpmmxehfm.nextGaussian() * 60.0;
         if (var5 < 175.0) {
            var5 = 175.0;
         }

         this.bhgxdlwsjsohrvygakp = var1 + (long)var5;
      }

      return var1 >= this.bhgxdlwsjsohrvygakp;
   }

   private boolean bfpkdgyatqupsetnqkq() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_31574(class_1802.field_8288);
   }

   private void bfxqezogxjgsojjjzvw(boolean var1, boolean var2) {
      if (!this.bumhxayvwfsbxocvojr()) {
         this.bhbypsxwyvefuljefez();
      } else {
         class_1661 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
         if (this.busaaraxcpjpckcvrrw == 1) {
            if (!var2
               || !this.blnkycjhotsdbmeggss()
               || !this.blnkvolfmxdzzhsqkee.bzasaihdbjxonxhsoky("Offhand")
               || !this.blbytjuqrcgwvsudruo()
               || this.bbzlffhxmzfrhgehxls()
               || this.bzpuwqsyjecttrlvveo()
               || this.bywdfiwfmropxxxrhbz()
               || this.bkykiksmnrfufkyvpmp && var1
               || !this.bjssccljqtfwbjrlwau.btktsyzjpevueiiqpxe(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.selectedSlot())
               || !class_1799.method_7973(var3.method_5438(this.bdwohpozbvdzllvbroq), this.baoowhteskuatyxixkp)
               || !class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_6079(), this.bokjnqwypanntnzwitm)) {
               this.bsegfohovxqtbjyyvrl = var1;
               this.bzujzkwqutjsgvveokp(var1);
            } else if (this.bwifmgrvlwuvclayism >= this.bzngcrahznpptztuume) {
               this.bqemobromqmdsxtgssv = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687);
               if (this.bqemobromqmdsxtgssv < 0L) {
                  this.bzujzkwqutjsgvveokp(var1);
               } else {
                  this.bxlmatrogqhhngijwkl.method_1562().method_52787(new class_2846(class_2847.field_12969, class_2338.field_10980, class_2350.field_11033));
                  this.bglbxirvwnjdpdsjqes = bqbzgavkvbetmivgtsf() + this.bwmiiehsidsysdcmdfi();
                  this.busaaraxcpjpckcvrrw = 2;
                  this.bzngcrahznpptztuume = this.bwifmgrvlwuvclayism + 1 + this.bbwfdvtdhkgpmmxehfm.nextInt(3);
               }
            }
         } else {
            if (this.busaaraxcpjpckcvrrw == 2) {
               boolean var4 = class_1799.method_7973(var3.method_5438(this.bdwohpozbvdzllvbroq), this.bokjnqwypanntnzwitm)
                  && class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_6079(), this.baoowhteskuatyxixkp);
               boolean var5 = bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(
                  this.bxlmatrogqhhngijwkl.field_1724,
                  this.bxlmatrogqhhngijwkl.field_1687,
                  this.bqemobromqmdsxtgssv,
                  36 + this.bdwohpozbvdzllvbroq,
                  this.bokjnqwypanntnzwitm,
                  45,
                  this.baoowhteskuatyxixkp
               );
               boqdqcsleionnxvtguc.bkctflqpmnptkckehdv var6 = boqdqcsleionnxvtguc.bkctflqpmnptkckehdv(
                  var5, var4, bqbzgavkvbetmivgtsf(), this.bglbxirvwnjdpdsjqes
               );
               if (var6 == boqdqcsleionnxvtguc.bkctflqpmnptkckehdv.WAIT) {
                  return;
               }

               this.bjqntthhuvnpimonwso = var6 == boqdqcsleionnxvtguc.bkctflqpmnptkckehdv.RECEIVED;
               this.bgwteglioizsdekyqxx = this.bjqntthhuvnpimonwso
                  && !this.bkykiksmnrfufkyvpmp
                  && this.bfpkdgyatqupsetnqkq()
                  && this.blnkycjhotsdbmeggss()
                  && this.blnkvolfmxdzzhsqkee.bzasaihdbjxonxhsoky("Offhand")
                  && this.bjssccljqtfwbjrlwau
                     .btktsyzjpevueiiqpxe(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.selectedSlot())
                  && !this.bzpuwqsyjecttrlvveo();
               if (this.bgwteglioizsdekyqxx) {
                  this.beejcpxpmzlotswealt = this.bdwohpozbvdzllvbroq;
                  this.bcphnwzbmqeuamrxfyg = this.bokjnqwypanntnzwitm.method_7972();
               }

               if (!this.bjqntthhuvnpimonwso) {
                  this.bsegfohovxqtbjyyvrl = var1;
               }

               this.busaaraxcpjpckcvrrw = 3;
            }

            if (this.busaaraxcpjpckcvrrw == 3 && this.bwifmgrvlwuvclayism >= this.bzngcrahznpptztuume) {
               this.bzujzkwqutjsgvveokp(var1);
            }
         }
      }
   }

   private void bzujzkwqutjsgvveokp(boolean var1) {
      if (this.bumhxayvwfsbxocvojr()) {
         int var2 = this.bjssccljqtfwbjrlwau.btewvctgzwuxdhjclwb(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.selectedSlot());
         boolean var3 = this.bjqntthhuvnpimonwso && this.bfpkdgyatqupsetnqkq();
         if (var2 >= 0
            && var2 != this.selectedSlot()
            && (!var1 || var3)
            && !this.bbzlffhxmzfrhgehxls()
            && !com.bulletclient.client.module.modules.player.brtrqdjaojhkiehriqq.bfjaiivbrgrehccgryb()
            && this.bjcqbuylqgjniaycaye()
            && class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2), this.bwcbrvfhmvzyjpyvrqy)) {
            this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var2);
         }
      }

      this.bzdpfiarotdzonamccu();
   }

   private void bzdpfiarotdzonamccu() {
      this.busaaraxcpjpckcvrrw = 0;
      this.bzngcrahznpptztuume = 0;
      this.bdwohpozbvdzllvbroq = -1;
      this.buospjkqkoawhylleax = -1;
      this.bwcbrvfhmvzyjpyvrqy = this.baoowhteskuatyxixkp = this.bokjnqwypanntnzwitm = class_1799.field_8037;
      this.bqemobromqmdsxtgssv = -1L;
      this.bglbxirvwnjdpdsjqes = 0L;
      this.bkykiksmnrfufkyvpmp = this.bjqntthhuvnpimonwso = false;
      this.bjssccljqtfwbjrlwau.bupjcdexpmkvgzzrtxp();
   }

   private void bfxqezogxjgsojjjzvw(int var1, boolean var2) {
      class_1661 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
      this.buospjkqkoawhylleax = bcuesxoifukoikdxaqm.bosdmaisuxpyedaqqvy(var3.method_67532());
      this.bwcbrvfhmvzyjpyvrqy = var3.method_5438(this.buospjkqkoawhylleax).method_7972();
      this.bjssccljqtfwbjrlwau.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.buospjkqkoawhylleax, var1);
      this.bdwohpozbvdzllvbroq = var1;
      this.baoowhteskuatyxixkp = var3.method_5438(this.bdwohpozbvdzllvbroq).method_7972();
      this.bokjnqwypanntnzwitm = this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_7972();
      this.bkykiksmnrfufkyvpmp = var2;
      this.bjqntthhuvnpimonwso = false;
      var3.method_61496(var1);
      this.busaaraxcpjpckcvrrw = 1;
      this.bzngcrahznpptztuume = this.bwifmgrvlwuvclayism + 1 + this.bbwfdvtdhkgpmmxehfm.nextInt(3);
      this.bhgxdlwsjsohrvygakp = 0L;
   }

   private int bniowllwiulysigxnyu() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1).method_7909() == class_1802.field_8288) {
            return var1;
         }
      }

      return -1;
   }

   private boolean bjwasjmpeujldpwofii() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_8288);
   }

   private int selectedSlot() {
      return this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
   }

   private boqdqcsleionnxvtguc.bfxqezogxjgsojjjzvw bnfjilgftvjoudfbtyo() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.method_1562() != null
         ? new boqdqcsleionnxvtguc.bfxqezogxjgsojjjzvw(
            this.bxlmatrogqhhngijwkl.field_1724,
            this.bxlmatrogqhhngijwkl.field_1687,
            this.bxlmatrogqhhngijwkl.method_1562(),
            this.bxlmatrogqhhngijwkl.method_1562().method_48296()
         )
         : null;
   }

   private boolean bumhxayvwfsbxocvojr() {
      return this.brbwjtrensqgmflphps != null && this.brbwjtrensqgmflphps.matches(this.bnfjilgftvjoudfbtyo());
   }

   private boolean blbytjuqrcgwvsudruo() {
      return this.bumhxayvwfsbxocvojr()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && !this.bxlmatrogqhhngijwkl.field_1761.method_2923()
         && this.bjcqbuylqgjniaycaye();
   }

   private boolean bjcqbuylqgjniaycaye() {
      return this.bumhxayvwfsbxocvojr()
         && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.method_1562().method_48296()
         );
   }

   private boolean bbzlffhxmzfrhgehxls() {
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var1 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      return com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb() || var1 != null && var1.bykvcgbspnnsftomkng();
   }

   private boolean bzpuwqsyjecttrlvveo() {
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var1 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      return var1 != null && var1.blnkycjhotsdbmeggss();
   }

   private boolean bywdfiwfmropxxxrhbz() {
      if (!this.bbzlffhxmzfrhgehxls()
         && !com.bulletclient.client.module.modules.player.brtrqdjaojhkiehriqq.bfjaiivbrgrehccgryb()
         && !com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bsgjhcgcrotdlheiueq()
         && !bvvjsfohvxmiundfxqx.bxihzjwtrruxqqxityh()) {
         bqvfnbleutdmpguxhqn var1 = bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
         bxncoqjatpdqxpxgouc var2 = bxncoqjatpdqxpxgouc.bkrzsxcayzhjejoyebv();
         if ((var1 == null || !var1.bsgjhcgcrotdlheiueq()) && (var2 == null || !var2.bpezdujbwnhatchftmy())) {
            brtrqdjaojhkiehriqq var3 = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();

            for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var5 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
               .bzcgqmklwfcuxwwhrfq()) {
               if (var3 != null
                  && var5 instanceof com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr var6
                  && var3.bkctflqpmnptkckehdv(var6)) {
                  return true;
               }
            }

            bdmvtagzavpyabgrtov var7 = bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
            bvdpwmeksstpuskuqac var8 = bvdpwmeksstpuskuqac.bkghfjhcdskpypfcsdr();
            bsnsgoscledcgljnroo var9 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
            return var7 != null && var7.bagwytfhleawkxnkliu() || var8 != null && var8.bagwytfhleawkxnkliu() || var9 != null && var9.buwzispvqkjblldhina();
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private boolean bozgynzlwfbybiwxinm() {
      return this.bcmpkezmwbrdupvordy >= 0
         && this.bcmpkezmwbrdupvordy < 9
         && class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(this.bcmpkezmwbrdupvordy), this.bxeaucklijivnkmkqvo);
   }

   private void bimobfjadcpavqmkrgb(boolean var1) {
      if (!var1
         && this.bingoawajalzltdsqjq.bkctflqpmnptkckehdv(this.bnfjilgftvjoudfbtyo(), this.selectedSlot(), this.bjwasjmpeujldpwofii())
         && this.bozgynzlwfbybiwxinm()
         && !this.bbzlffhxmzfrhgehxls()
         && !com.bulletclient.client.module.modules.player.brtrqdjaojhkiehriqq.bfjaiivbrgrehccgryb()
         && this.bjcqbuylqgjniaycaye()) {
         this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(this.bcmpkezmwbrdupvordy);
      }

      this.bingoawajalzltdsqjq.bzenjegggrsvkorpunm();
      this.bcmpkezmwbrdupvordy = -1;
      this.bxeaucklijivnkmkqvo = class_1799.field_8037;
   }

   private void bhbypsxwyvefuljefez() {
      this.bzdpfiarotdzonamccu();
      this.bingoawajalzltdsqjq.bobwzwehhhdsnmvhjhg();
      this.bcmpkezmwbrdupvordy = -1;
      this.bxeaucklijivnkmkqvo = class_1799.field_8037;
      this.brbwjtrensqgmflphps = null;
      this.bhgxdlwsjsohrvygakp = 0L;
      this.buawvymwmzzgrbetkrg = this.bgwteglioizsdekyqxx = this.bsegfohovxqtbjyyvrl = false;
      this.bkaydfuqjlhfkmmnsup = 0;
      this.beejcpxpmzlotswealt = -1;
      this.bcphnwzbmqeuamrxfyg = class_1799.field_8037;
   }

   private long bwmiiehsidsysdcmdfi() {
      class_640 var1 = this.bxlmatrogqhhngijwkl.method_1562().method_2871(this.bxlmatrogqhhngijwkl.field_1724.method_5667());
      long var2 = var1 == null ? 100L : Math.max(0, var1.method_2959());
      return Math.min(5000L, 1000L + 4L * var2);
   }

   private static long bqbzgavkvbetmivgtsf() {
      return System.nanoTime() / 1000000L;
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      if (bwcqxjncswrimaovebv()) {
         return this.buawvymwmzzgrbetkrg ? "mainhand protected" : "holding before return";
      } else if (this.busaaraxcpjpckcvrrw == 2) {
         return "waiting for inventory response";
      } else if (this.blnkvolfmxdzzhsqkee.bzasaihdbjxonxhsoky("Offhand") && this.bgwteglioizsdekyqxx && this.bfpkdgyatqupsetnqkq()) {
         return this.bkaydfuqjlhfkmmnsup == 0 ? "offhand protected" : "holding before return";
      } else {
         return null;
      }
   }
}
