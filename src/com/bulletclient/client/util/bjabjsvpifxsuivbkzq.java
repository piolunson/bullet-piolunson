package com.bulletclient.client.util;

public final class bjabjsvpifxsuivbkzq {
   private static final long bxgywipubbbpodwpjpo = 50000000L;
   private static final long bzoowaxkbwmwnmmsmtw = 200000000L;
   private static final long bxufhqlesdtstgeamii = 3000000000L;
   private final bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv[] bztvyuvtepapnoncxau = new bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv[2];
   private final long[] bqjazgvwjyuslbwsihk = new long[2];
   private final long[] bruejteyhgvhuxygktv = new long[2];
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private long bghxwwnggcnmzjhassv;

   public boolean bgwhwihbukxgcmfkmlw(Object var1, Object var2, long var3) {
      if (var1 != null && var2 != null) {
         if (this.brtrqdjaojhkiehriqq != var1 || this.bqvfnbleutdmpguxhqn != var2) {
            this.bupjcdexpmkvgzzrtxp();
            this.brtrqdjaojhkiehriqq = var1;
            this.bqvfnbleutdmpguxhqn = var2;
            this.bghxwwnggcnmzjhassv = var3;
         }

         return true;
      } else {
         this.bupjcdexpmkvgzzrtxp();
         return false;
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.brtrqdjaojhkiehriqq = null;
      this.bqvfnbleutdmpguxhqn = null;
      this.bghxwwnggcnmzjhassv = 0L;

      for (int var1 = 0; var1 < 2; var1++) {
         this.bztvyuvtepapnoncxau[var1] = null;
         this.bqjazgvwjyuslbwsihk[var1] = 0L;
         this.bruejteyhgvhuxygktv[var1] = 0L;
      }
   }

   public void bkctflqpmnptkckehdv(int var1, bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv var2, long var3) {
      if (bgkpnddqulluguzvmfg(var1) && var2 != null && this.brtrqdjaojhkiehriqq != null && this.bqvfnbleutdmpguxhqn != null) {
         long var5 = var3 - this.bruejteyhgvhuxygktv[var1];
         boolean var7 = var2 == bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.MINE
            && this.bztvyuvtepapnoncxau[var1] == bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.MINE
            && var5 >= 0L
            && var5 <= 200000000L
            && var3 - this.bqjazgvwjyuslbwsihk[var1] >= 0L;
         if (!var7) {
            this.bqjazgvwjyuslbwsihk[var1] = var3;
         }

         this.bztvyuvtepapnoncxau[var1] = var2;
         this.bruejteyhgvhuxygktv[var1] = var3;
      }
   }

   public bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv bqvfnbleutdmpguxhqn(int var1, long var2) {
      if (bgkpnddqulluguzvmfg(var1) && this.brtrqdjaojhkiehriqq != null && this.bqvfnbleutdmpguxhqn != null) {
         long var4 = var2 - this.bruejteyhgvhuxygktv[var1];
         if (var4 >= 0L && var4 < 3000000000L) {
            return this.bztvyuvtepapnoncxau[var1];
         } else {
            this.brdfxyarnwqpfjhpsor(var1);
            return null;
         }
      } else {
         return null;
      }
   }

   public bjabjsvpifxsuivbkzq.benumylyzzmtucdkghr bkctflqpmnptkckehdv(int var1, long var2, double var4) {
      bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv var6 = this.bqvfnbleutdmpguxhqn(var1, var2);
      if (var6 == null) {
         return null;
      } else {
         long var7 = bcbqlqxprgilaoyqcgq(var4);
         long var9 = var2 - this.bqjazgvwjyuslbwsihk[var1];
         long var11 = var2 - this.bruejteyhgvhuxygktv[var1];
         if (var9 < 0L || var11 < 0L) {
            this.brdfxyarnwqpfjhpsor(var1);
            return null;
         } else if (var6 == bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.MINE) {
            if (var11 >= var7) {
               this.brdfxyarnwqpfjhpsor(var1);
               return null;
            } else {
               return new bjabjsvpifxsuivbkzq.benumylyzzmtucdkghr(var6, (double)(var9 % var7) / var7);
            }
         } else if (var9 >= var7) {
            this.brdfxyarnwqpfjhpsor(var1);
            return null;
         } else {
            return new bjabjsvpifxsuivbkzq.benumylyzzmtucdkghr(var6, (double)var9 / var7);
         }
      }
   }

   public double benumylyzzmtucdkghr(long var1, double var3) {
      if (this.brtrqdjaojhkiehriqq != null && this.bqvfnbleutdmpguxhqn != null) {
         long var5 = var1 - this.bghxwwnggcnmzjhassv;
         return var5 < 0L ? 0.0 : (double)(var5 % bcbqlqxprgilaoyqcgq(var3)) / bcbqlqxprgilaoyqcgq(var3);
      } else {
         return 0.0;
      }
   }

   private static long bcbqlqxprgilaoyqcgq(double var0) {
      return Math.round(byjelzpbojcrbjcccwc.bgwhwihbukxgcmfkmlw(var0, 1.0, 60.0, 6.0) * 5.0E7);
   }

   private void brdfxyarnwqpfjhpsor(int var1) {
      this.bztvyuvtepapnoncxau[var1] = null;
      this.bqjazgvwjyuslbwsihk[var1] = 0L;
      this.bruejteyhgvhuxygktv[var1] = 0L;
   }

   private static boolean bgkpnddqulluguzvmfg(int var0) {
      return var0 == 0 || var0 == 1;
   }

   public record benumylyzzmtucdkghr(bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv action, double phase) {
   }

   public static enum bkctflqpmnptkckehdv {
      ATTACK,
      MINE,
      PLACE,
      USE;
   }
}
