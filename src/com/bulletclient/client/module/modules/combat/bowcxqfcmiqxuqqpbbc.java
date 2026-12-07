package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bcvjlemkkbiiycfguep;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bkhrarxwflnakigjrqi;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_7833;
import net.minecraft.class_8111;
import net.minecraft.class_8143;

public final class bowcxqfcmiqxuqqpbbc extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bowcxqfcmiqxuqqpbbc btxguyleimvwxaedunv;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmonvhrxhwpwkequbap = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Last Hit Holo", true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bvjsxhkpluftkkbutiz = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
         "Last Hit Mode", "2 Seconds", "1 Second", "2 Seconds", "3 Seconds", "5 Seconds", "10 Seconds", "Until Next Hit"
      )
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bgfuvweeblrbtunjsnu = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Style", "Silhouette", "Silhouette", "Outline", "Box")
   );
   public static final String bsznqkpaitiibfrphjt = "holo_color_mode";
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bqvccexelrcubvofkdf = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
         "Color", "Theme", new String[]{"Theme", "Gold", "Cyan", "Red", "Violet", "White"}, "holo_color_mode"
      )
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcureioqozoclhshqzh = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fill Opacity", 45.0, 0.0, 100.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsqmubiszkclxkyjfzy = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Outline Opacity", 86.0, 0.0, 100.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bedokliuacxdvmiafjv = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Line Width", 1.2, 0.5, 4.0, false, 0.1)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpfnrzccmvsmyisvlcc = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ground Ring", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdqkywrfjwjfpcefuki = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Fade Out", true)
   );
   private Object bhlirdpwiycwfdxdtar;
   private Object brtrqdjaojhkiehriqq;
   private bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv bkfdahrdplrmgfkndry;
   private static final class_238[] basoihkwptryxoszlkv = new class_238[]{new class_238(-0.3, 0.0, -0.3, 0.3, 1.8, 0.3)};
   private static final class_238[] birqkdxmdcrmeumeazn = new class_238[]{
      new class_238(-0.25, 1.3, -0.25, 0.25, 1.8, 0.25),
      new class_238(-0.25, 0.7, -0.125, 0.25, 1.3, 0.125),
      new class_238(-0.5, 0.7, -0.125, -0.25, 1.3, 0.125),
      new class_238(0.25, 0.7, -0.125, 0.5, 1.3, 0.125),
      new class_238(-0.25, 0.0, -0.125, 0.0, 0.7, 0.125),
      new class_238(0.0, 0.0, -0.125, 0.25, 0.7, 0.125)
   };

   public bowcxqfcmiqxuqqpbbc() {
      super(
         "HitHolo",
         "Customize a hologram of your last confirmed melee hit",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      btxguyleimvwxaedunv = this;
      this.bcureioqozoclhshqzh.benumylyzzmtucdkghr(() -> !this.bgfuvweeblrbtunjsnu.bzasaihdbjxonxhsoky("Outline"));
      this.bdqkywrfjwjfpcefuki.benumylyzzmtucdkghr(() -> !this.bvjsxhkpluftkkbutiz.bzasaihdbjxonxhsoky("Until Next Hit"));
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bupjcdexpmkvgzzrtxp();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bupjcdexpmkvgzzrtxp();
   }

   private void bupjcdexpmkvgzzrtxp() {
      this.bhlirdpwiycwfdxdtar = this.brtrqdjaojhkiehriqq = null;
      this.bkfdahrdplrmgfkndry = null;
   }

   private boolean bdtsnufgzuzaqvxivlt() {
      if (this.brtrqdjaojhkiehriqq != this.bxlmatrogqhhngijwkl.field_1724 || this.bhlirdpwiycwfdxdtar != this.bxlmatrogqhhngijwkl.field_1687) {
         this.bupjcdexpmkvgzzrtxp();
         this.brtrqdjaojhkiehriqq = this.bxlmatrogqhhngijwkl.field_1724;
         this.bhlirdpwiycwfdxdtar = this.bxlmatrogqhhngijwkl.field_1687;
      }

      return this.brtrqdjaojhkiehriqq != null && this.bhlirdpwiycwfdxdtar != null;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bdtsnufgzuzaqvxivlt();
   }

   public static void benumylyzzmtucdkghr(class_8143 var0) {
      bowcxqfcmiqxuqqpbbc var1 = btxguyleimvwxaedunv;
      if (var1 != null
         && var1.blnkycjhotsdbmeggss()
         && var1.bdtsnufgzuzaqvxivlt()
         && var0.comp_1269() == var1.bxlmatrogqhhngijwkl.field_1724.method_5628()
         && (var0.comp_1268().method_40225(class_8111.field_42320) || var0.comp_1268().method_40225(class_8111.field_52431))
         && var1.bxlmatrogqhhngijwkl.field_1687.method_8469(var0.comp_1267()) instanceof class_1657 var2
         && var2 != var1.bxlmatrogqhhngijwkl.field_1724
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var2)) {
         var1.bkfdahrdplrmgfkndry = new bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv(
            bkhrarxwflnakigjrqi.boaaprbgylwfknkioeb(var2), var2.method_36454(), var2.method_36455(), var2.method_6128(), var2.method_18276(), System.nanoTime()
         );
      }
   }

   private long bvtwpkdyzlsmykxocvh() {
      String var1 = this.bvjsxhkpluftkkbutiz.bftnhtyrririhlmzfns();

      return switch (var1) {
         case "1 Second" -> 1000000000L;
         case "2 Seconds" -> 2000000000L;
         case "3 Seconds" -> 3000000000L;
         case "5 Seconds" -> 5000000000L;
         case "10 Seconds" -> 10000000000L;
         default -> 0L;
      };
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bdtsnufgzuzaqvxivlt() && this.bmonvhrxhwpwkequbap.bmwcsftxhkayxvxszyk() && this.bkfdahrdplrmgfkndry != null) {
         bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv var2 = this.bkfdahrdplrmgfkndry;
         long var3 = System.nanoTime();
         long var5 = this.bvtwpkdyzlsmykxocvh();
         if (bcvjlemkkbiiycfguep.bsxubcxqdnuuobulofm(var3, var2.at, var5)
            && bgcwxjkavapwgrndxbe.brtrqdjaojhkiehriqq(var2.position.method_1031(0.0, 0.9, 0.0), 2.5)) {
            double var7 = this.bdqkywrfjwjfpcefuki.bmwcsftxhkayxvxszyk() && var5 > 0L
               ? Math.min(1.0, Math.max(0.0, (var5 - (var3 - var2.at)) / (var5 * 0.25)))
               : 1.0;
            String var10 = this.bqvccexelrcubvofkdf.bftnhtyrririhlmzfns();

            int var9 = switch (var10) {
               case "Theme" -> bxlrbwggitbjmynjyzm.accent() & 16777215;
               case "Cyan" -> 6547199;
               case "Red" -> 16737148;
               case "Violet" -> 12487935;
               case "White" -> 15856629;
               default -> 16771402;
            };
            int var24 = bkctflqpmnptkckehdv(var9, this.bcureioqozoclhshqzh.bhjfvyxsgudcgswdbor() * var7);
            int var25 = bkctflqpmnptkckehdv(var9, this.bsqmubiszkclxkyjfzy.bhjfvyxsgudcgswdbor() * var7);
            class_4587 var12 = var1.matrices();
            class_4597 var13 = var1.consumers();
            if (var12 != null && var13 != null) {
               class_243 var14 = var2.position.method_1020(bgcwxjkavapwgrndxbe.bmhjhibygxraoufyqjg());
               var12.method_22903();

               try {
                  var12.method_22904(var14.field_1352, var14.field_1351, var14.field_1350);
                  var12.method_22907(class_7833.field_40716.rotationDegrees(-var2.yaw));
                  if (var2.gliding) {
                     var12.method_22904(0.0, 0.3, 0.0);
                     var12.method_22907(class_7833.field_40714.rotationDegrees(90.0F + var2.pitch));
                  } else if (var2.crouching) {
                     var12.method_22905(1.0F, 0.83F, 1.0F);
                  }

                  var12.method_22904(-var14.field_1352, -var14.field_1351, -var14.field_1350);
                  class_238[] var15 = this.bgfuvweeblrbtunjsnu.bzasaihdbjxonxhsoky("Box") ? basoihkwptryxoszlkv : birqkdxmdcrmeumeazn;

                  for (class_238 var19 : var15) {
                     class_238 var20 = var19.method_997(var2.position);
                     if (!this.bgfuvweeblrbtunjsnu.bzasaihdbjxonxhsoky("Outline") && var24 >>> 24 > 0) {
                        bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var12, var13, var20, var24);
                     }

                     if (var25 >>> 24 > 0) {
                        bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var12, var13, var20, var25, (float)this.bedokliuacxdvmiafjv.bhjfvyxsgudcgswdbor());
                     }
                  }
               } finally {
                  var12.method_22909();
               }

               if (this.bpfnrzccmvsmyisvlcc.bmwcsftxhkayxvxszyk() && var25 >>> 24 > 0) {
                  bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                     var12, var13, var2.position.method_1031(0.0, 0.02, 0.0), 0.45, var25, (float)this.bedokliuacxdvmiafjv.bhjfvyxsgudcgswdbor(), 32
                  );
               }
            }
         }
      }
   }

   private static int bkctflqpmnptkckehdv(int var0, double var1) {
      return (int)Math.round(Math.max(0.0, Math.min(100.0, var1)) * 2.55) << 24 | var0;
   }

   private record bkctflqpmnptkckehdv(class_243 position, float yaw, float pitch, boolean gliding, boolean crouching, long at) {
   }
}
