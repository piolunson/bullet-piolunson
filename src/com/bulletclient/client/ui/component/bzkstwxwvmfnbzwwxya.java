package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bwhkeubfxxvlrrnioru;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bficlnrxisjppaayhil;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bzkstwxwvmfnbzwwxya extends bvgzgwrclrwtmyyzdmz {
   private static final int braytubtdcptoenqdej = 4;
   private static final int bxbokkijnxagedvtdkf = 16;
   private static final int bkcnfydowhmgrccccet = 4;
   private final IntSupplier bmaywitxjgoaklvgdyk;
   private final IntConsumer bhnasbzjxtclyqlzfpz;
   private final Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> bsunutvtkwateizwhnw;
   private final BooleanSupplier bksgsjeujonaohyujnl;
   private int bzglciljgftcjoucopg;

   public bzkstwxwvmfnbzwwxya(IntSupplier var1, IntConsumer var2, Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> var3) {
      this(var1, var2, var3, () -> true);
   }

   private bzkstwxwvmfnbzwwxya(IntSupplier var1, IntConsumer var2, Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> var3, BooleanSupplier var4) {
      this.bmaywitxjgoaklvgdyk = var1;
      this.bhnasbzjxtclyqlzfpz = var2;
      this.bsunutvtkwateizwhnw = var3;
      this.bksgsjeujonaohyujnl = var4;
   }

   public static bzkstwxwvmfnbzwwxya bkctflqpmnptkckehdv(
      List<com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw> var0, Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> var1
   ) {
      return new bzkstwxwvmfnbzwwxya(
         () -> {
            int var1x = 0;

            for (int var2 = 0; var2 < var0.size(); var2++) {
               if (((com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw)var0.get(var2)).bmwcsftxhkayxvxszyk()) {
                  var1x |= bficlnrxisjppaayhil.bvkoqxjmaylrctwytgg(var2);
               }
            }

            return var1x;
         },
         var1x -> {
            for (int var2 = 0; var2 < var0.size(); var2++) {
               ((com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw)var0.get(var2))
                  .bdyoawrbljahdmcyqqi(bficlnrxisjppaayhil.bcebykedvxwksxbvczp(var1x, var2));
            }
         },
         var1,
         () -> var0.stream().allMatch(com.bulletclient.client.module.setting.bssjifcbliuubueddkh::byujcccqxqocacdifvs)
      );
   }

   @Override
   public boolean byujcccqxqocacdifvs() {
      return this.bksgsjeujonaohyujnl.getAsBoolean();
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 24 + this.biwpdynqparjrbxklud() * 2;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      int var5 = this.bmaywitxjgoaklvgdyk.getAsInt();
      boolean var6 = var5 == 511;
      int var7 = Integer.bitCount(var5);
      String var8 = var6 ? "All 9 slots" : (var7 == 0 ? "No slots selected" : (var7 == 1 ? "1 slot selected" : var7 + " slots selected"));
      int var9 = bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.y, 16);
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var2, "Hotbar", this.x + 4, var9, bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao());
      bvkwmhzeisgjkjysjrl.bqvfnbleutdmpguxhqn(var1, var2, var8, this.x + this.bwubobsbbfussgcskut - 4, var9, bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo());
      int var10 = this.biwpdynqparjrbxklud();
      bkctflqpmnptkckehdv(var1, var2, this.x + 4, this.busegzusiydpjvdnuap(), this.bmhfhlytwpgcauqysgh(), var10, "Any slot", var6, var3, var4);
      bkctflqpmnptkckehdv(
         var1,
         var2,
         this.bprowyvevvnsmbosjpw(),
         this.busegzusiydpjvdnuap(),
         this.x + this.bwubobsbbfussgcskut - 4 - this.bprowyvevvnsmbosjpw(),
         var10,
         "Pick slots",
         !var6,
         var3,
         var4
      );

      for (int var11 = 0; var11 < 9; var11++) {
         bkctflqpmnptkckehdv(
            var1,
            var2,
            this.bhzjqmuuyhkwsalolld(var11),
            this.buhxkjcusxdwwypsawb(),
            this.bhuxhnxxrbwerwqeisb(var11),
            var10,
            Integer.toString(var11 + 1),
            !var6 && bficlnrxisjppaayhil.bcebykedvxwksxbvczp(var5, var11),
            var3,
            var4
         );
      }
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 != 0) {
         return false;
      } else {
         int var4 = this.bmaywitxjgoaklvgdyk.getAsInt();
         int var5 = this.biwpdynqparjrbxklud();
         if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + 4, this.busegzusiydpjvdnuap(), this.bmhfhlytwpgcauqysgh(), var5)) {
            this.bziigdqomabhegwdmdh(var4, 511);
            return true;
         } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
            var1, var2, this.bprowyvevvnsmbosjpw(), this.busegzusiydpjvdnuap(), this.x + this.bwubobsbbfussgcskut - 4 - this.bprowyvevvnsmbosjpw(), var5
         )) {
            if (var4 == 511) {
               this.bziigdqomabhegwdmdh(var4, this.bzglciljgftcjoucopg);
            }

            return true;
         } else {
            for (int var6 = 0; var6 < 9; var6++) {
               if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
                  var1, var2, this.bhzjqmuuyhkwsalolld(var6), this.buhxkjcusxdwwypsawb(), this.bhuxhnxxrbwerwqeisb(var6), var5
               )) {
                  int var7 = bficlnrxisjppaayhil.bvkoqxjmaylrctwytgg(var6);
                  this.bziigdqomabhegwdmdh(var4, var4 == 511 ? var7 : var4 ^ var7);
                  return true;
               }
            }

            return false;
         }
      }
   }

   private void bziigdqomabhegwdmdh(int var1, int var2) {
      if (var1 != var2) {
         if (var2 == 511) {
            this.bzglciljgftcjoucopg = var1;
         }

         this.bhnasbzjxtclyqlzfpz.accept(var2);
         bmwotcneisoiblmrzis.tick();
      }
   }

   private int biwpdynqparjrbxklud() {
      return bvkwmhzeisgjkjysjrl.benumylyzzmtucdkghr((bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw)this.bsunutvtkwateizwhnw.get());
   }

   private int busegzusiydpjvdnuap() {
      return this.y + 16;
   }

   private int bmhfhlytwpgcauqysgh() {
      return (this.bwubobsbbfussgcskut - 8 - 4) / 2;
   }

   private int bprowyvevvnsmbosjpw() {
      return this.x + 4 + this.bmhfhlytwpgcauqysgh() + 4;
   }

   private int buhxkjcusxdwwypsawb() {
      return this.busegzusiydpjvdnuap() + this.biwpdynqparjrbxklud() + 4;
   }

   private int bnipoknexcdrvjkxhgy() {
      return this.bwubobsbbfussgcskut < 210 ? 2 : 4;
   }

   private int bhzjqmuuyhkwsalolld(int var1) {
      return this.x + 4 + var1 * (this.bwubobsbbfussgcskut - 8 + this.bnipoknexcdrvjkxhgy()) / 9;
   }

   private int bhuxhnxxrbwerwqeisb(int var1) {
      return this.bhzjqmuuyhkwsalolld(var1 + 1) - this.bhzjqmuuyhkwsalolld(var1) - this.bnipoknexcdrvjkxhgy();
   }

   private static void bkctflqpmnptkckehdv(
      class_332 var0, class_327 var1, int var2, int var3, int var4, int var5, String var6, boolean var7, int var8, int var9
   ) {
      boolean var10 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var8, var9, var2, var3, var4, var5) && bdluwaykotlusfilabl.bcifyccxyqvmcodcekh(var8, var9);
      int var11 = var10 ? bxlrbwggitbjmynjyzm.bfzaqaqibaldjmbrcfk : bvkwmhzeisgjkjysjrl.botxgrqcogytllcvcrl();
      int var12 = var7 ? bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var11, bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), var10 ? 0.54F : 0.4F) : var11;
      int var13 = var7 ? bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var12, bxlrbwggitbjmynjyzm.accent(), 0.72F) : bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc();
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var2, var3, var4, var5, Math.min(var4, var5) / 2, var12, var12, var13);
      bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(
         var0,
         var1,
         var6,
         var2,
         var4,
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var3, var5),
         var7 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
      );
   }
}
