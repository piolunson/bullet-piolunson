package com.bulletclient.client.util;

public final class bxanmmhnpahbrczmxmt {
   public static final int bybwxzhpmfmcmkveaka = 8;
   public static final int bgncdmkzxtvkmqdzozq = 4;
   private bxanmmhnpahbrczmxmt.benumylyzzmtucdkghr bvntqmurrvvjxkbaijs;
   private bxanmmhnpahbrczmxmt.bkctflqpmnptkckehdv buzutdpmbedxirqkrug;
   private int bwbyvisublgmvyyzzxt;
   private long bvsgcrkzdiuulsikgqe;
   private boolean bmewudjppvulffzqpbs;
   private boolean bakfjezdlzcjcimpvpv;
   private boolean bacrwngqapvnqrkdglo;
   private boolean bvbcjabpggwnjtajigb;
   private boolean bekpfmifqktakvoovbg;
   private boolean behvxiitztutrsivjqx;

   public boolean bkctflqpmnptkckehdv(
      bxanmmhnpahbrczmxmt.benumylyzzmtucdkghr var1, bxanmmhnpahbrczmxmt.bkctflqpmnptkckehdv var2, int var3, long var4, boolean var6, boolean var7
   ) {
      if (!this.active() && var1 != null && var1.valid() && var2 != null && var4 >= 0L && (var3 >= 0 && var3 < 9 || var3 == 40)) {
         this.bvntqmurrvvjxkbaijs = var1;
         this.buzutdpmbedxirqkrug = var2;
         this.bwbyvisublgmvyyzzxt = var3;
         this.bvsgcrkzdiuulsikgqe = var4;
         this.bmewudjppvulffzqpbs = var6;
         this.bakfjezdlzcjcimpvpv = var7;
         this.bacrwngqapvnqrkdglo = this.bvbcjabpggwnjtajigb = this.bekpfmifqktakvoovbg = this.behvxiitztutrsivjqx = false;
         return true;
      } else {
         return false;
      }
   }

   public boolean active() {
      return this.bvntqmurrvvjxkbaijs != null;
   }

   public void bkctflqpmnptkckehdv(bxanmmhnpahbrczmxmt.benumylyzzmtucdkghr var1, bxanmmhnpahbrczmxmt.bkctflqpmnptkckehdv var2, boolean var3, long var4) {
      if (this.bkctflqpmnptkckehdv(var1, var4) && this.buzutdpmbedxirqkrug.equals(var2)) {
         this.bacrwngqapvnqrkdglo = true;
         this.bvbcjabpggwnjtajigb = var3 != this.bmewudjppvulffzqpbs;
      }
   }

   public void bkctflqpmnptkckehdv(bxanmmhnpahbrczmxmt.benumylyzzmtucdkghr var1, int var2, boolean var3, boolean var4, long var5) {
      if (this.bkctflqpmnptkckehdv(var1, var5) && var2 == this.bwbyvisublgmvyyzzxt) {
         this.bekpfmifqktakvoovbg = true;
         this.behvxiitztutrsivjqx = this.bmewudjppvulffzqpbs ? var4 : var3;
      }
   }

   public boolean confirmed() {
      return this.active()
         && this.bacrwngqapvnqrkdglo
         && this.bvbcjabpggwnjtajigb
         && (!this.bakfjezdlzcjcimpvpv || this.bekpfmifqktakvoovbg && this.behvxiitztutrsivjqx);
   }

   public boolean bfohbwvyecykoggyrai(long var1) {
      return this.active()
         && this.bjxdqckuiesknxsfats(var1) >= 4L
         && this.bacrwngqapvnqrkdglo
         && this.bekpfmifqktakvoovbg
         && (!this.bvbcjabpggwnjtajigb || !this.behvxiitztutrsivjqx);
   }

   public boolean bckkgzckssokflycpoy(long var1) {
      return this.active() && (var1 < this.bvsgcrkzdiuulsikgqe || this.bjxdqckuiesknxsfats(var1) >= 8L);
   }

   private boolean bkctflqpmnptkckehdv(bxanmmhnpahbrczmxmt.benumylyzzmtucdkghr var1, long var2) {
      return this.active() && this.bvntqmurrvvjxkbaijs.same(var1) && var2 >= this.bvsgcrkzdiuulsikgqe && !this.bckkgzckssokflycpoy(var2);
   }

   private long bjxdqckuiesknxsfats(long var1) {
      return var1 < this.bvsgcrkzdiuulsikgqe ? Long.MAX_VALUE : var1 - this.bvsgcrkzdiuulsikgqe;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bvntqmurrvvjxkbaijs = null;
      this.buzutdpmbedxirqkrug = null;
      this.bwbyvisublgmvyyzzxt = -1;
      this.bvsgcrkzdiuulsikgqe = 0L;
      this.bmewudjppvulffzqpbs = this.bakfjezdlzcjcimpvpv = this.bacrwngqapvnqrkdglo = this.bvbcjabpggwnjtajigb = this.bekpfmifqktakvoovbg = this.behvxiitztutrsivjqx = false;
   }

   public record benumylyzzmtucdkghr(Object player, Object world, Object listener, Object connection, Object menu) {
      public boolean valid() {
         return this.player != null && this.world != null && this.listener != null && this.connection != null && this.menu != null;
      }

      public boolean same(bxanmmhnpahbrczmxmt.benumylyzzmtucdkghr var1) {
         return var1 != null
            && this.player == var1.player
            && this.world == var1.world
            && this.listener == var1.listener
            && this.connection == var1.connection
            && this.menu == var1.menu;
      }
   }

   public record bkctflqpmnptkckehdv(int x, int y, int z) {
   }
}
