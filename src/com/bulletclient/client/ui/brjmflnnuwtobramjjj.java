package com.bulletclient.client.ui;

import java.util.Objects;
import java.util.function.LongSupplier;

public final class brjmflnnuwtobramjjj {
   private final long baapgzjgecefihicmeq;
   private final long beebqvxplrcyzoenmfa;
   private final LongSupplier bumbsvgdqlwtqsqvxzc;
   private boolean bszgmimfshfugxrildm;
   private boolean blkjnewqpwkquadleep;
   private double bqncnlzurlvgawesqbj;
   private double bqfpocjynibsufghdwy;
   private long bpvwvzatvtiviamcpkr;
   private long btkfhjtuspynngnetmw;

   public brjmflnnuwtobramjjj(int var1, int var2) {
      this(var1, var2, System::nanoTime);
   }

   public brjmflnnuwtobramjjj(int var1, int var2, LongSupplier var3) {
      if (var1 >= 0 && var2 >= 0) {
         this.baapgzjgecefihicmeq = var1 * 1000000L;
         this.beebqvxplrcyzoenmfa = var2 * 1000000L;
         this.bumbsvgdqlwtqsqvxzc = (LongSupplier)Objects.requireNonNull(var3, "nanoClock");
      } else {
         throw new IllegalArgumentException("Menu durations cannot be negative");
      }
   }

   public boolean bvupntqbdptekuledig() {
      if (this.bszgmimfshfugxrildm && !this.blkjnewqpwkquadleep) {
         return false;
      } else {
         long var1 = this.bumbsvgdqlwtqsqvxzc.getAsLong();
         double var3 = this.bcelhfldkdfsqcoxrsm(var1);
         this.bszgmimfshfugxrildm = true;
         this.blkjnewqpwkquadleep = false;
         this.bkctflqpmnptkckehdv(var3, 1.0, var1, this.baapgzjgecefihicmeq);
         return true;
      }
   }

   public boolean bqyxddazzmwxujpdztu(boolean var1) {
      if (this.blkjnewqpwkquadleep) {
         if (!var1) {
            this.bgcpxtaubauanwmoqje();
         }

         return false;
      } else {
         long var2 = this.bumbsvgdqlwtqsqvxzc.getAsLong();
         double var4 = this.bcelhfldkdfsqcoxrsm(var2);
         this.bszgmimfshfugxrildm = true;
         this.blkjnewqpwkquadleep = true;
         this.bkctflqpmnptkckehdv(var4, 0.0, var2, var1 ? this.beebqvxplrcyzoenmfa : 0L);
         return true;
      }
   }

   public float bcifyccxyqvmcodcekh(boolean var1) {
      if (!var1) {
         this.bgcpxtaubauanwmoqje();
      }

      return (float)this.bcelhfldkdfsqcoxrsm(this.bumbsvgdqlwtqsqvxzc.getAsLong());
   }

   public boolean bzjbqcvlzpxpnzczrwy() {
      return this.blkjnewqpwkquadleep;
   }

   public boolean bdluwaykotlusfilabl(boolean var1) {
      if (!var1) {
         this.bgcpxtaubauanwmoqje();
      }

      return this.blkjnewqpwkquadleep
         && (this.btkfhjtuspynngnetmw == 0L || this.bumbsvgdqlwtqsqvxzc.getAsLong() - this.bpvwvzatvtiviamcpkr >= this.btkfhjtuspynngnetmw);
   }

   private void bkctflqpmnptkckehdv(double var1, double var3, long var5, long var7) {
      this.bqncnlzurlvgawesqbj = var1;
      this.bqfpocjynibsufghdwy = var3;
      this.bpvwvzatvtiviamcpkr = var5;
      this.btkfhjtuspynngnetmw = Math.round(var7 * Math.abs(var3 - var1));
      if (this.btkfhjtuspynngnetmw == 0L) {
         this.bgcpxtaubauanwmoqje();
      }
   }

   private void bgcpxtaubauanwmoqje() {
      this.bqncnlzurlvgawesqbj = this.bqfpocjynibsufghdwy;
      this.btkfhjtuspynngnetmw = 0L;
   }

   private double bcelhfldkdfsqcoxrsm(long var1) {
      if (this.btkfhjtuspynngnetmw == 0L) {
         return this.bqfpocjynibsufghdwy;
      } else {
         long var3 = var1 - this.bpvwvzatvtiviamcpkr;
         if (var3 <= 0L) {
            return this.bqncnlzurlvgawesqbj;
         } else if (var3 >= this.btkfhjtuspynngnetmw) {
            return this.bqfpocjynibsufghdwy;
         } else {
            double var5 = 1.0 - (double)var3 / this.btkfhjtuspynngnetmw;
            double var7 = 1.0 - var5 * var5 * var5;
            return Math.max(0.0, Math.min(1.0, this.bqncnlzurlvgawesqbj + (this.bqfpocjynibsufghdwy - this.bqncnlzurlvgawesqbj) * var7));
         }
      }
   }
}
