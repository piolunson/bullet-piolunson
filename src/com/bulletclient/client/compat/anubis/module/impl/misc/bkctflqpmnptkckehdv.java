package com.bulletclient.client.compat.anubis.module.impl.misc;

import com.bulletclient.client.mixin.AnubisNetheriteClientLevelAccessor;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2846;
import net.minecraft.class_2868;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_7202;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2846.class_2847;

@Environment(EnvType.CLIENT)
final class bkctflqpmnptkckehdv {
   private static final double bqbzgavkvbetmivgtsf = 5.0;
   private static final double byqnzqztrfgouhsheil = 18.0;
   private static final double byflkqqorkrhwpqblmm = 600.0;
   private static final int bvjyobwbbbhzyoxdyiu = 10;
   private static final int bxfoncmmuqyowybzhtl = 256;
   private final bssjifcbliuubueddkh bkvzjdwdwieunqdytdv;
   private final Map<com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv, com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx> bgeyvuinilehwyupcof = new HashMap();
   private final Set<com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv> bjpfiygqpbibfgnfubw = new HashSet();
   private final Set<class_2338> biifrrjunnyqhwwxhrp = new LinkedHashSet();
   private boolean bzyxxmdhdcaamzvolqn;
   private int bujdxdzcbjmbjqnopdv;
   private double bborzzlpddnfyziubvo;
   private int bmkjojrxqfjodecysbm;
   private static final int bpeyalvsrmqboupfsby = 10;
   private int bvtgwzojxqffyjfyqjj;
   private String bubxsitratdojyuppqh = "";
   private class_638 bsgjhcgcrotdlheiueq;

   bkctflqpmnptkckehdv(bssjifcbliuubueddkh var1) {
      this.bkvzjdwdwieunqdytdv = var1;
   }

   boolean armed() {
      return this.bzyxxmdhdcaamzvolqn;
   }

   Collection<class_2338> brhuhhrnfmdkbcfahft() {
      return this.biifrrjunnyqhwwxhrp;
   }

