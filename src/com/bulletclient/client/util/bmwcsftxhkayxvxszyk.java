package com.bulletclient.client.util;

public final class bmwcsftxhkayxvxszyk {
   public static final long btjexkrvbvqbxnnvzgo = 120000000L;
   public static final int bxcjeujwanpsvfbjzqj = 2;
   public static final double bukcfmwidzdnwmdgcgi = 0.02;
   public static final double bpwptegbilihorfrpdo = 0.35;
   private boolean bxbypnnrdqzxodzyanj;
   private boolean bmloyvmvunxybhblgkc;
   private boolean bawuovtmogjyevoiebc;
   private boolean batkysnbwiqznovyrhv;
   private long baqykxxfkmfaldyemrv;
   private long bzawddqyflmegcbotxm;
   private long bjwubdpvojlmeuknohr;
   private long bvwyvdjiiwpnpnxzqzl;
   private long bmjyshhuhnjfrafpsqx;
   private long blwqjnimjleecgqehvc;
   private long bqyodzgymilkptufdrf = -1L;
   private long bwhzdnywjiiuanwamxb = -1L;
   private long bwlrthpacqfnedbwqmo = -1L;
   private bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv berxvtencpwigzjvlxl = bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.RESET;

   public bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv btaomodwytqnozbssan(long var1, long var3) {
      if (!this.befdkyxdvwlsgqbwruu(var1, var3)) {
         return this.berxvtencpwigzjvlxl;
      } else if (this.bqyodzgymilkptufdrf == var1) {
         return this.benumylyzzmtucdkghr(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.DUPLICATE_DAMAGE);
      } else {
         this.bqyodzgymilkptufdrf = var1;
         if (this.bawuovtmogjyevoiebc) {
            return this.benumylyzzmtucdkghr(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.DUPLICATE_DAMAGE);
         } else {
            this.bawuovtmogjyevoiebc = true;
            this.bjwubdpvojlmeuknohr = var1;
            this.bvwyvdjiiwpnpnxzqzl = var3;
            return this.benumylyzzmtucdkghr(
               this.batkysnbwiqznovyrhv ? bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.PENDING : bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.WAITING_MOTION
            );
         }
      }
   }

