package com.bulletclient.client.util;

public final class bvidwzvsauziwhiqtoa {
   public static final int brenpdzhijloaaygedr = 3;
   private bvidwzvsauziwhiqtoa.bkctflqpmnptkckehdv bthhcrutulmppybyiyg;

   public bvidwzvsauziwhiqtoa.bkctflqpmnptkckehdv bquzjyagslmdolarjxn() {
      return this.bthhcrutulmppybyiyg;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bthhcrutulmppybyiyg = null;
   }

   public boolean bkctflqpmnptkckehdv(bztrzobnygajsvwdxbf var1, int var2, int var3, byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var4) {
      if (this.bthhcrutulmppybyiyg == null
         && var1 != null
         && var3 >= 0
         && var3 <= 8
         && var4 != null
         && var4.connection() == var1.connection()
         && var4.epoch() > 0L
         && var4.admittedAttackSerial() >= 0L
         && bztrzobnygajsvwdxbf.freshTick(var1.tick(), var2)) {
         this.bthhcrutulmppybyiyg = new bvidwzvsauziwhiqtoa.bkctflqpmnptkckehdv(var1, var2, var3, var4.epoch(), var4.admittedAttackSerial());
         return true;
      } else {
         return false;
      }
   }

   public boolean benumylyzzmtucdkghr(bztrzobnygajsvwdxbf var1, int var2, int var3, byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var4) {
      bvidwzvsauziwhiqtoa.bkctflqpmnptkckehdv var5 = this.bthhcrutulmppybyiyg;
      long var6 = var5 == null ? -1L : (long)var2 - var5.tick();
      return var5 != null
         && var1 != null
         && var6 >= 0L
         && var6 <= 3L
         && var5.intent().sameTarget(var1)
         && bztrzobnygajsvwdxbf.freshTick(var1.tick(), var2)
         && var3 == var5.slot()
         && var4 != null
         && var4.connection() == var1.connection()
         && var4.epoch() == var5.epoch()
         && var4.admittedAttackSerial() == var5.admittedAttackSerial();
   }

   public bvidwzvsauziwhiqtoa.bkctflqpmnptkckehdv bdmjvdejhdymmjqagsb() {
      bvidwzvsauziwhiqtoa.bkctflqpmnptkckehdv var1 = this.bthhcrutulmppybyiyg;
      this.bthhcrutulmppybyiyg = null;
      return var1;
   }

   public record bkctflqpmnptkckehdv(bztrzobnygajsvwdxbf intent, int tick, int slot, long epoch, long admittedAttackSerial) {
   }
}
