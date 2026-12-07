package com.bulletclient.client.inject;

import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public final class RuntimeResources {
   private static volatile Object repository;
   private static volatile Object location;
   private static volatile Object supplier;
   private static volatile Method open;
   private static final AtomicInteger attachments = new AtomicInteger();

   private RuntimeResources() {
   }

   public static void prepare(Path var0, ClassLoader var1, Object var2) throws Exception {
      if (repository != null) {
         throw new IllegalStateException("Cold resources were already prepared.");
      } else {
         Class var3 = NativeMinecraftBindings.type(var1, "net.minecraft.class_2561");
         Class var4 = NativeMinecraftBindings.type(var1, "net.minecraft.class_5352");
         Class var5 = NativeMinecraftBindings.type(var1, "net.minecraft.class_9224");
         Class var6 = NativeMinecraftBindings.type(var1, "net.minecraft.class_3258$class_8615");
         Object var7 = NativeMinecraftBindings.method(
               var1, var3, "net.minecraft.class_2561", "method_43470", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", String.class
            )
            .invoke(null, "Bullet Client");
         Object var8 = NativeMinecraftBindings.field(var1, var4, "net.minecraft.class_5352", "field_25348", "Lnet/minecraft/class_5352;").get(null);
         Object var9 = var5.getConstructor(String.class, var3, var4, Optional.class).newInstance("bullet-cold", var7, var8, Optional.empty());
         Object var10 = var6.getConstructor(Path.class).newInstance(var0);
         Method var11 = NativeMinecraftBindings.method(
            var1, var6, "net.minecraft.class_3288$class_7680", "method_52424", "(Lnet/minecraft/class_9224;)Lnet/minecraft/class_3262;", var5
         );
         location = var9;
         supplier = var10;
         open = var11;
         repository = Objects.requireNonNull(var2);
      }
   }

   public static List<?> append(List<?> var0, Object var1) {
      if (RuntimeGate.resourceHooksEnabled() && var1 == repository) {
         try {
            Object var2 = open.invoke(supplier, location);
            ArrayList var3 = new ArrayList(var0);
            var3.add(Math.min(1, var3.size()), var2);
            attachments.incrementAndGet();
            return var3;
         } catch (ReflectiveOperationException var4) {
            throw new IllegalStateException("The selected client resources could not be mounted.", var4);
         }
      } else {
         return var0;
      }
   }

   public static boolean attached() {
      return attachments.get() > 0;
   }
}
