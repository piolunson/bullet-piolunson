package com.bulletclient.client.util.sky;

import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bgolqzmnimxmyfggbns;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_9848;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;

public final class bgwhwihbukxgcmfkmlw {
   private static final int bfcxcbxclwghpwfpxgy = 5;
   private static final int bflvklpntoiztfextxy = 5;
   private static final double btxvkhvzteqimbaidnq = 23.0;
   private static final double btgfbtqteokxulhreai = 1.2;
   private static final double btflthmrfccnieatimq = bsyfbbcmziiejvzepzp(24.2);
   private static final double bngudcimmskrhjnbkzw = bsyfbbcmziiejvzepzp(24.2 + Math.sqrt(3.0) * 5.0 * 0.5);
   private static final int birbhttgvyoducpcnqn = 96;
   private static final int bagmohnwxxkvqsekqgl = 12;
   private static final int brsiranrnzcmiiwwnhw = 256;
   private static final float[] bbpogialkbpousqvxhs = new float[]{1.0F, 0.5F, -0.5F, -1.0F, -0.5F, 0.5F};
   private static final float[] bbzeqzeyqnvcaurxnpk = new float[]{0.0F, 0.8660254F, 0.8660254F, 0.0F, -0.8660254F, -0.8660254F};
   private final long bnaaevfmxpuctxzrdjh = System.nanoTime();
   private final bgolqzmnimxmyfggbns bbwlalmndcgdpadbwdu = new bgolqzmnimxmyfggbns();
   private final ArrayList<bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv> bxkershuswokijcdtfw = new ArrayList();
   private int bfjcrqgvklvyxeglyjr = Integer.MIN_VALUE;
   private int bkfwvyidzsxxwjlmift = Integer.MIN_VALUE;
   private int bhsxgkrcqtfqzxzbdmd = Integer.MIN_VALUE;
   private final Quaternionf brjtvrylbdxaqmweoiq = new Quaternionf();
   private final Vector3f bkhgcisxqxrzmqylhkz = new Vector3f();
   private final Vector3f bzvtaqyakhsgvmiccvp = new Vector3f();
   private final Vector3f bzuyxmepxvufmoburhs = new Vector3f();
   private final Vector3f brzvamihqqgbddnzzvq = new Vector3f();
   private final Vector3f bgqcsracnenqnqtqqsf = new Vector3f();
   private final Vector3f[] blxkqejiinreolpizaj = new Vector3f[]{
      this.bkhgcisxqxrzmqylhkz, this.bzvtaqyakhsgvmiccvp, this.bzuyxmepxvufmoburhs, this.brzvamihqqgbddnzzvq, this.bgqcsracnenqnqtqqsf
   };
   private final Vector3f[] blxjnucusmptywyakji = new Vector3f[]{
      this.bkhgcisxqxrzmqylhkz, this.bzvtaqyakhsgvmiccvp, this.bzuyxmepxvufmoburhs, this.brzvamihqqgbddnzzvq, this.bgqcsracnenqnqtqqsf, new Vector3f()
   };

