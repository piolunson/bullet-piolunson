package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class bdqicpzorlqgkkhgbee {
   public static final int bhvmfrvcblgdcnbahzc = 128;
   public static final int bnjoqejovtvteewdxyy = 256;

   private bdqicpzorlqgkkhgbee() {
   }

   public static bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var0, int var1, int var2, bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv var3
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, -1);
   }

   public static bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var0, int var1, int var2, bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv var3, int var4
   ) {
      if (var3 == bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv.PICKUP) {
         return bkctflqpmnptkckehdv(var0, var1, var2);
      } else if (var1 >= 0 && var1 < var0.slots().size() && var0.cursor().empty()) {
         ArrayList var5 = new ArrayList(var0.slots());
         bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var6 = var0.offhand();
         if (var3 == bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv.THROW && var2 == 1) {
            var5.set(var1, bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm.EMPTY);
            if (var1 == var0.offhandSlot()) {
               var6 = bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm.EMPTY;
            }
         } else if (var3 == bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv.SWAP && var2 == 40 && var1 != var0.offhandSlot()) {
            bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var8 = (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var5.get(var1);
            var5.set(var1, var6);
            var6 = var8;
            if (var0.offhandSlot() >= 0) {
               var5.set(var0.offhandSlot(), var8);
            }
         } else {
            if (var3 != bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv.SWAP
               || var2 < 0
               || var2 > 8
               || var4 < 0
               || var4 >= var5.size()
               || var4 == var1
               || var4 == var0.offhandSlot()) {
               throw new IllegalArgumentException("Unsupported action/button");
            }

            bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var7 = (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var5.get(var1);
            var5.set(var1, (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var5.get(var4));
            var5.set(var4, var7);
            if (var1 == var0.offhandSlot()) {
               var6 = (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var5.get(var1);
            }
         }

         return new bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx(var5, var0.cursor(), var6, var0.offhandSlot());
      } else {
         throw new IllegalArgumentException("Invalid action slot/cursor");
      }
   }

   public static bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var0, int var1, int var2) {
      if (var1 >= 0 && var1 < var0.slots().size() && var2 >= 0 && var2 <= 1) {
         ArrayList var3 = new ArrayList(var0.slots());
         bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var4 = (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var3.get(var1);
         bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var5 = var0.cursor();
         if (var5.empty()) {
            int var6 = var2 == 0 ? var4.count() : (var4.count() + 1) / 2;
            var5 = var4.count(var6);
            var4 = var4.count(var4.count() - var6);
         } else if (!var4.empty() && !var4.key().equals(var5.key())) {
            bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var8 = var4;
            var4 = var5;
            var5 = var8;
         } else {
            int var7 = Math.min(var2 == 0 ? var5.count() : 1, var5.maximum() - var4.count());
            if (var7 > 0) {
               var4 = new bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm(var5.key(), var4.count() + var7, var5.maximum());
               var5 = var5.count(var5.count() - var7);
            }
         }

         var3.set(var1, var4);
         return new bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx(
            var3, var5, var0.offhandSlot() < 0 ? var0.offhand() : (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var3.get(var0.offhandSlot()), var0.offhandSlot()
         );
      } else {
         throw new IllegalArgumentException("Invalid click");
      }
   }

   public static bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var0, int var1, int var2, String var3) {
      bdqicpzorlqgkkhgbee.benumylyzzmtucdkghr var4 = new bdqicpzorlqgkkhgbee.benumylyzzmtucdkghr(var0);
      if (var1 != var2 && !((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var0.slots().get(var1)).empty()) {
         var4.bcelhfldkdfsqcoxrsm(var1, var2);
         return var4.bewdjcrnvacfjnhmgbi(var3);
      } else {
         return null;
      }
   }

   public static bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var0, int var1, List<String> var2, int var3
   ) {
      if (var0.slots().size() == 46 && var2.size() == 9) {
         bdqicpzorlqgkkhgbee.benumylyzzmtucdkghr var4 = new bdqicpzorlqgkkhgbee.benumylyzzmtucdkghr(var0);
         int var5 = 0;

         for (int var6 = 36; var6 < 45 && var5 < Math.max(1, Math.min(9, var3)); var6++) {
            bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var7 = (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var4.buvgcghqdrbmzrwfujb.slots().get(var6);
            String var8 = var7.empty() ? (String)var2.get(var6 - 36) : var7.key();
            if (var8 != null && !var8.isEmpty() && (var7.empty() || var7.count() < var7.maximum() && var7.count() <= var1)) {
               int var9 = -1;

               for (int var10 = 9; var10 < 36; var10++) {
                  bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var11 = (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var4.buvgcghqdrbmzrwfujb.slots().get(var10);
                  if (!var11.empty()
                     && var11.key().equals(var8)
                     && (var9 < 0 || var11.count() > ((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var4.buvgcghqdrbmzrwfujb.slots().get(var9)).count())) {
                     var9 = var10;
                  }
               }

               if (var9 >= 0) {
                  var4.bcelhfldkdfsqcoxrsm(var9, var6);
                  var5++;
               }
            }
         }

         return var4.bewdjcrnvacfjnhmgbi("Refill hotbar");
      } else {
         return null;
      }
   }

   public static bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var0, Map<Integer, String> var1, boolean var2, Set<Integer> var3
   ) {
      if (var0.slots().size() != 46) {
         return null;
      } else {
         bdqicpzorlqgkkhgbee.benumylyzzmtucdkghr var4 = new bdqicpzorlqgkkhgbee.benumylyzzmtucdkghr(var0);
         HashSet var5 = new HashSet(var3);

         for (int var6 = 9; var6 <= 45; var6++) {
            if (var1.containsKey(var6) && !var5.contains(var6)) {
               String var7 = (String)var1.get(var6);
               bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var8 = (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var4.buvgcghqdrbmzrwfujb.slots().get(var6);
               if (!var7.isEmpty()) {
                  if (var8.key().equals(var7)) {
                     var5.add(var6);
                  } else {
                     int var9 = -1;

                     for (int var10 = 9; var10 <= 45; var10++) {
                        if (!var5.contains(var10) && ((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var4.buvgcghqdrbmzrwfujb.slots().get(var10)).key().equals(var7)) {
                           var9 = var10;
                           break;
                        }
                     }

                     if (var9 >= 0) {
                        var4.bcelhfldkdfsqcoxrsm(var9, var6);
                        var5.add(var6);
                     }
                  }
               }
            }
         }

         if (var2) {
            for (int var11 = 9; var11 <= 45; var11++) {
               if (!var3.contains(var11)
                  && var1.containsKey(var11)
                  && ((String)var1.get(var11)).isEmpty()
                  && !((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var4.buvgcghqdrbmzrwfujb.slots().get(var11)).empty()) {
                  for (int var12 = 9; var12 < 36; var12++) {
                     if (!var3.contains(var12)
                        && !var1.containsKey(var12)
                        && ((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var4.buvgcghqdrbmzrwfujb.slots().get(var12)).empty()) {
                        var4.bcelhfldkdfsqcoxrsm(var11, var12);
                        break;
                     }
                  }
               }
            }
         }

         return var4.bewdjcrnvacfjnhmgbi("Restore inventory layout");
      }
   }

   public static bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var0, Map<Integer, Double> var1, Map<Integer, Integer> var2, Set<Integer> var3, double var4
   ) {
      if (var0.slots().size() != 46) {
         return null;
      } else {
         bdqicpzorlqgkkhgbee.benumylyzzmtucdkghr var6 = new bdqicpzorlqgkkhgbee.benumylyzzmtucdkghr(var0);

         for (int var7 = 5; var7 <= 8; var7++) {
            if (!var3.contains(var7)) {
               double var8 = (Double)var1.getOrDefault(var7, 0.0);
               double var10 = var8 + var4;
               int var12 = -1;

               for (int var13 = 9; var13 < 45; var13++) {
                  if (!var3.contains(var13) && (Integer)var2.getOrDefault(var13, -1) == var7) {
                     double var14 = (Double)var1.getOrDefault(var13, -1.0);
                     if (var14 > var10) {
                        var12 = var13;
                        var10 = var14;
                     }
                  }
               }

               if (var12 >= 0) {
                  var6.bcelhfldkdfsqcoxrsm(var12, var7);
               }
            }
         }

         return var6.bewdjcrnvacfjnhmgbi("Equip armor upgrades");
      }
   }

   public static bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var0, int var1, Set<String> var2, boolean var3, int var4, int var5
   ) {
      if (var1 == 27 && var0.slots().size() == var1 + 36 && !var2.isEmpty()) {
         bdqicpzorlqgkkhgbee.benumylyzzmtucdkghr var6 = new bdqicpzorlqgkkhgbee.benumylyzzmtucdkghr(var0);
         int var7 = 0;
         int var8 = var3 ? var0.slots().size() : var0.slots().size() - 9;

         for (int var9 = var1; var9 < var8 && var7 < Math.max(1, Math.min(9, var5)); var9++) {
            bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var10 = (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var6.buvgcghqdrbmzrwfujb.slots().get(var9);
            if (!var10.empty() && var2.contains(var10.item())) {
               int var11 = 0;

               for (int var12 = var1; var12 < var0.slots().size(); var12++) {
                  if (((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var6.buvgcghqdrbmzrwfujb.slots().get(var12)).item().equals(var10.item())) {
                     var11 += ((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var6.buvgcghqdrbmzrwfujb.slots().get(var12)).count();
                  }
               }

               int var18 = Math.min(var10.count(), Math.max(0, var11 - var4));
               if (var18 != 0) {
                  int var13 = var18;

                  for (int var14 = 0; var14 < var1 && var13 > 0; var14++) {
                     bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var15 = (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var6.buvgcghqdrbmzrwfujb.slots().get(var14);
                     if (var15.empty() || var15.key().equals(var10.key())) {
                        int var16 = Math.min(var13, var10.maximum() - var15.count());
                        if (var16 > 0) {
                           if (var6.bslzbnwiruglflymqoz.size() + var16 + 3 > 256) {
                              return var6.bewdjcrnvacfjnhmgbi("Deposit selected items");
                           }

                           var6.bxwubizsxerxvvgyccx(var9, 0);
                           if (var16 != var6.buvgcghqdrbmzrwfujb.cursor().count() && var16 != var10.maximum() - var15.count()) {
                              for (int var17 = 0; var17 < var16; var17++) {
                                 var6.bxwubizsxerxvvgyccx(var14, 1);
                              }
                           } else {
                              var6.bxwubizsxerxvvgyccx(var14, 0);
                           }

                           if (!var6.buvgcghqdrbmzrwfujb.cursor().empty()) {
                              var6.bxwubizsxerxvvgyccx(var9, 0);
                           }

                           var13 -= var16;
                        }
                     }
                  }

                  if (var13 != var18) {
                     var7++;
                  }
               }
            }
         }

         return var6.bewdjcrnvacfjnhmgbi("Deposit selected items");
      } else {
         return null;
      }
   }

   public static bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var0, int var1) {
      if (var0.cursor().empty() && var1 >= 0 && var1 < var0.slots().size() && !((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var0.slots().get(var1)).empty()) {
         ArrayList var2 = new ArrayList(var0.slots());
         var2.set(var1, bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm.EMPTY);
         bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var3 = new bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx(
            var2,
            var0.cursor(),
            var0.offhandSlot() < 0 ? var0.offhand() : (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var2.get(var0.offhandSlot()),
            var0.offhandSlot()
         );
         return new bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw(
            "Drop selected inventory item",
            List.of(new bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw(var1, 1, var0, var3, bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv.THROW))
         );
      } else {
         return null;
      }
   }

   public static bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var0, int var1) {
      if (var0.cursor().empty()
         && var1 >= 0
         && var1 < var0.slots().size()
         && var1 != var0.offhandSlot()
         && !((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var0.slots().get(var1)).empty()) {
         bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var2 = (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var0.slots().get(var1);
         ArrayList var3 = new ArrayList(var0.slots());
         var3.set(var1, var0.offhand());
         if (var0.offhandSlot() >= 0) {
            var3.set(var0.offhandSlot(), var2);
         }

         bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var4 = new bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx(var3, var0.cursor(), var2, var0.offhandSlot());
         return new bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw(
            "Swap hovered totem to offhand",
            List.of(new bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw(var1, 40, var0, var4, bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv.SWAP))
         );
      } else {
         return null;
      }
   }

   public static bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var0, int var1, int var2, int var3) {
      if (var0.cursor().empty()
         && var1 >= 0
         && var1 < var0.slots().size()
         && var1 != var0.offhandSlot()
         && var2 >= 0
         && var2 <= 8
         && var3 >= 0
         && var3 < var0.slots().size()
         && var3 != var1
         && var3 != var0.offhandSlot()
         && ((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var0.slots().get(var3)).empty()
         && !((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var0.slots().get(var1)).empty()) {
         bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var4 = bkctflqpmnptkckehdv(var0, var1, var2, bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv.SWAP, var3);
         return new bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw(
            "Refill hovered totem into hotbar",
            List.of(new bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw(var1, var2, var0, var4, bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv.SWAP, var3))
         );
      } else {
         return null;
      }
   }

   public static bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var0, int var1, boolean var2, int var3, int var4
   ) {
      if (var1 < 0
         || var1 >= var0.slots().size()
         || !((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var0.slots().get(var1)).item().equals("minecraft:totem_of_undying")) {
         return null;
      } else if (!var0.offhand().item().equals("minecraft:totem_of_undying")) {
         return benumylyzzmtucdkghr(var0, var1);
      } else {
         return var2 ? bkctflqpmnptkckehdv(var0, var1, var3, var4) : null;
      }
   }

   public static int bkctflqpmnptkckehdv(Map<Integer, String> var0, Map<Integer, Integer> var1, Set<Integer> var2) {
      for (int var4 : var2.stream().sorted().toList()) {
         String var5 = (String)var0.get(var4);
         int var6 = (Integer)var1.getOrDefault(var4, -1);
         if (var5 != null && !var5.isEmpty() && var6 >= 0) {
            for (Entry var8 : var0.entrySet()) {
               if ((Integer)var8.getKey() != var4 && var5.equals(var8.getValue()) && (Integer)var1.getOrDefault(var8.getKey(), -1) > var6) {
                  return var4;
               }
            }
         }
      }

      return -1;
   }

   private static final class benumylyzzmtucdkghr {
      bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx buvgcghqdrbmzrwfujb;
      final List<bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw> bslzbnwiruglflymqoz = new ArrayList();

      benumylyzzmtucdkghr(bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var1) {
         if (!var1.cursor().empty()) {
            throw new IllegalArgumentException("Empty cursor required");
         } else {
            this.buvgcghqdrbmzrwfujb = var1;
         }
      }

      void bxwubizsxerxvvgyccx(int var1, int var2) {
         if (this.bslzbnwiruglflymqoz.size() >= 256) {
            throw new IllegalArgumentException("Plan exceeds click budget");
         } else {
            bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var3 = bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv(this.buvgcghqdrbmzrwfujb, var1, var2);
            if (!var3.equals(this.buvgcghqdrbmzrwfujb)) {
               this.bslzbnwiruglflymqoz.add(new bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw(var1, var2, this.buvgcghqdrbmzrwfujb, var3));
               this.buvgcghqdrbmzrwfujb = var3;
            }
         }
      }

      void bcelhfldkdfsqcoxrsm(int var1, int var2) {
         this.bxwubizsxerxvvgyccx(var1, 0);
         this.bxwubizsxerxvvgyccx(var2, 0);
         if (!this.buvgcghqdrbmzrwfujb.cursor().empty()) {
            this.bxwubizsxerxvvgyccx(var1, 0);
         }
      }

      bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw bewdjcrnvacfjnhmgbi(String var1) {
         return this.bslzbnwiruglflymqoz.isEmpty() ? null : new bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw(var1, this.bslzbnwiruglflymqoz);
      }
   }

   public record bfxqezogxjgsojjjzvw(String label, List<bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw> steps) {
      public bfxqezogxjgsojjjzvw(String label, List<bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw> steps) {
         steps = List.copyOf(steps);
         if (label == null || steps.isEmpty() || steps.size() > 256) {
            throw new IllegalArgumentException("Invalid plan");
         } else if (((bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw)steps.getFirst()).before().cursor().empty()
            && ((bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw)steps.getLast()).after().cursor().empty()) {
            for (bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw var4 : steps) {
               if (var4.action() == null
                  || !bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv(var4.before(), var4.slot(), var4.button(), var4.action(), var4.swapTarget()).equals(var4.after())
                  )
                {
                  throw new IllegalArgumentException("Invalid native action prediction");
               }
            }

            for (int var6 = 1; var6 < steps.size(); var6++) {
               if (!((bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw)steps.get(var6 - 1))
                  .after()
                  .equals(((bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw)steps.get(var6)).before())) {
                  throw new IllegalArgumentException("Discontinuous plan");
               }
            }

            this.label = label;
            this.steps = steps;
         } else {
            throw new IllegalArgumentException("A transaction must start and finish with an empty cursor");
         }
      }

      public bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx before() {
         return ((bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw)this.steps.getFirst()).before();
      }

      public bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx after() {
         return ((bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw)this.steps.getLast()).after();
      }

      public Set<Integer> changedSlots() {
         HashSet var1 = new HashSet();

         for (int var2 = 0; var2 < this.before().slots().size(); var2++) {
            if (!((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)this.before().slots().get(var2)).equals(this.after().slots().get(var2))) {
               var1.add(var2);
            }
         }

         return Set.copyOf(var1);
      }

      public boolean changedOffhand() {
         return !this.before().offhand().equals(this.after().offhand());
      }
   }

   public record bgwhwihbukxgcmfkmlw(
      int slot,
      int button,
      bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx before,
      bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx after,
      bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv action,
      int swapTarget
   ) {
      public bgwhwihbukxgcmfkmlw(int var1, int var2, bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var3, bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var4) {
         this(var1, var2, var3, var4, bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv.PICKUP, -1);
      }

      public bgwhwihbukxgcmfkmlw(
         int var1,
         int var2,
         bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var3,
         bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var4,
         bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv var5
      ) {
         this(var1, var2, var3, var4, var5, -1);
      }
   }

   public static enum bkctflqpmnptkckehdv {
      PICKUP,
      THROW,
      SWAP;
   }

   public record bsxubcxqdnuuobulofm(String key, int count, int maximum) {
      public static final bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm EMPTY = new bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm("", 0, 64);

      public bsxubcxqdnuuobulofm(String key, int count, int maximum) {
         if (key != null && count >= 0 && maximum >= 1 && maximum <= 99 && count <= maximum && count == 0 == key.isEmpty()) {
            this.key = key;
            this.count = count;
            this.maximum = maximum;
         } else {
            throw new IllegalArgumentException("Invalid stack");
         }
      }

      public boolean empty() {
         return this.count == 0;
      }

      public String item() {
         int var1 = this.key.indexOf(124);
         return var1 < 0 ? this.key : this.key.substring(0, var1);
      }

      public bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm count(int var1) {
         return var1 == 0 ? EMPTY : new bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm(this.key, var1, this.maximum);
      }
   }

   public record bvvjsfohvxmiundfxqx(
      List<bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm> slots,
      bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm cursor,
      bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm offhand,
      int offhandSlot
   ) {
      public bvvjsfohvxmiundfxqx(List<bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm> var1, bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var2) {
         this(
            var1,
            var2,
            var1.size() == 46 ? (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var1.get(45) : bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm.EMPTY,
            var1.size() == 46 ? 45 : -1
         );
      }

      public bvvjsfohvxmiundfxqx(
         List<bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm> slots,
         bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm cursor,
         bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm offhand,
         int offhandSlot
      ) {
         slots = List.copyOf(slots);
         if (!slots.isEmpty()
            && slots.size() <= 128
            && cursor != null
            && offhand != null
            && offhandSlot >= -1
            && offhandSlot < slots.size()
            && (offhandSlot < 0 || ((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)slots.get(offhandSlot)).equals(offhand))) {
            this.slots = slots;
            this.cursor = cursor;
            this.offhand = offhand;
            this.offhandSlot = offhandSlot;
         } else {
            throw new IllegalArgumentException("Invalid snapshot");
         }
      }
   }
}
