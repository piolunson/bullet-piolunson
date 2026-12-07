package com.bulletclient.client.compat.anubis.util.glyph;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_3532;

@Environment(EnvType.CLIENT)
public final class bfxqezogxjgsojjjzvw {
   public static final byte bvkhjyouzdbbymqkztv = 0;
   public static final byte bsuizpwrjfuyrsbdqvp = 1;
   public static final byte blhftfkoyvpmlpiwwnd = 2;
   public static final byte bpeddxlxajflmttphcs = 3;
   public static final int byxikebgcfmfulpjato = (
         Math.max(
               Math.max(benumylyzzmtucdkghr.bpnobvbdpbsxwqkhhdf.length, benumylyzzmtucdkghr.bnfzgyepmwkfytncqnv.length),
               Math.max(
                  benumylyzzmtucdkghr.biqbueerjiljymorpot.length,
                  Math.max(benumylyzzmtucdkghr.bedkwqzcntwyiqcqsjl.length, benumylyzzmtucdkghr.bjbfxqfpqdkyiqjrarv.length)
               )
            )
            + benumylyzzmtucdkghr.bfvanjsvonseusmlhkc.length
      )
      / 8;
   private static final double bpxvngkgbryxkmddubt = 9216.0;
   private static final double bpgdsetsrtqrhxelrkt = 484.0;
   private static final float byrpccqgcqvghqmgfaw = 2.3F;
   private static final float btyorqtqmaknxpxhbyd = 0.17F;
   private final int bmazrlrdiqozxtaepey;
   private final double[] bcwvkyjyoiuqvroeqas;
   private final double[] begwtsjhpjfbmsqdinn;
   private final double[] bjehuxksrbxogsmmiji;
   private final float[] bvlryzrvlewenyzzfba;
   private final float[] bowsysslbojelijzbkj;
   private final float[] brcxfqvvzexafbbvqic;
   private final float[] bqewlhhaioenszppmbo;
   private final float[] bacrxceiewcavmhlqbd;
   private final float[] bdwqbaerpxgatjprynw;
   private final float[] bmcrijdjjbybonhyfim;
   private final float[] bsrcbhwhyazasyowrlj;
   private final float[] bxvrbfbzqidksgmjvzy;
   private final byte[] bjnorjnzvstqxuyfnrl;
   private final int[] banhppbyctzonojbvjg;
   private int bjjgvjuycdfylyejgkz;

   public bfxqezogxjgsojjjzvw(int var1) {
      this.bmazrlrdiqozxtaepey = var1;
      this.bcwvkyjyoiuqvroeqas = new double[var1];
      this.begwtsjhpjfbmsqdinn = new double[var1];
      this.bjehuxksrbxogsmmiji = new double[var1];
      this.bvlryzrvlewenyzzfba = new float[var1];
      this.bowsysslbojelijzbkj = new float[var1];
      this.brcxfqvvzexafbbvqic = new float[var1];
      this.bqewlhhaioenszppmbo = new float[var1];
      this.bacrxceiewcavmhlqbd = new float[var1];
      this.bdwqbaerpxgatjprynw = new float[var1];
      this.bmcrijdjjbybonhyfim = new float[var1];
      this.bsrcbhwhyazasyowrlj = new float[var1];
      this.bxvrbfbzqidksgmjvzy = new float[var1];
      this.bjnorjnzvstqxuyfnrl = new byte[var1];
      this.banhppbyctzonojbvjg = new int[var1];
   }

   public int count() {
      return this.bjjgvjuycdfylyejgkz;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bjjgvjuycdfylyejgkz = 0;
   }

   public void bkctflqpmnptkckehdv(
      byte var1,
      double var2,
      double var4,
      double var6,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      int var16,
      int var17
   ) {
      int var18 = Math.min(this.bmazrlrdiqozxtaepey, Math.max(1, var17));
      int var19 = this.bjjgvjuycdfylyejgkz < var18 ? this.bjjgvjuycdfylyejgkz++ : this.bjyedcqanizftwwfnec();
      this.bcwvkyjyoiuqvroeqas[var19] = var2;
      this.begwtsjhpjfbmsqdinn[var19] = var4;
      this.bjehuxksrbxogsmmiji[var19] = var6;
      this.bvlryzrvlewenyzzfba[var19] = var8;
      this.bowsysslbojelijzbkj[var19] = var9;
      this.brcxfqvvzexafbbvqic[var19] = var10;
      this.bqewlhhaioenszppmbo[var19] = 0.0F;
      this.bacrxceiewcavmhlqbd[var19] = Math.max(0.05F, var11);
      this.bdwqbaerpxgatjprynw[var19] = var12;
      this.bmcrijdjjbybonhyfim[var19] = var13;
      this.bsrcbhwhyazasyowrlj[var19] = var14;
      this.bxvrbfbzqidksgmjvzy[var19] = var15;
      this.bjnorjnzvstqxuyfnrl[var19] = var1;
      this.banhppbyctzonojbvjg[var19] = var16;
   }

