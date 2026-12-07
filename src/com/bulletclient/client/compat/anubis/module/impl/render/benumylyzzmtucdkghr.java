package com.bulletclient.client.compat.anubis.module.impl.render;

import com.bulletclient.client.compat.anubis.event.bjbuqboszjjecjhwvtr;
import com.bulletclient.client.compat.anubis.event.impl.bdyoawrbljahdmcyqqi;
import com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya;
import com.bulletclient.client.compat.anubis.util.bssjifcbliuubueddkh;
import com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe;
import com.bulletclient.client.compat.anubis.util.bvgzgwrclrwtmyyzdmz;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongListIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2LongMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.LongPredicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_156;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_2231;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2269;
import net.minecraft.class_2309;
import net.minecraft.class_2312;
import net.minecraft.class_2315;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2377;
import net.minecraft.class_2401;
import net.minecraft.class_2426;
import net.minecraft.class_2428;
import net.minecraft.class_2436;
import net.minecraft.class_2453;
import net.minecraft.class_2457;
import net.minecraft.class_2459;
import net.minecraft.class_2537;
import net.minecraft.class_2561;
import net.minecraft.class_2665;
import net.minecraft.class_2667;
import net.minecraft.class_2671;
import net.minecraft.class_2672;
import net.minecraft.class_2676;
import net.minecraft.class_2678;
import net.minecraft.class_2680;
import net.minecraft.class_2804;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_3562;
import net.minecraft.class_4076;
import net.minecraft.class_4850;
import net.minecraft.class_5803;
import net.minecraft.class_631;
import net.minecraft.class_638;
import net.minecraft.class_6606;
import net.minecraft.class_8886;
import net.minecraft.class_9848;
import net.minecraft.class_2338.class_2339;

