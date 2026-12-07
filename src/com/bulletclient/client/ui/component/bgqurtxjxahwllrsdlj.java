package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bgqurtxjxahwllrsdlj extends bvgzgwrclrwtmyyzdmz {
   private static final int bwlhsxstcijbioanoqa = 30;
   private static final int bvqzcuvuzzuglkiokhj = 7;
   private static final int bsdclercvcqhjnkcqom = 24;
   private static final int byouiiqyebfcbjwryhr = 6;
   private final com.bulletclient.client.module.bvvjsfohvxmiundfxqx bteqomjuzbzlvfdslrx;
   private final Runnable bvdysyuvvwpdrrykehk;
   private final List<com.bulletclient.client.module.bvvjsfohvxmiundfxqx> baibokqmpsjuqnutxhu;
   private final List<bgqurtxjxahwllrsdlj.bkctflqpmnptkckehdv> btrkpcakfubkesncyql = new ArrayList();
   private String bvndcteukjafoabmecx = "";
   private String bxggqumratdishnozmt;
   private List<com.bulletclient.client.module.bvvjsfohvxmiundfxqx> baishwsoybqvuvruhzj = List.of();
   private int first;

   public bgqurtxjxahwllrsdlj(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1, Runnable var2) {
      this.bteqomjuzbzlvfdslrx = var1;
      this.bvdysyuvvwpdrrykehk = var2;
      this.baibokqmpsjuqnutxhu = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bzcgqmklwfcuxwwhrfq()
         .stream()
         .filter(var1x -> var1x != var1 && !var1x.bvdixwcecgjwapagaoh())
         .sorted(
            Comparator.comparing(
               var0 -> com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(var0.bbmhjtpwzmcvrguvfwy()), String.CASE_INSENSITIVE_ORDER
            )
         )
         .toList();
   }

   private List<com.bulletclient.client.module.bvvjsfohvxmiundfxqx> bmpongnkrvdlqtbvfpq() {
      if (this.bvndcteukjafoabmecx.equals(this.bxggqumratdishnozmt)) {
         return this.baishwsoybqvuvruhzj;
      } else {
         String var1 = this.bvndcteukjafoabmecx.toLowerCase(Locale.ROOT);
         this.baishwsoybqvuvruhzj = this.baibokqmpsjuqnutxhu
            .stream()
            .filter(
               var1x -> com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(var1x.bbmhjtpwzmcvrguvfwy())
                     .toLowerCase(Locale.ROOT)
                     .contains(var1)
                  || var1x.bdfnjbzvbabjyfsolbg().toLowerCase(Locale.ROOT).contains(var1)
            )
            .toList();
         this.bxggqumratdishnozmt = this.bvndcteukjafoabmecx;
         return this.baishwsoybqvuvruhzj;
      }
   }

   private int blrkswapknjelhulekg() {
      return this.y + 24 + 8;
   }

   private int bdwqauklmlvicuxhpqz() {
      return this.blrkswapknjelhulekg() + 40;
   }

   private int blaacmlzxenxlblkqdo() {
      return (this.bwubobsbbfussgcskut - 6) / 2;
   }

   private int bzgkbxayziozbcztpko() {
      return this.x + this.blaacmlzxenxlblkqdo() + 6;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return this.bdwqauklmlvicuxhpqz() - this.y + Math.max(1, Math.min(7, this.bmpongnkrvdlqtbvfpq().size())) * 30 + 4;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      this.btrkpcakfubkesncyql.clear();
      this.brtrqdjaojhkiehriqq(var1, var2, "Hide All Visuals", this.x, this.blaacmlzxenxlblkqdo(), var3, var4);
      this.brtrqdjaojhkiehriqq(
         var1, var2, "Hide All Combat", this.bzgkbxayziozbcztpko(), this.x + this.bwubobsbbfussgcskut - this.bzgkbxayziozbcztpko(), var3, var4
      );
      int var5 = this.blrkswapknjelhulekg();
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var1,
         this.x,
         var5,
         this.bwubobsbbfussgcskut,
         30,
         this.byyxuzphsgvbsexojtu(),
         bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x, var5, this.bwubobsbbfussgcskut, 30)
      );
      bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, this.x + 10, var5, this.bwubobsbbfussgcskut - 20, 30);

      try {
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1,
            var2,
            this.bvndcteukjafoabmecx.isEmpty() ? "Find a module..." : this.bvndcteukjafoabmecx,
            this.x + 10,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var5, 30),
            this.bvndcteukjafoabmecx.isEmpty() ? bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo() : bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
         );
      } finally {
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      }

      List var6 = this.bmpongnkrvdlqtbvfpq();
      this.first = Math.max(0, Math.min(this.first, Math.max(0, var6.size() - 7)));
      if (var6.isEmpty()) {
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1,
            var2,
            "No matching modules",
            this.x + 8,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.bdwqauklmlvicuxhpqz(), 30),
            bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
      }

      for (int var7 = this.first; var7 < Math.min(var6.size(), this.first + 7); var7++) {
         com.bulletclient.client.module.bvvjsfohvxmiundfxqx var8 = (com.bulletclient.client.module.bvvjsfohvxmiundfxqx)var6.get(var7);
         int var9 = this.bdwqauklmlvicuxhpqz() + (var7 - this.first) * 30;
         boolean var10 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x, var9, this.bwubobsbbfussgcskut, 28);
         boolean var11 = !var8.bbwluwvbnlkfmhisxfy();
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.x, var9, this.bwubobsbbfussgcskut, 28, var11, var10);
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, this.x + 8, var9, Math.max(1, this.bwubobsbbfussgcskut - 52), 28);

         try {
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
               var1,
               var2,
               com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(var8.bbmhjtpwzmcvrguvfwy()),
               this.x + 8,
               bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var9, 28),
               bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
            );
         } finally {
            bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
         }

         bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(var1, this.x + this.bwubobsbbfussgcskut - 34, var9 + 5, var11, var10);
         this.btrkpcakfubkesncyql.add(new bgqurtxjxahwllrsdlj.bkctflqpmnptkckehdv(var8, var9));
      }
   }

   private void brtrqdjaojhkiehriqq(class_332 var1, class_327 var2, String var3, int var4, int var5, int var6, int var7) {
      boolean var8 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var6, var7, var4, this.y, var5, 24) && bdluwaykotlusfilabl.bcifyccxyqvmcodcekh(var6, var7);
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var4, this.y, var5, 24, false, var8);
      bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(
         var1,
         var2,
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var2, var3, var5 - 8),
         var4,
         var5,
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.y, 24),
         bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
      );
   }

   private void bsxubcxqdnuuobulofm(com.bulletclient.client.module.bkctflqpmnptkckehdv var1) {
      bzsivlwhapknimpxakl();
      boolean var2 = false;

      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var4 : this.baibokqmpsjuqnutxhu) {
         if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var4, var1) && var4.bbwluwvbnlkfmhisxfy()) {
            var4.bxdqzobyltkxlokvcvp(false);
            var2 = true;
         }
      }

      if (var2) {
         this.bvdysyuvvwpdrrykehk.run();
      }
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 != 0) {
         return false;
      } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, this.y, this.blaacmlzxenxlblkqdo(), 24)) {
         this.bsxubcxqdnuuobulofm(com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS);
         return true;
      } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var1, var2, this.bzgkbxayziozbcztpko(), this.y, this.x + this.bwubobsbbfussgcskut - this.bzgkbxayziozbcztpko(), 24
      )) {
         this.bsxubcxqdnuuobulofm(com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT);
         return true;
      } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, this.blrkswapknjelhulekg(), this.bwubobsbbfussgcskut, 30)) {
         bkctflqpmnptkckehdv(this);
         return true;
      } else {
         for (bgqurtxjxahwllrsdlj.bkctflqpmnptkckehdv var5 : this.btrkpcakfubkesncyql) {
            if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, var5.y, this.bwubobsbbfussgcskut, 28)) {
               bzsivlwhapknimpxakl();
               var5.module.bxdqzobyltkxlokvcvp(!var5.module.bbwluwvbnlkfmhisxfy());
               this.bvdysyuvvwpdrrykehk.run();
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean bkctflqpmnptkckehdv(int var1, int var2, double var3) {
      if (!bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var1, var2, this.x, this.bdwqauklmlvicuxhpqz(), this.bwubobsbbfussgcskut, this.bjwiiolnicrdwwyuetv() - (this.bdwqauklmlvicuxhpqz() - this.y)
      )) {
         return false;
      } else {
         int var5 = Math.max(0, Math.min(this.first - (int)Math.signum(var3) * 3, Math.max(0, this.bmpongnkrvdlqtbvfpq().size() - 7)));
         if (var5 == this.first) {
            return false;
         } else {
            this.first = var5;
            this.btrkpcakfubkesncyql.clear();
            return true;
         }
      }
   }

   @Override
   public boolean bcyeaqzclempixplgps(int var1) {
      if (!this.byyxuzphsgvbsexojtu()) {
         return false;
      } else if (var1 == 256 || var1 == 257) {
         bzsivlwhapknimpxakl();
         return true;
      } else if (var1 == 259) {
         if (!this.bvndcteukjafoabmecx.isEmpty()) {
            this.bvndcteukjafoabmecx = this.bvndcteukjafoabmecx
               .substring(0, this.bvndcteukjafoabmecx.offsetByCodePoints(this.bvndcteukjafoabmecx.length(), -1));
         }

         this.first = 0;
         this.btrkpcakfubkesncyql.clear();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean bemadpbezbjpanvlflj(String var1) {
      if (this.byyxuzphsgvbsexojtu() && var1 != null && !var1.isEmpty()) {
         this.bvndcteukjafoabmecx = ((StringBuilder)(this.bvndcteukjafoabmecx + var1)
               .codePoints()
               .filter(var0 -> !Character.isISOControl(var0))
               .limit(64L)
               .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append))
            .toString();
         this.first = 0;
         this.btrkpcakfubkesncyql.clear();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void bjuvotlyyzjjymyspgr() {
      super.bjuvotlyyzjjymyspgr();
   }

   private record bkctflqpmnptkckehdv(com.bulletclient.client.module.bvvjsfohvxmiundfxqx module, int y) {
   }
}
