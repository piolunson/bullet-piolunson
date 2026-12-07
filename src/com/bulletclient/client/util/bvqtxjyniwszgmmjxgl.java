package com.bulletclient.client.util;

import java.util.function.BooleanSupplier;

public final class bvqtxjyniwszgmmjxgl {
   private bvqtxjyniwszgmmjxgl() {
   }

   public static final class benumylyzzmtucdkghr {
      private final BooleanSupplier binoisowdlmwnqzlxeq;
      private int bxyyfwejfymipibeozy;
      private boolean blocked;

      public benumylyzzmtucdkghr(BooleanSupplier var1) {
         this.binoisowdlmwnqzlxeq = var1;
      }

      public boolean bskzrjfcvtzugwlbewp(int var1) {
         while (!this.blocked && this.bxyyfwejfymipibeozy < var1) {
            if (!this.binoisowdlmwnqzlxeq.getAsBoolean()) {
               this.blocked = true;
            } else {
               this.bxyyfwejfymipibeozy++;
            }
         }

         return var1 <= this.bxyyfwejfymipibeozy;
      }
   }

   public static final class bkctflqpmnptkckehdv implements BooleanSupplier {
      private final BooleanSupplier bgrmdivnqbacihbikfm;
      private boolean blvgbsljudjsrgoglik;
      private boolean bdvwykqeznyaganmxey;

      public bkctflqpmnptkckehdv(BooleanSupplier var1) {
         this.bgrmdivnqbacihbikfm = var1;
      }

      public boolean getAsBoolean() {
         if (!this.blvgbsljudjsrgoglik) {
            this.bdvwykqeznyaganmxey = this.bgrmdivnqbacihbikfm.getAsBoolean();
            this.blvgbsljudjsrgoglik = true;
         }

         return this.bdvwykqeznyaganmxey;
      }
   }
}
