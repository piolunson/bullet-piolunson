package com.bulletclient.client.module.modules.combat.mace;

import com.bulletclient.client.mixin.MinecraftAttackInvoker;
import com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd;
import com.bulletclient.client.module.modules.combat.batqmzqcbmuzfjtbnmu;
import com.bulletclient.client.module.modules.combat.bdmvtagzavpyabgrtov;
import com.bulletclient.client.module.modules.combat.bpzotoruksazpirqayu;
import com.bulletclient.client.module.modules.combat.bsnsgoscledcgljnroo;
import com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan;
import com.bulletclient.client.module.modules.combat.bylqppvrivjcegolaag;
import com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bcbqlqxprgilaoyqcgq;
import com.bulletclient.client.util.bcfpuxispeuznnnukaq;
import com.bulletclient.client.util.bcifyccxyqvmcodcekh;
import com.bulletclient.client.util.bclvscjiupdqljjgubw;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bebkbgiicfwcoxzhjvh;
import com.bulletclient.client.util.beysvrqjyqeyqylkdbq;
import com.bulletclient.client.util.bfnsuzvcsbyccduijpu;
import com.bulletclient.client.util.bhlykzwhukwxffliqda;
import com.bulletclient.client.util.bhlyshbexvcyigjdcjy;
import com.bulletclient.client.util.bijbulkryqytymwnzzg;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bkqwgsrictoqtiazwbn;
import com.bulletclient.client.util.bmwotcneisoiblmrzis;
import com.bulletclient.client.util.bnmlgijgupuufsboknr;
import com.bulletclient.client.util.borvalxlozrjhuuxjgq;
import com.bulletclient.client.util.bqyxddazzmwxujpdztu;
import com.bulletclient.client.util.bscesnbzsvqjaftmpal;
import com.bulletclient.client.util.bsnlfwozbpxcxqkwyuu;
import com.bulletclient.client.util.btdchorvxtjshyevxqm;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.buyqnnfipfccvsmjvwp;
import com.bulletclient.client.util.bwhkeubfxxvlrrnioru;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import com.bulletclient.client.util.byqbuwazhmkfvahakzg;
import com.bulletclient.client.util.bziigdqomabhegwdmdh;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_3489;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9334;

