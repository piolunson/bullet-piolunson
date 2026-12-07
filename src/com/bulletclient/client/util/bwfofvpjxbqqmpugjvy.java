package com.bulletclient.client.util;

public final class bwfofvpjxbqqmpugjvy {
   private final bwfofvpjxbqqmpugjvy.bfxqezogxjgsojjjzvw bqniewslogrffjqsamu;
   private final bwfofvpjxbqqmpugjvy.benumylyzzmtucdkghr bshfpptivwczgvmotjq;
   private final Object biepvcudlnwpmaegxdd;
   private final Object bqvascearuqphjubpjq;
   private boolean bkdgzsjnwqvkoboeusl;

   public bwfofvpjxbqqmpugjvy(bwfofvpjxbqqmpugjvy.bfxqezogxjgsojjjzvw var1, bwfofvpjxbqqmpugjvy.benumylyzzmtucdkghr var2, Object var3, Object var4) {
      this.bqniewslogrffjqsamu = var1;
      this.bshfpptivwczgvmotjq = var2;
      this.biepvcudlnwpmaegxdd = var3;
      this.bqvascearuqphjubpjq = var4;
   }

   public bwfofvpjxbqqmpugjvy.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bwfofvpjxbqqmpugjvy.bfxqezogxjgsojjjzvw var1, Object var2, boolean var3, boolean var4, boolean var5
   ) {
      if (this.bshfpptivwczgvmotjq != bwfofvpjxbqqmpugjvy.benumylyzzmtucdkghr.PLACE
         || this.bqvascearuqphjubpjq == null
         || this.bkdgzsjnwqvkoboeusl
         || this.bqniewslogrffjqsamu == null
         || !this.bqniewslogrffjqsamu.matches(var1)
         || !var4
         || !var5) {
         return bwfofvpjxbqqmpugjvy.bkctflqpmnptkckehdv.DENY;
      } else if (var2 != this.bqvascearuqphjubpjq) {
         return bwfofvpjxbqqmpugjvy.bkctflqpmnptkckehdv.SKIP_HAND;
      } else if (!var3) {
         return bwfofvpjxbqqmpugjvy.bkctflqpmnptkckehdv.DENY;
      } else {
         this.bkdgzsjnwqvkoboeusl = true;
         return bwfofvpjxbqqmpugjvy.bkctflqpmnptkckehdv.NATIVE;
      }
   }

   public boolean bkctflqpmnptkckehdv(bwfofvpjxbqqmpugjvy.bfxqezogxjgsojjjzvw var1, Object var2, boolean var3, boolean var4) {
      if (this.bshfpptivwczgvmotjq == bwfofvpjxbqqmpugjvy.benumylyzzmtucdkghr.ATTACK
         && this.biepvcudlnwpmaegxdd != null
         && !this.bkdgzsjnwqvkoboeusl
         && this.biepvcudlnwpmaegxdd == var2
         && this.bqniewslogrffjqsamu != null
         && this.bqniewslogrffjqsamu.matches(var1)
         && var3
         && var4) {
         this.bkdgzsjnwqvkoboeusl = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean attempted() {
      return this.bkdgzsjnwqvkoboeusl;
   }

   public bwfofvpjxbqqmpugjvy.benumylyzzmtucdkghr bxeaucklijivnkmkqvo() {
      return this.bshfpptivwczgvmotjq;
   }

   public boolean busaaraxcpjpckcvrrw() {
      return this.bshfpptivwczgvmotjq == bwfofvpjxbqqmpugjvy.benumylyzzmtucdkghr.PLACE;
   }

   public static enum benumylyzzmtucdkghr {
      ATTACK,
      PLACE;
   }

   public record bfxqezogxjgsojjjzvw(Object actor, Object world, Object connection, long frame) {
      private boolean matches(bwfofvpjxbqqmpugjvy.bfxqezogxjgsojjjzvw var1) {
         return this.actor != null
            && this.world != null
            && this.connection != null
            && this.frame > 0L
            && var1 != null
            && this.actor == var1.actor
            && this.world == var1.world
            && this.connection == var1.connection
            && this.frame == var1.frame;
      }
   }

   public static enum bkctflqpmnptkckehdv {
      NATIVE,
      SKIP_HAND,
      DENY;
   }
}
