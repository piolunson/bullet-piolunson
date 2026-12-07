package com.bulletclient.client.compat.anubis.module.impl.misc;

import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1268;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_4174;
import net.minecraft.class_746;
import net.minecraft.class_9334;

@Environment(EnvType.CLIENT)
public final class bsxubcxqdnuuobulofm extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final Set<class_1792> bimcyupcecvifdwopoe = Set.of(
      class_1802.field_8511,
      class_1802.field_8680,
      class_1802.field_8635,
      class_1802.field_8323,
      class_1802.field_8726,
      class_1802.field_8233,
      class_1802.field_8766,
      class_1802.field_8367
   );
   private static final int bkpefkmgeeakteiscpn = -1;
   private static final int bfmmcptfbfkaemjtwgv = -2;
   private static final float bqikluekyxlqqoxjaiv = 100.0F;
   private static bsxubcxqdnuuobulofm byokmorwprkulzrjlla;
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bsisfwgzvlaiiwmctph = this.bkctflqpmnptkckehdv(
      "hunger", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Hunger", 16.0F, 0.0F, 20.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn blhuiluxpedcmglolmq = this.bkctflqpmnptkckehdv(
      "food-type", new com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn("Food", "Any", "Any", "Golden Apples")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz buksvanaaozleohecoc = this.bkctflqpmnptkckehdv(
      "health", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Health", 10.0F, 0.0F, 20.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.util.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv btiyqnifuxqhiqzrzja = new com.bulletclient.client.compat.anubis.util.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
      this
   );
   private boolean bpbmvyjjasllmwxqosu;
   private final com.bulletclient.client.compat.anubis.util.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr brqbikeliilxwbssqfw = new com.bulletclient.client.compat.anubis.util.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr(
      this
   );

   public bsxubcxqdnuuobulofm() {
      super(
         "auto-eat",
         "Auto Eat",
         "Eats hotbar or offhand food once hunger or health drops too low.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bndngovepvzafusnezu
      );
      byokmorwprkulzrjlla = this;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      class_310 var1 = class_310.method_1551();
      this.bxncoqjatpdqxpxgouc(var1);
      this.btiyqnifuxqhiqzrzja.benumylyzzmtucdkghr(var1, true);
   }

   public static boolean bcuesxoifukoikdxaqm() {
      bsxubcxqdnuuobulofm var0 = byokmorwprkulzrjlla;
      return com.bulletclient.client.compat.anubis.util.bsxubcxqdnuuobulofm.bygchxdgjprclvmnxil()
         || var0 != null && var0.blnkycjhotsdbmeggss() && var0.bpbmvyjjasllmwxqosu;
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bpbmvyjjasllmwxqosu = false;
      this.brqbikeliilxwbssqfw.bqvdvpmbaqjnapcphxm(class_310.method_1551());
      this.btiyqnifuxqhiqzrzja.brdgezmvynkdlztcttg();
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm(
      priority = com.bulletclient.client.compat.anubis.event.bqvfnbleutdmpguxhqn.HIGH
   )
   public void onTick(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya var1) {
      class_310 var2 = class_310.method_1551();
      this.bupjcdexpmkvgzzrtxp(var2);
      if (!this.bpbmvyjjasllmwxqosu) {
         this.btiyqnifuxqhiqzrzja.bkctflqpmnptkckehdv(var2, true);
      }
   }

   private void bupjcdexpmkvgzzrtxp(class_310 var1) {
      if (com.bulletclient.client.compat.anubis.util.bsxubcxqdnuuobulofm.bofhgapduicxdmdbfro()) {
         this.bcebykedvxwksxbvczp();
      } else {
         class_746 var2 = var1.field_1724;
         if (var2 != null
            && var1.field_1687 != null
            && var1.field_1761 != null
            && var1.field_1755 == null
            && !com.bulletclient.client.compat.anubis.util.bsxubcxqdnuuobulofm.brswtwdswihnxfbljbn()) {
            if (var2.method_6115() && var2.method_6030().method_57826(class_9334.field_50075)) {
               if (this.bpbmvyjjasllmwxqosu && !this.brqbikeliilxwbssqfw.brdmrfeixepxqautxdi(var1)) {
                  this.bxncoqjatpdqxpxgouc(var1);
               }
            } else if (!this.bsxubcxqdnuuobulofm(var2)) {
               this.bxncoqjatpdqxpxgouc(var1);
            } else {
               int var3 = this.bgwhwihbukxgcmfkmlw(var2);
               if (var3 == -1
                  || com.bulletclient.client.compat.anubis.util.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm(var2)
                  || !com.bulletclient.client.compat.anubis.util.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm(var1, var2)) {
                  this.bxncoqjatpdqxpxgouc(var1);
               } else if (com.bulletclient.client.compat.anubis.util.bsxubcxqdnuuobulofm.btktsyzjpevueiiqpxe(this)) {
                  this.bpbmvyjjasllmwxqosu = true;
               } else {
                  boolean[] var4 = new boolean[]{false};
                  boolean var5 = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr(
                     this, com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.USE, () -> {
                        if (!com.bulletclient.client.compat.anubis.util.bsxubcxqdnuuobulofm.bofhgapduicxdmdbfro()) {
                           if (this.brqbikeliilxwbssqfw.brdmrfeixepxqautxdi(var1)) {
                              if (var3 == -2) {
                                 var1.field_1761.method_2919(var2, class_1268.field_5810);
                              } else if (!this.btiyqnifuxqhiqzrzja.benumylyzzmtucdkghr(var2, var3)) {
                                 this.brqbikeliilxwbssqfw.bqvdvpmbaqjnapcphxm(var1);
                                 return;
                              }

                              this.bpbmvyjjasllmwxqosu = true;
                              com.bulletclient.client.compat.anubis.util.bsxubcxqdnuuobulofm.bzujzkwqutjsgvveokp(var1);
                              var4[0] = true;
                           }
                        }
                     }
                  );
                  if (!var5 || !var4[0]) {
                     this.bxncoqjatpdqxpxgouc(var1);
                  }
               }
            }
         } else {
            this.bxncoqjatpdqxpxgouc(var1);
         }
      }
   }

   private boolean bvvjsfohvxmiundfxqx(class_746 var1) {
      return var1.method_7344().method_7586() <= this.bsisfwgzvlaiiwmctph.bgchnprwtirmjdwzuhn();
   }

   private boolean bsxubcxqdnuuobulofm(class_746 var1) {
      boolean var2 = this.buksvanaaozleohecoc.bgchnprwtirmjdwzuhn() > 0 && var1.method_6032() <= this.buksvanaaozleohecoc.bgchnprwtirmjdwzuhn();
      return this.bvvjsfohvxmiundfxqx(var1) || var2;
   }

   private int bgwhwihbukxgcmfkmlw(class_746 var1) {
      boolean var2 = !this.bvvjsfohvxmiundfxqx(var1);
      class_1661 var3 = var1.method_31548();
      int var4 = -1;
      float var5 = -1.0F;

      for (int var6 = 0; var6 < 9; var6++) {
         class_4174 var8 = this.bkctflqpmnptkckehdv(var1, var3.method_5438(var6));
         float var7;
         if (var8 != null && (var7 = bkctflqpmnptkckehdv(var8, var2)) > var5) {
            var5 = var7;
            var4 = var6;
         }
      }

      class_4174 var9 = this.bkctflqpmnptkckehdv(var1, var1.method_6079());
      if (var9 != null && bkctflqpmnptkckehdv(var9, var2) > var5) {
         var4 = -2;
      }

      return var4;
   }

   private static float bkctflqpmnptkckehdv(class_4174 var0, boolean var1) {
      float var2 = var0.comp_2491() + var0.comp_2492();
      return var1 && var0.comp_2493() ? var2 + 100.0F : var2;
   }

   private class_4174 bkctflqpmnptkckehdv(class_746 var1, class_1799 var2) {
      return "Golden Apples".equals(this.blhuiluxpedcmglolmq.bftnhtyrririhlmzfns())
            && !var2.method_31574(class_1802.field_8463)
            && !var2.method_31574(class_1802.field_8367)
         ? null
         : benumylyzzmtucdkghr(var1, var2);
   }

   private static class_4174 benumylyzzmtucdkghr(class_746 var0, class_1799 var1) {
      if (!var1.method_7960() && !bimcyupcecvifdwopoe.contains(var1.method_7909()) && !var0.method_7357().method_7904(var1)) {
         class_4174 var2 = (class_4174)var1.method_58694(class_9334.field_50075);
         return var2 != null && var0.method_7332(var2.comp_2493()) ? var2 : null;
      } else {
         return null;
      }
   }

   private void bxncoqjatpdqxpxgouc(class_310 var1) {
      if (this.bpbmvyjjasllmwxqosu) {
         this.bpbmvyjjasllmwxqosu = false;
         this.brqbikeliilxwbssqfw.bqvdvpmbaqjnapcphxm(var1);
      }
   }
}
