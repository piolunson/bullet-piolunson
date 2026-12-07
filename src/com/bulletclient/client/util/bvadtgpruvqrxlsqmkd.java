package com.bulletclient.client.util;

import java.util.List;
import java.util.Map;
import java.util.Set;

public record bvadtgpruvqrxlsqmkd(
   List<Integer> targets,
   List<Integer> sources,
   Map<Integer, bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx> wanted,
   List<Integer> playerAddresses,
   int containerSlots
) {
   public bvadtgpruvqrxlsqmkd(
      List<Integer> targets,
      List<Integer> sources,
      Map<Integer, bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx> wanted,
      List<Integer> playerAddresses,
      int containerSlots
   ) {
      targets = List.copyOf(targets);
      sources = List.copyOf(sources);
      wanted = Map.copyOf(wanted);
      playerAddresses = List.copyOf(playerAddresses);
      this.targets = targets;
      this.sources = sources;
      this.wanted = wanted;
      this.playerAddresses = playerAddresses;
      this.containerSlots = containerSlots;
   }

   public static bvadtgpruvqrxlsqmkd create(
      List<bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw> var0, List<Integer> var1, String var2, int var3, int var4, boolean var5
   ) {
      return create(var0, var1, var2, var3, var4, var5, 0, Set.of());
   }

   public static bvadtgpruvqrxlsqmkd create(
      List<bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw> var0, List<Integer> var1, String var2, int var3, int var4, boolean var5, int var6, Set<Integer> var7
   ) {
      return bmltgtyahuzmwdhcvsh.create(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public boolean sameLayout(int var1, List<Integer> var2) {
      return var1 == this.containerSlots + 36 && this.playerAddresses.equals(var2);
   }
}
