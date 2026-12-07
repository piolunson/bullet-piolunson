package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_465;
import net.minecraft.class_746;

@Environment(EnvType.CLIENT)
public final class bsxubcxqdnuuobulofm extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final int bdzydcreyvkkdbsjpnj = 36;
   private static final int bljlricbmdzbpkbielw = 53;
   private static final long bfvzjjfkgryvnulvsqe = 350L;
   private static final long bxwlybysczeylusiyzo = 4000L;
   private static final long buphptjzjlldxmodtra = 10000L;
   private static final long blmdkfjrigjwuxylszp = 900L;
   private static final long bmyfemfxfasanleibfs = 250L;
   private static final int blcsokaikwksabgyjem = 3;
   private final com.bulletclient.client.compat.anubis.module.setting.btewvctgzwuxdhjclwb blujcramrsfcuobipfa = this.bkctflqpmnptkckehdv(
      "never-sell",
      new com.bulletclient.client.compat.anubis.module.setting.btewvctgzwuxdhjclwb(
            "Never Sell", "minecraft:netherite_sword", "golden_apple", "minecraft:totem_of_undying"
         )
         .brrqeujfpkkgwonkash()
   );
   private int bybgkqyjmjokooclfrn = -1;
   private long btdchorvxtjshyevxqm;
   private long bqhcxaslpblamfqumtx;
   private long brietsrkfcnhivepayz;
   private long beawpqcoiegylnlhouy;
   private boolean bcvjlemkkbiiycfguep;
   private String bvvnfqgeosrpuksupcb = "";
   private int bbsmojtzibeqfrlrbii;
   private int bpbataxrwzefbfgjros;
   private int btxhdppbeafwgddtjvc;
   private boolean bdbogxrrtsmjzecmpcg;

   public bsxubcxqdnuuobulofm() {
      super(
         "auto-sell",
         "Auto Sell",
         "Keeps the /sell menu open and keeps selling everything that is not on your Never Sell list.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bcuesxoifukoikdxaqm
      );
      this.brxpnmzptdkxjeztnus();
   }

   @Override
   public boolean bhobugchdsaaunxcako() {
      return false;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bybgkqyjmjokooclfrn = -1;
      this.btdchorvxtjshyevxqm = 0L;
      this.bqhcxaslpblamfqumtx = 0L;
      this.brietsrkfcnhivepayz = 0L;
      this.beawpqcoiegylnlhouy = 0L;
      this.bcvjlemkkbiiycfguep = false;
      this.bvvnfqgeosrpuksupcb = "";
      this.bbsmojtzibeqfrlrbii = 0;
      this.bpbataxrwzefbfgjros = 0;
      this.btxhdppbeafwgddtjvc = 0;
      this.bdbogxrrtsmjzecmpcg = false;
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bybgkqyjmjokooclfrn = -1;
      this.bcvjlemkkbiiycfguep = false;
      this.btdchorvxtjshyevxqm = 0L;
      this.bpbataxrwzefbfgjros = 0;
      this.btxhdppbeafwgddtjvc = 0;
      this.bvvnfqgeosrpuksupcb = "";
      bhchzcpptyvoksmewkr.bhchzcpptyvoksmewkr(this);
      if (this.blnkycjhotsdbmeggss()) {
         this.setEnabled(false);
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      class_746 var1 = class_310.method_1551().field_1724;
      if (var1 != null && this.bkctflqpmnptkckehdv(var1)) {
         bssjifcbliuubueddkh.bsxubcxqdnuuobulofm(this);
      }

      this.bybgkqyjmjokooclfrn = -1;
      if (this.bpbataxrwzefbfgjros > 0) {
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
            this,
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bgwhwihbukxgcmfkmlw("Sold ")
               .bgwhwihbukxgcmfkmlw(this.bpbataxrwzefbfgjros)
               .bgwhwihbukxgcmfkmlw(this.bpbataxrwzefbfgjros == 1 ? " item." : " items.")
         );
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onTick(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya var1) {
      class_310 var2 = class_310.method_1551();
      class_746 var3 = var2.field_1724;
      if (var3 != null && var2.method_1562() != null && var2.field_1761 != null && !var3.method_29504()) {
         long var4 = System.currentTimeMillis();
         if (this.bybgkqyjmjokooclfrn < 0 && this.btdchorvxtjshyevxqm > 0L) {
            if (var3.field_7512 != var3.field_7498 && var2.field_1755 instanceof class_465 && bfxqezogxjgsojjjzvw(var3.field_7512) > 53) {
               this.bybgkqyjmjokooclfrn = var3.field_7512.field_7763;
               this.btdchorvxtjshyevxqm = 0L;
               this.beawpqcoiegylnlhouy = var4 + 150L;
               this.bdbogxrrtsmjzecmpcg = false;
            } else if (var4 > this.btdchorvxtjshyevxqm) {
               this.btdchorvxtjshyevxqm = 0L;
               if (!this.bdbogxrrtsmjzecmpcg) {
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     this,
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bssjifcbliuubueddkh("The sell menu did not open")
                        .bgwhwihbukxgcmfkmlw(", retrying.")
                  );
               }

               this.bdbogxrrtsmjzecmpcg = true;
            }
         } else if (!this.bkctflqpmnptkckehdv(var3)) {
            this.bybgkqyjmjokooclfrn = -1;
            if (var2.field_1755 == null && var4 - this.bqhcxaslpblamfqumtx >= 4000L) {
               com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bkctflqpmnptkckehdv(this, var3.field_3944, "sell");
               this.bqhcxaslpblamfqumtx = var4;
               this.btdchorvxtjshyevxqm = var4 + 10000L;
            }
         } else if (var4 >= this.beawpqcoiegylnlhouy) {
            this.beawpqcoiegylnlhouy = var4 + 350L;
            class_1703 var6 = var3.field_7512;
            if (this.btxhdppbeafwgddtjvc > 0) {
               int var7 = this.btxhdppbeafwgddtjvc - benumylyzzmtucdkghr(var6);
               this.btxhdppbeafwgddtjvc = 0;
               if (var7 > 0) {
                  this.bpbataxrwzefbfgjros += var7;
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.benumylyzzmtucdkghr(
                     this,
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bgwhwihbukxgcmfkmlw("Sold ")
                        .bgwhwihbukxgcmfkmlw(this.bpbataxrwzefbfgjros)
                        .bgwhwihbukxgcmfkmlw(" items this session")
                  );
               }
            }

            if (this.bcvjlemkkbiiycfguep) {
               this.bcvjlemkkbiiycfguep = false;
               if (bkctflqpmnptkckehdv(var6) && var4 - this.brietsrkfcnhivepayz >= 900L && this.bbsmojtzibeqfrlrbii < 3) {
                  int var11 = benumylyzzmtucdkghr(var6);
                  com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(this, var6.field_7763, 53, 0, var3);
                  this.brietsrkfcnhivepayz = var4;
                  this.bvvnfqgeosrpuksupcb = bvvjsfohvxmiundfxqx(var6);
                  this.btxhdppbeafwgddtjvc = var11;
                  this.beawpqcoiegylnlhouy = var4 + 250L;
               }
            } else {
               int var10 = 0;

               for (class_1735 var9 : var6.field_7761) {
                  if (var9.field_7871 instanceof class_1661
                     && var9.method_7681()
                     && var9.method_34266() < 36
                     && !bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(var9.method_7677(), this.blujcramrsfcuobipfa.bkaofnzgxkgroplfqym())) {
                     com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(
                        this,
                        var6.field_7763,
                        var9.field_7874,
                        0,
                        com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.QUICK_MOVE,
                        var3
                     );
                     var10++;
                  }
               }

               String var12 = bvvjsfohvxmiundfxqx(var6);
               if (var10 > 0 || !var12.equals(this.bvvnfqgeosrpuksupcb)) {
                  this.bbsmojtzibeqfrlrbii = 0;
               } else if (bkctflqpmnptkckehdv(var6)) {
                  this.bbsmojtzibeqfrlrbii++;
               }

               if (var10 > 0 || bkctflqpmnptkckehdv(var6)) {
                  this.bcvjlemkkbiiycfguep = true;
                  this.beawpqcoiegylnlhouy = var4 + 50L;
               }
            }
         }
      } else {
         this.bybgkqyjmjokooclfrn = -1;
      }
   }

   private boolean bkctflqpmnptkckehdv(class_746 var1) {
      return this.bybgkqyjmjokooclfrn >= 0 && var1.field_7512 != var1.field_7498 && var1.field_7512.field_7763 == this.bybgkqyjmjokooclfrn;
   }

   private static boolean bkctflqpmnptkckehdv(class_1703 var0) {
      return benumylyzzmtucdkghr(var0) > 0;
   }

   private static int benumylyzzmtucdkghr(class_1703 var0) {
      int var1 = 0;

      for (class_1735 var3 : var0.field_7761) {
         if (!(var3.field_7871 instanceof class_1661) && var3.field_7874 != 53 && var3.method_7681()) {
            var1 += var3.method_7677().method_7947();
         }
      }

      return var1;
   }

   private static int bfxqezogxjgsojjjzvw(class_1703 var0) {
      int var1 = 0;

      for (class_1735 var3 : var0.field_7761) {
         if (!(var3.field_7871 instanceof class_1661)) {
            var1++;
         }
      }

      return var1;
   }

   private static String bvvjsfohvxmiundfxqx(class_1703 var0) {
      StringBuilder var1 = new StringBuilder();

      for (class_1735 var3 : var0.field_7761) {
         if (var3.field_7871 instanceof class_1661) {
            break;
         }

         class_1799 var4 = var3.method_7677();
         if (!var4.method_7960()) {
            var1.append(var3.field_7874).append(':').append(var4.method_7909()).append('x').append(var4.method_7947()).append(';');
         }
      }

      return var1.toString();
   }
}
