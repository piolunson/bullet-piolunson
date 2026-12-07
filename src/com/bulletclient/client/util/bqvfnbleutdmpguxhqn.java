package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class bqvfnbleutdmpguxhqn {
   private static final brtrqdjaojhkiehriqq.bgwhwihbukxgcmfkmlw bwgftzcnkdwhltuaegf = new brtrqdjaojhkiehriqq.bgwhwihbukxgcmfkmlw();
   private static final bhnasapdcgqujnbpzuy.bfxqezogxjgsojjjzvw bwxechzprvpbzrsxxgk = new bhnasapdcgqujnbpzuy.bfxqezogxjgsojjjzvw();
   private static final Map<class_1657, bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv> bmpsswrwcadrmxeooxr = bvbjbvapbrdqxvwwuao();
   private static final bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw bkzhthpliefrddpoqwn = new bgyaegmefovrwsyzqoh.bgwhwihbukxgcmfkmlw(
      new bgyaegmefovrwsyzqoh.brtrqdjaojhkiehriqq() {
         @Override
         public float bpzotoruksazpirqayu(double var1) {
            return class_3532.method_15374(var1);
         }

         @Override
         public float bucoluonrhhcgfjnzzy(double var1) {
            return class_3532.method_15362(var1);
         }
      }
   );
   private static final Map<class_1657, bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr> brbttfknchqxsorhxjp = bvbjbvapbrdqxvwwuao();
   private static class_638 bhycbvmsjclzqlyrmmk;
   private static class_746 blqtrapbcyoladyjihj;
   private static Object bssjifcbliuubueddkh;
   private static final Set<class_1657> bactvplyirtrzuzqxwd = new HashSet();
   private static int bfgxtjvraahpreqywvk = Integer.MIN_VALUE;
   private static int bsutzrurtcocubptkxt = Integer.MIN_VALUE;
   private static int baltsvwfccvmgartrha = Integer.MIN_VALUE;
   private static Map<class_1657, bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv> bpwdvpvszawswwhjrdp = Map.of();
   private static List<bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv> bvbbgqxhatuwfysjanv = List.of();

   private bqvfnbleutdmpguxhqn() {
   }

   public static void bninkzytfmsfyzysjpa() {
      bkqwgsrictoqtiazwbn(true);
   }

   public static void bpmgpfogmmzpjwglhuk() {
      bkqwgsrictoqtiazwbn(false);
   }

   public static class_243 brdmrfeixepxqautxdi(class_1657 var0) {
      if (var0 != null
         && bcwjbanxromfgnloefk()
         && var0.method_5805()
         && !var0.method_31481()
         && !var0.method_7325()
         && bhycbvmsjclzqlyrmmk.method_8469(var0.method_5628()) == var0) {
         brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var1 = bwgftzcnkdwhltuaegf.brtrqdjaojhkiehriqq(var0, blqtrapbcyoladyjihj.field_6012);
         return var1 == null ? null : bkctflqpmnptkckehdv(var1.velocity());
      } else {
         return null;
      }
   }

   private static <V> Map<class_1657, V> bvbjbvapbrdqxvwwuao() {
      return new LinkedHashMap<class_1657, V>(16, 0.75F, true) {
         protected boolean removeEldestEntry(Entry<class_1657, V> var1) {
            return this.size() > 256;
         }
      };
   }

   private static void bpywisneejwqpwojmfi(class_310 var0) {
      class_634 var1 = var0.method_1562();
      if (bhycbvmsjclzqlyrmmk != var0.field_1687 || blqtrapbcyoladyjihj != var0.field_1724 || bssjifcbliuubueddkh != var1) {
         bhycbvmsjclzqlyrmmk = var0.field_1687;
         blqtrapbcyoladyjihj = var0.field_1724;
         bssjifcbliuubueddkh = var1;
         bsutzrurtcocubptkxt = Integer.MIN_VALUE;
         baltsvwfccvmgartrha = Integer.MIN_VALUE;
         bfgxtjvraahpreqywvk = Integer.MIN_VALUE;
         bpwdvpvszawswwhjrdp = Map.of();
         bvbbgqxhatuwfysjanv = List.of();
         bactvplyirtrzuzqxwd.clear();
         bwgftzcnkdwhltuaegf.bupjcdexpmkvgzzrtxp();
         bwxechzprvpbzrsxxgk.bupjcdexpmkvgzzrtxp();
         bkzhthpliefrddpoqwn.bupjcdexpmkvgzzrtxp();
         bwgftzcnkdwhltuaegf.brtrqdjaojhkiehriqq(bhycbvmsjclzqlyrmmk, blqtrapbcyoladyjihj);
         bwxechzprvpbzrsxxgk.brtrqdjaojhkiehriqq(bhycbvmsjclzqlyrmmk, blqtrapbcyoladyjihj);
         bkzhthpliefrddpoqwn.bxncoqjatpdqxpxgouc(bhycbvmsjclzqlyrmmk, blqtrapbcyoladyjihj, bssjifcbliuubueddkh);
         bmpsswrwcadrmxeooxr.clear();
         brbttfknchqxsorhxjp.clear();
      }
   }

   public static void bkqwcwztlxwclxcyymk() {
      bpywisneejwqpwojmfi(class_310.method_1551());
      if (bhycbvmsjclzqlyrmmk != null && blqtrapbcyoladyjihj != null && bssjifcbliuubueddkh != null) {
         int var0 = blqtrapbcyoladyjihj.field_6012;
         if (bfgxtjvraahpreqywvk != var0) {
            bfgxtjvraahpreqywvk = var0;
            bactvplyirtrzuzqxwd.removeIf(var0x -> !bucoluonrhhcgfjnzzy(var0x));
            bwgftzcnkdwhltuaegf.bgwhwihbukxgcmfkmlw(bactvplyirtrzuzqxwd);
            bwxechzprvpbzrsxxgk.bfxqezogxjgsojjjzvw(bactvplyirtrzuzqxwd);
            bkzhthpliefrddpoqwn.brtrqdjaojhkiehriqq(var0x -> !bucoluonrhhcgfjnzzy(var0x));
            bmpsswrwcadrmxeooxr.keySet().removeIf(var0x -> !bucoluonrhhcgfjnzzy(var0x));
            brbttfknchqxsorhxjp.keySet().removeIf(var0x -> !bucoluonrhhcgfjnzzy(var0x));
            boolean var1 = false;

            for (class_1657 var3 : bpwdvpvszawswwhjrdp.keySet()) {
               if (!bucoluonrhhcgfjnzzy(var3)) {
                  var1 = true;
                  break;
               }
            }

            if (var1) {
               LinkedHashMap var4 = new LinkedHashMap(bpwdvpvszawswwhjrdp);
               var4.keySet().removeIf(var0x -> !bucoluonrhhcgfjnzzy(var0x));
               bpwdvpvszawswwhjrdp = Map.copyOf(var4);
               bvbbgqxhatuwfysjanv = List.copyOf(var4.values());
            }
         }
      }
   }

   private static boolean bucoluonrhhcgfjnzzy(Object var0) {
      return var0 instanceof class_1657 var1
         && var1 != blqtrapbcyoladyjihj
         && var1.method_5805()
         && !var1.method_31481()
         && bhycbvmsjclzqlyrmmk != null
         && bhycbvmsjclzqlyrmmk.method_8469(var1.method_5628()) == var1;
   }

   private static void bkqwgsrictoqtiazwbn(boolean var0) {
      class_310 var1 = class_310.method_1551();
      bpywisneejwqpwojmfi(var1);
      if (bhycbvmsjclzqlyrmmk != null && blqtrapbcyoladyjihj != null) {
         int var2 = blqtrapbcyoladyjihj.field_6012;
         if (bsutzrurtcocubptkxt != var2 || var0 && baltsvwfccvmgartrha != var2) {
            if (var2 < bsutzrurtcocubptkxt) {
               bwgftzcnkdwhltuaegf.bupjcdexpmkvgzzrtxp();
               bwxechzprvpbzrsxxgk.bupjcdexpmkvgzzrtxp();
               bmpsswrwcadrmxeooxr.clear();
               bkzhthpliefrddpoqwn.bupjcdexpmkvgzzrtxp();
               brbttfknchqxsorhxjp.clear();
               bpwdvpvszawswwhjrdp = Map.of();
               bvbbgqxhatuwfysjanv = List.of();
               baltsvwfccvmgartrha = Integer.MIN_VALUE;
            }

            bsutzrurtcocubptkxt = var2;
            ArrayList var3 = new ArrayList();

            for (class_1657 var5 : bhycbvmsjclzqlyrmmk.method_18456()) {
               if (var5 != blqtrapbcyoladyjihj
                  && var5.method_5805()
                  && !var5.method_31481()
                  && !var5.method_7325()
                  && var5.method_5858(blqtrapbcyoladyjihj) <= 4096.0
                  && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var5)) {
                  var3.add(var5);
               }
            }

            var3.sort(Comparator.comparingDouble(var0x -> var0x.method_5858(blqtrapbcyoladyjihj)));
            if (var3.size() > 24) {
               var3.subList(24, var3.size()).clear();
            }

            HashSet var13 = new HashSet(var3);
            bactvplyirtrzuzqxwd.clear();
            bactvplyirtrzuzqxwd.addAll(var13);
            bwgftzcnkdwhltuaegf.bgwhwihbukxgcmfkmlw(var13);
            bwxechzprvpbzrsxxgk.bfxqezogxjgsojjjzvw(var13);
            bmpsswrwcadrmxeooxr.keySet().retainAll(var13);
            bkzhthpliefrddpoqwn.bfxqezogxjgsojjjzvw(var13);
            brbttfknchqxsorhxjp.keySet().retainAll(var13);
            LinkedHashMap var14 = new LinkedHashMap();

            for (class_1657 var7 : var3) {
               if (!bdmvtagzavpyabgrtov(var7)) {
                  bkzhthpliefrddpoqwn.bfxqezogxjgsojjjzvw(var7, "Target is not in supported glide flight");
               }

               class_243 var8 = var7.method_73189();
               class_243 var9 = var7.method_43389().method_60933();
               bwxechzprvpbzrsxxgk.bkctflqpmnptkckehdv(
                  var7,
                  var2,
                  bucoluonrhhcgfjnzzy(var9),
                  btktsyzjpevueiiqpxe(var7.method_5829().method_997(var9.method_1020(var8))),
                  var7.method_24828(),
                  var7.method_56989()
               );
               brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var10 = bwgftzcnkdwhltuaegf.bkctflqpmnptkckehdv(
                  var7, var2, bucoluonrhhcgfjnzzy(var8), btktsyzjpevueiiqpxe(var7.method_5829()), var7.method_24828()
               );
               if (var10 != null && var0) {
                  boolean var11 = !var7.method_6128()
                     && !var7.method_31549().field_7479
                     && !var7.method_5799()
                     && !var7.method_5771()
                     && !var7.method_5765()
                     && !var7.method_6059(class_1294.field_5902)
                     && !var7.method_6059(class_1294.field_5906);
                  brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx var12 = var11
                     ? brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var10, var7.method_56989(), 0.91F, 60, (var1x, var2x) -> bkctflqpmnptkckehdv(var7, var1x, var2x))
                     : new brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx(
                        List.of(new brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm(var10.position(), var10.velocity(), var10.bounds(), var10.onGround())),
                        -1,
                        -1,
                        var10.uncertainty(),
                        var10.confidence(),
                        false
                     );
                  var14.put(var7, new bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var7, var10, var12, var11));
               }
            }

            if (var0) {
               bpwdvpvszawswwhjrdp = Map.copyOf(var14);
               bvbbgqxhatuwfysjanv = List.copyOf(var14.values());
               baltsvwfccvmgartrha = var2;
            }
         }
      }
   }

   public static List<bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv> brmdsxgcmfephelricg() {
      return !bcwjbanxromfgnloefk() ? List.of() : bvbbgqxhatuwfysjanv.stream().filter(bqvfnbleutdmpguxhqn::bkctflqpmnptkckehdv).toList();
   }

   public static bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv bqvdvpmbaqjnapcphxm(class_1657 var0) {
      bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var1 = (bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv)bpwdvpvszawswwhjrdp.get(var0);
      return bkctflqpmnptkckehdv(var1) ? var1 : null;
   }

   public static bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv bmxhdmsyyewusypwexs(class_1657 var0) {
      if (bcwjbanxromfgnloefk() && var0 != null) {
         if (!bwxechzprvpbzrsxxgk.benumylyzzmtucdkghr(var0, var0.method_56989())) {
            return null;
         } else {
            bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr var1 = bwxechzprvpbzrsxxgk.bzkstwxwvmfnbzwwxya(var0, blqtrapbcyoladyjihj.field_6012);
            if (var1 == null) {
               return null;
            } else {
               brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var2 = var1.estimate().bounds();
               class_238 var3 = var0.method_5829();
               if (!(Math.abs(var2.maxX() - var2.minX() - (var3.field_1320 - var3.field_1323)) > 1.0E-5)
                  && !(Math.abs(var2.maxY() - var2.minY() - (var3.field_1325 - var3.field_1322)) > 1.0E-5)
                  && !(Math.abs(var2.maxZ() - var2.minZ() - (var3.field_1324 - var3.field_1321)) > 1.0E-5)) {
                  boolean var4 = !var0.method_6128()
                     && !var0.method_31549().field_7479
                     && !var0.method_5799()
                     && !var0.method_5771()
                     && !var0.method_5765()
                     && !var0.method_6059(class_1294.field_5902)
                     && !var0.method_6059(class_1294.field_5906);
                  if (!var4) {
                     return null;
                  } else {
                     bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var5 = (bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv)bmpsswrwcadrmxeooxr.get(var0);
                     if (var5 != null
                        && var5.bfztynoscvodstesohe == var1
                        && var5.bjsdlqxgbntstdapaoq == blqtrapbcyoladyjihj.field_6012
                        && Math.abs(var5.bjwsjjwderouypkksaz - var0.method_56989()) < 1.0E-9) {
                        return bkctflqpmnptkckehdv(var5) ? var5 : null;
                     } else {
                        brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var6 = var1.estimate();
                        brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx var7 = var6.onGround()
                           ? bkctflqpmnptkckehdv(var0, var1)
                           : brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(
                              var6, var0.method_56989(), 0.91F, 60, (var1x, var2x) -> bkctflqpmnptkckehdv(var0, var1x, var2x)
                           );
                        bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var8 = new bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var0, var6, var7, var4, var1);
                        bmpsswrwcadrmxeooxr.put(var0, var8);
                        return bkctflqpmnptkckehdv(var8) ? var8 : null;
                     }
                  }
               } else {
                  return null;
               }
            }
         }
      } else {
         return null;
      }
   }

   public static void bkctflqpmnptkckehdv(class_1297 var0, boolean var1, boolean var2, float var3, float var4, boolean var5, boolean var6) {
      class_243 var7 = var0 == null ? null : var0.method_43389().method_60933();
      bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void bkctflqpmnptkckehdv(class_1297 var0, boolean var1, boolean var2, float var3, float var4, boolean var5, boolean var6, class_243 var7) {
      class_310 var8 = class_310.method_1551();
      if (var0 instanceof class_1657 var9 && bkctflqpmnptkckehdv(var9, var8)) {
         bpywisneejwqpwojmfi(var8);
         brbttfknchqxsorhxjp.remove(var9);
         if (var6) {
            bkzhthpliefrddpoqwn.bxlrbwggitbjmynjyzm(var9);
         }

         if (var2) {
            bkzhthpliefrddpoqwn.bkctflqpmnptkckehdv(var9, var8.field_1724.field_6012, var3, var4, var1);
         }

         if (!bdmvtagzavpyabgrtov(var9)) {
            bkzhthpliefrddpoqwn.bfxqezogxjgsojjjzvw(var9, "Target is not in supported glide flight");
         } else if (var1 && var7 != null) {
            class_238 var10 = var9.method_5829().method_997(var7.method_1020(var9.method_73189()));
            bkzhthpliefrddpoqwn.bkctflqpmnptkckehdv(
               var9, var8.field_1724.field_6012, bpzotoruksazpirqayu(var7), bssjifcbliuubueddkh(var10), true, var5, var9.method_56989()
            );
         }
      }
   }

   public static void bixuykhuwvjsdcaxaeb(class_1297 var0) {
      bpywisneejwqpwojmfi(class_310.method_1551());
      if (var0 instanceof class_1657 var1) {
         bkzhthpliefrddpoqwn.bxlrbwggitbjmynjyzm(var1);
         brbttfknchqxsorhxjp.remove(var1);
      }
   }

   public static void bmthgmwfgwnulgfkqus(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (var0 instanceof class_1657 var2 && bkctflqpmnptkckehdv(var2, var1)) {
         bpywisneejwqpwojmfi(var1);
         bkzhthpliefrddpoqwn.bkctflqpmnptkckehdv(var2, var2.method_56989(), bssjifcbliuubueddkh(var2.method_5829()), bdmvtagzavpyabgrtov(var2));
         brbttfknchqxsorhxjp.remove(var2);
      }
   }

   public static bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr bprnrggxkjavxdbroxw(class_1657 var0) {
      class_310 var1 = class_310.method_1551();
      if (bcwjbanxromfgnloefk() && bkctflqpmnptkckehdv(var0, var1)) {
         bpywisneejwqpwojmfi(var1);
         bkzhthpliefrddpoqwn.bkctflqpmnptkckehdv(var0, var0.method_56989(), bssjifcbliuubueddkh(var0.method_5829()), bdmvtagzavpyabgrtov(var0));
         bgyaegmefovrwsyzqoh.bsxubcxqdnuuobulofm var2 = bdmvtagzavpyabgrtov(var0)
            ? bkzhthpliefrddpoqwn.btewvctgzwuxdhjclwb(var0, blqtrapbcyoladyjihj.field_6012)
            : null;
         bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var3 = (bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr)brbttfknchqxsorhxjp.get(var0);
         if (var3 != null && var3.bbecleuvyrmendtuslu == var2 && var3.bmvskocvvvkekdvoqnc == blqtrapbcyoladyjihj.field_6012 && bkctflqpmnptkckehdv(var3)) {
            return var3;
         } else {
            bgyaegmefovrwsyzqoh.bfxqezogxjgsojjjzvw var4 = bgyaegmefovrwsyzqoh.bkctflqpmnptkckehdv(
               var2, 32, (var1x, var2x) -> bkctflqpmnptkckehdv(var0, var1x, var2x)
            );
            String var5 = var2 == null
               ? bkzhthpliefrddpoqwn.bdyoawrbljahdmcyqqi(var0, blqtrapbcyoladyjihj.field_6012)
               : (!var2.usable() ? var2.reason() : (!var4.usable() ? var4.reason() : "Ready"));
            bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var6 = new bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr(var0, var2, var4, var5);
            brbttfknchqxsorhxjp.put(var0, var6);
            return var6;
         }
      } else {
         return null;
      }
   }

   public static boolean bkctflqpmnptkckehdv(bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var0) {
      class_310 var1 = class_310.method_1551();
      return var0 != null
            && var0.bbecleuvyrmendtuslu != null
            && bcwjbanxromfgnloefk()
            && var0.buxsgnqlrheyvpomznp == bhycbvmsjclzqlyrmmk
            && var0.bhjwgxgdlumhrrboxeq == blqtrapbcyoladyjihj
            && var0.bkeftrckbiqeexyloaf == var1.method_1562()
            && bkctflqpmnptkckehdv(var0.btfjcgytkrqvrargpef, var1)
            && bdmvtagzavpyabgrtov(var0.btfjcgytkrqvrargpef)
         ? bkzhthpliefrddpoqwn.bkctflqpmnptkckehdv(
               var0.btfjcgytkrqvrargpef, var0.btfjcgytkrqvrargpef.method_56989(), bssjifcbliuubueddkh(var0.btfjcgytkrqvrargpef.method_5829()), true
            )
            && bkzhthpliefrddpoqwn.btewvctgzwuxdhjclwb(var0.btfjcgytkrqvrargpef, blqtrapbcyoladyjihj.field_6012) == var0.bbecleuvyrmendtuslu
         : false;
   }

   private static boolean bkctflqpmnptkckehdv(class_1657 var0, class_310 var1) {
      return var0 != null
         && var1.field_1687 != null
         && var1.field_1724 != null
         && var1.method_1562() != null
         && var0 != var1.field_1724
         && var0.method_5805()
         && !var0.method_31481()
         && !var0.method_7325()
         && var1.field_1687.method_8469(var0.method_5628()) == var0
         && var0.method_5858(var1.field_1724) <= 4096.0
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var0);
   }

   private static boolean bdmvtagzavpyabgrtov(class_1657 var0) {
      return var0.method_6128()
         && !var0.method_24828()
         && !var0.method_31549().field_7479
         && !var0.method_5799()
         && !var0.method_5771()
         && !var0.method_5765()
         && !var0.method_6059(class_1294.field_5902)
         && !var0.method_6059(class_1294.field_5906);
   }

   private static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bpzotoruksazpirqayu(class_243 var0) {
      return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private static btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bssjifcbliuubueddkh(class_238 var0) {
      return new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(var0.field_1323, var0.field_1322, var0.field_1321, var0.field_1320, var0.field_1325, var0.field_1324);
   }

   private static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      class_1657 var0, btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var1, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var2
   ) {
      class_238 var3 = new class_238(var1.minX(), var1.minY(), var1.minZ(), var1.maxX(), var1.maxY(), var1.maxZ());
      class_243 var4 = new class_243(var2.x(), var2.y(), var2.z());
      class_238 var5 = var3.method_18804(var4);
      if (!bhycbvmsjclzqlyrmmk.method_22343(
         class_2338.method_49637(var5.field_1323, var5.field_1322, var5.field_1321), class_2338.method_49637(var5.field_1320, var5.field_1325, var5.field_1324)
      )) {
         return null;
      } else {
         try {
            class_243 var6 = class_1297.method_20736(var0, var4, var3, bhycbvmsjclzqlyrmmk, bhycbvmsjclzqlyrmmk.method_20743(var0, var5));
            return bpzotoruksazpirqayu(var6);
         } catch (RuntimeException var7) {
            return null;
         }
      }
   }

   public static bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr bvdpwmeksstpuskuqac(class_1657 var0) {
      return bcwjbanxromfgnloefk() && var0 != null ? bwxechzprvpbzrsxxgk.bzkstwxwvmfnbzwwxya(var0, blqtrapbcyoladyjihj.field_6012) : null;
   }

   private static brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(class_1657 var0, bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr var1) {
      brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var2 = var1.estimate();
      ArrayList var3 = new ArrayList();
      class_243 var4 = bkctflqpmnptkckehdv(var2.velocity());
      if (Math.abs(var4.field_1351) > 0.06) {
         return new brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx(List.of(), 0, 0, 3.0, 0.0, false);
      } else {
         brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm var5 = new brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm(var2.position(), var2.velocity(), var2.bounds(), true);
         var3.add(var5);

         for (int var6 = 1; var6 <= 60; var6++) {
            brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var7 = bkctflqpmnptkckehdv(
               var0, var5.bounds(), bucoluonrhhcgfjnzzy(new class_243(var4.field_1352, 0.0, var4.field_1350))
            );
            if (var7 == null || var7.subtract(bucoluonrhhcgfjnzzy(new class_243(var4.field_1352, 0.0, var4.field_1350))).length() > 1.0E-6) {
               break;
            }

            brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var8 = var5.bounds().move(var7);
            brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var9 = bkctflqpmnptkckehdv(var0, var8, new brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(0.0, -0.08, 0.0));
            if (var9 == null || var9.y() < -1.0E-5) {
               break;
            }

            var5 = new brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm(var5.position().add(var7), var2.velocity(), var8, true);
            var3.add(var5);
         }

         return new brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx(var3, 0, 0, var2.uncertainty(), var2.confidence(), var1.groundUsable() && var3.size() >= 3);
      }
   }

   public static boolean bkctflqpmnptkckehdv(bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var0) {
      if (var0 != null
         && bcwjbanxromfgnloefk()
         && var0.booqonehxijzvxqhlim == bhycbvmsjclzqlyrmmk
         && var0.bkdbjlytdycidyqvlol == blqtrapbcyoladyjihj
         && var0.bkqljmiozrzzkqdsljb == bssjifcbliuubueddkh) {
         if (var0.bfztynoscvodstesohe != null && Math.abs(var0.bjwsjjwderouypkksaz - var0.bpwudzuxcbfatezbyfe.method_56989()) >= 1.0E-9) {
            return false;
         } else {
            long var1 = (long)blqtrapbcyoladyjihj.field_6012 - var0.brrcitpdegrnslexodt;
            return var1 >= 0L
               && var1 <= (var0.bfztynoscvodstesohe == null ? 2 : 4)
               && var0.bpwudzuxcbfatezbyfe.method_5805()
               && !var0.bpwudzuxcbfatezbyfe.method_31481()
               && !var0.bpwudzuxcbfatezbyfe.method_7325()
               && bhycbvmsjclzqlyrmmk.method_8469(var0.bpwudzuxcbfatezbyfe.method_5628()) == var0.bpwudzuxcbfatezbyfe;
         }
      } else {
         return false;
      }
   }

   private static boolean bcwjbanxromfgnloefk() {
      class_310 var0 = class_310.method_1551();
      bpywisneejwqpwojmfi(var0);
      return bhycbvmsjclzqlyrmmk != null && blqtrapbcyoladyjihj != null && bssjifcbliuubueddkh != null;
   }

   private static brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      class_1657 var0, brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var1, brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var2
   ) {
      class_238 var3 = bkctflqpmnptkckehdv(var1);
      class_238 var4 = var3.method_989(var2.x(), var2.y(), var2.z());
      if (bhchzcpptyvoksmewkr(var3) && bhchzcpptyvoksmewkr(var4)) {
         try {
            class_243 var5 = class_1297.method_20736(var0, bkctflqpmnptkckehdv(var2), var3, bhycbvmsjclzqlyrmmk, List.of());
            return bucoluonrhhcgfjnzzy(var5);
         } catch (RuntimeException var6) {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean bhchzcpptyvoksmewkr(class_238 var0) {
      return bhycbvmsjclzqlyrmmk.method_22340(class_2338.method_49637(var0.field_1323, var0.field_1322, var0.field_1321))
         && bhycbvmsjclzqlyrmmk.method_22340(class_2338.method_49637(var0.field_1320, var0.field_1322, var0.field_1324))
         && bhycbvmsjclzqlyrmmk.method_22340(class_2338.method_49637(var0.field_1323, var0.field_1322, var0.field_1324))
         && bhycbvmsjclzqlyrmmk.method_22340(class_2338.method_49637(var0.field_1320, var0.field_1322, var0.field_1321));
   }

   private static brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq bucoluonrhhcgfjnzzy(class_243 var0) {
      return new brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private static class_243 bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var0) {
      return var0 == null ? null : new class_243(var0.x(), var0.y(), var0.z());
   }

   private static brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv btktsyzjpevueiiqpxe(class_238 var0) {
      return new brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var0.field_1323, var0.field_1322, var0.field_1321, var0.field_1320, var0.field_1325, var0.field_1324);
   }

   private static class_238 bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var0) {
      return new class_238(var0.minX(), var0.minY(), var0.minZ(), var0.maxX(), var0.maxY(), var0.maxZ());
   }

   public static final class benumylyzzmtucdkghr {
      private final class_1657 btfjcgytkrqvrargpef;
      private final class_638 buxsgnqlrheyvpomznp;
      private final class_746 bhjwgxgdlumhrrboxeq;
      private final Object bkeftrckbiqeexyloaf;
      private final bgyaegmefovrwsyzqoh.bsxubcxqdnuuobulofm bbecleuvyrmendtuslu;
      private final bgyaegmefovrwsyzqoh.bfxqezogxjgsojjjzvw bnrcjvtslnmvdtgkbjw;
      private final int bmvskocvvvkekdvoqnc;
      private final String blkewtziwqlocgbflbn;

      private benumylyzzmtucdkghr(class_1657 var1, bgyaegmefovrwsyzqoh.bsxubcxqdnuuobulofm var2, bgyaegmefovrwsyzqoh.bfxqezogxjgsojjjzvw var3, String var4) {
         class_310 var5 = class_310.method_1551();
         this.btfjcgytkrqvrargpef = var1;
         this.buxsgnqlrheyvpomznp = var5.field_1687;
         this.bhjwgxgdlumhrrboxeq = var5.field_1724;
         this.bkeftrckbiqeexyloaf = var5.method_1562();
         this.bbecleuvyrmendtuslu = var2;
         this.bnrcjvtslnmvdtgkbjw = var3;
         this.bmvskocvvvkekdvoqnc = this.bhjwgxgdlumhrrboxeq.field_6012;
         this.blkewtziwqlocgbflbn = var4;
      }

      public class_1657 target() {
         return this.btfjcgytkrqvrargpef;
      }

      public int observedTick() {
         return this.bbecleuvyrmendtuslu == null ? Integer.MIN_VALUE : this.bbecleuvyrmendtuslu.observedTick();
      }

      public int bthwfncxujobwhujjum() {
         return this.bmvskocvvvkekdvoqnc;
      }

      public double confidence() {
         return this.bbecleuvyrmendtuslu == null ? 0.0 : this.bbecleuvyrmendtuslu.confidence();
      }

      public double error() {
         return this.bbecleuvyrmendtuslu == null ? Double.POSITIVE_INFINITY : this.bbecleuvyrmendtuslu.errorEnvelope().length();
      }

      public boolean usable() {
         return this.bbecleuvyrmendtuslu != null
            && this.bbecleuvyrmendtuslu.usable()
            && this.bnrcjvtslnmvdtgkbjw.usable()
            && bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(this);
      }

      public String reason() {
         return this.bbecleuvyrmendtuslu != null && !bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(this) ? "Received glide source changed" : this.blkewtziwqlocgbflbn;
      }

      public btpkmxecjrciiqegmmu.bvvjsfohvxmiundfxqx future() {
         return this.bnrcjvtslnmvdtgkbjw;
      }
   }

   public static final class bkctflqpmnptkckehdv {
      private final class_1657 bpwudzuxcbfatezbyfe;
      private final class_638 booqonehxijzvxqhlim;
      private final class_746 bkdbjlytdycidyqvlol;
      private final int brrcitpdegrnslexodt;
      private final Object bkqljmiozrzzkqdsljb;
      private final class_243 bnrsmqvwpzrtieefjon;
      private final class_243 bydgzgvyypkemjtbkhe;
      private final brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx bnmuifetconnxdlcgir;
      private final boolean brkkwqsqntmrlkoctfw;
      private final boolean buzpgvjokrjmlhdkmcq;
      private final bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr bfztynoscvodstesohe;
      private final int bjsdlqxgbntstdapaoq;
      private final double bjwsjjwderouypkksaz;

      private bkctflqpmnptkckehdv(class_1657 var1, brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var2, brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx var3, boolean var4) {
         this(var1, var2, var3, var4, null);
      }

      private bkctflqpmnptkckehdv(
         class_1657 var1,
         brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var2,
         brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx var3,
         boolean var4,
         bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr var5
      ) {
         this.bpwudzuxcbfatezbyfe = var1;
         this.booqonehxijzvxqhlim = bqvfnbleutdmpguxhqn.bhycbvmsjclzqlyrmmk;
         this.bkdbjlytdycidyqvlol = bqvfnbleutdmpguxhqn.blqtrapbcyoladyjihj;
         this.bkqljmiozrzzkqdsljb = bqvfnbleutdmpguxhqn.bssjifcbliuubueddkh;
         this.brrcitpdegrnslexodt = var2.observedTick();
         this.bnrsmqvwpzrtieefjon = bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var2.position());
         this.bydgzgvyypkemjtbkhe = bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var2.velocity());
         this.bnmuifetconnxdlcgir = var3;
         this.brkkwqsqntmrlkoctfw = var4 && (var2.usable() || var5 != null && var5.groundUsable()) && var3.supported();
         this.buzpgvjokrjmlhdkmcq = var2.onGround();
         this.bfztynoscvodstesohe = var5;
         this.bjsdlqxgbntstdapaoq = this.bkdbjlytdycidyqvlol.field_6012;
         this.bjwsjjwderouypkksaz = var1.method_56989();
      }

      public class_1657 target() {
         return this.bpwudzuxcbfatezbyfe;
      }

      public class_243 position() {
         return this.bnrsmqvwpzrtieefjon;
      }

      public class_243 velocity() {
         return this.bydgzgvyypkemjtbkhe;
      }

      public class_243 bcutbyqytvkvzzzatmt() {
         return bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(this.bnmuifetconnxdlcgir.apex());
      }

      public class_243 landing() {
         return bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(this.bnmuifetconnxdlcgir.landing());
      }

      public int apexTicks() {
         return this.bnmuifetconnxdlcgir.apexTicks();
      }

      public int landingTicks() {
         return this.bnmuifetconnxdlcgir.landingTicks();
      }

      public int observedTick() {
         return this.brrcitpdegrnslexodt;
      }

      public boolean usable() {
         return this.brkkwqsqntmrlkoctfw;
      }

      public boolean grounded() {
         return this.buzpgvjokrjmlhdkmcq;
      }

      public bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr bzqoannpqurqvxlyyrh() {
         return this.bfztynoscvodstesohe;
      }

      public brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq uncertaintyAt(double var1) {
         return this.bfztynoscvodstesohe == null ? new brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(0.0, 0.0, 0.0) : this.bfztynoscvodstesohe.uncertaintyAt(var1);
      }

      public boolean bidhmjasdhymmbiclpn() {
         return this.apexTicks() >= 0 && this.bnmuifetconnxdlcgir.apex() != null;
      }

      public boolean bzuqhvkpenpawqyvycz() {
         return this.landingTicks() >= 0 && this.bnmuifetconnxdlcgir.landing() != null;
      }

      public double confidence() {
         return this.bnmuifetconnxdlcgir.confidence();
      }

      public double uncertainty() {
         return this.bnmuifetconnxdlcgir.uncertainty();
      }

      public class_243 bdweqfedteebsuatzjt(double var1) {
         return bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(this.bnmuifetconnxdlcgir.positionAt(var1));
      }

      public class_238 buyqnnfipfccvsmjvwp(double var1) {
         brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var3 = this.bnmuifetconnxdlcgir.boundsAt(var1);
         return var3 == null ? null : bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var3);
      }
   }
}
