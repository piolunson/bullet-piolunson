package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import java.util.ArrayList;
import java.util.List;

public interface btaomodwytqnozbssan {
   List<btaomodwytqnozbssan> bfpnkqqyjwpoobfuafa = new ArrayList();

   static void bkctflqpmnptkckehdv(btaomodwytqnozbssan var0) {
      bfpnkqqyjwpoobfuafa.add(var0);
   }

   static btaomodwytqnozbssan bzmsllbjpgwqjcipvyo() {
      if (briqjsvflebwnawlima.active()) {
         return null;
      } else {
         btaomodwytqnozbssan var0 = null;

         for (int var1 = 0; var1 < bfpnkqqyjwpoobfuafa.size(); var1++) {
            btaomodwytqnozbssan var2 = (btaomodwytqnozbssan)bfpnkqqyjwpoobfuafa.get(var1);
            if (var2.bfnsuzvcsbyccduijpu() && (var0 == null || var2.bpgdohrmawfvejvhjpy() > var0.bpgdohrmawfvejvhjpy())) {
               var0 = var2;
            }
         }

         return var0;
      }
   }

   static btaomodwytqnozbssan bkctflqpmnptkckehdv(bwyxqucrouvbvtureoc var0) {
      return var0 == null ? bzmsllbjpgwqjcipvyo() : var0.bhzfnyqukgwuzvpwkpy();
   }

   boolean bfnsuzvcsbyccduijpu();

   default boolean boywyniczxrvimydlrx() {
      return false;
   }

   default boolean bkppqgcphdhhprnbave() {
      return false;
   }

   float bijbulkryqytymwnzzg();

   float bbrhegaptrijiyhlren();

   int bpgdohrmawfvejvhjpy();
}
