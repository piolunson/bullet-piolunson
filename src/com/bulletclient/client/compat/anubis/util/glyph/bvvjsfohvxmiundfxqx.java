package com.bulletclient.client.compat.anubis.util.glyph;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_3532;
import net.minecraft.class_9848;

@Environment(EnvType.CLIENT)
public final class bvvjsfohvxmiundfxqx {
   public static final String bisbpfdxdrglpisphhb = "Theme";
   public static final String bwgipgsmhjyxbnlvwpr = "Manual";
   private static final float boryjckmnutiduxsshi = 0.16666667F;
   private static final float bpvqbxvqyjjvqayxnpf = 0.6666667F;
   private static final float bjiusrowyutubdudfag = -0.09F;
   private int bfsfgajikhhacmgvxmm;
   private int bloailztspuwpddnuiv;
   private int brnuiexlpcraprpjfdv;
   private int btskbvnfdwqcqvxhwbc;
   private int bjjobcihmeyxgxiilnu;
   private int bmecgctfpmldgexfehb;
   private float bpeouueyossqmmlavys;
   private float bpfhwnxvntiwtqkaxou;
   private float bigaroznvyezcylbbuv;

   public bvvjsfohvxmiundfxqx benumylyzzmtucdkghr(String var1, int var2, int var3, int var4) {
      boolean var5 = "Manual".equals(var1);
      this.bfsfgajikhhacmgvxmm = class_9848.method_61334(var5 ? var3 : var2);
      this.bqyxddazzmwxujpdztu(this.bfsfgajikhhacmgvxmm);
      if (var5) {
         this.bloailztspuwpddnuiv = class_9848.method_61334(var4);
         this.btskbvnfdwqcqvxhwbc = bkctflqpmnptkckehdv(this.bfsfgajikhhacmgvxmm, this.bloailztspuwpddnuiv, 0.5F);
      } else {
         this.bloailztspuwpddnuiv = benumylyzzmtucdkghr(
            bkctflqpmnptkckehdv(this.bpeouueyossqmmlavys, 0.6666667F, 0.025F), this.bpfhwnxvntiwtqkaxou * 1.05F, this.bigaroznvyezcylbbuv * 0.66F
         );
         this.btskbvnfdwqcqvxhwbc = benumylyzzmtucdkghr(this.bpeouueyossqmmlavys + -0.09F, this.bpfhwnxvntiwtqkaxou * 0.9F, this.bigaroznvyezcylbbuv * 0.94F);
      }

      this.brnuiexlpcraprpjfdv = benumylyzzmtucdkghr(
         bkctflqpmnptkckehdv(this.bpeouueyossqmmlavys, 0.16666667F, 0.03F),
         this.bpfhwnxvntiwtqkaxou * 0.5F,
         this.bigaroznvyezcylbbuv + (1.0F - this.bigaroznvyezcylbbuv) * 0.85F
      );
      this.bjjobcihmeyxgxiilnu = benumylyzzmtucdkghr(
         bkctflqpmnptkckehdv(this.bpeouueyossqmmlavys, 0.16666667F, 0.02F), this.bpfhwnxvntiwtqkaxou * 0.34F, 0.5F + this.bigaroznvyezcylbbuv * 0.4F
      );
      this.bmecgctfpmldgexfehb = bkctflqpmnptkckehdv(this.brnuiexlpcraprpjfdv, -1, 0.6F);
      return this;
   }

   private void bqyxddazzmwxujpdztu(int var1) {
      int var2 = class_9848.method_61327(var1);
      int var3 = class_9848.method_61329(var1);
      int var4 = class_9848.method_61331(var1);
      int var5 = Math.max(var2, Math.max(var3, var4));
      int var6 = Math.min(var2, Math.min(var3, var4));
      float var7 = var5 - var6;
      this.bigaroznvyezcylbbuv = var5 / 255.0F;
      float var8 = this.bpfhwnxvntiwtqkaxou = var5 == 0 ? 0.0F : var7 / var5;
      this.bpeouueyossqmmlavys = var7 == 0.0F
         ? 0.0F
         : (
            var5 == var2
               ? class_3532.method_22450((var3 - var4) / var7 / 6.0F)
               : (var5 == var3 ? (2.0F + (var4 - var2) / var7) / 6.0F : (4.0F + (var2 - var3) / var7) / 6.0F)
         );
   }

   private static float bkctflqpmnptkckehdv(float var0, float var1, float var2) {
      float var3 = var1 - var0;
      float var4;
      return Math.abs(var4 = var3 - class_3532.method_15375(var3 + 0.5F)) <= var2 ? var1 : var0 + Math.copySign(var2, var4);
   }

   private static int benumylyzzmtucdkghr(float var0, float var1, float var2) {
      float var3 = class_3532.method_22450(var0);
      if (var3 >= 1.0F) {
         var3 = 0.0F;
      }

      return class_3532.method_60599(var3, class_3532.method_15363(var1, 0.0F, 1.0F), class_3532.method_15363(var2, 0.0F, 1.0F), 255);
   }

   public int primary() {
      return this.bfsfgajikhhacmgvxmm;
   }

   public int secondary() {
      return this.bloailztspuwpddnuiv;
   }

   public int highlight() {
      return this.brnuiexlpcraprpjfdv;
   }

   public int bvhjllzgioxfpsmuskk() {
      return this.btskbvnfdwqcqvxhwbc;
   }

   public int brbnsbyvapqtnkejmiz() {
      return this.bjjobcihmeyxgxiilnu;
   }

   public int bnrfgepuetatihovpgs() {
      return this.bmecgctfpmldgexfehb;
   }

   public static int bsxubcxqdnuuobulofm(int var0, float var1) {
      float var2 = var1 <= 0.0F ? 0.0F : Math.min(1.0F, var1);
      return (int)(var2 * 255.0F + 0.5F) << 24 | var0 & 16777215;
   }

   public static int bkctflqpmnptkckehdv(int var0, int var1, float var2) {
      return class_9848.method_61319(Math.max(0.0F, Math.min(1.0F, var2)), var0, var1);
   }

   public static int bgwhwihbukxgcmfkmlw(int var0, float var1) {
      return bkctflqpmnptkckehdv(class_9848.method_61334(var0), -1, var1);
   }
}
