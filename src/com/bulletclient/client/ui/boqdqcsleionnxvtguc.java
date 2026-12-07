package com.bulletclient.client.ui;

import com.bulletclient.client.util.bhvesgebhwtjecmylww;

public final class boqdqcsleionnxvtguc {
   private float bupndketfncanvxyhvl;
   private float bigaroznvyezcylbbuv;
   private float bbrcydqsibxmjfptucb;
   private long bvsgcrkzdiuulsikgqe;

   public boqdqcsleionnxvtguc(float var1) {
      this.bupndketfncanvxyhvl = this.bigaroznvyezcylbbuv = this.bbrcydqsibxmjfptucb = var1;
   }

   public void bhlnjkjecynkkuuajfo(float var1) {
      this.bupndketfncanvxyhvl = this.bigaroznvyezcylbbuv = this.bbrcydqsibxmjfptucb = var1;
      this.bvsgcrkzdiuulsikgqe = 0L;
   }

   public float bkctflqpmnptkckehdv(float var1, long var2, boolean var4) {
      if (bxlrbwggitbjmynjyzm.bpjeeevzcgritffingy() && var2 > 0L) {
         long var5 = System.nanoTime();
         if (var1 != this.bbrcydqsibxmjfptucb) {
            this.bupndketfncanvxyhvl = this.bigaroznvyezcylbbuv;
            this.bbrcydqsibxmjfptucb = var1;
            this.bvsgcrkzdiuulsikgqe = var5;
         }

         this.bkctflqpmnptkckehdv(var5, var2, var4);
         return this.bigaroznvyezcylbbuv;
      } else {
         this.bhlnjkjecynkkuuajfo(var1);
         return this.bigaroznvyezcylbbuv;
      }
   }

   private void bkctflqpmnptkckehdv(long var1, long var3, boolean var5) {
      if (this.bvsgcrkzdiuulsikgqe != 0L) {
         double var6 = Math.clamp((var1 - this.bvsgcrkzdiuulsikgqe) / (var3 * 1000000.0), 0.0, 1.0);
         if (var6 >= 1.0) {
            this.bhlnjkjecynkkuuajfo(this.bbrcydqsibxmjfptucb);
         } else {
            double var8 = var5 ? bhvesgebhwtjecmylww.bvgzgwrclrwtmyyzdmz(var6, 0.42, 0.0, 0.58, 1.0) : bqyxddazzmwxujpdztu.bsnsgoscledcgljnroo((float)var6);
            this.bigaroznvyezcylbbuv = (float)(this.bupndketfncanvxyhvl + (this.bbrcydqsibxmjfptucb - this.bupndketfncanvxyhvl) * var8);
         }
      }
   }
}
