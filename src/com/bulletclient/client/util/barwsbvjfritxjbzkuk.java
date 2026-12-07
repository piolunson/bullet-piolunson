package com.bulletclient.client.util;

public final class barwsbvjfritxjbzkuk {
   private barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv bztkcemwujybwowhnvg;
   private barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv bevhjehagdbzanzcktc;
   private Thread bclxvrdkhwphnvapann;
   private int bhyjbvmdbusyktsroac;
   private long bsmkuhmnsdlviyrkqen;
   private long bripoycilrascejpbwv;
   private long bmyoyxkurxvzkaosuoe;
   private long bqthajoarmrmfzvpaza;
   private long bvsndrqfyxxmakijjyb;
   private long bjmmtscnmczfgrhotma;
   private Object packet;
   private boolean blepxfglmfsfpcjpjpt;
   private boolean bgrzjjyczmbijqjwxqa;
   private boolean bxcravakrbaxohggcja;
   private boolean bkmulgmtiykustykowx;
   private boolean babgmrnbzkudsfwkmrt;
   private int bjhtcohcjizyevulrxm;
   private int bcozzaqrcclvwiwcszf;
   private long bvaatqfjvdicznfzryg;

   public synchronized boolean bkctflqpmnptkckehdv(barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1, int var2, long var3) {
      this.bldznyoxogfwmrkmgfu();
      if (var1 != null && var1.valid() && var2 >= 0 && var2 <= 8 && var3 >= 0L) {
         this.bztkcemwujybwowhnvg = var1;
         this.bhyjbvmdbusyktsroac = var2;
         this.bsmkuhmnsdlviyrkqen = var3;
         return true;
      } else {
         return false;
      }
   }

   public synchronized boolean bkctflqpmnptkckehdv(barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1, Thread var2, boolean var3) {
      if (!this.matches(var1)) {
         return false;
      } else {
         this.bpmsogbcdjhleerrnsb();
         if (var2 != null && var3 && !this.bgrzjjyczmbijqjwxqa && !this.bxcravakrbaxohggcja && !this.babgmrnbzkudsfwkmrt && !this.blepxfglmfsfpcjpjpt) {
            this.bevhjehagdbzanzcktc = var1;
            this.bclxvrdkhwphnvapann = var2;
            return true;
         } else {
            return false;
         }
      }
   }

   public synchronized boolean bkctflqpmnptkckehdv(Object var1, Object var2, long var3, long var5, Thread var7) {
      return this.bevhjehagdbzanzcktc != null
            && this.bclxvrdkhwphnvapann == var7
            && var1 == this.bevhjehagdbzanzcktc.connection()
            && var3 == this.bevhjehagdbzanzcktc.epoch()
         ? this.bkctflqpmnptkckehdv(this.bevhjehagdbzanzcktc, var2, var5)
         : false;
   }

   public synchronized void bpmsogbcdjhleerrnsb() {
      this.bevhjehagdbzanzcktc = null;
      this.bclxvrdkhwphnvapann = null;
   }

   public synchronized boolean bkctflqpmnptkckehdv(barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1, Object var2, long var3) {
      if (!this.matches(var1) || this.babgmrnbzkudsfwkmrt) {
         return false;
      } else if (var2 == null || var3 <= this.bsmkuhmnsdlviyrkqen || var3 < 0L) {
         this.blepxfglmfsfpcjpjpt = true;
         return false;
      } else if (this.packet == null) {
         this.packet = var2;
         this.bripoycilrascejpbwv = var3;
         return true;
      } else if (this.packet == var2 && this.bripoycilrascejpbwv == var3) {
         return true;
      } else {
         this.blepxfglmfsfpcjpjpt = true;
         return false;
      }
   }

   public synchronized void bkctflqpmnptkckehdv(barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1) {
      if (this.matches(var1)) {
         this.blepxfglmfsfpcjpjpt = true;
      }
   }

   public synchronized void benumylyzzmtucdkghr(barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1) {
      if (this.matches(var1)) {
         this.bpmsogbcdjhleerrnsb();
         this.bgrzjjyczmbijqjwxqa = true;
         if (this.packet == null) {
            this.blepxfglmfsfpcjpjpt = true;
         }
      }
   }

   public synchronized boolean bkctflqpmnptkckehdv(barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1, Object var2, long var3, long var5) {
      if (this.matches(var1)
         && !this.blepxfglmfsfpcjpjpt
         && !this.babgmrnbzkudsfwkmrt
         && this.packet != null
         && this.packet == var2
         && this.bripoycilrascejpbwv == var3
         && var5 > 0L
         && var5 > this.bmyoyxkurxvzkaosuoe) {
         this.bmyoyxkurxvzkaosuoe = var5;
         this.bqthajoarmrmfzvpaza = 0L;
         return true;
      } else {
         return false;
      }
   }

   public synchronized void bkctflqpmnptkckehdv(barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1, long var2) {
      if (this.matches(var1) && !this.blepxfglmfsfpcjpjpt && var2 > 0L) {
         this.bvsndrqfyxxmakijjyb = Math.max(this.bvsndrqfyxxmakijjyb, var2);
         if ((this.bmyoyxkurxvzkaosuoe > 0L && var2 > this.bmyoyxkurxvzkaosuoe || this.babgmrnbzkudsfwkmrt && var2 > this.bjmmtscnmczfgrhotma)
            && var2 > this.bqthajoarmrmfzvpaza) {
            this.bqthajoarmrmfzvpaza = var2;
         }
      }
   }

