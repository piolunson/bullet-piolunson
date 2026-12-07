package com.bulletclient.client.compat.anubis.util.playerbypass;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.function.LongPredicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bssjifcbliuubueddkh {
   private final int bkivhawoezanwfpzwdf;
   private final LongOpenHashSet bgafwcsukwxkllegmpn = new LongOpenHashSet();
   private final LongOpenHashSet bofusxufyvstwiccsdu = new LongOpenHashSet();
   private final LongOpenHashSet bojizcggckxtxosxvkl = new LongOpenHashSet();
   private final LongOpenHashSet btryjpgxjriogqmfpkd = new LongOpenHashSet();
   private boolean bugxbcuoyyqdwvqspud;
   private long revision;
   private int brsscgfakuaavfclqov;
   private int bbredfhjblzrdtccetv;

   public bssjifcbliuubueddkh(int var1) {
      if (var1 >= 0 && var1 <= 512) {
         this.bkivhawoezanwfpzwdf = var1;
      } else {
         throw new IllegalArgumentException("Invalid chunk radius");
      }
   }

   public boolean bkctflqpmnptkckehdv(
      long var1, int var3, int var4, Long2ObjectMap<bfxqezogxjgsojjjzvw> var5, bssjifcbliuubueddkh.bkctflqpmnptkckehdv var6, LongPredicate var7
   ) {
      if (this.bugxbcuoyyqdwvqspud && this.revision == var1 && this.brsscgfakuaavfclqov == var3 && this.bbredfhjblzrdtccetv == var4) {
         return false;
      } else {
         this.bojizcggckxtxosxvkl.clear();
         this.btryjpgxjriogqmfpkd.clear();
         int var9 = this.bkivhawoezanwfpzwdf * 2 + 1;
         if (var5.size() <= var9 * var9) {
            ObjectIterator var10 = var5.long2ObjectEntrySet().iterator();

            while (var10.hasNext()) {
               Entry var11 = (Entry)var10.next();
               long var12 = var11.getLongKey();
               if (Math.abs((long)((int)var12) - var3) <= this.bkivhawoezanwfpzwdf && Math.abs((long)((int)(var12 >>> 32)) - var4) <= this.bkivhawoezanwfpzwdf) {
                  this.bkctflqpmnptkckehdv(var12, (bfxqezogxjgsojjjzvw)var11.getValue(), var6, var7);
               }
            }
         } else {
            for (int var15 = -this.bkivhawoezanwfpzwdf; var15 <= this.bkivhawoezanwfpzwdf; var15++) {
               for (int var16 = -this.bkivhawoezanwfpzwdf; var16 <= this.bkivhawoezanwfpzwdf; var16++) {
                  long var17 = var3 + var15 & 4294967295L | (long)(var4 + var16) << 32;
                  bfxqezogxjgsojjjzvw var14 = (bfxqezogxjgsojjjzvw)var5.get(var17);
                  if (var14 != null) {
                     this.bkctflqpmnptkckehdv(var17, var14, var6, var7);
                  }
               }
            }
         }

         boolean var8 = !this.bugxbcuoyyqdwvqspud
            || !this.bgafwcsukwxkllegmpn.equals(this.bojizcggckxtxosxvkl)
            || !this.bofusxufyvstwiccsdu.equals(this.btryjpgxjriogqmfpkd);
         if (var8) {
            this.bgafwcsukwxkllegmpn.clear();
            this.bgafwcsukwxkllegmpn.addAll(this.bojizcggckxtxosxvkl);
            this.bofusxufyvstwiccsdu.clear();
            this.bofusxufyvstwiccsdu.addAll(this.btryjpgxjriogqmfpkd);
         }

         this.revision = var1;
         this.brsscgfakuaavfclqov = var3;
         this.bbredfhjblzrdtccetv = var4;
         this.bugxbcuoyyqdwvqspud = true;
         return var8;
      }
   }

   private void bkctflqpmnptkckehdv(long var1, bfxqezogxjgsojjjzvw var3, bssjifcbliuubueddkh.bkctflqpmnptkckehdv var4, LongPredicate var5) {
      if (var4.benumylyzzmtucdkghr(var1, var3)) {
         (var5.test(var1) ? this.btryjpgxjriogqmfpkd : this.bojizcggckxtxosxvkl).add(var1);
      }
   }

   public LongOpenHashSet bqhugqakrgdlophkxjs() {
      return this.bgafwcsukwxkllegmpn;
   }

   public LongOpenHashSet bjsrnjlsuiuzuawrjxu() {
      return this.bofusxufyvstwiccsdu;
   }

   public void bfnovcydpakgdbvmmtz() {
      this.bugxbcuoyyqdwvqspud = false;
   }

   @FunctionalInterface
   @Environment(EnvType.CLIENT)
   public interface bkctflqpmnptkckehdv {
      boolean benumylyzzmtucdkghr(long var1, bfxqezogxjgsojjjzvw var3);
   }
}
