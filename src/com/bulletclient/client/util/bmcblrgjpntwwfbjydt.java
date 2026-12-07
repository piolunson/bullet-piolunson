package com.bulletclient.client.util;

public record bmcblrgjpntwwfbjydt(
   long frameId, Object worldToken, double cameraY, double bodyBaseY, double bodyHeight, bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv kind, double yDirection
) {
   public bmcblrgjpntwwfbjydt(long var1, Object var3, double var4, double var6, double var8) {
      this(var1, var3, var4, var6, var8, bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.WORLD, 1.0);
   }

   public bmcblrgjpntwwfbjydt(long var1, Object var3, double var4, double var6, double var8, bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv var10) {
      this(var1, var3, var4, var6, var8, var10, 1.0);
   }

   public double gradientY(double var1) {
      return this.kind == bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.PREVIEW ? (var1 - this.bodyBaseY) * this.yDirection : var1;
   }

   public double gradientCameraY() {
      return this.kind == bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.PREVIEW ? 0.0 : this.cameraY;
   }

   public double gradientBaseY() {
      return this.kind == bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.PREVIEW ? 0.0 : this.bodyBaseY;
   }

   public boolean isPreviewRequest() {
      return this.kind == bmcblrgjpntwwfbjydt.bkctflqpmnptkckehdv.PREVIEW && this.frameId < 0L;
   }

   public boolean valid() {
      return this.worldToken != null
         && this.kind != null
         && Double.isFinite(this.cameraY)
         && Double.isFinite(this.bodyBaseY)
         && Double.isFinite(this.bodyHeight)
         && this.bodyHeight > 0.0
         && (this.yDirection == 1.0 || this.yDirection == -1.0);
   }

   public static enum bkctflqpmnptkckehdv {
      WORLD,
      PREVIEW;
   }
}
