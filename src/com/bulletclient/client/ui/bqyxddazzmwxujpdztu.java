package com.bulletclient.client.ui;

import org.joml.Matrix3x2fStack;

public final class bqyxddazzmwxujpdztu {
   private static final float bdktzrslhfvrprpzqmi = 0.34F;
   private bekojfbgwtaepmklxhk bjzlwcqkyifaqvfjgkv = new bekojfbgwtaepmklxhk();
   private float bpxnljylpxpleykbiuz;
   private boolean bhzicgdjqtqaodfjzxn;
   private float bkdcyyqinrcjnaxtdmq = 1.0F;
   private float bydamxskyzolepmozjd;

   public void baovcowfjpcojvdwkez() {
      this.bjzlwcqkyifaqvfjgkv = new bekojfbgwtaepmklxhk();
      this.bpxnljylpxpleykbiuz = 0.0F;
      this.bhzicgdjqtqaodfjzxn = false;
      this.bkdcyyqinrcjnaxtdmq = 1.0F;
      this.bydamxskyzolepmozjd = 0.0F;
   }

   public void bkqwgsrictoqtiazwbn(boolean var1) {
      this.benumylyzzmtucdkghr(var1, System.nanoTime());
   }

   void benumylyzzmtucdkghr(boolean var1, long var2) {
      this.bhzicgdjqtqaodfjzxn = var1;
      this.bjzlwcqkyifaqvfjgkv.bxwubizsxerxvvgyccx(var2);
      this.bpxnljylpxpleykbiuz = Math.min(1.0F, this.bpxnljylpxpleykbiuz + this.bjzlwcqkyifaqvfjgkv.bdlmbyjnjlxizoslrmc());
      float var4 = var1 ? Math.clamp(this.bpxnljylpxpleykbiuz / 0.34F, 0.0F, 1.0F) : 1.0F;
      float var5 = var4 - 1.0F;
      float var6 = 1.0F + var5 * var5 * (2.45F * var5 + 1.45F);
      this.bkdcyyqinrcjnaxtdmq = 0.88F + 0.12F * var6;
      this.bydamxskyzolepmozjd = 22.0F * (1.0F - bsnsgoscledcgljnroo(var4));
   }

   public float bobwzwehhhdsnmvhjhg(float var1, float var2) {
      return this.bhzicgdjqtqaodfjzxn ? bsnsgoscledcgljnroo((this.bpxnljylpxpleykbiuz - var1) / var2) : 1.0F;
   }

   public float scale() {
      return this.bkdcyyqinrcjnaxtdmq;
   }

   public static float bylqppvrivjcegolaag(double var0) {
      double var2 = Math.clamp(var0, 0.0, 1.0);
      return (float)(1.0 - var2 * var2 * (3.0 - 2.0 * var2));
   }

   public static float bzmjafghqhyoewxwcdt(double var0) {
      return 0.975F + 0.025F * bylqppvrivjcegolaag(var0);
   }

   public int bgwhwihbukxgcmfkmlw(double var1, double var3, double var5) {
      return (int)Math.floor((var1 / var3 - var5) / this.bkdcyyqinrcjnaxtdmq + var5);
   }

   public int brtrqdjaojhkiehriqq(double var1, double var3, double var5) {
      return this.bgwhwihbukxgcmfkmlw(var1 - this.bydamxskyzolepmozjd * var3, var3, var5);
   }

   public void bkctflqpmnptkckehdv(Matrix3x2fStack var1, float var2, float var3) {
      var1.translate(var2, var3 + this.bydamxskyzolepmozjd);
      var1.scale(this.bkdcyyqinrcjnaxtdmq, this.bkdcyyqinrcjnaxtdmq);
      var1.translate(-var2, -var3);
   }

   public static float bsnsgoscledcgljnroo(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F);
      return 1.0F - (1.0F - var1) * (1.0F - var1) * (1.0F - var1);
   }
}
