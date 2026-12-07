package com.bulletclient.client.module.modules.player;

import com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan;
import com.bulletclient.client.util.bhzjqmuuyhkwsalolld;
import com.bulletclient.client.util.blujcramrsfcuobipfa;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.Random;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1716;
import net.minecraft.class_1722;
import net.minecraft.class_1733;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1890;
import net.minecraft.class_2960;
import net.minecraft.class_6880;
import net.minecraft.class_7923;

public class bsxubcxqdnuuobulofm extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan {
   private static volatile bsxubcxqdnuuobulofm bahjaaslsbuqevnjhsl;
   private final bhzjqmuuyhkwsalolld bppzkciyvdgcuqclzmz = new bhzjqmuuyhkwsalolld(this, this.bxlmatrogqhhngijwkl);
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bafqdhfxxtdiigjwlge;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bafgxuoigzmsccyhdab;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqthzgwrcuclhpcoock;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bforsbnvschqoqcklgo;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bksjdfaimpxilppdkdp;
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bovhuaddraizkycspox;
   private static final int bwghddgftcmrwnpwgny = 36;
   private static final int bfexymwvxzthxlsjzde = 8;
   private static final String[] biglriuxrfapqkfxhaw = new String[]{
      "cobblestone", "cobbled_deepslate", "dirt", "gravel", "sand", "flint", "rotten_flesh", "netherrack", "poisonous_potato", "string", "stick"
   };
   private static final String[] bftvoqibzkioxhsxspb = new String[]{"diamond", "netherite", "emerald", "shulker"};
   private static final String[] buujuewsibesfgwbxmb = new String[]{"ancient_debris", "totem_of_undying", "elytra", "enchanted_golden_apple", "nether_star"};
   private static final long bkbdhnmfjmvyjrodgaw = 55L;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bktdmijknlwuzetmerm;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnpidlzdsxzycywgepw;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brckyadsnnxnglxcpft;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxjmyapugwqqmbzracb;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqtfndcltrrhlenmrpk;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blgblpbtlbesmmelfrz;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmeitbuxeeerdjhiodz;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btaiekpxduhoajjmmvh;
   private final com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm bmxsltiykiyzuhoybqu;
   private final Random bpjnvfvffhjtreqqakh = new Random();
   private long bgssupbujkupdnrbtzv;
   private long benhnwauojmstvrjwsw;
   private int bpvjufnsqarzapvwwuy = -1;
   private int busaaraxcpjpckcvrrw;
   private int bdwohpozbvdzllvbroq;
   private int bswhhvuehmfmmshwhfa;
   private int bzmdhgeeneppeziuvjk;

