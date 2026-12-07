package com.bulletclient.client.util;

import java.util.List;

public final class brdfxyarnwqpfjhpsor {
   private brdfxyarnwqpfjhpsor.bkctflqpmnptkckehdv bkehsxxejyuxunhuegs;
   private List<bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv> targets = List.of();
   private int bdkcyvtfndylczspiqg;
   private boolean budgetExhausted;

   public boolean bkctflqpmnptkckehdv(brdfxyarnwqpfjhpsor.bkctflqpmnptkckehdv var1, List<bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv> var2) {
      return this.bkehsxxejyuxunhuegs != null && this.bkehsxxejyuxunhuegs.same(var1) && this.targets.equals(var2);
   }

   public void benumylyzzmtucdkghr(brdfxyarnwqpfjhpsor.bkctflqpmnptkckehdv var1, List<bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv> var2) {
      if (var1 != null
         && var2 != null
         && !var2.isEmpty()
         && var2.size() <= 16
         && !var2.stream().anyMatch(var1x -> var1x == null || !var1.volume().contains(var1x))) {
         this.bupjcdexpmkvgzzrtxp();
         this.bkehsxxejyuxunhuegs = var1;
         this.targets = List.copyOf(var2);
      } else {
         throw new IllegalArgumentException("Retain one to sixteen targets inside the current excavation volume");
      }
   }

   public boolean bxwbeinnouzmmqpryqu() {
      return this.bkehsxxejyuxunhuegs != null && this.bdkcyvtfndylczspiqg < this.targets.size();
   }

   public bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv bfsrhvuryitbghjnnkw() {
      return this.bxwbeinnouzmmqpryqu() ? (bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv)this.targets.get(this.bdkcyvtfndylczspiqg) : null;
   }

   public int bddizxthqzbygbmkjvf() {
      return this.bxwbeinnouzmmqpryqu() ? this.bdkcyvtfndylczspiqg + 1 : this.targets.size();
   }

   public int size() {
      return this.targets.size();
   }

   public boolean budgetExhausted() {
      return this.budgetExhausted;
   }

   public void bcychykbhkvhpabaqdh(boolean var1) {
      if (!this.bxwbeinnouzmmqpryqu()) {
         throw new IllegalStateException("No retained route target is pending");
      } else {
         this.budgetExhausted |= var1;
         this.bdkcyvtfndylczspiqg++;
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bkehsxxejyuxunhuegs = null;
      this.targets = List.of();
      this.bdkcyvtfndylczspiqg = 0;
      this.budgetExhausted = false;
   }

   public record bkctflqpmnptkckehdv(
      Object world, Object player, Object connection, bgkpnddqulluguzvmfg volume, int clearCount, double eyeX, double eyeY, double eyeZ
   ) {
      public bkctflqpmnptkckehdv(
         Object world, Object player, Object connection, bgkpnddqulluguzvmfg volume, int clearCount, double eyeX, double eyeY, double eyeZ
      ) {
         if (world != null
            && player != null
            && connection != null
            && volume != null
            && clearCount >= 0
            && clearCount <= volume.size()
            && Double.isFinite(eyeX)
            && Double.isFinite(eyeY)
            && Double.isFinite(eyeZ)) {
            this.world = world;
            this.player = player;
            this.connection = connection;
            this.volume = volume;
            this.clearCount = clearCount;
            this.eyeX = eyeX;
            this.eyeY = eyeY;
            this.eyeZ = eyeZ;
         } else {
            throw new IllegalArgumentException("A current finite excavation route context is required");
         }
      }

      public boolean same(brdfxyarnwqpfjhpsor.bkctflqpmnptkckehdv var1) {
         return var1 != null
            && this.world == var1.world
            && this.player == var1.player
            && this.connection == var1.connection
            && this.volume == var1.volume
            && this.clearCount == var1.clearCount
            && Double.compare(this.eyeX, var1.eyeX) == 0
            && Double.compare(this.eyeY, var1.eyeY) == 0
            && Double.compare(this.eyeZ, var1.eyeZ) == 0;
      }
   }
}
