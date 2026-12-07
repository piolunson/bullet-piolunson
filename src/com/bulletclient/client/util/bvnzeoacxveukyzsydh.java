package com.bulletclient.client.util;

public final class bvnzeoacxveukyzsydh {
   public static final int byymkhiaravqepduvij = 513;
   public static final int bvqtmebcqcmkglnpccs = 128;
   public static final int bjvjbwzgmbtmocliddf = 64;
   public static final int bsxyuuvydongqfnsnpa = 32;
   public static final int bvtfcjtngweaqwnspzb = 2;
   private static final double blofzkxeeucpwlzrjzg = 1.0E-9;

   private bvnzeoacxveukyzsydh() {
   }

   public static void bkctflqpmnptkckehdv(
      bvnzeoacxveukyzsydh.brtrqdjaojhkiehriqq var0,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var2,
      bvnzeoacxveukyzsydh.bqvfnbleutdmpguxhqn var3,
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var4,
      bvnzeoacxveukyzsydh.bssjifcbliuubueddkh var5
   ) {
      if (var3 != null
         && bdluwaykotlusfilabl(var3.height)
         && !(var3.height <= 0.0)
         && !(var3.height > 16.0)
         && bdluwaykotlusfilabl(var3.softness)
         && bdluwaykotlusfilabl(var3.glowSize)
         && bdluwaykotlusfilabl(var3.glowStrength)
         && bdluwaykotlusfilabl(var3.amplitude)
         && bdluwaykotlusfilabl(var3.phase)
         && bdluwaykotlusfilabl(var3.waves)
         && !(var3.amplitude < 0.0)
         && !(var3.amplitude > 8.0)
         && !(var3.glowSize < 0.0)
         && !(var3.glowSize > 4.0)
         && bkctflqpmnptkckehdv(var0, var1, var2, var4, var5)) {
         double var6 = bvgzgwrclrwtmyyzdmz(var3.softness, 0.0, 0.45);
         double var8 = bvgzgwrclrwtmyyzdmz(var3.glowStrength * 0.12, 0.0, 0.18);

         for (int var10 = 0; var10 < var4.bjjgvjuycdfylyejgkz; var10++) {
            int var11 = Math.max(0, var10 - 1);
            int var12 = Math.min(var4.bjjgvjuycdfylyejgkz - 1, var10 + 1);
            double var13 = var4.bmoqvfsxpcjlmzpjpxp[var12] - var4.bmoqvfsxpcjlmzpjpxp[var11];
            double var15 = var4.bhjppzvosyipwekctsi[var12] - var4.bhjppzvosyipwekctsi[var11];
            double var17 = var4.bmkupjdsmgjdutqooob[var12] - var4.bmkupjdsmgjdutqooob[var11];
            double var19 = Math.hypot(var13, var17);
            double var21 = var4.bdcvowmkptscaqdnmun[var10] / var4.bmqgngjelecepkywzab;
            double var23 = var3.height * (var3.taper ? 0.18 + 0.82 * var21 : 1.0);
            double var25 = var3.phase + var21 * Math.PI * 2.0 * var3.waves;
            double var27 = var3.amplitude * (Math.sin(var25) * 0.78 + Math.sin(var25 * 2.0) * 0.16);
            boolean var29 = var19 * var19 < (var13 * var13 + var15 * var15 + var17 * var17) * 0.04;
            var4.bhpwsxsxzdbnkspcyzv[var10] = var29 ? -0.5 : 0.0;
            if (var29) {
               double var30 = var1.x - var4.bmoqvfsxpcjlmzpjpxp[var10];
               double var32 = var1.z - var4.bmkupjdsmgjdutqooob[var10];
               double var34 = Math.hypot(var30, var32);
               var4.bpucfbxmemzbfaotrzs[var10] = (var34 > 1.0E-9 ? -var32 / var34 : var1.rightX) * var23;
               var4.bgwrvpmkgjmgqhtfdgs[var10] = var27 * 0.35;
               var4.bobigoffuffgehqxfps[var10] = (var34 > 1.0E-9 ? var30 / var34 : var1.rightZ) * var23;
            } else {
               var4.bpucfbxmemzbfaotrzs[var10] = var19 > 1.0E-9 ? -var17 / var19 * var27 : 0.0;
               var4.bgwrvpmkgjmgqhtfdgs[var10] = var23;
               var4.bobigoffuffgehqxfps[var10] = var19 > 1.0E-9 ? var13 / var19 * var27 : 0.0;
            }
         }

         for (int var36 = 0; var36 < var4.bjjgvjuycdfylyejgkz - 1 && var4.bdcvowmkptscaqdnmun[var36] < var4.bxdqdfrumaikrzwlcbz; var36++) {
            double var37 = bkctflqpmnptkckehdv(var4, var36);
            if (!(var37 <= 1.0E-9)) {
               for (int var38 = 0; var38 < 4; var38++) {
                  double var14 = bsxubcxqdnuuobulofm(var38, var6);
                  double var16 = bsxubcxqdnuuobulofm(var38 + 1, var6);
                  if (!(var16 - var14 <= 1.0E-9)) {
                     bkctflqpmnptkckehdv(
                        var4,
                        var5,
                        var36,
                        var37,
                        var14,
                        var16,
                        var14,
                        var16,
                        var6 > 0.0 && var38 == 0 ? 0.0 : (var38 == 1 ? 0.72 : 0.38),
                        var6 > 0.0 && var38 == 3 ? 0.0 : (var38 == 2 ? 0.72 : 0.38)
                     );
                  }
               }

               double var39 = 0.46 + 0.06 * Math.sin(var3.phase + var4.bdcvowmkptscaqdnmun[var36] * 2.4);
               double var40 = 0.46
                  + 0.06 * Math.sin(var3.phase + btaomodwytqnozbssan(var4.bdcvowmkptscaqdnmun[var36], var4.bdcvowmkptscaqdnmun[var36 + 1], var37) * 2.4);
               bkctflqpmnptkckehdv(var4, var5, var36, var37, var39 - 0.018, var39 + 0.018, var40 - 0.018, var40 + 0.018, 0.18, 0.48);
               if (var8 > 0.001 && var3.glowSize > 0.0) {
                  double var41 = var3.height * (var3.taper ? 0.18 + 0.82 * var4.bdcvowmkptscaqdnmun[var36] / var4.bmqgngjelecepkywzab : 1.0);
                  double var42 = var3.height
                     * (
                        var3.taper
                           ? 0.18
                              + 0.82
                                 * btaomodwytqnozbssan(var4.bdcvowmkptscaqdnmun[var36], var4.bdcvowmkptscaqdnmun[var36 + 1], var37)
                                 / var4.bmqgngjelecepkywzab
                           : 1.0
                     );
                  bkctflqpmnptkckehdv(
                     var4, var5, var36, var37, -Math.min(1.0, var3.glowSize / var41), var6, -Math.min(1.0, var3.glowSize / var42), var6, 0.0, var8
                  );
                  bkctflqpmnptkckehdv(
                     var4,
                     var5,
                     var36,
                     var37,
                     1.0 - var6,
                     1.0 + Math.min(1.0, var3.glowSize / var41),
                     1.0 - var6,
                     1.0 + Math.min(1.0, var3.glowSize / var42),
                     var8,
                     0.0
                  );
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(
      bvnzeoacxveukyzsydh.brtrqdjaojhkiehriqq var0,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var2,
      bvnzeoacxveukyzsydh.bfxqezogxjgsojjjzvw var3,
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var4,
      bvnzeoacxveukyzsydh.bssjifcbliuubueddkh var5
   ) {
      if (var3 != null
         && bdluwaykotlusfilabl(var3.radius)
         && !(var3.radius <= 0.0)
         && !(var3.radius > 2.0)
         && bdluwaykotlusfilabl(var3.strandWidth)
         && !(var3.strandWidth <= 0.0)
         && !(var3.strandWidth > 0.5)
         && bdluwaykotlusfilabl(var3.phase)
         && bdluwaykotlusfilabl(var3.pitch)
         && !(var3.pitch < 0.1)
         && bdluwaykotlusfilabl(var3.glowSize)
         && !(var3.glowSize < 0.0)
         && !(var3.glowSize > 1.0)
         && bdluwaykotlusfilabl(var3.glowStrength)
         && bkctflqpmnptkckehdv(var0, var1, var2, var4, var5)) {
         bkctflqpmnptkckehdv(var4, var1);

         for (int var6 = 0; var6 < 2; var6++) {
            for (int var7 = 0; var7 < var4.bjjgvjuycdfylyejgkz; var7++) {
               double var8 = var4.bdcvowmkptscaqdnmun[var7] / var4.bmqgngjelecepkywzab;
               double var10 = var3.radius * (var3.taper ? 0.25 + 0.75 * var8 : 1.0);
               double var12 = var3.phase + var4.bdcvowmkptscaqdnmun[var7] / var3.pitch * Math.PI * 2.0 + var6 * Math.PI;
               double var14 = Math.cos(var12) * var10;
               double var16 = Math.sin(var12) * var10;
               var4.bwmeqenbeweynogwzwf[var7] = var4.bmoqvfsxpcjlmzpjpxp[var7]
                  + var4.btlzkycldhnqhzopplr[var7] * var14
                  + var4.bpfczypnveqoypskowu[var7] * var16;
               double var18 = var3.radius + var3.strandWidth * 0.5 + var3.glowSize * 0.35 + 0.01;
               var4.beqlluqkpeqmxalubjz[var7] = var4.bhjppzvosyipwekctsi[var7]
                  + var18
                  + var4.bpveiqssugledlvfbzt[var7] * var14
                  + var4.bhhrtdujsulczeydkfj[var7] * var16;
               var4.bmrhhgfxzywjhbhjfgy[var7] = var4.bmkupjdsmgjdutqooob[var7]
                  + var4.bwfjzncbxsdwhtattoa[var7] * var14
                  + var4.btyuxkanmujgmfkcbwc[var7] * var16;
            }

            benumylyzzmtucdkghr(var4, var1);

            for (int var20 = 0; var20 < var4.bjjgvjuycdfylyejgkz - 1 && var4.bdcvowmkptscaqdnmun[var20] < var4.bxdqdfrumaikrzwlcbz; var20++) {
               double var21 = bkctflqpmnptkckehdv(var4, var20);
               if (!(var21 <= 1.0E-9)) {
                  int var22 = var4.bwiictpzxzvthrwbilj[var20];
                  int var11 = bfxqezogxjgsojjjzvw(var4.bwiictpzxzvthrwbilj[var20], var4.bwiictpzxzvthrwbilj[var20 + 1], var21);
                  if (var6 == 1) {
                     var22 = var22 & 0xFF000000 | var3.secondColor & 16777215;
                     var11 = var11 & 0xFF000000 | var3.secondColor & 16777215;
                  }

                  double var23 = var3.strandWidth * 0.5 * (var3.taper ? 0.35 + 0.65 * var4.bdcvowmkptscaqdnmun[var20] / var4.bmqgngjelecepkywzab : 1.0);
                  double var24 = var3.strandWidth
                     * 0.5
                     * (
                        var3.taper
                           ? 0.35
                              + 0.65
                                 * btaomodwytqnozbssan(var4.bdcvowmkptscaqdnmun[var20], var4.bdcvowmkptscaqdnmun[var20 + 1], var21)
                                 / var4.bmqgngjelecepkywzab
                           : 1.0
                     );
                  bkctflqpmnptkckehdv(var4, var5, var20, var21, -var23, 0.0, -var24, 0.0, var22, var11, 0.0, 0.92);
                  bkctflqpmnptkckehdv(var4, var5, var20, var21, 0.0, var23, 0.0, var24, var22, var11, 0.92, 0.0);
                  bkctflqpmnptkckehdv(var4, var5, var20, var21, -var23 * 0.15, var23 * 0.15, -var24 * 0.15, var24 * 0.15, var22, var11, 0.78, 0.78);
                  double var25 = var3.glowSize * 0.35;
                  double var26 = bvgzgwrclrwtmyyzdmz(var3.glowStrength * 0.3, 0.0, 0.45);
                  if (var25 > 1.0E-9 && var26 > 1.0E-9) {
                     bkctflqpmnptkckehdv(var4, var5, var20, var21, -var23 - var25, -var23, -var24 - var25, -var24, var22, var11, 0.0, var26);
                     bkctflqpmnptkckehdv(var4, var5, var20, var21, var23, var23 + var25, var24, var24 + var25, var22, var11, var26, 0.0);
                  }
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(
      bvnzeoacxveukyzsydh.brtrqdjaojhkiehriqq var0,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var2,
      bvnzeoacxveukyzsydh.bvvjsfohvxmiundfxqx var3,
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var4,
      bvnzeoacxveukyzsydh.bssjifcbliuubueddkh var5
   ) {
      if (var3 != null
         && bdluwaykotlusfilabl(var3.radius)
         && !(var3.radius <= 0.0)
         && !(var3.radius > 0.5)
         && bdluwaykotlusfilabl(var3.spacing)
         && !(var3.spacing <= 0.0)
         && bdluwaykotlusfilabl(var3.glowStrength)
         && bkctflqpmnptkckehdv(var0, var1, var2, var4, var5)) {
         double var6 = var3.radius * (1.5 + 0.5 * bvgzgwrclrwtmyyzdmz(var3.glowStrength, 0.0, 1.5));
         double var8 = Math.max(var3.spacing, var6 * 2.0 + 0.025);
         int var10 = 0;
         int var11 = 0;

         for (double var12 = var8 * 0.5; var12 < var4.bxdqdfrumaikrzwlcbz && var11 < 128; var12 += var8) {
            while (var10 < var4.bjjgvjuycdfylyejgkz - 2 && var4.bdcvowmkptscaqdnmun[var10 + 1] < var12) {
               var10++;
            }

            double var14 = (var12 - var4.bdcvowmkptscaqdnmun[var10]) / Math.max(1.0E-9, var4.bdcvowmkptscaqdnmun[var10 + 1] - var4.bdcvowmkptscaqdnmun[var10]);
            double var16 = btaomodwytqnozbssan(var4.bmoqvfsxpcjlmzpjpxp[var10], var4.bmoqvfsxpcjlmzpjpxp[var10 + 1], var14);
            double var18 = btaomodwytqnozbssan(var4.bhjppzvosyipwekctsi[var10], var4.bhjppzvosyipwekctsi[var10 + 1], var14);
            double var20 = btaomodwytqnozbssan(var4.bmkupjdsmgjdutqooob[var10], var4.bmkupjdsmgjdutqooob[var10 + 1], var14);
            double var22 = var3.taper ? 0.45 + 0.55 * var12 / var4.bmqgngjelecepkywzab : 1.0;
            int var24 = bgwhwihbukxgcmfkmlw(
               bfxqezogxjgsojjjzvw(var4.bwiictpzxzvthrwbilj[var10], var4.bwiictpzxzvthrwbilj[var10 + 1], var14), bkctflqpmnptkckehdv(var4, var12)
            );
            double var25 = var3.radius * var22;

            for (int var27 = 0; var27 < 3; var27++) {
               double var28 = var27 == 0 ? 0.0 : (var27 == 1 ? var25 * 0.45 : var25);
               double var30 = var27 == 0 ? var25 * 0.45 : (var27 == 1 ? var25 : var6 * var22);
               int var32 = bgwhwihbukxgcmfkmlw(
                  var27 == 0 ? bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var24, 0.3) : var24, var27 == 0 ? 1.0 : (var27 == 1 ? 0.62 : 0.13)
               );
               int var33 = bgwhwihbukxgcmfkmlw(var24, var27 == 0 ? 0.62 : (var27 == 1 ? 0.13 : 0.0));

               for (int var34 = 0; var34 < 12; var34++) {
                  double var35 = (Math.PI * 2) * var34 / 12.0;
                  double var37 = (Math.PI * 2) * (var34 + 1) / 12.0;
                  double var39 = var1.rightX * Math.cos(var35) * 0.72 + var1.upX * Math.sin(var35);
                  double var41 = var1.rightY * Math.cos(var35) * 0.72 + var1.upY * Math.sin(var35);
                  double var43 = var1.rightZ * Math.cos(var35) * 0.72 + var1.upZ * Math.sin(var35);
                  double var45 = var1.rightX * Math.cos(var37) * 0.72 + var1.upX * Math.sin(var37);
                  double var47 = var1.rightY * Math.cos(var37) * 0.72 + var1.upY * Math.sin(var37);
                  double var49 = var1.rightZ * Math.cos(var37) * 0.72 + var1.upZ * Math.sin(var37);
                  bkctflqpmnptkckehdv(
                     var4,
                     var5,
                     var16 + var39 * var28,
                     var18 + var41 * var28,
                     var20 + var43 * var28,
                     var32,
                     var16 + var39 * var30,
                     var18 + var41 * var30,
                     var20 + var43 * var30,
                     var33,
                     var16 + var45 * var30,
                     var18 + var47 * var30,
                     var20 + var49 * var30,
                     var33,
                     var16 + var45 * var28,
                     var18 + var47 * var28,
                     var20 + var49 * var28,
                     var32
                  );
               }
            }

            var11++;
         }
      }
   }

   public static int bkctflqpmnptkckehdv(
      bvnzeoacxveukyzsydh.brtrqdjaojhkiehriqq var0,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var2,
      bvnzeoacxveukyzsydh.bvgzgwrclrwtmyyzdmz var3,
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var4,
      bvnzeoacxveukyzsydh.bssjifcbliuubueddkh var5
   ) {
      if (var3 != null
         && bdluwaykotlusfilabl(var3.radius)
         && !(var3.radius <= 0.0)
         && !(var3.radius > 0.5)
         && bdluwaykotlusfilabl(var3.width)
         && !(var3.width <= 0.0)
         && !(var3.width > var3.radius)
         && bdluwaykotlusfilabl(var3.spacing)
         && !(var3.spacing <= 0.0)
         && !(var3.spacing > 4.0)
         && bdluwaykotlusfilabl(var3.glowSize)
         && !(var3.glowSize < 0.0)
         && !(var3.glowSize > 0.25)
         && bdluwaykotlusfilabl(var3.glowStrength)
         && var3.budget > 0
         && var0 != null
         && bdluwaykotlusfilabl(var0.arcOrigin())
         && !(var0.arcOrigin() < 0.0)
         && bkctflqpmnptkckehdv(var0, var1, var2, var4, var5)) {
         int var6 = Math.min(513, var0.size());
         int var7 = var0.size() - var6;

         for (int var8 = 0; var8 < var6; var8++) {
            double var9 = var0.ageFraction(var7 + var8);
            if (!bdluwaykotlusfilabl(var9) || var9 < 0.0 || var9 > 1.0) {
               return 0;
            }

            var4.btmhoxwebtfrpihjtiv[var8] = var9;
         }

         double var70 = Math.max(var3.spacing, 2.0 * (var3.radius + var3.width * 0.5 + var3.glowSize) + 0.025);
         double var10 = (var0.arcOrigin() + var4.bxdqdfrumaikrzwlcbz - var70 * 0.5) % var70;
         if (var10 < 0.0) {
            var10 += var70;
         }

         double var12 = var4.bxdqdfrumaikrzwlcbz - var10;
         if (var12 >= var4.bxdqdfrumaikrzwlcbz - 1.0E-9) {
            var12 -= var70;
         }

         int var14 = var4.bjjgvjuycdfylyejgkz - 2;
         int var15 = var6 - 2;
         int var16 = 0;

         for (int var17 = 0; var12 >= 0.0 && var16 < Math.min(64, var3.budget); var12 -= var70) {
            while (var14 > 0 && var4.bdcvowmkptscaqdnmun[var14] > var12) {
               var14--;
            }

            while (var15 > 0 && var4.behrrrgrluzxoavzjyf[var15] > var12) {
               var15--;
            }

            double var18 = bvgzgwrclrwtmyyzdmz(
               (var12 - var4.bdcvowmkptscaqdnmun[var14]) / Math.max(1.0E-9, var4.bdcvowmkptscaqdnmun[var14 + 1] - var4.bdcvowmkptscaqdnmun[var14]), 0.0, 1.0
            );
            double var20 = bvgzgwrclrwtmyyzdmz(
               (var12 - var4.behrrrgrluzxoavzjyf[var15]) / Math.max(1.0E-9, var4.behrrrgrluzxoavzjyf[var15 + 1] - var4.behrrrgrluzxoavzjyf[var15]), 0.0, 1.0
            );
            double var22 = btaomodwytqnozbssan(var4.btmhoxwebtfrpihjtiv[var15], var4.btmhoxwebtfrpihjtiv[var15 + 1], var20);
            double var24 = 1.0 - var22;
            double var26 = var24 * var24 * (3.0 - 2.0 * var24);
            double var28 = var3.taper ? 0.55 + 0.45 * var26 : 1.0;
            double var30 = var3.radius * var28;
            double var32 = var3.width * 0.5 * var28;
            double var34 = var3.glowSize * var28;
            double var36 = btaomodwytqnozbssan(var4.bnkzkavbevdvqskwbgh[var15], var4.bnkzkavbevdvqskwbgh[var15 + 1], var20);
            double var38 = btaomodwytqnozbssan(var4.bqvsfhwaaumqlwcixho[var15], var4.bqvsfhwaaumqlwcixho[var15 + 1], var20);
            double var40 = btaomodwytqnozbssan(var4.bgngqjyuxtvravdsqhv[var15], var4.bgngqjyuxtvravdsqhv[var15 + 1], var20);
            int var42 = bgwhwihbukxgcmfkmlw(
               bfxqezogxjgsojjjzvw(var4.bwiictpzxzvthrwbilj[var14], var4.bwiictpzxzvthrwbilj[var14 + 1], var18), bkctflqpmnptkckehdv(var4, var12)
            );
            double var43 = 2.0 * (var3.radius + var3.width * 0.5 + var3.glowSize) + 0.025;
            double var45 = Math.max(0.0, var43 - 1.0E-7);
            boolean var47 = false;

            for (int var48 = 0; var48 < var17; var48++) {
               double var49 = var36 - var4.bvcxumgcdunjzeklkzk[var48];
               double var51 = var38 - var4.bfphvacxqsrsskyuyqw[var48];
               double var53 = var40 - var4.bclfgfrvaygeuqqhqmy[var48];
               if (var49 * var49 + var51 * var51 + var53 * var53 < var45 * var45) {
                  var47 = true;
                  break;
               }
            }

            if (!var47 && var42 >>> 24 != 0) {
               var4.bvcxumgcdunjzeklkzk[var17] = var36;
               var4.bfphvacxqsrsskyuyqw[var17] = var38;
               var4.bclfgfrvaygeuqqhqmy[var17++] = var40;
               double var71 = 0.16 * bvgzgwrclrwtmyyzdmz(var3.glowStrength, 0.0, 1.5);

               for (int var50 = 0; var50 < 4; var50++) {
                  double var72 = Math.max(0.0, var30 + bkctflqpmnptkckehdv(var50, var32, var34));
                  double var73 = Math.max(0.0, var30 + bkctflqpmnptkckehdv(var50 + 1, var32, var34));
                  if (!(var73 - var72 <= 1.0E-9)) {
                     int var55 = bgwhwihbukxgcmfkmlw(var42, bvvjsfohvxmiundfxqx(var50, var71));
                     int var56 = bgwhwihbukxgcmfkmlw(var42, bvvjsfohvxmiundfxqx(var50 + 1, var71));

                     for (int var57 = 0; var57 < 32; var57++) {
                        double var58 = (Math.PI * 2) * var57 / 32.0;
                        double var60 = (Math.PI * 2) * (var57 + 1) / 32.0;
                        double var62 = 0.965 + 0.035 * Math.cos(var58 * 4.0);
                        double var64 = 0.965 + 0.035 * Math.cos(var60 * 4.0);
                        double var66 = 0.76 + 0.24 * Math.pow(Math.cos(var58 * 2.0), 2.0);
                        double var68 = 0.76 + 0.24 * Math.pow(Math.cos(var60 * 2.0), 2.0);
                        bkctflqpmnptkckehdv(
                           var4,
                           var5,
                           var36 + Math.cos(var58) * var72 * var62,
                           var38,
                           var40 + Math.sin(var58) * var72 * var62,
                           bgwhwihbukxgcmfkmlw(var55, var66),
                           var36 + Math.cos(var58) * var73 * var62,
                           var38,
                           var40 + Math.sin(var58) * var73 * var62,
                           bgwhwihbukxgcmfkmlw(var56, var66),
                           var36 + Math.cos(var60) * var73 * var64,
                           var38,
                           var40 + Math.sin(var60) * var73 * var64,
                           bgwhwihbukxgcmfkmlw(var56, var68),
                           var36 + Math.cos(var60) * var72 * var64,
                           var38,
                           var40 + Math.sin(var60) * var72 * var64,
                           bgwhwihbukxgcmfkmlw(var55, var68)
                        );
                     }
                  }
               }

               var16++;
            } else {
               var16++;
            }
         }

         return var16;
      } else {
         return 0;
      }
   }

   private static double bkctflqpmnptkckehdv(int var0, double var1, double var3) {
      return switch (var0) {
         case 0 -> -var1 - var3;
         case 1 -> -var1;
         case 2 -> 0.0;
         case 3 -> var1;
         default -> var1 + var3;
      };
   }

   private static double bvvjsfohvxmiundfxqx(int var0, double var1) {
      return var0 == 2 ? 1.0 : (var0 != 1 && var0 != 3 ? 0.0 : var1);
   }

   public static void bkctflqpmnptkckehdv(
      bvnzeoacxveukyzsydh.brtrqdjaojhkiehriqq var0,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var2,
      bvnzeoacxveukyzsydh.bgwhwihbukxgcmfkmlw var3,
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var4,
      bvnzeoacxveukyzsydh.bssjifcbliuubueddkh var5
   ) {
      if (var3 != null && bdluwaykotlusfilabl(var3.width) && !(var3.width <= 0.0) && !(var3.width > 0.1) && bkctflqpmnptkckehdv(var0, var1, var2, var4, var5)) {
         for (int var6 = 0; var6 < var4.bjjgvjuycdfylyejgkz; var6++) {
            var4.bwmeqenbeweynogwzwf[var6] = var4.bmoqvfsxpcjlmzpjpxp[var6];
            var4.beqlluqkpeqmxalubjz[var6] = var4.bhjppzvosyipwekctsi[var6];
            var4.bmrhhgfxzywjhbhjfgy[var6] = var4.bmkupjdsmgjdutqooob[var6];
         }

         benumylyzzmtucdkghr(var4, var1);

         for (int var15 = 0; var15 < var4.bjjgvjuycdfylyejgkz - 1 && var4.bdcvowmkptscaqdnmun[var15] < var4.bxdqdfrumaikrzwlcbz; var15++) {
            double var7 = bkctflqpmnptkckehdv(var4, var15);
            if (!(var7 <= 1.0E-9)) {
               double var9 = var3.width * 0.5 * (var3.taper ? 0.35 + 0.65 * var4.bdcvowmkptscaqdnmun[var15] / var4.bmqgngjelecepkywzab : 1.0);
               double var11 = var3.width
                  * 0.5
                  * (
                     var3.taper
                        ? 0.35
                           + 0.65 * btaomodwytqnozbssan(var4.bdcvowmkptscaqdnmun[var15], var4.bdcvowmkptscaqdnmun[var15 + 1], var7) / var4.bmqgngjelecepkywzab
                        : 1.0
                  );
               int var13 = var4.bwiictpzxzvthrwbilj[var15];
               int var14 = bfxqezogxjgsojjjzvw(var13, var4.bwiictpzxzvthrwbilj[var15 + 1], var7);
               bkctflqpmnptkckehdv(var4, var5, var15, var7, -var9, -var9 * 0.28, -var11, -var11 * 0.28, var13, var14, 0.0, 0.82);
               bkctflqpmnptkckehdv(var4, var5, var15, var7, -var9 * 0.28, var9 * 0.28, -var11 * 0.28, var11 * 0.28, var13, var14, 0.82, 0.82);
               bkctflqpmnptkckehdv(var4, var5, var15, var7, var9 * 0.28, var9, var11 * 0.28, var11, var13, var14, 0.82, 0.0);
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(
      bvnzeoacxveukyzsydh.brtrqdjaojhkiehriqq var0,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var2,
      bvnzeoacxveukyzsydh.benumylyzzmtucdkghr var3,
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var4,
      bvnzeoacxveukyzsydh.bssjifcbliuubueddkh var5
   ) {
      if (var3 != null
         && bdluwaykotlusfilabl(var3.width)
         && !(var3.width <= 0.0)
         && !(var3.width > 0.5)
         && bdluwaykotlusfilabl(var3.glowSize)
         && !(var3.glowSize < 0.0)
         && !(var3.glowSize > 2.0)
         && bdluwaykotlusfilabl(var3.glowStrength)
         && bkctflqpmnptkckehdv(var0, var1, var2, var4, var5)) {
         for (int var6 = 0; var6 < var4.bjjgvjuycdfylyejgkz; var6++) {
            var4.bwmeqenbeweynogwzwf[var6] = var4.bmoqvfsxpcjlmzpjpxp[var6];
            var4.beqlluqkpeqmxalubjz[var6] = var4.bhjppzvosyipwekctsi[var6];
            var4.bmrhhgfxzywjhbhjfgy[var6] = var4.bmkupjdsmgjdutqooob[var6];
         }

         benumylyzzmtucdkghr(var4, var1);
         double var29 = bvgzgwrclrwtmyyzdmz(var3.glowStrength, 0.0, 1.5);

         for (int var8 = 0; var8 < var4.bjjgvjuycdfylyejgkz - 1 && var4.bdcvowmkptscaqdnmun[var8] < var4.bxdqdfrumaikrzwlcbz; var8++) {
            double var9 = bkctflqpmnptkckehdv(var4, var8);
            if (!(var9 <= 1.0E-9)) {
               double var11 = var4.bdcvowmkptscaqdnmun[var8] / var4.bmqgngjelecepkywzab;
               double var13 = btaomodwytqnozbssan(var4.bdcvowmkptscaqdnmun[var8], var4.bdcvowmkptscaqdnmun[var8 + 1], var9) / var4.bmqgngjelecepkywzab;
               double var15 = var3.taper ? 0.1 + 0.9 * Math.sqrt(var11) : 1.0;
               double var17 = var3.taper ? 0.1 + 0.9 * Math.sqrt(var13) : 1.0;
               double var19 = var3.width * 0.5 * var15;
               double var21 = var3.width * 0.5 * var17;
               double var23 = var19 + var3.glowSize * var15;
               double var25 = var21 + var3.glowSize * var17;
               int var27 = var4.bwiictpzxzvthrwbilj[var8];
               int var28 = bfxqezogxjgsojjjzvw(var27, var4.bwiictpzxzvthrwbilj[var8 + 1], var9);
               bkctflqpmnptkckehdv(var4, var5, var8, var9, -var23, -var19, -var25, -var21, var27, var28, 0.0, 0.28 * var29);
               bkctflqpmnptkckehdv(var4, var5, var8, var9, var19, var23, var21, var25, var27, var28, 0.28 * var29, 0.0);
               bkctflqpmnptkckehdv(var4, var5, var8, var9, -var19, 0.0, -var21, 0.0, var27, var28, 0.22, 0.8);
               bkctflqpmnptkckehdv(var4, var5, var8, var9, 0.0, var19, 0.0, var21, var27, var28, 0.8, 0.22);
               var27 = bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var27, 0.32);
               var28 = bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(var28, 0.32);
               bkctflqpmnptkckehdv(var4, var5, var8, var9, -var19 * 0.16, var19 * 0.16, -var21 * 0.16, var21 * 0.16, var27, var28, 0.9, 0.9);
            }
         }

         bkctflqpmnptkckehdv(var4, var1, var0.arcOrigin(), var3.width, var3.taper, var5);
      }
   }

   private static void bkctflqpmnptkckehdv(
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var0,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1,
      double var2,
      double var4,
      boolean var6,
      bvnzeoacxveukyzsydh.bssjifcbliuubueddkh var7
   ) {
      if (bdluwaykotlusfilabl(var2) && !(var2 < 0.0)) {
         double var8 = Math.max(0.65, var4 * 8.0);
         double var10 = var8 - var2 % var8;
         int var12 = 0;
         int var13 = 0;

         for (double var14 = var10; var14 < var0.bxdqdfrumaikrzwlcbz && var13 < 24; var13++) {
            while (var12 < var0.bjjgvjuycdfylyejgkz - 2 && var0.bdcvowmkptscaqdnmun[var12 + 1] < var14) {
               var12++;
            }

            double var16 = bvgzgwrclrwtmyyzdmz(
               (var14 - var0.bdcvowmkptscaqdnmun[var12]) / Math.max(1.0E-9, var0.bdcvowmkptscaqdnmun[var12 + 1] - var0.bdcvowmkptscaqdnmun[var12]), 0.0, 1.0
            );
            double var18 = btaomodwytqnozbssan(var0.bmoqvfsxpcjlmzpjpxp[var12], var0.bmoqvfsxpcjlmzpjpxp[var12 + 1], var16);
            double var20 = btaomodwytqnozbssan(var0.bhjppzvosyipwekctsi[var12], var0.bhjppzvosyipwekctsi[var12 + 1], var16);
            double var22 = btaomodwytqnozbssan(var0.bmkupjdsmgjdutqooob[var12], var0.bmkupjdsmgjdutqooob[var12 + 1], var16);
            double var24 = Math.min(0.045, var4 * 0.38) * (var6 ? 0.3 + 0.7 * var14 / var0.bmqgngjelecepkywzab : 1.0);
            int var26 = bgwhwihbukxgcmfkmlw(
               bgolqzmnimxmyfggbns.btewvctgzwuxdhjclwb(bfxqezogxjgsojjjzvw(var0.bwiictpzxzvthrwbilj[var12], var0.bwiictpzxzvthrwbilj[var12 + 1], var16), 0.3),
               bkctflqpmnptkckehdv(var0, var14) * 0.65
            );
            int var27 = bgwhwihbukxgcmfkmlw(var26, 0.3);
            bkctflqpmnptkckehdv(
               var0,
               var7,
               var18 - var1.rightX * var24,
               var20 - var1.rightY * var24,
               var22 - var1.rightZ * var24,
               var27,
               var18 - var1.upX * var24 * 1.5,
               var20 - var1.upY * var24 * 1.5,
               var22 - var1.upZ * var24 * 1.5,
               var26,
               var18 + var1.rightX * var24,
               var20 + var1.rightY * var24,
               var22 + var1.rightZ * var24,
               var27,
               var18 + var1.upX * var24 * 1.5,
               var20 + var1.upY * var24 * 1.5,
               var22 + var1.upZ * var24 * 1.5,
               var26
            );
            var14 += var8;
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(
      bvnzeoacxveukyzsydh.brtrqdjaojhkiehriqq var0,
      bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1,
      bvnzeoacxveukyzsydh.bsxubcxqdnuuobulofm var2,
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var3,
      bvnzeoacxveukyzsydh.bssjifcbliuubueddkh var4
   ) {
      if (var0 != null
         && var3 != null
         && var4 != null
         && var1 != null
         && borvalxlozrjhuuxjgq(var1.x)
         && borvalxlozrjhuuxjgq(var1.y)
         && borvalxlozrjhuuxjgq(var1.z)
         && bdluwaykotlusfilabl(var1.rightX)
         && bdluwaykotlusfilabl(var1.rightY)
         && bdluwaykotlusfilabl(var1.rightZ)
         && bdluwaykotlusfilabl(var1.upX)
         && bdluwaykotlusfilabl(var1.upY)
         && bdluwaykotlusfilabl(var1.upZ)) {
         if (var2 == null
            || borvalxlozrjhuuxjgq(var2.x)
               && borvalxlozrjhuuxjgq(var2.y)
               && borvalxlozrjhuuxjgq(var2.z)
               && bdluwaykotlusfilabl(var2.gap)
               && !(var2.gap < 0.0)
               && bdluwaykotlusfilabl(var2.feather)
               && !(var2.feather < 0.0)
               && bkctflqpmnptkckehdv(var2.body)) {
            int var5 = var0.size();
            int var6 = Math.min(513, var5);
            int var7 = var5 - var6;
            if (var6 < 2) {
               return false;
            } else {
               var3.behrrrgrluzxoavzjyf[0] = 0.0;

               for (int var8 = 0; var8 < var6; var8++) {
                  var3.bnkzkavbevdvqskwbgh[var8] = var0.x(var7 + var8);
                  var3.bqvsfhwaaumqlwcixho[var8] = var0.y(var7 + var8);
                  var3.bgngqjyuxtvravdsqhv[var8] = var0.z(var7 + var8);
                  var3.bynekydlnofntumhmzx[var8] = var0.argb(var7 + var8);
                  if (!borvalxlozrjhuuxjgq(var3.bnkzkavbevdvqskwbgh[var8])
                     || !borvalxlozrjhuuxjgq(var3.bqvsfhwaaumqlwcixho[var8])
                     || !borvalxlozrjhuuxjgq(var3.bgngqjyuxtvravdsqhv[var8])) {
                     return false;
                  }

                  if (var8 > 0) {
                     double var9 = bobwzwehhhdsnmvhjhg(
                        var3.bnkzkavbevdvqskwbgh[var8] - var3.bnkzkavbevdvqskwbgh[var8 - 1],
                        var3.bqvsfhwaaumqlwcixho[var8] - var3.bqvsfhwaaumqlwcixho[var8 - 1],
                        var3.bgngqjyuxtvravdsqhv[var8] - var3.bgngqjyuxtvravdsqhv[var8 - 1]
                     );
                     if (!bdluwaykotlusfilabl(var9) || var9 > 12.0) {
                        return false;
                     }

                     var3.behrrrgrluzxoavzjyf[var8] = var3.behrrrgrluzxoavzjyf[var8 - 1] + var9;
                  }
               }

               var3.bmqgngjelecepkywzab = var3.behrrrgrluzxoavzjyf[var6 - 1];
               if (var3.bmqgngjelecepkywzab <= 1.0E-9) {
                  return false;
               } else {
                  boolean var15 = var2 != null
                     && bobwzwehhhdsnmvhjhg(
                           var3.bnkzkavbevdvqskwbgh[var6 - 1] - var2.x,
                           var3.bqvsfhwaaumqlwcixho[var6 - 1] - var2.y,
                           var3.bgngqjyuxtvravdsqhv[var6 - 1] - var2.z
                        )
                        < 0.15;
                  var3.bxdqdfrumaikrzwlcbz = var3.bmqgngjelecepkywzab - (var15 ? var2.gap : 0.0);
                  var3.feather = var15 ? var2.feather : 0.0;
                  var3.body = var2 == null ? null : var2.body;
                  if (!(var3.bxdqdfrumaikrzwlcbz <= 1.0E-9) && (var2 == null || !(var3.bxdqdfrumaikrzwlcbz < Math.max(0.08, var3.feather + 0.05)))) {
                     var3.bjjgvjuycdfylyejgkz = Math.min(513, Math.max(2, (int)Math.ceil(var3.bmqgngjelecepkywzab / 0.045) + 1));
                     int var16 = 0;

                     for (int var10 = 0; var10 < var3.bjjgvjuycdfylyejgkz; var10++) {
                        double var11 = var3.bmqgngjelecepkywzab * var10 / (var3.bjjgvjuycdfylyejgkz - 1);

                        while (var16 < var6 - 2 && var3.behrrrgrluzxoavzjyf[var16 + 1] <= var11) {
                           var16++;
                        }

                        double var13 = bvgzgwrclrwtmyyzdmz(
                           (var11 - var3.behrrrgrluzxoavzjyf[var16]) / Math.max(1.0E-9, var3.behrrrgrluzxoavzjyf[var16 + 1] - var3.behrrrgrluzxoavzjyf[var16]),
                           0.0,
                           1.0
                        );
                        var3.bdcvowmkptscaqdnmun[var10] = var11;
                        var3.bmoqvfsxpcjlmzpjpxp[var10] = btaomodwytqnozbssan(var3.bnkzkavbevdvqskwbgh[var16], var3.bnkzkavbevdvqskwbgh[var16 + 1], var13);
                        var3.bhjppzvosyipwekctsi[var10] = btaomodwytqnozbssan(var3.bqvsfhwaaumqlwcixho[var16], var3.bqvsfhwaaumqlwcixho[var16 + 1], var13);
                        var3.bmkupjdsmgjdutqooob[var10] = btaomodwytqnozbssan(var3.bgngqjyuxtvravdsqhv[var16], var3.bgngqjyuxtvravdsqhv[var16 + 1], var13);
                        var3.bwiictpzxzvthrwbilj[var10] = bfxqezogxjgsojjjzvw(var3.bynekydlnofntumhmzx[var16], var3.bynekydlnofntumhmzx[var16 + 1], var13);
                     }

                     return true;
                  } else {
                     return false;
                  }
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void bkctflqpmnptkckehdv(bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var0, bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1) {
      for (int var2 = 0; var2 < var0.bjjgvjuycdfylyejgkz; var2++) {
         int var3 = Math.max(0, var2 - 1);
         int var4 = Math.min(var0.bjjgvjuycdfylyejgkz - 1, var2 + 1);
         double var5 = var0.bmoqvfsxpcjlmzpjpxp[var4] - var0.bmoqvfsxpcjlmzpjpxp[var3];
         double var7 = var0.bhjppzvosyipwekctsi[var4] - var0.bhjppzvosyipwekctsi[var3];
         double var9 = var0.bmkupjdsmgjdutqooob[var4] - var0.bmkupjdsmgjdutqooob[var3];
         double var11 = bobwzwehhhdsnmvhjhg(var5, var7, var9);
         if (var11 < 1.0E-9) {
            var5 = 1.0;
            var7 = 0.0;
            var9 = 0.0;
            var11 = 1.0;
         }

         var5 /= var11;
         var7 /= var11;
         var9 /= var11;
         double var13 = var2 == 0 ? var1.upX : var0.btlzkycldhnqhzopplr[var2 - 1];
         double var15 = var2 == 0 ? var1.upY : var0.bpveiqssugledlvfbzt[var2 - 1];
         double var17 = var2 == 0 ? var1.upZ : var0.bwfjzncbxsdwhtattoa[var2 - 1];
         double var19 = var13 * var5 + var15 * var7 + var17 * var9;
         var13 -= var19 * var5;
         var15 -= var19 * var7;
         var17 -= var19 * var9;
         double var21 = bobwzwehhhdsnmvhjhg(var13, var15, var17);
         if (var21 < 1.0E-9) {
            var19 = var1.rightX * var5 + var1.rightY * var7 + var1.rightZ * var9;
            var13 = var1.rightX - var19 * var5;
            var15 = var1.rightY - var19 * var7;
            var17 = var1.rightZ - var19 * var9;
            var21 = bobwzwehhhdsnmvhjhg(var13, var15, var17);
         }

         if (var21 < 1.0E-9) {
            var13 = -var9;
            var15 = 0.0;
            var17 = var5;
            var21 = bobwzwehhhdsnmvhjhg(var13, var15, var5);
         }

         if (var21 < 1.0E-9) {
            var13 = 1.0;
            var15 = 0.0;
            var17 = 0.0;
            var21 = 1.0;
         }

         var0.btlzkycldhnqhzopplr[var2] = var13 / var21;
         var0.bpveiqssugledlvfbzt[var2] = var15 / var21;
         var0.bwfjzncbxsdwhtattoa[var2] = var17 / var21;
         var0.bpfczypnveqoypskowu[var2] = var7 * var0.bwfjzncbxsdwhtattoa[var2] - var9 * var0.bpveiqssugledlvfbzt[var2];
         var0.bhhrtdujsulczeydkfj[var2] = var9 * var0.btlzkycldhnqhzopplr[var2] - var5 * var0.bwfjzncbxsdwhtattoa[var2];
         var0.btyuxkanmujgmfkcbwc[var2] = var5 * var0.bpveiqssugledlvfbzt[var2] - var7 * var0.btlzkycldhnqhzopplr[var2];
      }
   }

   private static void benumylyzzmtucdkghr(bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var0, bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var1) {
      for (int var2 = 0; var2 < var0.bjjgvjuycdfylyejgkz; var2++) {
         int var3 = Math.max(0, var2 - 1);
         int var4 = Math.min(var0.bjjgvjuycdfylyejgkz - 1, var2 + 1);
         double var5 = var0.bwmeqenbeweynogwzwf[var4] - var0.bwmeqenbeweynogwzwf[var3];
         double var7 = var0.beqlluqkpeqmxalubjz[var4] - var0.beqlluqkpeqmxalubjz[var3];
         double var9 = var0.bmrhhgfxzywjhbhjfgy[var4] - var0.bmrhhgfxzywjhbhjfgy[var3];
         double var11 = var1.x - var0.bwmeqenbeweynogwzwf[var2];
         double var13 = var1.y - var0.beqlluqkpeqmxalubjz[var2];
         double var15 = var1.z - var0.bmrhhgfxzywjhbhjfgy[var2];
         double var17 = var7 * var15 - var9 * var13;
         double var19 = var9 * var11 - var5 * var15;
         double var21 = var5 * var13 - var7 * var11;
         double var23 = bobwzwehhhdsnmvhjhg(var17, var19, var21);
         if (var23 < 1.0E-9) {
            var17 = var1.rightX;
            var19 = var1.rightY;
            var21 = var1.rightZ;
            var23 = bobwzwehhhdsnmvhjhg(var17, var19, var21);
         }

         if (var2 > 0
            && var17 * var0.bgjwphnaqjnnwovxwmr[var2 - 1] + var19 * var0.blgcvcgpvuurnnjotmu[var2 - 1] + var21 * var0.bqgfchfuppjblroalpr[var2 - 1] < 0.0) {
            var23 = -var23;
         }

         var0.bgjwphnaqjnnwovxwmr[var2] = var17 / var23;
         var0.blgcvcgpvuurnnjotmu[var2] = var19 / var23;
         var0.bqgfchfuppjblroalpr[var2] = var21 / var23;
      }
   }

   private static void bkctflqpmnptkckehdv(
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var0,
      bvnzeoacxveukyzsydh.bssjifcbliuubueddkh var1,
      int var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15
   ) {
      double var17 = btaomodwytqnozbssan(var0.bmoqvfsxpcjlmzpjpxp[var2], var0.bmoqvfsxpcjlmzpjpxp[var2 + 1], var3);
      double var19 = btaomodwytqnozbssan(var0.bhjppzvosyipwekctsi[var2], var0.bhjppzvosyipwekctsi[var2 + 1], var3);
      double var21 = btaomodwytqnozbssan(var0.bmkupjdsmgjdutqooob[var2], var0.bmkupjdsmgjdutqooob[var2 + 1], var3);
      double var23 = btaomodwytqnozbssan(var0.bpucfbxmemzbfaotrzs[var2], var0.bpucfbxmemzbfaotrzs[var2 + 1], var3);
      double var25 = btaomodwytqnozbssan(var0.bgwrvpmkgjmgqhtfdgs[var2], var0.bgwrvpmkgjmgqhtfdgs[var2 + 1], var3);
      double var27 = btaomodwytqnozbssan(var0.bobigoffuffgehqxfps[var2], var0.bobigoffuffgehqxfps[var2 + 1], var3);
      double var29 = btaomodwytqnozbssan(var0.bhpwsxsxzdbnkspcyzv[var2], var0.bhpwsxsxzdbnkspcyzv[var2 + 1], var3);
      var5 += var0.bhpwsxsxzdbnkspcyzv[var2];
      var7 += var0.bhpwsxsxzdbnkspcyzv[var2];
      var9 += var29;
      var11 += var29;
      int var31 = bgwhwihbukxgcmfkmlw(var0.bwiictpzxzvthrwbilj[var2], bkctflqpmnptkckehdv(var0, var0.bdcvowmkptscaqdnmun[var2]));
      int var32 = bgwhwihbukxgcmfkmlw(
         bfxqezogxjgsojjjzvw(var0.bwiictpzxzvthrwbilj[var2], var0.bwiictpzxzvthrwbilj[var2 + 1], var3),
         bkctflqpmnptkckehdv(var0, btaomodwytqnozbssan(var0.bdcvowmkptscaqdnmun[var2], var0.bdcvowmkptscaqdnmun[var2 + 1], var3))
      );
      bkctflqpmnptkckehdv(
         var0,
         var1,
         var0.bmoqvfsxpcjlmzpjpxp[var2] + var0.bpucfbxmemzbfaotrzs[var2] * var5,
         var0.bhjppzvosyipwekctsi[var2] + var0.bgwrvpmkgjmgqhtfdgs[var2] * var5,
         var0.bmkupjdsmgjdutqooob[var2] + var0.bobigoffuffgehqxfps[var2] * var5,
         bgwhwihbukxgcmfkmlw(var31, var13),
         var0.bmoqvfsxpcjlmzpjpxp[var2] + var0.bpucfbxmemzbfaotrzs[var2] * var7,
         var0.bhjppzvosyipwekctsi[var2] + var0.bgwrvpmkgjmgqhtfdgs[var2] * var7,
         var0.bmkupjdsmgjdutqooob[var2] + var0.bobigoffuffgehqxfps[var2] * var7,
         bgwhwihbukxgcmfkmlw(var31, var15),
         var17 + var23 * var11,
         var19 + var25 * var11,
         var21 + var27 * var11,
         bgwhwihbukxgcmfkmlw(var32, var15),
         var17 + var23 * var9,
         var19 + var25 * var9,
         var21 + var27 * var9,
         bgwhwihbukxgcmfkmlw(var32, var13)
      );
   }

   private static void bkctflqpmnptkckehdv(
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var0,
      bvnzeoacxveukyzsydh.bssjifcbliuubueddkh var1,
      int var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      int var13,
      int var14,
      double var15,
      double var17
   ) {
      double var19 = btaomodwytqnozbssan(var0.bwmeqenbeweynogwzwf[var2], var0.bwmeqenbeweynogwzwf[var2 + 1], var3);
      double var21 = btaomodwytqnozbssan(var0.beqlluqkpeqmxalubjz[var2], var0.beqlluqkpeqmxalubjz[var2 + 1], var3);
      double var23 = btaomodwytqnozbssan(var0.bmrhhgfxzywjhbhjfgy[var2], var0.bmrhhgfxzywjhbhjfgy[var2 + 1], var3);
      double var25 = btaomodwytqnozbssan(var0.bgjwphnaqjnnwovxwmr[var2], var0.bgjwphnaqjnnwovxwmr[var2 + 1], var3);
      double var27 = btaomodwytqnozbssan(var0.blgcvcgpvuurnnjotmu[var2], var0.blgcvcgpvuurnnjotmu[var2 + 1], var3);
      double var29 = btaomodwytqnozbssan(var0.bqgfchfuppjblroalpr[var2], var0.bqgfchfuppjblroalpr[var2 + 1], var3);
      var13 = bgwhwihbukxgcmfkmlw(var13, bkctflqpmnptkckehdv(var0, var0.bdcvowmkptscaqdnmun[var2]));
      var14 = bgwhwihbukxgcmfkmlw(
         var14, bkctflqpmnptkckehdv(var0, btaomodwytqnozbssan(var0.bdcvowmkptscaqdnmun[var2], var0.bdcvowmkptscaqdnmun[var2 + 1], var3))
      );
      bkctflqpmnptkckehdv(
         var0,
         var1,
         var0.bwmeqenbeweynogwzwf[var2] + var0.bgjwphnaqjnnwovxwmr[var2] * var5,
         var0.beqlluqkpeqmxalubjz[var2] + var0.blgcvcgpvuurnnjotmu[var2] * var5,
         var0.bmrhhgfxzywjhbhjfgy[var2] + var0.bqgfchfuppjblroalpr[var2] * var5,
         bgwhwihbukxgcmfkmlw(var13, var15),
         var0.bwmeqenbeweynogwzwf[var2] + var0.bgjwphnaqjnnwovxwmr[var2] * var7,
         var0.beqlluqkpeqmxalubjz[var2] + var0.blgcvcgpvuurnnjotmu[var2] * var7,
         var0.bmrhhgfxzywjhbhjfgy[var2] + var0.bqgfchfuppjblroalpr[var2] * var7,
         bgwhwihbukxgcmfkmlw(var13, var17),
         var19 + var25 * var11,
         var21 + var27 * var11,
         var23 + var29 * var11,
         bgwhwihbukxgcmfkmlw(var14, var17),
         var19 + var25 * var9,
         var21 + var27 * var9,
         var23 + var29 * var9,
         bgwhwihbukxgcmfkmlw(var14, var15)
      );
   }

   private static void bkctflqpmnptkckehdv(
      bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var0,
      bvnzeoacxveukyzsydh.bssjifcbliuubueddkh var1,
      double var2,
      double var4,
      double var6,
      int var8,
      double var9,
      double var11,
      double var13,
      int var15,
      double var16,
      double var18,
      double var20,
      int var22,
      double var23,
      double var25,
      double var27,
      int var29
   ) {
      if ((var8 | var15 | var22 | var29) >>> 24 != 0
         && borvalxlozrjhuuxjgq(var2)
         && borvalxlozrjhuuxjgq(var4)
         && borvalxlozrjhuuxjgq(var6)
         && borvalxlozrjhuuxjgq(var9)
         && borvalxlozrjhuuxjgq(var11)
         && borvalxlozrjhuuxjgq(var13)
         && borvalxlozrjhuuxjgq(var16)
         && borvalxlozrjhuuxjgq(var18)
         && borvalxlozrjhuuxjgq(var20)
         && borvalxlozrjhuuxjgq(var23)
         && borvalxlozrjhuuxjgq(var25)
         && borvalxlozrjhuuxjgq(var27)) {
         bvnzeoacxveukyzsydh.bkctflqpmnptkckehdv var30 = var0.body;
         if (var30 == null
            || !(Math.min(Math.min(var2, var9), Math.min(var16, var23)) <= var30.maxX + 0.02)
            || !(Math.max(Math.max(var2, var9), Math.max(var16, var23)) >= var30.minX - 0.02)
            || !(Math.min(Math.min(var4, var11), Math.min(var18, var25)) <= var30.maxY + 0.02)
            || !(Math.max(Math.max(var4, var11), Math.max(var18, var25)) >= var30.minY - 0.02)
            || !(Math.min(Math.min(var6, var13), Math.min(var20, var27)) <= var30.maxZ + 0.02)
            || !(Math.max(Math.max(var6, var13), Math.max(var20, var27)) >= var30.minZ - 0.02)) {
            var1.bkctflqpmnptkckehdv(var2, var4, var6, var8);
            var1.bkctflqpmnptkckehdv(var9, var11, var13, var15);
            var1.bkctflqpmnptkckehdv(var16, var18, var20, var22);
            var1.bkctflqpmnptkckehdv(var23, var25, var27, var29);
         }
      }
   }

   private static double bkctflqpmnptkckehdv(bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var0, int var1) {
      return bvgzgwrclrwtmyyzdmz(
         (var0.bxdqdfrumaikrzwlcbz - var0.bdcvowmkptscaqdnmun[var1]) / Math.max(1.0E-9, var0.bdcvowmkptscaqdnmun[var1 + 1] - var0.bdcvowmkptscaqdnmun[var1]),
         0.0,
         1.0
      );
   }

   private static double bkctflqpmnptkckehdv(bvnzeoacxveukyzsydh.btktsyzjpevueiiqpxe var0, double var1) {
      double var3 = var0.feather > 1.0E-9 ? bvgzgwrclrwtmyyzdmz((var0.bxdqdfrumaikrzwlcbz - var1) / var0.feather, 0.0, 1.0) : 1.0;
      return var3 * var3 * (3.0 - 2.0 * var3);
   }

   private static double bsxubcxqdnuuobulofm(int var0, double var1) {
      return switch (var0) {
         case 0 -> 0.0;
         case 1 -> var1;
         case 2 -> 0.5;
         case 3 -> 1.0 - var1;
         default -> 1.0;
      };
   }

   private static boolean bkctflqpmnptkckehdv(bvnzeoacxveukyzsydh.bkctflqpmnptkckehdv var0) {
      return var0 == null
         || borvalxlozrjhuuxjgq(var0.minX)
            && borvalxlozrjhuuxjgq(var0.minY)
            && borvalxlozrjhuuxjgq(var0.minZ)
            && borvalxlozrjhuuxjgq(var0.maxX)
            && borvalxlozrjhuuxjgq(var0.maxY)
            && borvalxlozrjhuuxjgq(var0.maxZ)
            && var0.minX <= var0.maxX
            && var0.minY <= var0.maxY
            && var0.minZ <= var0.maxZ;
   }

   private static int bgwhwihbukxgcmfkmlw(int var0, double var1) {
      return (int)((var0 >>> 24) * bvgzgwrclrwtmyyzdmz(var1, 0.0, 1.0)) << 24 | var0 & 16777215;
   }

   private static int bfxqezogxjgsojjjzvw(int var0, int var1, double var2) {
      double var4 = bvgzgwrclrwtmyyzdmz(var2, 0.0, 1.0);
      int var6 = 0;

      for (byte var7 = 0; var7 <= 24; var7 += 8) {
         int var8 = var0 >>> var7 & 0xFF;
         int var9 = var1 >>> var7 & 0xFF;
         var6 |= (int)Math.round(var8 + (var9 - var8) * var4) << var7;
      }

      return var6;
   }

   private static double bobwzwehhhdsnmvhjhg(double var0, double var2, double var4) {
      return Math.hypot(Math.hypot(var0, var2), var4);
   }

   private static double btaomodwytqnozbssan(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   private static double bvgzgwrclrwtmyyzdmz(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   private static boolean bdluwaykotlusfilabl(double var0) {
      return Double.isFinite(var0);
   }

   private static boolean borvalxlozrjhuuxjgq(double var0) {
      return bdluwaykotlusfilabl(var0) && Math.abs(var0) <= 1.0E9;
   }

   public record benumylyzzmtucdkghr(double width, double glowSize, double glowStrength, boolean taper) {
   }

   public record bfxqezogxjgsojjjzvw(
      double radius, double strandWidth, double phase, double pitch, double glowSize, double glowStrength, boolean taper, int secondColor
   ) {
   }

   public record bgwhwihbukxgcmfkmlw(double width, boolean taper) {
   }

   public record bhchzcpptyvoksmewkr(double x, double y, double z, double rightX, double rightY, double rightZ, double upX, double upY, double upZ) {
   }

   public record bkctflqpmnptkckehdv(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
   }

   public record bqvfnbleutdmpguxhqn(
      double height, double softness, double glowSize, double glowStrength, boolean taper, double amplitude, double phase, double waves
   ) {
   }

   public interface brtrqdjaojhkiehriqq {
      default double arcOrigin() {
         return 0.0;
      }

      default double ageFraction(int var1) {
         return 0.0;
      }

      int size();

      double x(int var1);

      double y(int var1);

      double z(int var1);

      int argb(int var1);
   }

   @FunctionalInterface
   public interface bssjifcbliuubueddkh {
      void bkctflqpmnptkckehdv(double var1, double var3, double var5, int var7);
   }

   public record bsxubcxqdnuuobulofm(double x, double y, double z, bvnzeoacxveukyzsydh.bkctflqpmnptkckehdv body, double gap, double feather) {
   }

   public static final class btktsyzjpevueiiqpxe {
      private final double[] bnkzkavbevdvqskwbgh = new double[513];
      private final double[] bqvsfhwaaumqlwcixho = new double[513];
      private final double[] bgngqjyuxtvravdsqhv = new double[513];
      private final double[] behrrrgrluzxoavzjyf = new double[513];
      private final int[] bynekydlnofntumhmzx = new int[513];
      private final double[] btmhoxwebtfrpihjtiv = new double[513];
      private final double[] bvcxumgcdunjzeklkzk = new double[64];
      private final double[] bfphvacxqsrsskyuyqw = new double[64];
      private final double[] bclfgfrvaygeuqqhqmy = new double[64];
      private final double[] bmoqvfsxpcjlmzpjpxp = new double[513];
      private final double[] bhjppzvosyipwekctsi = new double[513];
      private final double[] bmkupjdsmgjdutqooob = new double[513];
      private final double[] bdcvowmkptscaqdnmun = new double[513];
      private final int[] bwiictpzxzvthrwbilj = new int[513];
      private final double[] btlzkycldhnqhzopplr = new double[513];
      private final double[] bpveiqssugledlvfbzt = new double[513];
      private final double[] bwfjzncbxsdwhtattoa = new double[513];
      private final double[] bpfczypnveqoypskowu = new double[513];
      private final double[] bhhrtdujsulczeydkfj = new double[513];
      private final double[] btyuxkanmujgmfkcbwc = new double[513];
      private final double[] bpucfbxmemzbfaotrzs = new double[513];
      private final double[] bgwrvpmkgjmgqhtfdgs = new double[513];
      private final double[] bobigoffuffgehqxfps = new double[513];
      private final double[] bwmeqenbeweynogwzwf = new double[513];
      private final double[] beqlluqkpeqmxalubjz = new double[513];
      private final double[] bmrhhgfxzywjhbhjfgy = new double[513];
      private final double[] bgjwphnaqjnnwovxwmr = new double[513];
      private final double[] blgcvcgpvuurnnjotmu = new double[513];
      private final double[] bqgfchfuppjblroalpr = new double[513];
      private final double[] bhpwsxsxzdbnkspcyzv = new double[513];
      private int bjjgvjuycdfylyejgkz;
      private double bmqgngjelecepkywzab;
      private double bxdqdfrumaikrzwlcbz;
      private double feather;
      private bvnzeoacxveukyzsydh.bkctflqpmnptkckehdv body;
   }

   public record bvgzgwrclrwtmyyzdmz(double radius, double width, double spacing, double glowSize, double glowStrength, boolean taper, int budget) {
   }

   public record bvvjsfohvxmiundfxqx(double radius, double spacing, double glowStrength, boolean taper) {
   }
}
