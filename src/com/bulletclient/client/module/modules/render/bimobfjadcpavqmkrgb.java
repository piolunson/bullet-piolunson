package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.util.bbaokxrkmhukiplygmo;
import com.bulletclient.client.util.bmyfemfxfasanleibfs;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_4184;
import org.joml.Matrix4f;

public final class bimobfjadcpavqmkrgb extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bimobfjadcpavqmkrgb bzwicmtjofdgoieflec;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhdlkmnqpeusahachpm = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Strength", 1.0, 0.0, 1.5, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpgnvsujnlhvdgddekb = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Exposure", 16.0, 2.0, 32.0, true, 1.0)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bomovaljjdzacekebft = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Blur", 24.0, 2.0, 64.0, true, 1.0)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bgupznsytfwdfwpqqoa = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Quality", "Balanced", "Fast", "Balanced", "High")
   );
   private final bbaokxrkmhukiplygmo bizqqbwbmjclraxjuhz = new bbaokxrkmhukiplygmo();
   private boolean bvatinmmureukmzmfsl;

   public bimobfjadcpavqmkrgb() {
      super(
         "MotionBlur",
         "Smooth camera motion with a sharp hand and HUD",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bzwicmtjofdgoieflec = this;
      this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Motion Blur Revision", "motion_blur_revision", 2.0, 0.0, 2.0, true, 1.0), () -> false
      );
   }

   public static RenderPipeline booiybztoymqkkafmnm() {
      return bbaokxrkmhukiplygmo.pipeline();
   }

   public static void bkctflqpmnptkckehdv(class_4184 var0, Matrix4f var1, Matrix4f var2) {
      bimobfjadcpavqmkrgb var3 = bzwicmtjofdgoieflec;
      if (var3 != null && var3.blnkycjhotsdbmeggss() && !var3.bvatinmmureukmzmfsl) {
         class_243 var4 = var0.method_71156();
         var3.bizqqbwbmjclraxjuhz
            .bkctflqpmnptkckehdv(
               var3.bxlmatrogqhhngijwkl.field_1687,
               var0.method_19331(),
               var3.bxlmatrogqhhngijwkl.field_1690.method_31044(),
               var2,
               var1,
               var4.field_1352,
               var4.field_1351,
               var4.field_1350
            );
      }
   }

   public static void bwgxbwumvrtziiufqyd() {
      if (bzwicmtjofdgoieflec != null) {
         bzwicmtjofdgoieflec.bekojfbgwtaepmklxhk();
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bvatinmmureukmzmfsl = false;
      this.bizqqbwbmjclraxjuhz.bekojfbgwtaepmklxhk();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bekojfbgwtaepmklxhk();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bxlmatrogqhhngijwkl.field_1687 == null || this.bxlmatrogqhhngijwkl.field_1724 == null) {
         this.bekojfbgwtaepmklxhk();
      }
   }

   public void brkwxcdpesihpzixbgg() {
      if (this.blnkycjhotsdbmeggss()
         && !this.bvatinmmureukmzmfsl
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()) {
         int var1 = this.bgupznsytfwdfwpqqoa.bzasaihdbjxonxhsoky("Fast") ? 9 : (this.bgupznsytfwdfwpqqoa.bzasaihdbjxonxhsoky("High") ? 25 : 17);

         try {
            this.bizqqbwbmjclraxjuhz
               .bkctflqpmnptkckehdv(
                  this.bxlmatrogqhhngijwkl,
                  this.bhdlkmnqpeusahachpm.bhjfvyxsgudcgswdbor(),
                  this.bpgnvsujnlhvdgddekb.bhjfvyxsgudcgswdbor(),
                  this.bomovaljjdzacekebft.bhjfvyxsgudcgswdbor(),
                  com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.btktsyzjpevueiiqpxe(var1)
               );
         } catch (RuntimeException var3) {
            this.bvatinmmureukmzmfsl = true;
            this.bekojfbgwtaepmklxhk();
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Motion Blur render setup failed: " + var3.getClass().getSimpleName());
            this.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470("[Bullet] Motion Blur paused: render setup failed."), false);
         }
      } else {
         this.bizqqbwbmjclraxjuhz.bfnovcydpakgdbvmmtz();
      }
   }

   public void bekojfbgwtaepmklxhk() {
      this.bizqqbwbmjclraxjuhz.bekojfbgwtaepmklxhk();
   }
}
