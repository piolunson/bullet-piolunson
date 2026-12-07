package com.bulletclient.client.util;

import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2371;
import net.minecraft.class_2480;
import net.minecraft.class_310;
import net.minecraft.class_4174;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9288;
import net.minecraft.class_9334;

public final class bnpljpcmjbfqvzuxwpm {
   public static final int bpyvrfewgndgodseaqj = 8;
   private static final Set<String> bxahwljbmfzjujmixyx = Set.of(
      "minecraft:bread",
      "minecraft:baked_potato",
      "minecraft:cooked_beef",
      "minecraft:cooked_porkchop",
      "minecraft:cooked_mutton",
      "minecraft:cooked_chicken",
      "minecraft:cooked_rabbit",
      "minecraft:cooked_cod",
      "minecraft:cooked_salmon",
      "minecraft:carrot",
      "minecraft:golden_carrot",
      "minecraft:apple",
      "minecraft:beetroot",
      "minecraft:dried_kelp",
      "minecraft:melon_slice",
      "minecraft:sweet_berries",
      "minecraft:glow_berries",
      "minecraft:pumpkin_pie",
      "minecraft:cookie"
   );
   private final Object bjakejsfigqevcwfpbw;
   private final bmsiagvvqmtpsklemjm bmolevdntakwiejupin;
   private final int bbzlcnfhsrjgyymazzm;
   private final class_310 bapgmflduiokhqfxqot = class_310.method_1551();
   private final class_746 bpktuddsicfaikyxukq;
   private final class_638 bnmbleburdhovngptcr;
   private final Object bhegukcviekrhtfycai;
   private bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr bdtslgumduuzlwvmfcb = bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.IDLE;
   private class_1799 btbnikwekhnjeiorisn = class_1799.field_8037;
   private class_1799 bqzxfjrjehxvqhwlryi = class_1799.field_8037;
   private class_1799 bzvfsletjlhnteocwnu = class_1799.field_8037;
   private int bevvifzksdojbjnjvcy = -1;
   private int bcnvrcngmtgkbwouewg = -1;
   private int bhnulllzkhicmzdreut = -1;
   private int buuqyiffkfhnuxttyna;
   private int bhoahytoukjkvzehjpr;
   private int bjbedzgqykmkrsidxlh;
   private long brsahdderggpydmyqha = -1L;
   private long bfnoqumqkvtfrugfybg = -1L;
   private long bvwyptlipuhpyqkiabx = -1L;
   private long bmpjsyuhhkdiesdzwhq;
   private boolean beufrrpjgrnjxdfvpbo;
   private boolean byppxalhyqbmjmcjzgw;
   private boolean bnlywxcxjvfksfvpuxu;
   private boolean bmapddxyiwjqvrazuxt;
   private int bgrokcspnatwkmlepyn;
   private bqxnpeqcjtzsnnivdcq bscdlxcyuxpjvlocyoi;
   private String bhsvjtxjvxtcvyyqurl = "";

   public bnpljpcmjbfqvzuxwpm(Object var1, bmsiagvvqmtpsklemjm var2, int var3) {
      if (var3 >= 0 && var3 <= 8) {
         this.bjakejsfigqevcwfpbw = var1;
         this.bmolevdntakwiejupin = var2;
         this.bbzlcnfhsrjgyymazzm = var3;
         this.bpktuddsicfaikyxukq = this.bapgmflduiokhqfxqot.field_1724;
         this.bnmbleburdhovngptcr = this.bapgmflduiokhqfxqot.field_1687;
         this.bhegukcviekrhtfycai = this.bapgmflduiokhqfxqot.method_1562() == null ? null : this.bapgmflduiokhqfxqot.method_1562().method_48296();
      } else {
         throw new IllegalArgumentException("Invalid builder working hotbar slot");
      }
   }

   public boolean busy() {
      return this.bdtslgumduuzlwvmfcb != bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.IDLE;
   }

   public void bhlirdpwiycwfdxdtar() {
      if (this.bnyczljgrgrtfjswnvo()) {
         this.bmpjsyuhhkdiesdzwhq = bjjgvjuycdfylyejgkz.bjpheldrdrcfamecawf();
      }
   }

