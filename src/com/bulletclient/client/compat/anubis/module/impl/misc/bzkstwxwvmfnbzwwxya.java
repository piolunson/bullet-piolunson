package com.bulletclient.client.compat.anubis.module.impl.misc;

import com.bulletclient.client.compat.anubis.event.bjbuqboszjjecjhwvtr;
import com.bulletclient.client.compat.anubis.util.bxncoqjatpdqxpxgouc;
import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BiConsumer;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1109;
import net.minecraft.class_1934;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_268;
import net.minecraft.class_2703;
import net.minecraft.class_310;
import net.minecraft.class_3417;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_8042;
import net.minecraft.class_2703.class_2705;
import net.minecraft.class_2703.class_5893;

@Environment(EnvType.CLIENT)
public final class bzkstwxwvmfnbzwwxya extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   public static final List<String> bhiyxfgxnkwleupdrcl = List.of(
      "FluffyMaster07",
      "archivePedro",
      "Munkerlich",
      "Frenk_Btw",
      "Napooo_",
      "auzzitech",
      "CryptoDaveYT",
      "W1zox_",
      "ZEEF69",
      "showered",
      "CaptainMoose35",
      "BobIsFound",
      "NoahvdAa",
      "0GSummer",
      "LzouzMP5",
      "Pastagamer08",
      "u_vv",
      "Owen1212055",
      "Splaterd",
      "Fallerfly",
      "Bloodspulse",
      "_chaon",
      "Dough4",
      "evify"
   );
   private static final Set<String> bwoysuxljpxjqwwflmq = blsagclgmzaezhezdfp();
   private static final com.bulletclient.client.compat.anubis.util.staff.bfxqezogxjgsojjjzvw bcthoulukloxlldwtsr = new com.bulletclient.client.compat.anubis.util.staff.bfxqezogxjgsojjjzvw(
      "Ranks + Markers + Team",
      "owner, co-owner, manager, admin, administrator, developer, dev, sr-admin, sr-mod, senior-mod, moderator, mod, trial-mod, sr-helper, senior-helper, helper, trial-helper, support, staff",
      "U+2605 U+2606 U+2726 U+2727 U+272A U+272F U+2730 U+2B50",
      false,
      5,
      String.join(",", bhiyxfgxnkwleupdrcl),
      ""
   );
   private static final int bfoovilzhwwvxotdnmu = 10;
   private static final int baslxakgngwjlxerbkm = 60;
   private static final int bagwytfhleawkxnkliu = 2;
   private static final int bfatqxrsgwaxcpapxre = 3;
   private static final int bbsoiihiwcztjwpvilj = 5;
   private static final int bzkxqvrlbuyglvxxsxy = 20;
   public static final long bqpiuenjgqvzczotldi = 4000L;
   private static final long berpmslbvvppwpulypr = 120000L;
   private static final long bqofixiqcupataciwtz = 600000L;
   private static final int bbegijnurmuplfuhokt = 8;
   private static final float bueriibhhcwcsxznaqt = 3.0F;
   private static final long bozazdxsgfmlioadscf = 5000L;
   private static final long bnoljqgnunbybkqojcz = 10000L;
   private static final long bibsxvlzlgtktscjvou = 10000L;
   private static final long bkoelaudsqvnlwyqews = 10000L;
   private static final Pattern bvsgelactntabshuges = Pattern.compile("[.*]?[A-Za-z0-9_]{1,16}");
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bsnqcumdsstmlhrpiyo = this.bkctflqpmnptkckehdv(
      "server-alert", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Region Alert", true)
   );
   private final Map<UUID, bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn> bkghfjhcdskpypfcsdr = new LinkedHashMap();
   private List<bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn> bvgvjwjtkdzfjrbbbsd = List.of();
   private boolean bnnnoytwcnmxymkltxr;
   private final Map<UUID, bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr> bxmccfiqvdzqvvncsef = new HashMap();
   private final Map<UUID, bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq> brjzlzonhpxtuemfsma = new HashMap();
   private final Queue<bzkstwxwvmfnbzwwxya.bfxqezogxjgsojjjzvw> bwbzaoqebrhfbbbsjas = new ConcurrentLinkedQueue();
   private final Map<UUID, String> bfvkvoyfjwxhfoplqae = new LinkedHashMap();
   private final com.bulletclient.client.compat.anubis.util.staff.benumylyzzmtucdkghr buotqjgwwzmqrrvmudm = new com.bulletclient.client.compat.anubis.util.staff.benumylyzzmtucdkghr();
   private class_634 bbwsqhnbxgzxwhfqwew;
   private final com.bulletclient.client.compat.anubis.util.staff.bkctflqpmnptkckehdv bhexrfkyafohqgfmjum = new com.bulletclient.client.compat.anubis.util.staff.bkctflqpmnptkckehdv();
   private int blneyvaqkxgxolstwbd;
   private int blmbclkzocstjvrqigb;
   private boolean bbdkopomyxfqgdiyzeu;
   private int bkgeluitqbpurbzsbug;
   private int buaayhobqjvmoubvpzy;

   public bzkstwxwvmfnbzwwxya() {
      super("staff-list", "Staff List", "Lists online DonutSMP staff.", com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bmptaypabtwkqrzonfw);
      this.brxpnmzptdkxjeztnus();
      this.bsnqcumdsstmlhrpiyo.bqvfnbleutdmpguxhqn(() -> {
         if (!this.bsnqcumdsstmlhrpiyo.bmwcsftxhkayxvxszyk()) {
            this.bdkvztpzvprgqmrojlt();
         }
      });
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bspfiunjeqnhgfxjgaj();
      class_310 var1 = class_310.method_1551();
      this.bbwsqhnbxgzxwhfqwew = var1.method_1562();
      this.bhexrfkyafohqgfmjum.bupjcdexpmkvgzzrtxp();
      this.blmbclkzocstjvrqigb = 0;
      this.blneyvaqkxgxolstwbd = 0;
      this.bbdkopomyxfqgdiyzeu = false;
      this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya.TYPE, bjbuqboszjjecjhwvtr.POST, this::onTick);
      this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.event.impl.bvgzgwrclrwtmyyzdmz.TYPE, this::bkctflqpmnptkckehdv);
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bspfiunjeqnhgfxjgaj();
      this.bbwsqhnbxgzxwhfqwew = null;
      this.bhexrfkyafohqgfmjum.bupjcdexpmkvgzzrtxp();
      this.blneyvaqkxgxolstwbd = 0;
      this.blmbclkzocstjvrqigb = 0;
      this.bbdkopomyxfqgdiyzeu = false;
      this.bkgeluitqbpurbzsbug = 0;
      com.bulletclient.client.compat.anubis.gui.bvgzgwrclrwtmyyzdmz.btewvctgzwuxdhjclwb();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bspfiunjeqnhgfxjgaj();
      this.bbwsqhnbxgzxwhfqwew = null;
      this.bhexrfkyafohqgfmjum.bupjcdexpmkvgzzrtxp();
   }

   private void bspfiunjeqnhgfxjgaj() {
      this.bkghfjhcdskpypfcsdr.clear();
      this.bvgvjwjtkdzfjrbbbsd = List.of();
      this.bxmccfiqvdzqvvncsef.clear();
      this.bdkvztpzvprgqmrojlt();
   }

   private void bdkvztpzvprgqmrojlt() {
      this.bwbzaoqebrhfbbbsjas.clear();
      this.brjzlzonhpxtuemfsma.clear();
      this.bfvkvoyfjwxhfoplqae.clear();
      this.buotqjgwwzmqrrvmudm.bhuxhnxxrbwerwqeisb();
      this.bnnnoytwcnmxymkltxr = true;
   }

   public static boolean bfbenhihafsiwflicnp() {
      bzkstwxwvmfnbzwwxya var0 = bxipsbvuiciyrsepwcy();
      return var0 != null && var0.blnkycjhotsdbmeggss() && !var0.bvgvjwjtkdzfjrbbbsd.isEmpty();
   }

   public static bzkstwxwvmfnbzwwxya.bvvjsfohvxmiundfxqx bspmfqgmspmbgjdultg() {
      bzkstwxwvmfnbzwwxya var0 = bxipsbvuiciyrsepwcy();
      if (var0 != null && var0.blnkycjhotsdbmeggss()) {
         List var1 = var0.bvgvjwjtkdzfjrbbbsd;
         int var2 = var1.size() <= 8 ? var1.size() : 7;
         long var3 = System.currentTimeMillis();
         ArrayList var5 = new ArrayList(var2);

         for (int var6 = 0; var6 < var2; var6++) {
            bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn var7 = (bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn)var1.get(var6);
            bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var8 = (bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq)var0.brjzlzonhpxtuemfsma.get(var7.bmyjrnedtlniphivkgt);
            boolean var9 = var8 != null && var8.bprnrggxkjavxdbroxw(var3);
            boolean var10 = var8 != null && var8.nearby;
            float var11 = var8 == null ? 0.0F : Math.max(0.0F, Math.min(1.0F, (float)(var8.bkbywhjeernwrivvvnq - var3) / 4000.0F));
            String var12 = bxncoqjatpdqxpxgouc.bxgooclidzwohpzvqfu(var7.brxpnmzptdkxjeztnus);
            var5.add(
               new bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm(
                  var12,
                  var7.bmyjrnedtlniphivkgt,
                  var7.presence,
                  var9,
                  var9 ? Math.max(0L, var3 - var8.bsvrofljygtsnpdtfdc) : -1L,
                  var10,
                  var10 ? var8.distance : -1.0F,
                  var11,
                  !var12.equals(var7.brxpnmzptdkxjeztnus)
               )
            );
         }

         return new bzkstwxwvmfnbzwwxya.bvvjsfohvxmiundfxqx(var5, var1.size() - var2);
      } else {
         return bzkstwxwvmfnbzwwxya.bvvjsfohvxmiundfxqx.EMPTY;
      }
   }

   public static String bzujzkwqutjsgvveokp(long var0) {
      long var2 = Math.max(0L, var0) / 1000L;
      long var4 = var2 / 3600L;
      long var6 = var2 / 60L % 60L;
      long var8 = var2 % 60L;
      StringBuilder var10 = new StringBuilder(8);
      if (var4 > 0L) {
         var10.append(var4).append(var6 < 10L ? ":0" : ":");
      }

      return var10.append(var6).append(var8 < 10L ? ":0" : ":").append(var8).toString();
   }

   public static boolean bxjhsnyjtpyjapqaewa(String var0) {
      return var0 != null && bwoysuxljpxjqwwflmq.contains(var0.toLowerCase(Locale.ROOT));
   }

   public static boolean brtrqdjaojhkiehriqq(UUID var0) {
      bzkstwxwvmfnbzwwxya var1 = bxipsbvuiciyrsepwcy();
      if (var1 != null && var1.blnkycjhotsdbmeggss() && var0 != null) {
         bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var2 = (bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq)var1.brjzlzonhpxtuemfsma.get(var0);
         return var2 != null && var2.bqvdvpmbaqjnapcphxm(System.currentTimeMillis());
      } else {
         return false;
      }
   }

   public static boolean bqvfnbleutdmpguxhqn(UUID var0) {
      bzkstwxwvmfnbzwwxya var1 = bxipsbvuiciyrsepwcy();
      if (var1 != null && var1.blnkycjhotsdbmeggss() && var0 != null) {
         bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var2 = (bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq)var1.brjzlzonhpxtuemfsma.get(var0);
         return var2 != null && var2.bedcfyfrsffjtekvrji != 0L && System.currentTimeMillis() - var2.bedcfyfrsffjtekvrji < 5000L;
      } else {
         return false;
      }
   }

   private static Set<String> blsagclgmzaezhezdfp() {
      HashSet var0 = new HashSet();

      for (String var2 : bhiyxfgxnkwleupdrcl) {
         var0.add(var2.toLowerCase(Locale.ROOT));
      }

      return Set.copyOf(var0);
   }

   private static bzkstwxwvmfnbzwwxya bxipsbvuiciyrsepwcy() {
      return com.bulletclient.client.compat.anubis.module.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(bzkstwxwvmfnbzwwxya.class);
   }

   private void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.event.impl.bvgzgwrclrwtmyyzdmz var1) {
      if (this.bsnqcumdsstmlhrpiyo.bmwcsftxhkayxvxszyk()) {
         if (var1.bvnzeoacxveukyzsydh instanceof class_2703 var3) {
            this.benumylyzzmtucdkghr(var3);
         } else if (var1.bvnzeoacxveukyzsydh instanceof class_8042 var8) {
            for (class_2596 var5 : var8.method_48324()) {
               if (var5 instanceof class_2703 var6) {
                  this.benumylyzzmtucdkghr(var6);
               }
            }
         }
      }
   }

   private void benumylyzzmtucdkghr(class_2703 var1) {
      EnumSet var2 = var1.method_46327();
      if (var2.contains(class_5893.field_29137) && !var2.contains(class_5893.field_29136)) {
         for (class_2705 var4 : var1.method_46329()) {
            if (var4 != null && var4.comp_1106() != null) {
               this.bwbzaoqebrhfbbbsjas.offer(new bzkstwxwvmfnbzwwxya.bfxqezogxjgsojjjzvw(var4.comp_1106(), var4.comp_1110()));
            }
         }
      }
   }

   private void onTick(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya var1) {
      this.buotqjgwwzmqrrvmudm.tick();
      class_310 var2 = class_310.method_1551();
      class_634 var3 = var2.method_1562();
      if (var3 != null && var2.field_1724 != null && var2.field_1687 != null) {
         boolean var4 = this.bhexrfkyafohqgfmjum.bhvdvppnlbjgaonttre(var2);
         if (var3 != this.bbwsqhnbxgzxwhfqwew) {
            this.bbwsqhnbxgzxwhfqwew = var3;
            this.bspfiunjeqnhgfxjgaj();
            this.blmbclkzocstjvrqigb = 60;
            this.bbdkopomyxfqgdiyzeu = false;
         } else if (var4) {
            this.bdkvztpzvprgqmrojlt();
         }

         if (this.blmbclkzocstjvrqigb > 0) {
            this.blmbclkzocstjvrqigb--;
         }

         this.buaayhobqjvmoubvpzy++;
         long var5 = System.currentTimeMillis();
         if (this.bsnqcumdsstmlhrpiyo.bmwcsftxhkayxvxszyk()) {
            this.bkctflqpmnptkckehdv(var3, var2.field_1724.method_5667(), var5);
            this.bkctflqpmnptkckehdv(var2, var5);
         }

         if (--this.blneyvaqkxgxolstwbd <= 0) {
            this.blneyvaqkxgxolstwbd = 10;
            bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var7 = this.bkctflqpmnptkckehdv(var2, var3, var5);
            if (this.bbdkopomyxfqgdiyzeu) {
               this.bkctflqpmnptkckehdv(var2, var7);
            } else if (this.blmbclkzocstjvrqigb == 0) {
               this.bbdkopomyxfqgdiyzeu = true;
            }
         }

         if (!this.bfvkvoyfjwxhfoplqae.isEmpty() && --this.bkgeluitqbpurbzsbug <= 0) {
            this.blhnfaxcigroisqupvr();
         }

         if (this.bnnnoytwcnmxymkltxr) {
            this.bimobfjadcpavqmkrgb(var5);
         }
      } else {
         if (this.bbwsqhnbxgzxwhfqwew != null
            || !this.bkghfjhcdskpypfcsdr.isEmpty()
            || !this.bxmccfiqvdzqvvncsef.isEmpty()
            || !this.brjzlzonhpxtuemfsma.isEmpty()) {
            this.bspfiunjeqnhgfxjgaj();
         }

         this.bwbzaoqebrhfbbbsjas.clear();
         this.bbwsqhnbxgzxwhfqwew = null;
         this.bhexrfkyafohqgfmjum.bupjcdexpmkvgzzrtxp();
         this.bbdkopomyxfqgdiyzeu = false;
      }
   }

   private bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_310 var1, class_634 var2, long var3) {
      UUID var5 = var1.field_1724.method_5667();
      HashSet var6 = new HashSet();

      for (class_640 var8 : var2.method_45732()) {
         var6.add(var8.method_2966().id());
      }

      bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var18 = new bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv();
      HashSet var19 = new HashSet();

      for (class_640 var10 : var2.method_2880()) {
         GameProfile var11 = var10.method_2966();
         UUID var12 = var11.id();
         String var13 = var11.name();
         if (var12 != null && !var12.equals(var5) && bxjhsnyjtpyjapqaewa(var13) && bvvjsfohvxmiundfxqx(var12, var13)) {
            var19.add(var12);
            com.bulletclient.client.compat.anubis.util.staff.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var14 = this.bkctflqpmnptkckehdv(var10, var12, var13);
            bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw var15 = var10.method_2958() == class_1934.field_9219
               ? bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.SPECTATOR
               : (var6.contains(var12) ? bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.ONLINE : bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.VANISHED);
            bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn var16 = (bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn)this.bkghfjhcdskpypfcsdr.get(var12);
            if (var16 == null) {
               var16 = new bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn(var12);
               this.bkghfjhcdskpypfcsdr.put(var12, var16);
               var16.bkctflqpmnptkckehdv(var13, var14, var15);
               var18.boeazmtevcrgseuuotw.add(var16);
            } else {
               bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw var17 = var16.presence;
               var16.bkctflqpmnptkckehdv(var13, var14, var15);
               var16.bmqwzgozsgzhewnnzmp = 0;
               if (var17 != var15) {
                  var18.bazozqypdihimvrxngf.add(var16);
               }
            }
         }
      }

      this.bxmccfiqvdzqvvncsef.keySet().retainAll(var19);
      Iterator var20 = this.bkghfjhcdskpypfcsdr.values().iterator();

      while (var20.hasNext()) {
         bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn var21 = (bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn)var20.next();
         if (!var19.contains(var21.bmyjrnedtlniphivkgt)) {
            if (var1.field_1687.method_18470(var21.bmyjrnedtlniphivkgt) != null) {
               if (++var21.bmqwzgozsgzhewnnzmp >= 2 && var21.presence != bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.VANISHED) {
                  var21.presence = bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.VANISHED;
                  var18.bazozqypdihimvrxngf.add(var21);
               }
            } else {
               var20.remove();
               var18.bvlhzsoviylguilwldn.add(var21);
            }
         }
      }

      this.brdmrfeixepxqautxdi(var3);
      this.bimobfjadcpavqmkrgb(var3);
      return var18;
   }

   private void bimobfjadcpavqmkrgb(long var1) {
      ArrayList var3 = new ArrayList(this.bkghfjhcdskpypfcsdr.values());
      var3.sort(
         Comparator.comparingInt(var3x -> this.bkctflqpmnptkckehdv(var3x, var1))
            .thenComparingInt(var0 -> var0.bgzxykhshyfoawffmvd)
            .thenComparing(var0 -> var0.brxpnmzptdkxjeztnus, String.CASE_INSENSITIVE_ORDER)
      );
      this.bvgvjwjtkdzfjrbbbsd = List.copyOf(var3);
      this.bnnnoytwcnmxymkltxr = false;
   }

   private int bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn var1, long var2) {
      bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var4 = (bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq)this.brjzlzonhpxtuemfsma.get(var1.bmyjrnedtlniphivkgt);
      if (var4 != null && var4.nearby) {
         return 0;
      } else if (var4 != null && var4.bqvdvpmbaqjnapcphxm(var2)) {
         return 1;
      } else {
         return var1.presence != bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.ONLINE ? 2 : 3;
      }
   }

   private static boolean bvvjsfohvxmiundfxqx(UUID var0, String var1) {
      return var1 != null && var0.version() != 2 && bvsgelactntabshuges.matcher(var1).matches();
   }

   private com.bulletclient.client.compat.anubis.util.staff.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_640 var1, UUID var2, String var3) {
      class_268 var4 = var1.method_2955();
      class_2561 var5 = var1.method_2971();
      class_2561 var6 = var4 == null ? null : var4.method_1144();
      class_2561 var7 = var4 == null ? null : var4.method_1136();
      bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr var8 = (bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr)this.bxmccfiqvdzqvvncsef.get(var2);
      if (var8 != null && var8.isFor(var3, var5, var4, var6, var7)) {
         return var8.match();
      } else {
         com.bulletclient.client.compat.anubis.util.staff.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var9 = bcthoulukloxlldwtsr.bkctflqpmnptkckehdv(
            var3, var4 == null ? null : var4.method_1197(), bvgzgwrclrwtmyyzdmz(var5), bvgzgwrclrwtmyyzdmz(var6), bvgzgwrclrwtmyyzdmz(var7)
         );
         this.bxmccfiqvdzqvvncsef.put(var2, new bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr(var3, var5, var4, var6, var7, var9));
         return var9;
      }
   }

   private static String bvgzgwrclrwtmyyzdmz(class_2561 var0) {
      return var0 == null ? null : var0.getString();
   }

   private void bkctflqpmnptkckehdv(class_634 var1, UUID var2, long var3) {
      bzkstwxwvmfnbzwwxya.bfxqezogxjgsojjjzvw var5;
      while ((var5 = (bzkstwxwvmfnbzwwxya.bfxqezogxjgsojjjzvw)this.bwbzaoqebrhfbbbsjas.poll()) != null) {
         UUID var7 = var5.id();
         if (!var7.equals(var2)) {
            bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn var8 = (bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn)this.bkghfjhcdskpypfcsdr.get(var7);
            String var6;
            if (var8 != null) {
               var6 = var8.brxpnmzptdkxjeztnus;
            } else {
               class_640 var9 = var1.method_2871(var7);
               var6 = var9 == null ? null : var9.method_2966().name();
               if (!bxjhsnyjtpyjapqaewa(var6) || !bvvjsfohvxmiundfxqx(var7, var6)) {
                  continue;
               }
            }

            bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var11 = (bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq)this.brjzlzonhpxtuemfsma
               .computeIfAbsent(var7, var0 -> new bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq());
            if (!var11.bqvdvpmbaqjnapcphxm(var3)) {
               this.bnnnoytwcnmxymkltxr = true;
            }

            var11.bmxhdmsyyewusypwexs(var3);
            if (!var11.bdmvtagzavpyabgrtov(var3)) {
               class_1934 var10 = var5.mode();
               var11.brebvnopddiiytweaic = this.buaayhobqjvmoubvpzy;
               var11.bbezwcukhraakepzoqs = var10 == class_1934.field_9219;
               this.bkctflqpmnptkckehdv(var7, var11, var3, var6);
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_310 var1, long var2) {
      class_746 var4 = var1.field_1724;

      for (class_742 var6 : var1.field_1687.method_18456()) {
         bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn var7;
         if (var6 != var4 && (var7 = (bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn)this.bkghfjhcdskpypfcsdr.get(var6.method_5667())) != null) {
            bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var8 = (bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq)this.brjzlzonhpxtuemfsma
               .computeIfAbsent(var7.bmyjrnedtlniphivkgt, var0 -> new bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq());
            var8.bmxhdmsyyewusypwexs(var2);
            var8.byjpjojnwwxvkuqvqhp = this.buaayhobqjvmoubvpzy;
            var8.distance = var4.method_5739(var6);
            if (!var8.nearby) {
               var8.nearby = true;
               this.bnnnoytwcnmxymkltxr = true;
               boolean var9 = var8.baehyvbgqcyveekloxm == 0L || var2 - var8.baehyvbgqcyveekloxm > 10000L;
               if (var9) {
                  this.bkctflqpmnptkckehdv(var7.bmyjrnedtlniphivkgt, var8, var2, var7.brxpnmzptdkxjeztnus);
               }
            }
         }
      }

      for (bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var11 : this.brjzlzonhpxtuemfsma.values()) {
         if (var11.nearby && var11.byjpjojnwwxvkuqvqhp != this.buaayhobqjvmoubvpzy) {
            var11.nearby = false;
            var11.baehyvbgqcyveekloxm = var2;
            this.bnnnoytwcnmxymkltxr = true;
         }
      }
   }

   private void brdmrfeixepxqautxdi(long var1) {
      Iterator var3 = this.brjzlzonhpxtuemfsma.entrySet().iterator();

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var5 = (bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq)var4.getValue();
         if (this.bkghfjhcdskpypfcsdr.containsKey(var4.getKey())) {
            var5.bwkuqlxrhasilazeeka = 0L;
         } else if (var5.bwkuqlxrhasilazeeka == 0L) {
            var5.bwkuqlxrhasilazeeka = var1;
         } else if (var1 - var5.bwkuqlxrhasilazeeka > 10000L) {
            var3.remove();
            this.bnnnoytwcnmxymkltxr = true;
         }
      }
   }

   private void bkctflqpmnptkckehdv(UUID var1, bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var2, long var3, String var5) {
      var2.bedcfyfrsffjtekvrji = var3;
      var2.bkbywhjeernwrivvvnq = var3 + 4000L;
      if (this.bfvkvoyfjwxhfoplqae.isEmpty()) {
         this.bkgeluitqbpurbzsbug = 5;
      }

      this.bfvkvoyfjwxhfoplqae.put(var1, var5);
   }

   private void blhnfaxcigroisqupvr() {
      Entry var1 = (Entry)this.bfvkvoyfjwxhfoplqae.entrySet().iterator().next();
      UUID var2 = (UUID)var1.getKey();
      String var3 = (String)var1.getValue();
      int var4 = this.bfvkvoyfjwxhfoplqae.size() - 1;
      this.bfvkvoyfjwxhfoplqae.clear();
      this.buotqjgwwzmqrrvmudm.bkctflqpmnptkckehdv("Guardian", 3.0F, 1.0F);
      com.bulletclient.client.compat.anubis.gui.bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(var2, var3, var4);
   }

   private void bkctflqpmnptkckehdv(class_310 var1, bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var2) {
      var2.bazozqypdihimvrxngf.removeIf(this::bkctflqpmnptkckehdv);
      if (!var2.bwsrjvjsfweibunzlcu()) {
         ArrayList var4 = new ArrayList();
         bkctflqpmnptkckehdv(
            var4,
            var2.boeazmtevcrgseuuotw,
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("joined").bhxqotgssmnhsolyerz(),
            (var0, var1x) -> {
               var0.bssjifcbliuubueddkh("joined");
               String var2x = bfxqezogxjgsojjjzvw(var1x);
               if (var2x != null) {
                  var0.bgwhwihbukxgcmfkmlw(" ").bqvfnbleutdmpguxhqn(var2x);
               }
            }
         );
         bkctflqpmnptkckehdv(
            var4,
            var2.bazozqypdihimvrxngf,
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bssjifcbliuubueddkh("changed visibility")
               .bhxqotgssmnhsolyerz(),
            (var0, var1x) -> {
               switch (var1x.presence) {
                  case ONLINE:
                     var0.bgwhwihbukxgcmfkmlw("is ").bvgzgwrclrwtmyyzdmz("visible again");
                     break;
                  case SPECTATOR:
                     bkctflqpmnptkckehdv(var0, class_1934.field_9219.method_8381());
                     break;
                  case VANISHED:
                     var0.bqvfnbleutdmpguxhqn("vanished")
                        .bgwhwihbukxgcmfkmlw(var1x.bmqwzgozsgzhewnnzmp > 0 ? " (off TAB, still nearby)" : " (hidden from TAB)");
               }
            }
         );
         bkctflqpmnptkckehdv(
            var4,
            var2.bvlhzsoviylguilwldn,
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bvgzgwrclrwtmyyzdmz("left").bhxqotgssmnhsolyerz(),
            (var0, var1x) -> {
               if (var1x.presence == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.VANISHED) {
                  var0.bgwhwihbukxgcmfkmlw("is ").bssjifcbliuubueddkh("out of sight");
               } else {
                  var0.bvgzgwrclrwtmyyzdmz("left");
               }
            }
         );

         for (com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var6 : var4) {
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, var6);
         }

         boolean var3 = !var2.boeazmtevcrgseuuotw.isEmpty()
            || var2.bazozqypdihimvrxngf.stream().anyMatch(var0 -> var0.presence != bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.ONLINE);
         if (var3 && var1.method_1483() != null) {
            var1.method_1483().method_4873(class_1109.method_47978(class_3417.field_14725, 1.25F));
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn var1) {
      bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var2 = (bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq)this.brjzlzonhpxtuemfsma.get(var1.bmyjrnedtlniphivkgt);
      if (var2 != null && var2.brebvnopddiiytweaic >= 0 && this.buaayhobqjvmoubvpzy - var2.brebvnopddiiytweaic <= 20) {
         return var1.presence == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.SPECTATOR
            ? var2.bbezwcukhraakepzoqs
            : var1.presence == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.ONLINE && !var2.bbezwcukhraakepzoqs;
      } else {
         return false;
      }
   }

   private static void bkctflqpmnptkckehdv(
      List<com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv> var0,
      List<bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn> var1,
      class_2561 var2,
      BiConsumer<com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv, bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn> var3
   ) {
      if (!var1.isEmpty()) {
         if (var1.size() > 3) {
            ArrayList var7 = new ArrayList(var1.size());

            for (bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn var9 : var1) {
               var7.add(benumylyzzmtucdkghr(var9));
            }

            var0.add(
               bkctflqpmnptkckehdv(
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                     .bgwhwihbukxgcmfkmlw(var1.size())
                     .bgwhwihbukxgcmfkmlw(" staff ")
                     .bkctflqpmnptkckehdv(var2)
                     .bgwhwihbukxgcmfkmlw(": "),
                  var7
               )
            );
         } else {
            for (bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn var5 : var1) {
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var6 = com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bkctflqpmnptkckehdv(benumylyzzmtucdkghr(var5))
                  .bgwhwihbukxgcmfkmlw(" ");
               var3.accept(var6, var5);
               var0.add(var6);
            }
         }
      }
   }

   private static class_2561 benumylyzzmtucdkghr(bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn var0) {
      return bhchzcpptyvoksmewkr(var0.brxpnmzptdkxjeztnus, var0.bsddgkmuahrmzsmagyl);
   }

   private static class_2561 bhchzcpptyvoksmewkr(String var0, String var1) {
      return com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
         .brtrqdjaojhkiehriqq(bxncoqjatpdqxpxgouc.bxgooclidzwohpzvqfu(var0))
         .bgwhwihbukxgcmfkmlw(" (" + var1 + ")")
         .bhxqotgssmnhsolyerz();
   }

   private static String bfxqezogxjgsojjjzvw(bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn var0) {
      return switch (var0.presence) {
         case ONLINE -> null;
         case SPECTATOR -> "spectating";
         case VANISHED -> "vanished";
      };
   }

   private static com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var0, List<class_2561> var1
   ) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         if (var2 > 0) {
            var0.bgwhwihbukxgcmfkmlw(", ");
         }

         var0.bkctflqpmnptkckehdv((class_2561)var1.get(var2));
      }

      return var0;
   }

   static com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var0, String var1
   ) {
      if (var1 == null) {
         return var0.bgwhwihbukxgcmfkmlw("switched game mode");
      } else {
         var0.bgwhwihbukxgcmfkmlw("switched to ");
         if (class_1934.field_9219.method_8381().equals(var1)) {
            return var0.bqvfnbleutdmpguxhqn(var1);
         } else {
            return class_1934.field_9220.method_8381().equals(var1) ? var0.bssjifcbliuubueddkh(var1) : var0.brtrqdjaojhkiehriqq(var1);
         }
      }
   }

   @Environment(EnvType.CLIENT)
   private record benumylyzzmtucdkghr(
      String name,
      class_2561 display,
      class_268 team,
      class_2561 prefix,
      class_2561 suffix,
      com.bulletclient.client.compat.anubis.util.staff.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv match
   ) {
      boolean isFor(String var1, class_2561 var2, class_268 var3, class_2561 var4, class_2561 var5) {
         return this.display == var2 && this.team == var3 && this.prefix == var4 && this.suffix == var5 && this.name.equals(var1);
      }
   }

   @Environment(EnvType.CLIENT)
   private record bfxqezogxjgsojjjzvw(UUID id, class_1934 mode) {
   }

   @Environment(EnvType.CLIENT)
   public static enum bgwhwihbukxgcmfkmlw {
      ONLINE,
      SPECTATOR,
      VANISHED;
   }

   @Environment(EnvType.CLIENT)
   private static final class bkctflqpmnptkckehdv {
      final List<bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn> boeazmtevcrgseuuotw = new ArrayList();
      final List<bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn> bazozqypdihimvrxngf = new ArrayList();
      final List<bzkstwxwvmfnbzwwxya.bqvfnbleutdmpguxhqn> bvlhzsoviylguilwldn = new ArrayList();

      boolean bwsrjvjsfweibunzlcu() {
         return this.boeazmtevcrgseuuotw.isEmpty() && this.bazozqypdihimvrxngf.isEmpty() && this.bvlhzsoviylguilwldn.isEmpty();
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class bqvfnbleutdmpguxhqn {
      final UUID bmyjrnedtlniphivkgt;
      String brxpnmzptdkxjeztnus = "";
      String bsddgkmuahrmzsmagyl = "";
      int bgzxykhshyfoawffmvd;
      bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw presence = bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.ONLINE;
      int bmqwzgozsgzhewnnzmp;

      bqvfnbleutdmpguxhqn(UUID var1) {
         this.bmyjrnedtlniphivkgt = var1;
      }

      void bkctflqpmnptkckehdv(
         String var1,
         com.bulletclient.client.compat.anubis.util.staff.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var2,
         bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw var3
      ) {
         this.brxpnmzptdkxjeztnus = var1;
         this.bsddgkmuahrmzsmagyl = var2.rank();
         this.bgzxykhshyfoawffmvd = var2.seniority();
         this.presence = var3;
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class brtrqdjaojhkiehriqq {
      long bhbqzxdcvvkmyqbswvm;
      long bsvrofljygtsnpdtfdc;
      long bedcfyfrsffjtekvrji;
      long bkbywhjeernwrivvvnq;
      boolean nearby;
      float distance;
      long baehyvbgqcyveekloxm;
      int byjpjojnwwxvkuqvqhp;
      int brebvnopddiiytweaic = -1;
      boolean bbezwcukhraakepzoqs;
      long bwkuqlxrhasilazeeka;

      boolean bqvdvpmbaqjnapcphxm(long var1) {
         return this.nearby || this.bhbqzxdcvvkmyqbswvm != 0L && var1 - this.bhbqzxdcvvkmyqbswvm < 600000L;
      }

      void bmxhdmsyyewusypwexs(long var1) {
         if (!this.bprnrggxkjavxdbroxw(var1)) {
            this.bsvrofljygtsnpdtfdc = var1;
         }

         this.bhbqzxdcvvkmyqbswvm = var1;
      }

      boolean bprnrggxkjavxdbroxw(long var1) {
         return this.nearby || this.bhbqzxdcvvkmyqbswvm != 0L && var1 - this.bhbqzxdcvvkmyqbswvm < 10000L;
      }

      boolean bdmvtagzavpyabgrtov(long var1) {
         return this.bedcfyfrsffjtekvrji != 0L && var1 - this.bedcfyfrsffjtekvrji < 120000L;
      }
   }

   @Environment(EnvType.CLIENT)
   public record bsxubcxqdnuuobulofm(
      String name,
      UUID id,
      bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw presence,
      boolean watching,
      long watchingForMs,
      boolean nearby,
      float distance,
      float alertLevel,
      boolean nameHidden
   ) {
      public String watchingFor() {
         return this.watching ? bzkstwxwvmfnbzwwxya.bzujzkwqutjsgvveokp(this.watchingForMs) : "";
      }

      public String distanceLabel() {
         return this.nearby ? Math.round(this.distance) + "m" : "";
      }
   }

   @Environment(EnvType.CLIENT)
   public record bvvjsfohvxmiundfxqx(List<bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm> rows, int more) {
      static final bzkstwxwvmfnbzwwxya.bvvjsfohvxmiundfxqx EMPTY = new bzkstwxwvmfnbzwwxya.bvvjsfohvxmiundfxqx(List.of(), 0);
   }
}