   public synchronized boolean benumylyzzmtucdkghr(barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1, Object var2, long var3) {
      if (!this.matches(var1)
         || this.blepxfglmfsfpcjpjpt
         || this.packet == null
         || this.packet != var2
         || this.bripoycilrascejpbwv != var3
         || this.bmyoyxkurxvzkaosuoe > 0L) {
         return false;
      } else if (this.babgmrnbzkudsfwkmrt) {
         return true;
      } else {
         this.babgmrnbzkudsfwkmrt = true;
         this.bjmmtscnmczfgrhotma = this.bvsndrqfyxxmakijjyb;
         this.bqthajoarmrmfzvpaza = 0L;
         return true;
      }
   }

   public synchronized boolean bzasaihdbjxonxhsoky(Object var1) {
      return this.bztkcemwujybwowhnvg != null && this.packet != null && this.packet == var1 && this.bmyoyxkurxvzkaosuoe <= 0L && !this.babgmrnbzkudsfwkmrt;
   }

   public synchronized boolean bkctflqpmnptkckehdv(barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1, int var2, long var3, int var5, boolean var6) {
      if (!this.matches(var1) || var2 < 0 || var5 < 0 || var5 > 10) {
         return false;
      } else if (this.bxcravakrbaxohggcja) {
         return true;
      } else {
         this.bxcravakrbaxohggcja = true;
         this.bkmulgmtiykustykowx = var6 && this.packet == null && !this.bgrzjjyczmbijqjwxqa && !this.blepxfglmfsfpcjpjpt;
         this.bjhtcohcjizyevulrxm = var2;
         this.bvaatqfjvdicznfzryg = var3;
         this.bcozzaqrcclvwiwcszf = var5;
         return true;
      }
   }

   public synchronized boolean bkctflqpmnptkckehdv(barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1, int var2, int var3, long var4, boolean var6, boolean var7) {
      boolean var8 = this.bkmulgmtiykustykowx && this.packet == null && !this.bgrzjjyczmbijqjwxqa;
      boolean var9 = this.babgmrnbzkudsfwkmrt
         ? this.bqthajoarmrmfzvpaza > this.bjmmtscnmczfgrhotma
         : this.bmyoyxkurxvzkaosuoe > 0L && this.bqthajoarmrmfzvpaza > this.bmyoyxkurxvzkaosuoe;
      if (this.matches(var1)
         && this.bxcravakrbaxohggcja
         && !this.blepxfglmfsfpcjpjpt
         && var2 == this.bhyjbvmdbusyktsroac
         && var7
         && var6
         && (var8 || var9)
         && (long)var3 - this.bjhtcohcjizyevulrxm >= this.bcozzaqrcclvwiwcszf) {
         try {
            long var10 = Math.subtractExact(var4, this.bvaatqfjvdicznfzryg);
            return var10 >= this.bcozzaqrcclvwiwcszf * 50000000L;
         } catch (ArithmeticException var12) {
            return false;
         }
      } else {
         return false;
      }
   }

   public synchronized boolean matches(barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1) {
      return this.bztkcemwujybwowhnvg != null && this.bztkcemwujybwowhnvg.matches(var1);
   }

   public synchronized barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv bxfvjcwzqazlivkurfm() {
      return this.bztkcemwujybwowhnvg;
   }

   public synchronized boolean bbwfveiccignqpgaccn() {
      return this.bztkcemwujybwowhnvg != null;
   }

   public synchronized boolean bwpafkljuwyhygpojzm() {
      return this.bxcravakrbaxohggcja;
   }

   public synchronized void bldznyoxogfwmrkmgfu() {
      this.bpmsogbcdjhleerrnsb();
      this.bztkcemwujybwowhnvg = null;
      this.packet = null;
      this.bsmkuhmnsdlviyrkqen = this.bripoycilrascejpbwv = this.bmyoyxkurxvzkaosuoe = this.bqthajoarmrmfzvpaza = this.bvsndrqfyxxmakijjyb = this.bjmmtscnmczfgrhotma = 0L;
      this.blepxfglmfsfpcjpjpt = this.bgrzjjyczmbijqjwxqa = this.bxcravakrbaxohggcja = this.bkmulgmtiykustykowx = this.babgmrnbzkudsfwkmrt = false;
      this.bjhtcohcjizyevulrxm = this.bcozzaqrcclvwiwcszf = 0;
      this.bvaatqfjvdicznfzryg = 0L;
   }

   public record bkctflqpmnptkckehdv(Object player, Object world, Object connection, long epoch, long generation) {
      public boolean valid() {
         return this.player != null && this.world != null && this.connection != null && this.epoch >= 0L && this.generation > 0L;
      }

      public boolean matches(barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1) {
         return this.valid()
            && var1 != null
            && var1.valid()
            && this.player == var1.player
            && this.world == var1.world
            && this.connection == var1.connection
            && this.epoch == var1.epoch
            && this.generation == var1.generation;
      }
   }
}
