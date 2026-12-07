package com.bulletclient.client.module.modules.movement;

import net.minecraft.class_1657;

public class bgwhwihbukxgcmfkmlw extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bgwhwihbukxgcmfkmlw bczspbuzhsndehfqbjl;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bgbhdqkcxcvekwrjdth;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzrddrainozetfcbyqa;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bthwdbhkzwkzxbykqob;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhlmelsmugjffmbfsiq;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bujylhbsxmqgdvklhbc;

   public bgwhwihbukxgcmfkmlw() {
      super(
         "Strafe",
         "Moves in a virtual yaw or orbits a target, with a free camera",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MOVEMENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T1_INPUT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      bczspbuzhsndehfqbjl = this;
      this.bgbhdqkcxcvekwrjdth = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "VirtualYaw", "VirtualYaw", "TargetStrafe"));
      this.bzrddrainozetfcbyqa = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Yaw", 0.0, 0.0, 360.0, true));
      this.bthwdbhkzwkzxbykqob = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Direction", "Right", "Right", "Left"));
      this.bhlmelsmugjffmbfsiq = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 5.0, 1.0, 12.0, false));
      this.bujylhbsxmqgdvklhbc = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Auto Forward", true));
   }

   public static bgwhwihbukxgcmfkmlw bydamxskyzolepmozjd() {
      return bczspbuzhsndehfqbjl;
   }

   public float bvkhjyouzdbbymqkztv() {
      if (this.bgbhdqkcxcvekwrjdth.bzasaihdbjxonxhsoky("VirtualYaw")) {
         return this.bzrddrainozetfcbyqa.bgchnprwtirmjdwzuhn();
      } else {
         class_1657 var1 = this.btxiwhmrtxpvkpvyiqy();
         if (var1 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
            double var2 = var1.method_23317() - this.bxlmatrogqhhngijwkl.field_1724.method_23317();
            double var4 = var1.method_23321() - this.bxlmatrogqhhngijwkl.field_1724.method_23321();
            if (var2 * var2 + var4 * var4 < 1.0E-6) {
               return Float.NaN;
            } else {
               float var6 = (float)Math.toDegrees(Math.atan2(-var2, var4));
               return var6 + (this.bthwdbhkzwkzxbykqob.bzasaihdbjxonxhsoky("Right") ? 90.0F : -90.0F);
            }
         } else {
            return Float.NaN;
         }
      }
   }

   public boolean bsuizpwrjfuyrsbdqvp() {
      return this.bgbhdqkcxcvekwrjdth.bzasaihdbjxonxhsoky("TargetStrafe") && this.bujylhbsxmqgdvklhbc.bmwcsftxhkayxvxszyk();
   }

   private class_1657 btxiwhmrtxpvkpvyiqy() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         class_1657 var1 = null;
         double var2 = this.bhlmelsmugjffmbfsiq.bhjfvyxsgudcgswdbor();

         for (class_1657 var5 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
            if (var5 != this.bxlmatrogqhhngijwkl.field_1724 && var5.method_5805() && !var5.method_31481() && !var5.method_7325()) {
               double var6 = this.bxlmatrogqhhngijwkl.field_1724.method_5739(var5);
               if (var6 < var2) {
                  var2 = var6;
                  var1 = var5;
               }
            }
         }

         return var1;
      } else {
         return null;
      }
   }
}
