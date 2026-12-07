package com.bulletclient.client.compat.anubis.module.impl.render;

import com.bulletclient.client.compat.anubis.event.impl.bdyoawrbljahdmcyqqi;
import com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2331;
import net.minecraft.class_2336;
import net.minecraft.class_2338;
import net.minecraft.class_2363;
import net.minecraft.class_2377;
import net.minecraft.class_2480;
import net.minecraft.class_2487;
import net.minecraft.class_2496;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_2596;
import net.minecraft.class_2622;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2672;
import net.minecraft.class_2678;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3708;
import net.minecraft.class_5321;
import net.minecraft.class_638;
import net.minecraft.class_7923;
import net.minecraft.class_6603.class_6605;

@Environment(EnvType.CLIENT)
public final class bsxubcxqdnuuobulofm extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private final com.bulletclient.client.compat.anubis.esp.bfxqezogxjgsojjjzvw bmsaahsbezanwrqkofp = new com.bulletclient.client.compat.anubis.esp.bfxqezogxjgsojjjzvw(
      (var1, var2) -> (S)this.bkctflqpmnptkckehdv(var1, var2), "Outline", 0.25F, 256.0F
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bhczedlmkgkevqmefeu = this.bkctflqpmnptkckehdv(
      "tracers", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Tracers", false)
   );
   private final bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv baovtbzsecfmlrgrgcm = new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
      "Chest", true, -6530304, "chests", "chest-color", "chest-tracers", "chest-tracer-color"
   );
   private final bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bwpyyldnppshkyshxko = new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
      "Ender Chest", true, -9109249, "ender-chests", "ender-chest-color", "ender-chest-tracers", "ender-chest-tracer-color"
   );
   private final bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bkicxhicjpqbhoxdrxf = new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
      "Shulker Box", true, -7995234, "shulker-boxes", "shulker-box-color", "shulker-tracers", "shulker-tracer-color"
   );
   private final bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bksnfhlgmeeedglocrw = new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
      "Spawner", true, -7700826, "spawners", "spawner-color", "spawner-tracers", "spawner-tracer-color"
   );
   private final bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bypothxftuinbqebmvp = new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
      "Furnace", false, -10197916, "furnaces", "furnace-color", "furnace-tracers", "furnace-tracer-color"
   );
   private final bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bnbqfcpktwqdkzhybea = new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
      "Barrel", true, -10204366, "barrels", "barrel-color", "barrel-tracers", "barrel-tracer-color"
   );
   private final bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bzmpzmxqjvibwrtdjuw = new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
      "Enchanting Table", true, -3670016, "enchanting-tables", "enchanting-table-color", "enchanting-tracers", "enchanting-tracer-color"
   );
   private final bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bwnpoxctbnxgysbjrgb = new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
      "Hopper", false, -11513776, "hoppers", "hopper-color", "hopper-tracers", "hopper-tracer-color"
   );
   private final bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv[] bjfhthkhfnnavpxxdea = new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv[]{
      this.baovtbzsecfmlrgrgcm,
      this.bwpyyldnppshkyshxko,
      this.bkicxhicjpqbhoxdrxf,
      this.bksnfhlgmeeedglocrw,
      this.bypothxftuinbqebmvp,
      this.bnbqfcpktwqdkzhybea,
      this.bzmpzmxqjvibwrtdjuw,
      this.bwnpoxctbnxgysbjrgb
   };
   private final com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv beqrbmiqlnonhochjrt = new com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv(
      new com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw() {
         @Override
         public int bvgzgwrclrwtmyyzdmz(Object var1) {
            return ((bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv)var1).blcmgviorwfczoxhlgz.bvvnfqgeosrpuksupcb();
         }

         @Override
         public int bssjifcbliuubueddkh(Object var1) {
            bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var2 = (bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv)var1;
            return var2.bcjqmlgblwazaqbbzlr.bmwcsftxhkayxvxszyk() ? var2.bdzzifkzehmkysnkruc.bvvnfqgeosrpuksupcb() : 0;
         }
      }, () -> class_310.method_1551().field_1687 == null ? null : class_310.method_1551().field_1687.method_27983()
   );
   private final Map<class_5321<class_1937>, Long2ObjectOpenHashMap<bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv>> btynytynuekzdyrekfv = new HashMap();
   private class_5321<class_1937> bqpfbckzyvvhvphhoze;
   private boolean bsvqgjxahhsekrjhvze;

   @Override
   public void bcebykedvxwksxbvczp() {
      this.btynytynuekzdyrekfv.clear();
      this.beqrbmiqlnonhochjrt.bupjcdexpmkvgzzrtxp();
      this.bqpfbckzyvvhvphhoze = null;
      this.bsvqgjxahhsekrjhvze = true;
   }

   public bsxubcxqdnuuobulofm() {
      super(
         "storage-esp",
         "Storage ESP",
         "Highlights storage blocks and spawners with per-type colours.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bbztbqkxiecxvuoigeg
      );
   }

   private bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv benumylyzzmtucdkghr(class_2248 var1) {
      if (var1 instanceof class_2281) {
         return this.baovtbzsecfmlrgrgcm;
      } else if (var1 instanceof class_2336) {
         return this.bwpyyldnppshkyshxko;
      } else if (var1 instanceof class_2480) {
         return this.bkicxhicjpqbhoxdrxf;
      } else if (var1 instanceof class_2496) {
         return this.bksnfhlgmeeedglocrw;
      } else if (var1 instanceof class_2363) {
         return this.bypothxftuinbqebmvp;
      } else if (var1 instanceof class_3708) {
         return this.bnbqfcpktwqdkzhybea;
      } else if (var1 instanceof class_2331) {
         return this.bzmpzmxqjvibwrtdjuw;
      } else {
         return var1 instanceof class_2377 ? this.bwnpoxctbnxgysbjrgb : null;
      }
   }

   private bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_2591<?> var1) {
      if (var1 == class_2591.field_11914 || var1 == class_2591.field_11891) {
         return this.baovtbzsecfmlrgrgcm;
      } else if (var1 == class_2591.field_11901) {
         return this.bwpyyldnppshkyshxko;
      } else if (var1 == class_2591.field_11896) {
         return this.bkicxhicjpqbhoxdrxf;
      } else if (var1 == class_2591.field_11889) {
         return this.bksnfhlgmeeedglocrw;
      } else if (var1 == class_2591.field_11903 || var1 == class_2591.field_16415 || var1 == class_2591.field_16414) {
         return this.bypothxftuinbqebmvp;
      } else if (var1 == class_2591.field_16411) {
         return this.bnbqfcpktwqdkzhybea;
      } else if (var1 == class_2591.field_11912) {
         return this.bzmpzmxqjvibwrtdjuw;
      } else {
         return var1 == class_2591.field_11888 ? this.bwnpoxctbnxgysbjrgb : null;
      }
   }

   private bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_2591<?> var1, class_2487 var2) {
      bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var3 = this.bkctflqpmnptkckehdv(var1);
      if (var3 == null && var2 != null) {
         class_2960 var4 = (class_2960)var2.method_10558("id").map(class_2960::method_12829).orElse(null);
         return var4 == null ? null : this.bkctflqpmnptkckehdv((class_2591<?>)class_7923.field_41181.method_63535(var4));
      } else {
         return var3;
      }
   }

   private void bduerghvnfxovuowvek() {
      if (this.blnkycjhotsdbmeggss()) {
         this.beqrbmiqlnonhochjrt.bupjcdexpmkvgzzrtxp();
         class_638 var2 = class_310.method_1551().field_1687;
         this.bqpfbckzyvvhvphhoze = var2 == null ? null : var2.method_27983();
         Long2ObjectOpenHashMap var1 = this.bqpfbckzyvvhvphhoze == null ? null : (Long2ObjectOpenHashMap)this.btynytynuekzdyrekfv.get(this.bqpfbckzyvvhvphhoze);
         if (var1 != null) {
            ObjectIterator var4 = var1.long2ObjectEntrySet().iterator();

            while (var4.hasNext()) {
               Entry var5 = (Entry)var4.next();
               if (((bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv)var5.getValue()).bpeufyekvnqkcgpmvlq.bmwcsftxhkayxvxszyk()) {
                  this.beqrbmiqlnonhochjrt.benumylyzzmtucdkghr(var5.getLongKey(), var5.getValue());
               }
            }
         }
      }
   }

   private boolean bqzgxoombcalwexoifg() {
      if (!this.bhczedlmkgkevqmefeu.bmwcsftxhkayxvxszyk()) {
         return false;
      } else {
         for (bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var4 : this.bjfhthkhfnnavpxxdea) {
            if (var4.bpeufyekvnqkcgpmvlq.bmwcsftxhkayxvxszyk() && var4.bcjqmlgblwazaqbbzlr.bmwcsftxhkayxvxszyk()) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bsvqgjxahhsekrjhvze = false;
      this.btynytynuekzdyrekfv.clear();
      this.beqrbmiqlnonhochjrt.bupjcdexpmkvgzzrtxp();
      class_638 var1 = class_310.method_1551().field_1687;
      class_5321 var2 = this.bqpfbckzyvvhvphhoze = var1 == null ? null : var1.method_27983();
      if (var1 != null && class_310.method_1551().field_1724 != null) {
         class_1923 var3 = class_310.method_1551().field_1724.method_31476();
         int var4 = class_310.method_1551().field_1690.method_38521() + 1;

         for (int var5 = btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var3) - var4; var5 <= btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var3) + var4; var5++) {
            for (int var6 = btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var3) - var4; var6 <= btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var3) + var4; var6++) {
               class_2818 var7 = var1.method_2935().method_21730(var5, var6);
               if (var7 != null) {
                  this.bvvjsfohvxmiundfxqx(var7);
               }
            }
         }
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.btynytynuekzdyrekfv.clear();
      this.beqrbmiqlnonhochjrt.bupjcdexpmkvgzzrtxp();
      this.bqpfbckzyvvhvphhoze = null;
   }

   private void bkctflqpmnptkckehdv(class_2338 var1, bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var2) {
      class_638 var3 = class_310.method_1551().field_1687;
      if (var2 != null && var3 != null) {
         long var4 = var1.method_10063();
         bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var6 = (bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv)((Long2ObjectOpenHashMap)this.btynytynuekzdyrekfv
               .computeIfAbsent(var3.method_27983(), var0 -> new Long2ObjectOpenHashMap()))
            .put(var4, var2);
         if (var6 != var2) {
            if (var6 != null) {
               this.beqrbmiqlnonhochjrt.bkctflqpmnptkckehdv(var4);
            }

            if (var2.bpeufyekvnqkcgpmvlq.bmwcsftxhkayxvxszyk()) {
               this.beqrbmiqlnonhochjrt.benumylyzzmtucdkghr(var4, var2);
            }
         }
      }
   }

   private void bvvjsfohvxmiundfxqx(class_2338 var1) {
      class_638 var2 = class_310.method_1551().field_1687;
      if (var2 != null) {
         Long2ObjectOpenHashMap var3 = (Long2ObjectOpenHashMap)this.btynytynuekzdyrekfv.get(var2.method_27983());
         if (var3 != null && var3.remove(var1.method_10063()) != null) {
            this.beqrbmiqlnonhochjrt.bkctflqpmnptkckehdv(var1.method_10063());
         }
      }
   }

   private void bvvjsfohvxmiundfxqx(class_2818 var1) {
      for (class_2586 var3 : var1.method_12214().values()) {
         this.bkctflqpmnptkckehdv(var3.method_11016(), this.bkctflqpmnptkckehdv(var3.method_11017()));
      }
   }

   private void benumylyzzmtucdkghr(class_2338 var1, class_2680 var2) {
      bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var3 = this.benumylyzzmtucdkghr(var2.method_26204());
      if (var3 != null) {
         this.bkctflqpmnptkckehdv(var1, var3);
      } else if (var2.method_26215()) {
         this.bvvjsfohvxmiundfxqx(var1);
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onPacketApplied(com.bulletclient.client.compat.anubis.event.impl.brtrqdjaojhkiehriqq var1) {
      class_638 var3 = class_310.method_1551().field_1687;
      if (var3 != null) {
         if (var3.method_27983() != this.bqpfbckzyvvhvphhoze) {
            this.bduerghvnfxovuowvek();
         }

         class_2596 var2 = var1.bvnzeoacxveukyzsydh;
         if (var1.bvnzeoacxveukyzsydh instanceof class_2672) {
            class_2672 var4 = (class_2672)var2;
            var4.method_38598()
               .method_38587(var4.method_11523(), var4.method_11524())
               .accept((class_6605)(var1x, var2x, var3x) -> this.bkctflqpmnptkckehdv(var1x, this.bkctflqpmnptkckehdv(var2x, var3x)));
            class_2818 var5 = var3.method_2935().method_21730(var4.method_11523(), var4.method_11524());
            if (var5 != null) {
               this.bvvjsfohvxmiundfxqx(var5);
            }
         } else if (var1.bvnzeoacxveukyzsydh instanceof class_2622 var9) {
            this.bkctflqpmnptkckehdv(var9.method_11293(), this.bkctflqpmnptkckehdv(var9.method_11291(), var9.method_11290()));
         } else if (var1.bvnzeoacxveukyzsydh instanceof class_2626 var10) {
            this.benumylyzzmtucdkghr(var10.method_11309(), var10.method_11308());
         } else if (var1.bvnzeoacxveukyzsydh instanceof class_2637 var11) {
            var11.method_30621(this::benumylyzzmtucdkghr);
         } else if (var1.bvnzeoacxveukyzsydh instanceof class_2678) {
            this.btynytynuekzdyrekfv.clear();
            this.beqrbmiqlnonhochjrt.bupjcdexpmkvgzzrtxp();
         }
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onRender3D(bdyoawrbljahdmcyqqi var1) {
      if (this.bsvqgjxahhsekrjhvze) {
         this.bjxdqckuiesknxsfats();
      }

      class_638 var2 = class_310.method_1551().field_1687;
      if (var2 != null && var2.method_27983() != this.bqpfbckzyvvhvphhoze) {
         this.bduerghvnfxovuowvek();
      }

      this.beqrbmiqlnonhochjrt.bkctflqpmnptkckehdv(var1, this.bmsaahsbezanwrqkofp);
      if (this.bqzgxoombcalwexoifg()) {
         this.beqrbmiqlnonhochjrt.bkctflqpmnptkckehdv(this.bmsaahsbezanwrqkofp);
      }
   }

   @Environment(EnvType.CLIENT)
   private final class bkctflqpmnptkckehdv {
      final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bpeufyekvnqkcgpmvlq;
      final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bcjqmlgblwazaqbbzlr;
      final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm blcmgviorwfczoxhlgz;
      final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm bdzzifkzehmkysnkruc;

      bkctflqpmnptkckehdv(String var2, boolean var3, int var4, String var5, String var6, String var7, String var8) {
         this.bpeufyekvnqkcgpmvlq = bsxubcxqdnuuobulofm.this.bkctflqpmnptkckehdv(
            var5, new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx(var2, var3)
         );
         this.blcmgviorwfczoxhlgz = bsxubcxqdnuuobulofm.this.bkctflqpmnptkckehdv(
            var6, new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm(var2 + " Color", var4)
         );
         this.bcjqmlgblwazaqbbzlr = bsxubcxqdnuuobulofm.this.bkctflqpmnptkckehdv(
            var7, new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx(var2 + " Tracers", false)
         );
         this.bdzzifkzehmkysnkruc = bsxubcxqdnuuobulofm.this.bkctflqpmnptkckehdv(
            var8, new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm(var2 + " Tracer Color", var4)
         );
         this.blcmgviorwfczoxhlgz.bkctflqpmnptkckehdv(this.bpeufyekvnqkcgpmvlq::bmwcsftxhkayxvxszyk);
         this.bcjqmlgblwazaqbbzlr
            .bkctflqpmnptkckehdv(() -> bsxubcxqdnuuobulofm.this.bhczedlmkgkevqmefeu.bmwcsftxhkayxvxszyk() && this.bpeufyekvnqkcgpmvlq.bmwcsftxhkayxvxszyk());
         this.bdzzifkzehmkysnkruc
            .bkctflqpmnptkckehdv(
               () -> bsxubcxqdnuuobulofm.this.bhczedlmkgkevqmefeu.bmwcsftxhkayxvxszyk()
                  && this.bpeufyekvnqkcgpmvlq.bmwcsftxhkayxvxszyk()
                  && this.bcjqmlgblwazaqbbzlr.bmwcsftxhkayxvxszyk()
            );
         this.bpeufyekvnqkcgpmvlq.bqvfnbleutdmpguxhqn(bsxubcxqdnuuobulofm.this::bduerghvnfxovuowvek);
      }
   }
}
