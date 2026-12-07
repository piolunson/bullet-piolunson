package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.util.bfbtcioyyxfaftizqqf;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_3966;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4597.class_4598;

public class btktsyzjpevueiiqpxe extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final int bmpmevudnoazrlwyxll = 40;
   private static final float bkhbxbiwrmgmwfzbrpx = 160.0F;
   private static final float boaqpegoysxgqcuvxpv = 220.0F;
   private static final float byoqkxoiryhbuddrpnu = 320.0F;
   private static final float bhgwvnsghvflywcwihn = 1500.0F;
   private static btktsyzjpevueiiqpxe bnwrecqhpfhctzchvxc;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bscomygzywiyfdpcvbg = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Halo", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjvcibqqaouwhyfzgyh = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Halo Rings", 6.0, 3.0, 12.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjbclndwmtadmspfsnf = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Halo Size", 0.75, 0.3, 2.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bavziibocvnbvsukywt = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Halo Alpha", 0.55, 0.0, 1.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjgpqjtekprvdguanhs = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Core", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcswrliryzxbktdqdnu = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Core Alpha", 0.85, 0.0, 1.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjbimrdqghkmasttyco = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Rim", true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bubgmwoyxzaaosidimo = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Rim Blend", "Additive", "Additive", "Solid")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpzfneiwomchmiycvkr = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Rim Alpha", 0.15, 0.0, 1.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdsqjnycnzvsqspnsjh = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Rim Size", 1.06, 1.0, 1.3, false, 0.01)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bualdsgdsqdheoapftm = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Halo Through Walls", true)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bwirbmwpwxikbitsrpi = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Halo Inner", 1.0F, 0.55F, 0.24F)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bvmmrqspjmtzdoxnpdj = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Halo Outer", 0.47F, 0.16F, 0.12F)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bunfeznbpjkvofxwhwm = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Core Color", 1.0F, 0.98F, 0.92F)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bxppkzuywiloogtkgnl = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Rim Color", 1.0F, 0.55F, 0.24F)
   );
   private class_1297 bwtmjyoodldjlwlvais;
   private long blewvxumglwfzkcwslm;
   private long bzxzlvumobqfkbfdzyt;

   public btktsyzjpevueiiqpxe() {
      super(
         "FireSpirit",
         "Burning white-hot silhouette and ember halo on the target",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bnwrecqhpfhctzchvxc = this;
   }

   public static btktsyzjpevueiiqpxe beumdmriyshdxgmwads() {
      return bnwrecqhpfhctzchvxc;
   }

   private void bdxassyuchaozibnlhb() {
      class_1309 var1 = this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var3
            && var3.method_17782() instanceof class_1309 var2
            && var2 != this.bxlmatrogqhhngijwkl.field_1724
            && var2.method_5805()
         ? var2
         : null;
      long var5 = System.currentTimeMillis();
      if (var1 != null) {
         if (var1 != this.bwtmjyoodldjlwlvais) {
            this.bwtmjyoodldjlwlvais = var1;
            this.blewvxumglwfzkcwslm = var5;
         }

         this.bzxzlvumobqfkbfdzyt = 0L;
      } else if (this.bwtmjyoodldjlwlvais != null && this.bzxzlvumobqfkbfdzyt == 0L) {
         this.bzxzlvumobqfkbfdzyt = var5;
      }

      if (this.bwtmjyoodldjlwlvais != null
         && (!this.bwtmjyoodldjlwlvais.method_5805() || this.bzxzlvumobqfkbfdzyt != 0L && (float)(var5 - this.bzxzlvumobqfkbfdzyt) > 220.0F)) {
         this.bwtmjyoodldjlwlvais = null;
         this.bzxzlvumobqfkbfdzyt = 0L;
      }
   }

   private float bbhjpqlmpyjjdlbcxud() {
      if (this.bwtmjyoodldjlwlvais == null) {
         return 0.0F;
      } else {
         long var1 = System.currentTimeMillis();
         float var3 = Math.min(1.0F, (float)(var1 - this.blewvxumglwfzkcwslm) / 160.0F);
         float var4 = this.bzxzlvumobqfkbfdzyt == 0L ? 1.0F : Math.max(0.0F, 1.0F - (float)(var1 - this.bzxzlvumobqfkbfdzyt) / 220.0F);
         return Math.max(0.0F, var3) * var4;
      }
   }

   private float flash() {
      long var1 = this.bwtmjyoodldjlwlvais == null ? 0L : brdmrfeixepxqautxdi.btewvctgzwuxdhjclwb(this.bwtmjyoodldjlwlvais.method_5667());
      if (var1 <= 0L) {
         return 0.0F;
      } else {
         float var3 = bfbtcioyyxfaftizqqf.bkctflqpmnptkckehdv(var1, 320.0F);
         if (var3 >= 1.0F) {
            return 0.0F;
         } else {
            float var4 = 1.0F - var3;
            return var4 * var4;
         }
      }
   }

   private static float bvvjsfohvxmiundfxqx(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private List<class_243> bsxubcxqdnuuobulofm(class_243 var1, double var2) {
      class_243 var4 = var1.method_1020(bgcwxjkavapwgrndxbe.bmhjhibygxraoufyqjg());
      double var5 = var4.method_1033();
      var4 = var5 < 1.0E-4 ? new class_243(0.0, 0.0, 1.0) : var4.method_1021(1.0 / var5);
      class_243 var7 = var4.method_1036(new class_243(0.0, 1.0, 0.0));
      if (var7.method_1027() < 1.0E-6) {
         var7 = var4.method_1036(new class_243(1.0, 0.0, 0.0));
      }

      var7 = var7.method_1029();
      class_243 var8 = var7.method_1036(var4).method_1029();
      ArrayList var9 = new ArrayList(41);

      for (int var10 = 0; var10 <= 40; var10++) {
         double var11 = (Math.PI * 2) * var10 / 40.0;
         double var13 = Math.cos(var11) * var2;
         double var15 = Math.sin(var11) * var2;
         var9.add(
            var1.method_1031(
               var7.field_1352 * var13 + var8.field_1352 * var15,
               var7.field_1351 * var13 + var8.field_1351 * var15,
               var7.field_1350 * var13 + var8.field_1350 * var15
            )
         );
      }

      return var9;
   }

   private void bkctflqpmnptkckehdv(class_4587 var1, class_4597 var2, class_243 var3, double var4, double var6, float var8) {
      int var9 = (int)this.bjvcibqqaouwhyfzgyh.bhjfvyxsgudcgswdbor();
      float var10 = this.flash();
      double var11 = 1.0 + 0.05 * (bfbtcioyyxfaftizqqf.bxqegnymqbwnrqvpjqo(1500.0F) - 0.5) * 2.0 + 0.3 * var10;
      double var13 = var4 * this.bjbclndwmtadmspfsnf.bhjfvyxsgudcgswdbor() * var11;
      double var15 = var13 * 0.32;
      double var17 = (var13 - var15) / Math.max(1, var9 - 1);
      float var19 = var8 * (float)this.bavziibocvnbvsukywt.bhjfvyxsgudcgswdbor() * (1.0F + 0.6F * var10);

      for (int var20 = 0; var20 < var9; var20++) {
         float var21 = var9 == 1 ? 0.0F : (float)var20 / (var9 - 1);
         float var22 = (1.0F - var21) * (1.0F - var21);
         double var23 = var15 + var17 * var20;
         float var25 = (float)Math.min(1.0, Math.max(0.0, (var23 - var6) / Math.max(0.05, var6)));
         float var26 = var19 * (0.1F + 0.55F * var22) * (0.15F + 0.85F * var25);
         if (!(var26 <= 0.004F)) {
            int var27 = bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
               bvvjsfohvxmiundfxqx(this.bwirbmwpwxikbitsrpi.bpvqghyyqcbnbqxnzhb(), this.bvmmrqspjmtzdoxnpdj.bpvqghyyqcbnbqxnzhb(), var21),
               bvvjsfohvxmiundfxqx(this.bwirbmwpwxikbitsrpi.bdbvqfgrrnlykvtdejv(), this.bvmmrqspjmtzdoxnpdj.bdbvqfgrrnlykvtdejv(), var21),
               bvvjsfohvxmiundfxqx(this.bwirbmwpwxikbitsrpi.bceshbgawqaxmizvrdy(), this.bvmmrqspjmtzdoxnpdj.bceshbgawqaxmizvrdy(), var21),
               Math.min(1.0F, var26)
            );
            bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var1, var2, this.bsxubcxqdnuuobulofm(var3, var23), (float)(var17 * 2.6), var27, false);
         }
      }
   }

   public int bmsiagvvqmtpsklemjm(class_1297 var1) {
      if (this.blnkycjhotsdbmeggss() && this.bjgpqjtekprvdguanhs.bmwcsftxhkayxvxszyk() && var1 != null && var1 == this.bwtmjyoodldjlwlvais) {
         float var2 = this.bbhjpqlmpyjjdlbcxud() * (float)this.bcswrliryzxbktdqdnu.bhjfvyxsgudcgswdbor();
         var2 = Math.min(1.0F, var2 + 0.35F * this.flash());
         return var2 <= 0.004F
            ? 0
            : bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
               this.bunfeznbpjkvofxwhwm.bpvqghyyqcbnbqxnzhb(),
               this.bunfeznbpjkvofxwhwm.bdbvqfgrrnlykvtdejv(),
               this.bunfeznbpjkvofxwhwm.bceshbgawqaxmizvrdy(),
               var2
            );
      } else {
         return 0;
      }
   }

   public int bxrvlhdblkyivcucihw(class_1297 var1) {
      if (this.blnkycjhotsdbmeggss() && this.bjbimrdqghkmasttyco.bmwcsftxhkayxvxszyk() && var1 != null && var1 == this.bwtmjyoodldjlwlvais) {
         float var2 = this.bbhjpqlmpyjjdlbcxud() * (float)this.bpzfneiwomchmiycvkr.bhjfvyxsgudcgswdbor();
         var2 = Math.min(1.0F, var2 + 0.25F * this.flash());
         return var2 <= 0.004F
            ? 0
            : bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
               this.bxppkzuywiloogtkgnl.bpvqghyyqcbnbqxnzhb(),
               this.bxppkzuywiloogtkgnl.bdbvqfgrrnlykvtdejv(),
               this.bxppkzuywiloogtkgnl.bceshbgawqaxmizvrdy(),
               var2
            );
      } else {
         return 0;
      }
   }

   public boolean bfvetngqcrixcpdfqqy() {
      return this.bubgmwoyxzaaosidimo.bzasaihdbjxonxhsoky("Solid");
   }

   public float bfjjypwovlhhlhedsfa() {
      return (float)this.bdsqjnycnzvsqspnsjh.bhjfvyxsgudcgswdbor();
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bdxassyuchaozibnlhb();
         if (this.bscomygzywiyfdpcvbg.bmwcsftxhkayxvxszyk() && this.bwtmjyoodldjlwlvais != null) {
            float var2 = this.bbhjpqlmpyjjdlbcxud();
            if (!(var2 <= 0.004F)) {
               float var3 = this.bxlmatrogqhhngijwkl.method_61966().method_60637(false);
               double var4 = Math.max(0.5, this.bwtmjyoodldjlwlvais.method_17682());
               class_243 var6 = this.bwtmjyoodldjlwlvais.method_30950(var3).method_1031(0.0, var4 * 0.5, 0.0);
               bjbuqboszjjecjhwvtr var7 = bjbuqboszjjecjhwvtr.bcxenhiyqgffwafgfqy();
               double var8 = var7 == null ? 0.0 : var7.bjylzbqsruucfhaacxb();
               double var10 = var4 * this.bjbclndwmtadmspfsnf.bhjfvyxsgudcgswdbor();
               if (!(var8 > 0.0) || !(bgcwxjkavapwgrndxbe.bmhjhibygxraoufyqjg().method_1022(var6) > var8)) {
                  if (bgcwxjkavapwgrndxbe.brtrqdjaojhkiehriqq(var6, var10 * 1.5)) {
                     bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bualdsgdsqdheoapftm.bmwcsftxhkayxvxszyk());
                     bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(true);
                     this.bkctflqpmnptkckehdv(
                        var1.matrices(), (class_4598)var1.consumers(), var6, var4, Math.max(0.15, this.bwtmjyoodldjlwlvais.method_17681() * 0.5), var2
                     );
                     bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(false);
                     bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(false);
                  }
               }
            }
         }
      }
   }
}
