package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_638;

public final class bbmcqzmcnkdjquxjuuo {
   private final bbmcqzmcnkdjquxjuuo.bkctflqpmnptkckehdv bnsmheulrcrgnrlgezq;
   private class_2338 bpxkycluxyoghdywxut;
   private List<class_2338> btnyrwsnwsiltumeepl = List.of();
   private int beiyondqdjasoludmwz;
   private int sourceIndex;
   private int bkplahpszubuhhtvbpq;
   private long bxzjtoazopcbxnqchpt;
   private boolean bfnvdkjkcxmpdclwghb;

   public bbmcqzmcnkdjquxjuuo(bbmcqzmcnkdjquxjuuo.bkctflqpmnptkckehdv var1) {
      this.bnsmheulrcrgnrlgezq = var1;
   }

   public class_2338 bhiiufubnaisfirnsyq() {
      return this.bpxkycluxyoghdywxut;
   }

   public boolean bgreeboyfxwzbvmvnck() {
      return this.bfnvdkjkcxmpdclwghb;
   }

   public void bnwxdhieebmjcbqlteb() {
      if (!this.bfnvdkjkcxmpdclwghb) {
         this.sourceIndex = 0;
         this.bxzjtoazopcbxnqchpt = System.nanoTime();
      }
   }

   public class_2338 bgjrdqytnzmqvctmqjs() {
      return this.sourceIndex == 1 && !this.bfnvdkjkcxmpdclwghb ? this.bpxkycluxyoghdywxut.method_10069(1, 0, 1) : this.bpxkycluxyoghdywxut;
   }

