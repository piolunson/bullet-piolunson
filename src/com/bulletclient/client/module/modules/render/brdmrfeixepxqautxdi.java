package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bxrvlhdblkyivcucihw;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1890;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_742;
import net.minecraft.class_9304;
import net.minecraft.class_9848;
import net.minecraft.class_4597.class_4598;

public class brdmrfeixepxqautxdi extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static brdmrfeixepxqautxdi bfzhwqioqorpecghtka;
   private static final Map<UUID, Long> bubkczgwzqbhmjpqiuo = new HashMap();
   private static class_1937 bbkiwnstgiamnoblhbe;
   private static WeakReference<class_1937> buswhylkypzjjpbeatd = new WeakReference(null);
   private static final double buiweseqbvbwrdnrord = 16.0;
   private static final boolean bzdhwkaqfbhyhjzpbpd = false;
   private static final double bvzmfclajurgjgjhkcp = 200.0;
   private static final float bpvajtcouwclzjpurpw = 5.0F;
   private static final float bzjdadleepbabesnvkn = 6.0F;
   private static final float bpdilpsjgwqewyzhlio = 5.0F;
   private static final float bpfqymkfvddhkubosvf = 3.0F;
   private static final float bqkuehbrgadcyisbrwr = 6.0F;
   private static final float betzxatxqmprrtwyvwf = 3.0F;
   private static final float btmnolaqnpuqfjtkdpo = 18.0F;
   private static final float bevmecaisrybxtziinm = 6.0F;
   private static final float bysjsgkjnuhdvrqoxrn = 54.0F;
   private static final int bxylrnngqrxrrhtqmth = -653390316;
   private static final int biqeuigdwyopbeazvgn = 1040187391;
   private static final int bxxsieisladuylmccds = -1088742619;
   private static final int burcohcyhpobvlgyaet = -6607617;
   private static final int byjcxmjvxfrxukgdnjq = -1545217;
   private static final float bdwbjwooabxpvcjfdra = 6.0F;
   private static final float bhkayqeqbmbsduniugx = 16.0F;
   private static final float bntseodifeqeiurlgoi = 4.0F;
   private static final float bbmyeodmumydlonnybj = 4.0F;
   private static final float bnkpzwikbkfbxmaggbm = 8.0F;
   private static final float btypdhzrvbwlxureaat = 8.0F;
   private static final int bsdqexzlicferajerqx = -1;
   private static final class_1304[] bkrikrigopcmbvbkaxg = new class_1304[]{
      class_1304.field_6173, class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166, class_1304.field_6171
   };
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnawyoyqaqmsfdvmihh;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnxyidgpwtdmlqcdjbf;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bigkisfptagclwuadck;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzlikycdfpgfxshdgzg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzrpksaljdqgvdinyll;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfdnhsjkbmelfugszgj;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzmyuykfpxqiuzogdxx;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxovsrqlhsciiwnrpvb;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbmybckllehmtrowdow;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw buggetpspsfixcnfnpo;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bojhwkttrehjqvkblqt;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmcbnkceetquhptkhdl;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bofrpslxiuhvjspjtws;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwbijnsvdraifbunitx;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcakskkzphrhxgivgys;

   public static void bllkcguuenhxypmoyyg(class_1297 var0) {
      if (var0 instanceof class_742 && var0.method_73183() == class_310.method_1551().field_1687) {
         if (buswhylkypzjjpbeatd.get() != var0.method_73183()) {
            bubkczgwzqbhmjpqiuo.clear();
            buswhylkypzjjpbeatd = new WeakReference(var0.method_73183());
         }

         bubkczgwzqbhmjpqiuo.put(var0.method_5667(), System.currentTimeMillis());
      }
   }

   public static long btewvctgzwuxdhjclwb(UUID var0) {
      class_638 var1 = class_310.method_1551().field_1687;
      if (var1 != null && buswhylkypzjjpbeatd.get() == var1) {
         Long var2 = (Long)bubkczgwzqbhmjpqiuo.get(var0);
         return var2 == null ? 0L : var2;
      } else {
         return 0L;
      }
   }

   public brdmrfeixepxqautxdi() {
      super(
         "NameTags",
         "Readable player nametags with HP and distance",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.ESP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bfzhwqioqorpecghtka = this;
      this.bnawyoyqaqmsfdvmihh = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Health", false));
      this.bnxyidgpwtdmlqcdjbf = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Distance", false));
      this.bigkisfptagclwuadck = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("HP Bar", true));
      this.bzlikycdfpgfxshdgzg = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Skin Head", true));
      this.bzrpksaljdqgvdinyll = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Equipment", true));
      this.bfdnhsjkbmelfugszgj = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Enchants", true), this.bzrpksaljdqgvdinyll::bmwcsftxhkayxvxszyk
      );
      this.bzmyuykfpxqiuzogdxx = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Backdrop", true));
      this.bxovsrqlhsciiwnrpvb = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hide Vanilla", true));
      this.bbmybckllehmtrowdow = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Hit", true));
      this.bojhwkttrehjqvkblqt = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true));
      this.bmcbnkceetquhptkhdl = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", 1.0, 0.3, 3.0, false, 0.05));
      this.bofrpslxiuhvjspjtws = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Font Size", 16.0, 8.0, 32.0, true));
      this.bwbijnsvdraifbunitx = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Distance", 128.0, 0.0, 256.0, true));
      this.buggetpspsfixcnfnpo = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Chroma", false));
      this.bcakskkzphrhxgivgys = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Chroma Speed", 1.0, 0.1, 10.0, false, 0.1),
         this.buggetpspsfixcnfnpo::bmwcsftxhkayxvxszyk
      );
   }

   public static brdmrfeixepxqautxdi bhngdqnrfdocvdcxepc() {
      return bfzhwqioqorpecghtka;
   }

   public boolean bobwzwehhhdsnmvhjhg(class_1657 var1) {
      if (this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && var1 != this.bxlmatrogqhhngijwkl.field_1724
         && var1.method_5805()
         && !var1.method_5767()
         && !var1.method_7325()) {
         if (!this.bbmybckllehmtrowdow.bmwcsftxhkayxvxszyk()
            || bbkiwnstgiamnoblhbe == this.bxlmatrogqhhngijwkl.field_1687 && bubkczgwzqbhmjpqiuo.containsKey(var1.method_5667())) {
            class_243 var2 = var1.method_30950(this.bxlmatrogqhhngijwkl.method_61966().method_60637(false));
            double var3 = var1.method_17682();
            double var5 = bgcwxjkavapwgrndxbe.bmhjhibygxraoufyqjg().method_1022(var2.method_1031(0.0, var3 * 0.5, 0.0));
            return (this.bwbijnsvdraifbunitx.bhjfvyxsgudcgswdbor() <= 0.0 || var5 <= this.bwbijnsvdraifbunitx.bhjfvyxsgudcgswdbor())
               && bgcwxjkavapwgrndxbe.brtrqdjaojhkiehriqq(new class_243(var2.field_1352, var2.field_1351 + var3 + 0.45, var2.field_1350), 1.0);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean btaomodwytqnozbssan(class_1657 var1) {
      return this.bxovsrqlhsciiwnrpvb.bmwcsftxhkayxvxszyk()
         && (!this.bbmybckllehmtrowdow.bmwcsftxhkayxvxszyk() || bubkczgwzqbhmjpqiuo.containsKey(var1.method_5667()));
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      this.bkctflqpmnptkckehdv(var1, false);
      this.bkctflqpmnptkckehdv(var1, true);
   }

   private void bkctflqpmnptkckehdv(WorldRenderContext var1, boolean var2) {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bojhwkttrehjqvkblqt.bmwcsftxhkayxvxszyk());
         class_4587 var3 = var1.matrices();
         class_4598 var4 = (class_4598)var1.consumers();
         class_11659 var5 = var1.commandQueue();
         float var6 = this.bxlmatrogqhhngijwkl.method_61966().method_60637(false);
         class_243 var7 = bgcwxjkavapwgrndxbe.bmhjhibygxraoufyqjg();
         double var8 = this.bwbijnsvdraifbunitx.bhjfvyxsgudcgswdbor();
         double var10 = this.bmcbnkceetquhptkhdl.bhjfvyxsgudcgswdbor();
         float var12 = (float)this.bofrpslxiuhvjspjtws.bhjfvyxsgudcgswdbor();
         Object var13 = null;
         class_327 var14 = (class_327)(var13 != null ? var13 : this.bxlmatrogqhhngijwkl.field_1772);
         float var15 = var13 != null ? bxrvlhdblkyivcucihw.brdmrfeixepxqautxdi(var12, 0.0F) : 0.0F;
         class_327 var16 = var13 != null
            ? bxrvlhdblkyivcucihw.bkctflqpmnptkckehdv(8.0F, this.bxlmatrogqhhngijwkl.field_1772)
            : this.bxlmatrogqhhngijwkl.field_1772;
         float var17 = var13 != null ? bxrvlhdblkyivcucihw.brdmrfeixepxqautxdi(8.0F, 0.0F) : 0.0F;
         float var18 = var13 != null ? bxrvlhdblkyivcucihw.bxxahpbipmllcftmlok(var12) : 9.0F;
         double var19 = 16.0 * (var13 != null ? Math.max(1.0F, var12) / 9.0 : 1.0);
         if (bbkiwnstgiamnoblhbe != this.bxlmatrogqhhngijwkl.field_1687) {
            bbkiwnstgiamnoblhbe = this.bxlmatrogqhhngijwkl.field_1687;
            if (buswhylkypzjjpbeatd.get() != this.bxlmatrogqhhngijwkl.field_1687) {
               bubkczgwzqbhmjpqiuo.clear();
               buswhylkypzjjpbeatd = new WeakReference(this.bxlmatrogqhhngijwkl.field_1687);
            }
         }

         boolean var21 = this.bbmybckllehmtrowdow.bmwcsftxhkayxvxszyk();
         ArrayList var22 = new ArrayList();

         for (class_742 var24 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
            if (var24 != this.bxlmatrogqhhngijwkl.field_1724
               && var24.method_5805()
               && !var24.method_7325()
               && !var24.method_5767()
               && (!var21 || bubkczgwzqbhmjpqiuo.containsKey(var24.method_5667()))) {
               var22.add(var24);
            }
         }

         var22.sort(Comparator.comparingDouble(var2x -> -var7.method_1025(var2x.method_5836(var6))));
         class_243 var74 = null;
         int var75 = 0;
         int var25 = 0;

         for (class_742 var27 : var22) {
            class_243 var28 = var27.method_30950(var6);
            float var29 = var27.method_17682();
            class_243 var30 = new class_243(var28.field_1352, var28.field_1351 + var29 + 0.45, var28.field_1350);
            double var31 = var7.method_1022(var28.method_1031(0.0, var29 / 2.0F, 0.0));
            if ((!(var8 > 0.0) || !(var31 > var8)) && bgcwxjkavapwgrndxbe.brtrqdjaojhkiehriqq(var30, 1.0)) {
               if (var74 != null && var74.method_1025(var30) < 1.0) {
                  var75 = Math.min(8, var75 + 1);
               } else {
                  var75 = 0;
               }

               var74 = var30;
               if (var75 > 0) {
                  class_243 var33 = var7.method_1020(var30).method_1029();
                  var30 = var30.method_1019(var33.method_1021(0.01 * var75));
               }

               double var76 = Math.min(var7.method_1022(var30), 200.0);
               float var35 = (float)(var10 * var76 / var19);
               float var36 = var27.method_6032() + var27.method_6067();
               float var37 = Math.max(0.0F, Math.min(1.0F, var36 / Math.max(1.0F, var27.method_6063())));
               int var38 = bvdpwmeksstpuskuqac(var37);
               class_2561 var39 = var27.method_5476();
               String var40 = var39.getString();
               if (var40.isBlank()) {
                  var40 = var27.method_5477().getString();
               }

               String var41 = "";
               if (this.bnawyoyqaqmsfdvmihh.bmwcsftxhkayxvxszyk()) {
                  var41 = "  " + (int)Math.ceil(var36) + " HP";
               }

               if (this.bnxyidgpwtdmlqcdjbf.bmwcsftxhkayxvxszyk()) {
                  var41 = var41 + "  " + (int)var31 + "m";
               }

               String var42 = "";
               if (this.bnawyoyqaqmsfdvmihh.bmwcsftxhkayxvxszyk()) {
                  var42 = "  000 HP";
               }

               if (this.bnxyidgpwtdmlqcdjbf.bmwcsftxhkayxvxszyk()) {
                  var42 = var42 + "  000m";
               }

               float var43 = bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var14, var40);
               float var44 = var42.isEmpty() ? 0.0F : bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var14, var42);
               float var45 = var41.isEmpty() ? 0.0F : bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var14, var41);
               com.bulletclient.client.module.modules.combat.bzmjafghqhyoewxwcdt var46 = com.bulletclient.client.module.modules.combat.bzmjafghqhyoewxwcdt.byjpjojnwwxvkuqvqhp();
               int var47 = var46 != null && var46.bwkuqlxrhasilazeeka() ? var46.bimobfjadcpavqmkrgb(var27) : 0;
               String var48 = var47 > 0 ? "×" + var47 : "";
               float var50 = var48.isEmpty() ? 0.0F : var18 + 2.0F + bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var14, var48);
               float var51 = var48.isEmpty() ? 0.0F : 3.0F + var18;
               int var52 = this.buggetpspsfixcnfnpo.bmwcsftxhkayxvxszyk()
                  ? bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                     bzjtgsqmhfsoakmwffy(var27.method_5667().hashCode()), this.bcakskkzphrhxgivgys.bhjfvyxsgudcgswdbor(), 0.75F, 1.0F, 1.0F
                  )
                  : -1;
               boolean var53 = this.bzlikycdfpgfxshdgzg.bmwcsftxhkayxvxszyk();
               boolean var54 = this.bigkisfptagclwuadck.bmwcsftxhkayxvxszyk();
               float var55 = Math.max(Math.max(54.0F, var43 + var44), var50);
               float var56 = Math.max(var53 ? 18.0F : 0.0F, var18 + (var54 ? 9.0F : 0.0F) + var51);
               float var57 = 6.0F + (var53 ? 24.0F : 0.0F);
               float var58 = -var55 * 0.5F;
               float var59 = var58 - var57;
               float var60 = -var59;
               float var61 = -5.0F;
               float var62 = var61 - (var56 + 10.0F);
               float var63 = var59 + 6.0F;
               float var64 = var18 + (var54 ? 9.0F : 0.0F) + var51;
               float var65 = var62 + 5.0F + (var56 - var64) * 0.5F;
               float var66 = var65 + (var13 != null ? var15 : 0.0F);
               float var67 = var58 + (var55 - var43 - var44) * 0.5F;
               float var68 = var58 + (var55 - var50) * 0.5F;
               float var69 = var65 + var18 + (var54 ? 9.0F : 0.0F) + 3.0F;
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var3, var30, var35);
               if (!var2 && this.bzmyuykfpxqiuzogdxx.bmwcsftxhkayxvxszyk()) {
                  bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var3, var4, var59, var62, var60, var61, 6.0F, -653390316);
                  bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var3, var4, var59, var62, var60, var61, 1.0F, 6.0F, 1040187391);
               }

               if (!var2 && var54) {
                  float var70 = var65 + var18 + 3.0F;
                  float var71 = var70 + 6.0F;
                  bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var3, var4, var58, var70, var58 + var55, var71, 3.0F, -1088742619);
                  float var72 = var55 * var37;
                  if (var72 > 0.5F) {
                     int var73 = bfxqezogxjgsojjjzvw(-6607617, -1545217, var37);
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var3, var4, var58, var70, var58 + var72, var71, Math.min(3.0F, var72 * 0.5F), -6607617, var73);
                  }
               }

               if (!var2) {
                  bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var4);
                  if (var53) {
                     float var77 = var62 + 5.0F + (var56 - 18.0F) * 0.5F;
                     bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var3, var4, var27, var63, var77, 18.0F, -1);
                  }
               } else {
                  bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var3, var4, var14, var40, var67, var66, var52);
                  if (!var48.isEmpty()) {
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var3, var4, var14, var48, var68 + var18 + 2.0F, var69 + var15, -10390);
                  }

                  if (!var41.isEmpty()) {
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var3, var4, var14, var41, var67 + var43 + (var44 - var45), var66, var38);
                  }
               }

               if (!var2 && !var48.isEmpty()) {
                  bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var3, var5, new class_1799(class_1802.field_8288), var27, var68, var69, var18);
               }

               if (!var2 && this.bzrpksaljdqgvdinyll.bmwcsftxhkayxvxszyk()) {
                  this.bkctflqpmnptkckehdv(var3, var4, var5, var27, var62, var16, var17);
               }

               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var3);
               var25++;
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_4587 var1, class_4598 var2, class_11659 var3, class_742 var4, float var5, class_327 var6, float var7) {
      ArrayList var8 = new ArrayList(bkrikrigopcmbvbkaxg.length);

      for (class_1304 var12 : bkrikrigopcmbvbkaxg) {
         class_1799 var13 = var4.method_6118(var12);
         if (!var13.method_7960()) {
            var8.add(var13);
         }
      }

      if (!var8.isEmpty()) {
         float var19 = var8.size() * 16.0F + (var8.size() - 1) * 4.0F;
         float var20 = var5 - 4.0F - 16.0F;
         float var21 = -var19 * 0.5F;

         for (class_1799 var23 : var8) {
            bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1, var3, var23, var4, var21, var20, 16.0F);
            if (this.bfdnhsjkbmelfugszgj.bmwcsftxhkayxvxszyk()) {
               List var14 = bzymntlblsnqldtneim(var23);
               float var15 = var21 + 8.0F;

               for (int var16 = 0; var16 < var14.size(); var16++) {
                  String var17 = (String)var14.get(var16);
                  float var18 = var20 - 8.0F * (var16 + 1) + var7;
                  bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                     var1, var2, var6, var17, var15 - bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var6, var17) * 0.5F, var18, -1
                  );
               }
            }

            var21 += 20.0F;
         }
      }
   }

   private static List<String> bzymntlblsnqldtneim(class_1799 var0) {
      class_9304 var1 = class_1890.method_57532(var0);
      if (var1.method_57543()) {
         return List.of();
      } else {
         ArrayList var2 = new ArrayList(var1.method_57541());

         for (Entry var4 : var1.method_57539()) {
            String var5 = ((class_6880)var4.getKey()).method_55840();
            String var6 = var5.substring(var5.indexOf(58) + 1);
            if (!var6.isEmpty()) {
               var2.add("" + Character.toUpperCase(var6.charAt(0)) + var4.getIntValue());
            }
         }

         return var2;
      }
   }

   private static double bzjtgsqmhfsoakmwffy(int var0) {
      return Math.floorMod(var0, 12) * 15.0;
   }

   private static int bfxqezogxjgsojjjzvw(int var0, int var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var2));
      return class_9848.method_61324(
         (int)(class_9848.method_61320(var0) + (class_9848.method_61320(var1) - class_9848.method_61320(var0)) * var3),
         (int)(class_9848.method_61327(var0) + (class_9848.method_61327(var1) - class_9848.method_61327(var0)) * var3),
         (int)(class_9848.method_61329(var0) + (class_9848.method_61329(var1) - class_9848.method_61329(var0)) * var3),
         (int)(class_9848.method_61331(var0) + (class_9848.method_61331(var1) - class_9848.method_61331(var0)) * var3)
      );
   }

   private static int bvdpwmeksstpuskuqac(float var0) {
      if (var0 <= 0.33F) {
         return class_9848.method_61324(255, 235, 64, 52);
      } else {
         return var0 <= 0.66F ? class_9848.method_61324(255, 235, 172, 52) : class_9848.method_61324(255, 96, 214, 102);
      }
   }
}
