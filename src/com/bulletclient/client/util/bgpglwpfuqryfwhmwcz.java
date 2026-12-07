package com.bulletclient.client.util;

public final class bgpglwpfuqryfwhmwcz {
   public static final int bpznohgwrudvqlkvipm = 20;
   public static final long btrqgrgjwfmhduzxstx = 1450000000L;
   private int bkpmexdcohawsxqclyd;
   private boolean bqxqlxuaxdctnzuigyi;
   private boolean bbfogsgckwodowsqvoi;
   private long bypyykijmfgchxsgubl;
   private long bkdieggegvumxymcfxk;

   public void bobwzwehhhdsnmvhjhg() {
      this.bkpmexdcohawsxqclyd = 0;
      this.bqxqlxuaxdctnzuigyi = this.bbfogsgckwodowsqvoi = false;
      this.bypyykijmfgchxsgubl = this.bkdieggegvumxymcfxk = 0L;
   }

   public void bnrixwrapfitbahpkvn(long var1) {
      this.bobwzwehhhdsnmvhjhg();
      this.bqxqlxuaxdctnzuigyi = true;
      this.bypyykijmfgchxsgubl = var1;
   }

   private void bgvhmxwsciufdwwectb(long var1) {
      if (this.bbfogsgckwodowsqvoi && var1 - this.bkdieggegvumxymcfxk >= 1450000000L) {
         this.bkpmexdcohawsxqclyd = 0;
         this.bbfogsgckwodowsqvoi = false;
      }
   }

   public boolean bcrzzofeumkoltukdab(long var1) {
      this.bgvhmxwsciufdwwectb(var1);
      return !this.bbfogsgckwodowsqvoi;
   }

   public boolean buqnhhqfbobpqigaewe(long var1) {
      if (!this.bcrzzofeumkoltukdab(var1)) {
         return false;
      } else {
         this.bkpmexdcohawsxqclyd++;
         this.bypyykijmfgchxsgubl = var1;
         this.bqxqlxuaxdctnzuigyi = true;
         if (this.bkpmexdcohawsxqclyd == 20) {
            this.bbfogsgckwodowsqvoi = true;
            this.bkdieggegvumxymcfxk = var1;
         }

         return true;
      }
   }

   public bgpglwpfuqryfwhmwcz.bkctflqpmnptkckehdv bixdjmcqmjqfaeqceiz(long var1) {
      this.bgvhmxwsciufdwwectb(var1);
      double var3 = this.bqxqlxuaxdctnzuigyi ? Math.max(0.0, (var1 - this.bypyykijmfgchxsgubl) / 1.0E9) : 1.0;
      float var5 = (float)Math.max(0.0, 1.0 - var3 / 0.24);
      float var6 = var5 * var5 * (float)Math.min(1.0, var3 / 0.015);
      float var7 = this.bqxqlxuaxdctnzuigyi ? (float)Math.max(0.0, 1.0 - var3 / 0.065) : 0.0F;
      double var8 = this.bbfogsgckwodowsqvoi ? Math.clamp((var1 - this.bkdieggegvumxymcfxk) / 1.45E9, 0.0, 1.0) : 0.0;
      float var10 = this.bbfogsgckwodowsqvoi ? (float)Math.sin(Math.PI * var8) : 0.0F;
      return new bgpglwpfuqryfwhmwcz.bkctflqpmnptkckehdv(var6, var7, var10, 20 - this.bkpmexdcohawsxqclyd, this.bbfogsgckwodowsqvoi);
   }

   public static boolean brtrqdjaojhkiehriqq(String var0, boolean var1) {
      return "Both".equals(var0) || (var1 ? "First Person".equals(var0) : "Third Person".equals(var0));
   }

   public record bkctflqpmnptkckehdv(float recoil, float flash, float reload, int ammo, boolean reloading) {
   }
}
