package com.bulletclient.client.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class bplvcsrhljnbrdcrqen {
   public static final int bikbfvumywdqpccozdw = 1024;
   public static final int bgrkxgnsctbxhablnjb = 4096;
   private static final Comparator<bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm> bfrofwbazkhzedbpcdo = Comparator.comparingInt(
         bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm::x
      )
      .thenComparingInt(bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm::y)
      .thenComparingInt(bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm::z);
   private final Map<Long, bplvcsrhljnbrdcrqen.bkctflqpmnptkckehdv> bslupatiqwrcmlcvttf = new HashMap();
   private final ArrayDeque<Long> bzsgrjpclwwadnpsmwh = new ArrayDeque();
   private Object bqvfnbleutdmpguxhqn;
   private Object brtrqdjaojhkiehriqq;
   private Object bssjifcbliuubueddkh;
   private Long bgplwqxzmlbfuypntmf;
   private Object bwqxdwoznqbwssdnboz;
   private Iterator<bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm> bhyeatpazdkwcevxshg;
   private List<bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm> bgpcrwsmfzhiqrwecwj = new ArrayList();
   private int bcnmkfutgqwmhtjnayj;
   private int bkivhawoezanwfpzwdf;
   private int bxjhfgfrqcitzdhyfxg;
   private long revision;
   private long bqdybibhqswstuapocy = -1L;
   private List<bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm> positions = List.of();
   private List<bplvcsrhljnbrdcrqen.bfxqezogxjgsojjjzvw> btxsglmrmjcgidxgfkh = List.of();
   private int[] bycfrdwrthlnujvqwvw;
   private int bvtzvbvphsyzhdvvurb;
   private int bjqkxcwjuigeniqsbzh = 1;
   private boolean limited;

   public void bobwzwehhhdsnmvhjhg() {
      this.bslupatiqwrcmlcvttf.clear();
      this.bzsgrjpclwwadnpsmwh.clear();
      this.bgplwqxzmlbfuypntmf = null;
      this.bwqxdwoznqbwssdnboz = null;
      this.bhyeatpazdkwcevxshg = null;
      this.bgpcrwsmfzhiqrwecwj.clear();
      this.bcnmkfutgqwmhtjnayj = this.bkivhawoezanwfpzwdf = this.bxjhfgfrqcitzdhyfxg = 0;
      this.bqvfnbleutdmpguxhqn = this.brtrqdjaojhkiehriqq = this.bssjifcbliuubueddkh = null;
      this.revision = 0L;
      this.bqdybibhqswstuapocy = -1L;
      this.positions = List.of();
      this.btxsglmrmjcgidxgfkh = List.of();
      this.bycfrdwrthlnujvqwvw = null;
      this.bvtzvbvphsyzhdvvurb = 0;
      this.bjqkxcwjuigeniqsbzh = 1;
      this.limited = false;
   }

   private boolean bkctflqpmnptkckehdv(bplvcsrhljnbrdcrqen.bvvjsfohvxmiundfxqx var1, int var2, int var3) {
      if (var1 != null && var1.world() != null && var1.player() != null && var1.connection() != null) {
         var2 = Math.max(1, Math.min(32, var2));
         var3 = Math.max(2, Math.min(32, var3));
         if (var1.world() != this.bqvfnbleutdmpguxhqn
            || var1.player() != this.brtrqdjaojhkiehriqq
            || var1.connection() != this.bssjifcbliuubueddkh
            || this.bkivhawoezanwfpzwdf != var2
            || this.bxjhfgfrqcitzdhyfxg != var3) {
            this.bobwzwehhhdsnmvhjhg();
            this.bqvfnbleutdmpguxhqn = var1.world();
            this.brtrqdjaojhkiehriqq = var1.player();
            this.bssjifcbliuubueddkh = var1.connection();
            this.bkivhawoezanwfpzwdf = var2;
            this.bxjhfgfrqcitzdhyfxg = var3;
         }

         return true;
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return false;
      }
   }

   public bplvcsrhljnbrdcrqen.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(
      bplvcsrhljnbrdcrqen.bvvjsfohvxmiundfxqx var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8
   ) {
      if (!this.bkctflqpmnptkckehdv(var1, var5, var6)) {
         return new bplvcsrhljnbrdcrqen.bgwhwihbukxgcmfkmlw(0, 0, 0, false);
      } else {
         List var9 = bqwldmlztkweodsmmvg.bkctflqpmnptkckehdv(var1.bagpzunnytrytsxhbjc(), var2, var3, var4);
         HashSet var10 = new HashSet(var9);
         if (this.bslupatiqwrcmlcvttf.keySet().removeIf(var1x -> !var10.contains(var1x))) {
            this.revision++;
         }

         this.bzsgrjpclwwadnpsmwh.removeIf(var1x -> !var10.contains(var1x));
         if (this.bgplwqxzmlbfuypntmf != null && !var10.contains(this.bgplwqxzmlbfuypntmf)) {
            this.bldznyoxogfwmrkmgfu();
         }

         for (long var12 : var9) {
            if (!this.bslupatiqwrcmlcvttf.containsKey(var12)
               && !this.bzsgrjpclwwadnpsmwh.contains(var12)
               && !Long.valueOf(var12).equals(this.bgplwqxzmlbfuypntmf)) {
               this.bzsgrjpclwwadnpsmwh.addLast(var12);
            }
         }

         int var18 = 0;
         int var19 = 0;
         int var13 = Math.max(1, Math.min(4096, var7));
         int var14 = Math.min(16, var10.size());

         while (var19 < var14 && var18 < var13) {
            if (this.bgplwqxzmlbfuypntmf == null) {
               this.bgplwqxzmlbfuypntmf = (Long)this.bzsgrjpclwwadnpsmwh.pollFirst();
               if (this.bgplwqxzmlbfuypntmf == null) {
                  break;
               }

               this.bgpcrwsmfzhiqrwecwj = new ArrayList();
               this.bcnmkfutgqwmhtjnayj = 0;
            }

            bplvcsrhljnbrdcrqen.benumylyzzmtucdkghr var15 = var1.bqwldmlztkweodsmmvg(this.bgplwqxzmlbfuypntmf);
            var19++;
            if (var15 != null && var15.identity() != null) {
               if (this.bhyeatpazdkwcevxshg == null || this.bwqxdwoznqbwssdnboz != var15.identity()) {
                  bplvcsrhljnbrdcrqen.bkctflqpmnptkckehdv var16 = (bplvcsrhljnbrdcrqen.bkctflqpmnptkckehdv)this.bslupatiqwrcmlcvttf
                     .get(this.bgplwqxzmlbfuypntmf);
                  if (var16 != null && var16.identity != var15.identity()) {
                     this.bkctflqpmnptkckehdv(this.bgplwqxzmlbfuypntmf, null, List.of());
                  }

                  this.bwqxdwoznqbwssdnboz = var15.identity();
                  this.bhyeatpazdkwcevxshg = var15.bjgpiuyxzfxfoicnnsy();
                  this.bgpcrwsmfzhiqrwecwj.clear();
                  this.bcnmkfutgqwmhtjnayj = 0;
               }

               try {
                  while (var18 < var13 && this.bcnmkfutgqwmhtjnayj < 4096 && this.bhyeatpazdkwcevxshg.hasNext()) {
                     bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm var21 = (bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm)this.bhyeatpazdkwcevxshg.next();
                     var18++;
                     this.bcnmkfutgqwmhtjnayj++;
                     if (var21 != null && this.bgpcrwsmfzhiqrwecwj.size() < 1024) {
                        this.bgpcrwsmfzhiqrwecwj.add(var21);
                     }
                  }

                  if (this.bcnmkfutgqwmhtjnayj < 4096 && this.bhyeatpazdkwcevxshg.hasNext()) {
                     break;
                  }

                  if (this.bcnmkfutgqwmhtjnayj >= 4096) {
                     this.limited = true;
                  }

                  ArrayList var22 = new ArrayList(new HashSet(this.bgpcrwsmfzhiqrwecwj));
                  var22.sort(bfrofwbazkhzedbpcdo);
                  this.bkctflqpmnptkckehdv(this.bgplwqxzmlbfuypntmf, this.bwqxdwoznqbwssdnboz, List.copyOf(var22));
                  this.baslxqtbkepyphpwjjd();
               } catch (ConcurrentModificationException var17) {
                  this.bkctflqpmnptkckehdv(this.bgplwqxzmlbfuypntmf, null, List.of());
                  this.baslxqtbkepyphpwjjd();
               }
            } else {
               this.bkctflqpmnptkckehdv(this.bgplwqxzmlbfuypntmf, null, List.of());
               this.baslxqtbkepyphpwjjd();
            }
         }

         int var20 = this.bzxzbctpbvwkebephnx(Math.max(1, Math.min(65536, var8)));
         return new bplvcsrhljnbrdcrqen.bgwhwihbukxgcmfkmlw(var19, var18, var20, this.limited);
      }
   }

   private void bkctflqpmnptkckehdv(long var1, Object var3, List<bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm> var4) {
      int var5 = 0;

      for (Entry var7 : this.bslupatiqwrcmlcvttf.entrySet()) {
         if ((Long)var7.getKey() != var1) {
            var5 += ((bplvcsrhljnbrdcrqen.bkctflqpmnptkckehdv)var7.getValue()).storage.size();
         }
      }

      int var8 = Math.max(0, 2048 - var5);
      if (var4.size() > var8) {
         var4 = List.copyOf(var4.subList(0, var8));
         this.limited = true;
      }

      bplvcsrhljnbrdcrqen.bkctflqpmnptkckehdv var9 = new bplvcsrhljnbrdcrqen.bkctflqpmnptkckehdv(var3, var4);
      if (!var9.equals(this.bslupatiqwrcmlcvttf.put(var1, var9))) {
         this.revision++;
      }
   }

   private void bldznyoxogfwmrkmgfu() {
      this.bgplwqxzmlbfuypntmf = null;
      this.bwqxdwoznqbwssdnboz = null;
      this.bhyeatpazdkwcevxshg = null;
      this.bgpcrwsmfzhiqrwecwj.clear();
      this.bcnmkfutgqwmhtjnayj = 0;
   }

   private void baslxqtbkepyphpwjjd() {
      this.bzsgrjpclwwadnpsmwh.addLast(this.bgplwqxzmlbfuypntmf);
      this.bldznyoxogfwmrkmgfu();
   }

   private int bzxzbctpbvwkebephnx(int var1) {
      if (this.bqdybibhqswstuapocy != this.revision) {
         ArrayList var2 = new ArrayList();
         this.bslupatiqwrcmlcvttf.entrySet().stream().sorted(Entry.comparingByKey()).forEach(var2x -> {
            for (bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm var4x : ((bplvcsrhljnbrdcrqen.bkctflqpmnptkckehdv)var2x.getValue()).storage) {
               if (var2.size() < 1024) {
                  var2.add(var4x);
               } else {
                  this.limited = true;
               }
            }
         });
         var2.sort(bfrofwbazkhzedbpcdo);
         this.positions = List.copyOf(var2);
         this.bycfrdwrthlnujvqwvw = new int[this.positions.size()];
         int var3 = 0;

         while (var3 < this.bycfrdwrthlnujvqwvw.length) {
            this.bycfrdwrthlnujvqwvw[var3] = var3++;
         }

         this.bvtzvbvphsyzhdvvurb = 0;
         this.bjqkxcwjuigeniqsbzh = 1;
         this.bqdybibhqswstuapocy = this.revision;
      }

      int var11 = 0;

      while (this.bvtzvbvphsyzhdvvurb < this.positions.size() - 1 && var11 < var1) {
         bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm var12 = (bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm)this.positions.get(this.bvtzvbvphsyzhdvvurb);
         bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm var4 = (bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm)this.positions.get(this.bjqkxcwjuigeniqsbzh);
         long var5 = (long)var12.x - var4.x;
         long var7 = (long)var12.y - var4.y;
         long var9 = (long)var12.z - var4.z;
         if (Math.abs(var5) <= this.bkivhawoezanwfpzwdf
            && Math.abs(var7) <= this.bkivhawoezanwfpzwdf
            && Math.abs(var9) <= this.bkivhawoezanwfpzwdf
            && var5 * var5 + var7 * var7 + var9 * var9 <= (long)this.bkivhawoezanwfpzwdf * this.bkivhawoezanwfpzwdf) {
            this.bycfrdwrthlnujvqwvw[this.birkdwfmnwcvxwshjft(this.bjqkxcwjuigeniqsbzh)] = this.birkdwfmnwcvxwshjft(this.bvtzvbvphsyzhdvvurb);
         }

         var11++;
         if (++this.bjqkxcwjuigeniqsbzh >= this.positions.size()) {
            this.bvtzvbvphsyzhdvvurb++;
            this.bjqkxcwjuigeniqsbzh = this.bvtzvbvphsyzhdvvurb + 1;
         }
      }

      if (this.bycfrdwrthlnujvqwvw != null && this.bvtzvbvphsyzhdvvurb >= this.positions.size() - 1) {
         HashMap var13 = new HashMap();

         for (int var14 = 0; var14 < this.positions.size(); var14++) {
            ((List)var13.computeIfAbsent(this.birkdwfmnwcvxwshjft(var14), var0 -> new ArrayList()))
               .add((bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm)this.positions.get(var14));
         }

         ArrayList var15 = new ArrayList();

         for (List var6 : var13.values()) {
            if (var6.size() >= this.bxjhfgfrqcitzdhyfxg) {
               var15.add(bsnsgoscledcgljnroo(var6));
            }
         }

         var15.sort(
            Comparator.comparingInt(bplvcsrhljnbrdcrqen.bfxqezogxjgsojjjzvw::minX)
               .thenComparingInt(bplvcsrhljnbrdcrqen.bfxqezogxjgsojjjzvw::minY)
               .thenComparingInt(bplvcsrhljnbrdcrqen.bfxqezogxjgsojjjzvw::minZ)
         );
         this.btxsglmrmjcgidxgfkh = List.copyOf(var15);
         this.bycfrdwrthlnujvqwvw = null;
      }

      return var11;
   }

   private int birkdwfmnwcvxwshjft(int var1) {
      int var2 = var1;

      while (this.bycfrdwrthlnujvqwvw[var2] != var2) {
         var2 = this.bycfrdwrthlnujvqwvw[var2];
      }

      while (this.bycfrdwrthlnujvqwvw[var1] != var1) {
         int var3 = this.bycfrdwrthlnujvqwvw[var1];
         this.bycfrdwrthlnujvqwvw[var1] = var2;
         var1 = var3;
      }

      return var2;
   }

   private static bplvcsrhljnbrdcrqen.bfxqezogxjgsojjjzvw bsnsgoscledcgljnroo(List<bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm> var0) {
      int var1 = Integer.MAX_VALUE;
      int var2 = var1;
      int var3 = var1;
      int var4 = Integer.MIN_VALUE;
      int var5 = var4;
      int var6 = var4;

      for (bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm var8 : var0) {
         var1 = Math.min(var1, var8.x);
         var2 = Math.min(var2, var8.y);
         var3 = Math.min(var3, var8.z);
         var4 = Math.max(var4, var8.x + 1);
         var5 = Math.max(var5, var8.y + 1);
         var6 = Math.max(var6, var8.z + 1);
      }

      return new bplvcsrhljnbrdcrqen.bfxqezogxjgsojjjzvw(List.copyOf(var0), var1, var2, var3, var4, var5, var6);
   }

   public List<bplvcsrhljnbrdcrqen.bfxqezogxjgsojjjzvw> bkctflqpmnptkckehdv(bplvcsrhljnbrdcrqen.bvvjsfohvxmiundfxqx var1, int var2, int var3, int var4) {
      if (!this.bkctflqpmnptkckehdv(var1, var2, var3)) {
         return List.of();
      } else {
         ArrayList var5 = new ArrayList();

         for (bplvcsrhljnbrdcrqen.bfxqezogxjgsojjjzvw var7 : this.btxsglmrmjcgidxgfkh) {
            boolean var8 = true;

            for (bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm var10 : var7.members) {
               if (!var1.bkctflqpmnptkckehdv(var10)) {
                  var8 = false;
                  break;
               }
            }

            if (var8) {
               var5.add(var7);
            }

            if (var5.size() >= Math.max(1, Math.min(128, var4))) {
               break;
            }
         }

         return List.copyOf(var5);
      }
   }

   public int bnhjuuzbtwpnyqsllju() {
      return this.bslupatiqwrcmlcvttf.size();
   }

   public boolean limited() {
      return this.limited;
   }

   public interface benumylyzzmtucdkghr {
      Object identity();

      Iterator<bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm> bjgpiuyxzfxfoicnnsy();
   }

   public record bfxqezogxjgsojjjzvw(List<bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm> members, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
   }

   public record bgwhwihbukxgcmfkmlw(int chunkLookups, int inspectedEntities, int groupingChecks, boolean limited) {
   }

   private record bkctflqpmnptkckehdv(Object identity, List<bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm> storage) {
   }

   public record bsxubcxqdnuuobulofm(int x, int y, int z, Object chunkIdentity) {
   }

   public interface bvvjsfohvxmiundfxqx {
      Object world();

      Object player();

      Object connection();

      Set<Long> bagpzunnytrytsxhbjc();

      bplvcsrhljnbrdcrqen.benumylyzzmtucdkghr bqwldmlztkweodsmmvg(long var1);

      boolean bkctflqpmnptkckehdv(bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm var1);
   }
}
