package com.bulletclient.client.module.modules.combat.mace;

import com.bulletclient.client.util.bhwsyceedqtibhozykq;
import com.bulletclient.client.util.borvalxlozrjhuuxjgq;
import com.bulletclient.client.util.byqzdheuyjzuyzckwpi;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;

public class bsxubcxqdnuuobulofm extends bhchzcpptyvoksmewkr {
   private static bsxubcxqdnuuobulofm bhfzrxtnbitsdpsgcpl;
   private com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvjybfzisyrrqqwmxdp;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhcaobiokrdslrujsif = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Smash Hits", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bkvyrypoinzvyjkxwyh = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Normal Hits", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgnydjvvleopxszrtjy = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Smash Fall Distance", 1.5, 1.5, 10.0, false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjkhgyarujqgfwjjrhe = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Require Full Charge", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bejrvchzrosayitksjk = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Pipeline Profile Revision", 1.0, 0.0, 2.147483647E9, true), () -> false
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw byokfukfexwfytzvcaf = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Smart Mace", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw byjmfpnpnqbsdueqaqb = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Players", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcsnmekbfgwatkeqiku = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Density", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsebkhmrkwyzbgqskji = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Density Minimum Fall", 1.5, 1.5, 20.0, false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvatrmowpwnlackxtbd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Density Profile Revision", 1.0, 0.0, 2.147483647E9, true, 1.0), () -> false
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btecroqfpdibirwmhan = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Breach", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzfmiqdxjzxshdnjfwe = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Breach Maximum Fall", 4.5, 0.0, 20.0, false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcfvclbwtvonfglivvz = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Wind Burst", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsjhphougjbroqpbiio = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Wind Burst Minimum Fall", 1.5, 1.5, 20.0, false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpocygzkfmjzqbprnwd = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Fallback", true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw[] bucnzxpbknaaluzjphn = new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw[4];
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bshsrkjsfrqbxbdayzy = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Stun Slam", false)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bjltddxbywyedvropnn = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Combo Activation", "Always", "Always", "Hold Key"),
      this.bshsrkjsfrqbxbdayzy::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpjonfbcawnebxkaadt = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Combo Range", 2.8, 1.0, 3.0, false), this.bshsrkjsfrqbxbdayzy::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnwsbuwzswvnhkqdfuq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Combo Timeout", 40.0, 5.0, 120.0, true), this.bshsrkjsfrqbxbdayzy::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bfbvujgalfppdhumbzc = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Stun Switch Delay", 1.0, 2.0, 1.0, 10.0, true),
      this.bshsrkjsfrqbxbdayzy::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsoldvzrzjtwlznwrue = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Spear D-tap", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw budguvamwoztbcnsjcm = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Automatic Spear Opener", false), this.bsoldvzrzjtwlznwrue::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwhufbccmjkouetbbmp = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Minimum Damage", 6.0, 0.0, 30.0, false), this.bsoldvzrzjtwlznwrue::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bfwjilprfvwmqbzhvzk = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("D-tap Damage Policy", "Minimum Damage", "Minimum Damage", "Minimum or Lethal"),
      this.bsoldvzrzjtwlznwrue::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvamomtenlsortsupiw = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Lethal Margin HP", 1.0, 0.5, 4.0, false, 0.25),
      () -> this.bsoldvzrzjtwlznwrue.bmwcsftxhkayxvxszyk() && this.bfwjilprfvwmqbzhvzk.bzasaihdbjxonxhsoky("Minimum or Lethal")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwqatbqzrfyzcpgqief = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("D-tap Full Charge", false), this.bsoldvzrzjtwlznwrue::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bodbxojuqlbnilwuniq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Sword Only", false), this.bkvyrypoinzvyjkxwyh::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcmypianpcuomlyokdu = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Damage Check", true), this.bkvyrypoinzvyjkxwyh::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bavldtkqnbvcndbpelq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Min Gain Percent", 0.0, 0.0, 100.0, false), this.bcmypianpcuomlyokdu::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqvclugkwgxbzddxhea = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Min Breach Level", 0.0, 0.0, 4.0, true), this.bkvyrypoinzvyjkxwyh::bmwcsftxhkayxvxszyk
   );

   public bsxubcxqdnuuobulofm() {
      this("Mace Swap", "MaceSwap", "Selects a hotbar mace; D-tap uses its own charge option and estimated damage gain", false);
   }

   protected bsxubcxqdnuuobulofm(String var1, String var2, String var3, boolean var4) {
      super(var1, var2, var3);
      if (!var4) {
         bhfzrxtnbitsdpsgcpl = this;
      }

      String[] var5 = new String[]{"Density", "Breach", "Wind Burst", "Fallback"};

      for (int var6 = 0; var6 < this.bucnzxpbknaaluzjphn.length; var6++) {
         this.bucnzxpbknaaluzjphn[var6] = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Priority " + (var6 + 1), var5[var6], var5));
      }

      if (var4) {
         this.bsoldvzrzjtwlznwrue.bdyoawrbljahdmcyqqi(true);
         this.budguvamwoztbcnsjcm.bdyoawrbljahdmcyqqi(true);
         this.bwhufbccmjkouetbbmp.bvgzgwrclrwtmyyzdmz(2.0);
         this.bfwjilprfvwmqbzhvzk.bxlrbwggitbjmynjyzm("Minimum or Lethal");
         com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw var10 = this.add(
            new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
         );
         this.bvjybfzisyrrqqwmxdp = var10;

         for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var8 : this.brunfjlqjtmxsooqzzx()) {
            String var9 = var8.bbmhjtpwzmcvrguvfwy();
            if (!var9.equals("Advanced") && !var9.equals("Only Players")) {
               if (!var9.equals("Spear D-tap")
                  && !var9.equals("Automatic Spear Opener")
                  && !var9.equals("Minimum Damage")
                  && !var9.equals("D-tap Damage Policy")
                  && !var9.equals("Lethal Margin HP")
                  && !var9.equals("Smash Hits")
                  && !var9.equals("Normal Hits")
                  && !var9.equals("Require Full Charge")
                  && !var9.equals("Stun Slam")) {
                  var8.bfxqezogxjgsojjjzvw(() -> true);
               } else {
                  var8.benumylyzzmtucdkghr((BooleanSupplier)(() -> false));
               }
            }
         }
      }
   }

   public static bsxubcxqdnuuobulofm bawxmgrqubsieqapiql() {
      return bhfzrxtnbitsdpsgcpl;
   }

   protected boolean bjmogugjfkzfyodhscr() {
      return true;
   }

   public boolean bnnqzoemtrankgstles() {
      return this.bhcaobiokrdslrujsif.bmwcsftxhkayxvxszyk();
   }

   public boolean bqbsjhynbzmaqvuhiwo() {
      return this.bkvyrypoinzvyjkxwyh.bmwcsftxhkayxvxszyk();
   }

   public double fallDistance() {
      return this.bgnydjvvleopxszrtjy.bhjfvyxsgudcgswdbor();
   }

   public boolean bpxpyaaxhsgcpnceswg() {
      return this.bjkhgyarujqgfwjjrhe.bmwcsftxhkayxvxszyk();
   }

   public boolean bfeuzemtatdwqquimch() {
      return this.byokfukfexwfytzvcaf.bmwcsftxhkayxvxszyk();
   }

   public boolean bmxytgchcxksfotxlzq() {
      return this.byjmfpnpnqbsdueqaqb.bmwcsftxhkayxvxszyk();
   }

   public boolean bgqtknigguqbujogbbt() {
      return this.bshsrkjsfrqbxbdayzy.bmwcsftxhkayxvxszyk();
   }

   public String brzjxuychbnpwrifnvi() {
      return this.bjltddxbywyedvropnn.bftnhtyrririhlmzfns();
   }

   public double beaceonhclwilzqadjh() {
      return this.bpjonfbcawnebxkaadt.bhjfvyxsgudcgswdbor();
   }

   public int bohrrxodadhqnyicseu() {
      return this.bnwsbuwzswvnhkqdfuq.bgchnprwtirmjdwzuhn();
   }

   public int bdeeowxfcuhbqhxkxul() {
      return ThreadLocalRandom.current().nextInt((int)this.bfbvujgalfppdhumbzc.bssqwvmfvyzmqkwuelc(), (int)this.bfbvujgalfppdhumbzc.bvxiifkhmtbttqinsio() + 1);
   }

   public boolean bxkezxdhmutukskxzjk() {
      return this.bsoldvzrzjtwlznwrue.bmwcsftxhkayxvxszyk();
   }

   public boolean bttkfmbprmehercogbq() {
      return this.bsoldvzrzjtwlznwrue.bmwcsftxhkayxvxszyk() && this.budguvamwoztbcnsjcm.bmwcsftxhkayxvxszyk();
   }

   public boolean bvcrrcdhiynpxihgloc() {
      return this.bwqatbqzrfyzcpgqief.bmwcsftxhkayxvxszyk();
   }

   public boolean bvmgoflntfwugggqdzq() {
      return this.bfwjilprfvwmqbzhvzk.bzasaihdbjxonxhsoky("Minimum or Lethal");
   }

   public double bwbidrmijrmenundzgy() {
      return this.bvamomtenlsortsupiw.bhjfvyxsgudcgswdbor();
   }

   public boolean bvnzeoacxveukyzsydh(int var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bogltrkimytylbnqqve(var1)) {
         class_1799 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1);
         return !var2.method_31574(class_1802.field_49814)
            ? false
            : borvalxlozrjhuuxjgq.bkctflqpmnptkckehdv(
               this.bpocygzkfmjzqbprnwd.bmwcsftxhkayxvxszyk(),
               this.bcsnmekbfgwatkeqiku.bmwcsftxhkayxvxszyk(),
               byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var2, class_1893.field_50157, this.bxlmatrogqhhngijwkl.field_1687),
               this.btecroqfpdibirwmhan.bmwcsftxhkayxvxszyk(),
               byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var2, class_1893.field_50158, this.bxlmatrogqhhngijwkl.field_1687),
               this.bcfvclbwtvonfglivvz.bmwcsftxhkayxvxszyk(),
               byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var2, class_1893.field_50159, this.bxlmatrogqhhngijwkl.field_1687)
            );
      } else {
         return false;
      }
   }

   private String[] bkyddxdkceiksutrvio() {
      return bhwsyceedqtibhozykq.bfxqezogxjgsojjjzvw(
         this.bucnzxpbknaaluzjphn[0].bftnhtyrririhlmzfns(),
         this.bucnzxpbknaaluzjphn[1].bftnhtyrririhlmzfns(),
         this.bucnzxpbknaaluzjphn[2].bftnhtyrririhlmzfns(),
         this.bucnzxpbknaaluzjphn[3].bftnhtyrririhlmzfns()
      );
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      String[] var1 = this.bkyddxdkceiksutrvio();

      for (int var2 = 0; var2 < this.bucnzxpbknaaluzjphn.length; var2++) {
         this.bucnzxpbknaaluzjphn[var2].bxlrbwggitbjmynjyzm(var1[var2]);
      }

      bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw(this);
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(this);
      super.bucesqkqtpivjgfahau();
   }

   public double bhejstdhmcqkaasdxrr() {
      return this.bwhufbccmjkouetbbmp.bhjfvyxsgudcgswdbor();
   }

   public boolean bwmsvfwryczaqksmlcv() {
      return this.bodbxojuqlbnilwuniq.bmwcsftxhkayxvxszyk();
   }

   public boolean bfhffzjvcsvzflnafqy() {
      return this.bcmypianpcuomlyokdu.bmwcsftxhkayxvxszyk();
   }

   public double bvakszlpnphvgrqhyel() {
      return this.bavldtkqnbvcndbpelq.bhjfvyxsgudcgswdbor();
   }

   public int baxdhoxeeulpdilmjtf() {
      return this.bqvclugkwgxbzddxhea.bgchnprwtirmjdwzuhn();
   }

   public int buuuwxrkhcvqfgqfdsm(int var1) {
      return this.benumylyzzmtucdkghr(
         var1,
         this.bxlmatrogqhhngijwkl.field_1724 == null
            ? Double.NaN
            : (this.bxlmatrogqhhngijwkl.field_1724.method_6128() ? 0.0 : this.bxlmatrogqhhngijwkl.field_1724.field_6017)
      );
   }

   public int benumylyzzmtucdkghr(int var1, double var2) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && Double.isFinite(var2)
         && !(var2 < 0.0)
         && this.bogltrkimytylbnqqve(var1)) {
         class_1799 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1);
         if (!var4.method_31574(class_1802.field_49814)) {
            return Integer.MAX_VALUE;
         } else {
            String[] var5 = this.bkyddxdkceiksutrvio();

            for (int var6 = 0; var6 < var5.length; var6++) {
               String var7 = var5[var6];

               boolean var8 = switch (var7) {
                  case "Density" -> this.bcsnmekbfgwatkeqiku.bmwcsftxhkayxvxszyk()
                     && var2 >= this.bsebkhmrkwyzbgqskji.bhjfvyxsgudcgswdbor()
                     && byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var4, class_1893.field_50157, this.bxlmatrogqhhngijwkl.field_1687) > 0;
                  case "Breach" -> this.btecroqfpdibirwmhan.bmwcsftxhkayxvxszyk()
                     && var2 < this.bzfmiqdxjzxshdnjfwe.bhjfvyxsgudcgswdbor()
                     && byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var4, class_1893.field_50158, this.bxlmatrogqhhngijwkl.field_1687) > 0;
                  case "Wind Burst" -> this.bcfvclbwtvonfglivvz.bmwcsftxhkayxvxszyk()
                     && var2 > this.bsjhphougjbroqpbiio.bhjfvyxsgudcgswdbor()
                     && byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var4, class_1893.field_50159, this.bxlmatrogqhhngijwkl.field_1687) > 0;
                  default -> this.bpocygzkfmjzqbprnwd.bmwcsftxhkayxvxszyk();
               };
               if (var8) {
                  return var6;
               }
            }

            return Integer.MAX_VALUE;
         }
      } else {
         return Integer.MAX_VALUE;
      }
   }
}
