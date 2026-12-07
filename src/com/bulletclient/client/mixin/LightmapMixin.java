package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.bhxqotgssmnhsolyerz;
import com.bulletclient.client.util.sky.bhchzcpptyvoksmewkr;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_310;
import net.minecraft.class_7172;
import net.minecraft.class_765;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_765.class})
public class LightmapMixin {
   @ModifyExpressionValue(
      method = {"method_3313"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_765;field_4135:Z",
         opcode = 180
      )}
   )
   private boolean bullet$refreshLightmap(boolean vanilla) {
      return bhchzcpptyvoksmewkr.bxxahpbipmllcftmlok(bhxqotgssmnhsolyerz.bxxahpbipmllcftmlok(vanilla));
   }

   @ModifyArg(
      method = {"method_3313"},
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;",
         ordinal = 6
      ),
      index = 0
   )
   private float bullet$gamma(float vanilla) {
      return bhchzcpptyvoksmewkr.biwzzcptwarlwsbpttu(vanilla, bhxqotgssmnhsolyerz.bmxhdmsyyewusypwexs(vanilla));
   }

   @ModifyArg(
      method = {"method_3313"},
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;",
         ordinal = 3
      ),
      index = 0
   )
   private float bullet$nightVision(float vanilla) {
      return bhchzcpptyvoksmewkr.bprnrggxkjavxdbroxw(bhxqotgssmnhsolyerz.bprnrggxkjavxdbroxw(vanilla));
   }

   @ModifyArg(
      method = {"method_3313"},
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;",
         ordinal = 4
      ),
      index = 0
   )
   private float bullet$darkness(float vanilla) {
      return bhxqotgssmnhsolyerz.bdmvtagzavpyabgrtov(vanilla);
   }

   @ModifyArg(
      method = {"method_3313"},
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;",
         ordinal = 5
      ),
      index = 0
   )
   private float bullet$bossDarkness(float vanilla) {
      return bhxqotgssmnhsolyerz.bdmvtagzavpyabgrtov(vanilla);
   }

   @ModifyExpressionValue(
      method = {"method_3313"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_66279(Lnet/minecraft/class_6880;F)F"
      )}
   )
   private float bullet$darknessGamma(float vanilla) {
      return bhxqotgssmnhsolyerz.bdmvtagzavpyabgrtov(vanilla);
   }

   @ModifyArg(
      method = {"method_3313"},
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putVec3(Lorg/joml/Vector3fc;)Lcom/mojang/blaze3d/buffers/Std140Builder;",
         ordinal = 1
      ),
      index = 0
   )
   private Vector3fc bullet$nightPalette(Vector3fc vanilla) {
      return bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv(vanilla);
   }

   @WrapOperation(
      method = {"method_3313"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_7172;method_41753()Ljava/lang/Object;"
      )}
   )
   private Object bullet$environmentGamma(class_7172<?> option, Operation<Object> original) {
      Object value = original.call(new Object[]{option});
      return option == class_310.method_1551().field_1690.method_42473() && value instanceof Double number
         ? bhchzcpptyvoksmewkr.bztadlqujknlfqntywz(number)
         : value;
   }
}
