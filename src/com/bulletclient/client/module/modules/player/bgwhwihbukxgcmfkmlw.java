package com.bulletclient.client.module.modules.player;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.class_1297;
import net.minecraft.class_638;
import net.minecraft.class_745;
import net.minecraft.class_746;
import net.minecraft.class_1297.class_5529;

public final class bgwhwihbukxgcmfkmlw extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bgwhwihbukxgcmfkmlw brwszrcziehaxfwlter;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhjphzmtmeqwgfsjiue = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Copy Gear", true)
   );
   private class_638 bsgjhcgcrotdlheiueq;
   private class_745 bqojmupdgfemprjgqxh;

   public bgwhwihbukxgcmfkmlw() {
      super(
         "Fake Player",
         "Spawns a local practice player at your position",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      brwszrcziehaxfwlter = this;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.btxykcrfqkgyotvisbe();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bgeiebrnztdibzhrxhs();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bqojmupdgfemprjgqxh == null || this.bsgjhcgcrotdlheiueq != this.bxlmatrogqhhngijwkl.field_1687 || this.bqojmupdgfemprjgqxh.method_31481()) {
         this.bgeiebrnztdibzhrxhs();
         if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
            this.bsgjhcgcrotdlheiueq = this.bxlmatrogqhhngijwkl.field_1687;
            class_746 var1 = this.bxlmatrogqhhngijwkl.field_1724;
            this.bqojmupdgfemprjgqxh = new class_745(this.bsgjhcgcrotdlheiueq, new GameProfile(UUID.randomUUID(), "Practice"));
            int var2 = -2000000;

            while (this.bsgjhcgcrotdlheiueq.method_8469(var2) != null) {
               var2--;
            }

            this.bqojmupdgfemprjgqxh.method_5838(var2);
            this.bqojmupdgfemprjgqxh.method_5808(var1.method_23317(), var1.method_23318(), var1.method_23321(), var1.method_36454(), var1.method_36455());
            this.bqojmupdgfemprjgqxh.method_5847(var1.method_5791());
            this.bqojmupdgfemprjgqxh.method_6033(this.bqojmupdgfemprjgqxh.method_6063());
            if (this.bhjphzmtmeqwgfsjiue.bmwcsftxhkayxvxszyk()) {
               this.bqojmupdgfemprjgqxh.method_31548().method_7377(var1.method_31548());
            }

            this.bsgjhcgcrotdlheiueq.method_53875(this.bqojmupdgfemprjgqxh);
         }
      }
   }

   private void bgeiebrnztdibzhrxhs() {
      if (this.bsgjhcgcrotdlheiueq != null
         && this.bqojmupdgfemprjgqxh != null
         && this.bsgjhcgcrotdlheiueq.method_8469(this.bqojmupdgfemprjgqxh.method_5628()) == this.bqojmupdgfemprjgqxh) {
         this.bsgjhcgcrotdlheiueq.method_2945(this.bqojmupdgfemprjgqxh.method_5628(), class_5529.field_26999);
      }

      this.bsgjhcgcrotdlheiueq = null;
      this.bqojmupdgfemprjgqxh = null;
   }

   public static boolean bvadtgpruvqrxlsqmkd(class_1297 var0) {
      bgwhwihbukxgcmfkmlw var1 = brwszrcziehaxfwlter;
      return var1 != null && var1.bqojmupdgfemprjgqxh != null && var1.bqojmupdgfemprjgqxh == var0;
   }

   public static boolean bxlraztmllphwtpnrkh(class_1297 var0) {
      if (!bvadtgpruvqrxlsqmkd(var0)) {
         return false;
      } else {
         brwszrcziehaxfwlter.bqojmupdgfemprjgqxh.field_6235 = 10;
         return true;
      }
   }
}