@Environment(EnvType.CLIENT)
public final class benumylyzzmtucdkghr extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final int bunlpqbiuidrcuwrvho = 2048;
   private static final int bcdpcapxyrluxeceowy = 256;
   private static final int boaurzhcjidebmlrdmq = 5;
   private static final int bzgvhsjvysjfurymlbx = 5;
   private static final int brkmoycgxpaaphdhwrd = 5;
   private static final int bunouzkcutlwbpdcdps = 3;
   private static final int bibehrutxhxinhqiqsg = 9;
   private static final long[] bhcgnqpytprgglhttwa = new long[0];
   private static final int bqaqrvecvyxdobtxbyy = 14;
   private static final int[] bgfftyvbuowohvinvra = new int[0];
   private static final long boztfgpxrjsuczcqswo = 5000L;
   private static final int boteeenambukhldrkcn = 5000;
   private static final int bjwlnpvaljhfivufjte = 32;
   private static final byte[] bcdvtkhbrcfutlhnfvj = new byte[2048];
   private static final int bnhadfvumhhwkjbnytn = 0;
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bnvjxzbsyhkgcutjvlp = this.bkctflqpmnptkckehdv(
      "sky-light", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Sky Light", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm biwcrmnbjavgtmkswoh = this.bkctflqpmnptkckehdv(
      "chunk-color", new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm("Chunk Color", 1342242650)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bptjsgwbzgjijqwdzwu = this.bkctflqpmnptkckehdv(
      "tracers", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Tracers", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx byyyytxqwqdsulftoqs = this.bkctflqpmnptkckehdv(
      "sound", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Sound", true)
   );
   private final LinkedHashMap<Long, Map<Integer, byte[]>> bklhalfijrbwsyykygq = new LinkedHashMap(256, 0.75F, true);
   private final LinkedHashMap<Long, Map<Integer, byte[]>> bovapexocuscfleywbb = new LinkedHashMap(256, 0.75F, true);
   private final LongOpenHashSet bieemftbmvlqfamqjkv = new LongOpenHashSet();
   private final LongLinkedOpenHashSet bnklxchiuusglubicik = new LongLinkedOpenHashSet();
   private final LongOpenHashSet bfinvegnpxcymchwdfe = new LongOpenHashSet();
   private final bvgzgwrclrwtmyyzdmz btlhcjzxdnbpwqbbdkr = new bvgzgwrclrwtmyyzdmz();
   private final bssjifcbliuubueddkh bgdorralwgbdluuppim = new bssjifcbliuubueddkh();
   private final LongOpenHashSet blldqicsngeyxbuesvv = new LongOpenHashSet();
   private final LongOpenHashSet bwhbqelghtvtnujmslr = new LongOpenHashSet();
   private final Long2ObjectOpenHashMap<long[]> bhlcbfgogttisosgulq = new Long2ObjectOpenHashMap();
   private final Long2ObjectOpenHashMap<int[]> bywufflmuwxxmkxldan = new Long2ObjectOpenHashMap();
   private final Long2LongOpenHashMap buolvyqctzmwfhigmfj = new Long2LongOpenHashMap();
   private final class_2339 bnxrmoqujmckcqrgirl = new class_2339();
   private final Long2IntOpenHashMap bxpfzznfdvoekkbyhhs = new Long2IntOpenHashMap();

   public benumylyzzmtucdkghr() {
      super(
         "prime-chunk-finder",
         "Chunk Finder",
         "Flags chunks with light and redstone changes below Y 0.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bfbtcioyyxfaftizqqf
      );
      com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx var1 = this.brxpnmzptdkxjeztnus();
      this.byyyytxqwqdsulftoqs.bkctflqpmnptkckehdv(var1::bmwcsftxhkayxvxszyk);
      this.bnvjxzbsyhkgcutjvlp.bqvfnbleutdmpguxhqn(this::bztrzobnygajsvwdxbf);
   }

   @Override
   public boolean bhobugchdsaaunxcako() {
      return false;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bobwzwehhhdsnmvhjhg();
      this.btktsyzjpevueiiqpxe(true);
      this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.event.impl.bvgzgwrclrwtmyyzdmz.TYPE, this::onPacket);
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobwzwehhhdsnmvhjhg();
   }

   private void onPacket(com.bulletclient.client.compat.anubis.event.impl.bvgzgwrclrwtmyyzdmz var1) {
      class_310 var2 = class_310.method_1551();
      if (var1.bvnzeoacxveukyzsydh instanceof class_2678) {
         var2.execute(() -> {
            if (this.blnkycjhotsdbmeggss()) {
               this.bobwzwehhhdsnmvhjhg();
            }
         });
      } else if (var1.bvnzeoacxveukyzsydh instanceof class_2672 var4) {
         int var5 = var4.method_11523();
         int var6 = var4.method_11524();
         class_6606 var7 = var4.method_38599();
         var2.execute(() -> {
            if (this.blnkycjhotsdbmeggss() && var2.field_1687 != null) {
               this.bkctflqpmnptkckehdv(var5, var6, var7);
            }
         });
      } else if (var1.bvnzeoacxveukyzsydh instanceof class_2676 var10) {
         int var11 = var10.method_11558();
         int var12 = var10.method_11554();
         class_6606 var8 = var10.method_38600();
         var2.execute(() -> {
            if (this.blnkycjhotsdbmeggss() && var2.field_1687 != null) {
               this.benumylyzzmtucdkghr(var11, var12, var8);
            }
         });
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onBlockUpdate(com.bulletclient.client.compat.anubis.event.impl.bkctflqpmnptkckehdv var1) {
      if (var1.bcelhfldkdfsqcoxrsm != var1.bxgooclidzwohpzvqfu && class_310.method_1551().field_1687 != null) {
         this.bfxqezogxjgsojjjzvw(var1.bxwubizsxerxvvgyccx, var1.bcelhfldkdfsqcoxrsm, var1.bxgooclidzwohpzvqfu);
         this.bvvjsfohvxmiundfxqx(var1.bxwubizsxerxvvgyccx, var1.bcelhfldkdfsqcoxrsm, var1.bxgooclidzwohpzvqfu);
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm(
      stage = bjbuqboszjjecjhwvtr.POST
   )
   public void onTick(bzkstwxwvmfnbzwwxya var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1687 == null) {
         this.bobwzwehhhdsnmvhjhg();
      } else {
         if (var2.field_1724 != null && var2.field_1724.method_23318() < 0.0) {
            this.bieemftbmvlqfamqjkv.add(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var2.field_1724.method_31476()));
         }

         this.bhlyshbexvcyigjdcjy();
         this.bkctflqpmnptkckehdv(var2.field_1687);
      }
   }

   private void bkctflqpmnptkckehdv(class_638 var1) {
      this.bfinvegnpxcymchwdfe.clear();
      LongListIterator var2 = this.bnklxchiuusglubicik.iterator();

      while (var2.hasNext()) {
         long var3 = var2.next();
         if (com.bulletclient.client.compat.anubis.util.bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(
            var1, class_1923.method_8325(var3), class_1923.method_8332(var3)
         )) {
            this.bfinvegnpxcymchwdfe.add(var3);
         }
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onRender3D(bdyoawrbljahdmcyqqi var1) {
      if (!this.bfinvegnpxcymchwdfe.isEmpty() && class_310.method_1551().field_1687 != null) {
         int var2 = this.biwcrmnbjavgtmkswoh.bvvnfqgeosrpuksupcb();
         this.bgdorralwgbdluuppim.bkctflqpmnptkckehdv(this.bfinvegnpxcymchwdfe, var2, var1.bnrixwrapfitbahpkvn);
         if (this.bptjsgwbzgjijqwdzwu.bmwcsftxhkayxvxszyk()) {
            this.btlhcjzxdnbpwqbbdkr.bkctflqpmnptkckehdv(this.bfinvegnpxcymchwdfe, 63.0, class_9848.method_61334(var2));
         }
      }
   }

   private void bvdpwmeksstpuskuqac(long var1) {
      this.bnklxchiuusglubicik.addAndMoveToLast(var1);
      this.bfinvegnpxcymchwdfe.add(var1);

      while (this.bnklxchiuusglubicik.size() > 256) {
         this.bnklxchiuusglubicik.removeFirstLong();
      }
   }

   private void bztrzobnygajsvwdxbf() {
      this.bovapexocuscfleywbb.clear();
      if (this.blnkycjhotsdbmeggss() && this.bnvjxzbsyhkgcutjvlp.bmwcsftxhkayxvxszyk()) {
         this.btktsyzjpevueiiqpxe(false);
      }
   }

   private void btktsyzjpevueiiqpxe(boolean var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1687 != null && var2.field_1724 != null) {
         int var3 = var2.field_1724.method_31477() >> 4;
         int var4 = var2.field_1724.method_31479() >> 4;

         for (int var5 = var3 - 32; var5 <= var3 + 32; var5++) {
            for (int var6 = var4 - 32; var6 <= var4 + 32; var6++) {
               long var9 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var5, var6);
               Map var8 = var1 ? this.bkctflqpmnptkckehdv(class_1944.field_9282, var5, var6) : null;
               if (var8 != null) {
                  this.bklhalfijrbwsyykygq.put(var9, var8);
               }

               Map var7 = this.bnvjxzbsyhkgcutjvlp.bmwcsftxhkayxvxszyk() ? this.bkctflqpmnptkckehdv(class_1944.field_9284, var5, var6) : null;
               if (var7 != null) {
                  this.bovapexocuscfleywbb.put(var9, var7);
               }
            }
         }

         this.bnilqlqzshukplkmrwt();
      }
   }

   private Map<Integer, byte[]> bkctflqpmnptkckehdv(class_1944 var1, int var2, int var3) {
      class_638 var4 = class_310.method_1551().field_1687;
      if (var4 == null) {
         return null;
      } else {
         class_631 var5 = var4.method_2935();
         if (!var5.method_12123(var2, var3)) {
            return null;
         } else {
            class_3562 var6 = var5.method_12130().method_15562(var1);
            Object var7 = var1 == class_1944.field_9284 ? new HashMap() : this.bdgfbgsckizzhdrrhrw();

            for (int var8 = this.bqcfaccdiybvokrmmqz(); var8 <= this.bvidwzvsauziwhiqtoa(); var8++) {
               class_2804 var9 = var6.method_15544(class_4076.method_18676(var2, var8, var3));
               if (var9 != null) {
                  var7.put(var8, var9.method_51379(0) ? bcdvtkhbrcfutlhnfvj : Arrays.copyOf(var9.method_12137(), 2048));
               }
            }

            return (Map<Integer, byte[]>)var7;
         }
      }
   }

   private void bkctflqpmnptkckehdv(int var1, int var2, class_6606 var3) {
      long var4 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1, var2);
      Map var6 = this.bdgfbgsckizzhdrrhrw();
      this.bkctflqpmnptkckehdv(class_1944.field_9282, var3, var6, var1, var2, false, null);
      this.bklhalfijrbwsyykygq.put(var4, var6);
      if (this.bnvjxzbsyhkgcutjvlp.bmwcsftxhkayxvxszyk()) {
         HashMap var7 = new HashMap();
         this.bkctflqpmnptkckehdv(class_1944.field_9284, var3, var7, var1, var2, false, null);
         this.bovapexocuscfleywbb.put(var4, var7);
      }

      this.bnilqlqzshukplkmrwt();
   }

   private void benumylyzzmtucdkghr(int var1, int var2, class_6606 var3) {
      long var5 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1, var2);
      this.blldqicsngeyxbuesvv.clear();
      this.bwhbqelghtvtnujmslr.clear();
      this.bhlcbfgogttisosgulq.clear();
      this.bywufflmuwxxmkxldan.clear();
      Map var7 = (Map)this.bklhalfijrbwsyykygq.get(var5);
      if (var7 == null) {
         var7 = this.bkctflqpmnptkckehdv(class_1944.field_9282, var1, var2);
      }

      boolean var4 = var7 != null && !this.bhvdvppnlbjgaonttre(var5);
      if (var7 == null) {
         var7 = this.bdgfbgsckizzhdrrhrw();
      }

      benumylyzzmtucdkghr.bkctflqpmnptkckehdv var9 = new benumylyzzmtucdkghr.bkctflqpmnptkckehdv(false);
      this.bkctflqpmnptkckehdv(class_1944.field_9282, var3, var7, var1, var2, var4, var9);
      this.bklhalfijrbwsyykygq.put(var5, var7);
      benumylyzzmtucdkghr.bkctflqpmnptkckehdv var10 = this.bnvjxzbsyhkgcutjvlp.bmwcsftxhkayxvxszyk() ? this.bkctflqpmnptkckehdv(var5, var1, var2, var3) : null;
      this.bnilqlqzshukplkmrwt();
      if (var9.bjjgvjuycdfylyejgkz == 0 && var10 != null) {
         var9 = var10;
      }

      if (var9.bjjgvjuycdfylyejgkz != 0) {
         this.bkctflqpmnptkckehdv(var5, class_1802.field_8733, var9.bovvydzdrudebdcifwj ? "Sky " : "", var9.x, var9.y, var9.z);
      }
   }

   private benumylyzzmtucdkghr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(long var1, int var3, int var4, class_6606 var5) {
      Object var7 = (Map)this.bovapexocuscfleywbb.get(var1);
      if (var7 == null) {
         var7 = this.bkctflqpmnptkckehdv(class_1944.field_9284, var3, var4);
      }

      boolean var6 = var7 != null && !this.bylqppvrivjcegolaag(var1);
      if (var7 == null) {
         var7 = new HashMap();
      }

      benumylyzzmtucdkghr.bkctflqpmnptkckehdv var9 = new benumylyzzmtucdkghr.bkctflqpmnptkckehdv(true);
      this.bkctflqpmnptkckehdv(class_1944.field_9284, var5, (Map<Integer, byte[]>)var7, var3, var4, var6, var9);
      this.bovapexocuscfleywbb.put(var1, var7);
      return var9;
   }

   private void bfxqezogxjgsojjjzvw(class_2338 var1, class_2680 var2, class_2680 var3) {
      if (bvvjsfohvxmiundfxqx(var2)) {
         int var4 = var2.method_26213();
         if (!bvvjsfohvxmiundfxqx(var3) || var3.method_26213() < var4) {
            this.buolvyqctzmwfhigmfj.put(var1.method_10063(), class_156.method_658() + 5000L << 4 | var4);
         }
      }
   }

   private void bhlyshbexvcyigjdcjy() {
      if (!this.buolvyqctzmwfhigmfj.isEmpty()) {
         long var1 = class_156.method_658();
         LongIterator var3 = this.buolvyqctzmwfhigmfj.values().iterator();

         while (var3.hasNext()) {
            if (var3.nextLong() >>> 4 < var1) {
               var3.remove();
            }
         }
      }
   }

   private void bvvjsfohvxmiundfxqx(class_2338 var1, class_2680 var2, class_2680 var3) {
      if (var1.method_10264() < 0 && (bfxqezogxjgsojjjzvw(var3) || bfxqezogxjgsojjjzvw(var2))) {
         long var4 = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1.method_10263() >> 4, var1.method_10260() >> 4);
         if (!this.bhvdvppnlbjgaonttre(var4)) {
            this.bkctflqpmnptkckehdv(var4, class_1802.field_8733, "", var1.method_10263(), var1.method_10264(), var1.method_10260());
         }
      }
   }

   private void bkctflqpmnptkckehdv(long var1, class_1792 var3, String var4, int var5, int var6, int var7) {
      boolean var8 = !bfxqezogxjgsojjjzvw(var1, var1x -> this.bnklxchiuusglubicik.contains(var1x));
      this.bvdpwmeksstpuskuqac(var1);
      int var9 = this.bxpfzznfdvoekkbyhhs.addTo(var1, 1) + 1;
      if (this.bcegkuhgrmydzajylsm()) {
         String var10 = var4 + var5 + ", " + var6 + ", " + var7;
         if (var8) {
            com.bulletclient.client.compat.anubis.gui.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               new class_1799(var3), this.beheuaxlkpyhciqcmqx(), class_2561.method_43470(var10), this.byyyytxqwqdsulftoqs.bmwcsftxhkayxvxszyk()
            );
         } else if (var9 == 5 && !bfxqezogxjgsojjjzvw(var1, var3x -> var3x != var1 && this.bxpfzznfdvoekkbyhhs.get(var3x) >= 5)) {
            com.bulletclient.client.compat.anubis.gui.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               new class_1799(var3), this.beheuaxlkpyhciqcmqx(), class_2561.method_43470("Active " + var10), this.byyyytxqwqdsulftoqs.bmwcsftxhkayxvxszyk()
            );
         }
      }
   }

   private static boolean bfxqezogxjgsojjjzvw(long var0, LongPredicate var2) {
      int var3 = class_1923.method_8325(var0);
      int var4 = class_1923.method_8332(var0);

      for (int var5 = -3; var5 <= 3; var5++) {
         for (int var6 = -3; var6 <= 3; var6++) {
            if (var2.test(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var3 + var5, var4 + var6))) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean bfxqezogxjgsojjjzvw(class_2680 var0) {
      class_2248 var1 = var0.method_26204();
      return var1 instanceof class_2457
         || var1 instanceof class_2312
         || var1 instanceof class_2459
         || var1 instanceof class_2453
         || var1 instanceof class_2426
         || var1 instanceof class_2665
         || var1 instanceof class_2671
         || var1 instanceof class_2667
         || var1 instanceof class_2315
         || var1 instanceof class_2377
         || var1 instanceof class_2428
         || var1 instanceof class_2309
         || var1 instanceof class_2401
         || var1 instanceof class_2269
         || var1 instanceof class_2231
         || var1 instanceof class_2537
         || var1 instanceof class_4850
         || var1 instanceof class_8886
         || var1 instanceof class_2436;
   }

   private boolean bhvdvppnlbjgaonttre(long var1) {
      if (this.bieemftbmvlqfamqjkv.contains(var1)) {
         return true;
      } else {
         class_310 var3 = class_310.method_1551();
         return var3.field_1724 != null && btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var3.field_1724.method_31476()) == var1;
      }
   }

   private boolean bylqppvrivjcegolaag(long var1) {
      int var3 = class_1923.method_8325(var1);
      int var4 = class_1923.method_8332(var1);

      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            if (this.bhvdvppnlbjgaonttre(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var3 + var5, var4 + var6))) {
               return true;
            }
         }
      }

      return false;
   }

   private void bkctflqpmnptkckehdv(
      class_1944 var1, class_6606 var2, Map<Integer, byte[]> var3, int var4, int var5, boolean var6, benumylyzzmtucdkghr.bkctflqpmnptkckehdv var7
   ) {
      boolean var9 = var1 == class_1944.field_9284;
      BitSet var10 = var9 ? var2.method_38601() : var2.method_38608();
      List var11 = var9 ? var2.method_38606() : var2.method_38610();
      int var12 = 0;

      for (int var13 = var10.nextSetBit(0); var13 >= 0 && var12 < var11.size(); var13 = var10.nextSetBit(var13 + 1)) {
         byte[] var14 = (byte[])var11.get(var12++);
         int var8 = this.bylqppvrivjcegolaag(var13);
         if (this.bzmjafghqhyoewxwcdt(var8) && var14.length == 2048) {
            this.bkctflqpmnptkckehdv(var3, var4, var5, var8, Arrays.copyOf(var14, 2048), var6, var7);
         }
      }

      BitSet var17 = var9 ? var2.method_38604() : var2.method_38609();

      for (int var15 = var17.nextSetBit(0); var15 >= 0; var15 = var17.nextSetBit(var15 + 1)) {
         int var16 = this.bylqppvrivjcegolaag(var15);
         if (this.bzmjafghqhyoewxwcdt(var16)) {
            this.bkctflqpmnptkckehdv(var3, var4, var5, var16, bcdvtkhbrcfutlhnfvj, var6, var7);
         }
      }
   }

   private void bkctflqpmnptkckehdv(
      Map<Integer, byte[]> var1, int var2, int var3, int var4, byte[] var5, boolean var6, benumylyzzmtucdkghr.bkctflqpmnptkckehdv var7
   ) {
      byte[] var8 = (byte[])var1.get(var4);
      if (var6 && var8 != null && var7 != null && !bkctflqpmnptkckehdv(var8) && !bkctflqpmnptkckehdv(var5)) {
         this.bkctflqpmnptkckehdv(var8, var5, var2, var3, var4, var7);
      }

      var1.put(var4, var5);
   }

   private static boolean bkctflqpmnptkckehdv(byte[] var0) {
      if (var0 == bcdvtkhbrcfutlhnfvj) {
         return true;
      } else {
         for (byte var4 : var0) {
            if (var4 != 0) {
               return false;
            }
         }

         return true;
      }
   }

   private void bkctflqpmnptkckehdv(byte[] var1, byte[] var2, int var3, int var4, int var5, benumylyzzmtucdkghr.bkctflqpmnptkckehdv var6) {
      for (int var7 = 0; var7 < 2048; var7++) {
         int var8 = var1[var7] & 255;
         int var9 = var2[var7] & 255;
         int var10 = var8 ^ var9;
         if ((var10 & 15) != 0) {
            this.bkctflqpmnptkckehdv(var3, var4, var5, var7 << 1, var8 & 15, var9 & 15, var6);
         }

         if ((var10 & 240) != 0) {
            this.bkctflqpmnptkckehdv(var3, var4, var5, (var7 << 1) + 1, var8 >>> 4 & 15, var9 >>> 4 & 15, var6);
         }
      }
   }

   private void bkctflqpmnptkckehdv(int var1, int var2, int var3, int var4, int var5, int var6, benumylyzzmtucdkghr.bkctflqpmnptkckehdv var7) {
      int var8 = (var1 << 4) + (var4 & 15);
      int var9 = (var3 << 4) + (var4 >>> 8 & 15);
      int var10 = (var2 << 4) + (var4 >>> 4 & 15);
      if (var9 < 0) {
         int var11 = Math.max(var5, var6);
         if (var7.bovvydzdrudebdcifwj
            || !this.benumylyzzmtucdkghr(var8, var9, var10, var5, var6)
               && !this.bfxqezogxjgsojjjzvw(var8, var9, var10, var11)
               && !this.benumylyzzmtucdkghr(var8, var9, var10, var11)) {
            var7.bfxqezogxjgsojjjzvw(var8, var9, var10, var5, var6);
         }
      }
   }

   private boolean benumylyzzmtucdkghr(int var1, int var2, int var3, int var4) {
      if (var4 > 14) {
         return false;
      } else {
         class_638 var5 = class_310.method_1551().field_1687;
         if (var5 == null) {
            return false;
         } else {
            int var6 = 14 - var4;

            for (int var7 = var1 - var6 >> 4; var7 <= var1 + var6 >> 4; var7++) {
               for (int var8 = var2 - var6 >> 4; var8 <= var2 + var6 >> 4; var8++) {
                  for (int var9 = var3 - var6 >> 4; var9 <= var3 + var6 >> 4; var9++) {
                     for (int var13 : this.bkctflqpmnptkckehdv(var5, var7, var8, var9)) {
                        int var14 = var13 >>> 4;
                        int var15 = (var7 << 4) + (var14 & 15);
                        int var16 = (var8 << 4) + (var14 >>> 8);
                        int var17 = (var9 << 4) + (var14 >>> 4 & 15);
                        if (Math.abs(var15 - var1) + Math.abs(var16 - var2) + Math.abs(var17 - var3) <= (var13 & 15) - var4) {
                           return true;
                        }
                     }
                  }
               }
            }

            long var18 = class_156.method_658();
            ObjectIterator var19 = this.buolvyqctzmwfhigmfj.long2LongEntrySet().iterator();

            while (var19.hasNext()) {
               Entry var20 = (Entry)var19.next();
               long var22 = var20.getLongValue();
               long var21;
               if (var22 >>> 4 >= var18
                  && Math.abs(class_2338.method_10061(var21 = var20.getLongKey()) - var1)
                        + Math.abs(class_2338.method_10071(var21) - var2)
                        + Math.abs(class_2338.method_10083(var21) - var3)
                     <= (int)(var22 & 15L) - var4) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   private int[] bkctflqpmnptkckehdv(class_638 var1, int var2, int var3, int var4) {
      long var5 = class_4076.method_18685(var2, var3, var4);
      int[] var7 = (int[])this.bywufflmuwxxmkxldan.get(var5);
      if (var7 != null) {
         return var7;
      } else {
         int[] var8 = benumylyzzmtucdkghr(var1, var2, var3, var4);
         this.bywufflmuwxxmkxldan.put(var5, var8);
         return var8;
      }
   }

   private static int[] benumylyzzmtucdkghr(class_638 var0, int var1, int var2, int var3) {
      if (var2 >= var0.method_32891() && var2 <= var0.method_31597()) {
         class_2818 var4 = var0.method_2935().method_2857(var1, var3, class_2806.field_12803, false);
         if (var4 == null) {
            return bgfftyvbuowohvinvra;
         } else {
            class_2826 var5 = var4.method_38259(var4.method_31603(var2));
            if (!var5.method_38292() && var5.method_12265().method_19526(benumylyzzmtucdkghr::bvvjsfohvxmiundfxqx)) {
               IntArrayList var6 = new IntArrayList();

               for (int var7 = 0; var7 < 4096; var7++) {
                  class_2680 var8 = var5.method_12254(var7 & 15, var7 >>> 8, var7 >>> 4 & 15);
                  if (bvvjsfohvxmiundfxqx(var8)) {
                     var6.add(var7 << 4 | var8.method_26213());
                  }
               }

               return var6.isEmpty() ? bgfftyvbuowohvinvra : var6.toIntArray();
            } else {
               return bgfftyvbuowohvinvra;
            }
         }
      } else {
         return bgfftyvbuowohvinvra;
      }
   }

   private static boolean bvvjsfohvxmiundfxqx(class_2680 var0) {
      return var0.method_27852(class_2246.field_10336)
         || var0.method_27852(class_2246.field_10099)
         || var0.method_27852(class_2246.field_22092)
         || var0.method_27852(class_2246.field_22093)
         || var0.method_27852(class_2246.field_61902)
         || var0.method_27852(class_2246.field_61903)
         || class_5803.method_33618(var0);
   }

   private boolean benumylyzzmtucdkghr(int var1, int var2, int var3, int var4, int var5) {
      if (Math.max(var4, var5) > 5) {
         return false;
      } else {
         class_638 var6 = class_310.method_1551().field_1687;
         if (var6 != null && this.bfxqezogxjgsojjjzvw(var6, var1, var2, var3)) {
            for (int var7 = -5; var7 <= 5; var7++) {
               int var8 = 5 - Math.abs(var7);

               for (int var9 = -var8; var9 <= var8; var9++) {
                  int var10 = var8 - Math.abs(var9);

                  for (int var11 = -var10; var11 <= var10; var11++) {
                     if (bgwhwihbukxgcmfkmlw(var6.method_8320(this.bnxrmoqujmckcqrgirl.method_10103(var1 + var7, var2 + var9, var3 + var11)))) {
                        return true;
                     }
                  }
               }
            }

            return false;
         } else {
            return false;
         }
      }
   }

   private boolean bfxqezogxjgsojjjzvw(class_638 var1, int var2, int var3, int var4) {
      for (int var5 = var2 - 5 >> 4; var5 <= var2 + 5 >> 4; var5++) {
         for (int var6 = var3 - 5 >> 4; var6 <= var3 + 5 >> 4; var6++) {
            for (int var7 = var4 - 5 >> 4; var7 <= var4 + 5 >> 4; var7++) {
               long var8 = class_4076.method_18685(var5, var6, var7);
               if (this.blldqicsngeyxbuesvv.add(var8) && bvvjsfohvxmiundfxqx(var1, var5, var6, var7)) {
                  this.bwhbqelghtvtnujmslr.add(var8);
               }

               if (this.bwhbqelghtvtnujmslr.contains(var8)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static boolean bvvjsfohvxmiundfxqx(class_638 var0, int var1, int var2, int var3) {
      if (var2 >= var0.method_32891() && var2 <= var0.method_31597()) {
         class_2818 var4 = var0.method_2935().method_2857(var1, var3, class_2806.field_12803, false);
         if (var4 == null) {
            return false;
         } else {
            class_2826 var5 = var4.method_38259(var4.method_31603(var2));
            return !var5.method_38292() && var5.method_12265().method_19526(benumylyzzmtucdkghr::bgwhwihbukxgcmfkmlw);
         }
      } else {
         return false;
      }
   }

   private boolean bfxqezogxjgsojjjzvw(int var1, int var2, int var3, int var4) {
      if (var4 > 9) {
         return false;
      } else {
         class_638 var5 = class_310.method_1551().field_1687;
         if (var5 == null) {
            return false;
         } else {
            int var6 = 9 - var4;

            for (int var7 = var1 - var6 >> 4; var7 <= var1 + var6 >> 4; var7++) {
               for (int var8 = var2 - var6 >> 4; var8 <= var2 + var6 >> 4; var8++) {
                  for (int var9 = var3 - var6 >> 4; var9 <= var3 + var6 >> 4; var9++) {
                     for (long var13 : this.bsxubcxqdnuuobulofm(var5, var7, var8, var9)) {
                        int var15 = Math.abs(class_2338.method_10061(var13) - var1)
                           + Math.abs(class_2338.method_10071(var13) - var2)
                           + Math.abs(class_2338.method_10083(var13) - var3);
                        if (var15 <= var6) {
                           return true;
                        }
                     }
                  }
               }
            }

            return false;
         }
      }
   }

   private long[] bsxubcxqdnuuobulofm(class_638 var1, int var2, int var3, int var4) {
      long var5 = class_4076.method_18685(var2, var3, var4);
      long[] var7 = (long[])this.bhlcbfgogttisosgulq.get(var5);
      if (var7 != null) {
         return var7;
      } else {
         long[] var8 = this.bgwhwihbukxgcmfkmlw(var1, var2, var3, var4);
         this.bhlcbfgogttisosgulq.put(var5, var8);
         return var8;
      }
   }

   private long[] bgwhwihbukxgcmfkmlw(class_638 var1, int var2, int var3, int var4) {
      if (var3 >= var1.method_32891() && var3 <= var1.method_31597()) {
         class_2818 var5 = var1.method_2935().method_2857(var2, var4, class_2806.field_12803, false);
         if (var5 == null) {
            return bhcgnqpytprgglhttwa;
         } else {
            class_2826 var6 = var5.method_38259(var5.method_31603(var3));
            if (!var6.method_38292() && var6.method_12265().method_19526(benumylyzzmtucdkghr::bsxubcxqdnuuobulofm)) {
               LongArrayList var7 = new LongArrayList();

               for (int var8 = 0; var8 < 16; var8++) {
                  for (int var9 = 0; var9 < 16; var9++) {
                     for (int var10 = 0; var10 < 16; var10++) {
                        int var11;
                        int var12;
                        int var13;
                        if (bsxubcxqdnuuobulofm(var6.method_12254(var10, var8, var9))
                           && this.brtrqdjaojhkiehriqq(var1, var13 = (var2 << 4) + var10, var12 = (var3 << 4) + var8, var11 = (var4 << 4) + var9)) {
                           var7.add(class_2338.method_10064(var13, var12, var11));
                        }
                     }
                  }
               }

               return var7.isEmpty() ? bhcgnqpytprgglhttwa : var7.toLongArray();
            } else {
               return bhcgnqpytprgglhttwa;
            }
         }
      } else {
         return bhcgnqpytprgglhttwa;
      }
   }

   private boolean brtrqdjaojhkiehriqq(class_638 var1, int var2, int var3, int var4) {
      for (class_2350 var8 : class_2350.values()) {
         class_2680 var9 = var1.method_8320(
            this.bnxrmoqujmckcqrgirl.method_10103(var2 + var8.method_10148(), var3 + var8.method_10164(), var4 + var8.method_10165())
         );
         if (var9.method_26215() || !var9.method_26225()) {
            return true;
         }
      }

      return false;
   }

   private static boolean bsxubcxqdnuuobulofm(class_2680 var0) {
      return var0.method_27852(class_2246.field_10080) || var0.method_27852(class_2246.field_29030);
   }

   private static boolean bgwhwihbukxgcmfkmlw(class_2680 var0) {
      return var0.method_27852(class_2246.field_27161)
         || var0.method_27852(class_2246.field_27162)
         || var0.method_27852(class_2246.field_27163)
         || var0.method_27852(class_2246.field_27164)
         || var0.method_27852(class_2246.field_27160)
         || var0.method_27852(class_2246.field_27159);
   }

   private Map<Integer, byte[]> bdgfbgsckizzhdrrhrw() {
      HashMap var1 = new HashMap();

      for (int var2 = this.bqcfaccdiybvokrmmqz(); var2 <= this.bvidwzvsauziwhiqtoa(); var2++) {
         var1.put(var2, bcdvtkhbrcfutlhnfvj);
      }

      return var1;
   }

   private int bylqppvrivjcegolaag(int var1) {
      class_638 var2 = class_310.method_1551().field_1687;
      return var2 == null ? Integer.MIN_VALUE : var2.method_2935().method_12130().method_31929() + var1;
   }

   private int bqcfaccdiybvokrmmqz() {
      return class_310.method_1551().field_1687.method_32891();
   }

   private int bvidwzvsauziwhiqtoa() {
      return Math.min(class_310.method_1551().field_1687.method_31597(), class_4076.method_18675(-1));
   }

   private boolean bzmjafghqhyoewxwcdt(int var1) {
      return var1 >= this.bqcfaccdiybvokrmmqz() && var1 <= this.bvidwzvsauziwhiqtoa();
   }

   private void bnilqlqzshukplkmrwt() {
      bkctflqpmnptkckehdv(this.bklhalfijrbwsyykygq);
      bkctflqpmnptkckehdv(this.bovapexocuscfleywbb);
   }

   private static void bkctflqpmnptkckehdv(LinkedHashMap<Long, Map<Integer, byte[]>> var0) {
      while (var0.size() > 5000) {
         Iterator var1 = var0.keySet().iterator();
         var1.next();
         var1.remove();
      }
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.bklhalfijrbwsyykygq.clear();
      this.bovapexocuscfleywbb.clear();
      this.bieemftbmvlqfamqjkv.clear();
      this.bnklxchiuusglubicik.clear();
      this.bfinvegnpxcymchwdfe.clear();
      this.bxpfzznfdvoekkbyhhs.clear();
      this.bywufflmuwxxmkxldan.clear();
      this.buolvyqctzmwfhigmfj.clear();
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bobwzwehhhdsnmvhjhg();
   }

   @Environment(EnvType.CLIENT)
   private static final class bkctflqpmnptkckehdv {
      final boolean bovvydzdrudebdcifwj;
      int bjjgvjuycdfylyejgkz;
      int x;
      int y;
      int z;
      int bzcuxzbxrtqnqiaaxuy;
      int bwzefemdquyjiilvedr;

      bkctflqpmnptkckehdv(boolean var1) {
         this.bovvydzdrudebdcifwj = var1;
      }

      void bfxqezogxjgsojjjzvw(int var1, int var2, int var3, int var4, int var5) {
         if (this.bjjgvjuycdfylyejgkz == 0 || Math.abs(var5 - var4) > Math.abs(this.bwzefemdquyjiilvedr - this.bzcuxzbxrtqnqiaaxuy)) {
            this.x = var1;
            this.y = var2;
            this.z = var3;
            this.bzcuxzbxrtqnqiaaxuy = var4;
            this.bwzefemdquyjiilvedr = var5;
         }

         this.bjjgvjuycdfylyejgkz++;
      }
   }
}
