package com.bulletclient.client.util;

public final class buugagngkenshvqmngx {
   private buugagngkenshvqmngx.bkctflqpmnptkckehdv baxxfiszwzcqupeeylz = buugagngkenshvqmngx.bkctflqpmnptkckehdv.IDLE;
   private buugagngkenshvqmngx.benumylyzzmtucdkghr bjqpcwjcgfpuafjehpu;
   private boolean bugxbcuoyyqdwvqspud;
   private int bjpkovecukdpbhqrfyq;
   private int distance = 16;

   public buugagngkenshvqmngx.bkctflqpmnptkckehdv bvkxrucaxiusempgrwd() {
      return this.baxxfiszwzcqupeeylz;
   }

   public boolean bbfizldkxfrkllmtrpy() {
      return this.baxxfiszwzcqupeeylz == buugagngkenshvqmngx.bkctflqpmnptkckehdv.POSITIONING;
   }

   public boolean confirmed() {
      return this.baxxfiszwzcqupeeylz == buugagngkenshvqmngx.bkctflqpmnptkckehdv.CONFIRMED && this.bugxbcuoyyqdwvqspud && this.bjqpcwjcgfpuafjehpu != null;
   }

   public buugagngkenshvqmngx.benumylyzzmtucdkghr bwcgdxltujyouofwvgw() {
      return this.bjqpcwjcgfpuafjehpu;
   }

   public int turns() {
      return this.bjpkovecukdpbhqrfyq;
   }

   public int distance() {
      return this.distance;
   }

   public boolean valid() {
      return this.bugxbcuoyyqdwvqspud && this.bjqpcwjcgfpuafjehpu != null;
   }

   public void begin() {
      this.baxxfiszwzcqupeeylz = buugagngkenshvqmngx.bkctflqpmnptkckehdv.POSITIONING;
      this.bjpkovecukdpbhqrfyq = 0;
      this.distance = 16;
      this.bjqpcwjcgfpuafjehpu = null;
      this.bugxbcuoyyqdwvqspud = false;
   }

   public void bdyzlnzkomuloxndycq() {
      if (this.bbfizldkxfrkllmtrpy()) {
         this.bjpkovecukdpbhqrfyq = this.bjpkovecukdpbhqrfyq + 1 & 3;
         this.bugxbcuoyyqdwvqspud = false;
      }
   }

   public void bcfpuxispeuznnnukaq(double var1) {
      if (this.bbfizldkxfrkllmtrpy() && Double.isFinite(var1) && var1 != 0.0) {
         this.distance = Math.max(2, Math.min(128, this.distance + (var1 > 0.0 ? 1 : -1)));
         this.bugxbcuoyyqdwvqspud = false;
      }
   }

   public void bkctflqpmnptkckehdv(double var1, int var3, int var4) {
      if (this.bbfizldkxfrkllmtrpy() && Double.isFinite(var1) && var3 >= 1 && var4 >= 1) {
         int var5 = (int)Math.ceil(Math.abs(Math.sin(var1)) * var3 * 0.5 + Math.abs(Math.cos(var1)) * var4 * 0.5 + 2.0);
         this.distance = Math.max(this.distance, Math.min(128, var5));
      }
   }

   public void bfxqezogxjgsojjjzvw(int var1, int var2, int var3, boolean var4) {
      if (this.bbfizldkxfrkllmtrpy()) {
         this.bjqpcwjcgfpuafjehpu = new buugagngkenshvqmngx.benumylyzzmtucdkghr(var1, var2, var3, this.bjpkovecukdpbhqrfyq);
         this.bugxbcuoyyqdwvqspud = var4;
      }
   }

   public boolean bfbwlnwqtzsqcatusxq() {
      if (this.bbfizldkxfrkllmtrpy() && this.valid() && this.bjqpcwjcgfpuafjehpu.turns() == this.bjpkovecukdpbhqrfyq) {
         this.baxxfiszwzcqupeeylz = buugagngkenshvqmngx.bkctflqpmnptkckehdv.CONFIRMED;
         return true;
      } else {
         return false;
      }
   }

   public void bqkygwxqiuclgvfqitn() {
      this.baxxfiszwzcqupeeylz = buugagngkenshvqmngx.bkctflqpmnptkckehdv.IDLE;
      this.bjqpcwjcgfpuafjehpu = null;
      this.bugxbcuoyyqdwvqspud = false;
   }

   public static int bpzotoruksazpirqayu(int var0, int var1, int var2) {
      return switch (Math.floorMod(var2, 4)) {
         case 1 -> -var1;
         case 2 -> -var0;
         case 3 -> var1;
         default -> var0;
      };
   }

   public static int bucoluonrhhcgfjnzzy(int var0, int var1, int var2) {
      return switch (Math.floorMod(var2, 4)) {
         case 1 -> var0;
         case 2 -> -var1;
         case 3 -> -var0;
         default -> var1;
      };
   }

   public static double benumylyzzmtucdkghr(double var0, double var2, int var4) {
      return switch (Math.floorMod(var4, 4)) {
         case 1 -> 1.0 - var2;
         case 2 -> 1.0 - var0;
         case 3 -> var2;
         default -> var0;
      };
   }

   public static double bfxqezogxjgsojjjzvw(double var0, double var2, int var4) {
      return switch (Math.floorMod(var4, 4)) {
         case 1 -> var0;
         case 2 -> 1.0 - var2;
         case 3 -> 1.0 - var0;
         default -> var2;
      };
   }

   public record benumylyzzmtucdkghr(int x, int y, int z, int turns) {
   }

   public static enum bkctflqpmnptkckehdv {
      IDLE,
      POSITIONING,
      CONFIRMED;
   }
}