   public void bkctflqpmnptkckehdv(class_4587 var1, class_4597 var2, double var3, int var5, String var6) {
      if (var1 != null && var2 != null) {
         class_4184 var7 = class_310.method_1551().field_1773.method_19418();
         class_243 var8 = var7.method_71156();
         int var9 = class_9848.method_61324(
            255, (class_9848.method_61327(var5) * 3 + 255) / 4, (class_9848.method_61329(var5) * 3 + 255) / 4, (class_9848.method_61331(var5) * 3 + 255) / 4
         );
         this.bbwlalmndcgdpadbwdu.bupjcdexpmkvgzzrtxp();
         this.bkctflqpmnptkckehdv(
            var8,
            var7.method_23767(),
            class_3532.method_15350(var3 / 150.0, 0.0, 1.0),
            (System.nanoTime() - this.bnaaevfmxpuctxzrdjh) * 1.0E-9,
            var5,
            var9,
            bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr.bbqzlhkrjgxbleusvui(var6)
         );
         if (this.bbwlalmndcgdpadbwdu.size() != 0) {
            boolean var10 = bgcwxjkavapwgrndxbe.bmhcdmnyrsojsrtmatw();
            boolean var11 = bgcwxjkavapwgrndxbe.bfvocbusdehjxkgkbwj();
            bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(true);
            bgcwxjkavapwgrndxbe.byfbkffefszbolnfgdo(true);

            try {
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                  var1, var2, var8, this.bbwlalmndcgdpadbwdu.xyz(), this.bbwlalmndcgdpadbwdu.colors(), this.bbwlalmndcgdpadbwdu.size()
               );
            } finally {
               bgcwxjkavapwgrndxbe.byfbkffefszbolnfgdo(var11);
               bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(var10);
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(
      class_243 var1, Quaternionfc var2, double var3, double var5, int var7, int var8, bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var9
   ) {
      if (!(var3 <= 0.0)) {
         this.bxqaqxbggecehklvviz(var1);
         double var10 = Math.min(1.5, var3 * 1.5);

         byte var12 = switch (var9) {
            case STARS -> 36;
            case SNOW -> 48;
            default -> 64;
         };

         byte var13 = switch (var9) {
            case STARS -> 48;
            case SNOW -> 64;
            default -> 96;
         };
         int var14 = var9 == bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr.STARS ? 12 : 8;
         int var15 = var9 == bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr.STARS ? 16 : 12;
         int var16 = Math.min(var13, (int)Math.ceil(var12 * var10));
         int var17 = Math.min(var15, (int)Math.ceil(var14 * var10));

         byte var18 = switch (var9) {
            case STARS -> 4;
            case SNOW -> 2;
            default -> 1;
         };
         int var19 = var9 == bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr.SNOW ? 6 : 4;
         int var20 = 0;
         int var21 = 0;

         for (int var22 = 0; var22 < this.bxkershuswokijcdtfw.size(); var22++) {
            bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var23 = (bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)this.bxkershuswokijcdtfw.get(var22);
            if (!(var23.rank >= var3)
               && (var23.shard ? var21 != var17 : var20 != var16)
               && this.bbwlalmndcgdpadbwdu.size() + (var23.shard ? var19 : var18) <= 256) {
               class_243 var24 = var23.anchor;
               if (!(var1.method_1025(var24) > btflthmrfccnieatimq) && bgcwxjkavapwgrndxbe.brtrqdjaojhkiehriqq(var24, 1.6)) {
                  double var25 = var5 * var23.speed + var23.phase;
                  double var27 = Math.sin(var25);
                  boolean var29 = var9 == bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr.SNOW;
                  double var30 = var29 ? var25 / (Math.PI * 2) : 0.0;
                  if (var29) {
                     var30 -= Math.floor(var30);
                  }

                  float var32 = (float)(var24.field_1352 - var1.field_1352 + var27 * (var29 ? 0.4 : 0.7));
                  float var33 = (float)(var24.field_1351 - var1.field_1351 + (var29 ? 0.8 - var30 * 1.6 : Math.sin(var25 * 0.7) * 0.55));
                  float var34 = (float)(var24.field_1350 - var1.field_1350 + Math.cos(var25) * (var29 ? 0.4 : 0.7));
                  double var35 = bsyfbbcmziiejvzepzp(var32) + bsyfbbcmziiejvzepzp(var33) + bsyfbbcmziiejvzepzp(var34);
                  if (!(var35 <= 9.0) && !(var35 >= bsyfbbcmziiejvzepzp(23.0))) {
                     double var37 = Math.sqrt(var35);
                     double var39 = Math.min(1.0, (var37 - 3.0) / 4.0)
                        * Math.min(1.0, (23.0 - var37) / 6.0)
                        * (var9 == bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr.SHARDS ? 0.81 + 0.19 * Math.sin(var25 * 2.4) : 0.93 + 0.07 * Math.sin(var25 * 1.6));
                     if (var29) {
                        var39 *= Math.min(1.0, var30 * 8.0) * Math.min(1.0, (1.0 - var30) * 8.0);
                     }

                     if (!(var39 < 0.015)) {
                        if (var23.shard) {
                           switch (var9) {
                              case SHARDS:
                                 this.bkctflqpmnptkckehdv(var23.size, var25, var32, var33, var34, var39, var7, var8);
                                 break;
                              case STREAKS:
                                 this.bkctflqpmnptkckehdv(var2, var23.size, var25, var32, var33, var34, var39, var7, var8);
                                 break;
                              case GLINTS:
                              case FIREFLIES:
                                 this.benumylyzzmtucdkghr(var2, var9, var23.size, var25, var32, var33, var34, var39, var7, var8);
                                 break;
                              case STARS:
                                 this.bkctflqpmnptkckehdv(var2, var23.size, var25, true, var32, var33, var34, var39, var7, var8);
                                 break;
                              case SNOW:
                                 this.benumylyzzmtucdkghr(var2, var23.size, var25, var32, var33, var34, var39, var7, var8);
                           }

                           var21++;
                        } else {
                           switch (var9) {
                              case STARS:
                                 this.bkctflqpmnptkckehdv(var2, var23.size, var25, false, var32, var33, var34, var39, var7, var8);
                                 break;
                              case SNOW:
                                 this.bkctflqpmnptkckehdv(var2, var23.size, var32, var33, var34, var39, var7, var8);
                                 break;
                              default:
                                 this.bkctflqpmnptkckehdv(var2, var9, var23.size, var27, var32, var33, var34, var39, var7, var8);
                           }

                           var20++;
                        }

                        if (var20 == var16 && var21 == var17) {
                           break;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void bxqaqxbggecehklvviz(class_243 var1) {
      int var2 = class_3532.method_15357(var1.field_1352 / 5.0);
      int var3 = class_3532.method_15357(var1.field_1351 / 5.0);
      int var4 = class_3532.method_15357(var1.field_1350 / 5.0);
      if (var2 != this.bfjcrqgvklvyxeglyjr || var3 != this.bkfwvyidzsxxwjlmift || var4 != this.bhsxgkrcqtfqzxzbdmd) {
         this.bxkershuswokijcdtfw.clear();
         this.bfjcrqgvklvyxeglyjr = var2;
         this.bkfwvyidzsxxwjlmift = var3;
         this.bhsxgkrcqtfqzxzbdmd = var4;
         class_243 var5 = new class_243((var2 + 0.5) * 5.0, (var3 + 0.5) * 5.0, (var4 + 0.5) * 5.0);

         for (int var6 = var2 - 5; var6 <= var2 + 5; var6++) {
            for (int var7 = var3 - 5; var7 <= var3 + 5; var7++) {
               for (int var8 = var4 - 5; var8 <= var4 + 5; var8++) {
                  long var9 = batqmzqcbmuzfjtbnmu(var6 * -7046029254386353131L ^ var7 * -3335678366873096957L ^ var8 * -7723592293110705685L);
                  class_243 var11 = new class_243(
                     (var6 + bhchzcpptyvoksmewkr(var9, 10)) * 5.0, (var7 + bhchzcpptyvoksmewkr(var9, 20)) * 5.0, (var8 + bhchzcpptyvoksmewkr(var9, 30)) * 5.0
                  );
                  double var12 = var5.method_1025(var11);
                  if (!(var12 > bngudcimmskrhjnbkzw)) {
                     float var14 = (float)bhchzcpptyvoksmewkr(var9, 50);
                     this.bxkershuswokijcdtfw
                        .add(
                           new bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv(
                              var11,
                              var12,
                              bhchzcpptyvoksmewkr(var9, 0),
                              bhchzcpptyvoksmewkr(var9, 40) * (Math.PI * 2),
                              0.38 + var14 * 0.28,
                              var14,
                              var9 >>> 60 < 4L
                           )
                        );
                  }
               }
            }
         }

         this.bxkershuswokijcdtfw.sort(Comparator.comparingDouble(bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv::order));
      }
   }

   private void bkctflqpmnptkckehdv(
      Quaternionfc var1,
      bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var2,
      float var3,
      double var4,
      float var6,
      float var7,
      float var8,
      double var9,
      int var11,
      int var12
   ) {
      float var13 = 0.04F + var3 * 0.042F;
      float var14 = var13 * 0.33F;
      float var15 = -0.46F + 0.35F * (float)var4;
      switch (var2) {
         case STREAKS:
            var13 *= 2.1F;
            var14 *= 0.38F;
            var15 = -1.05F + 0.1F * (float)var4;
            break;
         case GLINTS:
            var14 *= 0.65F;
            var15 = 0.18F + 0.3F * (float)var4;
            break;
         case FIREFLIES:
            var13 *= 1.35F;
            var14 *= 1.85F;
            var9 *= 0.92 + 0.08 * var4 * var4;
      }

      this.brjtvrylbdxaqmweoiq.set(var1).rotateZ(var15);
      this.bkhgcisxqxrzmqylhkz.set(var14 * 0.22F, var13, 0.0F);
      this.bzvtaqyakhsgvmiccvp.set(var14, -var13 * 0.65F, 0.0F);
      this.brzvamihqqgbddnzzvq.set(-var14 * 0.7F, -var13 * 0.82F, 0.0F);
      this.brjtvrylbdxaqmweoiq.transform(this.bkhgcisxqxrzmqylhkz).add(var6, var7, var8);
      this.brjtvrylbdxaqmweoiq.transform(this.bzvtaqyakhsgvmiccvp).add(var6, var7, var8);
      this.brjtvrylbdxaqmweoiq.transform(this.brzvamihqqgbddnzzvq).add(var6, var7, var8);
      int var16 = buuuwxrkhcvqfgqfdsm(var11, var2 == bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr.SHARDS ? 0 : (int)(var9 * 70.0));
      this.bbwlalmndcgdpadbwdu
         .bkctflqpmnptkckehdv(
            this.bkhgcisxqxrzmqylhkz.x,
            this.bkhgcisxqxrzmqylhkz.y,
            this.bkhgcisxqxrzmqylhkz.z,
            buuuwxrkhcvqfgqfdsm(var12, (int)(var9 * 235.0)),
            this.bzvtaqyakhsgvmiccvp.x,
            this.bzvtaqyakhsgvmiccvp.y,
            this.bzvtaqyakhsgvmiccvp.z,
            var16,
            this.brzvamihqqgbddnzzvq.x,
            this.brzvamihqqgbddnzzvq.y,
            this.brzvamihqqgbddnzzvq.z,
            var16
         );
   }

   private void bkctflqpmnptkckehdv(Quaternionfc var1, float var2, double var3, float var5, float var6, float var7, double var8, int var10, int var11) {
      float var12 = (float)Math.sin(var3 * 0.8);
      float var13 = 0.32F + var2 * 0.2F;
      float var14 = 0.02F + var2 * 0.006F;
      float var15 = 0.015F * var12;
      this.brjtvrylbdxaqmweoiq.set(var1).rotateZ(-1.05F + var12 * 0.1F);
      this.bkhgcisxqxrzmqylhkz.set(-var14 * 0.25F, var13 * 0.55F, 0.0F);
      this.bzvtaqyakhsgvmiccvp.set(var14 * 0.25F, var13 * 0.55F, 0.0F);
      this.bzuyxmepxvufmoburhs.set(var15 + var14, -var13 * 0.05F, 0.0F);
      this.brzvamihqqgbddnzzvq.set(var15 - var14, -var13 * 0.05F, 0.0F);
      this.bgqcsracnenqnqtqqsf.set(var15 * 1.6F - var14 * 0.08F, -var13 * 0.85F, 0.0F);
      Vector3f var16 = this.blxjnucusmptywyakji[5];
      var16.set(var15 * 1.6F + var14 * 0.08F, -var13 * 0.85F, 0.0F);

      for (Vector3f var20 : this.blxjnucusmptywyakji) {
         this.brjtvrylbdxaqmweoiq.transform(var20).add(var5, var6, var7);
      }

      int var21 = buuuwxrkhcvqfgqfdsm(var11, (int)(var8 * 245.0));
      int var22 = buuuwxrkhcvqfgqfdsm(var10, (int)(var8 * 135.0));
      int var23 = buuuwxrkhcvqfgqfdsm(var10, 0);
      this.bkctflqpmnptkckehdv(this.bkhgcisxqxrzmqylhkz, var21, this.bzvtaqyakhsgvmiccvp, var21, this.bzuyxmepxvufmoburhs, var22);
      this.bkctflqpmnptkckehdv(this.bkhgcisxqxrzmqylhkz, var21, this.bzuyxmepxvufmoburhs, var22, this.brzvamihqqgbddnzzvq, var22);
      this.bkctflqpmnptkckehdv(this.brzvamihqqgbddnzzvq, var22, this.bzuyxmepxvufmoburhs, var22, var16, var23);
      this.bkctflqpmnptkckehdv(this.brzvamihqqgbddnzzvq, var22, var16, var23, this.bgqcsracnenqnqtqqsf, var23);
   }

   private void benumylyzzmtucdkghr(
      Quaternionfc var1,
      bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var2,
      float var3,
      double var4,
      float var6,
      float var7,
      float var8,
      double var9,
      int var11,
      int var12
   ) {
      boolean var13 = var2 == bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr.FIREFLIES;
      float var14 = (float)Math.sin(var4 * 0.7);
      float var15 = var13 ? 0.14F + var3 * 0.07F : 0.19F + var3 * 0.1F;
      float var16 = var15 * (var13 ? 0.52F : 0.36F);
      this.brjtvrylbdxaqmweoiq.set(var1).rotateZ(var13 ? var14 * 0.55F : 0.22F + var14 * 0.3F);
      this.bkhgcisxqxrzmqylhkz.set(var15 * 0.05F, var15, 0.0F);
      this.bzvtaqyakhsgvmiccvp.set(var16, var15 * 0.04F, 0.0F);
      this.bzuyxmepxvufmoburhs.set(-var15 * 0.05F, -var15 * (var13 ? 0.65F : 0.9F), 0.0F);
      this.brzvamihqqgbddnzzvq.set(-var16 * (var13 ? 0.8F : 1.0F), -var15 * 0.04F, 0.0F);
      this.bgqcsracnenqnqtqqsf.set(var16 * 0.05F, var15 * 0.06F, 0.0F);

      for (Vector3f var20 : this.blxkqejiinreolpizaj) {
         this.brjtvrylbdxaqmweoiq.transform(var20).add(var6, var7, var8);
      }

      if (var13) {
         var9 *= 0.88 + 0.12 * var14 * var14;
      }

      int var21 = buuuwxrkhcvqfgqfdsm(var11, (int)(var9 * 75.0));
      int var22 = buuuwxrkhcvqfgqfdsm(var12, (int)(var9 * 250.0));
      this.bkctflqpmnptkckehdv(this.bkhgcisxqxrzmqylhkz, var21, this.bzvtaqyakhsgvmiccvp, var21, var22);
      this.bkctflqpmnptkckehdv(this.bzvtaqyakhsgvmiccvp, var21, this.bzuyxmepxvufmoburhs, var21, var22);
      this.bkctflqpmnptkckehdv(this.bzuyxmepxvufmoburhs, var21, this.brzvamihqqgbddnzzvq, var21, var22);
      this.bkctflqpmnptkckehdv(this.brzvamihqqgbddnzzvq, var21, this.bkhgcisxqxrzmqylhkz, var21, var22);
   }

   private void bkctflqpmnptkckehdv(Vector3f var1, int var2, Vector3f var3, int var4, Vector3f var5, int var6) {
      this.bbwlalmndcgdpadbwdu.bkctflqpmnptkckehdv(var1.x, var1.y, var1.z, var2, var3.x, var3.y, var3.z, var4, var5.x, var5.y, var5.z, var6);
   }

   private void bkctflqpmnptkckehdv(
      Quaternionfc var1, float var2, double var3, boolean var5, float var6, float var7, float var8, double var9, int var11, int var12
   ) {
      float var13 = var5 ? 0.23F + var2 * 0.12F : 0.095F + var2 * 0.06F;
      this.brjtvrylbdxaqmweoiq.set(var1).rotateZ(-0.2F + 0.35F * (float)Math.sin(var3 * 0.7));
      int var14 = buuuwxrkhcvqfgqfdsm(var11, (int)(var9 * 200.0));
      int var15 = buuuwxrkhcvqfgqfdsm(var12, (int)(var9 * 255.0));

      for (int var16 = 0; var16 < 2; var16++) {
         float var17 = var16 == 0 ? var13 : var13 * 0.72F;
         float var18 = var13 * 0.14F;
         this.bkhgcisxqxrzmqylhkz.set(var16 == 0 ? 0.0F : var17, var16 == 0 ? var17 : 0.0F, 0.0F);
         this.bzvtaqyakhsgvmiccvp.set(var16 == 0 ? var18 : 0.0F, var16 == 0 ? 0.0F : var18, 0.0F);
         this.bzuyxmepxvufmoburhs.set(var16 == 0 ? 0.0F : -var17, var16 == 0 ? -var17 : 0.0F, 0.0F);
         this.brzvamihqqgbddnzzvq.set(var16 == 0 ? -var18 : 0.0F, var16 == 0 ? 0.0F : -var18, 0.0F);

         for (int var19 = 0; var19 < 4; var19++) {
            this.brjtvrylbdxaqmweoiq.transform(this.blxkqejiinreolpizaj[var19]).add(var6, var7, var8);
         }

         this.bkctflqpmnptkckehdv(this.bkhgcisxqxrzmqylhkz, var14, this.bzvtaqyakhsgvmiccvp, var15, this.bzuyxmepxvufmoburhs, var14);
         this.bkctflqpmnptkckehdv(this.bkhgcisxqxrzmqylhkz, var14, this.bzuyxmepxvufmoburhs, var14, this.brzvamihqqgbddnzzvq, var15);
      }
   }

   private void bkctflqpmnptkckehdv(Quaternionfc var1, float var2, float var3, float var4, float var5, double var6, int var8, int var9) {
      float var10 = 0.055F + var2 * 0.045F;
      this.brjtvrylbdxaqmweoiq.set(var1);
      this.bkhgcisxqxrzmqylhkz.set(0.0F, var10, 0.0F);
      this.bzvtaqyakhsgvmiccvp.set(var10 * 0.6F, 0.0F, 0.0F);
      this.bzuyxmepxvufmoburhs.set(0.0F, -var10, 0.0F);
      this.brzvamihqqgbddnzzvq.set(-var10 * 0.6F, 0.0F, 0.0F);

      for (int var11 = 0; var11 < 4; var11++) {
         this.brjtvrylbdxaqmweoiq.transform(this.blxkqejiinreolpizaj[var11]).add(var3, var4, var5);
      }

      int var13 = buuuwxrkhcvqfgqfdsm(var8, (int)(var6 * 170.0));
      int var12 = buuuwxrkhcvqfgqfdsm(var9, (int)(var6 * 240.0));
      this.bkctflqpmnptkckehdv(this.bkhgcisxqxrzmqylhkz, var13, this.bzvtaqyakhsgvmiccvp, var12, this.bzuyxmepxvufmoburhs, var13);
      this.bkctflqpmnptkckehdv(this.bkhgcisxqxrzmqylhkz, var13, this.bzuyxmepxvufmoburhs, var13, this.brzvamihqqgbddnzzvq, var12);
   }

   private void benumylyzzmtucdkghr(Quaternionfc var1, float var2, double var3, float var5, float var6, float var7, double var8, int var10, int var11) {
      float var12 = 0.18F + var2 * 0.12F;
      float var13 = var12 * 0.12F;
      this.brjtvrylbdxaqmweoiq.set(var1).rotateZ((float)(var3 * 0.22));
      int var14 = buuuwxrkhcvqfgqfdsm(var10, (int)(var8 * 190.0));
      int var15 = buuuwxrkhcvqfgqfdsm(var11, (int)(var8 * 250.0));

      for (int var16 = 0; var16 < 6; var16++) {
         float var17 = bbpogialkbpousqvxhs[var16];
         float var18 = bbzeqzeyqnvcaurxnpk[var16];
         this.bkhgcisxqxrzmqylhkz.set(var17 * var12, var18 * var12, 0.0F);
         this.bzvtaqyakhsgvmiccvp.set(-var17 * var12 * 0.07F - var18 * var13, -var18 * var12 * 0.07F + var17 * var13, 0.0F);
         this.brzvamihqqgbddnzzvq.set(-var17 * var12 * 0.07F + var18 * var13, -var18 * var12 * 0.07F - var17 * var13, 0.0F);
         this.brjtvrylbdxaqmweoiq.transform(this.bkhgcisxqxrzmqylhkz).add(var5, var6, var7);
         this.brjtvrylbdxaqmweoiq.transform(this.bzvtaqyakhsgvmiccvp).add(var5, var6, var7);
         this.brjtvrylbdxaqmweoiq.transform(this.brzvamihqqgbddnzzvq).add(var5, var6, var7);
         this.bkctflqpmnptkckehdv(this.bkhgcisxqxrzmqylhkz, var14, this.bzvtaqyakhsgvmiccvp, var15, this.brzvamihqqgbddnzzvq, var15);
      }
   }

   private void bkctflqpmnptkckehdv(float var1, double var2, float var4, float var5, float var6, double var7, int var9, int var10) {
      float var11 = 0.2F + var1 * 0.16F;
      float var12 = var11 * 0.26F;
      this.brjtvrylbdxaqmweoiq.rotationXYZ(0.34F + 0.44F * (float)Math.sin(var2 * 0.54), (float)(var2 * 0.72), -0.42F + 0.24F * (float)Math.sin(var2 * 0.83));
      this.bkhgcisxqxrzmqylhkz.set(var12 * 0.23F, var11, 0.0F);
      this.bzvtaqyakhsgvmiccvp.set(var12, var11 * 0.07F, 0.0F);
      this.bzuyxmepxvufmoburhs.set(-var12 * 0.32F, -var11 * 0.74F, 0.0F);
      this.brzvamihqqgbddnzzvq.set(-var12 * 0.78F, -var11 * 0.14F, 0.0F);
      this.bgqcsracnenqnqtqqsf.set(var12 * 0.1F, var11 * 0.12F, var12 * 0.48F);

      for (Vector3f var16 : this.blxkqejiinreolpizaj) {
         this.brjtvrylbdxaqmweoiq.transform(var16).add(var4, var5, var6);
      }

      int var17 = buuuwxrkhcvqfgqfdsm(var9, 0);
      int var18 = buuuwxrkhcvqfgqfdsm(var9, (int)(var7 * 55.0));
      int var19 = buuuwxrkhcvqfgqfdsm(var10, (int)(var7 * 216.0));
      int var20 = buuuwxrkhcvqfgqfdsm(var9, (int)(var7 * 148.0));
      this.bkctflqpmnptkckehdv(this.bkhgcisxqxrzmqylhkz, var17, this.bzvtaqyakhsgvmiccvp, var18, var19);
      this.bkctflqpmnptkckehdv(this.bzvtaqyakhsgvmiccvp, var18, this.bzuyxmepxvufmoburhs, var17, var19);
      this.bkctflqpmnptkckehdv(this.bzuyxmepxvufmoburhs, var17, this.brzvamihqqgbddnzzvq, var18, var20);
      this.bkctflqpmnptkckehdv(this.brzvamihqqgbddnzzvq, var18, this.bkhgcisxqxrzmqylhkz, var17, var20);
   }

   private void bkctflqpmnptkckehdv(Vector3f var1, int var2, Vector3f var3, int var4, int var5) {
      this.bbwlalmndcgdpadbwdu
         .bkctflqpmnptkckehdv(
            var1.x,
            var1.y,
            var1.z,
            var2,
            var3.x,
            var3.y,
            var3.z,
            var4,
            this.bgqcsracnenqnqtqqsf.x,
            this.bgqcsracnenqnqtqqsf.y,
            this.bgqcsracnenqnqtqqsf.z,
            var5
         );
   }

   private static long batqmzqcbmuzfjtbnmu(long var0) {
      var0 = (var0 ^ var0 >>> 30) * -4658895280553007687L;
      var0 = (var0 ^ var0 >>> 27) * -7723592293110705685L;
      return var0 ^ var0 >>> 31;
   }

   private static double bhchzcpptyvoksmewkr(long var0, int var2) {
      return (var0 >>> var2 & 1023L) / 1024.0;
   }

   private static int buuuwxrkhcvqfgqfdsm(int var0, int var1) {
      return var0 & 16777215 | var1 << 24;
   }

   private static double bsyfbbcmziiejvzepzp(double var0) {
      return var0 * var0;
   }

   private static enum benumylyzzmtucdkghr {
      SHARDS,
      STREAKS,
      GLINTS,
      FIREFLIES,
      STARS,
      SNOW;

      static bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr bbqzlhkrjgxbleusvui(String var0) {
         if (var0 == null) {
            return STARS;
         } else {
            return switch (var0) {
               case "Shards" -> SHARDS;
               case "Streaks" -> STREAKS;
               case "Glints" -> GLINTS;
               case "Fireflies" -> FIREFLIES;
               case "Snow" -> SNOW;
               default -> STARS;
            };
         }
      }
   }

   private record bkctflqpmnptkckehdv(class_243 anchor, double order, double rank, double phase, double speed, float size, boolean shard) {
   }
}
