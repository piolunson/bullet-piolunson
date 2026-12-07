package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import com.bulletclient.client.util.bqihhpxgwvpsqfgfjiw;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.UUID;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1311;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_9779;

public final class bdmvtagzavpyabgrtov extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final long bjouztdsmlkyraygecf = 200000000L;
   private static final long btlpmvbwajaqiaqydah = 6000000000L;
   private static final int bewopvoqmsvidewrams = 48;
   private static final int bamivvnoehjgqdyuiis = 64;
   private static final double bxizpsbukcznnarfwvg = 1.5625;
   private static final double bdvlxsljzgxfevtsxru = 144.0;
   private static final int beqhmsffxltyuptkhnw = 4096;
   private static final float bmcsdckihtjaqhabxcw = 7.2F;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwsbghdmrkvkzmrfkdo = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 36.0, 8.0, 256.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgksnyvbxeqlucqfopy = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Size", 108.0, 72.0, 220.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnqdgyhmusvmlchjznk = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Players", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmpfpvlxikqhweehioy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Recent Activity", true), this.bnqdgyhmusvmlchjznk::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwoptslzwikwumcusio = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Mobs", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfjzzugtsyustkjfepy = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Background", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgsfocffnbxooxcuwxq = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", 1.0, 0.5, 3.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bknnqsjnrcgldkpbjgv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bkfqxttlxmkdtpinswx = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Orientation", "Player Up", "Player Up", "North Up"), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bckmpqmangvqoedzple = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Villagers", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbyrcnoyjrdodguekjy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Monsters", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blgxgswpejwpbivsgbx = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Other Mobs", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxnmzaanbihrkiwjjcs = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Friends", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzfskjpwkvpruttfcpy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Invisible Entities", true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bikrkccsepzxitesifp = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Height Limit (0 = All)", 0.0, 0.0, 256.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxytwlgfmmfhdnyskpl = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Dot Size", 2.0, 1.0, 5.0, false, 0.5), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxoilauujoslzkaewvm = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Dot Limit", 128.0, 1.0, 512.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bqwnpxiicuzlfeqwsdy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Labels", "Off", "Off", "Name", "Distance", "Name + Distance"), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgmybjarwegtihjupaq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Height Indicators", false), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdybtozmbykroffjxbh = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Grid", false), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bniijmzncecsthjucnb = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("North Marker", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bzpnveqftfgyatctnmh = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Player Color", 0.98F, 0.32F, 0.35F), () -> true
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bxwnebpfaoppnzvbrhx = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Friend Color", 0.28F, 0.9F, 0.52F), () -> true
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bmzzlaybjkgfojqttmi = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Villager Color", 1.0F, 0.77F, 0.26F), () -> true
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bvglcgfsyjqhsxpasbj = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Monster Color", 0.88F, 0.4F, 1.0F), () -> true
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bwkbweivjfoirrocpvl = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Other Mob Color", 0.35F, 0.7F, 1.0F), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnqtfgkpmhjizxtiiva = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset X", 0.0, -4000.0, 4000.0, false), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btxpywsjagbdfgkwnuq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset Y", 0.0, -4000.0, 4000.0, false), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blsijsxoqdmhzrkgiux = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Position Version", 0.0, 0.0, 1.0, true), () -> false
   );
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp bxpxomedswenoophyty = new com.bulletclient.client.ui.bzujzkwqutjsgvveokp(
         this.bnqtfgkpmhjizxtiiva, this.btxpywsjagbdfgkwnuq, this.bgsfocffnbxooxcuwxq
      )
      .bduerghvnfxovuowvek(0.0F, 0.0F);
   private List<bdmvtagzavpyabgrtov.benumylyzzmtucdkghr> bbjgwtczwmmzectnprg = List.of();
   private final ArrayDeque<bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv> bnijjkxrrebabegwfve = new ArrayDeque(64);
   private Map<UUID, class_243> bjtazqpapuiijrvdkxs = new HashMap();
   private Map<UUID, class_243> bdkmtllmsrxgmcytnzs = new HashMap();
   private WeakReference<Object> blyulwpmrvtogwfyoae = new WeakReference(null);
   private long bhauadgbripdkzvsscj;
   private long btdrgfytzaxqiwsfkbj;
   private boolean bqzbegrriifffukhkzz;

   public bdmvtagzavpyabgrtov() {
      super(
         "Radar",
         "Nearby contacts and fading player movement on a compact radar",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
   }

   @Override
   public com.bulletclient.client.ui.bzujzkwqutjsgvveokp bhlbjwbsffigvldrbic() {
      return this.bxpxomedswenoophyty;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bupjcdexpmkvgzzrtxp();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bupjcdexpmkvgzzrtxp();
   }

   private void bupjcdexpmkvgzzrtxp() {
      this.bbjgwtczwmmzectnprg = List.of();
      this.blyulwpmrvtogwfyoae.clear();
      this.bqzbegrriifffukhkzz = false;
      this.buqmkmrjxvtvxplxuho();
      this.bxpxomedswenoophyty.brtrqdjaojhkiehriqq(0, 0, 0, 0);
   }

   private void buqmkmrjxvtvxplxuho() {
      this.bnijjkxrrebabegwfve.clear();
      this.bjtazqpapuiijrvdkxs.clear();
      this.bdkmtllmsrxgmcytnzs.clear();
   }

   private bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw bvdpwmeksstpuskuqac(class_1309 var1) {
      if (var1 instanceof class_1657) {
         return com.bulletclient.client.module.modules.misc.bgwhwihbukxgcmfkmlw.bguzchkgaerlcaaekld(var1)
            ? bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw.FRIEND
            : bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw.PLAYER;
      } else if (!(var1 instanceof class_1308)) {
         return null;
      } else if (var1.method_5864() == class_1299.field_6077) {
         return bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw.VILLAGER;
      } else {
         return var1.method_5864().method_5891() == class_1311.field_6302
            ? bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw.HOSTILE
            : bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw.PASSIVE;
      }
   }

   private boolean bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw var1) {
      if (var1 == null) {
         return false;
      } else {
         return switch (var1) {
            case PLAYER -> this.bnqdgyhmusvmlchjznk.bmwcsftxhkayxvxszyk();
            case FRIEND -> this.bnqdgyhmusvmlchjznk.bmwcsftxhkayxvxszyk() && this.bxnmzaanbihrkiwjjcs.bmwcsftxhkayxvxszyk();
            case VILLAGER -> this.bwoptslzwikwumcusio.bmwcsftxhkayxvxszyk() && this.bckmpqmangvqoedzple.bmwcsftxhkayxvxszyk();
            case HOSTILE -> this.bwoptslzwikwumcusio.bmwcsftxhkayxvxszyk() && this.bbyrcnoyjrdodguekjy.bmwcsftxhkayxvxszyk();
            case PASSIVE -> this.bwoptslzwikwumcusio.bmwcsftxhkayxvxszyk() && this.blgxgswpejwpbivsgbx.bmwcsftxhkayxvxszyk();
         };
      }
   }

   private long btsfclkazmcucnuqyzp() {
      int var1 = (this.bnqdgyhmusvmlchjznk.bmwcsftxhkayxvxszyk() ? 1 : 0)
         | (this.bwoptslzwikwumcusio.bmwcsftxhkayxvxszyk() ? 2 : 0)
         | (this.bckmpqmangvqoedzple.bmwcsftxhkayxvxszyk() ? 4 : 0)
         | (this.bbyrcnoyjrdodguekjy.bmwcsftxhkayxvxszyk() ? 8 : 0)
         | (this.blgxgswpejwpbivsgbx.bmwcsftxhkayxvxszyk() ? 16 : 0)
         | (this.bxnmzaanbihrkiwjjcs.bmwcsftxhkayxvxszyk() ? 32 : 0)
         | (this.bzfskjpwkvpruttfcpy.bmwcsftxhkayxvxszyk() ? 64 : 0)
         | (this.bmpfpvlxikqhweehioy.bmwcsftxhkayxvxszyk() ? 128 : 0);
      return var1
         | (long)this.bwsbghdmrkvkzmrfkdo.bgchnprwtirmjdwzuhn() << 8
         | (long)this.bikrkccsepzxitesifp.bgchnprwtirmjdwzuhn() << 18
         | (long)this.bxoilauujoslzkaewvm.bgchnprwtirmjdwzuhn() << 28;
   }

   private void bxqegnymqbwnrqvpjqo() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         long var1 = System.nanoTime();
         long var3 = this.btsfclkazmcucnuqyzp();
         long var5 = var1 - this.bhauadgbripdkzvsscj;
         boolean var7 = this.blyulwpmrvtogwfyoae.get() == this.bxlmatrogqhhngijwkl.field_1687;
         if (!this.bqzbegrriifffukhkzz || !var7 || var3 != this.btdrgfytzaxqiwsfkbj || var5 < 0L || var5 >= 200000000L) {
            if (!var7 || var3 != this.btdrgfytzaxqiwsfkbj) {
               this.buqmkmrjxvtvxplxuho();
            }

            if (!var7) {
               this.blyulwpmrvtogwfyoae = new WeakReference(this.bxlmatrogqhhngijwkl.field_1687);
            }

            this.bqzbegrriifffukhkzz = true;
            this.bhauadgbripdkzvsscj = var1;
            this.btdrgfytzaxqiwsfkbj = var3;
            Comparator var8 = Comparator.comparingInt(
                  var0 -> var0.kind != bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw.PLAYER && var0.kind != bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw.FRIEND ? 1 : 0
               )
               .thenComparingDouble(bdmvtagzavpyabgrtov.benumylyzzmtucdkghr::distanceSquared)
               .thenComparingInt(bdmvtagzavpyabgrtov.benumylyzzmtucdkghr::id);
            PriorityQueue var9 = new PriorityQueue(var8.reversed());
            int var10 = Math.max(1, Math.min(512, this.bxoilauujoslzkaewvm.bgchnprwtirmjdwzuhn()));
            if (this.bnqdgyhmusvmlchjznk.bmwcsftxhkayxvxszyk()) {
               Iterator var11 = this.bxlmatrogqhhngijwkl.field_1687.method_18456().iterator();

               for (int var12 = 0; var12 < 512 && var11.hasNext(); var12++) {
                  this.bkctflqpmnptkckehdv((class_1309)var11.next(), var9, var8, var10);
               }
            }

            if (this.bwoptslzwikwumcusio.bmwcsftxhkayxvxszyk()) {
               Iterator var15 = this.bxlmatrogqhhngijwkl.field_1687.method_18112().iterator();

               for (int var16 = 0; var16 < 4096 && var15.hasNext(); var16++) {
                  class_1297 var13 = (class_1297)var15.next();
                  if (var13 instanceof class_1308 var14) {
                     this.bkctflqpmnptkckehdv(var14, var9, var8, var10);
                  }
               }
            }

            this.bbjgwtczwmmzectnprg = var9.stream().sorted(var8).toList();
            if (this.bmpfpvlxikqhweehioy.bmwcsftxhkayxvxszyk() && this.bnqdgyhmusvmlchjznk.bmwcsftxhkayxvxszyk()) {
               this.bdlydnnwswcginrljsp(var1);
            }
         }
      } else {
         this.bupjcdexpmkvgzzrtxp();
      }
   }

   private void bkctflqpmnptkckehdv(
      class_1309 var1, PriorityQueue<bdmvtagzavpyabgrtov.benumylyzzmtucdkghr> var2, Comparator<bdmvtagzavpyabgrtov.benumylyzzmtucdkghr> var3, int var4
   ) {
      if (var1 != this.bxlmatrogqhhngijwkl.field_1724
         && !var1.method_5667().equals(this.bxlmatrogqhhngijwkl.field_1724.method_5667())
         && !var1.method_31481()
         && var1.method_5805()
         && !(var1 instanceof class_1657 var5 && var5.method_7325())
         && (this.bzfskjpwkvpruttfcpy.bmwcsftxhkayxvxszyk() || !var1.method_5767())) {
         bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw var11 = this.bvdpwmeksstpuskuqac(var1);
         if (this.bkctflqpmnptkckehdv(var11) && Double.isFinite(var1.method_23318())) {
            double var6 = var1.method_23317() - this.bxlmatrogqhhngijwkl.field_1724.method_23317();
            double var8 = var1.method_23321() - this.bxlmatrogqhhngijwkl.field_1724.method_23321();
            if (bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv(var6, var8, 0.0, this.bwsbghdmrkvkzmrfkdo.bhjfvyxsgudcgswdbor(), 1.0, false) != null) {
               if (!(this.bikrkccsepzxitesifp.bhjfvyxsgudcgswdbor() > 0.0)
                  || !(Math.abs(var1.method_23318() - this.bxlmatrogqhhngijwkl.field_1724.method_23318()) > this.bikrkccsepzxitesifp.bhjfvyxsgudcgswdbor())) {
                  bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var10 = new bdmvtagzavpyabgrtov.benumylyzzmtucdkghr(
                     var1.method_5628(), var1.method_5667(), var11, var6 * var6 + var8 * var8
                  );
                  if (var2.size() < var4) {
                     var2.add(var10);
                  } else if (var3.compare(var10, (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr)var2.peek()) < 0) {
                     var2.poll();
                     var2.add(var10);
                  }
               }
            }
         }
      }
   }

   private void bdlydnnwswcginrljsp(long var1) {
      while (!this.bnijjkxrrebabegwfve.isEmpty() && var1 - ((bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv)this.bnijjkxrrebabegwfve.peekFirst()).time >= 6000000000L) {
         this.bnijjkxrrebabegwfve.removeFirst();
      }

      this.bdkmtllmsrxgmcytnzs.clear();

      for (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var4 : this.bbjgwtczwmmzectnprg) {
         if (this.bdkmtllmsrxgmcytnzs.size() == 48
            || var4.kind != bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw.PLAYER && var4.kind != bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw.FRIEND) {
            break;
         }

         class_1297 var5 = this.bxlmatrogqhhngijwkl.field_1687.method_8469(var4.id);
         if (var5 instanceof class_1657 && var5.method_5667().equals(var4.uuid)) {
            class_243 var6 = var5.method_30950(1.0F);
            class_243 var7 = (class_243)this.bjtazqpapuiijrvdkxs.get(var4.uuid);
            if (var7 != null) {
               double var8 = var6.field_1352 - var7.field_1352;
               double var10 = var6.field_1350 - var7.field_1350;
               double var12 = var8 * var8 + var10 * var10;
               if (var12 < 1.5625) {
                  this.bdkmtllmsrxgmcytnzs.put(var4.uuid, var7);
                  continue;
               }

               if (var12 <= 144.0) {
                  if (this.bnijjkxrrebabegwfve.size() == 64) {
                     this.bnijjkxrrebabegwfve.removeFirst();
                  }

                  this.bnijjkxrrebabegwfve.addLast(new bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv(var4.kind, var7, var1));
               }
            }

            this.bdkmtllmsrxgmcytnzs.put(var4.uuid, var6);
         }
      }

      Map var14 = this.bjtazqpapuiijrvdkxs;
      this.bjtazqpapuiijrvdkxs = this.bdkmtllmsrxgmcytnzs;
      this.bdkmtllmsrxgmcytnzs = var14;
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_243 var2, int var3, int var4, double var5, double var7, boolean var9) {
      if (!this.bnijjkxrrebabegwfve.isEmpty()) {
         long var10 = System.nanoTime();
         double var12 = this.bikrkccsepzxitesifp.bhjfvyxsgudcgswdbor();
         double var14 = this.bwsbghdmrkvkzmrfkdo.bhjfvyxsgudcgswdbor();
         int var16 = bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.bzpnveqftfgyatctnmh) & 16777215;
         int var17 = bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.bxwnebpfaoppnzvbrhx) & 16777215;

         for (bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv var19 : this.bnijjkxrrebabegwfve) {
            long var20 = var10 - var19.time;
            if (var20 >= 0L && var20 < 6000000000L && (!(var12 > 0.0) || !(Math.abs(var19.position.field_1351 - var2.field_1351) > var12))) {
               bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv var22 = bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv(
                  var19.position.field_1352 - var2.field_1352, var19.position.field_1350 - var2.field_1350, var5, var14, var7, var9
               );
               if (var22 != null) {
                  int var23 = (int)(128.0 * (1.0 - var20 / 6.0E9));
                  if (var23 != 0) {
                     int var24 = var19.kind == bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw.FRIEND ? var17 : var16;
                     int var25 = var3 + (int)Math.round(var22.x());
                     int var26 = var4 + (int)Math.round(var22.y());
                     bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var25 - 1, var26 - 1, 2, 2, var24 | var23 << 24);
                  }
               }
            }
         }
      }
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      if (this.bxlmatrogqhhngijwkl.field_1772 != null
         && (
            this.bxpxomedswenoophyty.bemlzyvwkqlkwzispbo
               || this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null && !this.bxlmatrogqhhngijwkl.field_1690.field_1842
         )) {
         boolean var3 = this.bxlmatrogqhhngijwkl.field_1687 == null || this.bxlmatrogqhhngijwkl.field_1724 == null;
         if (var3) {
            this.bupjcdexpmkvgzzrtxp();
         } else {
            this.bxqegnymqbwnrqvpjqo();
         }

         int var4 = Math.max(72, Math.min(220, this.bgksnyvbxeqlucqfopy.bgchnprwtirmjdwzuhn()));
         int var5 = var4;
         float var6 = bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(this.bgsfocffnbxooxcuwxq.bhjfvyxsgudcgswdbor());
         float var7 = bzymntlblsnqldtneim.bkctflqpmnptkckehdv(this.bxpxomedswenoophyty, this.blsijsxoqdmhzrkgiux);
         float var8 = bzymntlblsnqldtneim.benumylyzzmtucdkghr(
            var6, var4, var4, this.bxlmatrogqhhngijwkl.method_22683().method_4486(), this.bxlmatrogqhhngijwkl.method_22683().method_4502()
         );
         float var9 = (18.0F + (float)this.bnqtfgkpmhjizxtiiva.bhjfvyxsgudcgswdbor()) * var7;
         float var10 = (126.0F + (float)this.btxpywsjagbdfgkwnuq.bhjfvyxsgudcgswdbor()) * var7;
         float var11 = Math.max(0.0F, Math.min(var9, this.bxlmatrogqhhngijwkl.method_22683().method_4486() - var4 * var8));
         float var12 = Math.max(0.0F, Math.min(var10, this.bxlmatrogqhhngijwkl.method_22683().method_4502() - var4 * var8));
         this.bxpxomedswenoophyty.bhxqotgssmnhsolyerz(var11 - var9, var12 - var10);
         this.bxpxomedswenoophyty.bfxqezogxjgsojjjzvw(var11, var12, var4 * var8, var4 * var8);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(this.bxpxomedswenoophyty, var8, var4, var4);
         class_327 var13 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(7.2F, var6);
         int var14 = var4 / 2;
         int var15 = 18 + (var4 - 18) / 2;
         double var16 = (var4 - 18) / 2.0 - 7.0 - this.bxytwlgfmmfhdnyskpl.bhjfvyxsgudcgswdbor();
         boolean var18 = this.bkfqxttlxmkdtpinswx.bftnhtyrririhlmzfns().equals("Player Up");
         double var19 = var3 ? 180.0 : this.bxlmatrogqhhngijwkl.field_1724.method_36454();
         var1.method_51448().pushMatrix();

         try {
            var1.method_51448().translate(var11, var12);
            var1.method_51448().scale(var8, var8);
            if (this.bfjzzugtsyustkjfepy.bmwcsftxhkayxvxszyk()) {
               bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, 0, 0, var4, var5);
            }

            bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var13, "Radar", 7.2F, 7, 5, -658948);
            String var21 = this.bwsbghdmrkvkzmrfkdo.bgchnprwtirmjdwzuhn() + " m";
            bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var13, var21, 7.2F, var4 - 7 - var13.method_1727(var21), 5, -4740688);
            if (this.bdybtozmbykroffjxbh.bmwcsftxhkayxvxszyk()) {
               bkctflqpmnptkckehdv(var1, var14, var15, (int)var16);
            }

            if (var3) {
               this.bkctflqpmnptkckehdv(
                  var1, var13, var4, var14, var15, var16, var18, var19, bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw.PLAYER, -10.0, -8.0, "Player"
               );
               this.bkctflqpmnptkckehdv(
                  var1, var13, var4, var14, var15, var16, var18, var19, bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw.VILLAGER, 8.0, 7.0, "Villager"
               );
               this.bkctflqpmnptkckehdv(
                  var1, var13, var4, var14, var15, var16, var18, var19, bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw.HOSTILE, 4.0, -14.0, "Mob"
               );
            } else {
               float var22 = var2.method_60637(false);
               class_243 var23 = this.bxlmatrogqhhngijwkl.field_1724.method_30950(var22);
               if (this.bmpfpvlxikqhweehioy.bmwcsftxhkayxvxszyk() && this.bnqdgyhmusvmlchjznk.bmwcsftxhkayxvxszyk()) {
                  this.bkctflqpmnptkckehdv(var1, var23, var14, var15, var19, var16, var18);
               }

               String var24 = this.bqwnpxiicuzlfeqwsdy.bftnhtyrririhlmzfns();
               boolean var25 = "Name".equals(var24) || "Name + Distance".equals(var24);

               for (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var27 : this.bbjgwtczwmmzectnprg) {
                  if (this.bxlmatrogqhhngijwkl.field_1687.method_8469(var27.id) instanceof class_1309 var29
                     && var29.method_5667().equals(var27.uuid)
                     && !var29.method_31481()
                     && var29.method_5805()
                     && this.bkctflqpmnptkckehdv(var27.kind)
                     && (this.bzfskjpwkvpruttfcpy.bmwcsftxhkayxvxszyk() || !var29.method_5767())
                     && !(var29 instanceof class_1657 var30 && var30.method_7325())) {
                     class_243 var40 = var29.method_30950(var22);
                     double var31 = var40.field_1351 - var23.field_1351;
                     if (Double.isFinite(var31)
                        && (!(this.bikrkccsepzxitesifp.bhjfvyxsgudcgswdbor() > 0.0) || !(Math.abs(var31) > this.bikrkccsepzxitesifp.bhjfvyxsgudcgswdbor()))) {
                        bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv var33 = bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv(
                           var40.field_1352 - var23.field_1352,
                           var40.field_1350 - var23.field_1350,
                           var19,
                           this.bwsbghdmrkvkzmrfkdo.bhjfvyxsgudcgswdbor(),
                           var16,
                           var18
                        );
                        if (var33 != null) {
                           this.bkctflqpmnptkckehdv(var1, var13, var4, var14, var15, var27.kind, var33, var31, var25 ? var29.method_5477().getString() : "");
                        }
                     }
                  }
               }
            }

            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var14 - 2, var15 - 2, 4, 4, 2, -658948);
            double var37 = Math.toRadians(var19);
            bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv var38 = bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv(-Math.sin(var37), Math.cos(var37), var19, 2.0, 14.0, var18);
            if (var38 != null) {
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var14 + (int)Math.round(var38.x()) - 1, var15 + (int)Math.round(var38.y()) - 1, 2, 2, -658948);
            }

            if (this.bniijmzncecsthjucnb.bmwcsftxhkayxvxszyk()) {
               bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv var39 = bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv(
                  0.0, -this.bwsbghdmrkvkzmrfkdo.bhjfvyxsgudcgswdbor(), var19, this.bwsbghdmrkvkzmrfkdo.bhjfvyxsgudcgswdbor(), var16, var18
               );
               if (var39 != null) {
                  bzymntlblsnqldtneim.bkctflqpmnptkckehdv(
                     var1, var13, "N", 7.2F, var14 + (int)Math.round(var39.x()) - var13.method_1727("N") / 2, var15 + (int)Math.round(var39.y()) - 3, -4740688
                  );
               }
            }
         } finally {
            var1.method_51448().popMatrix();
         }
      } else {
         this.bupjcdexpmkvgzzrtxp();
         this.bxpxomedswenoophyty.brtrqdjaojhkiehriqq(0, 0, 0, 0);
      }
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1,
      class_327 var2,
      int var3,
      int var4,
      int var5,
      double var6,
      boolean var8,
      double var9,
      bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw var11,
      double var12,
      double var14,
      String var16
   ) {
      bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv var17 = bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv(
         var12 * this.bwsbghdmrkvkzmrfkdo.bhjfvyxsgudcgswdbor() / 36.0,
         var14 * this.bwsbghdmrkvkzmrfkdo.bhjfvyxsgudcgswdbor() / 36.0,
         var9,
         this.bwsbghdmrkvkzmrfkdo.bhjfvyxsgudcgswdbor(),
         var6,
         var8
      );
      if (this.bkctflqpmnptkckehdv(var11) && var17 != null) {
         this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var11, var17, 0.0, var16);
      }
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1,
      class_327 var2,
      int var3,
      int var4,
      int var5,
      bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw var6,
      bqihhpxgwvpsqfgfjiw.bkctflqpmnptkckehdv var7,
      double var8,
      String var10
   ) {
      int var11 = var4 + (int)Math.round(var7.x());
      int var12 = var5 + (int)Math.round(var7.y());
      int var13 = Math.max(1, (int)Math.round(this.bxytwlgfmmfhdnyskpl.bhjfvyxsgudcgswdbor()));

      com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var14 = switch (var6) {
         case PLAYER -> this.bzpnveqftfgyatctnmh;
         case FRIEND -> this.bxwnebpfaoppnzvbrhx;
         case VILLAGER -> this.bmzzlaybjkgfojqttmi;
         case HOSTILE -> this.bvglcgfsyjqhsxpasbj;
         case PASSIVE -> this.bwkbweivjfoirrocpvl;
      };
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var11 - var13, var12 - var13, var13 * 2, var13 * 2, var13, bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(var14));
      String var16 = this.bqwnpxiicuzlfeqwsdy.bftnhtyrririhlmzfns();

      String var15 = switch (var16) {
         case "Name" -> var10;
         case "Distance" -> Math.round(var7.distance()) + " m";
         case "Name + Distance" -> var10 + " " + Math.round(var7.distance()) + " m";
         default -> "";
      };
      if (this.bgmybjarwegtihjupaq.bmwcsftxhkayxvxszyk() && Math.abs(var8) > 2.0) {
         var15 = var15 + (var15.isEmpty() ? "" : " ") + (var8 > 0.0 ? "+" : "") + Math.round(var8);
      }

      if (!var15.isEmpty()) {
         var15 = var2.method_27523(var15, var3 - 12);
         int var19 = Math.max(6, Math.min(var11 + var13 + 2, var3 - 6 - var2.method_1727(var15)));
         int var20 = Math.max(21, Math.min(var12 - 3, var3 - 11));
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var2, var15, 7.2F, var19, var20, -658948);
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3) {
      int var4 = 676152918;
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var1 - var3, var2, var3 * 2 + 1, 1, var4);
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var1, var2 - var3, 1, var3 * 2 + 1, var4);

      for (byte var5 = -1; var5 <= 1; var5 += 2) {
         int var6 = var5 * var3 / 2;
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var1 - var3, var2 + var6, var3 * 2 + 1, 1, var4);
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var0, var1 + var6, var2 - var3, 1, var3 * 2 + 1, var4);
      }
   }

   private record benumylyzzmtucdkghr(int id, UUID uuid, bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw kind, double distanceSquared) {
   }

   private static enum bfxqezogxjgsojjjzvw {
      PLAYER,
      FRIEND,
      VILLAGER,
      HOSTILE,
      PASSIVE;
   }

   private record bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw kind, class_243 position, long time) {
   }
}
