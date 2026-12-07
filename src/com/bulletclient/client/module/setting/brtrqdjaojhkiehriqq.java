package com.bulletclient.client.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class brtrqdjaojhkiehriqq extends bssjifcbliuubueddkh {
   private final double bofqhfounzkrpgisdnt;
   private final double butpgggyttrghyiotnl;
   private final boolean bspqjkqwkbopdyywnyv;
   private final double bpdhpfkcbnrtxmerytr;
   private double birdjamjglzkfhnqcfz;
   private final double bqchkthxaghyarsqjbl;

   public brtrqdjaojhkiehriqq(String var1, double var2, double var4, double var6, boolean var8) {
      this(var1, var2, var4, var6, var8, 0.0);
   }

   public brtrqdjaojhkiehriqq(String var1, double var2, double var4, double var6, boolean var8, double var9) {
      super(var1);
      this.bofqhfounzkrpgisdnt = var4;
      this.butpgggyttrghyiotnl = var6;
      this.bspqjkqwkbopdyywnyv = var8;
      this.bpdhpfkcbnrtxmerytr = var9;
      this.bvgzgwrclrwtmyyzdmz(var2);
      this.bqchkthxaghyarsqjbl = this.birdjamjglzkfhnqcfz;
   }

   public brtrqdjaojhkiehriqq(String var1, String var2, double var3, double var5, double var7, boolean var9, double var10) {
      super(var1, var2);
      this.bofqhfounzkrpgisdnt = var5;
      this.butpgggyttrghyiotnl = var7;
      this.bspqjkqwkbopdyywnyv = var9;
      this.bpdhpfkcbnrtxmerytr = var10;
      this.bvgzgwrclrwtmyyzdmz(var3);
      this.bqchkthxaghyarsqjbl = this.birdjamjglzkfhnqcfz;
   }

   @Override
   public void bobwzwehhhdsnmvhjhg() {
      this.bvgzgwrclrwtmyyzdmz(this.bqchkthxaghyarsqjbl);
   }

   @Override
   public JsonElement brlqdiqbzxptcpxnwgb() {
      return new JsonPrimitive(this.birdjamjglzkfhnqcfz);
   }

   @Override
   public void benumylyzzmtucdkghr(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         this.bvgzgwrclrwtmyyzdmz(var1.getAsDouble());
      }
   }

   public double bhjfvyxsgudcgswdbor() {
      return this.birdjamjglzkfhnqcfz;
   }

   public int bgchnprwtirmjdwzuhn() {
      return (int)Math.round(this.birdjamjglzkfhnqcfz);
   }

   public void bvgzgwrclrwtmyyzdmz(double var1) {
      double var3 = Math.max(this.bofqhfounzkrpgisdnt, Math.min(var1, this.butpgggyttrghyiotnl));
      if (this.bspqjkqwkbopdyywnyv) {
         this.birdjamjglzkfhnqcfz = Math.round(var3);
      } else if (this.bpdhpfkcbnrtxmerytr > 0.0) {
         double var5 = this.bofqhfounzkrpgisdnt + Math.round((var3 - this.bofqhfounzkrpgisdnt) / this.bpdhpfkcbnrtxmerytr) * this.bpdhpfkcbnrtxmerytr;
         this.birdjamjglzkfhnqcfz = Math.round(var5 * 1000000.0) / 1000000.0;
      } else {
         this.birdjamjglzkfhnqcfz = var3;
      }
   }

   public double bltbyttwngqgzxowjpf() {
      return this.bofqhfounzkrpgisdnt;
   }

   public double bytteyvhngibwugnnoe() {
      return this.butpgggyttrghyiotnl;
   }

   public boolean bkrdhceilmpkebderhj() {
      return this.bspqjkqwkbopdyywnyv;
   }

   public double bvfdkggjqddsjbfwtoe() {
      return this.bpdhpfkcbnrtxmerytr;
   }
}
