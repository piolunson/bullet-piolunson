package com.bulletclient.client.compat.anubis.esp;

import com.bulletclient.client.compat.anubis.event.impl.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.compat.anubis.util.bgqurtxjxahwllrsdlj;
import com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.LongPredicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2678;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class benumylyzzmtucdkghr {
   private static final Logger bpywisneejwqpwojmfi = LoggerFactory.getLogger("Anubis");
   private static final Object bxxahpbipmllcftmlok = new Object();
   private static final com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv[] bcudvbdttacvnqiwvuu = new com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv[0];
   private static final List<com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv> bvophianfmxfommakaa = new ArrayList();
   private static com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv[] bxqegnymqbwnrqvpjqo = bcudvbdttacvnqiwvuu;
   private static final ArrayDeque<Long> bsxpjigvdpogcwoeawd = new ArrayDeque();
   private static final Set<Long> boqdqcsleionnxvtguc = new HashSet();
   private static volatile boolean bxqaqxbggecehklvviz;
   private static com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw bzymntlblsnqldtneim;
   private static class_638 bsyfbbcmziiejvzepzp;
   private static com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.benumylyzzmtucdkghr bqyxddazzmwxujpdztu;

   static com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.benumylyzzmtucdkghr bxdqzobyltkxlokvcvp() {
      return bqyxddazzmwxujpdztu;
   }

   private benumylyzzmtucdkghr() {
   }

   public static void init() {
   }

   public static void benumylyzzmtucdkghr(class_2818 var0) {
      bgwhwihbukxgcmfkmlw(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var0.method_12004()));
   }

   public static void onPacket(bvgzgwrclrwtmyyzdmz var0) {
      if (var0.bvnzeoacxveukyzsydh instanceof class_2678) {
         bxqaqxbggecehklvviz = true;
      }
   }

   public static void btewvctgzwuxdhjclwb() {
      if (bzymntlblsnqldtneim != null) {
         bzymntlblsnqldtneim.bhcptxmfkkfatanvrjg.bcifyccxyqvmcodcekh = true;
      }

      bzymntlblsnqldtneim = null;
      bsyfbbcmziiejvzepzp = null;
      bqyxddazzmwxujpdztu = null;
      bsxpjigvdpogcwoeawd.clear();
      boqdqcsleionnxvtguc.clear();
      bxqaqxbggecehklvviz = false;

      for (com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var3 : bxqegnymqbwnrqvpjqo) {
         bkctflqpmnptkckehdv(var3, com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv::bobwzwehhhdsnmvhjhg);
      }
   }

   public static void shutdown() {
      btewvctgzwuxdhjclwb();
      bvophianfmxfommakaa.clear();
      bxqegnymqbwnrqvpjqo = bcudvbdttacvnqiwvuu;
   }

   public static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var0) {
      if (!bvophianfmxfommakaa.contains(var0)) {
         bvophianfmxfommakaa.add(var0);
         bxqegnymqbwnrqvpjqo = (com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv[])bvophianfmxfommakaa.toArray(
            bcudvbdttacvnqiwvuu
         );
         barmyywqevseuzkmjfd();
         bgqurtxjxahwllrsdlj();
      }
   }

   public static void benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var0) {
      bvophianfmxfommakaa.remove(var0);
      bxqegnymqbwnrqvpjqo = (com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv[])bvophianfmxfommakaa.toArray(
         bcudvbdttacvnqiwvuu
      );
      barmyywqevseuzkmjfd();
      if (bvophianfmxfommakaa.isEmpty()) {
         bsxpjigvdpogcwoeawd.clear();
         boqdqcsleionnxvtguc.clear();
      }
   }

   public static int pending() {
      return bsxpjigvdpogcwoeawd.size() + (bzymntlblsnqldtneim == null ? 0 : 1);
   }

   public static void bduerghvnfxovuowvek() {
      barmyywqevseuzkmjfd();
      bgqurtxjxahwllrsdlj();
   }

   private static void barmyywqevseuzkmjfd() {
      if (bzymntlblsnqldtneim != null) {
         long var0 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(bzymntlblsnqldtneim.bdluwaykotlusfilabl.method_12004());
         bzymntlblsnqldtneim.bhcptxmfkkfatanvrjg.bcifyccxyqvmcodcekh = true;
         bzymntlblsnqldtneim = null;
         bgwhwihbukxgcmfkmlw(var0);
      }
   }

   private static void bgqurtxjxahwllrsdlj() {
      class_310 var0 = class_310.method_1551();
      if (var0.field_1687 != null && var0.field_1724 != null) {
         int var1 = var0.field_1724.method_31477() >> 4;
         int var2 = var0.field_1724.method_31479() >> 4;
         int var3 = (Integer)var0.field_1690.method_42503().method_41753() + 1;
         ArrayList var4 = new ArrayList();

         for (int var5 = var1 - var3; var5 <= var1 + var3; var5++) {
            for (int var6 = var2 - var3; var6 <= var2 + var3; var6++) {
               if (var0.field_1687.method_2935().method_12123(var5, var6)) {
                  int var7 = var5 - var1;
                  int var8 = var6 - var2;
                  var4.add(new long[]{btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var5, var6), var7 * var7 + var8 * var8});
               }
            }
         }

         var4.sort(Comparator.comparingLong(var0x -> var0x[1]));

         for (long[] var10 : var4) {
            bgwhwihbukxgcmfkmlw(var10[0]);
         }
      }
   }

   private static void bgwhwihbukxgcmfkmlw(long var0) {
      if (!bvophianfmxfommakaa.isEmpty() && boqdqcsleionnxvtguc.add(var0)) {
         bsxpjigvdpogcwoeawd.add(var0);
      }
   }

   public static void bgwhwihbukxgcmfkmlw(class_310 var0) {
      if (bsyfbbcmziiejvzepzp != var0.field_1687) {
         if (bzymntlblsnqldtneim != null) {
            bzymntlblsnqldtneim.bhcptxmfkkfatanvrjg.bcifyccxyqvmcodcekh = true;
         }

         bzymntlblsnqldtneim = null;
         bsyfbbcmziiejvzepzp = var0.field_1687;
      }

      if (bxqaqxbggecehklvviz) {
         bxqaqxbggecehklvviz = false;
         bsxpjigvdpogcwoeawd.clear();
         boqdqcsleionnxvtguc.clear();
         if (bzymntlblsnqldtneim != null) {
            bzymntlblsnqldtneim.bhcptxmfkkfatanvrjg.bcifyccxyqvmcodcekh = true;
         }

         bzymntlblsnqldtneim = null;

         for (com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var5 : bxqegnymqbwnrqvpjqo) {
            bkctflqpmnptkckehdv(var5, com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv::bobwzwehhhdsnmvhjhg);
         }

         bgqurtxjxahwllrsdlj();
      }

      if (var0.field_1687 != null && !bvophianfmxfommakaa.isEmpty()) {
         if (com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bfohbwvyecykoggyrai()) {
            brtrqdjaojhkiehriqq(var0);
         } else {
            barmyywqevseuzkmjfd();
            long var6 = System.nanoTime() + com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bcrzzofeumkoltukdab();

            Long var1;
            while ((var1 = (Long)bsxpjigvdpogcwoeawd.poll()) != null) {
               boqdqcsleionnxvtguc.remove(var1);
               class_2818 var7 = var0.field_1687.method_2935().method_21730(class_1923.method_8325(var1), class_1923.method_8332(var1));
               if (var7 != null) {
                  bkctflqpmnptkckehdv(var0, var7);
               }

               if (System.nanoTime() >= var6) {
                  break;
               }
            }
         }
      }
   }

   private static void brtrqdjaojhkiehriqq(class_310 var0) {
      long var1 = bgqurtxjxahwllrsdlj.bekojfbgwtaepmklxhk(com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bcrzzofeumkoltukdab());
      long var3 = System.nanoTime();
      if (var3 < var1) {
         try {
            while (System.nanoTime() < var1) {
               if (bzymntlblsnqldtneim == null) {
                  Long var5 = (Long)bsxpjigvdpogcwoeawd.poll();
                  if (var5 == null) {
                     break;
                  }

                  boqdqcsleionnxvtguc.remove(var5);
                  class_2818 var6 = var0.field_1687.method_2935().method_21730(class_1923.method_8325(var5), class_1923.method_8332(var5));
                  if (var6 == null) {
                     continue;
                  }

                  bzymntlblsnqldtneim = new com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw(
                     var6, var0.field_1687.method_8597().comp_651() >> 4, bxqegnymqbwnrqvpjqo
                  );
               }

               com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw var10 = bzymntlblsnqldtneim;
               if (var0.field_1687
                     .method_2935()
                     .method_21730(
                        btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var10.bdluwaykotlusfilabl.method_12004()),
                        btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var10.bdluwaykotlusfilabl.method_12004())
                     )
                  != var10.bdluwaykotlusfilabl) {
                  var10.bhcptxmfkkfatanvrjg.bcifyccxyqvmcodcekh = true;
                  bzymntlblsnqldtneim = null;
               } else {
                  boolean var11 = var10.btaomodwytqnozbssan();
                  if (bzymntlblsnqldtneim == var10 && var11) {
                     bzymntlblsnqldtneim = null;
                     bfxqezogxjgsojjjzvw(var10.bdluwaykotlusfilabl);
                  }
               }
            }
         } finally {
            bgqurtxjxahwllrsdlj.bhlnjkjecynkkuuajfo(var3);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_310 var0, class_2818 var1) {
      int var2 = var1.method_12004().method_8326();
      int var3 = var1.method_12004().method_8328();
      int var4 = var0.field_1687.method_8597().comp_651() >> 4;
      class_2826[] var5 = var1.method_12006();
      ArrayList var6 = new ArrayList(bvophianfmxfommakaa.size());

      for (int var7 = 0; var7 < var5.length; var7++) {
         class_2826 var8 = var5[var7];
         if (var8 != null && !var8.method_38292()) {
            var6.clear();

            for (com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var10 : bvophianfmxfommakaa) {
               if (var8.method_19523(var10::bkctflqpmnptkckehdv)) {
                  var6.add(var10);
               }
            }

            if (!var6.isEmpty()) {
               int var18 = var4 + var7 << 4;

               for (int var19 = 0; var19 < 16; var19++) {
                  for (int var11 = 0; var11 < 16; var11++) {
                     for (int var12 = 0; var12 < 16; var12++) {
                        class_2680 var13 = var8.method_12254(var19, var12, var11);
                        if (!var13.method_26215()) {
                           long var14 = class_2338.method_10064(var2 + var19, var18 + var12, var3 + var11);

                           for (com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var17 : var6) {
                              if (var17.bkctflqpmnptkckehdv(var13)) {
                                 bkctflqpmnptkckehdv(var17, var14, var13);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      bfxqezogxjgsojjjzvw(var1);
   }

   private static void bfxqezogxjgsojjjzvw(class_2818 var0) {
      long var1 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var0.method_12004());
      class_2339 var3 = new class_2339();

      for (com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var7 : bxqegnymqbwnrqvpjqo) {
         bkctflqpmnptkckehdv(
            var7,
            (Consumer<com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv>)(var4 -> var4.benumylyzzmtucdkghr(var1, var3xx -> {
               class_2680 var5 = var0.method_8320(var3.method_16363(var3xx));
               return !var5.method_26215() && var4.bkctflqpmnptkckehdv(var5);
            }))
         );
      }
   }

   public static void onBlockUpdate(com.bulletclient.client.compat.anubis.event.impl.bkctflqpmnptkckehdv var0) {
      com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv[] var1 = bxqegnymqbwnrqvpjqo;
      if (var1.length != 0) {
         long var2 = var0.bxwubizsxerxvvgyccx.method_10063();
         class_2680 var4 = var0.bxgooclidzwohpzvqfu;
         com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.benumylyzzmtucdkghr var5 = bqyxddazzmwxujpdztu;
         bqyxddazzmwxujpdztu = null;

         try {
            for (com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var9 : var1) {
               if (!var4.method_26215() && var9.bkctflqpmnptkckehdv(var4)) {
                  bkctflqpmnptkckehdv(var9, var2, var4);
               } else {
                  bkctflqpmnptkckehdv(var9, var2);
               }
            }
         } finally {
            bqyxddazzmwxujpdztu = var5;
         }
      }
   }

   private static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var0, long var1, class_2680 var3) {
      try {
         var0.bkctflqpmnptkckehdv(var1, var3);
      } catch (RuntimeException var5) {
         bkctflqpmnptkckehdv(var0, var5);
      }
   }

   private static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var0, long var1) {
      try {
         var0.brtrqdjaojhkiehriqq(var1);
      } catch (RuntimeException var4) {
         bkctflqpmnptkckehdv(var0, var4);
      }
   }

   private static void bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var0,
      Consumer<com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv> var1
   ) {
      try {
         var1.accept(var0);
      } catch (RuntimeException var3) {
         bkctflqpmnptkckehdv(var0, var3);
      }
   }

   private static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var0, RuntimeException var1) {
      bpywisneejwqpwojmfi.error("[Anubis] Chunk scan consumer {} failed; disabling it", var0.getClass().getSimpleName(), var1);
      bvophianfmxfommakaa.remove(var0);
      bxqegnymqbwnrqvpjqo = (com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv[])bvophianfmxfommakaa.toArray(
         bcudvbdttacvnqiwvuu
      );
      barmyywqevseuzkmjfd();
   }

   @Environment(EnvType.CLIENT)
   static final class benumylyzzmtucdkghr {
      boolean bcifyccxyqvmcodcekh;
   }

   @Environment(EnvType.CLIENT)
   private static final class bfxqezogxjgsojjjzvw {
      final class_2818 bdluwaykotlusfilabl;
      final int borvalxlozrjhuuxjgq;
      final com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv[] bcfpuxispeuznnnukaq;
      final com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.benumylyzzmtucdkghr bhcptxmfkkfatanvrjg = new com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.benumylyzzmtucdkghr();
      final List<com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv> bebkbgiicfwcoxzhjvh = new ArrayList();
      int bkqwgsrictoqtiazwbn;
      int bpskbznkvmhcbkdfnsl;

      bfxqezogxjgsojjjzvw(class_2818 var1, int var2, com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv[] var3) {
         this.bdluwaykotlusfilabl = var1;
         this.borvalxlozrjhuuxjgq = var2;
         this.bcfpuxispeuznnnukaq = var3;
      }

      boolean btaomodwytqnozbssan() {
         if (this.bhcptxmfkkfatanvrjg.bcifyccxyqvmcodcekh) {
            return true;
         } else {
            com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.benumylyzzmtucdkghr var1 = com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bqyxddazzmwxujpdztu;
            com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bqyxddazzmwxujpdztu = this.bhcptxmfkkfatanvrjg;

            boolean var4;
            try {
               boolean var2 = this.bowcxqfcmiqxuqqpbbc();
               if (var2) {
                  this.bhcptxmfkkfatanvrjg.bcifyccxyqvmcodcekh = true;
               }

               var4 = var2;
            } finally {
               com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bqyxddazzmwxujpdztu = var1;
            }

            return var4;
         }
      }

      private boolean bowcxqfcmiqxuqqpbbc() {
         class_2826[] var1 = this.bdluwaykotlusfilabl.method_12006();
         if (this.bkqwgsrictoqtiazwbn >= var1.length) {
            return true;
         } else {
            class_2826 var2 = var1[this.bkqwgsrictoqtiazwbn];
            if (this.bpskbznkvmhcbkdfnsl == 0) {
               this.bebkbgiicfwcoxzhjvh.clear();
               if (var2 != null && !var2.method_38292()) {
                  for (com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var6 : this.bcfpuxispeuznnnukaq) {
                     if (com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bvophianfmxfommakaa.contains(var6)
                        && var2.method_19523(var6::bkctflqpmnptkckehdv)) {
                        this.bebkbgiicfwcoxzhjvh.add(var6);
                     }
                  }
               }

               if (this.bebkbgiicfwcoxzhjvh.isEmpty()) {
                  this.bkqwgsrictoqtiazwbn++;
                  return this.bkqwgsrictoqtiazwbn >= var1.length;
               }
            }

            int var16 = Math.min(4096, this.bpskbznkvmhcbkdfnsl + 256);
            int var17 = this.bdluwaykotlusfilabl.method_12004().method_8326();
            int var18 = this.bdluwaykotlusfilabl.method_12004().method_8328();
            int var19 = this.borvalxlozrjhuuxjgq + this.bkqwgsrictoqtiazwbn << 4;

            while (this.bpskbznkvmhcbkdfnsl < var16 && !this.bhcptxmfkkfatanvrjg.bcifyccxyqvmcodcekh) {
               int var7 = this.bpskbznkvmhcbkdfnsl++;
               int var8 = var7 >> 8;
               int var9 = var7 & 15;
               int var10 = var7 >> 4 & 15;
               class_2680 var11 = var2.method_12254(var8, var9, var10);
               if (!var11.method_26215()) {
                  long var12 = class_2338.method_10064(var17 + var8, var19 + var9, var18 + var10);

                  for (com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var15 : this.bebkbgiicfwcoxzhjvh) {
                     if (var15.bkctflqpmnptkckehdv(var11)) {
                        com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(var15, var12, var11);
                     }
                  }
               }
            }

            if (this.bpskbznkvmhcbkdfnsl == 4096) {
               this.bpskbznkvmhcbkdfnsl = 0;
               this.bkqwgsrictoqtiazwbn++;
            }

            return this.bkqwgsrictoqtiazwbn >= var1.length;
         }
      }
   }

   @Environment(EnvType.CLIENT)
   public interface bkctflqpmnptkckehdv {
      boolean bkctflqpmnptkckehdv(class_2680 var1);

      void bkctflqpmnptkckehdv(long var1, class_2680 var3);

      void brtrqdjaojhkiehriqq(long var1);

      void bobwzwehhhdsnmvhjhg();

      default void benumylyzzmtucdkghr(long var1, LongPredicate var3) {
      }
   }
}