   public void bsyfbbcmziiejvzepzp(int var1) {
      while (this.bjjgvjuycdfylyejgkz > Math.max(0, var1)) {
         this.buildzptucejjuytrjl(this.bjyedcqanizftwwfnec());
      }
   }

   public void bupjcdexpmkvgzzrtxp(float var1) {
      if (!(var1 <= 0.0F)) {
         for (int var2 = this.bjjgvjuycdfylyejgkz - 1; var2 >= 0; var2--) {
            float var5 = this.bqewlhhaioenszppmbo[var2] + var1;
            if (var5 >= this.bacrxceiewcavmhlqbd[var2]) {
               this.buildzptucejjuytrjl(var2);
            } else {
               this.bqewlhhaioenszppmbo[var2] = var5;
               float var3;
               float var4;
               switch (this.bjnorjnzvstqxuyfnrl[var2]) {
                  case 0:
                     var4 = 1.6F;
                     var3 = 0.7F;
                     this.bvlryzrvlewenyzzfba[var2] = this.bvlryzrvlewenyzzfba[var2]
                        + class_3532.method_15374(var5 * 2.3F + this.bxvrbfbzqidksgmjvzy[var2] * 6.0F) * 0.35F * var1;
                     this.brcxfqvvzexafbbvqic[var2] = this.brcxfqvvzexafbbvqic[var2]
                        + class_3532.method_15362(var5 * 1.9F + this.bxvrbfbzqidksgmjvzy[var2] * 6.0F) * 0.35F * var1;
                     break;
                  case 1:
                     var4 = 0.8F;
                     var3 = -1.1F;
                     float var6 = (this.bxvrbfbzqidksgmjvzy[var2] > 0.5F ? 1.8F : -1.8F) * var1;
                     float var7 = class_3532.method_15362(var6);
                     float var8 = class_3532.method_15374(var6);
                     float var9 = this.bvlryzrvlewenyzzfba[var2] * var7 - this.brcxfqvvzexafbbvqic[var2] * var8;
                     this.brcxfqvvzexafbbvqic[var2] = this.bvlryzrvlewenyzzfba[var2] * var8 + this.brcxfqvvzexafbbvqic[var2] * var7;
                     this.bvlryzrvlewenyzzfba[var2] = var9;
                     break;
                  case 2:
                     var4 = 0.9F;
                     var3 = -6.5F;
                     break;
                  default:
                     var4 = 3.4F;
                     var3 = -1.6F;
               }

               float var13 = Math.max(0.0F, 1.0F - var4 * var1);
               this.bvlryzrvlewenyzzfba[var2] = this.bvlryzrvlewenyzzfba[var2] * var13;
               this.bowsysslbojelijzbkj[var2] = this.bowsysslbojelijzbkj[var2] * var13 + var3 * var1;
               this.brcxfqvvzexafbbvqic[var2] = this.brcxfqvvzexafbbvqic[var2] * var13;
               this.bcwvkyjyoiuqvroeqas[var2] = this.bcwvkyjyoiuqvroeqas[var2] + this.bvlryzrvlewenyzzfba[var2] * var1;
               this.begwtsjhpjfbmsqdinn[var2] = this.begwtsjhpjfbmsqdinn[var2] + this.bowsysslbojelijzbkj[var2] * var1;
               this.bjehuxksrbxogsmmiji[var2] = this.bjehuxksrbxogsmmiji[var2] + this.brcxfqvvzexafbbvqic[var2] * var1;
               this.bmcrijdjjbybonhyfim[var2] = this.bmcrijdjjbybonhyfim[var2] + this.bsrcbhwhyazasyowrlj[var2] * var1;
            }
         }
      }
   }

