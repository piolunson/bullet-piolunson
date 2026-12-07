package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import java.awt.Color;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_3966;
import net.minecraft.class_638;

public final class bjbuqboszjjecjhwvtr extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final int bttynmbablvzxwhspft = 256;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bmkdohmbkmaallcpsui = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Style", "Glow", "Glow", "Outline", "Solid")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bbjtryvzckcawjkdtyu = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Targets", "All", "All", "Crosshair")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bwexszujidbqpxfzkhm = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Color Mode", "Custom", "Custom", "Health", "Rainbow")
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bqgyilnwbueovcknzti = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Color", 0.45F, 0.68F, 1.0F), () -> this.bwexszujidbqpxfzkhm.bzasaihdbjxonxhsoky("Custom")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brszszxhmfkzyxcrorq = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Intensity", 0.8, 0.1, 1.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byrrbxdboadcxbkfflj = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Width", 1.0, 0.5, 2.0, false, 0.1),
      () -> !this.bmkdohmbkmaallcpsui.bzasaihdbjxonxhsoky("Solid")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbboqleiabtnpmercxm = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Distance", 96.0, 8.0, 256.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcsgbvtmaomzorlvxnt = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbwqjolskviioarehbl = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Behind Walls", 0.25, 0.05, 0.75, false, 0.05),
      this.bcsgbvtmaomzorlvxnt::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bonwvozdqzjjlggtrob = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Pulse", false)
   );
   private final Map<class_1297, bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv> bmcllwlydfsvwfqwflb = new IdentityHashMap();
   private class_638 biigifvlxajxvggqkaw;
   private class_1657 brdydiidcybihbgppve;
   private int bjulpkxtszghkhzjjuw;

   private bjbuqboszjjecjhwvtr() {
      super(
         "Glow",
         "Smooth model bloom, a clear outline and a subdued silhouette behind walls",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.ESP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      throw new UnsupportedOperationException("Retired module");
   }

   public static bjbuqboszjjecjhwvtr bcxenhiyqgffwafgfqy() {
      return null;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bobwzwehhhdsnmvhjhg();
      this.btxykcrfqkgyotvisbe();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobwzwehhhdsnmvhjhg();
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.bmcllwlydfsvwfqwflb.clear();
      this.biigifvlxajxvggqkaw = null;
      this.brdydiidcybihbgppve = null;
      this.bjulpkxtszghkhzjjuw = 0;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         if (this.biigifvlxajxvggqkaw != this.bxlmatrogqhhngijwkl.field_1687) {
            this.bobwzwehhhdsnmvhjhg();
            this.biigifvlxajxvggqkaw = this.bxlmatrogqhhngijwkl.field_1687;
         }

         class_1657 var1 = this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var3
               && var3.method_17782() instanceof class_1657 var2
               && this.bxlrbwggitbjmynjyzm(var2)
            ? var2
            : null;
         if (var1 != null) {
            this.brdydiidcybihbgppve = var1;
            this.bjulpkxtszghkhzjjuw = 6;
         } else if (--this.bjulpkxtszghkhzjjuw <= 0 || !this.bxlrbwggitbjmynjyzm(this.brdydiidcybihbgppve)) {
            this.brdydiidcybihbgppve = null;
         }

         long var9 = System.nanoTime();
         Iterator var11 = this.bmcllwlydfsvwfqwflb.entrySet().iterator();

         while (var11.hasNext()) {
            Entry var5 = (Entry)var11.next();
            class_1297 var6 = (class_1297)var5.getKey();
            if (var6.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
               && !var6.method_31481()
               && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var6.method_5628()) == var6
               && var6.method_5805()) {
               boolean var7 = this.bxlrbwggitbjmynjyzm(var6) && (this.bbjtryvzckcawjkdtyu.bzasaihdbjxonxhsoky("All") || var6 == this.brdydiidcybihbgppve);
               bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv var8 = (bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv)var5.getValue();
               var8.bkctflqpmnptkckehdv(var7, var9);
               if (!var7 && var8.alpha == 0.0F) {
                  var11.remove();
               }
            } else {
               var11.remove();
            }
         }

         for (class_1657 var13 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
            if (this.bmcllwlydfsvwfqwflb.size() >= 256) {
               break;
            }

            if (this.bxlrbwggitbjmynjyzm(var13) && (this.bbjtryvzckcawjkdtyu.bzasaihdbjxonxhsoky("All") || var13 == this.brdydiidcybihbgppve)) {
               this.bmcllwlydfsvwfqwflb.putIfAbsent(var13, new bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var9));
            }
         }
      } else {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   private boolean bxlrbwggitbjmynjyzm(class_1297 var1) {
      return var1 instanceof class_1657
         && var1 != this.bxlmatrogqhhngijwkl.field_1724
         && var1 != this.bxlmatrogqhhngijwkl.method_1560()
         && var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && var1.method_5805()
         && !var1.method_31481()
         && !var1.method_7325()
         && !var1.method_5767()
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1)
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5722(var1)
         && this.bxlmatrogqhhngijwkl.field_1724.method_5858(var1)
            <= this.bbboqleiabtnpmercxm.bhjfvyxsgudcgswdbor() * this.bbboqleiabtnpmercxm.bhjfvyxsgudcgswdbor();
   }

   public boolean bnpljpcmjbfqvzuxwpm(class_1297 var1) {
      return this.blnkycjhotsdbmeggss()
         && var1 != null
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 == this.biigifvlxajxvggqkaw
         && var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && !var1.method_31481()
         && var1.method_5805()
         && this.bmcllwlydfsvwfqwflb.containsKey(var1)
         && ((bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv)this.bmcllwlydfsvwfqwflb.get(var1)).bvkwmhzeisgjkjysjrl(System.nanoTime()) > 0.005F;
   }

   public float bcyeaqzclempixplgps(class_1297 var1) {
      return this.bnpljpcmjbfqvzuxwpm(var1)
         ? ((bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv)this.bmcllwlydfsvwfqwflb.get(var1)).bvkwmhzeisgjkjysjrl(System.nanoTime())
         : 0.0F;
   }

   public double bjylzbqsruucfhaacxb() {
      return this.bbboqleiabtnpmercxm.bhjfvyxsgudcgswdbor();
   }

   public int bkbpqntxdpwqeeamyio(class_1297 var1) {
      if (this.bwexszujidbqpxfzkhm.bzasaihdbjxonxhsoky("Rainbow")) {
         return bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(0.6, var1.method_5628() * 0.07, 1.0F) & 16777215;
      } else if (this.bwexszujidbqpxfzkhm.bzasaihdbjxonxhsoky("Health") && var1 instanceof class_1309 var2) {
         float var3 = Math.max(0.0F, Math.min(1.0F, var2.method_6032() / Math.max(1.0F, var2.method_6063())));
         return Color.HSBtoRGB(var3 / 3.0F, 0.78F, 1.0F) & 16777215;
      } else {
         return bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
               this.bqgyilnwbueovcknzti.bpvqghyyqcbnbqxnzhb(),
               this.bqgyilnwbueovcknzti.bdbvqfgrrnlykvtdejv(),
               this.bqgyilnwbueovcknzti.bceshbgawqaxmizvrdy(),
               1.0F
            )
            & 16777215;
      }
   }

   private float bnfiksxhvqhbkefhdec(class_1297 var1) {
      float var2 = this.bonwvozdqzjjlggtrob.bmwcsftxhkayxvxszyk() ? (float)(0.84 + 0.16 * Math.sin(System.nanoTime() / 1.0E9 * 2.6)) : 1.0F;
      return (float)this.brszszxhmfkzyxcrorq.bhjfvyxsgudcgswdbor() * this.bcyeaqzclempixplgps(var1) * var2;
   }

   public int bjfehufeduurmcsjjrz(class_1297 var1) {
      float var2 = this.bnfiksxhvqhbkefhdec(var1);
      return var2 <= 0.005F
         ? 0
         : bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
            this.bkbpqntxdpwqeeamyio(var1),
            var2 * (this.bmkdohmbkmaallcpsui.bzasaihdbjxonxhsoky("Solid") ? 0.68F : (this.bmkdohmbkmaallcpsui.bzasaihdbjxonxhsoky("Outline") ? 0.08F : 0.18F))
         );
   }

   public int btaeezyvjthnyopwyhc(class_1297 var1) {
      float var2 = this.bnfiksxhvqhbkefhdec(var1);
      return !this.bmkdohmbkmaallcpsui.bzasaihdbjxonxhsoky("Solid") && !(var2 <= 0.005F)
         ? bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(this.bkbpqntxdpwqeeamyio(var1), 0.35F), var2)
         : 0;
   }

   public int blzwjbidsahzvdrmsfc(class_1297 var1) {
      float var2 = this.bnfiksxhvqhbkefhdec(var1);
      return this.bmkdohmbkmaallcpsui.bzasaihdbjxonxhsoky("Glow") && !(var2 <= 0.005F)
         ? bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(this.bkbpqntxdpwqeeamyio(var1), var2 * 0.32F)
         : 0;
   }

   public boolean throughWalls() {
      return this.bcsgbvtmaomzorlvxnt.bmwcsftxhkayxvxszyk();
   }

   public boolean bcqwvfntvcpxignxcct() {
      return true;
   }

   public float bemjtldmpvkpmeawvjf() {
      return (float)this.bbwqjolskviioarehbl.bhjfvyxsgudcgswdbor();
   }

   public int bqsixqripmlqbceyped() {
      return 3;
   }

   public float brdbbedebbljxrrvazc() {
      return 1.0F + (float)this.byrrbxdboadcxbkfflj.bhjfvyxsgudcgswdbor() * 0.1F;
   }

   public boolean boimabnjxbebikzdgsc() {
      return true;
   }

   public float behqpwehkmydkxnrppf() {
      return 1.0F + (float)this.byrrbxdboadcxbkfflj.bhjfvyxsgudcgswdbor() * 0.035F;
   }

   private static final class bkctflqpmnptkckehdv {
      float alpha;
      boolean badkmbkxkkhcallexgu = true;
      long bpvwvzatvtiviamcpkr;

      bkctflqpmnptkckehdv(long var1) {
         this.bpvwvzatvtiviamcpkr = var1;
      }

      float bvkwmhzeisgjkjysjrl(long var1) {
         float var3 = Math.max(0.0F, (float)(var1 - this.bpvwvzatvtiviamcpkr) / 1.8E8F);
         return this.badkmbkxkkhcallexgu ? Math.min(1.0F, this.alpha + var3) : Math.max(0.0F, this.alpha - var3);
      }

      void bkctflqpmnptkckehdv(boolean var1, long var2) {
         this.alpha = this.bvkwmhzeisgjkjysjrl(var2);
         this.badkmbkxkkhcallexgu = var1;
         this.bpvwvzatvtiviamcpkr = var2;
      }
   }
}
