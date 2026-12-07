package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bdyoawrbljahdmcyqqi extends bvgzgwrclrwtmyyzdmz {
   private static final double bhfcfzqscxzablkwqtj = 6.2E8;
   private static final long bbzjulkudenkchwbidl = 3200000000L;
   private static final int bhkkeqgjjzftickberl = 20;
   private final com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp beyjmilmzvakffisfgc;
   private long boxynpjrxdjnaiuaens = System.nanoTime();
   private double bboaqxferffjtvdssxw;
   private boolean bdvrpsdjumehcgdnczj = true;
   private boolean bdcefbyywjumrnldagc;
   private int bcqefhuquqichaybpko;
   private int bvxsqdtiiyerrauqkpm;
   private float pitch;
   private float yaw;

   public bdyoawrbljahdmcyqqi(com.bulletclient.client.module.modules.render.bupjcdexpmkvgzzrtxp var1) {
      this.beyjmilmzvakffisfgc = var1;
      this.bboaqxferffjtvdssxw = var1.bvyqlazrwgwlaklooaz();
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 272;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return 320;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      bvkwmhzeisgjkjysjrl.bssjifcbliuubueddkh(
         var1,
         this.x,
         this.y,
         this.bwubobsbbfussgcskut,
         this.bhfuvhyftwmtzjuykhj,
         bxlrbwggitbjmynjyzm.bwktssblxjidiusrrdb,
         bxlrbwggitbjmynjyzm.bzkjhjyquffghlsqylo
      );
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var2, "Hand preview", this.x + 12, this.y + 12, bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao());
      bvkwmhzeisgjkjysjrl.bqvfnbleutdmpguxhqn(var1, var2, "Drag to rotate", this.x + this.bwubobsbbfussgcskut - 12, this.y + 12, -4673602);
      int var5 = this.x + 3;
      int var6 = this.y + 31;
      int var7 = this.bwubobsbbfussgcskut - 6;
      int var8 = this.bpmajrzbjwcbsvtddmt() - var6 - 4;
      long var9 = System.nanoTime();
      if (var9 - this.boxynpjrxdjnaiuaens >= 3200000000L) {
         this.bboaqxferffjtvdssxw = this.beyjmilmzvakffisfgc.bvyqlazrwgwlaklooaz();
         this.boxynpjrxdjnaiuaens = var9;
      }

      double var11 = (var9 - this.boxynpjrxdjnaiuaens) * this.bboaqxferffjtvdssxw / 6.2E8;
      float var13 = var11 < 1.0 ? (float)var11 : 0.0F;
      double var14 = var9 % 60000000000L / 1.0E9;
      float var16 = (float)Math.sin(var14 * Math.PI / 2.0) * 0.017F;
      float var17 = (float)Math.cos(var14 * Math.PI) * 0.015F;
      if (!com.bulletclient.client.ui.bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(
         var1, this.beyjmilmzvakffisfgc, var13, this.bdvrpsdjumehcgdnczj, this.pitch, this.yaw, var16, var17, var5, var6, var7, var8
      )) {
         bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(var1, var2, "Models unavailable", var5, var7, var6 + var8 / 2, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml);
      }

      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var1,
         var2,
         this.beyjmilmzvakffisfgc.bivxhckfviugjioackl().label(),
         this.x + 12,
         this.bpmajrzbjwcbsvtddmt() + 6,
         bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
      );
      this.bkctflqpmnptkckehdv(
         var1, var2, this.bdvrpsdjumehcgdnczj ? "FX on" : "FX off", this.x + this.bwubobsbbfussgcskut - 118, 46, this.bdvrpsdjumehcgdnczj, var3, var4
      );
      this.bkctflqpmnptkckehdv(var1, var2, "Swing", this.x + this.bwubobsbbfussgcskut - 66, 54, false, var3, var4);
   }

   private int bpmajrzbjwcbsvtddmt() {
      return this.y + this.bhfuvhyftwmtzjuykhj - 34;
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, String var3, int var4, int var5, boolean var6, int var7, int var8) {
      int var9 = this.bpmajrzbjwcbsvtddmt();
      boolean var10 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var7, var8, var4, var9, var5, 20);
      int var11 = !var10 && !var6 ? 352321535 : bxlrbwggitbjmynjyzm.accent();
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var1, var4, var9, var5, 20, 5, bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts, bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts, var11
      );
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(
         var1, var2, var3, var4, var5, var9 + 6, !var10 && !var6 ? bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc : bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
      );
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      boolean var4 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var1, var2, this.x + 3, this.y + 31, this.bwubobsbbfussgcskut - 6, this.bpmajrzbjwcbsvtddmt() - this.y - 35
      );
      if (var3 == 1 && var4) {
         this.pitch = this.yaw = 0.0F;
         return true;
      } else if (var3 != 0) {
         return false;
      } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + this.bwubobsbbfussgcskut - 118, this.bpmajrzbjwcbsvtddmt(), 46, 20)) {
         this.bdvrpsdjumehcgdnczj = !this.bdvrpsdjumehcgdnczj;
         return true;
      } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + this.bwubobsbbfussgcskut - 66, this.bpmajrzbjwcbsvtddmt(), 54, 20)) {
         this.bboaqxferffjtvdssxw = this.beyjmilmzvakffisfgc.bvyqlazrwgwlaklooaz();
         this.boxynpjrxdjnaiuaens = System.nanoTime();
         return true;
      } else if (var4) {
         this.bdcefbyywjumrnldagc = true;
         this.bcqefhuquqichaybpko = var1;
         this.bvxsqdtiiyerrauqkpm = var2;
         return true;
      } else {
         return false;
      }
   }

   public boolean bevffpasdvocwfswozj() {
      return this.bdcefbyywjumrnldagc;
   }

   @Override
   public void bgwhohbsujpuiemlvcw(int var1, int var2) {
      if (this.bdcefbyywjumrnldagc) {
         this.yaw = Math.clamp(this.yaw + (var1 - this.bcqefhuquqichaybpko) * 0.27F, -10.0F, 10.0F);
         this.pitch = Math.clamp(this.pitch + (var2 - this.bvxsqdtiiyerrauqkpm) * 0.27F, -8.0F, 8.0F);
         this.bcqefhuquqichaybpko = var1;
         this.bvxsqdtiiyerrauqkpm = var2;
      }
   }

   @Override
   public void bjuvotlyyzjjymyspgr() {
      this.bdcefbyywjumrnldagc = false;
   }
}
