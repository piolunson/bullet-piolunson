package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import com.bulletclient.client.mixin.AnubisOrderDialogScreenAccessor;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_11407;
import net.minecraft.class_11473;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2645;
import net.minecraft.class_2649;
import net.minecraft.class_2653;
import net.minecraft.class_310;
import net.minecraft.class_3944;
import net.minecraft.class_9834;
import net.minecraft.class_9835;

public final class bhchzcpptyvoksmewkr {
   private static final int bdrblnozuqiwctakpwm = 8;
   private static final int bqkikojboqlzerjlvfe = 512;
   private static final Map<Integer, bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw> bwhsbkrnhljcyroyqlx = new LinkedHashMap();
   private static Object brtrqdjaojhkiehriqq;
   private static Object bqvfnbleutdmpguxhqn;
   private static Object bvgzgwrclrwtmyyzdmz;
   private static long bplvcsrhljnbrdcrqen;
   private static long bhchzcpptyvoksmewkr;
   private static volatile bhchzcpptyvoksmewkr.benumylyzzmtucdkghr bltzrybhfvlklhmxcqg;
   private static Object bjwwbevxigxfpogrjnv;
   private static Object basqxdqdlvrszfjmgxh;
   private static long bdraggquazcrhanxrbg;

   private bhchzcpptyvoksmewkr() {
   }

