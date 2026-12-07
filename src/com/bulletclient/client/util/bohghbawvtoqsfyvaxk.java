package com.bulletclient.client.util;

import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_634;

public final class bohghbawvtoqsfyvaxk {
   private final boolean bkiilpxbxnosfzpdwki;
   private Object bjusblpmrpgggbdmrzy;
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private class_1297 bwtmjyoodldjlwlvais;
   private class_1799 bdxymfzeuvasxegqxby;
   private int bbmhjtpwzmcvrguvfwy;
   private int bwifmgrvlwuvclayism;
   private float yaw;
   private float pitch;
   private boolean bmbmtroiuinzewesaac;

   public bohghbawvtoqsfyvaxk() {
      this(false);
   }

   public bohghbawvtoqsfyvaxk(boolean var1) {
      this.bkiilpxbxnosfzpdwki = var1;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bmbmtroiuinzewesaac = false;
      this.bjusblpmrpgggbdmrzy = this.bqvfnbleutdmpguxhqn = this.bssjifcbliuubueddkh = null;
      this.bwtmjyoodldjlwlvais = null;
      this.bdxymfzeuvasxegqxby = null;
   }

   public void benumylyzzmtucdkghr(class_1297 var1, float var2, float var3) {
      if (var1 == null) {
         this.bupjcdexpmkvgzzrtxp();
      } else {
         this.bfxqezogxjgsojjjzvw(var1, var2, var3);
      }
   }

   public void bzmjafghqhyoewxwcdt(float var1, float var2) {
      this.bfxqezogxjgsojjjzvw(null, var1, var2);
   }

   private void bfxqezogxjgsojjjzvw(class_1297 var1, float var2, float var3) {
      class_310 var4 = class_310.method_1551();
      this.bupjcdexpmkvgzzrtxp();
      if (var4.field_1724 != null
         && var4.field_1687 != null
         && var4.method_1562() != null
         && Float.isFinite(var2)
         && Float.isFinite(var3)
         && !(var3 < -90.0F)
         && !(var3 > 90.0F)) {
         this.bjusblpmrpgggbdmrzy = var4.field_1724;
         this.bqvfnbleutdmpguxhqn = var4.field_1687;
         this.bssjifcbliuubueddkh = var4.method_1562().method_48296();
         this.bwtmjyoodldjlwlvais = var1;
         this.yaw = var2;
         this.pitch = var3;
         this.bdxymfzeuvasxegqxby = var4.field_1724.method_6047().method_7972();
         this.bbmhjtpwzmcvrguvfwy = var4.field_1724.method_31548().method_67532();
         this.bwifmgrvlwuvclayism = var4.field_1724.field_6012;
         this.bmbmtroiuinzewesaac = true;
      }
   }

   public boolean active() {
      class_310 var1 = class_310.method_1551();
      class_634 var2 = var1.method_1562();
      return this.bmbmtroiuinzewesaac
         && this.bjusblpmrpgggbdmrzy == var1.field_1724
         && this.bqvfnbleutdmpguxhqn == var1.field_1687
         && var1.field_1724 != null
         && var1.field_1687 != null
         && var2 != null
         && this.bssjifcbliuubueddkh == var2.method_48296()
         && var1.field_1755 == null
         && !var1.method_1493()
         && var1.method_1569()
         && var1.method_1560() == var1.field_1724
         && var1.field_1724.method_5805()
         && !var1.field_1724.method_7325()
         && bmwraxgyuiwnbsjnghv.bqvfnbleutdmpguxhqn(
            var1.field_1724.method_5765(), var1.field_1724.method_6128(), var1.field_1724.method_5681(), this.bkiilpxbxnosfzpdwki
         )
         && var1.field_1724.field_7512 == var1.field_1724.field_7498
         && (
            this.bwtmjyoodldjlwlvais == null
               || !this.bwtmjyoodldjlwlvais.method_31481()
                  && this.bwtmjyoodldjlwlvais.method_5805()
                  && this.bwtmjyoodldjlwlvais.method_73183() == var1.field_1687
                  && var1.field_1687.method_8469(this.bwtmjyoodldjlwlvais.method_5628()) == this.bwtmjyoodldjlwlvais
         )
         && bmwraxgyuiwnbsjnghv.freshTick(this.bwifmgrvlwuvclayism, var1.field_1724.field_6012)
         && this.bbmhjtpwzmcvrguvfwy == var1.field_1724.method_31548().method_67532()
         && this.bdxymfzeuvasxegqxby != null
         && class_1799.method_7973(this.bdxymfzeuvasxegqxby, var1.field_1724.method_6047());
   }

   public class_1297 target() {
      return this.bwtmjyoodldjlwlvais;
   }

   public float yaw() {
      return this.yaw;
   }

   public float pitch() {
      return this.pitch;
   }

   public float sourceYaw() {
      class_310 var1 = class_310.method_1551();
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var2 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
      return this.bhchzcpptyvoksmewkr(var2)
         ? var2.yaw()
         : (bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() ? bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji() : var1.field_1724.method_36454());
   }

   public float sourcePitch() {
      class_310 var1 = class_310.method_1551();
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var2 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
      return this.bhchzcpptyvoksmewkr(var2)
         ? var2.pitch()
         : (bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() ? bdouxrpiozhfqfxdiem.bkbywhjeernwrivvvnq() : var1.field_1724.method_36455());
   }

   private boolean bhchzcpptyvoksmewkr(bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1) {
      class_310 var2 = class_310.method_1551();
      return var1 != null
         && var2.method_1562() != null
         && var1.player() == var2.field_1724
         && var1.level() == var2.field_1687
         && var1.connection() == var2.method_1562().method_48296()
         && Float.isFinite(var1.yaw())
         && Float.isFinite(var1.pitch());
   }
}
