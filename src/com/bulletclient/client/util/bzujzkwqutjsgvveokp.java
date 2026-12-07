package com.bulletclient.client.util;

public final class bzujzkwqutjsgvveokp {
   public static final int btiayxfqkrdyjiraicm = 40;
   public static final int biqitxmrdygamekkjjw = 6;
   public static final int bnejwpcrlofwxpaeion = 6;
   private bzujzkwqutjsgvveokp.benumylyzzmtucdkghr bbmlfhcqhqsvywzfaqs;
   private Object blyodojtsiozuinspse;
   private int bsiclydwgjwyvaargwb;
   private int bdhdqzruiqsbejidsin;
   private boolean bigcauzrdjxqnootqak;
   private boolean bktndscdigspzthkmna;
   private boolean bezztwzwwxlyxglrxfc;
   private int bflrlktleczqtnpfntf;
   private String bhoqwapqimbfmsydqhi = "idle";

   public boolean bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.benumylyzzmtucdkghr var1) {
      return this.bkctflqpmnptkckehdv(var1, null);
   }

   public boolean bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.benumylyzzmtucdkghr var1, Object var2) {
      if (!this.active() && var1 != null) {
         this.bbmlfhcqhqsvywzfaqs = var1;
         this.blyodojtsiozuinspse = var2;
         this.bsiclydwgjwyvaargwb = 0;
         this.bdhdqzruiqsbejidsin = 0;
         this.bigcauzrdjxqnootqak = false;
         this.bktndscdigspzthkmna = false;
         this.bezztwzwwxlyxglrxfc = false;
         this.bflrlktleczqtnpfntf = 0;
         this.bhoqwapqimbfmsydqhi = "waiting for attack opportunity";
         return true;
      } else {
         return false;
      }
   }

   public bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bfxqezogxjgsojjjzvw var1) {
      if (!this.active()) {
         return bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.WAIT;
      } else if (var1 == null || !this.benumylyzzmtucdkghr(var1.context())) {
         return this.bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.CANCEL, "attack context changed");
      } else if (this.bsiclydwgjwyvaargwb >= 40) {
         return this.bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.CANCEL, "attack timed out");
      } else {
         this.bsiclydwgjwyvaargwb++;
         if (var1.decision() != null) {
            return this.benumylyzzmtucdkghr(var1);
         } else {
            this.bezztwzwwxlyxglrxfc = this.bezztwzwwxlyxglrxfc | var1.disrupted();
            boolean var2 = this.bezztwzwwxlyxglrxfc && var1.allowFallback();
            if (this.bflrlktleczqtnpfntf > 0) {
               this.bflrlktleczqtnpfntf++;
            } else if (var1.onGround() && this.bktndscdigspzthkmna && var2) {
               this.bflrlktleczqtnpfntf = 1;
            }

            if (this.bflrlktleczqtnpfntf > 6) {
               return this.bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.CANCEL, "damage recovery timed out");
            } else if (var1.onGround() && this.bktndscdigspzthkmna && !var2) {
               return this.bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.CANCEL, "landed before critical attack");
            } else {
               if (!var1.onGround()) {
                  this.bktndscdigspzthkmna = true;
               }

               boolean var3 = !var1.onGround() && var1.critical();
               if (!var3 && !var2) {
                  if (!var1.onGround()) {
                     return this.bwhuwxwhsasuqeukpdj("waiting for critical fall");
                  } else if (this.bigcauzrdjxqnootqak) {
                     return ++this.bdhdqzruiqsbejidsin >= 6
                        ? this.bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.CANCEL, "jump did not leave the ground")
                        : this.bwhuwxwhsasuqeukpdj("waiting for takeoff");
                  } else if (!var1.takeoffReady()) {
                     return this.bwhuwxwhsasuqeukpdj("waiting for takeoff readiness");
                  } else if (var1.critical()) {
                     return this.bwhuwxwhsasuqeukpdj("waiting for airborne state");
                  } else if (!var1.jumpAllowed()) {
                     return this.bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.CANCEL, "jump is unavailable");
                  } else {
                     this.bigcauzrdjxqnootqak = true;
                     this.bhoqwapqimbfmsydqhi = "jump requested";
                     return bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.JUMP;
                  }
               } else if (!var1.charged()) {
                  return this.bwhuwxwhsasuqeukpdj("waiting for full charge");
               } else if (!var1.sprintReady()) {
                  return this.bwhuwxwhsasuqeukpdj("waiting for sprint stop");
               } else if (!var1.aimReady()) {
                  return this.bwhuwxwhsasuqeukpdj("waiting for sent aim");
               } else if (!var1.targetReady()) {
                  return this.bwhuwxwhsasuqeukpdj("waiting for target readiness");
               } else {
                  return var3
                     ? this.bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.ATTACK, "critical attack released")
                     : this.bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.NORMAL_ATTACK, "normal attack after damage");
               }
            }
         }
      }
   }

   public boolean active() {
      return this.bbmlfhcqhqsvywzfaqs != null;
   }

   public Object owner() {
      return this.blyodojtsiozuinspse;
   }

   public boolean buyqnnfipfccvsmjvwp(Object var1) {
      return this.active() && var1 != null && this.blyodojtsiozuinspse == var1;
   }

   public boolean benumylyzzmtucdkghr(bzujzkwqutjsgvveokp.benumylyzzmtucdkghr var1) {
      return this.active() && bkctflqpmnptkckehdv(this.bbmlfhcqhqsvywzfaqs, var1);
   }

   public String reason() {
      return this.bhoqwapqimbfmsydqhi;
   }

   public void bqkygwxqiuclgvfqitn() {
      this.bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.CANCEL, "cancelled");
   }

   private bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv benumylyzzmtucdkghr(bzujzkwqutjsgvveokp.bfxqezogxjgsojjjzvw var1) {
      if (this.bflrlktleczqtnpfntf > 0) {
         this.bflrlktleczqtnpfntf++;
      } else if (var1.onGround() && this.bktndscdigspzthkmna) {
         this.bflrlktleczqtnpfntf = 1;
      }

      if (this.bflrlktleczqtnpfntf > 6) {
         return this.bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.CANCEL, "adaptive recovery timed out");
      } else {
         if (!var1.onGround()) {
            this.bktndscdigspzthkmna = true;
         }

         boolean var2 = var1.charged() && var1.aimReady() && var1.targetReady();
         if (var2 && !var1.onGround() && var1.critical() && var1.sprintReady()) {
            return this.bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.ATTACK, "adaptive critical attack released");
         } else if (var2 && var1.decision() == bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.NORMAL_NOW) {
            return this.bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.NORMAL_ATTACK, "adaptive normal attack released");
         } else if (var1.onGround() && this.bigcauzrdjxqnootqak && !this.bktndscdigspzthkmna) {
            return ++this.bdhdqzruiqsbejidsin >= 6
               ? this.bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.CANCEL, "jump did not leave the ground")
               : this.bwhuwxwhsasuqeukpdj("waiting for takeoff");
         } else if (var1.decision() == bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.PREPARE_JUMP
            && var1.onGround()
            && !this.bktndscdigspzthkmna
            && !this.bigcauzrdjxqnootqak
            && var1.jumpAllowed()
            && var1.takeoffReady()) {
            this.bigcauzrdjxqnootqak = true;
            this.bhoqwapqimbfmsydqhi = "adaptive jump requested";
            return bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.JUMP;
         } else {
            return this.bwhuwxwhsasuqeukpdj(
               var1.decision() == bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.WAIT_FOR_CRIT
                  ? "waiting briefly for critical fall"
                  : "waiting for adaptive readiness"
            );
         }
      }
   }

   private bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv bwhuwxwhsasuqeukpdj(String var1) {
      this.bhoqwapqimbfmsydqhi = var1;
      return bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.WAIT;
   }

   private bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv var1, String var2) {
      this.bbmlfhcqhqsvywzfaqs = null;
      this.blyodojtsiozuinspse = null;
      this.bsiclydwgjwyvaargwb = 0;
      this.bdhdqzruiqsbejidsin = 0;
      this.bigcauzrdjxqnootqak = false;
      this.bktndscdigspzthkmna = false;
      this.bezztwzwwxlyxglrxfc = false;
      this.bflrlktleczqtnpfntf = 0;
      this.bhoqwapqimbfmsydqhi = var2;
      return var1;
   }

   private static boolean bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.benumylyzzmtucdkghr var0, bzujzkwqutjsgvveokp.benumylyzzmtucdkghr var1) {
      return var1 != null
         && var0.player() == var1.player()
         && var0.world() == var1.world()
         && var0.target() == var1.target()
         && var0.slot() == var1.slot()
         && var0.item() == var1.item();
   }

   public record benumylyzzmtucdkghr(Object player, Object world, Object target, int slot, Object item) {
   }

   public record bfxqezogxjgsojjjzvw(
      bzujzkwqutjsgvveokp.benumylyzzmtucdkghr context,
      boolean onGround,
      boolean critical,
      boolean charged,
      boolean sprintReady,
      boolean aimReady,
      boolean targetReady,
      boolean jumpAllowed,
      boolean takeoffReady,
      boolean disrupted,
      boolean allowFallback,
      bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv decision
   ) {
      public bfxqezogxjgsojjjzvw(
         bzujzkwqutjsgvveokp.benumylyzzmtucdkghr var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8
      ) {
         this(var1, var2, var3, var4, var5, var6, var7, var8, var4, false, false, null);
      }

      public bfxqezogxjgsojjjzvw(
         bzujzkwqutjsgvveokp.benumylyzzmtucdkghr var1,
         boolean var2,
         boolean var3,
         boolean var4,
         boolean var5,
         boolean var6,
         boolean var7,
         boolean var8,
         boolean var9,
         boolean var10,
         boolean var11
      ) {
         this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, null);
      }
   }

   public static enum bkctflqpmnptkckehdv {
      WAIT,
      JUMP,
      ATTACK,
      NORMAL_ATTACK,
      CANCEL;
   }
}
