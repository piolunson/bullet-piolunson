package com.bulletclient.client.compat.anubis.util.seedscan;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.shorts.ShortArrayList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2338;

@Environment(EnvType.CLIENT)
public final class bfxqezogxjgsojjjzvw {
   public final int bsvsyyeetutftdxwhna;
   public final int bthtawwatzunohjcboz;
   private final long[] bcavbxjsceuvkdveuqu;
   private final int[] bzwlwebkzxgcqwrqbcd;
   private final short[] bttqquscpdvdungcqpv;
   private final bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr[] bitknbpkbmwvnlbxmcb;

   private bfxqezogxjgsojjjzvw(int var1, int var2, long[] var3, int[] var4, short[] var5, bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr[] var6) {
      this.bsvsyyeetutftdxwhna = var1;
      this.bthtawwatzunohjcboz = var2;
      this.bcavbxjsceuvkdveuqu = var3;
      this.bzwlwebkzxgcqwrqbcd = var4;
      this.bttqquscpdvdungcqpv = var5;
      this.bitknbpkbmwvnlbxmcb = var6;
   }

   static short bkctflqpmnptkckehdv(int var0, byte var1, boolean var2) {
      return (short)(var0 << 5 | var1 << 1 | (var2 ? 1 : 0));
   }

   public static byte bkctflqpmnptkckehdv(short var0) {
      return (byte)(var0 >> 1 & 15);
   }

   public static boolean benumylyzzmtucdkghr(short var0) {
      return (var0 & 1) != 0;
   }

   public int borvalxlozrjhuuxjgq(long var1) {
      return Arrays.binarySearch(this.bcavbxjsceuvkdveuqu, var1);
   }

   public int bkqwgsrictoqtiazwbn(int var1) {
      return this.bzwlwebkzxgcqwrqbcd[var1 + 1] - this.bzwlwebkzxgcqwrqbcd[var1];
   }

   public short bhxqotgssmnhsolyerz(int var1, int var2) {
      return this.bttqquscpdvdungcqpv[this.bzwlwebkzxgcqwrqbcd[var1] + var2];
   }

   public List<bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr> bjqqeimdrhocnvjgysu() {
      return Arrays.asList(this.bitknbpkbmwvnlbxmcb);
   }

   public int size() {
      return this.bcavbxjsceuvkdveuqu.length;
   }

   public long bpskbznkvmhcbkdfnsl(int var1) {
      return this.bcavbxjsceuvkdveuqu[var1];
   }

   public bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(int var1, int var2, boolean var3) {
      bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var4 = new bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(this.bsvsyyeetutftdxwhna, this.bthtawwatzunohjcboz);

      for (int var5 = 0; var5 < this.bcavbxjsceuvkdveuqu.length; var5++) {
         int var6 = class_2338.method_10071(this.bcavbxjsceuvkdveuqu[var5]);
         boolean var7 = var6 >= var1 && var6 <= var2;

         for (int var8 = this.bzwlwebkzxgcqwrqbcd[var5]; var8 < this.bzwlwebkzxgcqwrqbcd[var5 + 1]; var8++) {
            if (var7 || !var3 && !btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(bkctflqpmnptkckehdv(this.bttqquscpdvdungcqpv[var8]))) {
               var4.bkctflqpmnptkckehdv(this.bcavbxjsceuvkdveuqu[var5], this.bttqquscpdvdungcqpv[var8]);
            }
         }
      }

      for (bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var12 : this.bitknbpkbmwvnlbxmcb) {
         var4.bkctflqpmnptkckehdv(var12);
      }

      return var4.bskwywutpnxuphvwmiz();
   }

   @Environment(EnvType.CLIENT)
   public record benumylyzzmtucdkghr(int order, byte kind, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
      boolean contains(int var1, int var2, int var3) {
         return var1 >= this.minX && var1 <= this.maxX && var2 >= this.minY && var2 <= this.maxY && var3 >= this.minZ && var3 <= this.maxZ;
      }
   }

   @Environment(EnvType.CLIENT)
   static final class bkctflqpmnptkckehdv {
      final int bxajiwxjcwuknutexoc;
      final int byausphvnjwclqgiiyh;
      private final Long2ObjectOpenHashMap<ShortArrayList> blwntgtyuuprdfvuvpw = new Long2ObjectOpenHashMap();
      private final ArrayList<bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr> bsgyjixzcbjnxjywdwg = new ArrayList();

      bkctflqpmnptkckehdv(int var1, int var2) {
         this.bxajiwxjcwuknutexoc = var1;
         this.byausphvnjwclqgiiyh = var2;
      }

      void bkctflqpmnptkckehdv(long var1, short var3) {
         ((ShortArrayList)this.blwntgtyuuprdfvuvpw.computeIfAbsent(var1, var0 -> new ShortArrayList(2))).add(var3);
      }

      ShortArrayList bcfpuxispeuznnnukaq(long var1) {
         return (ShortArrayList)this.blwntgtyuuprdfvuvpw.get(var1);
      }

      void bkctflqpmnptkckehdv(bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var1) {
         this.bsgyjixzcbjnxjywdwg.add(var1);
      }

      List<bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr> bqjwpjxbnzfxjxhrate() {
         return this.bsgyjixzcbjnxjywdwg;
      }

      bfxqezogxjgsojjjzvw bskwywutpnxuphvwmiz() {
         long[] var1 = this.blwntgtyuuprdfvuvpw.keySet().toLongArray();
         Arrays.sort(var1);
         int[] var2 = new int[var1.length + 1];
         int var3 = 0;
         ObjectIterator var4 = this.blwntgtyuuprdfvuvpw.long2ObjectEntrySet().iterator();

         while (var4.hasNext()) {
            Entry var5 = (Entry)var4.next();
            var3 += ((ShortArrayList)var5.getValue()).size();
         }

         short[] var9 = new short[var3];
         int var10 = 0;

         for (int var6 = 0; var6 < var1.length; var6++) {
            var2[var6] = var10;
            ShortArrayList var7 = (ShortArrayList)this.blwntgtyuuprdfvuvpw.get(var1[var6]);

            for (int var8 = 0; var8 < var7.size(); var8++) {
               var9[var10++] = var7.getShort(var8);
            }
         }

         var2[var1.length] = var10;
         return new bfxqezogxjgsojjjzvw(
            this.bxajiwxjcwuknutexoc,
            this.byausphvnjwclqgiiyh,
            var1,
            var2,
            var9,
            (bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr[])this.bsgyjixzcbjnxjywdwg.toArray(new bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr[0])
         );
      }
   }
}
