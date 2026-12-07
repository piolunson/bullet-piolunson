package com.bulletclient.client.util;

import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class brlhurpufknvxxtnlng {
   private static final float[][] bvxzaimzgvjihgjeklk = new float[][]{
      {0.0F, 1.5F, 0.0F}, {0.0F, -1.5F, 0.0F}, {1.0F, 0.0F, 0.0F}, {-1.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 1.0F}, {0.0F, 0.0F, -1.0F}
   };
   private static final int[][] bwcauyqxbpqffftbzad = new int[][]{{0, 2, 4}, {0, 4, 3}, {0, 3, 5}, {0, 5, 2}, {1, 4, 2}, {1, 3, 4}, {1, 5, 3}, {1, 2, 5}};
   private static final float[] bpyzqebiavvabtsaaju = new float[]{1.0F, 0.8F, 0.6F, 0.9F, 0.7F, 0.5F, 0.4F, 0.6F};
   private static final double[] bkqljmkwcsnghqzhktl = new double[65536];
   private final float[] bobdkuusmfaltevlzks = new float[1296];
   private final int[] bziirjehgrpjwlqwivc = new int[432];
   private final bcrfqhiwqlvqswsbxnm bfyvqpoyrhuetjgkeho = new bcrfqhiwqlvqswsbxnm();
   private final bcrfqhiwqlvqswsbxnm bapgfdxylgssdpxbjtb = new bcrfqhiwqlvqswsbxnm();

   public void bobwzwehhhdsnmvhjhg() {
      this.bfyvqpoyrhuetjgkeho.bobwzwehhhdsnmvhjhg();
      this.bapgfdxylgssdpxbjtb.bobwzwehhhdsnmvhjhg();
   }

   public void bkctflqpmnptkckehdv(
      Object var1,
      class_4587 var2,
      class_4597 var3,
      class_243 var4,
      class_243 var5,
      class_243 var6,
      boolean var7,
      float var8,
      float var9,
      float var10,
      float var11,
      int var12,
      double var13,
      double var15,
      boolean var17,
      boolean var18,
      float var19,
      boolean var20
   ) {
      long var21 = System.nanoTime();
      double var23 = this.bfyvqpoyrhuetjgkeho
         .bkctflqpmnptkckehdv(this.bfyvqpoyrhuetjgkeho.bxldzqwlgygsxocffbz() + 60.0, var21, 7.0E7 / Math.max(0.1, var15), false);
      class_310 var25 = class_310.method_1551();
      boolean var26 = var25.field_1687
               .method_17742(
                  new class_3959(var25.field_1773.method_19418().method_71156(), var6, class_3960.field_17558, class_242.field_1348, var25.field_1724)
               )
               .method_17783()
            != class_240.field_1333
         || var7;
      float var27 = (float)this.bapgfdxylgssdpxbjtb.bkctflqpmnptkckehdv(var26 ? 1.0 : 0.0, var21, 3.5E8, true);
      class_243[] var28 = new class_243[18];
      double var29 = var8 * 1.5 * (1.2 - 0.5 * var10) * var13;
      int var31 = 0;
      int var32 = 0;

      for (int var33 = 0; var33 < 18; var33++) {
         int var34 = var33 * 20;
         double var35 = Math.toRadians(var34 + var23 * 0.3);
         int var37 = (int)((float)var35 * 10430.378350470453) & 65535;
         float var38 = (float)(bkqljmkwcsnghqzhktl[var37] * var29);
         float var39 = (float)(bkqljmkwcsnghqzhktl[var37 + 16384 & 65535] * var29);
         float var40 = 0.1F + (float)(var9 * Math.abs(bkqljmkwcsnghqzhktl[(int)(var34 * 10430.378350470453) & 65535]));
         var28[var33] = var4.method_1031(var38, var40, var39);
         Vector3f var41 = new Vector3f(
               (float)(var5.field_1352 - var4.field_1352 - var38),
               (float)(var5.field_1351 - var4.field_1351 + var9 * 0.5 - 1.0),
               (float)(var5.field_1350 - var4.field_1350 - var39)
            )
            .normalize();
         Quaternionf var42 = new Quaternionf().rotationTo(0.0F, 1.0F, 0.0F, var41.x, var41.y, var41.z);

         for (int var43 = 0; var43 < 8; var43++) {
            int var44 = Math.round((var12 >>> 16 & 0xFF) * bpyzqebiavvabtsaaju[var43]) << 16
               | Math.round((var12 >>> 8 & 0xFF) * bpyzqebiavvabtsaaju[var43]) << 8
               | Math.round((var12 & 0xFF) * bpyzqebiavvabtsaaju[var43]);
            int var45 = Math.round(Math.clamp(var11, 0.0F, 1.0F) * 255.0F) << 24 | var44;

            for (int var49 : bwcauyqxbpqffftbzad[var43]) {
               float[] var50 = bvxzaimzgvjihgjeklk[var49];
               Vector3f var51 = var42.transform(new Vector3f(var50[0] * 0.1F, var50[1] * 0.1F, var50[2] * 0.1F));
               this.bobdkuusmfaltevlzks[var31++] = var38 + var51.x;
               this.bobdkuusmfaltevlzks[var31++] = var40 + var51.y;
               this.bobdkuusmfaltevlzks[var31++] = var39 + var51.z;
               this.bziirjehgrpjwlqwivc[var32++] = var45;
            }
         }
      }

      bjyedcqanizftwwfnec.bkctflqpmnptkckehdv(var1, this.bobdkuusmfaltevlzks, this.bziirjehgrpjwlqwivc, var4, var28, var12, var11, var27, var17);
      barhzyuezaudmtvsglg.bkctflqpmnptkckehdv(var1, var28, var12, var10, var18 ? var19 : 0.0F, var20);
   }

   static {
      for (int var0 = 0; var0 < bkqljmkwcsnghqzhktl.length; var0++) {
         bkqljmkwcsnghqzhktl[var0] = Math.sin(var0 * Math.PI * 2.0 / bkqljmkwcsnghqzhktl.length);
      }
   }
}
