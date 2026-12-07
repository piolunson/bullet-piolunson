package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bvaostvfijgvljikbyh;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2680;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_4076;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_4597.class_4598;

public final class bxdqzobyltkxlokvcvp extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bovdbhawcxtipibyjbp = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 8.0, 3.0, 12.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsocvitctycsnqpzoxv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true)
   );
   private final bvaostvfijgvljikbyh buufaecsyptoqrvhuep = new bvaostvfijgvljikbyh();

   public bxdqzobyltkxlokvcvp() {
      super(
         "HoleESP",
         "Highlights loaded single-block obsidian and bedrock holes",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CRYSTAL,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.buufaecsyptoqrvhuep.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.buufaecsyptoqrvhuep.bobwzwehhhdsnmvhjhg();
   }

   public void bahraerkqpwqtvjctou() {
      if (!this.blnkycjhotsdbmeggss()
         || !this.buufaecsyptoqrvhuep
            .bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.method_1562(), this.bxlmatrogqhhngijwkl.field_1724)) {
         this.buufaecsyptoqrvhuep.bobwzwehhhdsnmvhjhg();
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.buufaecsyptoqrvhuep
         .bssjifcbliuubueddkh(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.method_1562(), this.bxlmatrogqhhngijwkl.field_1724)) {
         class_2338 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_24515();
         this.buufaecsyptoqrvhuep
            .bkctflqpmnptkckehdv(
               new bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687),
               var1.method_10263(),
               var1.method_10264(),
               var1.method_10260(),
               this.bovdbhawcxtipibyjbp.bgchnprwtirmjdwzuhn(),
               256
            );
      }
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.buufaecsyptoqrvhuep
         .bssjifcbliuubueddkh(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.method_1562(), this.bxlmatrogqhhngijwkl.field_1724)) {
         bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bsocvitctycsnqpzoxv.bmwcsftxhkayxvxszyk());
         bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(false);
         class_2338 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_24515();
         class_4587 var3 = var1.matrices();
         class_4598 var4 = (class_4598)var1.consumers();

         for (bvaostvfijgvljikbyh.benumylyzzmtucdkghr var6 : this.buufaecsyptoqrvhuep
            .bkctflqpmnptkckehdv(
               new bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687),
               var2.method_10263(),
               var2.method_10264(),
               var2.method_10260(),
               this.bovdbhawcxtipibyjbp.bgchnprwtirmjdwzuhn()
            )) {
            bvaostvfijgvljikbyh.bfxqezogxjgsojjjzvw var7 = var6.position();
            class_238 var8 = new class_238(var7.x() + 0.02, var7.y() + 0.015, var7.z() + 0.02, var7.x() + 0.98, var7.y() + 0.12, var7.z() + 0.98);
            if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var8)) {
               int var9 = var6.safety() == bvaostvfijgvljikbyh.bvvjsfohvxmiundfxqx.BEDROCK ? 5629578 : 16759637;
               bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var3, var4, var8, 939524096 | var9);
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var3, var4, var8, -620756992 | var9, 1.5F);
            }
         }
      }
   }

   private static final class bkctflqpmnptkckehdv implements bvaostvfijgvljikbyh.bsxubcxqdnuuobulofm {
      private final class_638 btimiuttoazbjrrmlfi;
      private final Map<Long, class_2818> buknvhrxzfplzrftugs = new HashMap();
      private final class_2339 blagmcidlonceibfnoa = new class_2339();

      private bkctflqpmnptkckehdv(class_638 var1) {
         this.btimiuttoazbjrrmlfi = var1;
      }

      private class_2818 biwzzcptwarlwsbpttu(int var1, int var2) {
         int var3 = class_4076.method_18675(var1);
         int var4 = class_4076.method_18675(var2);
         long var5 = (long)var3 << 32 | var4 & 4294967295L;
         if (!this.buknvhrxzfplzrftugs.containsKey(var5)) {
            this.buknvhrxzfplzrftugs.put(var5, this.btimiuttoazbjrrmlfi.method_2935().method_2857(var3, var4, class_2806.field_12803, false));
         }

         return (class_2818)this.buknvhrxzfplzrftugs.get(var5);
      }

      @Override
      public boolean bsnsgoscledcgljnroo(int var1, int var2) {
         return this.biwzzcptwarlwsbpttu(var1, var2) != null;
      }

      @Override
      public bvaostvfijgvljikbyh.bkctflqpmnptkckehdv bmxhdmsyyewusypwexs(int var1, int var2, int var3) {
         class_2818 var4 = this.biwzzcptwarlwsbpttu(var1, var3);
         if (var4 != null && var2 >= this.minY() && var2 < this.bttqquscpdvdungcqpv()) {
            class_2680 var5 = var4.method_8320(this.blagmcidlonceibfnoa.method_10103(var1, var2, var3));
            if (var5.method_27852(class_2246.field_9987)) {
               return bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.BEDROCK;
            } else if (var5.method_27852(class_2246.field_10540)) {
               return bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.OBSIDIAN;
            } else {
               return var5.method_26215() && var5.method_26227().method_15769()
                  ? bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.AIR
                  : bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.OTHER;
            }
         } else {
            return bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.OTHER;
         }
      }

      @Override
      public int minY() {
         return this.btimiuttoazbjrrmlfi.method_31607();
      }

      @Override
      public int bttqquscpdvdungcqpv() {
         return this.btimiuttoazbjrrmlfi.method_31607() + this.btimiuttoazbjrrmlfi.method_31605();
      }
   }
}
