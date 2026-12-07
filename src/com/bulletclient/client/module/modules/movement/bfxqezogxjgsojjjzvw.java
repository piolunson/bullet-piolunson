package com.bulletclient.client.module.modules.movement;

import com.bulletclient.client.mixin.LocalPlayerSentStateAccessor;
import com.bulletclient.client.util.bcqpcjqaynpybhuwhwc;
import java.util.ArrayDeque;
import net.minecraft.class_10185;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_437;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class bfxqezogxjgsojjjzvw extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bfxqezogxjgsojjjzvw bwggzrqkivwwkjqmfwx;
   private boolean bofkmkocsgvsxaeamwb = true;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bshnffzhhtiavyxeaty;
   private static final int boxzriqfhkgtrjrlgmw = 32;
   private final ArrayDeque<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> blnghzqmzlvpdmfhcug = new ArrayDeque();
   private class_746 boivbkyihgmdrgzobxi;
   private class_638 bhbcgsdmealtmmqolho;
   private class_1703 btffopmldbgeyhwzfva;
   private class_437 bpdzcrnvxtpvfxmwjqr;
   private boolean bolrqhcdbkddafsawhu;
   private boolean bbbxhzsczlvmsgyalqs;
   private boolean bxzhouiilxiwkatboja;
   private boolean bxlijqgeevpkqdodzpx;
   private boolean bqrhhvgpvnubqdcmudt;
   private boolean bqhcineuiizkupdbrzs;

   public bfxqezogxjgsojjjzvw() {
      super(
         "InvMove",
         "Move while a GUI is open",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MOVEMENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.UNAUDITED
      );
      this.bxlrbwggitbjmynjyzm(-1);
      bwggzrqkivwwkjqmfwx = this;
      this.bshnffzhhtiavyxeaty = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Lock After Click", false));
   }

   public static bfxqezogxjgsojjjzvw bygtulsjgbsqftvtjzq() {
      return bwggzrqkivwwkjqmfwx;
   }

   public boolean beeqnmbxmvobylximjp() {
      return this.bofkmkocsgvsxaeamwb;
   }

   public static boolean bmmkgxmjvlxlvmqsszn(class_746 var0) {
      LocalPlayerSentStateAccessor var1 = (LocalPlayerSentStateAccessor)var0;
      class_10185 var2 = var1.bullet$getLastSentInput();
      return !var2.comp_3159()
         && !var2.comp_3160()
         && !var2.comp_3161()
         && !var2.comp_3162()
         && !var2.comp_3163()
         && !var2.comp_3164()
         && !var1.bullet$getWasSprinting();
   }

   public boolean bekojfbgwtaepmklxhk(class_746 var1) {
      return !bmmkgxmjvlxlvmqsszn(var1) || this.bwecgcdpjikfciuveny();
   }

   public void blhvgpglcyogkjhesvn() {
      if (this.bshnffzhhtiavyxeaty.bmwcsftxhkayxvxszyk() && this.bpnobvbdpbsxwqkhhdf()) {
         this.bqhcineuiizkupdbrzs = true;
      }
   }

   public boolean bwurnpjshwbuwgomqja() {
      return this.bqhcineuiizkupdbrzs && this.brtohngxyvemwpfqbik();
   }

   public void bkctflqpmnptkckehdv(int var1, int var2, int var3, class_1713 var4) {
      bcqpcjqaynpybhuwhwc var5 = bcqpcjqaynpybhuwhwc.bkxqplvqmptioktyvol();
      if (this.bpnobvbdpbsxwqkhhdf() && var1 == this.btffopmldbgeyhwzfva.field_7763 && !this.bqrhhvgpvnubqdcmudt) {
         if (!this.bolrqhcdbkddafsawhu && this.blnghzqmzlvpdmfhcug.size() < 32) {
            this.blnghzqmzlvpdmfhcug.addLast(new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5));
         } else {
            this.bolrqhcdbkddafsawhu = true;
            if (var5 != null) {
               var5.bcnsuxxpugkajjdfvrp();
            }
         }
      } else {
         if (var5 != null) {
            var5.bcnsuxxpugkajjdfvrp();
         }
      }
   }

   public void bhaezwwgjixmepyyxiy() {
      if (this.bpnobvbdpbsxwqkhhdf()) {
         this.bqrhhvgpvnubqdcmudt = true;
      }
   }

   public boolean bxybdmnahmwcnjnuzfa() {
      if (!this.brtohngxyvemwpfqbik()) {
         this.buvbgpsakejocngqbwb();
         return false;
      } else if (this.bqrhhvgpvnubqdcmudt && this.blnghzqmzlvpdmfhcug.isEmpty()) {
         this.bqrhhvgpvnubqdcmudt = false;
         return true;
      } else {
         return false;
      }
   }

   public boolean bwecgcdpjikfciuveny() {
      if (this.boivbkyihgmdrgzobxi != null && !this.brtohngxyvemwpfqbik()) {
         this.buvbgpsakejocngqbwb();
      }

      return this.bqrhhvgpvnubqdcmudt || !this.blnghzqmzlvpdmfhcug.isEmpty();
   }

   public boolean busdwrbbhssrwpltfkl() {
      return (this.boivbkyihgmdrgzobxi == null || this.brtohngxyvemwpfqbik()) && (this.bqrhhvgpvnubqdcmudt || !this.blnghzqmzlvpdmfhcug.isEmpty());
   }

   public bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv btgbbvdznpnpdjubrwy() {
      this.bxzhouiilxiwkatboja = false;
      if (!this.brtohngxyvemwpfqbik()) {
         this.buvbgpsakejocngqbwb();
         return null;
      } else {
         bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var1 = (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv)this.blnghzqmzlvpdmfhcug.pollFirst();
         if (this.blnghzqmzlvpdmfhcug.isEmpty()) {
            this.bolrqhcdbkddafsawhu = false;
         }

         if (var1 != null && var1.owner() != null) {
            this.bxzhouiilxiwkatboja = true;
            if (!var1.owner().bgwhwihbukxgcmfkmlw(this::brtohngxyvemwpfqbik)) {
               this.bxzhouiilxiwkatboja = false;
               this.bsficuszfrqnwxqppkg();
               return null;
            }
         }

         return var1;
      }
   }

   public boolean bqsnigicpxetdqmcice() {
      return this.bbbxhzsczlvmsgyalqs;
   }

   public void bgvffzdcyvdqnrocovx() {
      this.bbbxhzsczlvmsgyalqs = true;
      this.bxzhouiilxiwkatboja = false;
   }

   public void bbzzodqypyqbtmekkex() {
      try {
         if (this.bxzhouiilxiwkatboja) {
            this.bsficuszfrqnwxqppkg();
         }
      } finally {
         this.bxzhouiilxiwkatboja = false;
         this.bbbxhzsczlvmsgyalqs = false;
      }
   }

   private void bsficuszfrqnwxqppkg() {
      bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var1;
      while ((var1 = (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv)this.blnghzqmzlvpdmfhcug.pollFirst()) != null) {
         if (var1.owner() != null) {
            var1.owner().bcnsuxxpugkajjdfvrp();
         }
      }

      this.bolrqhcdbkddafsawhu = false;
   }

   public boolean bvpwmjtzvwsnrvomuit() {
      if (!this.bpnobvbdpbsxwqkhhdf()) {
         return false;
      } else if (this.bxlijqgeevpkqdodzpx) {
         return false;
      } else {
         this.bxlijqgeevpkqdodzpx = true;
         return true;
      }
   }

   public void buvbgpsakejocngqbwb() {
      this.bsficuszfrqnwxqppkg();
      this.bxzhouiilxiwkatboja = false;
      this.bqrhhvgpvnubqdcmudt = false;
      this.bxlijqgeevpkqdodzpx = false;
      this.bqhcineuiizkupdbrzs = false;
      this.bolrqhcdbkddafsawhu = false;
      this.boivbkyihgmdrgzobxi = null;
      this.bhbcgsdmealtmmqolho = null;
      this.btffopmldbgeyhwzfva = null;
      this.bpdzcrnvxtpvfxmwjqr = null;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.buvbgpsakejocngqbwb();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (!this.brtohngxyvemwpfqbik()) {
         this.buvbgpsakejocngqbwb();
      }
   }

   private boolean brtohngxyvemwpfqbik() {
      return this.boivbkyihgmdrgzobxi != null
         && this.bxlmatrogqhhngijwkl.field_1724 == this.boivbkyihgmdrgzobxi
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bhbcgsdmealtmmqolho
         && this.bxlmatrogqhhngijwkl.field_1755 == this.bpdzcrnvxtpvfxmwjqr
         && this.bxlmatrogqhhngijwkl.field_1755 != null
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.btffopmldbgeyhwzfva;
   }

   private boolean bpnobvbdpbsxwqkhhdf() {
      if (this.brtohngxyvemwpfqbik()) {
         return true;
      } else {
         this.buvbgpsakejocngqbwb();
         if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1755 != null) {
            this.boivbkyihgmdrgzobxi = this.bxlmatrogqhhngijwkl.field_1724;
            this.bhbcgsdmealtmmqolho = this.bxlmatrogqhhngijwkl.field_1687;
            this.btffopmldbgeyhwzfva = this.bxlmatrogqhhngijwkl.field_1724.field_7512;
            this.bpdzcrnvxtpvfxmwjqr = this.bxlmatrogqhhngijwkl.field_1755;
            return true;
         } else {
            return false;
         }
      }
   }

   public record bkctflqpmnptkckehdv(int containerId, int slotNum, int button, class_1713 type, bcqpcjqaynpybhuwhwc owner) {
      public bkctflqpmnptkckehdv(int var1, int var2, int var3, class_1713 var4) {
         this(var1, var2, var3, var4, null);
      }
   }
}
