package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import com.bulletclient.client.util.bbbylbfvrflvrtjouze;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bgolqzmnimxmyfggbns;
import com.bulletclient.client.util.bkdxymtukwmadcugxhg;
import com.bulletclient.client.util.blmdkfjrigjwuxylszp;
import com.bulletclient.client.util.blszfmtbgdcevnfoakn;
import com.bulletclient.client.util.bvnzeoacxveukyzsydh;
import com.bulletclient.client.util.byckjcnhyxpvfixgjdo;
import com.bulletclient.client.util.byujcccqxqocacdifvs;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10799;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_742;
import net.minecraft.class_9779;
import net.minecraft.class_3959.class_3960;
import org.joml.Vector4f;

public final class bmxhdmsyyewusypwexs extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   public static bmxhdmsyyewusypwexs bqysktywrxpwncyqgsp;
   private static final int bwvdyujutpimanfcwuo = 116;
   private static final int bnwegyhetbfskgfiwog = 10;
   private static final class_2960 bjtmgydhyvdfupyovji = class_2960.method_60656("textures/item/ender_pearl.png");
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bucnqsrmgmoqhlhaekc = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Own Pearls", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzuoiywqomdpauuauah = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Other Pearls", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brskrkspylailwvhbxs = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Trajectory", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpgafiangibopnkthjk = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Landing Beam", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgsoihbrvfojbhmmlja = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Owner Card", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpmpokkdxdqwxjqszbx = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Sparks", true), this.bpgafiangibopnkthjk::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brpggnyszobqpwvceev = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxurqmhwhaqiqmtqtua = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Beam Height", 18.0, 3.0, 48.0, false, 0.5), this.bpgafiangibopnkthjk::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bmqfqoseseqfpaemzjd = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Label Position", "Landing Point", "Landing Point", "HUD List")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw byzadkmxwvibwsjkmaj = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Label Size", "Fixed", "Fixed", "Perspective"),
      () -> this.bmqfqoseseqfpaemzjd.bzasaihdbjxonxhsoky("Landing Point")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkrpygfrkbilvhagugh = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Label Scale", 1.1, 0.5, 3.0, false, 0.01)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bglbqdrujujdnrejkpb = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset X", 0.0, -3000.0, 3000.0, false), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq baoluiyqebjtfleurei = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset Y", 0.0, -3000.0, 3000.0, false), () -> false
   );
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp byopeawytqmnorrukkv = new com.bulletclient.client.ui.bzujzkwqutjsgvveokp(
         this.bglbqdrujujdnrejkpb, this.baoluiyqebjtfleurei, this.bkrpygfrkbilvhagugh
      )
      .bduerghvnfxovuowvek(0.5F, 0.0F);
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhxmhvehvuhxecstfrl = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Position Version", 0.0, 0.0, 1.0, true), () -> false
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx boulcnkdnsloyyzbnms = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Prediction Color", 0.66F, 0.22F, 1.0F)
   );
   private final bgolqzmnimxmyfggbns bkfzihfegtzyidxeiwf = new bgolqzmnimxmyfggbns();
   private List<bmmkgxmjvlxlvmqsszn.benumylyzzmtucdkghr> bqbemwfsbzgclunkgnb = List.of();
   private Object bcpeawxfusgyjvcpuwa;
   private Object btiodgiixbshomzuvww;
   private Object bsbgclvpujweldnjntr;
   private long brtvfgvifyjqdumacmb = Long.MIN_VALUE;
   private bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv blosluiqvxukenwvrez;
   private List<bmmkgxmjvlxlvmqsszn.benumylyzzmtucdkghr> bekkqsgalcuiatcnmmi = List.of();
   private class_243 beylojvhelknipzibux = class_243.field_1353;

   public bmxhdmsyyewusypwexs() {
      super(
         "PearlPredictions",
         "Projected landing labels or a movable pearl list, with owners and native flight timers",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bqysktywrxpwncyqgsp = this;
   }

   @Override
   public com.bulletclient.client.ui.bzujzkwqutjsgvveokp bhlbjwbsffigvldrbic() {
      return this.bmqfqoseseqfpaemzjd.bzasaihdbjxonxhsoky("HUD List") ? this.byopeawytqmnorrukkv : null;
   }

   public boolean bgxgmbjmhwcoyiatwbq() {
      return this.blnkycjhotsdbmeggss()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bvdixwcecgjwapagaoh()
         && this.bmqfqoseseqfpaemzjd.bzasaihdbjxonxhsoky("Landing Point");
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bspfiunjeqnhgfxjgaj();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bspfiunjeqnhgfxjgaj();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bcwiqzbfjuhkeiuppar();
   }

   private void bspfiunjeqnhgfxjgaj() {
      this.blosluiqvxukenwvrez = null;
      this.bekkqsgalcuiatcnmmi = List.of();
      this.beylojvhelknipzibux = class_243.field_1353;
      this.bqbemwfsbzgclunkgnb = List.of();
      this.bcpeawxfusgyjvcpuwa = this.btiodgiixbshomzuvww = this.bsbgclvpujweldnjntr = null;
      this.brtvfgvifyjqdumacmb = Long.MIN_VALUE;
      this.bkfzihfegtzyidxeiwf.bupjcdexpmkvgzzrtxp();
   }

   private void bcwiqzbfjuhkeiuppar() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         if (this.bcpeawxfusgyjvcpuwa != this.bxlmatrogqhhngijwkl.field_1687
            || this.btiodgiixbshomzuvww != this.bxlmatrogqhhngijwkl.field_1724
            || this.bsbgclvpujweldnjntr != this.bxlmatrogqhhngijwkl.method_1562()
            || this.brtvfgvifyjqdumacmb != this.bxlmatrogqhhngijwkl.field_1687.method_75260()) {
            this.bcpeawxfusgyjvcpuwa = this.bxlmatrogqhhngijwkl.field_1687;
            this.btiodgiixbshomzuvww = this.bxlmatrogqhhngijwkl.field_1724;
            this.bsbgclvpujweldnjntr = this.bxlmatrogqhhngijwkl.method_1562();
            this.brtvfgvifyjqdumacmb = this.bxlmatrogqhhngijwkl.field_1687.method_75260();
            this.bqbemwfsbzgclunkgnb = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("Trajectories") instanceof bmmkgxmjvlxlvmqsszn var2
               ? var2.bvrufdyoxqmgnmxlyam()
                  .stream()
                  .sorted(
                     Comparator.comparingDouble(var0 -> var0.impact() == null ? Double.MAX_VALUE : var0.impactTicks())
                        .thenComparingInt(bmmkgxmjvlxlvmqsszn.benumylyzzmtucdkghr::entityId)
                  )
                  .toList()
               : List.of();
         }
      } else {
         this.bspfiunjeqnhgfxjgaj();
      }
   }

   private List<bmmkgxmjvlxlvmqsszn.benumylyzzmtucdkghr> brmdsxgcmfephelricg() {
      this.bcwiqzbfjuhkeiuppar();
      return this.bqbemwfsbzgclunkgnb.isEmpty()
         ? List.of()
         : this.bqbemwfsbzgclunkgnb
            .stream()
            .filter(var1 -> var1.relation() == 1 ? this.bucnqsrmgmoqhlhaekc.bmwcsftxhkayxvxszyk() : this.bzuoiywqomdpauuauah.bmwcsftxhkayxvxszyk())
            .filter(var1 -> {
               class_1297 var2 = this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.entityId());
               return var2 != null && var2.method_5805() && var2.method_5667().equals(var1.uuid());
            })
            .toList();
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      this.blosluiqvxukenwvrez = null;
      this.bekkqsgalcuiatcnmmi = List.of();
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         List var2 = this.brmdsxgcmfephelricg();
         if (!var2.isEmpty()) {
            bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var3 = bgcwxjkavapwgrndxbe.bluwfuyzwvodhlyqzre();
            if (this.bgxgmbjmhwcoyiatwbq()) {
               this.blosluiqvxukenwvrez = bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv(var1.worldState().field_63082);
               if (this.blosluiqvxukenwvrez != null) {
                  this.bekkqsgalcuiatcnmmi = var2;
                  this.beylojvhelknipzibux = new class_243(var3.rightX(), var3.rightY(), var3.rightZ());
               }
            }

            if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("Trajectories") instanceof bmmkgxmjvlxlvmqsszn var5) {
               boolean var6 = bgcwxjkavapwgrndxbe.bbhfrprvqiqlkbkfkru();
               boolean var7 = bgcwxjkavapwgrndxbe.bmhcdmnyrsojsrtmatw();
               boolean var8 = bgcwxjkavapwgrndxbe.bfvocbusdehjxkgkbwj();
               float var9 = this.bxlmatrogqhhngijwkl.method_61966().method_60637(false);
               double var10 = ((float)this.bxlmatrogqhhngijwkl.field_1687.method_75260() + var9) / 20.0;
               int var12 = bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.boulcnkdnsloyyzbnms);

               try {
                  bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.brpggnyszobqpwvceev.bmwcsftxhkayxvxszyk());
                  bgcwxjkavapwgrndxbe.byfbkffefszbolnfgdo(!this.brpggnyszobqpwvceev.bmwcsftxhkayxvxszyk());
                  int var13 = 0;

                  for (bmmkgxmjvlxlvmqsszn.benumylyzzmtucdkghr var15 : var2) {
                     if (var13++ >= 16) {
                        break;
                     }

                     bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(true);
                     if (this.brskrkspylailwvhbxs.bmwcsftxhkayxvxszyk() && !var5.bwrzdreadtajgjlxwlo()) {
                        this.bkctflqpmnptkckehdv(var1, var15.points(), var12, var3);
                     }

                     if (this.bpgafiangibopnkthjk.bmwcsftxhkayxvxszyk() && var15.impact() != null && var15.windContact() == null) {
                        bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(true);
                        bbbylbfvrflvrtjouze.bkctflqpmnptkckehdv(
                           this.bkfzihfegtzyidxeiwf,
                           var3,
                           var10,
                           this.bxurqmhwhaqiqmtqtua.bhjfvyxsgudcgswdbor(),
                           var15.uuid().getLeastSignificantBits(),
                           var12,
                           this.bpmpokkdxdqwxjqszbx.bmwcsftxhkayxvxszyk()
                        );
                        bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                           var1.matrices(),
                           var1.consumers(),
                           var15.impact(),
                           this.bkfzihfegtzyidxeiwf.xyz(),
                           this.bkfzihfegtzyidxeiwf.colors(),
                           this.bkfzihfegtzyidxeiwf.size()
                        );
                     }
                  }
               } finally {
                  bgcwxjkavapwgrndxbe.byfbkffefszbolnfgdo(var8);
                  bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(var7);
                  bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var6);
               }
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(WorldRenderContext var1, List<class_243> var2, int var3, bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var4) {
      if (var2.size() >= 2) {
         this.bkfzihfegtzyidxeiwf.bupjcdexpmkvgzzrtxp();
         class_243 var5 = (class_243)var2.getFirst();

         for (int var6 = 1; var6 < var2.size(); var6++) {
            class_243 var7 = (class_243)var2.get(var6 - 1);
            class_243 var8 = (class_243)var2.get(var6);
            class_243 var9 = var8.method_1020(var7);
            class_243 var10 = var7.method_1019(var8).method_1021(0.5).method_1023(var4.x(), var4.y(), var4.z());
            class_243 var11 = var9.method_1036(var10);
            double var12 = var11.method_1033();
            if (var12 < 1.0E-8) {
               var11 = new class_243(var4.rightX(), var4.rightY(), var4.rightZ());
            } else {
               var11 = var11.method_1021(1.0 / var12);
            }

            double var14 = Math.max(0.01, Math.min(0.055, var10.method_1033() * 0.0015));
            class_243 var16 = var7.method_1020(var5);
            class_243 var17 = var8.method_1020(var5);
            this.bkfzihfegtzyidxeiwf
               .bkctflqpmnptkckehdv(
                  var16.field_1352,
                  var16.field_1351,
                  var16.field_1350,
                  var17.field_1352,
                  var17.field_1351,
                  var17.field_1350,
                  var11.field_1352,
                  var11.field_1351,
                  var11.field_1350,
                  var14,
                  bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var3, 0.78),
                  bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var3, 0.78),
                  0.65
               );
         }

         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
            var1.matrices(), var1.consumers(), var5, this.bkfzihfegtzyidxeiwf.xyz(), this.bkfzihfegtzyidxeiwf.colors(), this.bkfzihfegtzyidxeiwf.size()
         );
      }
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      if (!this.byopeawytqmnorrukkv.bemlzyvwkqlkwzispbo && !this.bmqfqoseseqfpaemzjd.bzasaihdbjxonxhsoky("HUD List")) {
         this.byopeawytqmnorrukkv.brtrqdjaojhkiehriqq(0, 0, 0, 0);
      } else if (this.bxlmatrogqhhngijwkl.field_1772 != null
         && (
            this.byopeawytqmnorrukkv.bemlzyvwkqlkwzispbo
               || this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && !this.bxlmatrogqhhngijwkl.field_1690.field_1842
         )) {
         ArrayList var3 = new ArrayList();
         if (this.byopeawytqmnorrukkv.bemlzyvwkqlkwzispbo) {
            var3.add(
               new bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv(
                  this.bxlmatrogqhhngijwkl.field_1724 == null ? "Your Name" : this.bxlmatrogqhhngijwkl.field_1724.method_5477().getString(),
                  this.bxlmatrogqhhngijwkl.field_1724 == null ? null : this.bxlmatrogqhhngijwkl.field_1724.method_5667(),
                  3.3,
                  true
               )
            );
         } else {
            float var4 = this.bxlmatrogqhhngijwkl.method_61966().method_60637(false);

            for (bmmkgxmjvlxlvmqsszn.benumylyzzmtucdkghr var6 : this.brmdsxgcmfephelricg()) {
               var3.add(
                  new bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv(
                     var6.ownerName(),
                     var6.ownerUuid(),
                     bbbylbfvrflvrtjouze.buyqnnfipfccvsmjvwp(var6.impactTicks(), var4),
                     var6.impact() != null && var6.windContact() == null
                  )
               );
            }
         }

         if (var3.isEmpty()) {
            this.byopeawytqmnorrukkv.brtrqdjaojhkiehriqq(0, 0, 0, 0);
         } else {
            int var26 = this.bxlmatrogqhhngijwkl.method_22683().method_4486();
            int var27 = this.bxlmatrogqhhngijwkl.method_22683().method_4502();
            int var28 = this.bgsoihbrvfojbhmmlja.bmwcsftxhkayxvxszyk() ? 44 : 21;
            float var7 = bzymntlblsnqldtneim.bkctflqpmnptkckehdv(this.byopeawytqmnorrukkv, this.bhxmhvehvuhxecstfrl);
            float var8 = bzymntlblsnqldtneim.benumylyzzmtucdkghr(
               bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(this.bkrpygfrkbilvhagugh.bhjfvyxsgudcgswdbor()), 116, var28 + 12, var26, var27
            );
            float var9 = var26 * 0.5F - 116.0F * var8 / 2.0F + (float)this.bglbqdrujujdnrejkpb.bhjfvyxsgudcgswdbor() * var7;
            float var10 = var27 * 0.62F + (float)this.baoluiyqebjtfleurei.bhjfvyxsgudcgswdbor() * var7;
            float var29 = Math.max(0.0F, Math.min(var26 - 116.0F * var8, var9));
            float var30 = Math.max(0.0F, Math.min(var27 - (var28 + 8) * var8, var10));
            this.byopeawytqmnorrukkv.bhxqotgssmnhsolyerz(var29 - var9, var30 - var10);
            blszfmtbgdcevnfoakn.benumylyzzmtucdkghr var13 = blszfmtbgdcevnfoakn.bkctflqpmnptkckehdv(
               var3.size(), 116, var28, var29 / var8, var30 / var8, var26 / var8, var27 / var8 - 8.0F
            );
            this.byopeawytqmnorrukkv
               .bfxqezogxjgsojjjzvw(
                  var29 + var13.minColumn() * var13.pitchX() * var8,
                  var30 + var13.minRow() * var13.pitchY() * var8,
                  var13.width() * var8,
                  var13.height() * var8
               );
            this.byopeawytqmnorrukkv
               .bduerghvnfxovuowvek(
                  (58.0F - var13.minColumn() * var13.pitchX()) / Math.max(1, var13.width()),
                  (float)(-var13.minRow() * var13.pitchY()) / Math.max(1, var13.height())
               );
            bzymntlblsnqldtneim.bkctflqpmnptkckehdv(this.byopeawytqmnorrukkv, var8, 116, var28 + 12);
            class_327 var14 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(8.0F, var8);
            int var15 = bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.boulcnkdnsloyyzbnms);
            var1.method_51448().pushMatrix();

            try {
               var1.method_51448().translate(var29, var30);
               var1.method_51448().scale(var8, var8);

               for (int var16 = 0; var16 < var13.visible(); var16++) {
                  var1.method_51448().pushMatrix();

                  try {
                     blszfmtbgdcevnfoakn.bkctflqpmnptkckehdv var17 = var13.cell(var16);
                     var1.method_51448().translate(var17.column() * var13.pitchX(), var17.row() * var13.pitchY());
                     this.bkctflqpmnptkckehdv(var1, (bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv)var3.get(var16), var14, var15);
                  } finally {
                     var1.method_51448().popMatrix();
                  }
               }

               if (var13.hidden() > 0) {
                  bzymntlblsnqldtneim.bkctflqpmnptkckehdv(
                     var1, bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(5.5F, var8), "+" + var13.hidden() + " more pearls", 5.5F, 4, var28 + 1, -4740688
                  );
               }
            } finally {
               var1.method_51448().popMatrix();
            }
         }
      } else {
         this.byopeawytqmnorrukkv.brtrqdjaojhkiehriqq(0, 0, 0, 0);
      }
   }

   public void bfxqezogxjgsojjjzvw(class_332 var1) {
      if (this.bgxgmbjmhwcoyiatwbq()
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1772 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1842
         && this.blosluiqvxukenwvrez != null) {
         bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv var2 = bkdxymtukwmadcugxhg.bjbqqgycqyetyhngvrt();
         if (var2 != null
            && this.blosluiqvxukenwvrez.capturedAt() == var2.capturedAt()
            && this.blosluiqvxukenwvrez.level() == this.bxlmatrogqhhngijwkl.field_1687
            && this.blosluiqvxukenwvrez.player() == this.bxlmatrogqhhngijwkl.field_1724
            && this.blosluiqvxukenwvrez.connection() == this.bxlmatrogqhhngijwkl.method_1562()) {
            int var3 = this.bxlmatrogqhhngijwkl.method_22683().method_4486();
            int var4 = this.bxlmatrogqhhngijwkl.method_22683().method_4502();
            int var5 = this.bgsoihbrvfojbhmmlja.bmwcsftxhkayxvxszyk() ? 44 : 21;
            float var6 = bzymntlblsnqldtneim.benumylyzzmtucdkghr(
               bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(this.bkrpygfrkbilvhagugh.bhjfvyxsgudcgswdbor()), 116, var5 + 12, var3, var4
            );
            float var7 = this.bxlmatrogqhhngijwkl.method_61966().method_60637(false);
            int var8 = bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.boulcnkdnsloyyzbnms);
            blmdkfjrigjwuxylszp var9 = blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, 2048);

            for (bmmkgxmjvlxlvmqsszn.benumylyzzmtucdkghr var11 : this.bekkqsgalcuiatcnmmi) {
               class_243 var12 = var11.impact();
               if (var12 != null && var11.windContact() == null) {
                  class_1297 var13 = this.bxlmatrogqhhngijwkl.field_1687.method_8469(var11.entityId());
                  if (var13 != null && var13.method_5805() && var13.method_5667().equals(var11.uuid())) {
                     byujcccqxqocacdifvs.bkctflqpmnptkckehdv var14 = this.blosluiqvxukenwvrez.project(var12, var3, var4);
                     if (var14 != null) {
                        if (!this.brpggnyszobqpwvceev.bmwcsftxhkayxvxszyk()) {
                           class_243 var15 = var12.method_1019(this.blosluiqvxukenwvrez.camera().method_1020(var12).method_1029().method_1021(0.08));
                           if (var9.bkctflqpmnptkckehdv(this.blosluiqvxukenwvrez.camera(), var15, class_3960.field_17558, this.bxlmatrogqhhngijwkl.field_1724)
                                 .status()
                              != blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.CLEAR) {
                              continue;
                           }
                        }

                        double var25 = Double.NaN;
                        if (this.byzadkmxwvibwsjkmaj.bzasaihdbjxonxhsoky("Perspective")) {
                           Vector4f var17 = this.bgwhwihbukxgcmfkmlw(var12);
                           Vector4f var18 = this.bgwhwihbukxgcmfkmlw(var12.method_1019(this.beylojvhelknipzibux));
                           var25 = byckjcnhyxpvfixgjdo.bkctflqpmnptkckehdv(var17.x(), var17.y(), var17.w(), var18.x(), var18.y(), var18.w(), var3, var4);
                        }

                        float var26 = byckjcnhyxpvfixgjdo.bkctflqpmnptkckehdv(
                           this.byzadkmxwvibwsjkmaj.bzasaihdbjxonxhsoky("Perspective"), var6, this.bkrpygfrkbilvhagugh.bhjfvyxsgudcgswdbor(), 116, var25
                        );
                        float var27 = bzymntlblsnqldtneim.benumylyzzmtucdkghr(
                           byckjcnhyxpvfixgjdo.bkctflqpmnptkckehdv(var26, this.bxlmatrogqhhngijwkl.method_22683().method_4495(), 10),
                           116,
                           var5 + 12,
                           var3,
                           var4
                        );
                        float var19 = Math.max(0.0F, Math.min(var3 - 116.0F * var27, (float)var14.x() - 116.0F * var27 / 2.0F));
                        float var20 = Math.max(0.0F, Math.min(var4 - var5 * var27, (float)var14.y() - (var5 + 4) * var27));
                        class_327 var21 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(8.0F, var27);
                        var1.method_51448().pushMatrix();

                        try {
                           var1.method_51448().translate(var19, var20);
                           var1.method_51448().scale(var27, var27);
                           this.bkctflqpmnptkckehdv(
                              var1,
                              new bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv(
                                 var11.ownerName(), var11.ownerUuid(), bbbylbfvrflvrtjouze.buyqnnfipfccvsmjvwp(var11.impactTicks(), var7), true
                              ),
                              var21,
                              var8
                           );
                        } finally {
                           var1.method_51448().popMatrix();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private Vector4f bgwhwihbukxgcmfkmlw(class_243 var1) {
      class_243 var2 = var1.method_1020(this.blosluiqvxukenwvrez.camera());
      return this.blosluiqvxukenwvrez.matrix().transform(new Vector4f((float)var2.field_1352, (float)var2.field_1351, (float)var2.field_1350, 1.0F));
   }

   private void bkctflqpmnptkckehdv(class_332 var1, bmxhdmsyyewusypwexs.bkctflqpmnptkckehdv var2, class_327 var3, int var4) {
      String var5 = var2.landingKnown ? String.format(Locale.ROOT, "%.1f s", var2.seconds) : "—";
      int var6 = Math.max(28, var3.method_1727(var5) + 9);
      int var7 = 116 - var6 - 4;
      bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, 0, 0, 116, 21, 10, -284356844);
      bzymntlblsnqldtneim.bfxqezogxjgsojjjzvw(var1, 0, 0, 116, 21, 10, 654311423);
      var1.method_25293(class_10799.field_56883, bjtmgydhyvdfupyovji, 5, 4, 0.0F, 0.0F, 13, 13, 16, 16, 16, 16, -1);
      var1.method_25294(21, 5, 22, 16, 855638015);
      bzymntlblsnqldtneim.bkctflqpmnptkckehdv(
         var1, var3, bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var3, "Ender Pearl", Math.max(0, var7 - 29)), 8.0F, 27, 6, -658948
      );
      bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, var7, 4, var6, 13, 6, bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-182838752, var4, 0.14F));
      bzymntlblsnqldtneim.bfxqezogxjgsojjjzvw(var1, var7, 4, var6, 13, 6, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var4, 0.25F));
      bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var3, var5, 8.0F, var7, var6, 6, -658948);
      if (this.bgsoihbrvfojbhmmlja.bmwcsftxhkayxvxszyk()) {
         String var8 = "From " + var2.ownerName;
         if (var3.method_1727(var8) > 87) {
            var8 = var3.method_27523(var8, 87 - var3.method_1727("…")) + "…";
         }

         int var9 = Math.min(116, 21 + var3.method_1727(var8) + 8);
         int var10 = (116 - var9) / 2;
         bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, var10, 24, var9, 20, 10, -284356844);
         bzymntlblsnqldtneim.bfxqezogxjgsojjjzvw(var1, var10, 24, var9, 20, 10, 654311423);
         if ((var2.ownerUuid != null && this.bxlmatrogqhhngijwkl.field_1687 != null ? this.bxlmatrogqhhngijwkl.field_1687.method_18470(var2.ownerUuid) : null) instanceof class_742 var12
            )
          {
            class_2960 var13 = var12.method_52814().comp_1626().comp_3627();
            var1.method_25293(class_10799.field_56883, var13, var10 + 5, 28, 8.0F, 8.0F, 12, 12, 8, 8, 64, 64, -1);
            var1.method_25293(class_10799.field_56883, var13, var10 + 5, 28, 40.0F, 8.0F, 12, 12, 8, 8, 64, 64, -1);
         } else {
            bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, var10 + 5, 28, 12, 12, 3, -14408661);
            var1.method_25294(var10 + 7, 32, var10 + 9, 34, var4);
            var1.method_25294(var10 + 12, 32, var10 + 14, 34, var4);
         }

         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var3, var8, 8.0F, var10 + 21, 30, -658948);
      }
   }

   private record bkctflqpmnptkckehdv(String ownerName, UUID ownerUuid, double seconds, boolean landingKnown) {
   }
}
