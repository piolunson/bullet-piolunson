package com.bulletclient.client.util;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class bjuxukgylcsbedognww {
   private static final ThreadPoolExecutor bzbuwmqneacubxicwww = new ThreadPoolExecutor(2, 2, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(8), var0 -> {
      Thread var1 = new Thread(var0, "Bullet schematic files");
      var1.setDaemon(true);
      return var1;
   });

   private bjuxukgylcsbedognww() {
   }

   public static Future<?> bowcxqfcmiqxuqqpbbc(Runnable var0) {
      bzbuwmqneacubxicwww.purge();
      return bzbuwmqneacubxicwww.submit(var0);
   }
}
