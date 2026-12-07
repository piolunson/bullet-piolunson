package com.bulletclient.client.compat.anubis.util.seedscan;

import it.unimi.dsi.fastutil.bytes.ByteArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_7923;

@Environment(EnvType.CLIENT)
public final class benumylyzzmtucdkghr {
   public static final int bisrcdyydtfecrrakza = 0;
   public static final int bvyyjrlokecexgbztyk = 30;
   public static final double bgiybkufnkpdgcoywsi = 0.6;
   public static final int butxelaniwrroewiopa = 8;
   public static final int bicuvnzjrdhnzvjcguk = 3;
   public static final int bhqkhtqdaaanzxaicbm = 20000;
   public static final int bbpalnfdmkuslydtpyw = 16;
   public static final int btvfpyvooslsmushfkw = 32;
   public static final int bsiexmagmqtrzfnlnvs = 64;
   private static final Set<class_2248> bmlbdrsvdvdmhdjicob = bkctflqpmnptkckehdv(
      class_2246.field_27114,
      class_2246.field_29032,
      class_2246.field_27159,
      class_2246.field_27160,
      class_2246.field_28049,
      class_2246.field_28048,
      class_2246.field_28681,
      class_2246.field_28680,
      class_2246.field_28685,
      class_2246.field_10460,
      class_2246.field_37568,
      class_2246.field_37569,
      class_2246.field_37570,
      class_2246.field_28108,
      class_2246.field_37571,
      class_2246.field_10092,
      class_2246.field_10515,
      class_2246.field_22423
   );
   private static final Set<class_2248> bmvadpvbgghgpgzdghc = bkctflqpmnptkckehdv(
      class_2246.field_10418,
      class_2246.field_29219,
      class_2246.field_10212,
      class_2246.field_29027,
      class_2246.field_27120,
      class_2246.field_29221,
      class_2246.field_10571,
      class_2246.field_29026,
      class_2246.field_10080,
      class_2246.field_29030,
      class_2246.field_10090,
      class_2246.field_29028,
      class_2246.field_10442,
      class_2246.field_29029,
      class_2246.field_10013,
      class_2246.field_29220,
      class_2246.field_33508,
      class_2246.field_33509,
      class_2246.field_10277,
      class_2246.field_29224,
      class_2246.field_9989,
      class_2246.field_10540,
      class_2246.field_10034,
      class_2246.field_10443
   );
   private static final Map<class_2248, Boolean> boifjywrkvmcmwpnmhz = new ConcurrentHashMap();

   private benumylyzzmtucdkghr() {
   }

   public static List<com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw> bkctflqpmnptkckehdv(
      int var0, int var1, com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bsxubcxqdnuuobulofm var2
   ) {
      ArrayList var3 = new ArrayList();
      bdyoawrbljahdmcyqqi var4 = var2.band(var0, var1);
      if (var4 == null) {
         return var3;
      } else {
         com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var5 = new com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(
            var2
         );

         for (byte var9 : new byte[]{4, 5, 6, 8}) {
            int var10 = btewvctgzwuxdhjclwb.bvvjsfohvxmiundfxqx(var9);
            LongOpenHashSet var11 = new LongOpenHashSet();

            for (int var12 = 0; var12 <= 30; var12++) {
               for (int var13 = var1 << 4; var13 < (var1 << 4) + 16; var13++) {
                  for (int var14 = var0 << 4; var14 < (var0 << 4) + 16; var14++) {
                     com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw var15;
                     long var16;
                     if ((var4.bowcxqfcmiqxuqqpbbc(var14, var12, var13) & var10) != 0
                        && !var11.contains(var16 = class_2338.method_10064(var14, var12, var13))
                        && class_2338.method_10061((var15 = bkctflqpmnptkckehdv(var16, var9, var5, var11)).owner()) >> 4 == var0
                        && class_2338.method_10083(var15.owner()) >> 4 == var1) {
                        var3.add(var15);
                     }
                  }
               }
            }
         }

         return var3;
      }
   }