   private static boolean bdyoawrbljahdmcyqqi(Object var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.method_18854()
         && var1.field_1724 != null
         && var1.field_1687 != null
         && var1.method_1562() != null
         && (var0 == null || var0 == var1.method_1562())) {
         if (brtrqdjaojhkiehriqq != var1.field_1724 || bqvfnbleutdmpguxhqn != var1.field_1687 || bvgzgwrclrwtmyyzdmz != var1.method_1562()) {
            btewvctgzwuxdhjclwb();
            brtrqdjaojhkiehriqq = var1.field_1724;
            bqvfnbleutdmpguxhqn = var1.field_1687;
            bvgzgwrclrwtmyyzdmz = var1.method_1562();
         }

         if (bltzrybhfvlklhmxcqg != null && !bltzrybhfvlklhmxcqg.bescfdgktljbzbmboxm.blnkycjhotsdbmeggss()) {
            bltzrybhfvlklhmxcqg = null;
         }

         return true;
      } else {
         return false;
      }
   }

   private static bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw bobwzwehhhdsnmvhjhg(int var0) {
      if (!bwhsbkrnhljcyroyqlx.containsKey(var0) && bwhsbkrnhljcyroyqlx.size() >= 8) {
         bwhsbkrnhljcyroyqlx.remove(bwhsbkrnhljcyroyqlx.keySet().iterator().next());
      }

      return (bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw)bwhsbkrnhljcyroyqlx.computeIfAbsent(var0, var0x -> new bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw());
   }

   public static bhchzcpptyvoksmewkr.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0,
      class_1703 var1,
      int var2,
      int var3,
      com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv var4
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.ITEM);
   }

   public static bhchzcpptyvoksmewkr.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0,
      class_1703 var1,
      int var2,
      int var3,
      com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv var4,
      bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv var5
   ) {
      if (bdyoawrbljahdmcyqqi(null)
         && var0 != null
         && var0.blnkycjhotsdbmeggss()
         && bssjifcbliuubueddkh.bjvqnojiszkxaonlyjy() == var0
         && var1 != null
         && var1 == class_310.method_1551().field_1724.field_7512
         && var2 >= 0
         && var2 < Math.min(512, var1.field_7761.size())
         && bltzrybhfvlklhmxcqg == null) {
         if (var5 != null
            && (
               var5 == bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.ITEM
                  || var4 == com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP
                     && var1 != class_310.method_1551().field_1724.field_7498
                     && !(((class_1735)var1.field_7761.get(var2)).field_7871 instanceof class_1661)
            )) {
            bltzrybhfvlklhmxcqg = new bhchzcpptyvoksmewkr.benumylyzzmtucdkghr(var0, var1, var2, var3, var4, var5);
            bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var6 = bobwzwehhhdsnmvhjhg(var1.field_7763);
            var6.bescfdgktljbzbmboxm = var0;
            var6.bqlttxhqjtwnftkyqsx = var1;
            var6.blnkycjhotsdbmeggss = brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz();
            return bltzrybhfvlklhmxcqg;
         } else {
            throw new IllegalArgumentException("Page receipt requires a custom menu button");
         }
      } else {
         throw new IllegalStateException("Inventory action is not admitted");
      }
   }

   public static boolean bkctflqpmnptkckehdv(bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var0) {
      if (var0 == null
         || !bdyoawrbljahdmcyqqi(var0.bekhfizzszzowbgsven)
         || var0.bqobixepechtghxyufu != bhchzcpptyvoksmewkr
         || var0.bkgwuqebbzuwlhwckma != brtrqdjaojhkiehriqq
         || var0.bpvipqeywyzezvkpfch != bqvfnbleutdmpguxhqn
         || !var0.bescfdgktljbzbmboxm.blnkycjhotsdbmeggss()
         || var0.bgdpelifmklerlxwklf != brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz()) {
         return false;
      } else if (var0.bejuzdmlwjowysmpdrs) {
         return true;
      } else if (bltzrybhfvlklhmxcqg != var0) {
         return false;
      } else {
         class_310 var1 = class_310.method_1551();
         if (var0.bfyoefwtzwryvbrwncu != bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.ITEM
            && bdraggquazcrhanxrbg > var0.bdnwnysefysqdbujakw
            && basqxdqdlvrszfjmgxh == var1.field_1755
            && var1.field_1755 != var0.bdufqhzjbgjxpbgukyb
            && var1.field_1755 instanceof class_11473 var2
            && ((AnubisOrderDialogScreenAccessor)var2).anubis$dialog() == bjwwbevxigxfpogrjnv) {
            return benumylyzzmtucdkghr(var0);
         } else {
            bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var13 = (bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw)bwhsbkrnhljcyroyqlx.get(
               var1.field_1724.field_7512.field_7763
            );
            if (var0.bfyoefwtzwryvbrwncu != bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.ITEM
               && var13 != null
               && var1.field_1724.field_7512 != var0.bqlttxhqjtwnftkyqsx
               && var13.bsmtgtulcwfvyfyzmlv > var0.bdnwnysefysqdbujakw
               && var13.bmzoigbiecumonpxmfm > var0.bdnwnysefysqdbujakw) {
               return benumylyzzmtucdkghr(var0);
            } else {
               bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var14 = (bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw)bwhsbkrnhljcyroyqlx.get(var0.bmokwetlxfskrvcwkdm);
               if (var14 == null) {
                  return false;
               } else if (var0.bfyoefwtzwryvbrwncu == bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.ITEM && var14.bqlttxhqjtwnftkyqsx != var0.bqlttxhqjtwnftkyqsx) {
                  return false;
               } else {
                  if (var14.bmzoigbiecumonpxmfm > var0.bdnwnysefysqdbujakw
                     && var0.bfyoefwtzwryvbrwncu == bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.PAGE
                     && var0.btdhuxcmuxpnhrtwtix == com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP) {
                     boolean var4 = !benumylyzzmtucdkghr(var14.bwggljqxrjtwdzgzmrt, var0.bwggljqxrjtwdzgzmrt);

                     for (int var5 = 0; !var4 && var5 < var0.bwroodqggneqnkygagq.size(); var5++) {
                        var4 = !benumylyzzmtucdkghr(
                           (class_1799)var0.bwroodqggneqnkygagq.get(var5), (class_1799)var14.bwtxdlnjqpwawhegmmd.getOrDefault(var5, class_1799.field_8037)
                        );
                     }

                     if (var4) {
                        return benumylyzzmtucdkghr(var0);
                     }
                  }

                  if (var0.bfyoefwtzwryvbrwncu != bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.ITEM
                     && var14.bvstnjxpbfdssgkdfnp > var0.bdnwnysefysqdbujakw
                     && var1.field_1724.field_7512.field_7763 != var0.bmokwetlxfskrvcwkdm) {
                     return benumylyzzmtucdkghr(var0);
                  } else if ((Long)var14.buwpkpwkomhfqyhgzns.getOrDefault(var0.bbmhjtpwzmcvrguvfwy, 0L) <= var0.bdnwnysefysqdbujakw) {
                     return false;
                  } else {
                     class_1799 var15 = (class_1799)var0.bwroodqggneqnkygagq.get(var0.bbmhjtpwzmcvrguvfwy);
                     class_1799 var16 = (class_1799)var14.bwtxdlnjqpwawhegmmd.getOrDefault(var0.bbmhjtpwzmcvrguvfwy, class_1799.field_8037);
                     if (var0.btdhuxcmuxpnhrtwtix == com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.THROW) {
                        return bkctflqpmnptkckehdv(var16, var15) < var15.method_7947() && benumylyzzmtucdkghr(var0);
                     } else if (var0.btdhuxcmuxpnhrtwtix == com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.QUICK_MOVE) {
                        int var17 = var15.method_7947() - bkctflqpmnptkckehdv(var16, var15);
                        int var18 = 0;
                        if (!var15.method_7960() && var17 > 0) {
                           for (Entry var9 : var14.bwtxdlnjqpwawhegmmd.entrySet()) {
                              int var10 = (Integer)var9.getKey();
                              if (var10 != var0.bbmhjtpwzmcvrguvfwy
                                 && var10 >= 0
                                 && var10 < var0.bwroodqggneqnkygagq.size()
                                 && (Long)var14.buwpkpwkomhfqyhgzns.getOrDefault(var10, 0L) > var0.bdnwnysefysqdbujakw) {
                                 class_1799 var11 = (class_1799)var0.bwroodqggneqnkygagq.get(var10);
                                 class_1799 var12 = (class_1799)var9.getValue();
                                 if (class_1799.method_31577(var15, var12)) {
                                    var18 += Math.max(0, var12.method_7947() - bkctflqpmnptkckehdv(var11, var15));
                                 }
                              }
                           }

                           return var18 >= var17 && benumylyzzmtucdkghr(var0);
                        } else {
                           return false;
                        }
                     } else if (var0.btdhuxcmuxpnhrtwtix == com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.SWAP) {
                        return var0.btxzuiqqmmlveplkuvt >= 0
                           && var0.btxzuiqqmmlveplkuvt < var0.bwroodqggneqnkygagq.size()
                           && (Long)var14.buwpkpwkomhfqyhgzns.getOrDefault(var0.btxzuiqqmmlveplkuvt, 0L) > var0.bdnwnysefysqdbujakw
                           && benumylyzzmtucdkghr(var16, (class_1799)var0.bwroodqggneqnkygagq.get(var0.btxzuiqqmmlveplkuvt))
                           && benumylyzzmtucdkghr((class_1799)var14.bwtxdlnjqpwawhegmmd.getOrDefault(var0.btxzuiqqmmlveplkuvt, class_1799.field_8037), var15)
                           && benumylyzzmtucdkghr(var0);
                     } else if (var0.btdhuxcmuxpnhrtwtix == com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv.PICKUP) {
                        boolean var6 = var0.bwggljqxrjtwdzgzmrt.method_7960() && var1.field_1724.field_7512.method_34255().method_7960();
                        boolean var7 = !benumylyzzmtucdkghr(var16, var15)
                           || var14.bcfzomvgwsgotwxspjc > var0.bdnwnysefysqdbujakw && !benumylyzzmtucdkghr(var14.bwggljqxrjtwdzgzmrt, var0.bwggljqxrjtwdzgzmrt);
                        return var7 && (var14.bcfzomvgwsgotwxspjc > var0.bdnwnysefysqdbujakw || var6) && benumylyzzmtucdkghr(var0);
                     } else {
                        return var14.bcfzomvgwsgotwxspjc > var0.bdnwnysefysqdbujakw
                           && !benumylyzzmtucdkghr(var14.bwggljqxrjtwdzgzmrt, var0.bwggljqxrjtwdzgzmrt)
                           && benumylyzzmtucdkghr(var0);
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean benumylyzzmtucdkghr(bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var0) {
      var0.bejuzdmlwjowysmpdrs = true;
      return true;
   }

   private static int bkctflqpmnptkckehdv(class_1799 var0, class_1799 var1) {
      return !var0.method_7960() && class_1799.method_31577(var0, var1) ? var0.method_7947() : 0;
   }

   private static boolean benumylyzzmtucdkghr(class_1799 var0, class_1799 var1) {
      return var0.method_7960() && var1.method_7960()
         || !var0.method_7960() && !var1.method_7960() && var0.method_7947() == var1.method_7947() && class_1799.method_31577(var0, var1);
   }

   public static void bfxqezogxjgsojjjzvw(bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var0) {
      if (bltzrybhfvlklhmxcqg == var0) {
         bltzrybhfvlklhmxcqg = null;
      }
   }

   public static void bgwhwihbukxgcmfkmlw(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0) {
      if (bltzrybhfvlklhmxcqg != null && bltzrybhfvlklhmxcqg.bescfdgktljbzbmboxm == var0) {
         bltzrybhfvlklhmxcqg = null;
      }
   }

   public static boolean brtrqdjaojhkiehriqq(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0) {
      return !bdyoawrbljahdmcyqqi(null) ? false : bltzrybhfvlklhmxcqg != null && bltzrybhfvlklhmxcqg.bescfdgktljbzbmboxm != var0;
   }

   public static boolean bobizisocmaoizclpec() {
      return bltzrybhfvlklhmxcqg != null;
   }

   static bhchzcpptyvoksmewkr.benumylyzzmtucdkghr bqvfnbleutdmpguxhqn(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0) {
      return bltzrybhfvlklhmxcqg != null && bltzrybhfvlklhmxcqg.bescfdgktljbzbmboxm == var0 ? bltzrybhfvlklhmxcqg : null;
   }

   public static void bqvfnbleutdmpguxhqn(class_2596<?> var0, Object var1) {
      if (bdyoawrbljahdmcyqqi(var1)) {
         if (var0 instanceof class_3944 var2) {
            bkctflqpmnptkckehdv(var1, var2.method_17592());
         } else if (var0 instanceof class_2645 var3) {
            benumylyzzmtucdkghr(var1, var3.method_36148());
         } else if (var0 instanceof class_2649 var4) {
            bkctflqpmnptkckehdv(var1, var4.comp_3837(), var4.comp_3838(), var4.comp_3839(), var4.comp_3840());
         } else if (var0 instanceof class_2653 var5) {
            bkctflqpmnptkckehdv(var1, var5.method_11452(), var5.method_37439(), var5.method_11450(), var5.method_11449());
         } else if (var0 instanceof class_9834 var6) {
            bkctflqpmnptkckehdv(var1, var6.comp_2890());
         } else if (var0 instanceof class_9835 var7) {
            bkctflqpmnptkckehdv(var1, var7.comp_2891(), var7.comp_2892());
         } else if (var0 instanceof class_11407 var8) {
            class_310 var9 = class_310.method_1551();
            if (var9.field_1755 instanceof class_11473 var10 && ((AnubisOrderDialogScreenAccessor)var10).anubis$dialog() == var8.comp_4281().comp_349()) {
               bjwwbevxigxfpogrjnv = var8.comp_4281().comp_349();
               basqxdqdlvrszfjmgxh = var10;
               bdraggquazcrhanxrbg = ++bplvcsrhljnbrdcrqen;
            }
         }
      }
   }

   public static boolean bvgzgwrclrwtmyyzdmz(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0) {
      if (bdyoawrbljahdmcyqqi(null) && bltzrybhfvlklhmxcqg != null && bltzrybhfvlklhmxcqg.bescfdgktljbzbmboxm == var0) {
         bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var1 = bltzrybhfvlklhmxcqg;
         if (bkctflqpmnptkckehdv(var1)) {
            bfxqezogxjgsojjjzvw(var1);
            return true;
         } else {
            if (System.nanoTime() - var1.bavsawxmwbnoaerqmvu > 5000000000L) {
               bltzrybhfvlklhmxcqg = null;
               class_310 var2 = class_310.method_1551();
               if (var2.field_1724 != null) {
                  com.bulletclient.client.compat.anubis.util.benumylyzzmtucdkghr.bssjifcbliuubueddkh(
                     class_2561.method_43470("[" + var0.bbmhjtpwzmcvrguvfwy() + "] Server did not confirm the inventory action; stopped.")
                  );
               }

               var0.setEnabled(false);
            }

            return false;
         }
      } else {
         return true;
      }
   }

   public static boolean bssjifcbliuubueddkh(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0) {
      if (!bdyoawrbljahdmcyqqi(null)) {
         return false;
      } else {
         bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var1 = (bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw)bwhsbkrnhljcyroyqlx.get(
            class_310.method_1551().field_1724.field_7512.field_7763
         );
         return var1 != null && var1.bescfdgktljbzbmboxm == var0 && var1.blnkycjhotsdbmeggss == brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz();
      }
   }

   public static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, int var1) {
      if (bltzrybhfvlklhmxcqg != null && bltzrybhfvlklhmxcqg.bescfdgktljbzbmboxm == var0 && bltzrybhfvlklhmxcqg.bmokwetlxfskrvcwkdm == var1) {
         bltzrybhfvlklhmxcqg.bgdpelifmklerlxwklf = brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz();
      }

      bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var2 = (bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw)bwhsbkrnhljcyroyqlx.get(var1);
      if (var2 != null && var2.bescfdgktljbzbmboxm == var0) {
         var2.blnkycjhotsdbmeggss = brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz();
      }
   }

   public static void benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, int var1) {
      bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var2 = (bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw)bwhsbkrnhljcyroyqlx.get(var1);
      if (var2 != null && var2.bescfdgktljbzbmboxm == var0) {
         var2.bescfdgktljbzbmboxm = null;
      }
   }

   public static void bhchzcpptyvoksmewkr(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0) {
      bgwhwihbukxgcmfkmlw(var0);

      for (bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var2 : bwhsbkrnhljcyroyqlx.values()) {
         if (var2.bescfdgktljbzbmboxm == var0) {
            var2.bescfdgktljbzbmboxm = null;
         }
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, int var1) {
      if (bdyoawrbljahdmcyqqi(var0) && var1 >= 0) {
         class_1703 var2 = class_310.method_1551().field_1724.field_7512;
         if (var2.field_7763 != var1) {
            return;
         }

         bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var3 = bobwzwehhhdsnmvhjhg(var1);
         var3.bsmtgtulcwfvyfyzmlv = ++bplvcsrhljnbrdcrqen;
         var3.bqlttxhqjtwnftkyqsx = var2;
         boolean var4 = bltzrybhfvlklhmxcqg != null
            && bltzrybhfvlklhmxcqg.bfyoefwtzwryvbrwncu != bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.ITEM
            && bltzrybhfvlklhmxcqg.bqobixepechtghxyufu == bhchzcpptyvoksmewkr
            && bltzrybhfvlklhmxcqg.bkgwuqebbzuwlhwckma == brtrqdjaojhkiehriqq
            && bltzrybhfvlklhmxcqg.bpvipqeywyzezvkpfch == bqvfnbleutdmpguxhqn
            && bltzrybhfvlklhmxcqg.bekhfizzszzowbgsven == bvgzgwrclrwtmyyzdmz
            && bltzrybhfvlklhmxcqg.bescfdgktljbzbmboxm.blnkycjhotsdbmeggss()
            && bltzrybhfvlklhmxcqg.bgdpelifmklerlxwklf == brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz();
         var3.bescfdgktljbzbmboxm = var4 ? bltzrybhfvlklhmxcqg.bescfdgktljbzbmboxm : null;
         var3.blnkycjhotsdbmeggss = brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz();
      }
   }

   public static void benumylyzzmtucdkghr(Object var0, int var1) {
      if (bdyoawrbljahdmcyqqi(var0) && var1 >= 0) {
         bobwzwehhhdsnmvhjhg(var1).bvstnjxpbfdssgkdfnp = ++bplvcsrhljnbrdcrqen;
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, int var1, int var2, List<class_1799> var3, class_1799 var4) {
      if (bdyoawrbljahdmcyqqi(var0) && var1 >= 0 && var3 != null && var3.size() <= 512) {
         class_1703 var5 = class_310.method_1551().field_1724.field_7512;
         if (var1 == 0 || var1 == var5.field_7763) {
            bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var6 = bobwzwehhhdsnmvhjhg(var1);
            long var7 = ++bplvcsrhljnbrdcrqen;
            var6.bmzoigbiecumonpxmfm = var7;
            var6.bcfzomvgwsgotwxspjc = var7;
            var6.bqlttxhqjtwnftkyqsx = (class_1703)(var1 == 0 ? class_310.method_1551().field_1724.field_7498 : var5);
            var6.bwggljqxrjtwdzgzmrt = var4 == null ? class_1799.field_8037 : var4.method_7972();
            var6.buwpkpwkomhfqyhgzns.clear();
            var6.bwtxdlnjqpwawhegmmd.clear();

            for (int var9 = 0; var9 < var3.size(); var9++) {
               var6.buwpkpwkomhfqyhgzns.put(var9, var7);
               var6.bwtxdlnjqpwawhegmmd.put(var9, ((class_1799)var3.get(var9)).method_7972());
            }

            if (var1 == 0 && var5 != class_310.method_1551().field_1724.field_7498) {
               for (int var11 = 9; var11 < Math.min(45, var3.size()); var11++) {
                  int var10 = var11 < 36 ? var5.field_7761.size() - 36 + var11 - 9 : var5.field_7761.size() - 9 + var11 - 36;
                  if (var10 >= 0 && var10 < var5.field_7761.size()) {
                     bkctflqpmnptkckehdv(var5.field_7763, var10, (class_1799)var3.get(var11));
                  }
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, int var1, int var2, int var3, class_1799 var4) {
      if (bdyoawrbljahdmcyqqi(var0) && var1 >= 0 && var3 >= 0 && var3 < 512 && var4 != null) {
         class_310 var5 = class_310.method_1551();
         class_1703 var6 = var5.field_1724.field_7512;
         boolean var7 = var1 == 0 && var3 >= 36 && var3 < 45;
         if (var1 == 0) {
            if (!var7 && var6 != var5.field_1724.field_7498) {
               return;
            }

            if (var3 >= var5.field_1724.field_7498.field_7761.size()) {
               return;
            }
         } else if (var1 != var6.field_7763 || var3 >= var6.field_7761.size()) {
            return;
         }

         bkctflqpmnptkckehdv(var1, var3, var4);
         if (var7 && var6 != var5.field_1724.field_7498) {
            int var8 = var6.field_7761.size() - 9 + var3 - 36;
            if (var8 >= 0 && var8 < var6.field_7761.size()) {
               bkctflqpmnptkckehdv(var6.field_7763, var8, var4);
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(int var0, int var1, class_1799 var2) {
      bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var3 = bobwzwehhhdsnmvhjhg(var0);
      class_310 var4 = class_310.method_1551();
      var3.bqlttxhqjtwnftkyqsx = (class_1703)(var0 == 0 ? var4.field_1724.field_7498 : var4.field_1724.field_7512);
      var3.buwpkpwkomhfqyhgzns.put(var1, ++bplvcsrhljnbrdcrqen);
      var3.bwtxdlnjqpwawhegmmd.put(var1, var2.method_7972());
   }

   public static void bkctflqpmnptkckehdv(Object var0, class_1799 var1) {
      if (bdyoawrbljahdmcyqqi(var0) && var1 != null) {
         bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw var2 = bobwzwehhhdsnmvhjhg(class_310.method_1551().field_1724.field_7512.field_7763);
         var2.bqlttxhqjtwnftkyqsx = class_310.method_1551().field_1724.field_7512;
         var2.bcfzomvgwsgotwxspjc = ++bplvcsrhljnbrdcrqen;
         var2.bwggljqxrjtwdzgzmrt = var1.method_7972();
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, int var1, class_1799 var2) {
      if (bdyoawrbljahdmcyqqi(var0) && var1 >= 0 && var1 < 36 && var2 != null) {
         int var3 = var1 < 9 ? 36 + var1 : var1;
         bkctflqpmnptkckehdv(0, var3, var2);
         class_1703 var4 = class_310.method_1551().field_1724.field_7512;
         if (var4 != class_310.method_1551().field_1724.field_7498) {
            int var5 = var1 < 9 ? var4.field_7761.size() - 9 + var1 : var4.field_7761.size() - 36 + var1 - 9;
            if (var5 >= 0 && var5 < var4.field_7761.size()) {
               bkctflqpmnptkckehdv(var4.field_7763, var5, var2);
            }
         }
      }
   }

   public static void btewvctgzwuxdhjclwb() {
      bhchzcpptyvoksmewkr++;
      bplvcsrhljnbrdcrqen++;
      bltzrybhfvlklhmxcqg = null;
      bwhsbkrnhljcyroyqlx.clear();
      bvgzgwrclrwtmyyzdmz = null;
      bqvfnbleutdmpguxhqn = null;
      brtrqdjaojhkiehriqq = null;
      basqxdqdlvrszfjmgxh = null;
      bjwwbevxigxfpogrjnv = null;
      bdraggquazcrhanxrbg = 0L;
   }

   public static final class benumylyzzmtucdkghr {
      final long bqobixepechtghxyufu;
      final long bdnwnysefysqdbujakw;
      final com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv bescfdgktljbzbmboxm;
      final Object bkgwuqebbzuwlhwckma;
      final Object bpvipqeywyzezvkpfch;
      final Object bekhfizzszzowbgsven;
      final int bmokwetlxfskrvcwkdm;
      final int bbmhjtpwzmcvrguvfwy;
      final int bzmveneirjkmrmmpmil;
      final int btxzuiqqmmlveplkuvt;
      final com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv btdhuxcmuxpnhrtwtix;
      final class_1703 bqlttxhqjtwnftkyqsx;
      final bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv bfyoefwtzwryvbrwncu;
      final Object bdufqhzjbgjxpbgukyb;
      final List<class_1799> bwroodqggneqnkygagq;
      final class_1799 bwggljqxrjtwdzgzmrt;
      final long bavsawxmwbnoaerqmvu = System.nanoTime();
      long bgdpelifmklerlxwklf = brrfswgehnjyvsidgjf.bzbprfrbqpvywvyrkfz();
      volatile boolean bejuzdmlwjowysmpdrs;

      benumylyzzmtucdkghr(
         com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var1,
         class_1703 var2,
         int var3,
         int var4,
         com.bulletclient.client.compat.anubis.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv var5,
         bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv var6
      ) {
         this.bqobixepechtghxyufu = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bhchzcpptyvoksmewkr;
         this.bdnwnysefysqdbujakw = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bplvcsrhljnbrdcrqen;
         this.bescfdgktljbzbmboxm = var1;
         this.bkgwuqebbzuwlhwckma = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.brtrqdjaojhkiehriqq;
         this.bpvipqeywyzezvkpfch = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bqvfnbleutdmpguxhqn;
         this.bekhfizzszzowbgsven = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz;
         this.bmokwetlxfskrvcwkdm = var2.field_7763;
         this.bbmhjtpwzmcvrguvfwy = var3;
         this.bzmveneirjkmrmmpmil = var4;
         this.btdhuxcmuxpnhrtwtix = var5;
         this.bqlttxhqjtwnftkyqsx = var2;
         class_310 var7 = class_310.method_1551();
         this.bfyoefwtzwryvbrwncu = var6;
         this.bdufqhzjbgjxpbgukyb = var7.field_1755;
         this.btxzuiqqmmlveplkuvt = var4 < 0 || var4 > 8 ? -1 : (var2 == var7.field_1724.field_7498 ? 36 + var4 : var2.field_7761.size() - 9 + var4);
         ArrayList var8 = new ArrayList();

         for (int var9 = 0; var9 < Math.min(512, var2.field_7761.size()); var9++) {
            var8.add(((class_1735)var2.field_7761.get(var9)).method_7677().method_7972());
         }

         this.bwroodqggneqnkygagq = List.copyOf(var8);
         this.bwggljqxrjtwdzgzmrt = var2.method_34255().method_7972();
      }
   }

   private static final class bfxqezogxjgsojjjzvw {
      class_1703 bqlttxhqjtwnftkyqsx;
      long bmzoigbiecumonpxmfm;
      long bsmtgtulcwfvyfyzmlv;
      long bvstnjxpbfdssgkdfnp;
      long bcfzomvgwsgotwxspjc;
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv bescfdgktljbzbmboxm;
      long blnkycjhotsdbmeggss;
      final Map<Integer, Long> buwpkpwkomhfqyhgzns = new HashMap();
      final Map<Integer, class_1799> bwtxdlnjqpwawhegmmd = new HashMap();
      class_1799 bwggljqxrjtwdzgzmrt = class_1799.field_8037;
   }

   public static enum bkctflqpmnptkckehdv {
      ITEM,
      MENU,
      PAGE;
   }
}
