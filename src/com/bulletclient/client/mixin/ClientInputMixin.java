package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bimobfjadcpavqmkrgb;
import com.bulletclient.client.module.modules.combat.bmxhdmsyyewusypwexs;
import com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.module.modules.combat.bsnsgoscledcgljnroo;
import com.bulletclient.client.module.modules.combat.bucoluonrhhcgfjnzzy;
import com.bulletclient.client.module.modules.combat.bxncoqjatpdqxpxgouc;
import com.bulletclient.client.module.modules.combat.bzujzkwqutjsgvveokp;
import com.bulletclient.client.module.modules.movement.benumylyzzmtucdkghr;
import com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw;
import com.bulletclient.client.module.modules.movement.bgwhwihbukxgcmfkmlw;
import com.bulletclient.client.module.modules.movement.bkctflqpmnptkckehdv;
import com.bulletclient.client.module.modules.movement.bsxubcxqdnuuobulofm;
import com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import com.bulletclient.client.util.btaeezyvjthnyopwyhc;
import com.bulletclient.client.util.bxclhtqrlyuakkvklur;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_10185;
import net.minecraft.class_1041;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.minecraft.class_490;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_743.class})
public class ClientInputMixin {
   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void bullet$invMove(CallbackInfo ci) {
      class_310 mc = class_310.method_1551();
      boolean totemLocked = bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb();
      if (totemLocked) {
         this.bullet$neutralTotemInput();
      }

      bfxqezogxjgsojjjzvw m = bfxqezogxjgsojjjzvw.bygtulsjgbsqftvtjzq();
      if (m != null && m.blnkycjhotsdbmeggss()) {
         if (mc.field_1724 != null && mc.field_1755 != null) {
            class_437 s = mc.field_1755;
            boolean allowed;
            if (m.beeqnmbxmvobylximjp()) {
               allowed = s instanceof class_490;
            } else {
               allowed = s instanceof class_465;
            }

            if (allowed) {
               class_744 self = (class_744)this;
               if (m.bvpwmjtzvwsnrvomuit()) {
                  self.field_54155 = new class_10185(false, false, false, false, false, false, false);
                  ((ClientInputAccessor)this).setMoveVector(class_241.field_1340);
                  mc.field_1724.method_5728(false);
               } else if (m.bwecgcdpjikfciuveny()) {
                  self.field_54155 = class_10185.field_54098;
                  ((ClientInputAccessor)this).setMoveVector(class_241.field_1340);
                  mc.field_1724.method_5728(false);
                  if (bfxqezogxjgsojjjzvw.bmmkgxmjvlxlvmqsszn(mc.field_1724)) {
                     if (mc.field_1761 != null) {
                        m.bgvffzdcyvdqnrocovx();

                        bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv p;
                        try {
                           while ((p = m.btgbbvdznpnpdjubrwy()) != null) {
                              mc.field_1761.method_2906(p.containerId(), p.slotNum(), p.button(), p.type(), mc.field_1724);
                           }
                        } finally {
                           m.bbzzodqypyqbtmekkex();
                        }
                     } else {
                        m.buvbgpsakejocngqbwb();
                     }

                     if (m.bxybdmnahmwcnjnuzfa() && mc.field_1755 != null) {
                        m.bgvffzdcyvdqnrocovx();

                        try {
                           mc.field_1755.method_25419();
                        } finally {
                           m.bbzzodqypyqbtmekkex();
                        }
                     }
                  }
               } else if (!totemLocked) {
                  if (m.bwurnpjshwbuwgomqja()) {
                     self.field_54155 = class_10185.field_54098;
                     ((ClientInputAccessor)this).setMoveVector(class_241.field_1340);
                     mc.field_1724.method_5728(false);
                  } else {
                     class_1041 win = mc.method_22683();
                     boolean fwd = bullet$phys(win, mc.field_1690.field_1894);
                     boolean back = bullet$phys(win, mc.field_1690.field_1881);
                     boolean left = bullet$phys(win, mc.field_1690.field_1913);
                     boolean right = bullet$phys(win, mc.field_1690.field_1849);
                     self.field_54155 = new class_10185(fwd, back, left, right, false, false, false);
                     ((ClientInputAccessor)this).setMoveVector(new class_241(bullet$imp(left, right), bullet$imp(fwd, back)).method_35581());
                  }
               }
            }
         } else {
            if (!totemLocked) {
               m.buvbgpsakejocngqbwb();
            }
         }
      }
   }

   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void bullet$ghostMoveFix(CallbackInfo ci) {
      bzujzkwqutjsgvveokp jumpReset = bzujzkwqutjsgvveokp.byhqcxvpxogaveiinnb();
      if (jumpReset != null) {
         class_744 jumpInput = (class_744)this;
         jumpInput.field_54155 = jumpReset.bkctflqpmnptkckehdv(jumpInput.field_54155);
      }

      bmxhdmsyyewusypwexs distribution = bmxhdmsyyewusypwexs.bxbgjzkthtxdwvqsnan();
      if (distribution != null) {
         class_744 input = (class_744)this;
         class_10185 adjusted = distribution.bkctflqpmnptkckehdv(input.field_54155);
         if (adjusted != input.field_54155) {
            input.field_54155 = adjusted;
            ((ClientInputAccessor)this)
               .setMoveVector(
                  new class_241(bullet$imp(adjusted.comp_3161(), adjusted.comp_3162()), bullet$imp(adjusted.comp_3159(), adjusted.comp_3160())).method_35581()
               );
         }
      }

      if (bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy()) {
         class_310 mc = class_310.method_1551();
         if (mc.field_1724 != null) {
            class_744 self = (class_744)this;
            class_10185 in = self.field_54155;
            float inLeft = bullet$imp(in.comp_3161(), in.comp_3162());
            float inForward = bullet$imp(in.comp_3159(), in.comp_3160());
            if (inLeft != 0.0F || inForward != 0.0F) {
               btaeezyvjthnyopwyhc.bkctflqpmnptkckehdv mapped = btaeezyvjthnyopwyhc.benumylyzzmtucdkghr(
                  bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji(),
                  bdouxrpiozhfqfxdiem.bmwnpivzwziobrkmugp(),
                  in.comp_3159(),
                  in.comp_3160(),
                  in.comp_3161(),
                  in.comp_3162()
               );
               boolean fwd = mapped.forward();
               boolean back = mapped.backward();
               boolean left = mapped.left();
               boolean right = mapped.right();
               com.bulletclient.client.module.modules.movement.bvvjsfohvxmiundfxqx scaffold = com.bulletclient.client.module.modules.movement.bvvjsfohvxmiundfxqx.bnfzgyepmwkfytncqnv();
               class_10185 bridgeInput = scaffold == null ? null : scaffold.benumylyzzmtucdkghr(in);
               if (bridgeInput != null) {
                  fwd = bridgeInput.comp_3159();
                  back = bridgeInput.comp_3160();
                  left = bridgeInput.comp_3161();
                  right = bridgeInput.comp_3162();
                  in = bridgeInput;
               }

               self.field_54155 = new class_10185(fwd, back, left, right, in.comp_3163(), in.comp_3164(), in.comp_3165());
               ((ClientInputAccessor)this).setMoveVector(new class_241(bullet$imp(left, right), bullet$imp(fwd, back)).method_35581());
            }
         }
      }
   }

   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void bullet$strafe(CallbackInfo ci) {
      bgwhwihbukxgcmfkmlw st = bgwhwihbukxgcmfkmlw.bydamxskyzolepmozjd();
      if (st != null && st.blnkycjhotsdbmeggss()) {
         class_310 mc = class_310.method_1551();
         if (mc.field_1724 != null && mc.field_1755 == null) {
            bkctflqpmnptkckehdv cs = bkctflqpmnptkckehdv.byqbyoewfqfaabljzxx();
            if (cs == null || !cs.blnkycjhotsdbmeggss() || cs.brkeabyhgtmrgayvcce() <= 0) {
               float virtualYaw = st.bvkhjyouzdbbymqkztv();
               if (!Float.isNaN(virtualYaw)) {
                  class_744 self = (class_744)this;
                  class_10185 in = self.field_54155;
                  class_1041 win = mc.method_22683();
                  boolean rawForward = bullet$phys(win, mc.field_1690.field_1894);
                  boolean rawBack = bullet$phys(win, mc.field_1690.field_1881);
                  boolean rawLeft = bullet$phys(win, mc.field_1690.field_1913);
                  boolean rawRight = bullet$phys(win, mc.field_1690.field_1849);
                  float f = (rawForward ? 1 : 0) - (rawBack ? 1 : 0);
                  float s = (rawLeft ? 1 : 0) - (rawRight ? 1 : 0);
                  if (f == 0.0F && s == 0.0F) {
                     if (rawForward || rawBack || rawLeft || rawRight) {
                        return;
                     }

                     if (!st.bsuizpwrjfuyrsbdqvp()) {
                        return;
                     }

                     f = 1.0F;
                  }

                  float vy = virtualYaw * (float) (Math.PI / 180.0);
                  float sinV = (float)Math.sin(vy);
                  float cosV = (float)Math.cos(vy);
                  double wx = -sinV * f + cosV * s;
                  double wz = cosV * f + sinV * s;
                  float yaw = mc.field_1724.method_36454() * (float) (Math.PI / 180.0);
                  float sin = (float)Math.sin(yaw);
                  float cos = (float)Math.cos(yaw);
                  float wantLeft = (float)(wx * cos + wz * sin);
                  float wantForward = (float)(-wx * sin + wz * cos);
                  float len = (float)Math.sqrt(wantForward * wantForward + wantLeft * wantLeft);
                  if (!(len < 1.0E-4F)) {
                     float th = 0.35F * len;
                     boolean fwd = wantForward > th;
                     boolean back = wantForward < -th;
                     boolean left = wantLeft > th;
                     boolean right = wantLeft < -th;
                     if (Math.abs(wantForward) >= Math.abs(wantLeft)) {
                        if (wantForward >= 0.0F) {
                           fwd = true;
                        } else {
                           back = true;
                        }
                     } else if (wantLeft >= 0.0F) {
                        left = true;
                     } else {
                        right = true;
                     }

                     self.field_54155 = new class_10185(fwd, back, left, right, in.comp_3163(), in.comp_3164(), in.comp_3165());
                     ((ClientInputAccessor)this).setMoveVector(new class_241(bullet$imp(left, right), bullet$imp(fwd, back)).method_35581());
                  }
               }
            }
         }
      }
   }

   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void bullet$counterStrafe(CallbackInfo ci) {
      bkctflqpmnptkckehdv cs = bkctflqpmnptkckehdv.byqbyoewfqfaabljzxx();
      if (cs != null && cs.blnkycjhotsdbmeggss() && cs.brkeabyhgtmrgayvcce() > 0) {
         class_310 mc = class_310.method_1551();
         if (mc.field_1724 != null && mc.field_1755 == null) {
            boolean sprintingOnly = cs.bnoghhvhedgbvlilneq();
            if (sprintingOnly && !mc.field_1724.method_5624()) {
               cs.bobwzwehhhdsnmvhjhg();
            } else {
               class_243 kb = cs.bzizkooojmylridissy();
               double wx = -kb.field_1352;
               double wz = -kb.field_1350;
               float yaw = mc.field_1724.method_36454() * (float) (Math.PI / 180.0);
               float sin = (float)Math.sin(yaw);
               float cos = (float)Math.cos(yaw);
               float wantLeft = (float)(wx * cos + wz * sin);
               float wantForward = (float)(-wx * sin + wz * cos);
               class_744 self = (class_744)this;
               class_10185 in = self.field_54155;
               boolean fwd = wantForward > 0.3F;
               boolean back = wantForward < -0.3F;
               boolean left = wantLeft > 0.3F;
               boolean right = wantLeft < -0.3F;
               if (sprintingOnly) {
                  fwd = false;
                  back = false;
               }

               boolean newForward;
               boolean newBackward;
               boolean newLeft;
               boolean newRight;
               if (cs.bprodqujegfxjfivipv()) {
                  if (!fwd && !back) {
                     newForward = in.comp_3159();
                     newBackward = in.comp_3160();
                  } else {
                     newForward = fwd;
                     newBackward = back;
                  }

                  if (!left && !right) {
                     newLeft = in.comp_3161();
                     newRight = in.comp_3162();
                  } else {
                     newLeft = left;
                     newRight = right;
                  }
               } else {
                  newForward = fwd || in.comp_3159();
                  newBackward = back || in.comp_3160();
                  newLeft = left || in.comp_3161();
                  newRight = right || in.comp_3162();
               }

               self.field_54155 = new class_10185(newForward, newBackward, newLeft, newRight, in.comp_3163(), in.comp_3164(), in.comp_3165());
               ((ClientInputAccessor)this).setMoveVector(new class_241(bullet$imp(newLeft, newRight), bullet$imp(newForward, newBackward)).method_35581());
               cs.bogmrbyuvvacfvohqxk();
            }
         } else {
            cs.bobwzwehhhdsnmvhjhg();
         }
      }
   }

   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void bullet$potRetreat(CallbackInfo ci) {
      bsnsgoscledcgljnroo pot = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
      if (pot != null && pot.blnkycjhotsdbmeggss() && pot.brudulaqgmqbneocawe()) {
         class_310 mc = class_310.method_1551();
         if (mc.field_1724 != null && mc.field_1755 == null) {
            class_744 self = (class_744)this;
            class_10185 in = self.field_54155;
            if (!in.comp_3159() || in.comp_3160()) {
               boolean left = in.comp_3161();
               boolean right = in.comp_3162();
               self.field_54155 = new class_10185(true, false, left, right, in.comp_3163(), in.comp_3164(), true);
               ((ClientInputAccessor)this).setMoveVector(new class_241(bullet$imp(left, right), bullet$imp(true, false)).method_35581());
            }
         }
      }
   }

   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void bullet$eagle(CallbackInfo ci) {
      benumylyzzmtucdkghr eagle = benumylyzzmtucdkghr.bawueigqflanysignkv();
      com.bulletclient.client.module.modules.movement.bvvjsfohvxmiundfxqx scaffold = com.bulletclient.client.module.modules.movement.bvvjsfohvxmiundfxqx.bnfzgyepmwkfytncqnv();
      class_310 mc = class_310.method_1551();
      if (mc.field_1724 != null && mc.field_1755 == null) {
         class_744 self = (class_744)this;
         if (self == mc.field_1724.field_3913) {
            class_10185 in = self.field_54155;
            class_241 movement = self.method_3128();
            boolean eagleWanted = eagle != null && eagle.blnkycjhotsdbmeggss() && eagle.bkctflqpmnptkckehdv(mc.field_1724, in, movement);
            boolean scaffoldWanted = scaffold != null && scaffold.blnkycjhotsdbmeggss() && scaffold.bkctflqpmnptkckehdv(mc.field_1724, in, movement);
            if (!in.comp_3164() && (eagleWanted || scaffoldWanted)) {
               self.field_54155 = new class_10185(in.comp_3159(), in.comp_3160(), in.comp_3161(), in.comp_3162(), in.comp_3163(), true, in.comp_3165());
            }
         }
      }
   }

   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void bullet$sprint(CallbackInfo ci) {
      try {
         class_744 self = (class_744)this;
         bucoluonrhhcgfjnzzy wtap = bucoluonrhhcgfjnzzy.bjsedkchztnigjpcqxa();
         boolean tapping = wtap != null && wtap.bfbzcpjschbfgcnbsib();
         if (tapping) {
            class_10185 in = self.field_54155;
            if (tapping) {
               bxclhtqrlyuakkvklur.bkctflqpmnptkckehdv buttons = bxclhtqrlyuakkvklur.bkctflqpmnptkckehdv(
                  new bxclhtqrlyuakkvklur.bkctflqpmnptkckehdv(
                     in.comp_3159(), in.comp_3160(), in.comp_3161(), in.comp_3162(), in.comp_3163(), in.comp_3164(), in.comp_3165()
                  ),
                  wtap.bcquvkrquughdezkrcn()
               );
               self.field_54155 = new class_10185(
                  buttons.forward(), buttons.backward(), buttons.left(), buttons.right(), buttons.jump(), buttons.shift(), buttons.sprint()
               );
               bxclhtqrlyuakkvklur.benumylyzzmtucdkghr movement = bxclhtqrlyuakkvklur.bkctflqpmnptkckehdv(buttons);
               ((ClientInputAccessor)this).setMoveVector(new class_241(movement.sideways(), movement.forward()));
            } else if (in.comp_3165()) {
               self.field_54155 = new class_10185(in.comp_3159(), in.comp_3160(), in.comp_3161(), in.comp_3162(), in.comp_3163(), in.comp_3164(), false);
            }

            if (tapping) {
               wtap.blovjchydkhmrlsekom();
            }

            return;
         }

         bsxubcxqdnuuobulofm sprint = bsxubcxqdnuuobulofm.bbvsnipxthrwbaslulr();
         boolean resumeTap = wtap != null && wtap.bpdbmgvuxtqvsqenfhq();
         if (resumeTap || sprint != null && sprint.blnkycjhotsdbmeggss()) {
            if (class_310.method_1551().field_1755 != null) {
               return;
            }

            class_10185 inx = self.field_54155;
            if (!inx.comp_3159() || !self.method_20622()) {
               return;
            }

            if (inx.comp_3165()) {
               if (resumeTap) {
                  wtap.bgcazlpzxyyppfhevwk();
               }

               return;
            }

            self.field_54155 = new class_10185(inx.comp_3159(), inx.comp_3160(), inx.comp_3161(), inx.comp_3162(), inx.comp_3163(), inx.comp_3164(), true);
            if (resumeTap) {
               wtap.bgcazlpzxyyppfhevwk();
            }

            return;
         }
      } finally {
         this.bullet$keepSprint(ci);
      }
   }

