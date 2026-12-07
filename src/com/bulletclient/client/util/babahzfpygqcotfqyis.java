package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;
import net.minecraft.class_1542;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2371;
import net.minecraft.class_238;
import net.minecraft.class_2480;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_465;
import net.minecraft.class_7923;
import net.minecraft.class_9288;
import net.minecraft.class_9334;

public final class babahzfpygqcotfqyis {
   private final Object boppvnwagxupylkdpwr;
   private final babahzfpygqcotfqyis.bkctflqpmnptkckehdv blkesrrnbupzywuqnuq;
   private final class_310 bmlilibuedadkqzhzba = class_310.method_1551();
   private final Set<class_2338> bqctnjbzztffbfwvpei = new HashSet();
   private final Set<Integer> bijgwkpcfhtepkfjhvl = new HashSet();
   private String item = "";
   private int bnsomuvoknrlwqayluq;
   private int bcpjeuymohdxpkynwbz;
   private int bijgzcbgemabmvmfzep;
   private int bkblhcgvkctqyvjvkwz = -1;
   private int bnbkjjhamhyjsharmae;
   private int bvwxvnakgslbystgdqu;
   private long bgbczxjiqnefdvultiy = -1L;
   private boolean btiqkwgxxofhsylfcqi;
   private Set<Integer> bodcnzxakpjhxciwwmb;
   private boolean bqqvtcgexypqiepmvno;
   private boolean boszedivspialgvzxad;
   private boolean badzzswakcndogvncro;
   private boolean bfxgdiuzptpaazeiczw;
   private boolean bvfbvrcwbofdeiiafqs;
   private boolean bxdgippedorwikutvfi;
   private boolean bbqufbzmotyrhytyujv;
   private int bqmybixpuooidsgcwye;
   private class_2338 source;
   private class_2338 bdtpbwsxcddjhradmvs;
   private class_2338 bfuxtynivsozffwgrkz;
   private class_1799 budvlygresvmgaeobqi = class_1799.field_8037;
   private class_1799 bavsgjdgpcanemrpvjy = class_1799.field_8037;
   private int bhcnfkszwpkyzsnnqrg = -1;
   private int blzveefvxrolhtbuhzc;
   private long buocpmbweiiuewzyphe;
   private long bkexfctmtedbejmacmn;
   private bxdxhihvtwqgjhczqsu beuufevgexfuyuaouyr;
   private bxdxhihvtwqgjhczqsu.bkctflqpmnptkckehdv bwatayflscrqrpgopse;
   private bvadtgpruvqrxlsqmkd bzcwskhuwzmyvchqtta;
   private bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx bnyuyjycyvpzeracocp;
   private bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx bxclsvhdkiauicaruyd;
   private Set<Integer> btdpghoisjrwkykbazo = Set.of();

   public babahzfpygqcotfqyis(Object var1, babahzfpygqcotfqyis.bkctflqpmnptkckehdv var2) {
      this.boppvnwagxupylkdpwr = var1;
      this.blkesrrnbupzywuqnuq = var2;
   }

   public boolean busy() {
      return this.boszedivspialgvzxad;
   }

   public boolean bhwezstzghzqtclxwdc() {
      return this.beuufevgexfuyuaouyr != null && this.beuufevgexfuyuaouyr.bhwezstzghzqtclxwdc()
         || this.bbqufbzmotyrhytyujv && bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx(this.boppvnwagxupylkdpwr, this.bxclsvhdkiauicaruyd);
   }

   public class_2338 bzihjlvrtzcsqzpemmx() {
      return this.bdtpbwsxcddjhradmvs;
   }

   public babahzfpygqcotfqyis.benumylyzzmtucdkghr bkctflqpmnptkckehdv(String var1, int var2, boolean var3) {
      if (!this.boszedivspialgvzxad) {
         this.item = var1;
         this.bnsomuvoknrlwqayluq = Math.max(1, var2);
         this.bqqvtcgexypqiepmvno = var3;
         this.bcpjeuymohdxpkynwbz = this.bgcwxjkavapwgrndxbe(this.item);
         this.bijgzcbgemabmvmfzep = this.bnsomuvoknrlwqayluq;
         this.bkblhcgvkctqyvjvkwz = -1;
         this.bodcnzxakpjhxciwwmb = null;
         this.bnbkjjhamhyjsharmae = 0;
         this.bvwxvnakgslbystgdqu = 0;
         this.bqctnjbzztffbfwvpei.clear();
         this.bijgwkpcfhtepkfjhvl.clear();
         this.boszedivspialgvzxad = true;
      } else if (!this.item.equals(var1) || this.bqqvtcgexypqiepmvno != var3) {
         return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, "A previous material withdrawal still needs cleanup");
      }

