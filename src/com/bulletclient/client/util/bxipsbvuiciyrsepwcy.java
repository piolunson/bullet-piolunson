package com.bulletclient.client.util;

import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;

public final class bxipsbvuiciyrsepwcy {
   private final Matrix4f bbyanykzofrmxyycvmt = new Matrix4f();
   private final Matrix4f biftfwmdmkgglezbhoo = new Matrix4f();
   private final Vector4f bwgirjajvayegfcshch = new Vector4f();
   private boolean bqlromxyplfmxkaymai;
   private boolean btyeeosxdamslhlwaej;
   private float bsluqclzxnzelsylmcp = 0.5F;
   private float centerY = 0.5F;

   public void bnosgvqqevubrhntidd() {
      this.bqlromxyplfmxkaymai = this.btyeeosxdamslhlwaej = false;
      this.bsluqclzxnzelsylmcp = this.centerY = 0.5F;
   }

   public void brtrqdjaojhkiehriqq(int var1, int var2, float var3) {
      this.bqlromxyplfmxkaymai = var1 > 0 && var2 > 0 && Float.isFinite(var3) && var3 > 0.0F && var3 < 180.0F;
      if (this.bqlromxyplfmxkaymai) {
         this.bbyanykzofrmxyycvmt.identity().perspective(var3 * (float) (Math.PI / 180.0), (float)var1 / var2, 0.05F, 100.0F);
      }
   }

   public Matrix4f bpvasqasunmfrxjnwuq() {
      if (!this.bqlromxyplfmxkaymai) {
         return null;
      } else {
         this.bqlromxyplfmxkaymai = false;
         return new Matrix4f(this.bbyanykzofrmxyycvmt);
      }
   }

   public void bkctflqpmnptkckehdv(Matrix4fc var1) {
      this.bsluqclzxnzelsylmcp = this.centerY = 0.5F;
      this.btyeeosxdamslhlwaej = var1 != null;
      if (this.btyeeosxdamslhlwaej) {
         this.biftfwmdmkgglezbhoo.set(var1);
      }
   }

   public void benumylyzzmtucdkghr(Matrix4fc var1, Matrix4fc var2) {
      this.bsluqclzxnzelsylmcp = this.centerY = 0.5F;
      if (this.btyeeosxdamslhlwaej && var1 != null && var2 != null) {
         this.bwgirjajvayegfcshch.set(0.0F, 0.0F, 0.0F, 1.0F);
         var2.transform(this.bwgirjajvayegfcshch);
         var1.transform(this.bwgirjajvayegfcshch);
         this.biftfwmdmkgglezbhoo.transform(this.bwgirjajvayegfcshch);
         if (Float.isFinite(this.bwgirjajvayegfcshch.x)
            && Float.isFinite(this.bwgirjajvayegfcshch.y)
            && Float.isFinite(this.bwgirjajvayegfcshch.w)
            && !(this.bwgirjajvayegfcshch.w <= 1.0E-4F)) {
            float var3 = this.bwgirjajvayegfcshch.x / this.bwgirjajvayegfcshch.w * 0.5F + 0.5F;
            float var4 = this.bwgirjajvayegfcshch.y / this.bwgirjajvayegfcshch.w * 0.5F + 0.5F;
            if (Float.isFinite(var3) && Float.isFinite(var4)) {
               this.bsluqclzxnzelsylmcp = var3;
               this.centerY = var4;
            }
         }
      }
   }

   public float bilhlffldbesjtpcsue() {
      return this.bsluqclzxnzelsylmcp;
   }

   public float centerY() {
      return this.centerY;
   }

   public void bmypbhmhlryqeygrdgx() {
      this.btyeeosxdamslhlwaej = false;
      this.bsluqclzxnzelsylmcp = this.centerY = 0.5F;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bnosgvqqevubrhntidd();
   }
}
