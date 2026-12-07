package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bvhjllzgioxfpsmuskk;
import java.util.function.Supplier;
import net.minecraft.class_380;
import net.minecraft.class_8538;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_380.class})
public abstract class ReferenceFontTextureMixin {
   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void bullet$trackReferenceAtlas(Supplier<String> name, class_8538 types, boolean colored, CallbackInfo ci) {
      bvhjllzgioxfpsmuskk.bkctflqpmnptkckehdv(name == null ? null : (String)name.get(), ((class_380)this).method_71659());
   }
}
