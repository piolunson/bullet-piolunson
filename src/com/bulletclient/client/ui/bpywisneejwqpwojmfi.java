package com.bulletclient.client.ui;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public final class bpywisneejwqpwojmfi {
   private static final int bsyorcvbwfwxnsixoky = 64;
   private String text;
   private int bdkcyvtfndylczspiqg;
   private boolean buldgdkzimdpepwjkzx;

   public bpywisneejwqpwojmfi(double var1) {
      String var3 = BigDecimal.valueOf(var1).stripTrailingZeros().toPlainString();
      this.text = var3.length() <= 64 ? var3 : Double.toString(var1);
      this.bdkcyvtfndylczspiqg = this.text.length();
      this.buldgdkzimdpepwjkzx = true;
   }

   public String text() {
      return this.text;
   }

   public int cursor() {
      return this.bdkcyvtfndylczspiqg;
   }

   public boolean bvzigecywptlidcilsh() {
      return this.buldgdkzimdpepwjkzx;
   }

   public void bbuqktkclxagzmeyilg() {
      this.buldgdkzimdpepwjkzx = true;
      this.bdkcyvtfndylczspiqg = this.text.length();
   }

   public static String bkctflqpmnptkckehdv(double var0, int var2) {
      if (!Double.isFinite(var0)) {
         return "?";
      } else {
         BigDecimal var3 = BigDecimal.valueOf(var0).round(new MathContext(Math.max(1, var2), RoundingMode.HALF_UP)).stripTrailingZeros();
         if (var3.signum() == 0) {
            return "0";
         } else {
            String var4 = var3.toPlainString();
            int var5 = var3.precision() - var3.scale() - 1;
            String var6 = var3.movePointLeft(var5).stripTrailingZeros().toPlainString() + "e" + var5;
            return var4.length() <= var6.length() + 1 ? var4 : var6;
         }
      }
   }

   public Double biuazpecvoazcegdzjt() {
      if (!this.text.matches("[+-]?(?:[0-9]+(?:[.,][0-9]*)?|[.,][0-9]+)(?:[eE][+-]?[0-9]+)?")) {
         return null;
      } else {
         try {
            double var1 = Double.parseDouble(this.text.replace(',', '.'));
            return Double.isFinite(var1) ? var1 : null;
         } catch (NumberFormatException var3) {
            return null;
         }
      }
   }

   public boolean bjofgnzdvnlhkoztyzp(String var1) {
      String var2 = var1.strip();
      if (!var2.isEmpty() && var2.matches("[0-9eE+.,-]+")) {
         String var3 = this.buldgdkzimdpepwjkzx ? "" : this.text;
         int var4 = this.buldgdkzimdpepwjkzx ? 0 : this.bdkcyvtfndylczspiqg;
         if (var3.length() + var2.length() > 64) {
            return false;
         } else {
            this.text = var3.substring(0, var4) + var2 + var3.substring(var4);
            this.bdkcyvtfndylczspiqg = var4 + var2.length();
            this.buldgdkzimdpepwjkzx = false;
            return true;
         }
      } else {
         return false;
      }
   }

   public void bldegecbxudljpwtbpk() {
      if (this.buldgdkzimdpepwjkzx) {
         this.bmcxqlehqoxdjtbqqxo();
      } else {
         if (this.bdkcyvtfndylczspiqg > 0) {
            this.text = this.text.substring(0, this.bdkcyvtfndylczspiqg - 1) + this.text.substring(this.bdkcyvtfndylczspiqg);
            this.bdkcyvtfndylczspiqg--;
         }
      }
   }

   public void bgsofdcdvofzapskpmt() {
      if (this.buldgdkzimdpepwjkzx) {
         this.bmcxqlehqoxdjtbqqxo();
      } else {
         if (this.bdkcyvtfndylczspiqg < this.text.length()) {
            this.text = this.text.substring(0, this.bdkcyvtfndylczspiqg) + this.text.substring(this.bdkcyvtfndylczspiqg + 1);
         }
      }
   }

   private void bmcxqlehqoxdjtbqqxo() {
      this.text = "";
      this.bdkcyvtfndylczspiqg = 0;
      this.buldgdkzimdpepwjkzx = false;
   }

   public void bqqskccpiuephvreadb() {
      this.bdkcyvtfndylczspiqg = this.buldgdkzimdpepwjkzx ? 0 : Math.max(0, this.bdkcyvtfndylczspiqg - 1);
      this.buldgdkzimdpepwjkzx = false;
   }

   public void bbucintuejatbvjnwyp() {
      this.bdkcyvtfndylczspiqg = this.buldgdkzimdpepwjkzx ? this.text.length() : Math.min(this.text.length(), this.bdkcyvtfndylczspiqg + 1);
      this.buldgdkzimdpepwjkzx = false;
   }

   public void bixovsmsgggwrlpvlrt() {
      this.bdkcyvtfndylczspiqg = 0;
      this.buldgdkzimdpepwjkzx = false;
   }

   public void bgouqhcggbvykbsyhaa() {
      this.bdkcyvtfndylczspiqg = this.text.length();
      this.buldgdkzimdpepwjkzx = false;
   }
}