   public void bmpluqqbwnqktkkdmaj() {
      this.bhoahytoukjkvzehjpr = this.bgrokcspnatwkmlepyn = 0;
   }

   private boolean bnyczljgrgrtfjswnvo() {
      return this.bpktuddsicfaikyxukq != null
         && this.bnmbleburdhovngptcr != null
         && this.bapgmflduiokhqfxqot.field_1724 == this.bpktuddsicfaikyxukq
         && this.bapgmflduiokhqfxqot.field_1687 == this.bnmbleburdhovngptcr
         && this.bapgmflduiokhqfxqot.method_1562() != null
         && this.bapgmflduiokhqfxqot.method_1562().method_48296() == this.bhegukcviekrhtfycai
         && this.bmolevdntakwiejupin.bnyczljgrgrtfjswnvo();
   }

   private boolean bcfpuxispeuznnnukaq(class_1799 var1) {
      return class_1799.method_31577(var1, this.btbnikwekhnjeiorisn);
   }

   private boolean bdxhuqqfhatyujzyvbx() {
      return this.bfnoqumqkvtfrugfybg >= 0L
         && bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(
            this.bpktuddsicfaikyxukq,
            this.bnmbleburdhovngptcr,
            this.bfnoqumqkvtfrugfybg,
            bzkstwxwvmfnbzwwxya(this.bhnulllzkhicmzdreut),
            this.bzvfsletjlhnteocwnu
         )
         && class_1799.method_7973(this.bpktuddsicfaikyxukq.method_31548().method_5438(this.bhnulllzkhicmzdreut), this.bzvfsletjlhnteocwnu)
         && this.bpktuddsicfaikyxukq.method_7344().method_7586() > this.bjbedzgqykmkrsidxlh;
   }

   private boolean bfgozbriowcctdnzwts() {
      return this.bvwyptlipuhpyqkiabx >= 0L
         && bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(
            this.bpktuddsicfaikyxukq,
            this.bnmbleburdhovngptcr,
            this.bvwyptlipuhpyqkiabx,
            bzkstwxwvmfnbzwwxya(this.bhnulllzkhicmzdreut),
            this.btbnikwekhnjeiorisn
         )
         && class_1799.method_7973(this.bpktuddsicfaikyxukq.method_31548().method_5438(this.bhnulllzkhicmzdreut), this.btbnikwekhnjeiorisn)
         && this.bpktuddsicfaikyxukq.method_7344().method_7586() <= this.bjbedzgqykmkrsidxlh;
   }

