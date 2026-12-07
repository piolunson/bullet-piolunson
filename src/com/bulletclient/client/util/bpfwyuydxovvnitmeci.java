package com.bulletclient.client.util;

import java.util.Objects;

public final class bpfwyuydxovvnitmeci {
   private bpfwyuydxovvnitmeci.bkctflqpmnptkckehdv bmiiglqgtdfjaxjvfbo;
   private Object bnonaccmieavcaryplr;
   private String baozdsvawgsehzthshx;
   private long bzdootienzanymryyoj;
   private int bxklmytwrpalgbthcir = -1;
   private boolean badkmbkxkkhcallexgu;

   public boolean bkctflqpmnptkckehdv(bpfwyuydxovvnitmeci.bkctflqpmnptkckehdv var1, Object var2, String var3, int var4, int var5, boolean var6) {
      this.bupjcdexpmkvgzzrtxp();
      if (var6
         && benumylyzzmtucdkghr(var1)
         && var2 != null
         && var3 != null
         && var4 >= 0
         && var4 <= 8
         && var5 >= 1
         && var5 <= 120
         && var1.tick() <= Long.MAX_VALUE - var5) {
         this.bmiiglqgtdfjaxjvfbo = var1;
         this.bnonaccmieavcaryplr = var2;
         this.baozdsvawgsehzthshx = var3;
         this.bxklmytwrpalgbthcir = var4;
         this.bzdootienzanymryyoj = var1.tick() + var5;
         return true;
      } else {
         return false;
      }
   }

   public boolean bkctflqpmnptkckehdv(bpfwyuydxovvnitmeci.bkctflqpmnptkckehdv var1, int var2, int var3, boolean var4, boolean var5) {
      if (this.bkctflqpmnptkckehdv(var1) && var2 == this.bxklmytwrpalgbthcir && var3 >= 0 && var3 <= 8 && var4 && var5) {
         this.bxklmytwrpalgbthcir = var3;
         this.badkmbkxkkhcallexgu = true;
         return true;
      } else {
         this.bupjcdexpmkvgzzrtxp();
         return false;
      }
   }

   public Object bkctflqpmnptkckehdv(bpfwyuydxovvnitmeci.bkctflqpmnptkckehdv var1, bpfwyuydxovvnitmeci.benumylyzzmtucdkghr var2, String var3, boolean var4) {
      return this.bkctflqpmnptkckehdv(var1)
            && this.badkmbkxkkhcallexgu
            && var2 != null
            && var2.owned()
            && var2.stackMatches()
            && var2.slot() == this.bxklmytwrpalgbthcir
            && var4
            && Objects.equals(this.baozdsvawgsehzthshx, var3)
         ? this.bmiiglqgtdfjaxjvfbo.target()
         : null;
   }

   public boolean bkctflqpmnptkckehdv(
      bpfwyuydxovvnitmeci.bkctflqpmnptkckehdv var1, bpfwyuydxovvnitmeci.benumylyzzmtucdkghr var2, String var3, boolean var4, Object var5, Object var6
   ) {
      return var5 == null && var6 == null && this.bkctflqpmnptkckehdv(var1, var2, var3, var4) != null;
   }

   public boolean bkctflqpmnptkckehdv(bpfwyuydxovvnitmeci.bkctflqpmnptkckehdv var1) {
      return this.bmiiglqgtdfjaxjvfbo != null
         && benumylyzzmtucdkghr(var1)
         && var1.player() == this.bmiiglqgtdfjaxjvfbo.player()
         && var1.level() == this.bmiiglqgtdfjaxjvfbo.level()
         && var1.connection() == this.bmiiglqgtdfjaxjvfbo.connection()
         && var1.epoch() == this.bmiiglqgtdfjaxjvfbo.epoch()
         && var1.target() == this.bmiiglqgtdfjaxjvfbo.target()
         && var1.swapOwner() == this.bmiiglqgtdfjaxjvfbo.swapOwner()
         && Objects.equals(var1.settings(), this.bmiiglqgtdfjaxjvfbo.settings())
         && var1.functions() == this.bmiiglqgtdfjaxjvfbo.functions()
         && var1.tick() >= this.bmiiglqgtdfjaxjvfbo.tick()
         && var1.tick() < this.bzdootienzanymryyoj;
   }

   public Object bvzhpeiolzhtmzacwbc() {
      return this.bnonaccmieavcaryplr;
   }

   public boolean captured() {
      return this.bmiiglqgtdfjaxjvfbo != null;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bmiiglqgtdfjaxjvfbo = null;
      this.bnonaccmieavcaryplr = null;
      this.baozdsvawgsehzthshx = null;
      this.bxklmytwrpalgbthcir = -1;
      this.badkmbkxkkhcallexgu = false;
      this.bzdootienzanymryyoj = 0L;
   }

   private static boolean benumylyzzmtucdkghr(bpfwyuydxovvnitmeci.bkctflqpmnptkckehdv var0) {
      return var0 != null
         && var0.player() != null
         && var0.level() != null
         && var0.connection() != null
         && var0.target() != null
         && var0.swapOwner() != null
         && var0.settings() != null
         && var0.epoch() >= 0L
         && var0.functions() >= 0
         && var0.tick() >= 0L;
   }

   public record benumylyzzmtucdkghr(int slot, boolean owned, boolean stackMatches) {
   }

   public record bkctflqpmnptkckehdv(
      Object player, Object level, Object connection, long epoch, Object target, Object swapOwner, String settings, int functions, long tick
   ) {
   }
}
