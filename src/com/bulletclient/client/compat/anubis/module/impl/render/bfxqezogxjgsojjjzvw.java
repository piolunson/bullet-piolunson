package com.bulletclient.client.compat.anubis.module.impl.render;

import com.bulletclient.client.compat.anubis.event.impl.bdyoawrbljahdmcyqqi;
import com.bulletclient.client.compat.anubis.gui.bhxqotgssmnhsolyerz;
import com.bulletclient.client.compat.anubis.gui.bzkstwxwvmfnbzwwxya;
import com.bulletclient.client.compat.anubis.mixin.AccessorSpawnerNametagsBaseSpawner;
import com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.LongPredicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_12180;
import net.minecraft.class_1299;
import net.minecraft.class_1952;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2636;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_638;

@Environment(EnvType.CLIENT)
public final class bfxqezogxjgsojjjzvw
   extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv
   implements com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv,
   com.bulletclient.client.compat.anubis.module.benumylyzzmtucdkghr {
   private static final int brifsejzijfvphmqmrw = 48;
   private static final int boulvkgndwoncbxgemx = 64;
   private static final float brjupmtfpudffstwklw = 1.5F;
   private static final float bxjtyxdcnwcamizzgls = 0.8F;
   private static final float brsebncddcrwucluazt = 0.4F;
   private static final double bohsiphwieilwmkdmyu = 1.2;
   private static final double bnqmigfmvvhqcdajlfe = 0.125;
   private static final String bcfsoxsfpdjoiipgiyi = "  ·  ";
   private final bvgzgwrclrwtmyyzdmz belcsrcukharqegblub = this.bkctflqpmnptkckehdv(
      "range", new bvgzgwrclrwtmyyzdmz("Range", 64.0F, 8.0F, 256.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bapdfkjhvuxglpzjdfj = this.bkctflqpmnptkckehdv(
      "activation-radius", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Activation Radius", true)
   );
   private final LongOpenHashSet bgatwbmvxecocnlgwed = new LongOpenHashSet();

   public bfxqezogxjgsojjjzvw() {
      super(
         "spawner-nametags",
         "Spawner Nametags",
         "Shows each spawner's mob and activation range over the block.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bbztbqkxiecxvuoigeg
      );
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bgatwbmvxecocnlgwed.clear();
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this);
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.benumylyzzmtucdkghr(this);
      this.bgatwbmvxecocnlgwed.clear();
   }

   public static String bkctflqpmnptkckehdv(class_2636 var0) {
      class_1952 var1 = ((AccessorSpawnerNametagsBaseSpawner)var0.method_11390()).anubis$spawnerNametagsNextSpawnData();
      if (var1 == null) {
         return null;
      } else {
         String var2 = var1.comp_64().method_68564("id", "");
         return var2.isEmpty() ? null : (String)class_1299.method_5898(var2).map(var0x -> var0x.method_5897().getString()).orElse(null);
      }
   }

   public static int benumylyzzmtucdkghr(class_2636 var0) {
      return ((AccessorSpawnerNametagsBaseSpawner)var0.method_11390()).anubis$spawnerNametagsRequiredPlayerRange();
   }

   @Override
   public boolean bkctflqpmnptkckehdv(class_2680 var1) {
      return var1.method_27852(class_2246.field_10260);
   }

   @Override
   public void bkctflqpmnptkckehdv(long var1, class_2680 var3) {
      this.bgatwbmvxecocnlgwed.add(var1);
   }

   @Override
   public void brtrqdjaojhkiehriqq(long var1) {
      this.bgatwbmvxecocnlgwed.remove(var1);
   }

   @Override
   public void bobwzwehhhdsnmvhjhg() {
      this.bgatwbmvxecocnlgwed.clear();
   }

   @Override
   public void benumylyzzmtucdkghr(long var1, LongPredicate var3) {
      LongIterator var4 = this.bgatwbmvxecocnlgwed.iterator();

      while (var4.hasNext()) {
         long var5 = var4.nextLong();
         if (btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(class_2338.method_10061(var5) >> 4, class_2338.method_10083(var5) >> 4) == var1 && !var3.test(var5)) {
            var4.remove();
         }
      }
   }

   private List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> befdkyxdvwlsgqbwruu(class_310 var1) {
      ArrayList var2 = new ArrayList();
      if (!this.bgatwbmvxecocnlgwed.isEmpty() && var1.field_1687 != null && var1.field_1724 != null) {
         class_638 var3 = var1.field_1687;
         class_243 var4 = var1.field_1724.method_73189();
         double var5 = this.belcsrcukharqegblub.bxnuxyapljbjsoudumb();
         LongIterator var7 = this.bgatwbmvxecocnlgwed.iterator();

         while (var7.hasNext()) {
            class_2338 var9 = class_2338.method_10092(var7.nextLong());
            double var10 = var4.method_1028(var9.method_10263() + 0.5, var9.method_10264() + 0.5, var9.method_10260() + 0.5);
            class_2586 var8;
            if (!(var10 > var5 * var5) && (var8 = var3.method_8321(var9)) instanceof class_2636) {
               class_2636 var12 = (class_2636)var8;
               int var13 = benumylyzzmtucdkghr(var12);
               boolean var14 = var13 < 0 || var10 < (double)var13 * var13;
               var2.add(new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var9, Math.sqrt(var10), bkctflqpmnptkckehdv(var12), var13, var14));
            }
         }

         var2.sort(Comparator.comparingDouble(bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv::distance));
         return (List<bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv>)(var2.size() > 48 ? var2.subList(0, 48) : var2);
      } else {
         return var2;
      }
   }

   private float bgwhwihbukxgcmfkmlw(double var1) {
      double var3 = this.belcsrcukharqegblub.bxnuxyapljbjsoudumb();
      return (float)Math.max(0.0, Math.min(1.0, (var3 - var1) / (var3 * 0.125)));
   }

   @Override
   public boolean bbcnwnsagshdshpfueg() {
      return this.blnkycjhotsdbmeggss() && !this.bgatwbmvxecocnlgwed.isEmpty();
   }

   @Override
   public void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.support.benumylyzzmtucdkghr var1, float var2, float var3) {
      class_310 var4 = class_310.method_1551();
      if (!var4.field_1690.field_1842) {
         List var5 = this.befdkyxdvwlsgqbwruu(var4);
         int var6 = bhxqotgssmnhsolyerz.bvkwmhzeisgjkjysjrl();

         for (int var7 = var5.size() - 1; var7 >= 0; var7--) {
            bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var10 = (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv)var5.get(var7);
            float[] var11 = bkctflqpmnptkckehdv(var4, var10.pos(), var2, var3);
            if (var11 != null) {
               String var12 = var10.mob() == null ? "Spawner" : var10.mob() + " Spawner";
               String var13 = Math.round(var10.distance()) + "m";
               int[] var8;
               String[] var9;
               if (this.bapdfkjhvuxglpzjdfj.bmwcsftxhkayxvxszyk() && var10.range() > 0) {
                  var9 = new String[]{var13, "  ·  ", var10.range() + "m range"};
                  var8 = new int[]{-1315861, -1315861, var10.inside() ? var6 : -1315861};
               } else {
                  var9 = new String[]{var13};
                  var8 = new int[]{-1315861};
               }

               bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(var1, var11[0], var11[1], var12, var9, var8, this.bgwhwihbukxgcmfkmlw(var10.distance()));
            }
         }
      }
   }

   public static float[] bkctflqpmnptkckehdv(class_310 var0, class_2338 var1, float var2, float var3) {
      float[] var4 = bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(
         var0, new class_243(var1.method_10263() + 0.5, var1.method_10264() + 1.2, var1.method_10260() + 0.5), var2, var3
      );
      if (var4 == null) {
         return null;
      } else {
         for (int var5 = 0; var5 < 4; var5++) {
            float[] var6 = bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(
               var0, new class_243(var1.method_10263() + (var5 & 1), var1.method_10264() + 1.0, var1.method_10260() + (var5 >> 1)), var2, var3
            );
            if (var6 != null) {
               var4[1] = Math.min(var4[1], var6[1]);
            }
         }

         return var4;
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onRender3D(bdyoawrbljahdmcyqqi var1) {
      if (this.bapdfkjhvuxglpzjdfj.bmwcsftxhkayxvxszyk()) {
         class_310 var2 = class_310.method_1551();
         List var3 = this.befdkyxdvwlsgqbwruu(var2);
         if (!var3.isEmpty()) {
            int var4 = com.bulletclient.client.compat.anubis.gui.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm(bhxqotgssmnhsolyerz.bvkwmhzeisgjkjysjrl()) & 16777215;

            for (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var6 : var3) {
               int var8;
               if (var6.range() > 0
                  && (var8 = Math.round((var6.inside() ? 0.8F : 0.4F) * this.bgwhwihbukxgcmfkmlw(var6.distance()) * 255.0F) << 24 | var4) >>> 24 >= 4) {
                  bkctflqpmnptkckehdv(class_243.method_24953(var6.pos()), (double)var6.range(), var8);
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_243 var0, double var1, int var3) {
      class_243 var4 = null;

      for (int var5 = 0; var5 <= 64; var5++) {
         double var6 = (Math.PI * 2) * var5 / 64.0;
         class_243 var8 = var0.method_1031(Math.cos(var6) * var1, 0.0, Math.sin(var6) * var1);
         if (var4 != null) {
            class_12180.method_75546(var4, var8, var3, 1.5F).method_75533();
         }

         var4 = var8;
      }
   }

   @Environment(EnvType.CLIENT)
   private record bkctflqpmnptkckehdv(class_2338 pos, double distance, String mob, int range, boolean inside) {
   }
}
