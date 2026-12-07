package com.bulletclient.client.compat.anubis.util.seedscan;

import it.unimi.dsi.fastutil.longs.Long2ByteMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.shorts.ShortArrayList;
import java.util.Iterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2338;

@Environment(EnvType.CLIENT)
public final class bgwhwihbukxgcmfkmlw {
   private static final ThreadLocal<bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv> bqgciqulrwftegoijjj = ThreadLocal.withInitial(
      bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv::new
   );

   private bgwhwihbukxgcmfkmlw() {
   }

   static boolean bkctflqpmnptkckehdv(byte var0) {
      return btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(var0) || var0 == 11;
   }

   static boolean bkctflqpmnptkckehdv(bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var0, byte var1, int var2, int var3, int var4) {
      byte var5 = var0.btktsyzjpevueiiqpxe(var2, var3, var4);
      if (var5 == 15) {
         return true;
      } else {
         boolean var6 = bkctflqpmnptkckehdv(var1);
         return var5 != 11 ? var6 != btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(var5) : !var6 || var1 != 11 && !var0.btewvctgzwuxdhjclwb(var2, var3, var4);
      }
   }

   static boolean benumylyzzmtucdkghr(bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var0, byte var1, int var2, int var3, int var4) {
      byte var5 = var0.btktsyzjpevueiiqpxe(var2, var3, var4);
      return var5 == 15 ? true : var1 == 0 != (var5 == 0) || bkctflqpmnptkckehdv(var0, var1, var2, var3, var4);
   }

