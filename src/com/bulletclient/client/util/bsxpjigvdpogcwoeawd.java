package com.bulletclient.client.util;

public final class bsxpjigvdpogcwoeawd {
   private bsxpjigvdpogcwoeawd.benumylyzzmtucdkghr btkwdkjlrtkqjexmrvg;
   private bsxpjigvdpogcwoeawd.benumylyzzmtucdkghr bxsjeohqakejacglrpy;
   private String beihmymaeylfcsnlbzn = "";
   private String buibmarfofxjedffypx = "";
   private long brplbkjuuhhdrhaffev = Long.MIN_VALUE;
   private long bhjizpbtgdzhfwbudto;
   private long bhchzcpptyvoksmewkr;
   private int bepfzrujyuztsxvtxzt;
   private int bgfjoltlntmvvcvaaig;

   public static bsxpjigvdpogcwoeawd.benumylyzzmtucdkghr bkctflqpmnptkckehdv(bsxpjigvdpogcwoeawd.bfxqezogxjgsojjjzvw var0) {
      if (var0 == null) {
         return null;
      } else if (var0.mace()) {
         return bsxpjigvdpogcwoeawd.benumylyzzmtucdkghr.MACE;
      } else if (var0.crystal() && var0.obsidian()) {
         return bsxpjigvdpogcwoeawd.benumylyzzmtucdkghr.CRYSTAL;
      } else if (var0.healingSlots() >= 2) {
         return bsxpjigvdpogcwoeawd.benumylyzzmtucdkghr.POT;
      } else if (var0.cobweb() && var0.water() && var0.lava()) {
         return bsxpjigvdpogcwoeawd.benumylyzzmtucdkghr.UHC;
      } else {
         return var0.sword() ? bsxpjigvdpogcwoeawd.benumylyzzmtucdkghr.SWORD : null;
      }
   }

   public bsxpjigvdpogcwoeawd.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      long var1, bsxpjigvdpogcwoeawd.benumylyzzmtucdkghr var3, String var4, int var5, boolean var6
   ) {
      if (this.brplbkjuuhhdrhaffev != Long.MIN_VALUE && var1 < this.brplbkjuuhhdrhaffev) {
         this.bobwzwehhhdsnmvhjhg();
      }

      if (Math.floorMod(var1, 10) == 0 && var1 != this.brplbkjuuhhdrhaffev) {
         this.brplbkjuuhhdrhaffev = var1;
         String var7 = var4 == null ? "" : var4.strip();
         if (var3 != this.btkwdkjlrtkqjexmrvg || !var7.equals(this.beihmymaeylfcsnlbzn)) {
            this.btkwdkjlrtkqjexmrvg = var3;
            this.beihmymaeylfcsnlbzn = var7;
            this.bepfzrujyuztsxvtxzt = this.bgfjoltlntmvvcvaaig = 0;
            this.bhjizpbtgdzhfwbudto = var1;
            this.bhchzcpptyvoksmewkr++;
            if (var3 == null) {
               this.bxsjeohqakejacglrpy = null;
               this.buibmarfofxjedffypx = "";
            }

            return null;
         } else if (var3 == null) {
            return null;
         } else {
            this.bepfzrujyuztsxvtxzt = Math.min(100, this.bepfzrujyuztsxvtxzt + 10);
            return !var7.isBlank()
                  && (var3 != this.bxsjeohqakejacglrpy || !var7.equals(this.buibmarfofxjedffypx))
                  && this.bepfzrujyuztsxvtxzt >= Math.max(5, Math.min(100, var5))
                  && !var6
                  && var1 >= this.bhjizpbtgdzhfwbudto
               ? new bsxpjigvdpogcwoeawd.bkctflqpmnptkckehdv(var3, var7, this.bhchzcpptyvoksmewkr)
               : null;
         }
      } else {
         return null;
      }
   }

   public boolean bkctflqpmnptkckehdv(bsxpjigvdpogcwoeawd.bkctflqpmnptkckehdv var1, boolean var2, long var3, int var5) {
      if (var1 != null
         && var1.generation() == this.bhchzcpptyvoksmewkr
         && var1.kit() == this.btkwdkjlrtkqjexmrvg
         && var1.profile().equals(this.beihmymaeylfcsnlbzn)) {
         this.bhchzcpptyvoksmewkr++;
         if (var2) {
            this.bxsjeohqakejacglrpy = this.btkwdkjlrtkqjexmrvg;
            this.buibmarfofxjedffypx = this.beihmymaeylfcsnlbzn;
            this.bgfjoltlntmvvcvaaig = 0;
         } else {
            int var6 = Math.max(20, Math.min(200, var5));
            int var7 = (int)Math.min(200L, (long)var6 << Math.min(this.bgfjoltlntmvvcvaaig, 4));
            this.bgfjoltlntmvvcvaaig = Math.min(5, this.bgfjoltlntmvvcvaaig + 1);
            this.bhjizpbtgdzhfwbudto = var3 + var7;
         }

         return true;
      } else {
         return false;
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.btkwdkjlrtkqjexmrvg = this.bxsjeohqakejacglrpy = null;
      this.beihmymaeylfcsnlbzn = this.buibmarfofxjedffypx = "";
      this.brplbkjuuhhdrhaffev = Long.MIN_VALUE;
      this.bhjizpbtgdzhfwbudto = 0L;
      this.bepfzrujyuztsxvtxzt = this.bgfjoltlntmvvcvaaig = 0;
      this.bhchzcpptyvoksmewkr++;
   }

   public static enum benumylyzzmtucdkghr {
      MACE("Mace"),
      CRYSTAL("Crystal"),
      POT("Pot"),
      UHC("UHC"),
      SWORD("Sword");

      private final String label;

      private benumylyzzmtucdkghr(String var3) {
         this.label = var3;
      }

      public String label() {
         return this.label;
      }
   }

   public record bfxqezogxjgsojjjzvw(
      boolean sword, boolean mace, boolean crystal, boolean obsidian, boolean cobweb, boolean water, boolean lava, int healingSlots
   ) {
   }

   public record bkctflqpmnptkckehdv(bsxpjigvdpogcwoeawd.benumylyzzmtucdkghr kit, String profile, long generation) {
   }
}
