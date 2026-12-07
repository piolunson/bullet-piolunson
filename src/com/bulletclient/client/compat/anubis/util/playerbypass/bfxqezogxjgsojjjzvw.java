package com.bulletclient.client.compat.anubis.util.playerbypass;

import java.util.Arrays;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bfxqezogxjgsojjjzvw {
   public static final int bzgkgghrfiescbhdhbv = 62;
   public final int byqqpbvyrdtmpaqyoyo;
   public final int blzmpndmmeqfuweqxec;
   public final bgwhwihbukxgcmfkmlw[] bvfsbhtlrevzoewodss;

   public bfxqezogxjgsojjjzvw(int var1, int var2) {
      this.byqqpbvyrdtmpaqyoyo = var1;
      this.blzmpndmmeqfuweqxec = var2;
      this.bvfsbhtlrevzoewodss = new bgwhwihbukxgcmfkmlw[var1 + 2];
      Arrays.fill(this.bvfsbhtlrevzoewodss, bgwhwihbukxgcmfkmlw.UNKNOWN);
   }

   public boolean bpbmvyjjasllmwxqosu() {
      for (int var1 = 1; var1 < this.byqqpbvyrdtmpaqyoyo + 1; var1++) {
         if (bvgzgwrclrwtmyyzdmz(var1, this.blzmpndmmeqfuweqxec) && this.bvfsbhtlrevzoewodss[var1] == bgwhwihbukxgcmfkmlw.ZEROED_PRESENT) {
            return true;
         }
      }

      return false;
   }

   static boolean bvgzgwrclrwtmyyzdmz(int var0, int var1) {
      return (var1 + var0 - 1) * 16 + 15 < 62;
   }
}
