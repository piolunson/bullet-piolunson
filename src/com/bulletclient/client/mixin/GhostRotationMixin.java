package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bduerghvnfxovuowvek;
import com.bulletclient.client.util.bwroodqggneqnkygagq;
import com.bulletclient.client.util.bytazxxurefodcpzjkt;
import com.bulletclient.client.util.bzjtgsqmhfsoakmwffy;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_2793;
import net.minecraft.class_2828;
import net.minecraft.class_310;
import net.minecraft.class_2828.class_2829;
import net.minecraft.class_2828.class_2830;
import net.minecraft.class_2828.class_2831;
import net.minecraft.class_2828.class_5911;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({class_2535.class})
public class GhostRotationMixin {
   private float bullet$lastYaw = Float.NaN;
   private float bullet$lastPitch = Float.NaN;
   @Unique
   private final bwroodqggneqnkygagq bullet$teleportReply = new bwroodqggneqnkygagq();

   @ModifyVariable(
      method = {"method_10743(Lnet/minecraft/class_2596;)V"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private class_2596<?> bullet$silentAim(class_2596<?> packet) {
      class_2596<?> out = this.bullet$silentAimImpl(packet);
      if (out instanceof class_2828 finalMove) {
         bduerghvnfxovuowvek.bkctflqpmnptkckehdv(finalMove);
      }

      bbcajhubpjjjivgrnqs.bfxqezogxjgsojjjzvw((class_2535)this, out);
      bzjtgsqmhfsoakmwffy.bssjifcbliuubueddkh((class_2535)this, out);
      return out;
   }

   private class_2596<?> bullet$silentAimImpl(class_2596<?> packet) {
      bdouxrpiozhfqfxdiem.brtrqdjaojhkiehriqq((class_2535)this, packet);
      if (packet instanceof class_2793) {
         this.bullet$teleportReply.bzumxvyhfknthypanmf();
         return packet;
      } else if (!(packet instanceof class_2828 move)) {
         return packet;
      } else {
         boolean correctionReply = this.bullet$teleportReply.bowcxqfcmiqxuqqpbbc(move.method_36171(), move.method_36172());
         class_310 mc = class_310.method_1551();
         if (mc.field_1724 == null || mc.method_1562() == null || mc.method_1562().method_48296() != (class_2535)this) {
            return packet;
         } else if (correctionReply) {
            if (move.method_36172()) {
               this.bullet$lastYaw = move.method_12271(mc.field_1724.method_36454());
               this.bullet$lastPitch = move.method_12270(mc.field_1724.method_36455());
               bdouxrpiozhfqfxdiem.bvdpwmeksstpuskuqac(this.bullet$lastYaw, this.bullet$lastPitch);
            }

            return packet;
         } else if (bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()) {
            class_2828 useMove = move;
            bytazxxurefodcpzjkt.bkctflqpmnptkckehdv useLook = bdouxrpiozhfqfxdiem.bmztfdbeurnfclgrvxs();
            if (useLook != null && bdouxrpiozhfqfxdiem.bgfnbmapexybopiwsny(move.method_36172())) {
               useMove = (class_2828)(move.method_36171()
                  ? new class_2830(
                     move.method_12269(mc.field_1724.method_23317()),
                     move.method_12268(mc.field_1724.method_23318()),
                     move.method_12274(mc.field_1724.method_23321()),
                     useLook.yaw(),
                     useLook.pitch(),
                     move.method_12273(),
                     move.method_61225()
                  )
                  : new class_2831(useLook.yaw(), useLook.pitch(), move.method_12273(), move.method_61225()));
            }

            if (useMove.method_36172()) {
               this.bullet$lastYaw = useMove.method_12271(mc.field_1724.method_36454());
               this.bullet$lastPitch = useMove.method_12270(mc.field_1724.method_36455());
               bdouxrpiozhfqfxdiem.bvdpwmeksstpuskuqac(this.bullet$lastYaw, this.bullet$lastPitch);
            }

            return useMove;
         } else if (bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy()) {
            class_2828 basisMove = move;
            float basisYaw = bdouxrpiozhfqfxdiem.bmwnpivzwziobrkmugp();
            float basisPitch = bdouxrpiozhfqfxdiem.bxqfvzmycmxrbmljegc();
            if (bdouxrpiozhfqfxdiem.benumylyzzmtucdkghr(move.method_36172(), basisYaw, basisPitch)) {
               basisMove = (class_2828)(move.method_36171()
                  ? new class_2830(
                     move.method_12269(mc.field_1724.method_23317()),
                     move.method_12268(mc.field_1724.method_23318()),
                     move.method_12274(mc.field_1724.method_23321()),
                     basisYaw,
                     basisPitch,
                     move.method_12273(),
                     move.method_61225()
                  )
                  : new class_2831(basisYaw, basisPitch, move.method_12273(), move.method_61225()));
            }

            if (basisMove.method_36172()) {
               this.bullet$lastYaw = basisMove.method_12271(mc.field_1724.method_36454());
               this.bullet$lastPitch = basisMove.method_12270(mc.field_1724.method_36455());
               bdouxrpiozhfqfxdiem.bvdpwmeksstpuskuqac(this.bullet$lastYaw, this.bullet$lastPitch);
            }

            return basisMove;
         } else {
            btaomodwytqnozbssan provider = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
            if (provider != null) {
               float ghostYaw = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(provider.bijbulkryqytymwnzzg());
               float ghostPitch = bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(provider.bbrhegaptrijiyhlren());
               if (ghostYaw != this.bullet$lastYaw || ghostPitch != this.bullet$lastPitch || !bdouxrpiozhfqfxdiem.bhvdvppnlbjgaonttre(ghostYaw, ghostPitch)) {
                  this.bullet$lastYaw = ghostYaw;
                  this.bullet$lastPitch = ghostPitch;
                  bdouxrpiozhfqfxdiem.bvdpwmeksstpuskuqac(ghostYaw, ghostPitch);
                  boolean onGround = move.method_12273();
                  boolean horizontalCollision = move.method_61225();
                  return (class_2596<?>)(!move.method_36171()
                     ? new class_2831(ghostYaw, ghostPitch, onGround, horizontalCollision)
                     : new class_2830(
                        move.method_12269(mc.field_1724.method_23317()),
                        move.method_12268(mc.field_1724.method_23318()),
                        move.method_12274(mc.field_1724.method_23321()),
                        ghostYaw,
                        ghostPitch,
                        onGround,
                        horizontalCollision
                     ));
               } else if (move instanceof class_2830) {
                  return new class_2829(
                     move.method_12269(mc.field_1724.method_23317()),
                     move.method_12268(mc.field_1724.method_23318()),
                     move.method_12274(mc.field_1724.method_23321()),
                     move.method_12273(),
                     move.method_61225()
                  );
               } else {
                  return (class_2596<?>)(move instanceof class_2831 ? new class_5911(move.method_12273(), move.method_61225()) : packet);
               }
            } else {
               if (move instanceof class_2830 || move instanceof class_2831) {
                  this.bullet$lastYaw = move.method_12271(mc.field_1724.method_36454());
                  this.bullet$lastPitch = move.method_12270(mc.field_1724.method_36455());
                  bdouxrpiozhfqfxdiem.bvdpwmeksstpuskuqac(this.bullet$lastYaw, this.bullet$lastPitch);
               }

               return packet;
            }
         }
      }
   }
}
