package com.bulletclient.client.util;

import java.util.Arrays;
import java.util.Set;

public final class btzynjtrztptxqdxcdo {
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private Object bvgzgwrclrwtmyyzdmz;
   private Object menu;
   private int bmokwetlxfskrvcwkdm;
   private int bxarqzmxnynlrdcstnm;
   private long bplvcsrhljnbrdcrqen;
   private long revision;
   private bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm[] baqxuiftxzvvtrpmxhe = new bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm[0];
   private long[] bthasdngbkzzbvfcvqn = new long[0];
   private bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm cursor;
   private long bvyafhdfnddnwnbtolm;
   private bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm offhand;
   private long bvdoavvbiglvalpkahf;

   public void bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, Object var4, int var5, int var6) {
      if (var6 < 1 || var6 > 128) {
         throw new IllegalArgumentException();
      } else if (this.brtrqdjaojhkiehriqq != var1
         || this.bqvfnbleutdmpguxhqn != var2
         || this.bvgzgwrclrwtmyyzdmz != var3
         || this.menu != var4
         || this.bmokwetlxfskrvcwkdm != var5
         || this.bxarqzmxnynlrdcstnm != var6) {
         boolean var7 = this.bhchzcpptyvoksmewkr(var1, var2, var3);
         this.bobnzqdqzshqutpxquo();
         if (!var7) {
            this.offhand = null;
         }

         this.brtrqdjaojhkiehriqq = var1;
         this.bqvfnbleutdmpguxhqn = var2;
         this.bvgzgwrclrwtmyyzdmz = var3;
         this.menu = var4;
         this.bmokwetlxfskrvcwkdm = var5;
         this.bxarqzmxnynlrdcstnm = var6;
         this.baqxuiftxzvvtrpmxhe = new bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm[var6];
         this.bthasdngbkzzbvfcvqn = new long[var6];
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bobnzqdqzshqutpxquo();
      this.brtrqdjaojhkiehriqq = this.bqvfnbleutdmpguxhqn = this.bvgzgwrclrwtmyyzdmz = null;
      this.offhand = null;
   }

   private void bobnzqdqzshqutpxquo() {
      this.menu = null;
      this.baqxuiftxzvvtrpmxhe = new bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm[0];
      this.bthasdngbkzzbvfcvqn = new long[0];
      this.cursor = null;
      this.bvyafhdfnddnwnbtolm = this.bvdoavvbiglvalpkahf = 0L;
      this.bxarqzmxnynlrdcstnm = 0;
      this.bplvcsrhljnbrdcrqen++;
      this.revision = 0L;
   }

   public boolean bhchzcpptyvoksmewkr(Object var1, Object var2, Object var3) {
      return var1 != null
         && var2 != null
         && var3 != null
         && this.brtrqdjaojhkiehriqq == var1
         && this.bqvfnbleutdmpguxhqn == var2
         && this.bvgzgwrclrwtmyyzdmz == var3;
   }

   public void benumylyzzmtucdkghr(Object var1, Object var2, Object var3, Object var4, int var5, int var6) {
      this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var6);
      this.bplvcsrhljnbrdcrqen++;
      this.revision = 0L;
      Arrays.fill(this.bthasdngbkzzbvfcvqn, 0L);
      this.bvyafhdfnddnwnbtolm = this.bvdoavvbiglvalpkahf = 0L;
   }

   public btzynjtrztptxqdxcdo.bkctflqpmnptkckehdv mark() {
      return new btzynjtrztptxqdxcdo.bkctflqpmnptkckehdv(this.bplvcsrhljnbrdcrqen, this.revision);
   }

   public void bkctflqpmnptkckehdv(int var1, bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var2) {
      if (var1 >= 0 && var1 < this.bxarqzmxnynlrdcstnm && var2 != null) {
         this.baqxuiftxzvvtrpmxhe[var1] = var2;
         this.bthasdngbkzzbvfcvqn[var1] = ++this.revision;
      }
   }

   public void bkctflqpmnptkckehdv(bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var1) {
      if (var1 != null && this.bxarqzmxnynlrdcstnm != 0) {
         this.cursor = var1;
         this.bvyafhdfnddnwnbtolm = ++this.revision;
      }
   }

   public void bkctflqpmnptkckehdv(bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var1) {
      this.bkctflqpmnptkckehdv(var1, true);
   }

   public void bkctflqpmnptkckehdv(bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var1, boolean var2) {
      if (var1.slots().size() == this.bxarqzmxnynlrdcstnm) {
         for (int var3 = 0; var3 < this.bxarqzmxnynlrdcstnm; var3++) {
            this.bkctflqpmnptkckehdv(var3, (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var1.slots().get(var3));
         }

         this.bkctflqpmnptkckehdv(var1.cursor());
         if (var2) {
            this.benumylyzzmtucdkghr(var1.offhand());
         }
      }
   }

   public void benumylyzzmtucdkghr(bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var1) {
      if (var1 != null && this.bxarqzmxnynlrdcstnm > 0) {
         this.offhand = var1;
         this.bvdoavvbiglvalpkahf = ++this.revision;
      }
   }

   public boolean benumylyzzmtucdkghr(int var1, bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var2) {
      return var1 >= 0 && var1 < this.bxarqzmxnynlrdcstnm && this.baqxuiftxzvvtrpmxhe[var1] != null && var2.equals(this.baqxuiftxzvvtrpmxhe[var1]);
   }

   public boolean bfxqezogxjgsojjjzvw(bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm var1) {
      return this.offhand != null
         && this.brtrqdjaojhkiehriqq != null
         && this.bqvfnbleutdmpguxhqn != null
         && this.bvgzgwrclrwtmyyzdmz != null
         && var1.equals(this.offhand);
   }

   public boolean bkctflqpmnptkckehdv(btzynjtrztptxqdxcdo.bkctflqpmnptkckehdv var1, bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var2, Set<Integer> var3) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, false);
   }

   public boolean bkctflqpmnptkckehdv(
      btzynjtrztptxqdxcdo.bkctflqpmnptkckehdv var1, bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var2, Set<Integer> var3, boolean var4
   ) {
      if (var1 != null
         && var1.epoch() == this.bplvcsrhljnbrdcrqen
         && var2.slots().size() == this.bxarqzmxnynlrdcstnm
         && this.bvyafhdfnddnwnbtolm > var1.revision()
         && var2.cursor().equals(this.cursor)) {
         if (!var4 || this.bvdoavvbiglvalpkahf > var1.revision() && var2.offhand().equals(this.offhand)) {
            for (int var6 : var3) {
               if (var6 < 0
                  || var6 >= this.bxarqzmxnynlrdcstnm
                  || this.bthasdngbkzzbvfcvqn[var6] <= var1.revision()
                  || !((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var2.slots().get(var6)).equals(this.baqxuiftxzvvtrpmxhe[var6])) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean bkctflqpmnptkckehdv(btzynjtrztptxqdxcdo.bkctflqpmnptkckehdv var1, bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw var2) {
      if (var1 != null && var1.epoch() == this.bplvcsrhljnbrdcrqen && var2.before().slots().size() == this.bxarqzmxnynlrdcstnm) {
         for (int var4 : var2.changedSlots()) {
            if (this.bthasdngbkzzbvfcvqn[var4] > var1.revision()) {
               boolean var5 = ((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var2.before().slots().get(var4)).equals(this.baqxuiftxzvvtrpmxhe[var4]);

               for (bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw var7 : var2.steps()) {
                  var5 |= ((bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var7.after().slots().get(var4)).equals(this.baqxuiftxzvvtrpmxhe[var4]);
               }

               if (!var5) {
                  return true;
               }
            }
         }

         if (this.bvyafhdfnddnwnbtolm > var1.revision()) {
            boolean var8 = var2.before().cursor().equals(this.cursor);

            for (bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw var12 : var2.steps()) {
               var8 |= var12.after().cursor().equals(this.cursor);
            }

            if (!var8) {
               return true;
            }
         }

         if (var2.changedOffhand() && this.bvdoavvbiglvalpkahf > var1.revision()) {
            boolean var9 = var2.before().offhand().equals(this.offhand);

            for (bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw var13 : var2.steps()) {
               var9 |= var13.after().offhand().equals(this.offhand);
            }

            if (!var9) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public record bkctflqpmnptkckehdv(long epoch, long revision) {
   }
}
