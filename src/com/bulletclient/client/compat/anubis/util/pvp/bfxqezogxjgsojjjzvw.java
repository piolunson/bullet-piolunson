package com.bulletclient.client.compat.anubis.util.pvp;

import com.bulletclient.client.compat.anubis.module.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw;
import com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import net.minecraft.class_310;

public final class bfxqezogxjgsojjjzvw {
   private static bkctflqpmnptkckehdv bigjymcbvfatzkisakq;
   private static Object brtrqdjaojhkiehriqq;
   private static Object bqvfnbleutdmpguxhqn;
   private static Object bvgzgwrclrwtmyyzdmz;
   private static int bwifmgrvlwuvclayism;
   private static final btaomodwytqnozbssan bsumddixxysifxhusmn = new btaomodwytqnozbssan() {
      @Override
      public boolean bfnsuzvcsbyccduijpu() {
         return bfxqezogxjgsojjjzvw.valid();
      }

      @Override
      public float bijbulkryqytymwnzzg() {
         return bfxqezogxjgsojjjzvw.bigjymcbvfatzkisakq == null ? 0.0F : bfxqezogxjgsojjjzvw.bigjymcbvfatzkisakq.yaw();
      }

      @Override
      public float bbrhegaptrijiyhlren() {
         return bfxqezogxjgsojjjzvw.bigjymcbvfatzkisakq == null ? 0.0F : bfxqezogxjgsojjjzvw.bigjymcbvfatzkisakq.pitch();
      }

      @Override
      public int bpgdohrmawfvejvhjpy() {
         return 8;
      }
   };

   private bfxqezogxjgsojjjzvw() {
   }

   public static void bkctflqpmnptkckehdv(bkctflqpmnptkckehdv var0) {
      class_310 var1 = class_310.method_1551();
      bgwhwihbukxgcmfkmlw var2 = bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(bgwhwihbukxgcmfkmlw.class);
      if (var0 != null
         && var2 != null
         && var2.blnkycjhotsdbmeggss()
         && var1.method_18854()
         && var1.field_1724 != null
         && var1.field_1687 != null
         && var1.method_1562() != null
         && Float.isFinite(var0.yaw())
         && Float.isFinite(var0.pitch())) {
         brtrqdjaojhkiehriqq = var1.field_1724;
         bqvfnbleutdmpguxhqn = var1.field_1687;
         bvgzgwrclrwtmyyzdmz = var1.method_1562();
         bwifmgrvlwuvclayism = var1.field_1724.field_6012;
         bigjymcbvfatzkisakq = new bkctflqpmnptkckehdv(
            bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(var0.yaw()), bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(Math.max(-90.0F, Math.min(90.0F, var0.pitch())))
         );
      }
   }

   private static boolean valid() {
      class_310 var0 = class_310.method_1551();
      bgwhwihbukxgcmfkmlw var1 = bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(bgwhwihbukxgcmfkmlw.class);
      if (bigjymcbvfatzkisakq != null
         && var1 != null
         && var1.blnkycjhotsdbmeggss()
         && var0.field_1724 == brtrqdjaojhkiehriqq
         && var0.field_1687 == bqvfnbleutdmpguxhqn
         && var0.method_1562() == bvgzgwrclrwtmyyzdmz
         && var0.field_1724 != null
         && var0.field_1724.field_6012 >= bwifmgrvlwuvclayism
         && var0.field_1724.field_6012 - bwifmgrvlwuvclayism <= 2) {
         return true;
      } else {
         btewvctgzwuxdhjclwb();
         return false;
      }
   }

   public static bkctflqpmnptkckehdv bmwraxgyuiwnbsjnghv() {
      float var0 = bdouxrpiozhfqfxdiem.bwleoywiofjzywbxvum();
      float var1 = bdouxrpiozhfqfxdiem.bjbxqmevnksivfxyfda();
      return Float.isFinite(var0) && Float.isFinite(var1) ? new bkctflqpmnptkckehdv(var0, var1) : null;
   }

   public static void btewvctgzwuxdhjclwb() {
      bigjymcbvfatzkisakq = null;
      bvgzgwrclrwtmyyzdmz = null;
      bqvfnbleutdmpguxhqn = null;
      brtrqdjaojhkiehriqq = null;
      bwifmgrvlwuvclayism = 0;
   }

   static {
      btaomodwytqnozbssan.bkctflqpmnptkckehdv(bsumddixxysifxhusmn);
   }
}
