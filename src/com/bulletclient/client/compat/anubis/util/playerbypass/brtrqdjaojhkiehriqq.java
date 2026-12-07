package com.bulletclient.client.compat.anubis.util.playerbypass;

import com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.nio.file.Path;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1132;
import net.minecraft.class_1923;
import net.minecraft.class_2596;
import net.minecraft.class_2672;
import net.minecraft.class_2676;
import net.minecraft.class_310;
import net.minecraft.class_5218;
import net.minecraft.class_638;
import net.minecraft.class_642;
import net.minecraft.class_6606;
import net.minecraft.class_746;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class brtrqdjaojhkiehriqq {
   private static final Logger bbshrdumqvgqoaapgtr = LoggerFactory.getLogger("Anubis");
   private static final Long2ObjectOpenHashMap<bfxqezogxjgsojjjzvw> bmcwtdnlmixwbawhqyq = new Long2ObjectOpenHashMap();
   private static final LongOpenHashSet byosxlxtlyeipcghiko = new LongOpenHashSet();
   private static final LongOpenHashSet bpadcngjyypvdcbmlwp = new LongOpenHashSet();
   static final int bsldkoarxoylvhlhgnp = 1;
   static final int bykvcgbspnnsftomkng = 2;
   private static final Long2IntOpenHashMap baahzvxzqtkomebjjuv = new Long2IntOpenHashMap();
   private static final int bekpocqwkhajtpegdyw = 250000;
   private static String bharakbazttioqmcbsc;
   private static final Long2ObjectOpenHashMap<bfxqezogxjgsojjjzvw> biszmgjbaqifqnvuhpj = new Long2ObjectOpenHashMap();
   private static final benumylyzzmtucdkghr bfbjjyvjcslsvoaeclb = new benumylyzzmtucdkghr();
   private static final bqvfnbleutdmpguxhqn bqigybncqogitgtjaon = bqvfnbleutdmpguxhqn.bykurqvtgscargricvr();
   private static class_638 btmvgclhmscfvbxrlxa;
   private static brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv bixfwsjrscfrhqkqoeq;
   private static long bqaaxmiiwrxzzcrliek;

   private brtrqdjaojhkiehriqq() {
   }

   public static void btewvctgzwuxdhjclwb() {
      bqaaxmiiwrxzzcrliek++;
      bmcwtdnlmixwbawhqyq.clear();
      byosxlxtlyeipcghiko.clear();
      bpadcngjyypvdcbmlwp.clear();
      biszmgjbaqifqnvuhpj.clear();
      baahzvxzqtkomebjjuv.clear();
      bfbjjyvjcslsvoaeclb.bobwzwehhhdsnmvhjhg();
      btmvgclhmscfvbxrlxa = null;
      bharakbazttioqmcbsc = null;
   }

   public static void btxykcrfqkgyotvisbe() {
      class_310 var0 = class_310.method_1551();
      bdmvtagzavpyabgrtov(var0);
      class_746 var1 = var0.field_1724;
      if (btmvgclhmscfvbxrlxa != null && var1 != null) {
         bfbjjyvjcslsvoaeclb.bkctflqpmnptkckehdv(
            btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1.method_31476()),
            brtrqdjaojhkiehriqq::bxxahpbipmllcftmlok,
            brtrqdjaojhkiehriqq::bpywisneejwqpwojmfi,
            bqigybncqogitgtjaon
         );
      }

      bqigybncqogitgtjaon.btbapyohvwquerlxebq();
   }

   public static void bdyoawrbljahdmcyqqi(class_2596<?> var0) {
      class_6606 var1;
      int var2;
      int var3;
      if (var0 instanceof class_2672 var4) {
         var3 = var4.method_11523();
         var2 = var4.method_11524();
         var1 = var4.method_38599();
      } else {
         if (!(var0 instanceof class_2676 var6)) {
            return;
         }

         var3 = var6.method_11558();
         var2 = var6.method_11554();
         var1 = var6.method_38600();
      }

      class_310 var7 = class_310.method_1551();
      class_638 var5 = var7.field_1687;
      bdmvtagzavpyabgrtov(var7);
      if (var5 != null && var1 != null) {
         if (var7.field_1724 != null && var7.field_1724.method_23318() < 0.0) {
            bfxqezogxjgsojjjzvw(var3, var2, var1, var5.method_32890(), var5.method_32891());
         } else {
            benumylyzzmtucdkghr(var3, var2, var1, var5.method_32890(), var5.method_32891());
         }

         bkctflqpmnptkckehdv(var3, var2, var1, var5.method_32890(), var5.method_32891());
         bqaaxmiiwrxzzcrliek++;
      }
   }

   private static void bkctflqpmnptkckehdv(int var0, int var1, class_6606 var2, int var3, int var4) {
      int var5 = bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var2, var3, var4);
      if (var5 != 0) {
         if (baahzvxzqtkomebjjuv.size() >= 250000) {
            baahzvxzqtkomebjjuv.clear();
         }

         long var6 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var0, var1);
         baahzvxzqtkomebjjuv.put(var6, baahzvxzqtkomebjjuv.get(var6) | var5);
      }
   }

   private static void bdmvtagzavpyabgrtov(class_310 var0) {
      class_638 var2 = var0.field_1687;
      if (var2 != btmvgclhmscfvbxrlxa) {
         bqaaxmiiwrxzzcrliek++;
         bmcwtdnlmixwbawhqyq.clear();
         byosxlxtlyeipcghiko.clear();
         bpadcngjyypvdcbmlwp.clear();
         biszmgjbaqifqnvuhpj.clear();
         bfbjjyvjcslsvoaeclb.bobwzwehhhdsnmvhjhg();
         btmvgclhmscfvbxrlxa = var2;
         bqigybncqogitgtjaon.bnugayxdmraxexqdpoh();
         if (var2 == null) {
            bqigybncqogitgtjaon.bhxqotgssmnhsolyerz(null, null);
         } else {
            String var3 = bvdpwmeksstpuskuqac(var0);
            String var1;
            String var4 = var3 + "\n" + (var1 = var2.method_27983().method_29177().toString());
            if (!var4.equals(bharakbazttioqmcbsc)) {
               baahzvxzqtkomebjjuv.clear();
               bharakbazttioqmcbsc = var4;
            }

            bqigybncqogitgtjaon.bhxqotgssmnhsolyerz(var3, var1);
         }
      }
   }

   private static String bvdpwmeksstpuskuqac(class_310 var0) {
      class_1132 var1 = var0.method_1576();
      if (var1 != null) {
         Path var3 = var1.method_27050(class_5218.field_24188).normalize().getFileName();
         return bqvfnbleutdmpguxhqn.bbjgobfpasslrdnzxnz(var3 == null ? "world" : var3.toString());
      } else {
         class_642 var2 = var0.method_1558();
         return bqvfnbleutdmpguxhqn.bcrjzecsrhrdfmjliwi(var2 == null ? null : var2.field_3761);
      }
   }

   private static void benumylyzzmtucdkghr(int var0, int var1, class_6606 var2, int var3, int var4) {
      long var8 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var0, var1);
      if (biszmgjbaqifqnvuhpj.containsKey(var8)) {
         bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var4);
      }

      bfxqezogxjgsojjjzvw var6;
      boolean var7 = (var6 = (bfxqezogxjgsojjjzvw)bmcwtdnlmixwbawhqyq.get(var8)) != null && bkctflqpmnptkckehdv(var8, var6);
      if (var6 == null || var6.byqqpbvyrdtmpaqyoyo != var3 || var6.blzmpndmmeqfuweqxec != var4) {
         var6 = new bfxqezogxjgsojjjzvw(var3, var4);
         bmcwtdnlmixwbawhqyq.put(var8, var6);
      }

      try {
         bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var2, var6);
      } catch (Throwable var13) {
         bbshrdumqvgqoaapgtr.error("Player Bypass light ingest failed for chunk {}, {}", new Object[]{var0, var1, var13});
         return;
      }

      boolean var11 = var6.bpbmvyjjasllmwxqosu();
      if (var11 && !bqigybncqogitgtjaon.bkctflqpmnptkckehdv(var8, var7)) {
         bmcwtdnlmixwbawhqyq.remove(var8);
      } else {
         int var5 = var11 ? bkctflqpmnptkckehdv(var8, var0, var1, var6) : 0;
         if (var11 && var5 != 0) {
            bpadcngjyypvdcbmlwp.add(var8);
         } else if (var11) {
            bpadcngjyypvdcbmlwp.remove(var8);
            if (bixfwsjrscfrhqkqoeq != null && byosxlxtlyeipcghiko.add(var8)) {
               bixfwsjrscfrhqkqoeq.bssjifcbliuubueddkh(var0, var1);
            }
         } else if (!byosxlxtlyeipcghiko.contains(var8)) {
            bmcwtdnlmixwbawhqyq.remove(var8);
            bpadcngjyypvdcbmlwp.remove(var8);
         }
      }
   }

   private static int bkctflqpmnptkckehdv(long var0, int var2, int var3, bfxqezogxjgsojjjzvw var4) {
      int var5 = baahzvxzqtkomebjjuv.get(var0);
      byte var6 = 0;

      for (int var7 = 1; var7 < var4.byqqpbvyrdtmpaqyoyo + 1; var7++) {
         if (bfxqezogxjgsojjjzvw.bvgzgwrclrwtmyyzdmz(var7, var4.blzmpndmmeqfuweqxec) && var4.bvfsbhtlrevzoewodss[var7] == bgwhwihbukxgcmfkmlw.ZEROED_PRESENT) {
            if (var7 < 32 && (var5 >>> var7 & 1) != 0) {
               var6 |= 1;
            } else {
               if (btmvgclhmscfvbxrlxa == null
                  || !bvvjsfohvxmiundfxqx.bvgzgwrclrwtmyyzdmz(btmvgclhmscfvbxrlxa, var2, var4.blzmpndmmeqfuweqxec + var7 - 1, var3)) {
                  return 0;
               }

               var6 |= 2;
            }
         }
      }

      return var6;
   }

   private static void bfxqezogxjgsojjjzvw(int var0, int var1, class_6606 var2, int var3, int var4) {
      long var5 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var0, var1);
      bfxqezogxjgsojjjzvw var7 = (bfxqezogxjgsojjjzvw)biszmgjbaqifqnvuhpj.get(var5);
      if (var7 == null || var7.byqqpbvyrdtmpaqyoyo != var3 || var7.blzmpndmmeqfuweqxec != var4) {
         var7 = new bfxqezogxjgsojjjzvw(var3, var4);
      }

      try {
         bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var2, var7);
      } catch (Throwable var9) {
         bbshrdumqvgqoaapgtr.error("Player Bypass light hold failed for chunk {}, {}", new Object[]{var0, var1, var9});
         return;
      }

      if (var7.bpbmvyjjasllmwxqosu() && bqigybncqogitgtjaon.bkctflqpmnptkckehdv(var5, false)) {
         biszmgjbaqifqnvuhpj.put(var5, var7);
      } else {
         biszmgjbaqifqnvuhpj.remove(var5);
      }
   }

   public static void bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var0) {
      bixfwsjrscfrhqkqoeq = var0;
   }

   public static Long2ObjectMap<bfxqezogxjgsojjjzvw> bdouxrpiozhfqfxdiem() {
      return bmcwtdnlmixwbawhqyq;
   }

   public static long bmbgtfexqjmlowzobzx() {
      return bqaaxmiiwrxzzcrliek;
   }

   public static boolean boywqhgueiwfaisthrc(long var0) {
      return bpadcngjyypvdcbmlwp.contains(var0);
   }

   public static boolean bkctflqpmnptkckehdv(long var0, bfxqezogxjgsojjjzvw var2) {
      return byosxlxtlyeipcghiko.contains(var0) || var2.bpbmvyjjasllmwxqosu();
   }

   public static boolean buildzptucejjuytrjl(long var0) {
      bfxqezogxjgsojjjzvw var2 = (bfxqezogxjgsojjjzvw)bmcwtdnlmixwbawhqyq.get(var0);
      return var2 != null && bkctflqpmnptkckehdv(var0, var2);
   }

   private static boolean bpywisneejwqpwojmfi(long var0) {
      return buildzptucejjuytrjl(var0) || biszmgjbaqifqnvuhpj.containsKey(var0);
   }

   private static boolean bxxahpbipmllcftmlok(long var0) {
      return btmvgclhmscfvbxrlxa != null && btmvgclhmscfvbxrlxa.method_2935().method_12123(class_1923.method_8325(var0), class_1923.method_8332(var0));
   }

   @FunctionalInterface
   @Environment(EnvType.CLIENT)
   public interface bkctflqpmnptkckehdv {
      void bssjifcbliuubueddkh(int var1, int var2);
   }
}
