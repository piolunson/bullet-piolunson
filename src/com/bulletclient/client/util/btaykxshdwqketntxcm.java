package com.bulletclient.client.util;

public final class btaykxshdwqketntxcm {
   private btaykxshdwqketntxcm.benumylyzzmtucdkghr bzppbsjpwcudjunmidx = btaykxshdwqketntxcm.benumylyzzmtucdkghr.IDLE;
   private btaykxshdwqketntxcm.bkctflqpmnptkckehdv brmbjryvibqpoqolrbp = btaykxshdwqketntxcm.bkctflqpmnptkckehdv.STUN_SLAM;
   private Object bdsciqtqgzqcygrvnsw;
   private int bzyagshizlzjlfwqpby = -1;
   private long bybjnlfthajodothape;
   private long bldjdpmbgqxnwwwtyup;
   private long bknrxaamwnzrwyusypl;
   private long bbjntgtmbruswbyncdr;
   private boolean bmidkhxjydjxqhtuwfk;

   public boolean bkctflqpmnptkckehdv(Object var1, int var2, long var3, int var5) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, var5, btaykxshdwqketntxcm.bkctflqpmnptkckehdv.STUN_SLAM);
   }

   public boolean bkctflqpmnptkckehdv(Object var1, int var2, long var3, int var5, btaykxshdwqketntxcm.bkctflqpmnptkckehdv var6) {
      if (!this.bgsmzwijcvevbsosoiu() && var1 != null && var2 >= 0 && var2 < 9 && var6 != null) {
         this.brmbjryvibqpoqolrbp = var6;
         this.bdsciqtqgzqcygrvnsw = var1;
         this.bzyagshizlzjlfwqpby = var2;
         this.bmidkhxjydjxqhtuwfk = false;
         this.bybjnlfthajodothape = var3;
         this.bknrxaamwnzrwyusypl = bfxqezogxjgsojjjzvw(var3, Math.max(1, var5));
         this.bzppbsjpwcudjunmidx = btaykxshdwqketntxcm.benumylyzzmtucdkghr.AXE_ATTACK;
         return true;
      } else {
         return false;
      }
   }

   public void benumylyzzmtucdkghr(long var1, int var3) {
      if (this.bzppbsjpwcudjunmidx == btaykxshdwqketntxcm.benumylyzzmtucdkghr.AXE_ATTACK) {
         int var4 = this.bhoqwnnkycojqgpyllx() ? 1 : Math.max(1, var3);
         this.bldjdpmbgqxnwwwtyup = Math.max(bfxqezogxjgsojjjzvw(this.bybjnlfthajodothape, 1), bfxqezogxjgsojjjzvw(var1, var4));
         this.bzppbsjpwcudjunmidx = btaykxshdwqketntxcm.benumylyzzmtucdkghr.HOLD;
      }
   }

   public boolean bbcnwnsagshdshpfueg(long var1) {
      return this.bzppbsjpwcudjunmidx == btaykxshdwqketntxcm.benumylyzzmtucdkghr.HOLD && var1 >= this.bldjdpmbgqxnwwwtyup && !this.bckkgzckssokflycpoy(var1);
   }

   public boolean bfsplpozvpdpryttges() {
      return this.bhoqwnnkycojqgpyllx() && this.bzppbsjpwcudjunmidx == btaykxshdwqketntxcm.benumylyzzmtucdkghr.HOLD && !this.bmidkhxjydjxqhtuwfk;
   }

   public boolean bhtrpfetwbyhcyfogrv(int var1) {
      if (this.bfsplpozvpdpryttges() && var1 == this.bzyagshizlzjlfwqpby) {
         this.bmidkhxjydjxqhtuwfk = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean bowbyjwdlahookjtrcy(int var1) {
      return this.bhoqwnnkycojqgpyllx()
         && this.bzppbsjpwcudjunmidx == btaykxshdwqketntxcm.benumylyzzmtucdkghr.HOLD
         && this.bmidkhxjydjxqhtuwfk
         && var1 == this.bzyagshizlzjlfwqpby;
   }

   public boolean bckkgzckssokflycpoy(long var1) {
      return this.bgsmzwijcvevbsosoiu() && var1 >= this.bknrxaamwnzrwyusypl;
   }

   public boolean bkctflqpmnptkckehdv(Object var1, long var2) {
      if (this.bdsciqtqgzqcygrvnsw == var1 && this.bbcnwnsagshdshpfueg(var2)) {
         this.bbjntgtmbruswbyncdr = var2;
         this.bzppbsjpwcudjunmidx = btaykxshdwqketntxcm.benumylyzzmtucdkghr.MACE_ATTACK;
         return true;
      } else {
         return false;
      }
   }

   public boolean bnajuncdednwkyrwmey(long var1) {
      return this.bzppbsjpwcudjunmidx == btaykxshdwqketntxcm.benumylyzzmtucdkghr.MACE_ATTACK
         && var1 > this.bbjntgtmbruswbyncdr
         && !this.bckkgzckssokflycpoy(var1);
   }

   public btaykxshdwqketntxcm.benumylyzzmtucdkghr bforhmpjcdvcsgmrdro() {
      return this.bzppbsjpwcudjunmidx;
   }

   public Object target() {
      return this.bdsciqtqgzqcygrvnsw;
   }

   public int originalSlot() {
      return this.bzyagshizlzjlfwqpby;
   }

   public boolean bgsmzwijcvevbsosoiu() {
      return this.bzppbsjpwcudjunmidx != btaykxshdwqketntxcm.benumylyzzmtucdkghr.IDLE;
   }

   public boolean bhoqwnnkycojqgpyllx() {
      return this.bgsmzwijcvevbsosoiu() && this.brmbjryvibqpoqolrbp == btaykxshdwqketntxcm.bkctflqpmnptkckehdv.SHIELD_BREAK;
   }

   public boolean bkctflqpmnptkckehdv(boolean var1, boolean var2, boolean var3, boolean var4) {
      return this.bgsmzwijcvevbsosoiu() && (this.brmbjryvibqpoqolrbp == btaykxshdwqketntxcm.bkctflqpmnptkckehdv.SHIELD_BREAK ? var1 && var2 : var3 && var4);
   }

   public boolean bclvscjiupdqljjgubw(boolean var1) {
      return this.bgsmzwijcvevbsosoiu() && (this.brmbjryvibqpoqolrbp != btaykxshdwqketntxcm.bkctflqpmnptkckehdv.SHIELD_BREAK || !var1);
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bzppbsjpwcudjunmidx = btaykxshdwqketntxcm.benumylyzzmtucdkghr.IDLE;
      this.brmbjryvibqpoqolrbp = btaykxshdwqketntxcm.bkctflqpmnptkckehdv.STUN_SLAM;
      this.bdsciqtqgzqcygrvnsw = null;
      this.bzyagshizlzjlfwqpby = -1;
      this.bmidkhxjydjxqhtuwfk = false;
      this.bybjnlfthajodothape = this.bldjdpmbgqxnwwwtyup = this.bknrxaamwnzrwyusypl = this.bbjntgtmbruswbyncdr = 0L;
   }

   private static long bfxqezogxjgsojjjzvw(long var0, int var2) {
      return var0 > Long.MAX_VALUE - var2 ? Long.MAX_VALUE : var0 + var2;
   }

   public static enum benumylyzzmtucdkghr {
      IDLE,
      AXE_ATTACK,
      HOLD,
      MACE_ATTACK;
   }

   public static enum bkctflqpmnptkckehdv {
      STUN_SLAM,
      SHIELD_BREAK;
   }
}