   boolean bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var1) {
      return this.bjpfiygqpbibfgnfubw.contains(var1);
   }

   float benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var1) {
      com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var2 = this.bzyxxmdhdcaamzvolqn
         ? (com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx)this.bgeyvuinilehwyupcof.get(var1)
         : null;
      return var2 == null ? -1.0F : bkctflqpmnptkckehdv(var2);
   }

   private static float bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var0) {
      return var0.blcwdvpxlckicsblkrx == 0 ? 1.0F : Math.min(1.0F, (float)var0.bckiukythwjhnbwpjoh / var0.blcwdvpxlckicsblkrx);
   }

   void bkctflqpmnptkckehdv(
      class_243 var1, double var2, int var4, float var5, com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw var6
   ) {
      if (this.bzyxxmdhdcaamzvolqn) {
         double var7 = var2 * var2;
         int var9 = 0;

         for (com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var11 : this.bgeyvuinilehwyupcof.values()) {
            if (!(bkctflqpmnptkckehdv(var11) >= var5)) {
               int var12 = var11.bunokvyogiufdmobzwy.chunkX() << 4;
               int var13 = var11.bunokvyogiufdmobzwy.sectionY() << 4;
               int var14 = var11.bunokvyogiufdmobzwy.chunkZ() << 4;

               for (int var15 = 0; var15 < 4096; var15++) {
                  int var25 = var11.bnxogeinsoxepwjjoqw[var15];
                  int var16;
                  double var17;
                  int var19;
                  double var20;
                  int var22;
                  double var23;
                  if (var25 != 0
                     && !(
                        (var23 = (var22 = var12 + (var15 & 15)) + 0.5 - var1.field_1352) * var23
                              + (var20 = (var19 = var13 + (var15 >> 8)) + 0.5 - var1.field_1351) * var20
                              + (var17 = (var16 = var14 + (var15 >> 4 & 15)) + 0.5 - var1.field_1350) * var17
                           > var7
                     )) {
                     var6.visit(var22, var19, var16, this.bujdxdzcbjmbjqnopdv - var25 + 1);
                     if (++var9 >= var4) {
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   void bkctflqpmnptkckehdv(
      class_243 var1, double var2, int var4, float var5, com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var6
   ) {
      if (this.bzyxxmdhdcaamzvolqn) {
         double var7 = var2 * var2;
         int var9 = 0;

         for (com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var11 : this.bgeyvuinilehwyupcof.values()) {
            if (!(bkctflqpmnptkckehdv(var11) < var5)) {
               this.benumylyzzmtucdkghr(var11);
               int var12 = var11.bunokvyogiufdmobzwy.chunkX() << 4;
               int var13 = var11.bunokvyogiufdmobzwy.sectionY() << 4;
               int var14 = var11.bunokvyogiufdmobzwy.chunkZ() << 4;

               for (int var15 = 0; var15 < var11.bncgnuaxbnazyyfttez; var15++) {
                  int var25 = var11.bwozmanekcobhsxrjcd[var15];
                  int var16;
                  double var17;
                  int var19;
                  double var20;
                  int var22;
                  double var23;
                  if (!var11.bpcbkftkfbsefexicuo.get(var25)
                     && !(
                        (var23 = (var22 = var12 + (var25 & 15)) + 0.5 - var1.field_1352) * var23
                              + (var20 = (var19 = var13 + (var25 >> 8)) + 0.5 - var1.field_1351) * var20
                              + (var17 = (var16 = var14 + (var25 >> 4 & 15)) + 0.5 - var1.field_1350) * var17
                           > var7
                     )) {
                     var6.visit(var22, var19, var16);
                     if (++var9 >= var4) {
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private void benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var1) {
      if (this.bsgjhcgcrotdlheiueq != null && this.bujdxdzcbjmbjqnopdv - var1.bugimznfmffoxmhhdcy >= 10) {
         var1.bugimznfmffoxmhhdcy = this.bujdxdzcbjmbjqnopdv;
         int var2 = var1.bunokvyogiufdmobzwy.chunkX() << 4;
         int var3 = var1.bunokvyogiufdmobzwy.sectionY() << 4;
         int var4 = var1.bunokvyogiufdmobzwy.chunkZ() << 4;
         class_2339 var5 = new class_2339();
         int var6 = 0;

         for (int var7 = var1.bpcbkftkfbsefexicuo.nextClearBit(0); var7 < 4096; var7 = var1.bpcbkftkfbsefexicuo.nextClearBit(var7 + 1)) {
            var5.method_10103(var2 + (var7 & 15), var3 + (var7 >> 8), var4 + (var7 >> 4 & 15));
            if (bkctflqpmnptkckehdv(this.bsgjhcgcrotdlheiueq, var5)) {
               var1.bwozmanekcobhsxrjcd[var6++] = var7;
            }
         }

         var1.bncgnuaxbnazyyfttez = var6;
      }
   }

   void bvwqtmkmqruaandthwk() {
      this.bzyxxmdhdcaamzvolqn = true;
      this.bubxsitratdojyuppqh = "";
   }

   void bzkstwxwvmfnbzwwxya(class_310 var1) {
      this.bzyxxmdhdcaamzvolqn = false;
      this.bubxsitratdojyuppqh = "";
   }

   void bhxqotgssmnhsolyerz(class_310 var1) {
      this.bzkstwxwvmfnbzwwxya(var1);
      this.bgeyvuinilehwyupcof.clear();
      this.bjpfiygqpbibfgnfubw.clear();
      this.biifrrjunnyqhwwxhrp.clear();
      this.bborzzlpddnfyziubvo = 0.0;
      this.bsgjhcgcrotdlheiueq = null;
   }

   boolean bkctflqpmnptkckehdv(class_2338 var1) {
      com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var2 = new com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(
         var1.method_10263() >> 4, var1.method_10260() >> 4, var1.method_10264() >> 4
      );
      if (!this.biifrrjunnyqhwwxhrp.add(var1)) {
         return false;
      } else {
         if (this.biifrrjunnyqhwwxhrp.size() > 256) {
            Iterator var3 = this.biifrrjunnyqhwwxhrp.iterator();
            var3.next();
            var3.remove();
         }

         if (this.bzyxxmdhdcaamzvolqn && this.bgeyvuinilehwyupcof.remove(var2) != null) {
            this.bjpfiygqpbibfgnfubw.add(var2);
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               this.bkvzjdwdwieunqdytdv,
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bgwhwihbukxgcmfkmlw("Ancient debris ")
                  .bvgzgwrclrwtmyyzdmz("found")
                  .bgwhwihbukxgcmfkmlw(" at ")
                  .bkctflqpmnptkckehdv(var1.method_10263(), var1.method_10264(), var1.method_10260())
            );
         }

         return true;
      }
   }

   void bjbuqboszjjecjhwvtr(class_310 var1) {
      class_638 var2 = var1.field_1687;
      if (var2 == this.bsgjhcgcrotdlheiueq) {
         if (var2 != null) {
            this.biifrrjunnyqhwwxhrp.removeIf(var1x -> !var2.method_8320(var1x).method_27852(class_2246.field_22109));
         }
      } else {
         this.bgeyvuinilehwyupcof.clear();
         this.bjpfiygqpbibfgnfubw.clear();
         this.biifrrjunnyqhwwxhrp.clear();
         this.bsgjhcgcrotdlheiueq = var2;
      }
   }

   void bgwhwihbukxgcmfkmlw(class_310 var1) {
      if (this.bzyxxmdhdcaamzvolqn) {
         class_746 var2 = var1.field_1724;
         class_638 var3 = var1.field_1687;
         if (var2 != null && var3 != null && var2.field_3944 != null && var1.field_1761 != null) {
            this.bujdxdzcbjmbjqnopdv++;
            this.bborzzlpddnfyziubvo = Math.min(600.0, this.bborzzlpddnfyziubvo + 18.0);
            if (this.bvtgwzojxqffyjfyqjj > 0) {
               this.bvtgwzojxqffyjfyqjj--;
            }

            if (!com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bvgzgwrclrwtmyyzdmz(var3)) {
               this.bdluwaykotlusfilabl("Not in the Nether");
            } else {
               this.bubxsitratdojyuppqh = "";
               if (var1.field_1755 == null && !var2.method_6115() && !var1.field_1761.method_2923()) {
                  class_243 var4 = var2.method_33571();
                  this.bkctflqpmnptkckehdv(var3, var4);
                  if (!this.bgeyvuinilehwyupcof.isEmpty() && !(this.bborzzlpddnfyziubvo < 1.0)) {
                     List var5 = this.benumylyzzmtucdkghr(var3, var4);
                     if (!var5.isEmpty()) {
                        int var6 = var2.method_31548().method_67532();
                        int var7 = bkctflqpmnptkckehdv(var2, var6);
                        if (var7 < 0) {
                           if (this.bvtgwzojxqffyjfyqjj <= 0) {
                              this.bvtgwzojxqffyjfyqjj = 200;
                              com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                                 this.bkvzjdwdwieunqdytdv,
                                 com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                                    .bgwhwihbukxgcmfkmlw("Hotbar needs an empty or non-tool slot")
                              );
                           }
                        } else {
                           class_634 var8 = var2.field_3944;
                           class_636 var9 = var1.field_1761;
                           com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr(
                              this.bkvzjdwdwieunqdytdv,
                              com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.SLOT,
                              () -> this.bkctflqpmnptkckehdv(var1, var2, var3, var8, var9, var6, var7, var5)
                           );
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(
      class_310 var1,
      class_746 var2,
      class_638 var3,
      class_634 var4,
      Object var5,
      int var6,
      int var7,
      List<com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.benumylyzzmtucdkghr> var8
   ) {
      if (this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var6)) {
         boolean var9 = false;
         class_2338 var10 = null;

         try {
            if (var7 != var6) {
               var9 = true;
               var4.method_52787(new class_2868(var7));
            }

            for (com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var12 : var8) {
               if (this.bborzzlpddnfyziubvo < 1.0 || !this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var6)) {
                  break;
               }

               var10 = var12.pos();
               bkctflqpmnptkckehdv(var4, var3, class_2847.field_12968, var12.pos());
               if (!this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var6)) {
                  break;
               }

               var12.scan().bpcbkftkfbsefexicuo.set(var12.index());
               var12.scan().bckiukythwjhnbwpjoh++;
               var12.scan().bnxogeinsoxepwjjoqw[var12.index()] = this.bujdxdzcbjmbjqnopdv;
               var12.scan().bhdgvqetsdzqplrfmnx = true;
               this.bborzzlpddnfyziubvo--;
            }
         } finally {
            try {
               if (var10 != null && this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var6)) {
                  bkctflqpmnptkckehdv(var4, var3, class_2847.field_12971, var10);
               }
            } finally {
               if (var9 && this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var6)) {
                  var4.method_52787(new class_2868(var6));
               }
            }
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(class_310 var1, class_746 var2, class_638 var3, class_634 var4, Object var5, int var6) {
      return this.bzyxxmdhdcaamzvolqn
         && com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bjvqnojiszkxaonlyjy() == this.bkvzjdwdwieunqdytdv
         && var1.field_1724 == var2
         && var1.field_1687 == var3
         && var1.method_1562() == var4
         && var2.field_3944 == var4
         && var1.field_1761 == var5
         && var2.method_31548().method_67532() == var6
         && var1.field_1755 == null
         && !var2.method_6115()
         && !var1.field_1761.method_2923()
         && com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bfxqezogxjgsojjjzvw(
            this.bkvzjdwdwieunqdytdv, com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.SLOT
         )
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(var2, var3, var2.field_6012);
   }

   private void bkctflqpmnptkckehdv(class_638 var1, class_243 var2) {
      HashSet var3 = new HashSet(com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bgqtryiycsrotboqiyi());
      this.bgeyvuinilehwyupcof.keySet().retainAll(var3);

      for (com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var5 : var3) {
         if (!this.bjpfiygqpbibfgnfubw.contains(var5) && !this.bgeyvuinilehwyupcof.containsKey(var5) && bkctflqpmnptkckehdv(var2, var5) <= 25.0) {
            this.bgeyvuinilehwyupcof
               .put(
                  var5,
                  new com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(var5, bkctflqpmnptkckehdv(var1, var5))
               );
         }
      }

      if (this.bmkjojrxqfjodecysbm-- <= 0) {
         this.bmkjojrxqfjodecysbm = 10;
         Iterator var7 = this.bgeyvuinilehwyupcof.values().iterator();

         while (var7.hasNext()) {
            com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var8 = (com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx)var7.next();
            if (var8.bhdgvqetsdzqplrfmnx) {
               var8.bhdgvqetsdzqplrfmnx = false;
               if (!bkctflqpmnptkckehdv(var1, var8)) {
                  var7.remove();
                  this.bjpfiygqpbibfgnfubw.add(var8.bunokvyogiufdmobzwy);
                  com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var6 = var8.bunokvyogiufdmobzwy;
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     this.bkvzjdwdwieunqdytdv,
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bgwhwihbukxgcmfkmlw("Section ")
                        .bvgzgwrclrwtmyyzdmz("clean")
                        .bgwhwihbukxgcmfkmlw(" at ")
                        .bkctflqpmnptkckehdv(var6.chunkX() * 16 + 8, var6.sectionY() * 16 + 8, var6.chunkZ() * 16 + 8)
                  );
               }
            }
         }
      }
   }

   private List<com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.benumylyzzmtucdkghr> benumylyzzmtucdkghr(
      class_638 var1, class_243 var2
   ) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      int var5 = (int)Math.ceil(5.0);
      int var6 = (int)Math.floor(var2.field_1352);
      int var7 = (int)Math.floor(var2.field_1351);
      int var8 = (int)Math.floor(var2.field_1350);
      class_2339 var9 = new class_2339();

      for (com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var11 : this.bgeyvuinilehwyupcof.values()) {
         int var12 = var11.bunokvyogiufdmobzwy.chunkX() << 4;
         int var13 = var11.bunokvyogiufdmobzwy.sectionY() << 4;
         int var14 = var11.bunokvyogiufdmobzwy.chunkZ() << 4;
         int var15 = Math.max(var12, var6 - var5);
         int var16 = Math.min(var12 + 15, var6 + var5);
         int var17 = Math.max(var13, var7 - var5);
         int var18 = Math.min(var13 + 15, var7 + var5);
         int var19 = Math.max(var14, var8 - var5);
         int var20 = Math.min(var14 + 15, var8 + var5);

         for (int var21 = var15; var21 <= var16; var21++) {
            for (int var22 = var17; var22 <= var18; var22++) {
               for (int var23 = var19; var23 <= var20; var23++) {
                  int var24 = var22 & 15;
                  int var25 = var23 & 15;
                  int var26 = var21 & 15;
                  int var27 = var24 << 8 | var25 << 4 | var26;
                  if (!var11.bpcbkftkfbsefexicuo.get(var27)) {
                     var9.method_10103(var21, var22, var23);
                     double var28 = bkctflqpmnptkckehdv(var2, var9);
                     if (!(var28 > 25.0)) {
                        if (!bkctflqpmnptkckehdv(var1, var9)) {
                           var11.bpcbkftkfbsefexicuo.set(var27);
                        } else {
                           com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var30 = new com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.benumylyzzmtucdkghr(
                              var11, var27, var9.method_10062(), var28
                           );
                           if (var26 % 3 == 1 && var24 % 3 == 1 && var25 % 3 == 1) {
                              var3.add(var30);
                           } else {
                              var4.add(var30);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      var3.sort(Comparator.comparingDouble(com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.benumylyzzmtucdkghr::distanceSq));
      var4.sort(Comparator.comparingDouble(com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.benumylyzzmtucdkghr::distanceSq));
      var3.addAll(var4);
      return var3;
   }

   private static int bkctflqpmnptkckehdv(class_638 var0, com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var1) {
      int var2 = var1.chunkX() << 4;
      int var3 = var1.sectionY() << 4;
      int var4 = var1.chunkZ() << 4;
      class_2339 var5 = new class_2339();
      int var6 = 0;

      for (int var7 = 0; var7 < 4096; var7++) {
         var5.method_10103(var2 + (var7 & 15), var3 + (var7 >> 8), var4 + (var7 >> 4 & 15));
         if (bkctflqpmnptkckehdv(var0, var5)) {
            var6++;
         }
      }

      return var6;
   }

   private static boolean bkctflqpmnptkckehdv(
      class_638 var0, com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var1
   ) {
      int var2 = var1.bunokvyogiufdmobzwy.chunkX() << 4;
      int var3 = var1.bunokvyogiufdmobzwy.sectionY() << 4;
      int var4 = var1.bunokvyogiufdmobzwy.chunkZ() << 4;
      class_2339 var5 = new class_2339();

      for (int var6 = var1.bpcbkftkfbsefexicuo.nextClearBit(0); var6 < 4096; var6 = var1.bpcbkftkfbsefexicuo.nextClearBit(var6 + 1)) {
         var5.method_10103(var2 + (var6 & 15), var3 + (var6 >> 8), var4 + (var6 >> 4 & 15));
         if (bkctflqpmnptkckehdv(var0, var5)) {
            return true;
         }
      }

      return false;
   }

   private static boolean bkctflqpmnptkckehdv(class_638 var0, class_2338 var1) {
      class_2680 var2 = var0.method_8320(var1);
      return !var2.method_26215() && var2.method_26227().method_15769() && !var2.method_27852(class_2246.field_22109)
         ? var2.method_26216() && var2.method_26214(var0, var1) > 0.0F
         : false;
   }

   private void bdluwaykotlusfilabl(String var1) {
      if (!var1.equals(this.bubxsitratdojyuppqh)) {
         this.bubxsitratdojyuppqh = var1;
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
            this.bkvzjdwdwieunqdytdv, com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bgwhwihbukxgcmfkmlw(var1)
         );
      }
   }

   private static void bkctflqpmnptkckehdv(class_634 var0, class_638 var1, class_2847 var2, class_2338 var3) {
      class_7202 var4 = ((AnubisNetheriteClientLevelAccessor)var1).anubis$blockStatePredictionHandler();
      class_7202 var5 = var4.method_41937();

      try {
         var0.method_52787(new class_2846(var2, var3, class_2350.field_11036, var5.method_41942()));
      } catch (Throwable var9) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var8) {
               var9.addSuppressed(var8);
            }
         }

         throw var9;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   private static double bkctflqpmnptkckehdv(class_243 var0, com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var1) {
      double var2 = var1.chunkX() * 16.0;
      double var4 = var1.sectionY() * 16.0;
      double var6 = var1.chunkZ() * 16.0;
      double var8 = Math.max(0.0, Math.max(var2 - var0.field_1352, var0.field_1352 - (var2 + 16.0)));
      double var10 = Math.max(0.0, Math.max(var4 - var0.field_1351, var0.field_1351 - (var4 + 16.0)));
      double var12 = Math.max(0.0, Math.max(var6 - var0.field_1350, var0.field_1350 - (var6 + 16.0)));
      return var8 * var8 + var10 * var10 + var12 * var12;
   }

   private static double bkctflqpmnptkckehdv(class_243 var0, class_2338 var1) {
      double var2 = Math.max(0.0, Math.max(var1.method_10263() - var0.field_1352, var0.field_1352 - (var1.method_10263() + 1.0)));
      double var4 = Math.max(0.0, Math.max(var1.method_10264() - var0.field_1351, var0.field_1351 - (var1.method_10264() + 1.0)));
      double var6 = Math.max(0.0, Math.max(var1.method_10260() - var0.field_1350, var0.field_1350 - (var1.method_10260() + 1.0)));
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   private static int bkctflqpmnptkckehdv(class_746 var0, int var1) {
      if (!bjbuqboszjjecjhwvtr(var0.method_31548().method_5438(var1))) {
         return var1;
      } else {
         for (int var2 = 0; var2 < 9; var2++) {
            if (var0.method_31548().method_5438(var2).method_7960()) {
               return var2;
            }
         }

         for (int var3 = 0; var3 < 9; var3++) {
            if (!bjbuqboszjjecjhwvtr(var0.method_31548().method_5438(var3))) {
               return var3;
            }
         }

         return -1;
      }
   }

   private static boolean bjbuqboszjjecjhwvtr(class_1799 var0) {
      return var0.method_57826(class_9334.field_50077);
   }

   @Environment(EnvType.CLIENT)
   private record benumylyzzmtucdkghr(
      com.bulletclient.client.compat.anubis.module.impl.misc.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx scan, int index, class_2338 pos, double distanceSq
   ) {
   }

   @FunctionalInterface
   @Environment(EnvType.CLIENT)
   interface bfxqezogxjgsojjjzvw {
      void visit(int var1, int var2, int var3, int var4);
   }

   @FunctionalInterface
   @Environment(EnvType.CLIENT)
   interface bkctflqpmnptkckehdv {
      void visit(int var1, int var2, int var3);
   }

   @Environment(EnvType.CLIENT)
   private static final class bvvjsfohvxmiundfxqx {
      final com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv bunokvyogiufdmobzwy;
      final BitSet bpcbkftkfbsefexicuo = new BitSet(4096);
      final int[] bnxogeinsoxepwjjoqw = new int[4096];
      final int blcwdvpxlckicsblkrx;
      final int[] bwozmanekcobhsxrjcd = new int[4096];
      int bncgnuaxbnazyyfttez;
      int bugimznfmffoxmhhdcy = -1000;
      int bckiukythwjhnbwpjoh;
      boolean bhdgvqetsdzqplrfmnx;

      bvvjsfohvxmiundfxqx(com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var1, int var2) {
         this.bunokvyogiufdmobzwy = var1;
         this.blcwdvpxlckicsblkrx = var2;
      }
   }
}
