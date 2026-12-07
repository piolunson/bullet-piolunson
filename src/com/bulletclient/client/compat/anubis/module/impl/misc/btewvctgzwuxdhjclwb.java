package com.bulletclient.client.compat.anubis.module.impl.misc;

import com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek;
import com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1707;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2480;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_419;
import net.minecraft.class_746;

@Environment(EnvType.CLIENT)
public final class btewvctgzwuxdhjclwb extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final int bgwurxvfycayhcshpjz = 11;
   private static final int bmovvowgmupjqcpqmem = 9;
   private static final int bubnqjjqzgdnraqsdfc = 25;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bsudpblprsedsrqrfym = this.bkctflqpmnptkckehdv(
      "stack-to-deposit",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Stack To Deposit", 35.0F, 1.0F, 35.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bfrdxxirnyjkuoryghe = this.bkctflqpmnptkckehdv(
      "trigger-range",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Trigger Range", 64.0F, 16.0F, 128.0F).bvgzgwrclrwtmyyzdmz(0.1F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bjcajsazjcftpjzazsk = this.bkctflqpmnptkckehdv(
      "rotation-speed",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Rotation Speed", 15.0F, 1.0F, 30.0F).bvgzgwrclrwtmyyzdmz(0.1F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bihythbeutiufpabozq = this.bkctflqpmnptkckehdv(
      "detect-block-updates", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Detect Block Updates", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi beltflavnudoajtbhym = this.bkctflqpmnptkckehdv(
      "whitelist", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Whitelist", "")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz byhqcxvpxogaveiinnb = this.bkctflqpmnptkckehdv(
      "break-range", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Break Range", 5.5F, 1.0F, 8.0F).bvgzgwrclrwtmyyzdmz(0.1F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bzfwwvfetwufcnvuxve = this.bkctflqpmnptkckehdv(
      "block-update-threshold",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Block Update Threshold", 5.0F, 1.0F, 20.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bljnvknsytafxjacgjp = this.bkctflqpmnptkckehdv(
      "block-update-window",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Block Update Window", 60.0F, 1.0F, 600.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi blbcgyapiuyhvtglila = this.bkctflqpmnptkckehdv(
      "webhook-url", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Webhook URL", "")
   );
   private btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.WAITING_FOR_STRANGER;
   private class_2338 bdfpyujcbstexaombjv;
   private class_2338 bwevzlnikoxgaortros;
   private int blcnrnbnrcazchcrytv;
   private int brijjijposylgrxkiut;
   private int bhqbiejbhbqgjufwdqs;
   private boolean bsqhaoiqnwghtvpvoce;
   private final Set<UUID> bxwjswrbhnfbwqgpoxt = new HashSet();
   private int btgnrlyyltpskunenjx;
   private long bugiyxtrepvkiluezrn;
   private int bxbgjzkthtxdwvqsnan;
   private int bhvrpsougwlodkjwdup;
   private int bbdcyqtbxjprdsznmaq;

   public btewvctgzwuxdhjclwb() {
      super(
         "spawner-protect",
         "Spawner Protect",
         "Protects spawners on block updates; player arrivals only send webhook notifications.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bmptaypabtwkqrzonfw
      );
      this.beltflavnudoajtbhym.bxjhfenqzeprzohqnlr();
      this.blbcgyapiuyhvtglila.bxjhfenqzeprzohqnlr();
   }

   @Override
   public boolean bhobugchdsaaunxcako() {
      return false;
   }

   @Override
   public int bxgooclidzwohpzvqfu() {
      return 1;
   }

   @Override
   public void bhchzcpptyvoksmewkr(int var1) {
      if (var1 < 1 && this.bsudpblprsedsrqrfym.bxnuxyapljbjsoudumb() == 3.0F) {
         this.bsudpblprsedsrqrfym.banxurrmxrbopijymph();
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya.TYPE, this::onTick);
      this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.event.impl.bkctflqpmnptkckehdv.TYPE, this::onBlockUpdate);
      this.bzrspmuxkuhgbdloskz();
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      bduerghvnfxovuowvek.bdyoawrbljahdmcyqqi(this);
      this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.WAITING_FOR_STRANGER;
      this.bsqhaoiqnwghtvpvoce = false;
      this.bxwjswrbhnfbwqgpoxt.clear();
      this.bhqbiejbhbqgjufwdqs = 0;
      this.btgnrlyyltpskunenjx = 0;
      this.bugiyxtrepvkiluezrn = 0L;
      this.bxbgjzkthtxdwvqsnan = 0;
      this.bhvrpsougwlodkjwdup = 0;
      this.bnqzpnptqapaitarjbr();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      bduerghvnfxovuowvek.bdyoawrbljahdmcyqqi(this);
      this.bnqzpnptqapaitarjbr();
      this.bxwjswrbhnfbwqgpoxt.clear();
   }

   private void bzrspmuxkuhgbdloskz() {
      this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.WAITING_FOR_STRANGER;
      this.bsqhaoiqnwghtvpvoce = false;
      this.bxwjswrbhnfbwqgpoxt.clear();
      this.bhqbiejbhbqgjufwdqs = 0;
      this.btgnrlyyltpskunenjx = 0;
      this.bugiyxtrepvkiluezrn = 0L;
      this.biqfthtworrceqtofua();
      this.bhchzcpptyvoksmewkr(false);
      this.bxbgjzkthtxdwvqsnan = 0;
      this.bhvrpsougwlodkjwdup = 0;
      this.bnqzpnptqapaitarjbr();
   }

   private void bnqzpnptqapaitarjbr() {
      this.bwevzlnikoxgaortros = null;
      this.bdfpyujcbstexaombjv = null;
      this.blcnrnbnrcazchcrytv = 0;
      this.brijjijposylgrxkiut = 0;
      this.bbdcyqtbxjprdsznmaq = 0;
   }

   private void onBlockUpdate(com.bulletclient.client.compat.anubis.event.impl.bkctflqpmnptkckehdv var1) {
      class_310 var2 = class_310.method_1551();
      if (!this.bsqhaoiqnwghtvpvoce
         && var2.field_1724 != null
         && var2.field_1687 != null
         && !this.bryrhwnrjyciyljqfqb()
         && this.bihythbeutiufpabozq.bmwcsftxhkayxvxszyk()) {
         if (!var1.bcelhfldkdfsqcoxrsm.method_26215() && !(var1.bcelhfldkdfsqcoxrsm.method_26204() instanceof class_2480)) {
            this.bkctflqpmnptkckehdv(var1.bxwubizsxerxvvgyccx, var1.bxgooclidzwohpzvqfu);
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_2338 var1, class_2680 var2) {
      class_310 var5 = class_310.method_1551();
      if (!this.bsqhaoiqnwghtvpvoce && var5.field_1687 != null) {
         for (class_1657 var7 : var5.field_1687.method_18456()) {
            if (var7.method_33571().method_1022(class_243.method_24953(var1)) < 8.0 && this.botfyukitwjxupepajb(var7.method_5477().getString())) {
               return;
            }
         }

         if (var1.method_10264() > -64 && var2.method_26215()) {
            if (!(var5.field_1724.method_33571().method_1022(class_243.method_24953(var1)) < 6.0)) {
               double var12 = var5.field_1724.method_23317() - var1.method_10263();
               double var3;
               double var8 = Math.sqrt(var12 * var12 + (var3 = var5.field_1724.method_23321() - var1.method_10260()) * var3);
               if (!(var8 > this.bfrdxxirnyjkuoryghe.bxnuxyapljbjsoudumb())) {
                  long var10 = System.currentTimeMillis();
                  if (var10 - this.bugiyxtrepvkiluezrn > this.bljnvknsytafxjacgjp.bgchnprwtirmjdwzuhn() * 1000L) {
                     this.btgnrlyyltpskunenjx = 0;
                  }

                  this.btgnrlyyltpskunenjx++;
                  this.bugiyxtrepvkiluezrn = var10;
                  if (this.btgnrlyyltpskunenjx >= this.bzfwwvfetwufcnvuxve.bgchnprwtirmjdwzuhn()) {
                     this.bsqhaoiqnwghtvpvoce = true;
                     this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.WORKING;
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                        this, "Nearby block break detected (horizontal distance " + (int)var8 + "m, Y " + var1.method_10264() + ")"
                     );
                     this.bkctflqpmnptkckehdv(
                        "\ud83d\udea8 Protection activated",
                        "The block-break threshold was reached. Spawner collection has started.",
                        15548997,
                        com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                           "\ud83d\udce1 Trigger", "Block breaking", true
                        ),
                        com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                           "\ud83e\uddf1 Block counter", this.btgnrlyyltpskunenjx + " / " + this.bzfwwvfetwufcnvuxve.bgchnprwtirmjdwzuhn(), true
                        ),
                        com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                           "\ud83d\udccf Horizontal distance", (int)var8 + " blocks", true
                        ),
                        com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                           "\ud83d\udccd Block location", benumylyzzmtucdkghr(var1), false
                        )
                     );
                  }
               }
            }
         }
      }
   }

   private void onTick(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 == null || var2.field_1687 == null || var2.field_1761 == null || var2.field_1755 instanceof class_419) {
         this.bzrspmuxkuhgbdloskz();
      } else if (this.bryrhwnrjyciyljqfqb()) {
         if (this.bsqhaoiqnwghtvpvoce) {
            this.bzrspmuxkuhgbdloskz();
         }
      } else {
         this.btdhkioymrihypufata();
         if (this.bpiphedjpqogcchkhbk != btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.WAITING_FOR_STRANGER) {
            if (this.bpiphedjpqogcchkhbk != btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.OPENING_CHEST
               && this.bpiphedjpqogcchkhbk != btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.DEPOSITING_ITEMS
               && this.bpiphedjpqogcchkhbk != btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.BUYING_ECHEST) {
               this.bhchzcpptyvoksmewkr(true);
            }

            this.bdejksrmwayuyclfdun();
            switch (this.bpiphedjpqogcchkhbk) {
               case WORKING:
                  this.bpcylktsnloejmpukwm();
                  break;
               case GOING_TO_CHEST:
                  this.bxmscqsqtifqreiblga();
                  break;
               case OPENING_CHEST:
                  this.bwjlffzemnhnupsisbb();
                  break;
               case DEPOSITING_ITEMS:
                  this.btwockaufchpbzjhfrp();
                  break;
               case FINAL_EXIT:
                  this.bcbazzibbyehjggodax();
                  break;
               case BUYING_ECHEST:
                  this.bxjghkznnnepmfnhrcp();
                  break;
               case PLACING_ECHEST:
                  this.bnjcsecaoskfwygvasg();
            }
         }
      }
   }

   private void btdhkioymrihypufata() {
      class_310 var1 = class_310.method_1551();
      HashSet var2 = new HashSet();

      for (class_1657 var4 : var1.field_1687.method_18456()) {
         if (var4 != var1.field_1724
            && !var4.method_7325()
            && !this.botfyukitwjxupepajb(var4.method_5477().getString())
            && !(var1.field_1724.method_5739(var4) > this.bfrdxxirnyjkuoryghe.bxnuxyapljbjsoudumb())) {
            var2.add(var4.method_5667());
            if (!this.bxwjswrbhnfbwqgpoxt.contains(var4.method_5667())) {
               this.bkctflqpmnptkckehdv(
                  "\ud83d\udc64 A player entered your range",
                  "A new player is nearby. This event only sends a notification.",
                  5793266,
                  com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     "Player", "`" + var4.method_5477().getString() + "`", true
                  ),
                  com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     "\ud83d\udccf Distance", String.format(Locale.ROOT, "%.1f blocks", var1.field_1724.method_5739(var4)), true
                  ),
                  com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     "\ud83d\udee1️ Protection", this.bsqhaoiqnwghtvpvoce ? "In progress" : "Standby", true
                  ),
                  com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     "\ud83d\udccd Player location", benumylyzzmtucdkghr(var4.method_24515()), false
                  )
               );
            }
         }
      }

      this.bxwjswrbhnfbwqgpoxt.clear();
      this.bxwjswrbhnfbwqgpoxt.addAll(var2);
   }

   private void bdejksrmwayuyclfdun() {
      class_310 var1 = class_310.method_1551();
      class_243 var2 = null;
      if (this.bpiphedjpqogcchkhbk == btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.WORKING) {
         class_1542 var3 = this.bjabjsvpifxsuivbkzq();
         if (var3 != null) {
            var2 = var3.method_73189();
         } else {
            this.btaomodwytqnozbssan(var1);
            if (this.bdfpyujcbstexaombjv != null) {
               var2 = class_243.method_24953(this.bdfpyujcbstexaombjv);
            }
         }
      } else if ((
            this.bpiphedjpqogcchkhbk == btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.GOING_TO_CHEST
               || this.bpiphedjpqogcchkhbk == btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.OPENING_CHEST
         )
         && this.bwevzlnikoxgaortros != null) {
         var2 = class_243.method_24953(this.bwevzlnikoxgaortros);
      }

      if (var2 != null) {
         this.bkctflqpmnptkckehdv(var1.field_1724, var2);
      }
   }

   private void btaomodwytqnozbssan(class_310 var1) {
      if (this.bdfpyujcbstexaombjv == null
         || var1.field_1687.method_8320(this.bdfpyujcbstexaombjv).method_26204() != class_2246.field_10260
         || var1.field_1724.method_24515().method_10262(this.bdfpyujcbstexaombjv) > 256.0) {
         this.bdfpyujcbstexaombjv = this.benumylyzzmtucdkghr(class_2246.field_10260, 16);
         this.bbdcyqtbxjprdsznmaq = 0;
      }
   }

   private void bkctflqpmnptkckehdv(class_746 var1, class_243 var2) {
      class_243 var3 = var1.method_33571();
      double var4 = var2.field_1352 - var3.field_1352;
      double var6 = var2.field_1351 - var3.field_1351;
      double var8 = var2.field_1350 - var3.field_1350;
      double var10 = Math.sqrt(var4 * var4 + var8 * var8);
      float var12 = (float)Math.toDegrees(Math.atan2(-var4, var8));
      float var13 = (float)(-Math.toDegrees(Math.atan2(var6, var10)));
      float var14 = this.bjcajsazjcftpjzazsk.bxnuxyapljbjsoudumb();
      var1.method_36456(var1.method_36454() + class_3532.method_15363(class_3532.method_15393(var12 - var1.method_36454()), -var14, var14));
      var1.method_36457(var1.method_36455() + class_3532.method_15363(class_3532.method_15393(var13 - var1.method_36455()), -var14, var14));
   }

   private void bpcylktsnloejmpukwm() {
      class_310 var1 = class_310.method_1551();
      class_746 var2 = var1.field_1724;
      if (var2.field_7512 != var2.field_7498) {
         bduerghvnfxovuowvek.btewvctgzwuxdhjclwb(this);
      }

      if (this.bjabjsvpifxsuivbkzq() != null) {
         this.bhqbiejbhbqgjufwdqs = 0;
         this.bdzzsdelnrxpmwxmmmu();
         bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
            this,
            var1.field_1690.field_1894,
            true,
            com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.MOVEMENT
         );
      } else {
         int var3 = this.bajokeoqjahhbsxurqe();
         if (var3 < this.bsudpblprsedsrqrfym.bgchnprwtirmjdwzuhn() * 64 && (var3 <= 0 || var2.method_31548().method_7376() != -1)) {
            this.btaomodwytqnozbssan(var1);
            if (this.bdfpyujcbstexaombjv == null) {
               this.biqfthtworrceqtofua();
               if (this.bhqbiejbhbqgjufwdqs < 40) {
                  this.bhqbiejbhbqgjufwdqs++;
               } else if (this.bajokeoqjahhbsxurqe() > 0) {
                  this.bjkmskpllaomkbxbxin();
               } else {
                  this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.FINAL_EXIT;
                  this.bhqbiejbhbqgjufwdqs = 0;
               }
            } else {
               this.bhqbiejbhbqgjufwdqs = 0;
               if (var2.method_33571().method_1022(class_243.method_24953(this.bdfpyujcbstexaombjv)) > this.byhqcxvpxogaveiinnb.bxnuxyapljbjsoudumb()) {
                  this.bdzzsdelnrxpmwxmmmu();
                  bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
                     this,
                     var1.field_1690.field_1894,
                     true,
                     com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.MOVEMENT
                  );
               } else {
                  bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
                     this,
                     var1.field_1690.field_1894,
                     false,
                     com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.MOVEMENT
                  );
                  this.bbdcyqtbxjprdsznmaq++;
                  if (this.bbdcyqtbxjprdsznmaq > 60) {
                     bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
                        this,
                        class_1268.field_5808,
                        new class_3965(class_243.method_24953(this.bdfpyujcbstexaombjv), class_2350.field_11036, this.bdfpyujcbstexaombjv, false)
                     );
                     var2.method_6104(class_1268.field_5808);
                     this.bbdcyqtbxjprdsznmaq = 0;
                  }

                  if (this.brijjijposylgrxkiut <= 0) {
                     bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(
                        this,
                        com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.ATTACK,
                        () -> var1.field_1761.method_2902(this.bdfpyujcbstexaombjv, class_2350.field_11036)
                     );
                     var2.method_6104(class_1268.field_5808);
                     bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
                        this,
                        var1.field_1690.field_1886,
                        true,
                        com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.ATTACK
                     );
                     this.brijjijposylgrxkiut = 6;
                  } else {
                     this.brijjijposylgrxkiut--;
                  }
               }
            }
         } else {
            this.bjkmskpllaomkbxbxin();
         }
      }
   }

   private void bjkmskpllaomkbxbxin() {
      this.biqfthtworrceqtofua();
      this.bwevzlnikoxgaortros = this.bkctflqpmnptkckehdv(class_2246.field_10443, 4);
      if (this.bwevzlnikoxgaortros != null) {
         this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.GOING_TO_CHEST;
      } else if (this.bjderaggywsykvvhajg() > 0) {
         this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.PLACING_ECHEST;
         this.bhvrpsougwlodkjwdup = 0;
      } else {
         this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.BUYING_ECHEST;
         this.bxbgjzkthtxdwvqsnan = 0;
         this.bhvrpsougwlodkjwdup = 0;
      }
   }

   private void bxmscqsqtifqreiblga() {
      class_310 var1 = class_310.method_1551();
      if (this.bwevzlnikoxgaortros == null) {
         this.bwevzlnikoxgaortros = this.bkctflqpmnptkckehdv(class_2246.field_10443, 4);
      }

      if (this.bwevzlnikoxgaortros == null) {
         this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.WORKING;
      } else {
         bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
            this,
            var1.field_1690.field_1894,
            true,
            com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.MOVEMENT
         );
         if (var1.field_1724.method_24515().method_19771(this.bwevzlnikoxgaortros, 4.0)) {
            this.biqfthtworrceqtofua();
            this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.OPENING_CHEST;
         }
      }
   }

   private void bwjlffzemnhnupsisbb() {
      class_310 var1 = class_310.method_1551();
      this.bhchzcpptyvoksmewkr(false);
      if (this.blcnrnbnrcazchcrytv > 200) {
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, "Ender chest did not open; items remain in your inventory.");
         this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.FINAL_EXIT;
         this.bhqbiejbhbqgjufwdqs = 0;
      } else {
         if (this.blcnrnbnrcazchcrytv % 12 == 0 && this.bwevzlnikoxgaortros != null) {
            bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
               this,
               class_1268.field_5808,
               new class_3965(class_243.method_24953(this.bwevzlnikoxgaortros), class_2350.field_11036, this.bwevzlnikoxgaortros, false)
            );
         }

         this.blcnrnbnrcazchcrytv++;
         if (var1.field_1724.field_7512 instanceof class_1707) {
            this.blcnrnbnrcazchcrytv = 0;
            this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.DEPOSITING_ITEMS;
            this.bhqbiejbhbqgjufwdqs = 0;
         }
      }
   }

   private void bxjghkznnnepmfnhrcp() {
      class_310 var1 = class_310.method_1551();
      this.biqfthtworrceqtofua();
      this.bhchzcpptyvoksmewkr(false);
      this.bhvrpsougwlodkjwdup++;
      if (this.bhvrpsougwlodkjwdup > 200) {
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, "Shop timed out; items remain in your inventory.");
         this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.FINAL_EXIT;
         this.bhqbiejbhbqgjufwdqs = 0;
      } else if (this.bxbgjzkthtxdwvqsnan > 0 && var1.field_1755 == null && this.bhvrpsougwlodkjwdup > 60) {
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, "Shop closed; retrying.");
         this.bxbgjzkthtxdwvqsnan = 0;
         this.bhvrpsougwlodkjwdup = 0;
      } else if (this.bhvrpsougwlodkjwdup >= 30) {
         switch (this.bxbgjzkthtxdwvqsnan) {
            case 0:
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, "Opening /shop.");
               bduerghvnfxovuowvek.bkctflqpmnptkckehdv(this, var1.method_1562(), "shop");
               this.bxbgjzkthtxdwvqsnan = 1;
               this.bhvrpsougwlodkjwdup = 0;
               break;
            case 1:
               this.bkctflqpmnptkckehdv(var1, "SHOP", "Shop: selecting the End category.", 11);
               break;
            case 2:
               this.bkctflqpmnptkckehdv(var1, "END", "Shop: selecting an ender chest.", 9);
               break;
            case 3:
               this.bkctflqpmnptkckehdv(var1, "ENDER CHEST", "Shop: confirming the purchase.", 25);
               break;
            case 4:
               if (this.bjderaggywsykvvhajg() > 0) {
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, "Ender chest purchase confirmed.");
                  bduerghvnfxovuowvek.btewvctgzwuxdhjclwb(this);
                  this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.PLACING_ECHEST;
                  this.bhvrpsougwlodkjwdup = 0;
               } else if (this.bhvrpsougwlodkjwdup > 100) {
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, "Purchase timed out.");
                  bduerghvnfxovuowvek.btewvctgzwuxdhjclwb(this);
                  this.bxbgjzkthtxdwvqsnan = 0;
                  this.bhvrpsougwlodkjwdup = 0;
               }
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_310 var1, String var2, String var3, int var4) {
      if (var1.field_1755 != null && var1.field_1755.method_25440().getString().toUpperCase(Locale.ROOT).contains(var2)) {
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, var3);
         bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(this, var1.field_1724.field_7512.field_7763, var4, 0, var1.field_1724);
         this.bxbgjzkthtxdwvqsnan++;
         this.bhvrpsougwlodkjwdup = 0;
      }
   }

   private void bnjcsecaoskfwygvasg() {
      class_310 var2 = class_310.method_1551();
      class_746 var3 = var2.field_1724;
      this.bhvrpsougwlodkjwdup++;
      if (this.bhvrpsougwlodkjwdup >= 10) {
         int var4 = -1;

         for (int var1 = 0; var1 < 9; var1++) {
            if (var3.method_31548().method_5438(var1).method_7909() == class_2246.field_10443.method_8389()) {
               var4 = var1;
               break;
            }
         }

         if (var4 == -1) {
            for (int var12 = 9; var12 < 36; var12++) {
               if (var3.method_31548().method_5438(var12).method_7909() == class_2246.field_10443.method_8389()) {
                  bduerghvnfxovuowvek.btewvctgzwuxdhjclwb(this);
                  bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(this, var3.field_7498.field_7763, var12, 0, bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.SWAP, var3);
                  this.bhvrpsougwlodkjwdup = 0;
                  return;
               }
            }

            this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.BUYING_ECHEST;
            this.bxbgjzkthtxdwvqsnan = 0;
         } else {
            bduerghvnfxovuowvek.bfxqezogxjgsojjjzvw(this, var4);
            class_2338 var5 = var3.method_24515();
            class_2338 var6 = null;

            for (class_2350 var10 : class_2350.values()) {
               class_2338 var11;
               if (var10 != class_2350.field_11036
                  && var10 != class_2350.field_11033
                  && var2.field_1687.method_8320(var11 = var5.method_10093(var10)).method_45474()
                  && !var2.field_1687.method_8320(var11.method_10074()).method_26215()) {
                  var6 = var11;
                  break;
               }
            }

            if (var6 == null) {
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, "No place to put the ender chest was found.");
               this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.FINAL_EXIT;
               this.bhqbiejbhbqgjufwdqs = 0;
            } else {
               class_2338 var13 = var6.method_10074();
               bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
                  this, class_1268.field_5808, new class_3965(class_243.method_24953(var13).method_1031(0.0, 0.5, 0.0), class_2350.field_11036, var13, false)
               );
               var3.method_6104(class_1268.field_5808);
               this.bwevzlnikoxgaortros = var6;
               this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.GOING_TO_CHEST;
            }
         }
      }
   }

   private int bjderaggywsykvvhajg() {
      return bkctflqpmnptkckehdv(class_2246.field_10443);
   }

   private void btwockaufchpbzjhfrp() {
      class_310 var1 = class_310.method_1551();
      if (this.bhqbiejbhbqgjufwdqs < 15) {
         this.bhqbiejbhbqgjufwdqs++;
      } else if (!(var1.field_1724.field_7512 instanceof class_1707 var3)) {
         this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.OPENING_CHEST;
         this.blcnrnbnrcazchcrytv = 0;
      } else {
         int var4 = var3.field_7761.size() - 36;
         boolean var5 = false;

         for (int var6 = 0; var6 < var4; var6++) {
            class_1799 var7 = var3.method_7611(var6).method_7677();
            if (var7.method_7960() || var7.method_7909() == class_2246.field_10260.method_8389() && var7.method_7947() < var7.method_7914()) {
               var5 = true;
               break;
            }
         }

         boolean var9 = false;

         for (int var10 = 0; var10 < 36; var10++) {
            int var8 = var4 + var10;
            if (var3.method_7611(var8).method_7677().method_7909() == class_2246.field_10260.method_8389()) {
               if (!var5) {
                  this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.FINAL_EXIT;
                  this.bhqbiejbhbqgjufwdqs = 0;
                  return;
               }

               bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(this, var3.field_7763, var8, 0, bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.QUICK_MOVE, var1.field_1724);
               var9 = true;
               break;
            }
         }

         if (!var9) {
            bduerghvnfxovuowvek.btewvctgzwuxdhjclwb(this);
            if (this.bkctflqpmnptkckehdv(class_2246.field_10260, 16) != null) {
               this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.WORKING;
            } else {
               this.bpiphedjpqogcchkhbk = btewvctgzwuxdhjclwb.bkctflqpmnptkckehdv.FINAL_EXIT;
               this.bhqbiejbhbqgjufwdqs = 0;
            }
         }
      }
   }

   private void bcbazzibbyehjggodax() {
      class_310 var1 = class_310.method_1551();
      if (this.bhqbiejbhbqgjufwdqs == 0) {
         int var2 = this.bajokeoqjahhbsxurqe();
         boolean var3 = var2 > 0;
         this.bkctflqpmnptkckehdv(
            var3 ? "⚠️ Spawners remain in inventory" : "✅ Task completed",
            var3
               ? "Some spawners are still in your inventory. Disconnecting in two seconds."
               : "The collection sequence has ended. Disconnecting in two seconds.",
            var3 ? 16705372 : 5763719,
            com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               "\ud83c\udf92 Remaining in inventory", var2 + " spawners", true
            ),
            com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               "\ud83d\udeaa Next step", "Disconnect from server", true
            )
         );
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, "Deposit finished; waiting two seconds before disconnecting.");
      }

      this.biqfthtworrceqtofua();
      this.bhchzcpptyvoksmewkr(false);
      this.bhqbiejbhbqgjufwdqs++;
      if (this.bhqbiejbhbqgjufwdqs > 40) {
         if (var1.method_1562() != null && var1.method_1562().method_48296().method_10758()) {
            bgwhwihbukxgcmfkmlw.bxmfywrhvajwuvhcljx();
            bduerghvnfxovuowvek.brtrqdjaojhkiehriqq(this, class_2561.method_43470("[SpawnerProtect] Deposit workflow completed."));
         }

         this.bzrspmuxkuhgbdloskz();
         this.blyosljivckuietwish();
      }
   }

   @SafeVarargs
   private void bkctflqpmnptkckehdv(String var1, String var2, int var3, Map<String, Object>... var4) {
      class_310 var5 = class_310.method_1551();
      if (!this.blbcgyapiuyhvtglila.bftnhtyrririhlmzfns().isBlank() && var5.field_1724 != null && var5.field_1687 != null) {
         ArrayList var6 = new ArrayList(Arrays.asList(var4));
         var6.add(
            com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               "\ud83d\udc64 Account", "`" + var5.field_1724.method_5477().getString() + "`", true
            )
         );
         var6.add(
            com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               "\ud83c\udf0d Dimension", "`" + var5.field_1687.method_27983().method_29177() + "`", true
            )
         );
         var6.add(
            com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               "\ud83d\udccd Your location", benumylyzzmtucdkghr(var5.field_1724.method_24515()), false
            )
         );
         com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.btktsyzjpevueiiqpxe(
            this.blbcgyapiuyhvtglila.bftnhtyrririhlmzfns(),
            com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var1, var2, var3, var6, Instant.now())
         );
      }
   }

   private static String benumylyzzmtucdkghr(class_2338 var0) {
      return "`X: " + var0.method_10263() + "  Y: " + var0.method_10264() + "  Z: " + var0.method_10260() + "`";
   }

   private void bhchzcpptyvoksmewkr(boolean var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null) {
         var2.field_1724.method_5660(var1);
      }

      bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
         this, var2.field_1690.field_1832, var1, com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.MOVEMENT
      );
   }

   private boolean bryrhwnrjyciyljqfqb() {
      class_746 var1 = class_310.method_1551().field_1724;
      return var1 != null && Math.abs(var1.method_23317()) < 100.0 && Math.abs(var1.method_23321()) < 100.0;
   }

   private boolean botfyukitwjxupepajb(String var1) {
      return Arrays.stream(this.beltflavnudoajtbhym.bftnhtyrririhlmzfns().split("[,;\\s]+")).anyMatch(var1x -> var1x.equalsIgnoreCase(var1));
   }

   private class_2338 bkctflqpmnptkckehdv(class_2248 var1, int var2) {
      class_310 var3 = class_310.method_1551();
      class_2338 var4 = var3.field_1724.method_24515();
      class_2338 var5 = null;
      double var6 = Double.MAX_VALUE;

      for (int var8 = -var2; var8 <= var2; var8++) {
         for (int var9 = -var2; var9 <= var2; var9++) {
            for (int var10 = -var2; var10 <= var2; var10++) {
               class_2338 var13 = var4.method_10069(var8, var9, var10);
               double var11;
               if (var3.field_1687.method_8320(var13).method_26204() == var1 && (var11 = var4.method_10262(var13)) < var6) {
                  var6 = var11;
                  var5 = var13;
               }
            }
         }
      }

      return var5;
   }

   private class_2338 benumylyzzmtucdkghr(class_2248 var1, int var2) {
      class_310 var3 = class_310.method_1551();
      class_2338 var4 = var3.field_1724.method_24515();
      ArrayList var5 = new ArrayList();
      double var6 = var2 * var2;

      for (int var8 = -var2; var8 <= var2; var8++) {
         for (int var9 = -var2; var9 <= var2; var9++) {
            for (int var10 = -var2; var10 <= var2; var10++) {
               class_2338 var11 = var4.method_10069(var8, var9, var10);
               if (var4.method_10262(var11) <= var6 && var3.field_1687.method_8320(var11).method_26204() == var1) {
                  var5.add(var11);
               }
            }
         }
      }

      return var5.isEmpty() ? null : (class_2338)var5.get(new Random().nextInt(var5.size()));
   }

   private int bajokeoqjahhbsxurqe() {
      return bkctflqpmnptkckehdv(class_2246.field_10260);
   }

   private static int bkctflqpmnptkckehdv(class_2248 var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         class_1799 var4 = var1.method_31548().method_5438(var3);
         if (var4.method_7909() == var0.method_8389()) {
            var2 += var4.method_7947();
         }
      }

      return var2;
   }

   private class_1542 bjabjsvpifxsuivbkzq() {
      class_310 var1 = class_310.method_1551();
      class_1542 var2 = null;
      float var3 = Float.MAX_VALUE;

      for (class_1297 var5 : var1.field_1687.method_18112()) {
         float var6;
         class_1542 var7;
         if (var5 instanceof class_1542
            && (var7 = (class_1542)var5).method_6983().method_7909() == class_2246.field_10260.method_8389()
            && !((var6 = var1.field_1724.method_5739(var7)) >= 16.0F)
            && !var7.method_6977()
            && var6 < var3) {
            var3 = var6;
            var2 = var7;
         }
      }

      return var2;
   }

   private void bdzzsdelnrxpmwxmmmu() {
      class_310 var1 = class_310.method_1551();
      bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
         this, var1.field_1690.field_1886, false, com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.ATTACK
      );
      if (this.blnkycjhotsdbmeggss() && var1.field_1724 != null && var1.field_1761 != null) {
         com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr(
            this, com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.ATTACK, var1.field_1761::method_2925
         );
      }

      this.brijjijposylgrxkiut = 0;
   }

   private void biqfthtworrceqtofua() {
      this.bdzzsdelnrxpmwxmmmu();
      bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
         this,
         class_310.method_1551().field_1690.field_1894,
         false,
         com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.MOVEMENT
      );
   }

   @Environment(EnvType.CLIENT)
   private static enum bkctflqpmnptkckehdv {
      WAITING_FOR_STRANGER,
      WORKING,
      GOING_TO_CHEST,
      OPENING_CHEST,
      DEPOSITING_ITEMS,
      FINAL_EXIT,
      BUYING_ECHEST,
      PLACING_ECHEST;
   }
}
