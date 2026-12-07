package com.bulletclient.client.compat.anubis.module.impl.render;

import com.bulletclient.client.compat.anubis.event.impl.bdyoawrbljahdmcyqqi;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.function.LongPredicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1109;
import net.minecraft.class_1297;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2636;
import net.minecraft.class_2680;
import net.minecraft.class_310;

@Environment(EnvType.CLIENT)
public final class bvvjsfohvxmiundfxqx
   extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv
   implements com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv {
   private static final String bjsceqmzflobbzujxir = "Spawner";
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bsqafeoeuhmxsjskyty = this.bkctflqpmnptkckehdv(
      "sound", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Sound", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bfwtfpzqwwylnxoqkua = this.bkctflqpmnptkckehdv(
      "render", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Render", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm bazsxlcholqyqnzmdva = this.bkctflqpmnptkckehdv(
      "color", new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm("Color", -587246251)
   );
   private final com.bulletclient.client.compat.anubis.esp.bfxqezogxjgsojjjzvw bnnvtkkpgrwsqxyoqjp = new com.bulletclient.client.compat.anubis.esp.bfxqezogxjgsojjjzvw(
      (var1, var2) -> (S)this.bkctflqpmnptkckehdv(var1, var2), "Outline", 0.1F, 256.0F
   );
   private final com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv bcapuiisspcdqzbopkq = new com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv(
      new com.bulletclient.client.compat.anubis.esp.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw() {
         @Override
         public int bvgzgwrclrwtmyyzdmz(Object var1) {
            return bvvjsfohvxmiundfxqx.this.bazsxlcholqyqnzmdva.bvvnfqgeosrpuksupcb();
         }

         @Override
         public int bssjifcbliuubueddkh(Object var1) {
            return 0;
         }
      }, () -> class_310.method_1551().field_1687 == null ? null : class_310.method_1551().field_1687.method_27983()
   );
   private final LongOpenHashSet bkhbvphxajnabtyylvk = new LongOpenHashSet();

   public bvvjsfohvxmiundfxqx() {
      super(
         "spawner-notifier",
         "Spawner Notifier",
         "Scans chunks for mob spawners and highlights them.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bmptaypabtwkqrzonfw
      );
      this.brxpnmzptdkxjeztnus();
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this);
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.benumylyzzmtucdkghr(this);
      this.bcapuiisspcdqzbopkq.bupjcdexpmkvgzzrtxp();
      this.bkhbvphxajnabtyylvk.clear();
   }

   @Override
   public boolean bkctflqpmnptkckehdv(class_2680 var1) {
      return var1.method_27852(class_2246.field_10260);
   }

   @Override
   public void bkctflqpmnptkckehdv(long var1, class_2680 var3) {
      this.bcapuiisspcdqzbopkq.benumylyzzmtucdkghr(var1, "Spawner");
      if (this.bkhbvphxajnabtyylvk.add(var1)) {
         this.bfxqezogxjgsojjjzvw(class_2338.method_10092(var1));
      }
   }

   @Override
   public void brtrqdjaojhkiehriqq(long var1) {
      this.bcapuiisspcdqzbopkq.bkctflqpmnptkckehdv(var1);
   }

   @Override
   public void bobwzwehhhdsnmvhjhg() {
      this.bcapuiisspcdqzbopkq.bupjcdexpmkvgzzrtxp();
      this.bkhbvphxajnabtyylvk.clear();
   }

   @Override
   public void benumylyzzmtucdkghr(long var1, LongPredicate var3) {
      this.bcapuiisspcdqzbopkq.bkctflqpmnptkckehdv(var1, var3);
   }

   private void bfxqezogxjgsojjjzvw(class_2338 var1) {
      class_310 var2 = class_310.method_1551();
      if (this.bcegkuhgrmydzajylsm()) {
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, bkctflqpmnptkckehdv(var2, var1));
      }

      if (this.bsqafeoeuhmxsjskyty.bmwcsftxhkayxvxszyk() && var2.field_1724 != null && var2.field_1687 != null) {
         var2.method_1483().method_4873(class_1109.method_4757(com.bulletclient.client.compat.anubis.bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx, 1.0F, 1.0F));
      }
   }

   private static com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_310 var0, class_2338 var1) {
      String var2 = benumylyzzmtucdkghr(var0, var1);
      com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var3 = var2 == null
         ? com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Unknown")
         : com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().brtrqdjaojhkiehriqq(var2);
      var3.bgwhwihbukxgcmfkmlw(" spawner ")
         .bvgzgwrclrwtmyyzdmz("found")
         .bgwhwihbukxgcmfkmlw(" at ")
         .bkctflqpmnptkckehdv(var1.method_10263(), var1.method_10264(), var1.method_10260());
      if (var0.field_1724 != null) {
         long var4 = Math.round(var0.field_1724.method_73189().method_1022(class_243.method_24953(var1)));
         var3.bgwhwihbukxgcmfkmlw(" (").bgwhwihbukxgcmfkmlw(var4 + "m").bgwhwihbukxgcmfkmlw(")");
      }

      return var3;
   }

   private static String benumylyzzmtucdkghr(class_310 var0, class_2338 var1) {
      class_2586 var2;
      if (var0.field_1687 != null && (var2 = var0.field_1687.method_8321(var1)) instanceof class_2636) {
         class_2636 var3 = (class_2636)var2;
         class_1297 var4 = var3.method_11390().method_8283(var0.field_1687, var1);
         return var4 == null ? null : var4.method_5864().method_5897().getString();
      } else {
         return null;
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onRender3D(bdyoawrbljahdmcyqqi var1) {
      if (this.bfwtfpzqwwylnxoqkua.bmwcsftxhkayxvxszyk()) {
         this.bcapuiisspcdqzbopkq.bkctflqpmnptkckehdv(var1, this.bnnvtkkpgrwsqxyoqjp);
      }
   }
}
