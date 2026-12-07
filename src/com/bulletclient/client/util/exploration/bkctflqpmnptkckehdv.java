package com.bulletclient.client.util.exploration;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.ToLongFunction;

public final class bkctflqpmnptkckehdv {
   public static final int bfeuojoumjcpfokpaeo = 4225;
   private static final Set<String> btunioaxvnixbajrgxr = Set.of("lava", "fire", "soul_fire", "glow_lichen", "cave_vines", "cave_vines_plant", "brown_mushroom");

   public static boolean bdsikyimwwdrxflwzsl(String var0) {
      return var0 != null && btunioaxvnixbajrgxr.contains(var0);
   }

   public static <T> boolean bkctflqpmnptkckehdv(ArrayDeque<T> var0, Set<Long> var1, T var2, List<T> var3, ToLongFunction<T> var4) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, false);
   }

   public static <T> boolean bkctflqpmnptkckehdv(ArrayDeque<T> var0, Set<Long> var1, T var2, List<T> var3, ToLongFunction<T> var4, boolean var5) {
      if (var3.size() > 4225) {
         throw new IllegalArgumentException("Oversized discovery window");
      } else {
         HashSet var6 = new HashSet();

         for (Object var8 : var3) {
            var6.add(var4.applyAsLong(var8));
         }

         var0.removeIf(var2x -> !var6.contains(var4.applyAsLong(var2x)));
         var1.retainAll(var6);
         ArrayList var10 = new ArrayList();

         for (Object var9 : var3) {
            if (var1.add(var4.applyAsLong(var9))) {
               var10.add(var9);
            }
         }

         if (var5) {
            for (int var12 = var10.size() - 1; var12 >= 0; var12--) {
               var0.addFirst(var10.get(var12));
            }
         } else {
            var0.addAll(var10);
         }

         return var2 == null || var6.contains(var4.applyAsLong(var2));
      }
   }

   private bkctflqpmnptkckehdv() {
   }

   public static int bdyoawrbljahdmcyqqi(int var0, int var1, int var2, int var3) {
      if (var1 <= var2 && var0 >= 0 && var0 < (long)var2 - var1 + 1L) {
         var3 = Math.max(var1, Math.min(var2, var3));
         if (var0 == 0) {
            return var3;
         } else {
            int var4 = var3 - var1;
            int var5 = var2 - var3;
            int var6 = Math.min(var4, var5);
            if (var0 <= var6 * 2) {
               return (var0 & 1) == 1 ? var3 + (var0 + 1) / 2 : var3 - var0 / 2;
            } else {
               int var7 = var0 - var6 * 2;
               return var5 > var4 ? var3 + var6 + var7 : var3 - var6 - var7;
            }
         }
      } else {
         throw new IllegalArgumentException("Layer index is outside the received scan");
      }
   }

   public static boolean bkctflqpmnptkckehdv(Object var0, Object var1, Object var2, Object var3, long var4, long var6) {
      return var0 != var1 || !Objects.equals(var2, var3) || var4 != var6;
   }

   public static com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var0,
      int var1,
      com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var2,
      Predicate<com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx> var3
   ) {
      if (var0 != null && var1 >= 1 && var2 != null && var3 != null) {
         ArrayList var4 = new ArrayList();
         HashSet var5 = new HashSet();
         com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var6 = null;
         com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var7 = null;

         for (com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var9 : var0.members()) {
            if (!var2.bjqebmtiszaxvmkawpg()) {
               break;
            }

            if (var5.add(var9) && var3.test(var9)) {
               var4.add(var9);
               var6 = var6 == null
                  ? var9
                  : new com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(
                     Math.min(var6.x, var9.x), Math.min(var6.y, var9.y), Math.min(var6.z, var9.z)
                  );
               var7 = var7 == null
                  ? var9
                  : new com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(
                     Math.max(var7.x, var9.x), Math.max(var7.y, var9.y), Math.max(var7.z, var9.z)
                  );
            }
         }

         return var4.size() < var1
            ? null
            : new com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.benumylyzzmtucdkghr(
               (com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx)var4.getFirst(),
               var4.size(),
               var0.observedAt(),
               var6,
               var7,
               var4
            );
      } else {
         return null;
      }
   }

   public static boolean benumylyzzmtucdkghr(boolean var0, int var1, int var2, int var3) {
      return var0 && var1 == 0 && var3 >= 0 && var3 <= 15 && var2 >= var3 && var2 <= 15;
   }

   public static boolean bxqaqxbggecehklvviz(int var0, int var1, int var2) {
      return var0 >= 1 && var0 <= 15 && var1 >= 1 && var1 <= 15 && var2 >= 0 && var0 - var2 >= var1;
   }

   public static int bgchnprwtirmjdwzuhn(int var0) {
      if (var0 >= 8 && var0 <= 15) {
         return 15 - var0;
      } else {
         throw new IllegalArgumentException("High block light required");
      }
   }

   public static boolean bfxqezogxjgsojjjzvw(boolean var0, boolean var1, int var2, int var3) {
      return var3 >= 8 && var3 <= 15 && var2 >= var3 && var2 <= 15 && var0 && !var1;
   }

   public record benumylyzzmtucdkghr(
      com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx anchor,
      int count,
      long observedAt,
      com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx minimum,
      com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx maximum,
      List<com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx> members
   ) {
      public benumylyzzmtucdkghr(
         com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx anchor,
         int count,
         long observedAt,
         com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx minimum,
         com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx maximum,
         List<com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx> members
      ) {
         members = List.copyOf(members);
         this.anchor = anchor;
         this.count = count;
         this.observedAt = observedAt;
         this.minimum = minimum;
         this.maximum = maximum;
         this.members = members;
      }

      public benumylyzzmtucdkghr(com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var1, int var2) {
         this(var1, var2, 0L, var1, var1, List.of(var1));
      }
   }

   public static final class bfxqezogxjgsojjjzvw {
      private final int bxphtmocyrfucvpitfc;
      private final int blmksnglzeyzauheyuy;
      private final int bjaxdfbinpeqiawkeke;
      private final ArrayList<com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> bumegdzfxrtfuvrtzim = new ArrayList();
      private final Map<com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx, Long> bjnzuruduebzmbehykr = new LinkedHashMap();
      private final Map<com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx, com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv> btjvjnopxxqvcgcqxsj = new LinkedHashMap();

      public bfxqezogxjgsojjjzvw(int var1, int var2, int var3) {
         if (var1 >= 1 && var1 <= 32 && var2 >= 1 && var2 <= 256 && var3 >= 1 && var3 <= 8192) {
            this.bxphtmocyrfucvpitfc = var1;
            this.blmksnglzeyzauheyuy = var2;
            this.bjaxdfbinpeqiawkeke = var3;
         } else {
            throw new IllegalArgumentException("Invalid cluster bounds");
         }
      }

      public boolean bkctflqpmnptkckehdv(com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var1) {
         return this.bkctflqpmnptkckehdv(var1, 0L);
      }

      public boolean bkctflqpmnptkckehdv(com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var1, long var2) {
         if (var1 != null && var2 >= 0L) {
            com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var4 = (com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv)this.btjvjnopxxqvcgcqxsj
               .get(var1);
            if (var4 != null) {
               long var12 = (Long)this.bjnzuruduebzmbehykr.get(var1);
               this.bjnzuruduebzmbehykr.put(var1, Math.max(var12, var2));
               var4.bklavurwajqksbqqazv = Math.max(var4.bklavurwajqksbqqazv, var2);
               return false;
            } else if (this.bjnzuruduebzmbehykr.size() >= this.bjaxdfbinpeqiawkeke) {
               return false;
            } else {
               com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var5 = null;
               long var6 = (long)this.bxphtmocyrfucvpitfc * this.bxphtmocyrfucvpitfc + 1L;

               for (com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var9 : this.bumegdzfxrtfuvrtzim) {
                  long var10 = var9.bqyotfkiscakrnpbpdz.distanceSquared(var1);
                  if (var10 < var6) {
                     var6 = var10;
                     var5 = var9;
                  }
               }

               if (var5 == null && this.bumegdzfxrtfuvrtzim.size() >= this.blmksnglzeyzauheyuy) {
                  return false;
               } else {
                  this.bjnzuruduebzmbehykr.put(var1, var2);
                  if (var5 == null) {
                     var5 = new com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var1, var2);
                     this.bumegdzfxrtfuvrtzim.add(var5);
                  } else {
                     var5.benumylyzzmtucdkghr(var1, var2);
                  }

                  this.btjvjnopxxqvcgcqxsj.put(var1, var5);
                  return true;
               }
            }
         } else {
            return false;
         }
      }

      public List<com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.benumylyzzmtucdkghr> bmwcsftxhkayxvxszyk(int var1) {
         ArrayList var2 = new ArrayList();

         for (com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var4 : this.bumegdzfxrtfuvrtzim) {
            if (var4.bjjgvjuycdfylyejgkz >= var1) {
               var2.add(
                  new com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.benumylyzzmtucdkghr(
                     var4.bqyotfkiscakrnpbpdz, var4.bjjgvjuycdfylyejgkz, var4.bklavurwajqksbqqazv, var4.minimum, var4.maximum, var4.bwcsvexkxvbcvarjtrc
                  )
               );
            }
         }

         return List.copyOf(var2);
      }

      public void bhchzcpptyvoksmewkr(Predicate<com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx> var1) {
         if (this.bjnzuruduebzmbehykr.keySet().removeIf(var1x -> !var1.test(var1x))) {
            this.bpbchpfjalkkqeeadyu();
         }
      }

      public void benumylyzzmtucdkghr(com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var1) {
         if (this.bjnzuruduebzmbehykr.remove(var1) != null) {
            this.bpbchpfjalkkqeeadyu();
         }
      }

      public List<com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx> beyiwopjphyvmhofhem() {
         return List.copyOf(this.bjnzuruduebzmbehykr.keySet());
      }

      private void bpbchpfjalkkqeeadyu() {
         LinkedHashMap var1 = new LinkedHashMap(this.bjnzuruduebzmbehykr);
         this.bjnzuruduebzmbehykr.clear();
         this.bumegdzfxrtfuvrtzim.clear();
         this.btjvjnopxxqvcgcqxsj.clear();
         var1.forEach(this::bkctflqpmnptkckehdv);
      }

      public int size() {
         return this.bjnzuruduebzmbehykr.size();
      }

      private static final class bkctflqpmnptkckehdv {
         final com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx bqyotfkiscakrnpbpdz;
         int bjjgvjuycdfylyejgkz = 1;
         long bklavurwajqksbqqazv;
         com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx minimum;
         com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx maximum;
         final ArrayList<com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx> bwcsvexkxvbcvarjtrc = new ArrayList();

         bkctflqpmnptkckehdv(com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var1, long var2) {
            this.bqyotfkiscakrnpbpdz = this.minimum = this.maximum = var1;
            this.bklavurwajqksbqqazv = var2;
            this.bwcsvexkxvbcvarjtrc.add(var1);
         }

         void benumylyzzmtucdkghr(com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var1, long var2) {
            this.bjjgvjuycdfylyejgkz++;
            this.bklavurwajqksbqqazv = Math.max(this.bklavurwajqksbqqazv, var2);
            this.bwcsvexkxvbcvarjtrc.add(var1);
            this.minimum = new com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(
               Math.min(this.minimum.x, var1.x), Math.min(this.minimum.y, var1.y), Math.min(this.minimum.z, var1.z)
            );
            this.maximum = new com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(
               Math.max(this.maximum.x, var1.x), Math.max(this.maximum.y, var1.y), Math.max(this.maximum.z, var1.z)
            );
         }
      }
   }

   public static final class bkctflqpmnptkckehdv {
      private int bydvxlfbxhvzksiqkna;

      public bkctflqpmnptkckehdv(int var1) {
         if (var1 < 0) {
            throw new IllegalArgumentException("Negative budget");
         } else {
            this.bydvxlfbxhvzksiqkna = var1;
         }
      }

      public boolean bjqebmtiszaxvmkawpg() {
         if (this.bydvxlfbxhvzksiqkna == 0) {
            return false;
         } else {
            this.bydvxlfbxhvzksiqkna--;
            return true;
         }
      }

      public int byviptctimltojxntnq() {
         return this.bydvxlfbxhvzksiqkna;
      }
   }

   public record bvvjsfohvxmiundfxqx(int x, int y, int z) {
      public long distanceSquared(com.bulletclient.client.util.exploration.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx var1) {
         long var2 = (long)this.x - var1.x;
         long var4 = (long)this.y - var1.y;
         long var6 = (long)this.z - var1.z;
         return var2 * var2 + var4 * var4 + var6 * var6;
      }
   }
}
