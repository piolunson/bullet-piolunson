package com.bulletclient.client.compat.anubis.event;

import com.bulletclient.client.util.bmyfemfxfasanleibfs;
import java.util.Map;
import java.util.WeakHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
final class btktsyzjpevueiiqpxe {
   private static final int bpoprtrqzpqessmnhjs = 4;
   private static final int bdfnjbzvbabjyfsolbg = 256;
   private static final Map<btewvctgzwuxdhjclwb<?>, Integer> beheuaxlkpyhciqcmqx = new WeakHashMap();

   private btktsyzjpevueiiqpxe() {
   }

   static synchronized void bvvjsfohvxmiundfxqx(btewvctgzwuxdhjclwb<?> var0) {
      beheuaxlkpyhciqcmqx.remove(var0);
   }

   static synchronized void bobwzwehhhdsnmvhjhg() {
      beheuaxlkpyhciqcmqx.clear();
   }

   static synchronized void bkctflqpmnptkckehdv(btewvctgzwuxdhjclwb<?> var0, bfxqezogxjgsojjjzvw var1, Exception var2) {
      if (beheuaxlkpyhciqcmqx.size() >= 256 && !beheuaxlkpyhciqcmqx.containsKey(var0)) {
         beheuaxlkpyhciqcmqx.clear();
      }

      int var4 = (Integer)beheuaxlkpyhciqcmqx.merge(var0, 1, Integer::sum);
      String var3 = var0 != null && var0.owner() != null ? var0.owner().getClass().getName() : "<static>";
      if (var4 <= 4) {
         bmyfemfxfasanleibfs.bufurxtobovjmmsizvo(
            "[Bullet/Donut] Listener threw (failure #"
               + var4
               + "): owner="
               + var3
               + " event="
               + var1.getClass().getSimpleName()
               + " stage="
               + (var0 == null ? "<unknown>" : var0.stage())
               + " priority="
               + (var0 == null ? "<unknown>" : var0.priority())
         );
         bmyfemfxfasanleibfs.bufurxtobovjmmsizvo(var2.toString());
      } else if (var4 % 256 == 0) {
         bmyfemfxfasanleibfs.bufurxtobovjmmsizvo(
            "[Bullet/Donut] Listener still failing (" + var4 + " total): owner=" + var3 + " event=" + var1.getClass().getSimpleName() + ": " + var2
         );
      }
   }
}
