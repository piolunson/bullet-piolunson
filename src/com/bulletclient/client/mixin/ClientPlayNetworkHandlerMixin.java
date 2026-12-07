package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bduerghvnfxovuowvek;
import com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi;
import com.bulletclient.client.module.modules.combat.bowcxqfcmiqxuqqpbbc;
import com.bulletclient.client.module.modules.combat.bprnrggxkjavxdbroxw;
import com.bulletclient.client.module.modules.combat.bzujzkwqutjsgvveokp;
import com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.module.modules.movement.bkctflqpmnptkckehdv;
import com.bulletclient.client.module.modules.render.barmyywqevseuzkmjfd;
import com.bulletclient.client.module.modules.render.bxncoqjatpdqxpxgouc;
import com.bulletclient.client.util.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.util.brnavjyuyalholsdzul;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import net.minecraft.class_10264;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2684;
import net.minecraft.class_2716;
import net.minecraft.class_2739;
import net.minecraft.class_2743;
import net.minecraft.class_2761;
import net.minecraft.class_2777;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_8143;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public class ClientPlayNetworkHandlerMixin {
   @Inject(
      method = {"method_11079"},
      at = {@At("TAIL")}
   )
   private void bullet$observeInfoHudTime(class_2761 packet, CallbackInfo ci) {
      barmyywqevseuzkmjfd.brxpnmzptdkxjeztnus(packet.comp_3219());
   }

   @Inject(
      method = {"method_11132"},
      at = {@At("TAIL")}
   )
   private void bullet$jumpReset(class_2743 packet, CallbackInfo ci) {
      bzujzkwqutjsgvveokp jumpReset = bzujzkwqutjsgvveokp.byhqcxvpxogaveiinnb();
      if (jumpReset != null && jumpReset.blnkycjhotsdbmeggss()) {
         class_310 mc = class_310.method_1551();
         if (mc.field_1724 != null && mc.field_1687 != null) {
            if (mc.field_1687.method_8469(packet.method_11818()) == mc.field_1724) {
               jumpReset.bxdqzobyltkxlokvcvp(this);
            }
         }
      }
   }

   @Inject(
      method = {"method_11132"},
      at = {@At("TAIL")}
   )
   private void bullet$counterStrafe(class_2743 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv cs = bkctflqpmnptkckehdv.byqbyoewfqfaabljzxx();
      if (cs != null && cs.blnkycjhotsdbmeggss() && cs.brkeabyhgtmrgayvcce() == 0) {
         class_310 mc = class_310.method_1551();
         if (mc.field_1724 != null && mc.field_1687 != null) {
            if (mc.field_1687.method_8469(packet.method_11818()) == mc.field_1724) {
               class_243 v = mc.field_1724.method_18798();
               class_243 horiz = new class_243(v.field_1352, 0.0, v.field_1350);
               if (!(horiz.method_1027() <= 1.0E-4)) {
                  cs.benumylyzzmtucdkghr(horiz.method_1029(), cs.bzmhdbtwyvzbosrrfgl());
               }
            }
         }
      }
   }

   @Inject(
      method = {"method_11155"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )},
      cancellable = true
   )
   private void bullet$delayBacktrackMove(class_2684 packet, CallbackInfo ci) {
      if (bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv((class_634)this, packet)) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_11086"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void bullet$backtrackTeleportBarrier(class_2777 packet, CallbackInfo ci) {
      bdyoawrbljahdmcyqqi.byfbkffefszbolnfgdo(packet.comp_3237());
   }

   @Inject(
      method = {"method_64553"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void bullet$backtrackSyncBarrier(class_10264 packet, CallbackInfo ci) {
      bdyoawrbljahdmcyqqi.byfbkffefszbolnfgdo(packet.comp_3223());
   }

   @Inject(
      method = {"method_11095"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void bullet$backtrackRemovalBarrier(class_2716 packet, CallbackInfo ci) {
      IntListIterator var3 = packet.method_36548().iterator();

      while (var3.hasNext()) {
         int id = (Integer)var3.next();
         bdyoawrbljahdmcyqqi.bgpglwpfuqryfwhmwcz(id);
      }
   }

   @Inject(
      method = {"method_11086"},
      at = {@At("TAIL")}
   )
   private void bullet$backtrackTeleport(class_2777 packet, CallbackInfo ci) {
      class_1297 entity = bullet$entity(packet.comp_3237());
      brnavjyuyalholsdzul.bsxubcxqdnuuobulofm(entity, true);
      bdyoawrbljahdmcyqqi.balpwbirdtcjsyomfzp(packet.comp_3237());
      bdyoawrbljahdmcyqqi.bxxahpbipmllcftmlok(entity);
      bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv((class_634)this, entity, true);
   }

   @Inject(
      method = {"method_64553"},
      at = {@At("TAIL")}
   )
   private void bullet$backtrackPositionSync(class_10264 packet, CallbackInfo ci) {
      class_1297 entity = bullet$entity(packet.comp_3223());
      brnavjyuyalholsdzul.bsxubcxqdnuuobulofm(entity, false);
      bdyoawrbljahdmcyqqi.balpwbirdtcjsyomfzp(packet.comp_3223());
      bdyoawrbljahdmcyqqi.bxxahpbipmllcftmlok(entity);
      bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv((class_634)this, entity, false);
   }

   @Inject(
      method = {"method_11155"},
      at = {@At("TAIL")}
   )
   private void bullet$backtrackMove(class_2684 packet, CallbackInfo ci) {
      if (!bdyoawrbljahdmcyqqi.bimkrbccojjxpbowgbm()) {
         if (packet.method_22826()) {
            class_310 mc = class_310.method_1551();
            if (mc.field_1687 != null) {
               class_1297 entity = packet.method_11645(mc.field_1687);
               brnavjyuyalholsdzul.bsxubcxqdnuuobulofm(entity, false);
               bdyoawrbljahdmcyqqi.bxxahpbipmllcftmlok(entity);
               bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv((class_634)this, entity, false);
            }
         }
      }
   }

   @Inject(
      method = {"method_11155"},
      at = {@At("TAIL")}
   )
   private void bullet$glideMove(class_2684 packet, CallbackInfo ci) {
      if (!bdyoawrbljahdmcyqqi.bimkrbccojjxpbowgbm()) {
         if (this.bullet$glideCurrentListener()) {
            class_1297 entity = packet.method_11645(class_310.method_1551().field_1687);
            bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
               entity, packet.method_22826(), packet.method_11652(), packet.method_11649(), packet.method_11650(), packet.method_11653(), false
            );
         }
      }
   }

   @Inject(
      method = {"method_64553"},
      at = {@At("TAIL")}
   )
   private void bullet$glideSync(class_10264 packet, CallbackInfo ci) {
      if (this.bullet$glideCurrentListener()) {
         bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
            bullet$entity(packet.comp_3223()), true, true, packet.comp_3224().comp_3150(), packet.comp_3224().comp_3151(), packet.comp_3225(), true
         );
      }
   }

   @Inject(
      method = {"method_11086"},
      at = {@At("TAIL")}
   )
   private void bullet$glideTeleport(class_2777 packet, CallbackInfo ci) {
      if (this.bullet$glideCurrentListener()) {
         bqvfnbleutdmpguxhqn.bixuykhuwvjsdcaxaeb(bullet$entity(packet.comp_3237()));
      }
   }

   @Inject(
      method = {"method_11093"},
      at = {@At("TAIL")}
   )
   private void bullet$glideMetadata(class_2739 packet, CallbackInfo ci) {
      if (this.bullet$glideCurrentListener()) {
         bqvfnbleutdmpguxhqn.bmthgmwfgwnulgfkqus(bullet$entity(packet.comp_1127()));
      }
   }

   private boolean bullet$glideCurrentListener() {
      class_310 mc = class_310.method_1551();
      class_634 listener = (class_634)this;
      return mc.field_1687 != null && mc.field_1724 != null && mc.method_1562() == listener && listener.method_2890() == mc.field_1687;
   }

   @Inject(
      method = {"method_49034"},
      at = {@At("TAIL")}
   )
   private void bullet$backtrackDamage(class_8143 packet, CallbackInfo ci) {
      bdyoawrbljahdmcyqqi.bvdpwmeksstpuskuqac(packet.comp_1267(), packet.comp_1269());
      bvgzgwrclrwtmyyzdmz.bfxqezogxjgsojjjzvw(packet);
      bowcxqfcmiqxuqqpbbc.benumylyzzmtucdkghr(packet);
      bxncoqjatpdqxpxgouc.benumylyzzmtucdkghr(packet);
      class_310 mc = class_310.method_1551();
      if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1687.method_8469(packet.comp_1267()) == mc.field_1724) {
         bzujzkwqutjsgvveokp jumpReset = bzujzkwqutjsgvveokp.byhqcxvpxogaveiinnb();
         if (jumpReset != null && jumpReset.blnkycjhotsdbmeggss()) {
            jumpReset.bkctflqpmnptkckehdv(this, packet.method_49071(mc.field_1687));
         }
      }
   }

   @Inject(
      method = {"method_11095"},
      at = {@At("TAIL")}
   )
   private void bullet$crystalOptimizerAck(class_2716 packet, CallbackInfo ci) {
      bduerghvnfxovuowvek co = bduerghvnfxovuowvek.byrbaowwyxgnydrqiqn();
      if (co != null) {
         class_634 listener = (class_634)this;
         class_638 sourceWorld = listener.method_2890();
         class_2535 sourceConnection = listener.method_48296();
         packet.method_36548().forEach(id -> co.benumylyzzmtucdkghr(sourceWorld, sourceConnection, id));
      }
   }

   private static class_1297 bullet$entity(int id) {
      class_310 mc = class_310.method_1551();
      return mc.field_1687 == null ? null : mc.field_1687.method_8469(id);
   }
}