   public bsxubcxqdnuuobulofm() {
      super(
         "ChestSteal",
         "Shift-clicks items out of an open container",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      this.bktdmijknlwuzetmerm = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Delay", 70.0, 50.0, 1000.0, true));
      this.bnpidlzdsxzycywgepw = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Items Per Cycle", 2.0, 1.0, 4.0, true));
      this.brckyadsnnxnglxcpft = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Consolidate", false));
      this.bxjmyapugwqqmbzracb = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Most Valuable First", false));
      this.bqtfndcltrrhlenmrpk = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Randomize", true));
      this.blgblpbtlbesmmelfrz = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Whitelist", false));
      this.bmeitbuxeeerdjhiodz = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Valuables", false));
      this.btaiekpxduhoajjmmvh = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ignore Junk", true));
      this.bmxsltiykiyzuhoybqu = this.add(new com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm("Item List"));
      this.bafqdhfxxtdiigjwlge = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("ChestAura", false));
      this.bforsbnvschqoqcklgo = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Aura Range", 4.0, 1.0, 4.5, false, 0.25),
         this.bafqdhfxxtdiigjwlge::bmwcsftxhkayxvxszyk
      );
      this.bafgxuoigzmsccyhdab = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Shulkers", true));
      this.bqthzgwrcuclhpcoock = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hoppers", false));
      this.bksjdfaimpxilppdkdp = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Timing", "Custom", "Custom", "Orchard Range"));
      this.bovhuaddraizkycspox = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Orchard Delay", 85.0, 165.0, 0.0, 1000.0, true),
         () -> this.bksjdfaimpxilppdkdp.bzasaihdbjxonxhsoky("Orchard Range")
      );
      bahjaaslsbuqevnjhsl = this;
      btaomodwytqnozbssan.bkctflqpmnptkckehdv(this);
      this.bzlzgnzrnsgcpilmoer();
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bzlzgnzrnsgcpilmoer();
      this.bppzkciyvdgcuqclzmz.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bwdovhqyqvjvvxupfls();
      this.bzlzgnzrnsgcpilmoer();
      this.bppzkciyvdgcuqclzmz.bobwzwehhhdsnmvhjhg();
   }

   private void bzlzgnzrnsgcpilmoer() {
      this.bgssupbujkupdnrbtzv = 0L;
      this.benhnwauojmstvrjwsw = 0L;
      this.bzmdhgeeneppeziuvjk = 0;
      this.bzdpfiarotdzonamccu();
   }

   private void bzdpfiarotdzonamccu() {
      this.bpvjufnsqarzapvwwuy = -1;
      this.busaaraxcpjpckcvrrw = 0;
      this.bdwohpozbvdzllvbroq = -1;
      this.bswhhvuehmfmmshwhfa = -1;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bppzkciyvdgcuqclzmz.tick();
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1761 != null) {
         class_1703 var1 = this.bxlmatrogqhhngijwkl.field_1724.field_7512;
         if (var1 != null && brtrqdjaojhkiehriqq(var1)) {
            if (this.bppzkciyvdgcuqclzmz.bbbodwupmbycuqanaig()
               && (!(var1 instanceof class_1733) || this.bafgxuoigzmsccyhdab.bmwcsftxhkayxvxszyk())
               && (!(var1 instanceof class_1722) || this.bqthzgwrcuclhpcoock.bmwcsftxhkayxvxszyk())) {
               if (!this.blgblpbtlbesmmelfrz.bmwcsftxhkayxvxszyk()
                  || this.bmeitbuxeeerdjhiodz.bmwcsftxhkayxvxszyk()
                  || !this.bmxsltiykiyzuhoybqu.bfiabldqeypceaupexb().isEmpty()) {
                  long var2 = System.currentTimeMillis();
                  if (var2 - this.bgssupbujkupdnrbtzv >= this.benhnwauojmstvrjwsw) {
                     int var4 = var1.field_7761.size() - 36;
                     if (var4 > 0) {
                        if (this.bpvjufnsqarzapvwwuy >= 0) {
                           this.bkctflqpmnptkckehdv(var1, var4, var2);
                        } else if (!this.bxjmyapugwqqmbzracb.bmwcsftxhkayxvxszyk() || var1.method_34255().method_7960()) {
                           int var5 = this.bxjmyapugwqqmbzracb.bmwcsftxhkayxvxszyk() ? this.benumylyzzmtucdkghr(var1, var4) : -1;
                           if (!this.bxjmyapugwqqmbzracb.bmwcsftxhkayxvxszyk() || var5 >= 0) {
                              if (this.brckyadsnnxnglxcpft.bmwcsftxhkayxvxszyk() && this.bkctflqpmnptkckehdv(var1, var4, var5)) {
                                 this.bgssupbujkupdnrbtzv = var2;
                                 this.benhnwauojmstvrjwsw = this.bqfxjnxulckaktygrny();
                              } else {
                                 for (int var6 = 0; var6 < var4; var6++) {
                                    if (var5 < 0 || var6 == var5) {
                                       class_1735 var7 = (class_1735)var1.field_7761.get(var6);
                                       if (var7.method_7681() && this.bxxahpbipmllcftmlok(var7.method_7677())) {
                                          this.bxlmatrogqhhngijwkl
                                             .field_1761
                                             .method_2906(var1.field_7763, var6, 0, class_1713.field_7794, this.bxlmatrogqhhngijwkl.field_1724);
                                          if (this.bzmdhgeeneppeziuvjk <= 0) {
                                             this.bzmdhgeeneppeziuvjk = Math.max(1, (int)this.bnpidlzdsxzycywgepw.bhjfvyxsgudcgswdbor());
                                          }

                                          this.bzmdhgeeneppeziuvjk--;
                                          this.bgssupbujkupdnrbtzv = var2;
                                          this.benhnwauojmstvrjwsw = this.bzmdhgeeneppeziuvjk > 0 ? this.bltpwtdgnkgmiymdscv() : this.bqfxjnxulckaktygrny();
                                          return;
                                       }
                                    }
                                 }

                                 this.bzmdhgeeneppeziuvjk = 0;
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

   private boolean bkctflqpmnptkckehdv(class_1703 var1, int var2, int var3) {
      if (!var1.method_34255().method_7960()) {
         return false;
      } else {
         for (int var4 = 0; var4 < var2; var4++) {
            if (var3 < 0 || var4 == var3) {
               class_1735 var5 = (class_1735)var1.field_7761.get(var4);
               if (var5.method_7681()) {
                  class_1799 var6 = var5.method_7677();
                  if (this.bxxahpbipmllcftmlok(var6)) {
                     int var7 = 0;
                     int var8 = 0;

                     for (int var9 = 0; var9 < var2; var9++) {
                        class_1735 var10 = (class_1735)var1.field_7761.get(var9);
                        if (var10.method_7681() && var10.method_7674(this.bxlmatrogqhhngijwkl.field_1724) && class_1799.method_31577(var10.method_7677(), var6)
                           )
                         {
                           var7++;
                           var8 += var10.method_7677().method_7947();
                        }
                     }

                     if (var7 >= 2 && var8 >= 8) {
                        int var11 = bkctflqpmnptkckehdv(var1, var2);
                        if (var11 < 0) {
                           return false;
                        }

                        this.bxlmatrogqhhngijwkl.field_1761.method_2906(var1.field_7763, var4, 0, class_1713.field_7790, this.bxlmatrogqhhngijwkl.field_1724);
                        this.bpvjufnsqarzapvwwuy = var1.field_7763;
                        this.bdwohpozbvdzllvbroq = var4;
                        this.bswhhvuehmfmmshwhfa = var11;
                        this.busaaraxcpjpckcvrrw = 2;
                        return true;
                     }
                  }
               }
            }
         }

         return false;
      }
   }

   private void bkctflqpmnptkckehdv(class_1703 var1, int var2, long var3) {
      if (var1.field_7763 != this.bpvjufnsqarzapvwwuy) {
         this.bzdpfiarotdzonamccu();
      } else if (this.busaaraxcpjpckcvrrw == 2) {
         this.bxlmatrogqhhngijwkl
            .field_1761
            .method_2906(this.bpvjufnsqarzapvwwuy, this.bdwohpozbvdzllvbroq, 0, class_1713.field_7793, this.bxlmatrogqhhngijwkl.field_1724);
         this.busaaraxcpjpckcvrrw = 1;
         this.bgssupbujkupdnrbtzv = var3;
         this.benhnwauojmstvrjwsw = this.bltpwtdgnkgmiymdscv();
      } else {
         int var5 = this.bswhhvuehmfmmshwhfa;
         if (var5 < 0 || var5 >= var1.field_7761.size() || ((class_1735)var1.field_7761.get(var5)).method_7681()) {
            var5 = bkctflqpmnptkckehdv(var1, var2);
         }

         this.bzdpfiarotdzonamccu();
         this.bgssupbujkupdnrbtzv = var3;
         this.benhnwauojmstvrjwsw = this.bqfxjnxulckaktygrny();
         if (var5 < 0) {
            this.bwdovhqyqvjvvxupfls();
         } else {
            this.bxlmatrogqhhngijwkl.field_1761.method_2906(var1.field_7763, var5, 0, class_1713.field_7790, this.bxlmatrogqhhngijwkl.field_1724);
         }
      }
   }

   private void bwdovhqyqvjvvxupfls() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1761 != null) {
         class_1703 var1 = this.bxlmatrogqhhngijwkl.field_1724.field_7512;
         if (var1 != null && !var1.method_34255().method_7960()) {
            int var2 = var1.field_7761.size() - 36;
            int var3 = var2 > 0 ? bkctflqpmnptkckehdv(var1, var2) : -1;
            if (var3 < 0) {
               for (int var4 = 0; var4 < var1.field_7761.size(); var4++) {
                  if (!((class_1735)var1.field_7761.get(var4)).method_7681()) {
                     var3 = var4;
                     break;
                  }
               }
            }

            if (var3 >= 0) {
               this.bxlmatrogqhhngijwkl.field_1761.method_2906(var1.field_7763, var3, 0, class_1713.field_7790, this.bxlmatrogqhhngijwkl.field_1724);
            }
         }
      }
   }

   private static int bkctflqpmnptkckehdv(class_1703 var0, int var1) {
      for (int var2 = var1; var2 < var0.field_7761.size(); var2++) {
         if (!((class_1735)var0.field_7761.get(var2)).method_7681()) {
            return var2;
         }
      }

      return -1;
   }

   private long bqfxjnxulckaktygrny() {
      return this.bduerghvnfxovuowvek(1.0);
   }

   private long bltpwtdgnkgmiymdscv() {
      return this.bduerghvnfxovuowvek(0.6);
   }

   private long bduerghvnfxovuowvek(double var1) {
      if (this.bksjdfaimpxilppdkdp.bzasaihdbjxonxhsoky("Orchard Range")) {
         double var9 = this.bovhuaddraizkycspox.bssqwvmfvyzmqkwuelc();
         double var10 = Math.max(var9, this.bovhuaddraizkycspox.bvxiifkhmtbttqinsio());
         return Math.max(55L, Math.round(var9 + this.bpjnvfvffhjtreqqakh.nextDouble() * (var10 - var9)));
      } else {
         double var3 = Math.max(55.0, this.bktdmijknlwuzetmerm.bhjfvyxsgudcgswdbor() * var1);
         if (!this.bqtfndcltrrhlenmrpk.bmwcsftxhkayxvxszyk()) {
            return Math.round(var3);
         } else {
            double var5 = 0.28;
            double var7 = Math.exp(this.bpjnvfvffhjtreqqakh.nextGaussian() * var5 - var5 * var5 * 0.5);
            return Math.max(55L, Math.round(Math.min(var3 * var7, var3 * 3.0)));
         }
      }
   }

   public static bsxubcxqdnuuobulofm babzxohpdrxekpgtdsx() {
      return bahjaaslsbuqevnjhsl;
   }

   public boolean bgjbkgohrenfmzsvhbv() {
      return this.bafqdhfxxtdiigjwlge.bmwcsftxhkayxvxszyk();
   }

   public double buznzgsmgwgvvrocdfj() {
      return this.bforsbnvschqoqcklgo.bhjfvyxsgudcgswdbor();
   }

   public boolean bdvxforsesnduyokfjz() {
      return this.bafgxuoigzmsccyhdab.bmwcsftxhkayxvxszyk();
   }

   public boolean bhziikmzebyzkfnwehg() {
      return this.bqthzgwrcuclhpcoock.bmwcsftxhkayxvxszyk();
   }

   public long bvddehsunpkfmcwchlq() {
      return this.bppzkciyvdgcuqclzmz.bayljxleibyexqfnpaq();
   }

   public void bpsbszsfilaibrjmqxe(int var1) {
      this.bppzkciyvdgcuqclzmz.brldcjxawxwtrmxcasb(var1);
   }

   public static void bozuhtoaawhbjzpuyax() {
      if (bahjaaslsbuqevnjhsl != null) {
         bahjaaslsbuqevnjhsl.bppzkciyvdgcuqclzmz.bobwzwehhhdsnmvhjhg();
      }
   }

   public static void brjxdrjsopstoohpybn() {
      if (bahjaaslsbuqevnjhsl != null) {
         bahjaaslsbuqevnjhsl.bppzkciyvdgcuqclzmz.bvdcctpxqlpotymoziv();
      }
   }

   public static void bsxubcxqdnuuobulofm(Object var0, int var1) {
      if (bahjaaslsbuqevnjhsl != null) {
         bahjaaslsbuqevnjhsl.bppzkciyvdgcuqclzmz.bssjifcbliuubueddkh(var0, var1);
      }
   }

   public static void benumylyzzmtucdkghr(Object var0, Object var1, Object var2, long var3, long var5, long var7, long var9, Object var11) {
      bsxubcxqdnuuobulofm var12 = bahjaaslsbuqevnjhsl;
      if (var12 != null) {
         var12.bppzkciyvdgcuqclzmz.bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var5, var7, var9, var11);
      }
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.bppzkciyvdgcuqclzmz.bgopgvxulrseefmxbgz();
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bppzkciyvdgcuqclzmz.yaw();
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.bppzkciyvdgcuqclzmz.pitch();
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 25;
   }

   private static boolean brtrqdjaojhkiehriqq(class_1703 var0) {
      return var0 instanceof class_1707 || var0 instanceof class_1733 || var0 instanceof class_1722 || var0 instanceof class_1716;
   }

   private int benumylyzzmtucdkghr(class_1703 var1, int var2) {
      return blujcramrsfcuobipfa.bkctflqpmnptkckehdv(var2, var3 -> {
         class_1735 var4 = (class_1735)var1.field_7761.get(var3);
         if (var4.method_7681() && var4.method_7674(this.bxlmatrogqhhngijwkl.field_1724)) {
            class_1799 var5 = var4.method_7677();
            return this.bxxahpbipmllcftmlok(var5) && bkctflqpmnptkckehdv(var1, var2, var5);
         } else {
            return false;
         }
      }, var1x -> bpywisneejwqpwojmfi(((class_1735)var1.field_7761.get(var1x)).method_7677()));
   }

   private static boolean bkctflqpmnptkckehdv(class_1703 var0, int var1, class_1799 var2) {
      for (int var3 = var1; var3 < var0.field_7761.size(); var3++) {
         class_1735 var4 = (class_1735)var0.field_7761.get(var3);
         if (var4.method_7680(var2)) {
            class_1799 var5 = var4.method_7677();
            int var6 = Math.min(var2.method_7914(), var4.method_7676(var2));
            if (blujcramrsfcuobipfa.benumylyzzmtucdkghr(var5.method_7947(), var6, var5.method_7960(), class_1799.method_31577(var5, var2))) {
               return true;
            }
         }
      }

      return false;
   }

   private static blujcramrsfcuobipfa.bkctflqpmnptkckehdv bpywisneejwqpwojmfi(class_1799 var0) {
      String var1 = class_7923.field_41178.method_10221(var0.method_7909()).method_12832();
      int var2 = 0;

      for (Entry var4 : class_1890.method_57532(var0).method_57539()) {
         var2 += blujcramrsfcuobipfa.bvvjsfohvxmiundfxqx(var1, ((class_6880)var4.getKey()).method_55840(), var4.getIntValue());
      }

      int var5 = var0.method_7936() > 0 ? (int)(1000L * Math.max(0, var0.method_7936() - var0.method_7919()) / var0.method_7936()) : 1000;
      return blujcramrsfcuobipfa.bfxqezogxjgsojjjzvw(var1, var2, var5, var0.method_7947());
   }

   private boolean bxxahpbipmllcftmlok(class_1799 var1) {
      class_2960 var2 = class_7923.field_41178.method_10221(var1.method_7909());
      if (var2 == null) {
         return false;
      } else {
         String var3 = var2.method_12832();
         if (this.btaiekpxduhoajjmmvh.bmwcsftxhkayxvxszyk() && bjqlglmjxmipccyptea(var3)) {
            return false;
         } else {
            boolean var4 = this.bmxsltiykiyzuhoybqu.bxchgglfuquhpchhwhf(var3);
            if (this.blgblpbtlbesmmelfrz.bmwcsftxhkayxvxszyk()) {
               return var4 || this.bmeitbuxeeerdjhiodz.bmwcsftxhkayxvxszyk() && bxrkehpoffnnhtwvapd(var3);
            } else {
               return var4 ? false : !this.bmeitbuxeeerdjhiodz.bmwcsftxhkayxvxszyk() || bxrkehpoffnnhtwvapd(var3);
            }
         }
      }
   }

   private static boolean bjqlglmjxmipccyptea(String var0) {
      if (!var0.endsWith("_seeds") && !var0.equals("seeds")) {
         for (String var4 : biglriuxrfapqkfxhaw) {
            if (var0.equals(var4)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private static boolean bxrkehpoffnnhtwvapd(String var0) {
      if (blujcramrsfcuobipfa.bxrkehpoffnnhtwvapd(var0)) {
         return true;
      } else {
         for (String var4 : bftvoqibzkioxhsxspb) {
            if (var0.startsWith(var4)) {
               return true;
            }
         }

         for (String var8 : buujuewsibesfgwbxmb) {
            if (var0.equals(var8)) {
               return true;
            }
         }

         return false;
      }
   }
}
