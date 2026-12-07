package com.bulletclient.client.compat.anubis.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;

@Environment(EnvType.CLIENT)
public final class bhchzcpptyvoksmewkr extends com.bulletclient.client.compat.anubis.event.bkctflqpmnptkckehdv {
   public static final com.bulletclient.client.compat.anubis.event.benumylyzzmtucdkghr<bhchzcpptyvoksmewkr> TYPE = new com.bulletclient.client.compat.anubis.event.benumylyzzmtucdkghr<>(
      "PlayerAttackEntityEvent"
   );
   public class_1297 bwtmjyoodldjlwlvais;
   private static final bhchzcpptyvoksmewkr bmltgtyahuzmwdhcvsh = new bhchzcpptyvoksmewkr();

   private bhchzcpptyvoksmewkr() {
   }

   public static boolean benumylyzzmtucdkghr(class_1297 var0) {
      if (!TYPE.bvdpwmeksstpuskuqac()) {
         return false;
      } else {
         bmltgtyahuzmwdhcvsh.bwtmjyoodldjlwlvais = var0;
         bmltgtyahuzmwdhcvsh.bzujzkwqutjsgvveokp();
         TYPE.bvvjsfohvxmiundfxqx(bmltgtyahuzmwdhcvsh);
         boolean var1 = bmltgtyahuzmwdhcvsh.batqmzqcbmuzfjtbnmu();
         bmltgtyahuzmwdhcvsh.bwtmjyoodldjlwlvais = null;
         return var1;
      }
   }
}
