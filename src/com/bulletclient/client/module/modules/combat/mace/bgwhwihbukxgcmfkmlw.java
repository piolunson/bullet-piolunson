package com.bulletclient.client.module.modules.combat.mace;

import com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.beysvrqjyqeyqylkdbq;
import com.bulletclient.client.util.bscesnbzsvqjaftmpal;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3966;
import net.minecraft.class_7923;

public final class bgwhwihbukxgcmfkmlw extends bhchzcpptyvoksmewkr implements btaomodwytqnozbssan, bwyxqucrouvbvtureoc {
   private static bgwhwihbukxgcmfkmlw barehrgdaihzoscpsvt;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bovnnezvbamgytutpoz = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Activation", "On Click", "On Click", "Automatic", "Original")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bnrlwgcjkxejafuqglj = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Targeting", "Nearest + Auto Aim", "Nearest + Auto Aim", "Crosshair"),
      this::bthuanpeepvvqvnacfa
   );
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bzrmnlvssugelqwkxob = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("React (ms)", 0.0, 0.0, 0.0, 500.0, true), this::bvyqvzzkmkcvmcmkapj
   );
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz byhcmaouczxmkqfrtns = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Swing Delay (ms)", 0.0, 0.0, 0.0, 500.0, true), this::bvyqvzzkmkcvmcmkapj
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfyrcikmyzefmvuivog = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Select Axe", true), this::bvyqvzzkmkcvmcmkapj
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bscqflotyaodqwimvsq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Lower Own Shield", true), this::bvyqvzzkmkcvmcmkapj
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw biaoosuksmiyawktfqh = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Restore Weapon", true)
   );
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bthtjwlkpvdiuxispmd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Restore Delay (ticks)", 1.0, 1.0, 0.0, 20.0, true),
      this.biaoosuksmiyawktfqh::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bpjlgnxvfbsekwozqfy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Restore To", "Previous", "Previous", "Hotbar Slot", "Preferred Item"),
      this.biaoosuksmiyawktfqh::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bygumxwiwgbyqupznpe = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Destination Slot", 1.0, 1.0, 9.0, true),
      () -> this.biaoosuksmiyawktfqh.bmwcsftxhkayxvxszyk() && this.bpjlgnxvfbsekwozqfy.bzasaihdbjxonxhsoky("Hotbar Slot")
   );
   private final com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr bsbwyuobhumfibanlko = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr("Destination Item", "minecraft:diamond_sword", 80),
      () -> this.biaoosuksmiyawktfqh.bmwcsftxhkayxvxszyk() && this.bpjlgnxvfbsekwozqfy.bzasaihdbjxonxhsoky("Preferred Item")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bavircebdrdsaceekug = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Target Range", 3.0, 1.0, 3.0, false, 0.1),
      () -> this.bvyqvzzkmkcvmcmkapj() || this.bthuanpeepvvqvnacfa()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bapvlhmhqsvpypaazrj = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Silent FOV", 90.0, 1.0, 360.0, true), this::bkwmerqirijgrmxzqen
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw baunchbjdryomxgdziz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Mace Follow-Up", true), this::bthuanpeepvvqvnacfa
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjfqqvbxechdqbirqey = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Players", true), this::bthuanpeepvvqvnacfa
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbjjfxpafxygppzgmjv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Charged Only", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw boulcrspdfpbpbruljk = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Follow-Up Full Charge", false), this.baunchbjdryomxgdziz::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brxhxhkklblhcuuvqya = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Pipeline Profile Revision", 1.0, 0.0, 2.147483647E9, true), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq boqtwpjhcgigzjokdgn = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Chance", 100.0, 0.0, 100.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brqaefckjubazofqmqa = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Follow-Up Range", 2.8, 1.0, 3.0, false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdmvkbwpvwjqiurwypc = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Combo Timeout", 40.0, 5.0, 120.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfwffanuylhooeisrii = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Diagnostics", true)
   );
   private String bciwggkimqwritrjwig = "";
   private long bhsfkpsboorwafrwkrj;
   private class_1297 brqksoqqwkdoqyoclot;
   private long banjquemrdstwsedtgx;
   private final brtrqdjaojhkiehriqq bxachtgzovlqnjpgoir = new brtrqdjaojhkiehriqq(this);

   public bgwhwihbukxgcmfkmlw() {
      super("Shield Break", "ShieldBreak", "Uses an axe against the blocking player under your crosshair");
      this.biaoosuksmiyawktfqh.bsyfbbcmziiejvzepzp(true);
      barehrgdaihzoscpsvt = this;
      btaomodwytqnozbssan.bkctflqpmnptkckehdv((btaomodwytqnozbssan)this);
      bdouxrpiozhfqfxdiem.benumylyzzmtucdkghr(this);
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bunyykkxdfoauedsxfd();
      super.bjxdqckuiesknxsfats();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bunyykkxdfoauedsxfd();
      super.bucesqkqtpivjgfahau();
   }

   private void bunyykkxdfoauedsxfd() {
      this.bciwggkimqwritrjwig = "";
      this.bhsfkpsboorwafrwkrj = 0L;
      this.brqksoqqwkdoqyoclot = null;
      this.banjquemrdstwsedtgx = 0L;
      this.bxachtgzovlqnjpgoir.bobwzwehhhdsnmvhjhg();
      this.bxachtgzovlqnjpgoir.bqpyzkhridrlumeqdca();
   }

   private boolean bvyqvzzkmkcvmcmkapj() {
      return this.bovnnezvbamgytutpoz.bzasaihdbjxonxhsoky("Automatic");
   }

   private boolean bthuanpeepvvqvnacfa() {
      return this.bovnnezvbamgytutpoz.bzasaihdbjxonxhsoky("Original");
   }

   public boolean buugagngkenshvqmngx(class_1297 var1) {
      return this.bthuanpeepvvqvnacfa() || this.bvyqvzzkmkcvmcmkapj() && this.brqksoqqwkdoqyoclot == var1 && System.nanoTime() - this.banjquemrdstwsedtgx >= 0L;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bxachtgzovlqnjpgoir.bswimxhexgayksklepk();
      if (this.bthuanpeepvvqvnacfa()) {
         this.bxachtgzovlqnjpgoir.bqpvaovsqrawospqdup();
      } else if (this.bvyqvzzkmkcvmcmkapj()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var1
         && var1.method_17782() instanceof class_1657 var2
         && var2.method_5805()
         && com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.buyqnnfipfccvsmjvwp(var2)
         && !(this.bxachtgzovlqnjpgoir.bdmvtagzavpyabgrtov(var2) > this.bwjxhtlgaikmdypbegd())
         && !com.bulletclient.client.module.modules.misc.bgwhwihbukxgcmfkmlw.bguzchkgaerlcaaekld(var2)) {
         if (this.brqksoqqwkdoqyoclot != var2) {
            this.brqksoqqwkdoqyoclot = var2;
            this.banjquemrdstwsedtgx = System.nanoTime()
               + (bfxqezogxjgsojjjzvw(this.bzrmnlvssugelqwkxob) + bfxqezogxjgsojjjzvw(this.byhcmaouczxmkqfrtns)) * 1000000L;
         }

         if (System.nanoTime() - this.banjquemrdstwsedtgx >= 0L) {
            if (this.bscqflotyaodqwimvsq.bmwcsftxhkayxvxszyk()
               && this.bxlmatrogqhhngijwkl.field_1761 != null
               && this.bxlmatrogqhhngijwkl.field_1724.method_6115()
               && this.bxlmatrogqhhngijwkl.field_1724.method_6030().method_31574(class_1802.field_8255)
               && this.bxachtgzovlqnjpgoir.barmyywqevseuzkmjfd(var2)) {
               this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_23481(false);
               this.bxlmatrogqhhngijwkl.field_1761.method_2897(this.bxlmatrogqhhngijwkl.field_1724);
            }

            this.bxachtgzovlqnjpgoir.bqpvaovsqrawospqdup();
         }
      } else {
         this.brqksoqqwkdoqyoclot = null;
         this.banjquemrdstwsedtgx = 0L;
         this.bxachtgzovlqnjpgoir.bobwzwehhhdsnmvhjhg();
      }
   }

   public boolean bzszyxyyfxuuqsfgisx() {
      if (this.bthuanpeepvvqvnacfa()) {
         return this.bxachtgzovlqnjpgoir.bzszyxyyfxuuqsfgisx();
      } else if (this.bvyqvzzkmkcvmcmkapj() && this.brqksoqqwkdoqyoclot != null && System.nanoTime() - this.banjquemrdstwsedtgx >= 0L) {
         boolean var1 = this.bxachtgzovlqnjpgoir.bzszyxyyfxuuqsfgisx();
         if (var1) {
            this.brqksoqqwkdoqyoclot = null;
         }

         return var1;
      } else {
         return false;
      }
   }

   private static int bfxqezogxjgsojjjzvw(com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz var0) {
      double var1 = var0.bssqwvmfvyzmqkwuelc();
      double var3 = var0.bvxiifkhmtbttqinsio();
      if (var1 == var3) {
         return (int)var1;
      } else {
         double var5 = (var1 + var3) * 0.5 + ThreadLocalRandom.current().nextGaussian() * (var3 - var1) / 6.0;
         return (int)Math.round(Math.clamp(var5, var1, var3));
      }
   }

   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm bjkaunzrllwjtgiwerh() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      return var1 != null ? var1.bkmhripepxectcnxltn() : null;
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.bmvlfcyjcrtiihjzwwk() && this.bxachtgzovlqnjpgoir.bywvjucvltpkdozszhc() && this.bjkaunzrllwjtgiwerh() != null;
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm var1 = this.bjkaunzrllwjtgiwerh();
      return var1 != null ? var1.yaw() : (this.bxlmatrogqhhngijwkl.field_1724 != null ? this.bxlmatrogqhhngijwkl.field_1724.method_36454() : 0.0F);
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm var1 = this.bjkaunzrllwjtgiwerh();
      return var1 != null ? var1.pitch() : (this.bxlmatrogqhhngijwkl.field_1724 != null ? this.bxlmatrogqhhngijwkl.field_1724.method_36455() : 0.0F);
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 18;
   }

   @Override
   public boolean bokmuatvkkcujorshaq() {
      return this.bfnsuzvcsbyccduijpu();
   }

   @Override
   public int bhsjrhnqjzlkchufiwx() {
      return 12;
   }

   @Override
   public btaomodwytqnozbssan bhzfnyqukgwuzvpwkpy() {
      return this.bfnsuzvcsbyccduijpu() ? this : null;
   }

   @Override
   protected boolean bzglranoehlkxfhcudg() {
      return true;
   }

   @Override
   protected boolean buppfnhwehxvcvpwlnx() {
      return true;
   }

   @Override
   public boolean bmiryougixkeffkptzj() {
      return this.bthuanpeepvvqvnacfa() || this.biaoosuksmiyawktfqh.bmwcsftxhkayxvxszyk();
   }

   @Override
   public int bbxilequnpgufkjwlvr() {
      return this.bthuanpeepvvqvnacfa() ? 0 : bfxqezogxjgsojjjzvw(this.bthtjwlkpvdiuxispmd);
   }

   @Override
   public boolean bogltrkimytylbnqqve(int var1) {
      return super.bogltrkimytylbnqqve(var1)
         && (
            !this.bvyqvzzkmkcvmcmkapj()
               || this.bfyrcikmyzefmvuivog.bmwcsftxhkayxvxszyk()
               || this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == var1
         );
   }

   @Override
   public int bwtmjyoodldjlwlvais(int var1) {
      if (this.bthuanpeepvvqvnacfa()) {
         return var1;
      } else if (this.bpjlgnxvfbsekwozqfy.bzasaihdbjxonxhsoky("Hotbar Slot")) {
         return this.bygumxwiwgbyqupznpe.bgchnprwtirmjdwzuhn() - 1;
      } else {
         if (this.bpjlgnxvfbsekwozqfy.bzasaihdbjxonxhsoky("Preferred Item") && this.bxlmatrogqhhngijwkl.field_1724 != null) {
            class_2960 var2 = class_2960.method_12829(this.bsbwyuobhumfibanlko.bftnhtyrririhlmzfns().strip());
            if (var2 != null) {
               for (int var3 = 0; var3 < 9; var3++) {
                  class_1799 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3);
                  if (!var4.method_7960() && var2.equals(class_7923.field_41178.method_10221(var4.method_7909()))) {
                     return var3;
                  }
               }
            }
         }

         return var1;
      }
   }

   public static bgwhwihbukxgcmfkmlw bkxokeqfhhuxzpimswu() {
      return barehrgdaihzoscpsvt;
   }

   public boolean bkctflqpmnptkckehdv(String var1, class_1297 var2) {
      boolean var3 = "Vanilla / unknown".equals(var1) || "Hitboxes".equals(var1);
      return this.bthuanpeepvvqvnacfa() || var3 && (!this.bvyqvzzkmkcvmcmkapj() || this.buugagngkenshvqmngx(var2));
   }

   public boolean bkwmerqirijgrmxzqen() {
      return this.bthuanpeepvvqvnacfa() && this.bnrlwgcjkxejafuqglj.bzasaihdbjxonxhsoky("Nearest + Auto Aim");
   }

   public boolean bmvlfcyjcrtiihjzwwk() {
      return this.blnkycjhotsdbmeggss() && this.bkwmerqirijgrmxzqen();
   }

   public boolean bngkmnybykltjerwmep(class_1297 var1) {
      if (!this.bkwmerqirijgrmxzqen()) {
         return true;
      } else if (this.bxlmatrogqhhngijwkl.field_1724 != null && var1 != null) {
         beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var2 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
         class_243 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_33571();
         class_243 var4 = var1.method_5829().method_1005();
         return bscesnbzsvqjaftmpal.bkctflqpmnptkckehdv(
            var2.yaw(),
            var2.pitch(),
            var3.field_1352,
            var3.field_1351,
            var3.field_1350,
            var4.field_1352,
            var4.field_1351,
            var4.field_1350,
            this.bapvlhmhqsvpypaazrj.bhjfvyxsgudcgswdbor()
         );
      } else {
         return false;
      }
   }

   public boolean brtrqdjaojhkiehriqq(float var1, float var2) {
      if (!this.bkwmerqirijgrmxzqen()) {
         return true;
      } else {
         beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var3 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
         return bscesnbzsvqjaftmpal.bhchzcpptyvoksmewkr(var3.yaw(), var3.pitch(), var1, var2, this.bapvlhmhqsvpypaazrj.bhjfvyxsgudcgswdbor());
      }
   }

   public double bwjxhtlgaikmdypbegd() {
      return this.bavircebdrdsaceekug.bhjfvyxsgudcgswdbor();
   }

   public boolean blrbvfjeocpajmgwemo() {
      return this.bthuanpeepvvqvnacfa() && this.baunchbjdryomxgdziz.bmwcsftxhkayxvxszyk();
   }

   public boolean bmxytgchcxksfotxlzq() {
      return !this.bthuanpeepvvqvnacfa() || this.bjfqqvbxechdqbirqey.bmwcsftxhkayxvxszyk();
   }

   public boolean bthchkftfhxwsqnvxzs() {
      return this.bbjjfxpafxygppzgmjv.bmwcsftxhkayxvxszyk();
   }

   public boolean bcclkgfgyxynmwjzgvk() {
      return this.boulcrspdfpbpbruljk.bmwcsftxhkayxvxszyk();
   }

   public int bwjbdppjxfqtkveswod() {
      return this.boqtwpjhcgigzjokdgn.bgchnprwtirmjdwzuhn();
   }

   public double bliwybyhpmmouxogwfy() {
      return this.brqaefckjubazofqmqa.bhjfvyxsgudcgswdbor();
   }

   public int brejshsjzbwxgakxwpo() {
      return this.bdmvkbwpvwjqiurwypc.bgchnprwtirmjdwzuhn();
   }

   void blzwjbidsahzvdrmsfc(String var1) {
      if (this.bfwffanuylhooeisrii.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724 != null && !var1.equals(this.bciwggkimqwritrjwig)) {
         long var2 = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
         if (var2 < this.bhsfkpsboorwafrwkrj - 100L || var2 >= this.bhsfkpsboorwafrwkrj) {
            this.bciwggkimqwritrjwig = var1;
            this.bhsfkpsboorwafrwkrj = var2 + 100L;
            this.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470("[ShieldBreak] " + var1), false);
         }
      }
   }
}