   private void bullet$keepSprint(CallbackInfo ci) {
      bimobfjadcpavqmkrgb keepSprint = bimobfjadcpavqmkrgb.blbcgyapiuyhvtglila();
      if (keepSprint != null && keepSprint.blnkycjhotsdbmeggss()) {
         class_744 self = (class_744)this;
         self.field_54155 = keepSprint.bkctflqpmnptkckehdv(self.field_54155, self.method_20622());
      }
   }

   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void bullet$crossbowCartMovement(CallbackInfo ci) {
      this.bullet$cartMovementFence();
   }

   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void bullet$donutJobInput(CallbackInfo ci) {
      class_310 mc = class_310.method_1551();
      class_744 self = (class_744)this;
      if (mc.field_1724 != null
         && mc.field_1687 != null
         && mc.field_1724.field_3913 == self
         && mc.field_1755 == null
         && mc.method_1569()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()) {
         class_10185 before = self.field_54155;
         class_10185 after = com.bulletclient.client.module.modules.player.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(before);
         after = com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(after);
         if (after != before) {
            self.field_54155 = after;
            ((ClientInputAccessor)this)
               .setMoveVector(new class_241(bullet$imp(after.comp_3161(), after.comp_3162()), bullet$imp(after.comp_3159(), after.comp_3160())).method_35581());
         }
      }
   }