   private boolean bkgufxuqwhybmuazioj() {
      if (this.bvwyptlipuhpyqkiabx >= 0L && !this.bpktuddsicfaikyxukq.method_6115()) {
         for (int var1 = 0; var1 < 36; var1++) {
            class_1799 var2 = this.bpktuddsicfaikyxukq.method_31548().method_5438(var1);
            if (bhcptxmfkkfatanvrjg(var2) > 0
               && bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(
                  this.bpktuddsicfaikyxukq, this.bnmbleburdhovngptcr, this.bvwyptlipuhpyqkiabx, bzkstwxwvmfnbzwwxya(var1), var2
               )) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean bwzhpsltasskbpnvaad() {
      return this.bdtslgumduuzlwvmfcb == bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.EATING
         && this.bnyczljgrgrtfjswnvo()
         && this.bpktuddsicfaikyxukq.method_6115()
         && this.bpktuddsicfaikyxukq.method_6058() == class_1268.field_5808
         && this.bcfpuxispeuznnnukaq(this.bpktuddsicfaikyxukq.method_6030())
         && this.bpktuddsicfaikyxukq.method_31548().method_67532() == this.bhnulllzkhicmzdreut
         && this.bmolevdntakwiejupin.bavjubswhwkvrtoarqs() == this.bhnulllzkhicmzdreut;
   }

   public void bcnvrcngmtgkbwouewg() {
      if (this.beufrrpjgrnjxdfvpbo) {
         if (this.bwzhpsltasskbpnvaad() && !budzcmqzxpmvwvnqgqv.bfpqhgsnlhzdmbeofmw()) {
            this.bapgmflduiokhqfxqot.field_1690.field_1904.method_23481(true);
         } else {
            this.baxziryilwncofnfaut();
         }
      }
   }

   private void baxziryilwncofnfaut() {
      if (this.beufrrpjgrnjxdfvpbo) {
         this.bapgmflduiokhqfxqot.field_1690.field_1904.method_23481(budzcmqzxpmvwvnqgqv.bssjifcbliuubueddkh(this.bapgmflduiokhqfxqot.field_1690.field_1904));
      }

      this.beufrrpjgrnjxdfvpbo = false;
   }

   private void bolbrxnhqeecbvbbrnh() {
      if (this.bdtslgumduuzlwvmfcb == bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.EATING
         && this.bnyczljgrgrtfjswnvo()
         && this.bpktuddsicfaikyxukq.method_6115()
         && this.bpktuddsicfaikyxukq.method_6058() == class_1268.field_5808
         && this.bcfpuxispeuznnnukaq(this.bpktuddsicfaikyxukq.method_6030())) {
         bjjgvjuycdfylyejgkz.bbjnwdahqhdvwexwyhz();
      }

      this.baxziryilwncofnfaut();
   }

   private static int bzkstwxwvmfnbzwwxya(int var0) {
      return var0 < 9 ? 36 + var0 : var0;
   }

   private int bjspksumclcxmrzhuqb() {
      int var1 = -1;
      int var2 = -1;

      for (int var3 = 0; var3 < 36; var3++) {
         class_1799 var4 = this.bpktuddsicfaikyxukq.method_31548().method_5438(var3);
         class_4174 var5 = (class_4174)var4.method_58694(class_9334.field_50075);
         if (!var4.method_7960()
            && var5 != null
            && var5.comp_2491() >= 1
            && bxahwljbmfzjujmixyx.contains(bmsiagvvqmtpsklemjm.bkqwgsrictoqtiazwbn(var4))
            && class_1799.method_31577(var4, new class_1799(var4.method_7909()))) {
            int var6 = var5.comp_2491() * 100 + (var3 < 9 ? 1 : 0);
            if (var6 > var2) {
               var1 = var3;
               var2 = var6;
            }
         }
      }

      return var1;
   }

   public bnpljpcmjbfqvzuxwpm.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(int var1, boolean var2, String var3) {
      if (!this.bnyczljgrgrtfjswnvo()) {
         this.baxziryilwncofnfaut();
         this.bdtslgumduuzlwvmfcb = bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.IDLE;
         return bgkpnddqulluguzvmfg("Food context changed");
      } else if (var1 <= 0 && this.bdtslgumduuzlwvmfcb == bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.IDLE) {
         return bfblxrlrhyzmcxnvtix();
      } else {
         if (var1 <= 0 && this.bdtslgumduuzlwvmfcb != bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.RESTORE) {
            this.bxxgsmyvidevkkoxpxf();
         }

         if (!this.busy()
            || !budzcmqzxpmvwvnqgqv.bfpqhgsnlhzdmbeofmw()
               && this.bpktuddsicfaikyxukq.field_6235 <= 0
               && bjjgvjuycdfylyejgkz.bjpheldrdrcfamecawf() == this.bmpjsyuhhkdiesdzwhq
               && this.bpktuddsicfaikyxukq.method_31548().method_67532() == this.bmolevdntakwiejupin.bavjubswhwkvrtoarqs()) {
            if (this.bdtslgumduuzlwvmfcb == bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.IDLE) {
               if (this.bmapddxyiwjqvrazuxt) {
                  if (!this.bdxhuqqfhatyujzyvbx() && !this.bfgozbriowcctdnzwts() && !this.bkgufxuqwhybmuazioj()) {
                     return bfblxrlrhyzmcxnvtix();
                  }

                  this.bmapddxyiwjqvrazuxt = false;
                  this.btbnikwekhnjeiorisn = this.bzvfsletjlhnteocwnu = class_1799.field_8037;
                  this.bhoahytoukjkvzehjpr = this.bpktuddsicfaikyxukq.field_6012;
               }

               if (this.bpktuddsicfaikyxukq.field_6012 - this.bhoahytoukjkvzehjpr < 0) {
                  return bfblxrlrhyzmcxnvtix();
               }

               int var4 = this.bpktuddsicfaikyxukq.method_7344().method_7586();
               if (var4 >= 20 || var4 > Math.max(1, Math.min(20, var1))) {
                  return bfblxrlrhyzmcxnvtix();
               }

               if (!var2
                  || !this.bmolevdntakwiejupin.bynbjgzgcihkvggelze()
                  || this.bapgmflduiokhqfxqot.field_1755 != null
                  || !this.bpktuddsicfaikyxukq.method_24828()
                  || this.bpktuddsicfaikyxukq.method_6115()
                  || !bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this.bjakejsfigqevcwfpbw)) {
                  return bfblxrlrhyzmcxnvtix();
               }

               this.bcnvrcngmtgkbwouewg = this.bjspksumclcxmrzhuqb();
               if (this.bcnvrcngmtgkbwouewg < 0) {
                  this.bhoahytoukjkvzehjpr = this.bpktuddsicfaikyxukq.field_6012 + 100;
                  return new bnpljpcmjbfqvzuxwpm.bfxqezogxjgsojjjzvw(
                     bnpljpcmjbfqvzuxwpm.bkctflqpmnptkckehdv.NEED_FOOD, "Need ordinary food for the builder", var3
                  );
               }

               this.bevvifzksdojbjnjvcy = this.bmolevdntakwiejupin.bavjubswhwkvrtoarqs();
               this.bhnulllzkhicmzdreut = this.bcnvrcngmtgkbwouewg < 9 ? this.bcnvrcngmtgkbwouewg : this.bbzlcnfhsrjgyymazzm;
               this.btbnikwekhnjeiorisn = this.bpktuddsicfaikyxukq.method_31548().method_5438(this.bcnvrcngmtgkbwouewg).method_7972();
               this.bqzxfjrjehxvqhwlryi = this.bpktuddsicfaikyxukq.method_31548().method_5438(this.bhnulllzkhicmzdreut).method_7972();
               this.bmpjsyuhhkdiesdzwhq = bjjgvjuycdfylyejgkz.bjpheldrdrcfamecawf();
               this.byppxalhyqbmjmcjzgw = this.bnlywxcxjvfksfvpuxu = false;
               this.bfnoqumqkvtfrugfybg = this.bvwyptlipuhpyqkiabx = -1L;
               this.brsahdderggpydmyqha = this.bcnvrcngmtgkbwouewg < 9
                  ? -1L
                  : bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(this.bpktuddsicfaikyxukq, this.bnmbleburdhovngptcr);
               if (this.bcnvrcngmtgkbwouewg >= 9 && this.brsahdderggpydmyqha < 0L) {
                  return bgkpnddqulluguzvmfg("Cannot observe the food inventory transfer");
               }

               this.bdtslgumduuzlwvmfcb = bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.EQUIP;
               this.buuqyiffkfhnuxttyna = this.bpktuddsicfaikyxukq.field_6012;
            }

            if (this.bmolevdntakwiejupin.bynbjgzgcihkvggelze()
               && this.bapgmflduiokhqfxqot.field_1755 == null
               && bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this.bjakejsfigqevcwfpbw)) {
               if (this.bdtslgumduuzlwvmfcb == bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.EQUIP) {
                  if (!this.byppxalhyqbmjmcjzgw
                     && this.bcfpuxispeuznnnukaq(this.bpktuddsicfaikyxukq.method_31548().method_5438(this.bcnvrcngmtgkbwouewg))
                     && !class_1799.method_7973(this.bpktuddsicfaikyxukq.method_31548().method_5438(this.bcnvrcngmtgkbwouewg), this.btbnikwekhnjeiorisn)) {
                     this.btbnikwekhnjeiorisn = this.bpktuddsicfaikyxukq.method_31548().method_5438(this.bcnvrcngmtgkbwouewg).method_7972();
                     if (this.bcnvrcngmtgkbwouewg >= 9) {
                        this.brsahdderggpydmyqha = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(this.bpktuddsicfaikyxukq, this.bnmbleburdhovngptcr);
                     }
                  }

                  if (this.byppxalhyqbmjmcjzgw
                     && this.bcnvrcngmtgkbwouewg >= 9
                     && !bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(
                        this.bpktuddsicfaikyxukq,
                        this.bnmbleburdhovngptcr,
                        this.brsahdderggpydmyqha,
                        bzkstwxwvmfnbzwwxya(this.bcnvrcngmtgkbwouewg),
                        this.bqzxfjrjehxvqhwlryi,
                        bzkstwxwvmfnbzwwxya(this.bhnulllzkhicmzdreut),
                        this.btbnikwekhnjeiorisn
                     )) {
                     return brdfxyarnwqpfjhpsor("Waiting for the received food inventory swap");
                  }

                  if (this.bpktuddsicfaikyxukq.method_31548().method_67532() != this.bhnulllzkhicmzdreut
                     || !class_1799.method_7973(this.bpktuddsicfaikyxukq.method_6047(), this.btbnikwekhnjeiorisn)) {
                     bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var8 = this.bmolevdntakwiejupin.bcqpcjqaynpybhuwhwc(this.bcnvrcngmtgkbwouewg);
                     if (var8.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED) {
                        this.bxxgsmyvidevkkoxpxf();
                        return bgkpnddqulluguzvmfg(var8.message());
                     }

                     this.byppxalhyqbmjmcjzgw = this.bcnvrcngmtgkbwouewg >= 9
                        && this.bpktuddsicfaikyxukq.method_31548().method_67532() == this.bhnulllzkhicmzdreut
                        && class_1799.method_7973(this.bpktuddsicfaikyxukq.method_6047(), this.btbnikwekhnjeiorisn);
                     return brdfxyarnwqpfjhpsor(var8.message());
                  }

                  if (this.bcnvrcngmtgkbwouewg >= 9
                     && !bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(
                        this.bpktuddsicfaikyxukq,
                        this.bnmbleburdhovngptcr,
                        this.brsahdderggpydmyqha,
                        bzkstwxwvmfnbzwwxya(this.bcnvrcngmtgkbwouewg),
                        this.bqzxfjrjehxvqhwlryi,
                        bzkstwxwvmfnbzwwxya(this.bhnulllzkhicmzdreut),
                        this.btbnikwekhnjeiorisn
                     )) {
                     return brdfxyarnwqpfjhpsor("Waiting for the received food inventory swap");
                  }

                  if (this.bpktuddsicfaikyxukq.field_6012 == this.buuqyiffkfhnuxttyna) {
                     return brdfxyarnwqpfjhpsor("Preparing the food slot");
                  }

                  this.bdtslgumduuzlwvmfcb = this.bnlywxcxjvfksfvpuxu
                     ? bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.RESTORE
                     : bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.READY;
               }

               if (this.bdtslgumduuzlwvmfcb != bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.READY
                  || var1 > 0 && this.bpktuddsicfaikyxukq.method_7344().method_7586() <= var1) {
                  if (this.bdtslgumduuzlwvmfcb == bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.READY) {
                     if (this.bfnoqumqkvtfrugfybg >= 0L) {
                        if (this.bdxhuqqfhatyujzyvbx()) {
                           this.bdtslgumduuzlwvmfcb = bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.RESTORE;
                           return brdfxyarnwqpfjhpsor("Received the earlier food consumption");
                        }

                        if (!this.bfgozbriowcctdnzwts()) {
                           this.bdtslgumduuzlwvmfcb = bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.VERIFY;
                           return brdfxyarnwqpfjhpsor("Reconciling the earlier food result");
                        }

                        this.bfnoqumqkvtfrugfybg = this.bvwyptlipuhpyqkiabx = -1L;
                     }

                     if (this.bpktuddsicfaikyxukq.field_6012 - this.bhoahytoukjkvzehjpr < 0) {
                        return brdfxyarnwqpfjhpsor("Waiting before retrying native food use");
                     }

                     if (!class_1799.method_7973(this.bpktuddsicfaikyxukq.method_6047(), this.btbnikwekhnjeiorisn)) {
                        this.bxxgsmyvidevkkoxpxf();
                        return bgkpnddqulluguzvmfg("The prepared food stack changed");
                     }

                     this.bfnoqumqkvtfrugfybg = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(this.bpktuddsicfaikyxukq, this.bnmbleburdhovngptcr);
                     if (this.bfnoqumqkvtfrugfybg < 0L) {
                        this.bxxgsmyvidevkkoxpxf();
                        return bgkpnddqulluguzvmfg("Cannot observe food consumption");
                     }

                     this.bjbedzgqykmkrsidxlh = this.bpktuddsicfaikyxukq.method_7344().method_7586();
                     this.bzvfsletjlhnteocwnu = this.btbnikwekhnjeiorisn.method_7972();
                     this.bzvfsletjlhnteocwnu.method_7939(Math.max(0, this.btbnikwekhnjeiorisn.method_7947() - 1));
                     class_1269 var5 = bjjgvjuycdfylyejgkz.bvtghxhpbjalandofex();
                     if (!var5.method_23665()
                        || !this.bpktuddsicfaikyxukq.method_6115()
                        || this.bpktuddsicfaikyxukq.method_6058() != class_1268.field_5808
                        || !this.bcfpuxispeuznnnukaq(this.bpktuddsicfaikyxukq.method_6030())) {
                        this.bhoahytoukjkvzehjpr = this.bpktuddsicfaikyxukq.field_6012 + 20;
                        return brdfxyarnwqpfjhpsor("Waiting for native food use");
                     }

                     this.bdtslgumduuzlwvmfcb = bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.EATING;
                     this.buuqyiffkfhnuxttyna = this.bpktuddsicfaikyxukq.field_6012;
                     this.beufrrpjgrnjxdfvpbo = true;
                     this.bapgmflduiokhqfxqot.field_1690.field_1904.method_23481(true);
                  }

                  if (this.bdtslgumduuzlwvmfcb == bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.EATING) {
                     if (this.bpktuddsicfaikyxukq.method_6115()) {
                        if (!this.bwzhpsltasskbpnvaad()) {
                           this.bxxgsmyvidevkkoxpxf();
                           return bgkpnddqulluguzvmfg("A different item owns active use");
                        }

                        this.bcnvrcngmtgkbwouewg();
                        return brdfxyarnwqpfjhpsor("Eating ordinary food");
                     }

                     this.baxziryilwncofnfaut();
                     this.bvwyptlipuhpyqkiabx = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(this.bpktuddsicfaikyxukq, this.bnmbleburdhovngptcr);
                     this.bdtslgumduuzlwvmfcb = bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.VERIFY;
                  }

                  if (this.bdtslgumduuzlwvmfcb == bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.VERIFY) {
                     boolean var6 = this.bdxhuqqfhatyujzyvbx();
                     if (!var6 && this.bfgozbriowcctdnzwts()) {
                        this.bdtslgumduuzlwvmfcb = bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.READY;
                        this.bhoahytoukjkvzehjpr = this.bpktuddsicfaikyxukq.field_6012 + 20;
                        return brdfxyarnwqpfjhpsor("Received unchanged food; retrying native use later");
                     }

                     if (!var6 && this.bpktuddsicfaikyxukq.field_6012 - this.buuqyiffkfhnuxttyna < 160) {
                        return brdfxyarnwqpfjhpsor("Waiting for received food inventory and hunger progress");
                     }

                     if (!var6) {
                        this.bhoahytoukjkvzehjpr = this.bpktuddsicfaikyxukq.field_6012 + 100;
                        this.bmapddxyiwjqvrazuxt = true;
                     }

                     this.bdtslgumduuzlwvmfcb = bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.RESTORE;
                  }

                  if (this.bdtslgumduuzlwvmfcb != bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.RESTORE) {
                     return brdfxyarnwqpfjhpsor("Preparing builder food");
                  } else if (this.bpktuddsicfaikyxukq.method_31548().method_67532() != this.bevvifzksdojbjnjvcy) {
                     bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var7 = this.bmolevdntakwiejupin.bcqpcjqaynpybhuwhwc(this.bevvifzksdojbjnjvcy);
                     return var7.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED
                        ? bgkpnddqulluguzvmfg(var7.message())
                        : brdfxyarnwqpfjhpsor("Restoring the builder hotbar selection");
                  } else {
                     this.bdtslgumduuzlwvmfcb = bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.IDLE;
                     this.bqzxfjrjehxvqhwlryi = class_1799.field_8037;
                     if (!this.bmapddxyiwjqvrazuxt) {
                        this.btbnikwekhnjeiorisn = this.bzvfsletjlhnteocwnu = class_1799.field_8037;
                     }

                     return bfblxrlrhyzmcxnvtix();
                  }
               } else {
                  this.bdtslgumduuzlwvmfcb = bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.RESTORE;
                  return brdfxyarnwqpfjhpsor("Restoring after hunger changed");
               }
            } else {
               this.bxxgsmyvidevkkoxpxf();
               return bgkpnddqulluguzvmfg("Food yielded to a pending world action or inventory transaction");
            }
         } else {
            this.bxxgsmyvidevkkoxpxf();
            return bgkpnddqulluguzvmfg("Food yielded to manual input, damage or another action");
         }
      }
   }

   private static int bhcptxmfkkfatanvrjg(class_1799 var0) {
      class_4174 var1 = (class_4174)var0.method_58694(class_9334.field_50075);
      return !var0.method_7960()
            && var1 != null
            && bxahwljbmfzjujmixyx.contains(bmsiagvvqmtpsklemjm.bkqwgsrictoqtiazwbn(var0))
            && class_1799.method_31577(var0, new class_1799(var0.method_7909()))
         ? var1.comp_2491()
         : 0;
   }

   public String bkctflqpmnptkckehdv(class_2338 var1, Predicate<class_2338> var2, bqxnpeqcjtzsnnivdcq var3) {
      if (!this.bnyczljgrgrtfjswnvo()) {
         return "";
      } else if (var3 == this.bscdlxcyuxpjvlocyoi && this.bpktuddsicfaikyxukq.field_6012 - this.bgrokcspnatwkmlepyn < 0) {
         return this.bhsvjtxjvxtcvyyqurl;
      } else {
         this.bscdlxcyuxpjvlocyoi = var3;
         this.bgrokcspnatwkmlepyn = this.bpktuddsicfaikyxukq.field_6012 + 100;
         this.bhsvjtxjvxtcvyyqurl = "";
         int var4 = 0;
         if (var3.bxbghiqqdgmulgswwjg()) {
            for (int var5 = 0; var5 < 36; var5++) {
               class_1799 var6 = this.bpktuddsicfaikyxukq.method_31548().method_5438(var5);
               if (var6.method_7909() instanceof class_1747 var7 && var7.method_7711() instanceof class_2480) {
                  class_2371 var16 = class_2371.method_10213(27, class_1799.field_8037);
                  ((class_9288)var6.method_58695(class_9334.field_49622, class_9288.field_49334)).method_57492(var16);

                  for (class_1799 var10 : var16) {
                     if (bhcptxmfkkfatanvrjg(var10) > var4) {
                        var4 = bhcptxmfkkfatanvrjg(var10);
                        this.bhsvjtxjvxtcvyyqurl = bmsiagvvqmtpsklemjm.bkqwgsrictoqtiazwbn(var10);
                     }
                  }
               }
            }
         }

         if (var3.bpopunmxzqbtvbuzjmx()) {
            byte var13 = 12;
            byte var14 = 4;

            for (class_2338 var17 : class_2338.method_10097(var1.method_10069(-var13, -var14, -var13), var1.method_10069(var13, var14, var13))) {
               if (bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(this.bnmbleburdhovngptcr, var17)
                  && var2.test(var17)
                  && var3.bghnyqmsipbfbcztnyh(this.bnmbleburdhovngptcr.method_8320(var17).method_26204() instanceof class_2480)) {
                  bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var18 = bytteyvhngibwugnnoe.boqdqcsleionnxvtguc(var17);
                  if (var18 != null && (var18.partner() == null || var2.test(var18.partner()))) {
                     bkrdhceilmpkebderhj.benumylyzzmtucdkghr var19 = bytteyvhngibwugnnoe.bkctflqpmnptkckehdv(var17, 120.0);
                     if (var19 != null) {
                        for (int var11 = 0; var11 < Math.min(var19.origin().slots(), var19.items().size()); var11++) {
                           class_1799 var12 = (class_1799)var19.items().get(var11);
                           if (bhcptxmfkkfatanvrjg(var12) > var4) {
                              var4 = bhcptxmfkkfatanvrjg(var12);
                              this.bhsvjtxjvxtcvyyqurl = bmsiagvvqmtpsklemjm.bkqwgsrictoqtiazwbn(var12);
                           }
                        }
                     }
                  }
               }
            }
         }

         return this.bhsvjtxjvxtcvyyqurl;
      }
   }

   public void bxxgsmyvidevkkoxpxf() {
      if (this.bnyczljgrgrtfjswnvo()
         && this.bdtslgumduuzlwvmfcb != bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.IDLE
         && this.bfnoqumqkvtfrugfybg >= 0L
         && !this.bdxhuqqfhatyujzyvbx()
         && !this.bfgozbriowcctdnzwts()) {
         if (this.bvwyptlipuhpyqkiabx < 0L) {
            this.bvwyptlipuhpyqkiabx = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(this.bpktuddsicfaikyxukq, this.bnmbleburdhovngptcr);
         }

         this.bmapddxyiwjqvrazuxt = true;
      }

      this.bolbrxnhqeecbvbbrnh();
      if (this.bnyczljgrgrtfjswnvo() && this.bpktuddsicfaikyxukq.method_31548().method_67532() == this.bmolevdntakwiejupin.bavjubswhwkvrtoarqs()) {
         this.bnlywxcxjvfksfvpuxu = true;
         this.bmpjsyuhhkdiesdzwhq = bjjgvjuycdfylyejgkz.bjpheldrdrcfamecawf();
         if (this.bdtslgumduuzlwvmfcb != bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.IDLE
            && (this.bdtslgumduuzlwvmfcb != bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.EQUIP || !this.byppxalhyqbmjmcjzgw)) {
            this.bdtslgumduuzlwvmfcb = bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.RESTORE;
         }
      } else {
         this.bdtslgumduuzlwvmfcb = bnpljpcmjbfqvzuxwpm.benumylyzzmtucdkghr.IDLE;
      }
   }

   private static bnpljpcmjbfqvzuxwpm.bfxqezogxjgsojjjzvw bfblxrlrhyzmcxnvtix() {
      return new bnpljpcmjbfqvzuxwpm.bfxqezogxjgsojjjzvw(bnpljpcmjbfqvzuxwpm.bkctflqpmnptkckehdv.PASS, "", "");
   }

   private static bnpljpcmjbfqvzuxwpm.bfxqezogxjgsojjjzvw brdfxyarnwqpfjhpsor(String var0) {
      return new bnpljpcmjbfqvzuxwpm.bfxqezogxjgsojjjzvw(bnpljpcmjbfqvzuxwpm.bkctflqpmnptkckehdv.WORKING, var0, "");
   }

   private static bnpljpcmjbfqvzuxwpm.bfxqezogxjgsojjjzvw bgkpnddqulluguzvmfg(String var0) {
      return new bnpljpcmjbfqvzuxwpm.bfxqezogxjgsojjjzvw(bnpljpcmjbfqvzuxwpm.bkctflqpmnptkckehdv.FAILED, var0, "");
   }

   private static enum benumylyzzmtucdkghr {
      IDLE,
      EQUIP,
      READY,
      EATING,
      VERIFY,
      RESTORE;
   }

   public record bfxqezogxjgsojjjzvw(bnpljpcmjbfqvzuxwpm.bkctflqpmnptkckehdv kind, String message, String item) {
   }

   public static enum bkctflqpmnptkckehdv {
      PASS,
      WORKING,
      NEED_FOOD,
      FAILED;
   }
}
