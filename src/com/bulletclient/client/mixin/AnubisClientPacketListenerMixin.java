package com.bulletclient.client.mixin;

import com.bulletclient.client.compat.anubis.bridge.bkctflqpmnptkckehdv;
import net.minecraft.class_10264;
import net.minecraft.class_2604;
import net.minecraft.class_2622;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2639;
import net.minecraft.class_2645;
import net.minecraft.class_2649;
import net.minecraft.class_2651;
import net.minecraft.class_2653;
import net.minecraft.class_2663;
import net.minecraft.class_2664;
import net.minecraft.class_2666;
import net.minecraft.class_2672;
import net.minecraft.class_2675;
import net.minecraft.class_2676;
import net.minecraft.class_2678;
import net.minecraft.class_2684;
import net.minecraft.class_2703;
import net.minecraft.class_2708;
import net.minecraft.class_2716;
import net.minecraft.class_2724;
import net.minecraft.class_2726;
import net.minecraft.class_2739;
import net.minecraft.class_2744;
import net.minecraft.class_2765;
import net.minecraft.class_2767;
import net.minecraft.class_2775;
import net.minecraft.class_3944;
import net.minecraft.class_4273;
import net.minecraft.class_5903;
import net.minecraft.class_5904;
import net.minecraft.class_634;
import net.minecraft.class_6682;
import net.minecraft.class_7439;
import net.minecraft.class_7828;
import net.minecraft.class_8042;
import net.minecraft.class_8143;
import net.minecraft.class_9834;
import net.minecraft.class_9835;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class AnubisClientPacketListenerMixin {
   @Inject(
      method = {"method_11157(Lnet/minecraft/class_2708;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundPlayerPositionPacket(class_2708 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_39025(Lnet/minecraft/class_6682;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundSetSimulationDistancePacket(class_6682 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_20203(Lnet/minecraft/class_4273;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundSetChunkCacheRadiusPacket(class_4273 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_11155(Lnet/minecraft/class_2684;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundMoveEntityPacket(class_2684 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_64553(Lnet/minecraft/class_10264;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundEntityPositionSyncPacket(class_10264 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_11139(Lnet/minecraft/class_2726;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundRotateHeadPacket(class_2726 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_11093(Lnet/minecraft/class_2739;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundSetEntityDataPacket(class_2739 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_11148(Lnet/minecraft/class_2663;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundEntityEventPacket(class_2663 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_11112(Lnet/minecraft/class_2604;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundAddEntityPacket(class_2604 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_11095(Lnet/minecraft/class_2716;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundRemoveEntitiesPacket(class_2716 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_11136(Lnet/minecraft/class_2626;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundBlockUpdatePacket(class_2626 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_11100(Lnet/minecraft/class_2637;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundSectionBlocksUpdatePacket(class_2637 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_11150(Lnet/minecraft/class_2775;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundTakeItemEntityPacket(class_2775 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_49034(Lnet/minecraft/class_8143;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundDamageEventPacket(class_8143 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_11151(Lnet/minecraft/class_2744;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void rankmc$beforeClientboundSetEquipmentPacket(class_2744 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(packet, this);
   }

   @Inject(
      method = {"method_34083(Lnet/minecraft/class_5904;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundSetTitleTextPacket(class_5904 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_34082(Lnet/minecraft/class_5903;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundSetSubtitleTextPacket(class_5903 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11120(Lnet/minecraft/class_2678;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundLoginPacket(class_2678 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11112(Lnet/minecraft/class_2604;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundAddEntityPacket(class_2604 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11093(Lnet/minecraft/class_2739;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundSetEntityDataPacket(class_2739 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_64553(Lnet/minecraft/class_10264;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundEntityPositionSyncPacket(class_10264 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11155(Lnet/minecraft/class_2684;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundMoveEntityPacket(class_2684 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11139(Lnet/minecraft/class_2726;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundRotateHeadPacket(class_2726 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11095(Lnet/minecraft/class_2716;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundRemoveEntitiesPacket(class_2716 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11100(Lnet/minecraft/class_2637;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundSectionBlocksUpdatePacket(class_2637 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11128(Lnet/minecraft/class_2672;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundLevelChunkWithLightPacket(class_2672 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11107(Lnet/minecraft/class_2666;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundForgetLevelChunkPacket(class_2666 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11136(Lnet/minecraft/class_2626;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundBlockUpdatePacket(class_2626 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11150(Lnet/minecraft/class_2775;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundTakeItemEntityPacket(class_2775 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_43596(Lnet/minecraft/class_7439;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundSystemChatPacket(class_7439 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11148(Lnet/minecraft/class_2663;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundEntityEventPacket(class_2663 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_49034(Lnet/minecraft/class_8143;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundDamageEventPacket(class_8143 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11117(Lnet/minecraft/class_2724;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundRespawnPacket(class_2724 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11124(Lnet/minecraft/class_2664;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundExplodePacket(class_2664 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_17587(Lnet/minecraft/class_3944;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundOpenScreenPacket(class_3944 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11109(Lnet/minecraft/class_2653;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundContainerSetSlotPacket(class_2653 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_61187(Lnet/minecraft/class_9834;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundSetCursorItemPacket(class_9834 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_61188(Lnet/minecraft/class_9835;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundSetPlayerInventoryPacket(class_9835 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11153(Lnet/minecraft/class_2649;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundContainerSetContentPacket(class_2649 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11094(Lnet/minecraft/class_2622;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundBlockEntityDataPacket(class_2622 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11131(Lnet/minecraft/class_2651;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundContainerSetDataPacket(class_2651 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11151(Lnet/minecraft/class_2744;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundSetEquipmentPacket(class_2744 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11102(Lnet/minecraft/class_2645;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundContainerClosePacket(class_2645 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11081(Lnet/minecraft/class_2639;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundCommandSuggestionsPacket(class_2639 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_45725(Lnet/minecraft/class_7828;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundPlayerInfoRemovePacket(class_7828 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11113(Lnet/minecraft/class_2703;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundPlayerInfoUpdatePacket(class_2703 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11146(Lnet/minecraft/class_2767;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundSoundPacket(class_2767 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11125(Lnet/minecraft/class_2765;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundSoundEntityPacket(class_2765 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11077(Lnet/minecraft/class_2675;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundLevelParticlesPacket(class_2675 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_11143(Lnet/minecraft/class_2676;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundLightUpdatePacket(class_2676 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_39025(Lnet/minecraft/class_6682;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundSetSimulationDistancePacket(class_6682 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_48294(Lnet/minecraft/class_8042;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundBundlePacket(class_8042 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }
}
