package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.mixin.ProjectileTrajectoryAccessor;
import com.bulletclient.client.util.bcghzchfpqjssqbocoz;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bgouqhcggbvykbsyhaa;
import com.bulletclient.client.util.brdgezmvynkdlztcttg;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1301;
import net.minecraft.class_1675;
import net.minecraft.class_1684;
import net.minecraft.class_1753;
import net.minecraft.class_1764;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_9109;
import net.minecraft.class_9236;
import net.minecraft.class_9238;
import net.minecraft.class_9278;
import net.minecraft.class_9284;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.class_4597.class_4598;

public class bmmkgxmjvlxlvmqsszn extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvtdxdhmhnliykupiup;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btoyaciqslioqnuagcw;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfcadleyerrlpitfxji;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bseyajvpktqnwjhgjzk;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvlasxokvxoreygomgz;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvxdjjcalezsbirfcqr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btwjkskzcgruqmihvua;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsgdrzwtulygketetgc;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpmdpdztfebfpogqsib;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfsgzdushelsdqkjhtm;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwpdzjlyjghhcjinyrv;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzguvlsjiytjcoznjkd;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx babmgnxszbawcqwyine;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bbbqtkypifiaivmxitp;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bjbhqrkpyswwoorwxjd;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bpxtqzaceqmqmasltpx;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bvqjojsrxxbdiikcdlj;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bkfembkzcyswgplwvqa;
   private WeakReference<class_638> bnxgtmvjcojjxyaxfza = new WeakReference(null);
   private long betdciszzmfsnhohxsl = Long.MIN_VALUE;
   private int beeghqgtioycqfuvlsd = -1;
   private boolean bxgrciokspfmxaxcmzz;
   private boolean bvzpyltlbniurgtupie;
   private final List<bmmkgxmjvlxlvmqsszn.bvvjsfohvxmiundfxqx> btxtapdlyutfxxvvkte = new ArrayList();
   private final List<bmmkgxmjvlxlvmqsszn.bgwhwihbukxgcmfkmlw> byxmtdlvmfogirhujpr = new ArrayList();

   public bmmkgxmjvlxlvmqsszn() {
      super(
         "Trajectories",
         "Predicted projectile flight path",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      this.bvtdxdhmhnliykupiup = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Lines", true));
      this.btoyaciqslioqnuagcw = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Dots", false));
      this.bfcadleyerrlpitfxji = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Full", false));
      this.bseyajvpktqnwjhgjzk = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true));
      this.bvlasxokvxoreygomgz = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Rainbow", false));
      this.bvxdjjcalezsbirfcqr = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Flying Pearls", true));
      this.btwjkskzcgruqmihvua = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Pearl Impact", true));
      this.bsgdrzwtulygketetgc = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Wind Charges", true));
      this.bpmdpdztfebfpogqsib = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Rainbow Speed", 1.0, 0.1, 10.0, false, 0.1));
      this.bfsgzdushelsdqkjhtm = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Ticks", 100.0, 10.0, 300.0, true));
      this.bwpdzjlyjghhcjinyrv = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Line Width", 1.5, 0.5, 5.0, false, 0.1));
      this.bzguvlsjiytjcoznjkd = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Alpha", 0.9, 0.0, 1.0, false, 0.05));
      this.babmgnxszbawcqwyine = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Own Pearl", 0.2F, 0.5F, 1.0F));
      this.bbbqtkypifiaivmxitp = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Enemy Pearl", 1.0F, 0.15F, 0.15F));
      this.bjbhqrkpyswwoorwxjd = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Unknown Pearl", 0.65F, 0.65F, 0.65F));
      this.bpxtqzaceqmqmasltpx = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Wind Contact", 1.0F, 0.65F, 0.05F));
      this.bvqjojsrxxbdiikcdlj = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Arrow", 0.2F, 0.8F, 1.0F));
      this.bkfembkzcyswgplwvqa = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Crystal", 1.0F, 0.1F, 0.1F));
      bmmkgxmjvlxlvmqsszn.bkctflqpmnptkckehdv.class.getName();
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         class_4587 var2 = var1.matrices();
         class_4598 var3 = (class_4598)var1.consumers();
         bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bseyajvpktqnwjhgjzk.bmwcsftxhkayxvxszyk());
         float var4 = this.bxlmatrogqhhngijwkl.method_61966().method_60637(false);
         float var5 = (float)this.bwpdzjlyjghhcjinyrv.bhjfvyxsgudcgswdbor();
         class_243 var6 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(var4);
         class_243 var7 = this.bxlmatrogqhhngijwkl.field_1724.method_5720();
         if ((this.bvxdjjcalezsbirfcqr.bmwcsftxhkayxvxszyk() || this.bsgdrzwtulygketetgc.bmwcsftxhkayxvxszyk())
            && (
               this.bvtdxdhmhnliykupiup.bmwcsftxhkayxvxszyk()
                  || this.btoyaciqslioqnuagcw.bmwcsftxhkayxvxszyk()
                  || this.bfcadleyerrlpitfxji.bmwcsftxhkayxvxszyk()
                  || this.btwjkskzcgruqmihvua.bmwcsftxhkayxvxszyk()
                  || this.bsgdrzwtulygketetgc.bmwcsftxhkayxvxszyk()
            )) {
            this.bbyehgruiinagqbsylj();
         }

         if (this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909() == class_1802.field_8634
            || this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_7909() == class_1802.field_8634) {
            class_243 var8 = this.bxlmatrogqhhngijwkl.field_1724.method_60478();
            class_243 var9 = var7.method_1029()
               .method_1021(1.5)
               .method_1031(var8.field_1352, this.bxlmatrogqhhngijwkl.field_1724.method_24828() ? 0.0 : var8.field_1351, var8.field_1350);
            this.benumylyzzmtucdkghr(
               var2,
               var3,
               this.bkctflqpmnptkckehdv(var6.method_1023(0.0, 0.1F, 0.0), var9, 0.03, true),
               this.bsxubcxqdnuuobulofm(this.babmgnxszbawcqwyine),
               var5
            );
         }

         if (this.bvxdjjcalezsbirfcqr.bmwcsftxhkayxvxszyk()) {
            this.benumylyzzmtucdkghr(var2, var3, var5);
         }

         if (this.bxlmatrogqhhngijwkl.field_1724.method_6115() && this.bxlmatrogqhhngijwkl.field_1724.method_6030().method_7909() instanceof class_1753) {
            float var16 = (72000 - this.bxlmatrogqhhngijwkl.field_1724.method_6014()) / 20.0F;
            float var18 = (var16 * var16 + var16 * 2.0F) / 3.0F;
            if (var18 > 1.0F) {
               var18 = 1.0F;
            }

            if (var18 > 0.1F) {
               this.bkctflqpmnptkckehdv(
                  var2, var3, this.bkctflqpmnptkckehdv(var6, var7.method_1021(var18 * 3.0), 0.05), this.bvvjsfohvxmiundfxqx(this.bvqjojsrxxbdiikcdlj), var5
               );
            }
         } else {
            class_1799 var15 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
            if (!(var15.method_7909() instanceof class_1764) || !class_1764.method_7781(var15)) {
               var15 = this.bxlmatrogqhhngijwkl.field_1724.method_6079();
            }

            if (var15.method_7909() instanceof class_1764 && class_1764.method_7781(var15)) {
               class_9278 var17 = (class_9278)var15.method_58695(class_9334.field_49649, class_9278.field_49298);
               class_1799 var10 = (class_1799)var17.method_57437().getFirst();
               boolean var11 = var10.method_31574(class_1802.field_8639);
               int var12 = 0;
               if (var11) {
                  class_9284 var13 = (class_9284)var10.method_58694(class_9334.field_49616);
                  int var14 = var13 == null ? 0 : var13.comp_2391();
                  var12 = 17 + 10 * var14;
               }

               this.bkctflqpmnptkckehdv(
                  var2,
                  var3,
                  this.bkctflqpmnptkckehdv(
                     var6.method_1023(0.0, var11 ? 0.15 : 0.1, 0.0), var7.method_1021(var11 ? 1.6 : 3.15), var11 ? 0.0 : 0.05, false, var12
                  ),
                  this.bvvjsfohvxmiundfxqx(this.bvqjojsrxxbdiikcdlj),
                  var5
               );
            }
         }

         if (this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909() == class_1802.field_8301) {
            this.bkctflqpmnptkckehdv(var2, var3, var5);
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_4587 var1, class_4598 var2, float var3) {
      if (this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3965 var4) {
         class_2338 var9 = var4.method_17777();
         class_2248 var6 = this.bxlmatrogqhhngijwkl.field_1687.method_8320(var9).method_26204();
         if (var6 == class_2246.field_10540 || var6 == class_2246.field_9987) {
            class_243 var7 = new class_243(var9.method_10263() + 0.5, var9.method_10264() + 1, var9.method_10260() + 0.5);
            class_238 var8 = new class_238(var7, var7).method_1014(6.0);
            bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1, var2, var8, this.bvvjsfohvxmiundfxqx(this.bkfembkzcyswgplwvqa), var3);
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_4587 var1, class_4598 var2, bmmkgxmjvlxlvmqsszn.bkctflqpmnptkckehdv var3, int var4, float var5) {
      if (this.bvtdxdhmhnliykupiup.bmwcsftxhkayxvxszyk() || this.bfcadleyerrlpitfxji.bmwcsftxhkayxvxszyk()) {
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1, var2, var3.bzhedgundqngtgmmvkc, var4, var5);
      }

      if (this.btoyaciqslioqnuagcw.bmwcsftxhkayxvxszyk()) {
         bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(var1, var2, var3.bzhedgundqngtgmmvkc, var4, 0.15F);
      }

      if (this.bfcadleyerrlpitfxji.bmwcsftxhkayxvxszyk() && var3.beilkiqgwdgyslstmsc != null) {
         bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(var1, var2, List.of(var3.beilkiqgwdgyslstmsc), var4, 0.5F);
      }
   }

   private int bvvjsfohvxmiundfxqx(com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var1) {
      float var2 = (float)this.bzguvlsjiytjcoznjkd.bhjfvyxsgudcgswdbor();
      return this.bvlasxokvxoreygomgz.bmwcsftxhkayxvxszyk()
         ? bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(this.bpmdpdztfebfpogqsib.bhjfvyxsgudcgswdbor(), 0.0, var2)
         : bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var1.bpvqghyyqcbnbqxnzhb(), var1.bdbvqfgrrnlykvtdejv(), var1.bceshbgawqaxmizvrdy(), var2);
   }

   private int bsxubcxqdnuuobulofm(com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var1) {
      return bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
         var1.bpvqghyyqcbnbqxnzhb(), var1.bdbvqfgrrnlykvtdejv(), var1.bceshbgawqaxmizvrdy(), (float)this.bzguvlsjiytjcoznjkd.bhjfvyxsgudcgswdbor()
      );
   }

   private void benumylyzzmtucdkghr(class_4587 var1, class_4598 var2, bmmkgxmjvlxlvmqsszn.bkctflqpmnptkckehdv var3, int var4, float var5) {
      if (this.bvtdxdhmhnliykupiup.bmwcsftxhkayxvxszyk() || this.bfcadleyerrlpitfxji.bmwcsftxhkayxvxszyk()) {
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1, var2, var3.bzhedgundqngtgmmvkc, var4, var5);
      }

      if (this.btoyaciqslioqnuagcw.bmwcsftxhkayxvxszyk()) {
         bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(var1, var2, var3.bzhedgundqngtgmmvkc, var4, 0.15F);
      }

      if (var3.bxlhfacwwllichqqkuo != null) {
         int var6 = this.bsxubcxqdnuuobulofm(this.bpxtqzaceqmqmasltpx);
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1, var2, new class_238(var3.bxlhfacwwllichqqkuo, var3.bxlhfacwwllichqqkuo).method_1014(0.3), var6, var5);
         bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(var1, var2, List.of(var3.bxlhfacwwllichqqkuo), var6, 0.45F);
      } else if ((this.btwjkskzcgruqmihvua.bmwcsftxhkayxvxszyk() || this.bfcadleyerrlpitfxji.bmwcsftxhkayxvxszyk()) && var3.beilkiqgwdgyslstmsc != null) {
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1, var2, new class_238(var3.beilkiqgwdgyslstmsc, var3.beilkiqgwdgyslstmsc).method_1014(0.2), var4, var5);
         bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(var1, var2, List.of(var3.beilkiqgwdgyslstmsc), var4, 0.4F);
      }
   }

   private void bbyehgruiinagqbsylj() {
      this.boqdqcsleionnxvtguc(false);
   }

   private void boqdqcsleionnxvtguc(boolean var1) {
      long var2 = this.bxlmatrogqhhngijwkl.field_1687.method_75260();
      int var4 = (int)this.bfsgzdushelsdqkjhtm.bhjfvyxsgudcgswdbor();
      boolean var5 = this.bvxdjjcalezsbirfcqr.bmwcsftxhkayxvxszyk() || var1;
      if (this.bnxgtmvjcojjxyaxfza.get() != this.bxlmatrogqhhngijwkl.field_1687
         || this.betdciszzmfsnhohxsl != var2
         || this.beeghqgtioycqfuvlsd != var4
         || this.bxgrciokspfmxaxcmzz != this.bsgdrzwtulygketetgc.bmwcsftxhkayxvxszyk()
         || var5 && !this.bvzpyltlbniurgtupie) {
         this.bnxgtmvjcojjxyaxfza = new WeakReference(this.bxlmatrogqhhngijwkl.field_1687);
         this.betdciszzmfsnhohxsl = var2;
         this.beeghqgtioycqfuvlsd = var4;
         this.bxgrciokspfmxaxcmzz = this.bsgdrzwtulygketetgc.bmwcsftxhkayxvxszyk();
         this.bvzpyltlbniurgtupie = var5;
         this.btxtapdlyutfxxvvkte.clear();
         this.byxmtdlvmfogirhujpr.clear();
         if (this.bsgdrzwtulygketetgc.bmwcsftxhkayxvxszyk()) {
            for (class_1297 var7 : this.bxlmatrogqhhngijwkl.field_1687.method_18112()) {
               if (var7 instanceof class_9236 var8 && var8.method_5805()) {
                  this.byxmtdlvmfogirhujpr.add(this.bkctflqpmnptkckehdv(var8));
               }
            }
         }

         for (class_1297 var12 : this.bxlmatrogqhhngijwkl.field_1687.method_18112()) {
            if (var5 && var12 instanceof class_1684 var13 && var13.method_5805()) {
               class_1297 var9 = var13.method_24921();
               int var10 = var9 == null ? 0 : (var9.method_5667().equals(this.bxlmatrogqhhngijwkl.field_1724.method_5667()) ? 1 : 2);
               this.btxtapdlyutfxxvvkte
                  .add(
                     new bmmkgxmjvlxlvmqsszn.bvvjsfohvxmiundfxqx(
                        var13.method_5628(),
                        var13.method_5667(),
                        this.bkctflqpmnptkckehdv(var13, var9, var4, this.bsgdrzwtulygketetgc.bmwcsftxhkayxvxszyk()),
                        var10
                     )
                  );
            }
         }
      }
   }

   public boolean bwrzdreadtajgjlxwlo() {
      return this.blnkycjhotsdbmeggss()
         && this.bvxdjjcalezsbirfcqr.bmwcsftxhkayxvxszyk()
         && (this.bvtdxdhmhnliykupiup.bmwcsftxhkayxvxszyk() || this.bfcadleyerrlpitfxji.bmwcsftxhkayxvxszyk());
   }

   public List<bmmkgxmjvlxlvmqsszn.benumylyzzmtucdkghr> bvrufdyoxqmgnmxlyam() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.boqdqcsleionnxvtguc(true);
         ArrayList var1 = new ArrayList(this.btxtapdlyutfxxvvkte.size());

         for (bmmkgxmjvlxlvmqsszn.bvvjsfohvxmiundfxqx var3 : this.btxtapdlyutfxxvvkte) {
            if (this.bxlmatrogqhhngijwkl.field_1687.method_8469(var3.entityId) instanceof class_1684 var5
               && var5.method_5805()
               && var5.method_5667().equals(var3.uuid)) {
               class_1297 var6 = var5.method_24921();
               var1.add(
                  new bmmkgxmjvlxlvmqsszn.benumylyzzmtucdkghr(
                     var5.method_5628(),
                     var5.method_5667(),
                     var6 == null ? null : var6.method_5667(),
                     var6 == null ? "Unknown" : var6.method_5477().getString(),
                     List.copyOf(var3.path.bzhedgundqngtgmmvkc),
                     var3.path.beilkiqgwdgyslstmsc,
                     var3.path.bxlhfacwwllichqqkuo,
                     var3.path.bubolcgtgtguejpzdoo,
                     var3.relation
                  )
               );
            }
         }

         return List.copyOf(var1);
      } else {
         this.bnxgtmvjcojjxyaxfza = new WeakReference(null);
         this.betdciszzmfsnhohxsl = Long.MIN_VALUE;
         this.btxtapdlyutfxxvvkte.clear();
         this.byxmtdlvmfogirhujpr.clear();
         return List.of();
      }
   }

   private void benumylyzzmtucdkghr(class_4587 var1, class_4598 var2, float var3) {
      if (this.bvtdxdhmhnliykupiup.bmwcsftxhkayxvxszyk()
         || this.btoyaciqslioqnuagcw.bmwcsftxhkayxvxszyk()
         || this.bfcadleyerrlpitfxji.bmwcsftxhkayxvxszyk()
         || this.btwjkskzcgruqmihvua.bmwcsftxhkayxvxszyk()
         || this.bsgdrzwtulygketetgc.bmwcsftxhkayxvxszyk()) {
         for (bmmkgxmjvlxlvmqsszn.bvvjsfohvxmiundfxqx var5 : this.btxtapdlyutfxxvvkte) {
            class_1297 var6 = this.bxlmatrogqhhngijwkl.field_1687.method_8469(var5.entityId);
            if (var6 instanceof class_1684 && var6.method_5805() && var6.method_5667().equals(var5.uuid)) {
               com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var7 = var5.relation == 1
                  ? this.babmgnxszbawcqwyine
                  : (var5.relation == 2 ? this.bbbqtkypifiaivmxitp : this.bjbhqrkpyswwoorwxjd);
               this.benumylyzzmtucdkghr(var1, var2, var5.path, this.bsxubcxqdnuuobulofm(var7), var3);
            }
         }
      }
   }

   public bmmkgxmjvlxlvmqsszn.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(class_1684 var1, int var2) {
      bmmkgxmjvlxlvmqsszn.bkctflqpmnptkckehdv var3 = this.bkctflqpmnptkckehdv(var1, var1.method_24921(), var2, false);
      return var3.buvmqsdhtzouedjejwe;
   }

   private bmmkgxmjvlxlvmqsszn.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_1684 var1, class_1297 var2, int var3, boolean var4) {
      bmmkgxmjvlxlvmqsszn.bkctflqpmnptkckehdv var5 = new bmmkgxmjvlxlvmqsszn.bkctflqpmnptkckehdv();
      class_243 var6 = var1.method_73189();
      class_243 var7 = var6;
      class_243 var8 = var1.method_18798();
      double var9 = var1.method_56989();
      if (bsnsgoscledcgljnroo(var6) && bsnsgoscledcgljnroo(var8) && Double.isFinite(var9)) {
         var5.bzhedgundqngtgmmvkc.add(var6);
         class_238 var11 = var1.method_5829();
         boolean var12 = ((ProjectileTrajectoryAccessor)var1).bullet$leftOwner();
         boolean var13 = var1.method_5799();

         for (int var14 = 0; var14 < var3; var14++) {
            brdgezmvynkdlztcttg.bkctflqpmnptkckehdv var15 = brdgezmvynkdlztcttg.bkctflqpmnptkckehdv(
               var8.field_1352, var8.field_1351, var8.field_1350, var9, var13
            );
            var8 = new class_243(var15.x(), var15.y(), var15.z());
            class_243 var16 = var7.method_1019(var8);
            if (!bsnsgoscledcgljnroo(var16) || !this.bsxubcxqdnuuobulofm(var7, var16)) {
               break;
            }

            class_238 var17 = var11.method_997(var7.method_1020(var6));
            class_3965 var18 = this.bxlmatrogqhhngijwkl
               .field_1687
               .method_61717(new class_3959(var7, var16, class_3960.field_17558, class_242.field_1348, var1));
            class_243 var19 = var18.method_17783() == class_240.field_1333 ? var16 : var18.method_17784();
            boolean var20 = var12;
            class_3966 var21 = class_1675.method_37226(
               this.bxlmatrogqhhngijwkl.field_1687,
               var1,
               var7,
               var19,
               var17.method_18804(var8).method_1014(1.0),
               var3x -> var3x.method_49108() && (!var4 || !(var3x instanceof class_9236)) && (var2 == null || var20 || !var2.method_5794(var3x)),
               brdgezmvynkdlztcttg.bizixshlkorxgnejxrv(var1.field_6012 + var14 + 1)
            );
            class_243 var22 = var21 == null ? var19 : var21.method_17784();
            class_243 var23 = var4
               ? this.bkctflqpmnptkckehdv(
                  var7, var22, var16, var17, var1.field_6012 + var14 + 1, var14, var1, true, var21 == null && var18.method_17783() == class_240.field_1333
               )
               : null;
            if (var23 != null) {
               var5.bxlhfacwwllichqqkuo = var23;
               var5.bzhedgundqngtgmmvkc.add(var23);
               break;
            }

            if (var21 != null || var18.method_17783() != class_240.field_1333) {
               var5.beilkiqgwdgyslstmsc = var21 != null ? var21.method_17784() : var18.method_17784();
               var5.bubolcgtgtguejpzdoo = var14 + Math.min(1.0, var7.method_1022(var5.beilkiqgwdgyslstmsc) / Math.max(1.0E-9, var8.method_1033()));
               var5.bzhedgundqngtgmmvkc.add(var5.beilkiqgwdgyslstmsc);
               if (var21 == null || !(var21.method_17782() instanceof class_9236)) {
                  var5.buvmqsdhtzouedjejwe = new bmmkgxmjvlxlvmqsszn.bfxqezogxjgsojjjzvw(var7, var14 + 1, List.copyOf(var5.bzhedgundqngtgmmvkc));
               }
               break;
            }

            var7 = var16;
            var5.bzhedgundqngtgmmvkc.add(var16);
            class_238 var24 = var11.method_997(var16.method_1020(var6));
            if (!var12) {
               class_238 var25 = var24.method_18804(var8).method_1014(1.0);
               var12 = var2 == null
                  || var2.method_5668().method_24204().filter(class_1301.field_52443).noneMatch(var1x -> var25.method_994(var1x.method_5829()));
            }

            var13 = this.bvgzgwrclrwtmyyzdmz(var24);
         }

         return var5;
      } else {
         return var5;
      }
   }

   private bmmkgxmjvlxlvmqsszn.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(class_9236 var1) {
      class_243 var2 = var1.method_73189();
      class_243 var3 = var2;
      class_243 var4 = var1.method_18798();
      class_238 var5 = var1.method_5829();
      ArrayList var6 = new ArrayList();
      double var7 = var1.field_51893;
      class_1297 var9 = var1.method_24921();
      boolean var10 = ((ProjectileTrajectoryAccessor)var1).bullet$leftOwner();
      double var11 = var1 instanceof class_9238 ? 6.0 : 2.4F;
      if (bsnsgoscledcgljnroo(var2) && bsnsgoscledcgljnroo(var4) && Double.isFinite(var7)) {
         int var13 = 0;

         while (var13 < (int)this.bfsgzdushelsdqkjhtm.bhjfvyxsgudcgswdbor()) {
            if (Math.floor(var3.field_1351) > this.bxlmatrogqhhngijwkl.field_1687.method_31600() + 30) {
               var6.add(new bmmkgxmjvlxlvmqsszn.bsxubcxqdnuuobulofm(var3, var3, false, var3, var11));
               break;
            }

            if (var9 != null && var9.method_31481()) {
               var6.add(new bmmkgxmjvlxlvmqsszn.bsxubcxqdnuuobulofm(var3, var3, false, null, var11));
               break;
            }

            var4 = var4.method_1019(var4.method_1029().method_1021(var7));
            class_243 var14 = var3.method_1019(var4);
            if (bsnsgoscledcgljnroo(var14) && this.bsxubcxqdnuuobulofm(var3, var14)) {
               class_238 var15 = var5.method_997(var3.method_1020(var2));
               class_3965 var16 = this.bxlmatrogqhhngijwkl
                  .field_1687
                  .method_61717(new class_3959(var3, var14, class_3960.field_17558, class_242.field_1348, var1));
               class_243 var17 = var16.method_17783() == class_240.field_1333 ? var14 : var16.method_17784();
               boolean var18 = var10;
               class_3966 var19 = class_1675.method_37226(
                  this.bxlmatrogqhhngijwkl.field_1687,
                  var1,
                  var3,
                  var17,
                  var15.method_18804(var4).method_1014(1.0),
                  var2x -> var2x.method_49108()
                     && !var2x.field_5960
                     && !(var2x instanceof class_9236)
                     && var2x.method_5864() != class_1299.field_6110
                     && (var9 == null || var18 || !var9.method_5794(var2x)),
                  brdgezmvynkdlztcttg.bizixshlkorxgnejxrv(var1.field_6012 + var13 + 1)
               );
               if (var19 == null && var16.method_17783() == class_240.field_1333) {
                  var6.add(new bmmkgxmjvlxlvmqsszn.bsxubcxqdnuuobulofm(var3, var14, true, null, var11));
                  var3 = var14;
                  if (!var10) {
                     class_238 var23 = var5.method_997(var14.method_1020(var2)).method_18804(var4).method_1014(1.0);
                     var10 = var9 == null
                        || var9.method_5668().method_24204().filter(class_1301.field_52443).noneMatch(var1x -> var23.method_994(var1x.method_5829()));
                  }

                  var13++;
                  continue;
               }

               class_243 var20 = var19 == null ? var16.method_17784() : var19.method_17784();
               class_243 var21 = null;
               if (var19 == null) {
                  class_2350 var22 = var16.method_17780();
                  var21 = var20.method_1031(var22.method_10148() * 0.25, var22.method_10164() * 0.25, var22.method_10165() * 0.25);
               } else if (var19.method_17782().method_56071(var1) == class_9109.field_48347) {
                  var21 = var20;
               }

               var6.add(new bmmkgxmjvlxlvmqsszn.bsxubcxqdnuuobulofm(var3, var20, false, var21, var11));
               break;
            }

            var6.add(new bmmkgxmjvlxlvmqsszn.bsxubcxqdnuuobulofm(var3, var3, false, null, var11));
            break;
         }

         return new bmmkgxmjvlxlvmqsszn.bgwhwihbukxgcmfkmlw(var1.method_5628(), var1.method_5667(), var2, var5, var6);
      } else {
         return new bmmkgxmjvlxlvmqsszn.bgwhwihbukxgcmfkmlw(var1.method_5628(), var1.method_5667(), var2, var5, var6);
      }
   }

   private class_243 bkctflqpmnptkckehdv(
      class_243 var1, class_243 var2, class_243 var3, class_238 var4, int var5, int var6, class_1297 var7, boolean var8, boolean var9
   ) {
      if (!this.bsgdrzwtulygketetgc.bmwcsftxhkayxvxszyk()) {
         return null;
      } else {
         class_243 var10 = null;
         double var11 = Double.POSITIVE_INFINITY;

         for (bmmkgxmjvlxlvmqsszn.bgwhwihbukxgcmfkmlw var14 : this.byxmtdlvmfogirhujpr) {
            class_1297 var15 = this.bxlmatrogqhhngijwkl.field_1687.method_8469(var14.entityId);
            if (var15 instanceof class_9236 && var15.method_5805() && var15.method_5667().equals(var14.uuid) && var6 < var14.frames.size()) {
               bmmkgxmjvlxlvmqsszn.bsxubcxqdnuuobulofm var16 = (bmmkgxmjvlxlvmqsszn.bsxubcxqdnuuobulofm)var14.frames.get(var6);
               bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv var17 = !var15.method_49108()
                  ? bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv.NONE
                  : bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv(
                     biwzzcptwarlwsbpttu(var1),
                     biwzzcptwarlwsbpttu(var2),
                     biwzzcptwarlwsbpttu(var16.before),
                     biwzzcptwarlwsbpttu(var16.after),
                     var5,
                     var16.survivesMove
                  );
               double var18 = brdgezmvynkdlztcttg.bizixshlkorxgnejxrv(var5);
               class_243 var20 = null;
               if (var17 == bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv.PEARL_FIRST || var17 == bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv.BOTH) {
                  var20 = (class_243)var14.box.method_997(var16.before.method_1020(var14.start)).method_1014(var18).method_992(var1, var2).orElse(null);
               }

               if (var17 == bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv.WIND_FIRST || var17 == bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv.BOTH) {
                  class_243 var21 = (class_243)var14.box
                     .method_997(var16.after.method_1020(var14.start))
                     .method_1014(var18)
                     .method_992(var1, var2)
                     .orElse(null);
                  if (var21 != null && (var20 == null || var1.method_1025(var21) < var1.method_1025(var20))) {
                     var20 = var21;
                  }
               }

               if (var16.blast != null && var8) {
                  if (bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv(biwzzcptwarlwsbpttu(var1), biwzzcptwarlwsbpttu(var16.blast), var16.blastRange)
                     && this.bkctflqpmnptkckehdv(var4, var16.blast, var7)) {
                     var20 = var1;
                  } else if (var9
                     && bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv(biwzzcptwarlwsbpttu(var3), biwzzcptwarlwsbpttu(var16.blast), var16.blastRange)
                     && this.bkctflqpmnptkckehdv(var4.method_997(var3.method_1020(var1)), var16.blast, var7)
                     && (var20 == null || var1.method_1025(var3) < var1.method_1025(var20))) {
                     var20 = var3;
                  }
               }

               if (var20 != null && var1.method_1025(var20) < var11) {
                  var10 = var20;
                  var11 = var1.method_1025(var20);
               }
            }
         }

         return var10;
      }
   }

   private boolean bkctflqpmnptkckehdv(class_238 var1, class_243 var2, class_1297 var3) {
      double var4 = 1.0 / ((var1.field_1320 - var1.field_1323) * 2.0 + 1.0);
      double var6 = 1.0 / ((var1.field_1325 - var1.field_1322) * 2.0 + 1.0);
      double var8 = 1.0 / ((var1.field_1324 - var1.field_1321) * 2.0 + 1.0);
      if (Double.isFinite(var4) && Double.isFinite(var6) && Double.isFinite(var8) && !(var4 < 0.1) && !(var6 < 0.1) && !(var8 < 0.1)) {
         double var10 = (1.0 - Math.floor(1.0 / var4) * var4) / 2.0;
         double var12 = (1.0 - Math.floor(1.0 / var8) * var8) / 2.0;

         for (double var14 = 0.0; var14 <= 1.0; var14 += var4) {
            for (double var16 = 0.0; var16 <= 1.0; var16 += var6) {
               for (double var18 = 0.0; var18 <= 1.0; var18 += var8) {
                  class_243 var20 = new class_243(
                     var1.field_1323 + var14 * (var1.field_1320 - var1.field_1323) + var10,
                     var1.field_1322 + var16 * (var1.field_1325 - var1.field_1322),
                     var1.field_1321 + var18 * (var1.field_1324 - var1.field_1321) + var12
                  );
                  if (!this.bsxubcxqdnuuobulofm(var20, var2)) {
                     return true;
                  }

                  if (this.bxlmatrogqhhngijwkl
                        .field_1687
                        .method_17742(new class_3959(var20, var2, class_3960.field_17558, class_242.field_1348, var3))
                        .method_17783()
                     == class_240.field_1333) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private static bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv biwzzcptwarlwsbpttu(class_243 var0) {
      return new bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private boolean bvgzgwrclrwtmyyzdmz(class_238 var1) {
      class_238 var2 = var1.method_1011(0.001);

      for (int var3 = (int)Math.floor(var2.field_1323); var3 <= (int)Math.floor(var2.field_1320); var3++) {
         for (int var4 = (int)Math.floor(var2.field_1322); var4 <= (int)Math.floor(var2.field_1325); var4++) {
            for (int var5 = (int)Math.floor(var2.field_1321); var5 <= (int)Math.floor(var2.field_1324); var5++) {
               class_2338 var6 = new class_2338(var3, var4, var5);
               class_3610 var7 = this.bxlmatrogqhhngijwkl.field_1687.method_8316(var6);
               if (var7.method_15767(class_3486.field_15517) && var4 + var7.method_15763(this.bxlmatrogqhhngijwkl.field_1687, var6) >= var2.field_1322) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private boolean bsxubcxqdnuuobulofm(class_243 var1, class_243 var2) {
      if (!(var1.method_1025(var2) > 4096.0)
         && !(Math.abs(var1.field_1352) > 3.0E7)
         && !(Math.abs(var1.field_1350) > 3.0E7)
         && !(Math.abs(var2.field_1352) > 3.0E7)
         && !(Math.abs(var2.field_1350) > 3.0E7)) {
         int var3 = (int)Math.floor(Math.min(var1.field_1352, var2.field_1352) / 16.0);
         int var4 = (int)Math.floor(Math.max(var1.field_1352, var2.field_1352) / 16.0);
         int var5 = (int)Math.floor(Math.min(var1.field_1350, var2.field_1350) / 16.0);
         int var6 = (int)Math.floor(Math.max(var1.field_1350, var2.field_1350) / 16.0);

         for (int var7 = var3; var7 <= var4; var7++) {
            for (int var8 = var5; var8 <= var6; var8++) {
               if (!this.bxlmatrogqhhngijwkl.field_1687.method_2935().method_12123(var7, var8)) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean bsnsgoscledcgljnroo(class_243 var0) {
      return Double.isFinite(var0.field_1352) && Double.isFinite(var0.field_1351) && Double.isFinite(var0.field_1350);
   }

   private bmmkgxmjvlxlvmqsszn.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_243 var1, class_243 var2, double var3) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, false);
   }

   private bmmkgxmjvlxlvmqsszn.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_243 var1, class_243 var2, double var3, boolean var5) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, var5, 0);
   }

   private bmmkgxmjvlxlvmqsszn.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_243 var1, class_243 var2, double var3, boolean var5, int var6) {
      bmmkgxmjvlxlvmqsszn.bkctflqpmnptkckehdv var7 = new bmmkgxmjvlxlvmqsszn.bkctflqpmnptkckehdv();
      class_243 var8 = var1;
      class_243 var9 = var2;
      var7.bzhedgundqngtgmmvkc.add(var1);
      int var10 = (int)this.bfsgzdushelsdqkjhtm.bhjfvyxsgudcgswdbor();
      if (var6 > 0) {
         var10 = Math.min(var10, var6);
      }

      for (int var11 = 0; var11 < var10; var11++) {
         if (var5) {
            boolean var12 = this.bxlmatrogqhhngijwkl.field_1687.method_8316(class_2338.method_49638(var8)).method_15767(class_3486.field_15517);
            brdgezmvynkdlztcttg.bkctflqpmnptkckehdv var13 = brdgezmvynkdlztcttg.bkctflqpmnptkckehdv(
               var9.field_1352, var9.field_1351, var9.field_1350, var3, var12
            );
            var9 = new class_243(var13.x(), var13.y(), var13.z());
         }

         class_243 var18 = var8.method_1019(var9);
         if (var5 && !this.bsxubcxqdnuuobulofm(var8, var18)) {
            break;
         }

         class_3959 var19 = new class_3959(var8, var18, class_3960.field_17558, class_242.field_1348, this.bxlmatrogqhhngijwkl.field_1724);
         class_3965 var14 = var5 ? this.bxlmatrogqhhngijwkl.field_1687.method_61717(var19) : this.bxlmatrogqhhngijwkl.field_1687.method_17742(var19);
         if (var5) {
            class_243 var15 = var14.method_17783() == class_240.field_1333 ? var18 : var14.method_17784();
            class_238 var16 = new class_238(
               var8.field_1352 - 0.125, var8.field_1351, var8.field_1350 - 0.125, var8.field_1352 + 0.125, var8.field_1351 + 0.25, var8.field_1350 + 0.125
            );
            class_243 var17 = this.bkctflqpmnptkckehdv(
               var8, var15, var18, var16, var11 + 1, var11, this.bxlmatrogqhhngijwkl.field_1724, true, var14.method_17783() == class_240.field_1333
            );
            if (var17 != null) {
               var7.bxlhfacwwllichqqkuo = var17;
               var7.bzhedgundqngtgmmvkc.add(var17);
               break;
            }
         }

         if (var14.method_17783() != class_240.field_1333) {
            var7.beilkiqgwdgyslstmsc = var14.method_17784();
            var7.bzhedgundqngtgmmvkc.add(var7.beilkiqgwdgyslstmsc);
            break;
         }

         var8 = var18;
         var7.bzhedgundqngtgmmvkc.add(var18);
         if (!var5 && var6 == 0) {
            double var20 = this.bxlmatrogqhhngijwkl.field_1687.method_8316(class_2338.method_49638(var18)).method_15767(class_3486.field_15517) ? 0.8 : 0.99;
            var9 = var9.method_1021(var20).method_1023(0.0, var3, 0.0);
         }
      }

      return var7;
   }

   public record benumylyzzmtucdkghr(
      int entityId,
      UUID uuid,
      UUID ownerUuid,
      String ownerName,
      List<class_243> points,
      class_243 impact,
      class_243 windContact,
      double impactTicks,
      int relation
   ) {
   }

   public record bfxqezogxjgsojjjzvw(class_243 destination, int ticks, List<class_243> points) {
      public boolean avoids(class_238 var1, int var2) {
         if (var1 != null && this.points.size() >= 2) {
            for (int var3 = 1; var3 < this.points.size(); var3++) {
               class_238 var4 = var1.method_1014(brdgezmvynkdlztcttg.bizixshlkorxgnejxrv(var2 + var3));
               class_243 var5 = (class_243)this.points.get(var3 - 1);
               class_243 var6 = (class_243)this.points.get(var3);
               if (var4.method_1006(var5) || var4.method_992(var5, var6).isPresent()) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      }
   }

   private record bgwhwihbukxgcmfkmlw(int entityId, UUID uuid, class_243 start, class_238 box, List<bmmkgxmjvlxlvmqsszn.bsxubcxqdnuuobulofm> frames) {
   }

   private static final class bkctflqpmnptkckehdv {
      final List<class_243> bzhedgundqngtgmmvkc = new ArrayList();
      class_243 beilkiqgwdgyslstmsc;
      class_243 bxlhfacwwllichqqkuo;
      bmmkgxmjvlxlvmqsszn.bfxqezogxjgsojjjzvw buvmqsdhtzouedjejwe;
      double bubolcgtgtguejpzdoo;
   }

   private record bsxubcxqdnuuobulofm(class_243 before, class_243 after, boolean survivesMove, class_243 blast, double blastRange) {
   }

   private record bvvjsfohvxmiundfxqx(int entityId, UUID uuid, bmmkgxmjvlxlvmqsszn.bkctflqpmnptkckehdv path, int relation) {
   }
}
