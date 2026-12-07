package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.btktsyzjpevueiiqpxe;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bjribsytoelitunvykw;
import com.bulletclient.client.util.bobizisocmaoizclpec;
import com.bulletclient.client.util.busbuyzahblgicbusjp;
import com.bulletclient.client.util.bxjghkznnnepmfnhrcp;
import net.minecraft.class_10042;
import net.minecraft.class_1309;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_922.class})
public class ChamsMixin {
   @Unique
   private static final class_2960 BULLET$FLAT_SKIN = class_2960.method_60655("bullet-client", "textures/white.png");

   @Inject(
      method = {"method_62355(Lnet/minecraft/class_1309;Lnet/minecraft/class_10042;F)V"},
      at = {@At("TAIL")}
   )
   private void bullet$tagChams(class_1309 entity, class_10042 state, float partialTick, CallbackInfo ci) {
      bobizisocmaoizclpec own = (bobizisocmaoizclpec)state;
      busbuyzahblgicbusjp.bkctflqpmnptkckehdv appearance = bjribsytoelitunvykw.benumylyzzmtucdkghr(entity, partialTick);
      own.bullet$setChamsColor(0);
      own.bullet$setChamsAppearance(appearance);
      own.bullet$setChamsRenderSnapshot(appearance == null ? null : bjribsytoelitunvykw.bkctflqpmnptkckehdv(state));
      btktsyzjpevueiiqpxe fire = btktsyzjpevueiiqpxe.beumdmriyshdxgmwads();
      int core = fire == null ? 0 : fire.bmsiagvvqmtpsklemjm(entity);
      int rim = fire == null ? 0 : fire.bxrvlhdblkyivcucihw(entity);
      boolean rimSolid = fire != null && fire.bfvetngqcrixcpdfqqy();
      float rimScale = fire == null ? 1.06F : fire.bfjjypwovlhhlhedsfa();
      boolean stamp = false;
      boolean solidFill = false;
      int halo = 0;
      int haloLayers = 0;
      float haloScale = 1.12F;
      float occluded = 1.0F;
      bobizisocmaoizclpec tagged = (bobizisocmaoizclpec)state;
      tagged.bullet$setGhostColor(core);
      tagged.bullet$setRimColor(rim);
      tagged.bullet$setRimSolid(rimSolid);
      tagged.bullet$setRimScale(rimScale);
      tagged.bullet$setGhostStamp(stamp);
      tagged.bullet$setGhostSolid(solidFill);
      tagged.bullet$setGhostOccluded(occluded);
      tagged.bullet$setHaloColor(halo);
      tagged.bullet$setHaloLayers(haloLayers);
      tagged.bullet$setHaloScale(haloScale);
   }

   @Inject(
      method = {"method_62484"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$modelTint(class_10042 state, CallbackInfoReturnable<Integer> cir) {
      if (bxjghkznnnepmfnhrcp.bzczwtgioeqvyxrgpkr()) {
         cir.setReturnValue(bxjghkznnnepmfnhrcp.color());
      }
   }

   @Inject(
      method = {"method_24302(Lnet/minecraft/class_10042;ZZZ)Lnet/minecraft/class_1921;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$emissiveType(class_10042 state, boolean bodyVisible, boolean translucent, boolean glowing, CallbackInfoReturnable<class_1921> cir) {
      if (bxjghkznnnepmfnhrcp.bzczwtgioeqvyxrgpkr()) {
         class_1921 ghost;
         if (!bxjghkznnnepmfnhrcp.bfrbcjsmldtmrmijycz()) {
            ghost = bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
               BULLET$FLAT_SKIN, bxjghkznnnepmfnhrcp.boqcaczyihwafulhhfx(), bxjghkznnnepmfnhrcp.brswpjtgkwlthmocnpm()
            );
         } else if (bxjghkznnnepmfnhrcp.boqcaczyihwafulhhfx()) {
            ghost = bgcwxjkavapwgrndxbe.brtrqdjaojhkiehriqq(BULLET$FLAT_SKIN);
         } else {
            ghost = bgcwxjkavapwgrndxbe.bgwhwihbukxgcmfkmlw(BULLET$FLAT_SKIN);
         }

         cir.setReturnValue(ghost);
      }
   }
}
