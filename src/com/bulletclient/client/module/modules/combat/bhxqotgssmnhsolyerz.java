package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.MultiPlayerGameModeAccessor;
import com.bulletclient.client.util.byqzdheuyjzuyzckwpi;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_3489;
import net.minecraft.class_5134;
import net.minecraft.class_746;

public class bhxqotgssmnhsolyerz extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bhxqotgssmnhsolyerz brswpjtgkwlthmocnpm;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bspeheozwwvxzwtistw = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Chance", 100.0, 0.0, 100.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqyqldacoyvmkkfrmgu = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Players", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bafacowdfpyyvbjtfya = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Sword Only", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdqjqwinrylhnzwgpgt = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Damage Check", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnzonrrulxvqchlztlh = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Debug", false)
   );
   private int bvcrqbtnfivqwvjnrtb = -1;
   private int bzyagshizlzjlfwqpby = -1;
   private int bobkvzzyhqobtygjdzm = -1;
   private boolean bvebcjrphvedoxyismv = false;
   private float boewcknyjsrrvspbaed = 0.0F;
   private int bzusauvztlpezzlubre = 0;
   private class_1309 bkzcalonsmhzamukxst = null;
   private float bqlupndgoshzmpyumum = 0.0F;
   private float bzxodjtspevpnzzjyeq = 0.0F;
   private float bbuhrjoanwhgbunzrxq = 0.0F;
   private float bibwbqvnnbuwlnensbw = 0.0F;
   private float bccfmnmgsedbdbuqubt = 0.0F;
   private int bkniupsptwxkrxwfkwz = 0;

   public bhxqotgssmnhsolyerz() {
      super(
         "BreachSwap",
         "Swaps to a Breach mace for the tick a sword hit resolves in",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      brswpjtgkwlthmocnpm = this;
   }

   public static bhxqotgssmnhsolyerz bsisfwgzvlaiiwmctph() {
      return brswpjtgkwlthmocnpm;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bvcrqbtnfivqwvjnrtb = -1;
      this.bzyagshizlzjlfwqpby = -1;
      this.bobkvzzyhqobtygjdzm = -1;
      this.bvebcjrphvedoxyismv = false;
      this.boewcknyjsrrvspbaed = 0.0F;
      this.bzusauvztlpezzlubre = 0;
      this.bkzcalonsmhzamukxst = null;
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

         if (this.bobkvzzyhqobtygjdzm >= 0) {
            this.restore();
         }

         this.bvcrqbtnfivqwvjnrtb = bduerghvnfxovuowvek(this.bxlmatrogqhhngijwkl.field_1724);
         if (this.boewcknyjsrrvspbaed > 0.0F && ++this.bzusauvztlpezzlubre > 40) {
            this.boewcknyjsrrvspbaed = 0.0F;
            this.bzusauvztlpezzlubre = 0;
         }

         this.blhuiluxpedcmglolmq();
      }
   }

   public void borvalxlozrjhuuxjgq(class_1297 var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bobkvzzyhqobtygjdzm < 0) {
         if (this.bvcrqbtnfivqwvjnrtb >= 0) {
            if (var1 instanceof class_1309 var2) {
               if (!this.bqyqldacoyvmkkfrmgu.bmwcsftxhkayxvxszyk() || var1 instanceof class_1657) {
                  bsnsgoscledcgljnroo var3 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
                  if (var3 == null || !var3.blnkycjhotsdbmeggss() || !var3.buwzispvqkjblldhina()) {
                     int var4 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
                     if (var4 != this.bvcrqbtnfivqwvjnrtb) {
                        class_1799 var5 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var4);
                        if (!this.bafacowdfpyyvbjtfya.bmwcsftxhkayxvxszyk() || var5.method_31573(class_3489.field_42611)) {
                           class_1799 var6 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(this.bvcrqbtnfivqwvjnrtb);
                           if (!var6.method_7960()) {
                              boolean var7 = bxdqzobyltkxlokvcvp(this.bxlmatrogqhhngijwkl.field_1724);
                              float var8 = this.bkctflqpmnptkckehdv(var2, var5, var7);
                              float var9 = this.bkctflqpmnptkckehdv(var2, var6, var7);
                              float var10 = var8 > 0.0F ? var9 / var8 - 1.0F : 0.0F;
                              if (!this.bdqjqwinrylhnzwgpgt.bmwcsftxhkayxvxszyk() || !(var10 <= 0.0F)) {
                                 int var11 = this.bspeheozwwvxzwtistw.bgchnprwtirmjdwzuhn();
                                 if (var11 >= 100 || ThreadLocalRandom.current().nextInt(100) < var11) {
                                    this.bxwubizsxerxvvgyccx(this.bvcrqbtnfivqwvjnrtb);
                                    this.boewcknyjsrrvspbaed = Math.max(var10, 0.001F);
                                    this.bzusauvztlpezzlubre = 0;
                                    if (this.bnzonrrulxvqchlztlh.bmwcsftxhkayxvxszyk()) {
                                       this.bkzcalonsmhzamukxst = var2;
                                       this.bqlupndgoshzmpyumum = var8;
                                       this.bzxodjtspevpnzzjyeq = var9;
                                       this.bbuhrjoanwhgbunzrxq = var2.method_6032();
                                       this.bibwbqvnnbuwlnensbw = this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.5F);
                                       this.bccfmnmgsedbdbuqubt = byqzdheuyjzuyzckwpi.bhvdvppnlbjgaonttre(var2);
                                       this.bkniupsptwxkrxwfkwz = 0;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void bxgvbciobrmehilaocd() {
      if (this.bobkvzzyhqobtygjdzm >= 0) {
         this.buksvanaaozleohecoc();
      }
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.boewcknyjsrrvspbaed <= 0.0F ? null : String.format(Locale.ROOT, "Breach +%.0f%%", 100.0F * this.boewcknyjsrrvspbaed);
   }

   private float bkctflqpmnptkckehdv(class_1309 var1, class_1799 var2, boolean var3) {
      class_746 var4 = this.bxlmatrogqhhngijwkl.field_1724;
      return byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(
         (float)var4.method_45325(class_5134.field_23721),
         var4.method_7261(0.5F),
         var3,
         byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var2, var4.method_73183()),
         byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var4, var2, var4.method_73183()),
         byqzdheuyjzuyzckwpi.bhvdvppnlbjgaonttre(var1),
         byqzdheuyjzuyzckwpi.bylqppvrivjcegolaag(var1),
         byqzdheuyjzuyzckwpi.benumylyzzmtucdkghr(var2, var4.method_73183())
      );
   }

   private static boolean bxdqzobyltkxlokvcvp(class_746 var0) {
      return var0.method_7261(0.5F) > 0.9F
         && var0.field_6017 > 0.0
         && !var0.method_24828()
         && !var0.method_6101()
         && !var0.method_5799()
         && !var0.method_6059(class_1294.field_5919)
         && !var0.method_5765()
         && !var0.method_5624();
   }

   private void blhuiluxpedcmglolmq() {
      if (this.bkzcalonsmhzamukxst != null) {
         if (this.bkzcalonsmhzamukxst.method_5805() && ++this.bkniupsptwxkrxwfkwz <= 10) {
            float var1 = this.bkzcalonsmhzamukxst.method_6032();
            if (!(var1 >= this.bbuhrjoanwhgbunzrxq)) {
               float var2 = this.bbuhrjoanwhgbunzrxq - var1;
               this.bxlmatrogqhhngijwkl
                  .field_1705
                  .method_1743()
                  .method_1812(
                     class_2561.method_43470(
                        String.format(
                           Locale.ROOT,
                           "§7[Breach] charge §f%.0f%% §7armor §f%.1f §7| sword §f%.2f §7-> mace §f%.2f §7(§a+%.0f%%§7) | observed §a%.2f",
                           100.0F * this.bibwbqvnnbuwlnensbw,
                           this.bccfmnmgsedbdbuqubt,
                           this.bqlupndgoshzmpyumum,
                           this.bzxodjtspevpnzzjyeq,
                           100.0F * (this.bzxodjtspevpnzzjyeq / Math.max(this.bqlupndgoshzmpyumum, 0.001F) - 1.0F),
                           var2
                        )
                     )
                  );
               this.bkzcalonsmhzamukxst = null;
            }
         } else {
            this.bkzcalonsmhzamukxst = null;
         }
      }
   }

   private static int bduerghvnfxovuowvek(class_746 var0) {
      int var1 = -1;
      float var2 = 0.0F;

      for (int var3 = 0; var3 < 9; var3++) {
         class_1799 var4 = var0.method_31548().method_5438(var3);
         if (var4.method_31574(class_1802.field_49814)) {
            float var5 = byqzdheuyjzuyzckwpi.benumylyzzmtucdkghr(var4, var0.method_73183());
            if (var1 < 0 || var5 < var2) {
               var1 = var3;
               var2 = var5;
            }
         }
      }

      return var1;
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
   }

   private void buksvanaaozleohecoc() {
      if (this.bobkvzzyhqobtygjdzm >= 0 && this.bzyagshizlzjlfwqpby >= 0 && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(this.bzyagshizlzjlfwqpby);
         this.bvebcjrphvedoxyismv = true;
      }

      this.bobkvzzyhqobtygjdzm = -1;
      this.bzyagshizlzjlfwqpby = -1;
   }

   private void bckiukythwjhnbwpjoh() {
      if (this.bxlmatrogqhhngijwkl.field_1761 != null) {
         ((MultiPlayerGameModeAccessor)this.bxlmatrogqhhngijwkl.field_1761).bullet$ensureHasSentCarriedItem();
      }
   }
}
