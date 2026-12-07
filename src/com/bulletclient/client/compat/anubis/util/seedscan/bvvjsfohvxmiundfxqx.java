package com.bulletclient.client.compat.anubis.util.seedscan;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2338;

@Environment(EnvType.CLIENT)
public final class bvvjsfohvxmiundfxqx {
   public static final int bezifswryfxacvljtaa = 3;
   private final Map<bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv, int[]> bixqkekkgaznsufkfkp = new HashMap();
   private final Long2ObjectOpenHashMap<Map<bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv, int[]>> bckbetqutqhjxdhppty = new Long2ObjectOpenHashMap();

   public int bqvfnbleutdmpguxhqn(long var1, long var3) {
      if (var1 == var3) {
         return 0;
      } else {
         int[] var6 = (int[])this.bixqkekkgaznsufkfkp.get(bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv.of(var1, var3));
         if (var6 == null) {
            return 0;
         } else {
            boolean var5 = var1 < var3;
            if (var6[0] >= 3 && var6[1] == 0) {
               return var5 ? 1 : -1;
            } else if (var6[1] >= 3 && var6[0] == 0) {
               return var5 ? -1 : 1;
            } else {
               return 0;
            }
         }
      }
   }

   public boolean bvgzgwrclrwtmyyzdmz(long var1, long var3) {
      return this.bqvfnbleutdmpguxhqn(var1, var3) > 0;
   }

   public Set<long[]> bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw var1,
      Long2ObjectMap<com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw> var2,
      bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw var3,
      bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr var4
   ) {
      long var5 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1.bsvsyyeetutftdxwhna, var1.bthtawwatzunohjcboz);
      HashMap var7 = new HashMap();

      for (int var8 = 0; var8 < var1.size(); var8++) {
         long var10 = var1.bpskbznkvmhcbkdfnsl(var8);
         byte var12 = bkctflqpmnptkckehdv(var1, var8);
         if (var12 >= 0) {
            int var13 = class_2338.method_10061(var10);
            int var14 = class_2338.method_10071(var10);
            int var15 = class_2338.method_10083(var10);
            byte var16 = -1;
            long var17 = 0L;
            boolean var19 = true;
            boolean var20 = false;

            for (int var21 = -1; var21 <= 1 && var19; var21++) {
               for (int var22 = -1; var22 <= 1 && var19; var22++) {
                  long var24 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv((var13 >> 4) + var21, (var15 >> 4) + var22);
                  com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw var26 = (com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw)var2.get(
                     var24
                  );
                  if (var26 != null) {
                     for (com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var28 : var26.bjqqeimdrhocnvjgysu()) {
                        if (var28.contains(var13, var14, var15)) {
                           var19 = false;
                        }
                     }

                     int var23;
                     if (var24 != var5 && (var23 = var26.borvalxlozrjhuuxjgq(var10)) >= 0) {
                        if (var20) {
                           var19 = false;
                        } else {
                           var20 = true;
                           var16 = bkctflqpmnptkckehdv(var26, var23);
                           var17 = var24;
                           if (var16 < 0) {
                              var19 = false;
                           }
                        }
                     }
                  }
               }
            }

            btktsyzjpevueiiqpxe var9;
            if (var19
               && var20
               && var16 != var12
               && var17 >= var5
               && (var9 = var3.terrain(var13 >> 4, var15 >> 4)) != null
               && btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(var9.kind(var13, var14, var15))) {
               byte var37 = var4.kind(var13, var14, var15);
               int[] var38 = (int[])var7.computeIfAbsent(bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv.of(var5, var17), var0 -> new int[2]);
               if (var37 == var12) {
                  var38[0]++;
               } else if (var37 == var16) {
                  var38[1]++;
               }
            }
         }
      }

      HashSet var29 = new HashSet(var7.keySet());
      Map var30 = (Map)this.bckbetqutqhjxdhppty.put(var5, var7);
      if (var30 != null) {
         var29.addAll(var30.keySet());
      }

      HashSet var31 = new HashSet();

      for (bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var32 : var29) {
         int var33 = this.bqvfnbleutdmpguxhqn(var32.first(), var32.second());
         int[] var34 = (int[])this.bixqkekkgaznsufkfkp.computeIfAbsent(var32, var0 -> new int[2]);
         int[] var35 = var30 == null ? null : (int[])var30.get(var32);
         int[] var36 = (int[])var7.get(var32);
         if (var35 != null) {
            var34[0] -= var35[0];
            var34[1] -= var35[1];
         }

         if (var36 != null) {
            var34[0] += var36[0];
            var34[1] += var36[1];
         }

         if (var34[0] == 0 && var34[1] == 0) {
            this.bixqkekkgaznsufkfkp.remove(var32);
         }

         if (this.bqvfnbleutdmpguxhqn(var32.first(), var32.second()) != var33) {
            var31.add(new long[]{var32.first(), var32.second()});
         }
      }

      return var31;
   }

   static long bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw var0) {
      long var1 = 1125899906842597L;

      for (int var3 = 0; var3 < var0.size(); var3++) {
         byte var4 = bkctflqpmnptkckehdv(var0, var3);
         if (var4 >= 0) {
            var1 = 31L * var1 + var0.bpskbznkvmhcbkdfnsl(var3);
            var1 = 31L * var1 + var4;
         }
      }

      return 31L * var1 + var0.bjqqeimdrhocnvjgysu().hashCode();
   }

   private static byte bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw var0, int var1) {
      byte var2 = -1;

      for (int var3 = 0; var3 < var0.bkqwgsrictoqtiazwbn(var1); var3++) {
         short var4 = var0.bhxqotgssmnhsolyerz(var1, var3);
         byte var5 = com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var4);
         if (com.bulletclient.client.compat.anubis.util.seedscan.bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr(var4)
            || !btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(var5)) {
            return -1;
         }

         var2 = var5;
      }

      return var2;
   }

   @Environment(EnvType.CLIENT)
   public interface benumylyzzmtucdkghr {
      byte kind(int var1, int var2, int var3);
   }

   @Environment(EnvType.CLIENT)
   public interface bfxqezogxjgsojjjzvw {
      btktsyzjpevueiiqpxe terrain(int var1, int var2);
   }

   @Environment(EnvType.CLIENT)
   private record bkctflqpmnptkckehdv(long first, long second) {
      static bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv of(long var0, long var2) {
         return var0 < var2 ? new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var0, var2) : new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var2, var0);
      }
   }
}