   public void bkctflqpmnptkckehdv(bkctflqpmnptkckehdv var1, float var2, boolean var3) {
      for (int var4 = 0; var4 < this.bjjgvjuycdfylyejgkz; var4++) {
         double var9 = this.bcwvkyjyoiuqvroeqas[var4];
         double var11 = this.begwtsjhpjfbmsqdinn[var4];
         double var13 = this.bjehuxksrbxogsmmiji[var4];
         double var7;
         if (!(var1.bkctflqpmnptkckehdv(var9, var11, var13) < 0.05) && !((var7 = var1.benumylyzzmtucdkghr(var9, var11, var13)) > 9216.0)) {
            float var15 = this.bqewlhhaioenszppmbo[var4] / this.bacrxceiewcavmhlqbd[var4];
            float var16 = Math.min(1.0F, var15 * 9.0F) * (1.0F - var15 * var15);
            float var17 = this.bdwqbaerpxgatjprynw[var4];
            float var18 = 1.0F;
            float[] var6;
            switch (this.bjnorjnzvstqxuyfnrl[var4]) {
               case 0:
                  var6 = benumylyzzmtucdkghr.bpnobvbdpbsxwqkhhdf;
                  var17 *= bxncoqjatpdqxpxgouc(Math.min(1.0F, var15 * 5.0F)) * (1.0F - 0.35F * var15);
                  break;
               case 1:
                  var6 = benumylyzzmtucdkghr.bnfzgyepmwkfytncqnv;
                  var18 = 0.72F + 0.28F * Math.abs(class_3532.method_15374(this.bqewlhhaioenszppmbo[var4] * 15.0F + this.bxvrbfbzqidksgmjvzy[var4] * 9.0F));
                  break;
               case 2:
                  var6 = benumylyzzmtucdkghr.bedkwqzcntwyiqcqsjl;
                  break;
               default:
                  var6 = benumylyzzmtucdkghr.biqbueerjiljymorpot;
                  var17 *= 1.0F - 0.6F * var15;
                  var16 *= 0.75F + 0.25F * class_3532.method_15374(this.bqewlhhaioenszppmbo[var4] * 23.0F + this.bxvrbfbzqidksgmjvzy[var4] * 12.0F);
            }

            float var19 = var16 * var2;
            if (!(var19 < 0.012F)) {
               int var20 = this.banhppbyctzonojbvjg[var4];
               boolean var5 = var7 < 484.0;
               if (var3 && var5) {
                  var1.bkctflqpmnptkckehdv(
                     benumylyzzmtucdkghr.bfvanjsvonseusmlhkc,
                     var9,
                     var11,
                     var13,
                     var17 * 2.3F,
                     0.0F,
                     bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var20, var19 * 0.17F)
                  );
               }

               if (!var5 && var6 != benumylyzzmtucdkghr.bedkwqzcntwyiqcqsjl) {
                  var6 = benumylyzzmtucdkghr.bjbfxqfpqdkyiqjrarv;
               }

               var1.bkctflqpmnptkckehdv(
                  var6, var9, var11, var13, var17 * var18, var17, this.bmcrijdjjbybonhyfim[var4], bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var20, var19)
               );
            }
         }
      }
   }

   private static float bxncoqjatpdqxpxgouc(float var0) {
      float var1 = var0 - 1.0F;
      return 1.0F + 2.2F * var1 * var1 * var1 + 1.2F * var1 * var1;
   }

   private int bjyedcqanizftwwfnec() {
      int var1 = 0;
      float var2 = -1.0F;

      for (int var3 = 0; var3 < this.bjjgvjuycdfylyejgkz; var3++) {
         float var4 = this.bqewlhhaioenszppmbo[var3] / this.bacrxceiewcavmhlqbd[var3];
         if (var4 > var2) {
            var2 = var4;
            var1 = var3;
         }
      }

      return var1;
   }

   private void buildzptucejjuytrjl(int var1) {
      int var2;
      if (var1 != (var2 = --this.bjjgvjuycdfylyejgkz)) {
         this.bcwvkyjyoiuqvroeqas[var1] = this.bcwvkyjyoiuqvroeqas[var2];
         this.begwtsjhpjfbmsqdinn[var1] = this.begwtsjhpjfbmsqdinn[var2];
         this.bjehuxksrbxogsmmiji[var1] = this.bjehuxksrbxogsmmiji[var2];
         this.bvlryzrvlewenyzzfba[var1] = this.bvlryzrvlewenyzzfba[var2];
         this.bowsysslbojelijzbkj[var1] = this.bowsysslbojelijzbkj[var2];
         this.brcxfqvvzexafbbvqic[var1] = this.brcxfqvvzexafbbvqic[var2];
         this.bqewlhhaioenszppmbo[var1] = this.bqewlhhaioenszppmbo[var2];
         this.bacrxceiewcavmhlqbd[var1] = this.bacrxceiewcavmhlqbd[var2];
         this.bdwqbaerpxgatjprynw[var1] = this.bdwqbaerpxgatjprynw[var2];
         this.bmcrijdjjbybonhyfim[var1] = this.bmcrijdjjbybonhyfim[var2];
         this.bsrcbhwhyazasyowrlj[var1] = this.bsrcbhwhyazasyowrlj[var2];
         this.bxvrbfbzqidksgmjvzy[var1] = this.bxvrbfbzqidksgmjvzy[var2];
         this.bjnorjnzvstqxuyfnrl[var1] = this.bjnorjnzvstqxuyfnrl[var2];
         this.banhppbyctzonojbvjg[var1] = this.banhppbyctzonojbvjg[var2];
      }
   }
}
