package com.bulletclient.client.module.modules.render;

import net.minecraft.class_638;
import net.minecraft.class_746;

public final class biwzzcptwarlwsbpttu extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static biwzzcptwarlwsbpttu bqofcgprrqpdhxhbpgi;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bddsbkrqufgbpldhzpi = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Magnification", 4.0, 2.0, 8.0, true, 1.0)
   );
   private class_746 bcbanlzcbehjwxgfnpx;
   private class_638 bxasdicpucwsklcpkes;

   public biwzzcptwarlwsbpttu() {
      super(
         "Zoom",
         "Hold your bind to magnify the world. Release to restore your view.",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bqofcgprrqpdhxhbpgi = this;
   }

   @Override
   public boolean bskzrjfcvtzugwlbewp() {
      return true;
   }

   private boolean bctvzwamwaggfowengz() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_18506() == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.method_1493();
   }

   private boolean bgpbqknzszxnduyibqn() {
      return this.bcbanlzcbehjwxgfnpx == this.bxlmatrogqhhngijwkl.field_1724 && this.bxasdicpucwsklcpkes == this.bxlmatrogqhhngijwkl.field_1687;
   }

   @Override
   public void benumylyzzmtucdkghr(boolean var1, boolean var2, boolean var3) {
      boolean var4 = var1 && var3 && this.bctvzwamwaggfowengz();
      if (var2 && (!var4 || this.bcbanlzcbehjwxgfnpx != null && !this.bgpbqknzszxnduyibqn())) {
         this.bsmtgtulcwfvyfyzmlv();
      }

      super.benumylyzzmtucdkghr(var4, var2, var3);
      if (var2 && var4 && this.blnkycjhotsdbmeggss()) {
         this.bcbanlzcbehjwxgfnpx = this.bxlmatrogqhhngijwkl.field_1724;
         this.bxasdicpucwsklcpkes = this.bxlmatrogqhhngijwkl.field_1687;
      } else {
         this.blwkuxudwrzvwhnanhu();
      }
   }

   @Override
   public void bcfzomvgwsgotwxspjc() {
      super.bcfzomvgwsgotwxspjc();
      this.blwkuxudwrzvwhnanhu();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.blwkuxudwrzvwhnanhu();
   }

   private void blwkuxudwrzvwhnanhu() {
      this.bcbanlzcbehjwxgfnpx = null;
      this.bxasdicpucwsklcpkes = null;
   }

   public static float bszckwcugsbsuzhekpq(float var0) {
      biwzzcptwarlwsbpttu var1 = bqofcgprrqpdhxhbpgi;
      if (var1 == null || var1.bcbanlzcbehjwxgfnpx == null || !var1.blnkycjhotsdbmeggss()) {
         return var0;
      } else if (!var1.bgpbqknzszxnduyibqn() || !var1.bctvzwamwaggfowengz()) {
         var1.bsmtgtulcwfvyfyzmlv();
         var1.blwkuxudwrzvwhnanhu();
         return var0;
      } else if (var0 > 0.0F && var0 < 180.0F) {
         double var2 = Math.toRadians(var0) * 0.5;
         return (float)Math.toDegrees(2.0 * Math.atan(Math.tan(var2) / var1.bddsbkrqufgbpldhzpi.bhjfvyxsgudcgswdbor()));
      } else {
         return var0;
      }
   }
}
