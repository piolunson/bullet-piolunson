package com.bulletclient.client.util.cart;

import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public final class bfxqezogxjgsojjjzvw {
   private static final long bctezqsauyozqpmjyxy = 150000000L;
   private static final bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr bfkjofvbymmbflfawct = new bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr();
   private static Object owner;
   private static class_746 bqiqwgcwfiqfcqiznbm;
   private static class_1937 bwjvwpkahukjzyvuixd;
   private static bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv brqinhpiftzgvmmapel;
   private static int bratghvigbzehcrhtzy;
   private static long beaascbwaiokwtmbodo;
   private static float bsekpzhcytpaqhljfwe;
   private static float bbtwonteiwjwptxkbrc;

   private bfxqezogxjgsojjjzvw() {
   }

   public static void bkctflqpmnptkckehdv(Object var0, class_746 var1) {
      if (var0 != null) {
         if (!brtrqdjaojhkiehriqq(class_310.method_1551(), var1)) {
            if (owner == var0) {
               bupjcdexpmkvgzzrtxp();
            }
         } else if (owner != var0
            || bqiqwgcwfiqfcqiznbm != var1
            || bwjvwpkahukjzyvuixd != var1.method_73183()
            || brqinhpiftzgvmmapel != bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.COVER) {
            boolean var2 = owner != null && bqiqwgcwfiqfcqiznbm == var1 && bwjvwpkahukjzyvuixd == var1.method_73183();
            float var3 = var1.method_36454();
            float var4 = var1.method_36455();
            long var5 = System.nanoTime();
            float var7 = var2 ? bkctflqpmnptkckehdv(var3, var5) : var3;
            float var8 = var2 ? benumylyzzmtucdkghr(var4, var5) : var4;
            owner = var0;
            bqiqwgcwfiqfcqiznbm = var1;
            bwjvwpkahukjzyvuixd = var1.method_73183();
            brqinhpiftzgvmmapel = bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.COVER;
            bratghvigbzehcrhtzy = var1.field_6012;
            bfkjofvbymmbflfawct.btktsyzjpevueiiqpxe(var7, var8, var3, var4);
         }
      }
   }

   public static void benumylyzzmtucdkghr(Object var0, class_746 var1) {
      bkctflqpmnptkckehdv(var0, var1);
      if (bgwhwihbukxgcmfkmlw(var0, var1) && brqinhpiftzgvmmapel == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.COVER) {
         bratghvigbzehcrhtzy = var1.field_6012;
         bfkjofvbymmbflfawct.bygcbzhhqfasvdhrspw(var1.method_36454(), var1.method_36455());
      }
   }

   public static void bfxqezogxjgsojjjzvw(Object var0, class_746 var1) {
      if (bgwhwihbukxgcmfkmlw(var0, var1) && brqinhpiftzgvmmapel == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.COVER) {
         bfkjofvbymmbflfawct.bmmkgxmjvlxlvmqsszn(var1.method_36454(), var1.method_36455());
      }
   }

   public static void bvvjsfohvxmiundfxqx(Object var0, class_746 var1) {
      if (owner != null && var0 != null && var1 == bqiqwgcwfiqfcqiznbm && brqinhpiftzgvmmapel != bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.HANDOFF) {
         if (brtrqdjaojhkiehriqq(class_310.method_1551(), var1) && bfkjofvbymmbflfawct.bacbjxvwrfwnwjuceyl()) {
            bsekpzhcytpaqhljfwe = bfkjofvbymmbflfawct.bgwhohbsujpuiemlvcw(var1.method_36454());
            bbtwonteiwjwptxkbrc = bfkjofvbymmbflfawct.bcbqlqxprgilaoyqcgq(var1.method_36455());
            beaascbwaiokwtmbodo = System.nanoTime();
            brqinhpiftzgvmmapel = bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.HANDOFF;
         } else {
            bupjcdexpmkvgzzrtxp();
         }
      }
   }

   public static void bsxubcxqdnuuobulofm(Object var0, class_746 var1) {
      if (owner != null && owner == var0) {
         if (bqiqwgcwfiqfcqiznbm == var1 && brtrqdjaojhkiehriqq(class_310.method_1551(), var1)) {
            if (brqinhpiftzgvmmapel == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.COVER) {
               if (bfkjofvbymmbflfawct.bacbjxvwrfwnwjuceyl()) {
                  brqinhpiftzgvmmapel = bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.RETURN;
               } else {
                  bupjcdexpmkvgzzrtxp();
               }
            }
         } else {
            bupjcdexpmkvgzzrtxp();
         }
      }
   }

   public static void bcifyccxyqvmcodcekh(class_310 var0) {
      if (owner != null) {
         if (!brtrqdjaojhkiehriqq(var0, bqiqwgcwfiqfcqiznbm) || var0.field_1687 != bwjvwpkahukjzyvuixd) {
            bupjcdexpmkvgzzrtxp();
         } else if (brqinhpiftzgvmmapel == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.HANDOFF) {
            if (System.nanoTime() - beaascbwaiokwtmbodo >= 150000000L) {
               bupjcdexpmkvgzzrtxp();
            }
         } else {
            bwyxqucrouvbvtureoc var1 = bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb();
            if (var1 != null && var1 != owner) {
               bvvjsfohvxmiundfxqx(var1, bqiqwgcwfiqfcqiznbm);
            } else {
               if (brqinhpiftzgvmmapel == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.COVER && bqiqwgcwfiqfcqiznbm.field_6012 - bratghvigbzehcrhtzy > 3) {
                  bsxubcxqdnuuobulofm(owner, bqiqwgcwfiqfcqiznbm);
               }

               if (brqinhpiftzgvmmapel == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.RETURN && bqiqwgcwfiqfcqiznbm.field_6012 != bratghvigbzehcrhtzy) {
                  float var2 = bfkjofvbymmbflfawct.bgwhohbsujpuiemlvcw(bqiqwgcwfiqfcqiznbm.method_36454());
                  float var3 = bfkjofvbymmbflfawct.bcbqlqxprgilaoyqcgq(bqiqwgcwfiqfcqiznbm.method_36455());
                  bqiqwgcwfiqfcqiznbm.method_36456(var2);
                  bqiqwgcwfiqfcqiznbm.method_36457(var3);
                  bqiqwgcwfiqfcqiznbm.field_5982 = var2;
                  bqiqwgcwfiqfcqiznbm.field_6004 = var3;
                  bqiqwgcwfiqfcqiznbm.method_5847(var2);
                  bupjcdexpmkvgzzrtxp();
               }
            }
         }
      }
   }

   public static float bkctflqpmnptkckehdv(float var0, class_1937 var1, class_1297 var2) {
      return bkctflqpmnptkckehdv(var1, var2) ? bkctflqpmnptkckehdv(var0, System.nanoTime()) : var0;
   }

   public static float benumylyzzmtucdkghr(float var0, class_1937 var1, class_1297 var2) {
      return bkctflqpmnptkckehdv(var1, var2) ? benumylyzzmtucdkghr(var0, System.nanoTime()) : var0;
   }

   private static boolean bkctflqpmnptkckehdv(class_1937 var0, class_1297 var1) {
      return owner != null && var0 == bwjvwpkahukjzyvuixd && var1 == bqiqwgcwfiqfcqiznbm && brtrqdjaojhkiehriqq(class_310.method_1551(), bqiqwgcwfiqfcqiznbm);
   }

   private static boolean bgwhwihbukxgcmfkmlw(Object var0, class_746 var1) {
      return owner != null && owner == var0 && var1 == bqiqwgcwfiqfcqiznbm && var1 != null && var1.method_73183() == bwjvwpkahukjzyvuixd;
   }

   private static boolean brtrqdjaojhkiehriqq(class_310 var0, class_746 var1) {
      if (var0 != null
         && var1 != null
         && var0.field_1724 == var1
         && var0.field_1687 == var1.method_73183()
         && var0.method_1560() == var1
         && var1.method_5805()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
         com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi var2 = com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi.btscrllywmtuiyionwn();
         com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var3 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
         return (var2 == null || !var2.blnkycjhotsdbmeggss()) && (var3 == null || !var3.blnkycjhotsdbmeggss());
      } else {
         return false;
      }
   }

   private static float bkctflqpmnptkckehdv(float var0, long var1) {
      return brqinhpiftzgvmmapel == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.HANDOFF
         ? bsekpzhcytpaqhljfwe + class_3532.method_15393(var0 - bsekpzhcytpaqhljfwe) * buwpotudoctfmwsyugj(var1)
         : bfkjofvbymmbflfawct.bgwhohbsujpuiemlvcw(var0);
   }

   private static float benumylyzzmtucdkghr(float var0, long var1) {
      return brqinhpiftzgvmmapel == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.HANDOFF
         ? class_3532.method_16439(buwpotudoctfmwsyugj(var1), bbtwonteiwjwptxkbrc, var0)
         : bfkjofvbymmbflfawct.bcbqlqxprgilaoyqcgq(var0);
   }

   private static float buwpotudoctfmwsyugj(long var0) {
      float var2 = class_3532.method_15363((float)(var0 - beaascbwaiokwtmbodo) / 1.5E8F, 0.0F, 1.0F);
      return var2 * var2 * (3.0F - 2.0F * var2);
   }

   private static void bupjcdexpmkvgzzrtxp() {
      owner = null;
      bqiqwgcwfiqfcqiznbm = null;
      bwjvwpkahukjzyvuixd = null;
      brqinhpiftzgvmmapel = null;
      bfkjofvbymmbflfawct.btktsyzjpevueiiqpxe(0.0F, 0.0F, 0.0F, 0.0F);
   }

   static final class benumylyzzmtucdkghr {
      private float bidbmvkfdozzvjiwldw;
      private float bnbttbeuicwibqbhjxd;
      private float bbknooczreppbzqrbjh;
      private float bohztshchapngihytad;
      private boolean byrqsfkgxqcjusppdjw;

      void btktsyzjpevueiiqpxe(float var1, float var2, float var3, float var4) {
         this.bidbmvkfdozzvjiwldw = class_3532.method_15393(var1 - var3);
         this.bnbttbeuicwibqbhjxd = var2 - var4;
         this.byrqsfkgxqcjusppdjw = false;
      }

      void bygcbzhhqfasvdhrspw(float var1, float var2) {
         this.bbknooczreppbzqrbjh = this.bgwhohbsujpuiemlvcw(var1);
         this.bohztshchapngihytad = this.bcbqlqxprgilaoyqcgq(var2);
         this.byrqsfkgxqcjusppdjw = true;
      }

      void bmmkgxmjvlxlvmqsszn(float var1, float var2) {
         if (this.byrqsfkgxqcjusppdjw) {
            this.btktsyzjpevueiiqpxe(this.bbknooczreppbzqrbjh, this.bohztshchapngihytad, var1, var2);
         }
      }

      float bgwhohbsujpuiemlvcw(float var1) {
         return var1 + this.bidbmvkfdozzvjiwldw;
      }

      float bcbqlqxprgilaoyqcgq(float var1) {
         return class_3532.method_15363(var1 + this.bnbttbeuicwibqbhjxd, -90.0F, 90.0F);
      }

      boolean bacbjxvwrfwnwjuceyl() {
         return Math.abs(this.bidbmvkfdozzvjiwldw) > 1.0E-4F || Math.abs(this.bnbttbeuicwibqbhjxd) > 1.0E-4F;
      }
   }

   private static enum bkctflqpmnptkckehdv {
      COVER,
      RETURN,
      HANDOFF;
   }
}
