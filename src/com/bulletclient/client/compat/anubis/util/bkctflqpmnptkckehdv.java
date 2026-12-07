package com.bulletclient.client.compat.anubis.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2804;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_3562;
import net.minecraft.class_4076;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv {
   public static final int bbcjzsqvhmuwyulqhpe = 1;
   public static final int behrvpkqizzhuviibro = 2;
   public static final int bhajhbzmofsbqgyuiwa = 4;
   public static final int bkggsyzgtnxuniwygyt = 5;
   private static final class_2350[] broqeaxsdxcpqkhryiv = class_2350.values();

   private bkctflqpmnptkckehdv() {
   }

   public static void bkctflqpmnptkckehdv(
      class_638 var0, class_2818 var1, com.bulletclient.client.compat.anubis.util.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var2
   ) {
      class_2826[] var3 = var1.method_12006();
      int var4 = var1.method_32891();
      class_1923 var5 = var1.method_12004();
      class_2339 var6 = new class_2339();

      for (int var7 = 0; var7 < var3.length; var7++) {
         class_2826 var8 = var3[var7];
         if (var8 != null
            && !var8.method_38292()
            && var8.method_12265().method_19526(com.bulletclient.client.compat.anubis.util.bkctflqpmnptkckehdv::brtrqdjaojhkiehriqq)) {
            int var9 = (var4 + var7) * 16;

            for (int var10 = 0; var10 < 16; var10++) {
               for (int var11 = 0; var11 < 16; var11++) {
                  for (int var12 = 0; var12 < 16; var12++) {
                     if (var8.method_12254(var12, var10, var11).method_26213() <= 0) {
                        var6.method_10103(var5.method_8326() + var12, var9 + var10, var5.method_8328() + var11);
                        int var13 = var0.method_8314(class_1944.field_9282, var6);
                        if (bxxahpbipmllcftmlok(var13) && bfxqezogxjgsojjjzvw(var0, var6) && bkctflqpmnptkckehdv(var0, var6, var13)) {
                           var2.accept(var6.method_10063(), var13);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static void benumylyzzmtucdkghr(
      class_638 var0, class_2818 var1, com.bulletclient.client.compat.anubis.util.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var2
   ) {
      class_2826[] var3 = var1.method_12006();
      int var4 = var1.method_32891();
      class_1923 var5 = var1.method_12004();
      com.bulletclient.client.compat.anubis.util.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var6 = new com.bulletclient.client.compat.anubis.util.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
         var0, btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var5), btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var5), var4, var3.length
      );
      class_2339 var7 = new class_2339();

      for (int var8 = 0; var8 < var3.length; var8++) {
         class_2826 var9 = var3[var8];
         if (var9 != null
            && !var9.method_38292()
            && !var6.bcudvbdttacvnqiwvuu(var8)
            && var9.method_12265().method_19526(com.bulletclient.client.compat.anubis.util.bkctflqpmnptkckehdv::brtrqdjaojhkiehriqq)) {
            int var10 = (var4 + var8) * 16;

            for (int var11 = 0; var11 < 16; var11++) {
               for (int var12 = 0; var12 < 16; var12++) {
                  for (int var13 = 0; var13 < 16; var13++) {
                     class_2680 var15 = var9.method_12254(var13, var11, var12);
                     if (var15.method_26213() <= 0) {
                        int var16 = var5.method_8326() + var13;
                        int var17 = var10 + var11;
                        int var18 = var5.method_8328() + var12;
                        int var19 = var6.bsxubcxqdnuuobulofm(var16, var17, var18);
                        int var20 = var6.bgwhwihbukxgcmfkmlw(var16, var17, var18);
                        int var14;
                        if (var19 == 0) {
                           if (var20 != 4 && var20 != 3 || !bqvfnbleutdmpguxhqn(var15)) {
                              continue;
                           }

                           var7.method_10103(var16, var17, var18);
                           if (!bfxqezogxjgsojjjzvw(var0, var7) || !bkctflqpmnptkckehdv(var0, var6, var7, var20)) {
                              continue;
                           }

                           var14 = var20 == 4 ? 5 : 4;
                        } else {
                           if (!bxxahpbipmllcftmlok(var19) || var20 >= var19) {
                              continue;
                           }

                           var7.method_10103(var16, var17, var18);
                           if (!bfxqezogxjgsojjjzvw(var0, var7) || var19 == 4 && bkctflqpmnptkckehdv(var0, var6, var7)) {
                              continue;
                           }

                           var14 = var19;
                        }

                        var2.accept(var7.method_10063(), var14);
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(
      class_638 var0, com.bulletclient.client.compat.anubis.util.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var1, class_2338 var2, int var3
   ) {
      class_2339 var4 = new class_2339();

      for (class_2350 var8 : broqeaxsdxcpqkhryiv) {
         var4.method_25505(var2, var8);
         if (var1.bsxubcxqdnuuobulofm(var4.method_10263(), var4.method_10264(), var4.method_10260()) == var3 && bqvfnbleutdmpguxhqn(var0.method_8320(var4))) {
            return true;
         }
      }

      return false;
   }

   private static boolean bkctflqpmnptkckehdv(
      class_638 var0, com.bulletclient.client.compat.anubis.util.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var1, class_2338 var2
   ) {
      class_2339 var3 = new class_2339();

      for (class_2350 var7 : broqeaxsdxcpqkhryiv) {
         var3.method_25505(var2, var7);
         class_2680 var8;
         if (var1.bsxubcxqdnuuobulofm(var3.method_10263(), var3.method_10264(), var3.method_10260()) == 0
            && bqvfnbleutdmpguxhqn(var8 = var0.method_8320(var3))
            && !var8.method_27852(class_2246.field_10243)) {
            return true;
         }
      }

      return false;
   }

   private static boolean bqvfnbleutdmpguxhqn(class_2680 var0) {
      return var0.method_26215() || var0.method_27852(class_2246.field_27161) || var0.method_27852(class_2246.field_10382);
   }

   public static boolean bxxahpbipmllcftmlok(int var0) {
      return var0 == 1 || var0 == 2 || var0 == 4 || var0 == 5;
   }

   public static boolean bfxqezogxjgsojjjzvw(class_638 var0, class_2338 var1) {
      for (class_2350 var5 : broqeaxsdxcpqkhryiv) {
         if (brtrqdjaojhkiehriqq(var0.method_8320(var1.method_10093(var5)))) {
            return true;
         }
      }

      return false;
   }

   public static boolean brtrqdjaojhkiehriqq(class_2680 var0) {
      return var0.method_27852(class_2246.field_27159) || var0.method_27852(class_2246.field_27160);
   }

   private static boolean bkctflqpmnptkckehdv(class_638 var0, class_2338 var1, int var2) {
      for (class_2350 var6 : broqeaxsdxcpqkhryiv) {
         if (var0.method_8314(class_1944.field_9282, var1.method_10093(var6)) >= var2) {
            return false;
         }
      }

      return true;
   }

   @FunctionalInterface
   @Environment(EnvType.CLIENT)
   public interface benumylyzzmtucdkghr {
      void accept(long var1, int var3);
   }

   @Environment(EnvType.CLIENT)
   private static final class bkctflqpmnptkckehdv {
      private final class_3562 bxfbzegbsucgsacjmbl;
      private final int bmyoqgfpuzdogcubizh;
      private final int bmdubaclbjetkynvpjw;
      private final int bmnlazfyiniofvblrgj;
      private final int blgxolzxbjjrlkdetxm;
      private final class_2804[] bqxedammwhjmhbpqkrm;
      private final boolean[] brpsijsrypgbhmxlzxa;

      private bkctflqpmnptkckehdv(class_638 var1, int var2, int var3, int var4, int var5) {
         this.bxfbzegbsucgsacjmbl = var1.method_22336().method_15562(class_1944.field_9282);
         this.bmyoqgfpuzdogcubizh = var2;
         this.bmdubaclbjetkynvpjw = var3;
         this.bmnlazfyiniofvblrgj = var4 - 1;
         this.blgxolzxbjjrlkdetxm = var5 + 2;
         this.bqxedammwhjmhbpqkrm = new class_2804[9 * this.blgxolzxbjjrlkdetxm];
         this.brpsijsrypgbhmxlzxa = new boolean[this.bqxedammwhjmhbpqkrm.length];
      }

      private class_2804 bvvjsfohvxmiundfxqx(int var1, int var2, int var3) {
         int var4 = ((var1 + 1) * 3 + var2 + 1) * this.blgxolzxbjjrlkdetxm + var3;
         if (!this.brpsijsrypgbhmxlzxa[var4]) {
            this.brpsijsrypgbhmxlzxa[var4] = true;
            class_2804 var5 = this.bxfbzegbsucgsacjmbl
               .method_15544(class_4076.method_18676(this.bmyoqgfpuzdogcubizh + var1, this.bmnlazfyiniofvblrgj + var3, this.bmdubaclbjetkynvpjw + var2));
            this.bqxedammwhjmhbpqkrm[var4] = var5 != null && !var5.method_12146() ? var5 : null;
         }

         return this.bqxedammwhjmhbpqkrm[var4];
      }

      int bsxubcxqdnuuobulofm(int var1, int var2, int var3) {
         int var4 = (var1 >> 4) - this.bmyoqgfpuzdogcubizh;
         int var5 = (var3 >> 4) - this.bmdubaclbjetkynvpjw;
         int var6 = (var2 >> 4) - this.bmnlazfyiniofvblrgj;
         if (var4 >= -1 && var4 <= 1 && var5 >= -1 && var5 <= 1 && var6 >= 0 && var6 < this.blgxolzxbjjrlkdetxm) {
            class_2804 var7 = this.bvvjsfohvxmiundfxqx(var4, var5, var6);
            return var7 == null ? 0 : var7.method_12139(var1 & 15, var2 & 15, var3 & 15);
         } else {
            return 0;
         }
      }

      int bgwhwihbukxgcmfkmlw(int var1, int var2, int var3) {
         int var4 = this.bsxubcxqdnuuobulofm(var1 + 1, var2, var3);
         var4 = Math.max(var4, this.bsxubcxqdnuuobulofm(var1 - 1, var2, var3));
         var4 = Math.max(var4, this.bsxubcxqdnuuobulofm(var1, var2 + 1, var3));
         var4 = Math.max(var4, this.bsxubcxqdnuuobulofm(var1, var2 - 1, var3));
         var4 = Math.max(var4, this.bsxubcxqdnuuobulofm(var1, var2, var3 + 1));
         return Math.max(var4, this.bsxubcxqdnuuobulofm(var1, var2, var3 - 1));
      }

      boolean bcudvbdttacvnqiwvuu(int var1) {
         int var2 = var1 + 1;
         return this.bvvjsfohvxmiundfxqx(0, 0, var2) == null
            && this.bvvjsfohvxmiundfxqx(0, 0, var2 - 1) == null
            && this.bvvjsfohvxmiundfxqx(0, 0, var2 + 1) == null
            && this.bvvjsfohvxmiundfxqx(-1, 0, var2) == null
            && this.bvvjsfohvxmiundfxqx(1, 0, var2) == null
            && this.bvvjsfohvxmiundfxqx(0, -1, var2) == null
            && this.bvvjsfohvxmiundfxqx(0, 1, var2) == null;
      }
   }
}
