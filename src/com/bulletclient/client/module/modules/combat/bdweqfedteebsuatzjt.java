package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.MinecraftAttackInvoker;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.bxespupezflugvkonkt;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_1684;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_8956;
import net.minecraft.class_9236;

public final class bdweqfedteebsuatzjt extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bshdkkcfvhlqemrjmlh = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Pearl in flight", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfvkbvrzpkagzdhqsjv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Any direction", false)
   );
   private class_638 bhycbvmsjclzqlyrmmk;
   private final Set<UUID> bblfbdknfxguufzihom = new LinkedHashSet();

   public bdweqfedteebsuatzjt() {
      super(
         "WindChargeDeflect",
         "Hit enemy wind charges under your crosshair",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MACE,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T1_INPUT
      );
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bhycbvmsjclzqlyrmmk != this.bxlmatrogqhhngijwkl.field_1687) {
         this.bhycbvmsjclzqlyrmmk = this.bxlmatrogqhhngijwkl.field_1687;
         this.bblfbdknfxguufzihom.clear();
      }

      com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var1 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
      if (this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bhycbvmsjclzqlyrmmk != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && !com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()
         && !briqjsvflebwnawlima.bwpafkljuwyhygpojzm()
         && (var1 == null || !var1.blnkycjhotsdbmeggss())
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434()
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
         && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var2
         && var2.method_17782() instanceof class_9236 var3
         && var3.method_5805()
         && var3.method_73183() == this.bhycbvmsjclzqlyrmmk
         && !this.bblfbdknfxguufzihom.contains(var3.method_5667())
         && var3.method_24921() != null
         && (!(var3 instanceof class_8956) || var3.field_6012 >= 5)
         && bxespupezflugvkonkt.bkctflqpmnptkckehdv(new class_3966(var3.method_24921()), this.bxlmatrogqhhngijwkl.field_1724)) {
         double var7 = this.bxlmatrogqhhngijwkl.field_1724.method_55755();
         if (!(this.bxlmatrogqhhngijwkl.field_1724.method_33571().method_1025(var2.method_17784()) > var7 * var7)
            && (
               this.bfvkbvrzpkagzdhqsjv.bmwcsftxhkayxvxszyk()
                  || !(var3.method_18798().method_1026(this.bxlmatrogqhhngijwkl.field_1724.method_73189().method_1020(var3.method_73189())) <= 0.0)
            )
            && (
               !this.bshdkkcfvhlqemrjmlh.bmwcsftxhkayxvxszyk()
                  || !this.bhycbvmsjclzqlyrmmk
                     .method_8390(
                        class_1684.class,
                        this.bxlmatrogqhhngijwkl.field_1724.method_5829().method_1014(64.0),
                        var1x -> var1x.method_5805() && var1x.method_24921() == this.bxlmatrogqhhngijwkl.field_1724
                     )
                     .isEmpty()
            )) {
            if (this.bblfbdknfxguufzihom.size() >= 128) {
               this.bblfbdknfxguufzihom.remove(this.bblfbdknfxguufzihom.iterator().next());
            }

            this.bblfbdknfxguufzihom.add(var3.method_5667());
            ((MinecraftAttackInvoker)this.bxlmatrogqhhngijwkl).bullet$invokeStartAttack();
         }
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bhycbvmsjclzqlyrmmk = null;
      this.bblfbdknfxguufzihom.clear();
   }
}