public final class bkctflqpmnptkckehdv extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan, bwyxqucrouvbvtureoc {
   private static bkctflqpmnptkckehdv bhsnrimwibnfbmfefxn;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgqkkbdhddrpwqaauer = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbkrdkbmvqucqqxgnkb = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Visible", true)
   );
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bhhtriifcrroimbzjzu = this.add(
      new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("CPS", 20.0, 20.0, 1.0, 20.0, false, 0.1)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzejsjtcwjmxfydfrcz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("CPS Profile Revision", 2.0, 0.0, 2.147483647E9, true, 1.0), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brxeltdlfoiofrarcqo = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fast Profile Revision", 1.0, 0.0, 2.147483647E9, true, 1.0), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvblmgsuvtorxekhiqe = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Natural Profile Revision", 1.0, 0.0, 2.147483647E9, true, 1.0), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjikwaurdqmlevxkguv = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Blatant Profile Revision", 1.0, 0.0, 2.147483647E9, true, 1.0), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq baqytslhpkizaytgkau = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Smash Profile Revision", 1.0, 0.0, 2.147483647E9, true, 1.0), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bizcjxrmyctegrzjnti = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Horizontal Speed", 10.0, 0.1, 10.0, false, 0.1), this::broybyisgborsmrizcr
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blekjajpdowhtcxocjr = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Vertical Speed", 10.0, 0.1, 10.0, false, 0.1), this::broybyisgborsmrizcr
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcqlwmvqiuquedhogfp = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fall Distance", 1.5, 1.5, 10.0, false, 0.1)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzbkiidzxauyyhdmaym = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Full Charge", false)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw biznfmsqkykahqagejv = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Hit Timing", "First Valid", "First Valid", "Late Contact")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwwtqepiswwnymnmaew = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Contact Clearance", 0.5, 0.0, 1.5, false, 0.1),
      () -> this.biznfmsqkykahqagejv.bzasaihdbjxonxhsoky("Late Contact")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btbjpejiqeogwngfxry = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Work With Mace Swap", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjnnpfaydqanpmvihfs = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Auto Aim", true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bqixxexvvhbwjnjwmby = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Aim Math", "Blatant", "Smooth", "Natural", "Blatant"), this::broybyisgborsmrizcr
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bptbdhjdogcfbqhpuiy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Aim Vector", "Closest", "Closest", "Center", "Head", "Body"), this::bnaitjurctymebcgwlt
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bbozxvxfwqbthogsdzu = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Target Priority", "FOV", "FOV", "Distance", "Health")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfoxjfkfylbcjypusjz = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ignore Teammates", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bothwkfqytjgmippskt = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Keep Aim Target", true), this::bnaitjurctymebcgwlt
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdmcrxgzzvkcwtxtnru = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Random", false), this::bnaitjurctymebcgwlt
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsrgxsuqftpnbifpyfi = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Silent Rotations", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bowohsfgadaiynusplo = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Instant Silent Aim", true), this.bsrgxsuqftpnbifpyfi::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btrcogdwfvinskdjjtm = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Silent FOV", 90.0, 1.0, 360.0, true), this.bsrgxsuqftpnbifpyfi::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bffmdoomhbtqpjfpdwi = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", false), this::bnaitjurctymebcgwlt
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byiymelyczmxbkqhzwc = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 20.0, 1.0, 32.0, false, 0.1)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bypdqhmjwqvqezerony = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Yaw FOV", 90.0, 10.0, 360.0, true),
      () -> this.bjnnpfaydqanpmvihfs.bmwcsftxhkayxvxszyk() && !this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq beztkyoxoptwajdovaf = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Pitch FOV", 180.0, 10.0, 180.0, true),
      () -> this.bjnnpfaydqanpmvihfs.bmwcsftxhkayxvxszyk() && !this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcoglxwqqnpupymfmuq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Multipoint", 60.0, 0.0, 100.0, true), this::bnaitjurctymebcgwlt
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw beheoxaqfjlwcncyafb = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Automatically Unequip Elytra", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw buydhrddyuazyikiycz = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Chat Debug", false)
   );
   private final bqyxddazzmwxujpdztu bnnomzptxgsodifbjhv = new bqyxddazzmwxujpdztu();
   private Object bjusblpmrpgggbdmrzy;
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private class_1657 target;
   private float bpbckjnjkmjpfubpxwx;
   private float bqmydyyvhqqepkjvrfx;
   private boolean bwleoywiofjzywbxvum;
   private boolean baoayrjqczafiycygwz;
   private int bzatmtgbbgwglpohznt = Integer.MIN_VALUE;
   private int bfeoivsuabdhbcihaat = Integer.MIN_VALUE;
   private class_1657 bjpjiiacjrcdserjgim;
   private btdchorvxtjshyevxqm.bkctflqpmnptkckehdv byqspmthzzdqsfdmlff;
   private final bcfpuxispeuznnnukaq bknforjdaiyaisfgcpc = new bcfpuxispeuznnnukaq();
   private final bebkbgiicfwcoxzhjvh bbkjkqwyutjcioxgfip = new bebkbgiicfwcoxzhjvh();
   private boolean buqooxgafxzssnivwvy;
   private final bcbqlqxprgilaoyqcgq biwsgmvcldpvnvhgvjt = new bcbqlqxprgilaoyqcgq();
   private boolean bjwekpewusthgjkzrfn;
   private boolean bwhikyhvpbjlampftpx;
   private String bfeltqxrfptdqsyfcza = "Not evaluated";
   private String bpjalsrluvvddbhlrzg = "none";
   private String btnysahdskvbbnlgxiz = "not-tested";
   private String bwozlvkxpdpcpatzoht = "";
   private double bpzcesqquoxvgfykmlh = Double.NaN;
   private class_1297 bwzwohejzbarawrmbnu;
   private int biahfctrawwkaaxejgk;
   private Object bglkectxzpvwqbotxfz;
   private bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv bajywaqofkixxhptpli;
   private byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv bkzqvnjkrdzddhtydkr;
   private String bxzshxmhngwxxrqfdxj = "Waiting for a falling attack";
   private String bsjdrjasnkdbqltnhvz = this.bxzshxmhngwxxrqfdxj;

   public bkctflqpmnptkckehdv() {
      super(
         "Auto Mace",
         "Automatically attacks with a mace through the native keybind phase",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MACE,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      bhsnrimwibnfbmfefxn = this;
      btaomodwytqnozbssan.bkctflqpmnptkckehdv((btaomodwytqnozbssan)this);
      bdouxrpiozhfqfxdiem.benumylyzzmtucdkghr(this);

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var4 : new com.bulletclient.client.module.setting.bssjifcbliuubueddkh[]{
         this.bbkrdkbmvqucqqxgnkb,
         this.bhhtriifcrroimbzjzu,
         this.bizcjxrmyctegrzjnti,
         this.blekjajpdowhtcxocjr,
         this.bqixxexvvhbwjnjwmby,
         this.bptbdhjdogcfbqhpuiy,
         this.bdmcrxgzzvkcwtxtnru,
         this.bowohsfgadaiynusplo,
         this.bffmdoomhbtqpjfpdwi,
         this.bypdqhmjwqvqezerony,
         this.beztkyoxoptwajdovaf,
         this.bcoglxwqqnpupymfmuq,
         this.beheoxaqfjlwcncyafb
      }) {
         var4.bfxqezogxjgsojjjzvw(() -> true);
      }
   }

   public static bkctflqpmnptkckehdv bfcdnmjvbnbkzilyjxm() {
      return bhsnrimwibnfbmfefxn;
   }

   @Override
   public String bdfnjbzvbabjyfsolbg() {
      return "AutoMace";
   }

   @Override
   public boolean bvdixwcecgjwapagaoh() {
      return !this.bbkrdkbmvqucqqxgnkb.bmwcsftxhkayxvxszyk();
   }

   public double bfxwwnaoabrmcjrawdw() {
      return this.bcqlwmvqiuquedhogfp.bhjfvyxsgudcgswdbor();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      if (this.bxlmatrogqhhngijwkl.field_1755 == null) {
         return this.bxzshxmhngwxxrqfdxj;
      } else {
         String var1 = this.biwsgmvcldpvnvhgvjt.boebzuddnuyuzphdcpr();
         return var1.isEmpty() ? "Last gameplay state: " + this.bsjdrjasnkdbqltnhvz : "Last falling decision: " + var1;
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      barmyywqevseuzkmjfd.bqhvkcsqpzqpexkxqgg();
      this.bobwzwehhhdsnmvhjhg();
   }

   private void btaeezyvjthnyopwyhc(String var1) {
      this.bxzshxmhngwxxrqfdxj = var1;
      if (this.bjwekpewusthgjkzrfn) {
         this.bfeltqxrfptdqsyfcza = var1;
      }

      if (this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && this.bxlmatrogqhhngijwkl.method_1569()) {
         this.bsjdrjasnkdbqltnhvz = var1;
      }
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.bjusblpmrpgggbdmrzy = this.bqvfnbleutdmpguxhqn = this.bssjifcbliuubueddkh = null;
      this.target = null;
      this.bwzwohejzbarawrmbnu = null;
      this.bwleoywiofjzywbxvum = false;
      this.baoayrjqczafiycygwz = false;
      this.bajywaqofkixxhptpli = null;
      this.bkzqvnjkrdzddhtydkr = null;
      this.bglkectxzpvwqbotxfz = null;
      this.bzatmtgbbgwglpohznt = Integer.MIN_VALUE;
      this.bfeoivsuabdhbcihaat = Integer.MIN_VALUE;
      this.bjpjiiacjrcdserjgim = null;
      this.byqspmthzzdqsfdmlff = null;
      this.bknforjdaiyaisfgcpc.bobwzwehhhdsnmvhjhg();
      this.bbkjkqwyutjcioxgfip.bobwzwehhhdsnmvhjhg();
      this.buqooxgafxzssnivwvy = false;
      this.biwsgmvcldpvnvhgvjt.bupjcdexpmkvgzzrtxp();
      this.bwhikyhvpbjlampftpx = false;
      this.bnnomzptxgsodifbjhv.bobwzwehhhdsnmvhjhg();
      this.bxzshxmhngwxxrqfdxj = "Waiting for a falling attack";
   }

   private boolean bdtsnufgzuzaqvxivlt() {
      class_2535 var1 = this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
      if (this.bjusblpmrpgggbdmrzy != this.bxlmatrogqhhngijwkl.field_1724
         || this.bqvfnbleutdmpguxhqn != this.bxlmatrogqhhngijwkl.field_1687
         || this.bssjifcbliuubueddkh != var1) {
         this.bobwzwehhhdsnmvhjhg();
         this.bjusblpmrpgggbdmrzy = this.bxlmatrogqhhngijwkl.field_1724;
         this.bqvfnbleutdmpguxhqn = this.bxlmatrogqhhngijwkl.field_1687;
         this.bssjifcbliuubueddkh = var1;
      }

      return this.bjusblpmrpgggbdmrzy != null && this.bqvfnbleutdmpguxhqn != null && this.bssjifcbliuubueddkh != null;
   }

   private boolean bqyjloykbbcjodhwipf() {
      return this.bypjpzdmvbaqxbqiigq() && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434() && !bvgzgwrclrwtmyyzdmz.bsgjhcgcrotdlheiueq();
   }

   private boolean bypjpzdmvbaqxbqiigq() {
      return this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bjusblpmrpgggbdmrzy == this.bxlmatrogqhhngijwkl.field_1724
         && this.bqvfnbleutdmpguxhqn == this.bxlmatrogqhhngijwkl.field_1687
         && this.bssjifcbliuubueddkh == this.bxlmatrogqhhngijwkl.method_1562().method_48296()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && this.bxlmatrogqhhngijwkl.method_1560() == this.bxlmatrogqhhngijwkl.field_1724
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.bxlmatrogqhhngijwkl.field_1724.field_7498
         && (!this.bxlmatrogqhhngijwkl.field_1724.method_6115() || bvgzgwrclrwtmyyzdmz.bsshknuyotiunbabrqe(this.target));
   }

   private boolean bgwurxvfycayhcshpjz() {
      return this.bszckwcugsbsuzhekpq(false);
   }

   private boolean bszckwcugsbsuzhekpq(boolean var1) {
      return bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv(this::benumylyzzmtucdkghr, var1);
   }

   private boolean byjelzpbojcrbjcccwc(boolean var1) {
      return bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv(this::bkctflqpmnptkckehdv, var1);
   }

   private boolean bstoslxjkczgkbdfwtq() {
      return bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv(this::bkctflqpmnptkckehdv, true, true);
   }

   private boolean bkctflqpmnptkckehdv(bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv var1, boolean var2) {
      return var1 == bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv.BASIC ? !this.bypjpzdmvbaqxbqiigq() : this.benumylyzzmtucdkghr(var1, var2);
   }

   private boolean benumylyzzmtucdkghr(bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv var1, boolean var2) {
      return switch (var1) {
         case BASIC -> !this.bqyjloykbbcjodhwipf();
         case BUFFERED_PACKETS -> com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd();
         case EQUIPMENT -> var2 ? barmyywqevseuzkmjfd.bjseptxjpxetfonkurj() : barmyywqevseuzkmjfd.btsodkwiuaumjqekjgx();
         case CANCELLED_SELECTION -> var2
            ? com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bvyofmnwozeeismxipk()
            : com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.btfompmldbwcphupwbq();
         case FREECAM -> {
            bzkstwxwvmfnbzwwxya var8 = bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
            yield var8 != null && var8.blnkycjhotsdbmeggss();
         }
         case PEARL_CATCH -> {
            bdmvtagzavpyabgrtov var7 = bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
            yield var7 != null && var7.bagwytfhleawkxnkliu();
         }
         case PEARL_INTERCEPT -> {
            bylqppvrivjcegolaag var6 = bylqppvrivjcegolaag.buotqjgwwzmqrrvmudm();
            yield var6 != null && var6.bfatqxrsgwaxcpapxre();
         }
         case MLG -> {
            com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv var5 = com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv.bowsysslbojelijzbkj();
            yield var5 != null && var5.bokmuatvkkcujorshaq();
         }
         case THROW_POT -> {
            bsnsgoscledcgljnroo var4 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
            yield var4 != null && var4.blnkycjhotsdbmeggss() && var4.buwzispvqkjblldhina();
         }
         case TOTEM -> {
            com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var3 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
            yield var3 != null && (var2 ? var3.bykvcgbspnnsftomkng() : var3.bagwytfhleawkxnkliu());
         }
      };
   }

   private boolean bxlrbwggitbjmynjyzm(class_1297 var1) {
      return var1 instanceof class_1657 var2
         && var2 != this.bxlmatrogqhhngijwkl.field_1724
         && var2.method_5805()
         && !var2.method_7325()
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var2)
         && this.bxlmatrogqhhngijwkl.field_1724.method_7256(var2)
         && (!this.bfoxjfkfylbcjypusjz.bmwcsftxhkayxvxszyk() || !this.bxlmatrogqhhngijwkl.field_1724.method_5722(var2))
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var2.method_5628()) == var2;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bygcbzhhqfasvdhrspw(false);
   }

   public void bwkbdovgdihcydpctbp() {
      if (this.blnkycjhotsdbmeggss()) {
         if (bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()) {
            this.bozqslkttztmtnnudzc();
         } else if (!bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy()) {
            this.bygcbzhhqfasvdhrspw(true);
         }
      }
   }

   public void byhzqiokxcfipcvrzfs() {
      if (this.blnkycjhotsdbmeggss()) {
         if (bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()) {
            this.bozqslkttztmtnnudzc();
         } else if (this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk()
            && this.bowohsfgadaiynusplo.bmwcsftxhkayxvxszyk()
            && !bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy()) {
            this.brtrqdjaojhkiehriqq(true, false);
         }
      }
   }

   private void bozqslkttztmtnnudzc() {
      this.bnnomzptxgsodifbjhv.bobwzwehhhdsnmvhjhg();
      this.bjpjiiacjrcdserjgim = null;
      this.bwleoywiofjzywbxvum = false;
      this.baoayrjqczafiycygwz = false;
      this.byqspmthzzdqsfdmlff = null;
   }

   private void bygcbzhhqfasvdhrspw(boolean var1) {
      this.brtrqdjaojhkiehriqq(var1, true);
   }

   private void brtrqdjaojhkiehriqq(boolean var1, boolean var2) {
      this.bwleoywiofjzywbxvum = false;
      this.baoayrjqczafiycygwz = false;
      this.byqspmthzzdqsfdmlff = null;
      if (!this.bdtsnufgzuzaqvxivlt()) {
         this.target = null;
         this.bozqslkttztmtnnudzc();
         this.btaeezyvjthnyopwyhc("Waiting for available controls");
      } else {
         barmyywqevseuzkmjfd var3 = barmyywqevseuzkmjfd.btymdqxjkevqtrjoquf();
         class_1297 var4 = this.bnaitjurctymebcgwlt() && var3 != null ? var3.banfuoaaupyrxjtadpo() : null;
         class_1657 var5 = this.bxlrbwggitbjmynjyzm(var4) ? (class_1657)var4 : null;
         boolean var6 = this.byjelzpbojcrbjcccwc(var1);
         boolean var7 = !var6 && var5 != null && barmyywqevseuzkmjfd.bjseptxjpxetfonkurj() && this.bstoslxjkczgkbdfwtq();
         if (!var6 && !var7) {
            this.target = null;
            this.bozqslkttztmtnnudzc();
            this.btaeezyvjthnyopwyhc("Waiting for available controls");
         } else {
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var8 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
            class_1309 var9 = var8 != null ? var8.boljjsjvovrnvdobsdl() : null;
            if (var8 != null && var8.bgrqwfubfiviudzpilp() && var9 == null) {
               if (!var1) {
                  var8.boqnikmeyawofemsnxu();
               }

               this.target = null;
               this.bozqslkttztmtnnudzc();
               this.btaeezyvjthnyopwyhc("Owned swap follow-up interrupted");
            } else if (var9 != null && !this.bxlrbwggitbjmynjyzm(var9)) {
               if (!var1 && var8.bgrqwfubfiviudzpilp()) {
                  var8.boqnikmeyawofemsnxu();
               }

               this.target = null;
               this.bozqslkttztmtnnudzc();
            } else if ((!this.bxlmatrogqhhngijwkl.field_1724.method_24828() || var9 != null || this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk())
               && !this.bxlmatrogqhhngijwkl.field_1724.method_5765()
               && !this.bxlmatrogqhhngijwkl.field_1724.method_5681()) {
               class_1657 var10 = this.target;
               this.target = btdchorvxtjshyevxqm.bkctflqpmnptkckehdv(
                  var9 instanceof class_1657 var11 ? var11 : null, var5, () -> var2 ? this.btxiwhmrtxpvkpvyiqy() : this.bduerghvnfxovuowvek(var10)
               );
               if (this.target != var10) {
                  this.bozqslkttztmtnnudzc();
               }

               if (this.target == null) {
                  this.btaeezyvjthnyopwyhc(
                     this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk() ? "No target inside acquisition range" : "No target inside acquisition range and FOV"
                  );
               } else if (var7) {
                  this.bozqslkttztmtnnudzc();
                  this.btaeezyvjthnyopwyhc("Keeping equipment handoff target until native equipment is ready");
               } else if (this.bnaitjurctymebcgwlt()
                  && borvalxlozrjhuuxjgq.bkctflqpmnptkckehdv(
                     this.bxlmatrogqhhngijwkl.field_1724.method_24828(),
                     this.bxlmatrogqhhngijwkl.field_1724.method_5765(),
                     this.bxlmatrogqhhngijwkl.field_1724.method_5681(),
                     this.bxlmatrogqhhngijwkl.field_1724.method_6128(),
                     var9 != null,
                     this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk()
                  )) {
                  this.baoayrjqczafiycygwz = var9 == this.target
                     || this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_49814)
                     || this.btbjpejiqeogwngfxry.bmwcsftxhkayxvxszyk()
                        && var8 != null
                        && (var1 ? var8.bqvfnbleutdmpguxhqn(this.target) : var8.brtrqdjaojhkiehriqq(this.target));
                  this.bzatmtgbbgwglpohznt = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
                  if (!this.baoayrjqczafiycygwz) {
                     this.bozqslkttztmtnnudzc();
                     this.btaeezyvjthnyopwyhc("No allowed mace available for aim");
                  } else {
                     boolean var21 = this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk() && this.bowohsfgadaiynusplo.bmwcsftxhkayxvxszyk();
                     if (var21 || this.bfeoivsuabdhbcihaat != this.bxlmatrogqhhngijwkl.field_1724.field_6012) {
                        bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var12 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
                        float var13 = this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk() && var12 != null
                           ? var12.yaw()
                           : this.bxlmatrogqhhngijwkl.field_1724.method_36454();
                        float var14 = this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk() && var12 != null
                           ? var12.pitch()
                           : this.bxlmatrogqhhngijwkl.field_1724.method_36455();
                        double[] var15 = null;
                        if (this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk() && var9 == null) {
                           double var16 = this.bpefetpjqlhoziwncan();
                           class_243 var18 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
                           class_243 var19 = bijbulkryqytymwnzzg.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl, var18);
                           if (bijbulkryqytymwnzzg.benumylyzzmtucdkghr(this.target, var19, var16)) {
                              bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw var20 = bhlyshbexvcyigjdcjy.bkctflqpmnptkckehdv(
                                 this.target.method_5829(),
                                 var19,
                                 var16,
                                 bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq(),
                                 var13,
                                 var14,
                                 this.bxlmatrogqhhngijwkl.field_1724.method_36454(),
                                 this.bxlmatrogqhhngijwkl.field_1724.method_36455(),
                                 this.btrcogdwfvinskdjjtm.bhjfvyxsgudcgswdbor()
                              );
                              if (var20 != null) {
                                 var15 = new double[]{var20.yaw(), var20.pitch()};
                              }
                           }

                           if (var15 == null
                              && this.target == var10
                              && this.btoaouktnpbxtjiradu()
                              && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
                                 var12,
                                 this.bssjifcbliuubueddkh,
                                 this.bxlmatrogqhhngijwkl.field_1724,
                                 this.bxlmatrogqhhngijwkl.field_1687,
                                 this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
                                 this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
                                 this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
                                 this.bxlmatrogqhhngijwkl.field_1724.method_5751()
                              )
                              && bijbulkryqytymwnzzg.benumylyzzmtucdkghr(this.target, var18, var16)
                              && bhlykzwhukwxffliqda.benumylyzzmtucdkghr(this.target, var12.yaw(), var12.pitch(), var16)) {
                              this.bnnomzptxgsodifbjhv.bobwzwehhhdsnmvhjhg();
                              var15 = new double[]{var12.yaw(), var12.pitch()};
                           }
                        }

                        if (var15 == null) {
                           var15 = this.bqvdvpmbaqjnapcphxm(this.bkctflqpmnptkckehdv(this.target, var13, var14));
                        }

                        if (this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk() && !this.bvgzgwrclrwtmyyzdmz((float)var15[0], (float)var15[1])) {
                           var15 = this.bqvdvpmbaqjnapcphxm(this.target.method_5829().method_1005());
                        }

                        bqyxddazzmwxujpdztu.benumylyzzmtucdkghr var22 = this.bnnomzptxgsodifbjhv
                           .bkctflqpmnptkckehdv(
                              var13,
                              var14,
                              var15[0],
                              var15[1],
                              var21 ? 10.0 : this.bizcjxrmyctegrzjnti.bhjfvyxsgudcgswdbor(),
                              var21 ? 10.0 : this.blekjajpdowhtcxocjr.bhjfvyxsgudcgswdbor(),
                              Math.max(1.0E-4, bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq()),
                              var21 ? "Blatant" : this.bqixxexvvhbwjnjwmby.bftnhtyrririhlmzfns()
                           );
                        if (Double.isFinite(var22.yaw()) && Double.isFinite(var22.pitch())) {
                           this.bpbckjnjkmjpfubpxwx = (float)var22.yaw();
                           this.bqmydyyvhqqepkjvrfx = (float)var22.pitch();
                           this.bfeoivsuabdhbcihaat = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
                           this.bjpjiiacjrcdserjgim = this.target;
                           this.bgzaducvwdwuxiksyav(var9);
                        }
                     } else if (this.target != this.bjpjiiacjrcdserjgim) {
                        this.baoayrjqczafiycygwz = false;
                        this.btaeezyvjthnyopwyhc("Waiting for the next configured aim step");
                     } else {
                        this.bgzaducvwdwuxiksyav(var9);
                     }
                  }
               } else {
                  this.bozqslkttztmtnnudzc();
               }
            } else {
               this.target = null;
               this.bozqslkttztmtnnudzc();
               this.btaeezyvjthnyopwyhc("Waiting for an airborne target");
            }
         }
      }
   }

   private void bgzaducvwdwuxiksyav(class_1297 var1) {
      if (this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk()) {
         this.byqspmthzzdqsfdmlff = new btdchorvxtjshyevxqm.bkctflqpmnptkckehdv(
            this.bjusblpmrpgggbdmrzy, this.bqvfnbleutdmpguxhqn, this.bssjifcbliuubueddkh, this.target, this.bzatmtgbbgwglpohznt
         );
      }

      if (this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk()) {
         this.bwleoywiofjzywbxvum = true;
         if (bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != this) {
            this.bwleoywiofjzywbxvum = false;
            this.bozqslkttztmtnnudzc();
            this.btaeezyvjthnyopwyhc("Waiting for rotation ownership");
         } else {
            this.btaeezyvjthnyopwyhc(var1 == null ? "Preparing silent mace aim" : "Aiming owned swap follow-up");
         }
      } else if (bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == this) {
         this.bxlmatrogqhhngijwkl.field_1724.method_36456(this.bpbckjnjkmjpfubpxwx);
         this.bxlmatrogqhhngijwkl.field_1724.method_36457(this.bqmydyyvhqqepkjvrfx);
      } else {
         this.bozqslkttztmtnnudzc();
      }
   }

   private boolean bnaitjurctymebcgwlt() {
      return borvalxlozrjhuuxjgq.bvgzgwrclrwtmyyzdmz(this.bjnnpfaydqanpmvihfs.bmwcsftxhkayxvxszyk(), this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk());
   }

   private boolean broybyisgborsmrizcr() {
      return this.bnaitjurctymebcgwlt() && (!this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk() || !this.bowohsfgadaiynusplo.bmwcsftxhkayxvxszyk());
   }

   private boolean bduerghvnfxovuowvek(class_1297 var1) {
      if (!this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk()) {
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
            this.btrcogdwfvinskdjjtm.bhjfvyxsgudcgswdbor()
         );
      } else {
         return false;
      }
   }

   private boolean bvgzgwrclrwtmyyzdmz(float var1, float var2) {
      if (!this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk()) {
         return true;
      } else {
         beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var3 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
         return bscesnbzsvqjaftmpal.bhchzcpptyvoksmewkr(var3.yaw(), var3.pitch(), var1, var2, this.btrcogdwfvinskdjjtm.bhjfvyxsgudcgswdbor());
      }
   }

   private class_1657 bduerghvnfxovuowvek(class_1657 var1) {
      return this.bxlrbwggitbjmynjyzm(var1)
            && this.bduerghvnfxovuowvek((class_1297)var1)
            && !(
               this.bxlmatrogqhhngijwkl.field_1724.method_33571().method_1022(var1.method_5829().method_1005())
                  > this.byiymelyczmxbkqhzwc.bhjfvyxsgudcgswdbor()
            )
            && (this.bffmdoomhbtqpjfpdwi.bmwcsftxhkayxvxszyk() || this.bxlmatrogqhhngijwkl.field_1724.method_6057(var1))
         ? var1
         : null;
   }

   private class_1657 btxiwhmrtxpvkpvyiqy() {
      if (!this.bnaitjurctymebcgwlt()) {
         return this.bxlrbwggitbjmynjyzm(this.bxlmatrogqhhngijwkl.field_1692) ? (class_1657)this.bxlmatrogqhhngijwkl.field_1692 : null;
      } else {
         class_1657 var1 = null;
         double var2 = Double.POSITIVE_INFINITY;
         int var4 = Integer.MAX_VALUE;
         class_1657 var5 = null;
         int var6 = Integer.MAX_VALUE;
         class_243 var7 = this.bxlmatrogqhhngijwkl.field_1724.method_33571();
         class_243 var8 = this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk() ? bijbulkryqytymwnzzg.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl, var7) : null;
         double var9 = this.bpefetpjqlhoziwncan();
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var11 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
         boolean var12 = this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk()
            && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
               var11,
               this.bssjifcbliuubueddkh,
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
               this.bxlmatrogqhhngijwkl.field_1724.method_5751()
            );

         for (class_1657 var14 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
            if (this.bxlrbwggitbjmynjyzm(var14) && this.bduerghvnfxovuowvek((class_1297)var14)) {
               class_243 var15 = var14.method_5829().method_1005();
               double var16 = var7.method_1022(var15);
               if (!(var16 > this.byiymelyczmxbkqhzwc.bhjfvyxsgudcgswdbor())
                  && (this.bffmdoomhbtqpjfpdwi.bmwcsftxhkayxvxszyk() || this.bxlmatrogqhhngijwkl.field_1724.method_6057(var14))) {
                  double[] var18 = this.bqvdvpmbaqjnapcphxm(var15);
                  double var19 = bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var18[0] - this.bxlmatrogqhhngijwkl.field_1724.method_36454());
                  double var21 = var18[1] - this.bxlmatrogqhhngijwkl.field_1724.method_36455();
                  if (borvalxlozrjhuuxjgq.bkctflqpmnptkckehdv(
                     this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk(),
                     var19,
                     var21,
                     this.bypdqhmjwqvqezerony.bhjfvyxsgudcgswdbor(),
                     this.beztkyoxoptwajdovaf.bhjfvyxsgudcgswdbor()
                  )) {
                     String var25 = this.bbozxvxfwqbthogsdzu.bftnhtyrririhlmzfns();

                     double var23 = switch (var25) {
                        case "Distance" -> var16;
                        case "Health" -> var14.method_6032() + var14.method_6067();
                        default -> Math.hypot(var19, var21);
                     };
                     if (var14 == this.target) {
                        var23 -= 0.25;
                     }

                     boolean var27 = bijbulkryqytymwnzzg.benumylyzzmtucdkghr(var14, var7, var9);
                     int var28 = var27
                           && var12
                           && this.bvgzgwrclrwtmyyzdmz(var11.yaw(), var11.pitch())
                           && bhlykzwhukwxffliqda.benumylyzzmtucdkghr(var14, var11.yaw(), var11.pitch(), var9)
                        ? 0
                        : (bijbulkryqytymwnzzg.benumylyzzmtucdkghr(var14, var8, var9) ? 1 : (var27 ? 2 : 3));
                     if (var14 == this.target) {
                        var5 = var14;
                        var6 = var28;
                     }

                     if (var28 < var4 || var28 == var4 && var23 < var2) {
                        var1 = var14;
                        var2 = var23;
                        var4 = var28;
                     }
                  }
               }
            }
         }

         return bfnsuzvcsbyccduijpu.bkctflqpmnptkckehdv(this.bothwkfqytjgmippskt.bmwcsftxhkayxvxszyk(), var5 != null, var6, var4) ? var5 : var1;
      }
   }

   private class_243 bkctflqpmnptkckehdv(class_1657 var1, float var2, float var3) {
      return bcifyccxyqvmcodcekh.bkctflqpmnptkckehdv(
         var1.method_5829(),
         this.bxlmatrogqhhngijwkl.field_1724.method_33571(),
         var1.method_23320(),
         this.bptbdhjdogcfbqhpuiy.bftnhtyrririhlmzfns(),
         this.bcoglxwqqnpupymfmuq.bhjfvyxsgudcgswdbor() / 100.0,
         this.bdmcrxgzzvkcwtxtnru.bmwcsftxhkayxvxszyk(),
         this.bxlmatrogqhhngijwkl.field_1724.field_6012,
         var1.method_5628(),
         bdouxrpiozhfqfxdiem.bwleoywiofjzywbxvum(),
         bdouxrpiozhfqfxdiem.bjbxqmevnksivfxyfda(),
         this.bpefetpjqlhoziwncan(),
         Math.max(1.0E-4, bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq()),
         var2,
         var3
      );
   }

   private double bpefetpjqlhoziwncan() {
      class_1799 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
      if (!var1.method_31574(class_1802.field_49814) && !var1.method_31573(class_3489.field_42612)) {
         bsxubcxqdnuuobulofm var2 = bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
         if (this.btbjpejiqeogwngfxry.bmwcsftxhkayxvxszyk() && var2 != null && var2.blnkycjhotsdbmeggss()) {
            double var3 = 0.0;

            for (int var5 = 0; var5 < 9; var5++) {
               class_1799 var6 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var5);
               if (var2.bvnzeoacxveukyzsydh(var5) && var2.buuuwxrkhcvqfgqfdsm(var5) != Integer.MAX_VALUE && var6.method_58694(class_9334.field_63631) == null) {
                  double var7 = bziigdqomabhegwdmdh.bzymntlblsnqldtneim(
                     bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, var6).method_76739(this.bxlmatrogqhhngijwkl.field_1724)
                  );
                  if (Double.isFinite(var7) && var7 > 0.0) {
                     var3 = Math.max(var3, var7);
                  }
               }
            }

            return Double.isFinite(var3) ? var3 : 0.0;
         } else {
            return 0.0;
         }
      } else {
         return bziigdqomabhegwdmdh.bzymntlblsnqldtneim(
            bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, var1).method_76739(this.bxlmatrogqhhngijwkl.field_1724)
         );
      }
   }

   private double[] bqvdvpmbaqjnapcphxm(class_243 var1) {
      return bcifyccxyqvmcodcekh.bqvfnbleutdmpguxhqn(this.bxlmatrogqhhngijwkl.field_1724.method_33571(), var1);
   }

   public boolean bzszyxyyfxuuqsfgisx() {
      this.bwkbdovgdihcydpctbp();
      int var1 = this.target == null ? -1 : this.target.method_5628();
      double var2 = this.bxlmatrogqhhngijwkl.field_1724 == null ? Double.NaN : this.bxlmatrogqhhngijwkl.field_1724.field_6017;
      int var4 = this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
      this.bjwekpewusthgjkzrfn = true;
      this.bfeltqxrfptdqsyfcza = "Not evaluated";
      this.bwozlvkxpdpcpatzoht = "";
      boolean var5 = this.bogseelnkinvlilfomw();
      boolean var6 = false;
      this.buqooxgafxzssnivwvy = false;
      this.bpjalsrluvvddbhlrzg = "none";
      this.btnysahdskvbbnlgxiz = "not-tested";
      this.bpzcesqquoxvgfykmlh = Double.NaN;

      boolean var8;
      try {
         boolean var7 = this.buqegusfhdrohahxtua();
         var6 = true;
         var8 = var7;
      } finally {
         if (!this.buqooxgafxzssnivwvy) {
            this.bbkjkqwyutjcioxgfip.bobwzwehhhdsnmvhjhg();
         }

         this.bjwekpewusthgjkzrfn = false;
         this.biwsgmvcldpvnvhgvjt
            .bkctflqpmnptkckehdv(
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bssjifcbliuubueddkh,
               this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.field_6012,
               var1,
               var2,
               var4,
               this.bpjalsrluvvddbhlrzg,
               this.btnysahdskvbbnlgxiz,
               this.bpzcesqquoxvgfykmlh,
               this.bfeltqxrfptdqsyfcza
            );
         if (var6 && !"Context unavailable".equals(this.bwozlvkxpdpcpatzoht)) {
            this.biwsgmvcldpvnvhgvjt
               .bkctflqpmnptkckehdv(
                  var5,
                  var4,
                  var2,
                  this.bwozlvkxpdpcpatzoht.isEmpty() ? this.bfeltqxrfptdqsyfcza : this.bwozlvkxpdpcpatzoht,
                  this.bpjalsrluvvddbhlrzg,
                  this.btnysahdskvbbnlgxiz
               );
         } else {
            this.biwsgmvcldpvnvhgvjt.bajmssmacdwpltqhnet();
         }

         if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1755 == null) {
            String var12 = this.biwsgmvcldpvnvhgvjt
               .brtrqdjaojhkiehriqq(this.bxlmatrogqhhngijwkl.field_1724.field_6012, this.buydhrddyuazyikiycz.bmwcsftxhkayxvxszyk());
            if (var12 != null) {
               try {
                  this.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470("[Auto Mace] " + var12), false);
               } catch (RuntimeException var17) {
               }
            }
         }
      }

      return var8;
   }

   private boolean bogseelnkinvlilfomw() {
      try {
         if (this.bxlmatrogqhhngijwkl.field_1724 == null
            || this.bxlmatrogqhhngijwkl.field_1687 == null
            || this.bxlmatrogqhhngijwkl.field_1755 != null
            || this.bxlmatrogqhhngijwkl.field_1724.method_24828()
            || this.bxlmatrogqhhngijwkl.field_1724.method_6128()
            || this.bxlmatrogqhhngijwkl.field_1724.field_6017 <= 0.0
            || !Double.isFinite(this.bxlmatrogqhhngijwkl.field_1724.field_6017)
            || this.bxlmatrogqhhngijwkl.field_1724.method_18798().field_1351 >= 0.0) {
            return false;
         }

         for (int var1 = 0; var1 < 9; var1++) {
            if (this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_49814)) {
               return true;
            }
         }
      } catch (RuntimeException var2) {
      }

      return false;
   }

   public String bwovtzpbrsxuwycxmfp() {
      return this.biwsgmvcldpvnvhgvjt.bzjtgsqmhfsoakmwffy();
   }

   public class_1297 bdjcnpfhswrxpzaoxmo() {
      return this.bcejmfqorgdenoemocy(this.target) ? this.target : null;
   }

   public boolean bzjtgsqmhfsoakmwffy(class_1297 var1) {
      if (this.biznfmsqkykahqagejv.bzasaihdbjxonxhsoky("Late Contact")
         && var1 != null
         && var1 == this.target
         && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this
         && this.bxdxhihvtwqgjhczqsu(var1)) {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         bclvscjiupdqljjgubw var3 = this.btbjpejiqeogwngfxry.bmwcsftxhkayxvxszyk() && var2 != null ? var2.bgwhwihbukxgcmfkmlw(this.target) : null;
         class_1799 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
         if (var3 != null && var3.isAxe()) {
            return false;
         } else {
            if (!var4.method_31574(class_1802.field_49814)) {
               if (var3 == null || var3.slot() < 0 || var3.slot() > 8) {
                  return false;
               }

               var4 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3.slot());
            }

            if (!var4.method_31574(class_1802.field_49814)) {
               return false;
            } else {
               bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var5 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
               return bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
                        var5,
                        this.bssjifcbliuubueddkh,
                        this.bxlmatrogqhhngijwkl.field_1724,
                        this.bxlmatrogqhhngijwkl.field_1687,
                        this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
                        this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
                        this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
                        this.bxlmatrogqhhngijwkl.field_1724.method_5751()
                     )
                     && this.bkctflqpmnptkckehdv(var1, var4, var5.yaw(), var5.pitch())
                  ? this.bbkjkqwyutjcioxgfip.bkctflqpmnptkckehdv(this.blkiutnytucegmqumyt(), this.bekojfbgwtaepmklxhk(var4))
                  : false;
            }
         }
      } else {
         return false;
      }
   }

   private bebkbgiicfwcoxzhjvh.bkctflqpmnptkckehdv blkiutnytucegmqumyt() {
      return new bebkbgiicfwcoxzhjvh.bkctflqpmnptkckehdv(
         this.bxlmatrogqhhngijwkl.field_1724,
         this.bxlmatrogqhhngijwkl.field_1687,
         this.bssjifcbliuubueddkh,
         this.target,
         this.bxlmatrogqhhngijwkl.field_1724.field_6012
      );
   }

   private bebkbgiicfwcoxzhjvh.benumylyzzmtucdkghr bekojfbgwtaepmklxhk(class_1799 var1) {
      class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_33571();
      class_243 var3 = bijbulkryqytymwnzzg.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl, var2);
      double var4 = this.bxlmatrogqhhngijwkl.field_1724.method_23318() - this.target.method_5829().field_1325;
      double var6 = var3 == null ? Double.NaN : var4 + var3.field_1351 - var2.field_1351;
      double var8 = bziigdqomabhegwdmdh.bzymntlblsnqldtneim(
         bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, var1).method_76739(this.bxlmatrogqhhngijwkl.field_1724)
      );
      boolean var10 = this.target.method_24828() && this.target.method_18798().method_1027() <= 0.0025;
      return new bebkbgiicfwcoxzhjvh.benumylyzzmtucdkghr(
         true,
         true,
         var3 != null,
         var10,
         var3 != null && bijbulkryqytymwnzzg.benumylyzzmtucdkghr(this.target, var3, var8),
         var4,
         var6,
         this.bwwtqepiswwnymnmaew.bhjfvyxsgudcgswdbor()
      );
   }

   private boolean bhlnjkjecynkkuuajfo(class_1799 var1) {
      this.buqooxgafxzssnivwvy = true;
      if (this.biznfmsqkykahqagejv.bzasaihdbjxonxhsoky("Late Contact") && var1.method_31574(class_1802.field_49814)) {
         return this.bbkjkqwyutjcioxgfip.benumylyzzmtucdkghr(this.blkiutnytucegmqumyt(), this.bekojfbgwtaepmklxhk(var1));
      } else {
         this.bbkjkqwyutjcioxgfip.bobwzwehhhdsnmvhjhg();
         return false;
      }
   }

   public boolean bxdxhihvtwqgjhczqsu(class_1297 var1) {
      if (this.bdjcnpfhswrxpzaoxmo() == var1
         && var1 != null
         && this.bszckwcugsbsuzhekpq(true)
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5765()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5681()) {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         if (var2 == null || var2.boljjsjvovrnvdobsdl() == null && !var2.bgrqwfubfiviudzpilp()) {
            bclvscjiupdqljjgubw var3 = this.btbjpejiqeogwngfxry.bmwcsftxhkayxvxszyk() && var2 != null ? var2.bgwhwihbukxgcmfkmlw(this.target) : null;
            boolean var4 = var3 != null && var3.isAxe();
            boolean var5 = var3 != null && var3.isShieldAxe();
            if (!bclvscjiupdqljjgubw.allowsFall(
               this.bxlmatrogqhhngijwkl.field_1724.method_24828(),
               this.bxlmatrogqhhngijwkl.field_1724.method_6128(),
               this.bxlmatrogqhhngijwkl.field_1724.field_6017,
               this.bcqlwmvqiuquedhogfp.bhjfvyxsgudcgswdbor(),
               var5
            )) {
               return false;
            } else {
               class_1799 var6 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
               if (var4 || !var6.method_31574(class_1802.field_49814)) {
                  if (var3 == null || var3.slot() < 0 || var3.slot() > 8) {
                     return false;
                  }

                  var6 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3.slot());
               }

               return bziigdqomabhegwdmdh.bkctflqpmnptkckehdv(
                  this.bzbkiidzxauyyhdmaym.bmwcsftxhkayxvxszyk(),
                  this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.0F),
                  this.bxlmatrogqhhngijwkl.field_1724.method_75202(var6, 0)
               );
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean buqegusfhdrohahxtua() {
      if (!this.bdtsnufgzuzaqvxivlt()) {
         this.bwozlvkxpdpcpatzoht = "Context unavailable";
         this.btaeezyvjthnyopwyhc("Waiting for an eligible target and available controls");
         return false;
      } else if (!this.bqyjloykbbcjodhwipf()) {
         this.bwozlvkxpdpcpatzoht = "Controls unavailable";
         this.btaeezyvjthnyopwyhc("Waiting for an eligible target and available controls");
         return false;
      } else if (this.target == null) {
         this.bwozlvkxpdpcpatzoht = "No target";
         this.btaeezyvjthnyopwyhc("Waiting for an eligible target and available controls");
         return false;
      } else if (!this.bxlrbwggitbjmynjyzm(this.target)) {
         this.bwozlvkxpdpcpatzoht = "Target ineligible";
         this.btaeezyvjthnyopwyhc("Waiting for an eligible target and available controls");
         return false;
      } else {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         if (var1 != null && var1.boljjsjvovrnvdobsdl() != null) {
            this.btaeezyvjthnyopwyhc("Waiting for owned axe-to-mace follow-up");
            return false;
         } else if (var1 != null && var1.bgrqwfubfiviudzpilp()) {
            if (!var1.bobwzwehhhdsnmvhjhg(this.target)) {
               var1.boqnikmeyawofemsnxu();
               this.btaeezyvjthnyopwyhc("Owned swap follow-up cancelled");
            } else {
               this.btaeezyvjthnyopwyhc("Waiting for owned axe-to-mace follow-up");
            }

            return false;
         } else if (this.bxlmatrogqhhngijwkl.field_1724.method_6128()) {
            barmyywqevseuzkmjfd var46 = barmyywqevseuzkmjfd.btymdqxjkevqtrjoquf();
            if (this.beheoxaqfjlwcncyafb.bmwcsftxhkayxvxszyk()
               && this.bgwurxvfycayhcshpjz()
               && var46 != null
               && this.bxlmatrogqhhngijwkl.field_1724.method_18798().field_1351 < -0.1
               && this.bxlmatrogqhhngijwkl.field_1724.method_23320() - this.target.method_23320() > this.bcqlwmvqiuquedhogfp.bhjfvyxsgudcgswdbor()
               && var46.bkqwgsrictoqtiazwbn(this.target)) {
               this.btaeezyvjthnyopwyhc("Waiting for native chestplate equipment");
               return true;
            } else {
               this.btaeezyvjthnyopwyhc("Waiting for falling attack controls after gliding");
               return false;
            }
         } else if (!this.bgwurxvfycayhcshpjz() || this.bxlmatrogqhhngijwkl.field_1724.method_5765() || this.bxlmatrogqhhngijwkl.field_1724.method_5681()) {
            this.btaeezyvjthnyopwyhc("Waiting for available movement controls");
            return false;
         } else if (this.bxlmatrogqhhngijwkl.field_1761.method_2923()) {
            this.btaeezyvjthnyopwyhc("Waiting for the native mining action to finish");
            return false;
         } else {
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
            bclvscjiupdqljjgubw var3 = this.btbjpejiqeogwngfxry.bmwcsftxhkayxvxszyk() && var2 != null ? var2.bgwhwihbukxgcmfkmlw(this.target) : null;
            boolean var4 = var3 != null && var3.isShieldAxe();
            this.bpjalsrluvvddbhlrzg = var3 == null ? "none" : var3.kind().name();
            if (!bclvscjiupdqljjgubw.allowsFall(
               this.bxlmatrogqhhngijwkl.field_1724.method_24828(),
               this.bxlmatrogqhhngijwkl.field_1724.method_6128(),
               this.bxlmatrogqhhngijwkl.field_1724.field_6017,
               this.bcqlwmvqiuquedhogfp.bhjfvyxsgudcgswdbor(),
               var4
            )) {
               this.btaeezyvjthnyopwyhc("Waiting for fall threshold");
               return false;
            } else {
               long var5 = System.nanoTime();
               if (this.bknforjdaiyaisfgcpc.bsxubcxqdnuuobulofm(this.bxlmatrogqhhngijwkl.field_1724.field_6012, var5)
                  && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
                     this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
                  )
                  && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()) {
                  boolean var7 = this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk();
                  if (var7
                     ? this.bfnsuzvcsbyccduijpu() && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this
                     : (bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null || bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == this)
                        && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null) {
                     class_1799 var8 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
                     boolean var9 = var3 != null && var3.isAxe() || !var8.method_31574(class_1802.field_49814);
                     if (var9) {
                        if (!this.btbjpejiqeogwngfxry.bmwcsftxhkayxvxszyk() || var2 == null) {
                           this.btaeezyvjthnyopwyhc("Mace Swap cooperation unavailable");
                           return false;
                        }

                        int var10 = var3 == null ? -1 : var3.slot();
                        if (var10 < 0) {
                           this.btaeezyvjthnyopwyhc("No permitted mace for this attack");
                           return false;
                        }

                        var8 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var10);
                     }

                     class_1799 var47 = var8;
                     if (var3 != null && var3.isAxe()) {
                        int var11 = var2 == null ? -1 : var2.bfxqezogxjgsojjjzvw(this.target);
                        var47 = var11 >= 0 && var11 < 9 ? this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var11) : class_1799.field_8037;
                     }

                     bpzotoruksazpirqayu.benumylyzzmtucdkghr var48 = bpzotoruksazpirqayu.bkctflqpmnptkckehdv(this.target, var47);
                     if (var48 != null && !var48.bmmkgxmjvlxlvmqsszn(var47)) {
                        this.btaeezyvjthnyopwyhc("Waiting for the shared spear-to-mace fall opportunity");
                        return false;
                     } else {
                        bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var12 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
                        if (var12 == null) {
                           this.btaeezyvjthnyopwyhc("Waiting for a dispatched movement pose");
                           return false;
                        } else {
                           beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var13 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
                           if (var7
                              && !bscesnbzsvqjaftmpal.bhchzcpptyvoksmewkr(
                                 var13.yaw(), var13.pitch(), var12.yaw(), var12.pitch(), this.btrcogdwfvinskdjjtm.bhjfvyxsgudcgswdbor()
                              )) {
                              this.btaeezyvjthnyopwyhc("Waiting for a native attack direction inside Silent FOV");
                              return false;
                           } else {
                              float var14 = var7 ? var12.yaw() : this.bxlmatrogqhhngijwkl.field_1724.method_36454();
                              float var15 = var7 ? var12.pitch() : this.bxlmatrogqhhngijwkl.field_1724.method_36455();
                              this.btnysahdskvbbnlgxiz = "dispatched-ray";
                              if (!this.bkctflqpmnptkckehdv(this.target, var8, var14, var15)) {
                                 this.btaeezyvjthnyopwyhc("Waiting for a visible native attack ray");
                                 return false;
                              } else {
                                 this.btnysahdskvbbnlgxiz = "proposed-item";
                                 if (!bziigdqomabhegwdmdh.bkctflqpmnptkckehdv(
                                    this.bzbkiidzxauyyhdmaym.bmwcsftxhkayxvxszyk(),
                                    this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.0F),
                                    this.bxlmatrogqhhngijwkl.field_1724.method_75202(var8, 0)
                                 )) {
                                    this.btaeezyvjthnyopwyhc(
                                       this.bzbkiidzxauyyhdmaym.bmwcsftxhkayxvxszyk()
                                          ? "Waiting for native full charge or item cooldown"
                                          : "Waiting for native item eligibility"
                                    );
                                    return false;
                                 } else {
                                    this.btnysahdskvbbnlgxiz = "ticket";
                                    byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var16 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
                                    if (var16 == null || var16.connection() != this.bssjifcbliuubueddkh || var16.epoch() <= 0L) {
                                       this.btaeezyvjthnyopwyhc("Waiting for matching native attack admission");
                                       return false;
                                    } else if (this.bhlnjkjecynkkuuajfo(var8)) {
                                       this.btnysahdskvbbnlgxiz = "late-contact";
                                       this.btaeezyvjthnyopwyhc("Waiting for later contact (up to 2 ticks)");
                                       return false;
                                    } else {
                                       try (beysvrqjyqeyqylkdbq.bkctflqpmnptkckehdv var17 = beysvrqjyqeyqylkdbq.bkctflqpmnptkckehdv(var13)) {
                                          this.bknforjdaiyaisfgcpc.buwpotudoctfmwsyugj(this.bxlmatrogqhhngijwkl.field_1724.field_6012);
                                          class_239 var18 = this.bxlmatrogqhhngijwkl.field_1765;
                                          class_1297 var19 = this.bxlmatrogqhhngijwkl.field_1692;
                                          class_746 var20 = this.bxlmatrogqhhngijwkl.field_1724;
                                          class_638 var21 = this.bxlmatrogqhhngijwkl.field_1687;
                                          Object var22 = this.bssjifcbliuubueddkh;
                                          class_1657 var23 = this.target;
                                          class_239 var24 = null;
                                          float var25 = var20.method_36454();
                                          float var26 = var20.method_36455();
                                          float var27 = var20.method_5791();
                                          int var28 = var20.method_31548().method_67532();
                                          int var29 = var20.field_6012;
                                          class_1799 var30 = var20.method_6047().method_7972();
                                          this.bwzwohejzbarawrmbnu = this.target;
                                          this.biahfctrawwkaaxejgk = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
                                          this.bglkectxzpvwqbotxfz = this.bssjifcbliuubueddkh;
                                          this.bajywaqofkixxhptpli = var12;
                                          this.bkzqvnjkrdzddhtydkr = var16;
                                          this.bwhikyhvpbjlampftpx = var4;

                                          try {
                                             var20.method_36456(var12.yaw());
                                             var20.method_36457(var12.pitch());
                                             var20.method_5847(var12.yaw());
                                             this.btnysahdskvbbnlgxiz = "preparation";
                                             if (var9 && !var2.bvgzgwrclrwtmyyzdmz(this.target)) {
                                                var2.boqnikmeyawofemsnxu();
                                                this.btaeezyvjthnyopwyhc("Weapon preparation cancelled");
                                                return this.bkctflqpmnptkckehdv(var2, var16, var20, var21, var22, var29, var28, var30);
                                             }

                                             if (var48 != null && var9) {
                                                var2.bkctflqpmnptkckehdv(var48);
                                             }

                                             this.btnysahdskvbbnlgxiz = "actual-proof";
                                             if (!this.bjjgvjuycdfylyejgkz(this.target)) {
                                                if (var2 != null) {
                                                   var2.boqnikmeyawofemsnxu();
                                                }

                                                this.btaeezyvjthnyopwyhc("Prepared native attack rejected");
                                                return this.bkctflqpmnptkckehdv(var2, var16, var20, var21, var22, var29, var28, var30);
                                             }

                                             this.btnysahdskvbbnlgxiz = "native-closest";
                                             class_239 var31 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var20, var20.method_6047())
                                                .method_76733(var20, 1.0F, var0 -> !var0.method_7325() && var0.method_5863());
                                             if (var31 != null) {
                                                this.bpzcesqquoxvgfykmlh = var31.method_17784().method_1022(var20.method_33571());
                                             }

                                             if (!(var31 instanceof class_3966 var32 && var32.method_17782() == this.target)) {
                                                if (var2 != null) {
                                                   var2.boqnikmeyawofemsnxu();
                                                }

                                                this.btaeezyvjthnyopwyhc("Native selected-weapon ray missed the target");
                                                return this.bkctflqpmnptkckehdv(var2, var16, var20, var21, var22, var29, var28, var30);
                                             }

                                             bpzotoruksazpirqayu.bkctflqpmnptkckehdv var52 = null;
                                             if (var48 != null) {
                                                if (!var48.bmmkgxmjvlxlvmqsszn(var47)) {
                                                   if (var2 != null) {
                                                      var2.boqnikmeyawofemsnxu();
                                                   }

                                                   this.btaeezyvjthnyopwyhc("Shared spear-to-mace opportunity changed");
                                                   return this.bkctflqpmnptkckehdv(var2, var16, var20, var21, var22, var29, var28, var30);
                                                }

                                                if (var20.method_6047().method_31574(class_1802.field_49814)) {
                                                   var52 = var48.bfxqezogxjgsojjjzvw(this.target, var20.method_6047());
                                                   if (var52 == null) {
                                                      if (var2 != null) {
                                                         var2.boqnikmeyawofemsnxu();
                                                      }

                                                      this.btaeezyvjthnyopwyhc("Shared spear-to-mace admission changed");
                                                      return this.bkctflqpmnptkckehdv(var2, var16, var20, var21, var22, var29, var28, var30);
                                                   }
                                                }
                                             }

                                             var24 = var31;
                                             this.bxlmatrogqhhngijwkl.field_1765 = var31;
                                             this.bxlmatrogqhhngijwkl.field_1692 = this.target;
                                             this.btnysahdskvbbnlgxiz = "native-invoke";
                                             ((MinecraftAttackInvoker)this.bxlmatrogqhhngijwkl).bullet$invokeStartAttack();
                                             boolean var34 = bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr(var16);
                                             if (var34 && var52 != null) {
                                                var52.commit();
                                             }

                                             double var35 = var34
                                                   && this.bhhtriifcrroimbzjzu.bvxiifkhmtbttqinsio() != this.bhhtriifcrroimbzjzu.bssqwvmfvyzmqkwuelc()
                                                ? ThreadLocalRandom.current()
                                                   .nextDouble(this.bhhtriifcrroimbzjzu.bssqwvmfvyzmqkwuelc(), this.bhhtriifcrroimbzjzu.bvxiifkhmtbttqinsio())
                                                : this.bhhtriifcrroimbzjzu.bssqwvmfvyzmqkwuelc();
                                             this.bknforjdaiyaisfgcpc.bkctflqpmnptkckehdv(System.nanoTime(), var35, var34);
                                             this.btaeezyvjthnyopwyhc(var34 ? "Native attack admitted" : "Native attempt awaiting admission");
                                          } finally {
                                             this.bwzwohejzbarawrmbnu = null;
                                             this.bglkectxzpvwqbotxfz = null;
                                             this.bajywaqofkixxhptpli = null;
                                             this.bkzqvnjkrdzddhtydkr = null;
                                             this.bwhikyhvpbjlampftpx = false;
                                             byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var38 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
                                             boolean var39 = this.bxlmatrogqhhngijwkl.field_1724 == var20
                                                && this.bxlmatrogqhhngijwkl.field_1687 == var21
                                                && this.bxlmatrogqhhngijwkl.method_1562() != null
                                                && this.bxlmatrogqhhngijwkl.method_1562().method_48296() == var22
                                                && var38 != null
                                                && var38.epoch() == var16.epoch();
                                             if (var39) {
                                                this.bxlmatrogqhhngijwkl.field_1765 = var18;
                                                this.bxlmatrogqhhngijwkl.field_1692 = var19;
                                             } else {
                                                if (var24 != null && this.bxlmatrogqhhngijwkl.field_1765 == var24) {
                                                   this.bxlmatrogqhhngijwkl.field_1765 = null;
                                                }

                                                if (this.bxlmatrogqhhngijwkl.field_1692 == var23) {
                                                   this.bxlmatrogqhhngijwkl.field_1692 = null;
                                                }
                                             }

                                             var20.method_36456(var25);
                                             var20.method_36457(var26);
                                             var20.method_5847(var27);
                                          }

                                          return true;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     this.btaeezyvjthnyopwyhc(var7 ? "Waiting for silent rotation ownership" : "Waiting for visible rotation ownership");
                     return false;
                  }
               } else {
                  this.btaeezyvjthnyopwyhc("Waiting for native attack timing");
                  return false;
               }
            }
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1,
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2,
      Object var3,
      Object var4,
      Object var5,
      int var6,
      int var7,
      class_1799 var8
   ) {
      boolean var9 = var1 != null && var1.bwxbdufrcrtxbotjxpi();
      boolean var10 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bvyofmnwozeeismxipk();
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var11 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      boolean var12 = this.bxlmatrogqhhngijwkl.field_1724 == var3
         && this.bxlmatrogqhhngijwkl.field_1687 == var4
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1724.field_6012 == var6
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.method_1562().method_48296() == var5
         && var11 != null
         && var11.connection() == var2.connection()
         && var11.epoch() == var2.epoch();
      return !bmwotcneisoiblmrzis.bkctflqpmnptkckehdv(
         var12,
         !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(var3, var4, var6),
         bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur() && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs(),
         var12 && var11.admittedAttackSerial() == var2.admittedAttackSerial(),
         var12
            && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == var7
            && class_1799.method_7973(var8, this.bxlmatrogqhhngijwkl.field_1724.method_6047()),
         var10,
         var9
      );
   }

   private boolean bkctflqpmnptkckehdv(class_1297 var1, class_1799 var2, float var3, float var4) {
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var5 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
      if (var5 != null && (this.bajywaqofkixxhptpli == null || var5 == this.bajywaqofkixxhptpli)) {
         if (this.bxlrbwggitbjmynjyzm(var1)
            && Float.isFinite(var3)
            && Float.isFinite(var4)
            && !var2.method_7960()
            && var2.method_58694(class_9334.field_63631) == null
            && this.bxlmatrogqhhngijwkl.field_1724.method_6057(var1)
            && bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, var2)
               .method_76735(this.bxlmatrogqhhngijwkl.field_1724, var1.method_5829(), 0.0)) {
            double var6 = bziigdqomabhegwdmdh.bzymntlblsnqldtneim(
               bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, var2).method_76739(this.bxlmatrogqhhngijwkl.field_1724)
            );
            return bhlykzwhukwxffliqda.benumylyzzmtucdkghr(var1, var3, var4, var6)
               && bhlykzwhukwxffliqda.benumylyzzmtucdkghr(var1, var5.yaw(), var5.pitch(), var6);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean bjjgvjuycdfylyejgkz(class_1297 var1) {
      if (this.bgwurxvfycayhcshpjz()
         && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )
         && this.bwzwohejzbarawrmbnu == var1
         && this.bxlmatrogqhhngijwkl.field_1724.field_6012 == this.biahfctrawwkaaxejgk
         && this.bglkectxzpvwqbotxfz == this.bssjifcbliuubueddkh) {
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         if (this.bkzqvnjkrdzddhtydkr != null
            && var2 != null
            && var2.connection() == this.bkzqvnjkrdzddhtydkr.connection()
            && var2.epoch() == this.bkzqvnjkrdzddhtydkr.epoch()
            && this.bajywaqofkixxhptpli != null
            && var2.admittedAttackSerial() == this.bkzqvnjkrdzddhtydkr.admittedAttackSerial()
            && bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs() == this.bajywaqofkixxhptpli
            && this.bajywaqofkixxhptpli.connection() == this.bssjifcbliuubueddkh
            && this.bajywaqofkixxhptpli.player() == this.bxlmatrogqhhngijwkl.field_1724
            && this.bajywaqofkixxhptpli.level() == this.bxlmatrogqhhngijwkl.field_1687
            && buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv(
               this.bajywaqofkixxhptpli,
               this.bxlmatrogqhhngijwkl.field_1724.method_5791(),
               this.bxlmatrogqhhngijwkl.field_1724.method_36455(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
               this.bxlmatrogqhhngijwkl.field_1724.method_5751()
            )) {
            class_1799 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var4 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
            boolean var5 = this.btbjpejiqeogwngfxry.bmwcsftxhkayxvxszyk() && var4 != null && var4.bowcxqfcmiqxuqqpbbc(var1);
            return !bclvscjiupdqljjgubw.allowsActual(
                  this.bxlmatrogqhhngijwkl.field_1724.method_24828(),
                  this.bxlmatrogqhhngijwkl.field_1724.method_6128(),
                  this.bxlmatrogqhhngijwkl.field_1724.field_6017,
                  this.bcqlwmvqiuquedhogfp.bhjfvyxsgudcgswdbor(),
                  var3.method_31574(class_1802.field_49814),
                  var5,
                  this.bwhikyhvpbjlampftpx
               )
               ? false
               : bziigdqomabhegwdmdh.bkctflqpmnptkckehdv(
                     this.bzbkiidzxauyyhdmaym.bmwcsftxhkayxvxszyk(),
                     this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.0F),
                     this.bxlmatrogqhhngijwkl.field_1724.method_75202(var3, 0)
                  )
                  && this.bkctflqpmnptkckehdv(
                     var1, var3, this.bxlmatrogqhhngijwkl.field_1724.method_36454(), this.bxlmatrogqhhngijwkl.field_1724.method_36455()
                  );
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean bzabxccfmtvhlygaguo(class_1297 var0) {
      bkctflqpmnptkckehdv var1 = bhsnrimwibnfbmfefxn;
      return var1 == null || var1.bwzwohejzbarawrmbnu == null || var1.bjjgvjuycdfylyejgkz(var0);
   }

   public boolean bmuldcubxcgraziidor() {
      return this.blnkycjhotsdbmeggss() && this.btbjpejiqeogwngfxry.bmwcsftxhkayxvxszyk();
   }

   public boolean bkctflqpmnptkckehdv(class_1297 var1, double var2) {
      if (!this.bduerghvnfxovuowvek(var1)) {
         return false;
      } else {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var4 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         if (this.bqyjloykbbcjodhwipf()
            && this.btoaouktnpbxtjiradu()
            && this.bnaitjurctymebcgwlt()
            && this.target == var1
            && this.bxlrbwggitbjmynjyzm(var1)
            && (this.bwzwohejzbarawrmbnu == var1 || var4 != null && var4.boljjsjvovrnvdobsdl() == var1)) {
            if (this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk()
               ? this.bfnsuzvcsbyccduijpu() && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this
               : bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == this && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null) {
               bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var5 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
               double var6 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
                  .method_76739(this.bxlmatrogqhhngijwkl.field_1724);
               return var5 != null
                  && var5.connection() == this.bssjifcbliuubueddkh
                  && var5.player() == this.bxlmatrogqhhngijwkl.field_1724
                  && var5.level() == this.bxlmatrogqhhngijwkl.field_1687
                  && this.bvgzgwrclrwtmyyzdmz(var5.yaw(), var5.pitch())
                  && bhlykzwhukwxffliqda.benumylyzzmtucdkghr(var1, var5.yaw(), var5.pitch(), bziigdqomabhegwdmdh.brdmrfeixepxqautxdi(var2, var6));
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   private boolean bityksshptkwuqrmxhu() {
      if (this.bxlmatrogqhhngijwkl.field_1724 == null) {
         return false;
      } else {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         bpzotoruksazpirqayu var2 = bpzotoruksazpirqayu.bnxrmoqujmckcqrgirl();
         return bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw(
            this.bxlmatrogqhhngijwkl.field_1724.method_24828(),
            this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_49814),
            batqmzqcbmuzfjtbnmu.bihythbeutiufpabozq(),
            var1 != null && var1.boljjsjvovrnvdobsdl() != null,
            var2 != null && var2.blnkycjhotsdbmeggss()
         );
      }
   }

   public boolean bcejmfqorgdenoemocy(class_1297 var1) {
      return this.bityksshptkwuqrmxhu()
         ? false
         : this.bypjpzdmvbaqxbqiigq()
            && this.bnaitjurctymebcgwlt()
            && this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk()
            && this.baoayrjqczafiycygwz
            && this.target == var1
            && this.bxlrbwggitbjmynjyzm(var1)
            && this.bduerghvnfxovuowvek(var1)
            && !this.bxlmatrogqhhngijwkl.field_1724.method_5765()
            && !this.bxlmatrogqhhngijwkl.field_1724.method_5681()
            && !this.bxlmatrogqhhngijwkl.field_1724.method_6128()
            && btdchorvxtjshyevxqm.bkctflqpmnptkckehdv(
               this.byqspmthzzdqsfdmlff,
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bxlmatrogqhhngijwkl.method_1562().method_48296(),
               var1,
               this.bxlmatrogqhhngijwkl.field_1724.field_6012,
               true
            );
   }

   private boolean btoaouktnpbxtjiradu() {
      if (this.baoayrjqczafiycygwz
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bjusblpmrpgggbdmrzy == this.bxlmatrogqhhngijwkl.field_1724
         && this.bqvfnbleutdmpguxhqn == this.bxlmatrogqhhngijwkl.field_1687
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bssjifcbliuubueddkh == this.bxlmatrogqhhngijwkl.method_1562().method_48296()) {
         long var1 = (long)this.bxlmatrogqhhngijwkl.field_1724.field_6012 - this.bzatmtgbbgwglpohznt;
         return var1 >= 0L && var1 <= 1L;
      } else {
         return false;
      }
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.bityksshptkwuqrmxhu()
         ? false
         : this.bwleoywiofjzywbxvum
            && this.btoaouktnpbxtjiradu()
            && this.bnaitjurctymebcgwlt()
            && this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk()
            && this.bypjpzdmvbaqxbqiigq()
            && this.target != null
            && this.bxlrbwggitbjmynjyzm(this.target)
            && this.bduerghvnfxovuowvek((class_1297)this.target)
            && !this.bxlmatrogqhhngijwkl.field_1724.method_5765()
            && !this.bxlmatrogqhhngijwkl.field_1724.method_5681()
            && !this.bxlmatrogqhhngijwkl.field_1724.method_6128();
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bpbckjnjkmjpfubpxwx;
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.bqmydyyvhqqepkjvrfx;
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 15;
   }

   @Override
   public boolean bokmuatvkkcujorshaq() {
      return this.btoaouktnpbxtjiradu()
         && this.bnaitjurctymebcgwlt()
         && !this.bsrgxsuqftpnbifpyfi.bmwcsftxhkayxvxszyk()
         && this.bypjpzdmvbaqxbqiigq()
         && this.target != null
         && this.bxlrbwggitbjmynjyzm(this.target)
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5765()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5681()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6128();
   }

   @Override
   public int bhsjrhnqjzlkchufiwx() {
      return 9;
   }
}
