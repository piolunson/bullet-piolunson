package com.bulletclient.client.inject;

import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles.Lookup.ClassOption;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public final class ColdAccess {
   private static final Lookup LOOKUP = MethodHandles.lookup();
   private static final ConcurrentHashMap<String, ColdAccess.Registration> TARGETS = new ConcurrentHashMap();
   private static final ConcurrentHashMap<String, Map<String, ColdAccess.Binding>> INTERFACES = new ConcurrentHashMap();
   private static final ConcurrentHashMap<String, List<ColdAccess.Registration>> INTERFACE_TARGETS = new ConcurrentHashMap();
   private static final MethodHandle STATE;

   private ColdAccess() {
   }

   public static synchronized void install(Map<String, Class<?>> var0, Map<String, Map<String, Object>> var1) throws Exception {
      if (!TARGETS.isEmpty()) {
         throw new IllegalStateException("Cold sidecars are already registered.");
      } else {
         LinkedHashMap var2 = new LinkedHashMap();

         for (Entry var4 : var1.entrySet()) {
            Class var5 = (Class)var0.get(var4.getKey());
            if (var5 == null || var5.getClassLoader() != ColdAccess.class.getClassLoader() || var5.getModule() != ColdAccess.class.getModule()) {
               throw new IllegalStateException("Unsupported target module/classloader: " + (String)var4.getKey());
            }

            Map var6 = (Map)var4.getValue();
            Lookup var7 = MethodHandles.privateLookupIn(var5, LOOKUP);
            if (!var7.hasFullPrivilegeAccess()) {
               throw new IllegalStateException("Full target lookup is unavailable: " + (String)var4.getKey());
            }

            var2.put(
               (String)var4.getKey(),
               new ColdAccess.Registration(
                  var5, var7, (byte[])var6.get("helper"), (Map<String, String>)var6.get("methods"), (Map<String, String>)var6.get("descriptors")
               )
            );
         }

         TARGETS.putAll(var2);

         try {
            for (Entry var17 : var1.entrySet()) {
               ColdAccess.Registration var19 = (ColdAccess.Registration)var2.get(var17.getKey());
               Map var20 = (Map)((Map)var17.getValue()).get("interfaces");
               List var21 = (List)((Map)var17.getValue()).get("memberships");

               for (String var9 : var21 == null ? var20.keySet() : var21) {
                  INTERFACE_TARGETS.compute(var9, (var1x, var2x) -> {
                     ArrayList var3 = new ArrayList(var2x == null ? List.of() : var2x);
                     var3.add(var19);
                     return List.copyOf(var3);
                  });
               }

               for (Entry var23 : var20.entrySet()) {
                  Map var10 = (Map)INTERFACES.computeIfAbsent((String)var23.getKey(), var0x -> new ConcurrentHashMap());

                  for (Entry var12 : ((Map)var23.getValue()).entrySet()) {
                     String var13 = (String)var17.getKey() + "|" + (String)var12.getKey();
                     var10.put(var13, new ColdAccess.Binding(var19, (String)var12.getKey(), (String)var12.getValue()));
                  }
               }
            }

            for (ColdAccess.Registration var18 : var2.values()) {
               var18.define();
            }
         } catch (LinkageError | Exception var14) {
            RuntimeGate.fail();
            throw var14;
         }
      }
   }

   public static synchronized void initialize() throws IllegalAccessException {
      for (ColdAccess.Registration var1 : TARGETS.values()) {
         Lookup var2 = var1.define();
         var2.ensureInitialized(var2.lookupClass());
      }
   }

   public static CallSite link(Lookup var0, String var1, MethodType var2, String var3, String var4) throws Throwable {
      return new ConstantCallSite(registration(var3).method(var4).asType(var2));
   }

   public static MethodHandle constantHandle(Lookup var0, String var1, Class<?> var2, String var3, String var4) throws Throwable {
      if (var2 != MethodHandle.class) {
         throw new BootstrapMethodError("Expected a method-handle constant.");
      } else {
         return registration(var3).method(var4);
      }
   }

   public static CallSite field(Lookup var0, String var1, MethodType var2, String var3, String var4, String var5, int var6) throws Throwable {
      ColdAccess.Registration var7 = registration(var3);
      Lookup var8 = var7.define();
      Class var9 = var8.lookupClass();
      Class var10 = MethodType.fromMethodDescriptorString("()" + var5, var7.target.getClassLoader()).returnType();
      boolean var11 = var6 == 179 || var6 == 181;
      boolean var12 = var6 == 178 || var6 == 179;
      MethodHandle var13 = var12
         ? (var11 ? var8.findStaticSetter(var9, var4, var10) : var8.findStaticGetter(var9, var4, var10))
         : (var11 ? var8.findSetter(var9, var4, var10) : var8.findGetter(var9, var4, var10));
      if (!var12) {
         MethodHandle var14 = MethodHandles.insertArguments(STATE, 1, new Object[]{var7}).asType(MethodType.methodType(var9, var7.target));
         var13 = MethodHandles.filterArguments(var13, 0, new MethodHandle[]{var14});
      }

      return new ConstantCallSite(var13.asType(var2));
   }

   public static CallSite member(Lookup var0, String var1, MethodType var2, String var3, String var4, String var5, String var6, int var7) throws Throwable {
      return new ConstantCallSite(resolveMember(registration(var3), var4, var5, var6, var7).asType(var2));
   }

   public static MethodHandle memberConstant(Lookup var0, String var1, Class<?> var2, String var3, String var4, String var5, String var6, int var7) throws Throwable {
      if (var2 != MethodHandle.class) {
         throw new BootstrapMethodError("Expected a method-handle constant.");
      } else {
         return resolveMember(registration(var3), var4, var5, var6, var7);
      }
   }

   private static MethodHandle resolveMember(ColdAccess.Registration var0, String var1, String var2, String var3, int var4) throws ReflectiveOperationException {
      Class var5 = Class.forName(var1.replace('/', '.'), false, var0.target.getClassLoader());
      MethodHandle var6;
      if (var4 >= 178 && var4 <= 181) {
         Lookup var9 = MethodHandles.privateLookupIn(var5, LOOKUP);
         Class var10 = MethodType.fromMethodDescriptorString("()" + var3, var0.target.getClassLoader()).returnType();

         var6 = switch (var4) {
            case 178 -> var9.findStaticGetter(var5, var2, var10);
            case 179 -> var9.findStaticSetter(var5, var2, var10);
            case 180 -> var9.findGetter(var5, var2, var10);
            default -> var9.findSetter(var5, var2, var10);
         };
      } else {
         MethodType var7 = MethodType.fromMethodDescriptorString(var3, var0.target.getClassLoader());
         if (var4 == 183) {
            var6 = var0.targetLookup.findSpecial(var5, var2, var7, var0.target);
         } else {
            Lookup var8 = MethodHandles.privateLookupIn(var5, LOOKUP);
            var6 = var4 == 184 ? var8.findStatic(var5, var2, var7) : var8.findVirtual(var5, var2, var7);
         }
      }

      return var6;
   }

   public static CallSite adapter(Lookup var0, String var1, MethodType var2, String var3, String var4, int var5) throws Throwable {
      Map var6 = (Map)INTERFACES.get(var3);
      if (var6 == null) {
         throw new BootstrapMethodError("No cold adapter: " + var3);
      } else {
         List var7 = var6.values().stream().filter(var1x -> var1x.interfaceMethod.equals(var4)).toList();
         if (var7.isEmpty()) {
            throw new BootstrapMethodError("No cold adapter method: " + var3 + "." + var4);
         } else if (var5 != 0) {
            if (var7.size() != 1) {
               throw new BootstrapMethodError("Ambiguous static cold adapter.");
            } else {
               return new ConstantCallSite(
                  ((ColdAccess.Binding)var7.getFirst()).registration.method(((ColdAccess.Binding)var7.getFirst()).targetMethod).asType(var2)
               );
            }
         } else {
            int var8 = var4.indexOf(124);
            Class var9 = Class.forName(var3.replace('/', '.'), false, ColdAccess.class.getClassLoader());
            MethodType var10 = MethodType.fromMethodDescriptorString(var4.substring(var8 + 1), ColdAccess.class.getClassLoader());
            MethodHandle var11 = MethodHandles.privateLookupIn(var9, LOOKUP).findVirtual(var9, var4.substring(0, var8), var10).asType(var2);

            for (ColdAccess.Binding var13 : var7) {
               MethodHandle var14 = LOOKUP.findVirtual(Class.class, "isInstance", MethodType.methodType(boolean.class, Object.class))
                  .bindTo(var13.registration.target);
               var11 = MethodHandles.guardWithTest(var14, var13.registration.method(var13.targetMethod).asType(var2), var11);
            }

            return new ConstantCallSite(var11);
         }
      }
   }

   public static MethodHandle adapterHandle(Lookup var0, String var1, Class<?> var2, String var3, String var4, String var5, int var6) throws Throwable {
      MethodType var7 = MethodType.fromMethodDescriptorString(var5, var0.lookupClass().getClassLoader());
      return adapter(var0, var1, var7, var3, var4, var6).dynamicInvoker();
   }

   public static Object checked(Object var0, String var1) {
      if (var0 != null && !isInstance(var0, var1)) {
         throw new ClassCastException("Object cannot be adapted to " + var1);
      } else {
         return var0;
      }
   }

   public static boolean isInstance(Object var0, String var1) {
      if (var0 == null) {
         return false;
      } else {
         List var2 = (List)INTERFACE_TARGETS.get(var1);
         if (var2 != null && var2.stream().anyMatch(var1x -> var1x.target.isInstance(var0))) {
            return true;
         } else {
            try {
               return Class.forName(var1.replace('/', '.'), false, ColdAccess.class.getClassLoader()).isInstance(var0);
            } catch (ClassNotFoundException var4) {
               return false;
            }
         }
      }
   }

   public static Object classCast(Class<?> var0, Object var1) {
      return INTERFACES.containsKey(var0.getName().replace('.', '/')) ? checked(var1, var0.getName().replace('.', '/')) : var0.cast(var1);
   }

   public static boolean classIsInstance(Class<?> var0, Object var1) {
      return INTERFACES.containsKey(var0.getName().replace('.', '/')) ? isInstance(var1, var0.getName().replace('.', '/')) : var0.isInstance(var1);
   }

   public static void ensureState(Object var0, String var1) throws Throwable {
      state(var0, registration(var1));
   }

   private static Object state(Object var0, ColdAccess.Registration var1) throws Throwable {
      return var1.state(var0);
   }

   private static ColdAccess.Registration registration(String var0) {
      ColdAccess.Registration var1 = (ColdAccess.Registration)TARGETS.get(var0);
      if (var1 == null) {
         throw new IllegalStateException("Cold target is not registered: " + var0);
      } else {
         return var1;
      }
   }

   static {
      try {
         STATE = LOOKUP.findStatic(ColdAccess.class, "state", MethodType.methodType(Object.class, Object.class, ColdAccess.Registration.class));
      } catch (ReflectiveOperationException var1) {
         throw new ExceptionInInitializerError(var1);
      }
   }

   private record Binding(ColdAccess.Registration registration, String interfaceMethod, String targetMethod) {
   }

   private record FailedState(String type) {
   }

   private static final class LookupKey {
      Object value;

      public int hashCode() {
         return System.identityHashCode(this.value);
      }

      public boolean equals(Object var1) {
         return var1 instanceof ColdAccess.WeakKey var2 && this.value != null && this.value == var2.get();
      }
   }

   private static final class Registration {
      final Class<?> target;
      final Lookup targetLookup;
      final byte[] bytes;
      final Map<String, String> methods;
      final Map<String, String> descriptors;
      final ReferenceQueue<Object> queue = new ReferenceQueue();
      final Map<ColdAccess.WeakKey, Object> states = new HashMap();
      final ThreadLocal<ColdAccess.LookupKey> lookupKeys = ThreadLocal.withInitial(ColdAccess.LookupKey::new);
      Lookup helper;
      MethodHandle constructor;
      MethodHandle initializer;

      Registration(Class<?> var1, Lookup var2, byte[] var3, Map<String, String> var4, Map<String, String> var5) {
         this.target = var1;
         this.targetLookup = var2;
         this.bytes = var3;
         this.methods = Map.copyOf(var4);
         this.descriptors = Map.copyOf(var5);
      }

      synchronized Lookup define() throws IllegalAccessException {
         if (this.helper == null) {
            this.helper = this.targetLookup.defineHiddenClass(this.bytes, false, new ClassOption[]{ClassOption.NESTMATE});
         }

         return this.helper;
      }

      MethodHandle method(String var1) throws ReflectiveOperationException {
         Lookup var2 = this.define();
         String var3 = (String)this.methods.get(var1);
         String var4 = (String)this.descriptors.get(var1);
         if (var3 != null && var4 != null) {
            return var2.findStatic(var2.lookupClass(), var3, MethodType.fromMethodDescriptorString(var4, this.target.getClassLoader()));
         } else {
            throw new NoSuchMethodException(var1);
         }
      }

      synchronized Object state(Object var1) throws Throwable {
         if (!this.target.isInstance(var1)) {
            throw new ClassCastException(this.target.getName());
         } else {
            for (int var2 = 0; var2 < 64; var2++) {
               Reference var3 = this.queue.poll();
               if (var3 == null) {
                  break;
               }

               this.states.remove(var3);
            }

            ColdAccess.LookupKey var12 = (ColdAccess.LookupKey)this.lookupKeys.get();
            var12.value = var1;

            Object var13;
            try {
               var13 = this.states.get(var12);
            } finally {
               var12.value = null;
            }

            if (var13 instanceof ColdAccess.FailedState var14) {
               throw new IllegalStateException("Cold instance initialization failed; retry is disabled: " + var14.type());
            } else if (var13 != null) {
               return var13;
            } else {
               Lookup var4 = this.define();
               if (this.constructor == null) {
                  this.constructor = var4.findConstructor(var4.lookupClass(), MethodType.methodType(void.class));
               }

               if (this.initializer == null) {
                  this.initializer = var4.findStatic(var4.lookupClass(), "init$state", MethodType.methodType(void.class, this.target));
               }

               Object var5 = this.constructor.invokeWithArguments();
               ColdAccess.WeakKey var6 = new ColdAccess.WeakKey(var1, this.queue);
               this.states.put(var6, var5);

               try {
                  this.initializer.invokeWithArguments(var1);
                  return var5;
               } catch (Throwable var10) {
                  this.states.put(var6, new ColdAccess.FailedState(var10.getClass().getName()));
                  RuntimeGate.fail();
                  throw var10;
               }
            }
         }
      }
   }

   private static final class WeakKey extends WeakReference<Object> {
      final int hash;

      WeakKey(Object var1, ReferenceQueue<Object> var2) {
         super(var1, var2);
         this.hash = System.identityHashCode(var1);
      }

      public int hashCode() {
         return this.hash;
      }

      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else {
            Object var2 = this.get();
            return var2 != null
               && (var1 instanceof ColdAccess.WeakKey var4 ? var2 == var4.get() : var1 instanceof ColdAccess.LookupKey var3 && var2 == var3.value);
         }
      }
   }
}