   public boolean bpywisneejwqpwojmfi(class_2338 var1) {
      return this.bpxkycluxyoghdywxut != null
         && var1.method_10264() >= this.bpxkycluxyoghdywxut.method_10264() - 1
         && var1.method_10264() <= this.bpxkycluxyoghdywxut.method_10264() + 1
         && var1.method_10263() >= this.bpxkycluxyoghdywxut.method_10263() - 1
         && var1.method_10263() <= this.bpxkycluxyoghdywxut.method_10263() + 2
         && var1.method_10260() >= this.bpxkycluxyoghdywxut.method_10260() - 1
         && var1.method_10260() <= this.bpxkycluxyoghdywxut.method_10260() + 2;
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bxperqmxpuazxoqwocj() {
      class_638 var1 = class_310.method_1551().field_1687;
      if (this.bpxkycluxyoghdywxut == null) {
         this.bpxkycluxyoghdywxut = this.bnsmheulrcrgnrlgezq.brbgbtrqazsyjkmkcwg();
         if (this.bpxkycluxyoghdywxut == null) {
            return failed("No clear, flat site outside the build for a two-by-two refill basin");
         }

         ArrayList var2 = new ArrayList();

         for (int var3 = 0; var3 < 2; var3++) {
            for (int var4 = 0; var4 < 2; var4++) {
               var2.add(this.bpxkycluxyoghdywxut.method_10069(var3, -1, var4));
            }
         }

         for (int var8 = 0; var8 < 2; var8++) {
            var2.add(this.bpxkycluxyoghdywxut.method_10069(-1, 0, var8));
            var2.add(this.bpxkycluxyoghdywxut.method_10069(2, 0, var8));
            var2.add(this.bpxkycluxyoghdywxut.method_10069(var8, 0, -1));
            var2.add(this.bpxkycluxyoghdywxut.method_10069(var8, 0, 2));
         }

         this.btnyrwsnwsiltumeepl = List.copyOf(var2);
      }

      while (this.beiyondqdjasoludmwz < this.btnyrwsnwsiltumeepl.size()) {
         class_2338 var5 = (class_2338)this.btnyrwsnwsiltumeepl.get(this.beiyondqdjasoludmwz);
         if (var1.method_8320(var5).method_26206(var1, var5, class_2350.field_11036)) {
            this.beiyondqdjasoludmwz++;
         } else {
            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var9 = this.bnsmheulrcrgnrlgezq
               .bkctflqpmnptkckehdv(var5, this.bnsmheulrcrgnrlgezq.bhmnywfvieyhrsboasr(), true);
            if (var9.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
               return var9;
            }

            this.beiyondqdjasoludmwz++;
         }
      }

      if (this.sourceIndex < 2) {
         class_2338 var7 = this.sourceIndex == 0 ? this.bpxkycluxyoghdywxut : this.bpxkycluxyoghdywxut.method_10069(1, 0, 1);
         bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var11 = this.bnsmheulrcrgnrlgezq.bicmvmimifigihhqnyk().bkctflqpmnptkckehdv(var7, false, false);
         if (var11.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
            this.sourceIndex++;
            this.bxzjtoazopcbxnqchpt = System.nanoTime();
            return waitFor("Preparing the refill basin sources");
         } else {
            return var11;
         }
      } else {
         for (int var6 = 0; var6 < 2; var6++) {
            for (int var10 = 0; var10 < 2; var10++) {
               if (!bmsiagvvqmtpsklemjm.bqvdvpmbaqjnapcphxm(var1.method_8320(this.bpxkycluxyoghdywxut.method_10069(var6, 0, var10)))) {
                  if (System.nanoTime() - this.bxzjtoazopcbxnqchpt > 10000000000L) {
                     return failed("The refill basin did not form four source blocks in this world");
                  }

                  return waitFor("Waiting for the refill basin to regenerate");
               }
            }
         }

         this.bfnvdkjkcxmpdclwghb = true;
         return done();
      }
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx beekhxpdabmjvrkojrx() {
      if (!this.bfnvdkjkcxmpdclwghb) {
         return this.bxperqmxpuazxoqwocj();
      } else {
         return this.bnsmheulrcrgnrlgezq.bicmvmimifigihhqnyk().bvpngsizhknutdzafhd("minecraft:water_bucket") > 0
               && this.bnsmheulrcrgnrlgezq.bicmvmimifigihhqnyk().bynbjgzgcihkvggelze()
            ? done()
            : this.bnsmheulrcrgnrlgezq.bicmvmimifigihhqnyk().bxxahpbipmllcftmlok(this.bpxkycluxyoghdywxut);
      }
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bvgiwhrerqzljtcsgsq() {
      if (this.bpxkycluxyoghdywxut == null) {
         return done();
      } else {
         while (this.bkplahpszubuhhtvbpq < 4) {
            class_2338 var1 = this.bpxkycluxyoghdywxut.method_10069(this.bkplahpszubuhhtvbpq & 1, 0, this.bkplahpszubuhhtvbpq >> 1);
            if (this.bnsmheulrcrgnrlgezq.bicmvmimifigihhqnyk().bynbjgzgcihkvggelze()
               && !class_310.method_1551().field_1687.method_8316(var1).method_15767(class_3486.field_15517)) {
               this.bkplahpszubuhhtvbpq++;
            } else {
               bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var2 = this.bnsmheulrcrgnrlgezq
                  .bkctflqpmnptkckehdv(var1, this.bnsmheulrcrgnrlgezq.bhmnywfvieyhrsboasr(), true);
               if (var2.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
                  return var2;
               }

               this.bkplahpszubuhhtvbpq++;
            }
         }

         return done();
      }
   }

   private static bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx done() {
      return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE, "Refill basin ready", "");
   }

   private static bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx waitFor(String var0) {
      return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.WAITING, var0, "");
   }

   private static bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx failed(String var0) {
      return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED, var0, "");
   }

   public interface bkctflqpmnptkckehdv {
      bmsiagvvqmtpsklemjm bicmvmimifigihhqnyk();

      bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(class_2338 var1, class_2680 var2, boolean var3);

      class_2680 bhmnywfvieyhrsboasr();

      class_2338 brbgbtrqazsyjkmkcwg();
   }
}
