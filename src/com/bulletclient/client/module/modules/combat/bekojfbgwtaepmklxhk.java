package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.MultiPlayerGameModeAccessor;
import net.minecraft.class_10590;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_746;
import net.minecraft.class_9334;

public class bekojfbgwtaepmklxhk extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bekojfbgwtaepmklxhk bvpaymhhavegbsxfwyq;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btiyppozkwkwsymgsvn = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Players", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcxuiahmmpbyebhpjwl = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Swap Back", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bngnjwoyjpcqqkufymi = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Back Delay", 0.0, 0.0, 5.0, true)
   );
   private int breaobwkbkatzyiagkb = -1;
   private int bzyagshizlzjlfwqpby = -1;
   private int bobkvzzyhqobtygjdzm = -1;
   private int bzkmozpariqenfmwulk = 0;
   private boolean bvebcjrphvedoxyismv = false;

   public bekojfbgwtaepmklxhk() {
      super(
         "ShieldBreak",
         "Swaps to an axe on the attack tick when the target raises a shield",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      bvpaymhhavegbsxfwyq = this;
   }

   public static bekojfbgwtaepmklxhk bnpluqpuobyambntrdz() {
      return bvpaymhhavegbsxfwyq;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.breaobwkbkatzyiagkb = -1;
      this.bzyagshizlzjlfwqpby = -1;
      this.bobkvzzyhqobtygjdzm = -1;
      this.bzkmozpariqenfmwulk = 0;
      this.bvebcjrphvedoxyismv = false;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.restore();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
         if (this.bvebcjrphvedoxyismv) {
            this.bvebcjrphvedoxyismv = false;
            this.bckiukythwjhnbwpjoh();
         }

         if (this.bobkvzzyhqobtygjdzm >= 0 && this.bzkmozpariqenfmwulk == 0 && this.bcxuiahmmpbyebhpjwl.bmwcsftxhkayxvxszyk()) {
            this.restore();
         }

         if (this.bzkmozpariqenfmwulk > 0 && --this.bzkmozpariqenfmwulk == 0) {
            this.restore();
         }

         this.breaobwkbkatzyiagkb = bygcbzhhqfasvdhrspw(this.bxlmatrogqhhngijwkl.field_1724);
      }
   }

   public void borvalxlozrjhuuxjgq(class_1297 var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bobkvzzyhqobtygjdzm < 0) {
         if (!biwzzcptwarlwsbpttu.bgsmzwijcvevbsosoiu()) {
            if (this.breaobwkbkatzyiagkb >= 0) {
               if (!this.btiyppozkwkwsymgsvn.bmwcsftxhkayxvxszyk() || var1 instanceof class_1657) {
                  if (btaykxshdwqketntxcm(var1)) {
                     this.bxwubizsxerxvvgyccx(this.breaobwkbkatzyiagkb);
                  }
               }
            }
         }
      }
   }

   public void bxgvbciobrmehilaocd() {
      if (this.bobkvzzyhqobtygjdzm >= 0) {
         if (!this.bcxuiahmmpbyebhpjwl.bmwcsftxhkayxvxszyk()) {
            this.bobkvzzyhqobtygjdzm = -1;
            this.bzyagshizlzjlfwqpby = -1;
         } else {
            int var1 = this.bngnjwoyjpcqqkufymi.bgchnprwtirmjdwzuhn();
            if (var1 <= 0) {
               this.buksvanaaozleohecoc();
            } else {
               this.bzkmozpariqenfmwulk = var1;
            }
         }
      }
   }

   private static boolean btaykxshdwqketntxcm(class_1297 var0) {
      if (var0 instanceof class_1309 var1) {
         return var1.method_6039() ? true : var1.method_6115() && var1.method_6030().method_58694(class_9334.field_56396) != null;
      } else {
         return false;
      }
   }

   private static int bygcbzhhqfasvdhrspw(class_746 var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         class_10590 var2 = (class_10590)var0.method_31548().method_5438(var1).method_58694(class_9334.field_55878);
         if (var2 != null && var2.comp_3602() > 0.0F) {
            return var1;
         }
      }

      return -1;
   }

   private void bxwubizsxerxvvgyccx(int var1) {
      int var2 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
      if (var2 != var1) {
         this.bzyagshizlzjlfwqpby = var2;
         this.bobkvzzyhqobtygjdzm = var1;
         this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var1);
         this.bckiukythwjhnbwpjoh();
      }
   }

   private void restore() {
      if (this.bobkvzzyhqobtygjdzm >= 0 && this.bzyagshizlzjlfwqpby >= 0 && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(this.bzyagshizlzjlfwqpby);
         this.bckiukythwjhnbwpjoh();
      }

      this.bobkvzzyhqobtygjdzm = -1;
      this.bzyagshizlzjlfwqpby = -1;
      this.bzkmozpariqenfmwulk = 0;
   }

   private void buksvanaaozleohecoc() {
      if (this.bobkvzzyhqobtygjdzm >= 0 && this.bzyagshizlzjlfwqpby >= 0 && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(this.bzyagshizlzjlfwqpby);
         this.bvebcjrphvedoxyismv = true;
      }

      this.bobkvzzyhqobtygjdzm = -1;
      this.bzyagshizlzjlfwqpby = -1;
      this.bzkmozpariqenfmwulk = 0;
   }

   private void bckiukythwjhnbwpjoh() {
      if (this.bxlmatrogqhhngijwkl.field_1761 != null) {
         ((MultiPlayerGameModeAccessor)this.bxlmatrogqhhngijwkl.field_1761).bullet$ensureHasSentCarriedItem();
      }
   }
}
