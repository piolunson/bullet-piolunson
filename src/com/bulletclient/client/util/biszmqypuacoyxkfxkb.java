package com.bulletclient.client.util;

public final class biszmqypuacoyxkfxkb {
   private biszmqypuacoyxkfxkb.bkctflqpmnptkckehdv basuepcszuokdrmzbbi;
   private Object owner;
   private bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw plan;
   private int index;
   private long token;
   private long bbvhynglibkjccemvnd;
   private long bxkevucpdprmdtmgvca;
   private final long bczdfrrzpplawsmbeqy;
   private biszmqypuacoyxkfxkb.benumylyzzmtucdkghr bfmfsliwolvubltrvzb = biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.READY;
   private String bhoqwapqimbfmsydqhi = "Ready";

   public biszmqypuacoyxkfxkb(
      biszmqypuacoyxkfxkb.bkctflqpmnptkckehdv var1, Object var2, bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw var3, long var4, long var6, long var8
   ) {
      if (var1 != null && var2 != null && var3 != null && var4 > 0L && var8 >= 0L) {
         this.basuepcszuokdrmzbbi = var1;
         this.owner = var2;
         this.plan = var3;
         this.token = var4;
         this.bbvhynglibkjccemvnd = var6;
         this.bczdfrrzpplawsmbeqy = var8;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public Object owner() {
      return this.owner;
   }

   public biszmqypuacoyxkfxkb.bkctflqpmnptkckehdv bhutnwxorenfsbvvtql() {
      return this.basuepcszuokdrmzbbi;
   }

   public bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw plan() {
      return this.plan;
   }

   public biszmqypuacoyxkfxkb.benumylyzzmtucdkghr bpsxlclqvopdquqblhi() {
      return this.bfmfsliwolvubltrvzb;
   }

   public long token() {
      return this.token;
   }

   public String reason() {
      return this.bhoqwapqimbfmsydqhi;
   }

   public bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw bfkclptrpfnxsrgryap() {
      return this.plan != null && this.index < this.plan.steps().size() ? (bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw)this.plan.steps().get(this.index) : null;
   }

   public int bqbqytwhfhsncymkzdz() {
      return this.index;
   }

   public boolean active() {
      return this.bfmfsliwolvubltrvzb == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.READY
         || this.bfmfsliwolvubltrvzb == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.WAIT_ADMISSION
         || this.bfmfsliwolvubltrvzb == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.WAIT_PREDICTION;
   }

   public bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(
      biszmqypuacoyxkfxkb.bkctflqpmnptkckehdv var1, bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var2, long var3
   ) {
      if (!this.active()) {
         return null;
      } else if (!this.basuepcszuokdrmzbbi.same(var1)) {
         this.bblkobqyldmotsdsxjm("Inventory context changed");
         return null;
      } else if (this.bfmfsliwolvubltrvzb == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.WAIT_ADMISSION) {
         return null;
      } else {
         if (this.bfmfsliwolvubltrvzb == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.WAIT_PREDICTION) {
            if (!this.bfkclptrpfnxsrgryap().after().equals(var2)) {
               this.bblkobqyldmotsdsxjm("Native inventory prediction changed");
               return null;
            }

            this.index++;
            if (this.index == this.plan.steps().size()) {
               this.bfmfsliwolvubltrvzb = biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.SUBMITTED;
               this.bhoqwapqimbfmsydqhi = "Submitted; no server success ACK is assumed";
               return null;
            }

            this.bfmfsliwolvubltrvzb = biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.READY;
            this.bbvhynglibkjccemvnd = var3 + this.bczdfrrzpplawsmbeqy;
         }

         if (!this.bfkclptrpfnxsrgryap().before().equals(var2)) {
            this.bblkobqyldmotsdsxjm("Inventory stacks or cursor changed");
            return null;
         } else {
            return var3 >= this.bbvhynglibkjccemvnd ? this.bfkclptrpfnxsrgryap() : null;
         }
      }
   }

   public boolean bmsiagvvqmtpsklemjm(long var1) {
      if (this.bfmfsliwolvubltrvzb != biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.READY) {
         return false;
      } else {
         this.bfmfsliwolvubltrvzb = biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.WAIT_ADMISSION;
         this.bxkevucpdprmdtmgvca = var1;
         this.bhoqwapqimbfmsydqhi = "Waiting for native admission";
         return true;
      }
   }

   public boolean bxrvlhdblkyivcucihw(long var1) {
      if (this.bfmfsliwolvubltrvzb == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.WAIT_ADMISSION && this.token == var1) {
         this.bfmfsliwolvubltrvzb = biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.WAIT_PREDICTION;
         this.bhoqwapqimbfmsydqhi = "Native click admitted";
         return true;
      } else {
         return false;
      }
   }

   public boolean bobwzwehhhdsnmvhjhg(long var1, long var3) {
      return this.bfmfsliwolvubltrvzb == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.WAIT_ADMISSION && var1 - this.bxkevucpdprmdtmgvca >= var3;
   }

   public void bblkobqyldmotsdsxjm(String var1) {
      this.bfmfsliwolvubltrvzb = biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.ABORTED;
      this.bhoqwapqimbfmsydqhi = var1;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.basuepcszuokdrmzbbi = null;
      this.owner = null;
      this.plan = null;
      this.token = 0L;
      this.bfmfsliwolvubltrvzb = biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.ABORTED;
   }

   public static enum benumylyzzmtucdkghr {
      READY,
      WAIT_ADMISSION,
      WAIT_PREDICTION,
      SUBMITTED,
      ABORTED;
   }

   public record bkctflqpmnptkckehdv(Object player, Object world, Object listener, Object menu, Object screen, int containerId, int selectedSlot) {
      public boolean same(biszmqypuacoyxkfxkb.bkctflqpmnptkckehdv var1) {
         return var1 != null
            && this.player == var1.player
            && this.world == var1.world
            && this.listener == var1.listener
            && this.menu == var1.menu
            && this.screen == var1.screen
            && this.containerId == var1.containerId
            && this.selectedSlot == var1.selectedSlot;
      }
   }
}
