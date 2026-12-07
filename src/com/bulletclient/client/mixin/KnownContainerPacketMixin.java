package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bmzoigbiecumonpxmfm;
import com.bulletclient.client.util.bytteyvhngibwugnnoe;
import net.minecraft.class_2649;
import net.minecraft.class_2653;
import net.minecraft.class_3944;
import net.minecraft.class_634;
import net.minecraft.class_9835;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class KnownContainerPacketMixin {
   @Inject(
      method = {"method_17587"},
      at = {@At("TAIL")}
   )
   private void bullet$observeMenu(class_3944 packet, CallbackInfo callback) {
      bytteyvhngibwugnnoe.bkctflqpmnptkckehdv(packet);
   }

   @Inject(
      method = {"method_11153"},
      at = {@At("TAIL")}
   )
   private void bullet$observeContents(class_2649 packet, CallbackInfo callback) {
      bytteyvhngibwugnnoe.bkctflqpmnptkckehdv(packet);
      bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv((class_634)this, packet);
   }

   @Inject(
      method = {"method_11109"},
      at = {@At("TAIL")}
   )
   private void bullet$observeSlot(class_2653 packet, CallbackInfo callback) {
      bytteyvhngibwugnnoe.bkctflqpmnptkckehdv(packet);
      bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv((class_634)this, packet);
   }

   @Inject(
      method = {"method_61188"},
      at = {@At("TAIL")}
   )
   private void bullet$observePlayerSlot(class_9835 packet, CallbackInfo callback) {
      bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv((class_634)this, packet);
   }
}
