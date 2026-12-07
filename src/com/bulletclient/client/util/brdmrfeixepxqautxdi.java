package com.bulletclient.client.util;

import java.util.HashSet;
import java.util.Set;

public final class brdmrfeixepxqautxdi {
   private static final int[] bhdmhvbacppxfvgoiid = new int[]{4, 3, 2, 1, 1};
   private static final int[] bfwwtleetryhdaibrlz = new int[]{12, 9, 6, 4, 2};
   private int bxwewghfedsgmneqezo;
   private final Set<brdmrfeixepxqautxdi.bfxqezogxjgsojjjzvw> bhfgueerstkqdbnuzmm = new HashSet();
   private int bwkbrmhclktslbfbvka;
   private int bgldzxarascnobyiwgs;
   private int bpadahtmllfwitwfhup;
   private int minX = Integer.MAX_VALUE;
   private int minY = Integer.MAX_VALUE;
   private int minZ = Integer.MAX_VALUE;
   private int maxX = Integer.MIN_VALUE;
   private int maxY = Integer.MIN_VALUE;
   private int maxZ = Integer.MIN_VALUE;

   public void bkctflqpmnptkckehdv(int var1, int var2, int var3, int[] var4) {
      if (var4 == null || var4.length != 6) {
         throw new IllegalArgumentException("Six faces are required");
      } else if (var1 != Integer.MAX_VALUE && var2 != Integer.MAX_VALUE && var3 != Integer.MAX_VALUE) {
         int var5 = 0;
         int var6 = 0;

         for (int var10 : var4) {
            if (var10 < -1 || var10 > 4) {
               throw new IllegalArgumentException("Invalid amethyst stage");
            }

            if (var10 > 0) {
               var6++;
            }

            if (var10 == 4) {
               var5++;
            }
         }

         if (this.bhfgueerstkqdbnuzmm.add(new brdmrfeixepxqautxdi.bfxqezogxjgsojjjzvw(var1, var2, var3))) {
            this.bgldzxarascnobyiwgs = brxpnmzptdkxjeztnus(this.bgldzxarascnobyiwgs, var5);
            this.bpadahtmllfwitwfhup = brxpnmzptdkxjeztnus(this.bpadahtmllfwitwfhup, var6);
            if (var5 >= 2) {
               this.bxwewghfedsgmneqezo = brxpnmzptdkxjeztnus(this.bxwewghfedsgmneqezo, 1);
               this.bwkbrmhclktslbfbvka = brxpnmzptdkxjeztnus(this.bwkbrmhclktslbfbvka, var5);
               this.minX = Math.min(this.minX, var1);
               this.minY = Math.min(this.minY, var2);
               this.minZ = Math.min(this.minZ, var3);
               this.maxX = Math.max(this.maxX, var1 + 1);
               this.maxY = Math.max(this.maxY, var2 + 1);
               this.maxZ = Math.max(this.maxZ, var3 + 1);
            }
         }
      } else {
         throw new IllegalArgumentException("Coordinates must admit an exclusive upper bound");
      }
   }

   public brdmrfeixepxqautxdi.benumylyzzmtucdkghr byxblxuzurqlocfijtg() {
      bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv var1 = this.bxwewghfedsgmneqezo == 0
         ? null
         : new bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
      return new brdmrfeixepxqautxdi.benumylyzzmtucdkghr(
         var1, this.bxwewghfedsgmneqezo, this.bwkbrmhclktslbfbvka, this.bgldzxarascnobyiwgs, this.bpadahtmllfwitwfhup
      );
   }

   private static int brxpnmzptdkxjeztnus(int var0, int var1) {
      return (int)Math.min(2147483647L, (long)var0 + var1);
   }

   public record benumylyzzmtucdkghr(bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv bounds, int grownSources, int grownFaces, int matureFaces, int observedBuds) {
      public brdmrfeixepxqautxdi.bkctflqpmnptkckehdv result(int var1) {
         int var2 = Math.max(1, Math.min(5, var1)) - 1;
         boolean var3 = this.bounds != null
            && this.grownSources >= brdmrfeixepxqautxdi.bhdmhvbacppxfvgoiid[var2]
            && this.grownFaces >= brdmrfeixepxqautxdi.bfwwtleetryhdaibrlz[var2];
         int var4 = var3 ? (int)Math.min(80L, this.grownSources * 8L + this.grownFaces * 2L) : 0;
         return new brdmrfeixepxqautxdi.bkctflqpmnptkckehdv(
            var3 ? this.bounds : null, this.grownSources, this.grownFaces, this.matureFaces, this.observedBuds, var4
         );
      }
   }

   private record bfxqezogxjgsojjjzvw(int x, int y, int z) {
   }

   public record bkctflqpmnptkckehdv(
      bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv bounds, int grownSources, int grownFaces, int matureFaces, int observedBuds, int points
   ) {
   }
}
