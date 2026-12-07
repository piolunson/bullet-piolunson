package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.briqjsvflebwnawlima;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_634;

public final class bxncoqjatpdqxpxgouc extends com.bulletclient.client.util.cart.bvgzgwrclrwtmyyzdmz {
   private static bxncoqjatpdqxpxgouc bwihbchmyfltfkzzqij;
   private final com.bulletclient.client.util.cart.bvvjsfohvxmiundfxqx bcnknvaytbqbmwizvyy = this.add(
      new com.bulletclient.client.util.cart.bvvjsfohvxmiundfxqx("Single Cart Key")
   );
   private final com.bulletclient.client.util.cart.bvvjsfohvxmiundfxqx bvfztgkyxseialpswnr = this.add(
      new com.bulletclient.client.util.cart.bvvjsfohvxmiundfxqx("Double Cart Key")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btzykkftkjmqzckmnsm = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Place Rail", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bisvetxjbcvzcdywyxd = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Light Fire", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bobnzqdqzshqutpxquo = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Place Cover", false)
   );

   public bxncoqjatpdqxpxgouc() {
      super("CrossbowCart", "Place one or two TNT carts and ignite them with a loaded crossbow");
      bwihbchmyfltfkzzqij = this;
      this.bjtllsdzzkunwudexjh.bwbfwjpdzjbljkjxmxl();
   }

   public static bxncoqjatpdqxpxgouc bkrzsxcayzhjejoyebv() {
      return bwihbchmyfltfkzzqij;
   }

   public static boolean bubxsitratdojyuppqh() {
      return false;
   }

   public boolean bxgooclidzwohpzvqfu(int var1) {
      return this.bcnknvaytbqbmwizvyy.bbwrtuxlrckdvsnvxoq(var1) || this.bvfztgkyxseialpswnr.bbwrtuxlrckdvsnvxoq(var1);
   }

   public boolean bqfdzjdbqrgtldncdbv(int var1) {
      int var2 = this.bcnknvaytbqbmwizvyy.bbwrtuxlrckdvsnvxoq(var1) ? 1 : (this.bvfztgkyxseialpswnr.bbwrtuxlrckdvsnvxoq(var1) ? 2 : 0);
      if (var2 != 0 && (this.blnkycjhotsdbmeggss() || this.bzasaihdbjxonxhsoky(var1))) {
         if (this.blinkfsiqasmzxsynbj()) {
            this.bcowusaehrwlnnsyvyr(var2);
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   protected void bwozmanekcobhsxrjcd() {
      this.bcowusaehrwlnnsyvyr(1);
   }

   private void bcowusaehrwlnnsyvyr(int var1) {
      if (!this.bpezdujbwnhatchftmy()) {
         if (this.bxlmatrogqhhngijwkl.field_1761.method_2923()
            || this.bxlmatrogqhhngijwkl.field_1724.method_6115()
            || briqjsvflebwnawlima.bwpafkljuwyhygpojzm()) {
            this.bdbogxrrtsmjzecmpcg("Finish the current action first");
         } else if (!this.bqvfnbleutdmpguxhqn(com.bulletclient.client.util.cart.bvgzgwrclrwtmyyzdmz::bxhalziuoxdqhqptgba)) {
            this.bdbogxrrtsmjzecmpcg("Load an arrow crossbow in your hotbar or offhand");
         } else {
            float var2 = this.bxlmatrogqhhngijwkl.field_1724.method_36454();
            float var3 = this.bxlmatrogqhhngijwkl.field_1724.method_36455();
            com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var4 = new com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(
               this.btzykkftkjmqzckmnsm.bmwcsftxhkayxvxszyk(), this.bisvetxjbcvzcdywyxd.bmwcsftxhkayxvxszyk(), this.bobnzqdqzshqutpxquo.bmwcsftxhkayxvxszyk()
            );
            com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var5 = com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(
               this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, class_243.method_1030(var3, var2), var4, this.bdalvgitgwzfoxvpswj()
            );
            if (var5 == null) {
               this.bnfiksxhvqhbkefhdec = "Check reachable ground, rail and fire supplies, and the firing path";
               this.bdbogxrrtsmjzecmpcg(this.bnfiksxhvqhbkefhdec);
            } else if (!this.bkctflqpmnptkckehdv(var5, var1, var4, 40)) {
               this.bdbogxrrtsmjzecmpcg(this.bnfiksxhvqhbkefhdec);
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_634 var0, class_2338 var1, class_2680 var2) {
   }
}
