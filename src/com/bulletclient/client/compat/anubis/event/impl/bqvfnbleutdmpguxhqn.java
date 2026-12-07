package com.bulletclient.client.compat.anubis.event.impl;

import java.util.function.BooleanSupplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2596;

@Environment(EnvType.CLIENT)
public final class bqvfnbleutdmpguxhqn extends com.bulletclient.client.compat.anubis.event.bfxqezogxjgsojjjzvw implements Runnable {
   public static final com.bulletclient.client.compat.anubis.event.bhxqotgssmnhsolyerz<bqvfnbleutdmpguxhqn> TYPE = new com.bulletclient.client.compat.anubis.event.bhxqotgssmnhsolyerz<>(
      "PacketReceiveEvent", bqvfnbleutdmpguxhqn::new, 1024
   );
   public class_2596<?> bvnzeoacxveukyzsydh;
   private BooleanSupplier bogltrkimytylbnqqve;

   private bqvfnbleutdmpguxhqn() {
   }

   public static void brtrqdjaojhkiehriqq(class_2596<?> var0) {
      bkctflqpmnptkckehdv(var0, null);
   }

   public static void bkctflqpmnptkckehdv(class_2596<?> var0, BooleanSupplier var1) {
      if (TYPE.bylqppvrivjcegolaag()) {
         bqvfnbleutdmpguxhqn var2 = TYPE.bhobugchdsaaunxcako.bprnrggxkjavxdbroxw();
         var2.bvnzeoacxveukyzsydh = var0;
         var2.bogltrkimytylbnqqve = var1;
         if (!com.bulletclient.client.compat.anubis.event.bvvjsfohvxmiundfxqx.bqxsflxqfxassmhtdkz.benumylyzzmtucdkghr(var2)) {
            var2.bekojfbgwtaepmklxhk();
         }
      }
   }

   public void run() {
      try {
         if (this.bogltrkimytylbnqqve == null || this.bogltrkimytylbnqqve.getAsBoolean()) {
            TYPE.bvvjsfohvxmiundfxqx(this);
            TYPE.bkctflqpmnptkckehdv(this);
            return;
         }
      } finally {
         this.bekojfbgwtaepmklxhk();
      }
   }

   public void bmmkgxmjvlxlvmqsszn() {
      this.bekojfbgwtaepmklxhk();
   }

   private void bekojfbgwtaepmklxhk() {
      this.bvnzeoacxveukyzsydh = null;
      this.bogltrkimytylbnqqve = null;
      TYPE.bhobugchdsaaunxcako.bfxqezogxjgsojjjzvw(this);
   }
}
