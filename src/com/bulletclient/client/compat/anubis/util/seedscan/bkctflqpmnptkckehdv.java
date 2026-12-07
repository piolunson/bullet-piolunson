package com.bulletclient.client.compat.anubis.util.seedscan;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.OptionalLong;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.LockSupport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2841;
import net.minecraft.class_310;
import net.minecraft.class_4543;
import net.minecraft.class_638;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv implements AutoCloseable {
   public static final int bjmgwnrgrvvagulcody = 8;
   public static final int bknqmrxenjkgpalwcxe = 250000;
   private static final int bkmaquslyuwiczwumra = 20;
   private static final int beumdmriyshdxgmwads = 40;
   private static final double bdxassyuchaozibnlhb = 0.5;
   private static final int bbhjpqlmpyjjdlbcxud = 10;
   private static final int bfvetngqcrixcpdfqqy = 20;
   private final long bfjjypwovlhhlhedsfa;
   private final Thread btscrllywmtuiyionwn;
   private volatile boolean bcfrhaceimsewmwuilb;
   private volatile boolean bueesckadbatsjeyhru;
   private final ConcurrentLinkedQueue<Object> bfvpiiyqivdlacirlnb = new ConcurrentLinkedQueue();
   private final ConcurrentLinkedQueue<Object> bhubcjtuikebiccmlwi = new ConcurrentLinkedQueue();
   private final Long2ObjectOpenHashMap<List<com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw>> bxdfvtivpaltiqrlwzt = new Long2ObjectOpenHashMap();
   private final Long2ObjectOpenHashMap<com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv> bvrrnaswuaqwpbhyjnj = new Long2ObjectOpenHashMap();
   private final LongOpenHashSet bxqjqstwyocacyxosdc = new LongOpenHashSet();
   private final LongArrayFIFOQueue buyiggqurhbqdviqcab = new LongArrayFIFOQueue();
   private final LongOpenHashSet btpfesuibqdfndjvtxi = new LongOpenHashSet();
   private final Long2LongOpenHashMap benhjrtzcdmrcxdtuoj = new Long2LongOpenHashMap();
   private final LongOpenHashSet bsgvsttdzverhfibtwh = new LongOpenHashSet();
   private final List<String> bpwqfydrhmhnudjwfqc = new ArrayList();
   private LongOpenHashSet bklnzpbmquwoprekcrs = new LongOpenHashSet();
   private int bvdujjggabhqfpgivik = Integer.MIN_VALUE;
   private int bythtudjsybtryelwud = Integer.MIN_VALUE;
   private int buwbsxxemxfxosttuap = -1;
   private boolean bcxenhiyqgffwafgfqy;
   private long bjylzbqsruucfhaacxb;
   private int bcqwvfntvcpxignxcct;
   private int bemjtldmpvkpmeawvjf;
   private int bqsixqripmlqbceyped;
   private boolean brdbbedebbljxrrvazc;
   private boolean boimabnjxbebikzdgsc;
   private boolean behqpwehkmydkxnrppf;
   private boolean borqdtoevdruvscsqcc;
   private boolean bivxhckfviugjioackl;
   private boolean bvyqlazrwgwlaklooaz;

   private bkctflqpmnptkckehdv(long var1) {
      this.bfjjypwovlhhlhedsfa = var1;
      this.btscrllywmtuiyionwn = new Thread(this::bkykmegfinelitlbczf, "Anubis Advanced Scanner");
      this.btscrllywmtuiyionwn.setDaemon(true);
      this.btscrllywmtuiyionwn.setPriority(2);
      this.btscrllywmtuiyionwn.start();
   }

   public static com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv bcifyccxyqvmcodcekh(long var0) {
      return new com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv(var0);
   }

   public long seed() {
      return this.bfjjypwovlhhlhedsfa;
   }

   public void close() {
      this.bcfrhaceimsewmwuilb = true;
      this.btscrllywmtuiyionwn.interrupt();
      LockSupport.unpark(this.btscrllywmtuiyionwn);
      this.bekojfbgwtaepmklxhk();
      this.bvrrnaswuaqwpbhyjnj.clear();
      this.bsgvsttdzverhfibtwh.clear();
      this.bpwqfydrhmhnudjwfqc.clear();
      this.bhubcjtuikebiccmlwi.clear();
   }

   public static boolean bgwhwihbukxgcmfkmlw(long var0, long var2) {
      return class_4543.method_27984(var0) == var2;
   }

   static OptionalLong bssjifcbliuubueddkh(class_638 var0) {
      try {
         Field var1 = null;

         for (Field var5 : class_4543.class.getDeclaredFields()) {
            if (var5.getType() == long.class && !Modifier.isStatic(var5.getModifiers())) {
               if (var1 != null) {
                  return OptionalLong.empty();
               }

               var1 = var5;
            }
         }

         if (var1 == null) {
            return OptionalLong.empty();
         } else {
            var1.setAccessible(true);
            return OptionalLong.of(var1.getLong(var0.method_22385()));
         }
      } catch (RuntimeException | ReflectiveOperationException var6) {
         return OptionalLong.empty();
      }
   }

   public List<String> bydgkcmyyijnvwtrcmc() {
      ArrayList var1 = new ArrayList(this.bpwqfydrhmhnudjwfqc);
      this.bpwqfydrhmhnudjwfqc.clear();
      return var1;
   }

   public List<com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv> bsxubcxqdnuuobulofm(class_638 var1, long var2) {
      this.bjylzbqsruucfhaacxb++;

      Object var4;
      while ((var4 = this.bhubcjtuikebiccmlwi.poll()) != null) {
         if (var4 instanceof bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv var5) {
            if (var5.clusters() == null) {
               this.bxdfvtivpaltiqrlwzt.remove(var5.chunk());
            } else {
               this.bxdfvtivpaltiqrlwzt.put(var5.chunk(), var5.clusters());
               this.bdluwaykotlusfilabl(var5.chunk());
            }
         } else if (var4 instanceof String var13) {
            this.bpwqfydrhmhnudjwfqc.add(var13);
         }
      }

      if (this.bueesckadbatsjeyhru) {
         this.bekojfbgwtaepmklxhk();
         return List.of();
      } else if (var1.method_31607() == -64 && var1.method_31605() == 384) {
         if (!this.brdbbedebbljxrrvazc) {
            this.brdbbedebbljxrrvazc = true;
            OptionalLong var14 = bssjifcbliuubueddkh(var1);
            if (var14.isPresent() && !bgwhwihbukxgcmfkmlw(this.bfjjypwovlhhlhedsfa, var14.getAsLong())) {
               this.bpwqfydrhmhnudjwfqc.add("Seed " + this.bfjjypwovlhhlhedsfa + " does not match this server. Check the seed.");
            }
         }

         class_310 var15 = class_310.method_1551();
         if (var15.field_1724 != null) {
            this.bkctflqpmnptkckehdv(var1, var15.field_1724.method_31476(), Math.min((Integer)var15.field_1690.method_42503().method_41753(), 8));
         }

         this.bgwhwihbukxgcmfkmlw(var1, var2);
         ArrayList var6 = new ArrayList();
         com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.benumylyzzmtucdkghr var7 = bhchzcpptyvoksmewkr(var1);
         int var8 = this.buyiggqurhbqdviqcab.size();

         while (var8-- > 0 && !this.buyiggqurhbqdviqcab.isEmpty() && System.nanoTime() < var2) {
            long var11 = this.buyiggqurhbqdviqcab.dequeueLong();
            this.btpfesuibqdfndjvtxi.remove(var11);
            if (this.benhjrtzcdmrcxdtuoj.containsKey(var11)) {
               if (this.benhjrtzcdmrcxdtuoj.get(var11) > this.bjylzbqsruucfhaacxb) {
                  this.bdluwaykotlusfilabl(var11);
                  continue;
               }

               this.benhjrtzcdmrcxdtuoj.remove(var11);
            }

            com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var9;
            List var10;
            if ((var10 = (List)this.bxdfvtivpaltiqrlwzt.get(var11)) != null
               && this.bklnzpbmquwoprekcrs.contains(var11)
               && (var9 = this.bkctflqpmnptkckehdv(var11, var10, var7)) != null) {
               this.bvrrnaswuaqwpbhyjnj.put(var11, var9);
               var6.add(var9);
            }
         }

         return var6;
      } else {
         if (!this.bivxhckfviugjioackl) {
            this.bivxhckfviugjioackl = true;
            this.bpwqfydrhmhnudjwfqc.add("Advanced Scanner only works with vanilla world height.");
         }

         return List.of();
      }
   }

   private com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      long var1,
      List<com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw> var3,
      com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.benumylyzzmtucdkghr var4
   ) {
      ArrayList var5 = new ArrayList(var3.size());

      for (com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw var7 : var3) {
         com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw var8 = com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(
            var7, var4, 1
         );
         var5.add(var8);
         this.bkctflqpmnptkckehdv(var8);
      }

      return this.borqdtoevdruvscsqcc
         ? new com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var1, 0, new long[0], List.of())
         : bkctflqpmnptkckehdv(
            var1, (com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv)this.bvrrnaswuaqwpbhyjnj.get(var1), var5
         );
   }

   static com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      long var0,
      com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var2,
      List<com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw> var3
   ) {
      HashMap var4 = new HashMap();
      if (var2 != null) {
         for (com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw var6 : var2.verdicts()) {
            if (var6.status() != com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.INCOMPLETE) {
               var4.put(bkctflqpmnptkckehdv(var6.owner(), var6.kind()), var6);
            }
         }
      }

      boolean var16 = false;
      ArrayList var17 = new ArrayList(var3.size());
      LongArrayList var7 = new LongArrayList();
      LongArrayList var8 = new LongArrayList();

      for (com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw var10 : var3) {
         if (var10.status() == com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.INCOMPLETE) {
            com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw var11 = (com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw)var4.get(
               bkctflqpmnptkckehdv(var10.owner(), var10.kind())
            );
            if (var11 != null) {
               var10 = var11;
            } else {
               var16 = true;
            }
         }

         var17.add(var10);
         if (var10.alert()) {
            var8.add(var10.changes()[0]);
            var7.addElements(var7.size(), var10.changes());
         }
      }

      if (var16 && var8.isEmpty()) {
         return null;
      } else {
         long[] var18 = var7.toLongArray();
         Arrays.sort(var18);
         int var19 = 0;

         for (long var14 : var18) {
            if (var19 == 0 || var18[var19 - 1] != var14) {
               var18[var19++] = var14;
            }
         }

         return new com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
            var0, var19, var8.toLongArray(), List.copyOf(var17)
         );
      }
   }

   static void bkctflqpmnptkckehdv(
      Long2ObjectOpenHashMap<com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv> var0, LongOpenHashSet var1
   ) {
      ObjectIterator var2 = var0.long2ObjectEntrySet().fastIterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         if (!var1.contains(var3.getLongKey())
            && !((com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv)var3.getValue()).flagged()) {
            var2.remove();
         }
      }
   }

   private static long bkctflqpmnptkckehdv(long var0, byte var2) {
      return var0 * 31L + var2;
   }

   public void bssjifcbliuubueddkh(class_2338 var1) {
      if (!this.bueesckadbatsjeyhru) {
         if (var1.method_10264() >= -17 && var1.method_10264() <= 64) {
            int var2 = var1.method_10263() >> 4;
            int var3 = var1.method_10260() >> 4;

            for (int var4 = -2; var4 <= 2; var4++) {
               for (int var5 = -2; var5 <= 2; var5++) {
                  long var6 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var2 + var4, var3 + var5);
                  if (this.bxdfvtivpaltiqrlwzt.containsKey(var6)) {
                     this.benhjrtzcdmrcxdtuoj.put(var6, this.bjylzbqsruucfhaacxb + 20L);
                     this.bdluwaykotlusfilabl(var6);
                  }
               }
            }
         }
      }
   }

   public void btewvctgzwuxdhjclwb(int var1, int var2) {
      if (!this.bueesckadbatsjeyhru) {
         this.bcxenhiyqgffwafgfqy = true;

         for (int var3 = -1; var3 <= 1; var3++) {
            for (int var4 = -1; var4 <= 1; var4++) {
               this.bdluwaykotlusfilabl(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1 + var3, var2 + var4));
            }
         }
      }
   }

   static boolean bdyoawrbljahdmcyqqi(int var0, int var1) {
      short var2 = 15625;
      return var0 >= -var2 && var0 < var2 && var1 >= -var2 && var1 < var2;
   }

   private void bdluwaykotlusfilabl(long var1) {
      if (this.btpfesuibqdfndjvtxi.add(var1)) {
         this.buyiggqurhbqdviqcab.enqueue(var1);
      }
   }

   private void bkctflqpmnptkckehdv(class_638 var1, class_1923 var2, int var3) {
      boolean var4 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var2) != this.bvdujjggabhqfpgivik
         || com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var2) != this.bythtudjsybtryelwud
         || var3 != this.buwbsxxemxfxosttuap;
      if (var4 || this.bcxenhiyqgffwafgfqy && this.bjylzbqsruucfhaacxb % 20L == 0L) {
         this.bcxenhiyqgffwafgfqy = false;
         this.bvdujjggabhqfpgivik = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var2);
         this.bythtudjsybtryelwud = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var2);
         this.buwbsxxemxfxosttuap = var3;
         LongOpenHashSet var6 = new LongOpenHashSet();

         for (int var7 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var2) - var3;
            var7 <= com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var2) + var3;
            var7++
         ) {
            for (int var8 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var2) - var3;
               var8 <= com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var2) + var3;
               var8++
            ) {
               if (bdyoawrbljahdmcyqqi(var7, var8) && var1.method_2935().method_21730(var7, var8) != null) {
                  var6.add(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var7, var8));
               }
            }
         }

         this.bklnzpbmquwoprekcrs = var6;
         this.bxdfvtivpaltiqrlwzt.keySet().retainAll(var6);
         bkctflqpmnptkckehdv(this.bvrrnaswuaqwpbhyjnj, var6);
         int var9 = var3 + 1 + 1 + 1;
         this.bxqjqstwyocacyxosdc
            .removeIf(
               var2x -> Math.max(
                     Math.abs(class_1923.method_8325(var2x) - com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var2)),
                     Math.abs(class_1923.method_8332(var2x) - com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var2))
                  )
                  > var9
            );
         this.bjbuqboszjjecjhwvtr(
            new com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(
               var6,
               com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var2),
               com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var2)
            )
         );
      }
   }

   private void bgwhwihbukxgcmfkmlw(class_638 var1, long var2) {
      if (this.buwbsxxemxfxosttuap >= 0) {
         int var4 = this.buwbsxxemxfxosttuap + 1 + 1 + 1;

         for (int var5 = 0; var5 <= var4; var5++) {
            if (System.nanoTime() >= var2) {
               return;
            }

            for (int var6 = this.bvdujjggabhqfpgivik - var5; var6 <= this.bvdujjggabhqfpgivik + var5; var6++) {
               for (int var7 = this.bythtudjsybtryelwud - var5; var7 <= this.bythtudjsybtryelwud + var5; var7++) {
                  class_2818 var8;
                  long var9;
                  if (Math.max(Math.abs(var6 - this.bvdujjggabhqfpgivik), Math.abs(var7 - this.bythtudjsybtryelwud)) == var5
                     && !this.bxqjqstwyocacyxosdc
                        .contains(var9 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var6, var7))
                     && (var8 = var1.method_2935().method_21730(var6, var7)) != null) {
                     class_2826[] var11 = var8.method_12006();
                     class_2841[] var12 = new class_2841[var11.length];

                     for (int var13 = 0; var13 < var11.length; var13++) {
                        if (var11[var13] != null && !var11[var13].method_38292()) {
                           var12[var13] = var11[var13].method_12265().method_39957();
                        }
                     }

                     this.bxqjqstwyocacyxosdc.add(var9);
                     this.bjbuqboszjjecjhwvtr(
                        new com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.benumylyzzmtucdkghr(var6, var7, var12)
                     );
                     if (System.nanoTime() >= var2) {
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private static com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.benumylyzzmtucdkghr bhchzcpptyvoksmewkr(final class_638 var0) {
      return new com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.benumylyzzmtucdkghr() {
         private int bqqnmzrozxrwzgjqsmi = Integer.MIN_VALUE;
         private int btgfreeculmphtltgme = Integer.MIN_VALUE;
         private class_2818 bjqslagtifwyjotvuez;

         @Override
         public class_2680 bssjifcbliuubueddkh(int var1, int var2, int var3) {
            int var4 = var1 >> 4;
            int var5 = var3 >> 4;
            if (var4 != this.bqqnmzrozxrwzgjqsmi || var5 != this.btgfreeculmphtltgme) {
               this.bqqnmzrozxrwzgjqsmi = var4;
               this.btgfreeculmphtltgme = var5;
               this.bjqslagtifwyjotvuez = var0.method_2935().method_21730(var4, var5);
            }

            if (this.bjqslagtifwyjotvuez == null) {
               return null;
            } else {
               int var6 = this.bjqslagtifwyjotvuez.method_31602(var2);
               return var6 >= 0 && var6 < this.bjqslagtifwyjotvuez.method_32890()
                  ? this.bjqslagtifwyjotvuez.method_38259(var6).method_12254(var1 & 15, var2 & 15, var3 & 15)
                  : class_2246.field_10243.method_9564();
            }
         }
      };
   }

   private void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw var1) {
      switch (var1.status()) {
         case CLEAN:
         case ALERT:
         case MISPREDICTED:
         case HIDDEN:
            if (this.bsgvsttdzverhfibtwh.add(bkctflqpmnptkckehdv(var1.owner(), var1.kind()))) {
               switch (var1.status()) {
                  case CLEAN:
                  case ALERT:
                     this.bcqwvfntvcpxignxcct++;
                     break;
                  case MISPREDICTED:
                     this.bemjtldmpvkpmeawvjf++;
                     break;
                  default:
                     this.bqsixqripmlqbceyped++;
               }

               int var2 = this.bcqwvfntvcpxignxcct + this.bemjtldmpvkpmeawvjf;
               if (!this.boimabnjxbebikzdgsc && var2 >= 40 && this.bemjtldmpvkpmeawvjf > 0.5 * var2) {
                  this.boimabnjxbebikzdgsc = true;
                  this.borqdtoevdruvscsqcc = true;
                  this.bpwqfydrhmhnudjwfqc.add("Ores do not match seed " + this.bfjjypwovlhhlhedsfa + ". Advanced alerts are off until you change the seed.");
               }

               if (!this.behqpwehkmydkxnrppf && this.bqsixqripmlqbceyped >= 10 && this.bqsixqripmlqbceyped > var2) {
                  this.behqpwehkmydkxnrppf = true;
                  this.bpwqfydrhmhnudjwfqc.add("This server hides ores with anti-xray. Advanced Scanner can't check them.");
               }

               return;
            }

            return;
      }
   }

   private void bjbuqboszjjecjhwvtr(Object var1) {
      if (!this.bueesckadbatsjeyhru && !this.bcfrhaceimsewmwuilb) {
         this.bfvpiiyqivdlacirlnb.add(var1);
         LockSupport.unpark(this.btscrllywmtuiyionwn);
      }
   }

   private void bekojfbgwtaepmklxhk() {
      this.bfvpiiyqivdlacirlnb.clear();
      if (!this.bvyqlazrwgwlaklooaz) {
         this.bvyqlazrwgwlaklooaz = true;
         this.bxdfvtivpaltiqrlwzt.clear();
         this.buyiggqurhbqdviqcab.clear();
         this.btpfesuibqdfndjvtxi.clear();
         this.benhjrtzcdmrcxdtuoj.clear();
         this.bxqjqstwyocacyxosdc.clear();
         this.bklnzpbmquwoprekcrs = new LongOpenHashSet();
      }
   }

   private void bkykmegfinelitlbczf() {
      bssjifcbliuubueddkh var1 = null;
      Throwable var2 = null;

      try {
         var1 = bssjifcbliuubueddkh.bdratrbhkavtflktchi(this.bfjjypwovlhhlhedsfa);
         this.bkctflqpmnptkckehdv(var1);
      } catch (Throwable var9) {
         var2 = var9;
      } finally {
         this.bueesckadbatsjeyhru = true;
         this.bfvpiiyqivdlacirlnb.clear();
         if (this.bcfrhaceimsewmwuilb) {
            this.bhubcjtuikebiccmlwi.clear();
         }
      }

      if (!this.bcfrhaceimsewmwuilb && var2 != null) {
         try {
            this.bhubcjtuikebiccmlwi.add((var1 == null ? "Advanced Scanner can't work out this world: " : "Advanced Scanner stopped: ") + var2);
         } catch (Throwable var8) {
         }
      }
   }

   private void bkctflqpmnptkckehdv(bssjifcbliuubueddkh var1) {
      bvgzgwrclrwtmyyzdmz var2 = new bvgzgwrclrwtmyyzdmz(var1);
      boolean var3 = false;

      while (!this.bcfrhaceimsewmwuilb) {
         Object var4;
         if ((var4 = this.bfvpiiyqivdlacirlnb.poll()) == null) {
            if (!this.bcfrhaceimsewmwuilb && !Thread.currentThread().isInterrupted()) {
               if (var2.bynbjgzgcihkvggelze()) {
                  LockSupport.parkNanos(50000000L);
                  continue;
               }

               bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv var7 = var2.bujndhomzbyysvfroeu();
               if (!this.bcfrhaceimsewmwuilb && !Thread.currentThread().isInterrupted()) {
                  if (var7 != null) {
                     this.bhubcjtuikebiccmlwi.add(var7);
                  }

                  if (!var3 && var2.bqphhqtohbryyowmcak() >= 20) {
                     var3 = true;
                     if (var2.bukivcxuiijvocurgwn() * 2 > var2.bqphhqtohbryyowmcak()) {
                        this.bhubcjtuikebiccmlwi.add("The terrain here does not match seed " + this.bfjjypwovlhhlhedsfa + ". Check the seed.");
                     }
                  }
                  continue;
               }

               return;
            }

            return;
         } else {
            if (this.bcfrhaceimsewmwuilb || Thread.currentThread().isInterrupted()) {
               return;
            }

            if (var4 instanceof com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw var5) {
               var2.bkctflqpmnptkckehdv(var5.chunks(), var5.x(), var5.z());
            } else if (var4 instanceof com.bulletclient.client.compat.anubis.util.seedscan.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var6) {
               var2.bkctflqpmnptkckehdv(bhchzcpptyvoksmewkr.benumylyzzmtucdkghr(var6.x(), var6.z(), var6.sections()));
            }
         }
      }
   }

   @Environment(EnvType.CLIENT)
   private record benumylyzzmtucdkghr(int x, int z, class_2841<class_2680>[] sections) {
   }

   @Environment(EnvType.CLIENT)
   private record bfxqezogxjgsojjjzvw(LongOpenHashSet chunks, int x, int z) {
   }

   @Environment(EnvType.CLIENT)
   public record bkctflqpmnptkckehdv(
      long chunk, int blocks, long[] anchors, List<com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw> verdicts
   ) {
      public boolean flagged() {
         return this.anchors.length > 0;
      }
   }
}
