package com.bulletclient.client.util;

import java.util.Objects;
import net.minecraft.class_4588;

public final class bwneuuknicpsalbtyhj implements class_4588 {
   private final class_4588 bgfhflypmsivnfxxqbj;
   private final busbuyzahblgicbusjp.bkctflqpmnptkckehdv bgqdznrnqjfdapdbenb;
   private final bmcblrgjpntwwfbjydt bmbbcdshqvatxmtnncf;
   private double bvtmloepnwyikpgmfqh;

   public bwneuuknicpsalbtyhj(class_4588 var1, busbuyzahblgicbusjp.bkctflqpmnptkckehdv var2, bmcblrgjpntwwfbjydt var3) {
      this.bgfhflypmsivnfxxqbj = (class_4588)Objects.requireNonNull(var1);
      this.bgqdznrnqjfdapdbenb = (busbuyzahblgicbusjp.bkctflqpmnptkckehdv)Objects.requireNonNull(var2);
      this.bmbbcdshqvatxmtnncf = (bmcblrgjpntwwfbjydt)Objects.requireNonNull(var3);
   }

   public class_4588 method_22912(float var1, float var2, float var3) {
      this.bvtmloepnwyikpgmfqh = var2;
      this.bgfhflypmsivnfxxqbj.method_22912(var1, var2, var3);
      return this;
   }

   public class_4588 method_1336(int var1, int var2, int var3, int var4) {
      return this.method_39415(var4 << 24 | var1 << 16 | var2 << 8 | var3);
   }

   public class_4588 method_39415(int var1) {
      int var2 = busbuyzahblgicbusjp.bkctflqpmnptkckehdv(
         this.bgqdznrnqjfdapdbenb,
         this.bmbbcdshqvatxmtnncf.gradientY(this.bvtmloepnwyikpgmfqh),
         this.bmbbcdshqvatxmtnncf.gradientCameraY(),
         this.bmbbcdshqvatxmtnncf.gradientBaseY(),
         this.bmbbcdshqvatxmtnncf.bodyHeight(),
         (var1 >>> 24 & 0xFF) / 255.0F
      );
      this.bgfhflypmsivnfxxqbj.method_39415(var2);
      return this;
   }

   public class_4588 method_22913(float var1, float var2) {
      this.bgfhflypmsivnfxxqbj.method_22913(var1, var2);
      return this;
   }

   public class_4588 method_60796(int var1, int var2) {
      this.bgfhflypmsivnfxxqbj.method_60796(var1, var2);
      return this;
   }

   public class_4588 method_22921(int var1, int var2) {
      this.bgfhflypmsivnfxxqbj.method_22921(var1, var2);
      return this;
   }

   public class_4588 method_22914(float var1, float var2, float var3) {
      this.bgfhflypmsivnfxxqbj.method_22914(var1, var2, var3);
      return this;
   }

   public class_4588 method_75298(float var1) {
      this.bgfhflypmsivnfxxqbj.method_75298(var1);
      return this;
   }
}
