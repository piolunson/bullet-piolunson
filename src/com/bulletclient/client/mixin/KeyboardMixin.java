package com.bulletclient.client.mixin;

import com.bulletclient.client.module.bsxubcxqdnuuobulofm;
import com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd;
import com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw;
import com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr;
import com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.ui.bppcmjrmxvophcgjrur;
import com.bulletclient.client.ui.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.util.bajokeoqjahhbsxurqe;
import com.bulletclient.client.util.bbjgobfpasslrdnzxnz;
import com.bulletclient.client.util.budzcmqzxpmvwvnqgqv;
import net.minecraft.class_11908;
import net.minecraft.class_309;
import net.minecraft.class_310;
import net.minecraft.class_490;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_309.class})
public class KeyboardMixin {
   @Unique
   private final bbjgobfpasslrdnzxnz bullet$bindingInput = new bbjgobfpasslrdnzxnz();

   @Inject(
      method = {"method_1466"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onKey(long window, int action, class_11908 event, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (window == client.method_22683().method_4490()) {
         budzcmqzxpmvwvnqgqv.bsxubcxqdnuuobulofm(window, event.comp_4796(), action);
         bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bmxhdmsyyewusypwexs(event.comp_4795(), action);
         if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()
            && action == 1
            && bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bprnrggxkjavxdbroxw(event.comp_4795(), event.comp_4797())) {
            ci.cancel();
         } else if (bvvjsfohvxmiundfxqx.bzujzkwqutjsgvveokp(event.comp_4795(), event.comp_4796(), action)) {
            ci.cancel();
         } else if (this.bullet$bindingInput.bfxqezogxjgsojjjzvw(client.field_1755, event.comp_4795(), action)) {
            ci.cancel();
         } else if (action == 1
            && benumylyzzmtucdkghr.bvgyrplesjrfikrnlan()
            && bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bprnrggxkjavxdbroxw(event.comp_4795(), event.comp_4797())) {
            ci.cancel();
         } else if (benumylyzzmtucdkghr.bszckwcugsbsuzhekpq(event.comp_4795(), action)) {
            ci.cancel();
         } else if (action == 1 && bajokeoqjahhbsxurqe.bqelqxkcvprkwmttokd()) {
            this.bullet$bindingInput.bqvfnbleutdmpguxhqn(client.field_1755, event.comp_4795());
            bajokeoqjahhbsxurqe.bfbtcioyyxfaftizqqf(event.comp_4795());
            ci.cancel();
         } else if (action == 1 && client.field_1755 instanceof bqvfnbleutdmpguxhqn gui && gui.bmrnedzqxyqkpollxku()) {
            this.bullet$bindingInput.bqvfnbleutdmpguxhqn(client.field_1755, event.comp_4795());
            gui.bsmeqzoihnuefmyjogr(event.comp_4795());
            ci.cancel();
         } else if (!bajokeoqjahhbsxurqe.bbwrtuxlrckdvsnvxoq(event.comp_4795())
            || !bajokeoqjahhbsxurqe.bnzonrrulxvqchlztlh()
            || !bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
            if (action == 1 && bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bprnrggxkjavxdbroxw(event.comp_4795(), event.comp_4797())) {
               ci.cancel();
            } else if (!bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
               if (event.comp_4795() == 32) {
                  barmyywqevseuzkmjfd.bzabxccfmtvhlygaguo(action);
               }

               if (action == 1) {
                  if (event.comp_4795() != -1) {
                     if (bppcmjrmxvophcgjrur.bkctflqpmnptkckehdv(client.field_1755, event.comp_4795(), event.comp_4797())) {
                        this.bullet$bindingInput.bqvfnbleutdmpguxhqn(client.field_1755, event.comp_4795());
                        ci.cancel();
                     } else if (bajokeoqjahhbsxurqe.bbwrtuxlrckdvsnvxoq(event.comp_4795())) {
                        if (!bajokeoqjahhbsxurqe.bqnvbbhbajjolugjfmr(event.comp_4797())
                           && bajokeoqjahhbsxurqe.bxncoqjatpdqxpxgouc(client.field_1755)
                           && bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.befdkyxdvwlsgqbwruu(event.comp_4795(), event.comp_4796(), event.comp_4797())) {
                           ci.cancel();
                        }
                     } else if (client.field_1755 != null
                        && client.field_1755.getClass() == class_490.class
                        && bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bghnyqmsipbfbcztnyh(event.comp_4795())) {
                        ci.cancel();
                     } else if (client.field_1755 == null) {
                        if (bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.befdkyxdvwlsgqbwruu(event.comp_4795(), event.comp_4796(), event.comp_4797())) {
                           ci.cancel();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Inject(
      method = {"method_1466"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_304;method_1420(Lnet/minecraft/class_3675$class_306;)V"
      )}
   )
   private void bullet$lungeKeyboardPress(long window, int action, class_11908 event, CallbackInfo ci) {
      if (action == 1) {
         bfxqezogxjgsojjjzvw lunge = bfxqezogxjgsojjjzvw.botveuuasytuxfjhbuf();
         if (lunge != null) {
            lunge.bkctflqpmnptkckehdv(event);
         }
      }
   }

   @Inject(
      method = {"method_1457"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$totemCharTyped(CallbackInfo ci) {
      if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_1457"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onCharacter(CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (this.bullet$bindingInput.bcudvbdttacvnqiwvuu(client.field_1755) || client.field_1755 instanceof bqvfnbleutdmpguxhqn gui && gui.bmrnedzqxyqkpollxku()) {
         ci.cancel();
      }
   }
}
