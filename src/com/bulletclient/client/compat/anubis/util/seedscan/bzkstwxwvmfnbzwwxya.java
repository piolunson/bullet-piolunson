package com.bulletclient.client.compat.anubis.util.seedscan;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
final class bzkstwxwvmfnbzwwxya {
   private long bknjbpboxcholnpbbcu;
   private long bvkdzhtftisdlzsuqyg;

   bzkstwxwvmfnbzwwxya() {
   }

   private bzkstwxwvmfnbzwwxya(long var1, long var3) {
      this.bknjbpboxcholnpbbcu = var1;
      this.bvkdzhtftisdlzsuqyg = var3;
   }

   bzkstwxwvmfnbzwwxya bsebqkqzpdxnrggjhvu() {
      return new bzkstwxwvmfnbzwwxya(this.bknjbpboxcholnpbbcu, this.bvkdzhtftisdlzsuqyg);
   }

   boolean bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya var1) {
      return this.bknjbpboxcholnpbbcu == var1.bknjbpboxcholnpbbcu && this.bvkdzhtftisdlzsuqyg == var1.bvkdzhtftisdlzsuqyg;
   }

   long bevykvzvdwacgnyioih() {
      return this.bknjbpboxcholnpbbcu * 31L + this.bvkdzhtftisdlzsuqyg;
   }

   private static long batqmzqcbmuzfjtbnmu(long var0) {
      var0 = (var0 ^ var0 >>> 30) * -4658895280553007687L;
      var0 = (var0 ^ var0 >>> 27) * -7723592293110705685L;
      return var0 ^ var0 >>> 31;
   }

   void bmwotcneisoiblmrzis(long var1) {
      long var3 = var1 ^ 7640891576956012809L;
      long var5 = var3 + -7046029254386353131L;
      this.bknjbpboxcholnpbbcu = batqmzqcbmuzfjtbnmu(var3);
      this.bvkdzhtftisdlzsuqyg = batqmzqcbmuzfjtbnmu(var5);
      if ((this.bknjbpboxcholnpbbcu | this.bvkdzhtftisdlzsuqyg) == 0L) {
         this.bknjbpboxcholnpbbcu = -7046029254386353131L;
         this.bvkdzhtftisdlzsuqyg = 7640891576956012809L;
      }
   }

   private long bjtgxqqwupvvrhtjwci() {
      long var1 = this.bknjbpboxcholnpbbcu;
      long var3 = this.bvkdzhtftisdlzsuqyg;
      long var5 = Long.rotateLeft(var1 + var3, 17) + var1;
      long var7;
      this.bknjbpboxcholnpbbcu = Long.rotateLeft(var1, 49) ^ (var7 = var3 ^ var1) ^ var7 << 21;
      this.bvkdzhtftisdlzsuqyg = Long.rotateLeft(var7, 28);
      return var5;
   }

   void bdratrbhkavtflktchi(int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         this.bjtgxqqwupvvrhtjwci();
      }
   }

   int bmwotcneisoiblmrzis(int var1) {
      return (int)(this.bjtgxqqwupvvrhtjwci() >>> 64 - var1);
   }

   int bxdxajmsfkjpujdopoo(int var1) {
      if ((var1 & var1 - 1) == 0) {
         return (int)((long)var1 * this.bmwotcneisoiblmrzis(31) >> 31);
      } else {
         int var2;
         int var3;
         while ((var3 = this.bmwotcneisoiblmrzis(31)) - (var2 = var3 % var1) + (var1 - 1) < 0) {
         }

         return var2;
      }
   }

   int bqvdvpmbaqjnapcphxm(int var1, int var2) {
      return this.bxdxajmsfkjpujdopoo(var2 - var1 + 1) + var1;
   }

   long bozwsxjsnkzjfjjqxeo() {
      int var1 = this.bmwotcneisoiblmrzis(32);
      int var2 = this.bmwotcneisoiblmrzis(32);
      return ((long)var1 << 32) + var2;
   }

   float bzjuateqznocofsxwpv() {
      return this.bmwotcneisoiblmrzis(24) * 5.9604645E-8F;
   }

   double bhoqwapqimbfmsydqhi() {
      int var1 = this.bmwotcneisoiblmrzis(26);
      int var2 = this.bmwotcneisoiblmrzis(27);
      return (((long)var1 << 27) + var2) * 1.110223E-16F;
   }

   long benumylyzzmtucdkghr(long var1, int var3, int var4) {
      this.bmwotcneisoiblmrzis(var1);
      long var5 = this.bozwsxjsnkzjfjjqxeo() | 1L;
      long var7 = this.bozwsxjsnkzjfjjqxeo() | 1L;
      long var9 = var3 * var5 + var4 * var7 ^ var1;
      this.bmwotcneisoiblmrzis(var9);
      return var9;
   }

   void bfxqezogxjgsojjjzvw(long var1, int var3, int var4) {
      this.bmwotcneisoiblmrzis(var1 + var3 + 10000L * var4);
   }
}