   private void bullet$cartMovementFence() {
      if (bqvfnbleutdmpguxhqn.bubxsitratdojyuppqh() || bxncoqjatpdqxpxgouc.bubxsitratdojyuppqh()) {
         class_310 mc = class_310.method_1551();
         class_744 self = (class_744)this;
         if (mc.field_1724 != null && mc.field_1724.field_3913 == self) {
            class_10185 in = self.field_54155;
            self.field_54155 = new class_10185(false, false, false, false, false, in.comp_3164(), false);
            ((ClientInputAccessor)this).setMoveVector(class_241.field_1340);
            mc.field_1724.method_5728(false);
         }
      }
   }

   @WrapMethod(
      method = {"method_3129()V"}
   )
   private void bullet$totemInputFence(Operation<Void> original) {
      try {
         class_310 mc = class_310.method_1551();
         class_744 self = (class_744)this;
         if (mc.field_1724 == null
            || mc.field_1724.field_3913 != self
            || !com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.bytiqqkkzskhbxwjkai()) {
            original.call(new Object[0]);
            return;
         }

         class_10185 after = com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(class_10185.field_54098);
         self.field_54155 = after;
         ((ClientInputAccessor)this)
            .setMoveVector(new class_241(bullet$imp(after.comp_3161(), after.comp_3162()), bullet$imp(after.comp_3159(), after.comp_3160())).method_35581());
      } finally {
         this.bullet$neutralTotemInput();
         this.bullet$cartMovementFence();
      }
   }

   private void bullet$neutralTotemInput() {
      if (bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()) {
         class_310 mc = class_310.method_1551();
         class_744 self = (class_744)this;
         if (mc.field_1724 != null && mc.field_1724.field_3913 == self) {
            self.field_54155 = class_10185.field_54098;
            ((ClientInputAccessor)this).setMoveVector(class_241.field_1340);
            mc.field_1724.method_5728(false);
         }
      }
   }

   private static float bullet$imp(boolean a, boolean b) {
      if (a == b) {
         return 0.0F;
      } else {
         return a ? 1.0F : -1.0F;
      }
   }

   private static boolean bullet$phys(class_1041 win, class_304 km) {
      if (bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(km)) {
         return false;
      } else {
         int code = ((KeyMappingAccessor)km).getKey().method_1444();
         return code < 0 ? false : class_3675.method_15987(win, code);
      }
   }
}
