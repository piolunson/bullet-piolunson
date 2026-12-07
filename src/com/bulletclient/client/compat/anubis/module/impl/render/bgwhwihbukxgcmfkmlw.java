package com.bulletclient.client.compat.anubis.module.impl.render;

import com.bulletclient.client.compat.anubis.event.impl.bdyoawrbljahdmcyqqi;
import com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.compat.anubis.util.bgqurtxjxahwllrsdlj;
import com.bulletclient.client.compat.anubis.util.bjbuqboszjjecjhwvtr;
import com.bulletclient.client.compat.anubis.util.bssjifcbliuubueddkh;
import com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe;
import com.bulletclient.client.compat.anubis.util.bzkstwxwvmfnbzwwxya;
import it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.function.LongConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2672;
import net.minecraft.class_2676;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_3568;
import net.minecraft.class_4076;
import net.minecraft.class_5543;
import net.minecraft.class_638;
import net.minecraft.class_9848;
import net.minecraft.class_2338.class_2339;

@Environment(EnvType.CLIENT)
public final class bgwhwihbukxgcmfkmlw extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final long bbkndunrxgbvhsniccb = 2000000L;
   private static final int bfzynmvthrtswypuwyo = 3;
   private static final int bwgamfsiaatbnpmxsda = 1;
   private static final int bdagjyytzpwqojzrfwo = 20;
   private static final int bdgngbpxfdqxuurjxir = 20;
   private static final int byjqfhmvkmkfbmrqluw = 1200;
   private static final int bffdlcfwhjvwvhhkqez = 5;
   private static final int bilepftghxmsxwzzuha = 200;
   private static final int bqrhdieiyigochtnkta = -16;
   private static final int bpitinlldsvlkedhxxd = 30;
   private static final String babsidmgqwhbrouenqs = "Classic";
   private static final String bhpijouzzfpbcqhyart = "ANBS+ Scan";
   private static final int bnhlltmcyabxannyffa = 12;
   private static final int bejltequyhptqpsaxkj = 47;
   private static final int bswimjjftpallnrzgej = 10;
   private static final int brwuqdewpmpvqmzwicm = 160;
   private static final int bbdvdqtsjgxeltxvymf = 40;
   private static final int baomzunmkxyurjptmyb = 2;
   private static final int blyvfxwgwdsbwobkzgv = 14;
   private static final class_2350[] bdhwtnwolbwtdpkhuna = class_2350.values();
   private final bqvfnbleutdmpguxhqn bfuzjkaoelgymbkkusj = this.bkctflqpmnptkckehdv(
      "method", new bqvfnbleutdmpguxhqn("Method", "Classic", "Classic", "ANBS+ Scan")
   );
   private final bvgzgwrclrwtmyyzdmz bzzjbsgfpqnbhniymai = this.bkctflqpmnptkckehdv(
      "spread-radius", new bvgzgwrclrwtmyyzdmz("Simulation Distance", 5.0F, 2.0F, 16.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final bvgzgwrclrwtmyyzdmz bicmxoqmrqudsqfkpak = this.bkctflqpmnptkckehdv(
      "packet-sensitivity", new bvgzgwrclrwtmyyzdmz("Sensitivity", 6.0F, 1.0F, 20.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm bxqsfkkxazypdojizbx = this.bkctflqpmnptkckehdv(
      "chunk-color", new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm("Chunk Color", 1627325444)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bshlfuxmerymrdjijyx = this.bkctflqpmnptkckehdv(
      "tracers", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Tracers", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx buvddgnbafawecwyecz = this.bkctflqpmnptkckehdv(
      "detect-mined-clusters", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Detect Mined Clusters", false)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm bmgqbjufykjowpmnnju = this.bkctflqpmnptkckehdv(
      "mined-color", new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm("Mined Color", 1621511679)
   );
   private final com.bulletclient.client.compat.anubis.util.bvgzgwrclrwtmyyzdmz bcszgntopllbrjzbzpc = new com.bulletclient.client.compat.anubis.util.bvgzgwrclrwtmyyzdmz();
   private final bssjifcbliuubueddkh bdgshrlnkmplncwdtdn = new bssjifcbliuubueddkh();
   private final com.bulletclient.client.compat.anubis.util.bvgzgwrclrwtmyyzdmz bnayqvilcjdznrggumz = new com.bulletclient.client.compat.anubis.util.bvgzgwrclrwtmyyzdmz();
   private final bssjifcbliuubueddkh boyxmegywwffrsqnnox = new bssjifcbliuubueddkh();
   private final bzkstwxwvmfnbzwwxya belueuzwakvdfwwicha = new bzkstwxwvmfnbzwwxya();
   private final Long2IntOpenHashMap bkkdhytcuycgpyoxxgr = new Long2IntOpenHashMap();
   private final Long2IntOpenHashMap benwchtoasfcummwuwx = new Long2IntOpenHashMap();
   private final Long2IntOpenHashMap beslvhskpxrdduidusk = new Long2IntOpenHashMap();
   private final Long2BooleanOpenHashMap bqvxvlcgcuiiqjuufef = new Long2BooleanOpenHashMap();
   private final Long2BooleanOpenHashMap blztbgszxrshoirkdvu = new Long2BooleanOpenHashMap();
   private final LongOpenHashSet boonkpflmkbsxajvzti = new LongOpenHashSet();
   private final LongArrayFIFOQueue bwzehrkgwmffgcftztb = new LongArrayFIFOQueue();
   private final LongOpenHashSet bkzswumhdlbvmvewipr = new LongOpenHashSet();
   private final LongOpenHashSet bnyczljgrgrtfjswnvo = new LongOpenHashSet();
   private final Long2IntOpenHashMap bjsedkchztnigjpcqxa = new Long2IntOpenHashMap();
   private final Long2IntOpenHashMap bfbzcpjschbfgcnbsib = new Long2IntOpenHashMap();
   private final Long2IntOpenHashMap bboqruncqbesklfuniw = new Long2IntOpenHashMap();
   private final LongOpenHashSet bcquvkrquughdezkrcn = new LongOpenHashSet();
   private Long2IntOpenHashMap bpdbmgvuxtqvsqenfhq = new Long2IntOpenHashMap();
   private boolean blovjchydkhmrlsekom = true;
   private int bgcazlpzxyyppfhevwk;
   private class_638 btmvgclhmscfvbxrlxa;
   private int bvqqzvzfzwhutohuria;
   private final Long2ObjectOpenHashMap<bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw> bxanribjlcwhoxhwnfx = new Long2ObjectOpenHashMap();
   private final Long2IntOpenHashMap bsagyncdloijgtvepkf = new Long2IntOpenHashMap();
   private final Long2IntOpenHashMap bjnydpvoyodvfybyujy = new Long2IntOpenHashMap();
   private List<bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr> bprimikpdgyukxhclsp = List.of();
   private boolean btigowijeacvuhaixul;
   private LongOpenHashSet bmbzxomxwfwinydvinp = new LongOpenHashSet();
   private int bfcdnmjvbnbkzilyjxm;
   private int bujdxdzcbjmbjqnopdv;

   public bgwhwihbukxgcmfkmlw() {
      super(
         "sus-chunk-finder",
         "Sus Chunk Finder",
         "Finds chunks with signs of player activity from fully grown amethyst.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bfbtcioyyxfaftizqqf
      );
      this.bfuzjkaoelgymbkkusj.bqvfnbleutdmpguxhqn(this::bduerghvnfxovuowvek);
      this.bicmxoqmrqudsqfkpak.bqvfnbleutdmpguxhqn(() -> this.blovjchydkhmrlsekom = true);
      this.buvddgnbafawecwyecz.bqvfnbleutdmpguxhqn(this::bvaostvfijgvljikbyh);
      this.bmgqbjufykjowpmnnju.bkctflqpmnptkckehdv(this.buvddgnbafawecwyecz::bmwcsftxhkayxvxszyk);
   }

   private void bduerghvnfxovuowvek() {
      this.bshxgnxuijttnwgyqct();
      this.bgqurtxjxahwllrsdlj();
   }

   private void bvaostvfijgvljikbyh() {
      this.bficlnrxisjppaayhil();
      if (this.buvddgnbafawecwyecz.bmwcsftxhkayxvxszyk()) {
         this.bgqurtxjxahwllrsdlj();
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bshxgnxuijttnwgyqct();
      this.btmvgclhmscfvbxrlxa = class_310.method_1551().field_1687;
      this.bgqurtxjxahwllrsdlj();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bshxgnxuijttnwgyqct();
      this.btmvgclhmscfvbxrlxa = null;
   }

   private void bshxgnxuijttnwgyqct() {
      this.bkkdhytcuycgpyoxxgr.clear();
      this.benwchtoasfcummwuwx.clear();
      this.beslvhskpxrdduidusk.clear();
      this.bqvxvlcgcuiiqjuufef.clear();
      this.blztbgszxrshoirkdvu.clear();
      this.boonkpflmkbsxajvzti.clear();
      this.bwzehrkgwmffgcftztb.clear();
      this.bkzswumhdlbvmvewipr.clear();
      this.bnyczljgrgrtfjswnvo.clear();
      this.bjsedkchztnigjpcqxa.clear();
      this.bfbzcpjschbfgcnbsib.clear();
      this.bboqruncqbesklfuniw.clear();
      this.bcquvkrquughdezkrcn.clear();
      this.bpdbmgvuxtqvsqenfhq = new Long2IntOpenHashMap();
      this.blovjchydkhmrlsekom = true;
      this.bvqqzvzfzwhutohuria = this.bzzjbsgfpqnbhniymai.bgchnprwtirmjdwzuhn();
      this.bficlnrxisjppaayhil();
   }

   private void bficlnrxisjppaayhil() {
      this.bxanribjlcwhoxhwnfx.clear();
      this.bsagyncdloijgtvepkf.clear();
      this.bjnydpvoyodvfybyujy.clear();
      this.bprimikpdgyukxhclsp = List.of();
      this.btigowijeacvuhaixul = false;
      this.bmbzxomxwfwinydvinp = new LongOpenHashSet();
      this.bfcdnmjvbnbkzilyjxm = 0;
   }

   private void bgqurtxjxahwllrsdlj() {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 != null && var1.field_1724 != null) {
         int var2 = (Integer)var1.field_1690.method_42503().method_41753() + 1;
         class_1923 var3 = var1.field_1724.method_31476();

         for (int var4 = btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var3) - var2; var4 <= btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var3) + var2; var4++) {
            for (int var5 = btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var3) - var2; var5 <= btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var3) + var2; var5++) {
               if (bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var1.field_1687, var4, var5)) {
                  this.bgwhwihbukxgcmfkmlw(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var4, var5));
               }
            }
         }
      }
   }

   private void bgwhwihbukxgcmfkmlw(long var1) {
      if (this.bkzswumhdlbvmvewipr.add(var1)) {
         this.bwzehrkgwmffgcftztb.enqueue(var1);
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onPacketApplied(com.bulletclient.client.compat.anubis.event.impl.brtrqdjaojhkiehriqq var1) {
      if (var1.bvnzeoacxveukyzsydh instanceof class_2672 var3) {
         this.bgwhwihbukxgcmfkmlw(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var3.method_11523(), var3.method_11524()));
         this.bsxubcxqdnuuobulofm(var3.method_11523(), var3.method_11524());
      } else if (var1.bvnzeoacxveukyzsydh instanceof class_2676 var5) {
         this.bsxubcxqdnuuobulofm(var5.method_11558(), var5.method_11554());
      }
   }

   private void bsxubcxqdnuuobulofm(int var1, int var2) {
      for (int var3 = -1; var3 <= 1; var3++) {
         for (int var4 = -1; var4 <= 1; var4++) {
            long var5 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1 + var3, var2 + var4);
            if (this.bcquvkrquughdezkrcn.contains(var5) || !this.boonkpflmkbsxajvzti.contains(var5)) {
               this.bnyczljgrgrtfjswnvo.add(var5);
            }
         }
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onTick(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya var1) {
      class_310 var4 = class_310.method_1551();
      class_638 var5 = var4.field_1687;
      if (var5 != this.btmvgclhmscfvbxrlxa) {
         this.bshxgnxuijttnwgyqct();
         this.btmvgclhmscfvbxrlxa = var5;
         this.bgqurtxjxahwllrsdlj();
      }

      if (var5 != null) {
         this.bujdxdzcbjmbjqnopdv++;
         if (this.bzzjbsgfpqnbhniymai.bgchnprwtirmjdwzuhn() != this.bvqqzvzfzwhutohuria) {
            this.bshxgnxuijttnwgyqct();
            this.bgqurtxjxahwllrsdlj();
         }

         if (this.bujdxdzcbjmbjqnopdv % 1200 == 0) {
            this.bnyczljgrgrtfjswnvo.clear();
            this.bgqurtxjxahwllrsdlj();
         } else if (this.bujdxdzcbjmbjqnopdv % 20 == 0 && !this.bnyczljgrgrtfjswnvo.isEmpty()) {
            LongIterator var6 = this.bnyczljgrgrtfjswnvo.iterator();

            while (var6.hasNext()) {
               long var7 = var6.next();
               if (bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var5, class_1923.method_8325(var7), class_1923.method_8332(var7))) {
                  this.bgwhwihbukxgcmfkmlw(var7);
               }
            }

            this.bnyczljgrgrtfjswnvo.clear();
         }

         boolean var15 = com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bfohbwvyecykoggyrai();
         long var16 = System.nanoTime();
         long var2 = var15 ? bgqurtxjxahwllrsdlj.bekojfbgwtaepmklxhk(2000000L) : var16 + 2000000L;

         while (!this.bwzehrkgwmffgcftztb.isEmpty() && System.nanoTime() < var2) {
            long var11 = this.bwzehrkgwmffgcftztb.dequeueLong();
            this.bkzswumhdlbvmvewipr.remove(var11);
            int var13 = class_1923.method_8325(var11);
            int var14 = class_1923.method_8332(var11);
            if (!bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var5, var13, var14)) {
               this.bjsedkchztnigjpcqxa.remove(var11);
            } else if (!this.bkctflqpmnptkckehdv(var5, var11)) {
               this.bnyczljgrgrtfjswnvo.add(var11);
            } else {
               this.bjsedkchztnigjpcqxa.remove(var11);
               this.bkctflqpmnptkckehdv(var11, var5.method_8497(var13, var14), var5);
               this.boonkpflmkbsxajvzti.add(var11);
               this.blovjchydkhmrlsekom = true;
            }
         }

         if (var15) {
            bgqurtxjxahwllrsdlj.bhlnjkjecynkkuuajfo(var16);
         }

         this.bgcazlpzxyyppfhevwk++;
         if (this.blovjchydkhmrlsekom && this.bgcazlpzxyyppfhevwk >= 5 || this.bgcazlpzxyyppfhevwk >= 20) {
            this.bpdbmgvuxtqvsqenfhq = this.bfxqezogxjgsojjjzvw(var5);
            this.blovjchydkhmrlsekom = false;
            this.bgcazlpzxyyppfhevwk = 0;
         }

         if (this.buvddgnbafawecwyecz.bmwcsftxhkayxvxszyk() && ++this.bfcdnmjvbnbkzilyjxm >= 20) {
            this.bmbzxomxwfwinydvinp = this.benumylyzzmtucdkghr(var5);
            this.bfcdnmjvbnbkzilyjxm = 0;
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(class_638 var1, long var2) {
      if (!this.bjsedkchztnigjpcqxa.containsKey(var2)) {
         this.bjsedkchztnigjpcqxa.put(var2, this.bujdxdzcbjmbjqnopdv);
      }

      if (this.bujdxdzcbjmbjqnopdv - this.bjsedkchztnigjpcqxa.get(var2) >= 200) {
         return true;
      } else {
         class_3568 var4 = var1.method_22336();
         if (var4.method_15518()) {
            return false;
         } else {
            int var5 = class_1923.method_8325(var2);
            int var6 = class_1923.method_8332(var2);

            for (int var7 = -1; var7 <= 1; var7++) {
               for (int var8 = -1; var8 <= 1; var8++) {
                  if (!bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var1, var5 + var7, var6 + var8)) {
                     return false;
                  }

                  if (!var4.method_62874(class_4076.method_51687(var5 + var7, var6 + var8))) {
                     return false;
                  }
               }
            }

            return true;
         }
      }
   }

   private void bkctflqpmnptkckehdv(long var1, class_2818 var3, class_638 var4) {
      int var5 = this.bzzjbsgfpqnbhniymai.bgchnprwtirmjdwzuhn();
      int var6 = class_1923.method_8325(var1);
      int var7 = class_1923.method_8332(var1);
      int var8 = this.beslvhskpxrdduidusk.getOrDefault(var1, 0);
      boolean var9 = this.bqvxvlcgcuiiqjuufef.getOrDefault(var1, false);
      if (var8 > 0) {
         bkctflqpmnptkckehdv(var6, var7, var5, var2 -> bkctflqpmnptkckehdv(this.bkkdhytcuycgpyoxxgr, var2, var8));
      }

      if (var9) {
         bkctflqpmnptkckehdv(var6, var7, var5, var1x -> bkctflqpmnptkckehdv(this.benwchtoasfcummwuwx, var1x, 1));
      }

      this.blztbgszxrshoirkdvu.put(var1, bkctflqpmnptkckehdv(var3, -16, 30));
      if (bsxubcxqdnuuobulofm(var3)) {
         this.bcquvkrquughdezkrcn.add(var1);
      } else {
         this.bcquvkrquughdezkrcn.remove(var1);
      }

      bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var10 = this.bkctflqpmnptkckehdv(var3, var4);
      int var11 = this.bfbzcpjschbfgcnbsib.get(var1);
      int var12 = this.bboqruncqbesklfuniw.get(var1);
      if (var10.lightClusters() > var11 || var10.lightClusters() == var11 && var10.lightBuds() > var12) {
         var11 = var10.lightClusters();
         var12 = var10.lightBuds();
         this.bfbzcpjschbfgcnbsib.put(var1, var11);
         this.bboqruncqbesklfuniw.put(var1, var12);
      }

      bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var13 = new bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv(
         var10.selfHeat() + var11, var10.hasUngrown() || var12 > 0, var10.lightClusters(), var10.lightBuds()
      );
      this.beslvhskpxrdduidusk.put(var1, var13.selfHeat());
      this.bqvxvlcgcuiiqjuufef.put(var1, var13.hasUngrown());
      if (var13.hasUngrown()) {
         bkctflqpmnptkckehdv(var6, var7, var5, var1x -> this.benwchtoasfcummwuwx.addTo(var1x, 1));
      }

      if (var13.selfHeat() > 0) {
         bkctflqpmnptkckehdv(var6, var7, var5, var2 -> this.bkkdhytcuycgpyoxxgr.addTo(var2, var13.selfHeat()));
      }

      if (this.buvddgnbafawecwyecz.bmwcsftxhkayxvxszyk()) {
         this.benumylyzzmtucdkghr(var1, var3, var4);
      }
   }

   private static void bkctflqpmnptkckehdv(int var0, int var1, int var2, LongConsumer var3) {
      for (int var4 = -var2; var4 <= var2; var4++) {
         for (int var5 = -var2; var5 <= var2; var5++) {
            var3.accept(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var0 + var4, var1 + var5));
         }
      }
   }

   private static void bkctflqpmnptkckehdv(Long2IntOpenHashMap var0, long var1, int var3) {
      int var4 = var0.get(var1) - var3;
      if (var4 > 0) {
         var0.put(var1, var4);
      } else {
         var0.remove(var1);
      }
   }

   private static boolean bsxubcxqdnuuobulofm(class_2818 var0) {
      for (class_2826 var4 : var0.method_12006()) {
         if (var4 != null && !var4.method_38292() && var4.method_19523(bgwhwihbukxgcmfkmlw::brtrqdjaojhkiehriqq)) {
            return true;
         }
      }

      return false;
   }

   private static boolean bkctflqpmnptkckehdv(class_2818 var0, int var1, int var2) {
      class_2826[] var3 = var0.method_12006();
      int var4 = var0.method_32891();

      for (int var5 = 0; var5 < var3.length; var5++) {
         class_2826 var7 = var3[var5];
         int var6;
         if (var7 != null && !var7.method_38292() && (var6 = var4 + var5 << 4) + 15 >= var1 && var6 <= var2) {
            for (int var8 = 0; var8 < 16; var8++) {
               int var9 = var6 + var8;
               if (var9 >= var1 && var9 <= var2) {
                  for (int var10 = 0; var10 < 16; var10++) {
                     for (int var11 = 0; var11 < 16; var11++) {
                        if (!var7.method_12254(var10, var8, var11).method_26215()) {
                           return true;
                        }
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_2818 var1, class_638 var2) {
      if (this.bfuzjkaoelgymbkkusj.bzasaihdbjxonxhsoky("ANBS+ Scan")) {
         return new bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv(this.belueuzwakvdfwwicha.bkctflqpmnptkckehdv(var2, var1, null) / 12, false, 0, 0);
      } else {
         class_2826[] var3 = var1.method_12006();
         int var4 = var1.method_32891();
         class_1923 var5 = var1.method_12004();
         int var6 = 0;
         int var7 = 0;
         class_2339 var8 = new class_2339();

         for (int var9 = 0; var9 < var3.length; var9++) {
            class_2826 var10 = var3[var9];
            if (var10 != null && !var10.method_38292() && var10.method_19523(bgwhwihbukxgcmfkmlw::bssjifcbliuubueddkh)) {
               int var11 = var4 + var9 << 4;

               for (int var12 = 0; var12 < 16; var12++) {
                  for (int var13 = 0; var13 < 16; var13++) {
                     for (int var14 = 0; var14 < 16; var14++) {
                        class_2680 var15 = var10.method_12254(var12, var13, var14);
                        if (var15.method_27852(class_2246.field_27161)) {
                           var6++;
                        } else if (bvgzgwrclrwtmyyzdmz(var15) && var15.method_28498(class_2741.field_12525)) {
                           class_2350 var16 = (class_2350)var15.method_11654(class_2741.field_12525);
                           var8.method_10103(var5.method_8326() + var12, var11 + var13, var5.method_8328() + var14).method_10098(var16.method_10153());
                           if (var2.method_8320(var8).method_27852(class_2246.field_27160)) {
                              var7++;
                           } else {
                              var6++;
                           }
                        }
                     }
                  }
               }
            }
         }

         int[] var17 = new int[2];
         com.bulletclient.client.compat.anubis.util.bkctflqpmnptkckehdv.benumylyzzmtucdkghr(var2, var1, (var1x, var3x) -> {
            int var4x = var3x == 5 ? 0 : 1;
            var17[var4x]++;
         });
         return new bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv(var6, var7 > 0, var17[0], var17[1]);
      }
   }

   private void benumylyzzmtucdkghr(long var1, class_2818 var3, class_638 var4) {
      this.bjnydpvoyodvfybyujy.put(var1, this.bujdxdzcbjmbjqnopdv);
      if (this.bxanribjlcwhoxhwnfx.remove(var1) != null) {
         this.btigowijeacvuhaixul = true;
      }

      this.bsagyncdloijgtvepkf.remove(var1);
      int var6 = class_1923.method_8325(var1);
      int var7 = class_1923.method_8332(var1);

      for (int var8 = -1; var8 <= 1; var8++) {
         for (int var9 = -1; var9 <= 1; var9++) {
            long var10 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var6 + var8, var7 + var9);
            if ((var8 != 0 || var9 != 0) && (this.bsagyncdloijgtvepkf.get(var10) & bgwhwihbukxgcmfkmlw(-var8, -var9)) != 0) {
               this.bgwhwihbukxgcmfkmlw(var10);
            }
         }
      }

      if (bjbuqboszjjecjhwvtr.bgwhwihbukxgcmfkmlw(var4)) {
         class_2826[] var38 = var3.method_12006();
         int var39 = var3.method_32891();
         int var40 = var6 << 4;
         int var11 = var7 << 4;
         LongArrayList var12 = new LongArrayList();
         LongArrayList var13 = new LongArrayList();
         class_2339 var14 = new class_2339();
         int var15 = 0;

         int var5;
         for (int var16 = 0; var16 < var38.length && (var5 = var39 + var16 << 4) <= 47; var16++) {
            class_2826 var17 = var38[var16];
            if (var17 != null && !var17.method_38292() && var17.method_19523(bgwhwihbukxgcmfkmlw::brtrqdjaojhkiehriqq)) {
               for (int var18 = 0; var18 < 16; var18++) {
                  for (int var19 = 0; var19 < 16; var19++) {
                     for (int var20 = 0; var20 < 16; var20++) {
                        class_2680 var21 = var17.method_12254(var20, var18, var19);
                        if (brtrqdjaojhkiehriqq(var21)) {
                           int var22 = var40 + var20;
                           int var23 = var5 + var18;
                           int var24 = var11 + var19;
                           boolean var25 = false;
                           int var26 = 0;

                           for (class_2350 var30 : bdhwtnwolbwtdpkhuna) {
                              int var32 = var22 + var30.method_10148();
                              int var33 = var23 + var30.method_10164();
                              int var34 = var24 + var30.method_10165();
                              if (!var4.method_31601(var33)) {
                                 int var35 = var32 >> 4;
                                 int var36 = var34 >> 4;
                                 boolean var31 = var35 == var6 && var36 == var7;
                                 if (!var31 && !bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var4, var35, var36)) {
                                    var26 |= bgwhwihbukxgcmfkmlw(var35 - var6, var36 - var7);
                                 } else {
                                    var14.method_10103(var32, var33, var34);
                                    if (bqvfnbleutdmpguxhqn(var31 ? var3.method_8320(var14) : var4.method_8320(var14))) {
                                       var25 = true;
                                       break;
                                    }
                                 }
                              }
                           }

                           if (!var25) {
                              var15 |= var26;
                           } else {
                              long var41 = class_2338.method_10064(var22, var23, var24);
                              var12.add(var41);
                              if (var21.method_27852(class_2246.field_27160)) {
                                 var13.add(var41);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         if (var15 != 0) {
            this.bsagyncdloijgtvepkf.put(var1, var15);
         }

         if (!var12.isEmpty()) {
            this.bxanribjlcwhoxhwnfx.put(var1, new bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw(var12.toLongArray(), var13.toLongArray()));
            this.btigowijeacvuhaixul = true;
         }
      }
   }

   private static int bgwhwihbukxgcmfkmlw(int var0, int var1) {
      return 1 << (var0 + 1) * 3 + var1 + 1;
   }

   private LongOpenHashSet benumylyzzmtucdkghr(class_638 var1) {
      if (this.bxanribjlcwhoxhwnfx
         .keySet()
         .removeIf(var1x -> !bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var1, class_1923.method_8325(var1x), class_1923.method_8332(var1x)))) {
         this.btigowijeacvuhaixul = true;
      }

      this.bsagyncdloijgtvepkf
         .keySet()
         .removeIf(var1x -> !bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var1, class_1923.method_8325(var1x), class_1923.method_8332(var1x)));
      this.bjnydpvoyodvfybyujy
         .keySet()
         .removeIf(var1x -> !bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var1, class_1923.method_8325(var1x), class_1923.method_8332(var1x)));
      if (this.btigowijeacvuhaixul) {
         this.bprimikpdgyukxhclsp = this.bhoxsfmfzgalrtsyaxx();
         this.btigowijeacvuhaixul = false;
      }

      LongOpenHashSet var2 = new LongOpenHashSet();

      for (bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var4 : this.bprimikpdgyukxhclsp) {
         boolean var5 = var4.budding() > 0 ? var4.budding() >= 10 : var4.lining().length >= 160;
         if (var5 && this.bkctflqpmnptkckehdv(var1, var4) && bkctflqpmnptkckehdv(var1, var4.lining())) {
            var2.add(var4.chunk());
         }
      }

      return var2;
   }

   private List<bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr> bhoxsfmfzgalrtsyaxx() {
      Long2ObjectOpenHashMap var3 = new Long2ObjectOpenHashMap();
      LongOpenHashSet var4 = new LongOpenHashSet();
      ObjectIterator var5 = this.bxanribjlcwhoxhwnfx.values().iterator();

      while (var5.hasNext()) {
         bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw var6 = (bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw)var5.next();

         for (long var10 : var6.lining()) {
            long var1 = class_2338.method_10064(class_2338.method_10061(var10) >> 2, class_2338.method_10071(var10) >> 2, class_2338.method_10083(var10) >> 2);
            LongArrayList var12 = (LongArrayList)var3.get(var1);
            if (var12 == null) {
               var12 = new LongArrayList();
               var3.put(var1, var12);
            }

            var12.add(var10);
         }

         for (long var29 : var6.budding()) {
            var4.add(var29);
         }
      }

      ArrayList var21 = new ArrayList();
      LongOpenHashSet var22 = new LongOpenHashSet();
      LongArrayFIFOQueue var24 = new LongArrayFIFOQueue();
      LongIterator var26 = var3.keySet().iterator();

      while (var26.hasNext()) {
         long var28 = var26.next();
         if (var22.add(var28)) {
            LongArrayList var11 = new LongArrayList();
            var24.enqueue(var28);

            while (!var24.isEmpty()) {
               long var20 = var24.dequeueLong();
               var11.addAll((LongList)var3.get(var20));
               int var30 = class_2338.method_10061(var20);
               int var13 = class_2338.method_10071(var20);
               int var14 = class_2338.method_10083(var20);

               for (int var15 = -1; var15 <= 1; var15++) {
                  for (int var16 = -1; var16 <= 1; var16++) {
                     for (int var17 = -1; var17 <= 1; var17++) {
                        long var18 = class_2338.method_10064(var30 + var15, var13 + var16, var14 + var17);
                        if (var3.containsKey(var18) && var22.add(var18)) {
                           var24.enqueue(var18);
                        }
                     }
                  }
               }
            }

            var21.add(bkctflqpmnptkckehdv(var11.toLongArray(), var4));
         }
      }

      return var21;
   }

   private static bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr bkctflqpmnptkckehdv(long[] var0, LongOpenHashSet var1) {
      int var2 = 0;
      int var3 = Integer.MAX_VALUE;
      int var4 = Integer.MAX_VALUE;
      int var5 = Integer.MIN_VALUE;
      int var6 = Integer.MIN_VALUE;
      long var7 = 0L;
      long var9 = 0L;

      for (long var14 : var0) {
         if (var1.contains(var14)) {
            var2++;
         }

         int var16 = class_2338.method_10061(var14);
         int var17 = class_2338.method_10083(var14);
         var3 = Math.min(var3, var16);
         var4 = Math.min(var4, var17);
         var5 = Math.max(var5, var16);
         var6 = Math.max(var6, var17);
         var7 += var16;
         var9 += var17;
      }

      int var18 = (int)Math.floorDiv(var7, var0.length);
      int var19 = (int)Math.floorDiv(var9, var0.length);
      return new bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr(var0, var2, var3, var4, var5, var6, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var18 >> 4, var19 >> 4));
   }

   private boolean bkctflqpmnptkckehdv(class_638 var1, bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var2) {
      for (int var3 = var2.minX() - 1 >> 4; var3 <= var2.maxX() + 1 >> 4; var3++) {
         for (int var4 = var2.minZ() - 1 >> 4; var4 <= var2.maxZ() + 1 >> 4; var4++) {
            long var5 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var3, var4);
            if (!bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var1, var3, var4) || !this.bjnydpvoyodvfybyujy.containsKey(var5)) {
               return false;
            }

            if (this.bujdxdzcbjmbjqnopdv - this.bjnydpvoyodvfybyujy.get(var5) < 40) {
               return false;
            }
         }
      }

      return true;
   }

   private static boolean bkctflqpmnptkckehdv(class_638 var0, long[] var1) {
      class_2339 var2 = new class_2339();
      Long2IntOpenHashMap var3 = new Long2IntOpenHashMap();

      for (long var7 : var1) {
         int var9 = class_2338.method_10061(var7);
         int var10 = class_2338.method_10071(var7);
         int var11 = class_2338.method_10083(var7);

         for (class_2350 var15 : bdhwtnwolbwtdpkhuna) {
            var2.method_10103(var9 + var15.method_10148(), var10 + var15.method_10164(), var11 + var15.method_10165());
            if (bssjifcbliuubueddkh(var0.method_8320(var2))) {
               return false;
            }

            int var16 = var0.method_8314(class_1944.field_9282, var2);
            if (var16 > 0 && bkctflqpmnptkckehdv(var0, var2, var16, var3) != 14) {
               return false;
            }
         }
      }

      return true;
   }

   private static int bkctflqpmnptkckehdv(class_638 var0, class_2338 var1, int var2, Long2IntOpenHashMap var3) {
      LongArrayList var5 = new LongArrayList();
      class_2339 var6 = var1.method_25503();
      class_2339 var7 = new class_2339();

      int var4;
      while (true) {
         long var8;
         if (var3.containsKey(var8 = var6.method_10063())) {
            var4 = var3.get(var8);
            break;
         }

         var5.add(var8);
         class_2350 var10 = null;
         int var11 = var2;

         for (class_2350 var15 : bdhwtnwolbwtdpkhuna) {
            int var16 = var0.method_8314(class_1944.field_9282, var7.method_25505(var6, var15));
            if (var16 > var11) {
               var11 = var16;
               var10 = var15;
            }
         }

         if (var10 == null) {
            var4 = var2;
            break;
         }

         var6.method_10098(var10);
         var2 = var11;
      }

      for (int var17 = 0; var17 < var5.size(); var17++) {
         var3.put(var5.getLong(var17), var4);
      }

      return var4;
   }

   private static boolean brtrqdjaojhkiehriqq(class_2680 var0) {
      return var0.method_27852(class_2246.field_27159) || var0.method_27852(class_2246.field_27160);
   }

   private static boolean bqvfnbleutdmpguxhqn(class_2680 var0) {
      return class_5543.method_31626(var0) || bssjifcbliuubueddkh(var0);
   }

   private static boolean bvgzgwrclrwtmyyzdmz(class_2680 var0) {
      class_2248 var1 = var0.method_26204();
      return var1 == class_2246.field_27164 || var1 == class_2246.field_27163 || var1 == class_2246.field_27162;
   }

   private static boolean bssjifcbliuubueddkh(class_2680 var0) {
      return var0.method_27852(class_2246.field_27161) || bvgzgwrclrwtmyyzdmz(var0);
   }

   private Long2IntOpenHashMap bfxqezogxjgsojjjzvw(class_638 var1) {
      Long2IntOpenHashMap var2 = new Long2IntOpenHashMap();
      ObjectIterator var3 = this.bkkdhytcuycgpyoxxgr.long2IntEntrySet().iterator();

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         long var7 = var4.getLongKey();
         int var5;
         int var6;
         if (!this.benwchtoasfcummwuwx.containsKey(var7)
            && bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var1, var6 = class_1923.method_8325(var7), var5 = class_1923.method_8332(var7))
            && this.brtrqdjaojhkiehriqq(var6, var5) >= 3) {
            var2.put(var7, var4.getIntValue());
         }
      }

      int var12 = this.bicmxoqmrqudsqfkpak.bgchnprwtirmjdwzuhn();
      int var13 = this.bvqqzvzfzwhutohuria;
      Long2IntOpenHashMap var14 = new Long2IntOpenHashMap();
      ObjectIterator var15 = var2.long2IntEntrySet().iterator();

      while (var15.hasNext()) {
         Entry var16 = (Entry)var15.next();
         long var9 = var16.getLongKey();
         int var11 = var16.getIntValue();
         if (var11 >= (this.blztbgszxrshoirkdvu.getOrDefault(var9, true) ? var12 : 1) && bkctflqpmnptkckehdv(var2, var9, var11, var13)) {
            var14.put(var9, var11);
         }
      }

      return var14;
   }

   private static boolean bkctflqpmnptkckehdv(Long2IntOpenHashMap var0, long var1, int var3, int var4) {
      int var5 = class_1923.method_8325(var1);
      int var6 = class_1923.method_8332(var1);

      for (int var7 = -var4; var7 <= var4; var7++) {
         for (int var8 = -var4; var8 <= var4; var8++) {
            if ((var7 != 0 || var8 != 0) && var0.get(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var5 + var7, var6 + var8)) > var3) {
               return false;
            }
         }
      }

      return true;
   }

   private int brtrqdjaojhkiehriqq(int var1, int var2) {
      int var3 = 0;

      for (int var4 = -1; var4 <= 1; var4++) {
         for (int var5 = -1; var5 <= 1; var5++) {
            if ((var4 != 0 || var5 != 0) && this.boonkpflmkbsxajvzti.contains(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1 + var4, var2 + var5))) {
               var3++;
            }
         }
      }

      return var3;
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onRender3D(bdyoawrbljahdmcyqqi var1) {
      if (class_310.method_1551().field_1687 != null) {
         this.bdgshrlnkmplncwdtdn
            .bkctflqpmnptkckehdv(this.bpdbmgvuxtqvsqenfhq.keySet(), this.bxqsfkkxazypdojizbx.bvvnfqgeosrpuksupcb(), var1.bnrixwrapfitbahpkvn);
         if (this.bshlfuxmerymrdjijyx.bmwcsftxhkayxvxszyk()) {
            this.bcszgntopllbrjzbzpc
               .bkctflqpmnptkckehdv(this.bpdbmgvuxtqvsqenfhq.keySet(), 63.0, class_9848.method_61334(this.bxqsfkkxazypdojizbx.bvvnfqgeosrpuksupcb()));
         }

         this.boyxmegywwffrsqnnox.bkctflqpmnptkckehdv(this.bmbzxomxwfwinydvinp, this.bmgqbjufykjowpmnnju.bvvnfqgeosrpuksupcb(), var1.bnrixwrapfitbahpkvn);
         if (this.bshlfuxmerymrdjijyx.bmwcsftxhkayxvxszyk()) {
            this.bnayqvilcjdznrggumz
               .bkctflqpmnptkckehdv(this.bmbzxomxwfwinydvinp, 63.0, class_9848.method_61334(this.bmgqbjufykjowpmnnju.bvvnfqgeosrpuksupcb()));
         }
      }
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bshxgnxuijttnwgyqct();
      this.btmvgclhmscfvbxrlxa = null;
   }

   @Environment(EnvType.CLIENT)
   private record benumylyzzmtucdkghr(long[] lining, int budding, int minX, int minZ, int maxX, int maxZ, long chunk) {
   }

   @Environment(EnvType.CLIENT)
   private record bfxqezogxjgsojjjzvw(long[] lining, long[] budding) {
   }

   @Environment(EnvType.CLIENT)
   private record bkctflqpmnptkckehdv(int selfHeat, boolean hasUngrown, int lightClusters, int lightBuds) {
   }
}
