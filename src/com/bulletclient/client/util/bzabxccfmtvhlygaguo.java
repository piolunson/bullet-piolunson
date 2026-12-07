package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class bzabxccfmtvhlygaguo {
   private static final int bgxlzcwhzwpmrswiwle = 256;
   private static final int bloqodpcwqeuxapikbv = 64;
   private static final int bnrzdcmbyccbjnpvkvw = 32768;
   private static final long bolhfruqebknvtklick = 1200L;
   private final Set<Long> bqmdntrslrfebueobdh = new HashSet();
   private final Set<Long> blwnrsxwqgzdrgdvzmd = new HashSet();
   private boolean bnwlwgybgsexafyxbxa;
   private final LinkedHashMap<Long, Set<bzabxccfmtvhlygaguo.bvvjsfohvxmiundfxqx>> bgbaksdydcelnrkduqe = new LinkedHashMap(16, 0.75F, true);
   private final LinkedHashMap<Long, bzabxccfmtvhlygaguo.bfxqezogxjgsojjjzvw> buboqqijtkbqpliglcx = new LinkedHashMap(16, 0.75F, true);

   public void bupjcdexpmkvgzzrtxp() {
      this.bqmdntrslrfebueobdh.clear();
      this.blwnrsxwqgzdrgdvzmd.clear();
      this.bnwlwgybgsexafyxbxa = false;
      this.bgbaksdydcelnrkduqe.clear();
      this.buboqqijtkbqpliglcx.clear();
   }

   public void byxsnvxzzabedwrmjyz() {
      this.buboqqijtkbqpliglcx.clear();
   }

   public void bsnsgoscledcgljnroo(int var1, int var2, int var3) {
      this.buboqqijtkbqpliglcx.forEach((var3x, var4) -> {
         if (benumylyzzmtucdkghr(var3x, var1, var2, var3)) {
            var4.bxsgbytqhclsmekates = true;
         }
      });
   }

   public void bkctflqpmnptkckehdv(int var1, int var2, int var3, Iterable<Long> var4) {
      this.bsnsgoscledcgljnroo(var1, var2, var3);

      for (long var6 : var4) {
         if (benumylyzzmtucdkghr(var6, var1, var2, var3) && !this.blwnrsxwqgzdrgdvzmd.contains(var6)) {
            if (this.blwnrsxwqgzdrgdvzmd.size() < 32768) {
               this.blwnrsxwqgzdrgdvzmd.add(var6);
            } else {
               this.bnwlwgybgsexafyxbxa = true;
            }
         }
      }
   }

   public static boolean benumylyzzmtucdkghr(long var0, int var2, int var3, int var4) {
      return Math.abs((long)buphptjzjlldxmodtra.buugagngkenshvqmngx(var0) - var2) <= var4
         && Math.abs((long)buphptjzjlldxmodtra.bngkmnybykltjerwmep(var0) - var3) <= var4;
   }

   public bzabxccfmtvhlygaguo.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(
      long var1, Object var3, List<bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw> var4, long var5, boolean var7, boolean var8, int var9
   ) {
      Map var10 = bvdpwmeksstpuskuqac(var4);
      HashSet var11 = new HashSet();
      var10.values().forEach(var1x -> {
         if (var1x.kind == bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.KELP && var1x.stage >= 24 && var1x.stage <= 25) {
            var11.add(var1x.position);
         }
      });
      if (!this.bqmdntrslrfebueobdh.contains(var1) && this.bqmdntrslrfebueobdh.size() < 32768) {
         this.bqmdntrslrfebueobdh.add(var1);
         if (!var11.isEmpty() && !var7 && !this.blwnrsxwqgzdrgdvzmd.contains(var1) && !this.bnwlwgybgsexafyxbxa) {
            this.bgbaksdydcelnrkduqe.put(var1, Set.copyOf(var11));
            benumylyzzmtucdkghr(this.bgbaksdydcelnrkduqe);
         }
      }

      Object var12 = var8 ? (Set)this.bgbaksdydcelnrkduqe.getOrDefault(var1, Set.of()) : var11;
      ArrayList var13 = new ArrayList();

      for (bzabxccfmtvhlygaguo.bvvjsfohvxmiundfxqx var15 : var11) {
         if (var12.contains(var15)) {
            var13.add(var15);
         }
      }

      int var21 = new int[]{8, 6, 4, 3, 2}[Math.max(1, Math.min(5, var9)) - 1];
      int var22 = var13.size() >= var21 ? var13.size() : 0;
      if (var22 == 0) {
         var13.clear();
      }

      bzabxccfmtvhlygaguo.bfxqezogxjgsojjjzvw var16 = (bzabxccfmtvhlygaguo.bfxqezogxjgsojjjzvw)this.buboqqijtkbqpliglcx.get(var1);
      if (var16 != null && var16.owner == var3 && var5 >= var16.bklavurwajqksbqqazv) {
         if (!var8 || !var7 && !var16.bxsgbytqhclsmekates) {
            for (bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw var18 : var10.values()) {
               bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw var19 = (bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw)var16.bcjowjuvrupoexaqfuy.get(var18.position);
               if (var19 != null
                  && var19.kind == var18.kind
                  && var19.variant == var18.variant
                  && bkctflqpmnptkckehdv(var19, var18)
                  && (
                     var16.blscokzexywfemzarxb.containsKey(var18.position)
                        || var16.blscokzexywfemzarxb.size() < 64 * bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.values().length
                  )) {
                  var16.blscokzexywfemzarxb.put(var18.position, new bzabxccfmtvhlygaguo.bkctflqpmnptkckehdv(var18, var5));
               }
            }
         }
      } else {
         var16 = new bzabxccfmtvhlygaguo.bfxqezogxjgsojjjzvw();
         var16.owner = var3;
         this.buboqqijtkbqpliglcx.put(var1, var16);
         benumylyzzmtucdkghr(this.buboqqijtkbqpliglcx);
      }

      var16.blscokzexywfemzarxb
         .entrySet()
         .removeIf(
            var3x -> var5 < ((bzabxccfmtvhlygaguo.bkctflqpmnptkckehdv)var3x.getValue()).tick
               || var5 - ((bzabxccfmtvhlygaguo.bkctflqpmnptkckehdv)var3x.getValue()).tick > 1200L
               || !((bzabxccfmtvhlygaguo.bkctflqpmnptkckehdv)var3x.getValue()).sample.equals(var10.get(var3x.getKey()))
         );
      EnumMap var23 = new EnumMap(bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.class);

      for (bzabxccfmtvhlygaguo.bkctflqpmnptkckehdv var26 : var16.blscokzexywfemzarxb.values()) {
         bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw var20 = var26.sample;
         var23.merge(var20.kind, 1, Integer::sum);
         var13.add(var20.position);
      }

      var16.bcjowjuvrupoexaqfuy = var10;
      var16.bklavurwajqksbqqazv = var5;
      var16.bxsgbytqhclsmekates = var7;
      int var25 = Math.min(32, var22 * 4 + Math.min(16, var16.blscokzexywfemzarxb.size() * 4));
      return var13.isEmpty()
         ? bzabxccfmtvhlygaguo.bsxubcxqdnuuobulofm.EMPTY
         : new bzabxccfmtvhlygaguo.bsxubcxqdnuuobulofm(bhvdvppnlbjgaonttre(var13), var22, Map.copyOf(var23), var25);
   }

   private static boolean bkctflqpmnptkckehdv(bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw var0, bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw var1) {
      return switch (var0.kind) {
         case KELP -> var0.stage < 25 && var1.stage > var0.stage;
         case DRIPSTONE -> var0.stage == 0 && var1.stage == 1;
         case GRASS -> var0.stage == 0 && var1.stage == 1;
         case CROP -> var1.stage > var0.stage;
      };
   }

   private static Map<bzabxccfmtvhlygaguo.bvvjsfohvxmiundfxqx, bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw> bvdpwmeksstpuskuqac(
      List<bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw> var0
   ) {
      HashMap var1 = new HashMap();
      int[] var2 = new int[bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.values().length];

      for (bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw var4 : var0) {
         if (var4.position.x != Integer.MAX_VALUE
            && var4.position.y != Integer.MAX_VALUE
            && var4.position.z != Integer.MAX_VALUE
            && !var1.containsKey(var4.position)
            && var2[var4.kind.ordinal()]++ < 64) {
            var1.put(var4.position, var4);
         }
      }

      return Map.copyOf(var1);
   }

   private static bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv bhvdvppnlbjgaonttre(List<bzabxccfmtvhlygaguo.bvvjsfohvxmiundfxqx> var0) {
      int var1 = Integer.MAX_VALUE;
      int var2 = Integer.MAX_VALUE;
      int var3 = Integer.MAX_VALUE;
      int var4 = Integer.MIN_VALUE;
      int var5 = Integer.MIN_VALUE;
      int var6 = Integer.MIN_VALUE;

      for (bzabxccfmtvhlygaguo.bvvjsfohvxmiundfxqx var8 : var0) {
         var1 = Math.min(var1, var8.x);
         var2 = Math.min(var2, var8.y);
         var3 = Math.min(var3, var8.z);
         var4 = Math.max(var4, var8.x);
         var5 = Math.max(var5, var8.y);
         var6 = Math.max(var6, var8.z);
      }

      return new bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv(var1, var2, var3, var4 + 1, var5 + 1, var6 + 1);
   }

   private static void benumylyzzmtucdkghr(LinkedHashMap<Long, ?> var0) {
      while (var0.size() > 256) {
         var0.remove(var0.keySet().iterator().next());
      }
   }

   public static enum benumylyzzmtucdkghr {
      KELP,
      DRIPSTONE,
      GRASS,
      CROP;
   }

   private static final class bfxqezogxjgsojjjzvw {
      Object owner;
      Map<bzabxccfmtvhlygaguo.bvvjsfohvxmiundfxqx, bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw> bcjowjuvrupoexaqfuy = Map.of();
      final Map<bzabxccfmtvhlygaguo.bvvjsfohvxmiundfxqx, bzabxccfmtvhlygaguo.bkctflqpmnptkckehdv> blscokzexywfemzarxb = new HashMap();
      long bklavurwajqksbqqazv;
      boolean bxsgbytqhclsmekates;
   }

   public record bgwhwihbukxgcmfkmlw(bzabxccfmtvhlygaguo.bvvjsfohvxmiundfxqx position, bzabxccfmtvhlygaguo.benumylyzzmtucdkghr kind, int variant, int stage) {
   }

   private record bkctflqpmnptkckehdv(bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw sample, long tick) {
   }

   public static final class brtrqdjaojhkiehriqq {
      private final Map<bzabxccfmtvhlygaguo.bvvjsfohvxmiundfxqx, bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw> bkfnocpsfqatifdsjbm = new LinkedHashMap();
      private final int[] bxxsnmpvaulbrbqoprr = new int[bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.values().length];

      public void bkctflqpmnptkckehdv(bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw var1) {
         if (!this.bkfnocpsfqatifdsjbm.containsKey(var1.position)) {
            if (this.bxxsnmpvaulbrbqoprr[var1.kind.ordinal()] >= 64) {
               bzabxccfmtvhlygaguo.bvvjsfohvxmiundfxqx var2 = null;
               if (var1.kind == bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.KELP && var1.stage <= 25) {
                  for (bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw var4 : this.bkfnocpsfqatifdsjbm.values()) {
                     if (var4.kind == bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.KELP && var4.stage > var1.stage && var4.stage == 26) {
                        var2 = var4.position;
                        break;
                     }
                  }
               }

               if (var2 == null) {
                  return;
               }

               this.bkfnocpsfqatifdsjbm.remove(var2);
            } else {
               this.bxxsnmpvaulbrbqoprr[var1.kind.ordinal()]++;
            }

            this.bkfnocpsfqatifdsjbm.put(var1.position, var1);
         }
      }

      public List<bzabxccfmtvhlygaguo.bgwhwihbukxgcmfkmlw> bgqtryiycsrotboqiyi() {
         return List.copyOf(this.bkfnocpsfqatifdsjbm.values());
      }
   }

   public record bsxubcxqdnuuobulofm(
      bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv bounds, int matureKelp, Map<bzabxccfmtvhlygaguo.benumylyzzmtucdkghr, Integer> changes, int points
   ) {
      public static final bzabxccfmtvhlygaguo.bsxubcxqdnuuobulofm EMPTY = new bzabxccfmtvhlygaguo.bsxubcxqdnuuobulofm(null, 0, Map.of(), 0);
   }

   public record bvvjsfohvxmiundfxqx(int x, int y, int z) {
   }
}
