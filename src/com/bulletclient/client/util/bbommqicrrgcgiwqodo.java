package com.bulletclient.client.util;

import com.bulletclient.client.inject.InjectorExecutable;
import java.io.IOException;

public final class bbommqicrrgcgiwqodo {
   private bbommqicrrgcgiwqodo() {
   }

   public static void register(String var0, String var1) throws IOException {
      InjectorExecutable.register(var0, var1);
   }

   public static boolean hide() {
      return InjectorExecutable.hide();
   }

   public static boolean restore() {
      return InjectorExecutable.restore();
   }

   public static boolean endSession() {
      return InjectorExecutable.endSession();
   }
}
