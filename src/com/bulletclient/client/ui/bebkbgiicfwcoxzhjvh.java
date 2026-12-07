package com.bulletclient.client.ui;

public final class bebkbgiicfwcoxzhjvh {
   private static final int bjostgeidekiwufmfbs = 8;
   private boolean bdswrhqeryoaxretbyy;
   private int bhgvicztkhmnhcjgncv;
   private bebkbgiicfwcoxzhjvh.bkctflqpmnptkckehdv basuospfgpagjbbbjdn = new bebkbgiicfwcoxzhjvh.bkctflqpmnptkckehdv(0, 0, 0, 0, 0);

   public boolean bxudidcmgdqoyjtrsqi() {
      return this.bdswrhqeryoaxretbyy;
   }

   public int scroll() {
      return this.bhgvicztkhmnhcjgncv;
   }

   public bebkbgiicfwcoxzhjvh.bkctflqpmnptkckehdv bgroprpjjowvmltakwc() {
      return this.basuospfgpagjbbbjdn;
   }

   public boolean contains(int var1, int var2) {
      return this.bdswrhqeryoaxretbyy && this.basuospfgpagjbbbjdn.contains(var1, var2);
   }

   public void bbjjsjnzyqnsdeiobti() {
      this.bdswrhqeryoaxretbyy = true;
      this.bhgvicztkhmnhcjgncv = 0;
   }

   public void close() {
      this.bdswrhqeryoaxretbyy = false;
      this.bhgvicztkhmnhcjgncv = 0;
   }

   public static int bdluwaykotlusfilabl(int var0, int var1) {
      return Math.max(1, Math.min(Math.max(260, var0), var1 - 16));
   }

   public void benumylyzzmtucdkghr(int var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = Math.max(1, var5 - 16);
      var3 = Math.max(1, Math.min(var3, var7));
      int var8 = Math.max(8, Math.min(var1 - var3, var5 - 8 - var3));
      int var9 = Math.max(8, Math.min(var2, Math.max(8, var6 - 8 - 1)));
      int var10 = Math.max(1, Math.min(var4, var6 - 8 - var9));
      this.basuospfgpagjbbbjdn = new bebkbgiicfwcoxzhjvh.bkctflqpmnptkckehdv(var8, var9, var3, var10, Math.max(0, var4 - var10));
      this.bhgvicztkhmnhcjgncv = Math.max(0, Math.min(this.bhgvicztkhmnhcjgncv, this.basuospfgpagjbbbjdn.maxScroll()));
   }

   public void bygcbzhhqfasvdhrspw(double var1) {
      if (this.bdswrhqeryoaxretbyy && Double.isFinite(var1)) {
         double var3 = this.bhgvicztkhmnhcjgncv - var1 * 36.0;
         this.bhgvicztkhmnhcjgncv = (int)Math.round(Math.max(0.0, Math.min(this.basuospfgpagjbbbjdn.maxScroll(), var3)));
      }
   }

   public record bkctflqpmnptkckehdv(int x, int y, int width, int height, int maxScroll) {
      public boolean contains(int var1, int var2) {
         return var1 >= this.x && var2 >= this.y && var1 < this.x + this.width && var2 < this.y + this.height;
      }
   }
}
