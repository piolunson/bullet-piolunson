package com.bulletclient.client.compat.anubis.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2338;
import net.minecraft.class_2680;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv extends com.bulletclient.client.compat.anubis.event.bfxqezogxjgsojjjzvw {
   public static final com.bulletclient.client.compat.anubis.event.bvgzgwrclrwtmyyzdmz<bkctflqpmnptkckehdv> TYPE = new com.bulletclient.client.compat.anubis.event.bvgzgwrclrwtmyyzdmz<>(
      "BlockUpdateEvent"
   );
   public class_2338 bxwubizsxerxvvgyccx;
   public class_2680 bcelhfldkdfsqcoxrsm;
   public class_2680 bxgooclidzwohpzvqfu;
   private static final bkctflqpmnptkckehdv bqfdzjdbqrgtldncdbv = new bkctflqpmnptkckehdv();

   private bkctflqpmnptkckehdv() {
   }

   public static void benumylyzzmtucdkghr(class_2338 var0, class_2680 var1, class_2680 var2) {
      if (TYPE.bvdpwmeksstpuskuqac()) {
         bqfdzjdbqrgtldncdbv.bxwubizsxerxvvgyccx = var0;
         bqfdzjdbqrgtldncdbv.bcelhfldkdfsqcoxrsm = var1;
         bqfdzjdbqrgtldncdbv.bxgooclidzwohpzvqfu = var2;

         try {
            TYPE.bvvjsfohvxmiundfxqx(bqfdzjdbqrgtldncdbv);
         } finally {
            bqfdzjdbqrgtldncdbv.bxwubizsxerxvvgyccx = null;
            bqfdzjdbqrgtldncdbv.bcelhfldkdfsqcoxrsm = null;
            bqfdzjdbqrgtldncdbv.bxgooclidzwohpzvqfu = null;
         }
      }
   }
}