      return this.bwqgxehyrdjrhkamybu();
   }

   public babahzfpygqcotfqyis.benumylyzzmtucdkghr bwqgxehyrdjrhkamybu() {
      if (!this.boszedivspialgvzxad) {
         return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.DONE, "Materials ready");
      } else if (!this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().bnyczljgrgrtfjswnvo()) {
         return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, "World changed while collecting supplies");
      } else {
         if (this.beuufevgexfuyuaouyr != null && this.beuufevgexfuyuaouyr.bhwezstzghzqtclxwdc() && this.source != null) {
            this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().bvgzgwrclrwtmyyzdmz(this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().bvophianfmxfommakaa(this.source));
         }

         if (this.bbqufbzmotyrhytyujv
            && bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx(this.boppvnwagxupylkdpwr, this.bxclsvhdkiauicaruyd)
            && this.bdtpbwsxcddjhradmvs != null) {
            this.blkesrrnbupzywuqnuq
               .bicmvmimifigihhqnyk()
               .bvgzgwrclrwtmyyzdmz(this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().bvophianfmxfommakaa(this.bdtpbwsxcddjhradmvs));
         }

         if (!this.bxdgippedorwikutvfi && this.btiqkwgxxofhsylfcqi) {
            long var1 = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(this.bmlilibuedadkqzhzba.field_1724, this.bmlilibuedadkqzhzba.field_1687);
            if (var1 <= this.bgbczxjiqnefdvultiy) {
               return bkctflqpmnptkckehdv(
                  babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting for received free inventory space; the withdrawal is retained"
               );
            }

            this.btiqkwgxxofhsylfcqi = false;
            this.bvwxvnakgslbystgdqu = 0;
         }

         if (this.bmlilibuedadkqzhzba.field_1724.field_6012 - this.bqmybixpuooidsgcwye < 0) {
            return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting to retry supply access");
         } else if (this.bxdgippedorwikutvfi) {
            return this.bwgiplhgaoaqujklbgg();
         } else if (this.badzzswakcndogvncro || this.bfxgdiuzptpaazeiczw) {
            return this.bqhaocwarfngeiqvync();
         } else if (this.bmlilibuedadkqzhzba.field_1724.field_6012 - this.bvwxvnakgslbystgdqu < 0) {
            return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting before retrying supply capacity");
         } else if (this.source == null && this.bhcnfkszwpkyzsnnqrg < 0 && !this.buxyvdqgzmmvsortrmb()) {
            this.boszedivspialgvzxad = false;
            return bkctflqpmnptkckehdv(
               babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.MISSING, "Missing " + this.item + " in " + this.blkesrrnbupzywuqnuq.bgeeqoxxjfvvcrwzxyq().label()
            );
         } else {
            if (this.bhcnfkszwpkyzsnnqrg >= 0 && this.bdtpbwsxcddjhradmvs == null) {
               if (this.bfuxtynivsozffwgrkz == null) {
                  this.bfuxtynivsozffwgrkz = this.blkesrrnbupzywuqnuq.bzfultalqfnpzjtnvlc();
               }

               class_2338 var4 = this.bfuxtynivsozffwgrkz;
               if (var4 == null) {
                  this.bqmybixpuooidsgcwye = this.bmlilibuedadkqzhzba.field_1724.field_6012 + 20;
                  return bkctflqpmnptkckehdv(
                     babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting for a clear, supported place outside the build for the carried shulker"
                  );
               }

               if (this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().bynbjgzgcihkvggelze()
                  && !class_1799.method_31577(this.bmlilibuedadkqzhzba.field_1724.method_6047(), this.budvlygresvmgaeobqi)) {
                  int var8 = -1;

                  for (int var9 = 0; var9 < 36; var9++) {
                     if (class_1799.method_31577(this.bmlilibuedadkqzhzba.field_1724.method_31548().method_5438(var9), this.budvlygresvmgaeobqi)) {
                        var8 = var9;
                        break;
                     }
                  }

                  if (var8 < 0) {
                     return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, "The selected supply shulker changed before placement");
                  }

                  bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var10 = this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().bcqpcjqaynpybhuwhwc(var8);
                  if (var10.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED) {
                     return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, var10.message());
                  }

                  return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, var10.message());
               }

               class_2680 var2 = bmsiagvvqmtpsklemjm.bvkoqxjmaylrctwytgg(bmsiagvvqmtpsklemjm.bkqwgsrictoqtiazwbn(this.budvlygresvmgaeobqi) + "[facing=up]");
               bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var3 = this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().benumylyzzmtucdkghr(var4, var2, true);
               if (var3.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT) {
                  return this.benumylyzzmtucdkghr("supply-box-place", var4, true);
               }

               if (var3.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED || var3.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NEED_ITEM) {
                  return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, "Could not place the selected supply shulker: " + var3.message());
               }

               if (var3.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
                  return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, var3.message());
               }

               this.source = this.bdtpbwsxcddjhradmvs = var4.method_10062();
            }

            if (this.beuufevgexfuyuaouyr == null) {
               this.beuufevgexfuyuaouyr = new bxdxhihvtwqgjhczqsu(this.boppvnwagxupylkdpwr, this::bhchzcpptyvoksmewkr);
            }

            if (this.beuufevgexfuyuaouyr.blmxiusrvxqabqbxzwm()) {
               if (this.bnyuyjycyvpzeracocp == null) {
                  if (!bzjtgsqmhfsoakmwffy.bvpbavapeyrjuwbhusa()) {
                     return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting for the previous native container response");
                  }

                  this.bnyuyjycyvpzeracocp = bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr(this.boppvnwagxupylkdpwr, "supply:" + this.source.method_10063());
               }

               bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var7 = this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().bcudvbdttacvnqiwvuu(this.source);
               if (bzjtgsqmhfsoakmwffy.bkctflqpmnptkckehdv(this.boppvnwagxupylkdpwr, this.bnyuyjycyvpzeracocp)) {
                  this.bxclsvhdkiauicaruyd = this.bnyuyjycyvpzeracocp;
                  this.beuufevgexfuyuaouyr.bkctflqpmnptkckehdv(this.bnyuyjycyvpzeracocp);
                  this.bnyuyjycyvpzeracocp = null;
                  return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting for the received supply container");
               } else if (var7.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT) {
                  if (!bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr(this.boppvnwagxupylkdpwr, this.bnyuyjycyvpzeracocp)) {
                     return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting for the unresolved native supply interaction");
                  } else {
                     this.bnyuyjycyvpzeracocp = null;
                     return this.benumylyzzmtucdkghr("supply-open", this.source, true);
                  }
               } else {
                  return var7.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED
                     ? bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, var7.message())
                     : bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Opening supply container at " + this.source.method_23854());
               }
            } else {
               this.beuufevgexfuyuaouyr.bluuiquyrxnbqhimaxv();
               if (this.beuufevgexfuyuaouyr.bmqlibehzqxezwdxufh() == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_REOPEN) {
                  this.bnyuyjycyvpzeracocp = null;
                  return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Reopening supplies to verify the received inventory");
               } else if (this.beuufevgexfuyuaouyr.bmqlibehzqxezwdxufh() == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.COMPLETE) {
                  if (this.bdtpbwsxcddjhradmvs != null && !this.bnlrqetptyvxsyxilvg()) {
                     return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, "The verified supply snapshot is no longer available");
                  } else if (this.beuufevgexfuyuaouyr.bplhdgtyugdracryfgw()
                     && this.bmlilibuedadkqzhzba.field_1724.field_7512 == this.bmlilibuedadkqzhzba.field_1724.field_7498) {
                     boolean var6 = !this.bqqvtcgexypqiepmvno
                        && this.bkblhcgvkctqyvjvkwz >= 0
                        && this.bgcwxjkavapwgrndxbe(this.item) < this.bkblhcgvkctqyvjvkwz;
                     if (var6) {
                        this.bqctnjbzztffbfwvpei.add(this.source);
                     }

                     this.beuufevgexfuyuaouyr = null;
                     this.bnyuyjycyvpzeracocp = null;
                     this.bwatayflscrqrpgopse = null;
                     this.bzcwskhuwzmyvchqtta = null;
                     if (this.bdtpbwsxcddjhradmvs != null) {
                        this.bvfbvrcwbofdeiiafqs = var6;
                        this.bfxgdiuzptpaazeiczw = true;
                        return this.bqhaocwarfngeiqvync();
                     } else if (var6) {
                        this.source = null;
                        return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Filling remaining stock from another allowed source");
                     } else {
                        this.baslxqtbkepyphpwjjd();
                        return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.DONE, "Requested materials verified");
                     }
                  } else {
                     return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Finishing the owned supply menu");
                  }
               } else if (this.beuufevgexfuyuaouyr.bmqlibehzqxezwdxufh() == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.FAILED
                  && this.beuufevgexfuyuaouyr.reason().equals("Builder stock goal already reached")) {
                  if (this.bdtpbwsxcddjhradmvs != null && !this.bnlrqetptyvxsyxilvg()) {
                     return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, "Cannot verify the remaining supply box");
                  } else if (!this.bzfhrpufbcuhgxsonha()) {
                     return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Finishing the owned supply menu");
                  } else {
                     this.beuufevgexfuyuaouyr = null;
                     this.bnyuyjycyvpzeracocp = null;
                     this.bwatayflscrqrpgopse = null;
                     this.bzcwskhuwzmyvchqtta = null;
                     if (this.bdtpbwsxcddjhradmvs != null) {
                        this.bvfbvrcwbofdeiiafqs = false;
                        this.bfxgdiuzptpaazeiczw = true;
                        return this.bqhaocwarfngeiqvync();
                     } else {
                        this.baslxqtbkepyphpwjjd();
                        return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.DONE, "Requested stock is already carried");
                     }
                  }
               } else if (this.beuufevgexfuyuaouyr.bmqlibehzqxezwdxufh() == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_SPACE
                  || this.beuufevgexfuyuaouyr.bmqlibehzqxezwdxufh() == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.FAILED
                     && this.beuufevgexfuyuaouyr.reason().startsWith("Free a main-inventory slot")) {
                  if (this.bmlilibuedadkqzhzba.field_1724.field_7512.method_34255().method_7960()) {
                     boolean var5 = this.beuufevgexfuyuaouyr.bmqlibehzqxezwdxufh() == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_SPACE
                        ? this.beuufevgexfuyuaouyr.bplhdgtyugdracryfgw()
                        : this.bzfhrpufbcuhgxsonha();
                     if (var5 && this.bmlilibuedadkqzhzba.field_1724.field_7512 == this.bmlilibuedadkqzhzba.field_1724.field_7498) {
                        this.beuufevgexfuyuaouyr = null;
                        this.bnyuyjycyvpzeracocp = null;
                        this.bwatayflscrqrpgopse = null;
                        this.bzcwskhuwzmyvchqtta = null;
                        this.bodcnzxakpjhxciwwmb = null;
                        this.bnbkjjhamhyjsharmae = 0;
                        this.bvwxvnakgslbystgdqu = this.bmlilibuedadkqzhzba.field_1724.field_6012 + 20;
                        this.bgbczxjiqnefdvultiy = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(
                           this.bmlilibuedadkqzhzba.field_1724, this.bmlilibuedadkqzhzba.field_1687
                        );
                        this.btiqkwgxxofhsylfcqi = true;
                     }
                  }

                  return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting for free supply space; current ownership is retained");
               } else if (this.beuufevgexfuyuaouyr.bmqlibehzqxezwdxufh() == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.FAILED
                  && this.beuufevgexfuyuaouyr.reason().startsWith("No requested material")) {
                  if (this.bdtpbwsxcddjhradmvs != null && !this.bnlrqetptyvxsyxilvg()) {
                     return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, "Cannot verify the remaining shulker contents");
                  } else {
                     if (this.bmlilibuedadkqzhzba.field_1724.field_7512.method_34255().method_7960()) {
                        bjjgvjuycdfylyejgkz.boinvkweauyqhdjqlpb();
                     }

                     if (this.bmlilibuedadkqzhzba.field_1724.field_7512 != this.bmlilibuedadkqzhzba.field_1724.field_7498) {
                        return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, this.beuufevgexfuyuaouyr.reason());
                     } else {
                        bzjtgsqmhfsoakmwffy.bxqegnymqbwnrqvpjqo(this.boppvnwagxupylkdpwr);
                        this.beuufevgexfuyuaouyr = null;
                        this.bnyuyjycyvpzeracocp = null;
                        this.bwatayflscrqrpgopse = null;
                        if (this.bdtpbwsxcddjhradmvs != null) {
                           this.bvfbvrcwbofdeiiafqs = true;
                           this.bfxgdiuzptpaazeiczw = true;
                           return this.bqhaocwarfngeiqvync();
                        } else {
                           this.bqctnjbzztffbfwvpei.add(this.source);
                           this.source = null;
                           return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Checking another supply container");
                        }
                     }
                  }
               } else {
                  return this.beuufevgexfuyuaouyr.bmqlibehzqxezwdxufh() == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.FAILED
                     ? bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, this.beuufevgexfuyuaouyr.reason())
                     : bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, this.beuufevgexfuyuaouyr.reason());
               }
            }
         }
      }
   }

   private bxdxhihvtwqgjhczqsu.bkctflqpmnptkckehdv bhchzcpptyvoksmewkr(class_1703 var1) {
      List var2 = bxdxhihvtwqgjhczqsu.bssjifcbliuubueddkh(var1);
      int var3 = var1.field_7761.size() - var2.size();
      if (var2.size() != 36 || var3 < 1 || var3 > 54) {
         throw new IllegalArgumentException("Unsupported supply container");
      } else if (!var2.equals(IntStream.range(var3, var1.field_7761.size()).boxed().toList())) {
         throw new IllegalArgumentException("Unexpected supply slot order");
      } else if (this.bwatayflscrqrpgopse != null) {
         if (!this.bzcwskhuwzmyvchqtta.sameLayout(var1.field_7761.size(), var2.stream().map(var1x -> var1.method_7611(var1x).method_34266()).toList())) {
            throw new IllegalArgumentException("Supply menu layout changed on reopen");
         } else {
            return this.bwatayflscrqrpgopse;
         }
      } else {
         ArrayList var4 = new ArrayList();

         for (class_1735 var6 : var1.field_7761) {
            class_1799 var7 = var6.method_7677();
            var4.add(
               new bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw(
                  bmsiagvvqmtpsklemjm.bkqwgsrictoqtiazwbn(var7), var7.method_7947(), var7.method_7960() ? 64 : var7.method_7914(), bqyxddazzmwxujpdztu(var7)
               )
            );
         }

         List var10 = var2.stream().map(var1x -> var1.method_7611(var1x).method_34266()).toList();
         int var11 = this.bgcwxjkavapwgrndxbe(this.item);
         if (!this.bqqvtcgexypqiepmvno && var11 >= (long)this.bcpjeuymohdxpkynwbz + this.bijgzcbgemabmvmfzep) {
            throw new IllegalArgumentException("Builder stock goal already reached");
         } else {
            if (this.bodcnzxakpjhxciwwmb == null) {
               Set var12 = Set.copyOf(this.blkesrrnbupzywuqnuq.bppcmjrmxvophcgjrur(this.bdtpbwsxcddjhradmvs != null));
               int var8 = 0;

               for (int var9 = 0; var9 < var10.size(); var9++) {
                  if ((Integer)var10.get(var9) >= 9
                     && var12.contains(var10.get(var9))
                     && ((bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw)var4.get(var3 + var9)).empty()) {
                     var8++;
                  }
               }

               int var14 = bmltgtyahuzmwdhcvsh.bkctflqpmnptkckehdv(
                  var4, var10, this.item, bspfiunjeqnhgfxjgaj(this.item), this.bqqvtcgexypqiepmvno, var8, var12
               );
               if (var14 == 0) {
                  throw new IllegalArgumentException("Free a main-inventory slot beyond the reserved builder supply slots");
               }

               this.bodcnzxakpjhxciwwmb = var12;
               this.bnbkjjhamhyjsharmae = var8;
               if (!this.bqqvtcgexypqiepmvno) {
                  this.bkblhcgvkctqyvjvkwz = this.bkblhcgvkctqyvjvkwz < 0
                     ? bmltgtyahuzmwdhcvsh.bhchzcpptyvoksmewkr(this.bcpjeuymohdxpkynwbz, this.bijgzcbgemabmvmfzep, var11, var14)
                     : Math.min(this.bkblhcgvkctqyvjvkwz, var11 + var14);
               }
            }

            int var13 = this.bqqvtcgexypqiepmvno ? 1 : bmltgtyahuzmwdhcvsh.byfbkffefszbolnfgdo(this.bkblhcgvkctqyvjvkwz, var11);
            if (var13 == 0) {
               throw new IllegalArgumentException("Builder stock goal already reached");
            } else {
               this.bzcwskhuwzmyvchqtta = bvadtgpruvqrxlsqmkd.create(
                  var4, var10, this.item, var13, bspfiunjeqnhgfxjgaj(this.item), this.bqqvtcgexypqiepmvno, this.bnbkjjhamhyjsharmae, this.bodcnzxakpjhxciwwmb
               );
               this.bwatayflscrqrpgopse = new bxdxhihvtwqgjhczqsu.bkctflqpmnptkckehdv(
                  this.bzcwskhuwzmyvchqtta.targets(), this.bzcwskhuwzmyvchqtta.sources(), this.bzcwskhuwzmyvchqtta.wanted(), false, Set.of()
               );
               return this.bwatayflscrqrpgopse;
            }
         }
      }
   }

   private boolean buxyvdqgzmmvsortrmb() {
      if (!this.blkesrrnbupzywuqnuq.bgeeqoxxjfvvcrwzxyq().bpopunmxzqbtvbuzjmx() && !this.blkesrrnbupzywuqnuq.bgeeqoxxjfvvcrwzxyq().bxbghiqqdgmulgswwjg()) {
         return false;
      } else {
         class_2338 var1 = null;
         double var2 = Double.MAX_VALUE;
         boolean var4 = false;
         class_2338 var5 = this.blkesrrnbupzywuqnuq.bkfcceabaftbllavteo();
         byte var6 = 12;
         byte var7 = 4;

         for (class_2338 var9 : class_2338.method_10097(var5.method_10069(-var6, -var7, -var6), var5.method_10069(var6, var7, var6))) {
            if (!this.bqctnjbzztffbfwvpei.contains(var9)
               && this.blkesrrnbupzywuqnuq.buildzptucejjuytrjl(var9)
               && bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(this.bmlilibuedadkqzhzba.field_1687, var9)) {
               String var10 = this.bmlilibuedadkqzhzba.field_1687.method_8320(var9).method_26204().toString();
               if ((var10.contains("chest") || var10.contains("barrel") || var10.contains("shulker_box"))
                  && this.blkesrrnbupzywuqnuq
                     .bgeeqoxxjfvvcrwzxyq()
                     .bghnyqmsipbfbcztnyh(this.bmlilibuedadkqzhzba.field_1687.method_8320(var9).method_26204() instanceof class_2480)) {
                  boolean var11 = this.boywqhgueiwfaisthrc(var9);
                  double var12 = var9.method_10262(var5);
                  if (var1 == null || var11 && !var4 || var11 == var4 && var12 < var2) {
                     var1 = var9.method_10062();
                     var2 = var12;
                     var4 = var11;
                  }
               }
            }
         }

         if (var1 != null) {
            this.source = var1;
            return true;
         } else if (!this.blkesrrnbupzywuqnuq.bgeeqoxxjfvvcrwzxyq().bxbghiqqdgmulgswwjg()) {
            return false;
         } else {
            for (int var14 = 0; var14 < 36; var14++) {
               if (!this.bijgwkpcfhtepkfjhvl.contains(var14)) {
                  class_1799 var15 = this.bmlilibuedadkqzhzba.field_1724.method_31548().method_5438(var14);
                  if (var15.method_7909() instanceof class_1747 var16 && var16.method_7711() instanceof class_2480) {
                     class_2371 var18 = class_2371.method_10213(27, class_1799.field_8037);
                     ((class_9288)var15.method_58695(class_9334.field_49622, class_9288.field_49334)).method_57492(var18);
                     if (!var18.stream().noneMatch(var1x -> bqyxddazzmwxujpdztu(var1x) && bmsiagvvqmtpsklemjm.bkqwgsrictoqtiazwbn(var1x).equals(this.item))) {
                        this.bhcnfkszwpkyzsnnqrg = var14;
                        this.bijgwkpcfhtepkfjhvl.add(var14);
                        this.budvlygresvmgaeobqi = var15.method_7972();
                        this.budvlygresvmgaeobqi.method_7939(1);
                        return true;
                     }
                  }
               }
            }

            return false;
         }
      }
   }

   private boolean boywqhgueiwfaisthrc(class_2338 var1) {
      bkrdhceilmpkebderhj.benumylyzzmtucdkghr var2 = bytteyvhngibwugnnoe.bkctflqpmnptkckehdv(var1, 120.0);
      if (var2 == null) {
         return false;
      } else {
         for (int var3 = 0; var3 < Math.min(var2.origin().slots(), var2.items().size()); var3++) {
            class_1799 var4 = (class_1799)var2.items().get(var3);
            if (bqyxddazzmwxujpdztu(var4) && bmsiagvvqmtpsklemjm.bkqwgsrictoqtiazwbn(var4).equals(this.item)) {
               return true;
            }
         }

         return false;
      }
   }

   private babahzfpygqcotfqyis.benumylyzzmtucdkghr bqhaocwarfngeiqvync() {
      if (this.bmlilibuedadkqzhzba.field_1724.field_7512 == this.bmlilibuedadkqzhzba.field_1724.field_7498
         && this.bmlilibuedadkqzhzba.field_1724.field_7512.method_34255().method_7960()) {
         if (this.bfxgdiuzptpaazeiczw) {
            if (this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().bynbjgzgcihkvggelze()
               && IntStream.range(0, 36).noneMatch(var1 -> this.bmlilibuedadkqzhzba.field_1724.method_31548().method_5438(var1).method_7960())) {
               return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Keep one inventory slot free to recover the owned supply shulker");
            }

            if (this.buocpmbweiiuewzyphe == 0L) {
               this.blzveefvxrolhtbuhzc = this.bdluwaykotlusfilabl(this.bavsgjdgpcanemrpvjy);
               this.buocpmbweiiuewzyphe = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(this.bmlilibuedadkqzhzba.field_1724, this.bmlilibuedadkqzhzba.field_1687);
               this.btdpghoisjrwkykbazo = new HashSet();

               for (class_1542 var2 : this.bmlilibuedadkqzhzba
                  .field_1687
                  .method_18467(class_1542.class, new class_238(this.bdtpbwsxcddjhradmvs).method_1014(3.0))) {
                  this.btdpghoisjrwkykbazo.add(var2.method_5628());
               }
            }

            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var4 = this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().bfxqezogxjgsojjjzvw(this.bdtpbwsxcddjhradmvs, true);
            if (var4.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT) {
               return this.benumylyzzmtucdkghr("recover-supply-box", this.bdtpbwsxcddjhradmvs, true);
            }

            if (var4.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED || var4.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NEED_ITEM) {
               return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, var4.message());
            }

            if (var4.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
               return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, var4.message());
            }

            this.bfxgdiuzptpaazeiczw = false;
            this.badzzswakcndogvncro = true;
            this.bkexfctmtedbejmacmn = System.nanoTime();
         }

         if (this.bdluwaykotlusfilabl(this.bavsgjdgpcanemrpvjy) <= this.blzveefvxrolhtbuhzc || !this.bacsfgoqwscrczyandd()) {
            class_1542 var5 = null;

            for (class_1542 var3 : this.bmlilibuedadkqzhzba.field_1687.method_18467(class_1542.class, new class_238(this.bdtpbwsxcddjhradmvs).method_1014(4.0))) {
               if (!this.btdpghoisjrwkykbazo.contains(var3.method_5628()) && class_1799.method_31577(var3.method_6983(), this.bavsgjdgpcanemrpvjy)) {
                  var5 = var3;
                  break;
               }
            }

            if (var5 != null) {
               bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw var7 = this.blkesrrnbupzywuqnuq.bkctflqpmnptkckehdv("collect-supply-box", var5.method_24515());
               if (var7.state() == bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.FAILED) {
                  this.bqmybixpuooidsgcwye = this.bmlilibuedadkqzhzba.field_1724.field_6012 + 20;
                  return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Retrying the route to the owned dropped supply shulker");
               }

               if (var7.state() == bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.BLOCKED) {
                  return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Retrying the route to the dropped supply shulker");
               }
            }

            return System.nanoTime() - this.bkexfctmtedbejmacmn > 20000000000L
               ? bkctflqpmnptkckehdv(
                  babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting for the owned supply shulker at " + this.bdtpbwsxcddjhradmvs.method_23854()
               )
               : bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Collecting the owned supply shulker");
         } else if (this.bvfbvrcwbofdeiiafqs) {
            this.source = this.bdtpbwsxcddjhradmvs = this.bfuxtynivsozffwgrkz = null;
            this.bhcnfkszwpkyzsnnqrg = -1;
            this.badzzswakcndogvncro = this.bfxgdiuzptpaazeiczw = this.bvfbvrcwbofdeiiafqs = false;
            this.budvlygresvmgaeobqi = this.bavsgjdgpcanemrpvjy = class_1799.field_8037;
            this.buocpmbweiiuewzyphe = 0L;
            this.bwatayflscrqrpgopse = null;
            this.bzcwskhuwzmyvchqtta = null;
            return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Recovered the changed shulker; checking another supply source");
         } else {
            this.baslxqtbkepyphpwjjd();
            return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.DONE, "Supply shulker recovered with its remaining contents");
         }
      } else {
         return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, "Finish the owned menu before collecting the supply shulker");
      }
   }

   public boolean bplhdgtyugdracryfgw() {
      return this.beuufevgexfuyuaouyr == null || this.beuufevgexfuyuaouyr.bplhdgtyugdracryfgw();
   }

   public void bxxgsmyvidevkkoxpxf() {
      if (this.beuufevgexfuyuaouyr != null && this.beuufevgexfuyuaouyr.bplhdgtyugdracryfgw()) {
         this.beuufevgexfuyuaouyr = null;
         this.bnyuyjycyvpzeracocp = null;
         this.bxclsvhdkiauicaruyd = null;
      }

      if (this.bbqufbzmotyrhytyujv && this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().bnyczljgrgrtfjswnvo()) {
         boolean var1 = this.bmlilibuedadkqzhzba.field_1755 == null
            || this.bmlilibuedadkqzhzba.field_1755 instanceof class_465 var2 && var2.method_17577() == this.bmlilibuedadkqzhzba.field_1724.field_7512;
         if (var1
            && bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx(this.boppvnwagxupylkdpwr, this.bxclsvhdkiauicaruyd)
            && this.bmlilibuedadkqzhzba.field_1724.field_7512.method_34255().method_7960()) {
            bjjgvjuycdfylyejgkz.boinvkweauyqhdjqlpb();
         }

         if (this.bmlilibuedadkqzhzba.field_1724.field_7512 == this.bmlilibuedadkqzhzba.field_1724.field_7498) {
            bzjtgsqmhfsoakmwffy.bxqegnymqbwnrqvpjqo(this.boppvnwagxupylkdpwr);
            this.bbqufbzmotyrhytyujv = false;
            this.bnyuyjycyvpzeracocp = this.bxclsvhdkiauicaruyd = null;
         }
      }
   }

   public void bivpuapkyrystanmcvu() {
      this.bxdgippedorwikutvfi = true;
      this.btiqkwgxxofhsylfcqi = false;
      this.bvfbvrcwbofdeiiafqs = false;
      if (this.boszedivspialgvzxad || this.bdtpbwsxcddjhradmvs != null || this.bfuxtynivsozffwgrkz != null) {
         this.boszedivspialgvzxad = true;
      }
   }

   private babahzfpygqcotfqyis.benumylyzzmtucdkghr bwgiplhgaoaqujklbgg() {
      if (!this.badzzswakcndogvncro && !this.bfxgdiuzptpaazeiczw) {
         if (this.beuufevgexfuyuaouyr != null) {
            if (!this.beuufevgexfuyuaouyr.bplhdgtyugdracryfgw()) {
               return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, "Close the interrupted supply menu safely before cleanup");
            }

            this.beuufevgexfuyuaouyr = null;
            this.bnyuyjycyvpzeracocp = this.bxclsvhdkiauicaruyd = null;
            this.bwatayflscrqrpgopse = null;
         }

         if (this.bdtpbwsxcddjhradmvs == null && this.bfuxtynivsozffwgrkz != null) {
            if (!this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().bynbjgzgcihkvggelze()) {
               bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var3 = this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().bdwjxhkfzawxsysdhfa();
               if (var3.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED) {
                  return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, var3.message());
               }

               return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, var3.message());
            }

            if (this.blkesrrnbupzywuqnuq.btaykxshdwqketntxcm(this.bfuxtynivsozffwgrkz)
               && this.bmlilibuedadkqzhzba.field_1687.method_8320(this.bfuxtynivsozffwgrkz).method_26204() instanceof class_2480) {
               this.bdtpbwsxcddjhradmvs = this.source = this.bfuxtynivsozffwgrkz;
            }
         }

         if (this.bdtpbwsxcddjhradmvs == null) {
            this.baslxqtbkepyphpwjjd();
            return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.DONE, "New supply withdrawals cancelled");
         } else if (!this.bbqufbzmotyrhytyujv) {
            if (this.bnyuyjycyvpzeracocp == null) {
               if (!bzjtgsqmhfsoakmwffy.bvpbavapeyrjuwbhusa()) {
                  return bkctflqpmnptkckehdv(
                     babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting for the previous native container response before cleanup"
                  );
               }

               this.bnyuyjycyvpzeracocp = bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr(this.boppvnwagxupylkdpwr, "supply:" + this.bdtpbwsxcddjhradmvs.method_10063());
            }

            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var2 = this.blkesrrnbupzywuqnuq.bicmvmimifigihhqnyk().bcudvbdttacvnqiwvuu(this.bdtpbwsxcddjhradmvs);
            if (bzjtgsqmhfsoakmwffy.bkctflqpmnptkckehdv(this.boppvnwagxupylkdpwr, this.bnyuyjycyvpzeracocp)) {
               this.bxclsvhdkiauicaruyd = this.bnyuyjycyvpzeracocp;
               this.bnyuyjycyvpzeracocp = null;
               this.bbqufbzmotyrhytyujv = true;
               this.bkexfctmtedbejmacmn = System.nanoTime();
               return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting for the received cleanup shulker contents");
            } else if (var2.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT) {
               return var2.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED
                  ? bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, var2.message())
                  : bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Reading remaining shulker contents for cleanup");
            } else if (!bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr(this.boppvnwagxupylkdpwr, this.bnyuyjycyvpzeracocp)) {
               return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting for the unresolved native cleanup interaction");
            } else {
               this.bnyuyjycyvpzeracocp = null;
               return this.benumylyzzmtucdkghr("cleanup-supply-open", this.bdtpbwsxcddjhradmvs, true);
            }
         } else {
            bzjtgsqmhfsoakmwffy.bfxqezogxjgsojjjzvw var1 = bzjtgsqmhfsoakmwffy.bsxubcxqdnuuobulofm(this.boppvnwagxupylkdpwr, this.bxclsvhdkiauicaruyd);
            if (var1 == null) {
               return System.nanoTime() - this.bkexfctmtedbejmacmn > 10000000000L
                  ? bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, "No received shulker contents for cleanup")
                  : bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting for remaining shulker contents");
            } else if (!var1.carried().method_7960()
               || !this.bmlilibuedadkqzhzba.field_1724.field_7512.method_34255().method_7960()
               || var1.slots().size() != 63) {
               return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, "The cleanup shulker menu was changed or has an occupied cursor");
            } else if (!this.bnlrqetptyvxsyxilvg()) {
               return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, "Cannot capture the remaining shulker contents");
            } else {
               bjjgvjuycdfylyejgkz.boinvkweauyqhdjqlpb();
               if (this.bmlilibuedadkqzhzba.field_1724.field_7512 != this.bmlilibuedadkqzhzba.field_1724.field_7498) {
                  return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.FAILED, "The cleanup shulker menu did not close");
               } else {
                  bzjtgsqmhfsoakmwffy.bxqegnymqbwnrqvpjqo(this.boppvnwagxupylkdpwr);
                  this.bbqufbzmotyrhytyujv = false;
                  this.bfxgdiuzptpaazeiczw = true;
                  return this.bqhaocwarfngeiqvync();
               }
            }
         }
      } else {
         return this.bqhaocwarfngeiqvync();
      }
   }

   private boolean bacsfgoqwscrczyandd() {
      for (int var1 = 0; var1 < 36; var1++) {
         class_1799 var2 = this.bmlilibuedadkqzhzba.field_1724.method_31548().method_5438(var1);
         if (class_1799.method_31577(var2, this.bavsgjdgpcanemrpvjy)
            && bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(
               this.bmlilibuedadkqzhzba.field_1724, this.bmlilibuedadkqzhzba.field_1687, this.buocpmbweiiuewzyphe, var1 < 9 ? var1 + 36 : var1, var2
            )) {
            return true;
         }
      }

      return false;
   }

   private int bdluwaykotlusfilabl(class_1799 var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         class_1799 var4 = this.bmlilibuedadkqzhzba.field_1724.method_31548().method_5438(var3);
         if (class_1799.method_31577(var4, var1)) {
            var2 += var4.method_7947();
         }
      }

      return var2;
   }

   private babahzfpygqcotfqyis.benumylyzzmtucdkghr benumylyzzmtucdkghr(String var1, class_2338 var2, boolean var3) {
      bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw var4 = this.blkesrrnbupzywuqnuq.bkctflqpmnptkckehdv(var1, var2, var3);
      if (var4.state() == bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.NEED_ITEM) {
         this.bqmybixpuooidsgcwye = this.bmlilibuedadkqzhzba.field_1724.field_6012 + 20;
         return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Waiting for carried support material: " + var4.item());
      } else if (var4.state() != bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.BLOCKED && var4.state() != bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.FAILED) {
         return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, var4.message());
      } else {
         this.bqmybixpuooidsgcwye = this.bmlilibuedadkqzhzba.field_1724.field_6012 + 20;
         return bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw.WORKING, "Retrying supply access: " + var4.message());
      }
   }

   private void baslxqtbkepyphpwjjd() {
      this.bcpjeuymohdxpkynwbz = this.bijgzcbgemabmvmfzep = this.bnbkjjhamhyjsharmae = this.bvwxvnakgslbystgdqu = this.bqmybixpuooidsgcwye = 0;
      this.bkblhcgvkctqyvjvkwz = -1;
      this.bodcnzxakpjhxciwwmb = null;
      this.btiqkwgxxofhsylfcqi = false;
      this.bgbczxjiqnefdvultiy = -1L;
      this.boszedivspialgvzxad = this.badzzswakcndogvncro = this.bfxgdiuzptpaazeiczw = this.bvfbvrcwbofdeiiafqs = this.bbqufbzmotyrhytyujv = false;
      this.source = this.bdtpbwsxcddjhradmvs = this.bfuxtynivsozffwgrkz = null;
      this.bhcnfkszwpkyzsnnqrg = -1;
      this.beuufevgexfuyuaouyr = null;
      this.bnyuyjycyvpzeracocp = null;
      this.budvlygresvmgaeobqi = this.bavsgjdgpcanemrpvjy = class_1799.field_8037;
      this.buocpmbweiiuewzyphe = 0L;
      this.bwatayflscrqrpgopse = null;
      this.bxclsvhdkiauicaruyd = null;
   }

   private boolean bnlrqetptyvxsyxilvg() {
      bzjtgsqmhfsoakmwffy.bfxqezogxjgsojjjzvw var1 = bzjtgsqmhfsoakmwffy.bsxubcxqdnuuobulofm(this.boppvnwagxupylkdpwr, this.bxclsvhdkiauicaruyd);
      if (var1 != null && var1.slots().size() >= 27) {
         class_2371 var2 = class_2371.method_10213(27, class_1799.field_8037);

         for (int var3 = 0; var3 < 27; var3++) {
            var2.set(var3, ((class_1799)var1.slots().get(var3)).method_7972());
         }

         this.bavsgjdgpcanemrpvjy = this.budvlygresvmgaeobqi.method_7972();
         this.bavsgjdgpcanemrpvjy.method_7939(1);
         this.bavsgjdgpcanemrpvjy.method_57379(class_9334.field_49622, class_9288.method_57493(var2));
         return true;
      } else {
         return false;
      }
   }

   private int bgcwxjkavapwgrndxbe(String var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         class_1799 var4 = this.bmlilibuedadkqzhzba.field_1724.method_31548().method_5438(var3);
         if (bmsiagvvqmtpsklemjm.bkqwgsrictoqtiazwbn(var4).equals(var1) && bqyxddazzmwxujpdztu(var4)) {
            var2 += var4.method_7947();
         }
      }

      return var2;
   }

   private boolean bzfhrpufbcuhgxsonha() {
      bzjtgsqmhfsoakmwffy.bfxqezogxjgsojjjzvw var1 = bzjtgsqmhfsoakmwffy.bsxubcxqdnuuobulofm(this.boppvnwagxupylkdpwr, this.bxclsvhdkiauicaruyd);
      if (var1 != null
         && var1.carried().method_7960()
         && this.bmlilibuedadkqzhzba.field_1724.field_7512.method_34255().method_7960()
         && bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx(this.boppvnwagxupylkdpwr, this.bxclsvhdkiauicaruyd)) {
         bjjgvjuycdfylyejgkz.boinvkweauyqhdjqlpb();
         if (this.bmlilibuedadkqzhzba.field_1724.field_7512 != this.bmlilibuedadkqzhzba.field_1724.field_7498) {
            return false;
         } else {
            bzjtgsqmhfsoakmwffy.bxqegnymqbwnrqvpjqo(this.boppvnwagxupylkdpwr);
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean bqyxddazzmwxujpdztu(class_1799 var0) {
      return !var0.method_7960() && class_1799.method_31577(var0, new class_1799(var0.method_7909()));
   }

   private static int bspfiunjeqnhgfxjgaj(String var0) {
      for (class_1792 var2 : class_7923.field_41178) {
         if (class_7923.field_41178.method_10221(var2).toString().equals(var0)) {
            return var2.method_7882();
         }
      }

      return 64;
   }

   private static babahzfpygqcotfqyis.benumylyzzmtucdkghr bkctflqpmnptkckehdv(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw var0, String var1) {
      return new babahzfpygqcotfqyis.benumylyzzmtucdkghr(var0, var1);
   }

   public record benumylyzzmtucdkghr(babahzfpygqcotfqyis.bfxqezogxjgsojjjzvw state, String message) {
   }

   public static enum bfxqezogxjgsojjjzvw {
      WORKING,
      DONE,
      MISSING,
      FAILED;
   }

   public interface bkctflqpmnptkckehdv {
      default Set<Integer> bnanaqgclbkmwmfpsql() {
         return Set.of();
      }

      default Set<Integer> bppcmjrmxvophcgjrur(boolean var1) {
         return this.bnanaqgclbkmwmfpsql();
      }

      bmsiagvvqmtpsklemjm bicmvmimifigihhqnyk();

      bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(String var1, class_2338 var2, boolean var3);

      bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(String var1, class_2338 var2);

      boolean buildzptucejjuytrjl(class_2338 var1);

      class_2338 bzfultalqfnpzjtnvlc();

      class_2338 bkfcceabaftbllavteo();

      boolean btaykxshdwqketntxcm(class_2338 var1);

      default bqxnpeqcjtzsnnivdcq bgeeqoxxjfvvcrwzxyq() {
         return bqxnpeqcjtzsnnivdcq.ALL;
      }
   }
}
