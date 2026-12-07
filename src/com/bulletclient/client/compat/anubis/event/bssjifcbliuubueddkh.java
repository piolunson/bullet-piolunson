package com.bulletclient.client.compat.anubis.event;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaConversionException;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Method;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bssjifcbliuubueddkh {
   private static final Lookup bcegkuhgrmydzajylsm = MethodHandles.lookup();
   private static final MethodType bdlydnnwswcginrljsp = MethodType.methodType(void.class, bfxqezogxjgsojjjzvw.class);

   private bssjifcbliuubueddkh() {
   }

   public static <E extends bfxqezogxjgsojjjzvw> bhchzcpptyvoksmewkr<E> bkctflqpmnptkckehdv(Object var0, Method var1) {
      if (var0 == null) {
         return benumylyzzmtucdkghr(var1);
      } else {
         try {
            return (bhchzcpptyvoksmewkr<E>)bfxqezogxjgsojjjzvw(var1).invokeWithArguments(var0);
         } catch (RuntimeException var3) {
            throw var3;
         } catch (Throwable var4) {
            throw new RuntimeException("Unexpected error creating listener for method " + var1, var4);
         }
      }
   }

   public static <E extends bfxqezogxjgsojjjzvw> bhchzcpptyvoksmewkr<E> benumylyzzmtucdkghr(Method var0) {
      bvvjsfohvxmiundfxqx(var0);

      try {
         Lookup var1 = MethodHandles.privateLookupIn(var0.getDeclaringClass(), bcegkuhgrmydzajylsm);
         MethodHandle var2 = var1.unreflect(var0);
         MethodType var3 = MethodType.methodType(void.class, var0.getParameterTypes()[0]);
         CallSite var4 = LambdaMetafactory.metafactory(var1, "invoke", MethodType.methodType(bhchzcpptyvoksmewkr.class), bdlydnnwswcginrljsp, var2, var3);
         return (bhchzcpptyvoksmewkr<E>)var4.getTarget().invokeWithArguments();
      } catch (Throwable var5) {
         throw bkctflqpmnptkckehdv(var0, var5);
      }
   }

   public static MethodHandle bfxqezogxjgsojjjzvw(Method var0) {
      bvvjsfohvxmiundfxqx(var0);

      try {
         Lookup var1 = MethodHandles.privateLookupIn(var0.getDeclaringClass(), bcegkuhgrmydzajylsm);
         MethodHandle var2 = var1.unreflect(var0);
         MethodType var3 = MethodType.methodType(void.class, var0.getParameterTypes()[0]);
         MethodType var4 = MethodType.methodType(bhchzcpptyvoksmewkr.class, var0.getDeclaringClass());
         CallSite var5 = LambdaMetafactory.metafactory(var1, "invoke", var4, bdlydnnwswcginrljsp, var2, var3);
         return var5.getTarget();
      } catch (Throwable var6) {
         throw bkctflqpmnptkckehdv(var0, var6);
      }
   }

   private static RuntimeException bkctflqpmnptkckehdv(Method var0, Throwable var1) {
      if (var1 instanceof LambdaConversionException) {
         return new RuntimeException(
            "LambdaMetafactory failed for method " + var0 + ". Ensure the listener method is public and its parameter type is a concrete Event subclass.", var1
         );
      } else {
         return var1 instanceof IllegalAccessException
            ? new RuntimeException("Cannot access method " + var0 + ". Listener methods must be public and their declaring class must be accessible.", var1)
            : new RuntimeException("Unexpected error creating listener for method " + var0, var1);
      }
   }

   private static void bvvjsfohvxmiundfxqx(Method var0) {
      if (var0.getReturnType() != void.class) {
         throw new IllegalArgumentException("@EventListener method must return void: " + var0);
      } else {
         Class[] var1 = var0.getParameterTypes();
         if (var1.length != 1) {
            throw new IllegalArgumentException("@EventListener method must have exactly one parameter: " + var0);
         } else if (!bfxqezogxjgsojjjzvw.class.isAssignableFrom(var1[0])) {
            throw new IllegalArgumentException("@EventListener parameter must be a subclass of Event: " + var0);
         }
      }
   }
}
