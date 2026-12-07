package com.bulletclient.client.util;

public final class bwuobihozjoggitclih {
   public static final int bhxliiflnmusoeytsqt = 20;
   private boolean bbyqkpbgykuxfyclqxa;
   private boolean byyiknxeycspfxudnqm;
   private int bpbildvdhfskunohmyq;

   public void bhoxsfmfzgalrtsyaxx(int var1) {
      this.bbyqkpbgykuxfyclqxa = true;
      this.byyiknxeycspfxudnqm = false;
      this.bpbildvdhfskunohmyq = var1;
   }

   public void bfohbwvyecykoggyrai(boolean var1) {
      if (this.bbyqkpbgykuxfyclqxa) {
         if (var1) {
            this.byyiknxeycspfxudnqm = true;
         } else {
            this.bupjcdexpmkvgzzrtxp();
         }
      }
   }

   public boolean active() {
      return this.bbyqkpbgykuxfyclqxa;
   }

   public boolean bbommqicrrgcgiwqodo(int var1) {
      long var2 = (long)var1 - this.bpbildvdhfskunohmyq;
      return this.bbyqkpbgykuxfyclqxa && (var2 < 0L || var2 > 20L);
   }

   public boolean bobwzwehhhdsnmvhjhg(int var1, boolean var2) {
      return this.bbyqkpbgykuxfyclqxa && this.byyiknxeycspfxudnqm && !var2 && !this.bbommqicrrgcgiwqodo(var1) && var1 > this.bpbildvdhfskunohmyq;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bbyqkpbgykuxfyclqxa = this.byyiknxeycspfxudnqm = false;
      this.bpbildvdhfskunohmyq = 0;
   }
}
