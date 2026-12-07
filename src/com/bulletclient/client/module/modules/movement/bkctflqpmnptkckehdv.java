package com.bulletclient.client.module.modules.movement;

import net.minecraft.class_243;

public class bkctflqpmnptkckehdv extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bkctflqpmnptkckehdv bztrxtxzpulbikirxrx;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bupvdxhyifmpftuzrio;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwfhqzoogyrijewjcat;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqmbivvlwwwmddexpbf;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bllyqorkuxlxvofuhsg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvislipuzfgrofhbfwg;
   private int bdrlrgqavodtfsonagk = 0;
   private class_243 bzlclhbmalspoiimbie = class_243.field_1353;

   public bkctflqpmnptkckehdv() {
      super(
         "CounterStrafe",
         "Counter-strafes knockback with real input (Grim-safe)",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MOVEMENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      bztrxtxzpulbikirxrx = this;
      this.bupvdxhyifmpftuzrio = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Ticks", 4.0, 1.0, 10.0, true));
      this.bwfhqzoogyrijewjcat = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Sprinting", true));
      this.bqmbivvlwwwmddexpbf = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Override Input", true));
      this.bllyqorkuxlxvofuhsg = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Chance", 85.0, 0.0, 100.0, true));
      this.bvislipuzfgrofhbfwg = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Random Ticks", true));
   }

   public static bkctflqpmnptkckehdv byqbyoewfqfaabljzxx() {
      return bztrxtxzpulbikirxrx;
   }

   public int bzmhdbtwyvzbosrrfgl() {
      return this.bupvdxhyifmpftuzrio.bgchnprwtirmjdwzuhn();
   }

   public int brkeabyhgtmrgayvcce() {
      return this.bdrlrgqavodtfsonagk;
   }

   public boolean bnoghhvhedgbvlilneq() {
      return this.bwfhqzoogyrijewjcat.bmwcsftxhkayxvxszyk();
   }

   public boolean bprodqujegfxjfivipv() {
      return this.bqmbivvlwwwmddexpbf.bmwcsftxhkayxvxszyk();
   }

   public class_243 bzizkooojmylridissy() {
      return this.bzlclhbmalspoiimbie;
   }

   public void benumylyzzmtucdkghr(class_243 var1, int var2) {
      if (!(Math.random() * 100.0 >= this.bllyqorkuxlxvofuhsg.bgchnprwtirmjdwzuhn())) {
         if (this.bvislipuzfgrofhbfwg.bmwcsftxhkayxvxszyk()) {
            var2 += (int)(Math.random() * 3.0) - 1;
         }

         this.bzlclhbmalspoiimbie = var1;
         this.bdrlrgqavodtfsonagk = Math.max(1, var2);
      }
   }

   public void bogmrbyuvvacfvohqxk() {
      if (this.bdrlrgqavodtfsonagk > 0) {
         this.bdrlrgqavodtfsonagk--;
      }

      if (this.bdrlrgqavodtfsonagk == 0) {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bdrlrgqavodtfsonagk = 0;
      this.bzlclhbmalspoiimbie = class_243.field_1353;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobwzwehhhdsnmvhjhg();
   }
}
