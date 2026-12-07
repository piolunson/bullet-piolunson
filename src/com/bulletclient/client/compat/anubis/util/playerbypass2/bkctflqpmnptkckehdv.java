package com.bulletclient.client.compat.anubis.util.playerbypass2;

import com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe;
import it.unimi.dsi.fastutil.ints.Int2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.Int2DoubleMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_10264;
import net.minecraft.class_10583;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1311;
import net.minecraft.class_1314;
import net.minecraft.class_1540;
import net.minecraft.class_1542;
import net.minecraft.class_1606;
import net.minecraft.class_1657;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2604;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2663;
import net.minecraft.class_2680;
import net.minecraft.class_2684;
import net.minecraft.class_2726;
import net.minecraft.class_2739;
import net.minecraft.class_2741;
import net.minecraft.class_2744;
import net.minecraft.class_2775;
import net.minecraft.class_310;
import net.minecraft.class_3481;
import net.minecraft.class_5321;
import net.minecraft.class_5955;
import net.minecraft.class_6025;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_8111;
import net.minecraft.class_8143;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv {
   private static final int bjirxafcufauqzhtrcc = 6;
   private static final long bqjyjutkvgvbxheycpz = 1000000000L;
   private static final long beihmnnmuzbqtncwcvn = 3000000000L;
   private static final long bgjtqotonuytpxtfvxi = 2000000000L;
   private static final long bkupfmaqqwrdhvxhndp = 60000000000L;
   private static final long bbqvvzhiginufktzlsu = 2000000000L;
   private static final long bbdtuwbgarlpztfgaxf = 3000000000L;
   private static final long byuvywmvsbiexbmypkp = 3000000000L;
   private static final long bgdshvvloldoadaocef = 40000000000L;
   private static final int bzlkkiarvrostuadqei = 32;
   private static final double bcmkpswregskeqcifbl = 1.0E-4;
   private static final double bzzakxdhzyvsnqyldcd = 64.0;
   private static final double bqzhtvfbshyxhuzudjg = 900.0;
   private static final double byoectrtymiexqdyfrd = 24.0;
   private static final double bvxrigmfcvteebgtoyh = 0.5;
   private static final float biltuxdmsxvijqyoxan = 0.05F;
   private static final float bknrlhapzikgueeqksy = 4.0F;
   private static final float buidtmvolmwrbzbyxfb = 10.0F;
   private static final int bplmfjlkzuytppxyczu = 0;
   private static final int bmuuvbhlaslomsdeyks = 1;
   private static final Set<class_2248> buemkuaruwwchramfnj = Set.of(
      class_2246.field_10424,
      class_2246.field_10029,
      class_2246.field_10211,
      class_2246.field_10108,
      class_2246.field_46283,
      class_2246.field_46282,
      class_2246.field_10477,
      class_2246.field_10036,
      class_2246.field_22089,
      class_2246.field_10251,
      class_2246.field_10559,
      class_2246.field_10021,
      class_2246.field_10528
   );
   private static final Set<class_2248> btiepzoqoqetuoseypu = Set.of(
      class_2246.field_10477, class_2246.field_10036, class_2246.field_22089, class_2246.field_10195, class_2246.field_43230, class_2246.field_37575
   );
   private static boolean bbyqkpbgykuxfyclqxa;
   private static int btwgvfyemkrvopwjror = -1;
   private static int bunwilgfxpnagnelzyy = -1;
   private static int bxytpnzzngcxnehbjye;
   private static int bupfepsjcoyshwasbwd;
   private static boolean bohjrunpvixwsysgnkv = true;
   private static long bvkcrrnfldfzjjxzesp = 30000000000L;
   private static int bujdxdzcbjmbjqnopdv;
   private static int bthbazappfhsqhgholr;
   private static class_5321<class_1937> dimension;
   private static long blsprityqlhegvkfskm;
   private static long bgknwzavqkptyiljqvm;
   private static double bxxkpkayzulcntystie;
   private static double bkywfhgvjsedtqzyueu;
   private static double beqhxlxacfrsgqvcrdy;
   private static double bvhsxdozachtiusgkgd;
   private static boolean bsuybibosflxwhdluau;
   private static boolean bdsefxtdpiataujglcm;
   private static long bfpuhhiitgqiidvfpgt = Long.MIN_VALUE;
   private static int bipmfgdatvqyvvyfhjy = -1;
   private static final Long2ObjectOpenHashMap<com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv> bxuxvaetofitkvimkve = new Long2ObjectOpenHashMap();
   private static final Int2ObjectOpenHashMap<com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx> bvdnqwqadwnzoqfzyjr = new Int2ObjectOpenHashMap();
   private static final Long2ObjectOpenHashMap<com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx> bbnxurtveroiwteomzp = new Long2ObjectOpenHashMap();
   private static final Long2LongOpenHashMap bssmaxbydtuitdoydhg = new Long2LongOpenHashMap();
   private static final Int2LongOpenHashMap bzpgksvhbquotikblym = new Int2LongOpenHashMap();
   private static final Int2LongOpenHashMap bfrugnukmsjewbzvphg = new Int2LongOpenHashMap();
   private static final Map<class_5321<class_1937>, LongOpenHashSet> btomtpssbdfyhbqqxih = new HashMap();
   private static LongOpenHashSet brsjzngeujcouooegos = new LongOpenHashSet();
   private static final Int2DoubleOpenHashMap bscnexyoapxnwhjtcif = new Int2DoubleOpenHashMap();
   private static final Int2ObjectOpenHashMap<long[]> bimvtuyprddbhxufgeb = new Int2ObjectOpenHashMap();
   private static final Int2LongOpenHashMap btlbqduvnncjyapzawj = new Int2LongOpenHashMap();
   private static final LongOpenHashSet bvtoxwedbcnnpdhbire = new LongOpenHashSet();
   private static final ArrayDeque<com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw> bexxhulxeynhrqocmcp = new ArrayDeque();

   private bkctflqpmnptkckehdv() {
   }

   public static void bkctflqpmnptkckehdv(boolean var0, int var1, int var2, boolean var3, int var4) {
      if (bbyqkpbgykuxfyclqxa && !var0) {
         bupjcdexpmkvgzzrtxp();
      }

      bbyqkpbgykuxfyclqxa = var0;
      bxytpnzzngcxnehbjye = var1;
      bupfepsjcoyshwasbwd = var2;
      bohjrunpvixwsysgnkv = var3;
      bvkcrrnfldfzjjxzesp = Math.max(1, var4) * 1000000000L;
   }

   public static void bupjcdexpmkvgzzrtxp() {
      bjuxukgylcsbedognww();
      btomtpssbdfyhbqqxih.clear();
      brsjzngeujcouooegos = new LongOpenHashSet();
      if (dimension != null) {
         btomtpssbdfyhbqqxih.put(dimension, brsjzngeujcouooegos);
      }
   }

   private static void bjuxukgylcsbedognww() {
      bxuxvaetofitkvimkve.clear();
      bvdnqwqadwnzoqfzyjr.clear();
      bbnxurtveroiwteomzp.clear();
      bzpgksvhbquotikblym.clear();
      bfrugnukmsjewbzvphg.clear();
      bscnexyoapxnwhjtcif.clear();
      bimvtuyprddbhxufgeb.clear();
      btlbqduvnncjyapzawj.clear();
      bvtoxwedbcnnpdhbire.clear();
      bexxhulxeynhrqocmcp.clear();
      bsuybibosflxwhdluau = false;
      bdsefxtdpiataujglcm = false;
      bfpuhhiitgqiidvfpgt = Long.MIN_VALUE;
      bipmfgdatvqyvvyfhjy = -1;
   }

   public static int bygpzahkczefkkmewur() {
      return bthbazappfhsqhgholr;
   }

   public static int bjosjdfhwlnzargvjfx() {
      return bunwilgfxpnagnelzyy;
   }

   public static int bkhrarxwflnakigjrqi() {
      int var0 = bxytpnzzngcxnehbjye > 0 ? bxytpnzzngcxnehbjye : (btwgvfyemkrvopwjror > 0 ? btwgvfyemkrvopwjror : 5);
      return Math.max(1, Math.min(var0, bybdmbyuaazegriicty() - 3 - bupfepsjcoyshwasbwd));
   }

   public static int bybdmbyuaazegriicty() {
      int var0 = class_310.method_1551().field_1690.method_38521();
      return bunwilgfxpnagnelzyy > 0 ? Math.min(bunwilgfxpnagnelzyy, var0) : var0;
   }

   public static int bazvxmnmahfyotnzltp() {
      return bkhrarxwflnakigjrqi() + 2 + bupfepsjcoyshwasbwd;
   }

   public static Long2ObjectMap<com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv> brqxymwzqqbcxguwrbl() {
      return bxuxvaetofitkvimkve;
   }

   public static LongOpenHashSet bxwyxoqcyrutjkuwgju() {
      return bvtoxwedbcnnpdhbire;
   }

   public static com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw brnzslnirpznmwvrbev() {
      return (com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw)bexxhulxeynhrqocmcp.poll();
   }

   public static void beyzjmqvivnzbhleogc() {
      bexxhulxeynhrqocmcp.clear();
   }

   public static boolean bsuyzaoqwgswiuksfin() {
      class_746 var0 = class_310.method_1551().field_1724;
      return bbddbjsdejmpxqyokhn() < bgknwzavqkptyiljqvm || var0 != null && var0.method_23318() < 0.0;
   }

   public static long bbddbjsdejmpxqyokhn() {
      return System.nanoTime();
   }

   static float boqdqcsleionnxvtguc(long var0) {
      return (float)Math.exp(-var0 / bvkcrrnfldfzjjxzesp);
   }

   public static void bkctflqpmnptkckehdv(int var0, int var1, class_5321<class_1937> var2) {
      btwgvfyemkrvopwjror = var0;
      bunwilgfxpnagnelzyy = var1;
      bthbazappfhsqhgholr++;
      dimension = var2;
      bssmaxbydtuitdoydhg.clear();
      bupjcdexpmkvgzzrtxp();
      bscbsoeskdkygfawxam();
   }

   public static void bvvjsfohvxmiundfxqx(class_5321<class_1937> var0) {
      bscbsoeskdkygfawxam();
      if (!var0.equals(dimension)) {
         dimension = var0;
         bssmaxbydtuitdoydhg.clear();
         bjuxukgylcsbedognww();
         brsjzngeujcouooegos = (LongOpenHashSet)btomtpssbdfyhbqqxih.computeIfAbsent(var0, var0x -> new LongOpenHashSet());
      }
   }

   public static void bdqzlcmwkbbevfmrztw() {
      bscbsoeskdkygfawxam();
   }

   public static void bcifyccxyqvmcodcekh(int var0) {
      btwgvfyemkrvopwjror = var0;
   }

   public static void bdluwaykotlusfilabl(int var0) {
      bunwilgfxpnagnelzyy = var0;
   }

   public static void btktsyzjpevueiiqpxe(int var0, int var1) {
      if (bbyqkpbgykuxfyclqxa) {
         bssmaxbydtuitdoydhg.put(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var0, var1), bbddbjsdejmpxqyokhn());
      }
   }

   public static void bkctflqpmnptkckehdv(class_2684 var0) {
      if (bbyqkpbgykuxfyclqxa) {
         class_638 var2 = class_310.method_1551().field_1687;
         if (var2 != null) {
            class_1297 var3 = var0.method_11645(var2);
            if (var3 != null) {
               boolean var1 = var0.method_22826() && (var0.method_36150() != 0 || var0.method_36151() != 0 || var0.method_36152() != 0);
               if (var1 || var0.method_11652()) {
                  btlbqduvnncjyapzawj.put(var3.method_5628(), bbddbjsdejmpxqyokhn());
               }

               if (var1) {
                  bkctflqpmnptkckehdv(var3, com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.MOVE, 0);
               } else if (var0.method_11652()) {
                  bkctflqpmnptkckehdv(var3, com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.HEAD, 0);
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_10264 var0) {
      if (bbyqkpbgykuxfyclqxa) {
         class_638 var1 = class_310.method_1551().field_1687;
         if (var1 != null) {
            class_1297 var2 = var1.method_8469(var0.comp_3223());
            if (var2 instanceof class_1309) {
               if (!(var2.method_73189().method_1025(var0.comp_3224().comp_3148()) < 1.0E-4)) {
                  btlbqduvnncjyapzawj.put(var2.method_5628(), bbddbjsdejmpxqyokhn());
                  bkctflqpmnptkckehdv(var2, com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.MOVE, 0);
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_2726 var0) {
      if (bbyqkpbgykuxfyclqxa) {
         class_638 var1 = class_310.method_1551().field_1687;
         if (var1 != null) {
            class_1297 var2 = var0.method_11786(var1);
            if (var2 != null) {
               btlbqduvnncjyapzawj.put(var2.method_5628(), bbddbjsdejmpxqyokhn());
               bkctflqpmnptkckehdv(var2, com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.HEAD, 0);
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_2739 var0) {
      if (bbyqkpbgykuxfyclqxa) {
         class_638 var1 = class_310.method_1551().field_1687;
         if (var1 != null) {
            if (bbddbjsdejmpxqyokhn() - bzpgksvhbquotikblym.getOrDefault(var0.comp_1127(), -4611686018427387904L) >= 2000000000L) {
               class_1297 var2 = var1.method_8469(var0.comp_1127());
               if (var2 != null) {
                  btlbqduvnncjyapzawj.put(var2.method_5628(), bbddbjsdejmpxqyokhn());
                  bkctflqpmnptkckehdv(var2, com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.STATE, 0);
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_2663 var0) {
      if (bbyqkpbgykuxfyclqxa) {
         class_638 var1 = class_310.method_1551().field_1687;
         if (var1 != null) {
            class_1297 var2 = var0.method_11469(var1);
            if (var2 != null) {
               btlbqduvnncjyapzawj.put(var2.method_5628(), bbddbjsdejmpxqyokhn());
               bkctflqpmnptkckehdv(var2, com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.EVENT, 0);
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_2744 var0) {
      if (bbyqkpbgykuxfyclqxa) {
         class_638 var1 = class_310.method_1551().field_1687;
         if (var1 != null) {
            if (bbddbjsdejmpxqyokhn() - bzpgksvhbquotikblym.getOrDefault(var0.method_11820(), -4611686018427387904L) >= 2000000000L) {
               class_1297 var2 = var1.method_8469(var0.method_11820());
               if (var2 != null) {
                  btlbqduvnncjyapzawj.put(var2.method_5628(), bbddbjsdejmpxqyokhn());
                  bkctflqpmnptkckehdv(var2, com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.EQUIP, 0);
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_8143 var0) {
      if (bbyqkpbgykuxfyclqxa) {
         class_310 var1 = class_310.method_1551();
         class_638 var2 = var1.field_1687;
         class_746 var3 = var1.field_1724;
         if (var2 != null && var3 != null) {
            class_6880 var4 = var0.comp_1268();
            if (!var4.method_40225(class_8111.field_42353) && !var4.method_40225(class_8111.field_42355) && !var4.method_40225(class_8111.field_42358)) {
               class_1297 var5 = var2.method_8469(var0.comp_1267());
               if (var5 != null) {
                  int var6 = var0.comp_1269();
                  if (var4.method_40225(class_8111.field_42320) && var6 >= 0 && var6 != var3.method_5628() && var2.method_8469(var6) == null) {
                     bkctflqpmnptkckehdv(var5.method_24515(), "Hidden Attacker hit " + benumylyzzmtucdkghr(var5.method_5864()));
                  }

                  btlbqduvnncjyapzawj.put(var5.method_5628(), bbddbjsdejmpxqyokhn());
                  bkctflqpmnptkckehdv(var5, com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.HURT, 0);
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_2775 var0) {
      if (bbyqkpbgykuxfyclqxa) {
         class_310 var1 = class_310.method_1551();
         class_638 var2 = var1.field_1687;
         class_746 var3 = var1.field_1724;
         if (var2 != null && var3 != null) {
            int var4 = var0.method_11912();
            if (var4 != var3.method_5628()) {
               class_1297 var5 = var2.method_8469(var0.method_11915());
               if (var5 != null) {
                  class_1297 var6 = var2.method_8469(var4);
                  if (var6 == null) {
                     String var7;
                     if (var5 instanceof class_1542 var8) {
                        var7 = class_7923.field_41178.method_10221(var8.method_6983().method_7909()).method_12832();
                     } else {
                        var7 = benumylyzzmtucdkghr(var5.method_5864());
                     }

                     bkctflqpmnptkckehdv(var5.method_24515(), "Hidden Pickup " + var7);
                  } else if (!(var6 instanceof class_1657)) {
                     btlbqduvnncjyapzawj.put(var6.method_5628(), bbddbjsdejmpxqyokhn());
                     bkctflqpmnptkckehdv(var6, com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.EVENT, 0);
                  }
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_2604 var0) {
      if (bbyqkpbgykuxfyclqxa) {
         long var1 = bbddbjsdejmpxqyokhn();
         bzpgksvhbquotikblym.put(var0.method_11167(), var1);
         btlbqduvnncjyapzawj.put(var0.method_11167(), var1);
         class_1299 var3 = var0.method_11169();
         if (var3 != class_1299.field_6097) {
            class_2338 var4 = class_2338.method_49637(var0.method_11175(), var0.method_11174(), var0.method_11176());
            if (var3 == class_1299.field_6112) {
               bimvtuyprddbhxufgeb.put(var0.method_11167(), new long[]{var4.method_10063(), var1});
            } else if (bfxqezogxjgsojjjzvw(var3) && !bbjludtzcdgsktxphxe()) {
               if (bkctflqpmnptkckehdv(var0.method_11175(), var0.method_11176(), var3)) {
                  if (bqvfnbleutdmpguxhqn(var4)) {
                     int var5 = var0.method_11167();
                     bkctflqpmnptkckehdv(
                        var4,
                        com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.SPAWN,
                        bvvjsfohvxmiundfxqx(var3),
                        () -> borvalxlozrjhuuxjgq(var5),
                        () -> benumylyzzmtucdkghr(var3)
                     );
                  }
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(IntList var0) {
      if (bbyqkpbgykuxfyclqxa) {
         class_638 var1 = class_310.method_1551().field_1687;
         if (var1 != null) {
            long var2 = bbddbjsdejmpxqyokhn();
            boolean var4 = bbjludtzcdgsktxphxe();

            for (int var5 = 0; var5 < var0.size(); var5++) {
               int var7 = var0.getInt(var5);
               long[] var8 = (long[])bimvtuyprddbhxufgeb.remove(var7);
               if (var8 != null) {
                  if (!var4 && var2 - var8[1] < 3000000000L) {
                     bkctflqpmnptkckehdv(
                        class_2338.method_10092(var8[0]),
                        com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.LIGHTNING,
                        0,
                        () -> borvalxlozrjhuuxjgq(var7),
                        () -> "lightning_bolt"
                     );
                  }
               } else {
                  class_1297 var6;
                  if (!var4
                     && (var6 = var1.method_8469(var7)) != null
                     && !(var6 instanceof class_1657)
                     && var2 - bzpgksvhbquotikblym.getOrDefault(var7, -4611686018427387904L) >= 2000000000L
                     && bfxqezogxjgsojjjzvw(var6.method_5864())
                     && bkctflqpmnptkckehdv(var6.method_23317(), var6.method_23321(), var6.method_5864())
                     && bqvfnbleutdmpguxhqn(var6.method_24515())) {
                     bkctflqpmnptkckehdv(
                        var6,
                        com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.REMOVE,
                        bvvjsfohvxmiundfxqx(var6.method_5864())
                     );
                  }
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_2626 var0) {
      if (bbyqkpbgykuxfyclqxa) {
         bvvjsfohvxmiundfxqx(var0.method_11309(), var0.method_11308());
      }
   }

   public static void bkctflqpmnptkckehdv(class_2637 var0) {
      if (bbyqkpbgykuxfyclqxa) {
         var0.method_30621(com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv::bvvjsfohvxmiundfxqx);
      }
   }

   private static void bvvjsfohvxmiundfxqx(class_2338 var0, class_2680 var1) {
      class_638 var2 = class_310.method_1551().field_1687;
      if (var2 != null) {
         class_2680 var3 = var2.method_8320(var0);
         if (var3 != var1) {
            if (!btewvctgzwuxdhjclwb(var3) && !btewvctgzwuxdhjclwb(var1)) {
               if (bqvfnbleutdmpguxhqn(var0)) {
                  com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var4 = bkctflqpmnptkckehdv(var3, var1)
                     ? com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.TICK
                     : com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.BLOCK;
                  bkctflqpmnptkckehdv(var0, var4, 1, () -> brtrqdjaojhkiehriqq(var0), () -> bdyoawrbljahdmcyqqi(var3) + " -> " + bdyoawrbljahdmcyqqi(var1));
               }
            }
         }
      }
   }

   static boolean bkctflqpmnptkckehdv(class_2680 var0, class_2680 var1) {
      class_2248 var3 = var0.method_26204();
      class_2248 var2;
      if (var3 == (var2 = var1.method_26204())) {
         return true;
      } else if (!var0.method_26227().method_15769() || !var1.method_26227().method_15769()) {
         return true;
      } else if (var0.method_26164(class_3481.field_15503) && var1.method_26215()) {
         return true;
      } else if (var0.method_26215() && var1.method_26164(class_3481.field_15503) && !(Boolean)var1.method_61767(class_2741.field_12514, true)) {
         return true;
      } else if (!var0.method_26164(class_3481.field_15462) || !var1.method_26164(class_3481.field_15475) && !var1.method_26164(class_3481.field_15503)) {
         if (var0.method_26164(class_3481.field_20341) && var1.method_26215()) {
            return true;
         } else if (var3 != class_2246.field_10566 || var2 != class_2246.field_10219 && var2 != class_2246.field_10402) {
            if (var3 == class_2246.field_10362 && var2 == class_2246.field_10566) {
               return true;
            } else if (var3 == class_2246.field_46287 && var2 == class_2246.field_46285) {
               return true;
            } else if (var3 == class_2246.field_46286 && var2 == class_2246.field_46284) {
               return true;
            } else if (var0.method_26215() && buemkuaruwwchramfnj.contains(var2)) {
               return true;
            } else {
               return var1.method_26215() && btiepzoqoqetuoseypu.contains(var3)
                  ? true
                  : (Boolean)class_5955.method_34737(var3).map(var1x -> var1x == var2).orElse(false);
            }
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private static boolean btewvctgzwuxdhjclwb(class_2680 var0) {
      return var0.method_27852(class_2246.field_28048)
         || var0.method_27852(class_2246.field_28675)
         || var0.method_27852(class_2246.field_28676)
         || var0.method_27852(class_2246.field_16999)
         || var0.method_27852(class_2246.field_20422)
         || var0.method_27852(class_2246.field_20421)
         || var0.method_27852(class_2246.field_10597)
         || var0.method_27852(class_2246.field_22123)
         || var0.method_27852(class_2246.field_22124)
         || var0.method_27852(class_2246.field_23078)
         || var0.method_27852(class_2246.field_23079);
   }

   public static void tick() {
      if (bbyqkpbgykuxfyclqxa) {
         class_310 var0 = class_310.method_1551();
         class_746 var1 = var0.field_1724;
         if (var0.field_1687 != null && var1 != null) {
            long var2 = bbddbjsdejmpxqyokhn();
            if (var1.method_23318() < 0.0) {
               bgknwzavqkptyiljqvm = var2 + 3000000000L;
            }

            double var4 = var1.method_23317();
            double var6 = var1.method_23321();
            if (bsuybibosflxwhdluau && bvvjsfohvxmiundfxqx(var4 - bxxkpkayzulcntystie, var6 - bkywfhgvjsedtqzyueu) > 64.0) {
               bscbsoeskdkygfawxam();
            }

            bxxkpkayzulcntystie = var4;
            bkywfhgvjsedtqzyueu = var6;
            bsuybibosflxwhdluau = true;
            bqvfnbleutdmpguxhqn(var1);
            if (++bujdxdzcbjmbjqnopdv % 10 == 0) {
               int var8 = var1.method_24515().method_10263() >> 4;
               int var9 = var1.method_24515().method_10260() >> 4;
               int var10 = bazvxmnmahfyotnzltp();
               boolean var11 = !bbjludtzcdgsktxphxe()
                  && (!bdsefxtdpiataujglcm || bvvjsfohvxmiundfxqx(var4 - beqhxlxacfrsgqvcrdy, var6 - bvhsxdozachtiusgkgd) <= 900.0);
               beqhxlxacfrsgqvcrdy = var4;
               bvhsxdozachtiusgkgd = var6;
               bdsefxtdpiataujglcm = true;
               Int2DoubleOpenHashMap var12 = new Int2DoubleOpenHashMap();
               int var13 = bybdmbyuaazegriicty();
               bvtoxwedbcnnpdhbire.clear();

               for (class_1297 var15 : var0.field_1687.method_18112()) {
                  if (!(var15 instanceof class_1657)) {
                     long var19 = btlbqduvnncjyapzawj.get(var15.method_5628());
                     if (var19 == 0L) {
                        btlbqduvnncjyapzawj.put(var15.method_5628(), var2);
                     } else {
                        int var16;
                        int var17;
                        int var18;
                        if (var2 - var19 > 40000000000L
                           && bgwhwihbukxgcmfkmlw(var15)
                           && (
                                 var18 = bvvjsfohvxmiundfxqx(
                                    var17 = var15.method_24515().method_10263() >> 4, var16 = var15.method_24515().method_10260() >> 4, var8, var9
                                 )
                              )
                              >= var10
                           && var18 <= var13
                           && !bkctflqpmnptkckehdv(var17, var16, var1, 0)) {
                           bvtoxwedbcnnpdhbire.add(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var17, var16));
                        }
                     }

                     if (var11 && bfxqezogxjgsojjjzvw(var15.method_5864()) && !var15.method_5782() && !var15.method_5765()) {
                        int var21 = var15.method_5864().method_18387();
                        double var22 = Math.hypot(var15.method_23317() - var4, var15.method_23321() - var6);
                        if (var22 > var12.get(var21)) {
                           var12.put(var21, var22);
                        }
                     }

                     if (bvvjsfohvxmiundfxqx(var15.method_24515().method_10263() >> 4, var15.method_24515().method_10260() >> 4, var8, var9) < var10) {
                        bfrugnukmsjewbzvphg.put(var15.method_5628(), var2);
                     }
                  }
               }

               if (var11) {
                  for (int var31 : bscnexyoapxnwhjtcif.keySet().toIntArray()) {
                     bscnexyoapxnwhjtcif.put(var31, Math.max(var12.get(var31), bscnexyoapxnwhjtcif.get(var31) - 0.5));
                  }

                  ObjectIterator var25 = var12.int2DoubleEntrySet().iterator();

                  while (var25.hasNext()) {
                     Entry var28 = (Entry)var25.next();
                     if (var28.getDoubleValue() > bscnexyoapxnwhjtcif.get(var28.getIntKey())) {
                        bscnexyoapxnwhjtcif.put(var28.getIntKey(), var28.getDoubleValue());
                     }
                  }
               }

               if (bujdxdzcbjmbjqnopdv % 200 == 0) {
                  ObjectIterator var26 = bxuxvaetofitkvimkve.long2ObjectEntrySet().iterator();

                  while (var26.hasNext()) {
                     if (((com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv)((it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry)var26.next())
                              .getValue())
                           .bsyfbbcmziiejvzepzp(var2)
                        < 0.05F) {
                        var26.remove();
                     }
                  }

                  bvdnqwqadwnzoqfzyjr.values().removeIf(var2x -> var2x.bqyxddazzmwxujpdztu(var2) < 0.05F);
                  bbnxurtveroiwteomzp.values().removeIf(var2x -> var2x.bqyxddazzmwxujpdztu(var2) < 0.05F);
                  int var29 = bybdmbyuaazegriicty() + 4;
                  bssmaxbydtuitdoydhg.long2LongEntrySet()
                     .removeIf(
                        var3 -> bvvjsfohvxmiundfxqx(class_1923.method_8325(var3.getLongKey()), class_1923.method_8332(var3.getLongKey()), var8, var9) > var29
                     );
                  bzpgksvhbquotikblym.int2LongEntrySet().removeIf(var2x -> var2 - var2x.getLongValue() > 60000000000L);
                  bfrugnukmsjewbzvphg.int2LongEntrySet().removeIf(var2x -> var2 - var2x.getLongValue() > 60000000000L);
                  bimvtuyprddbhxufgeb.values().removeIf(var2x -> var2 - var2x[1] > 3000000000L);
                  btlbqduvnncjyapzawj.keySet().removeIf(var1x -> var0.field_1687.method_8469(var1x) == null);
               }
            }
         }
      }
   }

   private static boolean bgwhwihbukxgcmfkmlw(class_1297 var0) {
      class_1314 var1;
      return var0 instanceof class_1314
         && !((var1 = (class_1314)var0) instanceof class_1606)
         && !var1.method_5987()
         && !var1.method_5765()
         && !var1.method_5782()
         && !var1.method_6113();
   }

   private static void bkctflqpmnptkckehdv(class_2338 var0, String var1) {
      class_746 var2 = class_310.method_1551().field_1724;
      if (var2 != null && !bsuyzaoqwgswiuksfin() && var0.method_10264() >= 0) {
         if (bexxhulxeynhrqocmcp.size() >= 32) {
            bexxhulxeynhrqocmcp.poll();
         }

         bexxhulxeynhrqocmcp.add(
            new com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(
               var0.method_10062(), var1 + " @ " + var0.method_10263() + " " + var0.method_10264() + " " + var0.method_10260()
            )
         );
      }
   }

   private static void bqvfnbleutdmpguxhqn(class_746 var0) {
      int var1 = var0.method_24515().method_10263() >> 4;
      int var2 = var0.method_24515().method_10260() >> 4;
      long var3 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1, var2);
      int var5 = bazvxmnmahfyotnzltp() - 1 + 1;
      if (var3 != bfpuhhiitgqiidvfpgt || var5 != bipmfgdatvqyvvyfhjy) {
         bfpuhhiitgqiidvfpgt = var3;
         bipmfgdatvqyvvyfhjy = var5;

         for (int var6 = -var5; var6 <= var5; var6++) {
            for (int var7 = -var5; var7 <= var5; var7++) {
               long var8 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1 + var6, var2 + var7);
               if (brsjzngeujcouooegos.add(var8)) {
                  bxuxvaetofitkvimkve.remove(var8);
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_1297 var0, com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var1, int var2
   ) {
      if (!(var0 instanceof class_1657)) {
         if (!(var0.method_31483() instanceof class_1657)) {
            class_1540 var5;
            if (!(var0 instanceof class_1540) || !(var5 = (class_1540)var0).method_6962().method_27852(class_2246.field_28048)) {
               class_746 var6 = class_310.method_1551().field_1724;
               if (var6 != null) {
                  class_6025 var3;
                  class_10583 var4;
                  if (!(var0 instanceof class_6025)
                     || (var4 = (var3 = (class_6025)var0).method_66287()) == null
                     || !var6.method_5667().equals(var4.method_66263())) {
                     if (bbddbjsdejmpxqyokhn() - bfrugnukmsjewbzvphg.getOrDefault(var0.method_5628(), -4611686018427387904L) >= 60000000000L) {
                        bkctflqpmnptkckehdv(
                           var0.method_24515(), var1, var2, () -> borvalxlozrjhuuxjgq(var0.method_5628()), () -> benumylyzzmtucdkghr(var0.method_5864())
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private static com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx borvalxlozrjhuuxjgq(int var0) {
      return (com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx)bvdnqwqadwnzoqfzyjr.computeIfAbsent(
         var0, var0x -> new com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx()
      );
   }

   private static com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx brtrqdjaojhkiehriqq(class_2338 var0) {
      return (com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx)bbnxurtveroiwteomzp.computeIfAbsent(
         var0.method_10063(), var0x -> new com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx()
      );
   }

   private static String benumylyzzmtucdkghr(class_1299<?> var0) {
      return class_7923.field_41177.method_10221(var0).method_12832();
   }

   private static String bdyoawrbljahdmcyqqi(class_2680 var0) {
      return var0.toString().replace("Block{minecraft:", "").replace("}", "");
   }

   private static void bkctflqpmnptkckehdv(
      class_2338 var0,
      com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var1,
      int var2,
      Supplier<com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx> var3,
      Supplier<String> var4
   ) {
      class_746 var8 = class_310.method_1551().field_1724;
      if (var8 != null) {
         if (var0.method_10264() >= 0 && !bsuyzaoqwgswiuksfin()) {
            int var9 = var0.method_10263() >> 4;
            int var7;
            int var10 = bvvjsfohvxmiundfxqx(
               var9, var7 = var0.method_10260() >> 4, var8.method_24515().method_10263() >> 4, var8.method_24515().method_10260() >> 4
            );
            if (var10 >= bazvxmnmahfyotnzltp() + var2 && var10 <= bybdmbyuaazegriicty()) {
               long var11 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var9, var7);
               if (!brsjzngeujcouooegos.contains(var11)) {
                  if (!bohjrunpvixwsysgnkv || !bkctflqpmnptkckehdv(var9, var7, var8, var2)) {
                     long var13 = bbddbjsdejmpxqyokhn();
                     float var15 = ((com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx)var3.get())
                        .bkctflqpmnptkckehdv(var1.weight, var1.cap, var13);
                     if (!(var15 <= 0.0F)) {
                        String var16 = var1.title
                           + " "
                           + (String)var4.get()
                           + " @ "
                           + var0.method_10263()
                           + " "
                           + var0.method_10264()
                           + " "
                           + var0.method_10260();
                        ((com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv)bxuxvaetofitkvimkve.computeIfAbsent(
                              var11, var0x -> new com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv()
                           ))
                           .bkctflqpmnptkckehdv(var1, var13, var15, var16);
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(int var0, int var1, class_746 var2, int var3) {
      class_638 var4 = class_310.method_1551().field_1687;
      if (var4 == null) {
         return false;
      } else {
         int var5 = bkhrarxwflnakigjrqi() + 1 + var3;

         for (class_1657 var7 : var4.method_18456()) {
            if (var7 != var2 && bvvjsfohvxmiundfxqx(var0, var1, var7.method_24515().method_10263() >> 4, var7.method_24515().method_10260() >> 4) <= var5) {
               return true;
            }
         }

         return false;
      }
   }

   private static boolean bqvfnbleutdmpguxhqn(class_2338 var0) {
      long var1 = bssmaxbydtuitdoydhg.getOrDefault(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var0.method_10263() >> 4, var0.method_10260() >> 4), Long.MIN_VALUE);
      return var1 == Long.MIN_VALUE || bbddbjsdejmpxqyokhn() - var1 > 3000000000L;
   }

   private static boolean bkctflqpmnptkckehdv(double var0, double var2, class_1299<?> var4) {
      class_746 var5 = class_310.method_1551().field_1724;
      if (var5 == null) {
         return false;
      } else {
         double var6 = Math.min(bscnexyoapxnwhjtcif.get(var4.method_18387()), bybdmbyuaazegriicty() * 16.0);
         return Math.hypot(var0 - var5.method_23317(), var2 - var5.method_23321()) < var6 - 24.0;
      }
   }

   private static boolean bfxqezogxjgsojjjzvw(class_1299<?> var0) {
      return var0.method_5891() == class_1311.field_6302 || var0 == class_1299.field_6052 || var0 == class_1299.field_6044;
   }

   private static int bvvjsfohvxmiundfxqx(class_1299<?> var0) {
      return var0 != class_1299.field_6052 && var0 != class_1299.field_6044 ? 0 : 1;
   }

   private static void bscbsoeskdkygfawxam() {
      blsprityqlhegvkfskm = bbddbjsdejmpxqyokhn() + 2000000000L;
   }

   private static boolean bbjludtzcdgsktxphxe() {
      return bbddbjsdejmpxqyokhn() < blsprityqlhegvkfskm;
   }

   private static double bvvjsfohvxmiundfxqx(double var0, double var2) {
      return var0 * var0 + var2 * var2;
   }

   public static int bvvjsfohvxmiundfxqx(int var0, int var1, int var2, int var3) {
      return Math.max(Math.abs(var0 - var2), Math.abs(var1 - var3));
   }

   @Environment(EnvType.CLIENT)
   public static enum benumylyzzmtucdkghr {
      MOVE("Mob Move", 2.5F, true),
      HEAD("Head Turn", 2.5F, true),
      SPAWN("Spawn / Drop", 2.0F, false),
      REMOVE("Despawn / Pickup", 1.5F, false),
      STATE("Entity State", 0.5F, false),
      EVENT("Entity Event", 5.0F, true),
      BLOCK("Block Change", 1.6F, false),
      TICK("Tick Change", 10.0F, true),
      LIGHTNING("Lightning", 10.0F, true),
      HURT("Hurt", 5.0F, true),
      EQUIP("Equipment", 5.0F, true);

      public final String title;
      final float weight;
      final float cap;

      private benumylyzzmtucdkghr(String var3, float var4, boolean var5) {
         this.title = var3;
         this.weight = var4;
         this.cap = var5 ? 10.0F : 4.0F;
      }
   }

   @Environment(EnvType.CLIENT)
   public record bfxqezogxjgsojjjzvw(class_2338 pos, String detail) {
   }

   @Environment(EnvType.CLIENT)
   public static final class bkctflqpmnptkckehdv {
      private float bzsfneunhsmqmyrdust;
      private long bbyylxwukhxvzjmigix;
      private int bvrhgtyrthagmzyhdpo;
      private final int[] byegzrfyyjlzkreadjv = new int[com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.values().length];
      private final ArrayDeque<String> bipxlkvuxrwspudktuj = new ArrayDeque();

      public float bsyfbbcmziiejvzepzp(long var1) {
         return this.bzsfneunhsmqmyrdust
            * com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.boqdqcsleionnxvtguc(var1 - this.bbyylxwukhxvzjmigix);
      }

      public boolean bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var1) {
         return (this.bvrhgtyrthagmzyhdpo & 1 << var1.ordinal()) != 0;
      }

      public int benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var1) {
         return this.byegzrfyyjlzkreadjv[var1.ordinal()];
      }

      public List<String> bscesnbzsvqjaftmpal() {
         return List.copyOf(this.bipxlkvuxrwspudktuj);
      }

      void bkctflqpmnptkckehdv(
         com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var1, long var2, float var4, String var5
      ) {
         this.bipxlkvuxrwspudktuj.addLast(var5);
         if (this.bipxlkvuxrwspudktuj.size() > 6) {
            this.bipxlkvuxrwspudktuj.removeFirst();
         }

         this.bzsfneunhsmqmyrdust = this.bsyfbbcmziiejvzepzp(var2) + var4;
         this.bbyylxwukhxvzjmigix = var2;
         this.bvrhgtyrthagmzyhdpo = this.bvrhgtyrthagmzyhdpo | 1 << var1.ordinal();
         int var6 = var1.ordinal();
         this.byegzrfyyjlzkreadjv[var6]++;
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class bvvjsfohvxmiundfxqx {
      private float beoxdgfxvqxqbqcxylh;
      private long bbyylxwukhxvzjmigix;

      float bqyxddazzmwxujpdztu(long var1) {
         return this.beoxdgfxvqxqbqcxylh
            * com.bulletclient.client.compat.anubis.util.playerbypass2.bkctflqpmnptkckehdv.boqdqcsleionnxvtguc(var1 - this.bbyylxwukhxvzjmigix);
      }

      float bkctflqpmnptkckehdv(float var1, float var2, long var3) {
         float var5 = this.bqyxddazzmwxujpdztu(var3);
         float var6 = Math.min(var1, Math.max(var2, var1) - var5);
         if (var6 <= 0.0F) {
            return 0.0F;
         } else {
            this.beoxdgfxvqxqbqcxylh = var5 + var6;
            this.bbyylxwukhxvzjmigix = var3;
            return var6;
         }
      }
   }
}
