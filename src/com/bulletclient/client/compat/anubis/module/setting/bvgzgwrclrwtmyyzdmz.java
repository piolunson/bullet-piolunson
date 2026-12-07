package com.bulletclient.client.compat.anubis.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.math.BigDecimal;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bvgzgwrclrwtmyyzdmz extends bssjifcbliuubueddkh {
   private static final int bwkycvbafsjsfltnjea = 4;
   private static final double[] bohdomgrrhbewwdxxci = new double[]{1.0, 10.0, 100.0, 1000.0, 10000.0};
   private static final String[] bhywlswxhlajfsdmnut = new String[]{"%.0f", "%.1f", "%.2f", "%.3f", "%.4f"};
   private final float[] btsykialzlhnjgbcjmc;
   private final float bhqwpopdzaynuxqynzm;
   private final float bklvjtsvlvrenspwidv;
   private float bampzytkdsuyeavbdpd;
   private int blpgwtptanadzybxtla;
   private double bxdpcuxbtipsfkbycjr;
   private double bagtqlwbingacigojai;

   public bvgzgwrclrwtmyyzdmz(String var1, float var2, float var3, float var4) {
      super(var1);
      this.btsykialzlhnjgbcjmc = new float[]{var2};
      this.bhqwpopdzaynuxqynzm = var3;
      this.bklvjtsvlvrenspwidv = var4;
   }

   public bvgzgwrclrwtmyyzdmz bvgzgwrclrwtmyyzdmz(float var1) {
      if (var1 >= 0.0F && !Float.isInfinite(var1)) {
         this.bampzytkdsuyeavbdpd = var1;
         this.blpgwtptanadzybxtla = var1 > 0.0F ? Math.max(btewvctgzwuxdhjclwb(var1), btewvctgzwuxdhjclwb(this.bhqwpopdzaynuxqynzm)) : 0;
         this.bxdpcuxbtipsfkbycjr = this.bssjifcbliuubueddkh((double)this.bhqwpopdzaynuxqynzm);
         double var2 = this.bssjifcbliuubueddkh((double)var1);
         this.bagtqlwbingacigojai = var2 > 0.0 ? var2 : var1;
         this.bssjifcbliuubueddkh(this.btsykialzlhnjgbcjmc[0]);
         return this;
      } else {
         throw new IllegalArgumentException("Invalid step " + var1 + " for setting '" + this.bjzqsejjujtkgvjsxha() + "'");
      }
   }

   public float bpgdndbyyponrgxylnc() {
      return this.bampzytkdsuyeavbdpd;
   }

   public float bxnuxyapljbjsoudumb() {
      return this.btsykialzlhnjgbcjmc[0];
   }

   public int bgchnprwtirmjdwzuhn() {
      return Math.round(this.btsykialzlhnjgbcjmc[0]);
   }

   public void bssjifcbliuubueddkh(float var1) {
      float var2 = this.bhchzcpptyvoksmewkr(var1);
      if (this.btsykialzlhnjgbcjmc[0] != var2) {
         this.btsykialzlhnjgbcjmc[0] = var2;
         this.balanpoilkqqzfqcwkg();
      }
   }

   public float bhchzcpptyvoksmewkr(float var1) {
      float var2 = this.btktsyzjpevueiiqpxe(var1);
      if (this.bampzytkdsuyeavbdpd <= 0.0F) {
         return var2;
      } else {
         long var3 = Math.round((var2 - this.bxdpcuxbtipsfkbycjr) / this.bagtqlwbingacigojai + 1.0E-9);
         float var5 = this.bygcbzhhqfasvdhrspw(var3);
         if (var5 > this.bklvjtsvlvrenspwidv) {
            var5 = this.bygcbzhhqfasvdhrspw(var3 - 1L);
         }

         return Math.max(this.bhqwpopdzaynuxqynzm, Math.min(this.bklvjtsvlvrenspwidv, var5));
      }
   }

   public int bwssdshpmgxymetfwqn() {
      if (this.bampzytkdsuyeavbdpd > 0.0F) {
         return this.blpgwtptanadzybxtla;
      } else {
         float var1 = this.bklvjtsvlvrenspwidv - this.bhqwpopdzaynuxqynzm;
         if (this.bhqwpopdzaynuxqynzm == Math.rint(this.bhqwpopdzaynuxqynzm)
            && this.bklvjtsvlvrenspwidv == Math.rint(this.bklvjtsvlvrenspwidv)
            && var1 >= 20.0F) {
            return 0;
         } else {
            return var1 <= 2.0F ? 2 : 1;
         }
      }
   }

   public String bplqzitsvjxtbyiqjgk() {
      int var1 = this.bwssdshpmgxymetfwqn();
      return var1 == 0
         ? Integer.toString(Math.round(this.btsykialzlhnjgbcjmc[0]))
         : String.format(Locale.ROOT, bhywlswxhlajfsdmnut[var1], this.btsykialzlhnjgbcjmc[0]);
   }

   public float[] bcvjlemkkbiiycfguep() {
      return this.btsykialzlhnjgbcjmc;
   }

   public float bmvcicxvrzrtqyzcpvy() {
      return this.bhqwpopdzaynuxqynzm;
   }

   public float bfrjxfpdxdlqrpnzfum() {
      return this.bklvjtsvlvrenspwidv;
   }

   private float btktsyzjpevueiiqpxe(float var1) {
      if (Float.isNaN(var1)) {
         return this.btsykialzlhnjgbcjmc[0];
      } else if (var1 < this.bhqwpopdzaynuxqynzm) {
         return this.bhqwpopdzaynuxqynzm;
      } else {
         return var1 > this.bklvjtsvlvrenspwidv ? this.bklvjtsvlvrenspwidv : var1;
      }
   }

   private float bygcbzhhqfasvdhrspw(long var1) {
      return (float)this.bssjifcbliuubueddkh(this.bxdpcuxbtipsfkbycjr + var1 * this.bagtqlwbingacigojai);
   }

   private double bssjifcbliuubueddkh(double var1) {
      double var3 = bohdomgrrhbewwdxxci[this.blpgwtptanadzybxtla];
      return Math.round(var1 * var3) / var3;
   }

   private static int btewvctgzwuxdhjclwb(float var0) {
      if (!Float.isFinite(var0)) {
         return 0;
      } else {
         int var1 = new BigDecimal(Float.toString(var0)).stripTrailingZeros().scale();
         return Math.max(0, Math.min(4, var1));
      }
   }

   @Override
   public JsonElement bzolbsywmzgaajpixvz() {
      return new JsonPrimitive(this.btsykialzlhnjgbcjmc[0]);
   }

   @Override
   protected void bkctflqpmnptkckehdv(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         try {
            this.btsykialzlhnjgbcjmc[0] = this.bhchzcpptyvoksmewkr(var1.getAsFloat());
         } catch (RuntimeException var3) {
         }
      }
   }
}
