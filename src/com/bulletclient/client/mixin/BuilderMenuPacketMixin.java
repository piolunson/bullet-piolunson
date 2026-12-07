package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bzjtgsqmhfsoakmwffy;
import net.minecraft.class_2649;
import net.minecraft.class_2651;
import net.minecraft.class_2653;
import net.minecraft.class_3944;
import net.minecraft.class_634;
import net.minecraft.class_9834;
import net.minecraft.class_9835;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class BuilderMenuPacketMixin {
   @Inject(
      method = {"method_17587"},
      at = {@At("TAIL")}
   )
   private void bullet$builderMenuOpen(class_3944 packet, CallbackInfo ci) {
      bzjtgsqmhfsoakmwffy.bvgzgwrclrwtmyyzdmz(this, packet.method_17592());
   }

   @Inject(
      method = {"method_11153"},
      at = {@At("TAIL")}
   )
   private void bullet$builderMenuContent(class_2649 packet, CallbackInfo ci) {
      bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr(this, packet.comp_3837(), packet.comp_3838(), packet.comp_3839(), packet.comp_3840());
   }

   @Inject(
      method = {"method_11131"},
      at = {@At("TAIL")}
   )
   private void bullet$builderMenuData(class_2651 packet, CallbackInfo ci) {
      bzjtgsqmhfsoakmwffy.bkctflqpmnptkckehdv(this, packet.method_11448(), packet.method_11445(), packet.method_11446());
   }

   @Inject(
      method = {"method_11109"},
      at = {@At("TAIL")}
   )
   private void bullet$builderMenuSlot(class_2653 packet, CallbackInfo ci) {
      bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr(this, packet.method_11452(), packet.method_37439(), packet.method_11450(), packet.method_11449());
   }

   @Inject(
      method = {"method_61187"},
      at = {@At("TAIL")}
   )
   private void bullet$builderMenuCursor(class_9834 packet, CallbackInfo ci) {
      bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr(this, packet.comp_2890());
   }

   @Inject(
      method = {"method_61188"},
      at = {@At("TAIL")}
   )
   private void bullet$builderPlayerSlot(class_9835 packet, CallbackInfo ci) {
      bzjtgsqmhfsoakmwffy.bfxqezogxjgsojjjzvw(this, packet.comp_2891(), packet.comp_2892());
   }
}
