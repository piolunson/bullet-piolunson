package com.bulletclient.client.util;

public final class bsyjzzrshnzueruampu {
   private static final bsyjzzrshnzueruampu.bfxqezogxjgsojjjzvw bajsvhajserbuiowgmq = new bsyjzzrshnzueruampu.bfxqezogxjgsojjjzvw(
      bsyjzzrshnzueruampu.benumylyzzmtucdkghr.DENIED, null
   );
   private static final bsyjzzrshnzueruampu.bfxqezogxjgsojjjzvw brbkusgdyamuumthtot = new bsyjzzrshnzueruampu.bfxqezogxjgsojjjzvw(
      bsyjzzrshnzueruampu.benumylyzzmtucdkghr.PASS, null
   );

   private bsyjzzrshnzueruampu() {
   }

   public static boolean bkctflqpmnptkckehdv(bsyjzzrshnzueruampu.bkctflqpmnptkckehdv var0) {
      return var0 != null
         && var0.enabled()
         && var0.configured()
         && var0.contextCurrent()
         && var0.actionsAllowed()
         && var0.admittedTarget()
         && var0.leaseIdle()
         && var0.inventoryMace();
   }

   public static boolean benumylyzzmtucdkghr(bsyjzzrshnzueruampu.bkctflqpmnptkckehdv var0) {
      return bkctflqpmnptkckehdv(var0) && var0.rotationOwnersAllowed();
   }

   public static bsyjzzrshnzueruampu.bfxqezogxjgsojjjzvw bwnpvewuaszrfbbsrez() {
      return bajsvhajserbuiowgmq;
   }

   public static bsyjzzrshnzueruampu.bfxqezogxjgsojjjzvw bpszxbimbomibxsrndr() {
      return brbkusgdyamuumthtot;
   }

   public static bsyjzzrshnzueruampu.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bsyjzzrshnzueruampu.bvvjsfohvxmiundfxqx var0, boolean var1, boolean var2, boolean var3
   ) {
      return var0 != null && var0.valid() && var1 && var2 && var3
         ? new bsyjzzrshnzueruampu.bfxqezogxjgsojjjzvw(bsyjzzrshnzueruampu.benumylyzzmtucdkghr.WEAPON_REQUIRED, var0)
         : bajsvhajserbuiowgmq;
   }

   public static boolean bkctflqpmnptkckehdv(bsyjzzrshnzueruampu.bfxqezogxjgsojjjzvw var0) {
      return var0 != null && var0.allowed() && var0.bcmpyahchwwcvtpesog();
   }

   public static boolean bkctflqpmnptkckehdv(
      bsyjzzrshnzueruampu.bfxqezogxjgsojjjzvw var0,
      bsyjzzrshnzueruampu.bvvjsfohvxmiundfxqx var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      boolean var6,
      boolean var7
   ) {
      if (var0 == null || !var0.allowed()) {
         return false;
      } else {
         return !var0.bcmpyahchwwcvtpesog() ? true : var0.bfyhyrhawpjllemvqzk.matches(var1) && var2 && var3 && var4 && var5 && (!var6 || var7);
      }
   }

   public static enum benumylyzzmtucdkghr {
      DENIED,
      PASS,
      WEAPON_REQUIRED;
   }

   public static final class bfxqezogxjgsojjjzvw {
      private final bsyjzzrshnzueruampu.benumylyzzmtucdkghr beesjeyiiudxtjxuzjg;
      private final bsyjzzrshnzueruampu.bvvjsfohvxmiundfxqx bfyhyrhawpjllemvqzk;

      private bfxqezogxjgsojjjzvw(bsyjzzrshnzueruampu.benumylyzzmtucdkghr var1, bsyjzzrshnzueruampu.bvvjsfohvxmiundfxqx var2) {
         this.beesjeyiiudxtjxuzjg = var1;
         this.bfyhyrhawpjllemvqzk = var2;
      }

      public bsyjzzrshnzueruampu.benumylyzzmtucdkghr blzygdyaiwprjygnfuz() {
         return this.beesjeyiiudxtjxuzjg;
      }

      public boolean allowed() {
         return this.beesjeyiiudxtjxuzjg != bsyjzzrshnzueruampu.benumylyzzmtucdkghr.DENIED;
      }

      public boolean bcmpyahchwwcvtpesog() {
         return this.beesjeyiiudxtjxuzjg == bsyjzzrshnzueruampu.benumylyzzmtucdkghr.WEAPON_REQUIRED;
      }
   }

   public record bkctflqpmnptkckehdv(
      boolean enabled,
      boolean configured,
      boolean contextCurrent,
      boolean actionsAllowed,
      boolean admittedTarget,
      boolean leaseIdle,
      boolean inventoryMace,
      boolean rotationOwnersAllowed
   ) {
   }

   public record bvvjsfohvxmiundfxqx(Object player, Object level, Object connection, Object target, long generation, int tick) {
      private boolean valid() {
         return this.player != null && this.level != null && this.connection != null && this.target != null && this.generation > 0L && this.tick >= 0;
      }

      private boolean matches(bsyjzzrshnzueruampu.bvvjsfohvxmiundfxqx var1) {
         return this.valid()
            && var1 != null
            && var1.valid()
            && this.player == var1.player
            && this.level == var1.level
            && this.connection == var1.connection
            && this.target == var1.target
            && this.generation == var1.generation
            && this.tick == var1.tick;
      }
   }
}
