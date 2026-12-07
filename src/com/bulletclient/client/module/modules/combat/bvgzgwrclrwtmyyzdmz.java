package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.briqjsvflebwnawlima;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;

public final class bvgzgwrclrwtmyyzdmz extends com.bulletclient.client.util.cart.bvgzgwrclrwtmyyzdmz {
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwpzaajgnqesrugkjnc = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Protection", false)
   );
   private class_243 bcgfzzunmhvhwswzeod;

   public bvgzgwrclrwtmyyzdmz() {
      super("AutoCartCombo", "Place and ignite a TNT cart on reachable ground ahead");
      this.bjtllsdzzkunwudexjh.bwbfwjpdzjbljkjxmxl();
   }

   @Override
   protected void bwozmanekcobhsxrjcd() {
      if (this.bkcfwufbsqqnrzzxtod() && !this.bpezdujbwnhatchftmy()) {
         if (!briqjsvflebwnawlima.bwpafkljuwyhygpojzm()
            && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
            && !this.bxlmatrogqhhngijwkl.field_1761.method_2923()) {
            class_243 var1 = class_243.method_1030(0.0F, this.bxlmatrogqhhngijwkl.field_1724.method_36454());
            if (this.bxlmatrogqhhngijwkl.field_1765 == null
               || this.bxlmatrogqhhngijwkl.field_1765.method_17783() == class_240.field_1331
               || !com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, var1)) {
               this.bdbogxrrtsmjzecmpcg("Aim level or down at open ground ahead.");
            } else if (!this.bqvfnbleutdmpguxhqn(var0 -> var0.method_31574(class_1802.field_8069))) {
               this.bdbogxrrtsmjzecmpcg("Put a TNT minecart in your hotbar or offhand.");
            } else {
               boolean var2 = this.bqvfnbleutdmpguxhqn(com.bulletclient.client.util.cart.bvgzgwrclrwtmyyzdmz::bxhalziuoxdqhqptgba);
               boolean var3 = this.bqvfnbleutdmpguxhqn(
                  var1x -> this.blklinadntqrwjehngz(var1x) && !this.bxlmatrogqhhngijwkl.field_1724.method_18808(var1x).method_7960()
               );
               if (!var2 && !var3) {
                  this.bdbogxrrtsmjzecmpcg("Load an arrow crossbow, or put a Flame bow in your hotbar and carry an arrow.");
               } else {
                  com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var4 = com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(
                     this.bxlmatrogqhhngijwkl.field_1687,
                     this.bxlmatrogqhhngijwkl.field_1724,
                     this.bxlmatrogqhhngijwkl.field_1765,
                     var1,
                     var2,
                     var3,
                     this.bdalvgitgwzfoxvpswj()
                  );
                  if (var4 == null) {
                     this.bdbogxrrtsmjzecmpcg("No reachable rail and firing path ahead.");
                  } else {
                     this.bcgfzzunmhvhwswzeod = var1;
                     if (!this.bkctflqpmnptkckehdv(
                        var4,
                        1,
                        new com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(
                           true, true, this.bwpzaajgnqesrugkjnc.bmwcsftxhkayxvxszyk()
                        ),
                        60
                     )) {
                        this.bcgfzzunmhvhwswzeod = null;
                        this.bdbogxrrtsmjzecmpcg(this.bnfiksxhvqhbkefhdec);
                     }
                  }
               }
            }
         } else {
            this.bdbogxrrtsmjzecmpcg("Finish the current action first.");
         }
      }
   }

   @Override
   protected boolean biuyzvqcpwormjupytx() {
      return true;
   }

   @Override
   protected boolean brjvfagaimjddilxalu() {
      return com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bcgfzzunmhvhwswzeod);
   }

   @Override
   protected boolean bdyoawrbljahdmcyqqi(class_243 var1) {
      return this.brjvfagaimjddilxalu()
         && com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.benumylyzzmtucdkghr(this.bxlmatrogqhhngijwkl.field_1724, this.bcgfzzunmhvhwswzeod, var1);
   }

   @Override
   protected class_3965 bduerghvnfxovuowvek(class_2338 var1) {
      return com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(
         this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, var1, this.bcgfzzunmhvhwswzeod
      );
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      try {
         super.bucesqkqtpivjgfahau();
      } finally {
         this.bcgfzzunmhvhwswzeod = null;
      }
   }

   @Override
   protected void bzrotczpxiflmprrrph() {
      this.bcgfzzunmhvhwswzeod = null;
   }
}
