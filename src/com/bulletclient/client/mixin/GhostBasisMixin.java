package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan;
import com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv;
import com.bulletclient.client.module.modules.movement.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.buxwgylesshlhtekqng;
import com.bulletclient.client.util.bytazxxurefodcpzjkt;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public class GhostBasisMixin {
   @Unique
   private buxwgylesshlhtekqng.bkctflqpmnptkckehdv bullet$physicalYawFrame;

   @ModifyExpressionValue(
      method = {"method_66282"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_36455()F"
      )},
      require = 1
   )
   private float bullet$physicalHandBobPitch(float value) {
      return bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() ? bdouxrpiozhfqfxdiem.bkbywhjeernwrivvvnq() : value;
   }

   @ModifyExpressionValue(
      method = {"method_66282"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_36454()F"
      )},
      require = 1
   )
   private float bullet$physicalHandBobYaw(float value) {
      if (bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy()) {
         return bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji();
      } else {
         buxwgylesshlhtekqng.bkctflqpmnptkckehdv frame = this.bullet$physicalYawFrame;
         return frame != null ? frame.physicalYaw() : value;
      }
   }

   @Unique
   private void bullet$restorePhysicalYaw(class_746 self) {
      buxwgylesshlhtekqng.bkctflqpmnptkckehdv frame = this.bullet$physicalYawFrame;
      if (frame != null) {
         this.bullet$physicalYawFrame = null;
         self.field_5982 = frame.restoreCopied(self.field_5982);
         self.field_6241 = frame.restoreCopied(self.field_6241);
         self.field_6259 = frame.restoreCopied(self.field_6259);
         self.field_6283 = frame.restoreCopied(self.field_6283);
         self.field_6220 = frame.restoreCopied(self.field_6220);
         self.method_36456(frame.restore(self.method_36454()));
      }
   }

   @Unique
   private void bullet$enterPhysicalYaw(class_746 self) {
      float physicalYaw = self.method_36454();
      if (Float.isFinite(physicalYaw) && Float.isFinite(self.method_36455())) {
         buxwgylesshlhtekqng.bkctflqpmnptkckehdv frame = bdouxrpiozhfqfxdiem.bsxubcxqdnuuobulofm(self, physicalYaw);
         if (frame.nativeYaw() != physicalYaw) {
            this.bullet$physicalYawFrame = frame;
            self.method_36456(frame.nativeYaw());
         }
      }
   }

   @Inject(
      method = {"method_5773"},
      at = {@At("HEAD")}
   )
   private void bullet$enterGhostBasis(CallbackInfo ci) {
      class_746 self = (class_746)this;
      this.bullet$restorePhysicalYaw(self);
      if (self == class_310.method_1551().field_1724) {
         if (bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy()) {
            bdouxrpiozhfqfxdiem.bjgfvduhtzqqfjxgire();
         }

         bdouxrpiozhfqfxdiem.bibtpzeosqcslbgzcnv(self);
         if (bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()) {
            bytazxxurefodcpzjkt.bkctflqpmnptkckehdv look = bdouxrpiozhfqfxdiem.bmztfdbeurnfclgrvxs();
            if (look != null) {
               bdouxrpiozhfqfxdiem.bhchzcpptyvoksmewkr(look.yaw(), look.pitch(), self.method_36454(), self.method_36455());
               self.method_36456(look.yaw());
               self.method_36457(look.pitch());
            }
         } else if (bdouxrpiozhfqfxdiem.bewdaueuxdljglrskec()) {
            float physicalYaw = self.method_36454();
            float pitch = self.method_36455();
            if (Float.isFinite(physicalYaw) && Float.isFinite(pitch)) {
               float yaw = bdouxrpiozhfqfxdiem.bsxubcxqdnuuobulofm(self, physicalYaw).nativeYaw();
               bdouxrpiozhfqfxdiem.bhchzcpptyvoksmewkr(yaw, pitch, physicalYaw, pitch);
               self.method_36456(yaw);
            }
         } else {
            bkctflqpmnptkckehdv autoMace = bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
            if (autoMace != null) {
               autoMace.bwkbdovgdihcydpctbp();
            }

            btaomodwytqnozbssan ghost = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
            if (ghost != null && !self.method_5765() && (!self.method_6128() || ghost.boywyniczxrvimydlrx()) && !self.method_5681()) {
               float yaw = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(ghost.bijbulkryqytymwnzzg());
               float pitch = bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(ghost.bbrhegaptrijiyhlren());
               if (Float.isFinite(yaw) && Float.isFinite(pitch)) {
                  bdouxrpiozhfqfxdiem.bkctflqpmnptkckehdv(yaw, pitch, self.method_36454(), self.method_36455(), ghost);
                  self.method_36456(yaw);
                  self.method_36457(pitch);
               }
            } else {
               this.bullet$enterPhysicalYaw(self);
            }
         }
      }
   }

   @Inject(
      method = {"method_5773"},
      at = {@At("RETURN")}
   )
   private void bullet$leaveGhostBasis(CallbackInfo ci) {
      class_746 self = (class_746)this;

      try {
         bvvjsfohvxmiundfxqx scaffold = bvvjsfohvxmiundfxqx.bnfzgyepmwkfytncqnv();
         if (scaffold != null && scaffold.blnkycjhotsdbmeggss()) {
            try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv context = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("Scaffold")) {
               scaffold.bhlnjkjecynkkuuajfo(self);
            }
         }
      } finally {
         if (bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy()) {
            if (self.field_5982 == bdouxrpiozhfqfxdiem.bmwnpivzwziobrkmugp()) {
               self.field_5982 = bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji();
            }

            if (self.field_6004 == bdouxrpiozhfqfxdiem.bxqfvzmycmxrbmljegc()) {
               self.field_6004 = bdouxrpiozhfqfxdiem.bkbywhjeernwrivvvnq();
            }

            self.method_36456(bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji());
            self.method_36457(bdouxrpiozhfqfxdiem.bkbywhjeernwrivvvnq());
            bdouxrpiozhfqfxdiem.bjgfvduhtzqqfjxgire();
         }

         this.bullet$restorePhysicalYaw(self);
         bdouxrpiozhfqfxdiem.bxhalziuoxdqhqptgba(self);
      }
   }
}
