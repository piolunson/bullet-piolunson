package com.bulletclient.client.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.class_1657;
import net.minecraft.class_1684;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bltvwyjyoacovhekmeu {
   private static final int biucnwtdecmmjfyndmb = 8;
   private static final int bscthlqrjzdxvhlwcct = 60;
   private static final int bmvpmtslgtvxkfnhtaq = 16;
   private static final int bjyjxemochhltlvnavf = 48;
   private static final long btchmynweegwcwlakcs = 2097152L;
   private static final String bjpuifilefbdcurwyyu = UUID.randomUUID().toString();
   private static final bsjkwhcsboophojdsub benkhtlrhnvxmqehxil = new bsjkwhcsboophojdsub();
   private static final LinkedHashMap<Long, bltvwyjyoacovhekmeu.benumylyzzmtucdkghr> bxqfrfuxvdlffjmlnvl = new LinkedHashMap();
   private static final LinkedHashMap<Long, bltvwyjyoacovhekmeu.bfxqezogxjgsojjjzvw> bcjmlajhoxkqukplipx = new LinkedHashMap();
   private static final AtomicLong buodhlzbfhsrqxcynbe = new AtomicLong();
   private static final ThreadPoolExecutor bmazylkxosrgcckxbiw = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(32), var0 -> {
      Thread var1 = new Thread(var0, "Bullet-PearlStrike-Analysis");
      var1.setDaemon(true);
      return var1;
   }, (var0, var1) -> buodhlzbfhsrqxcynbe.incrementAndGet());
   private static class_746 buonyusprzkfwmoyblb;
   private static class_638 bmhrqyuzbqmhhzqdrnu;
   private static class_634 bizajtwdwxlfphhqsan;
   private static long bldeddbcafnqzylrsjj;
   private static long bamaxuewetgpkogcuml;
   private static long bafhrtyypcpsxdecbju;
   private static volatile String bmijsyxxzwdidtcyqbv;

   private bltvwyjyoacovhekmeu() {
   }

   public static long birqkdxmdcrmeumeazn() {
      bpcvfjofowxjaokmmpr();
      long var0 = benkhtlrhnvxmqehxil.birqkdxmdcrmeumeazn();
      bxqfrfuxvdlffjmlnvl.put(var0, new bltvwyjyoacovhekmeu.benumylyzzmtucdkghr());

      while (bxqfrfuxvdlffjmlnvl.size() > 256) {
         long var2 = bxqfrfuxvdlffjmlnvl.entrySet()
            .stream()
            .filter(var0x -> ((bltvwyjyoacovhekmeu.benumylyzzmtucdkghr)var0x.getValue()).bbbjcgslqsmljkzwfpu)
            .mapToLong(Entry::getKey)
            .findFirst()
            .orElse((Long)bxqfrfuxvdlffjmlnvl.keySet().iterator().next());
         bxqfrfuxvdlffjmlnvl.remove(var2);
      }

      bzmjafghqhyoewxwcdt(benumylyzzmtucdkghr(var0, "press", "Physical bind press"));
      bvvjsfohvxmiundfxqx(var0, "attempt");
      return var0;
   }

   public static void bkctflqpmnptkckehdv(long var0, boolean var2, String var3, float var4, float var5) {
      bltvwyjyoacovhekmeu.benumylyzzmtucdkghr var6 = (bltvwyjyoacovhekmeu.benumylyzzmtucdkghr)bxqfrfuxvdlffjmlnvl.get(var0);
      if (var6 != null && !var6.bbbjcgslqsmljkzwfpu && !var6.bbywpfldzkyzscvijrh) {
         var6.bgbvawwsdhgslakewet = true;
         var6.bolksjalsodjuhgiytk = var2 && Float.isFinite(var4) && Float.isFinite(var5) && Math.abs(var5) <= 90.0F;
         var6.bvplzfyhscpbgidrgit = var4;
         var6.bjhwiovwzumxeixzasy = var5;
         var6.bkcfwufbsqqnrzzxtod = var3;
         bzmjafghqhyoewxwcdt(benumylyzzmtucdkghr(var0, "planned", var3));
      }
   }

   public static bsjkwhcsboophojdsub.benumylyzzmtucdkghr bekojfbgwtaepmklxhk(class_1657 var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null && var0 != null) {
         bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr var2 = bqvfnbleutdmpguxhqn.bvdpwmeksstpuskuqac(var0);
         class_243 var3 = var1.field_1724.method_60478();
         brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var4 = var2 == null ? null : var2.estimate().velocity();
         return new bsjkwhcsboophojdsub.benumylyzzmtucdkghr(
            var0.method_5667().toString(),
            boywqhgueiwfaisthrc(var3),
            var4 == null
               ? new bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz(0.0, 0.0, 0.0)
               : new bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz(var4.x(), var4.y(), var4.z())
         );
      } else {
         return null;
      }
   }

   public static bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(bsjkwhcsboophojdsub.benumylyzzmtucdkghr var0, double var1) {
      bpcvfjofowxjaokmmpr();
      return benkhtlrhnvxmqehxil.bkctflqpmnptkckehdv(var0, var1);
   }

   public static void bjqlglmjxmipccyptea(long var0) {
      class_310 var2 = class_310.method_1551();
      bltvwyjyoacovhekmeu.benumylyzzmtucdkghr var3 = (bltvwyjyoacovhekmeu.benumylyzzmtucdkghr)bxqfrfuxvdlffjmlnvl.get(var0);
      if (var3 != null && !var3.bbywpfldzkyzscvijrh && !var3.bbbjcgslqsmljkzwfpu && var2.field_1724 != null && var2.field_1687 != null) {
         var3.bbywpfldzkyzscvijrh = true;
         var3.bqiqwgcwfiqfcqiznbm = var2.field_1724;
         var3.bsgjhcgcrotdlheiueq = var2.field_1687;
         var3.bbwsqhnbxgzxwhfqwew = var2.method_1562();
         var3.bwifmgrvlwuvclayism = var2.field_1724.field_6012;
         bmgwuanjoyyjunrgrbg var4 = bmgwuanjoyyjunrgrbg.blcudhkgkfvnwanfbrd;
         var4.bobwzwehhhdsnmvhjhg(var2.field_1724, var2.field_1687);
         var3.bbozvsmgytpykxnhyhn = var4.sequence();
         HashSet var5 = new HashSet();

         for (bmgwuanjoyyjunrgrbg.benumylyzzmtucdkghr var7 : var4.bhbkbpwqletbwrkclih()) {
            var5.add(var7.id());
         }

         var3.brsgtmnmjullwarcbow = Set.copyOf(var5);
         bldeddbcafnqzylrsjj++;
         bzmjafghqhyoewxwcdt(benumylyzzmtucdkghr(var0, "native_use_attempt", "Calling the native item use once"));
      }
   }

   public static void bkctflqpmnptkckehdv(long var0, String var2, boolean var3) {
      bkctflqpmnptkckehdv(var0, false, var2, var3);
   }

   public static void bkctflqpmnptkckehdv(long var0, boolean var2, String var3, boolean var4) {
      if (!bcjmlajhoxkqukplipx.containsKey(var0)) {
         bltvwyjyoacovhekmeu.benumylyzzmtucdkghr var5 = (bltvwyjyoacovhekmeu.benumylyzzmtucdkghr)bxqfrfuxvdlffjmlnvl.get(var0);
         if (var5 != null && !var5.bbbjcgslqsmljkzwfpu) {
            var5.bbbjcgslqsmljkzwfpu = true;
            benkhtlrhnvxmqehxil.bhchzcpptyvoksmewkr(var0, var2);
            JsonObject var6 = benumylyzzmtucdkghr(var0, var2 ? "no_route" : "rejected", var3);
            var6.addProperty("native_use_attempted", var5.bbywpfldzkyzscvijrh);
            bzmjafghqhyoewxwcdt(var6);
            bvvjsfohvxmiundfxqx(var0, "not thrown: " + bhnyobjszccctklbxfm(var3));
         }
      }
   }

   public static void bkctflqpmnptkckehdv(
      long var0,
      class_746 var2,
      class_638 var3,
      Object var4,
      class_1657 var5,
      bsjkwhcsboophojdsub.benumylyzzmtucdkghr var6,
      bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var7,
      int var8,
      int var9,
      boolean var10
   ) {
      bltvwyjyoacovhekmeu.benumylyzzmtucdkghr var11 = (bltvwyjyoacovhekmeu.benumylyzzmtucdkghr)bxqfrfuxvdlffjmlnvl.get(var0);
      if (var11 != null && !var11.bbbjcgslqsmljkzwfpu && !bcjmlajhoxkqukplipx.containsKey(var0)) {
         var11.bbbjcgslqsmljkzwfpu = true;
         bamaxuewetgpkogcuml++;
         JsonObject var12 = benumylyzzmtucdkghr(
            var0, "native_use_success", var7 == null ? "Native use accepted without a received forecast" : "Awaiting owned native projectile evidence"
         );
         bkctflqpmnptkckehdv(var12, var2, var5, var6, var7, var8, var9);
         bzmjafghqhyoewxwcdt(var12);
         bvvjsfohvxmiundfxqx(var0, "thrown");
         if (!benkhtlrhnvxmqehxil.bkctflqpmnptkckehdv(var0, var6)) {
            bafhrtyypcpsxdecbju++;
            bzmjafghqhyoewxwcdt(benumylyzzmtucdkghr(var0, "unknown", "Native use succeeded without valid frozen launch features"));
         } else {
            bltvwyjyoacovhekmeu.bfxqezogxjgsojjjzvw var13 = new bltvwyjyoacovhekmeu.bfxqezogxjgsojjjzvw();
            var13.id = var0;
            var13.btucluukewxtwttpdgr = var11;
            var13.target = var5;
            var13.bayctagptgahrrddfdb = var6;
            var13.bcqerxuhiisdewqvtvg = var7;
            var13.bsyttzthjgatbljqbiu = var8;
            var13.bivpacwugczvyjogptr = var7 == null ? -1 : var7.observedTick();
            var13.bgrwttlvgazjzcdwlph = var10;
            var13.bkkxhvqiunwavggcxhn = var11.bgbvawwsdhgslakewet && var11.bolksjalsodjuhgiytk && var7 != null;
            if (var11.bbywpfldzkyzscvijrh
               && var11.bqiqwgcwfiqfcqiznbm == var2
               && var11.bsgjhcgcrotdlheiueq == var3
               && var11.bbwsqhnbxgzxwhfqwew == var4
               && var2 == buonyusprzkfwmoyblb
               && var3 == bmhrqyuzbqmhhzqdrnu
               && var4 == bizajtwdwxlfphhqsan
               && var5 != null
               && (var7 == null || var7.target() == var5 && var9 >= 0 && (long)var8 - var13.bivpacwugczvyjogptr == var9)
               && var8 == var11.bwifmgrvlwuvclayism) {
               while (bcjmlajhoxkqukplipx.size() >= 8) {
                  bkctflqpmnptkckehdv(
                     (bltvwyjyoacovhekmeu.bfxqezogxjgsojjjzvw)bcjmlajhoxkqukplipx.values().iterator().next(),
                     bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN,
                     "Pending analysis budget reached"
                  );
               }

               bcjmlajhoxkqukplipx.put(var0, var13);
            } else {
               bkctflqpmnptkckehdv(var13, bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN, "Launch receive context unavailable");
            }
         }
      }
   }

   public static void bkqwcwztlxwclxcyymk() {
      bpcvfjofowxjaokmmpr();
      if (!bcjmlajhoxkqukplipx.isEmpty() && buonyusprzkfwmoyblb != null) {
         bqvfnbleutdmpguxhqn.bpmgpfogmmzpjwglhuk();

         for (bltvwyjyoacovhekmeu.bfxqezogxjgsojjjzvw var1 : List.copyOf(bcjmlajhoxkqukplipx.values())) {
            int var2 = buonyusprzkfwmoyblb.field_6012;
            if (var2 < var1.bsyttzthjgatbljqbiu || var2 - var1.bsyttzthjgatbljqbiu > 60) {
               bkctflqpmnptkckehdv(var1, bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN, "Analysis deadline reached");
            } else if (var1.target != null && bmhrqyuzbqmhhzqdrnu.method_8469(var1.target.method_5628()) == var1.target) {
               bkctflqpmnptkckehdv(var1);
               List var3 = bmgwuanjoyyjunrgrbg.blcudhkgkfvnwanfbrd.bhbkbpwqletbwrkclih();
               if (var1.pearlId < 0) {
                  List var4 = var3.stream()
                     .filter(
                        var1x -> !var1.btucluukewxtwttpdgr.brsgtmnmjullwarcbow.contains(var1x.id())
                           && var1x.addedTick() >= var1.bsyttzthjgatbljqbiu
                           && bemrxpztnfflzmwnnsx(var1x.id())
                     )
                     .toList();
                  if (var4.size() > 1) {
                     bkctflqpmnptkckehdv(var1, bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN, "Ambiguous owned projectile receipts");
                     continue;
                  }

                  if (var4.size() == 1) {
                     var1.pearlId = ((bmgwuanjoyyjunrgrbg.benumylyzzmtucdkghr)var4.getFirst()).id();
                  } else if (var2 - var1.bsyttzthjgatbljqbiu > 16) {
                     bkctflqpmnptkckehdv(var1, bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN, "No unique owned projectile receipt");
                  }

                  if (var1.pearlId < 0) {
                     continue;
                  }
               }

               bmgwuanjoyyjunrgrbg.benumylyzzmtucdkghr var14 = (bmgwuanjoyyjunrgrbg.benumylyzzmtucdkghr)var3.stream()
                  .filter(var1x -> var1x.id() == var1.pearlId)
                  .findFirst()
                  .orElse(null);
               if (var14 == null) {
                  bkctflqpmnptkckehdv(var1, bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN, "Owned projectile receipt expired");
               } else {
                  if (bmhrqyuzbqmhhzqdrnu.method_8469(var1.pearlId) instanceof class_1684 var5) {
                     class_243 var16 = var5.method_43389().method_60933();
                     bkctflqpmnptkckehdv(var1, var16, var2);
                  }

                  if (var14.removed()) {
                     List var15 = bmgwuanjoyyjunrgrbg.blcudhkgkfvnwanfbrd
                        .bcwlpylawpxmbbjmlyn()
                        .stream()
                        .filter(
                           var2x -> var2x.sequence() > var1.btucluukewxtwttpdgr.bbozvsmgytpykxnhyhn && Math.abs((long)var2x.tick() - var14.updatedTick()) <= 2L
                        )
                        .toList();
                     if (!var15.isEmpty() || var2 - var14.updatedTick() > 3) {
                        long var17 = var3.stream().filter(var1x -> var1x.removed() && Math.abs((long)var1x.updatedTick() - var14.updatedTick()) <= 2L).count();
                        bmgwuanjoyyjunrgrbg.bkctflqpmnptkckehdv var8 = var15.size() == 1 ? (bmgwuanjoyyjunrgrbg.bkctflqpmnptkckehdv)var15.getFirst() : null;
                        class_243 var9 = var8 == null ? null : new class_243(var8.position().x(), var8.position().y(), var8.position().z());
                        double var10 = 1.6
                           + benumylyzzmtucdkghr(var1.bayctagptgahrrddfdb.ownVelocity())
                           + benumylyzzmtucdkghr(var1.bayctagptgahrrddfdb.opponentVelocity());
                        bmkidlfjcznggslzmyx.bkctflqpmnptkckehdv var12 = new bmkidlfjcznggslzmyx.bkctflqpmnptkckehdv(
                           bmgwuanjoyyjunrgrbg.blcudhkgkfvnwanfbrd.btktsyzjpevueiiqpxe(buonyusprzkfwmoyblb, bmhrqyuzbqmhhzqdrnu, var1.pearlId),
                           var17 == 1L,
                           var15.size() == 1,
                           var1.bzizsxxzqsgezxppxpw,
                           var1.bmvnaickxallajqvbdm,
                           var1.bijsunmnsasfqmeohun,
                           var1.bsyttzthjgatbljqbiu,
                           var1.bxlfvuzvdglrmhbpagr,
                           var14.updatedTick(),
                           var8 == null ? -1 : var8.tick(),
                           var1.biviyzkazhstasdedwy,
                           var1.bodiwnhpzejvpcjixhu,
                           bfxqezogxjgsojjjzvw(var9, var1.targetBox),
                           bfxqezogxjgsojjjzvw(var1.btmlczyezkkccimfvne, var1.targetBox),
                           var9 != null && var1.btmlczyezkkccimfvne != null ? var9.method_1022(var1.btmlczyezkkccimfvne) : Double.NaN,
                           var10
                        );
                        bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw var13 = bmkidlfjcznggslzmyx.bkctflqpmnptkckehdv(var12);
                        bkctflqpmnptkckehdv(
                           var1,
                           var13,
                           var13 == bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN
                              ? "Insufficient unambiguous received terminal evidence"
                              : "Correlated received geometry; not a server hit acknowledgement"
                        );
                     }
                  }
               }
            } else {
               bkctflqpmnptkckehdv(var1, bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN, "Target identity changed");
            }
         }
      }
   }

   private static boolean bemrxpztnfflzmwnnsx(int var0) {
      for (bltvwyjyoacovhekmeu.bfxqezogxjgsojjjzvw var2 : bcjmlajhoxkqukplipx.values()) {
         if (var2.pearlId == var0) {
            return false;
         }
      }

      return true;
   }

   private static void bkctflqpmnptkckehdv(bltvwyjyoacovhekmeu.bfxqezogxjgsojjjzvw var0) {
      bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr var1 = bqvfnbleutdmpguxhqn.bvdpwmeksstpuskuqac(var0.target);
      if (var1 != null) {
         brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var2 = var1.estimate();
         int var3 = var2.observedTick();
         if (var3 > var0.biviyzkazhstasdedwy && var3 >= var0.bsyttzthjgatbljqbiu) {
            brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var4 = var2.position();
            brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var5 = var2.bounds();
            if (var4.finite() && var5.finite()) {
               var0.biviyzkazhstasdedwy = var3;
               var0.bijsunmnsasfqmeohun++;
               var0.bmazptpzqpgjerzhhzf = new class_243(var4.x(), var4.y(), var4.z());
               var0.targetBox = new class_238(var5.minX(), var5.minY(), var5.minZ(), var5.maxX(), var5.maxY(), var5.maxZ());
               var0.bqdipxlpzrzonajusuv = var0.bcqerxuhiisdewqvtvg == null ? Double.NaN : (double)var3 - var0.bivpacwugczvyjogptr;
               var0.bjlvizrfspxbluqirra = var0.bcqerxuhiisdewqvtvg == null ? null : var0.bcqerxuhiisdewqvtvg.bdweqfedteebsuatzjt(var0.bqdipxlpzrzonajusuv);
               if (var0.bnpufbxnfqoalsqsvkf.size() < 48) {
                  var0.bnpufbxnfqoalsqsvkf.add(new bltvwyjyoacovhekmeu.bkctflqpmnptkckehdv(var3, var0.bmazptpzqpgjerzhhzf));
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(bltvwyjyoacovhekmeu.bfxqezogxjgsojjjzvw var0, class_243 var1, int var2) {
      if (bsnsgoscledcgljnroo(var1) && (var0.btmlczyezkkccimfvne == null || !(var1.method_1025(var0.btmlczyezkkccimfvne) <= 1.0E-12))) {
         if (var0.btmlczyezkkccimfvne != null) {
            int var3 = var2 - var0.bxlfvuzvdglrmhbpagr;
            if (var3 < 1 || var3 > 2) {
               var0.bzizsxxzqsgezxppxpw = false;
            }

            var0.bmvnaickxallajqvbdm++;
            if (var3 <= 2 && var0.targetBox != null && Math.abs((long)var0.biviyzkazhstasdedwy - var2) <= 1L) {
               Optional var4 = var0.targetBox.method_992(var0.btmlczyezkkccimfvne, var1);
               if (var4.isPresent()) {
                  class_3965 var5 = bmhrqyuzbqmhhzqdrnu.method_17742(
                     new class_3959(var0.btmlczyezkkccimfvne, var1, class_3960.field_17558, class_242.field_1348, buonyusprzkfwmoyblb)
                  );
                  if (var5.method_17783() == class_240.field_1333
                     || ((class_243)var4.get()).method_1025(var0.btmlczyezkkccimfvne) < var5.method_17784().method_1025(var0.btmlczyezkkccimfvne) - 1.0E-8) {
                     var0.bodiwnhpzejvpcjixhu = true;
                  }
               }
            }
         }

         var0.btmlczyezkkccimfvne = var1;
         var0.bxlfvuzvdglrmhbpagr = var2;
         if (var0.bzimeahsmcdwuqbkfpu.size() < 48) {
            var0.bzimeahsmcdwuqbkfpu.add(new bltvwyjyoacovhekmeu.bkctflqpmnptkckehdv(var2, var1));
         }
      }
   }

   private static void bpcvfjofowxjaokmmpr() {
      class_310 var0 = class_310.method_1551();
      if (var0.field_1724 != buonyusprzkfwmoyblb || var0.field_1687 != bmhrqyuzbqmhhzqdrnu || var0.method_1562() != bizajtwdwxlfphhqsan) {
         for (bltvwyjyoacovhekmeu.bfxqezogxjgsojjjzvw var2 : List.copyOf(bcjmlajhoxkqukplipx.values())) {
            bkctflqpmnptkckehdv(var2, bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN, "Player, world or connection changed");
         }

         for (Entry var4 : List.copyOf(bxqfrfuxvdlffjmlnvl.entrySet())) {
            if (!((bltvwyjyoacovhekmeu.benumylyzzmtucdkghr)var4.getValue()).bbbjcgslqsmljkzwfpu) {
               bkctflqpmnptkckehdv((Long)var4.getKey(), false, "Player, world or connection changed", false);
            }
         }

         benkhtlrhnvxmqehxil.bfmtwyfyiykalzmsxfp();
         bxqfrfuxvdlffjmlnvl.clear();
         buonyusprzkfwmoyblb = var0.field_1724;
         bmhrqyuzbqmhhzqdrnu = var0.field_1687;
         bizajtwdwxlfphhqsan = var0.method_1562();
      }
   }

   private static void bkctflqpmnptkckehdv(bltvwyjyoacovhekmeu.bfxqezogxjgsojjjzvw var0, bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw var1, String var2) {
      class_310 var3 = class_310.method_1551();
      boolean var4 = var0.btucluukewxtwttpdgr.bqiqwgcwfiqfcqiznbm == buonyusprzkfwmoyblb
         && var0.btucluukewxtwttpdgr.bsgjhcgcrotdlheiueq == bmhrqyuzbqmhhzqdrnu
         && var0.btucluukewxtwttpdgr.bbwsqhnbxgzxwhfqwew == bizajtwdwxlfphhqsan
         && var3.field_1724 == buonyusprzkfwmoyblb
         && var3.field_1687 == bmhrqyuzbqmhhzqdrnu
         && var3.method_1562() == bizajtwdwxlfphhqsan;
      bsjkwhcsboophojdsub.bsxubcxqdnuuobulofm var5 = new bsjkwhcsboophojdsub.bsxubcxqdnuuobulofm(
         var0.id,
         var0.bayctagptgahrrddfdb,
         var0.pearlId >= 0,
         var4,
         var0.bzizsxxzqsgezxppxpw && var0.bkkxhvqiunwavggcxhn,
         var0.bmvnaickxallajqvbdm,
         var0.bijsunmnsasfqmeohun,
         var0.bqdipxlpzrzonajusuv,
         boywqhgueiwfaisthrc(var0.bjlvizrfspxbluqirra),
         boywqhgueiwfaisthrc(var0.bmazptpzqpgjerzhhzf),
         var0.bkkxhvqiunwavggcxhn ? var1 : bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN
      );
      bsjkwhcsboophojdsub.bqvfnbleutdmpguxhqn var6 = benkhtlrhnvxmqehxil.bkctflqpmnptkckehdv(var5);
      bcjmlajhoxkqukplipx.remove(var0.id);
      JsonObject var7 = benumylyzzmtucdkghr(var0.id, var6.outcome().name().toLowerCase(Locale.ROOT), var2);
      var7.addProperty("classification", "client_received_observation_not_server_hit_acknowledgement");
      var7.addProperty("pearl_id", var0.pearlId);
      var7.addProperty("received_segments", var0.bmvnaickxallajqvbdm);
      var7.addProperty("received_target_samples", var0.bijsunmnsasfqmeohun);
      var7.addProperty("complete_track", var0.bzizsxxzqsgezxppxpw);
      var7.addProperty("verified_route", var0.btucluukewxtwttpdgr.bgbvawwsdhgslakewet && var0.btucluukewxtwttpdgr.bolksjalsodjuhgiytk);
      var7.addProperty("calibration_eligible", var0.bkkxhvqiunwavggcxhn);
      var7.addProperty("received_forecast_present", var0.bcqerxuhiisdewqvtvg != null);
      var7.addProperty("launch_tick", var0.bsyttzthjgatbljqbiu);
      if (var0.bcqerxuhiisdewqvtvg != null) {
         var7.addProperty("forecast_origin_tick", var0.bivpacwugczvyjogptr);
      }

      var7.addProperty("comparison_receipt_tick", var0.biviyzkazhstasdedwy);
      if (Double.isFinite(var0.bqdipxlpzrzonajusuv)) {
         var7.addProperty("comparison_horizon_ticks", var0.bqdipxlpzrzonajusuv);
      }

      var7.add("own_velocity", bkctflqpmnptkckehdv(var0.bayctagptgahrrddfdb.ownVelocity()));
      var7.add("opponent_velocity", bkctflqpmnptkckehdv(var0.bayctagptgahrrddfdb.opponentVelocity()));
      var7.addProperty("target_id", var0.bayctagptgahrrddfdb.targetId());
      var7.add("base_prediction_origin", bkctflqpmnptkckehdv(boywqhgueiwfaisthrc(var0.bjlvizrfspxbluqirra)));
      var7.add("received_target_origin", bkctflqpmnptkckehdv(boywqhgueiwfaisthrc(var0.bmazptpzqpgjerzhhzf)));
      var7.addProperty("calibration_accepted", var6.accepted());
      var7.addProperty("calibration_active", var6.active());
      var7.addProperty("calibration_samples", var6.qualifiedSamples());
      var7.addProperty("calibration_reason", var6.reason());
      var7.add("velocity_correction", bkctflqpmnptkckehdv(var6.velocityCorrection()));
      var7.add("pearl_received_endpoints", bhlnjkjecynkkuuajfo(var0.bzimeahsmcdwuqbkfpu));
      var7.add("target_received_endpoints", bhlnjkjecynkkuuajfo(var0.bnpufbxnfqoalsqsvkf));
      bzmjafghqhyoewxwcdt(var7);
      if (var0.bgrwttlvgazjzcdwlph && var4 && buonyusprzkfwmoyblb != null) {
         String var8 = switch (var6.outcome()) {
            case OBSERVED_CONTACT -> "observed contact";
            case OBSERVED_MISS -> "observed miss";
            case UNKNOWN -> "result unknown";
         };
         com.bulletclient.client.module.modules.combat.bylqppvrivjcegolaag.bvadtgpruvqrxlsqmkd(
            String.format(
               Locale.ROOT,
               "[PearlStrike] #%d %s; speed you %.2f / target %.2f; learning %d/%d",
               var0.id,
               var8,
               benumylyzzmtucdkghr(var0.bayctagptgahrrddfdb.ownVelocity()),
               benumylyzzmtucdkghr(var0.bayctagptgahrrddfdb.opponentVelocity()),
               var6.qualifiedSamples(),
               4
            )
         );
      }
   }

   private static JsonObject benumylyzzmtucdkghr(long var0, String var2, String var3) {
      JsonObject var4 = new JsonObject();
      var4.addProperty("schema", 2);
      var4.addProperty("session_id", bjpuifilefbdcurwyyu);
      var4.addProperty("calibration_scope", "current_player_world_connection");
      var4.addProperty("time_utc", Instant.now().toString());
      var4.addProperty("attempt", var0);
      var4.addProperty("event", var2);
      var4.addProperty("reason", var3);
      bsjkwhcsboophojdsub.brtrqdjaojhkiehriqq var5 = benkhtlrhnvxmqehxil.bhzytqqjwqhbryjrurl();
      var4.addProperty("presses", var5.presses());
      var4.addProperty("native_use_attempts", bldeddbcafnqzylrsjj);
      var4.addProperty("native_use_successes", bamaxuewetgpkogcuml);
      var4.addProperty("no_route", var5.noRoute());
      var4.addProperty("observed_contacts", var5.contacts());
      var4.addProperty("observed_misses", var5.misses());
      var4.addProperty("unknown", var5.unknown() + bafhrtyypcpsxdecbju);
      var4.addProperty("calibrated", var5.calibrated());
      var4.addProperty("dropped_records", buodhlzbfhsrqxcynbe.get());
      bltvwyjyoacovhekmeu.benumylyzzmtucdkghr var6 = (bltvwyjyoacovhekmeu.benumylyzzmtucdkghr)bxqfrfuxvdlffjmlnvl.get(var0);
      if (var6 != null && var6.bgbvawwsdhgslakewet) {
         var4.addProperty("strategy", var6.bolksjalsodjuhgiytk ? "verified_route" : "best_effort");
         var4.addProperty("verified_route", var6.bolksjalsodjuhgiytk);
         var4.addProperty("plan_reason", var6.bkcfwufbsqqnrzzxtod);
         if (Float.isFinite(var6.bvplzfyhscpbgidrgit)) {
            var4.addProperty("native_use_yaw", var6.bvplzfyhscpbgidrgit);
         }

         if (Float.isFinite(var6.bjhwiovwzumxeixzasy)) {
            var4.addProperty("native_use_pitch", var6.bjhwiovwzumxeixzasy);
         }
      }

      class_310 var7 = class_310.method_1551();
      if (var7 != null && var7.field_1724 != null) {
         var4.addProperty("own_on_ground", var7.field_1724.method_24828());
         var4.addProperty("own_fall_flying", var7.field_1724.method_6128());
         var4.addProperty("own_swimming", var7.field_1724.method_5681());
         var4.addProperty("own_sprinting", var7.field_1724.method_5624());
         var4.addProperty("own_using_item", var7.field_1724.method_6115());
         var4.add("client_known_own_velocity", bkctflqpmnptkckehdv(boywqhgueiwfaisthrc(var7.field_1724.method_60478())));
      }

      if (bmijsyxxzwdidtcyqbv != null) {
         var4.addProperty("previous_writer_error", bmijsyxxzwdidtcyqbv);
      }

      return var4;
   }

   private static void bkctflqpmnptkckehdv(
      JsonObject var0,
      class_746 var1,
      class_1657 var2,
      bsjkwhcsboophojdsub.benumylyzzmtucdkghr var3,
      bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var4,
      int var5,
      int var6
   ) {
      var0.addProperty("launch_tick", var5);
      var0.addProperty("received_forecast_present", var4 != null);
      if (var4 != null) {
         var0.addProperty("forecast_origin_tick", var4.observedTick());
         var0.addProperty("raw_age", var6);
      }

      if (var1 != null) {
         var0.add("client_player_origin", bkctflqpmnptkckehdv(boywqhgueiwfaisthrc(var1.method_73189())));
         var0.add("client_launch_eye_origin", bkctflqpmnptkckehdv(boywqhgueiwfaisthrc(var1.method_33571())));
      }

      if (var3 != null) {
         var0.add("own_velocity", bkctflqpmnptkckehdv(var3.ownVelocity()));
         var0.add("opponent_velocity", bkctflqpmnptkckehdv(var3.opponentVelocity()));
         var0.addProperty("target_id", var3.targetId());
      }

      if (var2 != null) {
         var0.addProperty("client_target_entity_id", var2.method_5628());
         var0.add("client_target_origin", bkctflqpmnptkckehdv(boywqhgueiwfaisthrc(var2.method_73189())));
         class_238 var7 = var2.method_5829();
         JsonArray var8 = new JsonArray();

         for (double var12 : new double[]{var7.field_1323, var7.field_1322, var7.field_1321, var7.field_1320, var7.field_1325, var7.field_1324}) {
            var8.add(var12);
         }

         var0.add("client_target_box", var8);
      }

      var0.addProperty("launch_geometry_source", "client_player_eye_and_target_state_not_received_projectile_evidence");
   }

   private static void bvvjsfohvxmiundfxqx(long var0, String var2) {
      try {
         com.bulletclient.client.module.modules.combat.bylqppvrivjcegolaag.bxlraztmllphwtpnrkh("PearlStrike #" + var0 + ": " + var2);
      } catch (RuntimeException var4) {
         bmijsyxxzwdidtcyqbv = "AttemptChatUnavailable";
      }
   }

   private static String bhnyobjszccctklbxfm(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.replace('\n', ' ').replace('\r', ' ').replace('\t', ' ').trim();
         return var1.length() <= 110 ? var1 : var1.substring(0, 107) + "...";
      } else {
         return "unavailable";
      }
   }

   private static void bzmjafghqhyoewxwcdt(JsonObject var0) {
      class_310 var1 = class_310.method_1551();
      if (var1 != null && var1.field_1697 != null) {
         Path var2 = var1.field_1697.toPath().resolve("config/bclient/diagnostics/pearlstrike.jsonl");
         String var3 = var0 + System.lineSeparator();
         bmazylkxosrgcckxbiw.execute(() -> {
            try {
               Files.createDirectories(var2.getParent());
               if (Files.exists(var2, new LinkOption[0]) && Files.size(var2) + var3.getBytes(StandardCharsets.UTF_8).length > 2097152L) {
                  Files.move(var2, var2.resolveSibling("pearlstrike.previous.jsonl"), StandardCopyOption.REPLACE_EXISTING);
               }

               Files.writeString(var2, var3, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
               bmijsyxxzwdidtcyqbv = null;
            } catch (RuntimeException | IOException var3x) {
               bmijsyxxzwdidtcyqbv = var3x.getClass().getSimpleName();
               buodhlzbfhsrqxcynbe.incrementAndGet();
            }
         });
      } else {
         bmijsyxxzwdidtcyqbv = "GameDirectoryUnavailable";
         buodhlzbfhsrqxcynbe.incrementAndGet();
      }
   }

   private static JsonArray bhlnjkjecynkkuuajfo(List<bltvwyjyoacovhekmeu.bkctflqpmnptkckehdv> var0) {
      JsonArray var1 = new JsonArray();

      for (bltvwyjyoacovhekmeu.bkctflqpmnptkckehdv var3 : var0) {
         JsonObject var4 = new JsonObject();
         var4.addProperty("receipt_tick", var3.tick);
         var4.add("origin", bkctflqpmnptkckehdv(boywqhgueiwfaisthrc(var3.position)));
         var1.add(var4);
      }

      return var1;
   }

   private static JsonArray bkctflqpmnptkckehdv(bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var0) {
      JsonArray var1 = new JsonArray();
      if (var0 != null && Double.isFinite(var0.x()) && Double.isFinite(var0.y()) && Double.isFinite(var0.z())) {
         var1.add(var0.x());
         var1.add(var0.y());
         var1.add(var0.z());
      }

      return var1;
   }

   private static bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz boywqhgueiwfaisthrc(class_243 var0) {
      return var0 == null ? null : new bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private static boolean bsnsgoscledcgljnroo(class_243 var0) {
      return var0 != null && Double.isFinite(var0.field_1352) && Double.isFinite(var0.field_1351) && Double.isFinite(var0.field_1350);
   }

   private static double benumylyzzmtucdkghr(bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var0) {
      return var0 == null ? 0.0 : Math.hypot(Math.hypot(var0.x(), var0.z()), var0.y());
   }

   private static double bfxqezogxjgsojjjzvw(class_243 var0, class_238 var1) {
      if (var0 != null && var1 != null && bsnsgoscledcgljnroo(var0)) {
         double var2 = Math.max(var1.field_1323 - var0.field_1352, Math.max(0.0, var0.field_1352 - var1.field_1320));
         double var4 = Math.max(var1.field_1322 - var0.field_1351, Math.max(0.0, var0.field_1351 - var1.field_1325));
         double var6 = Math.max(var1.field_1321 - var0.field_1350, Math.max(0.0, var0.field_1350 - var1.field_1324));
         return Math.hypot(Math.hypot(var2, var6), var4);
      } else {
         return Double.NaN;
      }
   }

   private static final class benumylyzzmtucdkghr {
      boolean bbywpfldzkyzscvijrh;
      boolean bbbjcgslqsmljkzwfpu;
      boolean bgbvawwsdhgslakewet;
      boolean bolksjalsodjuhgiytk;
      float bvplzfyhscpbgidrgit;
      float bjhwiovwzumxeixzasy;
      String bkcfwufbsqqnrzzxtod;
      long bbozvsmgytpykxnhyhn;
      Set<Integer> brsgtmnmjullwarcbow = Set.of();
      class_746 bqiqwgcwfiqfcqiznbm;
      class_638 bsgjhcgcrotdlheiueq;
      class_634 bbwsqhnbxgzxwhfqwew;
      int bwifmgrvlwuvclayism;
   }

   private static final class bfxqezogxjgsojjjzvw {
      long id;
      bltvwyjyoacovhekmeu.benumylyzzmtucdkghr btucluukewxtwttpdgr;
      class_1657 target;
      bsjkwhcsboophojdsub.benumylyzzmtucdkghr bayctagptgahrrddfdb;
      bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv bcqerxuhiisdewqvtvg;
      int bsyttzthjgatbljqbiu;
      int bivpacwugczvyjogptr;
      int biviyzkazhstasdedwy = Integer.MIN_VALUE;
      int bijsunmnsasfqmeohun;
      int pearlId = -1;
      int bxlfvuzvdglrmhbpagr;
      int bmvnaickxallajqvbdm;
      boolean bgrwttlvgazjzcdwlph;
      boolean bzizsxxzqsgezxppxpw = true;
      boolean bodiwnhpzejvpcjixhu;
      boolean bkkxhvqiunwavggcxhn;
      class_243 btmlczyezkkccimfvne;
      class_243 bmazptpzqpgjerzhhzf;
      class_243 bjlvizrfspxbluqirra;
      class_238 targetBox;
      double bqdipxlpzrzonajusuv;
      final List<bltvwyjyoacovhekmeu.bkctflqpmnptkckehdv> bzimeahsmcdwuqbkfpu = new ArrayList();
      final List<bltvwyjyoacovhekmeu.bkctflqpmnptkckehdv> bnpufbxnfqoalsqsvkf = new ArrayList();
   }

   private record bkctflqpmnptkckehdv(int tick, class_243 position) {
   }
}
