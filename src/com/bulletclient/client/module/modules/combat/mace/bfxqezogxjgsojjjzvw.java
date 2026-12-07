package com.bulletclient.client.module.modules.combat.mace;

import com.bulletclient.client.util.bdbvqfgrrnlykvtdejv;
import com.bulletclient.client.util.bixdjmcqmjqfaeqceiz;
import com.bulletclient.client.util.budzcmqzxpmvwvnqgqv;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.class_11908;
import net.minecraft.class_304;
import net.minecraft.class_3675;
import net.minecraft.class_304.class_11900;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public final class bfxqezogxjgsojjjzvw extends bhchzcpptyvoksmewkr {
   private static bfxqezogxjgsojjjzvw bdmvlkuaybqwxhljlfh;
   private static class_304 bplpkxnxwaowkpwbnqc;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bimhxonkrjpsmorvahi = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Activation", "Hold", "Click", "Hold")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmwjfrerafcgemqttld = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Air", true)
   );
   private final bwggljqxrjtwdzgzmrt brqwhwflapurmhckono = new bwggljqxrjtwdzgzmrt();
   private boolean bpnystiyjptmefxsrfg;
   private boolean bihehzpzewrltsyqgip;

   public bfxqezogxjgsojjjzvw() {
      super(
         "Lunge Swap",
         "LungeSwap",
         "Hold the Action Key to lunge swap. Change the Action Key or choose Click in the module settings. Keep a Lunge spear in the hotbar."
      );
      bdmvlkuaybqwxhljlfh = this;
   }

   public static void bsjygvjffimfursajzt() {
      bplpkxnxwaowkpwbnqc = KeyBindingHelper.registerKeyBinding(new class_304("key.bulletclient.lunge_swap", -1, class_11900.field_62558));
   }

   public static bfxqezogxjgsojjjzvw botveuuasytuxfjhbuf() {
      return bdmvlkuaybqwxhljlfh;
   }

   public boolean bhhtlwtwkeuklpczgam() {
      return this.bmwjfrerafcgemqttld.bmwcsftxhkayxvxszyk();
   }

   @Override
   public boolean bskzrjfcvtzugwlbewp() {
      return false;
   }

   public boolean bdrebluevybfffespqj() {
      return bplpkxnxwaowkpwbnqc == null || bplpkxnxwaowkpwbnqc.method_1415();
   }

   public String budssjecsqamqsqczhh() {
      if (!this.bdrebluevybfffespqj()) {
         return bplpkxnxwaowkpwbnqc.method_16007().getString();
      } else {
         return this.bimhxonkrjpsmorvahi.bzasaihdbjxonxhsoky("Hold") ? "Left Click" : "Attack";
      }
   }

   public boolean bckkgzckssokflycpoy(int var1) {
      if (this.bdrebluevybfffespqj()) {
         return false;
      } else {
         class_306 var2 = KeyBindingHelper.getBoundKeyOf(bplpkxnxwaowkpwbnqc);

         return switch (var2.method_1442()) {
            case field_1668 -> var1 == var2.method_1444();
            case field_1672 -> var1 == bdbvqfgrrnlykvtdejv.bnjcsecaoskfwygvasg(var2.method_1444());
            default -> false;
         };
      }
   }

   public void bnajuncdednwkyrwmey(int var1) {
      class_306 var2;
      if (var1 == bdbvqfgrrnlykvtdejv.bnjcsecaoskfwygvasg(0)) {
         var2 = class_3675.field_16237;
      } else if (bdbvqfgrrnlykvtdejv.bjderaggywsykvvhajg(var1)) {
         var2 = class_307.field_1672.method_1447(bdbvqfgrrnlykvtdejv.btwockaufchpbzjhfrp(var1));
      } else {
         var2 = class_307.field_1668.method_1447(var1);
      }

      this.bpnystiyjptmefxsrfg = false;
      this.bihehzpzewrltsyqgip = false;

      while (bplpkxnxwaowkpwbnqc.method_1436()) {
      }

      bplpkxnxwaowkpwbnqc.method_23481(false);
      bplpkxnxwaowkpwbnqc.method_1422(var2);
      class_304.method_1426();
      this.bxlmatrogqhhngijwkl.field_1690.method_1640();
   }

   public void bkctflqpmnptkckehdv(class_11908 var1) {
      if (this.blnkycjhotsdbmeggss() && !this.bdrebluevybfffespqj() && bplpkxnxwaowkpwbnqc.method_1417(var1)) {
         this.bihehzpzewrltsyqgip = true;
      }
   }

   public void bwynslzddyzdxspldtl() {
      this.bpnystiyjptmefxsrfg = false;
      boolean var1 = this.bihehzpzewrltsyqgip;
      this.bihehzpzewrltsyqgip = false;
      if (!this.bdrebluevybfffespqj()) {
         boolean var2 = false;

         while (bplpkxnxwaowkpwbnqc.method_1436()) {
            var2 = true;
         }

         this.bpnystiyjptmefxsrfg = var2 && (var1 || KeyBindingHelper.getBoundKeyOf(bplpkxnxwaowkpwbnqc).method_1442() == class_307.field_1672);
      }
   }

   public boolean bpxzxyryyxvwvqnsrqz() {
      if (bixdjmcqmjqfaeqceiz.owned()) {
         return false;
      } else if (!this.blnkycjhotsdbmeggss()
         || this.bxlmatrogqhhngijwkl.field_1724 == null
         || this.bxlmatrogqhhngijwkl.field_1687 == null
         || this.bxlmatrogqhhngijwkl.field_1755 != null
         || !this.bxlmatrogqhhngijwkl.method_1569()) {
         return false;
      } else if (!this.bdrebluevybfffespqj()) {
         return this.bimhxonkrjpsmorvahi.bzasaihdbjxonxhsoky("Hold") ? budzcmqzxpmvwvnqgqv.bssjifcbliuubueddkh(bplpkxnxwaowkpwbnqc) : this.bpnystiyjptmefxsrfg;
      } else {
         return !this.bimhxonkrjpsmorvahi.bzasaihdbjxonxhsoky("Hold")
            ? false
            : GLFW.glfwGetMouseButton(this.bxlmatrogqhhngijwkl.method_22683().method_4490(), 0) == 1;
      }
   }

   public boolean bzszyxyyfxuuqsfgisx() {
      if (this.bpxzxyryyxvwvqnsrqz()
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
         && !this.brqwhwflapurmhckono.btaomodwytqnozbssan(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687)) {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         if (var1 != null && var1.blnkycjhotsdbmeggss()) {
            this.brqwhwflapurmhckono.bowcxqfcmiqxuqqpbbc(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687);

            boolean var2;
            try {
               var2 = var1.btllzxrhzhtszfurptc();
            } finally {
               this.bpnystiyjptmefxsrfg = false;
            }

            return var2;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
