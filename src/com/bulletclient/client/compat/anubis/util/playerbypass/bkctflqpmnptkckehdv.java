package com.bulletclient.client.compat.anubis.util.playerbypass;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv {
   public static final long bvdxmwrbjixkymftyyl = 3000L;
   public static final long bhadjydlsxugxhpctkw = 2000L;
   public static final long bujwarymikkdnbxvqdb = 3000L;
   public static final long bhctymjylusmavgcksv = 1000L;
   public static final long bouerdkdjcnxaeztmjy = 900000L;
   public static final long bvqxuoxxvxvoisjcjwt = 60000L;
   public static final long bvvyqgfjbqncfbsiakk = 2000L;
   public static final long btbtzivbzvkhofwcpyp = 1500L;
   public static final long bahraerkqpwqtvjctou = 8000L;
   public static final long bslgmfjdgvqytkkjeqf = 5000L;
   public static final int bqjynjfrqunxljplgge = 5;
   private static final long bvoebiorruimjwumccw = -2305843009213693952L;
   private com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr bpzaafsnkqgwgfozqzt = com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.OFF;
   private int bckiukythwjhnbwpjoh;
   private int bnqxqxmgdtyblkzjkng;
   private int bmjkgpfancnissrgujt;
   private boolean blizssiovurkcsxdehx;
   private boolean bamtmvddbdcklrkyyig;
   private boolean bcofwkjiyhmbrmuwtgj;
   private long bnrfgepuetatihovpgs = -2305843009213693952L;
   private long bckgzkohxabsicniewa;
   private long brapemlcxwnzdlxzbud;
   private long blpuvgkdqimucwhvzad;
   private long bzdootienzanymryyoj;
   private long bvyycjwfadyhkcqdenk;
   private long bwyvngixkahbuimqnos;
   private long bhylbnkjcnijistflnl = -2305843009213693952L;
   private long bkswxaxpnhjjhcfdqzk = -2305843009213693952L;

   public void bkctflqpmnptkckehdv(long var1, com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var3) {
      this.bpzaafsnkqgwgfozqzt = com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.WAITING;
      this.bckiukythwjhnbwpjoh = 0;
      this.bnqxqxmgdtyblkzjkng = 0;
      this.bmjkgpfancnissrgujt = 0;
      this.blizssiovurkcsxdehx = false;
      this.bamtmvddbdcklrkyyig = false;
      this.bcofwkjiyhmbrmuwtgj = false;
      this.brapemlcxwnzdlxzbud = this.bnrfgepuetatihovpgs == -2305843009213693952L ? var1 : Math.max(var1, this.bnrfgepuetatihovpgs + var3.delayMs());
      this.blpuvgkdqimucwhvzad = 0L;
      this.bwyvngixkahbuimqnos = var1;
      this.bhylbnkjcnijistflnl = -2305843009213693952L;
      this.bkswxaxpnhjjhcfdqzk = -2305843009213693952L;
   }

   public void bhuxhnxxrbwerwqeisb() {
      this.bpzaafsnkqgwgfozqzt = com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.OFF;
   }

   public void baxjewxvdqenxvdizle() {
      this.bckgzkohxabsicniewa = 0L;
   }

   public com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(
      long var1, com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var3
   ) {
      switch (this.bpzaafsnkqgwgfozqzt) {
         case WAITING:
            if (var1 < this.bcrfqhiwqlvqswsbxnm()) {
               return com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.NONE;
            } else {
               if (var3.maxRtps() > 0 && this.bckiukythwjhnbwpjoh >= var3.maxRtps()) {
                  return com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.LIMIT;
               }

               this.bckiukythwjhnbwpjoh++;
               this.bnrfgepuetatihovpgs = var1;
               this.bzdootienzanymryyoj = var1 + var3.timeoutMs();
               this.blizssiovurkcsxdehx = false;
               this.bamtmvddbdcklrkyyig = false;
               this.bcofwkjiyhmbrmuwtgj = false;
               this.bpzaafsnkqgwgfozqzt = com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.TELEPORTING;
               return com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.SEND;
            }
         case TELEPORTING:
            if (var1 < this.bzdootienzanymryyoj) {
               return com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.NONE;
            } else {
               if (this.blizssiovurkcsxdehx) {
                  this.bckiukythwjhnbwpjoh = Math.max(0, this.bckiukythwjhnbwpjoh - 1);
                  this.bcofwkjiyhmbrmuwtgj = true;
               } else {
                  if (this.bmjkgpfancnissrgujt + 1 >= 5) {
                     this.bmjkgpfancnissrgujt = 5;
                     return com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.GAVE_UP;
                  }

                  this.bmjkgpfancnissrgujt++;
               }

               this.bqvfnbleutdmpguxhqn(var1, var3);
               return com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.TIMED_OUT;
            }
         case SCANNING:
            if (var1 < this.bvyycjwfadyhkcqdenk) {
               return com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.NONE;
            }

            this.bqvfnbleutdmpguxhqn(var1, var3);
            return com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.SCAN_CLEAR;
         default:
            return com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw.NONE;
      }
   }

   public void bfxqezogxjgsojjjzvw(long var1, com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var3) {
      if (this.bpzaafsnkqgwgfozqzt == com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.TELEPORTING) {
         this.bpzaafsnkqgwgfozqzt = com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.SCANNING;
         this.bnqxqxmgdtyblkzjkng++;
         this.bmjkgpfancnissrgujt = 0;
         this.blizssiovurkcsxdehx = false;
         this.bamtmvddbdcklrkyyig = true;
         this.bvyycjwfadyhkcqdenk = var1 + var3.scanMs();
      }
   }

   public void bvvjsfohvxmiundfxqx(long var1, com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var3) {
      if (this.bpzaafsnkqgwgfozqzt == com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.SCANNING) {
         this.bvyycjwfadyhkcqdenk = Math.max(this.bvyycjwfadyhkcqdenk, var1 + var3.scanMs());
      }
   }

   public boolean bsxubcxqdnuuobulofm(long var1, com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var3) {
      if (this.bpzaafsnkqgwgfozqzt == com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.WAITING
         && this.bhylbnkjcnijistflnl != -2305843009213693952L
         && var1 - this.bhylbnkjcnijistflnl <= 5000L) {
         if (!this.bamtmvddbdcklrkyyig) {
            this.bnqxqxmgdtyblkzjkng++;
            if (this.bcofwkjiyhmbrmuwtgj) {
               this.bckiukythwjhnbwpjoh++;
            }
         }

         this.bpzaafsnkqgwgfozqzt = com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.SCANNING;
         this.bmjkgpfancnissrgujt = 0;
         this.blizssiovurkcsxdehx = false;
         this.bamtmvddbdcklrkyyig = true;
         this.bcofwkjiyhmbrmuwtgj = false;
         this.bhylbnkjcnijistflnl = -2305843009213693952L;
         this.bvyycjwfadyhkcqdenk = var1 + var3.scanMs();
         return true;
      } else {
         return false;
      }
   }

   public void bfxqezogxjgsojjjzvw(long var1, long var3) {
      if (this.bpzaafsnkqgwgfozqzt != com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.OFF) {
         this.bvvjsfohvxmiundfxqx(var1, var3);
         if (this.bpzaafsnkqgwgfozqzt == com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.TELEPORTING) {
            this.blizssiovurkcsxdehx = true;
            this.bzdootienzanymryyoj = Math.min(this.bzdootienzanymryyoj, var1 + 2000L);
         }
      }
   }

   public void bvvjsfohvxmiundfxqx(long var1, long var3) {
      if (this.bpzaafsnkqgwgfozqzt != com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.OFF) {
         long var5 = Math.min(900000L, Math.max(0L, var3)) + 1000L;
         this.bckgzkohxabsicniewa = Math.max(this.bckgzkohxabsicniewa, var1 + var5);
      }
   }

   public void bkctflqpmnptkckehdv(long var1, long var3, com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var5) {
      if (this.bpzaafsnkqgwgfozqzt == com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.TELEPORTING
         && !this.blizssiovurkcsxdehx) {
         this.bzdootienzanymryyoj = Math.max(this.bzdootienzanymryyoj, var1 + Math.min(60000L, Math.max(0L, var3)) + var5.timeoutMs());
      }
   }

   public void bgwhwihbukxgcmfkmlw(long var1, com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var3) {
      if (this.bpzaafsnkqgwgfozqzt == com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.TELEPORTING) {
         this.bzdootienzanymryyoj = Math.max(this.bzdootienzanymryyoj, var1 + var3.timeoutMs());
      }
   }

   public void biwzzcptwarlwsbpttu(long var1) {
      if (this.bpzaafsnkqgwgfozqzt == com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.TELEPORTING
         && !this.blizssiovurkcsxdehx) {
         this.bzdootienzanymryyoj = Math.min(this.bzdootienzanymryyoj, var1);
      }
   }

   public void brtrqdjaojhkiehriqq(long var1, com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var3) {
      if (this.bpzaafsnkqgwgfozqzt == com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.TELEPORTING
         || this.bpzaafsnkqgwgfozqzt == com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.SCANNING) {
         this.bqvfnbleutdmpguxhqn(var1, var3);
      }
   }

   public void bsnsgoscledcgljnroo(long var1) {
      this.blpuvgkdqimucwhvzad = Math.max(this.blpuvgkdqimucwhvzad, var1);
   }

   public void bpzotoruksazpirqayu(long var1) {
      this.bkswxaxpnhjjhcfdqzk = var1;
   }

   private void bqvfnbleutdmpguxhqn(long var1, com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var3) {
      this.bpzaafsnkqgwgfozqzt = com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.WAITING;
      this.blizssiovurkcsxdehx = false;
      this.brapemlcxwnzdlxzbud = Math.max(var1, this.bnrfgepuetatihovpgs + var3.delayMs());
      this.bwyvngixkahbuimqnos = var1;
      this.bhylbnkjcnijistflnl = var1;
   }

   private long bfffzjbzjdwjdfmymxy() {
      long var1 = Math.max(this.brapemlcxwnzdlxzbud, Math.max(this.blpuvgkdqimucwhvzad, this.bckgzkohxabsicniewa));
      return this.bnrfgepuetatihovpgs == -2305843009213693952L ? var1 : Math.max(var1, this.bnrfgepuetatihovpgs + 3000L);
   }

   private long bcpyxyuobgyvcxqhceh() {
      return this.bkswxaxpnhjjhcfdqzk == -2305843009213693952L ? 0L : Math.min(this.bkswxaxpnhjjhcfdqzk + 1500L, this.bwyvngixkahbuimqnos + 8000L);
   }

   private long bcrfqhiwqlvqswsbxnm() {
      return Math.max(this.bfffzjbzjdwjdfmymxy(), this.bcpyxyuobgyvcxqhceh());
   }

   public com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr bhvesgebhwtjecmylww() {
      return this.bpzaafsnkqgwgfozqzt;
   }

   public boolean bjqlglmjxmipccyptea() {
      return this.bpzaafsnkqgwgfozqzt != com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.OFF;
   }

   public boolean brlhurpufknvxxtnlng() {
      return this.bpzaafsnkqgwgfozqzt == com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.TELEPORTING
         && !this.blizssiovurkcsxdehx;
   }

   public int barhzyuezaudmtvsglg() {
      return this.bckiukythwjhnbwpjoh;
   }

   public int bfqspasvqkyjpaivmkp() {
      return this.bnqxqxmgdtyblkzjkng;
   }

   public boolean bsxubcxqdnuuobulofm(long var1, long var3) {
      return this.bnrfgepuetatihovpgs != -2305843009213693952L && var1 - this.bnrfgepuetatihovpgs <= var3;
   }

   public long bucoluonrhhcgfjnzzy(long var1) {
      return Math.max(0L, this.bcrfqhiwqlvqswsbxnm() - var1);
   }

   public boolean bdweqfedteebsuatzjt(long var1) {
      return this.bpzaafsnkqgwgfozqzt == com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.WAITING
         && var1 >= this.bfffzjbzjdwjdfmymxy()
         && var1 < this.bcpyxyuobgyvcxqhceh();
   }

   public long buyqnnfipfccvsmjvwp(long var1) {
      return Math.max(0L, this.bckgzkohxabsicniewa - var1);
   }

   public long btaykxshdwqketntxcm(long var1) {
      return this.bpzaafsnkqgwgfozqzt == com.bulletclient.client.compat.anubis.util.playerbypass.bkctflqpmnptkckehdv.benumylyzzmtucdkghr.SCANNING
         ? Math.max(0L, this.bvyycjwfadyhkcqdenk - var1)
         : 0L;
   }

   @Environment(EnvType.CLIENT)
   public static enum benumylyzzmtucdkghr {
      OFF,
      WAITING,
      TELEPORTING,
      SCANNING;
   }

   @Environment(EnvType.CLIENT)
   public static enum bfxqezogxjgsojjjzvw {
      NONE,
      SEND,
      TIMED_OUT,
      SCAN_CLEAR,
      LIMIT,
      GAVE_UP;
   }

   @Environment(EnvType.CLIENT)
   public record bkctflqpmnptkckehdv(long scanMs, long delayMs, long timeoutMs, int maxRtps) {
      public bkctflqpmnptkckehdv(long scanMs, long delayMs, long timeoutMs, int maxRtps) {
         scanMs = Math.max(2000L, scanMs);
         delayMs = Math.max(3000L, delayMs);
         timeoutMs = Math.max(3000L, timeoutMs);
         maxRtps = Math.max(0, maxRtps);
         this.scanMs = scanMs;
         this.delayMs = delayMs;
         this.timeoutMs = timeoutMs;
         this.maxRtps = maxRtps;
      }
   }
}
