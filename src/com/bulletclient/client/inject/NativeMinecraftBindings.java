package com.bulletclient.client.inject;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

final class NativeMinecraftBindings {
   private NativeMinecraftBindings() {
   }

   static Class<?> type(ClassLoader var0, String var1) throws ReflectiveOperationException {
      String var2 = map(var0, "mapClassName", new Class[]{String.class, String.class}, "intermediary", var1);
      return Class.forName(var2, false, var0);
   }

   static Method method(ClassLoader var0, Class<?> var1, String var2, String var3, String var4, Class<?>... var5) throws ReflectiveOperationException {
      String var6 = map(var0, "mapMethodName", new Class[]{String.class, String.class, String.class, String.class}, "intermediary", var2, var3, var4);
      return var1.getMethod(var6, var5);
   }

   static Field field(ClassLoader var0, Class<?> var1, String var2, String var3, String var4) throws ReflectiveOperationException {
      String var5 = map(var0, "mapFieldName", new Class[]{String.class, String.class, String.class, String.class}, "intermediary", var2, var3, var4);
      return var1.getField(var5);
   }

   private static String map(ClassLoader var0, String var1, Class<?>[] var2, Object... var3) throws ReflectiveOperationException {
      Class var4 = Class.forName("net.fabricmc.loader.api.FabricLoader", false, var0);
      Class var5 = Class.forName("net.fabricmc.loader.api.MappingResolver", false, var0);
      Object var6 = var4.getMethod("getInstance").invoke(null);
      Object var7 = var4.getMethod("getMappingResolver").invoke(var6);
      return (String)var5.getMethod(var1, var2).invoke(var7, var3);
   }
}
