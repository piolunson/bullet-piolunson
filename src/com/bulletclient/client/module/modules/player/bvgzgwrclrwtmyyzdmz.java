package com.bulletclient.client.module.modules.player;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import com.bulletclient.client.mixin.accessor.ContainerScreenAccessor;
import com.bulletclient.client.util.bficlnrxisjppaayhil;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1844;
import net.minecraft.class_304;
import net.minecraft.class_3675;
import net.minecraft.class_437;
import net.minecraft.class_490;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9334;

public final class bvgzgwrclrwtmyyzdmz extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final int bqdndeyzmrnjuoxgght = 9;
   private static final int bmhdcdyhxcoedvnsdci = 35;
   private static final int bbhncitduqinucwagsp = 36;
   private static final int bomyvzfzusxsgsxtava = 44;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bpwbljhjjwiybqhsvtf = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Auto", "Auto", "Hover")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzqhiumgcsummsuczik = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Hotbar", "hotbar_slots", 511.0, 0.0, 511.0, true, 1.0)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmxtlsldyeqexjfnrsy = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Delay", 100.0, 50.0, 500.0, true)
   );
   private bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv bzicumyfttagpxkeztc;
   private class_437 brdccvjdakwqgmtcnxx;
   private class_746 bxzhmshwgjursjoolfz;
   private int boihzpcdgnbbucumkbp;
   private class_746 bcjtntxetsdjzvuxkdd;
   private int bzmyzxgrbujyxohbfcm;
   private long bfhdrqkzllbuslphqnv;
   private long btipubpbrnwzsfdnbui;
   private boolean bkdgzsjnwqvkoboeusl;
   private String bnfiksxhvqhbkefhdec = "Open your inventory";

   public bvgzgwrclrwtmyyzdmz() {
      super(
         "PotRefill",
         "Refills empty hotbar slots with healing splash potions from the open inventory",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      this.bzqhiumgcsummsuczik.bsyfbbcmziiejvzepzp(true);
      this.bxlrbwggitbjmynjyzm(-1);
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bugxbcuoyyqdwvqspud();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bugxbcuoyyqdwvqspud();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bxanmmhnpahbrczmxmt(System.nanoTime());
   }

   private void bxanmmhnpahbrczmxmt(long var1) {
      if (this.brdccvjdakwqgmtcnxx != null && this.brdccvjdakwqgmtcnxx != this.bxlmatrogqhhngijwkl.field_1755) {
         this.brdccvjdakwqgmtcnxx = null;
      }

      if (this.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl.field_1755 instanceof class_490 var3 && this.benumylyzzmtucdkghr(var3)) {
         if (!this.bkctflqpmnptkckehdv(this.bzicumyfttagpxkeztc)) {
            this.bzicumyfttagpxkeztc = new bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bxlmatrogqhhngijwkl.field_1761,
               this.bxlmatrogqhhngijwkl.method_1562(),
               var3,
               this.bxlmatrogqhhngijwkl.field_1724.field_7498,
               this.bxlmatrogqhhngijwkl.field_1724.field_7498.field_7763,
               this.bpwbljhjjwiybqhsvtf.bftnhtyrririhlmzfns()
            );
            this.bfhdrqkzllbuslphqnv = var1;
         }

         if (this.bxzhmshwgjursjoolfz != this.bxlmatrogqhhngijwkl.field_1724 || this.bxlmatrogqhhngijwkl.field_1724.field_6012 > this.boihzpcdgnbbucumkbp) {
            this.bxzhmshwgjursjoolfz = this.bxlmatrogqhhngijwkl.field_1724;
            this.boihzpcdgnbbucumkbp = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
            if (this.brdccvjdakwqgmtcnxx == var3) {
               this.bnfiksxhvqhbkefhdec = "Paused: close and reopen your inventory";
            } else if (this.bbredfhjblzrdtccetv()) {
               this.bnfiksxhvqhbkefhdec = "Waiting for the current inventory action";
            } else {
               long var10 = Math.max(50, this.bmxtlsldyeqexjfnrsy.bgchnprwtirmjdwzuhn()) * 1000000L;
               if (var1 - this.bfhdrqkzllbuslphqnv >= var10
                  && (
                     !this.bkdgzsjnwqvkoboeusl
                        || var1 - this.btipubpbrnwzsfdnbui >= var10
                           && (
                              this.bcjtntxetsdjzvuxkdd != this.bxlmatrogqhhngijwkl.field_1724
                                 || this.bxlmatrogqhhngijwkl.field_1724.field_6012 > this.bzmyzxgrbujyxohbfcm
                           )
                  )) {
                  bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv var6 = this.bzicumyfttagpxkeztc;
                  bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr var7 = this.benumylyzzmtucdkghr(var6);
                  if (var7 == null) {
                     this.bnfiksxhvqhbkefhdec = this.bpwbljhjjwiybqhsvtf.bzasaihdbjxonxhsoky("Hover")
                        ? "Hover a healing splash potion; an empty hotbar slot is required"
                        : "Waiting for healing splash potions and an empty hotbar slot";
                  } else if (this.bkctflqpmnptkckehdv(var6) && this.bkctflqpmnptkckehdv(var6, var7) && !this.bbredfhjblzrdtccetv()) {
                     this.bkdgzsjnwqvkoboeusl = true;
                     this.bcjtntxetsdjzvuxkdd = this.bxlmatrogqhhngijwkl.field_1724;
                     this.bzmyzxgrbujyxohbfcm = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
                     this.btipubpbrnwzsfdnbui = var1;

                     try {
                        var6.gameMode().method_2906(var6.containerId(), var7.sourceIndex(), var7.destinationIndex() - 36, class_1713.field_7791, var6.player());
                     } catch (RuntimeException var9) {
                        this.bfxqezogxjgsojjjzvw(var6);
                        return;
                     }

                     if (this.bkctflqpmnptkckehdv(var6)
                        && var6.menu().field_7761.get(var7.sourceIndex()) == var7.source()
                        && var6.menu().field_7761.get(var7.destinationIndex()) == var7.destination()
                        && var7.source().method_7677().method_7960()
                        && class_1799.method_7973(var7.destination().method_7677(), var7.expected())) {
                        this.bnfiksxhvqhbkefhdec = "Refilled a healing splash potion";
                     } else {
                        this.bfxqezogxjgsojjjzvw(var6);
                     }
                  }
               } else {
                  this.bnfiksxhvqhbkefhdec = "Waiting for refill delay";
               }
            }
         }
      } else {
         this.bugxbcuoyyqdwvqspud();
      }
   }

   private boolean benumylyzzmtucdkghr(class_490 var1) {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && var1.method_17577() == this.bxlmatrogqhhngijwkl.field_1724.field_7498
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.bxlmatrogqhhngijwkl.field_1724.field_7498
         && this.bxlmatrogqhhngijwkl.field_1724.field_7498.field_7761.size() > 44
         && this.bxlmatrogqhhngijwkl.field_1724.field_7498.method_34255().method_7960();
   }

   private boolean bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv var1) {
      return var1 != null
         && this.bzicumyfttagpxkeztc == var1
         && this.bxlmatrogqhhngijwkl.field_1724 == var1.player()
         && this.bxlmatrogqhhngijwkl.field_1687 == var1.level()
         && this.bxlmatrogqhhngijwkl.field_1761 == var1.gameMode()
         && this.bxlmatrogqhhngijwkl.method_1562() == var1.connection()
         && this.bxlmatrogqhhngijwkl.field_1755 == var1.screen()
         && this.benumylyzzmtucdkghr(var1.screen())
         && this.bxlmatrogqhhngijwkl.field_1724.field_7498 == var1.menu()
         && var1.menu().field_7763 == var1.containerId()
         && this.bpwbljhjjwiybqhsvtf.bzasaihdbjxonxhsoky(var1.mode());
   }

   private bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr benumylyzzmtucdkghr(bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv var1) {
      int var2 = -1;
      if (this.bpwbljhjjwiybqhsvtf.bzasaihdbjxonxhsoky("Hover")) {
         class_1735 var3 = ((ContainerScreenAccessor)var1.screen())
            .bullet$getHoveredSlot(
               this.bxlmatrogqhhngijwkl.field_1729.method_68879(this.bxlmatrogqhhngijwkl.method_22683()),
               this.bxlmatrogqhhngijwkl.field_1729.method_68883(this.bxlmatrogqhhngijwkl.method_22683())
            );

         for (int var4 = 9; var4 <= 35; var4++) {
            if (var1.menu().field_7761.get(var4) == var3 && this.bkctflqpmnptkckehdv(var1, var4)) {
               var2 = var4;
               break;
            }
         }
      } else {
         for (int var7 = 9; var7 <= 35; var7++) {
            if (this.bkctflqpmnptkckehdv(var1, var7)) {
               var2 = var7;
               break;
            }
         }
      }

      if (var2 < 0) {
         return null;
      } else {
         class_1735 var8 = (class_1735)var1.menu().field_7761.get(var2);
         class_1799 var9 = var8.method_7677().method_7972();

         for (int var5 = 36; var5 <= 44; var5++) {
            class_1735 var6 = (class_1735)var1.menu().field_7761.get(var5);
            if (this.bkctflqpmnptkckehdv(var1, var5, var9)) {
               return new bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr(var2, var5, var8, var6, var9);
            }
         }

         return null;
      }
   }

   private boolean bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv var1, int var2) {
      if (var2 >= 9 && var2 <= 35) {
         class_1735 var3 = (class_1735)var1.menu().field_7761.get(var2);
         return this.bkctflqpmnptkckehdv(var1, var3, var2) && var3.method_7682() && var3.method_7674(var1.player()) && bxqegnymqbwnrqvpjqo(var3.method_7677());
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv var1, int var2, class_1799 var3) {
      if (var2 >= 36 && var2 <= 44) {
         if (!bficlnrxisjppaayhil.bcebykedvxwksxbvczp(this.bzqhiumgcsummsuczik.bgchnprwtirmjdwzuhn(), var2 - 36)) {
            return false;
         } else {
            class_1735 var4 = (class_1735)var1.menu().field_7761.get(var2);
            return this.bkctflqpmnptkckehdv(var1, var4, var2 - 36)
               && var4.method_7682()
               && var4.method_7677().method_7960()
               && var4.method_7680(var3)
               && var3.method_7947() <= var4.method_7676(var3);
         }
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv var1, bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr var2) {
      return var1.menu().field_7761.get(var2.sourceIndex()) == var2.source()
         && var1.menu().field_7761.get(var2.destinationIndex()) == var2.destination()
         && this.bkctflqpmnptkckehdv(var1, var2.sourceIndex())
         && class_1799.method_7973(var2.source().method_7677(), var2.expected())
         && this.bkctflqpmnptkckehdv(var1, var2.destinationIndex(), var2.expected());
   }

   private boolean bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv var1, class_1735 var2, int var3) {
      return var2.field_7871 == var1.player().method_31548() && var2.method_34266() == var3;
   }

   private static boolean bxqegnymqbwnrqvpjqo(class_1799 var0) {
      if (!var0.method_7960() && var0.method_31574(class_1802.field_8436)) {
         class_1844 var1 = (class_1844)var0.method_58694(class_9334.field_49651);
         if (var1 == null) {
            return false;
         } else {
            boolean var2 = false;

            for (class_1293 var4 : var1.method_57397()) {
               if (!var4.method_5579().equals(class_1294.field_5915) || var4.method_5578() < 0 || var4.method_5578() > 1) {
                  return false;
               }

               var2 = true;
            }

            return var2;
         }
      } else {
         return false;
      }
   }

   private boolean bbredfhjblzrdtccetv() {
      if (brtrqdjaojhkiehriqq.bfjaiivbrgrehccgryb()) {
         return true;
      } else {
         bvvjsfohvxmiundfxqx var1 = bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
         if (var1 != null && var1.bykvcgbspnnsftomkng()) {
            return true;
         } else {
            com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
               .bxdxhihvtwqgjhczqsu("InventorySorter");
            if (var2 != null && var2.blnkycjhotsdbmeggss()) {
               return true;
            } else {
               com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw var3 = com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw.bygtulsjgbsqftvtjzq();
               if (var3 == null) {
                  return false;
               } else {
                  return var3.busdwrbbhssrwpltfkl()
                     ? true
                     : var3.blnkycjhotsdbmeggss()
                        && (
                           var3.bekojfbgwtaepmklxhk(this.bxlmatrogqhhngijwkl.field_1724)
                              || this.bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1690.field_1894)
                              || this.bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1690.field_1881)
                              || this.bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1690.field_1913)
                              || this.bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1690.field_1849)
                              || this.bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1690.field_1903)
                              || this.bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1690.field_1832)
                              || this.bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1690.field_1867)
                        );
               }
            }
         }
      }
   }

   private boolean bvgzgwrclrwtmyyzdmz(class_304 var1) {
      int var2 = ((KeyMappingAccessor)var1).getKey().method_1444();
      return var2 >= 0 && class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), var2);
   }

   private void bfxqezogxjgsojjjzvw(bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv var1) {
      this.brdccvjdakwqgmtcnxx = var1.screen();
      this.bnfiksxhvqhbkefhdec = "Paused: close and reopen your inventory";
   }

   private void bugxbcuoyyqdwvqspud() {
      this.bzicumyfttagpxkeztc = null;
      this.bnfiksxhvqhbkefhdec = "Open your inventory";
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bnfiksxhvqhbkefhdec;
   }

   private record benumylyzzmtucdkghr(int sourceIndex, int destinationIndex, class_1735 source, class_1735 destination, class_1799 expected) {
   }

   private record bkctflqpmnptkckehdv(
      class_746 player, class_638 level, class_636 gameMode, class_634 connection, class_490 screen, class_1703 menu, int containerId, String mode
   ) {
   }
}