   private static com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      long var0, byte var2, com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var3, LongOpenHashSet var4
   ) {
      int var8 = btewvctgzwuxdhjclwb.bvvjsfohvxmiundfxqx(var2);
      LongArrayList var9 = new LongArrayList();
      LongOpenHashSet var10 = new LongOpenHashSet();
      LongArrayFIFOQueue var11 = new LongArrayFIFOQueue();
      var11.enqueue(var0);
      var10.add(var0);
      boolean var12 = false;
      boolean var13 = false;
      boolean var14 = false;
      long var15 = var0;

      while (!var11.isEmpty()) {
         long var17 = var11.dequeueLong();
         var9.add(var17);
         int var19 = class_2338.method_10071(var17);
         if (var19 >= 0 && var19 <= 30) {
            if (!var14 || brtrqdjaojhkiehriqq(var17, var15)) {
               var15 = var17;
            }

            var14 = true;
         }

         if (var9.size() > 20000) {
            var13 = true;
            break;
         }

         int var20 = class_2338.method_10061(var17);
         int var21 = class_2338.method_10071(var17);
         int var22 = class_2338.method_10083(var17);

         for (int var23 = -1; var23 <= 1; var23++) {
            for (int var24 = -1; var24 <= 1; var24++) {
               for (int var25 = -1; var25 <= 1; var25++) {
                  long var6;
                  int var26;
                  int var27;
                  int var28;
                  if ((var23 != 0 || var24 != 0 || var25 != 0)
                     && !var10.contains(var6 = class_2338.method_10064(var28 = var20 + var23, var27 = var21 + var24, var26 = var22 + var25))) {
                     if (!bdyoawrbljahdmcyqqi.bcbqlqxprgilaoyqcgq(var27)) {
                        var13 = true;
                     } else {
                        bdyoawrbljahdmcyqqi var5 = var3.bzkstwxwvmfnbzwwxya(var28, var26);
                        if (var5 == null) {
                           var12 = true;
                        } else if ((var5.bowcxqfcmiqxuqqpbbc(var28, var27, var26) & var8) != 0) {
                           var10.add(var6);
                           var11.enqueue(var6);
                        }
                     }
                  }
               }
            }
         }
      }

      var4.addAll(var10);
      long[] var34 = new long[0];
      if (var13) {
         return new com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw(
            var2,
            var15,
            com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.OUT_OF_BAND,
            var34,
            var34,
            var34,
            new byte[0]
         );
      } else if (var12) {
         return new com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw(
            var2,
            var15,
            com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.INCOMPLETE,
            var34,
            var34,
            var34,
            new byte[0]
         );
      } else {
         LongArrayList var18 = new LongArrayList();
         LongOpenHashSet var35 = new LongOpenHashSet();

         for (int var36 = 0; var36 < var9.size(); var36++) {
            long var38 = var9.getLong(var36);
            int var41 = class_2338.method_10061(var38);
            int var43 = class_2338.method_10071(var38);
            int var45 = class_2338.method_10083(var38);
            if (var43 >= 0 && var43 <= 30 && var3.bzkstwxwvmfnbzwwxya(var41, var45).btaomodwytqnozbssan(var41, var43, var45) == var2) {
               var18.add(var38);
            }

            for (int var47 = -1; var47 <= 1; var47++) {
               for (int var48 = -1; var48 <= 1; var48++) {
                  for (int var50 = -1; var50 <= 1; var50++) {
                     long var33 = class_2338.method_10064(var41 + var47, var43 + var48, var45 + var50);
                     if (!var10.contains(var33)) {
                        var35.add(var33);
                     }
                  }
               }
            }
         }

         long[] var37 = var35.toLongArray();
         ByteArrayList var39 = new ByteArrayList(var37.length);

         for (long var46 : var37) {
            int var49 = class_2338.method_10061(var46);
            int var51 = class_2338.method_10071(var46);
            int var29 = class_2338.method_10083(var46);
            int var30 = 0;
            bdyoawrbljahdmcyqqi var32 = var3.bzkstwxwvmfnbzwwxya(var49, var29);
            if (var32 != null && bdyoawrbljahdmcyqqi.bcbqlqxprgilaoyqcgq(var51)) {
               var30 = var32.bowcxqfcmiqxuqqpbbc(var49, var51, var29);
               byte var31 = var32.btaomodwytqnozbssan(var49, var51, var29);
               if (btewvctgzwuxdhjclwb.bfxqezogxjgsojjjzvw(var31)) {
                  var30 |= 16;
               }

               if (var31 == 3) {
                  var30 |= 64;
               }

               if (var51 >= 0 && var51 <= 30) {
                  var30 |= 32;
               }
            }

            var39.add((byte)var30);
         }

         return new com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw(
            var2, var15, null, var9.toLongArray(), var18.toLongArray(), var37, var39.toByteArray()
         );
      }
   }

   public static com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw var0,
      com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.benumylyzzmtucdkghr var1,
      int var2
   ) {
      byte var4 = var0.kind();
      long var5 = var0.owner();
      if (var0.unfinished() != null) {
         return bkctflqpmnptkckehdv(var0.unfinished(), var4, var5);
      } else {
         boolean var7 = false;

         for (long var11 : var0.cells()) {
            class_2680 var13 = var1.bssjifcbliuubueddkh(class_2338.method_10061(var11), class_2338.method_10071(var11), class_2338.method_10083(var11));
            if (var13 == null) {
               return bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.INCOMPLETE, var4, var5);
            }

            if (btktsyzjpevueiiqpxe(var13)) {
               return bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.OPEN, var4, var5);
            }

            var7 |= bgwhwihbukxgcmfkmlw(var13.method_26204());
         }

         long[] var25 = var0.shell();
         byte[] var26 = var0.shellFlags();
         int var27 = 0;

         for (int var28 = 0; var28 < var25.length; var28++) {
            class_2680 var12 = var1.bssjifcbliuubueddkh(
               class_2338.method_10061(var25[var28]), class_2338.method_10071(var25[var28]), class_2338.method_10083(var25[var28])
            );
            if (var12 == null) {
               return bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.INCOMPLETE, var4, var5);
            }

            if (btktsyzjpevueiiqpxe(var12)) {
               return bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.OPEN, var4, var5);
            }

            var7 |= bgwhwihbukxgcmfkmlw(var12.method_26204());
            if ((var26[var28] & 16) != 0) {
               var27++;
            }
         }

         if (var7) {
            return bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.STRUCTURE, var4, var5);
         } else if (var27 > 3) {
            return bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.TERRAIN, var4, var5);
         } else {
            class_2248 var29 = btewvctgzwuxdhjclwb.bsxubcxqdnuuobulofm(var4);
            int var30 = 0;
            int var31 = 0;
            int var14 = 0;
            LongArrayList var15 = new LongArrayList();
            LongArrayList var16 = new LongArrayList();

            for (long var20 : var0.judged()) {
               class_2248 var22 = var1.bssjifcbliuubueddkh(class_2338.method_10061(var20), class_2338.method_10071(var20), class_2338.method_10083(var20))
                  .method_26204();
               if (var22 == var29) {
                  var30++;
                  var31++;
               } else if (bmvadpvbgghgpgzdghc.contains(var22)) {
                  var14++;
               } else if (!bmlbdrsvdvdmhdjicob.contains(var22)) {
                  var30++;
                  var15.add(var20);
               }
            }

            for (int var32 = 0; var32 < var25.length; var32++) {
               if ((var26[var32] & 32) != 0 && (var26[var32] & 16) == 0) {
                  int var37 = class_2338.method_10061(var25[var32]);
                  int var34;
                  int var36;
                  class_2680 var21 = var1.bssjifcbliuubueddkh(
                     var37, var36 = class_2338.method_10071(var25[var32]), var34 = class_2338.method_10083(var25[var32])
                  );
                  byte var38 = btewvctgzwuxdhjclwb.bhxqotgssmnhsolyerz(var21);
                  int var23 = btewvctgzwuxdhjclwb.bvvjsfohvxmiundfxqx(var38);
                  if (var23 != 0) {
                     if ((var26[var32] & var23) == 0 && (var38 != 8 || !bkctflqpmnptkckehdv(var1, var37, var36, var34))) {
                        var16.add(var25[var32]);
                     }
                  } else if ((var26[var32] & 64) != 0
                     && var38 != 3
                     && !bmvadpvbgghgpgzdghc.contains(var21.method_26204())
                     && !bmlbdrsvdvdmhdjicob.contains(var21.method_26204())
                     && !bkctflqpmnptkckehdv(var1, var37, var36, var34)) {
                     var16.add(var25[var32]);
                  }
               }
            }

            if (var30 + var14 > 0 && var14 * 10 > (var30 + var14) * 3) {
               return bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.HIDDEN, var4, var5);
            } else if (var30 < 8) {
               return bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.TOO_FEW, var4, var5);
            } else if (var31 < 0.6 * var30) {
               return bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.MISPREDICTED, var4, var5);
            } else {
               long[] var33 = new long[var15.size() + var16.size()];

               for (int var3 = 0; var3 < var15.size(); var3++) {
                  var33[var3] = var15.getLong(var3);
               }

               for (int var24 = 0; var24 < var16.size(); var24++) {
                  var33[var15.size() + var24] = var16.getLong(var24);
               }

               com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx var35 = var33.length >= Math.max(1, var2)
                  ? com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.ALERT
                  : com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.CLEAN;
               return new com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw(var35, var4, var5, var33);
            }
         }
      }
   }

   private static com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx var0, byte var1, long var2
   ) {
      return new com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw(var0, var1, var2, new long[0]);
   }

   public static boolean btktsyzjpevueiiqpxe(class_2680 var0) {
      return var0.method_26215() || !var0.method_26227().method_15769();
   }

   private static boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.benumylyzzmtucdkghr var0, int var1, int var2, int var3
   ) {
      for (int var4 = -1; var4 <= 1; var4++) {
         for (int var5 = -1; var5 <= 1; var5++) {
            for (int var6 = -1; var6 <= 1; var6++) {
               class_2680 var7 = var0.bssjifcbliuubueddkh(var1 + var4, var2 + var5, var3 + var6);
               if (var7 == null || btktsyzjpevueiiqpxe(var7)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static boolean brtrqdjaojhkiehriqq(long var0, long var2) {
      if (class_2338.method_10071(var0) != class_2338.method_10071(var2)) {
         return class_2338.method_10071(var0) < class_2338.method_10071(var2);
      } else {
         return class_2338.method_10083(var0) != class_2338.method_10083(var2)
            ? class_2338.method_10083(var0) < class_2338.method_10083(var2)
            : class_2338.method_10061(var0) < class_2338.method_10061(var2);
      }
   }

   static boolean bgwhwihbukxgcmfkmlw(class_2248 var0) {
      Boolean var1 = (Boolean)boifjywrkvmcmwpnmhz.get(var0);
      return var1 != null
         ? var1
         : (Boolean)boifjywrkvmcmwpnmhz.computeIfAbsent(var0, com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr::brtrqdjaojhkiehriqq);
   }

   private static boolean brtrqdjaojhkiehriqq(class_2248 var0) {
      if (var0 != class_2246.field_10166
         && var0 != class_2246.field_10260
         && var0 != class_2246.field_47336
         && var0 != class_2246.field_48851
         && var0 != class_2246.field_10398
         && var0 != class_2246.field_38420
         && var0 != class_2246.field_10174) {
         String var1 = class_7923.field_41175.method_10221(var0).method_12832();
         return var1.contains("stone_brick")
            || var1.contains("tuff") && !var1.equals("tuff")
            || var1.contains("copper") && !var1.contains("ore") && !var1.equals("raw_copper_block")
            || var1.startsWith("deepslate_brick")
            || var1.startsWith("deepslate_tile")
            || var1.startsWith("cracked_deepslate")
            || var1.startsWith("polished_deepslate")
            || var1.equals("chiseled_deepslate")
            || var1.startsWith("suspicious_")
            || var1.contains("prismarine")
            || var1.endsWith("sponge")
            || var1.contains("terracotta")
            || var1.startsWith("mud_brick");
      } else {
         return true;
      }
   }

   private static Set<class_2248> bkctflqpmnptkckehdv(class_2248... var0) {
      Set var1 = Collections.newSetFromMap(new IdentityHashMap());
      Collections.addAll(var1, var0);
      return var1;
   }

   @Environment(EnvType.CLIENT)
   public interface benumylyzzmtucdkghr {
      class_2680 bssjifcbliuubueddkh(int var1, int var2, int var3);
   }

   @Environment(EnvType.CLIENT)
   public record bfxqezogxjgsojjjzvw(
      byte kind,
      long owner,
      com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx unfinished,
      long[] cells,
      long[] judged,
      long[] shell,
      byte[] shellFlags
   ) {
   }

   @Environment(EnvType.CLIENT)
   public record bgwhwihbukxgcmfkmlw(
      com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx status, byte kind, long owner, long[] changes
   ) {
      public boolean alert() {
         return this.status == com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.ALERT;
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class bkctflqpmnptkckehdv implements com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bsxubcxqdnuuobulofm {
      private final com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bsxubcxqdnuuobulofm bqdiyzhqitnilyfeypb;
      private int bqqnmzrozxrwzgjqsmi = Integer.MIN_VALUE;
      private int btgfreeculmphtltgme = Integer.MIN_VALUE;
      private bdyoawrbljahdmcyqqi bntkewjjgmdpjwbdtsz;

      bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.seedscan.benumylyzzmtucdkghr.bsxubcxqdnuuobulofm var1) {
         this.bqdiyzhqitnilyfeypb = var1;
      }

      bdyoawrbljahdmcyqqi bzkstwxwvmfnbzwwxya(int var1, int var2) {
         return this.band(var1 >> 4, var2 >> 4);
      }

      @Override
      public bdyoawrbljahdmcyqqi band(int var1, int var2) {
         if (var1 != this.bqqnmzrozxrwzgjqsmi || var2 != this.btgfreeculmphtltgme) {
            this.bqqnmzrozxrwzgjqsmi = var1;
            this.btgfreeculmphtltgme = var2;
            this.bntkewjjgmdpjwbdtsz = this.bqdiyzhqitnilyfeypb.band(var1, var2);
         }

         return this.bntkewjjgmdpjwbdtsz;
      }
   }

   @Environment(EnvType.CLIENT)
   public interface bsxubcxqdnuuobulofm {
      bdyoawrbljahdmcyqqi band(int var1, int var2);
   }

   @Environment(EnvType.CLIENT)
   public static enum bvvjsfohvxmiundfxqx {
      ALERT,
      CLEAN,
      OPEN,
      STRUCTURE,
      TERRAIN,
      MISPREDICTED,
      HIDDEN,
      TOO_FEW,
      INCOMPLETE,
      OUT_OF_BAND;
   }
}
