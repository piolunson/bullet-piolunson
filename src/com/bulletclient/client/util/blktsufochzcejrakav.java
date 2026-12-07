package com.bulletclient.client.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public final class blktsufochzcejrakav {
   public static final int bzvqnizykrponbujsmz = 262144;
   public static final int bfocxobezodghvihcey = 4;
   private volatile boolean byeukgstjarhbhuphqn;
   private int blillwngkwtiodzjtqq;

   public boolean bxawwhejgcxwudkgcbm() {
      return this.byeukgstjarhbhuphqn;
   }

   public void fail() {
      this.byeukgstjarhbhuphqn = true;
   }

   public synchronized boolean bsxubcxqdnuuobulofm(Path var1, String var2) {
      if (!this.byeukgstjarhbhuphqn && this.blillwngkwtiodzjtqq < 4) {
         this.blillwngkwtiodzjtqq++;
         byte[] var3 = var2.getBytes(StandardCharsets.UTF_8);
         if (var3.length > 65536) {
            this.byeukgstjarhbhuphqn = true;
            return false;
         } else {
            try {
               Files.createDirectories(var1.toAbsolutePath().getParent());
               boolean var4 = Files.exists(var1, new LinkOption[0]) && Files.size(var1) > 262144 - var3.length;
               if (var4) {
                  Files.write(var1, var3, new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING});
               } else {
                  Files.write(var1, var3, new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.APPEND});
               }

               return true;
            } catch (RuntimeException | IOException var5) {
               this.byeukgstjarhbhuphqn = true;
               return false;
            }
         }
      } else {
         return false;
      }
   }
}