   public static com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bssjifcbliuubueddkh var0, int var1, int var2, bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var3
   ) {
      bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw var4 = new bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw(var0, var1, var2, var3);
      Iterator var5 = var0.blktsufochzcejrakav().iterator();

      while (var5.hasNext()) {
         bqvfnbleutdmpguxhqn var6;
         var4.bvazrrsbjmxoignupan = var6 = (bqvfnbleutdmpguxhqn)var5.next();
         brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var7 = brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var6, var1, var2, var4);
         ObjectIterator var8 = var7.bxupjwhopfmoljflmka.long2ByteEntrySet().fastIterator();

         while (var8.hasNext()) {
            Entry var9 = (Entry)var8.next();
            var4.bejswvnklbtwrlekiiv
               .bkctflqpmnptkckehdv(
                  var9.getLongKey(),
                  com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(
                     var6.order(), var6.kind(), var9.getByteValue() == 2
                  )
               );
         }

         if (var7.bmuyqnbkrmiyvevygup()) {
            int[] var10 = var7.bjikswzugyxptuioqxe();
            var4.bejswvnklbtwrlekiiv
               .bkctflqpmnptkckehdv(
                  new com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr(
                     var6.order(), var6.kind(), var10[0], var10[1], var10[2], var10[3], var10[4], var10[5]
                  )
               );
         }
      }

      return var4.bejswvnklbtwrlekiiv.bskwywutpnxuphvwmiz();
   }

   @Environment(EnvType.CLIENT)
   public interface benumylyzzmtucdkghr {
      btktsyzjpevueiiqpxe terrain(int var1, int var2);

      bsxubcxqdnuuobulofm bxncoqjatpdqxpxgouc(int var1, int var2);

      boolean bhchzcpptyvoksmewkr(int var1, int var2, int var3);

      byte btktsyzjpevueiiqpxe(int var1, int var2, int var3);

      boolean btewvctgzwuxdhjclwb(int var1, int var2, int var3);
   }

   @Environment(EnvType.CLIENT)
   private static final class bfxqezogxjgsojjjzvw implements brtrqdjaojhkiehriqq.benumylyzzmtucdkghr {
      final bssjifcbliuubueddkh brkwxcdpesihpzixbgg;
      final int bhngdqnrfdocvdcxepc;
      final int bgxgmbjmhwcoyiatwbq;
      final bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr bcwiqzbfjuhkeiuppar;
      final btktsyzjpevueiiqpxe[] brmdsxgcmfephelricg = new btktsyzjpevueiiqpxe[9];
      final bsxubcxqdnuuobulofm[] bocqeeqjkauaaqevnhc = new bsxubcxqdnuuobulofm[9];
      final com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv bejswvnklbtwrlekiiv;
      final bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv bpxyjtngrsdxkqaybec = (bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)bgwhwihbukxgcmfkmlw.bqgciqulrwftegoijjj
         .get();
      final int bfcpjdticdtmctwnpnu;
      final int bokpsualpwyfjcxbdyk;
      final int bkkwfcquxgundvotqpx;
      bqvfnbleutdmpguxhqn bvazrrsbjmxoignupan;

      bfxqezogxjgsojjjzvw(bssjifcbliuubueddkh var1, int var2, int var3, bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var4) {
         this.brkwxcdpesihpzixbgg = var1;
         this.bhngdqnrfdocvdcxepc = var2;
         this.bgxgmbjmhwcoyiatwbq = var3;
         this.bcwiqzbfjuhkeiuppar = var4;
         this.bejswvnklbtwrlekiiv = new com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var2, var3);

         for (int var5 = -1; var5 <= 1; var5++) {
            for (int var6 = -1; var6 <= 1; var6++) {
               this.brmdsxgcmfephelricg[(var5 + 1) * 3 + var6 + 1] = var4.terrain(var2 + var5, var3 + var6);
               this.bocqeeqjkauaaqevnhc[(var5 + 1) * 3 + var6 + 1] = var4.bxncoqjatpdqxpxgouc(var2 + var5, var3 + var6);
            }
         }

         this.bfcpjdticdtmctwnpnu = ++this.bpxyjtngrsdxkqaybec.bjwirwqbezekgcvyzmn;
         this.bokpsualpwyfjcxbdyk = var2 - 1 << 4;
         this.bkkwfcquxgundvotqpx = var3 - 1 << 4;
      }

      private int bxdqzobyltkxlokvcvp(int var1, int var2) {
         int var3 = (var1 >> 4) - this.bhngdqnrfdocvdcxepc;
         int var4 = (var2 >> 4) - this.bgxgmbjmhwcoyiatwbq;
         if (var3 >= -1 && var3 <= 1 && var4 >= -1 && var4 <= 1) {
            return (var3 + 1) * 3 + var4 + 1;
         } else {
            throw new IllegalStateException("read outside the 3x3 chunks at " + var1 + ", " + var2);
         }
      }

      private btktsyzjpevueiiqpxe terrain(int var1, int var2) {
         return this.brmdsxgcmfephelricg[this.bxdqzobyltkxlokvcvp(var1, var2)];
      }

      private byte bdyoawrbljahdmcyqqi(int var1, int var2, int var3) {
         int var4 = var3 - this.bkkwfcquxgundvotqpx;
         int var5 = var1 - this.bokpsualpwyfjcxbdyk;
         int var6 = ((var2 - -64) * 48 + var4) * 48 + var5;
         if (this.bpxyjtngrsdxkqaybec.booiybztoymqkkafmnm[var6] == this.bfcpjdticdtmctwnpnu) {
            return this.bpxyjtngrsdxkqaybec.bwgxbwumvrtziiufqyd[var6];
         } else {
            byte var7 = this.terrain(var1, var3).kind(var1, var2, var3);
            int var8 = btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(var7) ? 1 : 0;
            boolean var9 = bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv(this.bcwiqzbfjuhkeiuppar, var7, var1, var2, var3);
            int var10 = var9 ? 2 : var8;
            int var11 = var10;
            if (var10 == 1 && this.bcwiqzbfjuhkeiuppar.bhchzcpptyvoksmewkr(var1, var2, var3)) {
               var11 = 2;
            }

            int var12 = bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr(this.bcwiqzbfjuhkeiuppar, var7, var1, var2, var3) ? 2 : (var7 == 0 ? 1 : 0);
            byte var13 = (byte)(var11 | var10 << 2 | var12 << 4);
            this.bpxyjtngrsdxkqaybec.booiybztoymqkkafmnm[var6] = this.bfcpjdticdtmctwnpnu;
            this.bpxyjtngrsdxkqaybec.bwgxbwumvrtziiufqyd[var6] = var13;
            return var13;
         }
      }

      @Override
      public long seed() {
         return this.brkwxcdpesihpzixbgg.bnmugwrmwwmtfezmlwr;
      }

      @Override
      public int bduerghvnfxovuowvek(int var1, int var2) {
         return this.bocqeeqjkauaaqevnhc[this.bxdqzobyltkxlokvcvp(var1, var2)].bjbuqboszjjecjhwvtr(var1, var2);
      }

      @Override
      public int barmyywqevseuzkmjfd(int var1, int var2) {
         return this.bocqeeqjkauaaqevnhc[this.bxdqzobyltkxlokvcvp(var1, var2)].bupjcdexpmkvgzzrtxp(var1, var2);
      }

      @Override
      public byte bzkstwxwvmfnbzwwxya(int var1, int var2, int var3) {
         int var5;
         if (this.bvazrrsbjmxoignupan.drawsOnTerrain()) {
            var5 = this.bdyoawrbljahdmcyqqi(var1, var2, var3) & 3;
            if (var5 == 1 && this.bhxqotgssmnhsolyerz(var1, var2, var3)) {
               var5 = 2;
            }
         } else if (this.bvazrrsbjmxoignupan.discard() > 0.0F) {
            var5 = (byte)(this.bdyoawrbljahdmcyqqi(var1, var2, var3) >> 2 & 3);
         } else {
            var5 = btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(this.terrain(var1, var3).kind(var1, var2, var3)) ? 1 : 0;
         }

         ShortArrayList var4;
         if ((var4 = this.bejswvnklbtwrlekiiv.bcfpuxispeuznnnukaq(class_2338.method_10064(var1, var2, var3))) != null) {
            for (int var6 = 0; var6 < var4.size(); var6++) {
               short var7 = var4.getShort(var6);
               if (!btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var7))) {
                  var5 = com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr(var7) && var5 != 0 ? 2 : 0;
               }
            }
         }

         return (byte)var5;
      }

      private boolean bhxqotgssmnhsolyerz(int var1, int var2, int var3) {
         for (com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var5 : this.bejswvnklbtwrlekiiv.bqjwpjxbnzfxjxhrate()) {
            if (!btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(var5.kind()) && var5.contains(var1, var2, var3)) {
               return true;
            }
         }

         return false;
      }

      @Override
      public byte bjbuqboszjjecjhwvtr(int var1, int var2, int var3) {
         if (var2 >= -64 && var2 <= 319) {
            if (this.bvazrrsbjmxoignupan.discard() > 0.0F) {
               return (byte)(this.bdyoawrbljahdmcyqqi(var1, var2, var3) >> 4 & 3);
            } else {
               return (byte)(this.terrain(var1, var3).kind(var1, var2, var3) == 0 ? 1 : 0);
            }
         } else {
            return 1;
         }
      }

      @Override
      public boolean bkctflqpmnptkckehdv(bqvfnbleutdmpguxhqn var1, int var2, int var3, int var4) {
         return var1.biomes() == null || var1.inBiome(this.brkwxcdpesihpzixbgg.barmyywqevseuzkmjfd(var2, var3, var4));
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class bkctflqpmnptkckehdv {
      static final int buytcixyopekqravhsl = 884736;
      final int[] booiybztoymqkkafmnm = new int[884736];
      final byte[] bwgxbwumvrtziiufqyd = new byte[884736];
      int bjwirwqbezekgcvyzmn;
   }
}
