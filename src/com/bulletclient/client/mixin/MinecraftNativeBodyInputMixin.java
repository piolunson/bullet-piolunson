package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.batqmzqcbmuzfjtbnmu;
import com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.util.btlkvmwzbwvofsdamlm;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({class_310.class})
public class MinecraftNativeBodyInputMixin {
   @WrapMethod(
      method = {"method_1536()Z"}
   )
   private boolean bullet$nativeManualBody(Operation<Boolean> original) {
      if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()) {
         return false;
      } else {
         boolean var3;
         try (btlkvmwzbwvofsdamlm handoff = btlkvmwzbwvofsdamlm.bkjmjamacjgudbugjjn()) {
            if (handoff.bpblymqmeyxppliwbpb()) {
               batqmzqcbmuzfjtbnmu.bjcajsazjcftpjzazsk();
               return false;
            }

            var3 = (Boolean)original.call(new Object[0]);
         }

         return var3;
      }
   }

   @WrapMethod(
      method = {"method_1590(Z)V"}
   )
   private void bullet$nativeBodyContinuation(boolean held, Operation<Void> original) {
      if (!bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()) {
         try (btlkvmwzbwvofsdamlm handoff = btlkvmwzbwvofsdamlm.bzabxccfmtvhlygaguo(held)) {
            original.call(new Object[]{held});
         }
      }
   }
}
