package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import net.minecraft.class_12206;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class bkctflqpmnptkckehdv extends bvgzgwrclrwtmyyzdmz implements AutoCloseable {
   private static final Logger budshfuqbmhgtprrlxz = LoggerFactory.getLogger(bkctflqpmnptkckehdv.class);
   private final com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv bvktgilrsiccjhfstjj;
   private final com.bulletclient.client.util.sky.bkctflqpmnptkckehdv braybnprxuquzqdqvyy = new com.bulletclient.client.util.sky.bkctflqpmnptkckehdv();
   private boolean bbqlidjfinmgdhtzjbm;
   private boolean bzhkndmmbkjlwxupdht;
   private boolean byeukgstjarhbhuphqn;
   private int bcqefhuquqichaybpko;
   private int bvxsqdtiiyerrauqkpm;
   private float yaw = -14.0F;
   private float pitch = 22.0F;

   public bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv var1) {
      this.bvktgilrsiccjhfstjj = var1;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 240;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return 280;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var1,
         this.x,
         this.y,
         this.bwubobsbbfussgcskut,
         this.bhfuvhyftwmtzjuykhj,
         9,
         bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts,
         bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts,
         bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc()
      );
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, var2, "Sky preview", this.x + 8, this.y + 10, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc);
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
         var1, var2, this.bbqlidjfinmgdhtzjbm ? "Play" : "Pause", this.x + this.bwubobsbbfussgcskut - 8, this.y + 10, bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
      );
      com.bulletclient.client.util.sky.bduerghvnfxovuowvek var5 = this.bvktgilrsiccjhfstjj.bjirxafcufauqzhtrcc();
      int var6 = this.x + 5;
      int var7 = this.y + 43;
      int var8 = Math.max(1, this.bwubobsbbfussgcskut - 10);
      int var9 = Math.max(1, this.bhfuvhyftwmtzjuykhj - 65);
      if (!this.byeukgstjarhbhuphqn) {
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var6, var7, var8, var9);

         try {
            class_310 var10 = class_310.method_1551();
            long var11 = var10.field_1687 == null ? 18000L : var10.field_1687.method_8532();
            float var13 = var10.field_1687 != null && this.bvktgilrsiccjhfstjj.bbdtuwbgarlpztfgaxf()
               ? (Float)var10.field_1773.method_19418().method_75756().method_75689(class_12206.field_64344, 0.0F) * 2.0F
               : -1.0F;
            int var14 = var13 >= 0.0F ? (Integer)var10.field_1773.method_19418().method_75756().method_75689(class_12206.field_63746, 0.0F) : 0;
            Matrix3x2fStack var15 = var1.method_51448();
            double var16 = var10.method_22683().method_4495() * Math.max(Math.hypot(var15.m00(), var15.m01()), Math.hypot(var15.m10(), var15.m11()));
            this.braybnprxuquzqdqvyy
               .bkctflqpmnptkckehdv(
                  var1,
                  var5,
                  this.bvktgilrsiccjhfstjj.bppcmjrmxvophcgjrur(var11),
                  var13,
                  var14,
                  var6,
                  var7,
                  var8,
                  var9,
                  var16,
                  this.yaw,
                  this.pitch,
                  this.bbqlidjfinmgdhtzjbm
               );
         } catch (RuntimeException var21) {
            this.byeukgstjarhbhuphqn = true;
            budshfuqbmhgtprrlxz.error("Ambience preview could not render", var21);
         } finally {
            bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
         }
      }

      String var23 = var5.skybox() ? var5.effect() : (var5.fog().visible() ? "Fog only" : "Vanilla sky");
      String var24 = !this.byeukgstjarhbhuphqn && !this.braybnprxuquzqdqvyy.bfxhjrtpuheenalrgqj()
         ? var23 + (var5.skybox() && this.braybnprxuquzqdqvyy.bgdmyyhgabooefufodl() ? " - preparing sky" : " - live settings")
         : "Preview unavailable";
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, var2, var24, this.x + 8, this.y + 27, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(
         var1, var2, "Drag to look around", this.x, this.bwubobsbbfussgcskut, this.y + this.bhfuvhyftwmtzjuykhj - 14, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
      );
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 != 0) {
         return false;
      } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + this.bwubobsbbfussgcskut - 45, this.y + 5, 40, 19)) {
         this.bbqlidjfinmgdhtzjbm = !this.bbqlidjfinmgdhtzjbm;
         return true;
      } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + 5, this.y + 43, this.bwubobsbbfussgcskut - 10, this.bhfuvhyftwmtzjuykhj - 65)) {
         this.bzhkndmmbkjlwxupdht = true;
         this.bcqefhuquqichaybpko = var1;
         this.bvxsqdtiiyerrauqkpm = var2;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void bgwhohbsujpuiemlvcw(int var1, int var2) {
      if (this.bzhkndmmbkjlwxupdht) {
         this.yaw = (this.yaw + (var1 - this.bcqefhuquqichaybpko) * 0.4F) % 360.0F;
         this.pitch = Math.clamp(this.pitch - (var2 - this.bvxsqdtiiyerrauqkpm) * 0.35F, -70.0F, 85.0F);
         this.bcqefhuquqichaybpko = var1;
         this.bvxsqdtiiyerrauqkpm = var2;
      }

      super.bgwhohbsujpuiemlvcw(var1, var2);
   }

   @Override
   public void bjuvotlyyzjjymyspgr() {
      this.bzhkndmmbkjlwxupdht = false;
      super.bjuvotlyyzjjymyspgr();
   }

   public void close() {
      this.bjuvotlyyzjjymyspgr();
      this.braybnprxuquzqdqvyy.close();
   }
}