   public bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(long var1, long var3, double var5, double var7) {
      if (!this.befdkyxdvwlsgqbwruu(var1, var3)) {
         return this.berxvtencpwigzjvlxl;
      } else if (Double.isFinite(var5) && !(var5 <= 0.0) && Double.isFinite(var7)) {
         double var9 = Math.max(0.02, Math.min(0.35, var7));
         if (var5 < var9) {
            this.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.INVALID_MOTION);
            return this.berxvtencpwigzjvlxl;
         } else if (this.bwhzdnywjiiuanwamxb == var1) {
            return this.benumylyzzmtucdkghr(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.DUPLICATE_MOTION);
         } else {
            this.bwhzdnywjiiuanwamxb = var1;
            if (this.batkysnbwiqznovyrhv) {
               return this.benumylyzzmtucdkghr(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.DUPLICATE_MOTION);
            } else {
               this.batkysnbwiqznovyrhv = true;
               this.bmjyshhuhnjfrafpsqx = var1;
               this.blwqjnimjleecgqehvc = var3;
               return this.benumylyzzmtucdkghr(
                  this.bawuovtmogjyevoiebc ? bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.PENDING : bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.WAITING_DAMAGE
               );
            }
         }
      } else {
         this.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.INVALID_MOTION);
         return this.berxvtencpwigzjvlxl;
      }
   }

   public boolean bkctflqpmnptkckehdv(long var1, long var3, boolean var5, boolean var6, boolean var7, int var8) {
      if (!this.befdkyxdvwlsgqbwruu(var1, var3)) {
         return false;
      } else if (var5) {
         this.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.MANUAL_JUMP);
         return false;
      } else if (var7) {
         this.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.EXTERNAL_OWNER);
         return false;
      } else if (!var6) {
         this.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.UNSAFE);
         return false;
      } else if (!this.bawuovtmogjyevoiebc || !this.batkysnbwiqznovyrhv) {
         return false;
      } else if (this.bwlrthpacqfnedbwqmo == var1) {
         this.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.ALREADY_ISSUED_TICK);
         return false;
      } else {
         int var9 = Math.max(1, Math.min(10, var8));
         if (this.bwlrthpacqfnedbwqmo >= 0L && var1 - this.bwlrthpacqfnedbwqmo < var9) {
            this.bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.COOLDOWN);
            return false;
         } else {
            this.bhostvwrsflqiqasijc();
            this.bwlrthpacqfnedbwqmo = var1;
            this.berxvtencpwigzjvlxl = bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.ISSUED;
            return true;
         }
      }
   }

   public boolean bowcxqfcmiqxuqqpbbc(long var1, long var3) {
      return this.befdkyxdvwlsgqbwruu(var1, var3) && this.bawuovtmogjyevoiebc && this.batkysnbwiqznovyrhv;
   }

   public boolean bkbpqntxdpwqeeamyio(long var1) {
      return !this.bmloyvmvunxybhblgkc && this.bxbypnnrdqzxodzyanj && var1 >= 0L && var1 == this.baqykxxfkmfaldyemrv && this.bwlrthpacqfnedbwqmo == var1;
   }

   public void bkctflqpmnptkckehdv(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv var1) {
      this.bhostvwrsflqiqasijc();
      if (this.bmloyvmvunxybhblgkc) {
         this.berxvtencpwigzjvlxl = bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.CLOCK_DISCONTINUITY;
      } else {
         bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv var2 = var1 == null ? bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.UNSAFE : var1;

         this.berxvtencpwigzjvlxl = switch (var2) {
            case EXPIRED, INVALID_MOTION, MANUAL_JUMP, AIRBORNE, UNSAFE, EXTERNAL_OWNER, CHANCE_REJECTED, IRRELEVANT_DAMAGE, COOLDOWN, ALREADY_ISSUED_TICK -> var2;
            default -> bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.UNSAFE;
         };
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bhostvwrsflqiqasijc();
      this.bxbypnnrdqzxodzyanj = false;
      this.bmloyvmvunxybhblgkc = false;
      this.baqykxxfkmfaldyemrv = this.bzawddqyflmegcbotxm = 0L;
      this.bqyodzgymilkptufdrf = this.bwhzdnywjiiuanwamxb = this.bwlrthpacqfnedbwqmo = -1L;
      this.berxvtencpwigzjvlxl = bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.RESET;
   }

   public bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv blfyxynyhrtklpsjyij() {
      return this.berxvtencpwigzjvlxl;
   }

   private bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv benumylyzzmtucdkghr(bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv var1) {
      this.berxvtencpwigzjvlxl = var1;
      return var1;
   }

   private void bhostvwrsflqiqasijc() {
      this.bawuovtmogjyevoiebc = this.batkysnbwiqznovyrhv = false;
      this.bjwubdpvojlmeuknohr = this.bvwyvdjiiwpnpnxzqzl = this.bmjyshhuhnjfrafpsqx = this.blwqjnimjleecgqehvc = 0L;
   }

   private boolean befdkyxdvwlsgqbwruu(long var1, long var3) {
      if (this.bmloyvmvunxybhblgkc) {
         this.berxvtencpwigzjvlxl = bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.CLOCK_DISCONTINUITY;
         return false;
      } else if (var1 >= 0L
         && (!this.bxbypnnrdqzxodzyanj || var1 >= this.baqykxxfkmfaldyemrv && var3 >= this.bzawddqyflmegcbotxm && var3 - this.bzawddqyflmegcbotxm >= 0L)) {
         this.bxbypnnrdqzxodzyanj = true;
         this.baqykxxfkmfaldyemrv = var1;
         this.bzawddqyflmegcbotxm = var3;
         if (!this.bawuovtmogjyevoiebc && !this.batkysnbwiqznovyrhv) {
            return true;
         } else {
            long var5 = this.bawuovtmogjyevoiebc ? this.bjwubdpvojlmeuknohr : this.bmjyshhuhnjfrafpsqx;
            long var7 = this.bawuovtmogjyevoiebc ? this.bvwyvdjiiwpnpnxzqzl : this.blwqjnimjleecgqehvc;
            if (this.bawuovtmogjyevoiebc && this.batkysnbwiqznovyrhv) {
               var5 = Math.min(this.bjwubdpvojlmeuknohr, this.bmjyshhuhnjfrafpsqx);
               var7 = Math.min(this.bvwyvdjiiwpnpnxzqzl, this.blwqjnimjleecgqehvc);
            }

            if (var1 - var5 > 2L || var3 - var7 > 120000000L) {
               this.bhostvwrsflqiqasijc();
               this.berxvtencpwigzjvlxl = bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.EXPIRED;
            }

            return true;
         }
      } else {
         this.bhostvwrsflqiqasijc();
         this.bmloyvmvunxybhblgkc = true;
         this.berxvtencpwigzjvlxl = bmwcsftxhkayxvxszyk.bkctflqpmnptkckehdv.CLOCK_DISCONTINUITY;
         return false;
      }
   }

   public static enum bkctflqpmnptkckehdv {
      RESET,
      IDLE,
      WAITING_DAMAGE,
      WAITING_MOTION,
      PENDING,
      ISSUED,
      DUPLICATE_DAMAGE,
      DUPLICATE_MOTION,
      EXPIRED,
      INVALID_MOTION,
      CLOCK_DISCONTINUITY,
      MANUAL_JUMP,
      AIRBORNE,
      UNSAFE,
      EXTERNAL_OWNER,
      CHANCE_REJECTED,
      IRRELEVANT_DAMAGE,
      COOLDOWN,
      ALREADY_ISSUED_TICK;
   }
}
