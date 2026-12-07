package com.bulletclient.client.module.modules.combat;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1684;
import net.minecraft.class_243;
import net.minecraft.class_634;
import net.minecraft.class_638;

public final class bprnrggxkjavxdbroxw extends com.bulletclient.client.util.cart.bvgzgwrclrwtmyyzdmz {
   private static bprnrggxkjavxdbroxw brkfyiwttwzmbldzkqm;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bjpwqccizzbjvugrljp = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Ignition Tool", "Crossbow", "Crossbow", "Flame Bow")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq buvqsrqvjrmjdcwnnxl = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Cart Offset", 2.0, 1.0, 3.0, false, 0.1)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxhbjrmfndswbmaadmq = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Place Cover", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwbnaslleukhfdjuiun = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Skip Friends", true)
   );
   private final Map<Integer, Integer> bgkkoujnzonbdqegmov = new HashMap();
   private class_638 bjytilkqjagbbvvfnlt;
   private class_1684 bnwovjmmxxavpslffpt;
   private class_1297 bcrlepqvcpachrrnstx;
   private class_243 botzsqcbiqkzwqevdtb;

   public bprnrggxkjavxdbroxw() {
      super("Pearl Cart", "Prepare a cart beside an opponent's predicted pearl landing");
      brkfyiwttwzmbldzkqm = this;
      this.bjtllsdzzkunwudexjh.bwbfwjpdzjbljkjxmxl();
   }

   public static bprnrggxkjavxdbroxw bcrmkabexnjqeqqbhsd() {
      return brkfyiwttwzmbldzkqm;
   }

   @Override
   protected void bwozmanekcobhsxrjcd() {
      this.bhwsyceedqtibhozykq("Waiting for an opponent's pearl");
   }

   public static void bkctflqpmnptkckehdv(class_634 var0, class_1297 var1, boolean var2) {
   }

   private boolean bghnyqmsipbfbcztnyh(class_1297 var1) {
      return var1 instanceof class_1657 var2
         && var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(
            this.bxlmatrogqhhngijwkl.field_1724,
            var2,
            var1x -> !bgwhwihbukxgcmfkmlw.bgqurtxjxahwllrsdlj(var1x)
               && (
                  !this.bwbnaslleukhfdjuiun.bmwcsftxhkayxvxszyk()
                     || !com.bulletclient.client.module.modules.misc.bgwhwihbukxgcmfkmlw.bguzchkgaerlcaaekld(var1x)
               )
         );
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      super.btxykcrfqkgyotvisbe();
      if (this.bjytilkqjagbbvvfnlt != this.bxlmatrogqhhngijwkl.field_1687) {
         this.bgkkoujnzonbdqegmov.clear();
         this.bjytilkqjagbbvvfnlt = this.bxlmatrogqhhngijwkl.field_1687;
         this.bnwovjmmxxavpslffpt = null;
         this.bcrlepqvcpachrrnstx = null;
         this.botzsqcbiqkzwqevdtb = null;
      }

      if (this.bkcfwufbsqqnrzzxtod() && !this.bpezdujbwnhatchftmy() && this.bxlmatrogqhhngijwkl.field_1755 == null && this.blhvcizlcbaeseyhyoa()) {
         this.bnwovjmmxxavpslffpt = null;
         this.bcrlepqvcpachrrnstx = null;
         this.botzsqcbiqkzwqevdtb = null;
         HashSet var1 = new HashSet();

         for (class_1297 var3 : this.bxlmatrogqhhngijwkl.field_1687.method_18112()) {
            if (var3 instanceof class_1684 var4 && !var4.method_31481()) {
               var1.add(var4.method_5628());
               int var5 = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
               if ((Integer)this.bgkkoujnzonbdqegmov.getOrDefault(var4.method_5628(), 0) <= var5) {
                  class_1297 var6 = var4.method_24921();
                  if (this.bghnyqmsipbfbcztnyh(var6)) {
                     this.bgkkoujnzonbdqegmov.put(var4.method_5628(), var5 + 3);
                     com.bulletclient.client.util.cart.bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr var7 = com.bulletclient.client.util.cart.bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(
                        this.bxlmatrogqhhngijwkl.field_1687, var4, var6
                     );
                     if (var7.hit()) {
                        com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var8 = com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(
                           this.bxlmatrogqhhngijwkl.field_1687,
                           this.bxlmatrogqhhngijwkl.field_1724,
                           var7.landing(),
                           this.buvqsrqvjrmjdcwnnxl.bhjfvyxsgudcgswdbor(),
                           this.bjpwqccizzbjvugrljp.bzasaihdbjxonxhsoky("Crossbow")
                              ? com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.CROSSBOW
                              : com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.FLAME_BOW,
                           null,
                           this.bdalvgitgwzfoxvpswj()
                        );
                        if (var8 != null) {
                           this.bnwovjmmxxavpslffpt = var4;
                           this.bcrlepqvcpachrrnstx = var6;
                           this.botzsqcbiqkzwqevdtb = var7.landing();
                           if (this.bkctflqpmnptkckehdv(
                              var8,
                              1,
                              new com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(
                                 true, true, this.bxhbjrmfndswbmaadmq.bmwcsftxhkayxvxszyk()
                              ),
                              var7.sequenceTicks()
                           )) {
                              this.bgkkoujnzonbdqegmov.put(var4.method_5628(), Integer.MAX_VALUE);
                              break;
                           }

                           this.bnwovjmmxxavpslffpt = null;
                           this.bcrlepqvcpachrrnstx = null;
                           this.botzsqcbiqkzwqevdtb = null;
                        }
                     }
                  }
               }
            }
         }

         if (!this.bkwjkhuwruzwnrmsynf()) {
            this.bgkkoujnzonbdqegmov.keySet().retainAll(var1);
         }
      }
   }

   @Override
   protected boolean bhiyxfgxnkwleupdrcl() {
      return this.bnwovjmmxxavpslffpt != null
         && this.bnwovjmmxxavpslffpt.method_31481()
         && this.bcrlepqvcpachrrnstx != null
         && this.botzsqcbiqkzwqevdtb != null
         && this.bcrlepqvcpachrrnstx.method_73189().method_1025(this.botzsqcbiqkzwqevdtb) <= 9.0;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      super.bucesqkqtpivjgfahau();
      this.bgkkoujnzonbdqegmov.clear();
      this.bjytilkqjagbbvvfnlt = null;
      this.bnwovjmmxxavpslffpt = null;
      this.bcrlepqvcpachrrnstx = null;
      this.botzsqcbiqkzwqevdtb = null;
   }

   @Override
   protected void bzrotczpxiflmprrrph() {
      this.bgkkoujnzonbdqegmov.clear();
      this.bjytilkqjagbbvvfnlt = null;
      this.bnwovjmmxxavpslffpt = null;
      this.bcrlepqvcpachrrnstx = null;
      this.botzsqcbiqkzwqevdtb = null;
   }
}
